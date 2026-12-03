package com.dothantech.common;

import java.util.Comparator;

/* JADX INFO: compiled from: DzString.java */
/* JADX INFO: loaded from: classes.dex */
final class ad implements Comparator<String> {
    ad() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(String str, String str2) {
        return ab.b(str2, str);
    }
}
