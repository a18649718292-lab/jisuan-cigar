package com.huawei.hms.network.ai;

import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.CreateFileUtil;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.conf.api.ConfigAPI;
import com.huawei.hms.network.inner.api.RequestContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class z implements i {
    public static final int A = 8;
    public static final int B = 30000;
    public static final int C = 960000;
    public static final String D = "ai_websocketpingmodel_download";
    public static final String E = "lastDownloadTime";
    public static final long F = 604800000;
    public static final String g = "WebSocketPingModel";
    public static final String h = "Wise_ping.model";
    public static final int i = -1;
    public static final int j = 30000;
    public static final int k = 6000;
    public static final float l = 5.0f;
    public static final int m = 3;
    public static final int n = 5;
    public static final int o = -127;
    public static final int p = Integer.MAX_VALUE;
    public static final int q = -95;
    public static final int r = -90;
    public static final int s = -80;
    public static final int t = 150;
    public static final int u = 300;
    public static final int v = 400;
    public static final int w = 500;
    public static final int x = 5;
    public static final int y = 6;
    public static final int z = 7;
    public a0 a;
    public n0 b = null;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public PLSharedPreferences f = new PLSharedPreferences(ContextHolder.getResourceContext(), D);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.this.a.b();
            z.this.c = StringUtils.stringToInteger(String.valueOf(ConfigAPI.getValue("ai_ping_minthreshold")), 0);
            z.this.d = StringUtils.stringToInteger(String.valueOf(ConfigAPI.getValue("ai_ping_nat")), z.C);
            z zVar = z.this;
            zVar.e = zVar.d - 30000;
        }
    }

    public z(a0 a0Var) {
        this.a = a0Var;
    }

    private int a(int i2, x xVar) {
        int iC = c(xVar);
        if (i2 == 1) {
            int iA = xVar.a();
            if (iC == 3) {
                return iA;
            }
            int iB = b(iA);
            return iC == 2 ? (iB + xVar.a()) / 2 : iB;
        }
        if (xVar.n() != 0) {
            return (iC == 3 || iC == 2) ? a(xVar.l()) : xVar.l();
        }
        if (iC == 3) {
            return e(xVar);
        }
        int iA2 = xVar.a();
        return iC == 2 ? (iA2 + e(xVar)) / 2 : iA2;
    }

    private x a(Map<String, String> map) {
        x xVar = new x();
        xVar.b(map.get("mnc"));
        xVar.a(map.get("domain"));
        xVar.a(Integer.parseInt(map.get("businessPing")));
        xVar.j(Integer.parseInt(map.get("ping")));
        xVar.k(Integer.parseInt(map.get("pingStatus")));
        xVar.l(Integer.parseInt(map.get("wifi_signal_strength")));
        xVar.g(Integer.parseInt(map.get("mobile_signal_strength")));
        xVar.h(Integer.parseInt(map.get("networkChange")));
        xVar.c(map.get("pingIntervalList"));
        xVar.i(Integer.parseInt(map.get("networkType")));
        xVar.b(Boolean.parseBoolean(map.get("isSuccess")));
        xVar.a(Boolean.parseBoolean(map.get("isActive")));
        if (map.get("continuePing") != null) {
            xVar.b(Integer.parseInt(map.get("continuePing")));
            xVar.c(Integer.parseInt(map.get(b.R)));
        }
        if (map.get("delayPing") != null) {
            xVar.d(Integer.parseInt(map.get("delayPing")));
            xVar.e(Integer.parseInt(map.get("delayTimes")));
        }
        if (map.get("firstNetworkType") == null) {
            xVar.f(Integer.parseInt(map.get("firstNetworkType")));
        }
        this.a.a(xVar);
        return xVar;
    }

    private void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                Logger.e("WebSocketPingModel", "ping model inputStream close error, e:%s", e.getMessage());
            }
        }
    }

    private String[] a(String str) {
        return str.replace(" ", "").replace("[", "").replace("]", "").split(",");
    }

    private int b(int i2) {
        int i3 = this.c;
        return i3 != 0 ? i3 : i2 / 2;
    }

    private int b(String str) {
        String[] strArrA = a(str);
        return Integer.parseInt(strArrA[strArrA.length - 1]);
    }

    private Map<String, Integer> d(x xVar) {
        if (!xVar.q()) {
            return null;
        }
        HashMap map = new HashMap();
        if (xVar.e() >= 3) {
            return this.a.a(xVar.a(), xVar.h(), xVar.k(), xVar.f());
        }
        map.put("ping", Integer.valueOf(xVar.l()));
        map.put("pingStatus", Integer.valueOf(xVar.n()));
        map.put("delayPing", Integer.valueOf(xVar.d()));
        map.put("delayTimes", Integer.valueOf(xVar.e() + 1));
        return map;
    }

    private int e(x xVar) {
        int iA = this.a.a(xVar.h(), xVar.k(), xVar.f());
        return iA != 0 ? iA : xVar.a();
    }

    private boolean e() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f.getLong(E, 0L);
        if (jCurrentTimeMillis <= 604800000 && jCurrentTimeMillis >= 0) {
            Logger.v("WebSocketPingModel", "ping model initPredictor < 7 days");
            return false;
        }
        Logger.v("WebSocketPingModel", "ping model initPredictor > 7 days,try to update Model " + jCurrentTimeMillis);
        return true;
    }

    private int f(x xVar) {
        int iB = b(xVar.a());
        if (Float.compare(5.0f, this.a.b(xVar)) != -1 && xVar.j() != 1 && xVar.k() != -1 && xVar.k() != 0 && xVar.k() != 2 && xVar.k() != 3) {
            if (xVar.k() != 1) {
                return (xVar.i() < -90 || xVar.i() == Integer.MAX_VALUE || b(xVar.m()) > 300) ? iB : xVar.a();
            }
            if (xVar.o() < -95 || xVar.o() == -127) {
                return iB;
            }
            if (xVar.o() < -80) {
                return 6000;
            }
            if (b(xVar.m()) > 500) {
                return iB;
            }
            if (b(xVar.m()) > 150) {
                return 6000;
            }
            return xVar.a();
        }
        return iB;
    }

    private Map<String, Integer> g(x xVar) {
        int iN;
        HashMap map = new HashMap();
        if (xVar.q()) {
            return i(xVar);
        }
        if (xVar.b() != 0) {
            map.put("ping", Integer.valueOf(xVar.p() ? a(xVar.l(), xVar.a()) : xVar.l()));
            iN = xVar.n();
        } else {
            map.put("ping", Integer.valueOf(a(xVar.l(), xVar.a())));
            iN = 0;
        }
        map.put("pingStatus", Integer.valueOf(iN));
        this.a.a(xVar.h(), xVar.g(), xVar.f(), ((Integer) map.get("ping")).intValue(), ((Integer) map.get("pingStatus")).intValue());
        return map;
    }

    private Map<String, Integer> h(x xVar) {
        HashMap map = new HashMap();
        if (xVar.q()) {
            return i(xVar);
        }
        map.put("ping", Integer.valueOf(xVar.a()));
        map.put("pingStatus", 1);
        if (xVar.j() != 1 && xVar.k() != -1 && xVar.k() != 0) {
            this.a.a(xVar.h(), xVar.g(), xVar.f(), ((Integer) map.get("ping")).intValue(), ((Integer) map.get("pingStatus")).intValue());
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b1  */
    private Map<String, Integer> i(x xVar) {
        int iValueOf;
        HashMap map = new HashMap();
        if (xVar.b() == 0) {
            int iJ = j(xVar);
            if (iJ == 6000) {
                map.put("ping", Integer.valueOf(xVar.l()));
                map.put("pingStatus", Integer.valueOf(xVar.n()));
                map.put("continuePing", Integer.valueOf(iJ));
                iValueOf = 1;
                map.put(b.R, iValueOf);
            } else {
                map.put("ping", Integer.valueOf(iJ));
                map.put("pingStatus", Integer.valueOf(xVar.n()));
                if (xVar.n() == 1) {
                    if (iJ == this.e) {
                        map.put("pingStatus", 0);
                    }
                    this.a.a(xVar.h(), xVar.g(), xVar.f(), ((Integer) map.get("ping")).intValue(), ((Integer) map.get("pingStatus")).intValue());
                }
            }
        } else if (xVar.c() < 5) {
            map.put("ping", Integer.valueOf(xVar.l()));
            map.put("pingStatus", Integer.valueOf(xVar.n()));
            map.put("continuePing", Integer.valueOf(xVar.b()));
            iValueOf = Integer.valueOf(xVar.c() + 1);
            map.put(b.R, iValueOf);
        } else {
            int iA = a(2, xVar);
            map.put("ping", Integer.valueOf(iA));
            map.put("pingStatus", Integer.valueOf(xVar.n()));
            if (xVar.n() == 1) {
                if (iA == this.e) {
                    map.put("pingStatus", 0);
                }
                this.a.a(xVar.h(), xVar.g(), xVar.f(), ((Integer) map.get("ping")).intValue(), ((Integer) map.get("pingStatus")).intValue());
            }
        }
        return map;
    }

    private int j(x xVar) {
        return xVar.n() == 0 ? l(xVar) : k(xVar);
    }

    private int k(x xVar) {
        if (Float.compare(5.0f, this.a.b(xVar)) == -1 || xVar.j() == 1 || xVar.k() == -1 || xVar.k() == 0) {
            return 6000;
        }
        if (xVar.k() == 1) {
            if (xVar.o() < -95 || xVar.o() == -127 || b(xVar.m()) > 150) {
                return 6000;
            }
            return a(xVar.l());
        }
        if (xVar.i() < -90 || xVar.i() == Integer.MAX_VALUE) {
            return xVar.l();
        }
        int iB = b(xVar.m());
        int iL = xVar.l();
        return iB > 400 ? iL : a(iL);
    }

    private int l(x xVar) {
        if (Float.compare(5.0f, this.a.b(xVar)) == -1 || xVar.j() == 1 || xVar.k() == -1 || xVar.k() == 0) {
            return xVar.a();
        }
        if (xVar.k() != 1) {
            if (xVar.i() < -90 || xVar.i() == Integer.MAX_VALUE) {
                return xVar.a();
            }
            return b(xVar.m()) > 400 ? xVar.a() : e(xVar);
        }
        if (xVar.o() < -95 || xVar.o() == -127) {
            return xVar.a();
        }
        if (xVar.o() < -80) {
            return 6000;
        }
        if (b(xVar.m()) > 500) {
            return xVar.a();
        }
        if (b(xVar.m()) > 150) {
            return 6000;
        }
        return e(xVar);
    }

    public int a(int i2) {
        int i3 = i2 + 30000;
        int i4 = this.e;
        return i3 >= i4 ? i4 : i3;
    }

    public int a(int i2, int i3) {
        int i4 = i2 - 30000;
        return i4 <= i3 ? i3 : i4;
    }

    public Map<String, Integer> a(int i2, Map<String, String> map) {
        if (this.b == null) {
            Logger.e("WebSocketPingModel", "predictor is null, check local file is exists");
            return null;
        }
        if (map == null) {
            return null;
        }
        x xVarA = a(map);
        if (i2 == 1) {
            return a(xVarA);
        }
        if (i2 == 2) {
            return b(xVarA);
        }
        return null;
    }

    public Map<String, Integer> a(x xVar) {
        Integer numValueOf;
        int iValueOf;
        if (!xVar.q()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("pingStatus", Integer.valueOf(xVar.n()));
        if (xVar.a() <= this.c) {
            map.put("ping", Integer.valueOf(xVar.a()));
            return map;
        }
        if (xVar.b() == 0) {
            int iF = f(xVar);
            if (iF == 6000) {
                map.put("ping", Integer.valueOf(xVar.l()));
                map.put("continuePing", Integer.valueOf(iF));
                iValueOf = 1;
                map.put(b.R, iValueOf);
            } else {
                numValueOf = Integer.valueOf(iF);
                map.put("ping", numValueOf);
            }
        } else if (xVar.c() < 5) {
            map.put("ping", Integer.valueOf(xVar.l()));
            map.put("continuePing", Integer.valueOf(xVar.b()));
            iValueOf = Integer.valueOf(xVar.c() + 1);
            map.put(b.R, iValueOf);
        } else {
            numValueOf = Integer.valueOf(a(1, xVar));
            map.put("ping", numValueOf);
        }
        return map;
    }

    @Override // com.huawei.hms.network.ai.i
    public void a() {
        e.a().b(new a());
    }

    @Override // com.huawei.hms.network.ai.i
    public void a(l lVar) {
    }

    @Override // com.huawei.hms.network.ai.i
    public void a(RequestContext requestContext) {
    }

    public Map<String, Integer> b(x xVar) {
        if (xVar.a() <= this.e) {
            if (xVar.d() != 0) {
                return d(xVar);
            }
            return xVar.n() == 0 ? h(xVar) : g(xVar);
        }
        HashMap map = new HashMap();
        map.put("ping", Integer.valueOf(this.e));
        map.put("pingStatus", Integer.valueOf(xVar.n()));
        return map;
    }

    @Override // com.huawei.hms.network.ai.i
    public void b() {
    }

    public int c(x xVar) {
        float[] fArr = new float[9];
        String[] strArrA = a(xVar.m());
        double dAbs = 0.0d;
        float f = 0.0f;
        double d = 0.0d;
        for (int i2 = 0; i2 < 5; i2++) {
            fArr[i2] = Float.parseFloat(strArrA[i2]);
            d += (double) Float.parseFloat(strArrA[i2]);
            float f2 = fArr[i2];
            if (f2 > f) {
                f = f2;
            }
        }
        double length = d / ((double) strArrA.length);
        fArr[5] = (float) length;
        double dPow = 0.0d;
        for (int i3 = 0; i3 < strArrA.length; i3++) {
            dPow += Math.pow(Double.parseDouble(strArrA[i3]) - length, 2.0d);
            dAbs += Math.abs(Double.parseDouble(strArrA[i3]) - length);
        }
        fArr[6] = (float) (dPow / ((double) (strArrA.length - 1)));
        fArr[7] = f;
        fArr[8] = (float) (dAbs / ((double) strArrA.length));
        Logger.d("WebSocketPingModel", "featureArray:" + Arrays.toString(fArr));
        float[] fArrA = this.b.a(m0.a.a(fArr, false));
        if (Float.compare(fArrA[0], 0.4f) == -1) {
            return 3;
        }
        return Float.compare(fArrA[0], 0.8f) == -1 ? 2 : 1;
    }

    @Override // com.huawei.hms.network.ai.i
    public void c() {
    }

    public boolean d() {
        String string;
        k0 k0Var;
        k0 k0Var2;
        String str = "modelVersion";
        Logger.i("WebSocketPingModel", "ping model initPredictor");
        boolean z2 = false;
        try {
            String str2 = ContextHolder.getAppContext().getFilesDir().getCanonicalPath() + File.separator + "networkkit" + File.separator;
            Logger.v("WebSocketPingModel", "get model initPredictor path: " + str2);
            File fileNewSafeFile = CreateFileUtil.newSafeFile(str2 + h);
            FileInputStream fileInputStreamNewSafeFileInputStream = null;
            if (!fileNewSafeFile.exists()) {
                fileNewSafeFile.getParentFile().mkdirs();
                Logger.i("WebSocketPingModel", "initPredictor fail because model file not exists");
                if (this.f.getLong("modelDisable", 0L) != 0) {
                    Logger.i("WebSocketPingModel", "initPredictor model disable");
                    if (e()) {
                        k0Var2 = new k0();
                    }
                    return false;
                }
                k0Var2 = new k0();
                k0Var2.a(str2, h, null);
                return false;
            }
            try {
                try {
                    try {
                        fileInputStreamNewSafeFileInputStream = CreateFileUtil.newSafeFileInputStream(str2 + h);
                        this.b = new n0(fileInputStreamNewSafeFileInputStream);
                        a(fileInputStreamNewSafeFileInputStream);
                        String string2 = this.f.getString("modelVersion");
                        if (e()) {
                            new k0().a(str2, h, string2);
                        }
                        z2 = true;
                    } catch (NoClassDefFoundError e) {
                        Logger.w("WebSocketPingModel", "ping model initPredictor meet no class error, e:%s", e.getMessage());
                        a(fileInputStreamNewSafeFileInputStream);
                        string = this.f.getString("modelVersion");
                        if (e()) {
                            k0Var = new k0();
                            k0Var.a(str2, h, string);
                        }
                    } catch (RuntimeException e2) {
                        Logger.w("WebSocketPingModel", "ping model initPredictor meet runtime exception, e:%s", e2.getMessage());
                        a(fileInputStreamNewSafeFileInputStream);
                        string = this.f.getString("modelVersion");
                        if (e()) {
                            k0Var = new k0();
                            k0Var.a(str2, h, string);
                        }
                    }
                } catch (FileNotFoundException e3) {
                    Logger.w("WebSocketPingModel", "ping model initPredictor meet model not find, e:%s", e3.getMessage());
                    a(fileInputStreamNewSafeFileInputStream);
                    string = this.f.getString("modelVersion");
                    if (e()) {
                        k0Var = new k0();
                        k0Var.a(str2, h, string);
                    }
                } catch (IOException e4) {
                    Logger.w("WebSocketPingModel", "ping model initPredictor meet io exception, e:%s", e4.getMessage());
                    a(fileInputStreamNewSafeFileInputStream);
                    string = this.f.getString("modelVersion");
                    if (e()) {
                        k0Var = new k0();
                        k0Var.a(str2, h, string);
                    }
                } catch (VerifyError e5) {
                    Logger.w("WebSocketPingModel", "ping model initPredictor meet verify error, e:%s", e5.getMessage());
                    a(fileInputStreamNewSafeFileInputStream);
                    string = this.f.getString("modelVersion");
                    if (e()) {
                        k0Var = new k0();
                        k0Var.a(str2, h, string);
                    }
                }
                str = "ping model initPredictor is success: " + z2;
                Logger.i("WebSocketPingModel", str);
                return z2;
            } catch (Throwable th) {
                a(fileInputStreamNewSafeFileInputStream);
                String string3 = this.f.getString(str);
                if (e()) {
                    new k0().a(str2, h, string3);
                }
                throw th;
            }
        } catch (IOException unused) {
            Logger.w("WebSocketPingModel", "get mobile local path meet error");
            return false;
        }
    }
}
