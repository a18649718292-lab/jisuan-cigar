package com.finogeeks.lib.applet.p009page.view.moremenu;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.RoundedImageView;
import com.finogeeks.lib.applet.i.favorite.AppletFavoriteManager;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoaderKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.finogeeks.lib.applet.p012rest.model.MenuInfo;
import com.finogeeks.lib.applet.p012rest.model.MenuInfoItem;
import com.finogeeks.lib.applet.p012rest.model.WechatLoginInfo;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.sdk.api.AboutAppletHandler;
import com.finogeeks.lib.applet.sdk.api.CapsuleHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletHandler;
import com.finogeeks.lib.applet.sdk.api.IScopeSettingHandler;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.q2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AbsMoreMenu.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001:\u0004\u0088\u0001\u0089\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H ¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0015¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0015¢\u0006\u0004\b\r\u0010\fJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H$¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH$¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001d2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001dH\u0002¢\u0006\u0004\b\"\u0010#J8\u0010)\u001a\u00020\u00112'\u0010(\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020 0\u001d¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00110$H\u0002¢\u0006\u0004\b)\u0010*J8\u0010+\u001a\u00020\u00112'\u0010(\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020 0\u001d¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00110$H\u0016¢\u0006\u0004\b+\u0010*JJ\u0010/\u001a\u00020\u00112\u0010\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001d2'\u0010(\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020 0\u001d¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00110$H\u0000¢\u0006\u0004\b-\u0010.JZ\u00103\u001a\u00020\u00112\u0012\b\u0002\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001d2\f\u00100\u001a\b\u0012\u0004\u0012\u00020 0\u001d2'\u0010(\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020 0\u001d¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00110$H\u0000¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u00020\u0011H\u0002¢\u0006\u0004\b4\u0010\u0013J\u000f\u00105\u001a\u00020\u0011H\u0002¢\u0006\u0004\b5\u0010\u0013J\u000f\u00106\u001a\u00020\u001aH\u0016¢\u0006\u0004\b6\u0010\u001cJ\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\u00112\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00110:H\u0002¢\u0006\u0004\b<\u0010=J%\u0010?\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\n2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00110:H\u0002¢\u0006\u0004\b?\u0010@J%\u0010A\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\n2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00110:H\u0002¢\u0006\u0004\bA\u0010@J3\u0010C\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\n2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020 0\u001d2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00110:H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0011H\u0014¢\u0006\u0004\bE\u0010\u0013J\u0017\u0010G\u001a\u00020\u00112\u0006\u0010F\u001a\u00020 H\u0004¢\u0006\u0004\bG\u0010HJ3\u0010I\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\n2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020 0\u001d2\f\u00100\u001a\b\u0012\u0004\u0012\u00020 0\u001dH&¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0011H\u0002¢\u0006\u0004\bM\u0010\u0013J\u000f\u0010N\u001a\u00020\u0011H\u0002¢\u0006\u0004\bN\u0010\u0013J\u0015\u0010Q\u001a\u00020\u00112\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0011H\u0002¢\u0006\u0004\bS\u0010\u0013J\u000f\u0010T\u001a\u00020\u0011H\u0002¢\u0006\u0004\bT\u0010\u0013R\u001b\u0010X\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010Y\u001a\u0004\bZ\u0010[R\u0014\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001c\u0010c\u001a\n b*\u0004\u0018\u00010_0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010aR\u001b\u0010h\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010V\u001a\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010r\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010u\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010w\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010sR\u0016\u0010x\u001a\u0004\u0018\u0001078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0016\u0010{\u001a\u00020z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010}R\u0017\u0010\u007f\u001a\u00020~8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0081\u0001\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010vR\u001a\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001a\u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0084\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/main/host/AppHost;", "appHost", "<init>", "(Lcom/finogeeks/lib/applet/main/host/AppHost;)V", "Lcom/finogeeks/lib/applet/rest/model/MenuInfo;", "getMenuInfo$finapplet_release", "()Lcom/finogeeks/lib/applet/rest/model/MenuInfo;", "getMenuInfo", "", "getContentBackgroundResource", "()I", "getContentBackgroundColor", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "getItemDecoration", "()Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "", "changeVisibility", "()V", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;", "createAdapter", "()Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;", "Lorg/json/JSONObject;", "createAppInfoJson", "()Lorg/json/JSONObject;", "Landroid/view/View;", "createView", "()Landroid/view/View;", "", "Lcom/finogeeks/lib/applet/rest/model/MenuInfoItem;", "serverMenuInfoItems", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItem;", "tempMenuItems", "getFinalMenuItems", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "menuItems", "onRegisteredMenuItemsLoaded", "getRegisterMoreMenuItemsOnMenuInfoNotExist", "(Lkotlin/jvm/functions/Function1;)V", "getRegisteredMoreMenuItems", "menuInfoItems", "getRegisteredMoreMenuItemsOnMenuInfoExist$finapplet_release", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getRegisteredMoreMenuItemsOnMenuInfoExist", "registeredMenuItems", "handleRegisteredMoreMenuItems$finapplet_release", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "handleRegisteredMoreMenuItems", AppConfig.NAVIGATION_STYLE_HIDE, "initAnimation", "initView", "", "isMenuItemCanShowReady", "()Z", "Lkotlin/Function0;", "onComplete", "loadData", "(Lkotlin/jvm/functions/Function0;)V", "orientation", "loadInnerMenuItems", "(ILkotlin/jvm/functions/Function0;)V", "loadMenuItems", "innerMenuItems", "loadRegisterMenuItems", "(ILjava/util/List;Lkotlin/jvm/functions/Function0;)V", "onAboutAppletClick", "menuItem", "onMenuItemClicked", "(Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItem;)V", "onMenuItemsLoaded", "(ILjava/util/List;Ljava/util/List;)V", "onOrientationChanged", "(I)V", "openSetting", "setAppType", "Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu$MoreMenuListener;", "moreMenuListener", "setMoreMenuListener", "(Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu$MoreMenuListener;)V", "setUsingStatus", "show", "backgroundColor$delegate", "Lkotlin/Lazy;", "getBackgroundColor", "backgroundColor", "Lcom/finogeeks/lib/applet/main/host/AppHost;", "getAppHost", "()Lcom/finogeeks/lib/applet/main/host/AppHost;", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "", "appAvatar", "Ljava/lang/String;", "kotlin.jvm.PlatformType", "appId", "Lcom/finogeeks/lib/applet/modules/applet_debug/AppletDebugManager;", "appletDebugManager$delegate", "getAppletDebugManager", "()Lcom/finogeeks/lib/applet/modules/applet_debug/AppletDebugManager;", "appletDebugManager", "Landroid/animation/ValueAnimator;", "bgValueAnimator", "Landroid/animation/ValueAnimator;", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "firstTimeShow", "Z", "Landroid/view/animation/Animation;", "hideAnimation", "Landroid/view/animation/Animation;", "isInAnimation", "isShowForwardMenuByAppletApi", "()Ljava/lang/Boolean;", "Landroid/widget/ImageView;", "ivAvatar", "Landroid/widget/ImageView;", "Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu$MoreMenuListener;", "Landroid/widget/LinearLayout;", "rlContent", "Landroid/widget/LinearLayout;", "showAnimation", "Landroid/widget/TextView;", "tvAppType", "Landroid/widget/TextView;", "tvCancel", "Landroid/view/View;", "tvTitle", "Companion", "MoreMenuListener", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class AbsMoreMenu extends FrameLayout {
    static final /* synthetic */ KProperty[] v = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsMoreMenu.class), "backgroundColor", "getBackgroundColor()I")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsMoreMenu.class), "appletDebugManager", "getAppletDebugManager()Lcom/finogeeks/lib/applet/modules/applet_debug/AppletDebugManager;"))};
    public static final a w = new a(null);
    private final FinAppHomeActivity b;
    private final FinAppInfo c;
    private final FinAppConfig d;
    private final String e;
    private final String f;
    private b g;
    private Animation h;
    private Animation i;
    private ValueAnimator j;
    private boolean k;
    private LinearLayout l;
    private ImageView m;
    private TextView n;
    private TextView o;
    private View p;
    private final Lazy q;
    private final Lazy r;
    private boolean s;
    private final AppHost t;
    private HashMap u;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$a */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final AbsMoreMenu a(AppHost appHost) {
            Intrinsics.checkParameterIsNotNull(appHost, "appHost");
            FinAppConfig.UIConfig uiConfig = appHost.getFinAppConfig().getUiConfig();
            Integer numValueOf = uiConfig != null ? Integer.valueOf(uiConfig.getMoreMenuStyle()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return new MoreMenu(appHost);
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                return new com.finogeeks.lib.applet.p009page.view.moremenu.h(appHost);
            }
            if (numValueOf != null && numValueOf.intValue() == 2) {
                return appHost.v().getMenuInfoV2() == null ? new MoreMenu(appHost) : new PageMoreMenu(appHost);
            }
            return new MoreMenu(appHost);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$b */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    public interface b {
        String a();

        int b();

        String c();
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$c */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class c extends Lambda implements Function0<com.finogeeks.lib.applet.i.a.a> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.i.a.a invoke() {
            Context context = AbsMoreMenu.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            String appId = AbsMoreMenu.this.e;
            Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
            return new com.finogeeks.lib.applet.i.a.a(context, appId);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$d */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class d extends Lambda implements Function0<Integer> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final int invoke2() {
            return ContextCompat.getColor(AbsMoreMenu.this.getContext(), R.color.color_99000000);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$e */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Function1 c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$e$a */
        /* JADX INFO: compiled from: AbsMoreMenu.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu$getRegisterMoreMenuItemsOnMenuInfoNotExist$1$1", "Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;", "onCancel", "", "onFailure", "code", "", "message", "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AbsMoreMenu.kt */
            public static final class C0194a extends TypeToken<List<? extends MoreMenuItem>> {
                C0194a() {
                }
            }

            a() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                e.this.c.invoke(CollectionsKt.emptyList());
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                e.this.c.invoke(CollectionsKt.emptyList());
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String result) {
                try {
                    List<MoreMenuItem> listEmptyList = (List) CommonKt.getGSon().fromJson(result, new C0194a().getType());
                    FLog.d$default("AbsMoreMenu", "registeredMenuItems : " + listEmptyList, null, 4, null);
                    AbsMoreMenu absMoreMenu = AbsMoreMenu.this;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    absMoreMenu.a((List<MenuInfoItem>) null, listEmptyList, e.this.c);
                } catch (Exception e) {
                    e.printStackTrace();
                    e.this.c.invoke(CollectionsKt.emptyList());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Function1 function1) {
            super(1);
            this.c = function1;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                receiver.d(AbsMoreMenu.this.e, new a());
            } catch (Exception e) {
                e.printStackTrace();
                this.c.invoke(CollectionsKt.emptyList());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$f */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Function1 c;
        final /* synthetic */ List d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$f$a */
        /* JADX INFO: compiled from: AbsMoreMenu.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu$getRegisteredMoreMenuItemsOnMenuInfoExist$1$1", "Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;", "onCancel", "", "onFailure", "code", "", "message", "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AbsMoreMenu.kt */
            public static final class C0195a extends TypeToken<List<? extends MoreMenuItem>> {
                C0195a() {
                }
            }

            a() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                f.this.c.invoke(CollectionsKt.emptyList());
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                f.this.c.invoke(CollectionsKt.emptyList());
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String result) {
                try {
                    List<MoreMenuItem> list = (List) CommonKt.getGSon().fromJson(result, new C0195a().getType());
                    FLog.d$default("AbsMoreMenu", "registeredMenuItems : " + list, null, 4, null);
                    if (list != null && !list.isEmpty()) {
                        AbsMoreMenu.this.a(f.this.d, list, f.this.c);
                        return;
                    }
                    f.this.c.invoke(CollectionsKt.emptyList());
                } catch (Exception e) {
                    e.printStackTrace();
                    f.this.c.invoke(CollectionsKt.emptyList());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function1 function1, List list) {
            super(1);
            this.c = function1;
            this.d = list;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                receiver.d(AbsMoreMenu.this.e, new a());
            } catch (Exception e) {
                e.printStackTrace();
                this.c.invoke(CollectionsKt.emptyList());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$g */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class g extends Lambda implements Function1<JSONArray, Unit> {
        final /* synthetic */ List c;
        final /* synthetic */ List d;
        final /* synthetic */ List e;
        final /* synthetic */ List f;
        final /* synthetic */ Function1 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(List list, List list2, List list3, List list4, Function1 function1) {
            super(1);
            this.c = list;
            this.d = list2;
            this.e = list3;
            this.f = list4;
            this.g = function1;
        }

        public final void a(JSONArray result) throws JSONException {
            List listA;
            Object next;
            Intrinsics.checkParameterIsNotNull(result, "result");
            FLog.d$default("AbsMoreMenu", "checkMenus result:" + result, null, 4, null);
            if (result.length() > 0) {
                int length = result.length();
                for (int i = 0; i < length; i++) {
                    Object obj = result.get(i);
                    if (obj == null) {
                        throw new TypeCastException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    String strOptString = jSONObject.optString("menuId");
                    if (jSONObject.optBoolean("value")) {
                        Iterator it = this.c.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((MoreMenuItem) next).getId(), strOptString));
                        MoreMenuItem moreMenuItem = (MoreMenuItem) next;
                        if (moreMenuItem != null) {
                            this.d.add(moreMenuItem);
                        }
                    }
                }
            }
            List list = this.e;
            List arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (this.d.contains((MoreMenuItem) obj2)) {
                    arrayList.add(obj2);
                }
            }
            List list2 = this.f;
            if (list2 != null && (listA = AbsMoreMenu.this.a((List<MenuInfoItem>) list2, (List<MoreMenuItem>) arrayList)) != null) {
                arrayList = listA;
            }
            this.g.invoke(arrayList);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JSONArray jSONArray) throws JSONException {
            a(jSONArray);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$h */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class h implements ValueAnimator.AnimatorUpdateListener {
        h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            AbsMoreMenu absMoreMenu = AbsMoreMenu.this;
            Object animatedValue = animation.getAnimatedValue();
            if (animatedValue == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            absMoreMenu.setBackgroundColor(((Integer) animatedValue).intValue());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$i */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    public static final class i implements Animation.AnimationListener {
        i() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbsMoreMenu.this.k = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            AbsMoreMenu.d(AbsMoreMenu.this).setTranslationY(0.0f);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$j */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    public static final class j implements Animation.AnimationListener {
        j() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbsMoreMenu.this.setVisibility(8);
            AbsMoreMenu.this.k = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$k */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbsMoreMenu.this.d();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$l */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbsMoreMenu.this.a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$m */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (AbsMoreMenu.this.k) {
                return;
            }
            AbsMoreMenu.this.f();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$n */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class n extends Lambda implements Function0<Unit> {
        final /* synthetic */ int c;
        final /* synthetic */ ArrayList d;
        final /* synthetic */ Function0 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(int i, ArrayList arrayList, Function0 function0) {
            super(0);
            this.c = i;
            this.d = arrayList;
            this.e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws JSONException {
            AbsMoreMenu.this.a(this.c, this.d, (Function0<Unit>) this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$o */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class o<T> implements ValueCallback<String> {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ int b;
        final /* synthetic */ Ref.IntRef c;
        final /* synthetic */ Ref.ObjectRef d;
        final /* synthetic */ n e;

        o(ArrayList arrayList, int i, Ref.IntRef intRef, Ref.ObjectRef objectRef, n nVar) {
            this.a = arrayList;
            this.b = i;
            this.c = intRef;
            this.d = objectRef;
            this.e = nVar;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) throws JSONException {
            if (Intrinsics.areEqual(str, "true")) {
                this.a.add(this.b, new MoreMenuItem("internalForward", this.c.element, (String) this.d.element, false, 8, (DefaultConstructorMarker) null));
            } else {
                this.a.add(this.b, new MoreMenuItem("internalForward", this.c.element, (String) this.d.element, false));
            }
            this.e.invoke2();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$p */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class p extends Lambda implements Function1<List<? extends MoreMenuItem>, Unit> {
        final /* synthetic */ int c;
        final /* synthetic */ List d;
        final /* synthetic */ Function0 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(int i, List list, Function0 function0) {
            super(1);
            this.c = i;
            this.d = list;
            this.e = function0;
        }

        public final void a(List<MoreMenuItem> registeredMenuItems) {
            Intrinsics.checkParameterIsNotNull(registeredMenuItems, "registeredMenuItems");
            AbsMoreMenu.this.a(this.c, this.d, registeredMenuItems);
            this.e.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends MoreMenuItem> list) {
            a(list);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$q */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    public static final class q implements IAppletHandler.IAppletCallback {
        q() {
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onCancel() {
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onFailure() {
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onSuccess(JSONObject jSONObject) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$r */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class r extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<AbsMoreMenu>, Unit> {
        final /* synthetic */ Ref.ObjectRef c;
        final /* synthetic */ MoreMenuItem d;
        final /* synthetic */ String e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$r$a */
        /* JADX INFO: compiled from: AbsMoreMenu.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$r$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AbsMoreMenu.kt */
            public static final class BinderC0196a extends com.finogeeks.lib.applet.ipc.f.a {
                BinderC0196a() {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void a(int i, String str) {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void onCancel() {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void onSuccess(String str) {
                }
            }

            a() {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                String str = AbsMoreMenu.this.e;
                r rVar = r.this;
                receiver.a(str, (String) rVar.c.element, rVar.d.getId(), r.this.e, null, new BinderC0196a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
                a(hVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(Ref.ObjectRef objectRef, MoreMenuItem moreMenuItem, String str) {
            super(1);
            this.c = objectRef;
            this.d = moreMenuItem;
            this.e = str;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<AbsMoreMenu> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                AbsMoreMenu.this.getT().a("onRegisteredMoreMenuItemClicked", new a());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<AbsMoreMenu> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$s */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class s implements View.OnClickListener {
        s(com.finogeeks.lib.applet.p009page.view.f fVar) {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbsMoreMenu.this.j();
            AbsMoreMenu.this.f();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$t */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    static final class t implements View.OnClickListener {
        t(com.finogeeks.lib.applet.p009page.view.f fVar) {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbsMoreMenu.this.j();
            AbsMoreMenu.this.f();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$u */
    /* JADX INFO: compiled from: AbsMoreMenu.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class u extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$u$a */
        /* JADX INFO: compiled from: AbsMoreMenu.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<Context, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.a$u$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AbsMoreMenu.kt */
            static final class RunnableC0197a implements Runnable {
                RunnableC0197a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AbsMoreMenu.d(AbsMoreMenu.this).startAnimation(AbsMoreMenu.e(AbsMoreMenu.this));
                    AbsMoreMenu.b(AbsMoreMenu.this).start();
                }
            }

            a() {
                super(1);
            }

            public final void a(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                if (AbsMoreMenu.this.s) {
                    AbsMoreMenu.d(AbsMoreMenu.this).setTranslationY(10000.0f);
                    AbsMoreMenu.this.setVisibility(0);
                    AbsMoreMenu.this.postDelayed(new RunnableC0197a(), 50L);
                } else {
                    AbsMoreMenu.this.setVisibility(0);
                    AbsMoreMenu.d(AbsMoreMenu.this).startAnimation(AbsMoreMenu.e(AbsMoreMenu.this));
                    AbsMoreMenu.b(AbsMoreMenu.this).start();
                }
                AbsMoreMenu.this.s = false;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                a(context);
                return Unit.INSTANCE;
            }
        }

        u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Context context = AbsMoreMenu.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            com.finogeeks.lib.applet.modules.ext.d.a(context, new a());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsMoreMenu(AppHost appHost) {
        super(appHost.getL());
        Intrinsics.checkParameterIsNotNull(appHost, "appHost");
        this.t = appHost;
        this.b = appHost.getL();
        FinAppInfo c2 = appHost.getC();
        this.c = c2;
        this.d = appHost.getFinAppConfig();
        this.e = c2.getAppId();
        this.f = com.finogeeks.lib.applet.modules.ext.u.g(c2.getAppAvatar());
        this.q = LazyKt.lazy(new d());
        this.r = LazyKt.lazy(new c());
        this.s = true;
    }

    @JvmStatic
    public static final AbsMoreMenu a(AppHost appHost) {
        return w.a(appHost);
    }

    public static final /* synthetic */ ValueAnimator b(AbsMoreMenu absMoreMenu) {
        ValueAnimator valueAnimator = absMoreMenu.j;
        if (valueAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgValueAnimator");
        }
        return valueAnimator;
    }

    public static final /* synthetic */ LinearLayout d(AbsMoreMenu absMoreMenu) {
        LinearLayout linearLayout = absMoreMenu.l;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlContent");
        }
        return linearLayout;
    }

    public static final /* synthetic */ Animation e(AbsMoreMenu absMoreMenu) {
        Animation animation = absMoreMenu.h;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showAnimation");
        }
        return animation;
    }

    private final com.finogeeks.lib.applet.i.a.a getAppletDebugManager() {
        Lazy lazy = this.r;
        KProperty kProperty = v[1];
        return (com.finogeeks.lib.applet.i.a.a) lazy.getValue();
    }

    private final int getBackgroundColor() {
        Lazy lazy = this.q;
        KProperty kProperty = v[0];
        return ((Number) lazy.getValue()).intValue();
    }

    private final Boolean i() {
        PageCore pageCore;
        if (this.c.isGame()) {
            GameManager gameManagerB = GameManager.r.b(this.b);
            if (gameManagerB != null) {
                return gameManagerB.getM();
            }
        } else {
            Page pageR = this.t.r();
            if (pageR != null && (pageCore = pageR.getPageCore()) != null) {
                return pageCore.getA0();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        IScopeSettingHandler companion = IScopeSettingHandler.INSTANCE.getInstance(this.d.getScopeSettingHandlerClass());
        if (companion != null) {
            FinApplet finApplet = this.c.toFinApplet();
            Intrinsics.checkExpressionValueIsNotNull(finApplet, "finAppInfo.toFinApplet()");
            if (companion.customizeSettingPageOnAppletInfo(finApplet)) {
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                FinApplet finApplet2 = this.c.toFinApplet();
                Intrinsics.checkExpressionValueIsNotNull(finApplet2, "finAppInfo.toFinApplet()");
                companion.openCustomizeSettingPage(context, finApplet2);
                return;
            }
        }
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        String appId = this.e;
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        String appTitle = this.c.getAppTitle();
        Intrinsics.checkExpressionValueIsNotNull(appTitle, "finAppInfo.appTitle");
        MoreMenuHelper.goToSettingPage(context2, appId, appTitle);
    }

    private final void k() {
        if (Intrinsics.areEqual(this.c.getAppType(), "release")) {
            TextView textView = this.o;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAppType");
            }
            textView.setVisibility(8);
            TextView textView2 = this.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAppType");
            }
            textView2.setText("");
            return;
        }
        String appTypeText = this.c.getAppTypeText(getContext());
        if (appTypeText == null || StringsKt.isBlank(appTypeText)) {
            TextView textView3 = this.o;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAppType");
            }
            textView3.setVisibility(8);
            TextView textView4 = this.o;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAppType");
            }
            textView4.setText("");
            return;
        }
        TextView textView5 = this.o;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAppType");
        }
        textView5.setVisibility(0);
        TextView textView6 = this.o;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAppType");
        }
        textView6.setText(appTypeText);
    }

    private final void l() {
        if (this instanceof com.finogeeks.lib.applet.p009page.view.moremenu.h) {
            return;
        }
        com.finogeeks.lib.applet.p009page.view.f currentUsing = ((CapsuleView) this.b._$_findCachedViewById(R.id.capsuleView)).getCurrentUsing();
        TextView it = (TextView) a(R.id.tvUsing);
        if (currentUsing != null) {
            int i2 = com.finogeeks.lib.applet.p009page.view.moremenu.b.a[currentUsing.ordinal()];
            if (i2 == 1) {
                it.setBackgroundResource(R.drawable.fin_applet_using_location_bg);
                it.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this.b, R.drawable.fin_applet_more_menu_using_location), (Drawable) null, (Drawable) null, (Drawable) null);
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                it.setText(getContext().getString(R.string.fin_applet_more_menu_using_location));
                it.setVisibility(0);
                it.setOnClickListener(new s(currentUsing));
                return;
            }
            if (i2 == 2) {
                it.setBackgroundResource(R.drawable.fin_applet_using_record_bg);
                it.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this.b, R.drawable.fin_applet_more_menu_using_record), (Drawable) null, (Drawable) null, (Drawable) null);
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                it.setText(getContext().getString(R.string.fin_applet_more_menu_using_microphone));
                it.setVisibility(0);
                it.setOnClickListener(new t(currentUsing));
                return;
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        it.setBackground(null);
        it.setCompoundDrawables(null, null, null, null);
        it.setText("");
        it.setVisibility(8);
        it.setOnClickListener(null);
    }

    private final void m() throws JSONException {
        l();
        this.k = true;
        a(new u());
    }

    public View a(int i2) {
        if (this.u == null) {
            this.u = new HashMap();
        }
        View view = (View) this.u.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i2);
        this.u.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    public abstract void a(int i2, List<MoreMenuItem> list, List<MoreMenuItem> list2);

    protected abstract View b();

    /* JADX INFO: renamed from: getAppHost, reason: from getter */
    protected final AppHost getT() {
        return this.t;
    }

    protected int getContentBackgroundColor() {
        return ContextCompat.getColor(getContext(), R.color.fin_color_bg_more_menu_auto);
    }

    protected int getContentBackgroundResource() {
        return R.drawable.fin_applet_shape_more_menu;
    }

    protected RecyclerView.ItemDecoration getItemDecoration() {
        return new MoreMenuItemDecoration();
    }

    public abstract MenuInfo getMenuInfo$finapplet_release();

    public final void setMoreMenuListener(b moreMenuListener) {
        Intrinsics.checkParameterIsNotNull(moreMenuListener, "moreMenuListener");
        this.g = moreMenuListener;
    }

    private final JSONObject e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appTitle", this.c.getAppTitle());
        jSONObject.put("appAvatar", this.c.getAppAvatar());
        jSONObject.put("appId", this.c.getAppId());
        jSONObject.put("appType", this.c.getAppType());
        jSONObject.put("userId", this.c.getUserId());
        jSONObject.put("cryptInfo", this.c.getCryptInfo());
        JSONObject jSONObject2 = new JSONObject();
        WechatLoginInfo wechatLoginInfo = this.c.getWechatLoginInfo();
        if (wechatLoginInfo != null) {
            jSONObject2.put("phoneUrl", wechatLoginInfo.getPhoneUrl());
            jSONObject2.put("profileUrl", wechatLoginInfo.getProfileUrl());
            jSONObject2.put("wechatOriginId", wechatLoginInfo.getWechatOriginId());
        }
        jSONObject.put("wechatLoginInfo", jSONObject2);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        if (getVisibility() == 0) {
            this.k = true;
            LinearLayout linearLayout = this.l;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlContent");
            }
            Animation animation = this.i;
            if (animation == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hideAnimation");
            }
            linearLayout.startAnimation(animation);
            ValueAnimator valueAnimator = this.j;
            if (valueAnimator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgValueAnimator");
            }
            valueAnimator.reverse();
        }
    }

    private final void g() {
        int i2 = R.anim.fin_applet_more_menu_content_enter;
        int i3 = R.anim.fin_applet_more_menu_content_exit;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), i2);
        Intrinsics.checkExpressionValueIsNotNull(animationLoadAnimation, "AnimationUtils.loadAnima…ontext, showAnimationRes)");
        this.h = animationLoadAnimation;
        if (animationLoadAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showAnimation");
        }
        animationLoadAnimation.setAnimationListener(new i());
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), i3);
        Intrinsics.checkExpressionValueIsNotNull(animationLoadAnimation2, "AnimationUtils.loadAnima…ontext, hideAnimationRes)");
        this.i = animationLoadAnimation2;
        if (animationLoadAnimation2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hideAnimation");
        }
        animationLoadAnimation2.setAnimationListener(new j());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), 0, Integer.valueOf(getBackgroundColor()));
        valueAnimatorOfObject.addUpdateListener(new h());
        valueAnimatorOfObject.setDuration(300L);
        Intrinsics.checkExpressionValueIsNotNull(valueAnimatorOfObject, "ValueAnimator.ofObject(A…ation = 300\n            }");
        this.j = valueAnimatorOfObject;
    }

    private final boolean h() {
        PageCore pageCore;
        com.finogeeks.lib.applet.p009page.view.webview.h pageWebView;
        if (this.c.isGame()) {
            return GameManager.r.a(this.b).getF();
        }
        Page pageR = this.t.r();
        return Intrinsics.areEqual((Object) ((pageR == null || (pageCore = pageR.getPageCore()) == null || (pageWebView = pageCore.getPageWebView()) == null) ? null : Boolean.valueOf(pageWebView.a())), (Object) true);
    }

    public View c() {
        setVisibility(8);
        View viewB = b();
        viewB.findViewById(R.id.rlAboutApplet).setOnClickListener(new k());
        View viewFindViewById = viewB.findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "view.findViewById(R.id.ivAvatar)");
        this.m = (ImageView) viewFindViewById;
        FinAppConfig.UIConfig uiConfig = this.d.getUiConfig();
        ImageView imageView = this.m;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        Intrinsics.checkExpressionValueIsNotNull(uiConfig, "uiConfig");
        imageView.setBackgroundColor(uiConfig.getMoreMenuLogoConfig().backgroundColor);
        ImageView imageView2 = this.m;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        if (!(imageView2 instanceof RoundedImageView)) {
            imageView2 = null;
        }
        RoundedImageView roundedImageView = (RoundedImageView) imageView2;
        if (roundedImageView != null) {
            roundedImageView.setBorderColor(uiConfig.getMoreMenuLogoConfig().borderColor);
            Context context = roundedImageView.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            roundedImageView.setBorderWidth(com.finogeeks.lib.applet.modules.ext.m.a(context, uiConfig.getMoreMenuLogoConfig().borderWidth));
            Context context2 = roundedImageView.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            roundedImageView.setCornerRadius(com.finogeeks.lib.applet.modules.ext.m.a(context2, uiConfig.getMoreMenuLogoConfig().borderCornerRadius));
        }
        View viewFindViewById2 = viewB.findViewById(R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "view.findViewById(R.id.tvTitle)");
        this.n = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewB.findViewById(R.id.tvAppType);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "view.findViewById(R.id.tvAppType)");
        this.o = (TextView) viewFindViewById3;
        k();
        View viewFindViewById4 = viewB.findViewById(R.id.tvCancel);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "view.findViewById(R.id.tvCancel)");
        this.p = viewFindViewById4;
        if (viewFindViewById4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        }
        viewFindViewById4.setOnClickListener(new l());
        LinearLayout linearLayout = (LinearLayout) viewB.findViewById(R.id.rlContent);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "view.rlContent");
        this.l = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlContent");
        }
        linearLayout.setBackgroundResource(getContentBackgroundResource());
        LinearLayout linearLayout2 = this.l;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlContent");
        }
        linearLayout2.setOnClickListener(null);
        setOnClickListener(new m());
        return viewB;
    }

    protected void d() {
        a();
        AboutAppletHandler companion = AboutAppletHandler.INSTANCE.getInstance(this.d.getAboutAppletHandlerClass());
        if (companion != null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            if (companion.goToAboutPage(context, this.c)) {
                return;
            }
        }
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        String appId = this.e;
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        MoreMenuHelper.goToAboutPage(context2, appId);
    }

    private final void b(int i2, Function0<Unit> function0) throws JSONException {
        a(i2, function0);
    }

    private final void b(Function1<? super List<MoreMenuItem>, Unit> function1) throws JSONException {
        CapsuleHandler capsuleHandler = FinAppProcessClient.INSTANCE.getCapsuleHandler();
        boolean zA = com.finogeeks.lib.applet.utils.o.a.a(capsuleHandler, "getRegisteredMoreMenuItems");
        if (capsuleHandler != null && zA) {
            FinAppHomeActivity f0 = this.t.getL();
            String appId = this.e;
            Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
            List<MoreMenuItem> registeredMoreMenuItems = capsuleHandler.getRegisteredMoreMenuItems(f0, appId);
            FLog.d$default("AbsMoreMenu", "CapsuleHandler---registeredMenuItems : " + registeredMoreMenuItems, null, 4, null);
            if (registeredMoreMenuItems == null) {
                registeredMoreMenuItems = CollectionsKt.emptyList();
            }
            a((List<MenuInfoItem>) null, registeredMoreMenuItems, function1);
            return;
        }
        this.t.a("getRegisteredMoreMenuItems", new e(function1));
    }

    private final void a(Function0<Unit> function0) throws JSONException {
        if (StringsKt.isBlank(this.f)) {
            ImageView imageView = this.m;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            }
            imageView.setVisibility(8);
        } else {
            ImageView imageView2 = this.m;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            }
            imageView2.setVisibility(0);
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            ImageView imageView3 = this.m;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            }
            ImageLoaderKt.loadImage(context, imageView3, this.f);
        }
        TextView textView = this.n;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        }
        textView.setText(com.finogeeks.lib.applet.modules.ext.u.g(this.c.getAppTitle()));
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        b(ContextKt.screenOrientation(context2), function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, java.lang.String] */
    private final void a(int i2, Function0<Unit> function0) throws JSONException {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String string;
        String str;
        String string2;
        String str2;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList = new ArrayList();
        n nVar = new n(i2, arrayList, function0);
        FinAppConfig.UIConfig uiConfig = this.d.getUiConfig();
        boolean z = (uiConfig != null ? uiConfig.getMoreMenuStyle() : -1) == 1;
        FinAppConfig.UIConfig uiConfig2 = this.d.getUiConfig();
        if (!Intrinsics.areEqual((Object) (uiConfig2 != null ? Boolean.valueOf(uiConfig2.isHideShareAppletMenu()) : null), (Object) true) && (this.c.isOfflineWeb() || h())) {
            if (z) {
                i11 = R.drawable.fin_applet_more_menu_item_share_applet;
            } else {
                i11 = R.drawable.fin_applet_more_menu_item_share_applet_auto;
            }
            String string3 = getContext().getString(R.string.fin_applet_more_menu_share_applet);
            Intrinsics.checkExpressionValueIsNotNull(string3, "context.getString(R.stri…t_more_menu_share_applet)");
            arrayList.add(new MoreMenuItem("internalShare", i11, string3, false, 8, (DefaultConstructorMarker) null));
        }
        FinAppConfig.UIConfig uiConfig3 = this.d.getUiConfig();
        if (!Intrinsics.areEqual((Object) (uiConfig3 != null ? Boolean.valueOf(uiConfig3.isHideSettingMenu()) : null), (Object) true)) {
            if (z) {
                i10 = R.drawable.fin_applet_more_menu_item_setting;
            } else {
                i10 = R.drawable.fin_applet_more_menu_item_setting_auto;
            }
            String string4 = getContext().getString(R.string.fin_applet_more_menu_setting);
            Intrinsics.checkExpressionValueIsNotNull(string4, "context.getString(R.stri…applet_more_menu_setting)");
            arrayList.add(new MoreMenuItem("internalSetting", i10, string4, false, 8, (DefaultConstructorMarker) null));
        }
        FinAppConfig.UIConfig uiConfig4 = this.d.getUiConfig();
        if (!Intrinsics.areEqual((Object) (uiConfig4 != null ? Boolean.valueOf(uiConfig4.isHideRefreshMenu()) : null), (Object) true)) {
            if (z) {
                i9 = R.drawable.fin_applet_more_menu_item_refresh_normal;
            } else {
                i9 = R.drawable.fin_applet_more_menu_item_refresh_normal_auto;
            }
            arrayList.add(new MoreMenuItem("internalRestart", i9, com.finogeeks.lib.applet.modules.ext.u.a(getContext().getString(R.string.fin_applet_more_menu_refresh), null, 1, null), false, 8, (DefaultConstructorMarker) null));
        }
        if (!this.c.isOfflineWeb()) {
            FinAppConfig.UIConfig uiConfig5 = this.d.getUiConfig();
            Intrinsics.checkExpressionValueIsNotNull(uiConfig5, "finAppConfig.uiConfig");
            if (!uiConfig5.isHideDebugMenu() && (!Intrinsics.areEqual(this.c.getAppType(), "release"))) {
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                if (com.finogeeks.lib.applet.i.a.c.a(context, this.d, this.c)) {
                    string2 = getContext().getString(R.string.fat_close_debug);
                    Intrinsics.checkExpressionValueIsNotNull(string2, "context.getString(R.string.fat_close_debug)");
                    str2 = "internalCloseDebug";
                } else {
                    string2 = getContext().getString(R.string.fat_open_debug);
                    Intrinsics.checkExpressionValueIsNotNull(string2, "context.getString(R.string.fat_open_debug)");
                    str2 = "internalOpenDebug";
                }
                String str3 = string2;
                String str4 = str2;
                if (z) {
                    i8 = R.drawable.fin_applet_more_menu_item_debug;
                } else {
                    i8 = R.drawable.fin_applet_more_menu_item_debug_auto;
                }
                arrayList.add(new MoreMenuItem(str4, i8, str3, false, 8, (DefaultConstructorMarker) null));
            }
        }
        Boolean boolA = AppletFavoriteManager.c.a().a(this.d.getUserId(), this.e);
        if (!this.c.isLocalApplet() && Intrinsics.areEqual(this.c.getAppType(), "release") && boolA != null) {
            FinAppConfig.UIConfig uiConfig6 = this.d.getUiConfig();
            if (!Intrinsics.areEqual((Object) (uiConfig6 != null ? Boolean.valueOf(uiConfig6.isHideFavoriteMenu()) : null), (Object) true)) {
                if (boolA.booleanValue()) {
                    if (z) {
                        i7 = R.drawable.fin_applet_more_menu_item_cancel_favorite;
                    } else {
                        i7 = R.drawable.fin_applet_more_menu_item_cancel_favorite_auto;
                    }
                } else if (z) {
                    i7 = R.drawable.fin_applet_more_menu_item_favorite;
                } else {
                    i7 = R.drawable.fin_applet_more_menu_item_favorite_auto;
                }
                int i12 = i7;
                if (boolA.booleanValue()) {
                    string = getContext().getString(R.string.fin_applet_more_menu_cancel_favorite);
                    Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…ore_menu_cancel_favorite)");
                    str = "internalCancelFavorite";
                } else {
                    string = getContext().getString(R.string.fin_applet_more_menu_favorite);
                    Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…pplet_more_menu_favorite)");
                    str = "internalFavorite";
                }
                arrayList.add(new MoreMenuItem(str, i12, string, false, 8, (DefaultConstructorMarker) null));
            }
        }
        FinAppConfig.UIConfig uiConfig7 = this.d.getUiConfig();
        if (!Intrinsics.areEqual((Object) (uiConfig7 != null ? Boolean.valueOf(uiConfig7.isHideAddToDesktopMenu()) : null), (Object) true)) {
            String shortcutHandlerClass = this.d.getShortcutHandlerClass();
            if (!(shortcutHandlerClass == null || shortcutHandlerClass.length() == 0) || (!this.c.isLocalApplet() && Intrinsics.areEqual(this.c.getAppType(), "release"))) {
                if (z) {
                    i6 = R.drawable.fin_applet_more_menu_item_desktop;
                } else {
                    i6 = R.drawable.fin_applet_more_menu_item_desktop_auto;
                }
                String string5 = getContext().getString(R.string.fin_applet_more_menu_desktop);
                Intrinsics.checkExpressionValueIsNotNull(string5, "context.getString(R.stri…applet_more_menu_desktop)");
                arrayList.add(new MoreMenuItem("internalAddToDesktop", i6, string5, false, 8, (DefaultConstructorMarker) null));
            }
        }
        FinAppConfig.UIConfig uiConfig8 = this.d.getUiConfig();
        if (!Intrinsics.areEqual((Object) (uiConfig8 != null ? Boolean.valueOf(uiConfig8.isHideFeedbackAndComplaints()) : null), (Object) true)) {
            if (z) {
                i5 = R.drawable.fin_applet_more_menu_item_feedback;
            } else {
                i5 = R.drawable.fin_applet_more_menu_item_feedback_auto;
            }
            String string6 = getContext().getString(R.string.fin_applet_more_menu_feedback_and_complaint);
            Intrinsics.checkExpressionValueIsNotNull(string6, "context.getString(R.stri…u_feedback_and_complaint)");
            arrayList.add(new MoreMenuItem("internalFeedback", i5, string6, false, 8, (DefaultConstructorMarker) null));
        }
        FinAppConfig.UIConfig uiConfig9 = this.d.getUiConfig();
        Intrinsics.checkExpressionValueIsNotNull(uiConfig9, "finAppConfig.uiConfig");
        if (!uiConfig9.isHideClearCacheMenu()) {
            if (z) {
                i4 = R.drawable.fin_applet_more_menu_item_clean_cache;
            } else {
                i4 = R.drawable.fin_applet_more_menu_item_clean_cache_auto;
            }
            String string7 = getContext().getString(R.string.fat_clear_cache);
            Intrinsics.checkExpressionValueIsNotNull(string7, "context.getString(R.string.fat_clear_cache)");
            arrayList.add(new MoreMenuItem("internalClearCache", i4, string7, false, 8, (DefaultConstructorMarker) null));
        }
        FinAppConfig.UIConfig uiConfig10 = this.d.getUiConfig();
        if (!Intrinsics.areEqual((Object) (uiConfig10 != null ? Boolean.valueOf(uiConfig10.isHideForwardMenu()) : null), (Object) true) && !this.c.isOfflineWeb() && h()) {
            FinAppConfig.UIConfig uiConfig11 = this.d.getUiConfig();
            int i13 = (com.finogeeks.lib.applet.modules.ext.h.a(uiConfig11 != null ? Boolean.valueOf(uiConfig11.isHideShareAppletMenu()) : null) && (arrayList.isEmpty() ^ true)) ? 1 : 0;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            FinAppConfig.UIConfig uiConfig12 = this.d.getUiConfig();
            objectRef.element = uiConfig12 != null ? uiConfig12.getForwadMenuTitle() : 0;
            if (((String) objectRef.element) == null) {
                objectRef.element = getContext().getString(R.string.fin_applet_more_menu_forward);
            }
            Ref.IntRef intRef = new Ref.IntRef();
            FinAppConfig.UIConfig uiConfig13 = this.d.getUiConfig();
            intRef.element = uiConfig13 != null ? uiConfig13.getForwardMenuImageRes() : 0;
            if (intRef.element == 0) {
                if (z) {
                    i3 = R.drawable.fin_applet_more_menu_item_forward;
                } else {
                    i3 = R.drawable.fin_applet_more_menu_item_forward_auto;
                }
                intRef.element = i3;
            }
            Boolean boolI = i();
            if (Intrinsics.areEqual((Object) boolI, (Object) true)) {
                arrayList.add(i13, new MoreMenuItem("internalForward", intRef.element, (String) objectRef.element, false, 8, (DefaultConstructorMarker) null));
                nVar.invoke2();
                return;
            } else {
                if (Intrinsics.areEqual((Object) boolI, (Object) false)) {
                    arrayList.add(i13, new MoreMenuItem("internalForward", intRef.element, (String) objectRef.element, false));
                    nVar.invoke2();
                    return;
                }
                AppHost appHost = this.t;
                b bVar = this.g;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("moreMenuListener");
                }
                appHost.sendToServiceJSBridge("onShareAppMessage", "{\"isCheck\":true}", Integer.valueOf(bVar.b()), new o(arrayList, i13, intRef, objectRef, nVar));
                return;
            }
        }
        nVar.invoke2();
    }

    public void b(int i2) {
        f();
        g();
        LinearLayout linearLayout = this.l;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlContent");
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        if (ContextKt.isTablet(context)) {
            com.finogeeks.lib.applet.main.f b2 = this.t.getB();
            String str = b2 != null ? b2.f : null;
            if (!Intrinsics.areEqual(str, AppConfig.PAGE_ORIENTATION_LANDSCAPE) && (!Intrinsics.areEqual(str, "auto") || i2 != 2)) {
                layoutParams.width = -1;
            } else {
                Context context2 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                layoutParams.width = com.finogeeks.lib.applet.modules.ext.m.a(context2, TypedValues.CycleType.TYPE_EASING);
            }
        } else if (i2 != 1 && !this.d.isFloatMode()) {
            Context context3 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context3, "context");
            layoutParams.width = ContextKt.windowHeight(context3);
        } else {
            layoutParams.width = -1;
        }
        layoutParams.height = -2;
        LinearLayout linearLayout2 = this.l;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlContent");
        }
        linearLayout2.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, List<MoreMenuItem> list, Function0<Unit> function0) throws JSONException {
        a(new p(i2, list, function0));
    }

    public void a(Function1<? super List<MoreMenuItem>, Unit> onRegisteredMenuItemsLoaded) throws JSONException {
        Intrinsics.checkParameterIsNotNull(onRegisteredMenuItemsLoaded, "onRegisteredMenuItemsLoaded");
        MenuInfo menuInfo$finapplet_release = getMenuInfo$finapplet_release();
        FLog.d$default("AbsMoreMenu", "getRegisteredMoreMenuItems serverMenuInfo : " + menuInfo$finapplet_release, null, 4, null);
        if (menuInfo$finapplet_release == null) {
            b(onRegisteredMenuItemsLoaded);
        } else {
            a(menuInfo$finapplet_release.getList(), onRegisteredMenuItemsLoaded);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MoreMenuItem> a(List<MenuInfoItem> list, List<MoreMenuItem> list2) {
        Object next;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuInfoItem menuInfoItem = list.get(i2);
            if (menuInfoItem != null) {
                Iterator<T> it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((MoreMenuItem) next).getId(), menuInfoItem.getId()));
                MoreMenuItem moreMenuItem = (MoreMenuItem) next;
                if (moreMenuItem != null) {
                    String name = menuInfoItem.getName();
                    if (name == null || StringsKt.isBlank(name)) {
                        name = moreMenuItem.getTitle();
                    }
                    arrayList.add(new MoreMenuItem(moreMenuItem.getId(), name, com.finogeeks.lib.applet.modules.ext.u.g(menuInfoItem.getImage()), moreMenuItem.getIcon(), menuInfoItem.getDarkImage(), moreMenuItem.getType(), moreMenuItem.isEnable()));
                }
            }
        }
        return arrayList;
    }

    public final void a(List<MenuInfoItem> list, Function1<? super List<MoreMenuItem>, Unit> onRegisteredMenuItemsLoaded) throws JSONException {
        Intrinsics.checkParameterIsNotNull(onRegisteredMenuItemsLoaded, "onRegisteredMenuItemsLoaded");
        FLog.d$default("AbsMoreMenu", "getRegisteredMoreMenuItemsOnMenuInfoExist menuInfoItems : " + list, null, 4, null);
        if (list == null || list.isEmpty()) {
            onRegisteredMenuItemsLoaded.invoke(CollectionsKt.emptyList());
            return;
        }
        CapsuleHandler capsuleHandler = FinAppProcessClient.INSTANCE.getCapsuleHandler();
        boolean zA = com.finogeeks.lib.applet.utils.o.a.a(capsuleHandler, "getRegisteredMoreMenuItems");
        if (capsuleHandler != null && zA) {
            FinAppHomeActivity f0 = this.t.getL();
            String appId = this.e;
            Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
            List<MoreMenuItem> registeredMoreMenuItems = capsuleHandler.getRegisteredMoreMenuItems(f0, appId);
            FLog.d$default("AbsMoreMenu", "CapsuleHandler---registeredMenuItems : " + registeredMoreMenuItems, null, 4, null);
            if (registeredMoreMenuItems == null || registeredMoreMenuItems.isEmpty()) {
                onRegisteredMenuItemsLoaded.invoke(CollectionsKt.emptyList());
                return;
            } else {
                a(list, registeredMoreMenuItems, onRegisteredMenuItemsLoaded);
                return;
            }
        }
        this.t.a("getRegisteredMoreMenuItems", new f(onRegisteredMenuItemsLoaded, list));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:69:0x0134  */
    /* JADX WARN: Code duplicated, block: B:72:0x0154  */
    /* JADX WARN: Code duplicated, block: B:75:0x0176  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:97:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r0.equals("internalFavorite") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        if (r0.equals("internalCancelFavorite") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
    
        com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenuHelper.INSTANCE.changeAppletFavoriteState$finapplet_release(r14.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009b, code lost:
    
        if (r0.equals("internalCloseDebug") != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a4, code lost:
    
        if (r0.equals("internalOpenDebug") != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a6, code lost:
    
        com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenuHelper.INSTANCE.setEnableAppletDebug$finapplet_release(r14.b, !getAppletDebugManager().a());
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0154, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void a(com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenuItem r15) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu.a(com.finogeeks.lib.applet.page.view.moremenu.MoreMenuItem):void");
    }

    public final void a() {
        if (this.k) {
            return;
        }
        if (getVisibility() != 0) {
            m();
        } else {
            f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(List<MenuInfoItem> list, List<MoreMenuItem> registeredMenuItems, Function1<? super List<MoreMenuItem>, Unit> onRegisteredMenuItemsLoaded) throws JSONException {
        List listA;
        List listA2;
        Intrinsics.checkParameterIsNotNull(registeredMenuItems, "registeredMenuItems");
        Intrinsics.checkParameterIsNotNull(onRegisteredMenuItemsLoaded, "onRegisteredMenuItemsLoaded");
        List arrayList = new ArrayList();
        for (Object obj : registeredMenuItems) {
            if (((MoreMenuItem) obj).getType() == MoreMenuType.COMMON) {
                arrayList.add(obj);
            }
        }
        if (this.c.isOfflineWeb()) {
            if (list != null && (listA2 = a(list, (List<MoreMenuItem>) arrayList)) != null) {
                arrayList = listA2;
            }
            onRegisteredMenuItemsLoaded.invoke(arrayList);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : registeredMenuItems) {
            if (((MoreMenuItem) obj2).getType() == MoreMenuType.ON_MINI_PROGRAM) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            if (list != null && (listA = a(list, (List<MoreMenuItem>) arrayList)) != null) {
                arrayList = listA;
            }
            onRegisteredMenuItemsLoaded.invoke(arrayList);
            return;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((MoreMenuItem) it.next()).getId());
        }
        FLog.d$default("AbsMoreMenu", "checkMenus onMiniProgram MenuIds:" + arrayList3, null, 4, null);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        MoreMenuHelper moreMenuHelper = MoreMenuHelper.INSTANCE;
        FinAppHomeActivity finAppHomeActivity = this.b;
        b bVar = this.g;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreMenuListener");
        }
        moreMenuHelper.checkMenus$finapplet_release(finAppHomeActivity, Integer.valueOf(bVar.b()), arrayList3, new g(arrayList2, arrayList4, registeredMenuItems, list, onRegisteredMenuItemsLoaded));
    }
}
