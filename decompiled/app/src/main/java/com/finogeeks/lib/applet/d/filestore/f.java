package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import com.finogeeks.lib.applet.db.entity.DomainCrt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DomainCrtStore.kt */
/* JADX INFO: loaded from: classes.dex */
public final class f extends d<DomainCrt> {
    private final String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, String organId) {
        super(context, false, 2, null);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(organId, "organId");
        this.h = organId;
    }

    @Override // com.finogeeks.lib.applet.d.filestore.SingleFileStore
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String g(DomainCrt entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        String domain = entity.getDomain();
        Intrinsics.checkExpressionValueIsNotNull(domain, "entity.domain");
        return domain;
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public String b() {
        return "/domaincrt/" + this.h;
    }

    @Override // com.finogeeks.lib.applet.d.filestore.SingleFileStore
    public DomainCrt f(String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        return (DomainCrt) getA().fromJson(content, DomainCrt.class);
    }
}
