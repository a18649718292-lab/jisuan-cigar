package com.finogeeks.lib.applet.page.n.h.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickerLevelModel.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final String a;
    private final List<a> b;
    private int c;
    private int d;

    public a(String name, List<a> subLevelList, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(subLevelList, "subLevelList");
        this.a = name;
        this.b = subLevelList;
        this.c = i;
        this.d = i2;
    }

    public final String a() {
        return this.a;
    }

    public final List<a> b() {
        return this.b;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.c;
    }

    public /* synthetic */ a(String str, List list, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? new ArrayList() : list, (i3 & 4) != 0 ? -1 : i, (i3 & 8) != 0 ? -1 : i2);
    }

    public final void a(int i) {
        this.d = i;
    }

    public final void b(int i) {
        this.c = i;
    }
}
