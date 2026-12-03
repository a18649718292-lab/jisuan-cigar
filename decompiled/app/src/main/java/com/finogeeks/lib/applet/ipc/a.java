package com.finogeeks.lib.applet.ipc;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AidlServerApi.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final String a;
    private final Function1<h, Object> b;

    /* JADX WARN: Multi-variable type inference failed */
    public a(String name, Function1<? super h, ? extends Object> api) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(api, "api");
        this.a = name;
        this.b = api;
    }

    public final Function1<h, Object> a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Function1<h, Object> function1 = this.b;
        return iHashCode + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        return "AidlServerApi(name=" + this.a + ", api=" + this.b + ")";
    }
}
