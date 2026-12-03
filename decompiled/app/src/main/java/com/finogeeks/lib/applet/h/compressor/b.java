package com.finogeeks.lib.applet.h.compressor;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AudioUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final Map<Integer, Integer> a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put(96000, 0);
        map.put(88200, 1);
        map.put(64000, 2);
        map.put(48000, 3);
        map.put(44100, 4);
        map.put(32000, 5);
        map.put(24000, 6);
        map.put(22050, 7);
        map.put(16000, 8);
        map.put(Integer.valueOf(Error.ErrorCodeNetworkError), 9);
        map.put(11025, 10);
        map.put(8000, 11);
        map.put(7350, 12);
    }

    public static long a(MediaExtractor mediaExtractor, MediaMuxer mediaMuxer, int i, Integer num, Integer num2, o oVar) {
        return a(mediaExtractor, mediaMuxer, i, num, num2, 0L, oVar);
    }

    public static int b(MediaFormat mediaFormat) {
        if (mediaFormat.containsKey("max-input-size")) {
            return mediaFormat.getInteger("max-input-size");
        }
        return 100000;
    }

    public static long a(MediaExtractor mediaExtractor, MediaMuxer mediaMuxer, int i, Integer num, Integer num2, long j, o oVar) {
        int iA = p.a(mediaExtractor, true);
        mediaExtractor.selectTrack(iA);
        Integer num3 = num == null ? 0 : num;
        mediaExtractor.seekTo(num3.intValue(), 2);
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(iA);
        long j2 = trackFormat.getLong("durationUs");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(trackFormat.getInteger("max-input-size"));
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        long j3 = j;
        while (true) {
            long sampleTime = mediaExtractor.getSampleTime();
            if (sampleTime == -1) {
                break;
            }
            if (sampleTime >= num3.intValue()) {
                if (num2 != null && sampleTime > num2.intValue()) {
                    break;
                }
                if (oVar != null) {
                    float fIntValue = (sampleTime - ((long) num3.intValue())) / (num2 == null ? j2 : num2.intValue() - num3.intValue());
                    if (fIntValue < 0.0f) {
                        fIntValue = 0.0f;
                    }
                    if (fIntValue > 1.0f) {
                        fIntValue = 1.0f;
                    }
                    oVar.a(fIntValue);
                }
                bufferInfo.presentationTimeUs = (sampleTime - ((long) num3.intValue())) + j;
                bufferInfo.flags = mediaExtractor.getSampleFlags();
                bufferInfo.size = mediaExtractor.readSampleData(byteBufferAllocateDirect, 0);
                if (bufferInfo.size < 0) {
                    break;
                }
                FLog.d("b", "writeAudioSampleData,time:" + (bufferInfo.presentationTimeUs / 1000.0f));
                mediaMuxer.writeSampleData(i, byteBufferAllocateDirect, bufferInfo);
                long j4 = bufferInfo.presentationTimeUs;
                mediaExtractor.advance();
                j3 = j4;
            } else {
                mediaExtractor.advance();
            }
        }
        return j3;
    }

    public static int a(MediaFormat mediaFormat) {
        if (mediaFormat.containsKey("bitrate")) {
            return mediaFormat.getInteger("bitrate");
        }
        return 192000;
    }

    public static void a(MediaFormat mediaFormat, int i, int i2, int i3) {
        Map<Integer, Integer> map = a;
        int iIntValue = map.containsKey(Integer.valueOf(i2)) ? map.get(Integer.valueOf(i2)).intValue() : 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.put(0, (byte) ((i << 3) | (iIntValue >> 1)));
        byteBufferAllocate.put(1, (byte) (((iIntValue & 1) << 7) | (i3 << 3)));
        mediaFormat.setByteBuffer("csd-0", byteBufferAllocate);
    }
}
