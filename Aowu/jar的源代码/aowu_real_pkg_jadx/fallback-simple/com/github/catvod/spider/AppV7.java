package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class AppV7 extends Spider {
    public static int oOoO0O0O0o0oOoOoO0 = 355299700;
    public JSONObject O0O0o0OoOo0oO0oO0o;
    public String O0OoO0OoOoOo0oO0oO;
    public String O0o0oOoOo0oOoO0o0O;
    public final HashMap O0oOoOoO0O0O0O0o0O;
    public JSONObject o0o0o0oOoO0oOo0OoO;
    public byte[] o0o0oO0o0O0O0OoOo0;
    public byte[] oO0o0O0O0o0o0oOo0o;

    public AppV7() {
        this.O0oOoOoO0O0O0O0o0O = new HashMap();
        this.o0o0o0oOoO0oOo0OoO = new JSONObject();
        this.O0O0o0OoOo0oO0oO0o = new JSONObject();
    }

    public static int O0o0oOoOo0oOoO0o0O(JSONObject r5) {
        int r0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3247;
        String r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-52, 27, -26, 69, -13, 119});
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20297;
        String r03 = r5.optString(r02, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r1, new byte[0])).toLowerCase();
        int r12 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14731;
        if (r03.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r12, new byte[]{54, 74, 54, 9, 54, 87, 54, 17, 54, 92})) == true) goto L16;
        int r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-15237);
        if (r03.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r4, new byte[]{-50, 14, -50, 76, -50, 82, -50, 23})) == true) goto L18;
        int r04 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-1608);
        String r05 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r04, new byte[]{111, -71, 111, -74, 111, -70, 111, -78});
        int r13 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22377;
        String r52 = r5.optString(r05, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r13, new byte[0])).toLowerCase();
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4908);
        if (r52.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{56, -121, 28, 50})) == false) goto L10;
        return 0;
    L10:
        int r14 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19295;
        if (r52.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r14, new byte[]{-10, 40, -10, 112})) == false) goto L14;
        return 1;
    L14:
        return 2;
    L18:
        return 3;
    L16:
        return 3;
    }

    public final String O0OoO0OoOoOo0oO0oO(String r5) {
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24686;     // Catch: Throwable -> L8
        if (r5.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r1, new byte[]{-65, 6})) == true) goto L6;
        String r52 = r5.trim();     // Catch: Throwable -> L8
        int r12 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-4527);     // Catch: Throwable -> L8
        String r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{60, -110, 30, 9, -113, 76, -57, -24, 99, -8});     // Catch: Throwable -> L8
        JSONObject r13 = new JSONObject();     // Catch: Throwable -> L8
        int r3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1484;     // Catch: Throwable -> L8
        byte[] r53 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(r52, r0, r13.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r3, new byte[]{-98, 119, -98, 123, -98, 123, -98, 116, -98, 126, -98, 124}), this.O0o0oOoOo0oOoO0o0O));     // Catch: Throwable -> L8
        Charset r2 = StandardCharsets.UTF_8;     // Catch: Throwable -> L8
        r5 = new String(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(new String(r53, r2)), r2);     // Catch: Throwable -> L8
    L6:
        JSONObject r02 = new JSONObject(r5);     // Catch: Throwable -> L8
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22815;     // Catch: Throwable -> L8
        return r02.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r14, new byte[]{-42, -106, 107, 3, 53, -44}));
    L8:
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7018);
        return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r03, new byte[0]);
    }

    public String categoryContent(String r7, String r8, boolean r9, HashMap<String, String> r10) {
        JSONObject r92 = new JSONObject();
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21637);
        r92.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-76, 83, 90, 118}), Integer.parseInt(r8));
        int r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30596;
        r92.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{90, -12, 45, 41, 22, -60}), Integer.parseInt(r7));
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 2046;
        String r83 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{-104, -82, -52, 10, 102, 82, 51, 106, 25, -1});
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-30997);
        String r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r03, new byte[]{-84, 86, -84, 88, -84, 86, -84, 69, -84, 66});
        int r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 6725;
        r92.put(r83, com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r04, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r2, new byte[0]), r10));
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1652;
        String r05 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r22, new byte[]{-19, -54, -19, -40, -19, -52, -19, -55});
        int r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4182;
        String r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{-69, 111, 93, -11, 46, -90, -105, 0});
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23602;
        r92.put(r05, com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r23, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r5, new byte[0]), r10));
        int r06 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25814);
        String r07 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r06, new byte[]{51, -93, 51, -81, 51, -93, 51, -85});
        int r42 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5096);
        String r24 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r42, new byte[]{32, 127, 32, 115, 32, 127, 32, 119});
        int r43 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31244;
        r92.put(r07, com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r24, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r43, new byte[0]), r10));
        int r25 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-28793);
        String r08 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r25, new byte[]{103, 125, 103, 97, 103, 101, 103, 118});
        int r26 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-23350);
        String r27 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r26, new byte[]{-52, 41, -52, 52, -52, 51, -52, 33});
        int r44 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24346;
        r92.put(r08, com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r27, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r44, new byte[0]), r10));
        int r09 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22253);
        String r010 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r09, new byte[]{93, 122, 46, -8, -105, 33, 75, -57, -91, -93});
        int r28 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1828;
        String r72 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r28, new byte[]{-62, -49, -31, 34, 112, -52, 56, 49, -100, 88});
        int r29 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14766;
        r92.put(r010, com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r72, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r29, new byte[]{48, -37, 78, 93}), r10));
        int r73 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-21070);
        JSONObject r74 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r73, new byte[]{53, 76, 53, 82, 53, 92, 53, 92, 53, 81, 53, 96, 53, 80, 53, 84, 53, 65, 53, 71}), r92);
        int r93 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24678;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(r74.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r93, new byte[]{-75, 94, -75, 91, -75, 78, -75, 91}))));
    }

    public String detailContent(List<String> r17) {
        this.o0o0o0oOoO0oOo0OoO = new JSONObject();
        JSONObject r1 = new JSONObject(this.O0O0o0OoOo0oO0oO0o.toString());
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14582);
        String r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{115, 30, -71, -33});
        int r42 = 0;
        r1.put(r3, Integer.parseInt(r17.get(0)));
        int r6 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15816;
        JSONObject r12 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{-77, -102, -39, -97, 108, -97, -74, 24, 91, 81, -83, -64, -42, -85, -21, 2, -11, -57, 122, -72, 61, 5, -98, -38}), r1);
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 5094;
        JSONObject r13 = r12.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r62, new byte[]{-58, 57, -58, 60, -58, 41, -58, 60}));
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15327);
        JSONObject r14 = r13.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{89, -105, 44, -97, -106, 28, 75, 99, -91, -9, 82, -95, -87, 1, -44, -36}));
        if (r14 != null) goto L6;
        int r15 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27383;
        return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r15, new byte[0]);
    L6:
        oO0O0O0O0oOoO0O0Oo r52 = new oO0O0O0O0oOoO0O0Oo();
        int r8 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25938;
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(r52, r14.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r8, new byte[]{-62, 61, -62, 37, -62, 45, -62, 23, -62, 38, -62, 42})));
        int r7 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8854);
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(r52, r14.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r7, new byte[]{-17, 58, -17, 35, -17, 40, -17, 19, -17, 34, -17, 45, -17, 33, -17, 41})));
        int r72 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15723;
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(r52, r14.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r72, new byte[]{-14, -5, -14, -30, -14, -23, -14, -46, -14, -3, -14, -28, -14, -18})));
        int r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15477;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(r52, r14.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r82, new byte[]{-49, -25, -49, -2, -49, -11, -49, -50, -49, -11, -49, -8, -49, -29, -49, -12, -49, -14, -49, -27, -49, -2, -49, -29})));
        int r73 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-8682);
        String r74 = r14.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r73, new byte[]{20, 64, 20, 89, 20, 82, 20, 105, 20, 85, 20, 90, 20, 87, 20, 69, 20, 69}));
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) goto L10;
        r52.oO0O0O0O0oOoO0O0Oo(r74);
    L10:
        int r75 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1064;
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(r52, r14.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r75, new byte[]{87, -123, 87, -99, 87, -107, 87, -81, 87, -114, 87, -109, 87, -108, 87, -122})));
        int r76 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32427);
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0(r52, r14.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r76, new byte[]{-51, -67, -51, -92, -51, -81, -51, -108, -51, -86, -51, -71, -51, -82, -51, -86})));
        int r77 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13841;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(r52, r14.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r77, new byte[]{23, -40, 23, -64, 23, -56, 23, -14, 23, -40, 23, -50, 23, -59, 23, -56, 23, -44, 23, -52, 23, -41})));
        int r63 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5140;
        String r64 = r14.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r63, new byte[]{63, -103, 63, -127, 63, -119, 63, -77, 63, -118, 63, -119, 63, -99, 63, -121, 63, -107}));
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() != 0) goto L14;
        r52.o0OoO0o0Oo0o0o0OoO(r64);
    L14:
        int r78 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-17306);
        String r65 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r78, new byte[]{-106, -12, -106, -19, -106, -26, -106, -35, -106, -31, -106, -19, -106, -20, -106, -10, -106, -25, -106, -20, -106, -10});
        int r83 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 15245;
        String r66 = r14.optString(r65, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r83, new byte[0]));
        int r84 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-31555);
        String r79 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r84, new byte[]{2, 65, 2, 8, 2, 7, 2, 23, 2, 19, 2, 89});
        int r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 12942;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(r52, r66.replace(r79, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r9, new byte[0])));
        int r710 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24677);
        JSONArray r16 = r14.getJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r710, new byte[]{-50, 17, -25, 92, 115, -3, 57, -109, 28, -109, 14, 1, 7, 85, -125, -61, 65, -71, 32, -114, -112, 7, 72, 81, -92, 67, 82, 126, 41, 107, 20, -30, -118, 56, -59, 69, -30, -30}));
        ArrayList r67 = new ArrayList();
        int r711 = 0;
    L16:
        if (r711 >= r16.length()) goto L28;
        r67.add(r16.getJSONObject(r711));
        r711 = r711 + 1;
        int r92 = oOoO0O0O0o0oOoOoO0;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r92, 72, 7, 1, r92) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L16;
        switch((1540920823 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o())) {
            case -1849637202: goto L27;
            case -145777978: goto L26;
            case -68313674: goto L25;
            case 590605942: goto L24;
            case 1540920823: goto L23;
            default: goto L21;
        };
    L21:
        int r85 = oOoO0O0O0o0oOoOoO0 + 154;
    L22:
        oOoO0O0O0o0oOoOoO0 = r85 & (-2);
        goto L16
    L23:
        r85 = oOoO0O0O0o0oOoOoO0 + 184;
        goto L22
    L24:
        r85 = oOoO0O0O0o0oOoOoO0 + 212;
        goto L22
    L25:
        r85 = ((oOoO0O0O0o0oOoOoO0 + 242) & (-2)) + 26;
        goto L22
    L26:
        r85 = oOoO0O0O0o0oOoOoO0 + 250;
        goto L22
    L27:
        r85 = oOoO0O0O0o0oOoOoO0 + 186;
        goto L22
    L28:
        Collections.sort(r67, new oO0o0O0O0o0o0oOo0o(this));
        ArrayList r18 = new ArrayList();
        ArrayList r712 = new ArrayList();
        int r86 = r67.size();
    L30:
        if (r42 >= r86) goto L43;
        Object r10 = r67.get(r42);
        r42 = r42 + 1;
        JSONObject r102 = (JSONObject) r10;
        int r122 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7685;
        String r11 = r102.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r122, new byte[]{111, 71, -73, -11, -37, -89, -19, -128}));
        JSONObject r123 = new JSONObject();
        int r142 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 22604;
        String r132 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r142, new byte[]{-39, 16, -39, 19});
        int r152 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 17024;
        r123.put(r132, r102.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r152, new byte[]{91, -23, 91, -8, 91, -21, 91, -22, 91, -4, 91, -58, 91, -8, 91, -23, 91, -16})));
        int r143 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26331;
        String r133 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r143, new byte[]{13, 92, -122, -17, -61, 60});
        int r144 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22129;
        r123.put(r133, r102.optBoolean(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r144, new byte[]{-73, 107, -73, 119, -73, 120, -73, 127, -73, 107, -73, 84, -73, 120, -73, 104, -73, 116, -73, 116, -73, 97, -73, 90, -73, 99, -73, 115, -73, 105})));
        int r93 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5142;
        String r94 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r93, new byte[]{121, 66, 60, -15});
        int r145 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 1899;
        r123.put(r94, r102.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r145, new byte[]{13, -17, 6, -90, -125, 0, 65, -44, -96, -67, -48, 30, -24, 69})));
        int r95 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26096;
        String r96 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r95, new byte[]{-100, -60, -100, -61});
        int r146 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-21843);
        r123.put(r96, r102.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r146, new byte[]{-30, -86, 113, 11, 56, -42, -100, 60})));
        int r97 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12479;
        String r98 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r97, new byte[]{-62, 41, -31, 78});
        int r134 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1127);
        r123.put(r98, r102.optBoolean(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r134, new byte[]{53, -51, 53, -35, 53, -51, 53, -51, 53, -36, 53, -25, 53, -56, 53, -33, 53, -42, 53, -58, 53, -46, 53, -62})));
        this.o0o0o0oOoO0oOo0OoO.put(r11, r123);
        r18.add(r11);
        int r112 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14354;
        r712.add(r102.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r112, new byte[]{31, -60, 31, -62, 31, -33})));
        oOoO0O0O0o0oOoOoO0 = 30;
        if ((46 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L30;
        int r99 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-451579622);
        if (r99 != (-1980221205)) goto L36;
        int r910 = oOoO0O0O0o0oOoOoO0 + 112;
    L39:
        oOoO0O0O0o0oOoOoO0 = r910 & (-2);
        goto L30
    L36:
        if (r99 == (-637940399)) goto L41;
        if (r99 == (-451579622)) goto L40;
        r910 = oOoO0O0O0o0oOoOoO0 + 144;
        goto L39
    L40:
        r910 = oOoO0O0O0o0oOoOoO0 + 236;
        goto L39
    L41:
        r910 = ((oOoO0O0O0o0oOoOoO0 + 84) & (-2)) + 230;
        goto L39
    L43:
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17138);
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r52, TextUtils.join(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r32, new byte[]{71, -52, 71, -52, 71, -52}), r18));
        int r19 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24617;
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0O0oO0O0oO0O0o0Oo(r52, TextUtils.join(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r19, new byte[]{49, 30, 49, 31, 49, 28}), r712));
        return com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(r52);
    }

    public String homeContent(boolean r20) {
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5834);
        JSONObject r0 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-40, 41, 108, 66, 54, 103}), new JSONObject());
        int r12 = 8;
        int r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9733;
        JSONArray r02 = r0.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r4, new byte[]{47, -2, 47, -6, 47, -20, 47, -8}));
        ArrayList r3 = new ArrayList();
        LinkedHashMap r42 = new LinkedHashMap();
        ArrayList r5 = new ArrayList();
        int r7 = 4;
        int r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3618);
        r5.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r9, new byte[]{-42, -18, -44, 95})));
        int r92 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5233);
        r5.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r92, new byte[]{110, -117, 121, 103})));
        int r93 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12722);
        r5.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r93, new byte[]{-22, -95, -46, 42})));
        int r94 = 10;
        int r8 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22469;
        String r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r8, new byte[]{-60, -103, -60, -124, -60, -110, -60, -109, -60, -124});
        int r10 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13400);
        O0o0oOoOo0oOoO0o0O r6 = new O0o0oOoOo0oOoO0o0O(r82, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r10, new byte[]{125, -52, 125, -47, 125, -57, 125, -58, 125, -47}), r5);
        String r52 = null;
        if (r02 == null) goto L68;
        int r102 = 0;
    L6:
        if (r102 >= r02.length()) goto L68;
        JSONObject r11 = r02.getJSONObject(r102);
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-17409);
        String r122 = r11.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r13, new byte[]{-71, 47, -71, 35, -71, 41, -71, 61, -71, 0, -71, 55, -71, 57}));
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 8323;
        String r132 = r11.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r14, new byte[]{-10, 32, -5, 83, 125, -27, 62, -81, -97, 58, -49, -36, -25, -72, 115, -127, -71, -109}));
        byte[] r15 = new byte[r7];
        r15 = {x030a: FILL_ARRAY_DATA  (LINE:779), data: [127, 16, 109, 72} // fill-array;
        boolean r142 = r132.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-30919), r15));
        int r152 = 2;
        if (r142 == true) goto L10;
        r3.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r122, r132, r52));
        ArrayList r133 = new ArrayList();
        r133.add(r6);
        String r202 = r52;
        int r143 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5327);
        JSONObject r53 = r11.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r143, new byte[]{117, 64, 117, 76, 117, 70, 117, 82, 117, 111, 117, 84, 117, 74, 117, 71, 117, 89, 117, 83, 117, 90}));
        if (r53 == null) goto L56;
        Iterator<String> r112 = r53.keys();
    L27:
        if (r112.hasNext() == false) goto L56;
        String r144 = r112.next();
        byte[] r72 = new byte[r94];
        r72 = {x0320: FILL_ARRAY_DATA  (LINE:801), data: [19, 65, 19, 78, 19, 67, 19, 81, 19, 81} // fill-array;
        if (r144.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20002, r72)) == true) goto L38;
        byte[] r73 = new byte[r12];
        r73 = {x032a: FILL_ARRAY_DATA  (LINE:811), data: [-126, 101, -126, 104, -126, 103, -126, 110} // fill-array;
        if (r144.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17172), r73)) == true) goto L38;
        byte[] r74 = new byte[r12];
        r74 = {x0332: FILL_ARRAY_DATA  (LINE:819), data: [-45, 5, -45, 23, -45, 3, -45, 6} // fill-array;
        if (r144.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-16440), r74)) == true) goto L38;
        byte[] r75 = new byte[r12];
        r75 = {x033a: FILL_ARRAY_DATA  (LINE:827), data: [-123, -85, 66, -116, -95, 21, 80, -56} // fill-array;
        if (r144.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5097, r75)) == true) goto L38;
        JSONArray r18 = r02;
    L46:
        if ((((oOoO0O0O0o0oOoOoO0 + 1) % 2) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) == 0) goto L48;
    L51:
        r02 = r18;
        r12 = 8;
        r94 = 10;
        r152 = 2;
        goto L27
    L48:
        switch((3531438 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o())) {
            case -2044539588: goto L55;
            case -1591718842: goto L54;
            case 3531438: goto L53;
            case 2064784862: goto L52;
            default: goto L49;
        };
    L49:
        int r03 = oOoO0O0O0o0oOoOoO0 + 212;
    L50:
        oOoO0O0O0o0oOoOoO0 = r03 & (-2);
        goto L51
    L52:
        r03 = ((oOoO0O0O0o0oOoOoO0 + 60) & (-2)) + 78;
        goto L50
    L53:
        r03 = oOoO0O0O0o0oOoOoO0 + 26;
        goto L50
    L54:
        r03 = oOoO0O0O0o0oOoOoO0 + 86;
        goto L50
    L55:
        r03 = oOoO0O0O0o0oOoOoO0 + 96;
    L38:
        String r76 = r53.optString(r144);
        if (TextUtils.isEmpty(r76) == true) goto L27;
        ArrayList r83 = new ArrayList();
        byte[] r16 = new byte[r152];
        r16 = {x0342: FILL_ARRAY_DATA  (LINE:835), data: [6, -96} // fill-array;
        String[] r17 = r76.split(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-14593), r16));
        int r77 = r17.length;
        int r95 = 0;
    L42:
        if (r95 >= r77) goto L44;
        String r153 = r17[r95];
        JSONArray r182 = r02;
        r83.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r153, r153));
        r95 = r95 + 1;
        r02 = r182;
        goto L42
    L44:
        r18 = r02;
        O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(r144, r144, r83, r133);
    L56:
        JSONArray r183 = r02;
        r42.put(r122, r133);
    L57:
        r102 = r102 + 1;
        oOoO0O0O0o0oOoOoO0 = 16;
        if ((36 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) != 0) goto L67;
        int r04 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 99996442;
        if (r04 != 99996442) goto L62;
        int r05 = oOoO0O0O0o0oOoOoO0 + 10;
    L64:
        oOoO0O0O0o0oOoOoO0 = r05 & (-2);
        goto L67
    L62:
        if (r04 == 173738531) goto L65;
        r05 = oOoO0O0O0o0oOoOoO0 + 208;
        goto L64
    L65:
        r05 = oOoO0O0O0o0oOoOoO0 + 42;
    L67:
        r52 = r202;
        r02 = r183;
        r12 = 8;
        r7 = 4;
        r94 = 10;
        goto L6
    L10:
        if ((((oOoO0O0O0o0oOoOoO0 + 1) % 2) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L19;
        int r113 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-377397292);
        if (r113 != (-377397292)) goto L14;
        int r114 = oOoO0O0O0o0oOoOoO0 + 150;
    L18:
        oOoO0O0O0o0oOoOoO0 = r114 & (-2);
        goto L19
    L14:
        if (r113 != 1286983575) goto L16;
        r114 = ((oOoO0O0O0o0oOoOoO0 + 212) & (-2)) + 212;
        goto L18
    L16:
        if (r113 == 1445588528) goto L20;
        r114 = oOoO0O0O0o0oOoOoO0 + 242;
        goto L18
    L20:
        r114 = oOoO0O0O0o0oOoOoO0 + 186;
    L19:
        r183 = r02;
        r202 = r52;
    L68:
        String r203 = r52;
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) goto L72;
        return r203;
    L72:
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r3, r42);
    }

    public String homeVideoContent() {
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23405);
        String r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r1, new byte[]{126, 123, 126, 105, 126, 101, 126, 97, 126, 82, 126, 122, 126, 102, 126, 106, 126, 100, 126, 111, 126, 92, 126, 110, 126, 108, 126, 119, 126, 115});
        JSONObject r12 = new JSONObject();
        int r3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15093;
        JSONObject r02 = o0OoO0oO0oOoO0O0oO(r0, r12.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r3, new byte[]{-45, 58, -45, 54}), 1));
        int r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 22645;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(r02.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r2, new byte[]{-79, 114, -79, 118, -79, 96, -79, 116}))));
    }

    public void init(Context r14, String r15) {
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 2005629776;
        if (r0 == 569172946) goto L8;
        if (r0 == 2005629776) goto L7;
        int r02 = oOoO0O0O0o0oOoOoO0 + 200;
    L6:
        oOoO0O0O0o0oOoOoO0 = r02 & (-2);
        super.init(r14, r15);
        switch(((-2068391494) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o())) {
            case -2134095990: goto L16;
            case -2068391494: goto L15;
            case 291442942: goto L14;
            case 1021585806: goto L13;
            default: goto L11;
        };
    L11:
        int r1 = oOoO0O0O0o0oOoOoO0 + 148;
    L12:
        oOoO0O0O0o0oOoOoO0 = r1 & (-2);
        JSONObject r142 = new JSONObject(new String(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(r15))));
        switch(((-1509838196) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1629217714: goto L25;
            case -1509838196: goto L24;
            case 1002785704: goto L23;
            case 1307554175: goto L22;
            case 1937221872: goto L21;
            default: goto L19;
        };
    L19:
        int r152 = oOoO0O0O0o0oOoOoO0 + 118;
    L20:
        oOoO0O0O0o0oOoOoO0 = r152 & (-2);
        this.O0OoO0OoOoOo0oO0oO = r142.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22808, new byte[]{106, 17, 106, 23, 106, 8, 106, 14}));
        byte[] r153 = {127, 84, 127, 89, 127, 90};
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15571);
        switch(((-1041456179) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o())) {
            case -1429992694: goto L34;
            case -1041456179: goto L33;
            case 319786501: goto L32;
            case 1820797732: goto L31;
            case 2023148209: goto L30;
            default: goto L28;
        };
    L28:
        int r4 = oOoO0O0O0o0oOoOoO0 + 206;
    L29:
        oOoO0O0O0o0oOoOoO0 = r4 & (-2);
        this.O0o0oOoOo0oOoO0o0O = r142.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r2, r153));
        int r154 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 1397362505;
        if (r154 == (-1824933085)) goto L41;
        if (r154 == 1397362505) goto L40;
        int r155 = oOoO0O0O0o0oOoOoO0 + 112;
    L39:
        oOoO0O0O0o0oOoOoO0 = r155 & (-2);
        JSONObject r156 = r142.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10189), new byte[]{66, 56, 66, 52, 66, 51, 66, 55, 66, 49, 66, 39, 66, 37}));
        byte[] r22 = {40, -46, 40, -41, 40, -62, 40, -41};
        switch((222786531 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o())) {
            case -1818464319: goto L50;
            case -240552367: goto L49;
            case 222786531: goto L48;
            case 733854292: goto L47;
            case 1248753753: goto L46;
            default: goto L44;
        };
    L44:
        int r42 = oOoO0O0O0o0oOoOoO0 + 144;
    L45:
        oOoO0O0O0o0oOoOoO0 = r42 & (-2);
        int r43 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 19389;
        int r6 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1885492045;
        if (r6 != (-1010544664)) goto L54;
        int r62 = oOoO0O0O0o0oOoOoO0 + 100;
    L57:
        oOoO0O0O0o0oOoOoO0 = r62 & (-2);
        this.O0O0o0OoOo0oO0oO0o = r142.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r43, r22));
        byte[] r23 = {-79, 51, -79, 30, -79, 28, -79, 7, -79, 17, -79, 27, -79, 2, -79, 90, -79, 44, -79, 0, -79, 10, -79, 30};
        int r44 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25707;
        switch(((-1622815083) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1622815083: goto L69;
            case -1452572651: goto L68;
            case -101589626: goto L67;
            case 1207911252: goto L66;
            case 1319639456: goto L65;
            default: goto L63;
        };
    L63:
        int r63 = oOoO0O0O0o0oOoOoO0 + 254;
    L64:
        oOoO0O0O0o0oOoOoO0 = r63 & (-2);
        String r24 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r44, r23);
        String r45 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32658, new byte[]{66, -123, 66, -108, 66, -119, 66, -123, 66, -34, 66, -127, 66, -99, 66, -112, 66, -104, 66, -97});
        switch((1329563805 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1611347688: goto L78;
            case -708218189: goto L77;
            case -648942837: goto L76;
            case -394648387: goto L75;
            case 1329563805: goto L74;
            default: goto L72;
        };
    L72:
        int r64 = oOoO0O0O0o0oOoOoO0 + 46;
    L73:
        oOoO0O0O0o0oOoOoO0 = r64 & (-2);
        HashMap r65 = this.O0oOoOoO0O0O0O0o0O;
        r65.put(r24, r45);
        if (r156 == null) goto L97;
        Iterator<String> r46 = r156.keys();
    L83:
        if (r46.hasNext() == false) goto L97;
        String r7 = r46.next();
        String r8 = r156.optString(r7);
        if (r7.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31060, new byte[]{-56, 88, -56, 79, -56, 83, -56, 86, -56, 94, -56, 23, -56, 78, -56, 83, -56, 87, -56, 95})) == false) goto L88;
        this.oO0o0O0O0o0o0oOo0o = r8.getBytes();
    L88:
        if (r7.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-19324), new byte[]{64, 78, 64, 84, 64, 17, 64, 84, 64, 94})) == false) goto L96;
        this.o0o0oO0o0O0O0OoOo0 = r8.getBytes();
        String r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7663, new byte[]{-38, 41, -38, 56, -38, 35, -38, 23, -38, 56, -38, 41, -38, 60, -38, 32})));
        if (r9 != null) goto L95;
        StringBuilder r92 = new StringBuilder();
        r92.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18066), new byte[]{-103, -32, -103, -86, -103, -84, -103, -72, -103, -86, -103, -27, -103, -88, -103, -72, -103, -73, -103, -23, -103, -69, -103, -70}));
        r92.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(22));
        r92.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20057, new byte[]{-27, 100, -27, 100, -27, 118}));
        r92.append(r8);
        r92.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13506), new byte[]{81, 25}));
        r92.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(22));
        r92.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16398, new byte[]{-53, 79, -27, -124, -14, -13, 121, 12, -68, -42, -34, 40, 111, 72, 55, -72, -101, -86, 77, -107, -90, -103}));
        r9 = r92.toString();
        String r10 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30527), new byte[]{-10, 98, -10, 114, -10, 106, -10, 95, -10, 119, -10, 103, -10, 113, -10, 108})));
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() != 0) goto L95;
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(r10, r9);
    L95:
        this.O0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17067, new byte[]{13, -45, 13, -62, 13, -39, 13, -19, 13, -62, 13, -45, 13, -58, 13, -38}), r9);
    L96:
        r65.put(r7, r8);
    L97:
        String r143 = r142.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-23739), new byte[]{-43, -93, -43, -72, -43, -90, -43, -74}));
    L101:
        e = move-exception;
        e.printStackTrace();
        return;
    L99:
        switch((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1610068871)) {
            case -1091870089: goto L107;
            case -904387206: goto L106;
            case 649226796: goto L105;
            case 1593835755: goto L104;
            case 1610068871: goto L103;
            default: goto L100;
        };     // Catch: Exception -> L101
    L100:
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 130) & (-2);     // Catch: Exception -> L101
    L108:
        String r144 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(r143, oOo0Oo0oO0Oo0O0Oo0());     // Catch: Exception -> L101
        switch((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1820001200)) {
            case -949804059: goto L115;
            case -313064805: goto L114;
            case 359922333: goto L113;
            case 689731903: goto L115;
            case 1820001200: goto L111;
            default: goto L110;
        };     // Catch: Exception -> L101
    L110:
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 8) & (-2);     // Catch: Exception -> L101
    L116:
        String r145 = r144.trim();     // Catch: Exception -> L101
        int r157 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-268811275);     // Catch: Exception -> L101
        if (r157 != (-1077838590)) goto L119;
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 186) & (-2);     // Catch: Exception -> L101
    L125:
        byte[] r146 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(r145, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26288), new byte[]{-59, -48, -59, -64, -59, -61, -59, -60, -59, -126}), new JSONObject().put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 2105, new byte[]{88, 66, 44, 126, 22, 101, -117, 103, -59, -20, 98, -84}), this.O0o0oOoOo0oOoO0o0O));     // Catch: Exception -> L101
        Charset r25 = StandardCharsets.UTF_8;     // Catch: Exception -> L101
        JSONArray r158 = new JSONArray(new String(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(new String(r146, r25)), r25));     // Catch: Exception -> L101
        URI r147 = new URI(this.O0OoO0OoOoOo0oO0oO);     // Catch: Exception -> L101
        int r12 = 0;
    L127:
        if (r12 >= r158.length()) goto L155;
        String r26 = r158.optString(r12) + r147.getPath();     // Catch: Exception -> L101
        StringBuilder r47 = new StringBuilder();     // Catch: Exception -> L139
        r47.append(r26);     // Catch: Exception -> L139
        r47.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 19205, new byte[]{66, 111, 66, 55, 66, 117, 66, 108, 66, 37, 66, 38, 66, 50, 66, 50, 66, 41, 66, 61, 66, 37, 66, 57, 66, 19, 66, 36, 66, 32, 66, 41, 66, 63}));     // Catch: Exception -> L139
        com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O r48 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(r47.toString(), null, Collections.singletonMap(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14759), new byte[]{-96, -86, -48, 28, 104, 82, -76, 105, 90, 32, -83, 103, -42, -28, -21, 36, -11, -50, -6, -92}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27967), new byte[]{-10, 60, -10, 25, -10, 10, -10, 12, -10, 87, -10, 75, -10, 86, -10, 73, -10, 73, -10, 88, -10, 80, -10, 28, -10, 25, -10, 10, -10, 12, -10, 66, -10, 17, -10, 23, -10, 81})));     // Catch: Exception -> L139
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) goto L133;
    L131:
        int r49 = 0;
    L136:
        if (r49 != 200) goto L141;
        this.O0OoO0OoOoOo0oO0oO = r26;     // Catch: Exception -> L139
    L154:
        return;
    L141:
        r12 = r12 + 1;
        goto L127
    L133:
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0) goto L131;
        r49 = r48.o0OoO0oO0oOoO0O0oO;     // Catch: Exception -> L139
    L139:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L101
        goto L141
    L155:
        return;
    L119:
        if (r157 == (-399886148)) goto L123;
        if (r157 == (-268811275)) goto L122;
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 202) & (-2);     // Catch: Exception -> L101
        goto L125
    L122:
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 240) & (-2);     // Catch: Exception -> L101
        goto L125
    L123:
        oOoO0O0O0o0oOoOoO0 = (((oOoO0O0O0o0oOoOoO0 + 46) & (-2)) + 46) & (-2);     // Catch: Exception -> L101
        goto L125
    L111:
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 110) & (-2);     // Catch: Exception -> L101
        goto L116
    L113:
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 158) & (-2);     // Catch: Exception -> L101
        goto L116
    L114:
        oOoO0O0O0o0oOoOoO0 = (((oOoO0O0O0o0oOoOoO0 + 160) & (-2)) + 226) & (-2);     // Catch: Exception -> L101
        goto L116
    L115:
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 200) & (-2);     // Catch: Exception -> L101
        goto L116
    L103:
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 38) & (-2);     // Catch: Exception -> L101
        goto L108
    L104:
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 114) & (-2);     // Catch: Exception -> L101
        goto L108
    L105:
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 150) & (-2);     // Catch: Exception -> L101
        goto L108
    L106:
        oOoO0O0O0o0oOoOoO0 = (((oOoO0O0O0o0oOoOoO0 + 112) & (-2)) + 68) & (-2);     // Catch: Exception -> L101
        goto L108
    L107:
        oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 136) & (-2);     // Catch: Exception -> L101
        goto L108
    L74:
        r64 = oOoO0O0O0o0oOoOoO0 + 126;
        goto L73
    L75:
        r64 = ((oOoO0O0O0o0oOoOoO0 + 108) & (-2)) + 154;
        goto L73
    L76:
        r64 = ((oOoO0O0O0o0oOoOoO0 + 250) & (-2)) + 136;
        goto L73
    L77:
        r64 = oOoO0O0O0o0oOoOoO0 + 96;
        goto L73
    L78:
        r64 = ((oOoO0O0O0o0oOoOoO0 + 120) & (-2)) + 170;
        goto L73
    L65:
        r63 = oOoO0O0O0o0oOoOoO0 + 164;
        goto L64
    L66:
        r63 = ((oOoO0O0O0o0oOoOoO0 + 42) & (-2)) + 4;
        goto L64
    L67:
        r63 = oOoO0O0O0o0oOoOoO0 + 238;
        goto L64
    L68:
        r63 = ((oOoO0O0O0o0oOoOoO0 + 62) & (-2)) + 60;
        goto L64
    L69:
        r63 = oOoO0O0O0o0oOoOoO0 + 252;
        goto L64
    L54:
        if (r6 == (-935626284)) goto L59;
        if (r6 == 1885492045) goto L58;
        r62 = oOoO0O0O0o0oOoOoO0 + 96;
        goto L57
    L58:
        r62 = oOoO0O0O0o0oOoOoO0 + 44;
        goto L57
    L59:
        r62 = oOoO0O0O0o0oOoOoO0 + 234;
        goto L57
    L46:
        r42 = oOoO0O0O0o0oOoOoO0 + 100;
        goto L45
    L47:
        r42 = ((oOoO0O0O0o0oOoOoO0 + 48) & (-2)) + 196;
        goto L45
    L48:
        r42 = oOoO0O0O0o0oOoOoO0 + 248;
        goto L45
    L49:
        r42 = ((oOoO0O0O0o0oOoOoO0 + 92) & (-2)) + 66;
        goto L45
    L50:
        r42 = ((oOoO0O0O0o0oOoOoO0 + 12) & (-2)) + 142;
        goto L45
    L40:
        r155 = oOoO0O0O0o0oOoOoO0 + 36;
        goto L39
    L41:
        r155 = oOoO0O0O0o0oOoOoO0 + 26;
        goto L39
    L30:
        r4 = oOoO0O0O0o0oOoOoO0 + 182;
        goto L29
    L31:
        r4 = ((oOoO0O0O0o0oOoOoO0 + 164) & (-2)) + 48;
        goto L29
    L32:
        r4 = oOoO0O0O0o0oOoOoO0 + 232;
        goto L29
    L33:
        r4 = oOoO0O0O0o0oOoOoO0 + 62;
        goto L29
    L34:
        r4 = oOoO0O0O0o0oOoOoO0 + 140;
        goto L29
    L21:
        r152 = ((oOoO0O0O0o0oOoOoO0 + 252) & (-2)) + 198;
        goto L20
    L22:
        r152 = oOoO0O0O0o0oOoOoO0 + 168;
        goto L20
    L23:
        r152 = ((oOoO0O0O0o0oOoOoO0 + 16) & (-2)) + 136;
        goto L20
    L24:
        r152 = oOoO0O0O0o0oOoOoO0 + 218;
        goto L20
    L25:
        r152 = ((oOoO0O0O0o0oOoOoO0 + 226) & (-2)) + 46;
        goto L20
    L13:
        r1 = oOoO0O0O0o0oOoOoO0 + 114;
        goto L12
    L14:
        r1 = oOoO0O0O0o0oOoOoO0 + 214;
        goto L12
    L15:
        r1 = oOoO0O0O0o0oOoOoO0 + 204;
        goto L12
    L16:
        r1 = ((oOoO0O0O0o0oOoOoO0 + 68) & (-2)) + 158;
        goto L12
    L7:
        r02 = oOoO0O0O0o0oOoOoO0 + 190;
        goto L6
    L8:
        r02 = oOoO0O0O0o0oOoOoO0 + 70;
        goto L6
    }

    public final JSONObject o0OoO0oO0oOoO0O0oO(String r9, JSONObject r10) {
        JSONObject r92 = new JSONObject().put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-216), new byte[]{73, 39, 73, 47, 73, 62, 73, 34, 73, 37, 73, 46}), r9).put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 18933, new byte[]{-70, -98, -70, -101, -70, -114, -70, -101}), new JSONObject().put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-13383), new byte[]{95, -58, 95, -35, 95, -39, 95, -41, 95, -36}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 25283, new byte[0]))).put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6664, new byte[]{19, -61, 19, -45, 19, -46, 19, -58}), System.currentTimeMillis());
        JSONObject r0 = r92.getJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18743, new byte[]{36, 18, 36, 22, 36, 0, 36, 20}));
        Iterator<String> r1 = r10.keys();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        r0.put(r2, r10.get(r2));
        goto L4
    L6:
        byte[] r102 = this.oO0o0O0O0o0o0oOo0o;
        byte[] r02 = this.o0o0oO0o0O0O0OoOo0;
        byte[] r93 = r92.toString().getBytes();
        byte[] r22 = null;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L10;
    L8:
        String r12 = null;
    L14:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) goto L16;
        byte[] r94 = null;
    L18:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) goto L21;
    L19:
        String r95 = null;
    L24:
        String r96 = r95.replace(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11876, new byte[]{-27, -42}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-12999), new byte[0]));
        StringBuilder r103 = new StringBuilder();
        r103.append(this.O0OoO0OoOoOo0oO0oO);
        r103.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23886), new byte[]{58, 11, 58, 83, 58, 17, 58, 8, 58, 76, 58, 78, 58, 69, 58, 80}));
        String r97 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r103.toString(), r96, this.O0oOoOoO0O0O0O0o0O));
        if (r97.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2298, new byte[]{-27, 12})) == true) goto L27;
        String[] r98 = r97.split(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 29568, new byte[]{112, -47, 112, -14, 112, -28, 112, -36, 112, -23, 112, -23, 112, -16, 112, -60, 112, -33, 112, -113, 112, -24, 112, -43, 112, -37, 112, -44, 112, -20, 112, -117, 112, -59, 112, -105, 112, -16, 112, -110}), 2);
        int r104 = Integer.parseInt(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(r98[1]));
        byte[] r03 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(r98[0].substring(0, r104), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28126), new byte[]{113, -41, 56, -85, 28, 29, 14, 64, 7, 44}), null);
        byte[] r13 = this.oO0o0O0O0o0o0oOo0o;
        byte[] r3 = this.o0o0oO0o0O0O0OoOo0;
        String r4 = new String(r03, StandardCharsets.UTF_8);
        String r99 = r98[0].substring(r104);
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L32;
    L30:
        String r105 = null;
    L36:
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0) goto L43;
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) goto L43;
        r22 = MyCrypto.v7d(r13, r3, r4, r99, r105);
    L43:
        return new JSONObject(new String(r22));
    L32:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) goto L30;
        r105 = oO0Oo0o0oO0o0Oo0Oo.o0o0oO0o0O0O0OoOo0();
        goto L36
    L27:
        return new JSONObject(r97);
    L21:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) goto L19;
        String[] r106 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
        r95 = Base64.encodeToString(r94, 10);
        goto L24
    L16:
        r94 = MyCrypto.v7e(r102, r02, r93, r12);
        goto L18
    L10:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) goto L8;
        r12 = oO0Oo0o0oO0o0Oo0Oo.o0o0oO0o0O0O0OoOo0();
        goto L14
    }

    public final Map oOo0Oo0oO0Oo0O0Oo0() {
        byte[] r1 = {62, 83, 62, 84, 62, 65, 62, 87, 62, 15, 62, 66, 62, 71, 62, 68, 62, 64, 62, 91};
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 598249373;
        if (r2 == 379621726) goto L8;
        if (r2 == 598249373) goto L7;
        int r22 = oOoO0O0O0o0oOoOoO0 + 12;
    L6:
        oOoO0O0O0o0oOoOoO0 = r22 & (-2);
        String r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23888), r1);
        byte[] r0 = {-71, -43, -71, -45, -71, -59, -71, -46, -71, -115, -71, -63, -71, -57, -71, -59, -71, -50, -71, -44};
        int r23 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2072184836);
        if (r23 != (-2072184836)) goto L12;
        int r24 = oOoO0O0O0o0oOoOoO0 + 104;
    L16:
        oOoO0O0O0o0oOoOoO0 = r24 & (-2);
        int r25 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14412;
        switch(((-795493830) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1483099223: goto L28;
            case -1281614910: goto L27;
            case -829015852: goto L26;
            case -795493830: goto L25;
            case 1916191035: goto L24;
            default: goto L22;
        };
    L22:
        int r3 = oOoO0O0O0o0oOoOoO0 + 180;
    L23:
        oOoO0O0O0o0oOoOoO0 = r3 & (-2);
        String r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r25, r0);
        byte[] r26 = {3, -59, -127, -95, 64, -110, -96, 4, -48, 23, 104, 47, 52, 32, 26, 54, 13, 50, -122, -95, -61, 104, 97, -60, -80, -79, 88, 26, 44, 64, 22, 32, -117, 100, -59, -23, -30, -22};
        int r32 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-1754810494);
        if (r32 != (-1754810494)) goto L32;
        int r33 = oOoO0O0O0o0oOoOoO0 + 228;
    L34:
        oOoO0O0O0o0oOoOoO0 = r33 & (-2);
        return Collections.singletonMap(r12, (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r02, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13572), r26), this.O0oOoOoO0O0O0O0o0O));
    L32:
        if (r32 == (-496784288)) goto L35;
        r33 = oOoO0O0O0o0oOoOoO0 + 120;
        goto L34
    L35:
        r33 = oOoO0O0O0o0oOoOoO0 + 142;
        goto L34
    L24:
        r3 = oOoO0O0O0o0oOoOoO0 + 74;
        goto L23
    L25:
        r3 = oOoO0O0O0o0oOoOoO0 + 90;
        goto L23
    L26:
        r3 = oOoO0O0O0o0oOoOoO0 + 246;
        goto L23
    L27:
        r3 = oOoO0O0O0o0oOoOoO0 + 226;
        goto L23
    L28:
        r3 = ((oOoO0O0O0o0oOoOoO0 + 40) & (-2)) + 230;
        goto L23
    L12:
        if (r23 != (-9727335)) goto L14;
        r24 = ((oOoO0O0O0o0oOoOoO0 + 30) & (-2)) + 62;
        goto L16
    L14:
        if (r23 == 613004300) goto L17;
        r24 = oOoO0O0O0o0oOoOoO0 + 254;
        goto L16
    L17:
        r24 = ((oOoO0O0O0o0oOoOoO0 + 182) & (-2)) + 176;
        goto L16
    L7:
        r22 = oOoO0O0O0o0oOoOoO0 + 184;
        goto L6
    L8:
        r22 = ((oOoO0O0O0o0oOoOoO0 + 66) & (-2)) + 162;
        goto L6
    }

    public String playerContent(String r10, String r11, List<String> r12) {
        HashMap r122 = new HashMap();
        if (this.o0o0o0oOoO0oOo0OoO.has(r10) == false) goto L47;
        JSONObject r102 = this.o0o0o0oOoO0oOo0OoO.getJSONObject(r10);     // Catch: Exception -> L49
        String r1 = r102.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-26659), new byte[]{-47, 73, -47, 68}));     // Catch: Exception -> L49
        if (r1.isEmpty() == true) goto L20;
        String[] r13 = r1.trim().split(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 5779, new byte[]{41, 40}));     // Catch: Exception -> L49
        int r4 = r13.length;     // Catch: Exception -> L49
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L20;
        String r6 = r13[r5];     // Catch: Exception -> L49
        if (r6.isEmpty() == true) goto L18;
        String[] r62 = r6.trim().split(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2163), new byte[]{108, 62, -74, 34}));     // Catch: Exception -> L49
        if (r62.length != 1) goto L16;
        r122.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 3941, new byte[]{7, -35, -125, -73, -63, -121, -32, -125, 112, 85, 56, 125, -100, 121, 78, 106, -89, 105, 83, -9}), r62[0]);     // Catch: Exception -> L49
        goto L18
    L16:
        if (r62.length != 2) goto L18;
        r122.put(r62[0], r62[1]);     // Catch: Exception -> L49
    L18:
        r5 = r5 + 1;     // Catch: Exception -> L49
    L20:
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) goto L23;
    L21:
        boolean r14 = false;
    L26:
        if (r14 == true) goto L47;
        String r15 = r102.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30888), new byte[]{1, 110, 0, -4}));     // Catch: Exception -> L49
        String r42 = r102.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-10312), new byte[]{65, -23, 65, -5, 65, -8}));     // Catch: Exception -> L49
        boolean r52 = r42.isEmpty();     // Catch: Exception -> L49
        if (r102.optBoolean(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11026, new byte[]{22, -85, 22, -69})) == true) goto L33;
        String r103 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(r15 + r11, oOo0Oo0oO0Oo0O0Oo0());     // Catch: Exception -> L49
        String r16 = O0OoO0OoOoOo0oO0oO(r103);     // Catch: Exception -> L49
        if (r16.isEmpty() == false) goto L40;
        if (r52 == true) goto L40;
        r103 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(r42 + r11, oOo0Oo0oO0Oo0O0Oo0());     // Catch: Exception -> L49
    L40:
        if (r16.isEmpty() == false) goto L52;
        r16 = O0OoO0OoOoOo0oO0oO(r103);     // Catch: Exception -> L49
    L52:
        if (r16.isEmpty() == true) goto L47;
    L45:
        r11 = r16;
        goto L47
    L33:
        JSONObject r63 = new JSONObject();     // Catch: Exception -> L49
        r63.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20359, new byte[]{88, -15, 88, -10, 88, -24}), r11);     // Catch: Exception -> L49
        r63.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21455), new byte[]{40, -123, 40, -103, 40, -108, 40, -116, 40, -112, 40, -121, 40, -86, 40, -106, 40, -102, 40, -111, 40, -112}), r102.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11318), new byte[]{-71, 96, -36, -27})));     // Catch: Exception -> L49
        JSONObject r104 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 18884, new byte[]{-123, -19, 66, -86, -95, 4, -48, -63, 104, 60, 52, 88, -102, 73, -51, 123, 102, -28, 51, 48, 25, -46, 12, -75, 6, 55, 3, 85, 1, -22, -128, -92, -64, 57, 96, 70, 48, 107, 24, 96}), r63);     // Catch: Exception -> L49
        StringBuilder r2 = new StringBuilder();     // Catch: Exception -> L49
        r2.append(r15);     // Catch: Exception -> L49
        r2.append(r104.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3652, new byte[]{38, 125, 19, 109, 9, -14, -124, -94})));     // Catch: Exception -> L49
        String r17 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(r2.toString(), oOo0Oo0oO0Oo0O0Oo0());     // Catch: Exception -> L49
        String r22 = O0OoO0OoOoOo0oO0oO(r17);     // Catch: Exception -> L49
        if (r22.isEmpty() == false) goto L38;
        if (r52 == true) goto L38;
        StringBuilder r18 = new StringBuilder();     // Catch: Exception -> L49
        r18.append(r42);     // Catch: Exception -> L49
        r18.append(r104.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5668, new byte[]{71, -16, 71, -11, 71, -32, 71, -11})));     // Catch: Exception -> L49
        r103 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(r18.toString(), oOo0Oo0oO0Oo0O0Oo0());     // Catch: Exception -> L49
    L37:
        r16 = r22;
    L38:
        r103 = r17;
        goto L37
    L23:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) goto L21;
        r14 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0o0O0oOoOoO0OoOo(r11);     // Catch: Exception -> L49
    L47:
        return com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOo0OoOo0o0o0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(), 0), r11), r122));
    }

    public String searchContent(String r4, boolean r5) {
        JSONObject r52 = new JSONObject();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29570;
        r52.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r1, new byte[]{110, -119, 110, -98}), 1);
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25155);
        r52.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{105, 2, 52, -34, -102, 37, -51, 90}), r4);
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1608;
        JSONObject r42 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r02, new byte[]{-113, -85, -113, -67, -113, -71, -113, -86, -113, -69, -113, -80}), r52);
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32336;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(r42.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r03, new byte[]{-35, 27, -35, 31, -35, 9, -35, 29}))));
    }
}
