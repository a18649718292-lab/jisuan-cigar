package com.finogeeks.lib.applet.utils;

import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MediaExt.kt */
/* JADX INFO: loaded from: classes2.dex */
final class n0 {
    private File a;

    public n0(File file) {
        this.a = file;
    }

    public final File a() {
        return this.a;
    }

    public /* synthetic */ n0(File file, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : file);
    }

    public final void a(File file) {
        this.a = file;
    }
}
