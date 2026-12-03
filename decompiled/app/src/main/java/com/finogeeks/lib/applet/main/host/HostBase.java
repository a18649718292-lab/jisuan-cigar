package com.finogeeks.lib.applet.main.host;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.webkit.ValueCallback;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.ipc.FinAppAIDLService;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.lifecycle.LifecycleFragment;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserver;
import com.finogeeks.lib.applet.lifecycle.LifecycleRegistry;
import com.finogeeks.lib.applet.lifecycle.LifecycleRegistryOwner;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.webview.WebViewCookieManager;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.q2;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import org.json.JSONObject;

/* JADX INFO: compiled from: HostBase.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u009d\u0001B]\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J-\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00072\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00130\u0018H'¢\u0006\u0004\b\u001b\u0010\u001cJC\u0010#\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\b\u0002\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010!H'¢\u0006\u0004\b#\u0010$J?\u0010%\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010 \u001a\u00020\u001f2\u0012\b\u0002\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010!H'¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0013H'¢\u0006\u0004\b'\u0010\u0015J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0013H$¢\u0006\u0004\b,\u0010\u0015J\u000f\u0010-\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010\u0015J\u0017\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0007H&¢\u0006\u0004\b/\u00100J%\u00105\u001a\u00020\u00132\u0006\u00102\u001a\u0002012\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001303H$¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u00020\u00132\b\b\u0002\u00107\u001a\u00020\u0007H&¢\u0006\u0004\b8\u00100J\u0019\u0010;\u001a\u00020\u00132\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020\u00132\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010!H&¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u00020\u00132\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010!H&¢\u0006\u0004\b?\u0010>J0\u0010E\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\u000b2\u0019\u0010D\u001a\u0015\u0012\u0004\u0012\u00020A\u0012\u0006\u0012\u0004\u0018\u00010B0\u0018¢\u0006\u0002\bC¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00132\u0006\u00102\u001a\u000201H$¢\u0006\u0004\bG\u0010HJ!\u0010K\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u000b2\b\u0010J\u001a\u0004\u0018\u00010\u000bH$¢\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bM\u0010NJ!\u0010P\u001a\u00020\u00132\u0010\u0010:\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010B\u0018\u00010OH&¢\u0006\u0004\bP\u0010QJ\u001f\u0010T\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\u000bH$¢\u0006\u0004\bT\u0010LJ%\u0010W\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u000b2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000b0VH$¢\u0006\u0004\bW\u0010XJ\u0019\u0010Y\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bY\u0010NJ\u000f\u0010Z\u001a\u00020\u0013H\u0016¢\u0006\u0004\bZ\u0010\u0015J\u000f\u0010[\u001a\u00020\u0013H$¢\u0006\u0004\b[\u0010\u0015R\u001b\u0010`\u001a\u00020)8WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8gX¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR*\u0010\u0006\u001a\u00020\u00052\u0006\u0010e\u001a\u00020\u00058G@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u0014\u0010n\u001a\u00020k8gX¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0016\u0010p\u001a\u0004\u0018\u00010k8gX¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010mR\u0011\u0010I\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\bq\u0010rR\u001b\u0010t\u001a\u00020\u00078GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bs\u0010]\u001a\u0004\bt\u0010uR\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010v\u001a\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010{\u001a\u0004\b|\u0010}R#\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0004X\u0084\u0004¢\u0006\r\n\u0004\b\u000e\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R \u0010\u0085\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010]\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0086\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001a\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R'\u0010\u008d\u0001\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0005\b\u008f\u0001\u0010u\"\u0005\b\u0090\u0001\u00100R\u0019\u0010\u0091\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008e\u0001R\u0018\u0010\t\u001a\u00020\u00078\u0006¢\u0006\r\n\u0005\b\t\u0010\u008e\u0001\u001a\u0004\b\t\u0010uR\u0018\u0010\b\u001a\u00020\u00078\u0006¢\u0006\r\n\u0005\b\b\u0010\u008e\u0001\u001a\u0004\b\b\u0010uR\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\u000e\n\u0004\b\f\u0010~\u001a\u0006\b\u0092\u0001\u0010\u0080\u0001R\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\u000e\n\u0004\b\r\u0010~\u001a\u0006\b\u0093\u0001\u0010\u0080\u0001R \u0010\u0098\u0001\u001a\u00030\u0094\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0095\u0001\u0010]\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R!\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006\u009e\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/main/host/HostBase;", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleRegistryOwner;", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleObserver;", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "", "isSingleTask", "isSingleProcess", "", "", "registeredApiNameList", "registeredWebApiNameList", "extensionApiWhiteList", "Lcom/finogeeks/lib/applet/model/Error;", com.umeng.analytics.pro.f.U, "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/client/FinAppInfo;ZZLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/finogeeks/lib/applet/model/Error;)V", "", "onCreate", "()V", "onDestroy", "snapShotWholePage", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "onGet", "capturePicture", "(ZLkotlin/jvm/functions/Function1;)V", "event", "params", "", "viewId", "Landroid/webkit/ValueCallback;", "valueCallback", "sendToServiceJSBridge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/webkit/ValueCallback;)V", "sendToWebJSBridge", "(Ljava/lang/String;Ljava/lang/String;ILandroid/webkit/ValueCallback;)V", "moveTaskToFront", "observer", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleRegistry;", "addLifecycleObserver", "(Lcom/finogeeks/lib/applet/lifecycle/LifecycleObserver;)Lcom/finogeeks/lib/applet/lifecycle/LifecycleRegistry;", "aidlServerBinderDied", "bindService", "visible", "changMoreMenuRedDotVisibility", "(Z)V", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "finAppProcess", "Lkotlin/Function0;", com.umeng.ccg.a.z, "checkFinAppProcess", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;Lkotlin/jvm/functions/Function0;)V", "swipeBack", "closeApplet", "Lcom/finogeeks/lib/applet/ipc/IApiCallback;", "callback", "getCurrentPagePath", "(Lcom/finogeeks/lib/applet/ipc/IApiCallback;)V", "getCurrentWebViewURL", "(Landroid/webkit/ValueCallback;)V", "getCurrentWebViewUserAgent", WiseOpenHianalyticsData.UNION_API_NAME, "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "", "Lkotlin/ExtensionFunctionType;", "api", "invokeAidlServerApi", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "killDuplicateApplet", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;)V", "appId", WiseOpenHianalyticsData.UNION_RESULT, "onNavigateBackApp", "(Ljava/lang/String;Ljava/lang/String;)V", "redDotVisibility", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "reloadCurrentWebView", "(Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "eventId", "data", "reportEvent", "script", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "serviceExecuteJavaScript", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "setCurrentPageCapsuleBtnHidden", "start", "syncApp", "lifecycleRegistry$delegate", "Lkotlin/Lazy;", "getLifecycleRegistry", "()Lcom/finogeeks/lib/applet/lifecycle/LifecycleRegistry;", "lifecycleRegistry", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "getFinAppConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "<set-?>", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getFinAppInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "setFinAppInfo", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "Lcom/finogeeks/lib/applet/config/AppConfig;", "getAppConfig", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "getAppConfigOrNull", "appConfigOrNull", "getAppId", "()Ljava/lang/String;", "isComponent$delegate", "isComponent", "()Z", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "appAidlServer", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "Lcom/finogeeks/lib/applet/model/Error;", "getError", "()Lcom/finogeeks/lib/applet/model/Error;", "Ljava/util/List;", "getExtensionApiWhiteList", "()Ljava/util/List;", "Lcom/finogeeks/lib/applet/ipc/IFinAppCallback;", "finAppCallback$delegate", "getFinAppCallback", "()Lcom/finogeeks/lib/applet/ipc/IFinAppCallback;", "finAppCallback", "Lcom/finogeeks/lib/applet/main/FinContext;", "getFinContext", "()Lcom/finogeeks/lib/applet/main/FinContext;", "finContext", "", "initialBindServiceTime", "J", "isDestroyed", "Z", "isDestroyed$finapplet_release", "setDestroyed$finapplet_release", "isServiceConnected", "getRegisteredApiNameList", "getRegisteredWebApiNameList", "Landroid/content/ServiceConnection;", "serviceConnection$delegate", "getServiceConnection", "()Landroid/content/ServiceConnection;", "serviceConnection", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/finogeeks/lib/applet/ipc/AidlServerApi;", "toBeInvokedAidlServerApis", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class HostBase implements LifecycleRegistryOwner, LifecycleObserver {
    static final /* synthetic */ KProperty[] r = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(HostBase.class), "lifecycleRegistry", "getLifecycleRegistry()Lcom/finogeeks/lib/applet/lifecycle/LifecycleRegistry;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(HostBase.class), "isComponent", "isComponent()Z")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(HostBase.class), "serviceConnection", "getServiceConnection()Landroid/content/ServiceConnection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(HostBase.class), "finAppCallback", "getFinAppCallback()Lcom/finogeeks/lib/applet/ipc/IFinAppCallback;"))};
    private final Lazy b;
    private volatile FinAppInfo c;
    private final Lazy d;
    private boolean e;
    private com.finogeeks.lib.applet.ipc.h f;
    private volatile boolean g;
    private CopyOnWriteArrayList<com.finogeeks.lib.applet.ipc.a> h;
    private long i;
    private final Lazy j;
    private final Lazy k;
    private final FragmentActivity l;
    private final boolean m;
    private final boolean n;
    private final List<String> o;
    private final List<String> p;
    private final Error q;

    /* JADX INFO: compiled from: HostBase.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: HostBase.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/main/host/HostBase$finAppCallback$2$1", "invoke", "()Lcom/finogeeks/lib/applet/main/host/HostBase$finAppCallback$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ FinAppInfo c;

        /* JADX INFO: compiled from: HostBase.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000C\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0018*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J,\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J \u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0016J\u0018\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010!\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0016J \u0010\"\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007H\u0016J4\u0010%\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\nH\u0016J4\u0010(\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010*\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010,\u001a\u00020\u0003H\u0016J0\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u00072\b\u0010/\u001a\u0004\u0018\u00010\u00072\b\u00100\u001a\u0004\u0018\u00010\u00072\b\u00101\u001a\u0004\u0018\u00010\u0007H\u0016¨\u00062"}, d2 = {"com/finogeeks/lib/applet/main/host/HostBase$finAppCallback$2$1", "Lcom/finogeeks/lib/applet/ipc/IFinAppCallback$Stub;", "callInAppletProcess", "", "finAppProcess", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "name", "", "params", "callback", "Lcom/finogeeks/lib/applet/ipc/IApiCallback;", "capturePicture", "snapShotWholePage", "", "Lcom/finogeeks/lib/applet/ipc/IBitmapCallback;", "checkFinAppProcess", com.umeng.ccg.a.z, "Lkotlin/Function0;", "close", "dispatchToAppletProcess", "funcName", "getAppId", "getAppletInfoFromRunning", "getCurrentWebViewURL", "getCurrentWebViewUserAgent", "getProcessId", "", "killDuplicateApplet", "moveTaskToFront", "onNavigateBackApp", "appId", WiseOpenHianalyticsData.UNION_RESULT, "reloadCurrentWebView", "removeAllCookies", "reportEvent", "eventId", "data", "sendToServiceJSBridge", "event", "webViewId", "sendToWebJSBridge", "viewId", "serviceExecuteJavaScript", "script", "syncApps", "updateAppConfig", "userId", "channel", "phone", "memberUserId", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends com.finogeeks.lib.applet.ipc.i.a {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class C0114a extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;
                final /* synthetic */ String d;
                final /* synthetic */ com.finogeeks.lib.applet.ipc.f e;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0115a implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HostBase.kt */
                    public static final class C0116a extends FinSimpleCallback<String> {
                        C0116a() {
                        }

                        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void onSuccess(String result) {
                            Intrinsics.checkParameterIsNotNull(result, "result");
                            try {
                                com.finogeeks.lib.applet.ipc.f fVar = C0114a.this.e;
                                if (fVar != null) {
                                    fVar.onSuccess(result);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                        public void onError(int i, String str) {
                            try {
                                com.finogeeks.lib.applet.ipc.f fVar = C0114a.this.e;
                                if (fVar != null) {
                                    fVar.a(i, str);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }

                    RunnableC0115a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        IAppletProcessApiManager.MainProcessCallHandler mainProcessCallHandler$finapplet_release = FinAppProcessClient.INSTANCE.getMainProcessCallHandler$finapplet_release();
                        if (mainProcessCallHandler$finapplet_release != null) {
                            C0114a c0114a = C0114a.this;
                            mainProcessCallHandler$finapplet_release.onMainProcessCall(c0114a.c, c0114a.d, new C0116a());
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0114a(String str, String str2, com.finogeeks.lib.applet.ipc.f fVar) {
                    super(0);
                    this.c = str;
                    this.d = str2;
                    this.e = fVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    HostBase.this.getF0().runOnUiThread(new RunnableC0115a());
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class C0117b extends Lambda implements Function0<Unit> {
                final /* synthetic */ boolean c;
                final /* synthetic */ com.finogeeks.lib.applet.ipc.g d;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0118a implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HostBase.kt */
                    static final class C0119a extends Lambda implements Function1<Bitmap, Unit> {
                        C0119a() {
                            super(1);
                        }

                        public final void a(Bitmap bitmap) {
                            C0117b.this.d.a(bitmap);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                            a(bitmap);
                            return Unit.INSTANCE;
                        }
                    }

                    RunnableC0118a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0117b c0117b = C0117b.this;
                        HostBase.this.capturePicture(c0117b.c, new C0119a());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0117b(boolean z, com.finogeeks.lib.applet.ipc.g gVar) {
                    super(0);
                    this.c = z;
                    this.d = gVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    HostBase.this.getF0().runOnUiThread(new RunnableC0118a());
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class c extends Lambda implements Function0<Unit> {

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                static final class C0120a extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<a>, Unit> {
                    C0120a() {
                        super(1);
                    }

                    public final void a(com.finogeeks.lib.applet.modules.ext.b<a> receiver) {
                        Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                        HostBase.a(HostBase.this, false, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<a> bVar) {
                        a(bVar);
                        return Unit.INSTANCE;
                    }
                }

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
                    com.finogeeks.lib.applet.modules.ext.d.a(a.this, null, new C0120a(), 1, null);
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            static final class d extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;
                final /* synthetic */ String d;
                final /* synthetic */ com.finogeeks.lib.applet.ipc.f e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(String str, String str2, com.finogeeks.lib.applet.ipc.f fVar) {
                    super(0);
                    this.c = str;
                    this.d = str2;
                    this.e = fVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    String str = this.c;
                    int iHashCode = str.hashCode();
                    if (iHashCode == -1645492809) {
                        if (str.equals("getCurrentPagePath")) {
                            HostBase.this.a(this.e);
                        }
                    } else if (iHashCode == -234658433) {
                        if (str.equals("setCurrentPageCapsuleBtnHidden")) {
                            HostBase.this.b(this.d);
                        }
                    } else if (iHashCode == 2136597267 && str.equals("changMoreMenuRedDotVisibility")) {
                        HostBase.this.a(this.d);
                    }
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class e extends Lambda implements Function0<Unit> {
                final /* synthetic */ com.finogeeks.lib.applet.ipc.f c;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$e$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0121a implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$e$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HostBase.kt */
                    static final class C0122a<T> implements ValueCallback<String> {
                        C0122a() {
                        }

                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final void onReceiveValue(String str) {
                            try {
                                e.this.c.onSuccess(str);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }

                    RunnableC0121a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        HostBase.this.a(new C0122a());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                e(com.finogeeks.lib.applet.ipc.f fVar) {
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
                    HostBase.this.getF0().runOnUiThread(new RunnableC0121a());
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class f extends Lambda implements Function0<Unit> {
                final /* synthetic */ com.finogeeks.lib.applet.ipc.f c;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$f$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0123a implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$f$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HostBase.kt */
                    static final class C0124a<T> implements ValueCallback<String> {
                        C0124a() {
                        }

                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final void onReceiveValue(String str) {
                            try {
                                f.this.c.onSuccess(str);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }

                    RunnableC0123a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        HostBase.this.b(new C0124a());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                f(com.finogeeks.lib.applet.ipc.f fVar) {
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
                    HostBase.this.getF0().runOnUiThread(new RunnableC0123a());
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            static final class g extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<a>, Unit> {
                final /* synthetic */ FinAppProcess c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                g(FinAppProcess finAppProcess) {
                    super(1);
                    this.c = finAppProcess;
                }

                public final void a(com.finogeeks.lib.applet.modules.ext.b<a> receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    HostBase.this.a(this.c);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<a> bVar) {
                    a(bVar);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            static final class h extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;
                final /* synthetic */ String d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                h(String str, String str2) {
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
                    HostBase.this.a(this.c, this.d);
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class i extends Lambda implements Function0<Unit> {
                final /* synthetic */ com.finogeeks.lib.applet.ipc.f c;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$i$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0125a implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$i$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HostBase.kt */
                    public static final class C0126a extends FinSimpleCallback<Object> {
                        C0126a() {
                        }

                        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                        public void onError(int i, String str) {
                            try {
                                i.this.c.a(i, str);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                        public void onSuccess(Object obj) {
                            try {
                                i.this.c.onSuccess(null);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }

                    RunnableC0125a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        HostBase.this.a(new C0126a());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                i(com.finogeeks.lib.applet.ipc.f fVar) {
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
                    HostBase.this.getF0().runOnUiThread(new RunnableC0125a());
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            static final class j implements Runnable {
                final /* synthetic */ Boolean[] b;
                final /* synthetic */ CountDownLatch c;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$j$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                static final class C0127a<T> implements ValueCallback<Boolean> {
                    C0127a() {
                    }

                    @Override // android.webkit.ValueCallback
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final void onReceiveValue(Boolean bool) {
                        j.this.b[0] = Boolean.valueOf(Intrinsics.areEqual((Object) bool, (Object) true));
                        j.this.c.countDown();
                    }
                }

                j(Boolean[] boolArr, CountDownLatch countDownLatch) {
                    this.b = boolArr;
                    this.c = countDownLatch;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    new WebViewCookieManager().a(new C0127a());
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class k extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;
                final /* synthetic */ String d;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$k$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                static final class RunnableC0128a implements Runnable {
                    RunnableC0128a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        k kVar = k.this;
                        HostBase.this.b(kVar.c, kVar.d);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                k(String str, String str2) {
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
                    HostBase.this.getF0().runOnUiThread(new RunnableC0128a());
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class l extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;
                final /* synthetic */ String d;
                final /* synthetic */ int e;
                final /* synthetic */ com.finogeeks.lib.applet.ipc.f f;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$l$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                static final class RunnableC0129a implements Runnable {
                    RunnableC0129a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        l lVar = l.this;
                        HostBase.sendToServiceJSBridge$default(HostBase.this, lVar.c, lVar.d, Integer.valueOf(lVar.e), null, 8, null);
                        try {
                            l.this.f.onSuccess("");
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                l(String str, String str2, int i, com.finogeeks.lib.applet.ipc.f fVar) {
                    super(0);
                    this.c = str;
                    this.d = str2;
                    this.e = i;
                    this.f = fVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    HostBase.this.getF0().runOnUiThread(new RunnableC0129a());
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class m extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;
                final /* synthetic */ String d;
                final /* synthetic */ int e;
                final /* synthetic */ com.finogeeks.lib.applet.ipc.f f;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$m$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0130a implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$m$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HostBase.kt */
                    static final class C0131a<T> implements ValueCallback<String> {
                        C0131a() {
                        }

                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final void onReceiveValue(String str) {
                            try {
                                m.this.f.onSuccess(str);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }

                    RunnableC0130a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        m mVar = m.this;
                        HostBase.this.sendToWebJSBridge(mVar.c, mVar.d, mVar.e, new C0131a());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                m(String str, String str2, int i, com.finogeeks.lib.applet.ipc.f fVar) {
                    super(0);
                    this.c = str;
                    this.d = str2;
                    this.e = i;
                    this.f = fVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    HostBase.this.getF0().runOnUiThread(new RunnableC0130a());
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class n extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;
                final /* synthetic */ com.finogeeks.lib.applet.ipc.f d;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$n$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HostBase.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0132a implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$b$a$n$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HostBase.kt */
                    public static final class C0133a extends FinSimpleCallback<String> {
                        C0133a() {
                        }

                        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void onSuccess(String result) {
                            Intrinsics.checkParameterIsNotNull(result, "result");
                            try {
                                n.this.d.onSuccess(result);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                        public void onError(int i, String str) {
                            try {
                                com.finogeeks.lib.applet.ipc.f fVar = n.this.d;
                                if (str == null) {
                                    str = "";
                                }
                                fVar.a(i, str);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }

                    RunnableC0132a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        n nVar = n.this;
                        HostBase.this.a(nVar.c, new C0133a());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                n(String str, com.finogeeks.lib.applet.ipc.f fVar) {
                    super(0);
                    this.c = str;
                    this.d = fVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    HostBase.this.getF0().runOnUiThread(new RunnableC0132a());
                }
            }

            /* JADX INFO: compiled from: HostBase.kt */
            static final class o extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<a>, Unit> {
                o() {
                    super(1);
                }

                public final void a(com.finogeeks.lib.applet.modules.ext.b<a> receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    HostBase.this.h();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<a> bVar) {
                    a(bVar);
                    return Unit.INSTANCE;
                }
            }

            a() {
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, boolean z, com.finogeeks.lib.applet.ipc.g callback) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(callback, "callback");
                a(finAppProcess, new C0117b(z, callback));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void b(FinAppProcess finAppProcess, String str, String str2, int i2, com.finogeeks.lib.applet.ipc.f callback) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(callback, "callback");
                a(finAppProcess, new l(str, str2, i2, callback));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void c(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f callback) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(callback, "callback");
                a(finAppProcess, new i(callback));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void e(FinAppProcess finAppProcess) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                com.finogeeks.lib.applet.modules.ext.d.a(this, null, new g(finAppProcess), 1, null);
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void f() {
                com.finogeeks.lib.applet.modules.ext.d.a(this, null, new o(), 1, null);
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public String h() {
                String appId = b.this.c.getAppId();
                Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
                return appId;
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public int i() {
                return Process.myPid();
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, String script, com.finogeeks.lib.applet.ipc.f callback) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(script, "script");
                Intrinsics.checkParameterIsNotNull(callback, "callback");
                a(finAppProcess, new n(script, callback));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void b(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f callback) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(callback, "callback");
                a(finAppProcess, new f(callback));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public String c() {
                return new Gson().toJson(b.this.c);
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public boolean i(String str) {
                Boolean[] boolArr = {false};
                CountDownLatch countDownLatch = new CountDownLatch(1);
                new Handler(Looper.getMainLooper()).post(new j(boolArr, countDownLatch));
                try {
                    countDownLatch.await(5L, TimeUnit.SECONDS);
                    return boolArr[0].booleanValue();
                } catch (Throwable th) {
                    FLog.e("HostBase", "removeAllCookies", th);
                    return true;
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, String str, String str2, int i2, com.finogeeks.lib.applet.ipc.f callback) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(callback, "callback");
                a(finAppProcess, new m(str, str2, i2, callback));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void b(FinAppProcess finAppProcess, String name, String str, com.finogeeks.lib.applet.ipc.f fVar) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(name, "name");
                a(finAppProcess, new C0114a(name, str, fVar));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f callback) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(callback, "callback");
                a(finAppProcess, new e(callback));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void b(FinAppProcess finAppProcess, String appId, String result) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(appId, "appId");
                Intrinsics.checkParameterIsNotNull(result, "result");
                a(finAppProcess, new h(appId, result));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, String funcName, String str, com.finogeeks.lib.applet.ipc.f fVar) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(funcName, "funcName");
                FLog.d$default("HostBase", "dispatchToAppletProcess, funcName: " + funcName + ", params: " + str + ", callback: " + fVar, null, 4, null);
                a(finAppProcess, new d(funcName, str, fVar));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void b() {
                HostBase.this.moveTaskToFront();
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                a(finAppProcess, new c());
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(String str, String str2, String str3, String str4) {
                HostBase.this.getFinAppConfig().setUserId(str);
                HostBase.this.getFinAppConfig().setChannel(str2);
                HostBase.this.getFinAppConfig().setPhone(str2);
                HostBase.this.getFinAppConfig().setMemberUserId(str4);
                HostBase.this.getF0().getIntent().putExtra("finAppConfig", CommonKt.getGSon().toJson(HostBase.this.getFinAppConfig()));
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, String eventId, String data) {
                Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
                Intrinsics.checkParameterIsNotNull(eventId, "eventId");
                Intrinsics.checkParameterIsNotNull(data, "data");
                a(finAppProcess, new k(eventId, data));
            }

            private final void a(FinAppProcess finAppProcess, Function0<Unit> function0) {
                HostBase.this.a(finAppProcess, function0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(FinAppInfo finAppInfo) {
            super(0);
            this.c = finAppInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: HostBase.kt */
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ Function1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Function1 function1) {
            super(0);
            this.c = str;
            this.d = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HostBase.this.h.add(new com.finogeeks.lib.applet.ipc.a(this.c, this.d));
            if (System.currentTimeMillis() - HostBase.this.i > 1000) {
                HostBase.this.i();
            }
        }
    }

    /* JADX INFO: compiled from: HostBase.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ Function1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Function1 function1) {
            super(0);
            this.c = str;
            this.d = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FLog.d$default("HostBase", "invokeAidlServerApi " + this.c + " invoked", null, 4, null);
            try {
                IBinder iBinderAsBinder = HostBase.b(HostBase.this).asBinder();
                Intrinsics.checkExpressionValueIsNotNull(iBinderAsBinder, "appAidlServer.asBinder()");
                if (iBinderAsBinder.isBinderAlive()) {
                    this.d.invoke(HostBase.b(HostBase.this));
                } else {
                    FLog.w$default("HostBase", "invokeAidlServerApi:" + this.c + ", Binder is dead", null, 4, null);
                }
            } catch (Exception e) {
                FLog.e("HostBase", "invokeAidlServerApi:" + this.c, e);
            }
        }
    }

    /* JADX INFO: compiled from: HostBase.kt */
    static final class e extends Lambda implements Function0<Boolean> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return HostBase.this instanceof ComponentHost;
        }
    }

    /* JADX INFO: compiled from: HostBase.kt */
    static final class f extends Lambda implements Function0<LifecycleRegistry> {
        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LifecycleRegistry invoke() {
            HostBase hostBase = HostBase.this;
            return hostBase.a((LifecycleObserver) hostBase);
        }
    }

    /* JADX INFO: compiled from: HostBase.kt */
    static final class g implements Runnable {
        final /* synthetic */ String c;

        g(String str) {
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSONObject jSONObjectB = q.b(this.c);
            HostBase.this.a(jSONObjectB != null ? jSONObjectB.optBoolean("visible") : false);
        }
    }

    /* JADX INFO: compiled from: HostBase.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/main/host/HostBase$serviceConnection$2$1", "invoke", "()Lcom/finogeeks/lib/applet/main/host/HostBase$serviceConnection$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function0<a> {

        /* JADX INFO: compiled from: HostBase.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/finogeeks/lib/applet/main/host/HostBase$serviceConnection$2$1", "Landroid/content/ServiceConnection;", "onServiceConnected", "", "name", "Landroid/content/ComponentName;", "service", "Landroid/os/IBinder;", "onServiceDisconnected", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a implements ServiceConnection {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.host.HostBase$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HostBase.kt */
            public static final class C0134a implements IBinder.DeathRecipient {
                final /* synthetic */ IBinder b;

                C0134a(IBinder iBinder) {
                    this.b = iBinder;
                }

                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    this.b.unlinkToDeath(this, 0);
                    FLog.d$default("HostBase", "binderDied, Binder remote service once again", null, 4, null);
                    HostBase.this.a();
                    HostBase.this.i();
                }
            }

            a() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder service) {
                HostBase hostBase = HostBase.this;
                com.finogeeks.lib.applet.ipc.h hVarA = com.finogeeks.lib.applet.ipc.h.a.a(service);
                Intrinsics.checkExpressionValueIsNotNull(hVarA, "IFinAppAidlServer.Stub.asInterface(service)");
                hostBase.f = hVarA;
                if (service != null) {
                    try {
                        service.linkToDeath(new C0134a(service), 0);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                HostBase.this.g = true;
                HostBase.this.h();
                try {
                    HostBase.b(HostBase.this).b(HostBase.this.j());
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
                FLog.d$default("HostBase", "onServiceConnected toBeInvokedAidlServerApi : " + HostBase.this.h, null, 4, null);
                List<com.finogeeks.lib.applet.ipc.a> list = CollectionsKt.toList(HostBase.this.h);
                HostBase.this.h.clear();
                for (com.finogeeks.lib.applet.ipc.a aVar : list) {
                    String strB = aVar.b();
                    int iHashCode = strB.hashCode();
                    if (iHashCode != -1037975280) {
                        if (iHashCode != 1115161719 || !strB.equals("registerListener")) {
                            HostBase.this.a(aVar.b(), aVar.a());
                        }
                    } else if (!strB.equals("unregisterListener")) {
                        HostBase.this.a(aVar.b(), aVar.a());
                    }
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                HostBase.this.g = false;
                FLog.d$default("HostBase", "onServiceDisconnected", null, 4, null);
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

    /* JADX INFO: compiled from: HostBase.kt */
    static final class i implements Runnable {
        final /* synthetic */ String c;

        i(String str) {
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSONObject jSONObjectB = q.b(this.c);
            if (jSONObjectB != null) {
                HostBase hostBase = HostBase.this;
                if (!(hostBase instanceof AppHost)) {
                    hostBase = null;
                }
                AppHost appHost = (AppHost) hostBase;
                if (appHost != null) {
                    Object objOpt = jSONObjectB.opt("moreMenuHidden");
                    if (!(objOpt instanceof Boolean)) {
                        objOpt = null;
                    }
                    Boolean bool = (Boolean) objOpt;
                    Object objOpt2 = jSONObjectB.opt("closeBtnHidden");
                    if (!(objOpt2 instanceof Boolean)) {
                        objOpt2 = null;
                    }
                    Boolean bool2 = (Boolean) objOpt2;
                    if (bool != null) {
                        appHost.Z().a(Boolean.valueOf(!bool.booleanValue()), (Boolean) null);
                        Page pageR = appHost.r();
                        if (pageR != null) {
                            pageR.setHideMoreMenuBtnTemp(bool);
                        }
                    }
                    if (bool2 != null) {
                        appHost.Z().a((Boolean) null, Boolean.valueOf(!bool2.booleanValue()));
                        Page pageR2 = appHost.r();
                        if (pageR2 != null) {
                            pageR2.setHideCloseBtnTemp(bool2);
                        }
                    }
                }
            }
        }
    }

    static {
        new a(null);
    }

    public HostBase(FragmentActivity activity, FinAppInfo finAppInfo, boolean z, boolean z2, List<String> registeredApiNameList, List<String> registeredWebApiNameList, List<String> list, Error error) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(registeredApiNameList, "registeredApiNameList");
        Intrinsics.checkParameterIsNotNull(registeredWebApiNameList, "registeredWebApiNameList");
        this.l = activity;
        this.m = z;
        this.n = z2;
        this.o = registeredApiNameList;
        this.p = list;
        this.q = error;
        this.b = LazyKt.lazy(new f());
        this.c = finAppInfo;
        this.d = LazyKt.lazy(new e());
        this.h = new CopyOnWriteArrayList<>();
        this.j = LazyKt.lazy(new h());
        this.k = LazyKt.lazy(new b(finAppInfo));
    }

    public static final /* synthetic */ com.finogeeks.lib.applet.ipc.h b(HostBase hostBase) {
        com.finogeeks.lib.applet.ipc.h hVar = hostBase.f;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appAidlServer");
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        FLog.d$default("HostBase", "bindService", null, 4, null);
        String packageName = getF0().getPackageName();
        Intent action = new Intent(getF0(), (Class<?>) FinAppAIDLService.class).setPackage(packageName).setAction(packageName + ".action.APP_AIDL_SERVER");
        Intrinsics.checkExpressionValueIsNotNull(action, "Intent(activity, FinAppA….action.APP_AIDL_SERVER\")");
        getF0().bindService(action, k(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.finogeeks.lib.applet.ipc.i j() {
        Lazy lazy = this.k;
        KProperty kProperty = r[3];
        return (com.finogeeks.lib.applet.ipc.i) lazy.getValue();
    }

    private final ServiceConnection k() {
        Lazy lazy = this.j;
        KProperty kProperty = r[2];
        return (ServiceConnection) lazy.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendToServiceJSBridge$default(HostBase hostBase, String str, String str2, Integer num, ValueCallback valueCallback, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendToServiceJSBridge");
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            valueCallback = null;
        }
        hostBase.sendToServiceJSBridge(str, str2, num, valueCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendToWebJSBridge$default(HostBase hostBase, String str, String str2, int i2, ValueCallback valueCallback, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendToWebJSBridge");
        }
        if ((i3 & 8) != 0) {
            valueCallback = null;
        }
        hostBase.sendToWebJSBridge(str, str2, i2, valueCallback);
    }

    protected abstract void a();

    public abstract void a(ValueCallback<String> valueCallback);

    public abstract void a(FinCallback<Object> finCallback);

    protected abstract void a(FinAppProcess finAppProcess);

    protected abstract void a(FinAppProcess finAppProcess, Function0<Unit> function0);

    protected abstract void a(String str, FinSimpleCallback<String> finSimpleCallback);

    protected abstract void a(String str, String str2);

    public abstract void a(boolean z);

    public abstract void b(ValueCallback<String> valueCallback);

    protected abstract void b(String str, String str2);

    public abstract void b(boolean z);

    public abstract void capturePicture(boolean snapShotWholePage, Function1<? super Bitmap, Unit> onGet);

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getM() {
        return this.m;
    }

    public void g() {
        getLifecycleRegistry();
        i();
        this.i = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: getActivity, reason: from getter */
    public FragmentActivity getF0() {
        return this.l;
    }

    public abstract AppConfig getAppConfig();

    /* JADX INFO: renamed from: getAppConfigOrNull */
    public abstract AppConfig getX();

    public final String getAppId() {
        String appId = this.c.getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
        return appId;
    }

    public abstract FinAppConfig getFinAppConfig();

    /* JADX INFO: renamed from: getFinAppInfo, reason: from getter */
    public final FinAppInfo getC() {
        return this.c;
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleRegistryOwner
    public LifecycleRegistry getLifecycleRegistry() {
        Lazy lazy = this.b;
        KProperty kProperty = r[0];
        return (LifecycleRegistry) lazy.getValue();
    }

    protected abstract void h();

    public final boolean isComponent() {
        Lazy lazy = this.d;
        KProperty kProperty = r[1];
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    public abstract void moveTaskToFront();

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public final void onCreate() {
    }

    public void onDestroy() {
        com.finogeeks.lib.applet.ipc.h hVar = this.f;
        if (hVar != null) {
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appAidlServer");
            }
            IBinder iBinderAsBinder = hVar.asBinder();
            Intrinsics.checkExpressionValueIsNotNull(iBinderAsBinder, "appAidlServer.asBinder()");
            if (iBinderAsBinder.isBinderAlive()) {
                try {
                    com.finogeeks.lib.applet.ipc.h hVar2 = this.f;
                    if (hVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appAidlServer");
                    }
                    hVar2.a(j());
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        }
        if (this.g) {
            getF0().unbindService(k());
        }
    }

    public abstract void sendToServiceJSBridge(String event, String params, Integer viewId, ValueCallback<String> valueCallback);

    public abstract void sendToWebJSBridge(String event, String params, int viewId, ValueCallback<String> valueCallback);

    protected final List<String> c() {
        return this.p;
    }

    public final List<String> d() {
        return this.o;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getN() {
        return this.n;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    protected final Error getQ() {
        return this.q;
    }

    public final void c(boolean z) {
        this.e = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        getF0().runOnUiThread(new i(str));
    }

    protected final void a(FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "<set-?>");
        this.c = finAppInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LifecycleRegistry a(LifecycleObserver lifecycleObserver) {
        FragmentManager supportFragmentManager = getF0().getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("lifecycle_host_fragment_tag");
        if (!(fragmentFindFragmentByTag instanceof LifecycleFragment)) {
            fragmentFindFragmentByTag = null;
        }
        LifecycleFragment lifecycleFragment = (LifecycleFragment) fragmentFindFragmentByTag;
        if (lifecycleFragment == null) {
            LifecycleFragment lifecycleFragment2 = new LifecycleFragment();
            lifecycleFragment2.getLifecycleRegistry().addObserver(lifecycleObserver);
            supportFragmentManager.beginTransaction().add(lifecycleFragment2, "lifecycle_host_fragment_tag").commitNowAllowingStateLoss();
            return lifecycleFragment2.getLifecycleRegistry();
        }
        LifecycleRegistry lifecycleRegistry = lifecycleFragment.getLifecycleRegistry();
        lifecycleRegistry.addObserver(lifecycleObserver);
        return lifecycleRegistry;
    }

    public final void a(String apiName, Function1<? super com.finogeeks.lib.applet.ipc.h, ? extends Object> api) {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        Intrinsics.checkParameterIsNotNull(api, "api");
        if (this.e) {
            return;
        }
        if (!this.g) {
            FLog.d$default("HostBase", "invokeAidlServerApi " + apiName + " isServiceConnected:false", null, 4, null);
        }
        c cVar = new c(apiName, api);
        d dVar = new d(apiName, api);
        if (this.g) {
            dVar.invoke2();
        } else {
            cVar.invoke2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        getF0().runOnUiThread(new g(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.finogeeks.lib.applet.ipc.f fVar) {
        Page pageR;
        try {
            String str = null;
            AppHost appHost = (AppHost) (!(this instanceof AppHost) ? null : this);
            if (appHost != null && (pageR = appHost.r()) != null) {
                str = pageR.K;
            }
            String strH = u.h(str);
            if (fVar != null) {
                fVar.onSuccess(strH);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static /* synthetic */ void a(HostBase hostBase, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                z = false;
            }
            hostBase.b(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeApplet");
    }
}
