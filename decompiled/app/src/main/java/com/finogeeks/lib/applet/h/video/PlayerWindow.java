package com.finogeeks.lib.applet.h.video;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.h.video.live.pip.PipLivePlayer;
import com.finogeeks.lib.applet.h.video.live.pip.PipLivePusher;
import com.finogeeks.lib.applet.h.video.player.pip.PipPlayer;
import com.finogeeks.lib.applet.main.MeasureManager;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayerService;
import com.finogeeks.lib.applet.model.LivePlayerParams;
import com.finogeeks.lib.applet.modules.ext.s;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PlayerWindow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001YB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0010J+\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0010J\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u0010J\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\u0010J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\"¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\"¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020\"¢\u0006\u0004\b'\u0010$J\r\u0010(\u001a\u00020\"¢\u0006\u0004\b(\u0010$J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\u0010J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,J\u001d\u00100\u001a\u00020*2\u0006\u0010-\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J/\u00104\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\u00020\b2\u0006\u00107\u001a\u0002062\u0006\u00103\u001a\u000202¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u00020:2\u0006\u00103\u001a\u000202¢\u0006\u0004\b<\u0010=J\u001d\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020>2\u0006\u00103\u001a\u000202¢\u0006\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010CR\u0014\u0010E\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010F\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010HR\u0016\u0010I\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010U\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010W\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/PlayerWindow;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Landroid/content/res/Configuration;", "newConfig", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/finogeeks/lib/applet/media/video/PipViewContainer;", "pipView", "changePipViewPosition", "(Lcom/finogeeks/lib/applet/media/video/PipViewContainer;)V", "closeLivePlayerPipMode", "()V", "closeLivePusherPipMode", "closeVideoPipMode", "", "widthRatio", "heightRatio", "Lkotlin/Pair;", "getDstPipPlayerSize", "(II)Lkotlin/Pair;", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;", "hideNewFullscreenPlayer", "()Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;", "Landroid/view/View;", "hidePIPViewAnim", "(Landroid/view/View;)V", "hidePipLivePlayer", "hidePipLivePusher", "hidePipVideoPlayer", "", "isInFullscreenMode", "()Z", "isInPipMode", "isLivePlayerInPipMode", "isLivePusherInPipMode", "isVideoInPipMode", "pipViewScreenChange", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "showFullscreenPlayer", "()Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "videoPlayerService", "", "sessionId", "showNewFullscreenPlayer", "(Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;J)Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "Landroid/graphics/Rect;", "rectFrom", "showPIPViewAnim", "(Landroid/view/View;IILandroid/graphics/Rect;)V", "Lcom/finogeeks/lib/applet/media/video/live/pip/LivePlayerContext;", "livePlayerContext", "showPipLivePlayer", "(Lcom/finogeeks/lib/applet/media/video/live/pip/LivePlayerContext;Landroid/graphics/Rect;)V", "Lcom/finogeeks/lib/applet/media/video/live/pip/LivePusherContext;", "livePusherContext", "showPipLivePusher", "(Lcom/finogeeks/lib/applet/media/video/live/pip/LivePusherContext;Landroid/graphics/Rect;)V", "Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;", "videoPlayerContext", "showPipVideoPlayer", "(Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;Landroid/graphics/Rect;)V", "WIDTH_HORIZONTAL", "I", "WIDTH_VERTICAL", "dockEdge", "fullscreenPlayer", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "Lcom/finogeeks/lib/applet/main/host/Host;", "isOnConfigurationChanged", "Z", "Lcom/finogeeks/lib/applet/media/video/live/pip/PipLivePlayer;", "pipLivePlayer", "Lcom/finogeeks/lib/applet/media/video/live/pip/PipLivePlayer;", "Lcom/finogeeks/lib/applet/media/video/live/pip/PipLivePusher;", "pipLivePusher", "Lcom/finogeeks/lib/applet/media/video/live/pip/PipLivePusher;", "Lcom/finogeeks/lib/applet/media/video/player/pip/PipPlayer;", "pipPlayer", "Lcom/finogeeks/lib/applet/media/video/player/pip/PipPlayer;", "Landroid/os/Handler;", "pipViewHandler", "Landroid/os/Handler;", "viewRect", "Landroid/graphics/Rect;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PlayerWindow extends FrameLayout {
    private final PipPlayer b;
    private final PipLivePlayer c;
    private final PipLivePusher d;
    private VideoPlayer e;
    private final int f;
    private final int g;
    private final int h;
    private Rect i;
    private final Handler j;
    private boolean k;
    private final Host l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$a */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ PipPlayer b;
        final /* synthetic */ PlayerWindow c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(PipPlayer pipPlayer, PlayerWindow playerWindow) {
            super(0);
            this.b = pipPlayer;
            this.c = playerWindow;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.c.i = null;
            this.b.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$b */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ PipLivePlayer b;
        final /* synthetic */ PlayerWindow c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(PipLivePlayer pipLivePlayer, PlayerWindow playerWindow) {
            super(0);
            this.b = pipLivePlayer;
            this.c = playerWindow;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.c.i = null;
            this.b.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$c */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ PipLivePusher b;
        final /* synthetic */ PlayerWindow c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PipLivePusher pipLivePusher, PlayerWindow playerWindow) {
            super(0);
            this.b = pipLivePusher;
            this.c = playerWindow;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.c.i = null;
            this.b.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$d */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$e */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    static final class e implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;
        final /* synthetic */ ViewGroup.LayoutParams b;

        e(PlayerWindow playerWindow, View view, ViewGroup.LayoutParams layoutParams) {
            this.a = view;
            this.b = layoutParams;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ViewGroup.LayoutParams layoutParams = this.b;
            Object animatedValue = it.getAnimatedValue();
            if (animatedValue == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            layoutParams.width = ((Integer) animatedValue).intValue();
            this.a.setLayoutParams(this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$f */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    static final class f implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;
        final /* synthetic */ ViewGroup.LayoutParams b;

        f(PlayerWindow playerWindow, View view, ViewGroup.LayoutParams layoutParams) {
            this.a = view;
            this.b = layoutParams;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ViewGroup.LayoutParams layoutParams = this.b;
            Object animatedValue = it.getAnimatedValue();
            if (animatedValue == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            layoutParams.height = ((Integer) animatedValue).intValue();
            this.a.setLayoutParams(this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$g */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    public static final class g extends com.finogeeks.lib.applet.h.video.d {
        final /* synthetic */ View a;

        g(PlayerWindow playerWindow, View view, ViewGroup.LayoutParams layoutParams) {
            this.a = view;
        }

        @Override // com.finogeeks.lib.applet.h.video.d, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            super.onAnimationEnd(animation);
            this.a.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$h */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    public static final class h extends com.finogeeks.lib.applet.h.video.d {
        final /* synthetic */ ValueAnimator a;

        h(ValueAnimator valueAnimator) {
            this.a = valueAnimator;
        }

        @Override // com.finogeeks.lib.applet.h.video.d, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            super.onAnimationCancel(animation);
            this.a.removeAllUpdateListeners();
        }

        @Override // com.finogeeks.lib.applet.h.video.d, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            super.onAnimationEnd(animation);
            this.a.removeAllUpdateListeners();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$i */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    public static final class i extends com.finogeeks.lib.applet.h.video.d {
        final /* synthetic */ ValueAnimator a;

        i(ValueAnimator valueAnimator) {
            this.a = valueAnimator;
        }

        @Override // com.finogeeks.lib.applet.h.video.d, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            super.onAnimationCancel(animation);
            this.a.removeAllUpdateListeners();
        }

        @Override // com.finogeeks.lib.applet.h.video.d, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            super.onAnimationEnd(animation);
            this.a.removeAllUpdateListeners();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$j */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    static final class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerWindow playerWindow = PlayerWindow.this;
            playerWindow.a((PipViewContainer) playerWindow.b);
            PlayerWindow.this.k = true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$k */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    static final class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerWindow playerWindow = PlayerWindow.this;
            playerWindow.a((PipViewContainer) playerWindow.c);
            PlayerWindow.this.k = true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$l */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    static final class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerWindow playerWindow = PlayerWindow.this;
            playerWindow.a((PipViewContainer) playerWindow.d);
            com.finogeeks.lib.applet.h.video.live.pip.d pipLivePusherContext = PlayerWindow.this.d.getN();
            if (pipLivePusherContext != null) {
                com.finogeeks.lib.applet.h.video.live.pip.d.a(pipLivePusherContext, false, 1, null);
            }
            PlayerWindow.this.k = true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$m */
    /* JADX INFO: compiled from: PlayerWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/finogeeks/lib/applet/media/video/PlayerWindow$showPIPViewAnim$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class m implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ Rect f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$m$a */
        /* JADX INFO: compiled from: PlayerWindow.kt */
        static final class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ ViewGroup.LayoutParams b;

            a(float f, float f2, ViewGroup.LayoutParams layoutParams, Pair pair) {
                this.b = layoutParams;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                ViewGroup.LayoutParams layoutParams = this.b;
                Object animatedValue = it.getAnimatedValue();
                if (animatedValue == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                layoutParams.width = ((Integer) animatedValue).intValue();
                m.this.c.setLayoutParams(this.b);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$m$b */
        /* JADX INFO: compiled from: PlayerWindow.kt */
        static final class b implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ ViewGroup.LayoutParams b;

            b(float f, float f2, ViewGroup.LayoutParams layoutParams, Pair pair) {
                this.b = layoutParams;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                ViewGroup.LayoutParams layoutParams = this.b;
                Object animatedValue = it.getAnimatedValue();
                if (animatedValue == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                layoutParams.height = ((Integer) animatedValue).intValue();
                m.this.c.setLayoutParams(this.b);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$m$c */
        /* JADX INFO: compiled from: PlayerWindow.kt */
        public static final class c extends com.finogeeks.lib.applet.h.video.d {
            final /* synthetic */ ValueAnimator a;

            c(ValueAnimator valueAnimator) {
                this.a = valueAnimator;
            }

            @Override // com.finogeeks.lib.applet.h.video.d, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkParameterIsNotNull(animation, "animation");
                super.onAnimationCancel(animation);
                this.a.removeAllUpdateListeners();
            }

            @Override // com.finogeeks.lib.applet.h.video.d, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkParameterIsNotNull(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.removeAllUpdateListeners();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.c$m$d */
        /* JADX INFO: compiled from: PlayerWindow.kt */
        public static final class d extends com.finogeeks.lib.applet.h.video.d {
            final /* synthetic */ ValueAnimator a;

            d(ValueAnimator valueAnimator) {
                this.a = valueAnimator;
            }

            @Override // com.finogeeks.lib.applet.h.video.d, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkParameterIsNotNull(animation, "animation");
                super.onAnimationCancel(animation);
                this.a.removeAllUpdateListeners();
            }

            @Override // com.finogeeks.lib.applet.h.video.d, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkParameterIsNotNull(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.removeAllUpdateListeners();
            }
        }

        m(View view, int i, int i2, Rect rect) {
            this.c = view;
            this.d = i;
            this.e = i2;
            this.f = rect;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.c.getWidth() == 0 || this.c.getHeight() == 0) {
                return;
            }
            PlayerWindow.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.c.setPivotX(0.0f);
            this.c.setPivotY(0.0f);
            Pair pairA = PlayerWindow.this.a(this.d, this.e);
            float width = (PlayerWindow.this.getWidth() - ((Number) pairA.getFirst()).intValue()) - PlayerWindow.this.f;
            float height = (PlayerWindow.this.getHeight() - ((Number) pairA.getSecond()).intValue()) - PlayerWindow.this.f;
            View view = this.c;
            view.setTranslationX(this.f.left);
            view.setTranslationY(this.f.top);
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            AnimatorSet animatorSet = new AnimatorSet();
            View view2 = this.c;
            float[] fArr = {view2.getTranslationX(), width};
            View view3 = this.c;
            float[] fArr2 = {view3.getTranslationY(), height};
            ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(layoutParams.width, ((Number) pairA.getFirst()).intValue());
            valueAnimatorOfInt.addUpdateListener(new a(width, height, layoutParams, pairA));
            valueAnimatorOfInt.addListener(new c(valueAnimatorOfInt));
            ValueAnimator valueAnimatorOfInt2 = ObjectAnimator.ofInt(layoutParams.height, ((Number) pairA.getSecond()).intValue());
            valueAnimatorOfInt2.addUpdateListener(new b(width, height, layoutParams, pairA));
            valueAnimatorOfInt2.addListener(new d(valueAnimatorOfInt2));
            animatorSet.playTogether(ObjectAnimator.ofFloat(view2, "translationX", fArr), ObjectAnimator.ofFloat(view3, "translationY", fArr2), valueAnimatorOfInt, valueAnimatorOfInt2);
            Context context = PlayerWindow.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            animatorSet.setDuration(context.getResources().getInteger(R.integer.config_shortAnimTime));
            animatorSet.start();
        }
    }

    static {
        new d(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PlayerWindow(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.l = host;
        PipPlayer pipPlayer = new PipPlayer(host);
        pipPlayer.setOnInternalClose(new a(pipPlayer, this));
        this.b = pipPlayer;
        PipLivePlayer pipLivePlayer = new PipLivePlayer(host);
        pipLivePlayer.setOnInternalClose(new b(pipLivePlayer, this));
        this.c = pipLivePlayer;
        PipLivePusher pipLivePusher = new PipLivePusher(host);
        pipLivePusher.setOnInternalClose(new c(pipLivePusher, this));
        this.d = pipLivePusher;
        VideoPlayer videoPlayer = new VideoPlayer(host, null, 2, null == true ? 1 : 0);
        videoPlayer.setVisibility(8);
        videoPlayer.setTag("FullscreenPlayer");
        this.e = videoPlayer;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f = s.a((Number) 16, context);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        Resources resources = context2.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        this.g = (int) (200 * resources.getDisplayMetrics().density);
        Context context3 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        Resources resources2 = context3.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources2, "context.resources");
        this.h = (int) (120 * resources2.getDisplayMetrics().density);
        this.j = new Handler(Looper.getMainLooper());
        this.k = true;
        setBackgroundColor(0);
        addView(this.e, new FrameLayout.LayoutParams(-1, -1));
        pipPlayer.setVisibility(8);
        addView(pipPlayer);
        pipLivePlayer.setVisibility(8);
        addView(pipLivePlayer);
        pipLivePusher.setVisibility(8);
        addView(pipLivePusher);
    }

    public final void e() {
        a((View) this.c);
        this.c.b();
    }

    public final void f() {
        a((View) this.d);
        this.d.b();
    }

    public final void g() {
        a((View) this.b);
        this.b.b();
    }

    public final boolean h() {
        return this.e.getVisibility() == 0;
    }

    public final boolean i() {
        return l() || j() || k();
    }

    public final boolean j() {
        return this.c.getVisibility() == 0;
    }

    public final boolean k() {
        return this.d.getVisibility() == 0;
    }

    public final boolean l() {
        return this.b.getVisibility() == 0;
    }

    public final void m() {
        if (l()) {
            this.j.postDelayed(new j(), 500L);
            return;
        }
        if (j()) {
            this.j.postDelayed(new k(), 500L);
        } else if (k()) {
            com.finogeeks.lib.applet.h.video.live.pip.d pipLivePusherContext = this.d.getN();
            if (pipLivePusherContext != null) {
                pipLivePusherContext.l();
            }
            this.j.postDelayed(new l(), 800L);
        }
    }

    public final VideoPlayer n() {
        this.e.setVisibility(0);
        return this.e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (i() && this.k) {
            this.k = false;
            m();
        }
    }

    public final void b() {
        this.d.a();
    }

    public final void c() {
        this.b.a();
    }

    public final VideoPlayerService d() {
        VideoPlayerService videoPlayerService = this.e.getE();
        this.e.setVisibility(8);
        this.e.r();
        if (videoPlayerService != null) {
            videoPlayerService.b(100);
        }
        return videoPlayerService;
    }

    public final void a(com.finogeeks.lib.applet.h.video.live.pip.d livePusherContext, Rect rectFrom) {
        View viewE;
        Intrinsics.checkParameterIsNotNull(livePusherContext, "livePusherContext");
        Intrinsics.checkParameterIsNotNull(rectFrom, "rectFrom");
        if (k() || (viewE = livePusherContext.e()) == null) {
            return;
        }
        a(this.d, viewE.getWidth(), viewE.getHeight(), rectFrom);
        setVisibility(0);
        this.d.setVisibility(0);
        this.d.a(livePusherContext);
        this.i = rectFrom;
    }

    public final void a(com.finogeeks.lib.applet.h.video.live.pip.c livePlayerContext, Rect rectFrom) {
        View viewE;
        Intrinsics.checkParameterIsNotNull(livePlayerContext, "livePlayerContext");
        Intrinsics.checkParameterIsNotNull(rectFrom, "rectFrom");
        if (j() || (viewE = livePlayerContext.e()) == null) {
            return;
        }
        int width = viewE.getWidth();
        int height = viewE.getHeight();
        LivePlayerParams livePlayerParamsD = livePlayerContext.d();
        if (Intrinsics.areEqual(livePlayerParamsD != null ? livePlayerParamsD.getOrientation() : null, "horizontal")) {
            a(this.c, height, width, rectFrom);
        } else {
            a(this.c, width, height, rectFrom);
        }
        setVisibility(0);
        this.c.setVisibility(0);
        this.c.a(livePlayerContext);
        this.i = rectFrom;
    }

    public final void a(com.finogeeks.lib.applet.h.video.player.pip.c videoPlayerContext, Rect rectFrom) {
        Intrinsics.checkParameterIsNotNull(videoPlayerContext, "videoPlayerContext");
        Intrinsics.checkParameterIsNotNull(rectFrom, "rectFrom");
        if (l()) {
            return;
        }
        VideoPlayer videoPlayerE = videoPlayerContext.e();
        int videoWidth = videoPlayerE != null ? videoPlayerE.getVideoWidth() : 0;
        VideoPlayer videoPlayerE2 = videoPlayerContext.e();
        a(this.b, videoWidth, videoPlayerE2 != null ? videoPlayerE2.getVideoHeight() : 0, rectFrom);
        setVisibility(0);
        this.b.setVisibility(0);
        this.b.a(videoPlayerContext);
        this.i = rectFrom;
    }

    public final void a() {
        this.c.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PipViewContainer pipViewContainer) {
        MeasureManager measureManagerB0;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        if (resources.getConfiguration().orientation == 2) {
            pipViewContainer.setTranslationX((getWidth() - pipViewContainer.getWidth()) - pipViewContainer.getH());
            Host host = this.l;
            pipViewContainer.setTranslationY((!(host instanceof AppHost) || (measureManagerB0 = ((AppHost) host).getC0()) == null) ? 0 : measureManagerB0.e());
        } else {
            pipViewContainer.setTranslationX((getWidth() - pipViewContainer.getWidth()) - pipViewContainer.getH());
            pipViewContainer.setTranslationY((getHeight() - pipViewContainer.getHeight()) - pipViewContainer.getH());
        }
    }

    public final VideoPlayer a(VideoPlayerService videoPlayerService, long j2) {
        Intrinsics.checkParameterIsNotNull(videoPlayerService, "videoPlayerService");
        this.e.setVisibility(0);
        videoPlayerService.b(101);
        this.e.a(videoPlayerService, j2);
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, Integer> a(int i2, int i3) {
        int i4;
        if (i2 >= i3) {
            i4 = this.g;
        } else {
            i4 = this.h;
        }
        return new Pair<>(Integer.valueOf(i4), Integer.valueOf((int) ((i4 * i3) / i2)));
    }

    private final void a(View view, int i2, int i3, Rect rect) {
        getViewTreeObserver().addOnGlobalLayoutListener(new m(view, i2, i3, rect));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = rect.width();
        layoutParams.height = rect.height();
        view.requestLayout();
    }

    private final void a(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[4];
        float translationX = view.getTranslationX();
        Rect rect = this.i;
        animatorArr[0] = ObjectAnimator.ofFloat(view, "translationX", translationX, rect != null ? rect.left : 0.0f);
        float translationY = view.getTranslationY();
        Rect rect2 = this.i;
        animatorArr[1] = ObjectAnimator.ofFloat(view, "translationY", translationY, rect2 != null ? rect2.top : 0.0f);
        int i2 = layoutParams.width;
        Rect rect3 = this.i;
        ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(i2, rect3 != null ? rect3.width() : i2);
        valueAnimatorOfInt.addUpdateListener(new e(this, view, layoutParams));
        valueAnimatorOfInt.addListener(new h(valueAnimatorOfInt));
        animatorArr[2] = valueAnimatorOfInt;
        int i3 = layoutParams.height;
        Rect rect4 = this.i;
        ValueAnimator valueAnimatorOfInt2 = ObjectAnimator.ofInt(i3, rect4 != null ? rect4.height() : i3);
        valueAnimatorOfInt2.addUpdateListener(new f(this, view, layoutParams));
        valueAnimatorOfInt2.addListener(new i(valueAnimatorOfInt2));
        animatorArr[3] = valueAnimatorOfInt2;
        animatorSet.playTogether(animatorArr);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        animatorSet.setDuration(context.getResources().getInteger(R.integer.config_shortAnimTime));
        animatorSet.addListener(new g(this, view, layoutParams));
        animatorSet.start();
    }
}
