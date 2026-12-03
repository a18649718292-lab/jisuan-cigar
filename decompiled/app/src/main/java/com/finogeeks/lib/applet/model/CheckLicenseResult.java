package com.finogeeks.lib.applet.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: CheckLicenseResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/model/CheckLicenseResult;", "", "()V", "androidDeviceEnable", "", "getAndroidDeviceEnable", "()Z", "setAndroidDeviceEnable", "(Z)V", "apiUrlValid", "getApiUrlValid", "setApiUrlValid", "appStoreNumValid", "getAppStoreNumValid", "setAppStoreNumValid", "deviceAllowed", "getDeviceAllowed", "setDeviceAllowed", "licenseRequestSuccess", "getLicenseRequestSuccess", "setLicenseRequestSuccess", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class CheckLicenseResult {
    private boolean licenseRequestSuccess = true;
    private boolean apiUrlValid = true;
    private boolean androidDeviceEnable = true;
    private boolean deviceAllowed = true;
    private boolean appStoreNumValid = true;

    public final boolean getAndroidDeviceEnable() {
        return this.androidDeviceEnable;
    }

    public final boolean getApiUrlValid() {
        return this.apiUrlValid;
    }

    public final boolean getAppStoreNumValid() {
        return this.appStoreNumValid;
    }

    public final boolean getDeviceAllowed() {
        return this.deviceAllowed;
    }

    public final boolean getLicenseRequestSuccess() {
        return this.licenseRequestSuccess;
    }

    public final void setAndroidDeviceEnable(boolean z) {
        this.androidDeviceEnable = z;
    }

    public final void setApiUrlValid(boolean z) {
        this.apiUrlValid = z;
    }

    public final void setAppStoreNumValid(boolean z) {
        this.appStoreNumValid = z;
    }

    public final void setDeviceAllowed(boolean z) {
        this.deviceAllowed = z;
    }

    public final void setLicenseRequestSuccess(boolean z) {
        this.licenseRequestSuccess = z;
    }
}
