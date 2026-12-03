package com.finogeeks.lib.applet.modules.provider;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.utils.p0;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class FinAppletFileProvider extends FileProvider {
    public static Uri a(Context context, File file) {
        FinAppConfig finAppConfig;
        try {
            return FileProvider.getUriForFile(context, context.getPackageName() + ".finapplet.provider", file);
        } catch (IllegalArgumentException e) {
            if (p0.b(context)) {
                finAppConfig = FinAppEnv.INSTANCE.getFinAppConfig();
            } else {
                finAppConfig = p0.c(context) ? FinAppClient.INSTANCE.getFinAppConfig() : null;
            }
            if (finAppConfig == null || TextUtils.isEmpty(finAppConfig.getProductIdentification())) {
                throw e;
            }
            return FinCustomFileProvider.b.a(context, file);
        }
    }
}
