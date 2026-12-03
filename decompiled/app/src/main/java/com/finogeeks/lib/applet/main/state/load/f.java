package com.finogeeks.lib.applet.main.state.load;

import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppletServiceReadyState.kt */
/* JADX INFO: loaded from: classes.dex */
public final class f extends b {
    private final JSEventListener g;
    private final String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Host host, JSEventListener jsEventListener, String str) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(jsEventListener, "jsEventListener");
        this.g = jsEventListener;
        this.h = str;
    }

    private final void s() {
        IFinAppletLoader.a.a(i(), "on_service_ready", null, 0L, false, null, 22, null);
        b().initConfig(getB(), getE(), this.h);
        this.g.j();
        c().i();
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        s();
    }
}
