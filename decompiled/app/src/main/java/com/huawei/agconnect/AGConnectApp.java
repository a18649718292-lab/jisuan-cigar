package com.huawei.agconnect;

import android.content.Context;
import com.huawei.agconnect.config.impl.AGConnectAppImpl;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class AGConnectApp {
    public static AGConnectApp getInstance() {
        return AGConnectAppImpl.getInstance();
    }

    private static AGConnectApp getInstance(String str) {
        return AGConnectAppImpl.getInstance(str);
    }

    public static AGConnectApp initialize(Context context) {
        return AGConnectAppImpl.initialize(context);
    }

    private static AGConnectApp initialize(Context context, String str) {
        return AGConnectAppImpl.initialize(context, str);
    }

    public abstract void setApiKey(String str);

    public abstract void setAppId(String str);

    public abstract void setClientId(String str);

    public abstract void setClientSecret(String str);

    public abstract void setCpId(String str);

    public abstract void setCustomAuthProvider(CustomAuthProvider customAuthProvider);

    public abstract void setCustomCredentialsProvider(CustomCredentialsProvider customCredentialsProvider);

    public abstract void setParam(String str, String str2);

    public abstract void setProductId(String str);
}
