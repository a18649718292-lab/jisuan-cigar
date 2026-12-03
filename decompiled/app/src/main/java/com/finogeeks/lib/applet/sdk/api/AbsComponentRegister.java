package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbsComponentRegister.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/AbsComponentRegister;", "", "()V", "onComponentRegister", "", "param", "Lcom/finogeeks/lib/applet/sdk/api/AbsComponentRegister$ComponentRegisterParam;", "ComponentRegisterParam", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class AbsComponentRegister {

    /* JADX INFO: compiled from: AbsComponentRegister.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/AbsComponentRegister$ComponentRegisterParam;", "", f.X, "Landroid/content/Context;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/client/FinAppConfig;)V", "getContext", "()Landroid/content/Context;", "getFinAppConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class ComponentRegisterParam {
        private final Context context;
        private final FinAppConfig finAppConfig;

        public ComponentRegisterParam(Context context, FinAppConfig finAppConfig) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
            this.context = context;
            this.finAppConfig = finAppConfig;
        }

        public final Context getContext() {
            return this.context;
        }

        public final FinAppConfig getFinAppConfig() {
            return this.finAppConfig;
        }
    }

    public abstract void onComponentRegister(ComponentRegisterParam param);
}
