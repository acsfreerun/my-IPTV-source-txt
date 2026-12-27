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
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Bili extends Spider {
    public static oO0O0O0O0oOoO0O0Oo o0o0oO0o0O0O0OoOo0 = null;
    public static int oOoO0O0O0o0oOoOoO0 = 568421114;
    public JsonObject O0OoO0OoOoOo0oO0oO;
    public final HashMap O0o0oOoOo0oOoO0o0O = new HashMap();
    public static final List O0oOoOoO0O0O0O0o0O = Arrays.asList(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1310, new byte[]{58, -12, 58, -10, 58, -9, 58, -4, 58, -13}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28763), new byte[]{35, 21, 35, 22, 35, 20, 35, 21, 35, 20}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21904, new byte[]{118, -37, 118, -39, 118, -40, 118, -38, 118, -38}));
    public static String o0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3222), new byte[0]);
    public static String O0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12005), new byte[0]);
    public static String oO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18572), new byte[0]);

    public static String O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O) {
        return o0o0oOoOo0oOoO0o0O.oO0o0O0O0o0o0oOo0o().startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12735), new byte[]{-86, 55, -86, 40, -86, 37, -86, 36, -86, 46})) ? o0OoO0oO0oOoO0O0oO(o0o0oOoOo0oOoO0o0O, String.format(Locale.getDefault(), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3442, new byte[]{-16, -100, -16, -111, -16, -99, -16, -109, -16, -100, -16, -128, -16, -55, -16, -45, -16, -47, -16, -121, -16, -45, -16, -44, -16, -125, -16, -99, -16, -112, -16, -128, -16, -100, -16, -55, -16, -45, -16, -47, -16, -121, -16, -45, -16, -44, -16, -110, -16, -122, -16, -107, -16, -103, -16, -111, -16, -90, -16, -107, -16, -128, -16, -111, -16, -55, -16, -45, -16, -47, -16, -121, -16, -45, -16, -44, -16, -121, -16, -107, -16, -122, -16, -55, -16, -45, -16, -47, -16, -121, -16, -45}), o0o0oOoOo0oOoO0o0O.o0o0o0oOoO0oOo0OoO(), o0o0oOoOo0oOoO0o0O.o0OoO0o0Oo0o0o0OoO(), o0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O(), o0o0oOoOo0oOoO0o0O.o0o0oO0o0O0O0OoOo0())) : o0o0oOoOo0oOoO0o0O.oO0o0O0O0o0o0oOo0o().startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29668, new byte[]{56, -43, 28, 47, -114, 73, 71, 127, -93, -28})) ? o0OoO0oO0oOoO0O0oO(o0o0oOoOo0oOoO0o0O, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32373, new byte[0])) : com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30784, new byte[0]);
    }

    public static Map<String, String> getHeader() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        int i;
        int i2;
        int i3;
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 572804299;
        oOoO0O0O0o0oOoOoO0 = (iO0o0o0oOoO0oOo0OoO != 210863008 ? iO0o0o0oOoO0oOo0OoO != 572804299 ? iO0o0o0oOoO0oOo0OoO != 2004125644 ? oOoO0O0O0o0oOoOoO0 + 230 : oOoO0O0O0o0oOoOoO0 + 110 : oOoO0O0O0o0oOoOoO0 + 182 : ((oOoO0O0O0o0oOoOoO0 + 104) & (-2)) + 162) & (-2);
        HashMap map = new HashMap();
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1831), new byte[]{-74, -82, -74, -119, -74, -100, -74, -118, -74, -46, -74, -65, -74, -102, -74, -103, -74, -99, -74, -122});
        switch (450460823 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -584727167:
                i = oOoO0O0O0o0oOoOoO0 + 100;
                break;
            case 49596913:
                i = ((oOoO0O0O0o0oOoOoO0 + 178) & (-2)) + 170;
                break;
            case 134789803:
                i = ((oOoO0O0O0o0oOoOoO0 + 232) & (-2)) + 34;
                break;
            case 450460823:
                i = oOoO0O0O0o0oOoOoO0 + 156;
                break;
            case 691083903:
                i = ((oOoO0O0O0o0oOoOoO0 + 66) & (-2)) + 126;
                break;
            default:
                i = oOoO0O0O0o0oOoOoO0 + 218;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i & (-2);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
        StringBuilder sb = new StringBuilder(125);
        sb.append("⣳⣑⣄⣗⣒⣒⣟⢑⢋⢐⢎⢞⢖⣩⣗⣐⣚⣑⣉⣍⢞⣰⣪⢞⢏⢎⢐⢎⢅⢞⣩⣗⣐⢈⢊⢅⢞⣆⢈⢊⢗⢞⣿⣎⣎⣒⣛⣩⣛⣜⣵⣗⣊⢑⢋⢍⢉⢐⢍⢈⢞⢖⣵⣶⣪⣳⣲⢒⢞⣒⣗⣕⣛⢞⣹⣛⣝⣕⣑⢗⢞⣽⣖⣌⣑⣓⣛⢑⢏⢊⢆⢐⢎⢐⢎⢐⢎⢞⣭⣟⣘⣟⣌⣗⢑⢋⢍⢉⢐⢍⢈⢞⣻⣚⣙⢑⢏⢊⢆⢐⢎⢐⢎⢐⢎");
        switch (645611068 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -868897400:
            case 645611068:
                i2 = oOoO0O0O0o0oOoOoO0 + 42;
                break;
            case -424120342:
                i2 = ((oOoO0O0O0o0oOoOoO0 + 228) & (-2)) + 54;
                break;
            case 1420632281:
                i2 = ((oOoO0O0O0o0oOoOoO0 + 38) & (-2)) + 10;
                break;
            default:
                i2 = oOoO0O0O0o0oOoOoO0 + 98;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i2 & (-2);
        switch ((-1823747631) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1823747631:
                i3 = oOoO0O0O0o0oOoOoO0 + 154;
                break;
            case -1424170854:
                i3 = oOoO0O0O0o0oOoOoO0 + 246;
                break;
            case -1341602476:
                i3 = oOoO0O0O0o0oOoOoO0 + 12;
                break;
            case 569930301:
                i3 = oOoO0O0O0o0oOoOoO0 + 216;
                break;
            case 766067240:
                i3 = oOoO0O0O0o0oOoOoO0 + 200;
                break;
            default:
                i3 = oOoO0O0O0o0oOoOoO0 + 50;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i3 & (-2);
        String string = sb.toString();
        int i4 = iO0O0oO0O0oO0O0o0Oo ^ (-6782);
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2115734705;
        oOoO0O0O0o0oOoOoO0 = (iOOoO0O0O0o0oOoOoO0 != 678824735 ? iOOoO0O0O0o0oOoOoO0 != 2115734705 ? oOoO0O0O0o0oOoOoO0 + 72 : oOoO0O0O0o0oOoOoO0 + 134 : oOoO0O0O0o0oOoOoO0 + 206) & (-2);
        map.put(strO0o0oO0o0O0O0OoOo0, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(i4, string));
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11719, new byte[]{-70, 82, -70, 101, -70, 102, -70, 101, -70, 114, -70, 101, -70, 114});
        byte[] bArr = {32, -28, 16, 50, -120, 87, 68, 97, -94, 123, -47, 62, -24, -83, 116, 110, -70, 87, -35, 103, 110, -1, -73, 106, -37, -64, -19, -72, -10, -124, 123, 29, 61, -40, 30, -76, -113, 2, -57, -34, -29, -11, 113, -114, 56, -103, 28, 22};
        int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18913;
        int iOOoO0O0O0o0oOoOoO03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1277183585;
        oOoO0O0O0o0oOoOoO0 = (iOOoO0O0O0o0oOoOoO03 != -1938026350 ? iOOoO0O0O0o0oOoOoO03 != 1277183585 ? iOOoO0O0O0o0oOoOoO03 != 1380326324 ? oOoO0O0O0o0oOoOoO0 + 150 : oOoO0O0O0o0oOoOoO0 + 210 : oOoO0O0O0o0oOoOoO0 + 190 : ((oOoO0O0O0o0oOoOoO0 + 70) & (-2)) + 158) & (-2);
        map.put(strOO0o0o0O0O0oOoOo0o, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iOOoO0O0O0o0oOoOoO02, bArr));
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(O0O0o0OoOo0oO0oO0o)) {
            sb2.append(O0O0o0OoOo0oO0oO0o);
        }
        if (!TextUtils.isEmpty(o0o0o0oOoO0oOo0OoO)) {
            if (sb2.length() > 0) {
                if (!sb2.toString().trim().endsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27413), new byte[]{-92, 101}))) {
                    sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9627), new byte[]{-10, 118, -10, 109}));
                }
            }
            sb2.append(o0o0o0oOoO0oOo0OoO);
        }
        String string2 = sb2.toString();
        if (!TextUtils.isEmpty(string2)) {
            String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25051, new byte[]{14, -38, -121, 51, 67, -63, -95, -68, 80, -126, -88, 16});
            int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1245004398);
            oOoO0O0O0o0oOoOoO0 = (iO0o0oOoOo0oOoO0o0O != -2087155090 ? iO0o0oOoOo0oOoO0o0O != -1245004398 ? iO0o0oOoOo0oOoO0o0O != 921411265 ? oOoO0O0O0o0oOoOoO0 + 164 : ((oOoO0O0O0o0oOoOoO0 + 238) & (-2)) + 148 : oOoO0O0O0o0oOoOoO0 + 90 : ((oOoO0O0O0o0oOoOoO0 + 52) & (-2)) + 130) & (-2);
            map.put(strOO0o0O0O0o0o0oOo0o, string2);
        }
        return map;
    }

    public static String o0OoO0oO0oOoO0O0oO(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O, String str) {
        return String.format(Locale.getDefault(), com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6824), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(269, "鱙鰤鰁鰄鰕鰑鰄鰑鰌鰊鰋鰶鰀鰑鱛鱯鱙鰦鰊鰋鰑鰀鰋鰑鰦鰊鰈鰕鰊鰋鰀鰋鰑鱅鰆鰊鰋鰑鰀鰋鰑鰱鰜鰕鰀鱘鱇鱀鰖鱇鱊鱛鱯鱙鰷鰀鰕鰗鰀鰖鰀鰋鰑鰄鰑鰌鰊鰋鱅鰌鰁鱘鱇鱀鰖鱇鱅鰇鰄鰋鰁鰒鰌鰁鰑鰍鱘鱇鱀鰖鱇鱅鰆鰊鰁鰀鰆鰖鱘鱇鱀鰖鱇鱅鰈鰌鰈鰀鰱鰜鰕鰀鱘鱇鱀鰖鱇鱀鰖鱅鰖鰑鰄鰗鰑鰲鰌鰑鰍鰶鰤鰵鱘鱇鱀鰖鱇鱛鱯鱙鰧鰄鰖鰀鰰鰷鰩鱛鱀鰖鱙鱊鰧鰄鰖鰀鰰鰷鰩鱛鱯鱙鰶鰀鰂鰈鰀鰋鰑鰧鰄鰖鰀鱅鰌鰋鰁鰀鰝鰷鰄鰋鰂鰀鱘鱇鱀鰖鱇鱛鱯鱙鰬鰋鰌鰑鰌鰄鰉鰌鰟鰄鰑鰌鰊鰋鱅鰗鰄鰋鰂鰀鱘鱇鱀鰖鱇鱊鱛鱯鱙鱊鰶鰀鰂鰈鰀鰋鰑鰧鰄鰖鰀鱛鱯鱙鱊鰷鰀鰕鰗鰀鰖鰀鰋鰑鰄鰑鰌鰊鰋鱛鱯鱙鱊鰤鰁鰄鰕鰑鰄鰑鰌鰊鰋鰶鰀鰑鱛")), o0o0oOoOo0oOoO0o0O.oO0o0O0O0o0o0oOo0o().split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29207, new byte[]{-53, 99}))[0], o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o() + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24617), new byte[]{-51, 100}) + o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO(), o0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(), o0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O(), o0o0oOoOo0oOoO0o0O.oO0o0O0O0o0o0oOo0o(), TextUtils.isEmpty(str) ? com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22257, new byte[0]) : com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32650, new byte[]{114, -55}).concat(str), o0o0oOoOo0oOoO0o0O.oO0O0O0O0oOoO0O0Oo(), o0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0().replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26707, new byte[]{-41, 57}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26834, new byte[]{-43, -71, -43, -2, -43, -14, -43, -17, -43, -92})), o0o0oOoOo0oOoO0o0O.oOoO0O0O0o0oOoOoO0().o0OoO0oO0oOoO0O0oO(), o0o0oOoOo0oOoO0o0O.oOoO0O0O0o0oOoOoO0().oOo0Oo0oO0Oo0O0Oo0());
    }

    public static File oOo0Oo0oO0Oo0O0Oo0() {
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14546, new byte[]{-85, 6, 85, -37, -86, -75, 85, 5}));
    }

    public static Object[] proxy(Map<String, String> map) {
        String str = map.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28388, new byte[]{54, 72, -101, 98, -51, -29, -26, -95}));
        String str2 = map.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9668), new byte[]{75, -110, 37, -111, 18, -104}));
        String str3 = map.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16442, new byte[]{55, 24, 55, 6}));
        String str4 = map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7388), new byte[]{77, 27, 77, 14, 77, 33, 77, 23, 77, 26}));
        StringBuilder sb = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-88, 32, -88, 60, -88, 60, -88, 56, -88, 59, -88, 114, -88, 103, -88, 103, -88, 41, -88, 56, -88, 33, -88, 102, -88, 42, -88, 33, -88, 36, -88, 33, -88, 42, -88, 33, -88, 36, -88, 33, -88, 102, -88, 43, -88, 39, -88, 37, -88, 103, -88, 48, -88, 103, -88, 56, -88, 36, -88, 41, -88, 49, -88, 45, -88, 58, -88, 103, -88, 56, -88, 36, -88, 41, -88, 49, -88, 61, -88, 58, -88, 36, -88, 119, -88, 41, -88, 62, -88, 33, -88, 44, -88, 117}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2011, sb, str);
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-36, -94, -36, -26, -36, -17, -36, -29, -36, -67}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20424, sb, str2);
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-81, -107, -81, -61, -81, -33, -81, -115}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7256, sb, str3);
        String strOo0O0o0oO0o0oOoOo0 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{117, -98, 117, -34, 117, -42, 117, -50, 117, -39, 117, -44, 117, -123, 117, -116, 117, -120, 117, -116, 117, -128, 117, -98, 117, -34, 117, -41, 117, -51, 117, -54, 117, -45, 117, -123, 117, -119}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24217, sb);
        if (map.containsKey(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20504, new byte[]{-43, 16, -22, -57}))) {
            StringBuilder sb2 = new StringBuilder();
            O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-87, -15, -87, -19, -87, -19, -87, -23, -87, -22, -87, -93, -87, -74, -87, -74, -87, -8, -87, -23, -87, -16, -87, -73, -87, -5, -87, -16, -87, -11, -87, -16, -87, -5, -87, -16, -87, -11, -87, -16, -87, -73, -87, -6, -87, -10, -87, -12, -87, -74, -87, -23, -87, -2, -87, -6, -87, -74, -87, -23, -87, -11, -87, -8, -87, -32, -87, -4, -87, -21, -87, -74, -87, -18, -87, -4, -87, -5, -87, -74, -87, -23, -87, -11, -87, -8, -87, -32, -87, -20, -87, -21, -87, -11, -87, -90, -87, -8, -87, -17, -87, -16, -87, -3, -87, -92}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5166), sb2, str);
            O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{86, -33, -85, 31, -43, -41, -22, -69, -11, 82}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4539, sb2, str2);
            sb2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-849), new byte[]{94, -93, 94, -31, 94, -9, 94, -39, 94, -24, 94, -28, 94, -66}));
            sb2.append(str4);
            sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17263), new byte[]{120, 82, 120, 5, 120, 26, 120, 73}));
            sb2.append(str3);
            strOo0O0o0oO0o0oOoOo0 = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{41, 98, 41, 35, 41, 40, 41, 49, 41, 37, 41, 51, 41, 127, 41, 115, 41, 106, 41, 43, 41, 32, 41, 57, 41, 41, 41, 37, 41, 119, 41, 127, 41, 100, 41, 97, 41, 110, 41, 113, 41, 54, 41, 62, 41, 39, 41, 33, 41, 55, 41, 96, 41, 111}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21567, sb2);
        }
        com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(strOo0O0o0oO0o0oOoOo0, null, getHeader())).o0OoO0oO0oOoO0O0oO();
        String strOO0o0O0O0o0o0oOo0o = o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o();
        com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0ooO0OoO0OoOoOo0oO0oO = o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO();
        if (o0ooo0oo0oooo0o0ooO0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O().isEmpty()) {
            HashMap map2 = new HashMap();
            map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18409), new byte[]{112, -73, 112, -108, 112, -104, 112, -102, 112, -113, 112, -110, 112, -108, 112, -107}), strOO0o0O0O0o0o0oOo0o);
            return new Object[]{302, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30063, new byte[]{-78, 111, -78, 112, -78, 125, -78, 124, -78, 118, -78, 54, -78, 116, -78, 105, -78, 45}), new ByteArrayInputStream(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14480, new byte[]{-23, 118, 116, -110, -70, 99}).getBytes()), map2};
        }
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        for (O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O : o0ooo0oo0oooo0o0ooO0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO()) {
            if (O0oOoOoO0O0O0O0o0O.contains(o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o())) {
                sb4.append(O0OoO0OoOoOo0oO0oO(o0o0oOoOo0oOoO0o0O));
            }
        }
        for (O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O2 : o0ooo0oo0oooo0o0ooO0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O()) {
            if (o0o0oOoOo0oOoO0o0O2.O0O0o0OoOo0oO0oO0o().equals(str3)) {
                sb3.append(O0OoO0OoOoOo0oO0oO(o0o0oOoOo0oOoO0o0O2));
            }
        }
        return new Object[]{200, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25349), new byte[]{-106, 112, -106, 96, -106, 99, -106, 126, -106, 124, -106, 119, -106, 118, -106, 98, -106, 112, -106, 119, -106, 117, -106, 53, -106, 121, -106, 125, -106, 108, -106, 118, -106, 42, -106, 120, -106, 110, -106, 110}), new ByteArrayInputStream(String.format(Locale.getDefault(), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7221, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(347, "㼱㽁㽟㽊㼩㽰㽦㽦㽫㽷㼽㽾㽲㽩㼾㼠㽵㽨㽫㽮㼣㼷㼴㽭㽢㽣㼹㽡㼢㼾㽼㽠㽊㼃㼝㼞㼙㼙㼄㽲㽨㽨㽴㽅㽉㽅㽎㽃㼐㽕㽑㽍㽍㽙㽕㽙㽐㼖㼗㽎㽜㽜㽝㽁㽰㽮㼺㼼㼧㽲㼦㼺㼠㼣㽽㼢㼠㼳㼫㽸㼮㼿㼷㼻㼴㼹㽡㼷㼥㼰㽭㽤㽡㽡㽢㽰㽍㼔㼜㼇㽓㼛㼈㼂㼀㼉㼆㼪㼎㼃㼂㼖㼔㼓㼑㽃㽛㼍㼉㼔㽏㼙㼇㼓㼖㽊㼗㼓㿾㿤㾵㿽㿪㿠㿮㿧㿤㾾㿪㿶㿥㾺㾱㾲㾬㾭㾿㿚㿘㿋㿓㾷㿘㿄㿓㾸㿩㿣㿷㾰㾍㿘㿖㿞㿌㾕㾉㿙㿑㿅㿓㿏㿂㾂㾃㿏㿘㿘㿖㿟㿩㿊㿞㿉㿐㿚㿃㿗㿅㿙㿜㿜㾉㾹㾽㾯㾽㾡㾤㾤㿸㿦㾗㾒㿤㾳㾐㿠㿽㾱㾶㾰㾛㾭㾽㾼㾰㾦㾃㾿㾼㾵㿮㿰㾽㾸㿊㾝㾺㿊㿋㾚㾗㾋㾁㾏㾍㾅㾐㿟㿟㾉㾍㾐㿃㾕㾋㾟㾒㿎㾓㾗㾂㾘㿉㾂㹿㹣㹩㹧㹥㹭㸱㹣㹶㹫㹡㹠㸬㹯㹭㸯㹹㹹㹲㹿㹷㹼㸡㸨㸥㸥㸦㸴㸯㸚㸯㹂㹈㹞㹆㹁㹍㸈㹏㹟㹗㹅㹓㹏㹎㹎㸞㸀㹭㹨㸚㹍㹪㸚㸛㹉㹁㹕㹅㹂㸌㸒㹣㹦㹽㸟㹭㹰㹃㹭㸸㹀㹠㸷㹍㹺㹮㸐㸦㸰㸴㸳㸻㹠㹓㹤㹴㸗㸅㸐㹩")), o0ooo0oo0oooo0o0ooO0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0(), o0ooo0oo0oooo0o0ooO0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO(), o0ooo0oo0oooo0o0ooO0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0(), sb3.toString(), sb4.toString()).getBytes())};
    }

    public static void startFlow() {
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0oOoO0O0Oo0OoOo0o(new O0oOoOoO0O0O0O0o0O(4), new O0oOoOoO0O0O0O0o0O(3), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x042f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0400  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String categoryContent(java.lang.String r20, java.lang.String r21, boolean r22, java.util.HashMap<java.lang.String, java.lang.String> r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.Bili.categoryContent(java.lang.String, java.lang.String, boolean, java.util.HashMap):java.lang.String");
    }

    public String detailContent(List<String> list) {
        int i = 0;
        String[] strArrSplit = list.get(0).split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16350, new byte[]{-92, -91}));
        String str = strArrSplit[0];
        String str2 = strArrSplit[1];
        com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{3, -64, 3, -36, 3, -36, 3, -40, 3, -37, 3, -110, 3, -121, 3, -121, 3, -55, 3, -40, 3, -63, 3, -122, 3, -54, 3, -63, 3, -60, 3, -63, 3, -54, 3, -63, 3, -60, 3, -63, 3, -122, 3, -53, 3, -57, 3, -59, 3, -121, 3, -48, 3, -121, 3, -33, 3, -51, 3, -54, 3, -123, 3, -63, 3, -58, 3, -36, 3, -51, 3, -38, 3, -50, 3, -55, 3, -53, 3, -51, 3, -121, 3, -34, 3, -63, 3, -51, 3, -33, 3, -105, 3, -55, 3, -63, 3, -52, 3, -107}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6656, new StringBuilder(), str2), null, getHeader())).o0OoO0oO0oOoO0O0oO();
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(list.get(0));
        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo());
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo());
        oo0o0o0o0oooo0o0oo.oO0O0O0O0oOoO0O0Oo(o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0());
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O());
        oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0().o0OoO0oO0oOoO0O0oO());
        oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo((o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O().longValue() / 60) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25933), new byte[]{82, 83, -108, 76}));
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo : o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            arrayList.add(o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0() + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23126, new byte[]{-11, 21}) + str2 + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14851), new byte[]{-123, 37}) + o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO());
        }
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24405, new byte[]{-20, 53, -106, -82}), TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22616), new byte[]{17, 88}), arrayList));
        ArrayList arrayList2 = new ArrayList();
        JsonArray asJsonArray = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-111, -32, -56, -80, -28, 22, -14, 65, 121, 107, -68, -74, 94, 105, -81, 12, 87, -16, -85, -72, -43, -115, 106, -36, -75, 27, -38, -43, -19, 50, 118, -58, 59, 53, 29, -62, -114, -71, 71, 3, 35, -101, -111, -71, -56, -126, 100, 27, 50, 20, -103, 101, -52, -95, 102, 48, 51, 70, 25, -13, -116, -27, -58, 13, 99, 92, -79, -19, 88, -87, 44, 20, 22, 85, 11, 120, 5, -17, 2, -93, -127, 76, 64, -48, 32, 42, -112, 79, -56, 126, -28, 98, 114, 115, 57, 103, 28, -82, -114, 50, 71, 69, -93, -4, 81, -87, -88, -112, 84, 23, -86, 93, -43, 35, 106, -20, 53, 49, 26, -54, 13, 53, -122, -107}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21469, new StringBuilder(), str), null, getHeader())).getAsJsonObject().getAsJsonArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 546, new byte[]{95, -34, 95, -37, 95, -50, 95, -37}));
        while (i < asJsonArray.size()) {
            JsonObject asJsonObject = asJsonArray.get(i).getAsJsonObject();
            arrayList2.add(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(asJsonObject.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5802), new byte[]{-93, 108, -93, 113, -93, 108, -93, 116, -93, 125})).getAsString()) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2635), new byte[]{99, -87}) + asJsonObject.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14113), new byte[]{-112, -77, -112, -69, -112, -74})).getAsString() + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9107), new byte[]{-32, 98}) + asJsonObject.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2300, new byte[]{-23, 18, -23, 24, -23, 21})).getAsString());
            i++;
            int i2 = oOoO0O0O0o0oOoOoO0;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i2, 82, 7, 1, i2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1863039615;
                oOoO0O0O0o0oOoOoO0 = (iOOoO0O0O0o0oOoOoO0 != 1863039615 ? iOOoO0O0O0o0oOoOoO0 != 1981819058 ? oOoO0O0O0o0oOoOoO0 + 88 : ((oOoO0O0O0o0oOoOoO0 + 98) & (-2)) + 198 : oOoO0O0O0o0oOoOoO0 + 170) & (-2);
            }
        }
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22358, new byte[]{-108, -100, -77, 23}), TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7865), new byte[]{-109, 117}), arrayList2));
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19686), new byte[]{123, -117, 123, -118, 123, -119}), linkedHashMap.keySet()));
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10065), new byte[]{96, -90, 96, -90, 96, -90}), linkedHashMap.values()));
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String getDuration(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31988), new byte[0]);
        }
        if (str.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23850), new byte[]{29, -58}))) {
            StringBuilder sb = new StringBuilder();
            sb.append(str.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25281, new byte[]{21, 13}))[0]);
            return O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{61, -22, 35, -18}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10722), sb);
        }
        if (Integer.parseInt(str) < 60) {
            return str.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16143, new byte[]{65, 63}));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.parseInt(str) / 60);
        return O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{18, -70, -44, -92}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25060), sb2);
    }

    public String homeContent(boolean z) {
        int i;
        int i2;
        int i3 = 8;
        if (this.O0OoO0OoOoOo0oO0oO.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14081), new byte[]{-54, -41, -54, -49, -54, -48, -54, -48}))) {
            return com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(this.O0OoO0OoOoOo0oO0oO.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9512), new byte[]{-81, -23, -41, -78, -21, -113, -11, -98})).getAsString());
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] strArrSplit = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{-13, -66, -13, -77, -13, -70, -13, -81}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29364), this.O0OoO0OoOoOo0oO0oO).split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7190), new byte[]{-127, 0}));
        int length = strArrSplit.length;
        int i4 = 0;
        while (i4 < length) {
            String str = strArrSplit[i4];
            arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(str, str, null));
            ArrayList arrayList2 = new ArrayList();
            byte[] bArr = new byte[i3];
            // fill-array-data instruction
            bArr[0] = -82;
            bArr[1] = 34;
            bArr[2] = -112;
            bArr[3] = 57;
            bArr[4] = 87;
            bArr[5] = -2;
            bArr[6] = -83;
            bArr[7] = -21;
            String[] strArr = strArrSplit;
            arrayList2.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28663), new byte[]{91, -50, 45, -94, 22, -116, 11, 17, 5, -56}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14537), new byte[]{44, -73, 17, -86}), Arrays.asList(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1899), new byte[]{-74, -89, -92, -101}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17300), new byte[]{-126, -4, -126, -25, -126, -4, -126, -23, -126, -28, -126, -6, -126, -23, -126, -26, -126, -29})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28206), bArr), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13184), new byte[]{-4, -38, -2, 48, 127, 71, -65, -12, 95, -96})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22348), new byte[]{29, -57, 88, -45, 104, -51, 81, 91}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27764), new byte[]{119, 8, 119, 12, 119, 24, 119, 31, 119, 29, 119, 9, 119, 27})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27543), new byte[]{-57, -35, -7, -57, -1, -107, -2, -120}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11409), new byte[]{-15, 126, -15, 118})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17617), new byte[]{100, -59, 90, -33, 102, -13, -122, 10}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15771, new byte[]{96, -74, 48, 22, -104, 94, 76, 111})))));
            int i5 = length;
            arrayList2.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32556, new byte[]{-10, -72, 123, 27, -67, -59, -34, -70, 111, 25, 55, -33, 27, -76, 13, -125}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5260, new byte[]{115, 123, -128, 78}), Arrays.asList(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10233, new byte[]{-121, 13, 70, -116, -80, 37, 67, 17}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10548, new byte[]{66, -123})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5808, new byte[]{111, 55, 111, 49, 61, 7, -5, 25, 33, -28, 33, 11}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17869, new byte[]{-36, -95})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19569), new byte[]{-52, 114, -26, 16, -13, 110, 121, -66, -68, -12, -116, 100, 123, 41}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3282, new byte[]{-79, 99})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29283), new byte[]{65, 71, 32, -117, -112, 35, -56, 29, -28, 39, 32, 13, -83, 29}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20470), new byte[]{88, -117})), new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5591, new byte[]{-72, 30, -72, 30, -22, 43, 44, 52, -10, -50, -10, 33}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22284), new byte[]{-68, 71})))));
            linkedHashMap.put(str, arrayList2);
            i4++;
            int i6 = oOoO0O0O0o0oOoOoO0;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i6, 74, 7, 1, i6) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                switch ((-418762845) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -1246079797:
                        i = oOoO0O0O0o0oOoOoO0 + 172;
                        break;
                    case -1146789441:
                        i2 = oOoO0O0O0o0oOoOoO0;
                        i = i2 + 210;
                        break;
                    case -418762845:
                        i = oOoO0O0O0o0oOoOoO0 + 248;
                        break;
                    case 610145536:
                        i2 = (oOoO0O0O0o0oOoOoO0 + 130) & (-2);
                        i = i2 + 210;
                        break;
                    case 1355894606:
                        i = oOoO0O0O0o0oOoOoO0 + 58;
                        break;
                    default:
                        i = oOoO0O0O0o0oOoOoO0 + 94;
                        break;
                }
                oOoO0O0O0o0oOoOoO0 = i & (-2);
            }
            strArrSplit = strArr;
            length = i5;
            i3 = 8;
        }
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(arrayList, linkedHashMap);
    }

    public String homeVideoContent() {
        int i;
        int i2;
        if (!this.O0OoO0OoOoOo0oO0oO.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24847), new byte[]{-128, 119, -128, 113, -128, 112, -128, 121}))) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6719, new byte[]{125, -20, 125, -22});
        }
        o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo0OOo0Oo0oO0Oo0O0Oo0 = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12795), new byte[]{-8, -111, -4, 8, -2, 74, -1, 111, -1, -4, -1, -3, 127, -52, 63, -34, 31, -103, 15, -116, -121, -105, -61, -47, 97, -99, 48, -106, 24, 19, 12, 86, 6, 125, -125, 102, -63, -21, 96, -86, -80, 79, 88, 83, -84, 119, -42, 97, 107, 41, -75, -5, -38, -18, -19, 23, -10, -43, -5, 58, -3, -127, -2, -65, -1, 5, -1, -63, -1, -65, -1, -97, 127, -112, 63, -102, -97, -98, 79, -101, -89, -48, 83, -113, 41, -112, 20, -113, 10, 10, 5, 83, 2, -2, -127, 61, -64, -104, -32, 35, -16, 90, -8, 41, -4, 56, -2, 53}), null, getHeader()));
        ArrayList arrayList = new ArrayList();
        Iterator it = com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(o0o0oo0o0o0o0oooo0OOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO().o0o0o0oOoO0oOo0OoO()).iterator();
        while (it.hasNext()) {
            arrayList.add(((com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0O0o0OoOo0oO0oO0o) it.next()).O0OoO0OoOoOo0oO0oO());
            oOoO0O0O0o0oOoOoO0 = 22;
            if (((22 * 22) + 29) % 81 == 0) {
                int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 996527280;
                if (iOOoO0O0O0o0oOoOoO0 == -618477022) {
                    i = oOoO0O0O0o0oOoOoO0 + 102;
                } else if (iOOoO0O0O0o0oOoOoO0 == 418240646) {
                    i = oOoO0O0O0o0oOoOoO0 + 158;
                } else if (iOOoO0O0O0o0oOoOoO0 != 996527280) {
                    i2 = (oOoO0O0O0o0oOoOoO0 + 22) & (-2);
                    oOoO0O0O0o0oOoOoO0 = i2;
                } else {
                    i = oOoO0O0O0o0oOoOoO0 + 128;
                }
                i2 = i & (-2);
                oOoO0O0O0o0oOoOoO0 = i2;
            }
        }
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public void init(Context context, String str) throws JSONException {
        int i;
        String strOO0o0O0O0o0o0oOo0o;
        int i2;
        int i3;
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(str);
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 654274839;
        oOoO0O0O0o0oOoOoO0 = (iO0o0o0oOoO0oOo0OoO != -2095004023 ? iO0o0o0oOoO0oOo0OoO != -752088570 ? iO0o0o0oOoO0oOo0OoO != 654274839 ? oOoO0O0O0o0oOoOoO0 + 234 : oOoO0O0O0o0oOoOoO0 + 222 : ((oOoO0O0O0o0oOoOoO0 + 58) & (-2)) + 172 : ((oOoO0O0O0o0oOoOoO0 + 196) & (-2)) + 128) & (-2);
        String str2 = o0o0o0oOoO0oOo0OoO;
        switch ((-1338873086) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1338873086:
                i = oOoO0O0O0o0oOoOoO0 + 52;
                break;
            case 120482962:
                i = ((oOoO0O0O0o0oOoOoO0 + 108) & (-2)) + 120;
                break;
            case 289758558:
                i = ((oOoO0O0O0o0oOoOoO0 + 230) & (-2)) + 116;
                break;
            case 1649942516:
                i = oOoO0O0O0o0oOoOoO0 + 26;
                break;
            default:
                i = oOoO0O0O0o0oOoOoO0 + 172;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i & (-2);
        if (str2.isEmpty()) {
            byte[] bArr = {-70, 127, 93, 127, 46, -15, 23, 50, 11, -46, 5, -22, 2, -57, 1, 91, 0, -37, 0, 45, -128, 71, -64, 57, 96, 105, 48, 108, 24, 110, 12, 104, -122, 98, 67, 105, 33, -20, 16, -87, 8, 78, -124, 83, -62, 119, -31, 97, 112, -87, -72, 59, -36, 14, 110, 118, 55, 122, -101, -21, -51, -84, 102, -107, 51, 21, -103, -42, 76, -72, 38, 65, -109, 81, -55, -14, 100, -93, -78, 1, 89, 86, 44, -21, 22, 99, 11, 85, 5, -29, -126, -96};
            int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1911957916);
            oOoO0O0O0o0oOoOoO0 = (iO0o0oOoOo0oOoO0o0O != -1911957916 ? iO0o0oOoOo0oOoO0o0O != -756826907 ? oOoO0O0O0o0oOoOoO0 + 252 : oOoO0O0O0o0oOoOoO0 + 164 : oOoO0O0O0o0oOoOoO0 + 248) & (-2);
            int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26773);
            int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 410844338;
            oOoO0O0O0o0oOoOoO0 = (iO0Oo0o0O0o0o0o0O0o != -1042655358 ? iO0Oo0o0O0o0o0o0O0o != -126126930 ? iO0Oo0o0O0o0o0o0O0o != 410844338 ? oOoO0O0O0o0oOoOoO0 + 28 : oOoO0O0O0o0oOoOoO0 + 162 : ((oOoO0O0O0o0oOoOoO0 + 240) & (-2)) + 52 : ((oOoO0O0O0o0oOoOoO0 + 214) & (-2)) + 22) & (-2);
            String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0oOoOo0oOoO0o0O2, bArr);
            switch (1807051882 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                case -1997588449:
                    i2 = oOoO0O0O0o0oOoOoO0 + 208;
                    break;
                case -1609536464:
                    i2 = ((oOoO0O0O0o0oOoOoO0 + 128) & (-2)) + 204;
                    break;
                case -464081939:
                    i2 = ((oOoO0O0O0o0oOoOoO0 + 32) & (-2)) + 98;
                    break;
                case 1447550060:
                    i2 = ((oOoO0O0O0o0oOoOoO0 + 252) & (-2)) + 128;
                    break;
                case 1807051882:
                    i2 = oOoO0O0O0o0oOoOoO0 + 254;
                    break;
                default:
                    i2 = oOoO0O0O0o0oOoOoO0 + 182;
                    break;
            }
            oOoO0O0O0o0oOoOoO0 = i2 & (-2);
            JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(strOO0o0O0O0o0o0oOo0o2, null, null));
            byte[] bArr2 = {-112, -7, -112, -4, -112, -23, -112, -4};
            int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32250;
            int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2108143462;
            oOoO0O0O0o0oOoOoO0 = (iO0Oo0o0O0o0o0o0O0o2 != -111574671 ? iO0Oo0o0O0o0o0o0O0o2 != 890890853 ? iO0Oo0o0O0o0o0o0O0o2 != 2108143462 ? oOoO0O0O0o0oOoOoO0 + 190 : oOoO0O0O0o0oOoOoO0 + 102 : ((oOoO0O0O0o0oOoOoO0 + 34) & (-2)) + 192 : ((oOoO0O0O0o0oOoOoO0 + 30) & (-2)) + 178) & (-2);
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0O0oO0O0oO0O0o0Oo, bArr2);
            switch ((-557965291) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                case -2075644977:
                    i3 = ((oOoO0O0O0o0oOoOoO0 + 26) & (-2)) + 216;
                    break;
                case -557965291:
                    i3 = oOoO0O0O0o0oOoOoO0 + 2;
                    break;
                case 332509112:
                    i3 = oOoO0O0O0o0oOoOoO0 + 240;
                    break;
                case 1031580269:
                    i3 = oOoO0O0O0o0oOoOoO0 + 12;
                    break;
                default:
                    i3 = oOoO0O0O0o0oOoOoO0 + 162;
                    break;
            }
            oOoO0O0O0o0oOoOoO0 = i3 & (-2);
            JSONObject jSONObject2 = jSONObject.getJSONObject(strOO0o0o0O0O0oOoOo0o);
            byte[] bArr3 = {73, -26, 73, -37, 73, -73};
            int iO0Oo0o0O0o0o0o0O0o3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19085;
            int iO0o0oOoOo0oOoO0o0O3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1307934464);
            oOoO0O0O0o0oOoOoO0 = (iO0o0oOoOo0oOoO0o0O3 != -1307934464 ? iO0o0oOoOo0oOoO0o0O3 != -356546243 ? oOoO0O0O0o0oOoOoO0 + 84 : ((oOoO0O0O0o0oOoOoO0 + 202) & (-2)) + 208 : oOoO0O0O0o0oOoOoO0 + 10) & (-2);
            String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0Oo0o0O0o0o0o0O0o3, bArr3);
            int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 655964474;
            oOoO0O0O0o0oOoOoO0 = (iO0O0oO0O0oO0O0o0Oo2 != -2100748253 ? iO0O0oO0O0oO0O0o0Oo2 != -435637492 ? iO0O0oO0O0oO0O0o0Oo2 != 655964474 ? oOoO0O0O0o0oOoOoO0 + 204 : oOoO0O0O0o0oOoOoO0 + 168 : oOoO0O0O0o0oOoOoO0 + 24 : oOoO0O0O0o0oOoOoO0 + 82) & (-2);
            String strOptString = jSONObject2.optString(strOO0o0o0O0O0oOoOo0o2);
            String strOptString2 = jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6064), new byte[]{-66, -105, -33, 37, 111, -119}));
            if (!TextUtils.isEmpty(strOptString)) {
                StringBuilder sb = new StringBuilder();
                sb.append(o0o0o0oOoO0oOo0OoO);
                o0o0o0oOoO0oOo0OoO = O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-84, -13, -42, 61, -21, 82, 117, -5, 58, -83, 29, 87, 14, -113}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13104), sb, strOptString);
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                if (!TextUtils.isEmpty(o0o0o0oOoO0oOo0OoO)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(o0o0o0oOoO0oOo0OoO);
                    o0o0o0oOoO0oOo0OoO = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{107, -121, 107, -100}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15449), sb2);
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(o0o0o0oOoO0oOo0OoO);
                o0o0o0oOoO0oOo0OoO = O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{111, -124, 55, -122, 27, -113, -115, -107, -58, -102, -29, 75, 113, -126}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18217, sb3, strOptString2);
            }
        }
        if (o0o0oO0o0O0O0OoOo0 == null || oO0o0O0O0o0o0oOo0o.isEmpty()) {
            com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23958), new byte[]{-118, -107, -118, -120, -118, -117, -118, -114, -118, -118, -118, -62, -118, -44, -118, -43, -118, -108, -118, -124, -118, -98, -118, -40, -118, -109, -118, -103, -118, -97, -118, -101, -118, -113, -118, -123, -118, -125, -118, -121, -118, -57, -118, -117, -118, -124, -118, -121, -118, -54, -118, -100, -118, -56, -118, -111, -118, -124, -118, -126, -118, -50, -118, -117, -118, -77, -118, -88, -118, -70, -118, -84, -118, -65, -118, -71, -118, -72, -118, -65, -118, -6, -118, -70, -118, -74, -118, -96}), null, getHeader())).o0OoO0oO0oOoO0O0oO();
            oO0o0O0O0o0o0oOo0o = o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o();
            o0o0oO0o0O0O0OoOo0 = o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o();
        }
        if (this.O0OoO0OoOoOo0oO0oO.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27285, new byte[]{67, -16, 67, -3, 67, -2, 67, -5, 67, -2, 67, -13}))) {
            strOO0o0O0O0o0o0oOo0o = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-116, -121, -116, -118, -116, -119, -116, -116, -116, -119, -116, -124}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13661, this.O0OoO0OoOoOo0oO0oO);
            int i4 = oOoO0O0O0o0oOoOoO0;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i4, 70, 7, 1, i4) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                int iO0Oo0o0O0o0o0o0O0o4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-527451196);
                oOoO0O0O0o0oOoOoO0 = (iO0Oo0o0O0o0o0o0O0o4 != -1232517350 ? iO0Oo0o0O0o0o0o0O0o4 != -527451196 ? oOoO0O0O0o0oOoOoO0 + 216 : oOoO0O0O0o0oOoOoO0 + 240 : oOoO0O0O0o0oOoOoO0 + 194) & (-2);
            }
        } else {
            strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9600, new byte[0]);
        }
        O0O0o0OoOo0oO0oO0o = strOO0o0O0O0o0o0oOo0o;
        if (TextUtils.isEmpty(strOO0o0O0O0o0o0oOo0o)) {
            O0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0O0O0OoO0oOo0(oOo0Oo0oO0Oo0O0Oo0());
        }
    }

    public String playerContent(String str, String str2, List<String> list) {
        String[] strArrSplit = str2.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10679), new byte[]{-94, 37, -94, 82}));
        String str3 = strArrSplit[0];
        String str4 = strArrSplit[1];
        AwInit.execute(new com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.O0o0oOoOo0oOoO0o0O(this, str3));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-82, -90, -82, -69, -82, -72, -82, -67, -82, -71, -82, -15, -82, -25, -82, -26, -82, -89, -82, -73, -82, -83, -82, -21, -82, -96, -82, -86, -82, -84, -82, -88, -82, -68, -82, -74, -82, -80, -82, -76, -82, -12, -82, -72, -82, -73, -82, -76, -82, -7, -82, -81, -82, -5, -82, -91, -82, -66, -82, -78, -82, -87, -82, -76, -82, -100, -82, -64, -82, -100, -82, -127, -82, -117, -82, -110, -82, -99, -82, -101, -82, -118, -82, -40, -82, -123, -82, -109, -82, -117, -82, -121, -82, -35}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7464), sb, str3);
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-117, -12, -117, -79, -117, -69, -117, -74, -117, -17}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-12335), sb, str4);
        com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o.O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO = o0o0oO0o0O0O0OoOo0.oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{122, -27, 122, -77, 122, -81, 122, -3, 122, -10, 122, -12, 122, -14, 122, -30, 122, -83, 122, -92, 122, -65, 122, -87, 122, -93, 122, -13, 122, -7, 122, -4, 122, -25, 122, -22, 122, -9, 122, -74, 122, -72, 122, -93, 122, -89, 122, -65, 122, -26, 122, -21}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18335, sb), null, getHeader())).o0OoO0oO0oOoO0O0oO();
        for (int i = 0; i < o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0().size(); i++) {
            arrayList2.add(String.valueOf(((Integer) o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0().get(i)).intValue()));
            arrayList.add((String) o0OoO0OoOoOo0oO0oOO0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO().get(i));
        }
        ArrayList arrayList3 = new ArrayList();
        String strConcat = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19526, new byte[]{-61, 101, -61, 120, -61, 123, -61, 126, -61, 122, -61, 50, -61, 36, -61, 37, -61, 100, -61, 116, -61, 110, -61, 40, -61, 99, -61, 105, -61, 111, -61, 107, -61, 127, -61, 117, -61, 115, -61, 119, -61, 55, -61, 123, -61, 116, -61, 119, -61, 58, -61, 108, -61, 56, -61, 96, -61, 32, -61, 63, -61, 119, -61, 127, -61, 2, -61, 64, -61, 70, -61, 93, -61, 93, -61, 6, -61, 88, -61, 69, -61, 26, -61, 75, -61, 78, -61, 66, -61, 28}).concat(str4);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList3.add((String) arrayList.get(i2));
            StringBuilder sb2 = new StringBuilder();
            O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-8, -99, -8, -97, -8, -126, -8, -107, -8, -108, -8, -41, -8, -62, -8, -62, -8, -119, -8, -126, -8, -48, -8, -113, -8, -124, -8, -127, -8, -124, -8, -53, -8, -116, -8, -101, -8, -124, -8, -119, -8, -48}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21978, sb2, str3);
            O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{-105, -92, 75, -94, -91, -119, -46, -108, -23, 69}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27577), sb2, str4);
            sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15355), new byte[]{40, 55, 40, 96, 40, 127, 40, 44}));
            sb2.append((String) arrayList2.get(i2));
            sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13610, new byte[]{120, -6, 120, -88, 120, -91, 120, -84, 120, -71, 120, -31, 120, -79, 120, -84, 120, -72}));
            arrayList3.add(sb2.toString());
        }
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.O0OoO0o0o0oOo0oO0O(arrayList3);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0();
        ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11921, new byte[]{-29, 17, -117, 112}));
        ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0(strConcat);
        o0oOoOoO0O0O0O0o0O.O0OoO0OoOoOo0oO0oO(Arrays.asList(ooo0oo0oo0oo0o0oo0));
        o0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O();
        o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(getHeader());
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        return categoryContent(str, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16055), new byte[]{-77, 97}), true, new HashMap<>());
    }
}
