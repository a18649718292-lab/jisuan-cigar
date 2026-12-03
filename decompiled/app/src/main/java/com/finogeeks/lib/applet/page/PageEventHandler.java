package com.finogeeks.lib.applet.page;

import android.content.Context;
import android.webkit.URLUtil;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.modules.ext.n;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.FileCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.d1;
import com.umeng.analytics.pro.f;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.j, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PageEventHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/page/PageEventHandler;", "", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "(Lcom/finogeeks/lib/applet/config/AppConfig;Lcom/finogeeks/lib/applet/page/PageCore;)V", f.X, "Landroid/content/Context;", "kotlin.jvm.PlatformType", "getContext", "()Landroid/content/Context;", "context$delegate", "Lkotlin/Lazy;", "getImageBase64", "", "event", "", "params", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class PageEventHandler {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PageEventHandler.class), f.X, "getContext()Landroid/content/Context;"))};
    private final Lazy a;
    private final AppConfig b;
    private final PageCore c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.j$a */
    /* JADX INFO: compiled from: PageEventHandler.kt */
    static final class a extends Lambda implements Function0<Context> {
        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            return PageEventHandler.this.c.getContext();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.j$b */
    /* JADX INFO: compiled from: PageEventHandler.kt */
    static final class b extends Lambda implements Function3<String, String, String, Unit> {
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(3);
            this.c = str;
        }

        public static /* synthetic */ void a(b bVar, String str, String str2, String str3, int i, Object obj) throws JSONException {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            bVar.a(str, str2, str3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) throws JSONException {
            a(str, str2, str3);
            return Unit.INSTANCE;
        }

        public final void a(String str, String str2, String str3) throws JSONException {
            PageCore.a(PageEventHandler.this.c, this.c, new JSONObject().put("src", str).put("data", "data:image/" + str2 + ";base64," + str3).toString(), null, null, 12, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.j$c */
    /* JADX INFO: compiled from: PageEventHandler.kt */
    public static final class c implements FileCallback {
        final /* synthetic */ b a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        c(b bVar, String str, String str2) {
            this.a = bVar;
            this.b = str;
            this.c = str2;
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(File r) throws JSONException {
            Intrinsics.checkParameterIsNotNull(r, "r");
            this.a.a(this.b, this.c, n.g(r));
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() throws JSONException {
            b.a(this.a, this.b, this.c, null, 4, null);
        }
    }

    public PageEventHandler(AppConfig appConfig, PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        this.b = appConfig;
        this.c = pageCore;
        this.a = LazyKt.lazy(new a());
    }

    private final Context a() {
        Lazy lazy = this.a;
        KProperty kProperty = d[0];
        return (Context) lazy.getValue();
    }

    public final void a(String str, String str2) {
        b bVar = new b(str);
        if (str2 == null || StringsKt.isBlank(str2)) {
            b.a(bVar, null, null, null, 7, null);
            return;
        }
        try {
            String strOptString = new JSONObject(str2).optString("src");
            if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                String strB = u.b(strOptString);
                if (URLUtil.isNetworkUrl(strOptString)) {
                    ImageLoader.Companion companion = ImageLoader.INSTANCE;
                    Context context = a();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    companion.get(context).load(strOptString, new c(bVar, strOptString, strB));
                    return;
                }
                if (StringsKt.startsWith$default(strOptString, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
                    AbsAppletDirProvider.Companion companion2 = AbsAppletDirProvider.INSTANCE;
                    Context context2 = a();
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    bVar.a(strOptString, strB, n.g(new File(companion2.convertFinFilePath(context2, this.b, strOptString))));
                    return;
                }
                if (com.finogeeks.lib.applet.m.a.a.a(this.b.getAppId())) {
                    d1.c(this.c.getE0(), strOptString);
                }
                StringBuilder sb = new StringBuilder();
                sb.append(this.b.getMiniAppSourcePath(a()));
                sb.append(StringsKt.removePrefix(strOptString, (CharSequence) "/"));
                bVar.a(strOptString, strB, n.g(new File(sb.toString())));
                return;
            }
            b.a(bVar, strOptString, null, null, 6, null);
        } catch (JSONException e) {
            e.printStackTrace();
            b.a(bVar, null, null, null, 7, null);
        }
    }
}
