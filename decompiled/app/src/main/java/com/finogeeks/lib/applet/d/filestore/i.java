package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import com.finogeeks.lib.applet.db.entity.RenderingCache;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RenderingCacheStore.kt */
/* JADX INFO: loaded from: classes.dex */
public final class i extends FileStore<RenderingCache> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public String b() {
        return "/renderingcache";
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String b(RenderingCache entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        return entity.getId();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public RenderingCache a(String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        return (RenderingCache) getA().fromJson(content, RenderingCache.class);
    }
}
