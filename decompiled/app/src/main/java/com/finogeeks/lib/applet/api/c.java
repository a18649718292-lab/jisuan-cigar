package com.finogeeks.lib.applet.api;

import android.content.ServiceConnection;
import com.finogeeks.lib.applet.api.account_info.AccountInfoModule;
import com.finogeeks.lib.applet.api.applet_permission.AppletPermissionModule;
import com.finogeeks.lib.applet.api.canvas.CanvasModule;
import com.finogeeks.lib.applet.api.crypto.CryptoModule;
import com.finogeeks.lib.applet.api.debug.RemoteDebugModule;
import com.finogeeks.lib.applet.api.device.AccelerometerModule;
import com.finogeeks.lib.applet.api.device.AccessibilityModule;
import com.finogeeks.lib.applet.api.device.CompassModule;
import com.finogeeks.lib.applet.api.device.DeviceMotionModule;
import com.finogeeks.lib.applet.api.device.GyroscopeModule;
import com.finogeeks.lib.applet.api.device.ScreenModule;
import com.finogeeks.lib.applet.api.device.SystemInfoModule;
import com.finogeeks.lib.applet.api.device.VibrateModule;
import com.finogeeks.lib.applet.api.device.h;
import com.finogeeks.lib.applet.api.device.i;
import com.finogeeks.lib.applet.api.device.j;
import com.finogeeks.lib.applet.api.file.FileModule;
import com.finogeeks.lib.applet.api.file.RequestCacheModule;
import com.finogeeks.lib.applet.api.finchat.ConfigModule;
import com.finogeeks.lib.applet.api.forward.ForwardModule;
import com.finogeeks.lib.applet.api.game.GameConfigModule;
import com.finogeeks.lib.applet.api.game.GameFontModule;
import com.finogeeks.lib.applet.api.game.GameKeyboardModule;
import com.finogeeks.lib.applet.api.load.LoadModule;
import com.finogeeks.lib.applet.api.location.LocationModule;
import com.finogeeks.lib.applet.api.media.backgroundaudio.BackgroundAudioModule;
import com.finogeeks.lib.applet.api.memory.MemoryWarningModule;
import com.finogeeks.lib.applet.api.menu.MenuModule;
import com.finogeeks.lib.applet.api.network.BackgroundFetchModule;
import com.finogeeks.lib.applet.api.network.DownloadModule;
import com.finogeeks.lib.applet.api.network.NetworkModule;
import com.finogeeks.lib.applet.api.network.RequestModule;
import com.finogeeks.lib.applet.api.network.UploadModule;
import com.finogeeks.lib.applet.api.network.tcp.TCPSocketModule;
import com.finogeeks.lib.applet.api.network.udp.UDPSocketModule;
import com.finogeeks.lib.applet.api.network.websocket.WebSocketModule;
import com.finogeeks.lib.applet.api.nfc.NfcModule;
import com.finogeeks.lib.applet.api.openapi.AppletManagerModule;
import com.finogeeks.lib.applet.api.openapi.AppletNavigateModule;
import com.finogeeks.lib.applet.api.openapi.DataReportModule;
import com.finogeeks.lib.applet.api.openapi.FavoriteAppletModule;
import com.finogeeks.lib.applet.api.p003q.AudioModule;
import com.finogeeks.lib.applet.api.p003q.CameraModule;
import com.finogeeks.lib.applet.api.p003q.ImageModule;
import com.finogeeks.lib.applet.api.p003q.InnerAudioContextModule;
import com.finogeeks.lib.applet.api.p003q.MediaModule;
import com.finogeeks.lib.applet.api.p003q.VideoModule;
import com.finogeeks.lib.applet.api.p003q.XComponentViewModule;
import com.finogeeks.lib.applet.api.p003q.l;
import com.finogeeks.lib.applet.api.performance.PerformanceModule;
import com.finogeeks.lib.applet.api.platform.PlatformModule;
import com.finogeeks.lib.applet.api.restart.RestartAppModule;
import com.finogeeks.lib.applet.api.sms.SMSModule;
import com.finogeeks.lib.applet.api.storage.StorageModule;
import com.finogeeks.lib.applet.api.supervise.SuperviseModule;
import com.finogeeks.lib.applet.api.ui.AlertModule;
import com.finogeeks.lib.applet.api.ui.ButtonModule;
import com.finogeeks.lib.applet.api.ui.KeyboardModule;
import com.finogeeks.lib.applet.api.ui.PageModule;
import com.finogeeks.lib.applet.api.ui.ScrollModule;
import com.finogeeks.lib.applet.api.ui.TabBarModule;
import com.finogeeks.lib.applet.api.ui.WindowModule;
import com.finogeeks.lib.applet.api.userprofile.UserProfileModule;
import com.finogeeks.lib.applet.api.vconsole.VConsoleModule;
import com.finogeeks.lib.applet.api.web.OpenBrowserModule;
import com.finogeeks.lib.applet.api.worker.WorkerModule;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.i.screen_shot.ScreenShotControlModule;
import com.finogeeks.lib.applet.interfaces.IApi;
import com.finogeeks.lib.applet.jsbridge.IJSBridge;
import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.Event;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.remote.ExtensionApiService;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: compiled from: ApisManager.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends d implements ServiceConnection {

    /* JADX INFO: compiled from: ApisManager.java */
    private class b extends d.e {
        @Override // com.finogeeks.lib.applet.api.d.e
        public void a(IJSBridge iJSBridge, String str, String str2) {
            FLog.d(iJSBridge.getO(), "callback callbackId:" + str + " result:" + str2);
            iJSBridge.c(str, str2);
        }

        private b(c cVar, Event event, IJSBridge iJSBridge) {
            super(event, iJSBridge);
        }
    }

    public c(Host host, JSEventListener jSEventListener, FinStoreConfig finStoreConfig) {
        super(host, jSEventListener, finStoreConfig);
    }

    @Override // com.finogeeks.lib.applet.api.d
    public Class a() {
        return ExtensionApiService.class;
    }

    @Override // com.finogeeks.lib.applet.api.d
    public void a(JSEventListener jSEventListener) {
        Object objInvoke;
        b(new LoadModule(this.h));
        b(new com.finogeeks.lib.applet.api.debug.a(this.h));
        b(new VConsoleModule(this.h));
        b(new MemoryWarningModule(this.h));
        b(new RestartAppModule(this.h));
        b(new i(this.g));
        b(new h(this.g));
        b(new SystemInfoModule(this.h));
        b(new j(this.h));
        b(new ScreenModule(this.h));
        b(new VibrateModule(this.g));
        b(new AccessibilityModule(this.g));
        b(new ScreenShotControlModule(this.h));
        b(new AccelerometerModule(this.h));
        b(new CompassModule(this.h));
        b(new GyroscopeModule(this.h));
        b(new DeviceMotionModule(this.h));
        b(new CanvasModule(this.h));
        b(new ImageModule(this.h));
        b(new com.finogeeks.lib.applet.api.p003q.c(this.h));
        b(new VideoModule(this.h));
        b(new AudioModule(this.h));
        b(new InnerAudioContextModule(this.h));
        b(new CameraModule(this.h));
        b(new com.finogeeks.lib.applet.api.p003q.i(this.h));
        b(new com.finogeeks.lib.applet.api.p003q.j(this.h));
        b(new BackgroundAudioModule(this.h));
        b(new MediaModule(this.h));
        if ((this.h.getC().isApplet() || this.h.getC().isComponent()) && this.h.getFinAppConfig().getAppletXComponentHandlerClass() != null) {
            b(new XComponentViewModule(this.h));
        }
        b(new LocationModule(this.h));
        if (this.h.getC().isGame()) {
            b(new GameConfigModule((FinAppHomeActivity) this.g));
            b(new GameKeyboardModule((FinAppHomeActivity) this.g));
            b(new GameFontModule(this.h));
        }
        if (!this.h.isComponent()) {
            b(new NfcModule(this.h));
        }
        b(new SMSModule(this.h));
        RequestModule requestModule = new RequestModule(this.h);
        DownloadModule downloadModule = new DownloadModule(this.h);
        UploadModule uploadModule = new UploadModule(this.g, this.h);
        b(requestModule);
        b(downloadModule);
        b(uploadModule);
        b(new com.finogeeks.lib.applet.api.network.a(this.g, requestModule, downloadModule, uploadModule));
        b(new UDPSocketModule(this.h));
        b(new WebSocketModule(this.h));
        b(new TCPSocketModule(this.h));
        b(new BackgroundFetchModule(this.h));
        b(new NetworkModule(this.g));
        b(new OpenBrowserModule(this.h));
        b(new StorageModule(this.h));
        b(new RequestCacheModule(this.h));
        b(new WorkerModule(this.h));
        b(new com.finogeeks.lib.applet.api.ui.c(this.h));
        b(new PageModule(this.h, jSEventListener));
        b(new KeyboardModule(this.h));
        b(new ScrollModule(this.h));
        b(new ButtonModule(this.h));
        if (!this.h.isComponent()) {
            b(new TabBarModule(this.h));
            b(new AlertModule(this.h));
        }
        if (this.h.isComponent()) {
            b(new WindowModule(this.h));
        }
        b(new FileModule(this.h));
        if (!this.h.isComponent()) {
            b(new MenuModule((AppHost) this.h));
        }
        b(new com.finogeeks.lib.applet.api.finchat.d(this.h));
        b(new ConfigModule(this.h));
        b(new com.finogeeks.lib.applet.api.finchat.e(this.h));
        b(new com.finogeeks.lib.applet.api.finchat.c(this.h));
        b(new com.finogeeks.lib.applet.api.finchat.a(this.h));
        b(new AppletNavigateModule(this.h));
        b(new DataReportModule(this.h));
        b(new AppletManagerModule(this.h));
        b(new FavoriteAppletModule(this.h));
        b(new ForwardModule(this.h));
        b(new SuperviseModule(this.h));
        b(new l(this.h));
        b(new AppletPermissionModule(this.h));
        b(new AccountInfoModule(this.h));
        b(new PerformanceModule(this.h));
        b(new RemoteDebugModule(this.h));
        b(new UserProfileModule(this.h));
        b(new PlatformModule(this.h));
        b(new CryptoModule(this.h));
        if (this.h.getC().isApplet()) {
            b(this.h.I());
        }
        try {
            Object obj = Class.forName("com.finogeeks.mop.plugins.client.FinPluginClient").getDeclaredField("INSTANCE").get(null);
            if (obj != null && (objInvoke = obj.getClass().getMethod("getPluginManager", null).invoke(obj, null)) != null) {
                b((List<IApi>) objInvoke.getClass().getMethod("getPlugins", Host.class).invoke(objInvoke, this.h));
            }
        } catch (ClassNotFoundException unused) {
            FLog.d("ApisManager", "未集成扩展SDK");
        } catch (IllegalAccessException e) {
            e = e;
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e = e2;
            e.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e = e3;
            e.printStackTrace();
        } catch (InvocationTargetException e4) {
            e = e4;
            e.printStackTrace();
        }
        a(this.h, "com.finogeeks.mop.plugins.apis.webrtc.WebRTCPlugin");
        a(this.h, "com.finogeeks.mop.plugins.maps.apis.map.MapPlugin");
        a(this.h, "com.finogeeks.mop.plugins.maps.apis.location.LocationPlugin");
        a(this.h, "com.finogeeks.mop.bluetooth.BluetoothPlugin");
        a(this.h, "com.finogeeks.mop.plugins.apis.agora.AgoraPlugin");
        a(this.h, "com.finogeeks.mop.contact.apis.ContactPlugin");
        a(this.h, "com.finogeeks.mop.plugins.clipboard.ClipboardPlugin");
        a(this.h, "com.finogeeks.mop.wechat.apis.WeChatPlugin");
        a(this.h, "com.finogeeks.mop.calendar.apis.CalendarPlugin");
        a(this.h, "com.finogeeks.mop.advert.AdvertPlugin");
        if (!FinAppEnv.INSTANCE.isAppletProcess()) {
            a(com.finogeeks.lib.applet.api.b.a.a(FinAppClient.INSTANCE.getExtensionApiManager().getRegisteredApis()));
        }
        FinAppProcessClient.Callback callback = FinAppProcessClient.INSTANCE.getCallback();
        if (callback != null) {
            a(callback.getRegisterExtensionApis(this.g));
        }
    }

    private void a(Host host, String str) {
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName(str);
            if (IApi.class.isAssignableFrom(cls)) {
                Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
                if (declaredConstructors != null && declaredConstructors.length > 0) {
                    for (Constructor<?> constructor2 : declaredConstructors) {
                        FLog.d("ApisManager", "constructor:" + constructor2);
                    }
                }
                try {
                    constructor = cls.getConstructor(Host.class);
                } catch (NoSuchMethodException | SecurityException e) {
                    e.printStackTrace();
                    constructor = null;
                }
                if (constructor != null) {
                    b((IApi) constructor.newInstance(host));
                }
            }
        } catch (ClassNotFoundException unused) {
            FLog.d("ApisManager", "addPlugin, not found:" + str);
        } catch (IllegalAccessException e2) {
            e = e2;
            e.printStackTrace();
        } catch (InstantiationException e3) {
            e = e3;
            e.printStackTrace();
        } catch (InvocationTargetException e4) {
            e = e4;
            e.printStackTrace();
        }
    }

    @Override // com.finogeeks.lib.applet.api.d
    d.e a(Event event, IJSBridge iJSBridge) {
        return new b(event, iJSBridge);
    }
}
