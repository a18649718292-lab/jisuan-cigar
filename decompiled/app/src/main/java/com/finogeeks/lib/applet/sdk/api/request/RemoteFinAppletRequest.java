package com.finogeeks.lib.applet.sdk.api.request;

import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.i.f.a;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteFinAppletRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u001fH\u0007J\u0010\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0007J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"J\u001a\u0010#\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0003J\u0015\u0010$\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0016J\u001c\u0010&\u001a\u00020\u00002\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010(J\r\u0010)\u001a\u00020*H\u0010¢\u0006\u0002\b+R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\"\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u0011@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/RemoteFinAppletRequest;", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;", "appId", "", "(Ljava/lang/String;)V", "apiServer", "(Ljava/lang/String;Ljava/lang/String;)V", "getApiServer", "()Ljava/lang/String;", "getAppId", "<set-?>", "appType", "getAppType", "offlineAppletPath", "getOfflineAppletPath", "offlineLibraryPath", "getOfflineLibraryPath", "", "sequence", "getSequence", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "startParams", "getStartParams", "()Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "type", "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "getType", "()Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest$Type;", "setAppType", "Lcom/finogeeks/lib/applet/modules/store/FinAppletType;", "setForceUpdate", "forceUpdate", "", "setOfflineParams", "setSequence", "(Ljava/lang/Integer;)Lcom/finogeeks/lib/applet/sdk/api/request/RemoteFinAppletRequest;", "setStartParams", "params", "", "toFinAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "toFinAppInfo$finapplet_release", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class RemoteFinAppletRequest extends IFinAppletRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String apiServer;
    private final String appId;
    private String appType;
    private String offlineAppletPath;
    private String offlineLibraryPath;
    private Integer sequence;
    private FinAppInfo.StartParams startParams;
    private final IFinAppletRequest.Type type;

    /* JADX INFO: compiled from: RemoteFinAppletRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/request/RemoteFinAppletRequest$Companion;", "", "()V", "internalRequest", "Lcom/finogeeks/lib/applet/sdk/api/request/RemoteFinAppletRequest;", "appId", "", "internalRequest$finapplet_release", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final RemoteFinAppletRequest internalRequest$finapplet_release(String appId) {
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            return new RemoteFinAppletRequest(appId, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RemoteFinAppletRequest(String apiServer, String appId) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.apiServer = apiServer;
        this.appId = appId;
        this.type = IFinAppletRequest.Type.REMOTE;
    }

    public final String getApiServer() {
        return this.apiServer;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppType() {
        return this.appType;
    }

    public final String getOfflineAppletPath() {
        return this.offlineAppletPath;
    }

    public final String getOfflineLibraryPath() {
        return this.offlineLibraryPath;
    }

    public final Integer getSequence() {
        return this.sequence;
    }

    public final FinAppInfo.StartParams getStartParams() {
        return this.startParams;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest
    public IFinAppletRequest.Type getType() {
        return this.type;
    }

    @Deprecated(message = "request will automatically setup appType")
    public final RemoteFinAppletRequest setAppType(String appType) {
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        this.appType = appType;
        return this;
    }

    public final RemoteFinAppletRequest setForceUpdate(boolean forceUpdate) {
        setForceUpdate(forceUpdate);
        return this;
    }

    public final RemoteFinAppletRequest setOfflineParams(String offlineLibraryPath, String offlineAppletPath) {
        this.offlineLibraryPath = offlineLibraryPath;
        this.offlineAppletPath = offlineAppletPath;
        return this;
    }

    public final RemoteFinAppletRequest setSequence(Integer sequence) {
        this.sequence = sequence;
        return this;
    }

    public final RemoteFinAppletRequest setStartParams(Map<String, String> params) {
        this.startParams = new FinAppInfo.StartParams(params);
        return this;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest
    public FinAppInfo toFinAppInfo$finapplet_release() {
        FinAppInfo finAppInfo$finapplet_release = super.toFinAppInfo$finapplet_release();
        finAppInfo$finapplet_release.setAppId(this.appId);
        finAppInfo$finapplet_release.setSequence((Integer) s.a((int) this.sequence, -1));
        String str = this.appType;
        if (str == null || str.length() == 0) {
            finAppInfo$finapplet_release.setAppType(s.a(finAppInfo$finapplet_release.getSequence(), 0) ? "release" : "review");
        } else {
            finAppInfo$finapplet_release.setAppType(this.appType);
        }
        finAppInfo$finapplet_release.setStartParams(this.startParams);
        a aVar = a.b;
        String appId = finAppInfo$finapplet_release.getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        finAppInfo$finapplet_release.setGrayAppletVersionConfigs(aVar.a(appId));
        finAppInfo$finapplet_release._componentAllowLoadApplet = get_componentAllowLoadApplet();
        return finAppInfo$finapplet_release;
    }

    @Deprecated(message = "request will automatically setup appType")
    public final RemoteFinAppletRequest setAppType(FinAppletType appType) {
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        this.appType = appType.getValue();
        return this;
    }

    public final RemoteFinAppletRequest setStartParams(FinAppInfo.StartParams params) {
        this.startParams = params;
        return this;
    }

    public /* synthetic */ RemoteFinAppletRequest(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private RemoteFinAppletRequest(String str) {
        this("", str);
    }
}
