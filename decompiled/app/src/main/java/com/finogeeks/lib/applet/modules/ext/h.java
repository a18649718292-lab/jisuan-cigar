package com.finogeeks.lib.applet.modules.ext;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Boolean.kt */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final boolean a(Boolean bool) {
        return Intrinsics.areEqual((Object) bool, (Object) false);
    }

    public static final boolean b(Boolean bool) {
        return !Intrinsics.areEqual((Object) bool, (Object) false);
    }

    public static final boolean c(Boolean bool) {
        return !Intrinsics.areEqual((Object) bool, (Object) true);
    }
}
