package com.finogeeks.lib.applet.camera;

import android.app.Activity;
import androidx.collection.SparseArrayCompat;
import com.finogeeks.lib.applet.camera.realistic.IRealisticCamera;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.CameraHideParams;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.utils.ActivityScope;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinCameraManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u000289B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u0014*\u0006\u0012\u0002\b\u00030\u0011¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\b2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\u0011¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\nJ\u0015\u0010'\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u001c¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\b2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\u0011¢\u0006\u0004\b,\u0010#R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u0019008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\r008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u001e\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00102¨\u0006:"}, d2 = {"Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/camera/FinCameraManager$Callback;", "callback", "", "addCallback", "(Lcom/finogeeks/lib/applet/camera/FinCameraManager$Callback;)V", "", "webviewId", "Lorg/json/JSONObject;", "params", "addCameraParams", "(ILorg/json/JSONObject;)V", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera;", "currentCamera", "()Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera;", "T", "currentCameraAs", "getCameraParams", "(I)Lorg/json/JSONObject;", "id", "Lcom/finogeeks/lib/applet/model/CameraHideParams;", "getCameraStatus", "(I)Lcom/finogeeks/lib/applet/model/CameraHideParams;", "", "isHideCamera", "(I)Z", "isWorking", "()Z", UserMessageType.CAMERA, "registerCamera", "(Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera;)V", "release", "()V", "removeCallback", "removeCameraStatus", "(I)V", AppConfig.NAVIGATION_STYLE_HIDE, "setHideCamera", "(IZ)V", "unregisterCamera", "Ljava/util/concurrent/CopyOnWriteArrayList;", "callbacks", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/collection/SparseArrayCompat;", "cameraHideStatus", "Landroidx/collection/SparseArrayCompat;", "cameraParams", "Ljava/util/LinkedList;", "cameraStack", "Ljava/util/LinkedList;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinCameraManager {
    private final LinkedList<IRealisticCamera<?>> a;
    private final CopyOnWriteArrayList<b> b;
    private final SparseArrayCompat<Boolean> c;
    private final SparseArrayCompat<CameraHideParams> d;
    private final SparseArrayCompat<JSONObject> e;
    private final Host f;
    public static final c h = new c(null);
    private static final ActivityScope<FinCameraManager> g = new ActivityScope<>();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.a$a */
    /* JADX INFO: compiled from: FinCameraManager.kt */
    public static final class a extends LifecycleObserverAdapter {
        a() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onDestroy() {
            FinCameraManager.this.e();
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onPause() {
            IRealisticCamera<?> iRealisticCameraA;
            IRealisticCamera<?> iRealisticCameraA2;
            if (PermissionKt.isPermissionGranted(FinCameraManager.this.f.getL(), "android.permission.CAMERA") && FinCameraManager.this.c()) {
                IRealisticCamera<?> iRealisticCameraA3 = FinCameraManager.this.a();
                if (Intrinsics.areEqual((Object) (iRealisticCameraA3 != null ? Boolean.valueOf(iRealisticCameraA3.f()) : null), (Object) true) && (iRealisticCameraA2 = FinCameraManager.this.a()) != null) {
                    iRealisticCameraA2.a((IRealisticCamera.g<File>) null);
                }
                IRealisticCamera<?> iRealisticCameraA4 = FinCameraManager.this.a();
                if (!Intrinsics.areEqual((Object) (iRealisticCameraA4 != null ? Boolean.valueOf(iRealisticCameraA4.g()) : null), (Object) true) || (iRealisticCameraA = FinCameraManager.this.a()) == null) {
                    return;
                }
                iRealisticCameraA.pause();
            }
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onResume() {
            PageCore pageCore;
            if (PermissionKt.isPermissionGranted(FinCameraManager.this.f.getL(), "android.permission.CAMERA") && FinCameraManager.this.c()) {
                IRealisticCamera<?> iRealisticCameraA = FinCameraManager.this.a();
                if (Intrinsics.areEqual((Object) (iRealisticCameraA != null ? Boolean.valueOf(iRealisticCameraA.c()) : null), (Object) true)) {
                    IRealisticCamera<?> iRealisticCameraA2 = FinCameraManager.this.a();
                    if (iRealisticCameraA2 != null) {
                        iRealisticCameraA2.resume();
                    }
                    Page pageR = FinCameraManager.this.f.r();
                    if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    IRealisticCamera<?> iRealisticCameraA3 = FinCameraManager.this.a();
                    if (iRealisticCameraA3 == null) {
                        Intrinsics.throwNpe();
                    }
                    PageCore.a(pageCore, "onCameraInitDone", jSONObject.put("maxZoom", Float.valueOf(iRealisticCameraA3.d().d())).toString(), null, null, 12, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.a$b */
    /* JADX INFO: compiled from: FinCameraManager.kt */
    public interface b {
        void a(IRealisticCamera<?> iRealisticCamera);

        void b(IRealisticCamera<?> iRealisticCamera);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.a$c */
    /* JADX INFO: compiled from: FinCameraManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/camera/FinCameraManager$Companion;", "", "()V", "TAG", "", "scope", "Lcom/finogeeks/lib/applet/utils/ActivityScope;", "Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "obtain", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.a$c$a */
        /* JADX INFO: compiled from: FinCameraManager.kt */
        static final class a extends Lambda implements Function1<Activity, FinCameraManager> {
            final /* synthetic */ Host b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Host host) {
                super(1);
                this.b = host;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FinCameraManager invoke(Activity it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return new FinCameraManager(this.b, null);
            }
        }

        private c() {
        }

        public final FinCameraManager a(Host host) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            return (FinCameraManager) FinCameraManager.g.a(host.getL(), new a(host));
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private FinCameraManager(Host host) {
        this.f = host;
        this.a = new LinkedList<>();
        this.b = new CopyOnWriteArrayList<>();
        this.c = new SparseArrayCompat<>();
        this.d = new SparseArrayCompat<>();
        this.e = new SparseArrayCompat<>();
        host.getLifecycleRegistry().addObserver(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            this.a.get(size).stop();
        }
        this.a.clear();
        this.b.clear();
    }

    public final boolean c() {
        return !this.a.isEmpty();
    }

    public final IRealisticCamera<?> a() {
        return (IRealisticCamera) CollectionsKt.lastOrNull((List) this.a);
    }

    public final <T extends IRealisticCamera<?>> T b() {
        T t = (T) a();
        if (t instanceof IRealisticCamera) {
            return t;
        }
        return null;
    }

    public final boolean c(int i) {
        Boolean bool = this.c.get(i, false);
        Intrinsics.checkExpressionValueIsNotNull(bool, "isHideCamera.get(id, false)");
        return bool.booleanValue();
    }

    public final void d(int i) {
        this.d.remove(i);
    }

    public final void a(int i, JSONObject params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        this.e.put(i, params);
    }

    public final void b(IRealisticCamera<?> camera) {
        Intrinsics.checkParameterIsNotNull(camera, "camera");
        boolean zAreEqual = Intrinsics.areEqual(camera, (IRealisticCamera) CollectionsKt.lastOrNull((List) this.a));
        this.a.remove(camera);
        if (zAreEqual && (!this.a.isEmpty())) {
            ((IRealisticCamera) CollectionsKt.last((List) this.a)).resume();
        }
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(camera);
        }
    }

    public final JSONObject a(int i) {
        return this.e.get(i);
    }

    public final void a(IRealisticCamera<?> camera) {
        Intrinsics.checkParameterIsNotNull(camera, "camera");
        if (this.a.contains(camera)) {
            return;
        }
        if (!this.a.isEmpty()) {
            ((IRealisticCamera) CollectionsKt.last((List) this.a)).pause();
        }
        this.a.add(camera);
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b(camera);
        }
    }

    public /* synthetic */ FinCameraManager(Host host, DefaultConstructorMarker defaultConstructorMarker) {
        this(host);
    }

    public final CameraHideParams b(int i) {
        CameraHideParams cameraHideParams = this.d.get(i);
        if (cameraHideParams != null) {
            return cameraHideParams;
        }
        CameraHideParams cameraHideParams2 = new CameraHideParams("");
        this.d.put(i, cameraHideParams2);
        return cameraHideParams2;
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.c.put(i, Boolean.valueOf(z));
        } else {
            this.c.remove(i);
        }
    }
}
