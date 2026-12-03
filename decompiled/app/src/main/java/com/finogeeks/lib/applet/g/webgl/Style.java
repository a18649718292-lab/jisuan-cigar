package com.finogeeks.lib.applet.g.webgl;

import android.content.Context;
import android.content.res.Resources;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.g.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Style.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\fH\u0016J \u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\fH\u0002J\u001a\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\fH\u0016R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/game/webgl/Style;", "", "height", "", "getHeight", "()Ljava/lang/String;", "setHeight", "(Ljava/lang/String;)V", "width", "getWidth", "setWidth", "getHeightInPx", "", f.X, "Landroid/content/Context;", "maxSize", "getRealSizeInPixels", "value", "getWidthInPx", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface Style {
    int a(Context context, int i);

    int b(Context context, int i);

    String getHeight();

    String getWidth();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.g.a$a */
    /* JADX INFO: compiled from: Style.kt */
    public static final class a {
        public static /* synthetic */ int a(Style style, Context context, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHeightInPx");
            }
            if ((i2 & 2) != 0) {
                Resources resources = context.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
                i = resources.getDisplayMetrics().heightPixels;
            }
            return style.b(context, i);
        }

        public static /* synthetic */ int b(Style style, Context context, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWidthInPx");
            }
            if ((i2 & 2) != 0) {
                Resources resources = context.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
                i = resources.getDisplayMetrics().widthPixels;
            }
            return style.a(context, i);
        }

        public static int a(Style style, Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return a(style, context, style.getHeight(), i);
        }

        public static int b(Style style, Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return a(style, context, style.getWidth(), i);
        }

        private static int a(Style style, Context context, String str, int i) {
            float f;
            float f2;
            if (StringsKt.endsWith(str, "px", true)) {
                f = Float.parseFloat(StringsKt.replace(str, "px", "", true));
                Resources resources = context.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
                f2 = resources.getDisplayMetrics().density;
            } else if (StringsKt.endsWith$default(str, "%", false, 2, (Object) null)) {
                f = i;
                f2 = Float.parseFloat(StringsKt.replace$default(str, "%", "", false, 4, (Object) null)) / 100;
            } else {
                throw new IllegalStateException("getRealSizeInPixels unknown value - " + str);
            }
            return (int) (f * f2);
        }
    }
}
