package com.finogeeks.mop.externallib.altbeacon.beacon.n;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: DistanceConfigFetcher.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    protected String a;
    protected Exception b;
    private int c = -1;
    private String d;
    private String e;

    public d(String str, String str2) {
        this.d = str;
        this.e = str2;
    }

    public Exception a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public String c() {
        return this.a;
    }

    public void d() {
        URL url;
        HttpURLConnection httpURLConnection;
        SecurityException e;
        IOException e2;
        FileNotFoundException e3;
        int i;
        this.a = null;
        String headerField = this.d;
        StringBuilder sb = new StringBuilder();
        HttpURLConnection httpURLConnection2 = null;
        int i2 = 0;
        while (true) {
            if (i2 != 0) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("DistanceConfigFetcher", "Following redirect from %s to %s", this.d, httpURLConnection2.getHeaderField("Location"));
                headerField = httpURLConnection2.getHeaderField("Location");
            }
            i2++;
            this.c = -1;
            try {
                url = new URL(headerField);
            } catch (Exception e4) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("DistanceConfigFetcher", "Can't construct URL from: %s", this.d);
                this.b = e4;
                url = null;
            }
            if (url == null) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("DistanceConfigFetcher", "URL is null.  Cannot make request", new Object[0]);
            } else {
                try {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    try {
                        httpURLConnection.addRequestProperty("User-Agent", this.e);
                        this.c = httpURLConnection.getResponseCode();
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("DistanceConfigFetcher", "response code is %s", Integer.valueOf(httpURLConnection.getResponseCode()));
                    } catch (FileNotFoundException e5) {
                        e3 = e5;
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e3, "DistanceConfigFetcher", "No data exists at \"+urlString", new Object[0]);
                        this.b = e3;
                    } catch (IOException e6) {
                        e2 = e6;
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e2, "DistanceConfigFetcher", "Can't reach server", new Object[0]);
                        this.b = e2;
                    } catch (SecurityException e7) {
                        e = e7;
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "DistanceConfigFetcher", "Can't reach sever.  Have you added android.permission.INTERNET to your manifest?", new Object[0]);
                        this.b = e;
                    }
                } catch (FileNotFoundException e8) {
                    httpURLConnection = httpURLConnection2;
                    e3 = e8;
                } catch (IOException e9) {
                    httpURLConnection = httpURLConnection2;
                    e2 = e9;
                } catch (SecurityException e10) {
                    httpURLConnection = httpURLConnection2;
                    e = e10;
                }
                httpURLConnection2 = httpURLConnection;
            }
            if (i2 >= 10 || ((i = this.c) != 302 && i != 301 && i != 303)) {
                break;
            }
        }
        if (this.b != null) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    this.a = sb.toString();
                    return;
                }
                sb.append(line);
            }
        } catch (Exception e11) {
            this.b = e11;
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e11, "DistanceConfigFetcher", "error reading beacon data", new Object[0]);
        }
    }
}
