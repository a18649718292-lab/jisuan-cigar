package com.umeng.analytics.pro;

/* JADX INFO: compiled from: TMessage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class de {
    public final String a;
    public final byte b;
    public final int c;

    public de() {
        this("", (byte) 0, 0);
    }

    public de(String str, byte b, int i) {
        this.a = str;
        this.b = b;
        this.c = i;
    }

    public String toString() {
        return "<TMessage name:'" + this.a + "' type: " + ((int) this.b) + " seqid:" + this.c + ">";
    }

    public boolean equals(Object obj) {
        if (obj instanceof de) {
            return a((de) obj);
        }
        return false;
    }

    public boolean a(de deVar) {
        return this.a.equals(deVar.a) && this.b == deVar.b && this.c == deVar.c;
    }
}
