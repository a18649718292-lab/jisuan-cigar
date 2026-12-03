package com.finogeeks.lib.applet.modules.documentviewer;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.i.tbs.TbsInitializer;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.modules.provider.FinAppletFileProvider;
import com.finogeeks.lib.applet.utils.FileDownloader;
import com.finogeeks.lib.applet.utils.s;
import com.tencent.smtt.sdk.TbsReaderView;
import java.io.File;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DocumentViewerActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "")
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&\"\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/finogeeks/lib/applet/modules/documentviewer/DocumentViewerActivity;", "Lcom/finogeeks/lib/applet/modules/base/SwipeBackBaseActivity;", "Lcom/tencent/smtt/sdk/TbsReaderView$ReaderCallback;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "p0", "", "p1", "p2", "onCallBackAction", "(Ljava/lang/Integer;Ljava/lang/Object;Ljava/lang/Object;)V", "onDestroy", com.umeng.ccg.a.z, "addTbsReaderViewAndOpenDocument", "checkTbs", "", ImageEditeActivity.EXTRA_FILE_PATH, "fileExt", "ensureFileName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "path", "ext", "openDocument", "(Ljava/lang/String;Ljava/lang/String;)V", "", "unkonw", "openFileChooser", "(Ljava/lang/String;Ljava/lang/String;Z)V", "checkTbsTimes", "I", "isAddTbsView", "Z", "()Z", "setAddTbsView", "(Z)V", "Lcom/finogeeks/lib/applet/modules/tbs/TbsInitializer;", "tbsInitializer$delegate", "Lkotlin/Lazy;", "getTbsInitializer", "()Lcom/finogeeks/lib/applet/modules/tbs/TbsInitializer;", "tbsInitializer", "Lcom/tencent/smtt/sdk/TbsReaderView;", "tbsReaderView$delegate", "getTbsReaderView", "()Lcom/tencent/smtt/sdk/TbsReaderView;", "tbsReaderView", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class DocumentViewerActivity extends com.finogeeks.lib.applet.modules.base.b implements TbsReaderView.ReaderCallback {
    static final /* synthetic */ KProperty[] g = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DocumentViewerActivity.class), "tbsInitializer", "getTbsInitializer()Lcom/finogeeks/lib/applet/modules/tbs/TbsInitializer;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DocumentViewerActivity.class), "tbsReaderView", "getTbsReaderView()Lcom/tencent/smtt/sdk/TbsReaderView;"))};
    private final Lazy b = LazyKt.lazy(new d());
    private final Lazy c = LazyKt.lazy(new e());
    private int d;
    private boolean e;
    private HashMap f;

    /* JADX INFO: compiled from: DocumentViewerActivity.kt */
    static final class a extends Lambda implements Function0<FileDownloader> {
        public static final a b = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FileDownloader invoke() {
            return new FileDownloader();
        }
    }

    /* JADX INFO: compiled from: DocumentViewerActivity.kt */
    public static final class b {
        static {
            new KProperty[1][0] = Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "fileDownloader", "getFileDownloader()Lcom/finogeeks/lib/applet/utils/FileDownloader;"));
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DocumentViewerActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0016¨\u0006\r"}, d2 = {"com/finogeeks/lib/applet/modules/documentviewer/DocumentViewerActivity$checkTbs$1", "Lcom/finogeeks/lib/applet/modules/tbs/TbsInitializer$InitCallback;", "onTbsDisabled", "", "onTbsDownloadFinished", "success", "", "onTbsDownloadProgress", "progress", "", "onTbsInstallFinish", "onViewInitFinished", "isX5", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c implements TbsInitializer.c {

        /* JADX INFO: compiled from: DocumentViewerActivity.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                TextView tvDownloadingTbs = (TextView) DocumentViewerActivity.this._$_findCachedViewById(R.id.tvDownloadingTbs);
                Intrinsics.checkExpressionValueIsNotNull(tvDownloadingTbs, "tvDownloadingTbs");
                tvDownloadingTbs.setVisibility(0);
                TextView tvDownloadingTbs2 = (TextView) DocumentViewerActivity.this._$_findCachedViewById(R.id.tvDownloadingTbs);
                Intrinsics.checkExpressionValueIsNotNull(tvDownloadingTbs2, "tvDownloadingTbs");
                tvDownloadingTbs2.setText(DocumentViewerActivity.this.getString(R.string.fin_applet_tbs_plugin_is_disabled));
            }
        }

        /* JADX INFO: compiled from: DocumentViewerActivity.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        static final class b implements Runnable {
            final /* synthetic */ boolean c;

            /* JADX INFO: compiled from: DocumentViewerActivity.kt */
            static final class a implements Runnable {
                a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    DocumentViewerActivity.this.c();
                }
            }

            b(boolean z) {
                this.c = z;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c) {
                    return;
                }
                if (DocumentViewerActivity.this.d >= 3) {
                    TextView tvDownloadingTbs = (TextView) DocumentViewerActivity.this._$_findCachedViewById(R.id.tvDownloadingTbs);
                    Intrinsics.checkExpressionValueIsNotNull(tvDownloadingTbs, "tvDownloadingTbs");
                    tvDownloadingTbs.setText(DocumentViewerActivity.this.getString(R.string.fin_applet_download_tbs_plugin_failed));
                } else {
                    TextView tvDownloadingTbs2 = (TextView) DocumentViewerActivity.this._$_findCachedViewById(R.id.tvDownloadingTbs);
                    Intrinsics.checkExpressionValueIsNotNull(tvDownloadingTbs2, "tvDownloadingTbs");
                    tvDownloadingTbs2.setText(DocumentViewerActivity.this.getString(R.string.fin_applet_download_tbs_plugin_failed_with_retry, new Object[]{2}));
                    ((TextView) DocumentViewerActivity.this._$_findCachedViewById(R.id.tvDownloadingTbs)).postDelayed(new a(), 2000L);
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.documentviewer.DocumentViewerActivity$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DocumentViewerActivity.kt */
        static final class RunnableC0159c implements Runnable {
            final /* synthetic */ int c;

            RunnableC0159c(int i) {
                this.c = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TextView tvDownloadingTbs = (TextView) DocumentViewerActivity.this._$_findCachedViewById(R.id.tvDownloadingTbs);
                Intrinsics.checkExpressionValueIsNotNull(tvDownloadingTbs, "tvDownloadingTbs");
                tvDownloadingTbs.setText(DocumentViewerActivity.this.getString(R.string.fin_applet_downloading_tbs_plugin, new Object[]{Integer.valueOf(Math.min(this.c, 100))}));
            }
        }

        /* JADX INFO: compiled from: DocumentViewerActivity.kt */
        static final class d implements Runnable {
            final /* synthetic */ boolean c;

            d(boolean z) {
                this.c = z;
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (!this.c) {
                    TextView tvDownloadingTbs = (TextView) DocumentViewerActivity.this._$_findCachedViewById(R.id.tvDownloadingTbs);
                    Intrinsics.checkExpressionValueIsNotNull(tvDownloadingTbs, "tvDownloadingTbs");
                    tvDownloadingTbs.setText(DocumentViewerActivity.this.getString(R.string.fin_applet_init_tbs_plugin_failed));
                } else {
                    TextView tvDownloadingTbs2 = (TextView) DocumentViewerActivity.this._$_findCachedViewById(R.id.tvDownloadingTbs);
                    Intrinsics.checkExpressionValueIsNotNull(tvDownloadingTbs2, "tvDownloadingTbs");
                    tvDownloadingTbs2.setVisibility(8);
                    DocumentViewerActivity.this.b();
                }
            }
        }

        c() {
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void a() {
            DocumentViewerActivity.this.runOnUiThread(new a());
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void b() {
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void onViewInitFinished(boolean isX5) {
            DocumentViewerActivity.this.runOnUiThread(new d(isX5));
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void a(int i) {
            DocumentViewerActivity.this.runOnUiThread(new RunnableC0159c(i));
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void a(boolean z) {
            DocumentViewerActivity.this.runOnUiThread(new b(z));
        }
    }

    /* JADX INFO: compiled from: DocumentViewerActivity.kt */
    static final class d extends Lambda implements Function0<TbsInitializer> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TbsInitializer invoke() {
            return new TbsInitializer(DocumentViewerActivity.this);
        }
    }

    /* JADX INFO: compiled from: DocumentViewerActivity.kt */
    static final class e extends Lambda implements Function0<TbsReaderView> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TbsReaderView invoke() {
            DocumentViewerActivity documentViewerActivity = DocumentViewerActivity.this;
            return new TbsReaderView(documentViewerActivity, documentViewerActivity);
        }
    }

    static {
        new b(null);
        LazyKt.lazy(a.b);
    }

    private final TbsInitializer d() {
        Lazy lazy = this.b;
        KProperty kProperty = g[0];
        return (TbsInitializer) lazy.getValue();
    }

    private final TbsReaderView e() {
        Lazy lazy = this.c;
        KProperty kProperty = g[1];
        return (TbsReaderView) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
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

    public void onCallBackAction(Integer p0, Object p1, Object p2) {
        FLog.d$default("", "openDocument , onCallBackAction p0:" + p0 + ",p1:" + p1 + ",p2:," + p2, null, 4, null);
        if (p0 != null && 19 == p0.intValue() && (p1 instanceof Integer) && ((Number) p1).intValue() > 0) {
            a();
        } else if ((p2 instanceof Bundle) && ((Bundle) p2).containsKey(com.huawei.hms.feature.dynamic.b.h)) {
            a();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fin_applet_activity_document_viewer);
        c();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        e().onStop();
    }

    private final String a(String str, String str2) {
        String strB = u.b(str);
        if (strB.length() == 0 && str2.length() > 0) {
            return u.c(str) + '.' + str2;
        }
        if (strB.length() > 0 && str2.length() == 0) {
            String strC = u.c(str);
            if (strC != null) {
                return strC;
            }
        } else if (strB.length() <= 0 || str2.length() <= 0) {
            String strC2 = u.c(str);
            if (strC2 != null) {
                return strC2;
            }
        } else if (Intrinsics.areEqual(strB, str2)) {
            String strC3 = u.c(str);
            if (strC3 != null) {
                return strC3;
            }
        } else {
            String strC4 = u.c(StringsKt.replace$default(str, strB, str2, false, 4, (Object) null));
            if (strC4 != null) {
                return strC4;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() throws Throwable {
        if (this.e) {
            String stringExtra = getIntent().getStringExtra(ImageEditeActivity.EXTRA_FILE_PATH);
            if (stringExtra == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(EXTRA_FILE_PATH)!!");
            String stringExtra2 = getIntent().getStringExtra("fileExt");
            if (stringExtra2 == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(stringExtra2, "intent.getStringExtra(EXTRA_FILE_EXT)!!");
            b(stringExtra, stringExtra2);
            return;
        }
        this.e = true;
        ((FrameLayout) _$_findCachedViewById(R.id.flContent)).addView((View) e(), (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -1));
        String stringExtra3 = getIntent().getStringExtra(ImageEditeActivity.EXTRA_FILE_PATH);
        if (stringExtra3 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(stringExtra3, "intent.getStringExtra(EXTRA_FILE_PATH)!!");
        String stringExtra4 = getIntent().getStringExtra("fileExt");
        if (stringExtra4 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(stringExtra4, "intent.getStringExtra(EXTRA_FILE_EXT)!!");
        b(stringExtra3, stringExtra4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        this.d++;
        d().a(FinAppEnv.INSTANCE.getFinAppConfig(), new c());
    }

    static /* synthetic */ void a(DocumentViewerActivity documentViewerActivity, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        documentViewerActivity.a(str, str2, z);
    }

    private final void a(String str, String str2, boolean z) {
        String name;
        String mimeTypeFromExtension;
        File file = new File(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        String strA = com.finogeeks.lib.applet.api.file.d.a(str);
        String name2 = file.getName();
        Intrinsics.checkExpressionValueIsNotNull(name2, "input.name");
        if ((StringsKt.endsWith$default(name2, ".bin", false, 2, (Object) null) || StringsKt.isBlank(u.b(str))) && strA != null && !StringsKt.isBlank(strA)) {
            name = file.getName() + '.' + strA;
        } else {
            name = file.getName();
        }
        File file2 = new File(getCacheDir() + "/download/public", name);
        FilesKt.copyTo$default(file, file2, true, 0, 4, null);
        if (z || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str2)) == null) {
            mimeTypeFromExtension = "";
        }
        if (mimeTypeFromExtension == null || mimeTypeFromExtension.length() == 0) {
            mimeTypeFromExtension = "*/*";
        }
        if (Build.VERSION.SDK_INT >= 24) {
            intent.setDataAndType(FinAppletFileProvider.a(this, file2), mimeTypeFromExtension);
            intent.addFlags(1);
        } else {
            intent.setDataAndType(Uri.fromFile(file2), mimeTypeFromExtension);
        }
        try {
            startActivity(intent);
            finish();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private final void b(String str, String str2) throws Throwable {
        if (StringsKt.isBlank(str)) {
            return;
        }
        String strB = (str2 == null || StringsKt.isBlank(str2)) ? u.b(str) : str2;
        if (StringsKt.isBlank(strB)) {
            return;
        }
        if (!e().preOpen(strB, false)) {
            a(this, str, str2, false, 4, null);
            return;
        }
        String strA = a(str, strB);
        File cacheDir = getCacheDir();
        Intrinsics.checkExpressionValueIsNotNull(cacheDir, "cacheDir");
        String absolutePath = cacheDir.getAbsolutePath();
        String str3 = absolutePath + File.separator + strA;
        s.b(str, str3);
        FLog.d$default("", "openDocument cacheDirPath:" + absolutePath + ",cacheFilePath:" + str3 + ",fileName:" + strA + ",filePath:" + str + ",fileExt:" + strB, null, 4, null);
        Bundle bundle = new Bundle();
        bundle.putString(ImageEditeActivity.EXTRA_FILE_PATH, str3);
        bundle.putString("tempPath", absolutePath);
        e().openFile(bundle);
    }

    private final void a() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        String stringExtra = getIntent().getStringExtra(ImageEditeActivity.EXTRA_FILE_PATH);
        if (stringExtra == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(EXTRA_FILE_PATH)!!");
        String stringExtra2 = getIntent().getStringExtra("fileExt");
        if (stringExtra2 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(stringExtra2, "intent.getStringExtra(EXTRA_FILE_EXT)!!");
        if (StringsKt.isBlank(stringExtra)) {
            return;
        }
        if (stringExtra2 == null || StringsKt.isBlank(stringExtra2)) {
            stringExtra2 = u.b(stringExtra);
        }
        String str = stringExtra2;
        if (StringsKt.isBlank(str)) {
            return;
        }
        a(this, stringExtra, str, false, 4, null);
    }
}
