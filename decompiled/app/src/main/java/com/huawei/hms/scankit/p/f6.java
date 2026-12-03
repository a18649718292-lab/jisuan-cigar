package com.huawei.hms.scankit.p;

import android.hardware.Camera;

/* JADX INFO: loaded from: classes2.dex */
public class f6 implements Camera.PreviewCallback {
    private j0.d a;

    public f6(j0.d dVar) {
        this.a = dVar;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.a.a(bArr);
    }
}
