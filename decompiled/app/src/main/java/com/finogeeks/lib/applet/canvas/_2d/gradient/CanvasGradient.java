package com.finogeeks.lib.applet.canvas._2d.gradient;

import android.graphics.Shader;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.d.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CanvasGradient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0002 !B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/canvas/_2d/gradient/CanvasGradient;", "", "<init>", "()V", "", TypedValues.CycleType.S_WAVE_OFFSET, "", TypedValues.Custom.S_COLOR, "", "addColorStop", "(FI)V", "Landroid/graphics/Shader;", "toShader", "()Landroid/graphics/Shader;", "Ljava/util/ArrayList;", "Lcom/finogeeks/lib/applet/canvas/_2d/gradient/CanvasGradient$ColorStop;", "Lkotlin/collections/ArrayList;", "colorStops", "Ljava/util/ArrayList;", "", "getColors$finapplet_release", "()[I", "colors", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "", "getPositions$finapplet_release", "()[F", "positions", "ColorStop", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class CanvasGradient {
    private final ArrayList<a> a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.d.a$a */
    /* JADX INFO: compiled from: CanvasGradient.kt */
    public static final class a {
        private final float a;
        private final int b;

        public a(float f, int i) {
            this.a = f;
            this.b = i;
        }

        public final int a() {
            return this.b;
        }

        public final float b() {
            return this.a;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.d.a$b */
    /* JADX INFO: compiled from: CanvasGradient.kt */
    public static final class b extends CanvasGradient {
        b() {
        }

        @Override // com.finogeeks.lib.applet.canvas._2d.gradient.CanvasGradient
        public Shader c() {
            throw new IllegalArgumentException("DO NOT USE THIS, REPLACE THIS WITH OTHER CanvasGradient");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.d.a$c */
    /* JADX INFO: compiled from: CanvasGradient.kt */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new c(null);
        new b();
    }

    public CanvasGradient() {
        Intrinsics.checkExpressionValueIsNotNull(UUID.randomUUID().toString(), "UUID.randomUUID().toString()");
        this.a = new ArrayList<>();
    }

    public final int[] a() {
        int size = this.a.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.a.get(i).a();
        }
        return iArr;
    }

    public final float[] b() {
        int size = this.a.size();
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            fArr[i] = this.a.get(i).b();
        }
        return fArr;
    }

    public abstract Shader c();

    public final void a(float f, int i) {
        this.a.add(new a(f, i));
    }
}
