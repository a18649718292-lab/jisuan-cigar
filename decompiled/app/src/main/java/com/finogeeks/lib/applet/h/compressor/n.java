package com.finogeeks.lib.applet.h.compressor;

/* JADX INFO: compiled from: VideoProgressAve.java */
/* JADX INFO: loaded from: classes.dex */
public class n {
    private o a;
    private float b;
    private float c;
    private int d;
    private int e;
    private Float f;

    public n(o oVar) {
        this.a = oVar;
    }

    public void a(long j) {
        if (this.a == null) {
            return;
        }
        Float f = this.f;
        if (f != null) {
            j = (long) (j * f.floatValue());
        }
        float f2 = (j / 1000.0f) / (this.e - this.d);
        this.b = f2;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        this.b = f2;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.b = f2;
        this.a.a((f2 + this.c) / 2.0f);
    }

    public void b(int i) {
        this.d = i;
    }

    public void a(float f) {
        this.c = f;
        o oVar = this.a;
        if (oVar != null) {
            oVar.a((this.b + f) / 2.0f);
        }
    }

    public void a(int i) {
        this.e = i;
    }
}
