package com.finogeeks.lib.applet.api.p003q;

import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: LivePusherViewModule.kt */
/* JADX INFO: loaded from: classes.dex */
public final class j extends BaseApi {
    private final Host a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"invokeLivePusherTask"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String str, JSONObject param, ICallback iCallback) {
        PageCore pageCore;
        Intrinsics.checkParameterIsNotNull(param, "param");
        Page pageR = this.a.r();
        if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
            return;
        }
        pageCore.b(param.toString(), iCallback);
    }
}
