package com.finogeeks.lib.applet.utils;

import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.q, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FileDownloader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ9\u0010\t\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\t\u0010\u000eR#\u0010\u0015\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/utils/FileDownloader;", "", "<init>", "()V", "", ImagesContract.URL, "fileParentPath", "fileName", "Ljava/io/File;", "downloadFile", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "callback", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "client$delegate", "Lkotlin/Lazy;", "getClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "client", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FileDownloader {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileDownloader.class), "client", "getClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};
    private final Lazy a = LazyKt.lazy(b.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.q$a */
    /* JADX INFO: compiled from: FileDownloader.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.q$b */
    /* JADX INFO: compiled from: FileDownloader.kt */
    static final class b extends Lambda implements Function0<com.finogeeks.lib.applet.f.c.x> {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.f.c.x invoke() {
            com.finogeeks.lib.applet.f.c.x.b bVarD = new com.finogeeks.lib.applet.f.c.x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS);
            Intrinsics.checkExpressionValueIsNotNull(bVarD, "OkHttpClient.Builder()\n …ut(100, TimeUnit.SECONDS)");
            return com.finogeeks.lib.applet.modules.ext.t.b(bVarD).a();
        }
    }

    static {
        new a(null);
    }

    private final com.finogeeks.lib.applet.f.c.x a() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (com.finogeeks.lib.applet.f.c.x) lazy.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf  */
    /* JADX WARN: Multi-variable type inference failed */
    public final File a(String str, String str2, String str3) throws Throwable {
        InputStream inputStreamA;
        IOException e;
        FileOutputStream fileOutputStream;
        File file;
        int iD;
        String strT;
        String str4 = null;
        if (str == null || StringsKt.isBlank(str)) {
            FLog.d$default("FileDownloader", "Url is " + str, null, 4, null);
            return null;
        }
        if (str2 == null || StringsKt.isBlank(str2)) {
            FLog.d$default("FileDownloader", "File path is " + str2, null, 4, null);
            return null;
        }
        if (str3 == null || StringsKt.isBlank(str3)) {
            FLog.d$default("FileDownloader", "File name is " + str3, null, 4, null);
            return null;
        }
        com.finogeeks.lib.applet.f.c.c0 c0VarC = a().a(new com.finogeeks.lib.applet.f.c.a0.a().b(str).a()).c();
        File file2 = new File(str2);
        if (!file2.exists()) {
            try {
                file2.mkdirs();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        try {
            try {
                com.finogeeks.lib.applet.f.c.d0 d0VarA = c0VarC.a();
                if (d0VarA == null) {
                    Intrinsics.throwNpe();
                }
                inputStreamA = d0VarA.a();
                try {
                    file = new File(str2, str3);
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[4096];
                        Ref.IntRef intRef = new Ref.IntRef();
                        while (true) {
                            int i = inputStreamA.read(bArr);
                            intRef.element = i;
                            if (i < 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, intRef.element);
                        }
                        fileOutputStream.flush();
                        x.a(inputStreamA, fileOutputStream);
                    } catch (IOException e3) {
                        e = e3;
                        e.printStackTrace();
                        x.a(inputStreamA, fileOutputStream);
                        file = null;
                    }
                } catch (IOException e4) {
                    e = e4;
                    e = e;
                    fileOutputStream = null;
                    e.printStackTrace();
                    x.a(inputStreamA, fileOutputStream);
                    file = null;
                    iD = c0VarC.d();
                    FLog.d$default("FileDownloader", "statusCode : " + iD, null, 4, null);
                    if (iD == 200) {
                        if (file == null) {
                            return file;
                        }
                        FLog.d$default("FileDownloader", "File is null", null, 4, null);
                        return null;
                    }
                    strT = c0VarC.t();
                    if (strT == null) {
                        strT = "";
                    }
                    FLog.d$default("FileDownloader", strT, null, 4, null);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    x.a(inputStreamA, str4);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                str4 = str2;
            }
        } catch (IOException e5) {
            e = e5;
            inputStreamA = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamA = null;
        }
        iD = c0VarC.d();
        FLog.d$default("FileDownloader", "statusCode : " + iD, null, 4, null);
        if (iD == 200) {
            if (file == null) {
                return file;
            }
            FLog.d$default("FileDownloader", "File is null", null, 4, null);
            return null;
        }
        strT = c0VarC.t();
        if (strT == null) {
            strT = "";
        }
        FLog.d$default("FileDownloader", strT, null, 4, null);
        return null;
    }
}
