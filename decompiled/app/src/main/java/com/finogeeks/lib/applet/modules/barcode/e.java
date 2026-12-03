package com.finogeeks.lib.applet.modules.barcode;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.HybridBinarizer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Decoder.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements ResultPointCallback {
    private final Reader a;
    private final List<ResultPoint> b = new ArrayList();

    public e(Reader reader) {
        this.a = reader;
    }

    public Result a(LuminanceSource luminanceSource) {
        return a(b(luminanceSource));
    }

    protected Reader b() {
        return this.a;
    }

    @Override // com.google.zxing.ResultPointCallback
    public void foundPossibleResultPoint(ResultPoint resultPoint) {
        this.b.add(resultPoint);
    }

    protected Result a(BinaryBitmap binaryBitmap) {
        this.b.clear();
        try {
            Reader reader = this.a;
            return reader instanceof MultiFormatReader ? ((MultiFormatReader) reader).decodeWithState(binaryBitmap) : reader.decode(binaryBitmap);
        } catch (Exception unused) {
            return null;
        } finally {
            this.a.reset();
        }
    }

    protected BinaryBitmap b(LuminanceSource luminanceSource) {
        return new BinaryBitmap(new HybridBinarizer(luminanceSource));
    }

    public List<ResultPoint> a() {
        return new ArrayList(this.b);
    }
}
