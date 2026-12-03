package com.finogeeks.lib.applet.main.host;

import android.app.ActivityManager;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Process;
import android.os.RemoteException;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.ValueCallback;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.trace.AppletTraceModule;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.db.entity.DomainCrt;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.domain.DomainChecker;
import com.finogeeks.lib.applet.i.sdk.SDKKeyInfo;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.ipc.FinAppProcessPool;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.load.FinAppletLoader;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import com.finogeeks.lib.applet.main.offlineweb.OfflineWebManager;
import com.finogeeks.lib.applet.main.queue.FinAppletApiEventHandler;
import com.finogeeks.lib.applet.main.queue.FinAppletApiEventQueueManager;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.CheckLicenseResult;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.AbsEventRecorder;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.modules.report.model.PageEventInfo;
import com.finogeeks.lib.applet.modules.webview.WebViewCookieManager;
import com.finogeeks.lib.applet.p009page.components.keyboard.IDKeyboard;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.finogeeks.lib.applet.p009page.view.vconsole.VConsoleManager;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.ApiResponseKt;
import com.finogeeks.lib.applet.p012rest.model.CustomData;
import com.finogeeks.lib.applet.p012rest.model.FinStoreApp;
import com.finogeeks.lib.applet.p012rest.model.MenuInfo;
import com.finogeeks.lib.applet.page.KeyboardHeightObserver;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.AppletBackPressedHandler;
import com.finogeeks.lib.applet.sdk.api.AppletBackPressedInfo;
import com.finogeeks.lib.applet.sdk.api.AppletHomeBackPressedHandler;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.service.IJSEngine;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.NetworkConnectivityReceiver;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.keyboard.KeyboardHeightProvider;
import com.finogeeks.lib.applet.utils.keyboard.KeyboardWatchDog;
import com.finogeeks.lib.applet.widget.ToastView;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.q2;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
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
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Host.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ä\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n*\u0002º\u0002\b&\u0018\u00002\u00020\u0001:\bì\u0002í\u0002î\u0002ï\u0002B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001aJ-\u0010#\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00062\u0014\u0010\"\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u00180 H\u0016¢\u0006\u0004\b#\u0010$J?\u0010+\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010&\u001a\u0004\u0018\u00010\n2\b\u0010(\u001a\u0004\u0018\u00010'2\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J=\u0010-\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010(\u001a\u00020'2\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010)H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u0010\u001aJ\u0015\u00102\u001a\u00020\u00182\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0018H\u0014¢\u0006\u0004\b4\u0010\u001aJ4\u00108\u001a\u00020\u00182%\u00107\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\u0018\u0018\u00010 ¢\u0006\u0004\b8\u00109J)\u0010;\u001a\u00020\u00182\u0006\u00106\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\n2\b\u00101\u001a\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010AJ%\u0010F\u001a\u00020\u00182\u0006\u0010C\u001a\u00020B2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00180DH\u0014¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020\u00182\u0006\u0010H\u001a\u00020\u0006¢\u0006\u0004\bI\u0010AJ\r\u0010J\u001a\u00020\u0018¢\u0006\u0004\bJ\u0010\u001aJ\u000f\u0010L\u001a\u00020\u0018H\u0000¢\u0006\u0004\bK\u0010\u001aJ/\u0010N\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u00010M2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00180DH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\u00182\u0006\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010AJ0\u0010R\u001a\u00020\u00182!\u0010E\u001a\u001d\u0012\u0013\u0012\u001100¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u00180 ¢\u0006\u0004\bR\u00109J\r\u0010S\u001a\u00020\u0018¢\u0006\u0004\bS\u0010\u001aJ\r\u0010U\u001a\u00020T¢\u0006\u0004\bU\u0010VJ!\u0010W\u001a\u00020\u00182\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010)H\u0016¢\u0006\u0004\bW\u0010XJ!\u0010Y\u001a\u00020\u00182\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010)H\u0016¢\u0006\u0004\bY\u0010XJ3\u0010]\u001a\u0004\u0018\u00010\u00042\b\u0010Z\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\nH\u0004¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020\n¢\u0006\u0004\b_\u0010`J\u001b\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010a¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\be\u0010fJ\u001b\u0010g\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010a¢\u0006\u0004\bg\u0010cJ%\u0010h\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u00101\u001a\u00020M¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020\u0018H\u0000¢\u0006\u0004\bj\u0010\u001aJ\u000f\u0010m\u001a\u00020\u0018H\u0000¢\u0006\u0004\bl\u0010\u001aJ'\u0010v\u001a\u00020\u00182\u0006\u0010o\u001a\u00020n2\u0006\u0010q\u001a\u00020p2\u0006\u0010s\u001a\u00020rH\u0000¢\u0006\u0004\bt\u0010uJ\r\u0010w\u001a\u00020\u0006¢\u0006\u0004\bw\u0010>J.\u0010|\u001a\u00020\u00182\u0006\u0010x\u001a\u00020'2\u0017\u0010{\u001a\u0013\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\u00180 ¢\u0006\u0002\bz¢\u0006\u0004\b|\u0010}J.\u0010\u007f\u001a\u00020\u00182\u0006\u0010x\u001a\u00020'2\u0017\u0010{\u001a\u0013\u0012\u0004\u0012\u00020~\u0012\u0004\u0012\u00020\u00180 ¢\u0006\u0002\bz¢\u0006\u0004\b\u007f\u0010}J\u000f\u0010\u0080\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u0080\u0001\u0010\u001aJ\u001a\u0010\u0081\u0001\u001a\u00020\u00182\u0006\u0010C\u001a\u00020BH\u0014¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0083\u0001\u0010>J0\u0010\u0088\u0001\u001a\u00020\u00182\u0007\u0010\u0084\u0001\u001a\u00020'2\u0007\u0010\u0085\u0001\u001a\u00020'2\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u001aJ\u000f\u0010\u008b\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u008b\u0001\u0010\u001aJ\u0018\u0010\u008d\u0001\u001a\u00020\u00182\u0007\u0010\u008c\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u008d\u0001\u0010AJ\u0011\u0010\u008e\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0005\b\u008e\u0001\u0010\u001aJ\u000f\u0010\u008f\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u008f\u0001\u0010\u001aJ\u0011\u0010\u0091\u0001\u001a\u00020\u0018H\u0000¢\u0006\u0005\b\u0090\u0001\u0010\u001aJ\u001c\u0010\u0094\u0001\u001a\u00020\u00182\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0011\u0010\u0096\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0005\b\u0096\u0001\u0010\u001aJ%\u0010\u0098\u0001\u001a\u00020\u00182\u0007\u0010\u0097\u0001\u001a\u00020\n2\b\u00107\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J3\u0010\u009b\u0001\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0007\u0010\u009a\u0001\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010M¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001JB\u0010 \u0001\u001a\u00020\u00182\u0007\u0010%\u001a\u00030\u009d\u00012'\b\u0002\u0010\u009f\u0001\u001a \u0012\u0014\u0012\u00120\u0006¢\u0006\r\b5\u0012\t\b6\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010 ¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001d\u0010¥\u0001\u001a\u00020\n2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001a\u0010¦\u0001\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J/\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00012\u0018\u0010©\u0001\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0007\u0012\u0005\u0018\u00010¨\u0001\u0018\u00010aH\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001c\u0010¯\u0001\u001a\u00020\u00182\b\u0010®\u0001\u001a\u00030\u00ad\u0001H\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0011\u0010²\u0001\u001a\u00020\u0018H\u0000¢\u0006\u0005\b±\u0001\u0010\u001aJ\u0011\u0010³\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0005\b³\u0001\u0010\u001aJ\u001b\u0010µ\u0001\u001a\u00020\u00182\t\u0010´\u0001\u001a\u0004\u0018\u00010\n¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001a\u0010¸\u0001\u001a\u00020\u00182\b\u0010·\u0001\u001a\u00030\u00ad\u0001¢\u0006\u0006\b¸\u0001\u0010°\u0001J\u000f\u0010¹\u0001\u001a\u00020\u0018¢\u0006\u0005\b¹\u0001\u0010\u001aJ\u0019\u0010»\u0001\u001a\u00020\u00182\u0007\u0010E\u001a\u00030º\u0001¢\u0006\u0006\b»\u0001\u0010¼\u0001J&\u0010¾\u0001\u001a\u00020\u00182\u0012\u00101\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010¨\u0001\u0018\u00010½\u0001H\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0017\u0010À\u0001\u001a\u00020\u00182\u0006\u00101\u001a\u000200¢\u0006\u0005\bÀ\u0001\u00103J$\u0010Â\u0001\u001a\u00020\u00182\u0007\u0010Á\u0001\u001a\u00020\n2\u0007\u0010\u0087\u0001\u001a\u00020\nH\u0014¢\u0006\u0006\bÂ\u0001\u0010\u0099\u0001J7\u0010Ä\u0001\u001a\u00020\u00182\u000b\b\u0002\u0010Ã\u0001\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\nH&¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J*\u0010È\u0001\u001a\u00020\u00182\u0007\u0010Æ\u0001\u001a\u00020\n2\r\u00101\u001a\t\u0012\u0004\u0012\u00020\n0Ç\u0001H\u0014¢\u0006\u0006\bÈ\u0001\u0010É\u0001J&\u0010Ì\u0001\u001a\u00020\u00182\t\b\u0002\u0010Ê\u0001\u001a\u00020\n2\u0007\u0010Ë\u0001\u001a\u00020\nH\u0002¢\u0006\u0006\bÌ\u0001\u0010\u0099\u0001J$\u0010Î\u0001\u001a\u00020\u00182\u0007\u0010Ê\u0001\u001a\u00020\n2\u0007\u0010Í\u0001\u001a\u00020\nH\u0002¢\u0006\u0006\bÎ\u0001\u0010\u0099\u0001J\u0019\u0010Ð\u0001\u001a\u00020\u00182\u0007\u0010Ï\u0001\u001a\u00020\n¢\u0006\u0006\bÐ\u0001\u0010¶\u0001J\u0011\u0010Ñ\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\bÑ\u0001\u0010\u001aJ\u0011\u0010Ò\u0001\u001a\u00020\u0018H\u0014¢\u0006\u0005\bÒ\u0001\u0010\u001aJ)\u0010Ö\u0001\u001a\u00020\u00182\u0007\u0010Ó\u0001\u001a\u00020\n2\u000e\u0010Õ\u0001\u001a\t\u0012\u0005\u0012\u00030Ô\u00010\t¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u0019\u0010Ø\u0001\u001a\u00020\u00182\u0007\u0010E\u001a\u00030º\u0001¢\u0006\u0006\bØ\u0001\u0010¼\u0001J\u000f\u0010Ù\u0001\u001a\u00020\u0018¢\u0006\u0005\bÙ\u0001\u0010\u001aJ#\u0010Û\u0001\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\t\b\u0002\u0010Ú\u0001\u001a\u00020\u0006¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u0018\u0010Ý\u0001\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0006\bÝ\u0001\u0010§\u0001J\u000f\u0010Þ\u0001\u001a\u00020\u0018¢\u0006\u0005\bÞ\u0001\u0010\u001aR\u0018\u0010â\u0001\u001a\u00030ß\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bà\u0001\u0010á\u0001R\u0018\u0010æ\u0001\u001a\u00030ã\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bä\u0001\u0010å\u0001R\u001a\u0010è\u0001\u001a\u0005\u0018\u00010ã\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bç\u0001\u0010å\u0001R\u001f\u0010ì\u0001\u001a\u00020\n8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0005\bë\u0001\u0010`R'\u0010q\u001a\u00020p8\u0000@\u0000X\u0080.¢\u0006\u0017\n\u0005\bq\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0006\bð\u0001\u0010ñ\u0001R\u001c\u0010ò\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R!\u0010ø\u0001\u001a\u00030ô\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bõ\u0001\u0010ê\u0001\u001a\u0006\bö\u0001\u0010÷\u0001R'\u0010ý\u0001\u001a\t\u0012\u0004\u0012\u0002000ù\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bú\u0001\u0010ê\u0001\u001a\u0006\bû\u0001\u0010ü\u0001R%\u0010ÿ\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002000ù\u00010þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010ê\u0001R(\u0010\u0084\u0002\u001a\n\u0012\u0005\u0012\u00030º\u00010\u0080\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0081\u0002\u0010ê\u0001\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R%\u0010\u0089\u0002\u001a\u00070\u0085\u0002R\u00020\u00008@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\b\u0086\u0002\u0010ê\u0001\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002R!\u0010\u008e\u0002\u001a\u00030\u008a\u00028@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\b\u008b\u0002\u0010ê\u0001\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0016\u0010\u0091\u0002\u001a\u0004\u0018\u00010y8F¢\u0006\b\u001a\u0006\b\u008f\u0002\u0010\u0090\u0002R\u001c\u0010\u0093\u0002\u001a\u0005\u0018\u00010\u0092\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0094\u0002R!\u0010\u0099\u0002\u001a\u00030\u0095\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0096\u0002\u0010ê\u0001\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R*\u0010\u009b\u0002\u001a\u00030\u009a\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u009b\u0002\u0010\u009c\u0002\u001a\u0006\b\u009d\u0002\u0010\u009e\u0002\"\u0006\b\u009f\u0002\u0010 \u0002R!\u0010¥\u0002\u001a\u00030¡\u00028VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b¢\u0002\u0010ê\u0001\u001a\u0006\b£\u0002\u0010¤\u0002R\u0015\u0010©\u0002\u001a\u00030¦\u00028F¢\u0006\b\u001a\u0006\b§\u0002\u0010¨\u0002R!\u0010®\u0002\u001a\u00030ª\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0002\u0010ê\u0001\u001a\u0006\b¬\u0002\u0010\u00ad\u0002R'\u0010¯\u0002\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010°\u0002R\u0019\u0010±\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0002\u0010²\u0002R'\u0010³\u0002\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b³\u0002\u0010²\u0002\u001a\u0005\b³\u0002\u0010>\"\u0005\b´\u0002\u0010AR!\u0010¹\u0002\u001a\u00030µ\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¶\u0002\u0010ê\u0001\u001a\u0006\b·\u0002\u0010¸\u0002R!\u0010¾\u0002\u001a\u00030º\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b»\u0002\u0010ê\u0001\u001a\u0006\b¼\u0002\u0010½\u0002R,\u0010À\u0002\u001a\u0005\u0018\u00010¿\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÀ\u0002\u0010Á\u0002\u001a\u0006\bÂ\u0002\u0010Ã\u0002\"\u0006\bÄ\u0002\u0010Å\u0002R!\u0010Ê\u0002\u001a\u00030Æ\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÇ\u0002\u0010ê\u0001\u001a\u0006\bÈ\u0002\u0010É\u0002R,\u0010Ì\u0002\u001a\u0005\u0018\u00010Ë\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÌ\u0002\u0010Í\u0002\u001a\u0006\bÎ\u0002\u0010Ï\u0002\"\u0006\bÐ\u0002\u0010Ñ\u0002R'\u0010Ò\u0002\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0002\u0010°\u0002R)\u0010Ó\u0002\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÓ\u0002\u0010Ô\u0002\u001a\u0006\bÕ\u0002\u0010Ö\u0002\"\u0006\b×\u0002\u0010Ø\u0002R'\u0010Ù\u0002\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÙ\u0002\u0010²\u0002\u001a\u0005\bÚ\u0002\u0010>\"\u0005\bÛ\u0002\u0010AR\u001a\u0010Ü\u0002\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0002\u0010Ý\u0002R!\u0010â\u0002\u001a\u00030Þ\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0002\u0010ê\u0001\u001a\u0006\bà\u0002\u0010á\u0002R)\u0010ã\u0002\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bã\u0002\u0010Ô\u0002\u001a\u0006\bä\u0002\u0010Ö\u0002\"\u0006\bå\u0002\u0010Ø\u0002R!\u0010ê\u0002\u001a\u00030æ\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bç\u0002\u0010ê\u0001\u001a\u0006\bè\u0002\u0010é\u0002R\u0017\u0010o\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bo\u0010ë\u0002¨\u0006ð\u0002"}, d2 = {"Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/main/host/HostBase;", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "", "isSingleTask", "isSingleProcess", "", "", "registeredApiNameList", "registeredWebApiNameList", "extensionApiWhiteList", "Lcom/finogeeks/lib/applet/model/Error;", com.umeng.analytics.pro.f.U, "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/client/FinAppInfo;ZZLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/finogeeks/lib/applet/model/Error;)V", "Lcom/finogeeks/lib/applet/service/IJSEngine;", "getJSEngine", "()Lcom/finogeeks/lib/applet/service/IJSEngine;", "Lcom/finogeeks/lib/applet/widget/ToastView;", "getToastView", "()Lcom/finogeeks/lib/applet/widget/ToastView;", "", "onStart", "()V", "onResume", "onPause", "onStop", "onDestroy", "snapShotWholePage", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "onGet", "capturePicture", "(ZLkotlin/jvm/functions/Function1;)V", "event", "params", "", "viewId", "Landroid/webkit/ValueCallback;", "valueCallback", "sendToServiceJSBridge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/webkit/ValueCallback;)V", "sendToWebJSBridge", "(Ljava/lang/String;Ljava/lang/String;ILandroid/webkit/ValueCallback;)V", "moveTaskToFront", "Lcom/finogeeks/lib/applet/main/host/Host$Callback;", "callback", "addCallback", "(Lcom/finogeeks/lib/applet/main/host/Host$Callback;)V", "aidlServerBinderDied", "Lkotlin/ParameterName;", "name", WiseOpenHianalyticsData.UNION_RESULT, "backPage", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/finogeeks/lib/applet/ipc/IApiCallback;", "callInMainProcess", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/ipc/IApiCallback;)V", "canPageGoBack", "()Z", "visible", "changMoreMenuRedDotVisibility", "(Z)V", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "finAppProcess", "Lkotlin/Function0;", com.umeng.ccg.a.z, "checkFinAppProcess", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;Lkotlin/jvm/functions/Function0;)V", "disableTip", "checkLicenseConfig", "checkLicenseConfigQPS", "checkShowBlockNoticeDialog$finapplet_release", "checkShowBlockNoticeDialog", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "checkUnloadAlertOnPageEvent", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;Lkotlin/jvm/functions/Function0;)V", "swipeBack", "closeApplet", "doCallbacks", "finishApplet", "Lorg/json/JSONObject;", "getCurrentUserAgent", "()Lorg/json/JSONObject;", "getCurrentWebViewURL", "(Landroid/webkit/ValueCallback;)V", "getCurrentWebViewUserAgent", "finAppInfoStr", "pagePath", SearchIntents.EXTRA_QUERY, "getFinAppInfoForRestart", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getFinStoreApp", "()Ljava/lang/String;", "", "getInnerRegisterNativeViews", "()Ljava/util/Map;", "Lcom/finogeeks/lib/applet/modules/report/model/PageEventInfo;", "getPageEventInfo", "()Lcom/finogeeks/lib/applet/modules/report/model/PageEventInfo;", "getRegisterNativeViews", "handleWebPageEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "initAppConfig$finapplet_release", "initAppConfig", "initIDKeyboard$finapplet_release", "initIDKeyboard", "Lcom/finogeeks/lib/applet/api/WebApisManager;", "webApisManager", "Lcom/finogeeks/lib/applet/api/ApisManager;", "apisManager", "Lcom/finogeeks/lib/applet/service/AppService;", "appService", "initPage$finapplet_release", "(Lcom/finogeeks/lib/applet/api/WebApisManager;Lcom/finogeeks/lib/applet/api/ApisManager;Lcom/finogeeks/lib/applet/service/AppService;)V", "initPage", "interceptedBackPressed", "webViewId", "Lcom/finogeeks/lib/applet/page/Page;", "Lkotlin/ExtensionFunctionType;", "block", "invokePage", "(ILkotlin/jvm/functions/Function1;)V", "Lcom/finogeeks/lib/applet/page/PageCore;", "invokePageCore", "killCurrentProcess", "killDuplicateApplet", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;)V", "moveTaskToBack", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onAppInitComplete", "onAppInitOpenComplete", "isHotStart", "onAppOpenCompletion", "onAttachedToWindow", "onBackPressed", "onCloseApplet$finapplet_release", "onCloseApplet", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDetachedFromWindow", "appId", "onNavigateBackApp", "(Ljava/lang/String;Ljava/lang/String;)V", "isStartApplet", "onPageEvent", "(Ljava/lang/String;Ljava/lang/String;ZLcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/main/queue/FinAppletApiEvent;", "isDiscarded", "fallback", "onRouteEvent", "(Lcom/finogeeks/lib/applet/main/queue/FinAppletApiEvent;Lkotlin/jvm/functions/Function1;)V", "path", "optimizePagePath$finapplet_release", "(Ljava/lang/String;)Ljava/lang/String;", "optimizePagePath", "parseCustomData", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "", "infoMap", "Lcom/finogeeks/lib/applet/rest/model/FinStoreApp;", "parseFinStoreApp", "(Ljava/util/Map;)Lcom/finogeeks/lib/applet/rest/model/FinStoreApp;", "", "duration", "recordAppletHideEvent", "(J)V", "recordAppletLaunchEvent$finapplet_release", "recordAppletLaunchEvent", "recordAppletShowEvent", "targetPagePath", "recordPageHideEvent", "(Ljava/lang/String;)V", "loadTime", "recordPageLoadEvent", "recordPageShowEvent", "Lcom/finogeeks/lib/applet/main/host/Host$CloseAppletAction;", "registerCloseAppletAction", "(Lcom/finogeeks/lib/applet/main/host/Host$CloseAppletAction;)V", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "reloadCurrentWebView", "(Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "removeCallback", "eventId", "reportEvent", "newSessionId", "restartApplet", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "script", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "serviceExecuteJavaScript", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", ProtocolActivity.EXTRA_TITLE, "message", "showGlobalAppDialog", "icon", "showGlobalTip", "key", "signalFinAppletApiEvent", "start", "syncApp", "organId", "Lcom/finogeeks/lib/applet/db/entity/DomainCrt;", "domainCrts", "syncDomainCrts", "(Ljava/lang/String;Ljava/util/List;)V", "unregisterCloseAppletAction", "updateApp", "needUpdateApp", "updateAppInfo", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;Z)V", "updateFinAppInfoFields", "updateLoadingPage", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "getFinAppConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "getAppConfig", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "getAppConfigOrNull", "appConfigOrNull", "activityName$delegate", "Lkotlin/Lazy;", "getActivityName$finapplet_release", "activityName", "Lcom/finogeeks/lib/applet/api/ApisManager;", "getApisManager$finapplet_release", "()Lcom/finogeeks/lib/applet/api/ApisManager;", "setApisManager$finapplet_release", "(Lcom/finogeeks/lib/applet/api/ApisManager;)V", "appConfigInternal", "Lcom/finogeeks/lib/applet/config/AppConfig;", "Landroid/content/BroadcastReceiver;", "broadcastReceiver$delegate", "getBroadcastReceiver", "()Landroid/content/BroadcastReceiver;", "broadcastReceiver", "Ljava/util/concurrent/CopyOnWriteArrayList;", "callbacks$delegate", "getCallbacks", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "callbacks", "Lkotlin/Lazy;", "callbacksDelegate", "Ljava/util/LinkedList;", "closeAppletActions$delegate", "getCloseAppletActions", "()Ljava/util/LinkedList;", "closeAppletActions", "Lcom/finogeeks/lib/applet/main/host/Host$Container;", "container$delegate", "getContainer$finapplet_release", "()Lcom/finogeeks/lib/applet/main/host/Host$Container;", "container", "Landroid/widget/FrameLayout;", "contentView$delegate", "getContentView$finapplet_release", "()Landroid/widget/FrameLayout;", "contentView", "getCurrentPage", "()Lcom/finogeeks/lib/applet/page/Page;", "currentPage", "Landroidx/appcompat/app/AlertDialog;", "disableAppDialog", "Landroidx/appcompat/app/AlertDialog;", "Lcom/finogeeks/lib/applet/main/queue/IFinAppletApiEventQueueManager;", "finAppletApiEventQueueManager$delegate", "getFinAppletApiEventQueueManager", "()Lcom/finogeeks/lib/applet/main/queue/IFinAppletApiEventQueueManager;", "finAppletApiEventQueueManager", "Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "finAppletLoader", "Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "getFinAppletLoader", "()Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "setFinAppletLoader", "(Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;)V", "Lcom/finogeeks/lib/applet/main/FinContext;", "finContext$delegate", "getFinContext", "()Lcom/finogeeks/lib/applet/main/FinContext;", "finContext", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "getFinStoreConfig", "()Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig", "Lcom/finogeeks/lib/applet/page/components/keyboard/IDKeyboard;", "idKeyboard$delegate", "getIdKeyboard", "()Lcom/finogeeks/lib/applet/page/components/keyboard/IDKeyboard;", "idKeyboard", "innerRegisterNativeViews", "Ljava/util/Map;", "isAppReady", "Z", "isHotStartForAppEnterForeground", "setHotStartForAppEnterForeground", "Lcom/finogeeks/lib/applet/utils/keyboard/KeyboardHeightProvider;", "keyboardHeightProvider$delegate", "getKeyboardHeightProvider", "()Lcom/finogeeks/lib/applet/utils/keyboard/KeyboardHeightProvider;", "keyboardHeightProvider", "com/finogeeks/lib/applet/main/host/Host$keyboardWatchDog$2$1", "keyboardWatchDog$delegate", "getKeyboardWatchDog", "()Lcom/finogeeks/lib/applet/main/host/Host$keyboardWatchDog$2$1;", "keyboardWatchDog", "Lcom/finogeeks/lib/applet/modules/appletloadinglayout/IFinAppletLoadingPage;", "loadingPage", "Lcom/finogeeks/lib/applet/modules/appletloadinglayout/IFinAppletLoadingPage;", "getLoadingPage", "()Lcom/finogeeks/lib/applet/modules/appletloadinglayout/IFinAppletLoadingPage;", "setLoadingPage", "(Lcom/finogeeks/lib/applet/modules/appletloadinglayout/IFinAppletLoadingPage;)V", "Lcom/finogeeks/lib/applet/utils/NetworkConnectivityReceiver;", "networkConnectivityReceiver$delegate", "getNetworkConnectivityReceiver", "()Lcom/finogeeks/lib/applet/utils/NetworkConnectivityReceiver;", "networkConnectivityReceiver", "Lcom/finogeeks/lib/applet/main/PageManager;", "pageManager", "Lcom/finogeeks/lib/applet/main/PageManager;", "getPageManager", "()Lcom/finogeeks/lib/applet/main/PageManager;", "setPageManager", "(Lcom/finogeeks/lib/applet/main/PageManager;)V", "registerNativeViews", "screenOrientation", "I", "getScreenOrientation", "()I", "setScreenOrientation", "(I)V", "sessionIdInvalid", "getSessionIdInvalid", "setSessionIdInvalid", "startShowTimestamp", "J", "Lcom/finogeeks/lib/applet/api/trace/AppletTraceModule;", "traceModule$delegate", "getTraceModule", "()Lcom/finogeeks/lib/applet/api/trace/AppletTraceModule;", "traceModule", "uiMode", "getUiMode", "setUiMode", "Lcom/finogeeks/lib/applet/page/view/vconsole/VConsoleManager;", "vConsoleManager$delegate", "getVConsoleManager", "()Lcom/finogeeks/lib/applet/page/view/vconsole/VConsoleManager;", "vConsoleManager", "Lcom/finogeeks/lib/applet/api/WebApisManager;", "Callback", "CloseAppletAction", "Companion", "Container", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class Host extends HostBase {
    static final /* synthetic */ KProperty[] W = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "container", "getContainer$finapplet_release()Lcom/finogeeks/lib/applet/main/host/Host$Container;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "contentView", "getContentView$finapplet_release()Landroid/widget/FrameLayout;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "idKeyboard", "getIdKeyboard()Lcom/finogeeks/lib/applet/page/components/keyboard/IDKeyboard;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "activityName", "getActivityName$finapplet_release()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "finContext", "getFinContext()Lcom/finogeeks/lib/applet/main/FinContext;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "vConsoleManager", "getVConsoleManager()Lcom/finogeeks/lib/applet/page/view/vconsole/VConsoleManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "networkConnectivityReceiver", "getNetworkConnectivityReceiver()Lcom/finogeeks/lib/applet/utils/NetworkConnectivityReceiver;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "broadcastReceiver", "getBroadcastReceiver()Landroid/content/BroadcastReceiver;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "keyboardHeightProvider", "getKeyboardHeightProvider()Lcom/finogeeks/lib/applet/utils/keyboard/KeyboardHeightProvider;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "keyboardWatchDog", "getKeyboardWatchDog()Lcom/finogeeks/lib/applet/main/host/Host$keyboardWatchDog$2$1;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "finAppletApiEventQueueManager", "getFinAppletApiEventQueueManager()Lcom/finogeeks/lib/applet/main/queue/IFinAppletApiEventQueueManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "callbacks", "getCallbacks()Ljava/util/concurrent/CopyOnWriteArrayList;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "closeAppletActions", "getCloseAppletActions()Ljava/util/LinkedList;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Host.class), "traceModule", "getTraceModule()Lcom/finogeeks/lib/applet/api/trace/AppletTraceModule;"))};
    public IFinAppletLoader A;
    private com.finogeeks.lib.applet.main.f B;
    private final Lazy C;
    public com.finogeeks.lib.applet.api.c D;
    private com.finogeeks.lib.applet.api.f E;
    private int F;
    private int G;
    private final Lazy H;
    private final Lazy I;
    private Map<String, String> J;
    private Map<String, String> K;
    private IFinAppletLoadingPage L;
    private final Lazy M;
    private long N;
    private final Lazy O;
    private final Lazy P;
    private final Lazy<CopyOnWriteArrayList<a>> Q;
    private final Lazy R;
    private final Lazy S;
    private boolean T;
    private final Lazy U;
    private AlertDialog V;
    private final Lazy s;
    private final Lazy t;
    private final Lazy u;
    private final Lazy v;
    private final Lazy w;
    private AppConfig x;
    private boolean y;
    private boolean z;

    /* JADX INFO: compiled from: Host.kt */
    public interface a {
        void a(String str, com.finogeeks.lib.applet.page.b bVar);
    }

    /* JADX INFO: compiled from: Host.kt */
    public static final class a0 implements KeyboardHeightObserver {
        a0() {
        }

        @Override // com.finogeeks.lib.applet.page.KeyboardHeightObserver
        public void a(int i, int i2) {
            KeyboardHeightObserver.a.a(this, i, i2);
        }

        @Override // com.finogeeks.lib.applet.page.KeyboardHeightObserver
        public void a(int i, int i2, boolean z) {
            Host.this.A().a(i, i2, z);
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class b0 extends Lambda implements Function0<KeyboardHeightProvider> {
        final /* synthetic */ FragmentActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b0(FragmentActivity fragmentActivity) {
            super(0);
            this.b = fragmentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final KeyboardHeightProvider invoke() {
            return new KeyboardHeightProvider(this.b);
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/main/host/Host$keyboardWatchDog$2$1", "invoke", "()Lcom/finogeeks/lib/applet/main/host/Host$keyboardWatchDog$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class c0 extends Lambda implements Function0<a> {
        final /* synthetic */ FragmentActivity c;

        /* JADX INFO: compiled from: Host.kt */
        public static final class a extends KeyboardWatchDog {
            a() {
            }

            @Override // com.finogeeks.lib.applet.utils.keyboard.KeyboardWatchDog
            public void a(int i) throws JSONException {
                PageCore pageCore;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("height", (int) com.finogeeks.lib.applet.modules.ext.s.c(Integer.valueOf(i), c0.this.c));
                Host host = Host.this;
                String string = jSONObject.toString();
                Page pageR = Host.this.r();
                HostBase.sendToServiceJSBridge$default(host, "onKeyboardHeightChange", string, Integer.valueOf((pageR == null || (pageCore = pageR.getPageCore()) == null) ? -1 : (int) pageCore.getCurrentInputId()), null, 8, null);
            }

            @Override // com.finogeeks.lib.applet.utils.keyboard.KeyboardWatchDog
            public void b(int i) throws JSONException {
                PageCore pageCore;
                PageCore pageCore2;
                com.finogeeks.lib.applet.page.n.input.b c;
                PageCore pageCore3;
                com.finogeeks.lib.applet.page.n.keyboardaccessory.a b;
                Page pageR = Host.this.r();
                Integer numValueOf = null;
                int iIntValue = com.finogeeks.lib.applet.modules.ext.s.a((pageR == null || (pageCore3 = pageR.getPageCore()) == null || (b = pageCore3.getB()) == null) ? null : Integer.valueOf(b.a())).intValue();
                Page pageR2 = Host.this.r();
                if (pageR2 != null && (pageCore2 = pageR2.getPageCore()) != null && (c = pageCore2.getC()) != null) {
                    numValueOf = Integer.valueOf(c.c());
                }
                int iC = (int) com.finogeeks.lib.applet.modules.ext.s.c(Integer.valueOf(i + iIntValue + com.finogeeks.lib.applet.modules.ext.s.a(numValueOf).intValue()), c0.this.c);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("height", iC);
                Host host = Host.this;
                String string = jSONObject.toString();
                Page pageR3 = Host.this.r();
                HostBase.sendToServiceJSBridge$default(host, "onKeyboardHeightChange", string, Integer.valueOf((pageR3 == null || (pageCore = pageR3.getPageCore()) == null) ? -1 : (int) pageCore.getCurrentInputId()), null, 8, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c0(FragmentActivity fragmentActivity) {
            super(0);
            this.c = fragmentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    public final class d extends RelativeLayout {
        private final Host b;
        final /* synthetic */ Host c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Host host, Host host2) {
            super(host2.getF0());
            Intrinsics.checkParameterIsNotNull(host2, "host");
            this.c = host;
            this.b = host2;
            setId(R.id.hostContainer);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            PageCore pageCore;
            PageCore pageCore2;
            Boolean boolValueOf = null;
            boolValueOf = null;
            if (this.c.getC().isOfflineWeb()) {
                Host host = this.c;
                if (!(host instanceof AppHost)) {
                    host = null;
                }
                AppHost appHost = (AppHost) host;
                OfflineWebManager offlineWebManagerC0 = appHost != null ? appHost.getB0() : null;
                if (offlineWebManagerC0 == null || !offlineWebManagerC0.a(keyEvent)) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                offlineWebManagerC0.b(keyEvent);
                return true;
            }
            if (this.c.r() != null) {
                Page pageR = this.c.r();
                if (pageR != null && (pageCore2 = pageR.getPageCore()) != null) {
                    boolValueOf = Boolean.valueOf(pageCore2.a(keyEvent));
                }
                if (Intrinsics.areEqual((Object) boolValueOf, (Object) true)) {
                    Page pageR2 = this.c.r();
                    if (pageR2 != null && (pageCore = pageR2.getPageCore()) != null) {
                        pageCore.dispatchKeyEvent(keyEvent);
                    }
                    return true;
                }
            }
            return super.dispatchKeyEvent(keyEvent);
        }

        public final Host getHost() {
            return this.b;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            this.c.b0();
            Resources resources = this.c.getF0().getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "activity.resources");
            if (resources.getConfiguration().orientation != this.c.getF()) {
                Resources resources2 = this.c.getF0().getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources2, "activity.resources");
                Configuration configuration = resources2.getConfiguration();
                Intrinsics.checkExpressionValueIsNotNull(configuration, "activity.resources.configuration");
                onConfigurationChanged(configuration);
            }
        }

        @Override // android.view.View
        protected void onConfigurationChanged(Configuration newConfig) {
            Intrinsics.checkParameterIsNotNull(newConfig, "newConfig");
            super.onConfigurationChanged(newConfig);
            this.c.a(newConfig);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            this.c.c0();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class d0 implements Runnable {
        public static final d0 b = new d0();

        d0() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Process.killProcess(Process.myPid());
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ FragmentActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(FragmentActivity fragmentActivity) {
            super(0);
            this.b = fragmentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.b.getClass().getName();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class e0 extends Lambda implements Function0<NetworkConnectivityReceiver> {
        final /* synthetic */ FragmentActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e0(FragmentActivity fragmentActivity) {
            super(0);
            this.b = fragmentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final NetworkConnectivityReceiver invoke() {
            return new NetworkConnectivityReceiver(this.b);
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function1 function1) {
            super(0);
            this.c = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PageCore pageCore;
            com.finogeeks.lib.applet.page.n.input.c p;
            com.finogeeks.lib.applet.main.f b = Host.this.getB();
            if (b == null) {
                Function1 function1 = this.c;
                if (function1 != null) {
                    return;
                }
                return;
            }
            Page pageG = b.g();
            if (pageG != null && (pageCore = pageG.getPageCore()) != null && (p = pageCore.getP()) != null) {
                p.a();
            }
            Function1 function2 = this.c;
            if (function2 != null) {
            }
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class f0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        f0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.d(Host.this.getC().getAppId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ f c;

        /* JADX INFO: compiled from: Host.kt */
        public static final class a implements FinAppletApiEventHandler {
            a() {
            }

            @Override // com.finogeeks.lib.applet.main.queue.FinAppletApiEventHandler
            public FinAppletApiEventHandler.a a(com.finogeeks.lib.applet.main.queue.b finAppletApiEvent) {
                Intrinsics.checkParameterIsNotNull(finAppletApiEvent, "finAppletApiEvent");
                g.this.c.invoke2();
                return FinAppletApiEventHandler.a.HANDLE_NEXT_EVENT;
            }
        }

        /* JADX INFO: compiled from: Host.kt */
        static final class b extends Lambda implements Function1<Boolean, Unit> {
            b() {
                super(1);
            }

            public final void a(boolean z) {
                if (z) {
                    return;
                }
                g.this.c.invoke2();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                a(bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(f fVar) {
            super(0);
            this.c = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Host.this.a(new com.finogeeks.lib.applet.main.queue.b("navigateBack", "", false, true, new a()), new b());
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class g0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g0(boolean z) {
            super(1);
            this.c = z;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(Host.this.getC().getAppId(), this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/main/host/Host$broadcastReceiver$2$1", "invoke", "()Lcom/finogeeks/lib/applet/main/host/Host$broadcastReceiver$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function0<a> {

        /* JADX INFO: compiled from: Host.kt */
        public static final class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkParameterIsNotNull(context, "context");
                Intrinsics.checkParameterIsNotNull(intent, "intent");
                FLog.e$default("Host", "action:" + intent.getAction(), null, 4, null);
                String action = intent.getAction();
                if (Intrinsics.areEqual(action, "ACTION_SEND_TO_SERVICE_JS_BRIDGE")) {
                    HostBase.sendToServiceJSBridge$default(Host.this, intent.getStringExtra("event"), intent.getStringExtra("params"), null, null, 12, null);
                    return;
                }
                if (Intrinsics.areEqual(action, "ACTION_WEB_VIEW_REMOVE_COOKIE." + Host.this.getAppId())) {
                    new WebViewCookieManager().a(com.finogeeks.lib.applet.modules.ext.u.g(intent.getStringExtra(ImagesContract.URL)));
                    return;
                }
                if (Intrinsics.areEqual(action, "ACTION_WEB_VIEW_SET_COOKIE." + Host.this.getAppId())) {
                    new WebViewCookieManager().a(com.finogeeks.lib.applet.modules.ext.u.g(intent.getStringExtra(ImagesContract.URL)), com.finogeeks.lib.applet.modules.ext.u.g(intent.getStringExtra("cookie")));
                }
            }
        }

        h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class h0 extends Lambda implements Function1<Boolean, Unit> {
        h0() {
            super(1);
        }

        public final void a(Boolean bool) {
            if (Host.this.isComponent() || bool == null || bool.booleanValue()) {
                return;
            }
            AppletHomeBackPressedHandler appletHomeBackPressedHandler = FinAppProcessClient.INSTANCE.getAppletHomeBackPressedHandler();
            if (appletHomeBackPressedHandler != null && com.finogeeks.lib.applet.utils.o.a.a(appletHomeBackPressedHandler, "onAppletHomeBackPressed")) {
                FragmentActivity l = Host.this.getF0();
                String appId = Host.this.getC().getAppId();
                Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
                if (appletHomeBackPressedHandler.onAppletHomeBackPressed(l, appId)) {
                    return;
                }
            }
            HostBase.a(Host.this, false, 1, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class i extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, String str2, com.finogeeks.lib.applet.ipc.f fVar) {
            super(1);
            this.b = str;
            this.c = str2;
            this.d = fVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c, this.d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class i0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        i0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.g(Host.this.getAppId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class j extends Lambda implements Function0<CopyOnWriteArrayList<a>> {
        public static final j b = new j();

        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<a> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class j0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        j0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(true, Host.this.getAppId(), Error.ErrorCodeCanceled, Host.this.getF0().getString(R.string.fin_applet_error_code_canceled));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"showErrorTip", "", "message", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class k extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: compiled from: Host.kt */
        static final class a implements Runnable {
            final /* synthetic */ String c;

            a(String str) {
                this.c = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Host.this.d(this.c, "");
            }
        }

        k() {
            super(1);
        }

        public final void a(String message) {
            Intrinsics.checkParameterIsNotNull(message, "message");
            Host.this.getF0().runOnUiThread(new a(message));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            a(str);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/finogeeks/lib/applet/main/host/Host$onConfigurationChanged$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class k0 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ ViewTreeObserver c;
        final /* synthetic */ ViewGroup d;
        final /* synthetic */ boolean e;
        final /* synthetic */ int f;

        /* JADX INFO: compiled from: Host.kt */
        static final class a implements Runnable {
            final /* synthetic */ Page b;
            final /* synthetic */ k0 c;

            a(Page page, k0 k0Var) {
                this.b = page;
                this.c = k0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.finogeeks.lib.applet.main.f b;
                ((com.finogeeks.lib.applet.page.b) this.b).E();
                k0 k0Var = this.c;
                if (!k0Var.e || (b = Host.this.getB()) == null) {
                    return;
                }
                b.c(this.c.f);
            }
        }

        k0(ViewTreeObserver viewTreeObserver, ViewGroup viewGroup, boolean z, int i) {
            this.c = viewTreeObserver;
            this.d = viewGroup;
            this.e = z;
            this.f = i;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            com.finogeeks.lib.applet.main.f b;
            com.finogeeks.lib.applet.main.f b2;
            com.finogeeks.lib.applet.main.f b3;
            ViewTreeObserver vto = this.c;
            Intrinsics.checkExpressionValueIsNotNull(vto, "vto");
            if (vto.isAlive()) {
                this.c.removeOnGlobalLayoutListener(this);
            } else {
                ViewGroup content = this.d;
                Intrinsics.checkExpressionValueIsNotNull(content, "content");
                content.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            Page pageR = Host.this.r();
            if (pageR != null) {
                if (pageR == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.page.AppPage");
                }
                com.finogeeks.lib.applet.page.b bVar = (com.finogeeks.lib.applet.page.b) pageR;
                if (Build.VERSION.SDK_INT < 23) {
                    f1.a().postDelayed(new a(pageR, this), 200L);
                    return;
                }
                bVar.E();
                if (!this.e || (b3 = Host.this.getB()) == null) {
                    return;
                }
                b3.c(this.f);
                return;
            }
            if (!Host.this.getC().isOfflineWeb()) {
                com.finogeeks.lib.applet.modules.ext.a.a(Host.this.getF0(), Host.this.getFinAppConfig().getUiConfig(), null, Integer.valueOf(Intrinsics.areEqual(ThemeModeUtil.getCurrentThemeMode(Host.this.getF0()), "dark") ? -16777216 : -1), false, 8, null);
                if (!this.e || (b = Host.this.getB()) == null) {
                    return;
                }
                b.c(this.f);
                return;
            }
            Host host = Host.this;
            if (host == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.host.AppHost");
            }
            OfflineWebManager offlineWebManagerC0 = ((AppHost) host).getB0();
            if (offlineWebManagerC0 != null) {
                offlineWebManagerC0.l();
            }
            if (!this.e || (b2 = Host.this.getB()) == null) {
                return;
            }
            b2.c(this.f);
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"checkByAIDL", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.IntRef c;
        final /* synthetic */ boolean d;
        final /* synthetic */ k e;

        /* JADX INFO: compiled from: Host.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.Host$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Host.kt */
            public static final class BinderC0113a extends com.finogeeks.lib.applet.ipc.f.a {
                BinderC0113a() {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void a(int i, String str) {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void onCancel() {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void onSuccess(String result) {
                    Intrinsics.checkParameterIsNotNull(result, "result");
                    CheckLicenseResult checkLicenseResult = (CheckLicenseResult) new Gson().fromJson(result, CheckLicenseResult.class);
                    if (!checkLicenseResult.getLicenseRequestSuccess()) {
                        l lVar = l.this;
                        Ref.IntRef intRef = lVar.c;
                        int i = intRef.element;
                        if (i < 5) {
                            intRef.element = i + 1;
                            lVar.invoke2();
                            return;
                        } else {
                            if (lVar.d) {
                                return;
                            }
                            lVar.e.a(Host.this.getF0().getString(R.string.fin_applet_license_config_request_fail) + "(10002)");
                            return;
                        }
                    }
                    if (!checkLicenseResult.getApiUrlValid()) {
                        l.this.e.a(Host.this.getF0().getString(R.string.fin_applet_license_api_url_is_invalid) + "(10005)");
                        return;
                    }
                    if (!checkLicenseResult.getAndroidDeviceEnable()) {
                        l.this.e.a(Host.this.getF0().getString(R.string.fin_applet_license_device_not_support) + "(10003)");
                        return;
                    }
                    if (!checkLicenseResult.getDeviceAllowed()) {
                        l.this.e.a(Host.this.getF0().getString(R.string.fin_applet_license_device_count_limit) + "(10004)");
                        return;
                    }
                    if (checkLicenseResult.getAppStoreNumValid()) {
                        return;
                    }
                    l.this.e.a(Host.this.getF0().getString(R.string.fin_applet_server_count_out_of_limit) + "(10009)");
                }
            }

            a() {
                super(1);
            }

            public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                try {
                    receiver.a(Host.this.getC().getFinStoreConfig().getApiServer(), new BinderC0113a());
                } catch (RemoteException e) {
                    e.printStackTrace();
                    FLog.e("Host", "checkLicenseConfig error", e);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
                a(hVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Ref.IntRef intRef, boolean z, k kVar) {
            super(0);
            this.c = intRef;
            this.d = z;
            this.e = kVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Host.this.a("checkLicenseConfig", new a());
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class l0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        l0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.d(new FinAppProcess(Process.myPid(), Host.this.getF0().getTaskId(), Host.this.m(), Host.this.getC().getCodeId(), Host.this.getAppId(), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getAppType()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getAppVersion()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getMd5()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getFinStoreConfig().getStoreName()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getFrameworkVersion()), Host.this.getM(), Host.this.getN(), Host.this.getC().getFromAppId(), Host.this.v().getIsRunningBackgroundTasks(), Host.this.v().getAppOpenTime()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class m implements com.finogeeks.lib.applet.f.e.d<ApiResponse<String>> {
        final /* synthetic */ String b;

        public m(String str, Host host) {
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<String>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            Host.a(Host.this, (String) null, ContextKt.getLocalResString(Host.this.getF0(), R.string.fin_applet_error_code_net_work_error, new Object[0]) + "(12000)", 1, (Object) null);
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<String>> call, com.finogeeks.lib.applet.f.e.l<ApiResponse<String>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                ApiResponse<String> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<kotlin.String?>");
                }
                String data = apiResponseA.getData();
                if (data == null || data.length() == 0) {
                    Host.a(Host.this, (String) null, ContextKt.getLocalResString(Host.this.getF0(), R.string.fin_applet_error_code_response_data_invalid, new Object[0]) + "(12002)", 1, (Object) null);
                    return;
                }
                try {
                    if (!Intrinsics.areEqual(new JSONObject(FinClipSDKCoreUtil.b.a().decodeKey(data)).optString("uuid", ""), this.b)) {
                        Host.a(Host.this, (String) null, ContextKt.getLocalResString(Host.this.getF0(), R.string.fin_applet_error_code_response_data_invalid, new Object[0]) + "(12002)", 1, (Object) null);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    FLog.e("Host", "checkLicenseConfigQPS error", e);
                    Host.a(Host.this, (String) null, ContextKt.getLocalResString(Host.this.getF0(), R.string.fin_applet_error_code_response_data_invalid, new Object[0]) + "(12002)", 1, (Object) null);
                    return;
                }
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            new Throwable(errorMsg);
            if (apiErrorConvert == null) {
                Host.a(Host.this, (String) null, ContextKt.getLocalResString(Host.this.getF0(), R.string.fin_applet_error_code_net_work_error, new Object[0]) + "(12000)", 1, (Object) null);
                return;
            }
            if (ArraysKt.contains(new String[]{ApiResponseKt.ERROR_CODE_INVALID_SIGN_ERR, ApiResponseKt.ERROR_CODE_OVER_FRQ_LIMIT, ApiResponseKt.ERROR_CODE_FS_LICENSE_INVALID_ERR}, apiErrorConvert.getErrcode())) {
                Host.a(Host.this, (String) null, apiErrorConvert.getErrorMsg(Host.this.getF0()) + apiErrorConvert.getErrorLocalCode(Host.this.getF0()), 1, (Object) null);
                return;
            }
            Host.a(Host.this, (String) null, ContextKt.getLocalResString(Host.this.getF0(), R.string.fin_applet_error_code_net_work_error, new Object[0]) + "(12000)", 1, (Object) null);
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class m0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ boolean e;
        final /* synthetic */ ICallback f;

        /* JADX INFO: compiled from: Host.kt */
        public static final class a implements FinAppletApiEventHandler {
            a() {
            }

            @Override // com.finogeeks.lib.applet.main.queue.FinAppletApiEventHandler
            public FinAppletApiEventHandler.a a(com.finogeeks.lib.applet.main.queue.b finAppletApiEvent) {
                Intrinsics.checkParameterIsNotNull(finAppletApiEvent, "finAppletApiEvent");
                com.finogeeks.lib.applet.main.f b = Host.this.getB();
                if (b != null) {
                    String strB = finAppletApiEvent.b();
                    m0 m0Var = m0.this;
                    if (b.a(strB, m0Var.d, m0Var.e, m0Var.f)) {
                        return Intrinsics.areEqual(m0.this.c, "navigateBack") ? FinAppletApiEventHandler.a.HANDLE_NEXT_EVENT : FinAppletApiEventHandler.a.WAIT_FOR_SIGNAL;
                    }
                }
                return Intrinsics.areEqual(m0.this.c, Performance.EntryName.APP_LAUNCH) ? FinAppletApiEventHandler.a.WAIT_FOR_SIGNAL : FinAppletApiEventHandler.a.HANDLE_NEXT_EVENT;
            }
        }

        /* JADX INFO: compiled from: Host.kt */
        static final class b extends Lambda implements Function1<Boolean, Unit> {
            b() {
                super(1);
            }

            public final void a(boolean z) {
                com.finogeeks.lib.applet.main.f b = Host.this.getB();
                if (b != null) {
                    m0 m0Var = m0.this;
                    b.a(m0Var.c, m0Var.d, m0Var.e, m0Var.f);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                a(bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m0(String str, String str2, boolean z, ICallback iCallback) {
            super(0);
            this.c = str;
            this.d = str2;
            this.e = z;
            this.f = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Host host = Host.this;
            String strG = com.finogeeks.lib.applet.modules.ext.u.g(this.c);
            com.finogeeks.lib.applet.main.f b2 = Host.this.getB();
            host.a(new com.finogeeks.lib.applet.main.queue.b(strG, com.finogeeks.lib.applet.modules.ext.u.g(b2 != null ? b2.c(com.finogeeks.lib.applet.modules.ext.q.a(this.d, ImagesContract.URL, "")) : null), Intrinsics.areEqual(this.c, Performance.EntryName.APP_LAUNCH), false, new a()), new b());
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class n implements View.OnClickListener {
        final /* synthetic */ Dialog b;

        n(Dialog dialog) {
            this.b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.dismiss();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class n0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        n0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.b(Host.this.getAppId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class o implements com.finogeeks.lib.applet.widget.e.f {
        final /* synthetic */ Page a;
        final /* synthetic */ Function0 b;

        o(Page page, Function0 function0) {
            this.a = page;
            this.b = function0;
        }

        @Override // com.finogeeks.lib.applet.widget.e.f
        public final void a(String str, boolean z) {
            ((com.finogeeks.lib.applet.page.b) this.a).u();
            this.b.invoke();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class o0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        o0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.onInActive(Host.this.getAppId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class p extends Lambda implements Function0<LinkedList<b>> {
        public static final p b = new p();

        p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final LinkedList<b> invoke() {
            return new LinkedList<>();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class p0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        p0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.c(Host.this.getAppId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class q extends Lambda implements Function0<d> {
        q() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final d invoke() {
            Host host = Host.this;
            return new d(host, host);
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class q0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        q0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.onActive(Host.this.getAppId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class r extends Lambda implements Function0<FrameLayout> {
        r() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) Host.this.p().findViewById(R.id.hostContent);
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class r0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        r0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(Host.this.getAppId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class s extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ Function1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(Function1 function1) {
            super(1);
            this.b = function1;
        }

        public final void a(a it) {
            Function1 function1 = this.b;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            function1.invoke(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class s0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        s0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.h(Host.this.getAppId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class t extends Lambda implements Function0<FinAppletApiEventQueueManager> {
        public static final t b = new t();

        t() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppletApiEventQueueManager invoke() {
            return new FinAppletApiEventQueueManager();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class t0<T> implements ValueCallback<String> {
        final /* synthetic */ FinSimpleCallback a;

        t0(FinSimpleCallback finSimpleCallback) {
            this.a = finSimpleCallback;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) {
            this.a.onSuccess("");
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class u extends Lambda implements Function0<FinContext> {
        u() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinContext invoke() {
            return new FinContext(Host.this);
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class u0 implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX INFO: compiled from: Host.kt */
        static final class a implements DialogInterface.OnClickListener {
            public static final a b = new a();

            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            }
        }

        u0(String str, String str2) {
            this.c = str;
            this.d = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Host host = Host.this;
            host.V = new AlertDialog.Builder(host.getF0()).setTitle(this.c).setMessage(this.d).setPositiveButton(R.string.fin_applet_confirm, a.b).setCancelable(false).create();
            AlertDialog alertDialog = Host.this.V;
            if (alertDialog != null) {
                alertDialog.show();
            }
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class v implements Runnable {
        public static final v b = new v();

        v() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Process.killProcess(Process.myPid());
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class v0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        v0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.b(new FinAppProcess(Process.myPid(), Host.this.getF0().getTaskId(), Host.this.m(), Host.this.getC().getCodeId(), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getAppId()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getAppType()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getAppVersion()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getMd5()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getFinStoreConfig().getStoreName()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getFrameworkVersion()), Host.this.getM(), Host.this.getN(), Host.this.getC().getFromAppId(), Host.this.v().getIsRunningBackgroundTasks(), Host.this.v().getAppOpenTime()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class w extends Lambda implements Function1 {
        w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            Host.this.K = receiver.e();
            return null;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class w0 extends Lambda implements Function0<AppletTraceModule> {
        w0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTraceModule invoke() {
            return new AppletTraceModule(Host.this);
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class x extends Lambda implements Function1 {
        x() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            Host.this.J = receiver.a();
            return null;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class x0 extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        x0() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.c(new FinAppProcess(Process.myPid(), Host.this.getF0().getTaskId(), Host.this.m(), Host.this.getC().getCodeId(), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getAppId()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getAppType()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getAppVersion()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getMd5()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getFinStoreConfig().getStoreName()), com.finogeeks.lib.applet.modules.ext.u.g(Host.this.getC().getFrameworkVersion()), Host.this.getM(), Host.this.getN(), Host.this.getC().getFromAppId(), Host.this.v().getIsRunningBackgroundTasks(), Host.this.v().getAppOpenTime()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class y extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ ICallback e;

        /* JADX INFO: compiled from: Host.kt */
        public static final class a implements FinAppletApiEventHandler {
            a() {
            }

            @Override // com.finogeeks.lib.applet.main.queue.FinAppletApiEventHandler
            public FinAppletApiEventHandler.a a(com.finogeeks.lib.applet.main.queue.b finAppletApiEvent) {
                Intrinsics.checkParameterIsNotNull(finAppletApiEvent, "finAppletApiEvent");
                com.finogeeks.lib.applet.main.f b = Host.this.getB();
                if (b == null || !b.a(y.this.e, finAppletApiEvent.b(), y.this.d)) {
                    return FinAppletApiEventHandler.a.HANDLE_NEXT_EVENT;
                }
                return Intrinsics.areEqual(y.this.c, "navigateBack") ? FinAppletApiEventHandler.a.HANDLE_NEXT_EVENT : FinAppletApiEventHandler.a.WAIT_FOR_SIGNAL;
            }
        }

        /* JADX INFO: compiled from: Host.kt */
        static final class b extends Lambda implements Function1<Boolean, Unit> {
            b() {
                super(1);
            }

            public final void a(boolean z) {
                com.finogeeks.lib.applet.main.f b = Host.this.getB();
                if (b != null) {
                    y yVar = y.this;
                    b.a(yVar.e, yVar.c, yVar.d);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                a(bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(String str, String str2, ICallback iCallback) {
            super(0);
            this.c = str;
            this.d = str2;
            this.e = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Host host = Host.this;
            String strG = com.finogeeks.lib.applet.modules.ext.u.g(this.c);
            com.finogeeks.lib.applet.main.f b2 = Host.this.getB();
            host.a(new com.finogeeks.lib.applet.main.queue.b(strG, com.finogeeks.lib.applet.modules.ext.u.g(b2 != null ? b2.c(com.finogeeks.lib.applet.modules.ext.q.a(this.d, ImagesContract.URL, "")) : null), false, false, new a()), new b());
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class y0 extends Lambda implements Function0<VConsoleManager> {
        y0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final VConsoleManager invoke() {
            return new VConsoleManager(Host.this);
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    static final class z extends Lambda implements Function0<IDKeyboard> {
        z() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final IDKeyboard invoke() {
            return (IDKeyboard) Host.this.p().findViewById(R.id.id_keyboard);
        }
    }

    static {
        new c(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Host(FragmentActivity activity, FinAppInfo finAppInfo, boolean z2, boolean z3, List<String> registeredApiNameList, List<String> registeredWebApiNameList, List<String> list, Error error) {
        super(activity, finAppInfo, z2, z3, registeredApiNameList, registeredWebApiNameList, list, error);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(registeredApiNameList, "registeredApiNameList");
        Intrinsics.checkParameterIsNotNull(registeredWebApiNameList, "registeredWebApiNameList");
        com.finogeeks.lib.applet.utils.f.e(activity);
        this.s = LazyKt.lazy(new q());
        this.t = LazyKt.lazy(new r());
        this.u = LazyKt.lazy(new z());
        this.v = LazyKt.lazy(new e(activity));
        this.w = LazyKt.lazy(new u());
        this.C = LazyKt.lazy(new y0());
        Resources resources = activity.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "activity.resources");
        this.F = resources.getConfiguration().orientation;
        this.G = 16;
        this.H = LazyKt.lazy(new e0(activity));
        this.I = LazyKt.lazy(new h());
        this.M = LazyKt.lazy(new b0(activity));
        this.N = System.currentTimeMillis();
        this.O = LazyKt.lazy(new c0(activity));
        this.P = LazyKt.lazy(t.b);
        Lazy<CopyOnWriteArrayList<a>> lazy = LazyKt.lazy(j.b);
        this.Q = lazy;
        this.R = lazy;
        this.S = LazyKt.lazy(p.b);
        this.U = LazyKt.lazy(new w0());
    }

    private final CopyOnWriteArrayList<a> W() {
        Lazy lazy = this.R;
        KProperty kProperty = W[11];
        return (CopyOnWriteArrayList) lazy.getValue();
    }

    private final LinkedList<b> X() {
        Lazy lazy = this.S;
        KProperty kProperty = W[12];
        return (LinkedList) lazy.getValue();
    }

    private final c0.a Y() {
        Lazy lazy = this.O;
        KProperty kProperty = W[9];
        return (c0.a) lazy.getValue();
    }

    private final boolean Z() {
        com.finogeeks.lib.applet.utils.z.a(getF0(), null, 2, null);
        return getF0().moveTaskToBack(true);
    }

    private final void a0() {
        a("onAppInitComplete", new f0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0() {
        A().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0() {
        A().d();
    }

    private final void d0() {
        try {
            AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
            String appId = getC().getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
            IEventRecorder.a.c(eventRecorder, appId, getC().getAppVersion(), getC().getSequence(), getC().isGrayVersion(), getC().getFrameworkVersion(), getC().getGroupId(), getC().getFinStoreConfig().getApiServer(), System.currentTimeMillis(), getC().getFrom(), null, 512, null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final KeyboardHeightProvider A() {
        Lazy lazy = this.M;
        KProperty kProperty = W[8];
        return (KeyboardHeightProvider) lazy.getValue();
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final IFinAppletLoadingPage getL() {
        return this.L;
    }

    public final NetworkConnectivityReceiver C() {
        Lazy lazy = this.H;
        KProperty kProperty = W[6];
        return (NetworkConnectivityReceiver) lazy.getValue();
    }

    public PageEventInfo D() {
        Page pageG;
        PageCore pageCore;
        com.finogeeks.lib.applet.p009page.view.webview.h pageWebView;
        Page pageG2;
        PageCore pageCore2;
        com.finogeeks.lib.applet.main.f fVar = this.B;
        Integer numValueOf = null;
        String strM = com.finogeeks.lib.applet.modules.ext.u.m(com.finogeeks.lib.applet.modules.ext.u.l((fVar == null || (pageG2 = fVar.g()) == null || (pageCore2 = pageG2.getPageCore()) == null) ? null : pageCore2.getH0()));
        com.finogeeks.lib.applet.main.f fVar2 = this.B;
        if (fVar2 != null && (pageG = fVar2.g()) != null && (pageCore = pageG.getPageCore()) != null && (pageWebView = pageCore.getPageWebView()) != null) {
            numValueOf = Integer.valueOf(pageWebView.getViewId());
        }
        return new PageEventInfo(strM, String.valueOf(numValueOf));
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final com.finogeeks.lib.applet.main.f getB() {
        return this.B;
    }

    public final Map<String, String> F() {
        a("getRegisterNativeViews", new x());
        return this.J;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final int getF() {
        return this.F;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final boolean getY() {
        return this.y;
    }

    public final AppletTraceModule I() {
        Lazy lazy = this.U;
        KProperty kProperty = W[13];
        return (AppletTraceModule) lazy.getValue();
    }

    public final VConsoleManager J() {
        Lazy lazy = this.C;
        KProperty kProperty = W[5];
        return (VConsoleManager) lazy.getValue();
    }

    public final void K() {
        this.x = new AppConfig(this);
    }

    public final void L() {
        y().setKeyboardHeightObserver(new a0());
    }

    public final boolean M() {
        AppletBackPressedHandler appletBackPressedHandler;
        String str;
        if (isComponent() || (appletBackPressedHandler = FinAppProcessClient.INSTANCE.getAppletBackPressedHandler()) == null || !com.finogeeks.lib.applet.utils.o.a.a(appletBackPressedHandler, "onAppletBackPressed")) {
            return false;
        }
        String appId = getC().getAppId();
        Page pageR = r();
        com.finogeeks.lib.applet.main.f fVar = this.B;
        String strH = null;
        boolean zAreEqual = Intrinsics.areEqual(pageR, fVar != null ? fVar.d() : null);
        Page pageR2 = r();
        if (pageR2 != null && (str = pageR2.K) != null) {
            strH = com.finogeeks.lib.applet.modules.ext.u.h(str);
        }
        String strG = com.finogeeks.lib.applet.modules.ext.u.g(strH);
        FragmentActivity l2 = getF0();
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        return appletBackPressedHandler.onAppletBackPressed(l2, appId, new AppletBackPressedInfo(zAreEqual, strG));
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final boolean getZ() {
        return this.z;
    }

    public final void O() {
        if (getN()) {
            return;
        }
        if (!getM()) {
            getF0().finishAndRemoveTask();
        }
        f1.a().postDelayed(d0.b, 100L);
    }

    public final void P() {
        this.T = true;
        a0();
        e(false);
    }

    public final void Q() {
        if (PlayerWindowManager.INSTANCE.isInFullscreenMode()) {
            PlayerWindowManager.INSTANCE.stopFullscreenMode(this);
            return;
        }
        Page pageR = r();
        if (pageR == null) {
            HostBase.a(this, false, 1, null);
        } else {
            if (pageR.i() || pageR.f()) {
                return;
            }
            a(new h0());
        }
    }

    public final void R() {
        try {
            Iterator<T> it = X().iterator();
            while (it.hasNext()) {
                ((b) it.next()).a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        a("onAppClose", new i0());
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        iFinAppletLoader.i();
        if (getM()) {
            IFinAppletLoader iFinAppletLoader2 = this.A;
            if (iFinAppletLoader2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
            }
            if (iFinAppletLoader2.h().e()) {
                return;
            }
            a("onAppFailure", new j0());
        }
    }

    public final void S() {
        getC().setPendingRecordAppletLaunch(false);
        try {
            AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
            String appId = getC().getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
            IEventRecorder.a.a(eventRecorder, appId, getC().getAppVersion(), getC().getSequence(), getC().isGrayVersion(), getC().getFrameworkVersion(), getC().getGroupId(), getC().getFinStoreConfig().getApiServer(), getC().getLaunchTime(), getC().getFrom(), null, 512, null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void T() {
        Page pageG;
        PageCore pageCore;
        try {
            if (getC().isGame()) {
                return;
            }
            PageEventInfo pageEventInfoD = D();
            String pageId = pageEventInfoD.getPageId();
            if (pageId.length() == 0 || Intrinsics.areEqual(pageId, "null")) {
                return;
            }
            if (getC().isOfflineWeb() && (this instanceof AppHost)) {
                OfflineWebManager offlineWebManagerC0 = ((AppHost) this).getB0();
                if (offlineWebManagerC0 != null) {
                    offlineWebManagerC0.a(System.currentTimeMillis());
                }
            } else {
                com.finogeeks.lib.applet.main.f fVar = this.B;
                if (fVar == null || (pageG = fVar.g()) == null || (pageCore = pageG.getPageCore()) == null) {
                    return;
                } else {
                    pageCore.setStartShowTimestamp(System.currentTimeMillis());
                }
            }
            IEventRecorder.a.a(CommonKt.getEventRecorder(), com.finogeeks.lib.applet.modules.ext.u.g(getC().getAppId()), getC().getAppVersion(), getC().getSequence(), getC().isGrayVersion(), getC().getFrameworkVersion(), getC().getGroupId(), getC().getFinStoreConfig().getApiServer(), pageId, a(pageEventInfoD.getPagePath()), System.currentTimeMillis(), getC().getFrom(), (IEventRecorder.c) null, 2048, (Object) null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void U() {
        a("updateApp", new x0());
    }

    public final void V() {
        IFinAppletLoadingPage iFinAppletLoadingPage = this.L;
        if (iFinAppletLoadingPage != null) {
            iFinAppletLoadingPage.onUpdate$finapplet_release(getC());
        }
    }

    public abstract void b(String str, String str2, String str3);

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public void capturePicture(boolean snapShotWholePage, Function1<? super Bitmap, Unit> onGet) {
        Page pageG;
        Intrinsics.checkParameterIsNotNull(onGet, "onGet");
        Bitmap bitmapA = null;
        if (com.finogeeks.lib.applet.modules.ext.a.b(getF0())) {
            onGet.invoke(null);
            return;
        }
        com.finogeeks.lib.applet.main.f fVar = this.B;
        if (fVar != null && (pageG = fVar.g()) != null) {
            bitmapA = pageG.a(snapShotWholePage);
        }
        onGet.invoke(bitmapA);
    }

    public final void d(boolean z2) {
        if (getC().isLocalApplet() || getC().isLocalInterfaceApplet()) {
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        new l(intRef, z2, new k()).invoke2();
    }

    public final void e(boolean z2) {
        a("onAppOpen", new g0(z2));
    }

    public final void f(boolean z2) {
        this.z = z2;
    }

    public final void g(boolean z2) {
        this.y = z2;
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public AppConfig getAppConfig() {
        AppConfig appConfig = this.x;
        if (appConfig == null) {
            Intrinsics.throwNpe();
        }
        return appConfig;
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    /* JADX INFO: renamed from: getAppConfigOrNull, reason: from getter */
    public AppConfig getX() {
        return this.x;
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public FinAppConfig getFinAppConfig() {
        return FinAppEnv.INSTANCE.getFinAppConfig();
    }

    public final IJSEngine getJSEngine() {
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        return iFinAppletLoader.m().getB();
    }

    public final ToastView getToastView() {
        PageCore pageCore;
        Page pageR = r();
        if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
            return null;
        }
        return pageCore.getD();
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    protected void h() {
        a("syncApp", new v0());
    }

    public final boolean i() {
        com.finogeeks.lib.applet.main.f fVar = this.B;
        return (fVar != null ? fVar.f() : 0) > 1;
    }

    public final void j() {
        if (com.finogeeks.lib.applet.modules.common.c.b(getF0()) && getC().isLocalInterfaceApplet()) {
            SDKKeyInfo sdkKeyInfo$finapplet_release = x().getSdkKeyInfo$finapplet_release();
            if (Intrinsics.areEqual((Object) (sdkKeyInfo$finapplet_release != null ? sdkKeyInfo$finapplet_release.getG() : null), (Object) true)) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
                String json = CommonKt.getGSon().toJson(x());
                Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
                AppletApi.a.a(appletApiA, json, 0L, string, null, 10, null).a(new m(string, this));
            }
        }
    }

    public final void k() {
        if (getC().getDeveloperStatus() == 2) {
            View view = LayoutInflater.from(getF0()).inflate(R.layout.fin_applet_dialog_block_notice, (ViewGroup) null);
            Dialog dialog = new Dialog(getF0(), R.style.FinAppletTranslucentTheme);
            Intrinsics.checkExpressionValueIsNotNull(view, "view");
            ((Button) view.findViewById(R.id.btn_confirm)).setOnClickListener(new n(dialog));
            dialog.setContentView(view);
            dialog.show();
        }
    }

    public final void l() {
        HostBase.a(this, false, 1, null);
        if (!getM()) {
            getF0().finishAndRemoveTask();
        }
        if (getN()) {
            return;
        }
        f1.a().postDelayed(v.b, 100L);
    }

    public final String m() {
        Lazy lazy = this.v;
        KProperty kProperty = W[3];
        return (String) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public void moveTaskToFront() {
        FLog.d$default("Host", "moveTaskToFront", null, 4, null);
        Object systemService = getF0().getSystemService(q2.b);
        ActivityManager activityManager = (ActivityManager) (systemService instanceof ActivityManager ? systemService : null);
        if (activityManager != null) {
            activityManager.moveTaskToFront(getF0().getTaskId(), 2);
        }
    }

    public final com.finogeeks.lib.applet.api.c n() {
        com.finogeeks.lib.applet.api.c cVar = this.D;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apisManager");
        }
        return cVar;
    }

    public final BroadcastReceiver o() {
        Lazy lazy = this.I;
        KProperty kProperty = W[7];
        return (BroadcastReceiver) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onDestroy() {
        FLog.d$default("Host", "onAppDestroy : " + getAppId() + ", " + m(), null, 4, null);
        super.onDestroy();
        a("onAppDestroy", new l0());
        C().a();
        try {
            getF0().unregisterReceiver(C());
        } catch (Exception unused) {
        }
        try {
            getF0().unregisterReceiver(o());
        } catch (Exception unused2) {
        }
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        iFinAppletLoader.onDestroy();
        c1.a(getF0(), x().getStoreName(), getAppId());
        A().c();
        Y().g();
        if (this.Q.isInitialized()) {
            W().clear();
        }
        X().clear();
        if (getN() && !isComponent()) {
            FinAppProcessPool.d.b(getAppId(), getF0());
        }
        PlayerWindowManager.INSTANCE.closeAllPipMode(this);
        c(true);
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onPause() {
        PageCore pageCore;
        FLog.d$default("Host", "onAppPause : " + getAppId() + ", " + m(), null, 4, null);
        a("onAppPause", new n0());
        if (this.T) {
            a("onInActive", new o0());
        }
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        iFinAppletLoader.onPause();
        Page pageR = r();
        if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
            return;
        }
        pageCore.v();
    }

    public void onResume() {
        PageCore pageCore;
        FLog.d$default("Host", "onAppResume : " + getAppId() + ", " + m(), null, 4, null);
        this.N = System.currentTimeMillis();
        a("onAppResume", new p0());
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        iFinAppletLoader.onResume();
        if (this.T) {
            a("onActive", new q0());
        }
        Page pageR = r();
        if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
            return;
        }
        pageCore.z();
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onStart() {
        FLog.d$default("Host", "onAppStart : " + getAppId() + ", " + m(), null, 4, null);
        a("onAppStart", new r0());
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        iFinAppletLoader.onStart();
        d0();
        T();
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onStop() {
        FLog.d$default("Host", "onAppStop : " + getAppId() + ", " + m(), null, 4, null);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.N;
        a("onAppStop", new s0());
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        iFinAppletLoader.onStop();
        b(jCurrentTimeMillis);
        b((String) null);
        this.z = false;
    }

    public final d p() {
        Lazy lazy = this.s;
        KProperty kProperty = W[0];
        return (d) lazy.getValue();
    }

    public final FrameLayout q() {
        Lazy lazy = this.t;
        KProperty kProperty = W[1];
        return (FrameLayout) lazy.getValue();
    }

    public final Page r() {
        com.finogeeks.lib.applet.main.f fVar = this.B;
        if (fVar != null) {
            return fVar.g();
        }
        return null;
    }

    public final JSONObject s() throws JSONException {
        Page pageG;
        com.finogeeks.lib.applet.main.f fVar = this.B;
        String pageViewUserAgent = (fVar == null || (pageG = fVar.g()) == null) ? null : pageG.getPageViewUserAgent();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("userAgent", pageViewUserAgent);
        return jSONObject;
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public void sendToServiceJSBridge(String event, String params, Integer viewId, ValueCallback<String> valueCallback) {
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        iFinAppletLoader.sendToServiceJSBridge(event, params, viewId, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public void sendToWebJSBridge(String event, String params, int viewId, ValueCallback<String> valueCallback) {
        PageCore pageCore;
        com.finogeeks.lib.applet.main.f fVar = this.B;
        Page pageG = null;
        Page pageA = fVar != null ? fVar.a(viewId) : null;
        if (pageA == null) {
            com.finogeeks.lib.applet.main.f fVar2 = this.B;
            if (fVar2 != null) {
                pageG = fVar2.g();
            }
        } else {
            pageG = pageA;
        }
        if (pageG == null || (pageCore = pageG.getPageCore()) == null) {
            return;
        }
        pageCore.b(event, params, Integer.valueOf(viewId), valueCallback);
    }

    public final com.finogeeks.lib.applet.main.queue.e t() {
        Lazy lazy = this.P;
        KProperty kProperty = W[10];
        return (com.finogeeks.lib.applet.main.queue.e) lazy.getValue();
    }

    public final IFinAppletLoader u() {
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        return iFinAppletLoader;
    }

    public FinContext v() {
        Lazy lazy = this.w;
        KProperty kProperty = W[4];
        return (FinContext) lazy.getValue();
    }

    public final String w() {
        Map<String, Object> info = getC().getInfo();
        Object obj = info != null ? info.get(FinApplet.INFO_MAP_KEY_FIN_STORE_APP) : null;
        return com.finogeeks.lib.applet.modules.ext.u.g((String) (obj instanceof String ? obj : null));
    }

    public final FinStoreConfig x() {
        FinStoreConfig finStoreConfig = getC().getFinStoreConfig();
        Intrinsics.checkExpressionValueIsNotNull(finStoreConfig, "finAppInfo.finStoreConfig");
        return finStoreConfig;
    }

    public final IDKeyboard y() {
        Lazy lazy = this.u;
        KProperty kProperty = W[2];
        return (IDKeyboard) lazy.getValue();
    }

    public final Map<String, String> z() {
        a("getInnerRegisterNativeViews", new w());
        return this.K;
    }

    private final void c(FinAppInfo finAppInfo) {
        CustomData customData;
        CustomData customData2;
        CustomData customData3;
        CustomData customData4;
        Boolean boolIsTemp;
        FinStoreApp finStoreAppA = a((Map<String, ? extends Object>) finAppInfo.getInfo());
        boolean zBooleanValue = (finStoreAppA == null || (boolIsTemp = finStoreAppA.isTemp()) == null) ? false : boolIsTemp.booleanValue();
        if (Intrinsics.areEqual(getC().getAppType(), "temporary") || Intrinsics.areEqual(getC().getAppType(), "remoteDebug")) {
            zBooleanValue = true;
        }
        MenuInfo menuInfoV2 = null;
        v().setDomainChecker(new DomainChecker(this, (finStoreAppA == null || (customData4 = finStoreAppA.getCustomData()) == null) ? null : customData4.getAppRuntimeDomain(), zBooleanValue));
        v().setApiChecker(new com.finogeeks.lib.applet.api.a((finStoreAppA == null || (customData3 = finStoreAppA.getCustomData()) == null) ? null : customData3.getApiInfo()));
        v().setMenuInfo((finStoreAppA == null || (customData2 = finStoreAppA.getCustomData()) == null) ? null : customData2.getMenuInfo());
        FinContext finContextV = v();
        if (finStoreAppA != null && (customData = finStoreAppA.getCustomData()) != null) {
            menuInfoV2 = customData.getMenuInfoV2();
        }
        finContextV.setMenuInfoV2(menuInfoV2);
        FinAppConfig.UIConfig uiConfig = getFinAppConfig().getUiConfig();
        Intrinsics.checkExpressionValueIsNotNull(uiConfig, "finAppConfig.uiConfig");
        if (uiConfig.getMoreMenuStyle() != 2 || v().getMenuInfoV2() == null) {
            v().loadMenuImage(finAppInfo, v().getMenuInfo());
        } else {
            v().loadMenuImage(finAppInfo, v().getMenuInfoV2());
        }
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public void g() {
        if (getC().getPendingRecordAppletLaunch() || getC().isForceUpdate()) {
            S();
        }
        this.A = new FinAppletLoader(this);
        a(getC(), false);
        super.g();
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        iFinAppletLoader.h().a(getQ());
        Y().a(A());
        if (!getN() || isComponent()) {
            return;
        }
        FinAppProcessPool.d.a(getAppId(), getF0());
    }

    private final void b(long j2) {
        try {
            try {
                IEventRecorder.a.a(CommonKt.getEventRecorder(), com.finogeeks.lib.applet.modules.ext.u.g(getC().getAppId()), getC().getAppVersion(), getC().getSequence(), getC().isGrayVersion(), getC().getFrameworkVersion(), getC().getGroupId(), getC().getFinStoreConfig().getApiServer(), System.currentTimeMillis(), j2, a(D().getPagePath()), getC().getFrom(), (IEventRecorder.c) null, 2048, (Object) null);
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final void a(int i2) {
        this.G = i2;
    }

    public final void a(IFinAppletLoadingPage iFinAppletLoadingPage) {
        this.L = iFinAppletLoadingPage;
    }

    public final void a(com.finogeeks.lib.applet.api.f webApisManager, com.finogeeks.lib.applet.api.c apisManager, AppService appService) {
        Intrinsics.checkParameterIsNotNull(webApisManager, "webApisManager");
        Intrinsics.checkParameterIsNotNull(apisManager, "apisManager");
        Intrinsics.checkParameterIsNotNull(appService, "appService");
        FLog.d$default("Host", "initPage", null, 4, null);
        this.B = new com.finogeeks.lib.applet.main.f(getF0(), this, webApisManager, appService);
        apisManager.c(c());
        webApisManager.c(c());
        this.D = apisManager;
        this.E = webApisManager;
        q().addView(appService, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayoutQ = q();
        com.finogeeks.lib.applet.main.f fVar = this.B;
        if (fVar == null) {
            Intrinsics.throwNpe();
        }
        frameLayoutQ.addView(fVar.e(), new FrameLayout.LayoutParams(-1, -1));
    }

    public final void c(String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        t().a(key);
    }

    private final void c(String str, String str2) {
        if (com.finogeeks.lib.applet.modules.ext.a.d(getF0())) {
            return;
        }
        getF0().runOnUiThread(new u0(str, str2));
    }

    public final void a(long j2) {
        Page pageG;
        PageCore pageCore;
        try {
            PageEventInfo pageEventInfoD = D();
            String pageId = pageEventInfoD.getPageId();
            String strA = a(pageEventInfoD.getPagePath());
            if (getC().isOfflineWeb() && (this instanceof AppHost)) {
                OfflineWebManager offlineWebManagerC0 = ((AppHost) this).getB0();
                if (offlineWebManagerC0 != null) {
                    offlineWebManagerC0.a(System.currentTimeMillis());
                }
            } else {
                com.finogeeks.lib.applet.main.f fVar = this.B;
                if (fVar == null || (pageG = fVar.g()) == null || (pageCore = pageG.getPageCore()) == null) {
                    return;
                } else {
                    pageCore.setStartShowTimestamp(System.currentTimeMillis());
                }
            }
            IEventRecorder.a.b(CommonKt.getEventRecorder(), com.finogeeks.lib.applet.modules.ext.u.g(getC().getAppId()), getC().getAppVersion(), getC().getSequence(), getC().isGrayVersion(), getC().getFrameworkVersion(), getC().getGroupId(), getC().getFinStoreConfig().getApiServer(), pageId, strA, System.currentTimeMillis(), j2, getC().getFrom(), null, 4096, null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    public final void b(String str) {
        Page pageG;
        PageCore pageCore;
        Long lValueOf;
        try {
            if (getC().isGame()) {
                return;
            }
            PageEventInfo pageEventInfoD = D();
            String pageId = pageEventInfoD.getPageId();
            if (pageId.length() == 0 || Intrinsics.areEqual(pageId, "null")) {
                return;
            }
            if (getC().isOfflineWeb() && (this instanceof AppHost)) {
                OfflineWebManager offlineWebManagerC0 = ((AppHost) this).getB0();
                if (offlineWebManagerC0 != null) {
                    lValueOf = Long.valueOf(offlineWebManagerC0.getP());
                } else {
                    lValueOf = null;
                }
            } else {
                com.finogeeks.lib.applet.main.f fVar = this.B;
                if (fVar == null || (pageG = fVar.g()) == null || (pageCore = pageG.getPageCore()) == null) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(pageCore.getW());
                }
            }
            IEventRecorder.a.a(CommonKt.getEventRecorder(), com.finogeeks.lib.applet.modules.ext.u.g(getC().getAppId()), getC().getAppVersion(), getC().getSequence(), getC().isGrayVersion(), getC().getFrameworkVersion(), getC().getGroupId(), getC().getFinStoreConfig().getApiServer(), pageId, a(str != null ? str : pageEventInfoD.getPagePath()), System.currentTimeMillis(), lValueOf != null ? System.currentTimeMillis() - lValueOf.longValue() : 0L, getC().getFrom(), (IEventRecorder.c) null, 4096, (Object) null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final String a(String str) {
        String str2 = str != null ? str : "";
        if (getC().isOfflineWeb() && (this instanceof AppHost)) {
            return (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) str) && StringsKt.startsWith$default(str, "https://finofflineweb.com", false, 2, (Object) null)) ? StringsKt.substringAfter$default(str, "/source/", (String) null, 2, (Object) null) : str2;
        }
        return com.finogeeks.lib.applet.modules.ext.u.m(com.finogeeks.lib.applet.modules.ext.u.l(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Configuration configuration) {
        com.finogeeks.lib.applet.main.f fVar;
        Resources resources = getF0().getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "activity.resources");
        int i2 = resources.getConfiguration().uiMode;
        if (!isComponent() && ThemeModeUtil.isThemeStyleAuto(getFinAppConfig().getUiConfig()) && i2 != this.G) {
            FLog.d$default("Host", "ui mode changed(old night mode:" + ThemeModeUtil.getNightModeString(this.G) + " new night mode:" + ThemeModeUtil.getNightModeString(i2) + "), recreate", null, 4, null);
            getF0().recreate();
            return;
        }
        int i3 = configuration.orientation;
        if (this.F == i3) {
            return;
        }
        this.F = i3;
        if (isComponent()) {
            com.finogeeks.lib.applet.main.f fVar2 = this.B;
            if (fVar2 != null) {
                fVar2.c(i3);
                return;
            }
            return;
        }
        boolean z2 = Build.VERSION.SDK_INT < 24 && com.finogeeks.lib.applet.utils.y0.a() && !com.finogeeks.lib.applet.utils.i.a.a(getF0());
        if (!z2 && (fVar = this.B) != null) {
            fVar.c(i3);
        }
        ViewGroup content = (ViewGroup) getF0().findViewById(android.R.id.content);
        Intrinsics.checkExpressionValueIsNotNull(content, "content");
        ViewTreeObserver viewTreeObserver = content.getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener(new k0(viewTreeObserver, content, z2, i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str, String str2) {
        Window window = getF0().getWindow();
        if (window != null) {
            FrameLayout toastView = (FrameLayout) window.getDecorView().findViewWithTag("finToastView");
            if (toastView == null) {
                toastView = new ToastView(getF0(), getAppConfig());
                toastView.setTag("finToastView");
                View decorView = window.getDecorView();
                Intrinsics.checkExpressionValueIsNotNull(decorView, "window.decorView");
                ((FrameLayout) com.finogeeks.lib.applet.modules.ext.c.a(decorView)).addView(toastView);
            }
            ((ToastView) com.finogeeks.lib.applet.modules.ext.c.a(toastView)).showForever(str, str2);
        }
    }

    public final void b(int i2, Function1<? super PageCore, Unit> block) {
        PageCore pageCoreB;
        Intrinsics.checkParameterIsNotNull(block, "block");
        com.finogeeks.lib.applet.main.f fVar = this.B;
        if (fVar == null || (pageCoreB = fVar.b(i2)) == null) {
            return;
        }
        block.invoke(pageCoreB);
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public void b(ValueCallback<String> valueCallback) {
        Page pageG;
        com.finogeeks.lib.applet.main.f fVar = this.B;
        String pageViewUserAgent = (fVar == null || (pageG = fVar.g()) == null) ? null : pageG.getPageViewUserAgent();
        if (valueCallback != null) {
            valueCallback.onReceiveValue(pageViewUserAgent);
        }
    }

    public final void b(FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        FinAppInfo c2 = getC();
        c2.setAppId(finAppInfo.getAppId());
        Integer sequence = finAppInfo.getSequence();
        if ((sequence == null || sequence.intValue() != -1) && sequence != null) {
            c2.setSequence(sequence);
        }
        c2.setAppType(finAppInfo.getAppType());
        c2.setStartParams(finAppInfo.getStartParams());
        c2.setCryptInfo(finAppInfo.getCryptInfo());
        c2.setFinStoreConfig(finAppInfo.getFinStoreConfig());
        c2.setGrayAppletVersionConfigs(finAppInfo.getGrayAppletVersionConfigs());
        c2.setStartTime(finAppInfo.getStartTime());
        c2.setLaunchTime(finAppInfo.getLaunchTime());
        c2.setFromManager(finAppInfo.isFromManager());
        c2.setReLaunchMode(finAppInfo.getReLaunchMode());
        c2.setExtraData(finAppInfo.getExtraData());
        c2.setForceUpdate(finAppInfo.isForceUpdate());
        if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) finAppInfo.getCustomAppAvatar())) {
            c2.setCustomAppAvatar(finAppInfo.getCustomAppAvatar());
        }
        if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) finAppInfo.getCustomAppTitle())) {
            c2.setCustomAppTitle(finAppInfo.getCustomAppTitle());
        }
        Boolean boolIsDisableTbs = finAppInfo.isDisableTbs();
        if (boolIsDisableTbs != null) {
            c2.setDisableTbs(boolIsDisableTbs);
        }
        Boolean boolIsEnableHoleRender = finAppInfo.isEnableHoleRender();
        if (boolIsEnableHoleRender != null) {
            c2.setEnableHoleRender(boolIsEnableHoleRender);
        }
        Integer themeStyle = finAppInfo.getThemeStyle();
        if (themeStyle != null) {
            c2.setThemeStyle(Integer.valueOf(themeStyle.intValue()));
        }
        Integer backgroundColorContent = finAppInfo.getBackgroundColorContent();
        if (backgroundColorContent != null) {
            c2.setBackgroundColorContent(backgroundColorContent);
        }
        Boolean boolIsWakeUnlock = finAppInfo.isWakeUnlock();
        if (boolIsWakeUnlock != null) {
            c2.setWakeUnlock(boolIsWakeUnlock);
        }
        Boolean appletAutoAuthorize = finAppInfo.getAppletAutoAuthorize();
        if (appletAutoAuthorize != null) {
            c2.setAppletAutoAuthorize(appletAutoAuthorize);
        }
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    protected void a(String script, FinSimpleCallback<String> callback) {
        Page pageG;
        Intrinsics.checkParameterIsNotNull(script, "script");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        com.finogeeks.lib.applet.main.f fVar = this.B;
        AppService appService = (fVar == null || (pageG = fVar.g()) == null) ? null : pageG.M;
        if (!Intrinsics.areEqual((Object) (appService != null ? Boolean.valueOf(appService.getD()) : null), (Object) true)) {
            callback.onError(Error.ErrorCodeAppletServiceNotReady, getF0().getString(R.string.fin_applet_console_is_not_ready));
        } else if (appService != null) {
            appService.executeJavaScript(script, new t0(callback));
        }
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    protected void b(String eventId, String data) {
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        IEventRecorder.a.a(CommonKt.getEventRecorder(), com.finogeeks.lib.applet.modules.ext.u.g(getC().getAppId()), getC().getAppVersion(), getC().getSequence(), getC().isGrayVersion(), getC().getFrameworkVersion(), getC().getGroupId(), x().getApiServer(), System.currentTimeMillis(), data, getC().getFrom(), (IEventRecorder.c) null, 1024, (Object) null);
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public void b(boolean z2) {
        if (getM()) {
            R();
            getF0().finish();
        } else {
            Z();
            R();
        }
    }

    public final void b(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        W().remove(callback);
    }

    public final void b(Function1<? super a, Unit> action) {
        Intrinsics.checkParameterIsNotNull(action, "action");
        if (this.Q.isInitialized()) {
            com.finogeeks.lib.applet.modules.ext.j.a(W(), new s(action));
        }
    }

    public final void a(Function1<? super Boolean, Unit> function1) {
        a("navigateBack", (ICallback) null, new g(new f(function1)));
    }

    public final void a(String event, String params, boolean z2, ICallback iCallback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(params, "params");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("onPageEvent(%s, %s)", Arrays.copyOf(new Object[]{event, params}, 2));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        FLog.d$default("Host", str, null, 4, null);
        a(event, iCallback, new m0(event, params, z2, iCallback));
    }

    private final void a(String str, ICallback iCallback, Function0<Unit> function0) {
        if (Intrinsics.areEqual(str, "navigateBack")) {
            Page pageR = r();
            if (pageR == null) {
                if (iCallback != null) {
                    iCallback.onFail();
                    return;
                }
                return;
            } else {
                com.finogeeks.lib.applet.page.b bVar = (com.finogeeks.lib.applet.page.b) (!(pageR instanceof com.finogeeks.lib.applet.page.b) ? null : pageR);
                if (bVar != null && bVar.A()) {
                    ((com.finogeeks.lib.applet.page.b) pageR).a(new o(pageR, function0));
                    return;
                } else {
                    function0.invoke();
                    return;
                }
            }
        }
        function0.invoke();
    }

    public void a(int i2, int i3, Intent intent) {
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        iFinAppletLoader.onActivityResult(i2, i3, intent, null);
    }

    public final void a(int i2, Function1<? super Page, Unit> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        com.finogeeks.lib.applet.main.f fVar = this.B;
        Page pageG = null;
        Page pageA = fVar != null ? fVar.a(i2) : null;
        if (pageA == null) {
            com.finogeeks.lib.applet.main.f fVar2 = this.B;
            if (fVar2 != null) {
                pageG = fVar2.g();
            }
        } else {
            pageG = pageA;
        }
        if (pageG != null) {
            block.invoke(pageG);
        }
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public void a(ValueCallback<String> valueCallback) {
        Page pageG;
        com.finogeeks.lib.applet.main.f fVar = this.B;
        String htmlWebViewUrl = (fVar == null || (pageG = fVar.g()) == null) ? null : pageG.getHtmlWebViewUrl();
        if (valueCallback != null) {
            valueCallback.onReceiveValue(htmlWebViewUrl);
        }
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public void a(FinCallback<Object> finCallback) {
        Page pageG;
        com.finogeeks.lib.applet.main.f fVar = this.B;
        if (Intrinsics.areEqual((Object) ((fVar == null || (pageG = fVar.g()) == null) ? null : Boolean.valueOf(pageG.p())), (Object) true)) {
            if (finCallback != null) {
                finCallback.onSuccess(null);
            }
        } else if (finCallback != null) {
            finCallback.onError(-1, "reloadCurrentWebView failed");
        }
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    protected void a(String appId, String str) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        IFinAppletLoader iFinAppletLoader = this.A;
        if (iFinAppletLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletLoader");
        }
        iFinAppletLoader.a(appId, str);
        moveTaskToFront();
    }

    public final void a(String event, String params, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a(event, callback, new y(event, params, callback));
    }

    public final void a(String name, String str, com.finogeeks.lib.applet.ipc.f fVar) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        a("callInMainProcess", new i(name, str, fVar));
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    public void a(boolean z2) {
        CapsuleView capsuleViewZ;
        AppHost appHost = (AppHost) (!(this instanceof AppHost) ? null : this);
        if (appHost == null || (capsuleViewZ = appHost.Z()) == null || !capsuleViewZ.a()) {
            return;
        }
        capsuleViewZ.a(z2);
    }

    public static /* synthetic */ void a(Host host, FinAppInfo finAppInfo, boolean z2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                z2 = true;
            }
            host.a(finAppInfo, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateAppInfo");
    }

    public final void a(FinAppInfo finAppInfo, boolean z2) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        a(finAppInfo);
        c(finAppInfo);
        if (this.D != null && c() != null) {
            com.finogeeks.lib.applet.api.c cVar = this.D;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apisManager");
            }
            cVar.c(c());
        }
        if (this.E != null && c() != null) {
            com.finogeeks.lib.applet.api.f fVar = this.E;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webApisManager");
            }
            fVar.c(c());
        }
        if (z2) {
            U();
        }
    }

    private final FinStoreApp a(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        try {
            return (FinStoreApp) CommonKt.getGSon().fromJson(w(), FinStoreApp.class);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void a(String organId, List<? extends DomainCrt> domainCrts) {
        Intrinsics.checkParameterIsNotNull(organId, "organId");
        Intrinsics.checkParameterIsNotNull(domainCrts, "domainCrts");
        FLog.d$default("Host", "syncDomainCrts " + organId + ", " + getC().getGroupId() + ", \r\n " + domainCrts, null, 4, null);
        if (Intrinsics.areEqual(organId, getC().getGroupId())) {
            v().setDomainCrts(domainCrts);
        }
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    protected void a(FinAppProcess finAppProcess, Function0<Unit> action) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(action, "action");
        if (finAppProcess.getB() == Process.myPid() && finAppProcess.getC() == getF0().getTaskId() && Intrinsics.areEqual(finAppProcess.getD(), m()) && Intrinsics.areEqual(finAppProcess.getF(), getAppId())) {
            action.invoke();
        }
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    protected void a() {
        if (!getFinAppConfig().isBindAppletWithMainProcess() || getN()) {
            return;
        }
        FLog.d$default("Host", "binderDied,kill process", null, 4, null);
        O();
    }

    public final void a(com.finogeeks.lib.applet.main.queue.b event, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        t().a(event, function1);
    }

    public static /* synthetic */ void a(Host host, String str, String str2, String str3, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                str = null;
            }
            if ((i2 & 2) != 0) {
                str2 = null;
            }
            if ((i2 & 4) != 0) {
                str3 = null;
            }
            host.b(str, str2, str3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: restartApplet");
    }

    protected final FinAppInfo a(String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            FinAppInfo finAppInfo = (FinAppInfo) CommonKt.getGSon().fromJson(str, FinAppInfo.class);
            Intrinsics.checkExpressionValueIsNotNull(finAppInfo, "finAppInfo");
            if (finAppInfo.getStartParams() != null) {
                if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) str2)) {
                    FinAppInfo.StartParams startParams = finAppInfo.getStartParams();
                    if (startParams != null) {
                        startParams.pageURL = str2;
                    }
                    FinAppInfo.StartParams startParams2 = finAppInfo.getStartParams();
                    if (startParams2 != null) {
                        startParams2.launchParams = str3;
                    }
                }
            } else {
                finAppInfo.setStartParams(new FinAppInfo.StartParams(str2, str3));
            }
            finAppInfo.setLaunchTime(jCurrentTimeMillis);
            finAppInfo.setStartTime(jCurrentTimeMillis);
            finAppInfo.setPendingRecordAppletLaunch(true);
            return finAppInfo;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    protected void a(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        if (getN()) {
            return;
        }
        String appId = getAppId();
        String strM = m();
        FLog.d$default("Host", "killDuplicateApplet " + appId + ", " + strM, null, 4, null);
        if (Intrinsics.areEqual(finAppProcess.getF(), appId)) {
            if (finAppProcess.getB() != Process.myPid() || (!Intrinsics.areEqual(finAppProcess.getD(), strM))) {
                FLog.d$default("Host", "killDuplicateApplet", null, 4, null);
                O();
            }
        }
    }

    public final void a(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        W().add(callback);
    }

    static /* synthetic */ void a(Host host, String str, String str2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                str = "";
            }
            host.c(str, str2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showGlobalAppDialog");
    }
}
