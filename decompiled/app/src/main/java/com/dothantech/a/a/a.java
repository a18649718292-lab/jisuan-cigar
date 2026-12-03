package com.dothantech.a.a;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.dothantech.h.c.h;
import com.dothantech.h.c.i;
import com.dothantech.h.c.j;
import com.dothantech.h.c.k;
import com.dothantech.h.c.l;
import com.dothantech.h.c.m;
import java.util.Map;

/* JADX INFO: compiled from: BarcodeEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {
    private com.dothantech.h.a b;

    public a() {
        this(null, null);
    }

    public a(com.dothantech.h.a aVar, Map<com.dothantech.h.c, Object> map) {
        super(map);
        this.b = aVar == null ? com.dothantech.h.a.CODE_128 : aVar;
    }

    @Override // com.dothantech.a.a.c
    protected final String a(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static Bitmap a(com.dothantech.h.a.b bVar, int i, int i2, int i3) {
        int iB = bVar.b();
        int[] iArr = new int[iB];
        for (int i4 = 0; i4 < iB; i4++) {
            iArr[i4] = bVar.a(i4, 0) ? -16777216 : -1;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, 1, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, iB, 0, 0, iB, 1);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: com.dothantech.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BarcodeEncoder.java */
    public static class C0005a {
        public final int a;
        public final int b;

        public static int a(char c) {
            if (c >= 'A' && c <= 'Z') {
                return c - 'A';
            }
            if (c >= 'a' && c <= 'z') {
                return c - 'G';
            }
            if (c >= '0' && c <= '9') {
                return c + 4;
            }
            if (c == '-') {
                return 62;
            }
            if (c != '.') {
                return c != '_' ? -1 : 63;
            }
            return 64;
        }

        public static int a(int i, int i2, boolean z) {
            return z ? i | 4096 : i & (-4097);
        }

        public C0005a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public static Message a(Message message) {
            if (message == null) {
                return null;
            }
            Bundle bundlePeekData = message.peekData();
            message.setData(null);
            Message messageObtain = Message.obtain(message);
            message.setData(bundlePeekData);
            if (messageObtain == null) {
                return null;
            }
            messageObtain.setData(bundlePeekData);
            return messageObtain;
        }
    }

    private k a() {
        k dVar;
        switch (b.a[this.b.ordinal()]) {
            case 2:
                dVar = new com.dothantech.h.c.d();
                break;
            case 3:
                dVar = new j();
                break;
            case 4:
                dVar = new h();
                break;
            case 5:
                dVar = new i();
                break;
            case 6:
                dVar = new l();
                break;
            case 7:
                dVar = new m.a();
                break;
            case 8:
                dVar = new h.a();
                break;
            case 9:
                dVar = new com.dothantech.h.c.a();
                break;
            case 10:
                dVar = new com.dothantech.h.c.d.a();
                break;
            case 11:
                dVar = new com.dothantech.h.c.d.b();
                break;
            case 12:
                dVar = new j.b();
                break;
            case 13:
                dVar = new j.a();
                break;
            case 14:
                dVar = new j.d();
                break;
            case 15:
                dVar = new j.c();
                break;
            default:
                dVar = new com.dothantech.h.c.b();
                break;
        }
        dVar.c = this.a;
        return dVar;
    }

    @Override // com.dothantech.a.a.c
    public final e a(String str, int i, int i2) {
        boolean[] zArrA;
        c.a aVarB = a().b(a(str));
        String str2 = aVarB.a;
        try {
            try {
                zArrA = a().a(str2);
            } catch (Throwable th) {
                th.printStackTrace();
                zArrA = null;
            }
        } catch (Throwable unused) {
            zArrA = new com.dothantech.h.c.b().a(str2);
        }
        if (zArrA == null) {
            return new e(aVarB, 0, 0, 0, 0, null);
        }
        try {
            int length = zArrA.length;
            com.dothantech.h.a.b bVar = new com.dothantech.h.a.b(length, 1);
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                if (zArrA[i3]) {
                    bVar.a(i4, 0, 1, 1);
                }
                i3++;
                i4++;
            }
            return new e(aVarB, 0, 0, length, 1, bVar);
        } catch (Exception e) {
            e.printStackTrace();
            return new e(aVarB, 0, 0, 0, 0, null);
        }
    }

    public static Bitmap a(com.dothantech.h.a.b bVar, int i, int i2, int i3, Iterable<C0005a> iterable) {
        int iB = bVar.b();
        int[] iArr = new int[iB];
        for (int i4 = 0; i4 < iB; i4++) {
            iArr[i4] = 0;
        }
        if (iterable != null) {
            for (C0005a c0005a : iterable) {
                int i5 = c0005a.a + c0005a.b;
                while (true) {
                    i5--;
                    if (i5 >= c0005a.a) {
                        iArr[i5] = bVar.a(i5, 0) ? -16777216 : -1;
                    }
                }
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, 1, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, iB, 0, 0, iB, 1);
        return bitmapCreateBitmap;
    }
}
