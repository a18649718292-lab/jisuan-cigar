package com.finogeeks.lib.applet.g.canvas;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.umeng.analytics.pro.f;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CanvasView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001*\b\u0016\u0018\u00002\u00020\u0001:\u0003123B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010\u001aJ\u0015\u0010 \u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b \u0010\u0016J\u0015\u0010!\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b!\u0010\u001aJ\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u0011J\u0015\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/finogeeks/lib/applet/game/canvas/CanvasView;", "Landroid/view/SurfaceView;", "Landroid/content/Context;", f.X, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "renderMode", "", "setRenderMode", "(I)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Lcom/finogeeks/lib/applet/game/canvas/CanvasView$Callback;", "callback", "addCallback", "(Lcom/finogeeks/lib/applet/game/canvas/CanvasView$Callback;)V", "Ljava/lang/Runnable;", "event", "postEvent", "(Ljava/lang/Runnable;)V", "", "delay", "postEventDelayed", "(Ljava/lang/Runnable;J)V", "queueEvent", "removeCallback", "removeEvent", "requestRender", "Lcom/finogeeks/lib/applet/game/canvas/ICanvasRenderer;", "renderer", "setRenderer", "(Lcom/finogeeks/lib/applet/game/canvas/ICanvasRenderer;)V", "Ljava/util/LinkedList;", "callbacks", "Ljava/util/LinkedList;", "com/finogeeks/lib/applet/game/canvas/CanvasView$renderExecutor$1", "renderExecutor", "Lcom/finogeeks/lib/applet/game/canvas/CanvasView$renderExecutor$1;", "Lcom/finogeeks/lib/applet/game/canvas/ICanvasRenderer;", "Lcom/finogeeks/lib/applet/game/canvas/CanvasView$StateRememberCallback;", "stateRememberCallback", "Lcom/finogeeks/lib/applet/game/canvas/CanvasView$StateRememberCallback;", "Callback", "Companion", "StateRememberCallback", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class CanvasView extends SurfaceView {
    private ICanvasRenderer b;
    private final com.finogeeks.lib.applet.g.canvas.b c;
    private final c d;
    private final LinkedList<a> e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.a$a */
    /* JADX INFO: compiled from: CanvasView.kt */
    public interface a {
        void a();

        void b();

        void c();

        void d();
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.a$b */
    /* JADX INFO: compiled from: CanvasView.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.a$c */
    /* JADX INFO: compiled from: CanvasView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/game/canvas/CanvasView$StateRememberCallback;", "Landroid/view/SurfaceHolder$Callback;", "<init>", "()V", "Landroid/view/SurfaceHolder;", "holder", "", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "", "format", "width", "height", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceDestroyed", "callback", "perform", "(Landroid/view/SurfaceHolder$Callback;)V", "changeHolder", "Landroid/view/SurfaceHolder;", "createHolder", "I", "state", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
    private static final class c implements SurfaceHolder.Callback {
        private int b;
        private SurfaceHolder c;
        private SurfaceHolder d;
        private int e;
        private int f;
        private int g;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.a$c$a */
        /* JADX INFO: compiled from: CanvasView.kt */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new a(null);
        }

        public final void a(SurfaceHolder.Callback callback) {
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            int i = this.b;
            if (i == 1) {
                SurfaceHolder surfaceHolder = this.c;
                if (surfaceHolder == null) {
                    Intrinsics.throwNpe();
                }
                callback.surfaceCreated(surfaceHolder);
                return;
            }
            if (i != 2) {
                return;
            }
            SurfaceHolder surfaceHolder2 = this.c;
            if (surfaceHolder2 == null) {
                Intrinsics.throwNpe();
            }
            callback.surfaceCreated(surfaceHolder2);
            SurfaceHolder surfaceHolder3 = this.d;
            if (surfaceHolder3 == null) {
                Intrinsics.throwNpe();
            }
            callback.surfaceChanged(surfaceHolder3, this.e, this.f, this.g);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            this.b = 2;
            this.d = holder;
            this.e = format;
            this.f = width;
            this.g = height;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            this.b = 1;
            this.c = holder;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            this.b = -1;
            this.c = null;
            this.d = null;
            this.e = 0;
            this.f = 0;
            this.g = 0;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.a$d */
    /* JADX INFO: compiled from: CanvasView.kt */
    public static final class d implements SurfaceHolder.Callback {
        final /* synthetic */ ICanvasRenderer c;

        d(ICanvasRenderer iCanvasRenderer) {
            this.c = iCanvasRenderer;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            this.c.a(holder, i, i2, i3, CanvasView.this.c);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            this.c.b(holder, CanvasView.this.c);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            this.c.a(holder, CanvasView.this.c);
        }
    }

    static {
        new b(null);
    }

    public CanvasView(Context context) {
        super(context);
        com.finogeeks.lib.applet.g.canvas.b bVar = new com.finogeeks.lib.applet.g.canvas.b(this);
        this.c = bVar;
        c cVar = new c();
        this.d = cVar;
        this.e = new LinkedList<>();
        getHolder().addCallback(bVar);
        getHolder().addCallback(cVar);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.e();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.f();
        this.e.clear();
    }

    public final void setRenderMode(int renderMode) {
        if (this.b == null) {
            throw new IllegalStateException("You must set renderer before calling setRenderMode");
        }
        this.c.a(renderMode);
    }

    public final void setRenderer(ICanvasRenderer renderer) {
        Intrinsics.checkParameterIsNotNull(renderer, "renderer");
        if (this.b != null) {
            throw new IllegalStateException("Renderer has already set.");
        }
        d dVar = new d(renderer);
        this.d.a(dVar);
        getHolder().addCallback(dVar);
        this.b = renderer;
    }

    public final void a(Runnable event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        this.c.a(event);
    }

    public final void b(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.e.remove(callback);
    }

    public final void a(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (this.e.contains(callback)) {
            return;
        }
        this.e.add(callback);
    }
}
