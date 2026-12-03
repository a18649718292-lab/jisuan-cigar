package com.finogeeks.lib.applet.h.video.player.danmu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.h.video.player.PlayListener;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.huawei.hms.network.embedded.k;
import com.umeng.analytics.pro.f;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.e.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: DMTextureView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001WB/\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\u001aJ\u0017\u0010\"\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0017¢\u0006\u0004\b%\u0010\u001aJ\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\f¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020,¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0014¢\u0006\u0004\b/\u0010\u001fJ/\u00103\u001a\u00020\u00142\u0006\u00100\u001a\u00020\f2\u0016\u00102\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f01\"\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00142\u0006\u00105\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u0010+J\u0017\u00108\u001a\u00020\u00142\u0006\u00107\u001a\u00020\fH\u0016¢\u0006\u0004\b8\u0010+J!\u0010<\u001a\u00020\u00142\u0006\u0010:\u001a\u0002092\b\b\u0002\u0010;\u001a\u00020\fH\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0014H\u0002¢\u0006\u0004\b>\u0010\u001fJ\r\u0010?\u001a\u00020\u0014¢\u0006\u0004\b?\u0010\u001fR\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0017\u0010J\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010P\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010V¨\u0006X"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/danmu/DMTextureView;", "Landroid/view/TextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lcom/finogeeks/lib/applet/media/video/player/danmu/DM;", "Lcom/finogeeks/lib/applet/media/video/player/PlayListener;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "videoPlayer", "Landroid/content/Context;", f.X, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/SurfaceTexture;", "surface", "width", "height", "", "onSurfaceTextureAvailable", "(Landroid/graphics/SurfaceTexture;II)V", "", "sameLayer", "setIsSameLayer", "(Z)V", "onSurfaceTextureSizeChanged", "onSurfaceTextureDestroyed", "(Landroid/graphics/SurfaceTexture;)Z", "onDetachedFromWindowByDestroy", "()V", "hasWindowFocus", "onWindowFocusChanged", "onSurfaceTextureUpdated", "(Landroid/graphics/SurfaceTexture;)V", k.g, "setDanmuEnable", "Lcom/finogeeks/lib/applet/media/video/player/danmu/control/Controller;", "getController", "()Lcom/finogeeks/lib/applet/media/video/player/danmu/control/Controller;", "position", "handlePrintDanmu", "(I)V", "Landroid/view/Surface;", "initController", "(Landroid/view/Surface;)V", "initForChange", "what", "", "extra", "onEvent", "(I[Ljava/lang/Integer;)V", "mode", "onMode", "status", "onStatus", "", "text", TypedValues.Custom.S_COLOR, "printDanmu", "(Ljava/lang/String;I)V", "releaseRes", "reloadDanmuList", "Ljava/util/LinkedList;", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$DanmakuItem;", "myDanmuList", "Ljava/util/LinkedList;", "getMyDanmuList", "()Ljava/util/LinkedList;", "Lcom/finogeeks/lib/applet/media/video/player/danmu/control/Controller$Builder;", "builder", "Lcom/finogeeks/lib/applet/media/video/player/danmu/control/Controller$Builder;", "Lcom/finogeeks/lib/applet/media/video/player/danmu/DanmuEmitter;", "emitter", "Lcom/finogeeks/lib/applet/media/video/player/danmu/DanmuEmitter;", "getEmitter", "()Lcom/finogeeks/lib/applet/media/video/player/danmu/DanmuEmitter;", "lastDanmuPosition", "I", "mController", "Lcom/finogeeks/lib/applet/media/video/player/danmu/control/Controller;", "mIsSameLayer", "Z", "mSurface", "Landroid/view/Surface;", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class DMTextureView extends TextureView implements TextureView.SurfaceTextureListener, com.finogeeks.lib.applet.h.video.player.danmu.a, PlayListener, ViewAttachLifecycleListener {
    private Surface b;
    private com.finogeeks.lib.applet.h.video.player.danmu.h.a c;
    private final com.finogeeks.lib.applet.h.d.h.e.h.a.f d;
    private boolean e;
    private final DanmuEmitter f;
    private int g;
    private final LinkedList<PlayerOptions.DanmakuItem> h;
    private final VideoPlayer i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.e.b$a */
    /* JADX INFO: compiled from: DMTextureView.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.e.b$b */
    /* JADX INFO: compiled from: DMTextureView.kt */
    static final class b extends Lambda implements Function1<List<? extends PlayerOptions.DanmakuItem>, Unit> {
        b() {
            super(1);
        }

        public final void a(List<PlayerOptions.DanmakuItem> dms) {
            Intrinsics.checkParameterIsNotNull(dms, "dms");
            for (PlayerOptions.DanmakuItem danmakuItem : dms) {
                DMTextureView.this.a(danmakuItem.getText(), danmakuItem.getColorValue());
            }
            if (!DMTextureView.this.getMyDanmuList().isEmpty()) {
                while (!DMTextureView.this.getMyDanmuList().isEmpty()) {
                    PlayerOptions.DanmakuItem danmakuItemRemove = DMTextureView.this.getMyDanmuList().remove(0);
                    Intrinsics.checkExpressionValueIsNotNull(danmakuItemRemove, "myDanmuList.removeAt(0)");
                    PlayerOptions.DanmakuItem danmakuItem2 = danmakuItemRemove;
                    DMTextureView.this.a(danmakuItem2.getText(), danmakuItem2.getColorValue());
                    DMTextureView.this.getF().a(danmakuItem2);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends PlayerOptions.DanmakuItem> list) {
            a(list);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.e.b$c */
    /* JADX INFO: compiled from: DMTextureView.kt */
    static final class c implements com.finogeeks.lib.applet.h.video.player.danmu.g.b {
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        c(int i, String str) {
            this.b = i;
            this.c = str;
        }

        @Override // com.finogeeks.lib.applet.h.video.player.danmu.g.b
        public final TextView a() {
            TextView textView = new TextView(DMTextureView.this.getContext());
            textView.setTextColor(this.b);
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setText(this.c);
            return textView;
        }
    }

    static {
        new a(null);
    }

    public /* synthetic */ DMTextureView(VideoPlayer videoPlayer, Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(videoPlayer, context, (i2 & 4) != 0 ? null : attributeSet, (i2 & 8) != 0 ? 0 : i);
    }

    private final void c() {
        Surface surface = this.b;
        if (surface != null) {
            if (surface != null) {
                surface.release();
            }
            this.b = null;
        }
        com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar = this.c;
        if (aVar != null) {
            if (aVar != null) {
                aVar.b();
            }
            this.c = null;
        }
    }

    @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
    public void a(int i) {
    }

    public final void b() {
        this.f.a(this.i.getR().getDanmuList());
    }

    /* JADX INFO: renamed from: getController, reason: from getter */
    public com.finogeeks.lib.applet.h.video.player.danmu.h.a getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: getEmitter, reason: from getter */
    public final DanmuEmitter getF() {
        return this.f;
    }

    public final LinkedList<PlayerOptions.DanmakuItem> getMyDanmuList() {
        return this.h;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        c();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
        com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar;
        Intrinsics.checkParameterIsNotNull(surface, "surface");
        Surface surface2 = new Surface(surface);
        this.b = surface2;
        this.c = this.d.a(new com.finogeeks.lib.applet.h.video.player.danmu.h.c(surface2)).e(width).a(height).a();
        if (this.e || !this.f.getB() || (aVar = this.c) == null) {
            return;
        }
        aVar.f();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkParameterIsNotNull(surface, "surface");
        if (this.e) {
            return true;
        }
        c();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        Intrinsics.checkParameterIsNotNull(surface, "surface");
        com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar = this.c;
        if (aVar != null) {
            aVar.a(width, height);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkParameterIsNotNull(surface, "surface");
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
    }

    public final void setDanmuEnable(boolean enable) {
        com.finogeeks.lib.applet.h.video.player.danmu.h.a c2;
        int i = 4;
        FLog.d$default("DMTextureView", "setDanmuEnable enable = " + enable + ' ', null, 4, null);
        boolean zIsSameLayer = this.i.getR().isSameLayer();
        this.f.a(enable);
        com.finogeeks.lib.applet.h.video.player.danmu.h.a c3 = getC();
        if (c3 != null) {
            c3.a();
        }
        if (!enable) {
            i = 8;
        } else if (!zIsSameLayer) {
            i = 0;
        }
        setVisibility(i);
        if (!enable || zIsSameLayer || (c2 = getC()) == null) {
            return;
        }
        c2.f();
    }

    public final void setIsSameLayer(boolean sameLayer) {
        this.e = sameLayer;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DMTextureView(VideoPlayer videoPlayer, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(videoPlayer, "videoPlayer");
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.i = videoPlayer;
        this.f = new DanmuEmitter();
        this.h = new LinkedList<>();
        ViewAttachLifecycleListener.a.a(ViewAttachLifecycleListener.a, this, null, 1, null);
        setSurfaceTextureListener(this);
        setOpaque(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DMTextureView, i, 0);
        Intrinsics.checkExpressionValueIsNotNull(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ureView, defStyleAttr, 0)");
        d dVarA = d.a(typedArrayObtainStyledAttributes.getInt(R.styleable.DMTextureView_dm_direction, d.RIGHT_LEFT.b));
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.DMTextureView_dm_span, m.a((View) this, 2));
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.DMTextureView_dm_sleep, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.DMTextureView_dm_span_time, 0);
        com.finogeeks.lib.applet.h.d.h.e.h.a.f fVarG = new com.finogeeks.lib.applet.h.d.h.e.h.a.f().a(dVarA).c(dimensionPixelOffset).b(i2).d(i3).f(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.DMTextureView_dm_h_space, m.a((View) this, 10))).g(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.DMTextureView_dm_v_space, m.a((View) this, 10)));
        Intrinsics.checkExpressionValueIsNotNull(fVarG, "Controller.Builder()\n   …       .setvSpace(vSpace)");
        this.d = fVarG;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(Surface surface) {
        Intrinsics.checkParameterIsNotNull(surface, "surface");
        if (!Intrinsics.areEqual(this.b, surface)) {
            this.c = this.d.a(new com.finogeeks.lib.applet.h.video.player.danmu.h.c(surface)).e(getWidth()).a(getHeight()).a();
            this.b = surface;
        }
    }

    public final void b(int i) {
        int i2 = this.g;
        if (i2 == 0) {
            this.g = i;
        } else {
            this.f.a(i2, i, new b());
            this.g = i;
        }
    }

    @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
    public void a(int i, Integer... extra) {
        Intrinsics.checkParameterIsNotNull(extra, "extra");
        if (i == 17) {
            com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar = this.c;
            if (aVar != null) {
                aVar.a();
                return;
            }
            return;
        }
        if (i == 19) {
            com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar2 = this.c;
            if (aVar2 != null) {
                aVar2.d();
                return;
            }
            return;
        }
        if (i != 88) {
            switch (i) {
                case 10:
                    PlayerOptions r = this.i.getR();
                    if (true ^ r.getDanmuList().isEmpty()) {
                        this.f.a(r.getDanmuList());
                    }
                    break;
                case 11:
                    if (this.i.getR().getEnableDanmu()) {
                        setDanmuEnable(true);
                    }
                    break;
                case 12:
                    this.f.c();
                    com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar3 = this.c;
                    if (aVar3 != null) {
                        aVar3.e();
                    }
                    break;
                case 13:
                case 14:
                    this.f.b();
                    com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar4 = this.c;
                    if (aVar4 != null) {
                        aVar4.d();
                    }
                    break;
                case 15:
                    com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar5 = this.c;
                    if (aVar5 != null) {
                        aVar5.d();
                    }
                    break;
            }
            return;
        }
        com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar6 = this.c;
        if (aVar6 != null) {
            aVar6.a();
        }
    }

    public final void a() {
        setDanmuEnable(this.i.getR().getEnableDanmu());
        b();
        if (!this.i.h()) {
            this.f.b();
            com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar = this.c;
            if (aVar != null) {
                aVar.d();
            }
        } else {
            this.f.c();
            com.finogeeks.lib.applet.h.video.player.danmu.h.a aVar2 = this.c;
            if (aVar2 != null) {
                aVar2.e();
            }
        }
        b(this.i.getPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i) {
        if (getC() != null) {
            com.finogeeks.lib.applet.h.video.player.danmu.h.a c2 = getC();
            if (c2 != null) {
                c2.a(d.RIGHT_LEFT);
            }
            com.finogeeks.lib.applet.h.video.player.danmu.h.a c3 = getC();
            if (c3 != null) {
                c3.a(new c(i, str));
            }
        }
    }
}
