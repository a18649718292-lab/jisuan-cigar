package com.finogeeks.lib.applet.externallib.subscaleview.d;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.InputDeviceCompat;
import com.huawei.hms.hmsscankit.RemoteView;
import com.huawei.hms.network.embedded.g4;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: ExifInterface.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final d[] A;
    private static final d[] B;
    private static final d[] C;
    private static final d[] D;
    private static final d[][] E;
    private static final d[] F;
    private static final HashMap[] G;
    private static final HashMap[] H;
    private static final HashSet<String> I;
    private static final HashMap J;
    private static final Charset K;
    private static final byte[] L;
    private static SimpleDateFormat o;
    private static final d[] u;
    private static final d[] v;
    private static final d[] w;
    private static final d[] x;
    private static final d[] y;
    private static final d z;
    private final String a;
    private final AssetManager.AssetInputStream b;
    private int c;
    private final HashMap[] d = new HashMap[E.length];
    private ByteOrder e = ByteOrder.BIG_ENDIAN;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private static final byte[] l = {-1, -40, -1};
    private static final byte[] m = {79, 76, 89, 77, 80, 0};
    private static final byte[] n = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final String[] p = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};
    private static final int[] q = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    private static final byte[] r = {65, 83, 67, 73, 73, 0, 0, 0};
    private static final int[] s = {8, 8, 8};
    private static final int[] t = {8};

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class b extends InputStream implements DataInput {
        private static final ByteOrder f = ByteOrder.LITTLE_ENDIAN;
        private static final ByteOrder g = ByteOrder.BIG_ENDIAN;
        private DataInputStream b;
        private ByteOrder c;
        private final int d;
        private int e;

        public b(InputStream inputStream) {
            this.c = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.b = dataInputStream;
            int iAvailable = dataInputStream.available();
            this.d = iAvailable;
            this.e = 0;
            this.b.mark(iAvailable);
        }

        @Override // java.io.InputStream
        public int available() {
            return this.b.available();
        }

        @Override // java.io.InputStream
        public int read() {
            this.e++;
            return this.b.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.e++;
            return this.b.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws EOFException {
            int i = this.e + 1;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int i2 = this.b.read();
            if (i2 >= 0) {
                return (byte) i2;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.e += 2;
            return this.b.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.e + i2;
            this.e = i3;
            if (i3 > this.d) {
                throw new EOFException();
            }
            if (this.b.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            int i = this.e + 4;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int i2 = this.b.read();
            int i3 = this.b.read();
            int i4 = this.b.read();
            int i5 = this.b.read();
            if ((i2 | i3 | i4 | i5) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.c;
            if (byteOrder == f) {
                return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
            }
            if (byteOrder == g) {
                return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
            }
            throw new IOException("Invalid byte order: " + this.c);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            int i = this.e + 8;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int i2 = this.b.read();
            int i3 = this.b.read();
            int i4 = this.b.read();
            int i5 = this.b.read();
            int i6 = this.b.read();
            int i7 = this.b.read();
            int i8 = this.b.read();
            int i9 = this.b.read();
            if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.c;
            if (byteOrder == f) {
                return (((long) i9) << 56) + (((long) i8) << 48) + (((long) i7) << 40) + (((long) i6) << 32) + (((long) i5) << 24) + (((long) i4) << 16) + (((long) i3) << 8) + ((long) i2);
            }
            if (byteOrder == g) {
                return (((long) i2) << 56) + (((long) i3) << 48) + (((long) i4) << 40) + (((long) i5) << 32) + (((long) i6) << 24) + (((long) i7) << 16) + (((long) i8) << 8) + ((long) i9);
            }
            throw new IOException("Invalid byte order: " + this.c);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i = this.e + 2;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int i2 = this.b.read();
            int i3 = this.b.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.c;
            if (byteOrder == f) {
                return (short) ((i3 << 8) + i2);
            }
            if (byteOrder == g) {
                return (short) ((i2 << 8) + i3);
            }
            throw new IOException("Invalid byte order: " + this.c);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.e += 2;
            return this.b.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.e++;
            return this.b.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            int i = this.e + 2;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int i2 = this.b.read();
            int i3 = this.b.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.c;
            if (byteOrder == f) {
                return (i3 << 8) + i2;
            }
            if (byteOrder == g) {
                return (i2 << 8) + i3;
            }
            throw new IOException("Invalid byte order: " + this.c);
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) {
            int iMin = Math.min(i, this.d - this.e);
            int iSkipBytes = 0;
            while (iSkipBytes < iMin) {
                iSkipBytes += this.b.skipBytes(iMin - iSkipBytes);
            }
            this.e += iSkipBytes;
            return iSkipBytes;
        }

        public void a(ByteOrder byteOrder) {
            this.c = byteOrder;
        }

        public long b() {
            return ((long) readInt()) & 4294967295L;
        }

        public void a(long j) throws IOException {
            long j2 = this.e;
            if (j2 > j) {
                this.e = 0;
                this.b.reset();
                this.b.mark(this.d);
            } else {
                j -= j2;
            }
            int i = (int) j;
            if (skipBytes(i) != i) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.b.read(bArr, i, i2);
            this.e += i3;
            return i3;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            int length = this.e + bArr.length;
            this.e = length;
            if (length <= this.d) {
                if (this.b.read(bArr, 0, bArr.length) != bArr.length) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        public b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }

        public int a() {
            return this.e;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class c {
        public final int a;
        public final int b;
        public final byte[] c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:167:0x01a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 3, insn: 0x01a6: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:150:0x01a6 */
        public Object d(ByteOrder byteOrder) throws Throwable {
            b bVar;
            InputStream inputStream;
            byte b;
            byte b2;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(this.c);
                    try {
                        bVar.a(byteOrder);
                        int length = 0;
                        switch (this.a) {
                            case 1:
                            case 6:
                                byte[] bArr = this.c;
                                if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                    String str = new String(bArr, a.K);
                                    try {
                                        bVar.close();
                                        break;
                                    } catch (IOException e) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b + 48)});
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (this.b >= a.r.length) {
                                    int i = 0;
                                    while (true) {
                                        if (i >= a.r.length) {
                                            length = a.r.length;
                                        } else if (this.c[i] == a.r[i]) {
                                            i++;
                                        }
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (length < this.b && (b2 = this.c[length]) != 0) {
                                    if (b2 >= 32) {
                                        sb.append((char) b2);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                String string = sb.toString();
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e3) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                }
                                return string;
                            case 3:
                                int[] iArr = new int[this.b];
                                while (length < this.b) {
                                    iArr[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.b];
                                while (length < this.b) {
                                    jArr[length] = bVar.b();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e5) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                }
                                return jArr;
                            case 5:
                                e[] eVarArr = new e[this.b];
                                while (length < this.b) {
                                    eVarArr[length] = new e(bVar.b(), bVar.b());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e6) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                }
                                return eVarArr;
                            case 8:
                                int[] iArr2 = new int[this.b];
                                while (length < this.b) {
                                    iArr2[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.b];
                                while (length < this.b) {
                                    iArr3[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e8) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                }
                                return iArr3;
                            case 10:
                                e[] eVarArr2 = new e[this.b];
                                while (length < this.b) {
                                    eVarArr2[length] = new e(bVar.readInt(), bVar.readInt());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e9) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                }
                                return eVarArr2;
                            case 11:
                                double[] dArr = new double[this.b];
                                while (length < this.b) {
                                    dArr[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return dArr;
                            case 12:
                                double[] dArr2 = new double[this.b];
                                while (length < this.b) {
                                    dArr2[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return dArr2;
                            default:
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return null;
                        }
                    } catch (IOException e13) {
                        e = e13;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e14) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e15) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                        }
                    }
                    throw th;
                }
            } catch (IOException e16) {
                e = e16;
                bVar = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public int b(ByteOrder byteOrder) throws Throwable {
            Object objD = d(byteOrder);
            if (objD == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objD instanceof String) {
                return Integer.parseInt((String) objD);
            }
            if (objD instanceof long[]) {
                long[] jArr = (long[]) objD;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objD instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objD;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String c(ByteOrder byteOrder) throws Throwable {
            Object objD = d(byteOrder);
            if (objD == null) {
                return null;
            }
            if (objD instanceof String) {
                return (String) objD;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objD instanceof long[]) {
                long[] jArr = (long[]) objD;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objD instanceof int[]) {
                int[] iArr = (int[]) objD;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objD instanceof double[]) {
                double[] dArr = (double[]) objD;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objD instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objD;
            while (i < eVarArr.length) {
                sb.append(eVarArr[i].a);
                sb.append(g4.n);
                sb.append(eVarArr[i].b);
                i++;
                if (i != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        public String toString() {
            return "(" + a.p[this.a] + ", data length:" + this.c.length + ")";
        }

        private c(int i, int i2, byte[] bArr) {
            this.a = i;
            this.b = i2;
            this.c = bArr;
        }

        public static c a(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.q[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putShort((short) i);
            }
            return new c(3, iArr.length, byteBufferWrap.array());
        }

        public static c a(int i, ByteOrder byteOrder) {
            return a(new int[]{i}, byteOrder);
        }

        public static c a(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.q[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j : jArr) {
                byteBufferWrap.putInt((int) j);
            }
            return new c(4, jArr.length, byteBufferWrap.array());
        }

        public static c a(long j, ByteOrder byteOrder) {
            return a(new long[]{j}, byteOrder);
        }

        public static c a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.K);
            return new c(2, bytes.length, bytes);
        }

        public static c a(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.q[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.a);
                byteBufferWrap.putInt((int) eVar.b);
            }
            return new c(5, eVarArr.length, byteBufferWrap.array());
        }

        public static c a(e eVar, ByteOrder byteOrder) {
            return a(new e[]{eVar}, byteOrder);
        }

        public double a(ByteOrder byteOrder) throws Throwable {
            Object objD = d(byteOrder);
            if (objD != null) {
                if (objD instanceof String) {
                    return Double.parseDouble((String) objD);
                }
                if (objD instanceof long[]) {
                    long[] jArr = (long[]) objD;
                    if (jArr.length == 1) {
                        return jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (objD instanceof int[]) {
                    int[] iArr = (int[]) objD;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (objD instanceof double[]) {
                    double[] dArr = (double[]) objD;
                    if (dArr.length == 1) {
                        return dArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (objD instanceof e[]) {
                    e[] eVarArr = (e[]) objD;
                    if (eVarArr.length == 1) {
                        return eVarArr[0].a();
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                throw new NumberFormatException("Couldn't find a double value");
            }
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class e {
        public final long a;
        public final long b;

        public double a() {
            return this.a / this.b;
        }

        public String toString() {
            return this.a + "/" + this.b;
        }

        private e(long j, long j2) {
            if (j2 == 0) {
                this.a = 0L;
                this.b = 1L;
            } else {
                this.a = j;
                this.b = j2;
            }
        }
    }

    static {
        int i = 3;
        int i2 = 6;
        int i3 = 4;
        int i4 = 1;
        int i5 = 2;
        int i6 = 5;
        int i7 = 7;
        int i8 = 4;
        int i9 = 3;
        d[] dVarArr = {new d("NewSubfileType", 254, i3), new d("SubfileType", 255, i3), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, i), new d("Compression", 259, i), new d("PhotometricInterpretation", 262, i), new d("ImageDescription", 270, i5), new d("Make", 271, i5), new d("Model", 272, i5), new d("StripOffsets", com.umeng.commonsdk.stateless.b.a, 3, 4), new d("Orientation", 274, i), new d("SamplesPerPixel", 277, i), new d("RowsPerStrip", 278, i9, i8), new d("StripByteCounts", 279, i9, i8), new d("XResolution", 282, i6), new d("YResolution", 283, i6), new d("PlanarConfiguration", 284, i), new d("ResolutionUnit", 296, i), new d("TransferFunction", 301, i), new d("Software", 305, i5), new d("DateTime", 306, i5), new d("Artist", 315, i5), new d("WhitePoint", TypedValues.AttributesType.TYPE_PIVOT_TARGET, i6), new d("PrimaryChromaticities", 319, i6), new d("SubIFDPointer", 330, i3), new d("JPEGInterchangeFormat", InputDeviceCompat.SOURCE_DPAD, i3), new d("JPEGInterchangeFormatLength", 514, i3), new d("YCbCrCoefficients", 529, i6), new d("YCbCrSubSampling", 530, i), new d("YCbCrPositioning", 531, i), new d("ReferenceBlackWhite", 532, i6), new d("Copyright", 33432, i5), new d("ExifIFDPointer", 34665, i3), new d("GPSInfoIFDPointer", 34853, i3), new d("SensorTopBorder", i3, i3), new d("SensorLeftBorder", i6, i3), new d("SensorBottomBorder", i2, i3), new d("SensorRightBorder", i7, i3), new d("ISO", 23, i), new d("JpgFromRaw", 46, i7)};
        u = dVarArr;
        int i10 = 10;
        int i11 = 4;
        int i12 = 3;
        d[] dVarArr2 = {new d("ExposureTime", 33434, i6), new d("FNumber", 33437, i6), new d("ExposureProgram", 34850, i), new d("SpectralSensitivity", 34852, i5), new d("ISOSpeedRatings", 34855, i), new d("OECF", 34856, i7), new d("ExifVersion", 36864, i5), new d("DateTimeOriginal", 36867, i5), new d("DateTimeDigitized", 36868, i5), new d("ComponentsConfiguration", 37121, i7), new d("CompressedBitsPerPixel", 37122, i6), new d("ShutterSpeedValue", 37377, i10), new d("ApertureValue", 37378, i6), new d("BrightnessValue", 37379, i10), new d("ExposureBiasValue", 37380, i10), new d("MaxApertureValue", 37381, i6), new d("SubjectDistance", 37382, i6), new d("MeteringMode", 37383, i), new d("LightSource", 37384, i), new d("Flash", 37385, i), new d("FocalLength", 37386, i6), new d("SubjectArea", 37396, i), new d("MakerNote", 37500, i7), new d("UserComment", 37510, i7), new d("SubSecTime", 37520, i5), new d("SubSecTimeOriginal", 37521, i5), new d("SubSecTimeDigitized", 37522, i5), new d("FlashpixVersion", 40960, i7), new d("ColorSpace", 40961, i), new d("PixelXDimension", 40962, i12, i11), new d("PixelYDimension", 40963, i12, i11), new d("RelatedSoundFile", 40964, i5), new d("InteroperabilityIFDPointer", 40965, i3), new d("FlashEnergy", 41483, i6), new d("SpatialFrequencyResponse", 41484, i7), new d("FocalPlaneXResolution", 41486, i6), new d("FocalPlaneYResolution", 41487, i6), new d("FocalPlaneResolutionUnit", 41488, i), new d("SubjectLocation", 41492, i), new d("ExposureIndex", 41493, i6), new d("SensingMethod", 41495, i), new d("FileSource", 41728, i7), new d("SceneType", 41729, i7), new d("CFAPattern", 41730, i7), new d("CustomRendered", 41985, i), new d("ExposureMode", 41986, i), new d("WhiteBalance", 41987, i), new d("DigitalZoomRatio", 41988, i6), new d("FocalLengthIn35mmFilm", 41989, i), new d("SceneCaptureType", 41990, i), new d("GainControl", 41991, i), new d("Contrast", 41992, i), new d("Saturation", 41993, i), new d("Sharpness", 41994, i), new d("DeviceSettingDescription", 41995, i7), new d("SubjectDistanceRange", 41996, i), new d("ImageUniqueID", 42016, i5), new d("DNGVersion", 50706, i4), new d("DefaultCropSize", 50720, i12, i11)};
        v = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, i4), new d("GPSLatitudeRef", i4, i5), new d("GPSLatitude", i5, i6), new d("GPSLongitudeRef", i, i5), new d("GPSLongitude", i3, i6), new d("GPSAltitudeRef", i6, i4), new d("GPSAltitude", i2, i6), new d("GPSTimeStamp", i7, i6), new d("GPSSatellites", 8, i5), new d("GPSStatus", 9, i5), new d("GPSMeasureMode", 10, i5), new d("GPSDOP", 11, i6), new d("GPSSpeedRef", 12, i5), new d("GPSSpeed", 13, i6), new d("GPSTrackRef", 14, i5), new d("GPSTrack", 15, i6), new d("GPSImgDirectionRef", 16, i5), new d("GPSImgDirection", 17, i6), new d("GPSMapDatum", 18, i5), new d("GPSDestLatitudeRef", 19, i5), new d("GPSDestLatitude", 20, i6), new d("GPSDestLongitudeRef", 21, i5), new d("GPSDestLongitude", 22, i6), new d("GPSDestBearingRef", 23, i5), new d("GPSDestBearing", 24, i6), new d("GPSDestDistanceRef", 25, i5), new d("GPSDestDistance", 26, i6), new d("GPSProcessingMethod", 27, i7), new d("GPSAreaInformation", 28, i7), new d("GPSDateStamp", 29, i5), new d("GPSDifferential", 30, i)};
        w = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", i4, i5)};
        x = dVarArr4;
        int i13 = 4;
        int i14 = 3;
        d[] dVarArr5 = {new d("NewSubfileType", 254, i3), new d("SubfileType", 255, i3), new d("ThumbnailImageWidth", 256, i14, i13), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, i), new d("Compression", 259, i), new d("PhotometricInterpretation", 262, i), new d("ImageDescription", 270, i5), new d("Make", 271, i5), new d("Model", 272, i5), new d("StripOffsets", com.umeng.commonsdk.stateless.b.a, i14, i13), new d("Orientation", 274, i), new d("SamplesPerPixel", 277, i), new d("RowsPerStrip", 278, i14, i13), new d("StripByteCounts", 279, i14, i13), new d("XResolution", 282, i6), new d("YResolution", 283, i6), new d("PlanarConfiguration", 284, i), new d("ResolutionUnit", 296, i), new d("TransferFunction", 301, i), new d("Software", 305, i5), new d("DateTime", 306, i5), new d("Artist", 315, i5), new d("WhitePoint", TypedValues.AttributesType.TYPE_PIVOT_TARGET, i6), new d("PrimaryChromaticities", 319, i6), new d("SubIFDPointer", 330, i3), new d("JPEGInterchangeFormat", InputDeviceCompat.SOURCE_DPAD, i3), new d("JPEGInterchangeFormatLength", 514, i3), new d("YCbCrCoefficients", 529, i6), new d("YCbCrSubSampling", 530, i), new d("YCbCrPositioning", 531, i), new d("ReferenceBlackWhite", 532, i6), new d("Copyright", 33432, i5), new d("ExifIFDPointer", 34665, i3), new d("GPSInfoIFDPointer", 34853, i3), new d("DNGVersion", 50706, i4), new d("DefaultCropSize", 50720, 3, 4)};
        y = dVarArr5;
        z = new d("StripOffsets", com.umeng.commonsdk.stateless.b.a, i);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, i3), new d("ImageProcessingIFDPointer", 8256, i3)};
        A = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, i3), new d("PreviewImageLength", 258, i3)};
        B = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", RemoteView.REQUEST_CODE_PHOTO, i)};
        C = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, i)};
        D = dVarArr9;
        int i15 = 4;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        E = dVarArr10;
        F = new d[]{new d("SubIFDPointer", 330, i15), new d("ExifIFDPointer", 34665, i15), new d("GPSInfoIFDPointer", 34853, i15), new d("InteroperabilityIFDPointer", 40965, i15), new d("CameraSettingsIFDPointer", 8224, i4), new d("ImageProcessingIFDPointer", 8256, i4)};
        new d("JPEGInterchangeFormat", InputDeviceCompat.SOURCE_DPAD, i15);
        new d("JPEGInterchangeFormatLength", 514, i15);
        G = new HashMap[dVarArr10.length];
        H = new HashMap[dVarArr10.length];
        I = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        J = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        K = charsetForName;
        L = "Exif\u0000\u0000".getBytes(charsetForName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        o = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i16 = 0;
        while (true) {
            d[][] dVarArr11 = E;
            if (i16 >= dVarArr11.length) {
                HashMap map = J;
                d[] dVarArr12 = F;
                map.put(Integer.valueOf(dVarArr12[0].a), 5);
                map.put(Integer.valueOf(dVarArr12[1].a), 1);
                map.put(Integer.valueOf(dVarArr12[2].a), 2);
                map.put(Integer.valueOf(dVarArr12[3].a), 3);
                map.put(Integer.valueOf(dVarArr12[4].a), 7);
                map.put(Integer.valueOf(dVarArr12[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
            G[i16] = new HashMap();
            H[i16] = new HashMap();
            for (d dVar : dVarArr11[i16]) {
                G[i16].put(Integer.valueOf(dVar.a), dVar);
                H[i16].put(dVar.b, dVar);
            }
            i16++;
        }
    }

    public a(String str) throws Throwable {
        if (str == null) {
            throw new IllegalArgumentException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.b = null;
        this.a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                a((InputStream) fileInputStream2);
                a((Closeable) fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                a((Closeable) fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void e() {
        String strA = a("DateTimeOriginal");
        if (strA != null) {
            this.d[0].put("DateTime", c.a(strA));
        }
        if (a("ImageWidth") == null) {
            this.d[0].put("ImageWidth", c.a(0L, this.e));
        }
        if (a("ImageLength") == null) {
            this.d[0].put("ImageLength", c.a(0L, this.e));
        }
        if (a("Orientation") == null) {
            this.d[0].put("Orientation", c.a(0L, this.e));
        }
        if (a("LightSource") == null) {
            this.d[1].put("LightSource", c.a(0L, this.e));
        }
    }

    private void f(b bVar) throws Throwable {
        HashMap map = this.d[4];
        c cVar = (c) map.get("Compression");
        if (cVar == null) {
            this.f = 6;
            a(bVar, map);
            return;
        }
        int iB = cVar.b(this.e);
        this.f = iB;
        if (iB != 1) {
            if (iB == 6) {
                a(bVar, map);
                return;
            } else if (iB != 7) {
                return;
            }
        }
        if (a(map)) {
            b(bVar, map);
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class d {
        public final int a;
        public final String b;

        private d(String str, int i, int i2) {
            this.b = str;
            this.a = i;
        }

        private d(String str, int i, int i2, int i3) {
            this.b = str;
            this.a = i;
        }
    }

    private c b(String str) {
        for (int i = 0; i < E.length; i++) {
            Object obj = this.d[i].get(str);
            if (obj != null) {
                return (c) obj;
            }
        }
        return null;
    }

    private boolean c(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    private boolean d(byte[] bArr) throws IOException {
        b bVar = new b(bArr);
        ByteOrder byteOrderE = e(bVar);
        this.e = byteOrderE;
        bVar.a(byteOrderE);
        short s2 = bVar.readShort();
        bVar.close();
        return s2 == 85;
    }

    public String a(String str) {
        c cVarB = b(str);
        if (cVarB != null) {
            if (!I.contains(str)) {
                return cVarB.c(this.e);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = cVarB.a;
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + cVarB.a);
                    return null;
                }
                e[] eVarArr = (e[]) cVarB.d(this.e);
                if (eVarArr != null && eVarArr.length == 3) {
                    return String.format("%02d:%02d:%02d", Integer.valueOf((int) (eVarArr[0].a / eVarArr[0].b)), Integer.valueOf((int) (eVarArr[1].a / eVarArr[1].b)), Integer.valueOf((int) (eVarArr[2].a / eVarArr[2].b)));
                }
                Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                return null;
            }
            try {
                return Double.toString(cVarB.a(this.e));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    private void c(b bVar) throws Throwable {
        c cVar;
        a(bVar, bVar.available());
        b(bVar, 0);
        d(bVar, 0);
        d(bVar, 5);
        d(bVar, 4);
        b((InputStream) bVar);
        if (this.c != 8 || (cVar = (c) this.d[1].get("MakerNote")) == null) {
            return;
        }
        b bVar2 = new b(cVar.c);
        bVar2.a(this.e);
        bVar2.a(6L);
        b(bVar2, 9);
        c cVar2 = (c) this.d[9].get("ColorSpace");
        if (cVar2 != null) {
            this.d[1].put("ColorSpace", cVar2);
        }
    }

    private boolean b(byte[] bArr) throws IOException {
        b bVar = new b(bArr);
        ByteOrder byteOrderE = e(bVar);
        this.e = byteOrderE;
        bVar.a(byteOrderE);
        short s2 = bVar.readShort();
        bVar.close();
        return s2 == 20306 || s2 == 21330;
    }

    private void d(b bVar) throws Throwable {
        c(bVar);
        if (((c) this.d[0].get("JpgFromRaw")) != null) {
            a(bVar, this.k, 5);
        }
        c cVar = (c) this.d[0].get("ISO");
        c cVar2 = (c) this.d[1].get("ISOSpeedRatings");
        if (cVar == null || cVar2 != null) {
            return;
        }
        this.d[1].put("ISOSpeedRatings", cVar);
    }

    private void b(b bVar) throws IOException {
        bVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        bVar.read(bArr);
        bVar.skipBytes(4);
        bVar.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        a(bVar, i, 5);
        bVar.a(i2);
        bVar.a(ByteOrder.BIG_ENDIAN);
        int i3 = bVar.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == z.a) {
                short s2 = bVar.readShort();
                short s3 = bVar.readShort();
                c cVarA = c.a((int) s2, this.e);
                c cVarA2 = c.a((int) s3, this.e);
                this.d[0].put("ImageLength", cVarA);
                this.d[0].put("ImageWidth", cVarA2);
                return;
            }
            bVar.skipBytes(unsignedShort2);
        }
    }

    private void d(b bVar, int i) throws Throwable {
        c cVarA;
        c cVarA2;
        c cVar = (c) this.d[i].get("DefaultCropSize");
        c cVar2 = (c) this.d[i].get("SensorTopBorder");
        c cVar3 = (c) this.d[i].get("SensorLeftBorder");
        c cVar4 = (c) this.d[i].get("SensorBottomBorder");
        c cVar5 = (c) this.d[i].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
                int iB = cVar2.b(this.e);
                int iB2 = cVar4.b(this.e);
                int iB3 = cVar5.b(this.e);
                int iB4 = cVar3.b(this.e);
                if (iB2 <= iB || iB3 <= iB4) {
                    return;
                }
                c cVarA3 = c.a(iB2 - iB, this.e);
                c cVarA4 = c.a(iB3 - iB4, this.e);
                this.d[i].put("ImageLength", cVarA3);
                this.d[i].put("ImageWidth", cVarA4);
                return;
            }
            c(bVar, i);
            return;
        }
        if (cVar.a == 5) {
            e[] eVarArr = (e[]) cVar.d(this.e);
            if (eVarArr != null && eVarArr.length == 2) {
                cVarA = c.a(eVarArr[0], this.e);
                cVarA2 = c.a(eVarArr[1], this.e);
            } else {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                return;
            }
        } else {
            int[] iArr = (int[]) cVar.d(this.e);
            if (iArr != null && iArr.length == 2) {
                cVarA = c.a(iArr[0], this.e);
                cVarA2 = c.a(iArr[1], this.e);
            } else {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
        }
        this.d[i].put("ImageWidth", cVarA);
        this.d[i].put("ImageLength", cVarA2);
    }

    private ByteOrder e(b bVar) throws IOException {
        short s2 = bVar.readShort();
        if (s2 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s2));
    }

    public int a(String str, int i) {
        c cVarB = b(str);
        if (cVarB == null) {
            return i;
        }
        try {
            return cVarB.b(this.e);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    private void c(b bVar, int i) throws IOException {
        c cVar;
        c cVar2 = (c) this.d[i].get("ImageLength");
        c cVar3 = (c) this.d[i].get("ImageWidth");
        if ((cVar2 == null || cVar3 == null) && (cVar = (c) this.d[i].get("JPEGInterchangeFormat")) != null) {
            a(bVar, cVar.b(this.e), i);
        }
    }

    private void a(InputStream inputStream) {
        for (int i = 0; i < E.length; i++) {
            try {
                this.d[i] = new HashMap();
            } catch (IOException unused) {
                e();
                return;
            } catch (Throwable th) {
                e();
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        this.c = a(bufferedInputStream);
        b bVar = new b(bufferedInputStream);
        switch (this.c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                c(bVar);
                break;
            case 4:
                a(bVar, 0, 0);
                break;
            case 7:
                a(bVar);
                break;
            case 9:
                b(bVar);
                break;
            case 10:
                d(bVar);
                break;
        }
        f(bVar);
        e();
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0233 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x011f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0140  */
    /* JADX WARN: Code duplicated, block: B:50:0x0144  */
    /* JADX WARN: Code duplicated, block: B:51:0x015a  */
    /* JADX WARN: Code duplicated, block: B:54:0x016e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0172  */
    /* JADX WARN: Code duplicated, block: B:58:0x0175  */
    /* JADX WARN: Code duplicated, block: B:60:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x0189  */
    /* JADX WARN: Code duplicated, block: B:67:0x018e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0193  */
    /* JADX WARN: Code duplicated, block: B:72:0x019e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:93:0x0230  */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0144, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01b4, please report this as an issue */
    private void b(b bVar, int i) throws IOException {
        int i2;
        long j;
        boolean z2;
        short s2;
        short s3;
        int i3;
        int i4;
        Object obj;
        int i5;
        int unsignedShort;
        long jB;
        int i6;
        int i7;
        long j2;
        if (bVar.e + 2 > bVar.d) {
            return;
        }
        short s4 = bVar.readShort();
        if (bVar.e + (s4 * 12) > bVar.d) {
            return;
        }
        short s5 = 0;
        while (s5 < s4) {
            int unsignedShort2 = bVar.readUnsignedShort();
            int unsignedShort3 = bVar.readUnsignedShort();
            int i8 = bVar.readInt();
            long jA = bVar.a() + 4;
            d dVar = (d) G[i].get(Integer.valueOf(unsignedShort2));
            if (dVar == null) {
                Log.w("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            } else {
                if (unsignedShort3 > 0) {
                    int[] iArr = q;
                    if (unsignedShort3 < iArr.length) {
                        j = ((long) i8) * ((long) iArr[unsignedShort3]);
                        if (j < 0 || j > 2147483647L) {
                            Log.w("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i8);
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        bVar.a(jA);
                        s2 = s4;
                        s3 = s5;
                    } else {
                        s2 = s4;
                        if (j > 4) {
                            i6 = bVar.readInt();
                            i7 = this.c;
                            s3 = s5;
                            if (i7 == 7) {
                                if ("MakerNote".equals(dVar.b)) {
                                    this.h = i6;
                                } else if (i != 6 && "ThumbnailImage".equals(dVar.b)) {
                                    this.i = i6;
                                    this.j = i8;
                                    c cVarA = c.a(6, this.e);
                                    i3 = unsignedShort3;
                                    i4 = i8;
                                    c cVarA2 = c.a(this.i, this.e);
                                    c cVarA3 = c.a(this.j, this.e);
                                    this.d[4].put("Compression", cVarA);
                                    this.d[4].put("JPEGInterchangeFormat", cVarA2);
                                    this.d[4].put("JPEGInterchangeFormatLength", cVarA3);
                                }
                                i3 = unsignedShort3;
                                i4 = i8;
                            } else {
                                i3 = unsignedShort3;
                                i4 = i8;
                                if (i7 == 10 && "JpgFromRaw".equals(dVar.b)) {
                                    this.k = i6;
                                }
                            }
                            j2 = i6;
                            if (j2 + j <= bVar.d) {
                                bVar.a(j2);
                            } else {
                                Log.w("ExifInterface", "Skip the tag entry since data offset is invalid: " + i6);
                                bVar.a(jA);
                            }
                        } else {
                            s3 = s5;
                            i3 = unsignedShort3;
                            i4 = i8;
                        }
                        obj = J.get(Integer.valueOf(unsignedShort2));
                        if (obj != null) {
                            i5 = i3;
                            if (i5 != 3) {
                                unsignedShort = bVar.readUnsignedShort();
                            } else {
                                if (i5 != 4) {
                                    jB = bVar.b();
                                } else if (i5 == 8) {
                                    unsignedShort = bVar.readShort();
                                } else if (i5 != 9 || i5 == 13) {
                                    unsignedShort = bVar.readInt();
                                } else {
                                    jB = -1;
                                }
                                if (jB <= 0 && jB < bVar.d) {
                                    bVar.a(jB);
                                    b(bVar, ((Integer) obj).intValue());
                                } else {
                                    Log.w("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jB);
                                }
                                bVar.a(jA);
                            }
                            jB = unsignedShort;
                            if (jB <= 0) {
                                Log.w("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jB);
                            } else {
                                Log.w("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jB);
                            }
                            bVar.a(jA);
                        } else {
                            byte[] bArr = new byte[(int) j];
                            bVar.readFully(bArr);
                            c cVar = new c(i3, i4, bArr);
                            this.d[i].put(dVar.b, cVar);
                            if ("DNGVersion".equals(dVar.b)) {
                                this.c = 3;
                            }
                            if (((!"Make".equals(dVar.b) || "Model".equals(dVar.b)) && cVar.c(this.e).contains("PENTAX")) || ("Compression".equals(dVar.b) && cVar.b(this.e) == 65535)) {
                                this.c = 8;
                            }
                            if (bVar.a() != jA) {
                                bVar.a(jA);
                            }
                        }
                    }
                    s5 = (short) (s3 + 1);
                    s4 = s2;
                }
                Log.w("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
            }
            z2 = false;
            j = 0;
            if (!z2) {
                bVar.a(jA);
                s2 = s4;
                s3 = s5;
            } else {
                s2 = s4;
                if (j > 4) {
                    i6 = bVar.readInt();
                    i7 = this.c;
                    s3 = s5;
                    if (i7 == 7) {
                        if ("MakerNote".equals(dVar.b)) {
                            this.h = i6;
                        } else if (i != 6) {
                        }
                        i3 = unsignedShort3;
                        i4 = i8;
                    } else {
                        i3 = unsignedShort3;
                        i4 = i8;
                        if (i7 == 10) {
                            this.k = i6;
                        }
                    }
                    j2 = i6;
                    if (j2 + j <= bVar.d) {
                        bVar.a(j2);
                    } else {
                        Log.w("ExifInterface", "Skip the tag entry since data offset is invalid: " + i6);
                        bVar.a(jA);
                    }
                } else {
                    s3 = s5;
                    i3 = unsignedShort3;
                    i4 = i8;
                }
                obj = J.get(Integer.valueOf(unsignedShort2));
                if (obj != null) {
                    i5 = i3;
                    if (i5 != 3) {
                        unsignedShort = bVar.readUnsignedShort();
                    } else {
                        if (i5 != 4) {
                            jB = bVar.b();
                        } else if (i5 == 8) {
                            if (i5 != 9) {
                            }
                            unsignedShort = bVar.readInt();
                        } else {
                            unsignedShort = bVar.readShort();
                        }
                        if (jB <= 0) {
                            Log.w("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jB);
                        } else {
                            Log.w("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jB);
                        }
                        bVar.a(jA);
                    }
                    jB = unsignedShort;
                    if (jB <= 0) {
                        Log.w("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jB);
                    } else {
                        Log.w("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jB);
                    }
                    bVar.a(jA);
                } else {
                    byte[] bArr2 = new byte[(int) j];
                    bVar.readFully(bArr2);
                    c cVar2 = new c(i3, i4, bArr2);
                    this.d[i].put(dVar.b, cVar2);
                    if ("DNGVersion".equals(dVar.b)) {
                        this.c = 3;
                    }
                    if (!"Make".equals(dVar.b)) {
                    }
                    this.c = 8;
                    if (bVar.a() != jA) {
                        bVar.a(jA);
                    }
                }
            }
            s5 = (short) (s3 + 1);
            s4 = s2;
        }
        if (bVar.a() + 4 > bVar.d || (i2 = bVar.readInt()) <= 8 || i2 >= bVar.d) {
            return;
        }
        bVar.a(i2);
        if (this.d[4].isEmpty()) {
            b(bVar, 4);
        } else if (this.d[5].isEmpty()) {
            b(bVar, 5);
        }
    }

    private int a(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        if (bufferedInputStream.read(bArr) == 5000) {
            bufferedInputStream.reset();
            if (a(bArr)) {
                return 4;
            }
            if (c(bArr)) {
                return 9;
            }
            if (b(bArr)) {
                return 7;
            }
            return d(bArr) ? 10 : 0;
        }
        throw new EOFException();
    }

    private static boolean a(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = l;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0086 A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1067)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private void a(com.finogeeks.lib.applet.externallib.subscaleview.d.a.b r10, int r11, int r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.externallib.subscaleview.d.a.a(com.finogeeks.lib.applet.externallib.subscaleview.d.a$b, int, int):void");
    }

    private void b(b bVar, HashMap map) throws IOException {
        c cVar = (c) map.get("StripOffsets");
        c cVar2 = (c) map.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] jArrA = a(cVar.d(this.e));
        long[] jArrA2 = a(cVar2.d(this.e));
        if (jArrA == null) {
            Log.w("ExifInterface", "stripOffsets should not be null.");
            return;
        }
        if (jArrA2 == null) {
            Log.w("ExifInterface", "stripByteCounts should not be null.");
            return;
        }
        long j = 0;
        for (long j2 : jArrA2) {
            j += j2;
        }
        byte[] bArr = new byte[(int) j];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < jArrA.length; i3++) {
            int i4 = (int) jArrA[i3];
            int i5 = (int) jArrA2[i3];
            int i6 = i4 - i;
            if (i6 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
            }
            bVar.a(i6);
            int i7 = i + i6;
            byte[] bArr2 = new byte[i5];
            bVar.read(bArr2);
            i = i7 + i5;
            System.arraycopy(bArr2, 0, bArr, i2, i5);
            i2 += i5;
        }
    }

    private boolean b(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.b(this.e) <= 512 && cVar2.b(this.e) <= 512;
    }

    private void b(InputStream inputStream) throws Throwable {
        a(0, 5);
        a(0, 4);
        a(5, 4);
        c cVar = (c) this.d[1].get("PixelXDimension");
        c cVar2 = (c) this.d[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.d[0].put("ImageWidth", cVar);
            this.d[0].put("ImageLength", cVar2);
        }
        if (this.d[4].isEmpty() && b(this.d[5])) {
            HashMap[] mapArr = this.d;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (b(this.d[4])) {
            return;
        }
        Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
    }

    private void a(b bVar) throws Throwable {
        int i;
        int i2;
        c(bVar);
        c cVar = (c) this.d[1].get("MakerNote");
        if (cVar != null) {
            b bVar2 = new b(cVar.c);
            bVar2.a(this.e);
            byte[] bArr = m;
            byte[] bArr2 = new byte[bArr.length];
            bVar2.readFully(bArr2);
            bVar2.a(0L);
            byte[] bArr3 = n;
            byte[] bArr4 = new byte[bArr3.length];
            bVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                bVar2.a(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                bVar2.a(12L);
            }
            b(bVar2, 6);
            c cVar2 = (c) this.d[7].get("PreviewImageStart");
            c cVar3 = (c) this.d[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.d[5].put("JPEGInterchangeFormat", cVar2);
                this.d[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) this.d[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.d(this.e);
                if (iArr != null && iArr.length == 4) {
                    int i3 = iArr[2];
                    int i4 = iArr[0];
                    if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                        return;
                    }
                    int i5 = (i3 - i4) + 1;
                    int i6 = (i - i2) + 1;
                    if (i5 < i6) {
                        int i7 = i5 + i6;
                        i6 = i7 - i6;
                        i5 = i7 - i6;
                    }
                    c cVarA = c.a(i5, this.e);
                    c cVarA2 = c.a(i6, this.e);
                    this.d[0].put("ImageWidth", cVarA);
                    this.d[0].put("ImageLength", cVarA2);
                    return;
                }
                Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
            }
        }
    }

    private void a(byte[] bArr, int i) throws IOException {
        b bVar = new b(bArr);
        a(bVar, bArr.length);
        b(bVar, i);
    }

    private void a(b bVar, int i) throws IOException {
        ByteOrder byteOrderE = e(bVar);
        this.e = byteOrderE;
        bVar.a(byteOrderE);
        int unsignedShort = bVar.readUnsignedShort();
        int i2 = this.c;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i3 = bVar.readInt();
        if (i3 >= 8 && i3 < i) {
            int i4 = i3 - 8;
            if (i4 <= 0 || bVar.skipBytes(i4) == i4) {
                return;
            }
            throw new IOException("Couldn't jump to first Ifd: " + i4);
        }
        throw new IOException("Invalid first Ifd offset: " + i3);
    }

    private void a(b bVar, HashMap map) throws Throwable {
        int i;
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iB = cVar.b(this.e);
        int iMin = Math.min(cVar2.b(this.e), bVar.available() - iB);
        int i2 = this.c;
        if (i2 == 4 || i2 == 9 || i2 == 10) {
            i = this.g;
        } else {
            if (i2 == 7) {
                i = this.h;
            }
            if (iB > 0 || iMin <= 0 || this.a != null || this.b != null) {
                return;
            }
            bVar.a(iB);
            bVar.readFully(new byte[iMin]);
            return;
        }
        iB += i;
        if (iB > 0) {
        }
    }

    private boolean a(HashMap map) throws Throwable {
        c cVar;
        c cVar2 = (c) map.get("BitsPerSample");
        if (cVar2 == null) {
            return false;
        }
        int[] iArr = (int[]) cVar2.d(this.e);
        int[] iArr2 = s;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.c != 3 || (cVar = (c) map.get("PhotometricInterpretation")) == null) {
            return false;
        }
        int iB = cVar.b(this.e);
        return (iB == 1 && Arrays.equals(iArr, t)) || (iB == 6 && Arrays.equals(iArr, iArr2));
    }

    private void a(int i, int i2) throws Throwable {
        if (this.d[i].isEmpty() || this.d[i2].isEmpty()) {
            return;
        }
        c cVar = (c) this.d[i].get("ImageLength");
        c cVar2 = (c) this.d[i].get("ImageWidth");
        c cVar3 = (c) this.d[i2].get("ImageLength");
        c cVar4 = (c) this.d[i2].get("ImageWidth");
        if (cVar == null || cVar2 == null || cVar3 == null || cVar4 == null) {
            return;
        }
        int iB = cVar.b(this.e);
        int iB2 = cVar2.b(this.e);
        int iB3 = cVar3.b(this.e);
        int iB4 = cVar4.b(this.e);
        if (iB >= iB3 || iB2 >= iB4) {
            return;
        }
        HashMap[] mapArr = this.d;
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    private static long[] a(Object obj) {
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            long[] jArr = new long[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                jArr[i] = iArr[i];
            }
            return jArr;
        }
        if (obj instanceof long[]) {
            return (long[]) obj;
        }
        return null;
    }
}
