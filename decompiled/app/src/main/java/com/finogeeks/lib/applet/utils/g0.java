package com.finogeeks.lib.applet.utils;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends z0 {
    private int e;
    private int f;

    public g0(int i, int i2) {
        super(i, i2);
        this.e = i;
        this.f = i2;
    }

    public void a(int i) {
        this.f = i;
    }

    @Override // com.finogeeks.lib.applet.utils.z0
    public Integer b() {
        return Integer.valueOf(this.f);
    }

    @Override // com.finogeeks.lib.applet.utils.z0
    public Integer c() {
        return Integer.valueOf(this.e);
    }

    @Override // com.finogeeks.lib.applet.utils.z0
    public boolean d() {
        return c().intValue() == 0 || b().intValue() == 0;
    }

    @Override // com.finogeeks.lib.applet.utils.z0
    public Integer a() {
        return Integer.valueOf(c().intValue() * b().intValue());
    }

    public void b(int i) {
        this.e = i;
    }

    public final void a(int i, int i2) {
        b(i);
        a(i2);
    }
}
