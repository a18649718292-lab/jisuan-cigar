package com.finogeeks.lib.applet.modules.store;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppManager;
import com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.RoundedImageView;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.g4;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: FinAppletTypeInfoActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010#¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/modules/store/FinAppletTypeInfoActivity;", "Lcom/finogeeks/lib/applet/modules/base/SwipeBackBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "type", "getAppletType", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;", "uiConfig", "initErrorView", "(Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;)V", "Landroid/content/Intent;", "intent", "initIntent", "(Landroid/content/Intent;)V", "avatar", "loadAvatar", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "showAppletInfo", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "", "errCode", ProtocolActivity.EXTRA_TITLE, "message", "showError", "(ILjava/lang/String;Ljava/lang/String;)V", "startApplet", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletTypeInfoActivity extends com.finogeeks.lib.applet.modules.base.b {
    private FinAppInfo b;
    private HashMap c;

    /* JADX INFO: compiled from: FinAppletTypeInfoActivity.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FinAppletTypeInfoActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"load", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ Ref.IntRef d;

        /* JADX INFO: compiled from: FinAppletTypeInfoActivity.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/modules/store/FinAppletTypeInfoActivity$loadAvatar$1$1", "Lcom/finogeeks/lib/applet/modules/imageloader/BitmapCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Landroid/graphics/Bitmap;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a implements BitmapCallback {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.FinAppletTypeInfoActivity$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FinAppletTypeInfoActivity.kt */
            static final class RunnableC0182a implements Runnable {
                final /* synthetic */ Bitmap c;

                RunnableC0182a(Bitmap bitmap) {
                    this.c = bitmap;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ((RoundedImageView) FinAppletTypeInfoActivity.this._$_findCachedViewById(R.id.ivAvatar)).setImageBitmap(this.c);
                }
            }

            a() {
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onLoadSuccess(Bitmap r) {
                Intrinsics.checkParameterIsNotNull(r, "r");
                FLog.d$default("FinAppletTypeInfo", "loadAvatar onLoadSuccess", null, 4, null);
                FinAppletTypeInfoActivity.this.runOnUiThread(new RunnableC0182a(r));
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            public void onLoadFailure() {
                FLog.d$default("FinAppletTypeInfo", "loadAvatar onLoadFailure " + b.this.d.element, null, 4, null);
                b bVar = b.this;
                Ref.IntRef intRef = bVar.d;
                int i = intRef.element;
                if (i < 3) {
                    intRef.element = i + 1;
                    bVar.invoke2();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Ref.IntRef intRef) {
            super(0);
            this.c = str;
            this.d = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ImageLoader.INSTANCE.get(FinAppletTypeInfoActivity.this).load(this.c, FinAppletTypeInfoActivity.this.b, new a());
        }
    }

    /* JADX INFO: compiled from: FinAppletTypeInfoActivity.kt */
    static final class c implements OnApplyWindowInsetsListener {
        c() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
            Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
            int systemWindowInsetLeft = insets.getSystemWindowInsetLeft();
            int systemWindowInsetRight = insets.getSystemWindowInsetRight();
            int systemWindowInsetTop = insets.getSystemWindowInsetTop();
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            v.setPadding(systemWindowInsetLeft, systemWindowInsetTop, systemWindowInsetRight, v.getPaddingBottom());
            RelativeLayout relativeLayout = (RelativeLayout) FinAppletTypeInfoActivity.this._$_findCachedViewById(R.id.content);
            RelativeLayout content = (RelativeLayout) FinAppletTypeInfoActivity.this._$_findCachedViewById(R.id.content);
            Intrinsics.checkExpressionValueIsNotNull(content, "content");
            int paddingLeft = content.getPaddingLeft();
            RelativeLayout content2 = (RelativeLayout) FinAppletTypeInfoActivity.this._$_findCachedViewById(R.id.content);
            Intrinsics.checkExpressionValueIsNotNull(content2, "content");
            int paddingTop = content2.getPaddingTop();
            RelativeLayout content3 = (RelativeLayout) FinAppletTypeInfoActivity.this._$_findCachedViewById(R.id.content);
            Intrinsics.checkExpressionValueIsNotNull(content3, "content");
            relativeLayout.setPadding(paddingLeft, paddingTop, content3.getPaddingRight(), insets.getSystemWindowInsetBottom());
            RelativeLayout relativeLayout2 = (RelativeLayout) FinAppletTypeInfoActivity.this._$_findCachedViewById(R.id.rlAppletInfo);
            RelativeLayout rlAppletInfo = (RelativeLayout) FinAppletTypeInfoActivity.this._$_findCachedViewById(R.id.rlAppletInfo);
            Intrinsics.checkExpressionValueIsNotNull(rlAppletInfo, "rlAppletInfo");
            int paddingTop2 = rlAppletInfo.getPaddingTop();
            RelativeLayout rlAppletInfo2 = (RelativeLayout) FinAppletTypeInfoActivity.this._$_findCachedViewById(R.id.rlAppletInfo);
            Intrinsics.checkExpressionValueIsNotNull(rlAppletInfo2, "rlAppletInfo");
            relativeLayout2.setPadding(systemWindowInsetLeft, paddingTop2, systemWindowInsetRight, rlAppletInfo2.getPaddingBottom());
            return insets;
        }
    }

    /* JADX INFO: compiled from: FinAppletTypeInfoActivity.kt */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FinAppletTypeInfoActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: FinAppletTypeInfoActivity.kt */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FinAppletTypeInfoActivity.this.a();
        }
    }

    static {
        new a(null);
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.c;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new HashMap();
        }
        View view = (View) this.c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.c.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Float navigationBarHeight;
        super.onCreate(savedInstanceState);
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        FinAppConfig.UIConfig uiConfig = null;
        if ((finAppConfig != null ? finAppConfig.getUiConfig() : null) != null) {
            FinAppConfig finAppConfig2 = FinAppClient.INSTANCE.getFinAppConfig();
            if (finAppConfig2 != null) {
                uiConfig = finAppConfig2.getUiConfig();
            }
        } else {
            try {
                uiConfig = FinAppEnv.INSTANCE.getFinAppConfig().getUiConfig();
            } catch (Exception unused) {
            }
        }
        setContentView(R.layout.fin_applet_activity_applet_type_info);
        ViewCompat.setOnApplyWindowInsetsListener((FrameLayout) _$_findCachedViewById(R.id.titleBar), new c());
        a(uiConfig);
        if (uiConfig != null && (navigationBarHeight = uiConfig.getNavigationBarHeight()) != null) {
            float fFloatValue = navigationBarHeight.floatValue();
            TextView tvClose = (TextView) _$_findCachedViewById(R.id.tvClose);
            Intrinsics.checkExpressionValueIsNotNull(tvClose, "tvClose");
            tvClose.getLayoutParams().height = m.a(this, fFloatValue);
        }
        ((TextView) _$_findCachedViewById(R.id.tvClose)).setOnClickListener(new d());
        ((Button) _$_findCachedViewById(R.id.btnNext)).setOnClickListener(new e());
        a(getIntent());
    }

    private final void a(FinAppConfig.UIConfig uIConfig) {
        View viewInflate = View.inflate(this, IFinAppletLoadingPage.INSTANCE.a(uIConfig, this).getFailureLayoutRes(), null);
        ((RelativeLayout) _$_findCachedViewById(R.id.rlError)).addView(viewInflate, -1, -1);
        View viewFindViewById = viewInflate.findViewById(R.id.btnFailReload);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    private final void b(String str) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        new b(str, intRef).invoke2();
    }

    private final void a(Intent intent) {
        if (intent == null) {
            return;
        }
        Error error = (Error) intent.getParcelableExtra(f.U);
        if (error != null) {
            a(error.getErrCode(), error.getTitle(), error.getMessage());
            return;
        }
        this.b = IntentsKt.b(intent);
        FLog.d$default("FinAppletTypeInfo", "initIntent finAppInfo:" + this.b, null, 4, null);
        FinAppInfo finAppInfo = this.b;
        if (finAppInfo == null) {
            a(Error.ErrorCodeAppInfoEmpty, u.a(getString(R.string.fin_applet_app_info_is_empty), null, 1, null), "");
            return;
        }
        if (finAppInfo == null) {
            Intrinsics.throwNpe();
        }
        a(finAppInfo);
    }

    private final void a(FinAppInfo finAppInfo) {
        String appAvatar = finAppInfo.getAppAvatar();
        Intrinsics.checkExpressionValueIsNotNull(appAvatar, "finAppInfo.appAvatar");
        b(appAvatar);
        TextView tvName = (TextView) _$_findCachedViewById(R.id.tvName);
        Intrinsics.checkExpressionValueIsNotNull(tvName, "tvName");
        String appTitle = finAppInfo.getAppTitle();
        if (appTitle == null) {
            appTitle = "";
        }
        tvName.setText(appTitle);
        TextView tvType = (TextView) _$_findCachedViewById(R.id.tvType);
        Intrinsics.checkExpressionValueIsNotNull(tvType, "tvType");
        String appType = finAppInfo.getAppType();
        if (appType == null) {
            appType = "";
        }
        tvType.setText(a(appType));
        TextView tvDeveloper = (TextView) _$_findCachedViewById(R.id.tvDeveloper);
        Intrinsics.checkExpressionValueIsNotNull(tvDeveloper, "tvDeveloper");
        String createdBy = finAppInfo.getCreatedBy();
        if (createdBy == null) {
            createdBy = "";
        }
        tvDeveloper.setText(createdBy);
        TextView tvVersion = (TextView) _$_findCachedViewById(R.id.tvVersion);
        Intrinsics.checkExpressionValueIsNotNull(tvVersion, "tvVersion");
        String appVersion = finAppInfo.getAppVersion();
        if (appVersion == null) {
            appVersion = "";
        }
        tvVersion.setText(appVersion);
        TextView tvUploadTime = (TextView) _$_findCachedViewById(R.id.tvUploadTime);
        Intrinsics.checkExpressionValueIsNotNull(tvUploadTime, "tvUploadTime");
        tvUploadTime.setText(DateFormat.format("yyyy-MM-dd HH:mm:ss", finAppInfo.getCreatedTime()).toString());
        TextView tvVersionDescription = (TextView) _$_findCachedViewById(R.id.tvVersionDescription);
        Intrinsics.checkExpressionValueIsNotNull(tvVersionDescription, "tvVersionDescription");
        String appVersionDescription = finAppInfo.getAppVersionDescription();
        tvVersionDescription.setText(appVersionDescription != null ? appVersionDescription : "");
        RelativeLayout rlAppletInfo = (RelativeLayout) _$_findCachedViewById(R.id.rlAppletInfo);
        Intrinsics.checkExpressionValueIsNotNull(rlAppletInfo, "rlAppletInfo");
        rlAppletInfo.setVisibility(0);
        RelativeLayout rlError = (RelativeLayout) _$_findCachedViewById(R.id.rlError);
        Intrinsics.checkExpressionValueIsNotNull(rlError, "rlError");
        rlError.setVisibility(8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (r2.equals("remoteDebug") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        r2 = getString(com.finogeeks.lib.applet.R.string.fin_applet_type_temporary);
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, "getString(R.string.fin_applet_type_temporary)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
    
        if (r2.equals("temporary") != false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String a(java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -2093946451: goto L62;
                case -934348968: goto L4e;
                case -224813765: goto L3a;
                case 110628630: goto L26;
                case 1090594823: goto L12;
                case 1984986705: goto L9;
                default: goto L7;
            }
        L7:
            goto L76
        L9:
            java.lang.String r0 = "temporary"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L76
            goto L6a
        L12:
            java.lang.String r0 = "release"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L76
            int r2 = com.finogeeks.lib.applet.R.string.fin_applet_type_release
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.fin_applet_type_release)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            goto L78
        L26:
            java.lang.String r0 = "trial"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L76
            int r2 = com.finogeeks.lib.applet.R.string.fin_applet_type_trial
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.fin_applet_type_trial)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            goto L78
        L3a:
            java.lang.String r0 = "development"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L76
            int r2 = com.finogeeks.lib.applet.R.string.fin_applet_type_development
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.fin_applet_type_development)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            goto L78
        L4e:
            java.lang.String r0 = "review"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L76
            int r2 = com.finogeeks.lib.applet.R.string.fin_applet_type_review
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.fin_applet_type_review)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            goto L78
        L62:
            java.lang.String r0 = "remoteDebug"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L76
        L6a:
            int r2 = com.finogeeks.lib.applet.R.string.fin_applet_type_temporary
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.fin_applet_type_temporary)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            goto L78
        L76:
            java.lang.String r2 = ""
        L78:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.modules.store.FinAppletTypeInfoActivity.a(java.lang.String):java.lang.String");
    }

    private final void a(int i, String str, String str2) {
        TextView textView = (TextView) ((RelativeLayout) _$_findCachedViewById(R.id.rlError)).findViewById(R.id.tvLoadingFailedTitle);
        TextView textView2 = (TextView) ((RelativeLayout) _$_findCachedViewById(R.id.rlError)).findViewById(R.id.tvLoadingFailed);
        if (textView != null) {
            textView.setText(u.a(str, null, 1, null));
        }
        if (textView2 != null) {
            textView2.setText(u.a(str2 + g4.k + i + g4.l, null, 1, null));
        }
        RelativeLayout rlError = (RelativeLayout) _$_findCachedViewById(R.id.rlError);
        Intrinsics.checkExpressionValueIsNotNull(rlError, "rlError");
        rlError.setVisibility(0);
        RelativeLayout rlAppletInfo = (RelativeLayout) _$_findCachedViewById(R.id.rlAppletInfo);
        Intrinsics.checkExpressionValueIsNotNull(rlAppletInfo, "rlAppletInfo");
        rlAppletInfo.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        FinAppInfo finAppInfo = this.b;
        if (finAppInfo != null) {
            boolean booleanExtra = getIntent().getBooleanExtra("isSingleTask", false);
            boolean booleanExtra2 = getIntent().getBooleanExtra("isSingleProcess", false);
            boolean booleanExtra3 = getIntent().getBooleanExtra("enableMultiSameApplet", false);
            FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
            if (finAppManager$finapplet_release != null) {
                FinAppManager.startTrialAppDirectly$default(finAppManager$finapplet_release, this, finAppInfo, booleanExtra, booleanExtra2, booleanExtra3, null, 32, null);
            }
            finish();
        }
    }
}
