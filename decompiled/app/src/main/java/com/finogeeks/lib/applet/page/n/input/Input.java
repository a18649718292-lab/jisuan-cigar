package com.finogeeks.lib.applet.page.n.input;

import android.text.method.NumberKeyListener;
import android.view.KeyEvent;
import android.widget.TextView;
import com.finogeeks.lib.applet.model.ShowInputParams;
import com.finogeeks.lib.applet.model.ShowParams;
import com.finogeeks.lib.applet.model.UpdateInputParams;
import com.finogeeks.lib.applet.model.UpdateParams;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.utils.z;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Input.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00010B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010 J+\u0010$\u001a\u00020\u00172\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\n2\b\u0010(\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b$\u0010)J\u0019\u0010+\u001a\u00020\u00172\b\u0010*\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b+\u0010#J%\u0010.\u001a\u0004\u0018\u00010-2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010,\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/Input;", "Lcom/finogeeks/lib/applet/page/components/input/TextEditor;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;", "textEditorsLayout", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;", "type", "", "inputId", "", "isEmbedded", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;JZ)V", "", "getCursorLine", "()I", "getEditTextContentHeight", "", "params", "Lcom/finogeeks/lib/applet/model/UpdateParams;", "getUpdateParamsOnUpdate", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/UpdateParams;", "", "init", "()V", "isShowConfirmBar", "()Z", "sendLineHeightAfterTextChanged", "Lcom/finogeeks/lib/applet/model/ShowParams;", "showParams", "setByShowParams", "(Lcom/finogeeks/lib/applet/model/ShowParams;)V", "confirmType", "setConfirmType", "(Ljava/lang/String;)V", "setInputType", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;", "editText", "password", "inputType", "(Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;Ljava/lang/Boolean;Ljava/lang/String;)V", "textAlign", "setTextAlign", "callbackId", "Lcom/finogeeks/lib/applet/model/UpdateInputParams;", "update", "(Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/UpdateInputParams;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class Input extends TextEditor {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.d$a */
    /* JADX INFO: compiled from: Input.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.d$b */
    /* JADX INFO: compiled from: Input.kt */
    static final class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            Input.this.m();
            if (Input.this.i().a()) {
                return true;
            }
            z.a(Input.this.getA(), null, 2, null);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.d$c */
    /* JADX INFO: compiled from: Input.kt */
    public static final class c extends NumberKeyListener {
        final /* synthetic */ String b;

        c(String str) {
            this.b = str;
        }

        @Override // android.text.method.NumberKeyListener
        protected char[] getAcceptedChars() {
            String str = this.b;
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1034364087) {
                    if (iHashCode == 95582509 && str.equals("digit")) {
                        return new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '.'};
                    }
                } else if (str.equals("number")) {
                    return new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ' '};
                }
            }
            return new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'X'};
        }

        @Override // android.text.method.KeyListener
        public int getInputType() {
            return 1;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Input(PageCore pageCore, TextEditorsLayout textEditorsLayout, TextEditorEditText.d type, long j, boolean z) {
        super(pageCore, textEditorsLayout, type, j, z);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(textEditorsLayout, "textEditorsLayout");
        Intrinsics.checkParameterIsNotNull(type, "type");
        j();
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public UpdateParams a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return (UpdateInputParams) e().fromJson(str, UpdateInputParams.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void b(ShowParams showParams) {
        Intrinsics.checkParameterIsNotNull(showParams, "showParams");
        super.b(showParams);
        c().setText(showParams.getDefaultValue());
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void c(ShowParams showParams) {
        Intrinsics.checkParameterIsNotNull(showParams, "showParams");
        ShowInputParams showInputParams = (ShowInputParams) showParams;
        boolean password = showInputParams.getPassword();
        a(c(), Boolean.valueOf(password), showInputParams.getType());
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public int d() {
        return c().getHeight();
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void j() {
        super.j();
        c().setOnEditorActionListener(new b());
        i().a("done");
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public boolean l() {
        return false;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void n() {
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public UpdateInputParams b(String str, String str2) {
        FLog.d$default("Input", "updateInput " + str + ", " + str2, null, 4, null);
        UpdateParams updateParamsB = super.b(str, str2);
        if (!(updateParamsB instanceof UpdateInputParams)) {
            updateParamsB = null;
        }
        UpdateInputParams updateInputParams = (UpdateInputParams) updateParamsB;
        if (updateInputParams == null) {
            return null;
        }
        Boolean password = updateInputParams.getPassword();
        String type = updateInputParams.getType();
        if (password != null || type != null) {
            a(c(), password, type);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inputId", updateInputParams.getInputId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (str2 != null) {
            getK().b(str2, jSONObject.toString());
        }
        return updateInputParams;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void c(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 3317767) {
                    if (iHashCode == 108511772 && str.equals("right")) {
                        c().setGravity(8388629);
                        return;
                    }
                } else if (str.equals("left")) {
                    c().setGravity(8388627);
                    return;
                }
            } else if (str.equals("center")) {
                c().setGravity(17);
                return;
            }
        }
        c().setGravity(8388627);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void a(TextEditorEditText editText, Boolean bool, String str) {
        Intrinsics.checkParameterIsNotNull(editText, "editText");
        editText.setInputType(Intrinsics.areEqual((Object) bool, (Object) true) ? 129 : 1);
        editText.setTextEditorInputType(str);
        if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{"number", "digit", "idcard"}), str)) {
            editText.setKeyListener(new c(str));
            editText.setCustomKeyboard(true);
        } else {
            editText.setCustomKeyboard(false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    @Override // com.finogeeks.lib.applet.page.n.input.TextEditor
    public void b(String str) {
        int i;
        i().a(u.a(str, "done"));
        TextEditorEditText textEditorEditTextC = c();
        if (str != null) {
            switch (str) {
                case "search":
                    i = 3;
                    break;
                case "go":
                    i = 2;
                    break;
                case "done":
                    i = 6;
                    break;
                case "next":
                    i = 5;
                    break;
                case "send":
                    i = 4;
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
