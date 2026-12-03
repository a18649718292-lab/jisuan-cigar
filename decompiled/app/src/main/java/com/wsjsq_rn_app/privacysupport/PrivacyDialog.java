package com.wsjsq_rn_app.privacysupport;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.wsjsq_rn_app.R;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyDialog extends AlertDialog {
    private final Activity activity;
    private final PrivacyCallback callback;
    private final ProtocolResult protocolResult;

    private PrivacyDialog(Builder builder) {
        super(builder.activity);
        this.activity = builder.activity;
        this.protocolResult = builder.result;
        this.callback = builder.callback;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_privacy);
        setCancelable(false);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        Button button = (Button) findViewById(R.id.refuse);
        Button button2 = (Button) findViewById(R.id.agree);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.wsjsq_rn_app.privacysupport.PrivacyDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PrivacyDialog.this.dismiss();
                PrivacyDialog.this.activity.finish();
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.wsjsq_rn_app.privacysupport.PrivacyDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PrivacyDialog.this.dismiss();
                PrivacyDialog.this.activity.getSharedPreferences(Privacy.SP_PRIVACY, 0).edit().putBoolean(Privacy.PRIVACY_AGREE, true).apply();
                if (PrivacyDialog.this.callback != null) {
                    PrivacyDialog.this.callback.onAgree();
                }
            }
        });
        initContentTv();
    }

    private void initContentTv() {
        TextView textView = (TextView) findViewById(R.id.content);
        Spanned spannedFromHtml = Html.fromHtml(this.protocolResult.getContent());
        textView.setText(spannedFromHtml);
        SpannableString spannableString = new SpannableString(spannedFromHtml);
        Iterator<ProtocolInfo> it = this.protocolResult.getProtocolList().iterator();
        while (it.hasNext()) {
            setClickableSpan(spannableString, it.next());
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
        textView.setText(spannableString);
    }

    private void setClickableSpan(SpannableString spannableString, final ProtocolInfo protocolInfo) {
        String str = "《" + protocolInfo.getName() + "》";
        String string = spannableString.toString();
        for (int iIndexOf = string.indexOf(str); iIndexOf > 0; iIndexOf = string.indexOf(str, iIndexOf + str.length())) {
            spannableString.setSpan(new ClickableSpan() { // from class: com.wsjsq_rn_app.privacysupport.PrivacyDialog.3
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    PrivacyDialog.this.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ProtocolResult.obtain(protocolInfo.getType()).getUrl())));
                }
            }, iIndexOf, str.length() + iIndexOf, 17);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Window window = getWindow();
        Display defaultDisplay = this.activity.getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.activity.getResources().getConfiguration().orientation == 1) {
            attributes.width = (int) (((double) defaultDisplay.getWidth()) * 0.8d);
            attributes.height = (int) (((double) defaultDisplay.getHeight()) * 0.6d);
        } else {
            attributes.width = (int) (((double) defaultDisplay.getHeight()) * 0.8d);
            attributes.height = (int) (((double) defaultDisplay.getHeight()) * 0.9d);
        }
        window.setAttributes(attributes);
        window.clearFlags(131072);
    }

    public static final class Builder {
        private Activity activity;
        private PrivacyCallback callback;
        private ProtocolResult result;

        public Builder activity(Activity activity) {
            this.activity = activity;
            return this;
        }

        public Builder callback(PrivacyCallback privacyCallback) {
            this.callback = privacyCallback;
            return this;
        }

        public Builder protocolResult(ProtocolResult protocolResult) {
            this.result = protocolResult;
            return this;
        }

        public PrivacyDialog build() {
            return new PrivacyDialog(this);
        }
    }
}
