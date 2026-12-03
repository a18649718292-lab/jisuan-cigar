package com.finogeeks.lib.applet.media.p006video.server;

import android.R;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.adaptive.AdaptiveManager;
import com.finogeeks.lib.applet.h.video.PlayerWindow;
import com.finogeeks.lib.applet.h.video.VideoPlayerContainer;
import com.finogeeks.lib.applet.h.video.live.pip.c;
import com.finogeeks.lib.applet.h.video.live.pip.d;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayerService;
import com.finogeeks.lib.applet.modules.ext.j;
import com.finogeeks.lib.applet.modules.ext.w;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.b;
import com.finogeeks.lib.applet.utils.f1;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PlayerWindowManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003vwxB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u0002002\u0006\u00101\u001a\u000202J\u000e\u00104\u001a\u0002002\u0006\u00101\u001a\u000202J\u000e\u00105\u001a\u0002002\u0006\u00101\u001a\u000202J0\u00106\u001a\u00020\b2\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0002J\u0018\u0010>\u001a\u0004\u0018\u00010\b2\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u0004J\u001d\u0010?\u001a\u0004\u0018\u00010\n2\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u0004¢\u0006\u0002\u0010@J\b\u0010A\u001a\u0004\u0018\u00010\u000fJ \u0010B\u001a\u00020\u00112\u0006\u0010C\u001a\u00020 2\u0006\u0010D\u001a\u00020 2\b\b\u0002\u0010E\u001a\u00020 J\u0006\u0010F\u001a\u00020\u0011J%\u0010G\u001a\u00020\u00112\b\u0010H\u001a\u0004\u0018\u00010\n2\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u0004¢\u0006\u0002\u0010IJ\u0006\u0010J\u001a\u00020\u0011J\u0016\u0010J\u001a\u00020\u00112\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u0004J\u000e\u0010K\u001a\u00020\u00112\u0006\u00101\u001a\u000202J\u000e\u0010L\u001a\u00020\u00112\u0006\u0010M\u001a\u00020NJ\u000e\u0010O\u001a\u00020\u00112\u0006\u00101\u001a\u000202J\u000e\u0010P\u001a\u00020\u00112\u0006\u00101\u001a\u000202J0\u0010Q\u001a\u00020\u00112\u0006\u0010C\u001a\u00020 2\u0006\u0010D\u001a\u00020 2\u0006\u0010R\u001a\u00020 2\u0006\u0010S\u001a\u00020 2\b\b\u0002\u0010E\u001a\u00020 J\u000e\u0010T\u001a\u00020\u00112\u0006\u0010U\u001a\u00020VJ\u000e\u0010W\u001a\u00020\u00112\u0006\u00101\u001a\u000202J \u0010X\u001a\u0002002\u0006\u00101\u001a\u0002022\b\u0010Y\u001a\u0004\u0018\u00010\u00042\u0006\u0010Z\u001a\u00020\u0011J\b\u0010[\u001a\u00020\nH\u0002J\u0010\u0010\\\u001a\u00020]2\u0006\u00101\u001a\u000202H\u0002J\u000e\u0010^\u001a\u0002002\u0006\u00101\u001a\u000202J\u000e\u0010_\u001a\u0002002\u0006\u0010`\u001a\u00020\rJ\u000e\u0010a\u001a\u0002002\u0006\u0010b\u001a\u00020.J*\u0010c\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u00042\b\b\u0002\u0010d\u001a\u00020 H\u0002J(\u0010e\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u00042\b\b\u0002\u0010d\u001a\u00020 J\u000e\u0010f\u001a\u0002002\u0006\u0010g\u001a\u00020\u0013J\u000e\u0010h\u001a\u0002002\u0006\u0010i\u001a\u00020\u0019J\u000e\u0010j\u001a\u0002002\u0006\u0010k\u001a\u00020'J\u0010\u0010l\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0010\u0010m\u001a\u0002002\u0006\u00101\u001a\u000202H\u0007J\u000e\u0010n\u001a\u0002002\u0006\u00101\u001a\u000202J\u000e\u0010o\u001a\u0002002\u0006\u00101\u001a\u000202J\u000e\u0010p\u001a\u0002002\u0006\u00101\u001a\u000202J\u000e\u0010q\u001a\u00020]2\u0006\u00101\u001a\u000202J\u000e\u0010r\u001a\u0002002\u0006\u0010`\u001a\u00020\rJ\u000e\u0010s\u001a\u0002002\u0006\u0010b\u001a\u00020.J&\u0010t\u001a\u0002002\u0006\u0010H\u001a\u00020\n2\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u00042\u0006\u0010<\u001a\u00020=J\u001e\u0010u\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u0010k\u001a\u00020'2\u0006\u0010Z\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006y"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager;", "", "()V", "PIP_MODE_MAX", "", "PIP_MODE_MIN", "TAG", "currentFullscreenSession", "Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession;", "fullscreenSessionIdSeed", "", "fullscreenStateCallbacks", "Ljava/util/LinkedList;", "Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$OnFullscreenStateCallback;", "inlineLayoutSnapshot", "Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$InlineLayoutSnapshot;", "isFullscreenMode", "", "livePlayerInPipMode", "Lcom/finogeeks/lib/applet/media/video/live/pip/LivePlayerContext;", "getLivePlayerInPipMode", "()Lcom/finogeeks/lib/applet/media/video/live/pip/LivePlayerContext;", "setLivePlayerInPipMode", "(Lcom/finogeeks/lib/applet/media/video/live/pip/LivePlayerContext;)V", "livePusherInPipMode", "Lcom/finogeeks/lib/applet/media/video/live/pip/LivePusherContext;", "getLivePusherInPipMode", "()Lcom/finogeeks/lib/applet/media/video/live/pip/LivePusherContext;", "setLivePusherInPipMode", "(Lcom/finogeeks/lib/applet/media/video/live/pip/LivePusherContext;)V", "notFullscreenIsVertical", "notFullscreenOrientation", "", "pipMode", "getPipMode", "()Ljava/lang/String;", "setPipMode", "(Ljava/lang/String;)V", "videoPlayerInPipMode", "Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;", "getVideoPlayerInPipMode", "()Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;", "setVideoPlayerInPipMode", "(Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;)V", "vpcMap", "Landroid/util/SparseArray;", "Lcom/finogeeks/lib/applet/media/video/VideoPlayerContainer;", "closeAllPipMode", "", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "closeLivePlayerPipMode", "closeLivePusherPipMode", "closeVideoPipMode", "createFullscreenSession", "pageId", "playerId", "sameLayer", "target", "Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession$Target;", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession$Phase;", "getCurrentFullscreenSession", "getCurrentFullscreenSessionId", "(ILjava/lang/String;)Ljava/lang/Long;", "getInlineLayoutSnapshot", "isExpectedInlineContentLayout", "width", "height", "tolerancePx", "isExpectedInlineVertical", "isFullscreenSessionValid", "sessionId", "(Ljava/lang/Long;ILjava/lang/String;)Z", "isInFullscreenMode", "isInPipMode", "isLaunchPipPage", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "isLivePlayerInPipMode", "isLivePusherInPipMode", "isNearInlinePlayerLayout", "left", "top", "isPageNeedKeep", "page", "Lcom/finogeeks/lib/applet/page/Page;", "isVideoInPipMode", "liveComponentNotifyEnterOrLeave", "nativeViewId", "isStart", "nextFullscreenSessionId", "obtainPlayerWindow", "Lcom/finogeeks/lib/applet/media/video/PlayerWindow;", "pipViewScreenChange", "registerOnFullscreenStateCallback", "callback", "registerVideoPlayerContainer", "vpc", "startFullscreen", "fullscreenOrientation", "startFullscreenMode", "startLivePlayerPipMode", "livePlayerContext", "startLivePusherPipMode", "livePusherContext", "startVideoPipMode", "videoPlayerContext", "stopFullScreen", "stopFullscreenMode", "stopLivePlayerPipMode", "stopLivePusherPipMode", "stopVideoPipMode", "takeControl", "unregisterOnFullscreenStateCallback", "unregisterVideoPlayerContainer", "updateFullscreenSessionPhase", "videoNotifyEnterOrLeave", "FullscreenSession", "InlineLayoutSnapshot", "OnFullscreenStateCallback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class PlayerWindowManager {
    public static final String PIP_MODE_MAX = "max";
    public static final String PIP_MODE_MIN = "min";
    private static final String TAG = "PlayerWindowManager";
    private static volatile FullscreenSession currentFullscreenSession;
    private static long fullscreenSessionIdSeed;
    private static InlineLayoutSnapshot inlineLayoutSnapshot;
    private static boolean isFullscreenMode;
    private static volatile c livePlayerInPipMode;
    private static volatile d livePusherInPipMode;
    private static volatile com.finogeeks.lib.applet.h.video.player.pip.c videoPlayerInPipMode;
    public static final PlayerWindowManager INSTANCE = new PlayerWindowManager();
    private static final SparseArray<VideoPlayerContainer> vpcMap = new SparseArray<>();
    private static String pipMode = "";
    private static int notFullscreenOrientation = 1;
    private static boolean notFullscreenIsVertical = true;
    private static final LinkedList<OnFullscreenStateCallback> fullscreenStateCallbacks = new LinkedList<>();

    /* JADX INFO: compiled from: PlayerWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\u0002)*B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003JO\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession;", "", "id", "", "pageId", "", "playerId", "", "sameLayer", "", "target", "Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession$Target;", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession$Phase;", "createdAtMs", "(JILjava/lang/String;ZLcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession$Target;Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession$Phase;J)V", "getCreatedAtMs", "()J", "getId", "getPageId", "()I", "getPhase", "()Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession$Phase;", "getPlayerId", "()Ljava/lang/String;", "getSameLayer", "()Z", "getTarget", "()Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession$Target;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "Phase", "Target", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final /* data */ class FullscreenSession {
        private final long createdAtMs;
        private final long id;
        private final int pageId;
        private final Phase phase;
        private final String playerId;
        private final boolean sameLayer;
        private final Target target;

        /* JADX INFO: compiled from: PlayerWindowManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession$Phase;", "", "(Ljava/lang/String;I)V", "ENTER_PREPARING", "ENTER_WAITING_LAYOUT", "FULLSCREEN_ACTIVE", "EXIT_PREPARING", "EXIT_WAITING_LAYOUT", "INLINE_ACTIVE", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public enum Phase {
            ENTER_PREPARING,
            ENTER_WAITING_LAYOUT,
            FULLSCREEN_ACTIVE,
            EXIT_PREPARING,
            EXIT_WAITING_LAYOUT,
            INLINE_ACTIVE
        }

        /* JADX INFO: compiled from: PlayerWindowManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$FullscreenSession$Target;", "", "(Ljava/lang/String;I)V", "ENTER_FULLSCREEN", "EXIT_FULLSCREEN", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public enum Target {
            ENTER_FULLSCREEN,
            EXIT_FULLSCREEN
        }

        public FullscreenSession(long j, int i, String playerId, boolean z, Target target, Phase phase, long j2) {
            Intrinsics.checkParameterIsNotNull(playerId, "playerId");
            Intrinsics.checkParameterIsNotNull(target, "target");
            Intrinsics.checkParameterIsNotNull(phase, "phase");
            this.id = j;
            this.pageId = i;
            this.playerId = playerId;
            this.sameLayer = z;
            this.target = target;
            this.phase = phase;
            this.createdAtMs = j2;
        }

        public static /* synthetic */ FullscreenSession copy$default(FullscreenSession fullscreenSession, long j, int i, String str, boolean z, Target target, Phase phase, long j2, int i2, Object obj) {
            return fullscreenSession.copy((i2 & 1) != 0 ? fullscreenSession.id : j, (i2 & 2) != 0 ? fullscreenSession.pageId : i, (i2 & 4) != 0 ? fullscreenSession.playerId : str, (i2 & 8) != 0 ? fullscreenSession.sameLayer : z, (i2 & 16) != 0 ? fullscreenSession.target : target, (i2 & 32) != 0 ? fullscreenSession.phase : phase, (i2 & 64) != 0 ? fullscreenSession.createdAtMs : j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPageId() {
            return this.pageId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPlayerId() {
            return this.playerId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSameLayer() {
            return this.sameLayer;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Target getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Phase getPhase() {
            return this.phase;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getCreatedAtMs() {
            return this.createdAtMs;
        }

        public final FullscreenSession copy(long id, int pageId, String playerId, boolean sameLayer, Target target, Phase phase, long createdAtMs) {
            Intrinsics.checkParameterIsNotNull(playerId, "playerId");
            Intrinsics.checkParameterIsNotNull(target, "target");
            Intrinsics.checkParameterIsNotNull(phase, "phase");
            return new FullscreenSession(id, pageId, playerId, sameLayer, target, phase, createdAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FullscreenSession)) {
                return false;
            }
            FullscreenSession fullscreenSession = (FullscreenSession) other;
            return this.id == fullscreenSession.id && this.pageId == fullscreenSession.pageId && Intrinsics.areEqual(this.playerId, fullscreenSession.playerId) && this.sameLayer == fullscreenSession.sameLayer && Intrinsics.areEqual(this.target, fullscreenSession.target) && Intrinsics.areEqual(this.phase, fullscreenSession.phase) && this.createdAtMs == fullscreenSession.createdAtMs;
        }

        public final long getCreatedAtMs() {
            return this.createdAtMs;
        }

        public final long getId() {
            return this.id;
        }

        public final int getPageId() {
            return this.pageId;
        }

        public final Phase getPhase() {
            return this.phase;
        }

        public final String getPlayerId() {
            return this.playerId;
        }

        public final boolean getSameLayer() {
            return this.sameLayer;
        }

        public final Target getTarget() {
            return this.target;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v16 */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6, types: [int] */
        public int hashCode() {
            long j = this.id;
            int i = ((((int) (j ^ (j >>> 32))) * 31) + this.pageId) * 31;
            String str = this.playerId;
            int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            boolean z = this.sameLayer;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i2 = (iHashCode + r0) * 31;
            Target target = this.target;
            int iHashCode2 = (i2 + (target != null ? target.hashCode() : 0)) * 31;
            Phase phase = this.phase;
            int iHashCode3 = (iHashCode2 + (phase != null ? phase.hashCode() : 0)) * 31;
            long j2 = this.createdAtMs;
            return iHashCode3 + ((int) (j2 ^ (j2 >>> 32)));
        }

        public String toString() {
            return "FullscreenSession(id=" + this.id + ", pageId=" + this.pageId + ", playerId=" + this.playerId + ", sameLayer=" + this.sameLayer + ", target=" + this.target + ", phase=" + this.phase + ", createdAtMs=" + this.createdAtMs + ")";
        }

        public /* synthetic */ FullscreenSession(long j, int i, String str, boolean z, Target target, Phase phase, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i, str, z, target, phase, (i2 & 64) != 0 ? SystemClock.uptimeMillis() : j2);
        }
    }

    /* JADX INFO: compiled from: PlayerWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$InlineLayoutSnapshot;", "", "contentWidth", "", "contentHeight", "playerWidth", "playerHeight", "playerLeft", "playerTop", "(IIIIII)V", "getContentHeight", "()I", "getContentWidth", "getPlayerHeight", "getPlayerLeft", "getPlayerTop", "getPlayerWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final /* data */ class InlineLayoutSnapshot {
        private final int contentHeight;
        private final int contentWidth;
        private final int playerHeight;
        private final int playerLeft;
        private final int playerTop;
        private final int playerWidth;

        public InlineLayoutSnapshot(int i, int i2, int i3, int i4, int i5, int i6) {
            this.contentWidth = i;
            this.contentHeight = i2;
            this.playerWidth = i3;
            this.playerHeight = i4;
            this.playerLeft = i5;
            this.playerTop = i6;
        }

        public static /* synthetic */ InlineLayoutSnapshot copy$default(InlineLayoutSnapshot inlineLayoutSnapshot, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                i = inlineLayoutSnapshot.contentWidth;
            }
            if ((i7 & 2) != 0) {
                i2 = inlineLayoutSnapshot.contentHeight;
            }
            int i8 = i2;
            if ((i7 & 4) != 0) {
                i3 = inlineLayoutSnapshot.playerWidth;
            }
            int i9 = i3;
            if ((i7 & 8) != 0) {
                i4 = inlineLayoutSnapshot.playerHeight;
            }
            int i10 = i4;
            if ((i7 & 16) != 0) {
                i5 = inlineLayoutSnapshot.playerLeft;
            }
            int i11 = i5;
            if ((i7 & 32) != 0) {
                i6 = inlineLayoutSnapshot.playerTop;
            }
            return inlineLayoutSnapshot.copy(i, i8, i9, i10, i11, i6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getContentWidth() {
            return this.contentWidth;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getContentHeight() {
            return this.contentHeight;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getPlayerWidth() {
            return this.playerWidth;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPlayerHeight() {
            return this.playerHeight;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getPlayerLeft() {
            return this.playerLeft;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getPlayerTop() {
            return this.playerTop;
        }

        public final InlineLayoutSnapshot copy(int contentWidth, int contentHeight, int playerWidth, int playerHeight, int playerLeft, int playerTop) {
            return new InlineLayoutSnapshot(contentWidth, contentHeight, playerWidth, playerHeight, playerLeft, playerTop);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InlineLayoutSnapshot)) {
                return false;
            }
            InlineLayoutSnapshot inlineLayoutSnapshot = (InlineLayoutSnapshot) other;
            return this.contentWidth == inlineLayoutSnapshot.contentWidth && this.contentHeight == inlineLayoutSnapshot.contentHeight && this.playerWidth == inlineLayoutSnapshot.playerWidth && this.playerHeight == inlineLayoutSnapshot.playerHeight && this.playerLeft == inlineLayoutSnapshot.playerLeft && this.playerTop == inlineLayoutSnapshot.playerTop;
        }

        public final int getContentHeight() {
            return this.contentHeight;
        }

        public final int getContentWidth() {
            return this.contentWidth;
        }

        public final int getPlayerHeight() {
            return this.playerHeight;
        }

        public final int getPlayerLeft() {
            return this.playerLeft;
        }

        public final int getPlayerTop() {
            return this.playerTop;
        }

        public final int getPlayerWidth() {
            return this.playerWidth;
        }

        public int hashCode() {
            return (((((((((this.contentWidth * 31) + this.contentHeight) * 31) + this.playerWidth) * 31) + this.playerHeight) * 31) + this.playerLeft) * 31) + this.playerTop;
        }

        public String toString() {
            return "InlineLayoutSnapshot(contentWidth=" + this.contentWidth + ", contentHeight=" + this.contentHeight + ", playerWidth=" + this.playerWidth + ", playerHeight=" + this.playerHeight + ", playerLeft=" + this.playerLeft + ", playerTop=" + this.playerTop + ")";
        }
    }

    /* JADX INFO: compiled from: PlayerWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/server/PlayerWindowManager$OnFullscreenStateCallback;", "", "onFullscreenStateChanged", "", "pageId", "", "videoPlayer", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "playerId", "", "isFullscreen", "", "direction", "sessionId", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface OnFullscreenStateCallback {
        void onFullscreenStateChanged(int i, VideoPlayer videoPlayer, String str, boolean z, int i2, long j);
    }

    private PlayerWindowManager() {
    }

    public static final /* synthetic */ int access$getNotFullscreenOrientation$p(PlayerWindowManager playerWindowManager) {
        return notFullscreenOrientation;
    }

    private final FullscreenSession createFullscreenSession(int pageId, String playerId, boolean sameLayer, FullscreenSession.Target target, FullscreenSession.Phase phase) {
        FullscreenSession fullscreenSession = new FullscreenSession(nextFullscreenSessionId(), pageId, playerId, sameLayer, target, phase, 0L, 64, null);
        currentFullscreenSession = fullscreenSession;
        return fullscreenSession;
    }

    public static /* synthetic */ boolean isExpectedInlineContentLayout$default(PlayerWindowManager playerWindowManager, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 8;
        }
        return playerWindowManager.isExpectedInlineContentLayout(i, i2, i3);
    }

    private final long nextFullscreenSessionId() {
        long j = fullscreenSessionIdSeed + 1;
        fullscreenSessionIdSeed = j;
        return j;
    }

    private final PlayerWindow obtainPlayerWindow(Host host) {
        FrameLayout frameLayout = (FrameLayout) host.getL().findViewById(R.id.content);
        PlayerWindow playerWindow = (PlayerWindow) frameLayout.findViewById(com.finogeeks.lib.applet.R.id.fin_applet_player_window);
        if (playerWindow != null) {
            return playerWindow;
        }
        PlayerWindow playerWindow2 = new PlayerWindow(host);
        playerWindow2.setId(com.finogeeks.lib.applet.R.id.fin_applet_player_window);
        frameLayout.addView(playerWindow2, new FrameLayout.LayoutParams(-1, -1));
        return playerWindow2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    private final void startFullscreen(Host host, final int pageId, final String playerId, int fullscreenOrientation) {
        boolean z;
        PlayerWindow playerWindowObtainPlayerWindow = obtainPlayerWindow(host);
        if (playerWindowObtainPlayerWindow.h()) {
            return;
        }
        SparseArray<VideoPlayerContainer> sparseArray = vpcMap;
        VideoPlayerContainer videoPlayerContainer = sparseArray.get(pageId);
        if (videoPlayerContainer != null) {
            videoPlayerContainer.a(pageId, playerId);
        }
        VideoPlayer videoPlayerA = sparseArray.get(pageId).getVideoPlayerManager().a(playerId);
        if (videoPlayerA != null) {
            final FragmentActivity f0 = host.getL();
            VideoPlayerService e = videoPlayerA.getE();
            if (!playerWindowObtainPlayerWindow.h()) {
                notFullscreenOrientation = f0.getRequestedOrientation();
                FrameLayout frameLayout = (FrameLayout) f0.findViewById(R.id.content);
                if (frameLayout == null || frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
                    Resources resources = f0.getResources();
                    Intrinsics.checkExpressionValueIsNotNull(resources, "activity.resources");
                    if (resources.getConfiguration().orientation == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (frameLayout.getHeight() >= frameLayout.getWidth()) {
                    z = true;
                } else {
                    z = false;
                }
                notFullscreenIsVertical = z;
                ViewGroup.LayoutParams layoutParams = videoPlayerA.getLayoutParams();
                if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                    layoutParams = null;
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                inlineLayoutSnapshot = new InlineLayoutSnapshot(frameLayout != null ? frameLayout.getWidth() : 0, frameLayout != null ? frameLayout.getHeight() : 0, videoPlayerA.getWidth(), videoPlayerA.getHeight(), layoutParams2 != null ? layoutParams2.leftMargin : 0, layoutParams2 != null ? layoutParams2.topMargin : 0);
            }
            final FullscreenSession fullscreenSessionCreateFullscreenSession = createFullscreenSession(pageId, playerId, videoPlayerA.getR().isSameLayer(), FullscreenSession.Target.ENTER_FULLSCREEN, FullscreenSession.Phase.ENTER_PREPARING);
            if (e == null) {
                Intrinsics.throwNpe();
            }
            final VideoPlayer videoPlayerA2 = playerWindowObtainPlayerWindow.a(e, fullscreenSessionCreateFullscreenSession.getId());
            videoPlayerA.r();
            isFullscreenMode = true;
            f0.setRequestedOrientation(fullscreenOrientation);
            updateFullscreenSessionPhase(fullscreenSessionCreateFullscreenSession.getId(), pageId, playerId, FullscreenSession.Phase.ENTER_WAITING_LAYOUT);
            final Page pageR = host.r();
            if (pageR != null && (pageR instanceof b)) {
                pageR.post(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.server.PlayerWindowManager$startFullscreen$1$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((b) pageR).a(true, true);
                    }
                });
            }
            j.a(fullscreenStateCallbacks, new Function1<OnFullscreenStateCallback, Unit>() { // from class: com.finogeeks.lib.applet.media.video.server.PlayerWindowManager.startFullscreen.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(OnFullscreenStateCallback onFullscreenStateCallback) {
                    invoke2(onFullscreenStateCallback);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(OnFullscreenStateCallback it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    it.onFullscreenStateChanged(pageId, videoPlayerA2, playerId, true, f0.getRequestedOrientation(), fullscreenSessionCreateFullscreenSession.getId());
                }
            });
        }
    }

    static /* synthetic */ void startFullscreen$default(PlayerWindowManager playerWindowManager, Host host, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = 1;
        }
        playerWindowManager.startFullscreen(host, i, str, i2);
    }

    public static /* synthetic */ void startFullscreenMode$default(PlayerWindowManager playerWindowManager, Host host, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = 1;
        }
        playerWindowManager.startFullscreenMode(host, i, str, i2);
    }

    private final void stopFullScreen(Host host) {
        PlayerWindow playerWindowObtainPlayerWindow = obtainPlayerWindow(host);
        if (playerWindowObtainPlayerWindow.h()) {
            isFullscreenMode = false;
            VideoPlayerService videoPlayerServiceD = playerWindowObtainPlayerWindow.d();
            if (videoPlayerServiceD != null) {
                final int iK = videoPlayerServiceD.getB();
                final String videoPlayerId = videoPlayerServiceD.getC().getVideoPlayerId();
                final VideoPlayer videoPlayerA = vpcMap.get(iK).getVideoPlayerManager().a(videoPlayerId);
                if (videoPlayerA != null) {
                    final FullscreenSession fullscreenSessionCreateFullscreenSession = createFullscreenSession(iK, videoPlayerId, videoPlayerA.getR().isSameLayer(), FullscreenSession.Target.EXIT_FULLSCREEN, FullscreenSession.Phase.EXIT_PREPARING);
                    host.getL().setRequestedOrientation(notFullscreenOrientation);
                    videoPlayerA.a(videoPlayerServiceD, fullscreenSessionCreateFullscreenSession.getId());
                    videoPlayerA.j();
                    updateFullscreenSessionPhase(fullscreenSessionCreateFullscreenSession.getId(), iK, videoPlayerId, FullscreenSession.Phase.EXIT_WAITING_LAYOUT);
                    j.a(fullscreenStateCallbacks, new Function1<OnFullscreenStateCallback, Unit>() { // from class: com.finogeeks.lib.applet.media.video.server.PlayerWindowManager.stopFullScreen.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(OnFullscreenStateCallback onFullscreenStateCallback) {
                            invoke2(onFullscreenStateCallback);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(OnFullscreenStateCallback it) {
                            Intrinsics.checkParameterIsNotNull(it, "it");
                            it.onFullscreenStateChanged(iK, videoPlayerA, videoPlayerId, false, PlayerWindowManager.access$getNotFullscreenOrientation$p(PlayerWindowManager.INSTANCE), fullscreenSessionCreateFullscreenSession.getId());
                        }
                    });
                    final Page pageR = host.r();
                    if (pageR == null || !(pageR instanceof b)) {
                        return;
                    }
                    if (pageR.getPageCore().getV()) {
                        pageR.getPageCore().setVideoEmbeddedFullScreen(false);
                        b bVar = (b) pageR;
                        bVar.D();
                        bVar.C();
                        if (host instanceof AppHost) {
                            AdaptiveManager.b.a(((AppHost) host).getL()).c();
                        }
                    }
                    pageR.post(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.server.PlayerWindowManager$stopFullScreen$2$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((b) pageR).a(false, false);
                        }
                    });
                }
            }
        }
    }

    public final void closeAllPipMode(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        closeVideoPipMode(host);
        closeLivePlayerPipMode(host);
        closeLivePusherPipMode(host);
    }

    public final void closeLivePlayerPipMode(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        if (livePlayerInPipMode != null) {
            INSTANCE.obtainPlayerWindow(host).a();
        }
        livePlayerInPipMode = null;
    }

    public final void closeLivePusherPipMode(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        if (livePusherInPipMode != null) {
            INSTANCE.obtainPlayerWindow(host).b();
        }
        livePusherInPipMode = null;
    }

    public final void closeVideoPipMode(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        if (videoPlayerInPipMode != null) {
            INSTANCE.obtainPlayerWindow(host).c();
        }
        videoPlayerInPipMode = null;
    }

    public final FullscreenSession getCurrentFullscreenSession(int pageId, String playerId) {
        Intrinsics.checkParameterIsNotNull(playerId, "playerId");
        FullscreenSession fullscreenSession = currentFullscreenSession;
        if (fullscreenSession != null && fullscreenSession.getPageId() == pageId && Intrinsics.areEqual(fullscreenSession.getPlayerId(), playerId)) {
            return fullscreenSession;
        }
        return null;
    }

    public final Long getCurrentFullscreenSessionId(int pageId, String playerId) {
        Intrinsics.checkParameterIsNotNull(playerId, "playerId");
        FullscreenSession currentFullscreenSession2 = getCurrentFullscreenSession(pageId, playerId);
        if (currentFullscreenSession2 != null) {
            return Long.valueOf(currentFullscreenSession2.getId());
        }
        return null;
    }

    public final InlineLayoutSnapshot getInlineLayoutSnapshot() {
        return inlineLayoutSnapshot;
    }

    public final c getLivePlayerInPipMode() {
        return livePlayerInPipMode;
    }

    public final d getLivePusherInPipMode() {
        return livePusherInPipMode;
    }

    public final String getPipMode() {
        return pipMode;
    }

    public final com.finogeeks.lib.applet.h.video.player.pip.c getVideoPlayerInPipMode() {
        return videoPlayerInPipMode;
    }

    public final boolean isExpectedInlineContentLayout(int width, int height, int tolerancePx) {
        if (width <= 0 || height <= 0) {
            return false;
        }
        InlineLayoutSnapshot inlineLayoutSnapshot2 = inlineLayoutSnapshot;
        if (inlineLayoutSnapshot2 != null) {
            return Math.abs(width - inlineLayoutSnapshot2.getContentWidth()) <= tolerancePx && Math.abs(height - inlineLayoutSnapshot2.getContentHeight()) <= tolerancePx;
        }
        return (height >= width) == notFullscreenIsVertical;
    }

    public final boolean isExpectedInlineVertical() {
        return notFullscreenIsVertical;
    }

    public final boolean isFullscreenSessionValid(Long sessionId, int pageId, String playerId) {
        FullscreenSession fullscreenSession;
        Intrinsics.checkParameterIsNotNull(playerId, "playerId");
        return sessionId != null && (fullscreenSession = currentFullscreenSession) != null && fullscreenSession.getId() == sessionId.longValue() && fullscreenSession.getPageId() == pageId && Intrinsics.areEqual(fullscreenSession.getPlayerId(), playerId);
    }

    public final boolean isInFullscreenMode() {
        return isFullscreenMode;
    }

    public final boolean isInPipMode(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        return isVideoInPipMode(host) || isLivePlayerInPipMode(host) || isLivePusherInPipMode(host);
    }

    public final boolean isLaunchPipPage(PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        com.finogeeks.lib.applet.h.video.player.pip.c cVar = videoPlayerInPipMode;
        if (Intrinsics.areEqual(cVar != null ? cVar.c() : null, pageCore)) {
            return true;
        }
        c cVar2 = livePlayerInPipMode;
        if (Intrinsics.areEqual(cVar2 != null ? cVar2.g() : null, pageCore)) {
            return true;
        }
        d dVar = livePusherInPipMode;
        return Intrinsics.areEqual(dVar != null ? dVar.g() : null, pageCore);
    }

    public final boolean isLivePlayerInPipMode(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        return obtainPlayerWindow(host).j();
    }

    public final boolean isLivePusherInPipMode(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        return obtainPlayerWindow(host).k();
    }

    public final boolean isNearInlinePlayerLayout(int width, int height, int left, int top, int tolerancePx) {
        InlineLayoutSnapshot inlineLayoutSnapshot2 = inlineLayoutSnapshot;
        return inlineLayoutSnapshot2 != null && Math.abs(width - inlineLayoutSnapshot2.getPlayerWidth()) <= tolerancePx && Math.abs(height - inlineLayoutSnapshot2.getPlayerHeight()) <= tolerancePx && Math.abs(left - inlineLayoutSnapshot2.getPlayerLeft()) <= tolerancePx && Math.abs(top - inlineLayoutSnapshot2.getPlayerTop()) <= tolerancePx;
    }

    public final boolean isPageNeedKeep(Page page) {
        Intrinsics.checkParameterIsNotNull(page, "page");
        com.finogeeks.lib.applet.h.video.player.pip.c cVar = videoPlayerInPipMode;
        if (!Intrinsics.areEqual(cVar != null ? cVar.c() : null, page.getPageCore())) {
            c cVar2 = livePlayerInPipMode;
            if (!Intrinsics.areEqual(cVar2 != null ? cVar2.g() : null, page.getPageCore())) {
                d dVar = livePusherInPipMode;
                if (!Intrinsics.areEqual(dVar != null ? dVar.g() : null, page.getPageCore())) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean isVideoInPipMode(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        return obtainPlayerWindow(host).l();
    }

    public final void liveComponentNotifyEnterOrLeave(Host host, String nativeViewId, boolean isStart) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", isStart ? "enter" : "leave");
        jSONObject.put("nativeViewId", nativeViewId);
        host.sendToServiceJSBridge("liveComponentPictureInPictureStatus", jSONObject.toString(), 0, null);
    }

    public final void pipViewScreenChange(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        if (videoPlayerInPipMode != null) {
            INSTANCE.obtainPlayerWindow(host).m();
        }
    }

    public final void registerOnFullscreenStateCallback(OnFullscreenStateCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        LinkedList<OnFullscreenStateCallback> linkedList = fullscreenStateCallbacks;
        if (linkedList.contains(callback)) {
            return;
        }
        linkedList.add(callback);
    }

    public final void registerVideoPlayerContainer(VideoPlayerContainer vpc) {
        Intrinsics.checkParameterIsNotNull(vpc, "vpc");
        vpcMap.put(vpc.getPageCoreId(), vpc);
    }

    public final void setLivePlayerInPipMode(c cVar) {
        livePlayerInPipMode = cVar;
    }

    public final void setLivePusherInPipMode(d dVar) {
        livePusherInPipMode = dVar;
    }

    public final void setPipMode(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        pipMode = str;
    }

    public final void setVideoPlayerInPipMode(com.finogeeks.lib.applet.h.video.player.pip.c cVar) {
        videoPlayerInPipMode = cVar;
    }

    public final void startFullscreenMode(Host host, int pageId, String playerId, int fullscreenOrientation) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(playerId, "playerId");
        FLog.i$default(TAG, "startFullscreenMode pageId = " + pageId + ", playerId = " + playerId, null, 4, null);
        startFullscreen(host, pageId, playerId, fullscreenOrientation);
    }

    public final void startLivePlayerPipMode(c livePlayerContext) throws JSONException {
        Intrinsics.checkParameterIsNotNull(livePlayerContext, "livePlayerContext");
        Host hostB = livePlayerContext.b();
        if (isLivePlayerInPipMode(hostB)) {
            return;
        }
        PlayerWindow playerWindowObtainPlayerWindow = obtainPlayerWindow(hostB);
        View viewE = livePlayerContext.e();
        if (viewE != null) {
            Point pointB = w.b(viewE, R.id.content);
            int i = pointB.x;
            Rect rect = new Rect(i, pointB.y, viewE.getWidth() + i, pointB.y + viewE.getHeight());
            liveComponentNotifyEnterOrLeave(livePlayerContext.b(), livePlayerContext.f(), true);
            playerWindowObtainPlayerWindow.a(livePlayerContext, rect);
            livePlayerInPipMode = livePlayerContext;
        }
    }

    public final void startLivePusherPipMode(d livePusherContext) {
        Intrinsics.checkParameterIsNotNull(livePusherContext, "livePusherContext");
        Host hostB = livePusherContext.b();
        if (isLivePusherInPipMode(hostB)) {
            return;
        }
        PlayerWindow playerWindowObtainPlayerWindow = obtainPlayerWindow(hostB);
        View viewE = livePusherContext.e();
        if (viewE != null) {
            Point pointB = w.b(viewE, R.id.content);
            int i = pointB.x;
            Rect rect = new Rect(i, pointB.y, viewE.getWidth() + i, pointB.y + viewE.getHeight());
            liveComponentNotifyEnterOrLeave(hostB, livePusherContext.f(), true);
            playerWindowObtainPlayerWindow.a(livePusherContext, rect);
            livePusherInPipMode = livePusherContext;
        }
    }

    public final void startVideoPipMode(com.finogeeks.lib.applet.h.video.player.pip.c videoPlayerContext) throws JSONException {
        Intrinsics.checkParameterIsNotNull(videoPlayerContext, "videoPlayerContext");
        Host hostA = videoPlayerContext.a();
        if (isVideoInPipMode(hostA)) {
            return;
        }
        PlayerWindow playerWindowObtainPlayerWindow = obtainPlayerWindow(hostA);
        VideoPlayer videoPlayerE = videoPlayerContext.e();
        if (videoPlayerE != null) {
            Point pointB = w.b(videoPlayerE, R.id.content);
            int i = pointB.x;
            Rect rect = new Rect(i, pointB.y, videoPlayerE.getWidth() + i, pointB.y + videoPlayerE.getHeight());
            videoNotifyEnterOrLeave(hostA, videoPlayerContext, true);
            playerWindowObtainPlayerWindow.a(videoPlayerContext, rect);
            VideoPlayerService e = videoPlayerContext.e().getE();
            if (e != null) {
                e.C();
            }
            videoPlayerInPipMode = videoPlayerContext;
        }
    }

    public final void stopFullscreenMode(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        FLog.i$default(TAG, "stopFullscreenMode", null, 4, null);
        stopFullScreen(host);
    }

    public final void stopLivePlayerPipMode(Host host) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        c cVar = livePlayerInPipMode;
        if (cVar != null) {
            if (!cVar.h()) {
                return;
            }
            PlayerWindowManager playerWindowManager = INSTANCE;
            playerWindowManager.obtainPlayerWindow(host).e();
            playerWindowManager.liveComponentNotifyEnterOrLeave(host, cVar.f(), false);
            c.a(cVar, false, 1, null);
        }
        livePlayerInPipMode = null;
    }

    public final void stopLivePusherPipMode(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        final d dVar = livePusherInPipMode;
        if (dVar != null) {
            if (!dVar.h()) {
                return;
            }
            PlayerWindowManager playerWindowManager = INSTANCE;
            playerWindowManager.obtainPlayerWindow(host).f();
            playerWindowManager.liveComponentNotifyEnterOrLeave(dVar.b(), dVar.f(), false);
            dVar.l();
            f1.a().postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.server.PlayerWindowManager$stopLivePusherPipMode$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    d.a(dVar, false, 1, null);
                }
            }, 800L);
        }
        livePusherInPipMode = null;
    }

    public final void stopVideoPipMode(Host host) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        com.finogeeks.lib.applet.h.video.player.pip.c cVar = videoPlayerInPipMode;
        if (cVar != null) {
            if (!cVar.f()) {
                return;
            }
            PlayerWindowManager playerWindowManager = INSTANCE;
            playerWindowManager.obtainPlayerWindow(host).g();
            playerWindowManager.videoNotifyEnterOrLeave(host, cVar, false);
        }
        videoPlayerInPipMode = null;
    }

    public final PlayerWindow takeControl(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        return obtainPlayerWindow(host);
    }

    public final void unregisterOnFullscreenStateCallback(OnFullscreenStateCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        LinkedList<OnFullscreenStateCallback> linkedList = fullscreenStateCallbacks;
        if (linkedList.contains(callback)) {
            linkedList.remove(callback);
        }
    }

    public final void unregisterVideoPlayerContainer(VideoPlayerContainer vpc) {
        Intrinsics.checkParameterIsNotNull(vpc, "vpc");
        vpcMap.remove(vpc.getPageCoreId());
    }

    public final void updateFullscreenSessionPhase(long sessionId, int pageId, String playerId, FullscreenSession.Phase phase) {
        Intrinsics.checkParameterIsNotNull(playerId, "playerId");
        Intrinsics.checkParameterIsNotNull(phase, "phase");
        if (isFullscreenSessionValid(Long.valueOf(sessionId), pageId, playerId)) {
            FullscreenSession fullscreenSession = currentFullscreenSession;
            currentFullscreenSession = fullscreenSession != null ? FullscreenSession.copy$default(fullscreenSession, 0L, 0, null, false, null, phase, 0L, 95, null) : null;
        }
    }

    public final void videoNotifyEnterOrLeave(Host host, com.finogeeks.lib.applet.h.video.player.pip.c videoPlayerContext, boolean z) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(videoPlayerContext, "videoPlayerContext");
        JSONObject jSONObject = new JSONObject();
        String str = z ? "enter" : "leave";
        jSONObject.put("type", str);
        host.sendToServiceJSBridge("pictureInPictureStatus_" + videoPlayerContext.d() + '_' + str, jSONObject.toString(), 0, null);
    }

    public final boolean isInFullscreenMode(int pageId, String playerId) {
        Intrinsics.checkParameterIsNotNull(playerId, "playerId");
        return isFullscreenMode;
    }
}
