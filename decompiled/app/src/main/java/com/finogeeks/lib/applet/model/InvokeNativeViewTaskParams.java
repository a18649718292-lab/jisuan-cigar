package com.finogeeks.lib.applet.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeViewInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J=\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/model/InvokeNativeViewTaskParams;", "", "type", "", "eventName", "nativeViewId", "data", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getData", "()Ljava/util/Map;", "getEventName", "()Ljava/lang/String;", "getNativeViewId", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class InvokeNativeViewTaskParams {
    private final Map<String, Object> data;
    private final String eventName;
    private final String nativeViewId;
    private final String type;

    public InvokeNativeViewTaskParams(String type, String eventName, String nativeViewId, Map<String, ? extends Object> data) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        Intrinsics.checkParameterIsNotNull(nativeViewId, "nativeViewId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.type = type;
        this.eventName = eventName;
        this.nativeViewId = nativeViewId;
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvokeNativeViewTaskParams copy$default(InvokeNativeViewTaskParams invokeNativeViewTaskParams, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = invokeNativeViewTaskParams.type;
        }
        if ((i & 2) != 0) {
            str2 = invokeNativeViewTaskParams.eventName;
        }
        if ((i & 4) != 0) {
            str3 = invokeNativeViewTaskParams.nativeViewId;
        }
        if ((i & 8) != 0) {
            map = invokeNativeViewTaskParams.data;
        }
        return invokeNativeViewTaskParams.copy(str, str2, str3, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNativeViewId() {
        return this.nativeViewId;
    }

    public final Map<String, Object> component4() {
        return this.data;
    }

    public final InvokeNativeViewTaskParams copy(String type, String eventName, String nativeViewId, Map<String, ? extends Object> data) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        Intrinsics.checkParameterIsNotNull(nativeViewId, "nativeViewId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        return new InvokeNativeViewTaskParams(type, eventName, nativeViewId, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvokeNativeViewTaskParams)) {
            return false;
        }
        InvokeNativeViewTaskParams invokeNativeViewTaskParams = (InvokeNativeViewTaskParams) other;
        return Intrinsics.areEqual(this.type, invokeNativeViewTaskParams.type) && Intrinsics.areEqual(this.eventName, invokeNativeViewTaskParams.eventName) && Intrinsics.areEqual(this.nativeViewId, invokeNativeViewTaskParams.nativeViewId) && Intrinsics.areEqual(this.data, invokeNativeViewTaskParams.data);
    }

    public final Map<String, Object> getData() {
        return this.data;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getNativeViewId() {
        return this.nativeViewId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.eventName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.nativeViewId;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Map<String, Object> map = this.data;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "InvokeNativeViewTaskParams(type=" + this.type + ", eventName=" + this.eventName + ", nativeViewId=" + this.nativeViewId + ", data=" + this.data + ")";
    }
}
