package com.finogeeks.lib.applet.g.v8;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.ViewGroup;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Object;
import com.finogeeks.lib.applet.g.v8.binding.V8Binding;
import com.finogeeks.lib.applet.g.webgl.Style;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.utils.h0;
import com.umeng.analytics.pro.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: V8WebCanvasView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001RB\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J3\u0010-\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b-\u0010.J+\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u00172\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00105\u001a\u00020\b2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106R\u0011\u00108\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b#\u00107R\u0014\u0010\"\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R*\u0010<\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\u00178\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010F\u001a\u00020E8\u0016X\u0097\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/finogeeks/lib/applet/game/v8/V8WebCanvasView;", "Lcom/finogeeks/lib/applet/game/WebCanvasView;", "Lcom/finogeeks/lib/applet/game/v8/IV8WebCanvas;", "Lcom/finogeeks/lib/applet/game/v8/binding/V8Binding;", "Landroid/content/Context;", f.X, "<init>", "(Landroid/content/Context;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "performClick", "()Z", "", "getPixelRatioX", "()F", "getPixelRatioY", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "", "", "getCareForFieldKeys", "()[Ljava/lang/String;", "type", "Lcom/finogeeks/lib/applet/game/IRenderingContext;", "getContext", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/game/IRenderingContext;", "Lcom/eclipsesource/v8/V8Object;", "getContextV8", "(Ljava/lang/String;)Lcom/eclipsesource/v8/V8Object;", "Lcom/eclipsesource/v8/V8;", "v8", "getMyBinding", "(Lcom/eclipsesource/v8/V8;)Lcom/eclipsesource/v8/V8Object;", "initV8Env", "(Lcom/eclipsesource/v8/V8;)V", "target", "Lcom/finogeeks/lib/applet/game/v8/binding/Key;", "fieldInfo", "", "newValue", "oldValue", "onBindingChanged", "(Lcom/eclipsesource/v8/V8Object;Lcom/finogeeks/lib/applet/game/v8/binding/Key;Ljava/lang/Object;Ljava/lang/Object;)V", "key", "onCareForFieldChanged", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "", "widthPx", "heightPx", "resize", "(II)V", "()Lcom/eclipsesource/v8/V8Object;", "myBinding", "getV8", "()Lcom/eclipsesource/v8/V8;", "value", "canvasId", "Ljava/lang/String;", "getCanvasId", "()Ljava/lang/String;", "setCanvasId", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/game/v8/IV8RenderingContext;", "canvasContext", "Lcom/finogeeks/lib/applet/game/v8/IV8RenderingContext;", "Lcom/finogeeks/lib/applet/game/v8/V8Style;", "style", "Lcom/finogeeks/lib/applet/game/v8/V8Style;", "getStyle", "()Lcom/finogeeks/lib/applet/game/v8/V8Style;", "v8inner", "Lcom/eclipsesource/v8/V8;", "Lcom/finogeeks/lib/applet/utils/MutableSizeF;", "viewport$delegate", "Lkotlin/Lazy;", "getViewport", "()Lcom/finogeeks/lib/applet/utils/MutableSizeF;", "viewport", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class V8WebCanvasView extends com.finogeeks.lib.applet.g.c implements com.finogeeks.lib.applet.g.v8.c, V8Binding {
    static final /* synthetic */ KProperty[] k = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(V8WebCanvasView.class), "viewport", "getViewport()Lcom/finogeeks/lib/applet/utils/MutableSizeF;"))};
    private com.finogeeks.lib.applet.g.v8.b f;
    private V8 g;
    private String h;

    @com.finogeeks.lib.applet.g.v8.binding.d.a(binding = true)
    private final V8Style i;
    private final Lazy j;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.g$a */
    /* JADX INFO: compiled from: V8WebCanvasView.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.g$b */
    /* JADX INFO: compiled from: V8WebCanvasView.kt */
    static final class b implements Runnable {
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        b(int i, int i2) {
            this.c = i;
            this.d = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup.LayoutParams layoutParams = V8WebCanvasView.this.getLayoutParams();
            layoutParams.width = this.c;
            layoutParams.height = this.d;
            V8WebCanvasView.this.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.g$c */
    /* JADX INFO: compiled from: V8WebCanvasView.kt */
    static final class c extends Lambda implements Function2<V8Style, String, Unit> {
        final /* synthetic */ Context c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context) {
            super(2);
            this.c = context;
        }

        public final void a(V8Style s, String key) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            Intrinsics.checkParameterIsNotNull(key, "key");
            int iHashCode = key.hashCode();
            if (iHashCode == -1221029593) {
                if (key.equals("height")) {
                    int iA = Style.a.a(s, this.c, 0, 2, null);
                    V8WebCanvasView v8WebCanvasView = V8WebCanvasView.this;
                    v8WebCanvasView.a(v8WebCanvasView.getWidth(), iA);
                    return;
                }
                return;
            }
            if (iHashCode == 113126854 && key.equals("width")) {
                int iB = Style.a.b(s, this.c, 0, 2, null);
                V8WebCanvasView v8WebCanvasView2 = V8WebCanvasView.this;
                v8WebCanvasView2.a(iB, v8WebCanvasView2.getHeight());
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(V8Style v8Style, String str) {
            a(v8Style, str);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.g$d */
    /* JADX INFO: compiled from: V8WebCanvasView.kt */
    static final class d extends Lambda implements Function0<h0> {
        final /* synthetic */ Context c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context) {
            super(0);
            this.c = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final h0 invoke() {
            return new h0(s.c(Integer.valueOf(V8WebCanvasView.this.getWidth()), this.c), s.c(Integer.valueOf(V8WebCanvasView.this.getHeight()), this.c));
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V8WebCanvasView(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.h = "";
        this.i = new V8Style(new c(context));
        this.j = LazyKt.lazy(new d(context));
    }

    private final h0 getViewport() {
        Lazy lazy = this.j;
        KProperty kProperty = k[0];
        return (h0) lazy.getValue();
    }

    public void b(V8 v8) {
        Intrinsics.checkParameterIsNotNull(v8, "v8");
        this.g = v8;
        V8Object v8Object = new V8Object(v8);
        com.finogeeks.lib.applet.g.v8.i.a.a(v8Object, this);
        v8.add("canvas", v8Object);
        v8Object.close();
        Console console = new Console();
        V8Object v8Object2 = new V8Object(v8);
        com.finogeeks.lib.applet.g.v8.i.a.a(v8Object2, console);
        v8.add("console", v8Object2);
        v8Object2.close();
    }

    @Override // com.finogeeks.lib.applet.g.v8.binding.V8Binding
    public String getBindingId() {
        return V8Binding.b.a(this);
    }

    public Bitmap getBitmap() {
        com.finogeeks.lib.applet.g.v8.b bVar = this.f;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("canvasContext");
        }
        return bVar.getBitmap();
    }

    @Override // com.finogeeks.lib.applet.g.b
    /* JADX INFO: renamed from: getCanvasId, reason: from getter */
    public String getH() {
        return this.h;
    }

    @Override // com.finogeeks.lib.applet.g.v8.binding.V8Binding
    public String[] getCareForFieldKeys() {
        return new String[]{"width", "height"};
    }

    public final V8Object getMyBinding() {
        return a(getV8());
    }

    public float getPixelRatioX() {
        return getWidth() / getViewport().c().floatValue();
    }

    public float getPixelRatioY() {
        return getHeight() / getViewport().b().floatValue();
    }

    public V8 getV8() {
        V8 v8 = this.g;
        if (v8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8inner");
        }
        return v8;
    }

    @Override // com.finogeeks.lib.applet.g.canvas.CanvasView, android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        V8WebCanvasManager.c cVar = V8WebCanvasManager.e;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        cVar.a((FinAppHomeActivity) com.finogeeks.lib.applet.modules.ext.c.a(context)).a(this);
    }

    @Override // com.finogeeks.lib.applet.g.canvas.CanvasView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        if (((FinAppHomeActivity) com.finogeeks.lib.applet.modules.ext.c.a(context)).isDestroyed()) {
            return;
        }
        V8WebCanvasManager.c cVar = V8WebCanvasManager.e;
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        cVar.a((FinAppHomeActivity) com.finogeeks.lib.applet.modules.ext.c.a(context2)).b(this);
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public void setCanvasId(String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        if (this.h.length() > 0) {
            throw new IllegalArgumentException("Changing canvas id is not allowed");
        }
        this.h = value;
        V8WebCanvasManager.c cVar = V8WebCanvasManager.e;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        cVar.a((FinAppHomeActivity) com.finogeeks.lib.applet.modules.ext.c.a(context)).c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        post(new b(i, i2));
    }

    /* JADX INFO: renamed from: getStyle, reason: from getter and merged with bridge method [inline-methods] */
    public V8Style m211getStyle() {
        return this.i;
    }

    @Override // com.finogeeks.lib.applet.g.v8.binding.V8Binding
    public V8Object a(V8 v8) {
        Intrinsics.checkParameterIsNotNull(v8, "v8");
        V8Object v8ObjectA = V8Binding.b.a(this, v8);
        double dFloatValue = getViewport().c().floatValue();
        double dFloatValue2 = getViewport().b().floatValue();
        Log.d("V8WebCanvasView", "getMyBinding apply widthDp=" + dFloatValue + " heightDp=" + dFloatValue2);
        if (!v8ObjectA.contains("type") && getH().length() > 0) {
            v8ObjectA.add("id", getH());
        }
        if (!v8ObjectA.contains("type")) {
            v8ObjectA.add("type", "canvas");
        }
        v8ObjectA.add("width", dFloatValue);
        v8ObjectA.add("height", dFloatValue2);
        v8ObjectA.add("clientWidth", dFloatValue);
        v8ObjectA.add("clientHeight", dFloatValue2);
        return v8ObjectA;
    }
}
