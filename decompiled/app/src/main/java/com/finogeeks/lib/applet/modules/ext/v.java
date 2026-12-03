package com.finogeeks.lib.applet.modules.ext;

import android.content.Context;
import android.widget.Toast;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Toast.kt */
/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static final Toast a(Context longToast, int i) {
        Intrinsics.checkParameterIsNotNull(longToast, "$this$longToast");
        Toast toastMakeText = Toast.makeText(longToast, i, 1);
        toastMakeText.show();
        Intrinsics.checkExpressionValueIsNotNull(toastMakeText, "Toast\n    .makeText(this…ly {\n        show()\n    }");
        return toastMakeText;
    }

    public static final Toast b(Context toast, int i) {
        Intrinsics.checkParameterIsNotNull(toast, "$this$toast");
        Toast toastMakeText = Toast.makeText(toast, i, 0);
        toastMakeText.show();
        Intrinsics.checkExpressionValueIsNotNull(toastMakeText, "Toast\n    .makeText(this…ly {\n        show()\n    }");
        return toastMakeText;
    }

    public static final Toast a(Context longToast, CharSequence message) {
        Intrinsics.checkParameterIsNotNull(longToast, "$this$longToast");
        Intrinsics.checkParameterIsNotNull(message, "message");
        Toast toastMakeText = Toast.makeText(longToast, message, 1);
        toastMakeText.show();
        Intrinsics.checkExpressionValueIsNotNull(toastMakeText, "Toast\n    .makeText(this…ly {\n        show()\n    }");
        return toastMakeText;
    }

    public static final Toast b(Context toast, CharSequence message) {
        Intrinsics.checkParameterIsNotNull(toast, "$this$toast");
        Intrinsics.checkParameterIsNotNull(message, "message");
        Toast toastMakeText = Toast.makeText(toast, message, 0);
        toastMakeText.show();
        Intrinsics.checkExpressionValueIsNotNull(toastMakeText, "Toast\n    .makeText(this…ly {\n        show()\n    }");
        return toastMakeText;
    }
}
