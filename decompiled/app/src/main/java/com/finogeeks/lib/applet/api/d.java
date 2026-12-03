package com.finogeeks.lib.applet.api;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.interfaces.IApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.interfaces.IPageEventApi;
import com.finogeeks.lib.applet.interfaces.IPageEventChannel;
import com.finogeeks.lib.applet.interfaces.IRawParamApi;
import com.finogeeks.lib.applet.interfaces.inner.IApiInner;
import com.finogeeks.lib.applet.jsbridge.IJSBridge;
import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.Event;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.i;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseApisManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements ServiceConnection {
    private List<String> d;
    protected final FragmentActivity g;
    protected final Host h;
    private final FinStoreConfig i;
    private IBinder j;
    private Messenger k;
    private final Messenger l;
    private final Gson m;
    private final Handler p;
    private final BroadcastReceiver q;
    private final IApi a = new EmptyApi();
    private final Map<String, IApi> b = new HashMap();
    private final Map<String, IApi> c = new HashMap();
    private final Map<String, Pair<IApi, ICallback>> e = new ConcurrentHashMap();
    private final Map<String, byte[][]> f = new HashMap();
    private final IBinder.DeathRecipient n = new a();
    private final List<Event> o = new ArrayList();

    /* JADX INFO: compiled from: BaseApisManager.java */
    class a implements IBinder.DeathRecipient {
        a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            if (d.this.j != null) {
                d.this.j.unlinkToDeath(d.this.n, 0);
            }
            FLog.d("BaseApisManager", "binderDied, Binder remote service once again");
            d.this.f();
        }
    }

    /* JADX INFO: compiled from: BaseApisManager.java */
    class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        private void a(int i, Bundle bundle) {
            Object obj;
            if (bundle == null) {
                FLog.d("BaseApisManager", "extends api invoke result data is null");
                return;
            }
            String string = bundle.getString("eventId");
            if (string == null) {
                FLog.d("BaseApisManager", "extends api invoke result event is null");
                return;
            }
            Pair pair = (Pair) d.this.e.get(string);
            if (pair == null || (obj = pair.second) == null) {
                FLog.d("BaseApisManager", "extends api invoke result callback is null");
                return;
            }
            ICallback iCallback = (ICallback) obj;
            JSONObject jSONObject = null;
            switch (i) {
                case 16:
                    String string2 = bundle.getString(WiseOpenHianalyticsData.UNION_RESULT);
                    if (!TextUtils.isEmpty(string2)) {
                        try {
                            jSONObject = new JSONObject(string2);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                    iCallback.onSuccess(jSONObject);
                    return;
                case 17:
                    String string3 = bundle.getString(WiseOpenHianalyticsData.UNION_RESULT);
                    if (!TextUtils.isEmpty(string3)) {
                        try {
                            jSONObject = new JSONObject(string3);
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                        }
                    }
                    iCallback.onFail(jSONObject);
                    break;
                case 18:
                    String string4 = bundle.getString(WiseOpenHianalyticsData.UNION_RESULT);
                    if (!TextUtils.isEmpty(string4)) {
                        try {
                            jSONObject = new JSONObject(string4);
                        } catch (JSONException e3) {
                            e3.printStackTrace();
                        }
                    }
                    iCallback.onCancel(jSONObject);
                    return;
                case 19:
                    iCallback.startActivity((Intent) bundle.getParcelable("intent"));
                    return;
                case 20:
                    iCallback.startActivityForResult((Intent) bundle.getParcelable("intent"), bundle.getInt("requestCode"));
                    return;
            }
            iCallback.onFail();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj;
            FLog.d("BaseApisManager", "received extends api result");
            int i = message.what;
            if (i != 21) {
                a(i, message.getData());
                return;
            }
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            String string = data.getString("eventId");
            int i2 = data.getInt("status");
            int i3 = data.getInt("size");
            int i4 = data.getInt("index");
            byte[] byteArray = data.getByteArray("segmentation");
            byte[][] bArr = (byte[][]) d.this.f.get(string);
            if (bArr == null) {
                bArr = new byte[i3][];
                d.this.f.put(string, bArr);
            }
            bArr[i4] = byteArray;
            if (i4 == i3 - 1) {
                Pair pair = (Pair) d.this.e.get(string);
                if (pair == null || (obj = pair.second) == null) {
                    FLog.d("BaseApisManager", "extends api invoke result callback is null");
                    return;
                }
                ICallback iCallback = (ICallback) obj;
                byte[] bArrA = i.a(bArr);
                if (bArrA == null) {
                    iCallback.onFail();
                } else {
                    FLog.d("BaseApisManager", "SEGMENTATION onSuccess");
                    try {
                        JSONObject jSONObject = new JSONObject(new String(bArrA));
                        Bundle bundle = new Bundle();
                        bundle.putString(WiseOpenHianalyticsData.UNION_RESULT, jSONObject.toString());
                        bundle.putString("eventId", string);
                        a(i2, bundle);
                    } catch (Exception e) {
                        e.printStackTrace();
                        iCallback.onFail();
                    } catch (OutOfMemoryError e2) {
                        String str = "OutOfMemoryError : " + e2.getLocalizedMessage();
                        FLog.e("BaseApisManager", str);
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put(com.umeng.analytics.pro.f.U, str);
                        } catch (JSONException e3) {
                            e3.printStackTrace();
                        }
                        iCallback.onFail(jSONObject2);
                    }
                }
                d.this.f.remove(string);
            }
        }
    }

    /* JADX INFO: compiled from: BaseApisManager.java */
    class c extends BroadcastReceiver {

        /* JADX INFO: compiled from: BaseApisManager.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Messenger messenger = d.this.k;
                if (messenger == null) {
                    FLog.e("BaseApisManager", "onReceive,bind service");
                    d.this.f();
                    return;
                }
                try {
                    Message messageObtain = Message.obtain(d.this.p, -1);
                    messageObtain.what = -1;
                    messageObtain.replyTo = d.this.l;
                    messenger.send(messageObtain);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    FLog.e("BaseApisManager", "rebind service");
                    d.this.f();
                }
            }
        }

        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("com.finogeeks.lib.applet.ipc.FinAppAIDLService.Rebind".equals(intent.getAction())) {
                AsyncTask.SERIAL_EXECUTOR.execute(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseApisManager.java */
    class RunnableC0013d implements Runnable {
        final /* synthetic */ int[] b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ byte[][] e;
        final /* synthetic */ Event f;
        final /* synthetic */ ICallback g;
        final /* synthetic */ String h;

        RunnableC0013d(int[] iArr, int i, String str, byte[][] bArr, Event event, ICallback iCallback, String str2) {
            this.b = iArr;
            this.c = i;
            this.d = str;
            this.e = bArr;
            this.f = event;
            this.g = iCallback;
            this.h = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = this.b;
            int i = iArr[0];
            if (i >= this.c) {
                d.this.p.removeCallbacks(this);
                return;
            }
            iArr[0] = i + 1;
            Bundle bundle = new Bundle();
            bundle.putString("eventId", this.d);
            bundle.putInt("size", this.c);
            bundle.putInt("index", i);
            bundle.putByteArray("segmentation", this.e[i]);
            Message messageObtain = Message.obtain();
            messageObtain.setData(bundle);
            messageObtain.what = 17;
            messageObtain.replyTo = d.this.l;
            try {
                d.this.k.send(messageObtain);
            } catch (RemoteException e) {
                e.printStackTrace();
                if (e instanceof DeadObjectException) {
                    FLog.d("BaseApisManager", "invoke segmentation mSender send exception, Bind remote service once again");
                    d.this.o.add(this.f);
                    d.this.f();
                } else {
                    d.this.a(this.g, String.format("Invoke send exception, event:%s, params:%s", this.h, String.valueOf(this.f.getParam())));
                }
            }
            d.this.p.postDelayed(this, 50L);
        }
    }

    /* JADX INFO: compiled from: BaseApisManager.java */
    public abstract class e implements ICallback {
        private final Event a;
        private final IJSBridge b;

        e(Event event, IJSBridge iJSBridge) {
            this.a = event;
            this.b = iJSBridge;
        }

        private String a(JSONObject jSONObject, String str, String str2) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                if (jSONObject.has("errMsg")) {
                    String string = jSONObject.getString("errMsg");
                    if (!string.startsWith(str + ":" + str2)) {
                        jSONObject.put("errMsg", String.format("%s:%s %s", str, str2, string));
                    }
                } else {
                    jSONObject.put("errMsg", String.format("%s:%s", str, str2));
                }
            } catch (JSONException unused) {
                FLog.e("Api", "assemble result exception!");
            }
            return jSONObject.toString();
        }

        abstract void a(IJSBridge iJSBridge, String str, String str2);

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public Event getEvent() {
            return this.a;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onCancel() {
            onFail(null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onFail() {
            onFail(null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onSuccess(JSONObject jSONObject) {
            d.this.e.remove(this.a.getId());
            IJSBridge iJSBridge = this.b;
            if (iJSBridge != null) {
                a(iJSBridge, this.a.getCallbackId(), a(jSONObject, this.a.getName(), "ok"));
            }
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void startActivity(Intent intent) {
            if (intent.resolveActivity(d.this.g.getPackageManager()) != null) {
                d.this.g.startActivity(intent);
            } else {
                onFail();
            }
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void startActivityForResult(Intent intent, int i) {
            if (intent.resolveActivity(d.this.g.getPackageManager()) != null) {
                d.this.g.startActivityForResult(intent, i);
            } else {
                onFail();
            }
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onCancel(JSONObject jSONObject) {
            onFail(jSONObject);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onFail(JSONObject jSONObject) {
            d.this.e.remove(this.a.getId());
            IJSBridge iJSBridge = this.b;
            if (iJSBridge != null) {
                a(iJSBridge, this.a.getCallbackId(), a(jSONObject, this.a.getName(), "fail"));
            }
        }

        public IJSBridge a() {
            return this.b;
        }
    }

    public d(Host host, JSEventListener jSEventListener, FinStoreConfig finStoreConfig) {
        b bVar = new b(Looper.getMainLooper());
        this.p = bVar;
        c cVar = new c();
        this.q = cVar;
        FragmentActivity f0 = host.getL();
        this.g = f0;
        this.h = host;
        this.i = finStoreConfig;
        this.l = new Messenger(bVar);
        this.m = new Gson();
        f();
        a(jSEventListener);
        ContextKt.registerReceiverCompat(f0, cVar, new IntentFilter("com.finogeeks.lib.applet.ipc.FinAppAIDLService.Rebind"), CommonKt.broadcastPermission(f0), null);
    }

    abstract e a(Event event, IJSBridge iJSBridge);

    protected abstract Class a();

    protected abstract void a(JSEventListener jSEventListener);

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        FLog.d("BaseApisManager", "remote service connected");
        this.j = iBinder;
        this.k = new Messenger(iBinder);
        try {
            iBinder.linkToDeath(this.n, 0);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
        g();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        FLog.d("BaseApisManager", "onServiceDisconnected:" + componentName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.h.getN()) {
            return;
        }
        FLog.d("BaseApisManager", "bindRemoteService");
        try {
            this.g.bindService(new Intent(this.g, (Class<?>) a()), this, 1);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void g() {
        if (this.o.isEmpty()) {
            return;
        }
        FLog.d("BaseApisManager", "service connect, invoke pending event");
        for (Event event : this.o) {
            Pair<IApi, ICallback> pair = this.e.get(event.getId());
            Bundle bundle = new Bundle();
            bundle.putParcelable("event", event);
            Message messageObtain = Message.obtain();
            messageObtain.setData(bundle);
            messageObtain.what = 16;
            messageObtain.replyTo = this.l;
            try {
                this.k.send(messageObtain);
            } catch (RemoteException e2) {
                e2.printStackTrace();
                a((ICallback) pair.second, String.format("Invoke send exception, event:%s, params:%s", event.getName(), event.getParam()));
            }
        }
        this.o.clear();
    }

    public void a(int i, int i2, Intent intent) {
        ICallback iCallback;
        Iterator<Map.Entry<String, Pair<IApi, ICallback>>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            Pair<IApi, ICallback> value = it.next().getValue();
            IApi iApi = (IApi) value.first;
            if (iApi != null && iApi.apis() != null && (this.b.containsValue(iApi) || this.c.containsValue(iApi))) {
                iApi.onActivityResult(i, i2, intent, (ICallback) value.second);
            }
        }
        if (this.k == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("requestCode", i);
        bundle.putInt("resultCode", i2);
        bundle.putParcelable("intent", intent);
        Message messageObtain = Message.obtain();
        messageObtain.setData(bundle);
        messageObtain.what = 18;
        messageObtain.replyTo = this.l;
        try {
            this.k.send(messageObtain);
        } catch (RemoteException e2) {
            Iterator<Map.Entry<String, Pair<IApi, ICallback>>> it2 = this.e.entrySet().iterator();
            while (it2.hasNext()) {
                Pair<IApi, ICallback> value2 = it2.next().getValue();
                if (value2 != null) {
                    IApi iApi2 = (IApi) value2.first;
                    if (!this.b.containsValue(iApi2) && !this.c.containsValue(iApi2) && (iCallback = (ICallback) value2.second) != null) {
                        a(iCallback, String.format("onActivityResult send exception, requestCode:%s, resultCode:%s", Integer.valueOf(i), Integer.valueOf(i2)));
                        it2.remove();
                    }
                }
            }
            if (e2 instanceof DeadObjectException) {
                FLog.d("BaseApisManager", "onActivityResult mSender send exception, Bind remote service once again");
                f();
            }
        }
    }

    public void b() {
        Iterator<IApi> it = com.finogeeks.lib.applet.api.b.a.a(this.b).iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
        Iterator<IApi> it2 = com.finogeeks.lib.applet.api.b.a.a(this.c).iterator();
        while (it2.hasNext()) {
            it2.next().onCreate();
        }
    }

    public void c() {
        Iterator<IApi> it = com.finogeeks.lib.applet.api.b.a.a(this.b).iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        Iterator<IApi> it2 = com.finogeeks.lib.applet.api.b.a.a(this.c).iterator();
        while (it2.hasNext()) {
            it2.next().onDestroy();
        }
        this.b.clear();
        this.c.clear();
        this.e.clear();
        this.p.removeCallbacksAndMessages(null);
        if (!this.h.getN()) {
            this.g.unbindService(this);
        }
        this.g.unregisterReceiver(this.q);
    }

    public void d() {
        Iterator<IApi> it = com.finogeeks.lib.applet.api.b.a.a(this.b).iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
        Iterator<IApi> it2 = com.finogeeks.lib.applet.api.b.a.a(this.c).iterator();
        while (it2.hasNext()) {
            it2.next().onPause();
        }
    }

    public void e() {
        Iterator<IApi> it = com.finogeeks.lib.applet.api.b.a.a(this.b).iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
        Iterator<IApi> it2 = com.finogeeks.lib.applet.api.b.a.a(this.c).iterator();
        while (it2.hasNext()) {
            it2.next().onResume();
        }
    }

    public void b(Event event, IJSBridge iJSBridge) {
        event.setAppId(this.h.getAppId());
        e eVarA = a(event, iJSBridge);
        String name = event.getName();
        if (this.h.getY()) {
            FLog.e("BaseApisManager", "invoke fail, sessionId invalid");
            a(eVarA, String.format("Cannot invoke extends api, session invalid, event:%s, params:%s", name, event.getParam()));
            return;
        }
        IApi iApi = this.b.get(name);
        IApi iApi2 = this.c.get(name);
        List<String> listD = this.h.d();
        boolean apiOverride = this.i.getApiOverride();
        boolean z = iApi2 != null;
        boolean z2 = iApi != null;
        boolean zContains = listD.contains(name);
        com.finogeeks.lib.applet.api.a aVar = this.h.v().apiChecker;
        if ((apiOverride && (z || zContains)) || (!apiOverride && !z2 && (z || zContains))) {
            if (aVar != null && !z2) {
                kotlin.Pair<Boolean, String> pairA = aVar.a(this.g, name, event.getParam());
                if (!pairA.getFirst().booleanValue()) {
                    a(eVarA, String.format("%s:fail %s", name, pairA.getSecond()));
                    return;
                }
            }
            List<String> list = this.d;
            if (list != null && (list.isEmpty() || !this.d.contains(name))) {
                a(eVarA, "custom api not in white list");
                return;
            }
        }
        if (apiOverride) {
            if (z) {
                b(event, iApi2, eVarA);
                return;
            }
            if (zContains) {
                a(event, eVarA);
                return;
            }
            if (z2) {
                a(event, iApi, eVarA);
                return;
            }
            a(eVarA, name + ":fail api not implemented");
            return;
        }
        if (z2) {
            a(event, iApi, eVarA);
            return;
        }
        if (z) {
            b(event, iApi2, eVarA);
            return;
        }
        if (zContains) {
            a(event, eVarA);
            return;
        }
        a(eVarA, name + ":fail api not implemented");
    }

    public void c(List<String> list) {
        this.d = list;
    }

    public void a(Intent intent) {
        Iterator<IApi> it = com.finogeeks.lib.applet.api.b.a.a(this.b).iterator();
        while (it.hasNext()) {
            it.next().onNewIntent(intent);
        }
        Iterator<IApi> it2 = com.finogeeks.lib.applet.api.b.a.a(this.c).iterator();
        while (it2.hasNext()) {
            it2.next().onNewIntent(intent);
        }
    }

    public String a(Event event) {
        String strA;
        List<String> list;
        event.setAppId(this.h.getAppId());
        String name = event.getName();
        IApi iApi = this.b.get(name);
        IApi iApi2 = this.c.get(name);
        if (iApi == null) {
            iApi = iApi2;
        }
        if (this.i.getApiOverride() && iApi2 != null) {
            iApi = iApi2;
        }
        if (iApi == null) {
            if (event.getParam().optBoolean("_sync", false)) {
                return CallbackHandlerKt.apiFail(name, "api not implemented").toString();
            }
            return null;
        }
        boolean z = iApi instanceof SyncApi;
        if (z || (iApi instanceof IApiInner)) {
            boolean zOptBoolean = event.getParam().optBoolean("_sync", false);
            if (iApi == iApi2 && (list = this.d) != null) {
                if (list.isEmpty()) {
                    return CallbackHandlerKt.apiFail(name, "custom api not in white list").toString();
                }
                if (!this.d.contains(name)) {
                    return CallbackHandlerKt.apiFail(name, "custom api not in white list").toString();
                }
            }
            if (z) {
                SyncApi syncApi = (SyncApi) iApi;
                strA = syncApi.invoke(name, event.getParam());
                if (strA == null) {
                    strA = syncApi.invoke(event.getAppId(), name, event.getParam());
                }
            } else {
                strA = ((IApiInner) iApi).a(name, event.getParamsStr());
            }
            if (strA != null && !strA.isEmpty()) {
                return strA;
            }
            if (iApi == iApi2 && zOptBoolean) {
                return CallbackHandlerKt.apiFail(name, "api not implemented").toString();
            }
        }
        return null;
    }

    private void b(Event event, IApi iApi, ICallback iCallback) {
        String name = event.getName();
        this.e.put(event.getId(), Pair.create(iApi, iCallback));
        if (iApi instanceof AppletApi) {
            ((AppletApi) iApi).invoke(event.getAppId(), name, event.getParam(), iCallback);
            return;
        }
        iApi.invoke(name, event.getParam(), iCallback);
        if (iApi instanceof SyncApi) {
            ((SyncApi) iApi).invoke(event.getAppId(), name, event.getParam(), iCallback);
        }
    }

    public void a(Event event, IJSBridge iJSBridge, IPageEventChannel iPageEventChannel) {
        event.setAppId(this.h.getAppId());
        e eVarA = a(event, iJSBridge);
        String name = event.getName();
        if (this.h.getY()) {
            FLog.e("BaseApisManager", "invoke fail, sessionId invalid");
            a(eVarA, String.format("Cannot invoke extends api, session invalid, event:%s, params:%s", name, event.getParam()));
            return;
        }
        IApi iApi = this.b.get(name);
        IApi iApi2 = this.c.get(name);
        List<String> listD = this.h.d();
        boolean apiOverride = this.i.getApiOverride();
        boolean z = iApi2 != null;
        boolean z2 = iApi != null;
        boolean zContains = listD.contains(name);
        com.finogeeks.lib.applet.api.a aVar = this.h.v().apiChecker;
        if ((apiOverride && (z || zContains)) || (!apiOverride && !z2 && (z || zContains))) {
            if (aVar != null && !z2) {
                kotlin.Pair<Boolean, String> pairA = aVar.a(this.g, name, event.getParam());
                if (!pairA.getFirst().booleanValue()) {
                    a(eVarA, String.format("%s:fail %s", name, pairA.getSecond()));
                    return;
                }
            }
            List<String> list = this.d;
            if (list != null && (list.isEmpty() || !this.d.contains(name))) {
                a(eVarA, "custom api not in white list");
                return;
            }
        }
        if (apiOverride) {
            if (z) {
                a(event, iApi2, eVarA, iPageEventChannel);
                return;
            }
            if (zContains) {
                a(event, eVarA);
                return;
            }
            if (z2) {
                a(event, iApi, eVarA, iPageEventChannel);
                return;
            }
            a(eVarA, name + ":fail api not implemented");
            return;
        }
        if (z2) {
            a(event, iApi, eVarA, iPageEventChannel);
            return;
        }
        if (z) {
            a(event, iApi2, eVarA, iPageEventChannel);
            return;
        }
        if (zContains) {
            a(event, eVarA);
            return;
        }
        a(eVarA, name + ":fail api not implemented");
    }

    private void b(Event event, ICallback iCallback) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("event", event);
        Message messageObtain = Message.obtain();
        messageObtain.setData(bundle);
        messageObtain.what = 16;
        messageObtain.replyTo = this.l;
        try {
            this.k.send(messageObtain);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            if (e2 instanceof DeadObjectException) {
                FLog.d("BaseApisManager", "invoke mSender send exception, Bind remote service once again");
                this.o.add(event);
                f();
                return;
            }
            a(iCallback, String.format("Invoke send exception, event:%s, params:%s", event.getName(), String.valueOf(event.getParam())));
        }
    }

    public void b(IApi iApi) {
        String[] strArrApis;
        if (iApi == null || (strArrApis = iApi.apis()) == null) {
            return;
        }
        for (String str : strArrApis) {
            if (!TextUtils.isEmpty(str)) {
                this.b.put(str, iApi);
            }
        }
    }

    public void b(List<IApi> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<IApi> it = list.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    private void a(Event event, IApi iApi, ICallback iCallback, IPageEventChannel iPageEventChannel) {
        String name = event.getName();
        this.e.put(event.getId(), Pair.create(iApi, iCallback));
        if (iApi instanceof IPageEventApi) {
            ((IPageEventApi) iApi).onPageEvent(event.getAppId(), name, event.getParam(), iCallback, iPageEventChannel);
            return;
        }
        if (iApi instanceof AppletApi) {
            ((AppletApi) iApi).invoke(event.getAppId(), name, event.getParam(), iCallback);
            return;
        }
        if (iApi instanceof IApiInner) {
            ((IApiInner) iApi).a(name, event.getParamsStr(), iCallback);
            return;
        }
        if (iApi instanceof IRawParamApi) {
            ((IRawParamApi) iApi).invokeWithRawParam(name, event.getParamsStr(), iCallback);
        } else {
            iApi.invoke(name, event.getParam(), iCallback);
        }
        if (iApi instanceof SyncApi) {
            ((SyncApi) iApi).invoke(event.getAppId(), name, event.getParam(), iCallback);
        }
    }

    private void a(Event event, IApi iApi, ICallback iCallback) {
        String name = event.getName();
        this.e.put(event.getId(), Pair.create(iApi, iCallback));
        if (iApi instanceof AppletApi) {
            ((AppletApi) iApi).invoke(event.getAppId(), name, event.getParam(), iCallback);
            return;
        }
        if (iApi instanceof IApiInner) {
            ((IApiInner) iApi).a(name, event.getParamsStr(), iCallback);
            return;
        }
        if (iApi instanceof IRawParamApi) {
            ((IRawParamApi) iApi).invokeWithRawParam(name, event.getParamsStr(), iCallback);
        } else {
            iApi.invoke(name, event.getParam(), iCallback);
        }
        if (iApi instanceof SyncApi) {
            ((SyncApi) iApi).invoke(event.getAppId(), name, event.getParam(), iCallback);
        }
    }

    private void a(Event event, ICallback iCallback) {
        String name = event.getName();
        if (this.k == null) {
            if (this.h.getN()) {
                a(iCallback, name + ":fail api not implemented");
                return;
            }
            a(iCallback, String.format("Cannot invoke extends api, sender is null, event:%s, params:%s", name, String.valueOf(event.getParam())));
            return;
        }
        this.e.put(event.getId(), Pair.create(this.a, iCallback));
        byte[] bytes = this.m.toJson(event).getBytes();
        FLog.d("BaseApisManager", "invoke bytes length : " + bytes.length + ", SEGMENTATION_SIZE : 209715");
        if (bytes.length > 209715) {
            a(event.getId(), bytes, event, iCallback);
        } else {
            b(event, iCallback);
        }
    }

    private void a(String str, byte[] bArr, Event event, ICallback iCallback) {
        FLog.d("BaseApisManager", "invoke segmentation start");
        byte[][] bArrA = i.a(bArr, 209715);
        this.p.post(new RunnableC0013d(new int[]{0}, bArrA.length, str, bArrA, event, iCallback, event.getName()));
    }

    public void a(ICallback iCallback, String str) {
        FLog.d("BaseApisManager", str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errMsg", str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        iCallback.onFail(jSONObject);
    }

    public void a(IApi iApi) {
        String[] strArrApis;
        if (iApi == null || (strArrApis = iApi.apis()) == null) {
            return;
        }
        for (String str : strArrApis) {
            if (!TextUtils.isEmpty(str)) {
                this.c.put(str, iApi);
            }
        }
    }

    public void a(List<IApi> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<IApi> it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }
}
