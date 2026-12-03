package com.finogeeks.lib.applet.p004e.j2v8;

import com.finogeeks.lib.applet.p004e.f.i.d;
import com.finogeeks.lib.applet.p004e.h.b.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Mappers.kt */
/* JADX INFO: loaded from: classes.dex */
public final class j implements d {

    @a
    public final String breakpointId;

    public j(i request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        this.breakpointId = "1:" + request.lineNumber + ':' + request.columnNumber + ':' + request.a();
    }
}
