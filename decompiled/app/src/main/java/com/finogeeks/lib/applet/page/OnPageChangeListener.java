package com.finogeeks.lib.applet.page;

import android.view.View;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.AbsEventRecorder;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.umeng.analytics.pro.bt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: OnPageChangeListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JY\u0010\u0012\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/page/OnPageChangeListener;", "Landroid/view/View$OnLayoutChangeListener;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Landroid/view/View;", bt.aC, "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "Lcom/finogeeks/lib/applet/page/PageCore;", "one", "another", "", "isSamePage", "(Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/page/PageCore;)Z", "page", "onPageHide", "(Lcom/finogeeks/lib/applet/page/PageCore;)V", "onPageShow", "currentPageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class OnPageChangeListener implements View.OnLayoutChangeListener {
    private PageCore a;
    private final Host b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.e$a */
    /* JADX INFO: compiled from: OnPageChangeListener.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public OnPageChangeListener(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
    }

    private final boolean a(PageCore pageCore, PageCore pageCore2) {
        return ((pageCore == null && pageCore2 == null) || pageCore == null || pageCore2 == null || !Intrinsics.areEqual(pageCore.getH0(), pageCore2.getH0()) || pageCore.getPageWebView().getViewId() != pageCore2.getPageWebView().getViewId()) ? false : true;
    }

    private final void b(PageCore pageCore) {
        int viewId = pageCore.getPageWebView().getViewId();
        String h0 = pageCore.getH0();
        FLog.d$default("OnPageChangeListener", "onPageShow pageId : " + viewId + " & pagePath : " + h0, null, 4, null);
        pageCore.q();
        FinAppInfo c = this.b.getC();
        AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
        String appId = c.getAppId();
        if (appId == null) {
            appId = "";
        }
        IEventRecorder.a.a(eventRecorder, appId, c.getAppVersion(), c.getSequence(), c.isGrayVersion(), c.getFrameworkVersion(), c.getGroupId(), this.b.x().getApiServer(), String.valueOf(viewId), u.m(u.l(h0)), System.currentTimeMillis(), c.getFrom(), (IEventRecorder.c) null, 2048, (Object) null);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        f b = this.b.getB();
        Page pageG = b != null ? b.g() : null;
        PageCore pageCore = pageG != null ? pageG.getPageCore() : null;
        if (pageCore == null) {
            FLog.d$default("OnPageChangeListener", "onLayoutChange pageCore is null", null, 4, null);
            return;
        }
        FLog.d$default("OnPageChangeListener", "onLayoutChange pageCore pageId : " + pageCore.getPageWebView().getViewId() + " & pagePath : " + pageCore.getH0(), null, 4, null);
        if (a(this.a, pageCore)) {
            FLog.d$default("OnPageChangeListener", "onLayoutChange isSamePage", null, 4, null);
            return;
        }
        l lVar = new l(null, null, 3, null);
        PageCore pageCore2 = this.a;
        if (pageCore2 != null) {
            pageCore2.setCloseType(pageCore.getI0());
            lVar.b(pageCore2.getG0().b(pageCore2.getH0()));
            lVar.a(pageCore2.getH0());
            a(pageCore2);
        }
        this.a = pageCore;
        Page g0 = pageCore != null ? pageCore.getG0() : null;
        if (g0 != null) {
            g0.setReferrer$finapplet_release(lVar);
        }
        b(pageCore);
    }

    private final void a(PageCore pageCore) {
        int viewId = pageCore.getPageWebView().getViewId();
        String h0 = pageCore.getH0();
        FLog.d$default("OnPageChangeListener", "onPageHide pageId : " + viewId + " & pagePath : " + h0, null, 4, null);
        pageCore.l();
        FinAppInfo c = this.b.getC();
        long jCurrentTimeMillis = System.currentTimeMillis() - pageCore.getW();
        AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
        String appId = c.getAppId();
        if (appId == null) {
            appId = "";
        }
        IEventRecorder.a.a(eventRecorder, appId, c.getAppVersion(), c.getSequence(), c.isGrayVersion(), c.getFrameworkVersion(), c.getGroupId(), this.b.x().getApiServer(), String.valueOf(viewId), u.m(u.l(h0)), System.currentTimeMillis(), jCurrentTimeMillis, c.getFrom(), (IEventRecorder.c) null, 4096, (Object) null);
    }
}
