package com.finogeeks.lib.applet.page.n.map.embed;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.finogeeks.lib.applet.l.event.FinEventSigner;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient;
import com.finogeeks.lib.applet.page.n.embed.EmbeddedManager;
import com.finogeeks.lib.applet.page.n.map.MapLayout;
import com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler;
import com.finogeeks.lib.applet.widget.OnDrawListenLayout;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.c.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MapEmbeddedClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010\u001b\u001a\u00020\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\u001a\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010$\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010%\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010&\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/map/embed/MapEmbeddedClient;", "Lcom/finogeeks/lib/applet/page/components/embed/CommonEmbeddedWidgetClient;", "Landroid/view/ViewTreeObserver$OnDrawListener;", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "params", "", "", "widget", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)V", "doNotDrawNext", "", "mapId", "getMapId", "()Ljava/lang/String;", "mapId$delegate", "Lkotlin/Lazy;", "textureMapView", "Landroid/view/View;", "usingMap", "viewTreeObserver", "Landroid/view/ViewTreeObserver;", "destroy", "", "drawController", "getViewId", "onDestroy", "onDispatchTouchEvent", "event", "Landroid/view/MotionEvent;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "surface", "Landroid/view/Surface;", "onSurfaceCreated", "onSurfaceDestroyed", "onTouchEvent", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class MapEmbeddedClient extends CommonEmbeddedWidgetClient implements ViewTreeObserver.OnDrawListener {
    static final /* synthetic */ KProperty[] p = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MapEmbeddedClient.class), "mapId", "getMapId()Ljava/lang/String;"))};
    private final Lazy k;
    private String l;
    private ViewTreeObserver m;
    private View n;
    private boolean o;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.c.b$a */
    /* JADX INFO: compiled from: MapEmbeddedClient.kt */
    static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Map b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Map map) {
            super(0);
            this.b = map;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Object obj = this.b.get("map-id");
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            return (String) obj;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.c.b$b */
    /* JADX INFO: compiled from: MapEmbeddedClient.kt */
    static final class b implements Runnable {
        final /* synthetic */ Ref.ObjectRef b;
        final /* synthetic */ MotionEvent c;

        b(Ref.ObjectRef objectRef, MotionEvent motionEvent) {
            this.b = objectRef;
            this.c = motionEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            ((View) this.b.element).dispatchTouchEvent(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.c.b$c */
    /* JADX INFO: compiled from: MapEmbeddedClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class c implements Runnable {
        final /* synthetic */ MapLayout c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.c.b$c$a */
        /* JADX INFO: compiled from: MapEmbeddedClient.kt */
        public static final class a implements OnDrawListenLayout.a {
            final /* synthetic */ OnDrawListenLayout b;

            a(OnDrawListenLayout onDrawListenLayout) {
                this.b = onDrawListenLayout;
            }

            @Override // com.finogeeks.lib.applet.widget.OnDrawListenLayout.a
            public void onDraw(Canvas canvas) {
                Intrinsics.checkParameterIsNotNull(canvas, "canvas");
                if (MapEmbeddedClient.this.n != null) {
                    MapEmbeddedClient.this.l();
                    return;
                }
                MapEmbeddedClient.this.n = this.b.getChildAt(0);
                MapEmbeddedClient.this.l();
            }
        }

        c(MapLayout mapLayout) {
            this.c = mapLayout;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup viewGroup;
            this.c.a("insertNativeMap", MapEmbeddedClient.this.c().get("data"), (String) null);
            PageCore.a(MapEmbeddedClient.this.getB(), EmbeddedManager.i.b(MapEmbeddedClient.this.m()), new JSONObject().put("viewId", MapEmbeddedClient.this.m()).toString(), null, null, 12, null);
            if (MapEmbeddedClient.this.g().a(EmbeddedManager.i.a(MapEmbeddedClient.this.m())) == null || (viewGroup = (ViewGroup) this.c.findViewWithTag(MapEmbeddedClient.this.m())) == null) {
                return;
            }
            View childAt = viewGroup.getChildAt(0);
            OnDrawListenLayout onDrawListenLayout = (OnDrawListenLayout) (childAt instanceof OnDrawListenLayout ? childAt : null);
            if (onDrawListenLayout != null) {
                onDrawListenLayout.setOnDrawListener(new a(onDrawListenLayout));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.c.b$d */
    /* JADX INFO: compiled from: MapEmbeddedClient.kt */
    public static final class d implements FinEventHandler {
        d() {
        }

        @Override // com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler
        public Object customInvoke(String event, Object obj) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            MapEmbeddedClient mapEmbeddedClient = MapEmbeddedClient.this;
            if (!(obj instanceof String)) {
                obj = null;
            }
            mapEmbeddedClient.l = (String) obj;
            return null;
        }

        @Override // com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler
        public Object invoke(String event, String str, Object obj) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            return FinEventHandler.a.a(this, event, str, obj);
        }

        @Override // com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler
        public Object publish(String event, String str, Object obj) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            return FinEventHandler.a.b(this, event, str, obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapEmbeddedClient(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        super(pageCore, params, widget);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        this.k = LazyKt.lazy(new a(params));
    }

    private final void k() {
        g().a(m(), (Surface) null);
        this.n = null;
        ViewTreeObserver viewTreeObserver = this.m;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnDrawListener(this);
            } else {
                getB().getViewTreeObserver().removeOnDrawListener(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        Surface surfaceA = g().a(EmbeddedManager.i.a(m()));
        if (surfaceA != null) {
            a(surfaceA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String m() {
        Lazy lazy = this.k;
        KProperty kProperty = p[0];
        return (String) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public String d() {
        return m();
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onDestroy() {
        super.onDestroy();
        k();
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        MapLayout x = getB().getX();
        if (x != null) {
            if (this.o) {
                this.o = false;
                return;
            }
            if (this.n != null) {
                l();
                this.o = true;
                return;
            }
            ViewGroup viewGroup = (ViewGroup) x.findViewWithTag(m());
            View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
            if (!(childAt instanceof ViewGroup)) {
                childAt = null;
            }
            ViewGroup viewGroup2 = (ViewGroup) childAt;
            this.n = viewGroup2 != null ? viewGroup2.getChildAt(0) : null;
            l();
            this.o = true;
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceCreated(Surface surface) {
        MapLayout x = getB().getX();
        if (x != null) {
            super.onSurfaceCreated(surface);
            g().a(m(), surface);
            String str = c().get("map");
            com.finogeeks.lib.applet.sdk.p013event.helper.a.a.a(getB().getE0(), "customGetUsingMap", str, new d(), FinEventSigner.c.a("customGetUsingMap", str));
            h().postDelayed(new c(x), 100L);
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceDestroyed(Surface surface) {
        super.onSurfaceDestroyed(surface);
        k();
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public boolean onTouchEvent(MotionEvent event) {
        if (event == null) {
            return false;
        }
        int pointerCount = event.getPointerCount();
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i = 0; i < pointerCount; i++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            event.getPointerProperties(i, pointerProperties);
            pointerProperties.id = i;
            pointerPropertiesArr[i] = pointerProperties;
        }
        int pointerCount2 = event.getPointerCount();
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount2];
        for (int i2 = 0; i2 < pointerCount2; i2++) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            event.getPointerCoords(i2, pointerCoords);
            pointerCoordsArr[i2] = pointerCoords;
        }
        MotionEvent ev = MotionEvent.obtain(event.getDownTime(), event.getEventTime(), (event.getActionMasked() == 5 && event.getActionIndex() == 0) ? 261 : (event.getActionMasked() == 6 && event.getActionIndex() == 0) ? 262 : event.getAction(), event.getPointerCount(), pointerPropertiesArr, pointerCoordsArr, event.getMetaState(), event.getButtonState(), event.getXPrecision(), event.getYPrecision(), event.getDeviceId(), event.getEdgeFlags(), event.getSource(), event.getFlags());
        if (i() < 46600) {
            Matrix matrix = new Matrix();
            float f = 1;
            matrix.setScale(f / f(), f / f());
            ev.transform(matrix);
        }
        Intrinsics.checkExpressionValueIsNotNull(ev, "ev");
        return a(ev);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.view.View] */
    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient
    public boolean a(MotionEvent event) {
        ViewGroup viewGroup;
        Intrinsics.checkParameterIsNotNull(event, "event");
        MapLayout x = getB().getX();
        if (x != null && (viewGroup = (ViewGroup) x.findViewWithTag(m())) != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = viewGroup.getChildAt(0);
            if (Intrinsics.areEqual(this.l, "baidu")) {
                View view = (View) objectRef.element;
                if (!(view instanceof ViewGroup)) {
                    view = null;
                }
                ViewGroup viewGroup2 = (ViewGroup) view;
                objectRef.element = viewGroup2 != null ? viewGroup2.getChildAt(0) : 0;
            }
            if (((View) objectRef.element) != null) {
                if (Intrinsics.areEqual(this.l, "baidu")) {
                    getD().runOnUiThread(new b(objectRef, event));
                    return true;
                }
                return ((View) objectRef.element).dispatchTouchEvent(event);
            }
        }
        return false;
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient
    public void a(Canvas canvas, Surface surface) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        try {
            View view = this.n;
            if (view != null) {
                view.draw(canvas);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
