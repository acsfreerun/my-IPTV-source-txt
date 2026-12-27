package com.github.catvod.spider;

import android.content.Context;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Douban extends Spider {
    public static int O0o0oOoOo0oOoO0o0O = 370620466;
    public String O0OoO0OoOoOo0oO0oO;

    public Douban() {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-215);
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-52, 54, 102, 91, 51, 99, 25, -5, 12, -74, 6, 88, -125, 30, 65, -73, -96, -86, 80, 20, 40, 92, 20, 125, 10, 99, 5, 40, -126, -25, -63, 46, -32, -43, -16, 50, 120, 73, 60, 122, -98, 36, -49, 102, 103, -19, 51, -84, -103, -49, -52, -111, -26, 8, 115, 85, -71, -79, 92, -71, -82, 85});
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2796;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{-53, 90, -53, 4, -53, 21, -53, 12, -53, 14, -53, 0, -53, 28, -53, 88, -53, 85, -53, 4, -53, 6, -53, 81, -53, 81, -53, 4, -53, 0, -53, 85, -53, 84, -53, 83, -53, 81, -53, 92, -53, 85, -53, 1, -53, 7, -53, 87, -53, 87, -53, 85, -53, 81, -53, 6, -53, 0, -53, 85, -53, 4, -53, 85, -53, 81, -53, 87, -53, 1, -53, 7, -53, 87, -53, 92, -53, 84, -53, 83});
    }

    public static ArrayList O0OoO0OoOoOo0oO0oO(JSONArray r13) {
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1180090652);
        if (r0 == (-1185552174)) goto L8;
        if (r0 == (-1180090652)) goto L7;
        int r02 = O0o0oOoOo0oOoO0o0O + 150;
    L6:
        O0o0oOoOo0oOoO0o0O = r02 & (-2);
        ArrayList r03 = new ArrayList();
        int r2 = 0;
    L11:
        if (r2 >= r13.length()) goto L29;
        JSONObject r3 = r13.getJSONObject(r2);
        StringBuilder r4 = new StringBuilder();
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9917;
        r4.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{75, 32, -91, -43, 82, -74, -87, 8, -44, -58, 106, 57, -75, 69, 90, -84}));
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9980);
        r4.append(r3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r6, new byte[]{-14, 7, -7, 83})));
        String r42 = r4.toString();
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8980);
        String r62 = r3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r7, new byte[]{-8, -14, -8, -18, -8, -16, -8, -23, -8, -25}));
        StringBuilder r9 = new StringBuilder();     // Catch: Exception -> L15
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28710;     // Catch: Exception -> L15
        JSONObject r10 = r3.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r11, new byte[]{63, 101, 63, 125, 63, 116}));     // Catch: Exception -> L15
        int r112 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26159;     // Catch: Exception -> L15
        r9.append(r10.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r112, new byte[]{33, 17, 33, 16, 33, 13, 33, 18, 33, 30, 33, 19})));     // Catch: Exception -> L15
        int r102 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29681);     // Catch: Exception -> L15
        r9.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r102, new byte[]{116, -53, 116, -39, 116, -18, 116, -19, 116, -18, 116, -7, 116, -18, 116, -7, 116, -74, 116, -29, 116, -1, 116, -1, 116, -5, 116, -8, 116, -79, 116, -92, 116, -92, 116, -22, 116, -5, 116, -30, 116, -91, 116, -17, 116, -28, 116, -2, 116, -23, 116, -22, 116, -27, 116, -91, 116, -24, 116, -28, 116, -26, 116, -92, 116, -53, 116, -34, 116, -8, 116, -18, 116, -7, 116, -90, 116, -54, 116, -20, 116, -18, 116, -27, 116, -1, 116, -74}));     // Catch: Exception -> L15
        int r103 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();     // Catch: Exception -> L15
        StringBuilder r113 = new StringBuilder(125);     // Catch: Exception -> L15
        r113.append("ᴘ\u0ec5ܯσƹ\u0086\u0014耕䀨ꀠ倷⠣鐩쩗敩㋮ᤤ\u0ccf蘧䍛↴還젱\ue412\uf228礼㲨鹳켚枰㎟馍䲜ꙏ팈\ue9a5瓯먟\udd05溭㝥ᮆඒ蚙쌄懖ジ頹챒\ue679獆맯\udcb7\uee4e眅뮫\uddfb滈㝀ᮏ跼䛆ꌼ퇳\ue889\uf423嗢ﴷ纭뼪\udfca澺랍寔ⶽᚘଝ藔䊰ꅆ傗ꠘ呅⩤镤䫨┧\u128eॡҜɬ脄䂥\u2064逕젼搹㈤饑䳠꘦十ꧢ咡ꩋ唇ꪪ啻⪈ᕠ誟앴\ue2ef焱㣍ᱺปܡβ臫䃒ꁟ倈⠲ᐾ");     // Catch: Exception -> L15
        int r104 = r103 ^ 18661;     // Catch: Exception -> L15
        r9.append(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(r104, r113.toString()));     // Catch: Exception -> L15
        String r72 = r9.toString();     // Catch: Exception -> L15
    L30:
        StringBuilder r92 = new StringBuilder();     // Catch: Exception -> L18
        int r105 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3671);     // Catch: Exception -> L18
        r92.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r105, new byte[]{-44, 93, 13, -98, -96, -127}));     // Catch: Exception -> L18
        int r106 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2366;     // Catch: Exception -> L18
        JSONObject r32 = r3.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r106, new byte[]{118, -115, 118, -97, 118, -119, 118, -107, 118, -107, 118, -99}));     // Catch: Exception -> L18
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29299);     // Catch: Exception -> L18
        r92.append(r32.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{113, 124, 113, 107, 113, 102, 113, 127, 113, 111})));     // Catch: Exception -> L18
        String r33 = r92.toString();     // Catch: Exception -> L18
    L19:
        r03.add(new oO0O0O0O0oOoO0O0Oo(r42, r62, r72, r33));
        r2 = r2 + 1;
        O0o0oOoOo0oOoO0o0O = 76;
        if ((27 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L11;
        switch((805898338 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1473457399: goto L28;
            case 113465694: goto L27;
            case 805898338: goto L26;
            case 2041008773: goto L25;
            default: goto L23;
        };
    L23:
        int r34 = O0o0oOoOo0oOoO0o0O + 48;
    L24:
        O0o0oOoOo0oOoO0o0O = r34 & (-2);
        goto L11
    L25:
        r34 = O0o0oOoOo0oOoO0o0O + 70;
        goto L24
    L26:
        r34 = O0o0oOoOo0oOoO0o0O + 74;
        goto L24
    L27:
        r34 = O0o0oOoOo0oOoO0o0O + 40;
        goto L24
    L28:
        r34 = ((O0o0oOoOo0oOoO0o0O + 108) & (-2)) + 8;
    L18:
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23279;
        r33 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[0]);
    L15:
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24490);
        r72 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r73, new byte[0]);
        goto L30
    L29:
        return r03;
    L7:
        r02 = O0o0oOoOo0oOoO0o0O + 224;
        goto L6
    L8:
        r02 = ((O0o0oOoOo0oOoO0o0O + 106) & (-2)) + 172;
        goto L6
    }

    public static HashMap o0OoO0oO0oOoO0O0oO() {
        HashMap r0 = new HashMap();
        byte[] r2 = {116, 77, 116, 97, 116, 96, 116, 96, 116, 107, 116, 109, 116, 122, 116, 103, 116, 97, 116, 96};
        switch(((-1403143218) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1403143218: goto L10;
            case -1096155121: goto L9;
            case -374758237: goto L8;
            case 922957722: goto L7;
            case 1434400651: goto L6;
            default: goto L4;
        };
    L4:
        int r3 = O0o0oOoOo0oOoO0o0O + 126;
    L5:
        O0o0oOoOo0oOoO0o0O = r3 & (-2);
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6077;
        switch((2012105714 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1445952327: goto L18;
            case -278080482: goto L17;
            case 1823499507: goto L16;
            case 2012105714: goto L15;
            default: goto L13;
        };
    L13:
        int r5 = O0o0oOoOo0oOoO0o0O + 216;
    L14:
        O0o0oOoOo0oOoO0o0O = r5 & (-2);
        String r22 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, r2);
        byte[] r33 = {71, 122, 71, 85, 71, 86, 71, 66, 71, 24, 71, 117, 71, 91, 71, 95, 71, 79, 71, 93};
        switch(((-1132195667) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1132195667: goto L26;
            case -844140656: goto L25;
            case 262821785: goto L24;
            case 437613082: goto L23;
            default: goto L21;
        };
    L21:
        int r52 = O0o0oOoOo0oOoO0o0O + 214;
    L22:
        O0o0oOoOo0oOoO0o0O = r52 & (-2);
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10935;
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1285807719);
        if (r7 != (-1285807719)) goto L30;
        int r72 = O0o0oOoOo0oOoO0o0O + 244;
    L34:
        O0o0oOoOo0oOoO0o0O = r72 & (-2);
        r0.put(r22, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, r33));
        byte[] r23 = {46, -1, 46, -55, 46, -55, 46, -53, 46, -37, 46, -51, 46, -39};
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1913823353;
        if (r34 != (-2076317401)) goto L41;
        int r35 = O0o0oOoOo0oOoO0o0O + 182;
    L44:
        O0o0oOoOo0oOoO0o0O = r35 & (-2);
        String r24 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28577, r23);
        byte[] r36 = {25, -73, 25, -86, 25, -87, 25, -84, 25, -88, 25, -32, 25, -10, 25, -9, 25, -92, 25, -77, 25, -89, 25, -94, 25, -70, 25, -79, 25, -76, 25, -89, 25, -86, 25, -83, 25, -91, 25, -83, 25, -65, 25, -28, 25, -86, 25, -89, 25, -86, 25, -23, 25, -78, 25, -68, 25, -15, 25, -92, 25, -8, 25, -94, 25, -49, 25, -56, 25, -98, 25, -51, 25, -97, 25, -97, 25, -56, 25, -101, 25, -108, 25, -112, 25, -106, 25, -107, 25, -36, 25, -54, 25, -59, 25, -33, 25, -97, 25, -113, 25, -118, 25, -119, 25, -58, 25, -116, 25, -101, 25, -119, 25, -118, 25, -125, 25, -53, 25, -116, 25, -105, 25, -113, 25, -115};
        switch(((-517171449) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -517171449: goto L55;
            case 901073059: goto L54;
            case 1032728154: goto L53;
            case 1213299164: goto L52;
            default: goto L50;
        };
    L50:
        int r4 = O0o0oOoOo0oOoO0o0O + 244;
    L51:
        O0o0oOoOo0oOoO0o0O = r4 & (-2);
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26306);
        switch((1094618944 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1821399071: goto L63;
            case 390852004: goto L62;
            case 1094618944: goto L61;
            case 1523702232: goto L60;
            default: goto L58;
        };
    L58:
        int r54 = O0o0oOoOo0oOoO0o0O + 24;
    L59:
        O0o0oOoOo0oOoO0o0O = r54 & (-2);
        String r37 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r42, r36);
        switch(((-96069194) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1995109832: goto L71;
            case -221446044: goto L70;
            case -96069194: goto L69;
            case 1576036684: goto L68;
            default: goto L66;
        };
    L66:
        int r43 = O0o0oOoOo0oOoO0o0O + 48;
    L67:
        O0o0oOoOo0oOoO0o0O = r43 & (-2);
        r0.put(r24, r37);
        int r25 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8751);
        String r1 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r25, new byte[]{-91, 85, 82, -13, 41, 37, 20, -46, -118, 125, 69, 105, 34, -13, -111, 47, -56, -53, -28, 38});
        int r26 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
        int r27 = r26 ^ (-14645);
        r0.put(r1, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r27, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(184, "駼駞駋駘駝駝駐馞馄馟馁馑香駦駘駟駕駞駆駂馑駿駥馑馇馟馀馊馑駦駾駦馇馅馘馑駰駁駁駝駔駦駔駓駺駘駅馞馄馂馆馟馂馇馑香駺駹駥駼駽馝馑駝駘駚駔馑駶駔駒駚駞馘馑駲駙駃駞駜駔馞馄馂馟馁馟馃馆馉馄馟馀馅馂馑駢駐駗駐駃駘馞馄馂馆馟馂馇馑駼駘駒駃駞駼駔駂駂駔駟駖駔駃馞馆馟馁馟馈馟馄馁馀馑駿駔駅駥駈駁駔馞駦駸駷駸馑駼駘駟駘駡駃駞駖駃駐駜駴駟駇馞駦駘駟駕駞駆駂馑駦駘駟駕駞駆駂駦駔駒駙駐駅")));
        return r0;
    L68:
        r43 = ((O0o0oOoOo0oOoO0o0O + 18) & (-2)) + 190;
        goto L67
    L69:
        r43 = O0o0oOoOo0oOoO0o0O + 248;
        goto L67
    L70:
        r43 = O0o0oOoOo0oOoO0o0O + 138;
        goto L67
    L71:
        r43 = O0o0oOoOo0oOoO0o0O + 176;
        goto L67
    L60:
        r54 = O0o0oOoOo0oOoO0o0O + 170;
        goto L59
    L61:
        r54 = O0o0oOoOo0oOoO0o0O + 180;
        goto L59
    L62:
        r54 = ((O0o0oOoOo0oOoO0o0O + 14) & (-2)) + 150;
        goto L59
    L63:
        r54 = ((O0o0oOoOo0oOoO0o0O + 106) & (-2)) + 28;
        goto L59
    L52:
        r4 = O0o0oOoOo0oOoO0o0O + 54;
        goto L51
    L53:
        r4 = ((O0o0oOoOo0oOoO0o0O + 254) & (-2)) + 66;
        goto L51
    L54:
        r4 = ((O0o0oOoOo0oOoO0o0O + 16) & (-2)) + 158;
        goto L51
    L55:
        r4 = O0o0oOoOo0oOoO0o0O + 18;
        goto L51
    L41:
        if (r34 == 1135610687) goto L46;
        if (r34 == 1913823353) goto L45;
        r35 = O0o0oOoOo0oOoO0o0O + 8;
        goto L44
    L45:
        r35 = O0o0oOoOo0oOoO0o0O + 10;
        goto L44
    L46:
        r35 = O0o0oOoOo0oOoO0o0O + 30;
        goto L44
    L30:
        if (r7 != 42932350) goto L32;
        r72 = O0o0oOoOo0oOoO0o0O + 216;
        goto L34
    L32:
        if (r7 == 1063206019) goto L35;
        r72 = O0o0oOoOo0oOoO0o0O + 170;
        goto L34
    L35:
        r72 = O0o0oOoOo0oOoO0o0O + 44;
        goto L34
    L23:
        r52 = O0o0oOoOo0oOoO0o0O + 52;
        goto L22
    L24:
        r52 = ((O0o0oOoOo0oOoO0o0O + 222) & (-2)) + 104;
        goto L22
    L25:
        r52 = ((O0o0oOoOo0oOoO0o0O + 86) & (-2)) + 202;
        goto L22
    L26:
        r52 = O0o0oOoOo0oOoO0o0O + 58;
        goto L22
    L15:
        r5 = O0o0oOoOo0oOoO0o0O + 64;
        goto L14
    L16:
        r5 = ((O0o0oOoOo0oOoO0o0O + 46) & (-2)) + 88;
        goto L14
    L17:
        r5 = ((O0o0oOoOo0oOoO0o0O + 250) & (-2)) + 48;
        goto L14
    L18:
        r5 = ((O0o0oOoOo0oOoO0o0O + 180) & (-2)) + 184;
        goto L14
    L6:
        r3 = O0o0oOoOo0oOoO0o0O + 244;
        goto L5
    L7:
        r3 = ((O0o0oOoOo0oOoO0o0O + 60) & (-2)) + 36;
        goto L5
    L8:
        r3 = O0o0oOoOo0oOoO0o0O + 210;
        goto L5
    L9:
        r3 = O0o0oOoOo0oOoO0o0O + 170;
        goto L5
    L10:
        r3 = O0o0oOoOo0oOoO0o0O + 42;
        goto L5
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(HashMap r5) {
        StringBuilder r0 = new StringBuilder();     // Catch: Exception -> L10
        Iterator r1 = r5.keySet().iterator();     // Catch: Exception -> L10
    L4:
        if (r1.hasNext() == false) goto L8;
        String r2 = (String) r1.next();     // Catch: Exception -> L10
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10815;     // Catch: Exception -> L10
        if (r2.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{87, -53, 87, -42, 87, -56, 87, -49})) == true) goto L4;
        r0.append((String) r5.get(r2));     // Catch: Exception -> L10
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8224);     // Catch: Exception -> L10
        r0.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-29, -96}));     // Catch: Exception -> L10
        goto L4
    L8:
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.OoOo0Oo0Oo0o0o0Oo0(r0.toString());
    L10:
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8245;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[0]);
    }

    public String categoryContent(String r11, String r12, boolean r13, HashMap<String, String> r14) {
        int r132 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1139819994;
        if (r132 != (-1431538459)) goto L5;
        int r133 = ((O0o0oOoOo0oOoO0o0O + 78) & (-2)) + 82;
    L8:
        O0o0oOoOo0oOoO0o0O = r133 & (-2);
        if (r14.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25742), new byte[]{37, 100, 18, -28, 9, 55, 4, -42})) != null) goto L23;
        String r134 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17548), new byte[]{-81, -123});
        O0o0oOoOo0oOoO0o0O = 112;
        if ((27 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L24;
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 894700533;
        if (r1 == (-2064676754)) goto L22;
        if (r1 == 894700533) goto L21;
        int r15 = O0o0oOoOo0oOoO0o0O + 242;
    L20:
        O0o0oOoOo0oOoO0o0O = r15 & (-2);
        goto L24
    L21:
        r15 = O0o0oOoOo0oOoO0o0O + 246;
        goto L20
    L22:
        r15 = O0o0oOoOo0oOoO0o0O + 118;
    L24:
        String r16 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(oOo0Oo0oO0Oo0O0Oo0(r14));
        int r3 = (Integer.parseInt(r12) - 1) * 20;
        String r5 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1424, new byte[]{-9, -111, 123, -120, -67, -101, -34, -110, 111, 12});
        switch(r11.hashCode()) {
            case -1224615358: goto L96;
            case -862076656: goto L89;
            case -338503669: goto L71;
            case -290777052: goto L50;
            case 3714: goto L35;
            case 1599380656: goto L28;
            default: goto L102;
        };
    L102:
        StringBuilder r112 = new StringBuilder();
        r112.append(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18342, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(93, "㶶㶪㶪㶮㶭㷤㷱㷱㶸㶬㶱㶺㶱㷰㶺㶱㶫㶼㶿㶰㷰㶽㶱㶳㷱㶿㶮㶷㷱㶨㷬㷱㶳㶱㶨㶷㶻㷱㶬㶻㶽㶱㶳㶳㶻㶰㶺㷡㶿㶮㶷㶵㶻㶧㷣㷮㶿㶽㷪㷪㶿㶻㷮㷯㷨㷪㷧㷮㶺㶼㷬㷬㷮㷪㶽㶻㷮㶿㷮㷪㷬㶺㶼㷬㷧㷯㷨㷸㶭㶱㶬㶪㷣")));
        r112.append(r134);
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{93, 122, 93, 41, 93, 63, 93, 56, 93, 43, 93, 100}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16399, r112, r16);
        r112.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27314, new byte[]{13, -110, 13, -58, 13, -62, 13, -42, 13, -62, 13, -59, 13, -113}));
        r112.append(r3);
        String r113 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-16, -37, 120, 29, -68, 80, 94, 106, -81, 97, -41, -13, 107, -2, -75, -45, 90, -64}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22334, r112);
    L103:
        ArrayList r114 = O0OoO0OoOoOo0oO0oO(new JSONObject(O0O0o0OoOo0oO0oO0o.o0oOoO0O0oOoO0O0Oo(r113, o0OoO0oO0oOoO0O0oO())).getJSONArray(r5));
        int r122 = Integer.parseInt(r12);
        O0oOoOoO0O0O0O0o0O r135 = O0oOoOoO0O0O0O0o0O.O0O0o0OoOo0oO0oO0o();
        r135.Oo0O0o0oO0o0oOoOo0(r114);
        r135.o0o0o0OoOo0o0oO0oO(r122, Integer.MAX_VALUE, 20, Integer.MAX_VALUE);
        return r135.toString();
    L28:
        if (r11.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29999), new byte[]{-50, 42, -50, 57, -50, 54, -50, 51, -50, 7, -50, 52, -50, 49, -50, 43, -50, 44, -50, 7, -50, 44, -50, 46})) == false) goto L102;
        if (r14.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3481, new byte[]{79, -126, 117, 75})) != null) goto L32;
        String r115 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10527), new byte[]{-112, -25, -56, 63, 100, 123, 50, 96, 25, 108, 12, -27, -122, 46, 67, 126, 33, -28, 16, -95, -120, 9, 68, 87, -94, 70, 81, 100, 40, -23, -108, 55, -54, 68, 101, 99, 50, -4});
    L33:
        StringBuilder r136 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-119, 125, -119, 96, -119, 99, -119, 102, -119, 98, -119, 42, -119, 60, -119, 61, -119, 123, -119, 110, -119, 112, -119, 122, -119, 118, -119, 54, -119, 127, -119, 117, -119, 112, -119, 102, -119, 102, -119, 104, -119, 47, -119, 99, -119, 108, -119, 111, -119, 34, -119, 109, -119, 127, -119, 103, -119, 38, -119, 126, -119, 57, -119, 37, -119, 70, -119, 65, -119, 85, -119, 92, -119, 84, -119, 83, -119, 71, -119, 109, -119, 94, -119, 83, -119, 83, -119, 82, -119, 92, -119, 91, -119, 79, -119, 83, -119, 74, -119, 74, -119, 8}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12964), r136, r115);
        r136.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5256, new byte[]{7, 93, 7, 26, 7, 4, 7, 20, 7, 27, 7, 4}));
        r136.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21830), new byte[]{34, 3, 34, 92, 34, 78, 34, 86, 34, 83, 34, 92, 34, 67, 34, 6, 34, 4, 34, 84, 34, 85, 34, 3, 34, 4, 34, 80, 34, 87, 34, 3, 34, 29, 34, 27, 34, 26, 34, 22, 34, 24, 34, 77, 34, 72, 34, 25, 34, 22, 34, 21, 34, 18, 34, 68, 34, 69, 34, 17, 34, 67, 34, 19, 34, 40, 34, 47, 34, 122, 34, 125, 34, 42, 34, 32, 34, 43, 34, 45}));
        r136.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23329, new byte[]{26, 98, 26, 54, 26, 50, 26, 38, 26, 50, 26, 53, 26, 127}));
        r136.append(r3);
        r113 = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{114, -73, 114, -13, 114, -4, 114, -25, 114, -5, 114, -32, 114, -86, 114, -92, 114, -87}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12576, r136);
        r5 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14825, new byte[]{-14, 117, -14, 115, -14, 100, -14, 108, -14, 99, -14, 101, -14, 114, -14, 89, -14, 101, -14, 105, -14, 106, -14, 106, -14, 99, -14, 101, -14, 114, -14, 111, -14, 105, -14, 104, -14, 89, -14, 111, -14, 114, -14, 99, -14, 107, -14, 117});
        goto L103
    L32:
        r115 = r14.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21225, new byte[]{-52, -113, -127, -36}));
        goto L33
    L35:
        if (r11.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8235), new byte[]{-109, -126, -109, -128})) == false) goto L102;
        O0o0oOoOo0oOoO0o0O = 0;
        if ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7) != 0) goto L48;
        int r116 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1228806363;
        if (r116 == (-246551024)) goto L47;
        if (r116 != 1228806363) goto L42;
        int r117 = O0o0oOoOo0oOoO0o0O + 176;
    L44:
        O0o0oOoOo0oOoO0o0O = r117 & (-2);
        goto L48
    L42:
        if (r116 == 1302250908) goto L45;
        r117 = O0o0oOoOo0oOoO0o0O + 72;
        goto L44
    L45:
        r117 = ((O0o0oOoOo0oOoO0o0O + 88) & (-2)) + 232;
        goto L44
    L47:
        r117 = O0o0oOoOo0oOoO0o0O + 86;
    L48:
        StringBuilder r118 = new StringBuilder();
        r118.append(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20079), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(90, "\uea7e\uf57f竱㴲Ồཪއϻ膌䂇ꀕ偙⡱ᐡ詣䕬ꋴ턢棁됾娆\u2d77雥쬨斍늰\ud918泝㙵魛䶤ꛤ匑꧄퓶樞땓嫸ⴢ雋䬾ꗌ튺\ue90e璊먻\udd5d滿뜠寀궫囔ꭄ嗛⪾镚쪃\ue53a狈㥦鲚칣朞㎬᧺貁옐\ue30b\uf1ae磾㱓鹐佼➼Ꭷ觓䓅≊ᅘ裼䑽ꈞ턢\ue8bf瑢멑\udd7e\ueefa\uf730ﮟ")));
        r118.append(r134);
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{37, -93, 37, -16, 37, -26, 37, -31, 37, -14, 37, -67}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20172), r118, r16);
        r118.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1250), new byte[]{33, 82, 33, 7, 33, 0, 33, 21, 33, 6, 33, 0, 33, 73}));
        r118.append(r3);
        r113 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{20, 111, 10, 71, 5, 125, 2, -4, 1, 42, -128, -42, -64, 108, -32, 26, 112, 36}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20569, r118);
        goto L103
    L50:
        if (r11.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2281), new byte[]{118, 33, 59, 75, 29, -26, 14, -106, 7, 3, 3, -45, -127, -80, 64, -115})) == false) goto L102;
        O0o0oOoOo0oOoO0o0O = 26;
        if ((61 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L62;
        switch((1629551784 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -821250994: goto L60;
            case 905400632: goto L59;
            case 1484569989: goto L58;
            case 1629551784: goto L57;
            default: goto L55;
        };
    L55:
        int r119 = O0o0oOoOo0oOoO0o0O + 110;
    L56:
        O0o0oOoOo0oOoO0o0O = r119 & (-2);
        goto L62
    L57:
        r119 = O0o0oOoOo0oOoO0o0O + 70;
        goto L56
    L58:
        r119 = O0o0oOoOo0oOoO0o0O + 132;
        goto L56
    L59:
        r119 = O0o0oOoOo0oOoO0o0O + 156;
        goto L56
    L60:
        r119 = O0o0oOoOo0oOoO0o0O + 146;
    L62:
        if (r14.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5922, new byte[]{74, -29, 74, -1, 74, -30, 74, -28})) != null) goto L64;
        String r1110 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13977, new byte[]{-25, 61, -13, -62, -7, -80, -4, -122, -2, 25, 127, 87, 63, -8, -97, -96, 79, -125});
    L66:
        if (r14.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4969), new byte[]{36, -77, 36, -96, 36, -73, 36, -77})) != null) goto L68;
        String r137 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32031, new byte[]{17, 94, -48, -33});
    L69:
        StringBuilder r1111 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r1110);
        r1111.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17047), new byte[]{-119, -87, -119, -18, -119, -3, -119, -22, -119, -18, -119, -78}));
        r1111.append(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r137));
        String r1112 = r1111.toString();
        StringBuilder r138 = new StringBuilder();
        r138.append(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21013), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(92, "鹟콯柹뎶\ud990泋㙗ᬓ跸䚽ꌈ퇗梶㑂驒䵴⛸錤짂撿뉆套\u2cf5阠쬉旲늹复ⲝ阯䬞ꖹ튦椊듄\uda30浉뚹\udb23淊뚦嬶귓嚻ꬄ嗗⫤ᔌ\u0ac6Բˆĳ胒쁨怚ぴᡩ谱䘶⍠釥䣰\u2451鈆줬\ue4b5牶륇峳깺휖殢㗽᪇ഗ蚉쌽憞냣塙걑홸\ueb3f\uf5bf\ufaf2ﵗ纖뼫\udfc3\uefa4\uf79f\ufbc8")));
        r138.append(r1112);
        r138.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20783, new byte[]{12, 120, 12, 44, 12, 40, 12, 60, 12, 40, 12, 47, 12, 101}));
        r138.append(r3);
        r113 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{21, -108, -118, -70, 69, 3, -94, -61, 81, 53, 40, -39, 20, 107, -118, 25, -59, 37}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13161, r138);
        goto L103
    L68:
        r137 = r14.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7394, new byte[]{-37, 105, -37, 123, -37, 111, -37, 106}));
        goto L69
    L64:
        r1110 = r14.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3979, new byte[]{26, 52, 26, 41, 26, 55, 26, 48}));
        goto L66
    L71:
        if (r11.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4403), new byte[]{-120, -80, -120, -86, -120, -82, -120, -73, -120, -104, -120, -82, -120, -86, -120, -80})) == false) goto L102;
        if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L84;
        switch(((-1841076925) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1841076925: goto L82;
            case -848693205: goto L81;
            case 833683423: goto L80;
            case 1444688522: goto L79;
            case 1968749312: goto L78;
            default: goto L76;
        };
    L76:
        int r1113 = O0o0oOoOo0oOoO0o0O + 250;
    L77:
        O0o0oOoOo0oOoO0o0O = r1113 & (-2);
        goto L84
    L78:
        r1113 = O0o0oOoOo0oOoO0o0O + 136;
        goto L77
    L79:
        r1113 = O0o0oOoOo0oOoO0o0O + 228;
        goto L77
    L80:
        r1113 = O0o0oOoOo0oOoO0o0O + 132;
        goto L77
    L81:
        r1113 = O0o0oOoOo0oOoO0o0O + 188;
        goto L77
    L82:
        r1113 = O0o0oOoOo0oOoO0o0O + 232;
    L84:
        if (r14.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31937, new byte[]{-3, -97, -3, -109, -3, -103, -3, -115})) != null) goto L86;
        String r1114 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8787, new byte[]{-89, 77, -45, -9, -23, -96, -12, -112, -6, 44, 125, 81, -66, -13, 95, 58});
    L87:
        StringBuilder r139 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{-89, 40, 83, -44, -87, -92, 84, -104, 42, 7, 21, 0, 10, -78, -123, 97, 66, -63, -95, 33, -48, -58, -24, 48, -12, 69, 122, 59, 61, 110, -98, -22, 79, 55, 39, -61, 19, -79, 9, -122, 4, -38, 2, 25, 1, 82, 0, -13, 0, 96, -128, 70, -64, 99, -32, 96, 112, 43, -72, 116, 92, 51, -82, 47, 87, 115, 43, -11, 21, -94, 10, -118, -123, 21, -62, -37, 97, 40, 48, -15, -104, 52, 76, 68, -90, 121, 83, 102, -87, -32, 84, -95, 42, 21, 21, 89, -118, -9, -59, 34, 98, -119}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30215), r139, r1114);
        r139.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5457), new byte[]{72, -122, 72, -63, 72, -33, 72, -49, 72, -64, 72, -33}));
        r139.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19147, new byte[]{-33, -78, -33, -19, -33, -1, -33, -25, -33, -30, -33, -19, -33, -14, -33, -73, -33, -75, -33, -27, -33, -28, -33, -78, -33, -75, -33, -31, -33, -26, -33, -78, -33, -84, -33, -86, -33, -85, -33, -89, -33, -87, -33, -4, -33, -7, -33, -88, -33, -89, -33, -92, -33, -93, -33, -11, -33, -12, -33, -96, -33, -14, -33, -94, -33, -103, -33, -98, -33, -53, -33, -52, -33, -101, -33, -111, -33, -102, -33, -100}));
        r139.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20192), new byte[]{-30, 50, -15, 121, -8, -15, 124, 35, 62, 83, 31, 100, 15, -75}));
        r139.append(r3);
        r113 = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{-48, -68, -48, -8, -48, -9, -48, -20, -48, -16, -48, -21, -48, -95, -48, -81, -48, -94}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5475, r139);
        r5 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19873, new byte[]{-30, -37, 113, 33, -72, -56, 92, 63, 46, 79, 23, 118, 11, -2, -123, -102, 66, -127, -95, 30, 80, -44, 40, 48, 20, 75, -118, 116, 69, 127, 34, -20, 17, 45, 8, -49, 4, 15, 2, 65, 1, 96, -128, -17, -64, 40, 96, 81});
        goto L103
    L86:
        r1114 = r14.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7519), new byte[]{70, -116, 70, -127, 70, -120, 70, -99}));
        goto L87
    L89:
        if (r11.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 309, new byte[]{114, -33, 114, -35, 114, -12, 114, -61, 114, -60, 114, -33})) == false) goto L102;
        if (r14.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28162), new byte[]{-111, 122, -111, 118, -111, 124, -111, 104})) != null) goto L93;
        String r1115 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25702), new byte[]{83, 10, 83, 9, 83, 35, 83, 21, 83, 21, 83, 15});
    L94:
        StringBuilder r1310 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{76, -31, 76, -4, 76, -1, 76, -6, 76, -2, 76, -74, 76, -96, 76, -95, 76, -25, 76, -14, 76, -20, 76, -26, 76, -22, 76, -86, 76, -29, 76, -23, 76, -20, 76, -6, 76, -6, 76, -12, 76, -77, 76, -1, 76, -16, 76, -13, 76, -66, 76, -15, 76, -29, 76, -5, 76, -70, 76, -30, 76, -91, 76, -71, 76, -38, 76, -35, 76, -55, 76, -64, 76, -56, 76, -49, 76, -37, 76, -15, 76, -62, 76, -49, 76, -49, 76, -50, 76, -64, 76, -57, 76, -45, 76, -49, 76, -42, 76, -42, 76, -108}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-345), r1310, r1115);
        r1310.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3795), new byte[]{87, 51, 87, 116, 87, 106, 87, 122, 87, 117, 87, 106}));
        r1310.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22333, new byte[]{46, 127, 46, 32, 46, 50, 46, 42, 46, 47, 46, 32, 46, 63, 46, 122, 46, 120, 46, 40, 46, 41, 46, 127, 46, 120, 46, 44, 46, 43, 46, 127, 46, 97, 46, 103, 46, 102, 46, 106, 46, 100, 46, 49, 46, 52, 46, 101, 46, 106, 46, 105, 46, 110, 46, 56, 46, 57, 46, 109, 46, 63, 46, 111, 46, 84, 46, 83, 46, 6, 46, 1, 46, 86, 46, 92, 46, 87, 46, 81}));
        r1310.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24306, new byte[]{56, 52, 28, 122, 14, 112, -121, 99, 67, -13, -95, -76, 80, -35}));
        r1310.append(r3);
        r113 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{94, 105, 94, 44, 94, 32, 94, 58, 94, 33, 94, 59, 94, 114, 94, 125, 94, 127}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21366), r1310);
        r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9898), new byte[]{-119, 68, -119, 67, -119, 87, -119, 94, -119, 86, -119, 81, -119, 69, -119, 111, -119, 92, -119, 81, -119, 81, -119, 80, -119, 94, -119, 89, -119, 77, -119, 81, -119, 72, -119, 72, -119, 122, -119, 77, -119, 87, -119, 71, -119, 76, -119, 83});
        goto L103
    L93:
        r1115 = r14.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14567, new byte[]{30, 10, -113, 70, 71, -17, -93, -86}));
        goto L94
    L96:
        if (r11.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29872, new byte[]{23, -8, 23, -22, 23, -26, 23, -30, 23, -47, 23, -29, 23, -27, 23, -2, 23, -10, 23, -36, 23, -19, 23, -18, 23, -16, 23, -18, 23, -31})) == false) goto L102;
        if (r14.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29422), new byte[]{38, 8, 28, -63})) != null) goto L100;
        String r1116 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20972), new byte[]{89, -4, -84, -89, -42, 18, 107, 91, -75, -4, 90, -109, 45, 20, 22, -42, 11, 56, 5, -64, -126, -119, -63, 31, -32, -36, -16, 55, -8, 72, 124, 73, -66, 99, 95, 106, 47, -10, 23, -92, -117, -109, -59, -124});
    L101:
        StringBuilder r1311 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{47, -30, -105, -79, 75, -106, -91, -127, 82, -117, 41, 70, -108, -111, -54, 112, -27, 73, 114, -27, 57, 36, 28, -63, -114, 61, 71, 7, -93, -16, -47, -91, -24, -112, -12, 16, -6, 88, -3, 114, 126, -96, 63, 36, 31, -52, 15, -68, -121, -57, 67, -107, 33, -118, 16, -108, 8, 81, -124, 73, 66, 45, -95, 32, -48, -12, 104, 54, -76, 67, 90, 122, 45, 109, -106, -25, -53, 54, 101, -2, 50, -77, 25, 7, 12, -40, 6, 54, -125, 72, 65, -11, -96, -65, 80, 12, -88, 93, -44, 119, 106, 35}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7492, r1311, r1116);
        r1311.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29901, new byte[]{-9, -105, -9, -47, -9, -52, -9, -35, -9, -43, -9, -53}));
        r1311.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6026, new byte[]{100, -40, -78, 18, 89, 73, -84, -11, 86, 37, 43, 66, -107, -22, -54, -12, 101, 84, 50, -45, -103, 58, 76, -104, -90, 98, -45, 74, -23, -16, 116, -6, -70, 84, -35, 4, -18, -83, 119, 117, 59, -106, 29, -73, -114, -117, -57, 70, 99, -120, 49, -19, -104, -38, -52, 20, -26, 94, -13, 45, -7, -17, 124, -9, 62, 87, 31, 3, 15, -4, -121, -82, 67, -44, 33, -54, 16, -56, -120, 74}));
        r1311.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6337, new byte[]{-103, 5, -103, 81, -103, 85, -103, 65, -103, 85, -103, 82, -103, 24}));
        r1311.append(r3);
        r113 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{57, -125, -100, -79, 78, 6, -89, 65, 83, -12, -87, -71, -44, -37, 106, 65, 53, 9}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26607, r1311);
        r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22844), new byte[]{-46, 41, -46, 46, -46, 58, -46, 51, -46, 59, -46, 60, -46, 40, -46, 2, -46, 49, -46, 60, -46, 60, -46, 61, -46, 51, -46, 52, -46, 32, -46, 60, -46, 37, -46, 37, -46, 23, -46, 32, -46, 58, -46, 42, -46, 33, -46, 62});
        goto L103
    L100:
        r1116 = r14.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20744), new byte[]{-47, -91, -21, 108}));
        goto L101
    L23:
        r134 = r14.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22911), new byte[]{66, 35, 66, 63, 66, 34, 66, 36}));
        goto L24
    L5:
        if (r132 == 720714580) goto L10;
        if (r132 == 1139819994) goto L9;
        r133 = O0o0oOoOo0oOoO0o0O + 248;
        goto L8
    L9:
        r133 = O0o0oOoOo0oOoO0o0O + 134;
        goto L8
    L10:
        r133 = ((O0o0oOoOo0oOoO0o0O + 132) & (-2)) + 12;
        goto L8
    }

    public String detailContent(List<String> r2) {
        AwInit.finishActivity();
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11820;
        O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{53, 105, -31, 60, -77, -97, -106, -29, -82, 28, 120, -38, -109, -24}));
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26834;
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[0]);
    }

    public String homeContent(boolean r15) {
        ArrayList r152 = new ArrayList();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4808);
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{97, 74, 97, 77});
        String r22 = this.O0OoO0OoOoOo0oO0oO;
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2026047127);
        if (r3 != (-2026047127)) goto L5;
        int r32 = O0o0oOoOo0oOoO0o0O + 178;
    L9:
        O0o0oOoOo0oOoO0o0O = r32 & (-2);
        if (r22.isEmpty() == true) goto L24;
        String r12 = this.O0OoO0OoOoOo0oO0oO;
        switch(((-2026746835) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -2026746835: goto L22;
            case -1552872529: goto L21;
            case -625070460: goto L20;
            case 402148036: goto L19;
            default: goto L17;
        };
    L17:
        int r23 = O0o0oOoOo0oOoO0o0O + 10;
    L18:
        O0o0oOoOo0oOoO0o0O = r23 & (-2);
        r1 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(r12);
        goto L24
    L19:
        r23 = O0o0oOoOo0oOoO0o0O + 86;
        goto L18
    L20:
        r23 = O0o0oOoOo0oOoO0o0O + 66;
        goto L18
    L21:
        r23 = O0o0oOoOo0oOoO0o0O + 16;
        goto L18
    L22:
        r23 = O0o0oOoOo0oOoO0o0O + 128;
    L24:
        byte[] r24 = {-16, -11, -8, 33, 124, 83, -66, 76, -33, 110, 111, -27, -73, -85, 91, -128};
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32171;
        switch((203961919 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1666407632: goto L31;
            case -388179949: goto L30;
            case -275114200: goto L29;
            case 203961919: goto L28;
            default: goto L26;
        };
    L26:
        int r6 = O0o0oOoOo0oOoO0o0O + 108;
    L27:
        O0o0oOoOo0oOoO0o0O = r6 & (-2);
        String r7 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, r24);
        byte[] r25 = {107, 68, 107, 70, 107, 111, 107, 88, 107, 95, 107, 68};
        int r52 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1883807815);
        if (r52 != (-1883807815)) goto L35;
        int r53 = O0o0oOoOo0oOoO0o0O + 68;
    L37:
        O0o0oOoOo0oOoO0o0O = r53 & (-2);
        String r8 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2237, r25);
        byte[] r54 = {53, 61, 26, -49, -115, 60, -58, -34, -29, 11, -15, -62, 120, -70, 60, 30};
        int r26 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28696);
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1566352466;
        if (r62 != 632651924) goto L43;
        int r63 = O0o0oOoOo0oOoO0o0O + 252;
    L46:
        O0o0oOoOo0oOoO0o0O = r63 & (-2);
        String r9 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r26, r54);
        int r55 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8211;
        String r10 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r55, new byte[]{102, 113, 51, 97, 25, -15, 12, -86, -122, 4});
        int r27 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25483;
        String r11 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r27, new byte[]{-33, -25, -17, -65});
        int r28 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30495;
        String r122 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r28, new byte[]{-63, -65, -32, -121, 112, 29, 56, 82, -100, 67, 78, 98, 39, 110, 19, -16, -119, -75, -60, -65, -30, 29, -15, 87, 120, -22, 60, 39, 30, 66});
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9379);
        List r02 = Arrays.asList(new String[]{r7, r8, r9, r10, r11, r122, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-121, 5, -121, 22, -121, 25, -121, 28, -121, 40, -121, 27, -121, 30, -121, 4, -121, 3, -121, 40, -121, 3, -121, 1})});
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11816;
        String r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r64, new byte[]{13, 74, -24, 78, 8, -112, 34, -43});
        int r65 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31308;
        String r82 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r65, new byte[]{-117, -55, -97, -119, -87, 67, 109, -30});
        int r56 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19972;
        String r92 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r56, new byte[]{54, -108, -57, -111, -81, 98, -22, -75});
        int r66 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21941;
        String r102 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r66, new byte[]{83, -73, 121, -13, 93, -39, -74, -117});
        int r57 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2136;
        String r112 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r57, new byte[]{-44, -31, 40, 18, -38, -113, 49, -35});
        int r58 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26839);
        String r123 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r58, new byte[]{86, -82, 124, -22, 74, 7, 112, -50});
        int r29 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3222;
        List r210 = Arrays.asList(new String[]{r72, r82, r92, r102, r112, r123, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r29, new byte[]{86, 105, -86, -101, 113, 57, 74, -61, 112, 13})});
        int r33 = 0;
    L52:
        if (r33 >= r02.size()) goto L65;
        r152.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO((String) r02.get(r33), (String) r210.get(r33), null));
        r33 = r33 + 1;
        int r67 = O0o0oOoOo0oOoO0o0O;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r67, 16, 7, 1, r67) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L52;
        int r59 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1557835747;
        if (r59 == (-473573113)) goto L64;
        if (r59 != 1557835747) goto L59;
        int r510 = O0o0oOoOo0oOoO0o0O + 148;
    L61:
        O0o0oOoOo0oOoO0o0O = r510 & (-2);
        goto L52
    L59:
        if (r59 == 1828129221) goto L62;
        r510 = O0o0oOoOo0oOoO0o0O + 242;
        goto L61
    L62:
        r510 = O0o0oOoOo0oOoO0o0O + 92;
        goto L61
    L64:
        r510 = ((O0o0oOoOo0oOoO0o0O + 156) & (-2)) + 46;
        goto L61
    L65:
        String r03 = O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(121, "搈뉄\ud96c\uecfc瘵묙嶾껧휂毀떶媈괙嚕ꬹ헁\ueaa2甉뫔\udd34\uee83眵믄\uddb8滅㜔鯊䶴ꛁ팁\ue989\uf4f2精﵂ﻹ缧뿃徰꾝\ud7ab殙㖒᪒贓䛚⌼釛䢾␄鉛줵\ue4fe\uf233論系븭\udf47濦㞖ᮖ\u0d97蚘쌐\ue1e1\uf0ab\uf806籚빾归꿮\ud7ac\ueb95疕몋崈꺑휶\uebdb疲㪆鴆캅朼돞\ud9be沀또\udb43涠뛾嬆귐园⭘闗䪾╝ኇ७ҙɯ脛샱怨뀗\ud820氹㘰魡䷤꛰匁ꦀ퓬\uea5e\uf552竹㵿麟佢ꞟ");
        JSONObject r211 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28928), r03), null, o0OoO0oO0oOoO0O0oO()));
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1720);
        return O0oOoOoO0O0O0O0o0O.oO0o0o0O0O0oOoOo0o(r152, O0OoO0OoOoOo0oO0oO(r211.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[]{-113, 85, -113, 83, -113, 68, -113, 76, -113, 67, -113, 69, -113, 82, -113, 121, -113, 69, -113, 73, -113, 74, -113, 74, -113, 67, -113, 69, -113, 82, -113, 79, -113, 73, -113, 72, -113, 121, -113, 79, -113, 82, -113, 67, -113, 75, -113, 85}))), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(r1));
    L43:
        if (r62 == 1386863492) goto L48;
        if (r62 == 1566352466) goto L47;
        r63 = O0o0oOoOo0oOoO0o0O + 128;
        goto L46
    L47:
        r63 = O0o0oOoOo0oOoO0o0O + 46;
        goto L46
    L48:
        r63 = O0o0oOoOo0oOoO0o0O + 94;
        goto L46
    L35:
        if (r52 == (-953703133)) goto L38;
        r53 = O0o0oOoOo0oOoO0o0O + 214;
        goto L37
    L38:
        r53 = ((O0o0oOoOo0oOoO0o0O + 66) & (-2)) + 52;
        goto L37
    L28:
        r6 = O0o0oOoOo0oOoO0o0O + 252;
        goto L27
    L29:
        r6 = ((O0o0oOoOo0oOoO0o0O + 226) & (-2)) + 232;
        goto L27
    L30:
        r6 = O0o0oOoOo0oOoO0o0O + 242;
        goto L27
    L31:
        r6 = ((O0o0oOoOo0oOoO0o0O + 2) & (-2)) + 94;
        goto L27
    L5:
        if (r3 != 1072421451) goto L7;
        r32 = ((O0o0oOoOo0oOoO0o0O + 166) & (-2)) + 252;
        goto L9
    L7:
        if (r3 == 1724352483) goto L10;
        r32 = O0o0oOoOo0oOoO0o0O + 70;
        goto L9
    L10:
        r32 = ((O0o0oOoOo0oOoO0o0O + 136) & (-2)) + 170;
        goto L9
    }

    public void init(Context r2, String r3) {
        super.init(r2, r3);
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1178823291);
        if (r22 != (-1178823291)) goto L5;
        int r23 = O0o0oOoOo0oOoO0o0O + 184;
    L7:
        O0o0oOoOo0oOoO0o0O = r23 & (-2);
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r3);
        return;
    L5:
        if (r22 == (-362358919)) goto L8;
        r23 = O0o0oOoOo0oOoO0o0O + 196;
        goto L7
    L8:
        r23 = ((O0o0oOoOo0oOoO0o0O + 202) & (-2)) + 204;
        goto L7
    }
}
