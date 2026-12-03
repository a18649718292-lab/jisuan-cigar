package com.dothantech.common;

import java.util.Comparator;

/* JADX INFO: compiled from: DzFile.java */
/* JADX INFO: loaded from: classes.dex */
final class t implements Comparator<String> {
    t() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(String str, String str2) {
        String str3 = str;
        String str4 = str2;
        if (ab.a((CharSequence) str3)) {
            return ab.a((CharSequence) str4) ? 0 : -1;
        }
        if (ab.a((CharSequence) str4)) {
            return 1;
        }
        r.a aVar = new r.a(str3);
        r.a aVar2 = new r.a(str4);
        int iCompareToIgnoreCase = aVar.a.compareToIgnoreCase(aVar2.a);
        if (iCompareToIgnoreCase != 0) {
            return iCompareToIgnoreCase;
        }
        if (aVar.b > aVar2.b) {
            return 1;
        }
        if (aVar.b < aVar2.b) {
            return -1;
        }
        int iCompareToIgnoreCase2 = aVar.c.compareToIgnoreCase(aVar2.c);
        return iCompareToIgnoreCase2 != 0 ? iCompareToIgnoreCase2 : str3.compareToIgnoreCase(str4);
    }
}
