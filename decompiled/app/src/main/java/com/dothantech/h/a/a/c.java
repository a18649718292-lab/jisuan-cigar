package com.dothantech.h.a.a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ReedSolomonEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private final a a;
    private final List<b> b;

    public c(a aVar) {
        this.a = aVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new b(aVar, new int[]{1}));
    }

    private b a(int i) {
        if (i >= this.b.size()) {
            List<b> list = this.b;
            b bVarA = list.get(list.size() - 1);
            for (int size = this.b.size(); size <= i; size++) {
                a aVar = this.a;
                bVarA = bVarA.a(new b(aVar, new int[]{1, aVar.a((size - 1) + aVar.b())}));
                this.b.add(bVarA);
            }
        }
        return this.b.get(i);
    }

    public final void a(int[] iArr, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        b bVarA = a(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrA = new b(this.a, iArr2).a(i, 1).b(bVarA)[1].a();
        int length2 = i - iArrA.length;
        for (int i2 = 0; i2 < length2; i2++) {
            iArr[length + i2] = 0;
        }
        System.arraycopy(iArrA, 0, iArr, length + length2, iArrA.length);
    }
}
