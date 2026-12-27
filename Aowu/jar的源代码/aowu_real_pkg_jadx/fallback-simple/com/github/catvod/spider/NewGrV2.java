package com.github.catvod.spider;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0o0OoOo0oO0o0O;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class NewGrV2 extends Spider {
    public static int oO0o0O0O0o0o0oOo0o = 1698671094;
    public JsonElement O0O0o0OoOo0oO0oO0o;
    public String O0OoO0OoOoOo0oO0oO;
    public String O0o0oOoOo0oOoO0o0O;
    public final HashMap O0oOoOoO0O0O0O0o0O;
    public JSONObject o0o0o0oOoO0oOo0OoO;

    public NewGrV2() {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6874;
        this.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[0]);
        this.O0oOoOoO0O0O0O0o0O = new HashMap();
    }

    public static ArrayList O0oOoOoO0O0O0O0o0O(JsonArray r8) {
        ArrayList r0 = new ArrayList();
        Iterator r82 = r8.iterator();
    L4:
        if (r82.hasNext() == false) goto L32;
        JsonObject r1 = ((JsonElement) r82.next()).getAsJsonObject();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4868;
        if (oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{2, -56, 2, -47, 2, -38, 2, -31, 2, -54, 2, -33, 2, -39}))) == true) goto L7;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r22 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4014;
        r22.OoO0oOoO0O0Oo0oO0o(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r7, new byte[]{80, 11, 80, 7})));
        int r72 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22378);
        r22.oO0o0o0O0O0oOoOo0o(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r72, new byte[]{98, 45, 98, 52, 98, 63, 98, 4, 98, 53, 98, 58, 98, 54, 98, 62})));
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4742;
        r22.o0Oo0o0O0o0o0o0O0o(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r6, new byte[]{-22, 18, 117, 93, -70, -3, 93, 19, 46, -42, 23, 58, -117, -54})));
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18599);
        String r3 = O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{24, 77, -116, 120, 70, 103, 35, 105, 17, -25, 8, -94, -124, 20, -62, 89, -31, 119, -16, -30, 120, 25, -68, 77, 94, 116, -81, 127, -41, -37, -21, -74, 117, -120, 58, -124, -99, 20, 78, -39}));
        if (r3.isEmpty() == false) goto L22;
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30711);
        r3 = O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r63, new byte[]{124, -13, 124, -22, 124, -31, 124, -38, 124, -15, 124, -22, 124, -15, 124, -28, 124, -23}));
    L22:
        r22.oO0oO0oOo0oO0oO0Oo(r3);
        r0.add(r22);
        int r12 = oO0o0O0O0o0o0oOo0o;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r12, 4, 7, 1, r12) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L4;
        switch(((-1068859886) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1068859886: goto L31;
            case -550914252: goto L30;
            case 1103231383: goto L29;
            case 1929701767: goto L28;
            default: goto L26;
        };
    L26:
        int r13 = oO0o0O0O0o0o0oOo0o + 78;
    L27:
        oO0o0O0O0o0o0oOo0o = r13 & (-2);
        goto L4
    L28:
        r13 = ((oO0o0O0O0o0o0oOo0o + 12) & (-2)) + 104;
        goto L27
    L29:
        r13 = oO0o0O0O0o0o0oOo0o + 138;
        goto L27
    L30:
        r13 = oO0o0O0O0o0o0oOo0o + 6;
        goto L27
    L31:
        r13 = oO0o0O0O0o0o0oOo0o + 82;
        goto L27
    L7:
        oO0o0O0O0o0o0oOo0o = 0;
        if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7) != 0) goto L4;
        int r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-255534146);
        if (r14 != (-1637022291)) goto L12;
        int r15 = oO0o0O0O0o0o0oOo0o + 202;
    L15:
        oO0o0O0O0o0o0oOo0o = r15 & (-2);
        goto L4
    L12:
        if (r14 == (-938328351)) goto L17;
        if (r14 == (-255534146)) goto L16;
        r15 = oO0o0O0O0o0o0oOo0o + 144;
        goto L15
    L16:
        r15 = oO0o0O0O0o0o0oOo0o + 210;
        goto L15
    L17:
        r15 = ((oO0o0O0O0o0o0oOo0o + 180) & (-2)) + 154;
        goto L15
    L32:
        return r0;
    }

    public final JsonObject O0OoO0OoOoOo0oO0oO(String r4, HashMap r5) {
        return o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(this.O0OoO0OoOoOo0oO0oO + r4, O0o0oOoOo0oOoO0o0O(), r5).o0OoO0oO0oOoO0O0oO());
    L5:
        return new JsonObject();
    }

    public final HashMap O0o0oOoOo0oOoO0o0O() {
        String r0 = String.valueOf(System.currentTimeMillis());
        HashMap r1 = new HashMap();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28472);
        String r2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{26, -108, -115, 19, -58, -43, -29, 42, -15, -127, -8, -105, -4, 12, -2, 80, -1, 116, -1, -7});
        byte[] r32 = {-114, 96, -114, 100, -114, 103, -114, 123, -114, 123, -114, 127, -114, 32, -114, 59, -114, 33, -114, 62, -114, 61, -114, 33, -114, 63};
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2081900381);
        if (r4 != (-2081900381)) goto L5;
        int r42 = oO0o0O0O0o0o0oOo0o + 18;
    L9:
        oO0o0O0O0o0o0oOo0o = r42 & (-2);
        String r33 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17174), r32);
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1703024520;
        if (r43 == (-2114242913)) goto L19;
        if (r43 == 1703024520) goto L18;
        int r44 = oO0o0O0O0o0o0oOo0o + 184;
    L17:
        oO0o0O0O0o0o0oOo0o = r44 & (-2);
        r1.put(r2, r33);
        byte[] r34 = {-49, -126, -25, -113, -13, -98, -7, -116, 124, -103, -66, 16, -33, 75, 111, -78, -73, -101, -37, -98, -19, -125, 118, -100};
        switch((373539501 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -769130244: goto L27;
            case 373539501: goto L26;
            case 723747021: goto L25;
            case 1017280625: goto L24;
            default: goto L22;
        };
    L22:
        int r45 = oO0o0O0O0o0o0oOo0o + 52;
    L23:
        oO0o0O0O0o0o0oOo0o = r45 & (-2);
        String r35 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11199, r34);
        byte[] r46 = {-63, 67, -63, 82, -63, 82, -63, 78, -63, 75, -63, 65, -63, 67, -63, 86, -63, 75, -63, 77, -63, 76, -63, 13, -63, 90, -63, 15, -63, 85, -63, 85, -63, 85, -63, 15, -63, 68, -63, 77, -63, 80, -63, 79, -63, 15, -63, 87, -63, 80, -63, 78, -63, 71, -63, 76, -63, 65, -63, 77, -63, 70, -63, 71, -63, 70};
        switch((1036811689 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1440161103: goto L35;
            case 897270244: goto L34;
            case 1036811689: goto L33;
            case 2040781087: goto L32;
            default: goto L30;
        };
    L30:
        int r5 = oO0o0O0O0o0o0oOo0o + 10;
    L31:
        oO0o0O0O0o0o0oOo0o = r5 & (-2);
        r1.put(r35, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29782, r46));
        int r36 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4738;
        String r37 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r36, new byte[]{15, 87, 15, 84, 15, 92, 15, 22, 15, 83, 15, 94, 15, 90, 15, 95, 15, 94, 15, 73});
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8220;
        r1.put(r37, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{-23, 82, 116, -83, -70, 39, -35, 78, 110, -79, -73, 60, -37, -52, 109, -73, 54, -55, -101, 24, 77, -43, 38, -70, -109, 78, -55, -59, -28, -66, 114, 28, 57, 67, 28, -2, 14, 62, -121, 82, 67, -77, -95, -95, 80, -127, 40, 19, -108, 93, -54, 121, 101, 124, 50, -87}));
        int r38 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12104);
        String r39 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r38, new byte[]{70, -28, 70, -11, 70, -11, 70, -38, 70, -20, 70, -31});
        JSONObject r47 = this.o0o0o0oOoO0oOo0OoO;
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7105;
        r1.put(r39, r47.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-102, 68, -102, 84, -102, 87, -102, 121, -102, 72, -102, 68})));
        int r48 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19161;
        String r310 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r48, new byte[]{-5, -4, -5, -10, -5, -4, -5, -14, -5, -11, -5, -1, -5, -11, -5, -57, -5, -12, -5, -7, -5, -15, -5, -15});
        JSONObject r49 = this.o0o0o0oOoO0oOo0OoO;
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 15097;
        r1.put(r310, r49.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{-127, 16, 64, -47, -96, 61, 80, 64, -88, 121, 84, 110, 42, 105, 21, 93, 10, -30, -123, 47, 66, -60, -95, 53})));
        int r410 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25652;
        r1.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r410, new byte[]{99, 63, 49, -54, -104, -71, 76, 12, -90, 90}), this.O0o0oOoOo0oOoO0o0O);
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7831;
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r53, new byte[]{41, 85, 41, 67, 41, 68, 41, 105, 41, 66, 41, 95, 41, 91, 41, 83}), r0);
        int r411 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8106);
        r1.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r411, new byte[]{60, -102, -98, 26, 79, 73, 39, -10, -109, -84, -55, -126, -28, -84, 114, 16, -71, 88}), oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        int r412 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13047;
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r412, new byte[]{-59, 99, -59, 97, -59, 108, -59, 81, -59, 99, -59, 104, -59, 124}), Build.MANUFACTURER);
        int r413 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2143;
        r1.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r413, new byte[]{-75, -15, -75, -14, -75, -4, -75, -14, -75, -9, -75, -3, -75, -1, -75, -9}), Build.MODEL);
        int r311 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20997);
        String r312 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r311, new byte[]{-67, 76, -67, 93, -67, 95, -67, 87, -67, 93, -67, 91, -67, 89, -67, 99, -67, 82, -67, 93, -67, 81, -67, 89});
        JSONObject r414 = this.o0o0o0oOoO0oOo0OoO;
        int r63 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29152;
        r1.put(r312, r414.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r63, new byte[]{-78, -96, -78, -80, -78, -79, -78, -72, -78, -75, -78, -78, -78, -77, -78, -120, -78, -74, -78, -72, -78, -73, -78, -66})));
        int r313 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13320);
        String r314 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r313, new byte[]{-57, -49, -57, -44, -57, -39, -57, -47});
        StringBuilder r415 = new StringBuilder();
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32162);
        r415.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r54, new byte[]{5, -30, -126, -120, 65, 95, 32, -24, 16, 59, 8, 97, -124, 34, -62, 117, 97, 118, 48, -60, 24, 117, -116, 94, -58, 101, 99, 81, -79, -74, -40, -21}));
        r415.append(oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        r415.append(r0);
        r1.put(r314, com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(r415.toString()).toUpperCase());
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23600;
        String r02 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{123, 2, 61, -63, 30, -81, 15, 49, -121, -57, -61, -73, 97, -116, 48, -126, 24, 29, -116, 82, 70, 108, 35, 98});
        int r315 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4204);
        r1.put(r02, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r315, new byte[]{59, -86}));
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26282;
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, new byte[]{43, -120, 43, -126, 43, -120, 43, -119, 43, -98, 43, -105, 43, -98, 43, -102, 43, -120, 43, -98}), Build.VERSION.RELEASE);
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30195);
        String r03 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r24, new byte[]{118, -13, 118, -32, 118, -9, 118, -10, 118, -20, 118, -22, 118, -21});
        JSONObject r25 = this.o0o0o0oOoO0oOo0OoO;
        int r416 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22152;
        r1.put(r03, r25.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r416, new byte[]{95, -49, 95, -36, 95, -53, 95, -54, 95, -48, 95, -42, 95, -41})));
        return r1;
    L32:
        r5 = ((oO0o0O0O0o0o0oOo0o + 232) & (-2)) + 248;
        goto L31
    L33:
        r5 = oO0o0O0O0o0o0oOo0o + 220;
        goto L31
    L34:
        r5 = ((oO0o0O0O0o0o0oOo0o + 126) & (-2)) + 46;
        goto L31
    L35:
        r5 = oO0o0O0O0o0o0oOo0o + 24;
        goto L31
    L24:
        r45 = oO0o0O0O0o0o0oOo0o + 2;
        goto L23
    L25:
        r45 = ((oO0o0O0O0o0o0oOo0o + 6) & (-2)) + 96;
        goto L23
    L26:
        r45 = oO0o0O0O0o0o0oOo0o + 126;
        goto L23
    L27:
        r45 = oO0o0O0O0o0o0oOo0o + 134;
        goto L23
    L18:
        r44 = oO0o0O0O0o0o0oOo0o + 238;
        goto L17
    L19:
        r44 = ((oO0o0O0O0o0o0oOo0o + 172) & (-2)) + 32;
        goto L17
    L5:
        if (r4 != (-716191081)) goto L7;
        r42 = oO0o0O0O0o0o0oOo0o + 36;
        goto L9
    L7:
        if (r4 == 25187575) goto L10;
        r42 = oO0o0O0O0o0o0oOo0o + 156;
        goto L9
    L10:
        r42 = oO0o0O0O0o0o0oOo0o + 208;
        goto L9
    }

    public String categoryContent(String r7, String r8, boolean r9, HashMap<String, String> r10) {
        LinkedHashMap r92 = new LinkedHashMap();
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8697;
        String r02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-54, 71, -54, 84, -54, 67, -54, 71});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12200;
        String r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{102, 10, 102, 25, 102, 14, 102, 10});
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17895;
        r92.put(r02, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r10, r2, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[0])));
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5845;
        String r03 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{-91, 29, -91, 1, -91, 5, -91, 22});
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16012);
        String r23 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{-49, 19, -49, 15, -49, 11, -49, 24});
        int r42 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29473);
        r92.put(r03, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r10, r23, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[0])));
        int r24 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9036);
        r92.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r24, new byte[]{72, -86, 72, -90, 72, -84, 72, -72, 72, -123, 72, -78, 72, -68}), r7);
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24640;
        String r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{-29, 39, -29, 51, -29, 54, -29, 15, -29, 35, -29, 47, -29, 37, -29, 49});
        int r05 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24506;
        r92.put(r72, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r05, new byte[0]));
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29845);
        String r74 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r73, new byte[]{-69, -110, -69, -114, -69, -109, -69, -107});
        int r06 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8128);
        String r07 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r06, new byte[]{-122, 111, -122, 115, -122, 110, -122, 104});
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1486);
        r92.put(r74, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r10, r07, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r43, new byte[0])));
        int r08 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32653;
        String r75 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r08, new byte[]{124, -102, 124, -105, 124, -98, 124, -117});
        int r09 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32342;
        String r010 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r09, new byte[]{-116, 20, -58, 73, -29, 104, -15, -23});
        int r25 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32701;
        r92.put(r75, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r10, r010, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r25, new byte[0])));
        int r102 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29181;
        r92.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r102, new byte[]{-110, -14, -110, -20}), r8);
        int r103 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8386;
        JsonObject r76 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r103, new byte[]{-89, 127, -89, 48, -89, 34, -89, 58, -89, 123, -89, 59, -89, 51, -89, 32, -89, 7, -89, 42, -89, 63, -89, 58, -89, 46, -89, 62, -89, 54, -89, 112, -89, 51, -89, 34, -89, 48, -89, 38, -89, 33, -89, 43, -89, 25, -89, 49, -89, 122}), r92);
        int r104 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7169);
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(r8, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(O0oOoOoO0O0O0O0o0O(r76.getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r104, new byte[]{-31, -103, -31, -113, -31, -102, -31, -99, -31, -125, -31, -102})))), 0, 0, 0);
    }

    public String detailContent(List<String> r11) {
        String r112 = r11.get(0);
        HashMap r1 = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9903;
        String r22 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{97, 13, 97, 23, 97, 25});
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4275);
        r1.put(r22, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[0]));
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17460;
        String r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r42, new byte[]{47, 1, 47, 13, 47, 50, 47, 24, 47, 4, 47, 1, 47, 12, 47, 6});
        int r43 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3045;
        r1.put(r3, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r43, new byte[0]));
        int r44 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25952;
        String r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r44, new byte[]{-90, 26, -90, 23, -90, 31, -90, 31});
        int r45 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17130);
        r1.put(r32, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r45, new byte[0]));
        int r46 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32764;
        String r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r46, new byte[]{-124, -96, -124, -71, -124, -67, -124, -67, -124, -79});
        int r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-511);
        r1.put(r33, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[0]));
        int r34 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8232;
        r1.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r34, new byte[]{115, -51, 115, -43, 115, -35, 115, -25, 115, -42, 115, -38}), r112);
        int r52 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12958;
        String r35 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{23, 20, 23, 2, 23, 20, 23, 20, 23, 14, 23, 8, 23, 9, 23, 56, 23, 14, 23, 3});
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24837;
        r1.put(r35, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r53, new byte[0]));
        int r54 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12472;
        JsonObject r12 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{89, 106, 89, 36, 89, 53, 89, 44, 89, 106, 89, 43, 89, 32, 89, 50, 89, 26, 89, 51, 89, 44, 89, 33, 89, 32, 89, 42, 89, 106, 89, 55, 89, 32, 89, 54, 89, 48, 89, 41, 89, 49, 89, 26, 89, 51, 89, 119}), r1);
        int r55 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25230;
        JsonObject r13 = r12.getAsJsonObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r55, new byte[]{103, -91, 103, -78, 103, -92, 103, -94, 103, -69, 103, -93}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r36 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int r56 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10646;
        r36.oO0o0o0O0O0oOoOo0o(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r13, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r56, new byte[]{28, 47, 28, 54, 28, 61, 28, 6, 28, 55, 28, 56, 28, 52, 28, 60})));
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26889);
        r36.oO0O0O0O0oOoO0O0Oo(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r13, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{-98, 48, -98, 41, -98, 34, -98, 25, -98, 50, -98, 39, -98, 33})));
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9635);
        r36.o0o0o0O0O0OoO0oOo0(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r13, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[]{-122, 3, -122, 26, -122, 17, -122, 42, -122, 12, -122, 16, -122, 20, -122, 7})));
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29490;
        r36.o0o0o0OoOo0o0oO0oO(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r13, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r63, new byte[]{14, 62, 14, 39, 14, 44, 14, 23, 14, 41, 14, 58, 14, 45, 14, 41})));
        int r57 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28231;
        r36.oO0oO0oOo0oO0oO0Oo(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r13, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r57, new byte[]{-7, 113, -7, 104, -7, 99, -7, 88, -7, 99, -7, 104, -7, 114, -7, 101, -7, 102, -7, 105, -7, 88, -7, 116, -7, 100, -7, 104, -7, 117, -7, 98})));
        int r64 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10091;
        r36.o0OoO0o0Oo0o0o0OoO(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r13, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r64, new byte[]{29, -47, -114, -68, -57, 13, -29, -21, 113, -69, -72, -114, 92, 2, 46, 84, -105, 111})));
        int r65 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5301);
        r36.o0OoOoOo0O0OoOoOo0(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r13, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r65, new byte[]{-101, 119, -101, 110, -101, 101, -101, 94, -101, 101, -101, 104, -101, 115, -101, 100, -101, 98, -101, 117, -101, 110, -101, 115})));
        int r58 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1433;
        String r59 = O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r13, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r58, new byte[]{46, 120, 46, 97, 46, 106, 46, 81, 46, 108, 46, 98, 46, 123, 46, 124, 46, 108}));
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10541);
        String r66 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{-106, -71, -106, -62, -106, -66, -106, -116, -106, -66, -106, -106, -106, -66, -106, -112, -106, -65});
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9600;
        r36.o0O0oO0O0oO0O0o0Oo(r59.replaceAll(r66, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r72, new byte[0])));
        ArrayList r0 = new ArrayList();
        int r67 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-627);
        Iterator r14 = r13.getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r67, new byte[]{27, -45, 27, -53, 27, -61, 27, -7, 27, -62, 27, -49, 27, -49, 27, -50, 27, -56, 27, -49, 27, -37, 27, -57, 27, -58, 27, -58})).iterator();
    L4:
        if (r14.hasNext() == false) goto L6;
        JsonObject r510 = ((JsonElement) r14.next()).getAsJsonObject();
        HashMap r68 = new HashMap();
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22848);
        String r74 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r73, new byte[]{9, -112, 4, -106, -126, 16, -63, 82, -32, -6, -16, 44, -8, 83, -4, 122, -2, 102, 127, 106});
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4469);
        r68.put(r74, r510.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r9, new byte[]{30, -87, 30, -91, 30, -90, 30, -90, 30, -81, 30, -87, 30, -66, 30, -93, 30, -91, 30, -92})).getAsString());
        int r75 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21828);
        String r76 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r75, new byte[]{46, 89, 46, 84, 46, 84, 46, 85, 46, 91, 46, 92, 46, 72, 46, 84, 46, 93, 46, 93, 46, 111, 46, 88, 46, 82});
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14557);
        r68.put(r76, r510.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r92, new byte[]{125, 23, 125, 27})).getAsString());
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15988);
        String r77 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r8, new byte[]{118, 68, -69, 118, 93, -24, 46, -103, -105, 10, 75, -43});
        int r93 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25179;
        r68.put(r77, r510.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r93, new byte[]{-41, 58, -41, 34, -41, 42, -41, 16, -41, 33, -41, 45})).getAsString());
        int r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3646;
        String r78 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{107, -56, 107, -47, 107, -38, 107, -31, 107, -54, 107, -47, 107, -43, 107, -37, 107, -48});
        int r94 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9265);
        r68.put(r78, r510.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r94, new byte[]{-71, -35, -71, -59, -71, -51, -71, -9, -71, -37, -71, -63, -71, -58, -71, -55, -71, -51})).getAsString());
        int r83 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10229);
        String r79 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r83, new byte[]{40, 68, 40, 82, 40, 85, 40, 120, 40, 83, 40, 78, 40, 74, 40, 66});
        int r84 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25785);
        r68.put(r79, r510.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r84, new byte[]{-112, 110, -56, 115, -28, 113, -14, 94, -7, 116, 124, -23, 62, 45, 31, 69})).getAsString());
        String r69 = oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.toJson(r68).getBytes());
        o0o0oO0o0O0O0OoOo0 r710 = new o0o0oO0o0O0O0OoOo0();
        r710.o0OoO0oO0oOoO0O0oO = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{-43, -108, -43, -119, -43, -108, -43, -116, -43, -123}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26798), r510);
        r710.oOo0Oo0oO0Oo0O0Oo0 = r69;
        r0.add(r710);
        goto L4
    L6:
        oOoO0O0O0o0oOoOoO0 r113 = new oOoO0O0O0o0oOoOoO0(0);
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13434);
        r113.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r15, new byte[]{106, -113, -74, -6, 105, -58, 117, 106}), r0);
        oO0o0O0O0o0o0oOo0o r114 = r113.oOo0Oo0oO0Oo0O0Oo0();
        r36.oO0OoOoO0o0Oo0Oo0o(r114.oOo0Oo0oO0Oo0O0Oo0);
        r36.O0oOoO0O0Oo0OoOo0o(r114.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r36);
    }

    public String homeContent(boolean r15) {
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7811);
        JsonObject r152 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{-25, 67, -25, 12, -25, 30, -25, 6, -25, 71, -25, 7, -25, 15, -25, 28, -25, 59, -25, 17, -25, 31, -25, 23, -25, 5, -25, 78, -25, 14, -25, 10, -25, 15, -25, 9, -25, 33, -25, 9, -25, 74}), new HashMap());
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6362);
        JsonArray r153 = r152.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-49, 51, -25, -59, -13, -93, 121, -99, 60, -104, 30, 14}));
        ArrayList r02 = new ArrayList();
        LinkedHashMap r12 = new LinkedHashMap();
        Iterator r154 = r153.iterator();
    L4:
        if (r154.hasNext() == false) goto L65;
        JsonObject r2 = ((JsonElement) r154.next()).getAsJsonObject();
        String r4 = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{95, -22, 95, -25}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6191, r2);
        r02.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r4, O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{46, 54, 46, 56, 46, 55, 46, 62}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3472, r2), null));
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9545;
        if (r2.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-76, -67, -76, -94, -76, -75})) == false) goto L4;
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9313);
        if (r2.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{3, -39, 3, -57, 3, -45})).isJsonArray() == false) goto L4;
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32115);
        JsonArray r22 = r2.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{86, -100, 43, 11, 21, -37}));
        if (r22.isEmpty() == true) goto L4;
        ArrayList r53 = new ArrayList();
        Iterator r23 = r22.iterator();
    L13:
        if (r23.hasNext() == false) goto L62;
        JsonObject r7 = ((JsonElement) r23.next()).getAsJsonObject();
        String r82 = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-92, -36, -92, -46, -92, -35, -92, -44}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19446, r7);
        int r10 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26918;
        if (r82.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r10, new byte[]{-9, -69, -5, -122, -3, -108, 126, -90, -65, 8, -33, -57, -17, -81, -9, -118})) == true) goto L16;
        int r11 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23755);
        JsonArray r72 = r7.getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r11, new byte[]{53, -60, 53, -64, 53, -42, 53, -62}));
        ArrayList r9 = new ArrayList();
        Iterator r73 = r72.iterator();
    L30:
        if (r73.hasNext() == false) goto L47;
        String r112 = ((JsonElement) r73.next()).getAsString();
        int r122 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7840);
        if (r112.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r122, new byte[]{-116, 25, 77, -104})) == true) goto L34;
        r9.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r112.trim(), r112.trim()));
    L34:
        oO0o0O0O0o0o0oOo0o = 40;
        if ((27 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L30;
        int r113 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-117143951);
        if (r113 == (-1425075853)) goto L45;
        if (r113 != (-117143951)) goto L40;
        int r114 = oO0o0O0O0o0o0oOo0o + 82;
    L42:
        oO0o0O0O0o0o0oOo0o = r114 & (-2);
        goto L30
    L40:
        if (r113 == 91188192) goto L43;
        r114 = oO0o0O0O0o0o0oOo0o + 70;
        goto L42
    L43:
        r114 = oO0o0O0O0o0o0oOo0o + 202;
        goto L42
    L45:
        r114 = ((oO0o0O0O0o0o0oOo0o + 4) & (-2)) + 60;
        goto L42
    L47:
        if (r9.isEmpty() == true) goto L49;
        O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(r82, r82, r9, r53);
    L49:
        oO0o0O0O0o0o0oOo0o = 46;
        if ((63 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L13;
        int r74 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1692684069;
        if (r74 != 942892885) goto L54;
        int r75 = oO0o0O0O0o0o0oOo0o + 28;
    L57:
        oO0o0O0O0o0o0oOo0o = r75 & (-2);
        goto L13
    L54:
        if (r74 == 1495300130) goto L59;
        if (r74 == 1692684069) goto L58;
        r75 = oO0o0O0O0o0o0oOo0o + 88;
        goto L57
    L58:
        r75 = oO0o0O0O0o0o0oOo0o + 92;
        goto L57
    L59:
        r75 = oO0o0O0O0o0o0oOo0o + 44;
        goto L57
    L16:
        int r76 = oO0o0O0O0o0o0oOo0o;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r76, 120, 7, 1, r76) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L13;
        int r77 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 542053199;
        if (r77 != (-743504876)) goto L21;
        int r78 = oO0o0O0O0o0o0oOo0o + 46;
    L24:
        oO0o0O0O0o0o0oOo0o = r78 & (-2);
        goto L13
    L21:
        if (r77 == (-448200432)) goto L26;
        if (r77 == 542053199) goto L25;
        r78 = oO0o0O0O0o0o0oOo0o + 164;
        goto L24
    L25:
        r78 = oO0o0O0O0o0o0oOo0o + 198;
        goto L24
    L26:
        r78 = oO0o0O0O0o0o0oOo0o + 124;
        goto L24
    L62:
        if (r53.isEmpty() == true) goto L4;
        r12.put(r4, r53);
        goto L4
    L65:
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r02, r12);
    }

    public String homeVideoContent() {
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14998);
        JsonObject r0 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{-19, 28, -19, 83, -19, 65, -19, 89, -19, 24, -19, 88, -19, 80, -19, 67, -19, 100, -19, 78, -19, 86, -19, 72, -19, 86, -19, 93, -19, 18, -19, 78, -19, 66, -19, 76, -19, 74, -19, 127, -19, 75, -19, 79, -19, 86, -19, 80, -19, 116, -19, 92, -19, 27}), new HashMap());
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8229);
        JsonObject r02 = r0.getAsJsonObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-107, -59, -107, -45, -107, -58, -107, -63, -107, -33, -107, -58}));
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6146;
        JsonArray r13 = r02.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{107, 94, -75, -9, -38, -91, 109, 14}));
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10921;
        JsonArray r03 = r02.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{89, 57, 44, -60, -106, 60, 75, 66, -91, -53, -46, -87, -23, 13, -12, -37, -6, 53, 125, 72}));
        HashMap r3 = new HashMap();
        JsonObject r04 = r03.get(0).getAsJsonObject();
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26519);
        String r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-74, -21, -74, -7, -74, -19, -74, -24});
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10725);
        r3.put(r5, r04.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{6, 74, 6, 89, 6, 78, 6, 74})).getAsString());
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1891);
        String r62 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r72, new byte[]{123, -9, -67, -72, -34, -112, -17, 21, -9, -25, 123, -75, 61, -118});
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22990);
        r3.put(r62, r04.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r73, new byte[]{62, -39, 62, -43, 62, -33, 62, -53, 62, -10, 62, -63, 62, -49})).getAsString());
        int r05 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23447);
        String r06 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r05, new byte[]{-112, -50, -112, -46, -112, -49, -112, -55});
        JsonObject r14 = r13.get(0).getAsJsonObject();
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30998);
        r3.put(r06, r14.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{-76, 8, -76, 20, -76, 9, -76, 15})).getAsString());
        int r07 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29944);
        String r08 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r07, new byte[]{103, -67, 103, -94});
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25884);
        r3.put(r08, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{-76, 124}));
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27224;
        JsonObject r09 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r15, new byte[]{-61, 63, -61, 113, -61, 96, -61, 121, -61, 63, -61, 126, -61, 117, -61, 103, -61, 79, -61, 99, -61, 117, -61, 113, -61, 98, -61, 115, -61, 120, -61, 63, -61, 99, -61, 115, -61, 98, -61, 117, -61, 117, -61, 126, -61, 79, -61, 102, -61, 34}), r3);
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5402;
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0oOoOoO0O0O0O0o0O(r09.getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r23, new byte[]{34, -111, 34, -121, 34, -110, 34, -107, 34, -117, 34, -110}))));
    }

    public void init(Context r8, String r9) {
        super.init(r8, r9);
        JSONObject r82 = new JSONObject(new String(MyCrypto.extDe(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r9))));
        this.o0o0o0oOoO0oOo0OoO = r82;
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25738);
        String r83 = r82.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-111, -76, -111, -77, -111, -81, -111, -88}));
        byte[] r92 = {-31, -101};
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 712885741;
        if (r02 == 202396532) goto L10;
        if (r02 != 712885741) goto L6;
    L7:
        int r03 = oO0o0O0O0o0o0oOo0o + 206;
    L8:
        oO0o0O0O0o0o0oOo0o = r03 & (-2);
        String r93 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21934, r92);
        switch(((-1912138294) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1912138294: goto L18;
            case -1099661097: goto L17;
            case -563506301: goto L16;
            case 1754597028: goto L15;
            default: goto L13;
        };
    L13:
        int r04 = oO0o0O0O0o0o0oOo0o + 6;
    L14:
        oO0o0O0O0o0o0oOo0o = r04 & (-2);
        String[] r84 = r83.split(r93);
        switch((344956496 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case 344956496: goto L26;
            case 452163427: goto L25;
            case 795767534: goto L24;
            case 1321002075: goto L23;
            default: goto L21;
        };
    L21:
        int r94 = oO0o0O0O0o0o0oOo0o + 242;
    L22:
        oO0o0O0O0o0o0oOo0o = r94 & (-2);
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(r84);
        final int r95 = 0;
        Runnable r85 = new oO0o0o0OoOo0oO0o0O(this, r95);
        switch(((-868066194) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -868066194: goto L34;
            case -304106857: goto L33;
            case 770607249: goto L32;
            case 1557641104: goto L31;
            default: goto L29;
        };
    L29:
        int r05 = oO0o0O0O0o0o0oOo0o + 74;
    L30:
        oO0o0O0O0o0o0oOo0o = r05 & (-2);
        AwInit.execute(r85);
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1458493428;     // Catch: Exception -> L47
        if (r3 != (-248374012)) goto L39;
        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 228) & (-2)) + 26) & (-2);     // Catch: Exception -> L47
    L45:
        HashMap r32 = new HashMap();     // Catch: Exception -> L47
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5296;     // Catch: Exception -> L47
        String r42 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{-33, 16, -17, -46, -9, -88, 123, -122, 61, -125, -98, -98, -49, 25, 103, -31, -77, -67, -39, -106});     // Catch: Exception -> L47
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25284);     // Catch: Exception -> L47
        r32.put(r42, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[0]));     // Catch: Exception -> L47
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13994);     // Catch: Exception -> L47
        String r43 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{-125, 49, -125, 43, -125, 7, -125, 49, -125, 54, -125, 43, -125, 44, -125, 57, -125, 52, -125, 52});     // Catch: Exception -> L47
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13346;     // Catch: Exception -> L47
        r32.put(r43, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r53, new byte[]{93, 33}));     // Catch: Exception -> L47
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28558;     // Catch: Exception -> L47
        JsonObject r33 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r54, new byte[]{112, -83, 112, -30, 112, -16, 112, -24, 112, -87, 112, -23, 112, -31, 112, -14, 112, -43, 112, -5, 112, -3, 112, -21, 112, -30, 112, -26, 112, -17, 112, -94, 112, -5, 112, -3, 112, -7, 112, -27, 112, -55, 112, -31, 112, -90}), r32);     // Catch: Exception -> L47
        int r55 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17554);     // Catch: Exception -> L47
        JsonObject r34 = r33.getAsJsonObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r55, new byte[]{-101, -71, -101, -81, -101, -70, -101, -67, -101, -93, -101, -70}));     // Catch: Exception -> L47
        int r44 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26603);     // Catch: Exception -> L47
        JsonObject r35 = r34.getAsJsonObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r44, new byte[]{78, -125, 78, -124, 78, -111, 78, -121, 78, -83, 78, -102, 78, -98, 78, -105, 78, -111}));     // Catch: Exception -> L47
        int r56 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13950;     // Catch: Exception -> L47
        String r36 = r35.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r56, new byte[]{-45, -6, -45, -31, -45, -27, -45, -21, -45, -32})).getAsString();     // Catch: Exception -> L47
    L48:
        this.O0o0oOoOo0oOoO0o0O = r36;
        final int r45 = 1;
        AwInit.execute(new oO0o0o0OoOo0oO0o0O(this, r45));
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6668;
        String r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r37, new byte[]{27, -15, 27, -41, 27, -63, 27, -42, 27, -119, 27, -27, 27, -61, 27, -63, 27, -54, 27, -48});
        byte[] r38 = {64, 66, 64, 97, 64, 119, 64, 101};
        int r46 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26386;
        int r57 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2090213830);
        if (r57 != (-2090213830)) goto L51;
        int r58 = oO0o0O0O0o0o0oOo0o + 170;
    L55:
        oO0o0O0O0o0o0oOo0o = r58 & (-2);
        String r39 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r46, r38);
        switch(((-412389329) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -508166636: goto L66;
            case -412389329: goto L65;
            case 37969633: goto L64;
            case 2055608760: goto L63;
            default: goto L61;
        };
    L61:
        int r47 = oO0o0O0O0o0o0oOo0o + 176;
    L62:
        oO0o0O0O0o0o0oOo0o = r47 & (-2);
        HashMap r48 = this.O0oOoOoO0O0O0O0o0O;
        r48.put(r2, r39);
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1729377197);
        if (r22 != (-1729377197)) goto L70;
        int r23 = oO0o0O0O0o0o0oOo0o + 26;
    L72:
        oO0o0O0O0o0o0oOo0o = r23 & (-2);
        byte[] r06 = {1, -89, 0, -112, 0, 26, -128, 89, -64, 110, 96, 123};
        int r24 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19774);
        switch((2120757025 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -896206949: goto L83;
            case -604482701: goto L82;
            case 332651691: goto L81;
            case 698263239: goto L80;
            case 2120757025: goto L79;
            default: goto L77;
        };
    L77:
        int r310 = oO0o0O0O0o0o0oOo0o + 108;
    L78:
        oO0o0O0O0o0o0oOo0o = r310 & (-2);
        String r07 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r24, r06);
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11588;
        r48.put(r07, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r25, new byte[]{-90, -25, -90, -29, -90, -27}));
        int r08 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30486);
        String r86 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r08, new byte[]{-70, 37, -70, 6, -70, 3, -70, 4, -70, 14});
        StringBuilder r09 = new StringBuilder();
        r09.append(System.currentTimeMillis());
        byte[] r96 = new byte[0];
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5689;
        switch((444079289 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case 444079289: goto L92;
            case 1347966898: goto L91;
            case 1365961489: goto L90;
            case 1659037805: goto L89;
            case 1822061582: goto L88;
            default: goto L86;
        };
    L86:
        int r26 = oO0o0O0O0o0o0oOo0o;
    L87:
        oO0o0O0O0o0o0oOo0o = r26 & (-2);
        String r97 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, r96);
        switch((1370629015 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case 1370629015: goto L100;
            case 1747767975: goto L99;
            case 1966983573: goto L98;
            case 2044486465: goto L97;
            default: goto L95;
        };
    L95:
        int r12 = oO0o0O0O0o0o0oOo0o + 144;
    L96:
        oO0o0O0O0o0o0oOo0o = r12 & (-2);
        r09.append(r97);
        r48.put(r86, com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(r09.toString()));
        return;
    L97:
        r12 = oO0o0O0O0o0o0oOo0o + 72;
        goto L96
    L98:
        r12 = ((oO0o0O0O0o0o0oOo0o + 242) & (-2)) + 152;
        goto L96
    L99:
        r12 = oO0o0O0O0o0o0oOo0o + 226;
        goto L96
    L100:
        r12 = oO0o0O0O0o0o0oOo0o + 204;
        goto L96
    L88:
        r26 = (oO0o0O0O0o0o0oOo0o & (-2)) + 240;
        goto L87
    L89:
        r26 = ((oO0o0O0O0o0o0oOo0o + 214) & (-2)) + 30;
        goto L87
    L90:
        r26 = oO0o0O0O0o0o0oOo0o + 118;
        goto L87
    L91:
        r26 = oO0o0O0O0o0o0oOo0o + 84;
        goto L87
    L92:
        r26 = oO0o0O0O0o0o0oOo0o + 226;
        goto L87
    L79:
        r310 = oO0o0O0O0o0o0oOo0o + 80;
        goto L78
    L80:
        r310 = ((oO0o0O0O0o0o0oOo0o + 222) & (-2)) + 4;
        goto L78
    L81:
        r310 = ((oO0o0O0O0o0o0oOo0o + 80) & (-2)) + 152;
        goto L78
    L82:
        r310 = oO0o0O0O0o0o0oOo0o + 220;
        goto L78
    L83:
        r310 = ((oO0o0O0O0o0o0oOo0o + 28) & (-2)) + 142;
        goto L78
    L70:
        if (r22 == 182775635) goto L73;
        r23 = oO0o0O0O0o0o0oOo0o + 10;
        goto L72
    L73:
        r23 = ((oO0o0O0O0o0o0oOo0o + 92) & (-2)) + 168;
        goto L72
    L63:
        r47 = ((oO0o0O0O0o0o0oOo0o + 216) & (-2)) + 116;
        goto L62
    L64:
        r47 = oO0o0O0O0o0o0oOo0o + 12;
        goto L62
    L65:
        r47 = oO0o0O0O0o0o0oOo0o + 4;
        goto L62
    L66:
        r47 = ((oO0o0O0O0o0o0oOo0o + 188) & (-2)) + 252;
        goto L62
    L51:
        if (r57 != (-2068656547)) goto L53;
        r58 = oO0o0O0O0o0o0oOo0o + 84;
        goto L55
    L53:
        if (r57 == (-297851653)) goto L56;
        r58 = oO0o0O0O0o0o0oOo0o + 106;
        goto L55
    L56:
        r58 = oO0o0O0O0o0o0oOo0o + 208;
        goto L55
    L39:
        if (r3 == (-241921654)) goto L43;
        if (r3 == 1458493428) goto L42;
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 96) & (-2);     // Catch: Exception -> L47
        goto L45
    L42:
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 108) & (-2);     // Catch: Exception -> L47
        goto L45
    L43:
        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 46) & (-2);     // Catch: Exception -> L47
    L47:
        int r311 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23369);
        r36 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r311, new byte[0]);
        goto L48
    L31:
        r05 = ((oO0o0O0O0o0o0oOo0o + 182) & (-2)) + 18;
        goto L30
    L32:
        r05 = oO0o0O0O0o0o0oOo0o + 238;
        goto L30
    L33:
        r05 = ((oO0o0O0O0o0o0oOo0o + 32) & (-2)) + 164;
        goto L30
    L34:
        r05 = oO0o0O0O0o0o0oOo0o + 198;
        goto L30
    L23:
        r94 = oO0o0O0O0o0o0oOo0o + 32;
        goto L22
    L24:
        r94 = ((oO0o0O0O0o0o0oOo0o + 144) & (-2)) + 68;
        goto L22
    L25:
        r94 = oO0o0O0O0o0o0oOo0o + 184;
        goto L22
    L26:
        r94 = oO0o0O0O0o0o0oOo0o + 60;
        goto L22
    L15:
        r04 = oO0o0O0O0o0o0oOo0o + 190;
        goto L14
    L16:
        r04 = ((oO0o0O0O0o0o0oOo0o + 164) & (-2)) + 74;
        goto L14
    L17:
        r04 = oO0o0O0O0o0o0oOo0o + 20;
        goto L14
    L18:
        r04 = oO0o0O0O0o0o0oOo0o + 140;
        goto L14
    L6:
        if (r02 != 1643636861) goto L7;
        r03 = oO0o0O0O0o0o0oOo0o + 42;
        goto L8
    L10:
        r03 = ((oO0o0O0O0o0o0oOo0o + 234) & (-2)) + 188;
        goto L8
    }

    public final JsonObject o0OoO0oO0oOoO0O0oO(String r5) {
        JSONObject r0 = this.o0o0o0oOoO0oOo0OoO;     // Catch: Exception -> L4
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3643);     // Catch: Exception -> L4
        String r02 = oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(r0.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-121, -98, -121, -111, -121, -114})));     // Catch: Exception -> L4
        JSONObject r1 = this.o0o0o0oOoO0oOo0OoO;     // Catch: Exception -> L4
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15376;     // Catch: Exception -> L4
        return O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(r5, r02, oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(r1.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{-21, 104, -11, -10})))));
    L5:
        return new JsonObject();
    }

    public final void oOo0Oo0oO0Oo0O0Oo0() {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13376);     // Catch: Exception -> L16
        JsonObject r0 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{-73, -85, -73, -28, -73, -10, -73, -18, -73, -81, -73, -17, -73, -25, -73, -12, -73, -45, -73, -20, -73, -22, -73, -96, -73, -17, -73, -20, -73, -2, -73, -44, -73, -8, -73, -4, -73, -27, -73, -29, -73, -49, -73, -25, -73, -96}), new HashMap());     // Catch: Exception -> L16
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30452;     // Catch: Exception -> L16
        JsonElement r12 = r0.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-99, -72, -99, -82, -99, -69, -99, -68, -99, -94, -99, -69}));     // Catch: Exception -> L16
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30058);     // Catch: Exception -> L16
        String r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{90, 97, 90, 97, 90, 98, 90, 99, 90, 100});     // Catch: Exception -> L16
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7981;     // Catch: Exception -> L16
        if (r22.equals(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r0, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{92, -20, 92, -32, 92, -21, 92, -22}))) == false) goto L20;
        if (r12 != null) goto L7;
        return;
    L7:
        if (r12.isJsonObject() == false) goto L22;
        JsonObject r02 = r12.getAsJsonObject();     // Catch: Exception -> L16
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18325);     // Catch: Exception -> L16
        JsonElement r03 = r02.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, new byte[]{-120, -26, -120, -29, -120, -40, -120, -9, -120, -24, -120, -12, -120, -18, -120, -13, -120, -18, -120, -24, -120, -23, -120, -40, -120, -77}));     // Catch: Exception -> L16
        if (r03 != null) goto L11;
        return;
    L11:
        if (r03.isJsonArray() == true) goto L13;
        return;
    L13:
        if (r03.getAsJsonArray().isEmpty() == true) goto L25;
        this.O0O0o0OoOo0oO0oO0o = r03.getAsJsonArray().get(0);     // Catch: Exception -> L16
        return;
    L25:
        return;
    L22:
        return;
    L20:
        return;
    L16:
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22849);
        SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{36, 111, 36, 69, 36, 84, 36, 101, 36, 87, 36, 114, 36, 21, 36, 28, 36, 9, 36, 73, 36, 79, 36, 10, 36, 78, 36, 67, 36, 65, 36, 72, 36, 88, 36, 87, 36, 19, 36, 71, 36, 91, 36, 85, 36, 65, 36, 87, 36, 80, 36, 84, 36, 90, 36, 88, 36, 81, 36, 89}));
    }

    public String playerContent(String r17, String r18, List<String> r19) {
        Map r1 = (Map) O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(r18), Map.class);
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23155);
        String r22 = (String) r1.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{69, 32, -94, -60, -47, 49, 104, -11, 52, 60, 26, 78}));
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 755;
        String r42 = (String) r1.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{-105, 45, 75, -56, -91, -65, -46, -123, -23, 17, 116, -39, 58, 41, -99, 71, -50, -8, 103, 37}));
        switch((2021178396 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1738962952: goto L10;
            case -1561288880: goto L9;
            case -616267648: goto L8;
            case 1754906485: goto L7;
            case 2021178396: goto L6;
            default: goto L4;
        };
    L4:
        int r6 = oO0o0O0O0o0o0oOo0o + 74;
    L5:
        oO0o0O0O0o0o0oOo0o = r6 & (-2);
        if (this.O0O0o0OoOo0oO0oO0o != null) goto L14;
        oOo0Oo0oO0Oo0O0Oo0();
    L14:
        StringBuilder r62 = new StringBuilder();
        r62.append(oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31832);
        r62.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r9, new byte[]{-13, 61, -7, -33, 124, -67, -66, 30, -33, 64, 111, -87, 55, -84, -101, -126, 77, -84}));
        r62.append(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(this.o0o0o0oOoO0oOo0OoO.toString()));
        String r63 = r62.toString();
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26236;     // Catch: Exception -> L54
        SimpleDateFormat r11 = new SimpleDateFormat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{-121, 85, -121, 85, -121, 85, -121, 85, -121, 1, -121, 97, -121, 97, -121, 1, -121, 72, -121, 72}), Locale.US);     // Catch: Exception -> L54
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27481;     // Catch: Exception -> L54
        r11.setTimeZone(TimeZone.getTimeZone(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{-64, 82, -64, 96, -64, 122, -64, 114, -64, 60, -64, 64, -64, 123, -64, 114, -64, 125, -64, 116, -64, 123, -64, 114, -64, 122})));     // Catch: Exception -> L54
        String r112 = r11.format(new Date());     // Catch: Exception -> L54
        int r122 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18931;     // Catch: Exception -> L54
        String r123 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.Oo0O0O0o0oOoO0o0Oo(r63, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r122, new byte[0]));     // Catch: Exception -> L54
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11991;     // Catch: Exception -> L54
        String[] r124 = r123.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{-125, 6}), 2);     // Catch: Exception -> L54
        if (r124.length == 2) goto L18;
    L22:
        int r125 = 0;
    L24:
        if (r125 >= 5) goto L55;
        JsonElement r132 = this.O0O0o0OoOo0oO0oO0o;     // Catch: Exception -> L54
        if (r132 == null) goto L55;
        if (r132.isJsonObject() == false) goto L55;
        if (r22 == null) goto L55;
        if (r22.isEmpty() == true) goto L55;
        if (r42 == null) goto L55;
        if (r42.isEmpty() == true) goto L55;
        JsonObject r133 = this.O0O0o0OoOo0oO0oO0o.getAsJsonObject();     // Catch: Exception -> L54
        int r142 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19713;     // Catch: Exception -> L54
        String r143 = O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r133, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r142, new byte[]{-62, -103, 97, 24, -80, -31, -40, 54, -20, 75}));     // Catch: Exception -> L54
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16210);     // Catch: Exception -> L54
        String r102 = O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r133, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r10, new byte[]{-44, -61, -22, 53, -11, 119, 122, -32, -67, 51, -34, -43, -17, 55}));     // Catch: Exception -> L54
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17358;     // Catch: Exception -> L54
        String r3 = O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r133, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r15, new byte[]{-118, -16, -59, 44, -30, -5, 113, 33, 56, -58, -100, 33, -50, 88, 103, 118, 51, -17, -103, -102, 76, -117, -90, 21}));     // Catch: Exception -> L54
        if (r143.isEmpty() == true) goto L55;
        if (r102.isEmpty() == true) goto L55;
        if (r3.isEmpty() == true) goto L55;
        HashMap r134 = new HashMap();     // Catch: Exception -> L54
        int r92 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9609);     // Catch: Exception -> L54
        r134.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r92, new byte[]{-46, 62, -46, 59, -46, 0, -46, 54, -46, 59}), r143);     // Catch: Exception -> L54
        int r144 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20148;     // Catch: Exception -> L54
        r134.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r144, new byte[]{63, -44, 63, -47, 63, -22, 63, -63, 63, -52, 63, -59, 63, -48}), r102);     // Catch: Exception -> L54
        int r93 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3884);     // Catch: Exception -> L54
        r134.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r93, new byte[]{-66, -56, -66, -51, -66, -10, -66, -38, -66, -58, -66, -36, -66, -37, -66, -54, -66, -52, -66, -10, -66, -64, -66, -51}), r3);     // Catch: Exception -> L54
        int r94 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20682;     // Catch: Exception -> L54
        String r32 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r94, new byte[]{-35, -106, -35, -109, -35, -88, -35, -121, -35, -104, -35, -124, -35, -98, -35, -125, -35, -98, -35, -104, -35, -103});     // Catch: Exception -> L54
        int r95 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20455;     // Catch: Exception -> L54
        r134.put(r32, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r95, new byte[]{-91, -67}));     // Catch: Exception -> L54
        int r96 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7430;     // Catch: Exception -> L54
        String r33 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r96, new byte[]{109, -62, -74, -90, 91, 53, 45, -58, -106, -81, -53, 14, 101, -43, 50, -66, 25, 30, 12, -59});     // Catch: Exception -> L54
        int r97 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6613;     // Catch: Exception -> L54
        r134.put(r33, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r97, new byte[]{-80, 4}));     // Catch: Exception -> L54
        int r34 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11460);     // Catch: Exception -> L54
        r134.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r34, new byte[]{87, 63, 87, 39, 87, 47, 87, 21, 87, 36, 87, 40}), r22);     // Catch: Exception -> L54
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17862);     // Catch: Exception -> L54
        r134.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r35, new byte[]{50, -2, 50, -13, 50, -13, 50, -14, 50, -4, 50, -5, 50, -17, 50, -13, 50, -6, 50, -6}), r42);     // Catch: Exception -> L54
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4970;     // Catch: Exception -> L54
        String r24 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, new byte[]{-34, -28});     // Catch: Exception -> L54
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8857;     // Catch: Exception -> L54
        String r36 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r43, new byte[]{9, 114});     // Catch: Exception -> L54
        int r98 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17162;     // Catch: Exception -> L54
        String[] r25 = {r24, r36, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r98, new byte[]{78, 37})};     // Catch: Exception -> L54
        int r37 = 0;
    L47:
        if (r37 >= 3) goto L52;
        String r44 = r25[r37];     // Catch: Exception -> L54
        int r103 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13001);     // Catch: Exception -> L54
        r134.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r103, new byte[]{69, 93, 69, 94, 69, 86, 69, 110, 69, 69, 69, 72, 69, 65, 69, 84}), r44);     // Catch: Exception -> L54
        int r99 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7539;     // Catch: Exception -> L54
        JsonObject r910 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r99, new byte[]{-30, -6, -30, -76, -30, -91, -30, -68, -30, -6, -30, -69, -30, -80, -30, -94, -30, -118, -30, -71, -30, -70, -30, -78, -30, -6, -30, -76, -30, -79, -30, -118, -30, -93, -30, -25}), r134);     // Catch: Exception -> L54
        int r104 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5351;     // Catch: Exception -> L54
        String r105 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r104, new byte[]{-39, 44, -39, 44, -39, 47, -39, 46, -39, 41});     // Catch: Exception -> L54
        int r152 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11627;     // Catch: Exception -> L54
        if (r105.equals(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r910, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r152, new byte[]{-104, -50, 76, 57, -90, 79, -45, 112}))) == false) goto L50;
        r37 = r37 + 1;     // Catch: Exception -> L54
        goto L47
    L50:
        StringBuilder r26 = new StringBuilder();     // Catch: Exception -> L54
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5716);     // Catch: Exception -> L54
        r26.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r64, new byte[]{-62, 68, -31, 96, 112, -11, 56, 6, -100, 82, -50, 70, 103, 58, -77, -66, -39, -30, 108, -128, 54, 20, -101, 103, 77, -22, 38, -4, 19, 71, -119, -43, 68, -72, 34, 5, -111, 90, 72, -2, 36, 41, -110, 6, 73, 114, -92, -3, 82, 100, -87, 78, -44, -2, -22, 47, -11, 123, 122, -26, 61, 48, 30, -44, 15, 55, 7, -108}));     // Catch: Exception -> L54
        r26.append(r44);     // Catch: Exception -> L54
        SpiderDebug.log(r26.toString());     // Catch: Exception -> L54
        goto L55
    L52:
        StringBuilder r27 = new StringBuilder();     // Catch: Exception -> L54
        r27.append(r112);     // Catch: Exception -> L54
        int r45 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25728);     // Catch: Exception -> L54
        r27.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r45, new byte[]{103, 59}));     // Catch: Exception -> L54
        r27.append(r125 + 1);     // Catch: Exception -> L54
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(r63, r27.toString());     // Catch: Exception -> L54
    L55:
        int r38 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26919);
        r1.remove(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r38, new byte[]{-62, 11, -62, 7, -62, 4, -62, 4, -62, 13, -62, 11, -62, 28, -62, 1, -62, 7, -62, 6}));
        HashMap r28 = new HashMap(r1);
        int r46 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23062);
        String r39 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r46, new byte[]{-105, 78, -105, 84, -105, 90});
        int r47 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25527);
        r28.put(r39, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r47, new byte[0]));
        int r310 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23274);
        String r311 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r310, new byte[]{117, -31, 117, -19, 117, -46, 117, -8, 117, -28, 117, -31, 117, -20, 117, -26});
        int r65 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2158;
        r28.put(r311, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r65, new byte[0]));
        int r48 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25867);
        String r312 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r48, new byte[]{-94, -74, 81, 5, 40, -47, -108, 63});
        int r66 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15130);
        r28.put(r312, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r66, new byte[0]));
        int r49 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5711;
        String r313 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r49, new byte[]{-117, -64, -117, -39, -117, -35, -117, -35, -117, -47});
        int r410 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28468);
        r28.put(r313, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r410, new byte[0]));
        int r411 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2247;
        String r314 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r411, new byte[]{38, 45, 19, 74, 9, -28, 4, -72, 2, 12, -127, 93, -64, -9, 96, 19, 48, 79, 24, 119});
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30653;
        r28.put(r314, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[0]));
        int r412 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14795;
        JsonObject r29 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r412, new byte[]{-84, 68, -84, 11, -84, 25, -84, 1, -84, 64, -84, 0, -84, 8, -84, 27, -84, 60, -84, 20, -84, 8, -84, 4, -84, 2, -84, 9, -84, 74, -84, 7, -84, 20, -84, 22, -84, 21, -84, 29, -84, 28, -84, 10, -84, 20, -84, 19, -84, 29, -84, 45, -84, 7, -84, 66}), r28);
        int r315 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9752);
        JsonObject r210 = r29.getAsJsonObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r315, new byte[]{-98, 106, -49, 105, 103, -11, -77, -74, -39, -115, 108, -124}));
        String r316 = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{107, 46, 107, 54, 107, 62, 107, 4, 107, 41, 107, 47, 107, 50}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10975), r210);
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9477;
        boolean r413 = r316.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{114, -68, 57, 36, 28, -44, 14, 102}));
        HashMap r53 = this.O0oOoOoO0O0O0O0o0O;
        if (r413 == false) goto L59;
        O0oOoOoO0O0O0O0o0O r16 = new O0oOoOoO0O0O0O0o0O();
        r16.o0OoOoOo0O0OoOoOo0(0);
        r16.o0o0o0O0O0OoO0oOo0(r316);
        r16.oO0o0O0O0o0o0oOo0o(r53);
        return r16.toString();
    L59:
        String r211 = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-18, -101, -18, -110}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10085, r210);
        Uri r317 = Uri.parse(r316);
        JSONObject r67 = this.o0o0o0oOoO0oOo0OoO;
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13009);
        String r68 = r67.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{117, 77, 117, 70, 117, 68, 117, 72, 117, 64, 117, 71}));
        if (r68.isEmpty() == false) goto L62;
        StringBuilder r69 = new StringBuilder();
        r69.append(r317.getScheme());
        int r911 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16845);
        r69.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r911, new byte[]{62, -23, 62, -4, 62, -4}));
        r69.append(r317.getHost());
        r68 = r69.toString();
    L62:
        String r318 = r317.getPath();
        JSONObject r72 = new JSONObject();
        int r912 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11253;
        r72.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r912, new byte[]{-62, 21, -62, 31, -62, 30, -62, 19, -62, 28, -62, 26}), r68);
        int r913 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27873;
        r72.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r913, new byte[]{-78, 89, -39, 117, -20, -2, -10, 45}), r318);
        int r414 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21722);
        r72.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r414, new byte[]{105, 110, -76, -19}), r211);
        int r319 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10734;
        String r212 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r319, new byte[]{-20, 76, -20, 69, -20, 20});
        JSONObject r320 = this.o0o0o0oOoO0oOo0OoO;
        int r415 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2082;
        r72.put(r212, r320.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r415, new byte[]{79, -116, 79, -124, 79, -42})));
        int r213 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21660;
        String r110 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r213, new byte[]{83, 91, 41, -18, 20, -69, 10, 0});
        int r214 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29760);
        r72.put(r110, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r214, new byte[]{-97, 112, 79, -62, 39, -28, 19, -98, -119, -51}));
        StringBuilder r111 = new StringBuilder();
        int r215 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19120);
        r111.append(Proxy.getProxyUrlDo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r215, new byte[]{-13, -31, -13, -44, -13, -10, -13, -34, -13, -34})));
        int r216 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13814);
        r111.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r216, new byte[]{-11, -36, 122, -115, 61, 26, -98, -34, 79, 43, -89, -50, 83, -22}));
        r111.append(Base64.encodeToString(r72.toString().getBytes(StandardCharsets.UTF_8), 10));
        String r113 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{49, -8, 49, -86, 49, -89, 49, -82, 49, -69, 49, -29, 49, -65, 49, -79, 49, -87, 49, -85, 49, -16, 49, -77, 49, -19, 49, -85, 49, -26}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30383, r111);
        O0oOoOoO0O0O0O0o0O r217 = new O0oOoOoO0O0O0O0o0O();
        r217.o0OoOoOo0O0OoOoOo0(0);
        r217.o0o0o0O0O0OoO0oOo0(r113);
        r217.o0OoO0o0Oo0o0o0OoO();
        r217.oO0o0O0O0o0o0oOo0o(r53);
        return r217.toString();
    L18:
        if (r112.equals(r124[0]) == false) goto L22;
        r125 = Math.max(0, Integer.parseInt(r124[1]));     // Catch: NumberFormatException -> L21 Exception -> L54
    L54:
        int r321 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19270;
        SpiderDebug.log(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r321, new byte[]{-122, -109, -61, 11, -31, -64, -16, -100, 120, 31, 60, 96, 30, 41, 15, 55, -121, -90, -61, -94, -31, -123, 112, -81, -72, 14, 92, 14, -82, 62, 87, 122, -85, -23, 85, -94, -86, -105, 85, 17, -86, -47, 85, 48, 42, -49, -107, 53, 74, -57, -91, 48}));
        goto L55
    L6:
        r6 = oO0o0O0O0o0o0oOo0o + 2;
        goto L5
    L7:
        r6 = ((oO0o0O0O0o0o0oOo0o + 208) & (-2)) + 242;
        goto L5
    L8:
        r6 = oO0o0O0O0o0o0oOo0o + 24;
        goto L5
    L9:
        r6 = ((oO0o0O0O0o0o0oOo0o + 196) & (-2)) + 38;
        goto L5
    L10:
        r6 = ((oO0o0O0O0o0o0oOo0o + 248) & (-2)) + 226;
        goto L5
    }

    public String searchContent(String r4, boolean r5) {
        HashMap r52 = new HashMap();
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12666);
        r52.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-5, -45, 125, -85}), r4);
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13307;
        String r42 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{-121, -117, -61, -109});
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10312;
        r52.put(r42, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{57, 8}));
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5535);
        JsonObject r44 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r43, new byte[]{-44, 73, -44, 6, -44, 20, -44, 12, -44, 77, -44, 13, -44, 5, -44, 22, -44, 49, -44, 28, -44, 9, -44, 12, -44, 24, -44, 8, -44, 0, -44, 70, -44, 4, -44, 18, -44, 7, -44, 0, -44, 30, -44, 7, -44, 47, -44, 7, -44, 76}), r52);
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25965;
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0oOoOoO0O0O0O0o0O(r44.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{58, -108, 29, 22, 14, -54, -121, 41, 67, -62, -95, -93}))));
    }
}
