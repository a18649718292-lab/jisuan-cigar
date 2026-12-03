package com.finogeeks.lib.applet.page.n.embed;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.Surface;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidgetClient;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AbsEmbeddedWidgetClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b&\u0018\u00002\u00020\u0001:\u0001-B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u0011\u0010\"\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010&R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/finogeeks/lib/applet/page/components/embed/AbsEmbeddedWidgetClient;", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidgetClient;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "", "", "params", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "widget", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)V", "Landroid/view/Surface;", "surface", "", "onSurfaceCreated", "(Landroid/view/Surface;)V", "onSurfaceDestroyed", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/Rect;", "rect", "onRectChanged", "(Landroid/graphics/Rect;)V", "isVisible", "onVisibilityChanged", "(Z)V", "onDestroy", "()V", "onActive", "onDeactive", "onRequestRedraw", "getViewId", "()Ljava/lang/String;", "Lcom/finogeeks/lib/applet/page/PageCore;", "getPageCore", "()Lcom/finogeeks/lib/applet/page/PageCore;", "Ljava/util/Map;", "getParams", "()Ljava/util/Map;", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "getWidget", "()Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class AbsEmbeddedWidgetClient implements IEmbeddedWidgetClient {
    private final PageCore b;
    private final Map<String, String> c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.a$a */
    /* JADX INFO: compiled from: AbsEmbeddedWidgetClient.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.c.a$b */
    /* JADX INFO: compiled from: AbsEmbeddedWidgetClient.kt */
    static final class b implements Runnable {
        final /* synthetic */ String c;

        b(String str) {
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PageCore.a(AbsEmbeddedWidgetClient.this.getB(), "onTongcengWidgetDestroy_" + this.c, new JSONObject().put("viewId", this.c).toString(), null, null, 12, null);
        }
    }

    static {
        new a(null);
    }

    public AbsEmbeddedWidgetClient(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        this.b = pageCore;
        this.c = params;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PageCore getB() {
        return this.b;
    }

    public final Map<String, String> c() {
        return this.c;
    }

    public abstract String d();

    public void onActive() {
        FLog.d$default("AbsEmbeddedWC", "onActive", null, 4, null);
    }

    public void onDeactive() {
        FLog.d$default("AbsEmbeddedWC", "onDeactive", null, 4, null);
    }

    public void onDestroy() {
        FLog.d$default("AbsEmbeddedWC", "onDestroy", null, 4, null);
        String strD = d();
        if (strD != null) {
            this.b.post(new b(strD));
        }
    }

    public void onRectChanged(Rect rect) {
    }

    public void onRequestRedraw() {
        FLog.d$default("AbsEmbeddedWC", "onRequestRedraw", null, 4, null);
    }

    public void onSurfaceCreated(Surface surface) {
        FLog.d$default("AbsEmbeddedWC", "onSurfaceCreated surface: " + surface, null, 4, null);
    }

    public void onSurfaceDestroyed(Surface surface) {
        FLog.d$default("AbsEmbeddedWC", "onSurfaceDestroyed surface: " + surface, null, 4, null);
    }

    public boolean onTouchEvent(MotionEvent event) {
        return false;
    }

    public void onVisibilityChanged(boolean isVisible) {
        FLog.d$default("AbsEmbeddedWC", "onVisibilityChanged isVisible: " + isVisible, null, 4, null);
    }
}
