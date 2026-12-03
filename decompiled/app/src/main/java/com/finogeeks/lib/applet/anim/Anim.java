package com.finogeeks.lib.applet.anim;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Anim.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0000H&R\u0014\u0010\u0003\u001a\u00020\u00048gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048gX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0001\u000b\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/anim/Anim;", "", "()V", "enterAnim", "", "getEnterAnim", "()I", "exitAnim", "getExitAnim", "reverse", "Lcom/finogeeks/lib/applet/anim/SystemDefaultAnim;", "Lcom/finogeeks/lib/applet/anim/NoneAnim;", "Lcom/finogeeks/lib/applet/anim/SlideFromLeftToRightAnim;", "Lcom/finogeeks/lib/applet/anim/ReverseSlideFromLeftToRightAnim;", "Lcom/finogeeks/lib/applet/anim/SlideFromRightToLeftAnim;", "Lcom/finogeeks/lib/applet/anim/ReverseSlideFromRightToLeftAnim;", "Lcom/finogeeks/lib/applet/anim/SlideFromTopToBottomAnim;", "Lcom/finogeeks/lib/applet/anim/ReverseSlideFromTopToBottomAnim;", "Lcom/finogeeks/lib/applet/anim/SlideFromBottomToTopAnim;", "Lcom/finogeeks/lib/applet/anim/ReverseSlideFromBottomToTopAnim;", "Lcom/finogeeks/lib/applet/anim/FadeInAnim;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class Anim {
    private Anim() {
    }

    public abstract int getEnterAnim();

    public abstract int getExitAnim();

    public abstract Anim reverse();

    public /* synthetic */ Anim(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
