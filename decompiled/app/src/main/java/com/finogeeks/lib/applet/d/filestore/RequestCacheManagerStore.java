package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import com.finogeeks.lib.applet.db.entity.RequestCache;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.k, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RequestCacheManagerStore.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/db/filestore/RequestCacheManagerStore;", "Lcom/finogeeks/lib/applet/db/filestore/CachedStore;", "Lcom/finogeeks/lib/applet/db/entity/RequestCache;", "", "directory", "Landroid/content/Context;", f.X, "", "useCache", "<init>", "(Ljava/lang/String;Landroid/content/Context;Z)V", "content", "convert2Model", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/db/entity/RequestCache;", "id", "", "delete", "(Ljava/lang/String;)V", "getDirectory", "()Ljava/lang/String;", "entity", "(Lcom/finogeeks/lib/applet/db/entity/RequestCache;)Ljava/lang/String;", "load", "Ljava/lang/String;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class RequestCacheManagerStore extends e<RequestCache> {
    private final String g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.k$a */
    /* JADX INFO: compiled from: RequestCacheManagerStore.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestCacheManagerStore(String directory, Context context, boolean z) {
        super(context, z);
        Intrinsics.checkParameterIsNotNull(directory, "directory");
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.g = directory;
    }

    @Override // com.finogeeks.lib.applet.d.filestore.e, com.finogeeks.lib.applet.d.filestore.FileStore
    public void c(String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        super.c(RequestCache.INSTANCE.createId(id));
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String b(RequestCache entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        return RequestCache.INSTANCE.createId(entity.getCacheId());
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public String b() {
        return "/requestcache/" + this.g;
    }

    @Override // com.finogeeks.lib.applet.d.filestore.e, com.finogeeks.lib.applet.d.filestore.FileStore
    public RequestCache e(String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        return (RequestCache) super.e(RequestCache.INSTANCE.createId(id));
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public RequestCache a(String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        return (RequestCache) getA().fromJson(content, RequestCache.class);
    }
}
