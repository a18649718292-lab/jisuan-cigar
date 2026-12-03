package com.finogeeks.lib.applet.h.video.player;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d a = new d();

    private d() {
    }

    public final String a(int i) {
        if (i <= 0) {
            return "00:00";
        }
        int i2 = i / 1000;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60)}, 2));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public final void b(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        d(context).getWindow().clearFlags(128);
    }

    public final void c(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        d(context).getWindow().addFlags(128);
    }

    public final Activity d(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            Activity parent = activity.getParent();
            return parent != null ? parent : activity;
        }
        if (!(context instanceof ContextWrapper)) {
            throw new IllegalStateException("context得不到activity");
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkExpressionValueIsNotNull(baseContext, "context.baseContext");
        return d(baseContext);
    }

    public final boolean a(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        return resources.getConfiguration().orientation != 2;
    }

    public final int a(String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        int i = (StringsKt.startsWith$default(url, "file", false, 2, (Object) null) || StringsKt.startsWith$default(url, "content", false, 2, (Object) null) || StringsKt.startsWith$default(url, "android.resource", false, 2, (Object) null)) ? -1 : 0;
        if (StringsKt.endsWith$default(url, "m3u8", false, 2, (Object) null)) {
            return 1;
        }
        return i;
    }
}
