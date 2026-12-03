package com.dothantech.h.b.a;

import androidx.core.view.InputDeviceCompat;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: compiled from: Base256Encoder.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements f {
    b() {
    }

    @Override // com.dothantech.h.b.a.f
    public final void a(g gVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (gVar.g()) {
            sb.append(gVar.b());
            gVar.a++;
            if (a.a(gVar.a(), gVar.a, 5) != 5) {
                gVar.b(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int iD = gVar.d() + length + 1;
        gVar.c(iD);
        boolean z = gVar.i().f() - iD > 0;
        if (gVar.g() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else if (length <= 1555) {
                sb.setCharAt(0, (char) ((length / ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) + 249));
                sb.insert(1, (char) (length % ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
            } else {
                throw new IllegalStateException("Message length not in valid ranges: " + length);
            }
        }
        int length2 = sb.length();
        for (int i = 0; i < length2; i++) {
            int iCharAt = sb.charAt(i) + (((gVar.d() + 1) * 149) % 255) + 1;
            if (iCharAt > 255) {
                iCharAt += InputDeviceCompat.SOURCE_ANY;
            }
            gVar.a((char) iCharAt);
        }
    }
}
