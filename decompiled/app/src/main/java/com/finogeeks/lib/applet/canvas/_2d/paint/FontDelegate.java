package com.finogeeks.lib.applet.canvas._2d.paint;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.TypedValue;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.e.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FontDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u00011BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\rJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\rJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\rJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\rJ\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\rJ\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\rJ`\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b'\u0010(R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b+\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b.\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b/\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b0\u0010\r¨\u00062"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/_2d/paint/FontDelegate;", "", "", "style", "variant", "weight", "stretch", "size", "lineHeight", "family", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/canvas/_2d/paint/FontDelegate;", "Landroid/content/Context;", f.X, "", "getTextSize", "(Landroid/content/Context;)F", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "toFont", "(Landroid/content/Context;)Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "Landroid/graphics/Typeface;", "toTypeface", "(Landroid/content/Context;)Landroid/graphics/Typeface;", "Ljava/lang/String;", "getFamily", "getLineHeight", "getSize", "getStretch", "getStyle", "getVariant", "getWeight", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class FontDelegate {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    public static final a p = new a(null);
    private static final FontDelegate h = new FontDelegate("normal", "normal", "normal", null, "10px", null, "sans-serif");
    private static final Regex i = new Regex("normal|italic|oblique");
    private static final Regex j = new Regex("normal|small-caps");
    private static final Regex k = new Regex("normal|bold|100|200|300|400|500|600|700|800|900");
    private static final Regex l = new Regex("normal|ultra-condensed|extra-condensed|condensed|semi-condensed|semi-expanded|expanded|extra-expanded|ultra-expanded");
    private static final Regex m = new Regex("\\d+(\\.\\d+)?(px|em|rem|%)");
    private static final Regex n = new Regex("\\d+(\\.\\d+)?(px|em|rem|%)|normal");
    private static final Regex o = new Regex(".+");

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.b.e.a$a */
    /* JADX INFO: compiled from: FontDelegate.kt */
    public static final class a {
        private a() {
        }

        public final FontDelegate a() {
            return FontDelegate.h;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FontDelegate a(String font) {
            Intrinsics.checkParameterIsNotNull(font, "font");
            String str = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            String str7 = null;
            for (String str8 : StringsKt.split$default((CharSequence) font, new String[]{" "}, false, 0, 6, (Object) null)) {
                if (FontDelegate.i.matches(str8)) {
                    str = str8;
                } else if (FontDelegate.j.matches(str8)) {
                    str2 = str8;
                } else if (FontDelegate.k.matches(str8)) {
                    str3 = str8;
                } else if (FontDelegate.l.matches(str8)) {
                    str4 = str8;
                } else if (FontDelegate.m.matches(str8)) {
                    str5 = str8;
                } else if (FontDelegate.n.matches(str8)) {
                    str6 = str8;
                } else if (FontDelegate.o.matches(str8)) {
                    str7 = str8;
                }
            }
            return (str5 == null || str7 == null) ? a() : new FontDelegate(str, str2, str3, str4, str5, str6, str7);
        }
    }

    public FontDelegate(String str, String str2, String str3, String str4, String size, String str5, String family) {
        Intrinsics.checkParameterIsNotNull(size, "size");
        Intrinsics.checkParameterIsNotNull(family, "family");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = size;
        this.f = str5;
        this.g = family;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontDelegate)) {
            return false;
        }
        FontDelegate fontDelegate = (FontDelegate) other;
        return Intrinsics.areEqual(this.a, fontDelegate.a) && Intrinsics.areEqual(this.b, fontDelegate.b) && Intrinsics.areEqual(this.c, fontDelegate.c) && Intrinsics.areEqual(this.d, fontDelegate.d) && Intrinsics.areEqual(this.e, fontDelegate.e) && Intrinsics.areEqual(this.f, fontDelegate.f) && Intrinsics.areEqual(this.g, fontDelegate.g);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.g;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "FontDelegate(style=" + this.a + ", variant=" + this.b + ", weight=" + this.c + ", stretch=" + this.d + ", size=" + this.e + ", lineHeight=" + this.f + ", family=" + this.g + ")";
    }

    public final float a(Context context) {
        String value;
        Intrinsics.checkParameterIsNotNull(context, "context");
        try {
            int i2 = 2;
            MatchResult matchResultFind$default = Regex.find$default(new Regex("\\d+(\\.\\d+)?"), this.e, 0, 2, null);
            if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null) {
                value = "10";
            }
            String str = value;
            float f = Float.parseFloat(str);
            String strReplace$default = StringsKt.replace$default(this.e, str, "", false, 4, (Object) null);
            if (strReplace$default.hashCode() == 3592 && strReplace$default.equals("px")) {
                i2 = 0;
            }
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            return TypedValue.applyDimension(i2, f, resources.getDisplayMetrics());
        } catch (NumberFormatException unused) {
            FLog.d$default("FontDelegate", "getTextSize(0) size=" + this.e, null, 4, null);
            return 0.0f;
        }
    }

    public final IWebPaint.a b(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new IWebPaint.a(c(context), a(context));
    }

    public final Typeface c(Context context) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (StringsKt.endsWith$default(this.g, ".ttf", false, 2, (Object) null) || StringsKt.endsWith$default(this.g, ".otf", false, 2, (Object) null)) {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/" + this.g);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreateFromAsset, "Typeface.createFromAsset….assets, \"fonts/$family\")");
            return typefaceCreateFromAsset;
        }
        if (Intrinsics.areEqual(this.a, "italic") && (str3 = this.c) != null && u.a((CharSequence) str3)) {
            Typeface typefaceCreate = Typeface.create(Typeface.create(this.g, 2), Integer.parseInt(this.c));
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate, "Typeface.create(Typeface….ITALIC), weight.toInt())");
            return typefaceCreate;
        }
        if (Intrinsics.areEqual(this.a, "italic") && Intrinsics.areEqual(this.c, "bold")) {
            Typeface typefaceCreate2 = Typeface.create(this.g, 3);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate2, "Typeface.create(family, Typeface.BOLD_ITALIC)");
            return typefaceCreate2;
        }
        if (Intrinsics.areEqual(this.a, "italic") && Intrinsics.areEqual(this.c, "normal")) {
            Typeface typefaceCreate3 = Typeface.create(this.g, 2);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate3, "Typeface.create(family, Typeface.ITALIC)");
            return typefaceCreate3;
        }
        if (Intrinsics.areEqual(this.a, "italic") && this.c == null) {
            Typeface typefaceCreate4 = Typeface.create(this.g, 2);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate4, "Typeface.create(family, Typeface.ITALIC)");
            return typefaceCreate4;
        }
        if (Intrinsics.areEqual(this.a, "normal") && (str2 = this.c) != null && u.a((CharSequence) str2)) {
            Typeface typefaceCreate5 = Typeface.create(Typeface.create(this.g, 0), Integer.parseInt(this.c));
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate5, "Typeface.create(Typeface….NORMAL), weight.toInt())");
            return typefaceCreate5;
        }
        if (Intrinsics.areEqual(this.a, "normal") && Intrinsics.areEqual(this.c, "bold")) {
            Typeface typefaceCreate6 = Typeface.create(this.g, 1);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate6, "Typeface.create(family, Typeface.BOLD)");
            return typefaceCreate6;
        }
        if (Intrinsics.areEqual(this.a, "normal") && Intrinsics.areEqual(this.c, "normal")) {
            Typeface typefaceCreate7 = Typeface.create(this.g, 0);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate7, "Typeface.create(family, Typeface.NORMAL)");
            return typefaceCreate7;
        }
        if (Intrinsics.areEqual(this.a, "normal") && this.c == null) {
            Typeface typefaceCreate8 = Typeface.create(this.g, 0);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate8, "Typeface.create(family, Typeface.NORMAL)");
            return typefaceCreate8;
        }
        if (this.a == null && (str = this.c) != null && u.a((CharSequence) str)) {
            Typeface typefaceCreate9 = Typeface.create(Typeface.create(this.g, 0), Integer.parseInt(this.c));
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate9, "Typeface.create(Typeface….NORMAL), weight.toInt())");
            return typefaceCreate9;
        }
        if (this.a == null && Intrinsics.areEqual(this.c, "bold")) {
            Typeface typefaceCreate10 = Typeface.create(this.g, 1);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate10, "Typeface.create(family, Typeface.BOLD)");
            return typefaceCreate10;
        }
        if (this.a == null && Intrinsics.areEqual(this.c, "normal")) {
            Typeface typefaceCreate11 = Typeface.create(this.g, 0);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate11, "Typeface.create(family, Typeface.NORMAL)");
            return typefaceCreate11;
        }
        if (this.a == null && this.c == null) {
            Typeface typefaceCreate12 = Typeface.create(this.g, 0);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate12, "Typeface.create(family, Typeface.NORMAL)");
            return typefaceCreate12;
        }
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkExpressionValueIsNotNull(typeface, "Typeface.DEFAULT");
        return typeface;
    }
}
