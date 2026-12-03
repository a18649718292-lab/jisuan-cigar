package com.finogeeks.lib.applet.main.state;

import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.state.result.FinAppletFailureState;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.page.PageCore;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IFinAppletStateManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0016H&J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0018\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0012\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\"H&J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0018\u0010%\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\tH&J\u0018\u0010'\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0016\u0010(\u001a\u00020\u00162\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160*H&J\u001a\u0010+\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0018\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020.2\u0006\u0010!\u001a\u00020\"H&J\u0010\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\tH&J\b\u00101\u001a\u00020\u0016H&J\u001a\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u001aH&J\u001a\u00106\u001a\u00020\u00162\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u001aH&J'\u00107\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u001a2\b\u0010:\u001a\u0004\u0018\u00010;H&¢\u0006\u0002\u0010<R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0018\u0010\u000b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\n\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\rR\u0018\u0010\u0010\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\rR\u0018\u0010\u0012\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0005\"\u0004\b\u0014\u0010\u0007¨\u0006="}, d2 = {"Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "", "currentFinAppletState", "Lcom/finogeeks/lib/applet/main/state/IFinAppletState;", "getCurrentFinAppletState", "()Lcom/finogeeks/lib/applet/main/state/IFinAppletState;", "setCurrentFinAppletState", "(Lcom/finogeeks/lib/applet/main/state/IFinAppletState;)V", "isInFailureState", "", "()Z", "isLoadEnded", "setLoadEnded", "(Z)V", "isServiceReady", "setServiceReady", "isServiceStart", "setServiceStart", "previousFinAppletState", "getPreviousFinAppletState", "setPreviousFinAppletState", "cancelCheckServiceLoad", "", "checkServiceLoadDelayed", "transitionState", "event", "", "transitionToCheckUpdateState", "localApplet", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "finAppletEventCallback", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "transitionToColdStartState", f.U, "Lcom/finogeeks/lib/applet/model/Error;", "transitionToCryptDownloadState", "transitionToDirectDownloadState", "transitionToFailureState", "alert", "transitionToHasCacheLaunchState", "transitionToHotStartState", "hasNewVersion", "Lkotlin/Function0;", "transitionToNormalDownloadState", "transitionToPageFailureState", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "transitionToPageLoadState", "isHotStart", "transitionToServiceLoadState", "transitionToServiceReadyState", "jsEventListener", "Lcom/finogeeks/lib/applet/jsbridge/JSEventListener;", "params", "transitionToServiceStartState", "transitionToSuccessState", "startType", "pagePath", "pageId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IFinAppletStateManager {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.d$a */
    /* JADX INFO: compiled from: IFinAppletStateManager.kt */
    public static final class a {
        public static boolean a(IFinAppletStateManager iFinAppletStateManager) {
            return iFinAppletStateManager.h() instanceof FinAppletFailureState;
        }
    }

    IFinAppletState a();

    void a(FinApplet finApplet, IFinAppletEventCallback iFinAppletEventCallback);

    void a(PageCore pageCore, Error error);

    void a(JSEventListener jSEventListener, String str);

    void a(IFinAppletEventCallback iFinAppletEventCallback);

    void a(Error error);

    void a(Error error, boolean z);

    void a(String str);

    void a(String str, String str2, Integer num);

    void a(Function0<Unit> function0);

    void a(boolean z);

    void b(FinApplet finApplet, IFinAppletEventCallback iFinAppletEventCallback);

    void b(JSEventListener jSEventListener, String str);

    void b(IFinAppletEventCallback iFinAppletEventCallback);

    void b(boolean z);

    boolean b();

    void c(FinApplet finApplet, IFinAppletEventCallback iFinAppletEventCallback);

    boolean c();

    void d();

    boolean e();

    void f();

    boolean g();

    IFinAppletState h();

    void i();
}
