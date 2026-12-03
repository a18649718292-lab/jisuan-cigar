package com.finogeeks.lib.applet.camera.encoder;

import android.media.MediaCodecInfo;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.finogeeks.lib.applet.camera.encoder.audio.AudioEncoder;
import com.finogeeks.lib.applet.camera.encoder.video.VideoEncoder;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AVEncoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001'\u0018\u00002\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\u00020\t2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/finogeeks/lib/applet/camera/encoder/AVEncoder;", "", "<init>", "()V", "Lcom/finogeeks/lib/applet/camera/encoder/audio/AudioEncoder$OnConfigListener;", "onAudioConfig", "Lcom/finogeeks/lib/applet/camera/encoder/video/VideoEncoder$OnConfigListener;", "onVideoConfig", "Lkotlin/Function1;", "", "onPrepared", "prepare", "(Lcom/finogeeks/lib/applet/camera/encoder/audio/AudioEncoder$OnConfigListener;Lcom/finogeeks/lib/applet/camera/encoder/video/VideoEncoder$OnConfigListener;Lkotlin/jvm/functions/Function1;)V", "Ljava/io/File;", "output", "Landroid/view/Surface;", "onPreStart", "start", "(Ljava/io/File;Lkotlin/jvm/functions/Function1;)V", "onStop", "stop", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/finogeeks/lib/applet/camera/encoder/audio/AudioEncoder;", "audioEncoder", "Lcom/finogeeks/lib/applet/camera/encoder/audio/AudioEncoder;", "Landroid/os/Handler;", "eventHandler", "Landroid/os/Handler;", "", "isStarted", "()Z", "Lcom/finogeeks/lib/applet/camera/encoder/MediaMuxerProxy;", "muxerProxy", "Lcom/finogeeks/lib/applet/camera/encoder/MediaMuxerProxy;", "outputFile", "Ljava/io/File;", "", "startAt", "J", "com/finogeeks/lib/applet/camera/encoder/AVEncoder$synchronizer$1", "synchronizer", "Lcom/finogeeks/lib/applet/camera/encoder/AVEncoder$synchronizer$1;", "Lcom/finogeeks/lib/applet/camera/encoder/video/VideoEncoder;", "videoEncoder", "Lcom/finogeeks/lib/applet/camera/encoder/video/VideoEncoder;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AVEncoder {
    private final h a = new h();
    private com.finogeeks.lib.applet.camera.encoder.b b;
    private AudioEncoder c;
    private VideoEncoder d;
    private Handler e;
    private File f;
    private long g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a$a */
    /* JADX INFO: compiled from: AVEncoder.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a$b */
    /* JADX INFO: compiled from: AVEncoder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"callOnPrepared", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.BooleanRef c;
        final /* synthetic */ Ref.BooleanRef d;
        final /* synthetic */ Function1 e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a$b$a */
        /* JADX INFO: compiled from: AVEncoder.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                bVar.e.invoke(AVEncoder.this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function1 function1) {
            super(0);
            this.c = booleanRef;
            this.d = booleanRef2;
            this.e = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Handler handler;
            if (this.c.element && this.d.element && (handler = AVEncoder.this.e) != null) {
                handler.post(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a$c */
    /* JADX INFO: compiled from: AVEncoder.kt */
    public static final class c implements AudioEncoder.b {
        final /* synthetic */ AudioEncoder.b a;
        final /* synthetic */ Ref.BooleanRef b;
        final /* synthetic */ b c;

        c(AudioEncoder.b bVar, Ref.BooleanRef booleanRef, b bVar2) {
            this.a = bVar;
            this.b = booleanRef;
            this.c = bVar2;
        }

        @Override // com.finogeeks.lib.applet.camera.encoder.audio.AudioEncoder.b
        public com.finogeeks.lib.applet.camera.encoder.audio.b a(MediaCodecInfo.AudioCapabilities capabilities) {
            Intrinsics.checkParameterIsNotNull(capabilities, "capabilities");
            com.finogeeks.lib.applet.camera.encoder.audio.b bVarA = this.a.a(capabilities);
            this.b.element = true;
            this.c.invoke2();
            return bVarA;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a$d */
    /* JADX INFO: compiled from: AVEncoder.kt */
    public static final class d implements VideoEncoder.b {
        final /* synthetic */ VideoEncoder.b a;
        final /* synthetic */ Ref.BooleanRef b;
        final /* synthetic */ b c;

        d(VideoEncoder.b bVar, Ref.BooleanRef booleanRef, b bVar2) {
            this.a = bVar;
            this.b = booleanRef;
            this.c = bVar2;
        }

        @Override // com.finogeeks.lib.applet.camera.encoder.video.VideoEncoder.b
        public com.finogeeks.lib.applet.camera.encoder.video.b a(MediaCodecInfo.VideoCapabilities capabilities) {
            Intrinsics.checkParameterIsNotNull(capabilities, "capabilities");
            com.finogeeks.lib.applet.camera.encoder.video.b bVarA = this.a.a(capabilities);
            this.b.element = true;
            this.c.invoke2();
            return bVarA;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a$e */
    /* JADX INFO: compiled from: AVEncoder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"doMuxerStop", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.BooleanRef c;
        final /* synthetic */ Ref.BooleanRef d;
        final /* synthetic */ Ref.LongRef e;
        final /* synthetic */ Ref.LongRef f;
        final /* synthetic */ Function1 g;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a$e$a */
        /* JADX INFO: compiled from: AVEncoder.kt */
        static final class a implements Runnable {
            a() {
            }

            /* JADX WARN: Code duplicated, block: B:28:0x007a  */
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                com.finogeeks.lib.applet.camera.encoder.b bVar = AVEncoder.this.b;
                if (bVar == null) {
                    Intrinsics.throwNpe();
                }
                File fileA = bVar.a();
                try {
                    com.finogeeks.lib.applet.camera.encoder.b bVar2 = AVEncoder.this.b;
                    if (bVar2 != null) {
                        bVar2.d();
                    }
                    com.finogeeks.lib.applet.camera.encoder.b bVar3 = AVEncoder.this.b;
                    if (bVar3 != null) {
                        bVar3.b();
                    }
                    AVEncoder.this.b = null;
                    z = true;
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                        AVEncoder.this.b = null;
                        z = false;
                    } catch (Throwable th2) {
                        AVEncoder.this.b = null;
                        throw th2;
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - AVEncoder.this.g;
                if (!z || jCurrentTimeMillis < 2000) {
                    fileA.delete();
                } else {
                    e eVar = e.this;
                    if (eVar.e.element <= 0 || eVar.f.element <= 0) {
                        fileA.delete();
                    } else {
                        File file = AVEncoder.this.f;
                        if (file == null) {
                            Intrinsics.throwNpe();
                        }
                        fileA.renameTo(file);
                    }
                }
                e eVar2 = e.this;
                Function1 function1 = eVar2.g;
                if (function1 != null) {
                    File file2 = AVEncoder.this.f;
                    if (file2 == null) {
                        Intrinsics.throwNpe();
                    }
                }
                AVEncoder.this.f = null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.LongRef longRef, Ref.LongRef longRef2, Function1 function1) {
            super(0);
            this.c = booleanRef;
            this.d = booleanRef2;
            this.e = longRef;
            this.f = longRef2;
            this.g = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.c.element && this.d.element) {
                Handler handler = AVEncoder.this.e;
                if (handler != null) {
                    handler.post(new a());
                }
                AVEncoder.this.e = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a$f */
    /* JADX INFO: compiled from: AVEncoder.kt */
    static final class f extends Lambda implements Function1<Long, Unit> {
        final /* synthetic */ Ref.LongRef b;
        final /* synthetic */ Ref.BooleanRef c;
        final /* synthetic */ e d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Ref.LongRef longRef, Ref.BooleanRef booleanRef, e eVar) {
            super(1);
            this.b = longRef;
            this.c = booleanRef;
            this.d = eVar;
        }

        public final void a(long j) {
            this.b.element = j;
            this.c.element = true;
            this.d.invoke2();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            a(l.longValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a$g */
    /* JADX INFO: compiled from: AVEncoder.kt */
    static final class g extends Lambda implements Function1<Long, Unit> {
        final /* synthetic */ Ref.LongRef b;
        final /* synthetic */ Ref.BooleanRef c;
        final /* synthetic */ e d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Ref.LongRef longRef, Ref.BooleanRef booleanRef, e eVar) {
            super(1);
            this.b = longRef;
            this.c = booleanRef;
            this.d = eVar;
        }

        public final void a(long j) {
            this.b.element = j;
            this.c.element = true;
            this.d.invoke2();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            a(l.longValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.a$h */
    /* JADX INFO: compiled from: AVEncoder.kt */
    public static final class h implements com.finogeeks.lib.applet.camera.encoder.c {
        private long a = -1;

        h() {
        }

        @Override // com.finogeeks.lib.applet.camera.encoder.c
        public long a() {
            return (System.nanoTime() - this.a) / ((long) 1000);
        }

        public void b() {
            this.a = System.nanoTime();
        }
    }

    static {
        new a(null);
    }

    public final void a(AudioEncoder.b onAudioConfig, VideoEncoder.b onVideoConfig, Function1<? super AVEncoder, Unit> onPrepared) {
        Intrinsics.checkParameterIsNotNull(onAudioConfig, "onAudioConfig");
        Intrinsics.checkParameterIsNotNull(onVideoConfig, "onVideoConfig");
        Intrinsics.checkParameterIsNotNull(onPrepared, "onPrepared");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            Intrinsics.throwNpe();
        }
        this.e = new Handler(looperMyLooper);
        this.c = new AudioEncoder(this.a);
        this.d = new VideoEncoder(this.a);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = false;
        b bVar = new b(booleanRef, booleanRef2, onPrepared);
        AudioEncoder audioEncoder = this.c;
        if (audioEncoder != null) {
            audioEncoder.a(new c(onAudioConfig, booleanRef, bVar));
        }
        VideoEncoder videoEncoder = this.d;
        if (videoEncoder != null) {
            videoEncoder.a(new d(onVideoConfig, booleanRef2, bVar));
        }
    }

    public final void a(File output, Function1<? super Surface, Unit> onPreStart) {
        Intrinsics.checkParameterIsNotNull(output, "output");
        Intrinsics.checkParameterIsNotNull(onPreStart, "onPreStart");
        if (this.c == null || this.d == null) {
            return;
        }
        this.f = output;
        this.b = new com.finogeeks.lib.applet.camera.encoder.b(new File(output.getAbsolutePath() + ".tmp"));
        this.a.b();
        AudioEncoder audioEncoder = this.c;
        if (audioEncoder != null) {
            com.finogeeks.lib.applet.camera.encoder.b bVar = this.b;
            if (bVar == null) {
                Intrinsics.throwNpe();
            }
            audioEncoder.a(bVar);
        }
        VideoEncoder videoEncoder = this.d;
        if (videoEncoder != null) {
            com.finogeeks.lib.applet.camera.encoder.b bVar2 = this.b;
            if (bVar2 == null) {
                Intrinsics.throwNpe();
            }
            videoEncoder.a(bVar2, onPreStart);
        }
        this.g = System.currentTimeMillis();
    }

    public final void a(Function1<? super File, Unit> function1) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = false;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = 0L;
        e eVar = new e(booleanRef, booleanRef2, longRef, longRef2, function1);
        AudioEncoder audioEncoder = this.c;
        if (audioEncoder != null) {
            audioEncoder.a(new f(longRef, booleanRef, eVar));
        }
        this.c = null;
        VideoEncoder videoEncoder = this.d;
        if (videoEncoder != null) {
            videoEncoder.a(new g(longRef2, booleanRef2, eVar));
        }
        this.d = null;
    }
}
