package com.dothantech.common;

import java.util.Comparator;

/* JADX INFO: compiled from: DzString.java */
/* JADX INFO: loaded from: classes.dex */
final class af implements Comparator<String> {
    af() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(String str, String str2) {
        return ab.c(str2, str);
    }
}
