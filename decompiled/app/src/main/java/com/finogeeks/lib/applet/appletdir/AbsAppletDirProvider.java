package com.finogeeks.lib.applet.appletdir;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.p0;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AbsAppletDirProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\b&\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H$J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0005J\b\u0010\u0016\u001a\u00020\u0005H\u0004R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/appletdir/AbsAppletDirProvider;", "", f.X, "Landroid/content/Context;", "finAppletStoreName", "", "frameworkVersion", "appId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getContext", "()Landroid/content/Context;", "getFinAppletStoreName", "getFrameworkVersion", "getDirForWrite", "Ljava/io/File;", "getDirsForRead", "", "getExistsFileCompat", "fileName", "getFileCompat", "getUserDir", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class AbsAppletDirProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appId;
    private final Context context;
    private final String finAppletStoreName;
    private final String frameworkVersion;

    /* JADX INFO: compiled from: AbsAppletDirProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0007J,\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007J<\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002"}, d2 = {"Lcom/finogeeks/lib/applet/appletdir/AbsAppletDirProvider$Companion;", "", "()V", "convertFinFilePath", "", f.X, "Landroid/content/Context;", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "finFilePath", "strict", "", "finAppletStoreName", "frameworkVersion", "appId", "extractFinFileRelativePath", "input", "finapplet_release", "usrDirProvider", "Lcom/finogeeks/lib/applet/appletdir/AppletUsrDirProvider;", "tempDirProvider", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "storeDirProvider", "Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinClass(Companion.class), "usrDirProvider", "<v#0>")), Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinClass(Companion.class), "tempDirProvider", "<v#1>")), Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinClass(Companion.class), "storeDirProvider", "<v#2>"))};

        /* JADX INFO: compiled from: AbsAppletDirProvider.kt */
        static final class a extends Lambda implements Function0<AppletStoreDirProvider> {
            final /* synthetic */ Context b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, String str, String str2, String str3) {
                super(0);
                this.b = context;
                this.c = str;
                this.d = str2;
                this.e = str3;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AppletStoreDirProvider invoke() {
                return new AppletStoreDirProvider(this.b, this.c, this.d, this.e);
            }
        }

        /* JADX INFO: compiled from: AbsAppletDirProvider.kt */
        static final class b extends Lambda implements Function0<AppletTempDirProvider> {
            final /* synthetic */ Context b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, String str, String str2, String str3) {
                super(0);
                this.b = context;
                this.c = str;
                this.d = str2;
                this.e = str3;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AppletTempDirProvider invoke() {
                return new AppletTempDirProvider(this.b, this.c, this.d, this.e);
            }
        }

        /* JADX INFO: compiled from: AbsAppletDirProvider.kt */
        static final class c extends Lambda implements Function0<AppletUsrDirProvider> {
            final /* synthetic */ Context b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Context context, String str, String str2, String str3) {
                super(0);
                this.b = context;
                this.c = str;
                this.d = str2;
                this.e = str3;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AppletUsrDirProvider invoke() {
                return new AppletUsrDirProvider(this.b, this.c, this.d, this.e);
            }
        }

        private Companion() {
        }

        public static /* synthetic */ String convertFinFilePath$default(Companion companion, Context context, AppConfig appConfig, String str, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.convertFinFilePath(context, appConfig, str, z);
        }

        private final String extractFinFileRelativePath(String input) {
            List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"usr/", "temp/", "store/"});
            String strSubstringAfter = StringsKt.substringAfter(input, FinFileResourceUtil.SCHEME, "");
            for (String str : listListOf) {
                if (StringsKt.startsWith$default(strSubstringAfter, str, false, 2, (Object) null)) {
                    strSubstringAfter = StringsKt.substringAfter$default(strSubstringAfter, str, (String) null, 2, (Object) null);
                    break;
                }
            }
            if (strSubstringAfter.length() == 0) {
                return null;
            }
            return strSubstringAfter;
        }

        @JvmStatic
        public final String convertFinFilePath(Context context, AppConfig appConfig, String finFilePath) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
            Intrinsics.checkParameterIsNotNull(finFilePath, "finFilePath");
            String finAppletStoreName = appConfig.getFinAppletStoreName();
            Intrinsics.checkExpressionValueIsNotNull(finAppletStoreName, "appConfig.finAppletStoreName");
            String frameworkVersion = appConfig.getFrameworkVersion();
            Intrinsics.checkExpressionValueIsNotNull(frameworkVersion, "appConfig.frameworkVersion");
            String appId = appConfig.getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "appConfig.appId");
            String strConvertFinFilePath = convertFinFilePath(context, finAppletStoreName, frameworkVersion, appId, finFilePath, false);
            if (strConvertFinFilePath == null) {
                Intrinsics.throwNpe();
            }
            return strConvertFinFilePath;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final String convertFinFilePath(Context context, AppConfig appConfig, String finFilePath, boolean strict) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
            Intrinsics.checkParameterIsNotNull(finFilePath, "finFilePath");
            String finAppletStoreName = appConfig.getFinAppletStoreName();
            Intrinsics.checkExpressionValueIsNotNull(finAppletStoreName, "appConfig.finAppletStoreName");
            String frameworkVersion = appConfig.getFrameworkVersion();
            Intrinsics.checkExpressionValueIsNotNull(frameworkVersion, "appConfig.frameworkVersion");
            String appId = appConfig.getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "appConfig.appId");
            return convertFinFilePath(context, finAppletStoreName, frameworkVersion, appId, finFilePath, strict);
        }

        @JvmStatic
        public final String convertFinFilePath(Context context, String finAppletStoreName, String frameworkVersion, String appId, String finFilePath, boolean strict) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(finAppletStoreName, "finAppletStoreName");
            Intrinsics.checkParameterIsNotNull(frameworkVersion, "frameworkVersion");
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            Intrinsics.checkParameterIsNotNull(finFilePath, "finFilePath");
            Lazy lazy = LazyKt.lazy(new c(context, finAppletStoreName, frameworkVersion, appId));
            KProperty[] kPropertyArr = $$delegatedProperties;
            KProperty kProperty = kPropertyArr[0];
            Lazy lazy2 = LazyKt.lazy(new b(context, finAppletStoreName, frameworkVersion, appId));
            KProperty kProperty2 = kPropertyArr[1];
            Lazy lazy3 = LazyKt.lazy(new a(context, finAppletStoreName, frameworkVersion, appId));
            KProperty kProperty3 = kPropertyArr[2];
            if (!StringsKt.startsWith$default(finFilePath, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
                if (strict) {
                    return null;
                }
                return finFilePath;
            }
            if (!Intrinsics.areEqual(finFilePath, "finfile://usr/") && !Intrinsics.areEqual(finFilePath, "finfile://usr")) {
                if (!Intrinsics.areEqual(finFilePath, "finfile://temp/") && !Intrinsics.areEqual(finFilePath, "finfile://temp")) {
                    if (!Intrinsics.areEqual(finFilePath, "finfile://store/") && !Intrinsics.areEqual(finFilePath, "finfile://store")) {
                        String strExtractFinFileRelativePath = extractFinFileRelativePath(finFilePath);
                        if (strExtractFinFileRelativePath == null) {
                            return finFilePath;
                        }
                        if (StringsKt.startsWith$default(finFilePath, "finfile://usr/", false, 2, (Object) null)) {
                            if (strict) {
                                File existsFileCompat = ((AppletUsrDirProvider) lazy.getValue()).getExistsFileCompat(strExtractFinFileRelativePath);
                                if (existsFileCompat != null) {
                                    return existsFileCompat.getAbsolutePath();
                                }
                                return null;
                            }
                            return ((AppletUsrDirProvider) lazy.getValue()).getFileCompat(strExtractFinFileRelativePath).getAbsolutePath();
                        }
                        if (StringsKt.startsWith$default(finFilePath, "finfile://temp/", false, 2, (Object) null) || StringsKt.startsWith$default(strExtractFinFileRelativePath, "tmp_", false, 2, (Object) null)) {
                            if (strict) {
                                File existsFileCompat2 = ((AppletTempDirProvider) lazy2.getValue()).getExistsFileCompat(strExtractFinFileRelativePath);
                                if (existsFileCompat2 != null) {
                                    return existsFileCompat2.getAbsolutePath();
                                }
                                return null;
                            }
                            return ((AppletTempDirProvider) lazy2.getValue()).getFileCompat(strExtractFinFileRelativePath).getAbsolutePath();
                        }
                        if (!StringsKt.startsWith$default(finFilePath, "finfile://store/", false, 2, (Object) null) && !StringsKt.startsWith$default(strExtractFinFileRelativePath, "store_", false, 2, (Object) null)) {
                            return finFilePath;
                        }
                        if (strict) {
                            File existsFileCompat3 = ((AppletStoreDirProvider) lazy3.getValue()).getExistsFileCompat(strExtractFinFileRelativePath);
                            if (existsFileCompat3 != null) {
                                return existsFileCompat3.getAbsolutePath();
                            }
                            return null;
                        }
                        return ((AppletStoreDirProvider) lazy3.getValue()).getFileCompat(strExtractFinFileRelativePath).getAbsolutePath();
                    }
                    return ((AppletStoreDirProvider) lazy3.getValue()).getDirForWrite().getAbsolutePath();
                }
                return ((AppletTempDirProvider) lazy2.getValue()).getDirForWrite().getAbsolutePath();
            }
            return ((AppletUsrDirProvider) lazy.getValue()).getDirForWrite().getAbsolutePath();
        }
    }

    public AbsAppletDirProvider(Context context, String finAppletStoreName, String frameworkVersion, String appId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppletStoreName, "finAppletStoreName");
        Intrinsics.checkParameterIsNotNull(frameworkVersion, "frameworkVersion");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.context = context;
        this.finAppletStoreName = finAppletStoreName;
        this.frameworkVersion = frameworkVersion;
        this.appId = appId;
    }

    @JvmStatic
    public static final String convertFinFilePath(Context context, AppConfig appConfig, String str) {
        return INSTANCE.convertFinFilePath(context, appConfig, str);
    }

    @JvmStatic
    public static final String convertFinFilePath(Context context, AppConfig appConfig, String str, boolean z) {
        return INSTANCE.convertFinFilePath(context, appConfig, str, z);
    }

    @JvmStatic
    public static final String convertFinFilePath(Context context, String str, String str2, String str3, String str4, boolean z) {
        return INSTANCE.convertFinFilePath(context, str, str2, str3, str4, z);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final Context getContext() {
        return this.context;
    }

    public abstract File getDirForWrite();

    protected abstract List<File> getDirsForRead();

    public final File getExistsFileCompat(String fileName) {
        Intrinsics.checkParameterIsNotNull(fileName, "fileName");
        Iterator<File> it = getDirsForRead().iterator();
        while (it.hasNext()) {
            File file = new File(it.next(), fileName);
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    public final File getFileCompat(String fileName) {
        Intrinsics.checkParameterIsNotNull(fileName, "fileName");
        File existsFileCompat = getExistsFileCompat(fileName);
        return existsFileCompat != null ? existsFileCompat : new File(getDirForWrite(), fileName);
    }

    public final String getFinAppletStoreName() {
        return this.finAppletStoreName;
    }

    public final String getFrameworkVersion() {
        return this.frameworkVersion;
    }

    protected final String getUserDir() {
        String userId;
        String productIdentification;
        if (p0.c(this.context)) {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            if (finAppConfig != null) {
                userId = finAppConfig.getUserId();
                productIdentification = finAppConfig.getProductIdentification();
            } else {
                userId = null;
                productIdentification = null;
            }
        } else {
            userId = FinAppEnv.INSTANCE.getFinAppConfig().getUserId();
            productIdentification = FinAppEnv.INSTANCE.getFinAppConfig().getProductIdentification();
        }
        if (userId == null || userId.length() == 0) {
            return (productIdentification == null || productIdentification.length() == 0) ? "finapplet" : productIdentification;
        }
        String strA = b0.a(userId);
        Intrinsics.checkExpressionValueIsNotNull(strA, "MD5Utils.getMD5String(userId)");
        return strA;
    }
}
