package com.finogeeks.lib.applet.main.state.start;

import com.finogeeks.lib.applet.i.favorite.AppletFavoriteManager;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import com.finogeeks.lib.applet.main.state.AbsFinAppletState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppletStartState.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends AbsFinAppletState {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Host host) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        IFinAppletLoader.a.a(getE().u(), "start", null, g().getStartTime(), false, null, 18, null);
    }

    public final void s() {
        IFinAppletLoader.a.a(i(), "launch_applet_start", null, g().getLaunchTime(), false, null, 26, null);
        IFinAppletLoader.a.a(i(), "launch_applet_done", null, 0L, false, null, 30, null);
        AppletFavoriteManager.c.a().a(getE());
    }
}
