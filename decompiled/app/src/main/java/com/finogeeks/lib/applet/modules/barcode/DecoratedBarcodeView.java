package com.finogeeks.lib.applet.modules.barcode;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import com.dothantech.lpapi.IAtBitmap;
import com.finogeeks.lib.applet.R;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.ResultPoint;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class DecoratedBarcodeView extends FrameLayout {
    private BarcodeView b;
    private ViewfinderView c;
    private a d;

    public interface a {
        void a();

        void b();
    }

    private static class b implements com.finogeeks.lib.applet.modules.barcode.a {
        private final com.finogeeks.lib.applet.modules.barcode.a a;

        public b(com.finogeeks.lib.applet.modules.barcode.a aVar) {
            this.a = aVar;
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.a
        public void a(com.finogeeks.lib.applet.modules.barcode.b bVar) {
            this.a.a(bVar);
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.a
        public void a(List<ResultPoint> list) {
            this.a.a(list);
        }
    }

    public DecoratedBarcodeView(Context context) {
        super(context);
        f();
    }

    private void a(AttributeSet attributeSet) {
        FrameLayout.inflate(getContext(), R.layout.fin_applet_layout_barcode_scanner, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(R.id.barcodeView);
        this.b = barcodeView;
        if (barcodeView == null) {
            throw new IllegalArgumentException("There is no a com.finogeeks.lib.applet.modules.barcode.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
        }
        barcodeView.a(attributeSet);
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(R.id.viewfinderView);
        this.c = viewfinderView;
        if (viewfinderView == null) {
            throw new IllegalArgumentException("There is no a com.finogeeks.lib.applet.modules.barcode.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        viewfinderView.setCameraPreview(this.b);
    }

    private void f() {
        a((AttributeSet) null);
    }

    public void b() {
        this.c.a();
        this.b.f();
    }

    public void c() {
        this.b.h();
    }

    public void d() {
        this.b.setTorch(false);
        a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void e() {
        this.b.setTorch(true);
        a aVar = this.d;
        if (aVar != null) {
            aVar.b();
        }
    }

    public BarcodeView getBarcodeView() {
        return this.b;
    }

    public com.finogeeks.lib.applet.modules.barcode.t.f getCameraSettings() {
        return this.b.getCameraSettings();
    }

    public f getDecoderFactory() {
        return this.b.getDecoderFactory();
    }

    public ViewfinderView getViewFinder() {
        return this.c;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 27 || i == 80) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setCameraSettings(com.finogeeks.lib.applet.modules.barcode.t.f fVar) {
        this.b.setCameraSettings(fVar);
    }

    public void setDecoderFactory(f fVar) {
        this.b.setDecoderFactory(fVar);
    }

    public void setTorchListener(a aVar) {
        this.d = aVar;
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet);
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(attributeSet);
    }

    public void a(Intent intent) {
        int intExtra;
        Set<BarcodeFormat> setA = com.finogeeks.lib.applet.modules.barcode.u.a.a.c.a(intent);
        Map<DecodeHintType, ?> mapA = com.finogeeks.lib.applet.modules.barcode.u.a.a.d.a(intent);
        com.finogeeks.lib.applet.modules.barcode.t.f fVar = new com.finogeeks.lib.applet.modules.barcode.t.f();
        if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
            fVar.a(intExtra);
        }
        if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
            e();
        }
        int intExtra2 = intent.getIntExtra("SCAN_TYPE", 2);
        String stringExtra = intent.getStringExtra(IAtBitmap.DrawParamName.CHARACTER_SET);
        new MultiFormatReader().setHints(mapA);
        this.b.setCameraSettings(fVar);
        this.b.setDecoderFactory(new i(setA, mapA, stringExtra, intExtra2));
    }

    public void a() {
        this.c.a();
        this.b.e();
    }

    public void a(com.finogeeks.lib.applet.modules.barcode.a aVar) {
        this.b.a(new b(aVar));
    }
}
