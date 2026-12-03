package com.finogeeks.lib.applet.main.state.f;

import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.AbsFinAppletState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppletIdleState.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a extends AbsFinAppletState {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Host host) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        p();
    }
}
