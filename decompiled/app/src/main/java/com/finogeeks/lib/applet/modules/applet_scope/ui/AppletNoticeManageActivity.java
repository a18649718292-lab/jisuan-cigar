package com.finogeeks.lib.applet.modules.applet_scope.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.applet_scope.adapter.AppletNoticeAuthRVAdapter;
import com.finogeeks.lib.applet.modules.applet_scope.callback.AppletNoticeAuthTypeCheckCallback;
import com.finogeeks.lib.applet.modules.base.b;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import com.finogeeks.lib.applet.p012rest.model.TemplateChannelAuthInfo;
import com.finogeeks.lib.applet.p012rest.model.TemplateChannelInfo;
import com.finogeeks.lib.applet.p012rest.model.TemplateInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: AppletNoticeManageActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u0012\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletNoticeManageActivity;", "Lcom/finogeeks/lib/applet/modules/base/SwipeBackBaseActivity;", "()V", "appId", "", "getAppId", "()Ljava/lang/String;", "appId$delegate", "Lkotlin/Lazy;", "initialChannelStatus", "", "", "noticeAdapter", "Lcom/finogeeks/lib/applet/modules/applet_scope/adapter/AppletNoticeAuthRVAdapter;", "noticeAuthTypies", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateChannelAuthInfo;", "template", "Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;", "getTemplate", "()Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;", "template$delegate", "finish", "", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletNoticeManageActivity extends b {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletNoticeManageActivity.class), "appId", "getAppId()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletNoticeManageActivity.class), "template", "getTemplate()Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;"))};
    private HashMap _$_findViewCache;
    private AppletNoticeAuthRVAdapter noticeAdapter;
    private List<TemplateChannelAuthInfo> noticeAuthTypies;
    private final Map<String, Integer> initialChannelStatus = new LinkedHashMap();

    /* JADX INFO: renamed from: appId$delegate, reason: from kotlin metadata */
    private final Lazy appId = LazyKt.lazy(new Function0<String>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletNoticeManageActivity$appId$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Intent intent = this.this$0.getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
            return u.g(IntentsKt.getAppId(intent));
        }
    });

    /* JADX INFO: renamed from: template$delegate, reason: from kotlin metadata */
    private final Lazy template = LazyKt.lazy(new Function0<TemplateInfo>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletNoticeManageActivity$template$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TemplateInfo invoke() {
            return (TemplateInfo) CommonKt.getGSon().fromJson(this.this$0.getIntent().getStringExtra(AppletScopeSettingActivity.EXTRA_TEMPLATE_JSON), TemplateInfo.class);
        }
    });

    private final String getAppId() {
        Lazy lazy = this.appId;
        KProperty kProperty = $$delegatedProperties[0];
        return (String) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TemplateInfo getTemplate() {
        Lazy lazy = this.template;
        KProperty kProperty = $$delegatedProperties[1];
        return (TemplateInfo) lazy.getValue();
    }

    private final void initView() {
        ViewCompat.setOnApplyWindowInsetsListener((NavigationBar) _$_findCachedViewById(R.id.navigationBar), new OnApplyWindowInsetsListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletNoticeManageActivity.initView.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                LinearLayout linearLayout = (LinearLayout) AppletNoticeManageActivity.this._$_findCachedViewById(R.id.root);
                Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
                int systemWindowInsetLeft = insets.getSystemWindowInsetLeft();
                LinearLayout root = (LinearLayout) AppletNoticeManageActivity.this._$_findCachedViewById(R.id.root);
                Intrinsics.checkExpressionValueIsNotNull(root, "root");
                int paddingTop = root.getPaddingTop();
                int systemWindowInsetRight = insets.getSystemWindowInsetRight();
                LinearLayout root2 = (LinearLayout) AppletNoticeManageActivity.this._$_findCachedViewById(R.id.root);
                Intrinsics.checkExpressionValueIsNotNull(root2, "root");
                linearLayout.setPadding(systemWindowInsetLeft, paddingTop, systemWindowInsetRight, root2.getPaddingBottom());
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                v.setPadding(v.getPaddingLeft(), insets.getSystemWindowInsetTop(), v.getPaddingRight(), v.getPaddingBottom());
                RecyclerView recyclerView = (RecyclerView) AppletNoticeManageActivity.this._$_findCachedViewById(R.id.rv);
                RecyclerView rv = (RecyclerView) AppletNoticeManageActivity.this._$_findCachedViewById(R.id.rv);
                Intrinsics.checkExpressionValueIsNotNull(rv, "rv");
                int paddingLeft = rv.getPaddingLeft();
                RecyclerView rv2 = (RecyclerView) AppletNoticeManageActivity.this._$_findCachedViewById(R.id.rv);
                Intrinsics.checkExpressionValueIsNotNull(rv2, "rv");
                int paddingTop2 = rv2.getPaddingTop();
                RecyclerView rv3 = (RecyclerView) AppletNoticeManageActivity.this._$_findCachedViewById(R.id.rv);
                Intrinsics.checkExpressionValueIsNotNull(rv3, "rv");
                recyclerView.setPadding(paddingLeft, paddingTop2, rv3.getPaddingRight(), insets.getSystemWindowInsetBottom());
                return insets;
            }
        });
        ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(getString(R.string.fat_message_notification_manager));
        String title = getTemplate().getTitle();
        if (title == null) {
            title = "";
        }
        TextView tvHint = (TextView) _$_findCachedViewById(R.id.tvHint);
        Intrinsics.checkExpressionValueIsNotNull(tvHint, "tvHint");
        tvHint.setText(getString(R.string.fat_message_x_authorization, new Object[]{title}));
        ArrayList arrayList = new ArrayList();
        for (TemplateChannelInfo templateChannelInfo : getTemplate().getChannels()) {
            this.initialChannelStatus.put(templateChannelInfo.getChannelCode(), Integer.valueOf(templateChannelInfo.getChannelStatus()));
            arrayList.add(new TemplateChannelAuthInfo(getTemplate().getMessageTemplateId(), templateChannelInfo.getChannelName(), templateChannelInfo.getChannelCode(), templateChannelInfo.getChannelStatus() == 1, templateChannelInfo.getUpdateTime()));
        }
        this.noticeAuthTypies = arrayList;
        String appId = getAppId();
        List<TemplateChannelAuthInfo> list = this.noticeAuthTypies;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeAuthTypies");
        }
        this.noticeAdapter = new AppletNoticeAuthRVAdapter(appId, list, new AppletNoticeAuthTypeCheckCallback() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletNoticeManageActivity.initView.2
            @Override // com.finogeeks.lib.applet.modules.applet_scope.callback.AppletNoticeAuthTypeCheckCallback
            public void onCheckChanged(TemplateChannelAuthInfo bean) {
                Intrinsics.checkParameterIsNotNull(bean, "bean");
                int i = bean.isChecked() ? 1 : 2;
                for (TemplateChannelInfo templateChannelInfo2 : AppletNoticeManageActivity.this.getTemplate().getChannels()) {
                    if (Intrinsics.areEqual(templateChannelInfo2.getChannelCode(), bean.getChannelCode())) {
                        templateChannelInfo2.setChannelStatus(i);
                    }
                }
            }
        });
        RecyclerView rv = (RecyclerView) _$_findCachedViewById(R.id.rv);
        Intrinsics.checkExpressionValueIsNotNull(rv, "rv");
        AppletNoticeAuthRVAdapter appletNoticeAuthRVAdapter = this.noticeAdapter;
        if (appletNoticeAuthRVAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeAdapter");
        }
        rv.setAdapter(appletNoticeAuthRVAdapter);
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

    @Override // com.finogeeks.lib.applet.modules.base.b, android.app.Activity
    public void finish() {
        List<TemplateChannelInfo> channels = getTemplate().getChannels();
        if ((channels instanceof Collection) && channels.isEmpty()) {
            setResult(0);
        } else {
            for (TemplateChannelInfo templateChannelInfo : channels) {
                Integer num = this.initialChannelStatus.get(templateChannelInfo.getChannelCode());
                int channelStatus = templateChannelInfo.getChannelStatus();
                if (num == null || num.intValue() != channelStatus) {
                    getTemplate().updateAuthResult();
                    String json = CommonKt.getGSon().toJson(getTemplate());
                    Intent intent = new Intent();
                    intent.putExtra(AppletScopeSettingActivity.EXTRA_TEMPLATE_JSON, json);
                    setResult(-1, intent);
                }
            }
            setResult(0);
        }
        super.finish();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fin_applet_activity_applet_notice_manage);
        initView();
    }
}
