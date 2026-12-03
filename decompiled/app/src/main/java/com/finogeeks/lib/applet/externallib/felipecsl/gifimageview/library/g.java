package com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: SimpleBitmapProvider.java */
/* JADX INFO: loaded from: classes.dex */
final class g implements b.a {
    g() {
    }

    @Override // com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.b.a
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.b.a
    public int[] b(int i) {
        return new int[i];
    }

    @Override // com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.b.a
    public byte[] a(int i) {
        return new byte[i];
    }
}
