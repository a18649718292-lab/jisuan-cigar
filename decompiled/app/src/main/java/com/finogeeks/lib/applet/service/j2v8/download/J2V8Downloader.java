package com.finogeeks.lib.applet.service.j2v8.download;

import android.content.Context;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.e;
import com.finogeeks.lib.applet.f.d.d;
import com.finogeeks.lib.applet.f.d.n;
import com.finogeeks.lib.applet.f.d.t;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.net.FinHttpManager;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.i1;
import com.finogeeks.lib.applet.utils.l1;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.e.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: J2V8Downloader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/download/J2V8Downloader;", "", "Landroid/content/Context;", f.X, "<init>", "(Landroid/content/Context;)V", "", "downloadJ2V8So", "()V", "Ljava/io/File;", "downloadingFile", "renameAndUnzipFile", "(Ljava/io/File;)V", "Landroid/content/Context;", "", "getJ2V8DownloadUrl", "()Ljava/lang/String;", "j2V8DownloadUrl", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class J2V8Downloader {
    private final Context a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.e.a$a */
    /* JADX INFO: compiled from: J2V8Downloader.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.e.a$b */
    /* JADX INFO: compiled from: J2V8Downloader.kt */
    public static final class b implements com.finogeeks.lib.applet.f.c.f {
        b() {
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            FLog.e$default("J2V8Downloader", "J2V8 download failed", null, 4, null);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0088 A[PHI: r1 r5
  0x0088: PHI (r1v2 com.finogeeks.lib.applet.f.d.d) = (r1v1 com.finogeeks.lib.applet.f.d.d), (r1v3 com.finogeeks.lib.applet.f.d.d) binds: [B:23:0x0086, B:18:0x007c] A[DONT_GENERATE, DONT_INLINE]
  0x0088: PHI (r5v9 boolean) = (r5v8 boolean), (r5v15 boolean) binds: [B:23:0x0086, B:18:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(e call, c0 response) {
            boolean z;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            d dVarA = null;
            if (!response.s()) {
                FLog.e$default("J2V8Downloader", "J2V8 download failed httpCode：" + response.d() + " message: " + response.t(), null, 4, null);
                return;
            }
            String strA = c1.a(J2V8Downloader.this.a);
            File file = new File(strA);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(strA, "j2v8Downloading");
            try {
                if (file2.exists()) {
                    file2.delete();
                }
                t tVarA = n.a(file2);
                Intrinsics.checkExpressionValueIsNotNull(tVarA, "Okio.sink(downloadingFile)");
                dVarA = n.a(tVarA);
                d0 d0VarA = response.a();
                if (d0VarA != null) {
                    dVarA.a(d0VarA.q());
                }
                dVarA.close();
                z = true;
                if (dVarA != null) {
                    dVarA.close();
                }
            } catch (Throwable th) {
                try {
                    FLog.e("J2V8Downloader", "save j2v8 failed", th);
                    z = false;
                    if (dVarA != null) {
                        dVarA.close();
                    }
                } catch (Throwable th2) {
                    if (dVarA != null) {
                        dVarA.close();
                    }
                    throw th2;
                }
            }
            if (z) {
                J2V8Downloader.this.a(file2);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.service.j2v8.e.a$c */
    /* JADX INFO: compiled from: J2V8Downloader.kt */
    public static final class c implements i1 {
        c() {
        }

        @Override // com.finogeeks.lib.applet.utils.i1
        public void onFailure(String str) {
            FLog.d$default("J2V8Downloader", "j2v8 unzip failure", null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.utils.i1
        public void onSuccess() {
            FLog.d$default("J2V8Downloader", "j2v8 unzip success", null, 4, null);
        }
    }

    static {
        new a(null);
    }

    public J2V8Downloader(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.a = context;
    }

    private final String b() {
        String strA = com.finogeeks.lib.applet.utils.n.a();
        if (strA == null) {
            return "https://www-cdn.finclip.com/sdk/j2v8/arm64-v8a01.zip";
        }
        int iHashCode = strA.hashCode();
        if (iHashCode == -806050265) {
            return strA.equals("x86_64") ? "https://www-cdn.finclip.com/sdk/j2v8/x86_64.zip" : "https://www-cdn.finclip.com/sdk/j2v8/arm64-v8a01.zip";
        }
        if (iHashCode == 117110) {
            return strA.equals("x86") ? "https://www-cdn.finclip.com/sdk/j2v8/x86.zip" : "https://www-cdn.finclip.com/sdk/j2v8/arm64-v8a01.zip";
        }
        if (iHashCode == 145444210) {
            return strA.equals("armeabi-v7a") ? "https://www-cdn.finclip.com/sdk/j2v8/armeabi-v7a.zip" : "https://www-cdn.finclip.com/sdk/j2v8/arm64-v8a01.zip";
        }
        if (iHashCode != 1431565292) {
            return "https://www-cdn.finclip.com/sdk/j2v8/arm64-v8a01.zip";
        }
        strA.equals("arm64-v8a");
        return "https://www-cdn.finclip.com/sdk/j2v8/arm64-v8a01.zip";
    }

    public final void a() {
        FinHttpManager.INSTANCE.getInstance().getOkhttpClient().a(new a0.a().b(b()).a()).a(new b());
    }

    public final void a(File downloadingFile) {
        Intrinsics.checkParameterIsNotNull(downloadingFile, "downloadingFile");
        File file = new File(c1.a(this.a) + "j2v8Downloaded");
        if (file.exists()) {
            file.delete();
        }
        downloadingFile.renameTo(file);
        String strB = c1.b(this.a);
        File file2 = new File(strB);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        l1.a(file.getPath(), strB, (24 & 4) != 0 ? null : null, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : new c());
    }
}
