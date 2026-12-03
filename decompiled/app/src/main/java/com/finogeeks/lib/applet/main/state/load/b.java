package com.finogeeks.lib.applet.main.state.load;

import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.AbsFinAppletState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppletLoadState.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends AbsFinAppletState {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Host host) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
    }
}
