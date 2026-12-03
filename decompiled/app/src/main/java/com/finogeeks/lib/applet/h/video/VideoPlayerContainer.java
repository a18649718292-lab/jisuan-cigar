package com.finogeeks.lib.applet.h.video;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.h.video.player.manager.VideoPlayerManager;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOperation;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayerService;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.modules.ext.k;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.widget.FrameContainer;
import com.google.gson.Gson;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoPlayerContainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u00028;\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002LMB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\tJ\r\u0010%\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\tJ\u001d\u0010(\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J!\u0010(\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b(\u0010\u001fJ!\u0010*\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b*\u0010\u001fJ/\u0010-\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\r2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b1\u0010\u001fR\u0011\u00104\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0011\u0010A\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer;", "Lcom/finogeeks/lib/applet/widget/FrameContainer;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindowByDestroy", "", "playerId", "", "isFullscreen", "dispatchFullscreenChangeEventToJs", "(Ljava/lang/String;Z)V", "", "pageId", "flushPendingExitFullscreenEventIfNeeded", "(ILjava/lang/String;)V", "Lcom/finogeeks/lib/applet/media/video/player/manager/VideoPlayerManager;", "getVideoPlayerManager", "()Lcom/finogeeks/lib/applet/media/video/player/manager/VideoPlayerManager;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "initWith", "(Lcom/finogeeks/lib/applet/page/PageCore;)V", "params", "callbackId", "insertVideoPlayer", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View;", "contentView", "isExitFullscreenLayoutReady", "(Landroid/view/View;)Z", "onPagePause", "onPageResume", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "operateVideoPlayer", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "removeVideoPlayer", "", "sessionId", "sendFullscreenChangeEvent", "(ILjava/lang/String;ZJ)V", "shouldDispatchPendingExitFullscreenEvent", "(JILjava/lang/String;)Z", "updateVideoPlayer", "getPageCoreId", "()I", "pageCoreId", "Lcom/finogeeks/lib/applet/main/host/Host;", "getHost", "()Lcom/finogeeks/lib/applet/main/host/Host;", "com/finogeeks/lib/applet/media/video/VideoPlayerContainer$directionListener$1", "directionListener", "Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer$directionListener$1;", "com/finogeeks/lib/applet/media/video/VideoPlayerContainer$fullscreenStateCallback$1", "fullscreenStateCallback", "Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer$fullscreenStateCallback$1;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "isPageCoreResumed", "()Z", "", "originalBrightness", "F", "Lcom/finogeeks/lib/applet/page/PageCore;", "Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer$PendingExitFullscreenEvent;", "pendingExitFullscreenEvent", "Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer$PendingExitFullscreenEvent;", "videoPlayerManager", "Lcom/finogeeks/lib/applet/media/video/player/manager/VideoPlayerManager;", "Companion", "PendingExitFullscreenEvent", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VideoPlayerContainer extends FrameContainer implements ViewAttachLifecycleListener {
    private final Gson b;
    private PageCore c;
    private VideoPlayerManager d;
    private b e;
    private final d f;
    private final c g;
    private final float h;
    private final Host i;
    private HashMap j;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e$a */
    /* JADX INFO: compiled from: VideoPlayerContainer.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e$b */
    /* JADX INFO: compiled from: VideoPlayerContainer.kt */
    private static final class b {
        private final long a;
        private final int b;
        private final String c;

        public b(long j, int i, String playerId) {
            Intrinsics.checkParameterIsNotNull(playerId, "playerId");
            this.a = j;
            this.b = i;
            this.c = playerId;
        }

        public final int a() {
            return this.b;
        }

        public final String b() {
            return this.c;
        }

        public final long c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b && Intrinsics.areEqual(this.c, bVar.c);
        }

        public int hashCode() {
            long j = this.a;
            int i = ((((int) (j ^ (j >>> 32))) * 31) + this.b) * 31;
            String str = this.c;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "PendingExitFullscreenEvent(sessionId=" + this.a + ", pageId=" + this.b + ", playerId=" + this.c + ")";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e$c */
    /* JADX INFO: compiled from: VideoPlayerContainer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0003\u0000\u0005\b\b\n\u0018\u00002\u00020\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0014"}, d2 = {"com/finogeeks/lib/applet/media/video/VideoPlayerContainer$directionListener$1", "Lcom/finogeeks/lib/applet/media/video/event/DeviceDirectionListener;", "currentDirection", "", "onLayoutListener", "com/finogeeks/lib/applet/media/video/VideoPlayerContainer$directionListener$1$onLayoutListener$1", "Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer$directionListener$1$onLayoutListener$1;", "rotateRunnable", "com/finogeeks/lib/applet/media/video/VideoPlayerContainer$directionListener$1$rotateRunnable$1", "Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer$directionListener$1$rotateRunnable$1;", "enableIfPossible", "", "findTargetPlayerService", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;", "isSystemAutoRotateOn", "", f.X, "Landroid/content/Context;", "onDirectionChanged", "direction", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c extends com.finogeeks.lib.applet.h.video.f.a {
        private int b;
        private final a c;
        private b d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e$c$a */
        /* JADX INFO: compiled from: VideoPlayerContainer.kt */
        public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
            private boolean b;

            a() {
            }

            public final boolean a() {
                return this.b;
            }

            public final void b() {
                Context context = VideoPlayerContainer.this.getContext();
                if (context == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                }
                Window window = ((Activity) context).getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window, "(context as Activity).window");
                View decorView = window.getDecorView();
                Intrinsics.checkExpressionValueIsNotNull(decorView, "(context as Activity).window.decorView");
                decorView.getViewTreeObserver().addOnGlobalLayoutListener(this);
                this.b = true;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Context context = VideoPlayerContainer.this.getContext();
                if (context == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                }
                Window window = ((Activity) context).getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window, "(context as Activity).window");
                View decorView = window.getDecorView();
                Intrinsics.checkExpressionValueIsNotNull(decorView, "(context as Activity).window.decorView");
                decorView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                this.b = false;
            }
        }

        c(Context context) {
            super(context);
            this.b = -1;
            this.c = new a();
            this.d = new b();
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e$c$b */
        /* JADX INFO: compiled from: VideoPlayerContainer.kt */
        public static final class b implements Runnable {
            private int b = -1;
            private boolean c;

            b() {
            }

            public final void a(int i) {
                this.b = i;
                this.c = true;
            }

            /* JADX WARN: Code duplicated, block: B:25:0x0059  */
            /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            public void run() {
                VideoPlayerService videoPlayerServiceB;
                PlayerOptions playerOptionsM;
                this.c = false;
                if (c.this.c.a() || this.b != c.this.b || (videoPlayerServiceB = c.this.b()) == null || (playerOptionsM = videoPlayerServiceB.m()) == null || !playerOptionsM.getEnableAutoRotation()) {
                    return;
                }
                int i = this.b;
                if (i == -90) {
                    if (videoPlayerServiceB.v()) {
                        return;
                    } else {
                        videoPlayerServiceB.a(Integer.valueOf(this.b));
                    }
                } else if (i != 0) {
                    if (i != 90) {
                        return;
                    }
                    if (videoPlayerServiceB.v()) {
                        return;
                    } else {
                        videoPlayerServiceB.a(Integer.valueOf(this.b));
                    }
                } else if (!PlayerWindowManager.INSTANCE.isInFullscreenMode()) {
                    return;
                } else {
                    PlayerWindowManager.INSTANCE.stopFullscreenMode(VideoPlayerContainer.this.getI());
                }
                c.this.c.b();
            }

            public final boolean a() {
                return this.c;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final VideoPlayerService b() {
            Object obj;
            Object next;
            Iterator<T> it = VideoPlayerContainer.a(VideoPlayerContainer.this).a().values().iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((VideoPlayerService) next).s());
            VideoPlayerService videoPlayerService = (VideoPlayerService) next;
            if (videoPlayerService != null) {
                return videoPlayerService;
            }
            for (Object obj2 : VideoPlayerContainer.a(VideoPlayerContainer.this).a().values()) {
                VideoPlayerService videoPlayerService2 = (VideoPlayerService) obj2;
                if (videoPlayerService2.m().getEnableAutoRotation() && videoPlayerService2.v()) {
                    obj = obj2;
                }
            }
            return (VideoPlayerService) obj;
        }

        @Override // com.finogeeks.lib.applet.h.video.f.a
        public void a(int i) {
            Context context = VideoPlayerContainer.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            if (a(context) && !this.d.a()) {
                f1.a().removeCallbacks(this.d);
                this.d.a(i);
                f1.a().postDelayed(this.d, 400L);
            }
            this.b = i;
        }

        private final boolean a(Context context) {
            return Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) == 1;
        }

        public final void a() {
            if (VideoPlayerContainer.this.isAttachedToWindow() && VideoPlayerContainer.this.a()) {
                enable();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e$d */
    /* JADX INFO: compiled from: VideoPlayerContainer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/finogeeks/lib/applet/media/video/VideoPlayerContainer$fullscreenStateCallback$1", "Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$OnFullscreenStateCallback;", "onFullscreenStateChanged", "", "pageId", "", "videoPlayer", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "playerId", "", "isFullscreen", "", "direction", "sessionId", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class d implements PlayerWindowManager.OnFullscreenStateCallback {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e$d$a */
        /* JADX INFO: compiled from: VideoPlayerContainer.kt */
        public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
            final /* synthetic */ Ref.BooleanRef c;
            final /* synthetic */ long d;
            final /* synthetic */ int e;
            final /* synthetic */ String f;
            final /* synthetic */ View g;

            a(Ref.BooleanRef booleanRef, long j, int i, String str, View view) {
                this.c = booleanRef;
                this.d = j;
                this.e = i;
                this.f = str;
                this.g = view;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() throws JSONException {
                if (this.c.element) {
                    return;
                }
                if (!VideoPlayerContainer.this.a(this.d, this.e, this.f)) {
                    this.c.element = true;
                    this.g.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else if (VideoPlayerContainer.this.a(this.g)) {
                    this.c.element = true;
                    this.g.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    VideoPlayerContainer.this.e = null;
                    VideoPlayerContainer.this.a(this.e, this.f, false, this.d);
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e$d$b */
        /* JADX INFO: compiled from: VideoPlayerContainer.kt */
        public static final class b implements Runnable {
            final /* synthetic */ Ref.BooleanRef c;
            final /* synthetic */ long d;
            final /* synthetic */ int e;
            final /* synthetic */ String f;
            final /* synthetic */ View g;
            final /* synthetic */ a h;
            final /* synthetic */ long i;
            final /* synthetic */ long j;

            b(Ref.BooleanRef booleanRef, long j, int i, String str, View view, a aVar, long j2, long j3) {
                this.c = booleanRef;
                this.d = j;
                this.e = i;
                this.f = str;
                this.g = view;
                this.h = aVar;
                this.i = j2;
                this.j = j3;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (this.c.element) {
                    return;
                }
                if (!VideoPlayerContainer.this.a(this.d, this.e, this.f)) {
                    this.c.element = true;
                    this.g.getViewTreeObserver().removeOnGlobalLayoutListener(this.h);
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis() - this.i;
                if (!VideoPlayerContainer.this.a(this.g) && jUptimeMillis < this.j) {
                    this.g.postDelayed(this, 100L);
                    return;
                }
                this.c.element = true;
                this.g.getViewTreeObserver().removeOnGlobalLayoutListener(this.h);
                VideoPlayerContainer.this.e = null;
                VideoPlayerContainer.this.a(this.e, this.f, false, this.d);
            }
        }

        d() {
        }

        @Override // com.finogeeks.lib.applet.media.video.server.PlayerWindowManager.OnFullscreenStateCallback
        public void onFullscreenStateChanged(int i, VideoPlayer videoPlayer, String playerId, boolean z, int i2, long j) throws JSONException {
            Intrinsics.checkParameterIsNotNull(videoPlayer, "videoPlayer");
            Intrinsics.checkParameterIsNotNull(playerId, "playerId");
            ViewParent parent = VideoPlayerContainer.this.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                com.finogeeks.lib.applet.page.n.embed.d.a.b.a(viewGroup, z ? 4 : 0);
            }
            if (z) {
                VideoPlayerContainer.this.a(i, playerId, true, j);
                return;
            }
            View viewFindViewById = VideoPlayerContainer.this.getI().getL().findViewById(R.id.content);
            if (viewFindViewById == null) {
                VideoPlayerContainer.this.a(i, playerId, false, j);
                return;
            }
            VideoPlayerContainer.this.e = new b(j, i, playerId);
            long jUptimeMillis = SystemClock.uptimeMillis();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            a aVar = new a(booleanRef, j, i, playerId, viewFindViewById);
            viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
            viewFindViewById.postDelayed(new b(booleanRef, j, i, playerId, viewFindViewById, aVar, jUptimeMillis, 1000L), 100L);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e$e */
    /* JADX INFO: compiled from: VideoPlayerContainer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<VideoPlayerContainer>, Unit> {
        final /* synthetic */ com.finogeeks.lib.applet.h.video.player.pip.c b;
        final /* synthetic */ ICallback c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.e$e$a */
        /* JADX INFO: compiled from: VideoPlayerContainer.kt */
        static final class a extends Lambda implements Function6<Bitmap, File, Uri, Integer, Integer, Boolean, Unit> {
            a() {
                super(6);
            }

            public final void a(Bitmap bitmap, File file, Uri uri, int i, int i2, boolean z) throws JSONException {
                Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
                Intrinsics.checkParameterIsNotNull(file, "file");
                Intrinsics.checkParameterIsNotNull(uri, "uri");
                ICallback iCallback = e.this.c;
                JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk("operateVideoPlayer");
                jSONObjectApiOk.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, FinFileResourceUtil.SCHEME + file.getName());
                iCallback.onSuccess(jSONObjectApiOk);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, File file, Uri uri, Integer num, Integer num2, Boolean bool) throws JSONException {
                a(bitmap, file, uri, num.intValue(), num2.intValue(), bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.finogeeks.lib.applet.h.video.player.pip.c cVar, ICallback iCallback) {
            super(1);
            this.b = cVar;
            this.c = iCallback;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<VideoPlayerContainer> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            this.b.a(true, new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<VideoPlayerContainer> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerContainer(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.i = host;
        this.b = new Gson();
        this.f = new d();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.g = new c(context);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        Window window = ((Activity) com.finogeeks.lib.applet.modules.ext.c.a(context2)).getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "context.justAs<Activity>().window");
        this.h = window.getAttributes().screenBrightness;
    }

    public static final /* synthetic */ VideoPlayerManager a(VideoPlayerContainer videoPlayerContainer) {
        VideoPlayerManager videoPlayerManager = videoPlayerContainer.d;
        if (videoPlayerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerManager");
        }
        return videoPlayerManager;
    }

    @Override // com.finogeeks.lib.applet.widget.FrameContainer
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.widget.FrameContainer
    public View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new HashMap();
        }
        View view = (View) this.j.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.j.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void b() {
        this.g.disable();
        VideoPlayerManager videoPlayerManager = this.d;
        if (videoPlayerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerManager");
        }
        videoPlayerManager.b();
    }

    public final void c() {
        this.g.a();
        VideoPlayerManager videoPlayerManager = this.d;
        if (videoPlayerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerManager");
        }
        videoPlayerManager.c();
    }

    public final void d(String str, String str2) {
        FLog.d$default("VideoPlayerContainer", "updateVideoPlayer params=" + str + " callbackId=" + str2, null, 4, null);
        if (str == null) {
            PageCore pageCore = this.c;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore.b(str2, CallbackHandlerKt.apiFailString("updateVideoPlayer", "params invalid"));
            return;
        }
        VideoPlayerManager videoPlayerManager = this.d;
        if (videoPlayerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerManager");
        }
        videoPlayerManager.a(this.i, str);
        PageCore pageCore2 = this.c;
        if (pageCore2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore2.b(str2, CallbackHandlerKt.apiOkString("updateVideoPlayer"));
    }

    /* JADX INFO: renamed from: getHost, reason: from getter */
    public final Host getI() {
        return this.i;
    }

    public final int getPageCoreId() {
        PageCore pageCore = this.c;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.getPageCoreId();
    }

    public final VideoPlayerManager getVideoPlayerManager() {
        VideoPlayerManager videoPlayerManager = this.d;
        if (videoPlayerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerManager");
        }
        return videoPlayerManager;
    }

    public final void initWith(PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        this.c = pageCore;
        this.d = new VideoPlayerManager(pageCore);
        ViewAttachLifecycleListener.a.a(this, pageCore);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g.a();
        PlayerWindowManager.INSTANCE.registerVideoPlayerContainer(this);
        PlayerWindowManager.INSTANCE.registerOnFullscreenStateCallback(this.f);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        VideoPlayerManager videoPlayerManager = this.d;
        if (videoPlayerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerManager");
        }
        videoPlayerManager.d();
        this.g.disable();
        PlayerWindowManager.INSTANCE.unregisterVideoPlayerContainer(this);
        PlayerWindowManager.INSTANCE.unregisterOnFullscreenStateCallback(this.f);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Window window = ((Activity) com.finogeeks.lib.applet.modules.ext.c.a(context)).getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "context.justAs<Activity>().window");
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = this.h;
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        Window window2 = ((Activity) com.finogeeks.lib.applet.modules.ext.c.a(context2)).getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window2, "context.justAs<Activity>().window");
        window2.setAttributes(attributes);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    public final void b(String str, String str2) {
        FLog.d$default("VideoPlayerContainer", "operateVideoPlayer params=" + str + " callbackId=" + str2, null, 4, null);
        if (str == null) {
            PageCore pageCore = this.c;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore.b(str2, CallbackHandlerKt.apiFailString("operateVideoPlayer", "params invalid"));
            return;
        }
        try {
            PlayerOperation operation = (PlayerOperation) this.b.fromJson(str, PlayerOperation.class);
            VideoPlayerManager videoPlayerManager = this.d;
            if (videoPlayerManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoPlayerManager");
            }
            String videoPlayerId = operation.getVideoPlayerId();
            Intrinsics.checkExpressionValueIsNotNull(operation, "operation");
            videoPlayerManager.a(videoPlayerId, operation);
            PageCore pageCore2 = this.c;
            if (pageCore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore2.b(str2, CallbackHandlerKt.apiOkString("operateVideoPlayer"));
        } catch (Exception e2) {
            FLog.e("VideoPlayerContainer", "operateVideoPlayer", e2);
        }
    }

    public final void c(String str, String str2) {
        FLog.d$default("VideoPlayerContainer", "removeVideoPlayer params=" + str + " callbackId=" + str2, null, 4, null);
        if (str == null) {
            PageCore pageCore = this.c;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore.b(str2, CallbackHandlerKt.apiFailString("removeVideoPlayer", "params invalid"));
            return;
        }
        VideoPlayerManager videoPlayerManager = this.d;
        if (videoPlayerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerManager");
        }
        videoPlayerManager.b(str);
        PageCore pageCore2 = this.c;
        if (pageCore2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore2.b(str2, CallbackHandlerKt.apiOkString("removeVideoPlayer"));
    }

    public final boolean a() {
        PageCore pageCore = this.c;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.getU();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(long j, int i, String str) {
        b bVar = this.e;
        return bVar != null && bVar.c() == j && bVar.a() == i && Intrinsics.areEqual(bVar.b(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(View view) {
        return PlayerWindowManager.isExpectedInlineContentLayout$default(PlayerWindowManager.INSTANCE, view.getWidth(), view.getHeight(), 0, 4, null);
    }

    public final void a(int i, String playerId) {
        Intrinsics.checkParameterIsNotNull(playerId, "playerId");
        b bVar = this.e;
        if (bVar == null || bVar.a() != i || (!Intrinsics.areEqual(bVar.b(), playerId)) || !PlayerWindowManager.INSTANCE.isFullscreenSessionValid(Long.valueOf(bVar.c()), bVar.a(), bVar.b())) {
            return;
        }
        this.e = null;
        a(bVar.a(), bVar.b(), false, bVar.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, String str, boolean z, long j) throws JSONException {
        PlayerWindowManager.FullscreenSession.Phase phase;
        if (PlayerWindowManager.INSTANCE.isFullscreenSessionValid(Long.valueOf(j), i, str)) {
            PlayerWindowManager playerWindowManager = PlayerWindowManager.INSTANCE;
            if (z) {
                phase = PlayerWindowManager.FullscreenSession.Phase.FULLSCREEN_ACTIVE;
            } else {
                phase = PlayerWindowManager.FullscreenSession.Phase.INLINE_ACTIVE;
            }
            playerWindowManager.updateFullscreenSessionPhase(j, i, str, phase);
            a(str, z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    private final void a(String str, boolean z) throws JSONException {
        boolean z2;
        int iB = k.b(this.i.getL());
        int iA = k.a(this.i.getL());
        int requestedOrientation = this.i.getL().getRequestedOrientation();
        if (requestedOrientation != 0) {
            z2 = true;
            if (requestedOrientation != 1) {
                if (requestedOrientation == 11) {
                    z2 = false;
                } else if (requestedOrientation != 12) {
                    switch (requestedOrientation) {
                        case 6:
                        case 8:
                            z2 = false;
                            break;
                        case 7:
                        case 9:
                            break;
                        default:
                            Resources resources = this.i.getL().getResources();
                            Intrinsics.checkExpressionValueIsNotNull(resources, "host.activity.resources");
                            if (resources.getConfiguration().orientation != 1) {
                                z2 = false;
                            }
                            break;
                    }
                }
            }
        } else {
            z2 = false;
        }
        JSONObject jSONObjectPut = new JSONObject().put("eventName", "onVideoFullscreenChange").put("videoPlayerId", str).put("fullScreen", z).put("screenWidth", z2 ? iB : iA);
        if (z2) {
            iB = iA;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("screenHeight", iB).put("direction", z2 ? "vertical" : "horizontal");
        PageCore pageCore = this.c;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        PageCore.a(pageCore, "custom_event_onVideoEvent", jSONObjectPut2.toString(), null, null, 12, null);
    }

    public final void a(String str, String str2) {
        FLog.d$default("VideoPlayerContainer", "insertVideoPlayer params=" + str + " callbackId=" + str2, null, 4, null);
        if (str == null) {
            PageCore pageCore = this.c;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore.b(str2, CallbackHandlerKt.apiFailString("insertVideoPlayer", "params invalid"));
            return;
        }
        VideoPlayerManager videoPlayerManager = this.d;
        if (videoPlayerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerManager");
        }
        if (videoPlayerManager.a(this.i, str, this)) {
            PageCore pageCore2 = this.c;
            if (pageCore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore2.b(str2, CallbackHandlerKt.apiOkString("insertVideoPlayer"));
            return;
        }
        PageCore pageCore3 = this.c;
        if (pageCore3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore3.b(str2, CallbackHandlerKt.apiFailString("insertVideoPlayer"));
    }

    public final void a(String params, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("VideoPlayerContainer", "operateVideoPlayer params=" + params, null, 4, null);
        JSONObject jSONObject = new JSONObject(params);
        String videoPlayerId = jSONObject.getString("videoPlayerId");
        String string = jSONObject.getString("type");
        VideoPlayerManager videoPlayerManager = this.d;
        if (videoPlayerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerManager");
        }
        Intrinsics.checkExpressionValueIsNotNull(videoPlayerId, "videoPlayerId");
        VideoPlayer videoPlayerA = videoPlayerManager.a(videoPlayerId);
        com.finogeeks.lib.applet.h.video.player.pip.c d2 = videoPlayerA != null ? videoPlayerA.getD() : null;
        if (d2 == null) {
            callback.onFail(CallbackHandlerKt.apiFail("operateVideoPlayer", "video player not found"));
        } else if (Intrinsics.areEqual(string, "takeSnapshot")) {
            com.finogeeks.lib.applet.modules.ext.d.a(this, null, new e(d2, callback), 1, null);
        }
    }
}
