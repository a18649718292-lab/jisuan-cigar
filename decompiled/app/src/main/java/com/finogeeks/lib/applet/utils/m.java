package com.finogeeks.lib.applet.utils;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CollectionExt.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static final boolean a(Map<String, ?> containsKeyIgnoreCase, String key) {
        Intrinsics.checkParameterIsNotNull(containsKeyIgnoreCase, "$this$containsKeyIgnoreCase");
        Intrinsics.checkParameterIsNotNull(key, "key");
        Set<String> setKeySet = containsKeyIgnoreCase.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                if (StringsKt.equals((String) it.next(), key, true)) {
                    return true;
                }
            }
        }
        return false;
    }
}
