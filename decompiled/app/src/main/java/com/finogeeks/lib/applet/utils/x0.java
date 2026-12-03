package com.finogeeks.lib.applet.utils;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.InputStream;

/* JADX INFO: compiled from: ResourceUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class x0 {

    /* JADX INFO: compiled from: ResourceUtils.java */
    public static class a {
        public InputStream a;

        public a(InputStream inputStream, String str) {
            this.a = inputStream;
        }
    }

    public static a a(Context context, Uri uri, String str) {
        String fileExtensionFromUrl;
        try {
            if (TextUtils.isEmpty(str) && (str = context.getContentResolver().getType(uri)) == null && (fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString().toLowerCase())) != null) {
                str = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
            }
            context.grantUriPermission(context.getPackageName(), uri, 1);
            return new a(context.getContentResolver().openInputStream(uri), str);
        } catch (Exception e) {
            Log.e("ResourceUtils", "Failed to open resource input stream", e);
            return null;
        }
    }
}
