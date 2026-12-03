package com.finogeeks.lib.applet.media.p006video.cast;

import com.finogeeks.lib.applet.media.p006video.cast.bean.CastMediaDevice;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastPositionInfo;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastTransportState;
import com.finogeeks.lib.applet.media.p006video.cast.listener.DLNAGetInfoListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DLNACastLoopStatusInfoHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/DLNACastLoopStatusInfoHelper;", "", "()V", "getCastStatusInfo", "", "device", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastMediaDevice;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/finogeeks/lib/applet/media/video/cast/DLNALoopGetInfoListener;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class DLNACastLoopStatusInfoHelper {
    public static final DLNACastLoopStatusInfoHelper INSTANCE = new DLNACastLoopStatusInfoHelper();

    private DLNACastLoopStatusInfoHelper() {
    }

    public final void getCastStatusInfo(CastMediaDevice device, final DLNALoopGetInfoListener listener) {
        Intrinsics.checkParameterIsNotNull(device, "device");
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().getPositionInfo(device, new DLNAGetInfoListener<CastPositionInfo>() { // from class: com.finogeeks.lib.applet.media.video.cast.DLNACastLoopStatusInfoHelper.getCastStatusInfo.1
            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.DLNAGetInfoListener
            public void onGetInfoResult(CastPositionInfo t, String errMsg) {
                if (t != null) {
                    listener.onGetCastPositionInfo(t);
                }
            }
        });
        DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().getTransportInfo(device, new DLNAGetInfoListener<CastTransportState>() { // from class: com.finogeeks.lib.applet.media.video.cast.DLNACastLoopStatusInfoHelper.getCastStatusInfo.2
            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.DLNAGetInfoListener
            public void onGetInfoResult(CastTransportState t, String errMsg) {
                if (t != null) {
                    listener.onGetCastTransportState(t);
                }
            }
        });
    }
}
