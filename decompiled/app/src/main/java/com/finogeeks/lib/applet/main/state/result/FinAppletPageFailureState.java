package com.finogeeks.lib.applet.main.state.result;

import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.domain.b;
import com.finogeeks.lib.applet.main.host.ComponentHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.AbsFinAppletState;
import com.finogeeks.lib.applet.main.state.IFinAppletState;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.huawei.hms.network.embedded.g4;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletPageFailureState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/result/FinAppletPageFailureState;", "Lcom/finogeeks/lib/applet/main/state/AbsFinAppletState;", "Lcom/finogeeks/lib/applet/main/state/IFinAppletState;", "preState", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/model/Error;", f.U, "<init>", "(Lcom/finogeeks/lib/applet/main/state/IFinAppletState;Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/model/Error;)V", "", "onCreate", "()V", "onPageNotFound", "showError", "Lcom/finogeeks/lib/applet/model/Error;", "Lcom/finogeeks/lib/applet/page/PageCore;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletPageFailureState extends AbsFinAppletState {
    private final PageCore g;
    private final Error h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.b$a */
    /* JADX INFO: compiled from: FinAppletPageFailureState.kt */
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
    public FinAppletPageFailureState(IFinAppletState preState, PageCore pageCore, Error error) {
        super(pageCore.getE0());
        Intrinsics.checkParameterIsNotNull(preState, "preState");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(error, "error");
        this.g = pageCore;
        this.h = error;
    }

    private final void s() {
        if (getE().isComponent()) {
            String strA = FinHTMLWebLayout.a(this.g.getJ(), b.LEGAL, null, false, 2, null);
            Host e = getE();
            if (e == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.host.ComponentHost");
            }
            ((ComponentHost) e).getZ().onError(this.h.getErrCode(), strA);
        } else {
            this.g.getJ().setVisibility(0);
            FinHTMLWebLayout.a(this.g.getJ(), b.LEGAL, (String) null, 2, (Object) null);
        }
        this.g.b();
        this.g.getD().hide();
        this.g.m();
    }

    private final void t() {
        if (getE().isComponent()) {
            Host e = getE();
            if (e == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.host.ComponentHost");
            }
            ((ComponentHost) e).getZ().onError(this.h.getErrCode(), u.a(this.h.getTitle(), null, 1, null));
            return;
        }
        if (this.h.getErrCode() == 12017) {
            this.g.getE().a(true);
        } else {
            this.g.getE().a(false);
        }
        this.g.getE().setTitle(u.a(this.h.getTitle() + g4.k + this.h.getErrCode() + g4.l, null, 1, null));
        this.g.getE().setVisibility(0);
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        PageCore pageCore;
        super.p();
        r();
        if (Intrinsics.areEqual(this.h.getTitle(), getB().getString(R.string.fin_applet_page_not_found)) || Intrinsics.areEqual(this.h.getTitle(), u.a(getB().getString(R.string.fin_applet_page_not_found_notice), null, 1, null))) {
            s();
        } else {
            t();
        }
        getE().c(this.g.getH0());
        Page pageR = getE().r();
        if (pageR != null && (pageCore = pageR.getPageCore()) != null) {
            pageCore.setNavigationBarTitle("");
        }
        FinApplet finAppletB = i().g().b(g().getAppId(), g().getAppType());
        if (finAppletB == null || !i().b()) {
            return;
        }
        j().a(finAppletB, i().a());
        i().a(false);
    }
}
