package com.finogeeks.lib.applet.p004e.j.m;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: LightHttpBody.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: LightHttpBody.java */
    static class a extends d {
        final /* synthetic */ String a;
        final /* synthetic */ byte[] b;

        a(String str, byte[] bArr) {
            this.a = str;
            this.b = bArr;
        }

        @Override // com.finogeeks.lib.applet.p004e.j.m.d
        public int a() {
            return this.b.length;
        }

        @Override // com.finogeeks.lib.applet.p004e.j.m.d
        public String b() {
            return this.a;
        }

        @Override // com.finogeeks.lib.applet.p004e.j.m.d
        public void a(OutputStream outputStream) throws IOException {
            outputStream.write(this.b);
        }
    }

    public static d a(String str, String str2) {
        try {
            return a(str.getBytes("UTF-8"), str2);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public abstract int a();

    public abstract void a(OutputStream outputStream);

    public abstract String b();

    public static d a(byte[] bArr, String str) {
        return new a(str, bArr);
    }
}
