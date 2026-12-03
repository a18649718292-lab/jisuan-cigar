package com.huawei.hms.network.embedded;

import com.finogeeks.lib.applet.client.FinAppConfig;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class mb extends hb {
    public final MessageDigest b;
    public final Mac c;

    public mb(zb zbVar, eb ebVar, String str) {
        super(zbVar);
        try {
            Mac mac = Mac.getInstance(str);
            this.c = mac;
            mac.init(new SecretKeySpec(ebVar.m(), str));
            this.b = null;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public mb(zb zbVar, String str) {
        super(zbVar);
        try {
            this.b = MessageDigest.getInstance(str);
            this.c = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public static mb a(zb zbVar) {
        return new mb(zbVar, FinAppConfig.ENCRYPTION_TYPE_MD5);
    }

    public static mb a(zb zbVar, eb ebVar) {
        return new mb(zbVar, ebVar, "HmacSHA1");
    }

    public static mb b(zb zbVar) {
        return new mb(zbVar, "SHA-1");
    }

    public static mb b(zb zbVar, eb ebVar) {
        return new mb(zbVar, ebVar, "HmacSHA256");
    }

    public static mb c(zb zbVar) {
        return new mb(zbVar, "SHA-256");
    }

    public final eb c() {
        MessageDigest messageDigest = this.b;
        return eb.e(messageDigest != null ? messageDigest.digest() : this.c.doFinal());
    }

    @Override // com.huawei.hms.network.embedded.hb, com.huawei.hms.network.embedded.zb
    public long read(bb bbVar, long j) throws IOException {
        long j2 = super.read(bbVar, j);
        if (j2 != -1) {
            long j3 = bbVar.b;
            long j4 = j3 - j2;
            vb vbVar = bbVar.a;
            while (j3 > j4) {
                vbVar = vbVar.g;
                j3 -= (long) (vbVar.c - vbVar.b);
            }
            while (j3 < bbVar.b) {
                int i = (int) ((((long) vbVar.b) + j4) - j3);
                MessageDigest messageDigest = this.b;
                if (messageDigest != null) {
                    messageDigest.update(vbVar.a, i, vbVar.c - i);
                } else {
                    this.c.update(vbVar.a, i, vbVar.c - i);
                }
                j4 = ((long) (vbVar.c - vbVar.b)) + j3;
                vbVar = vbVar.f;
                j3 = j4;
            }
        }
        return j2;
    }
}
