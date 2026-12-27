package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class DMox extends Spider {
    public static int oO0o0O0O0o0o0oOo0o = 174877820;
    public long O0O0o0OoOo0oO0oO0o;
    public String O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3286), new byte[]{-55, 59, -28, -35, -14, 32, -7, 90, 124, -26, 62, 112, -97, 10, -49, -67, 103, -90, 51, -100, 25, -36, -116, -113, -58, 77, -29, 16, -15, -2, -8, -65, -4, 14, -2, 29, 127, 118, 63, -12, 31, -96, -113, -106, 71, -97, 35, -42, 17, -109, -120, -116, -60, 24});
    public String O0o0oOoOo0oOoO0o0O;
    public String O0oOoOoO0O0O0O0o0O;
    public String o0o0o0oOoO0oOo0OoO;

    public static byte[] O0O0o0OoOo0oO0oO0o(BufferedInputStream bufferedInputStream) throws IOException, NumberFormatException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            String strOO0o0O0O0o0o0oOo0o = oO0o0O0O0o0o0oOo0o(bufferedInputStream);
            if (!strOO0o0O0O0o0o0oOo0o.isEmpty()) {
                try {
                    int i = Integer.parseInt(strOO0o0O0O0o0o0oOo0o.trim().split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17089, new byte[]{5, 44}))[0], 16);
                    if (i == 0) {
                        break;
                    }
                    byte[] bArr = new byte[i];
                    int i2 = 0;
                    while (i2 < i) {
                        int i3 = bufferedInputStream.read(bArr, i2, i - i2);
                        if (i3 == -1) {
                            break;
                        }
                        i2 += i3;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                    oO0o0O0O0o0o0oOo0o(bufferedInputStream);
                } catch (NumberFormatException unused) {
                }
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static ArrayList o0o0o0oOoO0oOo0OoO(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < jSONArray.length()) {
            oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (!com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29395), new byte[]{113, 77, -72, -5, 92, 42, 46, 86, -105, 97})))) {
                oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24792), new byte[]{51, -84, 51, -96})));
                oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7109, new byte[]{45, -94, 22, -121, 11, 30, 5, -36})));
                oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9942), new byte[]{107, 116, 107, 109, 107, 103, 107, 112, 107, 113, 107, 118, 107, 97})));
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16351, new byte[]{-126, 1, -126, 23, -126, 28, -126, 17, -126, 5, -126, 29, -126, 6})));
                arrayList.add(oo0o0o0o0oooo0o0oo);
            } else if ((oO0o0O0O0o0o0oOo0o + 1) % 2 == 0) {
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 569432203;
                oO0o0O0O0o0o0oOo0o = (iO0o0o0oOoO0oOo0OoO != 569432203 ? iO0o0o0oOoO0oOo0OoO != 746445988 ? oO0o0O0O0o0o0oOo0o + 22 : ((oO0o0O0O0o0o0oOo0o + 134) & (-2)) + 220 : oO0o0O0O0o0o0oOo0o + 238) & (-2);
            }
            i++;
            if ((((oO0o0O0O0o0o0oOo0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 764916476;
                oO0o0O0O0o0o0oOo0o = (iO0o0oOoOo0oOoO0o0O != 443805727 ? iO0o0oOoOo0oOoO0o0O != 764916476 ? oO0o0O0O0o0o0oOo0o + 76 : oO0o0O0O0o0o0oOo0o + 168 : ((oO0o0O0O0o0o0oOo0o + 160) & (-2)) + 214) & (-2);
            }
        }
        return arrayList;
    }

    public static JSONObject o0o0oO0o0O0O0OoOo0(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O) throws JSONException {
        String strOO0o0o0O0O0oOoOo0o;
        int i;
        int i2;
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1819299779);
        oO0o0O0O0o0o0oOo0o = (iOOoO0O0O0o0oOoOoO0 != -1819299779 ? iOOoO0O0O0o0oOoOoO0 != -561553563 ? iOOoO0O0O0o0oOoOoO0 != -402584692 ? oO0o0O0O0o0o0oOo0o + 12 : ((oO0o0O0O0o0o0oOo0o + 74) & (-2)) + 212 : ((oO0o0O0O0o0o0oOo0o + 140) & (-2)) + 248 : oO0o0O0O0o0o0oOo0o + 122) & (-2);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : o0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O.entrySet()) {
            String lowerCase = ((String) entry.getKey()).toLowerCase();
            if (((List) entry.getValue()).isEmpty()) {
                strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21836), new byte[0]);
                if ((((oO0o0O0O0o0o0oOo0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                    switch ((-1572867881) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                        case -1678428124:
                            i2 = ((oO0o0O0O0o0o0oOo0o + 118) & (-2)) + 52;
                            break;
                        case -1572867881:
                            i2 = oO0o0O0O0o0o0oOo0o + 94;
                            break;
                        case 23925716:
                            i2 = ((oO0o0O0O0o0o0oOo0o + 112) & (-2)) + 136;
                            break;
                        case 316387278:
                            i2 = oO0o0O0O0o0o0oOo0o + 142;
                            break;
                        case 1313326594:
                            i2 = oO0o0O0O0o0o0oOo0o + 86;
                            break;
                        default:
                            i2 = oO0o0O0O0o0o0oOo0o + 148;
                            break;
                    }
                    oO0o0O0O0o0o0oOo0o = i2 & (-2);
                }
            } else {
                strOO0o0o0O0O0oOoOo0o = (String) ((List) entry.getValue()).get(0);
            }
            switch (lowerCase.hashCode()) {
                case -1677870769:
                    if (lowerCase.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12273), new byte[]{50, 4, 50, 80, 50, 16, 50, 25, 50, 85, 50, 23, 50, 21, 50, 21, 50, 23, 50, 16}))) {
                        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11411), new byte[]{-11, 118, -11, 118, -11, 116, -11, 120, -11, 121}), strOO0o0o0O0O0oOoOo0o);
                        break;
                    } else {
                        break;
                    }
                case -911313522:
                    if (lowerCase.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19966), new byte[]{80, -126, 80, -41, 80, -120, 80, -97, 80, -117, 80, -113, 80, -97, 80, -119, 80, -114, 80, -41, 80, -109, 80, -98}))) {
                        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18886, new byte[]{-58, -12, -58, -18, -58, -32}), strOO0o0o0O0O0oOoOo0o);
                        break;
                    } else {
                        break;
                    }
                case -282362286:
                    if (lowerCase.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29177), new byte[]{102, -1, 102, -86, 102, -23, 102, -31, 102, -86, 102, -12, 102, -30, 102, -12, 102, -12, 102, -18, 102, -24, 102, -23, 102, -86, 102, -18, 102, -29}))) {
                        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21543, new byte[]{104, 1, -76, 80, -38, 120}), strOO0o0o0O0O0oOoOo0o);
                        oO0o0O0O0o0o0oOo0o = 62;
                        if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25) == 0) {
                            switch (1061651031 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                                case -1801718769:
                                    i = ((oO0o0O0O0o0o0oOo0o + 174) & (-2)) + 246;
                                    break;
                                case -930562404:
                                    i = oO0o0O0O0o0o0oOo0o + 180;
                                    break;
                                case -120590034:
                                    i = oO0o0O0O0o0o0oOo0o + 224;
                                    break;
                                case 1061651031:
                                    i = oO0o0O0O0o0o0oOo0o + 206;
                                    break;
                                case 1402714756:
                                    i = oO0o0O0O0o0o0oOo0o + 222;
                                    break;
                                default:
                                    i = oO0o0O0O0o0o0oOo0o + 34;
                                    break;
                            }
                            oO0o0O0O0o0o0oOo0o = i & (-2);
                            break;
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                case 1654979190:
                    if (lowerCase.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11846, new byte[]{-95, -79, -95, -27, -95, -91, -95, -84, -95, -32, -95, -72, -95, -90, -95, -93, -95, -92, -95, -77, -95, -73, -95, -93, -95, -88, -95, -76}))) {
                        oO0o0O0O0o0o0oOo0o = 78;
                        if ((13 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                            int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 492863404;
                            oO0o0O0O0o0o0oOo0o = (iO0O0oO0O0oO0O0o0Oo != -2022004652 ? iO0O0oO0O0oO0O0o0Oo != 492863404 ? oO0o0O0O0o0o0oOo0o + 206 : oO0o0O0O0o0o0oOo0o + 150 : oO0o0O0O0o0o0oOo0o + 254) & (-2);
                        }
                        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10738), new byte[]{127, -112, 63, -127}), strOO0o0o0O0O0oOoOo0o);
                        oO0o0O0O0o0o0oOo0o = 90;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return jSONObject;
    }

    public static String oO0o0O0O0o0o0oOo0o(BufferedInputStream bufferedInputStream) throws IOException {
        int i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i2 = bufferedInputStream.read();
            if (i2 != -1 && i2 != 10) {
                byteArrayOutputStream.write(i2);
                if ((((oO0o0O0O0o0o0oOo0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                    switch (633343574 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                        case -2070922499:
                            i = oO0o0O0O0o0o0oOo0o + 40;
                            break;
                        case -1850704740:
                            i = ((oO0o0O0O0o0o0oOo0o + 14) & (-2)) + 42;
                            break;
                        case -554789515:
                            i = ((oO0o0O0O0o0o0oOo0o + 14) & (-2)) + 248;
                            break;
                        case -549164997:
                            i = ((oO0o0O0O0o0o0oOo0o + 48) & (-2)) + 234;
                            break;
                        case 633343574:
                            i = oO0o0O0O0o0o0oOo0o + 180;
                            break;
                        default:
                            i = oO0o0O0O0o0o0oOo0o + 10;
                            break;
                    }
                    oO0o0O0O0o0o0oOo0o = i & (-2);
                }
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        if (length > 0) {
            int i3 = length - 1;
            if (byteArray[i3] == 13) {
                return new String(byteArray, 0, i3, StandardCharsets.UTF_8);
            }
        }
        return new String(byteArray, StandardCharsets.UTF_8);
    }

    public static JSONObject oOo0Oo0oO0Oo0O0Oo0(String str) {
        return new JSONObject(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0OoO0o0Oo0o0o0OoO(oO0Oo0o0oO0o0Oo0Oo.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(str.getBytes(StandardCharsets.UTF_8)), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8998), new byte[]{-114, -101, -114, -110, -114, -111, -114, -103}), null)));
    }

    public final JSONObject O0OoO0OoOoOo0oO0oO() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14135, new byte[]{64, -79, 64, -68, 64, -75, 64, -96}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24138, new byte[]{-128, 43, 64, 73}));
        jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29624), new byte[]{-6, -65, -6, -87, -6, -89}), this.o0o0o0oOoO0oOo0OoO);
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4384), new byte[]{-46, -99, -46, -122, -46, -120}), this.O0o0oOoOo0oOoO0o0O);
        return jSONObject;
    }

    public final JSONObject O0o0oOoOo0oOoO0o0O(String str, HashMap map) throws JSONException, IOException {
        byte[] byteArray;
        if (this.O0O0o0OoOo0oO0oO0o * 1000 < System.currentTimeMillis()) {
            this.O0oOoOoO0O0O0O0o0O = null;
            O0oOoOoO0O0O0O0o0O();
        }
        JSONObject jSONObjectO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO();
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16741, new byte[]{32, -127, -112, 38, 72, 101});
        jSONObjectO0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7582), new byte[]{-119, -117, 68, -106, 34, 13, -111, 84, -56, -15, 100, 43}), strOO0o0O0O0o0o0oOo0o);
        jSONObjectO0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22571, new byte[]{23, 119, 23, 102, 23, 115, 23, 111}), str);
        if (map != null) {
            jSONObjectO0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7889, new byte[]{-65, 79, -65, 95, -65, 79, -65, 93, -65, 86, -65, 73}), new JSONObject(map));
        }
        JSONObject jSONObjectOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(jSONObjectO0OoO0OoOoOo0oO0oO.toString());
        String str2 = this.O0OoO0OoOoOo0oO0oO + jSONObjectOOo0Oo0oO0Oo0O0Oo0.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6890, new byte[]{2, 47, -127, 95, 64, -6}));
        JSONObject jSONObjectPut = new JSONObject().put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4883), new byte[]{-54, -124, -54, -113, -54, -107, -54, -116, -54, -122, -54, -112, -54, -107, -54, -123, -54, -105, -54, -102}), jSONObjectOOo0Oo0oO0Oo0O0Oo0.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24171), new byte[]{109, 40, 109, 37, 109, 46, 109, 51})));
        LinkedHashMap linkedHashMapO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO(jSONObjectOOo0Oo0oO0Oo0O0Oo0);
        URL url = new URL(str2);
        boolean zEqualsIgnoreCase = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16483), new byte[]{88, 44, -84, 86, -42, 101, -21, 120, -11, -9}).equalsIgnoreCase(url.getProtocol());
        int port = url.getPort() == -1 ? zEqualsIgnoreCase ? 443 : 80 : url.getPort();
        StringBuilder sb = new StringBuilder();
        sb.append((url.getPath() == null || url.getPath().isEmpty()) ? com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 794, new byte[]{46, -81}) : url.getPath());
        sb.append(url.getQuery() == null ? com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26081), new byte[0]) : com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14876, new byte[]{-28, 62}) + url.getQuery());
        String string = sb.toString();
        byte[] bytes = jSONObjectPut.toString().getBytes(StandardCharsets.UTF_8);
        Socket socketCreateSocket = zEqualsIgnoreCase ? SSLSocketFactory.getDefault().createSocket(url.getHost(), port) : new Socket(url.getHost(), port);
        try {
            socketCreateSocket.setSoTimeout(15000);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socketCreateSocket.getOutputStream());
            BufferedInputStream bufferedInputStream = new BufferedInputStream(socketCreateSocket.getInputStream());
            StringBuilder sb2 = new StringBuilder(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16405), new byte[]{-107, 0, -107, 3, -107, 17, -107, 100}) + string + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10257), new byte[]{-98, 53, 79, 66, -89, -47, 83, -106, 41, -79, 20, -33, -118, 73, 69, 18, -94, -81, 81, 66, -88, -83}));
            for (Map.Entry entry : linkedHashMapO0OoO0oO0oOoO0O0oO.entrySet()) {
                sb2.append((String) entry.getKey());
                sb2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25954, new byte[]{-94, 65, -94, 90}));
                sb2.append((String) entry.getValue());
                sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5758, new byte[]{-13, -61, -13, -60}));
            }
            sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28681), new byte[]{-121, 60, -121, 27, -121, 7, -121, 0, -121, 78, -121, 84}));
            sb2.append(url.getHost());
            sb2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6440), new byte[]{-79, -78, 88, -43}));
            sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18352, new byte[]{62, -32, 62, -52, 62, -51, 62, -41, 62, -58, 62, -51, 62, -41, 62, -114, 62, -17, 62, -58, 62, -51, 62, -60, 62, -41, 62, -53, 62, -103, 62, -125}));
            sb2.append(bytes.length);
            sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21416), new byte[]{-6, -111, -6, -106}));
            sb2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4484, new byte[]{26, 55, 26, 26, 26, 24, 26, 25, 26, 21, 26, 18, 26, 6, 26, 26, 26, 19, 26, 19, 26, 68, 26, 95, 26, 27, 26, 21, 26, 21, 26, 8, 26, 1, 26, 104, 26, 108, 26, 106, 26, 106}));
            bufferedOutputStream.write(sb2.toString().getBytes(StandardCharsets.UTF_8));
            bufferedOutputStream.write(bytes);
            bufferedOutputStream.flush();
            int i = Integer.parseInt(oO0o0O0O0o0o0oOo0o(bufferedInputStream).split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25200, new byte[]{-101, 8}))[1]);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i2 = -1;
            boolean zContains = false;
            while (true) {
                String strOO0o0O0O0o0o0oOo0o2 = oO0o0O0O0o0o0oOo0o(bufferedInputStream);
                if (strOO0o0O0O0o0o0oOo0o2.isEmpty()) {
                    break;
                }
                int iIndexOf = strOO0o0O0O0o0o0oOo0o2.indexOf(58);
                if (iIndexOf > 0) {
                    String strTrim = strOO0o0O0O0o0o0oOo0o2.substring(0, iIndexOf).trim();
                    String strTrim2 = strOO0o0O0O0o0o0oOo0o2.substring(iIndexOf + 1).trim();
                    if (!linkedHashMap.containsKey(strTrim)) {
                        linkedHashMap.put(strTrim, new ArrayList());
                    }
                    ((List) linkedHashMap.get(strTrim)).add(strTrim2);
                    if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9719, new byte[]{0, -120, -128, 26, -64, 84, 96, 105, -80, 107, 88, 105, 44, 119, -106, 44, -53, 108, 101, -27, 50, -82, 25, 7, -116, -60, -58, 48}).equalsIgnoreCase(strTrim)) {
                        i2 = Integer.parseInt(strTrim2);
                    } else if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11559, new byte[]{96, -38, 96, -35, 96, -51, 96, -61, 96, -39, 96, -51, 96, -51, 96, -37, 96, -117, 96, -62, 96, -54, 96, -58, 96, -51, 96, -57, 96, -55, 96, -49, 96, -39}).equalsIgnoreCase(strTrim)) {
                        zContains = strTrim2.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6825, new byte[]{75, 44, 75, 38, 75, 56, 75, 34, 75, 32, 75, 47, 75, 45}));
                    }
                }
            }
            if (i2 > 0) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (i2 > 0) {
                    int i3 = bufferedInputStream.read(bArr, 0, Math.min(8192, i2));
                    if (i3 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                    i2 -= i3;
                }
                byteArray = byteArrayOutputStream.toByteArray();
            } else if (zContains) {
                byteArray = O0O0o0OoOo0oO0oO0o(bufferedInputStream);
            } else {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byte[] bArr2 = new byte[8192];
                while (true) {
                    int i4 = bufferedInputStream.read(bArr2);
                    if (i4 == -1) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr2, 0, i4);
                    oO0o0O0O0o0o0oOo0o = 40;
                }
                byteArray = byteArrayOutputStream2.toByteArray();
            }
            List list = (List) linkedHashMap.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29809), new byte[]{115, 103, 115, 107, 115, 106, 115, 112, 115, 97, 115, 106, 115, 112, 115, 41, 115, 97, 115, 106, 115, 103, 115, 107, 115, 96, 115, 109, 115, 106, 115, 99}));
            if (list != null && !list.isEmpty()) {
                if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8377, new byte[]{81, 76, 81, 80, 81, 64, 81, 88}).equalsIgnoreCase((String) list.get(0))) {
                    byteArray = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(byteArray);
                }
            }
            O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = new O0o0oOoOo0oOoO0o0O(i, new String(byteArray, StandardCharsets.UTF_8), linkedHashMap);
            socketCreateSocket.close();
            JSONObject jSONObjectOOoO0O0O0o0oOoOoO0 = oOoO0O0O0o0oOoOoO0(o0o0oOoOo0oOoO0o0O);
            jSONObjectOOoO0O0O0o0oOoOoO0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10138, new byte[]{16, 107, 16, 98, 16, 112, 16, 109, 16, 109, 16, 103}), strOO0o0O0O0o0o0oOo0o);
            jSONObjectOOoO0O0O0o0oOoOoO0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25253), new byte[]{-51, -120, -51, -113, -51, -111}), jSONObjectOOo0Oo0oO0Oo0O0Oo0.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3308, new byte[]{15, 58, -121, -43, -61, -65})));
            jSONObjectOOoO0O0O0o0oOoOoO0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26931, new byte[]{-30, -96, 113, 12}), new JSONObject(o0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO()).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9856, new byte[]{37, 125, 37, 118, 37, 108, 37, 117, 37, 127, 37, 105, 37, 108, 37, 124, 37, 110, 37, 99})));
            return oOo0Oo0oO0Oo0O0Oo0(jSONObjectOOoO0O0O0o0oOoOoO0.toString());
        } finally {
        }
    }

    public final void O0oOoOoO0O0O0O0o0O() throws JSONException {
        JSONObject jSONObjectOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(new JSONObject().put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11660), new byte[]{-121, -87, -61, -105, -31, -121, -16, -98}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25234, new byte[]{69, -20, 69, -28, 69, -24, 69, -29, 69, -27, 69, -17})).toString());
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO = O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-110, -50, -110, -105, -110, -48, -110, -50, -110, -110, -110, -124, -110, -126, -110, -108, -110, -109, -110, -120, -110, -107, -110, -104, -110, -50, -110, -119, -110, -128, -110, -113, -110, -123, -110, -110, -110, -119, -110, -128, -110, -118, -110, -124}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20450, sb), new JSONObject().put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26113, new byte[]{103, 123, 103, 113, 103, 127, 103, 111, 103, 99, 103, 107, 103, 108, 103, 124, 103, 114, 103, 72, 103, 127, 103, 112, 103, 107}), jSONObjectOOo0Oo0oO0Oo0O0Oo0.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9257, new byte[]{111, -97, 111, -110, 111, -103, 111, -124}))).toString(), o0OoO0oO0oOoO0O0oO(jSONObjectOOo0Oo0oO0Oo0O0Oo0));
        this.o0o0o0oOoO0oOo0OoO = jSONObjectOOo0Oo0oO0Oo0O0Oo0.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31756), new byte[]{-81, 63, 87, -61, 43, -72}));
        JSONObject jSONObjectO0o0oO0o0O0O0OoOo0 = o0o0oO0o0O0O0OoOo0(o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO);
        jSONObjectO0o0oO0o0O0O0OoOo0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13458, new byte[]{109, 60, -74, -35, 91, 34, 45, -52}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18799), new byte[]{114, 8, 114, 1, 114, 14, 114, 4, 114, 4, 114, 5}));
        jSONObjectO0o0oO0o0O0O0OoOo0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10846), new byte[]{109, -65, 109, -75}), new JSONObject(o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO.o0OoO0oO0oOoO0O0oO()).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4213, new byte[]{-7, -27, -7, -18, -7, -12, -7, -19, -7, -25, -7, -15, -7, -12, -7, -28, -7, -10, -7, -5})));
        jSONObjectO0o0oO0o0O0O0OoOo0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18857), new byte[]{-28, -101, -28, -116, -28, -127}), this.o0o0o0oOoO0oOo0OoO);
        JSONObject jSONObjectOOo0Oo0oO0Oo0O0Oo02 = oOo0Oo0oO0Oo0O0Oo0(jSONObjectO0o0oO0o0O0O0OoOo0.toString());
        this.O0o0oOoOo0oOoO0o0O = jSONObjectOOo0Oo0oO0Oo0O0Oo02.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2686), new byte[]{23, -122, 23, -112, 23, -122, 23, -122, 23, -100, 23, -102, 23, -101, 23, -86, 23, -100, 23, -111}));
        this.O0oOoOoO0O0O0O0o0O = jSONObjectOOo0Oo0oO0Oo0O0Oo02.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4037, new byte[]{-100, 53, -100, 35, -100, 53, -100, 53, -100, 47, -100, 41, -100, 40, -100, 25, -100, 50, -100, 41, -100, 45, -100, 35, -100, 40}));
        this.O0O0o0OoOo0oO0oO0o = jSONObjectOOo0Oo0oO0Oo0O0Oo02.optLong(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11315, new byte[]{83, -110, 83, -113, 83, -121, 83, -98, 83, -123, 83, -110, 83, -124, 83, -88, 83, -106, 83, -125}));
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException, IOException {
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14333), new byte[]{125, -116, -66, -97, -33, 24, 111, -38}), str2);
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24290, new byte[]{-125, -81, -125, -86, -125, -82, -125, -86, -125, -73}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27995, new byte[]{-40, 97, -40, 99}));
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25430), new byte[]{46, 123, 46, 118, 46, 127, 46, 106, 46, 80, 46, 102, 46, 107}), str);
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17501, new byte[]{-102, 44, -51, 64, 102, -27, 51, 63, 25, -6, -116, -80, 70, 16}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4675, new byte[]{-115, -113, -115, -110, -115, -106, -115, -98}));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(o0o0o0oOoO0oOo0OoO(O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29654), new byte[]{62, -127, 62, -40, 62, -97, 62, -127, 62, -49, 62, -64, 62, -57, 62, -61, 62, -53}), map2).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13040), new byte[]{17, 61, 17, 57, 17, 47, 17, 59})).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-739), new byte[]{121, 47, -68, -41, 94, 52, -81, 69, 87, -25}))));
    }

    public String detailContent(List<String> list) throws JSONException, IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21801, new byte[]{30, 48, 30, 105, 30, 46, 30, 48, 30, 126, 30, 113, 30, 118, 30, 114, 30, 122, 30, 48}));
        int i = 0;
        sb.append(list.get(0));
        int i2 = 8;
        JSONObject jSONObject = O0o0oOoOo0oOoO0o0O(sb.toString(), null).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25255, new byte[]{53, -102, 53, -97, 53, -118, 53, -97}));
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4093), new byte[]{16, 22, 16, 27})));
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15356), new byte[]{48, 49, 48, 63, 48, 48, 48, 57})));
        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1284), new byte[]{-101, -63, 77, -79, -90, -113, -45, 2, 105, -50, -76, -81, -38, 11})));
        oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14578, new byte[]{11, 6, 5, -33, 2, -80, -127, 15, -64, -59, -32, 48, 112, 94})));
        oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15721), new byte[]{16, -72, 16, -91, 16, -94, 16, -80})));
        oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7712, new byte[]{-54, 90, -27, 111, -14, -21, 121, 38})));
        int i3 = 16;
        oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7101, new byte[]{85, -108, -86, -111, 85, 14, -86, -37, -43, 60, -22, -37, 117, 56, 58, -39})));
        int i4 = 10;
        oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22509, new byte[]{-108, -65, -108, -67, -108, -86, -108, -79, -108, -84})));
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0oO0o0O0O0OoOo0(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30491, new byte[]{69, -84, -94, -120, -47, 29, 104, -51, -76, 57, 90, 64, -83, 99}))));
        oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17007), new byte[]{-43, 35, 106, -52, -75, 49, 90, -37, 45, 39})));
        JSONArray jSONArray = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4133), new byte[]{-91, -89, -91, -70, -91, -76, -91, -83, -91, -116, -91, -95, -91, -66, -91, -91, -91, -83, -91, -67, -91, -72, -91, -81}));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i5 = 0;
        while (i5 < jSONArray.length()) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
            byte[] bArr = new byte[i3];
            // fill-array-data instruction
            bArr[0] = -125;
            bArr[1] = 7;
            bArr[2] = -125;
            bArr[3] = 19;
            bArr[4] = -125;
            bArr[5] = 9;
            bArr[6] = -125;
            bArr[7] = 18;
            bArr[8] = -125;
            bArr[9] = 9;
            bArr[10] = -125;
            bArr[11] = 3;
            bArr[12] = -125;
            bArr[13] = 1;
            bArr[14] = -125;
            bArr[15] = 22;
            JSONArray jSONArray2 = jSONObject2.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1725), bArr));
            byte[] bArr2 = new byte[i2];
            // fill-array-data instruction
            bArr2[0] = -96;
            bArr2[1] = 34;
            bArr2[2] = -96;
            bArr2[3] = 35;
            bArr2[4] = -96;
            bArr2[5] = 56;
            bArr2[6] = -96;
            bArr2[7] = 41;
            String strOptString = jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2015, bArr2));
            byte[] bArr3 = new byte[i4];
            // fill-array-data instruction
            bArr3[0] = -86;
            bArr3[1] = 91;
            bArr3[2] = -43;
            bArr3[3] = 119;
            bArr3[4] = 106;
            bArr3[5] = -24;
            bArr3[6] = 53;
            bArr3[7] = 35;
            bArr3[8] = -102;
            bArr3[9] = -37;
            int iOptInt = jSONObject2.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10842, bArr3));
            arrayList.add(strOptString);
            String str = list.get(i);
            ArrayList arrayList3 = new ArrayList();
            JSONObject jSONObjectPut = new JSONObject().put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16534, new byte[]{-45, 72, -23, -16, -12, -85, -6, 56, -3, 90, 126, -3}), Integer.parseInt(str)).put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-427), new byte[]{48, -110, 24, 31, -116, 77, 70, 110, 35, 109, 17, -30, 8, -100, -124, 8, 66, 94, -95, 124, -48, -23, 104, 62}), iOptInt);
            int i6 = 0;
            while (i6 < jSONArray2.length()) {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i6);
                byte[] bArr4 = new byte[i4];
                // fill-array-data instruction
                bArr4[0] = 2;
                bArr4[1] = 92;
                bArr4[2] = 2;
                bArr4[3] = 90;
                bArr4[4] = 2;
                bArr4[5] = 83;
                bArr4[6] = 2;
                bArr4[7] = 83;
                bArr4[8] = 2;
                bArr4[9] = 73;
                jSONObjectPut.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25696, new byte[]{-67, 81, -67, 68, -67, 93, -67, 71, -67, 91, -67, 80, -67, 81, -67, 107, -67, 93, -67, 90, -67, 80, -67, 81, -67, 76}), jSONObject3.optInt(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26932, bArr4)));
                arrayList3.add(jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21648, new byte[]{119, -124, 119, -118, 119, -123, 119, -116})) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13093, new byte[]{96, -5}) + com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(jSONObjectPut.toString().getBytes(StandardCharsets.UTF_8)));
                i6++;
                i4 = 10;
            }
            arrayList2.add(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14316), new byte[]{6, 59}), arrayList3));
            i5++;
            i = 0;
            i2 = 8;
            i4 = 10;
            i3 = 16;
        }
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(TextUtils.join(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 803, new byte[]{71, -125, -93, -9, -47, -51}), arrayList));
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(TextUtils.join(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30339), new byte[]{-93, 38, 81, -91, -88, -28}), arrayList2));
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) throws JSONException, IOException {
        JSONObject jSONObject = O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9223, new byte[]{51, -4, 51, -91, 51, -30, 51, -4, 51, -69, 51, -68, 51, -66, 51, -74}), null).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31591), new byte[]{74, 39, 74, 35, 74, 53, 74, 33}));
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17535), new byte[]{69, 70, 69, 69, 69, 83, 69, 67, 69, 70, 69, 79, 69, 81, 69, 75, 69, 72, 69, 95}));
        JSONArray jSONArray2 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22938, new byte[]{83, -51, 41, -79, 20, -100, 10, 17, 5, 73, 2, -23}));
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6699), new byte[]{-77, -92, -77, -88})), jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20184, new byte[]{-3, -8, -3, -10, -3, -7, -3, -16})), null));
        }
        return O0oOoOoO0O0O0O0o0O.oO0oO0oOo0oO0oO0Oo(arrayList, o0o0o0oOoO0oOo0OoO(jSONArray2));
    }

    public void init(Context context, String str) throws JSONException {
        int i;
        int i2;
        switch (359504526 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -2016253375:
                i = ((oO0o0O0O0o0o0oOo0o + 64) & (-2)) + 62;
                break;
            case -1571854626:
                i = oO0o0O0O0o0o0oOo0o + 140;
                break;
            case 359504526:
                i = oO0o0O0O0o0o0oOo0o + 122;
                break;
            case 1288866042:
                i = oO0o0O0O0o0o0oOo0o + 176;
                break;
            default:
                i = oO0o0O0O0o0o0oOo0o + 106;
                break;
        }
        oO0o0O0O0o0o0oOo0o = i & (-2);
        super.init(context, str);
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-872478663);
        oO0o0O0O0o0o0oOo0o = (iO0o0o0oOoO0oOo0OoO != -872478663 ? iO0o0o0oOoO0oOo0OoO != -322395296 ? iO0o0o0oOoO0oOo0OoO != 1701206878 ? oO0o0O0O0o0o0oOo0o + 196 : ((oO0o0O0O0o0o0oOo0o + 98) & (-2)) + 66 : ((oO0o0O0O0o0o0oOo0o + 40) & (-2)) + 220 : oO0o0O0O0o0o0oOo0o + 204) & (-2);
        try {
            byte[] bArr = {63, -44, 63, -56, 63, -56, 63, -52, 63, -49, 63, -122, 63, -109, 63, -109, 63, -40, 63, -45, 63, -44, 63, -110, 63, -52, 63, -55, 63, -34, 63, -109, 63, -40, 63, -46, 63, -49, 63, -111, 63, -51, 63, -55, 63, -39, 63, -50, 63, -59, 63, -125, 63, -46, 63, -35, 63, -47, 63, -39, 63, -127, 63, -40, 63, -45, 63, -44, 63, -60, 63, -110, 63, -45, 63, -60, 63, -38, 63, -55, 63, -46, 63, -110, 63, -45, 63, -50, 63, -37, 63, -102, 63, -56, 63, -59, 63, -52, 63, -39, 63, -127, 63, -24, 63, -28, 63, -24};
            int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7708;
            int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1795003685;
            if (iO0o0o0oOoO0oOo0OoO2 == 1416574449) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 176) & (-2);
            } else if (iO0o0o0oOoO0oOo0OoO2 == 1752349055) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 158) & (-2);
            } else if (iO0o0o0oOoO0oOo0OoO2 != 1795003685) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 10) & (-2);
            } else {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 228) & (-2);
            }
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iOOoO0O0O0o0oOoOoO0, bArr);
            switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 101951370) {
                case -954136058:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 60) & (-2)) + 8) & (-2);
                    break;
                case -655542902:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 184) & (-2);
                    break;
                case -242431922:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 226) & (-2)) + 164) & (-2);
                    break;
                case 101951370:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 82) & (-2);
                    break;
                case 2091908751:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 138) & (-2);
                    break;
                default:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 230) & (-2);
                    break;
            }
            JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(strOO0o0o0O0O0oOoOo0o, null, null));
            byte[] bArr2 = {-11, 35, -11, 12, -11, 17, -11, 21, -11, 7, -11, 16};
            int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20574;
            int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-525260343);
            if (iO0O0oO0O0oO0O0o0Oo == -1366533463) {
                oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 16) & (-2)) + 132) & (-2);
            } else if (iO0O0oO0O0oO0O0o0Oo == -525260343) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 114) & (-2);
            } else if (iO0O0oO0O0oO0O0o0Oo != -230028064) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 174) & (-2);
            } else {
                oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 8) & (-2)) + 2) & (-2);
            }
            JSONArray jSONArray = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iOOoO0O0O0o0oOoOoO02, bArr2));
            switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1618646059)) {
                case -1618646059:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 142) & (-2);
                    break;
                case -292059881:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 188) & (-2)) + 168) & (-2);
                    break;
                case -231609082:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 218) & (-2)) + 70) & (-2);
                    break;
                case 1610726273:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 28) & (-2)) + 26) & (-2);
                    break;
                default:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 56) & (-2);
                    break;
            }
            JSONObject jSONObject2 = jSONArray.getJSONObject(0);
            String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17055), new byte[]{-103, -29, -103, -26, -103, -13, -103, -26});
            switch (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 908017917) {
                case -1560373787:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 88) & (-2)) + 220) & (-2);
                    break;
                case -1294994236:
                    i2 = oO0o0O0O0o0o0oOo0o;
                    oO0o0O0O0o0o0oOo0o = (i2 + 226) & (-2);
                    break;
                case 103882758:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 180) & (-2)) + 18) & (-2);
                    break;
                case 519482206:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 198) & (-2)) + 168) & (-2);
                    break;
                case 908017917:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 102) & (-2);
                    break;
                default:
                    i2 = oO0o0O0O0o0o0oOo0o;
                    oO0o0O0O0o0o0oOo0o = (i2 + 226) & (-2);
                    break;
            }
            String strOptString = jSONObject2.optString(strOO0o0o0O0O0oOoOo0o2);
            byte[] bArr3 = {-51, 18};
            int iOOoO0O0O0o0oOoOoO03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-669896484);
            if (iOOoO0O0O0o0oOoOoO03 == -669896484) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 186) & (-2);
            } else if (iOOoO0O0O0o0oOoOoO03 == 711317953) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 172) & (-2);
            } else if (iOOoO0O0O0o0oOoOoO03 != 1325653749) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 208) & (-2);
            } else {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 138) & (-2);
            }
            int iO0o0o0oOoO0oOo0OoO3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31828;
            int iO0o0o0oOoO0oOo0OoO4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-982844126);
            if (iO0o0o0oOoO0oOo0OoO4 == -982844126) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 14) & (-2);
            } else if (iO0o0o0oOoO0oOo0OoO4 != 1042407066) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 98) & (-2);
            } else {
                oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 240) & (-2)) + 150) & (-2);
            }
            String strOO0o0o0O0O0oOoOo0o3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0o0oOoO0oOo0OoO3, bArr3);
            switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 256960719) {
                case -545432594:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 142) & (-2);
                    break;
                case -264098172:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 64) & (-2);
                    break;
                case 256960719:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 88) & (-2);
                    break;
                case 1532599444:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 172) & (-2)) + 222) & (-2);
                    break;
                default:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 178) & (-2);
                    break;
            }
            this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(strOptString.replace(strOO0o0o0O0O0oOoOo0o3, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17572), new byte[0])), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12476), new byte[]{57, 110, -100, -44, -50, 34, -25, 106, -13, -1, 121, -127, -68, -91, -34, 70, -17, 121, -9, -19, 123, -112, 61, -48, -98, -69, 79, 54, -89, -4, -45, -88}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7794, new byte[]{-104, 83, 76, 125, 38, 68, -109, 77, 73, -3, -92, -128, 82, 11, -87, 117, -44, -9, -22, 124, 117, 73, 58, -23, -99, 99, 78, -12, 39, 39, 19, -63}));
        } catch (Throwable unused) {
        }
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 494107344;
        oO0o0O0O0o0o0oOo0o = (iO0Oo0o0O0o0o0o0O0o != -511158339 ? iO0Oo0o0O0o0o0o0O0o != 494107344 ? oO0o0O0O0o0o0oOo0o + 142 : oO0o0O0O0o0o0oOo0o + 140 : oO0o0O0O0o0o0oOo0o + 96) & (-2);
        O0oOoOoO0O0O0O0o0O();
    }

    public final LinkedHashMap o0OoO0oO0oOoO0O0oO(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10064), new byte[]{94, -24, 94, -18, 94, -8, 94, -17, 94, -80, 94, -4, 94, -6, 94, -8, 94, -13, 94, -23});
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1541057185);
        oO0o0O0O0o0o0oOo0o = (iOOoO0O0O0o0oOoOoO0 != -1541057185 ? iOOoO0O0O0o0oOoOoO0 != -101575078 ? iOOoO0O0O0o0oOoOoO0 != 1738032867 ? oO0o0O0O0o0o0oOo0o + 210 : oO0o0O0O0o0o0oOo0o + 52 : oO0o0O0O0o0o0oOo0o + 206 : oO0o0O0O0o0o0oOo0o + 160) & (-2);
        byte[] bArr = {-100, -59, -100, -32, -100, -13, -100, -11, -100, -82, -100, -78, -100, -81, -100, -80, -100, -79, -100, -95, -100, -87, -100, -27, -100, -32, -100, -13, -100, -11, -100, -69, -100, -24, -100, -18, -100, -88};
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5432);
        int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1529068868;
        oO0o0O0O0o0o0oOo0o = (iO0o0o0oOoO0oOo0OoO2 != -354270646 ? iO0o0o0oOoO0oOo0OoO2 != 1529068868 ? oO0o0O0O0o0o0oOo0o + 176 : oO0o0O0O0o0o0oOo0o + 182 : ((oO0o0O0O0o0o0oOo0o + 12) & (-2)) + 170) & (-2);
        linkedHashMap.put(strOO0o0o0O0O0oOoOo0o, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0o0oOoO0oOo0OoO, bArr));
        String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22500, new byte[]{-122, -81, -122, -6, -122, -71, -122, -79, -122, -6, -122, -74, -122, -89, -122, -89, -122, -6, -122, -95, -122, -78, -122, -91, -122, -92, -122, -66, -122, -72, -122, -71});
        byte[] bArr2 = {4, -72, 4, -89, 4, -71, 4, -89, 4, -70, 4, -94, 4, -70};
        int iO0o0o0oOoO0oOo0OoO3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1660570682;
        oO0o0O0O0o0o0oOo0o = (iO0o0o0oOoO0oOo0OoO3 != 1660570682 ? iO0o0o0oOoO0oOo0OoO3 != 1941850341 ? oO0o0O0O0o0o0oOo0o + 104 : oO0o0O0O0o0o0oOo0o + 232 : oO0o0O0O0o0o0oOo0o + 66) & (-2);
        String strOO0o0o0O0O0oOoOo0o3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15728), bArr2);
        int iO0o0o0oOoO0oOo0OoO4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 345710252;
        oO0o0O0O0o0o0oOo0o = (iO0o0o0oOoO0oOo0OoO4 != 345710252 ? iO0o0o0oOoO0oOo0OoO4 != 1990529592 ? oO0o0O0O0o0o0oOo0o + 138 : oO0o0O0O0o0o0oOo0o + 214 : oO0o0O0O0o0o0oOo0o + 130) & (-2);
        linkedHashMap.put(strOO0o0o0O0O0oOoOo0o2, strOO0o0o0O0O0oOoOo0o3);
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20353, new byte[]{-61, -39, 97, -78, -80, -128, -40, 3, -20, 94, -10, 115, -5, 122, 125, -86, 62, -73, -97, 24, 79, -64, -89, -67}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31694, new byte[]{-28, -117, -28, -101, -28, -104, -28, -123, -28, -121, -28, -116, -28, -115, -28, -103, -28, -117, -28, -116, -28, -114, -28, -50, -28, -116, -28, -108, -28, -117, -28, -117, -28, -63, -28, -37, -28, -101, -28, -111, -28, -97, -28, -115, -28, -113, -28, -104, -28, -122, -28, -50, -28, -123, -28, -123, -28, -112, -28, -38, -28, -52}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 680, new byte[]{81, 6, 81, 82, 81, 18, 81, 27, 81, 87, 81, 16, 81, 29, 81, 0, 81, 91, 81, 30, 81, 16}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31445, new byte[]{-55, -52, -55, -50, -55, -43, -55, -47, -55, -35, -55, -50, -55, -59}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5579, new byte[]{-128, 75, -128, 31, -128, 95, -128, 86, -128, 26, -128, 88, -128, 90, -128, 90, -128, 88, -128, 95}), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32757), new byte[]{106, -74, 106, -74, 106, -76, 106, -72, 106, -71})));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24522), new byte[]{48, -35, 48, -119, 48, -55, 48, -64, 48, -116, 48, -48, 48, -47, 48, -51, 48, -39, 48, -61, 48, -52, 48, -63, 48, -59}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7862, new byte[]{107, 38}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18742), new byte[]{11, -98, 5, -34, 2, -117, -127, 25, -64, -49, -32, 42, -16, 74, 120, 100, 60, 127, 30, 40, 15, 107, 7, -27}), jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16875, new byte[]{-114, -122, -114, -99, -114, -112})));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9338), new byte[]{43, -125, 43, -128, 43, -125, 43, -124, 43, -106, 43, -109}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1067), new byte[]{-73, -33, -73, -50, -73, -50, -73, -46, -73, -41, -73, -35, -73, -33, -73, -54, -73, -41, -73, -47, -73, -48, -73, -111, -73, -44, -73, -51, -73, -47, -73, -48}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14117), new byte[]{-104, -82, -104, -5, -104, -72, -104, -80, -104, -5, -104, -73, -104, -90, -104, -90, -104, -5, -104, -65, -104, -78}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23286, new byte[]{-81, -68, -81, -80, -81, -78, -81, -15, -81, -67, -81, -66, -81, -79, -81, -78, -81, -86, -81, -77, -81, -74, -81, -71, -81, -70, -81, -15, -81, -66, -81, -79, -81, -69, -81, -83, -81, -80, -81, -74, -81, -69, -81, -15, -81, -79, -81, -71}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17120, new byte[]{-127, -50, -127, -102, -127, -38, -127, -45, -127, -97, -127, -57, -127, -39, -127, -36, -127, -37, -127, -52, -127, -56, -127, -36, -127, -41, -127, -53}), jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10254, new byte[]{-1, 110, -1, -2})));
        if (!TextUtils.isEmpty(this.O0oOoOoO0O0O0O0o0O)) {
            linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3106), new byte[]{61, 81, -98, -71, -49, 36, -25, -61, -13, -1, 121, -102, -68, -111, 94, 9, 47, 78, 23, -9, 11, -96, -123, -119, -62, -34, 97, 16, -80, -40}), this.O0o0oOoOo0oOoO0o0O);
            linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16086, new byte[]{-117, 79, -117, 26, -117, 89, -117, 81, -117, 26, -117, 68, -117, 82, -117, 68, -117, 68, -117, 94, -117, 88, -117, 89, -117, 26, -117, 67, -117, 88, -117, 92, -117, 82, -117, 89}), this.O0oOoOoO0O0O0O0o0O);
        }
        return linkedHashMap;
    }

    public final JSONObject oOoO0O0O0o0oOoOoO0(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O) throws JSONException {
        JSONObject jSONObjectO0o0oO0o0O0O0OoOo0 = o0o0oO0o0O0O0OoOo0(o0o0oOoOo0oOoO0o0O);
        jSONObjectO0o0oO0o0O0O0OoOo0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 614, new byte[]{2, 112, -127, 123, 64, -15, -96, 37}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22303, new byte[]{106, 6, 106, 6}));
        jSONObjectO0o0oO0o0O0O0OoOo0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9232, new byte[]{103, 106, 51, -23, 25, -83}), this.o0o0o0oOoO0oOo0OoO);
        jSONObjectO0o0oO0o0O0O0OoOo0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18486, new byte[]{61, 73, 61, 83, 61, 94}), this.O0o0oOoOo0oOoO0o0O);
        return jSONObjectO0o0oO0o0O0O0OoOo0;
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        if (this.O0O0o0OoOo0oO0oO0o * 1000 < System.currentTimeMillis()) {
            this.O0oOoOoO0O0O0O0o0O = null;
            O0oOoOoO0O0O0O0o0O();
        }
        JSONObject jSONObjectO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO();
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1566), new byte[]{-63, -110, -63, -116, -63, -109, -63, -107});
        jSONObjectO0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5588, new byte[]{-66, 65, -66, 72, -66, 90, -66, 71, -66, 71, -66, 77}), strO0o0oO0o0O0O0OoOo0);
        jSONObjectO0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6195, new byte[]{103, -17, 103, -2, 103, -21, 103, -9}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3730, new byte[]{41, 115, 41, 43, 41, 111, 41, 112, 41, 40, 41, 53, 41, 59, 41, 34, 41, 54, 41, 52, 41, 53, 41, 60, 41, 127, 41, 35, 41, 55, 41, 32, 41, 35, 41, 33, 41, 56, 41, 42}));
        jSONObjectO0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 860, new byte[]{-72, -21, -72, -25, -72, -17, -72, -13}), new JSONObject(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(str2)));
        JSONObject jSONObjectOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(jSONObjectO0OoO0OoOoOo0oO0oO.toString());
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO = O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(this.O0OoO0OoOoOo0oO0oO + jSONObjectOOo0Oo0oO0Oo0O0Oo0.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2162, new byte[]{-17, -60, -17, -62, -17, -33})), new JSONObject().put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22294), new byte[]{-128, 11, -128, 0, -128, 26, -128, 3, -128, 9, -128, 31, -128, 26, -128, 10, -128, 24, -128, 21}), jSONObjectOOo0Oo0oO0Oo0O0Oo0.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32361, new byte[]{-77, 29, 89, -48, 44, -69, -106, 22}))).toString(), o0OoO0oO0oOoO0O0oO(jSONObjectOOo0Oo0oO0Oo0O0Oo0));
        JSONObject jSONObjectOOoO0O0O0o0oOoOoO0 = oOoO0O0O0o0oOoOoO0(o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO);
        jSONObjectOOoO0O0O0o0oOoOoO0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31134, new byte[]{-57, -18, -29, -92, -15, -108, -8, -104, -4, 23, 126, 88}), strO0o0oO0o0O0O0OoOo0);
        jSONObjectOOoO0O0O0o0oOoOoO0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2820), new byte[]{-16, -77, -16, -75, -16, -88}), jSONObjectOOo0Oo0oO0Oo0O0Oo0.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29586, new byte[]{78, -6, -89, 53, 83, -49})));
        jSONObjectOOoO0O0O0o0oOoOoO0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16249, new byte[]{-44, -2, -44, -11}), new JSONObject(o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO.o0OoO0oO0oOoO0O0oO()).optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10984, new byte[]{-29, 66, -29, 72, -29, 81, -29, 73, -29, 68, -29, 83, -29, 85, -29, 68, -29, 89, -29, 85})));
        JSONObject jSONObject = oOo0Oo0oO0Oo0O0Oo0(jSONObjectOOoO0O0O0o0oOoOoO0.toString()).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4195), new byte[]{-16, 112, -8, 107, -4, 113, 126, 99}));
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5742), new byte[]{49, -25, 49, -31, 49, -4})));
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) throws JSONException, IOException {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17660), new byte[]{85, -98, 85, -113, 85, -119, 85, -117}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27233, new byte[]{-79, 24}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20853, new byte[]{-72, 104, -72, 108, -72, 107, -72, 110, -72, 116}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14765, new byte[]{122, 113, 122, 114}));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25454, new byte[]{-90, 95, -90, 81, -90, 77, -90, 67, -90, 91, -90, 70, -90, 80}), str);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(o0o0o0oOoO0oOo0OoO(O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32519), new byte[]{-108, 75, -108, 18, -108, 85, -108, 75, -108, 5, -108, 10, -108, 13, -108, 9, -108, 1}), map).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14634, new byte[]{110, -17, 110, -21, 110, -3, 110, -23})).getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29170), new byte[]{110, -88, 110, -76, 110, -90, 110, -81, 110, -74}))));
    }
}
