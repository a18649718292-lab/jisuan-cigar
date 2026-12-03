package com.huawei.hms.hmsscankit;

import android.util.Log;
import com.huawei.hms.hmsscankit.api.IOnErrorCallback;

/* JADX INFO: loaded from: classes2.dex */
class c extends IOnErrorCallback.Stub {
    private final OnErrorCallback a;

    c(OnErrorCallback onErrorCallback) {
        this.a = onErrorCallback;
    }

    @Override // com.huawei.hms.hmsscankit.api.IOnErrorCallback
    public void onError(int i) {
        if (this.a != null) {
            Log.i("OnErrorCallbackDelegate", "onError: ErrorCode：" + i);
            this.a.onError(i);
        }
    }
}
