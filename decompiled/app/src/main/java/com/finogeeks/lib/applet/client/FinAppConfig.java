package com.finogeeks.lib.applet.client;

import android.text.TextUtils;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.anim.AnimKt;
import com.finogeeks.lib.applet.anim.FadeInAnim;
import com.finogeeks.lib.applet.api.account_info.AbsOfflineAccountInfoFactory;
import com.finogeeks.lib.applet.interfaces.IAppletConfigFactory;
import com.finogeeks.lib.applet.interfaces.IFinWatermarkFactory;
import com.finogeeks.lib.applet.interfaces.NavigateDelegate;
import com.finogeeks.lib.applet.modules.applet_scope.factory.ScopeDialogCustomHandler;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log_delegate.IAppletLogDelegate;
import com.finogeeks.lib.applet.modules.log_delegate.IAppletPerformanceRecordDelegate;
import com.finogeeks.lib.applet.modules.offline_package.AbsOfflinePackageFactory;
import com.finogeeks.lib.applet.modules.report.IEventReportHandler;
import com.finogeeks.lib.applet.modules.shortcut.ShortcutHandler;
import com.finogeeks.lib.applet.modules.userprofile.IUserProfileHandler;
import com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.AppletXComponentHandler;
import com.finogeeks.lib.applet.sdk.api.AboutAppletHandler;
import com.finogeeks.lib.applet.sdk.api.AppletWebViewLoadHandler;
import com.finogeeks.lib.applet.sdk.api.AppletWebViewURLRouterHandler;
import com.finogeeks.lib.applet.sdk.api.IAppJsonHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletNetWorkConfigHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletWebViewClientHandler;
import com.finogeeks.lib.applet.sdk.api.IAuthInfoHandler;
import com.finogeeks.lib.applet.sdk.api.IAuthRequestHandler;
import com.finogeeks.lib.applet.sdk.api.IAuthResultHandler;
import com.finogeeks.lib.applet.sdk.api.ICustomScopeRequestHandler;
import com.finogeeks.lib.applet.sdk.api.IInitConfigVerifyHandler;
import com.finogeeks.lib.applet.sdk.api.IPrivacyHandler;
import com.finogeeks.lib.applet.sdk.api.IScopeSettingHandler;
import com.finogeeks.lib.applet.sdk.api.IScopeStatusChangeHandler;
import com.finogeeks.lib.applet.sdk.api.IShareAppletHandler;
import com.finogeeks.xlog.XLogLevel;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public class FinAppConfig {
    private static final int APPLET_INTERVAL_UPDATE_DEFAULT_LIMIT = 3;
    public static final int APPLET_INTERVAL_UPDATE_MAX_LIMIT = 50;
    public static final int AUTH_DESC_STRATEGY_FORBIDDEN = 2;
    public static final int AUTH_DESC_STRATEGY_NONE = 0;
    public static final int AUTH_DESC_STRATEGY_SHOW_DEFAULT = 1;
    public static final String ENCRYPTION_TYPE_MD5 = "MD5";
    public static final String ENCRYPTION_TYPE_SM = "SM";
    public static final int MAX_RUNNING_APPLET = 5;
    public static final int MIXED_CONTENT_DEFAULT_MODE = -1;
    public static final String VIDEO_DECODER_TYPE_EXO_PLAYER = "EXO_PLAYER";
    public static final String VIDEO_DECODER_TYPE_IJK_PLAYER = "IJK_PLAYER";
    public static final String VIDEO_DECODER_TYPE_MEDIA_PLAYER = "MEDIA_PLAYER";
    private String aboutAppletHandlerClass;

    @Deprecated
    private String accessToken;
    private Boolean allowEnableWebViewSlowWholeDocumentDraw;
    private Boolean allowWebViewCrossOrigin;

    @Deprecated
    private String apiPrefix;
    private String apiUrl;
    private Map<String, Object> apmExtendInfo;
    private String apmServer;
    private String appJsonHandlerClass;
    private boolean appletAutoAuthorize;
    private transient IAppletConfigFactory appletConfigFactory;
    private AppletDebugMode appletDebugMode;
    private int appletIntervalUpdateLimit;
    private String appletText;
    private String appletWebViewClientHandler;
    private String appletWebViewLoadHandlerClass;
    private String appletWebViewURLRouterHandlerClass;
    private String appletXComponentHandlerClass;
    private int authDescStrategy;
    private String authInfoHandlerClass;
    private String authRequestHandlerClass;
    private String authResultHandlerClass;
    private Boolean autoFixDensity;
    private int backgroundFetchPeriod;
    private boolean bindAppletWithMainProcess;
    private final transient Builder builder;
    private String channel;
    private Map<String, String> customPlatformHeader;
    private String customScopeRequestHandlerClass;
    private String customWebViewUserAgent;
    private boolean disableGetSuperviseInfo;
    private boolean disableRequestPermissions;
    private boolean disableTbs;
    private boolean enableApmDataCompression;

    @Deprecated
    private Boolean enableAppletDebug;
    private boolean enableHoleRender;
    private boolean enableJ2V8;
    private boolean enableLog;
    private boolean enablePreNewProcess;
    private boolean enableScreenShot;
    private boolean enableWatermark;
    private boolean enableWebViewDownloadFile;
    private boolean enableXLogConsole;
    private boolean encryptServerData;
    private String encryptionType;
    private String eventReportHandler;
    private Boolean fetchFavoriteStatusWhenHideFavoriteMenu;
    private List<FinStoreConfig> finStoreConfigs;
    private String finkey;
    private ForegroundServiceConfig foregroundServiceConfig;
    private String getUserProfileHandlerClass;
    private Map<String, String> header;
    private FinAppConfigPriority headerPriority;
    private boolean ignoreWebviewCertAuth;
    private transient IInitConfigVerifyHandler initConfigVerifyHandler;
    private boolean isDebugMode;

    @Deprecated
    private boolean isGlideWithJWT;

    @Deprecated
    private String jwt;
    private String killAppletProcessNotice;
    private String localInterfaceAppletHandlerClass;
    private Locale locale;
    private String logDelegate;
    private XLogLevel logLevel;
    private long logMaxAliveSec;
    private int maxRunningApplet;
    private String memberUserId;
    private int minAndroidSdkVersion;
    private transient NavigateDelegate navigateDelegate;
    private List<String> needToRemoveCookiesDomains;
    private String netWorkConfigHandlerClass;
    private String netWorkRequestHandlerClass;
    private String offlineAccountInfoClass;
    private String offlinePackageFactoryClass;
    transient Function0 onUpdate;
    private int pageCountLimit;
    private String performanceRecordDelegate;
    private String phone;
    private String pickerRegionPath;
    private String privacyHandlerClass;
    private String productIdentification;
    private String[] schemes;
    private String scopeDialogCustomHandlerClass;
    private String scopeSettingHandlerClass;
    private String scopeStatusChangeHandlerClass;
    private FinAppConfigPriority screenShotPriority;
    private String sdkFingerprint;
    private String sdkKey;
    private String sdkSecret;
    private String shareAppletHandlerClass;
    private String shortcutHandlerClass;
    private boolean showPrivacyInfoWhenRequestSystemPermission;
    private String tbsCoreUrl;
    private UIConfig uiConfig;
    private boolean useLocalTbsCore;
    private String userId;
    private String videoDecoderType;
    private String watermarkFactoryClass;
    private FinAppConfigPriority watermarkPriority;
    private int webViewMixedContentMode;
    private String xLogDir;

    public enum AppletDebugMode {
        appletDebugModeUndefined,
        appletDebugModeDisable,
        appletDebugModeEnable,
        appletDebugModeForbidden,
        appletDebugModeForbiddenRelease
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface AuthDescStrategy {
    }

    public static class Builder {
        private String aboutAppletHandlerClass;
        private Map<String, Object> apmExtendInfo;
        private String appJsonHandlerClass;
        private boolean appletAutoAuthorize;
        private IAppletConfigFactory appletConfigFactory;
        private AppletDebugMode appletDebugMode;
        private String appletText;
        private String appletWebViewClientHandler;
        private String appletWebViewLoadHandlerClass;
        private String appletWebViewURLRouterHandlerClass;
        private String appletXComponentHandlerClass;
        private String authInfoHandlerClass;
        private String authRequestHandlerClass;
        private String authResultHandlerClass;
        private boolean autoFixDensity;
        private int backgroundFetchPeriod;
        private boolean bindAppletWithMainProcess;
        public Map<String, String> customPlatformHeader;
        private String customScopeRequestHandlerClass;
        private String customWebViewUserAgent;
        private boolean disableGetSuperviseInfo;
        private boolean disableRequestPermissions;
        private boolean disableTbs;
        private boolean enableApmDataCompression;

        @Deprecated
        private Boolean enableAppletDebug;
        private boolean enableHoleRender;
        private boolean enableJ2V8;
        private boolean enableLog;
        private boolean enablePreNewProcess;
        private boolean enableScreenShot;
        private boolean enableWatermark;
        private boolean enableWebViewDownloadFile;
        private boolean enableXLogConsole;
        private boolean encryptServerData;
        private String eventReportHandler;
        private Boolean fetchFavoriteStatusWhenHideFavoriteMenu;
        private transient FinAppConfig finAppConfig;
        private String finkey;
        private ForegroundServiceConfig foregroundServiceConfig;
        private String getUserProfileHandlerClass;
        private Map<String, String> header;
        private FinAppConfigPriority headerPriority;
        private boolean ignoreWebviewCertAuth;
        private IInitConfigVerifyHandler initConfigVerifyHandler;
        private boolean isDebugMode;

        @Deprecated
        private boolean isGlideWithJWT;
        private String killAppletProcessNotice;
        private String localInterfaceAppletHandlerClass;
        private Locale locale;
        private String logDelegate;
        private XLogLevel logLevel;
        private long logMaxAliveSec;
        private NavigateDelegate navigateDelegate;
        private List<String> needToRemoveCookiesDomains;
        private String netWorkConfigHandlerClass;
        private String netWorkRequestHandlerClass;
        private String offlineAccountInfoClass;
        private String offlinePackageFactoryClass;
        private String performanceRecordDelegate;
        private String pickerRegionPath;
        private String privacyHandlerClass;
        private String[] schemes;
        private String scopeDialogCustomHandlerClass;
        private String scopeSettingHandlerClass;
        private String scopeStatusChangeHandlerClass;
        private FinAppConfigPriority screenShotPriority;
        private String shareAppletHandlerClass;
        private String shortcutHandlerClass;
        private boolean showPrivacyInfoWhenRequestSystemPermission;
        private String tbsCoreUrl;
        private boolean useLocalTbsCore;
        private String videoDecoderType;
        private String watermarkFactoryClass;
        private FinAppConfigPriority watermarkPriority;
        private String xLogDir;
        private String sdkKey = "";
        private String sdkSecret = "";
        private String sdkFingerprint = "";
        private String apiUrl = "";

        @Deprecated
        private String apiPrefix = "";
        private String apmServer = "";
        private List<FinStoreConfig> finStoreConfigs = new ArrayList();
        private String userId = "";
        private String channel = "";
        private String phone = "";
        private String memberUserId = "";
        private String productIdentification = "";

        @Deprecated
        private String jwt = "";

        @Deprecated
        private String accessToken = "";
        private UIConfig uiConfig = new UIConfig();
        private String encryptionType = FinAppConfig.ENCRYPTION_TYPE_MD5;
        private int authDescStrategy = 0;
        private int webViewMixedContentMode = -1;
        private boolean allowEnableWebViewSlowWholeDocumentDraw = true;
        private boolean allowWebViewCrossOrigin = true;
        private int appletIntervalUpdateLimit = 3;
        private int maxRunningApplet = 5;
        private int pageCountLimit = 0;
        private int minAndroidSdkVersion = 21;

        public Builder() {
            FinAppConfigPriority finAppConfigPriority = FinAppConfigPriority.GLOBAL;
            this.screenShotPriority = finAppConfigPriority;
            this.enableScreenShot = true;
            this.watermarkPriority = finAppConfigPriority;
            this.enableWatermark = false;
            this.headerPriority = finAppConfigPriority;
            this.logLevel = XLogLevel.LEVEL_NONE;
            this.logMaxAliveSec = -1L;
            this.xLogDir = null;
            this.offlineAccountInfoClass = null;
            this.ignoreWebviewCertAuth = false;
            this.schemes = null;
            this.enablePreNewProcess = true;
            this.logDelegate = null;
            this.performanceRecordDelegate = null;
            this.eventReportHandler = null;
            this.shareAppletHandlerClass = null;
            this.appJsonHandlerClass = null;
            this.locale = Locale.SIMPLIFIED_CHINESE;
            this.authRequestHandlerClass = null;
            this.customScopeRequestHandlerClass = null;
            this.authResultHandlerClass = null;
            this.scopeSettingHandlerClass = null;
            this.authInfoHandlerClass = null;
            this.aboutAppletHandlerClass = null;
            this.appletWebViewLoadHandlerClass = null;
            this.appletWebViewURLRouterHandlerClass = null;
            this.appletXComponentHandlerClass = null;
            this.privacyHandlerClass = null;
            this.showPrivacyInfoWhenRequestSystemPermission = false;
            this.finkey = null;
            this.initConfigVerifyHandler = null;
            this.getUserProfileHandlerClass = null;
            this.scopeDialogCustomHandlerClass = null;
            this.shortcutHandlerClass = null;
            this.enableJ2V8 = false;
            this.scopeStatusChangeHandlerClass = null;
            this.enableWebViewDownloadFile = true;
            this.enableLog = false;
            this.enableXLogConsole = true;
            this.backgroundFetchPeriod = 12;
            this.netWorkRequestHandlerClass = null;
            this.netWorkConfigHandlerClass = null;
            this.appletWebViewClientHandler = null;
            this.enableHoleRender = false;
            this.videoDecoderType = FinAppConfig.VIDEO_DECODER_TYPE_MEDIA_PLAYER;
        }

        private void addDefaultFinStoreConfig() {
            if (this.sdkKey.isEmpty() || this.sdkSecret.isEmpty() || this.apiUrl.isEmpty()) {
                FLog.e("initSDK", "default storeConfig apiServer or sdkKey or sdkSecret is empty");
                return;
            }
            Iterator<FinStoreConfig> it = this.finStoreConfigs.iterator();
            while (it.hasNext()) {
                if (it.next().getApiServer().equals(this.apiUrl)) {
                    return;
                }
            }
            if (this.apmServer.isEmpty()) {
                this.apmServer = this.apiUrl;
            }
            this.finStoreConfigs.add(0, new FinStoreConfig(this.sdkKey, this.sdkSecret, this.apiUrl, this.apmServer, this.apiPrefix, this.sdkFingerprint, this.encryptionType, this.encryptServerData));
        }

        public FinAppConfig build() {
            addDefaultFinStoreConfig();
            FinAppConfig finAppConfig = new FinAppConfig(this);
            this.finAppConfig = finAppConfig;
            return finAppConfig;
        }

        public Builder setAboutAppletHandlerClass(Class<? extends AboutAppletHandler> cls) {
            this.aboutAppletHandlerClass = cls.getName();
            return this;
        }

        @Deprecated
        public Builder setAccessToken(String str) {
            this.accessToken = str;
            return this;
        }

        public Builder setAllowEnableWebViewSlowWholeDocumentDraw(Boolean bool) {
            this.allowEnableWebViewSlowWholeDocumentDraw = bool.booleanValue();
            return this;
        }

        public Builder setAllowWebViewCrossOrigin(boolean z) {
            this.allowWebViewCrossOrigin = z;
            return this;
        }

        @Deprecated
        public Builder setApiPrefix(String str) {
            String strA = u.a(str);
            this.apiPrefix = strA;
            if (!strA.endsWith("/")) {
                this.apiPrefix += "/";
            }
            if (!this.apiPrefix.startsWith("/")) {
                this.apiPrefix = "/" + this.apiPrefix;
            }
            return this;
        }

        public Builder setApiUrl(String str) {
            String strA = u.a(str);
            this.apiUrl = strA;
            if (strA.endsWith("/")) {
                this.apiUrl = str.substring(0, str.length() - 1);
            }
            return this;
        }

        public Builder setApmExtendInfo(Map<String, Object> map) {
            this.apmExtendInfo = map;
            return this;
        }

        public Builder setApmServer(String str) {
            String strA = u.a(str);
            this.apmServer = strA;
            if (strA.endsWith("/")) {
                this.apmServer = str.substring(0, str.length() - 1);
            }
            return this;
        }

        public Builder setAppJsonHandler(Class<? extends IAppJsonHandler> cls) {
            this.appJsonHandlerClass = cls.getName();
            return this;
        }

        @Deprecated
        public Builder setAppKey(String str) {
            return setSdkKey(str);
        }

        @Deprecated
        public Builder setAppSecret(String str) {
            return setSdkSecret(str);
        }

        public Builder setAppletAutoAuthorize(boolean z) {
            this.appletAutoAuthorize = z;
            return this;
        }

        public Builder setAppletConfigFactory(IAppletConfigFactory iAppletConfigFactory) {
            this.appletConfigFactory = iAppletConfigFactory;
            return this;
        }

        public Builder setAppletDebugMode(AppletDebugMode appletDebugMode) {
            this.appletDebugMode = appletDebugMode;
            return this;
        }

        public Builder setAppletIntervalUpdateLimit(int i) {
            if (i > 50) {
                this.appletIntervalUpdateLimit = 50;
            } else {
                this.appletIntervalUpdateLimit = Math.max(i, 0);
            }
            return this;
        }

        public Builder setAppletText(String str) {
            this.appletText = str;
            return this;
        }

        public Builder setAppletWebViewClientHandler(Class<? extends IAppletWebViewClientHandler> cls) {
            this.appletWebViewClientHandler = cls.getName();
            return this;
        }

        public Builder setAppletWebViewLoadHandlerClass(Class<? extends AppletWebViewLoadHandler> cls) {
            this.appletWebViewLoadHandlerClass = cls.getName();
            return this;
        }

        public Builder setAppletWebViewURLRouterHandlerClass(Class<? extends AppletWebViewURLRouterHandler> cls) {
            this.appletWebViewURLRouterHandlerClass = cls.getName();
            return this;
        }

        public Builder setAppletXComponentHandlerClass(Class<? extends AppletXComponentHandler> cls) {
            this.appletXComponentHandlerClass = cls.getName();
            return this;
        }

        public Builder setAuthDescStrategy(int i) {
            this.authDescStrategy = i;
            return this;
        }

        public Builder setAuthInfoHandlerClass(Class<? extends IAuthInfoHandler> cls) {
            this.authInfoHandlerClass = cls.getName();
            return this;
        }

        public Builder setAuthRequestHandlerClass(Class<? extends IAuthRequestHandler> cls) {
            this.authRequestHandlerClass = cls.getName();
            return this;
        }

        public Builder setAuthResultHandlerClass(Class<? extends IAuthResultHandler> cls) {
            this.authResultHandlerClass = cls.getName();
            return this;
        }

        public Builder setAutoFixDensity(boolean z) {
            this.autoFixDensity = z;
            return this;
        }

        public Builder setBackgroundFetchPeriod(int i) {
            if (i == 0) {
                this.backgroundFetchPeriod = 0;
            } else if (i < 3) {
                this.backgroundFetchPeriod = 3;
            } else if (i > 12) {
                this.backgroundFetchPeriod = 12;
            } else {
                this.backgroundFetchPeriod = i;
            }
            return this;
        }

        public Builder setBindAppletWithMainProcess(boolean z) {
            this.bindAppletWithMainProcess = z;
            return this;
        }

        public Builder setChannel(String str) {
            this.channel = u.a(str);
            return this;
        }

        public Builder setCustomPlatformHeader(Map<String, String> map) {
            this.customPlatformHeader = map;
            return this;
        }

        public Builder setCustomScopeRequestHandlerClass(Class<? extends ICustomScopeRequestHandler> cls) {
            this.customScopeRequestHandlerClass = cls.getName();
            return this;
        }

        public Builder setCustomWebViewUserAgent(String str) {
            this.customWebViewUserAgent = str;
            return this;
        }

        public Builder setDebugMode(boolean z) {
            this.isDebugMode = z;
            return this;
        }

        public Builder setDisableGetSuperviseInfo(boolean z) {
            this.disableGetSuperviseInfo = z;
            return this;
        }

        public Builder setDisableRequestPermissions(boolean z) {
            this.disableRequestPermissions = z;
            return this;
        }

        public Builder setDisableTbs(boolean z) {
            if (this.enableHoleRender) {
                this.disableTbs = true;
            } else {
                this.disableTbs = z;
            }
            return this;
        }

        public Builder setEnableApmDataCompression(boolean z) {
            this.enableApmDataCompression = z;
            return this;
        }

        @Deprecated
        public Builder setEnableAppletDebug(Boolean bool) {
            this.enableAppletDebug = bool;
            return this;
        }

        public Builder setEnableHoleRender(boolean z) {
            if (z) {
                this.disableTbs = true;
            }
            this.enableHoleRender = z;
            return this;
        }

        public Builder setEnableJ2V8(boolean z) {
            this.enableJ2V8 = z;
            return this;
        }

        public Builder setEnableLog(boolean z) {
            this.enableLog = z;
            return this;
        }

        public Builder setEnablePreNewProcess(boolean z) {
            this.enablePreNewProcess = z;
            return this;
        }

        public Builder setEnableScreenShot(boolean z) {
            this.enableScreenShot = z;
            return this;
        }

        public Builder setEnableWatermark(boolean z) {
            this.enableWatermark = z;
            return this;
        }

        public Builder setEnableWebViewDownloadFile(boolean z) {
            this.enableWebViewDownloadFile = z;
            return this;
        }

        public Builder setEnableXLogConsole(boolean z) {
            this.enableXLogConsole = z;
            return this;
        }

        public Builder setEncryptServerData(boolean z) {
            this.encryptServerData = z;
            return this;
        }

        public Builder setEncryptionType(String str) {
            if (FinAppConfig.ENCRYPTION_TYPE_MD5.equals(str) || FinAppConfig.ENCRYPTION_TYPE_SM.equals(str)) {
                this.encryptionType = str;
            } else {
                this.encryptionType = FinAppConfig.ENCRYPTION_TYPE_MD5;
            }
            return this;
        }

        public Builder setEventReportHandler(Class<? extends IEventReportHandler> cls) {
            this.eventReportHandler = cls.getName();
            return this;
        }

        public Builder setFetchFavoriteStatusWhenHideFavoriteMenu(Boolean bool) {
            this.fetchFavoriteStatusWhenHideFavoriteMenu = bool;
            return this;
        }

        public Builder setFinStoreConfigs(List<FinStoreConfig> list) {
            if (list.isEmpty()) {
                return this;
            }
            for (int i = 0; i < list.size(); i++) {
                FinStoreConfig finStoreConfig = list.get(i);
                if (finStoreConfig.getSdkKey().isEmpty() || finStoreConfig.getSdkSecret().isEmpty() || finStoreConfig.getApiServer().isEmpty()) {
                    FLog.e("initSDK", "storeConfig " + i + " apiServer or sdkKey or sdkSecret is empty");
                }
            }
            this.finStoreConfigs = CollectionsKt.distinctBy(list, new Function1<FinStoreConfig, Object>() { // from class: com.finogeeks.lib.applet.client.FinAppConfig.Builder.1
                @Override // kotlin.jvm.functions.Function1
                public Object invoke(FinStoreConfig finStoreConfig2) {
                    return finStoreConfig2.getApiServer();
                }
            });
            return this;
        }

        public Builder setFinkey(String str) {
            this.finkey = str;
            return this;
        }

        public Builder setForegroundServiceConfig(ForegroundServiceConfig foregroundServiceConfig) {
            this.foregroundServiceConfig = foregroundServiceConfig;
            return this;
        }

        public Builder setGetUserProfileHandlerClass(Class<? extends IUserProfileHandler> cls) {
            this.getUserProfileHandlerClass = cls.getName();
            return this;
        }

        @Deprecated
        public Builder setGlideWithJWT(boolean z) {
            this.isGlideWithJWT = z;
            return this;
        }

        public Builder setHeader(Map<String, String> map) {
            this.header = map;
            return this;
        }

        public Builder setHeaderPriority(FinAppConfigPriority finAppConfigPriority) {
            this.headerPriority = finAppConfigPriority;
            return this;
        }

        public Builder setIgnoreWebviewCertAuth(boolean z) {
            this.ignoreWebviewCertAuth = z;
            return this;
        }

        public Builder setInitConfigVerifyHandler(IInitConfigVerifyHandler iInitConfigVerifyHandler) {
            this.initConfigVerifyHandler = iInitConfigVerifyHandler;
            return this;
        }

        @Deprecated
        public Builder setJwt(String str) {
            this.jwt = str;
            return this;
        }

        public Builder setKillAppletProcessNotice(String str) {
            this.killAppletProcessNotice = str;
            return this;
        }

        public Builder setLocalInterfaceAppletHandlerClass(String str) {
            this.localInterfaceAppletHandlerClass = str;
            return this;
        }

        public Builder setLocale(Locale locale) {
            this.locale = locale;
            return this;
        }

        public Builder setLogDelegate(Class<? extends IAppletLogDelegate> cls) {
            this.logDelegate = cls.getName();
            return this;
        }

        public Builder setLogLevel(XLogLevel xLogLevel) {
            this.logLevel = xLogLevel;
            return this;
        }

        public Builder setLogMaxAliveSec(long j) {
            this.logMaxAliveSec = j;
            return this;
        }

        public Builder setMaxRunningApplet(int i) {
            if (i > 5 || i <= 0) {
                this.maxRunningApplet = 5;
            } else {
                this.maxRunningApplet = i;
            }
            return this;
        }

        public Builder setMemberUserId(String str) {
            this.memberUserId = str;
            return this;
        }

        public Builder setMinAndroidSdkVersion(int i) {
            if (i < 19) {
                this.minAndroidSdkVersion = 19;
            } else {
                this.minAndroidSdkVersion = i;
            }
            return this;
        }

        public Builder setNavigateDelegate(NavigateDelegate navigateDelegate) {
            this.navigateDelegate = navigateDelegate;
            return this;
        }

        public Builder setNeedToRemoveCookiesDomains(List<String> list) {
            this.needToRemoveCookiesDomains = list;
            return this;
        }

        public Builder setNetWorkConfigHandlerClass(Class<? extends IAppletNetWorkConfigHandler> cls) {
            this.netWorkConfigHandlerClass = cls.getName();
            return this;
        }

        public Builder setNetWorkRequestHandlerClass(Class<? extends IAppletNetWorkRequestHandler> cls) {
            this.netWorkRequestHandlerClass = cls.getName();
            return this;
        }

        @Deprecated
        public Builder setOfflineAccountInfoFactory(Class<? extends AbsOfflineAccountInfoFactory> cls) {
            FLog.e("initSDK", "Please don't use AbsOfflineAccountInfoFactory, it will be deleted in the near future.");
            this.offlineAccountInfoClass = cls.getName();
            return this;
        }

        public Builder setOfflinePackageFactory(Class<? extends AbsOfflinePackageFactory> cls) {
            this.offlinePackageFactoryClass = cls.getName();
            return this;
        }

        public Builder setPageCountLimit(int i) {
            this.pageCountLimit = i;
            return this;
        }

        public Builder setPerformanceRecordDelegate(Class<? extends IAppletPerformanceRecordDelegate> cls) {
            this.performanceRecordDelegate = cls.getName();
            return this;
        }

        public Builder setPhone(String str) {
            this.phone = u.a(str);
            return this;
        }

        public Builder setPickerRegionPath(File file) {
            this.pickerRegionPath = file.getAbsolutePath();
            return this;
        }

        public Builder setPrivacyHandlerClass(Class<? extends IPrivacyHandler> cls) {
            this.privacyHandlerClass = cls.getName();
            return this;
        }

        public Builder setProductIdentification(String str) {
            this.productIdentification = u.a(str);
            return this;
        }

        public Builder setSchemes(String[] strArr) {
            if (strArr != null) {
                this.schemes = strArr;
            }
            return this;
        }

        public Builder setScopeDialogCustomHandlerClass(Class<? extends ScopeDialogCustomHandler> cls) {
            this.scopeDialogCustomHandlerClass = cls.getName();
            return this;
        }

        public Builder setScopeSettingHandlerClass(Class<? extends IScopeSettingHandler> cls) {
            this.scopeSettingHandlerClass = cls.getName();
            return this;
        }

        public Builder setScopeStatusChangeHandler(Class<? extends IScopeStatusChangeHandler> cls) {
            this.scopeStatusChangeHandlerClass = cls.getName();
            return this;
        }

        public Builder setScreenShotPriority(FinAppConfigPriority finAppConfigPriority) {
            this.screenShotPriority = finAppConfigPriority;
            return this;
        }

        public Builder setSdkFingerprint(String str) {
            this.sdkFingerprint = str;
            return this;
        }

        public Builder setSdkKey(String str) {
            this.sdkKey = u.a(str);
            return this;
        }

        public Builder setSdkSecret(String str) {
            this.sdkSecret = u.a(str);
            return this;
        }

        public Builder setShareAppletHandler(Class<? extends IShareAppletHandler> cls) {
            this.shareAppletHandlerClass = cls.getName();
            return this;
        }

        public Builder setShortcutHandlerClass(Class<? extends ShortcutHandler> cls) {
            this.shortcutHandlerClass = cls.getName();
            return this;
        }

        public Builder setShowPrivacyInfoWhenRequestSystemPermission(boolean z) {
            this.showPrivacyInfoWhenRequestSystemPermission = z;
            return this;
        }

        public Builder setTbsCoreUrl(String str) {
            if (TextUtils.isEmpty(str)) {
                this.tbsCoreUrl = null;
                return this;
            }
            if (!str.endsWith("/")) {
                str = str + "/";
            }
            this.tbsCoreUrl = str;
            return this;
        }

        public Builder setUiConfig(UIConfig uIConfig) {
            this.uiConfig = uIConfig;
            return this;
        }

        public Builder setUseLocalTbsCore(boolean z) {
            this.useLocalTbsCore = z;
            return this;
        }

        public Builder setUserId(String str) {
            this.userId = u.a(str);
            return this;
        }

        public Builder setVideoDecoderType(String str) {
            this.videoDecoderType = str;
            return this;
        }

        public Builder setWatermarkFactory(Class<? extends IFinWatermarkFactory> cls) {
            this.watermarkFactoryClass = cls.getName();
            return this;
        }

        public Builder setWatermarkPriority(FinAppConfigPriority finAppConfigPriority) {
            this.watermarkPriority = finAppConfigPriority;
            return this;
        }

        public Builder setWebViewMixedContentMode(int i) {
            this.webViewMixedContentMode = i;
            return this;
        }

        public Builder setXLogDir(File file) {
            this.xLogDir = file.getAbsolutePath();
            return this;
        }

        public void update() {
            FinAppConfig finAppConfig = this.finAppConfig;
            if (finAppConfig != null) {
                finAppConfig.update();
            }
        }

        public Builder setAboutAppletHandlerClass(String str) {
            this.aboutAppletHandlerClass = str;
            return this;
        }

        public Builder setAppJsonHandler(String str) {
            this.appJsonHandlerClass = str;
            return this;
        }

        public Builder setAppletWebViewClientHandler(String str) {
            this.appletWebViewClientHandler = str;
            return this;
        }

        public Builder setAppletWebViewLoadHandlerClass(String str) {
            this.appletWebViewLoadHandlerClass = str;
            return this;
        }

        public Builder setAppletWebViewURLRouterHandlerClass(String str) {
            this.appletWebViewURLRouterHandlerClass = str;
            return this;
        }

        public Builder setAppletXComponentHandlerClass(String str) {
            this.appletXComponentHandlerClass = str;
            return this;
        }

        public Builder setAuthInfoHandlerClass(String str) {
            this.authInfoHandlerClass = str;
            return this;
        }

        public Builder setAuthRequestHandlerClass(String str) {
            this.authRequestHandlerClass = str;
            return this;
        }

        public Builder setAuthResultHandlerClass(String str) {
            this.authResultHandlerClass = str;
            return this;
        }

        public Builder setCustomScopeRequestHandlerClass(String str) {
            this.customScopeRequestHandlerClass = str;
            return this;
        }

        public Builder setGetUserProfileHandlerClass(String str) {
            this.getUserProfileHandlerClass = str;
            return this;
        }

        public Builder setPickerRegionPath(String str) {
            this.pickerRegionPath = str;
            return this;
        }

        public Builder setPrivacyHandlerClass(String str) {
            this.privacyHandlerClass = str;
            return this;
        }

        public Builder setScopeDialogCustomHandlerClass(String str) {
            this.scopeDialogCustomHandlerClass = str;
            return this;
        }

        public Builder setScopeSettingHandlerClass(String str) {
            this.scopeSettingHandlerClass = str;
            return this;
        }

        public Builder setScopeStatusChangeHandler(String str) {
            this.scopeStatusChangeHandlerClass = str;
            return this;
        }

        public Builder setShortcutHandlerClass(String str) {
            this.shortcutHandlerClass = str;
            return this;
        }

        public Builder setXLogDir(String str) {
            this.xLogDir = str;
            return this;
        }
    }

    public static class TbsCoreInfo {
        public String abi;
        public int coreVersion;
        public String fileName;
        public String url;

        public TbsCoreInfo(String str, int i, String str2, String str3) {
            this.fileName = str;
            this.coreVersion = i;
            this.url = str2;
            this.abi = str3;
        }
    }

    public static class UIConfig {
        public static final int MORE_MENU_DEFAULT = 0;
        public static final int MORE_MENU_NORMAL = 1;
        public static final int MORE_MENU_PAGE = 2;
        public static final int SCREEN_ORIENTATION_LANDSCAPE = 11;
        public static final int SCREEN_ORIENTATION_PORTRAIT = 1;
        public static final int SCREEN_ORIENTATION_UNSPECIFIED = -1;
        public static final int THEME_STYLE_AUTO = 2;
        public static final int THEME_STYLE_DARK = 1;
        public static final int THEME_STYLE_DEFAULT = 0;
        public static final int THEME_STYLE_LIGHT = 0;

        @Deprecated
        private boolean autoAdaptDarkMode;

        @Deprecated
        private boolean disableSlideCloseAppletGesture;
        private String forwadMenuTitle;
        private boolean hideClearCacheMenu;
        private boolean hideDebugMenu;
        private Boolean hideLandscapeStatusBar;
        private boolean hideTransitionCloseButton;
        private boolean hideWebViewProgressBar;
        private boolean isAlwaysShowBackInDefaultNavigationBar;
        private boolean isClearNavigationBarNavButtonBackground;
        private boolean isHideBackHome;
        private boolean isHideFeedbackAndComplaints;
        private boolean isHideForwardMenu;
        private boolean isHideRefreshMenu;
        private boolean isHideSettingMenu;
        private String loadingLayoutCls;
        private int moreMenuStyle;
        private Integer navigationBarBackBtnDarkColor;
        private Integer navigationBarBackBtnLightColor;
        private Float navigationBarHeight;
        private Integer navigationBarTitleDarkColor;
        private Integer navigationBarTitleLightColor;
        private int navigationBarTitleTextAppearance;
        private int navigationBarTitleTextLayoutGravity = 0;
        private FinAppConfigPriority isHideBackHomePriority = FinAppConfigPriority.GLOBAL;
        private boolean isHideShareAppletMenu = true;
        private boolean isHideAddToDesktopMenu = true;
        private boolean isHideFavoriteMenu = true;
        private int forwardMenuImageRes = 0;
        private CapsuleConfig capsuleConfig = new CapsuleConfig();
        private FloatWindowConfig floatWindowConfig = new FloatWindowConfig();
        private boolean autoAdaptDarkModeBeSet = false;
        private int themeStyle = 0;
        private boolean themeStyleBeSet = false;
        private int webViewProgressBarColor = -1;
        private NavHomeConfig navHomeConfig = new NavHomeConfig();
        private int navigateBarBackImageRes = 0;
        private boolean hideCapsuleCloseButton = false;
        private AuthViewConfig authViewConfig = new AuthViewConfig();
        private int commonUISupportOrientation = -2;
        private boolean resizableOrientationLocked = false;
        private boolean useNativeLiveComponent = false;
        private ImageViewConfig moreMenuLogoConfig = new ImageViewConfig(100.0f, 0.5f, -2565928, -1);

        public static class AuthViewConfig {
            public int agreementDarkImage;
            public int agreementDescriptionDarkColor;
            public int agreementDescriptionLightColor;
            public float agreementDescriptionTextSize;
            public int agreementLightImage;
            public int agreementTitleDarkColor;
            public int agreementTitleLightColor;
            public float agreementTitleTextSize;
            public AuthButtonConfig allowButtonDarkConfig;
            public AuthButtonConfig allowButtonLightConfig;
            public int authorizeSelectedDarkImage;
            public int authorizeSelectedLightImage;
            public int linkDarkColor;
            public int linkLightColor;
            public AuthButtonConfig rejectButtonDarkConfig;
            public AuthButtonConfig rejectButtonLightConfig;
            public float appletNameTextSize = 16.0f;
            public int appletNameLightColor = -14540254;
            public int appletNameDarkColor = -3092272;
            public float authorizeTitleTextSize = 17.0f;
            public int authorizeTitleLightColor = -14540254;
            public int authorizeTitleDarkColor = -3092272;
            public float authorizeDescriptionTextSize = 14.0f;
            public int authorizeDescriptionLightColor = -10066330;
            public int authorizeDescriptionDarkColor = -10724260;

            public static class AuthButtonConfig {
                public float cornerRadius;
                public int normalBackgroundColor;
                public int normalBorderColor;
                public int normalTextColor;
                public int pressedBackgroundColor;
                public int pressedBorderColor;
                public int pressedTextColor;

                public AuthButtonConfig(float f, int i, int i2, int i3, int i4, int i5, int i6) {
                    this.cornerRadius = f;
                    this.normalBackgroundColor = i;
                    this.pressedBackgroundColor = i2;
                    this.normalBorderColor = i3;
                    this.pressedBorderColor = i4;
                    this.normalTextColor = i5;
                    this.pressedTextColor = i6;
                }
            }

            public AuthViewConfig() {
                int i = R.drawable.fin_applet_ic_checked;
                this.authorizeSelectedLightImage = i;
                this.authorizeSelectedDarkImage = i;
                int i2 = R.drawable.fin_applet_info;
                this.agreementLightImage = i2;
                this.agreementDarkImage = i2;
                this.agreementTitleTextSize = 16.0f;
                this.agreementTitleLightColor = -14540254;
                this.agreementTitleDarkColor = -3092272;
                this.agreementDescriptionTextSize = 14.0f;
                this.agreementDescriptionLightColor = -14540254;
                this.agreementDescriptionDarkColor = -3092272;
                this.linkLightColor = -12417548;
                this.linkDarkColor = -12417548;
                this.allowButtonLightConfig = new AuthButtonConfig(4.0f, -12417548, -12879909, -12417548, -12879909, -1, -1);
                this.allowButtonDarkConfig = new AuthButtonConfig(4.0f, -12417548, -10577931, -12417548, -10577931, -1, -1);
                this.rejectButtonLightConfig = new AuthButtonConfig(4.0f, -1, -2565928, -1907998, -2565928, -14540254, -14540254);
                this.rejectButtonDarkConfig = new AuthButtonConfig(4.0f, -13882324, -12500671, -13882324, -12500671, -3092272, -3092272);
            }
        }

        public static class CapsuleConfig {
            public int redDotBtnDarkImage;
            public int redDotBtnLightImage;
            public float capsuleWidth = 87.0f;
            public float capsuleHeight = 32.0f;
            public float capsuleRightMargin = 8.0f;
            public float capsuleCornerRadius = 100.0f;
            public float capsuleBorderWidth = 0.5f;
            public int capsuleBgLightColor = 855638016;
            public int capsuleBgDarkColor = -2130706433;
            public int capsuleBorderLightColor = -2130706433;
            public int capsuleBorderDarkColor = 637534208;
            public int capsuleDividerLightColor = -2130706433;
            public int capsuleDividerDarkColor = 637534208;
            public int moreLightImage = R.drawable.fin_applet_capsule_more_light;
            public int moreDarkImage = R.drawable.fin_applet_capsule_more_dark;
            public float moreBtnWidth = 32.0f;
            public float moreBtnLeftMargin = 5.5f;
            public int closeLightImage = R.drawable.fin_applet_capsule_close_light;
            public int closeDarkImage = R.drawable.fin_applet_capsule_close_dark;
            public float closeBtnWidth = 32.0f;
            public float closeBtnLeftMargin = 5.5f;
            public float redDotBtnWidth = 6.0f;
            public float redDotBtnHeight = 6.0f;
            public float redDotBtnRightMargin = 6.0f;
            public float redDotBtnTopMargin = 3.0f;

            public CapsuleConfig() {
                int i = R.drawable.more_red_dot;
                this.redDotBtnDarkImage = i;
                this.redDotBtnLightImage = i;
            }
        }

        public static class FloatWindowConfig {
            public boolean floatMode = false;
            public int height;
            public int width;
            public int x;
            public int y;
        }

        public static class ImageViewConfig {
            public int backgroundColor;
            public int borderColor;
            public float borderCornerRadius;
            public float borderWidth;

            public ImageViewConfig(float f, float f2, int i, int i2) {
                this.borderCornerRadius = f;
                this.borderWidth = f2;
                this.borderColor = i;
                this.backgroundColor = i2;
            }
        }

        @Retention(RetentionPolicy.SOURCE)
        public @interface MoreMenuStyle {
        }

        public static class NavHomeConfig {
            public int lightImage = R.drawable.fin_applet_capsule_home_light;
            public int darkImage = R.drawable.fin_applet_capsule_home_dark;
            public float width = 44.0f;
            public float height = 32.0f;
            public float leftMargin = 8.0f;
            public float cornerRadius = 100.0f;
            public float borderWidth = 0.5f;
            public int borderLightColor = -2130706433;
            public int borderDarkColor = 637534208;
            public int bgLightColor = 855638016;
            public int bgDarkColor = -2130706433;
        }

        @Retention(RetentionPolicy.SOURCE)
        public @interface ThemeStyle {
        }

        public AuthViewConfig getAuthViewConfig() {
            return this.authViewConfig;
        }

        public CapsuleConfig getCapsuleConfig() {
            return this.capsuleConfig;
        }

        public int getCommonUISupportOrientation() {
            return this.commonUISupportOrientation;
        }

        public FloatWindowConfig getFloatWindowConfig() {
            return this.floatWindowConfig;
        }

        public String getForwadMenuTitle() {
            return this.forwadMenuTitle;
        }

        public int getForwardMenuImageRes() {
            return this.forwardMenuImageRes;
        }

        public FinAppConfigPriority getIsHideBackHomePriority() {
            return this.isHideBackHomePriority;
        }

        public String getLoadingLayoutCls() {
            return this.loadingLayoutCls;
        }

        public ImageViewConfig getMoreMenuLogoConfig() {
            return this.moreMenuLogoConfig;
        }

        public int getMoreMenuStyle() {
            return this.moreMenuStyle;
        }

        public NavHomeConfig getNavHomeConfig() {
            return this.navHomeConfig;
        }

        public int getNavigateBarBackImageRes() {
            return this.navigateBarBackImageRes;
        }

        public Integer getNavigationBarBackBtnDarkColor() {
            return this.navigationBarBackBtnDarkColor;
        }

        public Integer getNavigationBarBackBtnLightColor() {
            return this.navigationBarBackBtnLightColor;
        }

        public Float getNavigationBarHeight() {
            return this.navigationBarHeight;
        }

        public Integer getNavigationBarTitleDarkColor() {
            return this.navigationBarTitleDarkColor;
        }

        public Integer getNavigationBarTitleLightColor() {
            return this.navigationBarTitleLightColor;
        }

        public int getNavigationBarTitleTextAppearance() {
            return this.navigationBarTitleTextAppearance;
        }

        public int getNavigationBarTitleTextLayoutGravity() {
            return this.navigationBarTitleTextLayoutGravity;
        }

        public int getThemeStyle() {
            if (this.themeStyleBeSet) {
                return this.themeStyle;
            }
            if (this.autoAdaptDarkModeBeSet) {
                return this.autoAdaptDarkMode ? 2 : 0;
            }
            return this.themeStyle;
        }

        public int getWebViewProgressBarColor() {
            return this.webViewProgressBarColor;
        }

        public boolean isAlwaysShowBackInDefaultNavigationBar() {
            return this.isAlwaysShowBackInDefaultNavigationBar;
        }

        @Deprecated
        public boolean isAutoAdaptDarkMode() {
            return this.autoAdaptDarkMode;
        }

        public boolean isClearNavigationBarNavButtonBackground() {
            return this.isClearNavigationBarNavButtonBackground;
        }

        @Deprecated
        public boolean isDisableSlideCloseAppletGesture() {
            return this.disableSlideCloseAppletGesture;
        }

        public boolean isHideAddToDesktopMenu() {
            return this.isHideAddToDesktopMenu;
        }

        public boolean isHideBackHome() {
            return this.isHideBackHome;
        }

        public boolean isHideCapsuleCloseButton() {
            return this.hideCapsuleCloseButton;
        }

        public boolean isHideClearCacheMenu() {
            return this.hideClearCacheMenu;
        }

        public boolean isHideDebugMenu() {
            return this.hideDebugMenu;
        }

        public boolean isHideFavoriteMenu() {
            return this.isHideFavoriteMenu;
        }

        public boolean isHideFeedbackAndComplaints() {
            return this.isHideFeedbackAndComplaints;
        }

        public boolean isHideForwardMenu() {
            return this.isHideForwardMenu;
        }

        public boolean isHideLandscapeStatusBar() {
            Boolean bool = this.hideLandscapeStatusBar;
            return bool == null || bool.booleanValue();
        }

        @Deprecated
        public boolean isHideNavigationBarCloseButton() {
            return this.hideTransitionCloseButton;
        }

        public boolean isHideRefreshMenu() {
            return this.isHideRefreshMenu;
        }

        public boolean isHideSettingMenu() {
            return this.isHideSettingMenu;
        }

        public boolean isHideShareAppletMenu() {
            return this.isHideShareAppletMenu;
        }

        public boolean isHideTransitionCloseButton() {
            return this.hideTransitionCloseButton;
        }

        public boolean isHideWebViewProgressBar() {
            return this.hideWebViewProgressBar;
        }

        public boolean isResizableOrientationLocked() {
            return this.resizableOrientationLocked;
        }

        public boolean isUseNativeLiveComponent() {
            return this.useNativeLiveComponent;
        }

        public void setAlwaysShowBackInDefaultNavigationBar(boolean z) {
            this.isAlwaysShowBackInDefaultNavigationBar = z;
        }

        public void setAuthViewConfig(AuthViewConfig authViewConfig) {
            this.authViewConfig = authViewConfig;
        }

        @Deprecated
        public void setAutoAdaptDarkMode(boolean z) {
            this.autoAdaptDarkMode = z;
            this.autoAdaptDarkModeBeSet = true;
        }

        public void setCapsuleConfig(CapsuleConfig capsuleConfig) {
            this.capsuleConfig = capsuleConfig;
        }

        public void setClearNavigationBarNavButtonBackground(boolean z) {
            this.isClearNavigationBarNavButtonBackground = z;
        }

        public void setCommonUISupportOrientation(int i) {
            if (i < -2) {
                return;
            }
            this.commonUISupportOrientation = i;
        }

        @Deprecated
        public void setDisableSlideCloseAppletGesture(boolean z) {
            this.disableSlideCloseAppletGesture = z;
        }

        public void setFloatWindowConfig(FloatWindowConfig floatWindowConfig) {
            this.floatWindowConfig = floatWindowConfig;
        }

        public void setForwadMenuTitle(String str) {
            this.forwadMenuTitle = str;
        }

        public void setForwardMenuImageRes(int i) {
            this.forwardMenuImageRes = i;
        }

        public void setHideAddToDesktopMenu(boolean z) {
            this.isHideAddToDesktopMenu = z;
        }

        public void setHideBackHome(boolean z) {
            this.isHideBackHome = z;
        }

        public void setHideCapsuleCloseButton(boolean z) {
            this.hideCapsuleCloseButton = z;
        }

        public void setHideClearCacheMenu(boolean z) {
            this.hideClearCacheMenu = z;
        }

        public void setHideDebugMenu(boolean z) {
            this.hideDebugMenu = z;
        }

        public void setHideFavoriteMenu(boolean z) {
            this.isHideFavoriteMenu = z;
        }

        public void setHideFeedbackAndComplaints(boolean z) {
            this.isHideFeedbackAndComplaints = z;
        }

        public void setHideForwardMenu(boolean z) {
            this.isHideForwardMenu = z;
        }

        public void setHideLandscapeStatusBar(boolean z) {
            this.hideLandscapeStatusBar = Boolean.valueOf(z);
        }

        @Deprecated
        public void setHideNavigationBarCloseButton(boolean z) {
            this.hideTransitionCloseButton = z;
        }

        public void setHideRefreshMenu(boolean z) {
            this.isHideRefreshMenu = z;
        }

        public void setHideSettingMenu(boolean z) {
            this.isHideSettingMenu = z;
        }

        public void setHideShareAppletMenu(boolean z) {
            this.isHideShareAppletMenu = z;
        }

        public void setHideTransitionCloseButton(boolean z) {
            this.hideTransitionCloseButton = z;
        }

        public void setHideWebViewProgressBar(boolean z) {
            this.hideWebViewProgressBar = z;
        }

        public void setIsHideBackHomePriority(FinAppConfigPriority finAppConfigPriority) {
            this.isHideBackHomePriority = finAppConfigPriority;
        }

        public void setLoadingLayoutCls(Class<? extends IFinAppletLoadingPage> cls) {
            this.loadingLayoutCls = cls.getName();
        }

        public void setMoreMenuLogoConfig(ImageViewConfig imageViewConfig) {
            this.moreMenuLogoConfig = imageViewConfig;
        }

        public void setMoreMenuStyle(int i) {
            this.moreMenuStyle = i;
        }

        public void setNavHomeConfig(NavHomeConfig navHomeConfig) {
            this.navHomeConfig = navHomeConfig;
        }

        public void setNavigateBarBackImageRes(int i) {
            this.navigateBarBackImageRes = i;
        }

        public void setNavigationBarBackBtnDarkColor(Integer num) {
            this.navigationBarBackBtnDarkColor = num;
        }

        public void setNavigationBarBackBtnLightColor(Integer num) {
            this.navigationBarBackBtnLightColor = num;
        }

        public void setNavigationBarHeight(Float f) {
            if (f == null || f.floatValue() < 0.0f) {
                return;
            }
            this.navigationBarHeight = f;
        }

        public void setNavigationBarTitleDarkColor(Integer num) {
            this.navigationBarTitleDarkColor = num;
        }

        public void setNavigationBarTitleLightColor(Integer num) {
            this.navigationBarTitleLightColor = num;
        }

        public void setNavigationBarTitleTextAppearance(int i) {
            this.navigationBarTitleTextAppearance = i;
        }

        public void setNavigationBarTitleTextLayoutGravity(int i) {
            this.navigationBarTitleTextLayoutGravity = i;
        }

        public void setResizableOrientationLocked(boolean z) {
            this.resizableOrientationLocked = z;
        }

        public void setThemeStyle(int i) {
            this.themeStyle = i;
            this.themeStyleBeSet = true;
        }

        public void setUseNativeLiveComponent(boolean z) {
            this.useNativeLiveComponent = z;
        }

        public void setWebViewProgressBarColor(int i) {
            this.webViewProgressBarColor = i;
        }

        public void setLoadingLayoutCls(String str) {
            this.loadingLayoutCls = str;
        }
    }

    public String getAboutAppletHandlerClass() {
        return this.aboutAppletHandlerClass;
    }

    @Deprecated
    public String getAccessToken() {
        return this.accessToken;
    }

    @Deprecated
    public String getApiPrefix() {
        return this.apiPrefix;
    }

    public String getApiUrl() {
        return this.apiUrl;
    }

    public Map<String, Object> getApmExtendInfo() {
        return this.apmExtendInfo;
    }

    public String getApmServer() {
        return this.apmServer;
    }

    public String getAppJsonHandlerClass() {
        return this.appJsonHandlerClass;
    }

    public IAppletConfigFactory getAppletConfigFactory() {
        return this.appletConfigFactory;
    }

    public AppletDebugMode getAppletDebugMode() {
        return this.appletDebugMode;
    }

    public int getAppletIntervalUpdateLimit() {
        return this.appletIntervalUpdateLimit;
    }

    public String getAppletText() {
        return this.appletText;
    }

    public String getAppletWebViewClientHandler() {
        return this.appletWebViewClientHandler;
    }

    public String getAppletWebViewLoadHandlerClass() {
        return this.appletWebViewLoadHandlerClass;
    }

    public String getAppletWebViewURLRouterHandlerClass() {
        return this.appletWebViewURLRouterHandlerClass;
    }

    public String getAppletXComponentHandlerClass() {
        return this.appletXComponentHandlerClass;
    }

    public int getAuthDescStrategy() {
        return this.authDescStrategy;
    }

    public String getAuthInfoHandlerClass() {
        return this.authInfoHandlerClass;
    }

    public String getAuthRequestHandlerClass() {
        return this.authRequestHandlerClass;
    }

    public String getAuthResultHandlerClass() {
        return this.authResultHandlerClass;
    }

    public int getBackgroundFetchPeriod() {
        return this.backgroundFetchPeriod;
    }

    public Builder getBuilder() {
        return this.builder;
    }

    public String getChannel() {
        return this.channel;
    }

    public Map<String, String> getCustomPlatformHeader() {
        return this.customPlatformHeader;
    }

    public String getCustomScopeRequestHandlerClass() {
        return this.customScopeRequestHandlerClass;
    }

    public String getCustomWebViewUserAgent() {
        return this.customWebViewUserAgent;
    }

    @Deprecated
    public Boolean getEnableAppletDebug() {
        return this.enableAppletDebug;
    }

    public String getEncryptionType() {
        return this.encryptionType;
    }

    public String getEventReportHandler() {
        return this.eventReportHandler;
    }

    public Boolean getFetchFavoriteStatusWhenHideFavoriteMenu() {
        return this.fetchFavoriteStatusWhenHideFavoriteMenu;
    }

    public List<FinStoreConfig> getFinStoreConfigs() {
        return this.finStoreConfigs;
    }

    public String getFinkey() {
        return this.finkey;
    }

    public ForegroundServiceConfig getForegroundServiceConfig() {
        return this.foregroundServiceConfig;
    }

    public String getGetUserProfileHandlerClass() {
        return this.getUserProfileHandlerClass;
    }

    public Map<String, String> getHeader() {
        return this.header;
    }

    public FinAppConfigPriority getHeaderPriority() {
        return this.headerPriority;
    }

    public IInitConfigVerifyHandler getInitConfigVerifyHandler() {
        return this.initConfigVerifyHandler;
    }

    @Deprecated
    public String getJwt() {
        return this.jwt;
    }

    public String getKillAppletProcessNotice() {
        return this.killAppletProcessNotice;
    }

    public String getLocalInterfaceAppletHandlerClass() {
        return this.localInterfaceAppletHandlerClass;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public String getLogDelegate() {
        return this.logDelegate;
    }

    public XLogLevel getLogLevel() {
        return this.logLevel;
    }

    public long getLogMaxAliveSec() {
        return this.logMaxAliveSec;
    }

    public int getMaxRunningApplet() {
        return this.maxRunningApplet;
    }

    public String getMemberUserId() {
        return this.memberUserId;
    }

    public int getMinAndroidSdkVersion() {
        return this.minAndroidSdkVersion;
    }

    public NavigateDelegate getNavigateDelegate() {
        return this.navigateDelegate;
    }

    public List<String> getNeedToRemoveCookiesDomains() {
        return this.needToRemoveCookiesDomains;
    }

    public String getNetWorkConfigHandlerClass() {
        return this.netWorkConfigHandlerClass;
    }

    public String getNetWorkRequestHandlerClass() {
        return this.netWorkRequestHandlerClass;
    }

    @Deprecated
    public String getOfflineAccountInfoClass() {
        return this.offlineAccountInfoClass;
    }

    public String getOfflinePackageFactoryClass() {
        return this.offlinePackageFactoryClass;
    }

    public int getPageCountLimit() {
        return this.pageCountLimit;
    }

    public String getPerformanceRecordDelegate() {
        return this.performanceRecordDelegate;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getPickerRegionPath() {
        return this.pickerRegionPath;
    }

    public String getPrivacyHandlerClass() {
        return this.privacyHandlerClass;
    }

    public String getProductIdentification() {
        return this.productIdentification;
    }

    public String[] getSchemes() {
        return this.schemes;
    }

    public String getScopeDialogCustomHandlerClass() {
        return this.scopeDialogCustomHandlerClass;
    }

    public String getScopeSettingHandlerClass() {
        return this.scopeSettingHandlerClass;
    }

    public String getScopeStatusChangeHandlerClass() {
        return this.scopeStatusChangeHandlerClass;
    }

    public FinAppConfigPriority getScreenShotPriority() {
        return this.screenShotPriority;
    }

    public String getSdkFingerprint() {
        return this.sdkFingerprint;
    }

    public String getSdkKey() {
        return this.sdkKey;
    }

    public String getSdkSecret() {
        return this.sdkSecret;
    }

    public String getShareAppletHandlerClass() {
        return this.shareAppletHandlerClass;
    }

    public String getShortcutHandlerClass() {
        return this.shortcutHandlerClass;
    }

    public String getTbsCoreUrl() {
        return this.tbsCoreUrl;
    }

    public UIConfig getUiConfig() {
        return this.uiConfig;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getVideoDecoderType() {
        return this.videoDecoderType;
    }

    public String getWatermarkFactoryClass() {
        return this.watermarkFactoryClass;
    }

    public FinAppConfigPriority getWatermarkPriority() {
        return this.watermarkPriority;
    }

    public int getWebViewMixedContentMode() {
        return this.webViewMixedContentMode;
    }

    public String getXLogDir() {
        return this.xLogDir;
    }

    public boolean isAllowEnableWebViewSlowWholeDocumentDraw() {
        Boolean bool = this.allowEnableWebViewSlowWholeDocumentDraw;
        return bool == null || bool.booleanValue();
    }

    public boolean isAllowWebViewCrossOrigin() {
        Boolean bool = this.allowWebViewCrossOrigin;
        return bool == null || bool.booleanValue();
    }

    public boolean isAppletAutoAuthorize() {
        return this.appletAutoAuthorize;
    }

    public boolean isAutoFixDensity() {
        Boolean bool = this.autoFixDensity;
        return bool != null && bool.booleanValue();
    }

    public boolean isBindAppletWithMainProcess() {
        return this.bindAppletWithMainProcess;
    }

    public boolean isDebugMode() {
        return this.isDebugMode;
    }

    public boolean isDisableGetSuperviseInfo() {
        return this.disableGetSuperviseInfo;
    }

    public boolean isDisableRequestPermissions() {
        return this.disableRequestPermissions;
    }

    public boolean isDisableTbs() {
        if (this.enableHoleRender) {
            return true;
        }
        return this.disableTbs;
    }

    public boolean isEnableApmDataCompression() {
        return this.enableApmDataCompression;
    }

    public boolean isEnableHoleRender() {
        return this.enableHoleRender;
    }

    public boolean isEnableJ2V8() {
        return this.enableJ2V8;
    }

    public boolean isEnableLog() {
        return this.enableLog;
    }

    public boolean isEnablePreNewProcess() {
        return this.enablePreNewProcess;
    }

    public boolean isEnableScreenShot() {
        return this.enableScreenShot;
    }

    public boolean isEnableWatermark() {
        return this.enableWatermark;
    }

    public boolean isEnableWebViewDownloadFile() {
        return this.enableWebViewDownloadFile;
    }

    public boolean isEnableXLogConsole() {
        return this.enableXLogConsole;
    }

    public boolean isFloatMode() {
        UIConfig uIConfig = this.uiConfig;
        return uIConfig != null && uIConfig.floatWindowConfig.floatMode;
    }

    @Deprecated
    public boolean isGlideWithJWT() {
        return this.isGlideWithJWT;
    }

    public boolean isIgnoreWebviewCertAuth() {
        return this.ignoreWebviewCertAuth;
    }

    public boolean isShowPrivacyInfoWhenRequestSystemPermission() {
        return this.showPrivacyInfoWhenRequestSystemPermission;
    }

    public boolean isUseLocalTbsCore() {
        return this.useLocalTbsCore;
    }

    public void setChannel(String str) {
        this.channel = str;
        Function0 function0 = this.onUpdate;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void setCustomPlatformHeader(Map<String, String> map) {
        this.customPlatformHeader = map;
    }

    public void setCustomWebViewUserAgent(String str) {
        this.customWebViewUserAgent = str;
    }

    public void setEnableLog(boolean z) {
        this.enableLog = z;
    }

    public void setEnableScreenShot(boolean z) {
        this.enableScreenShot = z;
    }

    public void setEnableWatermark(boolean z) {
        this.enableWatermark = z;
    }

    public void setEnableXLogConsole(boolean z) {
        this.enableXLogConsole = z;
    }

    public void setFetchFavoriteStatusWhenHideFavoriteMenu(Boolean bool) {
        this.fetchFavoriteStatusWhenHideFavoriteMenu = bool;
    }

    public void setGetUserProfileHandlerClass(Class<? extends IUserProfileHandler> cls) {
        this.getUserProfileHandlerClass = cls.getName();
    }

    public void setHeader(Map<String, String> map) {
        this.header = map;
    }

    public void setHeaderPriority(FinAppConfigPriority finAppConfigPriority) {
        this.headerPriority = finAppConfigPriority;
    }

    public void setLogLevel(XLogLevel xLogLevel) {
        this.logLevel = xLogLevel;
    }

    public void setLogMaxAliveSec(long j) {
        this.logMaxAliveSec = j;
    }

    public void setMemberUserId(String str) {
        this.memberUserId = str;
        Function0 function0 = this.onUpdate;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void setNavigateDelegate(NavigateDelegate navigateDelegate) {
        this.navigateDelegate = navigateDelegate;
    }

    public void setPhone(String str) {
        this.phone = str;
        Function0 function0 = this.onUpdate;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void setUserId(String str) {
        this.userId = str;
        Function0 function0 = this.onUpdate;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void setVideoDecoderType(String str) {
        this.videoDecoderType = str;
    }

    public void setXLogDir(String str) {
        this.xLogDir = str;
    }

    public void update() {
        AppletDebugMode appletDebugMode;
        this.sdkKey = this.builder.sdkKey;
        this.sdkSecret = this.builder.sdkSecret;
        this.sdkFingerprint = this.builder.sdkFingerprint;
        this.apiUrl = this.builder.apiUrl;
        this.apmServer = this.builder.apmServer;
        this.apiPrefix = this.builder.apiPrefix;
        this.userId = this.builder.userId;
        this.channel = this.builder.channel;
        this.phone = this.builder.phone;
        this.memberUserId = this.builder.memberUserId;
        this.productIdentification = this.builder.productIdentification;
        this.jwt = this.builder.jwt;
        this.accessToken = this.builder.accessToken;
        this.isDebugMode = this.builder.isDebugMode;
        this.isGlideWithJWT = this.builder.isGlideWithJWT;
        this.uiConfig = this.builder.uiConfig;
        this.apmExtendInfo = this.builder.apmExtendInfo;
        this.encryptionType = this.builder.encryptionType;
        this.encryptServerData = this.builder.encryptServerData;
        this.disableRequestPermissions = this.builder.disableRequestPermissions;
        this.fetchFavoriteStatusWhenHideFavoriteMenu = this.builder.fetchFavoriteStatusWhenHideFavoriteMenu;
        this.authDescStrategy = this.builder.authDescStrategy;
        this.needToRemoveCookiesDomains = this.builder.needToRemoveCookiesDomains;
        this.disableTbs = this.builder.disableTbs;
        this.customWebViewUserAgent = this.builder.customWebViewUserAgent;
        this.webViewMixedContentMode = this.builder.webViewMixedContentMode;
        if (!this.builder.allowEnableWebViewSlowWholeDocumentDraw) {
            this.allowEnableWebViewSlowWholeDocumentDraw = false;
        }
        if (!this.builder.allowWebViewCrossOrigin) {
            this.allowWebViewCrossOrigin = false;
        }
        this.appletIntervalUpdateLimit = this.builder.appletIntervalUpdateLimit;
        this.maxRunningApplet = this.builder.maxRunningApplet;
        this.finStoreConfigs = this.builder.finStoreConfigs;
        this.foregroundServiceConfig = this.builder.foregroundServiceConfig;
        this.bindAppletWithMainProcess = this.builder.bindAppletWithMainProcess;
        this.killAppletProcessNotice = this.builder.killAppletProcessNotice;
        this.appletText = this.builder.appletText;
        this.enableApmDataCompression = this.builder.enableApmDataCompression;
        this.disableGetSuperviseInfo = this.builder.disableGetSuperviseInfo;
        this.appletAutoAuthorize = this.builder.appletAutoAuthorize;
        this.enableAppletDebug = this.builder.enableAppletDebug;
        AppletDebugMode appletDebugMode2 = this.builder.appletDebugMode;
        this.appletDebugMode = appletDebugMode2;
        if (appletDebugMode2 == AppletDebugMode.appletDebugModeUndefined || appletDebugMode2 == null) {
            Boolean bool = this.enableAppletDebug;
            if (bool == null) {
                appletDebugMode = AppletDebugMode.appletDebugModeUndefined;
            } else {
                appletDebugMode = bool.booleanValue() ? AppletDebugMode.appletDebugModeEnable : AppletDebugMode.appletDebugModeDisable;
            }
            this.appletDebugMode = appletDebugMode;
        }
        this.screenShotPriority = this.builder.screenShotPriority;
        this.enableScreenShot = this.builder.enableScreenShot;
        this.watermarkPriority = this.builder.watermarkPriority;
        this.enableWatermark = this.builder.enableWatermark;
        this.appletConfigFactory = this.builder.appletConfigFactory;
        this.watermarkFactoryClass = this.builder.watermarkFactoryClass;
        this.header = this.builder.header;
        this.headerPriority = this.builder.headerPriority;
        this.offlinePackageFactoryClass = this.builder.offlinePackageFactoryClass;
        this.navigateDelegate = this.builder.navigateDelegate;
        this.pageCountLimit = this.builder.pageCountLimit;
        this.minAndroidSdkVersion = this.builder.minAndroidSdkVersion;
        this.logLevel = this.builder.logLevel;
        this.logMaxAliveSec = this.builder.logMaxAliveSec;
        this.xLogDir = this.builder.xLogDir;
        this.offlineAccountInfoClass = this.builder.offlineAccountInfoClass;
        this.ignoreWebviewCertAuth = this.builder.ignoreWebviewCertAuth;
        this.schemes = this.builder.schemes;
        this.logDelegate = this.builder.logDelegate;
        this.performanceRecordDelegate = this.builder.performanceRecordDelegate;
        this.eventReportHandler = this.builder.eventReportHandler;
        this.shareAppletHandlerClass = this.builder.shareAppletHandlerClass;
        this.appJsonHandlerClass = this.builder.appJsonHandlerClass;
        this.enablePreNewProcess = this.builder.enablePreNewProcess;
        this.locale = this.builder.locale;
        this.authRequestHandlerClass = this.builder.authRequestHandlerClass;
        this.customScopeRequestHandlerClass = this.builder.customScopeRequestHandlerClass;
        this.authResultHandlerClass = this.builder.authResultHandlerClass;
        this.scopeSettingHandlerClass = this.builder.scopeSettingHandlerClass;
        this.authInfoHandlerClass = this.builder.authInfoHandlerClass;
        this.aboutAppletHandlerClass = this.builder.aboutAppletHandlerClass;
        this.appletWebViewLoadHandlerClass = this.builder.appletWebViewLoadHandlerClass;
        this.appletWebViewURLRouterHandlerClass = this.builder.appletWebViewURLRouterHandlerClass;
        this.appletXComponentHandlerClass = this.builder.appletXComponentHandlerClass;
        this.privacyHandlerClass = this.builder.privacyHandlerClass;
        this.showPrivacyInfoWhenRequestSystemPermission = this.builder.showPrivacyInfoWhenRequestSystemPermission;
        this.finkey = this.builder.finkey;
        this.initConfigVerifyHandler = this.builder.initConfigVerifyHandler;
        this.useLocalTbsCore = this.builder.useLocalTbsCore;
        this.tbsCoreUrl = this.builder.tbsCoreUrl;
        this.localInterfaceAppletHandlerClass = this.builder.localInterfaceAppletHandlerClass;
        this.getUserProfileHandlerClass = this.builder.getUserProfileHandlerClass;
        this.scopeDialogCustomHandlerClass = this.builder.scopeDialogCustomHandlerClass;
        this.shortcutHandlerClass = this.builder.shortcutHandlerClass;
        this.enableJ2V8 = this.builder.enableJ2V8;
        this.scopeStatusChangeHandlerClass = this.builder.scopeStatusChangeHandlerClass;
        if (isFloatMode()) {
            AnimKt.setActivityTransitionAnim(FadeInAnim.INSTANCE);
        }
        Function0 function0 = this.onUpdate;
        if (function0 != null) {
            function0.invoke();
        }
        this.enableWebViewDownloadFile = this.builder.enableWebViewDownloadFile;
        this.enableLog = this.builder.enableLog;
        this.enableXLogConsole = this.builder.enableXLogConsole;
        this.pickerRegionPath = this.builder.pickerRegionPath;
        this.backgroundFetchPeriod = this.builder.backgroundFetchPeriod;
        this.netWorkRequestHandlerClass = this.builder.netWorkRequestHandlerClass;
        this.netWorkConfigHandlerClass = this.builder.netWorkConfigHandlerClass;
        this.appletWebViewClientHandler = this.builder.appletWebViewClientHandler;
        this.enableHoleRender = this.builder.enableHoleRender;
        this.videoDecoderType = this.builder.videoDecoderType;
        Builder builder = this.builder;
        this.customPlatformHeader = builder.customPlatformHeader;
        if (builder.autoFixDensity) {
            this.autoFixDensity = true;
        }
    }

    private FinAppConfig(Builder builder) {
        this.sdkKey = "";
        this.sdkSecret = "";
        this.sdkFingerprint = "";
        this.apiUrl = "";
        this.apmServer = "";
        this.apiPrefix = "";
        this.uiConfig = new UIConfig();
        this.authDescStrategy = 0;
        this.minAndroidSdkVersion = 21;
        this.logMaxAliveSec = -1L;
        this.xLogDir = null;
        this.offlineAccountInfoClass = null;
        this.ignoreWebviewCertAuth = false;
        this.schemes = null;
        this.enablePreNewProcess = true;
        this.logDelegate = null;
        this.performanceRecordDelegate = null;
        this.eventReportHandler = null;
        this.shareAppletHandlerClass = null;
        this.appJsonHandlerClass = null;
        this.locale = Locale.SIMPLIFIED_CHINESE;
        this.authRequestHandlerClass = null;
        this.customScopeRequestHandlerClass = null;
        this.authResultHandlerClass = null;
        this.scopeSettingHandlerClass = null;
        this.authInfoHandlerClass = null;
        this.aboutAppletHandlerClass = null;
        this.appletWebViewLoadHandlerClass = null;
        this.appletWebViewURLRouterHandlerClass = null;
        this.appletXComponentHandlerClass = null;
        this.privacyHandlerClass = null;
        this.showPrivacyInfoWhenRequestSystemPermission = false;
        this.finkey = null;
        this.initConfigVerifyHandler = null;
        this.localInterfaceAppletHandlerClass = null;
        this.getUserProfileHandlerClass = null;
        this.scopeDialogCustomHandlerClass = null;
        this.shortcutHandlerClass = null;
        this.enableJ2V8 = false;
        this.scopeStatusChangeHandlerClass = null;
        this.onUpdate = null;
        this.enableWebViewDownloadFile = true;
        this.enableLog = false;
        this.enableXLogConsole = true;
        this.backgroundFetchPeriod = 12;
        this.netWorkRequestHandlerClass = null;
        this.netWorkConfigHandlerClass = null;
        this.appletWebViewClientHandler = null;
        this.enableHoleRender = false;
        this.videoDecoderType = VIDEO_DECODER_TYPE_MEDIA_PLAYER;
        this.builder = builder;
        update();
    }

    public void setGetUserProfileHandlerClass(String str) {
        this.getUserProfileHandlerClass = str;
    }

    public static class ForegroundServiceConfig {
        public String notificationChannelDesc;
        public String notificationChannelId;
        public String notificationChannelName;
        public String notificationContent;
        public int notificationIcon;
        public String notificationTitle;
        public boolean runWithForegroundService;

        public ForegroundServiceConfig(boolean z, int i, String str, String str2) {
            this.runWithForegroundService = z;
            this.notificationIcon = i;
            this.notificationTitle = str;
            this.notificationContent = str2;
        }

        public ForegroundServiceConfig(boolean z, int i, String str, String str2, String str3, String str4, String str5) {
            this.runWithForegroundService = z;
            this.notificationIcon = i;
            this.notificationTitle = str;
            this.notificationContent = str2;
            this.notificationChannelId = str3;
            this.notificationChannelName = str4;
            this.notificationChannelDesc = str5;
        }
    }
}
