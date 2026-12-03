package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletStore.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e<FinApplet> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, boolean z) {
        super(context, z);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public String b() {
        return "/applet";
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String d(FinApplet entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        String appletType = entity.getAppletType();
        if (appletType == null || appletType.length() == 0) {
            return null;
        }
        return a(FinAppletType.INSTANCE.parse(appletType));
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String b(FinApplet entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        String id = entity.getId();
        Intrinsics.checkExpressionValueIsNotNull(id, "entity.id");
        return id;
    }

    public void b(FinApplet entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        entity.setTimeLastUsed(System.currentTimeMillis());
        super.c(entity);
    }

    @Override // com.finogeeks.lib.applet.d.filestore.e, com.finogeeks.lib.applet.d.filestore.FileStore
    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "load(id, appType)", imports = {}))
    public synchronized FinApplet e(String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        return (FinApplet) super.e(id);
    }

    private final String a(FinAppletType finAppletType) {
        if (finAppletType == FinAppletType.RELEASE) {
            return null;
        }
        return finAppletType.getValue();
    }

    @Override // com.finogeeks.lib.applet.d.filestore.e, com.finogeeks.lib.applet.d.filestore.FileStore
    public synchronized List<FinApplet> e() {
        return super.e();
    }

    @Override // com.finogeeks.lib.applet.d.filestore.e, com.finogeeks.lib.applet.d.filestore.FileStore
    public synchronized void c(String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        super.c(id);
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public FinApplet a(String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        return (FinApplet) getA().fromJson(content, FinApplet.class);
    }

    public final synchronized FinApplet a(String id, FinAppletType appType, boolean z) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        return (FinApplet) super.a(id, a(appType), z);
    }

    public final synchronized FinApplet a(String id, FinAppletType appType) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        return (FinApplet) super.b(id, a(appType));
    }

    @Override // com.finogeeks.lib.applet.d.filestore.e, com.finogeeks.lib.applet.d.filestore.FileStore
    public synchronized void a() {
        super.a();
    }
}
