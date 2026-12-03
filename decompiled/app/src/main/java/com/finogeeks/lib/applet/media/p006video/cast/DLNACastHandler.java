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
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;

/* JADX INFO: compiled from: DLNACastHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\tH&J\u001e\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u001e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH&J\u001e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00110\fH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J)\u0010\u0015\u001a\u00020\u00032\u001a\u0010\u0016\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00180\u0017\"\u0006\u0012\u0002\b\u00030\u0018H&¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u001bH&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u001dH&J\b\u0010\u001e\u001a\u00020\u0003H&J\u0012\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u0011H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0011H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0011H&J\b\u0010*\u001a\u00020\u0003H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010,\u001a\u00020\u0003H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u001bH&J\b\u0010.\u001a\u00020\u0003H&¨\u0006/"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/DLNACastHandler;", "", "bindCastService", "", f.X, "Landroid/content/Context;", "cast", "device", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastMediaDevice;", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastVideo;", "getPositionInfo", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/finogeeks/lib/applet/media/video/cast/listener/DLNAGetInfoListener;", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastPositionInfo;", "getTransportInfo", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastTransportState;", "getVolumeInfo", "", "init", "pause", "play", "registerActionCallbacks", "callbacks", "", "Lcom/finogeeks/lib/applet/media/video/cast/listener/IDLNACastActionCallback;", "([Lcom/finogeeks/lib/applet/media/video/cast/listener/IDLNACastActionCallback;)V", "registerDeviceListener", "Lcom/finogeeks/lib/applet/media/video/cast/listener/OnCastMediaDeviceRegistryListener;", "registerSubscriptionListener", "Lcom/finogeeks/lib/applet/media/video/cast/listener/IDLNASubscriptionListener;", "release", "searchDevice", "maxSeconds", "seekTo", "position", "", "setBrightness", "percent", "setMute", "mute", "", "setVolume", "stop", "unbindCastService", "unregisterActionCallbacks", "unregisterDeviceListener", "unregisterSubscriptionListener", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface DLNACastHandler {

    /* JADX INFO: compiled from: DLNACastHandler.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class DefaultImpls {
        public static /* synthetic */ void searchDevice$default(DLNACastHandler dLNACastHandler, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchDevice");
            }
            if ((i2 & 1) != 0) {
                i = 60;
            }
            dLNACastHandler.searchDevice(i);
        }
    }

    void bindCastService(Context context);

    void cast(CastMediaDevice device, CastVideo cast);

    void getPositionInfo(CastMediaDevice device, DLNAGetInfoListener<CastPositionInfo> listener);

    void getTransportInfo(CastMediaDevice device, DLNAGetInfoListener<CastTransportState> listener);

    void getVolumeInfo(CastMediaDevice device, DLNAGetInfoListener<Integer> listener);

    void init(Context context);

    void pause();

    void play();

    void registerActionCallbacks(IDLNACastActionCallback<?>... callbacks);

    void registerDeviceListener(OnCastMediaDeviceRegistryListener listener);

    void registerSubscriptionListener(IDLNASubscriptionListener listener);

    void release();

    void searchDevice(int maxSeconds);

    void seekTo(long position);

    void setBrightness(int percent);

    void setMute(boolean mute);

    void setVolume(int percent);

    void stop();

    void unbindCastService(Context context);

    void unregisterActionCallbacks();

    void unregisterDeviceListener(OnCastMediaDeviceRegistryListener listener);

    void unregisterSubscriptionListener();
}
