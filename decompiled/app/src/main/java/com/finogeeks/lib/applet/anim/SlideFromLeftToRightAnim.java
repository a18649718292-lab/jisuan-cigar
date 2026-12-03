package com.finogeeks.lib.applet.anim;

import com.finogeeks.lib.applet.R;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: Anim.kt */
/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0001H\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/anim/SlideFromLeftToRightAnim;", "Lcom/finogeeks/lib/applet/anim/Anim;", "()V", "enterAnim", "", "getEnterAnim", "()I", "exitAnim", "getExitAnim", "reverse", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class SlideFromLeftToRightAnim extends Anim {
    public static final SlideFromLeftToRightAnim INSTANCE = new SlideFromLeftToRightAnim();

    private SlideFromLeftToRightAnim() {
        super(null);
    }

    @Override // com.finogeeks.lib.applet.anim.Anim
    public int getEnterAnim() {
        return R.anim.slide_in_left;
    }

    @Override // com.finogeeks.lib.applet.anim.Anim
    public int getExitAnim() {
        return R.anim.slide_out_right;
    }

    @Override // com.finogeeks.lib.applet.anim.Anim
    public Anim reverse() {
        return ReverseSlideFromLeftToRightAnim.INSTANCE;
    }
}
