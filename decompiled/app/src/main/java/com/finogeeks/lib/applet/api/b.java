package com.finogeeks.lib.applet.api;

import com.finogeeks.lib.applet.interfaces.IApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiUtils.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b a = new b();

    private b() {
    }

    public final List<IApi> a(Map<String, ? extends IApi> apiMap) {
        Intrinsics.checkParameterIsNotNull(apiMap, "apiMap");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ? extends IApi>> it = apiMap.entrySet().iterator();
        while (it.hasNext()) {
            IApi value = it.next().getValue();
            if (value != null && !arrayList.contains(value)) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }
}
