package com.github.catvod.spider;

import android.os.Build;
import android.text.TextUtils;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class BiliYs extends Bili {
    public static int o0O0oO0O0oO0O0o0Oo = 493026496;
    public static JSONObject o0o0o0OoOo0o0oO0oO = new JSONObject();
    public String o0OoO0o0Oo0o0o0OoO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10212), new byte[]{28, 79});
    public o0OoO0oO0oOoO0O0oO oO0O0O0O0oOoO0O0Oo;

    public static void O0o0oOoOo0oOoO0o0O(JSONArray jSONArray, ArrayList arrayList) {
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
                oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31583, new byte[]{-36, 70, -36, 80, -36, 84, -36, 70, -36, 90, -36, 91, -36, 106, -36, 92, -36, 81})));
                oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0oO0o0O0O0OoOo0(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5860, new byte[]{-57, 33, -57, 60, -57, 33, -57, 57, -57, 48}))));
                String strOptString = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20781, new byte[]{18, 112, 18, 124, 18, 101, 18, 118, 18, 97}));
                if (!strOptString.isEmpty()) {
                    if (!strOptString.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25084, new byte[]{-128, -53, -128, -41, -128, -41, -128, -45}))) {
                        strOptString = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20593), new byte[]{-62, 53, -31, 90, -16, -29, 120, 59, 60, 86, -98, 40}).concat(strOptString);
                    }
                }
                oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(strOptString);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31683, new byte[]{-2, -118, -2, -125, -2, -127, -2, -115, -2, -126, -2, -67, -2, -110, -2, -125, -2, -128, -2, -100, -2, -120}));
                if (jSONObjectOptJSONObject2 != null) {
                    oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-626), new byte[]{-31, -53, -25, 1, -91, -103}) + jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9592), new byte[]{54, -99, 54, -116, 54, -125, 54, -97, 54, -113})));
                }
                arrayList.add(oo0o0o0o0oooo0o0oo);
            }
        }
    }

    public static String O0oOoOoO0O0O0O0o0O(String str) {
        int i;
        if (str == null) {
            str = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3783, new byte[0]);
            o0O0oO0O0oO0O0o0Oo = 66;
            if ((55 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                switch (1503110048 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -2045186688:
                        i = o0O0oO0O0oO0O0o0Oo + 80;
                        break;
                    case -1640988056:
                        i = o0O0oO0O0oO0O0o0Oo + 50;
                        break;
                    case 1292773394:
                        i = ((o0O0oO0O0oO0O0o0Oo + 234) & (-2)) + 64;
                        break;
                    case 1503110048:
                        i = o0O0oO0O0oO0O0o0Oo + 110;
                        break;
                    default:
                        i = o0O0oO0O0oO0O0o0Oo + 70;
                        break;
                }
                o0O0oO0O0oO0O0o0Oo = i & (-2);
            }
        }
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str).replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32573), new byte[]{-32, 117}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7090, new byte[]{102, 60, 102, 43, 102, 41})).replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22643), new byte[]{91, 116}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1469), new byte[]{-102, 14, -102, 25, -102, 106})).replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20475), new byte[]{92, -36, 92, -50, 92, -68}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13082, new byte[]{4, -47}));
    }

    public static String o0o0oO0o0O0O0OoOo0(LinkedHashMap linkedHashMap) {
        int i;
        if (!com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7326, new byte[]{35, 64, 35, 65, 35, 70, 35, 78, 35, 21, 35, 67, 35, 17, 35, 22, 35, 68, 35, 27, 35, 24, 35, 27, 35, 73, 35, 75, 35, 24, 35, 67}).equals(linkedHashMap.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12314, new byte[]{7, -56, 7, -40, 7, -37, 7, -63, 7, -56, 7, -43})))) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17514), new byte[]{113, 63, 113, 20, 113, 17, 113, 20, 113, 36, 113, 14, 113, 71, 113, 93, 113, 28, 113, 13, 113, 13, 113, 22, 113, 24, 113, 4, 113, 93, 113, 25, 113, 18, 113, 24, 113, 14, 113, 93, 113, 19, 113, 18, 113, 9, 113, 93, 113, 16, 113, 28, 113, 9, 113, 30, 113, 21, 113, 93, 113, 9, 113, 21, 113, 24, 113, 93, 113, 14, 113, 20, 113, 26, 113, 19, 113, 20, 113, 19, 113, 26, 113, 93, 113, 14, 113, 24, 113, 30, 113, 15, 113, 24, 113, 9}));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : new TreeMap(linkedHashMap).entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                if (!com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23518), new byte[]{28, -54, 28, -47, 28, -36, 28, -44}).equals(entry.getKey())) {
                    if (sb.length() > 0) {
                        sb.append('&');
                    }
                    sb.append(O0oOoOoO0O0O0O0o0O((String) entry.getKey()));
                    sb.append('=');
                    sb.append(O0oOoOoO0O0O0O0o0O((String) entry.getValue()));
                    int i2 = o0O0oO0O0oO0O0o0Oo;
                    if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i2, 96, 7, 1, i2) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-811718052);
                        o0O0oO0O0oO0O0o0Oo = (iO0o0oOoOo0oOoO0o0O != -811718052 ? iO0o0oOoOo0oOoO0o0O != -543248861 ? o0O0oO0O0oO0O0o0Oo + 216 : ((o0O0oO0O0oO0O0o0Oo + 56) & (-2)) + 10 : o0O0oO0O0oO0O0o0Oo + 54) & (-2);
                    }
                } else if ((((o0O0oO0O0oO0O0o0Oo + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                    switch ((-921669999) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                        case -921669999:
                            i = o0O0oO0O0oO0O0o0Oo + 194;
                            break;
                        case 441589567:
                            i = ((o0O0oO0O0oO0O0o0Oo + 222) & (-2)) + 236;
                            break;
                        case 677806534:
                            i = ((o0O0oO0O0oO0O0o0Oo + 16) & (-2)) + 192;
                            break;
                        case 774035831:
                            i = o0O0oO0O0oO0O0o0Oo + 152;
                            break;
                        default:
                            i = o0O0oO0O0oO0O0o0Oo + 122;
                            break;
                    }
                    o0O0oO0O0oO0O0o0Oo = i & (-2);
                }
            }
        }
        String string = sb.toString();
        StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(string);
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3258, new byte[]{-39, 66, 108, -63, -74, 48, 91, 75, -83, -8, -42, -10}));
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(string.concat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 127, new byte[]{-3, -103, -3, -108, -3, -52, -3, -101, -3, -101, -3, -52, -3, -102, -3, -97, -3, -59, -3, -63, -3, -112, -3, -98, -3, -106, -3, -108, -3, -60, -3, -112, -3, -120, -3, -114, -3, -113, -3, -122, -3, -120, -3, -113, -3, -120, -3, -39, -3, -128, -3, -126, -3, -114, -3, -47, -3, -120, -3, -126, -3, -42, -3, -41}))));
        return sbOO0oO0oOo0oO0oO0Oo.toString();
    }

    public final LinkedHashMap O0O0o0OoOo0oO0oO0o() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12104), new byte[]{70, -28, 70, -11, 70, -11, 70, -18, 70, -32, 70, -4}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9956, new byte[]{-19, 78, -19, 79, -19, 72, -19, 64, -19, 27, -19, 77, -19, 31, -19, 24, -19, 74, -19, 21, -19, 22, -19, 21, -19, 71, -19, 69, -19, 22, -19, 77}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10446, new byte[]{63, 24, 31, -49, 15, -65, 7, -127, 3, -109}), Build.BRAND);
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28688), new byte[]{-83, 32, 86, -44, 43, 57, 21, -60, 10, -80}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11891, new byte[]{-47, -126, -47, -125, -47, -117, -47, -118, -47, -125, -47, -125}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4005), new byte[]{-96, 69, -96, 82, -96, 78, -96, 75, -96, 67, -96, 120, -96, 84, -96, 73}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7075, new byte[]{94, 117, 94, 127, 94, 124, 94, 119, 94, 123, 94, 119, 94, 113, 94, 114}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21803, new byte[]{0, 49, 0, 59, 0, 49, 0, 63, 0, 56, 0, 50, 0, 56}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4439), new byte[]{64, -44, 64, -50, 64, -60, 64, -62, 64, -62}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10673, new byte[]{64, -89, -96, 10, -48, 88, 104, 116, -76, 104, 90, 89, -83, 111, -42, -18, -21, 35, 117, -53}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18644), new byte[]{-19, 36}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26067, new byte[]{-64, -88, -64, -70, -64, -68}), Build.HARDWARE);
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8337), new byte[]{26, 56, -115, 86, -58, -25, 99, 39, 49, -54, -104, -96, 76, 54, -90, 85, 83, 110, -87, -7, -44, -76}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30634), new byte[]{-40, -91}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10393, new byte[]{104, 55, -76, 65, 90, 102, -83, 121, -42, -15, 107, 29, 53, -46, 26, -92, 13, 9, 6, -58, 3, 46}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26509, new byte[]{100, -17}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21028, new byte[]{25, 53, 25, 61, 25, 36, 25, 34, 25, 60}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1985), new byte[]{96, 98}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29235), new byte[]{-15, 44, -15, 56, -15, 37, -15, 39, -15, 21, -15, 37, -15, 63, -15, 62}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22619), new byte[]{17, 9}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3431), new byte[]{122, -26, 61, 32, 30, -49, -113, 62, -57, -38, 99, -83}), this.o0OoO0o0Oo0o0o0OoO);
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13617), new byte[]{48, -11, -104, 35, 76, 68, 38, 122, -109, 86, 73, -27, -92, -78, 82, 17}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6867, new byte[]{-65, 84, -65, 90, -65, 83, -65, 68, -65, 94, -65, 89, -65, 87, -65, 109, -65, 73, -65, 74, -65, 96, -65, 71, -65, 74, -65, 76}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3363), new byte[]{-66, -60, -33, 59, -17, -50, 119, -80, 59, -75, 29, -122, -114, -115, 71, 20, 35, -54, -111, -68, -56, -121}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1521), new byte[]{104, -68, -76, 22, 90, 71, -83, 124}));
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21811), new byte[]{-42, 105, -42, 107, -42, 96, -42, 97, -42, 104});
        String str = Build.MODEL;
        linkedHashMap.put(strOO0o0o0O0O0oOoOo0o, str);
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15967), new byte[]{101, -45, 101, -50, 101, -41, 101, -31, 101, -45, 101, -47, 101, -38, 101, -37, 101, -46}), str);
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16594, new byte[]{23, 108, 11, -30, 5, -90, 2, -105, 1, 23, 0, -41, 0, 46, 0, 67}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23303, new byte[]{-49, -116, 103, -104, 51, -97, -103, -113, 76, -111, -90, 22, 83, 91}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15755), new byte[]{-114, -67, -57, 20, 99, -36, 49, -67, 24, -103, -116, 21, 70, 79, -93, 66, -47, -6, 104, -88, 52, 19, 26, 110, 13, 107, -122, -4, 67, 35, -95, -58, 80, -75}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26312), new byte[]{110, 0}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16370, new byte[]{8, -128, 4, 13, -126, 93, -63, 106, 96, -26, -80, 52, 88, 87, 44, 120, -106, 107, -53, 119}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15642), new byte[]{-99, -1, -50, -32, 103, 0, 51, -64, -103, -88, -52, -91, -26, 18, 115, 25, -71, -89, -36, -20, 110, 86, -73, 11, 91, -69, 45, -32, 22, -60, 11, 3, 5, -43, -126, -67, 65, 26, -96, -47, -48, 52, 104, 95, 52, 123, -102, 41, 77, 63, 38, -96, 19, 114, -119, -126, -60, -4, 98, 74, 49, 66, 24, -1, -116, 63, -58, 85, 99, 122, -79, -26, 88, -86, -84, 64, -42, 11, 107, 58, -75, -67, 90, -10, -83, 91, 86, -120, 43, 104, -107, -100, -54, -12, -27, 22}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16233), new byte[]{109, -51, -74, -90, -37, 28, 109, -24, -74, -83, 91, 8, 45, -60}), String.valueOf(Build.VERSION.SDK_INT));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32498), new byte[]{123, -28, 123, -11, 123, -11, 123, -2, 123, -15, 123, -9, 123, -11, 123, -30, 123, -49, 123, -3, 123, -1, 123, -12, 123, -11}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3851, new byte[]{-23, -116}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29071), new byte[]{-118, -123, -118, -98, -118, -127, -118, -82, -118, -126, -118, -127, -118, -108, -118, -108, -118, -107}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22064), new byte[]{-17, 47}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16940), new byte[]{-13, 71, -13, 64}), String.valueOf(System.currentTimeMillis() / 1000));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20122), new byte[]{-101, -20, -101, -18, -101, -57, -101, -6, -101, -22, -101, -7, -101, -10, -101, -4}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3607, new byte[]{35, -85, 35, -79, 35, -69, 35, -67, 35, -67}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23854), new byte[]{-6, 49, -6, 44, -6, 34}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29557), new byte[]{102, 113}));
        if (oO0o0O0O0o0o0oOo0o()) {
            linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2687, new byte[]{31, 97, 15, -29, 7, -93, 3, -123, -127, -125, -64, -117, 96, 35, -80, 85, -40, 122, -20, 118}), this.oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O);
            linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18670), new byte[]{117, -121, 117, -107, 117, -123, 117, -109, 117, -108, 117, -65, 117, -127, 117, -125, 117, -125, 117, -123, 117, -109, 117, -109, 117, -65, 117, -117, 117, -123, 117, -103}), this.oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O);
            linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8383, new byte[]{93, 74, 93, 89, 93, 74, 93, 93, 93, 93, 93, 119, 93, 66, 93, 78}), this.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO);
        }
        return linkedHashMap;
    }

    @Override // com.github.catvod.spider.Bili
    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
        LinkedHashMap linkedHashMapO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o();
        linkedHashMapO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19733), new byte[]{-126, 113, -126, 115, -126, 102, -126, 119, -126, 117, -126, 125, -126, 96, -126, 107}), str);
        linkedHashMapO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13953), new byte[]{-47, 1, -47, 31}), str2);
        if (map.containsKey(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24255), new byte[]{-59, -16, -59, -19, -59, -5, -59, -6, -59, -19}))) {
            linkedHashMapO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19198), new byte[]{87, -121, 87, -101, 87, -122, 87, -128}), map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2856, new byte[]{66, -51, 66, -48, 66, -58, 66, -57, 66, -48})));
            map.remove(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26445), new byte[]{2, 62, 2, 34, 2, 55, 2, 55, 2, 39}));
        }
        JSONObject jSONObject = new JSONObject(map);
        if (map.isEmpty()) {
            jSONObject = new JSONObject(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11183, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(70, "䍴䌭䍮䍽䍪䍮䌭䌵䌭䌢䌾䌭䌣䌭䍼䍻䍶䍣䍪䍐䍦䍫䌭䌵䌭䌢䌾䌭䌣䌭䍽䍪䍣䍪䍮䍼䍪䍐䍫䍮䍻䍪䌭䌵䌭䌢䌾䌭䌣䌭䍼䍪䍮䍼䍠䍡䍐䍼䍻䍮䍻䍺䍼䌭䌵䌭䌢䌾䌭䍲")));
        }
        linkedHashMapO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3063, new byte[]{-26, 64, -26, 87, -26, 80, -26, 66, -26, 84, -26, 94, -26, 106, -26, 68, -26, 90, -26, 72, -26, 88, -26, 85, -26, 76}), jSONObject.toString());
        JSONArray jSONArray = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 735, new byte[]{59, 48, -99, -40, -50, -94, -25, 27, -13, -58, -7, -32, -4, -62, 126, 89, 63, 90, -97, -19, -49, -89, 103, -55, -77, -128, 89, -105, -84, -111, -42, 78, -21, 10, 117, -82, -70, -7, -35, 73, -18, -46, 119, 48, 59, -33, -99, -77, -50, -114, -25, 91, -13, -50, 121, -85, -68, -63, -34, 15, -17, 20, -9, -23, -5, -72, 125, -56, -66, -102, 95, 23, -81, -40, -41, -69, 107, -105, 53, -40, -102, -115, -51, 79, 102, -111, -77, 47, -39, -56, 108, -76, 54, 84}).concat(o0o0oO0o0O0O0OoOo0(linkedHashMapO0O0o0OoOo0oO0oO0o)), null, o0o0o0oOoO0oOo0OoO())).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21249), new byte[]{-77, -126, 89, -110, 44, -115, -106, 29})).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8926), new byte[]{127, 118, 127, 97, 127, 119, 127, 113, 127, 104, 127, 112}));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23485), new byte[]{-117, -45, -59, -71, -30, -98, -15, 18, 120, -28, -68, 52, -34, 74})));
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13109), new byte[]{-90, -11, -90, -23, -90, -9, -90, -18, -90, -32})));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16707, new byte[]{6, -93, 3, 15, 1, -57, -128, -82, -64, 4, 96, 85, 48, 122, 24, 97, -116, 89, -58, 118, -29, 115, -15, -20})));
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8750, new byte[]{125, -55, 125, -33, 125, -40, 125, -27, 125, -40, 125, -60, 125, -53}));
            if (jSONObjectOptJSONObject != null) {
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25873, new byte[]{68, 123, 68, 97, 68, 101, 68, 124, 68, 83, 68, 100, 68, 96, 68, 107, 68, 101, 68, 121})));
            }
            arrayList.add(oo0o0o0o0oooo0o0oo);
            i++;
            int i2 = o0O0oO0O0oO0O0o0Oo;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i2, 62, 7, 1, i2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 978286330;
                o0O0oO0O0oO0O0o0Oo = (iO0O0oO0O0oO0O0o0Oo != -1312249301 ? iO0O0oO0O0oO0O0o0Oo != 865946797 ? iO0O0oO0O0oO0O0o0Oo != 978286330 ? o0O0oO0O0oO0O0o0Oo + 78 : o0O0oO0O0oO0O0o0Oo + 92 : ((o0O0oO0O0oO0O0o0Oo + 22) & (-2)) + 248 : o0O0oO0O0oO0O0o0Oo + 156) & (-2);
            }
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    @Override // com.github.catvod.spider.Bili
    public String detailContent(List<String> list) throws JSONException {
        String string;
        int i;
        String string2;
        int i2;
        JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8863, new byte[]{31, 97, 31, 124, 31, 127, 31, 122, 31, 126, 31, 54, 31, 32, 31, 33, 31, 96, 31, 112, 31, 106, 31, 44, 31, 103, 31, 109, 31, 107, 31, 111, 31, 123, 31, 113, 31, 119, 31, 115, 31, 51, 31, 127, 31, 112, 31, 115, 31, 62, 31, 96, 31, 116, 31, 113, 31, 58, 31, 98, 31, 126, 31, 115, 31, 94, 31, 7, 31, 92, 31, 79, 31, 79, 31, 3, 31, 92, 31, 75, 31, 64, 31, 83, 31, 76, 31, 76, 31, 26, 31, 87, 31, 66, 31, 71, 31, 74, 31, 87, 31, 85, 31, 101, 31, 84, 31, 88, 31, 2}) + list.get(0), null, Bili.getHeader())).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32428, new byte[]{118, 111, -69, 107, 93, -12, 46, -74, -105, 13, 75, -60}));
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9446), new byte[]{19, 12, 19, 27, 19, 28, 19, 15, 19, 20, 19, 20, 19, 38, 19, 17, 19, 19})));
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28718), new byte[]{-41, 109, -41, 122, -41, 125, -41, 110, -41, 117, -41, 117, -41, 71, -41, 109, -41, 127, -41, 99, -41, 120, -41, 112})));
        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6793, new byte[]{17, 67, 17, 79, 17, 86, 17, 69, 17, 82})));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7870, new byte[]{84, 26, 42, 95, 21, 106, -118, -47, 69, 34, 34, -45}));
        if (jSONObjectOptJSONObject != null) {
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2474), new byte[]{-90, 13, -90, 13, -90, 24, -90, 9})));
        }
        oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26618, new byte[]{44, -50, 22, 52, 11, 95, -123, -6, 66, -72, -95, 22})).replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14125), new byte[]{-110, -101}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31359), new byte[]{89, 95})));
        String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7666, new byte[]{-32, 38, -32, 33, -32, 52, -32, 51, -32, 51}));
        if (TextUtils.isEmpty(strOptString)) {
            string = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6725), new byte[0]);
        } else {
            String[] strArrSplit = strOptString.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26123), new byte[]{35, 92}));
            ArrayList arrayList = new ArrayList();
            for (String str : strArrSplit) {
                if (str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25604), new byte[]{96, 2}))) {
                    arrayList.add(str.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30413), new byte[]{-10, -89}), 2)[1]);
                } else {
                    int i3 = o0O0oO0O0oO0O0o0Oo;
                    if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i3, 122, 7, 1, i3) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                        switch ((-1014632655) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                            case -1664435850:
                                i = o0O0oO0O0oO0O0o0Oo + 200;
                                break;
                            case -1014632655:
                                i = o0O0oO0O0oO0O0o0Oo + 96;
                                break;
                            case 1051986539:
                                i = ((o0O0oO0O0oO0O0o0Oo + 176) & (-2)) + 224;
                                break;
                            case 1103701826:
                                i = o0O0oO0O0oO0O0o0Oo + 128;
                                break;
                            default:
                                i = o0O0oO0O0oO0O0o0Oo + 52;
                                break;
                        }
                        o0O0oO0O0oO0O0o0Oo = i & (-2);
                    }
                }
            }
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3284, new byte[]{-67, 126});
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                while (true) {
                    sb.append((CharSequence) it.next());
                    if (it.hasNext()) {
                        sb.append((CharSequence) strOO0o0o0O0O0oOoOo0o);
                    }
                }
            }
            string = sb.toString();
        }
        oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(string);
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25027, new byte[]{-106, -48, -53, 44, -27, -52, 114, -70, -71, 30, -36, -44, -18, 46, -9, 72})));
        ArrayList arrayListO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13594), new byte[]{-6, -45, -6, -43, -6, -37, -6, -49, -6, -63, -6, -42})), String.class);
        if (arrayListO0O0o0OoOo0oO0oO0o != null) {
            String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29309, new byte[]{-95, 86});
            StringBuilder sb2 = new StringBuilder();
            Iterator it2 = arrayListO0O0o0OoOo0oO0oO0o.iterator();
            if (it2.hasNext()) {
                while (true) {
                    sb2.append((CharSequence) it2.next());
                    if (it2.hasNext()) {
                        sb2.append((CharSequence) strOO0o0O0O0o0o0oOo0o);
                    }
                }
            }
            oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(sb2.toString());
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16035, new byte[]{-39, 42, -20, -40, 118, 52, -69, 71, -35, -4, 110, -71, -73, 13}));
        if (jSONObjectOptJSONObject2 != null) {
            oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28620, new byte[]{30, -52, -113, 43, 71, -51, 35, -120, 17, -97, -120, -100, -60, 23, 98, 88, 49, 65, 24, -4, -116, 47, 70, 76, 35, 102})));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19299, new byte[]{35, -82, -111, -107, -56, -106, 100, 24, -78, 79}));
        if (jSONArrayOptJSONArray == null) {
            string2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21946), new byte[0]);
        } else {
            ArrayList arrayList2 = new ArrayList();
            int i4 = 0;
            while (i4 < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                if (jSONObject2.has(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3191, new byte[]{-108, 108, 74, 96, -91, 109, 82, -27}))) {
                    arrayList2.add(jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24350, new byte[]{122, 82, 122, 93, 122, 81, 122, 89})));
                }
                i4++;
                if ((((o0O0oO0O0oO0O0o0Oo + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                    switch (782630555 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                        case -1268638101:
                            i2 = o0O0oO0O0oO0O0o0Oo + 58;
                            break;
                        case -1149828759:
                            i2 = ((o0O0oO0O0oO0O0o0Oo + 36) & (-2)) + 230;
                            break;
                        case 782630555:
                            i2 = o0O0oO0O0oO0O0o0Oo + 160;
                            break;
                        case 1742110893:
                            i2 = ((o0O0oO0O0oO0O0o0Oo + 206) & (-2)) + 188;
                            break;
                        case 1843864766:
                            i2 = ((o0O0oO0O0oO0O0o0Oo + 138) & (-2)) + 216;
                            break;
                        default:
                            i2 = o0O0oO0O0oO0O0o0Oo + 30;
                            break;
                    }
                    o0O0oO0O0oO0O0o0Oo = i2 & (-2);
                }
            }
            String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7985), new byte[]{-104, -67});
            StringBuilder sb3 = new StringBuilder();
            Iterator it3 = arrayList2.iterator();
            if (it3.hasNext()) {
                while (true) {
                    sb3.append((CharSequence) it3.next());
                    if (it3.hasNext()) {
                        sb3.append((CharSequence) strOO0o0o0O0O0oOoOo0o2);
                    }
                }
            }
            string2 = sb3.toString();
        }
        oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(string2);
        JSONArray jSONArray = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24706), new byte[]{-85, 112, 85, -6, -86, -84, 85, 17, -86, -34, 85, 60, -86, -55, -43, 37}));
        String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3162, new byte[0]);
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i5);
            String str2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26788, new byte[]{57, -120, 57, -97, 57, -128, 57, -115, 57, -44}) + jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-203), new byte[]{115, 54, 115, 62, 115, 51})) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20535), new byte[]{4, 88, -126, 90, 65, 111, -96, -48, -48, 46, 104, 71, 52, 44}) + jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7271), new byte[]{45, -24, 45, -4, 45, -48, 45, -25, 45, -19})) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21346), new byte[]{-46, -16, -23, 8, -12, -36, -6, 62, -3, 16}) + jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4392, new byte[]{88, -11, 88, -1, 88, -14}));
            if (i5 == 0) {
                strOO0o0O0O0o0o0oOo0o2 = str2;
            }
            String strOptString2 = jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24427, new byte[]{-95, -84, -48, -121, 104, 24, -76, 76, -38, 66, -19, 122, 118, -18, 59, 55, -99, -51, 78, -75}));
            String strOptString3 = jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17417), new byte[]{-77, 126, -77, 125, -77, 120, -77, 123, -77, 121}));
            if (!TextUtils.isEmpty(strOptString3)) {
                StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOptString2);
                O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{87, 101}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6873), sbOO0oO0oOo0oO0oO0Oo, strOptString3);
                strOptString2 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-106, 111}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12906, sbOO0oO0oOo0oO0oO0Oo);
            }
            arrayList3.add(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(strOptString2) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9041, new byte[]{-104, -81}) + str2);
        }
        StringBuilder sb4 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{50, 44, -103, 86, -52, -27, -26, 56, -13, 87, 121, -88, 60, -26, 30, 75, 15, 83, -121, -23, 67, -91, 33, -56, 16, -111, 8, 16, -124, 80, -62, 119, 97, 109, -80, -18, 88, 47, -84, 72, 86, 62, 43, 107, -107, -21, -54, -81, 101, 78, 50, -64, -103, 63, -52, -49, -26, 121, -13, 91, -7, -7, 124, -85, -66, 28, -33, 87, -17, -21, 119, -29, 59, -111, 29, -106, 14, -101, -121, 83, -61, -50, -31, -77, -16, -114, 120, 14, -68, 78, -34, 111, -17, 98, 119, -72}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11968), sb4, strOO0o0O0O0o0o0oOo0o2);
        JSONArray jSONArray2 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-53, -55, 101, -122, -78, -107, -39, 64, 108, -113, -74, 109, -37, 24, 109, -79, 54, -83, 27, 11, -115, -60, -58, -68, 99, 30, -79, -117, 88, -21, 44, 75, 22, 80, 11, 117, 5, -5, -126, -89, -63, 15, 96, -116, 48, 108, -104, 28, -52, 34, -26, 51, 115, 35, 57, -28, 28, -82, -114, 21, -57, 66, -29, -13, -15, -15, 120, -41}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15824), sb4), null, Bili.getHeader())).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13369), new byte[]{-72, 111, -36, 107, 110, 116, 55, 118, -101, -19, -51, -76})).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16950), new byte[]{-114, 30, 71, 67, 35, -21, 17, -67, -120, -119, 68, 1, 34, 77, -111, 67, 72, -24, 36, 40, 18, 81, 9, 124, -124, -23, -62, 48, -31, 81}));
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        o0o0o0OoOo0o0oO0oO = new JSONObject();
        for (int i6 = 0; i6 < jSONArray2.length(); i6++) {
            JSONObject jSONObject4 = jSONArray2.getJSONObject(i6);
            String strOptString4 = jSONObject4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30984), new byte[]{-118, 66, -118, 66, -118, 87, -118, 70, -118, 80, -118, 74, -118, 80, -118, 85, -118, 71, -118, 64, -118, 66}));
            arrayList4.add(strOptString4);
            o0o0o0OoOo0o0oO0oO.put(strOptString4, jSONObject4.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2808), new byte[]{104, 53, -76, 87, -38, 112, -19, 100, -10, -19, -5, 54, 125, -40})));
            String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9072), new byte[]{0, -39});
            StringBuilder sb5 = new StringBuilder();
            Iterator it4 = arrayList3.iterator();
            if (it4.hasNext()) {
                while (true) {
                    sb5.append((CharSequence) it4.next());
                    if (it4.hasNext()) {
                        sb5.append((CharSequence) strO0o0oO0o0O0O0OoOo0);
                    }
                }
            }
            arrayList5.add(sb5.toString());
        }
        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-139), new byte[]{-23, 124, -23, 125, -23, 126});
        StringBuilder sb6 = new StringBuilder();
        Iterator it5 = arrayList4.iterator();
        if (it5.hasNext()) {
            while (true) {
                sb6.append((CharSequence) it5.next());
                if (it5.hasNext()) {
                    sb6.append((CharSequence) strO0o0oO0o0O0O0OoOo02);
                }
            }
        }
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(sb6.toString());
        String strOO0o0o0O0O0oOoOo0o3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26512), new byte[]{-98, -8, -98, -8, -98, -8});
        StringBuilder sb7 = new StringBuilder();
        Iterator it6 = arrayList5.iterator();
        if (it6.hasNext()) {
            while (true) {
                sb7.append((CharSequence) it6.next());
                if (it6.hasNext()) {
                    sb7.append((CharSequence) strOO0o0o0O0O0oOoOo0o3);
                }
            }
        }
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(sb7.toString());
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    @Override // com.github.catvod.spider.Bili
    public String homeContent(boolean z) {
        return com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28336), new byte[]{-41, -84, -41, -121, -41, -126, -41, -121, -41, -73, -41, -99})));
    }

    @Override // com.github.catvod.spider.Bili
    public String homeVideoContent() throws JSONException {
        LinkedHashMap linkedHashMapO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o();
        linkedHashMapO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4784), new byte[]{-79, 43, -79, 61, -79, 58, -79, 54, -79, 2, -79, 53, -79, 59}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31740), new byte[]{-36, -121, 110, 108, 55, 21}));
        JSONArray jSONArray = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22806, new byte[]{108, 80, 108, 76, 108, 76, 108, 72, 108, 75, 108, 2, 108, 23, 108, 23, 108, 89, 108, 72, 108, 81, 108, 22, 108, 75, 108, 86, 108, 85, 108, 8, 108, 13, 108, 9, 108, 14, 108, 22, 108, 89, 108, 81, 108, 75, 108, 93, 108, 93, 108, 22, 108, 76, 108, 78, 108, 23, 108, 64, 108, 23, 108, 76, 108, 78, 108, 23, 108, 85, 108, 87, 108, 92, 108, 72, 108, 89, 108, 95, 108, 93, 108, 103, 108, 78, 108, 10, 108, 7}).concat(o0o0oO0o0O0O0OoOo0(linkedHashMapO0O0o0OoOo0oO0oO0o)), null, o0o0o0oOoO0oOo0OoO())).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24239), new byte[]{27, 88, -115, -1, 70, -69, -93, 6})).getJSONObject(0).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31972, new byte[]{63, 95, -97, -4, -49, -70, 103, -122}));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23497), new byte[]{54, -33, 54, -56, 54, -49, 54, -36, 54, -57, 54, -57, 54, -11, 54, -62, 54, -64})));
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11217), new byte[]{108, 111, 108, 114, 108, 111, 108, 119, 108, 126})));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10806, new byte[]{95, -99, 95, -111, 95, -120, 95, -101, 95, -116})));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22498, new byte[]{-112, -16, -112, -6, -112, -21, -112, -62, -112, -1, -112, -21}));
            if (jSONObjectOptJSONObject != null) {
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5001, new byte[]{24, 91, 24, 92, 24, 86, 24, 87, 24, 74, 24, 109, 24, 65, 24, 90, 24, 93, 24, 69})));
            }
            arrayList.add(oo0o0o0o0oooo0o0oo);
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x026f  */
    @Override // com.github.catvod.spider.Bili
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init(android.content.Context r11, java.lang.String r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1991
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.BiliYs.init(android.content.Context, java.lang.String):void");
    }

    public final LinkedHashMap o0o0o0oOoO0oOo0OoO() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5904), new byte[]{-98, -16, -49, 33, 103, -52, -77, -90, -39, -57, 108, -76, -74, 29, 91, 88, 45, -16, 22, -69}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28235, new byte[]{-31, 70, -31, 100, -31, 113, -31, 98, -31, 103, -31, 103, -31, 106, -31, 36, -31, 62, -31, 37, -31, 59, -31, 43, -31, 73, -31, 98, -31, 103, -31, 98, -31, 95, -31, 93, -31, 36, -31, 58, -31, 37, -31, 51, -31, 37, -31, 50, -31, 43, -31, 100, -31, 120, -31, 36, -31, 106, -31, 101, -31, 111, -31, 121, -31, 100, -31, 98, -31, 111, -31, 43, -31, 102, -31, 100, -31, 111, -31, 110, -31, 103, -31, 36}) + Build.MODEL + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7772, new byte[]{-91, -109, -91, -33, -91, -34, -91, -46, -91, -34, -91, -23, -91, -44, -91, -60, -91, -53, -91, -107, -91, -40, -91, -42, -91, -37, -91, -52, -91, -46, -91, -43, -91, -57, -91, -3, -91, -43, -91, -42, -91, -8, -91, -33, -91, -42, -91, -48, -91, -117, -91, -56, -91, -36, -91, -63, -91, -61, -91, -54, -91, -126}) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11424, new byte[]{111, 27, 111, 27, 111, 16, 111, 16, 111, 30, 111, 31}) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1080, new byte[]{95, 13, 47, -11, -105, -93, 75, -124, -91, -100, -46, -105, -23, 25, -12, -46, -6, 112}) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4883, new byte[]{54, -107, 54, -113, 54, -123, 54, -125, 54, -125}) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9606), new byte[]{-115, -14, 70, -128, -93, 26, 81, -44, 40, -72, -108, 28, -54, 97, -27, 126, 114, -1, -71, 105}) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22807), new byte[]{-120, 70, -120, 70, -120, 77, -120, 77, -120, 67, -120, 66}) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10538, new byte[]{100, -60, 100, -117, 100, -105, 100, -78, 100, -127, 100, -106, 100, -53}) + Build.VERSION.RELEASE + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3609), new byte[]{-39, -72, -39, -10, -39, -3, -39, -20, -39, -17, -39, -9, -39, -22, -39, -13, -39, -73, -39, -86}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22252), new byte[]{90, 85, -83, 100, 86, -21, 43, 54, 21, -60, 10, -66, 5, 28, 2, -103, 1, 14, -128, -44, 64, 38, -96, 78}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18414), new byte[]{122, -97, 122, -114, 122, -114, 122, -110, 122, -105, 122, -99, 122, -97, 122, -118, 122, -105, 122, -111, 122, -112, 122, -47, 122, -122, 122, -45, 122, -119, 122, -119, 122, -119, 122, -45, 122, -104, 122, -111, 122, -116, 122, -109, 122, -45, 122, -117, 122, -116, 122, -110, 122, -101, 122, -112, 122, -99, 122, -111, 122, -102, 122, -101, 122, -102, 122, -59, 122, -34, 122, -99, 122, -106, 122, -97, 122, -116, 122, -115, 122, -101, 122, -118, 122, -61, 122, -117, 122, -118, 122, -104, 122, -45, 122, -58}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2683, new byte[]{-1, -34, -1, -56, -1, -56, -1, -42, -1, -36}), this.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO);
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7522), new byte[]{-11, -3, -6, -94, 125, 16}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30060, new byte[]{-82, 37, -82, 38, -82, 56, -82, 50}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9405), new byte[]{52, 46, -102, 87, -51, 99, -26, -92, 115, 47, -71, -57, -36, -88}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18285), new byte[]{98, 80, 98, 94, 98, 87, 98, 64, 98, 90, 98, 93, 98, 83, 98, 105, 98, 77, 98, 78, 98, 100, 98, 67, 98, 78, 98, 72}));
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 112, new byte[]{-29, -37, -29, -113, -29, -61, -29, -55, -29, -53, -29, -49, -29, -120, -29, -48, -29, -39, -29, -53, -29, -54, -29, -51, -29, -126, -29, -57, -29, -55});
        String strReplace = UUID.randomUUID().toString().replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18063, new byte[]{-55, 25}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2054, new byte[0]));
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < 3) {
            jCurrentTimeMillis >>= 8;
            sb.insert(0, String.format(Locale.ROOT, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17631), new byte[]{5, -95, 5, -75, 5, -76, 5, -1}), Long.valueOf(255 & jCurrentTimeMillis)));
            i++;
            o0O0oO0O0oO0O0o0Oo = 102;
            if ((64 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1361463931);
                o0O0oO0O0oO0O0o0Oo = (iO0o0oOoOo0oOoO0o0O != -1361463931 ? iO0o0oOoOo0oOoO0o0O != -645765763 ? o0O0oO0O0oO0O0o0Oo + 86 : o0O0oO0O0oO0O0o0Oo : o0O0oO0O0oO0O0o0Oo + 128) & (-2);
            }
        }
        String str = strReplace.substring(0, 26) + ((Object) sb);
        StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str);
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21059), new byte[]{43, 15}));
        sbOO0oO0oOo0oO0oO0Oo.append(str.substring(16));
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2796), new byte[]{59, 88, 59, 82, 59, 88, 59, 82}));
        linkedHashMap.put(strO0o0oO0o0O0O0OoOo0, sbOO0oO0oOo0oO0oO0Oo.toString());
        return linkedHashMap;
    }

    public final boolean oO0o0O0O0o0o0oOo0o() {
        int i;
        int i2;
        if (TextUtils.isEmpty(this.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO)) {
            return false;
        }
        String str = this.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO;
        byte[] bArr = {66, -68, 66, -41, 66, -56, 66, -35, 66, -66, 66, -71, 66, -47, 66, -51, 66, -42, 66, -77, 66, -57};
        switch (1492951624 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -558207284:
                i = ((o0O0oO0O0oO0O0o0Oo + 18) & (-2)) + 146;
                break;
            case 813002444:
                i = ((o0O0oO0O0oO0O0o0Oo + 98) & (-2)) + 204;
                break;
            case 1115470066:
                i = o0O0oO0O0oO0O0o0Oo + 100;
                break;
            case 1492951624:
                i = o0O0oO0O0oO0O0o0Oo + 42;
                break;
            default:
                i = o0O0oO0O0oO0O0o0Oo + 176;
                break;
        }
        o0O0oO0O0oO0O0o0Oo = i & (-2);
        if (!str.matches(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15171), bArr)) || TextUtils.isEmpty(this.oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O)) {
            return false;
        }
        if ((o0O0oO0O0oO0O0o0Oo + 1) % 2 != 0) {
            return true;
        }
        switch (618655608 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1068536426:
                i2 = ((o0O0oO0O0oO0O0o0Oo + 176) & (-2)) + 116;
                break;
            case -666847818:
                i2 = ((o0O0oO0O0oO0O0o0Oo + 242) & (-2)) + 108;
                break;
            case 351995746:
                i2 = o0O0oO0O0oO0O0o0Oo + 94;
                break;
            case 618655608:
                i2 = o0O0oO0O0oO0O0o0Oo + 24;
                break;
            case 1355995096:
                i2 = o0O0oO0O0oO0O0o0Oo + 124;
                break;
            default:
                i2 = o0O0oO0O0oO0O0o0Oo + 218;
                break;
        }
        o0O0oO0O0oO0O0o0Oo = i2 & (-2);
        return true;
    }

    @Override // com.github.catvod.spider.Bili
    public String playerContent(String str, String str2, List<String> list) {
        String strOptString = o0o0o0OoOo0o0oO0oO.optString(str);
        String strConcat = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8321, new byte[]{-12, 61, 122, 94, 61, 97, 30, -6, -113, 54, 71, -104, -93, -2, -47, -57, 104, -107, 52, 10, 26, 84, 13, 48, 6, -19, -125, 46, 65, -49, 32, -72, -112, 10, 72, 93, 36, 118, -110, 100, -55, 40, -28, -32, -14, 46, -7, 77, -4, -65, 126, 48, -65, 11, 95, -28, 47, -8, 23, -53, 11, -106, -123, -108, -62, -45, -31, 18, -16, -42, 120, 44, -68, 91, 94, 57, 47, 120, 23, -22, 11, -3, 5, -114, 2, -103, -127, 28, 64, -127}).concat(str2.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14895), new byte[]{41, 123, -108, -27, 74, 34, -91, 30}))[1]);
        StringBuilder sb = new StringBuilder();
        sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21968, new byte[]{-10, -40, -10, -37, -10, -59, -10, -45, -10, -43, -10, -105, -10, -127, -10, -128, -10, -60, -10, -50, -10, -97, -10, -63, -10, -51, -10, -55, -10, -49, -10, -127, -10, -63, -10, -54, -10, -121, -10, -118, -10, -102}));
        sb.append(str2);
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-10, 112, -10, 39, -10, 56, -10, 107}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11166), sb, strOptString);
        String strOo0O0o0oO0o0oOoOo0 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{22, -9, 22, -91, 22, -88, 22, -95, 22, -76, 22, -20, 22, -68, 22, -95, 22, -75}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31674, sb);
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(strOo0O0o0oO0o0oOoOo0);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0();
        ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8377, new byte[]{75, 38, 49, -67}));
        ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0(strConcat);
        o0oOoOoO0O0O0O0o0O.O0OoO0OoOoOo0oO0oO(Arrays.asList(ooo0oo0oo0oo0o0oo0));
        o0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O();
        o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(Bili.getHeader());
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public JSONArray search(String str, String str2) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26646), new byte[]{-69, 36, 93, -50, -82, -76, 87, 24, 43, -42, -107, -78, -54, -78, 101, 2, 50, -62, -103, 45, -52, -53}), str2);
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8874, new byte[]{117, 76, 117, 92, 117, 89, 117, 90}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8633, new byte[]{80, 24}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21107), new byte[]{81, 33, 81, 47, 81, 51, 81, 61, 81, 37, 81, 56, 81, 46}), str);
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3056), new byte[]{40, 90, 40, 92, 40, 118, 40, 65, 40, 75}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(32));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28333), new byte[]{-47, -102, -47, -120, -47, -113, -47, -78, -47, -127, -47, -126, -47, -114, -47, -116, -47, -103, -47, -124, -47, -126, -47, -125}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12973, new byte[]{81, 96, -88, -100, 84, 103, -86, 26, 85, 35, 42, -65, -107, 113}));
        return new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12948), new byte[]{-112, 38, 72, 83, -92, 103, -46, 121, 105, 119, -76, -72, 90, 110, -83, 15, -42, -15, 107, 56, -75, -51, 90, -4, 45, 11, -106, -35, 75, 54, -91, -60, 82, -76, -87, 2, -44, -39, -22, 51, -11, 3, 122, -11, -67, 36, 94, -56, -81, 125, 87, -47, -85, -5, -43, -99, 106, -112, -75, 24, 90, -112, 45, 55, 22, -63, 11, 35, 5, -50, -126, -89, 65, 12, 32, -44, -112, 57, -56, 72, 100, 57, -78, 124, 89, 103, 44, -21, 22, 110, -117, 83, -59, -11, 98, -87, -79, 22, 88, -47, -84, 49, 86, 3, -85, 98, -43, -14, 106, -75, 53, 7, -102, -114}).concat(Bili.o0o0oO0o0O0O0OoOo0.o0OoO0oO0oOoO0O0oO(linkedHashMap)), null, Bili.getHeader())).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2539, new byte[]{-118, -83, 69, 5, 34, -58, -111, 56})).optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7568), new byte[]{-2, 21, -2, 3, -2, 22, -2, 17, -2, 15, -2, 22}));
    }

    @Override // com.github.catvod.spider.Bili
    public String searchContent(String str, boolean z) throws JSONException {
        JSONArray jSONArraySearch = search(str, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31603, new byte[]{-98, 59, -98, 50, -98, 48, -98, 60, -98, 51, -98, 12, -98, 50, -98, 48, -98, 48, -98, 56, -98, 41, -98, 48, -98, 51}));
        JSONArray jSONArraySearch2 = search(str, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16931, new byte[]{7, 25, 7, 16, 7, 18, 7, 30, 7, 17, 7, 46, 7, 20, 7, 7}));
        ArrayList arrayList = new ArrayList();
        O0o0oOoOo0oOoO0o0O(jSONArraySearch, arrayList);
        O0o0oOoOo0oOoO0o0O(jSONArraySearch2, arrayList);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }
}
