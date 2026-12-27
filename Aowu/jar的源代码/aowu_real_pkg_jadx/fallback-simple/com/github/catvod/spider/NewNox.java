package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class NewNox extends Spider {
    public static int oO0OoOoO0o0Oo0Oo0o = 1212153976;
    public String O0O0o0OoOo0oO0oO0o;
    public String O0OoO0OoOoOo0oO0oO;
    public String O0o0oOoOo0oOoO0o0O;
    public long O0oOo0OoOo0o0o0o0o;
    public String O0oOoOoO0O0O0O0o0O;
    public boolean OoO0oOoO0O0Oo0oO0o;
    public long o0O0oO0O0oO0O0o0Oo;
    public JSONObject o0Oo0o0O0o0o0o0O0o;
    public String o0OoO0o0Oo0o0o0OoO;
    public long o0OoOoOo0O0OoOoOo0;
    public String o0o0o0OoOo0o0oO0oO;
    public String o0o0o0oOoO0oOo0OoO;
    public String o0o0oO0o0O0O0OoOo0;
    public String oO0O0O0O0oOoO0O0Oo;
    public final HashMap oO0o0O0O0o0o0oOo0o;
    public JSONObject oO0o0o0O0O0oOoOo0o;
    public String oOoO0O0O0o0oOoOoO0;

    public NewNox() {
        this.oO0o0O0O0o0o0oOo0o = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9116);
        this.o0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[0]);
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26783;
        this.oOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[0]);
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4057;
        this.oO0O0O0O0oOoO0O0Oo = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[0]);
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6537;
        this.o0OoO0o0Oo0o0o0OoO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r24, new byte[0]);
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20308);
        this.o0o0o0OoOo0o0oO0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r25, new byte[0]);
        this.o0O0oO0O0oO0O0o0Oo = 0;
        this.o0OoOoOo0O0OoOoOo0 = 0;
        this.O0oOo0OoOo0o0o0o0o = 0;
        this.OoO0oOoO0O0Oo0oO0o = false;
    }

    public static JSONArray O0OoO0OoOoOo0oO0oO(int r22) {
        Random r0 = new Random();
        int r2 = r0.nextInt(21) + 40;
        int r3 = (int) (r2 * 0.9d);
        int r23 = r2 - r3;
        JSONArray r4 = new JSONArray();
        long r5 = System.currentTimeMillis();
        double r7 = r22;
        double r9 = ((r0.nextDouble() * 2.5d) + 2.5d) + r7;
        int r11 = 0;
    L4:
        if (r11 >= r3) goto L6;
        int r19 = r23;
        double r1 = (1.0d - Math.pow(1.0d - (r11 / (r3 - 1)), 2.0d)) * r9;
        double r13 = (r0.nextDouble() * 0.2d) - 0.1d;
        JSONObject r15 = new JSONObject();
        r15.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13812), new byte[]{115, -127}), Math.max(0.0d, r1 + r13));
        r15.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25799), new byte[]{21, -88}), r5);
        r4.put(r15);
        r5 = r5 + (r0.nextInt(16) + 10);
        r11 = r11 + 1;
        r3 = r3;
        r23 = r19;
        goto L4
    L6:
        int r192 = r23;
        long r52 = r5 + (r0.nextInt(51) + 30);
        int r12 = 1;
        int r32 = 1;
    L7:
        if (r32 > r192) goto L25;
        double r112 = r9 - ((r9 - r7) * (r32 / r192));
        double r132 = (r0.nextDouble() * 0.1d) - 0.05d;
        if (r32 == r192) goto L11;
        double r113 = r112 + r132;
    L24:
        JSONObject r133 = new JSONObject();
        r133.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5372, new byte[]{-11, 49}), r113);
        r133.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4208), new byte[]{125, 102}), r52);
        r4.put(r133);
        r52 = r52 + (r0.nextInt(21) + 20);
        r32 = r32 + 1;
        oO0OoOoO0o0Oo0Oo0o = 22;
        r12 = 1;
        goto L7
    L11:
        if ((((oO0OoOoO0o0Oo0Oo0o + r12) % 2) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L22;
        int r114 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1390831288;
        if (r114 != (-1886269547)) goto L15;
        int r115 = oO0OoOoO0o0Oo0Oo0o + 64;
    L18:
        oO0OoOoO0o0Oo0Oo0o = r115 & (-2);
        goto L22
    L15:
        if (r114 == 1196781802) goto L20;
        if (r114 == 1390831288) goto L19;
        r115 = oO0OoOoO0o0Oo0Oo0o + 112;
        goto L18
    L19:
        r115 = oO0OoOoO0o0Oo0Oo0o + 116;
        goto L18
    L20:
        r115 = oO0OoOoO0o0Oo0Oo0o + 78;
    L22:
        r113 = r7;
        goto L24
    L25:
        return r4;
    }

    public static int o0o0o0oOoO0oOo0OoO(String r3) {
        String r32 = r3.toUpperCase();
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28264;
        if (r32.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-70, 91, 93, 124})) == false) goto L6;
        return 1;
    L6:
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3039;
        if (r32.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{63, -29, -97, -93})) == false) goto L10;
        return 2;
    L10:
        return 3;
    }

    public static long oOoO0O0O0o0oOoOoO0(String r5) {
        if (r5 != null) goto L4;
        return 0;
    L4:
        if (r5.isEmpty() == false) goto L15;
        return 0;
    L15:
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16386;     // Catch: Exception -> L14
        String r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{93, 74});     // Catch: Exception -> L14
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21618);     // Catch: Exception -> L14
        String r52 = r5.replace(r1, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{75, 42}));     // Catch: Exception -> L14
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15473;     // Catch: Exception -> L14
        String r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r23, new byte[]{-35, -128});     // Catch: Exception -> L14
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8970;     // Catch: Exception -> L14
        String r53 = r52.replace(r12, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[0]));     // Catch: Exception -> L14
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13922;     // Catch: Exception -> L14
        if (r53.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-21, -68})) == false) goto L10;
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30329);     // Catch: Exception -> L14
        r53 = r53.substring(0, r53.indexOf(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r13, new byte[]{123, 105})));     // Catch: Exception -> L14
    L10:
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8547;     // Catch: Exception -> L14
        return new SimpleDateFormat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{-28, -117, -28, -118, -28, -119, -28, -120, -28, -37, -28, -70, -28, -71, -28, -40, -28, -98, -28, -97, -28, -40, -28, -79, -28, -74, -28, -59, -28, -111, -28, -112, -28, -40, -28, -112, -28, -109}), Locale.US).parse(r53).getTime() / 1000;
    L18:
        return 0;
    }

    public final JSONObject O0O0o0OoOo0oO0oO0o() {
        JSONObject r0 = this.o0Oo0o0O0o0o0o0O0o;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r02 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(this.O0OoO0OoOoOo0oO0oO + this.O0O0o0OoOo0oO0oO0o);
        String r1 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(r02);
        if (r1 != null) goto L8;
    L12:
        JSONObject r12 = new JSONObject();
        SecureRandom r2 = new SecureRandom();
        String r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19449, new byte[]{-70, -36, -70, -34, -70, -36, -70, -38, -70, -36, -70, -34, -70, -36, -70, -46, -70, -36, -70, -34, -70, -36, -70, -38, -70, -36, -70, -34, -70, -36, -70, -62, -70, -36, -70, -34, -70, -36, -70, -38, -70, -36, -70, -34, -70, -36, -70, -46, -70, -36, -70, -34, -70, -105, -70, -105, -70, -109, -70, -109, -70, -105, -70, -105, -70, -85, -70, -85, -70, -89, -70, -89});
        String r4 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16128, new byte[]{122, -21, -67, 39, 94, -63, -81, 53, -41, -51, 107, -78, -75, -115, 90, -99, -83, 19, 86, -41, 43, 53, 21, -61, 10, -70, 5, 5, -126, -38, -63, 42, -32, -36, 112, 36, -72, 88, -36, 97, 110, 127, -73, 115, 91, -11, 45, -71, -106, -103, -53, 10, -27, -7, 114, -98, 57, 45, -100, -13, -50, 30, 103, 107, 51, -47, -103, -125, 76, -84, -90, 56, -45, 114, -23, -48, 116, -125, 58, 41, -99, 124, 78, -55, 39, 29, 19, -12, 9, -128, -124, -67, -62, 33, 97, 108, 48, -54, -104, 22, 76, 126, -90, 73, -45, 57, 105, -75, -76, -16, 90, 82, 45, 4, -106, -83, -53, 122, 101, -111, 50, -21, -103, 80});
        int r6 = r2.nextInt(5) + 6;
        StringBuilder r7 = new StringBuilder();
        r7.append((char) (r2.nextInt(26) + 97));
        int r9 = 1;
    L13:
        if (r9 >= r6) goto L15;
        r7.append(r3.charAt(r2.nextInt(36)));
        r9 = r9 + 1;
        goto L13
    L15:
        int r32 = r2.nextInt(5) + 6;
        StringBuilder r5 = new StringBuilder();
        int r92 = 0;
    L16:
        if (r92 >= r32) goto L26;
        r5.append(r4.charAt(r2.nextInt(62)));
        r92 = r92 + 1;
        int r11 = oO0OoOoO0o0Oo0Oo0o;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r11, 82, 7, 1, r11) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L16;
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1332818241);
        if (r10 == (-1884286492)) goto L25;
        if (r10 == (-1332818241)) goto L24;
        int r102 = oO0OoOoO0o0Oo0Oo0o + 76;
    L23:
        oO0OoOoO0o0Oo0Oo0o = r102 & (-2);
        goto L16
    L24:
        r102 = oO0OoOoO0o0Oo0Oo0o + 248;
        goto L23
    L25:
        r102 = ((oO0OoOoO0o0Oo0Oo0o + 140) & (-2)) + 70;
        goto L23
    L26:
        String[] r22 = {r7.toString(), r5.toString()};
        r12.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3059, new byte[]{-109, -78}), r22[0]);
        r12.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16383, new byte[]{-40, 108}), r22[1]);
        this.OoO0oOoO0O0Oo0oO0o = true;
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(r02, r12.toString());
        return r12;
    L8:
        if (r1.isEmpty() == true) goto L12;
        return new JSONObject(r1);
    }

    public final JSONObject O0o0oOoOo0oOoO0o0O(String r8, String r9, String r10) {
    L10:
        e = move-exception;
        e.printStackTrace();
    L21:
        return oOo0Oo0oO0Oo0O0Oo0(r8, r9, r10);
    L3:
        if (this.o0O0oO0O0oO0O0o0Oo == 0) goto L21;
        if (this.o0OoOoOo0O0OoOoOo0 == 0) goto L21;
        long r0 = System.currentTimeMillis() / 1000;     // Catch: Exception -> L10
        if ((this.o0O0oO0O0oO0O0o0Oo - r0) >= 10) goto L13;
        O0oOoOoO0O0O0O0o0O();     // Catch: Exception -> L10
    L13:
        if ((this.o0OoOoOo0O0OoOoOo0 - r0) >= 10) goto L16;
        oO0O0O0O0oOoO0O0Oo();     // Catch: Exception -> L10
    L16:
        if (r0 <= this.O0oOo0OoOo0o0o0o0o) goto L21;
        oO0o0O0O0o0o0oOo0o();     // Catch: Exception -> L10
        goto L21
    }

    public final void O0oOoOoO0O0O0O0o0O() {
        byte[] r1 = {61, 67};
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1786263177;
        if (r2 != (-1605012050)) goto L5;
        int r22 = ((oO0OoOoO0o0Oo0Oo0o + 20) & (-2)) + 226;
    L8:
        oO0OoOoO0o0Oo0Oo0o = r22 & (-2);
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27684;
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1702092937);
        if (r3 != (-1702092937)) goto L15;
        int r32 = oO0OoOoO0o0Oo0Oo0o + 132;
    L19:
        oO0OoOoO0o0Oo0Oo0o = r32 & (-2);
        String r12 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, r1);
        byte[] r0 = {4, 61};
        int r24 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2064862524;
        if (r24 != (-2068718401)) goto L26;
        int r25 = oO0OoOoO0o0Oo0Oo0o + 8;
    L29:
        oO0OoOoO0o0Oo0Oo0o = r25 & (-2);
        String r02 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31396), r0);
        int r26 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1773465137;
        if (r26 == (-511150380)) goto L39;
        if (r26 == 1773465137) goto L38;
        int r27 = oO0OoOoO0o0Oo0Oo0o + 142;
    L37:
        oO0OoOoO0o0Oo0Oo0o = r27 & (-2);
        String[] r03 = r12.split(r02);
        JSONObject r13 = new JSONObject();
        int r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22907;
        r13.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[]{-74, 49, -74, 52, -74, 33, -74, 52}), r03[0]);
        StringBuilder r04 = new StringBuilder();
        r04.append(this.O0OoO0OoOoOo0oO0oO);
        new JSONObject(O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{-114, -105, -114, -40, -114, -54, -114, -46, -114, -109, -114, -50, -114, -57, -114, -47, -114, -45, -114, -98, -114, -62, -114, -63, -114, -47, -114, -45, -114, -45, -114, -59, -114, -51, -114, -57, -114, -55, -114, -50, -114, -33}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8490), r04), r13.toString(), this.oO0o0O0O0o0o0oOo0o).o0OoO0oO0oOoO0O0oO());
        JSONObject r05 = new JSONObject();
        int r28 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4543;
        this.o0O0oO0O0oO0O0o0Oo = r05.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r28, new byte[]{-46, -98, -23, 5, 116, -50, -70, 54, -35, 93, 110, -14, 55, 56, 27, -6, -115, -77, 70, -99}));
        int r29 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10040;
        this.oOoO0O0O0o0oOoOoO0 = r05.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r29, new byte[]{84, -60, 84, -63, 84, -44, 84, -7, 84, -54, 84, -59, 84, -38}));
        int r210 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20320;
        this.oO0O0O0O0oOoO0O0Oo = r05.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r210, new byte[]{-106, 10, -106, 15, -106, 3, -106, 1, -106, 61, -106, 9, -106, 7, -106, 27}));
        return;
    L38:
        r27 = oO0OoOoO0o0Oo0Oo0o + 148;
        goto L37
    L39:
        r27 = ((oO0OoOoO0o0Oo0Oo0o + 214) & (-2)) + 218;
        goto L37
    L26:
        if (r24 == (-61249404)) goto L31;
        if (r24 == 2064862524) goto L30;
        r25 = oO0OoOoO0o0Oo0Oo0o + 184;
        goto L29
    L30:
        r25 = oO0OoOoO0o0Oo0Oo0o + 126;
        goto L29
    L31:
        r25 = ((oO0OoOoO0o0Oo0Oo0o + 186) & (-2)) + 208;
        goto L29
    L15:
        if (r3 != 360500003) goto L17;
        r32 = ((oO0OoOoO0o0Oo0Oo0o + 166) & (-2)) + 34;
        goto L19
    L17:
        if (r3 == 671397894) goto L20;
        r32 = oO0OoOoO0o0Oo0Oo0o;
        goto L19
    L20:
        r32 = oO0OoOoO0o0Oo0Oo0o + 138;
        goto L19
    L5:
        if (r2 == 932486798) goto L10;
        if (r2 == 1786263177) goto L9;
        r22 = oO0OoOoO0o0Oo0Oo0o + 158;
        goto L8
    L9:
        r22 = oO0OoOoO0o0Oo0Oo0o + 6;
        goto L8
    L10:
        r22 = ((oO0OoOoO0o0Oo0Oo0o + 80) & (-2)) + 102;
        goto L8
    }

    public String action(String r2) {
        o0OoO0oO0oOoO0O0oO();     // Catch: Exception -> L5
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16287;     // Catch: Exception -> L5
        O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{7, -43, 96, 125, 102, 112, -57, 79, -73, -111, 71, 1, -119, -42, 68, -69, 34, 21}));     // Catch: Exception -> L5
    L3:
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14348);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[0]);
    }

    public String categoryContent(String r9, String r10, boolean r11, HashMap<String, String> r12) {
        StringBuilder r0 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-114, -114, -114, -63, -114, -45, -114, -53, -114, -118, -114, -57, -114, -58, -114, -46, -114, -52, -114, -49, -114, -60, -114, -40, -114, -44, -114, -109, -114, -37, -114, -41, -114, -63, -114, -43, -114, -114}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7496, r0, r9);
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{14, -102, 14, -52, 14, -35, 14, -37, 14, -39, 14, -127}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30672), r0, r10);
        StringBuilder r112 = new StringBuilder(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-113, 7, 71, -4, 35, -95, -111, -119, 72, -101, -92, 13, -46, 1, -23, 44, 116, -65}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32469, r0));
        Iterator<String> r02 = r12.keySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L16;
        String r1 = r02.next();
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{35, -53}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14337, r112, r1);
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27573);
        r112.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{-2, -115}));
        r112.append(r12.get(r1));
        if (((oO0OoOoO0o0Oo0Oo0o + 1) % 2) != 0) goto L4;
        switch((63728304 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1109168157: goto L15;
            case -247108313: goto L14;
            case 26192003: goto L13;
            case 63728304: goto L12;
            case 2022369660: goto L11;
            default: goto L9;
        };
    L9:
        int r13 = oO0OoOoO0o0Oo0Oo0o + 152;
    L10:
        oO0OoOoO0o0Oo0Oo0o = r13 & (-2);
        goto L4
    L11:
        r13 = oO0OoOoO0o0Oo0Oo0o + 64;
        goto L10
    L12:
        r13 = oO0OoOoO0o0Oo0Oo0o + 192;
        goto L10
    L13:
        r13 = ((oO0OoOoO0o0Oo0Oo0o + 134) & (-2)) + 132;
        goto L10
    L14:
        r13 = oO0OoOoO0o0Oo0Oo0o + 228;
        goto L10
    L15:
        r13 = ((oO0OoOoO0o0Oo0Oo0o + 64) & (-2)) + 60;
        goto L10
    L16:
        String r113 = r112.toString();
        int r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11005;
        String r122 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, new byte[]{-55, 115, -55, 113, -55, 96});
        int r14 = 0;
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17954);
        JSONObject r114 = O0o0oOoOo0oOoO0o0O(r113, r122, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[0]));
        int r05 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22166;
        JSONObject r115 = r114.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r05, new byte[]{121, -116, 121, -120, 121, -98, 121, -118}));
        int r123 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17007);
        JSONArray r116 = r115.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r123, new byte[]{-43, 44, 106, -55, -75, 35, 90, -36}));
        ArrayList r124 = new ArrayList();
    L18:
        if (r14 >= r116.length()) goto L21;
        JSONObject r06 = r116.getJSONObject(r14);
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20219;
        String r32 = r06.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-69, -61, -69, -37, -69, -45, -69, -23, -69, -40, -69, -44}));
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8037);
        String r42 = r06.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{113, -18, -72, -93, 92, 2, 46, 108, 23, 119, 11, -19, 5, -85, -126, -122}));
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-136);
        String r53 = r06.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{-23, 115, -23, 119, -23, 123, -23, 125, -23, 127, -23, 69, -23, 111, -23, 104, -23, 118}));
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24527);
        r124.add(new oO0O0O0O0oOoO0O0Oo(r32, r42, r53, r06.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r7, new byte[]{62, -44, 62, -52, 62, -60, 62, -2, 62, -44, 62, -62, 62, -55, 62, -60, 62, -40, 62, -64, 62, -37}))));
        r14 = r14 + 1;
        goto L18
    L21:
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(r10, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(r124), 9999, 20, 999999);
    }

    public String detailContent(List<String> r17) {
        StringBuilder r1 = new StringBuilder();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21995;
        r1.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-102, -13, -102, -67, -102, -84, -102, -75, -102, -13, -102, -86, -102, -75, -102, -72, -102, -71, -102, -77, -102, -81, -102, -13}));
        r1.append(r17.get(0));
        String r12 = r1.toString();
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21701;
        String r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-35, -8, -35, -5, -35, -23});
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8368);
        JSONObject r13 = O0o0oOoOo0oOoO0o0O(r12, r5, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[0]));
        int r52 = 8;
        int r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29027);
        JSONObject r14 = r13.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r72, new byte[]{82, 120, 82, 125, 82, 104, 82, 125}));
        oO0O0O0O0oOoO0O0Oo r62 = new oO0O0O0O0oOoO0O0Oo();
        int r73 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16558);
        r62.oO0O0O0O0oOoO0O0Oo(r14.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r73, new byte[]{-25, -119, -25, -111, -25, -103, -25, -93, -25, -104, -25, -106, -25, -104, -25, -117, -25, -124})));
        int r74 = 16;
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6585;
        r62.o0o0o0O0O0OoO0oOo0(r14.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r10, new byte[]{114, 96, 114, 121, 114, 114, 114, 73, 114, 111, 114, 115, 114, 119, 114, 100})));
        int r102 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4996);
        r62.o0o0o0OoOo0o0oO0oO(r14.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r102, new byte[]{-24, 1, -24, 25, -24, 17, -24, 43, -24, 18, -24, 0, -24, 20, -24, 17})));
        int r103 = 22;
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3581);
        r62.oO0oO0oOo0oO0oO0Oo(r14.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r9, new byte[]{8, 66, 8, 90, 8, 82, 8, 104, 8, 66, 8, 84, 8, 95, 8, 82, 8, 78, 8, 86, 8, 77})));
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21708);
        r62.o0OoO0o0Oo0o0o0OoO(r14.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r11, new byte[]{63, -57, 63, -33, 63, -41, 63, -19, 63, -44, 63, -41, 63, -61, 63, -39, 63, -53})));
        int r112 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10125);
        r62.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r112, new byte[]{-115, -88, -116, 3}));
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14695;
        r62.o0O0oO0O0oO0O0o0Oo(r14.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r92, new byte[]{-98, -55, 79, 48, -89, -53, 83, -120, 41, -119, -108, -103, -54, 15, 101, 79, 50, -4})));
        int r8 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18673;
        JSONArray r15 = r14.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r8, new byte[]{48, 117, 24, 110, 12, 96, -122, 121, 67, 95, 33, -13, 16, -81, 8, 21, -124, 66, -62, 123, -31, 105, 112, -11}));
        ArrayList r3 = new ArrayList();
        ArrayList r82 = new ArrayList();
        ArrayList r93 = new ArrayList();
        int r113 = 0;
    L4:
        if (r113 >= r15.length()) goto L18;
        r93.add(Integer.valueOf(r113));
        r113 = r113 + 1;
        if ((((oO0OoOoO0o0Oo0Oo0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L4;
        int r122 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 422662593;
        if (r122 != 422662593) goto L10;
        int r123 = oO0OoOoO0o0Oo0Oo0o + 22;
    L14:
        oO0OoOoO0o0Oo0Oo0o = r123 & (-2);
        goto L4
    L10:
        if (r122 != 1909810438) goto L12;
        r123 = ((oO0OoOoO0o0Oo0Oo0o + 122) & (-2)) + 146;
        goto L14
    L12:
        if (r122 == 1921596776) goto L15;
        r123 = oO0OoOoO0o0Oo0Oo0o + 178;
        goto L14
    L15:
        r123 = oO0OoOoO0o0Oo0Oo0o + 60;
        goto L14
    L18:
        Collections.sort(r93, new oO0o0O0O0o0o0oOo0o(this, r15, 3));
        int r114 = r93.size();
        int r124 = 0;
    L19:
        if (r124 >= r114) goto L25;
        Object r132 = r93.get(r124);
        r124 = r124 + 1;
        JSONObject r133 = r15.getJSONObject(((Integer) r132).intValue());
        byte[] r142 = new byte[r103];
        r142 = {x0324: FILL_ARRAY_DATA  (LINE:805), data: [-121, 72, -121, 85, -121, 76, -121, 74, -121, 92, -121, 91, -121, 98, -121, 82, -121, 82, -121, 95, -121, 84} // fill-array;
        r3.add(r133.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17504, r142)));
        byte[] r152 = new byte[r103];
        r152 = {x0334: FILL_ARRAY_DATA  (LINE:821), data: [32, -16, -112, 46, -56, 85, -28, 98, 114, 107, -71, 97, -36, -35, 110, 34, -73, 79, -37, -12, 109, -83} // fill-array;
        String r143 = r133.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17895, r152));
        byte[] r22 = new byte[r74];
        r22 = {x0344: FILL_ARRAY_DATA  (LINE:837), data: [75, -56, 75, -35, 75, -60, 75, -34, 75, -62, 75, -55, 75, -56, 75, -34} // fill-array;
        JSONArray r23 = r133.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23172, r22));
        ArrayList r134 = new ArrayList();
        int r153 = 0;
    L22:
        if (r153 >= r23.length()) goto L24;
        JSONObject r75 = r23.getJSONObject(r153);
        StringBuilder r104 = new StringBuilder();
        byte[] r4 = new byte[r52];
        r4 = {x0350: FILL_ARRAY_DATA  (LINE:849), data: [-110, 16, -110, 30, -110, 17, -110, 24} // fill-array;
        r104.append(r75.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15830, r4)));
        int r53 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14859;
        r104.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r53, new byte[]{-13, 46}));
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19807);
        r104.append(r75.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{22, 45, 22, 42, 22, 52})));
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13563;
        r104.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r43, new byte[]{-124, 60, -62, 126, -31, 95}));
        r104.append(r143);
        r134.add(r104.toString());
        r153 = r153 + 1;
        r52 = 8;
        goto L22
    L24:
        int r24 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10881);
        r82.add(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r24, new byte[]{-51, 106}), r134));
        r52 = 8;
        r74 = 16;
        r103 = 22;
        goto L19
    L25:
        int r16 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7690);
        r62.oO0OoOoO0o0Oo0Oo0o(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r16, new byte[]{-21, -115, -21, -115, -21, -115}), r3));
        int r18 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-595);
        r62.O0oOoO0O0Oo0OoOo0o(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r18, new byte[]{65, -18, 65, -18, 65, -18}), r82));
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r62);
    }

    public String homeContent(boolean r20) {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13276;
        String r0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-110, 8, -110, 70, -110, 87, -110, 78, -110, 8, -110, 68, -110, 70, -110, 83, -110, 66, -110, 64, -110, 72, -110, 85, -110, 78, -110, 66, -110, 84});
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29783);
        String r12 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{63, 101, 63, 103, 63, 118});
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5705;
        JSONObject r02 = O0o0oOoOo0oOoO0o0O(r0, r12, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[0]));
        int r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15832;
        JSONArray r03 = r02.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{-93, -128, 81, -109, -88, -115, -44, 29}));
        ArrayList r14 = new ArrayList();
        LinkedHashMap r3 = new LinkedHashMap();
        int r5 = 0;
    L4:
        if (r5 >= r03.length()) goto L56;
        JSONObject r6 = r03.getJSONObject(r5);
        int r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26240;
        String r8 = r6.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r9, new byte[]{127, -91, 127, -88, 127, -95, 127, -76, 127, -114, 127, -72, 127, -75}));
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25747);
        String r10 = r6.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r11, new byte[]{-70, 108, -35, 117, 110, -10, -73, 38, -37, -2, 109, -66, 54, -119, 27, 25, 13, -33}));
        int r122 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3430;
        if (r10.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r122, new byte[]{79, -21, 73, 1})) == false) goto L8;
    L7:
        JSONArray r18 = r03;
    L44:
        r5 = r5 + 1;
        oO0OoOoO0o0Oo0Oo0o = 110;
        if ((67 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L54;
        switch((2082400504 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -202372764: goto L53;
            case 357200641: goto L52;
            case 486772394: goto L51;
            case 2082400504: goto L50;
            default: goto L48;
        };
    L48:
        int r04 = oO0OoOoO0o0Oo0Oo0o + 62;
    L49:
        oO0OoOoO0o0Oo0Oo0o = r04 & (-2);
        goto L54
    L50:
        r04 = oO0OoOoO0o0Oo0Oo0o + 18;
        goto L49
    L51:
        r04 = ((oO0OoOoO0o0Oo0Oo0o + 84) & (-2)) + 74;
        goto L49
    L52:
        r04 = ((oO0OoOoO0o0Oo0Oo0o + 168) & (-2)) + 194;
        goto L49
    L53:
        r04 = oO0OoOoO0o0Oo0Oo0o + 102;
    L54:
        r03 = r18;
        goto L4
    L8:
        r14.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r8, r10, null));
        int r112 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6807;
        if (r6.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r112, new byte[]{45, 88, 45, 87, 45, 82, 45, 74, 45, 91, 45, 76, 45, 77})) == false) goto L7;
        ArrayList r102 = new ArrayList();
        int r113 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3923;
        JSONObject r62 = r6.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r113, new byte[]{-80, -73, -80, -72, -80, -67, -80, -91, -80, -76, -80, -93, -80, -94}));
        Iterator<String> r7 = r62.keys();
    L12:
        if (r7.hasNext() == false) goto L43;
        String r114 = r7.next();
        JSONArray r123 = r62.optJSONArray(r114);
        if (r123.length() < 2) goto L12;
        ArrayList r132 = new ArrayList();
        int r15 = 0;
    L18:
        if (r15 >= r123.length()) goto L32;
        String r22 = r123.optString(r15);
        r132.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r22, r22));
        r15 = r15 + 1;
        int r142 = oO0OoOoO0o0Oo0Oo0o;
        JSONArray r182 = r03;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r142, 54, 7, 1, r142) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L31;
        int r05 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 495350038;
        if (r05 == 9840253) goto L30;
        if (r05 != 495350038) goto L25;
        int r06 = oO0OoOoO0o0Oo0Oo0o + 12;
    L27:
        oO0OoOoO0o0Oo0Oo0o = r06 & (-2);
        goto L31
    L25:
        if (r05 == 514211150) goto L28;
        r06 = oO0OoOoO0o0Oo0Oo0o + 236;
        goto L27
    L28:
        r06 = ((oO0OoOoO0o0Oo0Oo0o + 98) & (-2)) + 112;
        goto L27
    L30:
        r06 = oO0OoOoO0o0Oo0Oo0o + 184;
    L31:
        r03 = r182;
        goto L18
    L32:
        JSONArray r183 = r03;
        O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(r114, r114, r132, r102);
        if (((oO0OoOoO0o0Oo0Oo0o + 1) % 2) == 0) goto L35;
    L38:
        r03 = r183;
        goto L12
    L35:
        switch((1752048799 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1811008543: goto L42;
            case -1317191752: goto L41;
            case 1158808707: goto L40;
            case 1752048799: goto L39;
            default: goto L36;
        };
    L36:
        int r07 = oO0OoOoO0o0Oo0Oo0o + 72;
    L37:
        oO0OoOoO0o0Oo0Oo0o = r07 & (-2);
        goto L38
    L39:
        r07 = oO0OoOoO0o0Oo0Oo0o + 2;
        goto L37
    L40:
        r07 = oO0OoOoO0o0Oo0Oo0o + 42;
        goto L37
    L41:
        r07 = oO0OoOoO0o0Oo0Oo0o + 178;
        goto L37
    L42:
        r07 = oO0OoOoO0o0Oo0Oo0o + 116;
        goto L37
    L43:
        r18 = r03;
        r3.put(r8, r102);
        goto L44
    L56:
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r14, r3);
    }

    public String homeVideoContent() {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4494;
        String r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{14, 81, 14, 30, 14, 12, 14, 20, 14, 85, 14, 21, 14, 25, 14, 15, 14, 31, 14, 16, 14, 21, 14, 1, 14, 27, 14, 28, 14, 30, 14, 2, 14, 65, 14, 94});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-523);
        String r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-15, -43, -15, -41, -15, -58});
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 754;
        JSONObject r02 = O0o0oOoOo0oOoO0o0O(r0, r2, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[0]));
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21280);
        JSONObject r03 = r02.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{-118, 65, -118, 68, -118, 81, -118, 68}));
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7004);
        JSONArray r04 = r03.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r52, new byte[]{80, -36, 80, -34, 80, -46, 80, -45, 80, -33, 80, -55, 80, -53}));
        ArrayList r33 = new ArrayList();
        int r53 = 0;
    L4:
        if (r53 >= r04.length()) goto L6;
        JSONObject r6 = r04.getJSONObject(r53);
        int r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12202;
        String r7 = r6.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r9, new byte[]{120, 79, 120, 67}));
        int r92 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17518);
        String r93 = r6.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r92, new byte[]{99, 88, 99, 86, 99, 89, 99, 80}));
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27060;
        String r10 = r6.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r11, new byte[]{24, -103, 24, -102, 24, -107, 24, -107, 24, -98, 24, -119, 24, -92, 24, -114, 24, -119, 24, -105}));
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-984);
        r33.add(new oO0O0O0O0oOoO0O0Oo(r7, r93, r10, r6.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{80, 119, 80, 99, 80, 102, 80, 115}))));
        r53 = r53 + 1;
        goto L4
    L6:
        int r54 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24347);
        String r22 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{-116, 8});
        int r55 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25499);
        String r8 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r55, new byte[]{-60, -117, 60, -21, -43, -97, -15, -43, -33, -94, -56, -68});
        int r94 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27126);
        String r95 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r94, new byte[0]);
        StringBuilder r56 = new StringBuilder();
        int r102 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22057);
        r56.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r102, new byte[]{108, 95, -18, -116, 57, 71}));
        JSONObject r13 = this.oO0o0o0O0O0oOoOo0o;
        int r103 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24922);
        r56.append(r13.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r103, new byte[]{46, 61})));
        String r104 = r56.toString();
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32027);
        r33.add(0, new oO0O0O0O0oOoO0O0Oo(r22, r8, r95, r104, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r14, new byte[]{-82, 29, -82, 31})));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r33);
    }

    public void init(Context r10, String r11) {
        super.init(r10, r11);
        JSONObject r102 = new JSONObject();
        byte[] r0 = {111, 7, 111, 8, 111, 4, 111, 12};
        switch((2065036678 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1394685084: goto L9;
            case -302015839: goto L8;
            case 1020877232: goto L4;
            case 1652362517: goto L7;
            case 2065036678: goto L6;
            default: goto L4;
        };
    L4:
        int r1 = oO0OoOoO0o0Oo0Oo0o + 152;
    L5:
        oO0OoOoO0o0Oo0Oo0o = r1 & (-2);
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19042);
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1371104522;
        if (r3 != 1371104522) goto L13;
        int r32 = oO0OoOoO0o0Oo0Oo0o + 186;
    L15:
        oO0OoOoO0o0Oo0Oo0o = r32 & (-2);
        String r02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, r0);
        switch((2030655491 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1429148986: goto L25;
            case -1349198835: goto L24;
            case 2030655491: goto L23;
            case 2063483732: goto L22;
            default: goto L20;
        };
    L20:
        int r13 = oO0OoOoO0o0Oo0Oo0o + 38;
    L21:
        oO0OoOoO0o0Oo0Oo0o = r13 & (-2);
        String r03 = r102.optString(r02);
        byte[] r14 = {-77, 27, -77, 11, -77, 26, -77, 27, -77, 24, -77, 1, -77, 31, -77, 8};
        int r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1472066412;
        if (r33 == (-2053394473)) goto L32;
        if (r33 == 1472066412) goto L31;
        int r34 = oO0OoOoO0o0Oo0Oo0o + 106;
    L30:
        oO0OoOoO0o0Oo0Oo0o = r34 & (-2);
        String r15 = r102.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3234), r14));
        if (r03.isEmpty() == false) goto L36;
    L71:
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23377);
        JSONObject r04 = new JSONObject(new String(MyCrypto.extDe(r102.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{28, 30, 28, 27, 28, 14, 28, 27})))));
        int r103 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24011);
        this.O0OoO0OoOoOo0oO0oO = r04.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r103, new byte[]{46, -123, 46, -126, 46, -98, 46, -103}));
        int r104 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17763);
        r04.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r104, new byte[]{-38, -84, -19, 25, -10, -37, -5, 61, -3, -43}));
        int r16 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 216;
        this.O0O0o0OoOo0oO0oO0o = r04.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r16, new byte[]{-67, 41, 94, -51, -81, 53, -41, -64, -21, -76, 117, -115, 58, -112}));
        int r105 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10770);
        this.o0o0o0oOoO0oOo0OoO = r04.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r105, new byte[]{-17, -86, -17, -80, -17, -66, -17, -73, -17, -72, -17, -83, -17, -84, -17, -85, -17, -68}));
        int r106 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27353);
        this.O0o0oOoOo0oOoO0o0O = r04.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r106, new byte[]{61, -14, 61, -2, 61, -11, 61, -12}));
        int r17 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28932);
        this.O0oOoOoO0O0O0O0o0O = r04.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r17, new byte[]{-118, 68, -118, 86, -118, 66, -118, 66, -118, 95, -118, 88, -118, 90}));
        int r107 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23715);
        String r108 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r107, new byte[]{-1, -14, -1, -12, -1, -30, -1, -11, -1, -86, -1, -26, -1, -32, -1, -30, -1, -23, -1, -13});
        String r05 = O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(130, "彩紋㻈鼰俀Ꞻ펊\ue9da\uf4cf穓㴎麿콧\ue7ce\uf383女ﲛ縔㽘ᾥ\u0fef螤쎣憬냜\ud817\uec6f癷뭠\udde9溦띁寿궋훌\ueb47疌몂\udd5a\uee97\uf737範㶽麎콕\ue7f7玼릍\udcd7\uee34\uf76e箾㶗黎콓柸뎬妞겛혞\ueb6a痻㪭鴬컚札㎃駠쳛\ue640\uf314禬볠幖꼆垹⯤ᖭ\u0abbԭ英섒悃ぷᡇ豼䙡ꍠ冢⢆鐅쩓\ue573\uf2e3祯벃帟꽧埌ꯥ헔\ueadc\uf549煮ﴓ绀㼵ῂ边䞏⏚釋䣈\u243b鈎䤫꒷퉧楰㓰騮쵅曠㌠ᦋ\u0ce4ٙ茀䆴ꃼ");
        String r06 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15163, r05);
        HashMap r18 = this.oO0o0O0O0o0o0oOo0o;
        r18.put(r108, r06);
        int r35 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23498);
        r18.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r35, new byte[]{46, -102, 46, -49, 46, -125, 46, -110, 46, -110, 46, -49, 46, -110, 46, -125, 46, -127, 46, -119, 46, -125, 46, -123, 46, -121}), this.O0O0o0OoOo0oO0oO0o);
        int r36 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24141);
        r18.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r36, new byte[]{59, 91, 59, 15, 59, 64, 59, 80, 59, 87, 59, 11, 59, 86, 59, 77, 59, 76, 59, 68, 59, 72, 59, 92, 59, 90, 59, 92, 59, 72}), this.o0o0o0oOoO0oOo0OoO);
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18604;
        r18.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r37, new byte[]{19, -106, 19, -62, 19, -115, 19, -99, 19, -102, 19, -58, 19, -98, 19, -116, 19, -108, 19, -108, 19, -115, 19, -118, 19, -116, 19, -50, 19, -125, 19, -114, 19, -102, 19, -102}), this.O0o0oOoOo0oOoO0o0O);
        int r38 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19457);
        r18.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r38, new byte[]{60, 1, -98, 17, -49, 127, 103, -1, -77, -73, 89, -50, 44, -121, 22, 29, 11, 78, -123, -19, 66, -90, -95, 8, -48, -35, 104, 116, 52, 66, -102, 119, -51, 102, 102, -32}), this.O0oOoOoO0O0O0O0o0O);
        this.oO0o0o0O0O0oOoOo0o = O0O0o0OoOo0oO0oO0o();
        O0oOoOoO0O0O0O0o0O();
    L82:
        o0OoO0oO0oOoO0O0oO();
        return;
    L73:
        if (this.OoO0oOoO0O0Oo0oO0o == false) goto L75;
        JSONObject r07 = o0o0oO0o0O0O0OoOo0(1);     // Catch: Exception -> L82
    L76:
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1384);     // Catch: Exception -> L82
        JSONObject r08 = r07.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{-1, -25, -1, -96, -1, -108, -1, -111}));     // Catch: Exception -> L82
        int r39 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27706;     // Catch: Exception -> L82
        this.o0o0oO0o0O0O0OoOo0 = r08.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r39, new byte[]{105, 37, -76, -63, -38, 50, -19, 77, 118, -25, -69, 57, -35, -6, -18, -90, 119, 6, -69, -33, 93, -65, -82, -125}));     // Catch: Exception -> L82
        int r310 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31808);     // Catch: Exception -> L82
        this.o0o0o0OoOo0o0oO0oO = r08.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r310, new byte[]{-27, 41, -27, 62, -27, 61, -27, 41, -27, 62, -27, 40, -27, 51, -27, 4, -27, 47, -27, 52, -27, 48, -27, 62, -27, 53}));     // Catch: Exception -> L82
        String r109 = this.o0o0oO0o0O0O0OoOo0;     // Catch: Exception -> L82
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21853;     // Catch: Exception -> L82
        JSONObject r1010 = new JSONObject(new String(Base64.decode(r109.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r53, new byte[]{-10, 55, -10, 69}))[1], 0), StandardCharsets.UTF_8));     // Catch: Exception -> L82
        int r311 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13807);     // Catch: Exception -> L82
        this.o0OoOoOo0O0OoOoOo0 = r1010.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r311, new byte[]{-18, -110, -9, 3, -5, -51}));     // Catch: Exception -> L82
        int r1011 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18398);     // Catch: Exception -> L82
        JSONObject r1012 = r08.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1011, new byte[]{26, -69, 26, -67, 26, -85, 26, -68}));     // Catch: Exception -> L82
        int r09 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7431);     // Catch: Exception -> L82
        this.o0OoO0o0Oo0o0o0OoO = String.valueOf(r1012.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r09, new byte[]{18, -62, -119, 49})));     // Catch: Exception -> L82
        int r010 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7514;     // Catch: Exception -> L82
        String r1013 = r1012.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r010, new byte[]{49, -13, 24, -85, 12, 17, 6, 111, -125, 125, -63, -12, 96, -74, -80, 10, 88, 67, 44, 125, -106, 127, 75, 89, -91, -30, -46, -75}));     // Catch: Exception -> L82
        if (r1013.isEmpty() == true) goto L80;
        this.O0oOo0OoOo0o0o0o0o = oOoO0O0O0o0oOoOoO0(r1013);     // Catch: Exception -> L82
        return;
    L80:
        oO0o0O0O0o0o0oOo0o();     // Catch: Exception -> L82
        return;
    L75:
        JSONObject r011 = new JSONObject();     // Catch: Exception -> L82
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8080);     // Catch: Exception -> L82
        String r312 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{-26, 66, -26, 77, -26, 65, -26, 73});     // Catch: Exception -> L82
        JSONObject r55 = this.oO0o0o0O0O0oOoOo0o;     // Catch: Exception -> L82
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6967);     // Catch: Exception -> L82
        r011.put(r312, r55.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{-112, -23})));     // Catch: Exception -> L82
        int r313 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3865);     // Catch: Exception -> L82
        String r314 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r313, new byte[]{-62, -91, -62, -75, -62, -92, -62, -91, -62, -90, -62, -65, -62, -95, -62, -74});     // Catch: Exception -> L82
        JSONObject r56 = this.oO0o0o0O0O0oOoOo0o;     // Catch: Exception -> L82
        int r7 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20366;     // Catch: Exception -> L82
        r011.put(r314, r56.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{74, -3})));     // Catch: Exception -> L82
        int r57 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2754;     // Catch: Exception -> L82
        String r315 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r57, new byte[]{-115, 43, -115, 100, -115, 118, -115, 110, -115, 47, -115, 96, -115, 119, -115, 119, -115, 100, -115, 34, -115, 98, -115, 96, -115, 111, -115, 96, -115, 100});     // Catch: Exception -> L82
        int r58 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20427;     // Catch: Exception -> L82
        r07 = oOo0Oo0oO0Oo0O0Oo0(r315, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r58, new byte[]{9, -49, -124, -128, -62, 52, -31, 103}), r011.toString());     // Catch: Exception -> L82
        goto L76
    L36:
        switch(((-1754431512) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1754431512: goto L42;
            case -1653689362: goto L41;
            case 1793492098: goto L40;
            case 2093878132: goto L39;
            default: goto L37;
        };
    L37:
        int r316 = oO0OoOoO0o0Oo0Oo0o + 4;
    L38:
        oO0OoOoO0o0Oo0Oo0o = r316 & (-2);
        if (r15.isEmpty() == true) goto L71;
        JSONObject r317 = new JSONObject();
        this.o0Oo0o0O0o0o0o0O0o = r317;
        byte[] r59 = {-125, 28};
        int r62 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9973;
        switch(((-2014128051) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -2014128051: goto L53;
            case -799861153: goto L52;
            case -547629673: goto L51;
            case 108200709: goto L50;
            case 182306822: goto L49;
            default: goto L47;
        };
    L47:
        int r72 = oO0OoOoO0o0Oo0Oo0o + 88;
    L48:
        oO0OoOoO0o0Oo0Oo0o = r72 & (-2);
        String r510 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, r59);
        switch(((-1578812878) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -2008034466: goto L62;
            case -1578812878: goto L61;
            case -358283174: goto L60;
            case 32408055: goto L59;
            case 1521272086: goto L58;
            default: goto L56;
        };
    L56:
        int r63 = oO0OoOoO0o0Oo0Oo0o + 66;
    L57:
        oO0OoOoO0o0Oo0Oo0o = r63 & (-2);
        r317.put(r510, r03);
        JSONObject r012 = this.o0Oo0o0O0o0o0o0O0o;
        byte[] r318 = {-94, -124};
        int r511 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1326);
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1140685800;
        if (r64 == (-499401115)) goto L69;
        if (r64 == 1140685800) goto L68;
        int r65 = oO0OoOoO0o0Oo0Oo0o + 34;
    L67:
        oO0OoOoO0o0Oo0Oo0o = r65 & (-2);
        r012.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r511, r318), r15);
        goto L71
    L68:
        r65 = oO0OoOoO0o0Oo0Oo0o + 166;
        goto L67
    L69:
        r65 = ((oO0OoOoO0o0Oo0Oo0o + 170) & (-2)) + 4;
        goto L67
    L58:
        r63 = ((oO0OoOoO0o0Oo0Oo0o + 246) & (-2)) + 56;
        goto L57
    L59:
        r63 = oO0OoOoO0o0Oo0Oo0o + 164;
        goto L57
    L60:
        r63 = ((oO0OoOoO0o0Oo0Oo0o + 92) & (-2)) + 154;
        goto L57
    L61:
        r63 = oO0OoOoO0o0Oo0Oo0o + 136;
        goto L57
    L62:
        r63 = oO0OoOoO0o0Oo0Oo0o + 110;
        goto L57
    L49:
        r72 = ((oO0OoOoO0o0Oo0Oo0o + 188) & (-2)) + 154;
        goto L48
    L50:
        r72 = ((oO0OoOoO0o0Oo0Oo0o + 250) & (-2)) + 202;
        goto L48
    L51:
        r72 = oO0OoOoO0o0Oo0Oo0o + 116;
        goto L48
    L52:
        r72 = ((oO0OoOoO0o0Oo0Oo0o + 108) & (-2)) + 72;
        goto L48
    L53:
        r72 = oO0OoOoO0o0Oo0Oo0o + 10;
        goto L48
    L39:
        r316 = ((oO0OoOoO0o0Oo0Oo0o + 236) & (-2)) + 214;
        goto L38
    L40:
        r316 = oO0OoOoO0o0Oo0Oo0o + 18;
        goto L38
    L41:
        r316 = ((oO0OoOoO0o0Oo0Oo0o + 184) & (-2)) + 132;
        goto L38
    L42:
        r316 = oO0OoOoO0o0Oo0Oo0o + 160;
        goto L38
    L31:
        r34 = oO0OoOoO0o0Oo0Oo0o + 240;
        goto L30
    L32:
        r34 = oO0OoOoO0o0Oo0Oo0o + 198;
        goto L30
    L22:
        r13 = oO0OoOoO0o0Oo0Oo0o + 68;
        goto L21
    L23:
        r13 = oO0OoOoO0o0Oo0Oo0o + 74;
        goto L21
    L24:
        r13 = ((oO0OoOoO0o0Oo0Oo0o + 56) & (-2)) + 230;
        goto L21
    L25:
        r13 = ((oO0OoOoO0o0Oo0Oo0o + 42) & (-2)) + 128;
        goto L21
    L13:
        if (r3 == 2051667684) goto L16;
        r32 = oO0OoOoO0o0Oo0Oo0o + 222;
        goto L15
    L16:
        r32 = ((oO0OoOoO0o0Oo0Oo0o + 148) & (-2)) + 100;
        goto L15
    L6:
        r1 = oO0OoOoO0o0Oo0Oo0o + 158;
        goto L5
    L7:
        r1 = oO0OoOoO0o0Oo0Oo0o + 190;
        goto L5
    L8:
        r1 = ((oO0OoOoO0o0Oo0Oo0o + 228) & (-2)) + 28;
        goto L5
    L9:
        r1 = ((oO0OoOoO0o0Oo0Oo0o + 20) & (-2)) + 78;
        goto L5
    }

    public final void o0OoO0oO0oOoO0O0oO() {
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.Oo0OoO0O0o0OoO0O0o(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(this.O0OoO0OoOoOo0oO0oO + this.O0O0o0OoOo0oO0oO0o));
    }

    public final JSONObject o0o0oO0o0O0O0OoOo0(int r13) {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3124;     // Catch: Exception -> L10
        String r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{103, -48, 103, -97, 103, -115, 103, -107, 103, -44, 103, -103, 103, -104, 103, -120, 103, -125, 103, -107, 103, -99, 103, -107, 103, -36, 103, -128, 103, -98, 103, -124, 103, -114, 103, -102, 103, -120});     // Catch: Exception -> L10
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24579);     // Catch: Exception -> L10
        String r12 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-88, 19, -44, 111, 106, 65});     // Catch: Exception -> L10
        boolean r22 = false;
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18487);     // Catch: Exception -> L10
        JSONObject r02 = O0o0oOoOo0oOoO0o0O(r0, r12, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[0]));     // Catch: Exception -> L10
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13970);     // Catch: Exception -> L10
        JSONObject r03 = r02.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{-13, 4, -13, 1, -13, 20, -13, 1}));     // Catch: Exception -> L10
        HashMap r3 = new HashMap();     // Catch: Exception -> L10
        Random r6 = new Random();     // Catch: Exception -> L10
        r6.nextBytes(new byte[16]);     // Catch: Exception -> L10
        StringBuilder r5 = new StringBuilder();     // Catch: Exception -> L10
        r5.append(System.currentTimeMillis());     // Catch: Exception -> L10
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13851;     // Catch: Exception -> L10
        r5.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, new byte[0]));     // Catch: Exception -> L10
        String r52 = r5.toString();     // Catch: Exception -> L10
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12210);     // Catch: Exception -> L10
        String r63 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.ngrSign(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{60, -13, 30, 86, 15, 82, -121, -88, -61, -7, 97, -124, 48, -107, 24, 31, -116, 15, -58, 120, 99, 56, -79, -28, 88, -94, -84, 85, 86, 2, -85, 42, -43, -24, 106, -9, -75, 90, 90, -45, 45, 107, -106, -100, -53, 101, -27, -102, -14, -29, 121, 9, 60, -115, -98, 110}), r52.getBytes(), oO0Oo0o0oO0o0Oo0Oo.o0o0oO0o0O0O0OoOo0()));     // Catch: Exception -> L10
        int r8 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18492;     // Catch: Exception -> L10
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{41, 67, 41, 89, 41, 87, 41, 94}), r63);     // Catch: Exception -> L10
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13449);     // Catch: Exception -> L10
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r72, new byte[]{-61, 9, -61, 20, -61, 16, -61, 24, -61, 14, -61, 9, -61, 28, -61, 16, -61, 13}), r52);     // Catch: Exception -> L10
        JSONObject r53 = new JSONObject();     // Catch: Exception -> L10
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19906;     // Catch: Exception -> L10
        String r65 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r64, new byte[]{-54, -2, -54, -14, -54, -8, -54, -20});     // Catch: Exception -> L10
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10295;     // Catch: Exception -> L10
        r53.put(r65, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r73, new byte[]{70, 116, -93, 108, -47, -11, -24, -95}));     // Catch: Exception -> L10
        int r66 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4812;     // Catch: Exception -> L10
        String r67 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r66, new byte[]{-109, 23, -109, 18});     // Catch: Exception -> L10
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10247);     // Catch: Exception -> L10
        r53.put(r67, r03.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r9, new byte[]{8, 115, 4, 110, -126, 116, 65, 119, -96, -28, -48, 50, 104, 127, -76, 121, 90, 101, -83, 101, -42, -27, 107, 36})));     // Catch: Exception -> L10
        int r68 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31757;     // Catch: Exception -> L10
        String r69 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r68, new byte[]{101, 78, 101, 69});     // Catch: Exception -> L10
        int r82 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14034;     // Catch: Exception -> L10
        r53.put(r69, r03.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r82, new byte[]{-111, 24, -111, 5, -111, 27, -111, 2, -111, 10, -111, 54, -111, 3, -111, 6, -111, 5, -111, 2, -111, 3})));     // Catch: Exception -> L10
        int r83 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28650;     // Catch: Exception -> L10
        JSONObject r54 = new JSONObject(O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r83, new byte[]{-72, -114, -72, -109, -72, -112, -72, -107, -72, -40, -72, -52, -72, -49, -72, -116, -72, -105, -72, -101, -72, -102, -72, -37, -72, -36, -72, -45, -72, -48, -72, -57, -72, -114, -72, -114, -72, -114, -72, -38, -72, -111, -72, -110, -72, -128, -72, -123, -72, -99, -72, -105, -72, -99}), r53.toString(), r3).o0OoO0oO0oOoO0O0oO());     // Catch: Exception -> L10
        int r610 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24146);     // Catch: Exception -> L10
        int r32 = r54.optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r610, new byte[]{27, 3, 27, 20, 27, 2, 27, 4, 27, 29, 27, 5}));     // Catch: Exception -> L10
        JSONObject r55 = new JSONObject();     // Catch: Exception -> L10
        int r84 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25884;     // Catch: Exception -> L10
        String r611 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r84, new byte[]{75, -80, 37, -114, 18, -102, -119, 30});     // Catch: Exception -> L10
        JSONObject r85 = this.oO0o0o0O0O0oOoOo0o;     // Catch: Exception -> L10
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4134;     // Catch: Exception -> L10
        r55.put(r611, r85.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r92, new byte[]{69, -17})));     // Catch: Exception -> L10
        int r612 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4004);     // Catch: Exception -> L10
        String r43 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r612, new byte[]{-82, 80, -82, 65, -82, 83, -82, 83, -82, 87, -82, 79, -82, 82, -82, 68});     // Catch: Exception -> L10
        JSONObject r613 = this.oO0o0o0O0O0oOoOo0o;     // Catch: Exception -> L10
        int r93 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13539);     // Catch: Exception -> L10
        r55.put(r43, r613.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r93, new byte[]{13, 40})));     // Catch: Exception -> L10
        int r614 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31750);     // Catch: Exception -> L10
        String r44 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r614, new byte[]{-95, 59, 80, -60, -88, 33, 84, 90, -86, 99, -43, 101, -22, -9, 117, 38, 58, -2, 29, 51, 14, -57, 7, 58, -125, -52, 65, -68, 32, -104, 16, 24, -120, 91, 68, 105, -94, 103, 81, 104, 40, -19});     // Catch: Exception -> L10
        JSONObject r615 = this.oO0o0o0O0O0oOoOo0o;     // Catch: Exception -> L10
        int r86 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31051);     // Catch: Exception -> L10
        r55.put(r44, r615.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r86, new byte[]{10, 84})));     // Catch: Exception -> L10
        int r45 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21883;     // Catch: Exception -> L10
        String r46 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r45, new byte[]{52, -66, -102, 15, -51, 71, -26, -17, 115, 46, -71, -50, 92, -78, -82, 54, -41, 93, 107, -2});     // Catch: Exception -> L10
        int r616 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17585);     // Catch: Exception -> L10
        r55.put(r46, r03.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r616, new byte[]{-39, -125, -39, -113})));     // Catch: Exception -> L10
        int r47 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1688;     // Catch: Exception -> L10
        r55.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r47, new byte[]{-2, 28, 127, 94, 63, -17, -97, -69, -49, -124, -25, -101, 115, -104, -71, -93, -36, -97, -18, 17, 119, 88, 59, -13, -99, -86}), r32);     // Catch: Exception -> L10
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5774;     // Catch: Exception -> L10
        r55.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{9, 19, 9, 16, 9, 2, 9, 7, 9, 23, 9, 29, 9, 23, 9, 40, 9, 12, 9, 11, 9, 27, 9, 24, 9, 23}), O0OoO0OoOoOo0oO0oO(r32));     // Catch: Exception -> L10
        int r33 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16435;     // Catch: Exception -> L10
        String r05 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[]{63, 0, 63, 78, 63, 95, 63, 70, 63, 0, 63, 78, 63, 90, 63, 91, 63, 71, 63, 0, 63, 93, 63, 74, 63, 72, 63, 70, 63, 92, 63, 91, 63, 74, 63, 93});     // Catch: Exception -> L10
        int r48 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17046;     // Catch: Exception -> L10
        JSONObject r06 = oOo0Oo0oO0Oo0O0Oo0(r05, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r48, new byte[]{119, -33, 119, -64, 119, -36, 119, -37}), r55.toString());     // Catch: Exception -> L10
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6367);     // Catch: Exception -> L10
        if (r06.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r34, new byte[]{-56, 33, 100, 78, 50, 116, 25, 109})) == 0) goto L19;
        int r49 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3846;     // Catch: Exception -> L10
        if (r06.optInt(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r49, new byte[]{0, -88, 0, -91, 0, -83, 0, -83})) != 429) goto L8;
        r22 = true;
    L8:
        if (r22 == false) goto L13;
        int r35 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3102);     // Catch: Exception -> L10
        O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r35, new byte[]{-67, 113, -128, 21, -120, -88, 92, -68, 46, -107, 90, 110, -125, -98, -78, -5, -47, -48, -47, -23}));     // Catch: Exception -> L10
    L13:
        if (r13 > 3) goto L17;
        if (r22 == true) goto L17;
        return o0o0oO0o0O0O0OoOo0(r13 + 1);
    L17:
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15459;     // Catch: Exception -> L10
        throw new Exception(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r14, new byte[]{-113, 111, -78, 11, -70, -74, 110, -94}));     // Catch: Exception -> L10
    L19:
        return r06;
    L10:
        e = move-exception;
        o0OoO0oO0oOoO0O0oO();
        throw e;
    }

    public final void oO0O0O0O0oOoO0O0Oo() {
        JSONObject r0 = new JSONObject();
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1043);
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{10, 74, 5, 121, 2, -24, 1, 53, 0, -58, 0, 34, -128, 64, 64, 75, -96, 126, -48, 106, 104, 105, 52, 100, -102, 110}), this.o0o0o0OoOo0o0oO0oO);
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8208);
        String r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{-61, -77, -61, -4, -61, -18, -61, -10, -61, -73, -61, -8, -61, -17, -61, -17, -61, -4, -61, -70, -61, -28, -61, -14, -61, -10, -61, -29, -61, -9, -61, -32, -61, -28});
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31048;
        JSONObject r02 = oOo0Oo0oO0Oo0O0Oo0(r2, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-22, 57, -22, 39, -22, 56, -22, 62}), r0.toString());
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31224;
        JSONObject r03 = r02.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r33, new byte[]{-95, -44, -48, -71, -24, 24, -12, 87}));
        if (r03 == null) goto L6;
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15867);
        this.o0o0oO0o0O0O0OoOo0 = r03.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[]{46, 124, 46, 126, 46, 126, 46, 120, 46, 110, 46, 110, 46, 66, 46, 105, 46, 114, 46, 118, 46, 120, 46, 115}));
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28138;
        this.o0o0o0OoOo0o0oO0oO = r03.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{-71, -33, 92, -77, -82, 13, -41, 71, -21, -1, -11, -66, -6, -114, 125, 44, 62, -51, -97, 51, 79, -59, -89, -78, 83, -123}));
        return;
    }

    public final void oO0o0O0O0o0o0oOo0o() {
        JSONObject r0 = new JSONObject();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1369);
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-64, -23, 96, 61, 48, 66, -104, 97, -52, 86, 102, 109, -77, 102}), this.o0OoO0o0Oo0o0o0OoO);
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29027;
        String r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-76, 125, -76, 50, -76, 32, -76, 56, -76, 121, -76, 33, -76, 34, -76, 122, -76, 57, -76, 58, -76, 52, -76, 53, -76, 60, -76, 62, -76, 63, -76, 54});
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14964);
        oOo0Oo0oO0Oo0O0Oo0(r12, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{59, -53, 59, -44, 59, -56, 59, -49}), r0.toString());
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10075;
        String r02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r13, new byte[]{-110, -23, -110, -90, -110, -76, -110, -84, -110, -19, -110, -75, -110, -87, -110, -79, -110, -31, -110, -68, -110, -72, -110, -84, -110, -66, -110, -66, -110, -69});
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14842);
        String r15 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r14, new byte[]{44, 81, 44, 83, 44, 66});
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12982;
        JSONObject r03 = oOo0Oo0oO0Oo0O0Oo0(r02, r15, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[0]));
        int r16 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29769;
        JSONObject r04 = r03.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r16, new byte[]{-27, 22, -27, 18, -27, 4, -27, 16}));
        if (r04 == null) goto L6;
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23191);
        this.O0oOo0OoOo0o0o0o0o = oOoO0O0O0o0oOoOoO0(r04.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{-111, -38, -111, -57, -111, -49, -111, -42, -111, -51, -111, -38, -111, -52, -111, -32, -111, -34, -111, -53})));
        return;
    }

    public final JSONObject oOo0Oo0oO0Oo0O0Oo0(String r17, String r18, String r19) {
        JSONObject r2 = new JSONObject();
        r2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8523, new byte[]{-82, -8, -82, -16, -82, -31, -82, -3, -82, -6, -82, -15}), r18);
        r2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28244), new byte[]{53, 44, 53, 60, 53, 42, 53, 55}), r17);
        r2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23483, new byte[]{46, -82, 46, -85, 46, -72, 46, -82, 46, -94}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20044, new byte[0]));
        JSONObject r4 = new JSONObject();
        r4.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-75), new byte[]{80, 72, 40, 37, -108, 69, -54, 114, 101, 113, -78, -83, 89, 16, 44, -63, -106, 51, 75, 67, 37, -11, -110, -83, -55, 0}), this.O0O0o0OoOo0oO0oO0o);
        r4.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16959), new byte[]{-123, 48, 66, -103, 33, 27, -112, -35, 72, 38, -92, 6, -46, 70, 105, 99, -76, -30, 90, 44, 45, 64, 22, -28, 11, 61, -123, -42, 66, -73}), this.o0o0o0oOoO0oOo0OoO);
        r4.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8275), new byte[]{-40, 100, -20, 51, 118, 78, -69, 119, 93, -13, -82, -20, -41, 54, -21, -43, -11, -86, -6, -97, -3, 31, 126, -44, -65, 51, -33, -125, -17, -108, 119, -124, -69, -111, -35, -97}), this.O0o0oOoOo0oOoO0o0O);
        r4.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4384), new byte[]{-115, -13, -58, -8, 99, 43, 49, -59, -104, -86, -52, 64, 102, 96, 51, 126, 25, -1, -116, -75, -58, 10, 99, 94, 49, -10, -104, -31, 76, 40, 38, 82, 19, 116, 9, -23}), this.O0oOoOoO0O0O0O0o0O);
        r4.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17216, new byte[]{-64, 86, -64, 123, -64, 121, -64, 98, -64, 116, -64, 126, -64, 103, -64, 63, -64, 73, -64, 101, -64, 111, -64, 123}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13478, new byte[]{123, 125, 123, 109, 123, 110, 123, 115, 123, 113, 123, 122, 123, 123, 123, 111, 123, 125, 123, 122, 123, 120, 123, 56, 123, 122, 123, 98, 123, 125, 123, 125}));
        if (this.o0o0oO0o0O0O0OoOo0.isEmpty() == true) goto L5;
        String r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26239), new byte[]{103, 32, 103, 21, 103, 23, 103, 10, 103, 10, 103, 22, 103, 14, 103, 28, 103, 8, 103, 28, 103, 2, 103, 5, 103, 3});
        StringBuilder r7 = new StringBuilder();
        r7.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17327), new byte[]{21, -29, 10, -75, 5, 9, 2, -58, 1, 63, -128, -33, 64, 118}));
        r7.append(this.o0o0oO0o0O0O0OoOo0);
        r4.put(r5, r7.toString());
    L5:
        r2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23447, new byte[]{108, -44, 108, -39, 108, -35, 108, -40, 108, -39, 108, -50, 108, -49}), r4);
        r2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23357, new byte[]{34, 58, 34, 54, 34, 62, 34, 34}), r19);
        String r22 = r2.toString();
        byte[] r42 = Base64.decode(this.oOoO0O0O0o0oOoOoO0, 0);
        byte[] r52 = new byte[12];
        new SecureRandom().nextBytes(r52);
        Cipher r8 = Cipher.getInstance(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18557), new byte[]{66, 2, -95, 100, 80, -61, 40, 103, -108, 99, 74, 81, 37, 68, 18, -85, -119, 12, 68, -50, 34, 0, 17, 73, 8, -16, -124, 46, -62, 76, -31, 124, 112, -18}));
        r8.init(1, new SecretKeySpec(r42, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14186), new byte[]{2, -38, 2, -34, 2, -56})), new GCMParameterSpec(128, r52));
        Charset r43 = StandardCharsets.UTF_8;
        byte[] r23 = r8.doFinal(r22.getBytes(r43));
        byte[] r82 = new byte[r23.length + 12];
        System.arraycopy(r52, 0, r82, 0, 12);
        System.arraycopy(r23, 0, r82, 12, r23.length);
        String r53 = Base64.encodeToString(r82, 2);
        JSONObject r83 = new JSONObject();
        r83.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4346, new byte[]{-25, 106, -25, 124, -25, 100, -25, 111, -25, 96, -25, 104}), r53);
        StringBuilder r9 = new StringBuilder();
        r9.append(this.O0OoO0OoOoOo0oO0oO);
        String r92 = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{-10, -73, -10, -8, -10, -22, -10, -14, -10, -77, -10, -18, -10, -25, -10, -15, -10, -13, -10, -66, -10, -30, -10, -26, -10, -25, -10, -3}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8053, r9);
        String r84 = r83.toString();
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-858102700);
        if (r11 == (-1866562152)) goto L11;
        if (r11 == (-858102700)) goto L10;
        int r112 = oO0OoOoO0o0Oo0Oo0o + 254;
    L9:
        oO0OoOoO0o0Oo0Oo0o = r112 & (-2);
        String r113 = String.valueOf(System.currentTimeMillis());
        byte[] r13 = new byte[16];
        SecureRandom r14 = new SecureRandom();
        int r15 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1941325466);
        if (r15 != (-1941325466)) goto L15;
        int r10 = oO0OoOoO0o0Oo0Oo0o + 252;
    L19:
        oO0OoOoO0o0Oo0Oo0o = r10 & (-2);
        r14.nextBytes(r13);
        switch(((-1903474702) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1903474702: goto L30;
            case -1846619685: goto L29;
            case 635984718: goto L28;
            case 706746420: goto L27;
            default: goto L25;
        };
    L25:
        int r102 = oO0OoOoO0o0Oo0Oo0o + 64;
    L26:
        oO0OoOoO0o0Oo0Oo0o = r102 & (-2);
        String r103 = Base64.encodeToString(r13, 2);
        Mac r132 = Mac.getInstance(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28489, new byte[]{-101, -74, -51, -110, 102, -98, 51, 28, 25, -20, 12, -105, -122, 46, 67, 5, -95, -82, 80, -5}));
        r132.init(new SecretKeySpec(Base64.decode(this.oO0O0O0O0oOoO0O0Oo, 0), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25494), new byte[]{-76, -55, -76, -19, -76, -30, -76, -31, -76, -42, -76, -52, -76, -58, -76, -76, -76, -68, -76, -66})));
        String r24 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(r132.doFinal((r53 + r113 + r103).getBytes(r43)));
        HashMap r54 = new HashMap();
        r54.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32561), new byte[]{-107, -111, 74, -122, -91, 26, 82, -50, 41, 56, -108, -64, -54, 35, 101, 6, -78, -63, 89, 51, -84, -43, -42, 55}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22947, new byte[]{-22, -36, 117, 46, 58, -33, 29, 59, 14, -62, -121, 54, 67, -53, 33, -95, 16, -125, 8, 26, -124, 84, 66, 50, -95, 100, 80, -12, 40, 44, -108, 79}));
        r54.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5457), new byte[]{82, -109, 82, -107, 82, -125, 82, -108, 82, -53, 82, -121, 82, -127, 82, -125, 82, -120, 82, -110}), (String) this.oO0o0O0O0o0o0oOo0o.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23565, new byte[]{69, 19, 69, 20, 69, 1, 69, 23, 69, 79, 69, 2, 69, 7, 69, 4, 69, 0, 69, 27})));
        r54.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2919, new byte[]{-121, -11, -61, -21, -31, -111, 112, -108, 56, 9, 28, 17, -114, 106, 71, 124}), r113);
        r54.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20176), new byte[]{55, -74, 55, -29, 55, -68, 55, -85, 55, -65, 55, -29, 55, -89, 55, -86}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        r54.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17722, new byte[]{50, 27, 50, 79, 50, 19, 50, 5, 50, 22, 50, 75, 50, 17, 50, 22, 50, 10, 50, 9, 50, 12}), r103);
        r54.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21154), new byte[]{-19, -81, -19, -5, -19, -89, -19, -79, -19, -94, -19, -1, -19, -91, -19, -65, -19, -76, -19, -69, -19, -77}), r24);
        JSONObject r55 = new JSONObject(O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(r92, r84, r54).o0OoO0oO0oOoO0O0oO());
        if (r55.optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27715), new byte[]{15, 101, 15, 105, 15, 98, 15, 99})) == 4017) goto L34;
    L38:
        String r1 = r55.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11128, new byte[]{-62, -48, -62, -57, -62, -36, -62, -42, -62, -34, -62, -41}));
        String r25 = this.oOoO0O0O0o0oOoOoO0;
        switch((2097974587 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1032966733: goto L43;
            case -702218315: goto L44;
            case 1273859970: goto L43;
            case 2097974587: goto L42;
            default: goto L40;
        };
    L40:
        int r56 = oO0OoOoO0o0Oo0Oo0o + 36;
    L41:
        oO0OoOoO0o0Oo0Oo0o = r56 & (-2);
        byte[] r12 = Base64.decode(r1, 0);
        byte[] r26 = Base64.decode(r25, 0);
        byte[] r57 = new byte[12];
        System.arraycopy(r12, 0, r57, 0, 12);
        int r72 = r12.length - 12;
        byte[] r85 = new byte[r72];
        System.arraycopy(r12, 12, r85, 0, r72);
        Cipher r16 = Cipher.getInstance(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32338), new byte[]{59, 112, 59, 116, 59, 98, 59, 30, 59, 118, 59, 114, 59, 124, 59, 30, 59, 127, 59, 94, 59, 97, 59, 80, 59, 85, 59, 85, 59, 88, 59, 95, 59, 86}));
        r16.init(2, new SecretKeySpec(r26, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3552, new byte[]{3, -119, -127, -95, 64, -95})), new GCMParameterSpec(128, r57));
        return new JSONObject(new String(r16.doFinal(r85), r43));
    L42:
        r56 = oO0OoOoO0o0Oo0Oo0o + 42;
        goto L41
    L43:
        r56 = oO0OoOoO0o0Oo0Oo0o + 14;
        goto L41
    L44:
        r56 = ((oO0OoOoO0o0Oo0Oo0o + 164) & (-2)) + 18;
        goto L41
    L34:
        if (r17.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4345), new byte[]{29, 37, 29, 106, 29, 125, 29, 125, 29, 102, 29, 32, 29, 126, 29, 104, 29, 101, 29, 106, 29, 115, 29, 117, 29, 99, 29, 117})) == false) goto L36;
    L37:
        o0OoO0oO0oOoO0O0oO();
        this.oO0o0o0O0O0oOoOo0o = O0O0o0OoOo0oO0oO0o();
        goto L38
    L36:
        if (r17.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18593, new byte[]{9, -52, 9, -127, 9, -128, 9, -112, 9, -109, 9, -123, 9, -115, 9, -123, 9, -60, 9, -104, 9, -122, 9, -100, 9, -114, 9, -102, 9, -120})) == false) goto L38;
    L27:
        r102 = oO0OoOoO0o0Oo0Oo0o + 18;
        goto L26
    L28:
        r102 = ((oO0OoOoO0o0Oo0Oo0o + 60) & (-2)) + 28;
        goto L26
    L29:
        r102 = oO0OoOoO0o0Oo0Oo0o + 136;
        goto L26
    L30:
        r102 = oO0OoOoO0o0Oo0Oo0o + 82;
        goto L26
    L15:
        if (r15 != (-1047207517)) goto L17;
        r10 = oO0OoOoO0o0Oo0Oo0o + 150;
        goto L19
    L17:
        if (r15 == 809733148) goto L20;
        r10 = oO0OoOoO0o0Oo0Oo0o + 14;
        goto L19
    L20:
        r10 = ((oO0OoOoO0o0Oo0Oo0o + 156) & (-2)) + 238;
        goto L19
    L10:
        r112 = oO0OoOoO0o0Oo0Oo0o + 226;
        goto L9
    L11:
        r112 = ((oO0OoOoO0o0Oo0Oo0o + 96) & (-2)) + 56;
        goto L9
    }

    public String playerContent(String r11, String r12, List<String> r13) {
        int r112 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2233;
        String[] r113 = r12.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r112, new byte[]{-40, 33, 108, 112, -74, 88}));
        String r1 = r113[0];
        HashMap r2 = new HashMap();
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2732);
        String r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-95, 24, -95, 31, -95, 10, -95, 28, -95, 68, -95, 9, -95, 12, -95, 15, -95, 11, -95, 16});
        String r5 = O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(111, "鴗鴴鴢鴰鴲鴳鴽鵲鵧鵽鵠鵱鵾鴀鴽鴻鴮鴤鴿鴺鵮鴁鴘鵭鵳鵳鵮鵱鵽鵧鴓鴬鴔鵍鵌鵂鵞鴇鵊鵉鵛鵓鴱鴁鴆鴛鴑鴢鴏鴉鴣鴀鴚鵀鵙鵞鵕鵍鵓鵗鵆鵏鴯鴭鵎鵖鵔鴵鴾鵳鵵鵶鵷鴳鵗鵴鵵鵼鵻鴼鴪鵈鵠鵻鵡鵢鵩鴢鴳鴱鴰鴯鴶鴩鴴鴫鴊鴛鵫鵘鵘鵞鵎鵔鴝鴆鴃鴆鴘鴄鴂");
        r2.put(r32, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19151, r5));
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4906;
        if (r1.matches(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{94, -66, 94, -70, 94, -52, 94, -66, 94, -72, 94, -3, 94, -32, 94, -92, 94, -20, 94, -3, 94, -93, 94, -27, 94, -88, 94, -20, 94, -10, 94, -4, 94, -26, 94, -20, 94, -3, 94, -1, 94, -26, 94, -20, 94, -15, 94, -26, 94, -7, 94, -20, 94, -3, 94, -5, 94, -26, 94, -20, 94, -25, 94, -3, 94, -26, 94, -71, 94, -66, 94, -70})) == true) goto L25;
        JSONObject r14 = new JSONObject();
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23081;
        r14.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r33, new byte[]{97, 14, -80, -49, 88, 50}), r113[0]);
        int r53 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18323;
        String r34 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{98, -68, 98, -95, 98, -72, 98, -66, 98, -88, 98, -81, 98, -106, 98, -85, 98, -88, 98, -94, 98, -96});
        if (r113.length <= 1) goto L7;
        String r114 = r113[1];
    L8:
        r14.put(r34, r114);
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20004);
        String r115 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r35, new byte[]{-98, 69, 79, 84, -89, -22, -45, -92, -23, -55, 116, -123, 58, 16, -99, 88, -50, -5, 103, 32, -77, -44, -39, -4, -20, -103, -10, 21, 123, 72, 61, -18, -98, -85, 79, 74, -89, -58, 83, -85, 41, -128});
        int r54 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5241;
        JSONObject r116 = O0o0oOoOo0oOoO0o0O(r115, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r54, new byte[]{-27, -46, -27, -52, -27, -45, -27, -43}), r14.toString());
        int r15 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4390;
        JSONObject r117 = r116.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r15, new byte[]{94, -77, 94, -73, 94, -95, 94, -75}));
        int r16 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18386;
        String r122 = r117.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r16, new byte[]{-32, -2, -32, -18, -32, -2, -32, -2, -32, -17, -32, -17, -32, -41, -32, -4, -32, -12, -32, -21}), r12);
        URL r17 = new URL(r122);
        String r36 = r17.getHost();
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13534);
        JSONObject r118 = r117.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r8, new byte[]{-35, 7, 110, -46, -73, 58, 91, -55, 45, -77, -106, -103, -53, 6}));
        if (r118 == null) goto L15;
        Iterator<String> r7 = r118.keys();
    L12:
        if (r7.hasNext() == false) goto L15;
        String r82 = r7.next();
        r2.put(r82, r118.optString(r82));
    L15:
        if (this.O0OoO0OoOoOo0oO0oO.contains(r36) == false) goto L21;
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15760);
        if (r122.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r72, new byte[]{-34, 24})) == false) goto L21;
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29707;
        if (r122.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r73, new byte[]{-44, 121})) == false) goto L21;
        HashMap r119 = new HashMap(r2);
        int r74 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25601;
        String r55 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r74, new byte[]{101, 104, 101, 126, 101, 126, 101, 124, 101, 108, 101, 122, 101, 110});
        StringBuilder r75 = new StringBuilder();
        r75.append(r17.getProtocol());
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-6, 56, -6, 45, -6, 45}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14829, r75, r36);
        int r18 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15819;
        r75.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r18, new byte[]{-88, 76}));
        r119.put(r55, r75.toString());
        r1 = O0O0o0OoOo0oO0oO0o.o0o0oO0O0OoO0o0OoO(r122, r119);
    L23:
        if (r2.size() != 1) goto L25;
        int r123 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19774;
        String r1110 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r123, new byte[]{-3, -110, -2, -128, 127, 28, -65, -50, -33, -13, 111, -114, 55, -112, -101, -98, -51, -109, 102, -118});
        int r124 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24003);
        r2.put(r1110, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r124, new byte[]{62, -96, 62, -99, 62, -118, 62, -75, 62, -119, 62, -124, 62, -100, 62, -128, 62, -105}));
    L21:
        r1 = r122;
        goto L23
    L7:
        int r1111 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20096;
        r114 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1111, new byte[0]);
    L25:
        O0oOoOoO0O0O0O0o0O r1112 = new O0oOoOoO0O0O0O0o0O();
        r1112.o0OoOoOo0O0OoOoOo0(0);
        r1112.o0o0o0O0O0OoO0oOo0(r1);
        r1112.oO0o0O0O0o0o0oOo0o(r2);
        return r1112.toString();
    }

    public String searchContent(String r12, boolean r13, String r14) {
        StringBuilder r132 = new StringBuilder();
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17575);
        r132.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-17, -100, -17, -46, -17, -61, -17, -38, -17, -100, -17, -64, -17, -42, -17, -46, -17, -63, -17, -48, -17, -37, -17, -116, -17, -40, -17, -42, -17, -54, -17, -60, -17, -36, -17, -63, -17, -41, -17, -114}));
        r132.append(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r12));
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-45, -19, -45, -69, -45, -86, -45, -84, -45, -82, -45, -10}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30887), r132, r14);
        String r133 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-114, 66, -114, 8, -114, 13, -114, 9, -114, 13, -114, 16, -114, 89, -114, 86, -114, 84}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19310, r132);
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22335);
        String r15 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-52, 75, -52, 73, -52, 88});
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23584;
        JSONObject r134 = O0o0oOoOo0oOoO0o0O(r133, r15, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[0]));
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31611;
        JSONObject r135 = r134.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{-108, 117, -108, 112, -108, 101, -108, 112}));
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25967;
        JSONArray r136 = r135.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-72, 26, -72, 30, -72, 7, -72, 1}));
        ArrayList r16 = new ArrayList();
        int r23 = 0;
    L4:
        if (r23 >= r136.length()) goto L7;
        JSONObject r42 = r136.getJSONObject(r23);
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27162;
        String r62 = r42.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{71, 36, 71, 61, 71, 54, 71, 13, 71, 59, 71, 54}));
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21510;
        String r7 = r42.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r8, new byte[]{91, 11, 91, 19, 91, 27, 91, 33, 91, 23, 91, 25, 91, 22, 91, 31}));
        int r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17158);
        String r82 = r42.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r9, new byte[]{62, -99, 31, 23, 15, -36, 7, -71, 3, -118, 1, -88, -128, -114, -64, 15, 96, 82}));
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6113);
        r16.add(new oO0O0O0O0oOoO0O0Oo(r62, r7, r82, r42.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r92, new byte[]{42, 106, 42, 114, 42, 122, 42, 64, 42, 106, 42, 124, 42, 119, 42, 122, 42, 102, 42, 126, 42, 101}))));
        r23 = r23 + 1;
        goto L4
    L7:
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(r14, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(r16), 0, 0, 0);
    }

    public String searchContent(String r3, boolean r4) {
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1904);
        return searchContent(r3, r4, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{62, -52}));
    }
}
