package com.github.catvod.spider;

import android.content.Context;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.o0o0o0OoOo0o0oO0oO;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0OoOoO0OoO0o0O0Oo;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class GitHub extends Spider {
    public static int O0o0oOoOo0oOoO0o0O = 1520651376;
    public String O0OoO0OoOoOo0oO0oO;

    public GitHub() {
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6900), new byte[]{100, 62, -78, 95, -39, 97, 108, -6, -74, 54, 91, 24, -83, -66, -42, -25, -21, 3, 117, -37, -70, -83, 93, 4, -82, -61, 87, 57, 43, -125, 21, -75, -118, -124, -59, 24});
    }

    public static O0OoOoO0OoO0o0O0Oo o0OoO0oO0oOoO0O0oO() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        O0OoOoO0OoO0o0O0Oo o0OoOoO0OoO0o0O0Oo = new O0OoOoO0OoO0o0O0Oo();
        o0OoOoO0OoO0o0O0Oo.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10588), new byte[]{-43, -16, 106, -69, -75, 15, -38, -45, 109, 43, 54, -39, 27, 123, -115, -25, -58, -76, 99, 4, 49, -46, -104, -81, -52, 12, 102, 81, 51, 126}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12813), new byte[]{-41, -63, -41, -46, -41, -108, -41, -5, -41, -15, -41, -110, -41, -57, -41, -44, -41, -120, -41, -61, -41, -116, -41, -128, -41, -103, -41, -113, -41, -103, -41, -47, -41, -59, -41, -111, -41, -40, -41, -107, -41, -97, -41, -128, -41, -107}));
        o0OoOoO0OoO0o0O0Oo.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15506), new byte[]{-107, 20, -54, -45, -27, 53, 114, -38, 57, 121, -100, -21, 78, 50, 39, 79, 19, -5, 9, -66}), com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30707), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(111, "\ueaac生뫂崵⻂霻䯊ꗺ募⥛钊䩽ꔆ틀椢㓋騶䵆ꛣ팹\ue985\uf49c稽봔庫꽽히毣뗒\udad4洭㛔ᬰ\u0d99ۣ͐膕삢\ue05b瀂㠲ᰭ蹇읳\ue3f1\uf1ac碅밧\ude5d潾㟅ᮮ\u0d97۞͍Ə胩䁁\u2004逭䠭ꐮ퉈\ue949\uf4d4稍㵬麼佨ꟈ去⦂钑䩚╺ዻब蓌숼\ue100\uf0b4\uf809ﱍ﹠罦㿩龧俎⟁鏋䧄ꓐ퉏椑㒯驡촗\ue6b3\uf31a秅㲴Ḉ轆䟳ꏢ퇓检㑎騒촭暹")));
        o0OoOoO0OoO0o0O0Oo.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2834), new byte[]{-44, -107, -44, -74, -44, -75, -44, -78, -44, -96, -44, -91}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9544, new byte[]{-65, -43, 95, -86, -81, -99, 87, -102, 43, -110, -107, -98, 74, -97, -91, 11, 82, -42, 41, 48, -108, -63, 74, 120, 37, 65, -110, -26, 73, 37, -92, -53}));
        o0OoOoO0OoO0o0O0Oo.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8762), new byte[]{-83, -35, -83, -54, -83, -49, -83, -128, -83, -55, -83, -61, -83, -123, -83, -36, -83, -57}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10699, new byte[]{58, -37, -99, 50, -50, -47, -25, 43, -13, -122, 121, -106, 60, -48, -98, 55, -49, 72, 103, -4, -77, -96, 89, -125, -84, -47, 86, 66, -85, 74, -43, -93, 106, -19, -75, 95, -38, -111, 109, 117, 54, -116, -101, 116, -51, -24, -26, -67, 115, 24, 57, -38, -100, -73, -50, 4, 103, 67, 51, -10, 25, -17, -116, -35, 70, 5, 35, 4, -111, -66, 72, -1, 36, 84, -110, 11, 73, 59, 36, -96, 18, 102, -119, 1, 68, -42, -94, 39, -47, 75, 104, -11, 52, 37, 26, 65, 13, 50, 6, -54, 3, 44, -127, -48, -64, -66, -32, 5, 112, 81, 56, 56, -100, 54, -50, 112, -25, 62, -13, -93, -7, -15, 124, -45, -66, 72, -33, 26}));
        return o0OoOoO0OoO0o0O0Oo;
    }

    public String action(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        byte[] bArr = {-6, -121, 125, 70, 62, -22, 31, 112, 15, -15, 7, -3, -125, -73, -63, -34};
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19783);
        switch ((-1004911291) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1004911291:
                i = O0o0oOoOo0oOoO0o0O + 92;
                break;
            case -834186433:
                i = O0o0oOoOo0oOoO0o0O + 94;
                break;
            case -448516809:
                i = O0o0oOoOo0oOoO0o0O + 6;
                break;
            case 607521315:
                i = O0o0oOoOo0oOoO0o0O + 80;
                break;
            case 891892803:
                i = ((O0o0oOoOo0oOoO0o0O + 62) & (-2)) + 72;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 180;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        String[] strArrSplit = str.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0oOoOo0oOoO0o0O, bArr), 2);
        byte[] bArr2 = {122, -67};
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-324);
        switch (1480332646 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1049430243:
                i2 = O0o0oOoOo0oOoO0o0O + 62;
                break;
            case -549918845:
                i2 = O0o0oOoOo0oOoO0o0O + 156;
                break;
            case -38046112:
                i2 = ((O0o0oOoOo0oOoO0o0O + 216) & (-2)) + 134;
                break;
            case 1480332646:
                i2 = O0o0oOoOo0oOoO0o0O + 238;
                break;
            default:
                i2 = O0o0oOoOo0oOoO0o0O;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i2 & (-2);
        String[] strArrSplit2 = str.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0Oo0o0O0o0o0o0O0o, bArr2));
        String str2 = strArrSplit2[strArrSplit2.length - 1];
        StringBuilder sb = new StringBuilder();
        byte[] bArr3 = {-91, -99, -46, -114, 105, 9, 52, -50, -102, 44, -51, 21, 102, -72, 51, 100, 25, -41, -116, -77, 70, 30, -93, 26, 81, -3, -88, -92, -44, 18, 106, 91, 53, 108, 26, -18, 13, 51, -122, -48, 67, 52, -95, -38, 80, -73, -88, 5, 84, 91, -86, 110, -43, 104, -22, -24, -11, 55, -6, -113, 125, 51, 62, -57, 31, 57};
        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6580);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1841366129);
        O0o0oOoOo0oOoO0o0O = (iO0O0oO0O0oO0O0o0Oo != -1841366129 ? iO0O0oO0O0oO0O0o0Oo != -811455317 ? iO0O0oO0O0oO0O0o0Oo != 666202152 ? O0o0oOoOo0oOoO0o0O + 238 : ((O0o0oOoOo0oOoO0o0O + 82) & (-2)) + 116 : O0o0oOoOo0oOoO0o0O + 158 : O0o0oOoOo0oOoO0o0O + 14) & (-2);
        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0Oo0o0O0o0o0o0O0o2, bArr3));
        sb.append(strArrSplit[0]);
        switch (2133242474 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1247240469:
                i3 = O0o0oOoOo0oOoO0o0O + 178;
                break;
            case -1010055212:
                i3 = O0o0oOoOo0oOoO0o0O + 100;
                break;
            case 597479717:
                i3 = ((O0o0oOoOo0oOoO0o0O + 22) & (-2)) + 200;
                break;
            case 2133242474:
                i3 = O0o0oOoOo0oOoO0o0O + 138;
                break;
            default:
                i3 = O0o0oOoOo0oOoO0o0O + 142;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i3 & (-2);
        byte[] bArr4 = {101, -54, -78, -128, -39, 28, -20, -38, -10, 45, 123, 0, 61, -1, 30, -82, 15, 4, -121, -42, -61, -86, 97, -61};
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29511);
        switch ((-520036056) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1910729790:
                i4 = ((O0o0oOoOo0oOoO0o0O + 178) & (-2)) + 248;
                break;
            case -1507625640:
                i4 = ((O0o0oOoOo0oOoO0o0O + 152) & (-2)) + 22;
                break;
            case -520036056:
                i4 = O0o0oOoOo0oOoO0o0O + 108;
                break;
            case -442158818:
                i4 = ((O0o0oOoOo0oOoO0o0O + 90) & (-2)) + 112;
                break;
            case 402042704:
                i4 = ((O0o0oOoOo0oOoO0o0O + 184) & (-2)) + 166;
                break;
            default:
                i4 = O0o0oOoOo0oOoO0o0O + 164;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i4 & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0o0oOoO0oOo0OoO, bArr4);
        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 862915337;
        O0o0oOoOo0oOoO0o0O = (iO0O0oO0O0oO0O0o0Oo2 != 862915337 ? iO0O0oO0O0oO0O0o0Oo2 != 1116153399 ? iO0O0oO0O0oO0O0o0Oo2 != 1508186759 ? O0o0oOoOo0oOoO0o0O + 30 : O0o0oOoOo0oOoO0o0O + 66 : ((O0o0oOoOo0oOoO0o0O + 84) & (-2)) + 168 : O0o0oOoOo0oOoO0o0O + 114) & (-2);
        sb.append(strOO0o0O0O0o0o0oOo0o);
        sb.append(strArrSplit[1]);
        String string = sb.toString();
        Object obj = o0o0o0OoOo0o0oO0oO.O0oOo0OoOo0o0o0o0o;
        AwInit.checkPermission();
        AwInit.run(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0OoO0oO0oOoO0O0oO(str2, string, (Object) null, 7));
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8070, new byte[0]);
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException, ParseException {
        String strO0o0oO0o0O0O0OoOo0;
        SimpleDateFormat simpleDateFormat;
        int i;
        if (Integer.parseInt(str2) > 1) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6886), new byte[0]);
        }
        int i2 = 2;
        String[] strArrSplit = str.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11529), new byte[]{-124, -64, 66, 101, 33, 123, -112, -72, -56, 21, 100, 15, 50, 78, 25, 34}), 2);
        if (strArrSplit[1].endsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5672), new byte[]{-74, 31}))) {
            String str3 = strArrSplit[1];
            strArrSplit[1] = str3.substring(0, str3.length() - 1);
        }
        JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8322), new byte[]{-33, 123, -33, 102, -33, 101, -33, 96, -33, 100, -33, 44, -33, 58, -33, 59, -33, 124, -33, 115, -33, 109, -33, 112, -33, 106, -33, 124, -33, 51, -33, 127, -33, 108, -33, 111}) + strArrSplit[0] + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17168), new byte[]{-76, -34, 90, 12, 45, 78, -106, -5, 75, 42, -91, -120}) + strArrSplit[1], null, o0OoO0oO0oOoO0O0oO())).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11682, new byte[]{106, 90, 106, 74, 106, 81, 106, 69, 106, 65, 106, 78, 106, 72})).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1286), new byte[]{-14, -65, -14, -78, -14, -70, -14, -70, -14, -114, -14, -80, -14, -65, -14, -84, -14, -128, -14, -89, -14, -77, -14, -78, -14, -126, -14, -66, -14, -89, -14, -89, -14, -87}));
        JSONObject jSONObject2 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21785), new byte[]{-126, 70, -126, 90, -126, 90, -126, 94, -126, 93, -126, 20, -126, 1, -126, 1, -126, 73, -126, 71, -126, 90, -126, 70, -126, 91, -126, 76, -126, 0, -126, 77, -126, 65, -126, 67}) + strArrSplit[0] + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16376, new byte[]{-42, 52, -42, 111, -42, 105, -42, 126, -42, 126, -42, 54, -42, 120, -42, 116, -42, 118, -42, 118, -42, 114, -42, 111, -42, 54, -42, 114, -42, 117, -42, 125, -42, 116, -42, 52}) + strArrSplit[1], null, o0OoO0oO0oOoO0O0oO()));
        String strOptString = jSONObject.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28775), new byte[]{65, 39, 65, 49, 65, 49, 65, 31, 65, 63, 65, 54, 65, 60})).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8582, new byte[]{46, 120, 46, 118, 46, 121, 46, 112}));
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-186), new byte[]{-113, 31, -113, 24, -113, 12, -113, 13})).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15138), new byte[]{-98, -94, -98, -65, -98, -82, -98, -90, -98, -72}));
        int i3 = 0;
        while (i3 < jSONArray.length()) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
            String lowerCase = jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1548), new byte[]{-9, -8, -9, -12, -9, -11, -9, -17, -9, -2, -9, -11, -9, -17, -9, -49, -9, -30, -9, -21, -9, -2})).toLowerCase();
            oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
            StringBuilder sb = new StringBuilder();
            sb.append(strArrSplit[0]);
            O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-121, 92, -121, 93, -121, 94, -121, 95}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23057), sb, strOptString);
            byte[] bArr = new byte[i2];
            // fill-array-data instruction
            bArr[0] = 79;
            bArr[1] = 100;
            sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4318), bArr));
            sb.append(jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18897), new byte[]{14, -81, 14, -66, 14, -85, 14, -73})));
            String string = sb.toString();
            String strOptString2 = jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22326), new byte[]{-64, 38, -64, 40, -64, 39, -64, 46}));
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(string);
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(strOptString2);
            oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29449, new byte[]{120, 21, 120, 26, 120, 31, 120, 22}));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(MyLocal.O0oOoOoO0O0O0O0o0O);
            if (lowerCase.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4565, new byte[]{-94, 14, -94, 3, -94, 24, -94, 15, -94, 9, -94, 30, -94, 5, -94, 24, -94, 19}))) {
                oo0o0o0o0oooo0o0oo.O0oOo0OoOo0o0o0o0o();
                oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(MyLocal.O0o0oOoOo0oOoO0o0O);
                if ((((O0o0oOoOo0oOoO0o0O + 1) % i2) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                    switch ((-1962557128) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                        case -1962557128:
                            i = O0o0oOoOo0oOoO0o0O + 104;
                            break;
                        case -1412039302:
                            i = O0o0oOoOo0oOoO0o0O + 250;
                            break;
                        case 108884998:
                            i = ((O0o0oOoOo0oOoO0o0O + 116) & (-2)) + 62;
                            break;
                        case 585398373:
                            i = O0o0oOoOo0oOoO0o0O + 178;
                            break;
                        default:
                            i = O0o0oOoOo0oOoO0o0O + 126;
                            break;
                    }
                    O0o0oOoOo0oOoO0o0O = i & (-2);
                }
            } else if (!com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0o0O0oOoOoO0OoOo(strOptString2)) {
                oo0o0o0o0oooo0o0oo.o0o0oO0o0O0O0OoOo0(string);
            }
            JSONObject jSONObject4 = jSONObject2.getJSONObject(strOptString2);
            String strOO0Oo0o0oO0o0Oo0Oo = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(jSONObject4.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2834), new byte[]{-50, -24, -50, -13, -50, -12, -50, -23, -50, -17, -50, -42, -50, -2, -50, -24, -50, -24, -50, -6, -50, -4, -50, -2, -50, -45, -50, -17, -50, -10, -50, -9, -50, -41, -50, -14, -50, -11, -50, -16}))).oO0Oo0o0oO0o0Oo0Oo();
            StringBuilder sb2 = new StringBuilder();
            String strOptString3 = jSONObject4.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28471), new byte[]{-101, -91, -51, -127, -26, -124, -13, 29}));
            if (strOptString3.isEmpty()) {
                strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24188), new byte[0]);
            } else {
                try {
                    byte[] bArr2 = new byte[i2];
                    // fill-array-data instruction
                    bArr2[0] = -50;
                    bArr2[1] = -100;
                    if (strOptString3.endsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11709, bArr2))) {
                        simpleDateFormat = new SimpleDateFormat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13066, new byte[]{36, -58, 36, -57, 36, -60, 36, -59, 36, -106, 36, -9, 36, -12, 36, -107, 36, -45, 36, -46, 36, -110, 36, -32, 36, -108, 36, -6, 36, -7, 36, -118, 36, -62, 36, -61, 36, -105, 36, -33, 36, -40, 36, -115, 36, -13, 36, -113}), Locale.ROOT);
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18232), new byte[]{14, -68, -121, 32, 67, -7})));
                    } else {
                        strOptString3 = strOptString3.replaceAll(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4024, new byte[]{102, 19, 102, 96, 102, 16, 102, 22, 102, 102, 102, 103, 102, 95, 102, 64, 102, 9, 102, 70, 102, 18, 102, 1, 102, 19, 102, 103, 102, 95, 102, 64, 102, 9, 102, 70, 102, 18, 102, 31}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26916), new byte[]{-115, -23, -58, -41, 99, 87, 49, -117}));
                        simpleDateFormat = new SimpleDateFormat(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22281), new byte[]{-71, -97, 92, -118, 46, 0, -105, 69, -53, -77, 101, -126, -78, -86, -39, 94, 108, -35, -74, 56, 91, 9, -83, -61, 86, -20, 43, 45, -107, -6, -54, -29, 101, 1, -78, -37, 89, 97, 44, -34, 22, 37, -117, 113}), Locale.ROOT);
                    }
                    Date date = simpleDateFormat.parse(strOptString3);
                    strO0o0oO0o0O0O0OoOo0 = date == null ? com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14599), new byte[0]) : com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0O0oO0O0oO0O0o0Oo(date.getTime());
                } catch (Exception unused) {
                    strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15885), new byte[0]);
                }
            }
            sb2.append(strO0o0oO0o0O0O0OoOo0);
            sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16753, new byte[]{-70, 85}));
            sb2.append(strOO0Oo0o0oO0o0Oo0Oo);
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(sb2.toString());
            oo0o0o0o0oooo0o0oo.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
            arrayList.add(oo0o0o0o0oooo0o0oo);
            i3++;
            int i4 = O0o0oOoOo0oOoO0o0O;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i4, 64, 7, 1, i4) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1750166618;
                O0o0oOoOo0oOoO0o0O = (iO0o0o0oOoO0oOo0OoO != -488864256 ? iO0o0o0oOoO0oOo0OoO != -383935584 ? iO0o0o0oOoO0oOo0OoO != 1750166618 ? O0o0oOoOo0oOoO0o0O + 236 : O0o0oOoOo0oOoO0o0O + 198 : O0o0oOoOo0oOoO0o0O + 120 : ((O0o0oOoOo0oOoO0o0O + 116) & (-2)) + 12) & (-2);
            }
            i2 = 2;
        }
        if (map.containsKey(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19610, new byte[]{89, 71, 44, -11, -106, 63, -53, 82}))) {
            MyLocal.sortVideos(arrayList, map.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23562, new byte[]{75, 18, 75, 15, 75, 17, 75, 22})));
        }
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.Oo0O0o0oO0o0oOoOo0(arrayList);
        o0oOoOoO0O0O0O0o0O.o0o0o0OoOo0o0oO0oO(1, 1, 0, 1);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String detailContent(List<String> list) {
        String str = list.get(0);
        String[] strArrSplit = str.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18711), new byte[]{-104, 120}));
        String[] strArr = (String[]) Arrays.copyOf(strArrSplit, strArrSplit.length - 1);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21945), new byte[0]);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9247, new byte[]{25, -85});
        StringBuilder sb = new StringBuilder();
        if (strArr.length > 0) {
            sb.append((CharSequence) strArr[0]);
            for (int i = 1; i < strArr.length; i++) {
                sb.append((CharSequence) strO0o0oO0o0O0O0OoOo0);
                sb.append((CharSequence) strArr[i]);
            }
        }
        JsonArray asJsonArray = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(categoryContent(sb.toString(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16803, new byte[]{102, -108}), false, new HashMap<>())).getAsJsonArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3877, new byte[]{92, -53, 92, -50, 92, -44, 92, -45}));
        ArrayList arrayList = new ArrayList();
        Iterator it = asJsonArray.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = ((JsonElement) it.next()).getAsJsonObject();
            if (!com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25028), new byte[]{-23, -45, -12, -75, -6, 1, 125, 82, 62, -2, 31, 63}).equals(asJsonObject.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7247), new byte[]{103, -100, 103, -123, 103, -114, 103, -75, 103, -98, 103, -117, 103, -115})).getAsString())) {
                if (!asJsonObject.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4896, new byte[]{74, -5, 74, -7, 74, -18, 74, -13, 74, -11, 74, -12}))) {
                    if (str.equals(asJsonObject.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12454), new byte[]{-99, 46, -99, 55, -99, 60, -99, 7, -99, 49, -99, 60})).getAsString())) {
                        strOO0o0o0O0O0oOoOo0o = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{-13, -27, -13, -4, -13, -9, -13, -52, -13, -3, -13, -14, -13, -2, -13, -10}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-524), asJsonObject);
                    }
                    String strOo0Oo0o0O0Oo0O0O0o = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{-63, 88, -63, 65, -63, 74, -63, 113, -63, 71, -63, 74}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9983, asJsonObject);
                    String strOoO0oOoO0O0Oo0oO0o = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{80, 106, 80, 114, 80, 122, 80, 64, 80, 118, 80, 120, 80, 119, 80, 126}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26909, asJsonObject);
                    o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo0 = new o0o0oO0o0O0O0OoOo0();
                    o0o0oo0o0o0o0oooo0.o0OoO0oO0oOoO0O0oO = strOoO0oOoO0O0Oo0oO0o;
                    o0o0oo0o0o0o0oooo0.oOo0Oo0oO0Oo0O0Oo0 = strOo0Oo0o0O0Oo0O0O0o;
                    arrayList.add(o0o0oo0o0o0o0oooo0);
                } else if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                    int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1658012922;
                    O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o != -555887686 ? iO0Oo0o0O0o0o0o0O0o != 1658012922 ? O0o0oOoOo0oOoO0o0O + 172 : O0o0oOoOo0oOoO0o0O + 30 : ((O0o0oOoOo0oOoO0o0O + 114) & (-2)) + 168) & (-2);
                }
            }
        }
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new oOoO0O0O0o0oOoOoO0(0);
        oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25385, new byte[]{-3, -123, 126, -120, 63, 4, -97, -16, 79, -87, 39, -116}), arrayList);
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0();
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(str);
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(strOO0o0o0O0O0oOoOo0o);
        oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20671, new byte[]{-89, -51, 45, 65, -23, 121, 10, 27}));
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0);
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO);
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.Oo0Oo0o0O0Oo0O0O0o(oo0o0o0o0oooo0o0oo);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String homeContent(boolean z) throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 268498642;
        O0o0oOoOo0oOoO0o0O = (iO0O0oO0O0oO0O0o0Oo != 154001256 ? iO0O0oO0O0oO0O0o0Oo != 268498642 ? O0o0oOoOo0oOoO0o0O + 48 : O0o0oOoOo0oOoO0o0O + 238 : O0o0oOoOo0oOoO0o0O + 120) & (-2);
        byte[] bArr = {-119, -20, -119, -21};
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 596532977;
        O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O != 350854394 ? iO0o0oOoOo0oOoO0o0O != 596532977 ? O0o0oOoOo0oOoO0o0O + 192 : O0o0oOoOo0oOoO0o0O + 116 : O0o0oOoOo0oOoO0o0O + 174) & (-2);
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16613;
        switch (1192095308 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1161881082:
                i = ((O0o0oOoOo0oOoO0o0O + 70) & (-2)) + 244;
                break;
            case 48049687:
                i = ((O0o0oOoOo0oOoO0o0O + 210) & (-2)) + 28;
                break;
            case 1192095308:
                i = O0o0oOoOo0oOoO0o0O + 62;
                break;
            case 1414951716:
                i = ((O0o0oOoOo0oOoO0o0O + 148) & (-2)) + 34;
                break;
            case 1444238378:
                i = O0o0oOoOo0oOoO0o0O + 92;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 10;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iOOoO0O0O0o0oOoOoO0, bArr);
        if (!this.O0OoO0OoOoOo0oO0oO.isEmpty()) {
            String str = this.O0OoO0OoOoOo0oO0oO;
            switch ((-132780907) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                case -1393255253:
                    i8 = ((O0o0oOoOo0oOoO0o0O + 76) & (-2)) + 100;
                    break;
                case -1020378553:
                    i8 = ((O0o0oOoOo0oOoO0o0O + 152) & (-2)) + 130;
                    break;
                case -789147267:
                    i8 = O0o0oOoOo0oOoO0o0O + 136;
                    break;
                case -132780907:
                    i8 = O0o0oOoOo0oOoO0o0O + 76;
                    break;
                case 1997049313:
                    i8 = ((O0o0oOoOo0oOoO0o0O + 232) & (-2)) + 170;
                    break;
                default:
                    i8 = O0o0oOoOo0oOoO0o0O + 158;
                    break;
            }
            O0o0oOoOo0oOoO0o0O = i8 & (-2);
            strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(str);
        }
        JSONArray jSONArray = new JSONArray(strO0o0oO0o0O0O0OoOo0);
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        byte[] bArr2 = {34, 73, 34, 33, 34, 11, 34, 11, 34, 5, 34, 46, 34, 9, 34, 78, 34, 60, 34, 10, 34, 0, 34, 8, 34, 11, 34, 24, 34, 13, 34, 66, 34, 93, 34, 92, 34, 95, 34, 19, 34, 29, 34, 29, 34, 23, 34, 28, 34, 23};
        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29016);
        int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 643415485;
        O0o0oOoOo0oOoO0o0O = (iOOoO0O0O0o0oOoOoO02 != 643415485 ? iOOoO0O0O0o0oOoOoO02 != 732941853 ? O0o0oOoOo0oOoO0o0O + 20 : O0o0oOoOo0oOoO0o0O + 120 : O0o0oOoOo0oOoO0o0O + 104) & (-2);
        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0O0oO0O0oO0O0o0Oo2, bArr2);
        byte[] bArr3 = {-2, 118, -39, 69, -3, 7, -118, -73};
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9769);
        switch (698006778 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -908691731:
                i2 = ((O0o0oOoOo0oOoO0o0O + 226) & (-2)) + 180;
                break;
            case -582597130:
                i2 = O0o0oOoOo0oOoO0o0O + 192;
                break;
            case 352411898:
                i2 = ((O0o0oOoOo0oOoO0o0O + 88) & (-2)) + 132;
                break;
            case 698006778:
                i2 = O0o0oOoOo0oOoO0o0O + 14;
                break;
            default:
                i2 = O0o0oOoOo0oOoO0o0O + 116;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i2 & (-2);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strO0o0oO0o0O0O0OoOo02, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0Oo0o0O0o0o0o0O0o, bArr3), null);
        switch ((-1767944678) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1767944678:
                i3 = O0o0oOoOo0oOoO0o0O + 100;
                break;
            case -91733976:
                i3 = O0o0oOoOo0oOoO0o0O + 170;
                break;
            case 1412198929:
                i3 = ((O0o0oOoOo0oOoO0o0O + 164) & (-2)) + 164;
                break;
            case 1418173290:
                i3 = ((O0o0oOoOo0oOoO0o0O + 174) & (-2)) + 174;
                break;
            case 1512428891:
                i3 = O0o0oOoOo0oOoO0o0O + 34;
                break;
            default:
                i3 = O0o0oOoOo0oOoO0o0O;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i3 & (-2);
        arrayList.add(o0ooo0oo0oooo0o0oo);
        int i9 = 0;
        while (i9 < jSONArray.length()) {
            int iO0O0oO0O0oO0O0o0Oo3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1686699542);
            O0o0oOoOo0oOoO0o0O = (iO0O0oO0O0oO0O0o0Oo3 != -1686699542 ? iO0O0oO0O0oO0O0o0Oo3 != 1021414874 ? O0o0oOoOo0oOoO0o0O + 208 : ((O0o0oOoOo0oOoO0o0O + 122) & (-2)) + 176 : O0o0oOoOo0oOoO0o0O + 142) & (-2);
            JSONObject jSONObject = jSONArray.getJSONObject(i9);
            byte[] bArr4 = {54, -109, -101, 12, -51, -56, -26, -74, 115, 0, 57, -59};
            switch ((-262700089) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                case -1793748026:
                    i4 = (O0o0oOoOo0oOoO0o0O + 122) & (-2);
                    i5 = i4 + 4;
                    i6 = i5 & (-2);
                    break;
                case -262700089:
                    i4 = O0o0oOoOo0oOoO0o0O;
                    i5 = i4 + 4;
                    i6 = i5 & (-2);
                    break;
                case 195682212:
                    i5 = ((O0o0oOoOo0oOoO0o0O + 22) & (-2)) + 16;
                    i6 = i5 & (-2);
                    break;
                case 413331335:
                    i5 = O0o0oOoOo0oOoO0o0O + 104;
                    i6 = i5 & (-2);
                    break;
                case 443519593:
                    i6 = (((O0o0oOoOo0oOoO0o0O + 42) & (-2)) + 12) & (-2);
                    break;
                default:
                    i5 = O0o0oOoOo0oOoO0o0O + 28;
                    i6 = i5 & (-2);
                    break;
            }
            O0o0oOoOo0oOoO0o0O = i6;
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10176, bArr4));
            if (!strOptString.isEmpty()) {
                String strOptString2 = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17352, new byte[]{12, -32, 6, 44, 3, 84, 1, -3, 0, -70, 0, 13, 0, 70, -128, 118, 64, 126, 32, 111, -112, 102, -56, 114}));
                if (strOptString2.isEmpty()) {
                    O0o0oOoOo0oOoO0o0O = 68;
                    if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1) == 0) {
                        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1343357454);
                        O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o2 != -1343357454 ? iO0Oo0o0O0o0o0o0O0o2 != -160223953 ? iO0Oo0o0O0o0o0o0O0o2 != 818844565 ? O0o0oOoOo0oOoO0o0O + 56 : ((O0o0oOoOo0oOoO0o0O + 72) & (-2)) + 244 : ((O0o0oOoOo0oOoO0o0O + 164) & (-2)) + 144 : O0o0oOoOo0oOoO0o0O + 128) & (-2);
                    }
                } else {
                    String strOptString3 = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8986, new byte[]{20, -19, 20, -4, 20, -20, 20, -30, 20, -24, 20, -30, 20, -20, 20, -5}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16127, new byte[]{-61, 60, -61, 49, -61, 58, -61, 60}));
                    String strOptString4 = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3956, new byte[]{-28, -51, -28, -63, -28, -53, -28, -33, -28, -30, -28, -46, -28, -34, -28, -45, -28, -44}), strOptString);
                    StringBuilder sb = new StringBuilder();
                    O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{34, 66}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27947, sb, strOptString);
                    sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29792, new byte[]{63, 94}));
                    sb.append(strOptString2);
                    String strOOo0oO0oOo0Oo0o0oO = O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{24, 77, 12, 24, 6, 50, 3, 39}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16932), sb, strOptString3);
                    arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOOo0oO0oOo0Oo0o0oO, strOptString4, null));
                    linkedHashMap.put(strOOo0oO0oOo0Oo0o0oO, MyLocal.getSortFilters());
                }
            } else if ((O0o0oOoOo0oOoO0o0O + 1) % 2 == 0) {
                switch ((-166631688) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                    case -1967056790:
                        i7 = ((O0o0oOoOo0oOoO0o0O + 172) & (-2)) + 16;
                        break;
                    case -1234826785:
                        i7 = O0o0oOoOo0oOoO0o0O + 104;
                        break;
                    case -524863751:
                        i7 = O0o0oOoOo0oOoO0o0O + 102;
                        break;
                    case -166631688:
                        i7 = O0o0oOoOo0oOoO0o0O + 40;
                        break;
                    case 1717716444:
                        i7 = O0o0oOoOo0oOoO0o0O + 44;
                        break;
                    default:
                        i7 = O0o0oOoOo0oOoO0o0O + 32;
                        break;
                }
                O0o0oOoOo0oOoO0o0O = i7 & (-2);
            }
            i9++;
            O0o0oOoOo0oOoO0o0O = 98;
        }
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(arrayList, linkedHashMap);
    }

    public void init(Context context, String str) {
        int i;
        switch (1753533363 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1061994557:
                i = ((O0o0oOoOo0oOoO0o0O + 196) & (-2)) + 178;
                break;
            case -723831770:
                i = ((O0o0oOoOo0oOoO0o0O + 110) & (-2)) + 128;
                break;
            case 694330641:
                i = O0o0oOoOo0oOoO0o0O + 158;
                break;
            case 1753533363:
                i = O0o0oOoOo0oOoO0o0O + 140;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 100;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        super.init(context, str);
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str);
    }

    public String playerContent(String str, String str2, List<String> list) {
        String[] strArrSplit = str2.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27797), new byte[]{-93, -115, -93, -6, -93, -115, -93, -6, -93, -115, -93, -6, -93, -115, -93, -6}), 2);
        String str3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12333, new byte[]{105, -10, 105, -21, 105, -24, 105, -19, 105, -23, 105, -95, 105, -73, 105, -74, 105, -28, 105, -10, 105, -29, 105, -69, 105, -11, 105, -6, 105, -28, 105, -7, 105, -5, 105, -19, 105, -7, 105, -2, 105, -17, 105, -7, 105, -21, 105, -26, 105, -24, 105, -13, 105, -31, 105, -21, 105, -10, 105, -83, 105, -29, 105, -18, 105, -45}) + strArrSplit[0] + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28154, new byte[]{-128, -110, -128, -49, -128, -40, -128, -37, -128, -50, -128, -110, -128, -43, -128, -40, -128, -36, -128, -39, -128, -50, -128, -110}) + strArrSplit[1];
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(str3);
        return o0oOoOoO0O0O0O0o0O.toString();
    }
}
