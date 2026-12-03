package com.finogeeks.lib.applet.main.queue;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppletApiEvent.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private final String a;
    private final String b;
    private final boolean c;
    private final boolean d;
    private final FinAppletApiEventHandler e;

    public b(String name, String key, boolean z, boolean z2, FinAppletApiEventHandler handler) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        this.a = name;
        this.b = key;
        this.c = z;
        this.d = z2;
        this.e = handler;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final FinAppletApiEventHandler.a c() {
        return this.e.a(this);
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.a, bVar.a) && Intrinsics.areEqual(this.b, bVar.b) && this.c == bVar.c && this.d == bVar.d && Intrinsics.areEqual(this.e, bVar.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.c;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode2 + r2) * 31;
        boolean z2 = this.d;
        int i2 = (i + (z2 ? 1 : z2)) * 31;
        FinAppletApiEventHandler finAppletApiEventHandler = this.e;
        return i2 + (finAppletApiEventHandler != null ? finAppletApiEventHandler.hashCode() : 0);
    }

    public String toString() {
        return "FinAppletApiEvent(name=" + this.a + ", key=" + this.b + ", isKeyEvent=" + this.c + ", isDiscardedWhenBusy=" + this.d + ", handler=" + this.e + ")";
    }
}
