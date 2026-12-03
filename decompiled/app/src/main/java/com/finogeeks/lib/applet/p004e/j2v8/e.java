package com.finogeeks.lib.applet.p004e.j2v8;

import android.os.Handler;
import com.finogeeks.lib.applet.f.c.g0;
import com.finogeeks.lib.applet.p004e.f.k.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Runtime.kt */
/* JADX INFO: loaded from: classes.dex */
public final class e implements a {
    public e() {
        new com.finogeeks.lib.applet.p004e.h.a();
    }

    public final void a(Handler v8Executor, V8Messenger v8Messenger) {
        Intrinsics.checkParameterIsNotNull(v8Executor, "v8Executor");
        Intrinsics.checkParameterIsNotNull(v8Messenger, "v8Messenger");
    }

    public final void a(g0 socket) {
        Intrinsics.checkParameterIsNotNull(socket, "socket");
    }
}
