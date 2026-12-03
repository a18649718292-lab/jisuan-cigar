package com.finogeeks.lib.applet.canvas.image;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.e.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IWebImage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/image/IWebImage;", "", "bitmap", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "height", "", "getHeight", "()I", "id", "", "getId", "()Ljava/lang/String;", "width", "getWidth", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IWebImage {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.e.a$a */
    /* JADX INFO: compiled from: IWebImage.kt */
    public static final class a {
        public static int a(IWebImage iWebImage) {
            Bitmap bitmap = iWebImage.getBitmap();
            if (bitmap != null) {
                return bitmap.getHeight();
            }
            return 0;
        }

        public static int b(IWebImage iWebImage) {
            Bitmap bitmap = iWebImage.getBitmap();
            if (bitmap != null) {
                return bitmap.getWidth();
            }
            return 0;
        }
    }

    Bitmap getBitmap();

    int getHeight();

    int getWidth();
}
