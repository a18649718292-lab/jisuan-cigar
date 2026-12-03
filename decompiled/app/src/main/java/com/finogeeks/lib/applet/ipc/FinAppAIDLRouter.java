package com.finogeeks.lib.applet.ipc;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Base64;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.anim.AnimKt;
import com.finogeeks.lib.applet.anim.SystemDefaultAnim;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.host.ComponentHost;
import com.finogeeks.lib.applet.main.host.ComponentHostManager;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.AbsEventRecorder;
import com.finogeeks.lib.applet.modules.report.EventRecorder;
import com.finogeeks.lib.applet.modules.report.model.AppletLaunchEvent;
import com.finogeeks.lib.applet.modules.report.model.EventPayload;
import com.finogeeks.lib.applet.sdk.api.IAppletApiManager;
import com.finogeeks.lib.applet.sdk.component.ComponentCallback;
import com.finogeeks.lib.applet.sdk.component.ComponentHolder;
import com.finogeeks.lib.applet.utils.ExecutorUtils;
import com.finogeeks.lib.applet.utils.f1;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.ai.a0;
import com.huawei.hms.network.embedded.q2;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppAIDLRouter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000»\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000b*\u0001(\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,H\u0002J*\u0010-\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u000100J\u001e\u00101\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u000204J\u0010\u00105\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0019H\u0002J3\u00106\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\u00042!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001d0\u0018H\u0003J?\u00106\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\u00042!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001d0\u00182\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001d0#J3\u0010:\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\u00042!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001d0\u0018H\u0002J\b\u0010;\u001a\u00020\u001dH\u0002J\u000e\u0010<\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0019J*\u0010=\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u000100J\u0016\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0019J\b\u0010C\u001a\u00020\u0004H\u0002J\u0010\u0010D\u001a\u0004\u0018\u00010\u00042\u0006\u00107\u001a\u00020\u0004J\u0016\u0010E\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010/\u001a\u000200J\u0016\u0010F\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010/\u001a\u000200J\u000e\u0010G\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,J\u001e\u0010H\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u00042\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001d0#H\u0002J\u0006\u0010K\u001a\u00020\u001dJ\u000e\u0010L\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0019J\u000e\u0010M\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\u0004Jp\u0010N\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020A2\u0006\u0010O\u001a\u00020P2\u0010\b\u0002\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010R2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020\u00142\u0006\u0010V\u001a\u00020\u00142\u0006\u0010W\u001a\u00020\u00142\f\u0010X\u001a\b\u0012\u0002\b\u0003\u0018\u00010Y2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010[2\b\b\u0002\u0010\\\u001a\u00020\u0014J\u0082\u0001\u0010]\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020A2\b\u0010^\u001a\u0004\u0018\u00010\u00042\u0006\u0010_\u001a\u00020\u00042\u0006\u0010O\u001a\u00020P2\u0010\b\u0002\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010R2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00040a2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00040a2\u0006\u0010c\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020\u00142\u0006\u0010V\u001a\u00020\u00142\u0006\u0010W\u001a\u00020\u0014H\u0002Jd\u0010d\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020f2\u0006\u0010_\u001a\u00020\u00042\u0006\u0010g\u001a\u00020h2\u0006\u0010O\u001a\u00020P2\u0010\b\u0002\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010R2\b\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020\u00142\u0006\u0010V\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u0014H\u0002J\u000e\u0010i\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\u0004J\u000e\u0010j\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0019J\"\u0010k\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u00042\b\u0010l\u001a\u0004\u0018\u00010\u0004H\u0002J\"\u0010k\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\u00042\u0006\u0010m\u001a\u00020\u00042\b\u0010l\u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u0010n\u001a\u00020\u001d2\u0006\u0010O\u001a\u00020P2\u0006\u0010c\u001a\u00020\u0014H\u0002J\u0016\u0010o\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010/\u001a\u000200J\u000e\u0010p\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0019J\u001e\u0010q\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010r\u001a\u00020\u00042\u0006\u0010s\u001a\u00020\u0004J9\u0010t\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010u\u001a\u0004\u0018\u00010\u00042\b\u0010.\u001a\u0004\u0018\u00010\u00042\b\u0010v\u001a\u0004\u0018\u00010w2\u0006\u0010/\u001a\u000200¢\u0006\u0002\u0010xJ2\u0010y\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010u\u001a\u0004\u0018\u00010\u00042\b\u0010.\u001a\u0004\u0018\u00010\u00042\u0006\u0010v\u001a\u00020w2\u0006\u0010/\u001a\u000200J\u001e\u0010z\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010{\u001a\u00020\u00042\u0006\u0010X\u001a\u000200J\u0010\u0010|\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,H\u0002J0\u0010}\u001a\u00020\u001d2\b\u0010~\u001a\u0004\u0018\u00010\u00042\b\u0010\u007f\u001a\u0004\u0018\u00010\u00042\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000RH\u0010\u0015\u001a/\u0012\u0004\u0012\u00020\u0004\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001d0\u00180\u00170\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0012\u001a\u0004\b\u001e\u0010\u001fR'\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0#0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0012\u001a\u0004\b$\u0010%R\u0010\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)¨\u0006\u0082\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/ipc/FinAppAIDLRouter;", "", "()V", "CLOSE_BTN_HIDDEN_PARAMS_KEY", "", "GET_CURRENT_PAGE_PATH_FUNC_NAME", "MORE_MENU_HIDDEN_PARAMS_KEY", "RED_DOT_VISIBLE_FUNC_NAME", "RED_DOT_VISIBLE_PARAMS_KEY", "SET_CURRENT_PAGE_CAPSULE_BTN_HIDDEN_FUNC_NAME", "TAG", "finAppAIDLService", "Lcom/finogeeks/lib/applet/ipc/FinAppAIDLService;", "gSon", "Lcom/google/gson/Gson;", "getGSon", "()Lcom/google/gson/Gson;", "gSon$delegate", "Lkotlin/Lazy;", "isServiceConnected", "", "pendingFinAppActions", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "Lkotlin/ParameterName;", "name", "finAppProcess", "", "getPendingFinAppActions", "()Ljava/util/concurrent/ConcurrentHashMap;", "pendingFinAppActions$delegate", "pendingFinAppAidlServiceMethods", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function0;", "getPendingFinAppAidlServiceMethods", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "pendingFinAppAidlServiceMethods$delegate", "serviceConnection", "com/finogeeks/lib/applet/ipc/FinAppAIDLRouter$serviceConnection$1", "Lcom/finogeeks/lib/applet/ipc/FinAppAIDLRouter$serviceConnection$1;", "bindService", "application", "Landroid/app/Application;", "callInAppletProcess", "params", "apiCallback", "Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;", "capturePicture", "snapShotWholePage", "bitmapCallback", "Lcom/finogeeks/lib/applet/ipc/IBitmapCallback$Stub;", "checkFinAppPendingActions", "checkFinAppProcessAndRunAction", "appId", com.umeng.ccg.a.z, "noFinAppProcess", "checkFinAppProcessAndRunActionWithCache", "checkPendingFinAppAidlServiceMethods", "closeApplet", "dispatchToAppletProcess", "funcName", "finishApplet", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", UMModuleRegister.PROCESS, "generateRandomBase64String", "getAppletInfoFromRunning", "getCurrentWebViewURL", "getCurrentWebViewUserAgent", "init", "invokeFinAppAidlServiceMethod", "methodName", "method", "killAllFinAppProcesses", "killDuplicateApplet", "killFinAppProcesses", "launch", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "extensionApiWhiteList", "", com.umeng.analytics.pro.f.U, "Lcom/finogeeks/lib/applet/model/Error;", "isSingleTask", "isSingleProcess", "enableMultiSameApplet", "callback", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "componentCallback", "Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;", "enableMultiComponent", "launchApp", "className", "finAppConfigJson", "registeredApiNameSet", "", "registeredWebApiNameSet", "isHotStart", "launchComponent", q2.b, "Landroidx/fragment/app/FragmentActivity;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "moveTaskToFront", "onFinAppProcessAvailable", "onNavigateBackApp", WiseOpenHianalyticsData.UNION_RESULT, "backAppId", "recordAppletLaunchEvent", "reloadCurrentWebView", "removeAllCookies", "reportEvent", "eventId", "data", "sendToServiceJSBridge", "event", "viewId", "", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;)V", "sendToWebJSBridge", "serviceExecuteJavaScript", "script", "syncFinAppProcesses", "updateAppConfig", "userId", "channel", "phone", "memberUserId", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppAIDLRouter {
    private static boolean b;
    private static FinAppAIDLService c;
    static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppAIDLRouter.class), "gSon", "getGSon()Lcom/google/gson/Gson;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppAIDLRouter.class), "pendingFinAppActions", "getPendingFinAppActions()Ljava/util/concurrent/ConcurrentHashMap;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppAIDLRouter.class), "pendingFinAppAidlServiceMethods", "getPendingFinAppAidlServiceMethods()Ljava/util/concurrent/CopyOnWriteArrayList;"))};
    public static final FinAppAIDLRouter h = new FinAppAIDLRouter();
    private static final Lazy d = LazyKt.lazy(g.b);
    private static final v e = new v();
    private static final Lazy f = LazyKt.lazy(p.b);
    private static final Lazy g = LazyKt.lazy(q.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$a */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(FinAppProcess finAppProcess, String str, String str2, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(0);
            this.b = finAppProcess;
            this.c = str;
            this.d = str2;
            this.e = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.a(this.b, this.c, this.d, this.e);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$b */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.g.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(FinAppProcess finAppProcess, boolean z, com.finogeeks.lib.applet.ipc.g.a aVar) {
            super(0);
            this.b = finAppProcess;
            this.c = z;
            this.d = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.a(this.b, this.c, this.d);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$c */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class c extends Lambda implements Function2<Long, ScheduledExecutorService, Unit> {
        final /* synthetic */ Ref.ObjectRef b;
        final /* synthetic */ String c;
        final /* synthetic */ Function1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.ObjectRef objectRef, String str, Function1 function1) {
            super(2);
            this.b = objectRef;
            this.c = str;
            this.d = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v1, types: [T, com.finogeeks.lib.applet.ipc.d] */
        public final void a(long j, ScheduledExecutorService executor) {
            Intrinsics.checkParameterIsNotNull(executor, "executor");
            this.b.element = FinAppProcessPool.a(FinAppProcessPool.d, this.c, false, 2, null);
            FLog.d$default("FinAppAIDLRouter", "checkFinAppProcessAndRunActionForSdkApi the process is " + ((FinAppProcess) this.b.element), null, 4, null);
            if (((FinAppProcess) this.b.element) != null) {
                executor.shutdown();
                Function1 function1 = this.d;
                FinAppProcess finAppProcess = (FinAppProcess) this.b.element;
                if (finAppProcess == null) {
                    Intrinsics.throwNpe();
                }
                function1.invoke(finAppProcess);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Long l, ScheduledExecutorService scheduledExecutorService) {
            a(l.longValue(), scheduledExecutorService);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$d */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.ObjectRef b;
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ref.ObjectRef objectRef, Function0 function0) {
            super(0);
            this.b = objectRef;
            this.c = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (((FinAppProcess) this.b.element) == null) {
                this.c.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$e */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(FinAppProcess finAppProcess) {
            super(0);
            this.b = finAppProcess;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.a(this.b);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$f */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(FinAppProcess finAppProcess, String str, String str2, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(0);
            this.b = finAppProcess;
            this.c = str;
            this.d = str2;
            this.e = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.b(this.b, this.c, this.d, this.e);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$g */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class g extends Lambda implements Function0<Gson> {
        public static final g b = new g();

        g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new Gson();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$h */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(0);
            this.b = finAppProcess;
            this.c = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.a(this.b, this.c);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$i */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(0);
            this.b = finAppProcess;
            this.c = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.b(this.b, this.c);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$j */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(FinAppProcess finAppProcess) {
            super(0);
            this.b = finAppProcess;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.c(this.b);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$k */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"launch", "", "className", "", "isHotStart", "", "invoke", "(Ljava/lang/String;Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    static final class k extends Lambda implements Function2<String, Boolean, Unit> {
        final /* synthetic */ FinAppInfo b;
        final /* synthetic */ ComponentCallback c;
        final /* synthetic */ Context d;
        final /* synthetic */ List e;
        final /* synthetic */ Error f;
        final /* synthetic */ boolean g;
        final /* synthetic */ boolean h;
        final /* synthetic */ boolean i;
        final /* synthetic */ Set j;
        final /* synthetic */ Set k;
        final /* synthetic */ boolean l;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$k$a */
        /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
        static final class a extends Lambda implements Function1<Context, Unit> {
            final /* synthetic */ String c;
            final /* synthetic */ FinAppConfig d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, FinAppConfig finAppConfig) {
                super(1);
                this.c = str;
                this.d = finAppConfig;
            }

            public final void a(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                FinAppAIDLRouter finAppAIDLRouter = FinAppAIDLRouter.h;
                Context context = k.this.d;
                if (context == null) {
                    throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                }
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                String finAppConfigJson = this.c;
                Intrinsics.checkExpressionValueIsNotNull(finAppConfigJson, "finAppConfigJson");
                FinAppConfig finAppConfig = this.d;
                k kVar = k.this;
                finAppAIDLRouter.a(fragmentActivity, finAppConfigJson, finAppConfig, kVar.b, (List<String>) kVar.e, kVar.f, kVar.g, kVar.h, kVar.c, kVar.i);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                a(context);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(FinAppInfo finAppInfo, ComponentCallback componentCallback, Context context, List list, Error error, boolean z, boolean z2, boolean z3, Set set, Set set2, boolean z4) {
            super(2);
            this.b = finAppInfo;
            this.c = componentCallback;
            this.d = context;
            this.e = list;
            this.f = error;
            this.g = z;
            this.h = z2;
            this.i = z3;
            this.j = set;
            this.k = set2;
            this.l = z4;
        }

        public static /* synthetic */ void a(k kVar, String str, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                bool = null;
            }
            kVar.a(str, bool);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool) {
            a(str, bool);
            return Unit.INSTANCE;
        }

        public final void a(String str, Boolean bool) {
            FinAppClient finAppClient = FinAppClient.INSTANCE;
            String appId = this.b.getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
            FinAppConfig mergedFinAppConfig = finAppClient.getMergedFinAppConfig(appId, this.b.getStartParams());
            if (mergedFinAppConfig == null) {
                Intrinsics.throwNpe();
            }
            FinAppConfig.UIConfig uiConfig = mergedFinAppConfig.getUiConfig();
            Intrinsics.checkExpressionValueIsNotNull(uiConfig, "finAppConfig.uiConfig");
            int themeStyle = uiConfig.getThemeStyle();
            boolean z = this.b.getThemeStyle() != null;
            if (z) {
                FinAppConfig.UIConfig uiConfig2 = mergedFinAppConfig.getUiConfig();
                Intrinsics.checkExpressionValueIsNotNull(uiConfig2, "finAppConfig.uiConfig");
                Integer themeStyle2 = this.b.getThemeStyle();
                Intrinsics.checkExpressionValueIsNotNull(themeStyle2, "finAppInfo.themeStyle");
                uiConfig2.setThemeStyle(themeStyle2.intValue());
            }
            String finAppConfigJson = FinAppAIDLRouter.h.d().toJson(mergedFinAppConfig);
            if (z) {
                FinAppConfig.UIConfig uiConfig3 = mergedFinAppConfig.getUiConfig();
                Intrinsics.checkExpressionValueIsNotNull(uiConfig3, "finAppConfig.uiConfig");
                uiConfig3.setThemeStyle(themeStyle);
            }
            if (this.c != null) {
                com.finogeeks.lib.applet.modules.ext.d.a(this.d, new a(finAppConfigJson, mergedFinAppConfig));
                return;
            }
            FinAppAIDLRouter finAppAIDLRouter = FinAppAIDLRouter.h;
            Context context = this.d;
            Intrinsics.checkExpressionValueIsNotNull(finAppConfigJson, "finAppConfigJson");
            FinAppInfo finAppInfo = this.b;
            List list = this.e;
            Set set = this.j;
            Set set2 = this.k;
            if (bool == null) {
                Intrinsics.throwNpe();
            }
            finAppAIDLRouter.a(context, str, finAppConfigJson, finAppInfo, list, set, set2, bool.booleanValue(), this.f, this.g, this.h, this.l);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$l */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class l implements Runnable {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ k c;
        final /* synthetic */ String d;

        l(FinAppProcess finAppProcess, k kVar, String str) {
            this.b = finAppProcess;
            this.c = kVar;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppProcessPool.d.b(this.b);
            this.c.a(this.d, false);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$m */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class m extends Lambda implements Function0<Boolean> {
        final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(boolean z, boolean z2, boolean z3) {
            super(0);
            this.b = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return !this.b;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$n */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class n extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(FinAppProcess finAppProcess, String str, String str2) {
            super(0);
            this.b = finAppProcess;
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
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.a(this.b, this.c, this.d);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$o */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class o extends Lambda implements Function1<FinAppProcess, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(String str, String str2) {
            super(1);
            this.b = str;
            this.c = str2;
        }

        public final void a(FinAppProcess finAppProcess) {
            Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
            FinAppAIDLRouter.h.b(finAppProcess, this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinAppProcess finAppProcess) {
            a(finAppProcess);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$p */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class p extends Lambda implements Function0<ConcurrentHashMap<String, List<Function1<? super FinAppProcess, ? extends Unit>>>> {
        public static final p b = new p();

        p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, List<Function1<? super FinAppProcess, ? extends Unit>>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$q */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class q extends Lambda implements Function0<CopyOnWriteArrayList<Function0<? extends Unit>>> {
        public static final q b = new q();

        q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<Function0<? extends Unit>> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$r */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(0);
            this.b = finAppProcess;
            this.c = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.c(this.b, this.c);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$s */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class s extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(FinAppProcess finAppProcess, String str, String str2) {
            super(0);
            this.b = finAppProcess;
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
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.b(this.b, this.c, this.d);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$t */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class t extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ Integer e;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(FinAppProcess finAppProcess, String str, String str2, Integer num, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(0);
            this.b = finAppProcess;
            this.c = str;
            this.d = str2;
            this.e = num;
            this.f = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.a(this.b, this.c, this.d, this.e, this.f);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$u */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class u extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(FinAppProcess finAppProcess, String str, String str2, int i, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(0);
            this.b = finAppProcess;
            this.c = str;
            this.d = str2;
            this.e = i;
            this.f = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.a(this.b, this.c, this.d, this.e, this.f);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$v */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    public static final class v implements ServiceConnection {
        v() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            FinAppAIDLRouter finAppAIDLRouter = FinAppAIDLRouter.h;
            FinAppAIDLRouter.b = true;
            FLog.d$default("FinAppAIDLRouter", "onServiceConnected", null, 4, null);
            FinAppAIDLRouter finAppAIDLRouter2 = FinAppAIDLRouter.h;
            if (!(iBinder instanceof FinAppAIDLServiceBinder)) {
                iBinder = null;
            }
            FinAppAIDLServiceBinder finAppAIDLServiceBinder = (FinAppAIDLServiceBinder) iBinder;
            FinAppAIDLRouter.c = finAppAIDLServiceBinder != null ? finAppAIDLServiceBinder.getE() : null;
            FinAppAIDLRouter.h.b();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            FinAppAIDLRouter finAppAIDLRouter = FinAppAIDLRouter.h;
            FinAppAIDLRouter.b = false;
            FLog.d$default("FinAppAIDLRouter", "onServiceDisconnected", null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$w */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class w extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(FinAppProcess finAppProcess, String str, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(0);
            this.b = finAppProcess;
            this.c = str;
            this.d = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.a(this.b, this.c, this.d);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.b$x */
    /* JADX INFO: compiled from: FinAppAIDLRouter.kt */
    static final class x extends Lambda implements Function0<Unit> {
        public static final x b = new x();

        x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppAIDLService finAppAIDLServiceB = FinAppAIDLRouter.b(FinAppAIDLRouter.h);
            if (finAppAIDLServiceB != null) {
                finAppAIDLServiceB.a();
            }
        }
    }

    private FinAppAIDLRouter() {
    }

    public static final /* synthetic */ FinAppAIDLService b(FinAppAIDLRouter finAppAIDLRouter) {
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Gson d() {
        Lazy lazy = d;
        KProperty kProperty = a[0];
        return (Gson) lazy.getValue();
    }

    private final ConcurrentHashMap<String, List<Function1<FinAppProcess, Unit>>> e() {
        Lazy lazy = f;
        KProperty kProperty = a[1];
        return (ConcurrentHashMap) lazy.getValue();
    }

    private final synchronized void e(FinAppProcess finAppProcess) {
        String f2 = finAppProcess.getF();
        List<Function1<FinAppProcess, Unit>> list = e().get(f2);
        if (list != null && !list.isEmpty()) {
            List list2 = CollectionsKt.toList(list);
            e().remove(f2);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(finAppProcess);
            }
        }
    }

    private final CopyOnWriteArrayList<Function0<Unit>> f() {
        Lazy lazy = g;
        KProperty kProperty = a[2];
        return (CopyOnWriteArrayList) lazy.getValue();
    }

    public final boolean d(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        FinAppAIDLService finAppAIDLService = c;
        if (finAppAIDLService == null || !b) {
            return false;
        }
        if (finAppAIDLService == null) {
            Intrinsics.throwNpe();
        }
        return finAppAIDLService.e(finAppProcess);
    }

    private final void b(Application application) {
        String packageName = application.getPackageName();
        Intent action = new Intent(application, (Class<?>) FinAppAIDLService.class).setPackage(packageName).setAction(packageName + ".action.APP_AIDL_SERVER");
        Intrinsics.checkExpressionValueIsNotNull(action, "Intent(application, FinA….action.APP_AIDL_SERVER\")");
        application.bindService(action, e, 1);
    }

    private final void c(Application application) {
        FinAppProcessPool.d.a(application);
        a("syncFinAppProcesses", x.b);
    }

    public final void c(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a apiCallback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(apiCallback, "apiCallback");
        a("reloadCurrentWebView", new r(finAppProcess, apiCallback));
    }

    public final void c(String appId) {
        FinAppProcess finAppProcessA;
        FinAppAIDLService finAppAIDLService;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        if (c == null || !b || (finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null)) == null || (finAppAIDLService = c) == null) {
            return;
        }
        finAppAIDLService.d(finAppProcessA);
    }

    public final void a(Application application) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        b(application);
        c(application);
    }

    public final void b(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppProcessPool.d.c(appId);
    }

    public final void b(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a apiCallback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(apiCallback, "apiCallback");
        a("getCurrentWebViewUserAgent", new i(finAppProcess, apiCallback));
    }

    public final void a() {
        FinAppProcessPool.d.c();
    }

    public final void b(FinAppProcess finAppProcess, String funcName, String str, com.finogeeks.lib.applet.ipc.f.a aVar) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(funcName, "funcName");
        a("dispatchToAppletProcess", new f(finAppProcess, funcName, str, aVar));
    }

    public final void a(FinAppProcess finAppProcess, boolean z, com.finogeeks.lib.applet.ipc.g.a bitmapCallback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(bitmapCallback, "bitmapCallback");
        a("capturePicture", new b(finAppProcess, z, bitmapCallback));
    }

    public final void b(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        a("killDuplicateApplet", new j(finAppProcess));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(FinAppProcess finAppProcess, String str, String str2) {
        a("onNavigateBackApp", new n(finAppProcess, str, str2));
    }

    public final void a(FinAppProcess finAppProcess, String script, com.finogeeks.lib.applet.ipc.f.a callback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(script, "script");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a("serviceExecuteJavaScript", new w(finAppProcess, script, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void b() {
        List<Function0> list = CollectionsKt.toList(f());
        f().clear();
        for (Function0 function0 : list) {
            if (function0 != null) {
            }
        }
    }

    public final void a(FinAppProcess finAppProcess, String str, String str2, int i2, com.finogeeks.lib.applet.ipc.f.a apiCallback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(apiCallback, "apiCallback");
        a("sendToWebJSBridge", new u(finAppProcess, str, str2, i2, apiCallback));
    }

    private final String c() {
        byte[] bArr = new byte[8];
        new SecureRandom().nextBytes(bArr);
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkExpressionValueIsNotNull(strEncodeToString, "Base64.encodeToString(randomBytes, Base64.NO_WRAP)");
        return strEncodeToString;
    }

    public final void a(FinAppProcess finAppProcess, String str, String str2, Integer num, com.finogeeks.lib.applet.ipc.f.a apiCallback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(apiCallback, "apiCallback");
        a("sendToServiceJSBridge", new t(finAppProcess, str, str2, num, apiCallback));
    }

    public final void a(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a apiCallback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(apiCallback, "apiCallback");
        a("getCurrentWebViewURL", new h(finAppProcess, apiCallback));
    }

    public final void a(FinAppProcess finAppProcess, String name, String str, com.finogeeks.lib.applet.ipc.f.a aVar) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(name, "name");
        a("callInAppletProcess", new a(finAppProcess, name, str, aVar));
    }

    public final void a(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        a("closeApplet", new e(finAppProcess));
    }

    private final void a(String str, Function0<Unit> function0) {
        FLog.d$default("FinAppAIDLRouter", "invokeFinAppAidlServiceMethod " + str + ", " + b, null, 4, null);
        if (b) {
            if (f().isEmpty()) {
                function0.invoke();
                return;
            } else {
                f().add(function0);
                return;
            }
        }
        f().add(function0);
    }

    public final void c(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        FLog.d$default("FinAppAIDLRouter", "onFinAppProcessAvailable " + finAppProcess, null, 4, null);
        e(finAppProcess);
    }

    public final String a(String appId) {
        FinAppProcess finAppProcessA;
        FinAppAIDLService finAppAIDLService;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        if (c == null || !b || (finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null)) == null || (finAppAIDLService = c) == null) {
            return null;
        }
        return finAppAIDLService.b(finAppProcessA);
    }

    public final void a(String str, String str2, String str3, String str4) {
        FinAppAIDLService finAppAIDLService = c;
        if (finAppAIDLService == null || !b || finAppAIDLService == null) {
            return;
        }
        finAppAIDLService.a(str, str2, str3, str4);
    }

    public final void a(FinAppProcess finAppProcess, String eventId, String data) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        a("reportEvent", new s(finAppProcess, eventId, data));
    }

    public final void a(Context context, FinAppInfo finAppInfo, List<String> list, Error error, boolean z, boolean z2, boolean z3, FinCallback<?> finCallback, ComponentCallback componentCallback, boolean z4) {
        String strA;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        finAppInfo.setLaunchTime(System.currentTimeMillis());
        FinAppProcessPool finAppProcessPool = FinAppProcessPool.d;
        String appId = finAppInfo.getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
        FinAppProcess finAppProcessA = FinAppProcessPool.a(finAppProcessPool, appId, false, 2, null);
        k kVar = new k(finAppInfo, componentCallback, context, list, error, z, z2, z4, FinAppClient.INSTANCE.getExtensionApiManager().getRegisteredApis().keySet(), FinAppClient.INSTANCE.getExtensionWebApiManager().getRegisteredApis().keySet(), z3);
        if (componentCallback != null) {
            k.a(kVar, null, null, 3, null);
            return;
        }
        if (finAppProcessA == null) {
            String strA2 = FinAppProcessPool.d.a(context, z2, finAppInfo.getFromAppId());
            FinAppProcess finAppProcessA2 = FinAppProcessPool.d.a(strA2);
            if (finAppProcessA2 != null) {
                a(context, finAppProcessA2);
            }
            kVar.a(strA2, false);
            return;
        }
        String d2 = finAppProcessA.getD();
        String name = FinAppHomeActivity.class.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "FinAppHomeActivity::class.java.name");
        if (!StringsKt.startsWith$default(d2, name, false, 2, (Object) null)) {
            if (finCallback != null) {
                finCallback.onError(Error.ErrorCodeIncorrectProjectType, context.getString(R.string.fat_incorrect_project_type, 2));
                return;
            }
            return;
        }
        boolean z5 = z2 == finAppProcessA.getM();
        if (z5) {
            strA = finAppProcessA.getD();
        } else {
            strA = FinAppProcessPool.d.a(context, z2, finAppInfo.getFromAppId());
        }
        if (z5 && z == finAppProcessA.getL()) {
            if ((Intrinsics.areEqual(finAppInfo.getAppType(), finAppProcessA.getG()) || finAppInfo.isLocalApplet()) && (!finAppInfo.isForceUpdate() || !finAppInfo.isLocalInterfaceApplet())) {
                kVar.a(strA, true);
                return;
            } else {
                a(context, finAppProcessA);
                f1.a().postDelayed(new l(finAppProcessA, kVar, strA), 50L);
                return;
            }
        }
        a(context, finAppProcessA);
        kVar.a(strA, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, String str, String str2, FinAppInfo finAppInfo, List<String> list, Set<String> set, Set<String> set2, boolean z, Error error, boolean z2, boolean z3, boolean z4) {
        a(finAppInfo, z);
        String json = d().toJson(finAppInfo);
        Intent intent = new Intent();
        if (str == null) {
            Intrinsics.throwNpe();
        }
        Intent intentPutExtra = intent.setClassName(context, str).putExtra("finAppConfig", str2).putExtra("EXTRA_FIN_APP_INFO", json);
        if (list != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.addAll(list);
            intentPutExtra.putStringArrayListExtra("finAppExtensionWhiteList", arrayList);
        }
        intentPutExtra.putExtra("hostAppNightMode", AppCompatDelegate.getDefaultNightMode());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(set);
        Intent intentPutExtra2 = intentPutExtra.putExtra("registeredApiNameList", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(set2);
        Intent intentPutExtra3 = intentPutExtra2.putExtra("registeredWebApiNameList", arrayList3).putExtra("sessionId", FinAppClient.INSTANCE.getSessionId$finapplet_release()).putExtra(com.umeng.analytics.pro.f.U, error).putExtra("isSingleTask", z2).putExtra("isSingleProcess", z3);
        if (!z2) {
            com.finogeeks.lib.applet.modules.ext.p.b(intentPutExtra3);
            com.finogeeks.lib.applet.modules.ext.p.a(intentPutExtra3, 32768, new m(z2, z, z4));
        }
        if (!z4) {
            com.finogeeks.lib.applet.modules.ext.p.d(intentPutExtra3);
        }
        Intrinsics.checkExpressionValueIsNotNull(intentPutExtra3, "Intent().setClassName(co…          }\n            }");
        com.finogeeks.lib.applet.modules.ext.p.a(intentPutExtra3, context);
        if ((AnimKt.getActivityTransitionAnim() instanceof SystemDefaultAnim) || !z2) {
            return;
        }
        ContextKt.overridePendingTransition(context, AnimKt.getActivityTransitionAnim().getEnterAnim(), AnimKt.getActivityTransitionAnim().getExitAnim());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FragmentActivity fragmentActivity, String str, FinAppConfig finAppConfig, FinAppInfo finAppInfo, List<String> list, Error error, boolean z, boolean z2, ComponentCallback componentCallback, boolean z3) {
        String appId = finAppInfo.getAppId();
        if (z3) {
            appId = appId + a0.n + c();
            finAppInfo.setAppRunId(appId);
        }
        ComponentHostManager componentHostManager = ComponentHostManager.d;
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        ComponentHost componentHostA = componentHostManager.a(appId);
        boolean z4 = (componentHostA == null || z3) ? false : true;
        a(finAppInfo, z4);
        String finAppInfoJson = d().toJson(finAppInfo);
        if (z4) {
            FinAppEnv.INSTANCE.setup(finAppConfig, z);
            if (componentHostA == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(finAppInfoJson, "finAppInfoJson");
            componentHostA.a(fragmentActivity, finAppInfo, z, z2, list, error, str, finAppInfoJson, componentCallback);
            return;
        }
        FinAppEnv.INSTANCE.setup(finAppConfig, z);
        ComponentHostManager componentHostManager2 = ComponentHostManager.d;
        Intrinsics.checkExpressionValueIsNotNull(finAppInfoJson, "finAppInfoJson");
        ComponentHost componentHostA2 = componentHostManager2.a(fragmentActivity, finAppInfo, z, z2, list, error, str, finAppInfoJson, componentCallback);
        FrameLayout frameLayout = new FrameLayout(fragmentActivity);
        frameLayout.addView(componentHostA2.p(), -1, -1);
        componentCallback.onComponentCreated(new ComponentHolder(frameLayout, finAppInfo.getAppRunId()));
        componentHostA2.g();
    }

    public final void a(Context context, FinAppProcess process) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(process, "process");
        if (process.getL()) {
            a(process);
            return;
        }
        ActivityManager.AppTask appTaskA = FinAppProcessPool.d.a(context, process.getD());
        if (appTaskA != null) {
            appTaskA.finishAndRemoveTask();
            FLog.d$default("FinAppAIDLRouter", "finishApplet: " + appTaskA, null, 4, null);
        }
    }

    private final void a(FinAppInfo finAppInfo, boolean z) {
        FinAppInfo appletInfo;
        try {
            if (!Intrinsics.areEqual(finAppInfo.getAppType(), "release")) {
                return;
            }
            AbsEventRecorder absEventRecorder = null;
            if (finAppInfo.getFinStoreConfig().isOffline()) {
                FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
                if ((finAppConfig != null ? finAppConfig.getEventReportHandler() : null) == null) {
                    return;
                }
            }
            if (!finAppInfo.isForceUpdate() || z) {
                IAppletApiManager appletApiManager = FinAppClient.INSTANCE.getAppletApiManager();
                String appId = finAppInfo.getAppId();
                Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
                appletInfo = appletApiManager.getAppletInfo(appId);
            } else {
                appletInfo = null;
            }
            if (appletInfo == null) {
                finAppInfo.setPendingRecordAppletLaunch(true);
                return;
            }
            AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
            if (eventRecorder instanceof EventRecorder) {
                absEventRecorder = eventRecorder;
            }
            EventRecorder eventRecorder2 = (EventRecorder) absEventRecorder;
            if (eventRecorder2 != null) {
                long launchTime = finAppInfo.getLaunchTime();
                String appId2 = finAppInfo.getAppId();
                Intrinsics.checkExpressionValueIsNotNull(appId2, "finAppInfo.appId");
                eventRecorder2.a(new AppletLaunchEvent(launchTime, appId2, appletInfo.getAppVersion(), appletInfo.getSequence(), appletInfo.isGrayVersion(), appletInfo.getFrameworkVersion(), appletInfo.getGroupId(), finAppInfo.getFinStoreConfig().getApiServer(), new EventPayload(), finAppInfo.getFrom()));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(String appId, String backAppId, String str) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(backAppId, "backAppId");
        a(appId, new o(backAppId, str));
    }

    private final void a(String str, Function1<? super FinAppProcess, Unit> function1) {
        b(str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.finogeeks.lib.applet.ipc.d] */
    public final void a(String appId, Function1<? super FinAppProcess, Unit> action, Function0<Unit> noFinAppProcess) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(action, "action");
        Intrinsics.checkParameterIsNotNull(noFinAppProcess, "noFinAppProcess");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
        FLog.d$default("FinAppAIDLRouter", "checkFinAppProcessAndRunActionForSdkApi process is " + ((FinAppProcess) objectRef.element), null, 4, null);
        FinAppProcess finAppProcess = (FinAppProcess) objectRef.element;
        if (finAppProcess == null) {
            ExecutorUtils.a(ExecutorUtils.a, new c(objectRef, appId, action), new d(objectRef, noFinAppProcess), 100L, 0L, 100L, null, true, null, 160, null);
            return;
        }
        if (finAppProcess == null) {
            Intrinsics.throwNpe();
        }
        action.invoke(finAppProcess);
    }

    private final void b(String str, Function1<? super FinAppProcess, Unit> function1) {
        FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, str, false, 2, null);
        FLog.d$default("FinAppAIDLRouter", "checkFinAppProcessAndRunAction process is " + finAppProcessA, null, 4, null);
        List<Function1<FinAppProcess, Unit>> list = e().get(str);
        if (finAppProcessA == null) {
            if (list == null) {
                e().put(str, CollectionsKt.mutableListOf(function1));
                return;
            } else {
                list.add(function1);
                return;
            }
        }
        if (list == null || list.isEmpty()) {
            function1.invoke(finAppProcessA);
        } else {
            list.add(function1);
        }
    }
}
