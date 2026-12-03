package com.finogeeks.lib.applet.h.video.live.pip;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.h.video.PipViewContainer;
import com.finogeeks.lib.applet.interfaces.ILivePlayer;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.LivePlayerParams;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PipLivePlayer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\f\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0017J\u0006\u0010\u001b\u001a\u00020\u0010J\u0014\u0010\u001c\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0006\u0010\u001e\u001a\u00020\u0010R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/live/pip/PipLivePlayer;", "Lcom/finogeeks/lib/applet/media/video/PipViewContainer;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "closeBtn", "Landroid/widget/ImageView;", "getCloseBtn", "()Landroid/widget/ImageView;", "closeBtn$delegate", "Lkotlin/Lazy;", "lifecycleObserver", "com/finogeeks/lib/applet/media/video/live/pip/PipLivePlayer$lifecycleObserver$1", "Lcom/finogeeks/lib/applet/media/video/live/pip/PipLivePlayer$lifecycleObserver$1;", "onInternalClose", "Lkotlin/Function0;", "", "pipLivePlayerContainer", "Landroid/widget/FrameLayout;", "getPipLivePlayerContainer", "()Landroid/widget/FrameLayout;", "pipLivePlayerContainer$delegate", "pipLivePlayerContext", "Lcom/finogeeks/lib/applet/media/video/live/pip/LivePlayerContext;", "remoteLivePlayerContext", "bindLivePlayer", "livePlayerContext", "closePipMode", "setOnInternalClose", "callback", "unbindLivePlayer", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class PipLivePlayer extends PipViewContainer {
    static final /* synthetic */ KProperty[] q = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PipLivePlayer.class), "pipLivePlayerContainer", "getPipLivePlayerContainer()Landroid/widget/FrameLayout;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PipLivePlayer.class), "closeBtn", "getCloseBtn()Landroid/widget/ImageView;"))};
    private final Lazy j;
    private final Lazy k;
    private Function0<Unit> l;
    private com.finogeeks.lib.applet.h.video.live.pip.c m;
    private com.finogeeks.lib.applet.h.video.live.pip.c n;
    private final d o;
    private final Host p;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.e$a */
    /* JADX INFO: compiled from: PipLivePlayer.kt */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f b;
            com.finogeeks.lib.applet.h.video.live.pip.c cVar = PipLivePlayer.this.m;
            if (cVar == null || (b = cVar.b().getB()) == null) {
                return;
            }
            b.a(cVar.g());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.e$b */
    /* JADX INFO: compiled from: PipLivePlayer.kt */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PipLivePlayer.this.a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.e$c */
    /* JADX INFO: compiled from: PipLivePlayer.kt */
    static final class c extends Lambda implements Function0<ImageView> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) PipLivePlayer.this.findViewById(R.id.pip_live_player_close_btn);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.e$d */
    /* JADX INFO: compiled from: PipLivePlayer.kt */
    public static final class d extends LifecycleObserverAdapter {
        d() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onPause() {
            super.onPause();
            com.finogeeks.lib.applet.h.video.live.pip.c cVar = PipLivePlayer.this.n;
            if (cVar != null) {
                cVar.l();
            }
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onResume() {
            super.onResume();
            com.finogeeks.lib.applet.h.video.live.pip.c cVar = PipLivePlayer.this.n;
            if (cVar != null) {
                com.finogeeks.lib.applet.h.video.live.pip.c.a(cVar, false, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.f.e$e */
    /* JADX INFO: compiled from: PipLivePlayer.kt */
    static final class e extends Lambda implements Function0<FrameLayout> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) PipLivePlayer.this.findViewById(R.id.pip_live_player_container);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipLivePlayer(Host host) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.p = host;
        this.j = LazyKt.lazy(new e());
        this.k = LazyKt.lazy(new c());
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_pip_live_player, (ViewGroup) this, true);
        setId(R.id.fin_applet_pip_live_player);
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

    private final FrameLayout getPipLivePlayerContainer() {
        Lazy lazy = this.j;
        KProperty kProperty = q[0];
        return (FrameLayout) lazy.getValue();
    }

    public final void setOnInternalClose(Function0<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.l = callback;
    }

    public final void a(com.finogeeks.lib.applet.h.video.live.pip.c livePlayerContext) {
        ILivePlayer iLivePlayerA;
        Intrinsics.checkParameterIsNotNull(livePlayerContext, "livePlayerContext");
        this.m = livePlayerContext;
        ILivePlayer iLivePlayerC = livePlayerContext.c();
        if (iLivePlayerC == null || (iLivePlayerA = com.finogeeks.lib.applet.h.video.live.c.c.a(this.p)) == null) {
            return;
        }
        LivePlayerParams pipLivePlayerParams = (LivePlayerParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(iLivePlayerC.getLivePlayerParams()), LivePlayerParams.class);
        ShowNativeViewParams pipNativeViewParams = (ShowNativeViewParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(iLivePlayerC.getShowNativeViewParams()), ShowNativeViewParams.class);
        pipNativeViewParams.setPipMode(true);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Intrinsics.checkExpressionValueIsNotNull(pipLivePlayerParams, "pipLivePlayerParams");
        Intrinsics.checkExpressionValueIsNotNull(pipNativeViewParams, "pipNativeViewParams");
        View viewOnCreateLivePlayer = iLivePlayerA.onCreateLivePlayer(context, pipLivePlayerParams, pipNativeViewParams, new com.finogeeks.lib.applet.h.video.live.pip.a());
        this.n = new com.finogeeks.lib.applet.h.video.live.pip.c(this.p, iLivePlayerA, viewOnCreateLivePlayer, livePlayerContext.g());
        FrameLayout pipLivePlayerContainer = getPipLivePlayerContainer();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pipLivePlayerContainer.addView(viewOnCreateLivePlayer, layoutParams);
        com.finogeeks.lib.applet.h.video.live.pip.c cVar = this.n;
        if (cVar != null) {
            com.finogeeks.lib.applet.h.video.live.pip.c.a(cVar, false, 1, null);
        }
        this.p.getLifecycleRegistry().addObserver(this.o);
    }

    public final void b() {
        com.finogeeks.lib.applet.h.video.live.pip.c cVar = this.n;
        if (cVar != null) {
            cVar.l();
        }
        com.finogeeks.lib.applet.h.video.live.pip.c cVar2 = this.n;
        if (cVar2 != null) {
            cVar2.a();
        }
        getPipLivePlayerContainer().removeAllViews();
        this.p.getLifecycleRegistry().removeObserver(this.o);
        this.n = null;
    }

    public final void a() {
        f b2;
        com.finogeeks.lib.applet.h.video.live.pip.c cVar = this.m;
        if (cVar != null) {
            PageCore pageCoreG = cVar.g();
            if (Intrinsics.areEqual((Object) (pageCoreG != null ? Boolean.valueOf(pageCoreG.e()) : null), (Object) true) && (b2 = cVar.b().getB()) != null) {
                PageCore pageCoreG2 = cVar.g();
                b2.d(pageCoreG2 != null ? pageCoreG2.getG0() : null);
            }
            b();
            Function0<Unit> function0 = this.l;
            if (function0 != null) {
                function0.invoke();
            }
            PlayerWindowManager.INSTANCE.liveComponentNotifyEnterOrLeave(cVar.b(), cVar.f(), false);
            PlayerWindowManager.INSTANCE.setLivePlayerInPipMode(null);
        }
    }
}
