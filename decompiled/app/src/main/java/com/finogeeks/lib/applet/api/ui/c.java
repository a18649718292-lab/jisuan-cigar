package com.finogeeks.lib.applet.api.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.View;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.externallib.bottomsheet.menu.BottomSheetMenuItem;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DialogModule.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends BaseApi {
    private final Host a;
    private List<Dialog> b;

    /* JADX INFO: compiled from: DialogModule.java */
    class a implements View.OnClickListener {
        final /* synthetic */ ICallback b;

        a(c cVar, ICallback iCallback) {
            this.b = iCallback;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("confirm", false);
                jSONObject.put("cancel", true);
            } catch (JSONException unused) {
            }
            this.b.onSuccess(jSONObject);
        }
    }

    /* JADX INFO: compiled from: DialogModule.java */
    class b implements com.finogeeks.lib.applet.widget.e.f {
        final /* synthetic */ ICallback a;

        b(c cVar, ICallback iCallback) {
            this.a = iCallback;
        }

        @Override // com.finogeeks.lib.applet.widget.e.f
        public void a(String str, boolean z) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("confirm", true);
                if (z) {
                    jSONObject.put("content", str);
                }
                jSONObject.put("cancel", false);
            } catch (JSONException unused) {
            }
            this.a.onSuccess(jSONObject);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DialogModule.java */
    class DialogInterfaceOnDismissListenerC0014c implements DialogInterface.OnDismissListener {
        final /* synthetic */ com.finogeeks.lib.applet.widget.e b;

        DialogInterfaceOnDismissListenerC0014c(com.finogeeks.lib.applet.widget.e eVar) {
            this.b = eVar;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (c.this.b != null) {
                c.this.b.remove(this.b);
            }
        }
    }

    /* JADX INFO: compiled from: DialogModule.java */
    class d implements BottomSheetListener {
        private boolean a;
        final /* synthetic */ List b;
        final /* synthetic */ ICallback c;

        d(c cVar, List list, ICallback iCallback) {
            this.b = list;
            this.c = iCallback;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetDismissed(BottomSheet bottomSheet, Object obj, int i) {
            if (this.a) {
                return;
            }
            CallbackHandlerKt.cancelAsFail(this.c);
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetItemSelected(BottomSheet bottomSheet, MenuItem menuItem, Object obj) {
            JSONObject jSONObject = new JSONObject();
            if (menuItem.getItemId() != this.b.size() - 1) {
                try {
                    jSONObject.put("tapIndex", menuItem.getItemId());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                this.a = true;
                this.c.onSuccess(jSONObject);
            }
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetShown(BottomSheet bottomSheet, Object obj) {
        }
    }

    /* JADX INFO: compiled from: DialogModule.java */
    class e implements DialogInterface.OnDismissListener {
        final /* synthetic */ BottomSheet b;

        e(BottomSheet bottomSheet) {
            this.b = bottomSheet;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (c.this.b != null) {
                c.this.b.remove(this.b);
            }
        }
    }

    public c(Host host) {
        super(host.getL());
        this.a = host;
    }

    private void b(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString(ProtocolActivity.EXTRA_TITLE);
        String strOptString2 = jSONObject.optString("content");
        String strOptString3 = jSONObject.optString("placeholderText");
        boolean zOptBoolean = jSONObject.optBoolean("editable");
        boolean zOptBoolean2 = jSONObject.optBoolean("showCancel", true);
        String strOptString4 = jSONObject.optString("cancelText", getContext().getString(R.string.fin_applet_cancel));
        String strOptString5 = jSONObject.optString("cancelColor", "");
        String strOptString6 = jSONObject.optString("confirmText", getContext().getString(R.string.fin_applet_confirm));
        String strOptString7 = jSONObject.optString("confirmColor", "");
        com.finogeeks.lib.applet.widget.e eVar = new com.finogeeks.lib.applet.widget.e(getContext());
        eVar.setCancelable(false);
        eVar.setCanceledOnTouchOutside(false);
        eVar.d(strOptString);
        eVar.a(strOptString2, zOptBoolean, strOptString3);
        if (zOptBoolean2) {
            if (!TextUtils.isEmpty(strOptString5)) {
                eVar.b(strOptString5);
            }
            eVar.a(strOptString4, new a(this, iCallback));
        } else {
            eVar.b();
        }
        if (!TextUtils.isEmpty(strOptString7)) {
            eVar.c(strOptString7);
        }
        eVar.a(strOptString6, new b(this, iCallback));
        eVar.setOnDismissListener(new DialogInterfaceOnDismissListenerC0014c(eVar));
        eVar.show();
        this.b.add(eVar);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"showModal", "showActionSheet"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String str, JSONObject jSONObject, ICallback iCallback) {
        FLog.d("DialogModule", "invoke(" + str + ") param=" + jSONObject);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if ("showModal".equals(str)) {
            b(jSONObject, iCallback);
        } else if ("showActionSheet".equals(str)) {
            a(jSONObject, iCallback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        List<Dialog> list = this.b;
        if (list != null) {
            Iterator<Dialog> it = list.iterator();
            while (it.hasNext()) {
                it.next().dismiss();
            }
            this.b.clear();
            this.b = null;
        }
    }

    private void a(JSONObject jSONObject, ICallback iCallback) {
        Context context = getContext();
        ArrayList arrayList = new ArrayList();
        String strOptString = jSONObject.optString("alertText");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("itemList");
        String strOptString2 = jSONObject.optString("itemColor");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString3 = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString3)) {
                    SpannableString spannableString = new SpannableString(strOptString3);
                    if (!strOptString2.isEmpty()) {
                        spannableString.setSpan(new ForegroundColorSpan(ColorUtil.parseRGBA(strOptString2, -16777216)), 0, strOptString3.length(), 0);
                    }
                    arrayList.add(new BottomSheetMenuItem(context, i, spannableString, (Drawable) null));
                }
            }
            arrayList.add(new BottomSheetMenuItem(context, arrayList.size(), context.getString(R.string.fin_applet_cancel), (Drawable) null));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        BottomSheet.Builder listener = new BottomSheet.Builder(context, ThemeModeUtil.getBottomSheetStyle(this.a.getFinAppConfig().getUiConfig(), context)).setMenuItems(arrayList).setListener(new d(this, arrayList, iCallback));
        if (!TextUtils.isEmpty(strOptString)) {
            listener.setTitle(strOptString);
        }
        BottomSheet bottomSheetCreate = listener.create();
        bottomSheetCreate.setOnDismissListener(new e(bottomSheetCreate));
        bottomSheetCreate.show();
        this.b.add(bottomSheetCreate);
    }
}
