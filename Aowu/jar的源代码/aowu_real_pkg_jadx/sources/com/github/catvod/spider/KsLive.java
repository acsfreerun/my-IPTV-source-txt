package com.github.catvod.spider;

import android.content.Context;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class KsLive extends Spider {
    public static int O0O0o0OoOo0oO0oO0o = 462688358;
    public static final Pattern o0o0o0oOoO0oOo0OoO = Pattern.compile(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30999), new byte[]{-78, 15, -78, 17, -78, 22, -78, 28, -78, 23, -78, 15, -78, 36, -78, 86, -78, 39, -78, 39, -78, 49, -78, 54, -78, 49, -78, 44, -78, 49, -78, 57, -78, 52, -78, 39, -78, 43, -78, 44, -78, 57, -78, 44, -78, 61, -78, 39, -78, 39, -78, 69, -78, 80, -78, 86, -78, 82, -78, 71, -78, 81, -78, 67}));
    public String O0OoO0OoOoOo0oO0oO;
    public JSONObject O0o0oOoOo0oOoO0o0O;
    public final String O0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4279), new byte[]{-101, 99, -101, 127, -101, 127, -101, 123, -101, 120, -101, 49, -101, 36, -101, 36, -101, 103, -101, 98, -101, 125, -101, 110, -101, 37, -101, 96, -101, 126, -101, 106, -101, 98, -101, 120, -101, 99, -101, 100, -101, 126, -101, 37, -101, 104, -101, 100, -101, 102});

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
        String strOo0O0o0oO0o0oOoOo0;
        int i;
        byte[] bArr = {78, -127, 39, 26, 19, -35};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1960;
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1938816450;
        O0O0o0OoOo0oO0oO0o = (iO0O0oO0O0oO0O0o0Oo != 1209320756 ? iO0O0oO0O0oO0O0o0Oo != 1938816450 ? O0O0o0OoOo0oO0oO0o + 110 : O0O0o0OoOo0oO0oO0o + 132 : O0O0o0OoOo0oO0oO0o + 30) & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iOOoO0O0O0o0oOoOoO0, bArr);
        JSONObject jSONObject = this.O0o0oOoOo0oOoO0o0O;
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-637886330);
        O0O0o0OoOo0oO0oO0o = (iO0Oo0o0O0o0o0o0O0o != -637886330 ? iO0Oo0o0O0o0o0o0O0o != -615474055 ? iO0Oo0o0O0o0o0o0O0o != 477637137 ? O0O0o0OoOo0oO0oO0o + 196 : O0O0o0OoOo0oO0oO0o + 18 : O0O0o0OoOo0oO0oO0o + 82 : O0O0o0OoOo0oO0oO0o + 118) & (-2);
        String str3 = (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, strOO0o0O0O0o0o0oOo0o, jSONObject.optString(str));
        int length = str3.length();
        String str4 = this.O0oOoOoO0O0O0O0o0O;
        if (length < 7) {
            StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str4);
            int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4540014);
            O0O0o0OoOo0oO0oO0o = (iO0o0o0oOoO0oOo0OoO != -2032384304 ? iO0o0o0oOoO0oOo0OoO != -4540014 ? O0O0o0OoOo0oO0oO0o + 156 : O0O0o0OoOo0oO0oO0o + 200 : ((O0O0o0OoOo0oO0oO0o + 214) & (-2)) + 194) & (-2);
            byte[] bArr2 = {-48, 113, -48, 50, -48, 55, -48, 40, -48, 59, -48, 1, -48, 63, -48, 46, -48, 55, -48, 113, -48, 57, -48, 63, -48, 51, -48, 59, -48, 60, -48, 49, -48, 63, -48, 44, -48, 58, -48, 113, -48, 50, -48, 55, -48, 45, -48, 42};
            int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9610);
            switch ((-659050941) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                case -1957729526:
                    i = O0O0o0OoOo0oO0oO0o + 176;
                    break;
                case -1480023323:
                    i = ((O0O0o0OoOo0oO0oO0o + 8) & (-2)) + 158;
                    break;
                case -659050941:
                    i = O0O0o0OoOo0oO0oO0o + 188;
                    break;
                case 1347155548:
                    i = ((O0O0o0OoOo0oO0oO0o + 70) & (-2)) + 234;
                    break;
                default:
                    i = O0O0o0OoOo0oO0oO0o + 174;
                    break;
            }
            O0O0o0OoOo0oO0oO0o = i & (-2);
            sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0O0oO0O0oO0O0o0Oo2, bArr2));
            int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1090619059);
            O0O0o0OoOo0oO0oO0o = (iO0o0oOoOo0oOoO0o0O != -1090619059 ? iO0o0oOoOo0oOoO0o0O != -560900920 ? iO0o0oOoOo0oOoO0o0O != 1606182196 ? O0O0o0OoOo0oO0oO0o + 174 : O0O0o0OoOo0oO0oO0o : O0O0o0OoOo0oO0oO0o + 230 : O0O0o0OoOo0oO0oO0o + 36) & (-2);
            strOo0O0o0oO0o0oOoOo0 = sbOO0oO0oOo0oO0oO0Oo.toString();
        } else {
            StringBuilder sb = new StringBuilder();
            int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-217257152);
            O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO02 != -1529132966 ? iOOoO0O0O0o0oOoOoO02 != -217257152 ? O0O0o0OoOo0oO0oO0o + 154 : O0O0o0OoOo0oO0oO0o + 232 : ((O0O0o0OoOo0oO0oO0o + 184) & (-2)) + 110) & (-2);
            sb.append(str4);
            strOo0O0o0oO0o0oOoOo0 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{68, 71, 68, 4, 68, 1, 68, 30, 68, 13, 68, 55, 68, 9, 68, 24, 68, 1, 68, 71, 68, 6, 68, 7, 68, 6, 68, 69, 68, 15, 68, 9, 68, 5, 68, 13, 68, 10, 68, 7, 68, 9, 68, 26, 68, 12, 68, 71, 68, 4, 68, 1, 68, 27, 68, 28}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28950, sb);
        }
        StringBuilder sbOO0oO0oOo0oO0oO0Oo2 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOo0O0o0oO0o0oOoOo0);
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{76, -28, 76, -67, 76, -78, 76, -73, 76, -81, 76, -66, 76, -87, 76, -113, 76, -94, 76, -85, 76, -66, 76, -26, 76, -21, 76, -3, 76, -85, 76, -70, 76, -68, 76, -66, 76, -120, 76, -78, 76, -95, 76, -66, 76, -26, 76, -23, 76, -21, 76, -3, 76, -68, 76, -70, 76, -74, 76, -66, 76, -110, 76, -65, 76, -26}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28060, sbOO0oO0oOo0oO0oO0Oo2, str3);
        JSONArray jSONArray = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{10, -36, 10, -117, 10, -103, 10, -98, 10, -101, 10, -62}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8556), sbOO0oO0oOo0oO0oO0Oo2, str2), null, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(str4))).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27683, new byte[]{112, 44, -72, 69, 92, 102, 46, 104})).getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32607), new byte[]{62, 31, 62, 27, 62, 2, 62, 4}));
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject == null) {
                O0O0o0OoOo0oO0oO0o = 14;
                if ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 55) == 0) {
                    int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 735212109;
                    O0O0o0OoOo0oO0oO0o = (iO0o0oOoOo0oOoO0o0O2 != -343680151 ? iO0o0oOoOo0oOoO0o0O2 != 735212109 ? O0O0o0OoOo0oO0oO0o + 218 : O0O0o0OoOo0oO0oO0o + 20 : O0O0o0OoOo0oO0oO0o + 176) & (-2);
                }
            } else {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29748), new byte[]{-11, 38, -11, 50, -11, 51, -11, 47, -11, 40, -11, 53}));
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6853), new byte[]{111, 65, 111, 66, 111, 80, 111, 85, 111, 79, 111, 72, 111, 74}));
                    com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
                    oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16148), new byte[]{-28, -41, -28, -37})));
                    oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(strOptString);
                    oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16029), new byte[]{-103, 53, 76, -51, -90, 34, -45, 92, 105, -15, -76, -72})));
                    oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31842, new byte[]{-95, 113, -95, 103, -95, 114, -95, 101, -95, 110, -95, 111, -95, 104, -95, 97, -95, 69, -95, 105, -95, 115, -95, 104, -95, 114})));
                    arrayList.add(oo0o0o0o0oooo0o0oo);
                }
            }
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public String detailContent(List<String> list) throws Exception {
        int i;
        int length;
        int i2;
        int i3;
        switch (904821143 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1631437845:
            case 2146230179:
                i = O0O0o0OoOo0oO0oO0o + 180;
                break;
            case -589939499:
                i = O0O0o0OoOo0oO0oO0o + 212;
                break;
            case 96919420:
                i = O0O0o0OoOo0oO0oO0o + 144;
                break;
            case 904821143:
                i = O0O0o0OoOo0oO0oO0o + 122;
                break;
            default:
                i = O0O0o0OoOo0oO0oO0o + 162;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i & (-2);
        String str = list.get(0);
        String str2 = this.O0oOoOoO0O0O0O0o0O;
        JSONArray jSONArrayOptJSONArray = null;
        Matcher matcher = o0o0o0oOoO0oOo0OoO.matcher(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{71, 114, 71, 40, 71, 114}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27673, O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str2), str), null, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(str2)));
        if (!matcher.find()) {
            throw new Exception(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5789), new byte[]{-116, -119, -79, 40, 75, 21, 68, 3, -95, -48, -77, 102, -76, 78, -79, 27, -127, 90}));
        }
        String strGroup = matcher.group(1);
        if (strGroup == null || strGroup.isEmpty()) {
            throw new Exception(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4569), new byte[]{3, -61, 62, 98, -60, 95, -53, 73, 46, -102, 60, 44, 18, 20, 38, 85}));
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(strGroup.replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10954, new byte[]{-67, 57, -67, 35, -67, 42, -67, 42, -67, 46, -67, 32, -67, 36, -67, 46, -67, 32}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22318), new byte[]{-22, 113, -22, 106, -22, 115, -22, 115}))).optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21673, new byte[]{5, -65, 5, -69, 5, -89, 5, -75, 5, -91, 5, -71, 5, -70, 5, -71})).optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12373), new byte[]{-42, 95, 107, 123, 53, -22, 26, -68, 13, 46, -122, -40, 67, 43, -95, -40})).optJSONObject(0);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2833, new byte[]{48, -9, 48, -14, 48, -19, 48, -2, 48, -56, 48, -17, 48, -23, 48, -2, 48, -6, 48, -10}));
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28549), new byte[]{-87, -7, -44, -71, 106, 18, 53, 91, 26, -10, 13, 62}));
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15436, new byte[]{-67, -49, -67, -55, -67, -59, -67, -51, -67, -31, -67, -58, -67, -50, -67, -57}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        if (jSONObjectOptJSONObject3 != null) {
            String strOptString = jSONObjectOptJSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10910, new byte[]{15, 57, 15, 54, 15, 58, 15, 50}));
            if (!strOptString.isEmpty()) {
                oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(strOptString);
            }
        }
        if (jSONObjectOptJSONObject4 != null) {
            String strOptString2 = jSONObjectOptJSONObject4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3610), new byte[]{-63, -72, -63, -74, -63, -71, -63, -80}));
            if (!strOptString2.isEmpty()) {
                oo0o0o0o0oooo0o0oo.oO0O0O0O0oOoO0O0Oo(strOptString2);
            }
        }
        if (jSONObjectOptJSONObject2 != null) {
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17362), new byte[]{106, -18, 53, 35, -102, -58, -51, 42, -26, -4, -13, 38, -7, -58, 124, -90}));
            if (jSONObjectOptJSONObject5 != null) {
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14438, new byte[]{31, 86, -113, -83, -57, -7, -29, -45}));
                if (jSONObjectOptJSONObject6 != null) {
                    JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29407), new byte[]{41, -58, 41, -61, 41, -58, 41, -41, 41, -45, 41, -58, 41, -45, 41, -50, 41, -56, 41, -55, 41, -12, 41, -62, 41, -45}));
                    if (jSONObjectOptJSONObject7 != null) {
                        jSONArrayOptJSONArray = jSONObjectOptJSONObject7.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20994), new byte[]{50, 21, -103, 86, 76, -23, 38, 62, 19, 67, 9, -32, -124, -84, 66, 10, 33, 70, -112, -8, 72, 56, 36, 79, 18, 124, -119, 103}));
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null) {
            O0O0o0OoOo0oO0oO0o = 64;
            if ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 36) == 0) {
                switch (559066337 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -2047970336:
                        i3 = O0O0o0OoOo0oO0oO0o + 68;
                        break;
                    case 559066337:
                        i3 = O0O0o0OoOo0oO0oO0o + 194;
                        break;
                    case 1797703688:
                        i3 = O0O0o0OoOo0oO0oO0o + 108;
                        break;
                    case 1981325474:
                        i3 = O0O0o0OoOo0oO0oO0o + 224;
                        break;
                    default:
                        i3 = O0O0o0OoOo0oO0oO0o + 154;
                        break;
                }
                O0O0o0OoOo0oO0oO0o = i3 & (-2);
            }
            length = -1;
        } else {
            length = jSONArrayOptJSONArray.length() - 1;
        }
        while (length >= 0) {
            JSONObject jSONObjectOptJSONObject8 = jSONArrayOptJSONArray.optJSONObject(length);
            if (jSONObjectOptJSONObject8 != null) {
                String strOptString3 = jSONObjectOptJSONObject8.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11781), new byte[]{-37, -2, -37, -8, -37, -27}));
                if (!strOptString3.isEmpty()) {
                    String strOptString4 = jSONObjectOptJSONObject8.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18333), new byte[]{-126, -82, -126, -96, -126, -81, -126, -90}));
                    if (strOptString4.isEmpty()) {
                        strOptString4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3389), new byte[]{-37, 106, -3, -49});
                    }
                    StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOptString4);
                    sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11271), new byte[]{-118, 62}));
                    sbOO0oO0oOo0oO0oO0Oo.append(oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(strOptString3.getBytes()));
                    arrayList.add(sbOO0oO0oOo0oO0oO0Oo.toString());
                } else if ((((O0O0o0OoOo0oO0oO0o + 1) % 2) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                    switch ((-1086299250) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                        case -1086299250:
                            i2 = O0O0o0OoOo0oO0oO0o + 158;
                            break;
                        case -605258284:
                            i2 = O0O0o0OoOo0oO0oO0o + 142;
                            break;
                        case 511063237:
                            i2 = O0O0o0OoOo0oO0oO0o + 118;
                            break;
                        case 1705412754:
                            i2 = O0O0o0OoOo0oO0oO0o + 184;
                            break;
                        case 2091167757:
                            i2 = O0O0o0OoOo0oO0oO0o + 10;
                            break;
                        default:
                            i2 = O0O0o0OoOo0oO0oO0o + 146;
                            break;
                    }
                    O0O0o0OoOo0oO0oO0o = i2 & (-2);
                }
            }
            length--;
            int i4 = O0O0o0OoOo0oO0oO0o;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i4, 40, 7, 1, i4) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-409989849);
                O0O0o0OoOo0oO0oO0o = (iO0Oo0o0O0o0o0o0O0o != -2145941383 ? iO0Oo0o0O0o0o0o0O0o != -409989849 ? O0O0o0OoOo0oO0oO0o + 86 : O0O0o0OoOo0oO0oO0o + 130 : O0O0o0OoOo0oO0oO0o + 30) & (-2);
            }
        }
        if (arrayList.isEmpty()) {
            return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
        }
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19049, new byte[]{-87, 104});
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (it.hasNext()) {
                    sb.append((CharSequence) strOO0o0O0O0o0o0oOo0o);
                }
            }
        }
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(sb.toString());
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        String strOo0Oo0o0oOoO0O0o0o = O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(this.O0OoO0OoOoOo0oO0oO, null, null);
        this.O0o0oOoOo0oOoO0o0O = new JSONObject();
        JSONObject jSONObject = new JSONObject(strOo0Oo0o0oOoO0O0o0o);
        byte[] bArr = {126, 55, 126, 57, 126, 63, 126, 38, 126, 48, 126, 38, 126, 36};
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19736;
        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-808770965);
        O0O0o0OoOo0oO0oO0o = (iO0Oo0o0O0o0o0o0O0o2 != -876206777 ? iO0Oo0o0O0o0o0o0O0o2 != -808770965 ? iO0Oo0o0O0o0o0o0O0o2 != 1366859323 ? O0O0o0OoOo0oO0oO0o + 134 : O0O0o0OoOo0oO0oO0o + 28 : O0O0o0OoOo0oO0oO0o + 30 : ((O0O0o0OoOo0oO0oO0o + 178) & (-2)) + 226) & (-2);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0Oo0o0O0o0o0o0O0o, bArr));
        byte[] bArr2 = {118, -62, 118, -51, 118, -64, 118, -46, 118, -46};
        int iO0Oo0o0O0o0o0o0O0o3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14164);
        switch ((-56047507) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1126683630:
                i = O0O0o0OoOo0oO0oO0o + 194;
                break;
            case -836724726:
                i = ((O0O0o0OoOo0oO0oO0o + 108) & (-2)) + 86;
                break;
            case -56047507:
            case 1507186383:
                i = O0O0o0OoOo0oO0oO0o + 98;
                break;
            case 1197559745:
                i = ((O0O0o0OoOo0oO0oO0o + 212) & (-2)) + 68;
                break;
            default:
                i = O0O0o0OoOo0oO0oO0o + 114;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0Oo0o0O0o0o0o0O0o3, bArr2);
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-927928794);
        O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO0 != -927928794 ? iOOoO0O0O0o0oOoOoO0 != -33217736 ? O0O0o0OoOo0oO0oO0o + 58 : ((O0O0o0OoOo0oO0oO0o + 164) & (-2)) + 188 : O0O0o0OoOo0oO0oO0o + 168) & (-2);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(strOO0o0o0O0O0oOoOo0o);
        for (int i5 = 0; jSONArrayOptJSONArray != null && i5 < jSONArrayOptJSONArray.length(); i5++) {
            int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1335417916);
            O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO02 != -1335417916 ? iOOoO0O0O0o0oOoOoO02 != -500093959 ? O0O0o0OoOo0oO0oO0o + 194 : O0O0o0OoOo0oO0oO0o + 140 : O0O0o0OoOo0oO0oO0o + 130) & (-2);
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i5);
            byte[] bArr3 = {-49, 50, -49, 63, -49, 54, -49, 35, -49, 25, -49, 47, -49, 34};
            int iO0Oo0o0O0o0o0o0O0o4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19022;
            int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-330502048);
            O0O0o0OoOo0oO0oO0o = (iO0O0oO0O0oO0O0o0Oo != -330502048 ? iO0O0oO0O0oO0O0o0Oo != 932609037 ? O0O0o0OoOo0oO0oO0o + 224 : O0O0o0OoOo0oO0oO0o + 104 : O0O0o0OoOo0oO0oO0o + 244) & (-2);
            String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0Oo0o0O0o0o0o0O0o4, bArr3);
            switch (450865614 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                case 185802227:
                    i2 = O0O0o0OoOo0oO0oO0o + 184;
                    break;
                case 450865614:
                    i2 = O0O0o0OoOo0oO0oO0o + 114;
                    break;
                case 851927026:
                    i2 = ((O0O0o0OoOo0oO0oO0o + 30) & (-2)) + 64;
                    break;
                case 1900958270:
                    i2 = O0O0o0OoOo0oO0oO0o + 48;
                    break;
                default:
                    i2 = O0O0o0OoOo0oO0oO0o + 90;
                    break;
            }
            O0O0o0OoOo0oO0oO0o = i2 & (-2);
            String strOptString = jSONObjectOptJSONObject2.optString(strOO0o0o0O0O0oOoOo0o2);
            if (!strOptString.isEmpty()) {
                if (jSONObjectOptJSONObject == null) {
                    O0O0o0OoOo0oO0oO0o = 6;
                    if (((((6 * 6) + 13) % 81) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                        int iOOoO0O0O0o0oOoOoO03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1253837205;
                        O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO03 != 1253837205 ? iOOoO0O0O0o0oOoOoO03 != 1740669543 ? O0O0o0OoOo0oO0oO0o + 212 : O0O0o0OoOo0oO0oO0o + 222 : O0O0o0OoOo0oO0oO0o + 176) & (-2);
                    }
                } else {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(strOptString);
                    if (jSONArrayOptJSONArray2 != null) {
                        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1984786384);
                        O0O0o0OoOo0oO0oO0o = (iO0O0oO0O0oO0O0o0Oo2 != -1984786384 ? iO0O0oO0O0oO0O0o0Oo2 != -1077729075 ? O0O0o0OoOo0oO0oO0o + 58 : O0O0o0OoOo0oO0oO0o + 22 : O0O0o0OoOo0oO0oO0o + 96) & (-2);
                        if (jSONArrayOptJSONArray2.length() != 0) {
                            int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1009525677);
                            O0O0o0OoOo0oO0oO0o = (iO0o0oOoOo0oOoO0o0O != -1009525677 ? iO0o0oOoOo0oOoO0o0O != 164593960 ? O0O0o0OoOo0oO0oO0o + 146 : ((O0O0o0OoOo0oO0oO0o + 126) & (-2)) + 166 : O0O0o0OoOo0oO0oO0o + 82) & (-2);
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(0);
                            if (jSONObjectOptJSONObject3 == null) {
                                if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (((((r6 + 72) * (r6 + 72)) * 7) - 1) - O0O0o0OoOo0oO0oO0o)) == 0) {
                                    int iOOoO0O0O0o0oOoOoO04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1632851824;
                                    O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO04 != -33372730 ? iOOoO0O0O0o0oOoOoO04 != 1091883545 ? iOOoO0O0O0o0oOoOoO04 != 1632851824 ? O0O0o0OoOo0oO0oO0o + 76 : O0O0o0OoOo0oO0oO0o + 174 : O0O0o0OoOo0oO0oO0o + 162 : O0O0o0OoOo0oO0oO0o + 126) & (-2);
                                }
                            } else {
                                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7019), new byte[]{50, -7, 50, -17, 50, -31, 50, -7, 50, -18}));
                                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() != 0) {
                                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3.optJSONObject(0);
                                    if (jSONObjectOptJSONObject4 == null) {
                                        if ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (((((r6 + 124) * (r6 + 124)) * 7) - 1) - O0O0o0OoOo0oO0oO0o)) == 0) {
                                            switch (199890259 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                                                case -1994995916:
                                                    i3 = O0O0o0OoOo0oO0oO0o + 142;
                                                    break;
                                                case -1946837820:
                                                    i3 = ((O0O0o0OoOo0oO0oO0o + 54) & (-2)) + 246;
                                                    break;
                                                case -532125513:
                                                    i3 = ((O0O0o0OoOo0oO0oO0o + 206) & (-2)) + 76;
                                                    break;
                                                case 199890259:
                                                    i3 = O0O0o0OoOo0oO0oO0o + 106;
                                                    break;
                                                case 1325963523:
                                                    i3 = ((O0O0o0OoOo0oO0oO0o + 252) & (-2)) + 34;
                                                    break;
                                                default:
                                                    i3 = O0O0o0OoOo0oO0oO0o + 10;
                                                    break;
                                            }
                                            O0O0o0OoOo0oO0oO0o = i3 & (-2);
                                        }
                                    } else {
                                        String strOptString2 = jSONObjectOptJSONObject4.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19941, new byte[]{-98, -108}));
                                        if (!strOptString2.isEmpty()) {
                                            this.O0o0oOoOo0oOoO0o0O.put(strOptString, strOptString2);
                                        }
                                    }
                                }
                            }
                        } else if ((((O0O0o0OoOo0oO0oO0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                            switch (1814576220 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                                case -1881309634:
                                    i4 = O0O0o0OoOo0oO0oO0o + 70;
                                    break;
                                case -1594928390:
                                    i4 = O0O0o0OoOo0oO0oO0o + 82;
                                    break;
                                case -844441916:
                                    i4 = ((O0O0o0OoOo0oO0oO0o + 124) & (-2)) + 128;
                                    break;
                                case -432414278:
                                    i4 = O0O0o0OoOo0oO0oO0o + 206;
                                    break;
                                case 1814576220:
                                    i4 = O0O0o0OoOo0oO0oO0o + 248;
                                    break;
                                default:
                                    i4 = O0O0o0OoOo0oO0oO0o + 110;
                                    break;
                            }
                            O0O0o0OoOo0oO0oO0o = i4 & (-2);
                        }
                    }
                }
            }
        }
        return strOo0Oo0o0oOoO0O0o0o;
    }

    public void init(Context context, String str) {
        int i;
        switch ((-690059988) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1944671068:
                i = ((O0O0o0OoOo0oO0oO0o + 206) & (-2)) + 176;
                break;
            case -690059988:
                i = O0O0o0OoOo0oO0oO0o + 2;
                break;
            case -255982172:
                i = ((O0O0o0OoOo0oO0oO0o + 230) & (-2)) + 32;
                break;
            case 1093123989:
                i = O0O0o0OoOo0oO0oO0o + 26;
                break;
            case 1363438872:
                i = ((O0O0o0OoOo0oO0oO0o + 34) & (-2)) + 8;
                break;
            default:
                i = O0O0o0OoOo0oO0oO0o + 116;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i & (-2);
        super.init(context, str);
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str);
    }

    public String playerContent(String str, String str2, List<String> list) {
        String strO0o0oOoOo0oOoO0o0O = oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(str2);
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29371), new byte[]{-5, -7, -5, -2, -5, -21, -5, -3, -5, -91, -5, -24, -5, -19, -5, -18, -5, -22, -5, -15}), com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5870), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "ѺјэўћћіИЂЙЇЗПѠўљѓјрфЗѹѣЗІЇЙЇЌЗѠўљЁЃЌЗяЁЃОЗѶччћђѠђѕѼўуИЂЄЀЙЄЁЗПѼѿѣѺѻЛЗћўќђЗѰђєќјОЗѴџхјњђИІЃЏЙЇЙЇЙЇЗѤіёіхўИЂЄЀЙЄЁЗѲѓѐИІЃЏЙЇЙЇЙЇ")));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16777, new byte[]{80, -85, 80, -67, 80, -67, 80, -65, 80, -81, 80, -71, 80, -83}), this.O0oOoOoO0O0O0O0o0O + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29688, new byte[]{-102, -84}));
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0OoOoOo0O0OoOoOo0(0);
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(strO0o0oOoOo0oOoO0o0O);
        o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(map);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        return searchContent(str, z, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21439), new byte[]{-46, -5}));
    }

    public String searchContent(String str, boolean z, String str2) {
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19585), new byte[0]);
    }
}
