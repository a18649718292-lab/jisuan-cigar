package com.finogeeks.lib.applet.sdk.api.request;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IFinAppletRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 f2\u00020\u0001:\u0005fghijB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010N\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u0010\u0010O\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\nJ\u0015\u0010P\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010QJ\u0010\u0010R\u001a\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u0014J\u000e\u0010S\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0004J\u000e\u0010T\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010U\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0004J\u000e\u0010V\u001a\u00020\u00002\u0006\u0010W\u001a\u00020\u0004J\u000e\u0010X\u001a\u00020\u00002\u0006\u0010W\u001a\u00020\u0004J\u000e\u0010Y\u001a\u00020\u00002\u0006\u00104\u001a\u000203J\u000e\u0010Z\u001a\u00020\u00002\u0006\u00108\u001a\u000207J\u001c\u0010[\u001a\u00020\u00002\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010;J\u001b\u0010\\\u001a\u00020\u00002\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010?¢\u0006\u0002\u0010]J\u0010\u0010^\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0004H\u0007J\u0010\u0010_\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u0004H\u0007J\u000e\u0010`\u001a\u00020\u00002\u0006\u0010E\u001a\u00020DJ\u000e\u0010a\u001a\u00020\u00002\u0006\u0010H\u001a\u00020\u0014J\u000e\u0010b\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0004J\r\u0010c\u001a\u00020dH\u0010¢\u0006\u0002\beR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR$\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\t\u001a\u0004\u0018\u00010\u0014@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006R\u001e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0006R\u001e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\u001f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR\u001e\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0006R$\u0010$\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001a\u0010'\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0006R\u001e\u0010.\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0006R\u0011\u00100\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b0\u0010\u0006R\u0011\u00101\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b1\u0010\u0006R\u001e\u00102\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0006R\u001e\u00104\u001a\u0002032\u0006\u0010\t\u001a\u000203@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001e\u00108\u001a\u0002072\u0006\u0010\t\u001a\u000207@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R:\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010;2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010;@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R0\u0010@\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010?2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010?@BX\u0086\u000e¢\u0006\n\n\u0002\u0010C\u001a\u0004\bA\u0010BR\u001e\u0010E\u001a\u00020D2\u0006\u0010\t\u001a\u00020D@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR$\u0010H\u001a\u0004\u0018\u00010\u00142\b\u0010\t\u001a\u0004\u0018\u00010\u0014@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\bI\u0010\u0017R\u0012\u0010J\u001a\u00020KX¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006k"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;", "", "()V", "_componentAllowLoadApplet", "", "get_componentAllowLoadApplet", "()Z", "set_componentAllowLoadApplet", "(Z)V", "<set-?>", "", "appAvatar", "getAppAvatar", "()Ljava/lang/String;", "appTitle", "getAppTitle", "appletAutoAuthorize", "getAppletAutoAuthorize", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "", "backgroundColorContent", "getBackgroundColorContent", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "disableTbs", "getDisableTbs", "enableAccessibility", "getEnableAccessibility", "enableHoleRender", "getEnableHoleRender", "enableMultiComponent", "getEnableMultiComponent", "setEnableMultiComponent", "enableMultiSameApplet", "getEnableMultiSameApplet", "forceUpdate", "getForceUpdate", "setForceUpdate", TypedValues.TransitionType.S_FROM, "getFrom", "()I", "setFrom", "(I)V", "hideMiniProgramCloseButton", "getHideMiniProgramCloseButton", "hideMiniProgramMoreButton", "getHideMiniProgramMoreButton", "isSingleProcess", "isSingleTask", "isWakeUnlock", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$ProcessMode;", "processMode", "getProcessMode", "()Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$ProcessMode;", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$ReLaunchMode;", "reLaunchMode", "getReLaunchMode", "()Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$ReLaunchMode;", "", "replaceUrlMap", "getReplaceUrlMap", "()Ljava/util/Map;", "", "schemes", "getSchemes", "()[Ljava/lang/String;", "[Ljava/lang/String;", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$TaskMode;", "taskMode", "getTaskMode", "()Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$TaskMode;", "themeStyle", "getThemeStyle", "type", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "getType", "()Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "setAppAvatar", "setAppTitle", "setAppletAutoAuthorize", "(Ljava/lang/Boolean;)Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;", "setBackgroundColorContent", "setDisableTbs", "setEnableAccessibility", "setEnableHoleRender", "setHideMiniProgramCloseButton", AppConfig.NAVIGATION_STYLE_HIDE, "setHideMiniProgramMoreButton", "setProcessMode", "setReLaunchMode", "setReplaceUrlMap", "setSchemes", "([Ljava/lang/String;)Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;", "setSingleProcess", "setSingleTask", "setTaskMode", "setThemeStyle", "setWakeUnlock", "toFinAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "toFinAppInfo$finapplet_release", "Companion", "ProcessMode", "ReLaunchMode", "TaskMode", "Type", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class IFinAppletRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean _componentAllowLoadApplet;
    private String appAvatar;
    private String appTitle;
    private Boolean appletAutoAuthorize;
    private Integer backgroundColorContent;
    private boolean disableTbs;
    private boolean enableAccessibility;
    private boolean enableHoleRender;
    private boolean enableMultiComponent;
    private boolean enableMultiSameApplet;
    private boolean forceUpdate;
    private int from;
    private boolean hideMiniProgramCloseButton;
    private boolean hideMiniProgramMoreButton;
    private boolean isWakeUnlock;
    private Map<String, String> replaceUrlMap;
    private String[] schemes;
    private Integer themeStyle;
    private ProcessMode processMode = ProcessMode.MULTI;
    private TaskMode taskMode = TaskMode.MULTI;
    private ReLaunchMode reLaunchMode = ReLaunchMode.PARAMS_EXIST;

    /* JADX INFO: compiled from: IFinAppletRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006JH\u0010\u000b\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0006J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Companion;", "", "()V", "fromAppId", "Lcom/finogeeks/lib/applet/sdk/api/request/RemoteFinAppletRequest;", "appId", "", "apiServer", "fromDecrypt", "Lcom/finogeeks/lib/applet/sdk/api/request/DecryptFinAppletRequest;", "info", "fromLocal", "Lcom/finogeeks/lib/applet/sdk/api/request/LocalFinAppletRequest;", "appVersion", "appTitle", "appAvatar", "startParams", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "frameworkPath", "fromLocalInterface", "Lcom/finogeeks/lib/applet/sdk/api/request/LocalInterfaceFinAppletRequest;", "fromQrCode", "Lcom/finogeeks/lib/applet/sdk/api/request/QrCodeFinAppletRequest;", "qrCode", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final RemoteFinAppletRequest fromAppId(String appId) {
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            return RemoteFinAppletRequest.INSTANCE.internalRequest$finapplet_release(appId);
        }

        public final DecryptFinAppletRequest fromDecrypt(String info) {
            Intrinsics.checkParameterIsNotNull(info, "info");
            return new DecryptFinAppletRequest(info, null);
        }

        public final LocalFinAppletRequest fromLocal(String apiServer, String appId, String appVersion, String appTitle, String appAvatar, FinAppInfo.StartParams startParams, String frameworkPath) {
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            Intrinsics.checkParameterIsNotNull(frameworkPath, "frameworkPath");
            return new LocalFinAppletRequest(apiServer, appId, appVersion, appTitle, appAvatar, startParams, frameworkPath);
        }

        public final LocalInterfaceFinAppletRequest fromLocalInterface(String apiServer, String appId) {
            Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            return new LocalInterfaceFinAppletRequest(apiServer, appId);
        }

        public final QrCodeFinAppletRequest fromQrCode(String qrCode) {
            Intrinsics.checkParameterIsNotNull(qrCode, "qrCode");
            return new QrCodeFinAppletRequest(qrCode);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RemoteFinAppletRequest fromAppId(String apiServer, String appId) {
            Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            return new RemoteFinAppletRequest(apiServer, appId);
        }
    }

    /* JADX INFO: compiled from: IFinAppletRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$ProcessMode;", "", "(Ljava/lang/String;I)V", "MULTI", "SINGLE", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public enum ProcessMode {
        MULTI,
        SINGLE
    }

    /* JADX INFO: compiled from: IFinAppletRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$ReLaunchMode;", "", "(Ljava/lang/String;I)V", "PARAMS_EXIST", "ONLY_PARAMS_DIFF", "ALWAYS", "NEVER", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public enum ReLaunchMode {
        PARAMS_EXIST,
        ONLY_PARAMS_DIFF,
        ALWAYS,
        NEVER
    }

    /* JADX INFO: compiled from: IFinAppletRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$TaskMode;", "", "(Ljava/lang/String;I)V", "MULTI", "SINGLE", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public enum TaskMode {
        MULTI,
        SINGLE
    }

    /* JADX INFO: compiled from: IFinAppletRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "", "(Ljava/lang/String;I)V", "REMOTE", "DECRYPT", "QRCODE", "LOCAL", "LOCAL_INTERFACE", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public enum Type {
        REMOTE,
        DECRYPT,
        QRCODE,
        LOCAL,
        LOCAL_INTERFACE
    }

    public final String getAppAvatar() {
        return this.appAvatar;
    }

    public final String getAppTitle() {
        return this.appTitle;
    }

    public final Boolean getAppletAutoAuthorize() {
        return this.appletAutoAuthorize;
    }

    public final Integer getBackgroundColorContent() {
        return this.backgroundColorContent;
    }

    public final boolean getDisableTbs() {
        return this.disableTbs;
    }

    public final boolean getEnableAccessibility() {
        return this.enableAccessibility;
    }

    public final boolean getEnableHoleRender() {
        return this.enableHoleRender;
    }

    public final boolean getEnableMultiComponent() {
        return this.enableMultiComponent;
    }

    public final boolean getEnableMultiSameApplet() {
        return this.enableMultiSameApplet;
    }

    public final boolean getForceUpdate() {
        return this.forceUpdate;
    }

    public final int getFrom() {
        return this.from;
    }

    public final boolean getHideMiniProgramCloseButton() {
        return this.hideMiniProgramCloseButton;
    }

    public final boolean getHideMiniProgramMoreButton() {
        return this.hideMiniProgramMoreButton;
    }

    public final ProcessMode getProcessMode() {
        return this.processMode;
    }

    public final ReLaunchMode getReLaunchMode() {
        return this.reLaunchMode;
    }

    public final Map<String, String> getReplaceUrlMap() {
        return this.replaceUrlMap;
    }

    public final String[] getSchemes() {
        return this.schemes;
    }

    public final TaskMode getTaskMode() {
        return this.taskMode;
    }

    public final Integer getThemeStyle() {
        return this.themeStyle;
    }

    public abstract Type getType();

    public final boolean get_componentAllowLoadApplet() {
        return this._componentAllowLoadApplet;
    }

    public final boolean isSingleProcess() {
        return this.processMode == ProcessMode.SINGLE;
    }

    public final boolean isSingleTask() {
        return this.taskMode == TaskMode.SINGLE;
    }

    /* JADX INFO: renamed from: isWakeUnlock, reason: from getter */
    public final boolean getIsWakeUnlock() {
        return this.isWakeUnlock;
    }

    public final IFinAppletRequest setAppAvatar(String appAvatar) {
        this.appAvatar = appAvatar;
        return this;
    }

    public final IFinAppletRequest setAppTitle(String appTitle) {
        this.appTitle = appTitle;
        return this;
    }

    public final IFinAppletRequest setAppletAutoAuthorize(Boolean appletAutoAuthorize) {
        this.appletAutoAuthorize = appletAutoAuthorize;
        return this;
    }

    public final IFinAppletRequest setBackgroundColorContent(int backgroundColorContent) {
        this.backgroundColorContent = Integer.valueOf(backgroundColorContent);
        return this;
    }

    public final IFinAppletRequest setDisableTbs(boolean disableTbs) {
        if (this.enableHoleRender) {
            this.disableTbs = true;
        } else {
            this.disableTbs = disableTbs;
        }
        return this;
    }

    public final IFinAppletRequest setEnableAccessibility(boolean enableAccessibility) {
        this.enableAccessibility = enableAccessibility;
        return this;
    }

    public final IFinAppletRequest setEnableHoleRender(boolean enableHoleRender) {
        if (enableHoleRender) {
            this.disableTbs = true;
        }
        this.enableHoleRender = enableHoleRender;
        return this;
    }

    public final void setEnableMultiComponent(boolean z) {
        this.enableMultiComponent = z;
    }

    protected final void setForceUpdate(boolean z) {
        this.forceUpdate = z;
    }

    public final void setFrom(int i) {
        this.from = i;
    }

    public final IFinAppletRequest setHideMiniProgramCloseButton(boolean hide) {
        this.hideMiniProgramCloseButton = hide;
        return this;
    }

    public final IFinAppletRequest setHideMiniProgramMoreButton(boolean hide) {
        this.hideMiniProgramMoreButton = hide;
        return this;
    }

    public final IFinAppletRequest setProcessMode(ProcessMode processMode) {
        Intrinsics.checkParameterIsNotNull(processMode, "processMode");
        this.processMode = processMode;
        return this;
    }

    public final IFinAppletRequest setReLaunchMode(ReLaunchMode reLaunchMode) {
        Intrinsics.checkParameterIsNotNull(reLaunchMode, "reLaunchMode");
        this.reLaunchMode = reLaunchMode;
        return this;
    }

    public final IFinAppletRequest setReplaceUrlMap(Map<String, String> replaceUrlMap) {
        this.replaceUrlMap = replaceUrlMap;
        return this;
    }

    public final IFinAppletRequest setSchemes(String[] schemes) {
        this.schemes = schemes;
        return this;
    }

    @Deprecated(message = "Use setProcessMode(ProcessMode): IFinAppletRequest instead.", replaceWith = @ReplaceWith(expression = "setProcessMode(if (isSingleProcess) ProcessMode.SINGLE else ProcessMode.MULTI)", imports = {"com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest.ProcessMode", "com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest.ProcessMode"}))
    public final IFinAppletRequest setSingleProcess(boolean isSingleProcess) {
        if (isSingleProcess) {
            this.processMode = ProcessMode.SINGLE;
            this.taskMode = TaskMode.SINGLE;
        } else {
            this.processMode = ProcessMode.MULTI;
        }
        return this;
    }

    @Deprecated(message = "Use setTaskMode(TaskMode): IFinAppletRequest instead.", replaceWith = @ReplaceWith(expression = "setTaskMode(if (isSingleTask) TaskMode.SINGLE else TaskMode.MULTI)", imports = {"com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest.TaskMode", "com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest.TaskMode"}))
    public final IFinAppletRequest setSingleTask(boolean isSingleTask) {
        return setTaskMode(isSingleTask ? TaskMode.SINGLE : TaskMode.MULTI);
    }

    public final IFinAppletRequest setTaskMode(TaskMode taskMode) {
        Intrinsics.checkParameterIsNotNull(taskMode, "taskMode");
        this.taskMode = taskMode;
        return this;
    }

    public final IFinAppletRequest setThemeStyle(int themeStyle) {
        this.themeStyle = Integer.valueOf(themeStyle);
        return this;
    }

    public final IFinAppletRequest setWakeUnlock(boolean isWakeUnlock) {
        this.isWakeUnlock = isWakeUnlock;
        return this;
    }

    public final void set_componentAllowLoadApplet(boolean z) {
        this._componentAllowLoadApplet = z;
    }

    public FinAppInfo toFinAppInfo$finapplet_release() {
        FinAppInfo finAppInfo = new FinAppInfo();
        finAppInfo.setStartTime(System.currentTimeMillis());
        finAppInfo.setForceUpdate(this.forceUpdate);
        finAppInfo.setCustomAppTitle(this.appTitle);
        finAppInfo.setCustomAppAvatar(this.appAvatar);
        finAppInfo.setSchemes(this.schemes);
        finAppInfo.setReplaceUrlMap(this.replaceUrlMap);
        finAppInfo.setHideMiniProgramCloseButton(this.hideMiniProgramCloseButton);
        finAppInfo.setHideMiniProgramMoreButton(this.hideMiniProgramMoreButton);
        finAppInfo.setFrom(this.from);
        finAppInfo.setReLaunchMode(this.reLaunchMode.name());
        if (this.disableTbs) {
            finAppInfo.setDisableTbs(true);
        }
        if (this.enableHoleRender) {
            finAppInfo.setEnableHoleRender(true);
        }
        boolean z = this.enableAccessibility;
        if (z) {
            finAppInfo.setEnableAccessibility(Boolean.valueOf(z));
        }
        Integer num = this.themeStyle;
        if (num != null) {
            finAppInfo.setThemeStyle(num);
        }
        Integer num2 = this.backgroundColorContent;
        if (num2 != null) {
            finAppInfo.setBackgroundColorContent(num2);
        }
        boolean z2 = this.isWakeUnlock;
        if (z2) {
            finAppInfo.setWakeUnlock(Boolean.valueOf(z2));
        }
        Boolean bool = this.appletAutoAuthorize;
        if (bool != null) {
            finAppInfo.setAppletAutoAuthorize(bool);
        }
        return finAppInfo;
    }
}
