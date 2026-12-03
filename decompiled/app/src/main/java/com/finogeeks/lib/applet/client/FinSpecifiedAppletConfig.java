package com.finogeeks.lib.applet.client;

import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.huawei.hms.network.embedded.k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinSpecifiedAppletConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0002\b\u0010R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/client/FinSpecifiedAppletConfig;", "", "builder", "Lcom/finogeeks/lib/applet/client/FinSpecifiedAppletConfig$Builder;", "(Lcom/finogeeks/lib/applet/client/FinSpecifiedAppletConfig$Builder;)V", "enableScreenShot", "", "Ljava/lang/Boolean;", "enableWatermark", "header", "", "", "isHideBackHome", "merge", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "merge$finapplet_release", "Builder", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinSpecifiedAppletConfig {
    private final Boolean enableScreenShot;
    private final Boolean enableWatermark;
    private final Map<String, String> header;
    private final Boolean isHideBackHome;

    /* JADX INFO: compiled from: FinSpecifiedAppletConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\u0015\u0010\u0013\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0017\u001a\u00020\u00002\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\u0015\u0010\u0018\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R:\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/client/FinSpecifiedAppletConfig$Builder;", "", "()V", "<set-?>", "", "enableScreenShot", "getEnableScreenShot", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "enableWatermark", "getEnableWatermark", "", "", "header", "getHeader", "()Ljava/util/Map;", "isHideBackHome", "build", "Lcom/finogeeks/lib/applet/client/FinSpecifiedAppletConfig;", "setEnableScreenShot", k.g, "(Ljava/lang/Boolean;)Lcom/finogeeks/lib/applet/client/FinSpecifiedAppletConfig$Builder;", "setEnableWatermark", "setHeader", "setIsHideBackHome", AppConfig.NAVIGATION_STYLE_HIDE, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Builder {
        private Boolean enableScreenShot;
        private Boolean enableWatermark;
        private Map<String, String> header;
        private Boolean isHideBackHome;

        public final FinSpecifiedAppletConfig build() {
            return new FinSpecifiedAppletConfig(this, null);
        }

        public final Boolean getEnableScreenShot() {
            return this.enableScreenShot;
        }

        public final Boolean getEnableWatermark() {
            return this.enableWatermark;
        }

        public final Map<String, String> getHeader() {
            return this.header;
        }

        /* JADX INFO: renamed from: isHideBackHome, reason: from getter */
        public final Boolean getIsHideBackHome() {
            return this.isHideBackHome;
        }

        public final Builder setEnableScreenShot(Boolean enable) {
            this.enableScreenShot = enable;
            return this;
        }

        public final Builder setEnableWatermark(Boolean enable) {
            this.enableWatermark = enable;
            return this;
        }

        public final Builder setHeader(Map<String, String> header) {
            this.header = header;
            return this;
        }

        public final Builder setIsHideBackHome(Boolean hide) {
            this.isHideBackHome = hide;
            return this;
        }
    }

    public /* synthetic */ FinSpecifiedAppletConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final /* synthetic */ FinAppConfig merge$finapplet_release(FinAppConfig finAppConfig) {
        if (finAppConfig == null) {
            return null;
        }
        FinAppConfig mergedFinAppConfig = (FinAppConfig) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(finAppConfig), FinAppConfig.class);
        if (finAppConfig.getScreenShotPriority() != FinAppConfigPriority.GLOBAL && this.enableScreenShot != null) {
            Intrinsics.checkExpressionValueIsNotNull(mergedFinAppConfig, "mergedFinAppConfig");
            mergedFinAppConfig.setEnableScreenShot(this.enableScreenShot.booleanValue());
        }
        if (finAppConfig.getWatermarkPriority() != FinAppConfigPriority.GLOBAL && this.enableWatermark != null) {
            Intrinsics.checkExpressionValueIsNotNull(mergedFinAppConfig, "mergedFinAppConfig");
            mergedFinAppConfig.setEnableWatermark(this.enableWatermark.booleanValue());
        }
        if (finAppConfig.getHeaderPriority() != FinAppConfigPriority.GLOBAL && this.header != null) {
            Intrinsics.checkExpressionValueIsNotNull(mergedFinAppConfig, "mergedFinAppConfig");
            mergedFinAppConfig.setHeader(this.header);
        }
        FinAppConfig.UIConfig uiConfig = finAppConfig.getUiConfig();
        if (uiConfig != null && uiConfig.getIsHideBackHomePriority() != FinAppConfigPriority.GLOBAL && this.isHideBackHome != null) {
            Intrinsics.checkExpressionValueIsNotNull(mergedFinAppConfig, "mergedFinAppConfig");
            FinAppConfig.UIConfig uiConfig2 = mergedFinAppConfig.getUiConfig();
            Intrinsics.checkExpressionValueIsNotNull(uiConfig2, "mergedFinAppConfig.uiConfig");
            uiConfig2.setHideBackHome(this.isHideBackHome.booleanValue());
        }
        return mergedFinAppConfig;
    }

    private FinSpecifiedAppletConfig(Builder builder) {
        this.enableScreenShot = builder.getEnableScreenShot();
        this.enableWatermark = builder.getEnableWatermark();
        this.header = builder.getHeader();
        this.isHideBackHome = builder.getIsHideBackHome();
    }
}
