package com.finogeeks.lib.applet.main.state;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.backgroudfetch.BackgroundFetchInitializer;
import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.host.ComponentHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.download.FinAppletCheckUpdateState;
import com.finogeeks.lib.applet.main.state.download.FinAppletCryptDownloadState;
import com.finogeeks.lib.applet.main.state.download.FinAppletDirectDownloadState;
import com.finogeeks.lib.applet.main.state.download.FinAppletNormalDownloadState;
import com.finogeeks.lib.applet.main.state.download.d;
import com.finogeeks.lib.applet.main.state.download.e;
import com.finogeeks.lib.applet.main.state.download.i;
import com.finogeeks.lib.applet.main.state.download.j;
import com.finogeeks.lib.applet.main.state.download.l;
import com.finogeeks.lib.applet.main.state.download.m;
import com.finogeeks.lib.applet.main.state.download.n;
import com.finogeeks.lib.applet.main.state.load.FinAppletHasCacheLaunchState;
import com.finogeeks.lib.applet.main.state.load.FinAppletPageLoadState;
import com.finogeeks.lib.applet.main.state.load.FinAppletServiceLoadState;
import com.finogeeks.lib.applet.main.state.load.FinGameServiceLoadState;
import com.finogeeks.lib.applet.main.state.load.g;
import com.finogeeks.lib.applet.main.state.result.FinAppletFailureState;
import com.finogeeks.lib.applet.main.state.result.FinAppletPageFailureState;
import com.finogeeks.lib.applet.main.state.result.FinAppletSuccessState;
import com.finogeeks.lib.applet.main.state.start.FinAppletColdStartState;
import com.finogeeks.lib.applet.main.state.start.FinAppletHotStartState;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogUtilsKt;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.sdk.component.ComponentCallback;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import com.umeng.analytics.pro.f;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletStateManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001:\u0001PB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0013J\u001d\u0010\"\u001a\u00020\u00062\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060 H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b$\u0010\u0013J\u001f\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u001bH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010\bJ!\u00100\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b0\u00101J!\u00102\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b2\u00101J)\u00107\u001a\u00020\u00062\u0006\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\n2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R*\u0010>\u001a\u00020<2\u0006\u0010=\u001a\u00020<8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010DR\"\u0010E\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bE\u0010G\"\u0004\bH\u0010+R\"\u0010I\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010F\u001a\u0004\bI\u0010G\"\u0004\bJ\u0010+R\"\u0010K\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010F\u001a\u0004\bK\u0010G\"\u0004\bL\u0010+R\"\u0010M\u001a\u00020<8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010?\u001a\u0004\bN\u0010A\"\u0004\bO\u0010C¨\u0006Q"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/FinAppletStateManager;", "Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "cancelCheckServiceLoad", "()V", "checkServiceLoadDelayed", "", "event", "transitionState", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "localApplet", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback", "transitionToCheckUpdateState", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;)V", "Lcom/finogeeks/lib/applet/model/Error;", f.U, "transitionToColdStartState", "(Lcom/finogeeks/lib/applet/model/Error;)V", "transitionToCryptDownloadState", "(Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;)V", "transitionToDirectDownloadState", "", "alert", "transitionToFailureState", "(Lcom/finogeeks/lib/applet/model/Error;Z)V", "transitionToHasCacheLaunchState", "Lkotlin/Function0;", "hasNewVersion", "transitionToHotStartState", "(Lkotlin/jvm/functions/Function0;)V", "transitionToNormalDownloadState", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "transitionToPageFailureState", "(Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/model/Error;)V", "isHotStart", "transitionToPageLoadState", "(Z)V", "transitionToServiceLoadState", "Lcom/finogeeks/lib/applet/jsbridge/JSEventListener;", "jsEventListener", "params", "transitionToServiceReadyState", "(Lcom/finogeeks/lib/applet/jsbridge/JSEventListener;Ljava/lang/String;)V", "transitionToServiceStartState", "startType", "pagePath", "", "pageId", "transitionToSuccessState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Handler;", "checkServiceReadyHandler", "Landroid/os/Handler;", "Lcom/finogeeks/lib/applet/main/state/IFinAppletState;", "value", "currentFinAppletState", "Lcom/finogeeks/lib/applet/main/state/IFinAppletState;", "getCurrentFinAppletState", "()Lcom/finogeeks/lib/applet/main/state/IFinAppletState;", "setCurrentFinAppletState", "(Lcom/finogeeks/lib/applet/main/state/IFinAppletState;)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "isLoadEnded", "Z", "()Z", "setLoadEnded", "isServiceReady", "setServiceReady", "isServiceStart", "setServiceStart", "previousFinAppletState", "getPreviousFinAppletState", "setPreviousFinAppletState", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletStateManager implements IFinAppletStateManager {
    private volatile IFinAppletState a;
    private volatile IFinAppletState b;
    private boolean c;
    private boolean d;
    private boolean e;
    private Handler f;
    private final Host g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.b$a */
    /* JADX INFO: compiled from: FinAppletStateManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.b$b */
    /* JADX INFO: compiled from: FinAppletStateManager.kt */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentActivity l = FinAppletStateManager.this.g.getL();
            if (l.isFinishing() || l.isDestroyed() || FinAppletStateManager.this.getC() || FinAppletStateManager.this.getD() || (FinAppletStateManager.this.getA() instanceof FinAppletFailureState)) {
                return;
            }
            FLog.e$default("FinAppletStateManager", "service load timeout!", null, 4, null);
            FinAppletStateManager finAppletStateManager = FinAppletStateManager.this;
            String string = l.getString(R.string.fin_applet_service_timeout);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…n_applet_service_timeout)");
            finAppletStateManager.a(new Error(Error.ErrorCodeServiceTimeout, "", string), false);
        }
    }

    static {
        new a(null);
    }

    public FinAppletStateManager(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.g = host;
        this.a = new com.finogeeks.lib.applet.main.state.f.a(host);
        this.b = new com.finogeeks.lib.applet.main.state.f.a(host);
        FLog.d$default("FinAppletStateManager", "currentFinAppletState is " + getA().getName(), null, 4, null);
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public boolean b() {
        return IFinAppletStateManager.a.a(this);
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getD() {
        return this.d;
    }

    public void d(boolean z) {
        this.c = z;
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    /* JADX INFO: renamed from: e, reason: from getter */
    public boolean getE() {
        return this.e;
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void f() {
        Handler handler = this.f;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f = null;
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getC() {
        return this.c;
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    /* JADX INFO: renamed from: h, reason: from getter */
    public IFinAppletState getA() {
        return this.a;
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void i() {
        FinAppInfo c = this.g.getC();
        if ((c.isApplet() || c.isComponent()) && !(getA() instanceof FinAppletFailureState)) {
            Handler handler = this.f;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            Handler handler2 = new Handler(Looper.getMainLooper());
            handler2.postDelayed(new b(), PreConnectManager.CONNECT_INTERNAL);
            this.f = handler2;
        }
    }

    public void a(IFinAppletState value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.a = value;
        FLog.d$default("FinAppletStateManager", "currentFinAppletState is " + this.a.getName(), null, 4, null);
    }

    public void b(IFinAppletState iFinAppletState) {
        Intrinsics.checkParameterIsNotNull(iFinAppletState, "<set-?>");
        this.b = iFinAppletState;
    }

    public void c(boolean z) {
        this.e = z;
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void d() {
        if (this.g.getFinAppConfig().getBackgroundFetchPeriod() != 0) {
            new BackgroundFetchInitializer().a(this.g);
        }
        AbsFinAppletState finGameServiceLoadState = this.g.getC().isGame() ? new FinGameServiceLoadState(this.g) : new FinAppletServiceLoadState(this.g);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finGameServiceLoadState);
        b(getA());
        a(finGameServiceLoadState);
        finGameServiceLoadState.p();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void b(IFinAppletEventCallback finAppletEventCallback) {
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
        FinAppletDirectDownloadState finAppletDirectDownloadState = new FinAppletDirectDownloadState(this.g, finAppletEventCallback);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletDirectDownloadState);
        b(getA());
        a(finAppletDirectDownloadState);
        finAppletDirectDownloadState.p();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void c(FinApplet finApplet, IFinAppletEventCallback finAppletEventCallback) {
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
        FinAppletNormalDownloadState finAppletNormalDownloadState = new FinAppletNormalDownloadState(this.g, finApplet, finAppletEventCallback);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletNormalDownloadState);
        b(getA());
        a(finAppletNormalDownloadState);
        finAppletNormalDownloadState.p();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    /* JADX INFO: renamed from: a, reason: from getter */
    public IFinAppletState getB() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void a(boolean z) {
        this.d = z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void a(String event) {
        IFinAppletState a2;
        Intrinsics.checkParameterIsNotNull(event, "event");
        FLog.d$default("FinAppletStateManager", "transitionState event=" + event, null, 4, null);
        switch (event) {
            case "unzip_framework_start":
                a2 = new m(this.g);
                break;
            case "unzip_sub_package_start":
                a2 = new n(this.g);
                break;
            case "download_framework_start":
                a2 = new e(this.g);
                break;
            case "download_applet_start":
                a2 = new d(this.g);
                break;
            case "get_applet_info_start":
                a2 = new i(this.g);
                break;
            case "get_framework_info_start":
                a2 = new j(this.g);
                break;
            case "unzip_applet_start":
                a2 = new l(this.g);
                break;
            case "download_sub_package_start":
                a2 = new com.finogeeks.lib.applet.main.state.download.f(this.g);
                break;
            default:
                a2 = getA();
                break;
        }
        if (!Intrinsics.areEqual(getA(), a2)) {
            FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), a2);
            a(a2);
        }
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void b(FinApplet localApplet, IFinAppletEventCallback finAppletEventCallback) {
        Intrinsics.checkParameterIsNotNull(localApplet, "localApplet");
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
        FinAppletHasCacheLaunchState finAppletHasCacheLaunchState = new FinAppletHasCacheLaunchState(this.g, localApplet, finAppletEventCallback);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletHasCacheLaunchState);
        b(getA());
        a(finAppletHasCacheLaunchState);
        finAppletHasCacheLaunchState.p();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void b(JSEventListener jsEventListener, String str) {
        Intrinsics.checkParameterIsNotNull(jsEventListener, "jsEventListener");
        if (com.finogeeks.lib.applet.modules.ext.a.d(this.g.getL())) {
            return;
        }
        com.finogeeks.lib.applet.main.state.load.f fVar = new com.finogeeks.lib.applet.main.state.load.f(this.g, jsEventListener, str);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), fVar);
        b(getA());
        a(fVar);
        fVar.p();
        a(true);
        f();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void b(boolean z) {
        FinAppletPageLoadState finAppletPageLoadState = new FinAppletPageLoadState(this.g, z);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletPageLoadState);
        b(getA());
        a(finAppletPageLoadState);
        finAppletPageLoadState.p();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void a(Error error) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        FinAppletColdStartState finAppletColdStartState = new FinAppletColdStartState(this.g, error);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletColdStartState);
        b(getA());
        a(finAppletColdStartState);
        finAppletColdStartState.p();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void a(Function0<Unit> hasNewVersion) {
        Intrinsics.checkParameterIsNotNull(hasNewVersion, "hasNewVersion");
        FinAppletHotStartState finAppletHotStartState = new FinAppletHotStartState(this.g, hasNewVersion);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletHotStartState);
        b(getA());
        a(finAppletHotStartState);
        finAppletHotStartState.p();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void a(IFinAppletEventCallback finAppletEventCallback) {
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
        FinAppletCryptDownloadState finAppletCryptDownloadState = new FinAppletCryptDownloadState(this.g, finAppletEventCallback);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletCryptDownloadState);
        b(getA());
        a(finAppletCryptDownloadState);
        finAppletCryptDownloadState.p();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void a(FinApplet localApplet, IFinAppletEventCallback finAppletEventCallback) {
        Intrinsics.checkParameterIsNotNull(localApplet, "localApplet");
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
        if (this.g.getC().isForceUpdate() || u.b((CharSequence) this.g.getC().getAppRunId())) {
            return;
        }
        FinAppletCheckUpdateState finAppletCheckUpdateState = new FinAppletCheckUpdateState(this.g, localApplet, finAppletEventCallback);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletCheckUpdateState);
        b(getA());
        a(finAppletCheckUpdateState);
        finAppletCheckUpdateState.p();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void a(JSEventListener jsEventListener, String str) throws JSONException {
        Intrinsics.checkParameterIsNotNull(jsEventListener, "jsEventListener");
        if (com.finogeeks.lib.applet.modules.ext.a.d(this.g.getL())) {
            return;
        }
        g gVar = new g(this.g, jsEventListener, str);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), gVar);
        b(getA());
        a(gVar);
        gVar.p();
        d(true);
        f();
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void a(String startType, String pagePath, Integer num) {
        ComponentCallback z;
        Intrinsics.checkParameterIsNotNull(startType, "startType");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Host host = this.g;
        if (!(host instanceof ComponentHost)) {
            host = null;
        }
        ComponentHost componentHost = (ComponentHost) host;
        if (componentHost != null && (z = componentHost.getZ()) != null) {
            z.onContentLoaded();
        }
        FinAppletSuccessState finAppletSuccessState = new FinAppletSuccessState(this.g, startType, pagePath, num);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletSuccessState);
        b(getA());
        a(finAppletSuccessState);
        finAppletSuccessState.p();
        c(true);
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void a(Error error, boolean z) {
        Intrinsics.checkParameterIsNotNull(error, "error");
        if (getA() instanceof FinAppletFailureState) {
            return;
        }
        FinAppletFailureState finAppletFailureState = new FinAppletFailureState(this.g, error, z);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletFailureState);
        b(getA());
        a(finAppletFailureState);
        finAppletFailureState.p();
        c(true);
    }

    @Override // com.finogeeks.lib.applet.main.state.IFinAppletStateManager
    public void a(PageCore pageCore, Error error) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(error, "error");
        FinAppletPageFailureState finAppletPageFailureState = new FinAppletPageFailureState(getA(), pageCore, error);
        FLogUtilsKt.logAppletStatus(this.g.getAppId(), getA(), finAppletPageFailureState);
        b(getA());
        a(finAppletPageFailureState);
        finAppletPageFailureState.p();
        c(true);
    }
}
