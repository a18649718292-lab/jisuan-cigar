package com.finogeeks.lib.applet.modules.feedback;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.SafetyApi;
import com.finogeeks.lib.applet.appletdir.AppletStoreDirProvider;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.feedback.utils.ImageHandler;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoaderKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerData;
import com.finogeeks.lib.applet.netdisk.NetDiskManager;
import com.finogeeks.lib.applet.netdisk.UploadResponse;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import com.finogeeks.lib.applet.p012rest.model.FeedbackReq;
import com.finogeeks.lib.applet.utils.u0;
import com.finogeeks.lib.applet.widget.LoadingDialog;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0088\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J!\u0010&\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001bH\u0002¢\u0006\u0004\b(\u0010\u001dJ\u0019\u0010*\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020#H\u0002¢\u0006\u0004\b*\u0010+J7\u00102\u001a\u00020\u00042\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u0010/\u001a\u00020\u00062\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020#\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020#00H\u0002¢\u0006\u0004\b4\u00105R\u0014\u00106\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00108\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010JR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010NR\u0014\u0010S\u001a\u00020P8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u001d\u0010V\u001a\u0004\u0018\u00010P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010<\u001a\u0004\bU\u0010RR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001e0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u001b\u0010v\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010<\u001a\u0004\bt\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010AR\u0016\u0010{\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010DR\u0016\u0010|\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010DR\u0016\u0010}\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010DR\u0016\u0010~\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010DR\u0016\u0010\u007f\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u007f\u0010DR\u0018\u0010\u0080\u0001\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010DR\u0018\u0010\u0081\u0001\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010DR\u0018\u0010\u0082\u0001\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010DR\u0018\u0010\u0083\u0001\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010DR\u0018\u0010\u0084\u0001\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010AR(\u0010\u0086\u0001\u001a\u0011\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u0089\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/modules/feedback/FeedBackSubmitActivity;", "Lcom/finogeeks/lib/applet/modules/feedback/FeedBackBaseActivity;", "<init>", "()V", "", "initView", "", "textId", "showLoadingDialog", "(I)V", "dismissLoadingDialog", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "chooseImg", "configView", "getData", "getImgCount", "()I", "", "isNeedUploadLog", "()Z", "Lcom/finogeeks/lib/applet/modules/feedback/FeedbackQuestionImg;", "it", "previewImg", "(Lcom/finogeeks/lib/applet/modules/feedback/FeedbackQuestionImg;)V", "setImgCount", "", NotificationCompat.CATEGORY_MESSAGE, "gravity", "showToast", "(Ljava/lang/String;I)V", "showUploadLogConfig", "xLogId", "submitFeedback", "(Ljava/lang/String;)V", "", "Ljava/io/File;", "files", "index", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "callback", "uploadImages", "(Ljava/util/List;ILcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "uploadZipFile", "(Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "MAX_IMG_COUNT", "I", "addImg", "Lcom/finogeeks/lib/applet/modules/feedback/FeedbackQuestionImg;", "Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig$delegate", "Lkotlin/Lazy;", "getAppConfig", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "appId", "Ljava/lang/String;", "Landroid/widget/TextView;", "btnSubmit", "Landroid/widget/TextView;", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callBack", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "Landroid/widget/CheckBox;", "cb_allow", "Landroid/widget/CheckBox;", "cb_log", "Landroid/widget/EditText;", "et_contact", "Landroid/widget/EditText;", "et_content", "Lcom/finogeeks/lib/applet/main/FinContext;", "getFinContext", "()Lcom/finogeeks/lib/applet/main/FinContext;", "finContext", "finContextOrNull$delegate", "getFinContextOrNull", "finContextOrNull", "Lcom/finogeeks/lib/applet/modules/feedback/utils/ImageHandler;", "imageHandler", "Lcom/finogeeks/lib/applet/modules/feedback/utils/ImageHandler;", "", "imgs", "Ljava/util/List;", "isSubmitting", "Z", "Landroid/widget/ImageView;", "iv_app_icon", "Landroid/widget/ImageView;", "Landroid/view/View;", "ll_allow_platform", "Landroid/view/View;", "ll_app_info", "Lcom/finogeeks/lib/applet/widget/LoadingDialog;", "loadingDialog", "Lcom/finogeeks/lib/applet/widget/LoadingDialog;", "Lcom/finogeeks/lib/applet/externallib/multitype/MultiTypeAdapter;", "mAdapter", "Lcom/finogeeks/lib/applet/externallib/multitype/MultiTypeAdapter;", "Lcom/finogeeks/lib/applet/page/view/NavigationBar;", "navigationBar", "Lcom/finogeeks/lib/applet/page/view/NavigationBar;", "Landroidx/recyclerview/widget/RecyclerView;", "rv_question_imgs", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;", "storeDirProvider$delegate", "getStoreDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;", "storeDirProvider", "Lcom/finogeeks/lib/applet/modules/feedback/FeedbackQuestionType;", "subType", "Lcom/finogeeks/lib/applet/modules/feedback/FeedbackQuestionType;", "subTypeName", "tv_app_name", "tv_com_desc", "tv_combine_hint", "tv_contact_count", "tv_content_count", "tv_img_count", "tv_img_title", "tv_subtype_title", "tv_type_title", "type", "Landroid/os/AsyncTask;", "uploadTask", "Landroid/os/AsyncTask;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FeedBackSubmitActivity extends FeedBackBaseActivity {
    static final /* synthetic */ KProperty[] O = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FeedBackSubmitActivity.class), "finContextOrNull", "getFinContextOrNull()Lcom/finogeeks/lib/applet/main/FinContext;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FeedBackSubmitActivity.class), "appConfig", "getAppConfig()Lcom/finogeeks/lib/applet/config/AppConfig;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FeedBackSubmitActivity.class), "storeDirProvider", "getStoreDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;"))};
    private com.finogeeks.lib.applet.modules.feedback.c B;
    private final com.finogeeks.lib.applet.modules.feedback.b C;
    private final List<com.finogeeks.lib.applet.modules.feedback.b> D;
    private ImageHandler E;
    private final int F;
    private boolean G;
    private final Lazy H;
    private final Lazy I;
    private final Lazy J;
    private LoadingDialog K;
    private AsyncTask<?, ?, ?> L;
    private ICallback M;
    private HashMap N;
    private NavigationBar e;
    private RecyclerView f;
    private TextView g;
    private View h;
    private View i;
    private ImageView j;
    private TextView k;
    private TextView l;
    private EditText m;
    private TextView n;
    private TextView o;
    private TextView p;
    private EditText q;
    private TextView r;
    private CheckBox s;
    private TextView t;
    private TextView u;
    private TextView v;
    private CheckBox w;
    private String y;
    private String z;
    private final com.finogeeks.lib.applet.f.b.e x = new com.finogeeks.lib.applet.f.b.e();
    private String A = "";

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    static final class b extends Lambda implements Function0<AppConfig> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppConfig invoke() {
            FinContext finContext = FinAppEnv.INSTANCE.getFinContext(FeedBackSubmitActivity.e(FeedBackSubmitActivity.this));
            AppConfig appConfig = finContext != null ? finContext.getAppConfig() : null;
            if (appConfig == null) {
                Intrinsics.throwNpe();
            }
            return appConfig;
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    public static final class c extends com.finogeeks.lib.applet.modules.feedback.utils.a {
        c(Context context, int i) {
            super(context, i);
        }

        @Override // com.finogeeks.lib.applet.modules.feedback.utils.a
        public void a(List<com.finogeeks.lib.applet.modules.feedback.utils.b> files, boolean z) throws IOException {
            Intrinsics.checkParameterIsNotNull(files, "files");
            if (z) {
                FeedBackSubmitActivity feedBackSubmitActivity = FeedBackSubmitActivity.this;
                String string = feedBackSubmitActivity.getString(R.string.fin_applet_fdbk_report_img_choose_limit);
                Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_a…_report_img_choose_limit)");
                FeedBackSubmitActivity.a(feedBackSubmitActivity, string, 0, 2, null);
            }
            if (!z && (!(files instanceof Collection) || !files.isEmpty())) {
                Iterator<T> it = files.iterator();
                while (it.hasNext()) {
                    if (((com.finogeeks.lib.applet.modules.feedback.utils.b) it.next()).b()) {
                        FeedBackSubmitActivity feedBackSubmitActivity2 = FeedBackSubmitActivity.this;
                        String string2 = feedBackSubmitActivity2.getString(R.string.fin_applet_fdbk_report_four_most_one_10mb);
                        Intrinsics.checkExpressionValueIsNotNull(string2, "getString(R.string.fin_a…eport_four_most_one_10mb)");
                        FeedBackSubmitActivity.a(feedBackSubmitActivity2, string2, 0, 2, null);
                        break;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : files) {
                if (!((com.finogeeks.lib.applet.modules.feedback.utils.b) obj).b()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((com.finogeeks.lib.applet.modules.feedback.utils.b) it2.next()).a());
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            FeedBackSubmitActivity.this.showLoadingDialog(R.string.fin_applet_fdbk_report_img_uploading);
            FeedBackSubmitActivity.a(FeedBackSubmitActivity.this, arrayList2, 0, null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.modules.feedback.utils.a
        public void a(JSONObject result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/finogeeks/lib/applet/modules/ext/ViewKt$clickWithTrigger$1"}, k = 3, mv = {1, 1, 16})
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View b;
        final /* synthetic */ long c;
        final /* synthetic */ FeedBackSubmitActivity d;

        /* JADX INFO: compiled from: View.kt */
        public static final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                d.this.b.setClickable(true);
            }
        }

        public d(View view, long j, FeedBackSubmitActivity feedBackSubmitActivity) {
            this.b = view;
            this.c = j;
            this.d = feedBackSubmitActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            this.b.setClickable(false);
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            FeedBackSubmitActivity feedBackSubmitActivity = this.d;
            IntentsKt.e(feedBackSubmitActivity, FeedBackSubmitActivity.e(feedBackSubmitActivity));
            this.b.postDelayed(new a(), this.c);
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/finogeeks/lib/applet/modules/ext/ViewKt$clickWithTrigger$1"}, k = 3, mv = {1, 1, 16})
    public static final class e implements View.OnClickListener {
        final /* synthetic */ View b;
        final /* synthetic */ long c;
        final /* synthetic */ FeedBackSubmitActivity d;

        /* JADX INFO: compiled from: View.kt */
        public static final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                e.this.b.setClickable(true);
            }
        }

        /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
        public static final class b extends FinSimpleCallback<String> {
            b() {
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(String result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                super.onSuccess(result);
                e.this.d.a(result);
            }
        }

        public e(View view, long j, FeedBackSubmitActivity feedBackSubmitActivity) {
            this.b = view;
            this.c = j;
            this.d = feedBackSubmitActivity;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x007e  */
        /* JADX WARN: Code duplicated, block: B:19:0x0092  */
        /* JADX WARN: Code duplicated, block: B:20:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:22:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:23:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:28:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:29:0x00dd  */
        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            this.b.setClickable(false);
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            String strP = FeedBackSubmitActivity.p(this.d);
            int iHashCode = strP.hashCode();
            if (iHashCode != -1927701418) {
                if (iHashCode == 332244113 && strP.equals("proSuggestion")) {
                    if (FeedBackSubmitActivity.h(this.d).getText().toString().length() < 10) {
                        FeedBackSubmitActivity feedBackSubmitActivity = this.d;
                        String string = feedBackSubmitActivity.getString(R.string.fin_applet_fdbk_report_suggestion_not_less_than_10_words);
                        Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_a…n_not_less_than_10_words)");
                        FeedBackSubmitActivity.a(feedBackSubmitActivity, string, 0, 2, null);
                    } else if (!this.d.G) {
                        this.d.G = true;
                        if (this.d.j()) {
                            this.d.a(new b());
                        } else {
                            FeedBackSubmitActivity.a(this.d, (String) null, 1, (Object) null);
                        }
                    }
                } else if (FeedBackSubmitActivity.h(this.d).getText().toString().length() == 0) {
                    FeedBackSubmitActivity feedBackSubmitActivity2 = this.d;
                    String string2 = feedBackSubmitActivity2.getString(R.string.fin_applet_fdbk_report_content_hint);
                    Intrinsics.checkExpressionValueIsNotNull(string2, "getString(R.string.fin_a…fdbk_report_content_hint)");
                    FeedBackSubmitActivity.a(feedBackSubmitActivity2, string2, 0, 2, null);
                } else if (this.d.h() < 1) {
                    FeedBackSubmitActivity feedBackSubmitActivity3 = this.d;
                    String string3 = feedBackSubmitActivity3.getString(R.string.fin_applet_fdbk_report_need_evidence_img);
                    Intrinsics.checkExpressionValueIsNotNull(string3, "getString(R.string.fin_a…report_need_evidence_img)");
                    FeedBackSubmitActivity.a(feedBackSubmitActivity3, string3, 0, 2, null);
                } else if (!this.d.G) {
                    this.d.G = true;
                    if (this.d.j()) {
                        this.d.a(new b());
                    } else {
                        FeedBackSubmitActivity.a(this.d, (String) null, 1, (Object) null);
                    }
                }
            } else if (strP.equals("dysfunction")) {
                if (FeedBackSubmitActivity.h(this.d).getText().toString().length() < 10) {
                    FeedBackSubmitActivity feedBackSubmitActivity4 = this.d;
                    String string4 = feedBackSubmitActivity4.getString(R.string.fin_applet_fdbk_report_description_not_less_than_10_words);
                    Intrinsics.checkExpressionValueIsNotNull(string4, "getString(R.string.fin_a…n_not_less_than_10_words)");
                    FeedBackSubmitActivity.a(feedBackSubmitActivity4, string4, 0, 2, null);
                } else if (!this.d.G) {
                    this.d.G = true;
                    if (this.d.j()) {
                        this.d.a(new b());
                    } else {
                        FeedBackSubmitActivity.a(this.d, (String) null, 1, (Object) null);
                    }
                }
            } else if (FeedBackSubmitActivity.h(this.d).getText().toString().length() == 0) {
                FeedBackSubmitActivity feedBackSubmitActivity5 = this.d;
                String string5 = feedBackSubmitActivity5.getString(R.string.fin_applet_fdbk_report_content_hint);
                Intrinsics.checkExpressionValueIsNotNull(string5, "getString(R.string.fin_a…fdbk_report_content_hint)");
                FeedBackSubmitActivity.a(feedBackSubmitActivity5, string5, 0, 2, null);
            } else if (this.d.h() < 1) {
                FeedBackSubmitActivity feedBackSubmitActivity6 = this.d;
                String string6 = feedBackSubmitActivity6.getString(R.string.fin_applet_fdbk_report_need_evidence_img);
                Intrinsics.checkExpressionValueIsNotNull(string6, "getString(R.string.fin_a…report_need_evidence_img)");
                FeedBackSubmitActivity.a(feedBackSubmitActivity6, string6, 0, 2, null);
            } else if (!this.d.G) {
                this.d.G = true;
                if (this.d.j()) {
                    this.d.a(new b());
                } else {
                    FeedBackSubmitActivity.a(this.d, (String) null, 1, (Object) null);
                }
            }
            this.b.postDelayed(new a(), this.c);
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    static final class f extends Lambda implements Function1<com.finogeeks.lib.applet.modules.feedback.b, Unit> {
        f() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.modules.feedback.b it) throws JSONException {
            Intrinsics.checkParameterIsNotNull(it, "it");
            if (it.c()) {
                FeedBackSubmitActivity.this.a(it);
            } else {
                FeedBackSubmitActivity.this.b();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.feedback.b bVar) throws JSONException {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    static final class g extends Lambda implements Function1<com.finogeeks.lib.applet.modules.feedback.b, Unit> {
        g() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.modules.feedback.b it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            if (it.c()) {
                FeedBackSubmitActivity.this.D.remove(it);
                if (FeedBackSubmitActivity.this.D.size() == 3 && !FeedBackSubmitActivity.this.D.contains(FeedBackSubmitActivity.this.C)) {
                    FeedBackSubmitActivity.this.D.add(FeedBackSubmitActivity.this.C);
                }
                FeedBackSubmitActivity.this.x.notifyDataSetChanged();
                FeedBackSubmitActivity.this.k();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.feedback.b bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    public static final class h implements TextWatcher {
        h() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextView textViewO = FeedBackSubmitActivity.o(FeedBackSubmitActivity.this);
            StringBuilder sb = new StringBuilder();
            sb.append(editable != null ? editable.length() : 0);
            sb.append("/240");
            textViewO.setText(sb.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    public static final class i implements TextWatcher {
        i() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            MatchResult matchResultFind$default;
            if (charSequence != null && charSequence.length() > 0 && (matchResultFind$default = Regex.find$default(new Regex("[^\\x00-\\xff]"), charSequence, 0, 2, null)) != null) {
                int first = matchResultFind$default.getRange().getFirst();
                String string = charSequence.toString();
                StringBuilder sb = new StringBuilder();
                if (string == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring = string.substring(0, first);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                int i4 = first + 1;
                int length = string.length();
                if (string == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring2 = string.substring(i4, length);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                sb.append(strSubstring2);
                FeedBackSubmitActivity.g(FeedBackSubmitActivity.this).setText(sb.toString());
                FeedBackSubmitActivity.g(FeedBackSubmitActivity.this).setSelection(first);
                FeedBackSubmitActivity feedBackSubmitActivity = FeedBackSubmitActivity.this;
                String string2 = feedBackSubmitActivity.getString(R.string.fin_applet_fdbk_report_contact_rule_limit);
                Intrinsics.checkExpressionValueIsNotNull(string2, "getString(R.string.fin_a…eport_contact_rule_limit)");
                FeedBackSubmitActivity.a(feedBackSubmitActivity, string2, 0, 2, null);
            }
            FeedBackSubmitActivity.n(FeedBackSubmitActivity.this).setText(FeedBackSubmitActivity.g(FeedBackSubmitActivity.this).getText().length() + "/30");
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    static final class j implements CompoundButton.OnCheckedChangeListener {
        j() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            FeedBackSubmitActivity.f(FeedBackSubmitActivity.this).setEnabled(z);
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    static final class k extends Lambda implements Function0<FinContext> {
        k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinContext invoke() {
            FinContext finContext = FinAppEnv.INSTANCE.getFinContext(FeedBackSubmitActivity.e(FeedBackSubmitActivity.this));
            return finContext != null ? finContext : FinAppEnv.INSTANCE.getFinContext();
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    static final class l extends Lambda implements Function0<AppletStoreDirProvider> {
        l() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletStoreDirProvider invoke() {
            AppletStoreDirProvider.Companion companion = AppletStoreDirProvider.INSTANCE;
            FeedBackSubmitActivity feedBackSubmitActivity = FeedBackSubmitActivity.this;
            return companion.createByAppConfig(feedBackSubmitActivity, feedBackSubmitActivity.d());
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class m extends Lambda implements Function0<Unit> {

        /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                FeedBackSubmitActivity feedBackSubmitActivity = FeedBackSubmitActivity.this;
                IntentsKt.b(feedBackSubmitActivity, FeedBackSubmitActivity.e(feedBackSubmitActivity), FeedBackSubmitActivity.p(FeedBackSubmitActivity.this));
                FeedBackBaseActivity.d.a();
            }
        }

        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FeedBackSubmitActivity.this.runOnUiThread(new a());
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class n extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                FeedBackSubmitActivity feedBackSubmitActivity = FeedBackSubmitActivity.this;
                String string = feedBackSubmitActivity.getString(R.string.fin_applet_service_exception_message);
                Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_a…ervice_exception_message)");
                FeedBackSubmitActivity.a(feedBackSubmitActivity, string, 0, 2, null);
                FeedBackSubmitActivity.this.G = false;
            }
        }

        n() {
            super(1);
        }

        public final void a(String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            FeedBackSubmitActivity.this.runOnUiThread(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            a(str);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    static final class o extends Lambda implements Function1<com.finogeeks.lib.applet.modules.feedback.b, String> {
        public static final o b = new o();

        o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(com.finogeeks.lib.applet.modules.feedback.b it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return it.a();
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/modules/feedback/FeedBackSubmitActivity$uploadImages$1", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "Lcom/finogeeks/lib/applet/netdisk/UploadResponse;", "onError", "", "code", "", com.umeng.analytics.pro.f.U, "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class p extends FinSimpleCallback<UploadResponse> {
        final /* synthetic */ int b;
        final /* synthetic */ List c;
        final /* synthetic */ FinCallback d;
        final /* synthetic */ File e;

        /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                FeedBackSubmitActivity.this.dismissLoadingDialog();
                p pVar = p.this;
                FinCallback finCallback = pVar.d;
                if (finCallback != null) {
                    finCallback.onError(pVar.b, "");
                }
                FeedBackSubmitActivity feedBackSubmitActivity = FeedBackSubmitActivity.this;
                String string = feedBackSubmitActivity.getString(R.string.fin_applet_fdbk_report_upload_img_fail);
                Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_a…k_report_upload_img_fail)");
                FeedBackSubmitActivity.a(feedBackSubmitActivity, string, 0, 2, null);
            }
        }

        /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
        static final class b implements Runnable {
            final /* synthetic */ UploadResponse c;

            b(UploadResponse uploadResponse) {
                this.c = uploadResponse;
            }

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                p pVar = p.this;
                if (pVar.b == pVar.c.size() - 1) {
                    FeedBackSubmitActivity.this.dismissLoadingDialog();
                    FinCallback finCallback = p.this.d;
                    if (finCallback != null) {
                        finCallback.onSuccess("OK");
                    }
                }
                int size = FeedBackSubmitActivity.this.D.size();
                if (size == FeedBackSubmitActivity.this.F) {
                    FeedBackSubmitActivity.this.D.remove(size - 1);
                }
                String absolutePath = p.this.e.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "file.absolutePath");
                FeedBackSubmitActivity.this.D.add(size - 1, new com.finogeeks.lib.applet.modules.feedback.b(absolutePath, this.c.getId(), true));
                FeedBackSubmitActivity.this.x.notifyDataSetChanged();
                FeedBackSubmitActivity.this.k();
                int size2 = p.this.c.size();
                p pVar2 = p.this;
                int i = pVar2.b + 1;
                if (size2 > i) {
                    FeedBackSubmitActivity.this.a(pVar2.c, i, pVar2.d);
                }
            }
        }

        p(int i, List list, FinCallback finCallback, File file) {
            this.b = i;
            this.c = list;
            this.d = finCallback;
            this.e = file;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(UploadResponse result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FeedBackSubmitActivity.this.runOnUiThread(new b(result));
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int code, String error) {
            FLog.e$default("FeedBackSubmitActivity", "upload image failed, code: " + code + " msg: " + error, null, 4, null);
            FeedBackSubmitActivity.this.runOnUiThread(new a());
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    static final class q extends Lambda implements Function1<u0, File> {
        q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke(u0 it) throws IOException {
            Intrinsics.checkParameterIsNotNull(it, "it");
            String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
            File file = new File(FeedBackSubmitActivity.this.getExternalFilesDir(null), "log-" + str + ".zip");
            if (file.exists()) {
                file.delete();
                file.createNewFile();
            } else {
                file.createNewFile();
            }
            if (FLog.INSTANCE.zipCurrentAppLogFile$finapplet_release(FeedBackSubmitActivity.e(FeedBackSubmitActivity.this), file)) {
                return file;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class r extends Lambda implements Function1<File, Unit> {
        final /* synthetic */ FinCallback c;

        /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/modules/feedback/FeedBackSubmitActivity$uploadZipFile$2$1", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "Lcom/finogeeks/lib/applet/netdisk/UploadResponse;", "onError", "", "code", "", com.umeng.analytics.pro.f.U, "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends FinSimpleCallback<UploadResponse> {
            final /* synthetic */ File b;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.FeedBackSubmitActivity$r$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
            static final class RunnableC0162a implements Runnable {
                RunnableC0162a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    r.this.c.onSuccess("");
                }
            }

            /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
            static final class b implements Runnable {
                final /* synthetic */ UploadResponse c;

                b(UploadResponse uploadResponse) {
                    this.c = uploadResponse;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    r.this.c.onSuccess(this.c.getId());
                }
            }

            a(File file) {
                this.b = file;
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(UploadResponse result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                this.b.delete();
                FeedBackSubmitActivity.this.runOnUiThread(new b(result));
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int code, String error) {
                FLog.e$default("FeedBackSubmitActivity", "upload file failed, code: " + code + " msg: " + error, null, 4, null);
                this.b.delete();
                FeedBackSubmitActivity.this.runOnUiThread(new RunnableC0162a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(FinCallback finCallback) {
            super(1);
            this.c = finCallback;
        }

        public final void a(File file) throws IOException {
            if (file == null) {
                this.c.onSuccess("");
                return;
            }
            NetDiskManager companion = NetDiskManager.INSTANCE.getInstance();
            FeedBackSubmitActivity feedBackSubmitActivity = FeedBackSubmitActivity.this;
            FinStoreConfig finStoreConfig = feedBackSubmitActivity.f().getFinAppInfo().getFinStoreConfig();
            Intrinsics.checkExpressionValueIsNotNull(finStoreConfig, "finContext.finAppInfo.finStoreConfig");
            companion.compatUploadFile(feedBackSubmitActivity, finStoreConfig, file, new a(file));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) throws IOException {
            a(file);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    static final class s extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ FinCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(FinCallback finCallback) {
            super(1);
            this.b = finCallback;
        }

        public final void a(Throwable it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            this.b.onSuccess("");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FeedBackSubmitActivity.kt */
    static final class t extends Lambda implements Function0<Unit> {
        t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FeedBackSubmitActivity.this.L = null;
        }
    }

    static {
        new a(null);
    }

    public FeedBackSubmitActivity() {
        com.finogeeks.lib.applet.modules.feedback.b bVar = new com.finogeeks.lib.applet.modules.feedback.b(null, null, false, 7, null);
        this.C = bVar;
        this.D = CollectionsKt.mutableListOf(bVar);
        this.F = 4;
        this.H = LazyKt.lazy(new k());
        this.I = LazyKt.lazy(new b());
        this.J = LazyKt.lazy(new l());
        this.M = new c(this, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppConfig d() {
        Lazy lazy = this.I;
        KProperty kProperty = O[1];
        return (AppConfig) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissLoadingDialog() {
        LoadingDialog loadingDialog = this.K;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        this.K = null;
    }

    public static final /* synthetic */ String e(FeedBackSubmitActivity feedBackSubmitActivity) {
        String str = feedBackSubmitActivity.z;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appId");
        }
        return str;
    }

    public static final /* synthetic */ TextView f(FeedBackSubmitActivity feedBackSubmitActivity) {
        TextView textView = feedBackSubmitActivity.v;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSubmit");
        }
        return textView;
    }

    public static final /* synthetic */ EditText g(FeedBackSubmitActivity feedBackSubmitActivity) {
        EditText editText = feedBackSubmitActivity.q;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("et_contact");
        }
        return editText;
    }

    private final FinContext g() {
        Lazy lazy = this.H;
        KProperty kProperty = O[0];
        return (FinContext) lazy.getValue();
    }

    public static final /* synthetic */ EditText h(FeedBackSubmitActivity feedBackSubmitActivity) {
        EditText editText = feedBackSubmitActivity.m;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("et_content");
        }
        return editText;
    }

    private final AppletStoreDirProvider i() {
        Lazy lazy = this.J;
        KProperty kProperty = O[2];
        return (AppletStoreDirProvider) lazy.getValue();
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.navigationBar);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.navigationBar)");
        this.e = (NavigationBar) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rv_question_imgs);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.rv_question_imgs)");
        this.f = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tv_type_title);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "findViewById(R.id.tv_type_title)");
        this.g = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ll_app_info);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "findViewById(R.id.ll_app_info)");
        this.h = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ll_allow_platform);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "findViewById(R.id.ll_allow_platform)");
        this.i = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.iv_app_icon);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "findViewById(R.id.iv_app_icon)");
        this.j = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.tv_app_name);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById7, "findViewById(R.id.tv_app_name)");
        this.k = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.tv_subtype_title);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById8, "findViewById(R.id.tv_subtype_title)");
        this.l = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.et_content);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById9, "findViewById(R.id.et_content)");
        this.m = (EditText) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.tv_content_count);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById10, "findViewById(R.id.tv_content_count)");
        this.n = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.tv_img_count);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById11, "findViewById(R.id.tv_img_count)");
        this.p = (TextView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.et_contact);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById12, "findViewById(R.id.et_contact)");
        this.q = (EditText) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.tv_contact_count);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById13, "findViewById(R.id.tv_contact_count)");
        this.r = (TextView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.cb_allow);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById14, "findViewById(R.id.cb_allow)");
        this.s = (CheckBox) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.tv_combine_hint);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById15, "findViewById(R.id.tv_combine_hint)");
        this.t = (TextView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.btnSubmit);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById16, "findViewById(R.id.btnSubmit)");
        this.v = (TextView) viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.tv_img_title);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById17, "findViewById(R.id.tv_img_title)");
        this.o = (TextView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R.id.tv_com_desc);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById18, "findViewById(R.id.tv_com_desc)");
        this.u = (TextView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R.id.cb_log);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById19, "findViewById(R.id.cb_log)");
        this.w = (CheckBox) viewFindViewById19;
    }

    public static final /* synthetic */ TextView n(FeedBackSubmitActivity feedBackSubmitActivity) {
        TextView textView = feedBackSubmitActivity.r;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_contact_count");
        }
        return textView;
    }

    public static final /* synthetic */ TextView o(FeedBackSubmitActivity feedBackSubmitActivity) {
        TextView textView = feedBackSubmitActivity.n;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_content_count");
        }
        return textView;
    }

    public static final /* synthetic */ String p(FeedBackSubmitActivity feedBackSubmitActivity) {
        String str = feedBackSubmitActivity.y;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoadingDialog(int textId) {
        dismissLoadingDialog();
        LoadingDialog loadingDialogA = new LoadingDialog(this, d()).a(textId);
        this.K = loadingDialogA;
        if (loadingDialogA != null) {
            loadingDialogA.show();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity, com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.N;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity, com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i2) {
        if (this.N == null) {
            this.N = new HashMap();
        }
        View view = (View) this.N.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i2);
        this.N.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        ImageHandler imageHandler = this.E;
        if (imageHandler != null) {
            imageHandler.a(requestCode, resultCode, data, this.M);
        }
    }

    @Override // com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity, com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        String appId = IntentsKt.getAppId(intent);
        if (appId == null) {
            appId = "";
        }
        this.z = appId;
        if (appId == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appId");
        }
        if (appId.length() == 0) {
            finish();
            return;
        }
        if (g() == null) {
            finish();
            return;
        }
        setContentView(R.layout.fin_applet_activity_feedback_submit);
        e();
        initView();
        c();
    }

    @Override // com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity, com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AsyncTask<?, ?, ?> asyncTask = this.L;
        if (asyncTask != null) {
            asyncTask.cancel(true);
        }
        this.L = null;
        dismissLoadingDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("album");
        jSONObject.put("sourceType", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("compressed");
        jSONArray2.put("original");
        jSONObject.put("sizeType", jSONArray2);
        jSONObject.put("count", this.F - h());
        String str = this.z;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appId");
        }
        jSONObject.put("appId", str);
        ImageHandler imageHandler = this.E;
        if (imageHandler != null) {
            imageHandler.a("chooseImage", jSONObject, new SafetyApi.b(this, this.M));
        }
    }

    private final void c() {
        int i2 = R.string.fin_applet_fdbk_abnormal_function;
        CheckBox checkBox = this.w;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cb_log");
        }
        checkBox.setVisibility(l() ? 0 : 8);
        EditText editText = this.m;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("et_content");
        }
        editText.addTextChangedListener(new h());
        EditText editText2 = this.q;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("et_contact");
        }
        editText2.addTextChangedListener(new i());
        TextView textView = this.t;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_combine_hint");
        }
        textView.setOnClickListener(new d(textView, 500L, this));
        TextView textView2 = this.v;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSubmit");
        }
        textView2.setOnClickListener(new e(textView2, 500L, this));
        String str = this.y;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1927701418) {
            if (iHashCode != -1403061077) {
                if (iHashCode == 332244113 && str.equals("proSuggestion")) {
                    View view = this.h;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ll_app_info");
                    }
                    view.setVisibility(8);
                    TextView textView3 = this.u;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_com_desc");
                    }
                    textView3.setVisibility(8);
                    View view2 = this.i;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ll_allow_platform");
                    }
                    view2.setVisibility(8);
                    TextView textView4 = this.v;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSubmit");
                    }
                    textView4.setEnabled(true);
                    i2 = R.string.fin_applet_fdbk_product_suggestions;
                    TextView textView5 = this.g;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_type_title");
                    }
                    textView5.setText("");
                    TextView textView6 = this.g;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_type_title");
                    }
                    textView6.setHeight(0);
                    TextView textView7 = this.l;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_subtype_title");
                    }
                    textView7.setText(getString(i2));
                    EditText editText3 = this.m;
                    if (editText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("et_content");
                    }
                    editText3.setHint(getString(R.string.fin_applet_fdbk_report_content_hint2));
                    TextView textView8 = this.o;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_img_title");
                    }
                    textView8.setText(getString(R.string.fin_applet_fdbk_report_combine_pic_no_need));
                }
            } else if (str.equals("complaint")) {
                View view3 = this.h;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ll_app_info");
                }
                view3.setVisibility(0);
                TextView textView9 = this.u;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_com_desc");
                }
                textView9.setVisibility(0);
                View view4 = this.i;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ll_allow_platform");
                }
                view4.setVisibility(0);
                TextView textView10 = this.v;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSubmit");
                }
                textView10.setEnabled(false);
                CheckBox checkBox2 = this.s;
                if (checkBox2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_allow");
                }
                checkBox2.setOnCheckedChangeListener(new j());
                i2 = R.string.fin_applet_fdbk_complaint_and_report;
                TextView textView11 = this.g;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_type_title");
                }
                textView11.setText(getString(R.string.fin_applet_fdbk_report_obj_title));
                com.finogeeks.lib.applet.modules.feedback.c cVar = this.B;
                if (cVar != null) {
                    int iA = cVar.a();
                    TextView textView12 = this.l;
                    if (textView12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_subtype_title");
                    }
                    textView12.setText(getString(iA));
                }
                EditText editText4 = this.m;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("et_content");
                }
                editText4.setHint(getString(R.string.fin_applet_fdbk_report_content_hint));
                TextView textView13 = this.o;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_img_title");
                }
                textView13.setText(getString(R.string.fin_applet_fdbk_report_combine_pic_must));
                ImageView imageView = this.j;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iv_app_icon");
                }
                ImageLoaderKt.loadImage(this, imageView, f().getFinAppInfo().getAppAvatar());
                TextView textView14 = this.k;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_app_name");
                }
                textView14.setText(f().getFinAppInfo().getAppTitle());
            }
        } else if (str.equals("dysfunction")) {
            View view5 = this.h;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ll_app_info");
            }
            view5.setVisibility(8);
            TextView textView15 = this.u;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_com_desc");
            }
            textView15.setVisibility(8);
            View view6 = this.i;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ll_allow_platform");
            }
            view6.setVisibility(8);
            TextView textView16 = this.v;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSubmit");
            }
            textView16.setEnabled(true);
            i2 = R.string.fin_applet_fdbk_abnormal_function;
            TextView textView17 = this.g;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_type_title");
            }
            textView17.setText(getString(R.string.fin_applet_fdbk_abnormal_function));
            com.finogeeks.lib.applet.modules.feedback.c cVar2 = this.B;
            if (cVar2 != null) {
                int iA2 = cVar2.a();
                TextView textView18 = this.l;
                if (textView18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_subtype_title");
                }
                textView18.setText(getString(iA2));
            }
            EditText editText5 = this.m;
            if (editText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("et_content");
            }
            editText5.setHint(getString(R.string.fin_applet_fdbk_report_content_hint2));
            TextView textView19 = this.o;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_img_title");
            }
            textView19.setText(getString(R.string.fin_applet_fdbk_report_combine_pic_no_need));
        }
        NavigationBar navigationBar = this.e;
        if (navigationBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationBar");
        }
        navigationBar.setTitle(getString(i2));
        RecyclerView recyclerView = this.f;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rv_question_imgs");
        }
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        this.x.a(com.finogeeks.lib.applet.modules.feedback.b.class, new QuestionImgItemViewBinder(this, new f(), new g()));
        this.x.a(this.D);
        recyclerView.setAdapter(this.x);
    }

    private final void e() {
        String stringExtra = getIntent().getStringExtra("QUESTION_TYPE");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.y = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("QUESTION_SUB_TYPE_KEY");
        this.A = stringExtra2 != null ? stringExtra2 : "";
        String str = this.y;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
        }
        if (!Intrinsics.areEqual(str, "proSuggestion")) {
            this.B = com.finogeeks.lib.applet.modules.feedback.c.valueOf(this.A);
        }
        this.E = new ImageHandler(this, f(), d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinContext f() {
        FinContext finContextG = g();
        if (finContextG == null) {
            Intrinsics.throwNpe();
        }
        return finContextG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int h() {
        Iterator<T> it = this.D.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((com.finogeeks.lib.applet.modules.feedback.b) it.next()).c()) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j() {
        if (l()) {
            CheckBox checkBox = this.w;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cb_log");
            }
            if (checkBox.isChecked()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        TextView textView = this.p;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_img_count");
        }
        textView.setText(h() + "/4");
    }

    private final boolean l() {
        if (!FLog.INSTANCE.isEnableLog()) {
            return false;
        }
        FLog fLog = FLog.INSTANCE;
        String str = this.z;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appId");
        }
        File[] logFiles$finapplet_release = fLog.getLogFiles$finapplet_release(str);
        return !(logFiles$finapplet_release == null || logFiles$finapplet_release.length == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void a(FeedBackSubmitActivity feedBackSubmitActivity, List list, int i2, FinCallback finCallback, int i3, Object obj) throws IOException {
        if ((i3 & 4) != 0) {
            finCallback = null;
        }
        feedBackSubmitActivity.a(list, i2, finCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<? extends File> list, int i2, FinCallback<String> finCallback) throws IOException {
        if (list.isEmpty() || i2 >= list.size()) {
            return;
        }
        File file = list.get(i2);
        NetDiskManager companion = NetDiskManager.INSTANCE.getInstance();
        FinStoreConfig finStoreConfig = f().getFinAppInfo().getFinStoreConfig();
        Intrinsics.checkExpressionValueIsNotNull(finStoreConfig, "finContext.finAppInfo.finStoreConfig");
        companion.compatUploadFile(this, finStoreConfig, file, new p(i2, list, finCallback, file));
    }

    static /* synthetic */ void a(FeedBackSubmitActivity feedBackSubmitActivity, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        feedBackSubmitActivity.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        String encrytContact;
        EditText editText = this.q;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("et_contact");
        }
        String string = editText.getText().toString();
        if (string == null || string.length() == 0) {
            encrytContact = "";
        } else {
            FinClipSDKCoreManager finClipSDKCoreManagerB = com.finogeeks.lib.applet.m.a.a.b();
            Intrinsics.checkExpressionValueIsNotNull(finClipSDKCoreManagerB, "FinClipSDKCoreManagerHolder.getInstance()");
            encrytContact = com.finogeeks.lib.applet.utils.a.b(string, finClipSDKCoreManagerB.getSDKCoreContactKey());
        }
        String str2 = this.y;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
        }
        com.finogeeks.lib.applet.modules.feedback.c cVar = this.B;
        String strB = cVar != null ? cVar.b() : null;
        String str3 = strB != null ? strB : "";
        EditText editText2 = this.m;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("et_content");
        }
        String string2 = editText2.getText().toString();
        List<com.finogeeks.lib.applet.modules.feedback.b> list = this.D;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            com.finogeeks.lib.applet.modules.feedback.b bVar = (com.finogeeks.lib.applet.modules.feedback.b) obj;
            if (bVar.c() && bVar.a().length() > 0) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, o.b, 30, null);
        String str4 = this.z;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appId");
        }
        String appTitle = f().getFinAppInfo().getAppTitle();
        Intrinsics.checkExpressionValueIsNotNull(appTitle, "finContext.finAppInfo.appTitle");
        String strB2 = com.finogeeks.lib.applet.utils.f.b(this);
        String str5 = strB2 != null ? strB2 : "";
        String appVersion = f().getFinAppInfo().getAppVersion();
        Intrinsics.checkExpressionValueIsNotNull(appVersion, "finContext.finAppInfo.appVersion");
        String androidSystemVersion = CommonKt.getAndroidSystemVersion();
        String str6 = Build.BRAND;
        Intrinsics.checkExpressionValueIsNotNull(str6, "Build.BRAND");
        String str7 = Build.MODEL;
        Intrinsics.checkExpressionValueIsNotNull(str7, "Build.MODEL");
        Intrinsics.checkExpressionValueIsNotNull(encrytContact, "encrytContact");
        FeedbackReq feedbackReq = new FeedbackReq(str2, str3, string2, strJoinToString$default, str4, appTitle, str5, appVersion, "2.54.3", androidSystemVersion, str6, str7, encrytContact, str);
        NetDiskManager companion = NetDiskManager.INSTANCE.getInstance();
        FinStoreConfig finStoreConfig = f().getFinAppInfo().getFinStoreConfig();
        Intrinsics.checkExpressionValueIsNotNull(finStoreConfig, "finContext.finAppInfo.finStoreConfig");
        companion.submitFeedback(finStoreConfig, feedbackReq, new m(), new n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.finogeeks.lib.applet.modules.feedback.b bVar) {
        List<com.finogeeks.lib.applet.modules.feedback.b> list = this.D;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((com.finogeeks.lib.applet.modules.feedback.b) obj).c()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new MediaViewerData(1, ((com.finogeeks.lib.applet.modules.feedback.b) it.next()).b(), true));
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        String str = this.z;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appId");
        }
        int iIndexOf = this.D.indexOf(bVar);
        String absolutePath = i().getDirForWrite().getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "storeDirProvider.getDirForWrite().absolutePath");
        IntentsKt.a(this, str, arrayList3, iIndexOf, absolutePath, (View) null, 16, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinCallback<String> finCallback) {
        this.L = com.finogeeks.lib.applet.utils.h.a(new q()).b(new r(finCallback)).a(new s(finCallback)).b(new t()).a();
    }

    static /* synthetic */ void a(FeedBackSubmitActivity feedBackSubmitActivity, String str, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 17;
        }
        feedBackSubmitActivity.a(str, i2);
    }

    private final void a(String str, int i2) {
        Toast toast = new Toast(this);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.fin_applet_feedback_toast_view, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.toast_text);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "view.findViewById<TextView>(R.id.toast_text)");
        ((TextView) viewFindViewById).setText(str);
        toast.setView(viewInflate);
        toast.setGravity(i2, 0, 0);
        toast.setDuration(1);
        toast.show();
    }
}
