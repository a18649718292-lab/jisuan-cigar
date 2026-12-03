package com.finogeeks.lib.applet.camera.h;

import android.graphics.Bitmap;
import android.media.Image;
import java.nio.ByteBuffer;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Image.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final void a(Image filterData, byte[] result, byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(filterData, "$this$filterData");
        Intrinsics.checkParameterIsNotNull(result, "result");
        a(filterData);
        if (result.length != filterData.getWidth() * filterData.getHeight() * 4) {
            throw new IllegalArgumentException("result.size < width * height * 4");
        }
        int width = filterData.getWidth();
        int height = filterData.getHeight();
        Image.Plane plane = filterData.getPlanes()[0];
        Intrinsics.checkExpressionValueIsNotNull(plane, "plane");
        ByteBuffer buffer = plane.getBuffer();
        Image.Plane plane2 = filterData.getPlanes()[0];
        Intrinsics.checkExpressionValueIsNotNull(plane2, "planes[0]");
        int pixelStride = plane2.getPixelStride();
        Image.Plane plane3 = filterData.getPlanes()[0];
        Intrinsics.checkExpressionValueIsNotNull(plane3, "planes[0]");
        int rowStride = plane3.getRowStride() - (pixelStride * width);
        if (bArr == null) {
            bArr = new byte[buffer.limit()];
        } else if (bArr.length < buffer.limit()) {
            throw new IllegalArgumentException("cache.size < buffer.limit");
        }
        buffer.get(bArr);
        int i = 0;
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int i4 = ((i2 * width) + i3) * 4;
                result[i4] = bArr[i];
                result[i4 + 1] = bArr[i + 1];
                result[i4 + 2] = bArr[i + 2];
                result[i4 + 3] = bArr[i + 3];
                i += pixelStride;
            }
            i += rowStride;
        }
    }

    public static final Bitmap b(Image toBitmap) {
        Intrinsics.checkParameterIsNotNull(toBitmap, "$this$toBitmap");
        a(toBitmap);
        Image.Plane plane = toBitmap.getPlanes()[0];
        Intrinsics.checkExpressionValueIsNotNull(plane, "plane");
        ByteBuffer buffer = plane.getBuffer();
        Image.Plane plane2 = toBitmap.getPlanes()[0];
        Intrinsics.checkExpressionValueIsNotNull(plane2, "planes[0]");
        int pixelStride = plane2.getPixelStride();
        Image.Plane plane3 = toBitmap.getPlanes()[0];
        Intrinsics.checkExpressionValueIsNotNull(plane3, "planes[0]");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(toBitmap.getWidth() + ((int) ((plane3.getRowStride() - (toBitmap.getWidth() * pixelStride)) / pixelStride)), toBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
        Bitmap result = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, toBitmap.getWidth(), toBitmap.getHeight());
        bitmapCreateBitmap.recycle();
        Intrinsics.checkExpressionValueIsNotNull(result, "result");
        return result;
    }

    public static final void a(Image getArgbPixels, int[] pixels, byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(getArgbPixels, "$this$getArgbPixels");
        Intrinsics.checkParameterIsNotNull(pixels, "pixels");
        a(getArgbPixels);
        if (pixels.length == getArgbPixels.getWidth() * getArgbPixels.getHeight()) {
            int width = getArgbPixels.getWidth();
            int height = getArgbPixels.getHeight();
            Image.Plane plane = getArgbPixels.getPlanes()[0];
            Intrinsics.checkExpressionValueIsNotNull(plane, "plane");
            ByteBuffer buffer = plane.getBuffer();
            Image.Plane plane2 = getArgbPixels.getPlanes()[0];
            Intrinsics.checkExpressionValueIsNotNull(plane2, "planes[0]");
            int pixelStride = plane2.getPixelStride();
            Image.Plane plane3 = getArgbPixels.getPlanes()[0];
            Intrinsics.checkExpressionValueIsNotNull(plane3, "planes[0]");
            int rowStride = plane3.getRowStride() - (pixelStride * width);
            if (bArr != null) {
                if (bArr.length < width * height * 4) {
                    throw new IllegalArgumentException("cache.size < width * height * 4");
                }
            } else {
                bArr = new byte[buffer.limit()];
            }
            buffer.get(bArr);
            int i = 0;
            for (int i2 = 0; i2 < height; i2++) {
                for (int i3 = 0; i3 < width; i3++) {
                    pixels[(i2 * width) + i3] = ((bArr[i] & UByte.MAX_VALUE) << 16) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | (bArr[i + 2] & UByte.MAX_VALUE) | ((bArr[i + 3] & UByte.MAX_VALUE) << 24);
                    i += pixelStride;
                }
                i += rowStride;
            }
            return;
        }
        throw new IllegalArgumentException("pixels.size < width * height");
    }

    private static final void a(Image image) {
        if (image.getFormat() != 1) {
            throw new IllegalArgumentException("The image format is not PixelFormat.RGBA_8888");
        }
    }
}
