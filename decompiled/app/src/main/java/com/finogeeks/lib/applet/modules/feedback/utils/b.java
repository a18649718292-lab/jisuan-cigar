package com.finogeeks.lib.applet.modules.feedback.utils;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageChooseFile.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private final File a;
    private final boolean b;

    public b(File file, boolean z) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        this.a = file;
        this.b = z;
    }

    public final File a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.a, bVar.a) && this.b == bVar.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        File file = this.a;
        int iHashCode = (file != null ? file.hashCode() : 0) * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "ImageChooseFile(file=" + this.a + ", isOver=" + this.b + ")";
    }
}
