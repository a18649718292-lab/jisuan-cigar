package com.finogeeks.lib.applet.f.f.f;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ZipModel.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements Cloneable {
    private List<k> b = new ArrayList();
    private d c;
    private g d;
    private l e;
    private m f;
    private boolean g;
    private long h;
    private File i;
    private boolean j;

    public p() {
        new ArrayList();
        new c();
        this.c = new d();
        this.d = new g();
        this.e = new l();
        this.f = new m();
        this.j = false;
        this.h = -1L;
    }

    public void a(d dVar) {
        this.c = dVar;
    }

    public void b(boolean z) {
        this.j = z;
    }

    public Object clone() {
        return super.clone();
    }

    public d e() {
        return this.c;
    }

    public g f() {
        return this.d;
    }

    public List<k> g() {
        return this.b;
    }

    public long h() {
        return this.h;
    }

    public l i() {
        return this.e;
    }

    public m j() {
        return this.f;
    }

    public File k() {
        return this.i;
    }

    public boolean l() {
        return this.g;
    }

    public boolean m() {
        return this.j;
    }

    public void a(g gVar) {
        this.d = gVar;
    }

    public void a(boolean z) {
        this.g = z;
    }

    public void a(File file) {
        this.i = file;
    }

    public void a(l lVar) {
        this.e = lVar;
    }

    public void a(m mVar) {
        this.f = mVar;
    }

    public void a(long j) {
        this.h = j;
    }
}
