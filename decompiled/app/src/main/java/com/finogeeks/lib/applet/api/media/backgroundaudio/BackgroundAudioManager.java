package com.finogeeks.lib.applet.api.media.backgroundaudio;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import com.dothantech.b.f$$ExternalSyntheticApiModelOutline0;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.utils.f1;
import com.umeng.analytics.AnalyticsConfig;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: BackgroundAudioManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0004\u0082\u0001\u0083\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\nJ\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\nJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\nJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\nJ\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\nJ\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\nJ\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010\nJ\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\nJK\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u00122\b\u0010+\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b'\u00100J\u000f\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u0010\nJ\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\nJ\u001d\u00106\u001a\u00020\b2\u0006\u00103\u001a\u00020,2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J#\u0010:\u001a\u00020\b2\u0006\u00108\u001a\u00020\u00122\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\nJ\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\nJ\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\nJ\r\u0010?\u001a\u00020\b¢\u0006\u0004\b?\u0010\nJ\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\nR.\u0010B\u001a\u0004\u0018\u00010\u00122\b\u0010A\u001a\u0004\u0018\u00010\u00128\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010\u0015R\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ZR(\u0010]\u001a\u0004\u0018\u00010[2\b\u0010\\\u001a\u0004\u0018\u00010[8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010CR(\u0010*\u001a\u0004\u0018\u00010\u00122\b\u0010\\\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010C\u001a\u0004\ba\u0010ER\u0016\u0010b\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010cR\"\u0010e\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\be\u0010c\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010j\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010c\u001a\u0004\bk\u0010g\"\u0004\bl\u0010iR\u0016\u0010m\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010cR\u0016\u0010n\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010cR\u0016\u0010o\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010cR\u001b\u0010\u000f\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010O\u001a\u0004\bq\u0010rR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\u000e0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010OR\u0014\u0010v\u001a\u00020u8\u0002X\u0082D¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010y\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010{R\u0016\u0010|\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010{R\u0018\u0010}\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R(\u0010+\u001a\u0004\u0018\u00010\u00122\b\u0010\\\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010C\u001a\u0004\b\u007f\u0010ER\u0016\u0010(\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010CR\u0017\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b-\u0010\u0080\u0001R%\u0010)\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\r\n\u0004\b)\u0010C\u001a\u0005\b\u0081\u0001\u0010E¨\u0006\u0084\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioManager;", "", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioManager$Callback;", "callback", "<init>", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioManager$Callback;)V", "", "abandonAudioFocus", "()V", "Lorg/json/JSONObject;", "getCallbackEventData", "()Lorg/json/JSONObject;", "Landroid/media/MediaPlayer;", "mediaPlayer", "initMediaPlayer", "(Landroid/media/MediaPlayer;)V", "", "coverImgUrl", "loadCover", "(Ljava/lang/String;)V", "info", "logd", "onCanPlay", "onEnded", "", "errCode", "errMsg", "onError", "(ILjava/lang/String;)V", "onPause", "onPlay", "onSeeked", "onSeeking", "onStop", "onTimeUpdate", "onWaiting", "pause", "play", "src", ProtocolActivity.EXTRA_TITLE, "epname", "singer", "", AnalyticsConfig.RTD_START_TIME, "", "playbackRate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DF)V", "requestAudioFocus", "resetStatus", "currentTime", "", "isSeekMethod", "seek", "(DZ)V", "event", "data", "sendBackgroundAudioEventBroadcast", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "setSpeedAndStart", "start", "startUpdatingTime", "stop", "stopUpdatingTime", "value", "appId", "Ljava/lang/String;", "getAppId$finapplet_release", "()Ljava/lang/String;", "setAppId$finapplet_release", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "audioFocusChangeListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "Landroid/media/AudioFocusRequest;", "audioFocusRequest", "Landroid/media/AudioFocusRequest;", "Landroid/media/AudioManager;", "audioManager$delegate", "Lkotlin/Lazy;", "getAudioManager", "()Landroid/media/AudioManager;", "audioManager", "bufferingPercent", "I", "Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioManager$Callback;", "getCallback", "()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioManager$Callback;", "setCallback", "(Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioManager$Callback;)V", "Landroid/content/Context;", "Landroid/graphics/Bitmap;", "<set-?>", "coverBitmap", "Landroid/graphics/Bitmap;", "getCoverBitmap", "()Landroid/graphics/Bitmap;", "getEpname", "hasError", "Z", "isCompletion", "isLogEnable", "isLogEnable$finapplet_release", "()Z", "setLogEnable$finapplet_release", "(Z)V", "isPaused", "isPaused$finapplet_release", "setPaused$finapplet_release", "isPrepared", "isStarted", "isStopped", "mediaPlayer$delegate", "getMediaPlayer", "()Landroid/media/MediaPlayer;", "Lkotlin/Lazy;", "mediaPlayerDelegate", "", "onTimeUpdateInterval", "J", "Ljava/lang/Runnable;", "onTimeUpdateRunnable", "Ljava/lang/Runnable;", "F", "playbackSpeed", "seekToPosition", "Ljava/lang/Double;", "getSinger", "D", "getTitle", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class BackgroundAudioManager {
    private static volatile BackgroundAudioManager D;
    private final Context A;
    private a B;
    private String a;
    private boolean b;
    private final Lazy c;
    private AudioFocusRequest d;
    private AudioManager.OnAudioFocusChangeListener e;
    private final Lazy<MediaPlayer> f;
    private final Lazy g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private double m;
    private float n;
    private float o;
    private Bitmap p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private int u;
    private boolean v;
    private boolean w;
    private Runnable x;
    private final long y;
    private Double z;
    static final /* synthetic */ KProperty[] C = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BackgroundAudioManager.class), "audioManager", "getAudioManager()Landroid/media/AudioManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BackgroundAudioManager.class), "mediaPlayer", "getMediaPlayer()Landroid/media/MediaPlayer;"))};
    public static final b E = new b(null);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$a */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    public interface a {
        void a();

        void a(Bitmap bitmap);

        void b();

        void c();

        void onError();
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$b */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    public static final class b {
        private b() {
        }

        public final BackgroundAudioManager a(Context context, a callback) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            BackgroundAudioManager backgroundAudioManager = BackgroundAudioManager.D;
            if (backgroundAudioManager == null) {
                synchronized (this) {
                    backgroundAudioManager = BackgroundAudioManager.D;
                    if (backgroundAudioManager == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context.applicationContext");
                        backgroundAudioManager = new BackgroundAudioManager(applicationContext, callback, null);
                        BackgroundAudioManager.D = backgroundAudioManager;
                    }
                }
            }
            return backgroundAudioManager;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$c */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class c extends Lambda implements Function0<AudioManager> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AudioManager invoke() {
            Object systemService = BackgroundAudioManager.this.A.getSystemService("audio");
            if (systemService != null) {
                return (AudioManager) systemService;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.media.AudioManager");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$d */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class d implements MediaPlayer.OnInfoListener {
        d() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            BackgroundAudioManager.this.c("OnInfoListener " + mediaPlayer + ", " + i + ", " + i2);
            if (i != 701) {
                return true;
            }
            BackgroundAudioManager.this.w();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$e */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class e implements MediaPlayer.OnPreparedListener {
        e() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public final void onPrepared(MediaPlayer mediaPlayer) {
            BackgroundAudioManager.this.c("OnPrepared " + mediaPlayer);
            BackgroundAudioManager.this.q = true;
            BackgroundAudioManager.this.o();
            Double d = BackgroundAudioManager.this.z;
            BackgroundAudioManager.this.z = null;
            if (d != null && d.doubleValue() > 0) {
                BackgroundAudioManager.this.a(d.doubleValue(), false);
            } else if (BackgroundAudioManager.this.m > 0) {
                BackgroundAudioManager backgroundAudioManager = BackgroundAudioManager.this;
                backgroundAudioManager.a(backgroundAudioManager.m, false);
            }
            if (BackgroundAudioManager.this.getS()) {
                return;
            }
            BackgroundAudioManager.this.A();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$f */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class f implements MediaPlayer.OnBufferingUpdateListener {
        f() {
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            BackgroundAudioManager.this.c("OnBufferingUpdate " + mediaPlayer + ", " + i);
            if (BackgroundAudioManager.this.u != i) {
                BackgroundAudioManager.this.u = i;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$g */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class g implements MediaPlayer.OnCompletionListener {
        g() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer mediaPlayer) {
            BackgroundAudioManager.this.c("OnCompletion " + mediaPlayer);
            BackgroundAudioManager.this.v = true;
            BackgroundAudioManager.this.C();
            BackgroundAudioManager.this.j();
            BackgroundAudioManager.this.p();
            a b = BackgroundAudioManager.this.getB();
            if (b != null) {
                b.c();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$h */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class h implements MediaPlayer.OnSeekCompleteListener {
        h() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public final void onSeekComplete(MediaPlayer mediaPlayer) {
            BackgroundAudioManager.this.c("OnSeekComplete " + mediaPlayer);
            BackgroundAudioManager.this.s();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$i */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class i implements MediaPlayer.OnErrorListener {
        i() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            BackgroundAudioManager.this.c("OnError " + mediaPlayer + ", " + i + ", " + i2);
            BackgroundAudioManager.this.w = true;
            BackgroundAudioManager.this.C();
            BackgroundAudioManager.this.j();
            if (i2 == -1010) {
                BackgroundAudioManager.this.a(i2, "MEDIA_ERROR_UNSUPPORTED");
            } else if (i2 == -1007) {
                BackgroundAudioManager.this.a(i2, "MEDIA_ERROR_MALFORMED");
            } else if (i2 == -1004) {
                BackgroundAudioManager.this.a(i2, "MEDIA_ERROR_IO");
            } else if (i2 == -110) {
                BackgroundAudioManager.this.a(i2, "MEDIA_ERROR_TIMED_OUT");
            } else if (i == 1) {
                BackgroundAudioManager.this.a(i, "MEDIA_ERROR_UNKNOWN");
            } else if (i != 100) {
                BackgroundAudioManager.this.a(-1, "ERROR_UNKNOWN");
            } else {
                BackgroundAudioManager.this.a(i, "MEDIA_ERROR_SERVER_DIED");
            }
            a b = BackgroundAudioManager.this.getB();
            if (b != null) {
                b.onError();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$j */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    public static final class j implements BitmapCallback {
        final /* synthetic */ String b;

        j(String str) {
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(Bitmap r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            BackgroundAudioManager.this.c("loadCover onLoadSuccess");
            if (Intrinsics.areEqual(this.b, BackgroundAudioManager.this.l)) {
                BackgroundAudioManager.this.p = r;
                a b = BackgroundAudioManager.this.getB();
                if (b != null) {
                    b.a(r);
                }
            }
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
            BackgroundAudioManager.this.c("loadCover onLoadFailure!");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$k */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class k extends Lambda implements Function0<MediaPlayer> {
        k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final MediaPlayer invoke() {
            MediaPlayer mediaPlayer = new MediaPlayer();
            BackgroundAudioManager.this.a(mediaPlayer);
            return mediaPlayer;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$l */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class l implements AudioManager.OnAudioFocusChangeListener {
        l() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) {
            if (i == -3) {
                BackgroundAudioManager.this.c("requestAudioFocus focusChange:AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK");
                return;
            }
            if (i == -2) {
                BackgroundAudioManager.this.c("requestAudioFocus focusChange:AUDIOFOCUS_LOSS_TRANSIENT");
                BackgroundAudioManager.this.g();
                a b = BackgroundAudioManager.this.getB();
                if (b != null) {
                    b.a();
                    return;
                }
                return;
            }
            if (i != -1) {
                if (i != 1) {
                    return;
                }
                BackgroundAudioManager.this.c("requestAudioFocus focusChange:AUDIOFOCUS_GAIN");
            } else {
                BackgroundAudioManager.this.c("requestAudioFocus focusChange:AUDIOFOCUS_LOSS");
                BackgroundAudioManager.this.g();
                a b2 = BackgroundAudioManager.this.getB();
                if (b2 != null) {
                    b2.a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$m */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class m implements AudioManager.OnAudioFocusChangeListener {
        m() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) {
            if (i == -3) {
                BackgroundAudioManager.this.c("requestAudioFocus focusChange:AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK");
                return;
            }
            if (i == -2) {
                BackgroundAudioManager.this.c("requestAudioFocus focusChange:AUDIOFOCUS_LOSS_TRANSIENT");
                BackgroundAudioManager.this.g();
                a b = BackgroundAudioManager.this.getB();
                if (b != null) {
                    b.a();
                    return;
                }
                return;
            }
            if (i != -1) {
                if (i != 1) {
                    return;
                }
                BackgroundAudioManager.this.c("requestAudioFocus focusChange:AUDIOFOCUS_GAIN");
            } else {
                BackgroundAudioManager.this.c("requestAudioFocus focusChange:AUDIOFOCUS_LOSS");
                BackgroundAudioManager.this.g();
                a b2 = BackgroundAudioManager.this.getB();
                if (b2 != null) {
                    b2.a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.a$n */
    /* JADX INFO: compiled from: BackgroundAudioManager.kt */
    static final class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (BackgroundAudioManager.this.n().isPlaying()) {
                BackgroundAudioManager.this.v();
            }
            Handler handlerA = f1.a();
            Runnable runnable = BackgroundAudioManager.this.x;
            if (runnable == null) {
                Intrinsics.throwNpe();
            }
            handlerA.postDelayed(runnable, BackgroundAudioManager.this.y);
        }
    }

    private BackgroundAudioManager(Context context, a aVar) {
        this.A = context;
        this.B = aVar;
        this.c = LazyKt.lazy(new c());
        Lazy<MediaPlayer> lazy = LazyKt.lazy(new k());
        this.f = lazy;
        this.g = lazy;
        this.h = "";
        this.i = "";
        this.n = 1.0f;
        this.o = 1.0f;
        this.y = 500L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() {
        try {
            if (n().isPlaying() && this.o == this.n) {
                return;
            }
            c("start");
            x();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private final void B() {
        C();
        if (this.x == null) {
            this.x = new n();
        }
        Handler handlerA = f1.a();
        Runnable runnable = this.x;
        if (runnable == null) {
            Intrinsics.throwNpe();
        }
        handlerA.postDelayed(runnable, this.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        Runnable runnable = this.x;
        if (runnable != null) {
            f1.a().removeCallbacks(runnable);
        }
        this.x = null;
    }

    private final AudioManager l() {
        Lazy lazy = this.c;
        KProperty kProperty = C[0];
        return (AudioManager) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaPlayer n() {
        Lazy lazy = this.g;
        KProperty kProperty = C[1];
        return (MediaPlayer) lazy.getValue();
    }

    private final void r() {
        a(this, "onPlay", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        a(this, "onSeeked", null, 2, null);
    }

    private final void t() {
        a(this, "onSeeking", null, 2, null);
    }

    private final void u() {
        a(this, "onStop", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        a("onTimeUpdate", m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        a(this, "onWaiting", null, 2, null);
    }

    private final void x() {
        j();
        if (Build.VERSION.SDK_INT < 26) {
            this.e = new l();
            int iRequestAudioFocus = l().requestAudioFocus(this.e, 3, 1);
            if (iRequestAudioFocus == 0) {
                c("requestAudioFocus:AUDIOFOCUS_REQUEST_FAILED");
                return;
            }
            if (iRequestAudioFocus == 1) {
                c("requestAudioFocus:AUDIOFOCUS_REQUEST_GRANTED");
                z();
                return;
            } else {
                if (iRequestAudioFocus != 2) {
                    return;
                }
                c("requestAudioFocus:AUDIOFOCUS_REQUEST_DELAYED");
                return;
            }
        }
        this.d = f$$ExternalSyntheticApiModelOutline0.m(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setOnAudioFocusChangeListener(new m(), f1.a()).build();
        AudioManager audioManagerL = l();
        AudioFocusRequest audioFocusRequest = this.d;
        if (audioFocusRequest == null) {
            Intrinsics.throwNpe();
        }
        int iRequestAudioFocus2 = audioManagerL.requestAudioFocus(audioFocusRequest);
        if (iRequestAudioFocus2 == 0) {
            c("requestAudioFocus:AUDIOFOCUS_REQUEST_FAILED");
            return;
        }
        if (iRequestAudioFocus2 == 1) {
            c("requestAudioFocus:AUDIOFOCUS_REQUEST_GRANTED");
            z();
        } else {
            if (iRequestAudioFocus2 != 2) {
                return;
            }
            c("requestAudioFocus:AUDIOFOCUS_REQUEST_DELAYED");
        }
    }

    private final void y() {
        this.r = false;
        this.s = false;
        this.t = false;
        this.v = false;
        this.w = false;
        this.u = 0;
        this.q = false;
        this.p = null;
        this.z = null;
    }

    private final void z() {
        try {
            boolean zIsPlaying = n().isPlaying();
            if (Build.VERSION.SDK_INT >= 23) {
                n().setPlaybackParams(n().getPlaybackParams().setSpeed(this.n));
                this.o = this.n;
                if (!n().isPlaying()) {
                    n().start();
                }
            } else {
                n().start();
            }
            this.r = true;
            this.s = false;
            this.w = false;
            a aVar = this.B;
            if (aVar != null) {
                aVar.b();
            }
            if (!zIsPlaying) {
                r();
            }
            B();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest = this.d;
            if (audioFocusRequest != null) {
                l().abandonAudioFocusRequest(audioFocusRequest);
            }
            this.d = null;
            return;
        }
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.e;
        if (onAudioFocusChangeListener != null) {
            l().abandonAudioFocus(onAudioFocusChangeListener);
        }
        this.e = null;
    }

    private final JSONObject m() throws JSONException {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(n().getDuration(), 0) / 1000.0f;
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(n().getCurrentPosition(), 0) / 1000.0f;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", Float.valueOf(fCoerceAtLeast));
        jSONObject.put("currentTime", Float.valueOf(fCoerceAtLeast2));
        jSONObject.put("paused", !n().isPlaying());
        jSONObject.put("buffered", Float.valueOf(fCoerceAtLeast * (this.u / 100.0f)));
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        a("onCanplay", m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        a(this, "onEnded", null, 2, null);
    }

    private final void q() {
        a(this, "onPause", null, 2, null);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getK() {
        return this.k;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getS() {
        return this.s;
    }

    public final void g() {
        if (this.f.isInitialized()) {
            C();
            j();
            if (this.s || this.t) {
                return;
            }
            this.s = true;
            try {
                if (n().isPlaying()) {
                    c("pause");
                    try {
                        n().pause();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    q();
                    v();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public final void h() {
        a(this.h, this.i, this.j, this.k, this.l, this.m, this.n);
    }

    public final void i() {
        if (this.f.isInitialized()) {
            C();
            j();
            if (this.t) {
                return;
            }
            this.t = true;
            try {
                if (this.r) {
                    c("stop");
                    try {
                        n().stop();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    u();
                    v();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            n().reset();
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Bitmap getP() {
        return this.p;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getJ() {
        return this.j;
    }

    private final void b(String str) {
        ImageLoader.INSTANCE.get(this.A).load(str, new j(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        if (this.b) {
            Log.d("BackgroundAudioManager", str);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getB() {
        return this.B;
    }

    public final void a(a aVar) {
        this.B = aVar;
    }

    public final void a(String str) {
        if (!Intrinsics.areEqual(str, this.a)) {
            i();
        }
        this.a = str;
    }

    public final void a(boolean z) {
        this.b = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MediaPlayer mediaPlayer) {
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build());
        mediaPlayer.setOnInfoListener(new d());
        mediaPlayer.setOnPreparedListener(new e());
        mediaPlayer.setOnBufferingUpdateListener(new f());
        mediaPlayer.setOnCompletionListener(new g());
        mediaPlayer.setOnSeekCompleteListener(new h());
        mediaPlayer.setOnErrorListener(new i());
    }

    public final void a(String src, String title, String str, String str2, String str3, double d2, float f2) {
        Intrinsics.checkParameterIsNotNull(src, "src");
        Intrinsics.checkParameterIsNotNull(title, "title");
        try {
            String str4 = this.h;
            double d3 = this.m;
            this.h = src;
            this.i = title;
            this.j = str;
            this.k = str2;
            this.l = str3;
            this.m = d2;
            this.n = f2;
            if (d2 != d3) {
                this.z = null;
            }
            if (!(!Intrinsics.areEqual(src, str4)) && !this.t && !this.v && !this.w) {
                this.s = false;
                if (this.q) {
                    c("play, previous state:paused");
                    A();
                }
            } else {
                if (this.t) {
                    c("play, previous state:stopped");
                } else if (this.v) {
                    c("play, previous state:completion)");
                } else if (this.w) {
                    c("play, previous state:error");
                } else {
                    c("play(change src)");
                }
                y();
                n().reset();
                n().setDataSource(src);
                n().prepareAsync();
                w();
            }
            if (str3 != null) {
                b(str3);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ BackgroundAudioManager(Context context, a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, aVar);
    }

    public final void a(double d2, boolean z) {
        if (this.f.isInitialized() && !this.t) {
            if (z && !this.q) {
                this.z = Double.valueOf(d2);
                return;
            }
            c("seekTo " + d2 + 's');
            try {
                n().seekTo((int) (d2 * ((double) 1000)));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            t();
        }
    }

    static /* synthetic */ void a(BackgroundAudioManager backgroundAudioManager, String str, JSONObject jSONObject, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            jSONObject = null;
        }
        backgroundAudioManager.a(str, jSONObject);
    }

    private final void a(String str, JSONObject jSONObject) {
        Intent intent = new Intent("finclip.backgroundaudio.EVENT");
        intent.putExtra("event", str);
        if (jSONObject != null) {
            intent.putExtra("data", jSONObject.toString());
        }
        String str2 = this.a;
        if (str2 != null) {
            intent.addCategory(str2);
        }
        Context context = this.A;
        context.sendBroadcast(intent, CommonKt.broadcastPermission(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, String str) {
        a("onError", new JSONObject().put("errCode", i2).put("errMsg", str));
    }
}
