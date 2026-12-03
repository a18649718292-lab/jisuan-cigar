package com.finogeeks.lib.applet.h.compressor;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: VideoProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class m {
    public static int a = 20;

    /* JADX INFO: compiled from: VideoProcessor.java */
    public static class b {
        private Context a;
        private a b;
        private String c;
        private Integer d;
        private Integer e;
        private Integer f;
        private Integer g;
        private Integer h;
        private Integer i;
        private Integer j;
        private o k;
        private boolean l = true;

        public b(Context context) {
            this.a = context;
        }

        public b c(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        public b d(int i) {
            this.d = Integer.valueOf(i);
            return this;
        }

        private String d() {
            String str = this.c;
            if (str != null && !str.isEmpty()) {
                int iLastIndexOf = this.c.lastIndexOf(46);
                return iLastIndexOf < 0 ? "" : this.c.substring(iLastIndexOf).toLowerCase();
            }
            throw new IllegalStateException("output not configured");
        }

        public b a(a aVar) {
            this.b = aVar;
            return this;
        }

        public b b(int i) {
            this.i = Integer.valueOf(i);
            return this;
        }

        public void c() throws Exception {
            m.a(this.a, this);
        }

        public b a(String str) {
            this.c = str;
            return this;
        }

        public String b() {
            String strD = d();
            strD.hashCode();
            if (strD.equals(".webm")) {
                return "video/x-vnd.on2.vp8";
            }
            return !strD.equals(".3gp") ? "video/avc" : "video/3gpp";
        }

        public b a(int i) {
            this.h = Integer.valueOf(i);
            return this;
        }

        public b a(boolean z) {
            this.l = z;
            return this;
        }

        public b a(o oVar) {
            this.k = oVar;
            return this;
        }

        public int a() {
            String strD = d();
            strD.hashCode();
            if (strD.equals(".webm")) {
                return 1;
            }
            if (strD.equals(".3gp")) {
                return Build.VERSION.SDK_INT >= 26 ? 2 : 1;
            }
            return 0;
        }
    }

    public static void a(Context context, b bVar) throws Exception {
        MediaMuxer mediaMuxer;
        Integer num;
        long j;
        int iAddTrack;
        long jIntValue;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        bVar.b.a(mediaMetadataRetriever);
        int iIntValue = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
        int iIntValue2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
        int i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
        int i2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        int i3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        mediaMetadataRetriever.release();
        if (bVar.h == null) {
            bVar.h = Integer.valueOf(i2);
        }
        if (bVar.j == null) {
            bVar.j = 1;
        }
        if (bVar.d != null) {
            iIntValue = bVar.d.intValue();
        }
        if (bVar.e != null) {
            iIntValue2 = bVar.e.intValue();
        }
        if (iIntValue % 2 != 0) {
            iIntValue++;
        }
        int i4 = iIntValue;
        if (iIntValue2 % 2 != 0) {
            iIntValue2++;
        }
        int i5 = iIntValue2;
        MediaExtractor mediaExtractor = new MediaExtractor();
        bVar.b.a(mediaExtractor);
        int iA = p.a(mediaExtractor, false);
        int iA2 = p.a(mediaExtractor, true);
        MediaMuxer mediaMuxer2 = new MediaMuxer(bVar.c, bVar.a());
        mediaMuxer2.setOrientationHint(i);
        Integer numValueOf = bVar.g;
        long j2 = ((long) i3) * 1000;
        if (iA2 >= 0) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(iA2);
            int iA3 = com.finogeeks.lib.applet.h.compressor.b.a(trackFormat);
            int integer = trackFormat.getInteger("channel-count");
            int integer2 = trackFormat.getInteger("sample-rate");
            int iB = com.finogeeks.lib.applet.h.compressor.b.b(trackFormat);
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", integer2, integer);
            mediaFormatCreateAudioFormat.setInteger("bitrate", iA3);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", iB);
            long j3 = trackFormat.getLong("durationUs");
            if (bVar.f == null && bVar.g == null) {
                mediaMuxer2 = mediaMuxer2;
                jIntValue = j2;
            } else {
                jIntValue = (bVar.f == null || bVar.g == null) ? j2 : ((long) (bVar.g.intValue() - bVar.f.intValue())) * 1000;
                long jMin = Math.min(jIntValue, j3);
                mediaFormatCreateAudioFormat.setLong("durationUs", jMin);
                numValueOf = Integer.valueOf((bVar.f == null ? 0 : bVar.f.intValue()) + ((int) (jMin / 1000)));
            }
            com.finogeeks.lib.applet.h.compressor.b.a(mediaFormatCreateAudioFormat, 2, integer2, integer);
            mediaMuxer = mediaMuxer2;
            iAddTrack = mediaMuxer.addTrack(mediaFormatCreateAudioFormat);
            num = numValueOf;
            j = jIntValue;
        } else {
            mediaMuxer = mediaMuxer2;
            num = numValueOf;
            j = j2;
            iAddTrack = 0;
        }
        mediaExtractor.selectTrack(
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0172: INVOKE (r4v7 'mediaExtractor' android.media.MediaExtractor), (r22v0 int) VIRTUAL call: android.media.MediaExtractor.selectTrack(int):void A[MD:(int):void (c)] (LINE:73) in method: com.finogeeks.lib.applet.h.b.m.a(android.content.Context, com.finogeeks.lib.applet.h.b.m$b):void, file: classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r22v0 int
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            */
        /*
            Method dump skipped, instruction units count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.h.compressor.m.a(android.content.Context, com.finogeeks.lib.applet.h.b.m$b):void");
    }

    /* JADX INFO: compiled from: VideoProcessor.java */
    public static class a {
        public Context a;
        public String b;
        public Uri c;
        private int d;
        private int e;
        private int f;
        private int g;

        public a(String str) {
            this.b = str;
            try {
                a(str);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        private void a(String str) throws IOException {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            MediaExtractor mediaExtractor = new MediaExtractor();
            mediaExtractor.setDataSource(str);
            a(mediaMetadataRetriever, mediaExtractor);
        }

        private int b(MediaExtractor mediaExtractor) {
            int trackCount = mediaExtractor.getTrackCount();
            for (int i = 0; i < trackCount; i++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("video/") && trackFormat.containsKey("frame-rate")) {
                    return trackFormat.getInteger("frame-rate");
                }
            }
            return 0;
        }

        public int c() {
            return this.e;
        }

        public int d() {
            return this.d;
        }

        public a(Context context, Uri uri) {
            this.a = context;
            this.c = uri;
            try {
                a(context, uri);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        private void a(Context context, Uri uri) throws IOException {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            MediaExtractor mediaExtractor = new MediaExtractor();
            mediaExtractor.setDataSource(context, uri, (Map<String, String>) null);
            a(mediaMetadataRetriever, mediaExtractor);
        }

        public int b() {
            return this.g;
        }

        private void a(MediaMetadataRetriever mediaMetadataRetriever, MediaExtractor mediaExtractor) {
            this.d = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            this.e = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            this.f = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
            this.g = b(mediaExtractor);
            com.finogeeks.lib.applet.h.a.a.a(mediaMetadataRetriever);
            mediaExtractor.release();
        }

        public void a(MediaMetadataRetriever mediaMetadataRetriever) {
            String str = this.b;
            if (str != null) {
                mediaMetadataRetriever.setDataSource(str);
            } else {
                mediaMetadataRetriever.setDataSource(this.a, this.c);
            }
        }

        public void a(MediaExtractor mediaExtractor) {
            String str = this.b;
            if (str != null) {
                mediaExtractor.setDataSource(str);
            } else {
                mediaExtractor.setDataSource(this.a, this.c, (Map<String, String>) null);
            }
        }

        public int a() {
            return this.f;
        }
    }

    public static b a(Context context) {
        return new b(context);
    }
}
