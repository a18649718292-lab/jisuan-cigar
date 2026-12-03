package com.finogeeks.lib.applet.modules.barcode;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import com.google.zxing.DecodeHintType;
import com.google.zxing.ResultPoint;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BarcodeView extends c {
    private b B;
    private com.finogeeks.lib.applet.modules.barcode.a C;
    private h D;
    private f E;
    private Handler F;
    private final Handler.Callback G;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1004) {
                com.finogeeks.lib.applet.modules.barcode.b bVar = (com.finogeeks.lib.applet.modules.barcode.b) message.obj;
                if (bVar != null && BarcodeView.this.C != null && BarcodeView.this.B != b.NONE) {
                    BarcodeView.this.C.a(bVar);
                    if (BarcodeView.this.B == b.SINGLE) {
                        BarcodeView.this.k();
                    }
                }
                return true;
            }
            if (i == 1003) {
                return true;
            }
            if (i != 1005) {
                return false;
            }
            List<ResultPoint> list = (List) message.obj;
            if (BarcodeView.this.C != null && BarcodeView.this.B != b.NONE) {
                BarcodeView.this.C.a(list);
            }
            return true;
        }
    }

    private enum b {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    public BarcodeView(Context context) {
        super(context);
        this.B = b.NONE;
        this.C = null;
        this.G = new a();
        m();
    }

    private e l() {
        if (this.E == null) {
            this.E = j();
        }
        g gVar = new g();
        HashMap map = new HashMap();
        map.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, gVar);
        e eVarA = this.E.a(map);
        gVar.a(eVarA);
        return eVarA;
    }

    private void m() {
        this.E = new i();
        this.F = new Handler(this.G);
    }

    private void n() {
        o();
        if (this.B == b.NONE || !d()) {
            return;
        }
        h hVar = new h(getCameraInstance(), l(), this.F);
        this.D = hVar;
        hVar.a(getPreviewFramingRect());
        this.D.a();
    }

    private void o() {
        h hVar = this.D;
        if (hVar != null) {
            hVar.b();
            this.D = null;
        }
    }

    @Override // com.finogeeks.lib.applet.modules.barcode.c
    public void e() {
        o();
        super.e();
    }

    @Override // com.finogeeks.lib.applet.modules.barcode.c
    protected void g() {
        super.g();
        n();
    }

    public f getDecoderFactory() {
        return this.E;
    }

    protected f j() {
        return new i();
    }

    public void k() {
        this.B = b.NONE;
        this.C = null;
        o();
    }

    public void setDecoderFactory(f fVar) {
        s.a();
        this.E = fVar;
        h hVar = this.D;
        if (hVar != null) {
            hVar.a(l());
        }
    }

    public void a(com.finogeeks.lib.applet.modules.barcode.a aVar) {
        this.B = b.SINGLE;
        this.C = aVar;
        n();
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = b.NONE;
        this.C = null;
        this.G = new a();
        m();
    }

    public BarcodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.B = b.NONE;
        this.C = null;
        this.G = new a();
        m();
    }
}
