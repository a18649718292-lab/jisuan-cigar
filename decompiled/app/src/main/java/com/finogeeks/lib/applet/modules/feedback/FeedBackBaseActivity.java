package com.finogeeks.lib.applet.modules.feedback;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FeedBackBaseActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/modules/feedback/FeedBackBaseActivity;", "Lcom/finogeeks/lib/applet/modules/base/SwipeBackBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class FeedBackBaseActivity extends com.finogeeks.lib.applet.modules.base.b {
    private HashMap b;
    public static final a d = new a(null);
    private static final List<FeedBackBaseActivity> c = new ArrayList();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.a$a */
    /* JADX INFO: compiled from: FeedBackBaseActivity.kt */
    public static final class a {
        private a() {
        }

        public final void a() {
            for (FeedBackBaseActivity feedBackBaseActivity : b()) {
                if (!feedBackBaseActivity.isFinishing()) {
                    feedBackBaseActivity.finish();
                }
            }
        }

        public final List<FeedBackBaseActivity> b() {
            return FeedBackBaseActivity.c;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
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
        c.add(this);
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        c.remove(this);
    }
}
