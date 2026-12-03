package com.finogeeks.lib.applet.p009page.components.p010coverview.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoverParams.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b)\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u0000 D2\u00020\u0001:\u0001DB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B_\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0011J\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003Jz\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u00106J\b\u00107\u001a\u000208H\u0016J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u000208HÖ\u0001J\t\u0010>\u001a\u00020\u0006HÖ\u0001J\u000e\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0000J\u0018\u0010B\u001a\u00020@2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010C\u001a\u000208H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001e\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010\u0015¨\u0006E"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/Label;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", TypedValues.Custom.S_COLOR, "", "content", "fontSize", "", "letterSpacing", "fontWeight", "lineBreak", "lineHeight", "", "textAlign", "whiteSpace", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "getContent", "setContent", "getFontSize", "()Ljava/lang/Float;", "setFontSize", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getFontWeight", "setFontWeight", "getLetterSpacing", "setLetterSpacing", "getLineBreak", "setLineBreak", "getLineHeight", "()Ljava/lang/Double;", "setLineHeight", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getTextAlign", "setTextAlign", "getWhiteSpace", "setWhiteSpace", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/page/components/coverview/model/Label;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "update", "", "label", "writeToParcel", "flags", "CREATOR", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class Label implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String color;
    private String content;
    private Float fontSize;
    private String fontWeight;
    private Float letterSpacing;
    private String lineBreak;
    private Double lineHeight;
    private String textAlign;
    private String whiteSpace;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.coverview.model.Label$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoverParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/Label$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/finogeeks/lib/applet/page/components/coverview/model/Label;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/finogeeks/lib/applet/page/components/coverview/model/Label;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion implements Parcelable.Creator<Label> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Label createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new Label(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Label[] newArray(int size) {
            return new Label[size];
        }
    }

    public Label(String str, String str2, Float f, Float f2, String str3, String str4, Double d, String str5, String str6) {
        this.color = str;
        this.content = str2;
        this.fontSize = f;
        this.letterSpacing = f2;
        this.fontWeight = str3;
        this.lineBreak = str4;
        this.lineHeight = d;
        this.textAlign = str5;
        this.whiteSpace = str6;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getLetterSpacing() {
        return this.letterSpacing;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLineBreak() {
        return this.lineBreak;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getLineHeight() {
        return this.lineHeight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTextAlign() {
        return this.textAlign;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWhiteSpace() {
        return this.whiteSpace;
    }

    public final Label copy(String color, String content, Float fontSize, Float letterSpacing, String fontWeight, String lineBreak, Double lineHeight, String textAlign, String whiteSpace) {
        return new Label(color, content, fontSize, letterSpacing, fontWeight, lineBreak, lineHeight, textAlign, whiteSpace);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Label)) {
            return false;
        }
        Label label = (Label) other;
        return Intrinsics.areEqual(this.color, label.color) && Intrinsics.areEqual(this.content, label.content) && Intrinsics.areEqual((Object) this.fontSize, (Object) label.fontSize) && Intrinsics.areEqual((Object) this.letterSpacing, (Object) label.letterSpacing) && Intrinsics.areEqual(this.fontWeight, label.fontWeight) && Intrinsics.areEqual(this.lineBreak, label.lineBreak) && Intrinsics.areEqual((Object) this.lineHeight, (Object) label.lineHeight) && Intrinsics.areEqual(this.textAlign, label.textAlign) && Intrinsics.areEqual(this.whiteSpace, label.whiteSpace);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getContent() {
        return this.content;
    }

    public final Float getFontSize() {
        return this.fontSize;
    }

    public final String getFontWeight() {
        return this.fontWeight;
    }

    public final Float getLetterSpacing() {
        return this.letterSpacing;
    }

    public final String getLineBreak() {
        return this.lineBreak;
    }

    public final Double getLineHeight() {
        return this.lineHeight;
    }

    public final String getTextAlign() {
        return this.textAlign;
    }

    public final String getWhiteSpace() {
        return this.whiteSpace;
    }

    public int hashCode() {
        String str = this.color;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Float f = this.fontSize;
        int iHashCode3 = (iHashCode2 + (f != null ? f.hashCode() : 0)) * 31;
        Float f2 = this.letterSpacing;
        int iHashCode4 = (iHashCode3 + (f2 != null ? f2.hashCode() : 0)) * 31;
        String str3 = this.fontWeight;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.lineBreak;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Double d = this.lineHeight;
        int iHashCode7 = (iHashCode6 + (d != null ? d.hashCode() : 0)) * 31;
        String str5 = this.textAlign;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.whiteSpace;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setFontSize(Float f) {
        this.fontSize = f;
    }

    public final void setFontWeight(String str) {
        this.fontWeight = str;
    }

    public final void setLetterSpacing(Float f) {
        this.letterSpacing = f;
    }

    public final void setLineBreak(String str) {
        this.lineBreak = str;
    }

    public final void setLineHeight(Double d) {
        this.lineHeight = d;
    }

    public final void setTextAlign(String str) {
        this.textAlign = str;
    }

    public final void setWhiteSpace(String str) {
        this.whiteSpace = str;
    }

    public String toString() {
        return "Label(color=" + this.color + ", content=" + this.content + ", fontSize=" + this.fontSize + ", letterSpacing=" + this.letterSpacing + ", fontWeight=" + this.fontWeight + ", lineBreak=" + this.lineBreak + ", lineHeight=" + this.lineHeight + ", textAlign=" + this.textAlign + ", whiteSpace=" + this.whiteSpace + ")";
    }

    public final void update(Label label) {
        Intrinsics.checkParameterIsNotNull(label, "label");
        String str = label.color;
        if (str != null) {
            this.color = str;
        }
        String str2 = label.content;
        if (str2 != null) {
            this.content = str2;
        }
        Float f = label.fontSize;
        if (f != null) {
            this.fontSize = Float.valueOf(f.floatValue());
        }
        Float f2 = label.letterSpacing;
        if (f2 != null) {
            this.letterSpacing = Float.valueOf(f2.floatValue());
        }
        String str3 = label.fontWeight;
        if (str3 != null) {
            this.fontWeight = str3;
        }
        String str4 = label.lineBreak;
        if (str4 != null) {
            this.lineBreak = str4;
        }
        Double d = label.lineHeight;
        if (d != null) {
            this.lineHeight = Double.valueOf(d.doubleValue());
        }
        String str5 = label.textAlign;
        if (str5 != null) {
            this.textAlign = str5;
        }
        String str6 = label.whiteSpace;
        if (str6 != null) {
            this.whiteSpace = str6;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeString(this.color);
        parcel.writeString(this.content);
        parcel.writeValue(this.fontSize);
        parcel.writeValue(this.letterSpacing);
        parcel.writeString(this.fontWeight);
        parcel.writeString(this.lineBreak);
        parcel.writeValue(this.lineHeight);
        parcel.writeString(this.textAlign);
        parcel.writeString(this.whiteSpace);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Label(Parcel parcel) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        Object value = parcel.readValue(Float.TYPE.getClassLoader());
        Float f = (Float) (value instanceof Float ? value : null);
        Object value2 = parcel.readValue(Float.TYPE.getClassLoader());
        Float f2 = (Float) (value2 instanceof Float ? value2 : null);
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        Object value3 = parcel.readValue(Double.TYPE.getClassLoader());
        this(string, string2, f, f2, string3, string4, (Double) (value3 instanceof Double ? value3 : null), parcel.readString(), parcel.readString());
    }
}
