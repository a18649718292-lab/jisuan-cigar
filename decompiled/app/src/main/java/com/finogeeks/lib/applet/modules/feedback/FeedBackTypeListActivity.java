package com.finogeeks.lib.applet.modules.feedback;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FeedBackTypeListActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/modules/feedback/FeedBackTypeListActivity;", "Lcom/finogeeks/lib/applet/modules/feedback/FeedBackBaseActivity;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/finogeeks/lib/applet/externallib/multitype/MultiTypeAdapter;", "mAdapter", "Lcom/finogeeks/lib/applet/externallib/multitype/MultiTypeAdapter;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FeedBackTypeListActivity extends FeedBackBaseActivity {
    private static final List<com.finogeeks.lib.applet.modules.feedback.c> g;
    private static final List<com.finogeeks.lib.applet.modules.feedback.c> h;
    private final com.finogeeks.lib.applet.f.b.e e = new com.finogeeks.lib.applet.f.b.e();
    private HashMap f;

    /* JADX INFO: compiled from: FeedBackTypeListActivity.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FeedBackTypeListActivity.kt */
    static final class b extends Lambda implements Function1<com.finogeeks.lib.applet.modules.feedback.c, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2) {
            super(1);
            this.c = str;
            this.d = str2;
        }

        public final void a(com.finogeeks.lib.applet.modules.feedback.c it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            IntentsKt.a(FeedBackTypeListActivity.this, this.c, this.d, it.name());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.feedback.c cVar) {
            a(cVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FeedBackTypeListActivity.kt */
    static final class c implements OnApplyWindowInsetsListener {
        c() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
            LinearLayout linearLayout = (LinearLayout) FeedBackTypeListActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
            int systemWindowInsetLeft = insets.getSystemWindowInsetLeft();
            LinearLayout root = (LinearLayout) FeedBackTypeListActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(root, "root");
            int paddingTop = root.getPaddingTop();
            int systemWindowInsetRight = insets.getSystemWindowInsetRight();
            LinearLayout root2 = (LinearLayout) FeedBackTypeListActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(root2, "root");
            linearLayout.setPadding(systemWindowInsetLeft, paddingTop, systemWindowInsetRight, root2.getPaddingBottom());
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            v.setPadding(v.getPaddingLeft(), insets.getSystemWindowInsetTop(), v.getPaddingRight(), v.getPaddingBottom());
            RecyclerView recyclerView = (RecyclerView) FeedBackTypeListActivity.this._$_findCachedViewById(R.id.rv_question_types);
            RecyclerView rv_question_types = (RecyclerView) FeedBackTypeListActivity.this._$_findCachedViewById(R.id.rv_question_types);
            Intrinsics.checkExpressionValueIsNotNull(rv_question_types, "rv_question_types");
            int paddingLeft = rv_question_types.getPaddingLeft();
            RecyclerView rv_question_types2 = (RecyclerView) FeedBackTypeListActivity.this._$_findCachedViewById(R.id.rv_question_types);
            Intrinsics.checkExpressionValueIsNotNull(rv_question_types2, "rv_question_types");
            int paddingTop2 = rv_question_types2.getPaddingTop();
            RecyclerView rv_question_types3 = (RecyclerView) FeedBackTypeListActivity.this._$_findCachedViewById(R.id.rv_question_types);
            Intrinsics.checkExpressionValueIsNotNull(rv_question_types3, "rv_question_types");
            recyclerView.setPadding(paddingLeft, paddingTop2, rv_question_types3.getPaddingRight(), insets.getSystemWindowInsetBottom());
            return insets;
        }
    }

    static {
        new a(null);
        g = CollectionsKt.listOf((Object[]) new com.finogeeks.lib.applet.modules.feedback.c[]{com.finogeeks.lib.applet.modules.feedback.c.CANT_OPEN_APP, com.finogeeks.lib.applet.modules.feedback.c.APP_FALL_BACK, com.finogeeks.lib.applet.modules.feedback.c.APP_STUCK, com.finogeeks.lib.applet.modules.feedback.c.WB_SCREE, com.finogeeks.lib.applet.modules.feedback.c.CRASH, com.finogeeks.lib.applet.modules.feedback.c.SURFACE_MIS, com.finogeeks.lib.applet.modules.feedback.c.SURFACE_LOAD_SLOW, com.finogeeks.lib.applet.modules.feedback.c.OTHER});
        h = CollectionsKt.listOf((Object[]) new com.finogeeks.lib.applet.modules.feedback.c[]{com.finogeeks.lib.applet.modules.feedback.c.PORNOGRAPHIC, com.finogeeks.lib.applet.modules.feedback.c.ERR_GUIDE, com.finogeeks.lib.applet.modules.feedback.c.HARASS, com.finogeeks.lib.applet.modules.feedback.c.FAKE, com.finogeeks.lib.applet.modules.feedback.c.SMEAR_CAMPAIGN, com.finogeeks.lib.applet.modules.feedback.c.INCONSISTEN_SVR, com.finogeeks.lib.applet.modules.feedback.c.ILLEGAL_CRIME, com.finogeeks.lib.applet.modules.feedback.c.TORT, com.finogeeks.lib.applet.modules.feedback.c.DISINFORMATION, com.finogeeks.lib.applet.modules.feedback.c.COLL_PRI_INFO, com.finogeeks.lib.applet.modules.feedback.c.REPORT_OTHER});
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0078  */
    private final void initView() {
        ViewCompat.setOnApplyWindowInsetsListener((NavigationBar) _$_findCachedViewById(R.id.navigationBar), new c());
        String stringExtra = getIntent().getStringExtra("QUESTION_TYPE");
        if (stringExtra == null) {
            stringExtra = "";
        }
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(QUESTION_TYPE_KEY) ?: \"\"");
        Intent intent = getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        String strG = u.g(IntentsKt.getAppId(intent));
        int iHashCode = stringExtra.hashCode();
        if (iHashCode != -1927701418) {
            if (iHashCode == 332244113 && stringExtra.equals("proSuggestion")) {
                ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(getString(R.string.fin_applet_fdbk_product_suggestions));
            } else {
                ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(getString(R.string.fin_applet_fdbk_complaint_and_report));
            }
        } else if (stringExtra.equals("dysfunction")) {
            ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(getString(R.string.fin_applet_fdbk_abnormal_function));
        } else {
            ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(getString(R.string.fin_applet_fdbk_complaint_and_report));
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_question_types);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.e.a(com.finogeeks.lib.applet.modules.feedback.c.class, new QuestionTypeItemViewBinder(this, new b(strG, stringExtra)));
        this.e.a(Intrinsics.areEqual(stringExtra, "dysfunction") ? g : h);
        recyclerView.setAdapter(this.e);
    }

    @Override // com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity, com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity, com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) this.f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.f.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity, com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fin_applet_activity_feedback_type_list);
        initView();
    }
}
