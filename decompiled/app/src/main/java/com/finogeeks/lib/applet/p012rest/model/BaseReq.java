package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.rest.f;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseReq.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0016R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "", "()V", "timestamp", "", "uuid", "", "sign", "(JLjava/lang/String;Ljava/lang/String;)V", "getSign", "()Ljava/lang/String;", "setSign", "(Ljava/lang/String;)V", "getTimestamp", "()J", "setTimestamp", "(J)V", "getUuid", "setUuid", "generateSign", "", "sdkSecret", "encryptionType", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class BaseReq {
    private String sign;
    private long timestamp;
    private String uuid;

    public BaseReq(long j, String uuid, String sign) {
        Intrinsics.checkParameterIsNotNull(uuid, "uuid");
        Intrinsics.checkParameterIsNotNull(sign, "sign");
        this.timestamp = j;
        this.uuid = uuid;
        this.sign = sign;
    }

    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        this.sign = f.a(sdkSecret, encryptionType, "timestamp=" + this.timestamp, "uuid=" + this.uuid);
    }

    public final String getSign() {
        return this.sign;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final void setSign(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.sign = str;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setUuid(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.uuid = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BaseReq(long j, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        j = (i & 1) != 0 ? System.currentTimeMillis() / ((long) 1000) : j;
        if ((i & 2) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(str, "UUID.randomUUID().toString()");
        }
        this(j, str, str2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseReq() {
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        this(jCurrentTimeMillis, string, "");
    }
}
