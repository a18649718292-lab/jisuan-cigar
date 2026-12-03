package com.finogeeks.lib.applet.sync;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.i.framework.FrameworkUtils;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.i1;
import com.finogeeks.lib.applet.utils.l1;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: LocalFrameworkSyncManager.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: compiled from: LocalFrameworkSyncManager.java */
    public interface a {
        void onResult(boolean z);
    }

    /* JADX INFO: compiled from: LocalFrameworkSyncManager.java */
    private static class b {
        private final Context a;
        private final String b;
        private final String c;
        private final a d;

        /* JADX INFO: compiled from: LocalFrameworkSyncManager.java */
        class a implements i1 {
            a() {
            }

            @Override // com.finogeeks.lib.applet.utils.i1
            public void onFailure(String str) {
                if (b.this.d != null) {
                    b.this.d.onResult(false);
                }
            }

            @Override // com.finogeeks.lib.applet.utils.i1
            public void onSuccess() throws IOException {
                FrameworkUtils.a.a(b.this.a, FinStoreConfig.LOCAL_FIN_STORE_NAME_MD5, FrameworkInfo.FRAMEWORK_EMPTY_VERSION, b.this.c);
                FLog.d("LocalFrameworkSyncManager", "unzip task is done");
                if (b.this.d != null) {
                    b.this.d.onResult(true);
                }
            }
        }

        b(Context context, String str, a aVar) {
            this.a = context;
            String str2 = context.getFilesDir().getAbsolutePath() + File.separator + c1.a() + "/" + FinStoreConfig.LOCAL_FIN_STORE_NAME_MD5 + "/js/environment-0.0.0/framework/";
            this.c = str2;
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.b = str;
            this.d = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            FrameworkUtils.a.a(this.a, FinStoreConfig.LOCAL_FIN_STORE_NAME_MD5, FrameworkInfo.FRAMEWORK_EMPTY_VERSION);
            l1.a(this.b, this.c, null, null, null, new a());
        }
    }

    public static void a(Context context, String str, a aVar) {
        new b(context, str, aVar).a();
    }
}
