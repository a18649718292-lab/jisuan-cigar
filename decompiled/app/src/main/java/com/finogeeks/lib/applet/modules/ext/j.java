package com.finogeeks.lib.applet.modules.ext;

import android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Collection.kt */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final <T> void a(Collection<? extends T> copyForEach, Function1<? super T, Unit> onEach) {
        Intrinsics.checkParameterIsNotNull(copyForEach, "$this$copyForEach");
        Intrinsics.checkParameterIsNotNull(onEach, "onEach");
        ArrayList arrayList = new ArrayList(copyForEach);
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            onEach.invoke(it.next());
        }
        arrayList.clear();
    }

    public static final <T> void a(Collection<? extends T> copyForEachSafety, Function1<? super T, Unit> onEach, Function1<? super T, Unit> onError) {
        Intrinsics.checkParameterIsNotNull(copyForEachSafety, "$this$copyForEachSafety");
        Intrinsics.checkParameterIsNotNull(onEach, "onEach");
        Intrinsics.checkParameterIsNotNull(onError, "onError");
        ArrayList<R.color> arrayList = new ArrayList(copyForEachSafety);
        for (R.color colorVar : arrayList) {
            try {
                onEach.invoke(colorVar);
            } catch (Throwable th) {
                th.printStackTrace();
                onError.invoke(colorVar);
            }
        }
        arrayList.clear();
    }
}
