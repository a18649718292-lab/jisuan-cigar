package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.l, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SingleFileStore.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0011\u001a\u00020\tH\u0016J\u0017\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\tH&¢\u0006\u0002\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\b\u0010\u0017\u001a\u00020\rH\u0016J\u0014\u0010\u0018\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\u001a\u001a\u00020\r2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0015\u0010\u001e\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0015J\u0016\u0010\b\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\u0010\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0016J\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0016\u0010 \u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\u0013\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fR\u0014\u0010\b\u001a\u00020\tX\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/db/filestore/SingleFileStore;", "T", "", "Lcom/finogeeks/lib/applet/db/filestore/FileStore;", "", f.X, "Landroid/content/Context;", "(Landroid/content/Context;)V", "id", "", "getId", "()Ljava/lang/String;", "append", "", "entity", "(Ljava/lang/Object;)V", "convert2Model", "content", "convert2SingleModel", "(Ljava/lang/String;)Ljava/lang/Object;", "convert2SingleString", "(Ljava/lang/Object;)Ljava/lang/String;", "convert2String", "delete", "deleteList", "deleteSingle", "deleteWhen", "predicate", "Lkotlin/Function1;", "", "entityId", "load", "save", "update", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class SingleFileStore<T> extends FileStore<List<? extends T>> {
    private final String e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.l$a */
    /* JADX INFO: compiled from: SingleFileStore.kt */
    static final class a extends Lambda implements Function1<T, String> {
        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(T it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            String json = SingleFileStore.this.getA().toJson(it);
            Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(it)");
            return json;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.l$b */
    /* JADX INFO: compiled from: SingleFileStore.kt */
    static final class b extends Lambda implements Function1<T, Boolean> {
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list) {
            super(1);
            this.c = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return Boolean.valueOf(invoke2(obj));
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2(T it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            List list = this.c;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(SingleFileStore.this.g(it2.next()));
            }
            return arrayList.contains(SingleFileStore.this.g(it));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.l$c */
    /* JADX INFO: compiled from: SingleFileStore.kt */
    static final class c extends Lambda implements Function1<T, Boolean> {
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(1);
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return Boolean.valueOf(invoke2(obj));
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2(T it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return Intrinsics.areEqual(SingleFileStore.this.g(it), this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.l$d */
    /* JADX INFO: compiled from: SingleFileStore.kt */
    static final class d extends Lambda implements Function1<T, String> {
        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(T it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            SingleFileStore singleFileStore = SingleFileStore.this;
            return singleFileStore.d(singleFileStore.f(it));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.l$e */
    /* JADX INFO: compiled from: SingleFileStore.kt */
    static final class e extends Lambda implements Function1<T, Boolean> {
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Object obj) {
            super(1);
            this.c = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return Boolean.valueOf(invoke2(obj));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2(T it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return Intrinsics.areEqual(SingleFileStore.this.g(it), SingleFileStore.this.g(this.c));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleFileStore(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.e = "data";
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String b(List<? extends T> entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        return this.e;
    }

    public synchronized void d(List<? extends T> entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        try {
            File fileA = FileStore.a(this, b((List) entity), null, 2, null);
            a(fileA);
            FilesKt.writeText$default(fileA, CollectionsKt.joinToString$default(entity, "\n", null, null, 0, null, new d(), 30, null) + "\n", null, 2, null);
        } catch (Exception e2) {
            FLog.e("FileStore", "save error", e2);
        }
    }

    public synchronized void e(T entity) {
        try {
            Intrinsics.checkParameterIsNotNull(entity, "entity");
            try {
                File fileA = FileStore.a(this, this.e, null, 2, null);
                a(fileA);
                String content = getA().toJson(entity);
                Intrinsics.checkExpressionValueIsNotNull(content, "content");
                FilesKt.appendText$default(fileA, d(content) + "\n", null, 2, null);
            } catch (Exception e2) {
                FLog.e("FileStore", "append error", e2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract T f(String str);

    public synchronized void f() {
        c(this.e);
    }

    public abstract String g(T t);

    public synchronized List<T> g() {
        return e(this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void h(T entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        List<T> listG = g();
        if (listG == null) {
            listG = CollectionsKt.emptyList();
        }
        List<? extends T> mutableList = CollectionsKt.toMutableList((Collection) listG);
        CollectionsKt.removeAll((List) mutableList, (Function1) new e(entity));
        mutableList.add(entity);
        d((List) mutableList);
    }

    public final synchronized void b(List<? extends T> entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        List<T> listG = g();
        if (listG == null) {
            listG = CollectionsKt.emptyList();
        }
        List<? extends T> mutableList = CollectionsKt.toMutableList((Collection) listG);
        CollectionsKt.removeAll((List) mutableList, (Function1) new b(entity));
        d((List) mutableList);
    }

    public String f(T entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        String json = getA().toJson(entity);
        Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(entity)");
        return json;
    }

    public final synchronized void g(String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        List<T> listG = g();
        if (listG == null) {
            listG = CollectionsKt.emptyList();
        }
        List<? extends T> mutableList = CollectionsKt.toMutableList((Collection) listG);
        CollectionsKt.removeAll((List) mutableList, (Function1) new c(id));
        d((List) mutableList);
    }

    public final synchronized void a(Function1<? super T, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        List<T> listG = g();
        if (listG == null) {
            listG = CollectionsKt.emptyList();
        }
        List<? extends T> mutableList = CollectionsKt.toMutableList((Collection) listG);
        CollectionsKt.removeAll((List) mutableList, (Function1) predicate);
        d((List) mutableList);
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public List<T> a(String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        List listSplit$default = StringsKt.split$default((CharSequence) content, new String[]{"\n"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (T t : listSplit$default) {
            if (((String) t).length() > 0) {
                arrayList.add(t);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            T tF = f((String) it.next());
            if (tF != null) {
                arrayList2.add(tF);
            }
        }
        return arrayList2;
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public synchronized List<T> e(String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        File fileA = FileStore.a(this, id, null, 2, null);
        if (!fileA.exists()) {
            return null;
        }
        List lines$default = FilesKt.readLines$default(fileA, null, 1, null);
        ArrayList arrayList = new ArrayList();
        for (T t : lines$default) {
            if (!StringsKt.isBlank((String) t)) {
                arrayList.add(t);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            T tF = f(b((String) it.next()));
            if (tF != null) {
                arrayList2.add(tF);
            }
        }
        return arrayList2;
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public String a(List<? extends T> entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        return CollectionsKt.joinToString$default(entity, "\n", null, null, 0, null, new a(), 30, null);
    }
}
