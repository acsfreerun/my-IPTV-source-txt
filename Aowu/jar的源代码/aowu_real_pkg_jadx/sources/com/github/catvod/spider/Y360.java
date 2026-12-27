package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.Y360;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0oO0oOoOoOoO0oO0O;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0oO0O0O0oO0O0;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Y360 extends Spider {
    public static int o0o0o0oOoO0oOo0OoO = 2051239680;
    public final String O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6334), new byte[]{-123, 120, -123, 100, -123, 100, -123, 96, -123, 99, -123, 42, -123, 63, -123, 63, -123, 103, -123, 103, -123, 103, -123, 62, -123, 35, -123, 38, -123, 32, -123, 123, -123, 113, -123, 126, -123, 62, -123, 115, -123, 127, -123, 125});
    public final String O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26109), new byte[]{122, -61, 122, -33, 122, -33, 122, -37, 122, -40, 122, -111, 122, -124, 122, -124, 122, -54, 122, -37, 122, -62, 122, -123, 122, -36, 122, -50, 122, -55, 122, -123, 122, -104, 122, -99, 122, -101, 122, -64, 122, -54, 122, -59, 122, -123, 122, -56, 122, -60, 122, -58});
    public String O0oOoOoO0O0O0O0o0O;

    public static String O0O0o0OoOo0oO0oO0o(JSONObject jSONObject, String str, boolean z) {
        String strOptString;
        String strOptString2;
        int i;
        int i2;
        int i3;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30805, new byte[]{-47, 23, -47, 27, -47, 24, -47, 16, -47, 2, -47, 26, -47, 20, -47, 20, -47, 10, -47, 30, -47, 21, -47, 17}));
        JSONArray jSONArrayOptJSONArray = (!z || jSONObjectOptJSONObject == null) ? jSONObject.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12586), new byte[]{-124, -77, -124, -78, -124, -79, -124, -74, -124, -94, -124, -69, -124, -93, -124, -78, -124, -89, -124, -66, -124, -92, -124, -72, -124, -77, -124, -78})) : jSONObjectOptJSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null && jSONObjectOptJSONObject != null) {
            jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(str);
        }
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-988), new byte[]{-64, -65, 96, 8, 48, 80, 24, 122, 12, 120, -122, 106, -61, 119, -31, -28, -16, -80, 120, 9, -68, 67, -34, 119, -17, 104, 119, -29}));
        }
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14802), new byte[0]);
        }
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i4);
            if (jSONObjectOptJSONObject2 == null) {
                int i5 = o0o0o0oOoO0oOo0OoO;
                if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i5, 8, 7, 1, i5) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                    switch (653647646 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                        case -2068293347:
                            i3 = o0o0o0oOoO0oOo0OoO + 144;
                            break;
                        case -826080002:
                            i3 = ((o0o0o0oOoO0oOo0OoO + 104) & (-2)) + 24;
                            break;
                        case -762292475:
                            i3 = o0o0o0oOoO0oOo0OoO + 126;
                            break;
                        case 653647646:
                            i3 = o0o0o0oOoO0oOo0OoO + 134;
                            break;
                        case 1991434371:
                            i3 = o0o0o0oOoO0oOo0OoO;
                            break;
                        default:
                            i3 = o0o0o0oOoO0oOo0OoO + 26;
                            break;
                    }
                    o0o0o0oOoO0oOo0OoO = i3 & (-2);
                }
            } else {
                if (z) {
                    strOptString = jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8026), new byte[]{74, -117, 74, -105, 74, -102, 74, -126, 74, -105, 74, -110, 74, -107, 74, -112, 74, -92, 74, -107, 74, -114, 74, -106}));
                    int i6 = o0o0o0oOoO0oOo0OoO;
                    if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i6, 2, 7, 1, i6) == 0) {
                        switch (529144882 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                            case -2057419064:
                                i2 = ((o0o0o0oOoO0oOo0OoO + 118) & (-2)) + 222;
                                break;
                            case -1570000177:
                                i2 = ((o0o0o0oOoO0oOo0OoO + 108) & (-2)) + 90;
                                break;
                            case 239817390:
                                i2 = ((o0o0o0oOoO0oOo0OoO + 108) & (-2)) + 20;
                                break;
                            case 529144882:
                                i2 = o0o0o0oOoO0oOo0OoO + 80;
                                break;
                            default:
                                i2 = o0o0o0oOoO0oOo0OoO + 250;
                                break;
                        }
                        o0o0o0oOoO0oOo0OoO = i2 & (-2);
                    }
                } else {
                    strOptString = jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25662), new byte[]{21, 33, -118, -58, -59, 62, -30, -52}));
                }
                if (TextUtils.isEmpty(strOptString)) {
                    if (z) {
                        strOptString2 = jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23782), new byte[]{113, -82, 113, -95, 113, -83, 113, -91}));
                        if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                            switch (1749165640 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                                case 776226923:
                                    i = ((o0o0o0oOoO0oOo0OoO + 190) & (-2)) + 144;
                                    break;
                                case 1036847628:
                                    i = ((o0o0o0oOoO0oOo0OoO + 108) & (-2)) + 134;
                                    break;
                                case 1599758412:
                                    i = o0o0o0oOoO0oOo0OoO + 2;
                                    break;
                                case 1749165640:
                                    i = o0o0o0oOoO0oOo0OoO + 114;
                                    break;
                                case 2055174998:
                                    i = ((o0o0o0oOoO0oOo0OoO + 142) & (-2)) + 16;
                                    break;
                                default:
                                    i = o0o0o0oOoO0oOo0OoO + 210;
                                    break;
                            }
                            o0o0o0oOoO0oOo0OoO = i & (-2);
                        }
                    } else {
                        strOptString2 = jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22880, new byte[]{-102, 113, -102, 108, -102, 98, -102, 123, -102, 105, -102, 109, -102, 105, -102, 109, -102, 86, -102, 102, -102, 126, -102, 103}));
                    }
                    strOptString = strOptString2;
                }
                String strOptString3 = jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20537), new byte[]{10, 12, -123, 78, -62, -14}));
                if (!TextUtils.isEmpty(strOptString)) {
                    if (TextUtils.isEmpty(strOptString3)) {
                        o0o0o0oOoO0oOo0OoO = 12;
                    } else {
                        if (sb.length() > 0) {
                            sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26822), new byte[]{31, -28}));
                        }
                        sb.append(oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(strOptString));
                        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8856), new byte[]{-100, 120}));
                        sb.append(oOo0Oo0oO0Oo0O0Oo0(strOptString3));
                    }
                }
            }
        }
        return sb.toString();
    }

    public static oO0Oo0oO0O0O0oO0O0 O0OoO0OoOoOo0oO0oO(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17425, new byte[]{127, 117, 127, 105, 127, 100, 127, 124, 127, 105, 127, 108, 127, 107, 127, 110, 127, 118, 127, 97, 127, 96, 127, 113, 127, 100, 127, 108, 127, 105}));
        if (jSONObjectOptJSONObject == null) {
            return new oO0Oo0oO0O0O0oO0O0(str, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23722, new byte[0]));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject2 == null) {
            return new oO0Oo0oO0O0O0oO0O0(str, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9948, new byte[0]));
        }
        String strOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23672, new byte[]{-77, 49, 89, -49, 44, -77, 22, 11, 11, 64, -123, -10, -62, -71, -31, 57, 112, -58, 56, 43, 28, 64})));
        if (TextUtils.isEmpty(strOOo0Oo0oO0Oo0O0Oo0)) {
            return new oO0Oo0oO0O0O0oO0O0(str, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27745), new byte[0]));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7141, new byte[]{-56, 58, -56, 39, -56, 58, -56, 34, -56, 43})));
        return new oO0Oo0oO0O0O0oO0O0(str, O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{-107, 76}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24699, sb, strOOo0Oo0oO0Oo0O0Oo0));
    }

    public static String O0o0oOoOo0oOoO0o0O(String str) {
        int i;
        int i2;
        int i3;
        switch ((-168366239) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1715264983:
                i = o0o0o0oOoO0oOo0OoO + 214;
                break;
            case -628017775:
            case 716564618:
                i = o0o0o0oOoO0oOo0OoO + 82;
                break;
            case -168366239:
                i = o0o0o0oOoO0oOo0OoO + 132;
                break;
            case 1060562031:
                i = o0o0o0oOoO0oOo0OoO + 240;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 48;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        if (TextUtils.isEmpty(str)) {
            byte[] bArr = new byte[0];
            int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30602);
            int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1617496062;
            o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != 394067480 ? iO0o0oOoOo0oOoO0o0O != 1617496062 ? o0o0o0oOoO0oOo0OoO + 230 : o0o0o0oOoO0oOo0OoO + 156 : ((o0o0o0oOoO0oOo0OoO + 2) & (-2)) + 136) & (-2);
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0o0o0oOoO0oOo0OoO, bArr);
        }
        byte[] bArr2 = {14, -112};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9062);
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-311626940);
        o0o0o0oOoO0oOo0OoO = (iO0Oo0o0O0o0o0o0O0o != -386943461 ? iO0Oo0o0O0o0o0o0O0o != -311626940 ? iO0Oo0o0O0o0o0o0O0o != 1740105057 ? o0o0o0oOoO0oOo0OoO + 8 : o0o0o0oOoO0oOo0OoO + 70 : o0o0o0oOoO0oOo0OoO + 10 : ((o0o0o0oOoO0oOo0OoO + 186) & (-2)) + 208) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iOOoO0O0O0o0oOoOoO0, bArr2);
        int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1025307824;
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O2 != 278626777 ? iO0o0oOoOo0oOoO0o0O2 != 1025307824 ? o0o0o0oOoO0oOo0OoO + 168 : o0o0o0oOoO0oOo0OoO + 138 : o0o0o0oOoO0oOo0OoO + 50) & (-2);
        if (str.startsWith(strOO0o0o0O0O0oOoOo0o)) {
            byte[] bArr3 = {1, 42};
            int iO0o0oOoOo0oOoO0o0O3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26177);
            int iO0o0oOoOo0oOoO0o0O4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-126205953);
            o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O4 != -1147710843 ? iO0o0oOoOo0oOoO0o0O4 != -126205953 ? iO0o0oOoOo0oOoO0o0O4 != 212184652 ? o0o0o0oOoO0oOo0OoO + 48 : ((o0o0o0oOoO0oOo0OoO + 242) & (-2)) + 220 : o0o0o0oOoO0oOo0OoO + 182 : o0o0o0oOoO0oOo0OoO + 202) & (-2);
            str = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0oOoOo0oOoO0o0O3, bArr3).concat(str);
        }
        if (str.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11788, new byte[]{-2, 117, -1, 122, 127, -13, 63, -77}))) {
            return str;
        }
        switch (670753177 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1274675603:
                i2 = o0o0o0oOoO0oOo0OoO + 114;
                break;
            case -877035725:
                i2 = o0o0o0oOoO0oOo0OoO + 116;
                break;
            case 670753177:
                i2 = o0o0o0oOoO0oOo0OoO + 186;
                break;
            case 1251336893:
                i2 = o0o0o0oOoO0oOo0OoO + 10;
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 136;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i2 & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12532), new byte[]{-15, 20, -8, -54, -4, 43, -2, 95, 127, 100});
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2021524300);
        o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo != -2021524300 ? iO0O0oO0O0oO0O0o0Oo != -1643826749 ? iO0O0oO0O0oO0O0o0Oo != -1595878648 ? o0o0o0oOoO0oOo0OoO + 50 : o0o0o0oOoO0oOo0OoO + 12 : o0o0o0oOoO0oOo0OoO + 186 : o0o0o0oOoO0oOo0OoO + 198) & (-2);
        switch ((-1860154168) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1860154168:
                i3 = o0o0o0oOoO0oOo0OoO + 166;
                break;
            case -667971798:
                i3 = o0o0o0oOoO0oOo0OoO + 68;
                break;
            case 787870807:
                i3 = o0o0o0oOoO0oOo0OoO + 136;
                break;
            case 1308316828:
                i3 = o0o0o0oOoO0oOo0OoO + 64;
                break;
            case 2074768618:
                i3 = ((o0o0o0oOoO0oOo0OoO + 196) & (-2)) + 212;
                break;
            default:
                i3 = o0o0o0oOoO0oOo0OoO + 142;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i3 & (-2);
        return strOO0o0O0O0o0o0oOo0o.concat(str);
    }

    public static String o0OoO0oO0oOoO0O0oO(JSONArray jSONArray) {
        int i;
        int i2;
        switch (1860799210 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -882630163:
                i = o0o0o0oOoO0oOo0OoO + 242;
                break;
            case 389684899:
                i = ((o0o0o0oOoO0oOo0OoO + 54) & (-2)) + 222;
                break;
            case 939248956:
                i = o0o0o0oOoO0oOo0OoO + 74;
                break;
            case 1860799210:
                i = o0o0o0oOoO0oOo0OoO + 216;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 238;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        int i3 = 0;
        if (jSONArray == null) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5828), new byte[0]);
        }
        StringBuilder sb = new StringBuilder();
        while (i3 < jSONArray.length()) {
            if (i3 > 0) {
                sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24291, new byte[]{-101, -94}));
            }
            sb.append(jSONArray.optString(i3));
            i3++;
            o0o0o0oOoO0oOo0OoO = 2;
            if ((13 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                switch ((-861830827) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -1643040564:
                        i2 = ((o0o0o0oOoO0oOo0OoO + 60) & (-2)) + 4;
                        break;
                    case -861830827:
                        i2 = o0o0o0oOoO0oOo0OoO + 104;
                        break;
                    case -288225341:
                        i2 = o0o0o0oOoO0oOo0OoO + 246;
                        break;
                    case 1813527487:
                        i2 = ((o0o0o0oOoO0oOo0OoO + 238) & (-2)) + 66;
                        break;
                    default:
                        i2 = o0o0o0oOoO0oOo0OoO + 128;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i2 & (-2);
            }
        }
        return sb.toString();
    }

    public static ArrayList o0o0o0oOoO0oOo0OoO(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                arrayList.add(next);
            }
            if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2141319277;
                o0o0o0oOoO0oOo0OoO = (iO0o0o0oOoO0oOo0OoO != -129729244 ? iO0o0o0oOoO0oOo0OoO != 85103388 ? iO0o0o0oOoO0oOo0OoO != 2141319277 ? o0o0o0oOoO0oOo0OoO + 64 : o0o0o0oOoO0oOo0OoO + 102 : o0o0o0oOoO0oOo0OoO + 50 : o0o0o0oOoO0oOo0OoO + 70) & (-2);
            }
        }
        return arrayList;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10401, new byte[0]);
        }
        if (str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8379, new byte[]{85, 80, 85, 71, 85, 94, 85, 65, 85, 88, 85, 2}))) {
            if (str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8882, new byte[]{69, 82, 69, 76, 69, 66, 69, 26}))) {
                int iIndexOf = str.indexOf(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30322, new byte[]{-84, 92, 86, 79, 43, 123, 21, -23, -118, -94, 69, 17}));
                if (iIndexOf != -1) {
                    return str.substring(0, iIndexOf);
                }
            }
        }
        int iIndexOf2 = str.indexOf(63);
        if (iIndexOf2 != -1) {
            return str.substring(0, iIndexOf2);
        }
        o0o0o0oOoO0oOo0OoO = 38;
        if ((31 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
            int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 224860474;
            if (iO0o0o0oOoO0oOo0OoO != -1455874013) {
                if (iO0o0o0oOoO0oOo0OoO == 224860474) {
                    o0o0o0oOoO0oOo0OoO = (o0o0o0oOoO0oOo0OoO + 78) & (-2);
                    return str;
                }
                if (iO0o0o0oOoO0oOo0OoO != 1887108094) {
                    o0o0o0oOoO0oOo0OoO = (o0o0o0oOoO0oOo0OoO + 48) & (-2);
                    return str;
                }
                o0o0o0oOoO0oOo0OoO = (((o0o0o0oOoO0oOo0OoO + 88) & (-2)) + 224) & (-2);
                return str;
            }
            o0o0o0oOoO0oOo0OoO = (o0o0o0oOoO0oOo0OoO + 158) & (-2);
        }
        return str;
    }

    public final O0oO0oOoOoOoO0oO0O O0oOoOoO0O0O0O0o0O(int i, int i2, String str, String str2, String str3, String str4) {
        try {
            HashMap map = new HashMap();
            map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3890), new byte[]{-112, -97, -112, -100, -112, -118}), str);
            map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16535, new byte[]{119, -29, 119, -18}), str2);
            map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29764, new byte[]{-27, 67, -27, 89, -27, 68, -27, 85}), str3);
            if (TextUtils.isEmpty(str4)) {
                map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28410), new byte[]{-44, 84, -22, 103, -11, 104, 122, -10, -67, 54}), String.valueOf(i));
                map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20117, new byte[]{103, -66, 103, -76, 103, -67}), String.valueOf(i2));
            } else {
                map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19313, new byte[]{-80, 2, -80, 30, -80, 26, -80, 9}), str4);
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(this.O0o0oOoOo0oOoO0o0O + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28083, new byte[]{-32, -82, -16, 54, 120, 17, -68, 63, 94, 108, -81, 97, -41, -10, 107, -96, -75, -119, -38, -100}), map, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0OoO0OoOoOo0oO0oO))).optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30312, new byte[]{-65, 124, -65, 121, -65, 108, -65, 121}));
            if (jSONObjectOptJSONObject != null) {
                return new O0oO0oOoOoOoO0oO0O(O0O0o0OoOo0oO0oO0o(jSONObjectOptJSONObject, str3, TextUtils.isEmpty(str4)));
            }
            return new O0oO0oOoOoOoO0oO0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30367), new byte[0]));
        } catch (Exception unused) {
            return new O0oO0oOoOoOoO0oO0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-222), new byte[0]));
        }
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
        String strOptString;
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26264, new byte[]{79, -86, 79, -88, 79, -67, 79, -96, 79, -83}), str);
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8024), new byte[]{86, -123, 86, -108, 86, -110, 86, -112, 86, -101, 86, -102}), str2);
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26255), new byte[]{-99, -83, -99, -66, -99, -79, -99, -76}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26439), new byte[]{111, -125, 55, -103, 27, -110, -115, -107, -58, -105, 99, 16, 49, -53}));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28843), new byte[]{-39, -21, -39, -16, -39, -32, -39, -2}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25001), new byte[]{-52, -117, -52, -116}));
        map2.putAll(map);
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0o0oOoOo0oOoO0o0O);
        JSONArray jSONArray = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{94, -91, -81, 51, 87, -109, -85, -2, -43, -114, 106, -99, 53, 22, 26, -55, 13, 59, 6, -35, 3, 120, 1, -57, -128, -68, 64, 25, 32, 65}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32133, sb), map2, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0OoO0OoOoOo0oO0oO))).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27446, new byte[]{4, 87, 4, 83, 4, 69, 4, 81})).getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32709, new byte[]{-10, -124, -10, -121, -10, -99, -10, -125, -10, -120, -10, -97}));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str);
            sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23303), new byte[]{-86, 35, -86, 34}));
            sbOO0oO0oOo0oO0oO0Oo.append(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27187, new byte[]{21, 18, 21, 31})));
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(sbOO0oO0oOo0oO0oO0Oo.toString());
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26347), new byte[]{67, 82, 33, -6, -112, -67, 72, 8, 36, 87})));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(O0o0oOoOo0oOoO0o0O(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4071), new byte[]{123, -86, 61, -117, 30, -124, -113, 28, -57, -50}))));
            if (jSONObject.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28662), new byte[]{120, -116, 120, -120, 120, -110, 120, -108, 120, -101, 120, -109}))) {
                String strOptString2 = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32301, new byte[]{61, 56, 61, 61, 61, 36, 61, 35, 61, 43, 61, 34}));
                if (strOptString2.equals(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22368, new byte[]{-114, 38, -114, 61, -114, 38, -114, 51, -114, 62})))) {
                    strOptString = strOptString2.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30397, new byte[]{-125, 10, 68, -92}));
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-82, 82, -83, 22, 73, 85}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8568, sb2, strOptString2);
                    strOptString = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{74, -49}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10796, sb2);
                }
            } else {
                strOptString = jSONObject.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23979), new byte[]{-12, -74, -12, -94, -12, -89})) ? jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26557), new byte[]{-8, -101, -8, -114, -8, -120})) : com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19707, new byte[0]);
            }
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(strOptString);
            arrayList.add(oo0o0o0o0oooo0o0oo);
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v69, types: [java.util.ArrayList] */
    public String detailContent(List<String> list) throws JSONException {
        ?? arrayList;
        final String[] strArr;
        String[] strArrSplit = list.get(0).split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7348), new byte[]{-121, 25, -121, 24}));
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19127), new byte[]{-37, -109, -37, -112, -37, -122}), strArrSplit[0]);
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4327), new byte[]{59, 50, 59, 63}), strArrSplit[1]);
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0o0oOoOo0oOoO0o0O);
        final JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-82, 93, -82, 4, -82, 67, -82, 93, -82, 22, -82, 23, -82, 6, -82, 19, -82, 27, -82, 30}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7637, sb), map, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0OoO0OoOoOo0oO0oO))).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17293), new byte[]{-90, -68, -90, -72, -90, -82, -90, -70}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(O0o0oOoOo0oOoO0o0O(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16462, new byte[]{-59, 49, -59, 54, -59, 60, -59, 49, -59, 61, -59, 36, -59, 55, -59, 32}))));
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24157), new byte[]{27, 71, 27, 91, 27, 69, 27, 92, 27, 82})));
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22157), new byte[]{-77, -106, -77, -106, -77, -125, -77, -110, -77, -124, -77, -98, -77, -124, -77, -127, -77, -109, -77, -108, -77, -106})));
        oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10263), new byte[]{-7, -27, -7, -31, -7, -11, -7, -14, -7, -16, -7, -28, -7, -10})));
        oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(o0OoO0oO0oOoO0O0oO(jSONObject.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17138, new byte[]{-65, -118, -65, -120, -65, -97, -65, -124, -65, -103}))));
        oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(o0OoO0oO0oOoO0O0oO(jSONObject.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17419, new byte[]{75, 126, 75, 109, 75, 122, 75, 126}))));
        oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(o0OoO0oO0oOoO0O0oO(jSONObject.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23323, new byte[]{116, 85, 116, 88, 116, 67, 116, 84, 116, 82, 116, 69, 116, 94, 116, 67}))));
        oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(o0OoO0oO0oOoO0O0oO(jSONObject.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 622, new byte[]{-35, -44, -35, -41, -35, -51, -35, -45, -35, -40, -35, -33, -35, -34, -35, -54, -35, -44, -35, -41, -35, -36, -35, -64, -35, -52}))));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15905), new byte[]{-91, 122, 82, -31, -87, 42, -44, -42, 106, 33, -75, 65, 90, -6, -83, 44, -42, -54}));
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5454, new byte[]{-95, -76}).equals(strArrSplit[0])) {
            arrayList = new ArrayList();
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15667, new byte[]{88, -18, 88, -6, 88, -1}));
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next)) {
                        arrayList.add(next);
                    }
                }
            }
        } else {
            arrayList = Collections.EMPTY_LIST;
        }
        final List list2 = arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (jSONObjectOptJSONObject != null) {
            ArrayList arrayListO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO(jSONObjectOptJSONObject);
            int size = arrayListO0o0o0oOoO0oOo0OoO.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                final String str = (String) arrayListO0o0o0oOoO0oOo0OoO.get(i);
                final int iOptInt = jSONObjectOptJSONObject.optInt(str);
                if (iOptInt <= 0) {
                    i = i2;
                } else {
                    if (iOptInt == 1) {
                        final int i3 = 0;
                        arrayList2.add(AwInit.O0o0oOoOo0oOoO0o0O.submit(new Callable(this) { // from class: com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0oOoOo0oOoO0o0o0O
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                int i4 = i3;
                                String str2 = str;
                                JSONObject jSONObject2 = jSONObject;
                                switch (i4) {
                                }
                                return Y360.O0OoO0OoOoOo0oO0oO(str2, jSONObject2);
                            }
                        }));
                        strArr = strArrSplit;
                    } else {
                        strArr = strArrSplit;
                        arrayList2.add(AwInit.O0o0oOoOo0oOoO0o0O.submit(new Callable() { // from class: com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoO0O0o0OoOoOoO
                            /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
                            @Override // java.util.concurrent.Callable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object call() {
                                /*
                                    r12 = this;
                                    java.lang.String[] r0 = r2
                                    r1 = 0
                                    r4 = r0[r1]
                                    r9 = 1
                                    r5 = r0[r9]
                                    java.util.ArrayList r0 = new java.util.ArrayList
                                    r0.<init>()
                                    int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()
                                    r10 = 2
                                    byte[] r3 = new byte[r10]
                                    r3 = {x00c4: FILL_ARRAY_DATA , data: [-89, 123} // fill-array
                                    r2 = r2 ^ 31343(0x7a6f, float:4.3921E-41)
                                    java.lang.String r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, r3)
                                    boolean r2 = r2.equals(r4)
                                    com.github.catvod.spider.Y360 r3 = r12.o0OoO0oO0oOoO0O0oO
                                    java.lang.String r6 = r3
                                    if (r2 == 0) goto L4f
                                    java.util.List r2 = r5
                                    int r7 = r2.size()
                                    if (r7 <= 0) goto L4f
                                    java.util.Iterator r8 = r2.iterator()
                                L33:
                                    boolean r2 = r8.hasNext()
                                    if (r2 == 0) goto L75
                                    java.lang.Object r2 = r8.next()
                                    r7 = r2
                                    java.lang.String r7 = (java.lang.String) r7
                                    java.util.concurrent.ThreadPoolExecutor r9 = com.github.catvod.spider.AwInit.O0o0oOoOo0oOoO0o0O
                                    com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0o0OoOo0o0oO0o0Oo r2 = new com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0o0OoOo0o0oO0o0Oo
                                    r2.<init>()
                                    java.util.concurrent.Future r2 = r9.submit(r2)
                                    r0.add(r2)
                                    goto L33
                                L4f:
                                    r7 = 1
                                L50:
                                    int r2 = r4
                                    if (r7 > r2) goto L75
                                    int r8 = r2 - r7
                                    int r8 = r8 + r9
                                    r11 = 200(0xc8, float:2.8E-43)
                                    if (r8 < r11) goto L5c
                                    goto L5e
                                L5c:
                                    r11 = 50
                                L5e:
                                    int r11 = r11 + r7
                                    int r11 = r11 - r9
                                    int r8 = java.lang.Math.min(r11, r2)
                                    java.util.concurrent.ThreadPoolExecutor r11 = com.github.catvod.spider.AwInit.O0o0oOoOo0oOoO0o0O
                                    com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.o0oO0o0Oo0Oo0OoO0o r2 = new com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.o0oO0o0Oo0Oo0OoO0o
                                    r2.<init>()
                                    java.util.concurrent.Future r2 = r11.submit(r2)
                                    r0.add(r2)
                                    int r7 = r8 + 1
                                    goto L50
                                L75:
                                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                                    r2.<init>()
                                    int r3 = r0.size()
                                L7e:
                                    if (r1 >= r3) goto Lba
                                    java.lang.Object r4 = r0.get(r1)
                                    int r1 = r1 + 1
                                    java.util.concurrent.Future r4 = (java.util.concurrent.Future) r4
                                    java.lang.Object r4 = r4.get()     // Catch: java.lang.Exception -> Lb2
                                    com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0oO0oOoOoOoO0oO0O r4 = (com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0oO0oOoOoOoO0oO0O) r4     // Catch: java.lang.Exception -> Lb2
                                    if (r4 == 0) goto L7e
                                    java.lang.String r5 = r4.o0OoO0oO0oOoO0O0oO     // Catch: java.lang.Exception -> Lb2
                                    boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> Lb2
                                    if (r5 == 0) goto L99
                                    goto L7e
                                L99:
                                    int r5 = r2.length()     // Catch: java.lang.Exception -> Lb2
                                    if (r5 <= 0) goto Lb4
                                    byte[] r5 = new byte[r10]     // Catch: java.lang.Exception -> Lb2
                                    r5 = {x00ca: FILL_ARRAY_DATA , data: [-86, 1} // fill-array     // Catch: java.lang.Exception -> Lb2
                                    int r7 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()     // Catch: java.lang.Exception -> Lb2
                                    r7 = r7 ^ 27386(0x6afa, float:3.8376E-41)
                                    java.lang.String r5 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, r5)     // Catch: java.lang.Exception -> Lb2
                                    r2.append(r5)     // Catch: java.lang.Exception -> Lb2
                                    goto Lb4
                                Lb2:
                                    goto L7e
                                Lb4:
                                    java.lang.String r4 = r4.o0OoO0oO0oOoO0O0oO     // Catch: java.lang.Exception -> Lb2
                                    r2.append(r4)     // Catch: java.lang.Exception -> Lb2
                                    goto L7e
                                Lba:
                                    com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0oO0O0O0oO0O0 r0 = new com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0oO0O0O0oO0O0
                                    java.lang.String r1 = r2.toString()
                                    r0.<init>(r6, r1)
                                    return r0
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoO0O0o0OoOoOoO.call():java.lang.Object");
                            }
                        }));
                    }
                    strArrSplit = strArr;
                    i = i2;
                }
            }
        } else {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28886, new byte[]{-33, -108, -33, -119, -33, -121, -33, -98, -33, -116, -33, -120, -33, -116, -33, -120, -33, -97, -33, -119, -33, -117, -33, -101, -33, -119, -33, -128, -33, -122}));
            if (jSONObjectOptJSONObject3 != null) {
                ArrayList arrayListO0o0o0oOoO0oOo0OoO2 = o0o0o0oOoO0oOo0OoO(jSONObjectOptJSONObject3);
                int size2 = arrayListO0o0o0oOoO0oOo0OoO2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj = arrayListO0o0o0oOoO0oOo0OoO2.get(i4);
                    i4++;
                    final String str2 = (String) obj;
                    final int i5 = 1;
                    arrayList2.add(AwInit.O0o0oOoOo0oOoO0o0O.submit(new Callable(this) { // from class: com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0oOoOo0oOoO0o0o0O
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            int i42 = i5;
                            String str22 = str2;
                            JSONObject jSONObject2 = jSONObject;
                            switch (i42) {
                            }
                            return Y360.O0OoO0OoOoOo0oO0oO(str22, jSONObject2);
                        }
                    }));
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        int size3 = arrayList2.size();
        int i6 = 0;
        while (i6 < size3) {
            Object obj2 = arrayList2.get(i6);
            i6++;
            oO0Oo0oO0O0O0oO0O0 oo0oo0oo0o0o0oo0o0 = (oO0Oo0oO0O0O0oO0O0) ((Future) obj2).get();
            if (oo0oo0oo0o0o0oo0o0 != null) {
                String str3 = oo0oo0oo0o0o0oo0o0.oOo0Oo0oO0Oo0O0Oo0;
                if (!TextUtils.isEmpty(str3)) {
                    if (sb2.length() > 0) {
                        sb2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5097, new byte[]{-123, -10, 66, -51, -95, 80}));
                        sb3.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30773, new byte[]{17, 50, 17, 51, 17, 48}));
                    }
                    sb2.append(oo0oo0oo0o0o0oo0o0.o0OoO0oO0oOoO0O0oO);
                    sb3.append(str3);
                }
            }
        }
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(sb2.toString());
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(sb3.toString());
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) {
        int i;
        switch (1225127917 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case 813030110:
                i = o0o0o0oOoO0oOo0OoO + 176;
                break;
            case 1131984886:
                i = o0o0o0oOoO0oOo0OoO + 42;
                break;
            case 1225127917:
                i = o0o0o0oOoO0oOo0OoO + 228;
                break;
            case 1634302705:
                i = o0o0o0oOoO0oOo0OoO + 82;
                break;
            case 1800984839:
                i = ((o0o0o0oOoO0oOo0OoO + 210) & (-2)) + 22;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 184;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        return com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(this.O0oOoOoO0O0O0O0o0O);
    }

    public String homeVideoContent() throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0o0oOoOo0oOoO0o0O);
        byte[] bArr = {30, 13, -113, 103, -57, -71, -29, -21, -15, -112, -8, -112, 124, 22, 62, 87, -97, 33, 79, -20, -89, -90, 83, -105, 41, -52, 20, -55};
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8810;
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2089506915;
        o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo != 589344180 ? iO0O0oO0O0oO0O0o0Oo != 2089506915 ? o0o0o0oOoO0oOo0OoO + 200 : o0o0o0oOoO0oOo0OoO + 236 : ((o0o0o0oOoO0oOo0OoO + 22) & (-2)) + 80) & (-2);
        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0oOoOo0oOoO0o0O, bArr));
        switch (1243242036 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1853225870:
                i = ((o0o0o0oOoO0oOo0OoO + 42) & (-2)) + 132;
                break;
            case -492973192:
                i = ((o0o0o0oOoO0oOo0OoO + 194) & (-2)) + 180;
                break;
            case 82969360:
                i = ((o0o0o0oOoO0oOo0OoO + 64) & (-2)) + 78;
                break;
            case 1054812106:
                i = o0o0o0oOoO0oOo0OoO + 48;
                break;
            case 1243242036:
                i = o0o0o0oOoO0oOo0OoO + 244;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 156;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        String string = sb.toString();
        LinkedHashMap linkedHashMapOOo0oO0oOo0Oo0o0oO = oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0OoO0OoOoOo0oO0oO);
        switch ((-486807589) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -486807589:
                i2 = o0o0o0oOoO0oOo0OoO + 218;
                break;
            case 1201331200:
                i2 = o0o0o0oOoO0oOo0OoO + 214;
                break;
            case 1460956874:
                i2 = o0o0o0oOoO0oOo0OoO + 148;
                break;
            case 2034729004:
                i2 = o0o0o0oOoO0oOo0OoO + 84;
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 210;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i2 & (-2);
        JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(string, null, linkedHashMapOOo0oO0oOo0Oo0o0oO));
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-191306583);
        o0o0o0oOoO0oOo0OoO = (iO0o0o0oOoO0oOo0OoO != -1291067475 ? iO0o0o0oOoO0oOo0OoO != -191306583 ? o0o0o0oOoO0oOo0OoO + 136 : o0o0o0oOoO0oOo0OoO + 36 : o0o0o0oOoO0oOo0OoO + 248) & (-2);
        byte[] bArr2 = {83, 9, 41, -41, 20, -81, 10, 12};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12498);
        switch ((-1071321710) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1254905751:
                i3 = ((o0o0o0oOoO0oOo0OoO + 12) & (-2)) + 132;
                break;
            case -1071321710:
                i3 = o0o0o0oOoO0oOo0OoO + 16;
                break;
            case 752727798:
                i3 = o0o0o0oOoO0oOo0OoO + 52;
                break;
            case 807076279:
                i3 = ((o0o0o0oOoO0oOo0OoO + 88) & (-2)) + 62;
                break;
            case 1688216289:
                i3 = ((o0o0o0oOoO0oOo0OoO + 152) & (-2)) + 252;
                break;
            default:
                i3 = o0o0o0oOoO0oOo0OoO + 190;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i3 & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iOOoO0O0O0o0oOoOoO0, bArr2);
        switch (704041465 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -663321535:
                i4 = o0o0o0oOoO0oOo0OoO + 154;
                break;
            case 125780574:
                i4 = ((o0o0o0oOoO0oOo0OoO + 90) & (-2)) + 166;
                break;
            case 478640669:
                i4 = ((o0o0o0oOoO0oOo0OoO + 128) & (-2)) + 214;
                break;
            case 598052686:
                i4 = ((o0o0o0oOoO0oOo0OoO + 44) & (-2)) + 2;
                break;
            case 704041465:
                i4 = o0o0o0oOoO0oOo0OoO + 56;
                break;
            default:
                i4 = o0o0o0oOoO0oOo0OoO + 96;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i4 & (-2);
        JSONArray jSONArray = jSONObject.getJSONArray(strOO0o0O0O0o0o0oOo0o);
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (i5 < jSONArray.length()) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11838, new byte[]{75, -99, 75, -97, 75, -118})) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6096), new byte[]{110, 60, 110, 60}) + jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7705), new byte[]{-45, -110, -45, -104, -45, -127, -45, -85, -45, -102, -45, -106})));
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11733, new byte[]{-90, -122, -45, 16, -23, -56, -12, -78, 122, 10})));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(O0o0oOoOo0oOoO0o0O(jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27361), new byte[]{79, 76, 39, -8, 19, -67, 9, -128, -124, -128}))));
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16800), new byte[]{-126, -70, -126, -66, -126, -92, -126, -94, -126, -83, -126, -91})));
            arrayList.add(oo0o0o0o0oooo0o0oo);
            i5++;
            if ((o0o0o0oOoO0oOo0OoO + 1) % 2 == 0) {
                int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-313979728);
                o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O2 != -375605404 ? iO0o0oOoOo0oOoO0o0O2 != -313979728 ? o0o0o0oOoO0oOo0OoO + 166 : o0o0o0oOoO0oOo0OoO + 18 : o0o0o0oOoO0oOo0OoO + 58) & (-2);
            }
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public void init(Context context, String str) {
        super.init(context, str);
        this.O0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str);
    }

    public String playerContent(String str, String str2, List<String> list) {
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(str2);
        o0oOoOoO0O0O0O0o0O.o0OoOoOo0O0OoOoOo0(1);
        o0oOoOoO0O0O0O0o0O.oOoO0O0O0o0oOoOoO0();
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) throws JSONException {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 425, new byte[]{80, 18, 80, 15}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30435, new byte[]{-87, -26, -87, -13, -87, -16}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31577), new byte[]{54, 28, 54, 16, 54, 19}));
        JSONArray jSONArray = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18390), new byte[]{10, -82, 10, -78, 10, -78, 10, -74, 10, -75, 10, -4, 10, -23, 10, -23, 10, -89, 10, -74, 10, -81, 10, -24, 10, -75, 10, -87, 10, -24, 10, -11, 10, -16, 10, -10, 10, -83, 10, -89, 10, -88, 10, -24, 10, -91, 10, -87, 10, -85, 10, -23, 10, -81, 10, -88, 10, -94, 10, -93, 10, -66}), map, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0OoO0OoOoOo0oO0oO))).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29930), new byte[]{65, -8, 65, -3, 65, -24, 65, -3})).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11695, new byte[]{112, 75, 112, 73, 112, 75, 112, 67, 112, 103, 112, 67, 112, 85, 112, 65})).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3934, new byte[]{-68, -25, 94, 37, -81, 82, -41, -31}));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8032), new byte[]{70, -98, 70, -100, 70, -119, 70, -94, 70, -108, 70, -103})) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4882, new byte[]{-2, -17, 127, 23}) + jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8532, new byte[]{-118, -96, -118, -86, -118, -104, -118, -81, -118, -91})));
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6385, new byte[]{-7, 103, -7, 123, -7, 101, -7, 124, -7, 114, -7, 66, -7, 109, -7, 96})));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(O0o0oOoOo0oOoO0o0O(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20283), new byte[]{-58, 20, -58, 25, -58, 3, -58, 17, -58, 1}))));
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24231, new byte[]{19, -80, 19, -83, 19, -86, 19, -72}));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23452, new byte[]{96, -101, 96, -106, 96, -116, 96, -98, 96, -114, 96, -76, 96, -112, 96, -103, 96, -97}));
            if (jSONObjectOptJSONObject != null) {
                if (jSONObjectOptJSONObject.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10497), new byte[]{-44, -11, -44, -8, -44, -9}))) {
                    strOptString = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 699, new byte[]{95, 30, 47, -51, -105, -82}));
                } else {
                    if (jSONObjectOptJSONObject.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28086, new byte[]{24, -128, 24, -124, 24, -112, 24, -99, 24, -104, 24, -123, 24, -120}))) {
                        strOptString = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9853), new byte[]{117, 92, 58, -29, -99, 42, 78, -55, -89, 59, 83, -35, -87, -83}));
                    }
                }
            }
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(strOptString);
            arrayList.add(oo0o0o0o0oooo0o0oo);
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }
}
