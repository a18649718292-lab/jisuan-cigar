package com.finogeeks.lib.applet.page.n.i.embed;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoEmbeddedClientsV2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsV2;", "", "()V", "callback", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsV2$Callback;", "value", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoControllerEmbeddedClientV2;", "videoControllerEmbeddedClient", "getVideoControllerEmbeddedClient", "()Lcom/finogeeks/lib/applet/page/components/video/embed/VideoControllerEmbeddedClientV2;", "setVideoControllerEmbeddedClient", "(Lcom/finogeeks/lib/applet/page/components/video/embed/VideoControllerEmbeddedClientV2;)V", "videoPlayerEmbeddedClient", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoPlayerEmbeddedClientV2;", "getVideoPlayerEmbeddedClient", "()Lcom/finogeeks/lib/applet/page/components/video/embed/VideoPlayerEmbeddedClientV2;", "setVideoPlayerEmbeddedClient", "(Lcom/finogeeks/lib/applet/page/components/video/embed/VideoPlayerEmbeddedClientV2;)V", "setCallback", "", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class VideoEmbeddedClientsV2 {
    private a a;
    private VideoPlayerEmbeddedClientV2 b;
    private VideoControllerEmbeddedClientV2 c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.f$a */
    /* JADX INFO: compiled from: VideoEmbeddedClientsV2.kt */
    public interface a {
        void a(VideoControllerEmbeddedClientV2 videoControllerEmbeddedClientV2);
    }

    public final void a(VideoPlayerEmbeddedClientV2 videoPlayerEmbeddedClientV2) {
        this.b = videoPlayerEmbeddedClientV2;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final VideoPlayerEmbeddedClientV2 getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final VideoControllerEmbeddedClientV2 getC() {
        return this.c;
    }

    public final void a(VideoControllerEmbeddedClientV2 videoControllerEmbeddedClientV2) {
        a aVar;
        if (videoControllerEmbeddedClientV2 != null && (aVar = this.a) != null) {
            aVar.a(videoControllerEmbeddedClientV2);
        }
        this.c = videoControllerEmbeddedClientV2;
    }

    public final void a(a aVar) {
        this.a = aVar;
    }
}
