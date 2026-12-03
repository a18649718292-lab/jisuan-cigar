package com.finogeeks.lib.applet.page.n.camera1;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.camera.FinCameraManager;
import com.finogeeks.lib.applet.camera.realistic.CameraView;
import com.finogeeks.lib.applet.camera.realistic.IRealisticCamera;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.CameraParams;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.widget.FrameContainer;
import com.google.gson.Gson;
import com.umeng.analytics.pro.bt;
import java.util.HashMap;
import java.util.Iterator;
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
import kotlinx.coroutines.DebugKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CameraLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0002DEB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0017\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b&\u0010\u0018J!\u0010'\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u0002048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00108R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010+\u001a\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010AR\u0018\u0010B\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/camera1/CameraLayout;", "Lcom/finogeeks/lib/applet/widget/FrameContainer;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "<init>", "(Landroid/content/Context;)V", "", "onDetachedFromWindowByDestroy", "()V", "Lorg/json/JSONObject;", "jsonObj", "", "callbackId", "", "actionUpdateCamera", "(Lorg/json/JSONObject;Ljava/lang/String;)Z", "", "cameraId", "closeCamera", "(I)Z", "params", "eventName", "doOpenCamera", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", AppConfig.NAVIGATION_STYLE_HIDE, "hideCamera", "(Z)V", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/config/AppConfig;", "config", "initWith", "(Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/config/AppConfig;)V", "updateJson", "Lcom/finogeeks/lib/applet/page/components/camera1/CameraLayout$MergeResult;", "mergeUpdate", "(Lorg/json/JSONObject;)Lcom/finogeeks/lib/applet/page/components/camera1/CameraLayout$MergeResult;", "openCamera", "updateCamera", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/Gson;", "gSon$delegate", "Lkotlin/Lazy;", "getGSon", "()Lcom/google/gson/Gson;", "gSon", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "Lcom/finogeeks/lib/applet/camera/realistic/CameraView;", "camera1", "Lcom/finogeeks/lib/applet/camera/realistic/CameraView;", "Lcom/finogeeks/lib/applet/page/components/camera1/CameraCommander;", "getCameraCommander", "()Lcom/finogeeks/lib/applet/page/components/camera1/CameraCommander;", "cameraCommander", "I", "Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "cameraManager$delegate", "getCameraManager", "()Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "cameraManager", "Landroid/widget/FrameLayout;", "frameLayout", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pendingCallbackId", "Ljava/lang/String;", "Companion", "MergeResult", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CameraLayout extends FrameContainer implements ViewAttachLifecycleListener {
    static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraLayout.class), "cameraManager", "getCameraManager()Lcom/finogeeks/lib/applet/camera/FinCameraManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraLayout.class), "gSon", "getGSon()Lcom/google/gson/Gson;"))};
    private static final String k;
    private PageCore b;
    private CameraView c;
    private FrameLayout d;
    private String e;
    private int f;
    private final Lazy g;
    private final Lazy h;
    private HashMap i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$a */
    /* JADX INFO: compiled from: CameraLayout.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$b */
    /* JADX INFO: compiled from: CameraLayout.kt */
    private static final class b {
        private final boolean a;
        private final boolean b;
        private final boolean c;

        public b(boolean z, boolean z2, boolean z3) {
            this.a = z;
            this.b = z2;
            this.c = z3;
        }

        public final boolean a() {
            return this.c;
        }

        public final boolean b() {
            return this.b;
        }

        public final boolean c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        public int hashCode() {
            boolean z = this.a;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            boolean z2 = this.b;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i2 = (i + r2) * 31;
            boolean z3 = this.c;
            return i2 + (z3 ? 1 : z3);
        }

        public String toString() {
            return "MergeResult(update=" + this.a + ", oldHidden=" + this.b + ", newHidden=" + this.c + ")";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$c */
    /* JADX INFO: compiled from: CameraLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class c implements Runnable {
        final /* synthetic */ double c;
        final /* synthetic */ double d;
        final /* synthetic */ double e;
        final /* synthetic */ double f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$c$a */
        /* JADX INFO: compiled from: CameraLayout.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                IRealisticCamera<?> iRealisticCameraA;
                IRealisticCamera<?> iRealisticCameraA2 = CameraLayout.this.getCameraManager().a();
                if (!Intrinsics.areEqual((Object) (iRealisticCameraA2 != null ? Boolean.valueOf(iRealisticCameraA2.isStarted()) : null), (Object) true) || (iRealisticCameraA = CameraLayout.this.getCameraManager().a()) == null) {
                    return;
                }
                iRealisticCameraA.e();
            }
        }

        c(double d, double d2, double d3, double d4) {
            this.c = d;
            this.d = d2;
            this.e = d3;
            this.f = d4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup.LayoutParams layoutParams = CameraLayout.c(CameraLayout.this).getLayoutParams();
            if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                layoutParams = null;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                Double dValueOf = Double.valueOf(this.c);
                Context context = CameraLayout.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                layoutParams2.width = s.a(dValueOf, context);
                Double dValueOf2 = Double.valueOf(this.d);
                Context context2 = CameraLayout.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                layoutParams2.height = s.a(dValueOf2, context2);
                Double dValueOf3 = Double.valueOf(this.e);
                Context context3 = CameraLayout.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                layoutParams2.leftMargin = s.a(dValueOf3, context3);
                Double dValueOf4 = Double.valueOf(this.f);
                Context context4 = CameraLayout.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                layoutParams2.topMargin = s.a(dValueOf4, context4);
            }
            CameraLayout.c(CameraLayout.this).requestLayout();
            f1.a().post(new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$d */
    /* JADX INFO: compiled from: CameraLayout.kt */
    static final class d extends Lambda implements Function0<FinCameraManager> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinCameraManager invoke() {
            return FinCameraManager.h.a(CameraLayout.d(CameraLayout.this).getE0());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$e */
    /* JADX INFO: compiled from: CameraLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/finogeeks/lib/applet/page/components/camera1/CameraLayout$doOpenCamera$2$1", "Lcom/finogeeks/lib/applet/camera/realistic/CameraView$StateCallback;", "onStart", "", UserMessageType.CAMERA, "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera;", "status", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$CameraStatus;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class e implements CameraView.c {
        final /* synthetic */ CameraView a;
        final /* synthetic */ CameraLayout b;
        final /* synthetic */ CameraParams c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$e$a */
        /* JADX INFO: compiled from: CameraLayout.kt */
        static final class a extends Lambda implements Function1<JSONObject, Unit> {
            final /* synthetic */ IRealisticCamera.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(IRealisticCamera.a aVar) {
                super(1);
                this.b = aVar;
            }

            public final void a(JSONObject receiver) throws JSONException {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                receiver.put("maxZoom", Float.valueOf(this.b.d()));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                a(jSONObject);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$e$b */
        /* JADX INFO: compiled from: CameraLayout.kt */
        static final class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar = e.this;
                eVar.b.a(eVar.c.getWebviewId());
            }
        }

        e(CameraView cameraView, CameraLayout cameraLayout, CameraParams cameraParams, String str, String str2) {
            this.a = cameraView;
            this.b = cameraLayout;
            this.c = cameraParams;
            this.d = str;
            this.e = str2;
        }

        @Override // com.finogeeks.lib.applet.camera.realistic.CameraView.c
        public void a(IRealisticCamera<?> camera, IRealisticCamera.a status) {
            Intrinsics.checkParameterIsNotNull(camera, "camera");
            Intrinsics.checkParameterIsNotNull(status, "status");
            this.b.getCameraCommander().a(this.d, this.e + ":ok", new a(status));
            if (camera.h()) {
                camera.a(new SimpleScanListener(CameraLayout.d(this.b)));
            }
            if (this.c.getHide()) {
                this.a.postDelayed(new b(), 50L);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$f */
    /* JADX INFO: compiled from: CameraLayout.kt */
    static final class f extends Lambda implements Function0<Gson> {
        public static final f b = new f();

        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new Gson();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$g */
    /* JADX INFO: compiled from: CameraLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class g extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeBean c;
        final /* synthetic */ Host d;
        final /* synthetic */ AppletScopeManager e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$g$a */
        /* JADX INFO: compiled from: CameraLayout.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                g.this.e.authResultCallback(AppletScopeBean.SCOPE_CAMERA, true);
                g gVar = g.this;
                CameraLayout.a(CameraLayout.this, gVar.f, gVar.g, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$g$b */
        /* JADX INFO: compiled from: CameraLayout.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                g.this.e.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                CameraCommander.a(CameraLayout.this.getCameraCommander(), g.this.g, g.this.h + ":fail unauthorized", null, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.c$g$c */
        /* JADX INFO: compiled from: CameraLayout.kt */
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
                g.this.e.authResultCallback("android.permission.CAMERA", false);
                CameraCommander.a(CameraLayout.this.getCameraCommander(), g.this.g, g.this.h + ":fail unauthorized disableauthorized", null, 4, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(AppletScopeBean appletScopeBean, Host host, AppletScopeManager appletScopeManager, String str, String str2, String str3) {
            super(1);
            this.c = appletScopeBean;
            this.d = host;
            this.e = appletScopeManager;
            this.f = str;
            this.g = str2;
            this.h = str3;
        }

        public final void a(boolean z) {
            if (z) {
                String detailDesc = this.c.getDetailDesc(this.d);
                Context context = CameraLayout.this.getContext();
                if (context == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                }
                PermissionKt.askForPermissions((Activity) context, detailDesc, "android.permission.CAMERA").onGranted(new a()).onDenied(new b()).onDisallowByApplet((Function0<Unit>) new c()).go();
                return;
            }
            this.e.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
            CameraCommander.a(CameraLayout.this.getCameraCommander(), this.g, this.h + ":fail auth deny", null, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
        k = bt.aD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraLayout(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f = -1;
        this.g = LazyKt.lazy(new d());
        this.h = LazyKt.lazy(f.b);
    }

    public static final /* synthetic */ FrameLayout c(CameraLayout cameraLayout) {
        FrameLayout frameLayout = cameraLayout.d;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frameLayout");
        }
        return frameLayout;
    }

    public static final /* synthetic */ PageCore d(CameraLayout cameraLayout) {
        PageCore pageCore = cameraLayout.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CameraCommander getCameraCommander() {
        PageCore pageCore = this.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.getCameraCommander();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinCameraManager getCameraManager() {
        Lazy lazy = this.g;
        KProperty kProperty = j[0];
        return (FinCameraManager) lazy.getValue();
    }

    private final Gson getGSon() {
        Lazy lazy = this.h;
        KProperty kProperty = j[1];
        return (Gson) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.widget.FrameContainer
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.widget.FrameContainer
    public View _$_findCachedViewById(int i) {
        if (this.i == null) {
            this.i = new HashMap();
        }
        View view = (View) this.i.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.i.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        if (this.e != null) {
            CameraCommander.a(getCameraCommander(), this.e, "action fail", null, 4, null);
        }
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    public static /* synthetic */ void b(CameraLayout cameraLayout, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "insertCamera";
        }
        cameraLayout.a(str, str2, str3);
    }

    public final void a(PageCore pageCore, AppConfig config) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(config, "config");
        this.b = pageCore;
        ViewAttachLifecycleListener.a.a(this, pageCore);
    }

    private final void b(String str, String str2, String str3) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iA;
        int iA2;
        int iA3;
        int iA4;
        try {
            CameraParams cameraParams = (CameraParams) getGSon().fromJson(str, CameraParams.class);
            FinCameraManager cameraManager = getCameraManager();
            int webviewId = cameraParams.getWebviewId();
            if (str == null) {
                Intrinsics.throwNpe();
            }
            cameraManager.a(webviewId, new JSONObject(str));
            if (cameraParams.getHide()) {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(1, 1);
                marginLayoutParams.leftMargin = -1;
                marginLayoutParams.topMargin = -1;
            } else {
                Float width = cameraParams.getPosition().getWidth();
                if (width != null) {
                    Integer numValueOf = Integer.valueOf((int) width.floatValue());
                    Context context = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    iA = s.a(numValueOf, context);
                } else {
                    iA = 0;
                }
                Float height = cameraParams.getPosition().getHeight();
                if (height != null) {
                    Integer numValueOf2 = Integer.valueOf((int) height.floatValue());
                    Context context2 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    iA2 = s.a(numValueOf2, context2);
                } else {
                    iA2 = 0;
                }
                marginLayoutParams = new ViewGroup.MarginLayoutParams(iA, iA2);
                Float left = cameraParams.getPosition().getLeft();
                if (left != null) {
                    Integer numValueOf3 = Integer.valueOf((int) left.floatValue());
                    Context context3 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                    iA3 = s.a(numValueOf3, context3);
                } else {
                    iA3 = 0;
                }
                marginLayoutParams.leftMargin = iA3;
                Float top = cameraParams.getPosition().getTop();
                if (top != null) {
                    Integer numValueOf4 = Integer.valueOf((int) top.floatValue());
                    Context context4 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                    iA4 = s.a(numValueOf4, context4);
                } else {
                    iA4 = 0;
                }
                marginLayoutParams.topMargin = iA4;
            }
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setTag(cameraParams.getCameraId());
            frameLayout.setTag(R.id.fin_applet_camera_direct_parent, true);
            this.d = frameLayout;
            if (cameraParams.getHide() && cameraParams.isScanCodeMode()) {
                cameraParams.setFlash(DebugKt.DEBUG_PROPERTY_VALUE_OFF);
            }
            PageCore pageCore = this.b;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            Intrinsics.checkExpressionValueIsNotNull(cameraParams, "cameraParams");
            CameraView cameraView = new CameraView(pageCore, cameraParams);
            cameraView.setBackgroundColor(0);
            cameraView.setTag(cameraParams.getCameraId());
            cameraView.setStateCallback(new e(cameraView, this, cameraParams, str2, str3));
            this.c = cameraView;
            a(cameraParams.getHide());
            getCameraManager().a(cameraParams.getWebviewId(), cameraParams.getHide());
            FrameLayout frameLayout2 = this.d;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frameLayout");
            }
            CameraView cameraView2 = this.c;
            if (cameraView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("camera1");
            }
            frameLayout2.addView(cameraView2, -1, -1);
            View view = this.d;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frameLayout");
            }
            addView(view, marginLayoutParams);
            this.f = cameraParams.getWebviewId();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void a(String str, String str2, String eventName) {
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        String TAG = k;
        Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
        FLog.d$default(TAG, "openCamera params=" + str, null, 4, null);
        this.e = str2;
        if (str != null) {
            PageCore pageCore = this.b;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            Host e0 = pageCore.getE0();
            String appId = e0.getAppId();
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            AppletScopeManager appletScopeManager = new AppletScopeManager(context, appId);
            ScopeRequest scopeRequest = new ScopeRequest();
            AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
            if (bean == null) {
                Intrinsics.throwNpe();
            }
            scopeRequest.addScope(bean);
            appletScopeManager.requestScope(e0, scopeRequest, new g(bean, e0, appletScopeManager, str, str2, eventName));
        }
    }

    static /* synthetic */ void a(CameraLayout cameraLayout, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "insertCamera";
        }
        cameraLayout.b(str, str2, str3);
    }

    private final void a(boolean z) {
        if (z) {
            IRealisticCamera<?> iRealisticCameraA = getCameraManager().a();
            if (iRealisticCameraA != null) {
                iRealisticCameraA.pause();
                return;
            }
            return;
        }
        IRealisticCamera<?> iRealisticCameraA2 = getCameraManager().a();
        if (iRealisticCameraA2 != null) {
            iRealisticCameraA2.resume();
        }
    }

    public final void a(String str, String str2) throws JSONException {
        String TAG = k;
        Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
        FLog.d$default(TAG, "updateCamera params=" + str, null, 4, null);
        this.e = str2;
        if (str != null) {
            JSONObject jSONObject = new JSONObject(str);
            PageCore pageCore = this.b;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            if (pageCore.getCameraCommander().a(str, str2)) {
                return;
            }
            String strOptString = jSONObject.optString("cname");
            if (Intrinsics.areEqual(strOptString, "updateCamera")) {
                a(jSONObject, str2);
                return;
            }
            Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
            FLog.w$default(TAG, "updateCamera unknown cname:" + strOptString, null, 4, null);
            CameraCommander.a(getCameraCommander(), str2, "updateCamera:fail - unknown cname:" + strOptString, null, 4, null);
        }
    }

    private final b a(JSONObject jSONObject) throws JSONException {
        boolean z = false;
        JSONObject jSONObjectA = getCameraManager().a(jSONObject.optInt("webviewId", 0));
        boolean zOptBoolean = jSONObjectA != null ? jSONObjectA.optBoolean(AppConfig.NAVIGATION_STYLE_HIDE, false) : false;
        boolean zOptBoolean2 = jSONObject.optBoolean(AppConfig.NAVIGATION_STYLE_HIDE, zOptBoolean);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "updateJson.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!Intrinsics.areEqual(next, "cname") && (!Intrinsics.areEqual(next, "position") || !zOptBoolean2)) {
                Object objOpt = jSONObject.opt(next);
                Object objOpt2 = jSONObjectA != null ? jSONObjectA.opt(next) : null;
                if (objOpt != null && !Intrinsics.areEqual(objOpt, objOpt2)) {
                    if (jSONObjectA != null) {
                        jSONObjectA.put(next, objOpt);
                    }
                    z = true;
                }
            }
        }
        return new b(z, zOptBoolean, zOptBoolean2);
    }

    private final boolean a(JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        String string;
        int iOptInt = jSONObject.optInt("webviewId");
        JSONObject jSONObjectA = getCameraManager().a(iOptInt);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectA != null ? jSONObjectA.optJSONObject("position") : null;
        b bVarA = a(jSONObject);
        if (!bVarA.c()) {
            return false;
        }
        if (!bVarA.b() && bVarA.a()) {
            getCameraManager().a(this.f, true);
            a(iOptInt);
        } else if (bVarA.b() && !bVarA.a()) {
            getCameraManager().a(this.f, false);
            if (jSONObjectA == null || (string = jSONObjectA.toString()) == null) {
                string = "";
            }
            a(string, str, "updateCamera");
        } else if (!bVarA.b() && (jSONObjectOptJSONObject = jSONObject.optJSONObject("position")) != null) {
            double dDoubleValue = s.a(Double.valueOf(jSONObjectOptJSONObject.optDouble("left"))).doubleValue();
            double dDoubleValue2 = s.a(Double.valueOf(jSONObjectOptJSONObject.optDouble("top"))).doubleValue();
            double dDoubleValue3 = s.a(Double.valueOf(jSONObjectOptJSONObject.optDouble("width"))).doubleValue();
            double dDoubleValue4 = s.a(Double.valueOf(jSONObjectOptJSONObject.optDouble("height"))).doubleValue();
            if (jSONObjectOptJSONObject2 == null || dDoubleValue != jSONObjectOptJSONObject2.optDouble("left") || dDoubleValue2 != jSONObjectOptJSONObject2.optDouble("top") || dDoubleValue3 != jSONObjectOptJSONObject2.optDouble("width") || dDoubleValue4 != jSONObjectOptJSONObject2.optDouble("height")) {
                f1.a().post(new c(dDoubleValue3, dDoubleValue4, dDoubleValue, dDoubleValue2));
            }
        }
        return true;
    }

    public final boolean a(int i) {
        if (this.f != i) {
            return false;
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frameLayout");
        }
        CameraView cameraView = this.c;
        if (cameraView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera1");
        }
        frameLayout.removeView(cameraView);
        return true;
    }
}
