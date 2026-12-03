package com.finogeeks.lib.applet.modules.ext;

import android.view.MotionEvent;
import com.huawei.hms.network.embedded.g4;

/* JADX INFO: compiled from: MotionEvent.kt */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final String a(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return "ACTION(NULL)";
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            return "ACTION_DOWN";
        }
        if (action == 1) {
            return "ACTION_UP";
        }
        if (action == 2) {
            return "ACTION_MOVE";
        }
        if (action == 3) {
            return "ACTION_CANCEL";
        }
        return "ACTION(action=" + motionEvent.getAction() + g4.l;
    }
}
