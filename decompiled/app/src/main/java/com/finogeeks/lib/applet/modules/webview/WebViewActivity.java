package com.finogeeks.lib.applet.modules.webview;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.google.android.gms.common.internal.ImagesContract;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebViewActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/modules/webview/WebViewActivity;", "Lcom/finogeeks/lib/applet/modules/base/SwipeBackBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "", "extraType", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView;", "finAppletWebView", "Lcom/finogeeks/lib/applet/modules/webview/FinAppletWebView;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebViewActivity extends com.finogeeks.lib.applet.modules.base.b {
    private String b = "default";
    private FinAppletWebView c;
    private HashMap d;

    /* JADX INFO: compiled from: WebViewActivity.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new HashMap();
        }
        View view = (View) this.d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.d.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FinAppletWebView finAppletWebView = this.c;
        if (finAppletWebView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletWebView");
        }
        finAppletWebView.a(requestCode, resultCode, data);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        FinAppletWebView finAppletWebView = this.c;
        if (finAppletWebView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppletWebView");
        }
        if (finAppletWebView.b()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String strGroup;
        String strGroup2;
        String strGroup3;
        super.onCreate(savedInstanceState);
        FinAppConfig finAppConfigA = com.finogeeks.lib.applet.main.b.a();
        if (finAppConfigA != null) {
            View viewInflate = getLayoutInflater().inflate(R.layout.fin_applet_activity_web_view, (ViewGroup) null);
            Intent intent = getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
            String appId = IntentsKt.getAppId(intent);
            if (appId == null) {
                Intrinsics.throwNpe();
            }
            this.c = new FinAppletWebView(this, appId, finAppConfigA, com.finogeeks.lib.applet.main.b.a(appId));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, R.id.navigationBar);
            if (viewInflate == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            FinAppletWebView finAppletWebView = this.c;
            if (finAppletWebView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finAppletWebView");
            }
            viewGroup.addView(finAppletWebView, layoutParams);
            setContentView(viewInflate);
            String stringExtra = getIntent().getStringExtra("type");
            if (stringExtra == null) {
                stringExtra = "default";
            }
            this.b = stringExtra;
            if (Intrinsics.areEqual(stringExtra, "close")) {
                ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setLeftButtonIcon(Integer.valueOf(R.drawable.fin_applet_nav_close));
            }
            String stringExtra2 = getIntent().getStringExtra(ProtocolActivity.EXTRA_TITLE);
            ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(stringExtra2);
            String stringExtra3 = getIntent().getStringExtra(ImagesContract.URL);
            String stringExtra4 = getIntent().getStringExtra("pageType");
            boolean zIsNeedSetDarkMode = ThemeModeUtil.isNeedSetDarkMode(finAppConfigA.getUiConfig(), this);
            if (stringExtra3 != null && zIsNeedSetDarkMode) {
                try {
                    Uri.Builder builderBuildUpon = Uri.parse(StringsKt.replace$default(stringExtra3, "#", "%23", false, 4, (Object) null)).buildUpon();
                    builderBuildUpon.appendQueryParameter("theme", "dark");
                    stringExtra3 = URLDecoder.decode(builderBuildUpon.build().toString(), Charsets.UTF_8.displayName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            FLog.d$default("WebViewActivity", "extraUrl : " + stringExtra3, null, 4, null);
            FinAppletWebView finAppletWebView2 = this.c;
            if (finAppletWebView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finAppletWebView");
            }
            finAppletWebView2.a();
            String stringExtra5 = getIntent().getStringExtra(ImagesContract.URL);
            if (stringExtra5 != null && stringExtra5.length() != 0) {
                FinAppletWebView finAppletWebView3 = this.c;
                if (finAppletWebView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finAppletWebView");
                }
                if (stringExtra3 == null) {
                    stringExtra3 = "";
                }
                finAppletWebView3.b(stringExtra3);
                return;
            }
            String stringExtra6 = getIntent().getStringExtra("data");
            if (stringExtra6 != null) {
                if (stringExtra2 != null && zIsNeedSetDarkMode && Intrinsics.areEqual(stringExtra4, "privacy")) {
                    String strReplace$default = StringsKt.replace$default(stringExtra6, "<style>", "<style> \n body {background: black;}", false, 4, (Object) null);
                    Matcher matcher = Pattern.compile("h1\\s*\\{([^}]*)\\s*\\}").matcher(strReplace$default);
                    if (matcher.find() && (strGroup3 = matcher.group(1)) != null) {
                        String strReplace$default2 = StringsKt.replace$default(strGroup3, "color: #333333;", "color: #D0D0D0;", false, 4, (Object) null);
                        StringBuilder sb = new StringBuilder("h1");
                        String strGroup4 = matcher.group(0);
                        Intrinsics.checkExpressionValueIsNotNull(strGroup4, "h1Matcher.group(0)");
                        if (strGroup4 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring = strGroup4.substring(2);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        sb.append(strSubstring);
                        String string = sb.toString();
                        StringBuilder sb2 = new StringBuilder("#additionalDocContent{color: #D0D0D0;} h1");
                        String strGroup5 = matcher.group(0);
                        Intrinsics.checkExpressionValueIsNotNull(strGroup5, "h1Matcher.group(0)");
                        if (strGroup5 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring2 = strGroup5.substring(2);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                        sb2.append(StringsKt.replace$default(strSubstring2, strGroup3, strReplace$default2, false, 4, (Object) null));
                        strReplace$default = StringsKt.replace$default(strReplace$default, string, sb2.toString(), false, 4, (Object) null);
                    }
                    String str = strReplace$default;
                    Matcher matcher2 = Pattern.compile("h2\\s*\\{([^}]*)\\s*\\}").matcher(str);
                    if (!matcher2.find() || (strGroup2 = matcher2.group(1)) == null) {
                        stringExtra6 = str;
                    } else {
                        String strReplace$default3 = StringsKt.replace$default(strGroup2, "color: #333333;", "color: #5C5C5C;", false, 4, (Object) null);
                        String strGroup6 = matcher2.group(0);
                        Intrinsics.checkExpressionValueIsNotNull(strGroup6, "h2Matcher.group(0)");
                        String strGroup7 = matcher2.group(0);
                        Intrinsics.checkExpressionValueIsNotNull(strGroup7, "h2Matcher.group(0)");
                        stringExtra6 = StringsKt.replace$default(str, strGroup6, StringsKt.replace$default(strGroup7, strGroup2, strReplace$default3, false, 4, (Object) null), false, 4, (Object) null);
                    }
                    Matcher matcher3 = Pattern.compile("\\.text\\s*\\{([^}]*)\\s*\\}").matcher(stringExtra6);
                    if (matcher3.find() && (strGroup = matcher3.group(1)) != null) {
                        String strReplace$default4 = StringsKt.replace$default(strGroup, "color: #666666;", "color: #D0D0D0;", false, 4, (Object) null);
                        String strGroup8 = matcher3.group(0);
                        Intrinsics.checkExpressionValueIsNotNull(strGroup8, "textMatcher.group(0)");
                        String strGroup9 = matcher3.group(0);
                        Intrinsics.checkExpressionValueIsNotNull(strGroup9, "textMatcher.group(0)");
                        stringExtra6 = StringsKt.replace$default(stringExtra6, strGroup8, StringsKt.replace$default(strGroup9, strGroup, strReplace$default4, false, 4, (Object) null), false, 4, (Object) null);
                    }
                }
                FinAppletWebView finAppletWebView4 = this.c;
                if (finAppletWebView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finAppletWebView");
                }
                finAppletWebView4.a(stringExtra6);
            }
        }
    }
}
