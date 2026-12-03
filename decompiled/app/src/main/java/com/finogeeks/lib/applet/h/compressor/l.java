package com.finogeeks.lib.applet.h.compressor;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.view.Surface;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: VideoEncodeThread.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends Thread implements e {
    private MediaCodec b;
    private final MediaMuxer c;
    private final AtomicBoolean d;
    private final CountDownLatch e;
    private Exception f;
    private int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final MediaExtractor m;
    private final int n;
    private final CountDownLatch o;
    private volatile Surface p;
    private n q;
    private String r;

    public l(MediaExtractor mediaExtractor, MediaMuxer mediaMuxer, int i, int i2, int i3, int i4, int i5, int i6, String str, int i7, AtomicBoolean atomicBoolean, CountDownLatch countDownLatch) {
        super("VideoProcessEncodeThread");
        this.c = mediaMuxer;
        this.d = atomicBoolean;
        this.e = countDownLatch;
        this.m = mediaExtractor;
        this.g = i;
        this.i = i3;
        this.h = i2;
        this.j = i4;
        this.l = i6;
        this.r = str;
        this.n = i7;
        this.k = i5;
        this.o = new CountDownLatch(1);
    }

    private void a(MediaCodec.BufferInfo bufferInfo) {
        n nVar = this.q;
        if (nVar == null) {
            return;
        }
        nVar.a((bufferInfo.flags & 4) > 0 ? Long.MAX_VALUE : bufferInfo.presentationTimeUs);
    }

    private void c() throws IOException {
        String str;
        MediaFormat trackFormat = this.m.getTrackFormat(this.n);
        int integer = this.k;
        if (integer <= 0) {
            integer = trackFormat.containsKey("frame-rate") ? trackFormat.getInteger("frame-rate") : m.a;
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.r, this.h, this.i);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", integer);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.j);
        if (Build.VERSION.SDK_INT >= 23) {
            mediaFormatCreateVideoFormat.setInteger("rotation-degrees", this.l);
        }
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.r);
        this.b = mediaCodecCreateEncoderByType;
        String str2 = "l";
        if (p.a(mediaCodecCreateEncoderByType, this.r, mediaFormatCreateVideoFormat, 8, 512)) {
            FLog.d("l", "supportProfileHigh,enable ProfileHigh");
        }
        int iA = p.a(this.b, this.r);
        if (iA > 0 && this.g > iA) {
            FLog.d("l", this.g + " bitrate too large,set to:" + iA);
            this.g = (int) (((float) iA) * 0.8f);
        }
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.g);
        int i = 1;
        this.b.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.p = this.b.createInputSurface();
        this.b.start();
        this.o.countDown();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int i2 = (int) (1000000.0f / integer);
        int i3 = -5;
        boolean z = false;
        int i4 = 0;
        int iAddTrack = -5;
        boolean z2 = false;
        long j = -1;
        while (true) {
            if (this.d.get() && !z) {
                this.b.signalEndOfInputStream();
                z = true;
            }
            try {
                int iDequeueOutputBuffer = this.b.dequeueOutputBuffer(bufferInfo, 2500L);
                FLog.d(str2, "encode outputBufferIndex = " + iDequeueOutputBuffer);
                if (z && iDequeueOutputBuffer == -1) {
                    i4 += i;
                    if (i4 > 10) {
                        FLog.d(str2, "INFO_TRY_AGAIN_LATER 10 times,force End!");
                        break;
                    }
                } else {
                    i4 = 0;
                }
                if (iDequeueOutputBuffer != -1) {
                    if (iDequeueOutputBuffer == -2) {
                        MediaFormat outputFormat = this.b.getOutputFormat();
                        if (iAddTrack == i3) {
                            iAddTrack = this.c.addTrack(outputFormat);
                            this.c.start();
                            this.e.countDown();
                        }
                        FLog.d(str2, "encode newFormat = " + outputFormat);
                    } else if (iDequeueOutputBuffer < 0) {
                        FLog.d(str2, "unexpected result from decoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                    } else {
                        ByteBuffer outputBuffer = this.b.getOutputBuffer(iDequeueOutputBuffer);
                        if (bufferInfo.flags == 4) {
                            str = str2;
                            if (bufferInfo.presentationTimeUs < 0) {
                                bufferInfo.presentationTimeUs = 0L;
                            }
                        } else {
                            str = str2;
                        }
                        if (z2 || j == -1 || bufferInfo.presentationTimeUs >= ((long) (i2 / 2)) + j) {
                            str2 = str;
                        } else {
                            str2 = str;
                            FLog.d(str2, "video 时间戳错误，lastVideoFrameTimeUs:" + j + " info.presentationTimeUs:" + bufferInfo.presentationTimeUs + " VIDEO_FRAME_TIME_US:" + i2);
                            z2 = true;
                        }
                        if (z2) {
                            bufferInfo.presentationTimeUs = ((long) i2) + j;
                            FLog.d(str2, "video 时间戳错误，使用修正的时间戳:" + bufferInfo.presentationTimeUs);
                            z2 = false;
                        }
                        if (bufferInfo.flags != 2) {
                            j = bufferInfo.presentationTimeUs;
                        }
                        FLog.d(str2, "writeSampleData,size:" + bufferInfo.size + " time:" + (bufferInfo.presentationTimeUs / 1000));
                        this.c.writeSampleData(iAddTrack, outputBuffer, bufferInfo);
                        a(bufferInfo);
                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if (bufferInfo.flags == 4) {
                            FLog.d(str2, "encoderDone");
                            break;
                        } else {
                            i3 = -5;
                            i = 1;
                        }
                    }
                }
            } catch (Exception e) {
                FLog.e(str2, "dequeueOutputBuffer", e);
            }
        }
        FLog.d(str2, "Video Encode Done!");
    }

    public Exception b() {
        return this.f;
    }

    @Override // com.finogeeks.lib.applet.h.compressor.e
    public Surface getSurface() {
        return this.p;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0035 A[PHI: r0
  0x0035: PHI (r0v6 'e' java.lang.Exception) = (r0v2 'e' java.lang.Exception), (r0v8 'e' java.lang.Exception) binds: [B:22:0x0033, B:10:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        MediaCodec mediaCodec;
        Exception exc;
        super.run();
        try {
            c();
            try {
                if (this.b != null) {
                }
            } catch (Exception e) {
                e = e;
                exc = this.f;
                if (exc == null) {
                    exc = e;
                }
                this.f = exc;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            this.f = e2;
            try {
                if (this.b != null) {
                    mediaCodec = this.b;
                }
            } catch (Exception e3) {
                e = e3;
                exc = this.f;
                if (exc == null) {
                    exc = e;
                }
                this.f = exc;
                e.printStackTrace();
            }
        } finally {
            try {
                mediaCodec = this.b;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                    this.b.release();
                }
            } catch (Exception e4) {
                Exception exc2 = this.f;
                if (exc2 == null) {
                    exc2 = e4;
                }
                this.f = exc2;
                e4.printStackTrace();
            }
        }
    }

    @Override // com.finogeeks.lib.applet.h.compressor.e
    public CountDownLatch a() {
        return this.o;
    }

    public void a(n nVar) {
        this.q = nVar;
    }
}
