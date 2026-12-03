package com.finogeeks.lib.applet.sdk.api.request;

import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.model.DebugInfo;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalInterfaceFinAppletRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eJ\u001c\u0010!\u001a\u00020\u00002\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$J\u0010\u0010%\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0017J\r\u0010'\u001a\u00020(H\u0010¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R:\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\t\u001a\u0004\u0018\u00010\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006*"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/LocalInterfaceFinAppletRequest;", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;", "apiServer", "", "appId", "(Ljava/lang/String;Ljava/lang/String;)V", "getApiServer", "()Ljava/lang/String;", "getAppId", "<set-?>", "Lcom/finogeeks/lib/applet/modules/store/FinAppletType;", "appType", "getAppType", "()Lcom/finogeeks/lib/applet/modules/store/FinAppletType;", "Lcom/finogeeks/lib/applet/model/DebugInfo;", "debugInfo", "getDebugInfo", "()Lcom/finogeeks/lib/applet/model/DebugInfo;", "", "", "extraData", "getExtraData", "()Ljava/util/Map;", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "startParams", "getStartParams", "()Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "type", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "getType", "()Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "setAppType", "setDebugInfo", "setExtraData", "setForceUpdate", "forceUpdate", "", "setStartParams", "params", "toFinAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "toFinAppInfo$finapplet_release", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class LocalInterfaceFinAppletRequest extends IFinAppletRequest {
    private final String apiServer;
    private final String appId;
    private FinAppletType appType;
    private DebugInfo debugInfo;
    private Map<String, ? extends Object> extraData;
    private FinAppInfo.StartParams startParams;
    private final IFinAppletRequest.Type type;

    public LocalInterfaceFinAppletRequest(String apiServer, String appId) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.apiServer = apiServer;
        this.appId = appId;
        this.type = IFinAppletRequest.Type.LOCAL_INTERFACE;
        this.appType = FinAppletType.RELEASE;
    }

    public final String getApiServer() {
        return this.apiServer;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final FinAppletType getAppType() {
        return this.appType;
    }

    public final DebugInfo getDebugInfo() {
        return this.debugInfo;
    }

    public final Map<String, Object> getExtraData() {
        return this.extraData;
    }

    public final FinAppInfo.StartParams getStartParams() {
        return this.startParams;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest
    public IFinAppletRequest.Type getType() {
        return this.type;
    }

    public final LocalInterfaceFinAppletRequest setAppType(FinAppletType appType) {
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        this.appType = appType;
        return this;
    }

    public final LocalInterfaceFinAppletRequest setDebugInfo(DebugInfo debugInfo) {
        Intrinsics.checkParameterIsNotNull(debugInfo, "debugInfo");
        this.debugInfo = debugInfo;
        return this;
    }

    public final LocalInterfaceFinAppletRequest setExtraData(Map<String, ? extends Object> extraData) {
        this.extraData = extraData;
        return this;
    }

    public final LocalInterfaceFinAppletRequest setForceUpdate(boolean forceUpdate) {
        setForceUpdate(forceUpdate);
        return this;
    }

    public final LocalInterfaceFinAppletRequest setStartParams(FinAppInfo.StartParams params) {
        this.startParams = params;
        return this;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest
    public FinAppInfo toFinAppInfo$finapplet_release() {
        FinAppInfo finAppInfo$finapplet_release = super.toFinAppInfo$finapplet_release();
        finAppInfo$finapplet_release.setAppId(this.appId);
        finAppInfo$finapplet_release.setRequestType(getType().name());
        finAppInfo$finapplet_release.setAppType(this.appType.getValue());
        finAppInfo$finapplet_release.setStartParams(this.startParams);
        finAppInfo$finapplet_release.setExtraData(this.extraData);
        finAppInfo$finapplet_release.setDebugInfo(this.debugInfo);
        return finAppInfo$finapplet_release;
    }
}
