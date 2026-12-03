package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes2.dex */
public enum r9 {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);

    public final int a;

    r9(int i) {
        this.a = i;
    }

    public static r9 a(int i) {
        for (r9 r9Var : values()) {
            if (r9Var.a == i) {
                return r9Var;
            }
        }
        return null;
    }
}
