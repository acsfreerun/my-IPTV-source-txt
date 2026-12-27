package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoOo0OoO0O0Oo0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oOo0OoO0O0oO0o0oOo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Hggg extends Spider {
    public static int oOoO0O0O0o0oOoOoO0 = 2054765348;
    public final LinkedHashSet O0O0o0OoOo0oO0oO0o;
    public final HashMap O0OoO0OoOoOo0oO0oO;
    public final ArrayList O0o0oOoOo0oOoO0o0O;
    public final HashMap O0oOoOoO0O0O0O0o0O;
    public final LinkedHashMap o0o0o0oOoO0oOo0OoO;
    public final HashMap o0o0oO0o0O0O0OoOo0;
    public String oO0o0O0O0o0o0oOo0o;

    public Hggg() {
        this.O0OoO0OoOoOo0oO0oO = new HashMap();
        this.O0o0oOoOo0oOoO0o0O = new ArrayList();
        this.O0oOoOoO0O0O0O0o0O = new HashMap();
        this.o0o0o0oOoO0oOo0OoO = new LinkedHashMap();
        this.O0O0o0OoOo0oO0oO0o = new LinkedHashSet();
        this.o0o0oO0o0O0O0OoOo0 = new HashMap();
    }

    public static JSONArray O0OoO0OoOoOo0oO0oO(String r4, HashMap r5) {
        JSONArray r0 = new JSONArray();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1213668608;
        if (r1 == 270707639) goto L8;
        if (r1 == 1213668608) goto L7;
        int r12 = oOoO0O0O0o0oOoOoO0 + 222;
    L6:
        oOoO0O0O0o0oOoOoO0 = r12 & (-2);
        if (r5.containsKey(r4) == false) goto L16;
        String r42 = (String) r5.get(r4);
        if (r42 == null) goto L16;
        if (r42.isEmpty() == true) goto L16;
        r0.put(r42);
    L16:
        return r0;
    L7:
        r12 = oOoO0O0O0o0oOoOoO0 + 218;
        goto L6
    L8:
        r12 = ((oOoO0O0O0o0oOoOoO0 + 234) & (-2)) + 28;
        goto L6
    }

    public static boolean O0oOoOoO0O0O0O0o0O(JSONObject r3) {
        if (r3 == null) goto L9;
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31713;
        if (r3.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-96, -4, -96, -29, -96, -18, -96, -17, -96, -27, -96, -7})) == null) goto L11;
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10965);
        if (r3.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{101, 107, 101, 116, 101, 121, 101, 120, 101, 114, 101, 110})).length() <= 0) goto L12;
        return true;
    L12:
        return false;
    L11:
        return false;
    L9:
        return false;
    }

    public final String O0o0oOoOo0oOoO0o0O(String r6, JSONObject r7) {
        byte[] r1 = {-122, 96, -61, 115, -31, -11, 112, -89};
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1684493475;
        if (r2 == 1557260425) goto L11;
        if (r2 != 1684493475) goto L6;
        int r22 = oOoO0O0O0o0oOoOoO0 + 74;
    L8:
        oOoO0O0O0o0oOoOoO0 = r22 & (-2);
        int r23 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16579;
        switch(((-514058670) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1749746641: goto L19;
            case -1002590859: goto L18;
            case -514058670: goto L17;
            case 1440377989: goto L16;
            default: goto L14;
        };
    L14:
        int r3 = oOoO0O0O0o0oOoOoO0 + 188;
    L15:
        oOoO0O0O0o0oOoOoO0 = r3 & (-2);
        String r12 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, r1);
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-966107725);
        if (r24 != (-966107725)) goto L23;
        int r25 = oOoO0O0O0o0oOoOoO0 + 126;
    L25:
        oOoO0O0O0o0oOoOoO0 = r25 & (-2);
        r7.put(r12, r6);
        switch((1945298814 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -468912780: goto L36;
            case -196506713: goto L35;
            case 1319955358: goto L34;
            case 1810509751: goto L33;
            case 1945298814: goto L32;
            default: goto L30;
        };
    L30:
        int r62 = oOoO0O0O0o0oOoOoO0 + 102;
    L31:
        oOoO0O0O0o0oOoOoO0 = r62 & (-2);
        byte[] r63 = r7.toString().getBytes();
        switch(((-1346471874) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1346471874: goto L46;
            case 81067250: goto L45;
            case 303306545: goto L43;
            case 1125257685: goto L42;
            case 2010954384: goto L41;
            default: goto L39;
        };
    L39:
        int r72 = oOoO0O0O0o0oOoOoO0 + 118;
    L40:
        oOoO0O0O0o0oOoOoO0 = r72 & (-2);
        String r64 = oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r63);
        switch((542237846 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case 347753877: goto L54;
            case 524055988: goto L53;
            case 542237846: goto L52;
            case 1106558831: goto L51;
            default: goto L49;
        };
    L49:
        int r73 = oOoO0O0O0o0oOoOoO0 + 20;
    L50:
        oOoO0O0O0o0oOoOoO0 = r73 & (-2);
        byte[] r0 = {-99, 65, -50, -25, 103, 44, -77, -50};
        int r74 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4623);
        switch(((-818079928) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1495110664: goto L63;
            case -818079928: goto L62;
            case -693706644: goto L61;
            case 890302153: goto L60;
            default: goto L57;
        };
    L57:
        int r13 = oOoO0O0O0o0oOoOoO0;
    L58:
        int r14 = r13 + 66;
    L59:
        oOoO0O0O0o0oOoOoO0 = r14 & (-2);
        return oO0O0O0O0oOoO0O0Oo.o0OoO0o0Oo0o0o0OoO(oO0Oo0o0oO0o0Oo0Oo.O0OoO0OoOoOo0oO0oO(r64, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r74, r0), null));
    L60:
        r13 = (oOoO0O0O0o0oOoOoO0 + 126) & (-2);
        goto L58
    L61:
        r14 = ((oOoO0O0O0o0oOoOoO0 + 16) & (-2)) + 220;
        goto L59
    L62:
        r14 = oOoO0O0O0o0oOoOoO0 + 58;
        goto L59
    L63:
        r14 = ((oOoO0O0O0o0oOoOoO0 + 206) & (-2)) + 186;
        goto L59
    L51:
        r73 = oOoO0O0O0o0oOoOoO0 + 180;
        goto L50
    L52:
        r73 = oOoO0O0O0o0oOoOoO0 + 244;
        goto L50
    L53:
        r73 = ((oOoO0O0O0o0oOoOoO0 + 252) & (-2)) + 186;
        goto L50
    L54:
        r73 = oOoO0O0O0o0oOoOoO0 + 110;
        goto L50
    L41:
        r72 = ((oOoO0O0O0o0oOoOoO0 + 38) & (-2)) + 114;
        goto L40
    L42:
        r72 = oOoO0O0O0o0oOoOoO0 + 240;
        goto L40
    L43:
        int r75 = oOoO0O0O0o0oOoOoO0;
    L44:
        r72 = r75 + 64;
        goto L40
    L45:
        r75 = (oOoO0O0O0o0oOoOoO0 + 158) & (-2);
        goto L44
    L46:
        r72 = oOoO0O0O0o0oOoOoO0 + 224;
        goto L40
    L32:
        r62 = oOoO0O0O0o0oOoOoO0 + 86;
        goto L31
    L33:
        r62 = ((oOoO0O0O0o0oOoOoO0 + 44) & (-2)) + 164;
        goto L31
    L34:
        r62 = ((oOoO0O0O0o0oOoOoO0 + 92) & (-2)) + 236;
        goto L31
    L35:
        r62 = oOoO0O0O0o0oOoOoO0 + 56;
        goto L31
    L36:
        r62 = ((oOoO0O0O0o0oOoOoO0 + 116) & (-2)) + 92;
        goto L31
    L23:
        if (r24 == 792804852) goto L26;
        r25 = oOoO0O0O0o0oOoOoO0 + 10;
        goto L25
    L26:
        r25 = ((oOoO0O0O0o0oOoOoO0 + 210) & (-2)) + 68;
        goto L25
    L16:
        r3 = ((oOoO0O0O0o0oOoOoO0 + 160) & (-2)) + 26;
        goto L15
    L17:
        r3 = oOoO0O0O0o0oOoOoO0 + 120;
        goto L15
    L18:
        r3 = ((oOoO0O0O0o0oOoOoO0 + 242) & (-2)) + 228;
        goto L15
    L19:
        r3 = ((oOoO0O0O0o0oOoOoO0 + 232) & (-2)) + 30;
        goto L15
    L6:
        if (r2 == 1766926789) goto L9;
        r22 = oOoO0O0O0o0oOoOoO0 + 6;
        goto L8
    L9:
        r22 = oOoO0O0O0o0oOoOoO0 + 138;
        goto L8
    L11:
        r22 = oOoO0O0O0o0oOoOoO0 + 216;
        goto L8
    }

    public String categoryContent(String r17, String r18, boolean r19, HashMap<String, String> r20) {
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29383);
        if (r17.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{25, -34, 25, -35, 25, -42, 25, -37, 25, -32})) == true) goto L32;
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4921);
        if (r17.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{-124, -27, -124, -19, -124, -19, -124, -26, -124, -35})) == true) goto L32;
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29757);
        if (r17.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r6, new byte[]{28, 62, -114, 76, 71, 99, 35, -44})) == true) goto L10;
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31984);
        boolean r52 = r18.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{75, 15}));
        HashMap r7 = this.O0OoO0OoOoOo0oO0oO;
        if (r52 == false) goto L14;
        r7.put(r17, null);
    L14:
        int r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29873;
        if (r18.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r53, new byte[]{110, 40})) == false) goto L17;
    L20:
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21345);
        String r10 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r11, new byte[]{116, 50, 116, 61, 116, 57, 116, 59, 116, 46, 116, 63, 116, 61, 116, 53, 116, 40, 116, 35});
        JSONObject r112 = new JSONObject();
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13549);
        String r12 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{11, 125, 11, 120, 11, 109, 11, 120});
        JSONObject r132 = new JSONObject();
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25182);
        r132.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r15, new byte[]{37, 44, 37, 34, 37, 36, 37, 61, 37, 43, 37, 61, 37, 19, 37, 36, 37, 38, 37, 48}), o0o0o0oOoO0oOo0OoO());
        int r152 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20573);
        r132.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r152, new byte[]{15, 18, 15, 5, 15, 17, 15, 63, 15, 19, 15, 3, 15, 5, 15, 14, 15, 5}), r17);
        int r153 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13927;
        r132.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r153, new byte[]{-103, 95, -52, -2, -26, 42, 115, 85, 57, -10, -100, -67}), (Integer.parseInt(r18) - 1) * 18);
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11713;
        r132.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r14, new byte[]{50, -106, 25, 25, -116, -37, -58, 59, -29, 112, 113, -28, 56, -82, 28, 9, -114, 87, -57, 122, 99, -8, 49, -87, -104, -111, 76, 46, 38, 72, 19, 125, 9, -32, 4, -94, 2, 15}), false);
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26817;
        r132.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-13, -32, -13, -27, -13, -31, -13, -27, -13, -8}), 18);
        JSONObject r22 = new JSONObject();
        int r8 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11441;
        String r63 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r8, new byte[]{77, 88, 77, 91, 77, 77, 77, 93, 77, 88, 77, 81, 77, 79, 77, 69, 77, 108, 77, 86, 77, 88, 77, 93, 77, 104, 77, 83, 77, 69, 77, 91, 77, 72, 77, 66});
        int r142 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26170;
        r22.put(r63, O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r142, new byte[]{17, 70, 17, 69, 17, 83, 17, 67, 17, 70, 17, 79, 17, 81, 17, 91, 17, 114, 17, 72, 17, 70, 17, 67, 17, 118, 17, 77, 17, 91, 17, 69, 17, 86, 17, 92}), r20));
        int r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23924);
        String r64 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r82, new byte[]{-57, -66, -29, -122, 113, -104, 56, -109, 28, 19, 14, 91, -121, 64, -61, -5, -31, -82, 112, -114, 56, 20});
        int r83 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29567;
        r22.put(r64, O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r83, new byte[]{-114, 37, -114, 37, -114, 36, -114, 32, -114, 32, -114, 42, -114, 19, -114, 57, -114, 43, -114, 46, -114, 37}), r20));
        int r84 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 275;
        String r65 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r84, new byte[]{118, -38, 59, 59, 29, -63, 14, -77, 7, 14, -125, -57});
        int r143 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18106;
        r22.put(r65, O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r143, new byte[]{49, -125, 49, -128, 49, -120, 49, -125, 49, -123, 49, -109}), r20));
        int r66 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16943);
        String r67 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r66, new byte[]{-29, 26, -29, 25, -29, 15, -29, 31, -29, 26, -29, 19, -29, 13, -29, 7, -29, 46, -29, 20, -29, 26, -29, 31, -29, 42, -29, 6, -29, 24, -29, 26, -29, 12});
        int r144 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2770;
        r22.put(r67, O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r144, new byte[]{-83, 119, -83, 116, -83, 98, -83, 114, -83, 119, -83, 126, -83, 96, -83, 106, -83, 67, -83, 121, -83, 119, -83, 114, -83, 71, -83, 107, -83, 117, -83, 119, -83, 97}), r20));
        JSONArray r68 = new JSONArray();
        int r85 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5687;
        if (r17.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r85, new byte[]{97, -29, 97, -30, 97, -31, 97, -26, 97, -14, 97, -21, 97, -13})) == true) goto L23;
        r68.put(r17);
    L23:
        int r86 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8385);
        r22.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r86, new byte[]{74, 18, -91, 95, 82, -13, -87, 60, 84, -62}), r68);
        int r69 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17319;
        String r610 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r69, new byte[]{14, -128, 14, -99, 14, -125, 14, -124});
        int r145 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1730;
        r22.put(r610, O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r145, new byte[]{-127, 111, -127, 114, -127, 108, -127, 107}), r20));
        int r87 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4544;
        String r611 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r87, new byte[]{-120, 28, -120, 30, -120, 11, -120, 26, -120, 24, -120, 16, -120, 13, -120, 6, -120, 32, -120, 27, -120, 22, -120, 18, -120, 32, -120, 11, -120, 23, -120, 26, -120, 18, -120, 26});
        int r146 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22849;
        r22.put(r611, O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r146, new byte[]{-62, 12, -62, 14, -62, 27, -62, 10, -62, 8, -62, 0, -62, 29, -62, 22, -62, 48, -62, 11, -62, 6, -62, 2, -62, 48, -62, 27, -62, 7, -62, 10, -62, 2, -62, 10}), r20));
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3935;
        r132.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{61, -26, 30, -81, -113, 9, -57, -41, -29, -70, 113, -104, -72, -87, 92, 18, -82, 73, 87, 123, 43, -30, -107, -76}), r22);
        Map r23 = (Map) r7.get(r17);
        if (r23 == null) goto L26;
        int r612 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2175);
        String r32 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r612, new byte[]{96, 113, 48, 100, -104, 115, 76, 115, 38, 105, 19, 111, 9, -18, 4, -97, 2, 9, -127, 84});
        int r88 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24862;
        r132.put(r32, r23.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r88, new byte[]{-53, -88, 101, -120, 50, -123, 25, 8, -116, -44, 70, 49, 35, 65, 17, -56, 8, -94, 4, 1})));
        int r613 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20086);
        String r33 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r613, new byte[]{67, 26, 67, 19, 67, 19, 67, 6, 67, 16, 67, 1});
        int r89 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28075);
        r132.put(r33, Integer.parseInt((String) r23.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r89, new byte[]{-60, -52, -60, -58, -60, -40, -60, -43, -60, -7, -60, -56, -60, -62, -60, -61, -60, -39, -60, -50, -60, -36}))));
    L26:
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2795;
        String r25 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r24, new byte[]{-33, 95, -33, 73, -33, 94, -33, 113, -33, 93, -33, 81, -33, 91, -33, 79});
        int r614 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24622);
        r132.put(r25, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r614, new byte[]{-57, 81, -57, 81, -57, 80, -57, 68, -57, 101, -57, 88, -57, 87, -57, 87, -57, 66, -57, 82, -57, 90, -57, 65}));
        int r26 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19002;
        r132.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r26, new byte[]{122, 1, -67, 93, 94, -15, -81, 41, 87, -56, 43, -89, -107, -74, -54, -122, 101, 31, 50, -52, 25, 1, 12, -37, 6, 46, 3, 91, -127, -16}), 1);
        JSONObject r54 = new JSONObject(O0o0oOoOo0oOoO0o0O(r10, r112.put(r12, r132.toString())));
        HashMap r27 = new HashMap();
        int r615 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31799);
        String r34 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r615, new byte[]{-9, 60, -9, 55, -9, 42, -9, 38, -9, 13, -9, 61, -9, 52, -9, 52, -9, 33, -9, 55, -9, 38});
        int r616 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29656);
        r27.put(r34, r54.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r616, new byte[]{58, -62, 58, -55, 58, -44, 58, -40, 58, -13, 58, -61, 58, -54, 58, -54, 58, -33, 58, -55, 58, -40})));
        int r617 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27553);
        String r35 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r617, new byte[]{15, -3, 7, -94, 3, -112, 1, -126, 0, -111, 0, 19, -128, 80, -64, 64, -32, 102, -16, 99});
        int r810 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27174);
        r27.put(r35, r54.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r810, new byte[]{-57, 30, -57, 8, -57, 30, -57, 30, -57, 4, -57, 2, -57, 3, -57, 50, -57, 4, -57, 9})));
        r7.put(r17, r27);
        int r28 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4147;
        if (r54.optBoolean(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r28, new byte[]{117, -88, 117, -96, 117, -79, 117, -100, 117, -87, 117, -86, 117, -76, 117, -94})) == true) goto L29;
        r7.put(r17, null);
    L29:
        int r29 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22921;
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o(r54.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r29, new byte[]{72, -123, 72, -127, 72, -104, 72, -98})), com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.class));
    L17:
        if (r7.get(r17) != null) goto L20;
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3368;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[0]);
    L10:
        return oOo0Oo0oO0Oo0O0Oo0(r17, r18);
    L32:
        return o0OoO0oO0oOoO0O0oO(r17, r18);
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo detail(List<String> r20) {
        ArrayList r2 = this.O0o0oOoOo0oOoO0o0O;
        r2.clear();
        HashMap r3 = this.O0oOoOoO0O0O0O0o0O;
        r3.clear();
        this.o0o0o0oOoO0oOo0OoO.clear();
        String r5 = r20.get(0);
        switch((1453107421 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1185563124: goto L9;
            case -326878019: goto L6;
            case 925535779: goto L8;
            case 1207333459: goto L7;
            case 1453107421: goto L6;
            default: goto L4;
        };
    L4:
        int r6 = oOoO0O0O0o0oOoOoO0 + 62;
    L5:
        oOoO0O0O0o0oOoOoO0 = r6 & (-2);
        if (TextUtils.isEmpty(r5) == true) goto L54;
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1746670613;
        if (r62 == 872909017) goto L22;
        if (r62 != 1746670613) goto L17;
        int r63 = oOoO0O0O0o0oOoOoO0 + 224;
    L19:
        oOoO0O0O0o0oOoOoO0 = r63 & (-2);
        LinkedHashSet r64 = this.O0O0o0OoOo0oO0oO0o;
        r64.remove(r5);
        if (r64.size() < 18) goto L46;
        Iterator r9 = r64.iterator();
        if (r9.hasNext() == false) goto L46;
        switch(((-271589383) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1981490978: goto L35;
            case -271589383: goto L34;
            case 223229921: goto L33;
            case 297414779: goto L32;
            case 1719226373: goto L31;
            default: goto L29;
        };
    L29:
        int r10 = oOoO0O0O0o0oOoOoO0 + 110;
    L30:
        oOoO0O0O0o0oOoOoO0 = r10 & (-2);
        r9.next();
        int r102 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-606096851);
        if (r102 != (-606096851)) goto L39;
        int r103 = oOoO0O0O0o0oOoOoO0 + 192;
    L41:
        oOoO0O0O0o0oOoOoO0 = r103 & (-2);
        r9.remove();
        goto L46
    L39:
        if (r102 == 1326214921) goto L42;
        r103 = oOoO0O0O0o0oOoOoO0 + 176;
        goto L41
    L42:
        r103 = ((oOoO0O0O0o0oOoOoO0 + 152) & (-2)) + 128;
        goto L41
    L31:
        r10 = oOoO0O0O0o0oOoOoO0 + 80;
        goto L30
    L32:
        r10 = ((oOoO0O0O0o0oOoOoO0 + 140) & (-2)) + 92;
        goto L30
    L33:
        r10 = ((oOoO0O0O0o0oOoOoO0 + 40) & (-2)) + 196;
        goto L30
    L34:
        r10 = oOoO0O0O0o0oOoOoO0 + 118;
        goto L30
    L35:
        r10 = ((oOoO0O0O0o0oOoOoO0 + 242) & (-2)) + 184;
    L46:
        switch(((-260982488) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -260982488: goto L52;
            case 805700204: goto L51;
            case 906338913: goto L50;
            case 1381292088: goto L49;
            default: goto L47;
        };
    L47:
        int r92 = oOoO0O0O0o0oOoOoO0 + 156;
    L48:
        oOoO0O0O0o0oOoOoO0 = r92 & (-2);
        r64.add(r5);
        goto L54
    L49:
        r92 = oOoO0O0O0o0oOoOoO0 + 86;
        goto L48
    L50:
        r92 = ((oOoO0O0O0o0oOoOoO0 + 240) & (-2)) + 34;
        goto L48
    L51:
        r92 = ((oOoO0O0O0o0oOoOoO0 + 56) & (-2)) + 10;
        goto L48
    L52:
        r92 = oOoO0O0O0o0oOoOoO0 + 14;
        goto L48
    L17:
        if (r62 == 2144048270) goto L20;
        r63 = oOoO0O0O0o0oOoOoO0 + 104;
        goto L19
    L20:
        r63 = ((oOoO0O0O0o0oOoOoO0 + 110) & (-2)) + 222;
        goto L19
    L22:
        r63 = oOoO0O0O0o0oOoOoO0 + 172;
    L54:
        JSONObject r52 = new JSONObject();
        r52.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11572), new byte[]{-74, -40, -74, -44, -74, -41, -74, -46, -74, -41, -74, -37}), r20.get(0));
        JSONObject r93 = new JSONObject(O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27121), new byte[]{110, -37, 110, -38, 110, -53, 110, -34, 110, -42, 110, -45}), r52));
        JSONArray r53 = r93.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18257), new byte[]{-23, -74, -12, -124, 122, 5, 61, 79}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r104 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        String r12 = r93.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11793), new byte[]{-23, -90, -23, -65, -23, -76, -23, -113, -23, -66, -23, -79, -23, -67, -23, -75}));
        String r11 = r93.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3429), new byte[]{56, -52, 56, -64, 56, -51, 56, -37, 56, -60, 56, -9, 56, -62, 56, -50}));
        String r13 = r93.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30916, new byte[]{29, 89, 14, -8, 7, 47, 3, -6, -127, -79, 64, -122, -96, 26, 80, 78, 40, 120, -108, 96, 74, 115}));
        r104.OoO0oOoO0O0Oo0oO0o(r20.get(0));
        r104.oO0o0o0O0O0oOoOo0o(r12);
        r104.oO0O0O0O0oOoO0O0Oo(r93.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5895, new byte[]{105, -43, 52, -87, 26, 24, 13, 81, 6, -59, -125, 35, -63, -57, 96, -66, -80, 12})));
        r104.o0Oo0o0O0o0o0o0O0o(r93.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16546), new byte[]{-1, -123, -1, -99, -1, -107, -1, -81, -1, -121, -1, -97, -1, -106})));
        r104.oO0oO0oOo0oO0oO0Oo(r93.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4216), new byte[]{25, -67, 25, -92, 25, -81, 25, -108, 25, -71, 25, -82, 25, -90, 25, -86, 25, -71, 25, -96, 25, -72})));
        r104.o0OoO0o0Oo0o0o0OoO(r93.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22870, new byte[]{-20, 14, -20, 23, -20, 28, -20, 39, -20, 25, -20, 27, -20, 12, -20, 23, -20, 10})));
        ArrayList r94 = new ArrayList();
        if (TextUtils.isEmpty(r11) == true) goto L57;
        char r16 = 1;
        String r65 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3725, new byte[]{23, 24, 23, 35, 23, 124, 23, 35, 23, 53, 23, 124, 23, 62, 23, 102, 23, 34, 23, 46, 23, 107, 23, 114, 23, 109, 23, 107, 23, 62, 23, 110, 23, 127, 23, 112, 23, 63, 23, 49, 23, 58, 23, 51, 23, 119, 23, 110, 23, 121, 23, 127, 23, 42, 23, 122, 23, 34, 23, 113, 23, 0, 23, 121, 23, 16, 23, 57, 23, 78, 23, 1, 23, 58});
        StringBuilder r112 = new StringBuilder();
        char r17 = 2;
        r112.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7079, new byte[]{-49, -100, 103, -100, -77, -106, 89, -101, 44, -96}));
        r112.append(r20.get(0));
        r94.add(String.format(r65, new Object[]{r112.toString(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7644), new byte[]{51, 62, 117, -11, -63, -106}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2186), new byte[]{-3, 39, -127, -1, -81, 19, -81, 99})}));
    L58:
        String r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7256), new byte[]{85, -88, 85, -110, 85, -50, 85, -112, 85, -127, 85, -55, 85, -120, 85, -47, 85, -102, 85, -105, 85, -47, 85, -55, 85, -47, 85, -42, 85, -128, 85, -47, 85, -33, 85, -47, 85, -99, 85, -110, 85, -98, 85, -106, 85, -47, 85, -55, 85, -47, 85, -42, 85, -128, 85, -47, 85, -114, 85, -36, 85, -82, 85, -42, 85, -128, 85, -88, 85, -36, 85, -110, 85, -82});
        String r1 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14056), new byte[]{102, 23, -77, 87, 89, -13, 44, -86, 22, 56}) + r20.get(0);
        String r66 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8570), new byte[]{88, 16, 127, -102, 77, 66, -83, -69});
        String r7 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13705, new byte[]{36, 18, 82, -56, 117, 64, 71, -102, -89, 101});
        Object[] r113 = new Object[3];
        r113[0] = r1;
        r113[r16] = r66;
        r113[r17] = r7;
        r94.add(String.format(r4, r113));
        r104.o0O0oO0O0oO0O0o0Oo(r12 + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21904), new byte[]{64, -67}) + TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5857, new byte[]{-51, 112}), r94) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8096, new byte[]{70, 9}) + r13);
        ArrayList r14 = new ArrayList();
        int r42 = 0;
    L60:
        if (r42 >= r53.length()) goto L94;
        JSONObject r67 = r53.getJSONObject(r42);
        String r72 = r67.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14713), new byte[]{52, -80, 52, -68}));
        if (TextUtils.isEmpty(r72) == true) goto L80;
        if (r3.containsKey(r72) == false) goto L78;
        int r73 = oOoO0O0O0o0oOoOoO0;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r73, 4, 7, 1, r73) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L80;
        int r68 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1437038651;
        if (r68 != (-1432643295)) goto L70;
        int r69 = ((oOoO0O0O0o0oOoOoO0 + 76) & (-2)) + 30;
    L73:
        oOoO0O0O0o0oOoOoO0 = r69 & (-2);
        goto L80
    L70:
        if (r68 == (-504402386)) goto L76;
        if (r68 == 1437038651) goto L75;
        r69 = oOoO0O0O0o0oOoOoO0 + 242;
        goto L73
    L75:
        r69 = oOoO0O0O0o0oOoOoO0 + 84;
        goto L73
    L76:
        r69 = oOoO0O0O0o0oOoOoO0 + 174;
        goto L73
    L78:
        String r95 = r67.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32281, new byte[]{67, 51, 33, -38, 16, -95, -120, 13}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5604), new byte[]{46, 42}));
        r3.put(r72, Integer.valueOf(r2.size()));
        r2.add(new oOo0OoO0O0oO0o0oOo(r72, r95));
        JSONObject r96 = new JSONObject();
        r96.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1286), new byte[]{29, -48, -114, -74, 71, 3, -93, -35, 81, -78, 40, -119}), r67.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18035, new byte[]{-75, 40, -38, -54, -19, 61, 118, -62, -69, 61, -35, -50})));
        r96.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22200), new byte[]{6, 72, 3, 117, 1, -22}), r72);
        r14.add(r67.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32260), new byte[]{-123, 88, -123, 68, -123, 90, -123, 67, -123, 77})) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32219, new byte[]{0, -127, -128, 58, 64, 70, -96, 122, -48, 109, -24, 98, 116, 119, 58, 110, -99, 64, 78, -64}) + oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r96.toString().getBytes()));
    L80:
        r42 = r42 + 1;
        oOoO0O0O0o0oOoOoO0 = 52;
        if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9) != 0) goto L60;
        int r610 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1876784759);
        if (r610 != (-1876784759)) goto L85;
        int r611 = oOoO0O0O0o0oOoOoO0 + 110;
    L89:
        oOoO0O0O0o0oOoOoO0 = r611 & (-2);
        goto L60
    L85:
        if (r610 != 918960780) goto L87;
        r611 = ((oOoO0O0O0o0oOoOoO0 + 50) & (-2)) + 204;
        goto L89
    L87:
        if (r610 == 1070326216) goto L90;
        r611 = oOoO0O0O0o0oOoOoO0 + 148;
        goto L89
    L90:
        r611 = ((oOoO0O0O0o0oOoOoO0 + 48) & (-2)) + 208;
        goto L89
    L94:
        String r15 = TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20863), new byte[]{80, 44}), r14);
        r104.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16320), new byte[]{-24, 103, -40, -29, -90, 120, -90, 120, -90, 120, -1, 91, -45, 116}));
        r104.O0oOoO0O0Oo0OoOo0o(r15 + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6109), new byte[]{82, 4, 82, 5, 82, 6}) + r15);
        return r104;
    L57:
        r16 = 1;
        r17 = 2;
        goto L58
    L6:
        r6 = oOoO0O0O0o0oOoOoO0 + 34;
        goto L5
    L7:
        r6 = ((oOoO0O0O0o0oOoOoO0 + 194) & (-2)) + 246;
        goto L5
    L8:
        r6 = ((oOoO0O0O0o0oOoOoO0 + 92) & (-2)) + 196;
        goto L5
    L9:
        r6 = ((oOoO0O0O0o0oOoOoO0 + 162) & (-2)) + 66;
        goto L5
    }

    public String detailContent(List<String> r4) {
        String r0 = r4.get(0);
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8196;
        if (r0.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{49, -24})) == false) goto L7;
        AwInit.finishActivity();
        int r42 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30541;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{127, -38, -90, 88, 123, -25, -109, 21, -70, 53, -109, -119}));
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32508;
        return O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r02, new byte[]{14, 55, -41, -76, 10, 8, -30, -5, -53, -36, -30, 97}));
    L7:
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(detail(r4));
    }

    public String homeContent(boolean r1) {
        return com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(this.oO0o0O0O0o0o0oOo0o);
    }

    public String homeVideoContent() {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8737);     // Catch: Exception -> L5
        String r0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-123, -118, -123, -99, -123, -101, -123, -105, -123, -107, -123, -107, -123, -99, -123, -106, -123, -100});     // Catch: Exception -> L5
        JSONObject r12 = new JSONObject();     // Catch: Exception -> L5
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29852);     // Catch: Exception -> L5
        return O0o0oOoOo0oOoO0o0O(r0, r12.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-65, -56, -65, -60, -65, -48}), o0o0o0oOoO0oOo0OoO()));
    L5:
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18758;
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[0]);
    }

    public void init(Context r1, String r2) {
        super.init(r1, r2);
        this.oO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r2);
    }

    public final String o0OoO0oO0oOoO0O0oO(String r5, String r6) {
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24260;
        if (r6.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{14, 56})) == true) goto L6;
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18783;
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{30, -88, -113, 20});
    L6:
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6428;
        String[] r52 = r5.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{34, -94}), 2);
        String r0 = r52[0];
        JSONObject r12 = new JSONObject();
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6305);
        ArrayList r53 = O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o(O0o0oOoOo0oOoO0o0O(r0, r12.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-65, 111, -65, 98, -65, 98, -65, 102, -65, 100, -65, 105}), r52[1])), com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.class);
        if (r53 == null) goto L12;
        if (r53.isEmpty() == true) goto L12;
        ((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo) r53.get(0)).oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0(1.433f));
    L12:
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r53);
    }

    public final String o0o0o0oOoO0oOo0OoO() {
        switch(((-19601796) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1779660919: goto L9;
            case -19601796: goto L8;
            case 754120257: goto L7;
            case 1924259366: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = oOoO0O0O0o0oOoOoO0 + 102;
    L5:
        oOoO0O0O0o0oOoOoO0 = r0 & (-2);
        byte[] r1 = {116, -77};
        int r02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1351);
        switch((457362408 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -2070447382: goto L17;
            case -481280219: goto L16;
            case 457362408: goto L15;
            case 2057482798: goto L14;
            default: goto L12;
        };
    L12:
        int r2 = oOoO0O0O0o0oOoOoO0 + 24;
    L13:
        oOoO0O0O0o0oOoOoO0 = r2 & (-2);
        return TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r02, r1), this.O0O0o0OoOo0oO0oO0o);
    L14:
        r2 = ((oOoO0O0O0o0oOoOoO0 + 90) & (-2)) + 152;
        goto L13
    L15:
        r2 = oOoO0O0O0o0oOoOoO0 + 32;
        goto L13
    L16:
        r2 = oOoO0O0O0o0oOoOoO0 + 104;
        goto L13
    L17:
        r2 = oOoO0O0O0o0oOoOoO0 + 124;
        goto L13
    L6:
        r0 = ((oOoO0O0O0o0oOoOoO0 + 236) & (-2)) + 20;
        goto L5
    L7:
        r0 = oOoO0O0O0o0oOoOoO0 + 118;
        goto L5
    L8:
        r0 = oOoO0O0O0o0oOoOoO0 + 158;
        goto L5
    L9:
        r0 = ((oOoO0O0O0o0oOoOoO0 + 124) & (-2)) + 80;
        goto L5
    }

    public final String oOo0Oo0oO0Oo0O0Oo0(String r7, String r8) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1406;
        String r02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-32, -119, -32, -117, -32, -100, -32, -73});
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-323);
        String r72 = r7.replace(r02, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[0]));
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11933;
        boolean r3 = r8.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{13, 109}));
        HashMap r43 = this.o0o0oO0o0O0O0OoOo0;
        if (r3 == false) goto L5;
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21672;
        r43.put(r72, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[0]));
    L5:
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11653;
        if (r8.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-10, -21})) == false) goto L8;
    L11:
        JSONObject r82 = new JSONObject();
        int r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18194);
        JSONObject r83 = r82.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r03, new byte[]{40, -113, 20, 20, 10, 90}), r72);
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11636;
        r83.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r33, new byte[]{7, -63, -125, -92, -63, -102, 96, -121, 48, 21, 24, 79}), r43.get(r72));
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10208;
        JSONObject r22 = new JSONObject(O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-28, 29, -28, 30, -28, 10, -28, 12}), r83));
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21603;
        String r84 = r22.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{-111, 123, -111, 108, -111, 104, -111, 104, -111, 115, -111, 111}));
        if (r84.isEmpty() == false) goto L23;
        r43.put(r72, null);
        oOoO0O0O0o0oOoOoO0 = 106;
        if ((9 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) goto L16;
    L24:
        int r73 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20513;
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o(r22.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r73, new byte[]{108, 25, -74, 83, 91, 110, -83, -6})), com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.class));
    L16:
        switch((749029468 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -543676157: goto L22;
            case 749029468: goto L21;
            case 782675187: goto L20;
            case 2060289640: goto L19;
            default: goto L17;
        };
    L17:
        int r74 = oOoO0O0O0o0oOoOoO0 + 208;
    L18:
        oOoO0O0O0o0oOoOoO0 = r74 & (-2);
        goto L24
    L19:
        r74 = ((oOoO0O0O0o0oOoOoO0 + 46) & (-2)) + 76;
        goto L18
    L20:
        r74 = oOoO0O0O0o0oOoOoO0 + 246;
        goto L18
    L21:
        r74 = oOoO0O0O0o0oOoOoO0 + 152;
        goto L18
    L22:
        r74 = oOoO0O0O0o0oOoOoO0 + 190;
        goto L18
    L23:
        r43.put(r72, r84);
        goto L24
    L8:
        if (r43.get(r72) != null) goto L11;
        int r75 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17011;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r75, new byte[]{-67, 16, -67, 22});
    }

    public String playerContent(String r19, String r20, List<String> r21) {
        String r1 = com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o().O0oOoOoO0O0O0O0o0O();
        if (TextUtils.isEmpty(r1) == true) goto L93;
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13391;
        if (r1.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r6, new byte[]{48, 121, 24, 76, -116, 121, 70, 113, -93, 119, 81, -14})) == false) goto L93;
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2164);
        String r5 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{-19, 108, -10, -19, 123, 47, -67, -57, -34, -73, 111, 29, 55, -37, 27, -102, -115, -83});
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9840;
        JSONObject r12 = new JSONObject(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(r20.replace(r5, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r8, new byte[0]))));
        int r82 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3367;
        String r7 = r12.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{90, -47, 90, -56, 90, -59}));
        LinkedHashMap r83 = this.o0o0o0oOoO0oOo0OoO;
        JSONObject r9 = (JSONObject) r83.get(r7);
        int r11 = 10;
        int r122 = 20;
        if (O0oOoOoO0O0O0O0o0O(r9) == true) goto L40;
        Integer r92 = (Integer) this.O0oOoOoO0O0O0O0o0O.get(r7);
        if (r92 != null) goto L13;
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17775;
        return O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r13, new byte[]{-1, 28, -6, 73, -54, 4, -57, 102, -54, 127, 17, -11, 0, -95, -18, -75, -3, 78, -5, 81}));
    L13:
        JSONObject r10 = new JSONObject();
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12655;
        String r64 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r63, new byte[]{18, -47, 9, 54, 4, -61, -126, 61, -63, 66, -32, -15});
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4239);
        r10.put(r64, r12.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{-15, 30, -15, 18, -15, 17, -15, 20, -15, 17, -15, 29})));
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18330);
        String r14 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[]{32, -41, -112, 59, -56, 92});
        int r43 = r92.intValue();
        JSONObject r65 = new JSONObject();
        int r93 = 0;
    L14:
        ArrayList r15 = this.O0o0oOoOo0oOoO0o0O;
        if (r43 >= r15.size()) goto L25;
        if (r93 >= 10) goto L25;
        oOo0OoO0O0oO0o0oOo r52 = (oOo0OoO0O0oO0o0oOo) r15.get(r43);
        String r152 = r52.o0OoO0oO0oOoO0O0oO;
        String r3 = r52.oOo0Oo0oO0Oo0O0Oo0;
        if (O0oOoOoO0O0O0O0o0O((JSONObject) r83.get(r152)) == true) goto L24;
        JSONArray r153 = r65.optJSONArray(r3);
        if (r153 != null) goto L23;
        r153 = new JSONArray();
        r65.put(r3, r153);
    L23:
        r153.put(r52.o0OoO0oO0oOoO0O0oO);
        r93 = r93 + 1;
    L24:
        r43 = r43 + 1;
    L25:
        r10.put(r14, r65);
        int r44 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11905);
        JSONObject r16 = new JSONObject(O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r44, new byte[]{13, 43, 6, -63, 3, 55, -127, -46}), r10));
        Iterator<String> r32 = r16.keys();
    L27:
        if (r32.hasNext() == false) goto L37;
        String r45 = r32.next();
        JSONObject r53 = r16.optJSONObject(r45);
        if (O0oOoOoO0O0O0O0o0O(r53) == false) goto L27;
        if (r83.containsKey(r45) == false) goto L34;
    L36:
        r83.put(r45, r53);
    L34:
        if (r83.size() < 50) goto L36;
        Iterator r66 = r83.keySet().iterator();
        r66.next();
        r66.remove();
        goto L34
    L37:
        r9 = (JSONObject) r83.get(r7);
    L40:
        if (O0oOoOoO0O0O0O0o0O(r9) == true) goto L43;
        int r17 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18013;
        return O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r17, new byte[]{-127, -32, -128, 115, -128, 61, -122, 35, 102, -6, -74, -101, -68, 124, 104, 104}));
    L43:
        int r18 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23126;
        JSONArray r110 = r9.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r18, new byte[]{-11, 71, -11, 89, -11, 87, -11, 87, -11, 90, -11, 71}));
        int r46 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31845;
        String r33 = r9.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r46, new byte[]{-81, 101, -81, 96, -81, 111, -81, 108, -81, 116}));
        int r47 = 4;
        int r67 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18062;
        if (r19.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r67, new byte[]{26, -104, 54, -73})) == false) goto L54;
        int r68 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4229);
        String r54 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r68, new byte[]{22, 5, -117, 82, 69, -6, 34, -89, 17, 19, 8, -61, 4, 6, 2, 89, -127, 100, -64, -25});
        if ((((oOoO0O0O0o0oOoOoO0 + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L55;
        int r69 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2061567983;
        if (r69 == 1326901521) goto L53;
        if (r69 == 2061567983) goto L52;
        int r610 = oOoO0O0O0o0oOoOoO0 + 50;
    L51:
        oOoO0O0O0o0oOoOoO0 = r610 & (-2);
        goto L55
    L52:
        r610 = oOoO0O0O0o0oOoOoO0 + 64;
        goto L51
    L53:
        r610 = oOoO0O0O0o0oOoOoO0 + 156;
    L55:
        ArrayList r611 = new ArrayList();
        int r72 = 0;
    L57:
        if (r72 >= r110.length()) goto L90;
        JSONObject r84 = r110.getJSONObject(r72);
        byte[] r94 = new byte[r122];
        r94 = {x0580: FILL_ARRAY_DATA  (LINE:1409), data: [-16, -102, -16, -101, -16, -104, -16, -105, -16, -112, -16, -105, -16, -118, -16, -105, -16, -111, -16, -112} // fill-array;
        String r95 = r84.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2416, r94));
        r611.add(r95);
        int r102 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12945;
        String r103 = r84.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r102, new byte[]{19, 84}));
        String r85 = r84.optString(r54);
        if (TextUtils.isEmpty(r103) == false) goto L85;
        byte[] r104 = new byte[r47];
        r104 = {x0594: FILL_ARRAY_DATA  (LINE:1429), data: [-90, 114, -90, 127} // fill-array;
        if (r95.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32020), r104)) == true) goto L74;
        r611.add(Oo0OoOo0OoO0O0Oo0o.o0Oo0o0O0o0o0o0O0o(r85, 600000));
        int r86 = oOoO0O0O0o0oOoOoO0;
        if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r86, 76, 7, 1, r86) != 0) goto L89;
        switch(((-1898876749) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1898876749: goto L73;
            case -1650678865: goto L72;
            case -866689054: goto L71;
            case 225862152: goto L70;
            case 495031799: goto L69;
            default: goto L66;
        };
    L66:
        int r87 = oOoO0O0O0o0oOoOoO0 + 74;
    L67:
        oOoO0O0O0o0oOoOoO0 = r87 & (-2);
        goto L89
    L69:
        r87 = oOoO0O0O0o0oOoOoO0 + 106;
        goto L67
    L70:
        r87 = ((oOoO0O0O0o0oOoOoO0 + 52) & (-2)) + 242;
        goto L67
    L71:
        r87 = oOoO0O0O0o0oOoOoO0 + 40;
        goto L67
    L72:
        r87 = oOoO0O0O0o0oOoOoO0 + 190;
        goto L67
    L73:
        r87 = oOoO0O0O0o0oOoOoO0 + 24;
    L89:
        r72 = r72 + 1;
        r47 = 4;
        r11 = 10;
        r122 = 20;
        goto L57
    L74:
        byte[] r96 = new byte[r11];
        r96 = {x059a: FILL_ARRAY_DATA  (LINE:1435), data: [14, -125, 14, -127, 14, -100, 14, -117, 14, -118} // fill-array;
        String r97 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15637, r96);
        LinkedHashMap r142 = new LinkedHashMap();
        int r112 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-499);
        String r113 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r112, new byte[]{2, 25, 2, 5, 2, 31, 2, 8, 2, 12, 2, 9});
        byte[] r154 = new byte[r47];
        r154 = {x05ae: FILL_ARRAY_DATA  (LINE:1455), data: [91, -3, 91, -6} // fill-array;
        r142.put(r113, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24721, r154));
        int r48 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5743);
        String r49 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r48, new byte[]{-1, 103, -1, -29, -1, -65, 127, -121});
        int r114 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29392);
        r142.put(r49, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r114, new byte[]{11, -125, 11, -121, 11, -124, 11, -3}));
        int r410 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15481;
        r142.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r410, new byte[]{2, 64, -127, 104, -64, -31}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r85));
        r611.add(Oo0OoOo0OoO0O0Oo0o.o0Oo0o0O0o0o0o0O0o(oOoO0O0O0o0oOoOoO0.o0OoOoOo0O0OoOoOo0(r97, r142), 600000));
        int r411 = oOoO0O0O0o0oOoOoO0;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r411, 92, 7, 1, r411) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L89;
        switch(((-1443893916) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1528558986: goto L84;
            case -1443893916: goto L83;
            case -1371687370: goto L82;
            case -333616864: goto L81;
            case 458260407: goto L80;
            default: goto L78;
        };
    L78:
        int r412 = oOoO0O0O0o0oOoOoO0 + 156;
    L79:
        oOoO0O0O0o0oOoOoO0 = r412 & (-2);
        goto L89
    L80:
        r412 = ((oOoO0O0O0o0oOoOoO0 + 154) & (-2)) + 88;
        goto L79
    L81:
        r412 = oOoO0O0O0o0oOoOoO0 + 226;
        goto L79
    L82:
        r412 = oOoO0O0O0o0oOoOoO0 + 134;
        goto L79
    L83:
        r412 = oOoO0O0O0o0oOoOoO0 + 174;
        goto L79
    L84:
        r412 = ((oOoO0O0O0o0oOoOoO0 + 144) & (-2)) + 216;
        goto L79
    L85:
        int r413 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30701;
        String r414 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r413, new byte[]{-77, -36, 89, -75, -84, -125, 86, 17, 43, 92, -107, -24, -54, -95});
        LinkedHashMap r115 = new LinkedHashMap();
        int r143 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13677);
        r115.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r143, new byte[]{108, -59}), r103);
        int r155 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2153;
        if (r95.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r155, new byte[]{8, 56, 4, 52, -126, 58, 65, 49})) == false) goto L88;
        int r98 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5517);
        String r99 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r98, new byte[]{-22, 79, -22, 83, -22, 73, -22, 94, -22, 90, -22, 95});
        int r144 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9752;
        r115.put(r99, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r144, new byte[]{110, 43}));
    L88:
        int r156 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6743);
        r115.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r156, new byte[]{81, -117, 81, -116, 81, -110}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r85));
        r611.add(Oo0OoOo0OoO0O0Oo0o.o0Oo0o0O0o0o0o0O0o(oOoO0O0O0o0oOoOoO0.o0OoOoOo0O0OoOoOo0(r414, r115), 600000));
        goto L89
    L90:
        int r111 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10073);
        String r116 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r111, new byte[]{81, -1, -88, -119, -44, 43, 106, 122, -75, 87, 90, -46, -83, 116, -42, -115, 107, 96, -75, -122, 90, -26, -83, 95, 86, -121, -85, 116, -43, -101, 106, -25, -75, 70, -38, -37, -19, 53, -10, -37, 123, 51, -67, -57, -34, -118, 111, 43, 55, -5, -101, -98, -51, -65, 102, -71, 51, 50, -103, -7, 76, -14, 38, 60, 19, 95, -119, -12, 68, -65, -94, 18, 81, 99, 40, -11, 20, 45, 10, 95, 5, 63, -126, -60, 65, 0, -96, -18, -48, 5, -24, 73, 116, 103, -70, 97, -35, 85, 110, -16, 55, 36, -101, -52, -51, -65, 102, -119, 51, 16});
        O0oOoOoO0O0O0O0o0O r2 = new O0oOoOoO0O0O0O0o0O();
        r2.O0OoO0o0o0oOo0oO0O(r611);
        r2.oOo0Oo0oO0Oo0O0Oo0(r33);
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13388;
        r2.oO0o0O0O0o0o0oOo0o(Collections.singletonMap(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r34, new byte[]{-81, -94, -81, -123, -81, -112, -81, -122, -81, -34, -81, -77, -81, -106, -81, -107, -81, -111, -81, -118}), r116));
        return r2.toString();
    L54:
        int r612 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26773);
        r54 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r612, new byte[]{-70, 122, 93, 106, 46, -20, 23, 44, 11, -2, 5, -91, 2, -102, 1, 24});
    L93:
        if (((oOoO0O0O0o0oOoOoO0 + 1) % 2) == 0) goto L95;
    L102:
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11322);
        String r117 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{50, 10, -21, -51, 40, -80, -58, -109, -9, -48, -26, 62, -49, -122, -26, -88, -32, -59, -32, -59, -9, 108, -49, 37});
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(r117);
        return O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(r117);
    L95:
        switch((1413697123 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1236772208: goto L101;
            case 663838430: goto L100;
            case 1063588557: goto L99;
            case 1413697123: goto L98;
            default: goto L96;
        };
    L96:
        int r118 = oOoO0O0O0o0oOoOoO0 + 126;
    L97:
        oOoO0O0O0o0oOoOoO0 = r118 & (-2);
        goto L102
    L98:
        r118 = oOoO0O0O0o0oOoOoO0 + 100;
        goto L97
    L99:
        r118 = ((oOoO0O0O0o0oOoOoO0 + 90) & (-2)) + 234;
        goto L97
    L100:
        r118 = oOoO0O0O0o0oOoOoO0 + 104;
        goto L97
    L101:
        r118 = ((oOoO0O0O0o0oOoOoO0 + 86) & (-2)) + 84;
        goto L97
    }

    public String searchContent(String r8, boolean r9) {
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11068);
        String r93 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r92, new byte[]{-96, -33, -96, -35, -96, -37, -96, -50});
        JSONObject r0 = new JSONObject();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21980;
        String r94 = O0o0oOoOo0oOoO0o0O(r93, r0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-12, -128, -12, -100}), r8));
        String r02 = r94.trim();
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4615);
        if (r02.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{21, 95})) == false) goto L5;
        return r94;
    L5:
        HashMap r03 = new HashMap();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24089;
        String r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{117, 108, 117, 74, 117, 92, 117, 75, 117, 20, 117, 120, 117, 94, 117, 92, 117, 87, 117, 77});
        String r32 = O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(104, "⻍ᜯ\u0bda薹䊄℘მࡲ萛숹愻ゥᡪ౭ٹͦ臱삺恚【顙챢晢덱\ud9ee\ueca9瘄묐\udda9\ueefc睝㮓ᶒ\u0ec5蝖䏺ꆭ킞\ue81b\uf45e琢ﵫ绥㼈鿈侤⟇Ꮑ\u09c9ӊɐ脌䂩ꁯ퀏\ue858\uf441穐뵏廍꽬垀ꮼ喁⪟ᔟઝԙˊĴÀ耺䀃‵၉衭䑰≮酭䣥⑯ሑ褥䒼ꉪ턒\ue8bf\uf478見索㺩\u1f17迃잷\ue389熆㢓᱒ซ蜬쎸\ue1e9烐㡇");
        r03.put(r2, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8606), r32));
        int r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11212);
        String r22 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r33, new byte[]{-60, -119, -30, 24, 113, 88, -72, -6, -36, 61, -18, 66, -9, 97});
        StringBuilder r34 = new StringBuilder();
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6139;
        r34.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{-8, 32, -8, 60, -8, 60, -8, 56, -8, 59, -8, 114, -8, 103, -8, 103, -8, 32, -8, 39, -8, 38, -8, 47, -8, 47, -8, 61, -8, 39, -8, 44, -8, 61, -8, 41, -8, 38, -8, 34, -8, 61, -8, 102, -8, 43, -8, 39, -8, 37, -8, 103, -8, 59, -8, 45, -8, 41, -8, 58, -8, 43, -8, 32, -8, 103}));
        r34.append(oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r8));
        r03.put(r22, r34.toString());
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22518;
        JSONObject r95 = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[]{-72, -15, 92, 56, 46, 82, 23, 99, -117, -6, 69, -2, -94, -51, -47, 94, 104, -48, 52, 51, 26, 64, -115, 112, 70, -20, 35, 48, 17, -51, -120, -75, -60, 29, 98, 85, 49, 116, -104, -25, -52, 51, -26, 13, 115, 114, -71, -25, -36, -87, -18, 77, -9, 80, 123, -24, -67, -91, 94, -55, 47, 0, 23, -36, -117, -67, 69, -100, -94, -108, -47, 19, -24, -110, 116, 44, 58, 74, 29, 100, 14, -2, 7, 41, 3, -42, -127, -18}).concat(r94), null, r03));
        int r04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31961);
        JSONArray r82 = r95.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[]{43, -50, 43, -40, 43, -36, 43, -49, 43, -34, 43, -43, 43, -15, 43, -44, 43, -50, 43, -55}));
        ArrayList r96 = new ArrayList();
        int r05 = 0;
    L7:
        if (r05 >= r82.length()) goto L29;
        JSONObject r24 = r82.getJSONObject(r05);
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2448;
        if (r24.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{48, 105, 48, 118, 48, 123, 48, 122, 48, 112, 48, 64, 48, 123, 48, 126, 48, 107, 48, 126})) == true) goto L21;
        oOoO0O0O0o0oOoOoO0 = 80;
        if (((((80 * 80) + 87) % 81) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L27;
        switch(((-1573011084) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1573011084: goto L20;
            case 716601380: goto L19;
            case 906608530: goto L18;
            case 1696925084: goto L17;
            case 2039937616: goto L16;
            default: goto L14;
        };
    L14:
        int r25 = oOoO0O0O0o0oOoOoO0 + 54;
    L15:
        oOoO0O0O0o0oOoOoO0 = r25 & (-2);
        goto L27
    L16:
        r25 = ((oOoO0O0O0o0oOoOoO0 + 104) & (-2)) + 104;
        goto L15
    L17:
        r25 = ((oOoO0O0O0o0oOoOoO0 + 106) & (-2)) + 100;
        goto L15
    L18:
        r25 = ((oOoO0O0O0o0oOoOoO0 + 184) & (-2)) + 122;
        goto L15
    L19:
        r25 = ((oOoO0O0O0o0oOoOoO0 + 152) & (-2)) + 58;
        goto L15
    L20:
        r25 = oOoO0O0O0o0oOoOoO0 + 6;
    L27:
        r05 = r05 + 1;
        goto L7
    L21:
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19869);
        JSONObject r26 = r24.getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{-110, -19, -110, -14, -110, -1, -110, -2, -110, -12, -110, -60, -110, -1, -110, -6, -110, -17, -110, -6}));
        int r53 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28429;
        String r35 = r26.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r53, new byte[]{95, -71, 47, -98, -105, -98, -53, -120, -27, -110, 114, -102, -71, 26, 92, -32, 46, 60, -105, 65, 75, -29}));
        if (r35.isEmpty() == true) goto L27;
        int r54 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12633;
        if (r35.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r54, new byte[]{36, -103})) == true) goto L27;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r36 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1405;
        r36.OoO0oOoO0O0Oo0oO0o(r26.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[]{-26, -104, -26, -114, -26, -103, -26, -126, -26, -114, -26, -104, -26, -76, -26, -126, -26, -113})));
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6122);
        r36.oO0o0o0O0O0oOoOo0o(r26.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r63, new byte[]{56, 102, 56, 113, 56, 101, 56, 127, 56, 116, 56, 99, 56, 76, 56, 102, 56, 116, 56, 104, 56, 115, 56, 123})));
        int r55 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 909;
        r36.o0Oo0o0O0o0o0o0O0o(r26.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r55, new byte[]{0, 101, 0, 115, 0, 100, 0, 127, 0, 115, 0, 101, 0, 73, 0, 117, 0, 121, 0, 96, 0, 115, 0, 100})));
        int r56 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2873);
        r36.oO0oO0oOo0oO0oO0Oo(r26.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r56, new byte[]{-100, -41, -100, -62, -100, -37, -100, -63, -100, -35, -100, -42, -100, -41, -100, -19, -100, -64, -100, -37, -100, -43, -100, -38, -100, -58, -100, -19, -100, -58, -100, -41, -100, -54, -100, -58})));
        r96.add(r36);
        goto L27
    L29:
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r96);
    }
}
