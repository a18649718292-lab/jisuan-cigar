package com.finogeeks.lib.applet.h.video.player.manager;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOperation;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import com.finogeeks.lib.applet.media.p006video.p007player.p000enum.DecoderType;
import com.finogeeks.lib.applet.media.p006video.p007player.p000enum.OperateType;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoControlView;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayerService;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position;
import com.finogeeks.lib.applet.page.OnPageDisplayListener;
import com.finogeeks.lib.applet.page.PageCore;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.f.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoPlayerManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001EB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010\u001fJ\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020!¢\u0006\u0004\b$\u0010#J\u001d\u0010(\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020!¢\u0006\u0004\b*\u0010#J\u0015\u0010+\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020!2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R#\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020A0>8\u0006¢\u0006\f\n\u0004\bB\u0010@\u001a\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/manager/VideoPlayerManager;", "", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;", "options", "Landroid/view/ViewGroup;", "parent", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "addVideoPlayer", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;Landroid/view/ViewGroup;)Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "", "Lcom/finogeeks/lib/applet/media/video/player/enum/DecoderType;", "getSupportedDecoders", "()Ljava/util/List;", "requestedType", "getValidDecoderType", "(Lcom/finogeeks/lib/applet/media/video/player/enum/DecoderType;)Lcom/finogeeks/lib/applet/media/video/player/enum/DecoderType;", "", "videoPlayerId", "getVideoPlayer", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "params", "", "insertVideoPlayer", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;Landroid/view/ViewGroup;)Z", "isExoPlayerAvailable", "()Z", "isIJKPlayerAvailable", "", "onPagePause", "()V", "onPageResume", "playerId", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOperation;", "operation", "operateVideoPlayer", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOperation;)Z", "releaseAll", "removeVideoPlayer", "(Ljava/lang/String;)Z", "Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;", "videoPlayerContext", "setPictureInPLaunchListener", "(Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;)V", "updateVideoPlayer", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;)Z", "defaultDecoderType", "Lcom/finogeeks/lib/applet/media/video/player/enum/DecoderType;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "Lcom/finogeeks/lib/applet/page/PageCore;", "getPageCore", "()Lcom/finogeeks/lib/applet/page/PageCore;", "", "pageId", "I", "", "playerMap", "Ljava/util/Map;", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;", "playerServiceMap", "getPlayerServiceMap", "()Ljava/util/Map;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VideoPlayerManager {
    private final int a;
    private final Gson b;
    private final Map<String, VideoPlayer> c;
    private final Map<String, VideoPlayerService> d;
    private DecoderType e;
    private final PageCore f;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.f.a$a */
    /* JADX INFO: compiled from: VideoPlayerManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.f.a$b */
    /* JADX INFO: compiled from: VideoPlayerManager.kt */
    public static final class b implements OnPageDisplayListener {
        final /* synthetic */ com.finogeeks.lib.applet.h.video.player.pip.c a;
        final /* synthetic */ PageCore b;

        b(com.finogeeks.lib.applet.h.video.player.pip.c cVar, PageCore pageCore) {
            this.a = cVar;
            this.b = pageCore;
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void a(String closeType) {
            Intrinsics.checkParameterIsNotNull(closeType, "closeType");
            OnPageDisplayListener.a.a(this, closeType);
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void b(String openType) {
            Intrinsics.checkParameterIsNotNull(openType, "openType");
            FLog.d$default("videoPlayerManager-PIP", "onShow : " + openType, null, 4, null);
            if (Intrinsics.areEqual(PlayerWindowManager.INSTANCE.getVideoPlayerInPipMode(), this.a)) {
                this.a.j();
            }
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void c() {
            OnPageDisplayListener.a.a(this);
            PlayerOptions playerOptionsB = this.a.b();
            if (Intrinsics.areEqual((Object) (playerOptionsB != null ? Boolean.valueOf(playerOptionsB.isPopMode()) : null), (Object) true) && this.a.h()) {
                this.b.getG0().setKeepPage(true);
                f b = this.b.getE0().getB();
                if (b != null) {
                    b.a(this.b.getG0());
                }
                PlayerWindowManager.INSTANCE.setPipMode(PlayerWindowManager.PIP_MODE_MIN);
            }
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void a() {
            OnPageDisplayListener.a.b(this);
            FLog.d$default("videoPlayerManager-PIP", "onPop", null, 4, null);
            PlayerOptions playerOptionsB = this.a.b();
            if (Intrinsics.areEqual((Object) (playerOptionsB != null ? Boolean.valueOf(playerOptionsB.isPopMode()) : null), (Object) true)) {
                this.a.i();
            }
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void b() {
            OnPageDisplayListener.a.c(this);
            FLog.d$default("videoPlayerManager-PIP", "onPush", null, 4, null);
            PlayerOptions playerOptionsB = this.a.b();
            if (Intrinsics.areEqual((Object) (playerOptionsB != null ? Boolean.valueOf(playerOptionsB.isPushMode()) : null), (Object) true)) {
                if (this.a.g()) {
                    PlayerWindowManager.INSTANCE.setPipMode(PlayerWindowManager.PIP_MODE_MIN);
                }
                this.a.i();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.f.a$c */
    /* JADX INFO: compiled from: VideoPlayerManager.kt */
    static final class c extends Lambda implements Function1<String, Set<? extends String>> {
        public static final c b = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke(String jsonString) {
            Intrinsics.checkParameterIsNotNull(jsonString, "jsonString");
            try {
                JSONObject jSONObject = new JSONObject(jsonString);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkExpressionValueIsNotNull(next, "iterator.next()");
                    linkedHashSet.add(next);
                }
                return linkedHashSet;
            } catch (Exception e) {
                FLog.e("videoPlayerManager", "getTopLevelKeys error: " + e.getMessage(), e);
                return SetsKt.emptySet();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.f.a$d */
    /* JADX INFO: compiled from: VideoPlayerManager.kt */
    static final class d extends Lambda implements Function2<String, Object, Unit> {
        final /* synthetic */ VideoPlayerService b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(VideoPlayerService videoPlayerService) {
            super(2);
            this.b = videoPlayerService;
        }

        public final void a(String name, Object obj) throws JSONException {
            Intrinsics.checkParameterIsNotNull(name, "name");
            FLog.i$default("videoPlayerManager", "------updateVideoPlayer change params name = " + name + ", value = " + obj, null, 4, null);
            this.b.a(name, obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Object obj) throws JSONException {
            a(str, obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.f.a$e */
    /* JADX INFO: compiled from: VideoPlayerManager.kt */
    static final class e extends Lambda implements Function2<Integer, PlayerOptions, Unit> {
        final /* synthetic */ List b;
        final /* synthetic */ VideoPlayerService c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(List list, VideoPlayerService videoPlayerService) {
            super(2);
            this.b = list;
            this.c = videoPlayerService;
        }

        public final void a(int i, PlayerOptions optionsAfterMerge) throws JSONException {
            VideoControlView g;
            Intrinsics.checkParameterIsNotNull(optionsAfterMerge, "optionsAfterMerge");
            FLog.i$default("videoPlayerManager", "updateVideoPlayer mergeOptions = " + optionsAfterMerge, null, 4, null);
            if (this.b.contains("src") && this.b.contains("initialTime")) {
                this.c.E();
            }
            VideoPlayer e = this.c.getE();
            if (e != null) {
                e.setPlayerOption(this.c.m());
            }
            VideoPlayer e2 = this.c.getE();
            if (e2 == null || (g = e2.getG()) == null) {
                return;
            }
            g.c();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, PlayerOptions playerOptions) throws JSONException {
            a(num.intValue(), playerOptions);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public VideoPlayerManager(PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        this.f = pageCore;
        this.a = pageCore.getPageCoreId();
        this.b = new Gson();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = DecoderType.MEDIA_PLAYER;
    }

    private final List<DecoderType> e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DecoderType.MEDIA_PLAYER);
        if (f()) {
            arrayList.add(DecoderType.EXO_PLAYER);
        }
        if (g()) {
            arrayList.add(DecoderType.IJK_PLAYER);
        }
        return arrayList;
    }

    private final boolean f() {
        String[] strArr = {"com.finogeeks.finclip.plugins.media.player.ijk.ExoMedia", "com.google.android.exoplayer2.ExoPlayer"};
        for (int i = 0; i < 2; i++) {
            try {
                Class.forName(strArr[i]);
            } catch (ClassNotFoundException unused) {
                return false;
            }
        }
        return true;
    }

    private final boolean g() {
        String[] strArr = {"com.finogeeks.finclip.plugins.media.player.ijk.IjkMedia", "tv.danmaku.ijk.media.player.IjkMediaPlayer"};
        for (int i = 0; i < 2; i++) {
            try {
                Class.forName(strArr[i]);
            } catch (ClassNotFoundException unused) {
                return false;
            }
        }
        return true;
    }

    public final Map<String, VideoPlayerService> a() {
        return this.d;
    }

    public final boolean b(String params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        FLog.i$default("videoPlayerManager", "deleteVideoPlayer params = " + params, null, 4, null);
        JSONObject jSONObjectB = q.b(params);
        String strOptString = jSONObjectB != null ? jSONObjectB.optString("videoPlayerId") : null;
        VideoPlayer videoPlayer = this.c.get(strOptString);
        if (videoPlayer == null) {
            return false;
        }
        videoPlayer.n();
        Map<String, VideoPlayer> map = this.c;
        if (map == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
        }
        TypeIntrinsics.asMutableMap(map).remove(strOptString);
        VideoPlayerService videoPlayerService = this.d.get(strOptString);
        if (videoPlayerService == null) {
            return false;
        }
        videoPlayerService.G();
        Map<String, VideoPlayerService> map2 = this.d;
        if (map2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
        }
        TypeIntrinsics.asMutableMap(map2).remove(strOptString);
        return true;
    }

    public final void c() {
        Iterator<T> it = this.d.values().iterator();
        while (it.hasNext()) {
            ((VideoPlayerService) it.next()).y();
        }
    }

    public final void d() {
        FLog.i$default("videoPlayerManager", "releaseAll - releasing " + this.c.size() + " video players", null, 4, null);
        Iterator<T> it = this.d.values().iterator();
        while (it.hasNext()) {
            try {
                ((VideoPlayerService) it.next()).G();
            } catch (Exception e2) {
                FLog.e("videoPlayerManager", "Error releasing videoPlayerService", e2);
            }
        }
        this.d.clear();
        Iterator<T> it2 = this.c.values().iterator();
        while (it2.hasNext()) {
            try {
                ((VideoPlayer) it2.next()).n();
            } catch (Exception e3) {
                FLog.e("videoPlayerManager", "Error releasing video player", e3);
            }
        }
        this.c.clear();
    }

    private final DecoderType a(DecoderType decoderType) {
        return e().contains(decoderType) ? decoderType : this.e;
    }

    public final boolean a(Host host, String params, ViewGroup parent) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        FLog.i$default("videoPlayerManager", "insertVideoPlayer params = " + params, null, 4, null);
        try {
            PlayerOptions playerOptionsFromJson = PlayerOptions.INSTANCE.fromJson(host, params, this.b);
            playerOptionsFromJson.setDecoderType(DecoderType.MEDIA_PLAYER);
            String videoDecoderType = host.getFinAppConfig().getVideoDecoderType();
            if (u.b((CharSequence) videoDecoderType)) {
                try {
                    playerOptionsFromJson.setDecoderType(a(DecoderType.valueOf(videoDecoderType)));
                    FLog.d$default("videoPlayerManager", "Using decoder type from FinAppConfig: " + videoDecoderType, null, 4, null);
                } catch (IllegalArgumentException unused) {
                    FLog.w$default("videoPlayerManager", "Invalid decoder type: " + videoDecoderType + ", using default", null, 4, null);
                }
            }
            VideoPlayerService videoPlayerService = this.d.get(playerOptionsFromJson.getVideoPlayerId());
            if (videoPlayerService == null) {
                videoPlayerService = new VideoPlayerService(host, this.a, playerOptionsFromJson);
                this.d.put(playerOptionsFromJson.getVideoPlayerId(), videoPlayerService);
            }
            PlayerWindowManager.INSTANCE.takeControl(host);
            VideoPlayer videoPlayerA = a(host, playerOptionsFromJson, parent);
            if (videoPlayerA == null) {
                return false;
            }
            videoPlayerA.a(videoPlayerService);
            videoPlayerService.b(videoPlayerA);
            videoPlayerA.q();
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public final void b() {
        com.finogeeks.lib.applet.h.video.player.pip.c d2;
        for (VideoPlayerService videoPlayerService : this.d.values()) {
            VideoPlayer e2 = videoPlayerService.getE();
            if (e2 != null && (d2 = e2.getD()) != null) {
                d2.a(videoPlayerService.v());
            }
            videoPlayerService.x();
        }
    }

    private final VideoPlayer a(Host host, PlayerOptions playerOptions, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        VideoPlayer videoPlayer = this.c.get(playerOptions.getVideoPlayerId());
        if (videoPlayer != null) {
            return videoPlayer;
        }
        VideoPlayer videoPlayer2 = new VideoPlayer(host, playerOptions);
        videoPlayer2.setTag(playerOptions.getVideoPlayerId());
        if (playerOptions.getPosition() == null) {
            FLog.w$default("videoPlayerManager", "Position is null!", null, 4, null);
        }
        Position position = playerOptions.getPosition();
        float fFloatValue = s.a(position != null ? position.getWidth() : null).floatValue();
        Position position2 = playerOptions.getPosition();
        float fFloatValue2 = s.a(position2 != null ? position2.getHeight() : null).floatValue();
        Position position3 = playerOptions.getPosition();
        float fFloatValue3 = s.a(position3 != null ? position3.getLeft() : null).floatValue();
        Position position4 = playerOptions.getPosition();
        float fFloatValue4 = s.a(position4 != null ? position4.getTop() : null).floatValue();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        int iA = m.a(context, fFloatValue);
        int iA2 = m.a(context, fFloatValue2);
        int iA3 = m.a(context, fFloatValue3);
        int iA4 = m.a(context, fFloatValue4);
        if (iA == 0 || iA2 == 0) {
            FLog.w$default("videoPlayerManager", "WARNING: VideoPlayer width or height is 0! width=" + iA + ", height=" + iA2, null, 4, null);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA2);
        layoutParams.leftMargin = iA3;
        layoutParams.topMargin = iA4;
        viewGroup.addView(videoPlayer2, layoutParams);
        com.finogeeks.lib.applet.h.video.player.pip.c cVar = new com.finogeeks.lib.applet.h.video.player.pip.c(host, videoPlayer2, this.f);
        videoPlayer2.setVideoPlayerContext(cVar);
        a(cVar);
        this.c.put(playerOptions.getVideoPlayerId(), videoPlayer2);
        return videoPlayer2;
    }

    public final boolean a(Host host, String params) throws IllegalAccessException {
        VideoPlayer e2;
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(params, "params");
        FLog.i$default("videoPlayerManager", "updateVideoPlayer params = " + params, null, 4, null);
        try {
            PlayerOptions playerOptionsFromJson = PlayerOptions.INSTANCE.fromJson(host, params, this.b);
            FLog.i$default("videoPlayerManager", "---updateVideoPlayer updateOptions = " + playerOptionsFromJson, null, 4, null);
            Set<String> setInvoke = c.b.invoke(params);
            ArrayList arrayList = new ArrayList();
            for (Object obj : setInvoke) {
                String str = (String) obj;
                if ((!Intrinsics.areEqual(str, "danmuBtn")) && (true ^ Intrinsics.areEqual(str, "enableDanmu"))) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            FLog.i$default("videoPlayerManager", "---updateVideoPlayer patchKeys = " + mutableList, null, 4, null);
            if (mutableList.isEmpty()) {
                FLog.w$default("videoPlayerManager", "updateVideoPlayer params is empty", null, 4, null);
                return true;
            }
            VideoPlayerService videoPlayerService = this.d.get(playerOptionsFromJson.getVideoPlayerId());
            if (videoPlayerService == null) {
                return false;
            }
            if (mutableList.contains("position") && (e2 = videoPlayerService.getE()) != null && e2.a(playerOptionsFromJson.getPosition())) {
                mutableList.remove("position");
                if (mutableList.isEmpty()) {
                    return true;
                }
            }
            videoPlayerService.m().mergeOptions(playerOptionsFromJson, CollectionsKt.toList(mutableList), new d(videoPlayerService), new e(mutableList, videoPlayerService));
            return true;
        } catch (Exception e3) {
            FLog.e("videoPlayerManager", "updateVideoPlayer error: " + e3.getMessage(), e3);
            return false;
        }
    }

    public final boolean a(String playerId, PlayerOperation operation) {
        Intrinsics.checkParameterIsNotNull(playerId, "playerId");
        Intrinsics.checkParameterIsNotNull(operation, "operation");
        FLog.i$default("videoPlayerManager", "operateVideoPlayer operation = " + operation, null, 4, null);
        VideoPlayerService videoPlayerService = this.d.get(playerId);
        if (videoPlayerService == null) {
            return false;
        }
        String type = operation.getType();
        if (Intrinsics.areEqual(type, OperateType.PLAY.getValue())) {
            videoPlayerService.D();
            return true;
        }
        if (Intrinsics.areEqual(type, OperateType.PAUSE.getValue())) {
            videoPlayerService.B();
            return true;
        }
        if (Intrinsics.areEqual(type, OperateType.STOP.getValue())) {
            videoPlayerService.O();
            return true;
        }
        if (Intrinsics.areEqual(type, OperateType.SEEK.getValue())) {
            videoPlayerService.a(operation.getPosition());
            return true;
        }
        if (Intrinsics.areEqual(type, OperateType.SEND_DANMU.getValue())) {
            videoPlayerService.a(operation.getText(), operation.getColor());
            return true;
        }
        if (Intrinsics.areEqual(type, OperateType.PLAYBACK_RATE.getValue())) {
            videoPlayerService.a(operation.getRate());
            return true;
        }
        if (Intrinsics.areEqual(type, OperateType.REQUEST_FULL_SCREEN.getValue())) {
            videoPlayerService.a(operation.getDirection());
            return true;
        }
        if (Intrinsics.areEqual(type, OperateType.EXIT_FULL_SCREEN.getValue())) {
            videoPlayerService.c();
            return true;
        }
        if (Intrinsics.areEqual(type, OperateType.EXIT_PICTURE_IN_PICTURE.getValue())) {
            return true;
        }
        if (Intrinsics.areEqual(type, OperateType.REQUEST_BACKGROUND_PLAYBACK.getValue())) {
            videoPlayerService.L();
            return true;
        }
        if (!Intrinsics.areEqual(type, OperateType.EXIT_BACKGROUND_PLAYBACK.getValue())) {
            return true;
        }
        videoPlayerService.N();
        return true;
    }

    public final VideoPlayer a(String videoPlayerId) {
        Intrinsics.checkParameterIsNotNull(videoPlayerId, "videoPlayerId");
        return this.c.get(videoPlayerId);
    }

    private final void a(com.finogeeks.lib.applet.h.video.player.pip.c cVar) {
        FLog.d$default("videoPlayerManager-PIP", "setPictureInPLaunchListener", null, 4, null);
        PageCore pageCoreC = cVar.c();
        if (pageCoreC != null) {
            pageCoreC.a(new b(cVar, pageCoreC));
        }
    }
}
