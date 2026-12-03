package com.dothantech.common;

import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: compiled from: DzArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class e<E> extends ArrayList<E> {
    @Override // java.util.ArrayList, java.util.List
    public final void sort(Comparator<? super E> comparator) {
        int i;
        for (int i2 = 1; i2 < size(); i2++) {
            E e = get(i2);
            int i3 = i2 - 1;
            int i4 = 0;
            while (true) {
                if (i4 > i3) {
                    i = (-i4) - 1;
                    break;
                }
                i = ((i3 - i4) / 2) + i4;
                int iCompare = comparator.compare(get(i), e);
                if (iCompare == 0) {
                    break;
                } else if (iCompare > 0) {
                    i3 = i - 1;
                } else {
                    i4 = i + 1;
                }
            }
            int i5 = i >= 0 ? i + 1 : (-i) - 1;
            if (i5 < i2) {
                remove(i2);
                add(i5, e);
            }
        }
    }
}
