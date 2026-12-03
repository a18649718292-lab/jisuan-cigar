package com.finogeeks.lib.applet.media.p006video.cast.listener;

import com.finogeeks.lib.applet.media.p006video.cast.bean.CastTransportState;
import kotlin.Metadata;

/* JADX INFO: compiled from: DLNAGetInfoListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/listener/IDLNASubscriptionListener;", "", "onSubscriptionTransportStateChanged", "", "state", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastTransportState;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IDLNASubscriptionListener {
    void onSubscriptionTransportStateChanged(CastTransportState state);
}
