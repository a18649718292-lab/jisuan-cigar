package com.finogeeks.lib.applet.camera.surface;

import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.finogeeks.lib.applet.camera.d.f;
import com.finogeeks.lib.applet.camera.d.g;
import com.finogeeks.lib.applet.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SharedSurface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/finogeeks/lib/applet/camera/surface/SharedSurface;", "Lcom/finogeeks/lib/applet/camera/surface/CameraPreviewSurface$Callback;", "Landroid/view/Surface;", "surface", "<init>", "(Landroid/view/Surface;)V", "Lcom/finogeeks/lib/applet/camera/surface/CameraPreviewSurface;", "glSurface", "Lcom/finogeeks/lib/applet/utils/Size;", "outputSize", "Landroid/os/Handler;", "attachTo", "(Lcom/finogeeks/lib/applet/camera/surface/CameraPreviewSurface;Lcom/finogeeks/lib/applet/utils/Size;)Landroid/os/Handler;", "", "detach", "()V", "", "isAttached", "()Z", "", "textureId", "", "frameMatrix", "", "timestamp", "onDrawFrame", "(I[FJ)V", "attachedSurface", "Lcom/finogeeks/lib/applet/camera/surface/CameraPreviewSurface;", "Lcom/finogeeks/lib/applet/camera/egl/EglCore;", "eglCore", "Lcom/finogeeks/lib/applet/camera/egl/EglCore;", "sharedHandler", "Landroid/os/Handler;", "Lcom/finogeeks/lib/applet/camera/surface/SizedFullFrameRect;", "sharedScreen", "Lcom/finogeeks/lib/applet/camera/surface/SizedFullFrameRect;", "Landroid/os/HandlerThread;", "sharedThread", "Landroid/os/HandlerThread;", "Landroid/view/Surface;", "Lcom/finogeeks/lib/applet/camera/egl/WindowSurface;", "windowSurface", "Lcom/finogeeks/lib/applet/camera/egl/WindowSurface;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class SharedSurface implements CameraPreviewSurface.a {
    private com.finogeeks.lib.applet.camera.d.b a;
    private g b;
    private HandlerThread c;
    private Handler d;
    private SizedFullFrameRect e;
    private CameraPreviewSurface f;
    private final Surface g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.c$a */
    /* JADX INFO: compiled from: SharedSurface.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.c$b */
    /* JADX INFO: compiled from: SharedSurface.kt */
    public static final class b extends HandlerThread {
        b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            SizedFullFrameRect sizedFullFrameRect = SharedSurface.this.e;
            if (sizedFullFrameRect != null) {
                sizedFullFrameRect.a(true);
            }
            SharedSurface.this.e = null;
            g gVar = SharedSurface.this.b;
            if (gVar != null) {
                gVar.d();
            }
            SharedSurface.this.b = null;
            com.finogeeks.lib.applet.camera.d.b bVar = SharedSurface.this.a;
            if (bVar != null) {
                bVar.a();
            }
            SharedSurface.this.a = null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.c$c */
    /* JADX INFO: compiled from: SharedSurface.kt */
    static final class c implements Runnable {
        final /* synthetic */ CameraPreviewSurface c;
        final /* synthetic */ z0 d;

        c(CameraPreviewSurface cameraPreviewSurface, z0 z0Var) {
            this.c = cameraPreviewSurface;
            this.d = z0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (SharedSurface.this.g.isValid()) {
                SharedSurface.this.a = new com.finogeeks.lib.applet.camera.d.b(this.c.getE(), 1);
                SharedSurface sharedSurface = SharedSurface.this;
                com.finogeeks.lib.applet.camera.d.b bVar = sharedSurface.a;
                if (bVar == null) {
                    Intrinsics.throwNpe();
                }
                sharedSurface.b = new g(bVar, SharedSurface.this.g, false);
                g gVar = SharedSurface.this.b;
                if (gVar != null) {
                    gVar.a();
                }
                SharedSurface.this.e = new SizedFullFrameRect("share", new f(f.b.TEXTURE_EXT));
                z0 z0VarG = this.c.g();
                SizedFullFrameRect sizedFullFrameRect = SharedSurface.this.e;
                if (sizedFullFrameRect != null) {
                    sizedFullFrameRect.a(z0VarG.c().intValue(), z0VarG.b().intValue());
                }
                z0 z0VarH = this.d;
                if (z0VarH == null) {
                    z0VarH = this.c.h();
                }
                SizedFullFrameRect sizedFullFrameRect2 = SharedSurface.this.e;
                if (sizedFullFrameRect2 != null) {
                    sizedFullFrameRect2.b(z0VarH.c().intValue(), z0VarH.b().intValue());
                }
                this.c.a(SharedSurface.this);
                SharedSurface.this.f = this.c;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.c$d */
    /* JADX INFO: compiled from: SharedSurface.kt */
    static final class d implements Runnable {
        final /* synthetic */ long c;
        final /* synthetic */ int d;
        final /* synthetic */ float[] e;

        d(long j, int i, float[] fArr) {
            this.c = j;
            this.d = i;
            this.e = fArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (SharedSurface.this.b()) {
                g gVar = SharedSurface.this.b;
                if (gVar != null) {
                    gVar.a(this.c);
                }
                SizedFullFrameRect sizedFullFrameRect = SharedSurface.this.e;
                if (sizedFullFrameRect != null) {
                    sizedFullFrameRect.a(this.d, this.e);
                }
                g gVar2 = SharedSurface.this.b;
                if (gVar2 != null) {
                    gVar2.c();
                }
            }
        }
    }

    static {
        new a(null);
    }

    public SharedSurface(Surface surface) {
        Intrinsics.checkParameterIsNotNull(surface, "surface");
        this.g = surface;
    }

    public final boolean b() {
        return this.f != null;
    }

    public static /* synthetic */ Handler a(SharedSurface sharedSurface, CameraPreviewSurface cameraPreviewSurface, z0 z0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z0Var = null;
        }
        return sharedSurface.a(cameraPreviewSurface, z0Var);
    }

    public final Handler a(CameraPreviewSurface glSurface, z0 z0Var) {
        Intrinsics.checkParameterIsNotNull(glSurface, "glSurface");
        b bVar = new b("SharedSurfaceThread");
        this.c = bVar;
        bVar.start();
        HandlerThread handlerThread = this.c;
        if (handlerThread == null) {
            Intrinsics.throwNpe();
        }
        Handler handler = new Handler(handlerThread.getLooper());
        this.d = handler;
        handler.post(new c(glSurface, z0Var));
        Handler handler2 = this.d;
        if (handler2 == null) {
            Intrinsics.throwNpe();
        }
        return handler2;
    }

    public final void a() {
        CameraPreviewSurface cameraPreviewSurface = this.f;
        if (cameraPreviewSurface != null) {
            cameraPreviewSurface.b(this);
        }
        this.f = null;
        SizedFullFrameRect sizedFullFrameRect = this.e;
        if (sizedFullFrameRect != null) {
            sizedFullFrameRect.a(true);
        }
        HandlerThread handlerThread = this.c;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.c = null;
        this.d = null;
    }

    @Override // com.finogeeks.lib.applet.camera.surface.CameraPreviewSurface.a
    public void a(int i, float[] frameMatrix, long j) {
        Handler handler;
        Intrinsics.checkParameterIsNotNull(frameMatrix, "frameMatrix");
        if (b() && (handler = this.d) != null) {
            handler.post(new d(j, i, frameMatrix));
        }
    }
}
