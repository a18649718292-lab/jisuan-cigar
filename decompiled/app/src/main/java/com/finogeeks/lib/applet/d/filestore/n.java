package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.db.entity.UsedApplet;
import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsedAppletStore.kt */
/* JADX INFO: loaded from: classes.dex */
public final class n extends d<UsedApplet> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, boolean z) {
        super(context, z);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public final void a(FinApplet applet, String userId) {
        Intrinsics.checkParameterIsNotNull(applet, "applet");
        Intrinsics.checkParameterIsNotNull(userId, "userId");
        String id = applet.getId();
        Intrinsics.checkExpressionValueIsNotNull(id, "applet.id");
        h(new UsedApplet(id, applet.getTimeLastUsed(), applet.getNumberUsed(), userId));
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public String b() {
        return "/usedapplet";
    }

    @Override // com.finogeeks.lib.applet.d.filestore.SingleFileStore
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String g(UsedApplet entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        StringBuilder sb = new StringBuilder();
        sb.append(entity.getId());
        String userId = entity.getUserId();
        if (userId == null) {
            userId = "";
        }
        sb.append(userId);
        return sb.toString();
    }

    @Override // com.finogeeks.lib.applet.d.filestore.SingleFileStore
    public UsedApplet f(String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        try {
            return (UsedApplet) getA().fromJson(content, UsedApplet.class);
        } catch (Exception e) {
            FLog.e("UsedAppletStore", "convert2SingleModel:" + content, e);
            return null;
        }
    }
}
