package com.finogeeks.lib.applet.camera.surface;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import com.finogeeks.lib.applet.camera.d.f;
import com.finogeeks.lib.applet.utils.z0;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CameraPreviewSurface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002,-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\nJ\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\fR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R(\u0010&\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/finogeeks/lib/applet/camera/surface/CameraPreviewSurface;", "Lcom/finogeeks/lib/applet/camera/surface/GLSurface;", "Landroid/view/Surface;", "surface", "<init>", "(Landroid/view/Surface;)V", "Lcom/finogeeks/lib/applet/camera/surface/CameraPreviewSurface$Callback;", "callback", "", "addCallback", "(Lcom/finogeeks/lib/applet/camera/surface/CameraPreviewSurface$Callback;)V", "drawFrame", "()V", "Lcom/finogeeks/lib/applet/utils/Size;", "getInputSize", "()Lcom/finogeeks/lib/applet/utils/Size;", "getOutputSize", "onRelease", "removeCallback", "", "width", "height", "setInputSize", "(II)V", "setOutputSize", "start", "stop", "Ljava/util/concurrent/CopyOnWriteArrayList;", "callbacks", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/finogeeks/lib/applet/camera/surface/SizedFullFrameRect;", "frameDrawer", "Lcom/finogeeks/lib/applet/camera/surface/SizedFullFrameRect;", "", "frameMatrix", "[F", "Landroid/graphics/SurfaceTexture;", "<set-?>", "surfaceTexture", "Landroid/graphics/SurfaceTexture;", "getSurfaceTexture", "()Landroid/graphics/SurfaceTexture;", "textureId", "I", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CameraPreviewSurface extends GLSurface {
    private SizedFullFrameRect k;
    private int l;
    private SurfaceTexture m;
    private final float[] n;
    private final CopyOnWriteArrayList<a> o;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.a$a */
    /* JADX INFO: compiled from: CameraPreviewSurface.kt */
    public interface a {
        void a(int i, float[] fArr, long j);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.a$b */
    /* JADX INFO: compiled from: CameraPreviewSurface.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.a$c */
    /* JADX INFO: compiled from: CameraPreviewSurface.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/camera/surface/GLSurface;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function1<GLSurface, Unit> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.a$c$a */
        /* JADX INFO: compiled from: CameraPreviewSurface.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/graphics/SurfaceTexture;", "kotlin.jvm.PlatformType", "onFrameAvailable"}, k = 3, mv = {1, 1, 16})
        static final class a implements SurfaceTexture.OnFrameAvailableListener {
            final /* synthetic */ GLSurface b;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.a$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CameraPreviewSurface.kt */
            static final class C0051a extends Lambda implements Function1<GLSurface, Unit> {
                C0051a() {
                    super(1);
                }

                public final void a(GLSurface receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    CameraPreviewSurface.this.j();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(GLSurface gLSurface) {
                    a(gLSurface);
                    return Unit.INSTANCE;
                }
            }

            a(GLSurface gLSurface) {
                this.b = gLSurface;
            }

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                if (this.b.getG()) {
                    this.b.a(new C0051a());
                }
            }
        }

        c() {
            super(1);
        }

        public final void a(GLSurface receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            CameraPreviewSurface.this.k = new SizedFullFrameRect("preview", new f(f.b.TEXTURE_EXT));
            CameraPreviewSurface cameraPreviewSurface = CameraPreviewSurface.this;
            SizedFullFrameRect sizedFullFrameRect = cameraPreviewSurface.k;
            if (sizedFullFrameRect == null) {
                Intrinsics.throwNpe();
            }
            cameraPreviewSurface.l = sizedFullFrameRect.a();
            CameraPreviewSurface cameraPreviewSurface2 = CameraPreviewSurface.this;
            cameraPreviewSurface2.m = new SurfaceTexture(cameraPreviewSurface2.l);
            SurfaceTexture m = CameraPreviewSurface.this.getM();
            if (m != null) {
                m.setOnFrameAvailableListener(new a(receiver));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GLSurface gLSurface) {
            a(gLSurface);
            return Unit.INSTANCE;
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPreviewSurface(Surface surface) {
        super(surface, null, 2, null);
        Intrinsics.checkParameterIsNotNull(surface, "surface");
        this.l = -1;
        this.n = new float[16];
        this.o = new CopyOnWriteArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (getG()) {
            SurfaceTexture surfaceTexture = this.m;
            if (surfaceTexture != null) {
                surfaceTexture.updateTexImage();
            }
            SurfaceTexture surfaceTexture2 = this.m;
            if (surfaceTexture2 != null) {
                surfaceTexture2.getTransformMatrix(this.n);
            }
            SizedFullFrameRect sizedFullFrameRect = this.k;
            if (sizedFullFrameRect != null) {
                sizedFullFrameRect.a(this.l, this.n);
            }
            d();
            if (!this.o.isEmpty()) {
                for (a aVar : this.o) {
                    int i = this.l;
                    float[] fArr = this.n;
                    SurfaceTexture surfaceTexture3 = this.m;
                    Long lValueOf = surfaceTexture3 != null ? Long.valueOf(surfaceTexture3.getTimestamp()) : null;
                    if (lValueOf == null) {
                        Intrinsics.throwNpe();
                    }
                    aVar.a(i, fArr, lValueOf.longValue());
                }
            }
        }
    }

    @Override // com.finogeeks.lib.applet.camera.surface.GLSurface
    public void e() {
        super.e();
        a(new c());
    }

    @Override // com.finogeeks.lib.applet.camera.surface.GLSurface
    public void f() {
        SurfaceTexture surfaceTexture = this.m;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        this.o.clear();
        super.f();
    }

    public final z0 g() {
        com.finogeeks.lib.applet.camera.surface.e.a c2;
        z0 z0VarB;
        SizedFullFrameRect sizedFullFrameRect = this.k;
        return (sizedFullFrameRect == null || (c2 = sizedFullFrameRect.getC()) == null || (z0VarB = c2.b()) == null) ? new z0(0, 0) : z0VarB;
    }

    public final z0 h() {
        com.finogeeks.lib.applet.camera.surface.e.a d;
        z0 z0VarB;
        SizedFullFrameRect sizedFullFrameRect = this.k;
        return (sizedFullFrameRect == null || (d = sizedFullFrameRect.getD()) == null || (z0VarB = d.b()) == null) ? new z0(0, 0) : z0VarB;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final SurfaceTexture getM() {
        return this.m;
    }

    public final void b(int i, int i2) {
        SizedFullFrameRect sizedFullFrameRect = this.k;
        if (sizedFullFrameRect != null) {
            sizedFullFrameRect.b(i, i2);
        }
    }

    @Override // com.finogeeks.lib.applet.camera.surface.GLSurface
    public void c() {
        GLES20.glDeleteTextures(1, new int[]{this.l}, 0);
        SurfaceTexture surfaceTexture = this.m;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.m = null;
        SizedFullFrameRect sizedFullFrameRect = this.k;
        if (sizedFullFrameRect != null) {
            sizedFullFrameRect.a(true);
        }
        this.k = null;
    }

    public final void b(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.o.remove(callback);
    }

    public final void a(int i, int i2) {
        SizedFullFrameRect sizedFullFrameRect = this.k;
        if (sizedFullFrameRect != null) {
            sizedFullFrameRect.a(i, i2);
        }
    }

    public final void a(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (this.o.contains(callback)) {
            return;
        }
        this.o.add(callback);
    }
}
