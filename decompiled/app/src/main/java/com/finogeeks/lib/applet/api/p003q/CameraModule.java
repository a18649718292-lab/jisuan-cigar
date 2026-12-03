package com.finogeeks.lib.applet.api.p003q;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SafetyApi;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.camera.FinCameraManager;
import com.finogeeks.lib.applet.camera.realistic.IRealisticCamera;
import com.finogeeks.lib.applet.h.compressor.CompressOptions;
import com.finogeeks.lib.applet.h.compressor.VideoCompressor;
import com.finogeeks.lib.applet.h.frame.CameraFrameManager;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.camera1.CameraLayout;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CameraModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u00013\u0018\u00002\u00020\u0001:\u0001=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J;\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b \u0010\u0012J!\u0010!\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b!\u0010\u0012J!\u0010\"\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\"\u0010\u0012R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R$\u0010*\u001a\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/CameraModule;", "Lcom/finogeeks/lib/applet/api/SafetyApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "", "onDestroy", "()V", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "cameraFrameListenerRemove", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "event", "Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;", "onInvokeAsync", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;)V", "setZoom", "startCameraFrameListener", "eventName", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "scopeManager", "Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;", "scopeRequest", "startRecord", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "stopCameraFrameListener", "stopRecord", "takePhoto", "Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "cameraManager$delegate", "Lkotlin/Lazy;", "getCameraManager", "()Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "cameraManager", "Landroid/os/AsyncTask;", "compressTask", "Landroid/os/AsyncTask;", "Lcom/finogeeks/lib/applet/media/frame/CameraFrameManager;", "frameManager", "Lcom/finogeeks/lib/applet/media/frame/CameraFrameManager;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "com/finogeeks/lib/applet/api/media/CameraModule$onFrameCallback$2$1", "onFrameCallback$delegate", "getOnFrameCallback", "()Lcom/finogeeks/lib/applet/api/media/CameraModule$onFrameCallback$2$1;", "onFrameCallback", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider$delegate", "getTempDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CameraModule extends SafetyApi {
    static final /* synthetic */ KProperty[] i = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraModule.class), "cameraManager", "getCameraManager()Lcom/finogeeks/lib/applet/camera/FinCameraManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraModule.class), "onFrameCallback", "getOnFrameCallback()Lcom/finogeeks/lib/applet/api/media/CameraModule$onFrameCallback$2$1;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraModule.class), "tempDirProvider", "getTempDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;"))};
    private final Handler b;
    private AsyncTask<?, ?, ?> c;
    private final CameraFrameManager d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Host h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$a */
    /* JADX INFO: compiled from: CameraModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$b */
    /* JADX INFO: compiled from: CameraModule.kt */
    static final class b extends Lambda implements Function0<FinCameraManager> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinCameraManager invoke() {
            return FinCameraManager.h.a(CameraModule.this.h);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$c */
    /* JADX INFO: compiled from: CameraModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/api/media/CameraModule$onFrameCallback$2$1", "invoke", "()Lcom/finogeeks/lib/applet/api/media/CameraModule$onFrameCallback$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function0<a> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$c$a */
        /* JADX INFO: compiled from: CameraModule.kt */
        public static final class a implements IRealisticCamera.d {
            a() {
            }

            @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera.d
            public void a(IRealisticCamera<?> camera, byte[] data, int i, int i2) {
                Intrinsics.checkParameterIsNotNull(camera, "camera");
                Intrinsics.checkParameterIsNotNull(data, "data");
                if (CameraModule.this.b().c()) {
                    CameraModule.this.d.a(data, i, i2);
                }
            }
        }

        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$d */
    /* JADX INFO: compiled from: CameraModule.kt */
    static final class d extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeManager c;
        final /* synthetic */ AppletScopeBean d;
        final /* synthetic */ JSONObject e;
        final /* synthetic */ SafetyApi.b f;
        final /* synthetic */ String g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(AppletScopeManager appletScopeManager, AppletScopeBean appletScopeBean, JSONObject jSONObject, SafetyApi.b bVar, String str) {
            super(1);
            this.c = appletScopeManager;
            this.d = appletScopeBean;
            this.e = jSONObject;
            this.f = bVar;
            this.g = str;
        }

        public final void a(boolean z) throws JSONException {
            this.c.authResultCallback(this.d.getScope(), z);
            if (z) {
                CameraModule.this.f(this.e, this.f);
            } else {
                this.f.onFail(CallbackHandlerKt.apiFail(this.g, "camera unauthorized, auth deny"));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$e */
    /* JADX INFO: compiled from: CameraModule.kt */
    static final class e extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ JSONObject d;
        final /* synthetic */ AppletScopeManager e;
        final /* synthetic */ ScopeRequest f;
        final /* synthetic */ SafetyApi.b g;
        final /* synthetic */ AppletScopeBean h;
        final /* synthetic */ AppletScopeBean i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, JSONObject jSONObject, AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, SafetyApi.b bVar, AppletScopeBean appletScopeBean, AppletScopeBean appletScopeBean2) {
            super(1);
            this.c = str;
            this.d = jSONObject;
            this.e = appletScopeManager;
            this.f = scopeRequest;
            this.g = bVar;
            this.h = appletScopeBean;
            this.i = appletScopeBean2;
        }

        public final void a(boolean z) {
            if (z) {
                CameraModule.this.a(this.c, this.d, this.e, this.f, this.g);
                return;
            }
            if (!this.e.isAllowed(this.h)) {
                this.e.authResultCallback(this.h.getScope(), false);
                this.g.onFail(CallbackHandlerKt.apiFail(this.c, "camera unauthorized, auth deny"));
            } else {
                if (this.e.isAllowed(this.i)) {
                    return;
                }
                this.e.authResultCallback(this.i.getScope(), false);
                this.g.onFail(CallbackHandlerKt.apiFail(this.c, "microphone unauthorized, auth deny"));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$f */
    /* JADX INFO: compiled from: CameraModule.kt */
    static final class f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ JSONObject c;
        final /* synthetic */ SafetyApi.b d;
        final /* synthetic */ AppletScopeManager e;
        final /* synthetic */ AppletScopeBean f;
        final /* synthetic */ String g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(JSONObject jSONObject, SafetyApi.b bVar, AppletScopeManager appletScopeManager, AppletScopeBean appletScopeBean, String str) {
            super(1);
            this.c = jSONObject;
            this.d = bVar;
            this.e = appletScopeManager;
            this.f = appletScopeBean;
            this.g = str;
        }

        public final void a(boolean z) {
            if (z) {
                CameraModule.this.e(this.c, this.d);
            } else {
                this.e.authResultCallback(this.f.getScope(), false);
                this.d.onFail(CallbackHandlerKt.apiFail(this.g, "camera unauthorized, auth deny"));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$g */
    /* JADX INFO: compiled from: CameraModule.kt */
    static final class g extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeManager c;
        final /* synthetic */ AppletScopeBean d;
        final /* synthetic */ JSONObject e;
        final /* synthetic */ SafetyApi.b f;
        final /* synthetic */ String g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(AppletScopeManager appletScopeManager, AppletScopeBean appletScopeBean, JSONObject jSONObject, SafetyApi.b bVar, String str) {
            super(1);
            this.c = appletScopeManager;
            this.d = appletScopeBean;
            this.e = jSONObject;
            this.f = bVar;
            this.g = str;
        }

        public final void a(boolean z) throws JSONException {
            this.c.authResultCallback(this.d.getScope(), z);
            if (z) {
                CameraModule.this.c(this.e, this.f);
            } else {
                this.f.onFail(CallbackHandlerKt.apiFail(this.g, "camera unauthorized, auth deny"));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$h */
    /* JADX INFO: compiled from: CameraModule.kt */
    static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ float c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(float f, ICallback iCallback, String str) {
            super(0);
            this.c = f;
            this.d = iCallback;
            this.e = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IRealisticCamera<?> iRealisticCameraA = CameraModule.this.b().a();
            Float fValueOf = iRealisticCameraA != null ? Float.valueOf(iRealisticCameraA.a(this.c)) : null;
            ICallback iCallback = this.d;
            if (iCallback != null) {
                iCallback.onSuccess(CallbackHandlerKt.apiOk(this.e).put("zoom", fValueOf));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$i */
    /* JADX INFO: compiled from: CameraModule.kt */
    static final class i extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(ICallback iCallback, String str) {
            super(1);
            this.b = iCallback;
            this.c = str;
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ICallback iCallback = this.b;
            if (iCallback != null) {
                CallbackHandlerKt.unauthorized(iCallback, this.c, it);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$j */
    /* JADX INFO: compiled from: CameraModule.kt */
    static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(ICallback iCallback, String str) {
            super(0);
            this.b = iCallback;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ICallback iCallback = this.b;
            if (iCallback != null) {
                CallbackHandlerKt.disableAuthorized(iCallback, this.c);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$k */
    /* JADX INFO: compiled from: CameraModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"requestPermission", "", "scopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "permission", "", "onGranted", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class k extends Lambda implements Function3<AppletScopeBean, String, Function0<? extends Unit>, Unit> {
        final /* synthetic */ AppletScopeManager c;
        final /* synthetic */ ScopeRequest d;
        final /* synthetic */ ICallback e;
        final /* synthetic */ String f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$k$a */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class a extends Lambda implements Function1<String[], Unit> {
            a() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                k kVar = k.this;
                kVar.c.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) kVar.d.getRequestScopeList())).getScope(), false);
                k kVar2 = k.this;
                ICallback iCallback = kVar2.e;
                if (iCallback != null) {
                    iCallback.onFail(CallbackHandlerKt.apiFail(kVar2.f, "camera unauthorized, auth deny"));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$k$b */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class b extends Lambda implements Function0<Unit> {
            b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                k kVar = k.this;
                kVar.c.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) kVar.d.getRequestScopeList())).getScope(), false);
                k kVar2 = k.this;
                ICallback iCallback = kVar2.e;
                if (iCallback != null) {
                    CallbackHandlerKt.disableAuthorized(iCallback, kVar2.f);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, ICallback iCallback, String str) {
            super(3);
            this.c = appletScopeManager;
            this.d = scopeRequest;
            this.e = iCallback;
            this.f = str;
        }

        public final void a(AppletScopeBean scopeBean, String permission, Function0<Unit> onGranted) {
            Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
            Intrinsics.checkParameterIsNotNull(permission, "permission");
            Intrinsics.checkParameterIsNotNull(onGranted, "onGranted");
            String detailDesc = scopeBean.getDetailDesc(CameraModule.this.h);
            Context context = CameraModule.this.getContext();
            if (context == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
            PermissionKt.askForPermissions((Activity) context, detailDesc, permission).onGranted(onGranted).onDenied(new a()).onDisallowByApplet((Function0<Unit>) new b()).go();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AppletScopeBean appletScopeBean, String str, Function0<? extends Unit> function0) {
            a(appletScopeBean, str, function0);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$l */
    /* JADX INFO: compiled from: CameraModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.ObjectRef c;
        final /* synthetic */ k d;
        final /* synthetic */ AppletScopeManager e;
        final /* synthetic */ ScopeRequest f;
        final /* synthetic */ JSONObject g;
        final /* synthetic */ ICallback h;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$l$a */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws JSONException {
                l lVar = l.this;
                lVar.e.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) lVar.f.getRequestScopeList())).getScope(), true);
                File file = new File(CameraModule.this.d().getDirForWrite(), System.currentTimeMillis() + ".mp4");
                IRealisticCamera<?> iRealisticCameraA = CameraModule.this.b().a();
                if (iRealisticCameraA != null) {
                    iRealisticCameraA.a(file, l.this.g);
                }
                ICallback iCallback = l.this.h;
                if (iCallback != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("errMsg", "startRecord:ok");
                    iCallback.onSuccess(jSONObject);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Ref.ObjectRef objectRef, k kVar, AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, JSONObject jSONObject, ICallback iCallback) {
            super(0);
            this.c = objectRef;
            this.d = kVar;
            this.e = appletScopeManager;
            this.f = scopeRequest;
            this.g = jSONObject;
            this.h = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [T, com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean] */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Ref.ObjectRef objectRef = this.c;
            ?? bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_RECORD);
            if (bean == 0) {
                Intrinsics.throwNpe();
            }
            objectRef.element = bean;
            this.d.a((AppletScopeBean) this.c.element, "android.permission.RECORD_AUDIO", new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$m */
    /* JADX INFO: compiled from: CameraModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"notifyResult", "", "output", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class m extends Lambda implements Function1<File, Unit> {
        final /* synthetic */ ICallback c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$m$a */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class a implements Runnable {
            final /* synthetic */ String c;
            final /* synthetic */ String d;

            a(String str, String str2) {
                this.c = str;
                this.d = str2;
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ICallback iCallback = m.this.c;
                if (iCallback != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("errMsg", "stopRecord:ok");
                    String str = this.c;
                    if (str != null) {
                        jSONObject.put("tempThumbPath", str);
                    }
                    jSONObject.put("tempVideoPath", this.d);
                    iCallback.onSuccess(jSONObject);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(ICallback iCallback) {
            super(1);
            this.c = iCallback;
        }

        public final void a(File output) throws IOException {
            String str;
            Intrinsics.checkParameterIsNotNull(output, "output");
            if (output.exists()) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(output.getAbsolutePath());
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L);
                if (frameAtTime != null) {
                    File parentFile = output.getParentFile();
                    StringBuilder sb = new StringBuilder("tmp_thumb_");
                    String name = output.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "output.name");
                    sb.append(StringsKt.replace$default(name, ".mp4", ".jpg", false, 4, (Object) null));
                    File file = new File(parentFile, sb.toString());
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    frameAtTime.compress(Bitmap.CompressFormat.JPEG, 75, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    frameAtTime.recycle();
                    str = FinFileResourceUtil.SCHEME + file.getName();
                } else {
                    str = null;
                }
                com.finogeeks.lib.applet.h.a.a.a(mediaMetadataRetriever);
                File file2 = new File(output.getParentFile(), "tmp_" + output.getName());
                output.renameTo(file2);
                CameraModule.this.b.post(new a(str, FinFileResourceUtil.SCHEME + file2.getName()));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) throws IOException {
            a(file);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$n */
    /* JADX INFO: compiled from: CameraModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/finogeeks/lib/applet/api/media/CameraModule$stopRecord$2", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnTakenCallback;", "Ljava/io/File;", "onError", "", "e", "", "onTaken", "data", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class n implements IRealisticCamera.g<File> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ boolean c;
        final /* synthetic */ m d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$n$a */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class a implements Runnable {
            final /* synthetic */ String c;

            a(String str) {
                this.c = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str = this.c;
                if (str == null || !Intrinsics.areEqual(str, "Not recording")) {
                    ICallback iCallback = n.this.b;
                    if (iCallback != null) {
                        iCallback.onFail();
                        return;
                    }
                    return;
                }
                ICallback iCallback2 = n.this.b;
                if (iCallback2 != null) {
                    CallbackHandlerKt.fail(iCallback2, "record time too short");
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$n$b */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ICallback iCallback = n.this.b;
                if (iCallback != null) {
                    iCallback.onFail(CallbackHandlerKt.apiFail("stopRecord", "record time too short"));
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$n$c */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class c extends Lambda implements Function1<VideoCompressor.a, Unit> {
            final /* synthetic */ File c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(File file) {
                super(1);
                this.c = file;
            }

            public final void a(VideoCompressor.a it) throws IOException {
                Intrinsics.checkParameterIsNotNull(it, "it");
                n.this.d.a(this.c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(VideoCompressor.a aVar) throws IOException {
                a(aVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$n$d */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class d extends Lambda implements Function1<Throwable, Unit> {
            d() {
                super(1);
            }

            public final void a(Throwable it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                ICallback iCallback = n.this.b;
                if (iCallback != null) {
                    iCallback.onFail();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                a(th);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$n$e */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class e extends Lambda implements Function0<Unit> {
            e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ICallback iCallback = n.this.b;
                if (iCallback != null) {
                    iCallback.onFail();
                }
                CameraModule.this.c = null;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$n$f */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class f extends Lambda implements Function0<Unit> {
            final /* synthetic */ File c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            f(File file) {
                super(0);
                this.c = file;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.c.delete();
                CameraModule.this.c = null;
            }
        }

        n(ICallback iCallback, boolean z, m mVar) {
            this.b = iCallback;
            this.c = z;
            this.d = mVar;
        }

        @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera.g
        public void a(File data) throws IOException {
            Intrinsics.checkParameterIsNotNull(data, "data");
            if (com.finogeeks.lib.applet.modules.ext.n.f(data)) {
                CameraModule.this.b.post(new b());
                return;
            }
            if (!this.c) {
                this.d.a(data);
                return;
            }
            File file = new File(data.getParentFile(), "cps-" + data.getName());
            CameraModule cameraModule = CameraModule.this;
            VideoCompressor videoCompressor = VideoCompressor.a;
            Context context = cameraModule.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            CompressOptions.b bVar = CompressOptions.g;
            String absolutePath = data.getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "data.absolutePath");
            String absolutePath2 = file.getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "toFile.absolutePath");
            cameraModule.c = videoCompressor.a(context, bVar.a(absolutePath, absolutePath2)).b(new c(file)).a(new d()).a(new e()).b(new f(data)).a();
        }

        @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera.g
        public void a(Throwable e2) {
            Intrinsics.checkParameterIsNotNull(e2, "e");
            e2.printStackTrace();
            CameraModule.this.b.post(new a(e2.getMessage()));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$o */
    /* JADX INFO: compiled from: CameraModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/finogeeks/lib/applet/api/media/CameraModule$takePhoto$1", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnTakenCallback;", "Landroid/graphics/Bitmap;", "onError", "", "e", "", "onTaken", "data", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class o implements IRealisticCamera.g<Bitmap> {
        final /* synthetic */ File b;
        final /* synthetic */ String c;
        final /* synthetic */ ICallback d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$o$a */
        /* JADX INFO: compiled from: CameraModule.kt */
        static final class a implements Runnable {
            final /* synthetic */ String c;

            a(String str) {
                this.c = str;
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ICallback iCallback = o.this.d;
                if (iCallback != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("errMsg", "takePhoto:ok");
                    jSONObject.put("tempImagePath", this.c);
                    iCallback.onSuccess(jSONObject);
                }
            }
        }

        o(File file, String str, ICallback iCallback) {
            this.b = file;
            this.c = str;
            this.d = iCallback;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0062  */
        @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera.g
        public void a(Bitmap data) throws IOException {
            int i;
            Intrinsics.checkParameterIsNotNull(data, "data");
            File file = new File(this.b, "tmp_" + System.currentTimeMillis() + ".jpg");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            String str = this.c;
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != 107348) {
                    if (iHashCode != 3202466) {
                        if (iHashCode == 1379043793 && str.equals("original")) {
                            i = 100;
                        } else {
                            i = 40;
                        }
                    } else if (str.equals("high")) {
                        i = 80;
                    } else {
                        i = 40;
                    }
                } else if (str.equals("low")) {
                    i = 20;
                } else {
                    i = 40;
                }
            } else {
                i = 40;
            }
            data.compress(Bitmap.CompressFormat.JPEG, i, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            CameraModule.this.b.post(new a(FinFileResourceUtil.SCHEME + file.getName()));
        }

        @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera.g
        public void a(Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            ICallback iCallback = this.d;
            if (iCallback != null) {
                iCallback.onFail();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.b$p */
    /* JADX INFO: compiled from: CameraModule.kt */
    static final class p extends Lambda implements Function0<AppletTempDirProvider> {
        p() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTempDirProvider invoke() {
            AppletTempDirProvider.Companion companion = AppletTempDirProvider.INSTANCE;
            Context context = CameraModule.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            return companion.createByAppConfig(context, CameraModule.this.h.getAppConfig());
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.h = host;
        this.b = new Handler(Looper.getMainLooper());
        this.d = new CameraFrameManager(host, "cameraFrameListenerStart");
        this.e = LazyKt.lazy(new b());
        this.f = LazyKt.lazy(new c());
        this.g = LazyKt.lazy(new p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinCameraManager b() {
        Lazy lazy = this.e;
        KProperty kProperty = i[0];
        return (FinCameraManager) lazy.getValue();
    }

    private final c.a c() {
        Lazy lazy = this.f;
        KProperty kProperty = i[1];
        return (c.a) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppletTempDirProvider d() {
        Lazy lazy = this.g;
        KProperty kProperty = i[2];
        return (AppletTempDirProvider) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        if (!b().c()) {
            if (iCallback != null) {
                iCallback.onFail();
                return;
            }
            return;
        }
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        if (!PermissionKt.isPermissionGranted(context, "android.permission.CAMERA")) {
            if (iCallback != null) {
                iCallback.onFail();
                return;
            }
            return;
        }
        IRealisticCamera<?> iRealisticCameraA = b().a();
        if (Intrinsics.areEqual((Object) (iRealisticCameraA != null ? Boolean.valueOf(iRealisticCameraA.h()) : null), (Object) true)) {
            if (iCallback != null) {
                iCallback.onFail(CallbackHandlerKt.apiFail("takePhoto", "Not allow to invoke takePhoto in 'scanCode' mode"));
            }
        } else {
            String string = jSONObject.getJSONObject("data").getString("quality");
            File dirForWrite = d().getDirForWrite();
            IRealisticCamera<?> iRealisticCameraA2 = b().a();
            if (iRealisticCameraA2 != null) {
                iRealisticCameraA2.b(new o(dirForWrite, string, iCallback));
            }
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"cameraContextInvoke"};
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        super.onDestroy();
        AsyncTask<?, ?, ?> asyncTask = this.c;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.c = null;
        }
        this.d.c();
    }

    private final void d(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        jSONObject.getInt("webviewId");
        IRealisticCamera<?> iRealisticCameraA = b().a();
        if (iRealisticCameraA != null) {
            iRealisticCameraA.b(c());
        }
        this.d.c();
        if (iCallback != null) {
            iCallback.onSuccess(CallbackHandlerKt.apiOk("stopCameraFrameListener"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(JSONObject jSONObject, ICallback iCallback) {
        boolean z;
        if (!b().c()) {
            FLog.d$default("CameraModule", "stopRecord fail(No working camera)", null, 4, null);
            if (iCallback != null) {
                iCallback.onFail();
                return;
            }
            return;
        }
        IRealisticCamera<?> iRealisticCameraA = b().a();
        if (Intrinsics.areEqual((Object) (iRealisticCameraA != null ? Boolean.valueOf(iRealisticCameraA.h()) : null), (Object) true)) {
            FLog.d$default("CameraModule", "stopRecord fail(ScanMode)", null, 4, null);
            if (iCallback != null) {
                iCallback.onFail(CallbackHandlerKt.apiFail("cameraContextInvoke", "Not allow to invoke stopRecord in 'scanCode' mode"));
                return;
            }
            return;
        }
        IRealisticCamera<?> iRealisticCameraA2 = b().a();
        if (com.finogeeks.lib.applet.modules.ext.h.c(iRealisticCameraA2 != null ? Boolean.valueOf(iRealisticCameraA2.f()) : null)) {
            FLog.d$default("CameraModule", "stopRecord fail(Not recording)", null, 4, null);
            if (iCallback != null) {
                CallbackHandlerKt.fail(iCallback, "is not recording");
                return;
            }
            return;
        }
        try {
            z = jSONObject.getJSONObject("data").getBoolean("compressed");
        } catch (Throwable unused) {
            z = false;
        }
        m mVar = new m(iCallback);
        IRealisticCamera<?> iRealisticCameraA3 = b().a();
        if (iRealisticCameraA3 != null) {
            iRealisticCameraA3.a(new n(iCallback, z, mVar));
        }
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("event");
        if (strOptString == null) {
            strOptString = "";
        }
        if (!b().c()) {
            FLog.d$default("CameraModule", "startRecord fail(No working camera)", null, 4, null);
            if (iCallback != null) {
                iCallback.onFail();
                return;
            }
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        float fMax = Math.max(s.a(jSONObjectOptJSONObject != null ? Float.valueOf((float) jSONObjectOptJSONObject.optDouble("zoom", 1.0d)) : null, Float.valueOf(1.0f)).floatValue(), 1.0f);
        AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
        if (bean == null) {
            Intrinsics.throwNpe();
        }
        String detailDesc = bean.getDetailDesc(this.h);
        Context context = getContext();
        if (context != null) {
            PermissionKt.askForPermissions((Activity) context, detailDesc, "android.permission.CAMERA").onGranted(new h(fMax, iCallback, strOptString)).onDenied(new i(iCallback, strOptString)).onDisallowByApplet((Function0<Unit>) new j(iCallback, strOptString)).go();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        if (this.d.getB()) {
            if (iCallback != null) {
                iCallback.onFail();
                return;
            }
            return;
        }
        jSONObject.getInt("webviewId");
        this.d.a();
        IRealisticCamera<?> iRealisticCameraA = b().a();
        if (iRealisticCameraA != null) {
            iRealisticCameraA.a(c());
        }
        if (iCallback != null) {
            iCallback.onSuccess(CallbackHandlerKt.apiOk("startCameraFrameListener"));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.api.SafetyApi
    public void a(String str, JSONObject jSONObject, SafetyApi.b callback) throws JSONException {
        String strOptString;
        AppletScopeBean bean;
        PageCore pageCore;
        CameraLayout r;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("CameraModule", "onInvokeAsync event=" + str + " param=" + jSONObject, null, 4, null);
        if (str == null || jSONObject == null || (strOptString = jSONObject.optString("cname")) == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("webviewId");
        if (Intrinsics.areEqual(strOptString, "removeCamera")) {
            b().a(iOptInt, false);
            b().d(iOptInt);
        } else if (b().c(iOptInt)) {
            if (Intrinsics.areEqual(strOptString, "takePhoto") || Intrinsics.areEqual(strOptString, "startRecord")) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("errMsg", "Not allow to invoke " + strOptString + " if camera is hidden.");
                callback.onFail(jSONObject2);
                return;
            }
            return;
        }
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        AppletScopeManager appletScopeManager = new AppletScopeManager(context, this.h.getAppId());
        AppletScopeBean bean2 = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
        if (bean2 == null || (bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_RECORD)) == null) {
            return;
        }
        switch (strOptString.hashCode()) {
            case -1909077165:
                if (strOptString.equals("startRecord")) {
                    ScopeRequest scopeRequest = new ScopeRequest();
                    scopeRequest.addScope(bean2);
                    scopeRequest.addScope(bean);
                    appletScopeManager.requestScope(this.h, scopeRequest, new e(strOptString, jSONObject, appletScopeManager, scopeRequest, callback, bean2, bean));
                    return;
                }
                break;
            case -1391995149:
                if (strOptString.equals("stopRecord")) {
                    ScopeRequest scopeRequest2 = new ScopeRequest();
                    scopeRequest2.addScope(bean2);
                    appletScopeManager.requestScope(this.h, scopeRequest2, new f(jSONObject, callback, appletScopeManager, bean2, strOptString));
                    return;
                }
                break;
            case -1329187639:
                if (strOptString.equals("removeCamera")) {
                    int iOptInt2 = jSONObject.optInt("webviewId");
                    Page pageR = this.h.r();
                    if (Intrinsics.areEqual((Object) ((pageR == null || (pageCore = pageR.getPageCore()) == null || (r = pageCore.getR()) == null) ? null : Boolean.valueOf(r.a(iOptInt2))), (Object) true)) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("errMsg", "removeCamera:ok");
                        callback.onSuccess(jSONObject3);
                        return;
                    } else {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("errMsg", "removeCamera:fail");
                        callback.onSuccess(jSONObject4);
                        return;
                    }
                }
                break;
            case -1179205722:
                if (strOptString.equals("cameraFrameListenerStart")) {
                    ScopeRequest scopeRequest3 = new ScopeRequest();
                    scopeRequest3.addScope(bean2);
                    appletScopeManager.requestScope(this.h, scopeRequest3, new g(appletScopeManager, bean2, jSONObject, callback, strOptString));
                    return;
                }
                break;
            case -38038466:
                if (strOptString.equals("cameraFrameListenerStop")) {
                    d(jSONObject, callback);
                    return;
                }
                break;
            case 1484838379:
                if (strOptString.equals("takePhoto")) {
                    ScopeRequest scopeRequest4 = new ScopeRequest();
                    scopeRequest4.addScope(bean2);
                    appletScopeManager.requestScope(this.h, scopeRequest4, new d(appletScopeManager, bean2, jSONObject, callback, strOptString));
                    return;
                }
                break;
            case 1985172309:
                if (strOptString.equals("setZoom")) {
                    b(jSONObject, callback);
                    return;
                }
                break;
            case 2057201088:
                if (strOptString.equals("cameraFrameListenerRemove")) {
                    a(jSONObject, callback);
                    return;
                }
                break;
        }
        FLog.d$default("CameraModule", "invoke event=" + str + " param=" + jSONObject, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [T, com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean] */
    public final void a(String str, JSONObject jSONObject, AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, ICallback iCallback) {
        if (!b().c()) {
            FLog.d$default("CameraModule", "startRecord fail(No working camera)", null, 4, null);
            if (iCallback != null) {
                iCallback.onFail();
                return;
            }
            return;
        }
        IRealisticCamera<?> iRealisticCameraA = b().a();
        if (Intrinsics.areEqual((Object) (iRealisticCameraA != null ? Boolean.valueOf(iRealisticCameraA.h()) : null), (Object) true)) {
            if (iCallback != null) {
                iCallback.onFail(CallbackHandlerKt.apiFail(str, "Not allow to invoke startRecord in 'scanCode' mode"));
                return;
            }
            return;
        }
        IRealisticCamera<?> iRealisticCameraA2 = b().a();
        if (Intrinsics.areEqual((Object) (iRealisticCameraA2 != null ? Boolean.valueOf(iRealisticCameraA2.f()) : null), (Object) true)) {
            FLog.d$default("CameraModule", "startRecord fail(Already recording)", null, 4, null);
            if (iCallback != null) {
                CallbackHandlerKt.fail(iCallback, "is recording");
                return;
            }
            return;
        }
        k kVar = new k(appletScopeManager, scopeRequest, iCallback, str);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
        if (bean == 0) {
            Intrinsics.throwNpe();
        }
        objectRef.element = bean;
        kVar.a((AppletScopeBean) objectRef.element, "android.permission.CAMERA", new l(objectRef, kVar, appletScopeManager, scopeRequest, jSONObject, iCallback));
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        this.d.a(iCallback);
    }
}
