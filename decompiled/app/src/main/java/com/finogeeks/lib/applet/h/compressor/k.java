package com.finogeeks.lib.applet.h.compressor;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: VideoDecodeThread.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends Thread {
    private MediaExtractor b;
    private MediaCodec c;
    private Integer d;
    private Integer e;
    private AtomicBoolean f;
    private Exception g;
    private int h;
    private e i;
    private f j;
    private g k;
    private Integer l;
    private Integer m;
    private boolean n;
    private d o;

    public k(e eVar, MediaExtractor mediaExtractor, Integer num, Integer num2, Integer num3, Integer num4, boolean z, int i, AtomicBoolean atomicBoolean) {
        super("VideoProcessDecodeThread");
        this.b = mediaExtractor;
        this.d = num;
        this.e = num2;
        this.h = i;
        this.f = atomicBoolean;
        this.i = eVar;
        this.l = num4;
        this.m = num3;
        this.n = z;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0112  */
    /* JADX WARN: Code duplicated, block: B:37:0x011f  */
    private void b() {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        int iDequeueInputBuffer;
        Integer num;
        try {
            if (!this.i.a().await(5L, TimeUnit.SECONDS)) {
                this.g = new TimeoutException("wait eglContext timeout!");
                return;
            }
            f fVar = new f(this.i.getSurface());
            this.j = fVar;
            fVar.a();
            MediaFormat trackFormat = this.b.getTrackFormat(this.h);
            int i2 = 0;
            if (Build.VERSION.SDK_INT >= 23) {
                trackFormat.setInteger("rotation-degrees", 0);
            }
            this.c = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
            g gVar = new g();
            this.k = gVar;
            this.c.configure(trackFormat, gVar.b(), (MediaCrypto) null, 0);
            this.c.start();
            if (this.n && (num = this.m) != null && this.l != null && num.intValue() > this.l.intValue()) {
                this.o = new d(this.m.intValue(), this.l.intValue());
                FLog.d("k", "帧率过高，需要丢帧:" + this.m + "->" + this.l);
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            boolean z5 = false;
            boolean z6 = false;
            int i3 = 0;
            int i4 = 0;
            long j = -1;
            while (!z5) {
                long j2 = 2500;
                int i5 = -1;
                if (!z6) {
                    int sampleTrackIndex = this.b.getSampleTrackIndex();
                    if (sampleTrackIndex == this.h) {
                        int iDequeueInputBuffer2 = this.c.dequeueInputBuffer(2500L);
                        if (iDequeueInputBuffer2 >= 0) {
                            int sampleData = this.b.readSampleData(this.c.getInputBuffer(iDequeueInputBuffer2), i2);
                            if (sampleData < 0) {
                                this.c.queueInputBuffer(iDequeueInputBuffer2, 0, 0, 0L, 4);
                                z5 = true;
                            } else {
                                this.c.queueInputBuffer(iDequeueInputBuffer2, 0, sampleData, this.b.getSampleTime(), 0);
                                this.b.advance();
                            }
                        }
                    } else {
                        z4 = sampleTrackIndex == -1;
                        if (z4) {
                            FLog.d("k", "inputDone");
                            iDequeueInputBuffer = this.c.dequeueInputBuffer(2500L);
                            if (iDequeueInputBuffer >= 0) {
                                this.c.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                z6 = true;
                            }
                        }
                    }
                    if (z4) {
                        FLog.d("k", "inputDone");
                        iDequeueInputBuffer = this.c.dequeueInputBuffer(2500L);
                        if (iDequeueInputBuffer >= 0) {
                            this.c.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                            z6 = true;
                        }
                    }
                }
                boolean z7 = !z5;
                if (z5) {
                    FLog.d("k", "decoderOutputAvailable:" + z7);
                }
                while (true) {
                    if (z7) {
                        try {
                            int iDequeueOutputBuffer = this.c.dequeueOutputBuffer(bufferInfo, j2);
                            FLog.d("k", "outputBufferIndex = " + iDequeueOutputBuffer);
                            if (z6 && iDequeueOutputBuffer == i5) {
                                i4++;
                                if (i4 > 10) {
                                    FLog.e("k", "INFO_TRY_AGAIN_LATER 10 times,force End!");
                                    z5 = true;
                                }
                            } else {
                                i4 = 0;
                            }
                            if (iDequeueOutputBuffer != i5) {
                                if (iDequeueOutputBuffer == -2) {
                                    FLog.d("k", "decode newFormat = " + this.c.getOutputFormat());
                                } else if (iDequeueOutputBuffer < 0) {
                                    FLog.e("k", "unexpected result from decoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                                } else {
                                    Integer num2 = this.e;
                                    boolean z8 = z7;
                                    if (num2 == null || bufferInfo.presentationTimeUs < num2.intValue() * 1000) {
                                        z = z5;
                                        z2 = true;
                                    } else {
                                        bufferInfo.flags |= 4;
                                        z = true;
                                        z6 = true;
                                        z2 = false;
                                    }
                                    Integer num3 = this.d;
                                    if (num3 != null) {
                                        z3 = z2;
                                        i = iDequeueOutputBuffer;
                                        if (bufferInfo.presentationTimeUs < num3.intValue() * 1000) {
                                            FLog.e("k", "drop frame startTime = " + this.d + " present time = " + (bufferInfo.presentationTimeUs / 1000));
                                            z3 = false;
                                        }
                                    } else {
                                        i = iDequeueOutputBuffer;
                                        z3 = z2;
                                    }
                                    if (bufferInfo.flags == 4) {
                                        this.c.releaseOutputBuffer(i, false);
                                        FLog.d("k", "decoderDone");
                                        z5 = true;
                                    } else {
                                        int i6 = i;
                                        d dVar = this.o;
                                        if (dVar != null && dVar.a(i3)) {
                                            FLog.d("k", "帧率过高，丢帧:" + i3);
                                            z3 = false;
                                        }
                                        i3++;
                                        this.c.releaseOutputBuffer(i6, z3);
                                        if (z3) {
                                            try {
                                                this.k.a();
                                                if (j == -1) {
                                                    j = bufferInfo.presentationTimeUs;
                                                    FLog.d("k", "videoStartTime:" + (j / 1000));
                                                }
                                                this.k.a(false);
                                                long j3 = (bufferInfo.presentationTimeUs - j) * 1000;
                                                FLog.d("k", "drawImage,setPresentationTimeMs:" + ((j3 / 1000) / 1000));
                                                this.j.a(j3);
                                                this.j.c();
                                                z5 = z;
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                                z5 = z;
                                                z7 = z8;
                                                i2 = 0;
                                                j2 = 2500;
                                                i5 = -1;
                                            }
                                        }
                                        z5 = z;
                                        z7 = z8;
                                        i2 = 0;
                                        j2 = 2500;
                                        i5 = -1;
                                    }
                                    i2 = 0;
                                }
                                j2 = 2500;
                            }
                        } catch (Exception e2) {
                            FLog.d("k", "outputBufferIndex", e2);
                        }
                    }
                }
            }
            FLog.d("k", "Video Decode Done!");
            this.f.set(true);
        } catch (InterruptedException e3) {
            e3.printStackTrace();
            this.g = e3;
        }
    }

    public Exception a() {
        return this.g;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0055 A[PHI: r0
  0x0055: PHI (r0v7 'e' java.lang.Exception) = (r0v4 'e' java.lang.Exception), (r0v10 'e' java.lang.Exception) binds: [B:34:0x0053, B:16:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Exception exc;
        super.run();
        try {
            b();
            f fVar = this.j;
            if (fVar != null) {
                fVar.b();
            }
            g gVar = this.k;
            if (gVar != null) {
                gVar.c();
            }
            try {
                if (this.c != null) {
                }
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                exc = this.g;
                if (exc == null) {
                    exc = e;
                }
                this.g = exc;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            this.g = e2;
            f fVar2 = this.j;
            if (fVar2 != null) {
                fVar2.b();
            }
            g gVar2 = this.k;
            if (gVar2 != null) {
                gVar2.c();
            }
            try {
                if (this.c != null) {
                }
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
                exc = this.g;
                if (exc == null) {
                    exc = e;
                }
                this.g = exc;
            }
        } finally {
            f fVar3 = this.j;
            if (fVar3 != null) {
                fVar3.b();
            }
            g gVar3 = this.k;
            if (gVar3 != null) {
                gVar3.c();
            }
            try {
                MediaCodec mediaCodec = this.c;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                    this.c.release();
                }
            } catch (Exception e4) {
                e = e4;
                e.printStackTrace();
                Exception exc2 = this.g;
                if (exc2 != null) {
                    e = exc2;
                }
                this.g = e;
            }
        }
    }
}
