package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class DMxifan extends Spider {
    public static int o0o0o0oOoO0oOo0OoO = 301696080;
    public String O0OoO0OoOoOo0oO0oO;
    public volatile String O0o0oOoOo0oOoO0o0O;
    public long O0oOoOoO0O0O0O0o0O;

    public DMxifan() {
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10401, new byte[]{105, 75, 105, 86, 105, 85, 105, 80, 105, 84, 105, 28, 105, 10, 105, 11, 105, 74, 105, 90, 105, 64, 105, 6, 105, 87, 105, 71, 105, 75, 105, 77, 105, 93, 105, 83, 105, 82, 105, 87, 105, 25, 105, 85, 105, 90, 105, 89});
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17739, new byte[]{-54, 37, -54, 59, -54, 57, -54, 48, -54, 2, -54, 52, -54, 57}));
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17358), new byte[]{36, -8, 36, -10, 36, -1, 36, -24, 36, -14, 36, -11, 36, -5, 36, -77, 36, -89, 36, -96, 36, -95, 36, -94, 36, -91, 36, -90, 36, -89, 36, -93, 36, -92, 36, -22, 36, -18, 36, -2, 36, -20, 36, -95, 36, -24, 36, -26, 36, -84, 36, -76, 36, -75, 36, -80, 36, -76, 36, -76, 36, -73, 36, -78, 36, -116, 36, -117, 36, -125, 36, -115, 36, -112, 36, -115});
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15672), new byte[]{-82, -83, -82, -88, -82, -88, -82, -81, -82, -88, -82, -88, -82, -95, -82, -83, -82, -95, -82, -93, -82, -89, -82, -9, -82, -93, -82, -92, -82, -89, -82, -11, -82, -20, -82, -74, -82, -76, -82, -66, -82, -21, -82, -77, -82, -70, -82, -24, -82, -30, -82, -30, -82, -67, -82, -78, -82, -69, -82, -69, -82, -26, -82, -79, -82, -38, -82, -118, -82, -38, -82, -117, -82, -119, -82, -118, -82, -35, -82, -35, -82, -41, -82, -122, -82, -126, -82, -44, -82, -128, -82, -127, -82, -119, -82, -41, -82, -54, -82, -99, -82, -99, -82, -49, -82, -97, -82, -99, -82, -97, -82, -112, -82, -110, -82, -108, -82, -57, -82, -108, -82, -111, -82, -112, -82, -108, -82, -106});
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31228, new byte[]{-104, -21, -104, -11, -104, -9, -104, -2, -104, -68, -104, -16, -104, -1, -104, -6, -104, -10, -104, -3, -104, -25, -104, -66, -104, -32, -104, -10, -104, -32, -104, -32, -104, -6, -104, -4, -104, -3, -104, -68, -104, -27, -104, -94});
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23909), new byte[]{104, 110, 104, 99, 104, 98, 104, 32, 104, 126, 104, 125, 104, 110, 104, 120, 104, 117, 104, 42, 104, 98, 104, 101, 104, 114, 104, 104, 104, 108, 104, 114, 104, 51, 104, 100, 104, 121, 104, 122, 104, 116});
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20155), new byte[]{7, 16, 3, -93, -127, -5, 64, -44, 32, 66, -112, 11, -56, 44, 100, 59});
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11802, new byte[]{3, -72, 3, -65, 3, -82, 3, -69});
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24196, new byte[]{79, -108, 79, -64, 79, -63, 79, -107, 79, -64, 79, -105, 79, -105, 79, -64, 79, -58, 79, -63, 79, -60, 79, -106, 79, -106, 79, -106, 79, -63, 79, -57, 79, -110, 79, -110, 79, -106, 79, -106, 79, -64, 79, -99, 79, -108, 79, -100, 79, -63, 79, -100, 79, -105, 79, -109, 79, -109, 79, -108, 79, -110, 79, -108, 79, -105, 79, -60, 79, -106, 79, -100, 79, -111, 79, -61, 79, -107, 79, -100, 79, -107, 79, -58, 79, -99, 79, -112, 79, -106, 79, -112, 79, -111, 79, -63, 79, -64, 79, -58, 79, -100, 79, -60, 79, -107, 79, -58, 79, -112, 79, -110, 79, -106, 79, -106, 79, -60, 79, -112, 79, -109, 79, -64, 79, -105, 79, -108});
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList O0OoO0OoOoOo0oO0oO(org.json.JSONArray r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.DMxifan.O0OoO0OoOoOo0oO0oO(org.json.JSONArray):java.util.ArrayList");
    }

    public static String O0o0oOoOo0oOoO0o0O(String str) {
        try {
            ArrayList arrayListO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o(str, String.class);
            if (arrayListO0O0o0OoOo0oO0oO0o != null) {
                String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29530, new byte[]{-34, 0, -34, 15, -34, 0});
                StringBuilder sb = new StringBuilder();
                Iterator it = arrayListO0O0o0OoOo0oO0oO0o.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    while (true) {
                        sb.append((CharSequence) next);
                        if (!it.hasNext()) {
                            break;
                        }
                        sb.append((CharSequence) strOO0o0o0O0O0oOoOo0o);
                        next = it.next();
                    }
                }
                return sb.toString();
            }
        } catch (Exception unused) {
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19494, new byte[0]);
    }

    public static LinkedHashMap o0OoO0oO0oOoO0O0oO() {
        int i;
        int i2;
        int i3;
        int i4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23125, new byte[]{-99, 4, 78, -41, -89, 37, -45, -64, 105, -69, -76, -104, 90, 28, -83, 64, 86, -4, -85, 58, 85, -50, -86, -68, -43, 7});
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12292, new byte[]{59, -11, 59, -45, 59, -44, 59, -58, 59, -42, 59, -64, 59, -111, 59, -61, 59, -35, 59, -31, 59, -51, 59, -55, 59, -39, 59, -42, 59, -48, 59, -53, 59, -49, 59, -57, 59, -57, 59, -56, 59, -58, 59, -3, 59, -18, 59, -30, 59, -26, 59, -8, 59, -20, 59, -5, 59, -22, 59, -23, 59, -32, 59, -16, 59, -95, 59, -6, 59, -59, 59, -52, 59, -31, 59, -35, 59, -88, 59, -88, 59, -64, 59, -28, 59, -81, 59, -88, 59, -60, 59, -46, 59, -6, 59, -21, 59, -22, 59, -25, 59, -23, 59, -17, 59, -62});
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1348524714;
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != -1352123011 ? iO0o0oOoOo0oOoO0o0O != -1303335190 ? iO0o0oOoOo0oOoO0o0O != 1348524714 ? o0o0o0oOoO0oOo0OoO + 148 : o0o0o0oOoO0oOo0OoO + 246 : o0o0o0oOoO0oOo0OoO + 90 : ((o0o0o0oOoO0oOo0OoO + 128) & (-2)) + 66) & (-2);
        linkedHashMap.put(strOO0o0O0O0o0o0oOo0o, strO0o0oO0o0O0O0OoOo0);
        switch ((-361735603) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -903176611:
                i = ((o0o0o0oOoO0oOo0OoO + 136) & (-2)) + 188;
                break;
            case -361735603:
                i = o0o0o0oOoO0oOo0OoO + 196;
                break;
            case 369658196:
                i = ((o0o0o0oOoO0oOo0OoO + 178) & (-2)) + 250;
                break;
            case 1423403000:
                i = ((o0o0o0oOoO0oOo0OoO + 80) & (-2)) + 132;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 158;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10928), new byte[]{-96, 41, -48, 84, 104, 123, 52, 98, 26, 97, -115, 123});
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 430805704;
        o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo != -1104969179 ? iO0O0oO0O0oO0O0o0Oo != 430805704 ? iO0O0oO0O0oO0O0o0Oo != 1247953317 ? o0o0o0oOoO0oOo0OoO + 134 : ((o0o0o0oOoO0oOo0OoO + 120) & (-2)) + 58 : o0o0o0oOoO0oOo0OoO + 46 : ((o0o0o0oOoO0oOo0OoO + 60) & (-2)) + 90) & (-2);
        byte[] bArr = {67, 112, -95, -29, -48, -97, 104, 16, -76, 69, -38, 122, -19, 96, 118, -17, -69, 48, -35, -55, 110, -79, 55, 10, 27, -40, 13, -65, -122, -78, 67, 57, 33, -7, -112, -108, -56, 56, -28, 118, -14, 76, 121, 76, -68, -59, -34, 10, -17, 121, 119, -90, 59, -92, -99, -76, 78, -86, -89, 11, -45, -13, -23, -25, 116, -41, 58, 40, -99, 65, -50, -81, -25, 122, 115, -8, -71, -101, -36, -118, -18, 7, 119, 87, 59, -4, -99, -94, 78, -116, -89, 50};
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18686);
        switch (2092904160 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -381222082:
                i2 = o0o0o0oOoO0oOo0OoO + 62;
                break;
            case 721648782:
                i2 = o0o0o0oOoO0oOo0OoO + 14;
                break;
            case 1736273545:
                i2 = o0o0o0oOoO0oOo0OoO + 156;
                break;
            case 2092904160:
                i2 = o0o0o0oOoO0oOo0OoO + 100;
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 26;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i2 & (-2);
        String strOO0o0O0O0o0o0oOo0o3 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0Oo0o0O0o0o0o0O0o, bArr);
        switch ((-308901459) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -2111924301:
                i3 = o0o0o0oOoO0oOo0OoO + 250;
                break;
            case -1337364994:
                i3 = o0o0o0oOoO0oOo0OoO + 144;
                break;
            case -842296608:
                i3 = o0o0o0oOoO0oOo0OoO + 104;
                break;
            case -308901459:
                i3 = o0o0o0oOoO0oOo0OoO + 170;
                break;
            default:
                i3 = o0o0o0oOoO0oOo0OoO + 212;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i3 & (-2);
        linkedHashMap.put(strOO0o0O0O0o0o0oOo0o2, strOO0o0O0O0o0o0oOo0o3);
        byte[] bArr2 = {43, 56, 21, -59, 10, -66, 5, 31, 2, -101, 1, 26, 0, -54, 0, 51, -128, 69, -64, 97};
        int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-178);
        int iO0o0oOoOo0oOoO0o0O3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1224032015;
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O3 != -877764126 ? iO0o0oOoOo0oOoO0o0O3 != 966321651 ? iO0o0oOoOo0oOoO0o0O3 != 1224032015 ? o0o0o0oOoO0oOo0OoO + 120 : o0o0o0oOoO0oOo0OoO + 158 : o0o0o0oOoO0oOo0OoO + 96 : ((o0o0o0oOoO0oOo0OoO + 226) & (-2)) + 242) & (-2);
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0oOoOo0oOoO0o0O2, bArr2), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27029), new byte[]{-68, -20, -68, -13, -68, -14, -68, -6, -68, -67, -68, -1, -68, -9, -68, -21, -68, -24, -68, -67, -68, -1, -68, -17, -68, -24}));
        byte[] bArr3 = {-13, -58, -13, -21, -13, -23, -13, -14, -13, -28, -13, -18, -13, -9, -13, -81, -13, -39, -13, -11, -13, -1, -13, -21};
        int iO0o0oOoOo0oOoO0o0O4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18139;
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1054228407;
        o0o0o0oOoO0oOo0OoO = (iOOoO0O0O0o0oOoOoO0 != -745179239 ? iOOoO0O0O0o0oOoOoO0 != 1054228407 ? iOOoO0O0O0o0oOoOoO0 != 1503988336 ? o0o0o0oOoO0oOo0OoO + 90 : ((o0o0o0oOoO0oOo0OoO + 160) & (-2)) + 134 : o0o0o0oOoO0oOo0OoO + 120 : o0o0o0oOoO0oOo0OoO + 240) & (-2);
        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0o0oOoOo0oOoO0o0O4, bArr3);
        switch ((-938581111) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -2077512753:
                i4 = o0o0o0oOoO0oOo0OoO + 250;
                break;
            case -1853934382:
                i4 = o0o0o0oOoO0oOo0OoO + 60;
                break;
            case -938581111:
            case 176434693:
                i4 = o0o0o0oOoO0oOo0OoO + 224;
                break;
            default:
                i4 = o0o0o0oOoO0oOo0OoO + 68;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i4 & (-2);
        linkedHashMap.put(strO0o0oO0o0O0O0OoOo02, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29640, new byte[]{-32, -99, -32, -115, -32, -114, -32, -109, -32, -111, -32, -102, -32, -101, -32, -113, -32, -99, -32, -102, -32, -104, -32, -40, -32, -102, -32, -126, -32, -99, -32, -99}));
        return linkedHashMap;
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6029), new byte[]{-24, 79, -24, 94, -24, 88, -24, 90, -24, 96, -24, 81, -24, 74, -24, 82, -24, 93, -24, 90, -24, 77}), Integer.parseInt(str2));
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25791, new byte[]{-24, 104, 116, 110, 58, 111, -99, 117, -50, -27, 103, 50, 51, -1, -103, -74, 76, -121, 38, 6, 19, 87, 9, -4, -124, -70}), str);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(new JSONArray(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18328), new byte[]{-114, -20, -114, -16, -114, -16, -114, -12, -114, -9, -114, -66, -114, -85, -114, -85, -114, -27, -114, -12, -114, -19, -114, -86, -114, -4, -114, -19, -114, -30, -114, -27, -114, -22, -114, -27, -114, -25, -114, -29, -114, -86, -114, -25, -114, -21, -114, -23, -114, -85, -114, -10, -114, -31, -114, -9, -114, -16, -114, -85, -114, -14, -114, -75, -114, -85, -114, -10, -114, -12, -114, -25, -114, -85, -114, -9, -114, -31, -114, -27, -114, -10, -114, -25, -114, -20, -114, -37, -114, -27, -114, -22, -114, -19, -114, -23, -114, -31, -114, -9}), jSONObject.toString(), o0OoO0oO0oOoO0O0oO()).o0OoO0oO0oOoO0O0oO())));
    }

    public String detailContent(List<String> list) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18723), new byte[]{28, -99, 14, 41, 7, 82, -125, -7});
        int i2 = 0;
        JSONObject jSONObjectPut = jSONObject.put(strOO0o0O0O0o0o0oOo0o, Integer.parseInt(list.get(0)));
        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15823), new byte[]{74, -121, 37, 3, -110, -49, -55, 45, -28, -35, -14, 109, 121, 4, -68, -70, 94, 43, -81, 85, -41, -5, 107, -25, 53, -100, 26, -101, -115, 31, -58, -35, -29, 48, 113, -50, 56, -76, 28, 12, -114, 27, -57, 121, -29, -30, -15, -85, -8, -52, 124, 3, 62, 93, 31, 111, 15, -6, 7, -24, 3, -107, 1, -64, 0, -41, 0, 14, -128, 78, -64, 124, -32, 32, -16, 96, 120, 102, -68, 117, -34, 95, 111, 97, 55, -18, 27, -87, 13, -115, -122, -107, -61, 39, 97, -40, -80, -69, 88, 27, 44, 86, -106, 114, 75, 97}), jSONObjectPut.toString(), o0OoO0oO0oOoO0O0oO()).o0OoO0oO0oOoO0O0oO());
        JSONObject jSONObject3 = jSONObject2.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26740, new byte[]{-125, 22, -125, 24, -125, 28, -125, 25, -125, 22}));
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17347), new byte[]{58, -1, 58, -13})));
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23098), new byte[]{-43, 42, -43, 54, -43, 40, -43, 49, -43, 63})));
        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1685, new byte[]{47, 40, 47, 37, 47, 63, 47, 45, 47, 61, 47, 17, 47, 56, 47, 62, 47, 47})));
        oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31957, new byte[]{-49, -62, -49, -43, -49, -35, -49, -47, -49, -62, -49, -37, -49, -61})));
        oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(O0o0oOoOo0oOoO0o0O(jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10934, new byte[]{69, 81, 69, 82, 69, 70, 69, 92, 69, 70, 69, 70}))));
        oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23583, new byte[]{84, 2, 42, 90, 21, 107, 10, -23, 5, 37, -126, -41, 65, 62, -96, -38})));
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7348, new byte[]{95, 23, 47, -36, -105, -81, 75, -115, -91, -123, -46, -110, -23, 13, 116, -54, -70, 54, -35, 64, 110, -7})));
        oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30008, new byte[]{28, 60, 28, 43, 28, 34, 28, 43, 28, 47, 28, 61, 28, 43, 28, 17, 28, 55, 28, 43, 28, 47, 28, 60})));
        oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14517, new byte[]{76, 37, 38, 78, -109, 114, 73, -29, -92, -86, 82, 12})));
        oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(O0o0oOoOo0oOoO0o0O(jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9467), new byte[]{55, 66, 55, 74, 55, 91, 55, 78, 55, 112, 55, 91, 55, 78, 55, 72, 55, 92}))));
        JSONArray jSONArray = jSONObject2.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32156), new byte[]{63, -10, 31, -83, 15, -108, 7, -126, -125, -101, 65, -103, -96, -115})).getJSONObject(0).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24579, new byte[]{86, 49, -85, 90, 85, -4, 42, -71, -107, 10, -54, -42, -27, 60, 114, -33}));
        ArrayList arrayList = new ArrayList();
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(i2);
            StringBuilder sb = new StringBuilder();
            sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14504), new byte[]{-69, 21}));
            i2++;
            sb.append(i2);
            sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25530), new byte[]{34, -101}));
            sb.append(jSONObject4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25406), new byte[]{-28, 92, -28, 64, -28, 94, -28, 71, -28, 73})));
            sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3602, new byte[]{-16, 22}));
            sb.append(jSONObject4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12261, new byte[]{-26, 0, -26, 12})));
            arrayList.add(sb.toString());
            if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                switch ((-226763636) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                    case -1768437307:
                        i = o0o0o0oOoO0oOo0OoO + 74;
                        break;
                    case -1609324812:
                        i = ((o0o0o0oOoO0oOo0OoO + 86) & (-2)) + 16;
                        break;
                    case -226763636:
                        i = o0o0o0oOoO0oOo0OoO + 8;
                        break;
                    case 1264739143:
                        i = o0o0o0oOoO0oOo0OoO + 164;
                        break;
                    case 1859421375:
                    default:
                        i = o0o0o0oOoO0oOo0OoO + 210;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i & (-2);
            }
        }
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1210), new byte[]{-64, 97, 28, 21, -61, 42, -33, -121}));
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30686), new byte[]{42, -115});
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it.next());
                if (it.hasNext()) {
                    sb2.append((CharSequence) strOO0o0o0O0O0oOoOo0o);
                }
            }
        }
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(sb2.toString());
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17769), new byte[]{104, 69, 104, 70}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28060), new byte[]{-73, -63, 91, -100, -1, 77, -71, -39}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8198), new byte[]{-41, -5, -41, -8, -41, -30, -41, -4, -41, -9}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3193), new byte[]{73, -101, 76, -58}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2103, new byte[]{101, -101, 101, -125, 101, -105}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21971, new byte[]{-100, -58, 78, 5, -89, 116}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6548), new byte[]{5, -110, -126, -105, -63, 27}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13648, new byte[]{-106, -66, -106, -83, -106, -87}), null));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public void init(Context context, String str) {
        int i;
        int i2;
        int i3;
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-781993628);
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != -1497630950 ? iO0o0oOoOo0oOoO0o0O != -781993628 ? o0o0o0oOoO0oOo0OoO + 128 : o0o0o0oOoO0oOo0OoO + 158 : ((o0o0o0oOoO0oOo0OoO + 64) & (-2)) + 216) & (-2);
        super.init(context, str);
        if (TextUtils.isEmpty(this.O0OoO0OoOoOo0oO0oO)) {
            switch ((-1476813709) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                case -1476813709:
                    i = o0o0o0oOoO0oOo0OoO + 14;
                    break;
                case -993998681:
                    i = ((o0o0o0oOoO0oOo0OoO + 6) & (-2)) + 46;
                    break;
                case 964647375:
                    i2 = o0o0o0oOoO0oOo0OoO + 78;
                    i = (i2 & (-2)) + 250;
                    break;
                case 1163590961:
                    i = o0o0o0oOoO0oOo0OoO + 154;
                    break;
                case 1226512147:
                    i2 = o0o0o0oOoO0oOo0OoO + 58;
                    i = (i2 & (-2)) + 250;
                    break;
                default:
                    i = o0o0o0oOoO0oOo0OoO + 28;
                    break;
            }
            o0o0o0oOoO0oOo0OoO = i & (-2);
            UUID uuidRandomUUID = UUID.randomUUID();
            switch (17808708 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                case -2126890366:
                    i3 = ((o0o0o0oOoO0oOo0OoO + 44) & (-2)) + 70;
                    break;
                case -138233533:
                    i3 = o0o0o0oOoO0oOo0OoO + 148;
                    break;
                case 17808708:
                    i3 = o0o0o0oOoO0oOo0OoO + 98;
                    break;
                case 1184226956:
                    i3 = o0o0o0oOoO0oOo0OoO + 54;
                    break;
                case 1240141786:
                    i3 = o0o0o0oOoO0oOo0OoO + 114;
                    break;
                default:
                    i3 = o0o0o0oOoO0oOo0OoO + 208;
                    break;
            }
            o0o0o0oOoO0oOo0OoO = i3 & (-2);
            this.O0OoO0OoOoOo0oO0oO = uuidRandomUUID.toString();
            int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1511198452;
            o0o0o0oOoO0oOo0OoO = (iOOoO0O0O0o0oOoOoO0 != -1089146701 ? iOOoO0O0O0o0oOoOoO0 != -25668355 ? iOOoO0O0O0o0oOoOoO0 != 1511198452 ? o0o0o0oOoO0oOo0OoO + 224 : o0o0o0oOoO0oOo0OoO + 10 : ((o0o0o0oOoO0oOo0OoO + 6) & (-2)) + 72 : o0o0o0oOoO0oOo0OoO + 106) & (-2);
            byte[] bArr = {-92, 116, 82, 96, -87, 103, -44, -20, -22, 31, 117, 73, -70, -12};
            int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30851);
            int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-66229585);
            o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O2 != -1756940681 ? iO0o0oOoOo0oOoO0o0O2 != -66229585 ? o0o0o0oOoO0oOo0OoO + 204 : o0o0o0oOoO0oOo0OoO + 226 : ((o0o0o0oOoO0oOo0OoO + 18) & (-2)) + 12) & (-2);
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0Oo0o0O0o0o0o0O0o, bArr), this.O0OoO0OoOoOo0oO0oO);
        }
        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(18, this));
    }

    public final void oOo0Oo0oO0Oo0O0Oo0() {
        try {
            if (TextUtils.isEmpty(this.O0o0oOoOo0oOoO0o0O)) {
                LinkedHashMap linkedHashMapO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO();
                linkedHashMapO0OoO0oO0oOoO0O0oO.remove(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10851, new byte[]{-17, -91, -17, -112, -17, -110, -17, -113, -17, -113, -17, -109, -17, -117, -17, -103, -17, -115, -17, -103, -17, -121, -17, -128, -17, -122}));
                JSONObject jSONObjectPut = new JSONObject().put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26406), new byte[]{-48, 81, -48, 87, -48, 73, -48, 79, -48, 93, -48, 81, -48, 82, -48, 94, -48, 68, -48, 88, -48, 93, -48, 93, -48, 107, -48, 92, -48, 82}), this.O0OoO0OoOoOo0oO0oO).put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6999, new byte[]{-74, -39, -74, -42, -74, -55, -74, -18, -74, -33, -74, -45}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9022), new byte[]{54, -23, -101, 42, -51, -58, -26, -93, -13, 7, 121, -35, 60, -66, -98, 64, 79, 0, 39, -85, 19, -1, -119, -42, 68, -61, 34, 75, -111, 12, -56, -85, 100, 98, -78, 69, -39, 118, -20, -3, 118, 37, -69, 15, -35, -10, -18, -96, -9, 73, 123, -122, -67, -17, 94, -34, -81, 71, 87, -117, -85, -19, -43, -38, -22, -62, -11, 72, -6, -123, 125, 105, 62, -126, 31, 102})).put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12395), new byte[]{3, -32, 3, -13, 3, -28, 3, -27, 3, -1, 3, -7, 3, -8, 3, -55, 3, -11, 3, -7, 3, -14, 3, -13}), Integer.parseInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14112), new byte[]{-98, -69, -49, 118, -25, -111, 115, -31, -71, -40, 92, -58, 46, 74, 23, 8}))).put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21937), new byte[]{-128, -37, 64, 52, 32, 79, -112, 121, 72, 101, 36, 96, 18, 110}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15534, new byte[]{-43, 60, 106, -54, 53, 35, 26, -54})).put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32390, new byte[]{92, 123, -82, 96, -41, 105, 107, -34, -75, -87, 90, -114, -83, 4}), 30);
                JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11069, new byte[]{82, -48, 82, -51, 82, -50, 82, -53, 82, -49, 82, -121, 82, -111, 82, -112, 82, -47, 82, -63, 82, -37, 82, -99, 82, -52, 82, -36, 82, -48, 82, -42, 82, -58, 82, -56, 82, -55, 82, -52, 82, -126, 82, -50, 82, -63, 82, -62, 82, -113, 82, -57, 82, -41, 82, -51, 82, -57, 82, -47, 82, -49, 82, -56, 82, -10, 82, -22, 82, -75, 82, -19, 82, -83, 82, -78, 82, -3, 82, -13, 82, -7, 82, -12, 82, -4, 82, -25, 82, -71, 82, -31, 82, -28, 82, -30, 82, -5, 82, -3}), new JSONObject(jSONObjectPut.toString()).put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20566), new byte[]{103, 46, -77, -60, -39, -89, -20, -128, -10, 27, 123, 84}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9947), new byte[]{111, 39, 111, 45, 111, 39, 111, 43, 111, 44, 111, 36, 111, 44, 111, 36, 111, 41})).toString(), linkedHashMapO0OoO0oO0oOoO0O0oO).o0OoO0oO0oOoO0O0oO());
                String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24418, new byte[]{-88, -72, 84, 5, 42, 87, 21, 119, 10, -31, -123, 35, -62, -51, 97, 54, -80, -51}));
                if (!jSONObject.optBoolean(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27588), new byte[]{108, -48, 54, 52})) || TextUtils.isEmpty(strOptString)) {
                    throw new IllegalStateException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29845, new byte[]{74, 104, 37, 105, 18, -21, 9, 36, -124, -50, -62, 36, 97, 5, 48, -32, -104, 56, -52, 80, -26, 97, 115, 125, 57, -92, -100, -95, 78, 9, 39, 81, -109, -12, -55, -96, 100, -125, 50, 29, 25, 94, -116, -7, 70, 110, 35, 65, -111, -14, -56, -96, 100, 8, 50, 87, -103, 125, 76, -74, 38, 102}) + jSONObject);
                }
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder(73);
                sb2.append("ꆌꇋꆆꆉꆙꆕꆊꆟꇇꆉꆟꆉꆉꆓꆕꆔꆆꆑꆟꆃꆥꆓꆞꇇꆛꆔꆞꆈꆕꆓꆞꇗꇌꇊꇈꇊꇊꇈꇊꇏꇗꆘꆟꆎꆛꇗꆝꆒꇗꇎꇌꇈꇋꇊꇊꇎꇏꇉꇂꇍꇗꇋꆆꆙꆒꆛꆖꆖꆟꆔꆝꆟꇇ");
                sb.append(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10591, sb2.toString()));
                sb.append(strOptString);
                sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7309), new byte[]{-29, 85, -29, 64, -29, 71, -29, 90, -29, 93, -29, 72, -29, 69, -29, 69, -29, 72, -29, 93, -29, 64, -29, 70, -29, 71, -29, 20}));
                String str = this.O0OoO0OoOoOo0oO0oO;
                Locale locale = Locale.ROOT;
                sb.append(str.toLowerCase(locale));
                sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2308), new byte[]{-24, -15, -24, -3, -24, -20, -24, -18, -24, -26, -24, -20, -24, -22, -24, -24, -24, -80}));
                sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32684, new byte[]{36, -29, 36, -18, 36, -17, 36, -83, 36, -13, 36, -16, 36, -29, 36, -11, 36, -8, 36, -89, 36, -17, 36, -24, 36, -1, 36, -27, 36, -31, 36, -1, 36, -66, 36, -23, 36, -12, 36, -9, 36, -7}));
                sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2403, new byte[]{-42, -111, -42, -101, -42, -120, -42, -97, -42, -98, -42, -124, -42, -126, -42, -125, -42, -78, -42, -114, -42, -126, -42, -119, -42, -120, -42, -48}));
                sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23658), new byte[]{115, 52, 115, 51, 115, 50, 115, 49, 115, 54, 115, 53, 115, 52, 115, 48}));
                sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8929, new byte[]{-7, 68, -7, 91, -7, 80, -7, 89, -7, 86, -7, 86, -7, 93, -7, 84, -7, 5}));
                sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29510, new byte[]{-4, 17, -4, 23, -4, 5, -4, 17}));
                sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6060), new byte[]{-68, 43, -68, 53, -68, 48, -68, 38, -68, 39, -68, 13, -68, 34, -68, 56, -68, 62, -68, 108, -68, 104, -68, 106, -68, 102}));
                sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19223), new byte[]{-128, 45, -128, 121, -128, 120, -128, 44, -128, 121, -128, 46, -128, 46, -128, 121, -128, 127, -128, 120, -128, 125, -128, 47, -128, 47, -128, 47, -128, 120, -128, 126, -128, 43, -128, 43, -128, 47, -128, 47, -128, 121, -128, 36, -128, 45, -128, 37, -128, 120, -128, 37, -128, 46, -128, 42, -128, 42, -128, 45, -128, 43, -128, 45, -128, 46, -128, 125, -128, 47, -128, 37, -128, 40, -128, 122, -128, 44, -128, 37, -128, 44, -128, 127, -128, 36, -128, 41, -128, 47, -128, 41, -128, 40, -128, 120, -128, 121, -128, 127, -128, 37, -128, 125, -128, 44, -128, 127, -128, 41, -128, 43, -128, 47, -128, 47, -128, 125, -128, 41, -128, 42, -128, 121, -128, 46, -128, 45}).toLowerCase(locale));
                sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3434), new byte[]{56, -109, 56, -101, 56, -122, 56, -126, 56, -118, 56, -100, 56, -101, 56, -114, 56, -126, 56, -97, 56, -46}));
                sb.append(jCurrentTimeMillis);
                String string = sb.toString();
                byte[] bArrOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0oO0oOo0oO0oO0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13037, new byte[]{17, 66, 8, -113, 4, 104, 2, 28, -127, 37, 64, -72, 32, 124, 16, 22, -120, 38, -60, 60, -30, 55, -15, 96, 120, -80, -68, 119, 94, 23, -81, 116, 87, -22, -85, -3, -43, -38, -22, -62, 117, 25, 58, -124, -99, 108, 78, -50, 39, 51, 19, -50, -119, -20, 68, -35, 34, 76, -111, 2, 72, -5, -92, 126, 82, 67, -87, 38, -44, -17, 106, 114, -75, 17, -38, -96, -19, 45, -10, -64, 123, 51, 61, -104, -98, -30, -49, 11, 103, -121, -77, -24, -39, -44, 108, -112, 54, 31, -101, 15, 77, -81, 38, -83, -109, 82, -55, -123, 100, -18, 50, 85, -103, 2, 76, -88, 38, 46, -109, 23, 73, -96, -92, -6, 82, 80, 41, 5}));
                String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24588), new byte[]{-95, 40, 80, -50, 40, 48, -108, 71, 74, 58, 37, 105, -110, -23, 73, 43, 36, -60, 18, 62, 9, 92, 4, -71, -126, 57, -63, 64, -32, -31, 112, 58, 56, 77, 28, 125, 14, 103, 7, 43, -125, -12, 65, -16});
                Charset charset = StandardCharsets.UTF_8;
                JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13112, new byte[]{64, -27, 64, -8, 64, -5, 64, -2, 64, -6, 64, -78, 64, -92, 64, -91, 64, -28, 64, -12, 64, -18, 64, -88, 64, -7, 64, -23, 64, -27, 64, -29, 64, -13, 64, -3, 64, -4, 64, -7, 64, -73, 64, -5, 64, -12, 64, -9, 64, -70, 64, -14, 64, -30, 64, -8, 64, -14, 64, -28, 64, -6, 64, -3, 64, -61, 64, -33, 64, -128, 64, -40, 64, -104, 64, -121, 64, -56, 64, -58, 64, -52, 64, -63, 64, -55, 64, -46, 64, -116, 64, -44, 64, -47, 64, -41, 64, -50, 64, -56}), new JSONObject(jSONObjectPut.toString()).put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28151, new byte[]{-102, -47, -102, -45, -102, -60, -102, -39, -102, -33, -102, -34}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23890, new byte[]{-6, 94, -6, 66, -6, 90, -6, 80, -6, 94, -6, 80, -6, 90, -6, 89})).put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26572, new byte[]{-26, -4, -26, -9, -26, -2, -26, -13, -26, -13, -26, -6, -26, -15, -26, -8, -26, -6}), strOptString).put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26568, new byte[]{-98, -43, 79, 62, 39, -33, 19, -94, -119, -126, -60, -109, -30, 19, 113, 94, 56, -1, 28, 59, -114, 66, -57, 76, -29, -6, 113, -84, -72, -125, -36, 67, 110, 13, 55, 42}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26239), new byte[]{87, 93, -85, -45, 85, -65, 42, -35, 21, 19, 10, -119, -123, 111, -62, -53, -31, 52, 112, -49, -72, 52, 92, 25, 46, 38, 23, 57, -117, -31, 69, -96, 34, -42, 17, 71, -120, -117, 68, 111, 34, 75, -111, 47, 72, -70, 36, 124, 18, 70, -119, 40, -60, -70, -30, 114, -15, 20, -8, -96, -4, 127, -2, 21, 127, 32, 63, -24, 31, -9, -113, -37, -57, -59, 99, -98, 49, -52, -104, -57, -52, 79, 102, 92, 51, 39, -103, -70, -52, -12, 102, 86, 51, 5, 25, -4, -116, -87, 70, 5, 35, 10, 17, -8, 8, -4, 4, 5, 2, 6, 1, 46, 0, -65, 0, 117, -128, 66, 64, 36, -96, 62, -48, 97, -24, 48, 116, 48})).put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23382), new byte[]{12, 64, 12, 67, 12, 93, 12, 92, 12, 82}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.hmacSha256(string.getBytes(charset), MyCrypto.hmacSha256(strOO0o0O0O0o0o0oOo0o.getBytes(charset), bArrOO0oO0oOo0oO0oO0Oo))).toLowerCase(locale)).put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22664, new byte[]{81, -47, 81, -52, 81, -56, 81, -64, 81, -42, 81, -47, 81, -60, 81, -56, 81, -43}), jCurrentTimeMillis).toString(), linkedHashMapO0OoO0oO0oOoO0O0oO).o0OoO0oO0oOoO0O0oO());
                String strOptString2 = jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1917, new byte[]{-28, -100, -28, -118, -28, -100, -28, -100, -28, -122, -28, -128, -28, -127, -28, -80, -28, -101, -28, -128, -28, -124, -28, -118, -28, -127}));
                if (jSONObject2.optBoolean(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14231), new byte[]{23, -90, 11, -113})) && !TextUtils.isEmpty(strOptString2)) {
                    this.O0o0oOoOo0oOoO0o0O = strOptString2;
                    this.O0oOoOoO0O0O0O0o0O = System.currentTimeMillis();
                } else {
                    throw new IllegalStateException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28870, new byte[]{-1, -105, -1, -103, -1, -97, -1, -110, -1, -98, -1, -123, -1, -33, -1, -121, -1, -114, -1, -120, -1, -115, -1, -117, -1, -40, -1, -100, -1, -126, -1, -104, -1, -116, -1, -124, -1, -120, -1, -128, -1, -123, -1, -63, -1, -124, -1, -126, -1, -123, -1, -127, -1, -117, -1, -117, -1, -46, -1, -55}) + jSONObject2);
                }
            }
        } catch (Throwable th) {
            SpiderDebug.log(th);
        }
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        int i;
        JSONObject jSONObjectPut = new JSONObject().put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7716), new byte[]{-91, -83, -91, -82, -91, -70, -91, -90, -91, -89, -91, -89}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2262), new byte[]{95, 118, 95, 99, 95, 97, 95, 123})).put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8101, new byte[]{76, 99, 76, 118, 76, 111, 76, 117, 76, 105, 76, 98, 76, 99, 76, 89, 76, 111, 76, 98}), Integer.parseInt(str2));
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5201), new byte[]{83, -116, 83, -112, 83, -112, 83, -108, 83, -105, 83, -34, 83, -53, 83, -53, 83, -123, 83, -108, 83, -115, 83, -54, 83, -100, 83, -115, 83, -126, 83, -123, 83, -118, 83, -123, 83, -121, 83, -125, 83, -54, 83, -121, 83, -117, 83, -119, 83, -53, 83, -126, 83, -111, 83, -118, 83, -121, 83, -112, 83, -115, 83, -117, 83, -118, 83, -105, 83, -53, 83, -110, 83, -43, 83, -53, 83, -115, 83, -105, 83, -105, 83, -111, 83, -127, 83, -55, 83, -123, 83, -118, 83, -128, 83, -106, 83, -117, 83, -115, 83, -128, 83, -55, 83, -108, 83, -120, 83, -123, 83, -99, 83, -122, 83, -123, 83, -121, 83, -113});
        String string = jSONObjectPut.toString();
        switch ((-757088329) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -757088329:
                i = o0o0o0oOoO0oOo0OoO + 126;
                break;
            case -556994275:
                i = ((o0o0o0oOoO0oOo0OoO + 200) & (-2)) + 150;
                break;
            case 192830201:
                i = o0o0o0oOoO0oOo0OoO + 140;
                break;
            case 1902696816:
                i = ((o0o0o0oOoO0oOo0OoO + 246) & (-2)) + 108;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 244;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-855851746);
        o0o0o0oOoO0oOo0OoO = (iO0Oo0o0O0o0o0o0O0o != -1035428841 ? iO0Oo0o0O0o0o0o0O0o != -855851746 ? iO0Oo0o0O0o0o0o0O0o != -103811346 ? o0o0o0oOoO0oOo0OoO + 82 : o0o0o0oOoO0oOo0OoO + 76 : o0o0o0oOoO0oOo0OoO + 78 : ((o0o0o0oOoO0oOo0OoO + 246) & (-2)) + 18) & (-2);
        LinkedHashMap linkedHashMapO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO();
        byte[] bArr = {-25, 33, -25, 20, -25, 22, -25, 11, -25, 11, -25, 23, -25, 15, -25, 29, -25, 9, -25, 29, -25, 3, -25, 4, -25, 2};
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 175132780;
        o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo != -2048073128 ? iO0O0oO0O0oO0O0o0Oo != 175132780 ? o0o0o0oOoO0oOo0OoO + 82 : o0o0o0oOoO0oOo0OoO + 106 : ((o0o0o0oOoO0oOo0OoO + 224) & (-2)) + 188) & (-2);
        linkedHashMapO0OoO0oO0oOoO0O0oO.remove(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19500), bArr));
        if (TextUtils.isEmpty(this.O0o0oOoOo0oOoO0o0O) || (this.O0oOoOoO0O0O0O0o0O != 0 && System.currentTimeMillis() - this.O0oOoOoO0O0O0O0o0O > 21600000)) {
            oOo0Oo0oO0Oo0O0Oo0();
        }
        if (!TextUtils.isEmpty(this.O0o0oOoOo0oOoO0o0O)) {
            linkedHashMapO0OoO0oO0oOoO0O0oO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14004, new byte[]{71, 29, 71, 104, 71, 29, 71, 35, 71, 33, 71, 40, 71, 104, 71, 6, 71, 41, 71, 44, 71, 32, 71, 43, 71, 49, 71, 104, 71, 22, 71, 32, 71, 54, 71, 54, 71, 44, 71, 42, 71, 43}), this.O0o0oOoOo0oOoO0o0O);
        }
        linkedHashMapO0OoO0oO0oOoO0O0oO.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32374, new byte[]{-111, 33, -111, 117, -111, 41, -111, 63, -111, 58, -111, 53, -111, 48, -111, 48}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22466), new byte[]{40, -36, 40, -52, 40, -110, 40, -51, 40, -42, 40, -51, 40, -49, 40, -46, 40, -48, 40, -43, 40, -60, 40, -62, 40, -100, 40, -127}));
        JSONArray jSONArray = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(strOO0o0o0O0O0oOoOo0o, string, linkedHashMapO0OoO0oO0oOoO0O0oO).o0OoO0oO0oOoO0O0oO()).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25063), new byte[]{76, -60, -90, 50, -45, 71, -23, -16, -12, -93, -6, 1, -3, 83, -2, -19, 127, 41, 63, -43}));
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22052, new byte[]{29, 46, 29, 40, 29, 53}));
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.add(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27989), new byte[]{-8, -127, -4, 22, -2, 73, -1, 108, 127, -20, -65, -94, 95, -68, 47, -97, 23, -103, 11, -111, -123, -101})).replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29648, new byte[]{118, -82, 31, 58}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1552, new byte[0])));
                arrayList.add(strOptString);
            }
        }
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.O0OoO0o0o0oOo0oO0O(arrayList);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(new JSONArray(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27403), new byte[]{-126, 103, -126, 122, -126, 121, -126, 124, -126, 120, -126, 48, -126, 38, -126, 39, -126, 102, -126, 118, -126, 108, -126, 42, -126, 123, -126, 107, -126, 103, -126, 97, -126, 113, -126, 127, -126, 126, -126, 123, -126, 53, -126, 121, -126, 118, -126, 117, -126, 56, -126, 100, -126, 112, -126, 103, -126, 103, -126, 61, -126, 103, -126, 33, -126, 0, -126, 92, -126, 93, -126, 79, -126, 4, -126, 89, -126, 76, -126, 73, -126, 85, -126, 69, -126, 77, -126, 123, -126, 66, -126, 76, -126, 72, -126, 77, -126, 90, -126, 77}), new JSONObject().put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10415, new byte[]{94, 57, -81, 64, -41, -13, 107, -69, 53, -121, 26, -102, -115, 38, -58, -56, -29, 59, 113, -35, 56, -70}), str).toString(), o0OoO0oO0oOoO0O0oO()).o0OoO0oO0oOoO0O0oO())));
    }
}
