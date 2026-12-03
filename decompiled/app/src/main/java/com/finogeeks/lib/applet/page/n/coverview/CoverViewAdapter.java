package com.finogeeks.lib.applet.page.n.coverview;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.w;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.Label;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.umeng.analytics.pro.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CoverViewAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001#B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/CoverViewAdapter;", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverAdapter;", "Landroid/content/Context;", f.X, "Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "iCover", "Landroid/widget/FrameLayout;", "coverView", "<init>", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/page/components/coverview/ICover;Landroid/widget/FrameLayout;)V", "contentView", "", "addContent", "(Landroid/widget/FrameLayout;)V", "", "getMaxLineHeight", "()Ljava/lang/Integer;", "", "textAlign", "getTextGravity", "(Ljava/lang/String;)I", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "coverParams", "renderContent", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;)V", "", "lineHeight", "setLineHeight", "(Ljava/lang/Double;)V", "Landroid/widget/TextView;", "textView$delegate", "Lkotlin/Lazy;", "getTextView", "()Landroid/widget/TextView;", "textView", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CoverViewAdapter extends CoverAdapter {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CoverViewAdapter.class), "textView", "getTextView()Landroid/widget/TextView;"))};
    private final Lazy d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.f$a */
    /* JADX INFO: compiled from: CoverViewAdapter.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.f$b */
    /* JADX INFO: compiled from: CoverViewAdapter.kt */
    static final class b extends Lambda implements Function0<TextView> {
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context) {
            super(0);
            this.b = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = new TextView(this.b);
            textView.setMaxLines(1);
            return textView;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverViewAdapter(Context context, ICover<CoverViewAdapter> iCover, FrameLayout coverView) {
        super(context, iCover, coverView);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(iCover, "iCover");
        Intrinsics.checkParameterIsNotNull(coverView, "coverView");
        this.d = LazyKt.lazy(new b(context));
    }

    private final Integer c() {
        int i;
        Position position = b().getCoverParams().getPosition();
        if (position != null) {
            int iA = s.a(s.a(position.getWidth()), getA());
            int iA2 = s.a(s.a(position.getHeight()), getA());
            if (iA >= 1 && iA2 >= 1) {
                int paddingTop = d().getPaddingTop();
                int paddingBottom = d().getPaddingBottom();
                int iC = w.c(d(), iA);
                FLog.d$default("CoverViewAdapter", "getMaxLineHeight lineCount: " + iC, null, 4, null);
                if (iC >= 1 && (i = ((iA2 - paddingTop) - paddingBottom) / iC) >= 0) {
                    return Integer.valueOf(i);
                }
                return null;
            }
        }
        return null;
    }

    private final TextView d() {
        Lazy lazy = this.d;
        KProperty kProperty = e[0];
        return (TextView) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.CoverAdapter
    public void a(FrameLayout contentView) {
        Intrinsics.checkParameterIsNotNull(contentView, "contentView");
        contentView.addView(d(), -1, -1);
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.CoverAdapter
    public void a(CoverParams coverParams) {
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        d().setIncludeFontPadding(false);
        Label label = b().getCoverParams().getLabel();
        if (label != null) {
            TextView textViewD = d();
            String content = label.getContent();
            if (content == null) {
                content = "";
            }
            textViewD.setText(content);
            if (Intrinsics.areEqual(label.getWhiteSpace(), "nowrap")) {
                d().setSingleLine(true);
                d().setMaxLines(1);
            } else {
                d().setSingleLine(false);
                d().setMaxLines(Integer.MAX_VALUE);
            }
            if (Intrinsics.areEqual("ellipsis", label.getLineBreak())) {
                d().setEllipsize(TextUtils.TruncateAt.END);
            } else {
                d().setEllipsize(null);
            }
            d().setTextSize(s.a(label.getFontSize()).floatValue());
            if (d().getTextSize() > 0.0f) {
                d().setLetterSpacing(s.a(label.getLetterSpacing()).floatValue() / d().getTextSize());
            }
            int iA = a(label.getTextAlign());
            d().setGravity(iA);
            ViewGroup.LayoutParams layoutParams = d().getLayoutParams();
            if (layoutParams != null) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = iA;
                d().setTextColor(ColorUtil.parseColor(label.getColor()));
                d().setTypeface(Intrinsics.areEqual(label.getFontWeight(), "bold") ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                a(label.getLineHeight());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
    }

    private final int a(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 3317767) {
                    if (iHashCode == 108511772 && str.equals("right")) {
                        return GravityCompat.END;
                    }
                } else {
                    str.equals("left");
                }
            } else if (str.equals("center")) {
                return 17;
            }
        }
        return GravityCompat.START;
    }

    private final void a(Double d) {
        if (Build.VERSION.SDK_INT >= 28) {
            d().setFallbackLineSpacing(false);
        }
        float lineSpacingExtra = d().getLineSpacingExtra();
        float lineSpacingMultiplier = d().getLineSpacingMultiplier();
        int fontMetricsInt = d().getPaint().getFontMetricsInt(null);
        int iIntValue = s.a(d != null ? Integer.valueOf(s.a(d, getA())) : null).intValue();
        int iIntValue2 = s.a(c(), Integer.valueOf(iIntValue)).intValue();
        if (iIntValue > iIntValue2) {
            iIntValue = iIntValue2;
        }
        FLog.d$default("CoverViewAdapter", "newlineHeight: " + iIntValue + ", maxLineHeight: " + iIntValue2 + " spacingExtra: " + lineSpacingExtra + ", lineSpacingMultiplier: " + lineSpacingMultiplier + ", fontHeight: " + fontMetricsInt, null, 4, null);
        float f = ((float) iIntValue) - (((float) fontMetricsInt) * lineSpacingMultiplier);
        if (f > 0) {
            FLog.d$default("CoverViewAdapter", "setLineSpacing add: " + f + ", lineSpacingMultiplier: " + lineSpacingMultiplier, null, 4, null);
            d().setLineSpacing(f, lineSpacingMultiplier);
        }
    }
}
