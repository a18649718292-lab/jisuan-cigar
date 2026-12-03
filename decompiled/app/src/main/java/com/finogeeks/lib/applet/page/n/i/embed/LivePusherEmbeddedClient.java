package com.finogeeks.lib.applet.page.n.i.embed;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import com.finogeeks.lib.applet.h.video.live.LivePusherContainer;
import com.finogeeks.lib.applet.interfaces.IRendererView;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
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
import org.json.JSONException;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LivePusherEmbeddedClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001*B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010)¨\u0006+"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/video/embed/LivePusherEmbeddedClient;", "Lcom/finogeeks/lib/applet/page/components/embed/AbsEmbeddedWidgetClient;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "", "", "params", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "widget", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)V", "Landroid/view/Surface;", "surface", "", "onSurfaceCreated", "(Landroid/view/Surface;)V", "onSurfaceDestroyed", "Landroid/graphics/Rect;", "rect", "onRectChanged", "(Landroid/graphics/Rect;)V", "", "isDestroy", "checkOnSurfaceAvailable", "(Z)V", "getViewId", "()Ljava/lang/String;", "initLivePusher", "()V", "Lcom/finogeeks/lib/applet/media/video/live/LivePusherContainer;", "livePusherContainer$delegate", "Lkotlin/Lazy;", "getLivePusherContainer", "()Lcom/finogeeks/lib/applet/media/video/live/LivePusherContainer;", "livePusherContainer", "Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;", "lpsParams", "Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;", "Lcom/finogeeks/lib/applet/interfaces/IRendererView;", "rendererView", "Lcom/finogeeks/lib/applet/interfaces/IRendererView;", "Landroid/view/Surface;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class LivePusherEmbeddedClient extends AbsEmbeddedWidgetClient {
    static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LivePusherEmbeddedClient.class), "livePusherContainer", "getLivePusherContainer()Lcom/finogeeks/lib/applet/media/video/live/LivePusherContainer;"))};
    private final Lazy d;
    private ShowNativeViewParams e;
    private IRendererView f;
    private Surface g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.c$a */
    /* JADX INFO: compiled from: LivePusherEmbeddedClient.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.c$b */
    /* JADX INFO: compiled from: LivePusherEmbeddedClient.kt */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            LivePusherEmbeddedClient.this.getB().a(LivePusherEmbeddedClient.this.getB().getPageWebView(), "showLivePusher", CommonKt.getGSon().toJson(LivePusherEmbeddedClient.this.e), (String) null);
            ShowNativeViewParams showNativeViewParams = LivePusherEmbeddedClient.this.e;
            if (showNativeViewParams != null) {
                KeyEvent.Callback callback = (View) LivePusherEmbeddedClient.this.e().getLivePusherViews().get(showNativeViewParams.getNativeViewId());
                if (callback == null || !(callback instanceof IRendererView)) {
                    FLog.e$default("LivePusherEmbeddedClient", "live-pusher  view no implement IRendererView .", null, 4, null);
                    return;
                }
                LivePusherEmbeddedClient.this.f = (IRendererView) callback;
                LivePusherEmbeddedClient.this.a(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.c$c */
    /* JADX INFO: compiled from: LivePusherEmbeddedClient.kt */
    static final class c extends Lambda implements Function0<LivePusherContainer> {
        final /* synthetic */ PageCore b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PageCore pageCore) {
            super(0);
            this.b = pageCore;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LivePusherContainer invoke() {
            return this.b.getU();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.c$d */
    /* JADX INFO: compiled from: LivePusherEmbeddedClient.kt */
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LivePusherEmbeddedClient.this.a(false);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.c$e */
    /* JADX INFO: compiled from: LivePusherEmbeddedClient.kt */
    static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LivePusherEmbeddedClient.this.a(true);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePusherEmbeddedClient(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        super(pageCore, params, widget);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        this.d = LazyKt.lazy(new c(pageCore));
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LivePusherContainer e() {
        Lazy lazy = this.d;
        KProperty kProperty = h[0];
        return (LivePusherContainer) lazy.getValue();
    }

    private final void f() {
        FLog.d$default("LivePusherEmbeddedClient", "initLivePusher   params=" + c() + ' ', null, 4, null);
        String str = c().get("data");
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        try {
            ShowNativeViewParams showNativeViewParams = (ShowNativeViewParams) CommonKt.getGSon().fromJson(str, ShowNativeViewParams.class);
            this.e = showNativeViewParams;
            if (showNativeViewParams != null) {
                showNativeViewParams.setSameLayer(true);
            }
            getB().getD0().runOnUiThread(new b());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public String d() {
        ShowNativeViewParams showNativeViewParams = this.e;
        if (showNativeViewParams != null) {
            return showNativeViewParams.getNativeViewId();
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onRectChanged(Rect rect) {
        super.onRectChanged(rect);
        StringBuilder sb = new StringBuilder("onRectChanged  rectWidth=");
        sb.append(rect != null ? Integer.valueOf(rect.width()) : null);
        sb.append(" ;rectHeight=");
        sb.append(rect != null ? Integer.valueOf(rect.height()) : null);
        FLog.d$default("LivePusherEmbeddedClient", sb.toString(), null, 4, null);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceCreated(Surface surface) {
        super.onSurfaceCreated(surface);
        if (surface == null) {
            return;
        }
        this.g = surface;
        getB().getD0().runOnUiThread(new d());
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceDestroyed(Surface surface) {
        super.onSurfaceDestroyed(surface);
        if (surface == null) {
            return;
        }
        getB().getD0().runOnUiThread(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        IRendererView iRendererView = this.f;
        if (iRendererView == null || this.g == null) {
            return;
        }
        if (z) {
            if (iRendererView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rendererView");
            }
            Surface surface = this.g;
            if (surface == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surface");
            }
            iRendererView.destroySurface(surface);
            return;
        }
        if (iRendererView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rendererView");
        }
        Surface surface2 = this.g;
        if (surface2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surface");
        }
        iRendererView.setSurface(surface2);
    }
}
