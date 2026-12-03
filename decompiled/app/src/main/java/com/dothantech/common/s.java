package com.dothantech.common;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: DzFile.java */
/* JADX INFO: loaded from: classes.dex */
final class s implements Comparator<File> {
    s() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(File file, File file2) {
        File file3 = file;
        File file4 = file2;
        if (file3 == null) {
            return file4 == null ? 0 : -1;
        }
        if (file4 == null) {
            return 1;
        }
        return r.a.compare(file3.getAbsolutePath(), file4.getAbsolutePath());
    }
}
