package com.finogeeks.lib.applet.modules.barcode;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.Reader;
import com.google.zxing.common.HybridBinarizer;

/* JADX INFO: compiled from: InvertedDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends e {
    public k(Reader reader) {
        super(reader);
    }

    @Override // com.finogeeks.lib.applet.modules.barcode.e
    protected BinaryBitmap b(LuminanceSource luminanceSource) {
        return new BinaryBitmap(new HybridBinarizer(luminanceSource.invert()));
    }
}
