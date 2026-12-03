package com.finogeeks.lib.applet.api.p003q;

import android.app.Activity;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.webkit.URLUtil;
import com.dothantech.b.f$$ExternalSyntheticApiModelOutline0;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.f1;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.AnalyticsConfig;
import java.io.File;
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
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: InnerAudioContext.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f*\u0001p\u0018\u00002\u00020\u0001:\u0003\u007f\u0080\u0001By\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010\u001cJ#\u0010%\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010\u001cJ\u000f\u0010(\u001a\u00020\u001aH\u0002¢\u0006\u0004\b(\u0010\u001cJ\u001f\u0010,\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010\u001cJ\u000f\u0010/\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u0010\u001cJ\u000f\u00100\u001a\u00020\u001aH\u0002¢\u0006\u0004\b0\u0010\u001cJ\u000f\u00101\u001a\u00020\u001aH\u0002¢\u0006\u0004\b1\u0010\u001cJ\u000f\u00102\u001a\u00020\u001aH\u0002¢\u0006\u0004\b2\u0010\u001cJ\u000f\u00103\u001a\u00020\u001aH\u0002¢\u0006\u0004\b3\u0010\u001cJ\u000f\u00104\u001a\u00020\u001aH\u0002¢\u0006\u0004\b4\u0010\u001cJ\u0015\u00106\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\r¢\u0006\u0004\b6\u00107JQ\u00108\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u001aH\u0002¢\u0006\u0004\b:\u0010\u001cJ\u000f\u0010;\u001a\u00020\u001aH\u0002¢\u0006\u0004\b;\u0010\u001cJ\u000f\u0010<\u001a\u00020)H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020)H\u0002¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\rH\u0002¢\u0006\u0004\b?\u0010@J%\u0010C\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\r¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u001aH\u0002¢\u0006\u0004\bE\u0010\u001cJ\u000f\u0010F\u001a\u00020\u001aH\u0002¢\u0006\u0004\bF\u0010\u001cJ\u000f\u0010G\u001a\u00020\u001aH\u0002¢\u0006\u0004\bG\u0010\u001cJ\u000f\u0010H\u001a\u00020\u001aH\u0002¢\u0006\u0004\bH\u0010\u001cJ\u000f\u0010I\u001a\u00020\u001aH\u0002¢\u0006\u0004\bI\u0010\u001cJ\u000f\u0010J\u001a\u00020\u001aH\u0002¢\u0006\u0004\bJ\u0010\u001cJ\r\u0010K\u001a\u00020\u001a¢\u0006\u0004\bK\u0010\u001cJ\u000f\u0010L\u001a\u00020\u001aH\u0002¢\u0006\u0004\bL\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010ZR\u0016\u0010[\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010]R\u0016\u0010^\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010ZR\u0016\u0010_\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010ZR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010`R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010a\u001a\u0004\bb\u0010cR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010dR\u0016\u0010e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010ZR\u0016\u0010f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010ZR\u0014\u0010g\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010ZR\u0016\u0010h\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010ZR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010ZR\u0016\u0010i\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010ZR\u0016\u0010j\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010ZR\u0016\u0010k\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010ZR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010ZR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010lR\u0014\u0010n\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010s\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010xR\u0018\u0010y\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010{\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010aR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010}R\u0018\u0010~\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010zR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010x¨\u0006\u0081\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/InnerAudioContext;", "", "Lcom/finogeeks/lib/applet/api/media/InnerAudioContextModule;", "innerAudioContextModule", "Landroid/app/Activity;", q2.b, "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "id", "src", "", AnalyticsConfig.RTD_START_TIME, "", "isPlayMethod", "autoPlay", "loop", "", "volume", "playbackRate", "", "maxDuration", "Lcom/finogeeks/lib/applet/api/media/InnerAudioContext$Callback;", "callback", "<init>", "(Lcom/finogeeks/lib/applet/api/media/InnerAudioContextModule;Landroid/app/Activity;Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;Ljava/lang/String;DZZZFFLjava/lang/Long;Lcom/finogeeks/lib/applet/api/media/InnerAudioContext$Callback;)V", "", "abandonAudioFocus", "()V", "changeStreamTypePrepareAsync", "destroy", "Lorg/json/JSONObject;", "getCallbackEventData", "()Lorg/json/JSONObject;", "initMediaPlayer", "event", "data", "onCallbackEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "onCanPlay", "onEnded", "", "errCode", "errMsg", "onError", "(ILjava/lang/String;)V", "onPause", "onPlay", "onSeeked", "onSeeking", "onStop", "onTimeUpdate", "onWaiting", "checkSrc", "pause", "(Z)V", "play", "(Ljava/lang/String;ZZDZFFLjava/lang/Long;)V", "requestAudioFocus", "resetStatus", "safeCurrentPosition", "()I", "safeDuration", "safeIsPlaying", "()Z", "position", "isSeekMethod", "seek", "(ZDZ)V", "setAudioStreamType", "setModeAndVolumeControlStream", "setSpeedAndStart", "setVolumeControlToMusicStream", "start", "startUpdatingTime", "stop", "stopUpdatingTime", "Landroid/app/Activity;", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "audioFocusChangeListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "Landroid/media/AudioFocusRequest;", "audioFocusRequest", "Landroid/media/AudioFocusRequest;", "Landroid/media/AudioManager;", "audioManager$delegate", "Lkotlin/Lazy;", "getAudioManager", "()Landroid/media/AudioManager;", "audioManager", "Z", "bufferingPercent", "I", "Lcom/finogeeks/lib/applet/api/media/InnerAudioContext$Callback;", "changingStreamTypePrepareAsync", "hasError", "Lcom/finogeeks/lib/applet/main/host/Host;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/finogeeks/lib/applet/api/media/InnerAudioContextModule;", "isCompletion", "isDestroyed", "isGame", "isPaused", "isPrepared", "isStarted", "isStopped", "Ljava/lang/Long;", "Landroid/media/MediaPlayer;", "mediaPlayer", "Landroid/media/MediaPlayer;", "com/finogeeks/lib/applet/api/media/InnerAudioContext$observer$1", "observer", "Lcom/finogeeks/lib/applet/api/media/InnerAudioContext$observer$1;", "onTimeUpdateInterval", "J", "Ljava/lang/Runnable;", "onTimeUpdateRunnable", "Ljava/lang/Runnable;", "F", "resetToPosition", "Ljava/lang/Integer;", "seekToPosition", "Ljava/lang/Double;", "D", "streamType", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class InnerAudioContext {
    static final /* synthetic */ KProperty[] H = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(InnerAudioContext.class), "audioManager", "getAudioManager()Landroid/media/AudioManager;"))};
    private boolean A;
    private boolean B;
    private boolean C;
    private float D;
    private float E;
    private Long F;
    private a G;
    private final boolean a;
    private final MediaPlayer b;
    private final Lazy c;
    private AudioFocusRequest d;
    private AudioManager.OnAudioFocusChangeListener e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private volatile boolean j;
    private int k;
    private boolean l;
    private boolean m;
    private Runnable n;
    private final long o;
    private Integer p;
    private boolean q;
    private Integer r;
    private Double s;
    private final j t;
    private final InnerAudioContextModule u;
    private final Activity v;
    private final Host w;
    private final String x;
    private String y;
    private double z;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$a */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    public interface a {
        void a();
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$b */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$c */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    static final class c extends Lambda implements Function0<AudioManager> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AudioManager invoke() {
            Object systemService = InnerAudioContext.this.v.getSystemService("audio");
            if (systemService != null) {
                return (AudioManager) systemService;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.media.AudioManager");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$d */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    static final class d implements MediaPlayer.OnInfoListener {
        d() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) throws JSONException {
            FLog.d$default("InnerAudioContext", "onInfo " + mediaPlayer + ", " + i + ", " + i2, null, 4, null);
            if (i != 701) {
                return true;
            }
            InnerAudioContext.this.q();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$e */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/media/MediaPlayer;", "kotlin.jvm.PlatformType", "onPrepared"}, k = 3, mv = {1, 1, 16})
    static final class e implements MediaPlayer.OnPreparedListener {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$e$a */
        /* JADX INFO: compiled from: InnerAudioContext.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                InnerAudioContext.this.q = false;
            }
        }

        e() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public final void onPrepared(MediaPlayer mediaPlayer) throws JSONException {
            FLog.d$default("InnerAudioContext", "OnPrepared " + mediaPlayer, null, 4, null);
            InnerAudioContext.this.f = true;
            if (!InnerAudioContext.this.q) {
                InnerAudioContext.this.i();
            }
            Integer num = InnerAudioContext.this.r;
            InnerAudioContext.this.r = null;
            if (num == null || num.intValue() <= 0) {
                Double d = InnerAudioContext.this.s;
                InnerAudioContext.this.s = null;
                if (d != null && d.doubleValue() > 0) {
                    InnerAudioContext.this.a(false, d.doubleValue(), false);
                } else if (InnerAudioContext.this.z > 0) {
                    InnerAudioContext innerAudioContext = InnerAudioContext.this;
                    innerAudioContext.a(false, innerAudioContext.z, false);
                }
            } else {
                InnerAudioContext.this.a(false, ((double) num.intValue()) / 1000.0d, false);
            }
            if ((InnerAudioContext.this.A || InnerAudioContext.this.B) && !InnerAudioContext.this.h) {
                InnerAudioContext.this.A();
            }
            f1.a().post(new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$f */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    static final class f implements MediaPlayer.OnBufferingUpdateListener {
        f() {
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            FLog.d$default("InnerAudioContext", "OnBufferingUpdate " + mediaPlayer + ", " + i, null, 4, null);
            if (InnerAudioContext.this.k != i) {
                InnerAudioContext.this.k = i;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$g */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    static final class g implements MediaPlayer.OnCompletionListener {
        g() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer mediaPlayer) throws JSONException {
            FLog.d$default("InnerAudioContext", "onCompletion " + mediaPlayer, null, 4, null);
            InnerAudioContext.this.l = true;
            InnerAudioContext.this.C();
            InnerAudioContext.this.d();
            InnerAudioContext.this.z();
            InnerAudioContext.this.j();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$h */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    static final class h implements MediaPlayer.OnSeekCompleteListener {
        h() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public final void onSeekComplete(MediaPlayer mediaPlayer) throws JSONException {
            FLog.d$default("InnerAudioContext", "onSeekComplete " + mediaPlayer, null, 4, null);
            if (InnerAudioContext.this.q) {
                return;
            }
            InnerAudioContext.this.m();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$i */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    static final class i implements MediaPlayer.OnErrorListener {
        i() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) throws JSONException {
            FLog.e$default("InnerAudioContext", "onError " + mediaPlayer + ", " + i + ", " + i2, null, 4, null);
            InnerAudioContext.this.m = true;
            InnerAudioContext.this.C();
            InnerAudioContext.this.d();
            InnerAudioContext.this.z();
            if (i2 == -1010) {
                InnerAudioContext.this.a(Error.ErrorCodeDeviceNumLimit, "MEDIA_ERROR_UNSUPPORTED");
            } else if (i2 == -1007) {
                InnerAudioContext.this.a(Error.ErrorCodeDeviceNumLimit, "MEDIA_ERROR_MALFORMED");
            } else if (i2 == -1004) {
                InnerAudioContext.this.a(Error.ErrorCodeInvalidDeviceType, "MEDIA_ERROR_IO");
            } else if (i2 == -110) {
                InnerAudioContext.this.a(10001, "MEDIA_ERROR_TIMED_OUT");
            } else if (i == 1) {
                InnerAudioContext.this.a(10001, "MEDIA_ERROR_UNKNOWN");
            } else if (i != 100) {
                InnerAudioContext.this.a(-1, "ERROR_UNKNOWN");
            } else {
                InnerAudioContext.this.a(10001, "MEDIA_ERROR_SERVER_DIED");
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$j */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    public static final class j extends LifecycleObserverAdapter {
        private boolean b;

        j() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onStart() throws JSONException {
            if (InnerAudioContext.this.g && InnerAudioContext.this.h && this.b) {
                InnerAudioContext.this.A();
                this.b = false;
            }
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onStop() {
            boolean zIsPlaying;
            if (InnerAudioContext.this.g) {
                try {
                    zIsPlaying = InnerAudioContext.this.b.isPlaying();
                } catch (Throwable th) {
                    th.printStackTrace();
                    zIsPlaying = false;
                }
                this.b = zIsPlaying;
            }
            InnerAudioContext.this.a(false);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$k */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    static final class k implements AudioManager.OnAudioFocusChangeListener {
        public static final k a = new k();

        k() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) {
            if (i == -3) {
                FLog.d$default("InnerAudioContext", "requestAudioFocus focusChange:AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK", null, 4, null);
                return;
            }
            if (i == -2) {
                FLog.d$default("InnerAudioContext", "requestAudioFocus focusChange:AUDIOFOCUS_LOSS_TRANSIENT", null, 4, null);
            } else if (i == -1) {
                FLog.d$default("InnerAudioContext", "requestAudioFocus focusChange:AUDIOFOCUS_LOSS", null, 4, null);
            } else {
                if (i != 1) {
                    return;
                }
                FLog.d$default("InnerAudioContext", "requestAudioFocus focusChange:AUDIOFOCUS_GAIN", null, 4, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$l */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    static final class l implements AudioManager.OnAudioFocusChangeListener {
        public static final l a = new l();

        l() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) {
            if (i == -3) {
                FLog.d$default("InnerAudioContext", "requestAudioFocus focusChange:AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK", null, 4, null);
                return;
            }
            if (i == -2) {
                FLog.d$default("InnerAudioContext", "requestAudioFocus focusChange:AUDIOFOCUS_LOSS_TRANSIENT", null, 4, null);
            } else if (i == -1) {
                FLog.d$default("InnerAudioContext", "requestAudioFocus focusChange:AUDIOFOCUS_LOSS", null, 4, null);
            } else {
                if (i != 1) {
                    return;
                }
                FLog.d$default("InnerAudioContext", "requestAudioFocus focusChange:AUDIOFOCUS_GAIN", null, 4, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.f$m */
    /* JADX INFO: compiled from: InnerAudioContext.kt */
    static final class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (InnerAudioContext.this.v()) {
                    InnerAudioContext.this.p();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            Runnable runnable = InnerAudioContext.this.n;
            if (runnable == null || InnerAudioContext.this.j) {
                return;
            }
            f1.a().postDelayed(runnable, InnerAudioContext.this.o);
        }
    }

    static {
        new b(null);
    }

    public InnerAudioContext(InnerAudioContextModule innerAudioContextModule, Activity activity, Host host, String id, String src, double d2, boolean z, boolean z2, boolean z3, float f2, float f3, Long l2, a aVar) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(src, "src");
        this.u = innerAudioContextModule;
        this.v = activity;
        this.w = host;
        this.x = id;
        this.y = src;
        this.z = d2;
        this.A = z;
        this.B = z2;
        this.C = z3;
        this.D = f2;
        this.E = f3;
        this.F = l2;
        this.G = aVar;
        boolean zIsGame = host.getC().isGame();
        this.a = zIsGame;
        this.b = new MediaPlayer();
        this.c = LazyKt.lazy(new c());
        this.o = zIsGame ? 1000L : 500L;
        j jVar = new j();
        this.t = jVar;
        h();
        host.getLifecycleRegistry().addObserver(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() throws JSONException {
        if (this.j) {
            FLog.d$default("InnerAudioContext", "start, destroyed", null, 4, null);
            return;
        }
        Integer num = this.p;
        boolean z = true;
        boolean z2 = num != null && num.intValue() == 3;
        InnerAudioContextModule innerAudioContextModule = this.u;
        if (innerAudioContextModule != null && !innerAudioContextModule.getC()) {
            z = false;
        }
        if (z != z2) {
            e();
            return;
        }
        try {
            if (!this.b.isPlaying()) {
                FLog.d$default("InnerAudioContext", "start", null, 4, null);
                InnerAudioContextModule innerAudioContextModule2 = this.u;
                if (innerAudioContextModule2 == null || innerAudioContextModule2.getD()) {
                    y();
                } else {
                    r();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private final void B() {
        C();
        if (this.n == null) {
            this.n = new m();
        }
        Runnable runnable = this.n;
        if (runnable != null) {
            f1.a().postDelayed(runnable, this.o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        Runnable runnable = this.n;
        if (runnable != null) {
            f1.a().removeCallbacks(runnable);
        }
        this.n = null;
    }

    private final AudioManager f() {
        Lazy lazy = this.c;
        KProperty kProperty = H[0];
        return (AudioManager) lazy.getValue();
    }

    private final void y() {
        try {
            x();
            if (Build.VERSION.SDK_INT >= 23) {
                MediaPlayer mediaPlayer = this.b;
                mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(this.E));
                if (!this.b.isPlaying()) {
                    this.b.start();
                }
            } else {
                this.b.start();
            }
            this.g = true;
            this.h = false;
            this.m = false;
            l();
            B();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        this.v.setVolumeControlStream(3);
    }

    private final void e() throws JSONException {
        if (this.j) {
            return;
        }
        try {
            this.r = Integer.valueOf(this.b.getCurrentPosition());
            this.b.reset();
            w();
            this.b.setDataSource(this.y);
            this.b.prepareAsync();
            this.q = true;
        } catch (Exception e2) {
            e2.printStackTrace();
            this.r = null;
            z();
            a(-1, "Failed to set, the src is invalid.");
        }
    }

    private final JSONObject g() throws JSONException {
        float fU = u() / 1000.0f;
        float fT = t() / 1000.0f;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", Float.valueOf(fU));
        jSONObject.put("currentTime", Float.valueOf(fT));
        jSONObject.put("paused", !v());
        jSONObject.put("buffered", Float.valueOf(fU * (this.k / 100.0f)));
        return jSONObject;
    }

    private final void h() {
        try {
            this.b.setOnInfoListener(new d());
            this.b.setOnPreparedListener(new e());
            this.b.setOnBufferingUpdateListener(new f());
            this.b.setOnCompletionListener(new g());
            this.b.setOnSeekCompleteListener(new h());
            this.b.setOnErrorListener(new i());
            this.b.setLooping(this.C);
            MediaPlayer mediaPlayer = this.b;
            float f2 = this.D;
            mediaPlayer.setVolume(f2, f2);
            if (this.y.length() > 0) {
                String sourceDir = this.w.getAppConfig().getMiniAppSourcePath(this.v);
                if (com.finogeeks.lib.applet.m.a.a.a(this.w.getAppId()) && !URLUtil.isNetworkUrl(this.y)) {
                    String str = this.y;
                    Intrinsics.checkExpressionValueIsNotNull(sourceDir, "sourceDir");
                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) sourceDir, false, 2, (Object) null)) {
                        File fileC = d1.c(this.w, this.y);
                        Intrinsics.checkExpressionValueIsNotNull(fileC, "StreamLoadUtil.getStream…dAppletResPath(host, src)");
                        String absolutePath = fileC.getAbsolutePath();
                        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "StreamLoadUtil.getStream…h(host, src).absolutePath");
                        this.y = absolutePath;
                    }
                }
                w();
                this.b.setDataSource(this.y);
                this.b.prepareAsync();
                q();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() throws JSONException {
        a("onCanplay", g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() throws JSONException {
        a(this, "onEnded", null, 2, null);
    }

    private final void k() throws JSONException {
        a(this, "onPause", null, 2, null);
    }

    private final void l() throws JSONException {
        a(this, "onPlay", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() throws JSONException {
        a(this, "onSeeked", null, 2, null);
    }

    private final void n() throws JSONException {
        a(this, "onSeeking", null, 2, null);
    }

    private final void o() throws JSONException {
        a(this, "onStop", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() throws JSONException {
        a aVar;
        float fT = t() / 1000.0f;
        a("onTimeUpdate", g());
        Long l2 = this.F;
        if (l2 == null || fT < l2.longValue() || (aVar = this.G) == null) {
            return;
        }
        aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() throws JSONException {
        a(this, "onWaiting", null, 2, null);
    }

    private final void r() {
        d();
        if (Build.VERSION.SDK_INT < 26) {
            this.e = k.a;
            int iRequestAudioFocus = f().requestAudioFocus(this.e, 3, 2);
            if (iRequestAudioFocus == 0) {
                FLog.d$default("InnerAudioContext", "requestAudioFocus:AUDIOFOCUS_REQUEST_FAILED", null, 4, null);
                return;
            }
            if (iRequestAudioFocus == 1) {
                FLog.d$default("InnerAudioContext", "requestAudioFocus:AUDIOFOCUS_REQUEST_GRANTED", null, 4, null);
                y();
                return;
            } else {
                if (iRequestAudioFocus != 2) {
                    return;
                }
                FLog.d$default("InnerAudioContext", "requestAudioFocus:AUDIOFOCUS_REQUEST_DELAYED", null, 4, null);
                return;
            }
        }
        this.d = f$$ExternalSyntheticApiModelOutline0.m(2).setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).build()).setOnAudioFocusChangeListener(l.a, f1.a()).build();
        AudioManager audioManagerF = f();
        AudioFocusRequest audioFocusRequest = this.d;
        if (audioFocusRequest == null) {
            Intrinsics.throwNpe();
        }
        int iRequestAudioFocus2 = audioManagerF.requestAudioFocus(audioFocusRequest);
        if (iRequestAudioFocus2 == 0) {
            FLog.d$default("InnerAudioContext", "requestAudioFocus:AUDIOFOCUS_REQUEST_FAILED", null, 4, null);
            return;
        }
        if (iRequestAudioFocus2 == 1) {
            FLog.d$default("InnerAudioContext", "requestAudioFocus:AUDIOFOCUS_REQUEST_GRANTED", null, 4, null);
            y();
        } else {
            if (iRequestAudioFocus2 != 2) {
                return;
            }
            FLog.d$default("InnerAudioContext", "requestAudioFocus:AUDIOFOCUS_REQUEST_DELAYED", null, 4, null);
        }
    }

    private final void s() {
        this.g = false;
        this.h = false;
        this.i = false;
        this.l = false;
        this.m = false;
        this.k = 0;
        this.f = false;
        this.r = null;
        this.s = null;
        this.q = false;
    }

    private final int t() {
        if (this.j) {
            return 0;
        }
        try {
            return RangesKt.coerceAtLeast(this.b.getCurrentPosition(), 0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    private final int u() {
        if (this.j) {
            return 0;
        }
        try {
            return RangesKt.coerceAtLeast(this.b.getDuration(), 0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean v() {
        if (this.j) {
            return false;
        }
        try {
            return this.b.isPlaying();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private final void w() {
        InnerAudioContextModule innerAudioContextModule = this.u;
        int i2 = (innerAudioContextModule == null || innerAudioContextModule.getC()) ? 3 : 0;
        this.b.setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(i2).build());
        this.p = Integer.valueOf(i2);
    }

    private final void x() {
        Integer num = this.p;
        if (num != null && num.intValue() == 3) {
            f().setMode(0);
            this.v.setVolumeControlStream(3);
        } else {
            f().setMode(3);
            this.v.setVolumeControlStream(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest = this.d;
            if (audioFocusRequest != null) {
                f().abandonAudioFocusRequest(audioFocusRequest);
            }
            this.d = null;
            return;
        }
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.e;
        if (onAudioFocusChangeListener != null) {
            f().abandonAudioFocus(onAudioFocusChangeListener);
        }
        this.e = null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getX() {
        return this.x;
    }

    public final void c() {
        if (StringsKt.isBlank(this.y)) {
            a(-1, "stop audio fail");
            return;
        }
        C();
        d();
        if (this.i || this.j) {
            return;
        }
        this.i = true;
        z();
        try {
            if (this.g) {
                FLog.d$default("InnerAudioContext", "stop", null, 4, null);
                try {
                    this.b.stop();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                o();
                p();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            this.b.reset();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public final void a(String src, boolean z, boolean z2, double d2, boolean z3, float f2, float f3, Long l2) {
        Intrinsics.checkParameterIsNotNull(src, "src");
        try {
            if (this.j) {
                FLog.d$default("InnerAudioContext", "play, destroyed", null, 4, null);
                return;
            }
            String str = this.y;
            double d3 = this.z;
            float f4 = this.E;
            this.A = z;
            this.B = z2;
            this.y = src;
            this.z = d2;
            this.C = z3;
            this.D = f2;
            this.E = f3;
            this.F = l2;
            if (d2 != d3) {
                this.s = null;
            }
            this.b.setLooping(z3);
            this.b.setVolume(f2, f2);
            boolean z4 = !Intrinsics.areEqual(src, str);
            if (!z4 && !this.i && !this.l && !this.m) {
                if (z && StringsKt.isBlank(src)) {
                    FLog.d$default("InnerAudioContext", "play(empty src)", null, 4, null);
                    a(-1, "Failed to set, the src is invalid.");
                    return;
                }
                this.h = false;
                if (this.f && d2 != d3) {
                    FLog.d$default("InnerAudioContext", "play(prepared), startTime changed, current:" + d2 + " old:" + d3 + ", seekTo " + d2 + "s...", null, 4, null);
                    a(false, d2, false);
                }
                if (this.f && f3 != f4 && Build.VERSION.SDK_INT >= 23) {
                    try {
                        MediaPlayer mediaPlayer = this.b;
                        f$$ExternalSyntheticApiModelOutline0.m198m();
                        mediaPlayer.setPlaybackParams(f$$ExternalSyntheticApiModelOutline0.m189m().setSpeed(f3));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if ((z || z2) && this.f) {
                    FLog.d$default("InnerAudioContext", "play", null, 4, null);
                    A();
                    return;
                }
                return;
            }
            if (StringsKt.isBlank(src)) {
                FLog.d$default("InnerAudioContext", "play(change src, empty src)", null, 4, null);
                a(-1, "Failed to set, the src is invalid.");
                return;
            }
            if (z4) {
                FLog.d$default("InnerAudioContext", "play(change src)", null, 4, null);
            } else if (this.i) {
                FLog.d$default("InnerAudioContext", "play, previous state:stopped", null, 4, null);
            } else if (this.l) {
                FLog.d$default("InnerAudioContext", "play, previous state:completion", null, 4, null);
            } else if (this.m) {
                FLog.d$default("InnerAudioContext", "play, previous state:error", null, 4, null);
            }
            if (this.a && !z4 && !this.i && !this.m && this.l) {
                if (z) {
                    s();
                    q();
                    i();
                    if (d2 > 0) {
                        a(false, d2, false);
                    }
                    FLog.d$default("InnerAudioContext", "play", null, 4, null);
                    A();
                    return;
                }
                return;
            }
            s();
            this.b.reset();
            w();
            try {
                this.b.setDataSource(src);
                this.b.prepareAsync();
                q();
                return;
            } catch (Exception e3) {
                e3.printStackTrace();
                z();
                a(-1, "Failed to set, the src is invalid.");
                return;
            }
            e.printStackTrace();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public final void a(boolean z) {
        if (z && StringsKt.isBlank(this.y)) {
            a(-1, "pause audio fail");
            return;
        }
        C();
        d();
        if (this.h || this.i || this.j) {
            return;
        }
        this.h = true;
        z();
        try {
            if (this.b.isPlaying()) {
                FLog.d$default("InnerAudioContext", "pause", null, 4, null);
                try {
                    this.b.pause();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                k();
                p();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public final void a(boolean z, double d2, boolean z2) {
        if (z && StringsKt.isBlank(this.y)) {
            a(-1, "seek audio fail");
            return;
        }
        if (this.i || this.j) {
            return;
        }
        if (z2 && !this.f) {
            this.s = Double.valueOf(d2);
            return;
        }
        FLog.d$default("InnerAudioContext", "seekTo " + d2 + 's', null, 4, null);
        try {
            this.b.seekTo((int) (d2 * ((double) 1000)));
            if (this.q) {
                return;
            }
            n();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a() {
        FLog.d$default("InnerAudioContext", "destroy", null, 4, null);
        this.j = true;
        C();
        d();
        z();
        try {
            this.b.stop();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            this.b.release();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, String str) throws JSONException {
        a("onError", new JSONObject().put("errCode", i2).put("errMsg", str));
    }

    static /* synthetic */ void a(InnerAudioContext innerAudioContext, String str, JSONObject jSONObject, int i2, Object obj) throws JSONException {
        if ((i2 & 2) != 0) {
            jSONObject = null;
        }
        innerAudioContext.a(str, jSONObject);
    }

    private final void a(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("method", str);
        if (jSONObject != null) {
            jSONObject2.put("data", jSONObject);
        }
        HostBase.sendToServiceJSBridge$default(this.w, "onInnerAudio", jSONObject2.put("innerAudioContextId", this.x).toString(), null, null, 12, null);
    }
}
