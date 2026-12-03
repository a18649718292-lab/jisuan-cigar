package com.finogeeks.lib.applet.g.canvas.executor;

import android.view.SurfaceHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.d.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RenderExecutor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\u0005*\u0001\u001d\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u0007H&¢\u0006\u0004\b\u0011\u0010\u0004J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0004J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0013\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/game/canvas/executor/RenderExecutor;", "Lcom/finogeeks/lib/applet/game/canvas/executor/Executor;", "Landroid/view/SurfaceHolder$Callback;", "<init>", "()V", "Landroid/view/SurfaceHolder;", "holder", "", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "", "format", "width", "height", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceDestroyed", "onRequestRender", "requestRender", "renderMode", "setRenderMode", "(I)V", "stopContinuouslyRendering", "", "isContinuouslyRendering", "()Z", "isSurfaceAvailable", "Z", "I", "com/finogeeks/lib/applet/game/canvas/executor/RenderExecutor$renderTask$1", "renderTask", "Lcom/finogeeks/lib/applet/game/canvas/executor/RenderExecutor$renderTask$1;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class RenderExecutor extends Executor implements SurfaceHolder.Callback {
    private int f = 1;
    private final b g = new b();
    private boolean h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.d.c$a */
    /* JADX INFO: compiled from: RenderExecutor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.d.d.c$b */
    /* JADX INFO: compiled from: RenderExecutor.kt */
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RenderExecutor.this.h) {
                RenderExecutor.this.g();
                if (RenderExecutor.this.i() && RenderExecutor.this.getD()) {
                    RenderExecutor.this.a(this);
                }
            }
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i() {
        return this.f == 1 && this.h;
    }

    private final void j() {
        b(this.g);
    }

    public abstract void g();

    public final void h() {
        if (this.h && !i()) {
            c(this.g);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        if (i()) {
            a(this.g);
        }
    }

    public void surfaceCreated(SurfaceHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        this.h = true;
    }

    public void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        j();
        this.h = false;
    }

    public final void a(int i) {
        if (i != 1 && i != 0) {
            throw new IllegalArgumentException("renderMode must be RENDER_MODE_CONTINUOUSLY or RENDER_MODE_WHEN_DIRTY");
        }
        if (this.f == i) {
            return;
        }
        this.f = i;
        if (i()) {
            h();
        }
    }
}
