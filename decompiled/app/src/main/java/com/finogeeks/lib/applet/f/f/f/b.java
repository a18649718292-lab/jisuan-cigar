package com.finogeeks.lib.applet.f.f.f;

import java.util.List;

/* JADX INFO: compiled from: AbstractFileHeader.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends o {
    private int b;
    private byte[] c;
    private com.finogeeks.lib.applet.f.f.f.r.d d;
    private long e;
    private byte[] g;
    private int j;
    private int k;
    private String l;
    private boolean m;
    private boolean o;
    private n p;
    private a q;
    private boolean r;
    private List<i> s;
    private boolean t;
    private long f = 0;
    private long h = 0;
    private long i = 0;
    private com.finogeeks.lib.applet.f.f.f.r.e n = com.finogeeks.lib.applet.f.f.f.r.e.NONE;

    public void a(com.finogeeks.lib.applet.f.f.f.r.d dVar) {
        this.d = dVar;
    }

    public void b(byte[] bArr) {
        this.c = bArr;
    }

    public void c(int i) {
        this.b = i;
    }

    public com.finogeeks.lib.applet.f.f.f.r.d d() {
        return this.d;
    }

    public long e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            return j().equals(((b) obj).j());
        }
        return false;
    }

    public byte[] f() {
        return this.g;
    }

    public com.finogeeks.lib.applet.f.f.f.r.e g() {
        return this.n;
    }

    public List<i> h() {
        return this.s;
    }

    public int i() {
        return this.k;
    }

    public String j() {
        return this.l;
    }

    public int k() {
        return this.j;
    }

    public byte[] l() {
        return this.c;
    }

    public long m() {
        return this.e;
    }

    public long n() {
        return this.i;
    }

    public int o() {
        return this.b;
    }

    public n p() {
        return this.p;
    }

    public boolean q() {
        return this.o;
    }

    public boolean r() {
        return this.t;
    }

    public boolean s() {
        return this.m;
    }

    public boolean t() {
        return this.r;
    }

    public void a(byte[] bArr) {
        this.g = bArr;
    }

    public void b(long j) {
        this.f = j;
    }

    public void c(long j) {
        this.e = j;
    }

    public void d(long j) {
        this.i = j;
    }

    public void a(long j) {
        this.h = j;
    }

    public void b(int i) {
        this.j = i;
    }

    public long c() {
        return this.h;
    }

    public void d(boolean z) {
        this.r = z;
    }

    public void a(int i) {
        this.k = i;
    }

    public a b() {
        return this.q;
    }

    public void c(boolean z) {
        this.m = z;
    }

    public void a(String str) {
        this.l = str;
    }

    public void b(boolean z) {
        this.t = z;
    }

    public void a(com.finogeeks.lib.applet.f.f.f.r.e eVar) {
        this.n = eVar;
    }

    public void a(boolean z) {
        this.o = z;
    }

    public void a(n nVar) {
        this.p = nVar;
    }

    public void a(a aVar) {
        this.q = aVar;
    }

    public void a(List<i> list) {
        this.s = list;
    }
}
