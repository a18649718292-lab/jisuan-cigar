package com.finogeeks.lib.applet.page.n.h.d;

import com.finogeeks.lib.applet.externallib.picker.b.c;
import com.finogeeks.lib.applet.externallib.wheel.WheelView;
import com.finogeeks.lib.applet.page.n.h.model.a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickerTripleLevelListener.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c {
    @Override // com.finogeeks.lib.applet.externallib.picker.b.c
    public List<Object> a(WheelView linkage1Wv) {
        List<a> listB;
        Intrinsics.checkParameterIsNotNull(linkage1Wv, "linkage1Wv");
        a aVar = (a) linkage1Wv.getSelectedItem();
        return (aVar == null || (listB = aVar.b()) == null) ? CollectionsKt.emptyList() : listB;
    }

    @Override // com.finogeeks.lib.applet.externallib.picker.b.c
    public List<Object> a(WheelView linkage1Wv, WheelView linkage2Wv) {
        List<a> listB;
        Intrinsics.checkParameterIsNotNull(linkage1Wv, "linkage1Wv");
        Intrinsics.checkParameterIsNotNull(linkage2Wv, "linkage2Wv");
        a aVar = (a) linkage2Wv.getSelectedItem();
        return (aVar == null || (listB = aVar.b()) == null) ? CollectionsKt.emptyList() : listB;
    }
}
