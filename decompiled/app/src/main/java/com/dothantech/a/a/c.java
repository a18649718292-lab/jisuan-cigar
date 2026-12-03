package com.dothantech.a.a;

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: BaseEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    private static Map<com.dothantech.h.c, Object> b = new HashMap();
    protected final Map<com.dothantech.h.c, Object> a;

    public abstract e a(String str, int i, int i2);

    protected abstract String a(String str);

    /* JADX INFO: compiled from: BaseEncoder.java */
    public static class a {
        public final String a;
        public final boolean b;
        public final boolean c;
        private com.dothantech.h.a d;
        private boolean e;
        private boolean f;

        public a(com.dothantech.h.a aVar, String str) {
            this(aVar, str, false, false, false, false);
        }

        public a(com.dothantech.h.a aVar, String str, boolean z, boolean z2, boolean z3) {
            this(aVar, str, false, false, z2, z3);
        }

        public a(com.dothantech.h.a aVar, String str, boolean z, boolean z2, boolean z3, boolean z4) {
            this.d = aVar;
            this.a = str;
            this.e = z;
            this.f = z2;
            this.b = z3;
            this.c = z4;
        }

        public a(a aVar, com.dothantech.h.a aVar2) {
            this(aVar2, aVar.a, aVar.e, aVar.f, aVar.b, aVar.c);
        }

        public a(a aVar, boolean z) {
            this(aVar.d, aVar.a, aVar.e, true, aVar.b, aVar.c);
        }

        public a(a aVar, String str, boolean z) {
            this(aVar.d, str, aVar.e, true, aVar.b, aVar.c);
        }

        public a(a aVar, String str, boolean z, boolean z2) {
            this(aVar.d, str, z, false, aVar.b, aVar.c);
        }
    }

    protected c(Map<com.dothantech.h.c, Object> map) {
        this.a = map == null ? b : map;
    }

    protected Map<com.dothantech.h.c, Object> b(String str) {
        if (!this.a.containsKey(com.dothantech.h.c.CHARACTER_SET)) {
            String strA = a(str);
            if (TextUtils.isEmpty(strA) || !Pattern.compile("[Ā-\uffff]").matcher(strA).find()) {
                this.a.put(com.dothantech.h.c.CHARACTER_SET, "ISO-8859-1");
            } else {
                this.a.put(com.dothantech.h.c.CHARACTER_SET, "UTF-8");
            }
        }
        return this.a;
    }

    public static Bitmap a(com.dothantech.h.a.b bVar) {
        int iB = bVar.b();
        int iC = bVar.c();
        int[] iArr = new int[iB * iC];
        for (int i = 0; i < iC; i++) {
            int i2 = i * iB;
            for (int i3 = 0; i3 < iB; i3++) {
                iArr[i2 + i3] = bVar.a(i3, i) ? -16777216 : -1;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, iC, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, iB, 0, 0, iB, iC);
        return bitmapCreateBitmap;
    }
}
