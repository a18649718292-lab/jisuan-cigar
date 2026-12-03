package com.finogeeks.lib.applet.media.p006video.p007player.videoview;

import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: VideoPlayer.kt */
/* JADX INFO: loaded from: classes.dex */
final class e extends Lambda implements Function1<Throwable, Unit> {
    public static final e b = new e();

    e() {
        super(1);
    }

    public final void a(Throwable it) {
        Intrinsics.checkParameterIsNotNull(it, "it");
        FLog.d$default("VideoPlayer", "capture onError " + it, null, 4, null);
        it.printStackTrace();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        a(th);
        return Unit.INSTANCE;
    }
}
