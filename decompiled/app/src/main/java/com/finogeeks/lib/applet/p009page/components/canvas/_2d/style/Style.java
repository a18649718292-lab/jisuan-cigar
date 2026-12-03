package com.finogeeks.lib.applet.p009page.components.canvas._2d.style;

import android.content.Context;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.Canvas2DContext;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.MyPaint;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Style.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/style/Style;", "", "canvasContext", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;", "type", "", "(Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;Ljava/lang/String;)V", "getCanvasContext", "()Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;", "getType", "()Ljava/lang/String;", "recycle", "", "setFillStyle", f.X, "Landroid/content/Context;", "paint", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;", "setStrokeStyle", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class Style {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Canvas2DContext canvasContext;
    private final String type;

    /* JADX INFO: compiled from: Style.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/style/Style$Companion;", "", "()V", "create", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/style/Style;", "canvasContext", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;", "style", "Lorg/json/JSONArray;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        
            if (r0.equals("radial") != false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
        
            if (r0.equals("linear") != false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
        
            r2 = r7.optJSONArray(1);
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, "style.optJSONArray(1)");
            r7 = r7.optJSONArray(2);
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, "style.optJSONArray(2)");
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
        
            return new com.finogeeks.lib.applet.p009page.components.canvas._2d.style.GradientStyle(r6, r0, r2, r7);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style create(com.finogeeks.lib.applet.p009page.components.canvas._2d.Canvas2DContext r6, org.json.JSONArray r7) throws org.json.JSONException {
            /*
                r5 = this;
                java.lang.String r0 = "canvasContext"
                kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r0)
                java.lang.String r0 = "style"
                kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r7, r0)
                r0 = 0
                java.lang.String r0 = r7.getString(r0)
                if (r0 == 0) goto L8b
                int r1 = r0.hashCode()
                r2 = -1102672091(0xffffffffbe468f25, float:-0.19390543)
                r3 = 2
                r4 = 1
                if (r1 == r2) goto L6b
                r2 = -1039745817(0xffffffffc206bce7, float:-33.684475)
                if (r1 == r2) goto L54
                r2 = -938579425(0xffffffffc80e6a1f, float:-145832.48)
                if (r1 == r2) goto L4b
                r2 = -791090288(0xffffffffd0d8eb90, float:-2.91145318E10)
                if (r1 != r2) goto L8b
                java.lang.String r1 = "pattern"
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L8b
                com.finogeeks.lib.applet.page.components.canvas._2d.style.PatternStyle r1 = new com.finogeeks.lib.applet.page.components.canvas._2d.style.PatternStyle
                java.lang.String r2 = r7.getString(r4)
                java.lang.String r4 = "style.getString(1)"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r4)
                java.lang.String r7 = r7.getString(r3)
                java.lang.String r3 = "style.getString(2)"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r3)
                r1.<init>(r6, r0, r2, r7)
                goto L8a
            L4b:
                java.lang.String r1 = "radial"
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L8b
                goto L73
            L54:
                java.lang.String r1 = "normal"
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L8b
                com.finogeeks.lib.applet.page.components.canvas._2d.style.ColorStyle r1 = new com.finogeeks.lib.applet.page.components.canvas._2d.style.ColorStyle
                org.json.JSONArray r7 = r7.getJSONArray(r4)
                java.lang.String r2 = "style.getJSONArray(1)"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r2)
                r1.<init>(r6, r0, r7)
                goto L8a
            L6b:
                java.lang.String r1 = "linear"
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L8b
            L73:
                com.finogeeks.lib.applet.page.components.canvas._2d.style.GradientStyle r1 = new com.finogeeks.lib.applet.page.components.canvas._2d.style.GradientStyle
                org.json.JSONArray r2 = r7.optJSONArray(r4)
                java.lang.String r4 = "style.optJSONArray(1)"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r4)
                org.json.JSONArray r7 = r7.optJSONArray(r3)
                java.lang.String r3 = "style.optJSONArray(2)"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r3)
                r1.<init>(r6, r0, r2, r7)
            L8a:
                return r1
            L8b:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r1 = "Create Style("
                r7.<init>(r1)
                r7.append(r0)
                java.lang.String r1 = ") error, unknown type("
                r7.append(r1)
                r7.append(r0)
                java.lang.String r0 = ")."
                r7.append(r0)
                java.lang.String r7 = r7.toString()
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style.Companion.create(com.finogeeks.lib.applet.page.components.canvas._2d.Canvas2DContext, org.json.JSONArray):com.finogeeks.lib.applet.page.components.canvas._2d.style.Style");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Style(Canvas2DContext canvasContext, String type) {
        Intrinsics.checkParameterIsNotNull(canvasContext, "canvasContext");
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.canvasContext = canvasContext;
        this.type = type;
    }

    public final Canvas2DContext getCanvasContext() {
        return this.canvasContext;
    }

    public final String getType() {
        return this.type;
    }

    public abstract void recycle();

    public abstract void setFillStyle(Context context, MyPaint paint);

    public abstract void setStrokeStyle(Context context, MyPaint paint);
}
