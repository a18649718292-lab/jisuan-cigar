package com.finogeeks.lib.applet.appletdir;

import android.content.Context;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.utils.c1;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletTempDirProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0014¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "Lcom/finogeeks/lib/applet/appletdir/AbsAppletDirProvider;", f.X, "Landroid/content/Context;", "finAppletStoreName", "", "frameworkVersion", "appId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDirForWrite", "Ljava/io/File;", "getDirsForRead", "", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletTempDirProvider extends AbsAppletDirProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DIR_NAME = "temp";

    /* JADX INFO: compiled from: AppletTempDirProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider$Companion;", "", "()V", "DIR_NAME", "", "createByAppConfig", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", f.X, "Landroid/content/Context;", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final AppletTempDirProvider createByAppConfig(Context context, AppConfig appConfig) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
            String finAppletStoreName = appConfig.getFinAppletStoreName();
            Intrinsics.checkExpressionValueIsNotNull(finAppletStoreName, "appConfig.finAppletStoreName");
            String frameworkVersion = appConfig.getFrameworkVersion();
            Intrinsics.checkExpressionValueIsNotNull(frameworkVersion, "appConfig.frameworkVersion");
            String appId = appConfig.getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "appConfig.appId");
            return new AppletTempDirProvider(context, finAppletStoreName, frameworkVersion, appId);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletTempDirProvider(Context context, String finAppletStoreName, String frameworkVersion, String appId) {
        super(context, finAppletStoreName, frameworkVersion, appId);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppletStoreName, "finAppletStoreName");
        Intrinsics.checkParameterIsNotNull(frameworkVersion, "frameworkVersion");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
    }

    @JvmStatic
    public static final AppletTempDirProvider createByAppConfig(Context context, AppConfig appConfig) {
        return INSTANCE.createByAppConfig(context, appConfig);
    }

    @Override // com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider
    public File getDirForWrite() {
        File file = new File(new File(c1.l(getContext(), getFinAppletStoreName(), getAppId()), DIR_NAME), getUserDir());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider
    protected List<File> getDirsForRead() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new File(new File(c1.l(getContext(), getFinAppletStoreName(), getAppId()), DIR_NAME), getUserDir()));
        File file = new File(c1.a(getContext(), getFinAppletStoreName(), getFrameworkVersion(), getAppId()), DIR_NAME);
        arrayList.add(new File(file, getUserDir()));
        arrayList.add(file);
        return arrayList;
    }
}
