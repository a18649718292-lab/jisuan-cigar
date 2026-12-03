package com.huawei.hms.network.embedded;

import android.support.v4.media.session.PlaybackStateCompat;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class wb {
    public static final long a = 65536;

    @Nullable
    public static vb b;
    public static long c;

    public static vb a() {
        synchronized (wb.class) {
            vb vbVar = b;
            if (vbVar == null) {
                return new vb();
            }
            b = vbVar.f;
            vbVar.f = null;
            c -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            return vbVar;
        }
    }

    public static void a(vb vbVar) {
        if (vbVar.f != null || vbVar.g != null) {
            throw new IllegalArgumentException();
        }
        if (vbVar.d) {
            return;
        }
        synchronized (wb.class) {
            long j = c;
            if (j + PlaybackStateCompat.ACTION_PLAY_FROM_URI > 65536) {
                return;
            }
            c = j + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            vbVar.f = b;
            vbVar.c = 0;
            vbVar.b = 0;
            b = vbVar;
        }
    }
}
