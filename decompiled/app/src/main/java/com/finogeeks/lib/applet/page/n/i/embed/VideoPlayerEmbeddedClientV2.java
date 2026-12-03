package com.finogeeks.lib.applet.page.n.i.embed;

import android.graphics.Rect;
import android.util.Log;
import android.view.Surface;
import com.finogeeks.lib.applet.adaptive.Adaptive;
import com.finogeeks.lib.applet.adaptive.AdaptiveManager;
import com.finogeeks.lib.applet.h.video.AbsVideoPlayer;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoPlayerEmbeddedClientV2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00013B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u0019\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010\u0018J\u000f\u0010(\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010\u0018J\u0019\u0010(\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b(\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010/R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00100R\u0016\u00101\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/video/embed/VideoPlayerEmbeddedClientV2;", "Lcom/finogeeks/lib/applet/page/components/embed/AbsEmbeddedWidgetClient;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "", "", "params", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "widget", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsV2;", "videoEmbeddedClients", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsV2;)V", "Landroid/graphics/Rect;", "rect", "", "onRectChanged", "(Landroid/graphics/Rect;)V", "Landroid/view/Surface;", "surface", "onSurfaceCreated", "(Landroid/view/Surface;)V", "onSurfaceDestroyed", "onDestroy", "()V", "checkOnSurfaceAvailable", "", "expectedSessionId", "(Ljava/lang/Long;)V", "getCurrentFullscreenSessionId", "()Ljava/lang/Long;", "videoPlayerId", "getInnerVideoPlayer", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "getVideoPlayer", "()Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "getViewId", "()Ljava/lang/String;", "initVideoPlayer", "setVideoPlayerCallback", "Lcom/finogeeks/lib/applet/media/video/AbsVideoPlayer$Callback;", "callback", "(Lcom/finogeeks/lib/applet/media/video/AbsVideoPlayer$Callback;)V", "Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$OnFullscreenStateCallback;", "onFullscreenStateCallback", "Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$OnFullscreenStateCallback;", "Landroid/view/Surface;", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsV2;", "videoPlayer", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VideoPlayerEmbeddedClientV2 extends AbsEmbeddedWidgetClient {
    private VideoPlayer d;
    private Surface e;
    private PlayerWindowManager.OnFullscreenStateCallback f;
    private final VideoEmbeddedClientsV2 g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.g$a */
    /* JADX INFO: compiled from: VideoPlayerEmbeddedClientV2.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.g$b */
    /* JADX INFO: compiled from: VideoPlayerEmbeddedClientV2.kt */
    static final class b implements Runnable {
        final /* synthetic */ String c;

        b(String str) {
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayerEmbeddedClientV2.this.a(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.g$c */
    /* JADX INFO: compiled from: VideoPlayerEmbeddedClientV2.kt */
    static final class c implements Runnable {
        final /* synthetic */ PlayerOptions c;
        final /* synthetic */ String d;

        c(PlayerOptions playerOptions, String str) {
            this.c = playerOptions;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            this.c.setSameLayer(true);
            VideoPlayerEmbeddedClientV2.this.getB().a(VideoPlayerEmbeddedClientV2.this.getB().getPageWebView(), "insertVideoPlayer", CommonKt.getGSon().toJson(this.c), (String) null);
            VideoPlayerEmbeddedClientV2.this.a(this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.g$d */
    /* JADX INFO: compiled from: VideoPlayerEmbeddedClientV2.kt */
    public static final class d implements PlayerWindowManager.OnFullscreenStateCallback {
        final /* synthetic */ String b;

        d(String str) {
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.media.video.server.PlayerWindowManager.OnFullscreenStateCallback
        public void onFullscreenStateChanged(int i, VideoPlayer videoPlayer, String playerId, boolean z, int i2, long j) {
            Intrinsics.checkParameterIsNotNull(videoPlayer, "videoPlayer");
            Intrinsics.checkParameterIsNotNull(playerId, "playerId");
            FLog.d$default("VideoPlayerEmbeddedWC", "onFullscreenStateChanged sessionId=" + j + ' ' + i + ", " + playerId + ", " + z + ", " + i2, null, 4, null);
            if (!Intrinsics.areEqual(playerId, this.b)) {
                FLog.d$default("VideoPlayerEmbeddedWC", "onFullscreenStateChanged playerId dose not matched!", null, 4, null);
                return;
            }
            Host e0 = VideoPlayerEmbeddedClientV2.this.getB().getE0();
            if (e0 instanceof AppHost) {
                Adaptive adaptiveA = AdaptiveManager.b.a(((AppHost) e0).getF0());
                if (z) {
                    adaptiveA.b();
                } else {
                    adaptiveA.c();
                }
            }
            VideoPlayerEmbeddedClientV2.this.d = videoPlayer;
            VideoPlayerEmbeddedClientV2.this.getB().setVideoEmbeddedFullScreen(z);
            Page pageR = e0.r();
            if (pageR != null && (pageR instanceof com.finogeeks.lib.applet.page.b)) {
                com.finogeeks.lib.applet.page.b bVar = (com.finogeeks.lib.applet.page.b) pageR;
                bVar.D();
                bVar.C();
            }
            VideoPlayerEmbeddedClientV2.this.a(Long.valueOf(j));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.g$e */
    /* JADX INFO: compiled from: VideoPlayerEmbeddedClientV2.kt */
    static final class e implements Runnable {
        final /* synthetic */ Long c;

        e(Long l) {
            this.c = l;
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayerEmbeddedClientV2.this.a(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.g$f */
    /* JADX INFO: compiled from: VideoPlayerEmbeddedClientV2.kt */
    public static final class f implements VideoEmbeddedClientsV2.a {
        f() {
        }

        @Override // com.finogeeks.lib.applet.page.n.i.embed.VideoEmbeddedClientsV2.a
        public void a(VideoControllerEmbeddedClientV2 videoControllerEmbeddedClient2) {
            Intrinsics.checkParameterIsNotNull(videoControllerEmbeddedClient2, "videoControllerEmbeddedClient2");
            FLog.d$default("VideoPlayerEmbeddedWC", "setVideoPlayerCallback onVideoControllerEmbeddedClientAvailable: " + videoControllerEmbeddedClient2, null, 4, null);
            VideoPlayerEmbeddedClientV2.this.g.a((VideoEmbeddedClientsV2.a) null);
            VideoPlayerEmbeddedClientV2.this.a(videoControllerEmbeddedClient2);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerEmbeddedClientV2(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget, VideoEmbeddedClientsV2 videoEmbeddedClients) {
        super(pageCore, params, widget);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        Intrinsics.checkParameterIsNotNull(videoEmbeddedClients, "videoEmbeddedClients");
        this.g = videoEmbeddedClients;
        h();
    }

    private final void f() {
        a(g());
    }

    private final Long g() {
        PlayerOptions playerOption;
        String videoPlayerId;
        VideoPlayer videoPlayerE = e();
        if (videoPlayerE == null || (playerOption = videoPlayerE.getR()) == null || (videoPlayerId = playerOption.getVideoPlayerId()) == null) {
            return null;
        }
        return PlayerWindowManager.INSTANCE.getCurrentFullscreenSessionId(getB().getPageCoreId(), videoPlayerId);
    }

    private final void h() {
        String str = c().get("data");
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        try {
            Object objFromJson = CommonKt.getGSon().fromJson(str, (Class<Object>) PlayerOptions.class);
            Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson(data, PlayerOptions::class.java)");
            PlayerOptions playerOptions = (PlayerOptions) objFromJson;
            String videoPlayerId = playerOptions.getVideoPlayerId();
            getB().getD0().runOnUiThread(new c(playerOptions, videoPlayerId));
            this.f = new d(videoPlayerId);
            PlayerWindowManager playerWindowManager = PlayerWindowManager.INSTANCE;
            PlayerWindowManager.OnFullscreenStateCallback onFullscreenStateCallback = this.f;
            if (onFullscreenStateCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onFullscreenStateCallback");
            }
            playerWindowManager.registerOnFullscreenStateCallback(onFullscreenStateCallback);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private final void i() {
        VideoControllerEmbeddedClientV2 c2 = this.g.getC();
        FLog.d$default("VideoPlayerEmbeddedWC", "setVideoPlayerCallback videoControllerEmbeddedClient: " + c2, null, 4, null);
        if (c2 == null) {
            this.g.a(new f());
        } else {
            a(c2);
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public String d() {
        VideoPlayer videoPlayer = this.d;
        if (videoPlayer == null) {
            return null;
        }
        if (videoPlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayer");
        }
        return videoPlayer.getR().getVideoPlayerId();
    }

    public final VideoPlayer e() {
        VideoPlayer videoPlayer = this.d;
        if (videoPlayer == null) {
            return null;
        }
        if (videoPlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayer");
        }
        return videoPlayer;
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onDestroy() {
        super.onDestroy();
        VideoPlayer videoPlayerE = e();
        if (videoPlayerE != null) {
            videoPlayerE.k();
        }
        if (this.d != null) {
            VideoEmbeddedClientsManagerV2 videoEmbeddedClientsManagerV2A = getB().getE().a();
            VideoPlayer videoPlayer = this.d;
            if (videoPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoPlayer");
            }
            videoEmbeddedClientsManagerV2A.b(videoPlayer.getR().getVideoPlayerId());
        }
        PlayerWindowManager playerWindowManager = PlayerWindowManager.INSTANCE;
        PlayerWindowManager.OnFullscreenStateCallback onFullscreenStateCallback = this.f;
        if (onFullscreenStateCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onFullscreenStateCallback");
        }
        playerWindowManager.unregisterOnFullscreenStateCallback(onFullscreenStateCallback);
        a((AbsVideoPlayer.a) null);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onRectChanged(Rect rect) {
        super.onRectChanged(rect);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceCreated(Surface surface) {
        super.onSurfaceCreated(surface);
        StringBuilder sb = new StringBuilder("onSurfaceCreated: surface=");
        sb.append(surface);
        sb.append(", isValid=");
        sb.append(surface != null ? Boolean.valueOf(surface.isValid()) : null);
        Log.d("VideoPlayerEmbeddedWC", sb.toString());
        if (surface == null) {
            return;
        }
        this.e = surface;
        getB().postDelayed(new e(g()), 1000L);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceDestroyed(Surface surface) {
        super.onSurfaceDestroyed(surface);
        Log.d("VideoPlayerEmbeddedWC", "onSurfaceDestroyed: surface=" + surface);
        VideoPlayer videoPlayerE = e();
        if (videoPlayerE != null) {
            videoPlayerE.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        VideoPlayer videoPlayerA = getB().getVideoPlayerContainer().getVideoPlayerManager().a(str);
        if (videoPlayerA == null) {
            getB().postDelayed(new b(str), 20L);
            return;
        }
        this.d = videoPlayerA;
        i();
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(AbsVideoPlayer.a aVar) {
        VideoPlayer videoPlayerE = e();
        FLog.d$default("VideoPlayerEmbeddedWC", "setVideoPlayerCallback videoPlayer: " + videoPlayerE + ", " + aVar, null, 4, null);
        if (videoPlayerE != null) {
            videoPlayerE.setCallback(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Long l) {
        VideoPlayer videoPlayerE;
        VideoPlayer videoPlayer = this.d;
        if (videoPlayer == null || this.e == null) {
            return;
        }
        if (videoPlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayer");
        }
        if ((!Intrinsics.areEqual(l, PlayerWindowManager.INSTANCE.getCurrentFullscreenSessionId(getB().getPageCoreId(), videoPlayer.getR().getVideoPlayerId()))) || (videoPlayerE = e()) == null) {
            return;
        }
        Surface surface = this.e;
        if (surface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surface");
        }
        videoPlayerE.a(surface);
    }
}
