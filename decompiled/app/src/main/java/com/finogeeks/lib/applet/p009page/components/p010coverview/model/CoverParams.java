package com.finogeeks.lib.applet.p009page.components.p010coverview.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoverParams.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\bP\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u0000 x2\u00020\u0001:\u0001xB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BË\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010 J\u0010\u0010W\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010X\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010Y\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010^\u001a\u00020\bHÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010SJ\u000b\u0010`\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010c\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0002\u0010DJ\u000b\u0010d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010g\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010h\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010i\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010j\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jü\u0001\u0010k\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÆ\u0001¢\u0006\u0002\u0010lJ\b\u0010m\u001a\u00020\u001bH\u0016J\u0013\u0010n\u001a\u00020\u00062\b\u0010o\u001a\u0004\u0018\u00010pHÖ\u0003J\t\u0010q\u001a\u00020\u001bHÖ\u0001J\t\u0010r\u001a\u00020\bHÖ\u0001J\u000e\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020\u0000J\u0018\u0010v\u001a\u00020t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010w\u001a\u00020\u001bH\u0016R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b0\u0010\"\"\u0004\b1\u0010$R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b2\u0010\"\"\u0004\b3\u0010$R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b4\u0010\"\"\u0004\b5\u0010$R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b6\u0010\"\"\u0004\b7\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b<\u0010\"\"\u0004\b=\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b>\u0010'R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010'\"\u0004\bI\u0010)R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bN\u0010'R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010'\"\u0004\bP\u0010)R\u0011\u0010\u0019\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010'R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010V\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U¨\u0006y"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "accessibility", "", "ariaLabel", "", "ariaRole", "clickable", "data", "fixed", "gesture", "inKeyboardAccessory", "label", "Lcom/finogeeks/lib/applet/page/components/coverview/model/Label;", "notCoverRect", "parentId", "position", "Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "sendTo", "style", "Lcom/finogeeks/lib/applet/page/components/coverview/model/Style;", ImagesContract.URL, "viewId", "zIndex", "", "type", "inScrollCoverView", "scrollTop", "", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/finogeeks/lib/applet/page/components/coverview/model/Label;Ljava/lang/Boolean;Ljava/lang/String;Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;Ljava/lang/String;Lcom/finogeeks/lib/applet/page/components/coverview/model/Style;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Float;)V", "getAccessibility", "()Ljava/lang/Boolean;", "setAccessibility", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAriaLabel", "()Ljava/lang/String;", "setAriaLabel", "(Ljava/lang/String;)V", "getAriaRole", "setAriaRole", "getClickable", "setClickable", "getData", "setData", "getFixed", "setFixed", "getGesture", "setGesture", "getInKeyboardAccessory", "setInKeyboardAccessory", "getInScrollCoverView", "setInScrollCoverView", "getLabel", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/Label;", "setLabel", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/Label;)V", "getNotCoverRect", "setNotCoverRect", "getParentId", "getPosition", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "setPosition", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;)V", "getScrollTop", "()Ljava/lang/Float;", "setScrollTop", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getSendTo", "setSendTo", "getStyle", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/Style;", "setStyle", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/Style;)V", "getType", "getUrl", "setUrl", "getViewId", "getZIndex", "()Ljava/lang/Integer;", "setZIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/finogeeks/lib/applet/page/components/coverview/model/Label;Ljava/lang/Boolean;Ljava/lang/String;Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;Ljava/lang/String;Lcom/finogeeks/lib/applet/page/components/coverview/model/Style;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Float;)Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "describeContents", "equals", "other", "", "hashCode", "toString", "update", "", "coverParams", "writeToParcel", "flags", "CREATOR", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CoverParams implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Boolean accessibility;
    private String ariaLabel;
    private String ariaRole;
    private Boolean clickable;
    private String data;
    private Boolean fixed;
    private Boolean gesture;
    private Boolean inKeyboardAccessory;
    private Boolean inScrollCoverView;
    private Label label;
    private Boolean notCoverRect;
    private final String parentId;
    private Position position;
    private Float scrollTop;
    private String sendTo;
    private Style style;
    private final String type;
    private String url;
    private final String viewId;
    private Integer zIndex;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.coverview.model.CoverParams$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoverParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion implements Parcelable.Creator<CoverParams> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CoverParams createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new CoverParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CoverParams[] newArray(int size) {
            return new CoverParams[size];
        }
    }

    public CoverParams(Boolean bool, String str, String str2, Boolean bool2, String str3, Boolean bool3, Boolean bool4, Boolean bool5, Label label, Boolean bool6, String str4, Position position, String str5, Style style, String str6, String viewId, Integer num, String str7, Boolean bool7, Float f) {
        Intrinsics.checkParameterIsNotNull(viewId, "viewId");
        this.accessibility = bool;
        this.ariaLabel = str;
        this.ariaRole = str2;
        this.clickable = bool2;
        this.data = str3;
        this.fixed = bool3;
        this.gesture = bool4;
        this.inKeyboardAccessory = bool5;
        this.label = label;
        this.notCoverRect = bool6;
        this.parentId = str4;
        this.position = position;
        this.sendTo = str5;
        this.style = style;
        this.url = str6;
        this.viewId = viewId;
        this.zIndex = num;
        this.type = str7;
        this.inScrollCoverView = bool7;
        this.scrollTop = f;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getNotCoverRect() {
        return this.notCoverRect;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Position getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSendTo() {
        return this.sendTo;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Style getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getInScrollCoverView() {
        return this.inScrollCoverView;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAriaLabel() {
        return this.ariaLabel;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Float getScrollTop() {
        return this.scrollTop;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAriaRole() {
        return this.ariaRole;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getClickable() {
        return this.clickable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getFixed() {
        return this.fixed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getGesture() {
        return this.gesture;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getInKeyboardAccessory() {
        return this.inKeyboardAccessory;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Label getLabel() {
        return this.label;
    }

    public final CoverParams copy(Boolean accessibility, String ariaLabel, String ariaRole, Boolean clickable, String data, Boolean fixed, Boolean gesture, Boolean inKeyboardAccessory, Label label, Boolean notCoverRect, String parentId, Position position, String sendTo, Style style, String url, String viewId, Integer zIndex, String type, Boolean inScrollCoverView, Float scrollTop) {
        Intrinsics.checkParameterIsNotNull(viewId, "viewId");
        return new CoverParams(accessibility, ariaLabel, ariaRole, clickable, data, fixed, gesture, inKeyboardAccessory, label, notCoverRect, parentId, position, sendTo, style, url, viewId, zIndex, type, inScrollCoverView, scrollTop);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoverParams)) {
            return false;
        }
        CoverParams coverParams = (CoverParams) other;
        return Intrinsics.areEqual(this.accessibility, coverParams.accessibility) && Intrinsics.areEqual(this.ariaLabel, coverParams.ariaLabel) && Intrinsics.areEqual(this.ariaRole, coverParams.ariaRole) && Intrinsics.areEqual(this.clickable, coverParams.clickable) && Intrinsics.areEqual(this.data, coverParams.data) && Intrinsics.areEqual(this.fixed, coverParams.fixed) && Intrinsics.areEqual(this.gesture, coverParams.gesture) && Intrinsics.areEqual(this.inKeyboardAccessory, coverParams.inKeyboardAccessory) && Intrinsics.areEqual(this.label, coverParams.label) && Intrinsics.areEqual(this.notCoverRect, coverParams.notCoverRect) && Intrinsics.areEqual(this.parentId, coverParams.parentId) && Intrinsics.areEqual(this.position, coverParams.position) && Intrinsics.areEqual(this.sendTo, coverParams.sendTo) && Intrinsics.areEqual(this.style, coverParams.style) && Intrinsics.areEqual(this.url, coverParams.url) && Intrinsics.areEqual(this.viewId, coverParams.viewId) && Intrinsics.areEqual(this.zIndex, coverParams.zIndex) && Intrinsics.areEqual(this.type, coverParams.type) && Intrinsics.areEqual(this.inScrollCoverView, coverParams.inScrollCoverView) && Intrinsics.areEqual((Object) this.scrollTop, (Object) coverParams.scrollTop);
    }

    public final Boolean getAccessibility() {
        return this.accessibility;
    }

    public final String getAriaLabel() {
        return this.ariaLabel;
    }

    public final String getAriaRole() {
        return this.ariaRole;
    }

    public final Boolean getClickable() {
        return this.clickable;
    }

    public final String getData() {
        return this.data;
    }

    public final Boolean getFixed() {
        return this.fixed;
    }

    public final Boolean getGesture() {
        return this.gesture;
    }

    public final Boolean getInKeyboardAccessory() {
        return this.inKeyboardAccessory;
    }

    public final Boolean getInScrollCoverView() {
        return this.inScrollCoverView;
    }

    public final Label getLabel() {
        return this.label;
    }

    public final Boolean getNotCoverRect() {
        return this.notCoverRect;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final Position getPosition() {
        return this.position;
    }

    public final Float getScrollTop() {
        return this.scrollTop;
    }

    public final String getSendTo() {
        return this.sendTo;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getViewId() {
        return this.viewId;
    }

    public final Integer getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        Boolean bool = this.accessibility;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        String str = this.ariaLabel;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.ariaRole;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool2 = this.clickable;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        String str3 = this.data;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool3 = this.fixed;
        int iHashCode6 = (iHashCode5 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Boolean bool4 = this.gesture;
        int iHashCode7 = (iHashCode6 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
        Boolean bool5 = this.inKeyboardAccessory;
        int iHashCode8 = (iHashCode7 + (bool5 != null ? bool5.hashCode() : 0)) * 31;
        Label label = this.label;
        int iHashCode9 = (iHashCode8 + (label != null ? label.hashCode() : 0)) * 31;
        Boolean bool6 = this.notCoverRect;
        int iHashCode10 = (iHashCode9 + (bool6 != null ? bool6.hashCode() : 0)) * 31;
        String str4 = this.parentId;
        int iHashCode11 = (iHashCode10 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Position position = this.position;
        int iHashCode12 = (iHashCode11 + (position != null ? position.hashCode() : 0)) * 31;
        String str5 = this.sendTo;
        int iHashCode13 = (iHashCode12 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Style style = this.style;
        int iHashCode14 = (iHashCode13 + (style != null ? style.hashCode() : 0)) * 31;
        String str6 = this.url;
        int iHashCode15 = (iHashCode14 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.viewId;
        int iHashCode16 = (iHashCode15 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Integer num = this.zIndex;
        int iHashCode17 = (iHashCode16 + (num != null ? num.hashCode() : 0)) * 31;
        String str8 = this.type;
        int iHashCode18 = (iHashCode17 + (str8 != null ? str8.hashCode() : 0)) * 31;
        Boolean bool7 = this.inScrollCoverView;
        int iHashCode19 = (iHashCode18 + (bool7 != null ? bool7.hashCode() : 0)) * 31;
        Float f = this.scrollTop;
        return iHashCode19 + (f != null ? f.hashCode() : 0);
    }

    public final void setAccessibility(Boolean bool) {
        this.accessibility = bool;
    }

    public final void setAriaLabel(String str) {
        this.ariaLabel = str;
    }

    public final void setAriaRole(String str) {
        this.ariaRole = str;
    }

    public final void setClickable(Boolean bool) {
        this.clickable = bool;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setFixed(Boolean bool) {
        this.fixed = bool;
    }

    public final void setGesture(Boolean bool) {
        this.gesture = bool;
    }

    public final void setInKeyboardAccessory(Boolean bool) {
        this.inKeyboardAccessory = bool;
    }

    public final void setInScrollCoverView(Boolean bool) {
        this.inScrollCoverView = bool;
    }

    public final void setLabel(Label label) {
        this.label = label;
    }

    public final void setNotCoverRect(Boolean bool) {
        this.notCoverRect = bool;
    }

    public final void setPosition(Position position) {
        this.position = position;
    }

    public final void setScrollTop(Float f) {
        this.scrollTop = f;
    }

    public final void setSendTo(String str) {
        this.sendTo = str;
    }

    public final void setStyle(Style style) {
        this.style = style;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setZIndex(Integer num) {
        this.zIndex = num;
    }

    public String toString() {
        return "CoverParams(accessibility=" + this.accessibility + ", ariaLabel=" + this.ariaLabel + ", ariaRole=" + this.ariaRole + ", clickable=" + this.clickable + ", data=" + this.data + ", fixed=" + this.fixed + ", gesture=" + this.gesture + ", inKeyboardAccessory=" + this.inKeyboardAccessory + ", label=" + this.label + ", notCoverRect=" + this.notCoverRect + ", parentId=" + this.parentId + ", position=" + this.position + ", sendTo=" + this.sendTo + ", style=" + this.style + ", url=" + this.url + ", viewId=" + this.viewId + ", zIndex=" + this.zIndex + ", type=" + this.type + ", inScrollCoverView=" + this.inScrollCoverView + ", scrollTop=" + this.scrollTop + ")";
    }

    public final void update(CoverParams coverParams) {
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        Boolean bool = coverParams.accessibility;
        if (bool != null) {
            bool.booleanValue();
            this.accessibility = bool;
        }
        String str = coverParams.ariaLabel;
        if (str != null) {
            this.ariaLabel = str;
        }
        String str2 = coverParams.ariaRole;
        if (str2 != null) {
            this.ariaRole = str2;
        }
        Boolean bool2 = coverParams.clickable;
        if (bool2 != null) {
            bool2.booleanValue();
            this.clickable = bool2;
        }
        String str3 = coverParams.data;
        if (str3 != null) {
            this.data = str3;
        }
        Boolean bool3 = coverParams.fixed;
        if (bool3 != null) {
            bool3.booleanValue();
            this.fixed = bool3;
        }
        Boolean bool4 = coverParams.gesture;
        if (bool4 != null) {
            bool4.booleanValue();
            this.gesture = bool4;
        }
        Boolean bool5 = coverParams.inKeyboardAccessory;
        if (bool5 != null) {
            bool5.booleanValue();
            this.inKeyboardAccessory = bool5;
        }
        Label label = coverParams.label;
        if (label != null) {
            Label label2 = this.label;
            if (label2 == null) {
                this.label = label;
            } else if (label2 != null) {
                label2.update(label);
            }
        }
        Boolean bool6 = coverParams.notCoverRect;
        if (bool6 != null) {
            bool6.booleanValue();
            this.notCoverRect = bool6;
        }
        Position position = coverParams.position;
        if (position != null) {
            Position position2 = this.position;
            if (position2 == null) {
                this.position = position;
            } else if (position2 != null) {
                position2.update(position);
            }
        }
        String str4 = coverParams.sendTo;
        if (str4 != null) {
            this.sendTo = str4;
        }
        Style style = coverParams.style;
        if (style != null) {
            Style style2 = this.style;
            if (style2 == null) {
                this.style = style;
            } else if (style2 != null) {
                style2.update(style);
            }
        }
        String str5 = coverParams.url;
        if (str5 != null) {
            this.url = str5;
        }
        Integer num = coverParams.zIndex;
        if (num != null) {
            this.zIndex = Integer.valueOf(num.intValue());
        }
        Boolean bool7 = coverParams.inScrollCoverView;
        if (bool7 != null) {
            bool7.booleanValue();
            this.inScrollCoverView = bool7;
        }
        Float f = coverParams.scrollTop;
        if (f != null) {
            this.scrollTop = Float.valueOf(f.floatValue());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeValue(this.accessibility);
        parcel.writeString(this.ariaLabel);
        parcel.writeString(this.ariaRole);
        parcel.writeValue(this.clickable);
        parcel.writeString(this.data);
        parcel.writeValue(this.fixed);
        parcel.writeValue(this.gesture);
        parcel.writeValue(this.inKeyboardAccessory);
        parcel.writeParcelable(this.label, flags);
        parcel.writeValue(this.notCoverRect);
        parcel.writeString(this.parentId);
        parcel.writeParcelable(this.position, flags);
        parcel.writeString(this.sendTo);
        parcel.writeParcelable(this.style, flags);
        parcel.writeString(this.url);
        parcel.writeString(this.viewId);
        parcel.writeValue(this.zIndex);
        parcel.writeString(this.type);
        parcel.writeValue(this.inScrollCoverView);
        parcel.writeValue(this.scrollTop);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CoverParams(Parcel parcel) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool = (Boolean) (value instanceof Boolean ? value : null);
        String string = parcel.readString();
        String string2 = parcel.readString();
        Object value2 = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool2 = (Boolean) (value2 instanceof Boolean ? value2 : null);
        String string3 = parcel.readString();
        Object value3 = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool3 = (Boolean) (value3 instanceof Boolean ? value3 : null);
        Object value4 = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool4 = (Boolean) (value4 instanceof Boolean ? value4 : null);
        Object value5 = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool5 = (Boolean) (value5 instanceof Boolean ? value5 : null);
        Label label = (Label) parcel.readParcelable(Label.class.getClassLoader());
        Object value6 = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool6 = (Boolean) (value6 instanceof Boolean ? value6 : null);
        String string4 = parcel.readString();
        Position position = (Position) parcel.readParcelable(Position.class.getClassLoader());
        String string5 = parcel.readString();
        Style style = (Style) parcel.readParcelable(Style.class.getClassLoader());
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        if (string7 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string7, "parcel.readString()!!");
        Object value7 = parcel.readValue(Integer.TYPE.getClassLoader());
        Integer num = (Integer) (value7 instanceof Integer ? value7 : null);
        String string8 = parcel.readString();
        Object value8 = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool7 = (Boolean) (value8 instanceof Boolean ? value8 : null);
        Object value9 = parcel.readValue(Float.TYPE.getClassLoader());
        this(bool, string, string2, bool2, string3, bool3, bool4, bool5, label, bool6, string4, position, string5, style, string6, string7, num, string8, bool7, (Float) (value9 instanceof Float ? value9 : null));
    }
}
