package com.finogeeks.mop.externallib.altbeacon.bluetooth;

/* JADX INFO: compiled from: Pdu.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private byte a;
    private int b;
    private int c;
    private int d;

    public static d a(byte[] bArr, int i) {
        int i2;
        if (bArr.length - i >= 2 && (i2 = bArr[i]) > 0) {
            byte b = bArr[i + 1];
            int i3 = i + 2;
            if (i3 < bArr.length) {
                d dVar = new d();
                int i4 = i + i2;
                dVar.d = i4;
                if (i4 >= bArr.length) {
                    dVar.d = bArr.length - 1;
                }
                dVar.a = b;
                dVar.b = i2;
                dVar.c = i3;
                return dVar;
            }
        }
        return null;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public byte d() {
        return this.a;
    }

    public int a() {
        return this.b;
    }
}
