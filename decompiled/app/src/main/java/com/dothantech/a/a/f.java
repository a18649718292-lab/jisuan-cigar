package com.dothantech.a.a;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: QRCodeEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends c {
    private com.dothantech.h.d.a.a b;
    private int c;

    public f() {
        this(null, -1, 0);
    }

    private f(com.dothantech.h.d.a.a aVar, int i, int i2) {
        this(null, null);
    }

    public f(Map<com.dothantech.h.c, Object> map) {
        this(null, map);
    }

    private f(com.dothantech.h.d.a.a aVar, Map<com.dothantech.h.c, Object> map) {
        super(map);
        if (aVar == null) {
            Object obj = this.a.get(com.dothantech.h.c.ERROR_CORRECTION);
            if (obj instanceof com.dothantech.h.d.a.a) {
                aVar = (com.dothantech.h.d.a.a) obj;
            } else if (obj instanceof Integer) {
                aVar = com.dothantech.h.d.a.a.values()[((Integer) obj).intValue()];
            }
        }
        this.b = aVar == null ? com.dothantech.h.d.a.a.L : aVar;
        if (this.a.containsKey(com.dothantech.h.c.MARGIN)) {
            this.c = ((Integer) this.a.get(com.dothantech.h.c.MARGIN)).intValue();
            this.a.remove(com.dothantech.h.c.MARGIN);
        } else {
            this.c = 0;
        }
    }

    @Override // com.dothantech.a.a.c
    protected final String a(String str) {
        return TextUtils.isEmpty(str) ? " " : str;
    }

    @Override // com.dothantech.a.a.c
    protected final Map<com.dothantech.h.c, Object> b(String str) {
        super.b(str);
        if (!this.a.containsKey(com.dothantech.h.c.ENCODING_SEGMENT)) {
            this.a.put(com.dothantech.h.c.ENCODING_SEGMENT, Boolean.TRUE);
        }
        return this.a;
    }

    @Override // com.dothantech.a.a.c
    public final e a(String str, int i, int i2) {
        c.a aVar = new c.a(com.dothantech.h.a.QR_CODE, a(str));
        String str2 = aVar.a;
        try {
            com.dothantech.c.a aVarA = com.dothantech.h.d.b.b.a(str2, this.b, (Map<com.dothantech.h.c, ?>) b(str2)).a();
            int iE = aVarA.e();
            int iD = aVarA.d();
            int i3 = this.c;
            int i4 = iE + (i3 << 1);
            int i5 = iD + (i3 << 1);
            int iMax = Math.max(1, 0 / i5);
            int i6 = this.c;
            int i7 = i6 * iMax;
            int i8 = i6 * iMax;
            com.dothantech.h.a.b bVar = new com.dothantech.h.a.b(i4 * iMax, i5 * iMax);
            int i9 = 0;
            while (i9 < iD) {
                int i10 = i7;
                int i11 = 0;
                while (i11 < iE) {
                    if (aVarA.a(i11, i9) == 1) {
                        bVar.a(i10, i8, iMax, iMax);
                    }
                    i11++;
                    i10 += iMax;
                }
                i9++;
                i8 += iMax;
            }
            return new e(aVar, 0, 0, i4, i5, bVar);
        } catch (Exception e) {
            e.printStackTrace();
            return new e(aVar, 0, 0, 0, 0, null);
        }
    }
}
