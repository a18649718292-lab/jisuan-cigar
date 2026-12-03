package com.finogeeks.lib.applet.canvas.image;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.e.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ImageData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0007\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/image/ImageData;", "Lcom/finogeeks/lib/applet/canvas/image/IWebImage;", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "data", "Ljava/nio/ByteBuffer;", "getData", "()Ljava/nio/ByteBuffer;", "data$delegate", "Lkotlin/Lazy;", "id", "", "getId", "()Ljava/lang/String;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ImageData implements IWebImage {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageData.class), "data", "getData()Ljava/nio/ByteBuffer;"))};
    private final Lazy a;
    private final Bitmap b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.e.b$a */
    /* JADX INFO: compiled from: ImageData.kt */
    static final class a extends Lambda implements Function0<ByteBuffer> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ByteBuffer invoke() {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(ImageData.this.getB().getByteCount());
            ImageData.this.getB().copyPixelsToBuffer(byteBufferAllocateDirect);
            return byteBufferAllocateDirect;
        }
    }

    public ImageData(Bitmap bitmap) {
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        this.b = bitmap;
        Intrinsics.checkExpressionValueIsNotNull(UUID.randomUUID().toString(), "UUID.randomUUID().toString()");
        this.a = LazyKt.lazy(new a());
    }

    public final ByteBuffer a() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (ByteBuffer) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.canvas.image.IWebImage
    /* JADX INFO: renamed from: getBitmap, reason: from getter */
    public Bitmap getB() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.canvas.image.IWebImage
    public int getHeight() {
        return IWebImage.a.a(this);
    }

    @Override // com.finogeeks.lib.applet.canvas.image.IWebImage
    public int getWidth() {
        return IWebImage.a.b(this);
    }
}
