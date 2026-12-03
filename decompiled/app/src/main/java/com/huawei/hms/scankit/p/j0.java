package com.huawei.hms.scankit.p;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import android.view.TextureView;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: loaded from: classes2.dex */
public class j0 {
    private e0 a;
    private c b;
    private Camera.PreviewCallback c;
    private WeakReference d;
    private i0 e;
    private h0 f;
    private n0 g;
    private l0 h;
    private Camera i;
    private f0 j;
    private String k;
    private b l = b.CAMERA_CLOSED;
    private int m = -1;

    public interface c {
        void a();

        void b();

        void c();
    }

    public interface d {
        void a(byte[] bArr);
    }

    private static class e implements Camera.PreviewCallback {
        private e() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
        }
    }

    public synchronized void k() {
    }

    public j0(Context context, e0 e0Var) {
        if (context != null && e0Var != null) {
            this.d = new WeakReference(context);
            this.a = e0Var;
            this.k = e0Var.f();
            this.j = new f0();
            this.f = new h0();
            this.g = new n0();
            this.h = new l0();
            return;
        }
        throw new IllegalArgumentException("CameraManager constructor param invalid");
    }

    public synchronized void m() {
        b bVar = this.l;
        if (bVar == b.CAMERA_CLOSED || bVar == b.PREVIEW_STOPPED) {
            int iA = a(this.a.b());
            Log.i("CameraManager", "onResume: " + iA);
            try {
                this.i = Camera.open(iA);
            } catch (RuntimeException e2) {
                Log.e("CameraManager", "CameraManager::Camera open failed, " + e2.getMessage());
            }
            if (this.i == null) {
                Log.e("CameraManager", "CameraManager::initCamera failed");
                c cVar = this.b;
                if (cVar != null) {
                    cVar.b();
                }
            } else {
                c cVar2 = this.b;
                if (cVar2 != null) {
                    cVar2.a();
                }
                this.l = b.CAMERA_OPENED;
            }
        }
    }

    public synchronized void l() {
        try {
            if (this.l.b() == b.PREVIEW_STARTED.b()) {
                a();
                q();
                this.l = b.PREVIEW_STOPPED;
            }
            if (h().equals("torch")) {
                a(DebugKt.DEBUG_PROPERTY_VALUE_OFF);
            }
            if (this.l.b() >= b.CAMERA_OPENED.b()) {
                this.l = b.CAMERA_CLOSED;
                Camera camera = this.i;
                if (camera != null) {
                    camera.setPreviewCallback(null);
                    this.i.stopPreview();
                    this.i.release();
                    this.i = null;
                }
                c cVar = this.b;
                if (cVar != null) {
                    cVar.c();
                }
            }
        } catch (RuntimeException unused) {
            Log.e("CameraManager", "CameraManager::onPause failed");
        }
    }

    public synchronized String h() {
        return this.k;
    }

    public synchronized void p() {
        try {
            if (this.l.b() < b.CAMERA_INITIALED.b()) {
                Log.w("CameraManager", "CameraManager::startPreview camera is not initialed yet");
                return;
            }
            Camera camera = this.i;
            if (camera != null) {
                camera.startPreview();
                this.l = b.PREVIEW_STARTED;
            }
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "stopPreview error");
        }
    }

    public synchronized void q() {
        try {
            if (this.l.b() < b.PREVIEW_STARTED.b()) {
                Log.w("CameraManager", "CameraManager::startPreview camera is not startPreview yet");
                return;
            }
            Camera camera = this.i;
            if (camera != null) {
                camera.setPreviewCallback(null);
                this.i.stopPreview();
                this.l = b.PREVIEW_STOPPED;
            }
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "stopPreview error");
        }
    }

    public synchronized void o() {
        if (this.a.c() == 1) {
            Log.d("CameraManager", "CameraManager::requestPreviewFrame PREVIEW_ONE_SHOT");
            if (this.l == b.PREVIEW_STOPPED) {
                return;
            }
            Camera camera = this.i;
            if (camera != null) {
                camera.setOneShotPreviewCallback(this.c);
            }
        } else if (this.a.c() == 0) {
            Log.d("CameraManager", "CameraManager::requestPreviewFrame PICTURE_MODE");
            if (this.l == b.PREVIEW_STOPPED) {
                p();
            }
        } else if (this.a.c() == 2) {
            Log.d("CameraManager", "CameraManager::requestPreviewFrame PREVIEW_MULTI_SHOT");
            if (this.l == b.PREVIEW_STOPPED) {
                return;
            }
            Camera camera2 = this.i;
            if (camera2 != null) {
                camera2.setPreviewCallback(this.c);
            }
        } else {
            Log.w("CameraManager", "CameraManager::requestPreviewFrame unknown mode");
        }
    }

    public synchronized void a() {
        i0 i0Var = this.e;
        if (i0Var != null) {
            i0Var.e();
            this.e = null;
        }
    }

    private int a(int i) {
        if (i != 0 && i != 1) {
            return 0;
        }
        try {
            int numberOfCameras = Camera.getNumberOfCameras();
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            for (int i2 = 0; i2 < numberOfCameras; i2++) {
                Camera.getCameraInfo(i2, cameraInfo);
                if (cameraInfo.facing == i) {
                    Log.i("CameraManager", "findCameraId: " + i2);
                    return i2;
                }
            }
        } catch (RuntimeException unused) {
            Log.e("CameraManager", "getCameraInfo RuntimeException");
        } catch (Exception unused2) {
            Log.e("CameraManager", "getCameraInfo Exception");
        }
        return 0;
    }

    public synchronized Point e() {
        return this.j.a();
    }

    public synchronized void n() {
        Camera camera;
        if (this.l.b() < b.CAMERA_OPENED.b()) {
            return;
        }
        if (this.a.c() != 0 && (camera = this.i) != null) {
            camera.setPreviewCallback(new e());
        }
    }

    public synchronized boolean j() {
        return this.g.b();
    }

    public synchronized b f() {
        return this.l;
    }

    public synchronized g0 b() {
        if (this.i == null || this.l.b() == b.CAMERA_CLOSED.b()) {
            return null;
        }
        try {
            return this.f.a();
        } catch (Exception unused) {
            Log.e("CameraManager", "CameraManager::getCameraExposureData failed");
            return null;
        }
    }

    public synchronized m0 g() {
        if (this.i != null && this.l.b() != b.CAMERA_CLOSED.b()) {
            return this.g.a();
        }
        return null;
    }

    public synchronized k0 c() {
        if (this.i != null && this.l.b() != b.CAMERA_CLOSED.b()) {
            return this.h.a();
        }
        return null;
    }

    public synchronized int d() {
        return this.a.d();
    }

    public enum b {
        CAMERA_CLOSED(1),
        CAMERA_OPENED(2),
        CAMERA_INITIALED(3),
        PREVIEW_STARTED(4),
        PREVIEW_STOPPED(5);

        private final int a;

        b(int i) {
            this.a = i;
        }

        public int b() {
            return this.a;
        }
    }

    public synchronized boolean i() {
        return this.i != null && this.l.b() >= b.CAMERA_OPENED.b();
    }

    public synchronized void c(int i) {
        if (this.i != null && this.l.b() != b.CAMERA_CLOSED.b()) {
            this.f.a(i);
        }
    }

    public synchronized void d(int i) {
        if (this.i != null && this.l.b() != b.CAMERA_CLOSED.b()) {
            this.g.a(i);
        }
    }

    public synchronized void b(int i) {
        if (this.a != null && this.i != null && this.l.b() >= b.CAMERA_OPENED.b()) {
            this.a.a(i);
            try {
                try {
                    this.i.setDisplayOrientation(i);
                } catch (RuntimeException unused) {
                    Log.e("CameraManager", "setDisplayOrientation RuntimeException");
                }
            } catch (Exception unused2) {
                Log.e("CameraManager", "setDisplayOrientation Exception");
            }
        }
    }

    public synchronized void a(TextureView textureView) {
        try {
            if (textureView != null) {
                if (this.l.b() != b.CAMERA_OPENED.b()) {
                    Log.w("CameraManager", "CameraManager::initCamera camera is not opened yet");
                    m();
                }
                this.f.a(this.i);
                this.g.a(this.i);
                this.h.a(this.i);
                Camera camera = this.i;
                if (camera != null) {
                    camera.setPreviewTexture(textureView.getSurfaceTexture());
                }
                this.j.a(this.i, this.a);
                Camera camera2 = this.i;
                if (camera2 != null) {
                    camera2.setDisplayOrientation(this.a.d());
                }
                this.l = b.CAMERA_INITIALED;
            } else {
                throw new IllegalArgumentException("CameraManager::initCamera SurfaceHolder is null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(Rect rect, boolean z) {
        if (this.i == null) {
            return;
        }
        if (this.e == null) {
            this.e = new i0(this.i);
        }
        this.e.a(rect, this.j.a().x, this.j.a().y, z, this.a.b() == 1);
    }

    public synchronized void a(List list) {
        if (this.i != null && this.l.b() != b.CAMERA_CLOSED.b()) {
            this.h.a(list);
        }
    }

    public synchronized void a(c cVar) {
        try {
            if (cVar != null) {
                this.b = cVar;
            } else {
                throw new IllegalArgumentException("CameraManager::setCameraStatusListener param invalid");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(d dVar) {
        try {
            if (dVar != null) {
                this.c = new f6(dVar);
            } else {
                throw new IllegalArgumentException("CameraManager::setFrameCallback param invalid");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(String str) {
        try {
            if (this.i != null && this.l.b() != b.CAMERA_CLOSED.b()) {
                if (DebugKt.DEBUG_PROPERTY_VALUE_OFF.equals(str) || "torch".equals(str)) {
                    Camera.Parameters parameters = this.i.getParameters();
                    parameters.setFlashMode(str);
                    this.i.setParameters(parameters);
                    this.k = str;
                }
            }
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "CameraManager::setTorchStatus error");
        }
    }
}
