package com.finogeeks.lib.applet.modules.barcode;

/* JADX INFO: compiled from: Size.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements Comparable<q> {
    public final int b;
    public final int c;

    public q(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public q a() {
        return new q(this.c, this.b);
    }

    public q b(q qVar) {
        int i = this.b;
        int i2 = qVar.c;
        int i3 = i * i2;
        int i4 = qVar.b;
        int i5 = this.c;
        int i6 = i4 * i5;
        return i3 <= i6 ? new q(i4, i6 / i) : new q(i3 / i5, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        return this.b == qVar.b && this.c == qVar.c;
    }

    public int hashCode() {
        return (this.b * 31) + this.c;
    }

    public String toString() {
        return this.b + "x" + this.c;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(q qVar) {
        int i = this.c * this.b;
        int i2 = qVar.c * qVar.b;
        if (i2 < i) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }
}
