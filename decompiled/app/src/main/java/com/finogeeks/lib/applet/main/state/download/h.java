package com.finogeeks.lib.applet.main.state.download;

import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.AbsFinAppletState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppletDownloadSubState.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends AbsFinAppletState {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Host host) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
    }
}
