package com.finogeeks.lib.applet.camera.surface;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import com.huawei.hms.network.embedded.c0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: GLSurface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0001=B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0014\u001a\u00020\b2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0011¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00162\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0017J.\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0011¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\nJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\nJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\nR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R(\u0010$\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001f\u001a\u0004\b2\u00103R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R$\u00108\u001a\u0002052\u0006\u0010#\u001a\u0002058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00107\u001a\u0004\b8\u00109R\u0014\u0010:\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<¨\u0006>"}, d2 = {"Lcom/finogeeks/lib/applet/camera/surface/GLSurface;", "", "Landroid/view/Surface;", c0.j, "Landroid/opengl/EGLContext;", "sharedContext", "<init>", "(Landroid/view/Surface;Landroid/opengl/EGLContext;)V", "", "createEGL", "()V", "destroyEGL", "onRelease", "", "delay", "postRender", "(J)V", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "task", "queue", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Runnable;", "(Ljava/lang/Runnable;J)V", "queueDelayed", "(JLkotlin/jvm/functions/Function1;)V", "render", "start", "stop", "Landroid/opengl/EGLDisplay;", "display$delegate", "Lkotlin/Lazy;", "getDisplay", "()Landroid/opengl/EGLDisplay;", "display", "<set-?>", "eglContext", "Landroid/opengl/EGLContext;", "getEglContext", "()Landroid/opengl/EGLContext;", "Landroid/opengl/EGLSurface;", "eglSurface", "Landroid/opengl/EGLSurface;", "Landroid/os/Handler;", "glHandler$delegate", "getGlHandler", "()Landroid/os/Handler;", "glHandler", "Landroid/os/HandlerThread;", "glThread$delegate", "getGlThread", "()Landroid/os/HandlerThread;", "glThread", "", "isPendingRendering", "Z", "isStarted", "()Z", "renderTask", "Ljava/lang/Runnable;", "Landroid/view/Surface;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class GLSurface {
    static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GLSurface.class), "glThread", "getGlThread()Landroid/os/HandlerThread;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GLSurface.class), "glHandler", "getGlHandler()Landroid/os/Handler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GLSurface.class), "display", "getDisplay()Landroid/opengl/EGLDisplay;"))};
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private EGLSurface d;
    private EGLContext e;
    private volatile boolean f;
    private volatile boolean g;
    private final Surface h;
    private final EGLContext i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.b$a */
    /* JADX INFO: compiled from: GLSurface.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.b$b */
    /* JADX INFO: compiled from: GLSurface.kt */
    static final class b extends Lambda implements Function0<EGLDisplay> {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final EGLDisplay invoke() {
            return EGL14.eglGetDisplay(0);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.b$c */
    /* JADX INFO: compiled from: GLSurface.kt */
    static final class c extends Lambda implements Function0<Handler> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(GLSurface.this.k().getLooper());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.b$d */
    /* JADX INFO: compiled from: GLSurface.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/camera/surface/GLSurface$glThread$2$1", "invoke", "()Lcom/finogeeks/lib/applet/camera/surface/GLSurface$glThread$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class d extends Lambda implements Function0<a> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.b$d$a */
        /* JADX INFO: compiled from: GLSurface.kt */
        public static final class a extends HandlerThread {
            a(String str) {
                super(str);
            }

            @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                GLSurface.this.c();
                GLSurface.this.h();
            }
        }

        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a("GL-" + GLSurface.this.hashCode());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.b$e */
    /* JADX INFO: compiled from: GLSurface.kt */
    static final class e implements Runnable {
        final /* synthetic */ Function1 c;

        e(Function1 function1) {
            this.c = function1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (GLSurface.this.getG()) {
                this.c.invoke(GLSurface.this);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.b$f */
    /* JADX INFO: compiled from: GLSurface.kt */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLSurface.this.f = false;
            EGL14.eglSwapBuffers(GLSurface.this.i(), GLSurface.this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.b$g */
    /* JADX INFO: compiled from: GLSurface.kt */
    static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLSurface.this.g();
        }
    }

    static {
        new a(null);
    }

    public GLSurface(Surface source, EGLContext eGLContext) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        this.h = source;
        this.i = eGLContext;
        this.a = LazyKt.lazy(new d());
        this.b = LazyKt.lazy(new c());
        this.c = LazyKt.lazy(b.b);
        new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        int[] iArr = new int[2];
        EGL14.eglInitialize(i(), iArr, 0, iArr, 1);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(i(), new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.d = EGL14.eglCreateWindowSurface(i(), eGLConfig, this.h, new int[]{12344}, 0);
        EGLDisplay eGLDisplayI = i();
        EGLContext eGLContext = this.i;
        if (eGLContext == null) {
            eGLContext = EGL14.EGL_NO_CONTEXT;
        }
        this.e = EGL14.eglCreateContext(eGLDisplayI, eGLConfig, eGLContext, new int[]{12440, 2, 12344}, 0);
        EGLDisplay eGLDisplayI2 = i();
        EGLSurface eGLSurface = this.d;
        EGL14.eglMakeCurrent(eGLDisplayI2, eGLSurface, eGLSurface, this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        EGL14.eglDestroySurface(i(), this.d);
        EGLDisplay eGLDisplayI = i();
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplayI, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroyContext(i(), this.e);
        EGL14.eglTerminate(i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGLDisplay i() {
        Lazy lazy = this.c;
        KProperty kProperty = j[2];
        return (EGLDisplay) lazy.getValue();
    }

    private final Handler j() {
        Lazy lazy = this.b;
        KProperty kProperty = j[1];
        return (Handler) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HandlerThread k() {
        Lazy lazy = this.a;
        KProperty kProperty = j[0];
        return (HandlerThread) lazy.getValue();
    }

    public void c() {
    }

    public void f() {
        k().quit();
        this.g = false;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    public final void d() {
        if (!Intrinsics.areEqual(Looper.myLooper(), k().getLooper())) {
            throw new IllegalStateException("Must call in Thread " + k().getName());
        }
        if (this.g) {
            EGL14.eglSwapBuffers(i(), this.d);
        }
    }

    public void e() {
        k().start();
        j().post(new g());
        this.g = true;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EGLContext getE() {
        return this.e;
    }

    public final void a(Function1<? super GLSurface, Unit> task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        if (this.g) {
            j().post(new e(task));
        }
    }

    public /* synthetic */ GLSurface(Surface surface, EGLContext eGLContext, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(surface, (i & 2) != 0 ? null : eGLContext);
    }
}
