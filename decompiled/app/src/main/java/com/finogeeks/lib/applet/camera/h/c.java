package com.finogeeks.lib.applet.camera.h;

import android.hardware.Camera;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SizeUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u001a<\u0010\u0000\u001a\u00060\u0001R\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0001R\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"findBestPreviewSize", "Landroid/hardware/Camera$Size;", "Landroid/hardware/Camera;", "cameraDisplayOrientation", "", "sizes", "", "viewWidth", "viewHeight", "resolution", "", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class c {

    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class a<T> implements Comparator<T> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Camera.Size size = (Camera.Size) t;
            Camera.Size size2 = (Camera.Size) t2;
            return ComparisonsKt.compareValues(Integer.valueOf(size.width + (size.height / 10)), Integer.valueOf(size2.width + (size2.height / 10)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    public static final Camera.Size a(int i, List<? extends Camera.Size> sizes, int i2, int i3, String resolution) {
        Object next;
        Intrinsics.checkParameterIsNotNull(sizes, "sizes");
        Intrinsics.checkParameterIsNotNull(resolution, "resolution");
        double d = ((double) i2) / ((double) i3);
        boolean z = i2 > i3;
        int iHashCode = resolution.hashCode();
        if (iHashCode != 107348) {
            if (iHashCode == 3202466 && resolution.equals("high")) {
                if (z) {
                    i3 = 1080;
                } else {
                    i2 = 1080;
                }
            } else if (z) {
                i3 = 720;
            } else {
                i2 = 720;
            }
        } else if (resolution.equals("low")) {
            if (z) {
                i3 = 480;
            } else {
                i2 = 480;
            }
        } else if (z) {
            i3 = 720;
        } else {
            i2 = 720;
        }
        if (z) {
            i2 = (int) (((double) i3) * d);
        } else {
            i3 = (int) (((double) i2) / d);
        }
        List listSortedWith = CollectionsKt.sortedWith(sizes, new a());
        Iterator it = listSortedWith.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Camera.Size size = (Camera.Size) next;
            if (i != 90 && i != 270) {
                if (size.width >= i2 && size.height >= i3) {
                    break;
                }
            } else if (size.height >= i2 && size.width >= i3) {
                break;
            }
        }
        Camera.Size size2 = (Camera.Size) next;
        return size2 != null ? size2 : (Camera.Size) CollectionsKt.last(listSortedWith);
    }
}
