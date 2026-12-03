package com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient;
import com.finogeeks.lib.applet.page.n.embed.EmbeddedManager;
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
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.embed.xcomponent.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: XComponentEmbeddedClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00012B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u0004\u0018\u00010$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/XComponentEmbeddedClient;", "Lcom/finogeeks/lib/applet/page/components/embed/CommonEmbeddedWidgetClient;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "", "", "params", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "widget", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)V", "Landroid/view/Surface;", "surface", "", "onSurfaceCreated", "(Landroid/view/Surface;)V", "onSurfaceDestroyed", "getViewId", "()Ljava/lang/String;", "init", "()V", "Landroid/view/MotionEvent;", "event", "", "onDispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;Landroid/view/Surface;)V", "viewId", "sendTongCengWidgetReadyEvent", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/AppletXComponentHandler;", "appletXComponentHandler", "Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/AppletXComponentHandler;", "Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/AppletXComponentManager;", "appletXComponentManager", "Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/AppletXComponentManager;", "Landroid/widget/FrameLayout;", "container$delegate", "Lkotlin/Lazy;", "getContainer", "()Landroid/widget/FrameLayout;", "container", "doNotDrawNext", "Z", "Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/XComponentParams;", "xParams", "Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/XComponentParams;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class XComponentEmbeddedClient extends CommonEmbeddedWidgetClient {
    static final /* synthetic */ KProperty[] p = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(XComponentEmbeddedClient.class), "container", "getContainer()Landroid/widget/FrameLayout;"))};
    private final Lazy k;
    private final com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a l;
    private AppletXComponentHandler m;
    private XComponentParams n;
    private volatile boolean o;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.embed.xcomponent.b$a */
    /* JADX INFO: compiled from: XComponentEmbeddedClient.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.embed.xcomponent.b$b */
    /* JADX INFO: compiled from: XComponentEmbeddedClient.kt */
    static final class b extends Lambda implements Function0<FrameLayout> {
        final /* synthetic */ PageCore b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(PageCore pageCore) {
            super(0);
            this.b = pageCore;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return new FrameLayout(this.b.getD0());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.embed.xcomponent.b$c */
    /* JADX INFO: compiled from: XComponentEmbeddedClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class c implements Runnable {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.embed.xcomponent.b$c$a */
        /* JADX INFO: compiled from: XComponentEmbeddedClient.kt */
        static final class a implements ViewTreeObserver.OnDrawListener {
            a() {
            }

            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                if (XComponentEmbeddedClient.this.o) {
                    XComponentEmbeddedClient.this.o = false;
                } else {
                    CommonEmbeddedWidgetClient.a(XComponentEmbeddedClient.this, null, 1, null);
                    XComponentEmbeddedClient.this.o = true;
                }
            }
        }

        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            XComponentEmbeddedClient xComponentEmbeddedClient = XComponentEmbeddedClient.this;
            com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a aVar = xComponentEmbeddedClient.l;
            xComponentEmbeddedClient.m = aVar != null ? aVar.a(XComponentEmbeddedClient.this.getB().getE0().getFinAppConfig().getAppletXComponentHandlerClass()) : null;
            AppletXComponentHandler appletXComponentHandler = XComponentEmbeddedClient.this.m;
            if (appletXComponentHandler != null) {
                appletXComponentHandler.setHost$finapplet_release(XComponentEmbeddedClient.this.getB().getE0());
                XComponentParams xComponentParams = XComponentEmbeddedClient.this.n;
                if (xComponentParams == null) {
                    Intrinsics.throwNpe();
                }
                appletXComponentHandler.setXParams$finapplet_release(xComponentParams);
                appletXComponentHandler.setXComponentView$finapplet_release(appletXComponentHandler.createXComponent(appletXComponentHandler.getXParams(), XComponentEmbeddedClient.this.getD()));
                com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a aVar2 = XComponentEmbeddedClient.this.l;
                if (aVar2 != null) {
                    aVar2.a(appletXComponentHandler.getXParams().getXComponentId(), appletXComponentHandler);
                }
                if (appletXComponentHandler.getXComponentView().getParent() != null) {
                    FLog.e$default("XComponentEmbeddedClient", "xComponent already has a parent, removing it from the old parent", null, 4, null);
                    ViewParent parent = appletXComponentHandler.getXComponentView().getParent();
                    ViewGroup viewGroup = (ViewGroup) (parent instanceof ViewGroup ? parent : null);
                    if (viewGroup != null) {
                        viewGroup.removeView(appletXComponentHandler.getXComponentView());
                    }
                }
                ViewTreeObserver viewTreeObserver = appletXComponentHandler.getXComponentView().getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.addOnDrawListener(new a());
                }
                XComponentEmbeddedClient.this.k().addView(appletXComponentHandler.getXComponentView(), new FrameLayout.LayoutParams(m.a(XComponentEmbeddedClient.this.getD(), appletXComponentHandler.getXParams().getStyle().getWidth()), m.a(XComponentEmbeddedClient.this.getD(), appletXComponentHandler.getXParams().getStyle().getHeight())));
                FrameLayout g = XComponentEmbeddedClient.this.getB().getG();
                if (g != null) {
                    g.addView(XComponentEmbeddedClient.this.k());
                }
                XComponentEmbeddedClient.this.a(appletXComponentHandler.getXParams().getXComponentId());
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.embed.xcomponent.b$d */
    /* JADX INFO: compiled from: XComponentEmbeddedClient.kt */
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CommonEmbeddedWidgetClient.a(XComponentEmbeddedClient.this, null, 1, null);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XComponentEmbeddedClient(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        super(pageCore, params, widget);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        this.k = LazyKt.lazy(new b(pageCore));
        this.l = pageCore.getF();
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout k() {
        Lazy lazy = this.k;
        KProperty kProperty = p[0];
        return (FrameLayout) lazy.getValue();
    }

    private final void l() {
        try {
            String str = c().get("data");
            FLog.d$default("XComponentEmbeddedClient", "init data: " + str, null, 4, null);
            if (str != null && !StringsKt.isBlank(str)) {
                XComponentParams xComponentParamsA = XComponentParams.INSTANCE.a(str, getB().getE0().getC(), getB().getH0());
                this.n = xComponentParamsA;
                if (xComponentParamsA == null) {
                    return;
                }
                getD().runOnUiThread(new c());
            }
        } catch (Exception e) {
            FLog.e$default("XComponentEmbeddedClient", "init error: " + e.getMessage(), null, 4, null);
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceCreated(Surface surface) {
        super.onSurfaceCreated(surface);
        h().postDelayed(new d(), 100L);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceDestroyed(Surface surface) {
        String xComponentId;
        com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a aVar;
        super.onSurfaceDestroyed(surface);
        XComponentParams xComponentParams = this.n;
        if (xComponentParams == null || (xComponentId = xComponentParams.getXComponentId()) == null || (aVar = this.l) == null) {
            return;
        }
        aVar.c(xComponentId);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public String d() {
        XComponentParams xComponentParams = this.n;
        if (xComponentParams != null) {
            return xComponentParams.getXComponentId();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        PageCore.a(getB(), EmbeddedManager.i.b(str), new JSONObject().put("viewId", str).toString(), null, null, 12, null);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient
    public boolean a(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        return k().dispatchTouchEvent(event);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient
    public void a(Canvas canvas, Surface surface) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        k().draw(canvas);
    }
}
