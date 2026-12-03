package com.finogeeks.lib.applet.modules.feedback;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedBackAppletActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/modules/feedback/FeedBackAppletActivity;", "Lcom/finogeeks/lib/applet/modules/feedback/FeedBackBaseActivity;", "()V", "initView", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FeedBackAppletActivity extends FeedBackBaseActivity {
    private HashMap e;

    /* JADX INFO: compiled from: View.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/finogeeks/lib/applet/modules/ext/ViewKt$clickWithTrigger$1"}, k = 3, mv = {1, 1, 16})
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View b;
        final /* synthetic */ long c;
        final /* synthetic */ FeedBackAppletActivity d;
        final /* synthetic */ String e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.FeedBackAppletActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: View.kt */
        public static final class RunnableC0161a implements Runnable {
            public RunnableC0161a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.b.setClickable(true);
            }
        }

        public a(View view, long j, FeedBackAppletActivity feedBackAppletActivity, String str) {
            this.b = view;
            this.c = j;
            this.d = feedBackAppletActivity;
            this.e = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            this.b.setClickable(false);
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            IntentsKt.c(this.d, this.e, "dysfunction");
            this.b.postDelayed(new RunnableC0161a(), this.c);
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/finogeeks/lib/applet/modules/ext/ViewKt$clickWithTrigger$1"}, k = 3, mv = {1, 1, 16})
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View b;
        final /* synthetic */ long c;
        final /* synthetic */ FeedBackAppletActivity d;
        final /* synthetic */ String e;

        /* JADX INFO: compiled from: View.kt */
        public static final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.b.setClickable(true);
            }
        }

        public b(View view, long j, FeedBackAppletActivity feedBackAppletActivity, String str) {
            this.b = view;
            this.c = j;
            this.d = feedBackAppletActivity;
            this.e = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            this.b.setClickable(false);
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            IntentsKt.a(this.d, this.e, "proSuggestion", (String) null, 4, (Object) null);
            this.b.postDelayed(new a(), this.c);
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/finogeeks/lib/applet/modules/ext/ViewKt$clickWithTrigger$1"}, k = 3, mv = {1, 1, 16})
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View b;
        final /* synthetic */ long c;
        final /* synthetic */ FeedBackAppletActivity d;
        final /* synthetic */ String e;

        /* JADX INFO: compiled from: View.kt */
        public static final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                c.this.b.setClickable(true);
            }
        }

        public c(View view, long j, FeedBackAppletActivity feedBackAppletActivity, String str) {
            this.b = view;
            this.c = j;
            this.d = feedBackAppletActivity;
            this.e = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            this.b.setClickable(false);
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            IntentsKt.c(this.d, this.e, "complaint");
            this.b.postDelayed(new a(), this.c);
        }
    }

    /* JADX INFO: compiled from: FeedBackAppletActivity.kt */
    static final class d implements OnApplyWindowInsetsListener {
        d() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
            LinearLayout linearLayout = (LinearLayout) FeedBackAppletActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
            int systemWindowInsetLeft = insets.getSystemWindowInsetLeft();
            LinearLayout root = (LinearLayout) FeedBackAppletActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(root, "root");
            int paddingTop = root.getPaddingTop();
            int systemWindowInsetRight = insets.getSystemWindowInsetRight();
            LinearLayout root2 = (LinearLayout) FeedBackAppletActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(root2, "root");
            linearLayout.setPadding(systemWindowInsetLeft, paddingTop, systemWindowInsetRight, root2.getPaddingBottom());
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            v.setPadding(v.getPaddingLeft(), insets.getSystemWindowInsetTop(), v.getPaddingRight(), v.getPaddingBottom());
            ScrollView scrollView = (ScrollView) FeedBackAppletActivity.this._$_findCachedViewById(R.id.scrollView);
            ScrollView scrollView2 = (ScrollView) FeedBackAppletActivity.this._$_findCachedViewById(R.id.scrollView);
            Intrinsics.checkExpressionValueIsNotNull(scrollView2, "scrollView");
            int paddingLeft = scrollView2.getPaddingLeft();
            ScrollView scrollView3 = (ScrollView) FeedBackAppletActivity.this._$_findCachedViewById(R.id.scrollView);
            Intrinsics.checkExpressionValueIsNotNull(scrollView3, "scrollView");
            int paddingTop2 = scrollView3.getPaddingTop();
            ScrollView scrollView4 = (ScrollView) FeedBackAppletActivity.this._$_findCachedViewById(R.id.scrollView);
            Intrinsics.checkExpressionValueIsNotNull(scrollView4, "scrollView");
            scrollView.setPadding(paddingLeft, paddingTop2, scrollView4.getPaddingRight(), insets.getSystemWindowInsetBottom());
            return insets;
        }
    }

    private final void initView() {
        ViewCompat.setOnApplyWindowInsetsListener((NavigationBar) _$_findCachedViewById(R.id.navigationBar), new d());
        ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(getString(R.string.fin_applet_more_menu_feedback_and_complaint));
        Intent intent = getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        String strG = u.g(IntentsKt.getAppId(intent));
        LinearLayout ll_function_error = (LinearLayout) _$_findCachedViewById(R.id.ll_function_error);
        Intrinsics.checkExpressionValueIsNotNull(ll_function_error, "ll_function_error");
        ll_function_error.setOnClickListener(new a(ll_function_error, 500L, this, strG));
        LinearLayout ll_suggestion = (LinearLayout) _$_findCachedViewById(R.id.ll_suggestion);
        Intrinsics.checkExpressionValueIsNotNull(ll_suggestion, "ll_suggestion");
        ll_suggestion.setOnClickListener(new b(ll_suggestion, 500L, this, strG));
        LinearLayout ll_report = (LinearLayout) _$_findCachedViewById(R.id.ll_report);
        Intrinsics.checkExpressionValueIsNotNull(ll_report, "ll_report");
        ll_report.setOnClickListener(new c(ll_report, 500L, this, strG));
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
        setContentView(R.layout.fin_applet_activity_feedback_applet);
        initView();
    }
}
