package com.finogeeks.lib.applet.modules.barcode;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.Reader;
import com.google.zxing.common.HybridBinarizer;

/* JADX INFO: compiled from: MixedDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends e {
    private boolean c;

    public l(Reader reader) {
        super(reader);
        this.c = true;
    }

    @Override // com.finogeeks.lib.applet.modules.barcode.e
    protected BinaryBitmap b(LuminanceSource luminanceSource) {
        if (this.c) {
            this.c = false;
            return new BinaryBitmap(new HybridBinarizer(luminanceSource.invert()));
        }
        this.c = true;
        return new BinaryBitmap(new HybridBinarizer(luminanceSource));
    }
}
