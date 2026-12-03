package com.finogeeks.lib.applet.media.p006video.p007player.videoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.h.video.player.PlayListener;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.bt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.json.JSONException;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MediaVideoView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001AB/\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010\u0018J\r\u0010 \u001a\u00020\u0014¢\u0006\u0004\b \u0010\u0018J/\u0010$\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\t2\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\"\"\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010(J\u000f\u0010+\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010\u0018J\u0017\u0010.\u001a\u00020\u00142\b\b\u0002\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0014¢\u0006\u0004\b0\u0010\u0018R\u0016\u00101\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00107\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00106R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00106R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00106R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010@¨\u0006B"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/videoview/MediaVideoView;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/media/video/player/PlayListener;", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "videoPlayer", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Bitmap;", "getCurrentFrame", "()Landroid/graphics/Bitmap;", "w", bt.aE, "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "addRenderView", "()V", "", "fitMode", "", "force", "handleFitMode", "(Ljava/lang/String;Z)V", "hideRenderView", "invalidatePendingFitModeTasks", "what", "", "extra", "onEvent", "(I[Ljava/lang/Integer;)V", "mode", "onMode", "(I)V", "status", "onStatus", "removeRenderView", "", "fallbackDelayMs", "scheduleFitModeAfterNextLayout", "(J)V", "showRenderView", "fitModeStateVersion", "J", "lastFitMode", "Ljava/lang/String;", "lastHeight", "I", "lastRenderSessionToken", "Ljava/lang/Long;", "lastRotation", "lastVideoHeight", "lastVideoWidth", "lastWidth", "Landroid/view/TextureView;", "textureView", "Landroid/view/TextureView;", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class MediaVideoView extends FrameLayout implements PlayListener {
    private TextureView b;
    private int c;
    private int d;
    private int e;
    private int f;
    private String g;
    private int h;
    private Long i;
    private long j;
    private final VideoPlayer k;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.a$a */
    /* JADX INFO: compiled from: MediaVideoView.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.a$b */
    /* JADX INFO: compiled from: MediaVideoView.kt */
    public static final class b implements TextureView.SurfaceTextureListener {
        b() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) throws JSONException {
            Intrinsics.checkParameterIsNotNull(surface, "surface");
            FLog.d$default("MediaVideoView", "onSurfaceTextureAvailable", null, 4, null);
            MediaVideoView.this.k.a(new Surface(surface));
            MediaVideoView.a(MediaVideoView.this, null, false, 3, null);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            Intrinsics.checkParameterIsNotNull(surface, "surface");
            FLog.d$default("MediaVideoView", "onSurfaceTextureDestroyed", null, 4, null);
            MediaVideoView.this.k.k();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) throws JSONException {
            Intrinsics.checkParameterIsNotNull(surface, "surface");
            MediaVideoView.a(MediaVideoView.this, null, false, 3, null);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
            Intrinsics.checkParameterIsNotNull(surface, "surface");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.a$c */
    /* JADX INFO: compiled from: MediaVideoView.kt */
    static final class c implements PixelCopy.OnPixelCopyFinishedListener {
        public static final c a = new c();

        c() {
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public final void onPixelCopyFinished(int i) {
            FLog.d$default("MediaVideoView", "onPixelCopyFinished " + i, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.a$d */
    /* JADX INFO: compiled from: MediaVideoView.kt */
    static final class d implements Runnable {
        final /* synthetic */ long c;
        final /* synthetic */ Long d;
        final /* synthetic */ Ref.IntRef e;
        final /* synthetic */ Ref.IntRef f;

        d(long j, Long l, Ref.IntRef intRef, Ref.IntRef intRef2) {
            this.c = j;
            this.d = l;
            this.e = intRef;
            this.f = intRef2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.c != MediaVideoView.this.j || (!Intrinsics.areEqual(this.d, MediaVideoView.this.k.getM()))) {
                return;
            }
            TextureView textureView = MediaVideoView.this.b;
            ViewGroup.LayoutParams layoutParams = textureView != null ? textureView.getLayoutParams() : null;
            if (layoutParams == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = this.e.element;
            layoutParams2.height = this.f.element;
            TextureView textureView2 = MediaVideoView.this.b;
            if (textureView2 != null) {
                textureView2.setLayoutParams(layoutParams2);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.a$e */
    /* JADX INFO: compiled from: MediaVideoView.kt */
    static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            MediaVideoView.a(MediaVideoView.this, null, false, 3, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.a$f */
    /* JADX INFO: compiled from: MediaVideoView.kt */
    static final class f implements Runnable {
        final /* synthetic */ Ref.BooleanRef c;
        final /* synthetic */ g d;

        f(Ref.BooleanRef booleanRef, g gVar) {
            this.c = booleanRef;
            this.d = gVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            Ref.BooleanRef booleanRef = this.c;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            ViewTreeObserver viewTreeObserver = MediaVideoView.this.getViewTreeObserver();
            Intrinsics.checkExpressionValueIsNotNull(viewTreeObserver, "viewTreeObserver");
            if (viewTreeObserver.isAlive()) {
                MediaVideoView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this.d);
            }
            MediaVideoView.a(MediaVideoView.this, null, true, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.a$g */
    /* JADX INFO: compiled from: MediaVideoView.kt */
    public static final class g implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ Ref.BooleanRef c;

        g(Ref.BooleanRef booleanRef) {
            this.c = booleanRef;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws JSONException {
            Ref.BooleanRef booleanRef = this.c;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            ViewTreeObserver viewTreeObserver = MediaVideoView.this.getViewTreeObserver();
            Intrinsics.checkExpressionValueIsNotNull(viewTreeObserver, "viewTreeObserver");
            if (viewTreeObserver.isAlive()) {
                MediaVideoView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            MediaVideoView.a(MediaVideoView.this, null, true, 1, null);
        }
    }

    static {
        new a(null);
    }

    public /* synthetic */ MediaVideoView(VideoPlayer videoPlayer, Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(videoPlayer, context, (i2 & 4) != 0 ? null : attributeSet, (i2 & 8) != 0 ? 0 : i);
    }

    private final void d() {
        FLog.d$default("MediaVideoView", "addRenderView", null, 4, null);
        e();
        this.g = "";
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.h = 0;
        this.i = null;
        this.j++;
        TextureView textureView = new TextureView(getContext());
        this.b = textureView;
        textureView.setSurfaceTextureListener(new b());
        View view = this.b;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(view, layoutParams);
    }

    private final void e() {
        TextureView textureView = this.b;
        if (textureView != null) {
            removeView(textureView);
            this.b = null;
        }
    }

    @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
    public void a(int i) {
    }

    public final Bitmap getCurrentFrame() {
        TextureView textureView = this.b;
        Bitmap bitmap = textureView != null ? textureView.getBitmap() : null;
        Handler handler = getHandler();
        if (bitmap == null && handler != null) {
            VideoPlayerService e2 = this.k.getE();
            Surface surfaceO = e2 != null ? e2.getA() : null;
            if (surfaceO == null || !surfaceO.isValid()) {
                FLog.d$default("MediaVideoView", "getCurrentFrame surface isValid not", null, 4, null);
                return null;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    TextureView textureView2 = this.b;
                    int width = textureView2 != null ? textureView2.getWidth() : 0;
                    TextureView textureView3 = this.b;
                    int height = textureView3 != null ? textureView3.getHeight() : 0;
                    if (width <= 0 || height <= 0) {
                        width = this.k.getVideoWidth();
                        height = this.k.getVideoHeight();
                    }
                    FLog.d$default("MediaVideoView", "capture " + width + ", " + height, null, 4, null);
                    if (width > 0 && height > 0) {
                        bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
                        PixelCopy.request(surfaceO, bitmap, c.a, handler);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    bitmap = null;
                }
            }
        }
        FLog.d$default("MediaVideoView", "getCurrentFrame bitmap = " + bitmap, null, 4, null);
        return bitmap;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        postDelayed(new e(), 100L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaVideoView(VideoPlayer videoPlayer, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(videoPlayer, "videoPlayer");
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.k = videoPlayer;
        this.g = "";
        setBackgroundColor(-16777216);
        d();
    }

    public final void a() {
        TextureView textureView = this.b;
        if (textureView != null) {
            textureView.setVisibility(4);
        }
    }

    public final void b() {
        this.j++;
    }

    public final void c() {
        if (this.b == null) {
            d();
        }
        TextureView textureView = this.b;
        if (textureView != null) {
            textureView.setVisibility(0);
        }
    }

    public static /* synthetic */ void a(MediaVideoView mediaVideoView, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 300;
        }
        mediaVideoView.a(j);
    }

    public final void a(long j) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        g gVar = new g(booleanRef);
        getViewTreeObserver().addOnGlobalLayoutListener(gVar);
        postDelayed(new f(booleanRef, gVar), j);
    }

    public static /* synthetic */ void a(MediaVideoView mediaVideoView, String str, boolean z, int i, Object obj) throws JSONException {
        if ((i & 1) != 0) {
            str = mediaVideoView.k.getR().getObjectFit();
        }
        if ((i & 2) != 0) {
            z = false;
        }
        mediaVideoView.a(str, z);
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01a6  */
    public final void a(String fitMode, boolean z) throws JSONException {
        Pair pair;
        TextureView textureView;
        Intrinsics.checkParameterIsNotNull(fitMode, "fitMode");
        this.k.getG().setObjectFitMode(fitMode);
        int videoWidth = this.k.getVideoWidth();
        int videoHeight = this.k.getVideoHeight();
        int width = getWidth();
        int height = getHeight();
        int currentRotation = this.k.getCurrentRotation();
        Long m = this.k.getM();
        boolean z2 = (!(Intrinsics.areEqual(this.g, fitMode) ^ true) && this.c == videoWidth && this.d == videoHeight && this.e == width && this.f == height && this.h == currentRotation && !(Intrinsics.areEqual(this.i, m) ^ true)) ? false : true;
        if (z2) {
            this.j++;
        }
        if (z || z2) {
            this.g = fitMode;
            this.c = videoWidth;
            this.d = videoHeight;
            this.e = width;
            this.f = height;
            this.h = currentRotation;
            this.i = m;
            if (videoWidth <= 0 || videoHeight <= 0 || width <= 0 || height <= 0) {
                return;
            }
            if (this.k.getCurrentMode() == 101) {
                boolean z3 = currentRotation == 90 || currentRotation == -90;
                boolean z4 = currentRotation == 0;
                boolean z5 = width >= height;
                boolean z6 = height >= width;
                if (z3 && !z5) {
                    return;
                }
                if (z4 && !z6) {
                    return;
                }
            }
            Log.d("MediaVideoView", "handleFitMode force = " + z + ", videoWidth = " + videoWidth + " , videoHeight = " + videoHeight + ", width = " + width + ", height = " + height + ' ');
            if (Intrinsics.areEqual(fitMode, "cover")) {
                if (currentRotation == -1) {
                    return;
                }
                float f2 = 1;
                if (videoWidth / videoHeight < f2 && width / height > f2) {
                    return;
                }
                if (videoHeight / videoWidth < f2 && height / width > f2) {
                    return;
                }
            }
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            int iHashCode = fitMode.hashCode();
            if (iHashCode != 3143043) {
                if (iHashCode == 94852023 && fitMode.equals("cover")) {
                    float f3 = videoHeight;
                    float f4 = videoWidth;
                    float f5 = f3 / f4;
                    if (currentRotation != 90 && currentRotation != -90) {
                        float fMax = Math.max(width / f4, height / f3);
                        pair = new Pair(Integer.valueOf((int) (f4 * fMax)), Integer.valueOf((int) (f3 * fMax)));
                    } else {
                        if (f5 <= 1) {
                            videoHeight = videoWidth;
                            videoWidth = videoHeight;
                        }
                        float f6 = videoHeight;
                        float f7 = videoWidth;
                        float fMax2 = Math.max(width / f6, height / f7);
                        pair = new Pair(Integer.valueOf(RangesKt.coerceAtMost((int) (f6 * fMax2), width)), Integer.valueOf(RangesKt.coerceAtMost((int) (f7 * fMax2), height)));
                    }
                } else {
                    float f8 = videoWidth;
                    float f9 = videoHeight;
                    float fMin = Math.min(width / f8, height / f9);
                    pair = new Pair(Integer.valueOf((int) (f8 * fMin)), Integer.valueOf((int) (f9 * fMin)));
                }
            } else if (fitMode.equals("fill")) {
                pair = new Pair(Integer.valueOf(width), Integer.valueOf(height));
            } else {
                float f10 = videoWidth;
                float f11 = videoHeight;
                float fMin2 = Math.min(width / f10, height / f11);
                pair = new Pair(Integer.valueOf((int) (f10 * fMin2)), Integer.valueOf((int) (f11 * fMin2)));
            }
            intRef.element = ((Number) pair.component1()).intValue();
            intRef2.element = ((Number) pair.component2()).intValue();
            TextureView textureView2 = this.b;
            if (textureView2 == null || textureView2.getWidth() != intRef.element || (textureView = this.b) == null || textureView.getHeight() != intRef2.element) {
                long j = this.j;
                TextureView textureView3 = this.b;
                if (textureView3 != null) {
                    textureView3.post(new d(j, m, intRef, intRef2));
                }
            }
            this.k.a(intRef.element, intRef2.element);
            VideoPlayer videoPlayer = this.k;
            if (videoPlayer.getH()) {
                if (videoPlayer.getCurrentStatus() == 2 || videoPlayer.getCurrentStatus() == 4) {
                    videoPlayer.a(videoPlayer.getPosition(), false);
                }
            }
        }
    }

    @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
    public void a(int i, Integer... extra) throws JSONException {
        Intrinsics.checkParameterIsNotNull(extra, "extra");
        if (i == 10) {
            d();
            return;
        }
        if (i != 18) {
            if (i == 88) {
                e();
                return;
            } else if (i == 24) {
                a();
                return;
            } else {
                if (i != 25) {
                    return;
                }
                c();
                return;
            }
        }
        Integer num = extra[0];
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = extra[1];
        FLog.d$default("MediaVideoView", "EVENT_VIDEOSIZECHANGE width = " + iIntValue + ", height = " + (num2 != null ? num2.intValue() : 0), null, 4, null);
        a(this, null, false, 3, null);
    }
}
