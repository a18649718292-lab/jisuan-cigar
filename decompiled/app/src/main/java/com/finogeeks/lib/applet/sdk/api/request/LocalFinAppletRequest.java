package com.finogeeks.lib.applet.sdk.api.request;

import android.graphics.Bitmap;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.model.DebugInfo;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.p012rest.model.AppRuntimeDomain;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.p012rest.model.PackageConfig;
import com.finogeeks.lib.applet.utils.j;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalFinAppletRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 P2\u00020\u0001:\u0002OPBG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u001e\u0010\u001e\u001a\u00020\u00002\u0006\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020*J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010B\u001a\u00020!J\u0016\u0010C\u001a\u00020\u00002\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fJ\u000e\u0010+\u001a\u00020\u00002\u0006\u0010E\u001a\u00020*J\u0016\u00103\u001a\u00020\u00002\u000e\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u000fJ\u000e\u00106\u001a\u00020\u00002\u0006\u00106\u001a\u000205J\u000e\u0010F\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020GJ\u000e\u0010H\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%J\u000e\u0010I\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.J\u000e\u0010J\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u0003J\r\u0010L\u001a\u00020MH\u0010¢\u0006\u0002\bNR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR.\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\rR\"\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\rR\"\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001d@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u000e\u001a\u0004\u0018\u00010!@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\"\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\rR\u001e\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020*@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\"\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\u000e\u001a\u0004\u0018\u00010.@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R.\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0012R\u001e\u00106\u001a\u0002052\u0006\u0010\u000e\u001a\u000205@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020<X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>¨\u0006Q"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/LocalFinAppletRequest;", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;", "apiServer", "", "appId", "appVersion", "appTitle", "appAvatar", "startParams", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "frameworkPath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Ljava/lang/String;)V", "getApiServer", "()Ljava/lang/String;", "<set-?>", "", "appApiWhiteList", "getAppApiWhiteList", "()Ljava/util/List;", "getAppId", "Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;", "appRuntimeDomain", "getAppRuntimeDomain", "()Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;", "appType", "getAppType", "getAppVersion", "appVersionDescription", "getAppVersionDescription", "Lcom/finogeeks/lib/applet/sdk/api/request/LocalFinAppletRequest$AppletStartConfig;", "applet", "getApplet", "()Lcom/finogeeks/lib/applet/sdk/api/request/LocalFinAppletRequest$AppletStartConfig;", "Landroid/graphics/Bitmap;", "avatarBitmap", "getAvatarBitmap", "()Landroid/graphics/Bitmap;", "Lcom/finogeeks/lib/applet/model/DebugInfo;", "debugInfo", "getDebugInfo", "()Lcom/finogeeks/lib/applet/model/DebugInfo;", "getFrameworkPath", "", "frameworkUseCache", "getFrameworkUseCache", "()Z", "Lcom/finogeeks/lib/applet/rest/model/PackageConfig;", "packageConfig", "getPackageConfig", "()Lcom/finogeeks/lib/applet/rest/model/PackageConfig;", "Lcom/finogeeks/lib/applet/rest/model/Package;", "packages", "getPackages", "", "projectType", "getProjectType", "()I", "getStartParams", "()Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "type", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "getType", "()Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "appletPath", "appletPassword", "appletUseCache", "avatar", "extApiWhiteList", "whiteList", "useCache", "setAppType", "Lcom/finogeeks/lib/applet/modules/store/FinAppletType;", "setDebugInfo", "setPackageConfig", "setVersionDescription", "versionDescription", "toFinAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "toFinAppInfo$finapplet_release", "AppletStartConfig", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class LocalFinAppletRequest extends IFinAppletRequest {
    public static final String REAL_API_SERVER = "realApiServer";
    private final String apiServer;
    private List<String> appApiWhiteList;
    private final String appId;
    private AppRuntimeDomain appRuntimeDomain;
    private String appType;
    private final String appVersion;
    private String appVersionDescription;
    private AppletStartConfig applet;
    private Bitmap avatarBitmap;
    private DebugInfo debugInfo;
    private final String frameworkPath;
    private boolean frameworkUseCache;
    private PackageConfig packageConfig;
    private List<Package> packages;
    private int projectType;
    private final FinAppInfo.StartParams startParams;
    private final IFinAppletRequest.Type type;

    /* JADX INFO: compiled from: LocalFinAppletRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/LocalFinAppletRequest$AppletStartConfig;", "", "appletPath", "", "appletPassword", "appletUseCache", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getAppletPassword", "()Ljava/lang/String;", "getAppletPath", "getAppletUseCache", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final /* data */ class AppletStartConfig {
        private final String appletPassword;
        private final String appletPath;
        private final boolean appletUseCache;

        public AppletStartConfig(String appletPath, String appletPassword, boolean z) {
            Intrinsics.checkParameterIsNotNull(appletPath, "appletPath");
            Intrinsics.checkParameterIsNotNull(appletPassword, "appletPassword");
            this.appletPath = appletPath;
            this.appletPassword = appletPassword;
            this.appletUseCache = z;
        }

        public static /* synthetic */ AppletStartConfig copy$default(AppletStartConfig appletStartConfig, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = appletStartConfig.appletPath;
            }
            if ((i & 2) != 0) {
                str2 = appletStartConfig.appletPassword;
            }
            if ((i & 4) != 0) {
                z = appletStartConfig.appletUseCache;
            }
            return appletStartConfig.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppletPath() {
            return this.appletPath;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAppletPassword() {
            return this.appletPassword;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getAppletUseCache() {
            return this.appletUseCache;
        }

        public final AppletStartConfig copy(String appletPath, String appletPassword, boolean appletUseCache) {
            Intrinsics.checkParameterIsNotNull(appletPath, "appletPath");
            Intrinsics.checkParameterIsNotNull(appletPassword, "appletPassword");
            return new AppletStartConfig(appletPath, appletPassword, appletUseCache);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppletStartConfig)) {
                return false;
            }
            AppletStartConfig appletStartConfig = (AppletStartConfig) other;
            return Intrinsics.areEqual(this.appletPath, appletStartConfig.appletPath) && Intrinsics.areEqual(this.appletPassword, appletStartConfig.appletPassword) && this.appletUseCache == appletStartConfig.appletUseCache;
        }

        public final String getAppletPassword() {
            return this.appletPassword;
        }

        public final String getAppletPath() {
            return this.appletPath;
        }

        public final boolean getAppletUseCache() {
            return this.appletUseCache;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        public int hashCode() {
            String str = this.appletPath;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.appletPassword;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            boolean z = this.appletUseCache;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode2 + r1;
        }

        public String toString() {
            return "AppletStartConfig(appletPath=" + this.appletPath + ", appletPassword=" + this.appletPassword + ", appletUseCache=" + this.appletUseCache + ")";
        }
    }

    public LocalFinAppletRequest(String str, String appId, String str2, String str3, String str4, FinAppInfo.StartParams startParams, String frameworkPath) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(frameworkPath, "frameworkPath");
        this.apiServer = str;
        this.appId = appId;
        this.appVersion = str2;
        this.startParams = startParams;
        this.frameworkPath = frameworkPath;
        this.type = IFinAppletRequest.Type.LOCAL;
        setAppTitle(str3);
        setAppAvatar(str4);
    }

    public final LocalFinAppletRequest appRuntimeDomain(AppRuntimeDomain appRuntimeDomain) {
        this.appRuntimeDomain = appRuntimeDomain;
        return this;
    }

    public final LocalFinAppletRequest applet(String appletPath, String appletPassword, boolean appletUseCache) {
        Intrinsics.checkParameterIsNotNull(appletPath, "appletPath");
        Intrinsics.checkParameterIsNotNull(appletPassword, "appletPassword");
        this.applet = new AppletStartConfig(appletPath, appletPassword, appletUseCache);
        return this;
    }

    public final LocalFinAppletRequest avatarBitmap(Bitmap avatar) {
        Intrinsics.checkParameterIsNotNull(avatar, "avatar");
        this.avatarBitmap = avatar;
        return this;
    }

    public final LocalFinAppletRequest extApiWhiteList(List<String> whiteList) {
        this.appApiWhiteList = whiteList;
        return this;
    }

    public final LocalFinAppletRequest frameworkUseCache(boolean useCache) {
        this.frameworkUseCache = useCache;
        return this;
    }

    public final String getApiServer() {
        return this.apiServer;
    }

    public final List<String> getAppApiWhiteList() {
        return this.appApiWhiteList;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final AppRuntimeDomain getAppRuntimeDomain() {
        return this.appRuntimeDomain;
    }

    public final String getAppType() {
        return this.appType;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getAppVersionDescription() {
        return this.appVersionDescription;
    }

    public final AppletStartConfig getApplet() {
        return this.applet;
    }

    public final Bitmap getAvatarBitmap() {
        return this.avatarBitmap;
    }

    public final DebugInfo getDebugInfo() {
        return this.debugInfo;
    }

    public final String getFrameworkPath() {
        return this.frameworkPath;
    }

    public final boolean getFrameworkUseCache() {
        return this.frameworkUseCache;
    }

    public final PackageConfig getPackageConfig() {
        return this.packageConfig;
    }

    public final List<Package> getPackages() {
        return this.packages;
    }

    public final int getProjectType() {
        return this.projectType;
    }

    public final FinAppInfo.StartParams getStartParams() {
        return this.startParams;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest
    public IFinAppletRequest.Type getType() {
        return this.type;
    }

    public final LocalFinAppletRequest packages(List<Package> packages) {
        this.packages = packages;
        return this;
    }

    public final LocalFinAppletRequest projectType(int projectType) {
        if (projectType != 0 && projectType != 1) {
            throw new IllegalArgumentException("projectType must be one of [FinAppInfo.PRODUCT_TYPE_APPLET, FinAppInfo.PRODUCT_TYPE_GAME]");
        }
        this.projectType = projectType;
        return this;
    }

    public final LocalFinAppletRequest setAppType(FinAppletType appType) {
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        this.appType = appType.getValue();
        return this;
    }

    public final LocalFinAppletRequest setDebugInfo(DebugInfo debugInfo) {
        Intrinsics.checkParameterIsNotNull(debugInfo, "debugInfo");
        this.debugInfo = debugInfo;
        return this;
    }

    public final LocalFinAppletRequest setPackageConfig(PackageConfig packageConfig) {
        Intrinsics.checkParameterIsNotNull(packageConfig, "packageConfig");
        this.packageConfig = packageConfig;
        return this;
    }

    public final LocalFinAppletRequest setVersionDescription(String versionDescription) {
        Intrinsics.checkParameterIsNotNull(versionDescription, "versionDescription");
        this.appVersionDescription = versionDescription;
        return this;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest
    public FinAppInfo toFinAppInfo$finapplet_release() {
        FinAppInfo finAppInfo$finapplet_release = super.toFinAppInfo$finapplet_release();
        finAppInfo$finapplet_release.setAppId(this.appId);
        finAppInfo$finapplet_release.setAppVersion(this.appVersion);
        String appVersion = finAppInfo$finapplet_release.getAppVersion();
        if (appVersion == null || appVersion.length() == 0) {
            finAppInfo$finapplet_release.setAppVersion(FrameworkInfo.FRAMEWORK_EMPTY_VERSION);
        }
        finAppInfo$finapplet_release.setStartParams(this.startParams);
        Bitmap bitmap = this.avatarBitmap;
        if (bitmap != null) {
            finAppInfo$finapplet_release.setCustomAppAvatar(j.a(bitmap));
        }
        finAppInfo$finapplet_release.setAppPath("");
        finAppInfo$finapplet_release.setFrameworkInfo(new FrameworkInfo(null, null, FrameworkInfo.FRAMEWORK_EMPTY_VERSION, null, null, 0, null, null, 251, null));
        finAppInfo$finapplet_release.setMd5(FinStoreConfig.LOCAL_FIN_STORE_NAME);
        finAppInfo$finapplet_release.setPackages(this.packages);
        finAppInfo$finapplet_release.setAppType(this.appType);
        finAppInfo$finapplet_release.setDebugInfo(this.debugInfo);
        finAppInfo$finapplet_release.setPackageConfig(this.packageConfig);
        finAppInfo$finapplet_release.setProjectType(this.projectType);
        finAppInfo$finapplet_release.setAppVersionDescription(this.appVersionDescription);
        if (this.appRuntimeDomain != null) {
            finAppInfo$finapplet_release.setInfo(MapsKt.mapOf(TuplesKt.to(FinApplet.INFO_MAP_KEY_FIN_STORE_APP, CommonKt.getGSon().toJson(MapsKt.mapOf(TuplesKt.to("customData", MapsKt.mapOf(TuplesKt.to("appRuntimeDomain", this.appRuntimeDomain))))))));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(REAL_API_SERVER, this.apiServer);
        finAppInfo$finapplet_release.setExtraData(linkedHashMap);
        return finAppInfo$finapplet_release;
    }
}
