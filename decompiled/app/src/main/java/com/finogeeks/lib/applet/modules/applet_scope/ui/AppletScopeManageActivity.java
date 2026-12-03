package com.finogeeks.lib.applet.modules.applet_scope.ui;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.applet_scope.config.AppletScopeManagerConfig;
import com.finogeeks.lib.applet.modules.base.b;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import com.finogeeks.lib.applet.sdk.api.IScopeSettingHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletScopeManageActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeManageActivity;", "Lcom/finogeeks/lib/applet/modules/base/SwipeBackBaseActivity;", "()V", "initNavigationBar", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "ScopeAdapter", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletScopeManageActivity extends b {
    public static final String KEY_CONFIG = "config";
    private HashMap _$_findViewCache;

    /* JADX INFO: compiled from: AppletScopeManageActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeManageActivity$ScopeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "applets", "", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "(Ljava/util/List;)V", "getApplets", "()Ljava/util/List;", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class ScopeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private final List<FinApplet> applets;

        /* JADX WARN: Multi-variable type inference failed */
        public ScopeAdapter(List<? extends FinApplet> applets) {
            Intrinsics.checkParameterIsNotNull(applets, "applets");
            this.applets = applets;
        }

        public final List<FinApplet> getApplets() {
            return this.applets;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.applets.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            String string;
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            View view = holder.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
            final Context context = view.getContext();
            final FinApplet finApplet = this.applets.get(position);
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            String id = finApplet.getId();
            Intrinsics.checkExpressionValueIsNotNull(id, "applet.id");
            List<AppletScopeBean> appletScopeList = new AppletScopeManager(context, id).getAppletScopeList(true);
            View view2 = holder.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view2, "holder.itemView");
            ImageLoader.INSTANCE.get(context).load(finApplet.getIcon(), finApplet.toFinAppInfo(), new AppletScopeManageActivity$ScopeAdapter$onBindViewHolder$1(context, view2));
            TextView textView = (TextView) view2.findViewById(R.id.tvName);
            Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvName");
            textView.setText(finApplet.getName());
            TextView textView2 = (TextView) view2.findViewById(R.id.tvScope);
            Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.tvScope");
            if (appletScopeList.isEmpty()) {
                string = context.getString(R.string.fin_applet_applet_scope_unused);
            } else {
                StringBuilder sb = new StringBuilder();
                List listTake = CollectionsKt.take(appletScopeList, 4);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                Iterator it = listTake.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AppletScopeBean) it.next()).getScopeName(context));
                }
                sb.append(CollectionsKt.joinToString$default(arrayList, "、", null, null, 0, null, null, 62, null));
                sb.append(appletScopeList.size() > 4 ? context.getString(R.string.fin_applet_other_count, Integer.valueOf(appletScopeList.size() - 4)) : "");
                string = sb.toString();
            }
            textView2.setText(string);
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeManageActivity$ScopeAdapter$onBindViewHolder$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    String scopeSettingHandlerClass;
                    FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
                    IScopeSettingHandler.Companion companion = IScopeSettingHandler.INSTANCE;
                    if (finAppConfig == null || (scopeSettingHandlerClass = finAppConfig.getScopeSettingHandlerClass()) == null) {
                        scopeSettingHandlerClass = "";
                    }
                    IScopeSettingHandler companion2 = companion.getInstance(scopeSettingHandlerClass);
                    if (companion2 != null && companion2.customizeSettingPageOnAppletInfo(finApplet)) {
                        Context context2 = context;
                        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                        companion2.openCustomizeSettingPage(context2, finApplet);
                    } else {
                        Context context3 = context;
                        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                        String id2 = finApplet.getId();
                        Intrinsics.checkExpressionValueIsNotNull(id2, "applet.id");
                        IntentsKt.a(context3, id2, finApplet.getName());
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkParameterIsNotNull(parent, "parent");
            final View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.fin_applet_item_scope_manage, parent, false);
            return new RecyclerView.ViewHolder(viewInflate) { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeManageActivity$ScopeAdapter$onCreateViewHolder$1
            };
        }
    }

    private final void initNavigationBar() {
        ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(u.a(getString(R.string.fin_applet_scope_manage), null, 1, null));
        if (getIntent().hasExtra("config")) {
            AppletScopeManagerConfig appletScopeManagerConfig = (AppletScopeManagerConfig) CommonKt.getGSon().fromJson(getIntent().getStringExtra("config"), AppletScopeManagerConfig.class);
            Integer backImageRes = appletScopeManagerConfig.getBackImageRes();
            if (backImageRes != null) {
                ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setLeftButtonIcon(Integer.valueOf(backImageRes.intValue()));
            }
            Boolean isCenterTitle = appletScopeManagerConfig.getIsCenterTitle();
            if (isCenterTitle != null) {
                ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).a(u.a(getString(R.string.fin_applet_scope_manage), null, 1, null), isCenterTitle.booleanValue());
            }
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fin_applet_activity_applet_scope_manage);
        ViewCompat.setOnApplyWindowInsetsListener((NavigationBar) _$_findCachedViewById(R.id.navigationBar), new OnApplyWindowInsetsListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeManageActivity.onCreate.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                LinearLayout linearLayout = (LinearLayout) AppletScopeManageActivity.this._$_findCachedViewById(R.id.root);
                Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
                int systemWindowInsetLeft = insets.getSystemWindowInsetLeft();
                LinearLayout root = (LinearLayout) AppletScopeManageActivity.this._$_findCachedViewById(R.id.root);
                Intrinsics.checkExpressionValueIsNotNull(root, "root");
                int paddingTop = root.getPaddingTop();
                int systemWindowInsetRight = insets.getSystemWindowInsetRight();
                LinearLayout root2 = (LinearLayout) AppletScopeManageActivity.this._$_findCachedViewById(R.id.root);
                Intrinsics.checkExpressionValueIsNotNull(root2, "root");
                linearLayout.setPadding(systemWindowInsetLeft, paddingTop, systemWindowInsetRight, root2.getPaddingBottom());
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                v.setPadding(v.getPaddingLeft(), insets.getSystemWindowInsetTop(), v.getPaddingRight(), v.getPaddingBottom());
                RecyclerView recyclerView = (RecyclerView) AppletScopeManageActivity.this._$_findCachedViewById(R.id.recyclerView);
                RecyclerView recyclerView2 = (RecyclerView) AppletScopeManageActivity.this._$_findCachedViewById(R.id.recyclerView);
                Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
                int paddingLeft = recyclerView2.getPaddingLeft();
                RecyclerView recyclerView3 = (RecyclerView) AppletScopeManageActivity.this._$_findCachedViewById(R.id.recyclerView);
                Intrinsics.checkExpressionValueIsNotNull(recyclerView3, "recyclerView");
                int paddingTop2 = recyclerView3.getPaddingTop();
                RecyclerView recyclerView4 = (RecyclerView) AppletScopeManageActivity.this._$_findCachedViewById(R.id.recyclerView);
                Intrinsics.checkExpressionValueIsNotNull(recyclerView4, "recyclerView");
                recyclerView.setPadding(paddingLeft, paddingTop2, recyclerView4.getPaddingRight(), insets.getSystemWindowInsetBottom());
                return insets;
            }
        });
        initNavigationBar();
        List<FinApplet> usedApplets = FinAppClient.INSTANCE.getAppletApiManager().getUsedApplets();
        if (usedApplets.isEmpty()) {
            TextView tvEmpty = (TextView) _$_findCachedViewById(R.id.tvEmpty);
            Intrinsics.checkExpressionValueIsNotNull(tvEmpty, "tvEmpty");
            tvEmpty.setVisibility(0);
            TextView tvEmpty2 = (TextView) _$_findCachedViewById(R.id.tvEmpty);
            Intrinsics.checkExpressionValueIsNotNull(tvEmpty2, "tvEmpty");
            tvEmpty2.setText(u.a(getString(R.string.fin_applet_scope_manage_empty), null, 1, null));
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(new ScopeAdapter(usedApplets));
        ((RecyclerView) _$_findCachedViewById(R.id.recyclerView)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeManageActivity.onCreate.2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkParameterIsNotNull(outRect, "outRect");
                Intrinsics.checkParameterIsNotNull(view, "view");
                Intrinsics.checkParameterIsNotNull(parent, "parent");
                Intrinsics.checkParameterIsNotNull(state, "state");
                outRect.set(0, 0, 0, m.a((Context) AppletScopeManageActivity.this, 1));
            }
        });
    }
}
