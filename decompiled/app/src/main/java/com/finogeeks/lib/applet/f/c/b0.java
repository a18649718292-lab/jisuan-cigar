package com.finogeeks.lib.applet.f.c;

import java.io.File;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: RequestBody.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {

    /* JADX INFO: compiled from: RequestBody.java */
    static class a extends b0 {
        final /* synthetic */ v a;
        final /* synthetic */ com.finogeeks.lib.applet.f.d.f b;

        a(v vVar, com.finogeeks.lib.applet.f.d.f fVar) {
            this.a = vVar;
            this.b = fVar;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public long a() {
            return this.b.e();
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        @Nullable
        public v b() {
            return this.a;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public void a(com.finogeeks.lib.applet.f.d.d dVar) {
            dVar.a(this.b);
        }
    }

    /* JADX INFO: compiled from: RequestBody.java */
    static class b extends b0 {
        final /* synthetic */ v a;
        final /* synthetic */ int b;
        final /* synthetic */ byte[] c;
        final /* synthetic */ int d;

        b(v vVar, int i, byte[] bArr, int i2) {
            this.a = vVar;
            this.b = i;
            this.c = bArr;
            this.d = i2;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public long a() {
            return this.b;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        @Nullable
        public v b() {
            return this.a;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public void a(com.finogeeks.lib.applet.f.d.d dVar) {
            dVar.write(this.c, this.d, this.b);
        }
    }

    /* JADX INFO: compiled from: RequestBody.java */
    static class c extends b0 {
        final /* synthetic */ v a;
        final /* synthetic */ File b;

        c(v vVar, File file) {
            this.a = vVar;
            this.b = file;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public long a() {
            return this.b.length();
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        @Nullable
        public v b() {
            return this.a;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public void a(com.finogeeks.lib.applet.f.d.d dVar) {
            com.finogeeks.lib.applet.f.d.u uVarB = null;
            try {
                uVarB = com.finogeeks.lib.applet.f.d.n.b(this.b);
                dVar.a(uVarB);
            } finally {
                com.finogeeks.lib.applet.f.c.i0.c.a(uVarB);
            }
        }
    }

    public static b0 a(@Nullable v vVar, String str) {
        Charset charsetA = com.finogeeks.lib.applet.f.c.i0.c.i;
        if (vVar != null && (charsetA = vVar.a()) == null) {
            charsetA = com.finogeeks.lib.applet.f.c.i0.c.i;
            vVar = v.b(vVar + "; charset=utf-8");
        }
        return a(vVar, str.getBytes(charsetA));
    }

    public long a() {
        return -1L;
    }

    public abstract void a(com.finogeeks.lib.applet.f.d.d dVar);

    @Nullable
    public abstract v b();

    public static b0 a(@Nullable v vVar, com.finogeeks.lib.applet.f.d.f fVar) {
        return new a(vVar, fVar);
    }

    public static b0 a(@Nullable v vVar, byte[] bArr) {
        return a(vVar, bArr, 0, bArr.length);
    }

    public static b0 a(@Nullable v vVar, byte[] bArr, int i, int i2) {
        if (bArr != null) {
            com.finogeeks.lib.applet.f.c.i0.c.a(bArr.length, i, i2);
            return new b(vVar, i2, bArr, i);
        }
        throw new NullPointerException("content == null");
    }

    public static b0 a(@Nullable v vVar, File file) {
        if (file != null) {
            return new c(vVar, file);
        }
        throw new NullPointerException("content == null");
    }
}
