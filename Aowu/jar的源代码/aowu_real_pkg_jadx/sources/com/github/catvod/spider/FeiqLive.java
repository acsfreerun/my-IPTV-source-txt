package com.github.catvod.spider;

import android.content.Context;
import android.os.Build;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class FeiqLive extends Spider {
    public static final String O0oOoOoO0O0O0O0o0O = UUID.randomUUID().toString();
    public static int o0o0o0oOoO0oOo0OoO = 488904582;
    public String O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21565, new byte[]{-14, 23, 121, 75, 60, -21, -98, 63, -49, 29, -25, -68, -13, -26, 121, -123, 60, -126, -98, 16, -49, 18, -25, -14, 115, -2, -71, -125, -36, -61, 110, 18, -73, 14, -37, -25, 109, -6, -74, -97, -37, 75, 109, -35, -74, -20, 91, 12, -83, -113, -42, -77, 107, 67, 53, -64, 26, -78, 13, 29});
    public String O0o0oOoOo0oOoO0o0O;

    public FeiqLive() {
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 560, new byte[]{-44, 85, 106, 89, 53, 126, 26, -33, 13, 22, 6, -37, 3, 7, 1, -39, 0, -101, -128, 6, 64, 92, -96, 95, -48, 106, -24, 76, -12, 66, -6, 77});
    }

    public static JSONObject O0OoO0OoOoOo0oO0oO(String str) {
        return new JSONObject(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(str, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27495), new byte[]{90, 25, 90, 44, 90, 20, 90, 58, 90, 51, 90, 28, 90, 50, 90, 21, 90, 36, 90, 6, 90, 0, 90, 45, 90, 8, 90, 36, 90, 44, 90, 32}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18540, new byte[]{45, 49, 22, -21, -117, 39, 69, -13, -94, -128, -47, 16, 104, -30, -76, 43, -38, 98, 109, 122, -74, -30, 91, 0, 45, -59, -106, -101, -53, 41, 101, -8})));
    }

    public static HashMap o0OoO0oO0oOoO0O0oO() throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4793, new byte[]{121, 97, 121, 117, 121, 116, 121, 104, 121, 111, 121, 114, 121, 105, 121, 122, 121, 97, 121, 116, 121, 105, 121, 111, 121, 110}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19655, new byte[0]));
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32689), new byte[]{-30, -11, -30, -16, -30, -5, -30, -10});
        String str = O0oOoOoO0O0O0O0o0O;
        map.put(strO0o0oO0o0O0O0OoOo0, str);
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29844), new byte[]{-75, -126, -75, -125, -75, -112, -75, -113, -75, -123, -75, -125}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31515), new byte[]{-88, 65}));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2266, new byte[]{-69, 32, 93, -60, 46, -75, -105, 30, 75, -45, -91, -75, -46, -97, 105, 27}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2196, new byte[]{35, 48, 35, 38, 35, 46, 35, 55}));
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14140, new byte[]{-62, -2, 97, 47, 48, -44, -104, 54});
        JSONObject jSONObject = new JSONObject();
        byte[] bArr = {16, 76, 16, 92, 16, 70, 16, 3, 16, 95, 16, 77, 16, 89, 16, 89, 16, 76, 16, 75, 16, 73};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25400;
        switch ((-1894877205) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1894877205:
                i = o0o0o0oOoO0oOo0OoO + 96;
                break;
            case -1621200742:
                i = o0o0o0oOoO0oOo0OoO + 56;
                break;
            case -663029056:
                i = ((o0o0o0oOoO0oOo0OoO + 88) & (-2)) + 126;
                break;
            case -149754335:
                i = o0o0o0oOoO0oOo0OoO + 188;
                break;
            case 729155006:
                i = ((o0o0o0oOoO0oOo0OoO + 244) & (-2)) + 60;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 186;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iOOoO0O0O0o0oOoOoO0, bArr);
        byte[] bArr2 = {86, -20, -85, 95};
        switch (1362019798 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1696980950:
                i2 = ((o0o0o0oOoO0oOo0OoO + 80) & (-2)) + 242;
                break;
            case 401981360:
                i2 = ((o0o0o0oOoO0oOo0OoO + 50) & (-2)) + 128;
                break;
            case 1362019798:
                i2 = o0o0o0oOoO0oOo0OoO + 178;
                break;
            case 1689812879:
                i2 = ((o0o0o0oOoO0oOo0OoO + 26) & (-2)) + 46;
                break;
            case 1970117087:
                i2 = o0o0o0oOoO0oOo0OoO + 238;
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 8;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i2 & (-2);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3531);
        switch (1654185461 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -667093613:
                i3 = ((o0o0o0oOoO0oOo0OoO + 158) & (-2)) + 112;
                break;
            case 224125815:
                i3 = o0o0o0oOoO0oOo0OoO + 106;
                break;
            case 691781135:
                i3 = o0o0o0oOoO0oOo0OoO + 192;
                break;
            case 1654185461:
                i3 = o0o0o0oOoO0oOo0OoO + 54;
                break;
            default:
                i3 = o0o0o0oOoO0oOo0OoO + 86;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i3 & (-2);
        String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0O0oO0O0oO0O0o0Oo, bArr2);
        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1727469652;
        o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo2 != -1989353617 ? iO0O0oO0O0oO0O0o0Oo2 != -1300197307 ? iO0O0oO0O0oO0O0o0Oo2 != 1727469652 ? o0o0o0oOoO0oOo0OoO + 216 : o0o0o0oOoO0oOo0OoO + 84 : ((o0o0o0oOoO0oOo0OoO + 64) & (-2)) + 48 : ((o0o0o0oOoO0oOo0OoO + 220) & (-2)) + 184) & (-2);
        jSONObject.put(strO0o0oO0o0O0O0OoOo02, strOO0o0O0O0o0o0oOo0o2);
        switch (1711893052 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1294985462:
                i4 = o0o0o0oOoO0oOo0OoO + 120;
                break;
            case -397253561:
                i4 = o0o0o0oOoO0oOo0OoO + 206;
                break;
            case 841877922:
                i4 = o0o0o0oOoO0oOo0OoO + 176;
                break;
            case 1711893052:
                i4 = o0o0o0oOoO0oOo0OoO + 210;
                break;
            default:
                i4 = o0o0o0oOoO0oOo0OoO + 182;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i4 & (-2);
        byte[] bArr3 = {59, 122, 59, 127, 59, 60, 59, 101, 59, 126, 59, 114};
        int iO0O0oO0O0oO0O0o0Oo3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5354);
        switch (742409123 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -2043982004:
                i5 = ((o0o0o0oOoO0oOo0OoO + 70) & (-2)) + 86;
                break;
            case 742409123:
                i5 = o0o0o0oOoO0oOo0OoO + 246;
                break;
            case 891000563:
                i5 = o0o0o0oOoO0oOo0OoO + 248;
                break;
            case 1129253819:
                i5 = o0o0o0oOoO0oOo0OoO + 186;
                break;
            case 1232040397:
                i5 = o0o0o0oOoO0oOo0OoO + 120;
                break;
            default:
                i5 = o0o0o0oOoO0oOo0OoO + 70;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i5 & (-2);
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0O0oO0O0oO0O0o0Oo3, bArr3), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24121, new byte[0]));
        jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7870, new byte[]{123, 118, 123, 113, 123, 105, 123, 118, 123, 107, 123, 50, 123, 124, 123, 112, 123, 123, 123, 122}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23954, new byte[0]));
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7900), new byte[]{85, 67, 85, 81, 85, 69, 85, 69, 85, 88, 85, 95, 85, 93}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4008), new byte[]{-90, 22, -90, 10, -90, 23, -90, 10, -90, 18}));
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14178, new byte[]{-100, -36, 78, 42, 39, 1, -109, -32, -55, -82, 100, -105}), Build.VERSION.RELEASE);
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17064, new byte[]{17, -105, 17, -110, 17, -107, 17, -103}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21639, new byte[0]));
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22242), new byte[]{105, -17, 105, -10, 105, -14, 105, -14, 105, -2, 105, -73, 105, -12, 105, -9, 105, -13, 105, -13, 105, -7}), Build.MODEL);
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6735), new byte[]{-39, 97, -20, -23, -10, 54, 123, 78, 61, -5, 30, -83, -113, 10}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11910), new byte[0]));
        jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19114, new byte[]{7, -57, 7, -42, 7, -51, 7, -114, 7, -54, 7, -50, 7, -58, 7, -54}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5562, new byte[0]));
        jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4722), new byte[]{23, -96, 23, -92, 23, -84, 23, -96}), str);
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30113), new byte[]{-128, -12, 64, 45, -96, 82, 80, 123, 40, 106, 20, 97}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1466), new byte[]{-118, 80}));
        map.put(strOO0o0O0O0o0o0oOo0o, oOo0Oo0oO0Oo0O0Oo0(jSONObject));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18441, new byte[]{67, 80, 67, 118, 67, 96, 67, 119, 67, 40, 67, 68, 67, 98, 67, 96, 67, 107, 67, 113}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11480, new byte[]{43, 26, -107, -47, 74, -75, -91, 26, -46, -61, -23, 43, 116, -126, 58, 98, -99, 5, -50, -89, 103, 100, -77, -105}));
        return map;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(JSONObject jSONObject) {
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(jSONObject.toString(), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1824), new byte[]{-60, -72, -60, -115, -60, -75, -60, -101, -60, -110, -60, -67, -60, -109, -60, -76, -60, -123, -60, -89, -60, -95, -60, -116, -60, -87, -60, -123, -60, -115, -60, -127}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1993), new byte[]{112, 33, 112, 21, 112, 46, 112, 1, 112, 15, 112, 33, 112, 12, 112, 42, 112, 20, 112, 55, 112, 50, 112, 30, 112, 60, 112, 17, 112, 26, 112, 23}));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String categoryContent(java.lang.String r18, java.lang.String r19, boolean r20, java.util.HashMap<java.lang.String, java.lang.String> r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.FeiqLive.categoryContent(java.lang.String, java.lang.String, boolean, java.util.HashMap):java.lang.String");
    }

    public String detailContent(List<String> list) throws JSONException {
        String strOptString;
        int i;
        int i2;
        String str = list.get(0);
        if (str.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10045), new byte[]{-72, -34}))) {
            AwInit.finishActivity();
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31532), new byte[0]);
        }
        String[] strArrSplit = str.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15783, new byte[]{106, 0}));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22407), new byte[]{-90, -119, -90, -117, -90, -105, -90, -117, -90, -118, -90, -96, -90, -107, -90, -103}), strArrSplit[0]);
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19438, new byte[]{46, -28, 23, 37, -117, -42, -59, -78, -30, -128, 113, 43, 56, -45, 28, 57}), strArrSplit[1]);
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16194), new byte[]{64, -100, 64, -116, 64, -119, 64, -118}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2835, new byte[]{52, -87}));
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13794, new byte[]{-99, -127, 78, -103, 39, 27, -109, -37, -55, -128, -28, -100, 114, 30, -71, 65, -36, -8}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19401), new byte[]{38, -67, 38, -75}));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JSONArray jSONArray = O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{24, 109, 12, 87, 6, 33, 3, 63, -127, -75, -64, -19, 96, 12, 48, 81, -104, 108, -52, 111, 102, 110, -77, 112, -39, -34, -20, -84, 118, 9, -69, 70, -35, -3}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24146, sb), Collections.singletonMap(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21471), new byte[]{109, -19, 54, -91, -101, 22, -51, -48}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(oOo0Oo0oO0Oo0O0Oo0(jSONObject))), o0OoO0oO0oOoO0O0oO())).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30161), new byte[]{50, -61, 50, -58, 50, -45, 50, -58}));
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length() - 1;
        while (length >= 0) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(length);
            String strOptString2 = jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27574, new byte[]{-26, -26, 115, 42, 57, -64, 28, -92, 14, 26, 7, 91, 3, -11, -127, -96, -64, -71, 96, 26, 48, 93}));
            if (strOptString2.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2731, new byte[]{75, 82, 37, -115, -110, -30, -55, 85, 100, -114, 50, 99, 25, 21, 12, -82, -122, 115}))) {
                strOptString = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16187, new byte[]{76, -52, 46, 64, 99, -6, -64, -62});
                if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                    switch ((-1060323412) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                        case -2115265645:
                            i2 = o0o0o0oOoO0oOo0OoO + 138;
                            break;
                        case -1060323412:
                            i2 = o0o0o0oOoO0oOo0OoO + 136;
                            break;
                        case -876935417:
                            i2 = ((o0o0o0oOoO0oOo0OoO + 132) & (-2)) + 252;
                            break;
                        case -517207990:
                            i2 = o0o0o0oOoO0oOo0OoO + 96;
                            break;
                        case -287558698:
                            i2 = o0o0o0oOoO0oOo0OoO + 112;
                            break;
                        default:
                            i2 = o0o0o0oOoO0oOo0OoO + 220;
                            break;
                    }
                    o0o0o0oOoO0oOo0OoO = i2 & (-2);
                }
            } else {
                strOptString = jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 448, new byte[]{-104, 42, -104, 44, -104, 58, -104, 45, -104, 0, -104, 49, -104, 54, -104, 60, -104, 52, -104, 49, -104, 62, -104, 50, -104, 58}));
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20718), new byte[]{-33, 97, -17, -26, 119, -85, -69, -113, -35, -82, 110, -111, 55, 24}), strOptString2);
            jSONObject3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5380, new byte[]{4, -63, 4, -62, 4, -35, 4, -64, 4, -58, 4, -19, 4, -37, 4, -42}), strArrSplit[0]);
            jSONObject3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22219, new byte[]{-123, 107, -62, -30, -31, 53, -16, -61, -8, 56, 124, 119, 62, 125, -97, 110}), strArrSplit[1]);
            arrayList.add(strOptString + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2915), new byte[]{-3, -85}) + oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(jSONObject3.toString().getBytes()));
            length += -1;
            if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                switch ((-1309043565) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                    case -1309043565:
                        i = o0o0o0oOoO0oOo0OoO + 66;
                        break;
                    case -1072762352:
                        i = o0o0o0oOoO0oOo0OoO + 252;
                        break;
                    case 412330246:
                        i = o0o0o0oOoO0oOo0OoO + 72;
                        break;
                    case 2025851524:
                        i = o0o0o0oOoO0oOo0OoO + 226;
                        break;
                    default:
                        i = o0o0o0oOoO0oOo0OoO + 232;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i & (-2);
            }
        }
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5724), new byte[]{-42, 83, 15, 90, 43, 94, 18, 70, -44, 102, -59, 48, 19, -113, 19, 88, 18, -7, 3, -46, 9, -28, -94, -82, -94, -87, -94, -88, -94, -85}));
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1426, new byte[]{-11, -65, -6, -103, -3, 23, -2, -13, 127, 54, -65, -39, 95, -78}));
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9713, new byte[]{-122, -53});
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it.next());
                if (it.hasNext()) {
                    sb2.append((CharSequence) strOO0o0O0O0o0o0oOo0o);
                }
            }
        }
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(sb2.toString());
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11068), new byte[]{-76, -78}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 15416, new byte[]{-62, 32, 59, -111}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23864, new byte[]{-13, -58}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 265, new byte[]{113, 121, 126, -108}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29809), new byte[]{105, 122, 105, 122, 105, 120}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18713, new byte[]{23, 34, 24, -55}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25901, new byte[]{38, 72}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31178), new byte[]{71, -97, 88, 62}), null));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public void init(Context context, String str) {
        int i;
        int i2;
        int i3;
        switch (1956505322 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1978946145:
                i = ((o0o0o0oOoO0oOo0OoO + 118) & (-2)) + 14;
                break;
            case -1513782853:
                i = o0o0o0oOoO0oOo0OoO + 134;
                break;
            case 159793825:
                i = ((o0o0o0oOoO0oOo0OoO + 108) & (-2)) + 36;
                break;
            case 662317747:
                i = o0o0o0oOoO0oOo0OoO + 68;
                break;
            case 1956505322:
                i = o0o0o0oOoO0oOo0OoO + 138;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 168;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        super.init(context, str);
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-689268019);
        o0o0o0oOoO0oOo0OoO = (iO0o0o0oOoO0oOo0OoO != -1959886628 ? iO0o0o0oOoO0oOo0OoO != -689268019 ? o0o0o0oOoO0oOo0OoO + 100 : o0o0o0oOoO0oOo0OoO + 236 : o0o0o0oOoO0oOo0OoO + 174) & (-2);
        byte[] bArr = {-5, 74, -5, 86, -5, 86, -5, 82, -5, 81, -5, 24, -5, 13, -5, 13, -5, 82, -5, 87, -5, 78, -5, 78, -5, 65, -5, 68, -5, 69, -5, 12, -5, 64, -5, 87, -5, 86, -5, 87, -5, 71, -5, 67, -5, 67, -5, 12, -5, 65, -5, 76, -5, 13, -5, 70, -5, 77, -5, 79, -5, 67, -5, 75, -5, 76, -5, 13, -5, 79, -5, 67, -5, 81, -5, 86, -5, 71, -5, 80, -5, 13, -5, 80, -5, 67, -5, 85, -5, 13, -5, 19, -5, 26};
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11495;
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-722903158);
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != -1446855934 ? iO0o0oOoOo0oOoO0o0O != -722903158 ? iO0o0oOoOo0oOoO0o0O != 2112886752 ? o0o0o0oOoO0oOo0OoO + 184 : ((o0o0o0oOoO0oOo0OoO + 38) & (-2)) + 64 : o0o0o0oOoO0oOo0OoO + 62 : ((o0o0o0oOoO0oOo0OoO + 200) & (-2)) + 242) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0O0oO0O0oO0O0o0Oo, bArr);
        switch ((-219919870) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -219919870:
                i2 = o0o0o0oOoO0oOo0OoO + 32;
                break;
            case -134308864:
                i2 = o0o0o0oOoO0oOo0OoO + 136;
                break;
            case 655140995:
                i2 = ((o0o0o0oOoO0oOo0OoO + 98) & (-2)) + 2;
                break;
            case 1930774474:
                i2 = ((o0o0o0oOoO0oOo0OoO + 4) & (-2)) + 134;
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 234;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i2 & (-2);
        String strOo0Oo0o0oOoO0O0o0o = O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(strOO0o0o0O0O0oOoOo0o, null, null);
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1526537944;
        o0o0o0oOoO0oOo0OoO = (iOOoO0O0O0o0oOoOoO0 != -1257881627 ? iOOoO0O0O0o0oOoOoO0 != 853712849 ? iOOoO0O0O0o0oOoOoO0 != 1526537944 ? o0o0o0oOoO0oOo0OoO + 244 : o0o0o0oOoO0oOo0OoO + 208 : ((o0o0o0oOoO0oOo0OoO + 32) & (-2)) + 210 : o0o0o0oOoO0oOo0OoO + 26) & (-2);
        byte[] bArr2 = {117, 37, 117, 17, 117, 42, 117, 5, 117, 11, 117, 37, 117, 8, 117, 46, 117, 16, 117, 51, 117, 54, 117, 26, 117, 56, 117, 21, 117, 30, 117, 19};
        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25095;
        int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 888313834;
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O2 != -897178030 ? iO0o0oOoOo0oOoO0o0O2 != 814886725 ? iO0o0oOoOo0oOoO0o0O2 != 888313834 ? o0o0o0oOoO0oOo0OoO + 170 : o0o0o0oOoO0oOo0OoO + 182 : o0o0o0oOoO0oOo0OoO + 228 : o0o0o0oOoO0oOo0OoO + 146) & (-2);
        JSONArray jSONArray = new JSONArray(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(strOo0Oo0o0oOoO0O0o0o, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0O0oO0O0oO0O0o0Oo2, bArr2), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2275), new byte[]{-4, 54, 126, 104, 63, 102, -97, -45, 79, -112, -89, -104, -45, -90, 105, -119, 52, -77, -102, 18, -51, 86, 102, -38, -77, 40, -39, -19, -20, -110, -10, 37})));
        int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1785889812;
        o0o0o0oOoO0oOo0OoO = (iO0o0o0oOoO0oOo0OoO2 != -1493618106 ? iO0o0o0oOoO0oOo0OoO2 != -187570901 ? iO0o0o0oOoO0oOo0OoO2 != 1785889812 ? o0o0o0oOoO0oOo0OoO + 92 : o0o0o0oOoO0oOo0OoO + 24 : ((o0o0o0oOoO0oOo0OoO + 192) & (-2)) + 250 : ((o0o0o0oOoO0oOo0OoO + 104) & (-2)) + 236) & (-2);
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(jSONArray));
        StringBuilder sb = new StringBuilder();
        String str2 = this.O0OoO0OoOoOo0oO0oO;
        int iO0o0o0oOoO0oOo0OoO3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-300924032);
        o0o0o0oOoO0oOo0OoO = (iO0o0o0oOoO0oOo0OoO3 != -300924032 ? iO0o0o0oOoO0oOo0OoO3 != -43411915 ? o0o0o0oOoO0oOo0OoO + 122 : ((o0o0o0oOoO0oOo0OoO + 36) & (-2)) + 126 : o0o0o0oOoO0oOo0OoO + 134) & (-2);
        sb.append(str2);
        String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27386, new byte[]{-121, -100, -121, -59, -121, -126, -121, -118, -121, -126, -121, -100, -121, -41, -121, -36, -121, -34, -121, -46, -121, -38, -121, -35});
        switch ((-583801172) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1148458642:
                i3 = o0o0o0oOoO0oOo0OoO + 250;
                break;
            case -1039345406:
                i3 = o0o0o0oOoO0oOo0OoO + 134;
                break;
            case -583801172:
                i3 = o0o0o0oOoO0oOo0OoO + 94;
                break;
            case 1547078699:
                i3 = ((o0o0o0oOoO0oOo0OoO + 128) & (-2)) + 228;
                break;
            case 2026075598:
                i3 = o0o0o0oOoO0oOo0OoO + 130;
                break;
            default:
                i3 = o0o0o0oOoO0oOo0OoO + 220;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i3 & (-2);
        sb.append(strOO0o0o0O0O0oOoOo0o2);
        this.O0o0oOoOo0oOoO0o0O = O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(sb.toString(), null, o0OoO0oO0oOoO0O0oO())).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19665, new byte[]{-19, -1, -19, -5, -19, -19, -19, -7})).getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12531, new byte[]{-43, 46, -43, 48, -43, 38, -43, 44, -43, 44, -43, 41, -43, 24, -43, 60, -43, 43, -43, 23, -43, 42, -43, 58, -43, 36, -43, 19, -43, 35, -43, 39, -43, 34, -43, 36})).optString(0);
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(str2));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JSONArray jSONArray = O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{114, 103, -71, 82, 92, -93, 46, 122, 23, 21, 11, -67, 5, -69, 2, -117, 1, 29, -128, -44}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24136), sb), Collections.singletonMap(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1011, new byte[]{-26, 67, -26, 71, -26, 81, -26, 69}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(oOo0Oo0oO0Oo0O0Oo0(jSONObject))), o0OoO0oO0oOoO0O0oO())).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9711, new byte[]{-30, 92, -30, 89, -30, 76, -30, 89})).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 154, new byte[]{45, 119, 45, 107, 45, 102, 45, 126, 45, 88, 45, 97, 45, 107, 45, 104, 45, 112}));
        HashMap mapO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO();
        mapO0OoO0oO0oOoO0O0oO.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27501), new byte[]{78, 42, 78, 7, 78, 5, 78, 30, 78, 8, 78, 2, 78, 27, 78, 67, 78, 53, 78, 25, 78, 19, 78, 7}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6324, new byte[]{115, 55, 115, 39, 115, 36, 115, 57, 115, 59, 115, 48, 115, 49, 115, 37, 115, 55, 115, 48, 115, 50, 115, 114, 115, 34, 115, 118, 115, 47, 115, 46, 115, 49, 115, 106, 115, 34, 115, 42, 115, 48, 115, 46, 115, 109, 115, 52, 115, 60, 115, 35, 115, 41, 115, 35, 115, 41, 115, 36, 115, 44, 115, 44, 115, 18}));
        int i2 = 0;
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            if (jSONObject2.optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6976), new byte[]{-126, -7, -126, -6, -126, -14, -126, -4, -126, -5, -126, -54, -126, -26, -126, -31, -126, -12, -126, -31, -126, -32, -126, -26})) != 1) {
                jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27258), new byte[]{-42, 0, 107, 94, 53, -4, -102, -87, 77, 57, 38, -38, 19, 61}), jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23409, new byte[]{-71, -75, -36, -124, -18, 17, -9, 95, 123, -62, -67, -89, 94, -125})));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.O0o0oOoOo0oOoO0o0O);
                JSONObject jSONObject3 = O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{-63, -101, -63, -61, -63, -124, -63, -124, -63, -128, -63, -98, -63, -62, -63, -33, -63, -35, -63, -60, -63, -111, -63, -54, -63, -54, -63, -43}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22218, sb2), mapO0OoO0oO0oOoO0O0oO, Collections.singletonMap(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7989), new byte[]{-118, -67, -118, -71, -118, -81, -118, -69}), oOo0Oo0oO0Oo0O0Oo0(jSONObject))).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27822), new byte[]{-47, -116, -47, -119, -47, -100, -47, -119}));
                O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
                o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24053, new byte[]{-66, -30, 95, 37, 47, -59, 23, -85, 11, -74, -123, -127, 66, -120, 33, 17})));
                return o0oOoOoO0O0O0O0o0O.toString();
            }
            if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1141658126;
                o0o0o0oOoO0oOo0OoO = (iO0o0o0oOoO0oOo0OoO != 195528703 ? iO0o0o0oOoO0oOo0OoO != 1141658126 ? iO0o0o0oOoO0oOo0OoO != 1422180190 ? o0o0o0oOoO0oOo0OoO + 144 : ((o0o0o0oOoO0oOo0OoO + 184) & (-2)) + 26 : o0o0o0oOoO0oOo0OoO + 174 : ((o0o0o0oOoO0oOo0OoO + 208) & (-2)) + 96) & (-2);
            }
            i2++;
            int i3 = o0o0o0oOoO0oOo0OoO;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i3, 50, 7, 1, i3) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                switch ((-2048924783) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                    case -2048924783:
                        i = o0o0o0oOoO0oOo0OoO + 204;
                        break;
                    case -639132006:
                        i = ((o0o0o0oOoO0oOo0OoO + 66) & (-2)) + 166;
                        break;
                    case -61389455:
                        i = ((o0o0o0oOoO0oOo0OoO + 58) & (-2)) + 246;
                        break;
                    case 584117877:
                        i = o0o0o0oOoO0oOo0OoO + 138;
                        break;
                    default:
                        i = o0o0o0oOoO0oOo0OoO + 34;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i & (-2);
            }
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29564, new byte[0]);
    }

    public String searchContent(String str, boolean z) throws JSONException {
        JSONArray jSONArray;
        String strOptString;
        String strOO0o0o0O0O0oOoOo0o;
        JSONObject jSONObject = new JSONObject();
        int i = 8;
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25861, new byte[]{108, 104, 108, 120, 108, 102, 108, 107}), str);
        String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32014), new byte[]{-128, 31, -128, 18, -128, 27, -128, 14});
        int i2 = 2;
        jSONObject.put(strOO0o0o0O0O0oOoOo0o2, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6136), new byte[]{4, 57}));
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30480, new byte[]{78, -70, -89, 4, -45, -43, -23, -68}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19933), new byte[]{-32, -90}));
        int i3 = 18;
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20118, new byte[]{-44, 64, -22, 121, -11, 107, 122, -29, -67, 28, -34, -46, 111, 57, 55, -46, 27, -79}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31419, new byte[]{15, -84, 15, -92}));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JSONArray jSONArray2 = O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-39, -96, -39, -7, -39, -66, -39, -72, -39, -66, -39, -96, -39, -4, -39, -22, -39, -18, -39, -3, -39, -20, -39, -25, -39, -96, -39, -24, -39, -22, -39, -5, -39, -29, -39, -26, -39, -4, -39, -5}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21175), sb), Collections.singletonMap(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24601), new byte[]{-83, 111, -83, 107, -83, 125, -83, 105}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(oOo0Oo0oO0Oo0O0Oo0(jSONObject))), o0OoO0oO0oOoO0O0oO())).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-119), new byte[]{-20, 106, 118, 102, 59, 119, -99, -32})).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19600), new byte[]{51, 83, -103, -2, -52, -69, -26, 4, -13, 91, 121, -4, 60, -65}));
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        while (i5 < jSONArray2.length()) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i5);
            byte[] bArr = new byte[i];
            // fill-array-data instruction
            bArr[0] = -32;
            bArr[1] = -121;
            bArr[2] = -32;
            bArr[3] = -126;
            bArr[4] = -32;
            bArr[5] = -104;
            bArr[6] = -32;
            bArr[7] = -97;
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20948, bArr));
            if (jSONArrayOptJSONArray != null) {
                int i6 = 0;
                while (i6 < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i6);
                    int iOptInt = jSONObject3.optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17665, new byte[]{94, 122, 94, 118, 94, 99, 94, 116, 94, 127, 94, 72, 94, 100, 94, 99, 94, 118, 94, 99, 94, 98, 94, 100}));
                    if (iOptInt == 1 || (iOptInt >= i2 && iOptInt < i)) {
                        byte[] bArr2 = new byte[i3];
                        // fill-array-data instruction
                        bArr2[0] = -94;
                        bArr2[1] = 11;
                        bArr2[2] = -94;
                        bArr2[3] = 13;
                        bArr2[4] = -94;
                        bArr2[5] = 12;
                        bArr2[6] = -94;
                        bArr2[7] = 5;
                        bArr2[8] = -94;
                        bArr2[9] = 56;
                        bArr2[10] = -94;
                        bArr2[11] = 8;
                        bArr2[12] = -94;
                        bArr2[13] = 4;
                        bArr2[14] = -94;
                        bArr2[15] = 9;
                        bArr2[16] = -94;
                        bArr2[17] = 14;
                        String strOptString2 = jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16335, bArr2));
                        byte[] bArr3 = new byte[i3];
                        // fill-array-data instruction
                        bArr3[0] = -33;
                        bArr3[1] = -82;
                        bArr3[2] = -33;
                        bArr3[3] = -72;
                        bArr3[4] = -33;
                        bArr3[5] = -82;
                        bArr3[6] = -33;
                        bArr3[7] = -74;
                        bArr3[8] = -33;
                        bArr3[9] = -112;
                        bArr3[10] = -33;
                        bArr3[11] = -95;
                        bArr3[12] = -33;
                        bArr3[13] = -82;
                        bArr3[14] = -33;
                        bArr3[15] = -94;
                        bArr3[16] = -33;
                        bArr3[17] = -86;
                        String strOptString3 = jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19142, bArr3));
                        byte[] bArr4 = new byte[i];
                        // fill-array-data instruction
                        bArr4[0] = -83;
                        bArr4[1] = -37;
                        bArr4[2] = -42;
                        bArr4[3] = -117;
                        bArr4[4] = 107;
                        bArr4[5] = 13;
                        bArr4[6] = -75;
                        bArr4[7] = -97;
                        String strOOo0oO0oOo0Oo0o0oO = O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(bArr4, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4544), O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOptString2), strOptString3);
                        String strOptString4 = jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20481), new byte[]{50, 4, -103, 94, -52, -16, 102, 45, 51, 85, 25, -52, -116, -89, 70, 5, 35, 95, -111, -4}));
                        String strOptString5 = jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19848, new byte[]{68, -4, 68, -5, 68, -18, 68, -24, 68, -22, 68, -4, 68, -48, 68, -31, 68, -18, 68, -30, 68, -22}));
                        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16200, new byte[i4]);
                        byte[] bArr5 = new byte[i2];
                        // fill-array-data instruction
                        bArr5[0] = 29;
                        bArr5[1] = 31;
                        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13461, bArr5);
                        if (iOptInt > 1) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21653, new byte[]{103, -45, 103, -48, 103, -49, 103, -46, 103, -44, 103, -1, 103, -55, 103, -60})));
                            byte[] bArr6 = new byte[i2];
                            // fill-array-data instruction
                            bArr6[0] = -104;
                            bArr6[1] = 122;
                            sb2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15970, bArr6));
                            sb2.append(jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32471), new byte[]{47, -111, 47, -99})));
                            strO0o0oO0o0O0O0OoOo0 = sb2.toString();
                            int iOptInt2 = jSONObject3.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18850), new byte[]{31, -60, -113, -71, -57, -122, -29, -112, -15, -91, 120, -114, 60, 29, -98, 80, 79, 109, -89, -22}));
                            int iOptInt3 = jSONObject3.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28156), new byte[]{87, -60, -85, -91, 85, -120, -86, -115, 85, 37, 42, -50, 21, 61, 10, -64, 5, 37, 2, -50}));
                            StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOptString4);
                            byte[] bArr7 = new byte[i2];
                            // fill-array-data instruction
                            bArr7[0] = -67;
                            bArr7[1] = 95;
                            O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(bArr7, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19063, sbOO0oO0oOo0oO0oO0Oo, strOptString5);
                            byte[] bArr8 = new byte[i2];
                            // fill-array-data instruction
                            bArr8[0] = 24;
                            bArr8[1] = 10;
                            sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14230, bArr8));
                            sbOO0oO0oOo0oO0oO0Oo.append(iOptInt2);
                            byte[] bArr9 = new byte[i2];
                            // fill-array-data instruction
                            bArr9[0] = 83;
                            bArr9[1] = 105;
                            jSONArray = jSONArray2;
                            strOO0o0o0O0O0oOoOo0o = O0OoO0OoOoOo0oO0oO.o0Oo0o0O0o0o0o0O0o(bArr9, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21617), sbOO0oO0oOo0oO0oO0Oo, iOptInt3);
                            i = 8;
                        } else {
                            long jOptLong = jSONObject3.optLong(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7260), new byte[]{87, -35, 87, -48, 87, -58, 87, -48, 87, -36, 87, -22, 87, -62, 87, -34, 87, -43, 87, -36})) * 1000;
                            com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16502), new byte[0]);
                            String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20666, new byte[0]);
                            if (jOptLong > 0) {
                                try {
                                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30119), new byte[]{-34, -88, -34, -88, -34, -88, -34, -88, -34, -4, -34, -100, -34, -100, -34, -4, -34, -75, -34, -75}));
                                    jSONArray = jSONArray2;
                                    try {
                                        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29547), new byte[]{90, 23, 90, 22, 90, 103, 90, 49, 90, 54}));
                                        strOptString = simpleDateFormat.format(new Date(jOptLong));
                                        strOO0o0O0O0o0o0oOo0o = simpleDateFormat2.format(new Date(jOptLong));
                                    } catch (Exception unused) {
                                        strOptString = jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32162, new byte[]{58, -18, 58, -22, 58, -4, 58, -20}));
                                        StringBuilder sbOO0oO0oOo0oO0oO0Oo2 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOptString4);
                                        sbOO0oO0oOo0oO0oO0Oo2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28891, new byte[]{-33, -122}));
                                        sbOO0oO0oOo0oO0oO0Oo2.append(strOptString);
                                        sbOO0oO0oOo0oO0oO0Oo2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12396), new byte[]{-23, 16}));
                                        sbOO0oO0oOo0oO0oO0Oo2.append(strOO0o0O0O0o0o0oOo0o);
                                        i = 8;
                                        strOO0o0o0O0O0oOoOo0o = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{127, 1, 88, -70, 64, -56, 2, -65}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7701, sbOO0oO0oOo0oO0oO0Oo2);
                                        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
                                        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(strO0o0oO0o0O0O0OoOo0);
                                        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(strOOo0oO0oOo0Oo0o0oO);
                                        oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(strOO0o0o0O0O0oOoOo0o);
                                        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31017, new byte[0]));
                                        oo0o0o0o0oooo0o0oo.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
                                        arrayList.add(oo0o0o0o0oooo0o0oo);
                                        i6++;
                                        jSONArray2 = jSONArray;
                                        i3 = 18;
                                        i2 = 2;
                                        i4 = 0;
                                    }
                                } catch (Exception unused2) {
                                    jSONArray = jSONArray2;
                                }
                            } else {
                                jSONArray = jSONArray2;
                                strOptString = jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19804, new byte[]{-10, 113, -10, 117, -10, 99, -10, 115}));
                            }
                            StringBuilder sbOO0oO0oOo0oO0oO0Oo22 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOptString4);
                            sbOO0oO0oOo0oO0oO0Oo22.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28891, new byte[]{-33, -122}));
                            sbOO0oO0oOo0oO0oO0Oo22.append(strOptString);
                            sbOO0oO0oOo0oO0oO0Oo22.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12396), new byte[]{-23, 16}));
                            sbOO0oO0oOo0oO0oO0Oo22.append(strOO0o0O0O0o0o0oOo0o);
                            i = 8;
                            strOO0o0o0O0O0oOoOo0o = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{127, 1, 88, -70, 64, -56, 2, -65}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7701, sbOO0oO0oOo0oO0oO0Oo22);
                        }
                        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo2 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
                        oo0o0o0o0oooo0o0oo2.OoO0oOoO0O0Oo0oO0o(strO0o0oO0o0O0O0OoOo0);
                        oo0o0o0o0oooo0o0oo2.oO0o0o0O0O0oOoOo0o(strOOo0oO0oOo0Oo0o0oO);
                        oo0o0o0o0oooo0o0oo2.oO0oO0oOo0oO0oO0Oo(strOO0o0o0O0O0oOoOo0o);
                        oo0o0o0o0oooo0o0oo2.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31017, new byte[0]));
                        oo0o0o0o0oooo0o0oo2.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
                        arrayList.add(oo0o0o0o0oooo0o0oo2);
                    } else {
                        jSONArray = jSONArray2;
                    }
                    i6++;
                    jSONArray2 = jSONArray;
                    i3 = 18;
                    i2 = 2;
                    i4 = 0;
                }
            }
            i5++;
            jSONArray2 = jSONArray2;
            i3 = 18;
            i2 = 2;
            i4 = 0;
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }
}
