package com.finogeeks.lib.applet.h.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AbsVideoPlayer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0018\u0019\u001aB\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/AbsVideoPlayer;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Landroid/content/Context;", f.X, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onDetachedFromWindowByDestroy", "()V", "Lcom/finogeeks/lib/applet/media/video/AbsVideoPlayer$Callback;", "callback", "addOnDrawListener", "(Lcom/finogeeks/lib/applet/media/video/AbsVideoPlayer$Callback;)V", "removeOnDrawListener", "setCallback", "Lcom/finogeeks/lib/applet/media/video/AbsVideoPlayer$VideoOnDrawListener;", "videoOnDrawListener", "Lcom/finogeeks/lib/applet/media/video/AbsVideoPlayer$VideoOnDrawListener;", "Landroid/view/ViewTreeObserver;", "videoViewTreeObserver", "Landroid/view/ViewTreeObserver;", "Callback", "Companion", "VideoOnDrawListener", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class AbsVideoPlayer extends FrameLayout implements ViewAttachLifecycleListener {
    private ViewTreeObserver b;
    private c c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.a$a */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    public interface a {
        void a();
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.a$b */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.a$c */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    private static final class c implements ViewTreeObserver.OnDrawListener {
        private boolean b = true;
        private a c;

        public c(a aVar) {
            this.c = aVar;
        }

        public final void a(a aVar) {
            this.c = aVar;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            if (!this.b) {
                this.b = true;
                return;
            }
            a aVar = this.c;
            if (aVar != null) {
                aVar.a();
            }
            this.b = false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.a$d */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FLog.d$default("AbsVideoPlayer", "addOnDrawListener videoViewTreeObserver： " + AbsVideoPlayer.this.b, null, 4, null);
            ViewTreeObserver viewTreeObserver = AbsVideoPlayer.this.b;
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnDrawListener(AbsVideoPlayer.this.c);
            }
        }
    }

    static {
        new b(null);
    }

    public /* synthetic */ AbsVideoPlayer(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        a();
    }

    public final void setCallback(a aVar) {
        FLog.d$default("AbsVideoPlayer", "setCallback " + aVar, null, 4, null);
        if (aVar == null) {
            a();
        } else {
            a(aVar);
        }
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        ViewAttachLifecycleListener.a.a(ViewAttachLifecycleListener.a, this, null, 1, null);
    }

    private final void a(a aVar) {
        this.b = getViewTreeObserver();
        this.c = new c(aVar);
        post(new d());
    }

    private final void a() {
        c cVar = this.c;
        if (cVar != null) {
            cVar.a(null);
            ViewTreeObserver viewTreeObserver = this.b;
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnDrawListener(cVar);
            }
            FLog.d$default("AbsVideoPlayer", "removeOnDrawListener videoViewTreeObserver： " + this.b, null, 4, null);
        }
        this.c = null;
        this.b = null;
    }
}
