package com.finogeeks.mop.externallib.altbeacon.beacon.n;

import android.content.Context;
import android.os.AsyncTask;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ModelSpecificDistanceCalculator.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements c {
    Map<com.finogeeks.mop.externallib.altbeacon.beacon.n.a, c> a;
    private com.finogeeks.mop.externallib.altbeacon.beacon.n.a b;
    private c c;
    private com.finogeeks.mop.externallib.altbeacon.beacon.n.a d;
    private com.finogeeks.mop.externallib.altbeacon.beacon.n.a e;
    private String f;
    private Context g;
    private final ReentrantLock h;

    /* JADX INFO: compiled from: ModelSpecificDistanceCalculator.java */
    class a implements f.a {
        a() {
        }

        @Override // com.finogeeks.mop.externallib.altbeacon.beacon.n.f.a
        public void a(String str, Exception exc, int i) throws Throwable {
            if (exc != null) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("ModelSpecificDistanceCalculator", "Cannot updated distance models from online database at %s", exc, e.this.f);
                return;
            }
            if (i != 200) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("ModelSpecificDistanceCalculator", "Cannot updated distance models from online database at %s due to HTTP status code %s", e.this.f, Integer.valueOf(i));
                return;
            }
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("ModelSpecificDistanceCalculator", "Successfully downloaded distance models from online database", new Object[0]);
            try {
                e.this.a(str);
                if (e.this.c(str)) {
                    e.this.c();
                    e eVar = e.this;
                    eVar.c = eVar.a(eVar.e);
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("ModelSpecificDistanceCalculator", "Successfully updated distance model with latest from online database", new Object[0]);
                }
            } catch (JSONException e) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "ModelSpecificDistanceCalculator", "Cannot parse json from downloaded distance model", new Object[0]);
            }
        }
    }

    public e(Context context, String str) {
        this(context, str, com.finogeeks.mop.externallib.altbeacon.beacon.n.a.e());
    }

    private void d() {
        if (this.g.checkCallingOrSelfPermission("android.permission.INTERNET") != 0) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("ModelSpecificDistanceCalculator", "App has no android.permission.INTERNET permission.  Cannot check for distance model updates", new Object[0]);
        } else {
            new f(this.g, this.f, new a()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public e(Context context, String str, com.finogeeks.mop.externallib.altbeacon.beacon.n.a aVar) throws Throwable {
        this.f = null;
        this.h = new ReentrantLock();
        this.e = aVar;
        this.f = str;
        this.g = context;
        b();
        this.c = a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() throws Throwable {
        FileInputStream fileInputStream;
        File file = new File(this.g.getFilesDir(), "model-distance-calculations.json");
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                sb.append(line);
                                sb.append("\n");
                            } else {
                                try {
                                    break;
                                } catch (Exception unused) {
                                }
                            }
                        } catch (FileNotFoundException unused2) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused3) {
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception unused4) {
                                }
                            }
                            return false;
                        } catch (IOException e) {
                            e = e;
                            bufferedReader = bufferedReader2;
                            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "ModelSpecificDistanceCalculator", "Cannot open distance model file %s", file);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused5) {
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception unused6) {
                                }
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused7) {
                                }
                            }
                            if (fileInputStream == null) {
                                throw th;
                            }
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (Exception unused8) {
                                throw th;
                            }
                        }
                    }
                    bufferedReader2.close();
                    try {
                        fileInputStream.close();
                    } catch (Exception unused9) {
                    }
                    try {
                        a(sb.toString());
                        return true;
                    } catch (JSONException e2) {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e2, "ModelSpecificDistanceCalculator", "Cannot update distance models from online database at %s with JSON: %s", this.f, sb.toString());
                        return false;
                    }
                } catch (FileNotFoundException unused10) {
                } catch (IOException e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused11) {
            fileInputStream = null;
        } catch (IOException e4) {
            e = e4;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    private c b(com.finogeeks.mop.externallib.altbeacon.beacon.n.a aVar) {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("ModelSpecificDistanceCalculator", "Finding best distance calculator for %s, %s, %s, %s", aVar.d(), aVar.a(), aVar.c(), aVar.b());
        Map<com.finogeeks.mop.externallib.altbeacon.beacon.n.a, c> map = this.a;
        com.finogeeks.mop.externallib.altbeacon.beacon.n.a aVar2 = null;
        if (map == null) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("ModelSpecificDistanceCalculator", "Cannot get distance calculator because modelMap was never initialized", new Object[0]);
            return null;
        }
        int iA = 0;
        for (com.finogeeks.mop.externallib.altbeacon.beacon.n.a aVar3 : map.keySet()) {
            if (aVar3.a(aVar) > iA) {
                iA = aVar3.a(aVar);
                aVar2 = aVar3;
            }
        }
        if (aVar2 != null) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("ModelSpecificDistanceCalculator", "found a match with score %s", Integer.valueOf(iA));
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("ModelSpecificDistanceCalculator", "Finding best distance calculator for %s, %s, %s, %s", aVar2.d(), aVar2.a(), aVar2.c(), aVar2.b());
            this.d = aVar2;
        } else {
            this.d = this.b;
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("ModelSpecificDistanceCalculator", "Cannot find match for this device.  Using default", new Object[0]);
        }
        return this.a.get(this.d);
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.n.c
    public double a(int i, double d) {
        c cVar = this.c;
        if (cVar == null) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d("ModelSpecificDistanceCalculator", "distance calculator has not been set", new Object[0]);
            return -1.0d;
        }
        return cVar.a(i, d);
    }

    c a(com.finogeeks.mop.externallib.altbeacon.beacon.n.a aVar) {
        this.h.lock();
        try {
            return b(aVar);
        } finally {
            this.h.unlock();
        }
    }

    void a(String str) {
        this.h.lock();
        try {
            b(str);
        } finally {
            this.h.unlock();
        }
    }

    private void a() {
        try {
            b(d("model-distance-calculations.json"));
        } catch (Exception e) {
            this.a = new HashMap();
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "ModelSpecificDistanceCalculator", "Cannot build model distance calculations", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    private String d(String str) throws Throwable {
        InputStream resourceAsStream;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            resourceAsStream = e.class.getResourceAsStream("/" + str);
            if (resourceAsStream == null) {
                try {
                    resourceAsStream = getClass().getClassLoader().getResourceAsStream("/" + str);
                } catch (Throwable th) {
                    th = th;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                    throw th;
                }
            }
            if (resourceAsStream != null) {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
                try {
                    for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                        sb.append(line);
                        sb.append('\n');
                    }
                    bufferedReader2.close();
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                    return sb.toString();
                } catch (Throwable th2) {
                    bufferedReader = bufferedReader2;
                    th = th2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                    throw th;
                }
            }
            throw new RuntimeException("Cannot load resource at " + str);
        } catch (Throwable th3) {
            th = th3;
            resourceAsStream = null;
        }
    }

    private void b() throws Throwable {
        boolean zC;
        if (this.f != null) {
            zC = c();
            if (!zC) {
                d();
            }
        } else {
            zC = false;
        }
        if (!zC) {
            a();
        }
        this.c = a(this.e);
    }

    private void b(String str) throws JSONException {
        e eVar = this;
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONObject(str).getJSONArray("models");
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            boolean z = jSONObject.has("default") ? jSONObject.getBoolean("default") : false;
            double d = jSONObject.getDouble("coefficient1");
            Double dValueOf = Double.valueOf(d);
            double d2 = jSONObject.getDouble("coefficient2");
            Double dValueOf2 = Double.valueOf(d2);
            double d3 = jSONObject.getDouble("coefficient3");
            Double dValueOf3 = Double.valueOf(d3);
            String string = jSONObject.getString("version");
            JSONArray jSONArray2 = jSONArray;
            String string2 = jSONObject.getString("build_number");
            int i2 = i;
            String string3 = jSONObject.getString("model");
            String string4 = jSONObject.getString("manufacturer");
            dValueOf.getClass();
            dValueOf2.getClass();
            dValueOf3.getClass();
            b bVar = new b(d, d2, d3);
            com.finogeeks.mop.externallib.altbeacon.beacon.n.a aVar = new com.finogeeks.mop.externallib.altbeacon.beacon.n.a(string, string2, string3, string4);
            map.put(aVar, bVar);
            eVar = this;
            if (z) {
                eVar.b = aVar;
            }
            i = i2 + 1;
            jSONArray = jSONArray2;
        }
        eVar.a = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                fileOutputStreamOpenFileOutput = this.g.openFileOutput("model-distance-calculations.json", 0);
                fileOutputStreamOpenFileOutput.write(str.getBytes());
                fileOutputStreamOpenFileOutput.close();
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception unused) {
                    }
                }
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.c("ModelSpecificDistanceCalculator", "Successfully saved new distance model file", new Object[0]);
                return true;
            } catch (Throwable th) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "ModelSpecificDistanceCalculator", "Cannot write updated distance model to local storage", new Object[0]);
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception unused3) {
                }
            }
            return false;
        }
    }
}
