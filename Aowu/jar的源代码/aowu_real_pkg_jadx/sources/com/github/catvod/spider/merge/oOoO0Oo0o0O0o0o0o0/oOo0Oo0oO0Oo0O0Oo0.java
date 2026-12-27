package com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.MyCrypto;
import com.github.catvod.spider.Proxy;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoOo0OoO0O0Oo0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.OoOo0Oo0Oo0o0o0Oo0;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import okhttp3.Response;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class oOo0Oo0oO0Oo0O0Oo0 {
    public static volatile JSONObject oOo0Oo0oO0Oo0O0Oo0;
    public static final Object o0OoO0oO0oOoO0O0oO = new Object();
    public static volatile com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o O0OoO0OoOoOo0oO0oO = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o();

    public static void O0O0o0OoOo0oO0oO0o(InputStream inputStream, File file) throws IOException {
        try {
            byte[] bArr = new byte[8192];
            FileOutputStream fileOutputStream = new FileOutputStream(oO0o0O0O0o0o0oOo0o(file));
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    fileOutputStream.close();
                    inputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Exception unused) {
        }
    }

    public static String O0OoO0OoOoOo0oO0oO(String str, String str2) {
        byte[] bArrDecode = Base64.decode(str, 2);
        Charset charset = StandardCharsets.UTF_8;
        return new String(MyCrypto.aesEcbDecrypt(bArrDecode, str2.getBytes(charset)), charset);
    }

    public static byte[] O0OoO0o0o0oOo0oO0O(File file) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                return bArr;
            } finally {
            }
        } catch (Exception e) {
            SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19912, new byte[]{-60, -118, -60, -73, -60, -69, -60, -123, -60, -82, -60, -67, -60, -17, 79, 52, -105, 25, -101, -51, -102, -9, -60, -11, -60, -17}) + e);
            return new byte[0];
        }
    }

    public static String O0OoOoO0OoO0o0O0Oo(String str) {
        return oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.sha1(str.getBytes(StandardCharsets.UTF_8))).toLowerCase();
    }

    public static File O0o0oOoOo0oOoO0o0O(String str) {
        File file = new File(AwInit.context().getFilesDir(), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29907, new byte[]{-53, -57, -53, -55, -53, -47, -53, -45}));
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:13:0x0012, B:15:0x0019, B:18:0x0030, B:19:0x0037, B:21:0x0039, B:23:0x0093, B:26:0x009d, B:29:0x00ba, B:32:0x00c3, B:33:0x00d2, B:28:0x00ae, B:31:0x00c0), top: B:39:0x0009, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void O0oOo0OoOo0o0o0o0o() {
        /*
            org.json.JSONObject r0 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0
            if (r0 == 0) goto L6
            goto Ld3
        L6:
            java.lang.Object r0 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO
            monitor-enter(r0)
            org.json.JSONObject r1 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0     // Catch: java.lang.Throwable -> Lf
            if (r1 == 0) goto L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r1 = move-exception
            goto Ld4
        L12:
            org.json.JSONObject r1 = com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo.O0o0oOoOo0oOoO0o0O()     // Catch: java.lang.Throwable -> Lf
            r2 = 6
            if (r1 == 0) goto L2d
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> Lf
            r3 = {x00d6: FILL_ARRAY_DATA , data: [53, 52, 53, 41, 53, 37} // fill-array     // Catch: java.lang.Throwable -> Lf
            int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()     // Catch: java.lang.Throwable -> Lf
            r4 = r4 ^ 9348(0x2484, float:1.31E-41)
            java.lang.String r3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, r3)     // Catch: java.lang.Throwable -> Lf
            org.json.JSONObject r1 = r1.optJSONObject(r3)     // Catch: java.lang.Throwable -> Lf
            goto L2e
        L2d:
            r1 = 0
        L2e:
            if (r1 != 0) goto L39
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0 = r1     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        L39:
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> Lf
            r3 = {x00de: FILL_ARRAY_DATA , data: [121, 39, 121, 47, 121, 125} // fill-array     // Catch: java.lang.Throwable -> Lf
            int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()     // Catch: java.lang.Throwable -> Lf
            r4 = r4 ^ (-9425(0xffffffffffffdb2f, float:NaN))
            java.lang.String r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, r3)     // Catch: java.lang.Throwable -> Lf
            int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()     // Catch: java.lang.Throwable -> Lf
            r5 = 0
            byte[] r6 = new byte[r5]     // Catch: java.lang.Throwable -> Lf
            r4 = r4 ^ 5740(0x166c, float:8.043E-42)
            java.lang.String r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, r6)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r3 = r1.optString(r3, r4)     // Catch: java.lang.Throwable -> Lf
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> Lf
            r2 = {x00e6: FILL_ARRAY_DATA , data: [119, -104, 59, -124, 29, -105} // fill-array     // Catch: java.lang.Throwable -> Lf
            int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()     // Catch: java.lang.Throwable -> Lf
            r4 = r4 ^ 16690(0x4132, float:2.3388E-41)
            java.lang.String r2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, r2)     // Catch: java.lang.Throwable -> Lf
            byte[] r4 = new byte[r5]     // Catch: java.lang.Throwable -> Lf
            int r6 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()     // Catch: java.lang.Throwable -> Lf
            r6 = r6 ^ 4162(0x1042, float:5.832E-42)
            java.lang.String r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, r4)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r1 = r1.optString(r2, r4)     // Catch: java.lang.Throwable -> Lf
            r2 = 14
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> Lf
            r2 = {x00ee: FILL_ARRAY_DATA , data: [-50, -4, -50, -32, -50, -17, -50, -76, -50, -9, -50, -3, -50, -19} // fill-array     // Catch: java.lang.Throwable -> Lf
            int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()     // Catch: java.lang.Throwable -> Lf
            r4 = r4 ^ 18373(0x47c5, float:2.5746E-41)
            java.lang.String r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, r2)     // Catch: java.lang.Throwable -> Lf
            java.io.File r2 = O0o0oOoOo0oOoO0o0O(r2)     // Catch: java.lang.Throwable -> Lf
            boolean r4 = r2.exists()     // Catch: java.lang.Throwable -> Lf
            if (r4 == 0) goto Lc0
            long r6 = r2.length()     // Catch: java.lang.Throwable -> Lf
            r8 = 0
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 == 0) goto Lc0
            byte[] r4 = O0OoO0o0o0oOo0oO0O(r2)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> Lae
            byte[] r4 = com.github.catvod.spider.MyCrypto.md5(r4)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> Lae
            java.lang.String r4 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(r4)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> Lae
            java.lang.String r4 = r4.toLowerCase()     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> Lae
            goto Lba
        Lae:
            byte[] r4 = new byte[r5]     // Catch: java.lang.Throwable -> Lf
            int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()     // Catch: java.lang.Throwable -> Lf
            r5 = r5 ^ 22533(0x5805, float:3.1575E-41)
            java.lang.String r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, r4)     // Catch: java.lang.Throwable -> Lf
        Lba:
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> Lf
            if (r3 != 0) goto Lc3
        Lc0:
            o0o0oO0o0O0O0OoOo0(r2, r1)     // Catch: java.lang.Throwable -> Lf
        Lc3:
            byte[] r1 = O0OoO0o0o0oOo0oO0O(r2)     // Catch: java.lang.Throwable -> Lf
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lf
            java.lang.String r1 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0OoO0o0Oo0o0o0OoO(r1)     // Catch: java.lang.Throwable -> Lf
            r2.<init>(r1)     // Catch: java.lang.Throwable -> Lf
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0 = r2     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
        Ld3:
            return
        Ld4:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0oOo0OoOo0o0o0o0o():void");
    }

    public static LinkedHashMap O0oOoO0O0Oo0OoOo0o(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28039, new byte[]{96, -76}))) {
                String strTrim = str2.trim();
                int iIndexOf = strTrim.indexOf(61);
                if (iIndexOf > 0) {
                    linkedHashMap.put(strTrim.substring(0, iIndexOf), strTrim.substring(iIndexOf + 1));
                }
            }
        }
        return linkedHashMap;
    }

    public static int O0oOoOoO0O0O0O0o0O(int i, byte[] bArr) {
        byte b = bArr[i];
        int i2 = -1;
        if (b == 105) {
            while (true) {
                if (i >= bArr.length) {
                    break;
                }
                if (bArr[i] == 101) {
                    i2 = i;
                    break;
                }
                i++;
            }
            if (i2 >= 0) {
                return i2 + 1;
            }
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7234), new byte[]{99, -56, 99, -54, 99, -52, 99, -119, 99, -57, 99, -63, 99, -40, 99, -56, 99, -59, 99, -58, 99, -46}));
            return 0;
        }
        if (b == 108 || b == 100) {
            int iO0oOoOoO0O0O0O0o0O = i + 1;
            while (iO0oOoOoO0O0O0O0o0O < bArr.length && bArr[iO0oOoOoO0O0O0O0o0O] != 101) {
                iO0oOoOoO0O0O0O0o0O = O0oOoOoO0O0O0O0o0O(iO0oOoOoO0O0O0O0o0O, bArr);
            }
            if (iO0oOoOoO0O0O0O0o0O < bArr.length) {
                return iO0oOoOoO0O0O0O0o0O + 1;
            }
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19322), new byte[]{68, 94, 68, 92, 68, 90, 68, 31, 68, 84, 68, 80, 68, 73, 68, 79, 68, 27, 68, 81, 68, 95, 68, 84, 68, 68}));
            return 0;
        }
        if (b < 48 || b > 57) {
            throw new IllegalArgumentException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9277), new byte[]{-76, 109, -38, 102, 109, 103, -74, -95, -37, 34, 109, -59, -74, -66, 91, 11, 45, -37, 22, -66, -117, 8, 69, -106, 34, -70, 17, 25, 8, -106}) + i);
        }
        int i3 = i;
        while (true) {
            if (i3 >= bArr.length) {
                break;
            }
            if (bArr[i3] == 58) {
                i2 = i3;
                break;
            }
            i3++;
        }
        if (i2 >= 0) {
            return i2 + 1 + oO0oO0oOo0oO0oO0Oo(bArr, i, i2);
        }
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32589), new byte[]{0, 76, 0, 79, 0, 74, 0, 14, 0, 93, 0, 90, 0, 92, 0, 71, 0, 64, 0, 73}));
        return 0;
    }

    public static void Oo0O0o0oO0o0oOoOo0(String str, String str2) {
        OoOo0Oo0Oo0o0o0Oo0.o0o0o0oOoO0oOo0OoO().getClass();
        String str3 = OoOo0Oo0Oo0o0o0Oo0.O0O0o0OoOo0oO0oO0o;
        String strOO0O0O0O0oOoO0O0Oo = Oo0OoOo0OoO0O0Oo0o.oO0O0O0O0oOoO0O0Oo(Oo0OoOo0OoO0O0Oo0o.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10491), new byte[]{33, 25, 33, 22, 33, 13, 33, 14})), Collections.singletonMap(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32360), new byte[]{-62, 13, 97, 78, -80, -14}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str)));
        StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str3);
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26320, new byte[]{-128, -72, -127, -44, -120, -79, -120, -63, -33, -69}));
        sbOO0oO0oOo0oO0oO0Oo.append(strOO0O0O0O0oOoO0O0Oo);
        SpiderDebug.log(sbOO0oO0oOo0oO0oO0Oo.toString());
        try {
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(String.format(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19059), new byte[]{83, 93, 83, 64, 83, 67, 83, 70, 83, 11, 83, 31, 83, 28, 83, 3, 83, 15, 83, 11, 83, 17, 83, 14, 83, 23, 83, 8, 83, 21, 83, 11, 83, 31, 83, 1, 83, 84, 83, 9, 83, 64, 83, 67, 83, 87, 83, 75, 83, 66, 83, 66, 83, 16, 83, 74, 83, 70, 83, 21, 83, 89, 83, 79, 83, 115, 83, 102, 83, 114, 83, 101, 83, 121, 83, 54, 83, 103, 83, 107, 83, 109, 83, 121, 83, 34, 83, 122, 83, 120, 83, 118, 83, 118, 83, 123, 83, 110, 83, 113, 83, 33, 83, 118, 83, 96, 83, 116, 83, 107, 83, 63, 83, 40, 83, 127}), Integer.valueOf(Proxy.getPort()), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(strOO0O0O0O0oOoO0O0Oo)), null, null);
        } catch (Exception e) {
            SpiderDebug.log(e);
            e.printStackTrace();
        }
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-883), new byte[]{-23, -70, -12, -99, 122, 6, 61, 2, 30, -83, -113, 22, 71, -61, 35, -78, -111, -36, -56, -106, 100, 72, 50, 116, 25, 43, 12, -19, -122, 42, 67, 117, 33, -92, -112, -89, -56, 82, 100, 93, -78, 47, 89, 85, 44, -59, -106, 1, -53, 20, 101, -1, 50, -95, -103, 53, 76, -121, -90, 0, 83, 93, -87, -16})) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7685), new byte[]{14, -66}) + str2);
    }

    public static JsonArray Oo0Oo0o0O0Oo0O0O0o(String str, String str2) {
        try {
            HashMap map = new HashMap();
            map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11142), new byte[]{-58, 32, -58, 47, -58, 35, -58, 43}), str);
            map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25159, new byte[]{-11, 122, -11, 111, -11, 118, -11, 123}), str2);
            String strO0OoOoOo0O0OoOoOo0 = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.oOoO0O0O0o0oOoOoO0.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17018, new byte[]{-75, 73, -75, 77, -75, 65, -75, 67, -75, 92}), map);
            String str3 = OoOo0Oo0Oo0o0o0Oo0.oO0O0O0O0oOoO0O0Oo;
            if (str3 != null && !str3.isEmpty()) {
                strO0OoOoOo0O0OoOoOo0 = strO0OoOoOo0O0OoOoOo0 + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5461, new byte[]{-90, -59, -90, -112, -90, -107, -90, -118, -90, -121, -90, -34}) + str3;
            }
            String strOo0Oo0o0oOoO0O0o0o = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(strO0OoOoOo0O0OoOoOo0, null, null);
            if (strOo0Oo0o0oOoO0O0o0o != null && !strOo0Oo0o0oOoO0O0o0o.isEmpty()) {
                JsonElement jsonElementO0o0o0oOoO0oOo0OoO = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(strOo0Oo0o0oOoO0O0o0o);
                if (jsonElementO0o0o0oOoO0oOo0OoO.isJsonArray()) {
                    return jsonElementO0o0o0oOoO0oOo0OoO.getAsJsonArray();
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String Oo0OoO0O0o0OoO0O0o(String str) {
        byte[] bArrBytes = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(str, Collections.singletonMap(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9003, new byte[]{118, -21, 118, -52, 118, -39, 118, -49, 118, -105, 118, -6, 118, -33, 118, -36, 118, -40, 118, -61}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8064), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "嘌嘯嘹嘫嘩嘨嘦噩噼噦噻噪噥嘛嘦嘠嘵嘿嘤嘡噵嘚嘃噶器器噵噪噦噼嘈嘷嘏噖噗噙噅嘜噑噒噀噈嘪嘚嘝嘀嘊嘹嘔嘒嘸嘛嘁噛噂噅噎噖噈噌噝噔嘴嘶噕噍噏嘮嘥器噮噭噬嘨噌噯噮噧噠嘧嘱噓噻噠噺噹噲嘹嘨嘬嘣嘴嘭嘲嘯嘰嘑嘀噰噃噃噅噕噏嘆嘝嘘嘝嘃嘟嘙嘎噴噔噔嘝嘄嘀嘏嘘嘉嘖嘋嘔嘍")))).body().bytes();
        if (bArrBytes == null || bArrBytes.length == 0 || bArrBytes[0] != 100) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14614, new byte[]{12, -102, 12, -103, 12, -100, 12, -40, 12, -116, 12, -105, 12, -118, 12, -118, 12, -99, 12, -106, 12, -116}));
            return null;
        }
        int i = 1;
        while (i < bArrBytes.length && bArrBytes[i] != 101) {
            int i2 = i;
            while (true) {
                if (i2 >= bArrBytes.length) {
                    i2 = -1;
                    break;
                }
                if (bArrBytes[i2] == 58) {
                    break;
                }
                i2++;
            }
            if (i2 < 0) {
                com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19233), new byte[]{-20, 72, -20, 75, -20, 78, -20, 10, -20, 78, -20, 67, -20, 73, -20, 94, -20, 10, -20, 65, -20, 79, -20, 83}));
                return null;
            }
            int iOO0oO0oOo0oO0oO0Oo = oO0oO0oOo0oO0oO0Oo(bArrBytes, i, i2);
            int i3 = i2 + 1;
            int i4 = iOO0oO0oOo0oO0oO0Oo + i3;
            if (i4 > bArrBytes.length) {
                com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27289, new byte[]{91, -3, 91, -1, 91, -7, 91, -68, 91, -1, 91, -13, 91, -6, 91, -20, 91, -73, 91, -3, 91, -16, 91, -19}));
                return null;
            }
            int iO0oOoOoO0O0O0O0o0O = O0oOoOoO0O0O0O0o0O(i4, bArrBytes);
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24013, new byte[]{-34, -125, -34, -124, -34, -116, -34, -123});
            if (i4 - i3 == strOO0o0o0O0O0oOoOo0o.length()) {
                for (int i5 = 0; i5 < strOO0o0o0O0O0oOoOo0o.length(); i5++) {
                    if (bArrBytes[i3 + i5] != strOO0o0o0O0O0oOoOo0o.charAt(i5)) {
                        break;
                    }
                }
                String upperCase = oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.sha1(Arrays.copyOfRange(bArrBytes, i4, iO0oOoOoO0O0O0O0o0O))).toUpperCase();
                return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{-25, -99, -25, -112, -25, -107, -25, -99, -25, -111, -25, -127, -25, -52, -25, -56, -25, -128, -25, -115, -25, -57, -25, -114, -25, -114, -25, -109, -25, -60, -25, -99, -25, -108, -25, -120, -25, -118, -25, -39}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18095), new StringBuilder(), upperCase);
            }
            i = iO0oOoOoO0O0O0O0o0O;
        }
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9913), new byte[]{49, 59, -104, -56, -52, 33, -26, 91, -13, 113, -7, -28, -4, -79, 126, 66, -15, 28, 51, 57, -56, -59, 87, -58, 43, -102, 21, -105, -118, -102, -59, 17, -30, -97, 42, 8, -23, -41}));
        return null;
    }

    public static String OoO0O0Oo0o0OoOoO0O(LinkedHashMap linkedHashMap) {
        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6410), new byte[0]);
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(';');
            }
            if (!((String) entry.getValue()).equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17414), new byte[]{61, 23, 30, -36, -113, 48, 71, -53, -93, -93, 81, -114, -88, -111}))) {
                sb.append((String) entry.getKey());
                sb.append('=');
                sb.append((String) entry.getValue());
            }
        }
        return sb.toString();
    }

    public static byte[] OoO0oO0O0oO0O0oO0o(byte[] bArr, Key key, int i) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13549), new byte[]{11, 75, 11, 74, 11, 88, 11, 54, 11, 92, 11, 90, 11, 91, 11, 54, 11, 73, 11, 82, 11, 90, 11, 74, 11, 40, 11, 73, 11, 120, 11, 125, 11, 125, 11, 112, 11, 119, 11, 126}));
        cipher.init(i, key);
        return cipher.doFinal(bArr);
    }

    public static String OoO0oOoO0O0Oo0oO0o(String str) {
        return oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.md5(str.getBytes(StandardCharsets.UTF_8))).toLowerCase();
    }

    public static String OoOo0Oo0Oo0o0o0Oo0(String str) {
        if (str.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 548, new byte[]{64, 77, -96, 102, 80, 125, 40, 116}))) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3036), new byte[0]);
        }
        try {
            return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.oOoO0O0O0o0oOoOoO0.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11057, new byte[]{74, -48, 74, -44, 74, -40, 74, -38, 74, -59}), Collections.singletonMap(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15249), new byte[]{-26, 95, -26, 80, -26, 79, -26, 64, -26, 95, -26, 67, -26, 86, -26, 64}), str)), null, null);
        } catch (Exception unused) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3921, new byte[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap o0O0oO0O0oO0O0o0Oo(java.lang.String r4) throws java.lang.Throwable {
        /*
            r0 = 0
            okhttp3.Response r4 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0O0Oo0oO0o0o0oOoO(r4)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            boolean r1 = r4.isSuccessful()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L30
            if (r1 == 0) goto L33
            okhttp3.ResponseBody r1 = r4.body()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L30
            if (r1 != 0) goto L12
            goto L33
        L12:
            okhttp3.ResponseBody r1 = r4.body()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L30
            java.io.InputStream r1 = r1.byteStream()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L30
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeStream(r1)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            if (r1 == 0) goto L23
            r1.close()     // Catch: java.lang.Exception -> L23
        L23:
            r4.close()     // Catch: java.lang.Exception -> L26
        L26:
            return r0
        L27:
            r0 = move-exception
            goto L4f
        L29:
            r2 = move-exception
            goto L3f
        L2b:
            r1 = move-exception
            r3 = r1
            r1 = r0
            r0 = r3
            goto L4f
        L30:
            r2 = move-exception
            r1 = r0
            goto L3f
        L33:
            r4.close()     // Catch: java.lang.Exception -> L36
        L36:
            return r0
        L37:
            r4 = move-exception
            r1 = r0
            r0 = r4
            r4 = r1
            goto L4f
        L3c:
            r2 = move-exception
            r4 = r0
            r1 = r4
        L3f:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L49
            r1.close()     // Catch: java.lang.Exception -> L48
            goto L49
        L48:
        L49:
            if (r4 == 0) goto L4e
            r4.close()     // Catch: java.lang.Exception -> L4e
        L4e:
            return r0
        L4f:
            if (r1 == 0) goto L56
            r1.close()     // Catch: java.lang.Exception -> L55
            goto L56
        L55:
        L56:
            if (r4 == 0) goto L5b
            r4.close()     // Catch: java.lang.Exception -> L5b
        L5b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0O0oO0O0oO0O0o0Oo(java.lang.String):android.graphics.Bitmap");
    }

    public static void o0Oo0o0O0o0o0o0O0o(LinkedHashMap linkedHashMap, List list) {
        if (linkedHashMap == null || list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                String strTrim = str.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27216, new byte[]{-55, 108}), 2)[0].trim();
                int iIndexOf = strTrim.indexOf(61);
                if (iIndexOf > 0) {
                    linkedHashMap.put(strTrim.substring(0, iIndexOf), strTrim.substring(iIndexOf + 1));
                }
            }
        }
    }

    public static byte[] o0Oo0oO0o0oO0OoO0o(byte[] bArr, String str) {
        byte[] bArrDecode = Base64.decode(str.replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6960), new byte[]{-72, -108, -36, 113, 110, 3, -73, 58, 91, -90, 45, -121, 22, -89, -117, 54, 69, -15, 34, -110, 17, 78, -120, -25, -60, 14, 98, 111, 49, 90, -104, -62, 76, 6, 38, 2, -109, 90, -55, -51, -28, -99, -14, 79, -7, 28, 124, -75, -66, 97, 95, 11}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3705), new byte[0])).replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6793, new byte[]{97, 70, -80, -104, -40, 119, -20, 0, 118, 59, -69, 78, 93, -53, 46, -122, 23, 65, 11, -32, -123, -115, -62, -82, -31, 58, 112, -14, -72, 30, -36, 14, -18, 92, 119, 78, 59, -36, 29, -17, 14, -52, 7, 93, -125, -107, 65, -15}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9914, new byte[0])).replaceAll(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5896), new byte[]{-2, -23, -2, -58, -2, -98}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25464), new byte[0])), 2);
        return OoO0oO0O0oO0O0oO0o(bArr, KeyFactory.getInstance(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6610, new byte[]{-92, 47, -92, 46, -92, 60})).generatePublic(new X509EncodedKeySpec(bArrDecode)), 1);
    }

    public static String o0OoO0o0Oo0o0o0OoO(String str) {
        try {
            O0oOo0OoOo0o0o0o0o();
            return oOo0Oo0oO0Oo0O0Oo0.optString(str);
        } catch (Exception unused) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10644, new byte[0]);
        }
    }

    public static String o0OoO0oO0oOoO0O0oO(String str, String str2, String str3) {
        byte[] bArrDecode = Base64.decode(str, 2);
        Charset charset = StandardCharsets.UTF_8;
        return new String(MyCrypto.aesCbcDecrypt(bArrDecode, str2.getBytes(charset), str3.getBytes(charset)), charset);
    }

    public static void o0OoOo0O0o0OoOoOoO(File file, String str) throws IOException {
        oOo0OoO0O0oO0o0oOo(file, str.getBytes());
    }

    public static JSONObject o0OoOoOo0O0OoOoOo0(String str) {
        try {
            O0oOo0OoOo0o0o0o0o();
            return oOo0Oo0oO0Oo0O0Oo0.optJSONObject(str);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static String o0o0o0O0O0OoO0oOo0(File file) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                return new String(bArr, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18789, new byte[]{-128, 113, -128, 113, -128, 96, -128, 10, -128, 24}));
            } catch (IOException e) {
                e.printStackTrace();
                return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23267), new byte[0]);
            }
        } catch (Exception unused) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17074, new byte[0]);
        }
    }

    public static Bitmap o0o0o0OoOo0o0oO0oO(int i, String str) {
        try {
            EnumMap enumMap = new EnumMap(EncodeHintType.class);
            enumMap.put((EnumMap) EncodeHintType.CHARACTER_SET, (EncodeHintType) com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30709), new byte[]{98, -99, 98, -99, 98, -116, 98, -26, 98, -12}));
            enumMap.put((EnumMap) EncodeHintType.MARGIN, (EncodeHintType) 2);
            BitMatrix bitMatrixEncode = new MultiFormatWriter().encode(str, BarcodeFormat.QR_CODE, i, i, enumMap);
            int width = bitMatrixEncode.getWidth();
            int height = bitMatrixEncode.getHeight();
            int[] iArr = new int[width * height];
            for (int i2 = 0; i2 < height; i2++) {
                int i3 = i2 * width;
                for (int i4 = 0; i4 < width; i4++) {
                    iArr[i3 + i4] = bitMatrixEncode.get(i4, i2) ? -16777216 : -1;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
            return bitmapCreateBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void o0o0o0oOoO0oOo0OoO(File file) {
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            Iterator it = (fileArrListFiles == null ? Collections.EMPTY_LIST : Arrays.asList(fileArrListFiles)).iterator();
            while (it.hasNext()) {
                o0o0o0oOoO0oOo0OoO((File) it.next());
            }
        }
        if (file.delete()) {
            SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11874, new byte[]{-13, -26, -13, -57, -13, -50, -13, -57, -13, -42, -13, -57, -13, -58, -13, -104}) + file.getAbsolutePath());
        }
    }

    public static void o0o0oO0o0O0O0OoOo0(File file, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            Response responseO0O0Oo0oO0o0o0oOoO = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0O0Oo0oO0o0o0oOoO(str);
            if (responseO0O0Oo0oO0o0o0oOoO.isSuccessful() && responseO0O0Oo0oO0o0o0oOoO.body() != null) {
                O0O0o0OoOo0oO0oO0o(responseO0O0Oo0oO0o0o0oOoO.body().byteStream(), file);
                return;
            }
            SpiderDebug.log(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26171), new byte[]{-109, 11, 73, -33, -92, -89, -46, 35, -23, 85, 116, -24, -70, 109, -109, 45, -31, -18, -18, 120, -42, -127, 45, -24, 22, -55}) + responseO0O0Oo0oO0o0o0oOoO.code());
        } catch (Exception e) {
            SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30920, new byte[]{-15, -32, -15, -35, -15, -47, -15, -17, -15, -60, -15, -41, -15, -123, -65, -82, 126, -40, -82, -89, -81, -99, -15, -97, -15, -123}) + e);
        }
    }

    public static void o0oO0oO0O0oO0O0O0o(String str, String str2) {
        if (str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30911, new byte[]{5, -11, 5, -24, 5, -21, 5, -18}))) {
            return;
        }
        try {
            JsonArray jsonArrayOo0Oo0o0O0Oo0O0O0o = Oo0Oo0o0O0Oo0O0O0o(str, str2);
            if (jsonArrayOo0Oo0o0O0Oo0O0O0o != null && !jsonArrayOo0Oo0o0O0Oo0O0O0o.isEmpty()) {
                JsonObject asJsonObject = jsonArrayOo0Oo0o0O0Oo0O0O0o.get(0).getAsJsonObject();
                Oo0O0o0oO0o0oOoOo0(asJsonObject.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11861, new byte[]{-99, -32, -99, -25, -99, -7})).getAsString(), asJsonObject.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11534, new byte[]{50, -23, 50, -25, 50, -24, 50, -31})).getAsString());
                return;
            }
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22074, new byte[]{59, 60, 59, 67, 59, 60, 59, 57, 59, 63, 59, 83, 59, 33, 59, 93, 59, 63, 59, 104, 59, 115, 59, 63, 59, 63, 59, 104, 59, 103, 59, 92, 59, 63, 59, 122, 59, 93, 59, 125, 59, 63, 59, 101, 59, 56, 59, 127, 59, 63, 59, 107, 59, 89, 59, 114, 59, 60, 59, 70, 59, 89, 59, 102})));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String oO0O0O0O0oOoO0O0Oo(String str, String... strArr) {
        LinkedHashMap linkedHashMapO0oOoO0O0Oo0OoOo0o = O0oOoO0O0Oo0OoOo0o(str);
        HashSet hashSet = new HashSet(Arrays.asList(strArr));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapO0oOoO0O0Oo0OoOo0o.entrySet()) {
            if (hashSet.contains(entry.getKey())) {
                linkedHashMap.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return OoO0O0Oo0o0OoOoO0O(linkedHashMap);
    }

    public static String oO0OoOoO0o0Oo0Oo0o(String str, List list, String... strArr) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        HashSet hashSet = new HashSet(Arrays.asList(strArr));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!TextUtils.isEmpty(str2)) {
                String strTrim = str2.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31753, new byte[]{119, 86}), 2)[0].trim();
                int iIndexOf = strTrim.indexOf(61);
                if (iIndexOf > 0) {
                    String strSubstring = strTrim.substring(0, iIndexOf);
                    if (hashSet.contains(strSubstring)) {
                        linkedHashMap.put(strSubstring, strTrim.substring(iIndexOf + 1));
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        LinkedHashMap linkedHashMapO0oOoO0O0Oo0OoOo0o = O0oOoO0O0Oo0OoOo0o(str);
        linkedHashMapO0oOoO0O0Oo0OoOo0o.putAll(linkedHashMap);
        return OoO0O0Oo0o0OoOoO0O(linkedHashMapO0oOoO0O0Oo0OoOo0o);
    }

    public static File oO0o0O0O0o0o0oOo0o(File file) throws IOException {
        try {
            if (!file.canWrite()) {
                file.setWritable(true);
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29021), new byte[]{46, 65, 46, 74, 46, 79, 46, 77, 46, 70, 46, 2, 46, 21, 46, 21, 46, 21, 46, 2}) + file);
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return file;
        }
    }

    public static String oO0o0O0oOoOoO0OoOo(int i) {
        StringBuilder sb = new StringBuilder();
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2177, new byte[]{9, 34, 9, 32, 9, 34, 9, 36, 9, 34, 9, 32, 9, 34, 9, 44, 9, 34, 9, 32, 9, 34, 9, 36, 9, 34, 9, 32, 9, 34, 9, 60, 9, 34, 9, 32, 9, 34, 9, 36, 9, 34, 9, 32, 9, 34, 9, 44, 9, 34, 9, 32, 9, 24, 9, 26, 9, 28, 9, 26, 9, 24, 9, 26, 9, 36, 9, 42, 9, 40, 9, 42, 9, 44, 9, 42, 9, 40, 9, 42, 9, 36, 9, 58, 9, 56, 9, 58, 9, 60, 9, 58, 9, 56, 9, 58, 9, 36, 9, 42, 9, 40, 9, 42, 9, 71, 9, 71, 9, 71, 9, 71, 9, 79, 9, 79, 9, 79, 9, 79, 9, 71, 9, 71});
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(strO0o0oO0o0O0O0OoOo0.charAt((int) Math.floor(Math.random() * strO0o0oO0o0O0O0OoOo0.length())));
        }
        return sb.toString();
    }

    public static String oO0o0o0O0O0oOoOo0o(String str, List list) {
        LinkedHashMap linkedHashMapO0oOoO0O0Oo0OoOo0o = O0oOoO0O0Oo0OoOo0o(str);
        o0Oo0o0O0o0o0o0O0o(linkedHashMapO0oOoO0O0Oo0OoOo0o, list);
        return OoO0O0Oo0o0OoOoO0O(linkedHashMapO0oOoO0O0Oo0OoOo0o);
    }

    public static String oO0oO0oO0O0Oo0OoO0(String str, String str2) {
        byte[] bArrDecode = Base64.decode(str, 2);
        byte[] bArrDecode2 = Base64.decode(str2.replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18835, new byte[]{108, -2, 108, -1, 108, -4, 108, -3, 108, -6, 108, -108, 108, -112, 108, -109, 108, -110, 108, -108, 108, -7, 108, -120, 108, -115, 108, -105, 108, -117, 108, -99, 108, -105, 108, -121, 108, -31, 108, -117, 108, -126, 108, -97, 108, -24, 108, -23, 108, -26, 108, -25, 108, -28}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21814), new byte[0])).replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29762), new byte[]{97, 76, 48, -99, -104, 117, -52, 1, -26, 59, -13, 78, 121, -53, 60, -122, 30, 65, 15, 96, -121, -54, -61, -123, 97, -80, 48, -78, 24, 45, -116, 121, -58, 62, 99, 68, -79, -62, 88, -102, -84, 76, 86, 29, -85, 53, -43, -95, 106, -21}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11630), new byte[0])).replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15760), new byte[]{-60, 69, -60, 69, -60, 69, -60, 69, -60, 69, -60, 42, -60, 45, -60, 47, -60, 33, -60, 38, -60, 72, -60, 58, -60, 59, -60, 41, -60, 72, -60, 56, -60, 58, -60, 33, -60, 62, -60, 41, -60, 60, -60, 45, -60, 72, -60, 35, -60, 45, -60, 49, -60, 69, -60, 69, -60, 69, -60, 69, -60, 69}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2333, new byte[0])).replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9472), new byte[]{39, 72, 39, 73, 39, 74, 39, 75, 39, 76, 39, 37, 39, 45, 39, 38, 39, 77, 39, 62, 39, 60, 39, 47, 39, 73, 39, 56, 39, 57, 39, 35, 39, 35, 39, 53, 39, 35, 39, 51, 39, 81, 39, 59, 39, 54, 39, 43, 39, 80, 39, 81, 39, 82, 39, 83, 39, 84}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9671), new byte[0])).replaceAll(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20997), new byte[]{55, 57, -101, -63}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21228, new byte[0])), 2);
        return new String(OoO0oO0O0oO0O0oO0o(bArrDecode, KeyFactory.getInstance(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26957, new byte[]{-16, 30, -16, 30, -16, 15})).generatePrivate(new PKCS8EncodedKeySpec(bArrDecode2)), 2), StandardCharsets.UTF_8);
    }

    public static int oO0oO0oOo0oO0oO0Oo(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i < i2) {
            byte b = bArr[i];
            if (b < 48 || b > 57) {
                com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10356, new byte[]{-123, 69, -62, -14, -31, 45, 112, -124, 56, 33, 28, 93, -114, 102, -57, 99, -29, -21, 113, -91, 56, -63, 28, 28, -114, 93, 71, 114, 35, -23, 17, -77, 8, -117}));
                return 0;
            }
            i3 = (i3 * 10) + (b - 48);
            i++;
        }
        return i3;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String str, String str2, String str3) {
        Charset charset = StandardCharsets.UTF_8;
        return oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(MyCrypto.aesCbcEncrypt(str.getBytes(charset), str2.getBytes(charset), str3.getBytes(charset)));
    }

    public static void oOo0OoO0O0oO0o0oOo(File file, byte[] bArr) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(oO0o0O0O0o0o0oOo0o(file));
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    public static String oOo0oO0oOo0Oo0o0oO(String str) {
        return oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.sha256(str.getBytes(StandardCharsets.UTF_8))).toLowerCase();
    }

    public static void oOoO0O0O0o0oOoOoO0(String str) throws InterruptedException {
        try {
            int iWaitFor = Runtime.getRuntime().exec(str).waitFor();
            if (iWaitFor != 0) {
                SpiderDebug.log(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10646), new byte[]{27, -123, -115, -125, -58, -112, -29, 22, 113, -47, 56, -2, 28, 12, 14, 88, -121, 118, 67, -32, -95, -89, -48, -115, 104, 21, 52, 24, 26, 122, 13, 111, 6, -18, 3, 47, -127, -60, 64, -76, 32, 68, 16, 20, 8, 121, -124, 98, -62, 98, -31, 102, -16, -68}) + iWaitFor + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19781), new byte[]{-8, -10, -4, 77, 126, 85, 63, 116, 31, -32, -113, -85, -57, -126, 99, -97, 49, -100, 24, -63}) + str);
            }
        } catch (Exception e) {
            SpiderDebug.log(e);
        }
    }
}
