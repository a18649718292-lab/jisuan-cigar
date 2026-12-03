package com.finogeeks.lib.applet.h.video.player.pip;

import android.graphics.SurfaceTexture;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.h.video.PipViewContainer;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayerService;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.page.PageCore;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PipPlayer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\n*\u0001+\b\u0007\u0018\u00002\u00020\u0001:\u00013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J2\u0010\u0016\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00070\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0010R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010'R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R3\u0010.\u001a\u001f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00102¨\u00064"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/pip/PipPlayer;", "Lcom/finogeeks/lib/applet/media/video/PipViewContainer;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lkotlin/Function0;", "", "callback", "setOnInternalClose", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;", "videoPlayerContext", "bindPlayer", "(Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;)V", "closePipMode", "()V", "Lkotlin/Function1;", "Landroid/view/Surface;", "Lkotlin/ParameterName;", "name", "surface", "getSurface", "(Lkotlin/jvm/functions/Function1;)V", "unbindPlayer", "Landroid/view/TextureView;", "textureView$delegate", "Lkotlin/Lazy;", "getTextureView", "()Landroid/view/TextureView;", "textureView", "Landroid/widget/ImageView;", "closeBtn$delegate", "getCloseBtn", "()Landroid/widget/ImageView;", "closeBtn", "Landroid/widget/ProgressBar;", "progressBar$delegate", "getProgressBar", "()Landroid/widget/ProgressBar;", "progressBar", "onInternalClose", "Lkotlin/jvm/functions/Function0;", "com/finogeeks/lib/applet/media/video/player/pip/PipPlayer$onPositionChanged$1", "onPositionChanged", "Lcom/finogeeks/lib/applet/media/video/player/pip/PipPlayer$onPositionChanged$1;", "onSurfaceAvailable", "Lkotlin/jvm/functions/Function1;", "remotePlayer", "Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;", "Landroid/view/Surface;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PipPlayer extends PipViewContainer {
    static final /* synthetic */ KProperty[] r = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PipPlayer.class), "textureView", "getTextureView()Landroid/view/TextureView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PipPlayer.class), "closeBtn", "getCloseBtn()Landroid/widget/ImageView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PipPlayer.class), "progressBar", "getProgressBar()Landroid/widget/ProgressBar;"))};
    private final Lazy j;
    private final Lazy k;
    private final Lazy l;
    private Surface m;
    private Function1<? super Surface, Unit> n;
    private com.finogeeks.lib.applet.h.video.player.pip.c o;
    private Function0<Unit> p;
    private final g q;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b$a */
    /* JADX INFO: compiled from: PipPlayer.kt */
    public static final class a implements TextureView.SurfaceTextureListener {
        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
            Intrinsics.checkParameterIsNotNull(surface, "surface");
            PipPlayer.this.m = new Surface(surface);
            Function1 function1 = PipPlayer.this.n;
            if (function1 != null) {
                Surface surface2 = PipPlayer.this.m;
                if (surface2 == null) {
                    Intrinsics.throwNpe();
                }
            }
            PipPlayer.this.n = null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            Intrinsics.checkParameterIsNotNull(surface, "surface");
            PipPlayer.this.n = null;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
            Intrinsics.checkParameterIsNotNull(surface, "surface");
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
            Intrinsics.checkParameterIsNotNull(surface, "surface");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b$b */
    /* JADX INFO: compiled from: PipPlayer.kt */
    static final class b implements View.OnClickListener {
        final /* synthetic */ Host c;

        b(Host host) {
            this.c = host;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.finogeeks.lib.applet.main.f b;
            com.finogeeks.lib.applet.h.video.player.pip.c cVar = PipPlayer.this.o;
            if (cVar == null || (b = this.c.getB()) == null) {
                return;
            }
            b.a(cVar.c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b$c */
    /* JADX INFO: compiled from: PipPlayer.kt */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PipPlayer.this.a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b$d */
    /* JADX INFO: compiled from: PipPlayer.kt */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b$e */
    /* JADX INFO: compiled from: PipPlayer.kt */
    static final class e extends Lambda implements Function1<Surface, Unit> {
        final /* synthetic */ com.finogeeks.lib.applet.h.video.player.pip.c b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.finogeeks.lib.applet.h.video.player.pip.c cVar) {
            super(1);
            this.b = cVar;
        }

        public final void a(Surface it) {
            VideoPlayerService e;
            Intrinsics.checkParameterIsNotNull(it, "it");
            VideoPlayer videoPlayerE = this.b.e();
            if (videoPlayerE == null || (e = videoPlayerE.getE()) == null) {
                return;
            }
            e.b(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Surface surface) {
            a(surface);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b$f */
    /* JADX INFO: compiled from: PipPlayer.kt */
    static final class f extends Lambda implements Function0<ImageView> {
        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) PipPlayer.this.findViewById(R.id.pip_player_close_btn);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b$g */
    /* JADX INFO: compiled from: PipPlayer.kt */
    public static final class g implements com.finogeeks.lib.applet.h.video.player.pip.a {
        g() {
        }

        @Override // com.finogeeks.lib.applet.h.video.player.pip.a
        public void a(VideoPlayer videoPlayer, int i, int i2) {
            Intrinsics.checkParameterIsNotNull(videoPlayer, "videoPlayer");
            ProgressBar progressBar = PipPlayer.this.getProgressBar();
            progressBar.setMax(i2);
            progressBar.setProgress(i);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b$h */
    /* JADX INFO: compiled from: PipPlayer.kt */
    static final class h extends Lambda implements Function0<ProgressBar> {
        h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ProgressBar invoke() {
            return (ProgressBar) PipPlayer.this.findViewById(R.id.pip_player_progress_bar);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b$i */
    /* JADX INFO: compiled from: PipPlayer.kt */
    static final class i extends Lambda implements Function0<TextureView> {
        i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextureView invoke() {
            return (TextureView) PipPlayer.this.findViewById(R.id.pip_player_texture_view);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.g.b$j */
    /* JADX INFO: compiled from: PipPlayer.kt */
    static final class j extends Lambda implements Function1<Surface, Unit> {
        final /* synthetic */ VideoPlayerService b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(VideoPlayerService videoPlayerService) {
            super(1);
            this.b = videoPlayerService;
        }

        public final void a(Surface sf) {
            Intrinsics.checkParameterIsNotNull(sf, "sf");
            this.b.b(sf);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Surface surface) {
            a(surface);
            return Unit.INSTANCE;
        }
    }

    static {
        new d(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipPlayer(Host host) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.j = LazyKt.lazy(new i());
        this.k = LazyKt.lazy(new f());
        this.l = LazyKt.lazy(new h());
        this.q = new g();
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_pip_player, (ViewGroup) this, true);
        setId(R.id.fin_applet_pip_player);
        setBackgroundColor(-16777216);
        getTextureView().setSurfaceTextureListener(new a());
        setOnClickListener(new b(host));
        getCloseBtn().setOnClickListener(new c());
    }

    private final ImageView getCloseBtn() {
        Lazy lazy = this.k;
        KProperty kProperty = r[1];
        return (ImageView) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProgressBar getProgressBar() {
        Lazy lazy = this.l;
        KProperty kProperty = r[2];
        return (ProgressBar) lazy.getValue();
    }

    private final TextureView getTextureView() {
        Lazy lazy = this.j;
        KProperty kProperty = r[0];
        return (TextureView) lazy.getValue();
    }

    public final void setOnInternalClose(Function0<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.p = callback;
    }

    public final void b() {
        com.finogeeks.lib.applet.h.video.player.pip.c cVar = this.o;
        if (cVar != null) {
            VideoPlayer videoPlayerE = cVar.e();
            if (videoPlayerE != null) {
                videoPlayerE.b(this.q);
            }
            VideoPlayer videoPlayerE2 = cVar.e();
            VideoPlayerService e2 = videoPlayerE2 != null ? videoPlayerE2.getE() : null;
            if (e2 != null) {
                e2.a(new j(e2));
            }
            this.n = null;
        }
        this.o = null;
    }

    public final void a(com.finogeeks.lib.applet.h.video.player.pip.c videoPlayerContext) {
        Intrinsics.checkParameterIsNotNull(videoPlayerContext, "videoPlayerContext");
        this.o = videoPlayerContext;
        PlayerOptions playerOptionsB = videoPlayerContext.b();
        if (Intrinsics.areEqual((Object) (playerOptionsB != null ? Boolean.valueOf(playerOptionsB.getPictureInPictureShowProgress()) : null), (Object) true)) {
            getProgressBar().setVisibility(0);
        } else {
            getProgressBar().setVisibility(8);
        }
        a(new e(videoPlayerContext));
        VideoPlayer videoPlayerE = videoPlayerContext.e();
        if (videoPlayerE != null) {
            videoPlayerE.a(this.q);
        }
    }

    public final void a() {
        com.finogeeks.lib.applet.h.video.player.pip.c cVar = this.o;
        if (cVar != null) {
            PageCore pageCoreC = cVar.c();
            if (Intrinsics.areEqual((Object) (pageCoreC != null ? Boolean.valueOf(pageCoreC.e()) : null), (Object) true)) {
                com.finogeeks.lib.applet.main.f b2 = cVar.a().getB();
                if (b2 != null) {
                    b2.d(pageCoreC != null ? pageCoreC.getG0() : null);
                }
            } else {
                VideoPlayer videoPlayerE = cVar.e();
                VideoPlayerService e2 = videoPlayerE != null ? videoPlayerE.getE() : null;
                if (e2 != null) {
                    e2.A();
                }
                if (e2 != null) {
                    e2.b(true);
                }
            }
            b();
            Function0<Unit> function0 = this.p;
            if (function0 != null) {
                function0.invoke();
            }
            PlayerWindowManager.INSTANCE.videoNotifyEnterOrLeave(cVar.a(), cVar, false);
            PlayerWindowManager.INSTANCE.setVideoPlayerInPipMode(null);
        }
    }

    private final void a(Function1<? super Surface, Unit> function1) {
        Surface surface = this.m;
        if (surface == null) {
            this.n = function1;
            return;
        }
        if (surface == null) {
            Intrinsics.throwNpe();
        }
        function1.invoke(surface);
    }
}
