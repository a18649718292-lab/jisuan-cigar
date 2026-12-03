package com.huawei.hms.hmsscankit;

import com.huawei.hms.hmsscankit.api.IOnLightCallback;

/* JADX INFO: loaded from: classes2.dex */
class d extends IOnLightCallback.Stub {
    private final OnLightVisibleCallBack a;

    d(OnLightVisibleCallBack onLightVisibleCallBack) {
        this.a = onLightVisibleCallBack;
    }

    @Override // com.huawei.hms.hmsscankit.api.IOnLightCallback
    public void onVisibleChanged(boolean z) {
        this.a.onVisibleChanged(z);
    }
}
