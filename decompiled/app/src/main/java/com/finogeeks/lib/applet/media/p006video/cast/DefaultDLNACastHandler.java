package com.finogeeks.lib.applet.media.p006video.cast;

import android.content.Context;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastMediaDevice;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastPositionInfo;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastTransportState;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastVideo;
import com.finogeeks.lib.applet.media.p006video.cast.listener.DLNAGetInfoListener;
import com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback;
import com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNASubscriptionListener;
import com.finogeeks.lib.applet.media.p006video.cast.listener.OnCastMediaDeviceRegistryListener;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultDLNACastHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u001e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fH\u0016J\u001e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016J)\u0010\u0019\u001a\u00020\u00062\u001a\u0010\u001a\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u001c0\u001b\"\u0006\u0012\u0002\b\u00030\u001cH\u0016¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u0006H\u0016J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0014H\u0016J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0014H\u0016J\u0010\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0014H\u0016J\b\u0010.\u001a\u00020\u0006H\u0016J\u0010\u0010/\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u00100\u001a\u00020\u0006H\u0016J\u0010\u00101\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u001fH\u0016J\b\u00102\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/DefaultDLNACastHandler;", "Lcom/finogeeks/lib/applet/media/video/cast/DLNACastHandler;", "()V", "tag", "", "bindCastService", "", f.X, "Landroid/content/Context;", "cast", "device", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastMediaDevice;", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastVideo;", "getPositionInfo", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/finogeeks/lib/applet/media/video/cast/listener/DLNAGetInfoListener;", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastPositionInfo;", "getTransportInfo", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastTransportState;", "getVolumeInfo", "", "init", "log", "pause", "play", "registerActionCallbacks", "callbacks", "", "Lcom/finogeeks/lib/applet/media/video/cast/listener/IDLNACastActionCallback;", "([Lcom/finogeeks/lib/applet/media/video/cast/listener/IDLNACastActionCallback;)V", "registerDeviceListener", "Lcom/finogeeks/lib/applet/media/video/cast/listener/OnCastMediaDeviceRegistryListener;", "registerSubscriptionListener", "Lcom/finogeeks/lib/applet/media/video/cast/listener/IDLNASubscriptionListener;", "release", "searchDevice", "maxSeconds", "seekTo", "position", "", "setBrightness", "percent", "setMute", "mute", "", "setVolume", "stop", "unbindCastService", "unregisterActionCallbacks", "unregisterDeviceListener", "unregisterSubscriptionListener", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class DefaultDLNACastHandler implements DLNACastHandler {
    private final String tag = "DefaultDLNACastHandler";

    private final void log() {
        FLog.d$default(this.tag, "This method is invalid , cast library has not been imported or the classpath of the screen cast library has been tampered with", null, 4, null);
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void bindCastService(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void cast(CastMediaDevice device, CastVideo cast) {
        Intrinsics.checkParameterIsNotNull(device, "device");
        Intrinsics.checkParameterIsNotNull(cast, "cast");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void getPositionInfo(CastMediaDevice device, DLNAGetInfoListener<CastPositionInfo> listener) {
        Intrinsics.checkParameterIsNotNull(device, "device");
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void getTransportInfo(CastMediaDevice device, DLNAGetInfoListener<CastTransportState> listener) {
        Intrinsics.checkParameterIsNotNull(device, "device");
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void getVolumeInfo(CastMediaDevice device, DLNAGetInfoListener<Integer> listener) {
        Intrinsics.checkParameterIsNotNull(device, "device");
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void init(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void pause() {
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void play() {
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void registerActionCallbacks(IDLNACastActionCallback<?>... callbacks) {
        Intrinsics.checkParameterIsNotNull(callbacks, "callbacks");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void registerDeviceListener(OnCastMediaDeviceRegistryListener listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void registerSubscriptionListener(IDLNASubscriptionListener listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void release() {
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void searchDevice(int maxSeconds) {
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void seekTo(long position) {
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void setBrightness(int percent) {
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void setMute(boolean mute) {
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void setVolume(int percent) {
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void stop() {
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void unbindCastService(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void unregisterActionCallbacks() {
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void unregisterDeviceListener(OnCastMediaDeviceRegistryListener listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        log();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler
    public void unregisterSubscriptionListener() {
        log();
    }
}
