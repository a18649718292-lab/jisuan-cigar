package com.finogeeks.lib.applet.camera.surface.e;

import com.finogeeks.lib.applet.utils.z0;

/* JADX INFO: compiled from: MutableSize.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private int a;
    private int b;

    public a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b;
    }

    public final void b(int i) {
        this.a = i;
    }

    public final int c() {
        return this.a;
    }

    public final boolean d() {
        return this.a * this.b == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b;
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }

    public String toString() {
        return "MutableSize(width=" + this.a + ", height=" + this.b + ")";
    }

    public final void a(int i) {
        this.b = i;
    }

    public final z0 b() {
        return new z0(this.a, this.b);
    }
}
