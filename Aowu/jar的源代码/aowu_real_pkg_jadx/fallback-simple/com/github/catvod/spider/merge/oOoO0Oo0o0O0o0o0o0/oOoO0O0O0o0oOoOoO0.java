package com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0;

import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.spider.Proxy;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class oOoO0O0O0o0oOoOoO0 {
    public static final Pattern O0OoO0OoOoOo0oO0oO = null;
    public static final double[] o0OoO0oO0oOoO0O0oO = null;
    public static final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O[] oOo0Oo0oO0Oo0O0Oo0 = null;

    static {
        o0OoO0oO0oOoO0O0oO = new double[]{23.976d, 24.0d, 25.0d, 29.97d, 30.0d, 50.0d, 60.0d};
        int r4 = 2;
        oOo0Oo0oO0Oo0O0Oo0 = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O[]{new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(6, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19218, new byte[]{82, -58, -87, 78, -44, -115, 106, 112, 53, 26, 26, -95, 13, 123, 6, -107, -125, 98}), r4), new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(5, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21463, new byte[]{-28, -35, -28, -36, -28, -37, -28, -62, -28, -44, -28, -44, -28, -36, -28, -36, -28, -36}), r4)};
        O0OoO0OoOoOo0oO0oO = Pattern.compile(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21972), new byte[]{20, -79, 20, -74, 20, -83, 20, -39, 20, -58, 20, -52, 20, -65, 20, -70, 20, -58, 20, -71, 20, -49, 20, -51, 20, -58}));
    }

    public static void O0O0o0OoOo0oO0oO0o(ArrayList r5, ArrayList r6, boolean r7, String r8) {
        if (r6.isEmpty() == true) goto L18;
        if (r7 == true) goto L31;
        int r72 = r6.size();
        int r0 = 0;
    L7:
        if (r0 >= r72) goto L32;
        Object r1 = r6.get(r0);
        r0 = r0 + 1;
        String r12 = (String) r1;
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19976;
        if (r12.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{71, 43})) == true) goto L14;
        if (oO0o0O0O0o0o0oOo0o(r12) == true) goto L14;
        r12 = URI.create(r8).resolve(r12).toString();     // Catch: Exception -> L19
    L13:
        r5.add(r12);
    L14:
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13184;
        if (r12.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{48, 23})) == true) goto L16;
        r5.add(r12);
        goto L7
    L16:
        r5.add(o0o0o0OoOo0o0oO0oO(r12, r8));
        goto L7
    L32:
        return;
    L31:
        return;
    }

    public static int O0OoO0OoOoOo0oO0oO(String r4, String r5) {
        int r0 = Math.min(r4.length(), r5.length());
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r4.charAt(r1) != r5.charAt(r1)) goto L7;
        r1 = r1 + 1;
    L7:
        return r1;
    }

    public static int O0o0oOoOo0oOoO0o0O(String r6) {
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1066);
        String[] r62 = r6.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-79, -31, -79, -49, -79, -126, -79, -31, -79, -45}));
        int r0 = r62.length;
        int r12 = 0;
        int r2 = 0;
    L3:
        if (r12 >= r0) goto L8;
        String r3 = r62[r12];
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25777);
        if (r3.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{-7, -119, -7, -18, -7, -16, -7, -3, -7, -25, -7, -31, -7, -22})) == false) goto L7;
        r2 = r2 + 1;
    L7:
        r12 = r12 + 1;
        goto L3
    L8:
        return r2;
    }

    public static double O0oOoOoO0O0O0O0o0O(ArrayList r5, int r6, int r7) {
        double r0 = 0.0d;
        int r2 = 0;
    L3:
        if (r2 >= r7) goto L10;
        int r3 = (r6 - r2) - 1;
        if (r3 < 0) goto L9;
        if (r3 >= r5.size()) goto L9;
        r0 = o0o0oO0o0O0O0OoOo0((String) r5.get(r3)) + r0;
    L9:
        r2 = r2 + 2;
        goto L3
    L10:
        return r0;
    }

    public static ArrayList o0O0oO0O0oO0O0o0Oo(String[] r8, String r9, boolean r10) {
        ArrayList r0 = new ArrayList();
        int r1 = r8.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L25;
        String r3 = r8[r2];
        String r4 = r3.trim();
        if (TextUtils.isEmpty(r4) == true) goto L24;
        if (TextUtils.isEmpty(r4) == true) goto L20;
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17705);
        if (r4.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, new byte[]{16, -57})) == true) goto L20;
        if (r10 == false) goto L13;
    L26:
        r4 = URI.create(r9).resolve(r4).toString();     // Catch: Exception -> L16
    L17:
        if (r10 == false) goto L19;
        r4 = oOoO0O0O0o0oOoOoO0(r4);
    L19:
        r0.add(r4);
        goto L24
    L13:
        if (oO0o0O0O0o0o0oOo0o(r4) == false) goto L26;
    L20:
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32280;
        if (r4.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{77, 20})) == false) goto L23;
        r0.add(o0o0o0OoOo0o0oO0oO(r3, r9));
        goto L24
    L23:
        r0.add(r3);
    L24:
        r2 = r2 + 1;
        goto L3
    L25:
        return r0;
    }

    public static void o0OoO0o0Oo0o0o0OoO(ArrayList r2, int r3) {
        int r0 = r2.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        if (((oO0o0O0O0o0o0oOo0o) r2.get(r0)).O0o0oOoOo0oOoO0o0O != r3) goto L7;
        r2.remove(r0);
    L7:
        r0 = r0 - 1;
        goto L3
    }

    public static String o0OoO0oO0oOoO0O0oO(String r17, String[] r18) {
        int[] r3 = new int[7];
        int r4 = r18.length;
        int r6 = 0;
    L3:
        double[] r8 = o0OoO0oO0oOoO0O0oO;
        if (r6 >= r4) goto L18;
        String r10 = r18[r6].trim();
        if (r10.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20081, new byte[]{-77, 96, -39, -28, 108, -120, 54, 60, 27, 125, 13, -44, -122, -117, -61, 92})) == false) goto L17;
        double r102 = o0o0oO0o0O0O0OoOo0(r10);
        if (Double.isNaN(r102) == true) goto L17;
        int r7 = 0;
    L12:
        if (r7 >= 7) goto L17;
        if (Math.abs((r8[r7] * r102) - Math.round(r12)) >= 0.05d) goto L16;
        r3[r7] = r3[r7] + 1;
    L16:
        r7 = r7 + 1;
    L17:
        r6 = r6 + 1;
        goto L3
    L18:
        double r103 = 24.0d;
        int r42 = 0;
        int r62 = 0;
    L19:
        if (r42 >= 7) goto L24;
        int r12 = r3[r42];
        if (r12 <= r62) goto L23;
        r103 = r8[r42];
        r62 = r12;
    L23:
        r42 = r42 + 1;
        goto L19
    L24:
        ArrayList r2 = new ArrayList();
        ArrayList r32 = new ArrayList();
        int r43 = r18.length;
        int r63 = 0;
        boolean r82 = false;
    L25:
        if (r63 >= r43) goto L54;
        String r122 = r18[r63].trim();
        if (TextUtils.isEmpty(r122) == true) goto L53;
        if (r122.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32376, new byte[]{-105, 59, -105, 93, -105, 64, -105, 76, -105, 85, -105, 43, -105, 77})) == false) goto L32;
    L52:
        r2.add(o0o0o0OoOo0o0oO0oO(r122, r17));
        goto L53
    L32:
        if (r122.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16166, new byte[]{92, -70, 46, 9, 23, 126, 11, -57, -123, -28, 66, -68, 33, 95, -112, -17, -56, 25, 100, 124, -78, 68, 89, 66, 44, -54, 22, 12})) == true) goto L52;
        if (r122.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29548, new byte[]{48, -45, -104, 61, 76, 100, -90, 74, 83, 34, -87, -33, 84, -18, -86, 53, 85, 113, -86, -54, -43, 11, 106, -29, 53, 7, -102, -19, -51, 1, -26, -8, 115, 20, 57, -2, 28, -100, 14, 37, 7, 123})) == true) goto L52;
        if (r122.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17696, new byte[]{6, 90, 6, 61, 6, 35, 6, 46, 6, 80, 6, 36, 6, 82, 6, 51, 6, 52, 6, 52, 6, 58, 6, 51, 6, 88, 6, 39, 6, 50, 6, 39, 6, 60, 6, 45, 6, 37, 6, 41, 6, 40})) == true) goto L52;
        if (r122.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10998, new byte[]{-59, 83, -59, 52, -59, 42, -59, 39, -59, 89, -59, 45, -59, 91, -59, 39, -59, 52, -59, 56, -59, 35, -59, 55, -59, 53, -59, 46, -59, 42, -59, 82, -59, 52, -59, 56, -59, 50, -59, 38})) == true) goto L52;
        if (r122.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24673), new byte[]{93, 80, 93, 55, 93, 41, 93, 36, 93, 90, 93, 46, 93, 88, 93, 49, 93, 53, 93, 62, 93, 53, 93, 49, 93, 44, 93, 42})) == true) goto L52;
        if (r122.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30174), new byte[]{50, -58, 50, -95, 50, -65, 50, -78, 50, -52, 50, -72, 50, -50, 50, -90, 50, -92, 50, -65, 50, -84, 50, -95, 50, -89, 50, -68, 50, -94, 50, -92, 50, -96, 50, -67, 50, -93, 50, -81})) == false) goto L45;
        O0O0o0OoOo0oO0oO0o(r2, r32, r82, r17);
        r32.clear();
        r32.add(r122);
        r82 = false;
        goto L53
    L45:
        r32.add(r122);
        if (r122.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8168), new byte[]{54, 103, 54, 1, 54, 28, 54, 16, 54, 13, 54, 10, 54, 2, 54, 126})) == false) goto L53;
        double r123 = o0o0oO0o0O0O0OoOo0(r122);
        if (Double.isNaN(r123) == true) goto L53;
        if (Math.abs((r123 * r103) - Math.round(r12)) <= 0.1d) goto L53;
        r82 = true;
    L53:
        r63 = r63 + 1;
        goto L25
    L54:
        O0O0o0OoOo0oO0oO0o(r2, r32, r82, r17);
        return TextUtils.join(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19198), new byte[]{-62, 11}), r2);
    }

    public static String o0o0o0OoOo0o0oO0oO(String r6, String r7) {
        if (TextUtils.isEmpty(r7) == true) goto L23;
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 318;
        if (r6.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{100, -11, 100, -14, 100, -23, 100, -99, 100, -126})) == false) goto L24;
        Matcher r62 = O0OoO0OoOoOo0oO0oO.matcher(r6);
        StringBuffer r02 = new StringBuffer();
    L9:
        if (r62.find() == false) goto L15;
        String r2 = r62.group(1);
        if (oO0o0O0O0o0o0oOo0o(r2) == true) goto L14;
        r2 = URI.create(r7).resolve(r2).toString();     // Catch: Exception -> L17
    L14:
        StringBuilder r3 = new StringBuilder();
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29261;
        r3.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{-15, 96, -15, 103, -15, 124, -15, 8, -15, 23}));
        r3.append(r2);
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26762);
        r3.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-121, -87}));
        r62.appendReplacement(r02, Matcher.quoteReplacement(r3.toString()));
        goto L9
    L15:
        r62.appendTail(r02);
        return r02.toString();
    L24:
        return r6;
    L23:
        return r6;
    }

    public static boolean o0o0o0oOoO0oOo0OoO(double r6, int r8) {
        String r62 = String.format(Locale.ROOT, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2230), new byte[]{-123, 29, -123, 22, -123, 13, -123, 94}), new Object[]{Double.valueOf(r6)});
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O[] r0 = oOo0Oo0oO0Oo0O0Oo0;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L10;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O r4 = r0[r2];
        if (r4.O0OoO0OoOoOo0oO0oO != r8) goto L9;
        if (r62.startsWith((String) r4.oOo0Oo0oO0Oo0O0Oo0) == false) goto L9;
        return true;
    L9:
        r2 = r2 + 1;
        goto L3
    L10:
        return false;
    }

    public static double o0o0oO0o0O0O0OoOo0(String r2) {
        int r0 = r2.indexOf(58) + 1;     // Catch: Exception -> L9
        int r1 = r2.indexOf(44, r0);     // Catch: Exception -> L9
        if (r1 < 0) goto L6;
        String r22 = r2.substring(r0, r1);     // Catch: Exception -> L9
    L7:
        return Double.parseDouble(r22.trim());
    L6:
        r22 = r2.substring(r0);     // Catch: Exception -> L9
    L9:
        return Double.NaN;
    }

    public static void oO0O0O0O0oOoO0O0Oo(ArrayList r1, int r2, int r3) {
        int r22 = Math.max(r2, 0);
        int r32 = Math.min(r3 + r22, r1.size());
        if (r32 <= r22) goto L6;
        r1.subList(r22, r32).clear();
        return;
    }

    public static boolean oO0o0O0O0o0o0oOo0o(String r2) {
        String r22 = r2.toLowerCase(Locale.ROOT);
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11572;
        if (r22.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{92, -102, 92, -122, 92, -122, 92, -126, 92, -56, 92, -35, 92, -35})) == true) goto L9;
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14585;
        if (r22.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{-55, 51, -55, 46, -55, 45, -55, 40, -55, 44, -55, 100, -55, 114, -55, 115})) == true) goto L11;
        return false;
    L11:
        return true;
    L9:
        return true;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String r33, String[] r34) {
        ArrayList r2 = o0O0oO0O0oO0O0o0Oo(r34, r33, false);
        ArrayList r3 = new ArrayList(r2);
        ArrayList r4 = new ArrayList();
        int r5 = r2.size();
        int r6 = 0;
    L3:
        int r7 = 2;
        if (r6 >= r5) goto L10;
        Object r8 = r2.get(r6);
        r6 = r6 + 1;
        String r82 = (String) r8;
        if (r82.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4475), new byte[]{2, -25})) == true) goto L9;
        r4.add(r82);
    L9:
        if (r4.size() < 30) goto L3;
    L10:
        HashMap r52 = new HashMap();
        int r62 = r4.size();
        int r83 = 0;
    L12:
        if (r83 >= r62) goto L23;
        Object r11 = r4.get(r83);
        r83 = r83 + 1;
        String r112 = (String) r11;
        int r10 = r112.lastIndexOf(47);
        if (r112.lastIndexOf(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11382), new byte[]{33, -117, 33, -98, 33, -98})) == (r10 - 1)) goto L18;
        if (r10 < 0) goto L18;
        String r9 = r112.substring(0, r10 + 1);
    L19:
        List r102 = (List) r52.get(r9);
        if (r102 != null) goto L22;
        r102 = new ArrayList();
        r52.put(r9, r102);
    L22:
        r102.add(r112);
    L18:
        r9 = r112;
        goto L19
    L23:
        Iterator r42 = r52.values().iterator();
        List r63 = null;
    L25:
        if (r42.hasNext() == false) goto L31;
        List r84 = (List) r42.next();
        if (r63 == null) goto L30;
        if (r84.size() <= r63.size()) goto L25;
    L30:
        r63 = r84;
        goto L25
    L31:
        if (r63 != null) goto L33;
    L36:
        String r43 = null;
    L38:
        if (TextUtils.isEmpty(r43) == false) goto L40;
        double r19 = 120.0d;
        double r22 = 40.0d;
    L122:
        ArrayList r0 = new ArrayList();
        ArrayList r32 = new ArrayList();
        double r85 = 0.0d;
        double r103 = 0.0d;
        double r26 = 0.0d;
        int r44 = 0;
        int r53 = 0;
        int r64 = 0;
        int r72 = 0;
        int r12 = 0;
        int r13 = 0;
        int r15 = 0;
    L124:
        if (r44 >= r2.size()) goto L167;
        String r14 = (String) r2.get(r44);
        int r16 = r44;
        int r24 = r53;
        int r28 = r64;
        if (r14.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6231), new byte[]{83, -39, 83, -65, 83, -94, 83, -82, 83, -77, 83, -76, 83, -68})) == false) goto L143;
        String r45 = r14.substring(8);
        int r54 = r24 + 1;
        if (r54 != 1) goto L130;
        r12 = r16;
    L130:
        int r65 = 0;
        int r242 = 0;
    L132:
        if (r65 >= r45.length()) goto L139;
        char r55 = r45.charAt(r65);
        String r27 = r45;
        if (r55 != '3') goto L136;
    L137:
        r242 = r242 + 1;
    L138:
        r65 = r65 + 1;
        r45 = r27;
        goto L132
    L136:
        if (r55 != '6') goto L138;
    L139:
        r64 = r28 + r242;
        double r46 = o0o0oO0o0O0O0OoOo0(r14);
        int r73 = r72 + 1;
        r85 = r85 + r46;
        double r104 = r103 + (((r73 * 2) + 1) * r46);
        int r47 = r16 + 1;
        if (r47 >= r2.size()) goto L167;
        r14 = (String) r2.get(r47);
        double r29 = r104;
        int r113 = r73;
        int r74 = r54;
        r26 = r46;
    L144:
        int r162 = r47;
        if (r14.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17862, new byte[]{-48, -14, -48, -108, -48, -119, -48, -123, -48, -4, -48, -119, -48, -4})) == false) goto L164;
        if (r74 <= 0) goto L149;
        r32.add(new o0o0oO0o0O0O0OoOo0(r12, r74, r85));
    L149:
        if (r74 >= 3) goto L151;
    L156:
        int r66 = r12;
    L155:
        double r48 = r29;
        if (o0o0o0oOoO0oOo0OoO(r48, r74) == false) goto L160;
    L161:
        r0.add(new oO0o0O0O0o0o0oOo0o(r66, r74, r85, 1));
        r15 = r15 + 1;
    L162:
        r85 = 0.0d;
        r103 = 0.0d;
        r53 = 0;
        r64 = 0;
        r72 = 0;
        r12 = 0;
    L165:
        r44 = r162 + 1;
        goto L124
    L160:
        if (o0o0o0oOoO0oOo0OoO(r48 - (((r113 * 2) + 1) * r26), r74) == false) goto L162;
    L151:
        if (r64 <= (r74 * 4)) goto L156;
        if (r85 >= 30.0d) goto L156;
        r66 = r12;
        r0.add(new oO0o0O0O0o0o0oOo0o(r66, r74, r85, 0));
        r13 = r13 + 1;
        goto L155
    L164:
        r53 = r74;
        r72 = r113;
        r103 = r29;
        goto L165
    L143:
        r29 = r103;
        r47 = r16;
        r64 = r28;
        r113 = r72;
        r74 = r24;
    L167:
        if (r32.size() >= 10) goto L179;
        int r49 = r32.size();
        int r56 = 0;
    L169:
        if (r56 >= r49) goto L179;
        Object r67 = r32.get(r56);
        r56 = r56 + 1;
        if (((o0o0oO0o0O0O0OoOo0) r67).O0OoO0OoOoOo0oO0oO <= r19) goto L169;
        int r410 = r32.size();
        int r57 = 0;
        int r68 = 0;
    L173:
        if (r68 >= r410) goto L180;
        Object r75 = r32.get(r68);
        r68 = r68 + 1;
        o0o0oO0o0O0O0OoOo0 r76 = (o0o0oO0o0O0O0OoOo0) r75;
        double r86 = r76.O0OoO0OoOoOo0oO0oO;
        if (r86 >= r22) goto L173;
        int r105 = r76.oOo0Oo0oO0Oo0O0Oo0;
        if (r105 <= 2) goto L173;
        r0.add(new oO0o0O0O0o0o0oOo0o(r76.o0OoO0oO0oOoO0O0oO, r105, r86, 2));
        r57 = r57 + 1;
    L180:
        int r35 = 4;
        if (r13 <= 4) goto L183;
        o0OoO0o0Oo0o0o0OoO(r0, 0);
    L183:
        if (r15 <= 4) goto L185;
        o0OoO0o0Oo0o0o0OoO(r0, 1);
    L185:
        if (r57 <= 4) goto L187;
        o0OoO0o0Oo0o0o0OoO(r0, 2);
    L187:
        HashMap r58 = new HashMap();
        int r69 = r0.size();
        int r77 = 0;
    L188:
        if (r77 >= r69) goto L190;
        Object r87 = r0.get(r77);
        r77 = r77 + 1;
        String r88 = ((oO0o0O0O0o0o0oOo0o) r87).O0OoO0OoOoOo0oO0oO;
        r58.put(r88, Integer.valueOf(((Integer) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r58, r88, 0)).intValue() + 1));
        goto L188
    L190:
        ArrayList r1 = new ArrayList();
        Iterator r59 = r58.entrySet().iterator();
    L192:
        if (r59.hasNext() == false) goto L205;
        Map.Entry r610 = (Map.Entry) r59.next();
        if (((Integer) r610.getValue()).intValue() > r35) goto L192;
        r35 = ((Integer) r610.getValue()).intValue();
        int r78 = r0.size();
        int r89 = 0;
    L196:
        if (r89 >= r78) goto L192;
        Object r92 = r0.get(r89);
        r89 = r89 + 1;
        oO0o0O0O0o0o0oOo0o r93 = (oO0o0O0O0o0o0oOo0o) r92;
        if (((String) r610.getKey()).equals(r93.O0OoO0OoOoOo0oO0oO) == false) goto L196;
        int r106 = r93.o0OoO0oO0oOoO0O0oO;
        int r114 = r1.size();
        int r122 = 0;
    L200:
        if (r122 >= r114) goto L204;
        Object r132 = r1.get(r122);
        r122 = r122 + 1;
        if (((oO0o0O0O0o0o0oOo0o) r132).o0OoO0oO0oOoO0O0oO != r106) goto L200;
    L204:
        r1.add(r93);
        goto L196
    L205:
        int r02 = r1.size() - 1;
    L206:
        if (r02 < 0) goto L212;
        oO0o0O0O0o0o0oOo0o r36 = (oO0o0O0O0o0o0oOo0o) r1.get(r02);
        int r411 = r36.oOo0Oo0oO0Oo0O0Oo0;
        if (r411 >= 20) goto L210;
        oO0O0O0O0oOoO0O0Oo(r2, r36.o0OoO0oO0oOoO0O0oO, (r411 * 2) + 1);
    L210:
        r02 = r02 - 1;
    L212:
        return TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18118), new byte[]{43, -34}), r2);
    L179:
        r57 = 0;
        goto L180
    L40:
        int r611 = r43.length();
        r19 = 120.0d;
        int r123 = String.valueOf(Math.round(r2.size() / 2.0f)).length();
        int r107 = r43.lastIndexOf(47) + 1;
        HashMap r133 = new HashMap();
        int r152 = r2.size() - 1;
        int r163 = 0;
        r22 = 40.0d;
    L41:
        if (r152 < 0) goto L58;
        String r03 = (String) r2.get(r152);
        byte[] r810 = new byte[r7];
        r810 = {x0530: FILL_ARRAY_DATA  (LINE:1329), data: [54, 35} // fill-array;
        if (r03.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18754), r810)) == true) goto L56;
        int r510 = r43.length() - 1;
        int r811 = r03.length() - 1;
        int r243 = 0;
    L46:
        if (r510 < 0) goto L51;
        if (r811 < 0) goto L51;
        if (r43.charAt(r510) != r03.charAt(r811)) goto L51;
        r243 = r243 + 1;
        r510 = r510 - 1;
        r811 = r811 - 1;
    L51:
        int r04 = Math.max(O0OoO0OoOoOo0oO0oO(r43, r03), r107);
        r133.put(Integer.valueOf(r04), Integer.valueOf(((Integer) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r133, Integer.valueOf(r04), 0)).intValue() + 1));
        int r511 = r163 + 1;
        if ((r611 - r04) <= (r123 + r243)) goto L58;
        if (r511 > 10) goto L58;
        r163 = r511;
    L56:
        r152 = r152 - 1;
        r7 = 2;
    L58:
        Iterator r05 = r133.entrySet().iterator();
        int r512 = 0;
        int r612 = 0;
    L60:
        if (r05.hasNext() == false) goto L64;
        Map.Entry r79 = (Map.Entry) r05.next();
        if (((Integer) r79.getValue()).intValue() <= r612) goto L60;
        r512 = ((Integer) r79.getKey()).intValue();
        r612 = ((Integer) r79.getValue()).intValue();
        goto L60
    L64:
        if (r512 <= 0) goto L122;
        if ((r512 - r107) <= 6) goto L69;
        r512 = r512 - 1;
    L69:
        double r108 = 0.0d;
        String r06 = null;
        int r613 = 0;
        int r710 = 0;
        int r812 = 0;
        int r94 = 0;
    L71:
        if (r613 >= r2.size()) goto L93;
        String r124 = (String) r2.get(r613);
        if (r124.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27571, new byte[]{14, -108, 14, -13, 14, -19, 14, -32, 14, -6, 14, -4, 14, -9})) == false) goto L76;
        r94 = r94 + 2;
    L76:
        if (r124.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15844), new byte[]{28, 39})) == true) goto L92;
        if (O0OoO0OoOoOo0oO0oO(r43, r124) >= r512) goto L81;
        r812 = r812 + 2;
        r710 = r613;
        goto L92
    L81:
        double r125 = O0oOoOoO0O0O0O0o0O(r2, r710, r812);
        if (r94 == (r812 + 2)) goto L84;
    L91:
        r710 = 0;
        r812 = 0;
        r94 = 0;
        goto L92
    L84:
        if (r812 <= 2) goto L91;
        if (r125 >= 40.0d) goto L91;
        r108 = r108 + r125;
        String r614 = (String) r2.get(r710);
        if (TextUtils.isEmpty(r06) == false) goto L90;
        r06 = r614;
    L90:
        r613 = r710 - r812;
        oO0O0O0O0oOoO0O0Oo(r2, r613 + 1, r812);
    L92:
        r613 = r613 + 1;
        goto L71
    L93:
        double r126 = O0oOoOoO0O0O0O0o0O(r2, r710, r812);
        if (r94 != r812) goto L104;
        if (r812 <= 2) goto L104;
        if (r126 >= 40.0d) goto L104;
        r108 = r108 + r126;
        String r615 = (String) r2.get(r710);
        if (TextUtils.isEmpty(r06) == false) goto L102;
        r06 = r615;
    L102:
        oO0O0O0O0oOoO0O0Oo(r2, (r710 - r812) + 1, r812);
    L104:
        if (r108 <= 120.0d) goto L107;
        r2.clear();
        r2.addAll(r3);
        goto L122
    L107:
        if (r108 > 0.0d) goto L109;
    L120:
        if (r108 <= 0.0d) goto L122;
    L109:
        if (TextUtils.isEmpty(r06) == true) goto L120;
        if (TextUtils.isEmpty(r43) == true) goto L120;
        String r813 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13283), new byte[]{-31, -94, -16, -120, -8, 24, 124, 76, -66, 50, -33, 78, -17, -32, 119, -90, -69, -113, 93, -124});     // Catch: Exception -> L119
        StringBuilder r95 = new StringBuilder(125);     // Catch: Exception -> L119
        r95.append("촿\ue6d6\uf326秇벻帇꽔ힵ\uebf8\uf5c8竃㵙麔켉柆㎹ᦏ貚옍捎ㆾᢁ谳옓挨ㆼᣨ豓䘊⌸釛䢯ꐍ切⤬钷䩦ꕛ劧ꥼ풍橲㕨髤촺\ue6c9\uf337秾벱\ude08潾럳\udbb9\uedc9盆㭊鶋컰杜㎁駻䳅☽፳觉쒃戫넟墹Ⱐᙏ\u0b78藬䋤ꄥ탔栻둇\uda79\ued22皥㬁᷉ຢ܇ϙƿ胂䁇\u200f逥젠搷㈭餱첮晰㌀駃䲩ꘂ卓ꧫ咥⩉ᔆપջʈŠ肟쁴\ue06f灱㡭鰪丳✵鎸䧮ⓐ鉞줈撲㉾");     // Catch: Exception -> L119
        String r07 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0oOo0OoO0oOo0oOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0O0OoO0oOo0O0o0O0(r06, Collections.singletonMap(r813, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8832), r95.toString()))));     // Catch: Exception -> L119
        if (TextUtils.isEmpty(r07) == true) goto L120;
        if (O0OoO0OoOoOo0oO0oO(r43, r07) < r512) goto L120;
        r2.clear();
        r2.addAll(r3);
        goto L122
    L33:
        if (r63.isEmpty() == true) goto L36;
        r43 = (String) r63.get(0);
        goto L38
    }

    public static String oOoO0O0O0o0oOoOoO0(String r4) {
        StringBuilder r0 = new StringBuilder();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15927;
        r0.append(Proxy.getProxyUrlDo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{83, -39, 83, -3, 83, -9, 83, -88, 83, -23, 83, -91})));
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-364);
        r0.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{42, -100, 42, -50, 42, -54, 42, -43, 42, -125}));
        byte[] r42 = r4.getBytes(StandardCharsets.UTF_8);
        String[] r12 = oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
        r0.append(Base64.encodeToString(r42, 10));
        return r0.toString();
    }
}
