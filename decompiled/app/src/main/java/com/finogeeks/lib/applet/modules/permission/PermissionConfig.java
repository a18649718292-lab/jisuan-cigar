package com.finogeeks.lib.applet.modules.permission;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PermissionConfig {
    public static final String READ_EXTERNAL_STORAGE = "android.permission.READ_EXTERNAL_STORAGE";
    public static final String READ_MEDIA_IMAGES = "android.permission.READ_MEDIA_IMAGES";
    public static final String READ_MEDIA_VIDEO = "android.permission.READ_MEDIA_VIDEO";
    public static final String READ_MEDIA_VISUAL_USER_SELECTED = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED";
    public static final String WRITE_EXTERNAL_STORAGE = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    public static String[] getReadPermissionArray(Context context, List<String> list) {
        char c;
        if ((list.contains("image") && list.contains("video")) || list.contains("mix")) {
            c = 0;
        } else if (list.contains("image")) {
            c = 1;
        } else if (list.contains("video")) {
            c = 2;
        } else {
            c = 0;
        }
        if (!SdkVersionUtils.isUPSIDE_DOWN_CAKE()) {
            if (!SdkVersionUtils.isTIRAMISU()) {
                return new String[]{READ_EXTERNAL_STORAGE};
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            if (c == 1) {
                return i >= 33 ? new String[]{READ_MEDIA_IMAGES} : new String[]{READ_EXTERNAL_STORAGE};
            }
            if (c == 2) {
                return i >= 33 ? new String[]{READ_MEDIA_VIDEO} : new String[]{READ_EXTERNAL_STORAGE};
            }
            return i >= 33 ? new String[]{READ_MEDIA_IMAGES, READ_MEDIA_VIDEO} : new String[]{READ_EXTERNAL_STORAGE};
        }
        int i2 = context.getApplicationInfo().targetSdkVersion;
        if (c == 1) {
            if (i2 >= 34) {
                return new String[]{READ_MEDIA_VISUAL_USER_SELECTED, READ_MEDIA_IMAGES};
            }
            return i2 == 33 ? new String[]{READ_MEDIA_IMAGES} : new String[]{READ_EXTERNAL_STORAGE};
        }
        if (c == 2) {
            if (i2 >= 34) {
                return new String[]{READ_MEDIA_VISUAL_USER_SELECTED, READ_MEDIA_VIDEO};
            }
            return i2 == 33 ? new String[]{READ_MEDIA_VIDEO} : new String[]{READ_EXTERNAL_STORAGE};
        }
        if (i2 >= 34) {
            return new String[]{READ_MEDIA_VISUAL_USER_SELECTED, READ_MEDIA_IMAGES, READ_MEDIA_VIDEO};
        }
        return i2 == 33 ? new String[]{READ_MEDIA_IMAGES, READ_MEDIA_VIDEO} : new String[]{READ_EXTERNAL_STORAGE};
    }
}
