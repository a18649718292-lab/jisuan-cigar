package com.finogeeks.lib.applet.page.n.i.embed;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.view.Surface;
import com.finogeeks.lib.applet.h.video.AbsVideoPlayer;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient;
import com.finogeeks.lib.applet.utils.f1;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoControllerEmbeddedClientV2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001.B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u0017J!\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R$\u0010(\u001a\u0004\u0018\u00010'8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/video/embed/VideoControllerEmbeddedClientV2;", "Lcom/finogeeks/lib/applet/page/components/embed/CommonEmbeddedWidgetClient;", "Lcom/finogeeks/lib/applet/media/video/AbsVideoPlayer$Callback;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "", "", "params", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "widget", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsV2;", "videoEmbeddedClients", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsV2;)V", "Landroid/view/Surface;", "surface", "", "onSurfaceCreated", "(Landroid/view/Surface;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "draw", "()V", "getViewId", "()Ljava/lang/String;", "onDispatchTouchEvent", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;Landroid/view/Surface;)V", "performDraw", "Z", "", "surfaceCreatedTime", "J", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsV2;", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "videoPlayer", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "getVideoPlayer", "()Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "setVideoPlayer", "(Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;)V", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VideoControllerEmbeddedClientV2 extends CommonEmbeddedWidgetClient implements AbsVideoPlayer.a {
    private long k;
    private boolean l;
    private final VideoEmbeddedClientsV2 m;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.d$a */
    /* JADX INFO: compiled from: VideoControllerEmbeddedClientV2.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.d$b */
    /* JADX INFO: compiled from: VideoControllerEmbeddedClientV2.kt */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoControllerEmbeddedClientV2.this.a();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoControllerEmbeddedClientV2(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget, VideoEmbeddedClientsV2 videoEmbeddedClients) {
        super(pageCore, params, widget);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        Intrinsics.checkParameterIsNotNull(videoEmbeddedClients, "videoEmbeddedClients");
        this.m = videoEmbeddedClients;
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient
    public void a(Canvas canvas, Surface surface) {
        VideoPlayerEmbeddedClientV2 b2;
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        if (k() == null && (b2 = this.m.getB()) != null) {
            b2.e();
        }
        if (k() == null) {
            a(canvas, surface);
            return;
        }
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        try {
            VideoPlayer videoPlayerK = k();
            if (videoPlayerK != null) {
                videoPlayerK.a(canvas, surface);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public String d() {
        PlayerOptions r;
        VideoPlayer videoPlayerK = k();
        if (videoPlayerK == null || (r = videoPlayerK.getR()) == null) {
            return null;
        }
        return r.getVideoPlayerId();
    }

    public final VideoPlayer k() {
        VideoPlayerEmbeddedClientV2 b2 = this.m.getB();
        if (b2 != null) {
            return b2.e();
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceCreated(Surface surface) {
        super.onSurfaceCreated(surface);
        this.k = System.currentTimeMillis();
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public boolean onTouchEvent(MotionEvent event) {
        if (event == null) {
            return false;
        }
        super.onTouchEvent(event);
        VideoPlayer videoPlayerK = k();
        return videoPlayerK != null && videoPlayerK.o();
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient
    public boolean a(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        FLog.d$default("VideoControllerEmbeddedWC", "onTouchEvent event: " + event, null, 4, null);
        VideoPlayer videoPlayerK = k();
        FLog.d$default("VideoControllerEmbeddedWC", "onTouchEvent videoPlayer: " + videoPlayerK, null, 4, null);
        if (videoPlayerK == null) {
            return false;
        }
        return videoPlayerK.getG().dispatchTouchEvent(event);
    }

    @Override // com.finogeeks.lib.applet.h.video.AbsVideoPlayer.a
    public void a() {
        if (System.currentTimeMillis() - this.k > 500) {
            CommonEmbeddedWidgetClient.a(this, null, 1, null);
            this.l = true;
        }
        if (this.l) {
            return;
        }
        f1.a().postDelayed(new b(), 16L);
    }
}
