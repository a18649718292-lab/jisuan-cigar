package com.finogeeks.lib.applet.f.c.i0.i;

/* JADX INFO: compiled from: ErrorCode.java */
/* JADX INFO: loaded from: classes.dex */
public enum b {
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

    public final int b;

    b(int i) {
        this.b = i;
    }

    public static b a(int i) {
        for (b bVar : values()) {
            if (bVar.b == i) {
                return bVar;
            }
        }
        return null;
    }
}
