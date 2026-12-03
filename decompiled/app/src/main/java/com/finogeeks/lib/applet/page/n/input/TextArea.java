package com.finogeeks.lib.applet.page.n.input;

import android.text.Layout;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.model.ShowParams;
import com.finogeeks.lib.applet.model.ShowTextAreaParams;
import com.finogeeks.lib.applet.model.UpdateParams;
import com.finogeeks.lib.applet.model.UpdateTextAreaParams;
import com.finogeeks.lib.applet.modules.ext.k;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.ext.w;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.utils.z;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TextArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00013B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b%\u0010!J+\u0010%\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010\n2\b\u0010)\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b%\u0010*J\u0019\u0010,\u001a\u00020\u00172\b\u0010+\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b,\u0010$J%\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010-\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/TextArea;", "Lcom/finogeeks/lib/applet/page/components/input/TextEditor;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;", "textEditorsLayout", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;", "type", "", "inputId", "", "isEmbedded", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;JZ)V", "", "getCursorLine", "()I", "getEditTextContentHeight", "", "params", "Lcom/finogeeks/lib/applet/model/UpdateParams;", "getUpdateParamsOnUpdate", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/UpdateParams;", "", "init", "()V", "isShowConfirmBar", "()Z", "onConfirmBarClicked", "sendLineHeightAfterTextChanged", "Lcom/finogeeks/lib/applet/model/ShowParams;", "showParams", "setByShowParams", "(Lcom/finogeeks/lib/applet/model/ShowParams;)V", "confirmType", "setConfirmType", "(Ljava/lang/String;)V", "setInputType", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;", "editText", "password", "inputType", "(Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;Ljava/lang/Boolean;Ljava/lang/String;)V", "textAlign", "setTextAlign", "callbackId", "Lcom/finogeeks/lib/applet/model/UpdateTextAreaParams;", "update", "(Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/UpdateTextAreaParams;", "lineCount", "I", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TextArea extends TextEditor {
    private int q;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.f$a */
    /* JADX INFO: compiled from: TextArea.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.f$b */
    /* JADX INFO: compiled from: TextArea.kt */
    static final class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 4 && i != 3 && i != 2 && i != 6) {
                TextArea.this.m();
                return false;
            }
            TextArea.this.m();
            if (TextArea.this.i().a()) {
                return true;
            }
            z.a(TextArea.this.getA(), null, 2, null);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.f$c */
    /* JADX INFO: compiled from: TextArea.kt */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            int i = TextArea.this.q;
            TextArea textArea = TextArea.this;
            textArea.q = textArea.c().getLineCount();
            if (i != TextArea.this.q) {
                int lineHeight = TextArea.this.c().getLineHeight();
                Layout layout = TextArea.this.c().getLayout();
                int height = layout != null ? layout.getHeight() : TextArea.this.q * lineHeight;
                int iB = (int) (height * (750.0f / k.b(TextArea.this.getK().getE0())));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("inputId", TextArea.this.c().getE());
                jSONObject.put("height", (int) m.b(TextArea.this.getA(), height));
                jSONObject.put("heightRpx", iB);
                jSONObject.put("lineCount", TextArea.this.q);
                jSONObject.put("lineHeight", (int) m.b(TextArea.this.getA(), lineHeight));
                TextArea.this.a("custom_event_onTextareaLineChange", jSONObject.toString());
                FLog.d$default("TextArea", "custom_event_onTextareaLineChange : " + jSONObject, null, 4, null);
                TextArea textArea2 = TextArea.this;
                TextEditor.a(textArea2, textArea2.b(), 0L, 2, (Object) null);
            }
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextArea(PageCore pageCore, TextEditorsLayout textEditorsLayout, TextEditorEditText.d type, long j, boolean z) {
        super(pageCore, textEditorsLayout, type, j, z);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(textEditorsLayout, "textEditorsLayout");
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.q = -1;
        j();
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void b(ShowParams showParams) {
        Intrinsics.checkParameterIsNotNull(showParams, "showParams");
        super.b(showParams);
        if (showParams instanceof ShowTextAreaParams) {
            ShowTextAreaParams showTextAreaParams = (ShowTextAreaParams) showParams;
            a(!showTextAreaParams.getAutoHeight());
            i().c(showTextAreaParams.getShowConfirmBar());
            Double lineHeight = showParams.getStyle().getLineHeight();
            if (lineHeight == null) {
                c().setText(showParams.getDefaultValue());
                return;
            }
            double dDoubleValue = lineHeight.doubleValue();
            String defaultValue = showParams.getDefaultValue();
            int iA = m.a(getA(), (float) dDoubleValue);
            SpannableString spannableString = new SpannableString(defaultValue);
            spannableString.setSpan(new com.finogeeks.lib.applet.widget.a(iA), 0, defaultValue.length(), 18);
            c().setTag(R.id.fin_applet_line_height, Integer.valueOf(iA));
            c().setText(spannableString);
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void c(ShowParams showParams) {
        Intrinsics.checkParameterIsNotNull(showParams, "showParams");
        TextEditor.a(this, c(), null, null, 6, null);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public int d() {
        int height = c().getHeight();
        Layout layout = c().getLayout();
        int height2 = layout != null ? layout.getHeight() : o() * c().getLineHeight();
        int maxHeight = c().getMaxHeight();
        return maxHeight > 0 ? Math.min(height, Math.min(height2, maxHeight)) : Math.min(height, height2);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void j() {
        super.j();
        c().setOnEditorActionListener(new b());
        i().a("return");
        i().c(false);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public boolean l() {
        return i().i();
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void n() {
        c().post(new c());
    }

    public int o() {
        int iA;
        if (c().getLineCount() <= 1 || (iA = w.a((TextView) c())) < 1) {
            return 1;
        }
        return iA;
    }

    public final void p() {
        int iB = b() + getK().getTextAreaConfirmBar().getHeight();
        int iB2 = (int) (iB * (750.0f / k.b(getK().getE0())));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inputId", c().getE());
            jSONObject.put("height", iB);
            jSONObject.put("heightRpx", iB2);
            jSONObject.putOpt("cursor", Integer.valueOf(c().getSelectionStart()));
            jSONObject.putOpt("value", c().getText().toString());
            jSONObject.put("lineCount", c().getLineCount());
            jSONObject.put("lineHeight", (int) m.b(getA(), c().getLineHeight()));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        String string = jSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "result.toString()");
        a("custom_event_onKeyboardConfirm", string);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void c(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 3317767) {
                    if (iHashCode == 108511772 && str.equals("right")) {
                        c().setGravity(8388661);
                        return;
                    }
                } else if (str.equals("left")) {
                    c().setGravity(8388659);
                    return;
                }
            } else if (str.equals("center")) {
                c().setGravity(17);
                return;
            }
        }
        c().setGravity(8388659);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void a(TextEditorEditText editText, Boolean bool, String str) {
        Intrinsics.checkParameterIsNotNull(editText, "editText");
        editText.setSingleLine(false);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public UpdateParams a(String str) {
        UpdateTextAreaParams updateTextAreaParams;
        if (str != null && str.length() != 0) {
            try {
                updateTextAreaParams = (UpdateTextAreaParams) e().fromJson(str, UpdateTextAreaParams.class);
            } catch (Exception e) {
                e.printStackTrace();
                updateTextAreaParams = null;
            }
            if (updateTextAreaParams != null) {
                Boolean showConfirmBar = updateTextAreaParams.getShowConfirmBar();
                if (showConfirmBar != null) {
                    i().c(showConfirmBar.booleanValue());
                }
                return updateTextAreaParams;
            }
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public UpdateTextAreaParams b(String str, String str2) {
        FLog.d$default("TextArea", "updateTextArea " + str + ", " + str2, null, 4, null);
        UpdateParams updateParamsB = super.b(str, str2);
        if (!(updateParamsB instanceof UpdateTextAreaParams)) {
            updateParamsB = null;
        }
        UpdateTextAreaParams updateTextAreaParams = (UpdateTextAreaParams) updateParamsB;
        if (updateTextAreaParams == null) {
            return null;
        }
        Boolean autoHeight = updateTextAreaParams.getAutoHeight();
        if (autoHeight != null) {
            a(!autoHeight.booleanValue());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inputId", updateTextAreaParams.getInputId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        getK().b(str2, jSONObject.toString());
        return updateTextAreaParams;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void b(String str) {
        int i;
        i().a(u.a(str, "return"));
        TextEditorEditText textEditorEditTextC = c();
        if (str != null) {
            switch (str.hashCode()) {
                case -934396624:
                    str.equals("return");
                    i = 1;
                    break;
                case -906336856:
                    if (!str.equals("search")) {
                        i = 1;
                    } else {
                        i = 3;
                    }
                    break;
                case 3304:
                    if (!str.equals("go")) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    break;
                case 3089282:
                    if (!str.equals("done")) {
                        i = 1;
                    } else {
                        i = 6;
                    }
                    break;
                case 3377907:
                    if (!str.equals("next")) {
                        i = 1;
                    } else {
                        i = 5;
                    }
                    break;
                case 3526536:
                    if (!str.equals("send")) {
                        i = 1;
                    } else {
                        i = 4;
                    }
                    break;
                default:
                    i = 1;
                    break;
            }
        } else {
            i = 1;
        }
        textEditorEditTextC.setImeOptions(i | 268435456);
    }
}
