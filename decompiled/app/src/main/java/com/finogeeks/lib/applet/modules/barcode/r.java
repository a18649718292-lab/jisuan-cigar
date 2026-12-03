package com.finogeeks.lib.applet.modules.barcode;

import android.graphics.Rect;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.ResultPoint;

/* JADX INFO: compiled from: SourceData.java */
/* JADX INFO: loaded from: classes.dex */
public class r {
    private final m a;
    private final int b;
    private Rect c;
    private int d = 1;
    private boolean e;

    public r(byte[] bArr, int i, int i2, int i3, int i4) {
        this.a = new m(bArr, i, i2);
        this.b = i4;
        if (i * i2 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i + "x" + i2 + " > " + bArr.length);
    }

    public void a(Rect rect) {
        this.c = rect;
    }

    public void a(boolean z) {
        this.e = z;
    }

    public ResultPoint a(ResultPoint resultPoint) {
        float x = (resultPoint.getX() * this.d) + this.c.left;
        float y = (resultPoint.getY() * this.d) + this.c.top;
        if (this.e) {
            x = this.a.c() - x;
        }
        return new ResultPoint(x, y);
    }

    public PlanarYUVLuminanceSource a() {
        m mVarA = this.a.a(this.b).a(this.c, this.d);
        return new PlanarYUVLuminanceSource(mVarA.a(), mVarA.c(), mVarA.b(), 0, 0, mVarA.c(), mVarA.b(), false);
    }
}
