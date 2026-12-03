package com.finogeeks.lib.applet.h.video.live.pip;

import com.finogeeks.lib.applet.interfaces.ILivePlayer;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyLivePlayerCallback.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ILivePlayer.Callback {
    @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
    public void onAudioVolumeNotify(Map<String, ? extends Object> params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
    }

    @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
    public void onEnterPictureInPicture() {
    }

    @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
    public void onFullScreenChange(Map<String, ? extends Object> params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
    }

    @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
    public void onLeavePictureInPicture() {
    }

    @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
    public void onNetStatus(Map<String, ? extends Object> params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
    }

    @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
    public void onObjectFit(Map<String, ? extends Object> params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
    }

    @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
    public void onStateChange(Map<String, ? extends Object> params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
    }
}
