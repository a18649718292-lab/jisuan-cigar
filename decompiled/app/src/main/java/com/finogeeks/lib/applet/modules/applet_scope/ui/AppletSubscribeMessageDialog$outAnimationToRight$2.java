package com.finogeeks.lib.applet.modules.applet_scope.ui;

import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.finogeeks.lib.applet.utils.f1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AppletSubscribeMessageDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/animation/TranslateAnimation;", "invoke"}, k = 3, mv = {1, 1, 16})
final class AppletSubscribeMessageDialog$outAnimationToRight$2 extends Lambda implements Function0<TranslateAnimation> {
    final /* synthetic */ AppletSubscribeMessageDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppletSubscribeMessageDialog$outAnimationToRight$2(AppletSubscribeMessageDialog appletSubscribeMessageDialog) {
        super(0);
        this.this$0 = appletSubscribeMessageDialog;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final TranslateAnimation invoke() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 0, 0.0f, 0, 0.0f);
        translateAnimation.setInterpolator(this.this$0.getAnimationInterpolator());
        translateAnimation.setDuration(this.this$0.animationDuration);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog$outAnimationToRight$2$$special$$inlined$apply$lambda$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                f1.a().postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog$outAnimationToRight$2$$special$$inlined$apply$lambda$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppletSubscribeMessageDialog$outAnimationToRight$2$$special$$inlined$apply$lambda$1.this.this$0.this$0.isInAnimation = false;
                    }
                }, 100L);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        return translateAnimation;
    }
}
