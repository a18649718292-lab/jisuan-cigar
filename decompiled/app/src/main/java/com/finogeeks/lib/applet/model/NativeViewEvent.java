package com.finogeeks.lib.applet.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeViewInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0003J3\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/model/NativeViewEvent;", "", "eventName", "", "nativeViewId", "detail", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getDetail", "()Ljava/util/Map;", "getEventName", "()Ljava/lang/String;", "getNativeViewId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class NativeViewEvent {
    private final Map<String, Object> detail;
    private final String eventName;
    private final String nativeViewId;

    public NativeViewEvent(String eventName, String nativeViewId, Map<String, ? extends Object> detail) {
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        Intrinsics.checkParameterIsNotNull(nativeViewId, "nativeViewId");
        Intrinsics.checkParameterIsNotNull(detail, "detail");
        this.eventName = eventName;
        this.nativeViewId = nativeViewId;
        this.detail = detail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NativeViewEvent copy$default(NativeViewEvent nativeViewEvent, String str, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nativeViewEvent.eventName;
        }
        if ((i & 2) != 0) {
            str2 = nativeViewEvent.nativeViewId;
        }
        if ((i & 4) != 0) {
            map = nativeViewEvent.detail;
        }
        return nativeViewEvent.copy(str, str2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNativeViewId() {
        return this.nativeViewId;
    }

    public final Map<String, Object> component3() {
        return this.detail;
    }

    public final NativeViewEvent copy(String eventName, String nativeViewId, Map<String, ? extends Object> detail) {
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        Intrinsics.checkParameterIsNotNull(nativeViewId, "nativeViewId");
        Intrinsics.checkParameterIsNotNull(detail, "detail");
        return new NativeViewEvent(eventName, nativeViewId, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeViewEvent)) {
            return false;
        }
        NativeViewEvent nativeViewEvent = (NativeViewEvent) other;
        return Intrinsics.areEqual(this.eventName, nativeViewEvent.eventName) && Intrinsics.areEqual(this.nativeViewId, nativeViewEvent.nativeViewId) && Intrinsics.areEqual(this.detail, nativeViewEvent.detail);
    }

    public final Map<String, Object> getDetail() {
        return this.detail;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getNativeViewId() {
        return this.nativeViewId;
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.nativeViewId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Map<String, Object> map = this.detail;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "NativeViewEvent(eventName=" + this.eventName + ", nativeViewId=" + this.nativeViewId + ", detail=" + this.detail + ")";
    }
}
