package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CachedSingleStore.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<T> extends SingleFileStore<T> {
    private List<? extends T> f;
    private final boolean g;

    public /* synthetic */ d(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public synchronized void a() {
        this.f = null;
        super.a();
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public synchronized void c(String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        this.f = null;
        super.c(id);
    }

    @Override // com.finogeeks.lib.applet.d.filestore.SingleFileStore
    public synchronized void d(List<? extends T> entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        if (this.g) {
            this.f = entity;
        }
        super.d((List) entity);
    }

    @Override // com.finogeeks.lib.applet.d.filestore.SingleFileStore, com.finogeeks.lib.applet.d.filestore.FileStore
    public synchronized List<T> e(String id) {
        List<T> listE;
        Intrinsics.checkParameterIsNotNull(id, "id");
        if (this.g) {
            listE = this.f;
            if (listE == null) {
                listE = (List<? extends T>) super.e(id);
                this.f = listE;
            }
        } else {
            listE = super.e(id);
        }
        return (List<T>) listE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.g = z;
    }
}
