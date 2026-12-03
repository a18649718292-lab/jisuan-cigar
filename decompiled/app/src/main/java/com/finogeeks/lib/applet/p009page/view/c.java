package com.finogeeks.lib.applet.p009page.view;

/* JADX INFO: compiled from: NavigationBarColor.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private int a;
    private int b;

    public c(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b == cVar.b;
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }

    public String toString() {
        return "NavigationBarColor(frontColor=" + this.a + ", backgroundColor=" + this.b + ")";
    }
}
