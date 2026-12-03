package com.wsjsq_rn_app.privacysupport;

/* JADX INFO: loaded from: classes2.dex */
public interface ProtocolRequestCallback {
    String getProtocolType();

    void onCallbackProtocolResult(ProtocolResult protocolResult);

    void onFail(int i, String str);

    void onProtocolClose();
}
