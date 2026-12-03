package com.wsjsq_rn_app;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.app.AppCompatActivity;
import com.umeng.commonsdk.UMConfigure;
import com.wsjsq_rn_app.privacysupport.Privacy;
import com.wsjsq_rn_app.privacysupport.PrivacyCallback;

/* JADX INFO: loaded from: classes2.dex */
public class MainActivity extends AppCompatActivity {
    protected View view;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!isTaskRoot()) {
            Intent intent = getIntent();
            String action = intent.getAction();
            if (intent.hasCategory("android.intent.category.LAUNCHER") && action != null && action.equals("android.intent.action.MAIN")) {
                finish();
                return;
            }
        }
        setContentView(R.layout.activity_main);
        View viewFindViewById = findViewById(R.id.iv);
        this.view = viewFindViewById;
        viewFindViewById.setAlpha(0.0f);
        this.view.setBackgroundColor(-1);
        startAnim();
    }

    public void startAnim() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.3f, 0.8f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.wsjsq_rn_app.MainActivity.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                MainActivity.this.view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        valueAnimatorOfFloat.setInterpolator(new Interpolator() { // from class: com.wsjsq_rn_app.MainActivity.2
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f;
            }
        });
        valueAnimatorOfFloat.setDuration(3000L);
        valueAnimatorOfFloat.setRepeatCount(0);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.wsjsq_rn_app.MainActivity.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                new Privacy(MainActivity.this).check(new PrivacyCallback() { // from class: com.wsjsq_rn_app.MainActivity.3.1
                    @Override // com.wsjsq_rn_app.privacysupport.PrivacyCallback
                    public void onAgree() {
                        MainActivity.this.launchAppletHome();
                        UMConfigure.init(MainActivity.this.getApplicationContext(), "61cdc153e014255fcbd15abc", "Android", 1, "");
                        MainActivity.this.finish();
                    }
                });
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchAppletHome() {
        MopApplication mopApplication = (MopApplication) getApplicationContext();
        mopApplication.loadFinApplet(this);
        mopApplication.initWxSdk();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent != null && "android.intent.action.MAIN".equals(intent.getAction())) {
            intent.hasCategory("android.intent.category.LAUNCHER");
        }
    }
}
