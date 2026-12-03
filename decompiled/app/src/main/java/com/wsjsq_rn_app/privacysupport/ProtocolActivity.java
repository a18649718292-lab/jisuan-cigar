package com.wsjsq_rn_app.privacysupport;

import android.app.Activity;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.Window;
import android.widget.TextView;
import com.wsjsq_rn_app.R;

/* JADX INFO: loaded from: classes2.dex */
public class ProtocolActivity extends Activity {
    public static final String EXTRA_CONTENT = "content";
    public static final String EXTRA_TITLE = "title";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String string;
        String string2;
        super.onCreate(bundle);
        initWindow();
        setContentView(R.layout.activity_agreement);
        TextView textView = (TextView) findViewById(R.id.title);
        TextView textView2 = (TextView) findViewById(R.id.content);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            string = extras.getString(EXTRA_TITLE);
            string2 = extras.getString("content");
        } else {
            string = null;
            string2 = null;
        }
        if (!TextUtils.isEmpty(string)) {
            textView.setText(string);
        }
        if (TextUtils.isEmpty(string2)) {
            return;
        }
        textView2.setText(Html.fromHtml(string2));
    }

    private void initWindow() {
        Window window = getWindow();
        window.getDecorView().setSystemUiVisibility(1280);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        if (getActionBar() != null) {
            getActionBar().hide();
        }
    }
}
