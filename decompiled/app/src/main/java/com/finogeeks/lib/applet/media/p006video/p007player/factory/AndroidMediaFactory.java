package com.finogeeks.lib.applet.media.p006video.p007player.factory;

import com.finogeeks.lib.applet.media.p006video.p007player.media.AndroidMedia;
import com.finogeeks.lib.applet.media.p006video.p007player.media.BaseMedia;
import com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidMediaFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/factory/AndroidMediaFactory;", "Lcom/finogeeks/lib/applet/media/video/player/factory/MediaFactory;", "()V", "createMedia", "Lcom/finogeeks/lib/applet/media/video/player/media/BaseMedia;", "iMediaCallback", "Lcom/finogeeks/lib/applet/media/video/player/media/IMediaCallback;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AndroidMediaFactory extends MediaFactory {
    @Override // com.finogeeks.lib.applet.media.p006video.p007player.factory.MediaFactory
    public BaseMedia createMedia(IMediaCallback iMediaCallback) {
        Intrinsics.checkParameterIsNotNull(iMediaCallback, "iMediaCallback");
        return new AndroidMedia(iMediaCallback);
    }
}
