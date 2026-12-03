package com.finogeeks.lib.applet.h.compressor;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.bt;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: AudioProcessThread.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends Thread implements o {
    private final m.a b;
    private final Integer c;
    private final Integer d;
    private Exception e;
    private final MediaMuxer f;
    private final int g;
    private final MediaExtractor h;
    private final CountDownLatch i;
    private n j;

    public a(Context context, m.a aVar, MediaMuxer mediaMuxer, Integer num, Integer num2, int i, CountDownLatch countDownLatch) {
        super("VideoProcessDecodeThread");
        this.b = aVar;
        this.c = num;
        this.d = num2;
        this.f = mediaMuxer;
        this.g = i;
        this.h = new MediaExtractor();
        this.i = countDownLatch;
    }

    private void b() throws TimeoutException {
        this.b.a(this.h);
        int iA = p.a(this.h, true);
        if (iA >= 0) {
            this.h.selectTrack(iA);
            MediaFormat trackFormat = this.h.getTrackFormat(iA);
            if (trackFormat.containsKey("mime")) {
                trackFormat.getString("mime");
            }
            Integer num = this.c;
            Integer numValueOf = num == null ? null : Integer.valueOf(num.intValue() * 1000);
            Integer num2 = this.d;
            Integer numValueOf2 = num2 != null ? Integer.valueOf(num2.intValue() * 1000) : null;
            if (!this.i.await(3L, TimeUnit.SECONDS)) {
                throw new TimeoutException("wait muxerStartLatch timeout!");
            }
            b.a(this.h, this.f, this.g, numValueOf, numValueOf2, this);
        }
        n nVar = this.j;
        if (nVar != null) {
            nVar.a(1.0f);
        }
        FLog.d(bt.at, "Audio Process Done!");
    }

    public Exception a() {
        return this.e;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        try {
            try {
                b();
            } catch (Exception e) {
                e.printStackTrace();
                this.e = e;
            }
        } finally {
            this.h.release();
        }
    }

    public void a(n nVar) {
        this.j = nVar;
    }

    @Override // com.finogeeks.lib.applet.h.compressor.o
    public void a(float f) {
        n nVar = this.j;
        if (nVar != null) {
            nVar.a(f);
        }
    }
}
