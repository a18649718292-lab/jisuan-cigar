package com.finogeeks.lib.applet.f.f.b.f;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: MacBasedPRF.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements d {
    private Mac a;
    private int b;
    private String c;

    public a(String str) {
        this.c = str;
        try {
            Mac mac = Mac.getInstance(str);
            this.a = mac;
            this.b = mac.getMacLength();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.finogeeks.lib.applet.f.f.b.f.d
    public byte[] a(byte[] bArr) {
        return this.a.doFinal(bArr);
    }

    public byte[] b() {
        return this.a.doFinal();
    }

    @Override // com.finogeeks.lib.applet.f.f.b.f.d
    public int a() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.f.f.b.f.d
    public void b(byte[] bArr) {
        try {
            this.a.init(new SecretKeySpec(bArr, this.c));
        } catch (InvalidKeyException e) {
            throw new RuntimeException(e);
        }
    }

    public void a(byte[] bArr, int i, int i2) {
        try {
            this.a.update(bArr, i, i2);
        } catch (IllegalStateException e) {
            throw new RuntimeException(e);
        }
    }
}
