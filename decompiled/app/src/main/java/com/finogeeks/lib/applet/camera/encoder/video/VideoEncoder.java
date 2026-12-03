package com.finogeeks.lib.applet.camera.encoder.video;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoEncoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0019\b\u0007\u0018\u00002\u00020\u0001:\u0002+,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u0010\u0010\u0011J0\u0010\u0017\u001a\u00020\b2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0016\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010!R\u0016\u0010\"\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/finogeeks/lib/applet/camera/encoder/video/VideoEncoder;", "", "Lcom/finogeeks/lib/applet/camera/encoder/TimeSynchronizer;", "synchronizer", "<init>", "(Lcom/finogeeks/lib/applet/camera/encoder/TimeSynchronizer;)V", "Lcom/finogeeks/lib/applet/camera/encoder/video/VideoEncoder$OnConfigListener;", "onConfig", "", "prepare", "(Lcom/finogeeks/lib/applet/camera/encoder/video/VideoEncoder$OnConfigListener;)V", "Lcom/finogeeks/lib/applet/camera/encoder/MediaMuxerProxy;", "muxerProxy", "Lkotlin/Function1;", "Landroid/view/Surface;", "onPreStart", "start", "(Lcom/finogeeks/lib/applet/camera/encoder/MediaMuxerProxy;Lkotlin/jvm/functions/Function1;)V", "", "Lkotlin/ParameterName;", "name", "frameCount", "callback", "stop", "(Lkotlin/jvm/functions/Function1;)V", "com/finogeeks/lib/applet/camera/encoder/video/VideoEncoder$callback$1", "Lcom/finogeeks/lib/applet/camera/encoder/video/VideoEncoder$callback$1;", "Landroid/os/Handler;", "encoderHandler", "Landroid/os/Handler;", "Landroid/os/HandlerThread;", "encoderThread", "Landroid/os/HandlerThread;", "Lcom/finogeeks/lib/applet/camera/encoder/MediaMuxerProxy;", "pushedFrames", "J", "Lcom/finogeeks/lib/applet/camera/encoder/TimeSynchronizer;", "Landroid/media/MediaCodec;", "videoCodec", "Landroid/media/MediaCodec;", "", "videoTrackId", "I", "Companion", "OnConfigListener", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VideoEncoder {
    private com.finogeeks.lib.applet.camera.encoder.b a;
    private MediaCodec b;
    private HandlerThread c;
    private Handler d;
    private long e;
    private c f;
    private int g;
    private final com.finogeeks.lib.applet.camera.encoder.c h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.c$a */
    /* JADX INFO: compiled from: VideoEncoder.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.c$b */
    /* JADX INFO: compiled from: VideoEncoder.kt */
    public interface b {
        com.finogeeks.lib.applet.camera.encoder.video.b a(MediaCodecInfo.VideoCapabilities videoCapabilities);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.c$c */
    /* JADX INFO: compiled from: VideoEncoder.kt */
    public static final class c extends MediaCodec.Callback {
        c() {
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec codec, MediaCodec.CodecException e) {
            Intrinsics.checkParameterIsNotNull(codec, "codec");
            Intrinsics.checkParameterIsNotNull(e, "e");
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec codec, int i) {
            Intrinsics.checkParameterIsNotNull(codec, "codec");
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(MediaCodec codec, int i, MediaCodec.BufferInfo info) {
            Intrinsics.checkParameterIsNotNull(codec, "codec");
            Intrinsics.checkParameterIsNotNull(info, "info");
            info.presentationTimeUs = VideoEncoder.this.h.a();
            com.finogeeks.lib.applet.camera.encoder.b bVar = VideoEncoder.this.a;
            if (bVar != null) {
                int i2 = VideoEncoder.this.g;
                ByteBuffer outputBuffer = codec.getOutputBuffer(i);
                if (outputBuffer == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(outputBuffer, "codec.getOutputBuffer(index)!!");
                bVar.a(i2, outputBuffer, info);
            }
            MediaCodec mediaCodec = VideoEncoder.this.b;
            if (mediaCodec != null) {
                mediaCodec.releaseOutputBuffer(i, false);
            }
            VideoEncoder.this.e++;
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
            Intrinsics.checkParameterIsNotNull(codec, "codec");
            Intrinsics.checkParameterIsNotNull(format, "format");
            VideoEncoder videoEncoder = VideoEncoder.this;
            com.finogeeks.lib.applet.camera.encoder.b bVar = videoEncoder.a;
            if (bVar == null) {
                Intrinsics.throwNpe();
            }
            MediaFormat outputFormat = codec.getOutputFormat();
            Intrinsics.checkExpressionValueIsNotNull(outputFormat, "codec.outputFormat");
            videoEncoder.g = bVar.b(outputFormat);
            com.finogeeks.lib.applet.camera.encoder.b bVar2 = VideoEncoder.this.a;
            if (bVar2 != null) {
                bVar2.c();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.c$d */
    /* JADX INFO: compiled from: VideoEncoder.kt */
    static final class d implements Runnable {
        final /* synthetic */ b c;

        d(b bVar) {
            this.c = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoEncoder.this.b = MediaCodec.createEncoderByType("video/avc");
            MediaCodec mediaCodec = VideoEncoder.this.b;
            if (mediaCodec == null) {
                Intrinsics.throwNpe();
            }
            MediaCodecInfo codecInfo = mediaCodec.getCodecInfo();
            Intrinsics.checkExpressionValueIsNotNull(codecInfo, "videoCodec!!.codecInfo");
            MediaCodecInfo.CodecCapabilities capabilities = codecInfo.getCapabilitiesForType("video/avc");
            b bVar = this.c;
            Intrinsics.checkExpressionValueIsNotNull(capabilities, "capabilities");
            MediaCodecInfo.VideoCapabilities videoCapabilities = capabilities.getVideoCapabilities();
            Intrinsics.checkExpressionValueIsNotNull(videoCapabilities, "capabilities.videoCapabilities");
            MediaFormat mediaFormatA = bVar.a(videoCapabilities).a("video/avc");
            MediaCodec mediaCodec2 = VideoEncoder.this.b;
            if (mediaCodec2 != null) {
                mediaCodec2.setCallback(VideoEncoder.this.f);
            }
            MediaCodec mediaCodec3 = VideoEncoder.this.b;
            if (mediaCodec3 != null) {
                mediaCodec3.configure(mediaFormatA, (Surface) null, (MediaCrypto) null, 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.c$e */
    /* JADX INFO: compiled from: VideoEncoder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class e implements Runnable {
        final /* synthetic */ Function1 c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.c$e$a */
        /* JADX INFO: compiled from: VideoEncoder.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaCodec mediaCodec = VideoEncoder.this.b;
                if (mediaCodec != null) {
                    mediaCodec.start();
                }
            }
        }

        e(Function1 function1) {
            this.c = function1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                MediaCodec mediaCodec = VideoEncoder.this.b;
                Surface surfaceCreateInputSurface = mediaCodec != null ? mediaCodec.createInputSurface() : null;
                if (surfaceCreateInputSurface == null) {
                    Intrinsics.throwNpe();
                }
                this.c.invoke(surfaceCreateInputSurface);
                Handler handler = VideoEncoder.this.d;
                if (handler != null) {
                    handler.post(new a());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.c$f */
    /* JADX INFO: compiled from: VideoEncoder.kt */
    static final class f implements Runnable {
        final /* synthetic */ Function1 c;

        f(Function1 function1) {
            this.c = function1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MediaCodec mediaCodec = VideoEncoder.this.b;
            if (mediaCodec != null) {
                mediaCodec.signalEndOfInputStream();
            }
            MediaCodec mediaCodec2 = VideoEncoder.this.b;
            if (mediaCodec2 != null) {
                mediaCodec2.stop();
            }
            MediaCodec mediaCodec3 = VideoEncoder.this.b;
            if (mediaCodec3 != null) {
                mediaCodec3.release();
            }
            VideoEncoder.this.b = null;
            this.c.invoke(Long.valueOf(VideoEncoder.this.e));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.c$g */
    /* JADX INFO: compiled from: VideoEncoder.kt */
    static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            HandlerThread handlerThread = VideoEncoder.this.c;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            VideoEncoder.this.c = null;
            VideoEncoder.this.d = null;
        }
    }

    static {
        new a(null);
    }

    public VideoEncoder(com.finogeeks.lib.applet.camera.encoder.c synchronizer) {
        Intrinsics.checkParameterIsNotNull(synchronizer, "synchronizer");
        this.h = synchronizer;
        this.f = new c();
        this.g = -1;
    }

    public final void a(b onConfig) {
        Intrinsics.checkParameterIsNotNull(onConfig, "onConfig");
        HandlerThread handlerThread = new HandlerThread("video-encoder");
        this.c = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = this.c;
        if (handlerThread2 == null) {
            Intrinsics.throwNpe();
        }
        Handler handler = new Handler(handlerThread2.getLooper());
        this.d = handler;
        handler.post(new d(onConfig));
    }

    public final void a(com.finogeeks.lib.applet.camera.encoder.b muxerProxy, Function1<? super Surface, Unit> onPreStart) {
        Intrinsics.checkParameterIsNotNull(muxerProxy, "muxerProxy");
        Intrinsics.checkParameterIsNotNull(onPreStart, "onPreStart");
        if (this.b == null) {
            return;
        }
        this.a = muxerProxy;
        Handler handler = this.d;
        if (handler != null) {
            handler.post(new e(onPreStart));
        }
    }

    public final void a(Function1<? super Long, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Handler handler = this.d;
        if (handler != null) {
            handler.post(new f(callback));
        }
        Handler handler2 = this.d;
        if (handler2 != null) {
            handler2.post(new g());
        }
    }
}
