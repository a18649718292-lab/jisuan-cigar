package com.finogeeks.lib.applet.h.video.player;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PlayListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0007\"\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/PlayListener;", "", "onEvent", "", "what", "", "extra", "", "(I[Ljava/lang/Integer;)V", "onMode", "mode", "onStatus", "status", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface PlayListener {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.c$a */
    /* JADX INFO: compiled from: PlayListener.kt */
    public static final class a {
        public static void a(PlayListener playListener, int i, Integer... extra) {
            Intrinsics.checkParameterIsNotNull(extra, "extra");
        }
    }

    void a(int i);

    void a(int i, Integer... numArr);
}
