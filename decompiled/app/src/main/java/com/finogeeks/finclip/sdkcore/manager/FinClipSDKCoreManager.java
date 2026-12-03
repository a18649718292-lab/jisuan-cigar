package com.finogeeks.finclip.sdkcore.manager;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FinClipSDKCoreManager {
    private volatile String cachedBusinessInfo;
    private volatile String cachedContactKey;
    private volatile String cachedSecretKey;
    private volatile String cachedUploadKey;

    private native int closeFtpkg(long j);

    private native byte[] decode(String str);

    private native String decodeAESContent(String str);

    private native byte[] decodeBySMx(String str);

    private native String decodeConfigure(String str);

    private native String decodeSMContent(String str);

    private native int decompress(String str, String str2);

    private native int decompressData(byte[] bArr, String str);

    private native int decompressStreamEnd(long j);

    private native long decompressStreamStart(String str);

    private native int decompressStreamUpdate(long j, byte[] bArr, int i);

    private native String encodeAESContent(String str);

    private native String encodeSMContent(String str);

    private native byte[] fileReadChunkInFtpkg(long j, String str, int i, int i2);

    private native byte[] fileReadInFtpkg(long j, String str);

    private native int fileStatInFtpkg(long j, String str, fc_pack_stat fc_pack_statVar);

    private native int fileStoreInFtpkg(long j, String str, String str2);

    private native String getFsJson(long j, String str);

    private native String makeSM2Key();

    private native String makeSM2PrivateKey(String str);

    private native String messageDigest(String str);

    private native String messageDigestSha256(String str);

    private native long openFtpkg(String str);

    private native String sdkcoreBusinessInfo();

    private native String sdkcoreContactKey();

    private native String sdkcoreInfo();

    private native String sdkcoreSecretKey();

    private native String sdkcoreUploadKey();

    private native String sm2Decode(String str, String str2);

    private native String sm2Encode(String str, String str2);

    private native String sm2Sign(String str, String str2);

    private native int sm2Verify(String str, String str2, String str3);

    static {
        System.loadLibrary("sdkcore");
    }

    public static class fc_pack_stat {
        public int mode;
        public int size;

        public boolean isFile() {
            return (this.mode & 1) != 0;
        }

        public boolean isDir() {
            return (this.mode & 2) != 0;
        }
    }

    public FinClipSDKCoreManager(Builder builder) {
    }

    public static class Builder {
        public FinClipSDKCoreManager build() {
            return new FinClipSDKCoreManager(this);
        }
    }

    public String messageDigestBySM(String str) {
        return messageDigest(str);
    }

    public String messageDigestBySHA(String str) {
        return messageDigestSha256(str);
    }

    public String decodeContentBySM(String str) {
        return decodeSMContent(str);
    }

    public String decodeContentByAES(String str) {
        return decodeAESContent(str);
    }

    public String encodeContentBySM(String str) {
        return encodeSMContent(str);
    }

    public String encodeContentByAES(String str) {
        return encodeAESContent(str);
    }

    public String decodeConfig(String str) {
        return decodeConfigure(str);
    }

    public String getSDKCoreInfo() {
        return sdkcoreInfo();
    }

    public Map<String, String> getSM2Key() {
        String strMakeSM2Key = makeSM2Key();
        HashMap map = new HashMap();
        map.put("private_key", strMakeSM2Key.substring(0, strMakeSM2Key.indexOf("@")));
        map.put("public_key", strMakeSM2Key.substring(strMakeSM2Key.indexOf("@") + 1));
        return map;
    }

    public String getSM2PrivateKey(String str) {
        return makeSM2PrivateKey(str);
    }

    public String encodeBySM2(String str, String str2) {
        if (str == null || str.length() == 0) {
            return "";
        }
        return sm2Encode(str, str2);
    }

    public String decodeBySM2(String str, String str2) {
        if (str == null || str.length() == 0) {
            return "";
        }
        return sm2Decode(str, str2);
    }

    public Map<String, String> makeSM2Sign(String str, String str2) {
        HashMap map = new HashMap();
        if (str != null && str.length() != 0) {
            String strSm2Sign = sm2Sign(str, str2);
            map.put("hash", strSm2Sign.substring(0, strSm2Sign.indexOf("@")));
            map.put("sign", strSm2Sign.substring(strSm2Sign.indexOf("@") + 1));
        }
        return map;
    }

    public int makeSM2Verify(String str, String str2, String str3) {
        return sm2Verify(str, str2, str3);
    }

    public String decodeKey(String str) {
        try {
            return new String(decode(str));
        } catch (Exception unused) {
            return "";
        }
    }

    public String decodeKeyBySM(String str) {
        try {
            return new String(decodeBySMx(str));
        } catch (Exception unused) {
            return "";
        }
    }

    public String getSDKCoreBusinessInfo() {
        if (this.cachedBusinessInfo == null) {
            synchronized (this) {
                if (this.cachedBusinessInfo == null) {
                    this.cachedBusinessInfo = sdkcoreBusinessInfo();
                }
            }
        }
        return this.cachedBusinessInfo;
    }

    public String getSDKCoreUploadKey() {
        if (this.cachedUploadKey == null) {
            synchronized (this) {
                if (this.cachedUploadKey == null) {
                    this.cachedUploadKey = sdkcoreUploadKey();
                }
            }
        }
        return this.cachedUploadKey;
    }

    public String getSDKCoreSecretKey() {
        if (this.cachedSecretKey == null) {
            synchronized (this) {
                if (this.cachedSecretKey == null) {
                    this.cachedSecretKey = sdkcoreSecretKey();
                }
            }
        }
        return this.cachedSecretKey;
    }

    public String getSDKCoreContactKey() {
        if (this.cachedContactKey == null) {
            synchronized (this) {
                if (this.cachedContactKey == null) {
                    this.cachedContactKey = sdkcoreContactKey();
                }
            }
        }
        return this.cachedContactKey;
    }

    public long makeOpenFtpkg(String str) {
        return openFtpkg(str);
    }

    public int makeCloseFtpkg(long j) {
        return closeFtpkg(j);
    }

    public fc_pack_stat makeFileStatInFtpkg(long j, String str) {
        fc_pack_stat fc_pack_statVar = new fc_pack_stat();
        if (fileStatInFtpkg(j, str, fc_pack_statVar) == 0) {
            return fc_pack_statVar;
        }
        return null;
    }

    public byte[] makeFileReadInFtpkg(long j, String str) {
        return fileReadInFtpkg(j, str);
    }

    public byte[] makeFileReadChunkInFtpkg(long j, String str, int i, int i2) {
        return fileReadChunkInFtpkg(j, str, i, i2);
    }

    public int makeFileStoreInFtpkg(long j, String str, String str2) {
        return fileStoreInFtpkg(j, str, str2);
    }

    public String makeGetFsJson(long j, String str) {
        return getFsJson(j, str);
    }

    public int makeDecompress(String str, String str2) {
        return decompress(str, str2);
    }

    public int makeDecompressData(byte[] bArr, String str) {
        return decompressData(bArr, str);
    }

    public long makeDecompressStart(String str) {
        return decompressStreamStart(str);
    }

    public int makeDecompressUpdate(long j, byte[] bArr, int i) {
        return decompressStreamUpdate(j, bArr, i);
    }

    public int makeDecompressEnd(long j) {
        return decompressStreamEnd(j);
    }
}
