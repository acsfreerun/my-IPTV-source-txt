package com.github.catvod.spider;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class DMhhz extends Spider {
    public static int oO0o0O0O0o0o0oOo0o = 1181916426;
    public final String O0O0o0OoOo0oO0oO0o;
    public String O0OoO0OoOoOo0oO0oO;
    public String O0o0oOoOo0oOoO0o0O;
    public LinkedHashMap O0oOoOoO0O0O0O0o0O;
    public final String o0o0o0oOoO0oOo0OoO;

    public DMhhz() {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32180;
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{22, -12, 22, -23, 22, -22, 22, -17, 22, -94, 22, -74, 22, -75, 22, -81, 22, -95, 22, -69, 22, -89, 22, -93, 22, -91, 22, -65, 22, -91, 22, -90, 22, -94, 22, -65, 22, -68, 22, -65, 22, -78, 22, -79, 22, -67, 22, -67, 22, -74});
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32256);
        this.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{100, -16, 100, -16, 100, -30, 100, -15, 100, -4}));
        this.o0o0o0oOoO0oOo0OoO = Build.BRAND;
        StringBuilder r02 = new StringBuilder();
        r02.append(Build.MODEL);
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6053;
        r02.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{75, -33}));
        r02.append(Build.VERSION.INCREMENTAL);
        this.O0O0o0OoOo0oO0oO0o = r02.toString();
    }

    public static Map O0oOoOoO0O0O0O0o0O(JSONObject r4) {
        LinkedHashMap r0 = new LinkedHashMap();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5869;
        String r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-43, 9, -43, 47, -43, 57, -43, 46, -43, 113, -43, 29, -43, 59, -43, 57, -43, 50, -43, 40});
        String r22 = O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "\ud9ed\ud9ce\ud9d8\ud9ca\ud9c8\ud9c9\ud9c7\ud988\ud99d\ud987\ud99a\ud98b\ud984\ud9fa\ud9c7\ud9c1\ud9d4\ud9de\ud9c5\ud9c0\ud994\ud9fb\ud9e2\ud997\ud989\ud989\ud994\ud98b\ud987\ud99d\ud9e9\ud9d6\ud9ee\ud9b7\ud9b6\ud9b8\ud9a4\ud9fd\ud9b0\ud9b3\ud9a1\ud9a9\ud9cb\ud9fb\ud9fc\ud9e1\ud9eb\ud9d8\ud9f5\ud9f3\ud9d9\ud9fa\ud9e0\ud9ba\ud9a3\ud9a4\ud9af\ud9b7\ud9a9\ud9ad\ud9bc\ud9b5\ud9d5\ud9d7\ud9b4\ud9ac\ud9ae\ud9cf\ud9c4\ud989\ud98f\ud98c\ud98d\ud9c9\ud9ad\ud98e\ud98f\ud986\ud981\ud9c6\ud9d0\ud9b2\ud99a\ud981\ud99b\ud998\ud993\ud9d8\ud9c9\ud9cd\ud9c2\ud9d5\ud9cc\ud9d3\ud9ce\ud9d1\ud9f0\ud9e1\ud991\ud9a2\ud9a2\ud9a4\ud9b4\ud9ae\ud9e7\ud9fc\ud9f9\ud9fc\ud9e2\ud9fe\ud9f8\ud9ef\ud995\ud9b5\ud9b5\ud9fc\ud9e5\ud9e1\ud9ee\ud9f9\ud9e8\ud9f7\ud9ea\ud9f5\ud9ec");
        r0.put(r1, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 15061, r22));
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26171;
        JSONObject r42 = r4.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[]{109, 38, 54, -62, -101, 50, -51, -51, -26, -79, -13, 24, 121, -58}));
        if (r42 == null) goto L8;
        Map r43 = (Map) O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(r42.toString(), Map.class);
        if (r43 == null) goto L8;
        return r43;
    L8:
        return r0;
    }

    public static String o0OoO0oO0oOoO0O0oO(String r3) {
        JSONObject r0 = new JSONObject(r3);
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9578;
        String r02 = r0.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-24, -40, -24, -35, -24, -56, -24, -35}));
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11835);
        if (r02.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{-67, -39, -67, -39, -67, -98})) == false) goto L6;
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9201);
        String r32 = oO0O0O0O0oOoO0O0Oo.o0OoO0o0Oo0o0o0OoO(Base64.decode(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{62, 44, 62, 81, 62, 21, 62, 46, 62, 33, 62, 32, 62, 35, 62, 34, 62, 45, 62, 44, 62, 47, 62, 46}).concat(r02.substring(3)).getBytes(StandardCharsets.UTF_8), 2));
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8551;
        String r04 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r03, new byte[]{18, -61, -119, 96, -60, -98, -30, 48, -15, 18, 120, -92, 60, 127, -98, 64, -49, 119, 103, -68, 51, -10, -103, -44, -52, -107, 102, 29, 51, 5, -103, -88, 76, -2, -90, 80, -45, 6, 105, -85, 52, -82, 26, 7, 13, 10, 6, -1, 3, 124, 1, -62, 0, -31, -128, 95, -64, 5, 96, 120, -80, 60, -40, 53});
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25473;
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(r32, r04, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{98, -90, 98, -84, 98, -95, 98, -91, 98, -94, 98, -93, 98, -11, 98, -96, 98, -8, 98, -86, 98, -2, 98, -86, 98, -83, 98, -96, 98, -7, 98, -84}));
    L6:
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24735;
        throw new Exception(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{34, -78, 36, -84, 24, -64, 25, -6}));
    }

    public final LinkedHashMap O0OoO0OoOoOo0oO0oO() {
        LinkedHashMap r0 = new LinkedHashMap();
        byte[] r2 = {27, 12, 27, 43, 27, 62, 27, 40, 27, 112, 27, 29, 27, 56, 27, 59, 27, 63, 27, 36};
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12524);
        switch(((-707905289) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1639208741: goto L10;
            case -1198719805: goto L9;
            case -707905289: goto L8;
            case 848633046: goto L7;
            case 1007801949: goto L6;
            default: goto L4;
        };
    L4:
        int r3 = oO0o0O0O0o0o0oOo0o + 76;
    L5:
        oO0o0O0O0o0o0oOo0o = r3 & (-2);
        String r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, r2);
        byte[] r22 = {-85, -1, -43, -68, -22, -100, -11, 3, -6, -108, -3, 111, -2, -128, -1, 102, 127, -110, -65, -11, 95, -62, 47, -111, -105, -101, 75, -113, 37, -118, -110, -59, 73, 22, 36, -48, 18, 118};
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1505143921);
        if (r32 != (-1505143921)) goto L14;
        int r33 = oO0o0O0O0o0o0oOo0o + 124;
    L18:
        oO0o0O0O0o0o0oOo0o = r33 & (-2);
        r0.put(r12, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8542, r22));
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1676272078;
        if (r13 != 1676272078) goto L25;
        int r14 = oO0o0O0O0o0o0oOo0o + 170;
    L27:
        oO0o0O0O0o0o0oOo0o = r14 & (-2);
        byte[] r23 = {-64, -31, -64, -16, -64, -16, -64, -12, -64, -17, -64, -83, -64, -20, -64, -17, -64, -29, -64, -31, -64, -20, -64, -83, -64, -11, -64, -11, -64, -23, -64, -28};
        int r15 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13686;
        switch(((-1889519255) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1889519255: goto L38;
            case -790844000: goto L37;
            case -599284134: goto L36;
            case -154795573: goto L35;
            case 1155774927: goto L34;
            default: goto L32;
        };
    L32:
        int r34 = oO0o0O0O0o0o0oOo0o + 76;
    L33:
        oO0o0O0O0o0o0oOo0o = r34 & (-2);
        r0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r15, r23), this.O0o0oOoOo0oOoO0o0O);
        return r0;
    L34:
        r34 = oO0o0O0O0o0o0oOo0o + 24;
        goto L33
    L35:
        r34 = oO0o0O0O0o0o0oOo0o + 18;
        goto L33
    L36:
        r34 = oO0o0O0O0o0o0oOo0o + 194;
        goto L33
    L37:
        r34 = oO0o0O0O0o0o0oOo0o + 244;
        goto L33
    L38:
        r34 = oO0o0O0O0o0o0oOo0o + 156;
        goto L33
    L25:
        if (r13 == 1998982566) goto L28;
        r14 = oO0o0O0O0o0o0oOo0o + 152;
        goto L27
    L28:
        r14 = oO0o0O0O0o0o0oOo0o + 180;
        goto L27
    L14:
        if (r32 != (-95765801)) goto L16;
        r33 = oO0o0O0O0o0o0oOo0o + 146;
        goto L18
    L16:
        if (r32 == 1769056719) goto L19;
        r33 = oO0o0O0O0o0o0oOo0o + 54;
        goto L18
    L19:
        r33 = oO0o0O0O0o0o0oOo0o + 144;
        goto L18
    L6:
        r3 = ((oO0o0O0O0o0o0oOo0o + 70) & (-2)) + 6;
        goto L5
    L7:
        r3 = oO0o0O0O0o0o0oOo0o + 218;
        goto L5
    L8:
        r3 = oO0o0O0O0o0o0oOo0o + 46;
        goto L5
    L9:
        r3 = ((oO0o0O0O0o0o0oOo0o + 50) & (-2)) + 144;
        goto L5
    L10:
        r3 = oO0o0O0O0o0o0oOo0o + 88;
        goto L5
    }

    public final String O0o0oOoOo0oOoO0o0O(String r11, JSONObject r12) {
        String r0 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-59), new byte[]{-96, 7, 80, 117, -88, 122, -44, 117, 106, 118, 53, 110, -102, -10, 77, 117, 38, -113, -109, 38, 73, -103, 36, -5, -110, 26, 73, 84, -92, -24, -46, 62, -23, 79, 116, -3, -70, 46, 93, 11, 46, -30, 23, 59, 11, -53, 5, -86, 2, -112});
        String r2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-246), new byte[]{-17, 112}).concat(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0O0Oo0O0O0o(oOo0Oo0oO0Oo0O0Oo0(r0, new LinkedHashMap())));
        LinkedHashMap r3 = new LinkedHashMap();
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8688, new byte[]{-123, -100, -62, -102, 97, 26, -80, -60, 88, 1, 44, 90, 22, 101, 11, 103}), r12.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11279, new byte[]{49, -15, 49, -9, 49, -22})));
        String r4 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21251), new byte[]{-79, -117, -40, -110, 108, 27, -74, 89, -37, 114});
        if (TextUtils.isEmpty(r11) == false) goto L14;
        r11 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12821), new byte[]{23, 60});
        int r1 = oO0o0O0O0o0o0oOo0o;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r1, 22, 7, 1, r1) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L14;
        switch((1054879485 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1928954981: goto L13;
            case -1536633651: goto L12;
            case -1500048776: goto L11;
            case 1054879485: goto L10;
            default: goto L8;
        };
    L8:
        int r13 = oO0o0O0O0o0o0oOo0o + 190;
    L9:
        oO0o0O0O0o0o0oOo0o = r13 & (-2);
        goto L14
    L10:
        r13 = oO0o0O0O0o0o0oOo0o + 110;
        goto L9
    L11:
        r13 = oO0o0O0O0o0o0oOo0o + 34;
        goto L9
    L12:
        r13 = oO0o0O0O0o0o0oOo0o + 132;
        goto L9
    L13:
        r13 = oO0o0O0O0o0o0oOo0o + 118;
    L14:
        r3.put(r4, r11);
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25186), new byte[]{71, 82, 71, 92, 71, 64}), r12.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24319), new byte[]{69, -71, 69, -83, 69, -80, 69, -78})));
        String r112 = new JSONObject(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.oO0o0o0OoOo0oO0o0O(this.O0OoO0OoOoOo0oO0oO + r0 + r2, r3, O0OoO0OoOoOo0oO0oO()).o0OoO0oO0oOoO0O0oO())).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7235, new byte[]{-103, -35, -103, -37, -103, -58}));
        if (TextUtils.isEmpty(r112) == false) goto L29;
        r112 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17784, new byte[0]);
        int r122 = oO0o0O0O0o0o0oOo0o;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r122, 118, 7, 1, r122) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L29;
        int r123 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1353841077);
        if (r123 == (-2028275745)) goto L28;
        if (r123 != (-1353841077)) goto L22;
        int r124 = oO0o0O0O0o0o0oOo0o + 30;
    L24:
        oO0o0O0O0o0o0oOo0o = r124 & (-2);
        return r112;
    L22:
        if (r123 == (-612498920)) goto L26;
        r124 = oO0o0O0O0o0o0oOo0o + 116;
        goto L24
    L26:
        r124 = oO0o0O0O0o0o0oOo0o + 104;
        goto L24
    L28:
        r124 = ((oO0o0O0O0o0o0oOo0o + 40) & (-2)) + 66;
    L29:
        return r112;
    }

    public String categoryContent(String r5, String r6, boolean r7, HashMap<String, String> r8) {
        LinkedHashMap r72 = new LinkedHashMap();
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13894);
        r72.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{68, 85, 34, 105, 17, 120, -120, -31, -60, 29, 98, 72, 49, 116}), Integer.valueOf(Integer.parseInt(r5)));
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9657;
        if (r8.containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{84, 88, 84, 69, 84, 66, 84, 80})) == false) goto L5;
        int r02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13841;
        String r03 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{-17, 114, 119, -32, 59, -93, 29, -109});
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31723);
        r72.put(r03, r8.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{82, -73, 82, -86, 82, -83, 82, -65})));
    L5:
        int r04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11474);
        String r05 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{115, 47, 115, 35, 115, 41, 115, 61, 115, 0, 115, 48, 115, 60, 115, 49, 115, 54});
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31721);
        String r13 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{79, -50, 39, -92, -109, -98, -55, -110, -28, -92, -14, 19, 121, 95, -68, -14, -34, 42});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32698;
        r72.put(r05, oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r8, r13, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[0])));
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12251);
        String r06 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r14, new byte[]{-41, -104, -21, -119, -11, -103, 122, -101, -67, 13});
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30319;
        String r16 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r15, new byte[]{49, 27, 24, -56, 12, 57, -122, 75, -61, 101});
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 15932;
        r72.put(r06, oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r8, r16, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{95, -88, 95, -75, 95, -79, 95, -71})));
        int r82 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27430);
        r72.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r82, new byte[]{-36, 80, -36, 64, -36, 69, -36, 70}), Integer.valueOf(Integer.parseInt(r6)));
        int r83 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24367;
        r72.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r83, new byte[]{2, 50, 2, 34, 2, 39, 2, 36, 2, 21, 2, 46, 2, 62, 2, 32}), 21);
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24368);
        String r63 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r62, new byte[]{-4, 109, -4, 34, -4, 48, -4, 49, -4, 50, -4, 40, -4, 50, -4, 112, -4, 101, -4, 61, -4, 121, -4, 102, -4, 56, -4, 32, -4, 40, -4, 98, -4, 62, -4, 58, -4, 35, -4, 37, -4, 37});
        JSONObject r73 = new JSONObject(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(oO0o0O0oOoOoO0OoOo.o0o0oO0o0O0O0OoOo0(new StringBuilder(), this.O0OoO0OoOoOo0oO0oO, r63), oOo0Oo0oO0Oo0O0Oo0(r63, r72), O0OoO0OoOoOo0oO0oO())));
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31643);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO(r73.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r64, new byte[]{-78, -38, -78, -34, -78, -56, -78, -36}))));
    }

    public String detailContent(List<String> r17) {
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4967;
        String r1 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{11, -70, 5, -85, -126, -107, -63, 2, -32, -51, -16, 51, 120, 88, -68, 34, 94, 36, 47, 115, 23, -77, 11, -18, -123, -106, -62, -97, -31, 28, 112, -109, -72, 57, 92, 74, 46, 99, 23, 93, 11, -22, 5, -90});
        LinkedHashMap r22 = new LinkedHashMap();
        int r3 = 4;
        int r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5756;
        r22.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{-9, -91, -9, -88}), Integer.valueOf(Integer.parseInt(r17.get(0))));
        JSONObject r23 = new JSONObject(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(oO0o0O0oOoOoO0OoOo.o0o0oO0o0O0O0OoOo0(new StringBuilder(), this.O0OoO0OoOoOo0oO0oO, r1), oOo0Oo0oO0Oo0O0Oo0(r1, r22), O0OoO0OoOoOo0oO0oO())));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r12 = com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o(r23.toString());
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12699;
        r12.o0O0oO0O0oO0O0o0Oo(oO0O0O0O0oOoO0O0Oo.o0o0oO0o0O0O0OoOo0(r23.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{30, 18, 30, 11, 30, 0, 30, 59, 30, 7, 30, 11, 30, 10, 30, 16, 30, 1, 30, 10, 30, 16}))));
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11425;
        JSONArray r24 = r23.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{109, 93, 109, 69, 109, 77, 109, 119, 109, 95, 109, 66, 109, 76, 109, 85, 109, 124, 109, 78, 109, 72, 109, 83, 109, 83}));
        oOoO0O0O0o0oOoOoO0 r42 = new oOoO0O0O0o0oOoOoO0(0);
        int r62 = 0;
    L4:
        if (r62 >= r24.length()) goto L14;
        JSONObject r7 = r24.getJSONObject(r62);
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25585;
        JSONObject r82 = r7.getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{-104, -38, -104, -58, -104, -53, -104, -45, -104, -49, -104, -40, -104, -11, -104, -61, -104, -60, -104, -52, -104, -59}));
        int r11 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11899);
        String r83 = r82.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r11, new byte[]{39, -122, 39, -100, 39, -104, 39, -127}));
        byte[] r10 = new byte[r3];
        r10 = {x0214: FILL_ARRAY_DATA  (LINE:533), data: [77, -110, 60, -63} // fill-array;
        String r102 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12366), r10);
        byte[] r112 = new byte[r3];
        r112 = {x021a: FILL_ARRAY_DATA  (LINE:539), data: [-89, -109, 45, 110} // fill-array;
        String r84 = r83.replace(r102, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18483, r112));
        int r103 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11675;
        JSONArray r72 = r7.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r103, new byte[]{2, 41, 2, 46, 2, 48, 2, 47}));
        ArrayList r104 = new ArrayList();
        if (r72 == null) goto L13;
        int r113 = 0;
    L10:
        if (r113 >= r72.length()) goto L12;
        JSONObject r122 = r72.getJSONObject(r113);
        JSONObject r13 = new JSONObject();
        int r15 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4030);
        String r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r15, new byte[]{-120, 4, -120, 2, -120, 31});
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17642);
        r13.put(r14, r122.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{107, -58, 107, -64, 107, -35})));
        int r142 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7696;
        String r33 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r142, new byte[]{39, -42, 39, -62, 39, -33, 39, -35});
        int r152 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5024);
        r13.put(r33, r122.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r152, new byte[]{-54, 66, -54, 86, -54, 75, -54, 73})));
        o0o0oO0o0O0O0OoOo0 r34 = new o0o0oO0o0O0O0OoOo0();
        int r143 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22802;
        r34.o0OoO0oO0oOoO0O0oO = oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(r122.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r143, new byte[]{126, 29, 126, 19, 126, 28, 126, 21})));
        r34.oOo0Oo0oO0Oo0O0Oo0 = oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r13.toString().getBytes(StandardCharsets.UTF_8));
        r104.add(r34);
        r113 = r113 + 1;
        goto L10
    L12:
        r42.o0OoO0oO0oOoO0O0oO(r84, r104);
    L13:
        r62 = r62 + 1;
        r3 = 4;
        goto L4
    L14:
        oO0o0O0O0o0o0oOo0o r25 = r42.oOo0Oo0oO0Oo0O0Oo0();
        r12.oO0OoOoO0o0Oo0Oo0o(r25.oOo0Oo0oO0Oo0O0Oo0);
        r12.O0oOoO0O0Oo0OoOo0o(r25.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r12);
    }

    public String homeContent(boolean r22) {
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17753);
        String r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{18, 97, 18, 47, 18, 62, 18, 62, 18, 58, 18, 33, 18, 56, 18, 123, 18, 97, 18, 56, 18, 127, 18, 97, 18, 45, 18, 33, 18, 32, 18, 40, 18, 39, 18, 41, 18, 97, 18, 41, 18, 43, 18, 58});
        LinkedHashMap r23 = new LinkedHashMap();
        int r3 = 2;
        int r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7215;
        String r4 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{-60, 78});
        int r6 = 14;
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21958;
        r23.put(r4, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{-64, -112, -64, -97, -64, -107, -64, -125, -64, -98, -64, -104, -64, -107}));
        JSONObject r24 = new JSONObject(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(oO0o0O0oOoOoO0OoOo.o0o0oO0o0O0O0OoOo0(new StringBuilder(), this.O0OoO0OoOoOo0oO0oO, r1), oOo0Oo0oO0Oo0O0Oo0(r1, r23), O0OoO0OoOoOo0oO0oO())));
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14799);
        JSONObject r13 = r24.getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{66, 70, 66, 68, 66, 85, 66, 126, 66, 81, 66, 64, 66, 83, 66, 82, 66, 72, 66, 79, 66, 70}));
        int r42 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17584;
        JSONArray r14 = r13.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{61, -55, 61, -52, 61, -42, 61, -47, 61, -42}));
        int r43 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1127498794);
        if (r43 != (-1127498794)) goto L5;
        int r44 = oO0o0O0O0o0o0oOo0o + 36;
    L7:
        oO0o0O0O0o0o0oOo0o = r44 & (-2);
        int r45 = 1;
        if (r14 != null) goto L14;
    L12:
        char r222 = 0;
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17224);
        JSONArray r15 = r24.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{42, 58, 42, 56, 42, 41, 42, 2, 42, 53, 42, 50, 42, 48, 42, 56, 42, 2, 42, 62, 42, 60, 42, 41, 42, 56}));
        ArrayList r25 = new ArrayList();
        LinkedHashMap r33 = new LinkedHashMap();
        ArrayList r46 = new ArrayList();
        int r7 = 4;
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20985;
        String r63 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r62, new byte[]{-57, -119, -59, 56});
        int r8 = 8;
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24868;
        r46.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r63, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r10, new byte[]{-15, -78, -8, -118, 124, 28, 62, 93})));
        int r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15034;
        String r64 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r9, new byte[]{42, 28, 61, -16});
        int r102 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19076);
        r46.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r64, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r102, new byte[]{-79, -83, -79, -83, -79, -77, -79, -75})));
        int r92 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4967;
        String r65 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r92, new byte[]{-99, -96, 79, 25});
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22706);
        r46.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r65, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r11, new byte[]{-57, -96, -57, -79, -57, -66, -57, -94, -57, -78})));
        int r66 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29);
        String r67 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r66, new byte[]{-59, -96, -59, -68, -59, -87, -59, -87, -59, -71});
        int r93 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30736;
        O0o0oOoOo0oOoO0o0O r53 = new O0o0oOoOo0oOoO0o0O(r67, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r93, new byte[]{65, 19, 65, 14, 65, 24, 65, 25, 65, 14}), r46);
        int r47 = 0;
    L85:
        if (r47 >= r15.length()) goto L148;
        JSONObject r68 = r15.getJSONObject(r47);
        int r94 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8609;
        String r95 = r68.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r94, new byte[]{84, -80, -86, 11, -43, 69, 106, -12, -75, 41}));
        byte[] r112 = new byte[r7];
        r112 = {x0762: FILL_ARRAY_DATA  (LINE:1891), data: [-97, -127, 127, 120} // fill-array;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22356, r112).equals(r95) == true) goto L90;
        byte[] r103 = new byte[r7];
        r103 = {x0768: FILL_ARRAY_DATA  (LINE:1897), data: [-101, 119, 94, -8} // fill-array;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31674, r103).equals(r95) == true) goto L90;
        byte[] r104 = new byte[r8];
        r104 = {x076e: FILL_ARRAY_DATA  (LINE:1903), data: [-68, -32, -68, -30, -68, -9, -68, -26} // fill-array;
        if (r68.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19337), r104)) == false) goto L105;
        byte[] r105 = new byte[r8];
        r105 = {x0776: FILL_ARRAY_DATA  (LINE:1911), data: [74, -104, -91, 28, 82, -54, -87, 58} // fill-array;
        String r106 = r68.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11719), r105));
        if ((((oO0o0O0O0o0o0oOo0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L106;
        int r113 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16479567);
        if (r113 == (-585806407)) goto L104;
        if (r113 != (-16479567)) goto L99;
        int r114 = oO0o0O0O0o0o0oOo0o + 254;
    L101:
        oO0o0O0O0o0o0oOo0o = r114 & (-2);
        goto L106
    L99:
        if (r113 == 1206662724) goto L102;
        r114 = oO0o0O0O0o0o0oOo0o + 26;
        goto L101
    L102:
        r114 = oO0o0O0O0o0o0oOo0o + 88;
        goto L101
    L104:
        r114 = oO0o0O0O0o0o0oOo0o + 68;
    L106:
        r25.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r106, r95, null));
        ArrayList r96 = new ArrayList();
        r96.add(r53);
        int r122 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14114;
        JSONObject r69 = r68.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r122, new byte[]{112, -6, 112, -26, 112, -23, 112, -7, 112, -11, 112, -2}));
        if (r69 == null) goto L90;
        Iterator<String> r115 = r69.keys();
    L111:
        if (r115.hasNext() == false) goto L145;
        String r123 = r115.next();
        int r132 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2750;
        if (r123.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r132, new byte[]{111, 67, 111, 78, 111, 71, 111, 82, 111, 68})) == false) goto L115;
        int r152 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3283;
        String r72 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r152, new byte[]{-77, 34, -77, 47, -77, 38, -77, 51, -77, 9, -77, 56, -77, 55, -77, 59, -77, 51});
    L116:
        byte[] r153 = new byte[r8];
        r153 = {x07ac: FILL_ARRAY_DATA  (LINE:1965), data: [45, -3, 22, -68, 11, 2, -123, -46} // fill-array;
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15658), r153).equals(r72) == true) goto L144;
        byte[] r154 = new byte[r8];
        r154 = {x07b4: FILL_ARRAY_DATA  (LINE:1973), data: [62, 98, 31, 102, 15, -19, -121, -90} // fill-array;
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29855), r154).equals(r72) == true) goto L111;
        JSONArray r133 = r69.optJSONArray(r123);
        if (r133 == null) goto L144;
        if (r133.length() == 0) goto L111;
        ArrayList r155 = new ArrayList();
        int r82 = 0;
    L128:
        if (r82 >= r133.length()) goto L140;
        int r142 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30540;
        if (r123.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r142, new byte[]{18, -112, 9, 11, -124, -55, -62, 57, 97, 93})) == false) goto L135;
        JSONObject r0 = r133.optJSONObject(r82);
        if (r0 != null) goto L134;
        int r143 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26358;
        String r02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r143, new byte[0]);
        JSONArray r20 = r15;
        int r18 = r47;
    L137:
        if (TextUtils.isEmpty(r02) == true) goto L139;
        r155.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r02, r02));
    L139:
        r82 = r82 + 1;
        r47 = r18;
        r15 = r20;
        goto L128
    L134:
        r20 = r15;
        r18 = r47;
        int r144 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2958);
        r02 = r0.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r144, new byte[]{-10, 114, -10, 127, -10, 118, -10, 99, -10, 89, -10, 104, -10, 103, -10, 107, -10, 99}));
        goto L137
    L135:
        r20 = r15;
        r18 = r47;
        r02 = r133.optString(r82);
        goto L137
    L140:
        JSONArray r202 = r15;
        int r182 = r47;
        if (r155.isEmpty() == true) goto L143;
        O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(r72, r72, r155, r96);
    L143:
        r47 = r182;
        r15 = r202;
        r222 = 0;
        r8 = 8;
    L144:
        r222 = 0;
        goto L111
    L115:
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8799;
        r72 = r123.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r73, new byte[]{-97, -105}), 2)[r222];
        goto L116
    L145:
        JSONArray r203 = r15;
        int r183 = r47;
        r33.put(r106, r96);
    L146:
        r47 = r183 + 1;
        r15 = r203;
        r222 = 0;
        r7 = 4;
        r8 = 8;
        goto L85
    L105:
        byte[] r107 = new byte[r7];
        r107 = {x077e: FILL_ARRAY_DATA  (LINE:1919), data: [37, 53, 37, 56} // fill-array;
        r106 = r68.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9869, r107));
    L90:
        r203 = r15;
        r183 = r47;
        goto L146
    L148:
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r25, r33);
    L14:
        if (this.O0oOoOoO0O0O0O0o0O != null) goto L16;
        this.O0oOoOoO0O0O0O0o0O = new LinkedHashMap();
    L16:
        this.O0oOoOoO0O0O0O0o0O.clear();
        int r83 = 0;
    L18:
        if (r83 >= r14.length()) goto L12;
        JSONObject r97 = r14.optJSONObject(r83);
        if (r97 == null) goto L22;
        int r124 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7176);
        String r116 = r97.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r124, new byte[]{-11, -56, -11, -58, -11, -38}));
        if (TextUtils.isEmpty(r116) == true) goto L27;
        JSONArray r125 = new JSONArray();
        int r145 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7121;
        JSONArray r98 = r97.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r145, new byte[]{-71, -91, -36, -116, 110, 31, 55, 94, 27, -11, 13, -87}));
        if (r98 != null) goto L38;
    L39:
        JSONArray r184 = r14;
        JSONObject r16 = new JSONObject();
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17640);
        String r35 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r34, new byte[]{95, 110, 47, -32, -105, -94, 75, -123, -91, -100});
        int r48 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17966);
        JSONObject r17 = r16.put(r35, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r48, new byte[]{-5, 12}));
        int r54 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22597;
        r125.put(r17.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r54, new byte[]{12, 39, -122, 66, -61, 114, -31, -19, 112, -95, -72, 16, -36, 66}), new JSONObject()));
        this.O0oOoOoO0O0O0O0o0O.put(r116, r125);
        if ((((oO0o0O0O0o0o0oOo0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L82;
        switch((987564870 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -799734811: goto L81;
            case -74522960: goto L80;
            case 987564870: goto L79;
            case 1944191384: goto L78;
            case 1967867406: goto L77;
            default: goto L75;
        };
    L75:
        int r19 = oO0o0O0O0o0o0oOo0o + 156;
    L76:
        oO0o0O0O0o0o0oOo0o = r19 & (-2);
        goto L82
    L77:
        r19 = ((oO0o0O0O0o0o0oOo0o + 134) & (-2)) + 10;
        goto L76
    L78:
        r19 = oO0o0O0O0o0o0oOo0o + 146;
        goto L76
    L79:
        r19 = oO0o0O0O0o0o0oOo0o + 154;
        goto L76
    L80:
        r19 = oO0o0O0O0o0o0oOo0o + 238;
        goto L76
    L81:
        r19 = ((oO0o0O0O0o0o0oOo0o + 188) & (-2)) + 48;
    L82:
        r83 = r83 + 1;
        r14 = r184;
        r3 = 2;
        r45 = 1;
        r6 = 14;
        goto L18
    L38:
        if (r98.length() == 0) goto L39;
        int r134 = 0;
    L42:
        if (r134 >= r98.length()) goto L70;
        JSONObject r146 = r98.optJSONObject(r134);
        if (r146 != null) goto L46;
        oO0o0O0O0o0o0oOo0o = 62;
        JSONArray r185 = r14;
    L69:
        r134 = r134 + 1;
        r14 = r185;
        r45 = 1;
        r6 = 14;
        goto L42
    L46:
        JSONObject r156 = new JSONObject();
        JSONObject r74 = new JSONObject();
        byte[] r55 = new byte[r6];
        r55 = {x06a0: FILL_ARRAY_DATA  (LINE:1697), data: [-18, 79, -18, 66, -18, 70, -18, 67, -18, 66, -18, 85, -18, 84} // fill-array;
        JSONArray r36 = r146.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6537), r55));
        if (r36 == null) goto L65;
        int r56 = 0;
    L50:
        if (r56 >= r36.length()) goto L65;
        JSONObject r610 = r36.optJSONObject(r56);
        if (r610 != null) goto L63;
        int r108 = oO0o0O0O0o0o0oOo0o;
        JSONArray r186 = r14;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r108, 12, 7, r45, r108) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L60;
        int r110 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1667361982;
        if (r110 == (-417102044)) goto L62;
        if (r110 == 1667361982) goto L61;
        int r111 = oO0o0O0O0o0o0oOo0o + 76;
    L59:
        oO0o0O0O0o0o0oOo0o = r111 & (-2);
        goto L60
    L61:
        r111 = oO0o0O0O0o0o0oOo0o + 88;
        goto L59
    L62:
        r111 = oO0o0O0O0o0o0oOo0o + 114;
    L60:
        JSONArray r204 = r36;
    L64:
        r56 = r56 + 1;
        r14 = r186;
        r36 = r204;
        r45 = 1;
        goto L50
    L63:
        r186 = r14;
        int r117 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17682);
        String r118 = r610.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r117, new byte[]{-87, -109, 84, -103, -86, 7}));
        r204 = r36;
        int r49 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28889;
        r74.put(r118, r610.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r49, new byte[]{-63, -99, -63, -117, -63, -123, -63, -99, -63, -118})));
    L65:
        r185 = r14;
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12695;
        String r119 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r37, new byte[]{6, 4, 6, 9, 6, 10, 6, 13, 6, 4});
        int r38 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18420);
        String r120 = r146.optString(r119, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r38, new byte[]{74, -70}));
        int r410 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2568);
        String r39 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r410, new byte[]{-7, -84, -7, -96, -7, -96, -7, -90, -7, -88});
        if (TextUtils.isEmpty(r120) == false) goto L68;
        int r411 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19909);
        r120 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r411, new byte[]{56, -67});
    L68:
        r156.put(r39, r120);
        int r121 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5079;
        r156.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r121, new byte[]{-66, 75, -66, 71, -66, 64, -66, 68, -66, 66, -66, 84, -66, 86}), r74);
        r125.put(r156);
        goto L69
    L70:
        r184 = r14;
        this.O0oOoOoO0O0O0O0o0O.put(r116, r125);
    L27:
        r184 = r14;
        goto L82
    L22:
        if ((((oO0o0O0O0o0o0oOo0o + r45) % r3) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L27;
        switch((1002232787 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case 168323979: goto L31;
            case 178331278: goto L30;
            case 474463117: goto L29;
            case 1002232787: goto L28;
            default: goto L25;
        };
    L25:
        int r99 = oO0o0O0O0o0o0oOo0o + 124;
    L26:
        oO0o0O0O0o0o0oOo0o = r99 & (-2);
        goto L27
    L28:
        r99 = oO0o0O0O0o0o0oOo0o + 86;
        goto L26
    L29:
        r99 = ((oO0o0O0O0o0o0oOo0o + 92) & (-2)) + 32;
        goto L26
    L30:
        r99 = oO0o0O0O0o0o0oOo0o + 48;
        goto L26
    L31:
        r99 = oO0o0O0O0o0o0oOo0o + 148;
        goto L26
    L5:
        if (r43 == 2063497870) goto L8;
        r44 = oO0o0O0O0o0o0oOo0o + 234;
        goto L7
    L8:
        r44 = ((oO0o0O0O0o0o0oOo0o + 234) & (-2)) + 34;
        goto L7
    }

    public String homeVideoContent() {
        String r0 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25479, new byte[]{-45, -70, 105, -85, -76, -107, -38, 2, -19, 77, -10, -13, 123, 56, 61, -110, -98, -4, -49, 31, -25, -123, 115, -11, -71, -123, 92, -103, 46, 22, -105, 88, 75, -79, 37, -88, -110, -126, -55, 7, 100, -22, -78, 57, 89, 77, -84, -29, 86, 34, 43, 74, -107, -4, 74, -70, 37, 41, 18, -35, -119, 43, 68, -55});
        String r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14070, new byte[]{-61, 56}).concat(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0O0Oo0O0O0o(oOo0Oo0oO0Oo0O0Oo0(r0, new LinkedHashMap())));
        LinkedHashMap r3 = new LinkedHashMap();
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10312, new byte[]{-95, -16, -95, -3, -95, -12, -95, -31}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14566), new byte[]{99, 11, 49, -38, 24, -89, -116, 27}));
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21014, new byte[]{103, 66, 103, 79, 103, 76, 103, 75, 103, 66}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19488), new byte[]{-24, 84, -22, -27, -23, -94, -22, -25}));
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19054, new byte[]{-107, 71, -107, 73, -107, 70, -107, 79}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4944), new byte[0]));
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15723), new byte[]{-18, -41, 119, 43, 59, -62, 29, -89, 14, -76, -121, 28, -61, -44, 97, -71, -80, -117, -40, 15}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2879, new byte[]{108, -104, 108, -124}));
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1623, new byte[]{-85, -31, -85, -6, -85, -43, -85, -8, -85, -28, -85, -30, -85, -7, -85, -48, -85, -31, -85, -13, -85, -16, -85, -20, -85, -13}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23715, new byte[]{3, -14, 3, -12, 3, -13, 3, -29}));
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21785), new byte[]{-104, 8, -104, 19, -104, 60, -104, 3, -104, 9, -104, 8, -104, 8, -104, 17, -104, 54, -104, 28, -104, 10, -104, 26}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7645, new byte[]{-92, 65, -92, 70, -92, 66, -92, 83}));
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22472, new byte[]{-60, -57, -60, -42, -60, -60, -60, -40, -60, -36, -60, -35}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27977, new byte[]{-4, 114}));
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30507), new byte[]{-60, 59, -60, 55, -60, 52, -60, 45, -60, 53, -60, 54, -60, 43}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26538, new byte[]{48, -124}));
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12726, new byte[]{-53, -83, -27, -128, 114, -128, -71, 8}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17627, new byte[]{-15, -79}));
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7283, new byte[]{-104, 113, 76, 100, -90, 109, -45, 101, 105, -17}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3410, new byte[]{-86, -86}));
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18966), new byte[]{-121, 116, -121, 110, -121, 66, -121, 110, -121, 117, -121, 114, -121, 106, -121, 66, -121, 111, -121, 120, -121, 112, -121, 124, -121, 111, -121, 118}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20748), new byte[]{57, -107, 28, -126, -114, 13, 71, 89}));
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17329), new byte[]{11, -57, -123, -92, 66, -76, -95, 6, -48, -46, 104, 50, -76, 89, -38, 72, 109, 120, 54, -16, 27, 32, 13, -43, 6, -71, 3, 28, 1, -40, 0, -65}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13068), new byte[]{-120, -9, -60, 51, -30, 85, -15, 117}));
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4856), new byte[]{1, 104, 1, 115, 1, 92, 1, 113, 1, 109, 1, 107, 1, 112, 1, 89, 1, 112, 1, 109, 1, 106, 1, 120}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23628), new byte[]{45, 9, 45, 14, 45, 3, 45, 28, 45, 10}));
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24705, new byte[]{-44, 124, 106, 121, -75, 90, 90, -15, 45, 41, -106, -49, -53, 39, 101, -9, 50, -89, -103, 9, 76, -38, -90, 40, -45, 72}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16664), new byte[]{-110, 50, -110, 53, -110, 49, -110, 32}));
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17444), new byte[]{27, 13, -115, -33, -58, -76, -29, 8}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3436, new byte[]{-52, -40}));
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15998), new byte[]{35, -16, 35, -14, 35, -17, 35, -8, 35, -62, 35, -23, 35, -8, 35, -27, 35, -23}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5013, new byte[]{92, -107, 99, 122}));
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4868, new byte[]{24, -121, 24, -111, 24, -97, 24, -121, 24, -112}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26141), new byte[]{-71, 55, -71, 33, -71, 45, -71, 47, -71, 47, -71, 33, -71, 63, -71, 118, -71, 58, -71, 35, -71, 40, -71, 108, -71, 56, -71, 53, -71, 60, -71, 41, -71, 113, -71, 110, -71, 126, -71, 124, -71, 96, -71, 125, -71, 96, -71, 126, -71, 126, -71, 110, -71, 108, -71, 35, -71, 62, -71, 40, -71, 41, -71, 62, -71, 113, -71, 110, -71, 40, -71, 41, -71, 63, -71, 47, -71, 110, -71, 108, -71, 34, -71, 57, -71, 33, -71, 113, -71, 110, -71, 127, -71, 124, -71, 110, -71, 108, -71, 46, -71, 53, -71, 113, -71, 110, -71, 56, -71, 37, -71, 33, -71, 41, -71, 19, -71, 57, -71, 60, -71, 110, -71, 49}));
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10206, new byte[]{40, -115, 20, 31, -118, 88, 69, 122}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15203, new byte[]{-28, -72}));
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27158), new byte[]{-89, 45, -89, 60, -89, 58, -89, 56, -89, 14, -89, 52, -89, 39, -89, 56}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23508), new byte[]{-28, -75, 114, 114}));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO(new JSONArray(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.oO0o0o0OoOo0oO0o0O(this.O0OoO0OoOoOo0oO0oO + r0 + r2, r3, O0OoO0OoOoOo0oO0oO()).o0OoO0oO0oOoO0O0oO()))));
    }

    public void init(Context r6, String r7) {
        super.init(r6, r7);
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2139632051);
        if (r62 != (-2139632051)) goto L5;
        int r63 = oO0o0O0O0o0o0oOo0o + 250;
    L9:
        oO0o0O0O0o0o0oOo0o = r63 & (-2);
        switch((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-720238198))) {
            case -1998378599: goto L20;
            case -720238198: goto L19;
            case 176616653: goto L18;
            case 1157475299: goto L17;
            case 1790464000: goto L16;
            default: goto L15;
        };     // Catch: Exception -> L40
    L15:
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 100) & (-2);     // Catch: Exception -> L40
    L21:
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27634;     // Catch: Exception -> L40
        String r64 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r72, new byte[]{-106, -47, -106, -51, -106, -51, -106, -55, -106, -54, -106, -125, -106, -106, -106, -106, -106, -47, -106, -52, -106, -40, -106, -61, -106, -48, -106, -108, -106, -120, -106, -117, -106, -116, -106, -117, -106, -119, -106, -116, -106, -113, -106, -116, -106, -113, -106, -120, -106, -105, -106, -38, -106, -42, -106, -54, -106, -105, -106, -40, -106, -55, -106, -108, -106, -38, -106, -47, -106, -36, -106, -41, -106, -34, -106, -35, -106, -52, -106, -105, -106, -44, -106, -64, -106, -56, -106, -38, -106, -43, -106, -42, -106, -52, -106, -35, -106, -105, -106, -38, -106, -42, -106, -44, -106, -106, -106, -35, -106, -44, -106, -105, -106, -45, -106, -54, -106, -42, -106, -41});     // Catch: Exception -> L40
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15790);     // Catch: Exception -> L40
        String r73 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-128, 31, -128, 57, -128, 47, -128, 56, -128, 103, -128, 11, -128, 45, -128, 47, -128, 36, -128, 62});     // Catch: Exception -> L40
        byte[] r02 = {-12, 28, -12, 56, -12, 40, -12, 47, -12, 115, -12, 111, -12, 112, -12, 110, -12, 105, -12, 113, -12, 122, -12, 55, -12, 53, -12, 39, -12, 34, -12, 109, -12, 33, -12, 38, -12, 99};     // Catch: Exception -> L40
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21294);     // Catch: Exception -> L40
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1979466115;     // Catch: Exception -> L40
        if (r2 != 408799572) goto L24;
        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 84) & (-2)) + 106) & (-2);     // Catch: Exception -> L40
    L30:
        JSONObject r74 = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r64, null, Collections.singletonMap(r73, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, r02))));     // Catch: Exception -> L40
        int r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16072;     // Catch: Exception -> L40
        String r65 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, new byte[]{-73, 77, -73, 70, -73, 68, -73, 72, -73, 64, -73, 71});     // Catch: Exception -> L40
        switch((com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1756670237))) {
            case -1756670237: goto L37;
            case 159762737: goto L36;
            case 321634663: goto L35;
            case 441143450: goto L34;
            case 1060417289: goto L33;
            default: goto L32;
        };     // Catch: Exception -> L40
    L32:
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 156) & (-2);     // Catch: Exception -> L40
    L38:
        this.O0OoO0OoOoOo0oO0oO = r74.optString(r65);     // Catch: Exception -> L40
        goto L41
    L33:
        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 132) & (-2)) + 100) & (-2);     // Catch: Exception -> L40
        goto L38
    L34:
        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 88) & (-2)) + 142) & (-2);     // Catch: Exception -> L40
        goto L38
    L35:
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 228) & (-2);     // Catch: Exception -> L40
        goto L38
    L36:
        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 90) & (-2)) + 250) & (-2);     // Catch: Exception -> L40
        goto L38
    L37:
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 144) & (-2);     // Catch: Exception -> L40
        goto L38
    L24:
        if (r2 == 1425109531) goto L28;
        if (r2 == 1979466115) goto L27;
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 62) & (-2);     // Catch: Exception -> L40
        goto L30
    L27:
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 110) & (-2);     // Catch: Exception -> L40
        goto L30
    L28:
        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 174) & (-2)) + 224) & (-2);     // Catch: Exception -> L40
        goto L30
    L16:
        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 244) & (-2)) + 146) & (-2);     // Catch: Exception -> L40
        goto L21
    L17:
        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 124) & (-2)) + 232) & (-2);     // Catch: Exception -> L40
        goto L21
    L18:
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 48) & (-2);     // Catch: Exception -> L40
        goto L21
    L19:
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 124) & (-2);     // Catch: Exception -> L40
        goto L21
    L20:
        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 94) & (-2)) + 122) & (-2);     // Catch: Exception -> L40
    L41:
        String r66 = this.O0o0oOoOo0oOoO0o0O;
        switch(((-507125522) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -956244434: goto L49;
            case -507125522: goto L48;
            case -238462230: goto L47;
            case 1311669445: goto L46;
            case 2019162625: goto L45;
            default: goto L43;
        };
    L43:
        int r75 = oO0o0O0O0o0o0oOo0o + 18;
    L44:
        oO0o0O0O0o0o0oOo0o = r75 & (-2);
        if (TextUtils.isEmpty(r66) == false) goto L65;
        this.O0o0oOoOo0oOoO0o0O = UUID.randomUUID().toString();
        int r76 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20178);
        String r67 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r76, new byte[]{-20, 123, -10, 97, 123, 126, -67, -21, 94, -91});
        String r77 = this.O0o0oOoOo0oOoO0o0O;
        switch(((-693271747) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1285665673: goto L60;
            case -693271747: goto L59;
            case 463116308: goto L58;
            case 1439590902: goto L57;
            case 1691467439: goto L56;
            default: goto L54;
        };
    L54:
        int r04 = oO0o0O0O0o0o0oOo0o + 36;
    L55:
        oO0o0O0O0o0o0oOo0o = r04 & (-2);
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(r67, r77);
        return;
    L56:
        r04 = ((oO0o0O0O0o0o0oOo0o + 226) & (-2)) + 142;
        goto L55
    L57:
        r04 = oO0o0O0O0o0o0oOo0o;
        goto L55
    L58:
        r04 = oO0o0O0O0o0o0oOo0o + 72;
        goto L55
    L59:
        r04 = oO0o0O0O0o0o0oOo0o + 168;
        goto L55
    L60:
        r04 = ((oO0o0O0O0o0o0oOo0o + 80) & (-2)) + 52;
        goto L55
    L65:
        return;
    L45:
        r75 = oO0o0O0O0o0o0oOo0o + 132;
        goto L44
    L46:
        r75 = ((oO0o0O0O0o0o0oOo0o + 134) & (-2)) + 210;
        goto L44
    L47:
        r75 = ((oO0o0O0O0o0o0oOo0o + 250) & (-2)) + 238;
        goto L44
    L48:
        r75 = oO0o0O0O0o0o0oOo0o + 116;
        goto L44
    L49:
        r75 = ((oO0o0O0O0o0o0oOo0o + 102) & (-2)) + 40;
        goto L44
    L5:
        if (r62 != (-200840874)) goto L7;
        r63 = ((oO0o0O0O0o0o0oOo0o + 168) & (-2)) + 184;
        goto L9
    L7:
        if (r62 == 1558213482) goto L10;
        r63 = oO0o0O0O0o0o0oOo0o + 16;
        goto L9
    L10:
        r63 = oO0o0O0O0o0o0oOo0o + 26;
        goto L9
    }

    public final LinkedHashMap oOo0Oo0oO0Oo0O0Oo0(String r7, LinkedHashMap r8) {
        byte[] r0 = {-65, 101, -65, 101, -65, 74, -65, 86, -65, 91, -65, 78, -65, 92, -65, 85, -65, 72, -65, 87};
        switch((1440493047 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -2145469492: goto L10;
            case -1888465481: goto L9;
            case -804231297: goto L8;
            case 1357329406: goto L7;
            case 1440493047: goto L6;
            default: goto L4;
        };
    L4:
        int r1 = oO0o0O0O0o0o0oOo0o + 134;
    L5:
        oO0o0O0O0o0o0oOo0o = r1 & (-2);
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25186;
        switch(((-1475914725) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1475914725: goto L19;
            case -1171056156: goto L18;
            case 17363619: goto L17;
            case 359836000: goto L16;
            case 423653025: goto L15;
            default: goto L13;
        };
    L13:
        int r2 = oO0o0O0O0o0o0oOo0o + 94;
    L14:
        oO0o0O0O0o0o0oOo0o = r2 & (-2);
        String r02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, r0);
        byte[] r13 = {77, -102, 77, -108, 77, -99, 77, -118, 77, -112, 77, -105, 77, -103};
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1176941610;
        if (r22 == (-769356012)) goto L26;
        if (r22 == 1176941610) goto L25;
        int r23 = oO0o0O0O0o0o0oOo0o + 200;
    L24:
        oO0o0O0O0o0o0oOo0o = r23 & (-2);
        r8.put(r02, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1572, r13));
        JSONObject r03 = new JSONObject();
        byte[] r24 = {118, 10, -69, 90, 93, -9, -82, -4};
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1227640668;
        if (r3 == (-991543641)) goto L33;
        if (r3 == 1227640668) goto L32;
        int r32 = oO0o0O0O0o0o0oOo0o + 142;
    L31:
        oO0o0O0O0o0o0oOo0o = r32 & (-2);
        String r25 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17457, r24);
        String r33 = this.O0o0oOoOo0oOoO0o0O;
        switch(((-600946787) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1965417630: goto L41;
            case -600946787: goto L40;
            case 145705954: goto L39;
            case 1812920902: goto L38;
            default: goto L36;
        };
    L36:
        int r4 = oO0o0O0O0o0o0oOo0o + 38;
    L37:
        oO0o0O0O0o0o0oOo0o = r4 & (-2);
        r03.put(r25, r33);
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18267;
        r03.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[]{-24, 42, -24, 39, -24, 36, -24, 123}), this.o0o0o0oOoO0oOo0OoO);
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4830;
        r03.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r35, new byte[]{50, 43, -103, 74, 76, -1, 38, 122}), this.O0O0o0OoOo0oO0oO0o);
        int r36 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14997);
        r03.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r36, new byte[]{-17, 66, -17, 82, -17, 68, -17, 89}), r7);
        int r26 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 719;
        r03.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r26, new byte[]{-123, 38, -123, 55, -123, 36, -123, 55, -123, 59, -123, 37}), new JSONObject(r8));
        int r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4497;
        r03.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r72, new byte[]{48, 21, 48, 9, 48, 14, 48, 7}), String.valueOf(System.currentTimeMillis() / 1000));
        String r04 = oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r03.toString().getBytes(StandardCharsets.UTF_8));
        int r27 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17568);
        String r73 = new String(oO0Oo0o0oO0o0Oo0Oo.O0OoO0OoOoOo0oO0oO(r04, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r27, new byte[]{-121, -83, -121, -84, -121, -81, -121, -68}), null));
        int r05 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24987);
        r8.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r05, new byte[]{-80, -22, 88, 37, 44, 65, 22, 125}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r73));
        LinkedHashMap r74 = new LinkedHashMap();
        Iterator r82 = r8.entrySet().iterator();
    L44:
        if (r82.hasNext() == false) goto L55;
        Map.Entry r06 = (Map.Entry) r82.next();
        r74.put((String) r06.getKey(), String.valueOf(r06.getValue()));
        int r07 = oO0o0O0O0o0o0oOo0o;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r07, 16, 7, 1, r07) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L44;
        switch(((-147108700) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -147108700: goto L54;
            case 90111991: goto L53;
            case 202548192: goto L52;
            case 2079448325: goto L51;
            default: goto L49;
        };
    L49:
        int r08 = oO0o0O0O0o0o0oOo0o + 202;
    L50:
        oO0o0O0O0o0o0oOo0o = r08 & (-2);
        goto L44
    L51:
        r08 = ((oO0o0O0O0o0o0oOo0o + 74) & (-2)) + 68;
        goto L50
    L52:
        r08 = oO0o0O0O0o0o0oOo0o + 130;
        goto L50
    L53:
        r08 = oO0o0O0O0o0o0oOo0o + 62;
        goto L50
    L54:
        r08 = oO0o0O0O0o0o0oOo0o + 4;
        goto L50
    L55:
        return r74;
    L38:
        r4 = oO0o0O0O0o0o0oOo0o + 190;
        goto L37
    L39:
        r4 = oO0o0O0O0o0o0oOo0o + 132;
        goto L37
    L40:
        r4 = oO0o0O0O0o0o0oOo0o + 176;
        goto L37
    L41:
        r4 = oO0o0O0O0o0o0oOo0o + 164;
        goto L37
    L32:
        r32 = oO0o0O0O0o0o0oOo0o + 10;
        goto L31
    L33:
        r32 = ((oO0o0O0O0o0o0oOo0o + 94) & (-2)) + 34;
        goto L31
    L25:
        r23 = oO0o0O0O0o0o0oOo0o + 206;
        goto L24
    L26:
        r23 = oO0o0O0O0o0o0oOo0o + 196;
        goto L24
    L15:
        r2 = ((oO0o0O0O0o0o0oOo0o + 228) & (-2)) + 80;
        goto L14
    L16:
        r2 = ((oO0o0O0O0o0o0oOo0o + 158) & (-2)) + 174;
        goto L14
    L17:
        r2 = ((oO0o0O0O0o0o0oOo0o + 6) & (-2)) + 192;
        goto L14
    L18:
        r2 = oO0o0O0O0o0o0oOo0o + 196;
        goto L14
    L19:
        r2 = oO0o0O0O0o0o0oOo0o + 244;
        goto L14
    L6:
        r1 = oO0o0O0O0o0o0oOo0o + 116;
        goto L5
    L7:
        r1 = ((oO0o0O0O0o0o0oOo0o + 186) & (-2)) + 26;
        goto L5
    L8:
        r1 = oO0o0O0O0o0o0oOo0o + 202;
        goto L5
    L9:
        r1 = oO0o0O0O0o0o0oOo0o + 196;
        goto L5
    L10:
        r1 = ((oO0o0O0O0o0o0oOo0o + 148) & (-2)) + 30;
        goto L5
    }

    public String playerContent(String r7, String r8, List<String> r9) {
        JSONObject r72 = new JSONObject(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(r8));
        if (this.O0oOoOoO0O0O0O0o0O != null) goto L29;
        homeContent(true);
    L29:
        LinkedHashMap r92 = this.O0oOoOoO0O0O0O0o0O;     // Catch: Exception -> L19
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-183);     // Catch: Exception -> L19
        JSONArray r93 = (JSONArray) r92.get(r72.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-117, 77, -117, 89, -117, 68, -117, 70})));     // Catch: Exception -> L19
        if (r93 == null) goto L21;
        int r1 = 0;
    L10:
        if (r1 >= r93.length()) goto L21;
        JSONObject r2 = r93.optJSONObject(r1);     // Catch: Exception -> L19
        if (r2 == null) goto L18;
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7863;     // Catch: Exception -> L28
        String r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{115, 53, 115, 57, 115, 57, 115, 63, 115, 49});     // Catch: Exception -> L28
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11298);     // Catch: Exception -> L28
        String r33 = O0o0oOoOo0oOoO0o0O(r2.optString(r32, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{45, 56})), r72);     // Catch: Exception -> L28
        if (TextUtils.isEmpty(r33) == true) goto L18;
        O0oOoOoO0O0O0O0o0O r4 = new O0oOoOoO0O0O0O0o0O();     // Catch: Exception -> L28
        r4.o0o0o0O0O0OoO0oOo0(r33);     // Catch: Exception -> L28
        r4.oO0o0O0O0o0o0oOo0o(O0oOoOoO0O0O0O0o0O(r2));     // Catch: Exception -> L28
        return r4.toString();
    L18:
        r1 = r1 + 1;
    L21:
        int r94 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5730;     // Catch: Exception -> L19
        String r95 = O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r94, new byte[]{-53, -29}), r72);     // Catch: Exception -> L19
        O0oOoOoO0O0O0O0o0O r02 = new O0oOoOoO0O0O0O0o0O();     // Catch: Exception -> L19
        if (TextUtils.isEmpty(r95) == false) goto L24;
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8363;     // Catch: Exception -> L19
        r95 = r72.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{-34, 53, 111, 82, -73, -4}));     // Catch: Exception -> L19
    L24:
        r02.o0o0o0O0O0OoO0oOo0(r95);     // Catch: Exception -> L19
        return r02.toString();
    L19:
        e = move-exception;
        e.printStackTrace();
        O0oOoOoO0O0O0O0o0O r96 = new O0oOoOoO0O0O0O0o0O();
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3926;
        r96.o0o0o0O0O0OoO0oOo0(r72.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r03, new byte[]{52, -28, -102, 58, -51, 72})));
        return r96.toString();
    }

    public String searchContent(String r5, boolean r6) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14125;
        String r62 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{116, -16, 116, -66, 116, -81, 116, -81, 116, -85, 116, -80, 116, -87, 116, -22, 116, -16, 116, -87, 116, -18, 116, -16, 116, -84, 116, -70, 116, -66, 116, -83, 116, -68, 116, -73, 116, -16, 116, -77, 116, -74, 116, -84, 116, -85, 116, -84});
        LinkedHashMap r02 = new LinkedHashMap();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2201);
        r02.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-122, 6, 67, 92}), r5);
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6486);
        r02.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{78, -60, 78, -44, 78, -47, 78, -46}), 1);
        int r23 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1235);
        String r1 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[]{-54, 44, -27, 85, -14, -26, -7, 46});
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27376;
        r02.put(r1, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[0]));
        JSONObject r03 = new JSONObject(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(oO0o0O0oOoOoO0OoOo.o0o0oO0o0O0O0OoOo0(new StringBuilder(), this.O0OoO0OoOoOo0oO0oO, r62), oOo0Oo0oO0Oo0O0Oo0(r62, r02), O0OoO0OoOoOo0oO0oO())));
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27468;
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO(r03.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r63, new byte[]{-22, 98, -22, 103, -22, 114, -22, 103}))));
    }
}
