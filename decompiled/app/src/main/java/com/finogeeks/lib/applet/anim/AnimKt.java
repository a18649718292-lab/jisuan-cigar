package com.finogeeks.lib.applet.anim;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Anim.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0000\u001a\u00020\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"activityTransitionAnim", "Lcom/finogeeks/lib/applet/anim/Anim;", "getActivityTransitionAnim", "()Lcom/finogeeks/lib/applet/anim/Anim;", "setActivityTransitionAnim", "(Lcom/finogeeks/lib/applet/anim/Anim;)V", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class AnimKt {
    private static Anim activityTransitionAnim = SlideFromBottomToTopAnim.INSTANCE;

    public static final Anim getActivityTransitionAnim() {
        return activityTransitionAnim;
    }

    public static final void setActivityTransitionAnim(Anim anim) {
        Intrinsics.checkParameterIsNotNull(anim, "<set-?>");
        activityTransitionAnim = anim;
    }
}
