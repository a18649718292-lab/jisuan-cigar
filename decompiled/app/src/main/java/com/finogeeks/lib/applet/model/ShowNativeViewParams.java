package com.finogeeks.lib.applet.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeViewInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J_\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0010\"\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006'"}, d2 = {"Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;", "", "id", "", "type", "params", "", "nativeViewId", "style", "Lcom/finogeeks/lib/applet/model/NativeViewStyle;", "isSameLayer", "", "isPipMode", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/finogeeks/lib/applet/model/NativeViewStyle;ZZ)V", "getId", "()Ljava/lang/String;", "()Z", "setPipMode", "(Z)V", "setSameLayer", "getNativeViewId", "getParams", "()Ljava/util/Map;", "getStyle", "()Lcom/finogeeks/lib/applet/model/NativeViewStyle;", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ShowNativeViewParams {
    private final String id;
    private boolean isPipMode;
    private boolean isSameLayer;
    private final String nativeViewId;
    private final Map<String, Object> params;
    private final NativeViewStyle style;
    private final String type;

    public ShowNativeViewParams(String id, String type, Map<String, ? extends Object> map, String nativeViewId, NativeViewStyle nativeViewStyle, boolean z, boolean z2) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(nativeViewId, "nativeViewId");
        this.id = id;
        this.type = type;
        this.params = map;
        this.nativeViewId = nativeViewId;
        this.style = nativeViewStyle;
        this.isSameLayer = z;
        this.isPipMode = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowNativeViewParams copy$default(ShowNativeViewParams showNativeViewParams, String str, String str2, Map map, String str3, NativeViewStyle nativeViewStyle, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = showNativeViewParams.id;
        }
        if ((i & 2) != 0) {
            str2 = showNativeViewParams.type;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            map = showNativeViewParams.params;
        }
        Map map2 = map;
        if ((i & 8) != 0) {
            str3 = showNativeViewParams.nativeViewId;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            nativeViewStyle = showNativeViewParams.style;
        }
        NativeViewStyle nativeViewStyle2 = nativeViewStyle;
        if ((i & 32) != 0) {
            z = showNativeViewParams.isSameLayer;
        }
        boolean z3 = z;
        if ((i & 64) != 0) {
            z2 = showNativeViewParams.isPipMode;
        }
        return showNativeViewParams.copy(str, str4, map2, str5, nativeViewStyle2, z3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final Map<String, Object> component3() {
        return this.params;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNativeViewId() {
        return this.nativeViewId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NativeViewStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsSameLayer() {
        return this.isSameLayer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsPipMode() {
        return this.isPipMode;
    }

    public final ShowNativeViewParams copy(String id, String type, Map<String, ? extends Object> params, String nativeViewId, NativeViewStyle style, boolean isSameLayer, boolean isPipMode) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(nativeViewId, "nativeViewId");
        return new ShowNativeViewParams(id, type, params, nativeViewId, style, isSameLayer, isPipMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowNativeViewParams)) {
            return false;
        }
        ShowNativeViewParams showNativeViewParams = (ShowNativeViewParams) other;
        return Intrinsics.areEqual(this.id, showNativeViewParams.id) && Intrinsics.areEqual(this.type, showNativeViewParams.type) && Intrinsics.areEqual(this.params, showNativeViewParams.params) && Intrinsics.areEqual(this.nativeViewId, showNativeViewParams.nativeViewId) && Intrinsics.areEqual(this.style, showNativeViewParams.style) && this.isSameLayer == showNativeViewParams.isSameLayer && this.isPipMode == showNativeViewParams.isPipMode;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNativeViewId() {
        return this.nativeViewId;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final NativeViewStyle getStyle() {
        return this.style;
    }

    public final String getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Map<String, Object> map = this.params;
        int iHashCode3 = (iHashCode2 + (map != null ? map.hashCode() : 0)) * 31;
        String str3 = this.nativeViewId;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        NativeViewStyle nativeViewStyle = this.style;
        int iHashCode5 = (iHashCode4 + (nativeViewStyle != null ? nativeViewStyle.hashCode() : 0)) * 31;
        boolean z = this.isSameLayer;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode5 + r1) * 31;
        boolean z2 = this.isPipMode;
        return i + (z2 ? 1 : z2);
    }

    public final boolean isPipMode() {
        return this.isPipMode;
    }

    public final boolean isSameLayer() {
        return this.isSameLayer;
    }

    public final void setPipMode(boolean z) {
        this.isPipMode = z;
    }

    public final void setSameLayer(boolean z) {
        this.isSameLayer = z;
    }

    public String toString() {
        return "ShowNativeViewParams(id=" + this.id + ", type=" + this.type + ", params=" + this.params + ", nativeViewId=" + this.nativeViewId + ", style=" + this.style + ", isSameLayer=" + this.isSameLayer + ", isPipMode=" + this.isPipMode + ")";
    }

    public /* synthetic */ ShowNativeViewParams(String str, String str2, Map map, String str3, NativeViewStyle nativeViewStyle, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map, str3, nativeViewStyle, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2);
    }
}
