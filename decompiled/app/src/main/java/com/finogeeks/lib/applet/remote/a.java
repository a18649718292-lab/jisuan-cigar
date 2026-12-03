package com.finogeeks.lib.applet.remote;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Pair;
import com.finogeeks.lib.applet.api.AppletApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.interfaces.IApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.model.Event;
import com.finogeeks.lib.applet.modules.ext.i;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RemoteApiService.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Service {
    private Messenger d;
    private final Map<Event, Pair<IApi, ICallback>> b = new ConcurrentHashMap();
    private final Map<String, byte[][]> c = new HashMap();
    private final b e = new b(this);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.remote.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RemoteApiService.java */
    private class C0202a implements ICallback {
        private Event a;
        private Messenger b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.remote.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RemoteApiService.java */
        class RunnableC0203a implements Runnable {
            final /* synthetic */ int[] b;
            final /* synthetic */ int c;
            final /* synthetic */ String d;
            final /* synthetic */ int e;
            final /* synthetic */ byte[][] f;

            RunnableC0203a(int[] iArr, int i, String str, int i2, byte[][] bArr) {
                this.b = iArr;
                this.c = i;
                this.d = str;
                this.e = i2;
                this.f = bArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                int[] iArr = this.b;
                int i = iArr[0];
                int i2 = this.c;
                if (i >= i2) {
                    a.this.e.removeCallbacks(this);
                    return;
                }
                iArr[0] = i + 1;
                if (i == i2 - 1) {
                    a.this.b.remove(C0202a.this.a);
                }
                Bundle bundle = new Bundle();
                bundle.putString("eventId", this.d);
                bundle.putInt("status", this.e);
                bundle.putInt("size", this.c);
                bundle.putInt("index", i);
                bundle.putByteArray("segmentation", this.f[i]);
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 21;
                try {
                    C0202a.this.b.send(messageObtain);
                } catch (RemoteException e) {
                    FLog.e("RemoteApiService", "send result to Fin exception, " + e.getMessage());
                }
                a.this.e.postDelayed(this, 50L);
            }
        }

        C0202a(Event event, Messenger messenger) {
            this.a = event;
            this.b = messenger;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public Event getEvent() {
            return this.a;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onCancel() {
            a.this.b.remove(this.a);
            a(18, (Bundle) null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onFail() {
            a.this.b.remove(this.a);
            a(17, (Bundle) null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onSuccess(JSONObject jSONObject) {
            a.this.b.remove(this.a);
            a(16, jSONObject);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void startActivity(Intent intent) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("intent", intent);
            a(19, bundle);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void startActivityForResult(Intent intent, int i) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("intent", intent);
            bundle.putInt("requestCode", i);
            a(20, bundle);
        }

        private void a(int i, JSONObject jSONObject) {
            if (jSONObject == null) {
                a(i, (Bundle) null);
                return;
            }
            byte[] bytes = jSONObject.toString().getBytes();
            if (bytes.length <= 209715) {
                Bundle bundle = new Bundle();
                bundle.putString(WiseOpenHianalyticsData.UNION_RESULT, jSONObject.toString());
                a(i, bundle);
            } else {
                byte[][] bArrA = i.a(bytes, 209715);
                int length = bArrA.length;
                FLog.d("RemoteApiService", "sendData segmentation start");
                a.this.e.post(new RunnableC0203a(new int[]{0}, length, this.a.getId(), i, bArrA));
            }
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onCancel(JSONObject jSONObject) {
            a.this.b.remove(this.a);
            a(18, jSONObject);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onFail(JSONObject jSONObject) {
            a.this.b.remove(this.a);
            a(17, jSONObject);
        }

        private void a(int i, Bundle bundle) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("eventId", this.a.getId());
            Message messageObtain = Message.obtain();
            messageObtain.setData(bundle);
            messageObtain.what = i;
            try {
                this.b.send(messageObtain);
            } catch (RemoteException e) {
                FLog.e("RemoteApiService", "send result to Fin exception, " + e.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: RemoteApiService.java */
    private static class b extends Handler {
        private final Gson a;
        private final WeakReference<a> b;

        public b(a aVar) {
            super(Looper.getMainLooper());
            this.a = new Gson();
            this.b = new WeakReference<>(aVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Event event;
            Event event2;
            Bundle data = message.getData();
            a aVar = this.b.get();
            if (data != null) {
                data.setClassLoader(Event.class.getClassLoader());
                int i = message.what;
                if (i == -1) {
                    if (message.replyTo != null) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = -1;
                        try {
                            message.replyTo.send(messageObtain);
                            return;
                        } catch (RemoteException e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                switch (i) {
                    case 16:
                        if (aVar != null && (event = (Event) data.getParcelable("event")) != null) {
                            aVar.a(event, message.replyTo);
                        }
                        break;
                    case 17:
                        if (aVar != null) {
                            String string = data.getString("eventId");
                            int i2 = data.getInt("size");
                            int i3 = data.getInt("index");
                            byte[] byteArray = data.getByteArray("segmentation");
                            byte[][] bArr = (byte[][]) aVar.c.get(string);
                            if (bArr == null) {
                                bArr = new byte[i2][];
                                aVar.c.put(string, bArr);
                            }
                            bArr[i3] = byteArray;
                            if (i3 == i2 - 1) {
                                try {
                                    event2 = (Event) this.a.fromJson(new String(i.a(bArr)), Event.class);
                                } catch (JsonSyntaxException e2) {
                                    e2.printStackTrace();
                                    event2 = null;
                                }
                                if (event2 != null) {
                                    aVar.a(event2, message.replyTo);
                                }
                                aVar.c.remove(string);
                            }
                            break;
                        }
                        break;
                    case 18:
                        if (aVar != null) {
                            aVar.a(data.getInt("requestCode"), data.getInt("resultCode"), (Intent) data.getParcelable("intent"));
                            break;
                        }
                        break;
                }
            }
        }
    }

    public Map<String, IApi> a() {
        return null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        FLog.d("RemoteApiService", "service onBind");
        Iterator<IApi> it = com.finogeeks.lib.applet.api.b.a.a(a()).iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
        return this.d.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        FLog.d("RemoteApiService", "service onCreate");
        this.d = new Messenger(this.e);
    }

    @Override // android.app.Service
    public void onDestroy() {
        FLog.d("RemoteApiService", "service onDestroy");
        this.b.clear();
        this.e.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Iterator<IApi> it = com.finogeeks.lib.applet.api.b.a.a(a()).iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        return super.onUnbind(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Event event, Messenger messenger) {
        C0202a c0202a = new C0202a(event, messenger);
        Map<String, IApi> mapA = a();
        List<String> listA = a(event.getAppId());
        if (!mapA.isEmpty()) {
            if (listA != null) {
                if (listA.isEmpty()) {
                    try {
                        c0202a.onFail(new JSONObject().put("errMsg", event.getName() + ": fail custom api not in white list"));
                        return;
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                if (!listA.contains(event.getName())) {
                    try {
                        c0202a.onFail(new JSONObject().put("errMsg", event.getName() + ": fail custom api not in white list"));
                        return;
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
            }
            IApi iApi = mapA.get(event.getName());
            if (iApi != null) {
                this.b.put(event, Pair.create(iApi, c0202a));
                if (iApi instanceof AppletApi) {
                    ((AppletApi) iApi).invoke(event.getAppId(), event.getName(), event.getParam(), c0202a);
                    return;
                }
                iApi.invoke(event.getName(), event.getParam(), c0202a);
                if (iApi instanceof SyncApi) {
                    ((SyncApi) iApi).invoke(event.getAppId(), event.getName(), event.getParam(), c0202a);
                    return;
                }
                return;
            }
        }
        CallbackHandlerKt.apiUnimplemented(c0202a, event.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, Intent intent) {
        Iterator<Map.Entry<Event, Pair<IApi, ICallback>>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            Pair<IApi, ICallback> value = it.next().getValue();
            IApi iApi = (IApi) value.first;
            ICallback iCallback = (ICallback) value.second;
            if (iApi != null && iCallback != null) {
                iApi.onActivityResult(i, i2, intent, iCallback);
            }
        }
    }

    public List<String> a(String str) {
        return Collections.emptyList();
    }
}
