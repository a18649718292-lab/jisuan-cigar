package com.finogeeks.lib.applet.api.network;

import android.content.Context;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: AbortModule.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a extends BaseApi {
    private final RequestModule a;
    private final DownloadModule b;
    private final UploadModule c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, RequestModule requestModule, DownloadModule downloadModule, UploadModule uploadModule) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.a = requestModule;
        this.b = downloadModule;
        this.c = uploadModule;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"taskAbort"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback iCallback) {
        UploadModule uploadModule;
        RequestModule requestModule;
        DownloadModule downloadModule;
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String strOptString = param.optString("type", FLogCommonTag.REQUEST);
        String strOptString2 = param.optString("taskId");
        if (strOptString2 == null || strOptString2.length() == 0 || strOptString == null) {
            return;
        }
        int iHashCode = strOptString.hashCode();
        if (iHashCode == -243495139) {
            if (!strOptString.equals("uploadFile") || (uploadModule = this.c) == null) {
                return;
            }
            uploadModule.a(strOptString2);
            return;
        }
        if (iHashCode == 1095692943) {
            if (!strOptString.equals(FLogCommonTag.REQUEST) || (requestModule = this.a) == null) {
                return;
            }
            requestModule.a(strOptString2);
            return;
        }
        if (iHashCode == 1108651556 && strOptString.equals("downloadFile") && (downloadModule = this.b) != null) {
            downloadModule.a(strOptString2);
        }
    }
}
