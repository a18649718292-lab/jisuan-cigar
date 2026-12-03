package com.finogeeks.lib.applet.p012rest.model;

import com.huawei.hms.feature.dynamic.b;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J@\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0006\u0010\u001d\u001a\u00020\u0019J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/ApiResponse;", "T", "", b.h, "", f.U, "data", "hashcode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "errMsg", "getErrMsg", "()Ljava/lang/String;", "getErrcode", "getError", "getHashcode", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)Lcom/finogeeks/lib/applet/rest/model/ApiResponse;", "equals", "", "other", "hashCode", "", "isOk", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ApiResponse<T> {
    private final T data;
    private final String errcode;
    private final String error;
    private final String hashcode;

    public ApiResponse(String errcode, String error, T t, String str) {
        Intrinsics.checkParameterIsNotNull(errcode, "errcode");
        Intrinsics.checkParameterIsNotNull(error, "error");
        this.errcode = errcode;
        this.error = error;
        this.data = t;
        this.hashcode = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiResponse copy$default(ApiResponse apiResponse, String str, String str2, Object obj, String str3, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = apiResponse.errcode;
        }
        if ((i & 2) != 0) {
            str2 = apiResponse.error;
        }
        if ((i & 4) != 0) {
            obj = apiResponse.data;
        }
        if ((i & 8) != 0) {
            str3 = apiResponse.hashcode;
        }
        return apiResponse.copy(str, str2, obj, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrcode() {
        return this.errcode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final T component3() {
        return this.data;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHashcode() {
        return this.hashcode;
    }

    public final ApiResponse<T> copy(String errcode, String error, T data, String hashcode) {
        Intrinsics.checkParameterIsNotNull(errcode, "errcode");
        Intrinsics.checkParameterIsNotNull(error, "error");
        return new ApiResponse<>(errcode, error, data, hashcode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiResponse)) {
            return false;
        }
        ApiResponse apiResponse = (ApiResponse) other;
        return Intrinsics.areEqual(this.errcode, apiResponse.errcode) && Intrinsics.areEqual(this.error, apiResponse.error) && Intrinsics.areEqual(this.data, apiResponse.data) && Intrinsics.areEqual(this.hashcode, apiResponse.hashcode);
    }

    public final T getData() {
        return this.data;
    }

    public final String getErrMsg() {
        return "errcode : " + this.errcode + " error : " + this.error;
    }

    public final String getErrcode() {
        return this.errcode;
    }

    public final String getError() {
        return this.error;
    }

    public final String getHashcode() {
        return this.hashcode;
    }

    public int hashCode() {
        String str = this.errcode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.error;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        T t = this.data;
        int iHashCode3 = (iHashCode2 + (t != null ? t.hashCode() : 0)) * 31;
        String str3 = this.hashcode;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isOk() {
        return Intrinsics.areEqual(this.errcode, "OK") && this.data != null;
    }

    public String toString() {
        return "ApiResponse(errcode=" + this.errcode + ", error=" + this.error + ", data=" + this.data + ", hashcode=" + this.hashcode + ")";
    }

    public /* synthetic */ ApiResponse(String str, String str2, Object obj, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, obj, (i & 8) != 0 ? null : str3);
    }
}
