package com.finogeeks.lib.applet.f.d;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: Segment.java */
/* JADX INFO: loaded from: classes.dex */
final class q {
    final byte[] a;
    int b;
    int c;
    boolean d;
    boolean e;
    q f;
    q g;

    q() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public q a(q qVar) {
        qVar.g = this;
        qVar.f = this.f;
        this.f.g = qVar;
        this.f = qVar;
        return qVar;
    }

    @Nullable
    public q b() {
        q qVar = this.f;
        q qVar2 = qVar != this ? qVar : null;
        q qVar3 = this.g;
        qVar3.f = qVar;
        this.f.g = qVar3;
        this.f = null;
        this.g = null;
        return qVar2;
    }

    q c() {
        this.d = true;
        return new q(this.a, this.b, this.c, true, false);
    }

    q d() {
        return new q((byte[]) this.a.clone(), this.b, this.c, false, true);
    }

    q(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public q a(int i) {
        q qVarA;
        if (i > 0 && i <= this.c - this.b) {
            if (i >= 1024) {
                qVarA = c();
            } else {
                qVarA = r.a();
                System.arraycopy(this.a, this.b, qVarA.a, 0, i);
            }
            qVarA.c = qVarA.b + i;
            this.b += i;
            this.g.a(qVarA);
            return qVarA;
        }
        throw new IllegalArgumentException();
    }

    public void a() {
        q qVar = this.g;
        if (qVar != this) {
            if (qVar.e) {
                int i = this.c - this.b;
                if (i > (8192 - qVar.c) + (qVar.d ? 0 : qVar.b)) {
                    return;
                }
                a(qVar, i);
                b();
                r.a(this);
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    public void a(q qVar, int i) {
        if (qVar.e) {
            int i2 = qVar.c;
            int i3 = i2 + i;
            if (i3 > 8192) {
                if (!qVar.d) {
                    int i4 = qVar.b;
                    if (i3 - i4 <= 8192) {
                        byte[] bArr = qVar.a;
                        System.arraycopy(bArr, i4, bArr, 0, i2 - i4);
                        qVar.c -= qVar.b;
                        qVar.b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.a, this.b, qVar.a, qVar.c, i);
            qVar.c += i;
            this.b += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
