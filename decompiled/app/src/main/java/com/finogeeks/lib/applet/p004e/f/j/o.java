package com.finogeeks.lib.applet.p004e.f.j;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.zip.InflaterOutputStream;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: RequestBodyHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class o {
    private final k a;
    private final String b;
    private ByteArrayOutputStream c;
    private f d;

    public o(k kVar, String str) {
        this.a = kVar;
        this.b = str;
    }

    private void d() {
        if (!b()) {
            throw new IllegalStateException("No body found; has createBodySink been called?");
        }
    }

    public OutputStream a(@Nullable String str) {
        OutputStream inflaterOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if ("gzip".equals(str)) {
            inflaterOutputStream = i.a(byteArrayOutputStream);
        } else {
            inflaterOutputStream = "deflate".equals(str) ? new InflaterOutputStream(byteArrayOutputStream) : byteArrayOutputStream;
        }
        f fVar = new f(inflaterOutputStream);
        this.d = fVar;
        this.c = byteArrayOutputStream;
        return fVar;
    }

    public boolean b() {
        return this.c != null;
    }

    public void c() {
        d();
        this.a.a(this.b, this.c.size(), (int) this.d.a());
    }

    public byte[] a() {
        d();
        return this.c.toByteArray();
    }
}
