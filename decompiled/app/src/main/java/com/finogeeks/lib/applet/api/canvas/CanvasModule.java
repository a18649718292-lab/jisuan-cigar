package com.finogeeks.lib.applet.api.canvas;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.ValueCallback;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.canvas.FinCanvasManager;
import com.finogeeks.lib.applet.canvas._2d.ICanvas2D;
import com.finogeeks.lib.applet.canvas._2d.paint.FontDelegate;
import com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint;
import com.finogeeks.lib.applet.canvas.image.ImageData;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvas;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvasContext;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.Canvas2DContext;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.Canvas2DView;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.f1;
import com.huawei.hms.network.embedded.g4;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CanvasModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002=>B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ&\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\r\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JB\u0010\u001f\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u001b*\u00020\u001a\"\u0004\b\u0001\u0010\u001c2\u0006\u0010\u0013\u001a\u00020\u00072\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d¢\u0006\u0002\b\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J8\u0010\"\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0013\u001a\u00020\u00072\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\u0002\b\u001eH\u0002¢\u0006\u0004\b\"\u0010 JD\u0010'\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0013\u001a\u00020\u00072\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\u0002\b\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b)\u0010*R!\u00101\u001a\b\u0012\u0004\u0012\u00020,0+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010.\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/finogeeks/lib/applet/api/canvas/CanvasModule;", "Lcom/finogeeks/lib/applet/api/SyncApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "canvasId", "Lorg/json/JSONArray;", "actions", "", "reserve", "drawCanvas", "(Ljava/lang/String;Lorg/json/JSONArray;Z)V", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext;", "C", "T", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "invokeCanvasContext", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvas;", "invokeCanvasView", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "onGet", "Lkotlin/Function0;", "or", "invokeNewCanvasOr", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "notifyPageCanvasMethod", "(Lorg/json/JSONObject;)Ljava/lang/String;", "Ljava/util/Queue;", "Lcom/finogeeks/lib/applet/api/canvas/CanvasModule$DrawResult;", "drawResults$delegate", "Lkotlin/Lazy;", "getDrawResults", "()Ljava/util/Queue;", "drawResults", "Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;", "finCanvasManager$delegate", "getFinCanvasManager", "()Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;", "finCanvasManager", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider$delegate", "getTempDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider", "Companion", "DrawResult", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CanvasModule extends SyncApi {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CanvasModule.class), "finCanvasManager", "getFinCanvasManager()Lcom/finogeeks/lib/applet/canvas/FinCanvasManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CanvasModule.class), "tempDirProvider", "getTempDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CanvasModule.class), "drawResults", "getDrawResults()Ljava/util/Queue;"))};
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final Host d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$a */
    /* JADX INFO: compiled from: CanvasModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$b */
    /* JADX INFO: compiled from: CanvasModule.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/api/canvas/CanvasModule$DrawResult;", "", "", "success", "", "errMsg", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "component1", "()Z", "component2", "copy", "(ZLjava/lang/String;)Lcom/finogeeks/lib/applet/api/canvas/CanvasModule$DrawResult;", "Ljava/lang/String;", "getErrMsg", "Z", "getSuccess", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
    private static final /* data */ class b {
        public static final a c = new a(null);
        private final boolean a;
        private final String b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$b$a */
        /* JADX INFO: compiled from: CanvasModule.kt */
        public static final class a {
            private a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final b a() {
                return new b(true, null, 2, 0 == true ? 1 : 0);
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(String errMsg) {
                Intrinsics.checkParameterIsNotNull(errMsg, "errMsg");
                return new b(false, errMsg);
            }
        }

        public b(boolean z, String errMsg) {
            Intrinsics.checkParameterIsNotNull(errMsg, "errMsg");
            this.a = z;
            this.b = errMsg;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getB() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getA() {
            return this.a;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return this.a == bVar.a && Intrinsics.areEqual(this.b, bVar.b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.a;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            String str = this.b;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "DrawResult(success=" + this.a + ", errMsg=" + this.b + ")";
        }

        public /* synthetic */ b(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? "" : str);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$c */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class c extends Lambda implements Function1<Canvas2DContext, Unit> {
        final /* synthetic */ JSONArray b;
        final /* synthetic */ boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(JSONArray jSONArray, boolean z) {
            super(1);
            this.b = jSONArray;
            this.c = z;
        }

        public final void a(Canvas2DContext receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.newDrawEvent(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas2DContext canvas2DContext) {
            a(canvas2DContext);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$d */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class d extends Lambda implements Function0<LinkedList<b>> {
        public static final d b = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final LinkedList<b> invoke() {
            return new LinkedList<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$e */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class e extends Lambda implements Function0<FinCanvasManager> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinCanvasManager invoke() {
            return FinCanvasManager.f.a(CanvasModule.this.d.getL());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$f */
    /* JADX INFO: compiled from: CanvasModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function1<Canvas2DContext, Unit> {
        final /* synthetic */ JSONObject c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ String e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$f$a */
        /* JADX INFO: compiled from: CanvasModule.kt */
        static final class a extends Lambda implements Function1<File, Unit> {
            a() {
                super(1);
            }

            public final void a(File it) throws JSONException {
                Intrinsics.checkParameterIsNotNull(it, "it");
                f fVar = f.this;
                ICallback iCallback = fVar.d;
                if (iCallback != null) {
                    JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(fVar.e);
                    jSONObjectApiOk.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, FinFileResourceUtil.SCHEME + it.getName());
                    iCallback.onSuccess(jSONObjectApiOk);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(File file) throws JSONException {
                a(file);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$f$b */
        /* JADX INFO: compiled from: CanvasModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", com.umeng.analytics.pro.f.U, "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class b extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$f$b$a */
            /* JADX INFO: compiled from: CanvasModule.kt */
            static final class a extends Lambda implements Function1<String, String> {
                final /* synthetic */ Throwable b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(Throwable th) {
                    super(1);
                    this.b = th;
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(String str) {
                    return "Unknown error(" + this.b.getClass().getName() + g4.l;
                }
            }

            b() {
                super(1);
            }

            public final void a(Throwable error) {
                Intrinsics.checkParameterIsNotNull(error, "error");
                f fVar = f.this;
                ICallback iCallback = fVar.d;
                if (iCallback != null) {
                    iCallback.onFail(CallbackHandlerKt.apiFail(fVar.e, u.a(error.getMessage(), new a(error))));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                a(th);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(JSONObject jSONObject, ICallback iCallback, String str) {
            super(1);
            this.c = jSONObject;
            this.d = iCallback;
            this.e = str;
        }

        public final void a(Canvas2DContext receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            File dirForWrite = CanvasModule.this.d().getDirForWrite();
            double dOptDouble = this.c.optDouble("x");
            Double dValueOf = Double.valueOf(0.0d);
            float fA = (float) s.a(dOptDouble, dValueOf);
            float fA2 = (float) s.a(this.c.optDouble("y"), dValueOf);
            float fA3 = (float) s.a(this.c.optDouble("width"), Float.valueOf(receiver.getICanvas().getWidthDp() - fA));
            float fA4 = (float) s.a(this.c.optDouble("height"), Float.valueOf(receiver.getICanvas().getHeightDp() - fA2));
            int iRoundToInt = MathKt.roundToInt(s.a(this.c.optDouble("destWidth"), (Number) (-1)));
            int iRoundToInt2 = MathKt.roundToInt(s.a(this.c.optDouble("destHeight"), (Number) (-1)));
            String fileType = this.c.optString("fileType", "png");
            float fOptDouble = (float) this.c.optDouble("quality", 1.0d);
            Intrinsics.checkExpressionValueIsNotNull(fileType, "fileType");
            receiver.canvasToTempFilePath(dirForWrite, fA, fA2, fA3, fA4, iRoundToInt, iRoundToInt2, fileType, fOptDouble, new a(), new b());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas2DContext canvas2DContext) {
            a(canvas2DContext);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$g */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class g extends Lambda implements Function1<ICanvas2D, String> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(JSONObject jSONObject, String str, String str2) {
            super(1);
            this.b = jSONObject;
            this.c = str;
            this.d = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(ICanvas2D receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                ImageData imageDataA = receiver.getE().a(this.b.optInt("x", 0), this.b.optInt("y", 0), this.b.optInt("width", 0), this.b.optInt("height", 0));
                ByteBuffer byteBufferA = imageDataA.a();
                byteBufferA.rewind();
                byte[] bArr = new byte[byteBufferA.limit()];
                byteBufferA.get(bArr);
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(this.c);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", strEncodeToString);
                jSONObject.put("width", imageDataA.getWidth());
                jSONObject.put("height", imageDataA.getHeight());
                jSONObjectApiOk.put("data", jSONObject);
                return jSONObjectApiOk.toString();
            } catch (Throwable th) {
                th.printStackTrace();
                return CallbackHandlerKt.apiFailString(this.c, this.d + " - " + th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$h */
    /* JADX INFO: compiled from: CanvasModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ JSONObject c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$h$a */
        /* JADX INFO: compiled from: CanvasModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext$ImageData;", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
        static final class a<V> implements Callable<Canvas2DContext.ImageData> {
            final /* synthetic */ int b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;
            final /* synthetic */ int e;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CanvasModule.kt */
            static final class C0021a extends Lambda implements Function1<Canvas2DContext, Canvas2DContext.ImageData> {
                C0021a() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Canvas2DContext.ImageData invoke(Canvas2DContext receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    a aVar = a.this;
                    return receiver.getImageData(aVar.b, aVar.c, aVar.d, aVar.e);
                }
            }

            a(int i, int i2, int i3, int i4) {
                this.b = i;
                this.c = i2;
                this.d = i3;
                this.e = i4;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public final Canvas2DContext.ImageData call() {
                h hVar = h.this;
                Object objA = CanvasModule.this.a(hVar.d, new C0021a());
                if (objA == null) {
                    Intrinsics.throwNpe();
                }
                return (Canvas2DContext.ImageData) objA;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(JSONObject jSONObject, String str, String str2, String str3) {
            super(0);
            this.c = jSONObject;
            this.d = str;
            this.e = str2;
            this.f = str3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() throws ExecutionException, JSONException, InterruptedException {
            int iOptInt = this.c.optInt("x", 0);
            int iOptInt2 = this.c.optInt("y", 0);
            if (!com.finogeeks.lib.applet.modules.ext.q.a(this.c, "width", "height")) {
                return CallbackHandlerKt.apiFailString(this.e, this.f + " - No width or height");
            }
            FutureTask futureTask = new FutureTask(new a(iOptInt, iOptInt2, this.c.optInt("width"), this.c.optInt("height")));
            f1.a().post(futureTask);
            Object obj = futureTask.get();
            Intrinsics.checkExpressionValueIsNotNull(obj, "task.get()");
            Canvas2DContext.ImageData imageData = (Canvas2DContext.ImageData) obj;
            String strEncodeToString = Base64.encodeToString(imageData.getBytes(), 2);
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(this.e);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", strEncodeToString);
            jSONObject.put("width", imageData.getWidth());
            jSONObject.put("height", imageData.getHeight());
            jSONObjectApiOk.put("data", jSONObject);
            String string = jSONObjectApiOk.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "apiOk(event).apply {\n   …             }.toString()");
            return string;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$i */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class i extends Lambda implements Function1<ICanvas2D, String> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(JSONObject jSONObject, String str) {
            super(1);
            this.b = jSONObject;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(ICanvas2D receiver) throws JSONException {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            com.finogeeks.lib.applet.canvas.context.a e = receiver.getE();
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("method", "putImageData");
            jSONObject2.put("data", new JSONArray().put(this.b));
            JSONObject jSONObjectPut = jSONObject.put("actions", jSONArray.put(jSONObject2)).put("reserve", true);
            Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(\n      …   ).put(\"reserve\", true)");
            e.a(jSONObjectPut);
            return CallbackHandlerKt.apiOk(this.c).toString();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$j */
    /* JADX INFO: compiled from: CanvasModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ JSONObject c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ String f;
        final /* synthetic */ byte[] g;
        final /* synthetic */ String h;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$j$a */
        /* JADX INFO: compiled from: CanvasModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        static final class a implements Runnable {
            final /* synthetic */ float c;
            final /* synthetic */ float d;
            final /* synthetic */ int e;
            final /* synthetic */ int f;
            final /* synthetic */ int g;
            final /* synthetic */ int h;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CanvasModule.kt */
            static final class C0022a extends Lambda implements Function1<Canvas2DContext, Unit> {
                C0022a() {
                    super(1);
                }

                public final void a(Canvas2DContext receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    byte[] bytes = j.this.g;
                    Intrinsics.checkExpressionValueIsNotNull(bytes, "bytes");
                    a aVar = a.this;
                    j jVar = j.this;
                    receiver.putImageData(bytes, jVar.d, jVar.e, aVar.c, aVar.d, aVar.e, aVar.f, aVar.g, aVar.h);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Canvas2DContext canvas2DContext) {
                    a(canvas2DContext);
                    return Unit.INSTANCE;
                }
            }

            a(float f, float f2, int i, int i2, int i3, int i4) {
                this.c = f;
                this.d = f2;
                this.e = i;
                this.f = i2;
                this.g = i3;
                this.h = i4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                j jVar = j.this;
                CanvasModule.this.a(jVar.f, new C0022a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(JSONObject jSONObject, int i, int i2, String str, byte[] bArr, String str2) {
            super(0);
            this.c = jSONObject;
            this.d = i;
            this.e = i2;
            this.f = str;
            this.g = bArr;
            this.h = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            double dOptDouble = this.c.optDouble("x");
            Double dValueOf = Double.valueOf(0.0d);
            float fA = (float) s.a(dOptDouble, dValueOf);
            float fA2 = (float) s.a(this.c.optDouble("y"), dValueOf);
            int iOptInt = this.c.optInt("dirtyX", 0);
            int iOptInt2 = this.c.optInt("dirtyY", 0);
            f1.a().post(new a(fA, fA2, iOptInt, iOptInt2, this.c.optInt("dirtyWidth", this.d - iOptInt), this.c.optInt("dirtyHeight", this.e - iOptInt2)));
            return CallbackHandlerKt.apiOk(this.h).toString();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$k */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class k extends Lambda implements Function1<ICanvas2D, String> {
        final /* synthetic */ Bitmap.CompressFormat b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Bitmap.CompressFormat compressFormat, int i, String str, String str2, String str3) {
            super(1);
            this.b = compressFormat;
            this.c = i;
            this.d = str;
            this.e = str2;
            this.f = str3;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(ICanvas2D receiver) throws JSONException, IOException {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            ImageData imageDataA = receiver.getE().a(0, 0, (int) receiver.getI().c().floatValue(), (int) receiver.getI().b().floatValue());
            File tempFile = File.createTempFile("temp", "");
            Bitmap b = imageDataA.getB();
            Bitmap.CompressFormat compressFormat = this.b;
            int i = this.c;
            Intrinsics.checkExpressionValueIsNotNull(tempFile, "tempFile");
            b.compress(compressFormat, i, new FileOutputStream(tempFile));
            String strEncodeToString = Base64.encodeToString(FilesKt.readBytes(tempFile), 2);
            tempFile.delete();
            return CallbackHandlerKt.apiOk(this.d).put("method", this.e).put("data", "data:" + this.f + ";base64," + strEncodeToString).toString();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$l */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str, String str2) {
            super(0);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return CallbackHandlerKt.apiFail(this.b).put("method", this.c).toString();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$m */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class m extends Lambda implements Function1<ICanvas2D, Float> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(String str) {
            super(1);
            this.b = str;
        }

        public final float a(ICanvas2D receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            com.finogeeks.lib.applet.canvas.context.a e = receiver.getE();
            String text = this.b;
            Intrinsics.checkExpressionValueIsNotNull(text, "text");
            return e.d(text).a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(ICanvas2D iCanvas2D) {
            return Float.valueOf(a(iCanvas2D));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$n */
    /* JADX INFO: compiled from: CanvasModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 1, 16})
    static final class n extends Lambda implements Function0<Float> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$n$a */
        /* JADX INFO: compiled from: CanvasModule.kt */
        static final class a extends Lambda implements Function1<Canvas2DContext, Float> {
            a() {
                super(1);
            }

            public final float a(Canvas2DContext receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                String text = n.this.d;
                Intrinsics.checkExpressionValueIsNotNull(text, "text");
                return receiver.measureText(text);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Canvas2DContext canvas2DContext) {
                return Float.valueOf(a(canvas2DContext));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(String str, String str2) {
            super(0);
            this.c = str;
            this.d = str2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return (Float) CanvasModule.this.a(this.c, new a());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$o */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class o<T> extends Lambda implements Function1<ICanvas, T> {
        final /* synthetic */ Function1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(Function1 function1) {
            super(1);
            this.b = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(ICanvas receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            Function1 function1 = this.b;
            ICanvasContext canvasContext = receiver.getCanvasContext();
            if (canvasContext != null) {
                return (T) function1.invoke(canvasContext);
            }
            throw new TypeCastException("null cannot be cast to non-null type C");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$p */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class p<T> implements ValueCallback<String> {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ Ref.ObjectRef b;
        final /* synthetic */ CountDownLatch c;

        p(JSONObject jSONObject, Ref.ObjectRef objectRef, CountDownLatch countDownLatch) {
            this.a = jSONObject;
            this.b = objectRef;
            this.c = countDownLatch;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) {
            Object jSONObject;
            StringBuilder sb = new StringBuilder("notifyPageCanvasMethod(");
            JSONObject jSONObject2 = this.a;
            sb.append(jSONObject2 != null ? jSONObject2.optString("method") : null);
            sb.append(") ValueCallback-");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" value.size=");
            sb.append(str != null ? Integer.valueOf(str.length()) : null);
            sb.append(" value=");
            sb.append(str);
            FLog.d$default("CanvasModule", sb.toString(), null, 4, null);
            try {
                jSONObject = new JSONObject(u.g(str));
            } catch (Exception e) {
                FLog.d$default("CanvasModule", "notifyPageCanvasMethod ValueCallback value is not json object. " + e, null, 4, null);
                jSONObject = str;
            }
            this.b.element = (T) CallbackHandlerKt.apiOk("canvasMethod").put("data", jSONObject).toString();
            this.c.countDown();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h.a$q */
    /* JADX INFO: compiled from: CanvasModule.kt */
    static final class q extends Lambda implements Function0<AppletTempDirProvider> {
        q() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTempDirProvider invoke() {
            AppletTempDirProvider.Companion companion = AppletTempDirProvider.INSTANCE;
            Context context = CanvasModule.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            return companion.createByAppConfig(context, CanvasModule.this.d.getAppConfig());
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.d = host;
        this.a = LazyKt.lazy(new e());
        this.b = LazyKt.lazy(new q());
        this.c = LazyKt.lazy(d.b);
    }

    private final Queue<b> b() {
        Lazy lazy = this.c;
        KProperty kProperty = e[2];
        return (Queue) lazy.getValue();
    }

    private final FinCanvasManager c() {
        Lazy lazy = this.a;
        KProperty kProperty = e[0];
        return (FinCanvasManager) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppletTempDirProvider d() {
        Lazy lazy = this.b;
        KProperty kProperty = e[1];
        return (AppletTempDirProvider) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"drawCanvas", "drawCanvasSync", "invokeCanvasApi", "canvasMethod"};
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi
    public String invoke(String event, JSONObject param) throws JSONException {
        String strOptString;
        Float fValueOf;
        Triple triple;
        FLog.d$default("CanvasModule", "invoke event=" + event + " param=" + param, null, 4, null);
        if (event == null) {
            return null;
        }
        int iHashCode = event.hashCode();
        if (iHashCode == -564098116) {
            if (!event.equals("drawCanvas")) {
                return null;
            }
            if (param == null) {
                b().offer(b.c.a("param is null"));
                return null;
            }
            String canvasId = param.optString("canvasId");
            if (com.finogeeks.lib.applet.modules.ext.q.b(param)) {
                b().offer(b.c.a("canvasId is null"));
                return null;
            }
            FinCanvasManager finCanvasManagerC = c();
            Intrinsics.checkExpressionValueIsNotNull(canvasId, "canvasId");
            ICanvas2D iCanvas2DA = finCanvasManagerC.a(canvasId);
            if (iCanvas2DA != null) {
                String strA = iCanvas2DA.getE().a(param);
                if (strA == null || strA.length() == 0) {
                    b().offer(b.c.a());
                    return null;
                }
                b().offer(b.c.a(strA));
                return null;
            }
            JSONArray jSONArrayOptJSONArray = param.optJSONArray("actions");
            if (jSONArrayOptJSONArray == null) {
                b().offer(b.c.a("actions is null"));
                return null;
            }
            a(canvasId, jSONArrayOptJSONArray, param.optBoolean("reserve", false));
            b().offer(b.c.a());
            return null;
        }
        if (iHashCode == 1549652057) {
            if (event.equals("canvasMethod")) {
                return a(param);
            }
            return null;
        }
        if (iHashCode != 1604574327 || !event.equals("drawCanvasSync") || param == null || (strOptString = param.optString("canvasId")) == null) {
            return null;
        }
        String strG = u.g(param.optString("method"));
        int iHashCode2 = strG.hashCode();
        if (iHashCode2 == -1813545045) {
            if (!strG.equals("measureText")) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject = param.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                return CallbackHandlerKt.apiFail(event).toString();
            }
            String strOptString2 = jSONObjectOptJSONObject.optString("font");
            String strOptString3 = jSONObjectOptJSONObject.optString("text");
            if (u.b((CharSequence) strOptString2)) {
                Paint paint = new Paint();
                FontDelegate fontDelegateA = FontDelegate.p.a(strOptString2);
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                IWebPaint.a aVarB = fontDelegateA.b(context);
                paint.setTypeface(aVarB.b());
                paint.setTextSize(aVarB.a());
                fValueOf = Float.valueOf(paint.measureText(strOptString3));
            } else {
                fValueOf = (Float) a(strOptString, new m(strOptString3), new n(strOptString, strOptString3));
            }
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(event);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", strG);
            jSONObject.put("width", fValueOf);
            jSONObjectApiOk.put("data", jSONObject);
            return jSONObjectApiOk.toString();
        }
        if (iHashCode2 == -888252177) {
            if (!strG.equals("getImageData")) {
                return null;
            }
            FLog.d$default("CanvasModule", "getImageData param=" + param + " data=" + param.opt("data"), null, 4, null);
            JSONObject jSONObjectOptJSONObject2 = param.optJSONObject("data");
            return jSONObjectOptJSONObject2 != null ? (String) a(strOptString, new g(jSONObjectOptJSONObject2, event, strG), new h(jSONObjectOptJSONObject2, strOptString, event, strG)) : CallbackHandlerKt.apiFail(event).toString();
        }
        if (iHashCode2 != -220030358) {
            if (iHashCode2 != 1587041622 || !strG.equals("putImageData")) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject3 = param.optJSONObject("data");
            if (jSONObjectOptJSONObject3 == null) {
                return CallbackHandlerKt.apiFail(event).toString();
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("imgData");
            return jSONObjectOptJSONObject4 != null ? (String) a(strOptString, new i(jSONObjectOptJSONObject3, event), new j(jSONObjectOptJSONObject3, jSONObjectOptJSONObject4.optInt("width"), jSONObjectOptJSONObject4.optInt("height"), strOptString, Base64.decode(jSONObjectOptJSONObject4.optString("data"), 2), event)) : CallbackHandlerKt.apiFail(event).toString();
        }
        if (!strG.equals("toDataURL")) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray2 = param.optJSONArray("data");
        if (jSONArrayOptJSONArray2 == null) {
            return CallbackHandlerKt.apiFail(event).put("method", strG).toString();
        }
        String strOptString4 = jSONArrayOptJSONArray2.optString(0, "image/png");
        if (com.finogeeks.lib.applet.modules.ext.c.a(strOptString4, "image/jpg", "image/jpeg", "image/webp")) {
            float fOptDouble = (float) jSONArrayOptJSONArray2.optDouble(1, 0.92d);
            if (fOptDouble < 0 || fOptDouble > 1) {
                fOptDouble = 0.92f;
            }
            triple = new Triple(Integer.valueOf((int) (fOptDouble * 100)), (Intrinsics.areEqual(strOptString4, "image/jpg") || Intrinsics.areEqual(strOptString4, "image/jpeg")) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP, strOptString4);
        } else {
            triple = new Triple(100, Bitmap.CompressFormat.PNG, "image/png");
        }
        return (String) a(strOptString, new k((Bitmap.CompressFormat) triple.component2(), ((Number) triple.component1()).intValue(), event, strG, (String) triple.component3()), new l(event, strG));
    }

    private final <T> T b(String str, Function1<? super ICanvas, ? extends T> function1) {
        PageCore pageCore;
        Canvas2DView canvas2DView;
        Page pageR = this.d.r();
        if (pageR == null || (pageCore = pageR.getPageCore()) == null || (canvas2DView = (Canvas2DView) pageCore.findViewWithTag(str)) == null) {
            return null;
        }
        return function1.invoke(canvas2DView);
    }

    private final <T> T a(String str, Function1<? super ICanvas2D, ? extends T> function1, Function0<? extends T> function0) {
        ICanvas2D iCanvas2DA = c().a(str);
        if (iCanvas2DA != null) {
            return function1.invoke(iCanvas2DA);
        }
        return function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <C extends ICanvasContext, T> T a(String str, Function1<? super C, ? extends T> function1) {
        return (T) b(str, new o(function1));
    }

    private final void a(String str, JSONArray jSONArray, boolean z) {
        a(str, new c(jSONArray, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String a(JSONObject jSONObject) throws InterruptedException {
        PageCore pageCore;
        StringBuilder sb = new StringBuilder("notifyPageCanvasMethod start-");
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        FLog.d$default("CanvasModule", sb.toString(), null, 4, null);
        Page pageR = this.d.r();
        if (pageR != null && (pageCore = pageR.getPageCore()) != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            PageCore.a(pageCore, "custom_event_canvasMethod", String.valueOf(jSONObject), null, new p(jSONObject, objectRef, countDownLatch), 4, null);
            countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
            FLog.d$default("CanvasModule", "notifyPageCanvasMethod result: " + ((String) objectRef.element), null, 4, null);
            String str = (String) objectRef.element;
            return str == null ? CallbackHandlerKt.apiFail("canvasMethod").toString() : str;
        }
        return CallbackHandlerKt.apiFail("canvasMethod").toString();
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi, com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException, IOException {
        JSONObject jSONObjectApiFail;
        String strOptString;
        Pair pair;
        int iHashCode;
        FLog.d$default("CanvasModule", "invoke(async) event=" + event + " params=" + param, null, 4, null);
        if (event != null && param != null) {
            int iHashCode2 = event.hashCode();
            if (iHashCode2 != -564098116) {
                if (iHashCode2 == 2136461322 && event.equals("invokeCanvasApi") && (strOptString = param.optString("method")) != null) {
                    int iHashCode3 = strOptString.hashCode();
                    if (iHashCode3 != -2126000824) {
                        if (iHashCode3 == 1897635639 && strOptString.equals("createOffscreenCanvas")) {
                            int iOptInt = param.optInt("width");
                            int iOptInt2 = param.optInt("height");
                            String canvasId = param.optString("canvasId");
                            if (iOptInt <= 0) {
                                iOptInt = 1;
                            }
                            int i2 = iOptInt2 <= 0 ? 1 : iOptInt2;
                            if (TextUtils.isEmpty(canvasId)) {
                                if (callback != null) {
                                    callback.onFail(CallbackHandlerKt.apiFail(event, "canvasId is null or empty"));
                                    return;
                                }
                                return;
                            } else {
                                FinCanvasManager finCanvasManagerC = c();
                                Intrinsics.checkExpressionValueIsNotNull(canvasId, "canvasId");
                                finCanvasManagerC.a(canvasId, iOptInt, i2);
                                if (callback != null) {
                                    callback.onSuccess(CallbackHandlerKt.apiOk(event));
                                }
                            }
                        }
                    } else if (strOptString.equals("canvasToTempFilePath")) {
                        String canvasId2 = param.optString("canvasId");
                        FinCanvasManager finCanvasManagerC2 = c();
                        Intrinsics.checkExpressionValueIsNotNull(canvasId2, "canvasId");
                        ICanvas2D iCanvas2DA = finCanvasManagerC2.a(canvasId2);
                        if (iCanvas2DA != null) {
                            float fA = (float) s.a(param.optDouble("x", 0.0d), Double.valueOf(0.0d));
                            float fA2 = (float) s.a(param.optDouble("y", 0.0d), Double.valueOf(0.0d));
                            double dFloatValue = iCanvas2DA.getI().c().floatValue() - fA;
                            double dFloatValue2 = iCanvas2DA.getI().b().floatValue() - fA2;
                            float fA3 = (float) s.a(param.optDouble("width", dFloatValue), Double.valueOf(dFloatValue));
                            if (fA3 == 0.0f) {
                                fA3 = (float) dFloatValue;
                            }
                            float fA4 = (float) s.a(param.optDouble("height", dFloatValue2), Double.valueOf(dFloatValue2));
                            if (fA4 == 0.0f) {
                                fA4 = (float) dFloatValue2;
                            }
                            double densityX = iCanvas2DA.getDensityX() * fA3;
                            double densityY = iCanvas2DA.getDensityY() * fA4;
                            int iRoundToInt = MathKt.roundToInt(s.a(param.optDouble("destWidth", densityX), Double.valueOf(densityX)));
                            if (iRoundToInt == 0) {
                                iRoundToInt = MathKt.roundToInt(densityX);
                            }
                            int iRoundToInt2 = MathKt.roundToInt(s.a(param.optDouble("destHeight", densityY), Double.valueOf(densityY)));
                            if (iRoundToInt2 == 0) {
                                iRoundToInt2 = MathKt.roundToInt(densityY);
                            }
                            String strOptString2 = param.optString("fileType", "png");
                            float fOptDouble = (float) param.optDouble("quality", 1.0d);
                            ImageData imageDataA = iCanvas2DA.getE().a((int) fA, (int) fA2, (int) fA3, (int) fA4);
                            if (strOptString2 != null && ((iHashCode = strOptString2.hashCode()) == 105441 ? strOptString2.equals("jpg") : !(iHashCode != 3268712 || !strOptString2.equals("jpeg")))) {
                                pair = new Pair(Bitmap.CompressFormat.JPEG, d().getFileCompat("tmp_" + System.currentTimeMillis() + ".jpg"));
                            } else {
                                pair = new Pair(Bitmap.CompressFormat.PNG, d().getFileCompat("tmp_" + System.currentTimeMillis() + ".png"));
                            }
                            Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) pair.component1();
                            File file = (File) pair.component2();
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(imageDataA.getB(), iRoundToInt, iRoundToInt2, true);
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                bitmapCreateScaledBitmap.compress(compressFormat, (int) (fOptDouble * 100), fileOutputStream);
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                FLog.d$default("CanvasModule", "canvasToTempFilePath tempFile=" + file.getAbsolutePath(), null, 4, null);
                                if (callback != null) {
                                    JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(event);
                                    jSONObjectApiOk.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, FinFileResourceUtil.SCHEME + file.getName());
                                    callback.onSuccess(jSONObjectApiOk);
                                }
                                return;
                            } catch (Throwable th) {
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                throw th;
                            }
                        }
                        a(canvasId2, new f(param, callback, event));
                        return;
                    }
                }
                return;
            }
            Boolean boolValueOf = null;
            if (event.equals("drawCanvas")) {
                b bVarPoll = b().poll();
                if (bVarPoll != null) {
                    boolValueOf = Boolean.valueOf(bVarPoll.getA());
                }
                if (Intrinsics.areEqual((Object) boolValueOf, (Object) true)) {
                    if (callback != null) {
                        callback.onSuccess(CallbackHandlerKt.apiOk(event));
                    }
                } else if (callback != null) {
                    if (bVarPoll == null || (jSONObjectApiFail = CallbackHandlerKt.apiFail(event, bVarPoll.getB())) == null) {
                        jSONObjectApiFail = CallbackHandlerKt.apiFail(event);
                    }
                    callback.onFail(jSONObjectApiFail);
                }
            }
        }
    }
}
