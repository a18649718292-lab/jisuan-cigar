package com.umeng.analytics.pro;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: TSerializer.java */
/* JADX INFO: loaded from: classes2.dex */
public class cq {
    private final ByteArrayOutputStream a;
    private final ds b;
    private dg c;

    public cq() {
        this(new da.a());
    }

    public cq(di diVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.a = byteArrayOutputStream;
        ds dsVar = new ds(byteArrayOutputStream);
        this.b = dsVar;
        this.c = diVar.a(dsVar);
    }

    public byte[] a(ch chVar) throws cn {
        this.a.reset();
        chVar.write(this.c);
        return this.a.toByteArray();
    }

    public String a(ch chVar, String str) throws cn {
        try {
            return new String(a(chVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new cn("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }

    public String b(ch chVar) throws cn {
        return new String(a(chVar));
    }
}
