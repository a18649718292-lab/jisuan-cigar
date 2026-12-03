package com.finogeeks.lib.applet.sdk.impl;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.anim.Anim;
import com.finogeeks.lib.applet.anim.AnimKt;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppManager;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.db.entity.BackgroundFetchData;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.tbs.TbsInitializer;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.ipc.FinAppAIDLRouter;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.ipc.FinAppProcessPool;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.main.host.ComponentHost;
import com.finogeeks.lib.applet.main.host.ComponentHostManager;
import com.finogeeks.lib.applet.model.AppletDownLoadInfo;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.model.PrivacyInfo;
import com.finogeeks.lib.applet.modules.applet_scope.config.AppletScopeManagerConfig;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.modules.p008favorite.resp.FavoriteAppletListResp;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.modules.webview.WebViewCookieManager;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.AppRuntimeDomain;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.p012rest.model.PrivacyInfoRest;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.FinFilePathType;
import com.finogeeks.lib.applet.sdk.api.IAppletApiManager;
import com.finogeeks.lib.applet.sdk.api.IAppletHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletLifecycleCallback;
import com.finogeeks.lib.applet.sdk.api.IAppletLifecycleObserver;
import com.finogeeks.lib.applet.sdk.api.IAppletOpenTypeHandler;
import com.finogeeks.lib.applet.sdk.api.IEmbeddedPluginInitCallback;
import com.finogeeks.lib.applet.sdk.api.IUserInfoHandler;
import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.LocalFinAppletRequest;
import com.finogeeks.lib.applet.sdk.component.ComponentCallback;
import com.finogeeks.lib.applet.sdk.model.FavoriteAppletListRequest;
import com.finogeeks.lib.applet.sdk.model.FetchBindAppletRequest;
import com.finogeeks.lib.applet.sdk.model.FetchBindAppletResponse;
import com.finogeeks.lib.applet.sdk.model.ParsedAppletInfo;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.sdk.model.SearchAppletRequest;
import com.finogeeks.lib.applet.sdk.model.SearchAppletResponse;
import com.finogeeks.lib.applet.sdk.model.StartAppletDecryptRequest;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.p0;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.network.embedded.q2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletApiManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002æ\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\r2\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\u000fJA\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00122\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0013JI\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00122\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0015JO\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0018J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\u001bJ1\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00062\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001d\u0010\fJ\u0099\u0001\u0010,\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010!2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00122\u0006\u0010&\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010#2\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b,\u0010-J±\u0001\u0010,\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010!2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00122\u0006\u0010&\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010#2\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b,\u00101J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u00104J=\u00109\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020'2\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b9\u0010:J'\u0010>\u001a\u00020\n2\u0006\u0010<\u001a\u00020;2\u0006\u00103\u001a\u0002022\u0006\u0010\t\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010AJ!\u0010E\u001a\u0004\u0018\u00010\u00062\u0006\u0010B\u001a\u00020\u00062\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ)\u0010G\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bG\u0010HJ)\u0010I\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bI\u0010HJ1\u0010I\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00062\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bI\u0010LJ!\u0010M\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bM\u0010AJ)\u0010M\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010N\u001a\u00020JH\u0016¢\u0006\u0004\bM\u0010OJ!\u0010P\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010AJ)\u0010P\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010N\u001a\u00020JH\u0016¢\u0006\u0004\bP\u0010OJ\u0017\u0010Q\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010\u0003J\u0017\u0010T\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bT\u0010RJ\u000f\u0010U\u001a\u00020\nH\u0016¢\u0006\u0004\bU\u0010\u0003J\u000f\u0010V\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010\u0003J'\u0010Z\u001a\u00020\n2\b\u0010W\u001a\u0004\u0018\u00010\u00062\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\n0XH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010^\u001a\u00020\n2\u0006\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b^\u0010_J\u0017\u0010b\u001a\u00020\n2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020\n2\u0006\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\bf\u0010gJ\u0017\u0010j\u001a\u00020\n2\u0006\u0010i\u001a\u00020hH\u0016¢\u0006\u0004\bj\u0010kJ'\u0010l\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\bH\u0016¢\u0006\u0004\bl\u0010mJ/\u0010l\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010n\u001a\u00020'2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\bH\u0016¢\u0006\u0004\bl\u0010oJC\u0010s\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010p\u001a\u0004\u0018\u00010\u00062\b\u0010q\u001a\u0004\u0018\u00010\u00062\u0006\u0010r\u001a\u00020\u00102\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\bH\u0016¢\u0006\u0004\bs\u0010tJ\u001f\u0010v\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\u0006H\u0016¢\u0006\u0004\bv\u0010wJ\u001f\u0010v\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010u\u001a\u00020\u0006H\u0016¢\u0006\u0004\bv\u0010xJ\u001d\u0010y\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0016¢\u0006\u0004\by\u0010zJ\u001d\u0010{\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0016¢\u0006\u0004\b{\u0010zJ\u001f\u0010}\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010|0\bH\u0016¢\u0006\u0004\b}\u0010zJ:\u0010\u007f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010~\u001a\u00020\u00062\b\u0010u\u001a\u0004\u0018\u00010\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001c\u0010\u0083\u0001\u001a\u00020\n2\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001c\u0010\u0087\u0001\u001a\u00020\n2\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001c\u0010\u008b\u0001\u001a\u00020\n2\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001c\u0010\u008f\u0001\u001a\u00020\n2\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0014\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001c\u0010\u0093\u0001\u001a\u0004\u0018\u0001052\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J%\u0010\u0093\u0001\u001a\u0004\u0018\u0001052\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010\u0095\u0001\u001a\u00020JH\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0096\u0001J\u001c\u0010\u0097\u0001\u001a\u0004\u0018\u0001052\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0094\u0001J\u0019\u0010\u0098\u0001\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0098\u0001\u0010RJ\u0019\u0010\u009a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010#H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001d\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0099\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001a\u0010\u009e\u0001\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0011\u0010 \u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b \u0001\u0010\u0003J\u0019\u0010¡\u0001\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0005\b¡\u0001\u0010RJ\u001c\u0010¢\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001c\u0010¤\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J+\u0010§\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010¦\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b§\u0001\u0010¨\u0001J!\u0010©\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0005\b©\u0001\u0010xJ4\u0010«\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0007\u0010¦\u0001\u001a\u00020\u00062\u0007\u0010ª\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J+\u0010°\u0001\u001a\u00020\n2\b\u0010®\u0001\u001a\u00030\u00ad\u00012\r\u0010\t\u001a\t\u0012\u0005\u0012\u00030¯\u00010\bH\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J+\u0010µ\u0001\u001a\u00020\n2\b\u0010³\u0001\u001a\u00030²\u00012\r\u0010\t\u001a\t\u0012\u0005\u0012\u00030´\u00010\bH\u0016¢\u0006\u0006\bµ\u0001\u0010¶\u0001J+\u0010º\u0001\u001a\u00020\n2\b\u0010¸\u0001\u001a\u00030·\u00012\r\u0010\t\u001a\t\u0012\u0005\u0012\u00030¹\u00010\bH\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J4\u0010¾\u0001\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0010\u0010\t\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010½\u00010¼\u0001H\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u001a\u0010À\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J$\u0010À\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010Ã\u0001\u001a\u00030Â\u0001H\u0016¢\u0006\u0006\bÀ\u0001\u0010Ä\u0001JG\u0010Ç\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\r\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060#2\u0014\u0010\t\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Æ\u00010#0¼\u0001H\u0016¢\u0006\u0006\bÇ\u0001\u0010È\u0001JP\u0010Ç\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\r\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060#2\u0007\u0010É\u0001\u001a\u00020'2\u0014\u0010\t\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Æ\u00010#0¼\u0001H\u0016¢\u0006\u0006\bÇ\u0001\u0010Ê\u0001J\u001b\u0010Ì\u0001\u001a\u00020\u00062\u0007\u0010Ë\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\bÌ\u0001\u0010¥\u0001J\u001b\u0010Î\u0001\u001a\u00020\u00062\u0007\u0010Í\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\bÎ\u0001\u0010¥\u0001J:\u0010Ð\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0005\u0012\u00030Ï\u00010¼\u0001H\u0016¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J%\u0010Ó\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\t\u0010\t\u001a\u0005\u0018\u00010Ò\u0001H\u0016¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J%\u0010Ö\u0001\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0007\u0010Õ\u0001\u001a\u00020'H\u0016¢\u0006\u0006\bÖ\u0001\u0010×\u0001J!\u0010Ø\u0001\u001a\u00020\n2\r\u0010\t\u001a\t\u0012\u0004\u0012\u00020\u00060¼\u0001H\u0016¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u001b\u0010Û\u0001\u001a\u00020\n2\u0007\u0010Ú\u0001\u001a\u00020'H\u0016¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u001b\u0010Ý\u0001\u001a\u00020\n2\u0007\u0010Ú\u0001\u001a\u00020'H\u0016¢\u0006\u0006\bÝ\u0001\u0010Ü\u0001J$\u0010ß\u0001\u001a\u00020\n2\u0007\u0010Þ\u0001\u001a\u00020\u00062\u0007\u0010Ú\u0001\u001a\u00020'H\u0002¢\u0006\u0006\bß\u0001\u0010×\u0001R!\u0010å\u0001\u001a\u00030à\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001¨\u0006ç\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/impl/AppletApiManagerImpl;", "Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager;", "<init>", "()V", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "", "appId", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "callback", "", "startApplet", "(Landroid/content/Context;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "", "startParams", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "", "sequence", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "apiServer", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "offlineLibraryPath", "offlineAppletPath", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/sdk/model/StartAppletDecryptRequest;", "startAppletDecryptRequest", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/sdk/model/StartAppletDecryptRequest;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "qrCode", "startAppletByQrcode", "appVersion", "appTitle", "appAvatar", "Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;", "appRuntimeDomain", "", "Lcom/finogeeks/lib/applet/rest/model/Package;", "packages", "frameworkPath", "", "frameworkUseCache", "Landroid/graphics/Bitmap;", "avatarBitmap", "appApiWhiteList", "startLocalApplet", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;Ljava/util/List;Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Ljava/lang/String;ZLandroid/graphics/Bitmap;Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "appletPath", "appletPassword", "appletUseCache", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;Ljava/util/List;Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLandroid/graphics/Bitmap;Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;", FLogCommonTag.REQUEST, "(Landroid/content/Context;Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", Performance.EntryName.APP_INFO, "isSingleTask", "isSingleProcess", "startAppletInAssets", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/client/FinAppInfo;ZZLcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;", "startComponent", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;)V", "getAppletSourcePath", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", ImageEditeActivity.EXTRA_FILE_PATH, "Lcom/finogeeks/lib/applet/sdk/api/FinFilePathType;", "pathType", "generateFinFilePath", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/sdk/api/FinFilePathType;)Ljava/lang/String;", "getFinFileAbsolutePathCanNoExist", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getFinFileAbsolutePath", "Lcom/finogeeks/lib/applet/modules/store/FinAppletType;", "finAppletType", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/store/FinAppletType;)Ljava/lang/String;", "getAppletTempPath", "appletType", "(Landroid/content/Context;Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/store/FinAppletType;)Ljava/lang/String;", "getAppletUserDataPath", "closeApplet", "(Ljava/lang/String;)V", "closeApplets", "finishRunningApplet", "finishAllRunningApplets", "clearApplets", "userId", "Lkotlin/Function0;", "completion", "clearUserCache", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcom/finogeeks/lib/applet/anim/Anim;", "anim", "setActivityTransitionAnim", "(Lcom/finogeeks/lib/applet/anim/Anim;)V", "Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler;", "appletHandler", "setAppletHandler", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler;)V", "Lcom/finogeeks/lib/applet/sdk/api/IAppletOpenTypeHandler;", "appletOpenTypeHandler", "setAppletOpenTypeHandler", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletOpenTypeHandler;)V", "Lcom/finogeeks/lib/applet/sdk/api/IUserInfoHandler;", "userInfoHandler", "setUserInfoHandler", "(Lcom/finogeeks/lib/applet/sdk/api/IUserInfoHandler;)V", "captureAppletPicture", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "snapShotWholePage", "(Ljava/lang/String;ZLcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "funcName", "funcParams", "webViewId", "callJS", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "params", "sendCustomEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "(Landroid/content/Context;Ljava/lang/String;)V", "getCurrentWebViewURL", "(Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "getCurrentWebViewUserAgent", "", "reloadCurrentWebView", "name", "callInAppletProcess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager$AppletProcessCallHandler;", "appletProcessCallHandler", "setAppletProcessCallHandler", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager$AppletProcessCallHandler;)V", "Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager$AppletSessionCallback;", "appletSessionCallback", "setAppletSessionCallback", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager$AppletSessionCallback;)V", "Lcom/finogeeks/lib/applet/sdk/api/IAppletLifecycleCallback;", "appletLifecycleCallback", "setAppletLifecycleCallback", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletLifecycleCallback;)V", "Lcom/finogeeks/lib/applet/sdk/api/IAppletLifecycleObserver;", "appletLifecycleObserver", "setAppletLifecycleObserver", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletLifecycleObserver;)V", "getCurrentAppletId", "()Ljava/lang/String;", "getAppletInfo", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/client/FinAppInfo;", "appType", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/store/FinAppletType;)Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getAppletInfoFromRunning", "moveTaskToFront", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "getUsedApplets", "()Ljava/util/List;", "getUsedApplet", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "isUsedApplet", "(Ljava/lang/String;)Z", "removeAllUsedApplets", "removeUsedApplet", "getFinAppProcessId", "(Ljava/lang/String;)Ljava/lang/Integer;", "getAppletActivityName", "(Ljava/lang/String;)Ljava/lang/String;", ImagesContract.URL, "removeCookie", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "removeAllCookies", "cookie", "setCookie", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/sdk/model/SearchAppletRequest;", "searchAppletRequest", "Lcom/finogeeks/lib/applet/sdk/model/SearchAppletResponse;", "searchApplet", "(Lcom/finogeeks/lib/applet/sdk/model/SearchAppletRequest;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/sdk/model/FetchBindAppletRequest;", "fetchBindAppletRequest", "Lcom/finogeeks/lib/applet/sdk/model/FetchBindAppletResponse;", "getBindApplets", "(Lcom/finogeeks/lib/applet/sdk/model/FetchBindAppletRequest;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/sdk/model/FavoriteAppletListRequest;", "favoriteAppletListRequest", "Lcom/finogeeks/lib/applet/modules/favorite/resp/FavoriteAppletListResp;", "getFavoriteApplets", "(Lcom/finogeeks/lib/applet/sdk/model/FavoriteAppletListRequest;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "Lcom/finogeeks/lib/applet/sdk/model/ParsedAppletInfo;", "parseAppletInfoFromWXQrCode", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "openPrivacyManage", "(Landroid/content/Context;)V", "Lcom/finogeeks/lib/applet/modules/applet_scope/config/AppletScopeManagerConfig;", "config", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/modules/applet_scope/config/AppletScopeManagerConfig;)V", "appIds", "Lcom/finogeeks/lib/applet/model/AppletDownLoadInfo;", "downloadApplets", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "isBatchDownloadApplets", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;ZLcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "originText", "generateTokenWithOriginText", BackgroundFetchData.TOKEN, "originTextWithToken", "Lcom/finogeeks/lib/applet/model/PrivacyInfo;", "getPrivacyInfo", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "Lcom/finogeeks/lib/applet/sdk/api/IEmbeddedPluginInitCallback;", "initEmbeddedPlugin", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/sdk/api/IEmbeddedPluginInitCallback;)V", "visible", "changMoreMenuRedDotVisibility", "(Ljava/lang/String;Z)V", "getCurrentPagePath", "(Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "hidden", "setCurrentPageCapsuleMoreMenuBtnHidden", "(Z)V", "setCurrentPageCapsuleCloseBtnHidden", "paramKey", "dispatchCapsuleButtonHiddenState", "Lcom/finogeeks/lib/applet/modules/webview/WebViewCookieManager;", "cookieManager$delegate", "Lkotlin/Lazy;", "getCookieManager", "()Lcom/finogeeks/lib/applet/modules/webview/WebViewCookieManager;", "cookieManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppletApiManagerImpl implements IAppletApiManager {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletApiManagerImpl.class), "cookieManager", "getCookieManager()Lcom/finogeeks/lib/applet/modules/webview/WebViewCookieManager;"))};
    private final Lazy a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$a */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$a0 */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    public static final class a0 extends FinSimpleCallback<String> {
        final /* synthetic */ ComponentCallback a;

        a0(ComponentCallback componentCallback) {
            this.a = componentCallback;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            this.a.onSuccess(str);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.a.onError(i, str);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$b */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"callInAppletProcess", "", "finAppProcess", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ FinCallback d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$b$a */
        /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {
            final /* synthetic */ FinAppProcess b;

            a(FinAppProcess finAppProcess) {
                this.b = finAppProcess;
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                FLog.d$default("AppletApiManagerImpl", "callInAppletProcess:fail : " + this.b.getF(), null, 4, null);
                FinCallback finCallback = b.this.d;
                if (finCallback != null) {
                    if (str == null) {
                        str = "failure";
                    }
                    finCallback.onError(i, str);
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                String string;
                FLog.d$default("AppletApiManagerImpl", "callInAppletProcess:cancel : " + this.b.getF(), null, 4, null);
                FinCallback finCallback = b.this.d;
                if (finCallback != null) {
                    Context contextC = com.finogeeks.lib.applet.utils.f.c();
                    if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_canceled)) == null) {
                        string = "";
                    }
                    finCallback.onError(Error.ErrorCodeCanceled, string);
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String str) {
                FLog.d$default("AppletApiManagerImpl", "callInAppletProcess:success : " + this.b.getF(), null, 4, null);
                FinCallback finCallback = b.this.d;
                if (finCallback != null) {
                    finCallback.onSuccess(str);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, FinCallback finCallback) {
            super(1);
            this.b = str;
            this.c = str2;
            this.d = finCallback;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            FinAppAIDLRouter.h.a(finAppProcess, this.b, this.c, new a(finAppProcess));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$c */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class c extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b bVar) {
            super(1);
            this.b = bVar;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            this.b.a(finAppProcess);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$d */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ FinCallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, FinCallback finCallback) {
            super(0);
            this.b = str;
            this.c = finCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String string;
            FLog.d$default("AppletApiManagerImpl", "callInAppletProcess, no applet process matched! " + this.b, null, 4, null);
            FinCallback finCallback = this.c;
            if (finCallback != null) {
                Context contextC = com.finogeeks.lib.applet.utils.f.c();
                if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
                    string = "no applet process";
                }
                finCallback.onError(Error.ErrorCodeNoAppletProcess, com.finogeeks.lib.applet.modules.ext.u.a(string, null, 1, null));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$e */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"callJS", "", "finAppProcess", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ FinCallback e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$e$a */
        /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {
            a() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                FinCallback finCallback = e.this.e;
                if (str == null) {
                    str = "callJS function failed!";
                }
                finCallback.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                String string;
                FinCallback finCallback = e.this.e;
                Context contextC = com.finogeeks.lib.applet.utils.f.c();
                if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_canceled)) == null) {
                    string = "";
                }
                finCallback.onError(Error.ErrorCodeCanceled, string);
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String str) {
                FinCallback finCallback = e.this.e;
                if (str == null) {
                    str = "";
                }
                finCallback.onSuccess(str);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, String str2, int i, FinCallback finCallback) {
            super(1);
            this.b = str;
            this.c = str2;
            this.d = i;
            this.e = finCallback;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            FinAppAIDLRouter.h.a(finAppProcess, this.b, this.c, this.d, new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$f */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class f extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(e eVar) {
            super(1);
            this.b = eVar;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            this.b.a(finAppProcess);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$g */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ FinCallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, FinCallback finCallback) {
            super(0);
            this.b = str;
            this.c = finCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String string;
            FLog.d$default("AppletApiManagerImpl", "callJS, no applet process matched! " + this.b, null, 4, null);
            FinCallback finCallback = this.c;
            Context contextC = com.finogeeks.lib.applet.utils.f.c();
            if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
                string = "no applet process";
            }
            finCallback.onError(Error.ErrorCodeNoAppletProcess, com.finogeeks.lib.applet.modules.ext.u.a(string, null, 1, null));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$h */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"captureAppletPicture", "", "finAppProcess", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ boolean b;
        final /* synthetic */ FinCallback c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$h$a */
        /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
        public static final class a extends com.finogeeks.lib.applet.ipc.g.a {
            a() {
            }

            @Override // com.finogeeks.lib.applet.ipc.g
            public void a(Bitmap bitmap) {
                String string;
                if (bitmap != null) {
                    h.this.c.onSuccess(bitmap);
                    return;
                }
                FinCallback finCallback = h.this.c;
                Context contextC = com.finogeeks.lib.applet.utils.f.c();
                if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_capture_bitmap_failed)) == null) {
                    string = "Capture bitmap failed";
                }
                finCallback.onError(Error.ErrorCodeCaptureBitmapFailed, string);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(boolean z, FinCallback finCallback) {
            super(1);
            this.b = z;
            this.c = finCallback;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            FinAppAIDLRouter.h.a(finAppProcess, this.b, new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$i */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class i extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ h b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(h hVar) {
            super(1);
            this.b = hVar;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            this.b.a(finAppProcess);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$j */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ FinCallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, FinCallback finCallback) {
            super(0);
            this.b = str;
            this.c = finCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String strA;
            String string;
            FLog.d$default("AppletApiManagerImpl", "callJS, no applet process matched! " + this.b, null, 4, null);
            FinCallback finCallback = this.c;
            Context contextC = com.finogeeks.lib.applet.utils.f.c();
            if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_no_applet_process)) == null || (strA = com.finogeeks.lib.applet.modules.ext.u.a(string, null, 1, null)) == null) {
                strA = "no applet process";
            }
            finCallback.onError(Error.ErrorCodeNoAppletProcess, strA);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$k */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class k extends Lambda implements Function0<WebViewCookieManager> {
        public static final k b = new k();

        k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final WebViewCookieManager invoke() {
            return new WebViewCookieManager();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$l */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    public static final class l extends com.finogeeks.lib.applet.ipc.f.a {
        final /* synthetic */ FinSimpleCallback a;

        l(FinSimpleCallback finSimpleCallback) {
            this.a = finSimpleCallback;
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void a(int i, String str) {
            this.a.onError(i, str);
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void onCancel() {
        }

        @Override // com.finogeeks.lib.applet.ipc.f
        public void onSuccess(String result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            this.a.onSuccess(result);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$m */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"getCurrentWebViewURL", "", "finAppProcess", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class m extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ FinCallback b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$m$a */
        /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {
            final /* synthetic */ FinAppProcess b;

            a(FinAppProcess finAppProcess) {
                this.b = finAppProcess;
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                FLog.d$default("AppletApiManagerImpl", "getCurrentWebViewURL:fail : " + this.b.getF(), null, 4, null);
                FinCallback finCallback = m.this.b;
                if (str == null) {
                    str = "failed";
                }
                finCallback.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                String string;
                FLog.d$default("AppletApiManagerImpl", "getCurrentWebViewURL:cancel : " + this.b.getF(), null, 4, null);
                FinCallback finCallback = m.this.b;
                Context contextC = com.finogeeks.lib.applet.utils.f.c();
                if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_canceled)) == null) {
                    string = "";
                }
                finCallback.onError(Error.ErrorCodeCanceled, string);
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String str) {
                FLog.d$default("AppletApiManagerImpl", "getCurrentWebViewURL:success : " + this.b.getF() + "--" + str, null, 4, null);
                m.this.b.onSuccess(str);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(FinCallback finCallback) {
            super(1);
            this.b = finCallback;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            FinAppAIDLRouter.h.a(finAppProcess, new a(finAppProcess));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$n */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class n extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ m b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(m mVar) {
            super(1);
            this.b = mVar;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            this.b.a(finAppProcess);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$o */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class o extends Lambda implements Function0<Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ FinCallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(String str, FinCallback finCallback) {
            super(0);
            this.b = str;
            this.c = finCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String string;
            FLog.d$default("AppletApiManagerImpl", "getCurrentWebViewURL, no applet process matched! " + this.b, null, 4, null);
            FinCallback finCallback = this.c;
            Context contextC = com.finogeeks.lib.applet.utils.f.c();
            if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
                string = "no applet process";
            }
            finCallback.onError(Error.ErrorCodeNoAppletProcess, com.finogeeks.lib.applet.modules.ext.u.a(string, null, 1, null));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$p */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"getCurrentWebViewUserAgent", "", "finAppProcess", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class p extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ FinCallback b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$p$a */
        /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {
            final /* synthetic */ FinAppProcess b;

            a(FinAppProcess finAppProcess) {
                this.b = finAppProcess;
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                FLog.d$default("AppletApiManagerImpl", "getCurrentWebViewUserAgent:fail : " + this.b.getF(), null, 4, null);
                FinCallback finCallback = p.this.b;
                if (str == null) {
                    str = "failed";
                }
                finCallback.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                String string;
                FLog.d$default("AppletApiManagerImpl", "getCurrentWebViewUserAgent:cancel : " + this.b.getF(), null, 4, null);
                FinCallback finCallback = p.this.b;
                Context contextC = com.finogeeks.lib.applet.utils.f.c();
                if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_canceled)) == null) {
                    string = "";
                }
                finCallback.onError(Error.ErrorCodeCanceled, string);
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String str) {
                FLog.d$default("AppletApiManagerImpl", "getCurrentWebViewUserAgent:success : " + this.b.getF() + "--" + str, null, 4, null);
                p.this.b.onSuccess(str);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(FinCallback finCallback) {
            super(1);
            this.b = finCallback;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            FinAppAIDLRouter.h.b(finAppProcess, new a(finAppProcess));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$q */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class q extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ p b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(p pVar) {
            super(1);
            this.b = pVar;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            this.b.a(finAppProcess);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$r */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ FinCallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(String str, FinCallback finCallback) {
            super(0);
            this.b = str;
            this.c = finCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String string;
            FLog.d$default("AppletApiManagerImpl", "getCurrentWebViewUserAgent, no applet process matched! " + this.b, null, 4, null);
            FinCallback finCallback = this.c;
            Context contextC = com.finogeeks.lib.applet.utils.f.c();
            if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
                string = "no applet process";
            }
            finCallback.onError(Error.ErrorCodeNoAppletProcess, com.finogeeks.lib.applet.modules.ext.u.a(string, null, 1, null));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$s */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class s implements com.finogeeks.lib.applet.f.e.d<ApiResponse<PrivacyInfoRest>> {
        final /* synthetic */ Context a;
        final /* synthetic */ FinSimpleCallback b;
        final /* synthetic */ FinSimpleCallback c;
        final /* synthetic */ Context d;

        public s(Context context, FinSimpleCallback finSimpleCallback, FinSimpleCallback finSimpleCallback2, Context context2) {
            this.a = context;
            this.b = finSimpleCallback;
            this.c = finSimpleCallback2;
            this.d = context2;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<PrivacyInfoRest>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            this.c.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(this.d, R.string.fin_applet_error_code_net_work_error, new Object[0]));
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<PrivacyInfoRest>> call, com.finogeeks.lib.applet.f.e.l<ApiResponse<PrivacyInfoRest>> response) {
            String htmlStr;
            String customDocName;
            String customDocUrl;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (!response.d()) {
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                new Throwable(errorMsg);
                if (apiErrorConvert != null) {
                    this.c.onError(apiErrorConvert.getErrorLocalCode(this.d), apiErrorConvert.getErrorMsg(this.d));
                    return;
                } else {
                    this.c.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(this.d, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                    return;
                }
            }
            ApiResponse<PrivacyInfoRest> apiResponseA = response.a();
            if (apiResponseA == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.PrivacyInfoRest>");
            }
            ApiResponse<PrivacyInfoRest> apiResponse = apiResponseA;
            PrivacyInfo privacyInfo = new PrivacyInfo();
            String string = this.a.getString(R.string.fin_applet_privacy_protect_guide);
            Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…et_privacy_protect_guide)");
            privacyInfo.setDefaultPrivacyName(string);
            PrivacyInfoRest data = apiResponse.getData();
            String str = "";
            if (data == null || (htmlStr = data.getHtmlStr()) == null) {
                htmlStr = "";
            }
            privacyInfo.setDefaultPrivacyContent(htmlStr);
            PrivacyInfoRest data2 = apiResponse.getData();
            if (data2 == null || (customDocName = data2.getCustomDocName()) == null) {
                customDocName = "";
            }
            privacyInfo.setCustomPrivacyName(customDocName);
            PrivacyInfoRest data3 = apiResponse.getData();
            if (data3 != null && (customDocUrl = data3.getCustomDocUrl()) != null) {
                str = customDocUrl;
            }
            privacyInfo.setCustomPrivacyUrl(str);
            PrivacyInfoRest data4 = apiResponse.getData();
            privacyInfo.setUpdateTime(data4 != null ? data4.getUpdateTime() : 0L);
            this.b.onSuccess(privacyInfo);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$t */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    public static final class t extends com.finogeeks.lib.applet.i.tbs.a {
        final /* synthetic */ IEmbeddedPluginInitCallback a;

        t(IEmbeddedPluginInitCallback iEmbeddedPluginInitCallback) {
            this.a = iEmbeddedPluginInitCallback;
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void a() {
            IEmbeddedPluginInitCallback iEmbeddedPluginInitCallback = this.a;
            if (iEmbeddedPluginInitCallback != null) {
                iEmbeddedPluginInitCallback.onInitFinished(false);
            }
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void onViewInitFinished(boolean z) {
            IEmbeddedPluginInitCallback iEmbeddedPluginInitCallback = this.a;
            if (iEmbeddedPluginInitCallback != null) {
                iEmbeddedPluginInitCallback.onInitFinished(z);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$u */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"reloadCurrentWebView", "", "finAppProcess", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class u extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ FinCallback b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$u$a */
        /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {
            a() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                u.this.b.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String str) {
                u.this.b.onSuccess(null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(FinCallback finCallback) {
            super(1);
            this.b = finCallback;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            FinAppAIDLRouter.h.c(finAppProcess, new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$v */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class v extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ u b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(u uVar) {
            super(1);
            this.b = uVar;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            this.b.a(finAppProcess);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$w */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class w extends Lambda implements Function0<Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ FinCallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(String str, FinCallback finCallback) {
            super(0);
            this.b = str;
            this.c = finCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String string;
            FLog.d$default("AppletApiManagerImpl", "reloadCurrentWebView, no applet process matched! " + this.b, null, 4, null);
            FinCallback finCallback = this.c;
            Context contextC = com.finogeeks.lib.applet.utils.f.c();
            if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
                string = "no applet process";
            }
            finCallback.onError(Error.ErrorCodeNoAppletProcess, com.finogeeks.lib.applet.modules.ext.u.a(string, null, 1, null));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$x */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    static final class x<T> implements ValueCallback<Boolean> {
        public static final x a = new x();

        x() {
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(Boolean bool) {
            FLog.d$default("AppletApiManagerImpl", "removeAllCookies:" + bool, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$y */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class y implements Runnable {
        final /* synthetic */ ComponentHost b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$y$a */
        /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
        static final class a<T> implements ValueCallback<String> {
            a() {
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void onReceiveValue(String str) {
                FLog.d$default("AppletApiManagerImpl", "sendCustomEvent:success : " + y.this.d + " -- " + str, null, 4, null);
            }
        }

        y(ComponentHost componentHost, String str, String str2) {
            this.b = componentHost;
            this.c = str;
            this.d = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.sendToServiceJSBridge("onCustomEvent", this.c, null, new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$z */
    /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"sendCustomEvent", "", "finAppProcess", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class z extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ String b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.a$z$a */
        /* JADX INFO: compiled from: AppletApiManagerImpl.kt */
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {
            final /* synthetic */ FinAppProcess a;

            a(FinAppProcess finAppProcess) {
                this.a = finAppProcess;
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                FLog.d$default("AppletApiManagerImpl", "sendCustomEvent:fail : " + this.a.getF(), null, 4, null);
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                FLog.d$default("AppletApiManagerImpl", "sendCustomEvent:cancel : " + this.a.getF(), null, 4, null);
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String str) {
                FLog.d$default("AppletApiManagerImpl", "sendCustomEvent:success : " + this.a.getF(), null, 4, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(String str) {
            super(1);
            this.b = str;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            FinAppAIDLRouter.h.a(finAppProcess, "onCustomEvent", this.b, (Integer) null, new a(finAppProcess));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public AppletApiManagerImpl() {
        if (FinAppClient.INSTANCE.getApplication$finapplet_release() == null) {
            FLog.e$default("AppletApiManagerImpl", "use appletApiManager before please initialize SDK.", null, 4, null);
        } else {
            Application application$finapplet_release = FinAppClient.INSTANCE.getApplication$finapplet_release();
            if (application$finapplet_release == null) {
                Intrinsics.throwNpe();
            }
            if (!p0.c(application$finapplet_release)) {
                FLog.e$default("AppletApiManagerImpl", "The appletApiManager api is limited to the main process", null, 4, null);
            }
        }
        this.a = LazyKt.lazy(k.b);
    }

    private final WebViewCookieManager a() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (WebViewCookieManager) lazy.getValue();
    }

    private final void a(String str, boolean z2) throws JSONException {
        String currentAppletId = getCurrentAppletId();
        if (currentAppletId != null) {
            FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, currentAppletId, false, 2, null);
            if (finAppProcessA == null) {
                FLog.e$default("AppletApiManagerImpl", "Could not find FinAppProcess for appletId: " + currentAppletId, null, 4, null);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, z2);
                String string = jSONObject.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().apply { put…Key, hidden) }.toString()");
                FinAppAIDLRouter.h.b(finAppProcessA, "setCurrentPageCapsuleBtnHidden", string, null);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void callInAppletProcess(String appId, String name, String params, FinCallback<String> callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(name, "name");
        FinAppAIDLRouter.h.a(appId, new c(new b(name, params, callback)), new d(appId, callback));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void callJS(String appId, String funcName, String funcParams, int webViewId, FinCallback<String> callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppAIDLRouter.h.a(appId, new f(new e(funcName, funcParams, webViewId, callback)), new g(appId, callback));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void captureAppletPicture(String appId, FinCallback<Bitmap> callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        captureAppletPicture(appId, true, callback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void changMoreMenuRedDotVisibility(String appId, boolean visible) throws JSONException {
        if (appId == null) {
            appId = getCurrentAppletId();
        }
        if (appId != null) {
            FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
            if (finAppProcessA == null) {
                FLog.e$default("AppletApiManagerImpl", "no applet process found for appId: " + appId, null, 4, null);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("visible", visible);
                String string = jSONObject.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().apply { put…EY, visible) }.toString()");
                FinAppAIDLRouter.h.b(finAppProcessA, "changMoreMenuRedDotVisibility", string, null);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void clearApplets() {
        finishAllRunningApplets();
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.clearApplets();
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void clearUserCache(String userId, Function0<Unit> completion) {
        Intrinsics.checkParameterIsNotNull(completion, "completion");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.clearUserCache(userId, completion);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void closeApplet(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
        if (finAppProcessA != null) {
            FinAppAIDLRouter.h.a(finAppProcessA);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void closeApplets() {
        Iterator<T> it = FinAppProcessPool.d.b().iterator();
        while (it.hasNext()) {
            FinAppAIDLRouter.h.a((FinAppProcess) it.next());
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void downloadApplets(Context context, String apiServer, List<String> appIds, FinSimpleCallback<List<AppletDownLoadInfo>> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appIds, "appIds");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.downloadApplets(context, apiServer, appIds, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void finishAllRunningApplets() {
        FinAppAIDLRouter.h.a();
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void finishRunningApplet(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppAIDLRouter.h.b(appId);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String generateFinFilePath(String filePath, FinFilePathType pathType) {
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        Intrinsics.checkParameterIsNotNull(pathType, "pathType");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.generateFinFilePath(filePath, pathType);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String generateTokenWithOriginText(String originText) {
        Intrinsics.checkParameterIsNotNull(originText, "originText");
        String strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM("1&" + originText + Typography.amp + System.currentTimeMillis());
        Intrinsics.checkExpressionValueIsNotNull(strEncodeContentBySM, "FinClipSDKCoreUtil.getFi…).encodeContentBySM(text)");
        return strEncodeContentBySM;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String getAppletActivityName(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
        if (finAppProcessA != null) {
            return finAppProcessA.getD();
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public FinAppInfo getAppletInfo(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.getAppInfo(appId, FinAppletType.RELEASE, true);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public FinAppInfo getAppletInfoFromRunning(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        try {
            return (FinAppInfo) CommonKt.getGSon().fromJson(FinAppAIDLRouter.h.a(appId), FinAppInfo.class);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String getAppletSourcePath(Context context, String appId) {
        FinAppManager finAppManager$finapplet_release;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        if (StringsKt.isBlank(appId) || (finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release()) == null) {
            return null;
        }
        return finAppManager$finapplet_release.getAppletSourcePath(context, appId);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String getAppletTempPath(Context context, String appId) {
        FinAppManager finAppManager$finapplet_release;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        if (StringsKt.isBlank(appId) || (finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release()) == null) {
            return null;
        }
        return finAppManager$finapplet_release.getAppletTempPath(context, appId);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String getAppletUserDataPath(Context context, String appId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.getAppletUserDataPath(context, appId);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void getBindApplets(FetchBindAppletRequest fetchBindAppletRequest, FinCallback<FetchBindAppletResponse> callback) {
        Intrinsics.checkParameterIsNotNull(fetchBindAppletRequest, "fetchBindAppletRequest");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.getBindApplets(fetchBindAppletRequest, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String getCurrentAppletId() {
        return FinAppProcessPool.d.a();
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void getCurrentPagePath(FinSimpleCallback<String> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String currentAppletId = getCurrentAppletId();
        if (currentAppletId != null) {
            FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, currentAppletId, false, 2, null);
            if (finAppProcessA != null) {
                FinAppAIDLRouter.h.b(finAppProcessA, "getCurrentPagePath", null, new l(callback));
                return;
            }
            callback.onError(Error.ErrorCodeNoAppletProcess, "no applet process found for appId: " + currentAppletId);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void getCurrentWebViewURL(FinCallback<String> callback) {
        String string;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        m mVar = new m(callback);
        String currentAppletId = getCurrentAppletId();
        if (currentAppletId != null) {
            FinAppAIDLRouter.h.a(currentAppletId, new n(mVar), new o(currentAppletId, callback));
            return;
        }
        Context contextC = com.finogeeks.lib.applet.utils.f.c();
        if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
            string = "no applet process";
        }
        callback.onError(Error.ErrorCodeNoAppletProcess, com.finogeeks.lib.applet.modules.ext.u.a(string, null, 1, null));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void getCurrentWebViewUserAgent(FinCallback<String> callback) {
        String string;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        p pVar = new p(callback);
        String currentAppletId = getCurrentAppletId();
        if (currentAppletId != null) {
            FinAppAIDLRouter.h.a(currentAppletId, new q(pVar), new r(currentAppletId, callback));
            return;
        }
        Context contextC = com.finogeeks.lib.applet.utils.f.c();
        if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
            string = "no applet process";
        }
        callback.onError(Error.ErrorCodeNoAppletProcess, com.finogeeks.lib.applet.modules.ext.u.a(string, null, 1, null));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void getFavoriteApplets(FavoriteAppletListRequest favoriteAppletListRequest, FinCallback<FavoriteAppletListResp> callback) {
        Intrinsics.checkParameterIsNotNull(favoriteAppletListRequest, "favoriteAppletListRequest");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.getFavoriteApplets(favoriteAppletListRequest, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public Integer getFinAppProcessId(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
        if (finAppProcessA != null) {
            return Integer.valueOf(finAppProcessA.getB());
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String getFinFileAbsolutePath(Context context, String appId, String filePath) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.getFinFileAbsolutePath(context, appId, filePath);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String getFinFileAbsolutePathCanNoExist(Context context, String appId, String filePath) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.getFinFileAbsolutePathCanNoExist(context, appId, filePath);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void getPrivacyInfo(Context context, String apiServer, String appId, FinSimpleCallback<PrivacyInfo> callback) {
        List<FinStoreConfig> finStoreConfigs;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        Object obj = null;
        if (finAppConfig != null && (finStoreConfigs = finAppConfig.getFinStoreConfigs()) != null) {
            for (Object obj2 : finStoreConfigs) {
                if (Intrinsics.areEqual(((FinStoreConfig) obj2).getApiServer(), apiServer)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (FinStoreConfig) obj;
        }
        if (obj == null) {
            callback.onError(Error.ErrorCodeAppApiServerMismatched, ContextKt.getLocalResString(context, R.string.fin_applet_applet_api_server_mismatched_message, new Object[0]));
            return;
        }
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(obj);
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
        AppletApi.a.c(appletApiA, json, appId, 0L, null, null, 28, null).a(new s(context, callback, callback, context));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public FinApplet getUsedApplet(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.getUsedApplet(appId);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public List<FinApplet> getUsedApplets() {
        List<FinApplet> usedApplets;
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        return (finAppManager$finapplet_release == null || (usedApplets = finAppManager$finapplet_release.getUsedApplets()) == null) ? CollectionsKt.emptyList() : usedApplets;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void initEmbeddedPlugin(Context context, IEmbeddedPluginInitCallback callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        if (finAppConfig != null) {
            new TbsInitializer(context).a(finAppConfig, new t(callback));
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public boolean isUsedApplet(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.isUsedApplet(appId);
        }
        return false;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void moveTaskToFront(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        try {
            FinAppAIDLRouter.h.c(appId);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void openPrivacyManage(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        IntentsKt.a(context, (AppletScopeManagerConfig) null, 1, (Object) null);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String originTextWithToken(String token) {
        Intrinsics.checkParameterIsNotNull(token, "token");
        if (!StringsKt.startsWith$default(token, "__&SM&__", false, 2, (Object) null)) {
            token = "__&SM&__" + token;
        }
        String text = FinClipSDKCoreUtil.b.a().decodeContentBySM(token);
        Intrinsics.checkExpressionValueIsNotNull(text, "text");
        return StringsKt.substringBeforeLast$default(StringsKt.substringAfter$default(text, "1&", (String) null, 2, (Object) null), ContainerUtils.FIELD_DELIMITER, (String) null, 2, (Object) null);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void parseAppletInfoFromWXQrCode(String qrCode, String apiServer, FinSimpleCallback<ParsedAppletInfo> callback) {
        Intrinsics.checkParameterIsNotNull(qrCode, "qrCode");
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.parseAppletInfoFromWXQrCode(qrCode, apiServer, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void reloadCurrentWebView(FinCallback<Object> callback) {
        String string;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String currentAppletId = getCurrentAppletId();
        if (currentAppletId != null) {
            FinAppAIDLRouter.h.a(currentAppletId, new v(new u(callback)), new w(currentAppletId, callback));
            return;
        }
        Context contextC = com.finogeeks.lib.applet.utils.f.c();
        if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_no_applet_process)) == null) {
            string = "no applet process";
        }
        callback.onError(Error.ErrorCodeNoAppletProcess, com.finogeeks.lib.applet.modules.ext.u.a(string, null, 1, null));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void removeAllCookies(Context context, String appId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
        a().a(x.a);
        if (finAppProcessA != null && FinAppAIDLRouter.h.d(finAppProcessA)) {
            finishRunningApplet(appId);
            return;
        }
        finishRunningApplet(appId);
        FinAppInfo appletInfo = FinAppClient.INSTANCE.getAppletApiManager().getAppletInfo(appId);
        if (appletInfo != null) {
            com.finogeeks.lib.applet.main.g.a(context, b0.a(appletInfo.getFinStoreConfig().getApiServer()) + appId);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void removeAllUsedApplets() {
        clearApplets();
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void removeCookie(Context context, String appId, String url) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(url, "url");
        if (getFinAppProcessId(appId) == null) {
            a().a(url);
            return;
        }
        Intent intent = new Intent("ACTION_WEB_VIEW_REMOVE_COOKIE." + appId);
        intent.putExtra("appId", appId);
        intent.putExtra(ImagesContract.URL, url);
        context.sendBroadcast(intent, CommonKt.broadcastPermission(context));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void removeUsedApplet(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        finishRunningApplet(appId);
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.removeUsedApplet(appId);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void searchApplet(SearchAppletRequest searchAppletRequest, FinCallback<SearchAppletResponse> callback) {
        Intrinsics.checkParameterIsNotNull(searchAppletRequest, "searchAppletRequest");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.searchApplets(searchAppletRequest, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void sendCustomEvent(String appId, String params) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(params, "params");
        ComponentHost componentHostB = ComponentHostManager.d.b(appId);
        if (componentHostB != null) {
            if (com.finogeeks.lib.applet.modules.ext.a.d(componentHostB.getL())) {
                FLog.w$default("AppletApiManagerImpl", "sendCustomEvent: component already destroyed, skip : " + appId, null, 4, null);
                return;
            } else {
                FLog.d$default("AppletApiManagerImpl", "sendCustomEvent: component matched by appRunId : " + appId, null, 4, null);
                componentHostB.getL().runOnUiThread(new y(componentHostB, params, appId));
                return;
            }
        }
        if (ComponentHostManager.d.c(appId)) {
            FLog.w$default("AppletApiManagerImpl", "sendCustomEvent: multi-instance component exists, use appRunId for precise routing : " + appId, null, 4, null);
            return;
        }
        z zVar = new z(params);
        FinAppProcess finAppProcessA = FinAppProcessPool.d.a(appId, false);
        if (finAppProcessA != null) {
            zVar.a(finAppProcessA);
            return;
        }
        FLog.d$default("AppletApiManagerImpl", "sendCustomEvent, no applet process matched! " + appId, null, 4, null);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setActivityTransitionAnim(Anim anim) {
        Intrinsics.checkParameterIsNotNull(anim, "anim");
        AnimKt.setActivityTransitionAnim(anim);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setAppletHandler(IAppletHandler appletHandler) {
        Intrinsics.checkParameterIsNotNull(appletHandler, "appletHandler");
        FinAppClient.INSTANCE.setAppletHandler(appletHandler);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setAppletLifecycleCallback(IAppletLifecycleCallback appletLifecycleCallback) {
        Intrinsics.checkParameterIsNotNull(appletLifecycleCallback, "appletLifecycleCallback");
        FinAppClient.INSTANCE.setAppletLifecycleCallback$finapplet_release(appletLifecycleCallback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setAppletLifecycleObserver(IAppletLifecycleObserver appletLifecycleObserver) {
        Intrinsics.checkParameterIsNotNull(appletLifecycleObserver, "appletLifecycleObserver");
        FinAppClient.INSTANCE.setAppletLifecycleObserver$finapplet_release(appletLifecycleObserver);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setAppletOpenTypeHandler(IAppletOpenTypeHandler appletOpenTypeHandler) {
        Intrinsics.checkParameterIsNotNull(appletOpenTypeHandler, "appletOpenTypeHandler");
        FinAppClient.INSTANCE.setAppletOpenTypeHandler(appletOpenTypeHandler);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setAppletProcessCallHandler(IAppletApiManager.AppletProcessCallHandler appletProcessCallHandler) {
        Intrinsics.checkParameterIsNotNull(appletProcessCallHandler, "appletProcessCallHandler");
        FinAppClient.INSTANCE.setAppletProcessCallHandler$finapplet_release(appletProcessCallHandler);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setAppletSessionCallback(IAppletApiManager.AppletSessionCallback appletSessionCallback) {
        Intrinsics.checkParameterIsNotNull(appletSessionCallback, "appletSessionCallback");
        FinAppClient.INSTANCE.setAppletSessionCallback$finapplet_release(appletSessionCallback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setCookie(Context context, String appId, String url, String cookie) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(cookie, "cookie");
        if (getFinAppProcessId(appId) == null) {
            a().a(url, cookie);
            return;
        }
        Intent intent = new Intent("ACTION_WEB_VIEW_SET_COOKIE." + appId);
        intent.putExtra("appId", appId);
        intent.putExtra(ImagesContract.URL, url);
        intent.putExtra("cookie", cookie);
        context.sendBroadcast(intent, CommonKt.broadcastPermission(context));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setCurrentPageCapsuleCloseBtnHidden(boolean hidden) throws JSONException {
        a("closeBtnHidden", hidden);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setCurrentPageCapsuleMoreMenuBtnHidden(boolean hidden) throws JSONException {
        a("moreMenuHidden", hidden);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void setUserInfoHandler(IUserInfoHandler userInfoHandler) {
        Intrinsics.checkParameterIsNotNull(userInfoHandler, "userInfoHandler");
        FinAppClient.INSTANCE.setUserInfoHandler(userInfoHandler);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startApplet(Context context, String appId, FinCallback<?> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        startApplet(context, (IFinAppletRequest) IFinAppletRequest.INSTANCE.fromAppId(appId), (FinCallback<String>) callback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startAppletByQrcode(Context context, String qrCode, FinCallback<String> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(qrCode, "qrCode");
        startApplet(context, IFinAppletRequest.INSTANCE.fromQrCode(qrCode), callback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startAppletInAssets(Context context, FinAppInfo appInfo, boolean isSingleTask, boolean isSingleProcess, FinCallback<?> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
        if (!Intrinsics.areEqual(context.getPackageName(), "com.finogeeks.finosprite")) {
            throw new UnsupportedOperationException("The current application is not allowed to call startAppletInAssets");
        }
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.startAppletInAssets(context, appInfo, isSingleTask, isSingleProcess, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startComponent(FragmentActivity activity, IFinAppletRequest request, ComponentCallback callback) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.startApplet(activity, request, new a0(callback), callback);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startLocalApplet(Context context, String appId, String appVersion, String appTitle, String appAvatar, AppRuntimeDomain appRuntimeDomain, List<Package> packages, FinAppInfo.StartParams startParams, String frameworkPath, boolean frameworkUseCache, Bitmap avatarBitmap, List<String> appApiWhiteList, FinCallback<?> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(frameworkPath, "frameworkPath");
        LocalFinAppletRequest localFinAppletRequestFrameworkUseCache = IFinAppletRequest.INSTANCE.fromLocal(null, appId, appVersion, appTitle, appAvatar, startParams, frameworkPath).appRuntimeDomain(appRuntimeDomain).packages(packages).frameworkUseCache(frameworkUseCache);
        if (avatarBitmap != null) {
            localFinAppletRequestFrameworkUseCache.avatarBitmap(avatarBitmap);
        }
        startApplet(context, (IFinAppletRequest) localFinAppletRequestFrameworkUseCache.extApiWhiteList(appApiWhiteList), (FinCallback<String>) callback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void captureAppletPicture(String appId, boolean snapShotWholePage, FinCallback<Bitmap> callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppAIDLRouter.h.a(appId, new i(new h(snapShotWholePage, callback)), new j(appId, callback));
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void downloadApplets(Context context, String apiServer, List<String> appIds, boolean isBatchDownloadApplets, FinSimpleCallback<List<AppletDownLoadInfo>> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appIds, "appIds");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.downloadApplets(context, apiServer, appIds, isBatchDownloadApplets, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public FinAppInfo getAppletInfo(String appId, FinAppletType appType) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.getAppInfo(appId, appType, true);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String getAppletUserDataPath(Context context, String appId, FinAppletType appletType) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(appletType, "appletType");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.getAppletUserDataPath(context, appId, appletType);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String getFinFileAbsolutePath(Context context, String appId, String filePath, FinAppletType finAppletType) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        Intrinsics.checkParameterIsNotNull(finAppletType, "finAppletType");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.getFinFileAbsolutePath(context, appId, filePath, finAppletType);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void openPrivacyManage(Context context, AppletScopeManagerConfig config) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(config, "config");
        IntentsKt.a(context, config);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startApplet(Context context, String appId, Map<String, String> startParams, FinCallback<?> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(startParams, "startParams");
        startApplet(context, (IFinAppletRequest) IFinAppletRequest.INSTANCE.fromAppId(appId).setStartParams(startParams), (FinCallback<String>) callback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public String getAppletTempPath(Context context, String appId, FinAppletType appletType) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(appletType, "appletType");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            return finAppManager$finapplet_release.getAppletTempPath(context, appId, appletType);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startApplet(Context context, String appId, Integer sequence, FinAppInfo.StartParams startParams, FinCallback<?> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        startApplet(context, (IFinAppletRequest) IFinAppletRequest.INSTANCE.fromAppId(appId).setSequence(sequence).setStartParams(startParams), (FinCallback<String>) callback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startApplet(Context context, String apiServer, String appId, Integer sequence, FinAppInfo.StartParams startParams, FinCallback<?> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        startApplet(context, (IFinAppletRequest) IFinAppletRequest.INSTANCE.fromAppId(apiServer, appId).setSequence(sequence).setStartParams(startParams), (FinCallback<String>) callback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startLocalApplet(Context context, String appId, String appVersion, String appTitle, String appAvatar, AppRuntimeDomain appRuntimeDomain, List<Package> packages, FinAppInfo.StartParams startParams, String frameworkPath, boolean frameworkUseCache, String appletPath, String appletPassword, boolean appletUseCache, Bitmap avatarBitmap, List<String> appApiWhiteList, FinCallback<?> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(frameworkPath, "frameworkPath");
        Intrinsics.checkParameterIsNotNull(appletPath, "appletPath");
        Intrinsics.checkParameterIsNotNull(appletPassword, "appletPassword");
        LocalFinAppletRequest localFinAppletRequestApplet = IFinAppletRequest.INSTANCE.fromLocal(null, appId, appVersion, appTitle, appAvatar, startParams, frameworkPath).appRuntimeDomain(appRuntimeDomain).packages(packages).frameworkUseCache(frameworkUseCache).applet(appletPath, appletPassword, appletUseCache);
        if (avatarBitmap != null) {
            localFinAppletRequestApplet.avatarBitmap(avatarBitmap);
        }
        startApplet(context, (IFinAppletRequest) localFinAppletRequestApplet.extApiWhiteList(appApiWhiteList), (FinCallback<String>) callback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startApplet(Context context, String apiServer, String appId, FinAppInfo.StartParams startParams, String offlineLibraryPath, String offlineAppletPath, FinCallback<?> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(offlineLibraryPath, "offlineLibraryPath");
        Intrinsics.checkParameterIsNotNull(offlineAppletPath, "offlineAppletPath");
        startApplet(context, (IFinAppletRequest) IFinAppletRequest.INSTANCE.fromAppId(apiServer, appId).setStartParams(startParams).setOfflineParams(offlineLibraryPath, offlineAppletPath), (FinCallback<String>) callback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startApplet(Context context, StartAppletDecryptRequest startAppletDecryptRequest, FinCallback<?> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(startAppletDecryptRequest, "startAppletDecryptRequest");
        startApplet(context, (IFinAppletRequest) IFinAppletRequest.INSTANCE.fromDecrypt(startAppletDecryptRequest.getInfo()), (FinCallback<String>) callback);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void startApplet(Context context, IFinAppletRequest request, FinCallback<String> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(request, "request");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            FinAppManager.startApplet$default(finAppManager$finapplet_release, context, request, callback, null, 8, null);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletApiManager
    public void sendCustomEvent(Context context, String params) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intent intent = new Intent("ACTION_SEND_TO_SERVICE_JS_BRIDGE");
        intent.putExtra("event", "onCustomEvent");
        intent.putExtra("params", params);
        context.sendBroadcast(intent, CommonKt.broadcastPermission(context));
    }
}
