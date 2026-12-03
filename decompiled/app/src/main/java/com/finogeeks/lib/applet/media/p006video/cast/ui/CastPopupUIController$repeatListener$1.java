package com.finogeeks.lib.applet.media.p006video.cast.ui;

import com.finogeeks.lib.applet.media.p006video.cast.DLNACastLoopStatusInfoHelper;
import com.finogeeks.lib.applet.media.p006video.cast.DLNALoopGetInfoListener;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastMediaDevice;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastPositionInfo;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastTransportState;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.FinTimer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastPopupUIController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/media/video/cast/ui/CastPopupUIController$repeatListener$1", "Lcom/finogeeks/lib/applet/utils/FinTimer$RepeatListener;", "onEnd", "", "timer", "", "onRepeat", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class CastPopupUIController$repeatListener$1 implements FinTimer.a {
    final /* synthetic */ CastPopupUIController this$0;

    CastPopupUIController$repeatListener$1(CastPopupUIController castPopupUIController) {
        this.this$0 = castPopupUIController;
    }

    @Override // com.finogeeks.lib.applet.utils.FinTimer.a
    public void onEnd(int timer) {
        FLog.d$default(this.this$0.getTAG(), "onEnd", null, 4, null);
    }

    @Override // com.finogeeks.lib.applet.utils.FinTimer.a
    public void onRepeat(int timer) {
        if (!CastingBottomBarUIController.INSTANCE.isCasting()) {
            this.this$0.finTimer.a();
            FLog.d$default(this.this$0.getTAG(), "stopTimer 1", null, 4, null);
        }
        CastMediaDevice castMediaDevice = CastPopupUIController.castingDev;
        if (castMediaDevice != null) {
            DLNACastLoopStatusInfoHelper.INSTANCE.getCastStatusInfo(castMediaDevice, new DLNALoopGetInfoListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController$repeatListener$1$onRepeat$$inlined$run$lambda$1
                @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNALoopGetInfoListener
                public void onGetCastPositionInfo(CastPositionInfo info) {
                    Intrinsics.checkParameterIsNotNull(info, "info");
                    this.this$0.this$0.getCastBBarUIController().setDuration(info);
                }

                @Override // com.finogeeks.lib.applet.media.p006video.cast.DLNALoopGetInfoListener
                public void onGetCastTransportState(CastTransportState state) {
                    Intrinsics.checkParameterIsNotNull(state, "state");
                    FLog.d$default(this.this$0.this$0.getTAG(), "IDLNASubscriptionListener   : " + state, null, 4, null);
                    int i = CastPopupUIController.WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
                    if (i == 1) {
                        this.this$0.this$0.playCallBack();
                    } else if (i == 2) {
                        this.this$0.this$0.stopCallBack();
                    } else {
                        if (i != 3) {
                            return;
                        }
                        this.this$0.this$0.pauseCallBack();
                    }
                }
            });
        }
    }
}
