package com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.MyCrypto;
import com.github.catvod.spider.Proxy;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoOo0OoO0O0Oo0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.OoOo0Oo0Oo0o0o0Oo0;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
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
import java.security.Key;
import java.security.KeyFactory;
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
import okhttp3.Response;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class oOo0Oo0oO0Oo0O0Oo0 {
    public static volatile com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o O0OoO0OoOoOo0oO0oO;
    public static final Object o0OoO0oO0oOoO0O0oO = null;
    public static volatile JSONObject oOo0Oo0oO0Oo0O0Oo0;

    static {
        o0OoO0oO0oOoO0O0oO = new Object();
        O0OoO0OoOoOo0oO0oO = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o();
    }

    public static void O0O0o0OoOo0oO0oO0o(InputStream r3, File r4) {
        byte[] r0 = new byte[8192];     // Catch: Exception -> L9
        FileOutputStream r1 = new FileOutputStream(oO0o0O0O0o0o0oOo0o(r4));     // Catch: Exception -> L9
    L4:
        int r42 = r3.read(r0);     // Catch: Exception -> L9
        if (r42 == (-1)) goto L7;
        r1.write(r0, 0, r42);     // Catch: Exception -> L9
        goto L4
    L7:
        r1.close();     // Catch: Exception -> L9
        r3.close();     // Catch: Exception -> L9
        return;
    }

    public static String O0OoO0OoOoOo0oO0oO(String r1, String r2) {
        byte[] r12 = Base64.decode(r1, 2);
        Charset r0 = StandardCharsets.UTF_8;
        return new String(MyCrypto.aesEcbDecrypt(r12, r2.getBytes(r0)), r0);
    }

    public static byte[] O0OoO0o0o0oOo0oO0O(File r3) {
        FileInputStream r0 = new FileInputStream(r3);     // Catch: Exception -> L12
        byte[] r32 = new byte[(int) r3.length()];     // Catch: Throwable -> L6
        r0.read(r32);     // Catch: Throwable -> L6
        r0.close();     // Catch: Exception -> L12
        return r32;
    L6:
        th = move-exception;
        r0.close();     // Catch: Throwable -> L9
    L11:
        throw th;     // Catch: Exception -> L12
    L9:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        StringBuilder r02 = new StringBuilder();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19912;
        r02.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-60, -118, -60, -73, -60, -69, -60, -123, -60, -82, -60, -67, -60, -17, 79, 52, -105, 25, -101, -51, -102, -9, -60, -11, -60, -17}));
        r02.append(e);
        SpiderDebug.log(r02.toString());
        return new byte[0];
    }

    public static String O0OoOoO0OoO0o0O0Oo(String r1) {
        return oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.sha1(r1.getBytes(StandardCharsets.UTF_8))).toLowerCase();
    }

    public static File O0o0oOoOo0oOoO0o0O(String r4) {
        File r1 = AwInit.context().getFilesDir();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29907;
        File r0 = new File(r1, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-53, -57, -53, -55, -53, -47, -53, -45}));
        if (r0.exists() == true) goto L6;
        r0.mkdirs();
    L6:
        return new File(r0, r4);
    }

    public static void O0oOo0OoOo0o0o0o0o() {
        if (oOo0Oo0oO0Oo0O0Oo0 != null) goto L40;
        Object r0 = o0OoO0oO0oOoO0O0oO;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L8:
        if (oOo0Oo0oO0Oo0O0Oo0 == null) goto L13;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L13:
        JSONObject r1 = oO0Oo0o0oO0o0Oo0Oo.O0o0oOoOo0oOoO0o0O();     // Catch: Throwable -> L11
        if (r1 == null) goto L16;
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9348;     // Catch: Throwable -> L11
        JSONObject r12 = r1.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{53, 52, 53, 41, 53, 37}));     // Catch: Throwable -> L11
    L17:
        if (r12 != null) goto L21;
        oOo0Oo0oO0Oo0O0Oo0 = new JSONObject();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L21:
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9425);     // Catch: Throwable -> L11
        String r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r42, new byte[]{121, 39, 121, 47, 121, 125});     // Catch: Throwable -> L11
        int r43 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5740;     // Catch: Throwable -> L11
        String r32 = r12.optString(r3, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r43, new byte[0]));     // Catch: Throwable -> L11
        int r44 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16690;     // Catch: Throwable -> L11
        String r2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r44, new byte[]{119, -104, 59, -124, 29, -105});     // Catch: Throwable -> L11
        int r6 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4162;     // Catch: Throwable -> L11
        String r13 = r12.optString(r2, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[0]));     // Catch: Throwable -> L11
        int r45 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18373;     // Catch: Throwable -> L11
        File r22 = O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r45, new byte[]{-50, -4, -50, -32, -50, -17, -50, -76, -50, -9, -50, -3, -50, -19}));     // Catch: Throwable -> L11
        if (r22.exists() == true) goto L25;
    L31:
        o0o0oO0o0O0O0OoOo0(r22, r13);     // Catch: Throwable -> L11
    L32:
        oOo0Oo0oO0Oo0O0Oo0 = new JSONObject(oO0O0O0O0oOoO0O0Oo.o0OoO0o0Oo0o0o0OoO(O0OoO0o0o0oOo0oO0O(r22)));     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L25:
        if (r22.length() == 0) goto L31;
        String r46 = oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.md5(O0OoO0o0o0oOo0oO0O(r22))).toLowerCase();     // Catch: Throwable -> L11 Exception -> L28
    L30:
        if (r32.equals(r46) == true) goto L32;
    L28:
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22533;     // Catch: Throwable -> L11
        r46 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[0]);     // Catch: Throwable -> L11
        goto L30
    L16:
        r12 = null;
        goto L17
    }

    public static LinkedHashMap O0oOoO0O0Oo0OoOo0o(String r7) {
        LinkedHashMap r0 = new LinkedHashMap();
        if (TextUtils.isEmpty(r7) == true) goto L11;
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28039;
        String[] r72 = r7.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{96, -76}));
        int r1 = r72.length;
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L11;
        String r4 = r72[r3].trim();
        int r5 = r4.indexOf(61);
        if (r5 <= 0) goto L10;
        r0.put(r4.substring(0, r5), r4.substring(r5 + 1));
    L10:
        r3 = r3 + 1;
    L11:
        return r0;
    }

    public static int O0oOoOoO0O0O0O0o0O(int r5, byte[] r6) {
        byte r0 = r6[r5];
        int r3 = -1;
        if (r0 != 105) goto L16;
    L5:
        if (r5 >= r6.length) goto L10;
        if (r6[r5] == 101) goto L8;
        r5 = r5 + 1;
        goto L5
    L8:
        r3 = r5;
    L10:
        if (r3 >= 0) goto L12;
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7234), new byte[]{99, -56, 99, -54, 99, -52, 99, -119, 99, -57, 99, -63, 99, -40, 99, -56, 99, -59, 99, -58, 99, -46}));
        return 0;
    L12:
        return r3 + 1;
    L16:
        if (r0 != 108) goto L18;
    L38:
        int r52 = r5 + 1;
    L40:
        if (r52 >= r6.length) goto L45;
        if (r6[r52] == 101) goto L45;
        r52 = O0oOoOoO0O0O0O0o0O(r52, r6);
    L45:
        if (r52 < r6.length) goto L47;
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19322), new byte[]{68, 94, 68, 92, 68, 90, 68, 31, 68, 84, 68, 80, 68, 73, 68, 79, 68, 27, 68, 81, 68, 95, 68, 84, 68, 68}));
        return 0;
    L47:
        return r52 + 1;
    L18:
        if (r0 == 100) goto L38;
        if (r0 < 48) goto L37;
        if (r0 > 57) goto L37;
        int r02 = r5;
    L26:
        if (r02 >= r6.length) goto L31;
        if (r6[r02] == 58) goto L29;
        r02 = r02 + 1;
        goto L26
    L29:
        r3 = r02;
    L31:
        if (r3 >= 0) goto L33;
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32589), new byte[]{0, 76, 0, 79, 0, 74, 0, 14, 0, 93, 0, 90, 0, 92, 0, 71, 0, 64, 0, 73}));
        return 0;
    L33:
        return (r3 + 1) + oO0oO0oOo0oO0oO0Oo(r6, r5, r3);
    L37:
        throw new IllegalArgumentException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9277), new byte[]{-76, 109, -38, 102, 109, 103, -74, -95, -37, 34, 109, -59, -74, -66, 91, 11, 45, -37, 22, -66, -117, 8, 69, -106, 34, -70, 17, 25, 8, -106}) + r5);
    }

    public static void Oo0O0o0oO0o0oOoOo0(String r5, String r6) {
        OoOo0Oo0Oo0o0o0Oo0.o0o0o0oOoO0oOo0OoO().getClass();
        String r0 = OoOo0Oo0Oo0o0o0Oo0.O0O0o0OoOo0oO0oO0o;
        String r52 = Oo0OoOo0OoO0O0Oo0o.oO0O0O0O0oOoO0O0Oo(Oo0OoOo0OoO0O0Oo0o.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10491), new byte[]{33, 25, 33, 22, 33, 13, 33, 14})), Collections.singletonMap(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32360), new byte[]{-62, 13, 97, 78, -80, -14}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r5)));
        StringBuilder r02 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r0);
        r02.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26320, new byte[]{-128, -72, -127, -44, -120, -79, -120, -63, -33, -69}));
        r02.append(r52);
        SpiderDebug.log(r02.toString());
        int r1 = Proxy.getPort();     // Catch: Exception -> L5
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(String.format(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19059), new byte[]{83, 93, 83, 64, 83, 67, 83, 70, 83, 11, 83, 31, 83, 28, 83, 3, 83, 15, 83, 11, 83, 17, 83, 14, 83, 23, 83, 8, 83, 21, 83, 11, 83, 31, 83, 1, 83, 84, 83, 9, 83, 64, 83, 67, 83, 87, 83, 75, 83, 66, 83, 66, 83, 16, 83, 74, 83, 70, 83, 21, 83, 89, 83, 79, 83, 115, 83, 102, 83, 114, 83, 101, 83, 121, 83, 54, 83, 103, 83, 107, 83, 109, 83, 121, 83, 34, 83, 122, 83, 120, 83, 118, 83, 118, 83, 123, 83, 110, 83, 113, 83, 33, 83, 118, 83, 96, 83, 116, 83, 107, 83, 63, 83, 40, 83, 127}), new Object[]{Integer.valueOf(r1), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r52)}), null, null);     // Catch: Exception -> L5
    L7:
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-883), new byte[]{-23, -70, -12, -99, 122, 6, 61, 2, 30, -83, -113, 22, 71, -61, 35, -78, -111, -36, -56, -106, 100, 72, 50, 116, 25, 43, 12, -19, -122, 42, 67, 117, 33, -92, -112, -89, -56, 82, 100, 93, -78, 47, 89, 85, 44, -59, -106, 1, -53, 20, 101, -1, 50, -95, -103, 53, 76, -121, -90, 0, 83, 93, -87, -16})) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7685), new byte[]{14, -66}) + r6);
        return;
    L5:
        e = move-exception;
        SpiderDebug.log(e);
        e.printStackTrace();
        goto L7
    }

    public static JsonArray Oo0Oo0o0O0Oo0O0O0o(String r5, String r6) {
        HashMap r1 = new HashMap();     // Catch: Exception -> L8
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11142);     // Catch: Exception -> L8
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-58, 32, -58, 47, -58, 35, -58, 43}), r5);     // Catch: Exception -> L8
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25159;     // Catch: Exception -> L8
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{-11, 122, -11, 111, -11, 118, -11, 123}), r6);     // Catch: Exception -> L8
        int r52 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17018;     // Catch: Exception -> L8
        String r53 = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.oOoO0O0O0o0oOoOoO0.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r52, new byte[]{-75, 73, -75, 77, -75, 65, -75, 67, -75, 92}), r1);     // Catch: Exception -> L8
        String r62 = OoOo0Oo0Oo0o0o0Oo0.oO0O0O0O0oOoO0O0Oo;     // Catch: Exception -> L8
        if (r62 != null) goto L6;
    L10:
        String r54 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r53, null, null);     // Catch: Exception -> L8
        if (r54 != null) goto L13;
    L19:
        return null;
    L13:
        if (r54.isEmpty() == true) goto L19;
        JsonElement r55 = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(r54);     // Catch: Exception -> L8
        if (r55.isJsonArray() == false) goto L19;
        return r55.getAsJsonArray();
    L6:
        if (r62.isEmpty() == true) goto L10;
        StringBuilder r12 = new StringBuilder();     // Catch: Exception -> L8
        r12.append(r53);     // Catch: Exception -> L8
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5461;     // Catch: Exception -> L8
        r12.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, new byte[]{-90, -59, -90, -112, -90, -107, -90, -118, -90, -121, -90, -34}));     // Catch: Exception -> L8
        r12.append(r62);     // Catch: Exception -> L8
        r53 = r12.toString();     // Catch: Exception -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public static String Oo0OoO0O0o0OoO0O0o(String r9) {
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9003;
        String r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{118, -21, 118, -52, 118, -39, 118, -49, 118, -105, 118, -6, 118, -33, 118, -36, 118, -40, 118, -61});
        String r12 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "嘌嘯嘹嘫嘩嘨嘦噩噼噦噻噪噥嘛嘦嘠嘵嘿嘤嘡噵嘚嘃噶器器噵噪噦噼嘈嘷嘏噖噗噙噅嘜噑噒噀噈嘪嘚嘝嘀嘊嘹嘔嘒嘸嘛嘁噛噂噅噎噖噈噌噝噔嘴嘶噕噍噏嘮嘥器噮噭噬嘨噌噯噮噧噠嘧嘱噓噻噠噺噹噲嘹嘨嘬嘣嘴嘭嘲嘯嘰嘑嘀噰噃噃噅噕噏嘆嘝嘘嘝嘃嘟嘙嘎噴噔噔嘝嘄嘀嘏嘘嘉嘖嘋嘔嘍");
        byte[] r92 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(r9, Collections.singletonMap(r0, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8064), r12))).body().bytes();
        if (r92 != null) goto L5;
    L42:
        int r93 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14614;
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r93, new byte[]{12, -102, 12, -103, 12, -100, 12, -40, 12, -116, 12, -105, 12, -118, 12, -118, 12, -99, 12, -106, 12, -116}));
        return null;
    L5:
        if (r92.length == 0) goto L42;
        if (r92[0] != 100) goto L42;
        int r2 = 1;
    L10:
        if (r2 >= r92.length) goto L40;
        if (r92[r2] == 101) goto L40;
        int r3 = r2;
    L15:
        if (r3 >= r92.length) goto L20;
        if (r92[r3] == 58) goto L21;
        r3 = r3 + 1;
    L21:
        if (r3 < 0) goto L38;
        int r22 = oO0oO0oOo0oO0oO0Oo(r92, r2, r3);
        int r32 = r3 + 1;
        int r23 = r22 + r32;
        if (r23 > r92.length) goto L36;
        int r4 = O0oOoOoO0O0O0O0o0O(r23, r92);
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24013;
        String r52 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{-34, -125, -34, -124, -34, -116, -34, -123});
        if ((r23 - r32) != r52.length()) goto L32;
        int r6 = 0;
    L29:
        if (r6 >= r52.length()) goto L34;
        if (r92[r32 + r6] != r52.charAt(r6)) goto L32;
        r6 = r6 + 1;
        goto L29
    L34:
        String r94 = oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.sha1(Arrays.copyOfRange(r92, r23, r4))).toUpperCase();
        StringBuilder r02 = new StringBuilder();
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{-25, -99, -25, -112, -25, -107, -25, -99, -25, -111, -25, -127, -25, -52, -25, -56, -25, -128, -25, -115, -25, -57, -25, -114, -25, -114, -25, -109, -25, -60, -25, -99, -25, -108, -25, -120, -25, -118, -25, -39}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18095), r02, r94);
    L32:
        r2 = r4;
        goto L10
    L36:
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27289;
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r13, new byte[]{91, -3, 91, -1, 91, -7, 91, -68, 91, -1, 91, -13, 91, -6, 91, -20, 91, -73, 91, -3, 91, -16, 91, -19}));
        return null;
    L38:
        int r95 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19233);
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r95, new byte[]{-20, 72, -20, 75, -20, 78, -20, 10, -20, 78, -20, 67, -20, 73, -20, 94, -20, 10, -20, 65, -20, 79, -20, 83}));
        return null;
    L20:
        r3 = -1;
    L40:
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9913);
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r14, new byte[]{49, 59, -104, -56, -52, 33, -26, 91, -13, 113, -7, -28, -4, -79, 126, 66, -15, 28, 51, 57, -56, -59, 87, -58, 43, -102, 21, -105, -118, -102, -59, 17, -30, -97, 42, 8, -23, -41}));
        return null;
    }

    public static String OoO0O0Oo0o0OoOoO0O(LinkedHashMap r5) {
        if (r5 != null) goto L4;
    L18:
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6410);
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[0]);
    L4:
        if (r5.isEmpty() == true) goto L18;
        StringBuilder r0 = new StringBuilder();
        Iterator r53 = r5.entrySet().iterator();
    L8:
        if (r53.hasNext() == false) goto L17;
        Map.Entry r1 = (Map.Entry) r53.next();
        if (r0.length() <= 0) goto L12;
        r0.append(';');
    L12:
        String r2 = (String) r1.getValue();
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17414);
        if (r2.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{61, 23, 30, -36, -113, 48, 71, -53, -93, -93, 81, -114, -88, -111})) == true) goto L8;
        r0.append((String) r1.getKey());
        r0.append('=');
        r0.append((String) r1.getValue());
        goto L8
    L17:
        return r0.toString();
    }

    public static byte[] OoO0oO0O0oO0O0oO0o(byte[] r2, Key r3, int r4) {
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13549);
        Cipher r02 = Cipher.getInstance(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{11, 75, 11, 74, 11, 88, 11, 54, 11, 92, 11, 90, 11, 91, 11, 54, 11, 73, 11, 82, 11, 90, 11, 74, 11, 40, 11, 73, 11, 120, 11, 125, 11, 125, 11, 112, 11, 119, 11, 126}));
        r02.init(r4, r3);
        return r02.doFinal(r2);
    }

    public static String OoO0oOoO0O0Oo0oO0o(String r1) {
        return oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.md5(r1.getBytes(StandardCharsets.UTF_8))).toLowerCase();
    }

    public static String OoOo0Oo0Oo0o0o0Oo0(String r4) {
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 548;
        if (r4.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{64, 77, -96, 102, 80, 125, 40, 116})) == false) goto L11;
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3036);
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[0]);
    L11:
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11057;     // Catch: Exception -> L9
        String r03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{74, -48, 74, -44, 74, -40, 74, -38, 74, -59});     // Catch: Exception -> L9
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15249);     // Catch: Exception -> L9
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.oOoO0O0O0o0oOoOoO0.o0OoOoOo0O0OoOoOo0(r03, Collections.singletonMap(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-26, 95, -26, 80, -26, 79, -26, 64, -26, 95, -26, 67, -26, 86, -26, 64}), r4)), null, null);
    L9:
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3921;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[0]);
    }

    public static Bitmap o0O0oO0O0oO0O0o0Oo(String r4) {
        Response r42 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0O0Oo0oO0o0o0oOoO(r4);     // Catch: Throwable -> L25 Exception -> L27
    L21:
        e = e;
        InputStream r1 = null;
    L29:
        e.printStackTrace();     // Catch: Throwable -> L15
        if (r1 != null) goto L56;
    L34:
        if (r42 != null) goto L49;
    L36:
        return null;
    L49:
        r42.close();     // Catch: Exception -> L47
        goto L36
    L56:
        r1.close();     // Catch: Exception -> L33
    L15:
        Throwable th = th;
    L37:
        if (r1 != null) goto L62;
    L41:
        if (r42 == null) goto L70;
        r42.close();     // Catch: Exception -> L46
        throw th;
    L71:
        throw th;
    L70:
        throw th;
    L62:
        r1.close();     // Catch: Exception -> L40
    L19:
        th = move-exception;
        r1 = null;
        th = th;
        goto L37
    L5:
        if (r42.isSuccessful() == true) goto L7;
    L58:
        r42.close();     // Catch: Exception -> L48
    L24:
        return null;
    L7:
        if (r42.body() == null) goto L58;
        r1 = r42.body().byteStream();     // Catch: Throwable -> L19 Exception -> L21
        Bitmap r0 = BitmapFactory.decodeStream(r1);     // Catch: Throwable -> L15 Exception -> L17
        if (r1 != null) goto L64;
    L60:
        r42.close();     // Catch: Exception -> L45
    L14:
        return r0;
    L64:
        r1.close();     // Catch: Exception -> L44
    L17:
        e = e;
        goto L29
    L27:
        e = e;
        r42 = null;
        r1 = null;
    L25:
        th = move-exception;
        r1 = null;
        th = th;
        r42 = null;
        goto L37
    }

    public static void o0Oo0o0O0o0o0o0O0o(LinkedHashMap r4, List r5) {
        if (r4 == null) goto L14;
        if (r5 == null) goto L22;
        Iterator r52 = r5.iterator();
    L7:
        if (r52.hasNext() == false) goto L23;
        String r0 = (String) r52.next();
        if (TextUtils.isEmpty(r0) == true) goto L7;
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27216;
        String r02 = r0.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-55, 108}), 2)[0].trim();
        int r2 = r02.indexOf(61);
        if (r2 <= 0) goto L7;
        r4.put(r02.substring(0, r2), r02.substring(r2 + 1));
        goto L7
    L23:
        return;
    L22:
        return;
    }

    public static byte[] o0Oo0oO0o0oO0OoO0o(byte[] r4, String r5) {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6960);
        String r0 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-72, -108, -36, 113, 110, 3, -73, 58, 91, -90, 45, -121, 22, -89, -117, 54, 69, -15, 34, -110, 17, 78, -120, -25, -60, 14, 98, 111, 49, 90, -104, -62, 76, 6, 38, 2, -109, 90, -55, -51, -28, -99, -14, 79, -7, 28, 124, -75, -66, 97, 95, 11});
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3705);
        String r52 = r5.replace(r0, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[0]));
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6793;
        String r03 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{97, 70, -80, -104, -40, 119, -20, 0, 118, 59, -69, 78, 93, -53, 46, -122, 23, 65, 11, -32, -123, -115, -62, -82, -31, 58, 112, -14, -72, 30, -36, 14, -18, 92, 119, 78, 59, -36, 29, -17, 14, -52, 7, 93, -125, -107, 65, -15});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9914;
        String r53 = r52.replace(r03, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[0]));
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5896);
        String r05 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[]{-2, -23, -2, -58, -2, -98});
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25464);
        byte[] r54 = Base64.decode(r53.replaceAll(r05, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[0])), 2);
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6610;
        return OoO0oO0O0oO0O0oO0o(r4, KeyFactory.getInstance(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{-92, 47, -92, 46, -92, 60})).generatePublic(new X509EncodedKeySpec(r54)), 1);
    }

    public static String o0OoO0o0Oo0o0o0OoO(String r1) {
        O0oOo0OoOo0o0o0o0o();     // Catch: Exception -> L4
        return oOo0Oo0oO0Oo0O0Oo0.optString(r1);
    L4:
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10644;
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[0]);
    }

    public static String o0OoO0oO0oOoO0O0oO(String r1, String r2, String r3) {
        byte[] r12 = Base64.decode(r1, 2);
        Charset r0 = StandardCharsets.UTF_8;
        return new String(MyCrypto.aesCbcDecrypt(r12, r2.getBytes(r0), r3.getBytes(r0)), r0);
    }

    public static void o0OoOo0O0o0OoOoOoO(File r0, String r1) {
        oOo0OoO0O0oO0o0oOo(r0, r1.getBytes());
    }

    public static JSONObject o0OoOoOo0O0OoOoOo0(String r1) {
        O0oOo0OoOo0o0o0o0o();     // Catch: Exception -> L4
        return oOo0Oo0oO0Oo0O0Oo0.optJSONObject(r1);
    L5:
        return new JSONObject();
    }

    public static String o0o0o0O0O0OoO0oOo0(File r4) {
        FileInputStream r1 = new FileInputStream(r4);     // Catch: Exception -> L9
        byte[] r42 = new byte[r1.available()];     // Catch: IOException -> L6 Exception -> L9
        r1.read(r42);     // Catch: IOException -> L6 Exception -> L9
        r1.close();     // Catch: IOException -> L6 Exception -> L9
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18789;     // Catch: IOException -> L6 Exception -> L9
        return new String(r42, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-128, 113, -128, 113, -128, 96, -128, 10, -128, 24}));
    L6:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L9
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23267);     // Catch: Exception -> L9
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[0]);
    L9:
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17074;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[0]);
    }

    public static Bitmap o0o0o0OoOo0o0oO0oO(int r8, String r9) {
        EnumMap r5 = new EnumMap(EncodeHintType.class);     // Catch: Exception -> L14
        EncodeHintType r0 = EncodeHintType.CHARACTER_SET;     // Catch: Exception -> L14
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30709);     // Catch: Exception -> L14
        r5.put(r0, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{98, -99, 98, -99, 98, -116, 98, -26, 98, -12}));     // Catch: Exception -> L14
        r5.put(EncodeHintType.MARGIN, 2);     // Catch: Exception -> L14
        BitMatrix r82 = new MultiFormatWriter().encode(r9, BarcodeFormat.QR_CODE, r8, r8, r5);     // Catch: Exception -> L14
        int r3 = r82.getWidth();     // Catch: Exception -> L14
        int r7 = r82.getHeight();     // Catch: Exception -> L14
        int[] r1 = new int[r3 * r7];     // Catch: Exception -> L14
        int r02 = 0;
    L3:
        if (r02 >= r7) goto L12;
        int r22 = r02 * r3;     // Catch: Exception -> L14
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L11;
        int r52 = r22 + r4;     // Catch: Exception -> L14
        if (r82.get(r4, r02) == false) goto L9;
        int r6 = -16777216;
    L10:
        r1[r52] = r6;     // Catch: Exception -> L14
        r4 = r4 + 1;     // Catch: Exception -> L14
        goto L5
    L9:
        r6 = -1;
        goto L10
    L11:
        r02 = r02 + 1;     // Catch: Exception -> L14
        goto L3
    L12:
        Bitmap r03 = Bitmap.createBitmap(r3, r7, Bitmap.Config.ARGB_8888);     // Catch: Exception -> L14
        r03.setPixels(r1, 0, r3, 0, 0, r3, r7);     // Catch: Exception -> L14
        return r03;
    L14:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public static void o0o0o0oOoO0oOo0OoO(File r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isDirectory() == false) goto L15;
        File[] r0 = r3.listFiles();
        if (r0 != null) goto L9;
        List r02 = Collections.EMPTY_LIST;
    L10:
        Iterator r03 = r02.iterator();
    L12:
        if (r03.hasNext() == false) goto L15;
        o0o0o0oOoO0oOo0OoO((File) r03.next());
        goto L12
    L9:
        r02 = Arrays.asList(r0);
    L15:
        if (r3.delete() == false) goto L19;
        StringBuilder r04 = new StringBuilder();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11874;
        r04.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-13, -26, -13, -57, -13, -50, -13, -57, -13, -42, -13, -57, -13, -58, -13, -104}));
        r04.append(r3.getAbsolutePath());
        SpiderDebug.log(r04.toString());
        return;
    }

    public static void o0o0oO0o0O0O0OoOo0(File r3, String r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == false) goto L20;
        return;
    L20:
        Response r42 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0O0Oo0oO0o0o0oOoO(r4);     // Catch: Exception -> L14
        if (r42.isSuccessful() == true) goto L10;
    L16:
        StringBuilder r32 = new StringBuilder();     // Catch: Exception -> L14
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26171);     // Catch: Exception -> L14
        r32.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-109, 11, 73, -33, -92, -89, -46, 35, -23, 85, 116, -24, -70, 109, -109, 45, -31, -18, -18, 120, -42, -127, 45, -24, 22, -55}));     // Catch: Exception -> L14
        r32.append(r42.code());     // Catch: Exception -> L14
        SpiderDebug.log(r32.toString());     // Catch: Exception -> L14
        return;
    L10:
        if (r42.body() == null) goto L16;
        O0O0o0OoOo0oO0oO0o(r42.body().byteStream(), r3);     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        StringBuilder r43 = new StringBuilder();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30920;
        r43.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-15, -32, -15, -35, -15, -47, -15, -17, -15, -60, -15, -41, -15, -123, -65, -82, 126, -40, -82, -89, -81, -99, -15, -97, -15, -123}));
        r43.append(e);
        SpiderDebug.log(r43.toString());
    }

    public static void o0oO0oO0O0oO0O0O0o(String r3, String r4) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30911;
        if (r3.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{5, -11, 5, -24, 5, -21, 5, -18})) == false) goto L17;
        return;
    L17:
        JsonArray r32 = Oo0Oo0o0O0Oo0O0O0o(r3, r4);     // Catch: Exception -> L14
        if (r32 != null) goto L8;
    L12:
        int r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22074;     // Catch: Exception -> L14
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[]{59, 60, 59, 67, 59, 60, 59, 57, 59, 63, 59, 83, 59, 33, 59, 93, 59, 63, 59, 104, 59, 115, 59, 63, 59, 63, 59, 104, 59, 103, 59, 92, 59, 63, 59, 122, 59, 93, 59, 125, 59, 63, 59, 101, 59, 56, 59, 127, 59, 63, 59, 107, 59, 89, 59, 114, 59, 60, 59, 70, 59, 89, 59, 102})));     // Catch: Exception -> L14
        return;
    L8:
        if (r32.isEmpty() == true) goto L12;
        JsonObject r34 = r32.get(0).getAsJsonObject();     // Catch: Exception -> L14
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11861;     // Catch: Exception -> L14
        String r42 = r34.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{-99, -32, -99, -25, -99, -7})).getAsString();     // Catch: Exception -> L14
        int r03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11534;     // Catch: Exception -> L14
        Oo0O0o0oO0o0oOoOo0(r42, r34.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r03, new byte[]{50, -23, 50, -25, 50, -24, 50, -31})).getAsString());     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        e.printStackTrace();
    }

    public static String oO0O0O0O0oOoO0O0Oo(String r3, String... r4) {
        LinkedHashMap r32 = O0oOoO0O0Oo0OoOo0o(r3);
        HashSet r0 = new HashSet(Arrays.asList(r4));
        LinkedHashMap r42 = new LinkedHashMap();
        Iterator r33 = r32.entrySet().iterator();
    L4:
        if (r33.hasNext() == false) goto L9;
        Map.Entry r1 = (Map.Entry) r33.next();
        if (r0.contains(r1.getKey()) == false) goto L4;
        r42.put((String) r1.getKey(), (String) r1.getValue());
        goto L4
    L9:
        return OoO0O0Oo0o0OoOoO0O(r42);
    }

    public static String oO0OoOoO0o0Oo0Oo0o(String r5, List r6, String... r7) {
        if (r6 != null) goto L4;
        return null;
    L4:
        if (r6.isEmpty() == true) goto L33;
        HashSet r0 = new HashSet(Arrays.asList(r7));
        LinkedHashMap r72 = new LinkedHashMap();
        Iterator r62 = r6.iterator();
    L8:
        if (r62.hasNext() == false) goto L18;
        String r1 = (String) r62.next();
        if (TextUtils.isEmpty(r1) == true) goto L8;
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31753;
        String r12 = r1.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{119, 86}), 2)[0].trim();
        int r3 = r12.indexOf(61);
        if (r3 <= 0) goto L8;
        String r2 = r12.substring(0, r3);
        if (r0.contains(r2) == false) goto L8;
        r72.put(r2, r12.substring(r3 + 1));
        goto L8
    L18:
        if (r72.isEmpty() == true) goto L34;
        LinkedHashMap r52 = O0oOoO0O0Oo0OoOo0o(r5);
        r52.putAll(r72);
        return OoO0O0Oo0o0OoOoO0O(r52);
    L34:
        return null;
    L33:
        return null;
    }

    public static File oO0o0O0O0o0o0oOo0o(File r3) {
    L5:
        e = move-exception;
        e.printStackTrace();
        return r3;
    L3:
        if (r3.canWrite() == true) goto L8;
        r3.setWritable(true);     // Catch: Exception -> L5
    L8:
        if (r3.exists() == true) goto L10;
        r3.createNewFile();     // Catch: Exception -> L5
    L10:
        StringBuilder r0 = new StringBuilder();     // Catch: Exception -> L5
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29021);     // Catch: Exception -> L5
        r0.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{46, 65, 46, 74, 46, 79, 46, 77, 46, 70, 46, 2, 46, 21, 46, 21, 46, 21, 46, 2}));     // Catch: Exception -> L5
        r0.append(r3);     // Catch: Exception -> L5
        oOoO0O0O0o0oOoOoO0(r0.toString());     // Catch: Exception -> L5
        return r3;
    }

    public static String oO0o0O0oOoOoO0OoOo(int r7) {
        StringBuilder r0 = new StringBuilder();
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2177, new byte[]{9, 34, 9, 32, 9, 34, 9, 36, 9, 34, 9, 32, 9, 34, 9, 44, 9, 34, 9, 32, 9, 34, 9, 36, 9, 34, 9, 32, 9, 34, 9, 60, 9, 34, 9, 32, 9, 34, 9, 36, 9, 34, 9, 32, 9, 34, 9, 44, 9, 34, 9, 32, 9, 24, 9, 26, 9, 28, 9, 26, 9, 24, 9, 26, 9, 36, 9, 42, 9, 40, 9, 42, 9, 44, 9, 42, 9, 40, 9, 42, 9, 36, 9, 58, 9, 56, 9, 58, 9, 60, 9, 58, 9, 56, 9, 58, 9, 36, 9, 42, 9, 40, 9, 42, 9, 71, 9, 71, 9, 71, 9, 71, 9, 79, 9, 79, 9, 79, 9, 79, 9, 71, 9, 71});
        int r2 = 0;
    L3:
        if (r2 >= r7) goto L6;
        r0.append(r1.charAt((int) Math.floor(Math.random() * r1.length())));
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString();
    }

    public static String oO0o0o0O0O0oOoOo0o(String r0, List r1) {
        LinkedHashMap r02 = O0oOoO0O0Oo0OoOo0o(r0);
        o0Oo0o0O0o0o0o0O0o(r02, r1);
        return OoO0O0Oo0o0OoOoO0O(r02);
    }

    public static String oO0oO0oO0O0Oo0OoO0(String r5, String r6) {
        byte[] r52 = Base64.decode(r5, 2);
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18835;
        String r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{108, -2, 108, -1, 108, -4, 108, -3, 108, -6, 108, -108, 108, -112, 108, -109, 108, -110, 108, -108, 108, -7, 108, -120, 108, -115, 108, -105, 108, -117, 108, -99, 108, -105, 108, -121, 108, -31, 108, -117, 108, -126, 108, -97, 108, -24, 108, -23, 108, -26, 108, -25, 108, -28});
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21814);
        String r62 = r6.replace(r12, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[0]));
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29762);
        String r14 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{97, 76, 48, -99, -104, 117, -52, 1, -26, 59, -13, 78, 121, -53, 60, -122, 30, 65, 15, 96, -121, -54, -61, -123, 97, -80, 48, -78, 24, 45, -116, 121, -58, 62, 99, 68, -79, -62, 88, -102, -84, 76, 86, 29, -85, 53, -43, -95, 106, -21});
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11630);
        String r63 = r62.replace(r14, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[0]));
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15760);
        String r15 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-60, 69, -60, 69, -60, 69, -60, 69, -60, 69, -60, 42, -60, 45, -60, 47, -60, 33, -60, 38, -60, 72, -60, 58, -60, 59, -60, 41, -60, 72, -60, 56, -60, 58, -60, 33, -60, 62, -60, 41, -60, 60, -60, 45, -60, 72, -60, 35, -60, 45, -60, 49, -60, 69, -60, 69, -60, 69, -60, 69, -60, 69});
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2333;
        String r64 = r63.replace(r15, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[0]));
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9472);
        String r16 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r33, new byte[]{39, 72, 39, 73, 39, 74, 39, 75, 39, 76, 39, 37, 39, 45, 39, 38, 39, 77, 39, 62, 39, 60, 39, 47, 39, 73, 39, 56, 39, 57, 39, 35, 39, 35, 39, 53, 39, 35, 39, 51, 39, 81, 39, 59, 39, 54, 39, 43, 39, 80, 39, 81, 39, 82, 39, 83, 39, 84});
        int r34 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9671);
        String r65 = r64.replace(r16, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[0]));
        int r17 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20997);
        String r18 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r17, new byte[]{55, 57, -101, -63});
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21228;
        byte[] r66 = Base64.decode(r65.replaceAll(r18, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r35, new byte[0])), 2);
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26957;
        return new String(OoO0oO0O0oO0O0oO0o(r52, KeyFactory.getInstance(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-16, 30, -16, 30, -16, 15})).generatePrivate(new PKCS8EncodedKeySpec(r66)), 2), StandardCharsets.UTF_8);
    }

    public static int oO0oO0oOo0oO0oO0Oo(byte[] r4, int r5, int r6) {
        int r1 = 0;
    L3:
        if (r5 >= r6) goto L11;
        byte r2 = r4[r5];
        if (r2 < 48) goto L9;
        if (r2 > 57) goto L9;
        r1 = (r1 * 10) + (r2 - 48);
        r5 = r5 + 1;
    L9:
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10356, new byte[]{-123, 69, -62, -14, -31, 45, 112, -124, 56, 33, 28, 93, -114, 102, -57, 99, -29, -21, 113, -91, 56, -63, 28, 28, -114, 93, 71, 114, 35, -23, 17, -77, 8, -117}));
        return 0;
    L11:
        return r1;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String r1, String r2, String r3) {
        Charset r0 = StandardCharsets.UTF_8;
        return oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(MyCrypto.aesCbcEncrypt(r1.getBytes(r0), r2.getBytes(r0), r3.getBytes(r0)));
    }

    public static void oOo0OoO0O0oO0o0oOo(File r1, byte[] r2) {
        FileOutputStream r0 = new FileOutputStream(oO0o0O0O0o0o0oOo0o(r1));     // Catch: Exception -> L4
        r0.write(r2);     // Catch: Exception -> L4
        r0.flush();     // Catch: Exception -> L4
        r0.close();     // Catch: Exception -> L4
        return;
    }

    public static String oOo0oO0oOo0Oo0o0oO(String r1) {
        return oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.sha256(r1.getBytes(StandardCharsets.UTF_8))).toLowerCase();
    }

    public static void oOoO0O0O0o0oOoOoO0(String r4) {
        int r0 = Runtime.getRuntime().exec(r4).waitFor();     // Catch: Exception -> L6
        if (r0 == 0) goto L11;
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L6
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10646);     // Catch: Exception -> L6
        r1.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{27, -123, -115, -125, -58, -112, -29, 22, 113, -47, 56, -2, 28, 12, 14, 88, -121, 118, 67, -32, -95, -89, -48, -115, 104, 21, 52, 24, 26, 122, 13, 111, 6, -18, 3, 47, -127, -60, 64, -76, 32, 68, 16, 20, 8, 121, -124, 98, -62, 98, -31, 102, -16, -68}));     // Catch: Exception -> L6
        r1.append(r0);     // Catch: Exception -> L6
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19781);     // Catch: Exception -> L6
        r1.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{-8, -10, -4, 77, 126, 85, 63, 116, 31, -32, -113, -85, -57, -126, 99, -97, 49, -100, 24, -63}));     // Catch: Exception -> L6
        r1.append(r4);     // Catch: Exception -> L6
        SpiderDebug.log(r1.toString());     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        SpiderDebug.log(e);
    }
}
