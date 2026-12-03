package com.finogeeks.lib.applet.h.video.live.pip;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.h.video.PipViewContainer;
import com.finogeeks.lib.applet.interfaces.ILivePusher;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.LivePusherParams;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.page.PageCore;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PipLivePusher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f*\u0001\f\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0017J\u0006\u0010\u001f\u001a\u00020\u0010J\u0014\u0010 \u001a\u00020\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0006\u0010\"\u001a\u00020\u0010R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/live/pip/PipLivePusher;", "Lcom/finogeeks/lib/applet/media/video/PipViewContainer;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "closeBtn", "Landroid/widget/ImageView;", "getCloseBtn", "()Landroid/widget/ImageView;", "closeBtn$delegate", "Lkotlin/Lazy;", "lifecycleObserver", "com/finogeeks/lib/applet/media/video/live/pip/PipLivePusher$lifecycleObserver$1", "Lcom/finogeeks/lib/applet/media/video/live/pip/PipLivePusher$lifecycleObserver$1;", "onInternalClose", "Lkotlin/Function0;", "", "pipLivePusherContainer", "Landroid/widget/FrameLayout;", "getPipLivePusherContainer", "()Landroid/widget/FrameLayout;", "pipLivePusherContainer$delegate", "pipLivePusherContext", "Lcom/finogeeks/lib/applet/media/video/live/pip/LivePusherContext;", "getPipLivePusherContext", "()Lcom/finogeeks/lib/applet/media/video/live/pip/LivePusherContext;", "setPipLivePusherContext", "(Lcom/finogeeks/lib/applet/media/video/live/pip/LivePusherContext;)V", "remoteLivePusherContext", "bindLivePusher", "livePusherContext", "closePipMode", "setOnInternalClose", "callback", "unbindLivePusher", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class PipLivePusher extends PipViewContainer {
    static final /* synthetic */ KProperty[] q = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PipLivePusher.class), "pipLivePusherContainer", "getPipLivePusherContainer()Landroid/widget/FrameLayout;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PipLivePusher.class), "closeBtn", "getCloseBtn()Landroid/widget/ImageView;"))};
    private final Lazy j;
    private final Lazy k;
    private Function0<Unit> l;
    private com.finogeeks.lib.applet.h.video.live.pip.d m;
    private com.finogeeks.lib.applet.h.video.live.pip.d n;
    private final d o;
    private final Host p;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.f$a */
    /* JADX INFO: compiled from: PipLivePusher.kt */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f b;
            com.finogeeks.lib.applet.h.video.live.pip.d dVar = PipLivePusher.this.m;
            if (dVar == null || (b = dVar.b().getB()) == null) {
                return;
            }
            b.a(dVar.g());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.f$b */
    /* JADX INFO: compiled from: PipLivePusher.kt */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PipLivePusher.this.a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.f$c */
    /* JADX INFO: compiled from: PipLivePusher.kt */
    static final class c extends Lambda implements Function0<ImageView> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) PipLivePusher.this.findViewById(R.id.pip_live_pusher_close_btn);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.f$d */
    /* JADX INFO: compiled from: PipLivePusher.kt */
    public static final class d extends LifecycleObserverAdapter {
        d() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onPause() {
            super.onPause();
            com.finogeeks.lib.applet.h.video.live.pip.d n = PipLivePusher.this.getN();
            if (n != null) {
                n.l();
            }
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onResume() {
            super.onResume();
            com.finogeeks.lib.applet.h.video.live.pip.d n = PipLivePusher.this.getN();
            if (n != null) {
                com.finogeeks.lib.applet.h.video.live.pip.d.a(n, false, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.f$e */
    /* JADX INFO: compiled from: PipLivePusher.kt */
    static final class e extends Lambda implements Function0<FrameLayout> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) PipLivePusher.this.findViewById(R.id.pip_live_pusher_container);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipLivePusher(Host host) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.p = host;
        this.j = LazyKt.lazy(new e());
        this.k = LazyKt.lazy(new c());
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_pip_live_pusher, (ViewGroup) this, true);
        setId(R.id.fin_applet_pip_live_pusher);
        setBackgroundColor(-16777216);
        setOnClickListener(new a());
        getCloseBtn().setOnClickListener(new b());
        this.o = new d();
    }

    private final ImageView getCloseBtn() {
        Lazy lazy = this.k;
        KProperty kProperty = q[1];
        return (ImageView) lazy.getValue();
    }

    private final FrameLayout getPipLivePusherContainer() {
        Lazy lazy = this.j;
        KProperty kProperty = q[0];
        return (FrameLayout) lazy.getValue();
    }

    public final void b() {
        com.finogeeks.lib.applet.h.video.live.pip.d dVar = this.n;
        if (dVar != null) {
            dVar.l();
        }
        com.finogeeks.lib.applet.h.video.live.pip.d dVar2 = this.n;
        if (dVar2 != null) {
            dVar2.a();
        }
        getPipLivePusherContainer().removeAllViews();
        this.p.getLifecycleRegistry().removeObserver(this.o);
        this.n = null;
        this.m = null;
    }

    /* JADX INFO: renamed from: getPipLivePusherContext, reason: from getter */
    public final com.finogeeks.lib.applet.h.video.live.pip.d getN() {
        return this.n;
    }

    public final void setOnInternalClose(Function0<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.l = callback;
    }

    public final void setPipLivePusherContext(com.finogeeks.lib.applet.h.video.live.pip.d dVar) {
        this.n = dVar;
    }

    public final void a(com.finogeeks.lib.applet.h.video.live.pip.d livePusherContext) {
        ILivePusher iLivePusherA;
        Intrinsics.checkParameterIsNotNull(livePusherContext, "livePusherContext");
        this.m = livePusherContext;
        ILivePusher iLivePusherC = livePusherContext.c();
        if (iLivePusherC == null || (iLivePusherA = com.finogeeks.lib.applet.h.video.live.e.c.a(this.p)) == null) {
            return;
        }
        LivePusherParams pipLivePusherParams = (LivePusherParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(iLivePusherC.getLivePusherParams()), LivePusherParams.class);
        ShowNativeViewParams pipNativeViewParams = (ShowNativeViewParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(iLivePusherC.getShowNativeViewParams()), ShowNativeViewParams.class);
        pipNativeViewParams.setPipMode(true);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Intrinsics.checkExpressionValueIsNotNull(pipLivePusherParams, "pipLivePusherParams");
        Intrinsics.checkExpressionValueIsNotNull(pipNativeViewParams, "pipNativeViewParams");
        View viewOnCreateLivePusher = iLivePusherA.onCreateLivePusher(context, pipLivePusherParams, pipNativeViewParams, new com.finogeeks.lib.applet.h.video.live.pip.b());
        this.n = new com.finogeeks.lib.applet.h.video.live.pip.d(this.p, iLivePusherA, viewOnCreateLivePusher, livePusherContext.g());
        getPipLivePusherContainer().addView(viewOnCreateLivePusher);
        com.finogeeks.lib.applet.h.video.live.pip.d dVar = this.n;
        if (dVar != null) {
            com.finogeeks.lib.applet.h.video.live.pip.d.a(dVar, false, 1, null);
        }
        this.p.getLifecycleRegistry().addObserver(this.o);
    }

    public final void a() {
        f b2;
        com.finogeeks.lib.applet.h.video.live.pip.d dVar = this.m;
        if (dVar != null) {
            PageCore pageCoreG = dVar.g();
            if (Intrinsics.areEqual((Object) (pageCoreG != null ? Boolean.valueOf(pageCoreG.e()) : null), (Object) true) && (b2 = dVar.b().getB()) != null) {
                PageCore pageCoreG2 = dVar.g();
                b2.d(pageCoreG2 != null ? pageCoreG2.getG0() : null);
            }
            b();
            Function0<Unit> function0 = this.l;
            if (function0 != null) {
                function0.invoke();
            }
            PlayerWindowManager.INSTANCE.liveComponentNotifyEnterOrLeave(dVar.b(), dVar.f(), false);
            PlayerWindowManager.INSTANCE.setLivePusherInPipMode(null);
        }
    }
}
