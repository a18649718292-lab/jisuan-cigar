package com.finogeeks.lib.applet.f.f.f;

/* JADX INFO: compiled from: ZipParameters.java */
/* JADX INFO: loaded from: classes.dex */
public class q {
    private com.finogeeks.lib.applet.f.f.f.r.d a;
    private com.finogeeks.lib.applet.f.f.f.r.c b;
    private boolean c;
    private com.finogeeks.lib.applet.f.f.f.r.e d;
    private boolean e;
    private boolean f;
    private com.finogeeks.lib.applet.f.f.f.r.a g;
    private com.finogeeks.lib.applet.f.f.f.r.b h;
    private boolean i;
    private long j;
    private String k;
    private String l;
    private long m;
    private long n;
    private boolean o;
    private boolean p;
    private String q;
    private String r;
    private a s;
    private h t;
    private boolean u;

    /* JADX INFO: compiled from: ZipParameters.java */
    public enum a {
        INCLUDE_LINK_ONLY,
        INCLUDE_LINKED_FILE_ONLY,
        INCLUDE_LINK_AND_LINKED_FILE
    }

    public q() {
        this.a = com.finogeeks.lib.applet.f.f.f.r.d.DEFLATE;
        this.b = com.finogeeks.lib.applet.f.f.f.r.c.NORMAL;
        this.c = false;
        this.d = com.finogeeks.lib.applet.f.f.f.r.e.NONE;
        this.e = true;
        this.f = true;
        this.g = com.finogeeks.lib.applet.f.f.f.r.a.KEY_STRENGTH_256;
        this.h = com.finogeeks.lib.applet.f.f.f.r.b.TWO;
        this.i = true;
        this.m = System.currentTimeMillis();
        this.n = -1L;
        this.o = true;
        this.p = true;
        this.s = a.INCLUDE_LINKED_FILE_ONLY;
    }

    public void a(com.finogeeks.lib.applet.f.f.f.r.d dVar) {
        this.a = dVar;
    }

    public com.finogeeks.lib.applet.f.f.f.r.b b() {
        return this.h;
    }

    public com.finogeeks.lib.applet.f.f.f.r.c c() {
        return this.b;
    }

    public Object clone() {
        return super.clone();
    }

    public com.finogeeks.lib.applet.f.f.f.r.d d() {
        return this.a;
    }

    public String e() {
        return this.k;
    }

    public com.finogeeks.lib.applet.f.f.f.r.e f() {
        return this.d;
    }

    public long g() {
        return this.j;
    }

    public long h() {
        return this.n;
    }

    public h i() {
        return this.t;
    }

    public String j() {
        return this.r;
    }

    public String k() {
        return this.l;
    }

    public long l() {
        return this.m;
    }

    public String m() {
        return this.q;
    }

    public a n() {
        return this.s;
    }

    public boolean o() {
        return this.c;
    }

    public boolean p() {
        return this.i;
    }

    public boolean q() {
        return this.p;
    }

    public boolean r() {
        return this.e;
    }

    public boolean s() {
        return this.f;
    }

    public boolean t() {
        return this.u;
    }

    public boolean u() {
        return this.o;
    }

    public void a(boolean z) {
        this.c = z;
    }

    public void b(long j) {
        this.n = j;
    }

    public void c(long j) {
        if (j <= 0) {
            return;
        }
        this.m = j;
    }

    public void a(com.finogeeks.lib.applet.f.f.f.r.e eVar) {
        this.d = eVar;
    }

    public void b(boolean z) {
        this.o = z;
    }

    public void a(com.finogeeks.lib.applet.f.f.f.r.c cVar) {
        this.b = cVar;
    }

    public com.finogeeks.lib.applet.f.f.f.r.a a() {
        return this.g;
    }

    public void a(long j) {
        this.j = j;
    }

    public void a(String str) {
        this.l = str;
    }

    public q(q qVar) {
        this.a = com.finogeeks.lib.applet.f.f.f.r.d.DEFLATE;
        this.b = com.finogeeks.lib.applet.f.f.f.r.c.NORMAL;
        this.c = false;
        this.d = com.finogeeks.lib.applet.f.f.f.r.e.NONE;
        this.e = true;
        this.f = true;
        this.g = com.finogeeks.lib.applet.f.f.f.r.a.KEY_STRENGTH_256;
        this.h = com.finogeeks.lib.applet.f.f.f.r.b.TWO;
        this.i = true;
        this.m = System.currentTimeMillis();
        this.n = -1L;
        this.o = true;
        this.p = true;
        this.s = a.INCLUDE_LINKED_FILE_ONLY;
        this.a = qVar.d();
        this.b = qVar.c();
        this.c = qVar.o();
        this.d = qVar.f();
        this.e = qVar.r();
        this.f = qVar.s();
        this.g = qVar.a();
        this.h = qVar.b();
        this.i = qVar.p();
        this.j = qVar.g();
        this.k = qVar.e();
        this.l = qVar.k();
        this.m = qVar.l();
        this.n = qVar.h();
        this.o = qVar.u();
        this.p = qVar.q();
        this.q = qVar.m();
        this.r = qVar.j();
        this.s = qVar.n();
        this.t = qVar.i();
        this.u = qVar.t();
    }
}
