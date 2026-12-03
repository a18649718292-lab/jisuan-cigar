package com.finogeeks.mop.contact.apis;

import android.app.Activity;
import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.ContactsContract;
import android.view.MenuItem;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.AppletApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.externallib.bottomsheet.menu.BottomSheetMenuItem;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.mop.contact.R;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.bt;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: compiled from: ContactPlugin.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u001eR\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(¨\u0006*"}, d2 = {"Lcom/finogeeks/mop/contact/apis/ContactPlugin;", "Lcom/finogeeks/lib/applet/api/AppletApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "appId", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "addPhoneContact", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "addPhoneContactToExistContact", "chooseContact", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "createNewPhoneContact", "intent", "", "fillIntent", "(Landroid/content/Intent;Lorg/json/JSONObject;)Z", "registerCallback", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "contact_release"}, k = 1, mv = {1, 4, 0})
public final class ContactPlugin extends AppletApi {
    private final FragmentActivity a;
    private final Host b;

    /* JADX INFO: compiled from: ContactPlugin.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ContactPlugin.kt */
    public static final class b implements BottomSheetListener {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;

        b(JSONObject jSONObject, ICallback iCallback) {
            this.b = jSONObject;
            this.c = iCallback;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetDismissed(BottomSheet bottomSheet, Object obj, int i) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetItemSelected(BottomSheet bottomSheet, MenuItem menuItem, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            Intrinsics.checkParameterIsNotNull(menuItem, "menuItem");
            int itemId = menuItem.getItemId();
            if (itemId == 0) {
                ContactPlugin.this.c(this.b, this.c);
            } else {
                if (itemId != 1) {
                    return;
                }
                ContactPlugin.this.b(this.b, this.c);
            }
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetShown(BottomSheet bottomSheet, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: compiled from: ContactPlugin.kt */
    static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(JSONObject jSONObject, ICallback iCallback, String str) {
            super(1);
            this.b = jSONObject;
            this.c = iCallback;
            this.d = str;
        }

        public final void a(boolean z) {
            if (z) {
                ContactPlugin.this.a(this.b, this.c);
            } else {
                CallbackHandlerKt.authDeny(this.c, this.d);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: ContactPlugin.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ICallback iCallback) {
            super(0);
            this.b = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ContactPlugin.this.a(this.b);
        }
    }

    /* JADX INFO: compiled from: ContactPlugin.kt */
    static final class e extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ ICallback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ICallback iCallback) {
            super(1);
            this.a = iCallback;
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            CallbackHandlerKt.fail(this.a, ":system permission denied");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: ContactPlugin.kt */
    static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(ICallback iCallback) {
            super(0);
            this.a = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CallbackHandlerKt.fail(this.a, ":system permission denied");
        }
    }

    /* JADX INFO: compiled from: ContactPlugin.kt */
    public static final class g implements Application.ActivityLifecycleCallbacks {
        private boolean a;
        final /* synthetic */ ICallback c;

        g(ICallback iCallback) {
            this.c = iCallback;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            if ((!Intrinsics.areEqual(activity, ContactPlugin.this.a)) || this.a) {
                return;
            }
            this.a = true;
            ContactPlugin.this.a.getApplication().unregisterActivityLifecycleCallbacks(this);
            this.c.onSuccess(new JSONObject());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactPlugin(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.a = host.getL();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"addPhoneContact", "chooseContact", "selectPhoneContact"};
    }

    @Override // com.finogeeks.lib.applet.api.AppletApi
    public void invoke(String appId, String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode != -1889072621) {
            if (iHashCode != 173837833) {
                if (iHashCode != 1195251182 || !event.equals("selectPhoneContact")) {
                    return;
                }
            } else if (!event.equals("chooseContact")) {
                return;
            }
            PermissionKt.askForPermissions(this.a, null, "android.permission.READ_CONTACTS").onGranted(new d(callback)).onDenied(new e(callback)).onDisallowByApplet((Function0<Unit>) new f(callback)).go();
            return;
        }
        if (event.equals("addPhoneContact")) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            AppletScopeManager appletScopeManager = new AppletScopeManager(context, appId);
            ScopeRequest scopeRequest = new ScopeRequest();
            scopeRequest.addScope(AppletScopeBean.SCOPE_CONTACT);
            appletScopeManager.requestScope(this.b, scopeRequest, new c(param, callback, event));
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onActivityResult(int requestCode, int resultCode, Intent data, ICallback callback) {
        Uri data2;
        if (requestCode != 478 || resultCode != -1) {
            if (callback != null) {
                CallbackHandlerKt.cancelAsFail(callback);
                return;
            }
            return;
        }
        if (data == null || (data2 = data.getData()) == null) {
            return;
        }
        Cursor cursorQuery = this.b.getL().getContentResolver().query(data2, null, null, null, null);
        if (cursorQuery == null) {
            if (callback != null) {
                CallbackHandlerKt.fail(callback, "can not get contact");
                return;
            }
            return;
        }
        try {
            if (cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("data1"));
                Intrinsics.checkExpressionValueIsNotNull(string, "it.getString(phoneIndex)");
                String strB = com.finogeeks.mop.contact.apis.a.a.b(string);
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(bt.s));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("phoneNumber", strB);
                jSONObject.put("displayName", string2);
                if (callback != null) {
                    callback.onSuccess(jSONObject);
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursorQuery, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(JSONObject jSONObject, ICallback iCallback) {
        Intent intent = new Intent("android.intent.action.INSERT_OR_EDIT");
        intent.setType("vnd.android.cursor.item/contact");
        if (a(intent, jSONObject)) {
            try {
                b(iCallback);
                this.a.startActivity(intent);
            } catch (Throwable th) {
                th.printStackTrace();
                iCallback.onFail();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(JSONObject jSONObject, ICallback iCallback) {
        Intent intent = new Intent("android.intent.action.INSERT", ContactsContract.Contacts.CONTENT_URI);
        if (a(intent, jSONObject)) {
            try {
                b(iCallback);
                this.a.startActivity(intent);
            } catch (Throwable th) {
                th.printStackTrace();
                iCallback.onFail();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ICallback iCallback) {
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("vnd.android.cursor.dir/phone_v2");
        try {
            this.b.getL().startActivityForResult(intent, 478);
        } catch (Throwable th) {
            th.printStackTrace();
            if (iCallback != null) {
                iCallback.onFail(CallbackHandlerKt.apiFail("chooseContact", "not support choose contact"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("firstName");
        if (strOptString == null || strOptString.length() == 0) {
            CallbackHandlerKt.fail(iCallback, "firstName is null");
            return;
        }
        FragmentActivity fragmentActivity = this.a;
        FragmentActivity fragmentActivity2 = this.a;
        FragmentActivity fragmentActivity3 = this.a;
        new BottomSheet.Builder(this.a).setMenuItems(CollectionsKt.mutableListOf(new BottomSheetMenuItem(fragmentActivity, 0, fragmentActivity.getString(R.string.fin_clip_contact_create_new_phone_contact), (Drawable) null), new BottomSheetMenuItem(fragmentActivity2, 1, fragmentActivity2.getString(R.string.fin_clip_contact_add_phone_contact_to_exist_contact), (Drawable) null), new BottomSheetMenuItem(fragmentActivity3, 2, fragmentActivity3.getString(R.string.fin_clip_contact_cancel), (Drawable) null))).setListener(new b(jSONObject, iCallback)).autoAdaptDarkMode().show();
    }

    private final void b(ICallback iCallback) {
        this.a.getApplication().registerActivityLifecycleCallbacks(new g(iCallback));
    }

    private final boolean a(Intent intent, JSONObject jSONObject) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        intent.putParcelableArrayListExtra("data", arrayList);
        ContentValues contentValues = new ContentValues();
        contentValues.put("mimetype", "vnd.android.cursor.item/name");
        String strOptString = jSONObject.optString("firstName");
        contentValues.put("data2", strOptString);
        String strOptString2 = jSONObject.optString("middleName");
        contentValues.put("data5", strOptString2);
        String strOptString3 = jSONObject.optString("lastName");
        contentValues.put("data3", strOptString3);
        arrayList.add(contentValues);
        String str = strOptString + ' ' + strOptString2 + ' ' + strOptString3;
        if (com.finogeeks.mop.contact.apis.a.a.a(str)) {
            intent.putExtra("name", strOptString3 + ' ' + strOptString2 + ' ' + strOptString);
        } else {
            intent.putExtra("name", str);
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("mimetype", "vnd.android.cursor.item/nickname");
        contentValues2.put("data1", jSONObject.optString("nickName"));
        arrayList.add(contentValues2);
        ContentValues contentValues3 = new ContentValues();
        contentValues3.put("mimetype", "vnd.android.cursor.item/photo");
        String finFileAbsolutePath = this.b.getAppConfig().getFinFileAbsolutePath(this.a, jSONObject.optString("photoFilePath"));
        if (finFileAbsolutePath == null) {
            finFileAbsolutePath = "";
        }
        if (new File(finFileAbsolutePath).exists()) {
            contentValues3.put("data15", FilesKt.readBytes(new File(finFileAbsolutePath)));
            arrayList.add(contentValues3);
        }
        ContentValues contentValues4 = new ContentValues();
        contentValues4.put("mimetype", "vnd.android.cursor.item/note");
        contentValues4.put("data1", jSONObject.optString("remark"));
        arrayList.add(contentValues4);
        ContentValues contentValues5 = new ContentValues();
        contentValues5.put("mimetype", "vnd.android.cursor.item/phone_v2");
        contentValues5.put("data2", (Integer) 2);
        contentValues5.put("data1", jSONObject.optString("mobilePhoneNumber"));
        arrayList.add(contentValues5);
        ContentValues contentValues6 = new ContentValues();
        contentValues6.put("mimetype", "vnd.android.cursor.item/phone_v2");
        contentValues6.put("data2", (Integer) 4);
        contentValues6.put("data1", jSONObject.optString("workFaxNumber"));
        arrayList.add(contentValues6);
        ContentValues contentValues7 = new ContentValues();
        contentValues7.put("mimetype", "vnd.android.cursor.item/phone_v2");
        contentValues7.put("data2", (Integer) 3);
        contentValues7.put("data1", jSONObject.optString("workPhoneNumber"));
        arrayList.add(contentValues7);
        ContentValues contentValues8 = new ContentValues();
        contentValues8.put("mimetype", "vnd.android.cursor.item/phone_v2");
        contentValues8.put("data2", (Integer) 10);
        contentValues8.put("data1", jSONObject.optString("hostNumber"));
        arrayList.add(contentValues8);
        ContentValues contentValues9 = new ContentValues();
        contentValues9.put("mimetype", "vnd.android.cursor.item/phone_v2");
        contentValues9.put("data2", (Integer) 5);
        contentValues9.put("data1", jSONObject.optString("homeFaxNumber"));
        arrayList.add(contentValues9);
        ContentValues contentValues10 = new ContentValues();
        contentValues10.put("mimetype", "vnd.android.cursor.item/phone_v2");
        contentValues10.put("data2", (Integer) 1);
        contentValues10.put("data1", jSONObject.optString("homePhoneNumber"));
        arrayList.add(contentValues10);
        ContentValues contentValues11 = new ContentValues();
        contentValues11.put("mimetype", "vnd.android.cursor.item/im");
        contentValues11.put("data5", (Integer) (-1));
        contentValues11.put("data6", this.a.getString(R.string.fin_clip_we_chat));
        contentValues11.put("data1", jSONObject.optString("weChatNumber"));
        arrayList.add(contentValues11);
        ContentValues contentValues12 = new ContentValues();
        contentValues12.put("mimetype", "vnd.android.cursor.item/postal-address_v2");
        contentValues12.put("data2", (Integer) 3);
        String strOptString4 = jSONObject.optString("addressCountry");
        contentValues12.put("data10", strOptString4);
        String strOptString5 = jSONObject.optString("addressState");
        contentValues12.put("data8", strOptString5);
        String strOptString6 = jSONObject.optString("addressCity");
        contentValues12.put("data7", strOptString6);
        String strOptString7 = jSONObject.optString("addressStreet");
        contentValues12.put("data4", strOptString7);
        String strOptString8 = jSONObject.optString("addressPostalCode");
        contentValues12.put("data9", strOptString8);
        contentValues12.put("data1", strOptString7 + ' ' + strOptString6 + ' ' + strOptString5 + ' ' + strOptString4 + ' ' + strOptString8);
        arrayList.add(contentValues12);
        ContentValues contentValues13 = new ContentValues();
        contentValues13.put("mimetype", "vnd.android.cursor.item/postal-address_v2");
        contentValues13.put("data2", (Integer) 2);
        String strOptString9 = jSONObject.optString("workAddressCountry");
        contentValues13.put("data10", strOptString9);
        String strOptString10 = jSONObject.optString("workAddressState");
        contentValues13.put("data8", strOptString10);
        String strOptString11 = jSONObject.optString("workAddressCity");
        contentValues13.put("data7", strOptString11);
        String strOptString12 = jSONObject.optString("workAddressStreet");
        contentValues13.put("data4", strOptString12);
        String strOptString13 = jSONObject.optString("workAddressPostalCode");
        contentValues13.put("data9", strOptString13);
        contentValues13.put("data1", strOptString12 + ' ' + strOptString11 + ' ' + strOptString10 + ' ' + strOptString9 + ' ' + strOptString13);
        arrayList.add(contentValues13);
        ContentValues contentValues14 = new ContentValues();
        contentValues14.put("mimetype", "vnd.android.cursor.item/postal-address_v2");
        contentValues14.put("data2", (Integer) 1);
        String strOptString14 = jSONObject.optString("homeAddressCountry");
        contentValues14.put("data10", strOptString14);
        String strOptString15 = jSONObject.optString("homeAddressState");
        contentValues14.put("data8", strOptString15);
        String strOptString16 = jSONObject.optString("homeAddressCity");
        contentValues14.put("data7", strOptString16);
        String strOptString17 = jSONObject.optString("homeAddressStreet");
        contentValues14.put("data4", strOptString17);
        String strOptString18 = jSONObject.optString("homeAddressPostalCode");
        contentValues14.put("data9", strOptString18);
        contentValues14.put("data1", strOptString17 + ' ' + strOptString16 + ' ' + strOptString15 + ' ' + strOptString14 + ' ' + strOptString18);
        arrayList.add(contentValues14);
        ContentValues contentValues15 = new ContentValues();
        contentValues15.put("mimetype", "vnd.android.cursor.item/organization");
        contentValues15.put("data2", (Integer) 1);
        contentValues15.put("data1", jSONObject.optString("organization"));
        contentValues15.put("data4", jSONObject.optString(ProtocolActivity.EXTRA_TITLE));
        arrayList.add(contentValues15);
        ContentValues contentValues16 = new ContentValues();
        contentValues16.put("mimetype", "vnd.android.cursor.item/email_v2");
        contentValues16.put("data1", jSONObject.optString("email"));
        arrayList.add(contentValues16);
        ContentValues contentValues17 = new ContentValues();
        contentValues17.put("mimetype", "vnd.android.cursor.item/website");
        contentValues17.put("data1", jSONObject.optString(ImagesContract.URL));
        arrayList.add(contentValues17);
        return true;
    }
}
