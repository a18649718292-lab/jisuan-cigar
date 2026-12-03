package com.finogeeks.lib.applet.utils;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 extends a1 {
    private float d;
    private float e;

    public h0(float f, float f2) {
        super(f, f2);
        this.d = f;
        this.e = f2;
    }

    public void a(float f) {
        this.e = f;
    }

    @Override // com.finogeeks.lib.applet.utils.a1
    public Float b() {
        return Float.valueOf(this.e);
    }

    @Override // com.finogeeks.lib.applet.utils.a1
    public Float c() {
        return Float.valueOf(this.d);
    }

    @Override // com.finogeeks.lib.applet.utils.a1
    public Float a() {
        return Float.valueOf(c().floatValue() * b().floatValue());
    }

    public void b(float f) {
        this.d = f;
    }

    public final void a(float f, float f2) {
        b(f);
        a(f2);
    }
}
