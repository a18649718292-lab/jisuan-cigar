package com.finogeeks.lib.applet.page.n.i.embed;

import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.embed.EmbeddedManager;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoEmbeddedClientsManagerV2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019R7\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00140\u001aj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0014`\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsManagerV2;", "", "<init>", "()V", "Lcom/finogeeks/lib/applet/page/components/embed/EmbeddedManager;", "embeddedManager", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "", "", "params", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "widget", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoControllerEmbeddedClientV2;", "createVideoControllerEmbeddedClient", "(Lcom/finogeeks/lib/applet/page/components/embed/EmbeddedManager;Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)Lcom/finogeeks/lib/applet/page/components/video/embed/VideoControllerEmbeddedClientV2;", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoPlayerEmbeddedClientV2;", "createVideoPlayerEmbeddedClient", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)Lcom/finogeeks/lib/applet/page/components/video/embed/VideoPlayerEmbeddedClientV2;", "videoPlayerId", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsV2;", "getVideoEmbeddedClients", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsV2;", "", "removeVideoEmbeddedClient", "(Ljava/lang/String;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "clientsMap$delegate", "Lkotlin/Lazy;", "getClientsMap", "()Ljava/util/HashMap;", "clientsMap", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VideoEmbeddedClientsManagerV2 {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VideoEmbeddedClientsManagerV2.class), "clientsMap", "getClientsMap()Ljava/util/HashMap;"))};
    private final Lazy a = LazyKt.lazy(b.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.e$a */
    /* JADX INFO: compiled from: VideoEmbeddedClientsManagerV2.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.e$b */
    /* JADX INFO: compiled from: VideoEmbeddedClientsManagerV2.kt */
    static final class b extends Lambda implements Function0<HashMap<String, VideoEmbeddedClientsV2>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, VideoEmbeddedClientsV2> invoke() {
            return new HashMap<>();
        }
    }

    static {
        new a(null);
    }

    private final HashMap<String, VideoEmbeddedClientsV2> a() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (HashMap) lazy.getValue();
    }

    public final VideoPlayerEmbeddedClientV2 a(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        String str = params.get("video-player-id");
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        VideoEmbeddedClientsV2 videoEmbeddedClientsV2 = a().get(str);
        if (videoEmbeddedClientsV2 == null) {
            videoEmbeddedClientsV2 = new VideoEmbeddedClientsV2();
            a().put(str, videoEmbeddedClientsV2);
        }
        VideoPlayerEmbeddedClientV2 videoPlayerEmbeddedClientV2 = new VideoPlayerEmbeddedClientV2(pageCore, params, widget, videoEmbeddedClientsV2);
        videoEmbeddedClientsV2.a(videoPlayerEmbeddedClientV2);
        FLog.d$default("VideoEmbeddedClientsManager", "createVideoPlayerEmbeddedClient " + a(), null, 4, null);
        return videoPlayerEmbeddedClientV2;
    }

    public final void b(String videoPlayerId) {
        Intrinsics.checkParameterIsNotNull(videoPlayerId, "videoPlayerId");
        a().remove(videoPlayerId);
    }

    public final VideoControllerEmbeddedClientV2 a(EmbeddedManager embeddedManager, PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        Intrinsics.checkParameterIsNotNull(embeddedManager, "embeddedManager");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        String str = params.get("video-player-id");
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        VideoEmbeddedClientsV2 videoEmbeddedClientsV2 = a().get(str);
        if (videoEmbeddedClientsV2 == null) {
            videoEmbeddedClientsV2 = new VideoEmbeddedClientsV2();
            a().put(str, videoEmbeddedClientsV2);
        }
        VideoControllerEmbeddedClientV2 videoControllerEmbeddedClientV2 = new VideoControllerEmbeddedClientV2(pageCore, params, widget, videoEmbeddedClientsV2);
        videoEmbeddedClientsV2.a(videoControllerEmbeddedClientV2);
        FLog.d$default("VideoEmbeddedClientsManager", "createVideoControllerEmbeddedClient " + a(), null, 4, null);
        return videoControllerEmbeddedClientV2;
    }

    public final VideoEmbeddedClientsV2 a(String videoPlayerId) {
        Intrinsics.checkParameterIsNotNull(videoPlayerId, "videoPlayerId");
        return a().get(videoPlayerId);
    }
}
