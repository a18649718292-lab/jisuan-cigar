package com.finogeeks.lib.applet.webview;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HitTestResult.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private final int a;
    private final String b;

    public a(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final int b() {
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
        return this.a == aVar.a && Intrinsics.areEqual(this.b, aVar.b);
    }

    public int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        return i + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "HitTestResult(type=" + this.a + ", extra=" + this.b + ")";
    }
}
