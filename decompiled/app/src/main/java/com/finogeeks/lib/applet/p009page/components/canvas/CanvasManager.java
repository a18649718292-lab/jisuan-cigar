package com.finogeeks.lib.applet.p009page.components.canvas;

import android.view.KeyEvent;
import android.view.View;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.Canvas2DView;
import com.finogeeks.lib.applet.p009page.components.canvas.offscreen.OffScreenCanvasV8;
import com.finogeeks.lib.applet.utils.MiniAppGlobal;
import com.huawei.hms.network.embedded.q2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CanvasManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0007J\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/CanvasManager;", "", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;)V", "canvasMap", "Ljava/util/HashMap;", "", "Landroid/view/View;", "Lkotlin/collections/HashMap;", "gameCanvasMap", "createCanvas", "canvasId", "type", "destroyCanvas", "", "getCanvas", "getGameCanvas", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class CanvasManager {
    private static final String TAG = "CanvasManager";
    private final FinAppHomeActivity activity;
    private final HashMap<String, View> canvasMap;
    private final HashMap<String, Object> gameCanvasMap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final HashMap<String, CanvasManager> canvasManagerCache = new HashMap<>();

    /* JADX INFO: compiled from: CanvasManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/CanvasManager$Companion;", "", "()V", "TAG", "", "canvasManagerCache", "Ljava/util/HashMap;", "Lcom/finogeeks/lib/applet/page/components/canvas/CanvasManager;", "Lkotlin/collections/HashMap;", "obtain", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final CanvasManager obtain(FinAppHomeActivity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            return (CanvasManager) MiniAppGlobal.a.a(activity, CanvasManager.canvasManagerCache, new Function1<FinAppHomeActivity, CanvasManager>() { // from class: com.finogeeks.lib.applet.page.components.canvas.CanvasManager$Companion$obtain$1
                @Override // kotlin.jvm.functions.Function1
                public final CanvasManager invoke(FinAppHomeActivity it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    return new CanvasManager(it, null);
                }
            });
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private CanvasManager(FinAppHomeActivity finAppHomeActivity) {
        this.activity = finAppHomeActivity;
        this.canvasMap = new HashMap<>();
        this.gameCanvasMap = new HashMap<>();
        finAppHomeActivity.getLifecycleRegistry().addObserver(new LifecycleObserverAdapter() { // from class: com.finogeeks.lib.applet.page.components.canvas.CanvasManager.1
            @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
            public void onDestroy() {
                CanvasManager.this.canvasMap.clear();
                CanvasManager.this.gameCanvasMap.clear();
            }
        });
    }

    private final Object getGameCanvas(String canvasId) {
        Object offScreenCanvasV8;
        if (this.gameCanvasMap.isEmpty()) {
            Object l = GameManager.r.a(this.activity).getL();
            if (l == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.View");
            }
            View view = (View) l;
            view.setTag(canvasId);
            this.gameCanvasMap.put(canvasId, view);
            return view;
        }
        if (this.gameCanvasMap.containsKey(canvasId)) {
            Object obj = this.gameCanvasMap.get(canvasId);
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            offScreenCanvasV8 = obj;
        } else {
            offScreenCanvasV8 = new OffScreenCanvasV8(canvasId, this.activity);
            this.gameCanvasMap.put(canvasId, offScreenCanvasV8);
        }
        Intrinsics.checkExpressionValueIsNotNull(offScreenCanvasV8, "if (gameCanvasMap.contai…          }\n            }");
        return offScreenCanvasV8;
    }

    public final View createCanvas(String canvasId, String type) {
        Intrinsics.checkParameterIsNotNull(canvasId, "canvasId");
        FLog.d$default(TAG, "createCanvas canvasId=" + canvasId + " type=" + type, null, 4, null);
        if (StringsKt.equals("webgl", type, true)) {
            throw new NotImplementedError("An operation is not implemented: createCanvas for webgl is not supported yet");
        }
        Canvas2DView canvas2DView = new Canvas2DView(this.activity);
        canvas2DView.setTag(canvasId);
        this.canvasMap.put(canvasId, canvas2DView);
        return canvas2DView;
    }

    public final void destroyCanvas(String canvasId) {
        Intrinsics.checkParameterIsNotNull(canvasId, "canvasId");
        View viewRemove = this.canvasMap.remove(canvasId);
        if (viewRemove == null || !(viewRemove instanceof Canvas2DView)) {
            return;
        }
        ((Canvas2DView) viewRemove).getCanvasContext().release();
    }

    public final Object getCanvas(String canvasId) {
        Intrinsics.checkParameterIsNotNull(canvasId, "canvasId");
        if (this.activity.a().getC().isGame()) {
            return getGameCanvas(canvasId);
        }
        FLog.d$default(TAG, "getCanvas canvasId=" + canvasId, null, 4, null);
        KeyEvent.Callback callback = this.canvasMap.get(canvasId);
        if (callback == null) {
            Intrinsics.throwNpe();
        }
        if (callback != null) {
            return (ICanvas) callback;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.page.components.canvas.ICanvas");
    }

    public /* synthetic */ CanvasManager(FinAppHomeActivity finAppHomeActivity, DefaultConstructorMarker defaultConstructorMarker) {
        this(finAppHomeActivity);
    }
}
