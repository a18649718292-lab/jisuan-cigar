package com.dothantech.lpapi;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.dothantech.a.a.c;
import com.dothantech.a.a.d;
import com.dothantech.a.a.e;
import com.dothantech.a.a.f;
import com.dothantech.common.ab;
import com.dothantech.common.h;
import com.dothantech.common.j;
import com.dothantech.common.w;
import com.dothantech.h.a.b;
import com.dothantech.printer.IDzPrinter;
import com.huawei.hms.network.ai.a0;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AtBitmap.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements IAtBitmap {
    private c.a a;
    private final IDzPrinter b;
    private Map<String, Object> c = new HashMap();
    private LinkedList<Bitmap> d = null;
    private boolean e = false;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private Canvas i = null;
    private Paint j = null;
    private int k = 0;
    private int l = 1;
    private float m = 0.0f;
    private String n = null;
    private int o = com.umeng.ccg.c.n;
    private float p = 800.0f;
    private float q = 800.0f;
    private int r = -1;
    private int s = 0;
    private int t = 0;
    private int u = 0;
    private int v = 1;

    private static double a(double d, float f, double d2, double d3) {
        return (((double) f) - d3) / (d - d2);
    }

    private static float a(float f, float f2, int i) {
        return (i == 90 || i == 270) ? f2 : f;
    }

    private static boolean a(char c) {
        return c == 'r' || c == 'R' || c == 'b' || c == 'B' || c == 'i' || c == 'I' || c == 's' || c == 'S' || c == 'u' || c == 'U';
    }

    private static float b(float f, float f2, int i) {
        return (i == 90 || i == 270) ? f : f2;
    }

    static {
        w.a("LPAPI");
    }

    public a(IDzPrinter iDzPrinter) {
        this.b = iDzPrinter;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final void setBackground(int i) {
        this.r = i;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int startJob(int i, int i2, int i3, int i4, int i5, String str) {
        int iA = a(i, i2, i3, i4, i5, str);
        if (iA == 0) {
            this.f = true;
        }
        return iA;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int startJob(int i, int i2) {
        return startJob(i, i2, 0, 0, 1, null);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int startJob(int i, int i2, int i3) {
        return startJob(i, i2, 0, i3, 1, null);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int startJob(int i, int i2, int i3, int i4) {
        return startJob(i, i2, 0, i3, i4, null);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int abortJob() {
        e();
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0030  */
    /* JADX WARN: Code duplicated, block: B:24:0x0032 A[PHI: r2
  0x0032: PHI (r2v1 int) = (r2v0 int), (r2v2 int), (r2v3 int), (r2v0 int) binds: [B:12:0x001a, B:23:0x0030, B:22:0x002d, B:17:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x003b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0043  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002a, code lost:
    
        if (r0 != 270) goto L32;
     */
    @Override // com.dothantech.lpapi.IAtBitmap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int endJob() {
        /*
            r11 = this;
            java.util.LinkedList<android.graphics.Bitmap> r0 = r11.d
            if (r0 == 0) goto La1
            int r0 = r0.size()
            if (r0 > 0) goto Lc
            goto La1
        Lc:
            boolean r0 = r11.h
            r1 = 0
            if (r0 == 0) goto L9a
            java.util.LinkedList<android.graphics.Bitmap> r0 = r11.d
            if (r0 == 0) goto L9a
            int r0 = r11.k
            r2 = 90
            r3 = 1
            if (r0 == r3) goto L32
            r3 = 2
            r4 = 180(0xb4, float:2.52E-43)
            if (r0 == r3) goto L30
            r3 = 3
            if (r0 == r3) goto L2d
            if (r0 == r2) goto L32
            if (r0 == r4) goto L30
            r2 = 270(0x10e, float:3.78E-43)
            if (r0 == r2) goto L2d
            goto L9a
        L2d:
            r2 = -90
            goto L32
        L30:
            r2 = 180(0xb4, float:2.52E-43)
        L32:
            r0 = 0
        L33:
            java.util.LinkedList<android.graphics.Bitmap> r3 = r11.d
            int r3 = r3.size()
            if (r0 >= r3) goto L9a
            java.util.LinkedList<android.graphics.Bitmap> r3 = r11.d
            java.lang.Object r3 = r3.get(r0)
            if (r3 == 0) goto L97
            android.graphics.Matrix r9 = new android.graphics.Matrix
            r9.<init>()
            float r3 = (float) r2
            java.util.LinkedList<android.graphics.Bitmap> r4 = r11.d
            java.lang.Object r4 = r4.get(r0)
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            int r4 = r4.getWidth()
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            java.util.LinkedList<android.graphics.Bitmap> r6 = r11.d
            java.lang.Object r6 = r6.get(r0)
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            int r6 = r6.getHeight()
            float r6 = (float) r6
            float r6 = r6 / r5
            r9.setRotate(r3, r4, r6)
            java.util.LinkedList<android.graphics.Bitmap> r3 = r11.d     // Catch: java.lang.OutOfMemoryError -> L97
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.OutOfMemoryError -> L97
            r4 = r3
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4     // Catch: java.lang.OutOfMemoryError -> L97
            java.util.LinkedList<android.graphics.Bitmap> r3 = r11.d     // Catch: java.lang.OutOfMemoryError -> L97
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.OutOfMemoryError -> L97
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3     // Catch: java.lang.OutOfMemoryError -> L97
            int r7 = r3.getWidth()     // Catch: java.lang.OutOfMemoryError -> L97
            java.util.LinkedList<android.graphics.Bitmap> r3 = r11.d     // Catch: java.lang.OutOfMemoryError -> L97
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.OutOfMemoryError -> L97
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3     // Catch: java.lang.OutOfMemoryError -> L97
            int r8 = r3.getHeight()     // Catch: java.lang.OutOfMemoryError -> L97
            r10 = 1
            r5 = 0
            r6 = 0
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.OutOfMemoryError -> L97
            java.util.LinkedList<android.graphics.Bitmap> r4 = r11.d     // Catch: java.lang.OutOfMemoryError -> L97
            r4.set(r0, r3)     // Catch: java.lang.OutOfMemoryError -> L97
        L97:
            int r0 = r0 + 1
            goto L33
        L9a:
            r11.g = r1
            r11.h = r1
            r11.f = r1
            return r1
        La1:
            r11.e()
            r0 = 5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dothantech.lpapi.a.endJob():int");
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int getJobPages(List<Bitmap> list) {
        if (list == null) {
            return 1;
        }
        if (this.h) {
            return 8;
        }
        LinkedList<Bitmap> linkedList = this.d;
        if (linkedList == null || linkedList.size() <= 0) {
            return 5;
        }
        this.e = true;
        Iterator<Bitmap> it = this.d.iterator();
        while (it.hasNext()) {
            list.add(it.next());
        }
        return 0;
    }

    @Override // com.dothantech.printer.z
    public final List<Bitmap> a() {
        ArrayList arrayList = new ArrayList();
        if (getJobPages(arrayList) != 0) {
            return null;
        }
        return arrayList;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int startPage() {
        if (this.i == null || this.j == null || this.d == null || !this.h) {
            int iA = a(a(this.q), a(this.p), a(this.m), this.k, this.l, this.n);
            this.f = false;
            if (iA != 0) {
                return iA;
            }
        }
        if (this.d.size() > 0 && this.g) {
            return 0;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.q, (int) this.p, Bitmap.Config.ARGB_8888);
        this.d.add(bitmapCreateBitmap);
        this.i.setBitmap(bitmapCreateBitmap);
        this.i.drawColor(this.r);
        this.g = true;
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int endPage() {
        if (!this.f) {
            return endJob();
        }
        this.g = false;
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final void setDPI(int i) {
        this.o = i;
    }

    private float b() {
        return this.o / 25.4f;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final void setDrawParam(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.c.put(str, obj);
        if (this.j == null || !IAtBitmap.DrawParamName.FONT_NAME.equals(str)) {
            return;
        }
        this.j = c();
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int setItemOrientation(int i) {
        if (i != 0) {
            if (i == 1 || i == 2 || i == 3) {
                this.s = i * 90;
                return 0;
            }
            if (i != 90 && i != 180 && i != 270) {
                return 1;
            }
        }
        this.s = i;
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int getItemOrientation() {
        return this.s;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int setItemHorizontalAlignment(int i) {
        if (i != 0 && i != 1 && i != 2) {
            return i != 3 ? 1 : 0;
        }
        this.t = i;
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int getItemHorizontalAlignment() {
        return this.t;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int setItemVerticalAlignment(int i) {
        if (i != 0 && i != 1 && i != 2) {
            return 1;
        }
        this.u = i;
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int getItemVerticalAlignment() {
        return this.u;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int setItemPenAlignment(int i) {
        if (i != 0 && i != 1) {
            return 1;
        }
        this.v = i;
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int getItemPenAlignment() {
        return this.v;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final Point getStrPrintSize(String str, int i, int i2) {
        int iA;
        if (str == null || i <= 0) {
            return null;
        }
        float fC = c(i);
        if (fC <= 0.0f) {
            return null;
        }
        Paint paintC = c();
        paintC.setAntiAlias(true);
        paintC.setFilterBitmap(false);
        paintC.setSubpixelText(true);
        paintC.setDither(true);
        paintC.setColor(-16777216);
        paintC.setStyle(Paint.Style.STROKE);
        if (i2 == 0) {
            paintC.setStyle(Paint.Style.FILL);
            paintC.setTextSize(fC);
            iA = a(a(str, paintC));
        } else if (i2 == 1) {
            paintC.setFakeBoldText(true);
            paintC.setStyle(Paint.Style.FILL);
            paintC.setTextSize(fC);
            iA = a(a(str, paintC));
            paintC.setFakeBoldText(false);
        } else if (i2 == 2) {
            paintC.setTextSkewX(-0.6f);
            paintC.setStyle(Paint.Style.FILL);
            paintC.setTextSize(fC);
            iA = a(a(str, paintC));
            paintC.setTextSkewX(0.0f);
        } else if (i2 == 3) {
            paintC.setFakeBoldText(true);
            paintC.setTextSkewX(-0.6f);
            paintC.setStyle(Paint.Style.FILL);
            paintC.setTextSize(fC);
            iA = a(a(str, paintC));
            paintC.setFakeBoldText(false);
            paintC.setTextSkewX(0.0f);
        } else if (i2 == 4) {
            paintC.setUnderlineText(true);
            paintC.setStyle(Paint.Style.FILL);
            paintC.setTextSize(fC);
            iA = a(a(str, paintC));
            paintC.setUnderlineText(false);
        } else {
            if (i2 != 8) {
                return null;
            }
            paintC.setStrikeThruText(true);
            paintC.setStyle(Paint.Style.FILL);
            paintC.setTextSize(fC);
            iA = a(a(str, paintC));
            paintC.setStrikeThruText(false);
        }
        Paint.FontMetrics fontMetrics = paintC.getFontMetrics();
        return new Point(iA, a(fontMetrics.descent - fontMetrics.ascent));
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawText(String str, int i, int i2, int i3, int i4, int i5, int i6, float f) {
        j jVarA = j.a(this.c.get(IAtBitmap.DrawParamName.FONT_WRAP));
        return drawText(str, i, i2, i3, i4, i5, i6, f, false, jVarA == null || jVarA.a);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawText(String str, int i, int i2, int i3, int i4, int i5, int i6, float f, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str.trim())) {
            return 1;
        }
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        j jVarA = j.a(this.c.get(IAtBitmap.DrawParamName.ANTI_COLOR));
        if (jVarA != null && jVarA.a) {
            this.j.setColor(-16777216);
            drawFillRectangle(i, i2, i3, i4);
            this.j.setColor(-1);
        } else {
            this.j.setColor(-16777216);
        }
        if (i6 == 0) {
            return a(str, i, i2, i3, i4, i5, f, z, z2);
        }
        if (i6 == 1) {
            this.j.setFakeBoldText(true);
            int iA = a(str, i, i2, i3, i4, i5, f, z, z2);
            this.j.setFakeBoldText(false);
            return iA;
        }
        if (i6 == 2) {
            this.j.setTextSkewX(-0.6f);
            int iA2 = a(str, i, i2, i3, i4, i5, f, z, z2);
            this.j.setTextSkewX(0.0f);
            return iA2;
        }
        if (i6 == 3) {
            this.j.setFakeBoldText(true);
            this.j.setTextSkewX(-0.6f);
            int iA3 = a(str, i, i2, i3, i4, i5, f, z, z2);
            this.j.setFakeBoldText(false);
            this.j.setTextSkewX(0.0f);
            return iA3;
        }
        if (i6 == 4) {
            this.j.setUnderlineText(true);
            int iA4 = a(str, i, i2, i3, i4, i5, f, z, z2);
            this.j.setUnderlineText(false);
            return iA4;
        }
        if (i6 != 8) {
            return 1;
        }
        this.j.setStrikeThruText(true);
        int iA5 = a(str, i, i2, i3, i4, i5, f, z, z2);
        this.j.setStrikeThruText(false);
        return iA5;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawText(String str, int i, int i2, int i3, int i4) {
        return drawText(str, i, i2, 0, 0, i3, i4, 0.0f);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawText(String str, int i, int i2, int i3) {
        return drawText(str, i, i2, i3, 0);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawRichText(String str, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        float f;
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        Paint paint = new Paint(this.j);
        float f2 = 0.0f;
        if (i6 == 1) {
            paint.setTextSkewX(0.0f);
            paint.setStrikeThruText(false);
            paint.setUnderlineText(false);
            paint.setFakeBoldText(true);
        } else if (i6 == 2) {
            paint.setFakeBoldText(false);
            paint.setStrikeThruText(false);
            paint.setUnderlineText(false);
            paint.setTextSkewX(-0.6f);
        } else if (i6 == 3) {
            paint.setStrikeThruText(false);
            paint.setUnderlineText(false);
            paint.setFakeBoldText(true);
            paint.setTextSkewX(-0.6f);
        } else if (i6 == 4) {
            paint.setFakeBoldText(false);
            paint.setTextSkewX(0.0f);
            paint.setStrikeThruText(false);
            paint.setUnderlineText(true);
        } else if (i6 == 8) {
            paint.setFakeBoldText(false);
            paint.setTextSkewX(0.0f);
            paint.setUnderlineText(false);
            paint.setStrikeThruText(true);
        } else {
            paint.setFakeBoldText(false);
            paint.setTextSkewX(0.0f);
            paint.setStrikeThruText(false);
            paint.setUnderlineText(false);
        }
        if (str == null || i3 < 0 || i4 < 0 || i5 < 0) {
            return 1;
        }
        if (str.trim() == null || str.trim().equalsIgnoreCase("")) {
            return 0;
        }
        if (i5 > 0) {
            i7 = i5;
        } else {
            if (i4 <= 0) {
                return 1;
            }
            i7 = i4;
        }
        float fC = c(i3);
        float fC2 = c(i4);
        float fC3 = c(i7);
        if (fC < 0.0f || fC2 < 0.0f || fC3 < 0.0f) {
            return 1;
        }
        if (fC3 <= 0.0f) {
            if (fC2 <= 0.0f) {
                return 1;
            }
            fC3 = fC2;
        }
        float fA = a(fC, fC2, this.s);
        float fB = b(fC, fC2, this.s);
        if (fA < 0.0f || fB < 0.0f) {
            return 1;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(fC3);
        List<String> listA = a(str, fA <= 0.0f ? Float.MAX_VALUE : fA, new Paint(paint));
        if (listA == null || listA.size() <= 0) {
            return 2;
        }
        Paint paint2 = new Paint(paint);
        Iterator<String> it = listA.iterator();
        float f3 = 0.0f;
        while (it.hasNext()) {
            float fB2 = b(it.next(), paint2);
            if (fB2 > f3) {
                f3 = fB2;
            }
        }
        if (fA <= 0.0f || f3 <= fA) {
            fA = f3;
        }
        Paint.FontMetrics fontMetrics = this.j.getFontMetrics();
        float f4 = fontMetrics.descent - fontMetrics.ascent;
        float size = (listA.size() * f4) + 0.1f;
        if (fB <= 0.0f || size <= fB) {
            fB = size;
        }
        Bitmap bitmapA = a(Math.round((float) Math.ceil(fA)), Math.round((float) Math.ceil(fB)), Bitmap.Config.ARGB_8888, 0);
        Canvas canvas = new Canvas(bitmapA);
        int size2 = (int) ((fB / f4) + (fB % f4 > fC3 ? 1 : 0));
        if (size2 <= 0) {
            size2 = 1;
        }
        if (size2 > listA.size()) {
            size2 = listA.size();
        }
        int i8 = 0;
        while (i8 < size2) {
            float fB3 = b(listA.get(i8), new Paint(paint));
            int i9 = this.t;
            if (i9 != 1) {
                f = i9 != 2 ? 0.0f : fA - fB3;
            } else {
                f = (fA - fB3) / 2.0f;
            }
            if (f < f2) {
                f = 0.0f;
            }
            String str2 = listA.get(i8);
            Paint paint3 = new Paint(paint);
            List<String> list = listA;
            int i10 = size2;
            char c = ' ';
            int i11 = 0;
            boolean z = false;
            float fWidth = 0.0f;
            float textSkewX = 0.0f;
            float f5 = 0.0f;
            while (i11 < str2.length()) {
                char cCharAt = str2.charAt(i11);
                float f6 = fA;
                if (cCharAt != '\\' || z) {
                    if (z) {
                        if (a(cCharAt)) {
                            if (textSkewX < 0.0f && c != ' ' && (cCharAt == 'r' || cCharAt == 'R')) {
                                Rect rect = new Rect();
                                StringBuilder sb = new StringBuilder();
                                sb.append(c);
                                paint3.getTextBounds(sb.toString(), 0, 1, rect);
                                fWidth = (fWidth - f5) + rect.width();
                                c = ' ';
                            }
                            a(cCharAt, paint);
                            z = false;
                        } else {
                            z = false;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(cCharAt);
                    canvas.drawText(sb2.toString(), f + 0.0f + fWidth, (0.0f - fontMetrics.ascent) + (i8 * f4), paint);
                    float[] fArr = {0.0f};
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(cCharAt);
                    paint.getTextWidths(sb3.toString(), fArr);
                    f5 = fArr[0];
                    fWidth += f5;
                    textSkewX = paint.getTextSkewX();
                    paint3 = new Paint(paint);
                    c = cCharAt;
                } else {
                    fC2 = fC2;
                    str2 = str2;
                    z = true;
                }
                i11++;
                fA = f6;
                str2 = str2;
                fC2 = fC2;
            }
            i8++;
            listA = list;
            size2 = i10;
            fC2 = fC2;
            f2 = 0.0f;
        }
        a(bitmapA, c(i), c(i2), fC, fC2, paint);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:104:0x0512  */
    /* JADX WARN: Code duplicated, block: B:106:0x0516  */
    /* JADX WARN: Code duplicated, block: B:108:0x051b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0135  */
    /* JADX WARN: Code duplicated, block: B:41:0x0163  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f8 A[PHI: r9 r12 r14 r19
  0x01f8: PHI (r9v8 float) = (r9v2 float), (r9v9 float) binds: [B:79:0x024b, B:65:0x01f2] A[DONT_GENERATE, DONT_INLINE]
  0x01f8: PHI (r12v25 int) = (r12v16 int), (r12v26 int) binds: [B:79:0x024b, B:65:0x01f2] A[DONT_GENERATE, DONT_INLINE]
  0x01f8: PHI (r14v24 int) = (r14v11 int), (r14v8 int) binds: [B:79:0x024b, B:65:0x01f2] A[DONT_GENERATE, DONT_INLINE]
  0x01f8: PHI (r19v8 int) = (r19v3 int), (r19v9 int) binds: [B:79:0x024b, B:65:0x01f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:69:0x0209  */
    /* JADX WARN: Code duplicated, block: B:71:0x021f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0224  */
    /* JADX WARN: Code duplicated, block: B:74:0x022c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0230  */
    /* JADX WARN: Code duplicated, block: B:77:0x0240  */
    /* JADX WARN: Code duplicated, block: B:80:0x024d  */
    /* JADX WARN: Code duplicated, block: B:98:0x04be  */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x01ba, please report this as an issue */
    @Override // com.dothantech.lpapi.IAtBitmap
    public final int draw1DBarcode(String str, int i, int i2, int i3, int i4, int i5, int i6) {
        HashMap map;
        Bitmap bitmapA;
        int iMin;
        int iMax;
        int i7;
        int i8;
        Bitmap bitmap;
        c.a aVar;
        String str2;
        String strB;
        Paint paintC;
        float fA;
        float length;
        int i9;
        float width;
        int i10;
        int i11;
        int i12;
        int width2;
        int i13;
        int i14;
        int itemHorizontalAlignment;
        int i15;
        int i16;
        int i17;
        int i18;
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (TextUtils.isEmpty(str) || i4 <= 0 || i5 <= 0 || i6 < 0) {
            return 1;
        }
        int iC = c(i2);
        int iC2 = c(i3);
        int iC3 = c(i4);
        int iC4 = c(i5);
        int iC5 = c(i6);
        float f = iC3;
        float f2 = iC5;
        if (b(f, iC4, this.s) <= f2) {
            return 1;
        }
        switch (i) {
            case 61:
                map = new HashMap();
                map.put(com.dothantech.h.c.FORCE_CODE_SET, "A");
                break;
            case 62:
                map = new HashMap();
                map.put(com.dothantech.h.c.FORCE_CODE_SET, "B");
                break;
            case 63:
                map = new HashMap();
                map.put(com.dothantech.h.c.FORCE_CODE_SET, "C");
                break;
            default:
                map = null;
                break;
        }
        e eVarA = new com.dothantech.a.a.a(IAtBitmap.BarcodeType1D.getFormat(i), map).a(str, 0, 0);
        if (eVarA == null || eVarA.b == null) {
            return 2;
        }
        this.a = eVarA.a;
        Bitmap bitmapA2 = com.dothantech.a.a.a.a(eVarA.b, 1, -16777216, -1);
        boolean z = iC5 > 0;
        if (eVarA != null && eVarA.b != null && z) {
            if (i == 29) {
                b bVar = eVarA.b;
                ArrayList arrayList = new ArrayList();
                arrayList.add(new com.dothantech.a.a.a.C0005a(0, 3));
                arrayList.add(new com.dothantech.a.a.a.C0005a(46, 3));
                arrayList.add(new com.dothantech.a.a.a.C0005a(92, 3));
                bitmapA = com.dothantech.a.a.a.a(bVar, 1, -16777216, -1, arrayList);
            } else {
                switch (i) {
                    case 20:
                        b bVar2 = eVarA.b;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new com.dothantech.a.a.a.C0005a(0, 10));
                        arrayList2.add(new com.dothantech.a.a.a.C0005a(46, 3));
                        arrayList2.add(new com.dothantech.a.a.a.C0005a(85, 10));
                        bitmapA = com.dothantech.a.a.a.a(bVar2, 1, -16777216, -1, arrayList2);
                        break;
                    case 21:
                        b bVar3 = eVarA.b;
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(new com.dothantech.a.a.a.C0005a(0, 3));
                        arrayList3.add(new com.dothantech.a.a.a.C0005a(46, 5));
                        bitmapA = com.dothantech.a.a.a.a(bVar3, 1, -16777216, -1, arrayList3);
                        break;
                    case 22:
                        b bVar4 = eVarA.b;
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new com.dothantech.a.a.a.C0005a(0, 3));
                        arrayList4.add(new com.dothantech.a.a.a.C0005a(46, 3));
                        arrayList4.add(new com.dothantech.a.a.a.C0005a(92, 3));
                        bitmapA = com.dothantech.a.a.a.a(bVar4, 1, -16777216, -1, arrayList4);
                        break;
                    case 23:
                        b bVar5 = eVarA.b;
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(new com.dothantech.a.a.a.C0005a(0, 3));
                        arrayList5.add(new com.dothantech.a.a.a.C0005a(32, 3));
                        arrayList5.add(new com.dothantech.a.a.a.C0005a(64, 3));
                        bitmapA = com.dothantech.a.a.a.a(bVar5, 1, -16777216, -1, arrayList5);
                        break;
                    default:
                        bitmapA = null;
                        break;
                }
            }
        } else {
            bitmapA = null;
        }
        float width3 = f / bitmapA2.getWidth();
        if (width3 < 2.0f) {
            width3 = Math.min(1.0f, width3);
            iMax = Math.max(iC3 - bitmapA2.getWidth(), 0);
            iMin = Math.min(bitmapA2.getWidth(), iC3);
            int itemHorizontalAlignment2 = getItemHorizontalAlignment();
            if (itemHorizontalAlignment2 != 0) {
                if (itemHorizontalAlignment2 != 2) {
                    iMax = (iMax + 1) / 2;
                }
            }
            if (iC5 > 0) {
                width3 = width3;
                aVar = this.a;
                if (aVar != null) {
                    width3 = width3;
                    str2 = aVar.a;
                } else {
                    width3 = width3;
                    str2 = null;
                }
                strB = ab.b(str2);
                if (i != 24) {
                    strB = "*" + strB + '*';
                }
                paintC = c();
                paintC.setStyle(Paint.Style.FILL);
                paintC.setTextSize(f2);
                fA = com.dothantech.view.a.a.a(paintC);
                length = com.dothantech.view.a.a.a(strB).length * fA;
                i9 = iMin;
                if (i != 29) {
                    switch (i) {
                        case 20:
                        case 21:
                        case 22:
                            width = f / (bitmapA2.getWidth() + 14);
                            if (width < 2.0f) {
                                width = Math.min(1.0f, width);
                                width2 = iC3 - bitmapA2.getWidth();
                                i13 = width2 - 14;
                                i14 = iMax;
                                itemHorizontalAlignment = getItemHorizontalAlignment();
                                if (itemHorizontalAlignment != 0) {
                                    i7 = iF;
                                    if (itemHorizontalAlignment != 2) {
                                        i15 = (width2 - 13) / 2;
                                        i16 = i13 / 2;
                                    } else {
                                        i15 = i13;
                                        i16 = 0;
                                    }
                                } else {
                                    i7 = iF;
                                    i15 = i14;
                                    i16 = i13;
                                }
                                float f3 = i15;
                                float f4 = width * 7.0f;
                                i10 = (int) (i16 + f4);
                                iMax = (int) (f3 + f4);
                            } else {
                                i7 = iF;
                                i10 = (int) (width * 7.0f);
                                iMax = i10;
                            }
                            iMin = iC3 - (i10 + iMax);
                            if (i == 29) {
                                i12 = iMax;
                                i11 = 0;
                            } else {
                                int i19 = (int) ((0.0f * width) + fA);
                                iC4 -= i19;
                                int i20 = iMax;
                                i11 = i19;
                                i12 = i20;
                            }
                            break;
                        default:
                            width = width3;
                            iMin = i9;
                            i7 = iF;
                            i12 = iMax;
                            i11 = 0;
                            break;
                    }
                } else {
                    width = f / (bitmapA2.getWidth() + 14);
                    if (width < 2.0f) {
                        width = Math.min(1.0f, width);
                        width2 = iC3 - bitmapA2.getWidth();
                        i13 = width2 - 14;
                        i14 = iMax;
                        itemHorizontalAlignment = getItemHorizontalAlignment();
                        if (itemHorizontalAlignment != 0) {
                            i7 = iF;
                            if (itemHorizontalAlignment != 2) {
                                i15 = (width2 - 13) / 2;
                                i16 = i13 / 2;
                            } else {
                                i15 = i13;
                                i16 = 0;
                            }
                        } else {
                            i7 = iF;
                            i15 = i14;
                            i16 = i13;
                        }
                        float f5 = i15;
                        float f6 = width * 7.0f;
                        i10 = (int) (i16 + f6);
                        iMax = (int) (f5 + f6);
                    } else {
                        i7 = iF;
                        i10 = (int) (width * 7.0f);
                        iMax = i10;
                    }
                    iMin = iC3 - (i10 + iMax);
                    if (i == 29) {
                        int i110 = (int) ((0.0f * width) + fA);
                        iC4 -= i110;
                        int i21 = iMax;
                        i11 = i110;
                        i12 = i21;
                    } else {
                        i12 = iMax;
                        i11 = 0;
                    }
                }
                i17 = (int) (iC4 - length);
                if (iMin > 0 || i17 <= 0 || bitmapA == null) {
                    i12 = i12;
                    i18 = i17;
                    iC = iC;
                    int i22 = iC + i12;
                    float f7 = iC2 + i18;
                    a(paintC, strB, new RectF(i22, f7, i22 + iMin, length + f7), 1, 0);
                } else {
                    int i23 = iC2 + i11 + i17;
                    float f8 = i23;
                    int i24 = iC + i12;
                    float f9 = i24;
                    i18 = i17;
                    if (i == 29) {
                        float f10 = iC2;
                        a(paintC, "ISBN " + strB.substring(0, 3) + a0.n + strB.substring(3, 4) + a0.n + strB.substring(4, 7) + a0.n + strB.substring(7, 12) + a0.n + strB.substring(12, 13), new RectF(f9, f10, iMin + f9, f10 + fA), 1, 0);
                    } else {
                        switch (i) {
                            case 20:
                                i12 = i12;
                                iC = iC;
                                bitmapA = bitmapA;
                                float f11 = f8 + fA;
                                a(paintC, strB.substring(1, 6), new RectF((11.0f * width) + f9, f8, f9 + (45.0f * width), f11), 3, 0);
                                a(paintC, strB.substring(6, 11), new RectF(f9 + (50.0f * width), f8, (84.0f * width) + f9, f11), 3, 0);
                                float f12 = 7.0f * width;
                                a(paintC, strB.substring(0, 1), new RectF(f9 - f12, f8, f9 - width, f11), 2, 0);
                                float f13 = f9 + iMin;
                                a(paintC, strB.substring(11, 12), new RectF(width + f13, f8, f13 + f12, f11), 0, 0);
                                break;
                            case 21:
                                i12 = i12;
                                iC = iC;
                                bitmapA = bitmapA;
                                float f14 = f8 + fA;
                                a(paintC, strB.substring(1, 7), new RectF(f9 + (4.0f * width), f8, f9 + (45.0f * width), f14), 3, 0);
                                float f15 = 7.0f * width;
                                a(paintC, strB.substring(0, 1), new RectF(f9 - f15, f8, f9 - width, f14), 2, 0);
                                float f16 = f9 + iMin;
                                a(paintC, strB.substring(7, 8), new RectF(width + f16, f8, f16 + f15, f14), 0, 0);
                                break;
                            case 22:
                                break;
                            case 23:
                                i12 = i12;
                                iC = iC;
                                bitmapA = bitmapA;
                                float f17 = f8 + fA;
                                a(paintC, strB.substring(0, 4), new RectF(f9 + (4.0f * width), f8, f9 + (31.0f * width), f17), 4, 0);
                                a(paintC, strB.substring(4, 8), new RectF((36.0f * width) + f9, f8, f9 + (width * 63.0f), f17), 3, 0);
                                break;
                            default:
                                i12 = i12;
                                iC = iC;
                                bitmapA = bitmapA;
                                break;
                        }
                        bitmapA = bitmapA;
                        this.i.drawBitmap(bitmapA, (Rect) null, new Rect(i24, i23, i24 + iMin, ((int) ((fA / 2.0f) + 1.0f)) + i23), this.j);
                    }
                    float f18 = f8 + fA;
                    a(paintC, strB.substring(1, 7), new RectF(f9 + (4.0f * width), f8, f9 + (45.0f * width), f18), 3, 0);
                    a(paintC, strB.substring(7, 13), new RectF(f9 + (50.0f * width), f8, (91.0f * width) + f9, f18), 3, 0);
                    a(paintC, strB.substring(0, 1), new RectF(f9 - (7.0f * width), f8, f9 - width, f18), 2, 0);
                    bitmapA = bitmapA;
                    this.i.drawBitmap(bitmapA, (Rect) null, new Rect(i24, i23, i24 + iMin, ((int) ((fA / 2.0f) + 1.0f)) + i23), this.j);
                }
                i8 = i11;
                iC4 = i18;
                iMax = i12;
            } else {
                width3 = width3;
                i7 = iF;
                iC = iC;
                bitmapA2 = bitmapA2;
                i8 = 0;
            }
            if (iMin > 0 || iC4 <= 0) {
                width3 = width3;
                bitmap = bitmapA2;
            } else {
                int i25 = iC + iMax;
                int i26 = iC2 + i8;
                bitmap = bitmapA2;
                this.i.drawBitmap(bitmap, (Rect) null, new Rect(i25, i26, iMin + i25, iC4 + i26), this.j);
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
            if (bitmapA != null) {
                bitmapA.recycle();
            }
            return i7;
        }
        iMin = iC3;
        iMax = 0;
        if (iC5 > 0) {
            width3 = width3;
            aVar = this.a;
            if (aVar != null) {
                width3 = width3;
                str2 = aVar.a;
            } else {
                width3 = width3;
                str2 = null;
            }
            strB = ab.b(str2);
            if (i != 24) {
                strB = "*" + strB + '*';
            }
            paintC = c();
            paintC.setStyle(Paint.Style.FILL);
            paintC.setTextSize(f2);
            fA = com.dothantech.view.a.a.a(paintC);
            length = com.dothantech.view.a.a.a(strB).length * fA;
            i9 = iMin;
            if (i != 29) {
                switch (i) {
                    case 20:
                    case 21:
                    case 22:
                        width = f / (bitmapA2.getWidth() + 14);
                        if (width < 2.0f) {
                            width = Math.min(1.0f, width);
                            width2 = iC3 - bitmapA2.getWidth();
                            i13 = width2 - 14;
                            i14 = iMax;
                            itemHorizontalAlignment = getItemHorizontalAlignment();
                            if (itemHorizontalAlignment != 0) {
                                i7 = iF;
                                if (itemHorizontalAlignment != 2) {
                                    i15 = (width2 - 13) / 2;
                                    i16 = i13 / 2;
                                } else {
                                    i15 = i13;
                                    i16 = 0;
                                }
                            } else {
                                i7 = iF;
                                i15 = i14;
                                i16 = i13;
                            }
                            float f19 = i15;
                            float f20 = width * 7.0f;
                            i10 = (int) (i16 + f20);
                            iMax = (int) (f19 + f20);
                        } else {
                            i7 = iF;
                            i10 = (int) (width * 7.0f);
                            iMax = i10;
                        }
                        iMin = iC3 - (i10 + iMax);
                        if (i == 29) {
                            i12 = iMax;
                            i11 = 0;
                        } else {
                            int i111 = (int) ((0.0f * width) + fA);
                            iC4 -= i111;
                            int i27 = iMax;
                            i11 = i111;
                            i12 = i27;
                        }
                        break;
                    default:
                        width = width3;
                        iMin = i9;
                        i7 = iF;
                        i12 = iMax;
                        i11 = 0;
                        break;
                }
            } else {
                width = f / (bitmapA2.getWidth() + 14);
                if (width < 2.0f) {
                    width = Math.min(1.0f, width);
                    width2 = iC3 - bitmapA2.getWidth();
                    i13 = width2 - 14;
                    i14 = iMax;
                    itemHorizontalAlignment = getItemHorizontalAlignment();
                    if (itemHorizontalAlignment != 0) {
                        i7 = iF;
                        if (itemHorizontalAlignment != 2) {
                            i15 = (width2 - 13) / 2;
                            i16 = i13 / 2;
                        } else {
                            i15 = i13;
                            i16 = 0;
                        }
                    } else {
                        i7 = iF;
                        i15 = i14;
                        i16 = i13;
                    }
                    float f110 = i15;
                    float f21 = width * 7.0f;
                    i10 = (int) (i16 + f21);
                    iMax = (int) (f110 + f21);
                } else {
                    i7 = iF;
                    i10 = (int) (width * 7.0f);
                    iMax = i10;
                }
                iMin = iC3 - (i10 + iMax);
                if (i == 29) {
                    int i112 = (int) ((0.0f * width) + fA);
                    iC4 -= i112;
                    int i28 = iMax;
                    i11 = i112;
                    i12 = i28;
                } else {
                    i12 = iMax;
                    i11 = 0;
                }
            }
            i17 = (int) (iC4 - length);
            if (iMin > 0) {
                i12 = i12;
                i18 = i17;
                iC = iC;
                int i29 = iC + i12;
                float f22 = iC2 + i18;
                a(paintC, strB, new RectF(i29, f22, i29 + iMin, length + f22), 1, 0);
            } else {
                i12 = i12;
                i18 = i17;
                iC = iC;
                int i210 = iC + i12;
                float f23 = iC2 + i18;
                a(paintC, strB, new RectF(i210, f23, i210 + iMin, length + f23), 1, 0);
            }
            i8 = i11;
            iC4 = i18;
            iMax = i12;
        } else {
            width3 = width3;
            i7 = iF;
            iC = iC;
            bitmapA2 = bitmapA2;
            i8 = 0;
        }
        if (iMin > 0) {
            width3 = width3;
            bitmap = bitmapA2;
        } else {
            width3 = width3;
            bitmap = bitmapA2;
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (bitmapA != null) {
            bitmapA.recycle();
        }
        return i7;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int draw1DBarcode(String str, int i, int i2, int i3, int i4) {
        return draw1DBarcode(str, 60, i, i2, i3, i4, a(b() * 3.0f));
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int draw2DQRCode(String str, int i, int i2, int i3, int i4) {
        int iMax;
        int i5;
        Bitmap bitmapA;
        float f;
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (TextUtils.isEmpty(str) || i3 < 0 || i4 < 0) {
            return 1;
        }
        if (i3 == 0 && i4 == 0) {
            return 1;
        }
        if (i3 <= 0 || i4 <= 0) {
            iMax = Math.max(i3, i4);
            i5 = iMax;
        } else {
            iMax = i3;
            i5 = i4;
        }
        float fC = c(i);
        float fC2 = c(i2);
        float fC3 = c(iMax);
        float fC4 = c(i5);
        Map<String, Object> map = this.c;
        HashMap map2 = new HashMap();
        if (map != null && map.size() > 0) {
            if (map.containsKey(IAtBitmap.DrawParamName.QRCODE_VERSION)) {
                map2.put(com.dothantech.h.c.QRCODE_VERSION, map.get(IAtBitmap.DrawParamName.QRCODE_VERSION));
            }
            if (map.containsKey(IAtBitmap.DrawParamName.ERROR_CORRECTION)) {
                map2.put(com.dothantech.h.c.ERROR_CORRECTION, map.get(IAtBitmap.DrawParamName.ERROR_CORRECTION));
            }
        }
        e eVarA = new f(map2).a(str, 0, 0);
        if (eVarA == null || eVarA.b == null || (bitmapA = f.a(eVarA.b)) == null) {
            return 2;
        }
        float width = bitmapA.getWidth();
        if (fC3 < width) {
            fC3 = width;
        }
        if (fC4 < width) {
            fC4 = width;
        }
        float f2 = width * 2.0f;
        if (fC3 < f2) {
            f = width;
        } else {
            f = ((double) fC3) < ((double) width) * 2.5d ? f2 : fC3;
        }
        if (fC4 >= f2) {
            width = ((double) fC4) < ((double) width) * 2.5d ? f2 : fC4;
        }
        if (f >= width) {
            f = width;
        }
        int i6 = this.u;
        if (i6 != 0) {
            fC2 += i6 != 2 ? (fC4 - f) / 2.0f : fC4 - f;
        }
        int i7 = this.t;
        if (i7 != 0) {
            fC += i7 != 2 ? (fC3 - f) / 2.0f : fC3 - f;
        }
        this.i.drawBitmap(b(bitmapA, this.s), (Rect) null, new RectF(fC, fC2, fC + f, f + fC2), this.j);
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int draw2DQRCode(String str, int i, int i2, int i3) {
        return draw2DQRCode(str, i, i2, i3, i3);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int draw2DPdf417(String str, int i, int i2, int i3, int i4) {
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        return 2;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int draw2DDataMatrix(String str, int i, int i2, int i3, int i4) {
        int iMax;
        int i5;
        Bitmap bitmapA;
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (TextUtils.isEmpty(str) || i3 < 0 || i4 < 0) {
            return 1;
        }
        if (i3 == 0 && i4 == 0) {
            return 1;
        }
        if (i3 <= 0 || i4 <= 0) {
            iMax = Math.max(i3, i4);
            i5 = iMax;
        } else {
            iMax = i3;
            i5 = i4;
        }
        float fC = c(i);
        float fC2 = c(i2);
        float fC3 = c(iMax);
        float fC4 = c(i5);
        e eVarA = new d().a(str, 0, 0);
        if (eVarA == null || eVarA.b == null || (bitmapA = d.a(eVarA.b)) == null) {
            return 2;
        }
        float width = bitmapA.getWidth();
        float height = bitmapA.getHeight();
        float f = fC3 / width;
        float f2 = fC4 / height;
        double d = f;
        if (d < 2.0d) {
            f = 1.0f;
        } else if (d < 2.5d) {
            f = 2.0f;
        }
        double d2 = f2;
        if (d2 < 2.0d) {
            f2 = 1.0f;
        } else if (d2 < 2.5d) {
            f2 = 2.0f;
        }
        float fMin = Math.min(f, f2);
        float f3 = width * fMin;
        float f4 = fMin * height;
        int i6 = this.u;
        if (i6 != 0) {
            fC2 += i6 != 2 ? (fC4 - f4) / 2.0f : fC4 - f4;
        }
        int i7 = this.t;
        if (i7 != 0) {
            fC += i7 != 2 ? (fC3 - f3) / 2.0f : fC3 - f3;
        }
        this.i.drawBitmap(b(bitmapA, this.s), (Rect) null, new RectF(fC, fC2, f3 + fC, f4 + fC2), this.j);
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int draw2DDataMatrix(String str, int i, int i2, int i3) {
        return draw2DDataMatrix(str, i, i2, i3, i3);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawRectangle(int i, int i2, int i3, int i4, int i5) {
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (i5 < 0 || i3 < 0 || i4 < 0) {
            return 1;
        }
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(c(i5));
        int iA = a(i5);
        int iB = b(i5);
        this.i.drawRect(c(i + iA), c(iA + i2), c(i + i3 + iB), c(i2 + i4 + iB), this.j);
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawFillRectangle(int i, int i2, int i3, int i4) {
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (i3 < 0 || i4 < 0) {
            return 1;
        }
        this.j.setStyle(Paint.Style.FILL);
        this.i.drawRect(c(i), c(i2), c(i3 + i), c(i4 + i2), this.j);
        this.j.setStyle(Paint.Style.STROKE);
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawRoundRectangle(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (i7 < 0 || i3 < 0 || i4 < 0 || i5 < 0 || i6 < 0) {
            return 1;
        }
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(c(i7));
        int iA = a(i7);
        int iB = b(i7);
        this.i.drawRoundRect(new RectF(c(i + iA), c(iA + i2), c(i3 + i + iB), c(i4 + i2 + iB)), c(i5), c(i6), this.j);
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawRoundRectangle(int i, int i2, int i3, int i4, int i5, int i6) {
        return drawRoundRectangle(i, i2, i3, i4, i5, i5, i6);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawFillRoundRectangle(int i, int i2, int i3, int i4, int i5, int i6) {
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (i3 < 0 || i4 < 0 || i5 < 0 || i6 < 0) {
            return 1;
        }
        this.j.setStyle(Paint.Style.FILL);
        this.i.drawRoundRect(new RectF(c(i), c(i2), c(i3 + i), c(i4 + i2)), c(i5), c(i6), this.j);
        this.j.setStyle(Paint.Style.STROKE);
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawFillRoundRectangle(int i, int i2, int i3, int i4, int i5) {
        return drawFillRoundRectangle(i, i2, i3, i4, i5, i5);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawEllipse(int i, int i2, int i3, int i4, int i5) {
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (i5 < 0 || i3 < 0 || i4 < 0) {
            return 1;
        }
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(c(i5));
        int iA = a(i5);
        int iB = b(i5);
        this.i.drawOval(new RectF(c(i + iA), c(iA + i2), c(i + i3 + iB), c(i2 + i4 + iB)), this.j);
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawEllipse(int i, int i2, int i3, int i4) {
        return drawEllipse(i, i2, i3, i3, i4);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawFillEllipse(int i, int i2, int i3, int i4) {
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (i3 < 0 || i4 < 0) {
            return 1;
        }
        this.j.setStyle(Paint.Style.FILL);
        this.i.drawOval(new RectF(c(i), c(i2), c(i + i3), c(i2 + i4)), this.j);
        this.j.setStyle(Paint.Style.STROKE);
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawFillEllipse(int i, int i2, int i3) {
        return drawFillEllipse(i, i2, i3, i3);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawLine(int i, int i2, int i3, int i4, int i5) {
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (i5 < 0) {
            return 1;
        }
        return a(c(i), c(i2), c(i3), c(i4), c(i5));
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawDashLine(int i, int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        float fC;
        float fC2;
        float fC3;
        float fC4;
        float f;
        ArrayList arrayList;
        double dSqrt;
        int iA;
        int[] iArr2 = iArr;
        int length = i6;
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (iArr2 == null || iArr2.length <= 0 || length <= 0 || i5 < 0) {
            return 1;
        }
        float fC5 = c(i5);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(fC5);
        if (i < i3) {
            fC3 = c(i);
            fC2 = c(i2);
            fC4 = c(i3);
            fC = c(i4);
        } else {
            float fC6 = c(i3);
            float fC7 = c(i4);
            float fC8 = c(i);
            fC = c(i2);
            fC2 = fC7;
            fC3 = fC6;
            fC4 = fC8;
        }
        double dSqrt2 = Math.sqrt(Math.pow(fC3 - fC4, 2.0d) + Math.pow(fC2 - fC, 2.0d));
        if (iArr2 == null || iArr2.length <= 0 || length <= 0 || dSqrt2 <= 0.0d) {
            f = fC5;
            arrayList = null;
        } else {
            int length2 = iArr2.length;
            int i7 = 0;
            boolean z = false;
            while (true) {
                if (i7 < length2) {
                    int i8 = iArr2[i7];
                    if (i8 >= 0) {
                        if (i8 > 0) {
                            z = true;
                        }
                        i7++;
                    }
                } else if (z) {
                    ArrayList arrayList2 = new ArrayList();
                    if (iArr2.length < length) {
                        length = iArr2.length;
                    }
                    double d = 0.0d;
                    int i9 = 0;
                    while (true) {
                        if (d < dSqrt2 && i9 < length) {
                            int i10 = i9 + 1;
                            float fC9 = c(iArr2[i9]);
                            if (fC9 >= 0.0f) {
                                float f2 = fC5;
                                d += (double) fC9;
                                arrayList2.add(Float.valueOf(fC9));
                                i9 = i10 >= length ? 0 : i10;
                                iArr2 = iArr;
                                fC5 = f2;
                            }
                        } else {
                            f = fC5;
                            if (d > dSqrt2 && arrayList2.size() > 0) {
                                int size = arrayList2.size() - 1;
                                float fFloatValue = (float) (((double) ((Float) arrayList2.get(size)).floatValue()) - (d - dSqrt2));
                                if (fFloatValue < 0.0f) {
                                    fFloatValue = 0.0f;
                                }
                                arrayList2.set(size, Float.valueOf(fFloatValue));
                            }
                            arrayList = arrayList2;
                        }
                    }
                }
                f = fC5;
                arrayList = null;
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return 1;
        }
        double dA = a(fC3, fC2, fC4, fC);
        float[] fArr = {fC3, fC2, 0.0f, 0.0f};
        Iterator it = arrayList.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            double dFloatValue = ((Float) it.next()).floatValue();
            double dSqrt3 = fArr[0];
            double d2 = fArr[1];
            if (dA == Double.NEGATIVE_INFINITY) {
                dSqrt = dFloatValue + d2;
            } else {
                if (dA == Double.POSITIVE_INFINITY) {
                    dSqrt = d2 - dFloatValue;
                } else if (dA >= 0.0d) {
                    dSqrt3 += Math.sqrt(1.0d / (Math.pow(dA, 2.0d) + 1.0d)) * dFloatValue;
                    dSqrt = (dFloatValue * Math.sqrt(Math.pow(dA, 2.0d) / (Math.pow(dA, 2.0d) + 1.0d))) + d2;
                } else {
                    it = it;
                    if (dA < 0.0d) {
                        dSqrt3 += Math.sqrt(1.0d / (Math.pow(dA, 2.0d) + 1.0d)) * dFloatValue;
                        dSqrt = d2 - (dFloatValue * Math.sqrt(Math.pow(dA, 2.0d) / (Math.pow(dA, 2.0d) + 1.0d)));
                    } else {
                        dSqrt = 0.0d;
                        dSqrt3 = 0.0d;
                    }
                }
                float f3 = (float) dSqrt3;
                fArr[2] = f3;
                float f4 = (float) dSqrt;
                fArr[3] = f4;
                if (!z2 && (iA = a(fArr[0], fArr[1], f3, f4, f)) != 0) {
                    return iA;
                }
                z2 = !z2;
                fArr[0] = fArr[2];
                fArr[1] = fArr[3];
                it = it;
            }
            float f5 = (float) dSqrt3;
            fArr[2] = f5;
            float f6 = (float) dSqrt;
            fArr[3] = f6;
            if (!z2) {
            }
            z2 = !z2;
            fArr[0] = fArr[2];
            fArr[1] = fArr[3];
            it = it;
        }
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawDashLine(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return drawDashLine(i, i2, i3, i4, i5, new int[]{i6, i7}, 2);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawDashLine(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        return drawDashLine(i, i2, i3, i4, i5, new int[]{i6, i7, i8, i9}, 4);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawBitmap(Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        if (bitmap != null && i3 >= 0 && i4 >= 0 && i5 <= 257 && i5 >= 0) {
            float fC = c(i3);
            float fC2 = c(i4);
            if (fC >= 0.0f && fC2 >= 0.0f) {
                float fA = a(fC, fC2, this.s);
                float fB = b(fC, fC2, this.s);
                if (fA >= 0.0f && fB >= 0.0f) {
                    if (fA <= 0.0f) {
                        fA = bitmap.getWidth();
                    }
                    if (fB <= 0.0f) {
                        fB = bitmap.getHeight();
                    }
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round((float) Math.ceil(fA)), Math.round((float) Math.ceil(fB)), false);
                    if (bitmapCreateScaledBitmap == null || bitmapCreateScaledBitmap.getWidth() <= 0 || bitmapCreateScaledBitmap.getHeight() <= 0) {
                        return 2;
                    }
                    if (i5 == 257) {
                        a(bitmapCreateScaledBitmap, c(i), c(i2), fC, fC2, this.j);
                    } else if (i5 == 256) {
                        Paint paint = new Paint();
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(0.0f);
                        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), Bitmap.Config.RGB_565);
                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, paint);
                        a(bitmapCreateBitmap, c(i), c(i2), fC, fC2, this.j);
                    } else {
                        Bitmap bitmapA = a(bitmapCreateScaledBitmap, i5);
                        if (bitmapA == null) {
                            return 2;
                        }
                        a(bitmapA, c(i), c(i2), fC, fC2, this.j);
                    }
                    return 0;
                }
            }
        }
        return 1;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawBitmap(Bitmap bitmap, int i, int i2, int i3, int i4) {
        return drawBitmap(bitmap, i, i2, i3, i4, 192);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawBitmap(Bitmap bitmap, int i, int i2) {
        return drawBitmap(bitmap, i, i2, 0, 0);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawBitmap(InputStream inputStream, int i, int i2, int i3, int i4, int i5) {
        if (inputStream == null) {
            return 1;
        }
        Bitmap bitmap = null;
        try {
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                if (bitmapDecodeStream == null) {
                    if (bitmapDecodeStream != null) {
                        bitmapDecodeStream.recycle();
                    }
                    return 7;
                }
                int iDrawBitmap = drawBitmap(bitmapDecodeStream, i, i2, i3, i4, i5);
                if (bitmapDecodeStream != null) {
                    bitmapDecodeStream.recycle();
                }
                return iDrawBitmap;
            } catch (Exception e) {
                e.printStackTrace();
                if (0 != 0) {
                    bitmap.recycle();
                }
                return 7;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                bitmap.recycle();
            }
            throw th;
        }
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawBitmap(InputStream inputStream, int i, int i2, int i3, int i4) {
        return drawBitmap(inputStream, i, i2, i3, i4, 192);
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int drawBitmap(InputStream inputStream, int i, int i2) {
        return drawBitmap(inputStream, i, i2, 0, 0);
    }

    private static Typeface a(String str) {
        String strA = h.a(str, 5601);
        if (strA == null) {
            return null;
        }
        try {
            return Typeface.createFromFile(strA);
        } catch (Throwable unused) {
            return null;
        }
    }

    private Paint c() {
        Typeface typefaceA;
        Paint paint = new Paint();
        String str = (String) this.c.get(IAtBitmap.DrawParamName.FONT_NAME);
        if (TextUtils.isEmpty(str)) {
            typefaceA = null;
        } else {
            if (str.indexOf(46) < 0) {
                str = str + ".ttf";
            }
            typefaceA = a(str);
        }
        if (typefaceA == null) {
            typefaceA = a("黑体.ttf");
        }
        if (typefaceA == null) {
            typefaceA = a("SIMHEI.ttf");
        }
        if (typefaceA == null) {
            typefaceA = a("FONT.ttf");
        }
        if (typefaceA == null) {
            typefaceA = Typeface.DEFAULT;
        }
        paint.setTypeface(typefaceA);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(false);
        paint.setSubpixelText(true);
        paint.setDither(true);
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    private int a(int i, int i2, int i3, int i4, int i5, String str) {
        if (i4 == 0 || i4 == 1 || i4 == 2 || i4 == 3) {
            i4 *= 90;
        } else if (i4 != 90 && i4 != 180 && i4 != 270) {
            return 1;
        }
        if (i <= 0 || i2 <= 0 || i3 < 0) {
            return 1;
        }
        if (i5 != 1 && i5 != 0) {
            return 1;
        }
        d();
        IDzPrinter iDzPrinter = this.b;
        if (iDzPrinter != null) {
            this.o = iDzPrinter.getPrinterInfo().deviceDPI;
        }
        this.l = i5;
        this.p = c(i2);
        this.q = c(i);
        this.k = i4;
        this.n = str;
        this.i = new Canvas();
        this.j = c();
        this.d = new LinkedList<>();
        this.m = c(i3);
        this.h = true;
        return 0;
    }

    private void d() {
        LinkedList<Bitmap> linkedList = this.d;
        if (linkedList != null) {
            if (!this.e) {
                Iterator<Bitmap> it = linkedList.iterator();
                while (it.hasNext()) {
                    it.next().recycle();
                }
            }
            this.d = null;
        }
        this.e = false;
        this.i = null;
        this.j = null;
        this.g = false;
        this.h = false;
    }

    private void e() {
        d();
        this.f = false;
    }

    private static Bitmap a(int i, int i2, Bitmap.Config config, int i3) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        new Canvas(bitmapCreateBitmap).drawColor(0);
        return bitmapCreateBitmap;
    }

    private void a(Bitmap bitmap, float f, float f2, float f3, float f4, Paint paint) {
        a(bitmap, f, f2, 0.0f, f3, f4, paint);
    }

    private void a(Bitmap bitmap, float f, float f2, float f3, float f4, float f5, Paint paint) {
        float fB;
        float fB2;
        if (bitmap == null) {
            return;
        }
        float fB3 = 0.0f;
        if (f4 <= 0.0f) {
            f4 = 0.0f;
        }
        if (f5 <= 0.0f) {
            f5 = 0.0f;
        }
        Bitmap bitmapB = b(bitmap, this.s);
        int i = this.s;
        if (i != 90) {
            if (i == 180) {
                fB2 = f + b(bitmapB.getWidth() + 0.0f, f4);
                f2 += a(bitmapB.getHeight() + 0.0f, f5);
            } else if (i != 270) {
                fB2 = f + b(bitmapB.getWidth() + 0.0f, f4);
                fB3 = a(bitmapB.getHeight() + 0.0f, f5);
            } else {
                fB2 = f + a(bitmapB.getWidth() + 0.0f, f4);
                fB3 = b(bitmapB.getHeight() + 0.0f, f5);
            }
            fB = f2 + fB3;
        } else {
            float fA = f + a(bitmapB.getWidth() + 0.0f, f4);
            fB = f2 + b(bitmapB.getHeight() + 0.0f, f5);
            fB2 = fA + 0.0f;
        }
        this.i.drawBitmap(bitmapB, fB2, fB, paint);
    }

    private int f() {
        LinkedList<Bitmap> linkedList = this.d;
        if (linkedList == null || linkedList.size() <= 0 || !this.g) {
            return startPage();
        }
        return 0;
    }

    @Override // com.dothantech.lpapi.IAtBitmap
    public final int measureFontHeight(String str, int i, int i2, int i3, int i4, int i5, float f) {
        double dCeil;
        if (TextUtils.isEmpty(str) || i3 < 0 || i4 < 0 || i5 <= 0) {
            return i5;
        }
        float fC = c(i3);
        float fC2 = c(i4);
        float fC3 = c(i5);
        float fA = a(fC, fC2, this.s);
        float fB = b(fC, fC2, this.s);
        Paint paintC = c();
        paintC.setStyle(Paint.Style.FILL);
        paintC.setTextSize(fC3);
        Paint.FontMetrics fontMetrics = paintC.getFontMetrics();
        float f2 = (fontMetrics.descent - fontMetrics.ascent) + ((fontMetrics.descent - fontMetrics.ascent) * f);
        List<String[]> listA = a(str, fA, paintC, false);
        while (fB > 0.0f && listA.size() * f2 > fB) {
            fC3 *= 0.95f;
            paintC.setTextSize(fC3);
            Paint.FontMetrics fontMetrics2 = paintC.getFontMetrics();
            f2 = (fontMetrics2.descent - fontMetrics2.ascent) + ((fontMetrics2.descent - fontMetrics2.ascent) * f);
            listA = a(str, fA, paintC, false);
        }
        if (this.l == 1) {
            dCeil = Math.ceil((fC3 / b()) * 100.0f);
        } else {
            dCeil = Math.ceil(fC3);
        }
        return (int) dCeil;
    }

    private <T extends com.dothantech.view.a.a> T a(Paint paint, String str, RectF rectF, int i, int i2) {
        return (T) a(paint, str, rectF, 0.0f, 0.0f, i, 0);
    }

    private <T extends com.dothantech.view.a.a> T a(Paint paint, String str, RectF rectF, float f, float f2, int i, int i2) {
        T t = (T) new com.dothantech.view.a.a(paint, str, 0.0f, 0.0f, 0.0f, false, i, i2, rectF.width(), rectF.height());
        t.a(this.i, paint, rectF.left, rectF.top);
        return t;
    }

    private int a(String str, int i, int i2, int i3, int i4, int i5, float f, boolean z, boolean z2) {
        float f2;
        float f3;
        float f4;
        float f5;
        int iF = f();
        if (iF != 0) {
            return iF;
        }
        float fMeasureText = 0.0f;
        float f6 = f < 0.0f ? 0.0f : f;
        int i6 = i5 <= 0 ? i4 : i5;
        if (TextUtils.isEmpty(str) || i3 < 0 || i4 < 0 || i6 <= 0) {
            return 1;
        }
        float fC = c(i3);
        float fC2 = c(i4);
        float fC3 = c(i6);
        float fA = a(fC, fC2, this.s);
        float fB = b(fC, fC2, this.s);
        this.j.setStyle(Paint.Style.FILL);
        this.j.setTextSize(fC3);
        Paint.FontMetrics fontMetrics = this.j.getFontMetrics();
        float f7 = (fontMetrics.descent - fontMetrics.ascent) + ((fontMetrics.descent - fontMetrics.ascent) * f6);
        Paint paint = this.j;
        List<String[]> listA = z2 ? a(str, fA, paint, z) : a(str, paint, Float.MAX_VALUE, z);
        while (fB > 0.0f && listA.size() * f7 > fB) {
            fC3 *= 0.95f;
            this.j.setTextSize(fC3);
            fontMetrics = this.j.getFontMetrics();
            f7 = (fontMetrics.descent - fontMetrics.ascent) + ((fontMetrics.descent - fontMetrics.ascent) * f6);
            Paint paint2 = this.j;
            listA = z2 ? a(str, fA, paint2, z) : a(str, paint2, Float.MAX_VALUE, z);
        }
        float fB2 = z ? b(str, this.j, fA) : 0.0f;
        if (fA <= 0.0f) {
            for (String[] strArr : listA) {
                float fMeasureText2 = (TextUtils.isEmpty(strArr[1]) ? 0.0f : this.j.measureText(strArr[1])) + fB2;
                if (fMeasureText2 > fA) {
                    fA = fMeasureText2;
                }
            }
        }
        float f8 = fA - fB2;
        if (fB <= 0.0f || listA.size() * f7 < fB) {
            fB = f7 * listA.size();
        }
        char c = 0;
        Bitmap bitmapA = a(Math.round((float) Math.ceil(fA)), Math.round((float) Math.ceil(fB)), Bitmap.Config.ARGB_8888, 0);
        Canvas canvas = new Canvas(bitmapA);
        if (!z2) {
            float fA2 = a(listA, this.j);
            if (fA2 > fA) {
                canvas.scale(fA / fA2, 1.0f);
            }
        }
        int i7 = 0;
        while (i7 < listA.size()) {
            String[] strArr2 = listA.get(i7);
            String str2 = strArr2[c];
            String str3 = strArr2[1];
            if (!TextUtils.isEmpty(str2)) {
                fMeasureText = this.j.measureText(str2);
            }
            float fMeasureText3 = this.j.measureText(str3);
            int i8 = this.t;
            if (i8 == 1) {
                f2 = 0.0f;
                if (fB2 > 0.0f) {
                    f4 = (fB2 - fMeasureText) / 2.0f;
                    f5 = fB2;
                } else {
                    f3 = ((f8 - fMeasureText3) / 2.0f) + fB2;
                    f5 = f3;
                    f4 = 0.0f;
                }
            } else if (i8 != 2) {
                f5 = fB2;
                f4 = 0.0f;
                f2 = 0.0f;
            } else {
                f2 = 0.0f;
                if (fB2 > 0.0f) {
                    f4 = fB2 - fMeasureText;
                    f5 = fB2;
                } else {
                    f3 = (fB2 + f8) - fMeasureText3;
                    f5 = f3;
                    f4 = 0.0f;
                }
            }
            if (f4 < f2) {
                f4 = 0.0f;
            }
            if (f5 < f2) {
                f5 = 0.0f;
            }
            if (!TextUtils.isEmpty(strArr2[0])) {
                canvas.drawText(strArr2[0], f4, (i7 * f7) - fontMetrics.ascent, this.j);
            }
            if (!TextUtils.isEmpty(strArr2[1])) {
                canvas.drawText(strArr2[1], f5, (i7 * f7) - fontMetrics.ascent, this.j);
            }
            i7++;
            fB2 = fB2;
            fMeasureText = 0.0f;
            c = 0;
        }
        a(bitmapA, c(i), c(i2), fC, fC2, this.j);
        this.j.setStyle(Paint.Style.STROKE);
        return 0;
    }

    private static float a(String str, Paint paint) {
        float fWidth;
        if (str == null) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (i >= str.length() - 1 && paint.getTextSkewX() < 0.0f && cCharAt != ' ') {
                Rect rect = new Rect();
                StringBuilder sb = new StringBuilder();
                sb.append(cCharAt);
                paint.getTextBounds(sb.toString(), 0, 1, rect);
                fWidth = rect.width() + 1;
            } else {
                float[] fArr = {0.0f};
                paint.getTextWidths(String.valueOf(cCharAt), fArr);
                fWidth = fArr[0];
            }
            f += fWidth;
        }
        return f;
    }

    private static float a(Iterable<String[]> iterable, Paint paint) {
        if (iterable == null) {
            return 0.0f;
        }
        float f = 0.0f;
        float f2 = 0.0f;
        for (String[] strArr : iterable) {
            if (strArr != null) {
                String str = strArr.length > 0 ? strArr[0] : "";
                String str2 = strArr.length > 1 ? strArr[1] : "";
                float fMeasureText = TextUtils.isEmpty(str) ? 0.0f : paint.measureText(str);
                if (fMeasureText > f) {
                    f = fMeasureText;
                }
                float fMeasureText2 = TextUtils.isEmpty(str2) ? 0.0f : paint.measureText(str2);
                if (fMeasureText2 > f2) {
                    f2 = fMeasureText2;
                }
            }
        }
        return f + f2;
    }

    private static float b(String str, Paint paint) {
        if (str == null) {
            return 0.0f;
        }
        Paint paint2 = new Paint(paint);
        float textSkewX = 0.0f;
        char c = ' ';
        boolean z = false;
        float fWidth = 0.0f;
        float f = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\\' && !z) {
                z = true;
            } else if (z) {
                if (a(cCharAt)) {
                    if (textSkewX < 0.0f && c != ' ' && (cCharAt == 'r' || cCharAt == 'R')) {
                        Rect rect = new Rect();
                        StringBuilder sb = new StringBuilder();
                        sb.append(c);
                        paint2.getTextBounds(sb.toString(), 0, 1, rect);
                        fWidth = (fWidth - f) + rect.width();
                        c = ' ';
                    }
                    a(cCharAt, paint);
                    z = false;
                } else {
                    z = false;
                    float[] fArr = {0.0f};
                    paint.getTextWidths(String.valueOf(cCharAt), fArr);
                    f = fArr[0];
                    fWidth += f;
                    textSkewX = paint.getTextSkewX();
                    paint2 = new Paint(paint);
                    c = cCharAt;
                }
            } else {
                float[] fArr2 = {0.0f};
                paint.getTextWidths(String.valueOf(cCharAt), fArr2);
                f = fArr2[0];
                fWidth += f;
                textSkewX = paint.getTextSkewX();
                paint2 = new Paint(paint);
                c = cCharAt;
            }
        }
        if (textSkewX >= 0.0f || c == ' ') {
            return fWidth;
        }
        Rect rect2 = new Rect();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c);
        paint.getTextBounds(sb2.toString(), 0, 1, rect2);
        return (fWidth - f) + rect2.width() + 1;
    }

    private static void a(char c, Paint paint) {
        if (c != 'B') {
            if (c != 'I') {
                if (c != 'U') {
                    if (c != 'b') {
                        if (c != 'i') {
                            if (c != 'u') {
                                if (c != 'R') {
                                    if (c != 'S') {
                                        if (c != 'r') {
                                            if (c != 's') {
                                                return;
                                            }
                                        }
                                    }
                                    paint.setStrikeThruText(true);
                                    return;
                                }
                                paint.setFakeBoldText(false);
                                paint.setTextSkewX(0.0f);
                                paint.setStrikeThruText(false);
                                paint.setUnderlineText(false);
                                return;
                            }
                        }
                    }
                }
                paint.setUnderlineText(true);
                return;
            }
            paint.setTextSkewX(-0.6f);
            return;
        }
        paint.setFakeBoldText(true);
    }

    private static String[] a(String str, Paint paint, float f) {
        String[] strArr = {"", str};
        int iIndexOf = str.indexOf(58);
        int iIndexOf2 = str.indexOf(65306);
        if (iIndexOf <= 0 || iIndexOf2 <= 0 ? iIndexOf <= 0 : iIndexOf > iIndexOf2) {
            iIndexOf = iIndexOf2;
        }
        if (iIndexOf > 0) {
            int i = iIndexOf + 1;
            String strSubstring = str.substring(0, i);
            if (f <= 0.0f || paint.measureText(strSubstring) < f) {
                strArr[0] = str.substring(0, i);
                strArr[1] = str.substring(i);
            }
        }
        return strArr;
    }

    private static List<String[]> a(String str, Paint paint, float f, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : str.split("\n")) {
            if (z) {
                arrayList.add(a(str2, paint, f));
            } else {
                arrayList.add(new String[]{"", str2});
            }
        }
        return arrayList;
    }

    private static float b(String str, Paint paint, float f) {
        float f2 = 0.0f;
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        Iterator<String[]> it = a(str, paint, f, true).iterator();
        while (it.hasNext()) {
            float fMeasureText = paint.measureText(it.next()[0]);
            if (fMeasureText > f2) {
                f2 = fMeasureText;
            }
        }
        return f2;
    }

    private static List<String[]> a(String str, float f, Paint paint, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f <= 0.0f) {
            f = Float.MAX_VALUE;
        }
        float fB = z ? f - b(str, paint, f) : f;
        List<String[]> listA = a(str, paint, f, z);
        ArrayList arrayList = new ArrayList();
        for (String[] strArr : listA) {
            int i = 0;
            String str2 = strArr[0];
            String str3 = strArr[1];
            String str4 = str2;
            int i2 = 0;
            while (i < str3.length()) {
                int i3 = i + 1;
                if (paint.measureText(str3.substring(i2, i3)) > fB) {
                    arrayList.add(new String[]{str4, str3.substring(i2, i)});
                    str4 = "";
                    i2 = i;
                }
                i = i3;
            }
            arrayList.add(new String[]{str4, str3.substring(i2)});
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009e  */
    private static List<String> a(String str, float f, Paint paint) {
        float[] fArr;
        if (str == null) {
            return null;
        }
        Paint paint2 = new Paint(paint);
        ArrayList arrayList = new ArrayList();
        String str2 = "";
        boolean z = false;
        boolean z2 = true;
        float textSize = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                if ((str2 != null && !str2.equalsIgnoreCase("")) || z2) {
                    arrayList.add(str2);
                }
                str2 = "";
                z2 = true;
                textSize = 0.0f;
            } else {
                if (cCharAt == '\\' && !z) {
                    str2 = str2 + cCharAt;
                    z = true;
                } else if (z) {
                    if (a(cCharAt)) {
                        str2 = str2 + cCharAt;
                        if (paint2.getTextSkewX() < 0.0f && (cCharAt == 'r' || cCharAt == 'R')) {
                            textSize += paint2.getTextSize() * Math.abs(paint2.getTextSkewX());
                        }
                        a(cCharAt, paint2);
                        z = false;
                    } else {
                        z = false;
                        fArr = new float[]{0.0f};
                        paint2.getTextWidths(String.valueOf(cCharAt), fArr);
                        if (fArr[0] + textSize > f) {
                            if (str2 != null) {
                                arrayList.add(str2);
                            }
                            str2 = "";
                            textSize = 0.0f;
                        }
                        str2 = str2 + cCharAt;
                        textSize += fArr[0];
                    }
                } else {
                    fArr = new float[]{0.0f};
                    paint2.getTextWidths(String.valueOf(cCharAt), fArr);
                    if (fArr[0] + textSize > f) {
                        if (str2 != null && !str2.equalsIgnoreCase("")) {
                            arrayList.add(str2);
                        }
                        str2 = "";
                        textSize = 0.0f;
                    }
                    str2 = str2 + cCharAt;
                    textSize += fArr[0];
                }
                z2 = false;
            }
        }
        if (str2 != null && !str2.equalsIgnoreCase("")) {
            arrayList.add(str2);
        }
        return arrayList;
    }

    private float a(float f, float f2) {
        int i;
        int i2;
        int i3 = this.u;
        if (i3 == 1) {
            return (f2 - f) / 2.0f;
        }
        if (i3 == 2 ? (i = this.s) == 0 || i == 270 : (i2 = this.s) == 90 || i2 == 180) {
            return f2 - f;
        }
        return 0.0f;
    }

    private float b(float f, float f2) {
        int i;
        int i2;
        int i3 = this.t;
        if (i3 == 1) {
            return (f2 - f) / 2.0f;
        }
        if (i3 == 2 ? (i = this.s) == 0 || i == 90 : (i2 = this.s) == 180 || i2 == 270) {
            return f2 - f;
        }
        return 0.0f;
    }

    private int a(int i) {
        if (this.v != 0) {
            return i / 2;
        }
        return 0;
    }

    private int b(int i) {
        return this.v != 0 ? -(i / 2) : -i;
    }

    private int a(float f, float f2, float f3, float f4, float f5) {
        if (f5 < 0.0f) {
            return 1;
        }
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(f5);
        if (this.v == 0 || f == f3) {
            this.i.drawLine(f, f2, f3, f4, this.j);
        } else {
            float[] fArr = {f, f2, f3, f4};
            a(a(f, f2, f3, f4), fArr, f5);
            this.i.drawLine(fArr[0], fArr[1], fArr[2], fArr[3], this.j);
        }
        return 0;
    }

    private static void a(double d, float[] fArr, float f) {
        float f2 = f / 2.0f;
        if (d > 0.0d) {
            double dSqrt = (1.0d / Math.sqrt(Math.pow(d, 2.0d) + 1.0d)) * ((double) f2);
            double d2 = d * dSqrt;
            fArr[0] = (float) (((double) fArr[0]) - d2);
            fArr[1] = (float) (((double) fArr[1]) + dSqrt);
            fArr[2] = (float) (((double) fArr[2]) - d2);
            fArr[3] = (float) (((double) fArr[3]) + dSqrt);
            return;
        }
        if (d < 0.0d) {
            double dSqrt2 = (1.0d / Math.sqrt(Math.pow(d, 2.0d) + 1.0d)) * ((double) f2);
            double dAbs = Math.abs(d) * dSqrt2;
            fArr[0] = (float) (((double) fArr[0]) + dAbs);
            fArr[1] = (float) (((double) fArr[1]) + dSqrt2);
            fArr[2] = (float) (((double) fArr[2]) + dAbs);
            fArr[3] = (float) (((double) fArr[3]) + dSqrt2);
            return;
        }
        fArr[1] = fArr[1] + f2;
        fArr[3] = fArr[3] + f2;
    }

    private static Bitmap a(Bitmap bitmap, int i) {
        if (bitmap == null || bitmap.getHeight() <= 0 || bitmap.getWidth() <= 0) {
            return null;
        }
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int[] iArr = new int[width * height];
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int pixel = bitmap.getPixel(i3, i2);
                iArr[(width * i2) + i3] = ((((double) Color.red(pixel)) * 0.3d) + (((double) Color.green(pixel)) * 0.59d)) + (((double) Color.blue(pixel)) * 0.11d) >= ((double) i) ? -1 : -16777216;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    private int c(int i) {
        return this.l == 1 ? (int) Math.ceil((i / 100.0f) * b()) : i;
    }

    private int a(float f) {
        if (this.l == 1) {
            return Math.round((float) Math.ceil((f / b()) * 100.0f));
        }
        return Math.round((float) Math.ceil(f));
    }

    private static Bitmap b(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        if (i != 0) {
            Matrix matrix = new Matrix();
            matrix.setRotate(i, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Paint paint = new Paint();
                paint.setColor(-16777216);
                new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
                return bitmapCreateBitmap2;
            } catch (OutOfMemoryError unused) {
                return null;
            }
        }
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Paint paint2 = new Paint();
        paint2.setColor(-16777216);
        new Canvas(bitmapCreateBitmap3).drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        return bitmapCreateBitmap3;
    }
}
