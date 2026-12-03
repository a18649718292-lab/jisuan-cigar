package com.finogeeks.lib.applet.externallib.subscaleview.decoder;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: CompatDecoderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> implements b<T> {
    private final Class<? extends T> a;
    private final Bitmap.Config b;

    public a(Class<? extends T> cls) {
        this(cls, null);
    }

    @Override // com.finogeeks.lib.applet.externallib.subscaleview.decoder.b
    public T a() {
        return this.b == null ? this.a.newInstance() : this.a.getConstructor(Bitmap.Config.class).newInstance(this.b);
    }

    public a(Class<? extends T> cls, Bitmap.Config config) {
        this.a = cls;
        this.b = config;
    }
}
