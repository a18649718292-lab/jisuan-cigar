package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.s;
import com.google.gson.Gson;
import com.huawei.hms.network.embedded.g4;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FileStore.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u0007H&¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0004¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H&¢\u0006\u0004\b\u0015\u0010\rJ\u0019\u0010#\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010#\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\nJ%\u0010#\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0015\u001a\u00020\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b#\u0010%J\u0017\u0010'\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u001a\u0010-\u001a\u00020,8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00104\u001a\u00020\u00078DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u001e¨\u00066"}, d2 = {"Lcom/finogeeks/lib/applet/db/filestore/FileStore;", "", "T", "Landroid/content/Context;", f.X, "<init>", "(Landroid/content/Context;)V", "", "content", "convert2Model", "(Ljava/lang/String;)Ljava/lang/Object;", "entity", "convert2String", "(Ljava/lang/Object;)Ljava/lang/String;", "Ljava/io/File;", "file", "", "createFile", "(Ljava/io/File;)V", "decrypt", "(Ljava/lang/String;)Ljava/lang/String;", "id", "delete", "(Ljava/lang/String;)V", "subId", "(Ljava/lang/String;Ljava/lang/String;)V", "deleteAll", "()V", "encrypt", "getDirectory", "()Ljava/lang/String;", "getFile", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "getFilePath", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "load", "(Ljava/io/File;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "", "loadAll", "()Ljava/util/List;", "save", "(Ljava/lang/Object;)V", "Landroid/content/Context;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "root$delegate", "Lkotlin/Lazy;", "getRoot", "root", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class FileStore<T> {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileStore.class), "root", "getRoot()Ljava/lang/String;"))};
    private final Gson a;
    private final Lazy b;
    private final Context c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.g$a */
    /* JADX INFO: compiled from: FileStore.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.g$b */
    /* JADX INFO: compiled from: FileStore.kt */
    static final class b extends Lambda implements Function1<File, Unit> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.b = str;
        }

        public final void a(File dir) {
            Intrinsics.checkParameterIsNotNull(dir, "dir");
            File[] fileArrListFiles = dir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    Intrinsics.checkExpressionValueIsNotNull(file, "file");
                    if (file.isDirectory()) {
                        a(file);
                    } else if (Intrinsics.areEqual(file.getName(), this.b)) {
                        file.delete();
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) {
            a(file);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.g$c */
    /* JADX INFO: compiled from: FileStore.kt */
    static final class c extends Lambda implements Function1<File, Unit> {
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list) {
            super(1);
            this.c = list;
        }

        public final void a(File dir) {
            Intrinsics.checkParameterIsNotNull(dir, "dir");
            File[] fileArrListFiles = dir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    Intrinsics.checkExpressionValueIsNotNull(file, "file");
                    if (file.isDirectory()) {
                        a(file);
                    } else {
                        Object objB = FileStore.this.b(file);
                        if (objB != null) {
                            this.c.add(objB);
                        }
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) {
            a(file);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.g$d */
    /* JADX INFO: compiled from: FileStore.kt */
    static final class d extends Lambda implements Function0<String> {
        public static final d b = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "/" + c1.a() + "/store";
        }
    }

    static {
        new a(null);
    }

    public FileStore(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.c = context;
        Gson gSon = CommonKt.getGSon();
        Intrinsics.checkExpressionValueIsNotNull(gSon, "gSon");
        this.a = gSon;
        this.b = LazyKt.lazy(d.b);
    }

    public abstract T a(String str);

    public synchronized T b(String id, String str) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        return b(a(id, str));
    }

    public abstract String b();

    public abstract String b(T t);

    /* JADX INFO: renamed from: c, reason: from getter */
    protected final Gson getA() {
        return this.a;
    }

    protected final String d() {
        Lazy lazy = this.b;
        KProperty kProperty = d[0];
        return (String) lazy.getValue();
    }

    public String d(T entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        return null;
    }

    protected final synchronized String d(String content) {
        String strEncodeContentBySM;
        Intrinsics.checkParameterIsNotNull(content, "content");
        strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(content);
        Intrinsics.checkExpressionValueIsNotNull(strEncodeContentBySM, "FinClipSDKCoreUtil.getFi…ncodeContentBySM(content)");
        return strEncodeContentBySM;
    }

    public synchronized T e(String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        if (id.length() == 0) {
            return null;
        }
        return b(a(this, id, null, 2, null));
    }

    public synchronized void a() {
        File file = new File(this.c.getFilesDir(), d() + b());
        if (file.isDirectory()) {
            s.b(file.getAbsolutePath());
        }
    }

    public synchronized void c(T entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        try {
            File fileA = a(b(entity), d(entity));
            a(fileA);
            FilesKt.writeText$default(fileA, d(a(entity)), null, 2, null);
        } catch (Exception e) {
            FLog.e("FileStore", "save file error", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T b(File file) {
        if (!file.exists() || file.isDirectory()) {
            return null;
        }
        return a(b(FilesKt.readText$default(file, null, 1, null)));
    }

    public synchronized List<T> e() {
        File file = new File(this.c.getFilesDir(), d() + b());
        if (!file.isDirectory()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        new c(arrayList).a(file);
        return arrayList;
    }

    public String a(T entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        String json = this.a.toJson(entity);
        Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(entity)");
        return json;
    }

    public static /* synthetic */ File a(FileStore fileStore, String str, String str2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            return fileStore.a(str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFile");
    }

    protected final synchronized String b(String content) {
        String strDecodeContentBySM;
        Intrinsics.checkParameterIsNotNull(content, "content");
        if (!StringsKt.startsWith$default(content, "__&SM&__", false, 2, (Object) null)) {
            content = "__&SM&__" + content;
        }
        strDecodeContentBySM = FinClipSDKCoreUtil.b.a().decodeContentBySM(content);
        Intrinsics.checkExpressionValueIsNotNull(strDecodeContentBySM, "FinClipSDKCoreUtil.getFi…deContentBySM(encryptStr)");
        return strDecodeContentBySM;
    }

    protected final File a(String id, String str) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        String strC = c(id, str);
        return new File(this.c.getFilesDir(), d() + g4.n + strC);
    }

    public synchronized void c(String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        File file = new File(this.c.getFilesDir(), d() + b());
        if (file.isDirectory()) {
            new b(id).a(file);
        }
    }

    protected final void a(File file) throws IOException {
        File parentFile;
        Intrinsics.checkParameterIsNotNull(file, "file");
        File parentFile2 = file.getParentFile();
        if ((parentFile2 == null || !parentFile2.exists()) && (parentFile = file.getParentFile()) != null) {
            parentFile.mkdirs();
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    private final String c(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return b() + g4.n + str;
        }
        return b() + "/" + str2 + g4.n + str;
    }
}
