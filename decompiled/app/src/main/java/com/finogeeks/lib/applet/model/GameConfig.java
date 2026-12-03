package com.finogeeks.lib.applet.model;

import com.finogeeks.lib.applet.config.AppConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: GameConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/model/GameConfig;", "", "()V", "deviceOrientation", "", "getDeviceOrientation", "()Ljava/lang/String;", "showStatusBar", "", "getShowStatusBar", "()Z", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class GameConfig {
    private final String deviceOrientation = AppConfig.PAGE_ORIENTATION_PORTRAIT;
    private final boolean showStatusBar;

    public final String getDeviceOrientation() {
        return this.deviceOrientation;
    }

    public final boolean getShowStatusBar() {
        return this.showStatusBar;
    }
}
