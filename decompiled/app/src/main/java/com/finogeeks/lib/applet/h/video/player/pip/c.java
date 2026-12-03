package com.finogeeks.lib.applet.h.video.player.pip;

import android.graphics.Bitmap;
import android.net.Uri;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.page.PageCore;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoPlayerContext.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private boolean a;
    private final Host b;
    private final VideoPlayer c;
    private final PageCore d;

    public c(Host host, VideoPlayer videoPlayer, PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.c = videoPlayer;
        this.d = pageCore;
    }

    public final Host a() {
        return this.b;
    }

    public final PlayerOptions b() {
        VideoPlayer videoPlayer = this.c;
        if (videoPlayer != null) {
            return videoPlayer.getR();
        }
        return null;
    }

    public final PageCore c() {
        return this.d;
    }

    public final String d() {
        PlayerOptions r;
        VideoPlayer videoPlayer = this.c;
        return u.g((videoPlayer == null || (r = videoPlayer.getR()) == null) ? null : r.getVideoPlayerId());
    }

    public final VideoPlayer e() {
        return this.c;
    }

    public final boolean f() {
        return PlayerWindowManager.INSTANCE.isVideoInPipMode(this.b);
    }

    public final boolean g() {
        return this.a;
    }

    public final boolean h() {
        VideoPlayer videoPlayer = this.c;
        return Intrinsics.areEqual((Object) (videoPlayer != null ? Boolean.valueOf(videoPlayer.h()) : null), (Object) true);
    }

    public final void i() {
        if (this.a) {
            PlayerWindowManager.INSTANCE.startVideoPipMode(this);
            this.a = false;
        }
    }

    public final void j() {
        PlayerWindowManager.INSTANCE.stopVideoPipMode(this.b);
    }

    public final void a(boolean z) {
        this.a = z;
    }

    public final void a(boolean z, Function6<? super Bitmap, ? super File, ? super Uri, ? super Integer, ? super Integer, ? super Boolean, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        VideoPlayer videoPlayer = this.c;
        if (videoPlayer != null) {
            videoPlayer.a(z, callback);
        }
    }
}
