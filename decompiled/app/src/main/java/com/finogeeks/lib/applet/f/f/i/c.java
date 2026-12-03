package com.finogeeks.lib.applet.f.f.i;

import com.dothantech.b.f$$ExternalSyntheticApiModelOutline0;
import com.finogeeks.lib.applet.f.f.f.q;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final byte[] a = {0, 0, ByteCompanionObject.MIN_VALUE, -127};
    public static final byte[] b = {0, 0, ByteCompanionObject.MIN_VALUE, 65};

    /* JADX INFO: compiled from: FileUtils.java */
    static class a implements FilenameFilter {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.a + ".");
        }
    }

    private static String a(int i) {
        if (i < 9) {
            return "00";
        }
        return i < 99 ? "0" : "";
    }

    public static void a(Path path, long j) {
        if (j <= 0 || !Files.exists(path, new LinkOption[0])) {
            return;
        }
        try {
            Files.setLastModifiedTime(path, FileTime.fromMillis(g.b(j)));
        } catch (Exception unused) {
        }
    }

    public static String b(String str) throws com.finogeeks.lib.applet.f.f.c.a {
        if (!g.a(str)) {
            throw new com.finogeeks.lib.applet.f.f.c.a("zip file name is empty or null, cannot determine zip file name");
        }
        if (str.contains(System.getProperty("file.separator"))) {
            str = str.substring(str.lastIndexOf(System.getProperty("file.separator")) + 1);
        }
        return str.endsWith(".zip") ? str.substring(0, str.lastIndexOf(".")) : str;
    }

    public static void c(Path path, byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (c()) {
            b(path, bArr);
        } else if (a() || b()) {
            a(path, bArr);
        }
    }

    public static byte[] d(File file) {
        if (file != null) {
            try {
                if (Files.isSymbolicLink(file.toPath()) || file.exists()) {
                    Path path = file.toPath();
                    if (c()) {
                        return b(path);
                    }
                    if (!a() && !b()) {
                        return new byte[4];
                    }
                    return a(path);
                }
            } catch (NoSuchMethodError unused) {
                return new byte[4];
            }
        }
        return new byte[4];
    }

    public static String e(File file) {
        String name = file.getName();
        return !name.contains(".") ? "" : name.substring(name.lastIndexOf(".") + 1);
    }

    public static boolean f(File file) {
        return file.getName().endsWith(".zip.001");
    }

    public static boolean g(File file) {
        try {
            return Files.isSymbolicLink(file.toPath());
        } catch (Error | Exception unused) {
            return false;
        }
    }

    public static String h(File file) {
        try {
            return Files.readSymbolicLink(file.toPath()).toString();
        } catch (Error | Exception unused) {
            return "";
        }
    }

    public static void a(File file, long j) {
        file.setLastModified(g.b(j));
    }

    public static String a(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    public static boolean c(String str) {
        return str.endsWith("/") || str.endsWith("\\");
    }

    public static File[] c(File file) {
        File[] fileArrListFiles = file.getParentFile().listFiles(new a(a(file.getName())));
        if (fileArrListFiles == null) {
            return new File[0];
        }
        Arrays.sort(fileArrListFiles);
        return fileArrListFiles;
    }

    public static String b(int i) {
        return "." + a(i) + (i + 1);
    }

    public static boolean b() {
        return System.getProperty("os.name").toLowerCase().contains("nux");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0106  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    public static String a(File file, q qVar) throws com.finogeeks.lib.applet.f.f.c.a {
        String strA;
        String str;
        String strM;
        String strSubstring;
        try {
            String canonicalPath = file.getCanonicalPath();
            if (g.a(qVar.e())) {
                String canonicalPath2 = new File(qVar.e()).getCanonicalPath();
                if (!canonicalPath2.endsWith(d.a)) {
                    canonicalPath2 = canonicalPath2 + d.a;
                }
                if (g(file)) {
                    strSubstring = new File(file.getParentFile().getCanonicalFile().getPath() + File.separator + file.getCanonicalFile().getName()).getPath().substring(canonicalPath2.length());
                } else {
                    strSubstring = canonicalPath.substring(canonicalPath2.length());
                }
                if (strSubstring.startsWith(System.getProperty("file.separator"))) {
                    strSubstring = strSubstring.substring(1);
                }
                File file2 = new File(canonicalPath);
                if (file2.isDirectory()) {
                    str = strSubstring.replaceAll("\\\\", "/") + "/";
                } else {
                    str = strSubstring.substring(0, strSubstring.lastIndexOf(file2.getName())).replaceAll("\\\\", "/") + a(file2, qVar.k());
                }
            } else {
                File file3 = new File(canonicalPath);
                strA = a(file3, qVar.k());
                if (file3.isDirectory()) {
                    str = strA + "/";
                }
                strM = qVar.m();
                if (g.a(strM)) {
                    return strA;
                }
                if (!strM.endsWith("\\") && !strM.endsWith("/")) {
                    strM = strM + d.a;
                }
                return strM.replaceAll("\\\\", "/") + strA;
            }
            strA = str;
            strM = qVar.m();
            if (g.a(strM)) {
                return strA;
            }
            if (!strM.endsWith("\\")) {
                strM = strM + d.a;
            }
            return strM.replaceAll("\\\\", "/") + strA;
        } catch (IOException e) {
            throw new com.finogeeks.lib.applet.f.f.c.a(e);
        }
    }

    private static void b(Path path, byte[] bArr) {
        if (bArr[0] == 0) {
            return;
        }
        DosFileAttributeView dosFileAttributeViewM194m = f$$ExternalSyntheticApiModelOutline0.m194m((Object) Files.getFileAttributeView(path, f$$ExternalSyntheticApiModelOutline0.m$1(), LinkOption.NOFOLLOW_LINKS));
        try {
            dosFileAttributeViewM194m.setReadOnly(com.finogeeks.lib.applet.f.f.i.a.a(bArr[0], 0));
            dosFileAttributeViewM194m.setHidden(com.finogeeks.lib.applet.f.f.i.a.a(bArr[0], 1));
            dosFileAttributeViewM194m.setSystem(com.finogeeks.lib.applet.f.f.i.a.a(bArr[0], 2));
            dosFileAttributeViewM194m.setArchive(com.finogeeks.lib.applet.f.f.i.a.a(bArr[0], 5));
        } catch (IOException unused) {
        }
    }

    public static boolean c() {
        return System.getProperty("os.name").toLowerCase().contains("win");
    }

    private static byte[] b(Path path) {
        byte[] bArr = new byte[4];
        try {
            DosFileAttributes attributes = f$$ExternalSyntheticApiModelOutline0.m194m((Object) Files.getFileAttributeView(path, f$$ExternalSyntheticApiModelOutline0.m$1(), LinkOption.NOFOLLOW_LINKS)).readAttributes();
            bArr[0] = a(attributes.isArchive(), a(attributes.isSystem(), a(attributes.isHidden(), a(attributes.isReadOnly(), (byte) 0, 0), 1), 2), 5);
        } catch (IOException unused) {
        }
        return bArr;
    }

    private static void b(File file) throws com.finogeeks.lib.applet.f.f.c.a {
        if (file.exists()) {
            return;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Symlink target '" + h(file) + "' does not exist for link '" + file + "'");
    }

    private static String a(File file, String str) {
        if (g.a(str)) {
            return str;
        }
        return g(file) ? file.toPath().toRealPath(LinkOption.NOFOLLOW_LINKS).getFileName().toString() : file.getName();
    }

    public static void a(RandomAccessFile randomAccessFile, OutputStream outputStream, long j, long j2, com.finogeeks.lib.applet.f.f.g.a aVar) throws com.finogeeks.lib.applet.f.f.c.a {
        byte[] bArr;
        long j3 = 0;
        if (j < 0 || j2 < 0 || j > j2) {
            throw new com.finogeeks.lib.applet.f.f.c.a("invalid offsets");
        }
        if (j == j2) {
            return;
        }
        try {
            randomAccessFile.seek(j);
            long j4 = j2 - j;
            if (j4 < 4096) {
                bArr = new byte[(int) j4];
            } else {
                bArr = new byte[4096];
            }
            while (true) {
                int i = randomAccessFile.read(bArr);
                if (i == -1) {
                    return;
                }
                outputStream.write(bArr, 0, i);
                long j5 = i;
                aVar.b(j5);
                if (aVar.d()) {
                    aVar.a(com.finogeeks.lib.applet.f.f.g.a.EnumC0086a.CANCELLED);
                    return;
                }
                j3 += j5;
                if (j3 == j4) {
                    return;
                }
                if (((long) bArr.length) + j3 > j4) {
                    bArr = new byte[(int) (j4 - j3)];
                }
            }
        } catch (IOException e) {
            throw new com.finogeeks.lib.applet.f.f.c.a(e);
        }
    }

    public static void a(List<File> list, q.a aVar) throws com.finogeeks.lib.applet.f.f.c.a {
        for (File file : list) {
            if (g(file)) {
                if (aVar.equals(q.a.INCLUDE_LINK_AND_LINKED_FILE) || aVar.equals(q.a.INCLUDE_LINKED_FILE_ONLY)) {
                    b(file);
                }
            } else {
                a(file);
            }
        }
    }

    public static byte[] a(boolean z) {
        byte[] bArr = new byte[4];
        if (b() || a()) {
            if (z) {
                System.arraycopy(b, 0, bArr, 0, 4);
            } else {
                System.arraycopy(a, 0, bArr, 0, 4);
            }
        }
        return bArr;
    }

    public static boolean a() {
        return System.getProperty("os.name").toLowerCase().contains("mac");
    }

    private static void a(Path path, byte[] bArr) {
        if (bArr[2] == 0 && bArr[3] == 0) {
            return;
        }
        try {
            HashSet hashSet = new HashSet();
            a(bArr[3], 0, hashSet, PosixFilePermission.OWNER_READ);
            a(bArr[2], 7, hashSet, PosixFilePermission.OWNER_WRITE);
            a(bArr[2], 6, hashSet, PosixFilePermission.OWNER_EXECUTE);
            a(bArr[2], 5, hashSet, PosixFilePermission.GROUP_READ);
            a(bArr[2], 4, hashSet, PosixFilePermission.GROUP_WRITE);
            a(bArr[2], 3, hashSet, PosixFilePermission.GROUP_EXECUTE);
            a(bArr[2], 2, hashSet, PosixFilePermission.OTHERS_READ);
            a(bArr[2], 1, hashSet, PosixFilePermission.OTHERS_WRITE);
            a(bArr[2], 0, hashSet, PosixFilePermission.OTHERS_EXECUTE);
            Files.setPosixFilePermissions(path, hashSet);
        } catch (IOException unused) {
        }
    }

    private static void a(File file) throws com.finogeeks.lib.applet.f.f.c.a {
        if (file.exists()) {
            return;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("File does not exist: " + file);
    }

    private static byte[] a(Path path) {
        byte[] bArr = new byte[4];
        try {
            Set setPermissions = f$$ExternalSyntheticApiModelOutline0.m195m((Object) Files.getFileAttributeView(path, f$$ExternalSyntheticApiModelOutline0.m$2(), LinkOption.NOFOLLOW_LINKS)).readAttributes().permissions();
            bArr[3] = a(Files.isRegularFile(path, new LinkOption[0]), bArr[3], 7);
            bArr[3] = a(Files.isDirectory(path, new LinkOption[0]), bArr[3], 6);
            bArr[3] = a(Files.isSymbolicLink(path), bArr[3], 5);
            bArr[3] = a(setPermissions.contains(PosixFilePermission.OWNER_READ), bArr[3], 0);
            bArr[2] = a(setPermissions.contains(PosixFilePermission.OWNER_WRITE), bArr[2], 7);
            bArr[2] = a(setPermissions.contains(PosixFilePermission.OWNER_EXECUTE), bArr[2], 6);
            bArr[2] = a(setPermissions.contains(PosixFilePermission.GROUP_READ), bArr[2], 5);
            bArr[2] = a(setPermissions.contains(PosixFilePermission.GROUP_WRITE), bArr[2], 4);
            bArr[2] = a(setPermissions.contains(PosixFilePermission.GROUP_EXECUTE), bArr[2], 3);
            bArr[2] = a(setPermissions.contains(PosixFilePermission.OTHERS_READ), bArr[2], 2);
            bArr[2] = a(setPermissions.contains(PosixFilePermission.OTHERS_WRITE), bArr[2], 1);
            bArr[2] = a(setPermissions.contains(PosixFilePermission.OTHERS_EXECUTE), bArr[2], 0);
        } catch (IOException unused) {
        }
        return bArr;
    }

    private static byte a(boolean z, byte b2, int i) {
        return z ? com.finogeeks.lib.applet.f.f.i.a.b(b2, i) : b2;
    }

    private static void a(byte b2, int i, Set<PosixFilePermission> set, PosixFilePermission posixFilePermission) {
        if (com.finogeeks.lib.applet.f.f.i.a.a(b2, i)) {
            set.add(posixFilePermission);
        }
    }
}
