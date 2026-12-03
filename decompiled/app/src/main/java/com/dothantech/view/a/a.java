package com.dothantech.view.a;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ScaleXSpan;
import com.dothantech.common.ab;
import com.dothantech.data.DzTagObject;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.Typography;

/* JADX INFO: compiled from: TextLayout.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private ArrayList<C0012a> a = new ArrayList<>();
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private float g;
    private float h;

    /* JADX WARN: Code duplicated, block: B:109:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:143:0x0270 A[LOOP:7: B:141:0x026a->B:143:0x0270, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x027a  */
    /* JADX WARN: Code duplicated, block: B:146:0x027d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0283  */
    /* JADX WARN: Code duplicated, block: B:150:0x028a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x028c  */
    /* JADX WARN: Code duplicated, block: B:153:0x028f  */
    /* JADX WARN: Code duplicated, block: B:155:0x0297  */
    /* JADX WARN: Code duplicated, block: B:156:0x029a  */
    /* JADX WARN: Code duplicated, block: B:158:0x02af A[LOOP:8: B:157:0x02ad->B:158:0x02af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:160:0x02c2 A[PHI: r1
  0x02c2: PHI (r1v7 float) = (r1v6 float), (r1v20 float) binds: [B:149:0x0288, B:155:0x0297] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:161:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x0133  */
    /* JADX WARN: Code duplicated, block: B:83:0x015f  */
    public a(Paint paint, String str, float f, float f2, float f3, boolean z, int i, int i2, float f4, float f5) {
        float f6;
        float f7;
        float size;
        int size2;
        Iterator<C0012a> it;
        TextPaint textPaint = paint instanceof TextPaint ? (TextPaint) paint : new TextPaint(paint);
        boolean z2 = f4 >= 0.001f && f4 <= Float.MAX_VALUE;
        float f8 = z2 ? f4 : Float.MAX_VALUE;
        if (z2) {
            Math.ceil(f4);
        }
        boolean z3 = f5 >= 0.001f && f5 <= Float.MAX_VALUE;
        float f9 = z3 ? f5 : Float.MAX_VALUE;
        boolean z4 = f2 >= 0.001f && f2 <= Float.MAX_VALUE;
        float f10 = z4 ? f2 : 0.0f;
        boolean z5 = f3 >= 0.001f && f3 <= Float.MAX_VALUE;
        float f11 = z5 ? f3 : 0.0f;
        CharSequence[] charSequenceArrA = a(str);
        TextDirectionHeuristic[] textDirectionHeuristicArr = new TextDirectionHeuristic[charSequenceArrA.length];
        int length = charSequenceArrA.length - 1;
        while (length >= 0) {
            CharSequence charSequence = charSequenceArrA[length];
            if (!TextUtils.isEmpty(charSequence)) {
                textDirectionHeuristicArr[length] = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(charSequence, 0, charSequence.length()) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
            length--;
            f9 = f9;
        }
        float f12 = f9;
        textPaint.getTextSize();
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float fA = a(textPaint);
        float fMeasureText = textPaint.measureText(new char[]{Typography.nbsp}, 0, 1);
        charSequenceArrA = z4 ? a(charSequenceArrA, f10 / fMeasureText) : charSequenceArrA;
        int i3 = 0;
        while (i3 < charSequenceArrA.length) {
            this.a.add(new C0012a(this, textDirectionHeuristicArr[i3], charSequenceArrA[i3]));
            i3++;
            textDirectionHeuristicArr = textDirectionHeuristicArr;
        }
        for (C0012a c0012a : this.a) {
            c0012a.f = fA;
            if (!TextUtils.isEmpty(c0012a.a)) {
                if (!(c0012a.a instanceof String)) {
                    int length2 = c0012a.a.length();
                    if (c0012a.a.charAt(0) != 160) {
                        int i4 = length2 - 1;
                        if (c0012a.a.charAt(i4) == 160) {
                            c0012a.a = c0012a.a.subSequence(0, i4);
                        }
                        if (c0012a.a.length() <= 1) {
                            c0012a.a = c0012a.a.toString();
                        }
                    } else if (length2 >= 2) {
                        int i5 = length2 - 1;
                        if (c0012a.a.charAt(i5) == 160) {
                            c0012a.a = c0012a.a.subSequence(1, i5);
                        } else {
                            c0012a.a = c0012a.a.subSequence(1, length2);
                        }
                    } else {
                        c0012a.a = c0012a.a.subSequence(1, length2);
                    }
                    if (c0012a.a.length() <= 1) {
                        c0012a.a = c0012a.a.toString();
                    }
                }
                c0012a.e = Layout.getDesiredWidth(c0012a.a, textPaint);
            }
        }
        float f13 = 0.0f;
        for (C0012a c0012a2 : this.a) {
            if (f13 < c0012a2.e) {
                f13 = c0012a2.e;
            }
        }
        float size3 = fA * this.a.size();
        if (z5 && this.a.size() > 1) {
            size3 += (this.a.size() - 1) * f11;
            for (int size4 = this.a.size() - 2; size4 >= 0; size4--) {
                this.a.get(size4).f += f11;
            }
        }
        this.d = textPaint.getTextSize();
        this.g = f13;
        this.h = size3;
        if (!z2) {
            this.b = 1.0f;
        } else {
            if (f13 > f8) {
                this.b = f8 / f13;
            } else {
                this.b = 1.0f;
            }
            if (!z3) {
                this.c = 1.0f;
            } else if (size3 > f12) {
                this.c = f12 / size3;
            } else {
                this.c = 1.0f;
                size3 = f12;
            }
            if (!z2) {
                if (i != 0 || i == 1 || i == 2) {
                    it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().a(f8, i);
                    }
                } else if (i == 3) {
                    for (C0012a c0012a3 : this.a) {
                        int iB = ab.b(c0012a3.a);
                        if (iB > 1) {
                            for (float f14 = (f8 - c0012a3.e) / (c0012a3.a instanceof SpannableString ? iB / 2 : iB - 1); f14 > 0.0f; f14 -= 0.5f) {
                                c0012a3.a = a(c0012a3.a, (f10 + f14) / fMeasureText);
                                c0012a3.e = Layout.getDesiredWidth(c0012a3.a, textPaint);
                                if (c0012a3.e <= f8) {
                                    break;
                                }
                            }
                            c0012a3.a(f8, 3);
                        } else {
                            c0012a3.a(f8, 1);
                        }
                    }
                }
            }
            if (z3) {
                f7 = this.h;
                if (size3 <= f7) {
                    f6 = 0.0f;
                } else if (i2 == 1) {
                    f6 = (size3 - f7) / 2.0f;
                } else if (i2 != 2) {
                    if (i2 == 3) {
                        if (this.a.size() <= 1) {
                            f7 = this.h;
                            f6 = (size3 - f7) / 2.0f;
                        } else {
                            size = (size3 - this.h) / (this.a.size() - 1);
                            for (size2 = this.a.size() - 2; size2 >= 0; size2--) {
                                this.a.get(size2).f += size;
                            }
                        }
                    }
                    f6 = 0.0f;
                } else {
                    f6 = size3 - f7;
                }
            } else {
                f6 = 0.0f;
            }
            this.e = f6;
            this.f = -fontMetrics.ascent;
        }
        f8 = f13;
        if (!z3) {
            this.c = 1.0f;
        } else if (size3 > f12) {
            this.c = f12 / size3;
        } else {
            this.c = 1.0f;
            size3 = f12;
        }
        if (!z2) {
            if (i != 0) {
            }
            it = this.a.iterator();
            while (it.hasNext()) {
                it.next().a(f8, i);
            }
        }
        if (z3) {
            f7 = this.h;
            if (size3 <= f7) {
                f6 = 0.0f;
            } else if (i2 == 1) {
                f6 = (size3 - f7) / 2.0f;
            } else if (i2 != 2) {
                if (i2 == 3) {
                    if (this.a.size() <= 1) {
                        f7 = this.h;
                        f6 = (size3 - f7) / 2.0f;
                    } else {
                        size = (size3 - this.h) / (this.a.size() - 1);
                        while (size2 >= 0) {
                            this.a.get(size2).f += size;
                        }
                    }
                }
                f6 = 0.0f;
            } else {
                f6 = size3 - f7;
            }
        } else {
            f6 = 0.0f;
        }
        this.e = f6;
        this.f = -fontMetrics.ascent;
    }

    /* JADX INFO: renamed from: com.dothantech.view.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TextLayout.java */
    class C0012a {
        CharSequence a;
        boolean b;
        TextDirectionHeuristic c;
        float d;
        float e;
        float f;
        float g;

        C0012a(a aVar, TextDirectionHeuristic textDirectionHeuristic, CharSequence charSequence) {
            this.c = textDirectionHeuristic;
            this.a = charSequence;
        }

        final void a(float f, int i) {
            this.d = 0.0f;
            this.b = false;
            float f2 = this.e;
            if (f2 < 0.001f) {
                return;
            }
            if (i == 0) {
                if (f2 >= 0.001f + f) {
                    this.g = f / f2;
                    this.b = true;
                    return;
                }
                return;
            }
            if (i == 1) {
                if (f2 >= 0.001f + f) {
                    this.g = f / f2;
                    this.b = true;
                    return;
                } else {
                    this.d = (f - f2) / 2.0f;
                    return;
                }
            }
            if (i != 2) {
                if (i == 3 && Math.abs(f2 - f) >= 0.001f) {
                    this.g = f / this.e;
                    this.b = true;
                    return;
                }
                return;
            }
            if (f2 >= 0.001f + f) {
                this.g = f / f2;
                this.b = true;
            } else {
                this.d = f - f2;
            }
        }
    }

    public static float a(Paint paint) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return fontMetrics.descent - fontMetrics.ascent;
    }

    private static StaticLayout a(CharSequence charSequence, TextPaint textPaint, int i, TextDirectionHeuristic textDirectionHeuristic) {
        return a(charSequence, 0, charSequence.length(), textPaint, i, textDirectionHeuristic);
    }

    private static StaticLayout a(CharSequence charSequence, int i, int i2, TextPaint textPaint, int i3, TextDirectionHeuristic textDirectionHeuristic) {
        if (Build.VERSION.SDK_INT >= 23) {
            return StaticLayout.Builder.obtain(charSequence, i, i2, textPaint, i3).setBreakStrategy(1).setIncludePad(false).setTextDirection(textDirectionHeuristic).build();
        }
        try {
            return (StaticLayout) StaticLayout.class.getConstructor(CharSequence.class, Integer.class, Integer.class, TextPaint.class, Integer.class, Layout.Alignment.class, TextDirectionHeuristic.class, Float.class, Float.class, Boolean.class).newInstance(charSequence, Integer.valueOf(i), Integer.valueOf(i2), textPaint, Integer.valueOf(i3), Layout.Alignment.ALIGN_NORMAL, textDirectionHeuristic, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.FALSE);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return new StaticLayout(charSequence, i, i2, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return new StaticLayout(charSequence, i, i2, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return new StaticLayout(charSequence, i, i2, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        } catch (SecurityException e4) {
            e4.printStackTrace();
            return new StaticLayout(charSequence, i, i2, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
            return new StaticLayout(charSequence, i, i2, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
    }

    public static String[] a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new String[]{null};
        }
        String strReplace = str.replace("\r\r\n", "\n").replace(DzTagObject.XmlSerializerNewLine, "\n").replace("\r", "\n");
        boolean zEndsWith = strReplace.endsWith("\n");
        if (zEndsWith) {
            strReplace = strReplace + " ";
        }
        String[] strArrA = ab.a(strReplace, (CharSequence) "\n");
        if (strArrA == null) {
            return new String[]{null};
        }
        if (zEndsWith && strArrA.length > 0 && strArrA[strArrA.length - 1].equals(" ")) {
            strArrA[strArrA.length - 1] = "";
        }
        return strArrA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.text.SpannableString] */
    private static CharSequence a(CharSequence charSequence, float f) {
        if (charSequence != 0 && charSequence.length() > 1) {
            int length = charSequence.length();
            StringBuffer stringBuffer = new StringBuffer(length << 1);
            int i = 0;
            while (i < length) {
                if (charSequence.charAt(i) != 160) {
                    if (stringBuffer.length() > 0) {
                        stringBuffer.append(Typography.nbsp);
                    }
                    stringBuffer.append(charSequence.charAt(i));
                    if (Character.charCount(ab.a((CharSequence) charSequence, i)) > 1) {
                        i++;
                        stringBuffer.append(charSequence.charAt(i));
                    }
                }
                i++;
            }
            charSequence = new SpannableString(stringBuffer);
            int length2 = stringBuffer.length();
            for (int i2 = 0; i2 < length2; i2++) {
                if (stringBuffer.charAt(i2) == 160) {
                    charSequence.setSpan(new ScaleXSpan(f), i2, i2 + 1, 17);
                }
            }
        }
        return charSequence;
    }

    private CharSequence[] a(CharSequence[] charSequenceArr, float f) {
        int length = charSequenceArr.length;
        CharSequence[] charSequenceArr2 = new CharSequence[length];
        for (int i = 0; i < length; i++) {
            charSequenceArr2[i] = a(charSequenceArr[i], f);
        }
        return charSequenceArr2;
    }

    public final void a(Canvas canvas, Paint paint, float f, float f2) {
        Iterator<C0012a> it = this.a.iterator();
        while (it.hasNext()) {
            if (!TextUtils.isEmpty(it.next().a)) {
                int iSave = canvas.save();
                try {
                    TextPaint textPaint = paint instanceof TextPaint ? (TextPaint) paint : new TextPaint(paint);
                    textPaint.setAntiAlias(true);
                    textPaint.setTextSize(this.d);
                    textPaint.setStyle(Paint.Style.FILL);
                    canvas.scale(this.b, this.c, 0.0f, 0.0f);
                    float f3 = f2 + this.e;
                    for (C0012a c0012a : this.a) {
                        if (!TextUtils.isEmpty(c0012a.a)) {
                            if (c0012a.a instanceof String) {
                                if (c0012a.b) {
                                    canvas.scale(c0012a.g, 1.0f, 0.0f, 0.0f);
                                    canvas.drawText(c0012a.a.toString(), (c0012a.d + f) / (this.b * c0012a.g), this.f + f3, textPaint);
                                    canvas.scale(1.0f / c0012a.g, 1.0f, 0.0f, 0.0f);
                                } else {
                                    canvas.drawText(c0012a.a.toString(), (c0012a.d + f) / this.b, this.f + f3, textPaint);
                                }
                            } else {
                                float f4 = (c0012a.d + f) / this.b;
                                canvas.translate(f4, f3);
                                int iCeil = (int) Math.ceil(c0012a.e / this.b);
                                if (c0012a.b) {
                                    canvas.scale(c0012a.g, 1.0f, 0.0f, 0.0f);
                                    a(c0012a.a, textPaint, iCeil, c0012a.c).draw(canvas);
                                    canvas.scale(1.0f / c0012a.g, 1.0f, 0.0f, 0.0f);
                                } else {
                                    a(c0012a.a, textPaint, iCeil, c0012a.c).draw(canvas);
                                }
                                canvas.translate(-f4, -f3);
                            }
                        }
                        f3 += c0012a.f;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                } finally {
                    canvas.restoreToCount(iSave);
                }
            }
        }
    }
}
