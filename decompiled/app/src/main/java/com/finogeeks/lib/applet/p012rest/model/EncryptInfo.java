package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.utils.a;
import com.finogeeks.lib.applet.utils.b0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J \u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/EncryptInfo;", "T", "", "encryptInfo", "", "(Ljava/lang/String;)V", "getEncryptInfo", "()Ljava/lang/String;", "component1", "copy", "decryptInfo", "Lcom/finogeeks/lib/applet/rest/model/DecryptInfo;", "secretKey", "cls", "Ljava/lang/Class;", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class EncryptInfo<T> {
    private final String encryptInfo;

    public EncryptInfo(String encryptInfo) {
        Intrinsics.checkParameterIsNotNull(encryptInfo, "encryptInfo");
        this.encryptInfo = encryptInfo;
    }

    public static /* synthetic */ EncryptInfo copy$default(EncryptInfo encryptInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = encryptInfo.encryptInfo;
        }
        return encryptInfo.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEncryptInfo() {
        return this.encryptInfo;
    }

    public final EncryptInfo<T> copy(String encryptInfo) {
        Intrinsics.checkParameterIsNotNull(encryptInfo, "encryptInfo");
        return new EncryptInfo<>(encryptInfo);
    }

    public final DecryptInfo<T> decryptInfo(String secretKey, Class<?> cls) {
        Intrinsics.checkParameterIsNotNull(secretKey, "secretKey");
        Intrinsics.checkParameterIsNotNull(cls, "cls");
        JsonObject jsonObject = (JsonObject) ApiResponseKt.gSon.fromJson(a.a(this.encryptInfo, b0.a(secretKey)), (Class) JsonObject.class);
        Object objFromJson = ApiResponseKt.gSon.fromJson((JsonElement) jsonObject.getAsJsonObject("data"), (Type) cls);
        JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive("uuid");
        Intrinsics.checkExpressionValueIsNotNull(asJsonPrimitive, "decryptInfo.getAsJsonPrimitive(\"uuid\")");
        String asString = asJsonPrimitive.getAsString();
        Intrinsics.checkExpressionValueIsNotNull(asString, "decryptInfo.getAsJsonPrimitive(\"uuid\").asString");
        return new DecryptInfo<>(objFromJson, asString);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof EncryptInfo) && Intrinsics.areEqual(this.encryptInfo, ((EncryptInfo) other).encryptInfo);
        }
        return true;
    }

    public final String getEncryptInfo() {
        return this.encryptInfo;
    }

    public int hashCode() {
        String str = this.encryptInfo;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "EncryptInfo(encryptInfo=" + this.encryptInfo + ")";
    }
}
