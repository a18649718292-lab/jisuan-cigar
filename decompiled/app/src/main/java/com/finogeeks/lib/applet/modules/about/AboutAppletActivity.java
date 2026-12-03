package com.finogeeks.lib.applet.modules.about;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.RoundedImageView;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.h;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.ext.v;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoaderKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenuHelper;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.PrivacyDoc;
import com.finogeeks.lib.applet.p012rest.model.PrivacySetting;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.IPrivacyHandler;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.huawei.hms.network.embedded.q2;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AboutAppletActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J:\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J8\u0010\u0015\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/modules/about/AboutAppletActivity;", "Lcom/finogeeks/lib/applet/modules/base/SwipeBackBaseActivity;", "()V", "init", "", "appId", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDocLinkClicked", "privacyHandler", "Lcom/finogeeks/lib/applet/sdk/api/IPrivacyHandler;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "docName", "docUrl", "data", "setDefaultPrivacy", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "setPrivacy", Performance.EntryName.APP_INFO, "customDocName", "customDocUrl", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AboutAppletActivity extends com.finogeeks.lib.applet.modules.base.b {
    private HashMap b;

    /* JADX INFO: compiled from: AboutAppletActivity.kt */
    static final class a implements OnApplyWindowInsetsListener {
        a() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
            LinearLayout linearLayout = (LinearLayout) AboutAppletActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
            int systemWindowInsetLeft = insets.getSystemWindowInsetLeft();
            LinearLayout root = (LinearLayout) AboutAppletActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(root, "root");
            int paddingTop = root.getPaddingTop();
            int systemWindowInsetRight = insets.getSystemWindowInsetRight();
            LinearLayout root2 = (LinearLayout) AboutAppletActivity.this._$_findCachedViewById(R.id.root);
            Intrinsics.checkExpressionValueIsNotNull(root2, "root");
            linearLayout.setPadding(systemWindowInsetLeft, paddingTop, systemWindowInsetRight, root2.getPaddingBottom());
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            v.setPadding(v.getPaddingLeft(), insets.getSystemWindowInsetTop(), v.getPaddingRight(), v.getPaddingBottom());
            ScrollView scrollView = (ScrollView) AboutAppletActivity.this._$_findCachedViewById(R.id.scrollView);
            ScrollView scrollView2 = (ScrollView) AboutAppletActivity.this._$_findCachedViewById(R.id.scrollView);
            Intrinsics.checkExpressionValueIsNotNull(scrollView2, "scrollView");
            int paddingLeft = scrollView2.getPaddingLeft();
            ScrollView scrollView3 = (ScrollView) AboutAppletActivity.this._$_findCachedViewById(R.id.scrollView);
            Intrinsics.checkExpressionValueIsNotNull(scrollView3, "scrollView");
            int paddingTop2 = scrollView3.getPaddingTop();
            ScrollView scrollView4 = (ScrollView) AboutAppletActivity.this._$_findCachedViewById(R.id.scrollView);
            Intrinsics.checkExpressionValueIsNotNull(scrollView4, "scrollView");
            scrollView.setPadding(paddingLeft, paddingTop2, scrollView4.getPaddingRight(), insets.getSystemWindowInsetBottom());
            return insets;
        }
    }

    /* JADX INFO: compiled from: AboutAppletActivity.kt */
    public static final class b implements IPrivacyHandler.GetPrivacyInfoCallback {
        final /* synthetic */ FinAppHomeActivity b;
        final /* synthetic */ FinAppInfo c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ IPrivacyHandler f;

        b(FinAppHomeActivity finAppHomeActivity, FinAppInfo finAppInfo, String str, String str2, IPrivacyHandler iPrivacyHandler) {
            this.b = finAppHomeActivity;
            this.c = finAppInfo;
            this.d = str;
            this.e = str2;
            this.f = iPrivacyHandler;
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IPrivacyHandler.GetPrivacyInfoCallback
        public void onSuccess(IPrivacyHandler.PrivacyInfo privacyInfo) {
            Intrinsics.checkParameterIsNotNull(privacyInfo, "privacyInfo");
            AboutAppletActivity.this.a(this.b, this.c, u.a(privacyInfo.getDocName(), u.g(this.d)), u.a(privacyInfo.getDocUrl(), u.g(this.e)), this.f);
        }
    }

    /* JADX INFO: compiled from: AboutAppletActivity.kt */
    public static final class c extends ClickableSpan {
        final /* synthetic */ FinAppHomeActivity c;

        c(FinAppHomeActivity finAppHomeActivity) {
            this.c = finAppHomeActivity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkParameterIsNotNull(widget, "widget");
            FinAppHomeActivity finAppHomeActivity = this.c;
            if (finAppHomeActivity != null) {
                MoreMenuHelper.goToFeedbackPage$finapplet_release$default(MoreMenuHelper.INSTANCE, finAppHomeActivity.a(), null, 2, null);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkParameterIsNotNull(ds, "ds");
            ds.setColor(ContextCompat.getColor(AboutAppletActivity.this, R.color.color_4285f4));
        }
    }

    /* JADX INFO: compiled from: AboutAppletActivity.kt */
    public static final class d extends ClickableSpan {
        final /* synthetic */ FinAppHomeActivity c;

        d(FinAppHomeActivity finAppHomeActivity) {
            this.c = finAppHomeActivity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkParameterIsNotNull(widget, "widget");
            FinAppHomeActivity finAppHomeActivity = this.c;
            if (finAppHomeActivity != null) {
                MoreMenuHelper.goToFeedbackPage$finapplet_release$default(MoreMenuHelper.INSTANCE, finAppHomeActivity.a(), null, 2, null);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkParameterIsNotNull(ds, "ds");
            ds.setColor(ContextCompat.getColor(AboutAppletActivity.this, R.color.color_4285f4));
        }
    }

    /* JADX INFO: compiled from: AboutAppletActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/finogeeks/lib/applet/modules/about/AboutAppletActivity$setPrivacy$1", "Landroid/text/style/ClickableSpan;", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class e extends ClickableSpan {
        final /* synthetic */ FinAppInfo c;
        final /* synthetic */ IPrivacyHandler d;

        /* JADX INFO: compiled from: RestUtil.kt */
        public static final class a implements com.finogeeks.lib.applet.f.e.d<ApiResponse<PrivacyDoc>> {
            public a(e eVar) {
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<PrivacyDoc>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                AboutAppletActivity aboutAppletActivity = AboutAppletActivity.this;
                String string = aboutAppletActivity.getString(R.string.fin_applet_no_privacy_info_exists);
                Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_a…t_no_privacy_info_exists)");
                v.b(aboutAppletActivity, string);
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<PrivacyDoc>> call, l<ApiResponse<PrivacyDoc>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (!response.d()) {
                    FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                    ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                    String errorMsg = apiErrorConvert.getErrorMsg();
                    if (StringsKt.isBlank(errorMsg)) {
                        errorMsg = apiErrorConvert.getBodyError();
                    }
                    new Throwable(errorMsg);
                    AboutAppletActivity aboutAppletActivity = AboutAppletActivity.this;
                    String string = aboutAppletActivity.getString(R.string.fin_applet_no_privacy_info_exists);
                    Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_a…t_no_privacy_info_exists)");
                    v.b(aboutAppletActivity, string);
                    return;
                }
                ApiResponse<PrivacyDoc> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.PrivacyDoc>");
                }
                e eVar = e.this;
                AboutAppletActivity aboutAppletActivity2 = AboutAppletActivity.this;
                IPrivacyHandler iPrivacyHandler = eVar.d;
                FinAppInfo finAppInfo = eVar.c;
                String str = e.this.c.getAppTitle() + AboutAppletActivity.this.getString(R.string.fin_applet_privacy_protect_guide);
                PrivacyDoc data = apiResponseA.getData();
                aboutAppletActivity2.a(iPrivacyHandler, finAppInfo, str, "", data != null ? data.getHtmlStr() : null);
            }
        }

        e(FinAppInfo finAppInfo, IPrivacyHandler iPrivacyHandler) {
            this.c = finAppInfo;
            this.d = iPrivacyHandler;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkParameterIsNotNull(widget, "widget");
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(this.c.getFinStoreConfig());
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(appInfo.finStoreConfig)");
            String appId = this.c.getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "appInfo.appId");
            AppletApi.a.b(appletApiA, json, appId, 0L, null, null, 28, null).a(new a(this));
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkParameterIsNotNull(ds, "ds");
            ds.setColor(ContextCompat.getColor(AboutAppletActivity.this, R.color.color_4285f4));
        }
    }

    /* JADX INFO: compiled from: AboutAppletActivity.kt */
    public static final class f extends ClickableSpan {
        final /* synthetic */ IPrivacyHandler c;
        final /* synthetic */ FinAppInfo d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        f(IPrivacyHandler iPrivacyHandler, FinAppInfo finAppInfo, String str, String str2) {
            this.c = iPrivacyHandler;
            this.d = finAppInfo;
            this.e = str;
            this.f = str2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkParameterIsNotNull(widget, "widget");
            AboutAppletActivity.a(AboutAppletActivity.this, this.c, this.d, this.e, this.f, null, 16, null);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkParameterIsNotNull(ds, "ds");
            ds.setColor(ContextCompat.getColor(AboutAppletActivity.this, R.color.color_4285f4));
        }
    }

    /* JADX INFO: compiled from: AboutAppletActivity.kt */
    public static final class g extends ClickableSpan {
        final /* synthetic */ FinAppHomeActivity c;

        g(FinAppHomeActivity finAppHomeActivity) {
            this.c = finAppHomeActivity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkParameterIsNotNull(widget, "widget");
            FinAppHomeActivity finAppHomeActivity = this.c;
            if (finAppHomeActivity != null) {
                MoreMenuHelper.goToFeedbackPage$finapplet_release$default(MoreMenuHelper.INSTANCE, finAppHomeActivity.a(), null, 2, null);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkParameterIsNotNull(ds, "ds");
            ds.setColor(ContextCompat.getColor(AboutAppletActivity.this, R.color.color_4285f4));
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.b;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i) {
        if (this.b == null) {
            this.b = new HashMap();
        }
        View view = (View) this.b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.b.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fin_applet_activity_about_applet);
        LinearLayout root = (LinearLayout) _$_findCachedViewById(R.id.root);
        Intrinsics.checkExpressionValueIsNotNull(root, "root");
        configFloatWindow(root);
        Intent intent = getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        a(u.g(IntentsKt.getAppId(intent)));
    }

    private final void a(String str) {
        FinAppInfo finAppInfo;
        ViewCompat.setOnApplyWindowInsetsListener((NavigationBar) _$_findCachedViewById(R.id.navigationBar), new a());
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext(str);
        if (finContext == null || (finAppInfo = finContext.getFinAppInfo()) == null) {
            return;
        }
        Activity appletActivity = FinAppEnv.INSTANCE.getAppletActivity(str);
        if (!(appletActivity instanceof FinAppHomeActivity)) {
            appletActivity = null;
        }
        FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) appletActivity;
        ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(getString(R.string.fin_applet_about));
        try {
            RoundedImageView ivIcon = (RoundedImageView) _$_findCachedViewById(R.id.ivIcon);
            Intrinsics.checkExpressionValueIsNotNull(ivIcon, "ivIcon");
            ImageLoaderKt.loadImage(this, ivIcon, finAppInfo.getAppAvatar());
            TextView tvTag = (TextView) _$_findCachedViewById(R.id.tvTag);
            Intrinsics.checkExpressionValueIsNotNull(tvTag, "tvTag");
            tvTag.setText(u.a(getString(R.string.fin_applet_applet_tag), null, 1, null));
            TextView tvTitle = (TextView) _$_findCachedViewById(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(u.g(finAppInfo.getAppTitle()));
            LinearLayout llAccountSubject = (LinearLayout) _$_findCachedViewById(R.id.llAccountSubject);
            Intrinsics.checkExpressionValueIsNotNull(llAccountSubject, "llAccountSubject");
            String groupName = finAppInfo.getGroupName();
            llAccountSubject.setVisibility((groupName == null || groupName.length() == 0) ? 8 : 0);
            TextView tvAccountSubject = (TextView) _$_findCachedViewById(R.id.tvAccountSubject);
            Intrinsics.checkExpressionValueIsNotNull(tvAccountSubject, "tvAccountSubject");
            tvAccountSubject.setText(finAppInfo.getGroupName());
            LinearLayout llDesc = (LinearLayout) _$_findCachedViewById(R.id.llDesc);
            Intrinsics.checkExpressionValueIsNotNull(llDesc, "llDesc");
            String appDescription = finAppInfo.getAppDescription();
            llDesc.setVisibility((appDescription == null || appDescription.length() == 0) ? 8 : 0);
            TextView tvDescription = (TextView) _$_findCachedViewById(R.id.tvDescription);
            Intrinsics.checkExpressionValueIsNotNull(tvDescription, "tvDescription");
            tvDescription.setText(finAppInfo.getAppDescription());
            TextView tvVersion = (TextView) _$_findCachedViewById(R.id.tvVersion);
            Intrinsics.checkExpressionValueIsNotNull(tvVersion, "tvVersion");
            tvVersion.setText(finAppInfo.getAppVersion());
            TextView tvVersionDescription = (TextView) _$_findCachedViewById(R.id.tvVersionDescription);
            Intrinsics.checkExpressionValueIsNotNull(tvVersionDescription, "tvVersionDescription");
            tvVersionDescription.setText(finAppInfo.getAppVersionDescription());
            List<String> appTag = finAppInfo.getAppTag();
            String strJoinToString$default = appTag != null ? CollectionsKt.joinToString$default(appTag, "、", null, null, 0, null, null, 62, null) : null;
            LinearLayout llTag = (LinearLayout) _$_findCachedViewById(R.id.llTag);
            Intrinsics.checkExpressionValueIsNotNull(llTag, "llTag");
            llTag.setVisibility((strJoinToString$default == null || strJoinToString$default.length() == 0) ? 8 : 0);
            TextView tvAppTag = (TextView) _$_findCachedViewById(R.id.tvAppTag);
            Intrinsics.checkExpressionValueIsNotNull(tvAppTag, "tvAppTag");
            tvAppTag.setText(strJoinToString$default);
            int privacySettingType = finAppInfo.getPrivacySettingType();
            if (privacySettingType == 1) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String string = getString(R.string.fin_applet_complaint_link);
                Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_applet_complaint_link)");
                String strA = u.a(getString(R.string.fin_applet_privacy_statement_content_unset, new Object[]{string}), null, 1, null);
                spannableStringBuilder.append((CharSequence) strA);
                spannableStringBuilder.setSpan(new c(finAppHomeActivity), StringsKt.lastIndexOf$default((CharSequence) strA, string, 0, false, 6, (Object) null), StringsKt.lastIndexOf$default((CharSequence) strA, string, 0, false, 6, (Object) null) + string.length(), 33);
                TextView tvPrivacyStatement = (TextView) _$_findCachedViewById(R.id.tvPrivacyStatement);
                Intrinsics.checkExpressionValueIsNotNull(tvPrivacyStatement, "tvPrivacyStatement");
                tvPrivacyStatement.setMovementMethod(LinkMovementMethod.getInstance());
                TextView tvPrivacyStatement2 = (TextView) _$_findCachedViewById(R.id.tvPrivacyStatement);
                Intrinsics.checkExpressionValueIsNotNull(tvPrivacyStatement2, "tvPrivacyStatement");
                tvPrivacyStatement2.setText(spannableStringBuilder);
            } else if (privacySettingType != 2) {
                if (finAppInfo.isOfflineApplet()) {
                    TextView tvPrivacyStatementTitle = (TextView) _$_findCachedViewById(R.id.tvPrivacyStatementTitle);
                    Intrinsics.checkExpressionValueIsNotNull(tvPrivacyStatementTitle, "tvPrivacyStatementTitle");
                    tvPrivacyStatementTitle.setVisibility(8);
                    TextView tvPrivacyStatement3 = (TextView) _$_findCachedViewById(R.id.tvPrivacyStatement);
                    Intrinsics.checkExpressionValueIsNotNull(tvPrivacyStatement3, "tvPrivacyStatement");
                    tvPrivacyStatement3.setVisibility(8);
                } else {
                    a(finAppHomeActivity);
                }
            } else {
                StoreManager.a aVar = StoreManager.n;
                Application application = getApplication();
                Intrinsics.checkExpressionValueIsNotNull(application, "application");
                PrivacySetting privacySettingE = StoreManager.a.a(aVar, application, false, 2, null).c().e(str);
                String customDocName = privacySettingE != null ? privacySettingE.getCustomDocName() : null;
                String customDocUrl = privacySettingE != null ? privacySettingE.getCustomDocUrl() : null;
                IPrivacyHandler companion = IPrivacyHandler.INSTANCE.getInstance(FinAppEnv.INSTANCE.getFinAppConfig().getPrivacyHandlerClass());
                if (companion == null) {
                    a(finAppHomeActivity, finAppInfo, customDocName, customDocUrl, (IPrivacyHandler) null);
                } else {
                    companion.getPrivacyInfo(this, finAppInfo, new b(finAppHomeActivity, finAppInfo, customDocName, customDocUrl, companion));
                }
            }
            TextView tvServiceStatementContent = (TextView) _$_findCachedViewById(R.id.tvServiceStatementContent);
            Intrinsics.checkExpressionValueIsNotNull(tvServiceStatementContent, "tvServiceStatementContent");
            tvServiceStatementContent.setText(u.a(getString(R.string.fin_applet_service_statement_content), null, 1, null));
        } catch (Exception unused) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinAppHomeActivity finAppHomeActivity, FinAppInfo finAppInfo, String str, String str2, IPrivacyHandler iPrivacyHandler) {
        String str3;
        String str4;
        boolean z = (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? false : true;
        String string = getString(R.string.fin_applet_privacy_protect_guide_title, new Object[]{finAppInfo.getAppTitle()});
        Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_a…_title, appInfo.appTitle)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            str3 = string + getString(R.string.fin_applet_and) + (char) 12298 + str + (char) 12299;
        } else {
            str3 = string;
        }
        String string2 = getString(R.string.fin_applet_complaint);
        Intrinsics.checkExpressionValueIsNotNull(string2, "getString(R.string.fin_applet_complaint)");
        String string3 = getString(R.string.fin_applet_privacy_statement_content, new Object[]{str3, string2});
        Intrinsics.checkExpressionValueIsNotNull(string3, "getString(\n            R…  compliantLink\n        )");
        spannableStringBuilder.append((CharSequence) string3);
        spannableStringBuilder.setSpan(new e(finAppInfo, iPrivacyHandler), StringsKt.indexOf$default((CharSequence) string3, string, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) string3, string, 0, false, 6, (Object) null) + string.length(), 33);
        if (z) {
            str4 = string3;
            spannableStringBuilder.setSpan(new f(iPrivacyHandler, finAppInfo, str, str2), StringsKt.indexOf$default((CharSequence) str4, "《" + str + (char) 12299, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) str4, "《" + str + (char) 12299, 0, false, 6, (Object) null) + ("《" + str + (char) 12299).length(), 33);
        } else {
            str4 = string3;
        }
        FinAppConfig.UIConfig uiConfig = FinAppEnv.INSTANCE.getFinAppConfig().getUiConfig();
        if (uiConfig == null || h.a(Boolean.valueOf(uiConfig.isHideFeedbackAndComplaints()))) {
            String str5 = str4;
            spannableStringBuilder.setSpan(new g(finAppHomeActivity), StringsKt.indexOf$default((CharSequence) str5, string2, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) str5, string2, 0, false, 6, (Object) null) + string2.length(), 33);
        }
        TextView tvPrivacyStatement = (TextView) _$_findCachedViewById(R.id.tvPrivacyStatement);
        Intrinsics.checkExpressionValueIsNotNull(tvPrivacyStatement, "tvPrivacyStatement");
        tvPrivacyStatement.setMovementMethod(LinkMovementMethod.getInstance());
        TextView tvPrivacyStatement2 = (TextView) _$_findCachedViewById(R.id.tvPrivacyStatement);
        Intrinsics.checkExpressionValueIsNotNull(tvPrivacyStatement2, "tvPrivacyStatement");
        tvPrivacyStatement2.setText(spannableStringBuilder);
    }

    private final void a(FinAppHomeActivity finAppHomeActivity) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String string = getString(R.string.fin_applet_complaint);
        Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_applet_complaint)");
        String string2 = getString(R.string.fat_about_privacy_default_tips);
        Intrinsics.checkExpressionValueIsNotNull(string2, "getString(R.string.fat_about_privacy_default_tips)");
        spannableStringBuilder.append((CharSequence) string2);
        FinAppConfig.UIConfig uiConfig = FinAppEnv.INSTANCE.getFinAppConfig().getUiConfig();
        if (uiConfig == null || h.a(Boolean.valueOf(uiConfig.isHideFeedbackAndComplaints()))) {
            spannableStringBuilder.setSpan(new d(finAppHomeActivity), StringsKt.indexOf$default((CharSequence) string2, string, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) string2, string, 0, false, 6, (Object) null) + string.length(), 33);
        }
        TextView tvPrivacyStatement = (TextView) _$_findCachedViewById(R.id.tvPrivacyStatement);
        Intrinsics.checkExpressionValueIsNotNull(tvPrivacyStatement, "tvPrivacyStatement");
        tvPrivacyStatement.setMovementMethod(LinkMovementMethod.getInstance());
        TextView tvPrivacyStatement2 = (TextView) _$_findCachedViewById(R.id.tvPrivacyStatement);
        Intrinsics.checkExpressionValueIsNotNull(tvPrivacyStatement2, "tvPrivacyStatement");
        tvPrivacyStatement2.setText(spannableStringBuilder);
    }

    static /* synthetic */ void a(AboutAppletActivity aboutAppletActivity, IPrivacyHandler iPrivacyHandler, FinAppInfo finAppInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 16) != 0) {
            str3 = null;
        }
        aboutAppletActivity.a(iPrivacyHandler, finAppInfo, str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(IPrivacyHandler iPrivacyHandler, FinAppInfo finAppInfo, String str, String str2, String str3) {
        if (!Intrinsics.areEqual((Object) (iPrivacyHandler != null ? Boolean.valueOf(iPrivacyHandler.onDocLinkClicked(this, finAppInfo, str, str2)) : null), (Object) true)) {
            String appId = finAppInfo.getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
            IntentsKt.a(this, appId, finAppInfo.isDisableTbs(), u.g(str2), (80 & 8) != 0 ? null : str, (80 & 16) != 0 ? "default" : null, (80 & 32) != 0 ? null : str3, (80 & 64) != 0 ? "default" : "privacy");
        }
    }
}
