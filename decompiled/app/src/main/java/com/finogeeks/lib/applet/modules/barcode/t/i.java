package com.finogeeks.lib.applet.modules.barcode.t;

import android.graphics.Rect;
import com.finogeeks.lib.applet.modules.barcode.q;

/* JADX INFO: compiled from: CenterCropStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends l {
    @Override // com.finogeeks.lib.applet.modules.barcode.t.l
    protected float a(q qVar, q qVar2) {
        if (qVar.b <= 0 || qVar.c <= 0) {
            return 0.0f;
        }
        q qVarB = qVar.b(qVar2);
        float fPow = (qVarB.b * 1.0f) / qVar.b;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((qVarB.b * 1.0f) / qVar2.b) + ((qVarB.c * 1.0f) / qVar2.c);
        return fPow * ((1.0f / f) / f);
    }

    @Override // com.finogeeks.lib.applet.modules.barcode.t.l
    public Rect b(q qVar, q qVar2) {
        q qVarB = qVar.b(qVar2);
        int i = qVarB.b;
        int i2 = (i - qVar2.b) / 2;
        int i3 = qVarB.c;
        int i4 = (i3 - qVar2.c) / 2;
        return new Rect(-i2, -i4, i - i2, i3 - i4);
    }
}
