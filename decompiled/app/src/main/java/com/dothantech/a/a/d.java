package com.dothantech.a.a;

import android.text.TextUtils;
import com.dothantech.common.q;
import java.util.Map;

/* JADX INFO: compiled from: DataMatrixEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends c {
    private int b;

    public d() {
        this(null);
    }

    private d(Map<com.dothantech.h.c, Object> map) {
        super(null);
        if (this.a.containsKey(com.dothantech.h.c.MARGIN)) {
            this.b = ((Integer) this.a.get(com.dothantech.h.c.MARGIN)).intValue();
            this.a.remove(com.dothantech.h.c.MARGIN);
        } else {
            this.b = 0;
        }
    }

    @Override // com.dothantech.a.a.c
    protected final String a(String str) {
        return TextUtils.isEmpty(str) ? " " : str;
    }

    @Override // com.dothantech.a.a.c
    public final e a(String str, int i, int i2) {
        c.a aVar = new c.a(com.dothantech.h.a.DATA_MATRIX, a(str));
        String str2 = aVar.a;
        try {
            new q();
            com.dothantech.h.a.b bVarA = q.a(str2, com.dothantech.h.a.DATA_MATRIX, 0, 0, b(str2));
            int iB = bVarA.b();
            int iC = bVarA.c();
            int i3 = this.b;
            return new e(aVar, 0, 0, iB + (i3 << 1), iC + (i3 << 1), bVarA);
        } catch (Exception e) {
            e.printStackTrace();
            return new e(aVar, 0, 0, 0, 0, null);
        }
    }
}
