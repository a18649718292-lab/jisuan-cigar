package com.finogeeks.lib.applet.page;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.performance.PerformanceModule;
import com.finogeeks.lib.applet.api.trace.AppletTraceModule;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.canvas.FinCanvasManager;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.RenderingCache;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.externallib.bottomsheet.menu.BottomSheetMenuItem;
import com.finogeeks.lib.applet.h.video.VideoPlayerContainer;
import com.finogeeks.lib.applet.h.video.live.LivePlayerContainer;
import com.finogeeks.lib.applet.h.video.live.LivePusherContainer;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.interfaces.IPageEventChannel;
import com.finogeeks.lib.applet.jsbridge.IJSExecutor;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.main.state.IFinAppletStateManager;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.model.Event;
import com.finogeeks.lib.applet.model.WebViewEvent;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.imageloader.FileCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionConfig;
import com.finogeeks.lib.applet.modules.report.AbsEventRecorder;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.p004e.client.RemoteDebugManager;
import com.finogeeks.lib.applet.p009page.components.canvas.CanvasLayout;
import com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.AppletXComponentHandler;
import com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.XComponentParams;
import com.finogeeks.lib.applet.p009page.view.ErrorView;
import com.finogeeks.lib.applet.p009page.view.refreshlayout.DefaultRefreshHeader;
import com.finogeeks.lib.applet.p009page.view.refreshlayout.FinRefreshLayout;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout;
import com.finogeeks.lib.applet.p009page.view.webview.FinWebView;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.page.n.camera1.CameraCommander;
import com.finogeeks.lib.applet.page.n.camera1.CameraLayout;
import com.finogeeks.lib.applet.page.n.coverview.CoversLayout;
import com.finogeeks.lib.applet.page.n.coverview.CoversManager;
import com.finogeeks.lib.applet.page.n.embed.EmbeddedManager;
import com.finogeeks.lib.applet.page.n.h.helper.PickerHelper;
import com.finogeeks.lib.applet.page.n.input.TextAreaConfirmBar;
import com.finogeeks.lib.applet.page.n.input.TextAreaConfirmBarManager;
import com.finogeeks.lib.applet.page.n.input.TextEditorManager;
import com.finogeeks.lib.applet.page.n.input.TextEditorsLayout;
import com.finogeeks.lib.applet.page.n.keyboardaccessory.KeyboardAccessory;
import com.finogeeks.lib.applet.page.n.keyboardaccessory.KeyboardAccessoryManager;
import com.finogeeks.lib.applet.page.n.map.MapLayout;
import com.finogeeks.lib.applet.page.n.view.NativeView;
import com.finogeeks.lib.applet.page.n.webrtc.WebRTCLayout;
import com.finogeeks.lib.applet.sdk.api.AppletHTMLWebViewHandler;
import com.finogeeks.lib.applet.sdk.api.AppletInteractionHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager;
import com.finogeeks.lib.applet.sdk.model.FinMediaInfo;
import com.finogeeks.lib.applet.sdk.model.FinMediaType;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.e1;
import com.finogeeks.lib.applet.utils.g1;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.WebChromeClient;
import com.finogeeks.lib.applet.widget.ToastView;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.bt;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PageCore.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ð\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u009a\u0003\u009b\u0003BQ\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020!¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0017H\u0016¢\u0006\u0004\b%\u0010\u0019J\u0019\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b-\u0010,J\u000f\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u000e¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u00020\u00172\b\u00104\u001a\u0004\u0018\u00010(H\u0007¢\u0006\u0004\b5\u00106J/\u0010;\u001a\u00020\u00172\u0006\u00107\u001a\u00020!2\u0006\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020!2\u0006\u0010:\u001a\u00020!H\u0014¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00172\u0006\u0010=\u001a\u00020(H\u0016¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\u00172\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\bD\u0010*J7\u0010I\u001a\u00020\u00172\u0006\u0010E\u001a\u00020(2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00170F2\u0010\b\u0002\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010FH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0017H\u0002¢\u0006\u0004\bK\u0010\u0019J\u000f\u0010L\u001a\u00020\u0017H\u0002¢\u0006\u0004\bL\u0010\u0019J\u000f\u0010M\u001a\u00020\u0017H\u0002¢\u0006\u0004\bM\u0010\u0019J\r\u0010N\u001a\u00020\u0017¢\u0006\u0004\bN\u0010\u0019J\r\u0010O\u001a\u00020\u0017¢\u0006\u0004\bO\u0010\u0019J\r\u0010P\u001a\u00020\u0017¢\u0006\u0004\bP\u0010\u0019J#\u0010S\u001a\u00020\u00172\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\b\u0010R\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bX\u0010YJ\r\u0010[\u001a\u00020Z¢\u0006\u0004\b[\u0010\\J!\u0010^\u001a\u00020\u00172\u0006\u0010]\u001a\u00020\u001d2\b\u0010R\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u0017H\u0002¢\u0006\u0004\b`\u0010\u0019J\u000f\u0010a\u001a\u00020\u0017H\u0002¢\u0006\u0004\ba\u0010\u0019J\u001f\u0010b\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u000e2\b\u0010Q\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bb\u0010TJ\u000f\u0010c\u001a\u00020\u0017H\u0002¢\u0006\u0004\bc\u0010\u0019J\u000f\u0010d\u001a\u00020\u0017H\u0002¢\u0006\u0004\bd\u0010\u0019J6\u0010g\u001a\u00020\u00172\u0006\u0010f\u001a\u00020e2\b\u0010'\u001a\u0004\u0018\u00010\u000e2\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\b\u0010R\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\bg\u0010hJ!\u0010j\u001a\u00020\u00172\b\u0010R\u001a\u0004\u0018\u00010\u000e2\b\u0010i\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bj\u0010TJ!\u0010l\u001a\u00020\u00172\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010k¢\u0006\u0004\bl\u0010mJ!\u0010n\u001a\u00020\u00172\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010k¢\u0006\u0004\bn\u0010mJ!\u0010o\u001a\u00020\u00172\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010k¢\u0006\u0004\bo\u0010mJ(\u0010t\u001a\u00020\u00172\u0017\u0010s\u001a\u0013\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\u00170p¢\u0006\u0002\brH\u0002¢\u0006\u0004\bt\u0010uJ\r\u0010v\u001a\u00020(¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020(¢\u0006\u0004\bx\u0010wJ\u000f\u0010E\u001a\u00020(H\u0002¢\u0006\u0004\bE\u0010wJ\r\u0010y\u001a\u00020(¢\u0006\u0004\by\u0010wJ\u0015\u0010z\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\bz\u00103J\u0017\u0010|\u001a\u00020\u00172\b\u0010{\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b|\u00103J!\u0010}\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u000e2\b\u0010Q\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b}\u0010TJ\u000f\u0010~\u001a\u00020\u0017H\u0002¢\u0006\u0004\b~\u0010\u0019J\r\u0010\u007f\u001a\u00020(¢\u0006\u0004\b\u007f\u0010wJ\u000f\u0010\u0080\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0080\u0001\u0010\u0019J$\u0010\u0083\u0001\u001a\u00020\u00172\u0007\u0010\u0081\u0001\u001a\u00020!2\u0007\u0010\u0082\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u000f\u0010\u0085\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0085\u0001\u0010\u0019J\u0018\u0010\u0086\u0001\u001a\u00020\u00172\u0006\u0010V\u001a\u00020U¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J*\u0010\u008a\u0001\u001a\u00020\u00172\u0006\u0010V\u001a\u00020U2\u0007\u0010\u0088\u0001\u001a\u00020!2\u0007\u0010\u0089\u0001\u001a\u00020(¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J%\u0010\u008c\u0001\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010\u000e2\b\u0010Q\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0005\b\u008c\u0001\u0010TJ\u000f\u0010\u008d\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u008d\u0001\u0010\u0019J\u000f\u0010\u008e\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u008e\u0001\u0010\u0019J\u000f\u0010\u008f\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u008f\u0001\u0010\u0019J#\u0010\u0090\u0001\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u000e2\b\u0010Q\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0005\b\u0090\u0001\u0010TJ\u000f\u0010\u0091\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0091\u0001\u0010\u0019J\u000f\u0010\u0092\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0092\u0001\u0010\u0019J\u000f\u0010\u0093\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0093\u0001\u0010\u0019J\u000f\u0010\u0094\u0001\u001a\u00020(¢\u0006\u0005\b\u0094\u0001\u0010wJ\u000f\u0010\u0095\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0095\u0001\u0010\u0019J\u000f\u0010\u0096\u0001\u001a\u00020(¢\u0006\u0005\b\u0096\u0001\u0010wJ\u0011\u0010\u0097\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\b\u0097\u0001\u0010\u0019J\u001f\u0010\u0098\u0001\u001a\u00020\u00172\u0006\u0010Q\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020k¢\u0006\u0005\b\u0098\u0001\u0010mJ\u000f\u0010\u0099\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0099\u0001\u0010\u0019J\u001a\u0010\u009b\u0001\u001a\u00020\u00172\u0007\u0010\u009a\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\b\u009b\u0001\u00103J8\u0010\u009d\u0001\u001a\u00020\u00172\u0006\u0010f\u001a\u00020e2\b\u0010'\u001a\u0004\u0018\u00010\u000e2\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0005\b\u009d\u0001\u0010hJ\u001b\u0010\u009f\u0001\u001a\u00020\u00172\u0007\u0010\u009e\u0001\u001a\u00020UH\u0002¢\u0006\u0006\b\u009f\u0001\u0010\u0087\u0001J\u0011\u0010 \u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\b \u0001\u0010\u0019J\u000f\u0010¡\u0001\u001a\u00020\u0017¢\u0006\u0005\b¡\u0001\u0010\u0019J\u000f\u0010¢\u0001\u001a\u00020(¢\u0006\u0005\b¢\u0001\u0010wJ\u0017\u0010£\u0001\u001a\u00020\u00172\u0006\u0010A\u001a\u00020@¢\u0006\u0005\b£\u0001\u0010CJ\u000f\u0010¤\u0001\u001a\u00020\u0017¢\u0006\u0005\b¤\u0001\u0010\u0019J\u000f\u0010¥\u0001\u001a\u00020\u0017¢\u0006\u0005\b¥\u0001\u0010\u0019J\u001a\u0010§\u0001\u001a\u00020\u00172\u0007\u0010¦\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\b§\u0001\u00103J%\u0010¨\u0001\u001a\u00020\u00172\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\b\u0010R\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0005\b¨\u0001\u0010TJ#\u0010©\u0001\u001a\u00020\u00172\u0007\u0010\u009a\u0001\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020(H\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001JI\u0010®\u0001\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010\u000e2\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\u000b\b\u0002\u0010«\u0001\u001a\u0004\u0018\u00010!2\u0014\b\u0002\u0010\u00ad\u0001\u001a\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010¬\u0001H\u0007¢\u0006\u0006\b®\u0001\u0010¯\u0001JI\u0010°\u0001\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010\u000e2\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\u000b\b\u0002\u0010«\u0001\u001a\u0004\u0018\u00010!2\u0014\b\u0002\u0010\u00ad\u0001\u001a\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010¬\u0001H\u0007¢\u0006\u0006\b°\u0001\u0010¯\u0001J%\u0010±\u0001\u001a\u00020\u00172\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\b\u0010R\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0005\b±\u0001\u0010TJ#\u0010²\u0001\u001a\u00020\u00172\u0006\u0010]\u001a\u00020\u001d2\b\u0010R\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0005\b²\u0001\u0010_J#\u0010´\u0001\u001a\u00020\u00172\u0007\u0010³\u0001\u001a\u00020(2\b\u0010Q\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b´\u0001\u0010µ\u0001J,\u0010¸\u0001\u001a\u00020\u00172\u0007\u0010¶\u0001\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0007\u0010·\u0001\u001a\u00020!H\u0002¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u0011\u0010º\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bº\u0001\u0010\u0019R\u0018\u0010¾\u0001\u001a\u00030»\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001R\u0018\u0010Â\u0001\u001a\u00030¿\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Æ\u0001\u001a\u00030Ã\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÄ\u0001\u0010Å\u0001R)\u0010Ì\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010!0Ç\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001R!\u0010Ñ\u0001\u001a\u00030Í\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÎ\u0001\u0010É\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R2\u0010Ó\u0001\u001a\u000b\u0012\u0004\u0012\u00020@\u0018\u00010Ò\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001\"\u0006\b×\u0001\u0010Ø\u0001R\u001d\u0010Ú\u0001\u001a\u00030Ù\u00018\u0006¢\u0006\u0010\n\u0006\bÚ\u0001\u0010Û\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R+\u0010Þ\u0001\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R\u0014\u0010æ\u0001\u001a\u00020U8F¢\u0006\b\u001a\u0006\bä\u0001\u0010å\u0001R\u001d\u0010è\u0001\u001a\u00030ç\u00018\u0006¢\u0006\u0010\n\u0006\bè\u0001\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R,\u0010í\u0001\u001a\u0005\u0018\u00010ì\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R)\u0010ó\u0001\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bó\u0001\u0010ô\u0001\u001a\u0005\bõ\u0001\u0010,\"\u0005\bö\u0001\u00103R'\u0010÷\u0001\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b÷\u0001\u0010ø\u0001\u001a\u0005\b÷\u0001\u0010w\"\u0005\bù\u0001\u0010?R'\u0010ú\u0001\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bú\u0001\u0010ø\u0001\u001a\u0005\bú\u0001\u0010w\"\u0005\bû\u0001\u0010?R)\u0010ü\u0001\u001a\u00020U8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010å\u0001\"\u0006\bÿ\u0001\u0010\u0087\u0001R*\u0010\u0080\u0002\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0080\u0002\u0010\u0081\u0002\u001a\u0006\b\u0080\u0002\u0010\u0082\u0002\"\u0005\b\u0083\u0002\u00106R\u001a\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000f\n\u0005\b\u0005\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002R\u001a\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0005\b\u0007\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R%\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u000f\u0010ô\u0001\u001a\u0005\b\u008a\u0002\u0010,\"\u0005\b\u008b\u0002\u00103R%\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0010\u0010ô\u0001\u001a\u0005\b\u008c\u0002\u0010,\"\u0005\b\u008d\u0002\u00103R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u008e\u0002R,\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u008f\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0002\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002\"\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0096\u0002R!\u0010\u009b\u0002\u001a\u00030\u0097\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0002\u0010É\u0001\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002R\u001d\u0010\u009d\u0002\u001a\u00030\u009c\u00028\u0006¢\u0006\u0010\n\u0006\b\u009d\u0002\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010 \u0002R\u0018\u0010¢\u0002\u001a\u00030¡\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0002\u0010£\u0002R\u0018\u0010¥\u0002\u001a\u00030¤\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u001d\u0010¨\u0002\u001a\u00030§\u00028\u0006¢\u0006\u0010\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002R\u001b\u0010¬\u0002\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0002\u0010\u00ad\u0002R\u001d\u0010¯\u0002\u001a\u00030®\u00028\u0006¢\u0006\u0010\n\u0006\b¯\u0002\u0010°\u0002\u001a\u0006\b±\u0002\u0010²\u0002R\u0018\u0010¶\u0002\u001a\u00030³\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0002\u0010µ\u0002R\u001c\u0010¸\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0002\u0010¹\u0002R\u0018\u0010»\u0002\u001a\u00030º\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0002\u0010¼\u0002R\u0019\u0010½\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0002\u0010ø\u0001R\u001d\u0010¿\u0002\u001a\u00030¾\u00028\u0006¢\u0006\u0010\n\u0006\b¿\u0002\u0010À\u0002\u001a\u0006\bÁ\u0002\u0010Â\u0002R\u0019\u0010Ã\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0002\u0010ø\u0001R\u0019\u0010Ä\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010ø\u0001R\u0019\u0010Å\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0002\u0010ø\u0001R\u0019\u0010Æ\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0002\u0010ø\u0001R\u0019\u0010Ç\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0002\u0010ø\u0001R\u0019\u0010È\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0002\u0010ø\u0001R\u0019\u0010É\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0002\u0010ø\u0001R\u0016\u0010Ê\u0002\u001a\u00020(8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0002\u0010wR\u001d\u0010Ì\u0002\u001a\u00030Ë\u00028\u0006¢\u0006\u0010\n\u0006\bÌ\u0002\u0010Í\u0002\u001a\u0006\bÎ\u0002\u0010Ï\u0002R\u0015\u0010Ó\u0002\u001a\u00030Ð\u00028F¢\u0006\b\u001a\u0006\bÑ\u0002\u0010Ò\u0002R\u001d\u0010Õ\u0002\u001a\u00030Ô\u00028\u0006¢\u0006\u0010\n\u0006\bÕ\u0002\u0010Ö\u0002\u001a\u0006\b×\u0002\u0010Ø\u0002R\u001d\u0010Ú\u0002\u001a\u00030Ù\u00028\u0006¢\u0006\u0010\n\u0006\bÚ\u0002\u0010Û\u0002\u001a\u0006\bÜ\u0002\u0010Ý\u0002R\u0018\u0010ß\u0002\u001a\u00030Þ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0002\u0010à\u0002R,\u0010â\u0002\u001a\u0005\u0018\u00010á\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bâ\u0002\u0010ã\u0002\u001a\u0006\bä\u0002\u0010å\u0002\"\u0006\bæ\u0002\u0010ç\u0002R\u0019\u0010è\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0002\u0010ø\u0001R\u001a\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000f\n\u0005\b\r\u0010é\u0002\u001a\u0006\bê\u0002\u0010ë\u0002R!\u0010ð\u0002\u001a\u00030ì\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bí\u0002\u0010É\u0001\u001a\u0006\bî\u0002\u0010ï\u0002R\u0019\u0010ñ\u0002\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0002\u0010ý\u0001R)\u0010ò\u0002\u001a\u00020e8\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bò\u0002\u0010ó\u0002\u001a\u0006\bô\u0002\u0010õ\u0002\"\u0006\bö\u0002\u0010÷\u0002R\u001c\u0010ø\u0002\u001a\u0005\u0018\u00010ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0002\u0010î\u0001R\u0018\u0010ù\u0002\u001a\u00030º\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0002\u0010¼\u0002R\u001c\u0010û\u0002\u001a\u0005\u0018\u00010ú\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0002\u0010ü\u0002R\u001c\u0010ý\u0002\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0002\u0010þ\u0002R\u0019\u0010{\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b{\u0010ô\u0001R\u0018\u0010\u0082\u0003\u001a\u00030ÿ\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003R\u001d\u0010\u0084\u0003\u001a\u00030\u0083\u00038\u0006¢\u0006\u0010\n\u0006\b\u0084\u0003\u0010\u0085\u0003\u001a\u0006\b\u0086\u0003\u0010\u0087\u0003R\u001d\u0010\u0089\u0003\u001a\u00030\u0088\u00038\u0006¢\u0006\u0010\n\u0006\b\u0089\u0003\u0010\u008a\u0003\u001a\u0006\b\u008b\u0003\u0010\u008c\u0003R\u001a\u0010\u008e\u0003\u001a\u00030\u008d\u00038\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0003\u0010\u008f\u0003R)\u0010\u0090\u0003\u001a\u00020q8\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0090\u0003\u0010\u0091\u0003\u001a\u0006\b\u0092\u0003\u0010\u0093\u0003\"\u0006\b\u0094\u0003\u0010\u0095\u0003R\u0019\u0010\u0096\u0003\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0003\u0010ø\u0001R\u001c\u0010\u0098\u0003\u001a\u0005\u0018\u00010\u0097\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0003\u0010\u0099\u0003¨\u0006\u009c\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/page/PageCore;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/page/PageJSBridge$Callback;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/service/AppService;", "appService", "Lcom/finogeeks/lib/applet/api/WebApisManager;", "webApisManager", "Lcom/finogeeks/lib/applet/page/Page;", "page", "", "path", "openType", "Lcom/finogeeks/lib/applet/page/PageCore$Callback;", "callback", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout$Callback;", "htmlWebLayoutCallback", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/service/AppService;Lcom/finogeeks/lib/applet/api/WebApisManager;Lcom/finogeeks/lib/applet/page/Page;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/page/PageCore$Callback;Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout$Callback;)V", "", "getPackages", "()V", "Ljava/io/File;", "getSourceDir", "()Ljava/io/File;", "Lorg/json/JSONObject;", "json", "setPipMode", "(Lorg/json/JSONObject;)V", "", "getPageId", "()I", "getPageCoreId", "onDetachedFromWindowByDestroy", "Landroid/view/KeyEvent;", "event", "", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "getHtmlWebViewUrl", "()Ljava/lang/String;", "getCurrentPageUserAgent", "Lcom/finogeeks/lib/applet/model/Error;", "getError", "()Lcom/finogeeks/lib/applet/model/Error;", ProtocolActivity.EXTRA_TITLE, "setNavigationBarTitle", "(Ljava/lang/String;)V", "holdKeyboard", "setHoldKeyboard", "(Ljava/lang/Boolean;)V", "w", bt.aE, "oldw", "oldh", "onSizeChanged", "(IIII)V", "hasWindowFocus", "onWindowFocusChanged", "(Z)V", "Lcom/finogeeks/lib/applet/page/OnPageDisplayListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addOnPageDisplayListener", "(Lcom/finogeeks/lib/applet/page/OnPageDisplayListener;)V", "canDispatchTVKeyEvent", "isPageNotFound", "Lkotlin/Function0;", "onCondition", "fallback", "checkOnAppRouteEvent", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "checkOnResize", "checkPendingOnAppRouteEvent", "checkViewReady", "connectToDomSocket", "disablePullDownRefresh", "enablePullDownRefresh", "params", "callbackId", "getInitialRenderingCache", "(Ljava/lang/String;Ljava/lang/String;)V", "", "inputId", "Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessory;", "getKeyboardAccessory", "(J)Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessory;", "Lcom/finogeeks/lib/applet/page/components/input/TextAreaConfirmBar;", "getTextAreaConfirmBar", "()Lcom/finogeeks/lib/applet/page/components/input/TextAreaConfirmBar;", "paramsObj", "handleSelectedText", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "hideError", "hidePageContainer", "hideToast", "initVideoPlayerContainerIfNot", "injectPageHtml", "Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "webView", "invoke", "(Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", WiseOpenHianalyticsData.UNION_RESULT, "invokeCallback", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "invokeLivePlayerTask", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "invokeLivePusherTask", "invokeNativeViewTask", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer;", "Lkotlin/ExtensionFunctionType;", com.umeng.ccg.a.z, "invokeVideoPlayer", "(Lkotlin/jvm/functions/Function1;)V", "isHtmlWebViewVisible", "()Z", "isKeepPage", "isPageScrolling", "loadContent", "scrollId", "monitoringScrollDoneEvent", "onAppLaunch", "onAppRoute", "onBackPressed", "onDomContentLoaded", "errCode", "errorMsg", "onError", "(ILjava/lang/String;)V", "onHide", "onKeyboardHide", "(J)V", "height", "showConfirmBar", "onKeyboardShow", "(JIZ)V", "onPageEvent", "onPageNotFound", "onPagePause", "onPageResume", "onReLaunch", "onServiceReady", "onShow", "onSwipeBackIntercepted", "onSwipeBackTryIntercept", "onTextAreaConfirmBarClicked", "onTryInterceptNavigationBack", "onViewReady", "operateVideoPlayer", "pauseAndroidBug5497Workaround", "eventParams", "performOnAppRouteEvent", "viewIds", "publish", "timestamp", "recordElementClickEvent", "recordPageLoadEvent", "reloadContent", "reloadHtmlWebView", "removeOnPageDisplayListener", "resetHoldKeyboard", "resumeAndroidBug5497Workaround", "imageUrl", "saveImage", "saveInitialRenderingCache", "sendOnAppRouteEvent", "(Ljava/lang/String;Z)V", "viewId", "Landroid/webkit/ValueCallback;", "valueCallback", "sendToPageJSBridge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/webkit/ValueCallback;)V", "sendToWebJSBridge", "setPageOrientation", "showImageOperateSheet", "isLoading", "showToast", "(ZLjava/lang/String;)V", "navigateType", "pageId", "traceRouteEnd", "(Ljava/lang/String;Ljava/lang/String;I)V", "tryRecoverFromError", "Lcom/finogeeks/lib/applet/main/FinContext;", "getFinContext", "()Lcom/finogeeks/lib/applet/main/FinContext;", "finContext", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getFinAppInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "Lcom/finogeeks/lib/applet/config/AppConfig;", "getAppConfig", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "", "lastSizeForOnResize$delegate", "Lkotlin/Lazy;", "getLastSizeForOnResize", "()[Ljava/lang/Integer;", "lastSizeForOnResize", "Ljava/lang/Runnable;", "onResizeRunnable$delegate", "getOnResizeRunnable", "()Ljava/lang/Runnable;", "onResizeRunnable", "", "pageDisplayListeners", "Ljava/util/List;", "getPageDisplayListeners", "()Ljava/util/List;", "setPageDisplayListeners", "(Ljava/util/List;)V", "Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout;", "finRefreshLayout", "Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout;", "getFinRefreshLayout", "()Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout;", "xComponentContainer", "Landroid/widget/FrameLayout;", "getXComponentContainer", "()Landroid/widget/FrameLayout;", "setXComponentContainer", "(Landroid/widget/FrameLayout;)V", "getCurrentInputId", "()J", "currentInputId", "Lcom/finogeeks/lib/applet/widget/ToastView;", "toastView", "Lcom/finogeeks/lib/applet/widget/ToastView;", "getToastView", "()Lcom/finogeeks/lib/applet/widget/ToastView;", "Lcom/finogeeks/lib/applet/model/WebViewEvent;", "onAppRouteEvent", "Lcom/finogeeks/lib/applet/model/WebViewEvent;", "getOnAppRouteEvent", "()Lcom/finogeeks/lib/applet/model/WebViewEvent;", "setOnAppRouteEvent", "(Lcom/finogeeks/lib/applet/model/WebViewEvent;)V", "closeType", "Ljava/lang/String;", "getCloseType", "setCloseType", "isPageCoreResumed", "Z", "setPageCoreResumed", "isVideoEmbeddedFullScreen", "setVideoEmbeddedFullScreen", "startShowTimestamp", "J", "getStartShowTimestamp", "setStartShowTimestamp", "isShowForwardMenuByAppletApi", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setShowForwardMenuByAppletApi", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/main/host/Host;", "getHost", "()Lcom/finogeeks/lib/applet/main/host/Host;", "getPath", "setPath", "getOpenType", "setOpenType", "Lcom/finogeeks/lib/applet/service/AppService;", "Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/AppletXComponentManager;", "appletXComponentManager", "Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/AppletXComponentManager;", "getAppletXComponentManager", "()Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/AppletXComponentManager;", "setAppletXComponentManager", "(Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/AppletXComponentManager;)V", "Lcom/finogeeks/lib/applet/page/PageCore$Callback;", "Lcom/finogeeks/lib/applet/page/components/camera1/CameraCommander;", "cameraCommander$delegate", "getCameraCommander", "()Lcom/finogeeks/lib/applet/page/components/camera1/CameraCommander;", "cameraCommander", "Lcom/finogeeks/lib/applet/page/components/camera1/CameraLayout;", "cameraLayout", "Lcom/finogeeks/lib/applet/page/components/camera1/CameraLayout;", "getCameraLayout", "()Lcom/finogeeks/lib/applet/page/components/camera1/CameraLayout;", "Lcom/finogeeks/lib/applet/page/components/canvas/CanvasLayout;", "canvasLayout", "Lcom/finogeeks/lib/applet/page/components/canvas/CanvasLayout;", "Lcom/finogeeks/lib/applet/page/components/coverview/CoversManager;", "coversManager", "Lcom/finogeeks/lib/applet/page/components/coverview/CoversManager;", "Lcom/finogeeks/lib/applet/page/components/embed/EmbeddedManager;", "embeddedManager", "Lcom/finogeeks/lib/applet/page/components/embed/EmbeddedManager;", "getEmbeddedManager", "()Lcom/finogeeks/lib/applet/page/components/embed/EmbeddedManager;", com.umeng.analytics.pro.f.U, "Lcom/finogeeks/lib/applet/model/Error;", "Lcom/finogeeks/lib/applet/page/view/ErrorView;", "errorView", "Lcom/finogeeks/lib/applet/page/view/ErrorView;", "getErrorView", "()Lcom/finogeeks/lib/applet/page/view/ErrorView;", "Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "getFinAppletStateManager", "()Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "finAppletStateManager", "Lcom/finogeeks/lib/applet/widget/FinMouseView;", "finMouseView", "Lcom/finogeeks/lib/applet/widget/FinMouseView;", "Lcom/finogeeks/lib/applet/page/components/coverview/CoversLayout;", "fixedCoversLayout", "Lcom/finogeeks/lib/applet/page/components/coverview/CoversLayout;", "hasShow", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout;", "htmlWebLayout", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout;", "getHtmlWebLayout", "()Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout;", "isAppLaunched", "isCheckedViewReady", "isEnablePullDownRefresh", "isPackageJsLoaded", "isPageContainerShowing", "isPageHtmlInjected", "isReLaunched", "isSubpackagesLoad", "Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/IKeyboardAccessoryManager;", "keyboardAccessoryManager", "Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/IKeyboardAccessoryManager;", "getKeyboardAccessoryManager", "()Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/IKeyboardAccessoryManager;", "Lcom/finogeeks/lib/applet/utils/keyboard/IKeyboardHeightProvider;", "getKeyboardHeightProvider", "()Lcom/finogeeks/lib/applet/utils/keyboard/IKeyboardHeightProvider;", "keyboardHeightProvider", "Lcom/finogeeks/lib/applet/media/video/live/LivePlayerContainer;", "livePlayerContainer", "Lcom/finogeeks/lib/applet/media/video/live/LivePlayerContainer;", "getLivePlayerContainer", "()Lcom/finogeeks/lib/applet/media/video/live/LivePlayerContainer;", "Lcom/finogeeks/lib/applet/media/video/live/LivePusherContainer;", "livePusherContainer", "Lcom/finogeeks/lib/applet/media/video/live/LivePusherContainer;", "getLivePusherContainer", "()Lcom/finogeeks/lib/applet/media/video/live/LivePusherContainer;", "Lcom/finogeeks/lib/applet/page/components/view/NativeView;", "mNativeView", "Lcom/finogeeks/lib/applet/page/components/view/NativeView;", "Lcom/finogeeks/lib/applet/page/components/map/MapLayout;", "mapLayout", "Lcom/finogeeks/lib/applet/page/components/map/MapLayout;", "getMapLayout$finapplet_release", "()Lcom/finogeeks/lib/applet/page/components/map/MapLayout;", "setMapLayout$finapplet_release", "(Lcom/finogeeks/lib/applet/page/components/map/MapLayout;)V", "needClearWebViewHistory", "Lcom/finogeeks/lib/applet/page/Page;", "getPage", "()Lcom/finogeeks/lib/applet/page/Page;", "Lcom/finogeeks/lib/applet/page/PageEventHandler;", "pageEventHandler$delegate", "getPageEventHandler", "()Lcom/finogeeks/lib/applet/page/PageEventHandler;", "pageEventHandler", "pageLoadStartTime", "pageWebView", "Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "getPageWebView", "()Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "setPageWebView", "(Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;)V", "pendingOnAppRouteEvent", "scrollCoversLayout", "Landroid/os/Handler;", "scrollDoneHandler", "Landroid/os/Handler;", "scrollDoneRunnable", "Ljava/lang/Runnable;", "Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "getStoreManager", "()Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "storeManager", "Lcom/finogeeks/lib/applet/page/components/input/ITextAreaConfirmBarManager;", "textAreaConfirmBarManager", "Lcom/finogeeks/lib/applet/page/components/input/ITextAreaConfirmBarManager;", "getTextAreaConfirmBarManager", "()Lcom/finogeeks/lib/applet/page/components/input/ITextAreaConfirmBarManager;", "Lcom/finogeeks/lib/applet/page/components/input/ITextEditorManager;", "textEditorManager", "Lcom/finogeeks/lib/applet/page/components/input/ITextEditorManager;", "getTextEditorManager", "()Lcom/finogeeks/lib/applet/page/components/input/ITextEditorManager;", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;", "textEditorsLayout", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;", "videoPlayerContainer", "Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer;", "getVideoPlayerContainer", "()Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer;", "setVideoPlayerContainer", "(Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer;)V", "waitingOnResize", "Lcom/finogeeks/lib/applet/page/components/webrtc/WebRTCLayout;", "webRTCLayout", "Lcom/finogeeks/lib/applet/page/components/webrtc/WebRTCLayout;", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PageCore extends FrameLayout implements com.finogeeks.lib.applet.j.k.a, ViewAttachLifecycleListener {
    static final /* synthetic */ KProperty[] k0 = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PageCore.class), "pageEventHandler", "getPageEventHandler()Lcom/finogeeks/lib/applet/page/PageEventHandler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PageCore.class), "cameraCommander", "getCameraCommander()Lcom/finogeeks/lib/applet/page/components/camera1/CameraCommander;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PageCore.class), "lastSizeForOnResize", "getLastSizeForOnResize()[Ljava/lang/Integer;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PageCore.class), "onResizeRunnable", "getOnResizeRunnable()Ljava/lang/Runnable;"))};
    private final CoversLayout A;
    private final com.finogeeks.lib.applet.page.n.keyboardaccessory.a B;
    private final com.finogeeks.lib.applet.page.n.input.b C;
    private final ToastView D;
    private final ErrorView E;
    private boolean F;
    private WebViewEvent G;
    private WebViewEvent H;
    private boolean I;
    private boolean J;
    private String K;
    private boolean L;
    private boolean M;
    private boolean N;
    private Error O;
    private boolean P;
    private final Lazy Q;
    private boolean R;
    private final Lazy S;
    private boolean T;
    private boolean U;
    private boolean V;
    private long W;
    private Boolean a0;
    private final Lazy b;
    private boolean b0;
    private List<OnPageDisplayListener> c;
    private long c0;
    private final FinRefreshLayout d;
    private final FragmentActivity d0;
    private final EmbeddedManager e;
    private final Host e0;
    private com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a f;
    private final AppService f0;
    private FrameLayout g;
    private final Page g0;
    private final Lazy h;
    private String h0;
    public com.finogeeks.lib.applet.p009page.view.webview.h i;
    private String i0;
    private final FinHTMLWebLayout j;
    private final g j0;
    private com.finogeeks.lib.applet.widget.b k;
    private Handler l;
    private Runnable m;
    private String n;
    private TextEditorsLayout o;
    private final com.finogeeks.lib.applet.page.n.input.c p;
    private final NativeView q;
    private final CameraLayout r;
    public VideoPlayerContainer s;
    private final LivePlayerContainer t;
    private final LivePusherContainer u;
    private final CanvasLayout v;
    private WebRTCLayout w;
    private MapLayout x;
    private final CoversManager y;
    private final CoversLayout z;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$a */
    /* JADX INFO: compiled from: PageCore.kt */
    public static final class a implements FinRefreshLayout.c {
        a() {
        }

        @Override // com.finogeeks.lib.applet.page.view.refreshlayout.FinRefreshLayout.c
        public void a(boolean z) {
            FLog.d$default("PageCore", "start onPullDownRefresh", null, 4, null);
            PageCore.this.e("onPullDownRefresh", new JSONObject().put("webViewId", PageCore.this.getPageWebView().getViewId()).put("refreshType", z ? AppConfig.HANDLE_WEB_VIEW_PRELOAD_MANUAL : "").toString());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$a0 */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class a0 extends Lambda implements Function1<VideoPlayerContainer, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ ICallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a0(String str, ICallback iCallback) {
            super(1);
            this.b = str;
            this.c = iCallback;
        }

        public final void a(VideoPlayerContainer receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(VideoPlayerContainer videoPlayerContainer) {
            a(videoPlayerContainer);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$b0 */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class b0 extends Lambda implements Function0<PageEventHandler> {
        b0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PageEventHandler invoke() {
            return new PageEventHandler(PageCore.this.getAppConfig(), PageCore.this);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$c */
    /* JADX INFO: compiled from: PageCore.kt */
    public static final class c extends WebChromeClient {
        c() {
        }

        @Override // com.finogeeks.lib.applet.webview.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Intrinsics.checkParameterIsNotNull(consoleMessage, "consoleMessage");
            int iLineNumber = consoleMessage.lineNumber();
            String strMessage = consoleMessage.message();
            ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
            String strSourceId = consoleMessage.sourceId();
            if (messageLevel == ConsoleMessage.MessageLevel.ERROR) {
                FLog.d$default("PageCore", "onConsoleMessage " + PageCore.this.getFinAppInfo().getAppId() + ", " + iLineNumber + ", " + strMessage + ", " + messageLevel + ", " + strSourceId + ", " + PageCore.this.getPageWebView().a() + ", " + PageCore.this.getPageWebView().d(), null, 4, null);
                if (!PageCore.this.getPageWebView().a()) {
                    PageCore.this.w();
                }
            }
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // com.finogeeks.lib.applet.webview.WebChromeClient
        public void onReceivedTitle(IWebView view, String str) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            if (Intrinsics.areEqual(PageCore.this.getFinAppInfo().getAppType(), "remoteDebug")) {
                String strValueOf = String.valueOf(PageCore.this.getPageWebView().getViewId());
                if (!Intrinsics.areEqual(str, strValueOf)) {
                    IJSExecutor.a.a(view, "document.title = '" + strValueOf + '\'', null, 2, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$c0 */
    /* JADX INFO: compiled from: PageCore.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"doSaveImage", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class c0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$c0$a */
        /* JADX INFO: compiled from: PageCore.kt */
        public static final class a implements FileCallback {
            a() {
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onLoadSuccess(File r) {
                Intrinsics.checkParameterIsNotNull(r, "r");
                Uri uriA = com.finogeeks.lib.applet.utils.d0.a(r, PageCore.this.getD0(), (12 & 2) != 0 ? null : e1.IMAGE, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, (12 & 16) != 0 ? null : c1.a());
                if (uriA == null) {
                    ContextKt.toastOnUiThread(PageCore.this.getD0(), R.string.fin_applet_save_failed);
                    return;
                }
                FragmentActivity d0 = PageCore.this.getD0();
                String string = PageCore.this.getD0().getString(R.string.fin_applet_saved_into_directory, new Object[]{PageCore.this.getD0().getString(R.string.fin_applet_image), com.finogeeks.lib.applet.utils.s.e(PageCore.this.getD0(), uriA)});
                Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(\n    …                        )");
                ContextKt.toastOnUiThread(d0, string);
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            public void onLoadFailure() {
                ContextKt.toastOnUiThread(PageCore.this.getD0(), R.string.fin_applet_save_failed);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c0(String str) {
            super(0);
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ImageLoader.INSTANCE.get(PageCore.this.getD0()).loadWithReferer(this.c, PageCore.this.getFinAppInfo(), new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$d */
    /* JADX INFO: compiled from: PageCore.kt */
    public static final class d implements FinWebView.OnScrollListener {
        d() {
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.FinWebView.OnScrollListener
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            boolean z;
            FinRefreshLayout d = PageCore.this.getD();
            if (PageCore.this.getD().getMRefreshing()) {
                z = PageCore.this.b0;
            } else {
                z = i2 == 0 && PageCore.this.b0;
            }
            d.setEnabled(z);
            if (PageCore.this.l != null && PageCore.this.m != null) {
                PageCore.this.b((String) null);
            }
            PageCore.m(PageCore.this).setScrollY(i2);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$d0 */
    /* JADX INFO: compiled from: PageCore.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "preAllow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class d0 extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeManager c;
        final /* synthetic */ String[] d;
        final /* synthetic */ c0 e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$d0$a */
        /* JADX INFO: compiled from: PageCore.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                d0 d0Var = d0.this;
                AppletScopeManager appletScopeManager = d0Var.c;
                String[] strArr = d0Var.d;
                appletScopeManager.authResultCallback(true, (String[]) Arrays.copyOf(strArr, strArr.length));
                try {
                    d0.this.e.invoke2();
                } catch (Exception e) {
                    e.printStackTrace();
                    ContextKt.toastOnUiThread(PageCore.this.getD0(), R.string.fin_applet_save_failed);
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$d0$b */
        /* JADX INFO: compiled from: PageCore.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                d0 d0Var = d0.this;
                AppletScopeManager appletScopeManager = d0Var.c;
                Object[] array = ArraysKt.subtract(d0Var.d, ArraysKt.toSet(it)).toArray(new String[0]);
                if (array == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr = (String[]) array;
                appletScopeManager.authResultCallback(true, (String[]) Arrays.copyOf(strArr, strArr.length));
                d0.this.c.authResultCallback(false, (String[]) Arrays.copyOf(it, it.length));
                ContextKt.toastOnUiThread(PageCore.this.getD0(), R.string.fin_applet_save_failed);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$d0$c */
        /* JADX INFO: compiled from: PageCore.kt */
        static final class c extends Lambda implements Function0<Unit> {
            c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                d0 d0Var = d0.this;
                AppletScopeManager appletScopeManager = d0Var.c;
                String[] strArr = d0Var.d;
                appletScopeManager.authResultCallback(false, (String[]) Arrays.copyOf(strArr, strArr.length));
                ContextKt.toastOnUiThread(PageCore.this.getD0(), R.string.fin_applet_save_failed);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d0(AppletScopeManager appletScopeManager, String[] strArr, c0 c0Var) {
            super(1);
            this.c = appletScopeManager;
            this.d = strArr;
            this.e = c0Var;
        }

        public final void a(boolean z) {
            if (z) {
                com.finogeeks.lib.applet.modules.ext.a.a(PageCore.this.getD0(), new a(), new b(), new c());
                return;
            }
            AppletScopeManager appletScopeManager = this.c;
            String[] strArr = this.d;
            appletScopeManager.authResultCallback(false, (String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$e */
    /* JADX INFO: compiled from: PageCore.kt */
    public static final class e implements com.finogeeks.lib.applet.page.view.webview.h.e {
        private boolean a;

        e() {
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.h.e
        public void a(MotionEvent motionEvent) {
            if (motionEvent != null) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.a = true;
                    return;
                }
                if ((action == 1 || action == 2 || action == 3) && this.a) {
                    View currentFocus = PageCore.this.getD0().getCurrentFocus();
                    if (currentFocus != null && (currentFocus instanceof EditText)) {
                        Context context = ((EditText) currentFocus).getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        com.finogeeks.lib.applet.utils.z.a(context, null, 2, null);
                    }
                    this.a = false;
                }
            }
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.h.e
        public void b(MotionEvent motionEvent) {
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.h.e
        public void onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent == null || motionEvent.getAction() != 0) {
                return;
            }
            this.a = false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$e0 */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class e0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e0(String str) {
            super(0);
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PageCore.this.c(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$f */
    /* JADX INFO: compiled from: PageCore.kt */
    public static final class f implements ErrorView.b {
        f() {
        }

        @Override // com.finogeeks.lib.applet.p009page.view.ErrorView.b
        public void a() {
            PageCore.this.M();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$f0 */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class f0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f0(String str) {
            super(0);
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int viewId = PageCore.this.getPageWebView().getViewId();
            if (Intrinsics.areEqual(PageCore.this.getI0(), Performance.EntryName.APP_LAUNCH)) {
                if (PageCore.this.I) {
                    return;
                }
                PageCore.this.G = new WebViewEvent("onAppRoute", this.c, viewId);
                return;
            }
            if (!Intrinsics.areEqual(PageCore.this.getI0(), "reLaunch")) {
                PageCore.this.G = new WebViewEvent("onAppRoute", this.c, viewId);
            } else {
                if (PageCore.this.J) {
                    return;
                }
                PageCore.this.G = new WebViewEvent("onAppRoute", this.c, viewId);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$g */
    /* JADX INFO: compiled from: PageCore.kt */
    public interface g {
        void a(PageCore pageCore, String str, String str2, String str3);

        void b(PageCore pageCore, String str, String str2, String str3);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$g0 */
    /* JADX INFO: compiled from: PageCore.kt */
    public static final class g0 implements BottomSheetListener {
        final /* synthetic */ String b;

        g0(String str) {
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetDismissed(BottomSheet bottomSheet, Object obj, int i) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetItemSelected(BottomSheet bottomSheet, MenuItem menuItem, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            Intrinsics.checkParameterIsNotNull(menuItem, "menuItem");
            if (menuItem.getItemId() != 0) {
                return;
            }
            PageCore pageCore = PageCore.this;
            String mediaUrl = this.b;
            Intrinsics.checkExpressionValueIsNotNull(mediaUrl, "mediaUrl");
            pageCore.d(mediaUrl);
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetShown(BottomSheet bottomSheet, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$h */
    /* JADX INFO: compiled from: PageCore.kt */
    public static final class h {
        private h() {
        }

        public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$i */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class i extends Lambda implements Function0<CameraCommander> {
        i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CameraCommander invoke() {
            return new CameraCommander(PageCore.this);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$j */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class j extends Lambda implements Function0<Unit> {
        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            WebViewEvent webViewEvent = PageCore.this.G;
            if (webViewEvent != null) {
                PageCore.this.G = null;
                PageCore pageCore = PageCore.this;
                String params = webViewEvent.getParams();
                Intrinsics.checkExpressionValueIsNotNull(params, "params");
                pageCore.c(params);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$k */
    /* JADX INFO: compiled from: PageCore.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/page/PageCore;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class k extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<PageCore>, Unit> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$k$a */
        /* JADX INFO: compiled from: PageCore.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\u0016\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u000f"}, d2 = {"com/finogeeks/lib/applet/page/PageCore$getPackages$1$1", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "", "Lcom/finogeeks/lib/applet/rest/model/Package;", "onError", "", "code", "", com.umeng.analytics.pro.f.U, "", "onProgress", "status", "info", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a implements FinCallback<List<? extends Package>> {
            final /* synthetic */ Ref.BooleanRef b;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PageCore.kt */
            static final class RunnableC0102a implements Runnable {
                final /* synthetic */ int c;
                final /* synthetic */ String d;

                RunnableC0102a(int i, String str) {
                    this.c = i;
                    this.d = str;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (com.finogeeks.lib.applet.modules.ext.a.d(PageCore.this.getD0())) {
                        return;
                    }
                    a aVar = a.this;
                    Ref.BooleanRef booleanRef = aVar.b;
                    if (booleanRef.element) {
                        booleanRef.element = false;
                        PageCore.this.getD().hide();
                    }
                    String string = PageCore.this.getD0().getString(R.string.fin_applet_page_not_found);
                    Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…in_applet_page_not_found)");
                    PageCore pageCore = PageCore.this;
                    int i = this.c;
                    if (!Intrinsics.areEqual(this.d, string)) {
                        string = com.finogeeks.lib.applet.modules.ext.u.g(this.d);
                    }
                    pageCore.a(i, string);
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$k$a$b */
            /* JADX INFO: compiled from: PageCore.kt */
            static final class b implements Runnable {
                b() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (com.finogeeks.lib.applet.modules.ext.a.d(PageCore.this.getD0())) {
                        return;
                    }
                    PageCore.this.getD().show(true, "{\"title\":\"" + PageCore.this.getD0().getString(R.string.fin_applet_loading) + "\"}");
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$k$a$c */
            /* JADX INFO: compiled from: PageCore.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            static final class c implements Runnable {
                final /* synthetic */ List c;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$k$a$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PageCore.kt */
                static final class C0103a<T> implements ValueCallback<String> {
                    C0103a() {
                    }

                    @Override // android.webkit.ValueCallback
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final void onReceiveValue(String str) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str2 = String.format("notifyServiceLoadPackageJs, " + str, Arrays.copyOf(new Object[0], 0));
                        Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
                        FLog.d$default("PageCore", str2, null, 4, null);
                        PageCore.this.T = true;
                        PageCore.this.B();
                    }
                }

                c(List list) {
                    this.c = list;
                }

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    if (com.finogeeks.lib.applet.modules.ext.a.d(PageCore.this.getD0())) {
                        return;
                    }
                    a aVar = a.this;
                    Ref.BooleanRef booleanRef = aVar.b;
                    if (booleanRef.element) {
                        booleanRef.element = false;
                        PageCore.this.getD().hide();
                    }
                    PageCore.this.f0.a(this.c, new C0103a());
                    PageCore.this.G();
                    PageCore.this.D();
                }
            }

            a(Ref.BooleanRef booleanRef) {
                this.b = booleanRef;
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List<Package> result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                PageCore.this.getD0().runOnUiThread(new c(result));
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int code, String error) {
                PageCore.this.getD0().runOnUiThread(new RunnableC0102a(code, error));
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int status, String info) {
                Ref.BooleanRef booleanRef = this.b;
                if (booleanRef.element) {
                    return;
                }
                booleanRef.element = true;
                PageCore.this.getD0().runOnUiThread(new b());
            }
        }

        k() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<PageCore> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            PackageManager.a(PageCore.this.getFinContext().getPackageManager(), com.finogeeks.lib.applet.modules.ext.u.j(PageCore.this.getH0()), (FinCallback) new a(booleanRef), false, false, 12, (Object) null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<PageCore> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$l */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class l implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        l(String str, String str2) {
            this.c = str;
            this.d = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CameraLayout.b(PageCore.this.getR(), this.c, this.d, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$m */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class m extends Lambda implements Function1<VideoPlayerContainer, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(String str, String str2) {
            super(1);
            this.b = str;
            this.c = str2;
        }

        public final void a(VideoPlayerContainer receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(VideoPlayerContainer videoPlayerContainer) {
            a(videoPlayerContainer);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$n */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class n extends Lambda implements Function1<VideoPlayerContainer, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(String str, String str2) {
            super(1);
            this.b = str;
            this.c = str2;
        }

        public final void a(VideoPlayerContainer receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.d(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(VideoPlayerContainer videoPlayerContainer) {
            a(videoPlayerContainer);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$o */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class o extends Lambda implements Function1<VideoPlayerContainer, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(String str, String str2) {
            super(1);
            this.b = str;
            this.c = str2;
        }

        public final void a(VideoPlayerContainer receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.b(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(VideoPlayerContainer videoPlayerContainer) {
            a(videoPlayerContainer);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$p */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class p extends Lambda implements Function1<VideoPlayerContainer, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(String str, String str2) {
            super(1);
            this.b = str;
            this.c = str2;
        }

        public final void a(VideoPlayerContainer receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.c(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(VideoPlayerContainer videoPlayerContainer) {
            a(videoPlayerContainer);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$q */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class q extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(String str, String str2) {
            super(0);
            this.c = str;
            this.d = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PickerHelper pickerHelper = PickerHelper.c;
            Context context = PageCore.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            pickerHelper.b(context, this.c, this.d, PageCore.this);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$r */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(String str, String str2) {
            super(0);
            this.c = str;
            this.d = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String str = this.c;
            if (str == null) {
                str = "{}";
            }
            String strOptString = new JSONObject(str).optString("mode");
            if (strOptString != null) {
                int iHashCode = strOptString.hashCode();
                if (iHashCode != -1364270024) {
                    if (iHashCode == -934795532 && strOptString.equals(AgConnectInfo.AgConnectKey.REGION)) {
                        PickerHelper pickerHelper = PickerHelper.c;
                        Context context = PageCore.this.getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        pickerHelper.c(context, this.c, this.d, PageCore.this);
                        return;
                    }
                } else if (strOptString.equals("multiSelector")) {
                    PickerHelper pickerHelper2 = PickerHelper.c;
                    Context context2 = PageCore.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    pickerHelper2.a(context2, this.c, this.d, PageCore.this);
                    return;
                }
            }
            PageCore.this.b(this.d, CallbackHandlerKt.apiFailString("showMultiPickerView"));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$s */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class s extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(String str, String str2) {
            super(0);
            this.c = str;
            this.d = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String str = this.c;
            if (str == null) {
                str = "{}";
            }
            String strOptString = new JSONObject(str).optString("mode");
            if (strOptString != null) {
                int iHashCode = strOptString.hashCode();
                if (iHashCode != 3076014) {
                    if (iHashCode == 3560141 && strOptString.equals("time")) {
                        PickerHelper pickerHelper = PickerHelper.c;
                        Context context = PageCore.this.getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        pickerHelper.d(context, this.c, this.d, PageCore.this);
                        return;
                    }
                } else if (strOptString.equals("date")) {
                    PickerHelper.c.a((Activity) PageCore.this.getD0(), this.c, this.d, PageCore.this);
                    return;
                }
            }
            PageCore.this.b(this.d, CallbackHandlerKt.apiFailString("showDatePickerView"));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$t */
    /* JADX INFO: compiled from: PageCore.kt */
    public static final class t implements IPageEventChannel {
        t() {
        }

        @Override // com.finogeeks.lib.applet.interfaces.IPageEventChannel
        public void send(String event, String str) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            PageCore.this.getPageWebView().sendToPageJSBridge(event, str, null, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$u */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class u extends Lambda implements Function0<Integer[]> {
        public static final u b = new u();

        u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer[] invoke() {
            return new Integer[2];
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$v */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class v implements Runnable {
        v() {
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk("scrollTop");
            jSONObjectApiOk.put("scrollId", PageCore.this.n);
            PageCore.this.e("onScrollDone", jSONObjectApiOk.toString());
            PageCore.this.l = null;
            PageCore.this.m = null;
            PageCore.this.n = null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$w */
    /* JADX INFO: compiled from: PageCore.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Runnable;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class w extends Lambda implements Function0<Runnable> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$w$a */
        /* JADX INFO: compiled from: PageCore.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String string = new JSONObject().put("deviceOrientation", PageCore.this.getE0().getF() == 2 ? AppConfig.PAGE_ORIENTATION_LANDSCAPE : AppConfig.PAGE_ORIENTATION_PORTRAIT).put("webviewId", PageCore.this.getPageWebView().getViewId()).put("size", new com.finogeeks.lib.applet.api.device.l(PageCore.this.getE0()).e()).toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …              .toString()");
                PageCore.this.e("onResize", string);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$w$b */
        /* JADX INFO: compiled from: PageCore.kt */
        static final class b implements Runnable {
            final /* synthetic */ a c;

            b(a aVar) {
                this.c = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PageCore.this.R = false;
                Page pageR = PageCore.this.getE0().r();
                if (!Intrinsics.areEqual(pageR != null ? pageR.getPageCore() : null, PageCore.this)) {
                    return;
                }
                this.c.invoke2();
                PageCore.this.getLastSizeForOnResize()[0] = Integer.valueOf(PageCore.this.getWidth());
                PageCore.this.getLastSizeForOnResize()[1] = Integer.valueOf(PageCore.this.getHeight());
            }
        }

        w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Runnable invoke() {
            return new b(new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$x */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class x extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<PageCore>, Unit> {
        x() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<PageCore> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            PageCore.this.getFinContext().getPackageManager().a(PageCore.this.getH0());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<PageCore> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$y */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class y extends Lambda implements Function1<Long, Unit> {
        y() {
            super(1);
        }

        public final void a(long j) {
            Page pageR = PageCore.this.getE0().r();
            if ((!Intrinsics.areEqual(pageR != null ? pageR.getPageCore() : null, PageCore.this)) || !PageCore.this.hasWindowFocus() || PageCore.this.R) {
                return;
            }
            PageCore.this.R = true;
            PageCore pageCore = PageCore.this;
            pageCore.postDelayed(pageCore.getOnResizeRunnable(), j);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            a(l.longValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$z */
    /* JADX INFO: compiled from: PageCore.kt */
    static final class z implements com.finogeeks.lib.applet.page.view.webview.h.d {
        final /* synthetic */ y b;

        z(y yVar) {
            this.b = yVar;
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.h.d
        public final void a() {
            this.b.a(0L);
            PageCore.this.getPageWebView().setOnDomListener(null);
        }
    }

    static {
        new h(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageCore(FragmentActivity activity, Host host, AppService appService, com.finogeeks.lib.applet.api.f webApisManager, Page page, String path, String openType, g callback, FinHTMLWebLayout.a aVar) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(appService, "appService");
        Intrinsics.checkParameterIsNotNull(webApisManager, "webApisManager");
        Intrinsics.checkParameterIsNotNull(page, "page");
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(openType, "openType");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.d0 = activity;
        this.e0 = host;
        this.f0 = appService;
        this.g0 = page;
        this.h0 = path;
        this.i0 = openType;
        this.j0 = callback;
        this.b = LazyKt.lazy(new b0());
        this.h = LazyKt.lazy(new i());
        this.Q = LazyKt.lazy(u.b);
        this.S = LazyKt.lazy(new w());
        this.W = System.currentTimeMillis();
        ViewAttachLifecycleListener.a.a(this, this);
        this.c0 = System.currentTimeMillis();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        FinRefreshLayout finRefreshLayout = new FinRefreshLayout(context, null, 0, 6, null);
        this.d = finRefreshLayout;
        addView(finRefreshLayout, -1, -1);
        boolean zIsEnablePullDownRefresh = getAppConfig().isEnablePullDownRefresh(this.h0);
        this.b0 = zIsEnablePullDownRefresh;
        finRefreshLayout.setEnabled(zIsEnablePullDownRefresh);
        finRefreshLayout.setOnRefreshListener(new a());
        FrameLayout frameLayout = new FrameLayout(activity);
        this.i = getFinContext().getWebViewManager().b(getFinAppInfo());
        this.e = new EmbeddedManager(this);
        if (host.getFinAppConfig().getAppletXComponentHandlerClass() != null) {
            com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            if (hVar.isUseX5Core()) {
                this.f = new com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a();
                FrameLayout frameLayout2 = new FrameLayout(activity);
                this.g = frameLayout2;
                frameLayout2.setVisibility(4);
                frameLayout.addView(this.g, -1, -1);
            }
        }
        com.finogeeks.lib.applet.p009page.view.webview.h hVar2 = this.i;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar2.getPageJSBridge().a(this);
        com.finogeeks.lib.applet.p009page.view.webview.h hVar3 = this.i;
        if (hVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar3.setTag(this.h0);
        com.finogeeks.lib.applet.p009page.view.webview.h hVar4 = this.i;
        if (hVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar4.setWebViewClient(new com.finogeeks.lib.applet.p009page.view.webview.i(host, new b()));
        com.finogeeks.lib.applet.p009page.view.webview.h hVar5 = this.i;
        if (hVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar5.setWebChromeClient(new c());
        com.finogeeks.lib.applet.p009page.view.webview.h hVar6 = this.i;
        if (hVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar6.setOnScrollListener(new d());
        com.finogeeks.lib.applet.p009page.view.webview.h hVar7 = this.i;
        if (hVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar7.setOnPassivityTouchListener(new e());
        boolean zAreEqual = Intrinsics.areEqual(ThemeModeUtil.getCurrentThemeMode(activity), "dark");
        boolean darkMode = getAppConfig().getDarkMode();
        Integer themeStyle = getFinAppInfo().getThemeStyle();
        Integer backgroundColorContent = null;
        FLog.d$default("PageCore", "systemDarkMode:" + zAreEqual + " appletDarkMode:" + darkMode + " appletThemeStyle:" + themeStyle, null, 4, null);
        if (themeStyle == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                if (zAreEqual && darkMode) {
                    if (i2 >= 33 && activity.getApplicationInfo().targetSdkVersion >= 33) {
                        com.finogeeks.lib.applet.p009page.view.webview.h hVar8 = this.i;
                        if (hVar8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
                        }
                        hVar8.getSettings().setAlgorithmicDarkeningAllowed(true);
                    }
                    com.finogeeks.lib.applet.p009page.view.webview.h hVar9 = this.i;
                    if (hVar9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
                    }
                    hVar9.setForceDarkAllowed(true);
                    com.finogeeks.lib.applet.p009page.view.webview.h hVar10 = this.i;
                    if (hVar10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
                    }
                    hVar10.getSettings().setForceDark(2);
                } else {
                    com.finogeeks.lib.applet.p009page.view.webview.h hVar11 = this.i;
                    if (hVar11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
                    }
                    hVar11.setForceDarkAllowed(false);
                    com.finogeeks.lib.applet.p009page.view.webview.h hVar12 = this.i;
                    if (hVar12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
                    }
                    hVar12.getSettings().setForceDark(0);
                }
            }
        } else if (Build.VERSION.SDK_INT >= 29) {
            com.finogeeks.lib.applet.p009page.view.webview.h hVar13 = this.i;
            if (hVar13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            hVar13.setForceDarkAllowed(false);
            com.finogeeks.lib.applet.p009page.view.webview.h hVar14 = this.i;
            if (hVar14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            hVar14.getSettings().setForceDark(0);
        }
        String backgroundColorContent2 = getAppConfig().getBackgroundColorContent(getContext(), this.h0);
        if (backgroundColorContent2 != null) {
            backgroundColorContent = Integer.valueOf(ColorUtil.parseRGBSafely(backgroundColorContent2));
            Unit unit = Unit.INSTANCE;
        }
        backgroundColorContent = backgroundColorContent == null ? getFinAppInfo().getBackgroundColorContent() : backgroundColorContent;
        if (backgroundColorContent != null) {
            com.finogeeks.lib.applet.p009page.view.webview.h hVar15 = this.i;
            if (hVar15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            if (backgroundColorContent == null) {
                Intrinsics.throwNpe();
            }
            hVar15.setBackgroundColor(backgroundColorContent.intValue());
        } else if (getAppConfig().getDarkMode()) {
            com.finogeeks.lib.applet.p009page.view.webview.h hVar16 = this.i;
            if (hVar16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            hVar16.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.fin_color_bg_page_auto));
        } else {
            com.finogeeks.lib.applet.p009page.view.webview.h hVar17 = this.i;
            if (hVar17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            hVar17.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.finColorAccent));
        }
        com.finogeeks.lib.applet.p009page.view.webview.h hVar18 = this.i;
        if (hVar18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        frameLayout.addView(hVar18, -1, -1);
        C();
        TextEditorsLayout textEditorsLayout = new TextEditorsLayout(this);
        this.o = textEditorsLayout;
        frameLayout.addView(textEditorsLayout, -1, -1);
        TextEditorsLayout textEditorsLayout2 = this.o;
        if (textEditorsLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textEditorsLayout");
        }
        this.p = new TextEditorManager(activity, this, textEditorsLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        com.finogeeks.lib.applet.p009page.view.webview.h hVar19 = this.i;
        if (hVar19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar19.addToInnerView(frameLayout3, -1, -2);
        this.q = new NativeView(activity, this, frameLayout3);
        CameraLayout cameraLayout = new CameraLayout(activity);
        this.r = cameraLayout;
        cameraLayout.setId(R.id.fin_applet_camera_layout);
        cameraLayout.a(this, getAppConfig());
        com.finogeeks.lib.applet.p009page.view.webview.h hVar20 = this.i;
        if (hVar20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar20.addToInnerView(cameraLayout, -1, -2);
        LivePlayerContainer livePlayerContainer = new LivePlayerContainer(host);
        this.t = livePlayerContainer;
        livePlayerContainer.setTag(R.id.fin_can_hole_render_type, "livePlayerHole");
        livePlayerContainer.a(this, getAppConfig());
        com.finogeeks.lib.applet.p009page.view.webview.h hVar21 = this.i;
        if (hVar21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar21.addToInnerView(livePlayerContainer, -1, -2);
        LivePusherContainer livePusherContainer = new LivePusherContainer(host);
        this.u = livePusherContainer;
        livePusherContainer.setTag(R.id.fin_can_hole_render_type, "livePusherHole");
        livePusherContainer.a(this, getAppConfig());
        com.finogeeks.lib.applet.p009page.view.webview.h hVar22 = this.i;
        if (hVar22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar22.addToInnerView(livePusherContainer, -1, -2);
        CanvasLayout canvasLayout = new CanvasLayout(activity);
        this.v = canvasLayout;
        canvasLayout.initWith(this);
        com.finogeeks.lib.applet.p009page.view.webview.h hVar23 = this.i;
        if (hVar23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar23.addToInnerView(canvasLayout, -1, -2);
        WebRTCLayout webRTCLayout = new WebRTCLayout(activity, this);
        this.w = webRTCLayout;
        webRTCLayout.setVisibility(8);
        com.finogeeks.lib.applet.p009page.view.webview.h hVar24 = this.i;
        if (hVar24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        WebRTCLayout webRTCLayout2 = this.w;
        if (webRTCLayout2 == null) {
            Intrinsics.throwNpe();
        }
        hVar24.addToInnerView(webRTCLayout2, -1, -2);
        MapLayout mapLayout = new MapLayout(activity, this);
        this.x = mapLayout;
        mapLayout.setVisibility(8);
        com.finogeeks.lib.applet.p009page.view.webview.h hVar25 = this.i;
        if (hVar25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        MapLayout mapLayout2 = this.x;
        if (mapLayout2 == null) {
            Intrinsics.throwNpe();
        }
        hVar25.addToInnerView(mapLayout2, -1, -2);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        frameLayout4.setVisibility(8);
        frameLayout.addView(frameLayout4, -1, -1);
        this.C = new TextAreaConfirmBarManager(this, frameLayout4);
        com.finogeeks.lib.applet.page.n.keyboardaccessory.c cVar = new com.finogeeks.lib.applet.page.n.keyboardaccessory.c(activity, null, 0, 6, null);
        cVar.setVisibility(8);
        frameLayout.addView(cVar, -1, -1);
        this.B = new KeyboardAccessoryManager(this, cVar);
        CoversLayout coversLayout = new CoversLayout(activity, null, 0, 6, null);
        this.z = coversLayout;
        coversLayout.setVisibility(8);
        com.finogeeks.lib.applet.p009page.view.webview.h hVar26 = this.i;
        if (hVar26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar26.addToInnerView(coversLayout, -1, Integer.MAX_VALUE);
        com.finogeeks.lib.applet.p009page.view.webview.h hVar27 = this.i;
        if (hVar27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        FinHTMLWebLayout finHTMLWebLayout = new FinHTMLWebLayout(host, (com.finogeeks.lib.applet.api.c) null, webApisManager, hVar27, aVar);
        this.j = finHTMLWebLayout;
        finHTMLWebLayout.setVisibility(8);
        frameLayout.addView(finHTMLWebLayout, -1, -1);
        CoversLayout coversLayout2 = new CoversLayout(activity, null, 0, 6, null);
        this.A = coversLayout2;
        coversLayout2.setVisibility(8);
        addView(coversLayout2, -1, -1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cameraLayout);
        arrayList.add(frameLayout3);
        arrayList.add(livePlayerContainer);
        arrayList.add(livePusherContainer);
        arrayList.add(cVar);
        MapLayout mapLayout3 = this.x;
        if (mapLayout3 != null) {
            Boolean.valueOf(arrayList.add(mapLayout3));
        }
        Unit unit2 = Unit.INSTANCE;
        this.y = new CoversManager(host, this, coversLayout, coversLayout2, arrayList, false, null, 96, null);
        ErrorView errorView = new ErrorView(host);
        this.E = errorView;
        errorView.setVisibility(8);
        errorView.setCallback(new f());
        frameLayout.addView(errorView, -1, -1);
        ToastView toastView = new ToastView(getContext(), getAppConfig());
        this.D = toastView;
        addView(toastView, -1, -1);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        finRefreshLayout.setHeader(new DefaultRefreshHeader(context2, null, 0, 6, null));
        finRefreshLayout.setContent(frameLayout);
        if (Intrinsics.areEqual((Object) getFinAppInfo().getEnableAccessibility(), (Object) true)) {
            this.k = new com.finogeeks.lib.applet.widget.b(activity);
            addView(this.k, 0, new FrameLayout.LayoutParams(-1, -1));
            com.finogeeks.lib.applet.widget.b bVar = this.k;
            if (bVar != null) {
                bVar.bringToFront();
                Unit unit3 = Unit.INSTANCE;
            }
        }
    }

    private final void A() {
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        if (hVar.a() && this.P && getLastSizeForOnResize()[0] != null) {
            int width = getWidth();
            Integer num = getLastSizeForOnResize()[0];
            if (num != null && width == num.intValue()) {
                int height = getHeight();
                Integer num2 = getLastSizeForOnResize()[1];
                if (num2 != null && height == num2.intValue()) {
                    return;
                }
            }
            if (this.R) {
                return;
            }
            getOnResizeRunnable().run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B() {
        a(this, H(), new j(), null, 4, null);
    }

    private final void C() {
        if (this.L) {
            return;
        }
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        if (hVar.d()) {
            this.L = true;
            K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        this.O = null;
        this.E.setVisibility(8);
    }

    private final void E() {
        if (this.N) {
            a(this, "closePageContainer", null, null, null, 12, null);
            this.N = false;
        }
    }

    private final void F() {
        if (this.s != null) {
            return;
        }
        VideoPlayerContainer videoPlayerContainer = new VideoPlayerContainer(this.e0);
        this.s = videoPlayerContainer;
        videoPlayerContainer.setTag(R.id.fin_can_hole_render_type, "videoHole");
        VideoPlayerContainer videoPlayerContainer2 = this.s;
        if (videoPlayerContainer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerContainer");
        }
        videoPlayerContainer2.initWith(this);
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        VideoPlayerContainer videoPlayerContainer3 = this.s;
        if (videoPlayerContainer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerContainer");
        }
        hVar.addToInnerView(videoPlayerContainer3, new FrameLayout.LayoutParams(-1, -2));
        CoversManager coversManager = this.y;
        VideoPlayerContainer videoPlayerContainer4 = this.s;
        if (videoPlayerContainer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerContainer");
        }
        coversManager.a(videoPlayerContainer4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G() throws JSONException {
        String str;
        if (!I()) {
            FLog.d$default("PageCore", "injectPageHtml " + this.h0 + " false", null, 4, null);
            return;
        }
        if (this.M) {
            FLog.d$default("PageCore", "injectPageHtml " + this.h0 + " isPageHtmlInjected=true", null, 4, null);
            return;
        }
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        if (!hVar.d()) {
            StringBuilder sb = new StringBuilder("injectPageHtml ");
            sb.append(this.h0);
            sb.append(" isViewReady=");
            com.finogeeks.lib.applet.p009page.view.webview.h hVar2 = this.i;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            sb.append(hVar2.d());
            FLog.d$default("PageCore", sb.toString(), null, 4, null);
            return;
        }
        File sourceDir = getSourceDir();
        String strJ = com.finogeeks.lib.applet.modules.ext.u.j(this.h0);
        if (com.finogeeks.lib.applet.m.a.a.a(getAppConfig().getAppId())) {
            byte[] bArrA = d1.a(this.e0, strJ, sourceDir.getAbsolutePath());
            if (bArrA != null) {
                str = "javascript:window.injectHtml(document.head, " + new JSONObject().put("content", new String(bArrA, Charsets.UTF_8)) + g4.l;
                FLog.d$default("PageCore", "injectPageHtml " + strJ + ' ' + str, null, 4, null);
            } else {
                str = "";
            }
        } else {
            File file = new File(sourceDir, strJ);
            if (!file.exists()) {
                return;
            }
            str = "javascript:window.injectHtml(document.head, " + new JSONObject().put("content", FilesKt.readText$default(file, null, 1, null)) + g4.l;
            FLog.d$default("PageCore", "injectPageHtml " + strJ + ' ' + str, null, 4, null);
        }
        com.finogeeks.lib.applet.p009page.view.webview.h hVar3 = this.i;
        if (hVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        IJSExecutor.a.a(hVar3, str, null, 2, null);
        this.M = true;
    }

    private final boolean H() {
        Error error = this.O;
        if (Intrinsics.areEqual(error != null ? error.getTitle() : null, this.d0.getString(R.string.fin_applet_page_not_found))) {
            return true;
        }
        Error error2 = this.O;
        return Intrinsics.areEqual(error2 != null ? error2.getTitle() : null, com.finogeeks.lib.applet.modules.ext.u.a(this.d0.getString(R.string.fin_applet_page_not_found_notice), null, 1, null));
    }

    private final boolean I() {
        return getFinContext().getPackageManager().getF();
    }

    private final void J() {
        String string;
        Object obj;
        String str;
        boolean zH = H();
        try {
            JSONObject jSONObject = new JSONObject();
            com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            jSONObject.put("webviewId", hVar.getViewId());
            jSONObject.put("openType", this.i0);
            setPipMode(jSONObject);
            if (!TextUtils.isEmpty(this.h0)) {
                jSONObject.put("path", AppConfig.getPath(this.h0, true));
                JSONObject jSONObject2 = new JSONObject();
                FinAppInfo.StartParams onAppRouteStartParams = getFinContext().getOnAppRouteStartParams();
                if (onAppRouteStartParams != null) {
                    String str2 = onAppRouteStartParams.launchParams;
                    obj = onAppRouteStartParams.referrerInfo;
                    str = str2;
                } else {
                    obj = null;
                    str = null;
                }
                if (str == null || str.length() == 0) {
                    String strSubstringAfter$default = StringsKt.substringAfter$default(this.h0, "?", (String) null, 2, (Object) null);
                    if (strSubstringAfter$default.length() > 0) {
                        Object[] array = StringsKt.split$default((CharSequence) strSubstringAfter$default, new String[]{ContainerUtils.FIELD_DELIMITER}, false, 0, 6, (Object) null).toArray(new String[0]);
                        if (array == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        for (String str3 : (String[]) array) {
                            if (StringsKt.indexOf$default((CharSequence) str3, "=", 0, false, 6, (Object) null) > 0) {
                                List<String> listSplit = new Regex("=").split(str3, 0);
                                jSONObject2.put(listSplit.get(0), listSplit.get(1));
                            }
                        }
                    }
                } else {
                    Object[] array2 = StringsKt.split$default((CharSequence) str, new String[]{ContainerUtils.FIELD_DELIMITER}, false, 0, 6, (Object) null).toArray(new String[0]);
                    if (array2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    for (String str4 : (String[]) array2) {
                        if (StringsKt.indexOf$default((CharSequence) str4, "=", 0, false, 6, (Object) null) > 0) {
                            List<String> listSplit2 = new Regex("=").split(str4, 0);
                            jSONObject2.put(listSplit2.get(0), listSplit2.get(1));
                        }
                    }
                    if (onAppRouteStartParams == null) {
                        Intrinsics.throwNpe();
                    }
                    onAppRouteStartParams.launchParams = null;
                }
                jSONObject.put(SearchIntents.EXTRA_QUERY, jSONObject2);
                if (obj != null) {
                    jSONObject.put("referrerInfo", obj);
                    if (onAppRouteStartParams == null) {
                        Intrinsics.throwNpe();
                    }
                    onAppRouteStartParams.referrerInfo = null;
                }
            }
            if (zH) {
                jSONObject.put("notFound", true);
            }
            string = jSONObject.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "json.toString()");
        } catch (JSONException unused) {
            FLog.e$default("PageCore", "onDomContentLoaded assembly params exception!", null, 4, null);
            string = "{}";
        }
        a(string, zH);
        if ((!Intrinsics.areEqual(this.i0, Performance.EntryName.APP_LAUNCH)) && (!Intrinsics.areEqual(this.i0, "navigateBack"))) {
            a(this.i0, this.h0, getPageId());
        }
    }

    private final void K() {
        if (I()) {
            FLog.d$default("PageCore", "onViewReady " + this.h0, null, 4, null);
            getPackages();
        }
    }

    private final void L() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.c0;
        AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
        String strG = com.finogeeks.lib.applet.modules.ext.u.g(getFinAppInfo().getAppId());
        String appVersion = getFinAppInfo().getAppVersion();
        Integer sequence = getFinAppInfo().getSequence();
        Boolean boolIsGrayVersion = getFinAppInfo().isGrayVersion();
        String frameworkVersion = getFinAppInfo().getFrameworkVersion();
        String groupId = getFinAppInfo().getGroupId();
        String apiServer = this.e0.x().getApiServer();
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        IEventRecorder.a.b(eventRecorder, strG, appVersion, sequence, boolIsGrayVersion, frameworkVersion, groupId, apiServer, String.valueOf(hVar.getViewId()), com.finogeeks.lib.applet.modules.ext.u.m(com.finogeeks.lib.applet.modules.ext.u.l(this.h0)), jCurrentTimeMillis, j2, getFinAppInfo().getFrom(), null, 4096, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        if (this.O != null && I()) {
            getPackages();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppConfig getAppConfig() {
        return this.e0.getAppConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinAppInfo getFinAppInfo() {
        return this.e0.getC();
    }

    private final IFinAppletStateManager getFinAppletStateManager() {
        return this.e0.u().h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinContext getFinContext() {
        return this.e0.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer[] getLastSizeForOnResize() {
        Lazy lazy = this.Q;
        KProperty kProperty = k0[2];
        return (Integer[]) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable getOnResizeRunnable() {
        Lazy lazy = this.S;
        KProperty kProperty = k0[3];
        return (Runnable) lazy.getValue();
    }

    private final void getPackages() {
        com.finogeeks.lib.applet.modules.ext.d.a(this, null, new k(), 1, null);
    }

    private final PageEventHandler getPageEventHandler() {
        Lazy lazy = this.b;
        KProperty kProperty = k0[0];
        return (PageEventHandler) lazy.getValue();
    }

    private final File getSourceDir() {
        File fileB = c1.b(this.d0, getFinAppInfo().getFinStoreConfig().getStoreName(), getFinAppInfo().getFrameworkVersion(), getFinAppInfo().getAppId());
        Intrinsics.checkExpressionValueIsNotNull(fileB, "StorageUtil.getMiniAppSo…inAppInfo.appId\n        )");
        return fileB;
    }

    private final StoreManager getStoreManager() {
        StoreManager.a aVar = StoreManager.n;
        Application application = this.d0.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "activity.application");
        return StoreManager.a.a(aVar, application, false, 2, null);
    }

    public static final /* synthetic */ TextEditorsLayout m(PageCore pageCore) {
        TextEditorsLayout textEditorsLayout = pageCore.o;
        if (textEditorsLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textEditorsLayout");
        }
        return textEditorsLayout;
    }

    private final void setPipMode(JSONObject json) throws JSONException {
        String pipMode = PlayerWindowManager.INSTANCE.getPipMode();
        if (Intrinsics.areEqual(this.i0, "navigateBack") && pipMode.length() > 0) {
            json.put("pipMode", pipMode);
            PlayerWindowManager.INSTANCE.setPipMode("");
        }
        if (Intrinsics.areEqual(this.i0, "navigateBack") && PlayerWindowManager.INSTANCE.isLaunchPipPage(this)) {
            json.put("pipMode", PlayerWindowManager.PIP_MODE_MAX);
        }
        if (!Intrinsics.areEqual(this.i0, "navigateTo") || pipMode.length() <= 0) {
            return;
        }
        json.put("pipMode", pipMode);
        PlayerWindowManager.INSTANCE.setPipMode("");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (!a(event)) {
            return super.dispatchKeyEvent(event);
        }
        if (d()) {
            com.finogeeks.lib.applet.widget.b bVar = this.k;
            if (bVar == null) {
                return true;
            }
            bVar.a(this.j.getWebView(), event);
            return true;
        }
        com.finogeeks.lib.applet.widget.b bVar2 = this.k;
        if (bVar2 == null) {
            return true;
        }
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        bVar2.a(hVar, event);
        return true;
    }

    /* JADX INFO: renamed from: getActivity, reason: from getter */
    public final FragmentActivity getD0() {
        return this.d0;
    }

    /* JADX INFO: renamed from: getAppletXComponentManager, reason: from getter */
    public final com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a getF() {
        return this.f;
    }

    public final CameraCommander getCameraCommander() {
        Lazy lazy = this.h;
        KProperty kProperty = k0[1];
        return (CameraCommander) lazy.getValue();
    }

    /* JADX INFO: renamed from: getCameraLayout, reason: from getter */
    public final CameraLayout getR() {
        return this.r;
    }

    /* JADX INFO: renamed from: getCloseType, reason: from getter */
    public final String getK() {
        return this.K;
    }

    public final long getCurrentInputId() {
        return this.p.b();
    }

    public final String getCurrentPageUserAgent() {
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        return hVar.getSettings().getUserAgentString();
    }

    /* JADX INFO: renamed from: getEmbeddedManager, reason: from getter */
    public final EmbeddedManager getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: getError, reason: from getter */
    public final Error getO() {
        return this.O;
    }

    /* JADX INFO: renamed from: getErrorView, reason: from getter */
    public final ErrorView getE() {
        return this.E;
    }

    /* JADX INFO: renamed from: getFinRefreshLayout, reason: from getter */
    public final FinRefreshLayout getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: getHost, reason: from getter */
    public final Host getE0() {
        return this.e0;
    }

    /* JADX INFO: renamed from: getHtmlWebLayout, reason: from getter */
    public final FinHTMLWebLayout getJ() {
        return this.j;
    }

    public final String getHtmlWebViewUrl() {
        if (d()) {
            return this.j.getUrl();
        }
        return null;
    }

    /* JADX INFO: renamed from: getKeyboardAccessoryManager, reason: from getter */
    public final com.finogeeks.lib.applet.page.n.keyboardaccessory.a getB() {
        return this.B;
    }

    public final com.finogeeks.lib.applet.utils.keyboard.b getKeyboardHeightProvider() {
        return this.e0.A();
    }

    /* JADX INFO: renamed from: getLivePlayerContainer, reason: from getter */
    public final LivePlayerContainer getT() {
        return this.t;
    }

    /* JADX INFO: renamed from: getLivePusherContainer, reason: from getter */
    public final LivePusherContainer getU() {
        return this.u;
    }

    /* JADX INFO: renamed from: getMapLayout$finapplet_release, reason: from getter */
    public final MapLayout getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: getOnAppRouteEvent, reason: from getter */
    public final WebViewEvent getH() {
        return this.H;
    }

    /* JADX INFO: renamed from: getOpenType, reason: from getter */
    public final String getI0() {
        return this.i0;
    }

    /* JADX INFO: renamed from: getPage, reason: from getter */
    public final Page getG0() {
        return this.g0;
    }

    public final int getPageCoreId() {
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        return hVar.getViewId();
    }

    public final List<OnPageDisplayListener> getPageDisplayListeners() {
        return this.c;
    }

    public final int getPageId() {
        return this.g0.getWebViewId();
    }

    public final com.finogeeks.lib.applet.p009page.view.webview.h getPageWebView() {
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        return hVar;
    }

    /* JADX INFO: renamed from: getPath, reason: from getter */
    public final String getH0() {
        return this.h0;
    }

    /* JADX INFO: renamed from: getStartShowTimestamp, reason: from getter */
    public final long getW() {
        return this.W;
    }

    public final TextAreaConfirmBar getTextAreaConfirmBar() {
        return this.C.a();
    }

    /* JADX INFO: renamed from: getTextAreaConfirmBarManager, reason: from getter */
    public final com.finogeeks.lib.applet.page.n.input.b getC() {
        return this.C;
    }

    /* JADX INFO: renamed from: getTextEditorManager, reason: from getter */
    public final com.finogeeks.lib.applet.page.n.input.c getP() {
        return this.p;
    }

    /* JADX INFO: renamed from: getToastView, reason: from getter */
    public final ToastView getD() {
        return this.D;
    }

    public final VideoPlayerContainer getVideoPlayerContainer() {
        VideoPlayerContainer videoPlayerContainer = this.s;
        if (videoPlayerContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerContainer");
        }
        return videoPlayerContainer;
    }

    /* JADX INFO: renamed from: getXComponentContainer, reason: from getter */
    public final FrameLayout getG() {
        return this.g;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar.setTag(null);
        com.finogeeks.lib.applet.p009page.view.webview.h hVar2 = this.i;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar2.destroy();
        com.finogeeks.lib.applet.p009page.view.webview.g webView = this.j.getWebView();
        b(this, "pageonunload", "{}", null, null, 12, null);
        webView.setTag(null);
        webView.destroy();
        this.D.clearCallbacks();
        this.B.onDestroy();
        this.p.onDestroy();
        com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a aVar = this.f;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w2, int h2, int oldw, int oldh) {
        super.onSizeChanged(w2, h2, oldw, oldh);
        y yVar = new y();
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        if (hVar.a() && this.P) {
            yVar.a(100L);
            return;
        }
        getLastSizeForOnResize()[0] = Integer.valueOf(getWidth());
        getLastSizeForOnResize()[1] = Integer.valueOf(getHeight());
        com.finogeeks.lib.applet.p009page.view.webview.h hVar2 = this.i;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        if (hVar2.a()) {
            return;
        }
        com.finogeeks.lib.applet.p009page.view.webview.h hVar3 = this.i;
        if (hVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar3.setOnDomListener(new z(yVar));
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
        if (hasWindowFocus) {
            A();
        }
    }

    public final void setAppletXComponentManager(com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a aVar) {
        this.f = aVar;
    }

    public final void setCloseType(String str) {
        this.K = str;
    }

    public final void setHoldKeyboard(Boolean holdKeyboard) {
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar.setHoldKeyboard(holdKeyboard);
    }

    public final void setMapLayout$finapplet_release(MapLayout mapLayout) {
        this.x = mapLayout;
    }

    public final void setNavigationBarTitle(String title) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Page page = this.g0;
        if (!(page instanceof com.finogeeks.lib.applet.page.b)) {
            page = null;
        }
        com.finogeeks.lib.applet.page.b bVar = (com.finogeeks.lib.applet.page.b) page;
        if (bVar != null) {
            bVar.setNavigationBarTitle(title);
        }
    }

    public final void setOnAppRouteEvent(WebViewEvent webViewEvent) {
        this.H = webViewEvent;
    }

    public final void setOpenType(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.i0 = str;
    }

    public final void setPageCoreResumed(boolean z2) {
        this.U = z2;
    }

    public final void setPageDisplayListeners(List<OnPageDisplayListener> list) {
        this.c = list;
    }

    public final void setPageWebView(com.finogeeks.lib.applet.p009page.view.webview.h hVar) {
        Intrinsics.checkParameterIsNotNull(hVar, "<set-?>");
        this.i = hVar;
    }

    public final void setPath(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.h0 = str;
    }

    public final void setShowForwardMenuByAppletApi(Boolean bool) {
        this.a0 = bool;
    }

    public final void setStartShowTimestamp(long j2) {
        this.W = j2;
    }

    public final void setVideoEmbeddedFullScreen(boolean z2) {
        this.V = z2;
    }

    public final void setVideoPlayerContainer(VideoPlayerContainer videoPlayerContainer) {
        Intrinsics.checkParameterIsNotNull(videoPlayerContainer, "<set-?>");
        this.s = videoPlayerContainer;
    }

    public final void setXComponentContainer(FrameLayout frameLayout) {
        this.g = frameLayout;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    public final boolean u() {
        return j();
    }

    public final void v() {
        if (d()) {
            com.finogeeks.lib.applet.page.a.c(this.d0, this.e0);
        }
    }

    public final void w() {
        a(this.i0);
    }

    public final boolean x() {
        if (!d()) {
            return false;
        }
        this.j.g();
        return true;
    }

    public final void y() {
        setHoldKeyboard(null);
    }

    public final void z() {
        if (d()) {
            com.finogeeks.lib.applet.page.a.e(this.d0, this.e0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(String str, String str2) {
        Host host = this.e0;
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        HostBase.sendToServiceJSBridge$default(host, str, str2, Integer.valueOf(hVar.getViewId()), null, 8, null);
    }

    private final void g(String str, String str2) {
        FLog.d$default("PageCore", "saveInitialRenderingCache params : " + str, null, 4, null);
        try {
            JSONObject jSONObject = new JSONObject(com.finogeeks.lib.applet.modules.ext.u.g(str));
            String string = jSONObject.getString("path");
            String data = jSONObject.getString("data");
            com.finogeeks.lib.applet.d.filestore.i iVarD = getStoreManager().d();
            String strA = com.finogeeks.lib.applet.utils.b0.a(getAppConfig().getAppId() + "render-cache:" + string);
            Intrinsics.checkExpressionValueIsNotNull(strA, "MD5Utils.getMD5String(ap…L_RENDERING_CACHE + path)");
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            iVarD.c(new RenderingCache(strA, data));
            b(str2, new JSONObject().put("errMsg", "saveInitialRenderingCache:ok").toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
            try {
                b(str2, new JSONObject().put("errMsg", "saveInitialRenderingCache:fail").toString());
            } catch (JSONException e3) {
                e3.printStackTrace();
                b(str2, "{\"errMsg\":\"saveInitialRenderingCache:fail\"}");
            }
        }
    }

    public final void d(String params, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a(new a0(params, callback));
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getU() {
        return this.U;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getA0() {
        return this.a0;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getV() {
        return this.V;
    }

    public final boolean j() {
        if (!this.N) {
            return false;
        }
        E();
        return true;
    }

    public final void k() {
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        boolean zA = hVar.a();
        FLog.d$default("PageCore", "onDomContentLoaded path: " + this.h0 + ", isDomContentLoaded : " + zA, null, 4, null);
        if (zA) {
            J();
        }
    }

    public final void l() {
        WebRTCLayout webRTCLayout = this.w;
        if (webRTCLayout != null) {
            webRTCLayout.setVisibility(8);
        }
        v();
        this.p.onPause();
        List<OnPageDisplayListener> list = this.c;
        if (list != null) {
            for (OnPageDisplayListener onPageDisplayListener : list) {
                String str = this.K;
                if (str == null) {
                    str = "";
                }
                onPageDisplayListener.a(str);
            }
        }
    }

    public final void m() {
        if (Intrinsics.areEqual(this.i0, Performance.EntryName.APP_LAUNCH) || Intrinsics.areEqual(this.i0, "reLaunch")) {
            Page page = this.g0;
            if (page instanceof com.finogeeks.lib.applet.page.b) {
                ((com.finogeeks.lib.applet.page.b) page).H();
            }
            J();
        }
    }

    public final void n() {
        this.U = false;
        VideoPlayerContainer videoPlayerContainer = this.s;
        if (videoPlayerContainer != null) {
            if (videoPlayerContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoPlayerContainer");
            }
            videoPlayerContainer.b();
        }
        this.t.a();
        this.u.a();
    }

    public final void o() {
        this.U = true;
        VideoPlayerContainer videoPlayerContainer = this.s;
        if (videoPlayerContainer != null) {
            if (videoPlayerContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoPlayerContainer");
            }
            videoPlayerContainer.c();
        }
        this.t.b();
        this.u.b();
    }

    public final void p() {
        B();
    }

    public final void q() {
        com.finogeeks.lib.applet.modules.ext.d.a(this, null, new x(), 1, null);
        this.W = System.currentTimeMillis();
        A();
        this.P = true;
        WebRTCLayout webRTCLayout = this.w;
        if (webRTCLayout != null) {
            webRTCLayout.setVisibility(0);
        }
        z();
        this.p.onResume();
        List<OnPageDisplayListener> list = this.c;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((OnPageDisplayListener) it.next()).b(this.i0);
            }
        }
        M();
        if (Intrinsics.areEqual(getFinAppInfo().getAppType(), "remoteDebug")) {
            com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            if (hVar.b()) {
                RemoteDebugManager remoteDebugManager = RemoteDebugManager.B;
                com.finogeeks.lib.applet.p009page.view.webview.h hVar2 = this.i;
                if (hVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
                }
                remoteDebugManager.a(String.valueOf(hVar2.getViewId()));
            }
        }
    }

    public final void r() {
        E();
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getN() {
        return this.N;
    }

    public final void t() {
        this.p.f();
    }

    private final void f(String str, String str2) {
        if (this.J) {
            return;
        }
        this.J = true;
        e(str, str2);
    }

    private final void h(String str, String str2) {
        if (this.g0 instanceof com.finogeeks.lib.applet.page.b) {
            String strA = com.finogeeks.lib.applet.modules.ext.q.a(str, "orientation", "");
            if (strA != null && strA.length() != 0) {
                ((com.finogeeks.lib.applet.page.b) this.g0).g0 = strA;
            }
            if (strA != null) {
                int iHashCode = strA.hashCode();
                if (iHashCode != 3005871) {
                    if (iHashCode != 729267099) {
                        if (iHashCode == 1430647483 && strA.equals(AppConfig.PAGE_ORIENTATION_LANDSCAPE)) {
                            this.d0.setRequestedOrientation(11);
                            b(str2, CallbackHandlerKt.apiOkString("setPageOrientation"));
                            return;
                        }
                    } else if (strA.equals(AppConfig.PAGE_ORIENTATION_PORTRAIT)) {
                        this.d0.setRequestedOrientation(1);
                        b(str2, CallbackHandlerKt.apiOkString("setPageOrientation"));
                        return;
                    }
                } else if (strA.equals("auto")) {
                    this.d0.setRequestedOrientation(2);
                    b(str2, CallbackHandlerKt.apiOkString("setPageOrientation"));
                    return;
                }
            }
            this.d0.setRequestedOrientation(1);
            b(str2, CallbackHandlerKt.apiFailString("setPageOrientation"));
        }
    }

    public final boolean d() {
        return this.j.getVisibility() == 0;
    }

    public final boolean e() {
        return this.g0.getI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(PageCore pageCore, String str, String str2, Integer num, ValueCallback valueCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            valueCallback = null;
        }
        pageCore.b(str, str2, num, (ValueCallback<String>) valueCallback);
    }

    private final void d(String str, String str2) {
        if (this.I) {
            return;
        }
        this.I = true;
        e(str, str2);
    }

    public final void c() {
        if (!d() && getAppConfig().isEnablePullDownRefresh(this.h0)) {
            this.b0 = true;
            this.d.setEnabled(true);
        }
    }

    public final void b(String str, String str2, Integer num, ValueCallback<String> valueCallback) {
        this.j.getWebView().sendToWebJSBridge(str, str2, num, valueCallback);
    }

    public final void b() {
        this.b0 = false;
        this.d.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str) {
        c0 c0Var = new c0(str);
        String[] strArr = {PermissionConfig.WRITE_EXTERNAL_STORAGE};
        FragmentActivity fragmentActivity = this.d0;
        String appId = getFinAppInfo().getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
        AppletScopeManager appletScopeManager = new AppletScopeManager(fragmentActivity, appId);
        appletScopeManager.preRequestAuth((String[]) Arrays.copyOf(strArr, 1), new d0(appletScopeManager, strArr, c0Var));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    @Override // com.finogeeks.lib.applet.j.k.a
    public void b(com.finogeeks.lib.applet.p009page.view.webview.h webView, String str, String str2, String str3) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        if (str != null) {
            switch (str) {
                case "custom_event_H5_LOG_MSG":
                    FLog.d$default("PageCore", str2, null, 4, null);
                    break;
                case "custom_event_getImageBase64":
                    getPageEventHandler().a(str, str2);
                    break;
                case "custom_event_viewReady":
                    C();
                    break;
                case "custom_event_PAGE_EVENT":
                    e(str, str2);
                    break;
                case "custom_event_PAGE_SHARE":
                    e("onShareAppMessage", str2);
                    break;
                case "custom_event_DOMContentLoaded":
                    FLog.d$default("PageCore", "custom_event_DOMContentLoaded", null, 4, null);
                    L();
                    if (com.finogeeks.lib.applet.modules.ext.w.b(this.g0)) {
                        k();
                    }
                    e("DOMContentLoaded", str2);
                    webView.setScrollBarEnabled(false, true);
                    this.j.getWebView().setScrollBarEnabled(true, true);
                    break;
                default:
                    e(str, str2);
                    break;
            }
        } else {
            e(str, str2);
        }
        this.j0.b(this, str, str2, str3);
    }

    private final void a(Function1<? super VideoPlayerContainer, Unit> function1) {
        F();
        VideoPlayerContainer videoPlayerContainer = this.s;
        if (videoPlayerContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerContainer");
        }
        function1.invoke(videoPlayerContainer);
    }

    private final void c(long j2) {
        IEventRecorder.a.d(CommonKt.getEventRecorder(), com.finogeeks.lib.applet.modules.ext.u.g(getFinAppInfo().getAppId()), getFinAppInfo().getAppVersion(), getFinAppInfo().getSequence(), getFinAppInfo().isGrayVersion(), getFinAppInfo().getFrameworkVersion(), getFinAppInfo().getGroupId(), this.e0.x().getApiServer(), j2, getFinAppInfo().getFrom(), null, 512, null);
    }

    public final void a(String openType) {
        byte[] bArrC;
        Intrinsics.checkParameterIsNotNull(openType, "openType");
        this.i0 = openType;
        if (I()) {
            return;
        }
        String path = AppConfig.getPath(this.h0, true);
        Intrinsics.checkExpressionValueIsNotNull(path, "AppConfig.getPath(path, true)");
        String miniAppSourcePath = getAppConfig().getMiniAppSourcePath(getContext());
        Intrinsics.checkExpressionValueIsNotNull(miniAppSourcePath, "appConfig.getMiniAppSourcePath(context)");
        String str = com.finogeeks.lib.applet.utils.s.l(miniAppSourcePath) + File.separator;
        if (com.finogeeks.lib.applet.m.a.a.a(getAppConfig().getAppId())) {
            Package packageB = getFinContext().getPackageManager().b(this.h0);
            if (packageB == null) {
                getFinContext().getPackageManager().a();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(miniAppSourcePath);
            sb.append(packageB != null ? packageB.getName() : null);
            sb.append(c1.a);
            bArrC = com.finogeeks.lib.applet.m.a.a.c(com.finogeeks.lib.applet.m.a.a.b(sb.toString()), path);
        } else {
            bArrC = null;
        }
        File file = new File(miniAppSourcePath, path);
        if (!file.exists() && bArrC == null) {
            a(Error.ErrorCodePageNotFound, com.finogeeks.lib.applet.modules.ext.u.a(this.d0.getString(R.string.fin_applet_page_not_found_notice), null, 1, null));
            return;
        }
        String strE = com.finogeeks.lib.applet.utils.s.e(file);
        StringBuilder sb2 = new StringBuilder("loadContent ");
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        sb2.append(hVar);
        sb2.append(", BaseURL: ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(strE.length());
        FLog.d$default("PageCore", sb2.toString(), null, 4, null);
        if (Intrinsics.areEqual("reLaunch", openType) || Intrinsics.areEqual("redirectTo", openType)) {
            this.F = true;
        }
        if (bArrC != null) {
            String str2 = new String(bArrC, Charsets.UTF_8);
            com.finogeeks.lib.applet.p009page.view.webview.h hVar2 = this.i;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            String newHTML = hVar2.a(str2, (JSONObject) null, (JSONObject) null, (JSONObject) null);
            com.finogeeks.lib.applet.p009page.view.webview.h hVar3 = this.i;
            if (hVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            Intrinsics.checkExpressionValueIsNotNull(newHTML, "newHTML");
            hVar3.loadDataWithBaseURL(str, newHTML, "text/html", "UTF-8", null);
        } else {
            String text$default = FilesKt.readText$default(file, null, 1, null);
            com.finogeeks.lib.applet.p009page.view.webview.h hVar4 = this.i;
            if (hVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            String newHTML2 = hVar4.a(text$default, (JSONObject) null, (JSONObject) null, (JSONObject) null);
            com.finogeeks.lib.applet.p009page.view.webview.h hVar5 = this.i;
            if (hVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            Intrinsics.checkExpressionValueIsNotNull(newHTML2, "newHTML");
            hVar5.loadDataWithBaseURL(str, newHTML2, "text/html", "UTF-8", null);
        }
        if (Intrinsics.areEqual("reLaunch", openType) || Intrinsics.areEqual("redirectTo", openType)) {
            this.j.setNeedClearWebViewHistory(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public final void c(String str) {
        String str2 = this.i0;
        int iHashCode = str2.hashCode();
        if (iHashCode != -1470534714) {
            if (iHashCode == 1281994036 && str2.equals(Performance.EntryName.APP_LAUNCH)) {
                d("onAppRoute", str);
            } else {
                e("onAppRoute", str);
            }
        } else if (str2.equals("reLaunch")) {
            f("onAppRoute", str);
        } else {
            e("onAppRoute", str);
        }
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        this.H = new WebViewEvent("onAppRoute", str, hVar.getViewId());
    }

    public final boolean g() {
        return (this.l == null || this.m == null) ? false : true;
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.i$b */
    /* JADX INFO: compiled from: PageCore.kt */
    public static final class b implements com.finogeeks.lib.applet.page.view.webview.j.a {
        b() {
        }

        private final void a() {
            if (PageCore.this.getD0().isDestroyed()) {
                return;
            }
            if (com.finogeeks.lib.applet.webview.b.a.a(PageCore.this.getD0(), Boolean.valueOf(PageCore.this.getE0().getFinAppConfig().isDisableTbs()), PageCore.this.getFinAppInfo().isDisableTbs())) {
                HostBase.sendToServiceJSBridge$default(PageCore.this.getE0(), "onWindowInjected", new JSONObject().put("isCanvasEmbedSupported", FinCanvasManager.f.a(PageCore.this.getD0()).getB()).toString(), null, null, 12, null);
            } else {
                HostBase.sendToServiceJSBridge$default(PageCore.this.getE0(), "onWindowInjected", new JSONObject().put("isCanvasEmbedSupported", false).toString(), null, null, 12, null);
            }
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void a(com.finogeeks.lib.applet.i.domain.b bVar, String str) {
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void b(IWebView webView, String url) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(url, "url");
            a();
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void a(IWebView webView, String url) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(url, "url");
            a();
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void a(IWebView webView, String url, boolean z) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(url, "url");
            FLog.d$default("PageCore", "doUpdateVisitedHistory url : " + url, null, 4, null);
            if (PageCore.this.F) {
                PageCore.this.getPageWebView().clearHistory();
                PageCore.this.F = false;
            }
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void a(IWebView webView, String str, boolean z, int i, String str2) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            FLog.d$default("PageCore", "pageWebView webViewClient onReceivedError : " + str + ", " + z + ", " + i + ", " + str2, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.page.view.webview.j.a
        public void a(IWebView webView, WebResourceRequest request, WebResourceResponse response) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Intrinsics.checkParameterIsNotNull(request, "request");
            Intrinsics.checkParameterIsNotNull(response, "response");
            FLog.d$default("PageCore", "pageWebView webViewClient onReceivedHttpError", null, 4, null);
        }
    }

    public final void c(String str, ICallback iCallback) {
        NativeView nativeView = this.q;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        if (iCallback == null) {
            Intrinsics.throwNpe();
        }
        nativeView.a(str, iCallback);
    }

    private final void c(String str, String str2) {
        FLog.d$default("PageCore", "getInitialRenderingCache params : " + str, null, 4, null);
        try {
            String string = new JSONObject(com.finogeeks.lib.applet.modules.ext.u.g(str)).getString("path");
            com.finogeeks.lib.applet.d.filestore.i iVarD = getStoreManager().d();
            String strA = com.finogeeks.lib.applet.utils.b0.a(getAppConfig().getAppId() + "render-cache:" + string);
            Intrinsics.checkExpressionValueIsNotNull(strA, "MD5Utils.getMD5String(ap…L_RENDERING_CACHE + path)");
            RenderingCache renderingCacheE = iVarD.e(strA);
            a(this, "onInitialRenderingCacheReady", renderingCacheE != null ? renderingCacheE.getData() : null, null, null, 12, null);
            b(str2, new JSONObject().put("errMsg", "getInitialRenderingCache:ok").toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
            try {
                b(str2, new JSONObject().put("errMsg", "getInitialRenderingCache:fail").toString());
            } catch (JSONException e3) {
                e3.printStackTrace();
                b(str2, "{\"errMsg\":\"getInitialRenderingCache:fail\"}");
            }
        }
    }

    public final void b(String str, String str2) {
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        IJSExecutor.a.a(hVar, "javascript:FinChatJSBridge.invokeCallbackHandler(" + str + ',' + str2 + g4.l, null, 2, null);
    }

    public final void b(String str, ICallback iCallback) {
        LivePusherContainer livePusherContainer = this.u;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        if (iCallback == null) {
            Intrinsics.throwNpe();
        }
        livePusherContainer.a(str, iCallback);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0066  */
    private final void b(JSONObject jSONObject, String str) {
        String absolutePath;
        String imageUrl = jSONObject.optString("imageUrl");
        String strOptString = jSONObject.optString("imageBase64");
        if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) strOptString)) {
            String absolutePath2 = new File(AppletTempDirProvider.INSTANCE.createByAppConfig(this.d0, getAppConfig()).getDirForWrite(), "tmp_" + com.finogeeks.lib.applet.utils.b0.a(UUID.randomUUID().toString())).getAbsolutePath();
            if (com.finogeeks.lib.applet.utils.j.a(strOptString)) {
                strOptString = com.finogeeks.lib.applet.utils.j.b(strOptString);
            }
            File fileA = com.finogeeks.lib.applet.utils.j.a(strOptString, absolutePath2);
            if (fileA == null) {
                absolutePath = null;
            } else {
                if (!fileA.exists()) {
                    fileA = null;
                }
                if (fileA != null) {
                    absolutePath = fileA.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
            }
            imageUrl = com.finogeeks.lib.applet.modules.ext.u.g(absolutePath);
        } else {
            Intrinsics.checkExpressionValueIsNotNull(imageUrl, "imageUrl");
            if (!StringsKt.startsWith$default(imageUrl, "http", false, 2, (Object) null)) {
                if (StringsKt.startsWith$default(imageUrl, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
                    imageUrl = com.finogeeks.lib.applet.modules.ext.u.g(FinAppProcessClient.INSTANCE.getAppletProcessApiManager().getFinFileAbsolutePath(imageUrl));
                } else {
                    File sourceFile = getAppConfig().getMiniAppSourcePendingFile(this.d0, imageUrl);
                    if (sourceFile.exists()) {
                        Intrinsics.checkExpressionValueIsNotNull(sourceFile, "sourceFile");
                        imageUrl = sourceFile.getAbsolutePath();
                    } else if (com.finogeeks.lib.applet.m.a.a.a(getFinAppInfo().getAppId())) {
                        File fileC = d1.c(this.e0, imageUrl);
                        if (!fileC.exists()) {
                            fileC = null;
                        }
                        imageUrl = com.finogeeks.lib.applet.modules.ext.u.g(fileC != null ? fileC.getAbsolutePath() : null);
                    } else {
                        imageUrl = "";
                    }
                }
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(imageUrl, "mediaUrl");
        if (imageUrl.length() == 0) {
            b(str, new JSONObject().put("errMsg", "showImageOperateSheet:fail imagePath error").toString());
            return;
        }
        AppletInteractionHandler appletInteractionHandler = FinAppProcessClient.INSTANCE.getAppletInteractionHandler();
        if (appletInteractionHandler != null && com.finogeeks.lib.applet.utils.o.a.a(appletInteractionHandler, "mediaLongPressed")) {
            FinMediaInfo finMediaInfo = new FinMediaInfo(FinMediaType.IMAGE, imageUrl);
            FragmentActivity fragmentActivity = this.d0;
            String appId = getFinAppInfo().getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
            if (appletInteractionHandler.mediaLongPressed(fragmentActivity, appId, finMediaInfo)) {
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        FragmentActivity fragmentActivity2 = this.d0;
        arrayList.add(new BottomSheetMenuItem(fragmentActivity2, 0, fragmentActivity2.getString(R.string.fin_applet_save_image), (Drawable) null));
        FragmentActivity fragmentActivity3 = this.d0;
        arrayList.add(new BottomSheetMenuItem(fragmentActivity3, 1, fragmentActivity3.getString(R.string.fin_applet_cancel), (Drawable) null));
        new BottomSheet.Builder(this.d0, ThemeModeUtil.getBottomSheetStyle(FinAppEnv.INSTANCE.getFinAppConfig().getUiConfig(), this.d0)).setMenuItems(arrayList).setListener(new g0(imageUrl)).create().show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(PageCore pageCore, String str, String str2, Integer num, ValueCallback valueCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            valueCallback = null;
        }
        pageCore.a(str, str2, num, (ValueCallback<String>) valueCallback);
    }

    public final void a(String str, String str2, Integer num, ValueCallback<String> valueCallback) {
        com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
        }
        hVar.sendToPageJSBridge(str, str2, num, valueCallback);
    }

    public final boolean a(KeyEvent keyEvent) {
        com.finogeeks.lib.applet.widget.b bVar;
        if (!Intrinsics.areEqual((Object) getFinAppInfo().getEnableAccessibility(), (Object) true) || (bVar = this.k) == null || bVar == null) {
            return false;
        }
        return bVar.a(keyEvent);
    }

    public final void b(long j2) {
        this.C.b();
        this.B.a(j2);
    }

    public final void b(String str) {
        Handler handler;
        if (this.l == null) {
            this.l = new Handler(Looper.getMainLooper());
        }
        Runnable runnable = this.m;
        if (runnable != null && (handler = this.l) != null) {
            handler.removeCallbacks(runnable);
        }
        if (this.n == null && str != null) {
            this.n = str;
        }
        v vVar = new v();
        Handler handler2 = this.l;
        if (handler2 != null) {
            handler2.postDelayed(vVar, 100L);
        }
        this.m = vVar;
    }

    public final void b(OnPageDisplayListener listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        List<OnPageDisplayListener> list = this.c;
        if (list != null) {
            list.remove(listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, String str) {
        Error error = new Error(i2, str, str);
        this.O = error;
        getFinAppletStateManager().a(this, error);
    }

    public final void a(boolean z2, String str) {
        this.D.show(z2, str);
    }

    public final void a(String event, String str) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        this.D.hide(event, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:172:0x0400  */
    /* JADX WARN: Code duplicated, block: B:174:0x0404  */
    /* JADX WARN: Code duplicated, block: B:210:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:212:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:275:0x063a  */
    /* JADX WARN: Code duplicated, block: B:277:0x064e  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.finogeeks.lib.applet.j.k.a
    public void a(com.finogeeks.lib.applet.p009page.view.webview.h webView, String str, String str2, String str3) throws JSONException {
        WebRTCLayout webRTCLayout;
        MapLayout mapLayout;
        com.finogeeks.lib.applet.p009page.view.webview.h hVar;
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        if (str != null) {
            HashMap map = null;
            HashMap map2 = null;
            switch (str.hashCode()) {
                case -2108458179:
                    if (str.equals("saveInitialRenderingCache")) {
                        g(str2, str3);
                    }
                    break;
                case -2058376642:
                    if (str.equals("hideNativeView")) {
                        this.q.a(str2, str3);
                    }
                    break;
                case -2008181454:
                    if (str.equals("insertKeyboardAccessory")) {
                        this.B.a(getKeyboardHeightProvider().getC(), str2, str3);
                    }
                    break;
                case -1923828278:
                    if (str.equals("showLivePlayer")) {
                        this.t.b(str2, str3);
                    }
                    break;
                case -1914996688:
                    if (str.equals("showLivePusher")) {
                        this.u.b(str2, str3);
                    }
                    break;
                case -1689215420:
                    str.equals("buttonOpenTypeEvent");
                    break;
                case -1538334289:
                    if (str.equals("showMultiPickerView")) {
                        g1.a(500L, new r(str2, str3));
                    }
                    break;
                case -1501472096:
                    if (str.equals("adComponentEvent")) {
                        Event event = new Event(str, str2, str3);
                        t tVar = new t();
                        com.finogeeks.lib.applet.api.c cVarN = this.e0.n();
                        hVar = this.i;
                        if (hVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
                        }
                        cVarN.a(event, hVar.getPageJSBridge(), tVar);
                    }
                    break;
                case -1455337536:
                    if (str.equals("destroyAdComponent")) {
                        Event event2 = new Event(str, str2, str3);
                        t tVar2 = new t();
                        com.finogeeks.lib.applet.api.c cVarN2 = this.e0.n();
                        hVar = this.i;
                        if (hVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
                        }
                        cVarN2.a(event2, hVar.getPageJSBridge(), tVar2);
                    }
                    break;
                case -1416008370:
                    if (str.equals("updateCamera")) {
                        if (this.e.getD()) {
                            getCameraCommander().a(str2, str3);
                        } else {
                            this.r.a(str2, str3);
                        }
                    }
                    break;
                case -1415962751:
                    if (str.equals("updateCanvas")) {
                        this.v.updateCanvas(str2, str3);
                    }
                    break;
                case -1329142020:
                    if (str.equals("removeCanvas")) {
                        this.v.removeCanvas(str2, str3);
                    }
                    break;
                case -1321203688:
                    if (str.equals("removeVideoPlayer")) {
                        a(new p(str2, str3));
                    }
                    break;
                case -1314177483:
                    if (str.equals("updateTraceEvents")) {
                        String events = new Event(str, str2, str3).getParam().optString(com.umeng.analytics.pro.f.ax);
                        AppletTraceModule appletTraceModuleI = this.e0.I();
                        Intrinsics.checkExpressionValueIsNotNull(events, "events");
                        appletTraceModuleI.a(events);
                    }
                    break;
                case -1217342277:
                    if (str.equals("updateScrollView")) {
                        this.y.k(str2, str3);
                    }
                    break;
                case -1139853057:
                    if (str.equals("pageContainerState")) {
                        this.N = new Event(str, str2, str3).getParam().optBoolean("show");
                    }
                    break;
                case -889781982:
                    if (str.equals("updateKeyboardAccessory")) {
                        this.B.b(str2, str3);
                    }
                    break;
                case -885048637:
                    if (str.equals("insertVideoPlayer")) {
                        a(new m(str2, str3));
                    }
                    break;
                case -859225905:
                    if (str.equals("addPerformance")) {
                        Event event3 = new Event(str, str2, str3);
                        PerformanceModule performanceModule = new PerformanceModule(this.e0);
                        JSONObject param = event3.getParam();
                        Intrinsics.checkExpressionValueIsNotNull(param, "e.param");
                        performanceModule.invoke(str, param, (ICallback) null);
                    }
                    break;
                case -729442919:
                    if (str.equals("invokeNativeViewTask")) {
                        this.q.b(str2, str3);
                    }
                    break;
                case -716220648:
                    if (str.equals("operateVideoPlayer")) {
                        a(new o(str2, str3));
                    }
                    break;
                case -600682809:
                    if (str.equals("removeKeyboardAccessory")) {
                        this.B.a(str2, str3);
                    }
                    break;
                case -599280660:
                    if (str.equals("elementClick")) {
                        c(new Event(str, str2, str3).getParam().optLong("timestamp"));
                    }
                    break;
                case -593935231:
                    if (str.equals("updateInput")) {
                        this.p.f(str2, str3);
                    }
                    break;
                case -539721009:
                    if (str.equals("removeNativeInput")) {
                        this.p.c(str2, str3);
                    }
                    break;
                case -506641258:
                    if (str.equals("updateLivePlayer")) {
                        this.t.c(str2, str3);
                    }
                    break;
                case -497809668:
                    if (str.equals("updateLivePusher")) {
                        this.u.c(str2, str3);
                    }
                    break;
                case -369927611:
                    if (str.equals("removeWebRTCAudio")) {
                        webRTCLayout = this.w;
                        if (webRTCLayout != null) {
                            webRTCLayout.a(str, str2, str3);
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                    break;
                case -350891286:
                    if (str.equals("removeWebRTCVideo")) {
                        webRTCLayout = this.w;
                        if (webRTCLayout != null) {
                            webRTCLayout.a(str, str2, str3);
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                    break;
                case -348232188:
                    if (str.equals("showKeyboard")) {
                        this.p.b(str2, str3);
                    }
                    break;
                case -190555469:
                    if (str.equals("updateVideoPlayer")) {
                        a(new n(str2, str3));
                    }
                    break;
                case -156505829:
                    if (str.equals("animateCoverView")) {
                        this.y.a(str2, str3);
                    }
                    break;
                case -133408421:
                    if (str.equals("updateTextView")) {
                        this.y.l(str2, str3);
                    }
                    break;
                case -46858492:
                    if (str.equals("getInitialRenderingCache")) {
                        c(str2, str3);
                    }
                    break;
                case 54158901:
                    if (str.equals("removeNativeTextArea")) {
                        this.p.g(str2, str3);
                    }
                    break;
                case 66227440:
                    if (str.equals("insertWebRTCAudio")) {
                        webRTCLayout = this.w;
                        if (webRTCLayout != null) {
                            webRTCLayout.a(str, str2, str3);
                            Unit unit3 = Unit.INSTANCE;
                        }
                    }
                    break;
                case 85263765:
                    if (str.equals("insertWebRTCVideo")) {
                        webRTCLayout = this.w;
                        if (webRTCLayout != null) {
                            webRTCLayout.a(str, str2, str3);
                            Unit unit4 = Unit.INSTANCE;
                        }
                    }
                    break;
                case 119255651:
                    if (str.equals("updateMultiPickerView")) {
                        PickerHelper pickerHelper = PickerHelper.c;
                        Context context = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        pickerHelper.e(context, str2, str3, this);
                    }
                    break;
                case 172924720:
                    if (str.equals("showPickerView")) {
                        g1.a(500L, new q(str2, str3));
                    }
                    break;
                case 197266172:
                    if (str.equals("updateNativeMap")) {
                        mapLayout = this.x;
                        if (mapLayout != null) {
                            mapLayout.a(str, str2, str3);
                            Unit unit5 = Unit.INSTANCE;
                        }
                    }
                    break;
                case 199960297:
                    if (str.equals("textarea_showKeyboard")) {
                        this.p.e(str2, str3);
                    }
                    break;
                case 229295871:
                    if (str.equals("setPageOrientation")) {
                        h(str2, str3);
                    }
                    break;
                case 278315838:
                    if (str.equals("insertCamera")) {
                        PlayerWindowManager.INSTANCE.closeLivePusherPipMode(this.e0);
                        if (PlayerWindowManager.INSTANCE.getLivePusherInPipMode() != null) {
                            postDelayed(new l(str2, str3), 800L);
                        } else {
                            CameraLayout.b(this.r, str2, str3, null, 4, null);
                        }
                    }
                    break;
                case 278361457:
                    if (str.equals("insertCanvas")) {
                        this.v.insertCanvas(str2, str3);
                    }
                    break;
                case 284275371:
                    if (str.equals("insertScrollView")) {
                        this.y.e(str2, str3);
                    }
                    break;
                case 319550283:
                    if (str.equals("insertTextView")) {
                        this.y.f(str2, str3);
                    }
                    break;
                case 327412695:
                    if (str.equals("updateImageView")) {
                        this.y.j(str2, str3);
                    }
                    break;
                case 347617535:
                    if (str.equals("base64ToTempFilePath")) {
                        com.finogeeks.lib.applet.api.c cVarN3 = this.e0.n();
                        Event event4 = new Event(str, str2, str3);
                        com.finogeeks.lib.applet.p009page.view.webview.h hVar2 = this.i;
                        if (hVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
                        }
                        cVarN3.b(event4, hVar2.getPageJSBridge());
                    }
                    break;
                case 403372601:
                    if (str.equals("showNativeView")) {
                        this.q.c(str2, str3);
                    }
                    break;
                case 461350968:
                    if (str.equals("pageSelectText")) {
                        JSONObject paramsObj = new Event(str, str2, str3).getParam();
                        Intrinsics.checkExpressionValueIsNotNull(paramsObj, "paramsObj");
                        a(paramsObj, str3);
                    }
                    break;
                case 590927210:
                    if (str.equals("updateNativeInput")) {
                        this.p.a(str2, str3);
                    }
                    break;
                case 760720608:
                    if (str.equals("updateWebRTCAudio")) {
                        webRTCLayout = this.w;
                        if (webRTCLayout != null) {
                            webRTCLayout.a(str, str2, str3);
                            Unit unit6 = Unit.INSTANCE;
                        }
                    }
                    break;
                case 779756933:
                    if (str.equals("updateWebRTCVideo")) {
                        webRTCLayout = this.w;
                        if (webRTCLayout != null) {
                            webRTCLayout.a(str, str2, str3);
                            Unit unit7 = Unit.INSTANCE;
                        }
                    }
                    break;
                case 950365405:
                    if (str.equals("updateNativeMapMarkers")) {
                        mapLayout = this.x;
                        if (mapLayout != null) {
                            mapLayout.a(str, str2, str3);
                            Unit unit8 = Unit.INSTANCE;
                        }
                    }
                    break;
                case 960671466:
                    if (str.equals("removeHTMLWebView")) {
                        FinHTMLWebLayout.a(this.j, "about:blank", (Map) null, 2, (Object) null);
                        this.j.setVisibility(8);
                        b(str3, CallbackHandlerKt.apiFailString("removeHTMLWebView"));
                    }
                    break;
                case 1065964361:
                    if (str.equals("hideKeyboard")) {
                        this.p.a();
                    }
                    break;
                case 1101489846:
                    if (str.equals("removeScrollView")) {
                        this.y.h(str2, str3);
                    }
                    break;
                case 1103351201:
                    if (str.equals("removeNativeMap")) {
                        mapLayout = this.x;
                        if (mapLayout != null) {
                            mapLayout.a(str, str2, str3);
                            Unit unit9 = Unit.INSTANCE;
                        }
                    }
                    break;
                case 1233497724:
                    if (str.equals("removeImageView")) {
                        this.y.g(str2, str3);
                    }
                    break;
                case 1354084108:
                    if (str.equals("insertNativeMap")) {
                        mapLayout = this.x;
                        if (mapLayout != null) {
                            mapLayout.a(str, str2, str3);
                            Unit unit10 = Unit.INSTANCE;
                        }
                    }
                    break;
                case 1373020601:
                    if (str.equals("showImageOperateSheet")) {
                        JSONObject paramsObj2 = new Event(str, str2, str3).getParam();
                        Intrinsics.checkExpressionValueIsNotNull(paramsObj2, "paramsObj");
                        b(paramsObj2, str3);
                    }
                    break;
                case 1396826517:
                    if (str.equals("insertHTMLWebView")) {
                        JSONObject param2 = new Event(str, str2, str3).getParam();
                        String src = param2.optString("src");
                        if (com.finogeeks.lib.applet.modules.ext.u.d(src)) {
                            src = URLDecoder.decode(src);
                        }
                        String strOptString = param2.optString("header", "");
                        if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) strOptString)) {
                            map = new HashMap();
                            JSONObject jSONObject = new JSONObject(strOptString);
                            Iterator<String> keys = jSONObject.keys();
                            Intrinsics.checkExpressionValueIsNotNull(keys, "keys");
                            while (keys.hasNext()) {
                                String key = keys.next();
                                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                String strOptString2 = jSONObject.optString(key);
                                Intrinsics.checkExpressionValueIsNotNull(strOptString2, "headerJson.optString(key)");
                                map.put(key, strOptString2);
                            }
                        }
                        AppletHTMLWebViewHandler appletHTMLWebViewHandler = FinAppProcessClient.INSTANCE.getAppletHTMLWebViewHandler();
                        if (appletHTMLWebViewHandler != null && com.finogeeks.lib.applet.utils.o.a.a(appletHTMLWebViewHandler, "webViewWillLoad")) {
                            FragmentActivity fragmentActivity = this.d0;
                            String appId = getFinAppInfo().getAppId();
                            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
                            appletHTMLWebViewHandler.webViewWillLoad(fragmentActivity, appId, this.j.getWebView());
                        }
                        com.finogeeks.lib.applet.page.a.a(this.d0, this.e0);
                        try {
                            FinHTMLWebLayout finHTMLWebLayout = this.j;
                            Intrinsics.checkExpressionValueIsNotNull(src, "src");
                            finHTMLWebLayout.a(src, map);
                            b();
                            e("insertHTMLWebView", str2);
                            b(str3, CallbackHandlerKt.apiOkString("insertHTMLWebView"));
                        } catch (Throwable th) {
                            th.printStackTrace();
                            b(str3, CallbackHandlerKt.apiFailString("insertHTMLWebView"));
                        }
                    }
                    break;
                case 1484230631:
                    if (str.equals("insertImageView")) {
                        this.y.d(str2, str3);
                    }
                    break;
                case 1508552974:
                    if (str.equals("updateXComponent")) {
                        if (str2 != null) {
                            try {
                                if (str2.length() == 0) {
                                    b(str3, CallbackHandlerKt.apiFailString("updateXComponent"));
                                } else {
                                    XComponentParams xComponentParamsA = XComponentParams.INSTANCE.a(str2, getFinAppInfo(), this.h0);
                                    if (xComponentParamsA == null) {
                                        b(str3, CallbackHandlerKt.apiFailString("updateXComponent"));
                                    } else {
                                        com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a aVar = this.f;
                                        AppletXComponentHandler appletXComponentHandlerB = aVar != null ? aVar.b(xComponentParamsA.getXComponentId()) : null;
                                        if (appletXComponentHandlerB == null) {
                                            b(str3, CallbackHandlerKt.apiFailString("updateXComponent"));
                                        } else {
                                            appletXComponentHandlerB.updateXComponentViewLayout$finapplet_release(xComponentParamsA);
                                            appletXComponentHandlerB.setXParams$finapplet_release(xComponentParamsA);
                                            appletXComponentHandlerB.updateXComponent(xComponentParamsA, this.d0, appletXComponentHandlerB.getXComponentView());
                                            b(str3, CallbackHandlerKt.apiOkString("updateXComponent"));
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                FLog.e("PageCore", "updateXComponent", e2);
                                b(str3, CallbackHandlerKt.apiFailString("updateXComponent"));
                                return;
                            }
                        } else {
                            b(str3, CallbackHandlerKt.apiFailString("updateXComponent"));
                        }
                    }
                    break;
                case 1630368510:
                    if (str.equals("showDatePickerView")) {
                        g1.a(500L, new s(str2, str3));
                    }
                    break;
                case 1696935446:
                    if (str.equals("removeTextView")) {
                        this.y.i(str2, str3);
                    }
                    break;
                case 1812190865:
                    if (str.equals("removeLivePlayer")) {
                        this.t.a(str2, str3);
                    }
                    break;
                case 1820559621:
                    if (str.equals("updateNativeView")) {
                        this.q.d(str2, str3);
                    }
                    break;
                case 1821022455:
                    if (str.equals("removeLivePusher")) {
                        this.u.a(str2, str3);
                    }
                    break;
                case 2006231220:
                    if (str.equals("getRegionData")) {
                        PickerHelper pickerHelper2 = PickerHelper.c;
                        Context context2 = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                        Pair<String, String> pairA = pickerHelper2.a(context2, str2);
                        JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk("getRegionData");
                        jSONObjectApiOk.put("data", pairA.getFirst());
                        if (pairA.getSecond().length() > 0) {
                            jSONObjectApiOk.put("type", pairA.getSecond());
                        }
                        b(str3, jSONObjectApiOk.toString());
                    }
                    break;
                case 2056147708:
                    if (str.equals("textarea_updateInput")) {
                        this.p.h(str2, str3);
                    }
                    break;
                case 2061715898:
                    if (str.equals("updateNativeTextArea")) {
                        this.p.d(str2, str3);
                    }
                    break;
                case 2091319685:
                    if (str.equals("updateHTMLWebView")) {
                        JSONObject param3 = new Event(str, str2, str3).getParam();
                        String src2 = param3.optString("src");
                        if (com.finogeeks.lib.applet.modules.ext.u.d(src2)) {
                            src2 = URLDecoder.decode(src2);
                        }
                        String strOptString3 = param3.optString("header", "");
                        if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) strOptString3)) {
                            map2 = new HashMap();
                            JSONObject jSONObject2 = new JSONObject(strOptString3);
                            Iterator<String> keys2 = jSONObject2.keys();
                            Intrinsics.checkExpressionValueIsNotNull(keys2, "keys");
                            while (keys2.hasNext()) {
                                String key2 = keys2.next();
                                Intrinsics.checkExpressionValueIsNotNull(key2, "key");
                                String strOptString4 = jSONObject2.optString(key2);
                                Intrinsics.checkExpressionValueIsNotNull(strOptString4, "headerJson.optString(key)");
                                map2.put(key2, strOptString4);
                            }
                        }
                        com.finogeeks.lib.applet.page.a.a(this.d0, this.e0);
                        try {
                            FinHTMLWebLayout finHTMLWebLayout2 = this.j;
                            Intrinsics.checkExpressionValueIsNotNull(src2, "src");
                            finHTMLWebLayout2.a(src2, map2);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            b(str3, CallbackHandlerKt.apiFailString("updateHTMLWebView"));
                        }
                    }
                    break;
                case 2094081245:
                    if (str.equals("showAdComponent")) {
                        Event event5 = new Event(str, str2, str3);
                        t tVar3 = new t();
                        com.finogeeks.lib.applet.api.c cVarN4 = this.e0.n();
                        hVar = this.i;
                        if (hVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
                        }
                        cVarN4.a(event5, hVar.getPageJSBridge(), tVar3);
                    }
                    break;
            }
            return;
        }
        this.j0.a(this, str, str2, str3);
    }

    private final void a(String str, boolean z2) {
        a(z2, new e0(str), new f0(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void a(PageCore pageCore, boolean z2, Function0 function0, Function0 function1, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        pageCore.a(z2, (Function0<Unit>) function0, (Function0<Unit>) function1);
    }

    private final void a(boolean z2, Function0<Unit> function0, Function0<Unit> function1) {
        if (!this.f0.getD()) {
            if (function1 != null) {
                function1.invoke();
            }
        } else {
            if (!I()) {
                function0.invoke();
                return;
            }
            if (this.T) {
                function0.invoke();
            } else if (z2) {
                function0.invoke();
            } else if (function1 != null) {
                function1.invoke();
            }
        }
    }

    private final void a(String str, String str2, int i2) {
        IAppletPerformanceManager performanceManager = getFinContext().getPerformanceManager();
        Performance performance = new Performance("navigation", Performance.EntryName.ROUTE);
        performance.setTag(str2);
        performance.setStartTime(Long.valueOf(System.currentTimeMillis()));
        performance.setNavigationType(str);
        performance.setNavigationStart(Long.valueOf(System.currentTimeMillis()));
        performance.setPath(AppConfig.getPath(str2));
        performance.setPageId(Integer.valueOf(i2));
        performanceManager.traceEventEnd(performance);
    }

    public final void a(String str, ICallback iCallback) {
        LivePlayerContainer livePlayerContainer = this.t;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        if (iCallback == null) {
            Intrinsics.throwNpe();
        }
        livePlayerContainer.a(str, iCallback);
    }

    private final void a(JSONObject jSONObject, String str) {
        Boolean boolValueOf;
        String strOptString = jSONObject.optString("selectedText");
        if (strOptString == null || strOptString.length() == 0) {
            b(str, new JSONObject().put("errMsg", "pageSelectText:fail selectedText is empty").toString());
            return;
        }
        AppletInteractionHandler appletInteractionHandler = FinAppProcessClient.INSTANCE.getAppletInteractionHandler();
        if (appletInteractionHandler == null || !com.finogeeks.lib.applet.utils.o.a.a(appletInteractionHandler, "textLongPressed")) {
            return;
        }
        AppletInteractionHandler appletInteractionHandler2 = FinAppProcessClient.INSTANCE.getAppletInteractionHandler();
        if (appletInteractionHandler2 != null) {
            FragmentActivity fragmentActivity = this.d0;
            String appId = getFinAppInfo().getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
            boolValueOf = Boolean.valueOf(appletInteractionHandler2.textLongPressed(fragmentActivity, appId, strOptString));
        } else {
            boolValueOf = null;
        }
        Intrinsics.areEqual((Object) boolValueOf, (Object) true);
    }

    public final void a() {
        if (Intrinsics.areEqual(getFinAppInfo().getAppType(), "remoteDebug")) {
            com.finogeeks.lib.applet.p009page.view.webview.h hVar = this.i;
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageWebView");
            }
            String strValueOf = String.valueOf(hVar.getViewId());
            com.finogeeks.lib.applet.main.f fVarE = this.e0.getB();
            if (Intrinsics.areEqual(fVarE != null ? String.valueOf(fVarE.h()) : null, strValueOf)) {
                RemoteDebugManager.B.a(strValueOf);
            }
        }
    }

    public final void a(long j2, int i2, boolean z2) {
        if (this.B.a(j2, i2)) {
            this.C.b();
        } else if (z2) {
            this.C.a(i2);
        } else {
            this.C.b();
        }
    }

    public final KeyboardAccessory a(long j2) {
        return this.B.b(j2);
    }

    public final void a(OnPageDisplayListener listener) {
        List<OnPageDisplayListener> list;
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        if (this.c == null) {
            this.c = new ArrayList();
        }
        List<OnPageDisplayListener> list2 = this.c;
        if (!com.finogeeks.lib.applet.modules.ext.h.c(list2 != null ? Boolean.valueOf(list2.contains(listener)) : null) || (list = this.c) == null) {
            return;
        }
        list.add(listener);
    }
}
