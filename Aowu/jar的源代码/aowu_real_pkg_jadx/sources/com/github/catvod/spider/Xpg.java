package com.github.catvod.spider;

import android.content.Context;
import android.media.MediaDrm;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Xpg extends Spider {
    public static int O0oOoOoO0O0O0O0o0O = 457223750;
    public String O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 679, new byte[]{67, 12, 33, -58, -112, -83, 72, 28, -92, 12, 82, 52, 41, 34, -108, -11, -54, 54, -27, 15, 114, -8, 57, 41, -100, -53, 78, 38, 39, 95, -109, -70, -55, -71, -28, -116, -14, 6, -7, 92});
    public Context O0o0oOoOo0oOoO0o0O;

    public static ArrayList O0OoO0OoOoOo0oO0oO(JsonArray jsonArray) throws JSONException {
        int i;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray(jsonArray.toString());
        int i2 = 0;
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20732), new byte[]{65, -81, 65, -94}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 541, new byte[0])));
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26585), new byte[]{42, -86, 42, -92, 42, -85, 42, -94}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 79, new byte[0])));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30941, new byte[]{4, 83, 2, 120, -127, 107}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4254), new byte[0])));
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25474, new byte[]{126, -84, 126, -87, 126, -67, 126, -72, 126, -83, 126, -68, 126, -112, 126, -73, 126, -65, 126, -74}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26286, new byte[0])));
            arrayList.add(oo0o0o0o0oooo0o0oo);
            i2++;
            int i3 = O0oOoOoO0O0O0O0o0O;
            if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i3, 16, 7, 1, i3) == 0) {
                switch (1462253923 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                    case -869883053:
                        i = ((O0oOoOoO0O0O0O0o0O + 74) & (-2)) + 138;
                        break;
                    case 755854176:
                        i = O0oOoOoO0O0O0O0o0O + 252;
                        break;
                    case 879364993:
                        i = O0oOoOoO0O0O0O0o0O + 32;
                        break;
                    case 1365843088:
                        i = ((O0oOoOoO0O0O0O0o0O + 66) & (-2)) + 216;
                        break;
                    case 1462253923:
                        i = O0oOoOoO0O0O0O0o0O + 224;
                        break;
                    default:
                        i = O0oOoOoO0O0O0O0o0O + 248;
                        break;
                }
                O0oOoOoO0O0O0O0o0O = i & (-2);
            }
        }
        return arrayList;
    }

    public static byte[] O0o0oOoOo0oOoO0o0O(byte[] bArr) {
        int i;
        int i2;
        byte[] bytes = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17897), new byte[]{114, -89, 114, -81, 114, -74, 114, -79, 114, -72, 114, -72, 114, -86, 114, -80}).getBytes();
        byte[] bArr2 = new byte[333];
        int i3 = 0;
        while (i3 < 333) {
            bArr2[i3] = (byte) i3;
            i3++;
            int i4 = O0oOoOoO0O0O0O0o0O;
            if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i4, 92, 7, 1, i4) == 0) {
                int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 761464660;
                if (iO0Oo0o0O0o0o0o0O0o != -1272625051) {
                    if (iO0Oo0o0O0o0o0o0O0o == 194319657) {
                        i2 = O0oOoOoO0O0O0O0o0O + 176;
                    } else if (iO0Oo0o0O0o0o0o0O0o != 761464660) {
                        i2 = O0oOoOoO0O0O0O0o0O + 178;
                    } else {
                        i = O0oOoOoO0O0O0O0o0O;
                    }
                    O0oOoOoO0O0O0O0o0O = i2 & (-2);
                } else {
                    i = (O0oOoOoO0O0O0O0o0O + 214) & (-2);
                }
                i2 = i + 242;
                O0oOoOoO0O0O0O0o0O = i2 & (-2);
            }
        }
        if (bytes.length == 0) {
            bArr2 = null;
        } else {
            int i5 = 0;
            int length = 0;
            int i6 = 0;
            while (i5 < 333) {
                int i7 = bytes[length] & 255;
                byte b = bArr2[i5];
                i6 = ((i7 + (b & 255)) + i6) % 333;
                bArr2[i5] = bArr2[i6];
                bArr2[i6] = b;
                length = (length + 1) % bytes.length;
                i5++;
                if ((O0oOoOoO0O0O0O0o0O + 1) % 2 == 0) {
                    int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 235491590;
                    O0oOoOoO0O0O0O0o0O = (iOOoO0O0O0o0oOoOoO0 != -1830827500 ? iOOoO0O0O0o0oOoOoO0 != 235491590 ? iOOoO0O0O0o0oOoOoO0 != 1569968044 ? O0oOoOoO0O0O0O0o0O + 148 : O0oOoOoO0O0O0O0o0O + 194 : O0oOoOoO0O0O0O0o0O + 118 : ((O0oOoOoO0O0O0O0o0O + 196) & (-2)) + 242) & (-2);
                }
            }
        }
        byte[] bArr3 = new byte[bArr.length];
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            i8 = (i8 + 1) % 333;
            byte b2 = bArr2[i8];
            int i11 = b2 & 255;
            i9 = (i9 + i11) % 333;
            bArr2[i8] = bArr2[i9];
            bArr2[i9] = b2;
            bArr3[i10] = (byte) (bArr2[((bArr2[i8] & 255) + i11) % 333] ^ bArr[i10]);
        }
        return bArr3;
    }

    public static HashMap o0OoO0oO0oOoO0O0oO() {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18411, new byte[]{-110, -30, -110, -59, -110, -48, -110, -58, -110, -98, -110, -13, -110, -42, -110, -43, -110, -47, -110, -54}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16792), new byte[]{-120, -25, -120, -29, -120, -32, -120, -4, -120, -4, -120, -8, -120, -89, -120, -69, -120, -90, -120, -71, -120, -70, -120, -90, -120, -71, -120, -71}));
        return map;
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30476, new byte[]{82, -76, -87, 3, -44, -42, 106, 61}), str2);
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29281), new byte[]{79, 35, 79, 47, 79, 37, 79, 49}), str);
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6900, new byte[]{-21, 60, -21, 47, -21, 56, -21, 60}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18449, new byte[]{80, 20, -88, 72, 84, 120, -86, 111, 85, 116}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15442, new byte[0])));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3498), new byte[]{-94, 24, -94, 5, -94, 2, -94, 16}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2655), new byte[]{65, 105, 32, -19, -112, 37, -56, 80, -28, 98}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32452), new byte[0])));
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23686), new byte[]{-79, -45, -79, -49, -79, -46, -79, -44, -79, -62, -79, -39}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10867), new byte[]{-3, 85, 126, -4, -65, 59, 95, -48, 47, -80, 23, -112}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19401, new byte[0])));
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5323, new byte[]{36, 39, -110, 78, -55, 112, -28, -5, -14, 55}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24814), new byte[]{71, 64, 35, -3, -111, -87, -56, -105, 100, 1, -78, 92, -39, 111}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9690, new byte[0])));
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            if (((String) ((Map.Entry) it.next()).getValue()).isEmpty()) {
                it.remove();
                O0oOoOoO0O0O0O0o0O = 38;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(str2, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{7, -49, 7, -128, 7, -110, 7, -118, 7, -54, 7, -107, 7, -114, 7, -105, 7, -57, 7, -97, 7, -40, 7, -59, 7, -102, 7, -126, 7, -118, 7, -64, 7, -111, 7, -97, 7, -106, 7, -127, 7, -101, 7, -100, 7, -110, 7, -111, 7, -111, 7, -107, 7, -114, 7, -98, 7, -114, 7, -52, 7, -50, 7, -49, 7, -8, 7, -9}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11372), sb), map2, o0OoO0oO0oOoO0O0oO())).getAsJsonObject().getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26002), new byte[]{-70, -19, -70, -23, -70, -1, -70, -21})))), 9999, 90, 999999);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String detailContent(java.util.List<java.lang.String> r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.Xpg.detailContent(java.util.List):java.lang.String");
    }

    public String homeContent(boolean z) {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        String str = this.O0OoO0OoOoOo0oO0oO;
        switch ((-1715666849) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1715666849:
                i = O0oOoOoO0O0O0O0o0O + 144;
                break;
            case -419386795:
                i = ((O0oOoOoO0O0O0O0o0O + 8) & (-2)) + 66;
                break;
            case -340564579:
                i = O0oOoOoO0O0O0O0o0O + 114;
                break;
            case 558167655:
                i = O0oOoOoO0O0O0O0o0O + 38;
                break;
            case 972758436:
                i = O0oOoOoO0O0O0O0o0O + 148;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 138;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        sb.append(str);
        JsonArray asJsonArray = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{6, -82, 6, -32, 6, -15, 6, -24, 6, -81, 6, -15, 6, -23, 6, -15, 6, -82, 6, -9, 6, -77, 6, -81, 6, -9, 6, -18, 6, -27, 6, -82, 6, -32, 6, -17, 6, -27, 6, -13, 6, -18, 6, -24, 6, -27, 6, -11, 6, -8, 6, -15, 6, -28, 6, -14}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28103), sb), null, o0OoO0oO0oOoO0O0oO())).getAsJsonObject().getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24944, new byte[]{37, -120, -110, -105, 73, 15, -92, -36}));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3483, new byte[]{-99, 3, 105, -114}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32736), new byte[]{122, -48, -67, 34, 94, -51, -81, 53, -41, -34, 107, -80, 53, -98, 26, -100, -115, 23, 70, -40})));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1513), new byte[]{-66, 126, -108, 118}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27362), new byte[]{79, -64, 79, -63, 79, -36, 79, -37})));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15141, new byte[]{-29, 11, 58, -55}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12188), new byte[]{-2, 43, -2, 59, -2, 55, -2, 42, -2, 61})));
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = new O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18476, new byte[]{109, 24, -74, -38, -37, 40, -19, -39, 118, -76, -69, 18}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21943, new byte[]{56, -68, 56, -95, 56, -65, 56, -72, 56, -87, 56, -77}), arrayList);
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = asJsonArray.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = ((JsonElement) it.next()).getAsJsonObject();
            String strOoOo0Oo0Oo0o0o0Oo0 = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{-111, 47, 72, -44, 36, 38, -110, 78, -55, 74, 100, -29, -78, 33}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30257), asJsonObject);
            arrayList2.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOoOo0Oo0Oo0o0o0Oo0, O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-73, -102, -73, -106, -73, -100, -73, -120, -73, -75, -73, -123, -73, -119, -73, -124, -73, -125}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23177), asJsonObject), null));
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry : asJsonObject.entrySet()) {
                String str2 = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (jsonElement.isJsonArray()) {
                    JsonArray asJsonArray2 = jsonElement.getAsJsonArray();
                    if (asJsonArray2.isEmpty()) {
                        if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                            int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1428804830);
                            O0oOoOoO0O0O0O0o0O = (iOOoO0O0O0o0oOoOoO0 != -1711109216 ? iOOoO0O0O0o0oOoOoO0 != -1428804830 ? O0oOoOoO0O0O0O0o0O + 224 : O0oOoOoO0O0O0O0o0O + 118 : O0oOoOoO0O0O0O0o0O + 204) & (-2);
                        }
                    } else if (!asJsonArray2.get(0).getAsString().isEmpty()) {
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it2 = asJsonArray2.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(((JsonElement) it2.next()).getAsString()));
                            O0oOoOoO0O0O0O0o0O = 22;
                            if ((27 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                                switch ((-831820617) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                                    case -1629363550:
                                        i2 = ((O0oOoOoO0O0O0O0o0O + 136) & (-2)) + 134;
                                        break;
                                    case -936592110:
                                        i2 = ((O0oOoOoO0O0O0O0o0O + 238) & (-2)) + 8;
                                        break;
                                    case -831820617:
                                        i2 = O0oOoOoO0O0O0O0o0O + 184;
                                        break;
                                    case 1550838508:
                                        i2 = ((O0oOoOoO0O0O0O0o0O + 172) & (-2)) + 136;
                                        break;
                                    case 1793985778:
                                        i2 = O0oOoOoO0O0O0O0o0O + 58;
                                        break;
                                    default:
                                        i2 = O0oOoOoO0O0O0O0o0O + 218;
                                        break;
                                }
                                O0oOoOoO0O0O0O0o0O = i2 & (-2);
                            }
                        }
                        O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(str2, str2, arrayList4, arrayList3);
                    }
                }
            }
            if (!arrayList3.isEmpty()) {
                arrayList3.add(o0o0oOoOo0oOoO0o0O);
                linkedHashMap.put(strOoOo0Oo0Oo0o0o0Oo0, arrayList3);
            }
        }
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(arrayList2, linkedHashMap);
    }

    public String homeVideoContent() {
        int i;
        int i2;
        switch (47044540 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1287909925:
                i = O0oOoOoO0O0O0O0o0O + 240;
                break;
            case -581492406:
                i = ((O0oOoOoO0O0O0O0o0O + 232) & (-2)) + 106;
                break;
            case -104430200:
                i = ((O0oOoOoO0O0O0O0o0O + 60) & (-2)) + 248;
                break;
            case 47044540:
                i = O0oOoOoO0O0O0O0o0O + 84;
                break;
            case 246662067:
                i = ((O0oOoOoO0O0O0O0o0O + 12) & (-2)) + 102;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 4;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JsonArray asJsonArray = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-55, 107, -28, -61, -14, 33, -7, 65, 124, -70, -66, 58, -33, 77, -17, -30, 119, -26, 59, -110, 29, -64, -114, -41, -57, 17, -29, -33, -15, -74, -8, -127, 124, 88, -66, 90, -33, 115, -17, -22, 119, -75, 59, -116, 29, -104, 14, -100, 7, 20, -125, -47, -63, -78, -32, -118}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11450, sb), null, o0OoO0oO0oOoO0O0oO())).getAsJsonObject().getAsJsonObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19393, new byte[]{-48, -82, -48, -85, -48, -66, -48, -85})).getAsJsonArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22596), new byte[]{57, 3, 57, 6, 57, 28, 57, 27}));
        ArrayList arrayList = new ArrayList();
        Iterator it = asJsonArray.iterator();
        while (it.hasNext()) {
            arrayList.addAll(O0OoO0OoOoOo0oO0oO(((JsonElement) it.next()).getAsJsonObject().getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-815), new byte[]{-94, -105, -94, -109, -94, -118, -94, -116}))));
            O0oOoOoO0O0O0O0o0O = 82;
            if ((9 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                switch ((-244774277) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -1187287854:
                        i2 = O0oOoOoO0O0O0O0o0O + 154;
                        break;
                    case -244774277:
                        i2 = O0oOoOoO0O0O0O0o0O + 102;
                        break;
                    case -114424021:
                        i2 = ((O0oOoOoO0O0O0O0o0O + 40) & (-2)) + 48;
                        break;
                    case 254997659:
                        i2 = ((O0oOoOoO0O0O0O0o0O + 244) & (-2)) + 120;
                        break;
                    case 2044385379:
                        i2 = ((O0oOoOoO0O0O0O0o0O + 182) & (-2)) + 72;
                        break;
                    default:
                        i2 = O0oOoOoO0O0O0O0o0O + 50;
                        break;
                }
                O0oOoOoO0O0O0O0o0O = i2 & (-2);
            }
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public void init(Context context, String str) {
        int i;
        int i2;
        int i3;
        int i4;
        switch (1844497358 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1746998680:
                i = ((O0oOoOoO0O0O0O0o0O + 32) & (-2)) + 116;
                break;
            case 472699906:
                i = ((O0oOoOoO0O0O0O0o0O + 170) & (-2)) + 192;
                break;
            case 832477769:
                i = ((O0oOoOoO0O0O0O0o0O + 150) & (-2)) + 164;
                break;
            case 1844497358:
                i = O0oOoOoO0O0O0O0o0O + 2;
                break;
            case 1864327950:
                i = ((O0oOoOoO0O0O0O0o0O + 202) & (-2)) + 130;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 176;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        super.init(context, str);
        this.O0o0oOoOo0oOoO0o0O = context;
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(20, this);
        switch ((-1337419617) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1973355355:
                i2 = O0oOoOoO0O0O0O0o0O + 120;
                break;
            case -1775617134:
                i2 = ((O0oOoOoO0O0O0O0o0O + 108) & (-2)) + 62;
                break;
            case -1337419617:
                i2 = O0oOoOoO0O0O0O0o0O + 150;
                break;
            case -1225609119:
                i2 = O0oOoOoO0O0O0O0o0O + 210;
                break;
            case 732074208:
                i2 = ((O0oOoOoO0O0O0O0o0O + 126) & (-2)) + 38;
                break;
            default:
                i2 = O0oOoOoO0O0O0O0o0O + 250;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i2 & (-2);
        AwInit.execute(o0oOoOoO0O0O0O0o0O);
        if (str != null) {
            switch (1389315228 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                case -1119637058:
                    i3 = ((O0oOoOoO0O0O0O0o0O + 72) & (-2)) + 54;
                    break;
                case -398185147:
                    i3 = ((O0oOoOoO0O0O0O0o0O + 164) & (-2)) + 152;
                    break;
                case 165067884:
                    i3 = O0oOoOoO0O0O0O0o0O + 138;
                    break;
                case 1389315228:
                    i3 = O0oOoOoO0O0O0O0o0O + 62;
                    break;
                default:
                    i3 = O0oOoOoO0O0O0O0o0O + 14;
                    break;
            }
            O0oOoOoO0O0O0O0o0O = i3 & (-2);
            if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str).isEmpty()) {
                return;
            }
            int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-749540810);
            O0oOoOoO0O0O0O0o0O = (iO0Oo0o0O0o0o0o0O0o != -749540810 ? iO0Oo0o0O0o0o0o0O0o != -104703443 ? iO0Oo0o0O0o0o0o0O0o != 1428294903 ? O0oOoOoO0O0O0O0o0O + 204 : O0oOoOoO0O0O0O0o0O + 130 : ((O0oOoOoO0O0O0O0o0O + 56) & (-2)) + 112 : O0oOoOoO0O0O0O0o0O + 46) & (-2);
            String strO0OoO0o0Oo0o0o0OoO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str);
            switch ((-640133703) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                case -679151518:
                    i4 = ((O0oOoOoO0O0O0O0o0O + 72) & (-2)) + 102;
                    break;
                case -640133703:
                    i4 = O0oOoOoO0O0O0O0o0O + 236;
                    break;
                case 817035398:
                    i4 = O0oOoOoO0O0O0O0o0O + 62;
                    break;
                case 1334596968:
                    i4 = O0oOoOoO0O0O0O0o0O + 112;
                    break;
                default:
                    i4 = O0oOoOoO0O0O0O0o0O + 204;
                    break;
            }
            O0oOoOoO0O0O0O0o0O = i4 & (-2);
            String[] strArrSplit = strO0OoO0o0Oo0o0o0OoO.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30768), new byte[]{-37, 32}));
            int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 677114126;
            O0oOoOoO0O0O0O0o0O = (iOOoO0O0O0o0oOoOoO0 != 94615239 ? iOOoO0O0O0o0oOoOoO0 != 677114126 ? O0oOoOoO0O0O0O0o0O + 174 : O0oOoOoO0O0O0O0o0O + 82 : ((O0oOoOoO0O0O0O0o0O + 124) & (-2)) + 28) & (-2);
            this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(strArrSplit);
        }
    }

    public final HashMap oOo0Oo0oO0Oo0O0Oo0() {
        byte[] hardwareAddress;
        MediaDrm mediaDrm;
        String strOoO0O0OoOo0oOoO0Oo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30928), new byte[]{1, -38, 1, -46, 1, -59, 1, -3, 1, -58, 1, -57, 1, -44, 1, -53, 1, -63, 1, -57, 1, -3, 1, -53, 1, -58}));
        if (strOoO0O0OoOo0oOoO0Oo == null) {
            StringBuilder sb = new StringBuilder();
            try {
                mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
                try {
                    String strO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(mediaDrm.getPropertyByteArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19084, new byte[]{75, -31, 75, -32, 75, -13, 75, -20, 75, -26, 75, -32, 75, -48, 75, -21, 75, -20, 75, -12, 75, -16, 75, -32, 75, -52, 75, -31})));
                    if (!com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12215, new byte[]{88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 73}).equals(strO0o0o0oOoO0oOo0OoO)) {
                        sb.append(strO0o0o0oOoO0oOo0OoO);
                    }
                    mediaDrm.release();
                } finally {
                }
            } catch (Throwable unused) {
            }
            sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7459), new byte[]{-92, -73, -92, -74}));
            try {
                mediaDrm = new MediaDrm(new UUID(-2129748144642739255L, 8654423357094679310L));
                try {
                    String strO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(mediaDrm.getPropertyByteArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32387), new byte[]{-99, -121, -99, -122, -99, -107, -99, -118, -99, -128, -99, -122, -99, -74, -99, -115, -99, -118, -99, -110, -99, -106, -99, -122, -99, -86, -99, -121})));
                    if (!com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 854, new byte[]{-84, -62, -84, -61, -84, -64, -84, -63, -84, -58, -84, -57, -84, -60, -84, -59, -84, -54, -84, -53, -84, -56, -84, -55, -84, -50, -84, -49, -84, -52, -84, -51, -84, -46, -84, -45, -84, -48, -84, -47, -84, -42, -84, -41, -84, -44, -84, -43, -84, -38, -84, -37, -84, -40, -84, -39, -84, -34, -84, -33, -84, -36, -84, -35, -84, -30, -84, -29, -84, -32, -84, -31, -84, -26, -84, -25, -84, -28, -84, -27, -84, -22, -84, -21, -84, -24, -84, -107}).equals(strO0o0o0oOoO0oOo0OoO2)) {
                        sb.append(strO0o0o0oOoO0oOo0OoO2);
                    }
                    mediaDrm.release();
                } finally {
                }
            } catch (Throwable unused2) {
            }
            sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15759), new byte[]{10, -77, -123, 27}));
            try {
                NetworkInterface byName = NetworkInterface.getByName(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21641), new byte[]{-93, -40, -93, -55, -93, -43, -93, -116}));
                if (byName == null) {
                    byName = NetworkInterface.getByName(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8362, new byte[]{119, 79, 119, 85, 119, 91, 119, 85, 119, 12}));
                }
                if (byName != null && (hardwareAddress = byName.getHardwareAddress()) != null) {
                    StringBuilder sb2 = new StringBuilder();
                    for (byte b : hardwareAddress) {
                        sb2.append(String.format(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5550), new byte[]{-78, 112, -78, 100, -78, 101, -78, 14}), Byte.valueOf(b)));
                    }
                    sb.append((CharSequence) sb2);
                }
            } catch (Exception unused3) {
            }
            sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15985), new byte[]{35, -93, 35, -94}));
            try {
                sb.append(((TelephonyManager) this.O0o0oOoOo0oOoO0o0O.getSystemService(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3205, new byte[]{31, 112, 31, 104, 31, 111, 31, 110, 31, 101}))).getDeviceId());
            } catch (Throwable unused4) {
                sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24338, new byte[]{98, 94, 98, 69, 98, 92, 98, 92}));
            }
            sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16468), new byte[]{1, 51, 1, 51}));
            try {
                sb.append(Build.SERIAL);
            } catch (Exception unused5) {
            }
            sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20643), new byte[]{-13, -29, -13, -29}));
            try {
                String str = (String) Class.forName(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29748), new byte[]{-109, 57, -55, -62, -28, -78, -14, 25, -7, 90, -4, -13, -2, 41, -1, 8, 127, -4, -65, -70, 95, -54, 47, -95, -105, -128, -53, -113, -27, -118, -14, -102, 121, 18, 60, -17, 30, 45, -113, 64, 71, -25, 35, -82, 17, -105, -120, -122, -60, 16, -30, 89, -15, 109})).getDeclaredMethod(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15756, new byte[]{60, 12, 60, 14, 60, 31}), String.class).invoke(null, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1702, new byte[]{83, 69, 83, 88, 83, 25, 83, 85, 83, 66, 83, 94, 83, 91, 83, 83, 83, 25, 83, 81, 83, 94, 83, 89, 83, 80, 83, 82, 83, 69, 83, 71, 83, 69, 83, 94, 83, 89, 83, 67}));
                if (str != null) {
                    sb.append(str);
                }
            } catch (Exception unused6) {
            }
            strOoO0O0OoOo0oOoO0Oo = sb.toString();
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28045, new byte[]{116, -3, 116, -12, 116, -32, 116, -39, 116, -27, 116, -27, 116, -11, 116, -21, 116, -18, 116, -23, 116, -48, 116, -25, 116, -19}), strOoO0O0OoOo0oOoO0Oo);
        }
        String strOoO0O0OoOo0oOoO0Oo2 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30430, new byte[]{-128, 84, -64, 102, -32, 108, 112, 90, 56, 112, 28, 96, -114, 110, 71, 100, 35, -17, 17, -83, 8, -65, -124, 4, -62, 87, 97, 119, 48, -21, 24, 41}));
        if (strOoO0O0OoOo0oOoO0Oo2 == null) {
            byte[] bArr = new byte[32];
            new Random().nextBytes(bArr);
            strOoO0O0OoOo0oOoO0Oo2 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(bArr);
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2366, new byte[]{118, -121, 118, -114, 118, -102, 118, -93, 118, -119, 118, -101, 118, -105, 118, -100, 118, -104, 118, -101, 118, -86, 118, -128, 118, -100, 118, -103, 118, -108, 118, -98}), strOoO0O0OoOo0oOoO0Oo2);
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26974, new byte[]{-113, -71, 71, -86, -93, -91, -47, -68, -24, -80, 116, 39, 58, 31, 29, 124, -114, -32, -57, 42, 99, -115, 49, -95, -104, -128, 76, 27, 38, 95, 19, 115, -119, -25, 68, -65, 34, 77, 17, 91, 8, -21, -124, 53, 66, 8, 33, 113, -112, -26, 72, 60, -92, 19, -46, 63, -23, 56, -12, -86, -6, 117});
        String strSubstring = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(strOoO0O0OoOo0oOoO0Oo + strOO0o0O0O0o0o0oOo0o + strValueOf).substring(8, 12);
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1742), new byte[]{123, 29, 123, 63, 123, 63, 123, 57, 123, 44, 123, 40, 123, 113, 123, 16, 123, 61, 123, 50, 123, 59, 123, 41, 123, 61, 123, 59, 123, 57}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23206), new byte[]{-110, 71, 73, 118, 36, -94, -110, 4, 73, 109, 36, -67, -110, 50, -55, 76, 100, -87, 50, 56, 25, 25, 12, -94, 6, 103, 3, 28}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20311, new byte[]{-30, 79, -30, 104, -30, 125, -30, 107, -30, 51, -30, 94, -30, 123, -30, 120, -30, 124, -30, 103}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32221), new byte[]{120, -55, 60, 56, -98, 65, -49, 96, -25, -2, -13, -75, 121, -51, -68, -62, 94, 86, 47, 13, -105, -84, 75, -31, -91, -42, -46, -62}));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27588), new byte[]{108, -4, 54, 48, -101, 65, 77, -29, 38, -82, 19, 11, -119, -58, -60, -12, 98, 56, -79, 79, 88, -21, 44, 40}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22432), new byte[]{-108, -126, -108, -110, -108, -111, -108, -116, -108, -114, -108, -123, -108, -124, -108, -112, -108, -126, -108, -123, -108, -121, -108, -57, -108, -105, -108, -61, -108, -102, -108, -101, -108, -124, -108, -33, -108, -105, -108, -97, -108, -123, -108, -101, -108, -40, -108, -127, -108, -119, -108, -106, -108, -100, -108, -106, -108, -100, -108, -111, -108, -103, -108, -103, -108, -89}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10503, new byte[]{36, -14, 36, -24, 36, -17, 36, -32, 36, -20}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(O0o0oOoOo0oOoO0o0O(strOoO0O0OoOo0oOoO0Oo.getBytes())));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26552, new byte[]{110, -6, 55, 40, 27, -56, 13, -76, -122, -122, 67, 70}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(O0o0oOoOo0oOoO0o0O(strOoO0O0OoOo0oOoO0Oo2.getBytes())));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5934), new byte[]{60, -63, 30, 41, -113, 72, 71, -28, -93, -108, 81, -116, -88, -106}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24937, new byte[]{-86, 125, -86, 100, -86, 110, -86, 117, -86, 120, -86, 111}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19201), new byte[]{-74, 51, -74, 33, -74, 53, -74, 53, -74, 40, -74, 47, -74, 45}), strOO0o0O0O0o0o0oOo0o);
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9919, new byte[]{91, 85, 91, 73, 91, 78, 91, 71, 91, 86, 91, 80, 91, 70, 91, 75, 91, 89}), strValueOf);
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11194, new byte[]{92, 86, 92, 94, 92, 79, 92, 85}), strSubstring);
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19578), new byte[]{89, 14, 89, 30, 89, 15, 89, 24, 89, 24, 89, 19, 89, 5}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28454), new byte[]{8, -6, -124, 87, 66, 6, -95, 44}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12573), new byte[]{-12, -34, -12, -49, -12, -35, -12, -53, -12, -52, -12, -58, -12, -46}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2127), new byte[]{105, -68, 105, -68, 105, -71, 105, -69}));
        return map;
    }

    public String playerContent(String str, String str2, List<String> list) {
        StringBuilder sb = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{97, -14, -80, -71, -40, 18, 108, 67, 54, 35, 27, 35, 13, -87, -122, -80, -61, 79, 97, -56, -80, -88, -40, 11, -20, 66, 118, 109, 59, 35, -99, -24, -50, -90, -25, 21, 115, -97, -71, -75, -36, -33, -18, 3, 119, 3, -69, -78}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29116, sb, str2);
        String strOo0O0o0oO0o0oOoOo0 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{120, -67, 120, -2, 120, -96, 120, -26, 120, -85}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32753), sb);
        if (!com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0o0O0oOoOoO0OoOo(str2)) {
            if (!str2.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29548, new byte[]{48, -34, -104, 21, 76, 15, -90, 107, 83, 55}))) {
                HashMap mapOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0();
                mapOOo0Oo0oO0Oo0O0Oo0.remove(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15652), new byte[]{-89, -40, 83, -81, 41, -123, 20, -106, 10, 9, -123, 72, -62, -77, 97, 3, -80, -58, -40, 61, -20, 78, -10, 97, -5, 107, -3, -30, 126, -89}));
                mapOOo0Oo0oO0Oo0O0Oo0.remove(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31109, new byte[]{106, -87, 106, -123, 106, -124, 106, -98, 106, -113, 106, -124, 106, -98, 106, -57, 106, -66, 106, -109, 106, -102, 106, -113}));
                O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
                o0oOoOoO0O0O0O0o0O.o0OoOoOo0O0OoOoOo0(0);
                o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(strOo0O0o0oO0o0oOoOo0);
                o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(mapOOo0Oo0oO0Oo0O0Oo0);
                return o0oOoOoO0O0O0O0o0O.toString();
            }
        }
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 739, new byte[]{-57, 96, -57, 71, -57, 82, -57, 68, -57, 28, -57, 113, -57, 84, -57, 87, -57, 83, -57, 72}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17894), new byte[]{114, -34, 114, -45, 114, -46, 114, -112, 114, -54, 114, -52, 114, -50, 114, -40, 114, -101, 114, -25, 114, -61, 114, -61, 114, -45, 114, -15, 114, -61, 114, -62, 114, -126, 114, -99, 114, -127, 114, -104, 114, -121, 114, -104, 114, -117, 114, -126, 114, -23, 114, -51, 114, -55, 114, -45, 114, -39, 114, -101, 114, -30, 114, -52, 114, -7, 114, -18, 114, -16, 114, -9, 114, -3, 114, -72, 114, -86, 114, -85, 114, -68, 114, -76, 114, -46, 114, -18, 114, -2, 114, -64, 114, -1, 114, -13, 114, -12, 114, -23, 114, -3, 114, -62, 114, -32, 114, -22, 114, -92, 114, -72, 114, -85, 114, -75, 114, -77, 114, -88, 114, -77}));
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O2 = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O2.o0OoOoOo0O0OoOoOo0(0);
        o0oOoOoO0O0O0O0o0O2.o0o0o0O0O0OoO0oOo0(str2);
        o0oOoOoO0O0O0O0o0O2.oO0o0O0O0o0o0oOo0o(map);
        return o0oOoOoO0O0O0O0o0O2.toString();
    }

    public String searchContent(String str, boolean z, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8764, new byte[]{89, -124, 89, -53, 89, -39, 89, -63, 89, -127, 89, -34, 89, -59, 89, -36, 89, -116, 89, -44, 89, -109, 89, -114, 89, -47, 89, -55, 89, -63, 89, -117, 89, -38, 89, -44, 89, -35, 89, -54, 89, -48, 89, -41, 89, -39, 89, -49, 89, -42, 89, -45, 89, -61, 89, -45, 89, -33, 89, -121, 89, -123, 89, -124, 89, -77, 89, -68, 89, -74, 89, -8, 89, -18, 89, -23, 89, -24, 89, -79}));
        sb.append(str2);
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(str2, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{43, 34, -107, -11, 74, -91, -91, 93}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29836), sb, str), null, o0OoO0oO0oOoO0O0oO())).getAsJsonObject().getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-177), new byte[]{-99, 6, -99, 2, -99, 20, -99, 0})))), 999, 90, 999);
    }

    public String searchContent(String str, boolean z) {
        return searchContent(str, z, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11869), new byte[]{-47, 4}));
    }
}
