package com.github.catvod.spider;

import android.content.Context;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Gying extends Cloud {
    public static int o0OoO0o0Oo0o0o0OoO = 726062148;
    public static final JSONObject o0o0oO0o0O0O0OoOo0 = null;
    public static String oO0O0O0O0oOoO0O0Oo;
    public static String oO0o0O0O0o0o0oOo0o;
    public static final JSONArray oOoO0O0O0o0oOoOoO0 = null;
    public final LinkedHashMap O0O0o0OoOo0oO0oO0o;
    public final String O0oOoOoO0O0O0O0o0O;
    public final String o0o0o0oOoO0oOo0OoO;

    static {
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18705);
        JSONObject r1 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-108, 22, -108, 41, -108, 58, -108, 60, -108, 50}));
        o0o0oO0o0O0O0OoOo0 = r1;
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13312;
        oOoO0O0O0o0oOoOoO0 = r1.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{55, -56, 55, -45, 55, -51, 55, -35, 55, -52}));
        oO0O0O0O0oOoO0O0Oo = o0o0oO0o0O0O0OoOo0().O0OoO0OoOoOo0oO0oO();
    }

    public Gying() {
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2141);
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{77, -10, 77, -13, 77, -6});
        JSONObject r22 = o0o0oO0o0O0O0OoOo0;
        this.O0oOoOoO0O0O0O0o0O = r22.optString(r1);
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23552);
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{66, -25, 66, -20, 66, -32});
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22237;
        this.o0o0o0oOoO0oOo0OoO = r22.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{19, 107, -119, -17, -60, -81, -30, 21, 113, 85, -72, -22, -36, 63}));
        this.O0O0o0OoOo0oO0oO0o = new LinkedHashMap();
    }

    public static String O0O0o0OoOo0oO0oO0o(String r4) {
        if (TextUtils.isEmpty(oO0O0O0O0oOoO0O0Oo) == false) goto L6;
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1873);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[0]);
    L6:
        String r02 = O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r4, null, O0oOoOoO0O0O0O0o0O());
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12023;
        if (r02.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-126, -65, -120, 94, 67, -70, 82, -9})) == true) goto L9;
        return r02;
    L9:
        String r03 = O0o0oOoOo0oOoO0o0O(oO0O0O0O0oOoO0O0Oo);
        if (TextUtils.isEmpty(r03) == true) goto L13;
        oO0O0O0O0oOoO0O0Oo = r03;
        com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO r2 = o0o0oO0o0O0O0OoOo0();
        r2.oO0o0O0O0o0o0oOo0o(r03);
        AwInit.execute(new O0oOoOoO0O0O0O0o0O(6, r2));
    L13:
        return O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r4, null, O0oOoOoO0O0O0O0o0O());
    }

    public static LinkedHashMap O0OoO0OoOoOo0oO0oO(String r5) {
        String r0 = oO0o0O0O0o0o0oOo0o;
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 827731137;
        if (r1 == (-990343294)) goto L11;
        if (r1 != 827731137) goto L6;
        int r12 = o0OoO0o0Oo0o0o0OoO + 36;
    L8:
        o0OoO0o0Oo0o0o0OoO = r12 & (-2);
        LinkedHashMap r02 = oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(r0);
        switch(((-2122942090) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -2122942090: goto L20;
            case -276968135: goto L19;
            case 609253539: goto L18;
            case 1151918121: goto L17;
            case 1936264005: goto L16;
            default: goto L14;
        };
    L14:
        int r13 = o0OoO0o0Oo0o0o0OoO + 24;
    L15:
        o0OoO0o0Oo0o0o0OoO = r13 & (-2);
        if (TextUtils.isEmpty(r5) == true) goto L29;
        byte[] r14 = {103, -81, 103, -93, 103, -93, 103, -89, 103, -91, 103, -87};
        if ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1920612988) == (-1868799058)) goto L27;
        int r2 = o0OoO0o0Oo0o0o0OoO + 178;
    L26:
        o0OoO0o0Oo0o0o0OoO = r2 & (-2);
        r02.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27785, r14), r5);
        goto L29
    L27:
        r2 = ((o0OoO0o0Oo0o0o0OoO + 56) & (-2)) + 94;
    L29:
        return r02;
    L16:
        r13 = o0OoO0o0Oo0o0o0OoO + 238;
        goto L15
    L17:
        r13 = ((o0OoO0o0Oo0o0o0OoO + 160) & (-2)) + 60;
        goto L15
    L18:
        r13 = o0OoO0o0Oo0o0o0OoO + 54;
        goto L15
    L19:
        r13 = o0OoO0o0Oo0o0o0OoO + 140;
        goto L15
    L20:
        r13 = o0OoO0o0Oo0o0o0OoO + 22;
        goto L15
    L6:
        if (r1 == 1044172632) goto L9;
        r12 = o0OoO0o0Oo0o0o0OoO + 212;
        goto L8
    L9:
        r12 = ((o0OoO0o0Oo0o0o0OoO + 108) & (-2)) + 94;
        goto L8
    L11:
        r12 = o0OoO0o0Oo0o0o0OoO + 8;
        goto L8
    }

    public static String O0o0oOoOo0oOoO0o0O(String r11) {
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28099;
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[0]);
        Response r22 = O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(oO0o0O0O0o0o0oOo0o, O0OoO0OoOoOo0oO0oO(r11));     // Catch: Exception -> L36
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13217;     // Catch: Throwable -> L7
        String r112 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0o0O0O0oOoOo0o(r11, r22.headers(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{114, 102, 114, 113, 114, 99, 114, 59, 114, 114, 114, 127, 114, 124, 114, 121, 114, 116, 114, 121})));     // Catch: Throwable -> L7
        if (r22.body() != null) goto L9;
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19461;     // Catch: Throwable -> L7
        String r32 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[0]);     // Catch: Throwable -> L7
    L10:
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31757);     // Catch: Throwable -> L7
        if (r32.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-62, -82, -56, 78, 3, -87, 18, -27})) == true) goto L15;
        r22.close();     // Catch: Exception -> L36
        return r112;
    L15:
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16282);     // Catch: Throwable -> L7
        Matcher r33 = Pattern.compile(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{-100, -79, -50, 10, 103, 95, 51, -4, -103, -93, 76, -111, 38, 47, 19, 23, -119, -20, 68, -95, 34, 16, -111, 112, 72, -15, 36, 45, 18, 74, 9, 127, -124, -20, 66, 42, -95, 69, -48, -12, -24, 1, -12, 64, 122, 78, 61, 122, 30, -82, -113, 127, 71, -3, 35, -93, 17, -62, 8, -81, 4, 88, 2, 26, 1, 67, 0, -89, -128, 28, 64, 125, 32, 51, -112, 47, -56, 89, -28, 41, 114, 40, -71, 91, 92, -94, 46, 103, 23, 125})).matcher(r32);     // Catch: Throwable -> L7
        if (r33.find() == false) goto L18;
        r1 = r33.group(1);     // Catch: Throwable -> L7
    L18:
        r22.close();     // Catch: Exception -> L36
        StringBuilder r23 = new StringBuilder();
        r23.append(oO0o0O0O0o0o0oOo0o);
        String r24 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-54, -99, -54, -64, -54, -41, -54, -63, -54, -99, -54, -62, -54, -35, -54, -59}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20402), r23);
        LinkedHashMap r52 = O0OoO0OoOoOo0oO0oO(r112);
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11781;
        r52.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r63, new byte[]{39, -14, 39, -90, 39, -8, 39, -26, 39, -7, 39, -94, 39, -27, 39, -23}), r1);
        JSONObject r64 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r24, null, r52));
        long r7 = SystemClock.elapsedRealtime();
        String r34 = getNoces(r64);
        if (TextUtils.isEmpty(r34) == false) goto L23;
        int r113 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28736);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r113, new byte[0]);
    L23:
        long r65 = Math.max(0, 1000 - (SystemClock.elapsedRealtime() - r7));
        if (r65 <= 0) goto L26;
        SystemClock.sleep(r65);
    L26:
        LinkedHashMap r66 = new LinkedHashMap();
        int r8 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23797);
        r66.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r8, new byte[]{73, -25}), r34);
        int r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7452;
        r66.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r72, new byte[]{38, -100, 38, -112}), r1);
        Map r12 = O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(r24, r52, r66).O0o0oOoOo0oOoO0o0O;
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10604;
        String r114 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0o0O0O0oOoOo0o(r112, (List) r12.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r35, new byte[]{29, -39, 14, -80, 7, 30, 3, -104, -127, -71, -64, -126, 96, 25, 48, 80, -104, 116, -52, 107})));
        if (TextUtils.isEmpty(r114) == false) goto L43;
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2844;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[0]);
    L43:
        return r114;
    L9:
        r32 = r22.body().string();     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        if (r22 != null) goto L41;
    L35:
        throw th;     // Catch: Exception -> L36
    L41:
        r22.close();     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Exception -> L36
    L36:
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13853;
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r02, new byte[0]);
    }

    public static LinkedHashMap O0oOoOoO0O0O0O0o0O() {
        switch((280519953 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1687487469: goto L9;
            case -1055357030: goto L8;
            case 280519953: goto L7;
            case 314721433: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = o0OoO0o0Oo0o0o0OoO + 104;
    L5:
        o0OoO0o0Oo0o0o0OoO = r0 & (-2);
        String r02 = oO0o0O0O0o0o0oOo0o;
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 726630369;
        if (r1 == (-1877845024)) goto L19;
        if (r1 != 726630369) goto L14;
        int r12 = o0OoO0o0Oo0o0o0OoO + 74;
    L16:
        o0OoO0o0Oo0o0o0OoO = r12 & (-2);
        LinkedHashMap r03 = oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(r02);
        String r13 = oO0O0O0O0oOoO0O0Oo;
        switch(((-1655396469) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1655396469: goto L28;
            case -1063700923: goto L27;
            case -857054014: goto L26;
            case -536760285: goto L25;
            case 1920460601: goto L24;
            default: goto L22;
        };
    L22:
        int r2 = o0OoO0o0Oo0o0o0OoO + 34;
    L23:
        o0OoO0o0Oo0o0o0OoO = r2 & (-2);
        if (TextUtils.isEmpty(r13) == true) goto L41;
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16925);
        String r15 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r14, new byte[]{-99, 103, -99, 107, -99, 107, -99, 111, -99, 109, -99, 97});
        String r3 = oO0O0O0O0oOoO0O0Oo;
        switch(((-1307358956) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1307358956: goto L39;
            case -309555703: goto L38;
            case 645182060: goto L37;
            case 1234647988: goto L36;
            default: goto L33;
        };
    L33:
        int r22 = o0OoO0o0Oo0o0o0OoO + 194;
    L34:
        int r23 = r22 & (-2);
    L35:
        o0OoO0o0Oo0o0o0OoO = r23;
        r03.put(r15, r3);
        goto L41
    L36:
        r22 = o0OoO0o0Oo0o0o0OoO + 250;
        goto L34
    L37:
        r22 = ((o0OoO0o0Oo0o0o0OoO + 66) & (-2)) + 20;
        goto L34
    L38:
        r23 = (((o0OoO0o0Oo0o0o0OoO + 52) & (-2)) + 12) & (-2);
        goto L35
    L39:
        r22 = o0OoO0o0Oo0o0o0OoO + 252;
    L41:
        return r03;
    L24:
        r2 = ((o0OoO0o0Oo0o0o0OoO + 42) & (-2)) + 100;
        goto L23
    L25:
        r2 = ((o0OoO0o0Oo0o0o0OoO + 26) & (-2)) + 108;
        goto L23
    L26:
        r2 = o0OoO0o0Oo0o0o0OoO + 150;
        goto L23
    L27:
        r2 = ((o0OoO0o0Oo0o0o0OoO + 54) & (-2)) + 152;
        goto L23
    L28:
        r2 = o0OoO0o0Oo0o0o0OoO + 248;
        goto L23
    L14:
        if (r1 == 2091029096) goto L17;
        r12 = o0OoO0o0Oo0o0o0OoO + 216;
        goto L16
    L17:
        r12 = ((o0OoO0o0Oo0o0o0OoO + 74) & (-2)) + 42;
        goto L16
    L19:
        r12 = ((o0OoO0o0Oo0o0o0OoO + 18) & (-2)) + 58;
        goto L16
    L6:
        r0 = o0OoO0o0Oo0o0o0OoO + 190;
        goto L5
    L7:
        r0 = o0OoO0o0Oo0o0o0OoO + 200;
        goto L5
    L8:
        r0 = o0OoO0o0Oo0o0o0OoO + 168;
        goto L5
    L9:
        r0 = o0OoO0o0Oo0o0o0OoO + 46;
        goto L5
    }

    public static void checkAndLoginSync() {
        o0OoOo0O0o0OoOoOoO r0 = new o0OoOo0O0o0OoOoOoO(0);
        r0.oOo0Oo0oO0Oo0O0Oo0 = false;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0oOoO0O0Oo0OoOo0o(r0, new com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O(5), false);
    }

    public static String getNoces(JSONObject r8) {
        long r0 = System.currentTimeMillis();
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10929;
        BigInteger r2 = new BigInteger(r8.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{75, 121})), 16);
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12815);
        BigInteger r4 = new BigInteger(r8.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{-55, -114})), 16);
        int r6 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14286);
        int r82 = r8.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r6, new byte[]{76, -112}));
        BigInteger r83 = r4.modPow(BigInteger.ONE.shiftLeft(r82), r2);
        StringBuilder r22 = new StringBuilder();
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4804;
        r22.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r42, new byte[]{-103, 113, -103, 91, -103, 81, -103, 93, -103, 90, -103, 82, -103, 90, -103, 82, -103, 95, -103, 27, -103, 65, -103, 25, 18, -97, -30, -88, -62, -80, -5, 45, 102, 46, 25, 52, -4, -42, -103, 27, -103, 6}));
        r22.append(System.currentTimeMillis() - r0);
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30962;
        r22.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{-123, -65, -123, -14, -123, -20}));
        SpiderDebug.log(r22.toString());
        return r83.toString(16);
    }

    public static void o0o0o0oOoO0oOo0OoO() {
        String r0 = oO0o0O0O0o0o0oOo0o;
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 202979577;
        if (r1 != 202979577) goto L5;
        int r12 = o0OoO0o0Oo0o0o0OoO + 176;
    L7:
        o0OoO0o0Oo0o0o0OoO = r12 & (-2);
        if (TextUtils.isEmpty(r0) == true) goto L14;
        oO0o0O0O0o0o0oOo0o = oO0O0O0O0oOoO0O0Oo.O0OoOoO0OoO0o0O0Oo(oO0o0O0O0o0o0oOo0o);
        return;
    L14:
        JSONArray r02 = new JSONArray();
        int r13 = 0;
    L15:
        JSONArray r2 = oOoO0O0O0o0oOoOoO0;
        if (r13 >= r2.length()) goto L36;
        r02.put(oO0O0O0O0oOoO0O0Oo.O0OoOoO0OoO0o0O0Oo(r2.optString(r13)));
        r13 = r13 + 1;
        goto L15
    L36:
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 637384799;     // Catch: Throwable -> L25
        if (r14 == (-1219027787)) goto L21;
        if (r14 != 637384799) goto L21;
        o0OoO0o0Oo0o0o0OoO = (o0OoO0o0Oo0o0o0OoO + 86) & (-2);     // Catch: Throwable -> L25
    L23:
        oO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(r02));     // Catch: Throwable -> L25
        return;
    L21:
        o0OoO0o0Oo0o0o0OoO = (o0OoO0o0Oo0o0o0OoO + 16) & (-2);     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-634503292);
        if (r15 != (-634503292)) goto L29;
        int r16 = o0OoO0o0Oo0o0o0OoO + 172;
    L31:
        o0OoO0o0Oo0o0o0OoO = r16 & (-2);
        SpiderDebug.log(th);
        return;
    L29:
        if (r15 == (-577028607)) goto L32;
        r16 = o0OoO0o0Oo0o0o0OoO + 54;
        goto L31
    L32:
        r16 = ((o0OoO0o0Oo0o0o0OoO + 24) & (-2)) + 92;
        goto L31
    L5:
        if (r1 == 1765124212) goto L8;
        r12 = o0OoO0o0Oo0o0o0OoO + 56;
        goto L7
    L8:
        r12 = ((o0OoO0o0Oo0o0o0OoO + 22) & (-2)) + 32;
        goto L7
    }

    public static com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO o0o0oO0o0O0O0OoOo0() {
        switch(((-1946720653) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1946720653: goto L10;
            case -1212183816: goto L9;
            case 801750830: goto L8;
            case 1262480503: goto L7;
            case 1507419522: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = o0OoO0o0Oo0o0o0OoO + 62;
    L5:
        o0OoO0o0Oo0o0o0OoO = r0 & (-2);
        String r02 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0O0O0OoO0oOo0(com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O());     // Catch: Exception -> L15
        if (TextUtils.isEmpty(r02) == true) goto L18;
        return (com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO) new Gson().fromJson(r02, com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO.class);
    L18:
        return new com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO();
    L15:
        e = move-exception;
        e.printStackTrace();
        goto L18
    L6:
        r0 = ((o0OoO0o0Oo0o0o0OoO + 218) & (-2)) + 226;
        goto L5
    L7:
        r0 = ((o0OoO0o0Oo0o0o0OoO + 150) & (-2)) + 26;
        goto L5
    L8:
        r0 = ((o0OoO0o0Oo0o0o0OoO + 230) & (-2)) + 82;
        goto L5
    L9:
        r0 = o0OoO0o0Oo0o0o0OoO + 14;
        goto L5
    L10:
        r0 = o0OoO0o0Oo0o0o0OoO + 118;
        goto L5
    }

    public static String oO0o0O0O0o0o0oOo0o(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22668;
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[0]);
    L6:
        List r23 = (List) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(r2, List.class);
        if (r23 != null) goto L10;
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29816;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[0]);
    L10:
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25208);
        return TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{113, 79}), r23);
    }

    public String action(String r3) {
        String r32 = oO0o0O0O0o0o0oOo0o;
        Oo0OoO0O0o0OoO0O0o r0 = new Oo0OoO0O0o0OoO0O0o();
        com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.oO0OoOoO0o0Oo0Oo0o(oOoO0O0O0o0oOoOoO0, r32, r0);
        return null;
    }

    public String categoryContent(String r20, String r21, boolean r22, HashMap<String, String> r23) {
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8458;
        boolean r4 = r20.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{44, -78, 44, -69, 44, -72, 44, -80, 44, -79, 44, -90, 44, -117}));
        LinkedHashMap r8 = this.O0O0o0OoOo0oO0oO0o;
        int r9 = 0;
        if (r4 == false) goto L10;
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22107;
        if (r21.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{-7, 90})) == true) goto L8;
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23788;
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-121, -3, -121, -6});
    L8:
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12854);
        String[] r1 = r20.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-91, -35, -91, -27, -91, -17, -91, -19, -91, -30, -91, -30, -91, -10, -91, -38}));
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o((List) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o((Map) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r8, r1[1], new LinkedHashMap()), r1[0], new ArrayList()));
    L10:
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23411);
        boolean r43 = r20.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r11, new byte[]{69, -8}));
        int r112 = 6;
        int r13 = 10;
        if (r43 == false) goto L86;
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22205;
        if (r21.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{47, -14})) == true) goto L16;
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17821);
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r24, new byte[]{-92, -59, -46, 34});
    L16:
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13478;
        String[] r12 = r20.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r25, new byte[]{97, 12, 97, 39, 97, 58, 97, 55, 97, 12}));
        StringBuilder r26 = new StringBuilder();
        r26.append(oO0o0O0O0o0o0oOo0o);
        int r142 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25194);
        r26.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r142, new byte[]{77, 81, 77, 13, 77, 25, 77, 14, 77, 85, 77, 31, 77, 23, 77, 14, 77, 24, 77, 2, 77, 6, 77, 25, 77, 93}));
        r26.append(r12[0]);
        JSONObject r132 = new JSONObject(O0O0o0OoOo0oO0oO0o(r26.toString()));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17648;
        JSONObject r27 = r132.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{55, 121, 27, -27, -115, -84, 70, -115, 35, 25, -111, -53, 72, -88}));
        int r33 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24056);
        JSONArray r34 = r27.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r33, new byte[]{-61, -26, -31, -69, 112, -120}));
        int r133 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23765);
        JSONArray r113 = r27.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r133, new byte[]{19, -127}));
        int r134 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32124);
        JSONArray r135 = r27.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r134, new byte[]{118, 60, 118, 50, 118, 61, 118, 52}));
        int r44 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21581);
        JSONArray r28 = r27.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r44, new byte[]{-4, 51, 126, 74, 63, 124, -97, -19}));
        LinkedHashMap r45 = new LinkedHashMap();
        r8.put(r12[1], r45);
        int r82 = 0;
    L18:
        if (r82 >= r34.length()) goto L56;
        String r143 = r34.optString(r82);
        String r122 = r113.optString(r82);
        String[] r17 = oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
        if (TextUtils.isEmpty(r122) == false) goto L22;
        int r123 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15301);
        String r7 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r123, new byte[r9]);
    L27:
        if (TextUtils.isEmpty(r143) == true) goto L30;
        r143 = oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o(r143, r7);
    L30:
        if (this.O0OoO0OoOoOo0oO0oO.oOo0OoO0O0oO0o0oOo(r143, true) == null) goto L35;
        String r72 = this.O0OoO0OoOoOo0oO0oO.oO0Oo0o0oO0o0Oo0Oo(r143);
        if (TextUtils.isEmpty(r72) == true) goto L44;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r124 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        StringBuilder r144 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r143);
        int r92 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16868);
        r144.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r92, new byte[]{122, -13, 122, -14}));
        r144.append(r12[0]);
        r124.OoO0oOoO0O0Oo0oO0o(r144.toString());
        r124.o0Oo0o0O0o0o0o0O0o(oO0O0O0O0oOoO0O0Oo.O0oOoO0O0Oo0OoOo0o(r72));
        r124.oO0o0o0O0O0oOoOo0o(oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(r135.optString(r82)));
        r124.oO0oO0oOo0oO0oO0Oo(r28.optString(r82));
        r124.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
        List r52 = (List) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r45, r72, new ArrayList());
        r45.put(r72, r52);
        r52.add(r124);
    L44:
        r82 = r82 + 1;
        if ((((o0OoO0o0Oo0o0o0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L55;
        switch(((-1689169849) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -2070307771: goto L54;
            case -1923290270: goto L53;
            case -1753212541: goto L52;
            case -1689169849: goto L51;
            case 41180941: goto L50;
            default: goto L48;
        };
    L48:
        int r53 = o0OoO0o0Oo0o0o0OoO + 244;
    L49:
        o0OoO0o0Oo0o0o0OoO = r53 & (-2);
        goto L55
    L50:
        r53 = o0OoO0o0Oo0o0o0OoO + 172;
        goto L49
    L51:
        r53 = o0OoO0o0Oo0o0o0OoO + 8;
        goto L49
    L52:
        r53 = o0OoO0o0Oo0o0o0OoO + 220;
        goto L49
    L53:
        r53 = o0OoO0o0Oo0o0o0OoO + 210;
        goto L49
    L54:
        r53 = ((o0OoO0o0Oo0o0o0OoO + 128) & (-2)) + 134;
    L55:
        r9 = 0;
        goto L18
    L35:
        int r54 = o0OoO0o0Oo0o0o0OoO;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r54, 64, 7, 1, r54) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L44;
        int r55 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-911871573);
        if (r55 == (-1792262267)) goto L43;
        if (r55 == (-911871573)) goto L42;
        int r56 = o0OoO0o0Oo0o0o0OoO + 64;
    L41:
        o0OoO0o0Oo0o0o0OoO = r56 & (-2);
        goto L44
    L42:
        r56 = o0OoO0o0Oo0o0o0OoO + 26;
        goto L41
    L43:
        r56 = o0OoO0o0Oo0o0o0OoO + 84;
        goto L41
    L22:
        Matcher r73 = oO0O0O0O0oOoO0O0Oo.o0o0oO0o0O0O0OoOo0.matcher(r122);
        if (r73.find() == false) goto L25;
        r7 = r73.group();
        goto L27
    L25:
        int r125 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24565;
        r7 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r125, new byte[r9]);
        goto L27
    L56:
        ArrayList r29 = new ArrayList();
        Iterator r35 = r45.entrySet().iterator();
    L58:
        if (r35.hasNext() == false) goto L85;
        Map.Entry r46 = (Map.Entry) r35.next();
        String r57 = (String) r46.getKey();
        List r47 = (List) r46.getValue();
        if (r47.isEmpty() == true) goto L62;
        StringBuilder r74 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r57);
        int r114 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25634);
        r74.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r114, new byte[]{-63, 42, -63, 19, -63, 26, -63, 25, -63, 17, -63, 16, -63, 7, -63, 42}));
        r74.append(r12[1]);
        String r75 = r74.toString();
        String r93 = this.O0OoO0OoOoOo0oO0oO.Oo0O0O0o0oOoO0o0Oo(r57);
        String r58 = oO0O0O0O0oOoO0O0Oo.O0oOoO0O0Oo0OoOo0o(r57);
        StringBuilder r115 = new StringBuilder();
        r115.append(r47.size());
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r6 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(r75, r93, r58, O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[0], com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30565, r115));
        r6.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
        r6.O0oOo0OoOo0o0o0o0o();
        r29.add(r6);
        if ((((o0OoO0o0Oo0o0o0OoO + 1) % 2) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L58;
        switch(((-1492945841) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1492945841: goto L83;
            case -1380707232: goto L82;
            case 105104791: goto L81;
            case 1446167605: goto L80;
            case 1553899293: goto L79;
            default: goto L76;
        };
    L76:
        int r48 = o0OoO0o0Oo0o0o0OoO + 104;
    L77:
        o0OoO0o0Oo0o0o0OoO = r48 & (-2);
        goto L58
    L79:
        r48 = ((o0OoO0o0Oo0o0o0OoO + 90) & (-2)) + 90;
        goto L77
    L80:
        r48 = o0OoO0o0Oo0o0o0OoO + 202;
        goto L77
    L81:
        r48 = ((o0OoO0o0Oo0o0o0OoO + 84) & (-2)) + 18;
        goto L77
    L82:
        r48 = o0OoO0o0Oo0o0o0OoO + 192;
        goto L77
    L83:
        r48 = o0OoO0o0Oo0o0o0OoO + 44;
        goto L77
    L62:
        if ((((o0OoO0o0Oo0o0o0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L58;
        switch(((-1838989932) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1907853931: goto L71;
            case -1838989932: goto L70;
            case -1588101425: goto L69;
            case 1468726765: goto L68;
            case 1865583185: goto L67;
            default: goto L65;
        };
    L65:
        int r49 = o0OoO0o0Oo0o0o0OoO + 216;
    L66:
        o0OoO0o0Oo0o0o0OoO = r49 & (-2);
        goto L58
    L67:
        r49 = o0OoO0o0Oo0o0o0OoO + 46;
        goto L66
    L68:
        r49 = o0OoO0o0Oo0o0o0OoO + 24;
        goto L66
    L69:
        r49 = ((o0OoO0o0Oo0o0o0OoO + 56) & (-2)) + 160;
        goto L66
    L70:
        r49 = o0OoO0o0Oo0o0o0OoO + 122;
        goto L66
    L71:
        r49 = ((o0OoO0o0Oo0o0o0OoO + 222) & (-2)) + 138;
        goto L66
    L85:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r29);
    L86:
        HashMap r36 = new HashMap();
        Iterator<Map.Entry<String, String>> r410 = r23.entrySet().iterator();
    L88:
        if (r410.hasNext() == false) goto L104;
        Map.Entry<String, String> r59 = r410.next();
        String r76 = r59.getValue();
        if (TextUtils.isEmpty(r76) == true) goto L92;
        r36.put(r59.getKey(), r76);
    L92:
        int r510 = o0OoO0o0Oo0o0o0OoO;
        if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r510, 22, 7, 1, r510) != 0) goto L88;
        int r511 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-445134205);
        if (r511 == (-1305591668)) goto L103;
        if (r511 != (-445134205)) goto L98;
        int r512 = o0OoO0o0Oo0o0o0OoO + 152;
    L100:
        o0OoO0o0Oo0o0o0OoO = r512 & (-2);
        goto L88
    L98:
        if (r511 == 85423775) goto L101;
        r512 = o0OoO0o0Oo0o0o0OoO + 158;
        goto L100
    L101:
        r512 = o0OoO0o0Oo0o0o0OoO + 156;
        goto L100
    L103:
        r512 = ((o0OoO0o0Oo0o0o0OoO + 228) & (-2)) + 214;
        goto L100
    L104:
        int r513 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26496);
        if (r21.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r513, new byte[]{-42, -36})) == true) goto L107;
        int r411 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22823);
        r36.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r411, new byte[]{-14, 120, -14, 105, -14, 111, -14, 109}), r21);
    L107:
        StringBuilder r412 = new StringBuilder();
        r412.append(oO0o0O0O0o0o0oOo0o);
        int r77 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8810);
        r412.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r77, new byte[]{13, -47, 13, -115, 13, -103, 13, -114, 13, -43}));
        r412.append(r20);
        if (r36.isEmpty() == false) goto L121;
        int r78 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18756);
        String r37 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r78, new byte[0]);
        int r79 = o0OoO0o0Oo0o0o0OoO;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r79, 70, 7, 1, r79) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) goto L112;
    L122:
        r412.append(r37);
        String r38 = O0O0o0OoOo0oO0oO0o(r412.toString());
        if (TextUtils.isEmpty(r38) == false) goto L128;
        int r710 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21486);
        if (r21.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r710, new byte[]{110, -25})) == false) goto L128;
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO(oO0o0O0O0o0o0oOo0o));
    L128:
        JSONObject r210 = new JSONObject(r38);
        int r39 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32039;
        JSONObject r211 = r210.getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r39, new byte[]{42, 40, 42, 47, 42, 45, 42, 40, 42, 50, 42, 53}));
        int r310 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11786;
        JSONArray r311 = r211.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r310, new byte[]{120, 106}));
        int r413 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14864;
        JSONArray r414 = r211.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r413, new byte[]{25, -34}));
        int r94 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16554;
        JSONArray r83 = r211.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r94, new byte[]{111, 71}));
        int r711 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2282;
        JSONArray r212 = r211.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r711, new byte[]{-59, 3}));
        ArrayList r712 = new ArrayList();
        int r95 = 0;
    L130:
        if (r95 >= r311.length()) goto L146;
        StringBuilder r514 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r20);
        int r126 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24938);
        r514.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r126, new byte[]{67, -49}));
        r514.append(r414.optString(r95));
        String r515 = r514.toString();
        StringBuilder r127 = new StringBuilder();
        r127.append(this.O0oOoOoO0O0O0O0o0O);
        byte[] r145 = new byte[r13];
        r145 = {x07c2: FILL_ARRAY_DATA  (LINE:1987), data: [-69, 67, -69, 5, -69, 1, -69, 11, -69, 67} // fill-array;
        r127.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9918), r145));
        r127.append(r515);
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16556);
        r127.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[]{-15, -103}));
        byte[] r63 = new byte[r112];
        r63 = {x07d2: FILL_ARRAY_DATA  (LINE:2003), data: [-119, -5, -119, -15, -119, -2} // fill-array;
        r127.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16539), r63));
        byte[] r64 = new byte[r13];
        r64 = {x07da: FILL_ARRAY_DATA  (LINE:2011), data: [-52, -68, 102, 40, 51, 82, 25, -5, 12, -81} // fill-array;
        String r65 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(r64, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27037, r127);
        String r10 = r83.optString(r95);
        if (TextUtils.isEmpty(r10) == false) goto L134;
        r10 = r212.optString(r95);
    L134:
        StringBuilder r516 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r515);
        byte[] r116 = new byte[r13];
        r116 = {x07e4: FILL_ARRAY_DATA  (LINE:2021), data: [-1, -76, -1, -97, -1, -126, -1, -113, -1, -76} // fill-array;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r128 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(r116, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25791), r516, r20), r311.optString(r95), r65, r10);
        r128.O0oOo0OoOo0o0o0o0o();
        r712.add(r128);
        r95 = r95 + 1;
        int r517 = o0OoO0o0Oo0o0o0OoO;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r517, 56, 7, 1, r517) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L144;
        switch((454409828 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1684548300: goto L143;
            case -917771022: goto L143;
            case -712563255: goto L142;
            case -258437050: goto L141;
            case 454409828: goto L140;
            default: goto L138;
        };
    L138:
        int r518 = o0OoO0o0Oo0o0o0OoO + 126;
    L139:
        o0OoO0o0Oo0o0o0OoO = r518 & (-2);
        goto L144
    L140:
        r518 = o0OoO0o0Oo0o0o0OoO + 84;
        goto L139
    L141:
        r518 = ((o0OoO0o0Oo0o0o0OoO + 76) & (-2)) + 4;
        goto L139
    L142:
        r518 = o0OoO0o0Oo0o0o0OoO + 200;
        goto L139
    L143:
        r518 = o0OoO0o0Oo0o0o0OoO + 130;
    L144:
        r112 = 6;
        r13 = 10;
        goto L130
    L146:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r712);
    L112:
        switch(((-496735016) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1236356236: goto L120;
            case -496735016: goto L119;
            case -88787809: goto L118;
            case 887914851: goto L117;
            case 2098478599: goto L116;
            default: goto L113;
        };
    L113:
        int r713 = o0OoO0o0Oo0o0o0OoO;
    L114:
        int r714 = r713 + 98;
    L115:
        o0OoO0o0Oo0o0o0OoO = r714 & (-2);
        goto L122
    L116:
        r714 = o0OoO0o0Oo0o0o0OoO + 2;
        goto L115
    L117:
        r714 = ((o0OoO0o0Oo0o0o0OoO + 170) & (-2)) + 60;
        goto L115
    L118:
        r714 = ((o0OoO0o0Oo0o0o0OoO + 132) & (-2)) + 106;
        goto L115
    L119:
        r714 = o0OoO0o0Oo0o0o0OoO + 40;
        goto L115
    L120:
        r713 = (o0OoO0o0Oo0o0o0OoO + 158) & (-2);
        goto L114
    L121:
        int r715 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11919;
        r37 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r715, new byte[]{-3, 99}).concat(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0O0Oo0O0O0o(r36));
        goto L122
    }

    @Override // com.github.catvod.spider.Cloud
    public String detailContent(List<String> r11) {
        String r1 = r11.get(0);
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27654);
        if (r1.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{-127, 37, -127, 46, -127, 44, -127, 32, -127, 40, -127, 47, -127, 50})) == false) goto L6;
        AwInit.finishActivity();
        AwInit.run(new OoO0O0Oo0o0OoOoO0O(this, r11, 0), 200);
        int r112 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24498;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r112, new byte[0]);
    L6:
        String r113 = r11.get(0);
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30272);
        String[] r114 = r113.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-17, 15, -17, 15}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r12 = oOo0Oo0oO0Oo0O0Oo0(Collections.singletonList(r114[0]));
        StringBuilder r32 = new StringBuilder();
        r32.append(oO0o0O0O0o0o0oOo0o);
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12938;
        r32.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r6, new byte[]{-10, 109}));
        r32.append(r114[1]);
        String r33 = O0O0o0OoOo0oO0oO0o(r32.toString());
        int r62 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16252;
        Matcher r34 = Pattern.compile(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r62, new byte[]{-60, -114, -60, -65, -60, -79, -60, -72, -60, -119, -60, -6, -60, -77, -60, -118, -60, -86, -60, -14, -60, -26, -60, -122, -60, -82, -60, -10, -60, -9, -60, -126, -60, -70, -60, -18, -60, -23, -60, -3, -60, -103, -60, -71, -60, -18, -60, -3}), 32).matcher(r33);
        if (r34.find() == false) goto L10;
        JSONObject r63 = new JSONObject(r34.group(1));
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3991);
        r12.oO0o0o0O0O0oOoOo0o(r63.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r35, new byte[]{-117, -123, 69, -111, 34, -120, -111, 18, -56, -38})));
        StringBuilder r36 = new StringBuilder();
        r36.append(this.O0oOoOoO0O0O0O0o0O);
        int r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19913);
        r36.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r9, new byte[]{116, -77, 58, 39, 29, 74, -114, -12, -57, 102}));
        r36.append(r114[1]);
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16079;
        r36.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{-71, 1}));
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15898;
        r36.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{19, -55, 19, -62, 19, -50}));
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3281);
        r36.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{-52, 127, -26, 73, 115, 98, -71, -29, -36, -93}));
        r12.o0Oo0o0O0o0o0o0O0o(r36.toString());
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22537);
        r12.o0OoOoOo0O0OoOoOo0(oO0o0O0O0o0o0oOo0o(r63.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r37, new byte[]{-81, 64, -81, 69, -81, 75, -81, 93, -81, 69, -81, 74}))));
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19743);
        r12.o0OoO0o0Oo0o0o0OoO(oO0o0O0O0o0o0oOo0o(r63.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r82, new byte[]{-116, 45, -116, 62, -116, 32, -116, 45, -116, 50, -116, 60}))));
        int r38 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8642;
        r12.o0o0o0O0O0OoO0oOo0(r63.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r38, new byte[]{55, -122, -101, -114, 77, -108, 38, -109, -109, 26})));
        int r39 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25897;
        r12.o0o0o0OoOo0o0oO0oO(oO0o0O0O0o0o0oOo0o(r63.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r39, new byte[]{52, 84, 52, 88, 52, 67, 52, 70}))));
        int r53 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13442;
        r12.oO0oO0oOo0oO0oO0Oo(oO0O0O0O0oOoO0O0Oo.o0o0oO0o0O0O0OoOo0(r63.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r53, new byte[]{41, 4, 41, 3, 41, 22, 41, 3, 41, 2, 41, 4}))));
        int r54 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20309;
        r12.oO0o0O0oOoOoO0OoOo(oO0o0O0O0o0o0oOo0o(r63.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r54, new byte[]{-105, -68, 75, -115, 37, -99, 18, -126, 9, 20, 4, -48, -126, 56}))));
        StringBuilder r310 = new StringBuilder();
        r310.append(r114[0]);
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28827);
        r310.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{56, 2}));
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9108);
        r310.append(r63.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{24, -84, -116, 26, 70, 90, -93, 118, 81, -20, -88, -76, -44, 26})));
        r12.o0O0oO0O0oO0O0o0Oo(r310.toString());
    L10:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r12);
    }

    public String homeContent(boolean r2) {
        String r22 = this.o0o0o0oOoO0oOo0OoO;
        if (TextUtils.isEmpty(r22) == false) goto L7;
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5904);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[0]);
    L7:
        return com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(r22);
    }

    public String homeVideoContent() {
        StringBuilder r0 = new StringBuilder();
        r0.append(oO0o0O0O0o0o0oOo0o);
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9708);
        r0.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{99, -54, -79, -102, -40, -112, -20, 8, -10, 77, -5, 48, -3, -5, -2, -79}));
        String r02 = O0O0o0OoOo0oO0oO0o(r0.toString());
        if (TextUtils.isEmpty(r02) == true) goto L5;
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11041);
        Matcher r03 = Pattern.compile(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-106, -6, -106, -53, -106, -59, -106, -52, -106, -3, -106, -114, -106, -54, -106, -52, -106, -63, -106, -59, -106, -36, -106, -38, -106, -11, -106, -37, -106, -127, -106, -105, -106, -23, -106, -57, -106, -99, -106, -98, -106, -19, -106, -53, -106, -99, -106, -104, -106, -126, -106, -32, -106, -62, -106, -105, -106, -126}), 32).matcher(r02);
        int r23 = 0;
        if (r03.find() == true) goto L10;
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21172);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[0]);
    L10:
        JSONObject r12 = new JSONObject(r03.group(1));
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31067);
        JSONArray r4 = r12.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{-4, -107}));
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8284);
        JSONArray r52 = r12.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r6, new byte[]{-47, 81}));
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10284);
        JSONArray r62 = r12.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{-103, -128}));
        int r8 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15458;
        JSONArray r13 = r12.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{-31, -30}));
        ArrayList r72 = new ArrayList();
    L12:
        if (r23 >= r4.length()) goto L28;
        StringBuilder r82 = new StringBuilder();
        int r11 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17736;
        r82.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r11, new byte[]{-52, 42, -52, 40, -52, 113}));
        r82.append(r52.optString(r23));
        String r83 = r82.toString();
        StringBuilder r10 = new StringBuilder();
        r10.append(this.O0oOoOoO0O0O0O0o0O);
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{-71, 32, -36, -18, 110, 46, -73, 70, 91, -65}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4180, r10, r83);
        int r132 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14837);
        r10.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r132, new byte[]{-14, -39}));
        int r112 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28902);
        r10.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r112, new byte[]{93, -85, 93, -96, 93, -84}));
        String r9 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-32, -70, -16, 43, -8, 83, -4, 123, 126, 111}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20446), r10);
        String r102 = r62.optString(r23);
        if (TextUtils.isEmpty(r102) == false) goto L16;
        r102 = r13.optString(r23);
    L16:
        int r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4016;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r113 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(r83.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r14, new byte[]{118, 108, 118, 71, 118, 90, 118, 87, 118, 108, 118, 91, 118, 92, 118, 94, 118, 86})), r4.optString(r23), r9, r102);
        r113.O0oOo0OoOo0o0o0o0o();
        r72.add(r113);
        r23 = r23 + 1;
        if ((((o0OoO0o0Oo0o0o0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L12;
        switch(((-1447841964) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -2136760212: goto L26;
            case -1447841964: goto L25;
            case -1078602678: goto L24;
            case 268267006: goto L23;
            case 1249443903: goto L22;
            default: goto L20;
        };
    L20:
        int r84 = o0OoO0o0Oo0o0o0OoO + 172;
    L21:
        o0OoO0o0Oo0o0o0OoO = r84 & (-2);
        goto L12
    L22:
        r84 = ((o0OoO0o0Oo0o0o0OoO + 232) & (-2)) + 74;
        goto L21
    L23:
        r84 = ((o0OoO0o0Oo0o0o0OoO + 76) & (-2)) + 30;
        goto L21
    L24:
        r84 = ((o0OoO0o0Oo0o0o0OoO + 10) & (-2)) + 130;
        goto L21
    L25:
        r84 = o0OoO0o0Oo0o0o0OoO + 102;
        goto L21
    L26:
        r84 = ((o0OoO0o0Oo0o0o0OoO + 138) & (-2)) + 110;
        goto L21
    L28:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r72);
    L5:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO(oO0o0O0O0o0o0oOo0o));
    }

    @Override // com.github.catvod.spider.Cloud
    public void init(Context r4, String r5) {
        switch((1225097747 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -866569861: goto L9;
            case 1225097747: goto L8;
            case 1533263921: goto L7;
            case 2095886166: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = o0OoO0o0Oo0o0o0OoO + 32;
    L5:
        o0OoO0o0Oo0o0o0OoO = r0 & (-2);
        super.init(r4, r5);
        switch((1342864407 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1894724642: goto L17;
            case 62962716: goto L16;
            case 1342864407: goto L15;
            case 1398701213: goto L14;
            default: goto L12;
        };
    L12:
        int r42 = o0OoO0o0Oo0o0o0OoO + 52;
    L13:
        o0OoO0o0Oo0o0o0OoO = r42 & (-2);
        oO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(oOoO0O0O0o0oOoOoO0)));
        if (TextUtils.isEmpty(oO0O0O0O0oOoO0O0Oo) == true) goto L40;
    L37:
        o0o0o0oOoO0oOo0OoO();
        return;
    L40:
        JSONObject r43 = o0o0oO0o0O0O0OoOo0;     // Catch: Throwable -> L39
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 646;     // Catch: Throwable -> L39
        String r44 = O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r43.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{23, 104, 23, 122, 23, 103, 23, 124, 23, 116})), null, null);     // Catch: Throwable -> L39
        int r52 = r44.length();     // Catch: Throwable -> L39
        int r03 = 0;
    L22:
        if (r03 >= r52) goto L27;
        int r1 = r44.codePointAt(r03);     // Catch: Throwable -> L39
        if (Character.isWhitespace(r1) == false) goto L27;
        r03 = r03 + Character.charCount(r1);     // Catch: Throwable -> L39
    L27:
        if (r52 <= r03) goto L32;
        int r12 = Character.codePointBefore(r44, r52);     // Catch: Throwable -> L39
        if (Character.isWhitespace(r12) == false) goto L32;
        r52 = r52 - Character.charCount(r12);     // Catch: Throwable -> L39
    L32:
        String r45 = r44.substring(r03, r52);     // Catch: Throwable -> L39
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26815);     // Catch: Throwable -> L39
        if (r45.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{-23, -35, -23, -51, -23, -50, -23, -32, -23, -39, -23, -52, -23, -50, -23, -45})) == false) goto L35;
        oO0O0O0O0oOoO0O0Oo = r45;     // Catch: Throwable -> L39
        goto L37
    L35:
        int r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10057;     // Catch: Throwable -> L39
        throw new Throwable(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{-74, -73, -74, -70, -74, -71, -74, -68, -74, -71, -74, -76, -74, -14, -74, -74, -74, -82, -74, -81, -74, -79, -74, -83}));     // Catch: Throwable -> L39
    L14:
        r42 = o0OoO0o0Oo0o0o0OoO + 58;
        goto L13
    L15:
        r42 = o0OoO0o0Oo0o0o0OoO + 190;
        goto L13
    L16:
        r42 = o0OoO0o0Oo0o0o0OoO + 212;
        goto L13
    L17:
        r42 = ((o0OoO0o0Oo0o0o0OoO + 190) & (-2)) + 220;
        goto L13
    L6:
        r0 = o0OoO0o0Oo0o0o0OoO + 56;
        goto L5
    L7:
        r0 = ((o0OoO0o0Oo0o0o0OoO + 138) & (-2)) + 52;
        goto L5
    L8:
        r0 = o0OoO0o0Oo0o0o0OoO + 88;
        goto L5
    L9:
        r0 = o0OoO0o0Oo0o0o0OoO + 92;
        goto L5
    }

    public String searchContent(String r13, boolean r14) {
        StringBuilder r142 = new StringBuilder();
        r142.append(oO0o0O0O0o0o0oOo0o);
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14589;
        r142.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{-63, 112, -63, 45, -63, 56, -63, 61, -63, 41, -63, 57, -63, 49, -63, 103, -63, 38, -63, 107}));
        r142.append(oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r13));
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8937;
        r142.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{29, 69, 14, -59, 7, 33, -125, -36, -63, -77, -32, -42, -16, 83, -8, 87, 124, 114, -66, 106, 95, 98, 47, -66, -105, -16}));
        String r132 = O0O0o0OoOo0oO0oO0o(r142.toString());
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31525);
        Matcher r133 = Pattern.compile(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{-125, -125, 65, -127, -96, -107, -48, 17, -24, 97, 116, 48, 58, 124, -99, 98, 78, -30, -89, 51, -45, -61, -23, -72, 116, -76, 58, 7, 29, 16, 14, -96, -121, 18, 67, -44, -95, -7, -48, -63, -24, 40, 116, 65, 58, 51, -99, 36, 78, -72, 39, 31, -109, -36, 73, -7, 36, -45}), 32).matcher(r132);
        int r03 = 0;
        if (r133.find() == true) goto L6;
        int r143 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13424;
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r143, new byte[0]);
    L6:
        JSONObject r144 = new JSONObject(r133.group(1));
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31998;
        JSONObject r145 = r144.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-91, 90}));
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9355;
        JSONArray r15 = r145.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{49, 101, 49, 121, 49, 103, 49, 126, 49, 112}));
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9181;
        JSONArray r3 = r145.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{-128, 111}));
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31958;
        JSONArray r43 = r145.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r42, new byte[]{-45, -123, -45, -104, -45, -97, -45, -115}));
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4339;
        JSONArray r146 = r145.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-11, 101}));
        ArrayList r5 = new ArrayList();
    L8:
        if (r03 >= r15.length()) goto L11;
        StringBuilder r62 = new StringBuilder();
        r62.append(r146.optString(r03));
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31197);
        r62.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{38, -100}));
        r62.append(r3.optString(r03));
        String r63 = r62.toString();
        StringBuilder r7 = new StringBuilder();
        r7.append(this.O0oOoOoO0O0O0O0o0O);
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{66, 53, 66, 114, 66, 117, 66, 126, 66, 49}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28439, r7, r63);
        int r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26499;
        r7.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r9, new byte[]{-43, -68}));
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20759;
        r7.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{102, 26, 102, 17, 102, 29}));
        String r72 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-18, 27, -9, 123, -5, -5, -3, -81, -2, -123}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25286), r7);
        String r83 = r43.optString(r03);
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22972);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r92 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(r63.concat(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r11, new byte[]{13, -18, 6, -84, -125, 5, -63, -46, 96, -124, 48, 30, 24, 83, 12, 122, 6, 127, -125, 101, -63, -21})), r15.optString(r03), r72, r83);
        r92.O0oOo0OoOo0o0o0o0o();
        r5.add(r92);
        r03 = r03 + 1;
        goto L8
    L11:
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r5);
    }
}
