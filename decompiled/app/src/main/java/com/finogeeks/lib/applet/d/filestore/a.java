package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import com.finogeeks.lib.applet.db.entity.FinAppletExtInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletExtInfoStore.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e<FinAppletExtInfo> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, boolean z) {
        super(context, z);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public String b() {
        return "/finclipExtInfo";
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String b(FinAppletExtInfo entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        return entity.getId();
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public FinAppletExtInfo a(String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        return (FinAppletExtInfo) getA().fromJson(content, FinAppletExtInfo.class);
    }
}
