package com.finogeeks.lib.applet.page.n.h.d;

import com.finogeeks.lib.applet.externallib.wheel.WheelView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickerDoubleLevelListener.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a implements com.finogeeks.lib.applet.externallib.picker.b.a {
    @Override // com.finogeeks.lib.applet.externallib.picker.b.a
    public List<Object> a(WheelView linkage1Wv) {
        List<com.finogeeks.lib.applet.page.n.h.model.a> listB;
        Intrinsics.checkParameterIsNotNull(linkage1Wv, "linkage1Wv");
        com.finogeeks.lib.applet.page.n.h.model.a aVar = (com.finogeeks.lib.applet.page.n.h.model.a) linkage1Wv.getSelectedItem();
        return (aVar == null || (listB = aVar.b()) == null) ? CollectionsKt.emptyList() : listB;
    }
}
