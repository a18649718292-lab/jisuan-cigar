package com.finogeeks.lib.applet.modules.applet_scope.callback;

import com.finogeeks.lib.applet.p012rest.model.TemplateInfo;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppletSubscribeDialogCallback.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletSubscribeDialogCallback;", "", "onComplete", "", "finalAuthTemplateList", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface AppletSubscribeDialogCallback {
    void onComplete(List<TemplateInfo> finalAuthTemplateList);
}
