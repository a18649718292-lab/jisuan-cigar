package com.finogeeks.lib.applet.rest.request;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.huawei.hms.network.embedded.g4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinRequest.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a<T> {
    private final String a;
    private final a0 b;
    private final FinCallback<T> c;

    public a(String key, a0 request, FinCallback<T> finCallback) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(request, "request");
        this.a = key;
        this.b = request;
        this.c = finCallback;
    }

    public final FinCallback<T> a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final a0 c() {
        return this.b;
    }

    public String toString() {
        return "FinRequest(key='" + this.a + "', request=" + this.b + ", callback=" + this.c + g4.l;
    }
}
