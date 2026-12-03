package com.finogeeks.lib.applet.modules.barcode;

import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;

/* JADX INFO: compiled from: DecoderResultPointCallback.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements ResultPointCallback {
    private e a;

    public void a(e eVar) {
        this.a = eVar;
    }

    @Override // com.google.zxing.ResultPointCallback
    public void foundPossibleResultPoint(ResultPoint resultPoint) {
        e eVar = this.a;
        if (eVar != null) {
            eVar.foundPossibleResultPoint(resultPoint);
        }
    }
}
