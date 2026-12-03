package com.huawei.hms.network.embedded;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.inner.api.NetworkReceiver;
import com.huawei.secure.android.common.intent.SafeIntent;

/* JADX INFO: loaded from: classes2.dex */
public class m5 implements NetworkReceiver {
    public static final String b = "NetDiagBroadcaseReceive";
    public l5 a;

    public m5(l5 l5Var) {
        this.a = l5Var;
    }

    @Override // com.huawei.hms.network.inner.api.NetworkReceiver
    public void onReceiveMsg(Context context, Intent intent) {
        Logger.v(b, "the broadcast has received the event!");
        String actionReturnNotNull = new SafeIntent(intent).getActionReturnNotNull();
        Message messageObtain = Message.obtain();
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(actionReturnNotNull)) {
            Logger.v(b, "the action is error,please check your action!");
            return;
        }
        messageObtain.what = 1002;
        messageObtain.obj = b6.m.a;
        this.a.b(messageObtain);
    }
}
