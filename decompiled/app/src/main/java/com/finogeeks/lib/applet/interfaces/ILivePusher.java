package com.finogeeks.lib.applet.interfaces;

import android.content.Context;
import android.view.View;
import com.finogeeks.lib.applet.model.LivePusherParams;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.umeng.analytics.pro.f;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ILivePusher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bf\u0018\u0000 !2\u00020\u0001:\u0003 !\"J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H&J(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H&J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0003H&J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0003H&J*\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0003H&¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/ILivePusher;", "", "getBooleanValue", "", "key", "", "getLivePusherParams", "Lcom/finogeeks/lib/applet/model/LivePusherParams;", "getShowNativeViewParams", "Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;", "getState", "", "onCreateEventHandler", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher$EventHandler;", f.X, "Landroid/content/Context;", "nativeViewId", "view", "Landroid/view/View;", "onCreateLivePusher", "params", "nativeViewParams", "callback", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher$Callback;", "onDestroyLivePusher", "", "onPagePause", "isByNavigate", "onPageResume", "onUpdateLivePusher", "setBooleanValue", "value", "Callback", "Companion", "EventHandler", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface ILivePusher {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int ERROR = 36;
    public static final int ERROR_STOP = 35;
    public static final int INIT = 31;
    public static final int PAUSE = 33;
    public static final String PERMISSION_COMPLETE_KEY = "onPusherPermissionComplete";
    public static final int PUSH = 32;
    public static final int PUSHING = 37;
    public static final int STOP = 34;

    /* JADX INFO: compiled from: ILivePusher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u001c\u0010\b\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&J\b\u0010\t\u001a\u00020\u0003H&J\u001c\u0010\n\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&J\u001c\u0010\u000b\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&J\u001c\u0010\f\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/ILivePusher$Callback;", "", "onAudioVolumeNotify", "", "params", "", "", "onBgmComplete", "onBgmProgress", "onBgmStart", "onError", "onNetStatus", "onStateChange", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface Callback {
        void onAudioVolumeNotify(Map<String, ? extends Object> params);

        void onBgmComplete();

        void onBgmProgress(Map<String, ? extends Object> params);

        void onBgmStart();

        void onError(Map<String, ? extends Object> params);

        void onNetStatus(Map<String, ? extends Object> params);

        void onStateChange(Map<String, ? extends Object> params);
    }

    /* JADX INFO: compiled from: ILivePusher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/ILivePusher$Companion;", "", "()V", "ERROR", "", "ERROR_STOP", "INIT", "PAUSE", "PERMISSION_COMPLETE_KEY", "", "PUSH", "PUSHING", "STOP", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int ERROR = 36;
        public static final int ERROR_STOP = 35;
        public static final int INIT = 31;
        public static final int PAUSE = 33;
        public static final String PERMISSION_COMPLETE_KEY = "onPusherPermissionComplete";
        public static final int PUSH = 32;
        public static final int PUSHING = 37;
        public static final int STOP = 34;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ILivePusher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\t\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\n\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u000b\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\f\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\r\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u000e\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u000f\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u0010\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u0011\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u0012\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u0014\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u0015\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u0016\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/ILivePusher$EventHandler;", "", "livePusherPause", "", "data", "", "", "callback", "Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;", "livePusherPauseBGM", "livePusherPlayBGM", "livePusherResume", "livePusherResumeBGM", "livePusherSetBGMVolume", "livePusherSetMICVolume", "livePusherSnapshot", "livePusherStart", "livePusherStartPreview", "livePusherStop", "livePusherStopBGM", "livePusherStopPreview", "livePusherSwitchCamera", "livePusherToggleTorch", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface EventHandler {
        void livePusherPause(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherPauseBGM(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherPlayBGM(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherResume(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherResumeBGM(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherSetBGMVolume(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherSetMICVolume(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherSnapshot(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherStart(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherStartPreview(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherStop(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherStopBGM(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherStopPreview(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherSwitchCamera(Map<String, ? extends Object> data, INativeView.ICallback callback);

        void livePusherToggleTorch(Map<String, ? extends Object> data, INativeView.ICallback callback);
    }

    boolean getBooleanValue(String key);

    LivePusherParams getLivePusherParams();

    ShowNativeViewParams getShowNativeViewParams();

    int getState();

    EventHandler onCreateEventHandler(Context context, String nativeViewId, View view);

    View onCreateLivePusher(Context context, LivePusherParams params, ShowNativeViewParams nativeViewParams, Callback callback);

    void onDestroyLivePusher(Context context, String nativeViewId, View view);

    void onPagePause(boolean isByNavigate);

    void onPageResume(boolean isByNavigate);

    void onUpdateLivePusher(Context context, LivePusherParams params, ShowNativeViewParams nativeViewParams, View view);

    void setBooleanValue(String key, boolean value);
}
