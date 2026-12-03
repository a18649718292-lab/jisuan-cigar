package com.finogeeks.lib.applet.camera.virtual;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.WindowManager;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.i.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VirtualCamera1.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001/\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002LMB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001d\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\u001d\u0010!J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0014H\u0016¢\u0006\u0004\b-\u0010\u0016J\u000f\u0010.\u001a\u00020\u0014H\u0002¢\u0006\u0004\b.\u0010\u0016R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R$\u0010;\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u00028\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010A\u001a\n @*\u0004\u0018\u00010?0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010<R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR \u0010I\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010\t¨\u0006N"}, d2 = {"Lcom/finogeeks/lib/applet/camera/virtual/VirtualCamera1;", "Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera;", "", "Landroid/content/Context;", f.X, "<init>", "(Landroid/content/Context;)V", "Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera$AvailableCameraIds;", "findAvailableCameraIds", "()Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera$AvailableCameraIds;", "Landroid/hardware/Camera$Parameters;", "Landroid/hardware/Camera;", "parameters", "", "getBestFocusMode", "(Landroid/hardware/Camera$Parameters;)Ljava/lang/String;", "", "isPaused", "()Z", "isPreviewing", "", "pause", "()V", "resume", "flashMode", "setFlashMode", "(Ljava/lang/String;)V", "Landroid/graphics/SurfaceTexture;", "texture", "setPreview", "(Landroid/graphics/SurfaceTexture;)V", "Landroid/view/Surface;", "surface", "(Landroid/view/Surface;)V", "zoom", "setZoom", "(I)V", "id", "", "config", "start", "(ILjava/lang/Object;)V", "Lcom/finogeeks/lib/applet/camera/virtual/VirtualCamera1$OnConfigListener;", "startInternal", "(ILcom/finogeeks/lib/applet/camera/virtual/VirtualCamera1$OnConfigListener;)V", "stop", "stopInternal", "com/finogeeks/lib/applet/camera/virtual/VirtualCamera1$autoFocusCallback$1", "autoFocusCallback", "Lcom/finogeeks/lib/applet/camera/virtual/VirtualCamera1$autoFocusCallback$1;", "Ljava/lang/Runnable;", "autoFocusRun", "Ljava/lang/Runnable;", UserMessageType.CAMERA, "Landroid/hardware/Camera;", "Landroid/os/Handler;", "cameraHandler", "Landroid/os/Handler;", "<set-?>", "cameraId", "I", "getCameraId", "()Ljava/lang/Integer;", "Landroid/view/Display;", "kotlin.jvm.PlatformType", "display", "Landroid/view/Display;", "displayOrientation", "Z", "lastOnConfigListener", "Lcom/finogeeks/lib/applet/camera/virtual/VirtualCamera1$OnConfigListener;", "previewTexture", "Landroid/graphics/SurfaceTexture;", "supportedCameraIds", "Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera$AvailableCameraIds;", "getSupportedCameraIds", "Companion", "OnConfigListener", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VirtualCamera1 implements IVirtualCamera<Integer> {
    private static final List<String> l;
    private final Display a;
    private final Handler b;
    private Camera c;
    private SurfaceTexture d;
    private int e;
    private b f;
    private boolean g;
    private final Runnable h;
    private final c i;
    private final IVirtualCamera.a<Integer> j;
    private int k;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.i.b$a */
    /* JADX INFO: compiled from: VirtualCamera1.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.i.b$b */
    /* JADX INFO: compiled from: VirtualCamera1.kt */
    public interface b {
        void a(Camera.Parameters parameters);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.i.b$c */
    /* JADX INFO: compiled from: VirtualCamera1.kt */
    public static final class c implements Camera.AutoFocusCallback {
        c() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            if (VirtualCamera1.this.e()) {
                VirtualCamera1.this.b.postDelayed(VirtualCamera1.this.h, 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.i.b$d */
    /* JADX INFO: compiled from: VirtualCamera1.kt */
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Camera camera;
            if (VirtualCamera1.this.e() && (camera = VirtualCamera1.this.c) != null) {
                camera.autoFocus(VirtualCamera1.this.i);
            }
        }
    }

    public VirtualCamera1(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
        }
        this.a = ((WindowManager) systemService).getDefaultDisplay();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            Intrinsics.throwNpe();
        }
        this.b = new Handler(looperMyLooper);
        this.h = new d();
        this.i = new c();
        this.j = i();
        this.k = -1;
    }

    private final IVirtualCamera.a<Integer> i() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < numberOfCameras; i3++) {
            Camera.getCameraInfo(i3, cameraInfo);
            int i4 = cameraInfo.facing;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i >= 0 && i2 >= 0) {
                        break;
                    }
                } else {
                    i = i3;
                }
            } else {
                i2 = i3;
            }
        }
        return new IVirtualCamera.a<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    private final synchronized void j() {
        try {
            this.b.removeCallbacks(this.h);
            Camera camera = this.c;
            if (camera != null) {
                camera.stopPreview();
            }
            Camera camera2 = this.c;
            if (camera2 != null) {
                camera2.release();
            }
            this.c = null;
        } catch (Throwable th) {
            try {
                FLog.d$default("VirtualCamera1", "drawFrame e.message=" + th.getMessage(), null, 4, null);
                th.printStackTrace();
                this.c = null;
            } catch (Throwable th2) {
                this.c = null;
                throw th2;
            }
        }
    }

    public boolean e() {
        return this.c != null;
    }

    public void f() {
        if (e()) {
            j();
        }
        this.g = true;
    }

    public void g() {
        a(a().intValue(), this.f);
        this.g = false;
    }

    public void h() {
        j();
        this.k = -1;
        this.f = null;
    }

    @Override // com.finogeeks.lib.applet.camera.virtual.IVirtualCamera
    public IVirtualCamera.a<Integer> b() {
        return this.j;
    }

    public boolean c() {
        return IVirtualCamera.c.a(this);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getG() {
        return this.g;
    }

    public boolean a(int i) {
        return IVirtualCamera.c.a(this, Integer.valueOf(i));
    }

    public void b(int i) {
        Camera camera = this.c;
        if (camera != null) {
            try {
                Camera.Parameters p = camera.getParameters();
                Intrinsics.checkExpressionValueIsNotNull(p, "p");
                int iCoerceAtMost = RangesKt.coerceAtMost(i, p.getMaxZoom());
                if (p.getZoom() == iCoerceAtMost) {
                    return;
                }
                if (p.isSmoothZoomSupported()) {
                    try {
                        camera.stopPreview();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    try {
                        camera.startSmoothZoom(iCoerceAtMost);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    try {
                        camera.startPreview();
                        return;
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                        return;
                    }
                }
                if (p.isZoomSupported()) {
                    p.setZoom(iCoerceAtMost);
                    camera.setParameters(p);
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        }
    }

    static {
        new a(null);
        l = CollectionsKt.listOf((Object[]) new String[]{"continuous-video", "continuous-picture", "auto", "infinity", "fixed"});
    }

    @Override // com.finogeeks.lib.applet.camera.virtual.IVirtualCamera
    public /* bridge */ /* synthetic */ boolean a(Integer num) {
        return a(num.intValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.finogeeks.lib.applet.camera.virtual.IVirtualCamera
    public Integer a() {
        return Integer.valueOf(this.k);
    }

    public void a(int i, Object obj) {
        if (obj != null && !(obj instanceof b)) {
            throw new IllegalStateException("Only accept OnConfigListener as config parameter");
        }
        this.k = i;
        if (e()) {
            j();
        }
        if (!(obj instanceof b)) {
            obj = null;
        }
        a(i, (b) obj);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007c A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:4:0x0002, B:6:0x000a, B:11:0x0015, B:12:0x0018, B:13:0x0022, B:15:0x0026, B:16:0x0029, B:18:0x002d, B:19:0x0032, B:21:0x0043, B:22:0x0046, B:24:0x004a, B:25:0x004d, B:27:0x0053, B:29:0x005a, B:31:0x0060, B:34:0x006c, B:36:0x0072, B:41:0x0083, B:38:0x007c, B:40:0x0080), top: B:53:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0080 A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:4:0x0002, B:6:0x000a, B:11:0x0015, B:12:0x0018, B:13:0x0022, B:15:0x0026, B:16:0x0029, B:18:0x002d, B:19:0x0032, B:21:0x0043, B:22:0x0046, B:24:0x004a, B:25:0x004d, B:27:0x0053, B:29:0x005a, B:31:0x0060, B:34:0x006c, B:36:0x0072, B:41:0x0083, B:38:0x007c, B:40:0x0080), top: B:53:0x0002 }] */
    private final synchronized void a(int i, b bVar) {
        Camera camera;
        try {
            Camera cameraOpen = Camera.open(i);
            this.c = cameraOpen;
            Camera.Parameters parameters = cameraOpen != null ? cameraOpen.getParameters() : null;
            if (parameters != null) {
                if (bVar != null) {
                    bVar.a(parameters);
                }
                parameters.setFocusMode(a(parameters));
                parameters.setZoom(0);
            }
            Camera camera2 = this.c;
            if (camera2 != null) {
                camera2.setParameters(parameters);
            }
            Camera camera3 = this.c;
            if (camera3 != null) {
                camera3.setPreviewTexture(this.d);
            }
            Display display = this.a;
            Intrinsics.checkExpressionValueIsNotNull(display, "display");
            int iA = com.finogeeks.lib.applet.camera.h.a.a(display, i);
            this.e = iA;
            Camera camera4 = this.c;
            if (camera4 != null) {
                camera4.setDisplayOrientation(iA);
            }
            Camera camera5 = this.c;
            if (camera5 != null) {
                camera5.startPreview();
            }
            this.g = false;
            Camera camera6 = this.c;
            if (camera6 != null) {
                camera6.autoFocus(this.i);
            }
            if (!Intrinsics.areEqual(parameters != null ? parameters.getFocusMode() : null, "continuous-video")) {
                camera = this.c;
                if (camera != null) {
                    camera.cancelAutoFocus();
                }
            } else {
                if (!Intrinsics.areEqual(parameters != null ? parameters.getFocusMode() : null, "continuous-picture")) {
                    camera = this.c;
                    if (camera != null) {
                        camera.cancelAutoFocus();
                    }
                }
            }
            this.f = bVar;
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.w("VirtualCamera1", null, th);
        }
    }

    private final String a(Camera.Parameters parameters) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        String focusMode = supportedFocusModes.get(0);
        for (String str : l) {
            if (supportedFocusModes.contains(str)) {
                focusMode = str;
                break;
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(focusMode, "focusMode");
        return focusMode;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a A[Catch: Exception -> 0x0066, TRY_LEAVE, TryCatch #0 {Exception -> 0x0066, blocks: (B:20:0x0036, B:22:0x003f, B:24:0x0045, B:26:0x004f, B:28:0x005a), top: B:34:0x0036 }] */
    public void a(String flashMode) {
        String str;
        Camera.Parameters p;
        Boolean boolValueOf;
        List<String> supportedFlashModes;
        Intrinsics.checkParameterIsNotNull(flashMode, "flashMode");
        Camera camera = this.c;
        if (camera != null) {
            int iHashCode = flashMode.hashCode();
            try {
                if (iHashCode == 3551) {
                    flashMode.equals(DebugKt.DEBUG_PROPERTY_VALUE_ON);
                } else {
                    if (iHashCode == 109935) {
                        str = DebugKt.DEBUG_PROPERTY_VALUE_OFF;
                        if (!flashMode.equals(DebugKt.DEBUG_PROPERTY_VALUE_OFF)) {
                        }
                    } else if (iHashCode == 110547964) {
                        str = "torch";
                        if (!flashMode.equals("torch")) {
                        }
                    }
                    p = camera.getParameters();
                    camera.stopPreview();
                    if (p != null || (supportedFlashModes = p.getSupportedFlashModes()) == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(supportedFlashModes.contains(str));
                    }
                    if (Intrinsics.areEqual((Object) boolValueOf, (Object) true)) {
                        Intrinsics.checkExpressionValueIsNotNull(p, "p");
                        p.setFlashMode(str);
                        camera.setParameters(p);
                    }
                    camera.startPreview();
                }
                p = camera.getParameters();
                camera.stopPreview();
                if (p != null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual((Object) boolValueOf, (Object) true)) {
                    Intrinsics.checkExpressionValueIsNotNull(p, "p");
                    p.setFlashMode(str);
                    camera.setParameters(p);
                }
            } catch (Exception e) {
                FLog.e$default("VirtualCamera1", "setFlashMode error: " + e.getMessage(), null, 4, null);
            }
            str = "auto";
            camera.startPreview();
        }
    }

    public void a(SurfaceTexture texture) {
        Intrinsics.checkParameterIsNotNull(texture, "texture");
        this.d = texture;
    }
}
