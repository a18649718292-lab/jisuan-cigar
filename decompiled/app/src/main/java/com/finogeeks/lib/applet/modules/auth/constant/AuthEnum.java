package com.finogeeks.lib.applet.modules.auth.constant;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AuthEnum.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/auth/constant/AuthEnum;", "", "(Ljava/lang/String;I)V", "AUTH_USERINFO", "AUTH_USER_LOCATION", "AUTH_RECORD", "AUTH_READ_EXTERNAL_STORAGE", "AUTH_WRITE_EXTERNAL_STORAGE", "AUTH_CAMERA", "AUTH_BLUETOOTH", "AUTH_CONTACT", "AUTH_PHONE_NUMBER", "AUTH_ADD_CALENDAR", "AUTH_UNKNOWN", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public enum AuthEnum {
    AUTH_USERINFO,
    AUTH_USER_LOCATION,
    AUTH_RECORD,
    AUTH_READ_EXTERNAL_STORAGE,
    AUTH_WRITE_EXTERNAL_STORAGE,
    AUTH_CAMERA,
    AUTH_BLUETOOTH,
    AUTH_CONTACT,
    AUTH_PHONE_NUMBER,
    AUTH_ADD_CALENDAR,
    AUTH_UNKNOWN;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AuthEnum.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/modules/auth/constant/AuthEnum$Companion;", "", "()V", "getAuthEnumFromValue", "Lcom/finogeeks/lib/applet/modules/auth/constant/AuthEnum;", "value", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
        
            if (r2.equals(com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM) != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
        
            if (r2.equals("android.permission.CAMERA") != false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
        
            if (r2.equals(com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean.SCOPE_USER_LOCATION_BACKGROUND) != false) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
        
            if (r2.equals(com.finogeeks.lib.applet.modules.permission.PermissionConfig.READ_MEDIA_IMAGES) != false) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
        
            if (r2.equals(com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean.SCOPE_CAMERA) != false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
        
            if (r2.equals("android.permission.ACCESS_COARSE_LOCATION") != false) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0087, code lost:
        
            if (r2.equals(com.finogeeks.lib.applet.modules.permission.PermissionConfig.READ_EXTERNAL_STORAGE) != false) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0092, code lost:
        
            if (r2.equals(com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean.SCOPE_USER_LOCATION) != false) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00b1, code lost:
        
            if (r2.equals("android.permission.ACCESS_FINE_LOCATION") != false) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
        
            return com.finogeeks.lib.applet.modules.auth.constant.AuthEnum.AUTH_WRITE_EXTERNAL_STORAGE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
        
            return com.finogeeks.lib.applet.modules.auth.constant.AuthEnum.AUTH_CAMERA;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
        
            return com.finogeeks.lib.applet.modules.auth.constant.AuthEnum.AUTH_READ_EXTERNAL_STORAGE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
        
            return com.finogeeks.lib.applet.modules.auth.constant.AuthEnum.AUTH_USER_LOCATION;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        
            if (r2.equals(com.finogeeks.lib.applet.modules.permission.PermissionConfig.WRITE_EXTERNAL_STORAGE) != false) goto L13;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.finogeeks.lib.applet.modules.auth.constant.AuthEnum getAuthEnumFromValue(java.lang.String r2) {
            /*
                Method dump skipped, instruction units count: 252
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.modules.auth.constant.AuthEnum.Companion.getAuthEnumFromValue(java.lang.String):com.finogeeks.lib.applet.modules.auth.constant.AuthEnum");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmStatic
    public static final AuthEnum getAuthEnumFromValue(String str) {
        return INSTANCE.getAuthEnumFromValue(str);
    }
}
