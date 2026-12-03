package com.finogeeks.lib.applet.h.compressor;

import android.content.Context;
import android.net.Uri;
import com.huawei.hms.network.embedded.c0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.b.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CompressOptions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB9\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0018\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/media/compressor/CompressOptions;", "", "Lcom/finogeeks/lib/applet/media/compressor/VideoProcessor$MediaSource;", c0.j, "", "output", "", "width", "height", "bitrate", "fps", "<init>", "(Lcom/finogeeks/lib/applet/media/compressor/VideoProcessor$MediaSource;Ljava/lang/String;IIII)V", "I", "getBitrate", "()I", "getFps", "getHeight", "Ljava/lang/String;", "getOutput", "()Ljava/lang/String;", "Lcom/finogeeks/lib/applet/media/compressor/VideoProcessor$MediaSource;", "getSource", "()Lcom/finogeeks/lib/applet/media/compressor/VideoProcessor$MediaSource;", "getWidth", "Builder", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CompressOptions {
    public static final b g = new b(null);
    private final m.a a;
    private final String b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.b.c$a */
    /* JADX INFO: compiled from: CompressOptions.kt */
    public static final class a {
        private String a;
        private int b;
        private int c;
        private int d;
        private int e;
        private final m.a f;

        public a(m.a source) {
            Intrinsics.checkParameterIsNotNull(source, "source");
            this.f = source;
            this.b = source.d();
            this.c = source.c();
            this.d = source.a();
            this.e = source.b();
        }

        public final a a(String dst) {
            Intrinsics.checkParameterIsNotNull(dst, "dst");
            this.a = dst;
            return this;
        }

        public final a b(float f) {
            return a(f, f);
        }

        public final a c(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("height must > 0".toString());
            }
            this.c = Math.min(i, this.f.c());
            return this;
        }

        public final a d(int i) {
            if (i <= 0 || i % 2 == 1) {
                throw new IllegalArgumentException("width must > 0 and even number".toString());
            }
            this.b = Math.min(i, this.f.d());
            return this;
        }

        public final a a(int i, int i2) {
            d(i);
            c(i2);
            return this;
        }

        public final a b(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("fps must be > 0".toString());
            }
            this.e = Math.min(i, this.f.b());
            return this;
        }

        public final a c(float f) {
            if (f > 0.0f && f <= 1.0f) {
                int iRoundToInt = MathKt.roundToInt(this.f.d() * f);
                if (iRoundToInt % 2 == 1) {
                    iRoundToInt++;
                }
                return d(iRoundToInt);
            }
            throw new IllegalArgumentException("scale must be in (0.0, 1.0]".toString());
        }

        public final a a(float f, float f2) {
            c(f);
            a(f2);
            return this;
        }

        public final a a(float f) {
            if (f > 0.0f && f <= 1.0f) {
                return c(MathKt.roundToInt(this.f.c() * f));
            }
            throw new IllegalArgumentException("scale must be in (0.0, 1.0]".toString());
        }

        public final a a(int i) {
            if (i > 0) {
                this.d = Math.min(i, this.f.a());
                return this;
            }
            throw new IllegalArgumentException("bitrate must be > 0".toString());
        }

        public final CompressOptions a() {
            if (this.a != null) {
                m.a aVar = this.f;
                String str = this.a;
                if (str == null) {
                    Intrinsics.throwNpe();
                }
                return new CompressOptions(aVar, str, this.b, this.c, this.d, this.e, null);
            }
            throw new IllegalArgumentException("You must set an output path".toString());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.b.c$b */
    /* JADX INFO: compiled from: CompressOptions.kt */
    public static final class b {
        private b() {
        }

        public final a a(String src) {
            Intrinsics.checkParameterIsNotNull(src, "src");
            m.a aVar = new m.a(src);
            return new a(aVar).a(aVar.a()).b(aVar.b()).a(aVar.d(), aVar.c());
        }

        public final a b(String src) {
            Intrinsics.checkParameterIsNotNull(src, "src");
            return new a(new m.a(src));
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CompressOptions b(Context context, Uri src, String dst) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(src, "src");
            Intrinsics.checkParameterIsNotNull(dst, "dst");
            return a(new m.a(context, src), dst);
        }

        public final CompressOptions a(Context context, Uri src, String dst) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(src, "src");
            Intrinsics.checkParameterIsNotNull(dst, "dst");
            return b(context, src, dst);
        }

        private final CompressOptions a(m.a aVar, String str) {
            Pair pair;
            if (aVar.d() < aVar.c()) {
                int iD = (int) ((540.0f / aVar.d()) * aVar.c());
                if (iD / 2 == 1) {
                    iD--;
                }
                pair = new Pair(540, Integer.valueOf(iD));
            } else {
                int iC = (int) ((540.0f / aVar.c()) * aVar.d());
                if (iC % 2 != 0) {
                    iC--;
                }
                pair = new Pair(Integer.valueOf(iC), 540);
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            return new a(aVar).a(str).a(iIntValue, iIntValue2).a(Math.min(550000, aVar.a())).b(Math.max(Math.min(aVar.b(), 25), 12)).a();
        }

        public final CompressOptions a(String src, String dst) {
            Intrinsics.checkParameterIsNotNull(src, "src");
            Intrinsics.checkParameterIsNotNull(dst, "dst");
            m.a aVar = new m.a(src);
            float fMin = (352 * 1.0f) / Math.min(aVar.d(), aVar.c());
            return new a(aVar).a(dst).b(fMin <= ((float) 1) ? Math.max(0.1f, fMin) : 1.0f).a(aVar.a() / 10).a();
        }
    }

    private CompressOptions(m.a aVar, String str, int i, int i2, int i3, int i4) {
        this.a = aVar;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final m.a getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getC() {
        return this.c;
    }

    public /* synthetic */ CompressOptions(m.a aVar, String str, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, str, i, i2, i3, i4);
    }
}
