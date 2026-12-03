package com.finogeeks.lib.applet.modules.feedback;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedBackSubmitSuccessActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/modules/feedback/FeedBackSubmitSuccessActivity;", "Lcom/finogeeks/lib/applet/modules/feedback/FeedBackBaseActivity;", "()V", "initView", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FeedBackSubmitSuccessActivity extends FeedBackBaseActivity {
    private HashMap e;

    /* JADX INFO: compiled from: FeedBackSubmitSuccessActivity.kt */
    static final class a implements OnApplyWindowInsetsListener {
        a() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
            LinearLayout linearLayout = (LinearLayout) FeedBackSubmitSuccessActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
            int systemWindowInsetLeft = insets.getSystemWindowInsetLeft();
            LinearLayout root = (LinearLayout) FeedBackSubmitSuccessActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(root, "root");
            int paddingTop = root.getPaddingTop();
            int systemWindowInsetRight = insets.getSystemWindowInsetRight();
            LinearLayout root2 = (LinearLayout) FeedBackSubmitSuccessActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(root2, "root");
            linearLayout.setPadding(systemWindowInsetLeft, paddingTop, systemWindowInsetRight, root2.getPaddingBottom());
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            v.setPadding(v.getPaddingLeft(), insets.getSystemWindowInsetTop(), v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        }
    }

    private final void initView() {
        ViewCompat.setOnApplyWindowInsetsListener((NavigationBar) _$_findCachedViewById(R.id.navigationBar), new a());
        ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(getString(R.string.fin_applet_more_menu_feedback_and_complaint));
        String stringExtra = getIntent().getStringExtra("QUESTION_TYPE");
        if (stringExtra == null) {
            stringExtra = "";
        }
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(QUESTION_TYPE_KEY) ?: \"\"");
        if (Intrinsics.areEqual(stringExtra, "complaint")) {
            TextView tv_submit_success_title = (TextView) _$_findCachedViewById(R.id.tv_submit_success_title);
            Intrinsics.checkExpressionValueIsNotNull(tv_submit_success_title, "tv_submit_success_title");
            tv_submit_success_title.setText(getString(R.string.fin_applet_fdbk_report_complaint_successful));
            TextView tv_submit_success_desc = (TextView) _$_findCachedViewById(R.id.tv_submit_success_desc);
            Intrinsics.checkExpressionValueIsNotNull(tv_submit_success_desc, "tv_submit_success_desc");
            tv_submit_success_desc.setText(getString(R.string.fin_applet_fdbk_report_complaint_successful_detail));
            return;
        }
        TextView tv_submit_success_title2 = (TextView) _$_findCachedViewById(R.id.tv_submit_success_title);
        Intrinsics.checkExpressionValueIsNotNull(tv_submit_success_title2, "tv_submit_success_title");
        tv_submit_success_title2.setText(getString(R.string.fin_applet_fdbk_report_has_been_submitted));
        TextView tv_submit_success_desc2 = (TextView) _$_findCachedViewById(R.id.tv_submit_success_desc);
        Intrinsics.checkExpressionValueIsNotNull(tv_submit_success_desc2, "tv_submit_success_desc");
        tv_submit_success_desc2.setText(getString(R.string.fin_applet_fdbk_report_has_been_submitted_detail));
    }

    @Override // com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity, com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.e;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity, com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new HashMap();
        }
        View view = (View) this.e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.e.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity, com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fin_applet_activity_feedback_submit_success);
        initView();
    }
}
