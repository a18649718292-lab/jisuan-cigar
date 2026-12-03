package com.finogeeks.lib.applet.main.state.result;

import android.app.Activity;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import com.finogeeks.lib.applet.main.state.AbsFinAppletState;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.report.AbsEventRecorder;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletSuccessState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0012B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/result/FinAppletSuccessState;", "Lcom/finogeeks/lib/applet/main/state/AbsFinAppletState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "startType", "pagePath", "", "pageId", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "", "appletOpenCallback", "()V", "onCreate", "recordAppletStartEvent", "Ljava/lang/Integer;", "Ljava/lang/String;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletSuccessState extends AbsFinAppletState {
    private final String g;
    private final String h;
    private final Integer i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.c$a */
    /* JADX INFO: compiled from: FinAppletSuccessState.kt */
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletSuccessState(Host host, String startType, String pagePath, Integer num) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(startType, "startType");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        this.g = startType;
        this.h = pagePath;
        this.i = num;
    }

    private final void s() {
        if (!Intrinsics.areEqual(this.g, EventKt.APPLET_START_TYPE_COLD)) {
            getE().e(true);
            return;
        }
        FinAppProcessClient.AppletOpenCallback appletOpenCallback = FinAppProcessClient.INSTANCE.getAppletOpenCallback();
        if (appletOpenCallback != null) {
            Activity b = getB();
            String appId = g().getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
            appletOpenCallback.onAppletOpen(b, appId, g());
        }
    }

    private final void t() {
        String strA = getE().a(getE().D().getPagePath());
        AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
        String appId = g().getAppId();
        if (appId == null) {
            appId = "";
        }
        IEventRecorder.a.a(eventRecorder, appId, g().getAppVersion(), g().getSequence(), g().isGrayVersion(), g().getFrameworkVersion(), g().getGroupId(), g().getFinStoreConfig().getApiServer(), k().getAppLaunchDuration(), "", System.currentTimeMillis(), this.g, strA, g().getFrom(), null, 8192, null);
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        k().onAppLaunchEnd(Intrinsics.areEqual(this.g, EventKt.APPLET_START_TYPE_COLD), this.h, this.i);
        IFinAppletLoader.a.a(i(), "success", null, 0L, false, null, 22, null);
        s();
        t();
        FinAppProcessClient.AppletLoadingCallback appletLoadingCallback = FinAppProcessClient.INSTANCE.getAppletLoadingCallback();
        if (appletLoadingCallback == null || !appletLoadingCallback.shouldShowCustomContent(g())) {
            r();
        } else if ((getE() instanceof AppHost) && ((AppHost) getE()).getD0()) {
            r();
        }
        FinApplet finAppletB = i().g().b(g().getAppId(), g().getAppType());
        if (finAppletB != null) {
            if (i().b()) {
                j().a(finAppletB, i().a());
                i().a(false);
            } else {
                getE().d(false);
                getE().j();
            }
        }
    }
}
