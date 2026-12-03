package com.finogeeks.lib.applet.page.n.map.embed;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.Surface;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient;
import com.finogeeks.lib.applet.page.n.embed.EmbeddedManager;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.c.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MapControllerEmbeddedClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001c\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001d\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u001b\u0010\n\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/map/embed/MapControllerEmbeddedClient;", "Lcom/finogeeks/lib/applet/page/components/embed/CommonEmbeddedWidgetClient;", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "params", "", "", "widget", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)V", "mapId", "getMapId", "()Ljava/lang/String;", "mapId$delegate", "Lkotlin/Lazy;", "getViewId", "onDestroy", "", "onDispatchTouchEvent", "", "event", "Landroid/view/MotionEvent;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "surface", "Landroid/view/Surface;", "onSurfaceCreated", "onSurfaceDestroyed", "onTouchEvent", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class MapControllerEmbeddedClient extends CommonEmbeddedWidgetClient {
    static final /* synthetic */ KProperty[] l = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MapControllerEmbeddedClient.class), "mapId", "getMapId()Ljava/lang/String;"))};
    private final Lazy k;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.c.a$a */
    /* JADX INFO: compiled from: MapControllerEmbeddedClient.kt */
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapControllerEmbeddedClient(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        super(pageCore, params, widget);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        this.k = LazyKt.lazy(new a(params));
    }

    private final String k() {
        Lazy lazy = this.k;
        KProperty kProperty = l[0];
        return (String) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient
    public void a(Canvas canvas, Surface surface) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient
    public boolean a(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        return false;
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public String d() {
        return k();
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onDestroy() {
        super.onDestroy();
        g().a(EmbeddedManager.i.a(k()), (Surface) null);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceCreated(Surface surface) {
        super.onSurfaceCreated(surface);
        g().a(EmbeddedManager.i.a(k()), surface);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceDestroyed(Surface surface) {
        super.onSurfaceDestroyed(surface);
        g().a(EmbeddedManager.i.a(k()), (Surface) null);
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public boolean onTouchEvent(MotionEvent event) {
        return false;
    }
}
