package com.finogeeks.lib.applet.service.j2v8.timer;

import java.util.TimerTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimerTask.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends TimerTask {
    private final int b;
    private final int c;
    private final long d;
    private final long e;
    private final Function1<b, Unit> f;

    /* JADX WARN: Multi-variable type inference failed */
    public b(int i, int i2, long j, long j2, Function1<? super b, Unit> run) {
        Intrinsics.checkParameterIsNotNull(run, "run");
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.f = run;
    }

    public final int a() {
        return this.c;
    }

    public final long b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    public final long d() {
        return this.e;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.f.invoke(this);
    }
}
