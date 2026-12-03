package com.finogeeks.lib.applet.page.n.h.b;

import com.finogeeks.lib.applet.externallib.wheel.c.a;
import com.finogeeks.lib.applet.page.n.h.model.RegionModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickerRegionFormatter.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c extends a<Object> {
    public c() {
        super(null, 1, null);
    }

    @Override // com.finogeeks.lib.applet.externallib.wheel.c.a
    protected Object b(Object item) {
        Intrinsics.checkParameterIsNotNull(item, "item");
        if (item instanceof RegionModel) {
            return ((RegionModel) item).getA();
        }
        if (item instanceof RegionModel.a) {
            return ((RegionModel.a) item).getA();
        }
        return item instanceof RegionModel.a.C0109a ? ((RegionModel.a.C0109a) item).c() : "";
    }
}
