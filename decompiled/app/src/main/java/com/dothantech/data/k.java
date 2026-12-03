package com.dothantech.data;

import com.alibaba.fastjson.annotation.JSONField;
import com.dothantech.common.ab;
import com.dothantech.common.u;
import com.huawei.hms.network.ai.o0;
import com.huawei.hms.network.ai.z;
import com.umeng.analytics.pro.dn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;

/* JADX INFO: compiled from: PrinterManuInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    private static Map<String, String> e;

    @JSONField
    private int a;

    @JSONField
    private String b;

    @JSONField
    private List<a> c;

    @JSONField
    private int d;

    /* JADX INFO: compiled from: PrinterManuInfo.java */
    public static class a {

        @JSONField
        public int A;

        @JSONField
        public int B;

        @JSONField
        public int C;

        @JSONField
        public int D;

        @JSONField
        public int a;

        @JSONField
        public int b;

        @JSONField
        public int c;

        @JSONField
        public int d;

        @JSONField
        public int e;

        @JSONField
        public int f;

        @JSONField
        public int g;

        @JSONField
        public int h;

        @JSONField
        public int i;

        @JSONField
        public double j;

        @JSONField
        public int k;

        @JSONField
        public String l;

        @JSONField
        public int m;

        @JSONField
        public String n;

        @JSONField
        public int o;

        @JSONField
        public int p;

        @JSONField
        public int q;

        @JSONField
        public int r;

        @JSONField
        public int s;

        @JSONField
        public int t;

        @JSONField
        public double u;

        @JSONField
        public double v;

        @JSONField
        public int w;

        @JSONField
        public double x;

        @JSONField
        public int y;

        @JSONField
        public int z;
    }

    static {
        HashMap map = new HashMap();
        e = map;
        map.put("R1", "DT20/DT60/DT61");
        e.put("R2", "DT7330");
        e.put("R3", "DT6250");
        e.put("R4", "DT9600");
        e.put("U1", "DT210/iT-3100");
        e.put("U2", "DT5150/DT5153");
        e.put("U3", "DT-320");
        e.put("U4", "DT5200");
        e.put("U5", "DT5250");
        e.put("U6", "DT5330");
        e.put("U7", "DT5670");
        e.put("U8", "DT5153");
        e.put("U9", "T0");
        e.put("UA", "T1");
        e.put("P0", "P0");
        e.put("P1", "P1");
        e.put("P2", "DP100/YLF");
        e.put("P4", "DP40/DP43/DP45");
        e.put("P8", "DP9210");
    }

    public final boolean a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return false;
        }
        int i = 15;
        int i2 = 1;
        if (bArr.length > 1) {
            byte b = bArr[1];
            this.a = b & 224;
            this.d = b & dn.m;
        }
        char c = 2;
        if (bArr.length > 3) {
            this.b = ab.a(new byte[]{bArr[2], bArr[3]});
        }
        boolean z = bArr.length > 6 && bArr[6] == 18;
        int i3 = 7;
        if (bArr.length <= 7) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        while (i3 < bArr.length) {
            int i4 = bArr[i3] + i3 + i2;
            byte[] bArrB = com.dothantech.common.f.b(bArr, i3, i4);
            a aVar = new a();
            aVar.a = bArrB[i2] & UByte.MAX_VALUE;
            int i5 = bArrB[c] & UByte.MAX_VALUE;
            if (i5 != 0) {
                return false;
            }
            aVar.b = i5;
            aVar.c = bArrB[3] & UByte.MAX_VALUE;
            aVar.d = bArrB[4] & UByte.MAX_VALUE;
            byte b2 = bArrB[6];
            aVar.e = b2 & 31;
            aVar.f = (b2 & 224) >> 5;
            aVar.g = u.a(com.dothantech.common.f.b(bArrB, 8, 12), z);
            aVar.h = u.a(com.dothantech.common.f.b(bArrB, 12, 14), z);
            aVar.i = bArrB[14] & UByte.MAX_VALUE;
            int i6 = bArrB[i] & UByte.MAX_VALUE;
            if (i6 <= 200) {
                aVar.j = ((double) i6) * 0.5d;
            } else {
                aVar.j = (((double) (i6 + o0.f)) * 10.0d) + 100.0d;
            }
            aVar.k = u.a(com.dothantech.common.f.b(bArrB, 16, 20), z);
            aVar.l = ab.a(com.dothantech.common.f.b(bArrB, 20, 22));
            aVar.m = bArrB[22] & UByte.MAX_VALUE;
            if (bArrB.length >= 64) {
                aVar.n = ab.a(com.dothantech.common.f.b(bArrB, 24, 44));
                int iA = u.a(com.dothantech.common.f.b(bArrB, 44, 46), z);
                aVar.o = (iA & 61440) >> 12;
                aVar.p = (iA & 2032) >> 4;
                aVar.q = iA & i;
                aVar.r = u.a(com.dothantech.common.f.b(bArrB, 46, 48), z);
                aVar.s = u.a(com.dothantech.common.f.b(bArrB, 48, 50), z);
                int iA2 = u.a(com.dothantech.common.f.b(bArrB, 50, 52), z);
                if (iA2 == 65535) {
                    iA2 = -1;
                }
                aVar.t = iA2;
                aVar.u = ((double) u.a(com.dothantech.common.f.b(bArrB, 52, 54), z)) * 0.1d;
                aVar.v = ((double) u.a(com.dothantech.common.f.b(bArrB, 54, 56), z)) * 0.1d;
                byte b3 = bArrB[56];
                aVar.w = b3 & 7;
                aVar.x = ((double) ((b3 & 248) >> 3)) + ((b3 & ByteCompanionObject.MIN_VALUE) == 0 ? 0.0d : 0.5d);
                aVar.y = bArrB[58] & UByte.MAX_VALUE;
                byte b4 = bArrB[59];
                int i7 = b4 & UByte.MAX_VALUE;
                if (i7 == 0 || i7 == 255) {
                    aVar.A = 0;
                    aVar.z = 0;
                } else {
                    aVar.z = (b4 & 240) >> 4;
                    aVar.A = bArrB[59] & 240;
                }
                aVar.B = bArrB[60] & UByte.MAX_VALUE;
                byte b5 = bArrB[62];
                aVar.C = (b5 & 192) >> 6;
                int i8 = b5 & Utf8.REPLACEMENT_BYTE;
                if (i8 >= 0 && i8 <= 50) {
                    aVar.D = i8 * 3;
                } else {
                    aVar.D = ((i8 - 50) * 10) + z.t;
                }
            }
            arrayList.add(aVar);
            i3 = i4;
            i = 15;
            i2 = 1;
            c = 2;
        }
        this.c = arrayList;
        return true;
    }

    public final String toString() {
        String str = (("consumableVersion : " + this.a) + "\n product : " + this.b) + "\n consumableType : " + this.d;
        List<a> list = this.c;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.c.size(); i++) {
                a aVar = this.c.get(i);
                str = (((((((((((((((((((((((((((((((str + "\n     consumable" + i + "{") + "\n     busyFlag : " + aVar.a) + "\n     readResult : " + aVar.b) + "\n     chipType : " + aVar.c) + "\n     mark : " + aVar.d) + "\n     ribbonColor : " + aVar.e) + "\n     consumableType : " + aVar.f) + "\n     serialNo : " + aVar.g) + "\n     customer : " + aVar.h) + "\n     subType : " + aVar.i) + "\n     totalLength : " + aVar.j) + "\n     leftLength : " + aVar.k) + "\n     product : " + aVar.l) + "\n     size : " + aVar.m) + "\n     templateID : " + aVar.n) + "\n     caizhiType : " + aVar.o) + "\n     trade : " + aVar.p) + "\n     subTrade : " + aVar.q) + "\n     addInfo : " + aVar.r) + "\n     totalPages : " + aVar.s) + "\n     leftPages : " + aVar.t) + "\n     pageWidth : " + aVar.u) + "\n     pageHeight : " + aVar.v) + "\n     gapType : " + aVar.w) + "\n     gapLength : " + aVar.x) + "\n     darkAdjust : " + aVar.y) + "\n     maxDarkness : " + aVar.z) + "\n     minDarkness : " + aVar.A) + "\n     rfidParams : " + aVar.B) + "\n     rfidCenterDiffType : " + aVar.C) + "\n     rfidCenterDiffValue : " + aVar.D) + "\n }";
            }
        }
        return str;
    }
}
