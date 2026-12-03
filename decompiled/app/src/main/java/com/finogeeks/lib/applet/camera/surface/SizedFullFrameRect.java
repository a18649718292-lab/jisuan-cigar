package com.finogeeks.lib.applet.camera.surface;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.finogeeks.lib.applet.camera.d.d;
import com.finogeeks.lib.applet.camera.d.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SizedFullFrameRect.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/camera/surface/SizedFullFrameRect;", "Lcom/finogeeks/lib/applet/camera/egl/FullFrameRect;", "", "name", "Lcom/finogeeks/lib/applet/camera/egl/Texture2dProgram;", "program", "<init>", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/camera/egl/Texture2dProgram;)V", "", "calculateBestViewPort", "()V", "", "textureId", "", "texMatrix", "drawFrame", "(I[F)V", "width", "height", "setInputSize", "(II)V", "setOutputSize", "Lcom/finogeeks/lib/applet/camera/surface/utils/MutableSize;", "inputSize", "Lcom/finogeeks/lib/applet/camera/surface/utils/MutableSize;", "getInputSize", "()Lcom/finogeeks/lib/applet/camera/surface/utils/MutableSize;", "Ljava/lang/String;", "outputSize", "getOutputSize", "Landroid/graphics/Rect;", "viewport", "Landroid/graphics/Rect;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class SizedFullFrameRect extends d {
    private final com.finogeeks.lib.applet.camera.surface.e.a c;
    private final com.finogeeks.lib.applet.camera.surface.e.a d;
    private final Rect e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.g.d$a */
    /* JADX INFO: compiled from: SizedFullFrameRect.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SizedFullFrameRect(String name, f program) {
        super(program);
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(program, "program");
        this.c = new com.finogeeks.lib.applet.camera.surface.e.a(0, 0);
        this.d = new com.finogeeks.lib.applet.camera.surface.e.a(0, 0);
        this.e = new Rect();
    }

    private final void d() {
        if (this.c.d() || this.d.d()) {
            return;
        }
        float fMax = Math.max(this.d.c() / this.c.c(), this.d.a() / this.c.a());
        int iC = (int) (this.c.c() * fMax);
        int iA = (int) (this.c.a() * fMax);
        int iC2 = (this.d.c() - iC) / 2;
        int iA2 = (this.d.a() - iA) / 2;
        this.e.set(iC2, iA2, iC + iC2, iA + iA2);
    }

    public final void a(int i, int i2) {
        this.c.b(i);
        this.c.a(i2);
        d();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final com.finogeeks.lib.applet.camera.surface.e.a getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final com.finogeeks.lib.applet.camera.surface.e.a getD() {
        return this.d;
    }

    public final void b(int i, int i2) {
        this.d.b(i);
        this.d.a(i2);
        d();
    }

    @Override // com.finogeeks.lib.applet.camera.d.d
    public void a(int i, float[] fArr) {
        if (!this.e.isEmpty()) {
            Rect rect = this.e;
            GLES20.glViewport(rect.left, rect.top, rect.width(), this.e.height());
        }
        super.a(i, fArr);
    }
}
