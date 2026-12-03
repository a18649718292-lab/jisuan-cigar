package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Environment;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.widget.ImageView;
import androidx.constraintlayout.motion.widget.Key;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.io.File;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: CameraInterface.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static volatile a B = null;
    public static boolean C = false;
    private float a;
    private Camera b;
    private Camera.Parameters c;
    private int d;
    private MediaRecorder h;
    private String i;
    private String j;
    private String k;
    private com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c l;
    private ImageView m;
    private int n;
    private int o;
    private Timer u;
    private int z;
    private int e = -1;
    private int f = -1;
    private float g = -1.0f;
    private int p = 0;
    private int q = 90;
    private int r = 0;
    private int s = 0;
    private int t = 0;
    private TimerTask v = null;
    private int w = 2800000;
    private SensorManager x = null;
    private SensorEventListener y = new C0064a();
    private int A = 0;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraInterface.java */
    class C0064a implements SensorEventListener {
        C0064a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (1 != sensorEvent.sensor.getType()) {
                return;
            }
            float[] fArr = sensorEvent.values;
            a.this.p = com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.a.a(fArr[0], fArr[1]);
            a.this.g();
        }
    }

    /* JADX INFO: compiled from: CameraInterface.java */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                a.this.b.autoFocus(null);
            } catch (Exception e) {
                e.printStackTrace();
                FLog.w("CameraInterface", "startAutoFocus autoFocus error", e);
            }
        }
    }

    /* JADX INFO: compiled from: CameraInterface.java */
    class c implements Camera.PictureCallback {
        final /* synthetic */ i a;

        c(i iVar) {
            this.a = iVar;
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) {
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            Matrix matrix = new Matrix();
            if (a.this.d == a.this.e) {
                matrix.setRotate(a.this.z);
            } else if (a.this.d == a.this.f) {
                matrix.setRotate(360 - a.this.z);
                matrix.postScale(-1.0f, 1.0f);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
            if (this.a != null) {
                if (a.this.z == 90 || a.this.z == 270) {
                    this.a.a(bitmapCreateBitmap, true);
                } else {
                    this.a.a(bitmapCreateBitmap, false);
                }
            }
        }
    }

    /* JADX INFO: compiled from: CameraInterface.java */
    class d implements Camera.AutoFocusCallback {
        final /* synthetic */ g a;
        final /* synthetic */ Context b;
        final /* synthetic */ float c;
        final /* synthetic */ float d;

        d(g gVar, Context context, float f, float f2) {
            this.a = gVar;
            this.b = context;
            this.c = f;
            this.d = f2;
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            if (!z && a.this.A <= 10) {
                a.h(a.this);
                a.this.a(this.b, this.c, this.d, this.a);
            } else {
                a.this.A = 0;
                this.a.a();
                a.this.h();
            }
        }
    }

    /* JADX INFO: compiled from: CameraInterface.java */
    public interface e {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: CameraInterface.java */
    public interface f {
    }

    /* JADX INFO: compiled from: CameraInterface.java */
    public interface g {
        void a();
    }

    /* JADX INFO: compiled from: CameraInterface.java */
    public interface h {
        void a(String str);
    }

    /* JADX INFO: compiled from: CameraInterface.java */
    public interface i {
        void a(Bitmap bitmap, boolean z);
    }

    private a() {
        this.d = -1;
        e();
        this.d = this.e;
        this.j = "";
    }

    private static int a(int i2, int i3, int i4) {
        if (i2 > i4) {
            return i4;
        }
        return i2 < i3 ? i3 : i2;
    }

    static /* synthetic */ int h(a aVar) {
        int i2 = aVar.A;
        aVar.A = i2 + 1;
        return i2;
    }

    void a(boolean z) {
    }

    private void e() {
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i2 = 0; i2 < numberOfCameras; i2++) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            try {
                Camera.getCameraInfo(i2, cameraInfo);
            } catch (Exception e2) {
                e2.printStackTrace();
                FLog.w("CameraInterface", "findAvailableCameras getCameraInfo error", e2);
            }
            int i3 = cameraInfo.facing;
            if (i3 == 0) {
                this.e = i3;
            } else if (i3 == 1) {
                this.f = i3;
            }
        }
    }

    public static synchronized a f() {
        if (B == null) {
            synchronized (a.class) {
                if (B == null) {
                    B = new a();
                }
            }
        }
        return B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        int i2;
        int i3;
        int i4;
        ImageView imageView = this.m;
        if (imageView == null || (i2 = this.r) == (i3 = this.p)) {
            return;
        }
        int i5 = -90;
        int i6 = 90;
        if (i2 != 0) {
            if (i2 != 90) {
                if (i2 == 180) {
                    if (i3 == 90) {
                        i5 = 270;
                    } else if (i3 != 270) {
                        i5 = 0;
                    } else {
                        i4 = 180;
                        i6 = i4;
                        i5 = 90;
                    }
                    i6 = 180;
                } else if (i2 != 270) {
                    i5 = 0;
                    i6 = 0;
                } else if (i3 != 0) {
                    i5 = i3 != 180 ? 0 : 180;
                } else {
                    i5 = 90;
                    i6 = i5;
                }
            } else if (i3 != 0) {
                i5 = i3 != 180 ? 0 : -180;
                i6 = -90;
            } else {
                i6 = i5;
            }
        } else if (i3 == 90) {
            i6 = 0;
        } else {
            if (i3 == 270) {
                i4 = 0;
                i6 = i4;
                i5 = 90;
            }
            i5 = 0;
            i6 = 0;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, Key.ROTATION, i6, i5);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.setDuration(500L);
        animatorSet.start();
        this.r = this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        i();
        if (this.c == null) {
            FLog.w("CameraInterface", "startAutoFocus error, camera parameters is null");
            return;
        }
        if (com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.b.a().a(this.c.getSupportedFocusModes(), "continuous-video")) {
            this.c.setFocusMode("continuous-video");
        } else if (com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.b.a().a(this.c.getSupportedFocusModes(), "auto")) {
            this.c.setFocusMode("auto");
            this.u = new Timer();
            b bVar = new b();
            this.v = bVar;
            this.u.schedule(bVar, 3000L, 3000L);
        }
        this.b.setParameters(this.c);
    }

    private void i() {
        TimerTask timerTask = this.v;
        if (timerTask != null) {
            timerTask.cancel();
            this.v = null;
        }
        Timer timer = this.u;
        if (timer != null) {
            timer.cancel();
            this.u = null;
        }
        try {
            this.b.cancelAutoFocus();
        } catch (Exception e2) {
            e2.printStackTrace();
            FLog.w("CameraInterface", "stopAutoFocus cancelAutoFocus error", e2);
        }
    }

    public int c() {
        try {
            return this.b.getParameters().getZoom();
        } catch (Exception e2) {
            e2.printStackTrace();
            FLog.w("CameraInterface", "getCameraScaleRate getParameters error", e2);
            return 0;
        }
    }

    float d() {
        return this.a;
    }

    private synchronized void b(int i2) {
        try {
            this.b = Camera.open(i2);
        } catch (Exception e2) {
            e2.printStackTrace();
            FLog.w("CameraInterface", "openCamera error", e2);
            com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c cVar = this.l;
            if (cVar != null) {
                cVar.onError();
            }
        }
        Camera camera = this.b;
        if (camera != null) {
            try {
                camera.enableShutterSound(false);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public void a(ImageView imageView) {
        this.m = imageView;
        if (imageView != null) {
            this.q = com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.b.a().a(imageView.getContext(), this.d);
        }
    }

    void a(String str) {
        this.j = str;
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public void a(float f2, int i2) {
        Camera camera = this.b;
        if (camera == null) {
            return;
        }
        if (this.c == null) {
            try {
                this.c = camera.getParameters();
            } catch (Exception e2) {
                e2.printStackTrace();
                FLog.w("CameraInterface", "setZoom getParameters error", e2);
            }
        }
        Camera.Parameters parameters = this.c;
        if (parameters == null || !parameters.isZoomSupported()) {
            return;
        }
        int i3 = (int) f2;
        try {
            int maxZoom = this.c.getMaxZoom();
            if (i2 != 144) {
                if (i2 == 145 && !C && i3 < maxZoom) {
                    int i4 = this.s + i3;
                    this.s = i4;
                    if (i4 < 0) {
                        this.s = 0;
                    } else if (i4 > maxZoom) {
                        this.s = maxZoom;
                    }
                    if (this.c.isSmoothZoomSupported()) {
                        this.b.startSmoothZoom(this.s);
                        return;
                    } else {
                        this.c.setZoom(this.s);
                        this.b.setParameters(this.c);
                        return;
                    }
                }
                return;
            }
            if (C && i3 <= maxZoom && i3 >= this.s && this.t != i3) {
                if (this.c.isSmoothZoomSupported()) {
                    this.b.startSmoothZoom(i3);
                } else {
                    if (i3 <= maxZoom) {
                        this.c.setZoom(i3);
                    } else {
                        this.c.setZoom(maxZoom);
                    }
                    this.b.setParameters(this.c);
                }
                this.t = i3;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            FLog.w("CameraInterface", "setZoom error", e3);
        }
    }

    public synchronized void b(SurfaceHolder surfaceHolder, float f2) {
        int i2 = this.d;
        int i3 = this.e;
        if (i2 == i3) {
            this.d = this.f;
        } else {
            this.d = i3;
        }
        a();
        b(this.d);
        Camera camera = this.b;
        if (camera != null) {
            try {
                camera.enableShutterSound(false);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        a(surfaceHolder, f2);
    }

    public void b() {
        Camera camera = this.b;
        if (camera != null) {
            try {
                camera.setPreviewCallback(null);
                this.b.stopPreview();
                this.b.setPreviewDisplay(null);
            } catch (Exception e2) {
                e2.printStackTrace();
                FLog.w("CameraInterface", "doStopPreview error", e2);
            }
        }
    }

    void b(Context context) {
        if (this.x == null) {
            this.x = (SensorManager) context.getSystemService("sensor");
        }
        this.x.unregisterListener(this.y);
        this.x = null;
    }

    void a(int i2) {
        this.w = i2;
    }

    void a(Context context, e eVar) {
        int i2;
        com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c cVar;
        if (Build.VERSION.SDK_INT < 23 && !com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.c.a(this.d) && (cVar = this.l) != null) {
            cVar.onError();
            return;
        }
        if (com.finogeeks.lib.applet.f.a.p005a.b.a.d(context).e && (i2 = this.f) != -1) {
            this.d = i2;
        } else {
            this.d = this.e;
        }
        if (this.b == null) {
            b(this.d);
        }
        eVar.a();
    }

    public void a(SurfaceHolder surfaceHolder, float f2) {
        Camera camera;
        if (this.g < 0.0f) {
            this.g = f2;
        }
        if (surfaceHolder == null || (camera = this.b) == null) {
            return;
        }
        try {
            this.c = camera.getParameters();
            Camera.Size sizeB = com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.b.a().b(this.c.getSupportedPreviewSizes(), 800, f2);
            Camera.Size sizeA = com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.b.a().a(this.c.getSupportedPictureSizes(), 800, f2);
            this.c.setPreviewSize(sizeB.width, sizeB.height);
            this.n = sizeB.width;
            this.o = sizeB.height;
            this.c.setPictureSize(sizeA.width, sizeA.height);
            if (com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.b.a().a(this.c.getSupportedPictureFormats(), 256)) {
                this.c.setPictureFormat(256);
                this.c.setJpegQuality(100);
            }
            h();
            this.b.setParameters(this.c);
            this.b.setPreviewDisplay(surfaceHolder);
            this.b.setDisplayOrientation(this.q);
            this.b.startPreview();
            this.a = (sizeB.width * 1.0f) / sizeB.height;
        } catch (Exception e2) {
            e2.printStackTrace();
            FLog.w("CameraInterface", "doStartPreview error", e2);
        }
    }

    void a() {
        this.l = null;
        Camera camera = this.b;
        try {
            if (camera != null) {
                camera.setPreviewCallback(null);
                this.m = null;
                this.b.stopPreview();
                this.b.setPreviewDisplay(null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            FLog.w("CameraInterface", "doDestroyCamera error", e2);
        } finally {
            i();
            this.b.release();
            this.b = null;
        }
    }

    public void a(i iVar) {
        if (this.b == null) {
            return;
        }
        int i2 = this.q;
        if (i2 == 90) {
            this.z = Math.abs(this.p + i2) % 360;
        } else if (i2 == 270) {
            this.z = Math.abs(i2 - this.p);
        }
        try {
            this.b.takePicture(null, null, new c(iVar));
        } catch (Exception e2) {
            e2.printStackTrace();
            FLog.w("CameraInterface", "takePicture error", e2);
        }
    }

    public void a(Surface surface, float f2, f fVar) {
        Camera.Size sizeB;
        this.b.setPreviewCallback(null);
        int i2 = (this.p + 90) % 360;
        if (C) {
            return;
        }
        if (this.b == null) {
            b(this.d);
        }
        if (this.h == null) {
            this.h = new MediaRecorder();
        }
        if (this.c == null) {
            try {
                this.c = this.b.getParameters();
            } catch (Exception e2) {
                e2.printStackTrace();
                FLog.w("CameraInterface", "startRecord getParameters error", e2);
                com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c cVar = this.l;
                if (cVar != null) {
                    cVar.onError();
                    return;
                }
                return;
            }
        }
        if (this.c.getSupportedFocusModes().contains("continuous-video")) {
            this.c.setFocusMode("continuous-video");
        }
        this.b.setParameters(this.c);
        this.b.unlock();
        this.h.reset();
        this.h.setCamera(this.b);
        this.h.setVideoSource(1);
        this.h.setAudioSource(1);
        this.h.setOutputFormat(2);
        this.h.setVideoEncoder(2);
        this.h.setAudioEncoder(3);
        if (this.c.getSupportedVideoSizes() == null) {
            sizeB = com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.b.a().b(this.c.getSupportedPreviewSizes(), 800, f2);
        } else {
            sizeB = com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.b.a().b(this.c.getSupportedVideoSizes(), 800, f2);
        }
        int i3 = sizeB.width;
        int i4 = sizeB.height;
        if (i3 == i4) {
            this.h.setVideoSize(this.n, this.o);
        } else {
            this.h.setVideoSize(i3, i4);
        }
        if (this.d == this.f) {
            if (this.q == 270) {
                if (i2 == 0) {
                    this.h.setOrientationHint(180);
                } else if (i2 == 270) {
                    this.h.setOrientationHint(270);
                } else {
                    this.h.setOrientationHint(90);
                }
            } else if (i2 == 90) {
                this.h.setOrientationHint(270);
            } else if (i2 == 270) {
                this.h.setOrientationHint(90);
            } else {
                this.h.setOrientationHint(i2);
            }
        } else {
            this.h.setOrientationHint(i2);
        }
        this.h.setVideoEncodingBitRate(this.w);
        this.h.setPreviewDisplay(surface);
        this.i = "video_" + System.currentTimeMillis() + ".mp4";
        if (this.j.equals("")) {
            this.j = Environment.getExternalStorageDirectory().getPath();
        }
        String str = this.j + File.separator + this.i;
        this.k = str;
        this.h.setOutputFile(str);
        try {
            this.h.prepare();
            this.h.start();
            C = true;
        } catch (Exception e3) {
            e3.printStackTrace();
            FLog.w("CameraInterface", "startRecord error", e3);
            com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c cVar2 = this.l;
            if (cVar2 != null) {
                cVar2.onError();
            }
        }
    }

    public void a(boolean z, h hVar) {
        MediaRecorder mediaRecorder;
        if (C) {
            a(0.0f, 144);
            MediaRecorder mediaRecorder2 = this.h;
            if (mediaRecorder2 != null) {
                mediaRecorder2.setOnErrorListener(null);
                this.h.setOnInfoListener(null);
                this.h.setPreviewDisplay(null);
                try {
                    try {
                        this.h.stop();
                        mediaRecorder = this.h;
                        if (mediaRecorder != null) {
                            mediaRecorder.release();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        FLog.w("CameraInterface", "stopRecord error", e2);
                        this.h = null;
                        mediaRecorder = new MediaRecorder();
                        this.h = mediaRecorder;
                    }
                    this.h = null;
                    C = false;
                    if (z) {
                        if (com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.d.a(this.k)) {
                            hVar.a(null);
                        }
                    } else {
                        b();
                        hVar.a(this.j + File.separator + this.i);
                    }
                } catch (Throwable th) {
                    MediaRecorder mediaRecorder3 = this.h;
                    if (mediaRecorder3 != null) {
                        mediaRecorder3.release();
                    }
                    this.h = null;
                    C = false;
                    throw th;
                }
            }
        }
    }

    public void a(Context context, float f2, float f3, g gVar) {
        Camera.Parameters parameters;
        if (this.b == null) {
            return;
        }
        i();
        try {
            try {
                parameters = this.b.getParameters();
            } catch (Exception e2) {
                e2.printStackTrace();
                FLog.w("CameraInterface", "handleFocus getParameters error", e2);
                parameters = null;
            }
            this.b.cancelAutoFocus();
            if (parameters != null && parameters.getMaxNumFocusAreas() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Camera.Area(a(f2, f3, 1.0f, context), 800));
                parameters.setFocusAreas(arrayList);
                parameters.setFocusMode("auto");
                this.b.setParameters(parameters);
                this.b.autoFocus(new d(gVar, context, f2, f3));
                return;
            }
            gVar.a();
        } catch (Exception e3) {
            e3.printStackTrace();
            FLog.w("CameraInterface", "handleFocus error", e3);
            gVar.a();
        }
    }

    private static Rect a(float f2, float f3, float f4, Context context) {
        int iIntValue = Float.valueOf(f4 * 300.0f).intValue();
        int iB = (int) (((f2 / com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.e.b(context)) * 2000.0f) - 1000.0f);
        int iA = (int) (((f3 / com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.e.a(context)) * 2000.0f) - 1000.0f);
        int i2 = iIntValue / 2;
        int iA2 = a(iB - i2, -1000, 1000);
        int iA3 = a(iA - i2, -1000, 1000);
        RectF rectF = new RectF(iA2, iA3, iA2 + iIntValue, iA3 + iIntValue);
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    void a(com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c cVar) {
        this.l = cVar;
    }

    void a(Context context) {
        if (this.x == null) {
            this.x = (SensorManager) context.getSystemService("sensor");
        }
        SensorManager sensorManager = this.x;
        sensorManager.registerListener(this.y, sensorManager.getDefaultSensor(1), 3);
    }
}
