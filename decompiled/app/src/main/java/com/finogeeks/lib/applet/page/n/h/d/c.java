package com.finogeeks.lib.applet.page.n.h.d;

import com.finogeeks.lib.applet.externallib.wheel.WheelView;
import com.finogeeks.lib.applet.page.n.h.model.RegionModel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RegionLevelListener.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c implements com.finogeeks.lib.applet.externallib.picker.b.c {
    @Override // com.finogeeks.lib.applet.externallib.picker.b.c
    public List<Object> a(WheelView linkage1Wv) {
        List<RegionModel.a> listC;
        Intrinsics.checkParameterIsNotNull(linkage1Wv, "linkage1Wv");
        RegionModel regionModel = (RegionModel) linkage1Wv.getSelectedItem();
        return (regionModel == null || (listC = regionModel.c()) == null) ? CollectionsKt.emptyList() : listC;
    }

    @Override // com.finogeeks.lib.applet.externallib.picker.b.c
    public List<Object> a(WheelView linkage1Wv, WheelView linkage2Wv) {
        List<RegionModel.a.C0109a> listB;
        Intrinsics.checkParameterIsNotNull(linkage1Wv, "linkage1Wv");
        Intrinsics.checkParameterIsNotNull(linkage2Wv, "linkage2Wv");
        RegionModel.a aVar = (RegionModel.a) linkage2Wv.getSelectedItem();
        return (aVar == null || (listB = aVar.b()) == null) ? CollectionsKt.emptyList() : listB;
    }
}
