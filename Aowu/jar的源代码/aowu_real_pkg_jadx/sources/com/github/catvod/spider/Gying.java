package com.github.catvod.spider;

import android.os.SystemClock;
import android.text.TextUtils;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoO0O0o0OoO0O0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.OoO0O0Oo0o0OoOoO0O;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.o0OoOo0O0o0OoOoOoO;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.google.gson.Gson;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Gying extends Cloud {
    public static int o0OoO0o0Oo0o0o0OoO = 726062148;
    public static final JSONObject o0o0oO0o0O0O0OoOo0;
    public static String oO0O0O0O0oOoO0O0Oo;
    public static String oO0o0O0O0o0o0oOo0o;
    public static final JSONArray oOoO0O0O0o0oOoOoO0;
    public final LinkedHashMap O0O0o0OoOo0oO0oO0o;
    public final String O0oOoOoO0O0O0O0o0O;
    public final String o0o0o0oOoO0oOo0OoO;

    static {
        JSONObject jSONObjectO0OoOoOo0O0OoOoOo0 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18705), new byte[]{-108, 22, -108, 41, -108, 58, -108, 60, -108, 50}));
        o0o0oO0o0O0O0OoOo0 = jSONObjectO0OoOoOo0O0OoOoOo0;
        oOoO0O0O0o0oOoOoO0 = jSONObjectO0OoOoOo0O0OoOoOo0.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13312, new byte[]{55, -56, 55, -45, 55, -51, 55, -35, 55, -52}));
        oO0O0O0O0oOoO0O0Oo = o0o0oO0o0O0O0OoOo0().O0OoO0OoOoOo0oO0oO();
    }

    public Gying() {
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2141), new byte[]{77, -10, 77, -13, 77, -6});
        JSONObject jSONObject = o0o0oO0o0O0O0OoOo0;
        this.O0oOoOoO0O0O0O0o0O = jSONObject.optString(strO0o0oO0o0O0O0OoOo0);
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23552), new byte[]{66, -25, 66, -20, 66, -32});
        this.o0o0o0oOoO0oOo0OoO = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22237, new byte[]{19, 107, -119, -17, -60, -81, -30, 21, 113, 85, -72, -22, -36, 63}));
        this.O0O0o0OoOo0oO0oO0o = new LinkedHashMap();
    }

    public static String O0O0o0OoOo0oO0oO0o(String str) {
        if (TextUtils.isEmpty(oO0O0O0O0oOoO0O0Oo)) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1873), new byte[0]);
        }
        String strOo0Oo0o0oOoO0O0o0o = O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(str, null, O0oOoOoO0O0O0O0o0O());
        if (!strOo0Oo0o0oOoO0O0o0o.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12023, new byte[]{-126, -65, -120, 94, 67, -70, 82, -9}))) {
            return strOo0Oo0o0oOoO0O0o0o;
        }
        String strO0o0oOoOo0oOoO0o0O = O0o0oOoOo0oOoO0o0O(oO0O0O0O0oOoO0O0Oo);
        if (!TextUtils.isEmpty(strO0o0oOoOo0oOoO0o0O)) {
            oO0O0O0O0oOoO0O0Oo = strO0o0oOoOo0oOoO0o0O;
            com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0ooO0o0oO0o0O0O0OoOo0 = o0o0oO0o0O0O0OoOo0();
            o0ooo0oo0oooo0o0ooO0o0oO0o0O0O0OoOo0.oO0o0O0O0o0o0oOo0o(strO0o0oOoOo0oOoO0o0O);
            AwInit.execute(new O0oOoOoO0O0O0O0o0O(6, o0ooo0oo0oooo0o0ooO0o0oO0o0O0O0OoOo0));
        }
        return O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(str, null, O0oOoOoO0O0O0O0o0O());
    }

    public static LinkedHashMap O0OoO0OoOoOo0oO0oO(String str) {
        int i;
        String str2 = oO0o0O0O0o0o0oOo0o;
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 827731137;
        o0OoO0o0Oo0o0o0OoO = (iO0O0oO0O0oO0O0o0Oo != -990343294 ? iO0O0oO0O0oO0O0o0Oo != 827731137 ? iO0O0oO0O0oO0O0o0Oo != 1044172632 ? o0OoO0o0Oo0o0o0OoO + 212 : ((o0OoO0o0Oo0o0o0OoO + 108) & (-2)) + 94 : o0OoO0o0Oo0o0o0OoO + 36 : o0OoO0o0Oo0o0o0OoO + 8) & (-2);
        LinkedHashMap linkedHashMapOOo0oO0oOo0Oo0o0oO = oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(str2);
        switch ((-2122942090) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -2122942090:
                i = o0OoO0o0Oo0o0o0OoO + 22;
                break;
            case -276968135:
                i = o0OoO0o0Oo0o0o0OoO + 140;
                break;
            case 609253539:
                i = o0OoO0o0Oo0o0o0OoO + 54;
                break;
            case 1151918121:
                i = ((o0OoO0o0Oo0o0o0OoO + 160) & (-2)) + 60;
                break;
            case 1936264005:
                i = o0OoO0o0Oo0o0o0OoO + 238;
                break;
            default:
                i = o0OoO0o0Oo0o0o0OoO + 24;
                break;
        }
        o0OoO0o0Oo0o0o0OoO = i & (-2);
        if (!TextUtils.isEmpty(str)) {
            byte[] bArr = {103, -81, 103, -93, 103, -93, 103, -89, 103, -91, 103, -87};
            o0OoO0o0Oo0o0o0OoO = ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1920612988) != -1868799058 ? o0OoO0o0Oo0o0o0OoO + 178 : ((o0OoO0o0Oo0o0o0OoO + 56) & (-2)) + 94) & (-2);
            linkedHashMapOOo0oO0oOo0Oo0o0oO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27785, bArr), str);
        }
        return linkedHashMapOOo0oO0oOo0Oo0o0oO;
    }

    public static String O0o0oOoOo0oOoO0o0O(String str) {
        String strString;
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28099, new byte[0]);
        try {
            Response responseO0OoO0oO0oO0o0o0o0 = O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(oO0o0O0O0o0o0oOo0o, O0OoO0OoOoOo0oO0oO(str));
            try {
                String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0o0O0O0oOoOo0o(str, responseO0OoO0oO0oO0o0o0o0.headers(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13217, new byte[]{114, 102, 114, 113, 114, 99, 114, 59, 114, 114, 114, 127, 114, 124, 114, 121, 114, 116, 114, 121})));
                if (responseO0OoO0oO0oO0o0o0o0.body() == null) {
                    strString = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19461, new byte[0]);
                } else {
                    strString = responseO0OoO0oO0oO0o0o0o0.body().string();
                }
                if (!strString.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31757), new byte[]{-62, -82, -56, 78, 3, -87, 18, -27}))) {
                    responseO0OoO0oO0oO0o0o0o0.close();
                    return strOO0o0o0O0O0oOoOo0o;
                }
                Matcher matcher = Pattern.compile(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16282), new byte[]{-100, -79, -50, 10, 103, 95, 51, -4, -103, -93, 76, -111, 38, 47, 19, 23, -119, -20, 68, -95, 34, 16, -111, 112, 72, -15, 36, 45, 18, 74, 9, 127, -124, -20, 66, 42, -95, 69, -48, -12, -24, 1, -12, 64, 122, 78, 61, 122, 30, -82, -113, 127, 71, -3, 35, -93, 17, -62, 8, -81, 4, 88, 2, 26, 1, 67, 0, -89, -128, 28, 64, 125, 32, 51, -112, 47, -56, 89, -28, 41, 114, 40, -71, 91, 92, -94, 46, 103, 23, 125})).matcher(strString);
                if (matcher.find()) {
                    strO0o0oO0o0O0O0OoOo0 = matcher.group(1);
                }
                responseO0OoO0oO0oO0o0o0o0.close();
                StringBuilder sb = new StringBuilder();
                sb.append(oO0o0O0O0o0o0oOo0o);
                String strOo0O0o0oO0o0oOoOo0 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-54, -99, -54, -64, -54, -41, -54, -63, -54, -99, -54, -62, -54, -35, -54, -59}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20402), sb);
                LinkedHashMap linkedHashMapO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO(strOO0o0o0O0O0oOoOo0o);
                linkedHashMapO0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11781, new byte[]{39, -14, 39, -90, 39, -8, 39, -26, 39, -7, 39, -94, 39, -27, 39, -23}), strO0o0oO0o0O0O0OoOo0);
                JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(strOo0O0o0oO0o0oOoOo0, null, linkedHashMapO0OoO0OoOoOo0oO0oO));
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String noces = getNoces(jSONObject);
                if (TextUtils.isEmpty(noces)) {
                    return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28736), new byte[0]);
                }
                long jMax = Math.max(0L, 1000 - (SystemClock.elapsedRealtime() - jElapsedRealtime));
                if (jMax > 0) {
                    SystemClock.sleep(jMax);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23797), new byte[]{73, -25}), noces);
                linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7452, new byte[]{38, -100, 38, -112}), strO0o0oO0o0O0O0OoOo0);
                String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0o0O0O0oOoOo0o(strOO0o0o0O0O0oOoOo0o, (List) O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(strOo0O0o0oO0o0oOoOo0, linkedHashMapO0OoO0OoOoOo0oO0oO, linkedHashMap).O0o0oOoOo0oOoO0o0O.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10604, new byte[]{29, -39, 14, -80, 7, 30, 3, -104, -127, -71, -64, -126, 96, 25, 48, 80, -104, 116, -52, 107})));
                if (!TextUtils.isEmpty(strOO0o0o0O0O0oOoOo0o2)) {
                    return strOO0o0o0O0O0oOoOo0o2;
                }
                return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2844, new byte[0]);
            } finally {
            }
        } catch (Exception unused) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13853, new byte[0]);
        }
    }

    public static LinkedHashMap O0oOoOoO0O0O0O0o0O() {
        int i;
        int i2;
        int i3;
        int i4;
        switch (280519953 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1687487469:
                i = o0OoO0o0Oo0o0o0OoO + 46;
                break;
            case -1055357030:
                i = o0OoO0o0Oo0o0o0OoO + 168;
                break;
            case 280519953:
                i = o0OoO0o0Oo0o0o0OoO + 200;
                break;
            case 314721433:
                i = o0OoO0o0Oo0o0o0OoO + 190;
                break;
            default:
                i = o0OoO0o0Oo0o0o0OoO + 104;
                break;
        }
        o0OoO0o0Oo0o0o0OoO = i & (-2);
        String str = oO0o0O0O0o0o0oOo0o;
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 726630369;
        o0OoO0o0Oo0o0o0OoO = (iO0Oo0o0O0o0o0o0O0o != -1877845024 ? iO0Oo0o0O0o0o0o0O0o != 726630369 ? iO0Oo0o0O0o0o0o0O0o != 2091029096 ? o0OoO0o0Oo0o0o0OoO + 216 : ((o0OoO0o0Oo0o0o0OoO + 74) & (-2)) + 42 : o0OoO0o0Oo0o0o0OoO + 74 : ((o0OoO0o0Oo0o0o0OoO + 18) & (-2)) + 58) & (-2);
        LinkedHashMap linkedHashMapOOo0oO0oOo0Oo0o0oO = oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(str);
        String str2 = oO0O0O0O0oOoO0O0Oo;
        switch ((-1655396469) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1655396469:
                i2 = o0OoO0o0Oo0o0o0OoO + 248;
                break;
            case -1063700923:
                i2 = ((o0OoO0o0Oo0o0o0OoO + 54) & (-2)) + 152;
                break;
            case -857054014:
                i2 = o0OoO0o0Oo0o0o0OoO + 150;
                break;
            case -536760285:
                i2 = ((o0OoO0o0Oo0o0o0OoO + 26) & (-2)) + 108;
                break;
            case 1920460601:
                i2 = ((o0OoO0o0Oo0o0o0OoO + 42) & (-2)) + 100;
                break;
            default:
                i2 = o0OoO0o0Oo0o0o0OoO + 34;
                break;
        }
        o0OoO0o0Oo0o0o0OoO = i2 & (-2);
        if (!TextUtils.isEmpty(str2)) {
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16925), new byte[]{-99, 103, -99, 107, -99, 107, -99, 111, -99, 109, -99, 97});
            String str3 = oO0O0O0O0oOoO0O0Oo;
            switch ((-1307358956) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                case -1307358956:
                    i3 = o0OoO0o0Oo0o0o0OoO + 252;
                    i4 = i3 & (-2);
                    break;
                case -309555703:
                    i4 = (((o0OoO0o0Oo0o0o0OoO + 52) & (-2)) + 12) & (-2);
                    break;
                case 645182060:
                    i3 = ((o0OoO0o0Oo0o0o0OoO + 66) & (-2)) + 20;
                    i4 = i3 & (-2);
                    break;
                case 1234647988:
                    i3 = o0OoO0o0Oo0o0o0OoO + 250;
                    i4 = i3 & (-2);
                    break;
                default:
                    i3 = o0OoO0o0Oo0o0o0OoO + 194;
                    i4 = i3 & (-2);
                    break;
            }
            o0OoO0o0Oo0o0o0OoO = i4;
            linkedHashMapOOo0oO0oOo0Oo0o0oO.put(strOO0o0o0O0O0oOoOo0o, str3);
        }
        return linkedHashMapOOo0oO0oOo0Oo0o0oO;
    }

    public static void checkAndLoginSync() {
        o0OoOo0O0o0OoOoOoO o0oooo0o0o0ooooooo = new o0OoOo0O0o0OoOoOoO(0);
        o0oooo0o0o0ooooooo.oOo0Oo0oO0Oo0O0Oo0 = false;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0oOoO0O0Oo0OoOo0o(o0oooo0o0o0ooooooo, new com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O(5), false);
    }

    public static String getNoces(JSONObject jSONObject) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        BigInteger bigIntegerModPow = new BigInteger(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12815), new byte[]{-55, -114})), 16).modPow(BigInteger.ONE.shiftLeft(jSONObject.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14286), new byte[]{76, -112}))), new BigInteger(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10929, new byte[]{75, 121})), 16));
        SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4804, new byte[]{-103, 113, -103, 91, -103, 81, -103, 93, -103, 90, -103, 82, -103, 90, -103, 82, -103, 95, -103, 27, -103, 65, -103, 25, 18, -97, -30, -88, -62, -80, -5, 45, 102, 46, 25, 52, -4, -42, -103, 27, -103, 6}) + (System.currentTimeMillis() - jCurrentTimeMillis) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30962, new byte[]{-123, -65, -123, -14, -123, -20}));
        return bigIntegerModPow.toString(16);
    }

    public static void o0o0o0oOoO0oOo0OoO() {
        String str = oO0o0O0O0o0o0oOo0o;
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 202979577;
        o0OoO0o0Oo0o0o0OoO = (iOOoO0O0O0o0oOoOoO0 != 202979577 ? iOOoO0O0O0o0oOoOoO0 != 1765124212 ? o0OoO0o0Oo0o0o0OoO + 56 : ((o0OoO0o0Oo0o0o0OoO + 22) & (-2)) + 32 : o0OoO0o0Oo0o0o0OoO + 176) & (-2);
        if (!TextUtils.isEmpty(str)) {
            oO0o0O0O0o0o0oOo0o = oO0O0O0O0oOoO0O0Oo.O0OoOoO0OoO0o0O0Oo(oO0o0O0O0o0o0oOo0o);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        while (true) {
            JSONArray jSONArray2 = oOoO0O0O0o0oOoOoO0;
            if (i >= jSONArray2.length()) {
                try {
                    break;
                } catch (Throwable th) {
                    int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-634503292);
                    o0OoO0o0Oo0o0o0OoO = (iO0o0oOoOo0oOoO0o0O != -634503292 ? iO0o0oOoOo0oOoO0o0O != -577028607 ? o0OoO0o0Oo0o0o0OoO + 54 : ((o0OoO0o0Oo0o0o0OoO + 24) & (-2)) + 92 : o0OoO0o0Oo0o0o0OoO + 172) & (-2);
                    SpiderDebug.log(th);
                    return;
                }
            }
            jSONArray.put(oO0O0O0O0oOoO0O0Oo.O0OoOoO0OoO0o0O0Oo(jSONArray2.optString(i)));
            i++;
        }
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 637384799;
        if (iO0Oo0o0O0o0o0o0O0o == -1219027787 || iO0Oo0o0O0o0o0o0O0o != 637384799) {
            o0OoO0o0Oo0o0o0OoO = (o0OoO0o0Oo0o0o0OoO + 16) & (-2);
        } else {
            o0OoO0o0Oo0o0o0OoO = (o0OoO0o0Oo0o0o0OoO + 86) & (-2);
        }
        oO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(jSONArray));
    }

    public static com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO o0o0oO0o0O0O0OoOo0() {
        int i;
        switch ((-1946720653) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1946720653:
                i = o0OoO0o0Oo0o0o0OoO + 118;
                break;
            case -1212183816:
                i = o0OoO0o0Oo0o0o0OoO + 14;
                break;
            case 801750830:
                i = ((o0OoO0o0Oo0o0o0OoO + 230) & (-2)) + 82;
                break;
            case 1262480503:
                i = ((o0OoO0o0Oo0o0o0OoO + 150) & (-2)) + 26;
                break;
            case 1507419522:
                i = ((o0OoO0o0Oo0o0o0OoO + 218) & (-2)) + 226;
                break;
            default:
                i = o0OoO0o0Oo0o0o0OoO + 62;
                break;
        }
        o0OoO0o0Oo0o0o0OoO = i & (-2);
        try {
            String strO0o0o0O0O0OoO0oOo0 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0O0O0OoO0oOo0(com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O());
            if (!TextUtils.isEmpty(strO0o0o0O0O0OoO0oOo0)) {
                return (com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO) new Gson().fromJson(strO0o0o0O0O0OoO0oOo0, com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO();
    }

    public static String oO0o0O0O0o0o0oOo0o(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22668, new byte[0]);
        }
        List list = (List) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(str, List.class);
        if (list == null) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29816, new byte[0]);
        }
        return TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25208), new byte[]{113, 79}), list);
    }

    public String action(String str) {
        com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.oO0OoOoO0o0Oo0Oo0o(oOoO0O0O0o0oOoOoO0, oO0o0O0O0o0o0oOo0o, new Oo0OoO0O0o0OoO0O0o());
        return null;
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
        String strConcat;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String strGroup;
        int i6;
        boolean zContains = str.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8458, new byte[]{44, -78, 44, -69, 44, -72, 44, -80, 44, -79, 44, -90, 44, -117}));
        LinkedHashMap linkedHashMap = this.O0O0o0OoOo0oO0oO0o;
        int i7 = 0;
        if (zContains) {
            if (!str2.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22107, new byte[]{-7, 90}))) {
                return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23788, new byte[]{-121, -3, -121, -6});
            }
            String[] strArrSplit = str.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12854), new byte[]{-91, -35, -91, -27, -91, -17, -91, -19, -91, -30, -91, -30, -91, -10, -91, -38}));
            return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o((List) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o((Map) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(linkedHashMap, strArrSplit[1], new LinkedHashMap()), strArrSplit[0], new ArrayList()));
        }
        int i8 = 6;
        int i9 = 10;
        if (!str.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23411), new byte[]{69, -8}))) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String value = entry.getValue();
                if (!TextUtils.isEmpty(value)) {
                    map2.put(entry.getKey(), value);
                }
                int i10 = o0OoO0o0Oo0o0o0OoO;
                if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i10, 22, 7, 1, i10) == 0) {
                    int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-445134205);
                    o0OoO0o0Oo0o0o0OoO = (iO0o0o0oOoO0oOo0OoO != -1305591668 ? iO0o0o0oOoO0oOo0OoO != -445134205 ? iO0o0o0oOoO0oOo0OoO != 85423775 ? o0OoO0o0Oo0o0o0OoO + 158 : o0OoO0o0Oo0o0o0OoO + 156 : o0OoO0o0Oo0o0o0OoO + 152 : ((o0OoO0o0Oo0o0o0OoO + 228) & (-2)) + 214) & (-2);
                }
            }
            if (!str2.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26496), new byte[]{-42, -36}))) {
                map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22823), new byte[]{-14, 120, -14, 105, -14, 111, -14, 109}), str2);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(oO0o0O0O0o0o0oOo0o);
            sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8810), new byte[]{13, -47, 13, -115, 13, -103, 13, -114, 13, -43}));
            sb.append(str);
            if (map2.isEmpty()) {
                strConcat = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18756), new byte[0]);
                int i11 = o0OoO0o0Oo0o0o0OoO;
                if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i11, 70, 7, 1, i11) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                    switch ((-496735016) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                        case -1236356236:
                            i2 = (o0OoO0o0Oo0o0o0OoO + 158) & (-2);
                            i3 = i2 + 98;
                            break;
                        case -496735016:
                            i3 = o0OoO0o0Oo0o0o0OoO + 40;
                            break;
                        case -88787809:
                            i3 = ((o0OoO0o0Oo0o0o0OoO + 132) & (-2)) + 106;
                            break;
                        case 887914851:
                            i3 = ((o0OoO0o0Oo0o0o0OoO + 170) & (-2)) + 60;
                            break;
                        case 2098478599:
                            i3 = o0OoO0o0Oo0o0o0OoO + 2;
                            break;
                        default:
                            i2 = o0OoO0o0Oo0o0o0OoO;
                            i3 = i2 + 98;
                            break;
                    }
                    o0OoO0o0Oo0o0o0OoO = i3 & (-2);
                }
            } else {
                strConcat = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11919, new byte[]{-3, 99}).concat(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0O0Oo0O0O0o(map2));
            }
            sb.append(strConcat);
            String strO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(sb.toString());
            if (TextUtils.isEmpty(strO0O0o0OoOo0oO0oO0o)) {
                if (str2.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21486), new byte[]{110, -25}))) {
                    return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO(oO0o0O0O0o0o0oOo0o));
                }
            }
            JSONObject jSONObject = new JSONObject(strO0O0o0OoOo0oO0oO0o).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32039, new byte[]{42, 40, 42, 47, 42, 45, 42, 40, 42, 50, 42, 53}));
            JSONArray jSONArray = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11786, new byte[]{120, 106}));
            JSONArray jSONArray2 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14864, new byte[]{25, -34}));
            JSONArray jSONArray3 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16554, new byte[]{111, 71}));
            JSONArray jSONArray4 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2282, new byte[]{-59, 3}));
            ArrayList arrayList = new ArrayList();
            int i12 = 0;
            while (i12 < jSONArray.length()) {
                StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str);
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24938), new byte[]{67, -49}));
                sbOO0oO0oOo0oO0oO0Oo.append(jSONArray2.optString(i12));
                String string = sbOO0oO0oOo0oO0oO0Oo.toString();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.O0oOoOoO0O0O0O0o0O);
                byte[] bArr = new byte[i9];
                // fill-array-data instruction
                bArr[0] = -69;
                bArr[1] = 67;
                bArr[2] = -69;
                bArr[3] = 5;
                bArr[4] = -69;
                bArr[5] = 1;
                bArr[6] = -69;
                bArr[7] = 11;
                bArr[8] = -69;
                bArr[9] = 67;
                sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9918), bArr));
                sb2.append(string);
                sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16556), new byte[]{-15, -103}));
                byte[] bArr2 = new byte[i8];
                // fill-array-data instruction
                bArr2[0] = -119;
                bArr2[1] = -5;
                bArr2[2] = -119;
                bArr2[3] = -15;
                bArr2[4] = -119;
                bArr2[5] = -2;
                sb2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16539), bArr2));
                byte[] bArr3 = new byte[i9];
                // fill-array-data instruction
                bArr3[0] = -52;
                bArr3[1] = -68;
                bArr3[2] = 102;
                bArr3[3] = 40;
                bArr3[4] = 51;
                bArr3[5] = 82;
                bArr3[6] = 25;
                bArr3[7] = -5;
                bArr3[8] = 12;
                bArr3[9] = -81;
                String strOO0o0o0O0O0oOoOo0o = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(bArr3, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27037, sb2);
                String strOptString = jSONArray3.optString(i12);
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = jSONArray4.optString(i12);
                }
                byte[] bArr4 = new byte[i9];
                // fill-array-data instruction
                bArr4[0] = -1;
                bArr4[1] = -76;
                bArr4[2] = -1;
                bArr4[3] = -97;
                bArr4[4] = -1;
                bArr4[5] = -126;
                bArr4[6] = -1;
                bArr4[7] = -113;
                bArr4[8] = -1;
                bArr4[9] = -76;
                com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(bArr4, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25791), O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(string), str), jSONArray.optString(i12), strOO0o0o0O0O0oOoOo0o, strOptString);
                oo0o0o0o0oooo0o0oo.O0oOo0OoOo0o0o0o0o();
                arrayList.add(oo0o0o0o0oooo0o0oo);
                i12++;
                int i13 = o0OoO0o0Oo0o0o0OoO;
                if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i13, 56, 7, 1, i13) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                    switch (454409828 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                        case -1684548300:
                        case -917771022:
                            i = o0OoO0o0Oo0o0o0OoO + 130;
                            break;
                        case -712563255:
                            i = o0OoO0o0Oo0o0o0OoO + 200;
                            break;
                        case -258437050:
                            i = ((o0OoO0o0Oo0o0o0OoO + 76) & (-2)) + 4;
                            break;
                        case 454409828:
                            i = o0OoO0o0Oo0o0o0OoO + 84;
                            break;
                        default:
                            i = o0OoO0o0Oo0o0o0OoO + 126;
                            break;
                    }
                    o0OoO0o0Oo0o0o0OoO = i & (-2);
                }
                i8 = 6;
                i9 = 10;
            }
            return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
        }
        if (!str2.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22205, new byte[]{47, -14}))) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17821), new byte[]{-92, -59, -46, 34});
        }
        String[] strArrSplit2 = str.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13478, new byte[]{97, 12, 97, 39, 97, 58, 97, 55, 97, 12}));
        JSONObject jSONObject2 = new JSONObject(O0O0o0OoOo0oO0oO0o(oO0o0O0O0o0o0oOo0o + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25194), new byte[]{77, 81, 77, 13, 77, 25, 77, 14, 77, 85, 77, 31, 77, 23, 77, 14, 77, 24, 77, 2, 77, 6, 77, 25, 77, 93}) + strArrSplit2[0])).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17648, new byte[]{55, 121, 27, -27, -115, -84, 70, -115, 35, 25, -111, -53, 72, -88}));
        JSONArray jSONArray5 = jSONObject2.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24056), new byte[]{-61, -26, -31, -69, 112, -120}));
        JSONArray jSONArray6 = jSONObject2.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23765), new byte[]{19, -127}));
        JSONArray jSONArray7 = jSONObject2.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32124), new byte[]{118, 60, 118, 50, 118, 61, 118, 52}));
        JSONArray jSONArray8 = jSONObject2.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21581), new byte[]{-4, 51, 126, 74, 63, 124, -97, -19}));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap.put(strArrSplit2[1], linkedHashMap2);
        int i14 = 0;
        while (i14 < jSONArray5.length()) {
            String strOptString2 = jSONArray5.optString(i14);
            String strOptString3 = jSONArray6.optString(i14);
            String[] strArr = oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
            if (TextUtils.isEmpty(strOptString3)) {
                strGroup = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15301), new byte[i7]);
            } else {
                Matcher matcher = oO0O0O0O0oOoO0O0Oo.o0o0oO0o0O0O0OoOo0.matcher(strOptString3);
                strGroup = matcher.find() ? matcher.group() : com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24565, new byte[i7]);
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                strOptString2 = oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o(strOptString2, strGroup);
            }
            if (this.O0OoO0OoOoOo0oO0oO.oOo0OoO0O0oO0o0oOo(strOptString2, true) != null) {
                String strOO0Oo0o0oO0o0Oo0Oo = this.O0OoO0OoOoOo0oO0oO.oO0Oo0o0oO0o0Oo0Oo(strOptString2);
                if (!TextUtils.isEmpty(strOO0Oo0o0oO0o0Oo0Oo)) {
                    com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo2 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
                    StringBuilder sbOO0oO0oOo0oO0oO0Oo2 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOptString2);
                    sbOO0oO0oOo0oO0oO0Oo2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16868), new byte[]{122, -13, 122, -14}));
                    sbOO0oO0oOo0oO0oO0Oo2.append(strArrSplit2[0]);
                    oo0o0o0o0oooo0o0oo2.OoO0oOoO0O0Oo0oO0o(sbOO0oO0oOo0oO0oO0Oo2.toString());
                    oo0o0o0o0oooo0o0oo2.o0Oo0o0O0o0o0o0O0o(oO0O0O0O0oOoO0O0Oo.O0oOoO0O0Oo0OoOo0o(strOO0Oo0o0oO0o0Oo0Oo));
                    oo0o0o0o0oooo0o0oo2.oO0o0o0O0O0oOoOo0o(oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(jSONArray7.optString(i14)));
                    oo0o0o0o0oooo0o0oo2.oO0oO0oOo0oO0oO0Oo(jSONArray8.optString(i14));
                    oo0o0o0o0oooo0o0oo2.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
                    List list = (List) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(linkedHashMap2, strOO0Oo0o0oO0o0Oo0Oo, new ArrayList());
                    linkedHashMap2.put(strOO0Oo0o0oO0o0Oo0Oo, list);
                    list.add(oo0o0o0o0oooo0o0oo2);
                }
            } else {
                int i15 = o0OoO0o0Oo0o0o0OoO;
                if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i15, 64, 7, 1, i15) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                    int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-911871573);
                    o0OoO0o0Oo0o0o0OoO = (iOOoO0O0O0o0oOoOoO0 != -1792262267 ? iOOoO0O0O0o0oOoOoO0 != -911871573 ? o0OoO0o0Oo0o0o0OoO + 64 : o0OoO0o0Oo0o0o0OoO + 26 : o0OoO0o0Oo0o0o0OoO + 84) & (-2);
                }
            }
            i14++;
            if ((((o0OoO0o0Oo0o0o0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                switch ((-1689169849) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                    case -2070307771:
                        i6 = ((o0OoO0o0Oo0o0o0OoO + 128) & (-2)) + 134;
                        break;
                    case -1923290270:
                        i6 = o0OoO0o0Oo0o0o0OoO + 210;
                        break;
                    case -1753212541:
                        i6 = o0OoO0o0Oo0o0o0OoO + 220;
                        break;
                    case -1689169849:
                        i6 = o0OoO0o0Oo0o0o0OoO + 8;
                        break;
                    case 41180941:
                        i6 = o0OoO0o0Oo0o0o0OoO + 172;
                        break;
                    default:
                        i6 = o0OoO0o0Oo0o0o0OoO + 244;
                        break;
                }
                o0OoO0o0Oo0o0o0OoO = i6 & (-2);
            }
            i7 = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            String str3 = (String) entry2.getKey();
            List list2 = (List) entry2.getValue();
            if (!list2.isEmpty()) {
                StringBuilder sbOO0oO0oOo0oO0oO0Oo3 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str3);
                sbOO0oO0oOo0oO0oO0Oo3.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25634), new byte[]{-63, 42, -63, 19, -63, 26, -63, 25, -63, 17, -63, 16, -63, 7, -63, 42}));
                sbOO0oO0oOo0oO0oO0Oo3.append(strArrSplit2[1]);
                String string2 = sbOO0oO0oOo0oO0oO0Oo3.toString();
                String strOo0O0O0o0oOoO0o0Oo = this.O0OoO0OoOoOo0oO0oO.Oo0O0O0o0oOoO0o0Oo(str3);
                String strO0oOoO0O0Oo0OoOo0o = oO0O0O0O0oOoO0O0Oo.O0oOoO0O0Oo0OoOo0o(str3);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(list2.size());
                com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo3 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(string2, strOo0O0O0o0oOoO0o0Oo, strO0oOoO0O0Oo0OoOo0o, O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[0], com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30565, sb3));
                oo0o0o0o0oooo0o0oo3.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
                oo0o0o0o0oooo0o0oo3.O0oOo0OoOo0o0o0o0o();
                arrayList2.add(oo0o0o0o0oooo0o0oo3);
                if ((((o0OoO0o0Oo0o0o0OoO + 1) % 2) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                    switch ((-1492945841) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                        case -1492945841:
                            i5 = o0OoO0o0Oo0o0o0OoO + 44;
                            break;
                        case -1380707232:
                            i5 = o0OoO0o0Oo0o0o0OoO + 192;
                            break;
                        case 105104791:
                            i5 = ((o0OoO0o0Oo0o0o0OoO + 84) & (-2)) + 18;
                            break;
                        case 1446167605:
                            i5 = o0OoO0o0Oo0o0o0OoO + 202;
                            break;
                        case 1553899293:
                            i5 = ((o0OoO0o0Oo0o0o0OoO + 90) & (-2)) + 90;
                            break;
                        default:
                            i5 = o0OoO0o0Oo0o0o0OoO + 104;
                            break;
                    }
                    o0OoO0o0Oo0o0o0OoO = i5 & (-2);
                }
            } else if ((((o0OoO0o0Oo0o0o0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                switch ((-1838989932) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                    case -1907853931:
                        i4 = ((o0OoO0o0Oo0o0o0OoO + 222) & (-2)) + 138;
                        break;
                    case -1838989932:
                        i4 = o0OoO0o0Oo0o0o0OoO + 122;
                        break;
                    case -1588101425:
                        i4 = ((o0OoO0o0Oo0o0o0OoO + 56) & (-2)) + 160;
                        break;
                    case 1468726765:
                        i4 = o0OoO0o0Oo0o0o0OoO + 24;
                        break;
                    case 1865583185:
                        i4 = o0OoO0o0Oo0o0o0OoO + 46;
                        break;
                    default:
                        i4 = o0OoO0o0Oo0o0o0OoO + 216;
                        break;
                }
                o0OoO0o0Oo0o0o0OoO = i4 & (-2);
            }
        }
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList2);
    }

    @Override // com.github.catvod.spider.Cloud
    public String detailContent(List<String> list) {
        if (list.get(0).equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27654), new byte[]{-127, 37, -127, 46, -127, 44, -127, 32, -127, 40, -127, 47, -127, 50}))) {
            AwInit.finishActivity();
            AwInit.run(new OoO0O0Oo0o0OoOoO0O(this, list, 0), 200);
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24498, new byte[0]);
        }
        String[] strArrSplit = list.get(0).split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30272), new byte[]{-17, 15, -17, 15}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(Collections.singletonList(strArrSplit[0]));
        Matcher matcher = Pattern.compile(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16252, new byte[]{-60, -114, -60, -65, -60, -79, -60, -72, -60, -119, -60, -6, -60, -77, -60, -118, -60, -86, -60, -14, -60, -26, -60, -122, -60, -82, -60, -10, -60, -9, -60, -126, -60, -70, -60, -18, -60, -23, -60, -3, -60, -103, -60, -71, -60, -18, -60, -3}), 32).matcher(O0O0o0OoOo0oO0oO0o(oO0o0O0O0o0o0oOo0o + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12938, new byte[]{-10, 109}) + strArrSplit[1]));
        if (matcher.find()) {
            JSONObject jSONObject = new JSONObject(matcher.group(1));
            oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3991), new byte[]{-117, -123, 69, -111, 34, -120, -111, 18, -56, -38})));
            oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o(this.O0oOoOoO0O0O0O0o0O + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19913), new byte[]{116, -77, 58, 39, 29, 74, -114, -12, -57, 102}) + strArrSplit[1] + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16079, new byte[]{-71, 1}) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15898, new byte[]{19, -55, 19, -62, 19, -50}) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3281), new byte[]{-52, 127, -26, 73, 115, 98, -71, -29, -36, -93}));
            oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(oO0o0O0O0o0o0oOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22537), new byte[]{-81, 64, -81, 69, -81, 75, -81, 93, -81, 69, -81, 74}))));
            oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(oO0o0O0O0o0o0oOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19743), new byte[]{-116, 45, -116, 62, -116, 32, -116, 45, -116, 50, -116, 60}))));
            oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.o0o0o0O0O0OoO0oOo0(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8642, new byte[]{55, -122, -101, -114, 77, -108, 38, -109, -109, 26})));
            oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.o0o0o0OoOo0o0oO0oO(oO0o0O0O0o0o0oOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25897, new byte[]{52, 84, 52, 88, 52, 67, 52, 70}))));
            oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(oO0O0O0O0oOoO0O0Oo.o0o0oO0o0O0O0OoOo0(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13442, new byte[]{41, 4, 41, 3, 41, 22, 41, 3, 41, 2, 41, 4}))));
            oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(oO0o0O0O0o0o0oOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20309, new byte[]{-105, -68, 75, -115, 37, -99, 18, -126, 9, 20, 4, -48, -126, 56}))));
            oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.o0O0oO0O0oO0O0o0Oo(strArrSplit[0] + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28827), new byte[]{56, 2}) + jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9108), new byte[]{24, -84, -116, 26, 70, 90, -93, 118, 81, -20, -88, -76, -44, 26})));
        }
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0);
    }

    public String homeContent(boolean z) {
        String str = this.o0o0o0oOoO0oOo0OoO;
        if (!TextUtils.isEmpty(str)) {
            return com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(str);
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5904), new byte[0]);
    }

    public String homeVideoContent() throws JSONException {
        int i;
        String strO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(oO0o0O0O0o0o0oOo0o + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9708), new byte[]{99, -54, -79, -102, -40, -112, -20, 8, -10, 77, -5, 48, -3, -5, -2, -79}));
        if (TextUtils.isEmpty(strO0O0o0OoOo0oO0oO0o)) {
            return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO(oO0o0O0O0o0o0oOo0o));
        }
        Matcher matcher = Pattern.compile(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11041), new byte[]{-106, -6, -106, -53, -106, -59, -106, -52, -106, -3, -106, -114, -106, -54, -106, -52, -106, -63, -106, -59, -106, -36, -106, -38, -106, -11, -106, -37, -106, -127, -106, -105, -106, -23, -106, -57, -106, -99, -106, -98, -106, -19, -106, -53, -106, -99, -106, -104, -106, -126, -106, -32, -106, -62, -106, -105, -106, -126}), 32).matcher(strO0O0o0OoOo0oO0oO0o);
        int i2 = 0;
        if (!matcher.find()) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21172), new byte[0]);
        }
        JSONObject jSONObject = new JSONObject(matcher.group(1));
        JSONArray jSONArray = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31067), new byte[]{-4, -107}));
        JSONArray jSONArray2 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8284), new byte[]{-47, 81}));
        JSONArray jSONArray3 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10284), new byte[]{-103, -128}));
        JSONArray jSONArray4 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15458, new byte[]{-31, -30}));
        ArrayList arrayList = new ArrayList();
        while (i2 < jSONArray.length()) {
            String str = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17736, new byte[]{-52, 42, -52, 40, -52, 113}) + jSONArray2.optString(i2);
            StringBuilder sb = new StringBuilder();
            sb.append(this.O0oOoOoO0O0O0O0o0O);
            O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{-71, 32, -36, -18, 110, 46, -73, 70, 91, -65}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4180, sb, str);
            sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14837), new byte[]{-14, -39}));
            sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28902), new byte[]{93, -85, 93, -96, 93, -84}));
            String strOO0o0o0O0O0oOoOo0o = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-32, -70, -16, 43, -8, 83, -4, 123, 126, 111}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20446), sb);
            String strOptString = jSONArray3.optString(i2);
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONArray4.optString(i2);
            }
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(str.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4016, new byte[]{118, 108, 118, 71, 118, 90, 118, 87, 118, 108, 118, 91, 118, 92, 118, 94, 118, 86})), jSONArray.optString(i2), strOO0o0o0O0O0oOoOo0o, strOptString);
            oo0o0o0o0oooo0o0oo.O0oOo0OoOo0o0o0o0o();
            arrayList.add(oo0o0o0o0oooo0o0oo);
            i2++;
            if ((((o0OoO0o0Oo0o0o0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                switch ((-1447841964) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                    case -2136760212:
                        i = ((o0OoO0o0Oo0o0o0OoO + 138) & (-2)) + 110;
                        break;
                    case -1447841964:
                        i = o0OoO0o0Oo0o0o0OoO + 102;
                        break;
                    case -1078602678:
                        i = ((o0OoO0o0Oo0o0o0OoO + 10) & (-2)) + 130;
                        break;
                    case 268267006:
                        i = ((o0OoO0o0Oo0o0o0OoO + 76) & (-2)) + 30;
                        break;
                    case 1249443903:
                        i = ((o0OoO0o0Oo0o0o0OoO + 232) & (-2)) + 74;
                        break;
                    default:
                        i = o0OoO0o0Oo0o0o0OoO + 172;
                        break;
                }
                o0OoO0o0Oo0o0o0OoO = i & (-2);
            }
        }
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:21:0x0075, B:23:0x0098, B:26:0x00a3, B:28:0x00ab, B:31:0x00b6, B:32:0x00bc, B:34:0x00d7, B:35:0x00da, B:36:0x00f0), top: B:40:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7 A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:21:0x0075, B:23:0x0098, B:26:0x00a3, B:28:0x00ab, B:31:0x00b6, B:32:0x00bc, B:34:0x00d7, B:35:0x00da, B:36:0x00f0), top: B:40:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00da A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:21:0x0075, B:23:0x0098, B:26:0x00a3, B:28:0x00ab, B:31:0x00b6, B:32:0x00bc, B:34:0x00d7, B:35:0x00da, B:36:0x00f0), top: B:40:0x0075 }] */
    @Override // com.github.catvod.spider.Cloud
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init(android.content.Context r4, java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.Gying.init(android.content.Context, java.lang.String):void");
    }

    public String searchContent(String str, boolean z) throws JSONException {
        Matcher matcher = Pattern.compile(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31525), new byte[]{-125, -125, 65, -127, -96, -107, -48, 17, -24, 97, 116, 48, 58, 124, -99, 98, 78, -30, -89, 51, -45, -61, -23, -72, 116, -76, 58, 7, 29, 16, 14, -96, -121, 18, 67, -44, -95, -7, -48, -63, -24, 40, 116, 65, 58, 51, -99, 36, 78, -72, 39, 31, -109, -36, 73, -7, 36, -45}), 32).matcher(O0O0o0OoOo0oO0oO0o(oO0o0O0O0o0o0oOo0o + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14589, new byte[]{-63, 112, -63, 45, -63, 56, -63, 61, -63, 41, -63, 57, -63, 49, -63, 103, -63, 38, -63, 107}) + oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8937, new byte[]{29, 69, 14, -59, 7, 33, -125, -36, -63, -77, -32, -42, -16, 83, -8, 87, 124, 114, -66, 106, 95, 98, 47, -66, -105, -16})));
        if (!matcher.find()) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13424, new byte[0]);
        }
        JSONObject jSONObject = new JSONObject(matcher.group(1)).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31998, new byte[]{-91, 90}));
        JSONArray jSONArray = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9355, new byte[]{49, 101, 49, 121, 49, 103, 49, 126, 49, 112}));
        JSONArray jSONArray2 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9181, new byte[]{-128, 111}));
        JSONArray jSONArray3 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31958, new byte[]{-45, -123, -45, -104, -45, -97, -45, -115}));
        JSONArray jSONArray4 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4339, new byte[]{-11, 101}));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            String str2 = jSONArray4.optString(i) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31197), new byte[]{38, -100}) + jSONArray2.optString(i);
            StringBuilder sb = new StringBuilder();
            sb.append(this.O0oOoOoO0O0O0O0o0O);
            O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{66, 53, 66, 114, 66, 117, 66, 126, 66, 49}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28439, sb, str2);
            sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26499, new byte[]{-43, -68}));
            sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20759, new byte[]{102, 26, 102, 17, 102, 29}));
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(str2.concat(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22972), new byte[]{13, -18, 6, -84, -125, 5, -63, -46, 96, -124, 48, 30, 24, 83, 12, 122, 6, 127, -125, 101, -63, -21})), jSONArray.optString(i), O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-18, 27, -9, 123, -5, -5, -3, -81, -2, -123}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25286), sb), jSONArray3.optString(i));
            oo0o0o0o0oooo0o0oo.O0oOo0OoOo0o0o0o0o();
            arrayList.add(oo0o0o0o0oooo0o0oo);
        }
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }
}
