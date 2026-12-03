package com.finogeeks.lib.applet.camera.realistic;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.camera.FinCameraManager;
import com.finogeeks.lib.applet.model.CameraParams;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.page.OnPageDisplayListener;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.finogeeks.lib.applet.utils.z0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CameraView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\r*\u0001)\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u000234B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/finogeeks/lib/applet/camera/realistic/CameraView;", "Landroid/view/SurfaceView;", "Lcom/finogeeks/lib/applet/camera/SurfaceProvider;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/model/CameraParams;", "startParams", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/model/CameraParams;)V", "Landroid/view/Surface;", "getSurface", "()Landroid/view/Surface;", "", "onAttachedToWindow", "()V", "onDetachedFromWindowByDestroy", "Lcom/finogeeks/lib/applet/utils/Size;", "getOutputSize", "()Lcom/finogeeks/lib/applet/utils/Size;", "getSize", "", "width", "height", "setOutputSize", "(II)V", "Lcom/finogeeks/lib/applet/camera/realistic/CameraView$StateCallback;", "callback", "setStateCallback", "(Lcom/finogeeks/lib/applet/camera/realistic/CameraView$StateCallback;)V", "Lcom/finogeeks/lib/applet/camera/realistic/RealisticCamera1;", "camera$delegate", "Lkotlin/Lazy;", "getCamera", "()Lcom/finogeeks/lib/applet/camera/realistic/RealisticCamera1;", UserMessageType.CAMERA, "Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "cameraManager$delegate", "getCameraManager", "()Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "cameraManager", "com/finogeeks/lib/applet/camera/realistic/CameraView$onPageDisplayListener$2$1", "onPageDisplayListener$delegate", "getOnPageDisplayListener", "()Lcom/finogeeks/lib/applet/camera/realistic/CameraView$onPageDisplayListener$2$1;", "onPageDisplayListener", "outputSize", "Lcom/finogeeks/lib/applet/utils/Size;", "Lcom/finogeeks/lib/applet/page/PageCore;", "stateCallback", "Lcom/finogeeks/lib/applet/camera/realistic/CameraView$StateCallback;", "Companion", "StateCallback", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CameraView extends SurfaceView implements com.finogeeks.lib.applet.camera.c, ViewAttachLifecycleListener {
    static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraView.class), "cameraManager", "getCameraManager()Lcom/finogeeks/lib/applet/camera/FinCameraManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraView.class), UserMessageType.CAMERA, "getCamera()Lcom/finogeeks/lib/applet/camera/realistic/RealisticCamera1;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraView.class), "onPageDisplayListener", "getOnPageDisplayListener()Lcom/finogeeks/lib/applet/camera/realistic/CameraView$onPageDisplayListener$2$1;"))};
    private final Lazy b;
    private final Lazy c;
    private c d;
    private z0 e;
    private final Lazy f;
    private final PageCore g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.a$a */
    /* JADX INFO: compiled from: CameraView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/finogeeks/lib/applet/camera/realistic/CameraView$1", "Landroid/view/SurfaceHolder$Callback;", "surfaceChanged", "", "holder", "Landroid/view/SurfaceHolder;", "format", "", "width", "height", "surfaceCreated", "surfaceDestroyed", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class a implements SurfaceHolder.Callback {
        final /* synthetic */ CameraParams c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CameraView.kt */
        public static final class C0049a implements IRealisticCamera.f {
            C0049a() {
            }

            @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera.f
            public void a(IRealisticCamera.a status) {
                Intrinsics.checkParameterIsNotNull(status, "status");
                c cVar = CameraView.this.d;
                if (cVar != null) {
                    cVar.a(CameraView.this.getCamera(), status);
                }
            }
        }

        a(CameraParams cameraParams) {
            this.c = cameraParams;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            CameraView.this.getCamera().a(Intrinsics.areEqual(this.c.getDevicePositionCompat(), CameraParams.DEVICE_POSITION_FACING_FRONT) ? CameraView.this.getCamera().b().b().intValue() : CameraView.this.getCamera().b().a().intValue(), new IRealisticCamera.a(this.c.getResolutionCompat(), this.c.getMode(), this.c.getFlash(), this.c.getFrameSize()), new C0049a());
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            CameraView.this.getCamera().pause();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.a$b */
    /* JADX INFO: compiled from: CameraView.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.a$c */
    /* JADX INFO: compiled from: CameraView.kt */
    public interface c {
        void a(IRealisticCamera<?> iRealisticCamera, IRealisticCamera.a aVar);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.a$d */
    /* JADX INFO: compiled from: CameraView.kt */
    static final class d extends Lambda implements Function0<RealisticCamera1> {
        final /* synthetic */ CameraParams c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(CameraParams cameraParams) {
            super(0);
            this.c = cameraParams;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final RealisticCamera1 invoke() {
            Context context = CameraView.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RealisticCamera1 realisticCamera1 = new RealisticCamera1(context, CameraView.this);
            realisticCamera1.a(R.id.fin_applet_camera_id, this.c.getCameraId());
            realisticCamera1.a(R.id.fin_applet_camera_webview_id, Integer.valueOf(this.c.getWebviewId()));
            realisticCamera1.a(R.id.fin_applet_camera_page_core_id, Integer.valueOf(CameraView.this.g.getPageCoreId()));
            return realisticCamera1;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.a$e */
    /* JADX INFO: compiled from: CameraView.kt */
    static final class e extends Lambda implements Function0<FinCameraManager> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinCameraManager invoke() {
            return FinCameraManager.h.a(CameraView.this.g.getE0());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.a$f */
    /* JADX INFO: compiled from: CameraView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/camera/realistic/CameraView$onPageDisplayListener$2$1", "invoke", "()Lcom/finogeeks/lib/applet/camera/realistic/CameraView$onPageDisplayListener$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function0<a> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.a$f$a */
        /* JADX INFO: compiled from: CameraView.kt */
        public static final class a implements OnPageDisplayListener {
            a() {
            }

            @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
            public void a() {
                OnPageDisplayListener.a.b(this);
            }

            @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
            public void b() {
                OnPageDisplayListener.a.c(this);
            }

            @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
            public void c() {
                OnPageDisplayListener.a.a(this);
            }

            @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
            public void a(String closeType) {
                Intrinsics.checkParameterIsNotNull(closeType, "closeType");
                OnPageDisplayListener.a.a(this, closeType);
                CameraView.this.getCamera().pause();
            }

            @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
            public void b(String openType) {
                Intrinsics.checkParameterIsNotNull(openType, "openType");
                OnPageDisplayListener.a.b(this, openType);
                if (CameraView.this.getCamera().c()) {
                    CameraView.this.getCamera().resume();
                }
            }
        }

        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraView(PageCore pageCore, CameraParams startParams) {
        super(pageCore.getContext());
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(startParams, "startParams");
        this.g = pageCore;
        this.b = LazyKt.lazy(new e());
        this.c = LazyKt.lazy(new d(startParams));
        this.f = LazyKt.lazy(new f());
        ViewAttachLifecycleListener.a.a(this, pageCore);
        getHolder().addCallback(new a(startParams));
        pageCore.a(getOnPageDisplayListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RealisticCamera1 getCamera() {
        Lazy lazy = this.c;
        KProperty kProperty = h[1];
        return (RealisticCamera1) lazy.getValue();
    }

    private final FinCameraManager getCameraManager() {
        Lazy lazy = this.b;
        KProperty kProperty = h[0];
        return (FinCameraManager) lazy.getValue();
    }

    private final f.a getOnPageDisplayListener() {
        Lazy lazy = this.f;
        KProperty kProperty = h[2];
        return (f.a) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.camera.c
    public z0 getOutputSize() {
        z0 z0Var = this.e;
        return z0Var != null ? z0Var : getSize();
    }

    @Override // com.finogeeks.lib.applet.camera.c
    public z0 getSize() {
        return new z0(getWidth(), getHeight());
    }

    @Override // com.finogeeks.lib.applet.camera.c
    public Surface getSurface() {
        SurfaceHolder holder = getHolder();
        Intrinsics.checkExpressionValueIsNotNull(holder, "holder");
        Surface surface = holder.getSurface();
        Intrinsics.checkExpressionValueIsNotNull(surface, "holder.surface");
        return surface;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getCameraManager().a(getCamera());
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        this.g.b(getOnPageDisplayListener());
        getCamera().stop();
        getCameraManager().b(getCamera());
    }

    public final void setStateCallback(c callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.d = callback;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    @Override // com.finogeeks.lib.applet.camera.c
    public void a(int i, int i2) {
        this.e = new z0(i, i2);
    }
}
