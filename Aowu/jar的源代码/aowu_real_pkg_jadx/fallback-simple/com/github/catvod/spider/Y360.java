package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0oO0oOoOoOoO0oO0O;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0oOoOo0oOoO0o0o0O;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoO0O0o0OoOoOoO;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0oO0O0O0oO0O0;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Y360 extends Spider {
    public static int o0o0o0oOoO0oOo0OoO = 2051239680;
    public final String O0OoO0OoOoOo0oO0oO;
    public final String O0o0oOoOo0oOoO0o0O;
    public String O0oOoOoO0O0O0O0o0O;

    public Y360() {
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6334);
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-123, 120, -123, 100, -123, 100, -123, 96, -123, 99, -123, 42, -123, 63, -123, 63, -123, 103, -123, 103, -123, 103, -123, 62, -123, 35, -123, 38, -123, 32, -123, 123, -123, 113, -123, 126, -123, 62, -123, 115, -123, 127, -123, 125});
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26109);
        this.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{122, -61, 122, -33, 122, -33, 122, -37, 122, -40, 122, -111, 122, -124, 122, -124, 122, -54, 122, -37, 122, -62, 122, -123, 122, -36, 122, -50, 122, -55, 122, -123, 122, -104, 122, -99, 122, -101, 122, -64, 122, -54, 122, -59, 122, -123, 122, -56, 122, -60, 122, -58});
    }

    public static String O0O0o0OoOo0oO0oO0o(JSONObject r9, String r10, boolean r11) {
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30805;
        JSONObject r1 = r9.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-47, 23, -47, 27, -47, 24, -47, 16, -47, 2, -47, 26, -47, 20, -47, 20, -47, 10, -47, 30, -47, 21, -47, 17}));
        if (r11 == false) goto L6;
        if (r1 == null) goto L6;
        JSONArray r22 = r1.optJSONArray(r10);
    L7:
        if (r22 != null) goto L10;
        if (r1 == null) goto L10;
        r22 = r1.optJSONArray(r10);
    L10:
        if (r22 != null) goto L12;
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-988);
        r22 = r9.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{-64, -65, 96, 8, 48, 80, 24, 122, 12, 120, -122, 106, -61, 119, -31, -28, -16, -80, 120, 9, -68, 67, -34, 119, -17, 104, 119, -29}));
    L12:
        int r92 = 0;
        if (r22 != null) goto L15;
    L74:
        int r102 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14802);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r102, new byte[0]);
    L15:
        if (r22.length() == 0) goto L74;
        StringBuilder r103 = new StringBuilder();
    L19:
        if (r92 >= r22.length()) goto L73;
        JSONObject r13 = r22.optJSONObject(r92);
        if (r13 != null) goto L34;
        int r14 = o0o0o0oOoO0oOo0OoO;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r14, 8, 7, 1, r14) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L71;
        switch((653647646 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -2068293347: goto L32;
            case -826080002: goto L31;
            case -762292475: goto L30;
            case 653647646: goto L29;
            case 1991434371: goto L28;
            default: goto L26;
        };
    L26:
        int r15 = o0o0o0oOoO0oOo0OoO + 26;
    L27:
        o0o0o0oOoO0oOo0OoO = r15 & (-2);
        goto L71
    L28:
        r15 = o0o0o0oOoO0oOo0OoO;
        goto L27
    L29:
        r15 = o0o0o0oOoO0oOo0OoO + 134;
        goto L27
    L30:
        r15 = o0o0o0oOoO0oOo0OoO + 126;
        goto L27
    L31:
        r15 = ((o0o0o0oOoO0oOo0OoO + 104) & (-2)) + 24;
        goto L27
    L32:
        r15 = o0o0o0oOoO0oOo0OoO + 144;
    L71:
        r92 = r92 + 1;
        goto L19
    L34:
        if (r11 == false) goto L45;
        int r7 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8026);
        String r72 = r13.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{74, -117, 74, -105, 74, -102, 74, -126, 74, -105, 74, -110, 74, -107, 74, -112, 74, -92, 74, -107, 74, -114, 74, -106}));
        int r8 = o0o0o0oOoO0oOo0OoO;
        if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r8, 2, 7, 1, r8) != 0) goto L47;
        switch((529144882 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -2057419064: goto L44;
            case -1570000177: goto L43;
            case 239817390: goto L42;
            case 529144882: goto L41;
            default: goto L39;
        };
    L39:
        int r4 = o0o0o0oOoO0oOo0OoO + 250;
    L40:
        o0o0o0oOoO0oOo0OoO = r4 & (-2);
        goto L47
    L41:
        r4 = o0o0o0oOoO0oOo0OoO + 80;
        goto L40
    L42:
        r4 = ((o0o0o0oOoO0oOo0OoO + 108) & (-2)) + 20;
        goto L40
    L43:
        r4 = ((o0o0o0oOoO0oOo0OoO + 108) & (-2)) + 90;
        goto L40
    L44:
        r4 = ((o0o0o0oOoO0oOo0OoO + 118) & (-2)) + 222;
    L47:
        if (TextUtils.isEmpty(r72) == false) goto L62;
        if (r11 == false) goto L61;
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23782);
        String r3 = r13.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{113, -82, 113, -95, 113, -83, 113, -91}));
        if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) goto L52;
    L60:
        r72 = r3;
        goto L62
    L52:
        switch((1749165640 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case 776226923: goto L59;
            case 1036847628: goto L58;
            case 1599758412: goto L57;
            case 1749165640: goto L56;
            case 2055174998: goto L55;
            default: goto L53;
        };
    L53:
        int r43 = o0o0o0oOoO0oOo0OoO + 210;
    L54:
        o0o0o0oOoO0oOo0OoO = r43 & (-2);
        goto L60
    L55:
        r43 = ((o0o0o0oOoO0oOo0OoO + 142) & (-2)) + 16;
        goto L54
    L56:
        r43 = o0o0o0oOoO0oOo0OoO + 114;
        goto L54
    L57:
        r43 = o0o0o0oOoO0oOo0OoO + 2;
        goto L54
    L58:
        r43 = ((o0o0o0oOoO0oOo0OoO + 108) & (-2)) + 134;
        goto L54
    L59:
        r43 = ((o0o0o0oOoO0oOo0OoO + 190) & (-2)) + 144;
        goto L54
    L61:
        int r44 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22880;
        r3 = r13.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r44, new byte[]{-102, 113, -102, 108, -102, 98, -102, 123, -102, 105, -102, 109, -102, 105, -102, 109, -102, 86, -102, 102, -102, 126, -102, 103}));
    L62:
        int r45 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20537);
        String r16 = r13.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r45, new byte[]{10, 12, -123, 78, -62, -14}));
        if (TextUtils.isEmpty(r72) == true) goto L71;
        if (TextUtils.isEmpty(r16) == false) goto L68;
        o0o0o0oOoO0oOo0OoO = 12;
        goto L71
    L68:
        if (r103.length() <= 0) goto L70;
        int r46 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26822);
        r103.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r46, new byte[]{31, -28}));
    L70:
        r103.append(oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(r72));
        int r47 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8856);
        r103.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r47, new byte[]{-100, 120}));
        r103.append(oOo0Oo0oO0Oo0O0Oo0(r16));
        goto L71
    L45:
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25662);
        r72 = r13.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r73, new byte[]{21, 33, -118, -58, -59, 62, -30, -52}));
        goto L47
    L73:
        return r103.toString();
    L6:
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12586);
        r22 = r9.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{-124, -77, -124, -78, -124, -79, -124, -74, -124, -94, -124, -69, -124, -93, -124, -78, -124, -89, -124, -66, -124, -92, -124, -72, -124, -77, -124, -78}));
        goto L7
    }

    public static oO0Oo0oO0O0O0oO0O0 O0OoO0OoOoOo0oO0oO(String r5, JSONObject r6) {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17425;
        JSONObject r0 = r6.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{127, 117, 127, 105, 127, 100, 127, 124, 127, 105, 127, 108, 127, 107, 127, 110, 127, 118, 127, 97, 127, 96, 127, 113, 127, 100, 127, 108, 127, 105}));
        if (r0 != null) goto L6;
        int r02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23722;
        return new oO0Oo0oO0O0O0oO0O0(r5, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r02, new byte[0]));
    L6:
        JSONObject r03 = r0.optJSONObject(r5);
        if (r03 != null) goto L10;
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9948;
        return new oO0Oo0oO0O0O0oO0O0(r5, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[0]));
    L10:
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23672;
        String r05 = oOo0Oo0oO0Oo0O0Oo0(r03.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{-77, 49, 89, -49, 44, -77, 22, 11, 11, 64, -123, -10, -62, -71, -31, 57, 112, -58, 56, 43, 28, 64})));
        if (TextUtils.isEmpty(r05) == false) goto L14;
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27745);
        return new oO0Oo0oO0O0O0oO0O0(r5, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[0]));
    L14:
        StringBuilder r2 = new StringBuilder();
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7141;
        r2.append(r6.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{-56, 58, -56, 39, -56, 58, -56, 34, -56, 43})));
        return new oO0Oo0oO0O0O0oO0O0(r5, O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{-107, 76}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24699, r2, r05));
    }

    public static String O0o0oOoOo0oOoO0o0O(String r8) {
        switch(((-168366239) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1715264983: goto L9;
            case -628017775: goto L7;
            case -168366239: goto L8;
            case 716564618: goto L7;
            case 1060562031: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = o0o0o0oOoO0oOo0OoO + 48;
    L5:
        o0o0o0oOoO0oOo0OoO = r0 & (-2);
        if (TextUtils.isEmpty(r8) == false) goto L21;
        byte[] r82 = new byte[0];
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30602);
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1617496062;
        if (r2 == 394067480) goto L18;
        if (r2 == 1617496062) goto L17;
        int r1 = o0o0o0oOoO0oOo0OoO + 230;
    L16:
        o0o0o0oOoO0oOo0OoO = r1 & (-2);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r02, r82);
    L17:
        r1 = o0o0o0oOoO0oOo0OoO + 156;
        goto L16
    L18:
        r1 = ((o0o0o0oOoO0oOo0OoO + 2) & (-2)) + 136;
        goto L16
    L21:
        byte[] r03 = {14, -112};
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9062);
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-311626940);
        if (r3 == (-386943461)) goto L30;
        if (r3 != (-311626940)) goto L25;
        int r32 = o0o0o0oOoO0oOo0OoO + 10;
    L27:
        o0o0o0oOoO0oOo0OoO = r32 & (-2);
        String r04 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, r03);
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1025307824;
        if (r23 == 278626777) goto L37;
        if (r23 == 1025307824) goto L36;
        int r24 = o0o0o0oOoO0oOo0OoO + 168;
    L35:
        o0o0o0oOoO0oOo0OoO = r24 & (-2);
        if (r8.startsWith(r04) == false) goto L51;
        byte[] r05 = {1, 42};
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26177);
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-126205953);
        if (r25 == (-1147710843)) goto L49;
        if (r25 != (-126205953)) goto L44;
        int r26 = o0o0o0oOoO0oOo0OoO + 182;
    L46:
        o0o0o0oOoO0oOo0OoO = r26 & (-2);
        r8 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, r05).concat(r8);
        goto L51
    L44:
        if (r25 == 212184652) goto L47;
        r26 = o0o0o0oOoO0oOo0OoO + 48;
        goto L46
    L47:
        r26 = ((o0o0o0oOoO0oOo0OoO + 242) & (-2)) + 220;
        goto L46
    L49:
        r26 = o0o0o0oOoO0oOo0OoO + 202;
    L51:
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11788;
        if (r8.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{-2, 117, -1, 122, 127, -13, 63, -77})) == false) goto L54;
        return r8;
    L54:
        switch((670753177 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1274675603: goto L60;
            case -877035725: goto L59;
            case 670753177: goto L58;
            case 1251336893: goto L57;
            default: goto L55;
        };
    L55:
        int r06 = o0o0o0oOoO0oOo0OoO + 136;
    L56:
        o0o0o0oOoO0oOo0OoO = r06 & (-2);
        int r07 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12532);
        String r08 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r07, new byte[]{-15, 20, -8, -54, -4, 43, -2, 95, 127, 100});
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2021524300);
        if (r14 != (-2021524300)) goto L64;
        int r15 = o0o0o0oOoO0oOo0OoO + 198;
    L68:
        o0o0o0oOoO0oOo0OoO = r15 & (-2);
        switch(((-1860154168) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1860154168: goto L80;
            case -667971798: goto L79;
            case 787870807: goto L78;
            case 1308316828: goto L77;
            case 2074768618: goto L76;
            default: goto L74;
        };
    L74:
        int r16 = o0o0o0oOoO0oOo0OoO + 142;
    L75:
        o0o0o0oOoO0oOo0OoO = r16 & (-2);
        return r08.concat(r8);
    L76:
        r16 = ((o0o0o0oOoO0oOo0OoO + 196) & (-2)) + 212;
        goto L75
    L77:
        r16 = o0o0o0oOoO0oOo0OoO + 64;
        goto L75
    L78:
        r16 = o0o0o0oOoO0oOo0OoO + 136;
        goto L75
    L79:
        r16 = o0o0o0oOoO0oOo0OoO + 68;
        goto L75
    L80:
        r16 = o0o0o0oOoO0oOo0OoO + 166;
        goto L75
    L64:
        if (r14 != (-1643826749)) goto L66;
        r15 = o0o0o0oOoO0oOo0OoO + 186;
        goto L68
    L66:
        if (r14 == (-1595878648)) goto L69;
        r15 = o0o0o0oOoO0oOo0OoO + 50;
        goto L68
    L69:
        r15 = o0o0o0oOoO0oOo0OoO + 12;
        goto L68
    L57:
        r06 = o0o0o0oOoO0oOo0OoO + 10;
        goto L56
    L58:
        r06 = o0o0o0oOoO0oOo0OoO + 186;
        goto L56
    L59:
        r06 = o0o0o0oOoO0oOo0OoO + 116;
        goto L56
    L60:
        r06 = o0o0o0oOoO0oOo0OoO + 114;
        goto L56
    L36:
        r24 = o0o0o0oOoO0oOo0OoO + 138;
        goto L35
    L37:
        r24 = o0o0o0oOoO0oOo0OoO + 50;
        goto L35
    L25:
        if (r3 == 1740105057) goto L28;
        r32 = o0o0o0oOoO0oOo0OoO + 8;
        goto L27
    L28:
        r32 = o0o0o0oOoO0oOo0OoO + 70;
        goto L27
    L30:
        r32 = ((o0o0o0oOoO0oOo0OoO + 186) & (-2)) + 208;
        goto L27
    L6:
        r0 = o0o0o0oOoO0oOo0OoO + 240;
        goto L5
    L7:
        r0 = o0o0o0oOoO0oOo0OoO + 82;
        goto L5
    L8:
        r0 = o0o0o0oOoO0oOo0OoO + 132;
        goto L5
    L9:
        r0 = o0o0o0oOoO0oOo0OoO + 214;
        goto L5
    }

    public static String o0OoO0oO0oOoO0O0oO(JSONArray r5) {
        switch((1860799210 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -882630163: goto L9;
            case 389684899: goto L8;
            case 939248956: goto L7;
            case 1860799210: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = o0o0o0oOoO0oOo0OoO + 238;
    L5:
        o0o0o0oOoO0oOo0OoO = r0 & (-2);
        int r02 = 0;
        if (r5 != null) goto L14;
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5828);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[0]);
    L14:
        StringBuilder r1 = new StringBuilder();
    L16:
        if (r02 >= r5.length()) goto L31;
        if (r02 <= 0) goto L20;
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24291;
        r1.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{-101, -94}));
    L20:
        r1.append(r5.optString(r02));
        r02 = r02 + 1;
        o0o0o0oOoO0oOo0OoO = 2;
        if ((13 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L16;
        switch(((-861830827) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1643040564: goto L29;
            case -861830827: goto L28;
            case -288225341: goto L27;
            case 1813527487: goto L26;
            default: goto L24;
        };
    L24:
        int r2 = o0o0o0oOoO0oOo0OoO + 128;
    L25:
        o0o0o0oOoO0oOo0OoO = r2 & (-2);
        goto L16
    L26:
        r2 = ((o0o0o0oOoO0oOo0OoO + 238) & (-2)) + 66;
        goto L25
    L27:
        r2 = o0o0o0oOoO0oOo0OoO + 246;
        goto L25
    L28:
        r2 = o0o0o0oOoO0oOo0OoO + 104;
        goto L25
    L29:
        r2 = ((o0o0o0oOoO0oOo0OoO + 60) & (-2)) + 4;
        goto L25
    L31:
        return r1.toString();
    L6:
        r0 = o0o0o0oOoO0oOo0OoO + 216;
        goto L5
    L7:
        r0 = o0o0o0oOoO0oOo0OoO + 74;
        goto L5
    L8:
        r0 = ((o0o0o0oOoO0oOo0OoO + 54) & (-2)) + 222;
        goto L5
    L9:
        r0 = o0o0o0oOoO0oOo0OoO + 242;
        goto L5
    }

    public static ArrayList o0o0o0oOoO0oOo0OoO(JSONObject r4) {
        ArrayList r0 = new ArrayList();
        Iterator<String> r42 = r4.keys();
    L4:
        if (r42.hasNext() == false) goto L20;
        String r1 = r42.next();
        if (TextUtils.isEmpty(r1) == true) goto L9;
        r0.add(r1);
    L9:
        if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L4;
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2141319277;
        if (r12 != (-129729244)) goto L13;
        int r13 = o0o0o0oOoO0oOo0OoO + 70;
    L16:
        o0o0o0oOoO0oOo0OoO = r13 & (-2);
        goto L4
    L13:
        if (r12 == 85103388) goto L18;
        if (r12 == 2141319277) goto L17;
        r13 = o0o0o0oOoO0oOo0OoO + 64;
        goto L16
    L17:
        r13 = o0o0o0oOoO0oOo0OoO + 102;
        goto L16
    L18:
        r13 = o0o0o0oOoO0oOo0OoO + 50;
        goto L16
    L20:
        return r0;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10401;
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[0]);
    L6:
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8379;
        if (r5.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{85, 80, 85, 71, 85, 94, 85, 65, 85, 88, 85, 2})) == false) goto L14;
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8882;
        if (r5.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{69, 82, 69, 76, 69, 66, 69, 26})) == false) goto L14;
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30322;
        int r02 = r5.indexOf(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-84, 92, 86, 79, 43, 123, 21, -23, -118, -94, 69, 17}));
        if (r02 == (-1)) goto L14;
        return r5.substring(0, r02);
    L14:
        int r03 = r5.indexOf(63);
        if (r03 != (-1)) goto L32;
        o0o0o0oOoO0oOo0OoO = 38;
        if ((31 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L30;
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 224860474;
        if (r04 == (-1455874013)) goto L29;
        if (r04 != 224860474) goto L22;
        o0o0o0oOoO0oOo0OoO = (o0o0o0oOoO0oOo0OoO + 78) & (-2);
        return r5;
    L22:
        if (r04 == 1887108094) goto L25;
        o0o0o0oOoO0oOo0OoO = (o0o0o0oOoO0oOo0OoO + 48) & (-2);
        return r5;
    L25:
        o0o0o0oOoO0oOo0OoO = (((o0o0o0oOoO0oOo0OoO + 88) & (-2)) + 224) & (-2);
        return r5;
    L29:
        o0o0o0oOoO0oOo0OoO = (o0o0o0oOoO0oOo0OoO + 158) & (-2);
    L30:
        return r5;
    L32:
        return r5.substring(0, r03);
    }

    public final O0oO0oOoOoOoO0oO0O O0oOoOoO0O0O0O0o0O(int r6, int r7, String r8, String r9, String r10, String r11) {
        HashMap r1 = new HashMap();     // Catch: Exception -> L13
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3890);     // Catch: Exception -> L13
        r1.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-112, -97, -112, -100, -112, -118}), r8);     // Catch: Exception -> L13
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16535;     // Catch: Exception -> L13
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{119, -29, 119, -18}), r9);     // Catch: Exception -> L13
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29764;     // Catch: Exception -> L13
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, new byte[]{-27, 67, -27, 89, -27, 68, -27, 85}), r10);     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r11) == false) goto L6;
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28410);     // Catch: Exception -> L13
        r1.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r24, new byte[]{-44, 84, -22, 103, -11, 104, 122, -10, -67, 54}), String.valueOf(r6));     // Catch: Exception -> L13
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20117;     // Catch: Exception -> L13
        r1.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r92, new byte[]{103, -66, 103, -76, 103, -67}), String.valueOf(r7));     // Catch: Exception -> L13
    L7:
        StringBuilder r62 = new StringBuilder();     // Catch: Exception -> L13
        r62.append(this.O0o0oOoOo0oOoO0o0O);     // Catch: Exception -> L13
        int r93 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28083;     // Catch: Exception -> L13
        r62.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r93, new byte[]{-32, -82, -16, 54, 120, 17, -68, 63, 94, 108, -81, 97, -41, -10, 107, -96, -75, -119, -38, -100}));     // Catch: Exception -> L13
        JSONObject r72 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r62.toString(), r1, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0OoO0OoOoOo0oO0oO)));     // Catch: Exception -> L13
        int r82 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30312;     // Catch: Exception -> L13
        JSONObject r63 = r72.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{-65, 124, -65, 121, -65, 108, -65, 121}));     // Catch: Exception -> L13
        if (r63 != null) goto L12;
        int r83 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30367);     // Catch: Exception -> L13
        return new O0oO0oOoOoOoO0oO0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r83, new byte[0]));
    L12:
        return new O0oO0oOoOoOoO0oO0O(O0O0o0OoOo0oO0oO0o(r63, r10, TextUtils.isEmpty(r11)));
    L6:
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19313;     // Catch: Exception -> L13
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r64, new byte[]{-80, 2, -80, 30, -80, 26, -80, 9}), r11);     // Catch: Exception -> L13
    L13:
        int r73 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-222);
        return new O0oO0oOoOoOoO0oO0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r73, new byte[0]));
    }

    public String categoryContent(String r11, String r12, boolean r13, HashMap<String, String> r14) {
        HashMap r132 = new HashMap();
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26264;
        r132.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{79, -86, 79, -88, 79, -67, 79, -96, 79, -83}), r11);
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8024);
        r132.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{86, -123, 86, -108, 86, -110, 86, -112, 86, -101, 86, -102}), r12);
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26255);
        String r03 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-99, -83, -99, -66, -99, -79, -99, -76});
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26439);
        r132.put(r03, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{111, -125, 55, -103, 27, -110, -115, -107, -58, -105, 99, 16, 49, -53}));
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28843);
        String r05 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{-39, -21, -39, -16, -39, -32, -39, -2});
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25001);
        r132.put(r05, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-52, -117, -52, -116}));
        r132.putAll(r14);
        StringBuilder r142 = new StringBuilder();
        r142.append(this.O0o0oOoOo0oOoO0o0O);
        JSONObject r143 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{94, -91, -81, 51, 87, -109, -85, -2, -43, -114, 106, -99, 53, 22, 26, -55, 13, 59, 6, -35, 3, 120, 1, -57, -128, -68, 64, 25, 32, 65}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32133, r142), r132, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0OoO0OoOoOo0oO0oO)));
        int r133 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27446;
        JSONObject r122 = r143.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r133, new byte[]{4, 87, 4, 83, 4, 69, 4, 81}));
        int r144 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32709;
        JSONArray r123 = r122.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r144, new byte[]{-10, -124, -10, -121, -10, -99, -10, -125, -10, -120, -10, -97}));
        ArrayList r134 = new ArrayList();
        int r06 = 0;
    L4:
        if (r06 >= r123.length()) goto L17;
        JSONObject r42 = r123.getJSONObject(r06);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r52 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        StringBuilder r6 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r11);
        int r8 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23303);
        r6.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r8, new byte[]{-86, 35, -86, 34}));
        int r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27187;
        r6.append(r42.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{21, 18, 21, 31})));
        r52.OoO0oOoO0O0Oo0oO0o(r6.toString());
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26347);
        r52.oO0o0o0O0O0oOoOo0o(r42.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, new byte[]{67, 82, 33, -6, -112, -67, 72, 8, 36, 87})));
        int r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4071);
        r52.o0Oo0o0O0o0o0o0O0o(O0o0oOoOo0oOoO0o0O(r42.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r72, new byte[]{123, -86, 61, -117, 30, -124, -113, 28, -57, -50}))));
        int r73 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28662);
        if (r42.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r73, new byte[]{120, -116, 120, -120, 120, -110, 120, -108, 120, -101, 120, -109})) == false) goto L11;
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32301;
        String r63 = r42.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[]{61, 56, 61, 61, 61, 36, 61, 35, 61, 43, 61, 34}));
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22368;
        if (r63.equals(r42.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r9, new byte[]{-114, 38, -114, 61, -114, 38, -114, 51, -114, 62}))) == false) goto L10;
        int r43 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30397;
        String r44 = r63.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r43, new byte[]{-125, 10, 68, -92}));
    L15:
        r52.oO0oO0oOo0oO0oO0Oo(r44);
        r134.add(r52);
        r06 = r06 + 1;
        goto L4
    L10:
        StringBuilder r45 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-82, 82, -83, 22, 73, 85}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8568, r45, r63);
        r44 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{74, -49}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10796, r45);
        goto L15
    L11:
        int r83 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23979);
        if (r42.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r83, new byte[]{-12, -74, -12, -94, -12, -89})) == false) goto L14;
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26557);
        r44 = r42.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r64, new byte[]{-8, -101, -8, -114, -8, -120}));
        goto L15
    L14:
        int r65 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19707;
        r44 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r65, new byte[0]);
        goto L15
    L17:
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r134);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v69, types: [java.util.ArrayList] */
    public String detailContent(List<String> r17) {
        String r0 = r17.get(0);
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7348);
        String[] r02 = r0.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{-121, 25, -121, 24}));
        HashMap r3 = new HashMap();
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19127);
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-37, -109, -37, -112, -37, -122}), r02[0]);
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4327);
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{59, 50, 59, 63}), r02[1]);
        StringBuilder r2 = new StringBuilder();
        r2.append(this.O0o0oOoOo0oOoO0o0O);
        JSONObject r32 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-82, 93, -82, 4, -82, 67, -82, 93, -82, 22, -82, 23, -82, 6, -82, 19, -82, 27, -82, 30}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7637, r2), r3, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0OoO0OoOoOo0oO0oO)));
        int r43 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17293);
        final JSONObject r9 = r32.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r43, new byte[]{-90, -68, -90, -72, -90, -82, -90, -70}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r10 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int r33 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16462;
        r10.o0Oo0o0O0o0o0o0O0o(O0o0oOoOo0oOoO0o0O(r9.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[]{-59, 49, -59, 54, -59, 60, -59, 49, -59, 61, -59, 36, -59, 55, -59, 32}))));
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24157);
        r10.oO0o0o0O0O0oOoOo0o(r9.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{27, 71, 27, 91, 27, 69, 27, 92, 27, 82})));
        int r34 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22157);
        r10.o0O0oO0O0oO0O0o0Oo(r9.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r34, new byte[]{-77, -106, -77, -106, -77, -125, -77, -110, -77, -124, -77, -98, -77, -124, -77, -127, -77, -109, -77, -108, -77, -106})));
        int r35 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10263);
        r10.o0o0o0O0O0OoO0oOo0(r9.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r35, new byte[]{-7, -27, -7, -31, -7, -11, -7, -14, -7, -16, -7, -28, -7, -10})));
        int r36 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17138;
        r10.o0OoO0o0Oo0o0o0OoO(o0OoO0oO0oOoO0O0oO(r9.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r36, new byte[]{-65, -118, -65, -120, -65, -97, -65, -124, -65, -103}))));
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17419;
        r10.o0o0o0OoOo0o0oO0oO(o0OoO0oO0oOoO0O0oO(r9.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, new byte[]{75, 126, 75, 109, 75, 122, 75, 126}))));
        int r37 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23323;
        r10.o0OoOoOo0O0OoOoOo0(o0OoO0oO0oOoO0O0oO(r9.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r37, new byte[]{116, 85, 116, 88, 116, 67, 116, 84, 116, 82, 116, 69, 116, 94, 116, 67}))));
        int r38 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 622;
        r10.oO0o0O0oOoOoO0OoOo(o0OoO0oO0oOoO0O0oO(r9.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r38, new byte[]{-35, -44, -35, -41, -35, -51, -35, -45, -35, -40, -35, -33, -35, -34, -35, -54, -35, -44, -35, -41, -35, -36, -35, -64, -35, -52}))));
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15905);
        JSONObject r11 = r9.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r24, new byte[]{-91, 122, 82, -31, -87, 42, -44, -42, 106, 33, -75, 65, 90, -6, -83, 44, -42, -54}));
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5454;
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r25, new byte[]{-95, -76}).equals(r02[0]) == false) goto L14;
        ?? r26 = new ArrayList();
        int r39 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15667;
        JSONObject r310 = r9.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r39, new byte[]{88, -18, 88, -6, 88, -1}));
        if (r310 == null) goto L13;
        Iterator<String> r311 = r310.keys();
    L9:
        if (r311.hasNext() == false) goto L13;
        String r44 = r311.next();
        if (TextUtils.isEmpty(r44) == true) goto L9;
        r26.add(r44);
    L13:
        final List r52 = r26;
        ArrayList r12 = new ArrayList();
        if (r11 == null) goto L26;
        ArrayList r13 = o0o0o0oOoO0oOo0OoO(r11);
        int r14 = r13.size();
        int r27 = 0;
    L18:
        if (r27 >= r14) goto L31;
        int r15 = r27 + 1;
        final String r312 = (String) r13.get(r27);
        final int r45 = r11.optInt(r312);
        if (r45 <= 0) goto L21;
        if (r45 != 1) goto L24;
        final int r6 = 0;
        r12.add(AwInit.O0o0oOoOo0oOoO0o0O.submit(new O0oOoOo0oOoO0o0o0O(this, r9, r312, r6)));
        final String[] r28 = r02;
    L25:
        r02 = r28;
        r27 = r15;
        goto L18
    L24:
        r28 = r02;
        r12.add(AwInit.O0o0oOoOo0oOoO0o0O.submit(new Oo0OoO0O0o0OoOoOoO(this, r28, r312, r45, r52)));
        goto L25
    L21:
        r27 = r15;
    L31:
        StringBuilder r03 = new StringBuilder();
        StringBuilder r29 = new StringBuilder();
        int r313 = r12.size();
        int r62 = 0;
    L32:
        if (r62 >= r313) goto L42;
        Object r46 = r12.get(r62);
        r62 = r62 + 1;
        oO0Oo0oO0O0O0oO0O0 r47 = (oO0Oo0oO0O0O0oO0O0) ((Future) r46).get();
        if (r47 == null) goto L32;
        String r53 = r47.oOo0Oo0oO0Oo0O0Oo0;
        if (TextUtils.isEmpty(r53) == true) goto L32;
        if (r03.length() <= 0) goto L41;
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5097;
        r03.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r92, new byte[]{-123, -10, 66, -51, -95, 80}));
        int r93 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30773;
        r29.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r93, new byte[]{17, 50, 17, 51, 17, 48}));
    L41:
        r03.append(r47.o0OoO0oO0oOoO0O0oO);
        r29.append(r53);
        goto L32
    L42:
        r10.oO0OoOoO0o0Oo0Oo0o(r03.toString());
        r10.O0oOoO0O0Oo0OoOo0o(r29.toString());
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r10);
    L26:
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28886;
        JSONObject r05 = r9.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{-33, -108, -33, -119, -33, -121, -33, -98, -33, -116, -33, -120, -33, -116, -33, -120, -33, -97, -33, -119, -33, -117, -33, -101, -33, -119, -33, -128, -33, -122}));
        if (r05 == null) goto L31;
        ArrayList r06 = o0o0o0oOoO0oOo0OoO(r05);
        int r210 = r06.size();
        int r314 = 0;
    L29:
        if (r314 >= r210) goto L31;
        Object r48 = r06.get(r314);
        r314 = r314 + 1;
        final String r49 = (String) r48;
        final int r8 = 1;
        r12.add(AwInit.O0o0oOoOo0oOoO0o0O.submit(new O0oOoOo0oOoO0o0o0O(this, r9, r49, r8)));
        goto L29
    L14:
        r26 = Collections.EMPTY_LIST;
        goto L13
    }

    public String homeContent(boolean r2) {
        switch((1225127917 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case 813030110: goto L10;
            case 1131984886: goto L9;
            case 1225127917: goto L8;
            case 1634302705: goto L7;
            case 1800984839: goto L6;
            default: goto L4;
        };
    L4:
        int r22 = o0o0o0oOoO0oOo0OoO + 184;
    L5:
        o0o0o0oOoO0oOo0OoO = r22 & (-2);
        return com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(this.O0oOoOoO0O0O0O0o0O);
    L6:
        r22 = ((o0o0o0oOoO0oOo0OoO + 210) & (-2)) + 22;
        goto L5
    L7:
        r22 = o0o0o0oOoO0oOo0OoO + 82;
        goto L5
    L8:
        r22 = o0o0o0oOoO0oOo0OoO + 228;
        goto L5
    L9:
        r22 = o0o0o0oOoO0oOo0OoO + 42;
        goto L5
    L10:
        r22 = o0o0o0oOoO0oOo0OoO + 176;
        goto L5
    }

    public String homeVideoContent() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.O0o0oOoOo0oOoO0o0O);
        byte[] r1 = {30, 13, -113, 103, -57, -71, -29, -21, -15, -112, -8, -112, 124, 22, 62, 87, -97, 33, 79, -20, -89, -90, 83, -105, 41, -52, 20, -55};
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8810;
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2089506915;
        if (r3 == 589344180) goto L8;
        if (r3 == 2089506915) goto L7;
        int r32 = o0o0o0oOoO0oOo0OoO + 200;
    L6:
        o0o0o0oOoO0oOo0OoO = r32 & (-2);
        r0.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, r1));
        switch((1243242036 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1853225870: goto L17;
            case -492973192: goto L16;
            case 82969360: goto L15;
            case 1054812106: goto L14;
            case 1243242036: goto L13;
            default: goto L11;
        };
    L11:
        int r12 = o0o0o0oOoO0oOo0OoO + 156;
    L12:
        o0o0o0oOoO0oOo0OoO = r12 & (-2);
        String r02 = r0.toString();
        LinkedHashMap r13 = oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0OoO0OoOoOo0oO0oO);
        switch(((-486807589) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -486807589: goto L25;
            case 1201331200: goto L24;
            case 1460956874: goto L23;
            case 2034729004: goto L22;
            default: goto L20;
        };
    L20:
        int r22 = o0o0o0oOoO0oOo0OoO + 210;
    L21:
        o0o0o0oOoO0oOo0OoO = r22 & (-2);
        JSONObject r14 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r02, null, r13));
        int r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-191306583);
        if (r03 == (-1291067475)) goto L32;
        if (r03 == (-191306583)) goto L31;
        int r04 = o0o0o0oOoO0oOo0OoO + 136;
    L30:
        o0o0o0oOoO0oOo0OoO = r04 & (-2);
        byte[] r23 = {83, 9, 41, -41, 20, -81, 10, 12};
        int r05 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12498);
        switch(((-1071321710) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1254905751: goto L41;
            case -1071321710: goto L40;
            case 752727798: goto L39;
            case 807076279: goto L38;
            case 1688216289: goto L37;
            default: goto L35;
        };
    L35:
        int r33 = o0o0o0oOoO0oOo0OoO + 190;
    L36:
        o0o0o0oOoO0oOo0OoO = r33 & (-2);
        String r06 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r05, r23);
        switch((704041465 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -663321535: goto L50;
            case 125780574: goto L49;
            case 478640669: goto L48;
            case 598052686: goto L47;
            case 704041465: goto L46;
            default: goto L44;
        };
    L44:
        int r24 = o0o0o0oOoO0oOo0OoO + 96;
    L45:
        o0o0o0oOoO0oOo0OoO = r24 & (-2);
        JSONArray r07 = r14.getJSONArray(r06);
        ArrayList r15 = new ArrayList();
        int r25 = 0;
    L53:
        if (r25 >= r07.length()) goto L64;
        JSONObject r34 = r07.getJSONObject(r25);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r5 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        StringBuilder r6 = new StringBuilder();
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11838;
        r6.append(r34.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{75, -99, 75, -97, 75, -118})));
        int r82 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6096);
        r6.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{110, 60, 110, 60}));
        int r83 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7705);
        r6.append(r34.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r83, new byte[]{-45, -110, -45, -104, -45, -127, -45, -85, -45, -102, -45, -106})));
        r5.OoO0oOoO0O0Oo0oO0o(r6.toString());
        int r84 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11733;
        r5.oO0o0o0O0O0oOoOo0o(r34.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r84, new byte[]{-90, -122, -45, 16, -23, -56, -12, -78, 122, 10})));
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27361);
        r5.o0Oo0o0O0o0o0o0O0o(O0o0oOoOo0oOoO0o0O(r34.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, new byte[]{79, 76, 39, -8, 19, -67, 9, -128, -124, -128}))));
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16800);
        r5.oO0oO0oOo0oO0oO0Oo(r34.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r72, new byte[]{-126, -70, -126, -66, -126, -92, -126, -94, -126, -83, -126, -91})));
        r15.add(r5);
        r25 = r25 + 1;
        if (((o0o0o0oOoO0oOo0OoO + 1) % 2) != 0) goto L53;
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-313979728);
        if (r35 == (-375605404)) goto L62;
        if (r35 == (-313979728)) goto L61;
        int r36 = o0o0o0oOoO0oOo0OoO + 166;
    L60:
        o0o0o0oOoO0oOo0OoO = r36 & (-2);
        goto L53
    L61:
        r36 = o0o0o0oOoO0oOo0OoO + 18;
        goto L60
    L62:
        r36 = o0o0o0oOoO0oOo0OoO + 58;
        goto L60
    L64:
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r15);
    L46:
        r24 = o0o0o0oOoO0oOo0OoO + 56;
        goto L45
    L47:
        r24 = ((o0o0o0oOoO0oOo0OoO + 44) & (-2)) + 2;
        goto L45
    L48:
        r24 = ((o0o0o0oOoO0oOo0OoO + 128) & (-2)) + 214;
        goto L45
    L49:
        r24 = ((o0o0o0oOoO0oOo0OoO + 90) & (-2)) + 166;
        goto L45
    L50:
        r24 = o0o0o0oOoO0oOo0OoO + 154;
        goto L45
    L37:
        r33 = ((o0o0o0oOoO0oOo0OoO + 152) & (-2)) + 252;
        goto L36
    L38:
        r33 = ((o0o0o0oOoO0oOo0OoO + 88) & (-2)) + 62;
        goto L36
    L39:
        r33 = o0o0o0oOoO0oOo0OoO + 52;
        goto L36
    L40:
        r33 = o0o0o0oOoO0oOo0OoO + 16;
        goto L36
    L41:
        r33 = ((o0o0o0oOoO0oOo0OoO + 12) & (-2)) + 132;
        goto L36
    L31:
        r04 = o0o0o0oOoO0oOo0OoO + 36;
        goto L30
    L32:
        r04 = o0o0o0oOoO0oOo0OoO + 248;
        goto L30
    L22:
        r22 = o0o0o0oOoO0oOo0OoO + 84;
        goto L21
    L23:
        r22 = o0o0o0oOoO0oOo0OoO + 148;
        goto L21
    L24:
        r22 = o0o0o0oOoO0oOo0OoO + 214;
        goto L21
    L25:
        r22 = o0o0o0oOoO0oOo0OoO + 218;
        goto L21
    L13:
        r12 = o0o0o0oOoO0oOo0OoO + 244;
        goto L12
    L14:
        r12 = o0o0o0oOoO0oOo0OoO + 48;
        goto L12
    L15:
        r12 = ((o0o0o0oOoO0oOo0OoO + 64) & (-2)) + 78;
        goto L12
    L16:
        r12 = ((o0o0o0oOoO0oOo0OoO + 194) & (-2)) + 180;
        goto L12
    L17:
        r12 = ((o0o0o0oOoO0oOo0OoO + 42) & (-2)) + 132;
        goto L12
    L7:
        r32 = o0o0o0oOoO0oOo0OoO + 236;
        goto L6
    L8:
        r32 = ((o0o0o0oOoO0oOo0OoO + 22) & (-2)) + 80;
        goto L6
    }

    public void init(Context r1, String r2) {
        super.init(r1, r2);
        this.O0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r2);
    }

    public String playerContent(String r1, String r2, List<String> r3) {
        O0oOoOoO0O0O0O0o0O r12 = new O0oOoOoO0O0O0O0o0O();
        r12.o0o0o0O0O0OoO0oOo0(r2);
        r12.o0OoOoOo0O0OoOoOo0(1);
        r12.oOoO0O0O0o0oOoOoO0();
        return r12.toString();
    }

    public String searchContent(String r11, boolean r12) {
        HashMap r122 = new HashMap();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 425;
        r122.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{80, 18, 80, 15}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r11));
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30435;
        String r0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{-87, -26, -87, -13, -87, -16});
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31577);
        r122.put(r0, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{54, 28, 54, 16, 54, 19}));
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18390);
        JSONObject r02 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r15, new byte[]{10, -82, 10, -78, 10, -78, 10, -74, 10, -75, 10, -4, 10, -23, 10, -23, 10, -89, 10, -74, 10, -81, 10, -24, 10, -75, 10, -87, 10, -24, 10, -11, 10, -16, 10, -10, 10, -83, 10, -89, 10, -88, 10, -24, 10, -91, 10, -87, 10, -85, 10, -23, 10, -81, 10, -88, 10, -94, 10, -93, 10, -66}), r122, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0OoO0OoOoOo0oO0oO)));
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29930);
        JSONObject r03 = r02.getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{65, -8, 65, -3, 65, -24, 65, -3}));
        int r16 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11695;
        JSONObject r04 = r03.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r16, new byte[]{112, 75, 112, 73, 112, 75, 112, 67, 112, 103, 112, 67, 112, 85, 112, 65}));
        int r17 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3934;
        JSONArray r05 = r04.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r17, new byte[]{-68, -25, 94, 37, -81, 82, -41, -31}));
        ArrayList r18 = new ArrayList();
        int r3 = 0;
    L4:
        if (r3 >= r05.length()) goto L15;
        JSONObject r4 = r05.getJSONObject(r3);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r5 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        StringBuilder r6 = new StringBuilder();
        int r8 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8032);
        r6.append(r4.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{70, -98, 70, -100, 70, -119, 70, -94, 70, -108, 70, -103})));
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4882;
        r6.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, new byte[]{-2, -17, 127, 23}));
        int r9 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8532;
        r6.append(r4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r9, new byte[]{-118, -96, -118, -86, -118, -104, -118, -81, -118, -91})));
        r5.OoO0oOoO0O0Oo0oO0o(r6.toString());
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6385;
        r5.oO0o0o0O0O0oOoOo0o(r4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r62, new byte[]{-7, 103, -7, 123, -7, 101, -7, 124, -7, 114, -7, 66, -7, 109, -7, 96})));
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20283);
        r5.o0Oo0o0O0o0o0o0O0o(O0o0oOoOo0oOoO0o0O(r4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r72, new byte[]{-58, 20, -58, 25, -58, 3, -58, 17, -58, 1}))));
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24231;
        String r63 = r4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r73, new byte[]{19, -80, 19, -83, 19, -86, 19, -72}));
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23452;
        JSONObject r42 = r4.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r82, new byte[]{96, -101, 96, -106, 96, -116, 96, -98, 96, -114, 96, -76, 96, -112, 96, -103, 96, -97}));
        if (r42 == null) goto L13;
        int r83 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10497);
        if (r42.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r83, new byte[]{-44, -11, -44, -8, -44, -9})) == false) goto L10;
        int r74 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 699;
        r63 = r42.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r74, new byte[]{95, 30, 47, -51, -105, -82}));
        goto L13
    L10:
        int r84 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28086;
        if (r42.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r84, new byte[]{24, -128, 24, -124, 24, -112, 24, -99, 24, -104, 24, -123, 24, -120})) == false) goto L13;
        int r75 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9853);
        r63 = r42.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r75, new byte[]{117, 92, 58, -29, -99, 42, 78, -55, -89, 59, 83, -35, -87, -83}));
    L13:
        r5.oO0oO0oOo0oO0oO0Oo(r63);
        r18.add(r5);
        r3 = r3 + 1;
        goto L4
    L15:
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r18);
    }
}
