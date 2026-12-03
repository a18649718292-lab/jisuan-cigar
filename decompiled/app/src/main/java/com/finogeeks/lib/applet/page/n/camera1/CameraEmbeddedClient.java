package com.finogeeks.lib.applet.page.n.camera1;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.Surface;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.camera.FinCameraManager;
import com.finogeeks.lib.applet.camera.realistic.IRealisticCamera;
import com.finogeeks.lib.applet.camera.realistic.RealisticCamera1;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.CameraParams;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.page.OnPageDisplayListener;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient;
import com.finogeeks.lib.applet.page.n.embed.EmbeddedManager;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.z0;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CameraEmbeddedClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\n*\u0001C\u0018\u00002\u00020\u00012\u00020\u0002:\u0001KB+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u0016J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R#\u00106\u001a\n 2*\u0004\u0018\u000101018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010;\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010(\u001a\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010<¨\u0006L"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/camera1/CameraEmbeddedClient;", "Lcom/finogeeks/lib/applet/page/components/embed/AbsEmbeddedWidgetClient;", "Lcom/finogeeks/lib/applet/camera/SurfaceProvider;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "", "", "params", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "widget", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)V", "Landroid/view/Surface;", "surface", "", "onSurfaceCreated", "(Landroid/view/Surface;)V", "Landroid/graphics/Rect;", "rect", "onRectChanged", "(Landroid/graphics/Rect;)V", "onDestroy", "()V", "getSurface", "()Landroid/view/Surface;", "createCamera", "Lcom/finogeeks/lib/applet/utils/Size;", "getOutputSize", "()Lcom/finogeeks/lib/applet/utils/Size;", "getSize", "getViewId", "()Ljava/lang/String;", "requestCameraIfReady", "", "width", "height", "setOutputSize", "(II)V", "Lcom/finogeeks/lib/applet/camera/realistic/RealisticCamera1;", "camera$delegate", "Lkotlin/Lazy;", "getCamera", "()Lcom/finogeeks/lib/applet/camera/realistic/RealisticCamera1;", UserMessageType.CAMERA, "Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "cameraManager$delegate", "getCameraManager", "()Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "cameraManager", "Lcom/finogeeks/lib/applet/model/CameraParams;", "kotlin.jvm.PlatformType", "cameraParams$delegate", "getCameraParams", "()Lcom/finogeeks/lib/applet/model/CameraParams;", "cameraParams", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", com.umeng.analytics.pro.f.X, "frameRect", "Landroid/graphics/Rect;", "frameSurface", "Landroid/view/Surface;", "", "isCameraCreated", "Z", "isCameraRequested", "com/finogeeks/lib/applet/page/components/camera1/CameraEmbeddedClient$onPageCoreDisplayListener$2$1", "onPageCoreDisplayListener$delegate", "getOnPageCoreDisplayListener", "()Lcom/finogeeks/lib/applet/page/components/camera1/CameraEmbeddedClient$onPageCoreDisplayListener$2$1;", "onPageCoreDisplayListener", "outputSize", "Lcom/finogeeks/lib/applet/utils/Size;", "pendingFrameRect", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CameraEmbeddedClient extends AbsEmbeddedWidgetClient implements com.finogeeks.lib.applet.camera.c {
    static final /* synthetic */ KProperty[] n = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraEmbeddedClient.class), "cameraManager", "getCameraManager()Lcom/finogeeks/lib/applet/camera/FinCameraManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraEmbeddedClient.class), "cameraParams", "getCameraParams()Lcom/finogeeks/lib/applet/model/CameraParams;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraEmbeddedClient.class), UserMessageType.CAMERA, "getCamera()Lcom/finogeeks/lib/applet/camera/realistic/RealisticCamera1;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraEmbeddedClient.class), "onPageCoreDisplayListener", "getOnPageCoreDisplayListener()Lcom/finogeeks/lib/applet/page/components/camera1/CameraEmbeddedClient$onPageCoreDisplayListener$2$1;"))};
    private final Lazy d;
    private final Lazy e;
    private final Rect f;
    private final Rect g;
    private Surface h;
    private z0 i;
    private boolean j;
    private boolean k;
    private final Lazy l;
    private final Lazy m;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$a */
    /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$b */
    /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
    static final class b extends Lambda implements Function0<RealisticCamera1> {
        final /* synthetic */ PageCore c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(PageCore pageCore) {
            super(0);
            this.c = pageCore;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final RealisticCamera1 invoke() {
            RealisticCamera1 realisticCamera1 = new RealisticCamera1(CameraEmbeddedClient.this.i(), CameraEmbeddedClient.this);
            realisticCamera1.a(R.id.fin_applet_camera_id, CameraEmbeddedClient.this.h().getCameraId());
            realisticCamera1.a(R.id.fin_applet_camera_webview_id, Integer.valueOf(CameraEmbeddedClient.this.h().getWebviewId()));
            realisticCamera1.a(R.id.fin_applet_camera_page_core_id, Integer.valueOf(this.c.getPageCoreId()));
            return realisticCamera1;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$c */
    /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
    static final class c extends Lambda implements Function0<FinCameraManager> {
        final /* synthetic */ PageCore b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PageCore pageCore) {
            super(0);
            this.b = pageCore;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinCameraManager invoke() {
            return FinCameraManager.h.a(this.b.getE0());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$d */
    /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
    static final class d extends Lambda implements Function0<CameraParams> {
        final /* synthetic */ Map b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Map map) {
            super(0);
            this.b = map;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CameraParams invoke() {
            return (CameraParams) CommonKt.getGSon().fromJson((String) this.b.get("data"), CameraParams.class);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$e */
    /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
    public static final class e implements IRealisticCamera.f {
        e() {
        }

        @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera.f
        public void a(IRealisticCamera.a status) {
            IRealisticCamera<?> iRealisticCameraA;
            Intrinsics.checkParameterIsNotNull(status, "status");
            PageCore.a(CameraEmbeddedClient.this.getB(), EmbeddedManager.i.b(CameraEmbeddedClient.this.h().getCameraId()), new JSONObject().put("errMsg", "insertCamera:ok").put("maxZoom", Float.valueOf(status.d())).toString(), null, null, 12, null);
            if (status.h()) {
                CameraEmbeddedClient.this.f().a(new SimpleScanListener(CameraEmbeddedClient.this.getB()));
            }
            CameraEmbeddedClient.this.g().a(CameraEmbeddedClient.this.h().getWebviewId(), CameraEmbeddedClient.this.h().getHide());
            if (!CameraEmbeddedClient.this.h().getHide() || (iRealisticCameraA = CameraEmbeddedClient.this.g().a()) == null) {
                return;
            }
            iRealisticCameraA.pause();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$f */
    /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/page/components/camera1/CameraEmbeddedClient$onPageCoreDisplayListener$2$1", "invoke", "()Lcom/finogeeks/lib/applet/page/components/camera1/CameraEmbeddedClient$onPageCoreDisplayListener$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function0<a> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$f$a */
        /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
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
                CameraEmbeddedClient.this.f().pause();
            }

            @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
            public void b(String openType) {
                Intrinsics.checkParameterIsNotNull(openType, "openType");
                OnPageDisplayListener.a.b(this, openType);
                if (CameraEmbeddedClient.this.f().c()) {
                    CameraEmbeddedClient.this.f().resume();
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$g */
    /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class g implements Runnable {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$g$a */
        /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allowed", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ AppletScopeBean c;
            final /* synthetic */ Host d;
            final /* synthetic */ AppletScopeManager e;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
            static final class C0105a extends Lambda implements Function0<Unit> {
                C0105a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    a.this.e.authResultCallback(AppletScopeBean.SCOPE_CAMERA, true);
                    CameraEmbeddedClient.this.e();
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$g$a$b */
            /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
            static final class b extends Lambda implements Function1<String[], Unit> {
                b() {
                    super(1);
                }

                public final void a(String[] it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    a.this.e.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                    PageCore.a(CameraEmbeddedClient.this.getB(), EmbeddedManager.i.b(CameraEmbeddedClient.this.h().getCameraId()), new JSONObject().put("errMsg", "insertCamera:fail unauthorized").toString(), null, null, 12, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                    a(strArr);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.b$g$a$c */
            /* JADX INFO: compiled from: CameraEmbeddedClient.kt */
            static final class c extends Lambda implements Function0<Unit> {
                c() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    a.this.e.authResultCallback("android.permission.CAMERA", false);
                    PageCore.a(CameraEmbeddedClient.this.getB(), EmbeddedManager.i.b(CameraEmbeddedClient.this.h().getCameraId()), new JSONObject().put("errMsg", "insertCamera:fail unauthorized disableauthorized").toString(), null, null, 12, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(AppletScopeBean appletScopeBean, Host host, AppletScopeManager appletScopeManager) {
                super(1);
                this.c = appletScopeBean;
                this.d = host;
                this.e = appletScopeManager;
            }

            public final void a(boolean z) {
                if (!z) {
                    this.e.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                    PageCore.a(CameraEmbeddedClient.this.getB(), EmbeddedManager.i.b(CameraEmbeddedClient.this.h().getCameraId()), new JSONObject().put("errMsg", "insertCamera:fail auth deny").toString(), null, null, 12, null);
                    return;
                }
                String detailDesc = this.c.getDetailDesc(this.d);
                Context contextI = CameraEmbeddedClient.this.i();
                if (contextI == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                }
                PermissionKt.askForPermissions((Activity) contextI, detailDesc, "android.permission.CAMERA").onGranted(new C0105a()).onDenied(new b()).onDisallowByApplet((Function0<Unit>) new c()).go();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                a(bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Host e0 = CameraEmbeddedClient.this.getB().getE0();
            AppletScopeManager appletScopeManager = new AppletScopeManager(CameraEmbeddedClient.this.i(), e0.getAppId());
            ScopeRequest scopeRequest = new ScopeRequest();
            AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
            if (bean == null) {
                Intrinsics.throwNpe();
            }
            scopeRequest.addScope(bean);
            appletScopeManager.requestScope(e0, scopeRequest, new a(bean, e0, appletScopeManager));
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraEmbeddedClient(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        super(pageCore, params, widget);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        this.d = LazyKt.lazy(new c(pageCore));
        this.e = LazyKt.lazy(new d(params));
        this.f = new Rect();
        this.g = new Rect();
        this.l = LazyKt.lazy(new b(pageCore));
        this.m = LazyKt.lazy(new f());
        pageCore.a(j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RealisticCamera1 f() {
        Lazy lazy = this.l;
        KProperty kProperty = n[2];
        return (RealisticCamera1) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinCameraManager g() {
        Lazy lazy = this.d;
        KProperty kProperty = n[0];
        return (FinCameraManager) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CameraParams h() {
        Lazy lazy = this.e;
        KProperty kProperty = n[1];
        return (CameraParams) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context i() {
        Context context = getB().getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "pageCore.context");
        return context;
    }

    private final f.a j() {
        Lazy lazy = this.m;
        KProperty kProperty = n[3];
        return (f.a) lazy.getValue();
    }

    private final void k() {
        if (this.h == null || this.f.isEmpty() || this.j) {
            return;
        }
        f1.a().post(new g());
        this.j = true;
    }

    @Override // com.finogeeks.lib.applet.camera.c
    public z0 getOutputSize() {
        z0 z0Var = this.i;
        return z0Var != null ? z0Var : getSize();
    }

    @Override // com.finogeeks.lib.applet.camera.c
    public z0 getSize() {
        return new z0(this.f.width(), this.f.height());
    }

    @Override // com.finogeeks.lib.applet.camera.c
    public Surface getSurface() {
        Surface surface = this.h;
        if (surface == null) {
            Intrinsics.throwNpe();
        }
        return surface;
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onDestroy() {
        super.onDestroy();
        getB().b(j());
        if (this.k) {
            f().stop();
            g().b(f());
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onRectChanged(Rect rect) {
        super.onRectChanged(rect);
        if (rect != null) {
            this.g.set(s.a(Integer.valueOf(rect.left), i()), s.a(Integer.valueOf(rect.top), i()), s.a(Integer.valueOf(rect.right), i()), s.a(Integer.valueOf(rect.bottom), i()));
            if (!this.k) {
                this.f.set(this.g);
                k();
            } else {
                if (this.g.width() == this.f.width() && this.g.height() == this.f.height()) {
                    return;
                }
                this.f.set(this.g);
                if (f().g()) {
                    f().e();
                }
            }
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceCreated(Surface surface) {
        super.onSurfaceCreated(surface);
        if (surface != null) {
            this.h = surface;
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        String devicePosition = h().getDevicePosition();
        int iIntValue = (devicePosition.hashCode() == 97705513 && devicePosition.equals(CameraParams.DEVICE_POSITION_FACING_FRONT)) ? f().b().b().intValue() : f().b().a().intValue();
        IRealisticCamera.a aVar = new IRealisticCamera.a(h().getResolutionCompat(), h().getMode(), h().getFlash(), h().getFrameSize());
        g().a(f());
        f().a(iIntValue, aVar, new e());
        this.k = true;
    }

    @Override // com.finogeeks.lib.applet.camera.c
    public void a(int i, int i2) {
        this.i = new z0(i, i2);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public String d() {
        return String.valueOf(f().a().intValue());
    }
}
