package com.finogeeks.lib.applet.h.a;

import android.media.MediaMetadataRetriever;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: _Camera.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final void a(MediaMetadataRetriever closeCompat) {
        Intrinsics.checkParameterIsNotNull(closeCompat, "$this$closeCompat");
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                closeCompat.release();
            } else {
                closeCompat.release();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
