package com.finogeeks.lib.applet.page;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.m, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ViewAttachLifecycleListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u000eJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "", "", "onAttachedToWindowByFirstAdd", "()V", "onDetachedFromWindowByDestroy", "", "withSelf", "releaseKeepView", "(Z)V", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "shouldKeepAlive", "(Lcom/finogeeks/lib/applet/page/PageCore;)Z", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public interface ViewAttachLifecycleListener {
    public static final a a = a.a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.m$a */
    /* JADX INFO: compiled from: ViewAttachLifecycleListener.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener$Companion;", "", "()V", "TAG", "", "setupViewAttachLifecycleListener", "", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class a {
        static final /* synthetic */ a a = new a();

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewAttachLifecycleListener.kt */
        public static final class ViewOnAttachStateChangeListenerC0104a implements View.OnAttachStateChangeListener {
            final /* synthetic */ ViewAttachLifecycleListener b;
            final /* synthetic */ Ref.BooleanRef c;
            final /* synthetic */ Ref.BooleanRef d;
            final /* synthetic */ PageCore e;

            ViewOnAttachStateChangeListenerC0104a(a aVar, ViewAttachLifecycleListener viewAttachLifecycleListener, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, PageCore pageCore) {
                this.b = viewAttachLifecycleListener;
                this.c = booleanRef;
                this.d = booleanRef2;
                this.e = pageCore;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                Intrinsics.checkParameterIsNotNull(v, "v");
                Ref.BooleanRef booleanRef = this.c;
                if (booleanRef.element) {
                    return;
                }
                booleanRef.element = true;
                this.b.onAttachedToWindowByFirstAdd();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                Intrinsics.checkParameterIsNotNull(v, "v");
                FLog.d$default("ViewAttachLifecycleListener", "onViewDetachedFromWindow", null, 4, null);
                if (this.b.shouldKeepAlive(this.e)) {
                    return;
                }
                Ref.BooleanRef booleanRef = this.d;
                if (booleanRef.element) {
                    return;
                }
                booleanRef.element = true;
                this.b.onDetachedFromWindowByDestroy();
                FLog.d$default("ViewAttachLifecycleListener", "onDetachedFromWindowByDestroy", null, 4, null);
                v.removeOnAttachStateChangeListener(this);
            }
        }

        private a() {
        }

        public static /* synthetic */ void a(a aVar, ViewAttachLifecycleListener viewAttachLifecycleListener, PageCore pageCore, int i, Object obj) {
            if ((i & 1) != 0) {
                pageCore = null;
            }
            aVar.a(viewAttachLifecycleListener, pageCore);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(ViewAttachLifecycleListener setupViewAttachLifecycleListener, PageCore pageCore) {
            Intrinsics.checkParameterIsNotNull(setupViewAttachLifecycleListener, "$this$setupViewAttachLifecycleListener");
            if (!(setupViewAttachLifecycleListener instanceof View)) {
                FLog.w$default("ViewAttachLifecycleListener", "setupViewAttachLifecycleListener only support View", null, 4, null);
                return;
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            booleanRef2.element = false;
            ((View) setupViewAttachLifecycleListener).addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0104a(this, setupViewAttachLifecycleListener, booleanRef, booleanRef2, pageCore));
        }
    }

    void onAttachedToWindowByFirstAdd();

    void onDetachedFromWindowByDestroy();

    boolean shouldKeepAlive(PageCore pageCore);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.m$b */
    /* JADX INFO: compiled from: ViewAttachLifecycleListener.kt */
    public static final class b {
        public static void a(ViewAttachLifecycleListener viewAttachLifecycleListener) {
        }

        public static /* synthetic */ boolean a(ViewAttachLifecycleListener viewAttachLifecycleListener, PageCore pageCore, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldKeepAlive");
            }
            if ((i & 1) != 0) {
                pageCore = null;
            }
            return viewAttachLifecycleListener.shouldKeepAlive(pageCore);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean a(ViewAttachLifecycleListener viewAttachLifecycleListener, PageCore pageCore) {
            if (pageCore != null) {
                return pageCore.e();
            }
            if (viewAttachLifecycleListener instanceof Page) {
                return ((Page) viewAttachLifecycleListener).getI();
            }
            if (viewAttachLifecycleListener instanceof PageCore) {
                return ((PageCore) viewAttachLifecycleListener).e();
            }
            if (viewAttachLifecycleListener instanceof View) {
                for (ViewParent parent = ((View) viewAttachLifecycleListener).getParent(); parent != null; parent = parent.getParent()) {
                    if (parent instanceof PageCore) {
                        return ((PageCore) parent).e();
                    }
                    if (parent instanceof Page) {
                        return ((Page) parent).getI();
                    }
                    if (parent instanceof h) {
                        return false;
                    }
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void a(ViewAttachLifecycleListener viewAttachLifecycleListener, boolean z) {
            if (viewAttachLifecycleListener instanceof Page) {
                if (z) {
                    viewAttachLifecycleListener.onDetachedFromWindowByDestroy();
                }
                for (KeyEvent.Callback callback : com.finogeeks.lib.applet.page.n.embed.d.a.b.a((ViewGroup) viewAttachLifecycleListener, ViewAttachLifecycleListener.class)) {
                    if (callback instanceof ViewAttachLifecycleListener) {
                        ((ViewAttachLifecycleListener) callback).onDetachedFromWindowByDestroy();
                    }
                }
            }
        }
    }
}
