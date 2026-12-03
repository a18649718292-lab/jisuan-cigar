package com.finogeeks.lib.applet.sdk.api;

import com.finogeeks.lib.applet.interfaces.ICamera;
import com.finogeeks.lib.applet.interfaces.ILivePlayer;
import com.finogeeks.lib.applet.interfaces.ILivePusher;
import com.finogeeks.lib.applet.interfaces.INativeView;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: INativeViewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&J\u001a\u0010\u0005\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0004H&J\u001c\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0003H&J \u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00042\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H&J\u0018\u0010\r\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0006H&J\u0018\u0010\u000f\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0006H&J\u0018\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0006H&J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H&¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/INativeViewManager;", "", "getInnerRegisterViews", "", "", "getRegisterView", "Ljava/lang/Class;", "Lcom/finogeeks/lib/applet/interfaces/INativeView;", "type", "getRegisterViews", "registerNativeView", "", "cls", "setCamera", "Lcom/finogeeks/lib/applet/interfaces/ICamera;", "setLivePlayer", "Lcom/finogeeks/lib/applet/interfaces/ILivePlayer;", "setLivePusher", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher;", "unregisterNativeView", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface INativeViewManager {
    Map<String, String> getInnerRegisterViews();

    Class<? extends INativeView> getRegisterView(String type);

    Map<String, Class<? extends INativeView>> getRegisterViews();

    void registerNativeView(String type, Class<? extends INativeView> cls);

    void setCamera(Class<? extends ICamera> cls);

    void setLivePlayer(Class<? extends ILivePlayer> cls);

    void setLivePusher(Class<? extends ILivePusher> cls);

    void unregisterNativeView(String type);
}
