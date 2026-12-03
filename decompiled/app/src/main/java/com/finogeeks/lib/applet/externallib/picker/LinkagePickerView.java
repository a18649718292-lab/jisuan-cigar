package com.finogeeks.lib.applet.externallib.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.externallib.picker.a.a;
import com.finogeeks.lib.applet.externallib.picker.a.b;
import com.finogeeks.lib.applet.externallib.picker.a.c;
import com.finogeeks.lib.applet.externallib.wheel.WheelView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkagePickerView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0015\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0015\u0010\u0012\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ\b\u0010\u0013\u001a\u00020\u0011H\u0016J\u0015\u0010\u0014\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ\b\u0010\u0015\u001a\u00020\u0011H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u00172\b\b\u0001\u0010\u001c\u001a\u00020\tH\u0016J\u0012\u0010\u001d\u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\tH\u0016J\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001aH\u0016J\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u001aH\u0016J\u001e\u0010)\u001a\u00020\u00172\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010-\u001a\u00020.H\u0016J\u001e\u0010)\u001a\u00020\u00172\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u000203H\u0016J\u0012\u00104\u001a\u00020\u00172\b\b\u0001\u00105\u001a\u00020\tH\u0016J\u0012\u00106\u001a\u00020\u00172\b\b\u0001\u00107\u001a\u00020\tH\u0016J\u0010\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020&H\u0016J\u0010\u00108\u001a\u00020\u00172\u0006\u0010:\u001a\u00020\tH\u0016J\u0010\u0010;\u001a\u00020\u00172\u0006\u0010<\u001a\u00020&H\u0016J\u0010\u0010;\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\tH\u0016J\u0010\u0010>\u001a\u00020\u00172\u0006\u0010?\u001a\u00020@H\u0016J\u0010\u0010A\u001a\u00020\u00172\u0006\u0010B\u001a\u00020CH\u0016J \u0010A\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020C2\u0006\u0010F\u001a\u00020CH\u0016J\u0012\u0010G\u001a\u00020\u00172\b\b\u0001\u0010H\u001a\u00020\tH\u0016J\u0012\u0010I\u001a\u00020\u00172\b\b\u0001\u0010J\u001a\u00020\tH\u0016J\u0010\u0010K\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\tH\u0016J\u0010\u0010M\u001a\u00020\u00172\u0006\u0010N\u001a\u00020&H\u0016J\u0010\u0010M\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\tH\u0016J\u0010\u0010P\u001a\u00020\u00172\u0006\u0010Q\u001a\u00020&H\u0016J\u0010\u0010P\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\tH\u0016J\u0010\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020&H\u0016J\u0010\u0010S\u001a\u00020\u00172\u0006\u0010U\u001a\u00020\tH\u0016J\u0010\u0010V\u001a\u00020\u00172\u0006\u0010W\u001a\u00020XH\u0016J\u0010\u0010Y\u001a\u00020\u00172\u0006\u0010W\u001a\u00020XH\u0016J\u0010\u0010Z\u001a\u00020\u00172\u0006\u0010W\u001a\u00020XH\u0016J\u0010\u0010[\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020]H\u0016J \u0010[\u001a\u00020\u00172\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020]2\u0006\u0010`\u001a\u00020]H\u0016J\u0010\u0010a\u001a\u00020\u00172\u0006\u0010b\u001a\u00020&H\u0016J\u0010\u0010a\u001a\u00020\u00172\u0006\u0010c\u001a\u00020\tH\u0016J\u0012\u0010d\u001a\u00020\u00172\b\b\u0001\u0010e\u001a\u00020\tH\u0016J\u0012\u0010f\u001a\u00020\u00172\b\b\u0001\u0010g\u001a\u00020\tH\u0016J\u0012\u0010h\u001a\u00020\u00172\b\u0010i\u001a\u0004\u0018\u00010jH\u0016J\u0012\u0010k\u001a\u00020\u00172\b\u0010i\u001a\u0004\u0018\u00010lH\u0016J\u0010\u0010m\u001a\u00020\u00172\u0006\u0010n\u001a\u00020&H\u0016J\u0010\u0010o\u001a\u00020\u00172\u0006\u0010p\u001a\u00020\u001aH\u0016J\u0010\u0010q\u001a\u00020\u00172\u0006\u0010B\u001a\u00020CH\u0016J \u0010q\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020C2\u0006\u0010F\u001a\u00020CH\u0016J\u0012\u0010r\u001a\u00020\u00172\b\b\u0001\u0010H\u001a\u00020\tH\u0016J\u0012\u0010s\u001a\u00020\u00172\b\b\u0001\u0010J\u001a\u00020\tH\u0016J\u0010\u0010t\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\tH\u0016J\u0010\u0010u\u001a\u00020\u00172\u0006\u0010v\u001a\u00020&H\u0016J\u0010\u0010u\u001a\u00020\u00172\u0006\u0010w\u001a\u00020\tH\u0016J\u0010\u0010x\u001a\u00020\u00172\u0006\u0010Q\u001a\u00020&H\u0016J\u0010\u0010x\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\tH\u0016J\u0018\u0010y\u001a\u00020\u00172\u0006\u0010z\u001a\u00020,2\u0006\u0010{\u001a\u00020,H\u0016J \u0010y\u001a\u00020\u00172\u0006\u0010z\u001a\u00020,2\u0006\u0010{\u001a\u00020,2\u0006\u0010|\u001a\u00020,H\u0016J(\u0010y\u001a\u00020\u00172\u0006\u0010z\u001a\u00020,2\u0006\u0010{\u001a\u00020,2\u0006\u0010|\u001a\u00020,2\u0006\u0010}\u001a\u00020\u001aH\u0016J \u0010y\u001a\u00020\u00172\u0006\u0010z\u001a\u00020,2\u0006\u0010{\u001a\u00020,2\u0006\u0010}\u001a\u00020\u001aH\u0016J\u0019\u0010~\u001a\u00020\u00172\u0006\u0010\u007f\u001a\u00020\t2\u0007\u0010\u0080\u0001\u001a\u00020\tH\u0016J\"\u0010~\u001a\u00020\u00172\u0006\u0010\u007f\u001a\u00020\t2\u0007\u0010\u0080\u0001\u001a\u00020\t2\u0007\u0010\u0081\u0001\u001a\u00020\tH\u0016J\u0013\u0010\u0082\u0001\u001a\u00020\u00172\b\b\u0001\u0010e\u001a\u00020\tH\u0016J\u0013\u0010\u0083\u0001\u001a\u00020\u00172\b\b\u0001\u0010g\u001a\u00020\tH\u0016J\u0012\u0010\u0084\u0001\u001a\u00020\u00172\u0007\u0010\u0085\u0001\u001a\u00020\u001aH\u0016J\u0012\u0010\u0086\u0001\u001a\u00020\u00172\u0007\u0010\u0087\u0001\u001a\u00020\u001aH\u0016J\u0012\u0010\u0088\u0001\u001a\u00020\u00172\u0007\u0010\u0089\u0001\u001a\u00020\u001aH\u0016J\u0014\u0010\u008a\u0001\u001a\u00020\u00172\t\b\u0001\u0010\u008b\u0001\u001a\u00020\tH\u0016J\u0012\u0010\u008c\u0001\u001a\u00020\u00172\u0007\u0010\u008d\u0001\u001a\u00020&H\u0016J\u0013\u0010\u008e\u0001\u001a\u00020\u00172\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001H\u0016J\u0011\u0010\u0091\u0001\u001a\u00020\u00172\u0006\u0010W\u001a\u00020XH\u0016J\u0012\u0010\u0092\u0001\u001a\u00020\u00172\u0007\u0010\u0093\u0001\u001a\u00020&H\u0016J\u0012\u0010\u0092\u0001\u001a\u00020\u00172\u0007\u0010\u0094\u0001\u001a\u00020\tH\u0016J\u0012\u0010\u0095\u0001\u001a\u00020\u00172\u0007\u0010\u0096\u0001\u001a\u00020&H\u0016J\u0012\u0010\u0095\u0001\u001a\u00020\u00172\u0007\u0010\u0097\u0001\u001a\u00020\tH\u0016J\u0012\u0010\u0098\u0001\u001a\u00020\u00172\u0007\u0010\u0099\u0001\u001a\u00020&H\u0016J\u0012\u0010\u0098\u0001\u001a\u00020\u00172\u0007\u0010\u009a\u0001\u001a\u00020\tH\u0016J\u0011\u0010\u009b\u0001\u001a\u00020\u00172\u0006\u0010Q\u001a\u00020&H\u0016J\u0011\u0010\u009b\u0001\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\tH\u0016J\u0013\u0010\u009c\u0001\u001a\u00020\u00172\b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H\u0016J\u001c\u0010\u009c\u0001\u001a\u00020\u00172\b\u0010\u009d\u0001\u001a\u00030\u009e\u00012\u0007\u0010\u009f\u0001\u001a\u00020\u001aH\u0016J\u0012\u0010 \u0001\u001a\u00020\u00172\u0007\u0010¡\u0001\u001a\u00020\tH\u0016J\u0012\u0010¢\u0001\u001a\u00020\u00172\u0007\u0010\u0093\u0001\u001a\u00020&H\u0016J\u0012\u0010¢\u0001\u001a\u00020\u00172\u0007\u0010\u0094\u0001\u001a\u00020\tH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006£\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/externallib/picker/LinkagePickerView;", "Landroid/widget/LinearLayout;", "Lcom/finogeeks/lib/applet/externallib/picker/helper/LinkagePicker;", "Lcom/finogeeks/lib/applet/externallib/picker/helper/WheelPicker;", f.X, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "linkagePickerHelper", "Lcom/finogeeks/lib/applet/externallib/picker/helper/LinkagePickerHelper;", "getLinkage1SelectedItem", "T", "()Ljava/lang/Object;", "getLinkage1WheelView", "Lcom/finogeeks/lib/applet/externallib/wheel/WheelView;", "getLinkage2SelectedItem", "getLinkage2WheelView", "getLinkage3SelectedItem", "getLinkage3WheelView", "initAttrs", "", "setAutoFitTextSize", "autoFit", "", "setCurtainColor", "curtainColor", "setCurtainColorRes", "curtainColorRes", "setCurved", "curved", "setCurvedArcDirection", "direction", "Lcom/finogeeks/lib/applet/externallib/wheel/WheelView$CurvedArcDirection;", "setCurvedArcDirectionFactor", "factor", "", "setCyclic", "isCyclic", "setData", "firstData", "", "", "doubleLoadDataListener", "Lcom/finogeeks/lib/applet/externallib/picker/listener/OnDoubleLoadDataListener;", "tripleLoadDataListener", "Lcom/finogeeks/lib/applet/externallib/picker/listener/OnTripleLoadDataListener;", "setDividerCap", "cap", "Landroid/graphics/Paint$Cap;", "setDividerColor", "dividerColor", "setDividerColorRes", "dividerColorRes", "setDividerHeight", "dividerHeightDp", "dividerHeightPx", "setDividerOffsetY", "offsetYDp", "offsetYPx", "setDividerType", "dividerType", "Lcom/finogeeks/lib/applet/externallib/wheel/WheelView$DividerType;", "setLeftText", "text", "", "linkage1Text", "linkage2Text", "linkage3Text", "setLeftTextColor", TypedValues.Custom.S_COLOR, "setLeftTextColorRes", "colorRes", "setLeftTextGravity", "gravity", "setLeftTextMarginRight", "marginRightDp", "marginRightPx", "setLeftTextSize", "textSizeSp", "textSizePx", "setLineSpacing", "lineSpacingDp", "lineSpacingPx", "setLinkage1TextFormatter", "textFormatter", "Lcom/finogeeks/lib/applet/externallib/wheel/formatter/TextFormatter;", "setLinkage2TextFormatter", "setLinkage3TextFormatter", "setMaxTextWidthMeasureType", "measureType", "Lcom/finogeeks/lib/applet/externallib/wheel/WheelView$MeasureType;", "linkage1Type", "linkage2Type", "linkage3Type", "setMinTextSize", "minTextSizeSp", "minTextSizePx", "setNormalTextColor", "textColor", "setNormalTextColorRes", "textColorRes", "setOnLinkageSelectedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/finogeeks/lib/applet/externallib/picker/listener/OnLinkageSelectedListener;", "setOnScrollChangedListener", "Lcom/finogeeks/lib/applet/externallib/wheel/listener/OnScrollChangedListener;", "setRefractRatio", "ratio", "setResetSelectedPosition", "reset", "setRightText", "setRightTextColor", "setRightTextColorRes", "setRightTextGravity", "setRightTextMarginLeft", "marginLeftDp", "marginLeftPx", "setRightTextSize", "setSelectedItem", "linkage1Item", "linkage2Item", "linkage3Item", "isCompareFormatText", "setSelectedPosition", "linkage1Pos", "linkage2Pos", "linkage3Pos", "setSelectedTextColor", "setSelectedTextColorRes", "setShowCurtain", "showCurtain", "setShowDivider", "showDivider", "setSoundEffect", "soundEffect", "setSoundResource", "soundRes", "setSoundVolume", "playVolume", "setTextAlign", "textAlign", "Landroid/graphics/Paint$Align;", "setTextFormatter", "setTextPadding", "paddingDp", "paddingPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingLeftPx", "setTextPaddingRight", "textPaddingRightDp", "textPaddingRightPx", "setTextSize", "setTypeface", "typeface", "Landroid/graphics/Typeface;", "isBoldForSelectedItem", "setVisibleItems", "visibleItems", "setWheelDividerPadding", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class LinkagePickerView extends LinearLayout implements a, c {
    private final b b;

    public LinkagePickerView(Context context) {
        this(context, null, 0, 6, null);
    }

    public LinkagePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ LinkagePickerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FinLinkagePickerView);
        Intrinsics.checkExpressionValueIsNotNull(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ble.FinLinkagePickerView)");
        setVisibleItems(typedArrayObtainStyledAttributes.getInt(R.styleable.FinLinkagePickerView_lpv_visibleItems, 5));
        setLineSpacing(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinLinkagePickerView_lpv_lineSpacing, WheelView.h1.b()));
        setCyclic(typedArrayObtainStyledAttributes.getBoolean(R.styleable.FinLinkagePickerView_lpv_cyclic, false));
        setTextSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinLinkagePickerView_lpv_textSize, WheelView.h1.d()));
        setTextAlign(WheelView.h1.c(typedArrayObtainStyledAttributes.getInt(R.styleable.FinLinkagePickerView_lpv_textAlign, 1)));
        setTextPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinLinkagePickerView_lpv_textPadding, WheelView.h1.c()));
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.FinLinkagePickerView_lpv_linkage1LeftText);
        if (text == null) {
            text = "";
        }
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R.styleable.FinLinkagePickerView_lpv_linkage2LeftText);
        if (text2 == null) {
            text2 = "";
        }
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(R.styleable.FinLinkagePickerView_lpv_linkage3LeftText);
        if (text3 == null) {
            text3 = "";
        }
        a(text, text2, text3);
        CharSequence text4 = typedArrayObtainStyledAttributes.getText(R.styleable.FinLinkagePickerView_lpv_linkage1RightText);
        if (text4 == null) {
            text4 = "";
        }
        CharSequence text5 = typedArrayObtainStyledAttributes.getText(R.styleable.FinLinkagePickerView_lpv_linkage2RightText);
        if (text5 == null) {
            text5 = "";
        }
        CharSequence text6 = typedArrayObtainStyledAttributes.getText(R.styleable.FinLinkagePickerView_lpv_linkage3RightText);
        b(text4, text5, text6 != null ? text6 : "");
        setLeftTextSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinLinkagePickerView_lpv_leftTextSize, WheelView.h1.d()));
        setRightTextSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinLinkagePickerView_lpv_rightTextSize, WheelView.h1.d()));
        setLeftTextMarginRight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinLinkagePickerView_lpv_leftTextMarginRight, WheelView.h1.c()));
        setRightTextMarginLeft(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinLinkagePickerView_lpv_rightTextMarginLeft, WheelView.h1.c()));
        setLeftTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.FinLinkagePickerView_lpv_leftTextColor, -16777216));
        setRightTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.FinLinkagePickerView_lpv_rightTextColor, -16777216));
        setLeftTextGravity(WheelView.h1.d(typedArrayObtainStyledAttributes.getInt(R.styleable.FinLinkagePickerView_lpv_leftTextGravity, 0)));
        setRightTextGravity(WheelView.h1.d(typedArrayObtainStyledAttributes.getInt(R.styleable.FinLinkagePickerView_lpv_rightTextGravity, 0)));
        setNormalTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.FinLinkagePickerView_lpv_normalTextColor, -12303292));
        setSelectedTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.FinLinkagePickerView_lpv_selectedTextColor, -16777216));
        setShowDivider(typedArrayObtainStyledAttributes.getBoolean(R.styleable.FinLinkagePickerView_lpv_showDivider, false));
        setDividerType(WheelView.h1.b(typedArrayObtainStyledAttributes.getInt(R.styleable.FinLinkagePickerView_lpv_dividerType, 0)));
        setDividerColor(typedArrayObtainStyledAttributes.getColor(R.styleable.FinLinkagePickerView_lpv_dividerColor, -16777216));
        setDividerHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinLinkagePickerView_lpv_dividerHeight, WheelView.h1.a()));
        setWheelDividerPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinLinkagePickerView_lpv_dividerPadding, WheelView.h1.c()));
        setDividerOffsetY(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.FinLinkagePickerView_lpv_dividerOffsetY, 0));
        setCurved(typedArrayObtainStyledAttributes.getBoolean(R.styleable.FinLinkagePickerView_lpv_curved, true));
        setCurvedArcDirection(WheelView.h1.a(typedArrayObtainStyledAttributes.getInt(R.styleable.FinLinkagePickerView_lpv_curvedArcDirection, 1)));
        setCurvedArcDirectionFactor(typedArrayObtainStyledAttributes.getFloat(R.styleable.FinLinkagePickerView_lpv_curvedArcDirectionFactor, 0.75f));
        setShowCurtain(typedArrayObtainStyledAttributes.getBoolean(R.styleable.FinLinkagePickerView_lpv_showCurtain, false));
        setCurtainColor(typedArrayObtainStyledAttributes.getColor(R.styleable.FinLinkagePickerView_lpv_curtainColor, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void b(CharSequence linkage1Text, CharSequence linkage2Text, CharSequence linkage3Text) {
        Intrinsics.checkParameterIsNotNull(linkage1Text, "linkage1Text");
        Intrinsics.checkParameterIsNotNull(linkage2Text, "linkage2Text");
        Intrinsics.checkParameterIsNotNull(linkage3Text, "linkage3Text");
        this.b.b(linkage1Text, linkage2Text, linkage3Text);
    }

    public <T> T getLinkage1SelectedItem() {
        return (T) this.b.a();
    }

    public WheelView getLinkage1WheelView() {
        return this.b.b();
    }

    public <T> T getLinkage2SelectedItem() {
        return (T) this.b.c();
    }

    public WheelView getLinkage2WheelView() {
        return this.b.d();
    }

    public <T> T getLinkage3SelectedItem() {
        return (T) this.b.e();
    }

    public WheelView getLinkage3WheelView() {
        return this.b.f();
    }

    public void setAutoFitTextSize(boolean autoFit) {
        this.b.a(autoFit);
    }

    public void setCurtainColor(int curtainColor) {
        this.b.a(curtainColor);
    }

    public void setCurtainColorRes(int curtainColorRes) {
        this.b.b(curtainColorRes);
    }

    public void setCurved(boolean curved) {
        this.b.b(curved);
    }

    public void setCurvedArcDirection(WheelView.b direction) {
        Intrinsics.checkParameterIsNotNull(direction, "direction");
        this.b.a(direction);
    }

    public void setCurvedArcDirectionFactor(float factor) {
        this.b.a(factor);
    }

    public void setCyclic(boolean isCyclic) {
        this.b.c(isCyclic);
    }

    public void setDividerCap(Paint.Cap cap) {
        Intrinsics.checkParameterIsNotNull(cap, "cap");
        this.b.a(cap);
    }

    public void setDividerColor(int dividerColor) {
        this.b.c(dividerColor);
    }

    public void setDividerColorRes(int dividerColorRes) {
        this.b.d(dividerColorRes);
    }

    public void setDividerHeight(int dividerHeightPx) {
        this.b.e(dividerHeightPx);
    }

    public void setDividerOffsetY(int offsetYPx) {
        this.b.f(offsetYPx);
    }

    public void setDividerType(WheelView.c dividerType) {
        Intrinsics.checkParameterIsNotNull(dividerType, "dividerType");
        this.b.a(dividerType);
    }

    public void setLeftText(CharSequence text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        this.b.a(text);
    }

    public void setLeftTextColor(int color) {
        this.b.g(color);
    }

    public void setLeftTextColorRes(int colorRes) {
        this.b.h(colorRes);
    }

    public void setLeftTextGravity(int gravity) {
        this.b.i(gravity);
    }

    public void setLeftTextMarginRight(int marginRightPx) {
        this.b.j(marginRightPx);
    }

    public void setLeftTextSize(int textSizePx) {
        this.b.k(textSizePx);
    }

    public void setLineSpacing(int lineSpacingPx) {
        this.b.l(lineSpacingPx);
    }

    public void setLinkage1TextFormatter(com.finogeeks.lib.applet.externallib.wheel.c.b textFormatter) {
        Intrinsics.checkParameterIsNotNull(textFormatter, "textFormatter");
        this.b.a(textFormatter);
    }

    public void setLinkage2TextFormatter(com.finogeeks.lib.applet.externallib.wheel.c.b textFormatter) {
        Intrinsics.checkParameterIsNotNull(textFormatter, "textFormatter");
        this.b.b(textFormatter);
    }

    public void setLinkage3TextFormatter(com.finogeeks.lib.applet.externallib.wheel.c.b textFormatter) {
        Intrinsics.checkParameterIsNotNull(textFormatter, "textFormatter");
        this.b.c(textFormatter);
    }

    public void setMaxTextWidthMeasureType(WheelView.d measureType) {
        Intrinsics.checkParameterIsNotNull(measureType, "measureType");
        this.b.a(measureType);
    }

    public void setMinTextSize(int minTextSizePx) {
        this.b.m(minTextSizePx);
    }

    public void setNormalTextColor(int textColor) {
        this.b.n(textColor);
    }

    public void setNormalTextColorRes(int textColorRes) {
        this.b.o(textColorRes);
    }

    public void setOnLinkageSelectedListener(com.finogeeks.lib.applet.externallib.picker.b.b bVar) {
        this.b.a(bVar);
    }

    public void setOnScrollChangedListener(com.finogeeks.lib.applet.externallib.wheel.d.c cVar) {
        this.b.a(cVar);
    }

    public void setRefractRatio(float ratio) {
        this.b.h(ratio);
    }

    public void setResetSelectedPosition(boolean reset) {
        this.b.d(reset);
    }

    public void setRightText(CharSequence text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        this.b.b(text);
    }

    public void setRightTextColor(int color) {
        this.b.p(color);
    }

    public void setRightTextColorRes(int colorRes) {
        this.b.q(colorRes);
    }

    public void setRightTextGravity(int gravity) {
        this.b.r(gravity);
    }

    public void setRightTextMarginLeft(int marginLeftPx) {
        this.b.s(marginLeftPx);
    }

    public void setRightTextSize(int textSizePx) {
        this.b.t(textSizePx);
    }

    public void setSelectedTextColor(int textColor) {
        this.b.u(textColor);
    }

    public void setSelectedTextColorRes(int textColorRes) {
        this.b.v(textColorRes);
    }

    public void setShowCurtain(boolean showCurtain) {
        this.b.e(showCurtain);
    }

    public void setShowDivider(boolean showDivider) {
        this.b.f(showDivider);
    }

    public void setSoundEffect(boolean soundEffect) {
        this.b.g(soundEffect);
    }

    public void setSoundResource(int soundRes) {
        this.b.w(soundRes);
    }

    public void setSoundVolume(float playVolume) {
        this.b.k(playVolume);
    }

    public void setTextAlign(Paint.Align textAlign) {
        Intrinsics.checkParameterIsNotNull(textAlign, "textAlign");
        this.b.a(textAlign);
    }

    public void setTextFormatter(com.finogeeks.lib.applet.externallib.wheel.c.b textFormatter) {
        Intrinsics.checkParameterIsNotNull(textFormatter, "textFormatter");
        this.b.d(textFormatter);
    }

    public void setTextPadding(int paddingPx) {
        this.b.x(paddingPx);
    }

    public void setTextPaddingLeft(int textPaddingLeftPx) {
        this.b.y(textPaddingLeftPx);
    }

    public void setTextPaddingRight(int textPaddingRightPx) {
        this.b.z(textPaddingRightPx);
    }

    public void setTextSize(int textSizePx) {
        this.b.A(textSizePx);
    }

    public void setTypeface(Typeface typeface) {
        Intrinsics.checkParameterIsNotNull(typeface, "typeface");
        this.b.a(typeface);
    }

    public void setVisibleItems(int visibleItems) {
        this.b.B(visibleItems);
    }

    public void setWheelDividerPadding(int paddingPx) {
        this.b.C(paddingPx);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkagePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        WheelView wheelView = new WheelView(context, null, 0, 6, null);
        WheelView wheelView2 = new WheelView(context, null, 0, 6, null);
        WheelView wheelView3 = new WheelView(context, null, 0, 6, null);
        wheelView.setId(R.id.fin_wheel_linkage1);
        wheelView2.setId(R.id.fin_wheel_linkage2);
        wheelView3.setId(R.id.fin_wheel_linkage3);
        this.b = new b(wheelView, wheelView2, wheelView3);
        if (attributeSet != null) {
            a(context, attributeSet);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        layoutParams.gravity = 16;
        addView(wheelView, layoutParams);
        addView(wheelView2, layoutParams);
        addView(wheelView3, layoutParams);
        setMaxTextWidthMeasureType(WheelView.d.MAX_LENGTH);
    }

    public void setDividerHeight(float dividerHeightDp) {
        this.b.b(dividerHeightDp);
    }

    public void setDividerOffsetY(float offsetYDp) {
        this.b.c(offsetYDp);
    }

    public void setLeftTextMarginRight(float marginRightDp) {
        this.b.d(marginRightDp);
    }

    public void setLeftTextSize(float textSizeSp) {
        this.b.e(textSizeSp);
    }

    public void setLineSpacing(float lineSpacingDp) {
        this.b.f(lineSpacingDp);
    }

    public void setMinTextSize(float minTextSizeSp) {
        this.b.g(minTextSizeSp);
    }

    public void setRightTextMarginLeft(float marginLeftDp) {
        this.b.i(marginLeftDp);
    }

    public void setRightTextSize(float textSizeSp) {
        this.b.j(textSizeSp);
    }

    public void setTextPadding(float paddingDp) {
        this.b.l(paddingDp);
    }

    public void setTextPaddingLeft(float textPaddingLeftDp) {
        this.b.m(textPaddingLeftDp);
    }

    public void setTextPaddingRight(float textPaddingRightDp) {
        this.b.n(textPaddingRightDp);
    }

    public void setTextSize(float textSizeSp) {
        this.b.o(textSizeSp);
    }

    public void setWheelDividerPadding(float paddingDp) {
        this.b.p(paddingDp);
    }

    public void a(List<? extends Object> firstData, com.finogeeks.lib.applet.externallib.picker.b.a doubleLoadDataListener) {
        Intrinsics.checkParameterIsNotNull(firstData, "firstData");
        Intrinsics.checkParameterIsNotNull(doubleLoadDataListener, "doubleLoadDataListener");
        this.b.a(firstData, doubleLoadDataListener);
    }

    public void a(List<? extends Object> firstData, com.finogeeks.lib.applet.externallib.picker.b.c tripleLoadDataListener) {
        Intrinsics.checkParameterIsNotNull(firstData, "firstData");
        Intrinsics.checkParameterIsNotNull(tripleLoadDataListener, "tripleLoadDataListener");
        this.b.a(firstData, tripleLoadDataListener);
    }

    public void a(int i, int i2, int i3) {
        this.b.a(i, i2, i3);
    }

    public void a(Object linkage1Item, Object linkage2Item, boolean z) {
        Intrinsics.checkParameterIsNotNull(linkage1Item, "linkage1Item");
        Intrinsics.checkParameterIsNotNull(linkage2Item, "linkage2Item");
        this.b.a(linkage1Item, linkage2Item, z);
    }

    public void a(Object linkage1Item, Object linkage2Item, Object linkage3Item, boolean z) {
        Intrinsics.checkParameterIsNotNull(linkage1Item, "linkage1Item");
        Intrinsics.checkParameterIsNotNull(linkage2Item, "linkage2Item");
        Intrinsics.checkParameterIsNotNull(linkage3Item, "linkage3Item");
        this.b.a(linkage1Item, linkage2Item, linkage3Item, z);
    }

    public void a(CharSequence linkage1Text, CharSequence linkage2Text, CharSequence linkage3Text) {
        Intrinsics.checkParameterIsNotNull(linkage1Text, "linkage1Text");
        Intrinsics.checkParameterIsNotNull(linkage2Text, "linkage2Text");
        Intrinsics.checkParameterIsNotNull(linkage3Text, "linkage3Text");
        this.b.a(linkage1Text, linkage2Text, linkage3Text);
    }
}
