package com.finogeeks.lib.applet.modules.barcode.t;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import com.finogeeks.lib.applet.modules.barcode.q;
import com.finogeeks.lib.applet.modules.barcode.r;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: CameraManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private Camera a;
    private Camera.CameraInfo b;
    private com.finogeeks.lib.applet.modules.barcode.t.a c;
    private com.finogeeks.lib.applet.modules.barcode.u.a.a.a d;
    private boolean e;
    private String f;
    private j h;
    private q i;
    private q j;
    private final Context l;
    private f g = new f();
    private int k = -1;
    private final a m = new a();

    /* JADX INFO: compiled from: CameraManager.java */
    private final class a implements Camera.PreviewCallback {
        private k a;
        private q b;

        public a() {
        }

        public void a(q qVar) {
            this.b = qVar;
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            q qVar = this.b;
            k kVar = this.a;
            if (qVar == null || kVar == null) {
                FLog.d("CameraManager", "Got preview callback, but no handler or resolution available");
                if (kVar != null) {
                    kVar.a(new Exception("No resolution available"));
                    return;
                }
                return;
            }
            try {
                if (bArr == null) {
                    throw new NullPointerException("No preview data received");
                }
                r rVar = new r(bArr, qVar.b, qVar.c, camera.getParameters().getPreviewFormat(), d.this.d());
                if (d.this.b.facing == 1) {
                    rVar.a(true);
                }
                kVar.a(rVar);
            } catch (RuntimeException e) {
                FLog.e("CameraManager", "Camera preview failed", e);
                kVar.a(e);
            }
        }

        public void a(k kVar) {
            this.a = kVar;
        }
    }

    public d(Context context) {
        this.l = context;
    }

    private int k() {
        int iA = this.h.a();
        int i = 0;
        if (iA != 0) {
            if (iA == 1) {
                i = 90;
            } else if (iA == 2) {
                i = 180;
            } else if (iA == 3) {
                i = 270;
            }
        }
        Camera.CameraInfo cameraInfo = this.b;
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i) % 360)) % 360 : ((cameraInfo.orientation - i) + 360) % 360;
    }

    private Camera.Parameters l() {
        Camera.Parameters parameters = this.a.getParameters();
        String str = this.f;
        if (str == null) {
            this.f = parameters.flatten();
        } else {
            parameters.unflatten(str);
        }
        return parameters;
    }

    private void m() {
        try {
            int iK = k();
            this.k = iK;
            a(iK);
        } catch (Exception unused) {
            FLog.w("CameraManager", "Failed to set rotation.");
        }
        try {
            b(false);
        } catch (Exception unused2) {
            try {
                b(true);
            } catch (Exception unused3) {
                FLog.w("CameraManager", "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.a.getParameters().getPreviewSize();
        if (previewSize == null) {
            this.j = this.i;
        } else {
            this.j = new q(previewSize.width, previewSize.height);
        }
        this.m.a(this.j);
    }

    public void b() {
        if (this.a == null) {
            throw new RuntimeException("Camera not open");
        }
        m();
    }

    public Camera c() {
        return this.a;
    }

    public int d() {
        return this.k;
    }

    public q e() {
        if (this.j == null) {
            return null;
        }
        return f() ? this.j.a() : this.j;
    }

    public boolean f() {
        int i = this.k;
        if (i != -1) {
            return i % 180 != 0;
        }
        throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
    }

    public boolean g() {
        String flashMode;
        Camera.Parameters parameters = this.a.getParameters();
        if (parameters == null || (flashMode = parameters.getFlashMode()) == null) {
            return false;
        }
        return DebugKt.DEBUG_PROPERTY_VALUE_ON.equals(flashMode) || "torch".equals(flashMode);
    }

    public void h() {
        Camera cameraB = com.finogeeks.lib.applet.modules.barcode.u.a.a.f.a.a.b(this.g.b());
        this.a = cameraB;
        if (cameraB == null) {
            throw new RuntimeException("Failed to open camera");
        }
        int iA = com.finogeeks.lib.applet.modules.barcode.u.a.a.f.a.a.a(this.g.b());
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.b = cameraInfo;
        Camera.getCameraInfo(iA, cameraInfo);
    }

    public void i() {
        Camera camera = this.a;
        if (camera == null || this.e) {
            return;
        }
        camera.startPreview();
        this.e = true;
        this.c = new com.finogeeks.lib.applet.modules.barcode.t.a(this.a, this.g);
        com.finogeeks.lib.applet.modules.barcode.u.a.a.a aVar = new com.finogeeks.lib.applet.modules.barcode.u.a.a.a(this.l, this, this.g);
        this.d = aVar;
        aVar.a();
    }

    public void j() {
        com.finogeeks.lib.applet.modules.barcode.t.a aVar = this.c;
        if (aVar != null) {
            aVar.b();
            this.c = null;
        }
        com.finogeeks.lib.applet.modules.barcode.u.a.a.a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.b();
            this.d = null;
        }
        Camera camera = this.a;
        if (camera == null || !this.e) {
            return;
        }
        camera.stopPreview();
        this.m.a((k) null);
        this.e = false;
    }

    public void a(g gVar) throws IOException {
        gVar.a(this.a);
    }

    public void a() {
        Camera camera = this.a;
        if (camera != null) {
            camera.release();
            this.a = null;
        }
    }

    private static List<q> a(Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                new q(previewSize.width, previewSize.height);
                arrayList.add(new q(previewSize.width, previewSize.height));
            }
            return arrayList;
        }
        for (Camera.Size size : supportedPreviewSizes) {
            arrayList.add(new q(size.width, size.height));
        }
        return arrayList;
    }

    private void b(boolean z) {
        Camera.Parameters parametersL = l();
        if (parametersL == null) {
            FLog.w("CameraManager", "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        if (z) {
            FLog.w("CameraManager", "In camera config safe mode -- most settings will not be honored");
        }
        b.a(parametersL, this.g.a(), z);
        if (!z) {
            b.b(parametersL, false);
            if (this.g.h()) {
                b.e(parametersL);
            }
            if (this.g.e()) {
                b.b(parametersL);
            }
            if (this.g.g()) {
                b.g(parametersL);
                b.d(parametersL);
                b.f(parametersL);
            }
        }
        List<q> listA = a(parametersL);
        if (listA.size() == 0) {
            this.i = null;
        } else {
            q qVarA = this.h.a(listA, f());
            this.i = qVarA;
            parametersL.setPreviewSize(qVarA.b, qVarA.c);
        }
        if (Build.DEVICE.equals("glass-1")) {
            b.c(parametersL);
        }
        this.a.setParameters(parametersL);
    }

    private void a(int i) {
        this.a.setDisplayOrientation(i);
    }

    public void a(k kVar) {
        Camera camera = this.a;
        if (camera == null || !this.e) {
            return;
        }
        this.m.a(kVar);
        camera.setOneShotPreviewCallback(this.m);
    }

    public void a(f fVar) {
        this.g = fVar;
    }

    public void a(j jVar) {
        this.h = jVar;
    }

    public void a(boolean z) {
        if (this.a != null) {
            try {
                if (z != g()) {
                    com.finogeeks.lib.applet.modules.barcode.t.a aVar = this.c;
                    if (aVar != null) {
                        aVar.b();
                    }
                    Camera.Parameters parameters = this.a.getParameters();
                    b.b(parameters, z);
                    if (this.g.f()) {
                        b.a(parameters, z);
                    }
                    this.a.setParameters(parameters);
                    com.finogeeks.lib.applet.modules.barcode.t.a aVar2 = this.c;
                    if (aVar2 != null) {
                        aVar2.a();
                    }
                }
            } catch (RuntimeException e) {
                FLog.e("CameraManager", "Failed to set torch", e);
            }
        }
    }

    public void a(e eVar) {
        Camera camera = this.a;
        if (camera != null) {
            try {
                camera.setParameters(eVar.a(camera.getParameters()));
            } catch (RuntimeException e) {
                FLog.e("CameraManager", "Failed to change camera parameters", e);
            }
        }
    }
}
