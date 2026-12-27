package com.github.catvod.spider;

import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Kuwo extends Spider {
    public static final Pattern O0OoO0OoOoOo0oO0oO = Pattern.compile(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3077), new byte[]{-29, -68, -29, -37, -29, -34, -29, -66, -29, -35, -29, -85, -29, -66}));
    public static int O0o0oOoOo0oOoO0o0O = 1648813614;

    public static HashMap O0OoO0OoOoOo0oO0oO() {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20555), new byte[]{35, 35, 35, 5, 35, 19, 35, 4, 35, 91, 35, 55, 35, 17, 35, 19, 35, 24, 35, 2}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13463, new byte[]{25, 96, 25, 67, 25, 85, 25, 71, 25, 69, 25, 68, 25, 74, 25, 5, 25, 16, 25, 10, 25, 23, 25, 6, 25, 9, 25, 108, 25, 74, 25, 76, 25, 72, 25, 68, 25, 4, 25, 30, 25, 120, 25, 86, 25, 95, 25, 72, 25, 90, 25, 93, 25, 83, 25, 22, 25, 0, 25, 0, 25, 26}));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30133, new byte[]{-22, -56, -11, 40, -6, -64, 125, 54, -66, -37, -33, 49, -17, -40}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9089, new byte[]{117, -66, -70, -97, -35, 1, -18, -54, 119, 46, -69, -108, -35, -8, 110, -60, -73, 2, -37, -51, 109, -86, -74, -64, -37, 28, -19, -50, -10, -86, -5, 1, -3, -103, -2, -72, 127, 3, 63, -103}));
        return map;
    }

    public static HashMap O0o0oOoOo0oOoO0o0O() {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30498), new byte[]{-56, 73, -56, 110, -56, 123, -56, 109, -56, 53, -56, 88, -56, 125, -56, 126, -56, 122, -56, 97}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13238, new byte[]{70, 0, 70, 34, 70, 55, 70, 36, 70, 33, 70, 33, 70, 44, 70, 98, 70, 120, 70, 99, 70, 125, 70, 109, 70, 101, 70, 26, 70, 36, 70, 35, 70, 41, 70, 34, 70, 58, 70, 62, 70, 109, 70, 3, 70, 25, 70, 109, 70, 124, 70, 125, 70, 99, 70, 125, 70, 118, 70, 109, 70, 26, 70, 36, 70, 35, 70, 123, 70, 121, 70, 118, 70, 109, 70, 53, 70, 123, 70, 121, 70, 100, 70, 109, 70, 12, 70, 61, 70, 61, 70, 33, 70, 40, 70, 26, 70, 40, 70, 47, 70, 6, 70, 36, 70, 57, 70, 98, 70, 120, 70, 126, 70, 122, 70, 99, 70, 126, 70, 123}));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23744, new byte[]{-59, -73, -59, -128, -59, -125, -59, -128, -59, -105, -59, -128, -59, -105}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12213), new byte[]{-96, 31, -96, 3, -96, 3, -96, 7, -96, 77, -96, 88, -96, 88, -96, 0, -96, 0, -96, 0, -96, 89, -96, 28, -96, 2, -96, 0, -96, 24, -96, 89, -96, 20, -96, 25, -96, 88}));
        return map;
    }

    public static void o0OoO0oO0oOoO0O0oO(int i, String str, String str2, String str3, ArrayList arrayList) {
        String strOptString;
        try {
            StringBuilder sb = new StringBuilder();
            int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
            StringBuilder sb2 = new StringBuilder(118);
            sb2.append("褋䓅∬酜죥\ue471爊뤽峧⸩靍쯳\ue5a1\uf2ca礙볌\ude2b潁랹宨ⶋ雝쬔\ue5d3\uf2bc礆㲙鸨伒⟰鏶䦒꒗툛\ue91a\uf4eb稼뵂\udee1\uef74瞔㯴ᶚ躛䜏⏏ᆽࢊъ艐셪\ue0fe瀫㡂ᱨ蹭읶\ue3dd熠뢒\udc2f\uee0c眲㮺ᷩ໑ݟΏƃ¬耨쁕\ue068\uf061硰㱦鹨콤柡㎟ᦖ貘왖捝뇮墤걁홇歠㗼᪣赞䛒⌷釂좠\ue40e\uf247葉ﳒ︳ｑ翽뾗\udf93澛랍\udb94\ueda1\uf68c笖㷘ằ轉䟅ꎲ冉⣋");
            sb.append(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(iOOoO0O0O0o0oOoOoO0 ^ 30953, sb2.toString()));
            sb.append(oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str2));
            sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23658), new byte[]{93, 123, -82, -52, -41, 62, 107, -33, -75, -89, 90, -117, 45, 1, -106, -33, 75, 96}));
            sb.append(i);
            sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32098), new byte[]{-59, -34, 98, -102, -79, 17, -40, -51, 108, 50, -74, 78, 91, 99, 45, -74}));
            sb.append(str3);
            JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(sb.toString(), null, O0OoO0OoOoOo0oO0oO()));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7825, new byte[]{123, 7, 61, -48, 30, -84, -113, 13}));
            if (jSONObjectOptJSONObject == null) {
                strOptString = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2521), new byte[0]);
            } else {
                strOptString = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19866, new byte[]{96, -24, 96, -17, 96, -15}));
            }
            if (jSONObject.optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4653), new byte[]{-83, -9, -83, -5, -83, -16, -83, -15})) != 200 || TextUtils.isEmpty(strOptString)) {
                return;
            }
            arrayList.add(str);
            arrayList.add(strOptString);
        } catch (Throwable unused) {
        }
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String... strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1132), new byte[0]);
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1009098199);
        O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O != -1009098199 ? iO0o0oOoOo0oOoO0o0O != -925086351 ? iO0o0oOoOo0oOoO0o0O != -846590015 ? O0o0oOoOo0oOoO0o0O + 228 : ((O0o0oOoOo0oOoO0o0O + 188) & (-2)) + 242 : ((O0o0oOoOo0oOoO0o0O + 22) & (-2)) + 194 : O0o0oOoOo0oOoO0o0O + 20) & (-2);
        StringBuilder sb = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-67, -55, -67, -43, -67, -43, -67, -47, -67, -101, -67, -114, -67, -114, -67, -42, -67, -64, -67, -47, -67, -56, -67, -113, -67, -54, -67, -44, -67, -42, -67, -50, -67, -113, -67, -62, -67, -49, -67, -114, -67, -64, -67, -47, -67, -56, -67, -114, -67, -42, -67, -42, -67, -42, -67, -114, -67, -64, -67, -45, -67, -43, -67, -56, -67, -46, -67, -43, -67, -114, -67, -64, -67, -45, -67, -43, -67, -56, -67, -46, -67, -43, -67, -24, -67, -49, -67, -57, -67, -50, -67, -98, -67, -62, -67, -64, -67, -43, -67, -60, -67, -58, -67, -50, -67, -45, -67, -40, -67, -100}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27876, sb, str);
        sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-525), new byte[]{-3, -78, -3, -28, -3, -26, -3, -15, -3, -14, -3, -3, -3, -20, -3, -87, -3, -78, -3, -28, -3, -6, -3, -87}));
        sb.append(str2);
        byte[] bArr = {-44, -38, -22, 12, -11, 81, 122, -94, -67, 124, -34, -105};
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10206);
        switch ((-1357068645) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1357068645:
                i = O0o0oOoOo0oOoO0o0O + 184;
                break;
            case 1250374463:
                i = ((O0o0oOoOo0oOoO0o0O + 54) & (-2)) + 58;
                break;
            case 1812141920:
                i = O0o0oOoOo0oOoO0o0O + 224;
                break;
            case 1939035578:
                i = O0o0oOoOo0oOoO0o0O + 202;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 212;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0o0oOoO0oOo0OoO, bArr);
        switch (1424363204 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1627191570:
                i2 = O0o0oOoOo0oOoO0o0O + 158;
                break;
            case -1015599152:
                i2 = ((O0o0oOoOo0oOoO0o0O + 246) & (-2)) + 132;
                break;
            case 806099349:
                i2 = ((O0o0oOoOo0oOoO0o0O + 64) & (-2)) + 246;
                break;
            case 1424363204:
                i2 = O0o0oOoOo0oOoO0o0O + 2;
                break;
            default:
                i2 = O0o0oOoOo0oOoO0o0O + 24;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i2 & (-2);
        sb.append(strOO0o0O0O0o0o0oOo0o);
        JSONArray jSONArrayOptJSONArray = null;
        JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(sb.toString(), null, O0o0oOoOo0oOoO0o0O()));
        byte[] bArr2 = {85, -66, 85, -70, 85, -84, 85, -72};
        switch ((-56252931) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1083962136:
                i3 = O0o0oOoOo0oOoO0o0O + 250;
                break;
            case -863607022:
                i3 = ((O0o0oOoOo0oOoO0o0O + 222) & (-2)) + 170;
                break;
            case -56252931:
                i3 = O0o0oOoOo0oOoO0o0O + 128;
                break;
            case 853995141:
                i3 = O0o0oOoOo0oOoO0o0O + 76;
                break;
            default:
                i3 = O0o0oOoOo0oOoO0o0O + 38;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i3 & (-2);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5153, bArr2));
        if (jSONObjectOptJSONObject == null) {
            O0o0oOoOo0oOoO0o0O = 76;
            if ((27 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                switch ((-664048884) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -664048884:
                        i8 = O0o0oOoOo0oOoO0o0O + 160;
                        break;
                    case -603603695:
                        i8 = ((O0o0oOoOo0oOoO0o0O + 22) & (-2)) + 18;
                        break;
                    case -538434662:
                        i8 = ((O0o0oOoOo0oOoO0o0O + 134) & (-2)) + 146;
                        break;
                    case 353929703:
                        i8 = ((O0o0oOoOo0oOoO0o0O + 222) & (-2)) + 254;
                        break;
                    case 2130548890:
                        i8 = ((O0o0oOoOo0oOoO0o0O + 184) & (-2)) + 194;
                        break;
                    default:
                        i8 = O0o0oOoOo0oOoO0o0O + 96;
                        break;
                }
                O0o0oOoOo0oOoO0o0O = i8 & (-2);
            }
        } else {
            int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1298086845;
            O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o != 1298086845 ? iO0Oo0o0O0o0o0o0O0o != 2077514551 ? O0o0oOoOo0oOoO0o0O + 190 : ((O0o0oOoOo0oOoO0o0O + 150) & (-2)) + 104 : O0o0oOoOo0oOoO0o0O + 8) & (-2);
            String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7126, new byte[]{-76, 83, -76, 65, -76, 68, -76, 88, -76, 69, -76, 67, -76, 120, -76, 92, -76, 73, -76, 79});
            switch (663090924 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                case -627766886:
                    i4 = ((O0o0oOoOo0oOoO0o0O + 40) & (-2)) + 222;
                    break;
                case -119756550:
                    i4 = O0o0oOoOo0oOoO0o0O + 160;
                    break;
                case 663090924:
                    i4 = O0o0oOoOo0oOoO0o0O + 184;
                    break;
                case 1923605764:
                    i4 = O0o0oOoOo0oOoO0o0O + 14;
                    break;
                case 2010440738:
                    i4 = ((O0o0oOoOo0oOoO0o0O + 124) & (-2)) + 76;
                    break;
                default:
                    i4 = O0o0oOoOo0oOoO0o0O + 32;
                    break;
            }
            O0o0oOoOo0oOoO0o0O = i4 & (-2);
            jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(strO0o0oO0o0O0O0OoOo0);
        }
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (true) {
            switch ((-993235382) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                case -1873314476:
                    i5 = ((O0o0oOoOo0oOoO0o0O + 218) & (-2)) + 98;
                    break;
                case -993235382:
                    i5 = O0o0oOoOo0oOoO0o0O + 64;
                    break;
                case -877524752:
                    i5 = ((O0o0oOoOo0oOoO0o0O + 208) & (-2)) + 182;
                    break;
                case 1872800800:
                    i5 = O0o0oOoOo0oOoO0o0O + 52;
                    break;
                default:
                    i5 = O0o0oOoOo0oOoO0o0O + 84;
                    break;
            }
            O0o0oOoOo0oOoO0o0O = i5 & (-2);
            if (i9 >= jSONArrayOptJSONArray.length()) {
                return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i9);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11594), new byte[]{69, -43, -94, -70}));
                String strOptString2 = jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22572), new byte[]{-99, 22, 78, -35, -89, 51, 83, -54}));
                if (!TextUtils.isEmpty(strOptString)) {
                    if (!TextUtils.isEmpty(strOptString2)) {
                        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(strOptString, strOptString2, oOo0Oo0oO0Oo0O0Oo0(jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31551), new byte[]{-6, 107, -6, 115, -6, 122, -6, 43, -6, 47, -6, 46})), jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19239, new byte[]{28, 93, 28, 68, 28, 78})), jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25230, new byte[]{125, -24, 125, -16, 125, -7, 125, -86, 125, -82, 125, -83}))), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25199, new byte[0])));
                    } else if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                        switch ((-883731155) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                            case -1998876918:
                                i7 = ((O0o0oOoOo0oOoO0o0O + 134) & (-2)) + 158;
                                break;
                            case -883731155:
                                i7 = O0o0oOoOo0oOoO0o0O + 68;
                                break;
                            case -404208513:
                                i7 = ((O0o0oOoOo0oOoO0o0O + 66) & (-2)) + 160;
                                break;
                            case 539576365:
                                i7 = ((O0o0oOoOo0oOoO0o0O + 34) & (-2)) + 198;
                                break;
                            default:
                                i7 = O0o0oOoOo0oOoO0o0O + 16;
                                break;
                        }
                        O0o0oOoOo0oOoO0o0O = i7 & (-2);
                    }
                }
            }
            i9++;
            if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                switch (2099155833 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -1612253073:
                        i6 = ((O0o0oOoOo0oOoO0o0O + 10) & (-2)) + 174;
                        break;
                    case -1330020526:
                        i6 = ((O0o0oOoOo0oOoO0o0O + 52) & (-2)) + 150;
                        break;
                    case 1877357625:
                        i6 = O0o0oOoOo0oOoO0o0O + 62;
                        break;
                    case 2099155833:
                        i6 = O0o0oOoOo0oOoO0o0O + 176;
                        break;
                    default:
                        i6 = O0o0oOoOo0oOoO0o0O + 60;
                        break;
                }
                O0o0oOoOo0oOoO0o0O = i6 & (-2);
            }
        }
    }

    public String detailContent(List<String> list) {
        if (list == null || list.isEmpty()) {
            return O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14570, new byte[]{-20, 66, 21, -83, -49, -110, 48, 36, 41, 126, -108, -33}));
        }
        String str = list.get(0);
        JSONObject jSONObjectOptJSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-477), new byte[]{68, 100, 68, 121, 68, 122, 68, 127, 68, 50, 68, 38, 68, 37, 68, 124, 68, 101, 68, 117, 68, 111, 68, 41, 68, 107, 68, 116, 68, 117, 68, 108, 68, 50, 68, 126, 68, 112, 68, 48, 68, 121, 68, 105, 68, 115, 68, 52, 68, 99, 68, 98, 68, 97, 68, 56, 68, 113, 68, 99, 68, 102, 68, 122, 68, 95, 68, 89, 68, 1, 68, 78, 68, 90, 68, 93, 68, 67, 68, 88, 68, 80, 68, 26, 68, 71, 68, 85, 68, 84, 68, 72, 68, 81, 68, 87, 68, 85, 68, 89, 68, 3}) + oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str), null, O0o0oOoOo0oOoO0o0O())).optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31233), new byte[]{-89, 43, -45, -58, -23, -89, -12, -120}));
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        String strOptString = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28605, new byte[]{111, -22, -73, -93, 91, -116, 45, -107}), str);
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i <= 10 && arrayList.size() < 300; i++) {
            try {
                JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25733), new byte[]{44, 123, -106, 125, 75, 112, -91, -14, 82, -5, -87, 79, -44, -97, -22, 47, -11, 77, -6, -26, -3, 34, 126, -117, -65, 57, 95, -36, -81, -93, -41, -123, 107, -37, -75, -103, 90, -109, 45, 81, -106, -34, 75, 47, -91, -58, 82, -8, 41, 28, -108, -62, -54, 45, -27, 2, 114, -9, -71, 57, 92, -47, -82, 59, 87, 90, -85, -32, -43, -27, -22, -124, -11, 0, -6, -51, -3, 53, 126, -35, -65, 35, 95, -26, -81, -96, 87, -103, 43, -100, -107, -103, 74, -62, 37, 31, -110, -51, 73, 43, -92, -58, 82, 36, 41, 95, -108, -4, 74, 46, -91, 24}) + oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9911), new byte[]{63, 110, -97, -44, 79, -68, 39, -44}) + i + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11101), new byte[]{116, -80, 116, -28, 116, -8, 116, -85, 116, -91, 116, -90}), null, O0o0oOoOo0oOoO0o0O()));
                if (jSONObject.optInt(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10883, new byte[]{47, 102, 47, 107, 47, 99, 47, 99})) == 200) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5245, new byte[]{-19, -30, -19, -26, -19, -16, -19, -28}));
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24695), new byte[]{113, 9, 113, 13, 113, 20, 113, 18}));
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                        break;
                    }
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length() && arrayList.size() < 300; i2++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject3 != null) {
                            if (!TextUtils.isEmpty(jSONObjectOptJSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 92, new byte[]{-95, -82, -95, -95, -95, -83, -95, -91})))) {
                                arrayList.add(jSONObjectOptJSONObject3);
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            JSONObject jSONObject2 = (JSONObject) obj;
            String strOOoO0O0O0o0oOoOoO0 = oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2835, new byte[]{-13, -39, -7, -70, 124, -128, 62, 19})));
            String strOptString2 = jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20659), new byte[]{0, 78, -128, 119, 64, 107}));
            String strOOoO0O0O0o0oOoOoO02 = oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18261), new byte[]{18, 104, 18, 100, 18, 105, 18, 127, 18, 96})));
            if (!TextUtils.isEmpty(strOOoO0O0O0o0oOoOoO0)) {
                if (TextUtils.isEmpty(strOptString2)) {
                    O0o0oOoOo0oOoO0o0O = 72;
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (!TextUtils.isEmpty(strOOoO0O0O0o0oOoOoO02)) {
                        strOOoO0O0O0o0oOoOoO0 = O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{-17, 38, -17, 42, -17, 36}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5372, O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOOoO0O0O0o0oOoOoO0), strOOoO0O0O0o0oOoOoO02);
                    }
                    sb.append(strOOoO0O0O0o0oOoOoO0);
                    sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18642, new byte[]{-17, -76}));
                    sb.append(strOptString2);
                    arrayList2.add(sb.toString());
                    int i4 = O0o0oOoOo0oOoO0o0O;
                    if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i4, 120, 7, 1, i4) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2090053956;
                        O0o0oOoOo0oOoO0o0O = (iO0O0oO0O0oO0O0o0Oo != -1523223664 ? iO0O0oO0O0oO0O0o0Oo != 2090053956 ? O0o0oOoOo0oOoO0o0O + 134 : O0o0oOoOo0oOoO0o0O + 230 : O0o0oOoOo0oOoO0o0O + 66) & (-2);
                    }
                }
            }
        }
        String strTrim = O0OoO0OoOoOo0oO0oO.matcher(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2955), new byte[]{-30, 39, -30, 33, -30, 42, -30, 34}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11898), new byte[0]))).replaceAll(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15802), new byte[0])).replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6028, new byte[]{22, 25, 22, 81, 22, 93, 22, 76, 22, 79, 22, 4}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29268), new byte[]{51, 11})).replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28719, new byte[]{55, 94, 55, 89}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15528), new byte[]{-107, 72})).replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29004), new byte[]{0, 56}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24609, new byte[]{59, 119})).trim();
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(str);
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(strOptString);
        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(oOo0Oo0oO0Oo0O0Oo0(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20374), new byte[]{-126, -26, -126, -1, -126, -11, -126, -91, -126, -90, -126, -90})), jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2881), new byte[]{118, -11, 118, -19, 118, -28}))));
        if (TextUtils.isEmpty(strTrim)) {
            strTrim = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14529, new byte[]{-33, -31, -36, -126, -46, 45, -37, 43, -62, -25, -9, -83});
            if ((O0o0oOoOo0oOoO0o0O + 1) % 2 == 0) {
                int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1197138566;
                O0o0oOoOo0oOoO0o0O = (iOOoO0O0O0o0oOoOoO0 != -1141508770 ? iOOoO0O0O0o0oOoOoO0 != 1173169073 ? iOOoO0O0O0o0oOoOoO0 != 1197138566 ? O0o0oOoOo0oOoO0o0O + 14 : O0o0oOoOo0oOoO0o0O + 146 : O0o0oOoOo0oOoO0o0O + 54 : O0o0oOoOo0oOoO0o0O + 88) & (-2);
            }
        }
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(strTrim);
        oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7650, new byte[]{-30, -107, 34, 30, -94, 86, 81, 1, -88, -67}) + arrayList.size() + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2879), new byte[]{9, 34}));
        oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(strOptString);
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24171, new byte[]{-38, 73, 6, 60, -39, 0, -59, -84}));
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5184), new byte[]{-105, -25}), arrayList2));
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 938641533;
        O0o0oOoOo0oOoO0o0O = (iOOoO0O0O0o0oOoOoO0 != -1094532179 ? iOOoO0O0O0o0oOoOoO0 != 938641533 ? O0o0oOoOo0oOoO0o0O + 130 : O0o0oOoOo0oOoO0o0O + 158 : O0o0oOoOo0oOoO0o0O + 188) & (-2);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = {14, 79};
        switch (1247532342 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1255867003:
                i = ((O0o0oOoOo0oOoO0o0O + 106) & (-2)) + 146;
                break;
            case 784305721:
                i = O0o0oOoOo0oOoO0o0O + 102;
                break;
            case 1178715667:
                i = ((O0o0oOoOo0oOoO0o0O + 232) & (-2)) + 174;
                break;
            case 1247532342:
                i = O0o0oOoOo0oOoO0o0O + 166;
                break;
            case 1925218594:
                i = O0o0oOoOo0oOoO0o0O + 94;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 24;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4494, bArr);
        byte[] bArr2 = {-95, -14, 121, 80, -121, -119};
        switch ((-879631059) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1668418710:
                i2 = O0o0oOoOo0oOoO0o0O + 64;
                break;
            case -1215113058:
            case -879631059:
                i2 = O0o0oOoOo0oOoO0o0O + 86;
                break;
            case -781450003:
                i2 = O0o0oOoOo0oOoO0o0O + 208;
                break;
            case 1489248204:
                i2 = ((O0o0oOoOo0oOoO0o0O + 140) & (-2)) + 92;
                break;
            default:
                i2 = O0o0oOoOo0oOoO0o0O + 200;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i2 & (-2);
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28593);
        switch ((-1668138966) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1668138966:
                i3 = O0o0oOoOo0oOoO0o0O + 158;
                break;
            case -1432939539:
                i3 = O0o0oOoOo0oOoO0o0O + 240;
                break;
            case -1160391049:
                i3 = O0o0oOoOo0oOoO0o0O + 24;
                break;
            case 768185933:
                i3 = O0o0oOoOo0oOoO0o0O + 202;
                break;
            case 1709681756:
                i3 = O0o0oOoOo0oOoO0o0O + 48;
                break;
            default:
                i3 = O0o0oOoOo0oOoO0o0O + 66;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i3 & (-2);
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strO0o0oO0o0O0O0OoOo0, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0Oo0o0O0o0o0o0O0o, bArr2), null));
        byte[] bArr3 = {-27, 13};
        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1346815004);
        O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o2 != -1346815004 ? iO0Oo0o0O0o0o0o0O0o2 != -593062864 ? iO0Oo0o0O0o0o0o0O0o2 != 740440636 ? O0o0oOoOo0oOoO0o0O + 168 : O0o0oOoOo0oOoO0o0O + 148 : ((O0o0oOoOo0oOoO0o0O + 140) & (-2)) + 192 : O0o0oOoOo0oOoO0o0O + 154) & (-2);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28361), bArr3), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32625), new byte[]{-122, -68, 97, 20, -84, 15}), null);
        switch ((-169688045) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1657736250:
                i4 = ((O0o0oOoOo0oOoO0o0O + 126) & (-2)) + 88;
                break;
            case -984860814:
                i4 = O0o0oOoOo0oOoO0o0O + 140;
                break;
            case -169688045:
                i4 = O0o0oOoOo0oOoO0o0O + 146;
                break;
            case 1184600834:
                i4 = O0o0oOoOo0oOoO0o0O + 172;
                break;
            default:
                i4 = O0o0oOoOo0oOoO0o0O + 208;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i4 & (-2);
        arrayList.add(o0ooo0oo0oooo0o0oo);
        byte[] bArr4 = {-12, -111};
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-285064311);
        O0o0oOoOo0oOoO0o0O = (iO0o0o0oOoO0oOo0OoO != -986958372 ? iO0o0o0oOoO0oOo0OoO != -285064311 ? iO0o0o0oOoO0oOo0OoO != 918877733 ? O0o0oOoOo0oOoO0o0O + 226 : O0o0oOoOo0oOoO0o0O + 126 : O0o0oOoOo0oOoO0o0O + 8 : ((O0o0oOoOo0oOoO0o0O + 116) & (-2)) + 92) & (-2);
        int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18862);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 516710332;
        O0o0oOoOo0oOoO0o0O = (iO0O0oO0O0oO0O0o0Oo != -2010849380 ? iO0O0oO0O0oO0O0o0Oo != 516710332 ? iO0O0oO0O0oO0O0o0Oo != 1702720426 ? O0o0oOoOo0oOoO0o0O + 40 : O0o0oOoOo0oOoO0o0O + 140 : O0o0oOoOo0oOoO0o0O + 12 : ((O0o0oOoOo0oOoO0o0O + 224) & (-2)) + 180) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0o0oOoO0oOo0OoO2, bArr4);
        byte[] bArr5 = {-57, -98, 31, 61, -22, 20, -64, -40};
        switch ((-229996277) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -591373073:
                i5 = O0o0oOoOo0oOoO0o0O + 120;
                break;
            case -445963939:
                i5 = O0o0oOoOo0oOoO0o0O + 216;
                break;
            case -229996277:
                i5 = O0o0oOoOo0oOoO0o0O + 108;
                break;
            case 664287346:
                i5 = ((O0o0oOoOo0oOoO0o0O + 248) & (-2)) + 128;
                break;
            default:
                i5 = O0o0oOoOo0oOoO0o0O + 180;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i5 & (-2);
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOO0o0o0O0O0oOoOo0o, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14115), bArr5), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26752, new byte[]{107, -74}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32563, new byte[]{101, -76, -105, -72, 117, 102}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27384), new byte[]{121, -60}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29853), new byte[]{-44, 67, 38, 78, -24, -41}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2002), new byte[]{88, 59}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31154), new byte[]{-14, 113, 92, 35, -101, 33, -90, -6}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8917, new byte[]{-117, 116}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21007), new byte[]{-42, 71, -95, 62, -102, 111}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13059), new byte[]{-48, -64}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9972, new byte[]{-68, 2, -88, -85, -114, 86}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14351, new byte[]{-10, 51}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23245, new byte[]{-18, 46, 61, 10, -33, -122, 4, -87}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7684, new byte[]{-18, 25}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24504, new byte[]{-93, -64, 55, -115}), null));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public String playerContent(String str, String str2, List<String> list) {
        if (TextUtils.isEmpty(str2)) {
            return O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32644, new byte[]{11, -110, 40, -72, 31, -26, 18, 89, 116, -27, 116, -23}));
        }
        ArrayList arrayList = new ArrayList();
        o0OoO0oO0oOoO0O0oO(2000, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8210), new byte[]{-128, 45, -122, -110, -27, -117, -27, -127, -27, -116, -27, -114}), str2, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23419), new byte[]{-51, -75, -26, -123, -13, 21, 121, -39}), arrayList);
        o0OoO0oO0oOoO0O0oO(320, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28666, new byte[]{24, 97, -42, 120, 15, -111, -126, -118, -126, -117, -126, -119, -126, -14}), str2, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32164), new byte[]{-36, -87, -36, -76, -36, -9}), arrayList);
        o0OoO0oO0oOoO0O0oO(128, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21908, new byte[]{22, -21, 47, 43, 126, -33, 126, -35, 126, -48, 126, -94}), str2, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19982), new byte[]{48, 16, 24, 78, -116, 44}), arrayList);
        if (arrayList.isEmpty()) {
            return O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28306), new byte[]{-40, -66, -69, 55, -5, -6, -44, 39, -40, 118, -2, 54, -113, -63, 102, 93}));
        }
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.O0OoO0o0o0oOo0oO0O(arrayList);
        o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(O0o0oOoOo0oOoO0o0O());
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10788, new byte[]{97, -53, 97, -42, 97, -43, 97, -48, 97, -44, 97, -100, 97, -118, 97, -117, 97, -40, 97, -49, 97, -56, 97, -38, 97, -52, 97, -58, 97, -125, 97, -57, 97, -58, 97, -59, 97, -34, 97, -98, 97, -44, 97, -40, 97, -102, 97, -58, 97, -107, 97, -55, 97, -122, 97, -37, 97, -45, 97, -41, 97, -40, 97, -46, 97, -9, 97, -65, 97, -22, 97, -12, 97, -95, 97, -10, 97, -21, 97, -71, 97, -69, 97, -84, 97, -5, 97, -26, 97, -78, 97, -67, 97, -67, 97, -86, 97, -14, 97, -2, 97, -3, 97, -83}));
        sb.append(oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str));
        JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-89, -74, -89, -26, -89, -7, -89, -32, -89, -26, -89, -11, -89, -30, -89, -83, -89, -95, -89, -74, -89, -10, -89, -28, -89, -83, -89, -15, -89, -30, -89, -28, -89, -7, -89, -29, -89, -28, -89, -74, -89, -11, -89, -2, -89, -13, -89, -1, -89, -12, -89, -7, -89, -2, -89, -9, -89, -83, -89, -27, -89, -28, -89, -10, -89, -88, -89, -74, -89, -30, -89, -10, -89, -1, -89, -30, -89, -3, -89, -15, -89, -28, -89, -83, -89, -6, -89, -29, -89, -1, -89, -2, -89, -74, -89, -3, -89, -1, -89, -14, -89, -7, -89, -83, -89, -95}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29925, sb), null, O0o0oOoOo0oOoO0o0O()));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19261, new byte[]{50, 25, 50, 27, 50, 9, 50, 23, 50, 21, 50, 14, 50, 10}));
        String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27336, new byte[]{-29, -61, -29, -64, -29, -46, -29, -60, -29, -47, -29, -56, -29, -62, -29, -47, -29, -64, -29, -43, -29, -55}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17146), new byte[]{66, 99, 33, 113, 16, -10, 8, 49, -124, 26, -62, 63, 97, 39, -80, -19, -40, 47, 108, 70, 54, 33, 27, 38, -115, -17, -58, -73, 99, 22, 49, -33, -104, -10, -52, 15, -26, 88, 115, 52, 57, -2, -100, -78, -50, 2, 103, 67, 51, -73, -103, -65, 76, -110, 38, 18, 19, 75, -119, -12, 68, -85, 34, 6, -111, 87, 72, -22, 36, 99}));
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < jSONArrayOptJSONArray.length()) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject == null) {
                int i3 = O0o0oOoOo0oOoO0o0O;
                if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i3, 70, 7, 1, i3) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                    int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1869415093);
                    O0o0oOoOo0oOoO0o0O = ((iO0o0o0oOoO0oOo0OoO == -1869415093 || iO0o0o0oOoO0oOo0OoO == -1117073421) ? O0o0oOoOo0oOoO0o0O + 224 : iO0o0o0oOoO0oOo0OoO != -60569032 ? O0o0oOoOo0oOoO0o0O + 252 : O0o0oOoOo0oOoO0o0O + 174) & (-2);
                }
            } else {
                String strOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11100), new byte[]{96, -97, 96, -115, 96, -120, 96, -108, 96, -119, 96, -113, 96, -111, 96, -99})), jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11345, new byte[]{-94, 117, 81, 91, -88, -45, 84, 18, -86, 98, 85, 67, -86, -49, -43, 1, -22, -10, -11, 24, -6, -20})));
                String strOptString2 = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-597), new byte[]{87, -62, 87, -48, 87, -43, 87, -55, 87, -44, 87, -46}));
                if (!TextUtils.isEmpty(strOOo0Oo0oO0Oo0O0Oo0) && !TextUtils.isEmpty(strOptString2)) {
                    String strOptString3 = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19031), new byte[]{-23, 60, -12, -34, 122, 38, 61, 117, 30, -59, 15, 3, -121, -26, -61, -126, 97, -88, -80, -96, 88, 50}));
                    if (TextUtils.isEmpty(strOptString3)) {
                        if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1354), new byte[]{112, -113, 112, -106, 112, -100, 112, -113, 112, -98, 112, -117, 112, -105})))) {
                            StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOptString);
                            sbOO0oO0oOo0oO0oO0Oo.append(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25495, new byte[]{84, -100, 84, -123, 84, -113, 84, -100, 84, -115, 84, -104, 84, -124})));
                            strOptString3 = sbOO0oO0oOo0oO0oO0Oo.toString();
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26118, new byte[]{59, 28, 78, -38, 20, 52, -118, 48, -59, 37}));
                    sb2.append(jSONObjectOptJSONObject.optInt(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27647, new byte[]{-106, -88, -106, -75, -106, -73, -106, -65, -106, -79, -106, -85, -106, -80})));
                    arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(strOOo0Oo0oO0Oo0O0Oo0, strOptString2, strOptString3, O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-64, 82}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12344, sb2)));
                }
            }
            i2++;
            O0o0oOoOo0oOoO0o0O = 2;
            if ((13 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                switch (162419694 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                    case -1947881165:
                        i = ((O0o0oOoOo0oOoO0o0O + 160) & (-2)) + 174;
                        break;
                    case -1099609069:
                        i = O0o0oOoOo0oOoO0o0O + 210;
                        break;
                    case 162419694:
                        i = O0o0oOoOo0oOoO0o0O + 24;
                        break;
                    case 503747199:
                        i = O0o0oOoOo0oOoO0o0O + 54;
                        break;
                    default:
                        i = O0o0oOoOo0oOoO0o0O + 124;
                        break;
                }
                O0o0oOoOo0oOoO0o0O = i & (-2);
            }
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }
}
