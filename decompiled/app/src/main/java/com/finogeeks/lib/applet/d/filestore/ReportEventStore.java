package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import com.finogeeks.lib.applet.db.entity.ReportEvent;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.j, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ReportEventStore.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0011\u0010\"\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/db/filestore/ReportEventStore;", "Lcom/finogeeks/lib/applet/db/filestore/SingleFileStore;", "Lcom/finogeeks/lib/applet/db/entity/ReportEvent;", "Landroid/content/Context;", f.X, "", "apiUrl", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "entity", "", "append", "(Lcom/finogeeks/lib/applet/db/entity/ReportEvent;)V", "content", "convert2SingleModel", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/db/entity/ReportEvent;", "id", "delete", "(Ljava/lang/String;)V", "entityId", "(Lcom/finogeeks/lib/applet/db/entity/ReportEvent;)Ljava/lang/String;", "getDirectory", "()Ljava/lang/String;", "", "load", "(Ljava/lang/String;)Ljava/util/List;", "save", "(Ljava/util/List;)V", "", "_eventSize", "Ljava/lang/Integer;", "Ljava/lang/String;", "getEventSize", "()I", "eventSize", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ReportEventStore extends SingleFileStore<ReportEvent> {
    private Integer f;
    private final String g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.j$a */
    /* JADX INFO: compiled from: ReportEventStore.kt */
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
    public ReportEventStore(Context context, String apiUrl) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        this.g = apiUrl;
    }

    public synchronized void a(ReportEvent entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        Integer num = this.f;
        this.f = num != null ? Integer.valueOf(num.intValue() + 1) : null;
        super.e(entity);
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public String b() {
        return "/reportevent/" + this.g;
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public synchronized void c(String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        this.f = null;
        super.c(id);
    }

    @Override // com.finogeeks.lib.applet.d.filestore.SingleFileStore
    public synchronized void d(List<? extends ReportEvent> entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        this.f = Integer.valueOf(entity.size());
        super.d((List) entity);
    }

    @Override // com.finogeeks.lib.applet.d.filestore.SingleFileStore, com.finogeeks.lib.applet.d.filestore.FileStore
    public synchronized List<ReportEvent> e(String id) {
        List<ReportEvent> listE;
        Intrinsics.checkParameterIsNotNull(id, "id");
        listE = super.e(id);
        this.f = listE != null ? Integer.valueOf(listE.size()) : null;
        return listE;
    }

    @Override // com.finogeeks.lib.applet.d.filestore.SingleFileStore
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String g(ReportEvent entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        String id = entity.getId();
        Intrinsics.checkExpressionValueIsNotNull(id, "entity.id");
        return id;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.finogeeks.lib.applet.d.filestore.SingleFileStore
    public ReportEvent f(String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        try {
            return (ReportEvent) getA().fromJson(content, ReportEvent.class);
        } catch (Exception e) {
            FLog.e("ReportEventStore", "convert2SingleModel error\n" + content, e);
            e.printStackTrace();
            return null;
        }
    }
}
