package com.finogeeks.lib.applet.media.p006video.cast;

import com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler;
import kotlin.Metadata;

/* JADX INFO: compiled from: AbsFinDLNACastHandlerFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\r\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/AbsFinDLNACastHandlerFactory;", "T", "Lcom/finogeeks/lib/applet/media/video/cast/DLNACastHandler;", "", "()V", "createCastService", "()Lcom/finogeeks/lib/applet/media/video/cast/DLNACastHandler;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class AbsFinDLNACastHandlerFactory<T extends DLNACastHandler> {
    public abstract T createCastService();
}
