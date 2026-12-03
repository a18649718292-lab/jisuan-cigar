package com.finogeeks.lib.applet.media.p006video.cast;

import com.finogeeks.lib.applet.media.p006video.cast.bean.CastPositionInfo;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastTransportState;
import kotlin.Metadata;

/* JADX INFO: compiled from: DLNACastLoopStatusInfoHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/DLNALoopGetInfoListener;", "", "onGetCastPositionInfo", "", "info", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastPositionInfo;", "onGetCastTransportState", "state", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastTransportState;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface DLNALoopGetInfoListener {
    void onGetCastPositionInfo(CastPositionInfo info);

    void onGetCastTransportState(CastTransportState state);
}
