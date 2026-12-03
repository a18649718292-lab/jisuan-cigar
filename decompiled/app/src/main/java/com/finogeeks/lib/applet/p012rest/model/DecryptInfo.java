package com.finogeeks.lib.applet.p012rest.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0005HÆ\u0003J(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/DecryptInfo;", "T", "", "data", "uuid", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getUuid", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/String;)Lcom/finogeeks/lib/applet/rest/model/DecryptInfo;", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class DecryptInfo<T> {
    private final T data;
    private final String uuid;

    public DecryptInfo(T t, String uuid) {
        Intrinsics.checkParameterIsNotNull(uuid, "uuid");
        this.data = t;
        this.uuid = uuid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DecryptInfo copy$default(DecryptInfo decryptInfo, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = decryptInfo.data;
        }
        if ((i & 2) != 0) {
            str = decryptInfo.uuid;
        }
        return decryptInfo.copy(obj, str);
    }

    public final T component1() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public final DecryptInfo<T> copy(T data, String uuid) {
        Intrinsics.checkParameterIsNotNull(uuid, "uuid");
        return new DecryptInfo<>(data, uuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DecryptInfo)) {
            return false;
        }
        DecryptInfo decryptInfo = (DecryptInfo) other;
        return Intrinsics.areEqual(this.data, decryptInfo.data) && Intrinsics.areEqual(this.uuid, decryptInfo.uuid);
    }

    public final T getData() {
        return this.data;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        T t = this.data;
        int iHashCode = (t != null ? t.hashCode() : 0) * 31;
        String str = this.uuid;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "DecryptInfo(data=" + this.data + ", uuid=" + this.uuid + ")";
    }
}
