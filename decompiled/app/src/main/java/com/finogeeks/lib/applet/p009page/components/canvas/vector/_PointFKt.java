package com.finogeeks.lib.applet.p009page.components.canvas.vector;

import android.graphics.PointF;
import com.umeng.analytics.pro.bt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: _PointF.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0004"}, d2 = {"lengthTo", "", "Landroid/graphics/PointF;", bt.av, "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class _PointFKt {
    public static final float lengthTo(PointF lengthTo, PointF p) {
        Intrinsics.checkParameterIsNotNull(lengthTo, "$this$lengthTo");
        Intrinsics.checkParameterIsNotNull(p, "p");
        return (float) Math.sqrt(Math.pow(lengthTo.x - p.x, 2.0d) + Math.pow(lengthTo.y - p.y, 2.0d));
    }
}
