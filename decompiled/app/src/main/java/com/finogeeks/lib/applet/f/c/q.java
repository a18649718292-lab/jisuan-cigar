package com.finogeeks.lib.applet.f.c;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: FormBody.java */
/* JADX INFO: loaded from: classes.dex */
public final class q extends b0 {
    private static final v c = v.a("application/x-www-form-urlencoded");
    private final List<String> a;
    private final List<String> b;

    /* JADX INFO: compiled from: FormBody.java */
    public static final class a {
        private final List<String> a;
        private final List<String> b;
        private final Charset c;

        public a() {
            this(null);
        }

        public a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.a.add(t.a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.c));
            this.b.add(t.a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.c));
            return this;
        }

        public a b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.a.add(t.a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.c));
            this.b.add(t.a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.c));
            return this;
        }

        public a(Charset charset) {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = charset;
        }

        public q a() {
            return new q(this.a, this.b);
        }
    }

    q(List<String> list, List<String> list2) {
        this.a = com.finogeeks.lib.applet.f.c.i0.c.a(list);
        this.b = com.finogeeks.lib.applet.f.c.i0.c.a(list2);
    }

    @Override // com.finogeeks.lib.applet.f.c.b0
    public long a() {
        return a((com.finogeeks.lib.applet.f.d.d) null, true);
    }

    @Override // com.finogeeks.lib.applet.f.c.b0
    public v b() {
        return c;
    }

    @Override // com.finogeeks.lib.applet.f.c.b0
    public void a(com.finogeeks.lib.applet.f.d.d dVar) {
        a(dVar, false);
    }

    private long a(@Nullable com.finogeeks.lib.applet.f.d.d dVar, boolean z) {
        com.finogeeks.lib.applet.f.d.c cVarF;
        if (z) {
            cVarF = new com.finogeeks.lib.applet.f.d.c();
        } else {
            cVarF = dVar.f();
        }
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                cVarF.writeByte(38);
            }
            cVarF.b(this.a.get(i));
            cVarF.writeByte(61);
            cVarF.b(this.b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long jV = cVarF.v();
        cVarF.e();
        return jV;
    }
}
