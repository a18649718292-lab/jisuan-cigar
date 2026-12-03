package com.finogeeks.lib.applet.main.host;

import android.app.ActivityManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ActivityOptionsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.jsbridge.IJSExecutor;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.main.MeasureManager;
import com.finogeeks.lib.applet.main.offlineweb.OfflineWebManager;
import com.finogeeks.lib.applet.main.queue.FinAppletApiEventHandler;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.model.PageEventInfo;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.sdk.api.CapsuleHandler;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.utils.z;
import com.google.android.gms.actions.SearchIntents;
import com.huawei.hms.network.embedded.q2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: AppHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002\u008d\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J-\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00062\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00120\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b!\u0010 J!\u0010#\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\"\u001a\u00020\u0006H\u0007¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0012¢\u0006\u0004\b%\u0010\u0014J\r\u0010&\u001a\u00020\u0012¢\u0006\u0004\b&\u0010\u0014J\u000f\u0010'\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010\u0014J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0012¢\u0006\u0004\b+\u0010\u0014J\u000f\u0010,\u001a\u00020\u0012H\u0002¢\u0006\u0004\b,\u0010\u0014J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00106\u001a\u00020\u00122\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0000¢\u0006\u0004\b4\u00105J\u000f\u00108\u001a\u00020\u0012H\u0000¢\u0006\u0004\b7\u0010\u0014J\u0017\u0010;\u001a\u00020\u00122\u0006\u00103\u001a\u000202H\u0000¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020\u0012H\u0002¢\u0006\u0004\b<\u0010\u0014J\u000f\u0010>\u001a\u00020\u0012H\u0000¢\u0006\u0004\b=\u0010\u0014J\r\u0010?\u001a\u00020\u0006¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020\u0012H\u0000¢\u0006\u0004\bA\u0010\u0014J\u0017\u0010C\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ)\u0010M\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020\u001d2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u0012¢\u0006\u0004\bO\u0010\u0014J\u001d\u0010R\u001a\u00020\u00122\u0006\u0010P\u001a\u00020K2\u0006\u0010Q\u001a\u00020\u0006¢\u0006\u0004\bR\u0010SJ-\u0010W\u001a\u00020\u00122\b\u0010T\u001a\u0004\u0018\u00010\n2\b\u0010U\u001a\u0004\u0018\u00010\n2\b\u0010V\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bW\u0010XJ\u001d\u0010[\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020\n2\u0006\u0010Z\u001a\u00020\u0006¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0012H\u0016¢\u0006\u0004\b]\u0010\u0014J\r\u0010^\u001a\u00020\u0012¢\u0006\u0004\b^\u0010\u0014J\r\u0010_\u001a\u00020\u0012¢\u0006\u0004\b_\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010`\u001a\u0004\ba\u0010bR$\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001b\u0010k\u001a\u00020f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001b\u0010p\u001a\u00020l8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bm\u0010h\u001a\u0004\bn\u0010oR$\u0010r\u001a\u0004\u0018\u00010q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR$\u0010y\u001a\u0004\u0018\u00010x8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R%\u0010\u007f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010@\"\u0005\b\u0082\u0001\u0010*R\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008e\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/main/host/AppHost;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", q2.b, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "", "isSingleTask", "isSingleProcess", "", "", "registeredApiNameList", "registeredWebApiNameList", "extensionApiWhiteList", "Lcom/finogeeks/lib/applet/model/Error;", com.umeng.analytics.pro.f.U, "<init>", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;Lcom/finogeeks/lib/applet/client/FinAppInfo;ZZLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/finogeeks/lib/applet/model/Error;)V", "", "onResume", "()V", "onDestroy", "snapShotWholePage", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "onGet", "capturePicture", "(ZLkotlin/jvm/functions/Function1;)V", "moveTaskToFront", "", "id", "notifyUsingLocation", "(I)V", "notifyUsingRecord", "cancelImmediately", "cancelUsing", "(IZ)V", "backToHomePage", "cancelResumeLaunch", "checkExecuteResumeLaunch", "swipeBack", "closeApplet", "(Z)V", "closeAppletByCloseButtonClick", "executeResumeLaunch", "Lcom/finogeeks/lib/applet/modules/report/model/PageEventInfo;", "getPageEventInfo", "()Lcom/finogeeks/lib/applet/modules/report/model/PageEventInfo;", "Lcom/finogeeks/lib/applet/service/AppService;", "gameService", "Lcom/finogeeks/lib/applet/api/ApisManager;", "apisManager", "initGamePage$finapplet_release", "(Lcom/finogeeks/lib/applet/service/AppService;Lcom/finogeeks/lib/applet/api/ApisManager;)V", "initGamePage", "initMeasureManager$finapplet_release", "initMeasureManager", "initOfflineWebPage$finapplet_release", "(Lcom/finogeeks/lib/applet/api/ApisManager;)V", "initOfflineWebPage", "initResumeLaunchHandler", "initTabBar$finapplet_release", "initTabBar", "isHideNavigationBarCloseButtonDuringLoading", "()Z", "loadOfflineWebContent$finapplet_release", "loadOfflineWebContent", "moveTaskToBack", "(Z)Z", "Lcom/finogeeks/lib/applet/page/view/Using;", "using", "notifyUsing", "(ILcom/finogeeks/lib/applet/page/view/Using;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onCapsuleCloseButtonClick", "intent", "isNfcIntent", "onNewIntent", "(Landroid/content/Intent;Z)V", "newSessionId", "pagePath", SearchIntents.EXTRA_QUERY, "restartApplet", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "appId", "resume", "resumeLaunch", "(Ljava/lang/String;Z)V", "start", "updateAppletTaskLabelAndIcon", "updateFloatWindowConfig", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "getActivity", "()Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "", "activityTransitionAnim", "Ljava/util/Map;", "Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "capsuleView$delegate", "Lkotlin/Lazy;", "getCapsuleView", "()Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "capsuleView", "Lcom/finogeeks/lib/applet/main/GameManager;", "gameManager$delegate", "getGameManager", "()Lcom/finogeeks/lib/applet/main/GameManager;", "gameManager", "Lcom/finogeeks/lib/applet/main/MeasureManager;", "measureManager", "Lcom/finogeeks/lib/applet/main/MeasureManager;", "getMeasureManager", "()Lcom/finogeeks/lib/applet/main/MeasureManager;", "setMeasureManager", "(Lcom/finogeeks/lib/applet/main/MeasureManager;)V", "Lcom/finogeeks/lib/applet/main/offlineweb/OfflineWebManager;", "offlineWebManager", "Lcom/finogeeks/lib/applet/main/offlineweb/OfflineWebManager;", "getOfflineWebManager", "()Lcom/finogeeks/lib/applet/main/offlineweb/OfflineWebManager;", "setOfflineWebManager", "(Lcom/finogeeks/lib/applet/main/offlineweb/OfflineWebManager;)V", "resumeLaunchCalled", "Z", "getResumeLaunchCalled", "setResumeLaunchCalled", "Landroid/os/Handler;", "resumeLaunchHandler", "Landroid/os/Handler;", "Lcom/finogeeks/lib/applet/page/view/TabBar;", "tabBar", "Lcom/finogeeks/lib/applet/page/view/TabBar;", "getTabBar", "()Lcom/finogeeks/lib/applet/page/view/TabBar;", "setTabBar", "(Lcom/finogeeks/lib/applet/page/view/TabBar;)V", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppHost extends Host {
    static final /* synthetic */ KProperty[] g0 = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppHost.class), "capsuleView", "getCapsuleView()Lcom/finogeeks/lib/applet/page/view/CapsuleView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppHost.class), "gameManager", "getGameManager()Lcom/finogeeks/lib/applet/main/GameManager;"))};
    private Map<String, Integer> X;
    private final Lazy Y;
    public com.finogeeks.lib.applet.p009page.view.d Z;
    private final Lazy a0;
    private OfflineWebManager b0;
    private MeasureManager c0;
    private boolean d0;
    private Handler e0;
    private final FinAppHomeActivity f0;

    /* JADX INFO: compiled from: AppHost.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    public static final class b implements FinAppletApiEventHandler {
        b() {
        }

        @Override // com.finogeeks.lib.applet.main.queue.FinAppletApiEventHandler
        public FinAppletApiEventHandler.a a(com.finogeeks.lib.applet.main.queue.b finAppletApiEvent) {
            Intrinsics.checkParameterIsNotNull(finAppletApiEvent, "finAppletApiEvent");
            com.finogeeks.lib.applet.main.f b = AppHost.this.getB();
            return (b == null || !b.b()) ? FinAppletApiEventHandler.a.HANDLE_NEXT_EVENT : FinAppletApiEventHandler.a.WAIT_FOR_SIGNAL;
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class c extends Lambda implements Function1<Boolean, Unit> {
        c() {
            super(1);
        }

        public final void a(boolean z) {
            com.finogeeks.lib.applet.main.f b;
            if (z || (b = AppHost.this.getB()) == null) {
                return;
            }
            b.b();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class d extends Lambda implements Function0<CapsuleView> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CapsuleView invoke() {
            return (CapsuleView) AppHost.this.p().findViewById(R.id.capsuleView);
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class e extends Lambda implements Function1 {
        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                receiver.onNavigationBarCloseButtonClicked(AppHost.this.getAppId());
                return null;
            } catch (RemoteException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AppHost.this.p().removeView(AppHost.this.getL());
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class g extends Lambda implements Function0<GameManager> {
        g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final GameManager invoke() {
            return GameManager.r.a(AppHost.this.getF0());
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    public static final class h extends Handler {
        h(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkParameterIsNotNull(msg, "msg");
            if (msg.what != 24576) {
                return;
            }
            AppHost.this.m0();
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class i implements AppConfig.c {
        i() {
        }

        @Override // com.finogeeks.lib.applet.config.AppConfig.c
        public final void a(AppConfig appConfig) {
            AppHost appHost = AppHost.this;
            appHost.a(new com.finogeeks.lib.applet.p009page.view.d(appHost.getF0(), AppHost.this.getAppConfig()));
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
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
            AppHost.this.getF0().recreate();
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class k extends Lambda implements Function1 {
        k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            if (!AppHost.this.getM()) {
                return null;
            }
            Map mapD = receiver.d();
            if (mapD == null) {
                AppHost.this.X = null;
                return null;
            }
            AppHost appHost = AppHost.this;
            Pair[] pairArr = new Pair[4];
            Object obj = mapD.get("toFrontEnterAnim");
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            pairArr[0] = TuplesKt.to("toFrontEnterAnim", (Integer) obj);
            Object obj2 = mapD.get("toFrontExitAnim");
            if (obj2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            pairArr[1] = TuplesKt.to("toFrontExitAnim", (Integer) obj2);
            Object obj3 = mapD.get("toBackEnterAnim");
            if (obj3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            pairArr[2] = TuplesKt.to("toBackEnterAnim", (Integer) obj3);
            Object obj4 = mapD.get("toBackExitAnim");
            if (obj4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            pairArr[3] = TuplesKt.to("toBackExitAnim", (Integer) obj4);
            appHost.X = MapsKt.mutableMapOf(pairArr);
            return null;
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class l extends Lambda implements Function0<Boolean> {
        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return !AppHost.this.getM();
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class m extends Lambda implements Function1 {
        m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(com.finogeeks.lib.applet.ipc.h receiver) {
            Map mapD;
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            if (!AppHost.this.getM() || (mapD = receiver.d()) == null) {
                return null;
            }
            AppHost appHost = AppHost.this;
            Pair[] pairArr = new Pair[4];
            Object obj = mapD.get("toFrontEnterAnim");
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            pairArr[0] = TuplesKt.to("toFrontEnterAnim", (Integer) obj);
            Object obj2 = mapD.get("toFrontExitAnim");
            if (obj2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            pairArr[1] = TuplesKt.to("toFrontExitAnim", (Integer) obj2);
            Object obj3 = mapD.get("toBackEnterAnim");
            if (obj3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            pairArr[2] = TuplesKt.to("toBackEnterAnim", (Integer) obj3);
            Object obj4 = mapD.get("toBackExitAnim");
            if (obj4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            pairArr[3] = TuplesKt.to("toBackExitAnim", (Integer) obj4);
            appHost.X = MapsKt.mutableMapOf(pairArr);
            return null;
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/main/host/AppHost$updateAppletTaskLabelAndIcon$1", "Lcom/finogeeks/lib/applet/modules/imageloader/BitmapCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Landroid/graphics/Bitmap;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class n implements BitmapCallback {
        final /* synthetic */ Function2 b;
        final /* synthetic */ String c;

        /* JADX INFO: compiled from: AppHost.kt */
        static final class a implements Runnable {
            final /* synthetic */ Bitmap c;

            a(Bitmap bitmap) {
                this.c = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n nVar = n.this;
                nVar.b.invoke(nVar.c, this.c);
            }
        }

        n(Function2 function2, String str) {
            this.b = function2;
            this.c = str;
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(Bitmap r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            AppHost.this.getF0().runOnUiThread(new a(r));
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class o extends Lambda implements Function1<String, String> {
        o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return u.g(com.finogeeks.lib.applet.utils.f.b(AppHost.this.getF0()));
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class p extends Lambda implements Function2<String, Bitmap, Unit> {
        p() {
            super(2);
        }

        public final void a(String label, Bitmap bitmap) {
            Intrinsics.checkParameterIsNotNull(label, "label");
            AppHost.this.getF0().setTaskDescription(new ActivityManager.TaskDescription(label, bitmap));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Bitmap bitmap) {
            a(str, bitmap);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: AppHost.kt */
    static final class q implements Runnable {
        q() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Page pageG;
            PageCore pageCore;
            com.finogeeks.lib.applet.p009page.view.webview.h pageWebView;
            com.finogeeks.lib.applet.main.f b = AppHost.this.getB();
            if (b == null || (pageG = b.g()) == null || (pageCore = pageG.getPageCore()) == null || (pageWebView = pageCore.getPageWebView()) == null) {
                return;
            }
            IJSExecutor.a.a(pageWebView, "window.dispatchEvent(new Event('orientationchange'))", null, 2, null);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppHost(FinAppHomeActivity activity, FinAppInfo finAppInfo, boolean z, boolean z2, List<String> registeredApiNameList, List<String> registeredWebApiNameList, List<String> list, Error error) {
        super(activity, finAppInfo, z, z2, registeredApiNameList, registeredWebApiNameList, list, error);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(registeredApiNameList, "registeredApiNameList");
        Intrinsics.checkParameterIsNotNull(registeredWebApiNameList, "registeredWebApiNameList");
        this.f0 = activity;
        this.Y = LazyKt.lazy(new d());
        this.a0 = LazyKt.lazy(new g());
    }

    public static /* synthetic */ void cancelUsing$default(AppHost appHost, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        appHost.cancelUsing(i2, z);
    }

    private final boolean h(boolean z) {
        z.a(getF0(), null, 2, null);
        boolean zMoveTaskToBack = getF0().moveTaskToBack(true);
        if (z) {
            getF0().overridePendingTransition(0, 0);
        } else {
            Map<String, Integer> map = this.X;
            if (map != null) {
                FinAppHomeActivity f0 = getF0();
                Integer num = map.get("toBackEnterAnim");
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = map.get("toBackExitAnim");
                f0.overridePendingTransition(iIntValue, num2 != null ? num2.intValue() : 0);
            }
        }
        return zMoveTaskToBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0() {
        if (u().l()) {
            n0();
            return;
        }
        Handler handler = this.e0;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(24576, 20L);
        }
    }

    private final void n0() {
        if (u().f() && u().h().e()) {
            getF0().runOnUiThread(new f());
        }
        if (!this.d0) {
            u().h().d();
        }
        this.d0 = true;
    }

    private final void o0() {
        this.e0 = new h(Looper.getMainLooper());
    }

    @Override // com.finogeeks.lib.applet.main.host.Host
    public PageEventInfo D() {
        FinHTMLWebLayout finHTMLWebLayoutI;
        com.finogeeks.lib.applet.p009page.view.webview.g webView;
        FinHTMLWebLayout finHTMLWebLayoutI2;
        com.finogeeks.lib.applet.p009page.view.webview.g webView2;
        if (!getC().isOfflineWeb()) {
            return super.D();
        }
        OfflineWebManager offlineWebManager = this.b0;
        Integer numValueOf = null;
        String strM = u.m(u.l(offlineWebManager != null ? offlineWebManager.getN() : null));
        if (strM == null || strM.length() == 0) {
            OfflineWebManager offlineWebManager2 = this.b0;
            String url = (offlineWebManager2 == null || (finHTMLWebLayoutI = offlineWebManager2.i()) == null || (webView = finHTMLWebLayoutI.getWebView()) == null) ? null : webView.getUrl();
            strM = u.b((CharSequence) url) ? url.toString() : "/";
        }
        OfflineWebManager offlineWebManager3 = this.b0;
        String strE = offlineWebManager3 != null ? offlineWebManager3.getO() : null;
        OfflineWebManager offlineWebManager4 = this.b0;
        if (offlineWebManager4 != null && (finHTMLWebLayoutI2 = offlineWebManager4.i()) != null && (webView2 = finHTMLWebLayoutI2.getWebView()) != null) {
            numValueOf = Integer.valueOf(webView2.getViewId());
        }
        return new PageEventInfo(strM, u.a(strE, String.valueOf(numValueOf)));
    }

    public final void W() {
        String rootPath = getAppConfig().getRootPath();
        Intrinsics.checkExpressionValueIsNotNull(rootPath, "appConfig.rootPath");
        a(new com.finogeeks.lib.applet.main.queue.b("reLaunch", rootPath, false, true, new b()), new c());
    }

    public final void X() {
        Handler handler = this.e0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(24576);
        }
    }

    public final void Y() {
        HostBase.a(this, false, 1, null);
        a("onNavigationBarCloseButtonClicked", new e());
    }

    public final CapsuleView Z() {
        Lazy lazy = this.Y;
        KProperty kProperty = g0[0];
        return (CapsuleView) lazy.getValue();
    }

    public final GameManager a0() {
        Lazy lazy = this.a0;
        KProperty kProperty = g0[1];
        return (GameManager) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.main.host.Host
    public void b(String str, String str2, String str3) {
        FLog.d$default("AppHost", "restartApplet newSessionId:" + str + " pagePath:" + str2 + " query:" + str3, null, 4, null);
        Intent intent = getF0().getIntent();
        FinAppInfo finAppInfoA = a(intent.getStringExtra("EXTRA_FIN_APP_INFO"), str2, str3);
        if (finAppInfoA != null) {
            intent.putExtra("EXTRA_FIN_APP_INFO", CommonKt.getGSon().toJson(finAppInfoA));
        }
        if (str != null) {
            intent.putExtra("sessionId", str);
        }
        if (getM()) {
            Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
            intent.setFlags(intent.getFlags() & (-536870913));
        }
        FinAppHomeActivity f0 = getF0();
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        f0.startActivity(com.finogeeks.lib.applet.modules.ext.p.a(intent, 32768, new l()));
        getF0().finish();
        getF0().overridePendingTransition(0, 0);
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final MeasureManager getC0() {
        return this.c0;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final OfflineWebManager getB0() {
        return this.b0;
    }

    public final void cancelUsing(int i2) {
        cancelUsing$default(this, i2, false, 2, null);
    }

    public final void cancelUsing(int id, boolean cancelImmediately) {
        Z().a(id, cancelImmediately);
    }

    @Override // com.finogeeks.lib.applet.main.host.Host, com.finogeeks.lib.applet.main.host.HostBase
    public void capturePicture(boolean snapShotWholePage, Function1<? super Bitmap, Unit> onGet) {
        Intrinsics.checkParameterIsNotNull(onGet, "onGet");
        if (com.finogeeks.lib.applet.modules.ext.a.b(getF0())) {
            onGet.invoke(null);
            return;
        }
        if (getC().isOfflineWeb()) {
            OfflineWebManager offlineWebManager = this.b0;
            onGet.invoke(offlineWebManager != null ? offlineWebManager.a(snapShotWholePage) : null);
        } else if (getC().isGame()) {
            GameManager.r.a(getF0()).a(snapShotWholePage, onGet);
        } else {
            super.capturePicture(snapShotWholePage, onGet);
        }
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final boolean getD0() {
        return this.d0;
    }

    public final com.finogeeks.lib.applet.p009page.view.d e0() {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.Z;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabBar");
        }
        return dVar;
    }

    public final void f0() {
        this.c0 = new MeasureManager(this);
        FrameLayout frameLayoutQ = q();
        MeasureManager measureManager = this.c0;
        if (measureManager == null) {
            Intrinsics.throwNpe();
        }
        frameLayoutQ.addView(measureManager.getB(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.finogeeks.lib.applet.main.host.Host, com.finogeeks.lib.applet.main.host.HostBase
    public void g() {
        FinAppEnv.INSTANCE.onActivityCreate$finapplet_release(getAppId(), getF0());
        super.g();
        o0();
        a("getActivityTransitionAnim", new m());
    }

    public final void g0() {
        getAppConfig().addOnInitializeCallback(new i());
    }

    public final boolean h0() {
        FinAppConfig.UIConfig uiConfig = getFinAppConfig().getUiConfig();
        return uiConfig != null && uiConfig.isHideTransitionCloseButton();
    }

    public final void i0() {
        OfflineWebManager offlineWebManager = this.b0;
        if (offlineWebManager != null) {
            offlineWebManager.k();
        }
    }

    public final void j0() {
        CapsuleHandler capsuleHandler = FinAppProcessClient.INSTANCE.getCapsuleHandler();
        boolean zA = com.finogeeks.lib.applet.utils.o.a.a(capsuleHandler, "onCloseButtonClick");
        if (capsuleHandler == null || !zA) {
            Y();
        } else {
            capsuleHandler.onCloseButtonClick(getF0(), getAppId(), new CapsuleHandler.CloseButtonClickHandler(this));
        }
    }

    public final void k0() {
        if (getM()) {
            return;
        }
        p pVar = new p();
        String strA = u.a(getC().getAppTitle(), new o());
        pVar.invoke(strA, null);
        ImageLoader.INSTANCE.get(getF0()).load(getC().getAppAvatar(), getC(), new n(pVar, strA));
    }

    public final void l0() {
        FinAppConfig.UIConfig uiConfig = getFinAppConfig().getUiConfig();
        Intrinsics.checkExpressionValueIsNotNull(uiConfig, "finAppConfig.uiConfig");
        FinAppConfig.UIConfig.FloatWindowConfig floatWindowConfig = uiConfig.getFloatWindowConfig();
        if (floatWindowConfig == null || !floatWindowConfig.floatMode) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = p().getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(floatWindowConfig.x);
        marginLayoutParams.topMargin = floatWindowConfig.y;
        marginLayoutParams.width = floatWindowConfig.width;
        marginLayoutParams.height = floatWindowConfig.height;
        p().setLayoutParams(marginLayoutParams);
        p().postInvalidate();
        p().post(new q());
    }

    @Override // com.finogeeks.lib.applet.main.host.Host, com.finogeeks.lib.applet.main.host.HostBase
    public void moveTaskToFront() {
        Bundle bundle = null;
        FLog.d$default("AppHost", "moveTaskToFront", null, 4, null);
        Object systemService = getF0().getSystemService(q2.b);
        if (!(systemService instanceof ActivityManager)) {
            systemService = null;
        }
        ActivityManager activityManager = (ActivityManager) systemService;
        if (activityManager != null) {
            Map<String, Integer> map = this.X;
            if (map != null) {
                FinAppHomeActivity f0 = getF0();
                Integer num = map.get("toFrontEnterAnim");
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = map.get("toFrontExitAnim");
                bundle = ActivityOptionsCompat.makeCustomAnimation(f0, iIntValue, num2 != null ? num2.intValue() : 0).toBundle();
            }
            activityManager.moveTaskToFront(getF0().getTaskId(), 2, bundle);
        }
    }

    public final void notifyUsingLocation(int id) {
        a(id, com.finogeeks.lib.applet.p009page.view.f.LOCATION);
    }

    public final void notifyUsingRecord(int id) {
        a(id, com.finogeeks.lib.applet.p009page.view.f.RECORD);
    }

    @Override // com.finogeeks.lib.applet.main.host.Host, com.finogeeks.lib.applet.main.host.HostBase, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onDestroy() {
        super.onDestroy();
        OfflineWebManager offlineWebManager = this.b0;
        if (offlineWebManager != null) {
            offlineWebManager.b();
        }
        FinAppEnv.INSTANCE.onActivityDestroy$finapplet_release(getAppId(), getF0());
    }

    @Override // com.finogeeks.lib.applet.main.host.Host, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onResume() {
        com.finogeeks.lib.applet.main.f b2 = getB();
        if (b2 != null) {
            com.finogeeks.lib.applet.main.f.k = b2.f;
        }
        super.onResume();
        FinAppEnv.INSTANCE.onActivityResume$finapplet_release(getAppId(), getF0());
    }

    @Override // com.finogeeks.lib.applet.main.host.HostBase
    /* JADX INFO: renamed from: getActivity, reason: from getter */
    public FinAppHomeActivity getF0() {
        return this.f0;
    }

    public final void a(com.finogeeks.lib.applet.p009page.view.d dVar) {
        Intrinsics.checkParameterIsNotNull(dVar, "<set-?>");
        this.Z = dVar;
    }

    public final void a(AppService gameService, com.finogeeks.lib.applet.api.c apisManager) {
        Intrinsics.checkParameterIsNotNull(gameService, "gameService");
        Intrinsics.checkParameterIsNotNull(apisManager, "apisManager");
        a0().a(gameService, apisManager);
        a0().a(q());
    }

    public final void a(com.finogeeks.lib.applet.api.c apisManager) {
        Intrinsics.checkParameterIsNotNull(apisManager, "apisManager");
        OfflineWebManager offlineWebManager = new OfflineWebManager(this, apisManager);
        q().addView(offlineWebManager.c(), -1, -1);
        offlineWebManager.j();
        this.b0 = offlineWebManager;
    }

    @Override // com.finogeeks.lib.applet.main.host.Host
    public void a(int i2, int i3, Intent intent) {
        FinHTMLWebLayout finHTMLWebLayoutI;
        super.a(i2, i3, intent);
        OfflineWebManager offlineWebManager = this.b0;
        if (offlineWebManager == null || (finHTMLWebLayoutI = offlineWebManager.i()) == null) {
            return;
        }
        finHTMLWebLayoutI.a(i2, i3, intent);
    }

    public final void a(Intent intent, boolean z) {
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        FLog.d$default("AppHost", "onNewIntent", null, 4, null);
        if (u().h().b()) {
            getF0().recreate();
            return;
        }
        FinAppInfo finAppInfoB = IntentsKt.b(intent);
        if (finAppInfoB != null && finAppInfoB.getPendingRecordAppletLaunch()) {
            S();
        }
        if (!z && finAppInfoB != null) {
            try {
                f(u().a(finAppInfoB));
                if (getZ()) {
                    u().h().a(new j());
                } else {
                    getF0().recreate();
                    return;
                }
            } catch (Exception e2) {
                FLog.e("AppHost", "onNewIntent error", e2);
                e2.printStackTrace();
            }
        }
        u().onNewIntent(intent);
        a("getActivityTransitionAnim", new k());
    }

    @Override // com.finogeeks.lib.applet.main.host.Host, com.finogeeks.lib.applet.main.host.HostBase
    public void b(boolean z) {
        if (getM()) {
            R();
            getF0().finish();
            Map<String, Integer> map = this.X;
            if (map != null) {
                FinAppHomeActivity f0 = getF0();
                Integer num = map.get("toBackEnterAnim");
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = map.get("toBackExitAnim");
                f0.overridePendingTransition(iIntValue, num2 != null ? num2.intValue() : 0);
                return;
            }
            return;
        }
        h(z);
        R();
    }

    public final void a(String appId, boolean z) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        if (!Intrinsics.areEqual(appId, getC().getAppId())) {
            FLog.d$default("AppHost", "appId does not match, resumeLaunch is not executed", null, 4, null);
        } else if (!z) {
            getF0().finish();
        } else {
            m0();
        }
    }

    private final void a(int i2, com.finogeeks.lib.applet.p009page.view.f fVar) {
        Z().a(i2, fVar);
    }
}
