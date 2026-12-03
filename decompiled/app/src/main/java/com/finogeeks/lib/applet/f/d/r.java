package com.finogeeks.lib.applet.f.d;

import android.support.v4.media.session.PlaybackStateCompat;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: SegmentPool.java */
/* JADX INFO: loaded from: classes.dex */
final class r {

    @Nullable
    static q a;
    static long b;

    private r() {
    }

    static q a() {
        synchronized (r.class) {
            q qVar = a;
            if (qVar == null) {
                return new q();
            }
            a = qVar.f;
            qVar.f = null;
            b -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            return qVar;
        }
    }

    static void a(q qVar) {
        if (qVar.f == null && qVar.g == null) {
            if (qVar.d) {
                return;
            }
            synchronized (r.class) {
                long j = b;
                if (j + PlaybackStateCompat.ACTION_PLAY_FROM_URI > 65536) {
                    return;
                }
                b = j + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                qVar.f = a;
                qVar.c = 0;
                qVar.b = 0;
                a = qVar;
                return;
            }
        }
        throw new IllegalArgumentException();
    }
}
