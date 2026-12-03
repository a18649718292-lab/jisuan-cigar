package com.finogeeks.lib.applet.camera.realistic;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.finogeeks.lib.applet.camera.virtual.IVirtualCamera;
import com.finogeeks.lib.applet.utils.z0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.zxing.Result;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IRealisticCamera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0006LMNOPQJ\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH&¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH&¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH&¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u000eH&¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0003H&¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0019H&¢\u0006\u0004\b\u001e\u0010\u001cJ\u0019\u0010!\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u001fH&¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020&2\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J-\u0010/\u001a\u00020\u00032\u0006\u0010*\u001a\u00028\u00002\b\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-H&¢\u0006\u0004\b/\u00100J!\u00105\u001a\u00020\u00032\u0006\u00102\u001a\u0002012\b\u00104\u001a\u0004\u0018\u000103H&¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\u00032\u000e\u0010.\u001a\n\u0012\u0004\u0012\u000201\u0018\u000107H&¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00032\u0006\u0010.\u001a\u00020:H&¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00032\u0006\u0010*\u001a\u00028\u0000H&¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\u00020\u00032\f\u0010.\u001a\b\u0012\u0004\u0012\u00020?07H&¢\u0006\u0004\b@\u00109J\u0017\u0010A\u001a\u00020\u00032\u0006\u0010.\u001a\u00020:H&¢\u0006\u0004\bA\u0010<R\u0014\u0010B\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0010R\u0014\u0010*\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020+8&X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000H8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006R"}, d2 = {"Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera;", "ID", "", "", "pause", "()V", "resume", "stop", "", "id", "getTag", "(I)Ljava/lang/Object;", "T", "getTagAs", "", "hasFrameSubscriptions", "()Z", "isPaused", "isPreviewing", "isRecording", "isScanMode", "isScanning", "removeTag", "(I)V", "restart", "", "flashMode", "setFlashMode", "(Ljava/lang/String;)V", "frameSize", "setFrameSize", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnScanListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setScanListener", "(Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnScanListener;)V", "tag", "setTag", "(ILjava/lang/Object;)V", "", "zoom", "setZoom", "(F)F", "cameraId", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$CameraStatus;", "startStatus", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnStartCallback;", "callback", "start", "(Ljava/lang/Object;Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$CameraStatus;Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnStartCallback;)V", "Ljava/io/File;", "output", "Lorg/json/JSONObject;", "param", "startRecord", "(Ljava/io/File;Lorg/json/JSONObject;)V", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnTakenCallback;", "stopRecord", "(Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnTakenCallback;)V", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnFrameCallback;", "subscribeFrame", "(Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnFrameCallback;)V", "switchTo", "(Ljava/lang/Object;)V", "Landroid/graphics/Bitmap;", "takePhoto", "unsubscribeFrame", "isStarted", "getCameraId", "()Ljava/lang/Object;", "getStatus", "()Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$CameraStatus;", "status", "Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera$AvailableCameraIds;", "getSupportedCameraIds", "()Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera$AvailableCameraIds;", "supportedCameraIds", "CameraStatus", "Companion", "OnFrameCallback", "OnScanListener", "OnStartCallback", "OnTakenCallback", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public interface IRealisticCamera<ID> {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$a */
    /* JADX INFO: compiled from: IRealisticCamera.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001:\u0001=B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\nJ8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\rJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u000b¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u000b¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&¢\u0006\u0004\b)\u0010*R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\n\"\u0004\b-\u0010.R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\n\"\u0004\b0\u0010.R\u0011\u00101\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u0010!\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010+\u001a\u0004\b7\u0010\n\"\u0004\b8\u0010.R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010+\u001a\u0004\b9\u0010\n\"\u0004\b:\u0010.R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b;\u00104R\u0016\u0010<\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00106¨\u0006>"}, d2 = {"Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$CameraStatus;", "", "", "resolution", "mode", "flashMode", "frameSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$CameraStatus;", "getDeviceZoom", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Lcom/finogeeks/lib/applet/utils/Size;", "getFrameSizeGeometry", "(Landroid/content/Context;)Lcom/finogeeks/lib/applet/utils/Size;", "viewSize", "getPhotoSize", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/utils/Size;)Lcom/finogeeks/lib/applet/utils/Size;", "maxZoom", "", "setDeviceMaxZoom", "(I)V", "zoom", "", "setDeviceZoom", "(I)F", "toDeviceCameraZoom", "(F)I", "Ljava/lang/String;", "getFlashMode", "setFlashMode", "(Ljava/lang/String;)V", "getFrameSize", "setFrameSize", "isScanMode", "()Z", "getMaxZoom", "()F", "maxZoomDevice", "I", "getMode", "setMode", "getResolution", "setResolution", "getZoom", "zoomDevice", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
    public static final /* data */ class a {
        private int a;
        private int b;
        private String c;
        private String d;
        private String e;
        private String f;
        public static final e k = new e(null);
        private static final Lazy g = LazyKt.lazy(b.b);
        private static final Lazy h = LazyKt.lazy(C0050a.b);
        private static final Lazy i = LazyKt.lazy(d.b);
        private static final Lazy j = LazyKt.lazy(c.b);

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IRealisticCamera.kt */
        static final class C0050a extends Lambda implements Function0<Map<String, ? extends z0>> {
            public static final C0050a b = new C0050a();

            C0050a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Map<String, ? extends z0> invoke() {
                return MapsKt.mapOf(TuplesKt.to("small", new z0(384, 288)), TuplesKt.to("medium", new z0(640, 480)), TuplesKt.to("large", new z0(960, 720)));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$a$b */
        /* JADX INFO: compiled from: IRealisticCamera.kt */
        static final class b extends Lambda implements Function0<Map<String, ? extends z0>> {
            public static final b b = new b();

            b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Map<String, ? extends z0> invoke() {
                return MapsKt.mapOf(TuplesKt.to("small", new z0(288, 384)), TuplesKt.to("medium", new z0(480, 640)), TuplesKt.to("large", new z0(720, 960)));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$a$c */
        /* JADX INFO: compiled from: IRealisticCamera.kt */
        static final class c extends Lambda implements Function0<Map<String, ? extends Integer>> {
            public static final c b = new c();

            c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Map<String, ? extends Integer> invoke() {
                return MapsKt.mapOf(TuplesKt.to("low", 720), TuplesKt.to("medium", 1080));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$a$d */
        /* JADX INFO: compiled from: IRealisticCamera.kt */
        static final class d extends Lambda implements Function0<Map<String, ? extends Integer>> {
            public static final d b = new d();

            d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Map<String, ? extends Integer> invoke() {
                return MapsKt.mapOf(TuplesKt.to("low", 960), TuplesKt.to("medium", 1440));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$a$e */
        /* JADX INFO: compiled from: IRealisticCamera.kt */
        public static final class e {
            static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(e.class), "frameSizeMapPortrait", "getFrameSizeMapPortrait()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(e.class), "frameSizeMapLandscape", "getFrameSizeMapLandscape()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(e.class), "resolutionMapPortrait", "getResolutionMapPortrait()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(e.class), "resolutionMapLandscape", "getResolutionMapLandscape()Ljava/util/Map;"))};

            private e() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final Map<String, z0> a() {
                Lazy lazy = a.h;
                e eVar = a.k;
                KProperty kProperty = a[1];
                return (Map) lazy.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final Map<String, z0> b() {
                Lazy lazy = a.g;
                e eVar = a.k;
                KProperty kProperty = a[0];
                return (Map) lazy.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final Map<String, Integer> c() {
                Lazy lazy = a.j;
                e eVar = a.k;
                KProperty kProperty = a[3];
                return (Map) lazy.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final Map<String, Integer> d() {
                Lazy lazy = a.i;
                e eVar = a.k;
                KProperty kProperty = a[2];
                return (Map) lazy.getValue();
            }

            public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final float a(int i, int i2) {
                if (i2 <= 0) {
                    return 1.0f;
                }
                float f = i2;
                float f2 = i / f;
                float f3 = 1;
                float f4 = (f + f3) / 10.0f;
                return f2 >= f3 ? f4 : ((float) Math.rint(((f2 * (f4 - f3)) + f3) * 10)) / 10.0f;
            }
        }

        public a() {
            this(null, null, null, null, 15, null);
        }

        public a(String resolution, String mode, String flashMode, String frameSize) {
            Intrinsics.checkParameterIsNotNull(resolution, "resolution");
            Intrinsics.checkParameterIsNotNull(mode, "mode");
            Intrinsics.checkParameterIsNotNull(flashMode, "flashMode");
            Intrinsics.checkParameterIsNotNull(frameSize, "frameSize");
            this.c = resolution;
            this.d = mode;
            this.e = flashMode;
            this.f = frameSize;
            this.a = 1;
            this.b = 1;
        }

        public final void a(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.e = str;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getE() {
            return this.e;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getF() {
            return this.f;
        }

        public final float d() {
            e eVar = k;
            int i2 = this.a;
            return eVar.a(i2, i2);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getD() {
            return this.d;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getC() {
            return this.c;
        }

        public final float g() {
            return k.a(this.b, this.a);
        }

        public final boolean h() {
            return Intrinsics.areEqual(this.d, "scanCode");
        }

        public int hashCode() {
            String str = this.c;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "CameraStatus(resolution=" + this.c + ", mode=" + this.d + ", flashMode=" + this.e + ", frameSize=" + this.f + ")";
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public final void b(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.f = str;
        }

        public final z0 a(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            Map mapB = resources.getConfiguration().orientation != 2 ? k.b() : k.a();
            z0 z0Var = (z0) mapB.get(this.f);
            if (z0Var != null) {
                return z0Var;
            }
            Object obj = mapB.get("medium");
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            return (z0) obj;
        }

        public final float b(int i2) {
            this.b = i2;
            return g();
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
        
            r8 = com.finogeeks.lib.applet.camera.realistic.IRealisticCamera.a.k.d().get(r7.c);
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
        
            if (r8 != null) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x005f, code lost:
        
            kotlin.jvm.internal.Intrinsics.throwNpe();
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
        
            r8 = ((java.lang.Number) r8).intValue();
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
        
            r8 = com.finogeeks.lib.applet.camera.realistic.IRealisticCamera.a.k.c().get(r7.c);
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
        
            if (r8 != null) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
        
            kotlin.jvm.internal.Intrinsics.throwNpe();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0092, code lost:
        
            r8 = ((java.lang.Number) r8).intValue();
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.finogeeks.lib.applet.utils.z0 a(android.content.Context r8, com.finogeeks.lib.applet.utils.z0 r9) {
            /*
                Method dump skipped, instruction units count: 204
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.camera.realistic.IRealisticCamera.a.a(android.content.Context, com.finogeeks.lib.applet.utils.z0):com.finogeeks.lib.applet.utils.z0");
        }

        public final void a(int i2) {
            this.a = i2;
        }

        public final int a(float f) {
            float f2 = 1;
            if (f <= f2) {
                return 0;
            }
            float fD = (f - f2) / (d() - f2);
            if (fD >= f2) {
                return this.a;
            }
            return (int) (fD * this.a);
        }

        public /* synthetic */ a(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "medium" : str, (i2 & 2) != 0 ? "normal" : str2, (i2 & 4) != 0 ? "auto" : str3, (i2 & 8) != 0 ? "medium" : str4);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$b */
    /* JADX INFO: compiled from: IRealisticCamera.kt */
    public static final class b {
        static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$c */
    /* JADX INFO: compiled from: IRealisticCamera.kt */
    public static final class c {
        public static <ID> boolean a(IRealisticCamera<ID> iRealisticCamera) {
            return Intrinsics.areEqual(iRealisticCamera.a(), iRealisticCamera.b().a()) || Intrinsics.areEqual(iRealisticCamera.a(), iRealisticCamera.b().b());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$d */
    /* JADX INFO: compiled from: IRealisticCamera.kt */
    public interface d {
        void a(IRealisticCamera<?> iRealisticCamera, byte[] bArr, int i, int i2);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$e */
    /* JADX INFO: compiled from: IRealisticCamera.kt */
    public interface e {
        void a(Result result);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$f */
    /* JADX INFO: compiled from: IRealisticCamera.kt */
    public interface f {
        void a(a aVar);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.b$g */
    /* JADX INFO: compiled from: IRealisticCamera.kt */
    public interface g<T> {
        void a(T t);

        void a(Throwable th);
    }

    static {
        b bVar = b.a;
    }

    float a(float f2);

    ID a();

    void a(d dVar);

    void a(e eVar);

    void a(g<File> gVar);

    void a(File file, JSONObject jSONObject);

    void a(String str);

    IVirtualCamera.a<ID> b();

    void b(d dVar);

    void b(g<Bitmap> gVar);

    void b(String str);

    boolean c();

    a d();

    void e();

    boolean f();

    boolean g();

    boolean h();

    boolean isStarted();

    void pause();

    void resume();

    void stop();
}
