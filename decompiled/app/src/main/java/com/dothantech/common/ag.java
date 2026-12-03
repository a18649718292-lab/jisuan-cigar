package com.dothantech.common;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: DzTime.java */
/* JADX INFO: loaded from: classes.dex */
public final class ag {
    private static w a = w.a("DzCommon");

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: DzTime.java */
    public static class a {
        public static final a a;
        public static final a b;
        private static a d = new ah("Year", 0, "yyyy");
        private static a e = new ai("Month", 1, "yyyy-MM");
        private static a f = new aj("Day", 2, "yyyy-MM-dd");
        private static a g = new ak("Minute", 3, "yyyy-MM-dd HH:mm");
        private static a h;
        private static final /* synthetic */ a[] i;
        public final SimpleDateFormat c;

        /* synthetic */ a(String str, int i2, String str2, byte b2) {
            this(str, i2, str2);
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) i.clone();
        }

        static {
            al alVar = new al("Second", 4, "yyyy-MM-dd HH:mm:ss");
            a = alVar;
            am amVar = new am("MilliSecond", 5, "yyyy-MM-dd HH:mm:ss.SSS");
            b = amVar;
            an anVar = new an("Time", 6, "HH:mm");
            h = anVar;
            i = new a[]{d, e, f, g, alVar, amVar, anVar};
        }

        private a(String str, int i2, String str2) {
            super(str, i2);
            this.c = new SimpleDateFormat(str2);
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.c.toPattern();
        }
    }

    public static String a() {
        return a(new Date(), a.a);
    }

    private static String a(Date date, a aVar) {
        if (date == null) {
            return null;
        }
        try {
            return aVar.c.format(date);
        } catch (Exception e) {
            a.d("DzTime.getShownTime(%s, %s) failed for %s", date, aVar.toString(), e.toString());
            return null;
        }
    }
}
