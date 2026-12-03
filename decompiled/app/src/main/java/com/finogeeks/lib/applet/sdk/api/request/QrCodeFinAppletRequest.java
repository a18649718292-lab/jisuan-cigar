package com.finogeeks.lib.applet.sdk.api.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QrCodeFinAppletRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/QrCodeFinAppletRequest;", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;", "qrCode", "", "(Ljava/lang/String;)V", "getQrCode", "()Ljava/lang/String;", "type", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "getType", "()Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "setForceUpdate", "forceUpdate", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class QrCodeFinAppletRequest extends IFinAppletRequest {
    private final String qrCode;
    private final IFinAppletRequest.Type type;

    public QrCodeFinAppletRequest(String qrCode) {
        Intrinsics.checkParameterIsNotNull(qrCode, "qrCode");
        this.qrCode = qrCode;
        this.type = IFinAppletRequest.Type.QRCODE;
    }

    public final String getQrCode() {
        return this.qrCode;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest
    public IFinAppletRequest.Type getType() {
        return this.type;
    }

    public final QrCodeFinAppletRequest setForceUpdate(boolean forceUpdate) {
        setForceUpdate(forceUpdate);
        return this;
    }
}
