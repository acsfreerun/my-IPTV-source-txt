package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.o0o0o0oOoO0oOo0OoO;
import com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.oO0O0O0O0oOoO0O0Oo;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Bili extends Spider {
    public static String O0O0o0OoOo0oO0oO0o = null;
    public static final List O0oOoOoO0O0O0O0o0O = null;
    public static String o0o0o0oOoO0oOo0OoO = null;
    public static oO0O0O0O0oOoO0O0Oo o0o0oO0o0O0O0OoOo0 = null;
    public static String oO0o0O0O0o0o0oOo0o = null;
    public static int oOoO0O0O0o0oOoOoO0 = 568421114;
    public JsonObject O0OoO0OoOoOo0oO0oO;
    public final HashMap O0o0oOoOo0oOoO0o0O;

    static {
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1310;
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{58, -12, 58, -10, 58, -9, 58, -4, 58, -13});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28763);
        String r22 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{35, 21, 35, 22, 35, 20, 35, 21, 35, 20});
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21904;
        O0oOoOoO0O0O0O0o0O = Arrays.asList(new String[]{r1, r22, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{118, -37, 118, -39, 118, -40, 118, -38, 118, -38})});
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3222);
        o0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, new byte[0]);
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12005);
        O0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r24, new byte[0]);
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18572);
        oO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[0]);
    }

    public Bili() {
        this.O0o0oOoOo0oOoO0o0O = new HashMap();
    }

    public static String O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O r8) {
        if (r8.oO0o0O0O0o0o0oOo0o().startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12735), new byte[]{-86, 55, -86, 40, -86, 37, -86, 36, -86, 46})) == false) goto L7;
        return o0OoO0oO0oOoO0O0oO(r8, String.format(Locale.getDefault(), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3442, new byte[]{-16, -100, -16, -111, -16, -99, -16, -109, -16, -100, -16, -128, -16, -55, -16, -45, -16, -47, -16, -121, -16, -45, -16, -44, -16, -125, -16, -99, -16, -112, -16, -128, -16, -100, -16, -55, -16, -45, -16, -47, -16, -121, -16, -45, -16, -44, -16, -110, -16, -122, -16, -107, -16, -103, -16, -111, -16, -90, -16, -107, -16, -128, -16, -111, -16, -55, -16, -45, -16, -47, -16, -121, -16, -45, -16, -44, -16, -121, -16, -107, -16, -122, -16, -55, -16, -45, -16, -47, -16, -121, -16, -45}), new Object[]{r8.o0o0o0oOoO0oOo0OoO(), r8.o0OoO0o0Oo0o0o0OoO(), r8.O0oOoOoO0O0O0O0o0O(), r8.o0o0oO0o0O0O0OoOo0()}));
    L7:
        if (r8.oO0o0O0O0o0o0oOo0o().startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29668, new byte[]{56, -43, 28, 47, -114, 73, 71, 127, -93, -28})) == false) goto L11;
        return o0OoO0oO0oOoO0O0oO(r8, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32373, new byte[0]));
    L11:
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30784, new byte[0]);
    }

    public static Map<String, String> getHeader() {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 572804299;
        if (r0 == 210863008) goto L11;
        if (r0 != 572804299) goto L6;
        int r02 = oOoO0O0O0o0oOoOoO0 + 182;
    L8:
        oOoO0O0O0o0oOoOoO0 = r02 & (-2);
        HashMap r03 = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1831);
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-74, -82, -74, -119, -74, -100, -74, -118, -74, -46, -74, -65, -74, -102, -74, -103, -74, -99, -74, -122});
        switch((450460823 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -584727167: goto L20;
            case 49596913: goto L19;
            case 134789803: goto L18;
            case 450460823: goto L17;
            case 691083903: goto L16;
            default: goto L14;
        };
    L14:
        int r22 = oOoO0O0O0o0oOoOoO0 + 218;
    L15:
        oOoO0O0O0o0oOoOoO0 = r22 & (-2);
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
        StringBuilder r3 = new StringBuilder(125);
        r3.append("⣳⣑⣄⣗⣒⣒⣟⢑⢋⢐⢎⢞⢖⣩⣗⣐⣚⣑⣉⣍⢞⣰⣪⢞⢏⢎⢐⢎⢅⢞⣩⣗⣐⢈⢊⢅⢞⣆⢈⢊⢗⢞⣿⣎⣎⣒⣛⣩⣛⣜⣵⣗⣊⢑⢋⢍⢉⢐⢍⢈⢞⢖⣵⣶⣪⣳⣲⢒⢞⣒⣗⣕⣛⢞⣹⣛⣝⣕⣑⢗⢞⣽⣖⣌⣑⣓⣛⢑⢏⢊⢆⢐⢎⢐⢎⢐⢎⢞⣭⣟⣘⣟⣌⣗⢑⢋⢍⢉⢐⢍⢈⢞⣻⣚⣙⢑⢏⢊⢆⢐⢎⢐⢎⢐⢎");
        switch((645611068 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -868897400: goto L26;
            case -424120342: goto L27;
            case 645611068: goto L26;
            case 1420632281: goto L25;
            default: goto L23;
        };
    L23:
        int r4 = oOoO0O0O0o0oOoOoO0 + 98;
    L24:
        oOoO0O0O0o0oOoOoO0 = r4 & (-2);
        switch(((-1823747631) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1823747631: goto L36;
            case -1424170854: goto L35;
            case -1341602476: goto L34;
            case 569930301: goto L33;
            case 766067240: goto L32;
            default: goto L30;
        };
    L30:
        int r42 = oOoO0O0O0o0oOoOoO0 + 50;
    L31:
        oOoO0O0O0o0oOoOoO0 = r42 & (-2);
        String r32 = r3.toString();
        int r24 = r23 ^ (-6782);
        int r43 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2115734705;
        if (r43 == 678824735) goto L43;
        if (r43 == 2115734705) goto L42;
        int r44 = oOoO0O0O0o0oOoOoO0 + 72;
    L41:
        oOoO0O0O0o0oOoOoO0 = r44 & (-2);
        r03.put(r1, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r24, r32));
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11719;
        String r13 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{-70, 82, -70, 101, -70, 102, -70, 101, -70, 114, -70, 101, -70, 114});
        byte[] r33 = {32, -28, 16, 50, -120, 87, 68, 97, -94, 123, -47, 62, -24, -83, 116, 110, -70, 87, -35, 103, 110, -1, -73, 106, -37, -64, -19, -72, -10, -124, 123, 29, 61, -40, 30, -76, -113, 2, -57, -34, -29, -11, 113, -114, 56, -103, 28, 22};
        int r25 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18913;
        int r45 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1277183585;
        if (r45 == (-1938026350)) goto L53;
        if (r45 != 1277183585) goto L48;
        int r46 = oOoO0O0O0o0oOoOoO0 + 190;
    L50:
        oOoO0O0O0o0oOoOoO0 = r46 & (-2);
        r03.put(r13, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r25, r33));
        StringBuilder r14 = new StringBuilder();
        if (TextUtils.isEmpty(O0O0o0OoOo0oO0oO0o) == true) goto L58;
        r14.append(O0O0o0OoOo0oO0oO0o);
    L58:
        if (TextUtils.isEmpty(o0o0o0oOoO0oOo0OoO) == false) goto L60;
    L65:
        String r15 = r14.toString();
        if (TextUtils.isEmpty(r15) == true) goto L78;
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25051;
        String r26 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r34, new byte[]{14, -38, -121, 51, 67, -63, -95, -68, 80, -126, -88, 16});
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1245004398);
        if (r35 == (-2087155090)) goto L76;
        if (r35 != (-1245004398)) goto L71;
        int r36 = oOoO0O0O0o0oOoOoO0 + 90;
    L73:
        oOoO0O0O0o0oOoOoO0 = r36 & (-2);
        r03.put(r26, r15);
        goto L78
    L71:
        if (r35 == 921411265) goto L74;
        r36 = oOoO0O0O0o0oOoOoO0 + 164;
        goto L73
    L74:
        r36 = ((oOoO0O0O0o0oOoOoO0 + 238) & (-2)) + 148;
        goto L73
    L76:
        r36 = ((oOoO0O0O0o0oOoOoO0 + 52) & (-2)) + 130;
    L78:
        return r03;
    L60:
        if (r14.length() <= 0) goto L64;
        String r27 = r14.toString().trim();
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27413);
        if (r27.endsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r37, new byte[]{-92, 101})) == true) goto L64;
        int r38 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9627);
        r14.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r38, new byte[]{-10, 118, -10, 109}));
    L64:
        r14.append(o0o0o0oOoO0oOo0OoO);
        goto L65
    L48:
        if (r45 == 1380326324) goto L51;
        r46 = oOoO0O0O0o0oOoOoO0 + 150;
        goto L50
    L51:
        r46 = oOoO0O0O0o0oOoOoO0 + 210;
        goto L50
    L53:
        r46 = ((oOoO0O0O0o0oOoOoO0 + 70) & (-2)) + 158;
        goto L50
    L42:
        r44 = oOoO0O0O0o0oOoOoO0 + 134;
        goto L41
    L43:
        r44 = oOoO0O0O0o0oOoOoO0 + 206;
        goto L41
    L32:
        r42 = oOoO0O0O0o0oOoOoO0 + 200;
        goto L31
    L33:
        r42 = oOoO0O0O0o0oOoOoO0 + 216;
        goto L31
    L34:
        r42 = oOoO0O0O0o0oOoOoO0 + 12;
        goto L31
    L35:
        r42 = oOoO0O0O0o0oOoOoO0 + 246;
        goto L31
    L36:
        r42 = oOoO0O0O0o0oOoOoO0 + 154;
        goto L31
    L25:
        r4 = ((oOoO0O0O0o0oOoOoO0 + 38) & (-2)) + 10;
        goto L24
    L26:
        r4 = oOoO0O0O0o0oOoOoO0 + 42;
        goto L24
    L27:
        r4 = ((oOoO0O0O0o0oOoOoO0 + 228) & (-2)) + 54;
        goto L24
    L16:
        r22 = ((oOoO0O0O0o0oOoOoO0 + 66) & (-2)) + 126;
        goto L15
    L17:
        r22 = oOoO0O0O0o0oOoOoO0 + 156;
        goto L15
    L18:
        r22 = ((oOoO0O0O0o0oOoOoO0 + 232) & (-2)) + 34;
        goto L15
    L19:
        r22 = ((oOoO0O0O0o0oOoOoO0 + 178) & (-2)) + 170;
        goto L15
    L20:
        r22 = oOoO0O0O0o0oOoOoO0 + 100;
        goto L15
    L6:
        if (r0 == 2004125644) goto L9;
        r02 = oOoO0O0O0o0oOoOoO0 + 230;
        goto L8
    L9:
        r02 = oOoO0O0O0o0oOoOoO0 + 110;
        goto L8
    L11:
        r02 = ((oOoO0O0O0o0oOoOoO0 + 104) & (-2)) + 162;
        goto L8
    }

    public static String o0OoO0oO0oOoO0O0oO(O0o0oOoOo0oOoO0o0O r13, String r14) {
        String r0 = r13.O0O0o0OoOo0oO0oO0o() + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24617), new byte[]{-51, 100}) + r13.O0OoO0OoOoOo0oO0oO();
        String r1 = r13.oO0o0O0O0o0o0oOo0o().split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29207, new byte[]{-53, 99}))[0];
        String r4 = r13.oOo0Oo0oO0Oo0O0Oo0().replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26707, new byte[]{-41, 57}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26834, new byte[]{-43, -71, -43, -2, -43, -14, -43, -17, -43, -92}));
        if (TextUtils.isEmpty(r14) == false) goto L5;
        String r142 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22257, new byte[0]);
    L7:
        return String.format(Locale.getDefault(), com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6824), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(269, "鱙鰤鰁鰄鰕鰑鰄鰑鰌鰊鰋鰶鰀鰑鱛鱯鱙鰦鰊鰋鰑鰀鰋鰑鰦鰊鰈鰕鰊鰋鰀鰋鰑鱅鰆鰊鰋鰑鰀鰋鰑鰱鰜鰕鰀鱘鱇鱀鰖鱇鱊鱛鱯鱙鰷鰀鰕鰗鰀鰖鰀鰋鰑鰄鰑鰌鰊鰋鱅鰌鰁鱘鱇鱀鰖鱇鱅鰇鰄鰋鰁鰒鰌鰁鰑鰍鱘鱇鱀鰖鱇鱅鰆鰊鰁鰀鰆鰖鱘鱇鱀鰖鱇鱅鰈鰌鰈鰀鰱鰜鰕鰀鱘鱇鱀鰖鱇鱀鰖鱅鰖鰑鰄鰗鰑鰲鰌鰑鰍鰶鰤鰵鱘鱇鱀鰖鱇鱛鱯鱙鰧鰄鰖鰀鰰鰷鰩鱛鱀鰖鱙鱊鰧鰄鰖鰀鰰鰷鰩鱛鱯鱙鰶鰀鰂鰈鰀鰋鰑鰧鰄鰖鰀鱅鰌鰋鰁鰀鰝鰷鰄鰋鰂鰀鱘鱇鱀鰖鱇鱛鱯鱙鰬鰋鰌鰑鰌鰄鰉鰌鰟鰄鰑鰌鰊鰋鱅鰗鰄鰋鰂鰀鱘鱇鱀鰖鱇鱊鱛鱯鱙鱊鰶鰀鰂鰈鰀鰋鰑鰧鰄鰖鰀鱛鱯鱙鱊鰷鰀鰕鰗鰀鰖鰀鰋鰑鰄鰑鰌鰊鰋鱛鱯鱙鱊鰤鰁鰄鰕鰑鰄鰑鰌鰊鰋鰶鰀鰑鱛")), new Object[]{r1, r0, r13.o0OoO0oO0oOoO0O0oO(), r13.O0o0oOoOo0oOoO0o0O(), r13.oO0o0O0O0o0o0oOo0o(), r142, r13.oO0O0O0O0oOoO0O0Oo(), r4, r13.oOoO0O0O0o0oOoOoO0().o0OoO0oO0oOoO0O0oO(), r13.oOoO0O0O0o0oOoOoO0().oOo0Oo0oO0Oo0O0Oo0()});
    L5:
        r142 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32650, new byte[]{114, -55}).concat(r14);
        goto L7
    }

    public static File oOo0Oo0oO0Oo0O0Oo0() {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14546;
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-85, 6, 85, -37, -86, -75, 85, 5}));
    }

    public static Object[] proxy(Map<String, String> r9) {
        String r0 = r9.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28388, new byte[]{54, 72, -101, 98, -51, -29, -26, -95}));
        String r1 = r9.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9668), new byte[]{75, -110, 37, -111, 18, -104}));
        String r3 = r9.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16442, new byte[]{55, 24, 55, 6}));
        String r4 = r9.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7388), new byte[]{77, 27, 77, 14, 77, 33, 77, 23, 77, 26}));
        StringBuilder r5 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-88, 32, -88, 60, -88, 60, -88, 56, -88, 59, -88, 114, -88, 103, -88, 103, -88, 41, -88, 56, -88, 33, -88, 102, -88, 42, -88, 33, -88, 36, -88, 33, -88, 42, -88, 33, -88, 36, -88, 33, -88, 102, -88, 43, -88, 39, -88, 37, -88, 103, -88, 48, -88, 103, -88, 56, -88, 36, -88, 41, -88, 49, -88, 45, -88, 58, -88, 103, -88, 56, -88, 36, -88, 41, -88, 49, -88, 61, -88, 58, -88, 36, -88, 119, -88, 41, -88, 62, -88, 33, -88, 44, -88, 117}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2011, r5, r0);
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-36, -94, -36, -26, -36, -17, -36, -29, -36, -67}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20424, r5, r1);
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-81, -107, -81, -61, -81, -33, -81, -115}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7256, r5, r3);
        String r52 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{117, -98, 117, -34, 117, -42, 117, -50, 117, -39, 117, -44, 117, -123, 117, -116, 117, -120, 117, -116, 117, -128, 117, -98, 117, -34, 117, -41, 117, -51, 117, -54, 117, -45, 117, -123, 117, -119}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24217, r5);
        if (r9.containsKey(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20504, new byte[]{-43, 16, -22, -57})) == false) goto L5;
        StringBuilder r92 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-87, -15, -87, -19, -87, -19, -87, -23, -87, -22, -87, -93, -87, -74, -87, -74, -87, -8, -87, -23, -87, -16, -87, -73, -87, -5, -87, -16, -87, -11, -87, -16, -87, -5, -87, -16, -87, -11, -87, -16, -87, -73, -87, -6, -87, -10, -87, -12, -87, -74, -87, -23, -87, -2, -87, -6, -87, -74, -87, -23, -87, -11, -87, -8, -87, -32, -87, -4, -87, -21, -87, -74, -87, -18, -87, -4, -87, -5, -87, -74, -87, -23, -87, -11, -87, -8, -87, -32, -87, -20, -87, -21, -87, -11, -87, -90, -87, -8, -87, -17, -87, -16, -87, -3, -87, -92}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5166), r92, r0);
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{86, -33, -85, 31, -43, -41, -22, -69, -11, 82}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4539, r92, r1);
        r92.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-849), new byte[]{94, -93, 94, -31, 94, -9, 94, -39, 94, -24, 94, -28, 94, -66}));
        r92.append(r4);
        r92.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17263), new byte[]{120, 82, 120, 5, 120, 26, 120, 73}));
        r92.append(r3);
        r52 = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{41, 98, 41, 35, 41, 40, 41, 49, 41, 37, 41, 51, 41, 127, 41, 115, 41, 106, 41, 43, 41, 32, 41, 57, 41, 41, 41, 37, 41, 119, 41, 127, 41, 100, 41, 97, 41, 110, 41, 113, 41, 54, 41, 62, 41, 39, 41, 33, 41, 55, 41, 96, 41, 111}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21567, r92);
    L5:
        com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0OoO0OoOoOo0oO0oO r93 = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r52, null, getHeader())).o0OoO0oO0oOoO0O0oO();
        String r02 = r93.oO0o0O0O0o0o0oOo0o();
        com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.o0OoO0oO0oOoO0O0oO r94 = r93.O0OoO0OoOoOo0oO0oO();
        if (r94.O0o0oOoOo0oOoO0o0O().isEmpty() == false) goto L9;
        HashMap r95 = new HashMap();
        r95.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18409), new byte[]{112, -73, 112, -108, 112, -104, 112, -102, 112, -113, 112, -110, 112, -108, 112, -107}), r02);
        return new Object[]{302, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30063, new byte[]{-78, 111, -78, 112, -78, 125, -78, 124, -78, 118, -78, 54, -78, 116, -78, 105, -78, 45}), new ByteArrayInputStream(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14480, new byte[]{-23, 118, 116, -110, -70, 99}).getBytes()), r95};
    L9:
        StringBuilder r03 = new StringBuilder();
        StringBuilder r12 = new StringBuilder();
        Iterator r42 = r94.o0OoO0oO0oOoO0O0oO().iterator();
    L11:
        if (r42.hasNext() == false) goto L15;
        O0o0oOoOo0oOoO0o0O r53 = (O0o0oOoOo0oOoO0o0O) r42.next();
        if (O0oOoOoO0O0O0O0o0O.contains(r53.O0O0o0OoOo0oO0oO0o()) == false) goto L11;
        r12.append(O0OoO0OoOoOo0oO0oO(r53));
        goto L11
    L15:
        Iterator r43 = r94.O0o0oOoOo0oOoO0o0O().iterator();
    L17:
        if (r43.hasNext() == false) goto L21;
        O0o0oOoOo0oOoO0o0O r54 = (O0o0oOoOo0oOoO0o0O) r43.next();
        if (r54.O0O0o0OoOo0oO0oO0o().equals(r3) == false) goto L17;
        r03.append(O0OoO0OoOoOo0oO0oO(r54));
        goto L17
    L21:
        String r04 = r03.toString();
        String r13 = r12.toString();
        String r96 = String.format(Locale.getDefault(), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7221, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(347, "㼱㽁㽟㽊㼩㽰㽦㽦㽫㽷㼽㽾㽲㽩㼾㼠㽵㽨㽫㽮㼣㼷㼴㽭㽢㽣㼹㽡㼢㼾㽼㽠㽊㼃㼝㼞㼙㼙㼄㽲㽨㽨㽴㽅㽉㽅㽎㽃㼐㽕㽑㽍㽍㽙㽕㽙㽐㼖㼗㽎㽜㽜㽝㽁㽰㽮㼺㼼㼧㽲㼦㼺㼠㼣㽽㼢㼠㼳㼫㽸㼮㼿㼷㼻㼴㼹㽡㼷㼥㼰㽭㽤㽡㽡㽢㽰㽍㼔㼜㼇㽓㼛㼈㼂㼀㼉㼆㼪㼎㼃㼂㼖㼔㼓㼑㽃㽛㼍㼉㼔㽏㼙㼇㼓㼖㽊㼗㼓㿾㿤㾵㿽㿪㿠㿮㿧㿤㾾㿪㿶㿥㾺㾱㾲㾬㾭㾿㿚㿘㿋㿓㾷㿘㿄㿓㾸㿩㿣㿷㾰㾍㿘㿖㿞㿌㾕㾉㿙㿑㿅㿓㿏㿂㾂㾃㿏㿘㿘㿖㿟㿩㿊㿞㿉㿐㿚㿃㿗㿅㿙㿜㿜㾉㾹㾽㾯㾽㾡㾤㾤㿸㿦㾗㾒㿤㾳㾐㿠㿽㾱㾶㾰㾛㾭㾽㾼㾰㾦㾃㾿㾼㾵㿮㿰㾽㾸㿊㾝㾺㿊㿋㾚㾗㾋㾁㾏㾍㾅㾐㿟㿟㾉㾍㾐㿃㾕㾋㾟㾒㿎㾓㾗㾂㾘㿉㾂㹿㹣㹩㹧㹥㹭㸱㹣㹶㹫㹡㹠㸬㹯㹭㸯㹹㹹㹲㹿㹷㹼㸡㸨㸥㸥㸦㸴㸯㸚㸯㹂㹈㹞㹆㹁㹍㸈㹏㹟㹗㹅㹓㹏㹎㹎㸞㸀㹭㹨㸚㹍㹪㸚㸛㹉㹁㹕㹅㹂㸌㸒㹣㹦㹽㸟㹭㹰㹃㹭㸸㹀㹠㸷㹍㹺㹮㸐㸦㸰㸴㸳㸻㹠㹓㹤㹴㸗㸅㸐㹩")), new Object[]{r94.oOo0Oo0oO0Oo0O0Oo0(), r94.O0OoO0OoOoOo0oO0oO(), r94.oOo0Oo0oO0Oo0O0Oo0(), r04, r13});
        return new Object[]{200, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25349), new byte[]{-106, 112, -106, 96, -106, 99, -106, 126, -106, 124, -106, 119, -106, 118, -106, 98, -106, 112, -106, 119, -106, 117, -106, 53, -106, 121, -106, 125, -106, 108, -106, 118, -106, 42, -106, 120, -106, 110, -106, 110}), new ByteArrayInputStream(r96.getBytes())};
    }

    public static void startFlow() {
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0oOoO0O0Oo0OoOo0o(new O0oOoOoO0O0O0O0o0O(4), new O0oOoOoO0O0O0O0o0O(3), false);
    }

    public String categoryContent(String r20, String r21, boolean r22, HashMap<String, String> r23) {
        String r1 = r20;
        int r10 = 1;
        if (r1.endsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30278, new byte[]{-29, 25, -29, 77, -29, 70, -29, 81, -29, 75})) == false) goto L20;
        LinkedHashMap r3 = new LinkedHashMap();
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15400), new byte[]{35, 119, -111, -28, -56, -94}), r1.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6394, new byte[]{-17, 55}))[0]);
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7934), new byte[]{3, 44, 3, 50}), r21);
        ArrayList r12 = new ArrayList();
        Iterator r2 = com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.o0oOoO0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19469), new byte[]{48, 23, 24, 75, 12, 107, -122, 127, -61, 116, 97, -71, -80, -18, -40, 79, -20, 81, -10, 104, -5, 101, 125, -88, -66, -95, -33, 8, 111, -36, -73, -79, -37, -114, -19, -97, 118, -105, -69, 20, 93, -112, -82, -68, -41, 0, 107, -38, -75, -12, 90, -107, 45, 89, 22, -56, -117, 45, -59, -49, -30, -76, 113, 14, -72, -102, -36, 45, -18, 79, 119, 127, -69, -92, 93, -92, 46, -112, -105, 18, 75, -105, 37, -81, 18, -117, -119, 22, -60, -55, -30, 62, -15, 70, -8, -88}).concat(o0o0oO0o0O0O0OoOo0.o0OoO0oO0oOoO0O0oO(r3)), getHeader())).o0OoO0oO0oOoO0O0oO().o0o0o0oOoO0oOo0OoO().getAsJsonObject().get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-972), new byte[]{114, 38, 114, 60, 114, 57, 114, 35, 114, 36}))).iterator();
    L6:
        if (r2.hasNext() == false) goto L19;
        r12.add(((com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0O0o0OoOo0oO0oO0o) r2.next()).O0OoO0OoOoOo0oO0oO());
        if (((oOoO0O0O0o0oOoOoO0 + 1) % 2) != 0) goto L6;
        switch(((-1214046120) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1231538359: goto L17;
            case -1214046120: goto L16;
            case 375587758: goto L15;
            case 418660527: goto L14;
            case 1386873914: goto L13;
            default: goto L11;
        };
    L11:
        int r32 = oOoO0O0O0o0oOoOoO0 + 110;
    L12:
        oOoO0O0O0o0oOoOoO0 = r32 & (-2);
        goto L6
    L13:
        r32 = oOoO0O0O0o0oOoOoO0 + 218;
        goto L12
    L14:
        r32 = oOoO0O0O0o0oOoOoO0 + 140;
        goto L12
    L15:
        r32 = ((oOoO0O0O0o0oOoOoO0 + 172) & (-2)) + 36;
        goto L12
    L16:
        r32 = oOoO0O0O0o0oOoOoO0 + 122;
        goto L12
    L17:
        r32 = ((oOoO0O0O0o0oOoOoO0 + 90) & (-2)) + 228;
        goto L12
    L19:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r12);
    L20:
        int r14 = 7;
        if (r1.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24110), new byte[]{-29, 101, -29, 100, -29, 126, -29, 121, -29, 98, -29, 127, -29, 116})) == false) goto L63;
        boolean r13 = r21.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2432), new byte[]{16, -64}));
        HashMap r24 = this.O0o0oOoOo0oOoO0o0O;
        if (r13 == false) goto L25;
        r24.clear();
        r24.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19710, new byte[]{-77, -39, -77, -44, -77, -50}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7536), new byte[]{-5, -81}));
        r24.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31817), new byte[]{108, 27, 54, 95, 27, 126, 13, -6, -122, -103, -61, 2, 97, -59}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27340, new byte[]{-100, 9}));
    L25:
        LinkedHashMap r15 = new LinkedHashMap(r24);
        r15.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24225), new byte[]{-7, -29, -7, -12, -7, -14, -7, -24, -7, -17, -7, -28, -7, -14, -7, -14}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7864), new byte[]{-105, 119, -105, 100, -105, 117, -105, 126, -105, 127, -105, 96, -105, 115}));
        r15.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9886), new byte[]{-108, 45, -54, 93}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29031, new byte[]{-68, 100, -68, 103}));
        r15.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24910, new byte[]{-28, 100, -28, 105, -28, 96, -28, 117}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12411, new byte[]{-59, -87, -59, -69, -59, -87, -59, -93, -59, -91, -59, -69, -59, -85}));
        r15.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28434), new byte[]{-86, 36, -86, 54, -86, 49, -86, 12, -86, 63, -86, 60, -86, 48, -86, 50, -86, 39, -86, 58, -86, 60, -86, 61}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30669, new byte[]{19, -107, 9, -26, 4, -38, -126, 68, 65, 12, 32, -88, -112, 122}));
        JSONObject r16 = new JSONObject(O0O0o0OoOo0oO0oO0o.o0oOoO0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20633, new byte[]{97, -125, 97, -98, 97, -99, 97, -104, 97, -100, 97, -44, 97, -62, 97, -61, 97, -126, 97, -110, 97, -120, 97, -50, 97, -123, 97, -113, 97, -119, 97, -115, 97, -103, 97, -109, 97, -107, 97, -111, 97, -47, 97, -99, 97, -110, 97, -111, 97, -36, 97, -118, 97, -34, 97, -121, 97, -110, 97, -108, 97, -40, 97, -99, 97, -91, 97, -66, 97, -84, 97, -70, 97, -87, 97, -81, 97, -82, 97, -87, 97, -20, 97, -86, 97, -88, 97, -77, 97, -77, 97, -87, 97, -73, 97, -67, 97, -12, 97, -71, 97, -84, 97, -86, 97, -84, 97, -79, 97, -81, 97, -29}).concat(o0o0oO0o0O0O0OoOo0.o0OoO0oO0oOoO0O0oO(r15)), getHeader())).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2010, new byte[]{-80, 98, -80, 102, -80, 112, -80, 100}));
        JSONObject r33 = r16.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22259, new byte[]{-67, 121, -34, -8, -17, 52, -9, -48, 123, -66, -67, -102}));
        r24.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3669), new byte[]{91, -10, 91, -5, 91, -31}), r33.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14130), new byte[]{48, -9, -104, 44, -52, 94}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10382, new byte[]{127, 106})));
        r24.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14595), new byte[]{4, -5, -126, 47, -63, 70, 96, -26, -80, 23, -40, 69, 108, 102}), r33.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5202), new byte[]{75, -36, 75, -62, 75, -51, 75, -34, 75, -15, 75, -50, 75, -40}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22324, new byte[]{38, 54})));
        JSONArray r17 = r16.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5070), new byte[]{116, 85, 116, 81, 116, 72, 116, 78}));
        ArrayList r25 = new ArrayList();
        int r9 = 0;
    L27:
        if (r9 >= r17.length()) goto L61;
        JSONObject r34 = r17.getJSONObject(r9);
        JSONObject r5 = r34.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8623), new byte[]{-102, 25, -102, 24, -102, 2, -102, 5, -102, 30, -102, 3, -102, 8}));
        if (r5 != null) goto L43;
        int r35 = oOoO0O0O0o0oOoOoO0;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r35, 66, r14, r10, r35) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L49;
        switch(((-1345384459) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1345384459: goto L42;
            case -839318724: goto L41;
            case -31048415: goto L40;
            case 1261813949: goto L39;
            case 1430761028: goto L38;
            default: goto L34;
        };
    L34:
        int r36 = oOoO0O0O0o0oOoOoO0 + 168;
    L35:
        oOoO0O0O0o0oOoOoO0 = r36 & (-2);
        goto L49
    L38:
        r36 = oOoO0O0O0o0oOoOoO0 + 230;
        goto L35
    L39:
        r36 = ((oOoO0O0O0o0oOoOoO0 + 198) & (-2)) + 82;
        goto L35
    L40:
        r36 = ((oOoO0O0O0o0oOoOoO0 + 2) & (-2)) + 222;
        goto L35
    L41:
        r36 = ((oOoO0O0O0o0oOoOoO0 + 192) & (-2)) + 112;
        goto L35
    L42:
        r36 = oOoO0O0O0o0oOoOoO0 + 228;
    L49:
        r9 = r9 + 1;
        if ((((oOoO0O0O0o0oOoOoO0 + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L59;
        switch(((-620001839) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -2063183109: goto L58;
            case -1597140601: goto L57;
            case -620001839: goto L56;
            case 650868260: goto L55;
            default: goto L53;
        };
    L53:
        int r37 = oOoO0O0O0o0oOoOoO0 + 164;
    L54:
        oOoO0O0O0o0oOoOoO0 = r37 & (-2);
        goto L59
    L55:
        r37 = oOoO0O0O0o0oOoOoO0 + 218;
        goto L54
    L56:
        r37 = oOoO0O0O0o0oOoOoO0 + 76;
        goto L54
    L57:
        r37 = ((oOoO0O0O0o0oOoOoO0 + 24) & (-2)) + 74;
        goto L54
    L58:
        r37 = ((oOoO0O0O0o0oOoOoO0 + 208) & (-2)) + 200;
    L59:
        r10 = 1;
        r14 = 7;
        goto L27
    L43:
        String r7 = r5.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12782, new byte[]{-18, 49, -18, 54, -18, 56}));
        String r52 = r5.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5025, new byte[]{82, 55, 82, 34, 82, 62, 82, 50}));
        if (r7.isEmpty() == true) goto L49;
        if (r52.isEmpty() == true) goto L49;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r102 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        StringBuilder r53 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r52);
        r53.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17886, new byte[]{-6, -58}));
        r53.append(r7);
        r102.OoO0oOoO0O0Oo0oO0o(r53.toString());
        r102.oO0o0o0O0O0oOoOo0o(r34.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4599), new byte[]{0, 114, 0, 110, 0, 112, 0, 105, 0, 103})));
        r102.o0Oo0o0O0o0o0o0O0o(r34.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5852, new byte[]{-73, 14, -73, 2, -73, 27, -73, 8, -73, 31})));
        r102.oO0oO0oOo0oO0oO0Oo(getDuration(r34.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29414), new byte[]{95, -8, 95, -23, 95, -18, 95, -3, 95, -24, 95, -11, 95, -13, 95, -14}))));
        r25.add(r102);
        goto L49
    L61:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r25);
    L63:
        if (r1.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25168, new byte[]{-37, 107, -37, 122, -37, 109, -37, 105, -37, 124, -37, 109, -37, 108})) == false) goto L90;
        if (r21.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30335), new byte[]{119, 112})) == false) goto L67;
        StringBuilder r26 = new StringBuilder();
        r26.append(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26959, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(65, "섂섞섞섚섙셐셅셅섋섚섃셄섈섃섆섃섈섃섆섃셄섉섅섇셅섒셅서셙셅섌섋서셅섌섅섆섎섏섘셅섉섘섏섋섞섏섎셅섆섃섙섞셇섋섆섆셕섟섚섵섇섃섎셗")));
        r26.append(oO0o0O0O0o0o0oOo0o);
        JSONArray r27 = new JSONObject(O0O0o0OoOo0oO0oO0o.o0oOoO0O0oOoO0O0Oo(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{5, -74, 2, -65, -127, 1, 64, -48, -96, 6, 80, 64, -88, 121, -44, 104, 106, 100, 53, 118, 26, -24, -115, 47, 70, -50, -93, 109, 81, -101, 40, -25, -108, 89, 74, 27, -91, 43, -46, -66, -23, 126, -12, -108}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4456, r26), getHeader())).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21994, new byte[]{37, -15, 18, -85, -119, 17, -60, -45})).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27274), new byte[]{-97, -84, -97, -87, -97, -77, -97, -76}));
        ArrayList r38 = new ArrayList();
        int r92 = 0;
    L70:
        if (r92 >= r27.length()) goto L88;
        JSONObject r54 = r27.getJSONObject(r92);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r103 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        String r11 = r54.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8540), new byte[]{-47, -44, -24, -71, 116, 10, -70, 94, -35, 122, 110, -46, -73, 37, -37, -52, 109, -92, -74, -122, 91, 0}));
        if (r11.isEmpty() == false) goto L74;
    L77:
        r92 = r92 + 1;
        if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ ((((r5 * r5) * 7) - 1) - oOoO0O0O0o0oOoOoO0)) != 0) goto L70;
        switch((1646799736 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1599464523: goto L86;
            case -1012300342: goto L85;
            case 625740737: goto L84;
            case 1646799736: goto L83;
            default: goto L81;
        };
    L81:
        int r55 = oOoO0O0O0o0oOoOoO0 + 70;
    L82:
        oOoO0O0O0o0oOoOoO0 = r55 & (-2);
        goto L70
    L83:
        r55 = oOoO0O0O0o0oOoOoO0 + 112;
        goto L82
    L84:
        r55 = ((oOoO0O0O0o0oOoOoO0 + 186) & (-2)) + 186;
        goto L82
    L85:
        r55 = oOoO0O0O0o0oOoOoO0 + 160;
        goto L82
    L86:
        r55 = ((oOoO0O0O0o0oOoOoO0 + 254) & (-2)) + 22;
        goto L82
    L74:
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16858), new byte[]{14, -71}).equals(r11) == true) goto L77;
        StringBuilder r122 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r1);
        r122.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27648, new byte[]{83, 25, 41, -113, -108, -11, -54, 72, -27, 117}));
        r122.append(r54.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18482, new byte[]{115, 13, 57, -42})));
        r103.OoO0oOoO0O0Oo0oO0o(r122.toString());
        r103.oO0o0o0O0O0oOoOo0o(r54.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17464, new byte[]{55, 23, 55, 11, 55, 21, 55, 12, 55, 2})));
        r103.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6019), new byte[]{-18, 28, -18, 22, -18, 16, -18, 20, -18, 9, -18, 24, -18, 18})));
        r103.oO0oO0oOo0oO0oO0Oo(r11.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24779), new byte[]{93, -67, -102, 81, -117, 6})));
        r103.O0oOo0OoOo0o0o0o0o();
        r38.add(r103);
        goto L77
    L88:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r38);
    L67:
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10199, new byte[]{-112, 127, -112, 121});
    L90:
        if (r1.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21791, new byte[]{104, 5, 104, 21, 104, 1, 104, 4, 104, 22, 104, 6, 104, 4, 104, 33, 104, 77, 104, 76, 104, 79, 104, 45})) == false) goto L102;
        String r18 = r1.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9007), new byte[]{-104, -76, -104, -41, -104, -41, -104, -41, -104, -76}))[1];
        StringBuilder r39 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{112, 77, 112, 81, 112, 81, 112, 85, 112, 86, 112, 31, 112, 10, 112, 10, 112, 68, 112, 85, 112, 76, 112, 11, 112, 71, 112, 76, 112, 73, 112, 76, 112, 71, 112, 76, 112, 73, 112, 76, 112, 11, 112, 70, 112, 74, 112, 72, 112, 10, 112, 93, 112, 10, 112, 83, 112, 22, 112, 10, 112, 67, 112, 68, 112, 83, 112, 10, 112, 87, 112, 64, 112, 86, 112, 74, 112, 80, 112, 87, 112, 70, 112, 64, 112, 10, 112, 73, 112, 76, 112, 86, 112, 81, 112, 26, 112, 72, 112, 64, 112, 65, 112, 76, 112, 68, 112, 122, 112, 76, 112, 65, 112, 24}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24956), r39, r18);
        r39.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19780, new byte[]{-121, -4, -61, -99, 97, -104, 48, -58}));
        r39.append(r21);
        StringBuilder r19 = new StringBuilder(66);
        r19.append("\uf08f\uf0d8\uf0d8\uf097\uf099\uf09c\uf089\uf0c1\uf0d3\uf0c4\uf0c6\uf0d0\uf098\uf0c9\uf0d3\uf0cf\uf0d4\uf0dd\uf09d\uf0ce\uf0c4\uf0cc\uf0da\uf083\uf081\uf096\uf0c7\uf0db\uf0d1\uf089\uf087\uf090\uf0f9\uf0e4\uf0ea\uf0fe\uf0eb\uf0e3\uf0fd\uf0e3\uf0bc\uf0f7\uf0e6\uf0e0\uf0a3\uf0f3\uf0e2\uf0e4\uf0c6\uf0f4\uf0f4\uf0f9\uf0fc\uf0e8\uf0f6\uf0f1\uf0ff\uf0ad\uf0a0\uf0a1\uf0a6\uf0ba\uf0a6\uf0a5\uf0d1\uf0df");
        r39.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20748), r19.toString()));
        JSONArray r110 = new JSONObject(O0O0o0OoOo0oO0oO0o.o0oOoO0O0oOoO0O0Oo(r39.toString(), getHeader())).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22429, new byte[]{116, -54, 116, -49, 116, -38, 116, -49})).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4755, new byte[]{45, 71, 45, 79, 45, 78, 45, 67, 45, 75, 45, 89}));
        ArrayList r28 = new ArrayList();
        int r93 = 0;
    L93:
        if (r93 >= r110.length()) goto L100;
        JSONObject r310 = r110.getJSONObject(r93);
        String r4 = r310.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13475), new byte[]{-94, 36, 81, 65, 40, -32, -108, 38, -54, 64}));
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27881, new byte[]{-32, 17, -28, -45, -40, -87, 52, 38, 37, 118}).equals(r4) == true) goto L98;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r56 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        StringBuilder r6 = new StringBuilder();
        r6.append(r310.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12672, new byte[]{-3, -90, -2, -108, -1, 24, 127, -36})));
        r6.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1195), new byte[]{-78, 36}));
        r6.append(r310.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3328, new byte[]{99, -47, 49, -72})));
        r56.OoO0oOoO0O0Oo0oO0o(r6.toString());
        r56.oO0o0o0O0O0oOoOo0o(r4);
        r56.o0Oo0o0O0o0o0o0O0o(r310.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16714), new byte[]{-13, -77, 121, -121, 60, -126, 30, 31, 15, 79})));
        r56.oO0oO0oOo0oO0oO0Oo(getDuration(r310.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1299), new byte[]{-36, -81, -36, -65, -36, -69, -36, -87, -36, -69, -36, -89, -36, -94, -36, -94}))));
        r28.add(r56);
    L98:
        r93 = r93 + 1;
        goto L93
    L100:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r28);
    L102:
        if (r23.containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13390), new byte[]{83, -103, 83, -123, 83, -112, 83, -112, 83, -128})) == false) goto L104;
        String r57 = r23.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21251), new byte[]{-80, 87, -80, 74, -80, 92, -80, 93, -80, 74}));
    L106:
        if (r23.containsKey(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5491, new byte[]{-22, -95, -22, -80, -22, -73, -22, -92, -22, -79, -22, -84, -22, -86, -22, -85})) == false) goto L108;
        String r104 = r23.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1728, new byte[]{38, 55, -109, 92, -55, -26, -28, -85, -14, 17, -7, 91, -4, -10, 126, 34}));
    L110:
        if (r23.containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23977, new byte[]{12, -75, 12, -87, 12, -89})) == false) goto L112;
        StringBuilder r111 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r1);
        r111.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14038), new byte[]{-44, 73}));
        r111.append(r23.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1572, new byte[]{87, -64, 87, -35, 87, -48})));
        r1 = r111.toString();
    L112:
        LinkedHashMap r311 = new LinkedHashMap();
        r311.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6337), new byte[]{101, 81, 101, 70, 101, 65, 101, 83, 101, 69, 101, 79, 101, 123, 101, 81, 101, 83, 101, 91, 101, 77}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24072, new byte[]{87, 94, 87, 65, 87, 76, 87, 77, 87, 71}));
        r311.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28944), new byte[]{-120, 26, -120, 20, -120, 8, -120, 6, -120, 30, -120, 3, -120, 21}), r1);
        r311.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6887), new byte[]{113, 51, 56, -36, -100, 51, 78, 78, -89, 103}), r57);
        r311.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10242), new byte[]{-51, -87, -51, -72, -51, -65, -51, -84, -51, -71, -51, -92, -51, -94, -51, -93}), r104);
        r311.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6782, new byte[]{-1, -90, -1, -73, -1, -79, -1, -77}), r21);
        r311.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21083), new byte[]{27, 93, 27, 77, 27, 72, 27, 75, 27, 118, 27, 91, 27, 66, 27, 80, 27, 64}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31145, new byte[]{112, -84, -72, 126}));
        r311.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30644, new byte[]{-22, -24, -11, 32, 122, -57, 61, 39, -98, -49, -49, 59, -25, -40, 115, -72}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28323, new byte[]{49, -110, 49, -127}));
        r311.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12467), new byte[]{-87, 119, -87, 100, -87, 96, -87, 92, -87, 104, -87, 106, -87, 101, -87, 102, -87, 124, -87, 96, -87, 101, -87, 101}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20765, new byte[]{114, 18, 114, 23, 114, 16, 114, 19, 114, 21, 114, 22, 114, 23}));
        r311.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18108), new byte[]{-51, -125, -51, -106, -51, -120, -51, -117, -51, -66, -51, -109, -51, -109, -51, -113, -51, -124, -51, -120}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21700, new byte[]{-117, 48, -59, -78, -30, -13, 113, 78, -72, -125, -36, 107, -18, 27}));
        r311.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29492, new byte[]{24, 112, 24, 118, 24, 92, 24, 107, 24, 97}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(32));
        o0o0oO0o0O0O0OoOo0 r112 = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.o0oOoO0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7009), new byte[]{119, -10, 59, -69, -99, -109, -50, -125, 103, 10, -77, -122, -39, -15, 108, -64, 54, 22, -101, 75, -51, -12, -26, -32, 115, 5, -71, -38, 92, -75, 46, 5, -105, 84, 75, -14, 37, -95, -110, -113, 73, 93, 36, -38, -110, 51, 73, 67, -92, -72, 82, 51, 41, 10, -108, -27, 74, 44, 37, 70, 18, -65, 9, 32, 4, -54, 2, 38, 1, 76, -128, -26, -64, 44, -32, 68, -16, 113, 120, 108, 60, 43, -98, 117, 79, 99, -89, -23, 83, -17, 41, -109, -108, -107, -54, 25, 101, 78, -78, -3, 89, 39, -84, -120, -42, 39, -21, 80, -11, -28, -6, -81, -3, 90}).concat(o0o0oO0o0O0O0OoOo0.o0OoO0oO0oOoO0O0oO(r311)), getHeader()));
        ArrayList r29 = new ArrayList();
        Iterator r113 = com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(r112.o0OoO0oO0oOoO0O0oO().o0o0o0OoOo0o0oO0oO()).iterator();
    L114:
        if (r113.hasNext() == false) goto L117;
        r29.add(((com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0O0o0OoOo0oO0oO0o) r113.next()).O0OoO0OoOoOo0oO0oO());
        goto L114
    L117:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r29);
    L108:
        r104 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17500, new byte[]{-1, 55});
        goto L110
    L104:
        r57 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16740), new byte[]{96, 9, 96, 18, 96, 9, 96, 28, 96, 17, 96, 15, 96, 28, 96, 19, 96, 22});
        goto L106
    }

    public String detailContent(List<String> r15) {
        int r0 = 0;
        String r1 = r15.get(0);
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16350;
        String[] r12 = r1.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-92, -91}));
        String r22 = r12[0];
        String r13 = r12[1];
        StringBuilder r5 = new StringBuilder();
        com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0OoO0OoOoOo0oO0oO r52 = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{3, -64, 3, -36, 3, -36, 3, -40, 3, -37, 3, -110, 3, -121, 3, -121, 3, -55, 3, -40, 3, -63, 3, -122, 3, -54, 3, -63, 3, -60, 3, -63, 3, -54, 3, -63, 3, -60, 3, -63, 3, -122, 3, -53, 3, -57, 3, -59, 3, -121, 3, -48, 3, -121, 3, -33, 3, -51, 3, -54, 3, -123, 3, -63, 3, -58, 3, -36, 3, -51, 3, -38, 3, -50, 3, -55, 3, -53, 3, -51, 3, -121, 3, -34, 3, -63, 3, -51, 3, -33, 3, -105, 3, -55, 3, -63, 3, -52, 3, -107}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6656, r5, r13), null, getHeader())).o0OoO0oO0oOoO0O0oO();
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r6 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        r6.OoO0oOoO0O0Oo0oO0o(r15.get(0));
        r6.o0Oo0o0O0o0o0o0O0o(r52.oO0O0O0O0oOoO0O0Oo());
        r6.oO0o0o0O0O0oOoOo0o(r52.o0O0oO0O0oO0O0o0Oo());
        r6.oO0O0O0O0oOoO0O0Oo(r52.o0OoOoOo0O0OoOoOo0());
        r6.o0O0oO0O0oO0O0o0Oo(r52.O0o0oOoOo0oOoO0o0O());
        r6.o0OoOoOo0O0OoOoOo0(r52.o0o0oO0o0O0O0OoOo0().o0OoO0oO0oOoO0O0oO());
        StringBuilder r152 = new StringBuilder();
        r152.append(r52.O0oOoOoO0O0O0O0o0O().longValue() / 60);
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25933);
        r152.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r10, new byte[]{82, 83, -108, 76}));
        r6.oO0oO0oOo0oO0oO0Oo(r152.toString());
        ArrayList r153 = new ArrayList();
        LinkedHashMap r9 = new LinkedHashMap();
        Iterator r53 = r52.oOoO0O0O0o0oOoOoO0().iterator();
    L4:
        if (r53.hasNext() == false) goto L6;
        o0o0o0oOoO0oOo0OoO r102 = (o0o0o0oOoO0oOo0OoO) r53.next();
        StringBuilder r11 = new StringBuilder();
        r11.append(r102.oOo0Oo0oO0Oo0O0Oo0());
        int r132 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23126;
        r11.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r132, new byte[]{-11, 21}));
        r11.append(r13);
        int r122 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14851);
        r11.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r122, new byte[]{-123, 37}));
        r11.append(r102.o0OoO0oO0oOoO0O0oO());
        r153.add(r11.toString());
        goto L4
    L6:
        int r54 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24405;
        String r14 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{-20, 53, -106, -82});
        int r103 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22616);
        r9.put(r14, TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r103, new byte[]{17, 88}), r153));
        ArrayList r154 = new ArrayList();
        StringBuilder r16 = new StringBuilder();
        JsonObject r17 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-111, -32, -56, -80, -28, 22, -14, 65, 121, 107, -68, -74, 94, 105, -81, 12, 87, -16, -85, -72, -43, -115, 106, -36, -75, 27, -38, -43, -19, 50, 118, -58, 59, 53, 29, -62, -114, -71, 71, 3, 35, -101, -111, -71, -56, -126, 100, 27, 50, 20, -103, 101, -52, -95, 102, 48, 51, 70, 25, -13, -116, -27, -58, 13, 99, 92, -79, -19, 88, -87, 44, 20, 22, 85, 11, 120, 5, -17, 2, -93, -127, 76, 64, -48, 32, 42, -112, 79, -56, 126, -28, 98, 114, 115, 57, 103, 28, -82, -114, 50, 71, 69, -93, -4, 81, -87, -88, -112, 84, 23, -86, 93, -43, 35, 106, -20, 53, 49, 26, -54, 13, 53, -122, -107}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21469, r16, r22), null, getHeader())).getAsJsonObject();
        int r55 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 546;
        JsonArray r18 = r17.getAsJsonArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r55, new byte[]{95, -34, 95, -37, 95, -50, 95, -37}));
    L8:
        if (r0 >= r18.size()) goto L19;
        JsonObject r23 = r18.get(r0).getAsJsonObject();
        StringBuilder r7 = new StringBuilder();
        int r104 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5802);
        r7.append(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(r23.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r104, new byte[]{-93, 108, -93, 113, -93, 108, -93, 116, -93, 125})).getAsString()));
        int r112 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2635);
        r7.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r112, new byte[]{99, -87}));
        int r113 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14113);
        r7.append(r23.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r113, new byte[]{-112, -77, -112, -69, -112, -74})).getAsString());
        int r114 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9107);
        r7.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r114, new byte[]{-32, 98}));
        int r105 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2300;
        r7.append(r23.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r105, new byte[]{-23, 18, -23, 24, -23, 21})).getAsString());
        r154.add(r7.toString());
        r0 = r0 + 1;
        int r56 = oOoO0O0O0o0oOoOoO0;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r56, 82, 7, 1, r56) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L8;
        int r24 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1863039615;
        if (r24 != 1863039615) goto L14;
        int r25 = oOoO0O0O0o0oOoOoO0 + 170;
    L16:
        oOoO0O0O0o0oOoOoO0 = r25 & (-2);
        goto L8
    L14:
        if (r24 == 1981819058) goto L17;
        r25 = oOoO0O0O0o0oOoOoO0 + 88;
        goto L16
    L17:
        r25 = ((oOoO0O0O0o0oOoOoO0 + 98) & (-2)) + 198;
        goto L16
    L19:
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22358;
        String r03 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{-108, -100, -77, 23});
        int r26 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7865);
        r9.put(r03, TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r26, new byte[]{-109, 117}), r154));
        int r155 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19686);
        r6.oO0OoOoO0o0Oo0Oo0o(TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r155, new byte[]{123, -117, 123, -118, 123, -119}), r9.keySet()));
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10065);
        r6.O0oOoO0O0Oo0OoOo0o(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[]{96, -90, 96, -90, 96, -90}), r9.values()));
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r6);
    }

    public String getDuration(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31988);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[0]);
    L6:
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23850);
        if (r6.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{29, -58})) == false) goto L11;
        StringBuilder r2 = new StringBuilder();
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25281;
        r2.append(r6.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{21, 13}))[0]);
        return O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{61, -22, 35, -18}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10722), r2);
    L11:
        if (Integer.parseInt(r6) >= 60) goto L14;
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16143;
        return r6.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{65, 63}));
    L14:
        StringBuilder r0 = new StringBuilder();
        r0.append(Integer.parseInt(r6) / 60);
        return O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{18, -70, -44, -92}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25060), r0);
    }

    public String homeContent(boolean r22) {
        int r3 = 8;
        if (this.O0OoO0OoOoOo0oO0oO.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14081), new byte[]{-54, -41, -54, -49, -54, -48, -54, -48})) == true) goto L5;
        ArrayList r1 = new ArrayList();
        LinkedHashMap r2 = new LinkedHashMap();
        String[] r4 = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{-13, -66, -13, -77, -13, -70, -13, -81}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29364), this.O0OoO0OoOoOo0oO0oO).split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7190), new byte[]{-127, 0}));
        int r5 = r4.length;
        int r8 = 0;
    L7:
        if (r8 >= r5) goto L22;
        String r9 = r4[r8];
        r1.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r9, r9, null));
        ArrayList r10 = new ArrayList();
        String r13 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28663), new byte[]{91, -50, 45, -94, 22, -116, 11, 17, 5, -56});
        String r7 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14537), new byte[]{44, -73, 17, -86});
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO r15 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1899), new byte[]{-74, -89, -92, -101}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17300), new byte[]{-126, -4, -126, -25, -126, -4, -126, -23, -126, -28, -126, -6, -126, -23, -126, -26, -126, -29}));
        byte[] r12 = new byte[r3];
        r12 = {x032c: FILL_ARRAY_DATA  (LINE:813), data: [-82, 34, -112, 57, 87, -2, -83, -21} // fill-array;
        String[] r19 = r4;
        r10.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O(r13, r7, Arrays.asList(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO[]{r15, new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28206), r12), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13184), new byte[]{-4, -38, -2, 48, 127, 71, -65, -12, 95, -96})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22348), new byte[]{29, -57, 88, -45, 104, -51, 81, 91}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27764), new byte[]{119, 8, 119, 12, 119, 24, 119, 31, 119, 29, 119, 9, 119, 27})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27543), new byte[]{-57, -35, -7, -57, -1, -107, -2, -120}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11409), new byte[]{-15, 126, -15, 118})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17617), new byte[]{100, -59, 90, -33, 102, -13, -122, 10}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15771, new byte[]{96, -74, 48, 22, -104, 94, 76, 111}))})));
        int r20 = r5;
        r10.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32556, new byte[]{-10, -72, 123, 27, -67, -59, -34, -70, 111, 25, 55, -33, 27, -76, 13, -125}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5260, new byte[]{115, 123, -128, 78}), Arrays.asList(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO[]{new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10233, new byte[]{-121, 13, 70, -116, -80, 37, 67, 17}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10548, new byte[]{66, -123})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5808, new byte[]{111, 55, 111, 49, 61, 7, -5, 25, 33, -28, 33, 11}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17869, new byte[]{-36, -95})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19569), new byte[]{-52, 114, -26, 16, -13, 110, 121, -66, -68, -12, -116, 100, 123, 41}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3282, new byte[]{-79, 99})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29283), new byte[]{65, 71, 32, -117, -112, 35, -56, 29, -28, 39, 32, 13, -83, 29}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20470), new byte[]{88, -117})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5591, new byte[]{-72, 30, -72, 30, -22, 43, 44, 52, -10, -50, -10, 33}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22284), new byte[]{-68, 71}))})));
        r2.put(r9, r10);
        r8 = r8 + 1;
        int r32 = oOoO0O0O0o0oOoOoO0;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r32, 74, 7, 1, r32) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L20;
        switch(((-418762845) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1246079797: goto L19;
            case -1146789441: goto L18;
            case -418762845: goto L17;
            case 610145536: goto L15;
            case 1355894606: goto L14;
            default: goto L12;
        };
    L12:
        int r0 = oOoO0O0O0o0oOoOoO0 + 94;
    L13:
        oOoO0O0O0o0oOoOoO0 = r0 & (-2);
        goto L20
    L14:
        r0 = oOoO0O0O0o0oOoOoO0 + 58;
        goto L13
    L15:
        int r02 = (oOoO0O0O0o0oOoOoO0 + 130) & (-2);
    L16:
        r0 = r02 + 210;
        goto L13
    L17:
        r0 = oOoO0O0O0o0oOoOoO0 + 248;
        goto L13
    L18:
        r02 = oOoO0O0O0o0oOoOoO0;
        goto L16
    L19:
        r0 = oOoO0O0O0o0oOoOoO0 + 172;
    L20:
        r4 = r19;
        r5 = r20;
        r3 = 8;
        goto L7
    L22:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r1, r2);
    L5:
        return com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(this.O0OoO0OoOoOo0oO0oO.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9512), new byte[]{-81, -23, -41, -78, -21, -113, -11, -98})).getAsString());
    }

    public String homeVideoContent() {
        JsonObject r0 = this.O0OoO0OoOoOo0oO0oO;
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24847);
        if (r0.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{-128, 119, -128, 113, -128, 112, -128, 121})) == true) goto L6;
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6719;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{125, -20, 125, -22});
    L6:
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12795);
        o0o0oO0o0O0O0OoOo0 r02 = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{-8, -111, -4, 8, -2, 74, -1, 111, -1, -4, -1, -3, 127, -52, 63, -34, 31, -103, 15, -116, -121, -105, -61, -47, 97, -99, 48, -106, 24, 19, 12, 86, 6, 125, -125, 102, -63, -21, 96, -86, -80, 79, 88, 83, -84, 119, -42, 97, 107, 41, -75, -5, -38, -18, -19, 23, -10, -43, -5, 58, -3, -127, -2, -65, -1, 5, -1, -63, -1, -65, -1, -97, 127, -112, 63, -102, -97, -98, 79, -101, -89, -48, 83, -113, 41, -112, 20, -113, 10, 10, 5, 83, 2, -2, -127, 61, -64, -104, -32, 35, -16, 90, -8, 41, -4, 56, -2, 53}), null, getHeader()));
        ArrayList r14 = new ArrayList();
        Iterator r03 = com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(r02.o0OoO0oO0oOoO0O0oO().o0o0o0oOoO0oOo0OoO()).iterator();
    L8:
        if (r03.hasNext() == false) goto L23;
        r14.add(((com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0O0o0OoOo0oO0oO0o) r03.next()).O0OoO0OoOoOo0oO0oO());
        oOoO0O0O0o0oOoOoO0 = 22;
        if ((((22 * 22) + 29) % 81) != 0) goto L8;
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 996527280;
        if (r3 != (-618477022)) goto L14;
        int r2 = oOoO0O0O0o0oOoOoO0 + 102;
    L19:
        int r22 = r2 & (-2);
    L17:
        oOoO0O0O0o0oOoOoO0 = r22;
        goto L8
    L14:
        if (r3 == 418240646) goto L20;
        if (r3 == 996527280) goto L18;
        r22 = (oOoO0O0O0o0oOoOoO0 + 22) & (-2);
        goto L17
    L18:
        r2 = oOoO0O0O0o0oOoOoO0 + 128;
        goto L19
    L20:
        r2 = oOoO0O0O0o0oOoOoO0 + 158;
        goto L19
    L23:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r14);
    }

    public void init(Context r7, String r8) {
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(r8);
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 654274839;
        if (r72 != (-2095004023)) goto L5;
        int r73 = ((oOoO0O0O0o0oOoOoO0 + 196) & (-2)) + 128;
    L8:
        oOoO0O0O0o0oOoOoO0 = r73 & (-2);
        String r74 = o0o0o0oOoO0oOo0OoO;
        switch(((-1338873086) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1338873086: goto L19;
            case 120482962: goto L18;
            case 289758558: goto L17;
            case 1649942516: goto L16;
            default: goto L14;
        };
    L14:
        int r82 = oOoO0O0O0o0oOoOoO0 + 172;
    L15:
        oOoO0O0O0o0oOoOoO0 = r82 & (-2);
        if (r74.isEmpty() == false) goto L96;
        byte[] r75 = {-70, 127, 93, 127, 46, -15, 23, 50, 11, -46, 5, -22, 2, -57, 1, 91, 0, -37, 0, 45, -128, 71, -64, 57, 96, 105, 48, 108, 24, 110, 12, 104, -122, 98, 67, 105, 33, -20, 16, -87, 8, 78, -124, 83, -62, 119, -31, 97, 112, -87, -72, 59, -36, 14, 110, 118, 55, 122, -101, -21, -51, -84, 102, -107, 51, 21, -103, -42, 76, -72, 38, 65, -109, 81, -55, -14, 100, -93, -78, 1, 89, 86, 44, -21, 22, 99, 11, 85, 5, -29, -126, -96};
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1911957916);
        if (r1 != (-1911957916)) goto L26;
        int r12 = oOoO0O0O0o0oOoOoO0 + 248;
    L28:
        oOoO0O0O0o0oOoOoO0 = r12 & (-2);
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26773);
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 410844338;
        if (r2 != (-1042655358)) goto L34;
        int r22 = ((oOoO0O0O0o0oOoOoO0 + 214) & (-2)) + 22;
    L37:
        oOoO0O0O0o0oOoOoO0 = r22 & (-2);
        String r76 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, r75);
        switch((1807051882 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1997588449: goto L49;
            case -1609536464: goto L48;
            case -464081939: goto L47;
            case 1447550060: goto L46;
            case 1807051882: goto L45;
            default: goto L43;
        };
    L43:
        int r14 = oOoO0O0O0o0oOoOoO0 + 182;
    L44:
        oOoO0O0O0o0oOoOoO0 = r14 & (-2);
        JSONObject r15 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r76, null, null));
        byte[] r77 = {-112, -7, -112, -4, -112, -23, -112, -4};
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32250;
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2108143462;
        if (r3 != (-111574671)) goto L53;
        int r32 = ((oOoO0O0O0o0oOoOoO0 + 30) & (-2)) + 178;
    L56:
        oOoO0O0O0o0oOoOoO0 = r32 & (-2);
        String r78 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, r77);
        switch(((-557965291) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -2075644977: goto L67;
            case -557965291: goto L66;
            case 332509112: goto L65;
            case 1031580269: goto L64;
            default: goto L62;
        };
    L62:
        int r24 = oOoO0O0O0o0oOoOoO0 + 162;
    L63:
        oOoO0O0O0o0oOoOoO0 = r24 & (-2);
        JSONObject r79 = r15.getJSONObject(r78);
        byte[] r16 = {73, -26, 73, -37, 73, -73};
        int r25 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19085;
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1307934464);
        if (r33 != (-1307934464)) goto L71;
        int r34 = oOoO0O0O0o0oOoOoO0 + 10;
    L73:
        oOoO0O0O0o0oOoOoO0 = r34 & (-2);
        String r17 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r25, r16);
        int r26 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 655964474;
        if (r26 != (-2100748253)) goto L79;
        int r27 = oOoO0O0O0o0oOoOoO0 + 82;
    L82:
        oOoO0O0O0o0oOoOoO0 = r27 & (-2);
        String r18 = r79.optString(r17);
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6064);
        String r710 = r79.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r35, new byte[]{-66, -105, -33, 37, 111, -119}));
        if (TextUtils.isEmpty(r18) == true) goto L90;
        StringBuilder r28 = new StringBuilder();
        r28.append(o0o0o0oOoO0oOo0OoO);
        o0o0o0oOoO0oOo0OoO = O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-84, -13, -42, 61, -21, 82, 117, -5, 58, -83, 29, 87, 14, -113}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13104), r28, r18);
    L90:
        if (TextUtils.isEmpty(r710) == true) goto L96;
        if (TextUtils.isEmpty(o0o0o0oOoO0oOo0OoO) == true) goto L94;
        StringBuilder r19 = new StringBuilder();
        r19.append(o0o0o0oOoO0oOo0OoO);
        o0o0o0oOoO0oOo0OoO = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{107, -121, 107, -100}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15449), r19);
    L94:
        StringBuilder r110 = new StringBuilder();
        r110.append(o0o0o0oOoO0oOo0OoO);
        o0o0o0oOoO0oOo0OoO = O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{111, -124, 55, -122, 27, -113, -115, -107, -58, -102, -29, 75, 113, -126}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18217, r110, r710);
        goto L96
    L79:
        if (r26 == (-435637492)) goto L84;
        if (r26 == 655964474) goto L83;
        r27 = oOoO0O0O0o0oOoOoO0 + 204;
        goto L82
    L83:
        r27 = oOoO0O0O0o0oOoOoO0 + 168;
        goto L82
    L84:
        r27 = oOoO0O0O0o0oOoOoO0 + 24;
        goto L82
    L71:
        if (r33 == (-356546243)) goto L74;
        r34 = oOoO0O0O0o0oOoOoO0 + 84;
        goto L73
    L74:
        r34 = ((oOoO0O0O0o0oOoOoO0 + 202) & (-2)) + 208;
        goto L73
    L64:
        r24 = oOoO0O0O0o0oOoOoO0 + 12;
        goto L63
    L65:
        r24 = oOoO0O0O0o0oOoOoO0 + 240;
        goto L63
    L66:
        r24 = oOoO0O0O0o0oOoOoO0 + 2;
        goto L63
    L67:
        r24 = ((oOoO0O0O0o0oOoOoO0 + 26) & (-2)) + 216;
        goto L63
    L53:
        if (r3 == 890890853) goto L58;
        if (r3 == 2108143462) goto L57;
        r32 = oOoO0O0O0o0oOoOoO0 + 190;
        goto L56
    L57:
        r32 = oOoO0O0O0o0oOoOoO0 + 102;
        goto L56
    L58:
        r32 = ((oOoO0O0O0o0oOoOoO0 + 34) & (-2)) + 192;
        goto L56
    L45:
        r14 = oOoO0O0O0o0oOoOoO0 + 254;
        goto L44
    L46:
        r14 = ((oOoO0O0O0o0oOoOoO0 + 252) & (-2)) + 128;
        goto L44
    L47:
        r14 = ((oOoO0O0O0o0oOoOoO0 + 32) & (-2)) + 98;
        goto L44
    L48:
        r14 = ((oOoO0O0O0o0oOoOoO0 + 128) & (-2)) + 204;
        goto L44
    L49:
        r14 = oOoO0O0O0o0oOoOoO0 + 208;
        goto L44
    L34:
        if (r2 == (-126126930)) goto L39;
        if (r2 == 410844338) goto L38;
        r22 = oOoO0O0O0o0oOoOoO0 + 28;
        goto L37
    L38:
        r22 = oOoO0O0O0o0oOoOoO0 + 162;
        goto L37
    L39:
        r22 = ((oOoO0O0O0o0oOoOoO0 + 240) & (-2)) + 52;
        goto L37
    L26:
        if (r1 == (-756826907)) goto L29;
        r12 = oOoO0O0O0o0oOoOoO0 + 252;
        goto L28
    L29:
        r12 = oOoO0O0O0o0oOoOoO0 + 164;
    L96:
        if (o0o0oO0o0O0O0OoOo0 != null) goto L98;
    L100:
        int r711 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23958);
        com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0OoO0OoOoOo0oO0oO r712 = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r711, new byte[]{-118, -107, -118, -120, -118, -117, -118, -114, -118, -118, -118, -62, -118, -44, -118, -43, -118, -108, -118, -124, -118, -98, -118, -40, -118, -109, -118, -103, -118, -97, -118, -101, -118, -113, -118, -123, -118, -125, -118, -121, -118, -57, -118, -117, -118, -124, -118, -121, -118, -54, -118, -100, -118, -56, -118, -111, -118, -124, -118, -126, -118, -50, -118, -117, -118, -77, -118, -88, -118, -70, -118, -84, -118, -65, -118, -71, -118, -72, -118, -65, -118, -6, -118, -70, -118, -74, -118, -96}), null, getHeader())).o0OoO0oO0oOoO0O0oO();
        oO0o0O0O0o0o0oOo0o = r712.O0O0o0OoOo0oO0oO0o();
        o0o0oO0o0O0O0OoOo0 = r712.OoO0oOoO0O0Oo0oO0o();
    L101:
        JsonObject r713 = this.O0OoO0OoOoOo0oO0oO;
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27285;
        if (r713.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{67, -16, 67, -3, 67, -2, 67, -5, 67, -2, 67, -13})) == false) goto L112;
        JsonObject r714 = this.O0OoO0OoOoOo0oO0oO;
        String r715 = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-116, -121, -116, -118, -116, -119, -116, -116, -116, -119, -116, -124}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13661, r714);
        int r02 = oOoO0O0O0o0oOoOoO0;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r02, 70, 7, 1, r02) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L113;
        int r83 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-527451196);
        if (r83 == (-1232517350)) goto L111;
        if (r83 == (-527451196)) goto L110;
        int r84 = oOoO0O0O0o0oOoOoO0 + 216;
    L109:
        oOoO0O0O0o0oOoOoO0 = r84 & (-2);
        goto L113
    L110:
        r84 = oOoO0O0O0o0oOoOoO0 + 240;
        goto L109
    L111:
        r84 = oOoO0O0O0o0oOoOoO0 + 194;
    L113:
        O0O0o0OoOo0oO0oO0o = r715;
        if (TextUtils.isEmpty(r715) == false) goto L117;
        O0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0O0O0OoO0oOo0(oOo0Oo0oO0Oo0O0Oo0());
        return;
    L117:
        return;
    L112:
        int r85 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9600;
        r715 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r85, new byte[0]);
        goto L113
    L98:
        if (oO0o0O0O0o0o0oOo0o.isEmpty() == true) goto L100;
    L16:
        r82 = oOoO0O0O0o0oOoOoO0 + 26;
        goto L15
    L17:
        r82 = ((oOoO0O0O0o0oOoOoO0 + 230) & (-2)) + 116;
        goto L15
    L18:
        r82 = ((oOoO0O0O0o0oOoOoO0 + 108) & (-2)) + 120;
        goto L15
    L19:
        r82 = oOoO0O0O0o0oOoOoO0 + 52;
        goto L15
    L5:
        if (r72 == (-752088570)) goto L10;
        if (r72 == 654274839) goto L9;
        r73 = oOoO0O0O0o0oOoOoO0 + 234;
        goto L8
    L9:
        r73 = oOoO0O0O0o0oOoOoO0 + 222;
        goto L8
    L10:
        r73 = ((oOoO0O0O0o0oOoOoO0 + 58) & (-2)) + 172;
        goto L8
    }

    public String playerContent(String r11, String r12, List<String> r13) {
        String[] r122 = r12.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10679), new byte[]{-94, 37, -94, 82}));
        String r0 = r122[0];
        String r123 = r122[1];
        AwInit.execute(new com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.O0o0oOoOo0oOoO0o0O(this, r0));
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        StringBuilder r4 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-82, -90, -82, -69, -82, -72, -82, -67, -82, -71, -82, -15, -82, -25, -82, -26, -82, -89, -82, -73, -82, -83, -82, -21, -82, -96, -82, -86, -82, -84, -82, -88, -82, -68, -82, -74, -82, -80, -82, -76, -82, -12, -82, -72, -82, -73, -82, -76, -82, -7, -82, -81, -82, -5, -82, -91, -82, -66, -82, -78, -82, -87, -82, -76, -82, -100, -82, -64, -82, -100, -82, -127, -82, -117, -82, -110, -82, -99, -82, -101, -82, -118, -82, -40, -82, -123, -82, -109, -82, -117, -82, -121, -82, -35}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7464), r4, r0);
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-117, -12, -117, -79, -117, -69, -117, -74, -117, -17}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-12335), r4, r123);
        com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0OoO0OoOoOo0oO0oO r42 = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{122, -27, 122, -77, 122, -81, 122, -3, 122, -10, 122, -12, 122, -14, 122, -30, 122, -83, 122, -92, 122, -65, 122, -87, 122, -93, 122, -13, 122, -7, 122, -4, 122, -25, 122, -22, 122, -9, 122, -74, 122, -72, 122, -93, 122, -89, 122, -65, 122, -26, 122, -21}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18335, r4), null, getHeader())).o0OoO0oO0oOoO0O0oO();
        int r5 = 0;
    L4:
        if (r5 >= r42.oOo0Oo0oO0Oo0O0Oo0().size()) goto L6;
        r3.add(String.valueOf(((Integer) r42.oOo0Oo0oO0Oo0O0Oo0().get(r5)).intValue()));
        r2.add((String) r42.o0OoO0oO0oOoO0O0oO().get(r5));
        r5 = r5 + 1;
        goto L4
    L6:
        ArrayList r43 = new ArrayList();
        String r52 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19526, new byte[]{-61, 101, -61, 120, -61, 123, -61, 126, -61, 122, -61, 50, -61, 36, -61, 37, -61, 100, -61, 116, -61, 110, -61, 40, -61, 99, -61, 105, -61, 111, -61, 107, -61, 127, -61, 117, -61, 115, -61, 119, -61, 55, -61, 123, -61, 116, -61, 119, -61, 58, -61, 108, -61, 56, -61, 96, -61, 32, -61, 63, -61, 119, -61, 127, -61, 2, -61, 64, -61, 70, -61, 93, -61, 93, -61, 6, -61, 88, -61, 69, -61, 26, -61, 75, -61, 78, -61, 66, -61, 28}).concat(r123);
        int r6 = 0;
    L8:
        if (r6 >= r2.size()) goto L10;
        r43.add((String) r2.get(r6));
        StringBuilder r7 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-8, -99, -8, -97, -8, -126, -8, -107, -8, -108, -8, -41, -8, -62, -8, -62, -8, -119, -8, -126, -8, -48, -8, -113, -8, -124, -8, -127, -8, -124, -8, -53, -8, -116, -8, -101, -8, -124, -8, -119, -8, -48}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21978, r7, r0);
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{-105, -92, 75, -94, -91, -119, -46, -108, -23, 69}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27577), r7, r123);
        r7.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15355), new byte[]{40, 55, 40, 96, 40, 127, 40, 44}));
        r7.append((String) r3.get(r6));
        r7.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13610, new byte[]{120, -6, 120, -88, 120, -91, 120, -84, 120, -71, 120, -31, 120, -79, 120, -84, 120, -72}));
        r43.add(r7.toString());
        r6 = r6 + 1;
        goto L8
    L10:
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O r124 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O();
        r124.O0OoO0o0o0oOo0oO0O(r43);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0 r02 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0();
        r02.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11921, new byte[]{-29, 17, -117, 112}));
        r02.oOo0Oo0oO0Oo0O0Oo0(r52);
        r124.O0OoO0OoOoOo0oO0oO(Arrays.asList(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0[]{r02}));
        r124.O0o0oOoOo0oOoO0o0O();
        r124.oO0o0O0O0o0o0oOo0o(getHeader());
        return r124.toString();
    }

    public String searchContent(String r3, boolean r4) {
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16055);
        return categoryContent(r3, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[]{-77, 97}), true, new HashMap());
    }
}
