package com.finogeeks.lib.applet.utils;

import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.w, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinTimer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\n\u0018\u00002\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J&\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u0014\u001a\u00020\u000fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/utils/FinTimer;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "delayMillis", "", "delayRunnable", "com/finogeeks/lib/applet/utils/FinTimer$delayRunnable$1", "Lcom/finogeeks/lib/applet/utils/FinTimer$delayRunnable$1;", "repeat", "", "clearListener", "", "setOnRepeatListener", "repeatListener", "Lcom/finogeeks/lib/applet/utils/FinTimer$RepeatListener;", "startTimer", "stopTimer", "RepeatListener", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinTimer {
    private final String a = "FinTimer";
    private long b = 1000;
    private volatile int c = -1;
    private b d = new b();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.w$a */
    /* JADX INFO: compiled from: FinTimer.kt */
    public interface a {
        void onEnd(int i);

        void onRepeat(int i);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.w$b */
    /* JADX INFO: compiled from: FinTimer.kt */
    public static final class b implements Runnable {
        private a b;

        b() {
        }

        public final a a() {
            return this.b;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar;
            if (FinTimer.this.c <= -1 && (aVar = this.b) != null) {
                aVar.onRepeat(FinTimer.this.c);
            }
            if (FinTimer.this.c == 0) {
                FinTimer.this.a();
                return;
            }
            if (FinTimer.this.c > 0) {
                a aVar2 = this.b;
                if (aVar2 != null) {
                    aVar2.onRepeat(FinTimer.this.c);
                }
                FinTimer.this.c--;
            }
            f1.a().postDelayed(this, FinTimer.this.b);
        }

        public final void a(a aVar) {
            this.b = aVar;
        }
    }

    public final void a(long j, int i, a aVar) {
        FLog.d$default(this.a, "hashCode : " + hashCode() + " startTimer ", null, 4, null);
        f1.a().removeCallbacks(this.d);
        this.b = j;
        this.c = i;
        if (aVar != null) {
            this.d.a(aVar);
        }
        f1.a().postDelayed(this.d, j);
    }

    public final void a() {
        FLog.d$default(this.a, "hashCode : " + hashCode() + " stopTimer ", null, 4, null);
        f1.a().removeCallbacks(this.d);
        a aVarA = this.d.a();
        if (aVarA != null) {
            aVarA.onEnd(this.c);
        }
        this.d.a(null);
    }
}
