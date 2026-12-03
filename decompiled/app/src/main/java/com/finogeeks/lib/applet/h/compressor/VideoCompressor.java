package com.finogeeks.lib.applet.h.compressor;

import android.content.Context;
import com.finogeeks.lib.applet.modules.ext.n;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.Async;
import com.finogeeks.lib.applet.utils.h;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.lib.applet.utils.u0;
import com.huawei.hms.network.embedded.g4;
import com.umeng.analytics.pro.f;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.b.i, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoCompressor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ.\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rJ6\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/media/compressor/VideoCompressor;", "", "()V", "compressAsync", "Lcom/finogeeks/lib/applet/utils/Async;", "", "Lcom/finogeeks/lib/applet/media/compressor/VideoCompressor$CompressResult;", f.X, "Landroid/content/Context;", "options", "Lcom/finogeeks/lib/applet/media/compressor/CompressOptions;", "compressSync", "block", "Lkotlin/Function1;", "", "compressVideo", "", "outputFile", "Ljava/io/File;", "CompressResult", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class VideoCompressor {
    public static final VideoCompressor a = new VideoCompressor();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.b.i$a */
    /* JADX INFO: compiled from: VideoCompressor.kt */
    public static final class a {
        private final File a;
        private final long b;
        private final boolean c;

        public a(File output, long j, boolean z) {
            Intrinsics.checkParameterIsNotNull(output, "output");
            this.a = output;
            this.b = j;
            this.c = z;
        }

        public final File a() {
            return this.a;
        }

        public final boolean b() {
            return this.c;
        }

        public String toString() {
            return "CompressResult(output=" + this.a.getAbsolutePath() + ", timeCostMills=" + (this.b / ((long) 1000)) + " sec, success=" + this.c + g4.l;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.b.i$b */
    /* JADX INFO: compiled from: VideoCompressor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/finogeeks/lib/applet/media/compressor/VideoCompressor$CompressResult;", "progressUpdater", "Lcom/finogeeks/lib/applet/utils/ProgressUpdater;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<u0, a> {
        final /* synthetic */ Context b;
        final /* synthetic */ CompressOptions c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.b.i$b$a */
        /* JADX INFO: compiled from: VideoCompressor.kt */
        static final class a extends Lambda implements Function1<Float, Unit> {
            final /* synthetic */ u0 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(u0 u0Var) {
                super(1);
                this.b = u0Var;
            }

            public final void a(float f) {
                this.b.a(MathKt.roundToInt(f * 100));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                a(f.floatValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, CompressOptions compressOptions) {
            super(1);
            this.b = context;
            this.c = compressOptions;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke(u0 progressUpdater) {
            Intrinsics.checkParameterIsNotNull(progressUpdater, "progressUpdater");
            return VideoCompressor.a.a(this.b, this.c, new a(progressUpdater));
        }
    }

    private VideoCompressor() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a a(VideoCompressor videoCompressor, Context context, CompressOptions compressOptions, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        return videoCompressor.a(context, compressOptions, function1);
    }

    public final a a(Context context, CompressOptions options, Function1<? super Float, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(options, "options");
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file = new File(options.getB());
        n.e(file.getParentFile());
        if (file.exists()) {
            file.delete();
        }
        return new a(file, System.currentTimeMillis() - jCurrentTimeMillis, a(context, options, function1, file) || file.exists());
    }

    private final boolean a(Context context, CompressOptions compressOptions, Function1<? super Float, Unit> function1, File file) {
        try {
            m.b bVarA = m.a(context).a(compressOptions.getA()).a(compressOptions.getB()).d(compressOptions.getC()).c(compressOptions.getD()).a(compressOptions.getE()).b(compressOptions.getF()).a(true);
            Object jVar = function1;
            if (function1 != null) {
                jVar = new j(function1);
            }
            bVarA.a((o) jVar).c();
            return true;
        } catch (Exception e) {
            FLog.e("VideoCompressor", "compressSync error", e);
            file.delete();
            s.a(context.getContentResolver().openInputStream(compressOptions.getA().c), compressOptions.getB());
            return false;
        }
    }

    public final Async<Unit, a> a(Context context, CompressOptions options) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(options, "options");
        return h.a(new b(context, options));
    }
}
