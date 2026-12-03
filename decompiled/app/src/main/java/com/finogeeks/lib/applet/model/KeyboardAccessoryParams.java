package com.finogeeks.lib.applet.model;

import com.finogeeks.lib.applet.config.AppConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyboardAccessory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/model/KeyboardAccessoryParams;", "", "id", "", "inputId", "", "style", "Lcom/finogeeks/lib/applet/model/KeyboardAccessoryStyle;", AppConfig.NAVIGATION_STYLE_HIDE, "", "(Ljava/lang/String;JLcom/finogeeks/lib/applet/model/KeyboardAccessoryStyle;Z)V", "getHide", "()Z", "getId", "()Ljava/lang/String;", "getInputId", "()J", "getStyle", "()Lcom/finogeeks/lib/applet/model/KeyboardAccessoryStyle;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class KeyboardAccessoryParams {
    private final boolean hide;
    private final String id;
    private final long inputId;
    private final KeyboardAccessoryStyle style;

    public KeyboardAccessoryParams(String id, long j, KeyboardAccessoryStyle keyboardAccessoryStyle, boolean z) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        this.id = id;
        this.inputId = j;
        this.style = keyboardAccessoryStyle;
        this.hide = z;
    }

    public static /* synthetic */ KeyboardAccessoryParams copy$default(KeyboardAccessoryParams keyboardAccessoryParams, String str, long j, KeyboardAccessoryStyle keyboardAccessoryStyle, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = keyboardAccessoryParams.id;
        }
        if ((i & 2) != 0) {
            j = keyboardAccessoryParams.inputId;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            keyboardAccessoryStyle = keyboardAccessoryParams.style;
        }
        KeyboardAccessoryStyle keyboardAccessoryStyle2 = keyboardAccessoryStyle;
        if ((i & 8) != 0) {
            z = keyboardAccessoryParams.hide;
        }
        return keyboardAccessoryParams.copy(str, j2, keyboardAccessoryStyle2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getInputId() {
        return this.inputId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final KeyboardAccessoryStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHide() {
        return this.hide;
    }

    public final KeyboardAccessoryParams copy(String id, long inputId, KeyboardAccessoryStyle style, boolean hide) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        return new KeyboardAccessoryParams(id, inputId, style, hide);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyboardAccessoryParams)) {
            return false;
        }
        KeyboardAccessoryParams keyboardAccessoryParams = (KeyboardAccessoryParams) other;
        return Intrinsics.areEqual(this.id, keyboardAccessoryParams.id) && this.inputId == keyboardAccessoryParams.inputId && Intrinsics.areEqual(this.style, keyboardAccessoryParams.style) && this.hide == keyboardAccessoryParams.hide;
    }

    public final boolean getHide() {
        return this.hide;
    }

    public final String getId() {
        return this.id;
    }

    public final long getInputId() {
        return this.inputId;
    }

    public final KeyboardAccessoryStyle getStyle() {
        return this.style;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.id;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.inputId;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        KeyboardAccessoryStyle keyboardAccessoryStyle = this.style;
        int iHashCode2 = (i + (keyboardAccessoryStyle != null ? keyboardAccessoryStyle.hashCode() : 0)) * 31;
        boolean z = this.hide;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode2 + r1;
    }

    public String toString() {
        return "KeyboardAccessoryParams(id=" + this.id + ", inputId=" + this.inputId + ", style=" + this.style + ", hide=" + this.hide + ")";
    }

    public /* synthetic */ KeyboardAccessoryParams(String str, long j, KeyboardAccessoryStyle keyboardAccessoryStyle, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, keyboardAccessoryStyle, (i & 8) != 0 ? false : z);
    }
}
