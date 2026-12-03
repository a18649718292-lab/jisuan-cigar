package com.finogeeks.lib.applet.p009page.components.canvas._2d.style;

import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.Canvas2DContext;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.MyPaint;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: GradientStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/style/GradientStyle;", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/style/Style;", "canvasContext", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;", "type", "", "positionJA", "Lorg/json/JSONArray;", "stopJA", "(Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;Ljava/lang/String;Lorg/json/JSONArray;Lorg/json/JSONArray;)V", "gradient", "Landroid/graphics/Shader;", "createGradientIfNot", "", f.X, "Landroid/content/Context;", "recycle", "setFillStyle", "paint", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;", "setStrokeStyle", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class GradientStyle extends Style {
    private Shader gradient;
    private final JSONArray positionJA;
    private final JSONArray stopJA;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.canvas._2d.style.GradientStyle$createGradientIfNot$1, reason: invalid class name */
    /* JADX INFO: compiled from: GradientStyle.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    final /* synthetic */ class AnonymousClass1 extends MutablePropertyReference0 {
        AnonymousClass1(GradientStyle gradientStyle) {
            super(gradientStyle);
        }

        @Override // kotlin.reflect.KProperty0
        public Object get() {
            return GradientStyle.access$getGradient$p((GradientStyle) this.receiver);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public String getName() {
            return "gradient";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(GradientStyle.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public String getSignature() {
            return "getGradient()Landroid/graphics/Shader;";
        }

        @Override // kotlin.reflect.KMutableProperty0
        public void set(Object obj) {
            ((GradientStyle) this.receiver).gradient = (Shader) obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientStyle(Canvas2DContext canvasContext, String type, JSONArray positionJA, JSONArray stopJA) {
        super(canvasContext, type);
        Intrinsics.checkParameterIsNotNull(canvasContext, "canvasContext");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(positionJA, "positionJA");
        Intrinsics.checkParameterIsNotNull(stopJA, "stopJA");
        this.positionJA = positionJA;
        this.stopJA = stopJA;
    }

    public static final /* synthetic */ Shader access$getGradient$p(GradientStyle gradientStyle) {
        Shader shader = gradientStyle.gradient;
        if (shader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gradient");
        }
        return shader;
    }

    private final void createGradientIfNot(Context context) throws JSONException {
        Shader linearGradient;
        if (this.gradient != null) {
            return;
        }
        String type = getType();
        int iHashCode = type.hashCode();
        if (iHashCode == -1102672091) {
            if (type.equals("linear")) {
                int length = this.stopJA.length();
                float[] fArr = new float[length];
                int[] iArr = new int[length];
                for (int i = 0; i < length; i++) {
                    JSONArray jSONArray = this.stopJA.getJSONArray(i);
                    fArr[i] = (float) jSONArray.getDouble(0);
                    JSONArray rgba = jSONArray.getJSONArray(1);
                    Intrinsics.checkExpressionValueIsNotNull(rgba, "rgba");
                    iArr[i] = Color.argb(q.a(rgba, 3), q.a(rgba, 0), q.a(rgba, 1), q.a(rgba, 2));
                }
                linearGradient = new LinearGradient((float) this.positionJA.getDouble(0), (float) this.positionJA.getDouble(1), (float) this.positionJA.getDouble(2), (float) this.positionJA.getDouble(3), iArr, fArr, Shader.TileMode.REPEAT);
                this.gradient = linearGradient;
                return;
            }
            throw new IllegalArgumentException("Create GradientStyle(" + getType() + ", " + this.positionJA + ", " + this.stopJA + ") error, unknown type(" + getType() + ").");
        }
        if (iHashCode == -938579425 && type.equals("radial")) {
            int length2 = this.stopJA.length();
            float[] fArr2 = new float[length2];
            int[] iArr2 = new int[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                JSONArray jSONArray2 = this.stopJA.getJSONArray(i2);
                fArr2[i2] = (float) jSONArray2.getDouble(0);
                JSONArray rgba2 = jSONArray2.getJSONArray(1);
                Intrinsics.checkExpressionValueIsNotNull(rgba2, "rgba");
                iArr2[i2] = Color.argb(q.a(rgba2, 3), q.a(rgba2, 0), q.a(rgba2, 1), q.a(rgba2, 2));
            }
            this.positionJA.length();
            linearGradient = new RadialGradient((float) this.positionJA.getDouble(0), (float) this.positionJA.getDouble(1), (float) this.positionJA.getDouble(2), iArr2, fArr2, Shader.TileMode.CLAMP);
            this.gradient = linearGradient;
            return;
        }
        throw new IllegalArgumentException("Create GradientStyle(" + getType() + ", " + this.positionJA + ", " + this.stopJA + ") error, unknown type(" + getType() + ").");
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style
    public void recycle() {
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style
    public void setFillStyle(Context context, MyPaint paint) throws JSONException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        createGradientIfNot(context);
        Shader shader = this.gradient;
        if (shader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gradient");
        }
        paint.setFillStyle(shader);
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style
    public void setStrokeStyle(Context context, MyPaint paint) throws JSONException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        createGradientIfNot(context);
        Shader shader = this.gradient;
        if (shader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gradient");
        }
        paint.setStrokeStyle(shader);
    }
}
