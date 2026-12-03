package com.finogeeks.lib.applet.page.n.input;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.PlaceholderStyle;
import com.finogeeks.lib.applet.model.ShowParams;
import com.finogeeks.lib.applet.model.Style;
import com.finogeeks.lib.applet.model.UpdateParams;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.ext.w;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.keyboard.IDKeyboard;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.keyboardaccessory.KeyboardAccessory;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.z;
import com.google.gson.Gson;
import com.huawei.hms.network.embedded.q2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TextEditor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001:\u0002µ\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH&¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b'\u0010(J\u001b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010)\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b-\u0010\u001cJ\u0015\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\nH&¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00102\u0006\u00104\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\u001fJ\u000f\u00106\u001a\u00020\u0010H\u0002¢\u0006\u0004\b6\u0010\u001cJ\r\u00107\u001a\u00020\u0010¢\u0006\u0004\b7\u0010\u001cJ?\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u00020%2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b;\u0010<J/\u0010>\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020%H\u0002¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b@\u0010\u0012J\u0017\u0010A\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\bA\u0010\u0012J\u0015\u0010C\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u000e¢\u0006\u0004\bC\u0010\u0012J\u001d\u0010E\u001a\u00020\u00102\u0006\u0010:\u001a\u00020%2\u0006\u0010D\u001a\u00020\n¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0010H\u0002¢\u0006\u0004\bG\u0010\u001cJ\u000f\u0010H\u001a\u00020\u0010H&¢\u0006\u0004\bH\u0010\u001cJ!\u0010I\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u00010%2\b\u0010)\u001a\u0004\u0018\u00010%¢\u0006\u0004\bI\u0010JJ3\u0010M\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u00010%2\b\u0010)\u001a\u0004\u0018\u00010%2\u0010\u0010L\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010K¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u00102\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\bO\u00101J\u001b\u0010Q\u001a\u00020\u00102\n\b\u0002\u0010P\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u00102\u0006\u0010S\u001a\u00020\nH\u0002¢\u0006\u0004\bT\u0010\u001fJ\u0017\u0010V\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\nH\u0002¢\u0006\u0004\bV\u0010\u001fJ\u0017\u0010W\u001a\u00020\u00102\u0006\u0010/\u001a\u00020.H&¢\u0006\u0004\bW\u00101J/\u0010W\u001a\u00020\u00102\u0006\u0010Y\u001a\u00020X2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\bW\u0010\\J!\u0010`\u001a\u00020\u00102\u0006\u0010]\u001a\u00020%2\b\u0010_\u001a\u0004\u0018\u00010^H\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\bb\u0010\u001fJ\u000f\u0010c\u001a\u00020\u0010H\u0002¢\u0006\u0004\bc\u0010\u001cJ\u0017\u0010f\u001a\u00020\u00102\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bf\u0010gJ\u0019\u0010i\u001a\u00020\u00102\b\u0010h\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\bi\u0010RJ\u0017\u0010j\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bj\u0010RJ\u0017\u0010l\u001a\u00020\u00102\u0006\u0010k\u001a\u00020\nH\u0004¢\u0006\u0004\bl\u0010\u001fJ\u0015\u0010m\u001a\u00020\u00102\u0006\u0010/\u001a\u00020.¢\u0006\u0004\bm\u00101J'\u0010o\u001a\u0004\u0018\u00010*2\b\u0010)\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010r\u001a\u00020\u00102\u0006\u0010q\u001a\u00020*H\u0002¢\u0006\u0004\br\u0010sR\u0017\u0010u\u001a\u00020t8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\"\u0010y\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u00103\"\u0004\b|\u0010\u001fR\u0011\u0010~\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b}\u0010!R\u001e\u0010Y\u001a\u00020X8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R!\u0010\u0087\u0001\u001a\u00030\u0083\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0080\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R!\u0010\u008c\u0001\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u0080\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u008d\u0001R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010z\u001a\u0004\b\u000b\u00103R\u0015\u0010\u0091\u0001\u001a\u00030\u008e\u00018F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R(\u0010\u0094\u0001\u001a\u00020d8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0005\b\u0098\u0001\u0010gR\u0018\u0010\u0099\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010zR\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010 \u0001\u001a\u00030\u009d\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¤\u0001\u001a\u00030¡\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001R!\u0010©\u0001\u001a\u00030¥\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0001\u0010\u0080\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030ª\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R!\u0010²\u0001\u001a\u00030®\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0001\u0010\u0080\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010³\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010´\u0001¨\u0006¶\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/TextEditor;", "", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;", "textEditorsLayout", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;", "type", "", "inputId", "", "isEmbedded", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;JZ)V", "", "height", "", "adjustTextEditorPosition", "(I)V", "delayMillis", "adjustTextEditorPositionDelayed", "(IJ)V", "", "pushUpDistance", "maxTranslationY", "adjustTextEditorsLayoutAndPageWebView", "(FF)V", "closeKeyboardSafely", "()V", "autoFocus", "focus", "(Z)V", "getCursorLine", "()I", "getEditTextContentHeight", "getFinalKeyboardHeight", "(I)I", "", TypedValues.Custom.S_COLOR, "getTextColorCompatDarkMode", "(Ljava/lang/String;)I", "params", "Lcom/finogeeks/lib/applet/model/UpdateParams;", "getUpdateParamsOnUpdate", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/UpdateParams;", "init", "Lcom/finogeeks/lib/applet/model/ShowParams;", "showParams", "insert", "(Lcom/finogeeks/lib/applet/model/ShowParams;)V", "isShowConfirmBar", "()Z", "hasFocus", "onFocusChange", "onKeyboardComplete", "onKeyboardConfirm", "event", "cursor", "value", "onKeyboardEvent", "(Ljava/lang/String;JILjava/lang/Integer;Ljava/lang/String;)V", "heightDp", "onKeyboardHeightChange", "(JIILjava/lang/String;)V", "onKeyboardHeightChanged", "onKeyboardShow", "orientation", "onOrientationChanged", "isKeyEventDel", "onSetKeyboardValue", "(Ljava/lang/String;Z)V", "openKeyboardSafely", "sendLineHeightAfterTextChanged", "sendToCurrentPage", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/webkit/ValueCallback;", "valueCallback", "sendToServiceJSBridge", "(Ljava/lang/String;Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "setByShowParams", "confirmType", "setConfirmType", "(Ljava/lang/String;)V", "disabled", "setDisabled", "holdKeyboard", "setHoldKeyboard", "setInputType", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;", "editText", "password", "inputType", "(Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;Ljava/lang/Boolean;Ljava/lang/String;)V", "placeholder", "Lcom/finogeeks/lib/applet/model/PlaceholderStyle;", "placeholderStyle", "setPlaceholderAndStyle", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/model/PlaceholderStyle;)V", "setSelection", "setSoftInputModeAdjustNothing", "Lcom/finogeeks/lib/applet/model/Style;", "style", "setStyle", "(Lcom/finogeeks/lib/applet/model/Style;)V", "textAlign", "setTextAlign", "setTextColorCompatDarkMode", "enabled", "setVerticalScrollBarEnabled", "show", "callbackId", "update", "(Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/UpdateParams;", "updateParams", "updateInputValueAndLineHeight", "(Lcom/finogeeks/lib/applet/model/UpdateParams;)V", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "adjustPosition", "Z", "getAdjustPosition", "setAdjustPosition", "getCurrentKeyboardHeight", "currentKeyboardHeight", "editText$delegate", "Lkotlin/Lazy;", "getEditText$finapplet_release", "()Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;", "Lcom/google/gson/Gson;", "gSon$delegate", "getGSon", "()Lcom/google/gson/Gson;", "gSon", "Landroid/os/Handler;", "handler$delegate", "getHandler", "()Landroid/os/Handler;", "handler", "J", "Lcom/finogeeks/lib/applet/page/components/keyboard/IDKeyboard;", "getKeyboard", "()Lcom/finogeeks/lib/applet/page/components/keyboard/IDKeyboard;", "keyboard", "lastDownKeycode", "I", "mStyle", "Lcom/finogeeks/lib/applet/model/Style;", "getMStyle", "()Lcom/finogeeks/lib/applet/model/Style;", "setMStyle", "needDealyAdjustFoucus", "Lcom/finogeeks/lib/applet/page/PageCore;", "getPageCore", "()Lcom/finogeeks/lib/applet/page/PageCore;", "Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "getPageWebView", "()Lcom/finogeeks/lib/applet/page/view/webview/FinPageWebView;", "pageWebView", "Landroid/view/View;", "getPageWebViewInnerView", "()Landroid/view/View;", "pageWebViewInnerView", "Lcom/finogeeks/lib/applet/page/components/input/Properties;", "properties$delegate", "getProperties", "()Lcom/finogeeks/lib/applet/page/components/input/Properties;", "properties", "Lcom/finogeeks/lib/applet/page/components/input/ITextEditorManager;", "getTextEditorManager", "()Lcom/finogeeks/lib/applet/page/components/input/ITextEditorManager;", "textEditorManager", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorWatcher;", "textEditorWatcher$delegate", "getTextEditorWatcher", "()Lcom/finogeeks/lib/applet/page/components/input/TextEditorWatcher;", "textEditorWatcher", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class TextEditor {
    static final /* synthetic */ KProperty[] p = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextEditor.class), "editText", "getEditText$finapplet_release()Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextEditor.class), "gSon", "getGSon()Lcom/google/gson/Gson;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextEditor.class), "handler", "getHandler()Landroid/os/Handler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextEditor.class), "textEditorWatcher", "getTextEditorWatcher()Lcom/finogeeks/lib/applet/page/components/input/TextEditorWatcher;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextEditor.class), "properties", "getProperties()Lcom/finogeeks/lib/applet/page/components/input/Properties;"))};
    private final FragmentActivity a;
    private final Lazy b;
    public Style c;
    private boolean d;
    private boolean e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private int i;
    private final Lazy j;
    private final PageCore k;
    private final TextEditorsLayout l;
    private final TextEditorEditText.d m;
    private final long n;
    private final boolean o;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$a */
    /* JADX INFO: compiled from: TextEditor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$b */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i) {
            super(1);
            this.c = i;
        }

        public final void a(int i) {
            int iA;
            int height = TextEditor.this.getK().getE0().p().getHeight();
            int[] iArr = new int[2];
            TextEditor.this.q().getLocationOnScreen(iArr);
            int i2 = iArr[1];
            int iD = TextEditor.this.d();
            Float offsetTop = TextEditor.this.g().getOffsetTop();
            if (offsetTop != null) {
                int scrollY = TextEditor.this.r().getScrollY();
                iA = com.finogeeks.lib.applet.modules.ext.m.a(TextEditor.this.getA(), offsetTop.floatValue()) - scrollY;
                int i3 = height - i2;
                int i4 = iA + iD;
                if (i4 < 0) {
                    int i5 = (-i4) + i3;
                    if (scrollY < i5) {
                        TextEditor.this.r().scrollBy(0, -scrollY);
                        iA += scrollY;
                    } else {
                        TextEditor.this.r().scrollBy(0, -i5);
                        iA = i3 - iD;
                    }
                } else if (iA > i3) {
                    TextEditor.this.r().scrollBy(0, i4 - i3);
                    iA = i3 - iD;
                } else if (i4 > i3) {
                    FLog.d$default("TextEditor", "inputBottomToPageWebViewTop > pageWebViewTopToRootViewBottom", null, 4, null);
                } else {
                    FLog.d$default("TextEditor", "inputBottomToPageWebViewTop <= pageWebViewTopToRootViewBottom", null, 4, null);
                }
            } else {
                iA = com.finogeeks.lib.applet.modules.ext.m.a(TextEditor.this.getA(), TextEditor.this.g().getTop());
            }
            int height2 = TextEditor.this.r().getHeight();
            float fA = com.finogeeks.lib.applet.modules.ext.m.a(TextEditor.this.getA(), TextEditor.this.g().getMarginBottom());
            float fMax = Math.max(0.0f, Math.min((height2 - iA) - iD, fA));
            int i6 = this.c + i;
            float f = i6 + fMax;
            float f2 = iA + i2;
            float f3 = (height - f2) - iD;
            float fMax2 = Math.max(f - f3, 0.0f);
            int i7 = (height - i2) - height2;
            float fMax3 = Math.max(i6 - i7, 0);
            TextEditor.this.a(fMax2, fMax3);
            FLog.d$default("TextEditor", "pageWebViewLocationYOnScreen: " + i2 + "\npagWebViewTopToRootViewTop: " + i2 + "\npageWebViewBottomToRootViewBottom: " + i7 + "\npageWebViewInnerViewHeight: " + height2 + "\ninputTopToPageWebViewTop: " + iA + "\ninputTopToRootViewTop: " + f2 + "\ninputContentHeight: " + iD + "\ninputBottomToRootViewBottom: " + f3 + "\ncursorSpacing: " + fA + "\ncursorSpacingToKeyboardArea: " + fMax + "\nheight: " + this.c + "\nkeyboardExtensionHeight: " + i + "\nkeyboardAreaHeight: " + f + "\nmaxTranslationY: " + fMax3 + "\npushUpDistance: " + fMax2, null, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$c */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class c implements Runnable {
        final /* synthetic */ int c;

        c(int i) {
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextEditor.this.c(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$d */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class d extends Lambda implements Function0<TextEditorEditText> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextEditorEditText invoke() {
            return new TextEditorEditText(new ContextThemeWrapper(TextEditor.this.getA(), R.style.FinAppletTextAreaStyle), TextEditor.this.getK(), TextEditor.this.n, TextEditor.this.m, TextEditor.this.getO());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$e */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class e implements Runnable {
        final /* synthetic */ boolean c;

        e(boolean z) {
            this.c = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextEditor.this.c().requestFocus();
            TextEditor.this.f(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$f */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class f extends Lambda implements Function0<Gson> {
        public static final f b = new f();

        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new Gson();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$g */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class g extends Lambda implements Function0<Handler> {
        public static final g b = new g();

        g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$h */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class h implements View.OnFocusChangeListener {
        h() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            TextEditor.this.c(z);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$i */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class i implements View.OnKeyListener {
        i() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent event) {
            Intrinsics.checkExpressionValueIsNotNull(event, "event");
            if (event.getAction() != 0) {
                return false;
            }
            TextEditor.this.i = i;
            if (TextEditor.this.i != 67) {
                return false;
            }
            Editable value = TextEditor.this.c().getText();
            Intrinsics.checkExpressionValueIsNotNull(value, "value");
            if (value.length() != 0 && TextEditor.this.c().getSelectionStart() != 0) {
                return false;
            }
            TextEditor.this.a(value.toString(), true);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$j */
    /* JADX INFO: compiled from: TextEditor.kt */
    public static final class j implements EnhancedEditText.a.InterfaceC0106a {
        j() {
        }

        @Override // com.finogeeks.lib.applet.page.n.input.EnhancedEditText.a.InterfaceC0106a
        public void a(CharSequence charSequence, int i) {
            Editable text;
            int j = TextEditor.this.c().getJ();
            if (j > 0 && (text = TextEditor.this.c().getText()) != null && text.length() >= j) {
                TextEditor.this.a(text.toString(), false);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$k */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (TextEditor.this.b() == 0) {
                TextEditor.this.c().clearFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$l */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextEditor textEditor = TextEditor.this;
            textEditor.a(textEditor.b(), 20L);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$m */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class m extends Lambda implements Function0<com.finogeeks.lib.applet.page.n.input.e> {
        public static final m b = new m();

        m() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.page.n.input.e invoke() {
            return new com.finogeeks.lib.applet.page.n.input.e(false, null, 0, null, false, null, null, 0, 0, false, 1023, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$n */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class n extends Lambda implements Function0<Unit> {
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(int i, int i2) {
            super(0);
            this.c = i;
            this.d = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i = this.c;
            if (i < -1) {
                TextEditor.this.c().setSelection(this.d);
                return;
            }
            if (i < 0) {
                TextEditor.this.c().setSelection(this.d);
            } else if (i > this.d) {
                TextEditor.this.c().setSelection(this.d);
            } else {
                TextEditor.this.c().setSelection(this.c);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.i$o */
    /* JADX INFO: compiled from: TextEditor.kt */
    static final class o extends Lambda implements Function0<TextEditorWatcher> {
        o() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextEditorWatcher invoke() {
            return new TextEditorWatcher(TextEditor.this);
        }
    }

    static {
        new a(null);
    }

    public TextEditor(PageCore pageCore, TextEditorsLayout textEditorsLayout, TextEditorEditText.d type, long j2, boolean z) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(textEditorsLayout, "textEditorsLayout");
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.k = pageCore;
        this.l = textEditorsLayout;
        this.m = type;
        this.n = j2;
        this.o = z;
        this.a = pageCore.getD0();
        this.b = LazyKt.lazy(new d());
        this.d = true;
        this.f = LazyKt.lazy(f.b);
        this.g = LazyKt.lazy(g.b);
        this.h = LazyKt.lazy(new o());
        this.i = -1;
        this.j = LazyKt.lazy(m.b);
    }

    private final void o() {
        if (c().getH()) {
            f().a();
        } else {
            z.a(this.a, c());
        }
        if (b() == 0) {
            a(0, 20L);
        }
    }

    private final Handler p() {
        Lazy lazy = this.g;
        KProperty kProperty = p[2];
        return (Handler) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.finogeeks.lib.applet.p009page.view.webview.h q() {
        return this.k.getPageWebView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View r() {
        return q().getInnerView();
    }

    private final com.finogeeks.lib.applet.page.n.input.c s() {
        return this.k.getP();
    }

    private final TextEditorWatcher t() {
        Lazy lazy = this.h;
        KProperty kProperty = p[3];
        return (TextEditorWatcher) lazy.getValue();
    }

    private final void u() {
        if (c().d() || c().c()) {
            c().e();
            long e2 = c().getE();
            int selectionStart = c().getSelectionStart();
            Editable text = c().getText();
            String strG = u.g(text != null ? text.toString() : null);
            a(e2, 0, selectionStart, strG);
            a("custom_event_onKeyboardComplete", e2, 0, Integer.valueOf(selectionStart), strG);
            this.k.y();
            this.k.b(c().getE());
        }
    }

    private final void v() {
        if (c().getH()) {
            f().b();
        } else {
            f().a();
            z.a(c());
        }
    }

    private final void w() {
        this.k.v();
        this.a.getWindow().setSoftInputMode(48);
        if (com.finogeeks.lib.applet.modules.ext.a.e(this.a)) {
            com.finogeeks.lib.applet.modules.ext.a.a(this.a, null, null, PlayerWindowManager.INSTANCE.isInFullscreenMode(), 3, null);
        }
    }

    public abstract UpdateParams a(String str);

    public abstract void a(TextEditorEditText textEditorEditText, Boolean bool, String str);

    public abstract void b(String str);

    public final TextEditorEditText c() {
        Lazy lazy = this.b;
        KProperty kProperty = p[0];
        return (TextEditorEditText) lazy.getValue();
    }

    public abstract void c(ShowParams showParams);

    public abstract void c(String str);

    public abstract int d();

    public final Gson e() {
        Lazy lazy = this.f;
        KProperty kProperty = p[1];
        return (Gson) lazy.getValue();
    }

    public final IDKeyboard f() {
        return this.k.getE0().y();
    }

    public final Style g() {
        Style style = this.c;
        if (style == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyle");
        }
        return style;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PageCore getK() {
        return this.k;
    }

    public final com.finogeeks.lib.applet.page.n.input.e i() {
        Lazy lazy = this.j;
        KProperty kProperty = p[4];
        return (com.finogeeks.lib.applet.page.n.input.e) lazy.getValue();
    }

    public void j() {
        this.l.addView(c(), new FrameLayout.LayoutParams(-1, -1));
        c().setVerticalScrollBarEnabled(false);
        c().setPadding(0, 0, 0, 0);
        c().setOnFocusChangeListener(new h());
        c().addTextChangedListener(t());
        c().setOnKeyListener(new i());
        c().a(new j());
        this.e = true;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getO() {
        return this.o;
    }

    public abstract boolean l();

    public final void m() {
        JSONObject jSONObject = new JSONObject();
        try {
            String string = c().getText().toString();
            jSONObject.put("inputId", c().getE());
            jSONObject.put("value", string);
            jSONObject.put("cursor", c().getSelectionStart());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        a("custom_event_onKeyboardConfirm", jSONObject.toString());
    }

    public abstract void n();

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(boolean z) {
        long e2 = c().getE();
        boolean zA = c().a();
        FLog.d$default("TextEditor", "onFocusChange " + e2 + ", " + zA + ", " + z, null, 4, null);
        if (zA) {
            if (!z) {
                if (!i().d()) {
                    o();
                }
                u();
                t().a();
                c().setVisibility(8);
                return;
            }
            s().a(this);
            c().f();
            t().b();
            if (c().getH()) {
                f().setEditText(c());
            }
            e(i().d());
            v();
            int iB = b();
            if (iB > 0) {
                e(iB);
                a(iB, 20L);
            }
        }
    }

    private final void e(String str) {
        c().setTextColor(d(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(boolean z) {
        int iB = i().b();
        int iH = i().h();
        int iG = i().g();
        int length = c().length();
        n nVar = new n(iB, length);
        if (!z) {
            nVar.invoke2();
            return;
        }
        if (iH < -1) {
            if (iG < -1) {
                c().setSelection(length);
                return;
            }
            if (iG < 0) {
                c().setSelection(length);
                return;
            } else if (iG > length) {
                c().setSelection(length);
                return;
            } else {
                c().setSelection(iG);
                return;
            }
        }
        if (iH < 0) {
            nVar.invoke2();
            return;
        }
        if (iH > length) {
            if (iG < -1) {
                c().setSelection(length);
                return;
            }
            if (iG < 0) {
                c().setSelection(length);
                return;
            } else if (iG > length) {
                c().setSelection(length);
                return;
            } else {
                c().setSelection(iG);
                return;
            }
        }
        if (iG < -1) {
            c().setSelection(iH, length);
            return;
        }
        if (iG < 0) {
            c().setSelection(iH, length);
        } else if (iG > length) {
            c().setSelection(iH, length);
        } else {
            c().setSelection(iH, iG);
        }
    }

    public final void d(ShowParams showParams) {
        Intrinsics.checkParameterIsNotNull(showParams, "showParams");
        b(showParams);
        b(showParams.getFocus());
    }

    private final void e(int i2) {
        if (c().d()) {
            return;
        }
        c().g();
        long e2 = c().getE();
        int selectionStart = c().getSelectionStart();
        Editable text = c().getText();
        String strG = u.g(text != null ? text.toString() : null);
        this.k.a(e2, i2, l());
        int iB = (int) com.finogeeks.lib.applet.modules.ext.m.b(this.a, d(i2));
        a(e2, iB, selectionStart, strG);
        a(this, "custom_event_onKeyboardShow", e2, iB, null, null, 24, null);
    }

    private final int d(String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            boolean zAreEqual = Intrinsics.areEqual(ThemeModeUtil.getCurrentThemeMode(this.a), "dark");
            boolean darkMode = this.k.getE0().getAppConfig().getDarkMode();
            Regex regex = new Regex("^#\\w{0,2}0{6}$");
            if (zAreEqual && darkMode && regex.matches(str)) {
                return ColorUtil.parseColor("#FFFFFF");
            }
            return ColorUtil.parseColor(str);
        }
        return ColorUtil.parseColor(str);
    }

    public final int b() {
        if (c().getH()) {
            if (f().getVisibility() == 0) {
                return f().getKeyboardHeight();
            }
            return 0;
        }
        return this.k.getKeyboardHeightProvider().getC();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FragmentActivity getA() {
        return this.a;
    }

    public final void a(ShowParams showParams) {
        Intrinsics.checkParameterIsNotNull(showParams, "showParams");
        b(showParams);
        if (showParams.getFocus()) {
            b(true);
        }
    }

    public void b(ShowParams showParams) {
        Intrinsics.checkParameterIsNotNull(showParams, "showParams");
        w();
        d(showParams.getDisabled());
        this.d = showParams.getAdjustPosition();
        c().setTypeface(Typeface.SANS_SERIF);
        c(showParams);
        b(showParams.getConfirmType());
        a(showParams.getStyle());
        c().setMaxLength(showParams.getMaxLength());
        a(showParams.getPlaceholder(), showParams.getPlaceholderStyle());
        com.finogeeks.lib.applet.page.n.input.e eVarI = i();
        eVarI.a(showParams.getConfirmHold());
        eVarI.b(showParams.getHoldKeyboard());
        Integer cursor = showParams.getCursor();
        eVarI.a(cursor != null ? cursor.intValue() : -1);
        Integer selectionStart = showParams.getSelectionStart();
        eVarI.c(selectionStart != null ? selectionStart.intValue() : -1);
        Integer selectionEnd = showParams.getSelectionEnd();
        eVarI.b(selectionEnd != null ? selectionEnd.intValue() : -1);
        eVarI.b(showParams.getData());
    }

    protected final void a(boolean z) {
        c().setVerticalScrollBarEnabled(z);
    }

    private final void a(UpdateParams updateParams) {
        int iA;
        String value = updateParams.getValue();
        boolean z = value != null;
        String string = null;
        if (z) {
            Editable text = c().getText();
            if (Intrinsics.areEqual(value, text != null ? text.toString() : null)) {
                FLog.d$default("TextEditor", "updateInputValueAndLineHeight value equals", null, 4, null);
                z = false;
            }
        }
        Style style = updateParams.getStyle();
        Double lineHeight = style != null ? style.getLineHeight() : null;
        boolean z2 = lineHeight != null && this.m == TextEditorEditText.d.TEXTAREA;
        if (z2) {
            FragmentActivity fragmentActivity = this.a;
            if (lineHeight == null) {
                Intrinsics.throwNpe();
            }
            iA = com.finogeeks.lib.applet.modules.ext.m.a(fragmentActivity, (float) lineHeight.doubleValue());
            Object tag = c().getTag(R.id.fin_applet_line_height);
            if (!(tag instanceof Integer)) {
                tag = null;
            }
            Integer num = (Integer) tag;
            if (num != null && iA == num.intValue()) {
                z2 = false;
            }
            if (z2 && value == null && c().getText() == null) {
                z2 = false;
            }
        } else {
            iA = 0;
        }
        if (z || z2) {
            t().a();
            if (z2 && value == null) {
                string = c().getText().toString();
            }
            c().getText().clear();
            if (z2) {
                if (value == null) {
                    value = u.g(string);
                }
                SpannableString spannableString = new SpannableString(value);
                spannableString.setSpan(new com.finogeeks.lib.applet.widget.a(iA), 0, value.length(), 18);
                c().setTag(R.id.fin_applet_line_height, Integer.valueOf(iA));
                c().append(spannableString);
            } else {
                c().append(value);
            }
            t().b();
        }
    }

    private final void d(boolean z) {
        boolean z2 = !z;
        c().setEnabled(z2);
        c().setClickable(z2);
        c().setLongClickable(z2);
    }

    private final void e(boolean z) {
        i().b(z);
        if (c().hasFocus()) {
            this.k.setHoldKeyboard(Boolean.valueOf(z));
        }
    }

    private final int d(int i2) {
        if (i2 <= 0) {
            return 0;
        }
        int iIntValue = s.a(Integer.valueOf(this.k.getB().a())).intValue();
        if (iIntValue <= 0) {
            if (!l()) {
                return i2;
            }
            iIntValue = s.a(Integer.valueOf(this.k.getC().d())).intValue();
        }
        return i2 + iIntValue;
    }

    private final void b(boolean z) {
        c().setVisibility(0);
        if (this.e) {
            c().postDelayed(new e(z), 300L);
            this.e = false;
        } else {
            f(z);
            c().requestFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(int i2) {
        b bVar = new b(i2);
        if (i2 > 0) {
            KeyboardAccessory keyboardAccessoryA = this.k.a(c().getE());
            if (keyboardAccessoryA != null && w.b(keyboardAccessoryA)) {
                bVar.a(keyboardAccessoryA.getHeight());
                return;
            } else if (l()) {
                bVar.a(this.k.getTextAreaConfirmBar().getHeight());
                return;
            } else {
                bVar.a(0);
                return;
            }
        }
        a(0.0f, 0.0f);
    }

    public UpdateParams b(String str, String str2) {
        String strE;
        FLog.d$default("TextEditor", "update " + str + ", " + str2, null, 4, null);
        UpdateParams updateParamsA = a(str);
        if (updateParamsA == null) {
            return null;
        }
        w();
        if (c().getE() != updateParamsA.getInputId()) {
            return null;
        }
        Boolean adjustPosition = updateParamsA.getAdjustPosition();
        if (adjustPosition != null) {
            this.d = adjustPosition.booleanValue();
        }
        String placeholder = updateParamsA.getPlaceholder();
        PlaceholderStyle placeholderStyle = updateParamsA.getPlaceholderStyle();
        if (placeholder != null || placeholderStyle != null) {
            if (placeholder == null) {
                if ((!Intrinsics.areEqual(placeholderStyle, i().f())) && (strE = i().e()) != null) {
                    a(strE, placeholderStyle);
                }
            } else if (Intrinsics.areEqual(placeholder, i().e())) {
                if (placeholderStyle != null && (!Intrinsics.areEqual(placeholderStyle, i().f()))) {
                    a(placeholder, placeholderStyle);
                }
            } else {
                if (placeholderStyle == null) {
                    placeholderStyle = i().f();
                }
                a(placeholder, placeholderStyle);
            }
        }
        Boolean holdKeyboard = updateParamsA.getHoldKeyboard();
        if (holdKeyboard != null) {
            e(holdKeyboard.booleanValue());
        }
        Boolean confirmHold = updateParamsA.getConfirmHold();
        if (confirmHold != null) {
            i().a(confirmHold.booleanValue());
        }
        String confirmType = updateParamsA.getConfirmType();
        if (confirmType != null) {
            b(confirmType);
        }
        Style style = updateParamsA.getStyle();
        if (style != null) {
            a(style);
        }
        a(updateParamsA);
        Integer cursor = updateParamsA.getCursor();
        if (cursor != null) {
            i().a(cursor.intValue());
        }
        Integer selectionStart = updateParamsA.getSelectionStart();
        if (selectionStart != null) {
            i().c(selectionStart.intValue());
        }
        Integer selectionEnd = updateParamsA.getSelectionEnd();
        if (selectionEnd != null) {
            i().b(selectionEnd.intValue());
        }
        String data = updateParamsA.getData();
        if (data != null) {
            i().b(data);
        }
        Integer maxLength = updateParamsA.getMaxLength();
        if (maxLength != null) {
            c().setMaxLength(maxLength.intValue());
        }
        Boolean disabled = updateParamsA.getDisabled();
        if (disabled != null) {
            d(disabled.booleanValue());
        }
        Boolean focus = updateParamsA.getFocus();
        if (focus != null) {
            if (Intrinsics.areEqual((Object) focus, (Object) true)) {
                b(true);
            } else {
                c().clearFocus();
            }
        }
        return updateParamsA;
    }

    private final void a(Style style) {
        boolean z;
        int iA;
        this.c = style;
        e(style.getColor());
        c().setBackground(null);
        c(style.getTextAlign());
        c().setTextSize(style.getFontSize());
        ViewGroup.LayoutParams layoutParams = c().getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            int iA2 = com.finogeeks.lib.applet.modules.ext.m.a(this.a, style.getLeft());
            boolean z2 = true;
            boolean z3 = false;
            if (layoutParams2.leftMargin != iA2) {
                layoutParams2.leftMargin = iA2;
                z = true;
            } else {
                z = false;
            }
            FragmentActivity fragmentActivity = this.a;
            Float offsetTop = style.getOffsetTop();
            int iA3 = com.finogeeks.lib.applet.modules.ext.m.a(fragmentActivity, offsetTop != null ? offsetTop.floatValue() : style.getTop());
            if (layoutParams2.topMargin != iA3) {
                layoutParams2.topMargin = iA3;
                z = true;
            }
            int iA4 = com.finogeeks.lib.applet.modules.ext.m.a(this.a, style.getWidth());
            if (layoutParams2.width != iA4) {
                layoutParams2.width = iA4;
                z = true;
            }
            int iA5 = com.finogeeks.lib.applet.modules.ext.m.a(this.a, style.getHeight());
            if (layoutParams2.height != iA5) {
                layoutParams2.height = iA5;
                z = true;
            }
            Float maxHeight = style.getMaxHeight();
            if (maxHeight == null || maxHeight.floatValue() <= 0 || c().getMaxHeight() == (iA = com.finogeeks.lib.applet.modules.ext.m.a(this.a, maxHeight.floatValue()))) {
                z2 = z;
            } else {
                c().setMaxHeight(iA);
                z3 = true;
            }
            if (z2) {
                if (!z3) {
                    c().requestLayout();
                }
                if (c().hasFocus()) {
                    a(b(), 20L);
                    return;
                }
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    private final void a(String str, PlaceholderStyle placeholderStyle) {
        i().c(str);
        i().a(placeholderStyle);
        TextEditorEditText textEditorEditTextC = c();
        CharSequence charSequence = str;
        if (placeholderStyle != null) {
            c().setHintTextColor(d(placeholderStyle.getColor()));
            SpannableString spannableString = new SpannableString(str);
            if (Intrinsics.areEqual(placeholderStyle.getFontWeight(), "bold")) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            }
            spannableString.setSpan(new AbsoluteSizeSpan((int) placeholderStyle.getFontSize(), true), 0, spannableString.length(), 33);
            charSequence = spannableString;
        }
        textEditorEditTextC.setHint(charSequence);
    }

    public final void a(int i2) {
        long e2 = c().getE();
        boolean zA = c().a();
        boolean zHasFocus = c().hasFocus();
        FLog.d$default("TextEditor", "onKeyboardHeightChanged " + e2 + ", " + zA + ", " + zHasFocus + ", " + i2, null, 4, null);
        if (zA) {
            if (i2 > 0) {
                if (!zHasFocus) {
                    return;
                } else {
                    e(i2);
                }
            } else if (zHasFocus) {
                if (c().getH()) {
                    if (f().getVisibility() != 0) {
                        c().clearFocus();
                    }
                } else {
                    c().postDelayed(new k(), 500L);
                }
            }
            a(i2, 20L);
        }
    }

    public final void b(int i2) {
        if (i2 == 2) {
            s().a();
            return;
        }
        c(0);
        Editable text = c().getText();
        a(u.g(text != null ? text.toString() : null), false);
        this.k.postDelayed(new l(), 200L);
    }

    public static /* synthetic */ void a(TextEditor textEditor, int i2, long j2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                j2 = -1;
            }
            textEditor.a(i2, j2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: adjustTextEditorPositionDelayed");
    }

    public final void a(int i2, long j2) {
        if (j2 < 1) {
            c(i2);
        } else {
            p().postDelayed(new c(i2), j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(float f2, float f3) {
        float f4 = 0;
        if (f2 > f4) {
            if (this.d) {
                float f5 = f2 - f3;
                if (f5 > f4) {
                    s().a(Float.valueOf(-f3), Integer.valueOf((int) Math.min(f5, ((q().getContentHeight() * q().getScale()) - r().getHeight()) - r().getScrollY())));
                    return;
                } else {
                    s().a(Float.valueOf(-f2), (Integer) null);
                    return;
                }
            }
            return;
        }
        if (b() > 0) {
            return;
        }
        s().a(Float.valueOf(0.0f), Integer.valueOf(-s().c()));
    }

    private final void a(long j2, int i2, int i3, String str) {
        a("custom_event_onkeyboardheightchange", j2, i2, Integer.valueOf(i3), str);
    }

    static /* synthetic */ void a(TextEditor textEditor, String str, long j2, int i2, Integer num, String str2, int i3, Object obj) {
        if (obj == null) {
            textEditor.a(str, j2, i2, (i3 & 8) != 0 ? null : num, (i3 & 16) != 0 ? null : str2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onKeyboardEvent");
    }

    private final void a(String str, long j2, int i2, Integer num, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inputId", j2);
            jSONObject.put("height", i2);
            jSONObject.putOpt("cursor", num);
            jSONObject.putOpt("value", str2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        String string = jSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "result.toString()");
        FLog.d$default("TextEditor", str + " : " + string, null, 4, null);
        a(str, string);
    }

    public final void a(String value, boolean z) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inputId", c().getE());
            jSONObject.put("value", value);
            jSONObject.put("cursor", c().getSelectionStart());
            jSONObject.put("isTongceng", false);
            jSONObject.put("data", i().c());
            if (z || this.i == 67) {
                jSONObject.put("keyCode", 8);
            }
            this.i = -1;
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        String string = jSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "data.toString()");
        a("custom_event_setKeyboardValue", string, (ValueCallback<String>) null);
        a("custom_event_setKeyboardValue", string);
    }

    public final void a(String str, String str2) {
        FLog.d$default("TextEditor", "sendToCurrentPage " + str + ", " + str2, null, 4, null);
        PageCore.a(this.k, str, str2, null, null, 12, null);
    }

    public final void a(String str, String str2, ValueCallback<String> valueCallback) {
        this.k.getE0().sendToServiceJSBridge(str, str2, Integer.valueOf(q().getViewId()), valueCallback);
    }

    public static /* synthetic */ void a(TextEditor textEditor, TextEditorEditText textEditorEditText, Boolean bool, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                bool = null;
            }
            if ((i2 & 4) != 0) {
                str = null;
            }
            textEditor.a(textEditorEditText, bool, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setInputType");
    }
}
