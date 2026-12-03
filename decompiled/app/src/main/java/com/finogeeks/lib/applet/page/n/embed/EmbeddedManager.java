package com.finogeeks.lib.applet.page.n.embed;

import android.content.SharedPreferences;
import android.view.Surface;
import android.view.View;
import com.finogeeks.lib.applet.canvas.embed.CanvasEmbedClient;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.XComponentEmbeddedClient;
import com.finogeeks.lib.applet.p009page.view.webview.h;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.camera1.CameraEmbeddedClient;
import com.finogeeks.lib.applet.page.n.i.embed.LivePlayerEmbeddedClientsManager;
import com.finogeeks.lib.applet.page.n.i.embed.LivePusherEmbeddedClient;
import com.finogeeks.lib.applet.page.n.i.embed.VideoEmbeddedClientsManagerV2;
import com.finogeeks.lib.applet.page.n.map.embed.MapControllerEmbeddedClient;
import com.finogeeks.lib.applet.page.n.map.embed.MapEmbeddedClient;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidgetClient;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidgetClientFactory;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: EmbeddedManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0013R\u0016\u0010\u001b\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R7\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0#j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e`$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/embed/EmbeddedManager;", "", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;)V", "", "checkEmbeddedWidgetEnable", "()V", "", "", "getRegisterEmbeddedWidgetTags", "()[Ljava/lang/String;", "key", "Landroid/view/Surface;", "getSurface", "(Ljava/lang/String;)Landroid/view/Surface;", "", "isCanvasEmbedSupported", "()Z", "registerEmbeddedWidget", "surface", "setSurface", "(Ljava/lang/String;Landroid/view/Surface;)V", "<set-?>", "isEmbedCameraWorking", "Z", "isEmbeddedWidgetsRegistered", "Lcom/finogeeks/lib/applet/page/components/video/embed/LivePlayerEmbeddedClientsManager;", "livePlayerEmbeddedClientsManager$delegate", "Lkotlin/Lazy;", "getLivePlayerEmbeddedClientsManager", "()Lcom/finogeeks/lib/applet/page/components/video/embed/LivePlayerEmbeddedClientsManager;", "livePlayerEmbeddedClientsManager", "Lcom/finogeeks/lib/applet/page/PageCore;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "surfaceMap$delegate", "getSurfaceMap", "()Ljava/util/HashMap;", "surfaceMap", "Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsManagerV2;", "videoEmbeddedClientsManager$delegate", "getVideoEmbeddedClientsManager", "()Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsManagerV2;", "videoEmbeddedClientsManager", "Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "getWebView", "()Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "webView", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class EmbeddedManager {
    private static boolean g;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private boolean d;
    private final PageCore e;
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(EmbeddedManager.class), "surfaceMap", "getSurfaceMap()Ljava/util/HashMap;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(EmbeddedManager.class), "videoEmbeddedClientsManager", "getVideoEmbeddedClientsManager()Lcom/finogeeks/lib/applet/page/components/video/embed/VideoEmbeddedClientsManagerV2;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(EmbeddedManager.class), "livePlayerEmbeddedClientsManager", "getLivePlayerEmbeddedClientsManager()Lcom/finogeeks/lib/applet/page/components/video/embed/LivePlayerEmbeddedClientsManager;"))};
    public static final b i = new b(null);
    private static final Lazy h = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.c$b */
    /* JADX INFO: compiled from: EmbeddedManager.kt */
    public static final class b {
        static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "embeddedComponents", "getEmbeddedComponents()[Ljava/lang/String;"))};

        private b() {
        }

        public final String a(String mapId) {
            Intrinsics.checkParameterIsNotNull(mapId, "mapId");
            return "map-controller-" + mapId;
        }

        public final String[] a() {
            Lazy lazy = EmbeddedManager.h;
            b bVar = EmbeddedManager.i;
            KProperty kProperty = a[0];
            return (String[]) lazy.getValue();
        }

        public final String b(String id) {
            Intrinsics.checkParameterIsNotNull(id, "id");
            return "onTongcengWidgetReady_" + id;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String b() {
            if (a().length == 0) {
                return null;
            }
            StringBuilder sb = new StringBuilder("{");
            boolean z = false;
            for (String str : a()) {
                if (!StringsKt.isBlank(str)) {
                    boolean z2 = (Intrinsics.areEqual(str, "map") ^ true) || com.finogeeks.lib.applet.page.n.map.b.b() || com.finogeeks.lib.applet.page.n.map.b.a();
                    if (z) {
                        sb.append(", " + str + ": " + z2);
                    } else {
                        sb.append(str + ": " + z2);
                    }
                    if (Intrinsics.areEqual(str, "map")) {
                        sb.append(", mapController: " + com.finogeeks.lib.applet.page.n.map.b.a());
                    }
                    z = true;
                }
            }
            sb.append("}");
            FLog.d$default("EmbeddedManager", "getIsSupportFinclipTongcengValue: " + ((Object) sb), null, 4, null);
            return sb.toString();
        }

        public final String a(h webView) {
            Intrinsics.checkParameterIsNotNull(webView, "webView");
            Host host = webView.b;
            if (com.finogeeks.lib.applet.page.n.embed.d.a.b.a(Boolean.valueOf(host.getFinAppConfig().isEnableHoleRender()), host.getC().isEnableHoleRender())) {
                return com.finogeeks.lib.applet.page.n.embed.d.a.b.a();
            }
            if (webView.isUseX5Core()) {
                return b();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.c$c */
    /* JADX INFO: compiled from: EmbeddedManager.kt */
    static final class c extends Lambda implements Function0<LivePlayerEmbeddedClientsManager> {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LivePlayerEmbeddedClientsManager invoke() {
            return new LivePlayerEmbeddedClientsManager();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.c$d */
    /* JADX INFO: compiled from: EmbeddedManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"com/finogeeks/lib/applet/page/components/embed/EmbeddedManager$registerEmbeddedWidget$1", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidgetClientFactory;", "createWidgetClient", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidgetClient;", "tag", "", "attributes", "", "widget", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "stopPusherPIP", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class d implements IEmbeddedWidgetClientFactory {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.c$d$a */
        /* JADX INFO: compiled from: EmbeddedManager.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                PlayerWindowManager.INSTANCE.closeLivePusherPipMode(EmbeddedManager.this.e.getE0());
            }
        }

        d() {
        }

        private final void a() {
            if (PlayerWindowManager.INSTANCE.getLivePusherInPipMode() != null) {
                try {
                    EmbeddedManager.this.e.getD0().runOnUiThread(new a());
                    Thread.sleep(800L);
                } catch (Exception e) {
                    FLog.d$default("EmbeddedManager", "createWidgetClient closeLivePusherPipMode error: " + e.getMessage(), null, 4, null);
                }
            }
        }

        public IEmbeddedWidgetClient createWidgetClient(String tag, Map<String, String> attributes, IEmbeddedWidget widget) {
            FLog.d$default("EmbeddedManager", "createWidgetClient " + tag + ", " + attributes + ", " + widget, null, 4, null);
            if (widget == null) {
                return null;
            }
            if (Intrinsics.areEqual(tag, "X-INPUT")) {
                PageCore pageCore = EmbeddedManager.this.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return new com.finogeeks.lib.applet.page.n.input.embed.a(pageCore, attributes, widget);
            }
            if (Intrinsics.areEqual(tag, "X-TEXTAREA")) {
                PageCore pageCore2 = EmbeddedManager.this.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return new com.finogeeks.lib.applet.page.n.input.embed.b(pageCore2, attributes, widget);
            }
            if (Intrinsics.areEqual(tag, "VIDEO-PLAYER")) {
                VideoEmbeddedClientsManagerV2 videoEmbeddedClientsManagerV2A = EmbeddedManager.this.a();
                PageCore pageCore3 = EmbeddedManager.this.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return videoEmbeddedClientsManagerV2A.a(pageCore3, attributes, widget);
            }
            if (Intrinsics.areEqual(tag, "VIDEO-CONTROLLER")) {
                VideoEmbeddedClientsManagerV2 videoEmbeddedClientsManagerV2A2 = EmbeddedManager.this.a();
                EmbeddedManager embeddedManager = EmbeddedManager.this;
                PageCore pageCore4 = embeddedManager.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return videoEmbeddedClientsManagerV2A2.a(embeddedManager, pageCore4, attributes, widget);
            }
            if (Intrinsics.areEqual(tag, "LIVE-VIDEO-PLAYER")) {
                LivePlayerEmbeddedClientsManager livePlayerEmbeddedClientsManagerE = EmbeddedManager.this.e();
                PageCore pageCore5 = EmbeddedManager.this.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return livePlayerEmbeddedClientsManagerE.a(pageCore5, attributes, widget);
            }
            if (Intrinsics.areEqual(tag, "LIVE-VIDEO-PUSHER")) {
                PageCore pageCore6 = EmbeddedManager.this.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return new LivePusherEmbeddedClient(pageCore6, attributes, widget);
            }
            if (Intrinsics.areEqual(tag, "MAP")) {
                PageCore pageCore7 = EmbeddedManager.this.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return new MapEmbeddedClient(pageCore7, attributes, widget);
            }
            if (Intrinsics.areEqual(tag, "MAP-CONTROLLER")) {
                PageCore pageCore8 = EmbeddedManager.this.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return new MapControllerEmbeddedClient(pageCore8, attributes, widget);
            }
            String upperCase = UserMessageType.CAMERA.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
            if (Intrinsics.areEqual(tag, upperCase)) {
                EmbeddedManager.this.d = true;
                a();
                PageCore pageCore9 = EmbeddedManager.this.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return new CameraEmbeddedClient(pageCore9, attributes, widget);
            }
            String upperCase2 = "x-canvas".toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase2, "(this as java.lang.String).toUpperCase()");
            if (Intrinsics.areEqual(tag, upperCase2)) {
                PageCore pageCore10 = EmbeddedManager.this.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return new CanvasEmbedClient(pageCore10, attributes, widget);
            }
            String upperCase3 = "x-component".toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase3, "(this as java.lang.String).toUpperCase()");
            if (Intrinsics.areEqual(tag, upperCase3)) {
                PageCore pageCore11 = EmbeddedManager.this.e;
                if (attributes == null) {
                    attributes = MapsKt.emptyMap();
                }
                return new XComponentEmbeddedClient(pageCore11, attributes, widget);
            }
            FLog.e$default("EmbeddedManager", "createWidgetClient unknown tag: " + tag, null, 4, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.c$e */
    /* JADX INFO: compiled from: EmbeddedManager.kt */
    static final class e extends Lambda implements Function0<HashMap<String, Surface>> {
        public static final e b = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, Surface> invoke() {
            return new HashMap<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.c$f */
    /* JADX INFO: compiled from: EmbeddedManager.kt */
    static final class f extends Lambda implements Function0<VideoEmbeddedClientsManagerV2> {
        public static final f b = new f();

        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final VideoEmbeddedClientsManagerV2 invoke() {
            return new VideoEmbeddedClientsManagerV2();
        }
    }

    public EmbeddedManager(PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        this.e = pageCore;
        this.a = LazyKt.lazy(e.b);
        this.b = LazyKt.lazy(f.b);
        this.c = LazyKt.lazy(c.b);
        i();
    }

    private final void d() {
        if (g) {
            return;
        }
        g = true;
        SharedPreferences.Editor editorEdit = this.e.getD0().getSharedPreferences("tbs_public_settings", 0).edit();
        editorEdit.putInt("MTT_CORE_EMBEDDED_WIDGET_ENABLE", 1);
        editorEdit.apply();
        FLog.d$default("EmbeddedManager", "X5 embedded widget enabled", null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LivePlayerEmbeddedClientsManager e() {
        Lazy lazy = this.c;
        KProperty kProperty = f[2];
        return (LivePlayerEmbeddedClientsManager) lazy.getValue();
    }

    private final String[] f() {
        ArrayList arrayList = new ArrayList();
        b bVar = i;
        if (ArraysKt.contains(bVar.a(), "input")) {
            arrayList.add("x-input");
        }
        if (ArraysKt.contains(bVar.a(), "xComponent") && this.e.getE0().getFinAppConfig().getAppletXComponentHandlerClass() != null) {
            arrayList.add("x-component");
        }
        if (ArraysKt.contains(bVar.a(), "textarea")) {
            arrayList.add("x-textarea");
        }
        if (ArraysKt.contains(bVar.a(), "video")) {
            arrayList.add("video-player");
            arrayList.add("video-controller");
        }
        if (ArraysKt.contains(bVar.a(), "livePlayer")) {
            arrayList.add("live-video-player");
        }
        if (ArraysKt.contains(bVar.a(), "livePusher")) {
            arrayList.add("live-video-pusher");
        }
        if (ArraysKt.contains(bVar.a(), "map")) {
            arrayList.add("map");
            arrayList.add("map-controller");
        }
        if (ArraysKt.contains(bVar.a(), UserMessageType.CAMERA)) {
            arrayList.add(UserMessageType.CAMERA);
        }
        if (ArraysKt.contains(bVar.a(), "canvas")) {
            arrayList.add("x-canvas");
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    private final HashMap<String, Surface> g() {
        Lazy lazy = this.a;
        KProperty kProperty = f[0];
        return (HashMap) lazy.getValue();
    }

    private final h h() {
        return this.e.getPageWebView();
    }

    private final void i() {
        if (h().isTbsWebView()) {
            View viewMo229getWebView = h().mo229getWebView();
            if (!(viewMo229getWebView instanceof WebView)) {
                viewMo229getWebView = null;
            }
            WebView webView = (WebView) viewMo229getWebView;
            IX5WebViewExtension x5WebViewExtension = webView != null ? webView.getX5WebViewExtension() : null;
            if (x5WebViewExtension == null) {
                FLog.d$default("EmbeddedManager", "X5 WebViewExtension is null", null, 4, null);
                return;
            }
            d();
            try {
                x5WebViewExtension.registerEmbeddedWidget(f(), new d());
            } catch (AbstractMethodError e2) {
                FLog.e("EmbeddedManager", "TBS kernel too old, registerEmbeddedWidget not supported. Please upgrade TBS kernel to latest version.", e2);
            } catch (Exception e3) {
                FLog.e("EmbeddedManager", "registerEmbeddedWidget failed", e3);
            }
        }
    }

    public final VideoEmbeddedClientsManagerV2 a() {
        Lazy lazy = this.b;
        KProperty kProperty = f[1];
        return (VideoEmbeddedClientsManagerV2) lazy.getValue();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    public final void a(String key, Surface surface) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        if (surface != null) {
            g().put(key, surface);
        } else {
            g().remove(key);
        }
    }

    public final Surface a(String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return g().get(key);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.c$a */
    /* JADX INFO: compiled from: EmbeddedManager.kt */
    static final class a extends Lambda implements Function0<String[]> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            return new String[]{"input", "xComponent", "textarea", "video", "livePlayer", "livePusher", "map", UserMessageType.CAMERA, "canvas"};
        }
    }
}
