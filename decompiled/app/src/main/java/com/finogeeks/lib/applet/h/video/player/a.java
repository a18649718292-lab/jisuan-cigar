package com.finogeeks.lib.applet.h.video.player;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandlePlayListener.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a implements PlayListener {
    private List<PlayListener> b = new CopyOnWriteArrayList();

    @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
    public void a(int i) {
        Iterator<PlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(i);
        }
    }

    public final void b(PlayListener playListener) {
        if (playListener == null) {
            return;
        }
        this.b.remove(playListener);
    }

    @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
    public void a(int i, Integer... extra) {
        Intrinsics.checkParameterIsNotNull(extra, "extra");
        Iterator<PlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(i, (Integer[]) Arrays.copyOf(extra, extra.length));
        }
    }

    public final void a(PlayListener playListener) {
        if (playListener == null) {
            return;
        }
        this.b.add(playListener);
    }

    public final void a() {
        this.b.clear();
    }
}
