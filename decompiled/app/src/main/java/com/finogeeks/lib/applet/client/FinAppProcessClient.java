package com.finogeeks.lib.applet.client;

import android.app.Activity;
import android.content.Context;
import com.finogeeks.lib.applet.interfaces.IApi;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.sdk.api.AppletBackPressedHandler;
import com.finogeeks.lib.applet.sdk.api.AppletConfigHandler;
import com.finogeeks.lib.applet.sdk.api.AppletCustomJSInjectionHandler;
import com.finogeeks.lib.applet.sdk.api.AppletHTMLWebViewHandler;
import com.finogeeks.lib.applet.sdk.api.AppletHomeBackPressedHandler;
import com.finogeeks.lib.applet.sdk.api.AppletInteractionHandler;
import com.finogeeks.lib.applet.sdk.api.AppletTraceHandler;
import com.finogeeks.lib.applet.sdk.api.CapsuleHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager;
import com.finogeeks.lib.applet.sdk.api.IAppletProcessApiManager;
import com.finogeeks.lib.applet.sdk.api.IAppletProcessHandler;
import com.finogeeks.lib.applet.sdk.impl.AppletProcessApiManagerImpl;
import com.finogeeks.xlog.XLogLevel;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppProcessClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004{|}~B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u00106\u001a\u0004\u0018\u0001052\u0006\u0010a\u001a\u00020bJ\u000e\u0010:\u001a\u0002092\u0006\u0010a\u001a\u00020bJ\u0016\u0010c\u001a\u0004\u0018\u00010d2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010bH\u0007J\u0010\u0010_\u001a\u0004\u0018\u00010^2\u0006\u0010a\u001a\u00020bJ\u001e\u0010e\u001a\b\u0012\u0004\u0012\u00020g0f2\u0006\u0010h\u001a\u00020i2\u0006\u0010a\u001a\u00020bH\u0007J\u001e\u0010j\u001a\u00020k2\u0006\u0010a\u001a\u00020b2\u0006\u0010l\u001a\u00020U2\u0006\u0010m\u001a\u000205J6\u0010n\u001a\u00020k2\u0006\u0010h\u001a\u00020i2\u0006\u0010o\u001a\u00020U2\u0006\u0010p\u001a\u00020U2\u0006\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020vJ(\u0010w\u001a\u00020U2\u0006\u0010h\u001a\u00020i2\u0006\u0010a\u001a\u00020b2\u0006\u0010x\u001a\u00020b2\u0006\u0010y\u001a\u00020zH\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R&\u0010-\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b/\u0010\u0002\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0013\u00104\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u00108\u001a\u0002098F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u001c\u0010<\u001a\u0004\u0018\u00010=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010B\u001a\u0004\u0018\u00010CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001c\u0010H\u001a\u0004\u0018\u00010IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010N\u001a\u0004\u0018\u00010OX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0011\u0010T\u001a\u00020U8F¢\u0006\u0006\u001a\u0004\bT\u0010VR\u001c\u0010W\u001a\u0004\u0018\u00010XX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0013\u0010]\u001a\u0004\u0018\u00010^8F¢\u0006\u0006\u001a\u0004\b_\u0010`¨\u0006\u007f"}, d2 = {"Lcom/finogeeks/lib/applet/client/FinAppProcessClient;", "", "()V", "appletBackPressedHandler", "Lcom/finogeeks/lib/applet/sdk/api/AppletBackPressedHandler;", "getAppletBackPressedHandler", "()Lcom/finogeeks/lib/applet/sdk/api/AppletBackPressedHandler;", "setAppletBackPressedHandler", "(Lcom/finogeeks/lib/applet/sdk/api/AppletBackPressedHandler;)V", "appletConfigHandler", "Lcom/finogeeks/lib/applet/sdk/api/AppletConfigHandler;", "getAppletConfigHandler", "()Lcom/finogeeks/lib/applet/sdk/api/AppletConfigHandler;", "setAppletConfigHandler", "(Lcom/finogeeks/lib/applet/sdk/api/AppletConfigHandler;)V", "appletCustomJSInjectionHandler", "Lcom/finogeeks/lib/applet/sdk/api/AppletCustomJSInjectionHandler;", "getAppletCustomJSInjectionHandler", "()Lcom/finogeeks/lib/applet/sdk/api/AppletCustomJSInjectionHandler;", "setAppletCustomJSInjectionHandler", "(Lcom/finogeeks/lib/applet/sdk/api/AppletCustomJSInjectionHandler;)V", "appletHTMLWebViewHandler", "Lcom/finogeeks/lib/applet/sdk/api/AppletHTMLWebViewHandler;", "getAppletHTMLWebViewHandler", "()Lcom/finogeeks/lib/applet/sdk/api/AppletHTMLWebViewHandler;", "setAppletHTMLWebViewHandler", "(Lcom/finogeeks/lib/applet/sdk/api/AppletHTMLWebViewHandler;)V", "appletHomeBackPressedHandler", "Lcom/finogeeks/lib/applet/sdk/api/AppletHomeBackPressedHandler;", "getAppletHomeBackPressedHandler", "()Lcom/finogeeks/lib/applet/sdk/api/AppletHomeBackPressedHandler;", "setAppletHomeBackPressedHandler", "(Lcom/finogeeks/lib/applet/sdk/api/AppletHomeBackPressedHandler;)V", "appletInteractionHandler", "Lcom/finogeeks/lib/applet/sdk/api/AppletInteractionHandler;", "getAppletInteractionHandler", "()Lcom/finogeeks/lib/applet/sdk/api/AppletInteractionHandler;", "setAppletInteractionHandler", "(Lcom/finogeeks/lib/applet/sdk/api/AppletInteractionHandler;)V", "appletLoadingCallback", "Lcom/finogeeks/lib/applet/client/FinAppProcessClient$AppletLoadingCallback;", "getAppletLoadingCallback", "()Lcom/finogeeks/lib/applet/client/FinAppProcessClient$AppletLoadingCallback;", "setAppletLoadingCallback", "(Lcom/finogeeks/lib/applet/client/FinAppProcessClient$AppletLoadingCallback;)V", "appletOpenCallback", "Lcom/finogeeks/lib/applet/client/FinAppProcessClient$AppletOpenCallback;", "appletOpenCallback$annotations", "getAppletOpenCallback", "()Lcom/finogeeks/lib/applet/client/FinAppProcessClient$AppletOpenCallback;", "setAppletOpenCallback", "(Lcom/finogeeks/lib/applet/client/FinAppProcessClient$AppletOpenCallback;)V", "appletProcessActivity", "Landroid/app/Activity;", "getAppletProcessActivity", "()Landroid/app/Activity;", "appletProcessApiManager", "Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager;", "getAppletProcessApiManager", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager;", "appletProcessHandler", "Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessHandler;", "getAppletProcessHandler", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessHandler;", "setAppletProcessHandler", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessHandler;)V", "appletTraceHandler", "Lcom/finogeeks/lib/applet/sdk/api/AppletTraceHandler;", "getAppletTraceHandler", "()Lcom/finogeeks/lib/applet/sdk/api/AppletTraceHandler;", "setAppletTraceHandler", "(Lcom/finogeeks/lib/applet/sdk/api/AppletTraceHandler;)V", "callback", "Lcom/finogeeks/lib/applet/client/FinAppProcessClient$Callback;", "getCallback", "()Lcom/finogeeks/lib/applet/client/FinAppProcessClient$Callback;", "setCallback", "(Lcom/finogeeks/lib/applet/client/FinAppProcessClient$Callback;)V", "capsuleHandler", "Lcom/finogeeks/lib/applet/sdk/api/CapsuleHandler;", "getCapsuleHandler", "()Lcom/finogeeks/lib/applet/sdk/api/CapsuleHandler;", "setCapsuleHandler", "(Lcom/finogeeks/lib/applet/sdk/api/CapsuleHandler;)V", "isFinAppProcess", "", "()Z", "mainProcessCallHandler", "Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager$MainProcessCallHandler;", "getMainProcessCallHandler$finapplet_release", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager$MainProcessCallHandler;", "setMainProcessCallHandler$finapplet_release", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletProcessApiManager$MainProcessCallHandler;)V", "performanceManager", "Lcom/finogeeks/lib/applet/sdk/api/IAppletPerformanceManager;", "getPerformanceManager", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletPerformanceManager;", "appId", "", "getLoadingPage", "Lcom/finogeeks/lib/applet/modules/appletloadinglayout/IFinAppletLoadingPage;", "getScopeList", "", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", f.X, "Landroid/content/Context;", "resumeLaunch", "", "resume", q2.b, "updateLogConfig", "enableLog", "enableXLogConsole", "logLevel", "Lcom/finogeeks/xlog/XLogLevel;", "logDir", "Ljava/io/File;", "logMaxAliveSec", "", "updateScopeStatus", "scope", "status", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;", "AppletCustomContentHandler", "AppletLoadingCallback", "AppletOpenCallback", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppProcessClient {
    public static final FinAppProcessClient INSTANCE = new FinAppProcessClient();
    private static AppletBackPressedHandler appletBackPressedHandler;
    private static AppletConfigHandler appletConfigHandler;
    private static AppletCustomJSInjectionHandler appletCustomJSInjectionHandler;
    private static AppletHTMLWebViewHandler appletHTMLWebViewHandler;
    private static AppletHomeBackPressedHandler appletHomeBackPressedHandler;
    private static AppletInteractionHandler appletInteractionHandler;
    private static AppletLoadingCallback appletLoadingCallback;
    private static AppletOpenCallback appletOpenCallback;
    private static IAppletProcessHandler appletProcessHandler;
    private static AppletTraceHandler appletTraceHandler;
    private static Callback callback;
    private static CapsuleHandler capsuleHandler;
    private static IAppletProcessApiManager.MainProcessCallHandler mainProcessCallHandler;

    /* JADX INFO: compiled from: FinAppProcessClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/client/FinAppProcessClient$AppletCustomContentHandler;", "", "()V", "onComplete", "", "appId", "", "resume", "", q2.b, "Landroid/app/Activity;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static class AppletCustomContentHandler {
        public final void onComplete(String appId, boolean resume, Activity activity) {
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            FinAppProcessClient.INSTANCE.resumeLaunch(appId, resume, activity);
        }
    }

    /* JADX INFO: compiled from: FinAppProcessClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/client/FinAppProcessClient$AppletLoadingCallback;", "", "shouldShowCustomContent", "", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "showCustomContent", "", q2.b, "Landroid/app/Activity;", "callback", "Lcom/finogeeks/lib/applet/client/FinAppProcessClient$AppletCustomContentHandler;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface AppletLoadingCallback {

        /* JADX INFO: compiled from: FinAppProcessClient.kt */
        @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
        public static final class DefaultImpls {
            public static void showCustomContent(AppletLoadingCallback appletLoadingCallback, FinAppInfo finAppInfo, Activity activity, AppletCustomContentHandler callback) {
                Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
                Intrinsics.checkParameterIsNotNull(activity, "activity");
                Intrinsics.checkParameterIsNotNull(callback, "callback");
            }
        }

        boolean shouldShowCustomContent(FinAppInfo finAppInfo);

        void showCustomContent(FinAppInfo finAppInfo, Activity activity, AppletCustomContentHandler callback);
    }

    /* JADX INFO: compiled from: FinAppProcessClient.kt */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Please use IAppletLifecycleObserver")
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/client/FinAppProcessClient$AppletOpenCallback;", "", "onAppletOpen", "", q2.b, "Landroid/app/Activity;", "appId", "", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface AppletOpenCallback {
        void onAppletOpen(Activity activity, String appId, FinAppInfo finAppInfo);
    }

    /* JADX INFO: compiled from: FinAppProcessClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/client/FinAppProcessClient$Callback;", "", "getRegisterExtensionApis", "", "Lcom/finogeeks/lib/applet/interfaces/IApi;", q2.b, "Landroid/app/Activity;", "getRegisterExtensionWebApis", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface Callback {
        List<IApi> getRegisterExtensionApis(Activity activity);

        List<IApi> getRegisterExtensionWebApis(Activity activity);
    }

    private FinAppProcessClient() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Please use IAppletLifecycleObserver")
    public static /* synthetic */ void appletOpenCallback$annotations() {
    }

    public static /* synthetic */ IFinAppletLoadingPage getLoadingPage$default(FinAppProcessClient finAppProcessClient, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return finAppProcessClient.getLoadingPage(str);
    }

    public final AppletBackPressedHandler getAppletBackPressedHandler() {
        return appletBackPressedHandler;
    }

    public final AppletConfigHandler getAppletConfigHandler() {
        return appletConfigHandler;
    }

    public final AppletCustomJSInjectionHandler getAppletCustomJSInjectionHandler() {
        return appletCustomJSInjectionHandler;
    }

    public final AppletHTMLWebViewHandler getAppletHTMLWebViewHandler() {
        return appletHTMLWebViewHandler;
    }

    public final AppletHomeBackPressedHandler getAppletHomeBackPressedHandler() {
        return appletHomeBackPressedHandler;
    }

    public final AppletInteractionHandler getAppletInteractionHandler() {
        return appletInteractionHandler;
    }

    public final AppletLoadingCallback getAppletLoadingCallback() {
        return appletLoadingCallback;
    }

    public final AppletOpenCallback getAppletOpenCallback() {
        return appletOpenCallback;
    }

    public final Activity getAppletProcessActivity() {
        return FinAppEnv.INSTANCE.getAppletActivity();
    }

    public final IAppletProcessApiManager getAppletProcessApiManager() {
        FinAppInfo finAppInfo;
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
        String appId = (finContext == null || (finAppInfo = finContext.getFinAppInfo()) == null) ? null : finAppInfo.getAppId();
        if (appId == null) {
            appId = "";
        }
        return new AppletProcessApiManagerImpl(appId);
    }

    public final IAppletProcessHandler getAppletProcessHandler() {
        return appletProcessHandler;
    }

    public final AppletTraceHandler getAppletTraceHandler() {
        return appletTraceHandler;
    }

    public final Callback getCallback() {
        return callback;
    }

    public final CapsuleHandler getCapsuleHandler() {
        return capsuleHandler;
    }

    public final IFinAppletLoadingPage getLoadingPage() {
        return getLoadingPage$default(this, null, 1, null);
    }

    public final IFinAppletLoadingPage getLoadingPage(String appId) {
        Activity appletActivity;
        AppHost appHostA;
        if (appId == null || (appletActivity = FinAppEnv.INSTANCE.getAppletActivity(appId)) == null) {
            appletActivity = FinAppEnv.INSTANCE.getAppletActivity();
        }
        if (!(appletActivity instanceof FinAppHomeActivity)) {
            appletActivity = null;
        }
        FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) appletActivity;
        if (finAppHomeActivity == null || (appHostA = finAppHomeActivity.a()) == null) {
            return null;
        }
        return appHostA.getL();
    }

    public final IAppletProcessApiManager.MainProcessCallHandler getMainProcessCallHandler$finapplet_release() {
        return mainProcessCallHandler;
    }

    public final IAppletPerformanceManager getPerformanceManager() {
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
        if (finContext != null) {
            return finContext.getPerformanceManager();
        }
        return null;
    }

    @Deprecated(message = "逻辑重复，建议使用FinAppClient.getScopeList", replaceWith = @ReplaceWith(expression = "FinAppClient.getScopeList(context, appId)", imports = {}))
    public final List<AppletScopeBean> getScopeList(Context context, String appId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return FinAppClient.INSTANCE.getScopeList(context, appId);
    }

    public final boolean isFinAppProcess() {
        return FinAppEnv.INSTANCE.isAppletProcess();
    }

    public final void resumeLaunch(String appId, boolean resume, Activity activity) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        if (activity instanceof FinAppHomeActivity) {
            ((FinAppHomeActivity) activity).a().a(appId, resume);
        }
    }

    public final void setAppletBackPressedHandler(AppletBackPressedHandler appletBackPressedHandler2) {
        appletBackPressedHandler = appletBackPressedHandler2;
    }

    public final void setAppletConfigHandler(AppletConfigHandler appletConfigHandler2) {
        appletConfigHandler = appletConfigHandler2;
    }

    public final void setAppletCustomJSInjectionHandler(AppletCustomJSInjectionHandler appletCustomJSInjectionHandler2) {
        appletCustomJSInjectionHandler = appletCustomJSInjectionHandler2;
    }

    public final void setAppletHTMLWebViewHandler(AppletHTMLWebViewHandler appletHTMLWebViewHandler2) {
        appletHTMLWebViewHandler = appletHTMLWebViewHandler2;
    }

    public final void setAppletHomeBackPressedHandler(AppletHomeBackPressedHandler appletHomeBackPressedHandler2) {
        appletHomeBackPressedHandler = appletHomeBackPressedHandler2;
    }

    public final void setAppletInteractionHandler(AppletInteractionHandler appletInteractionHandler2) {
        appletInteractionHandler = appletInteractionHandler2;
    }

    public final void setAppletLoadingCallback(AppletLoadingCallback appletLoadingCallback2) {
        appletLoadingCallback = appletLoadingCallback2;
    }

    public final void setAppletOpenCallback(AppletOpenCallback appletOpenCallback2) {
        appletOpenCallback = appletOpenCallback2;
    }

    public final void setAppletProcessHandler(IAppletProcessHandler iAppletProcessHandler) {
        appletProcessHandler = iAppletProcessHandler;
    }

    public final void setAppletTraceHandler(AppletTraceHandler appletTraceHandler2) {
        appletTraceHandler = appletTraceHandler2;
    }

    public final void setCallback(Callback callback2) {
        callback = callback2;
    }

    public final void setCapsuleHandler(CapsuleHandler capsuleHandler2) {
        capsuleHandler = capsuleHandler2;
    }

    public final void setMainProcessCallHandler$finapplet_release(IAppletProcessApiManager.MainProcessCallHandler mainProcessCallHandler2) {
        mainProcessCallHandler = mainProcessCallHandler2;
    }

    public final void updateLogConfig(Context context, boolean enableLog, boolean enableXLogConsole, XLogLevel logLevel, File logDir, long logMaxAliveSec) {
        FinAppConfig finAppConfig;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(logLevel, "logLevel");
        Intrinsics.checkParameterIsNotNull(logDir, "logDir");
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
        if (finContext != null && (finAppConfig = finContext.getFinAppConfig()) != null) {
            finAppConfig.setEnableLog(enableLog);
            finAppConfig.setEnableXLogConsole(enableXLogConsole);
            finAppConfig.setLogLevel(logLevel);
            finAppConfig.setXLogDir(logDir.getAbsolutePath());
            finAppConfig.setLogMaxAliveSec(logMaxAliveSec);
        }
        FLog.INSTANCE.updateLogConfig$finapplet_release(context, enableLog, enableXLogConsole, logLevel, logDir, logMaxAliveSec);
    }

    @Deprecated(message = "逻辑重复，建议使用FinAppClient.updateScopeStatus", replaceWith = @ReplaceWith(expression = "FinAppClient.updateScopeStatus(context, appId, scope, status)", imports = {}))
    public final boolean updateScopeStatus(Context context, String appId, String scope, AppletScopeBean.Status status) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        Intrinsics.checkParameterIsNotNull(status, "status");
        return FinAppClient.INSTANCE.updateScopeStatus(context, appId, scope, status);
    }

    public final Activity getAppletProcessActivity(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return FinAppEnv.INSTANCE.getAppletActivity(appId);
    }

    public final IAppletProcessApiManager getAppletProcessApiManager(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return new AppletProcessApiManagerImpl(appId);
    }

    public final IAppletPerformanceManager getPerformanceManager(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext(appId);
        if (finContext != null) {
            return finContext.getPerformanceManager();
        }
        return null;
    }
}
