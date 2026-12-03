package com.finogeeks.lib.applet.canvas._2d.gradient;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import com.finogeeks.lib.applet.canvas.image.IWebImage;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CanvasPattern.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b extends CanvasGradient {
    private final IWebImage b;
    private final String c;

    public b(IWebImage image, String repetition) {
        Intrinsics.checkParameterIsNotNull(image, "image");
        Intrinsics.checkParameterIsNotNull(repetition, "repetition");
        this.b = image;
        this.c = repetition;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    @Override // com.finogeeks.lib.applet.canvas._2d.gradient.CanvasGradient
    public Shader c() {
        Pair pair;
        Bitmap bitmap;
        String str = this.c;
        int iHashCode = str.hashCode();
        if (iHashCode == -934531685) {
            if (str.equals("repeat")) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                pair = new Pair(tileMode, tileMode);
                Shader.TileMode tileMode2 = (Shader.TileMode) pair.component1();
                Shader.TileMode tileMode3 = (Shader.TileMode) pair.component2();
                bitmap = this.b.getBitmap();
                if (bitmap == null) {
                    Intrinsics.throwNpe();
                }
                return new BitmapShader(bitmap, tileMode2, tileMode3);
            }
            throw new IllegalArgumentException("Unsupported repetition=" + this.c);
        }
        if (iHashCode == -724648153) {
            if (str.equals("no-repeat")) {
                Shader.TileMode tileMode4 = Shader.TileMode.CLAMP;
                pair = new Pair(tileMode4, tileMode4);
                Shader.TileMode tileMode5 = (Shader.TileMode) pair.component1();
                Shader.TileMode tileMode6 = (Shader.TileMode) pair.component2();
                bitmap = this.b.getBitmap();
                if (bitmap == null) {
                    Intrinsics.throwNpe();
                }
                return new BitmapShader(bitmap, tileMode5, tileMode6);
            }
            throw new IllegalArgumentException("Unsupported repetition=" + this.c);
        }
        if (iHashCode == -436782906) {
            if (str.equals("repeat-x")) {
                pair = new Pair(Shader.TileMode.REPEAT, Shader.TileMode.CLAMP);
                Shader.TileMode tileMode7 = (Shader.TileMode) pair.component1();
                Shader.TileMode tileMode8 = (Shader.TileMode) pair.component2();
                bitmap = this.b.getBitmap();
                if (bitmap == null) {
                    Intrinsics.throwNpe();
                }
                return new BitmapShader(bitmap, tileMode7, tileMode8);
            }
            throw new IllegalArgumentException("Unsupported repetition=" + this.c);
        }
        if (iHashCode == -436782905 && str.equals("repeat-y")) {
            pair = new Pair(Shader.TileMode.CLAMP, Shader.TileMode.REPEAT);
            Shader.TileMode tileMode9 = (Shader.TileMode) pair.component1();
            Shader.TileMode tileMode10 = (Shader.TileMode) pair.component2();
            bitmap = this.b.getBitmap();
            if (bitmap == null) {
                Intrinsics.throwNpe();
            }
            return new BitmapShader(bitmap, tileMode9, tileMode10);
        }
        throw new IllegalArgumentException("Unsupported repetition=" + this.c);
    }
}
