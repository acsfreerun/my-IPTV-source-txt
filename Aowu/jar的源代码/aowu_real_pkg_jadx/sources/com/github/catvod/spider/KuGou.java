package com.github.catvod.spider;

import android.content.Context;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class KuGou extends Spider {
    public static final O0OoO0OoOoOo0oO0oO O0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO;
    public static int o0o0o0oOoO0oOo0OoO = 1425678434;
    public JSONObject O0OoO0OoOoOo0oO0oO;
    public final O0O0o0OoOo0oO0oO0o O0o0oOoOo0oOoO0o0O = O0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0(1.433f);

    public static JSONObject O0O0o0OoOo0oO0oO0o(int i, int i2) throws JSONException {
        JSONObject jSONObjectO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO();
        jSONObjectO0o0o0oOoO0oOo0OoO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7783, new byte[]{-55, -73, -55, -90, -55, -96, -55, -94}), i);
        jSONObjectO0o0o0oOoO0oOo0OoO.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16215, new byte[]{-110, -119, -110, -110, -110, -126, -110, -100}), i2);
        return jSONObjectO0o0o0oOoO0oOo0OoO;
    }

    public static JSONArray O0OoO0OoOoOo0oO0oO(int i, String str) throws JSONException {
        JSONObject jSONObjectO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(i, 20);
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 679, new byte[]{85, 95, 85, 82, 85, 92, 85, 75, 85, 83, 85, 97, 85, 87, 85, 90}), str.replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11038), new byte[]{-20, -7, -20, -11, -20, -8, -20, -18, -20, -15, -20, -62}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3062), new byte[0])));
        return O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29121, new byte[]{-22, -111, -22, -56, -22, -116, -22, -111, -22, -33, -22, -46, -22, -36, -22, -53, -22, -45, -22, -111, -22, -41, -22, -48, -22, -40, -22, -47}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26202), new byte[]{41, 53, 41, 40, 41, 42, 41, 34, 41, 49}), jSONObjectO0O0o0OoOo0oO0oO0o);
    }

    public static String O0o0oOoOo0oOoO0o0O(String str) throws JSONException {
        try {
            JSONObject jSONObjectO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO();
            jSONObjectO0o0o0oOoO0oOo0OoO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32757), new byte[]{112, -28, 112, -8, 112, -7, 112, -16, 112, -56, 112, -2, 112, -13}), str);
            String strOptString = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6577), new byte[]{-98, 119, -98, 107, -98, 107, -98, 111, -98, 108, -98, 37, -98, 48, -98, 48, -98, 107, -98, 119, -98, 118, -98, 109, -98, 123, -98, 108, -98, 108, -98, 112, -98, 49, -98, 116, -98, 106, -98, 120, -98, 112, -98, 106, -98, 49, -98, 124, -98, 112, -98, 114, -98, 48, -98, 105, -98, 45, -98, 48, -98, 108, -98, 112, -98, 113, -98, 120, -98, 48, -98, 126, -98, 124, -98, 124, -98, 112, -98, 114, -98, 111, -98, 126, -98, 113, -98, 102}), jSONObjectO0o0o0oOoO0oOo0OoO.toString(), oO0O0O0O0oOoO0O0Oo(jSONObjectO0o0o0oOoO0oOo0OoO)).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22177, new byte[]{13, -12, 13, -15, 13, -28, 13, -15})).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5714, new byte[]{60, 107, -98, 102, 79, 97, 39, -18, -109, -83, 73, -112, -92, -111, -46, 22, 105, 69})).optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12221), new byte[]{-80, 30, -80, 28, -80, 28, -80, 16, -80, 18, -80, 15, -80, 30, -80, 17, -80, 6, -80, 32, -80, 22, -80, 27}));
            if (strOptString.isEmpty()) {
                return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32339, new byte[0]);
            }
            JSONObject jSONObjectO0o0o0oOoO0oOo0OoO2 = o0o0o0oOoO0oOo0OoO();
            jSONObjectO0o0o0oOoO0oOo0OoO2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11826), new byte[]{-68, 98, -34, 98, -17, 99, 119, -17, 59, -83, 29, -112, -114, -111, -57, 22, 99, -59, -79, -127, 88, -122, 44, 19}), strOptString);
            JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12687), new byte[]{-116, -85, -58, 21, 99, 68, -79, -24, -40, -65, 108, 92, 54, 28, 27, 54, 13, -8, 6, -82, -125, 10, 65, -61, 32, -68, -112, 31, -56, 69, 100, 116, 50, 35, -103, 109, -52, -10, -26, 38, -13, 79, -7, -27, 124, -26, -66, 7, 95, 93, -81, -12, 87, -29, 43, -112, 21, -63, 10, -42, -123, 29, -62, -35, -31, 60, -16, -64, 120, 58, 60, 91, -98, 116, 79, 100, -89, -4, 83, -19, 41, -108, 20, -126, -118, 20}), jSONObjectO0o0o0oOoO0oOo0OoO2.toString(), oO0O0O0O0oOoO0O0Oo(jSONObjectO0o0o0oOoO0oOo0OoO2)).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26341, new byte[]{-77, 69, 89, -15, 44, -68, -106, 5}));
            if (jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16344, new byte[]{-106, 90, -106, 88, -106, 88, -106, 84, -106, 86, -106, 75, -106, 90, -106, 85, -106, 66, -106, 100, -106, 78, -106, 73, -106, 87})).isEmpty()) {
                return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26086), new byte[0]);
            }
            String str2 = Proxy.getProxyUrlDo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29439, new byte[]{-107, -51, -107, -13, -107, -63, -107, -23, -107, -13})) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32410, new byte[]{73, -110, 73, -36, 73, -46, 73, -118}) + strOptString + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4185), new byte[]{93, -115, 93, -34, 93, -48, 93, -40, 93, -54, 93, -109, 93, -52});
            O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
            o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26486, new byte[]{-120, 10, -120, 9, -120, 10, -120, 7, -120, 2, -120, 30, -120, 12, -120, 2, -120, 26, -120, 61, -120, 20, -120, 18, -120, 11})));
            o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(Collections.singletonMap(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23834), new byte[]{-120, 106, -120, 76, -120, 90, -120, 77, -120, 18, -120, 126, -120, 88, -120, 90, -120, 81, -120, 75}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5391), new byte[]{-12, -38, -12, -92, -12, -108, -12, -102, -12, -108, -12, -105})));
            o0oOoOoO0O0O0O0o0O.oO0O0O0O0oOoO0O0Oo(str2);
            return o0oOoOoO0O0O0O0o0O.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15806, new byte[0]);
        }
    }

    public static JSONArray O0oOo0OoOo0o0o0o0o(int i, String str) throws JSONException {
        JSONObject jSONObjectO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(i, 50);
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8705, new byte[]{35, -3, 35, -14, 35, -19, 35, -30, 35, -3, 35, -31, 35, -12}), str);
        return O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30680), new byte[]{-10, -122, -5, 34, -3, -104, 126, -6, 63, 25, 31, -48, -113, -69, -57, -97, 99, -107, 49, -109, -104, -46, 76, 13, -90, 80, 83, 113, -87, -24}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29527, new byte[]{-117, -98, 69, -103, 34, -107, -111, 26, 72, -51}), jSONObjectO0O0o0OoOo0oO0oO0o);
    }

    public static JSONArray O0oOoOoO0O0O0O0o0O(String str, String str2, JSONObject jSONObject) {
        return new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4197, new byte[]{-39, -2, -39, -29, -39, -32, -39, -27, -39, -31, -39, -87, -39, -65, -39, -66, -39, -22, -39, -9, -39, -11, -39, -17, -39, -2, -39, -24, -39, -21, -39, -10, -39, -88, -39, -20, -39, -15, -39, -30, -39, -19, -39, -10, -39, -82, -39, -30, -39, -31, -39, -30}).concat(str), jSONObject.toString(), oO0O0O0O0oOoO0O0Oo(jSONObject)).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20966), new byte[]{102, -15, 102, -11, 102, -29, 102, -9})).getJSONArray(str2);
    }

    public static JSONArray OoO0oOoO0O0Oo0oO0o(int i, String str) throws JSONException {
        JSONObject jSONObjectO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(i, 20);
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9605, new byte[]{54, 33, 54, 59, 54, 60, 54, 53, 54, 55, 54, 32, 54, 13, 54, 59, 54, 54}), str.replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7568, new byte[]{62, 11, 62, 16, 62, 20, 62, 28, 62, 25, 62, 15, 62, 33}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19706, new byte[0])));
        return O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9033, new byte[]{-78, -13, -78, -85, -78, -20, -78, -16, -78, -85, -78, -80, -78, -76, -78, -68, -78, -79, -78, -89, -78, -7, -78, -70, -78, -90}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23336), new byte[]{-14, 96, -14, 123, -14, 126}), jSONObjectO0O0o0OoOo0oO0oO0o);
    }

    public static JSONArray o0Oo0o0O0o0o0o0O0o(int i, String str) throws JSONException {
        JSONObject jSONObjectO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(i, 50);
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22416, new byte[]{-34, -34, 111, 58, 55, -38, 27, -118, 13, -125, 6, -111}), str.replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25481, new byte[]{114, -23, 114, -13, 114, -17, 114, -63}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5366, new byte[0])));
        return O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19963, new byte[]{56, -86, 28, 52, 14, 19, 7, 63, 3, -4, -127, -85, -64, -110, -32, 94, 112, 75, 56, 115, 28, 96, 14, 96}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11131, new byte[]{-117, -48, 69, -66, -94, -122, 81, 19, 40, -55}), jSONObjectO0O0o0OoOo0oO0oO0o);
    }

    public static JSONArray o0OoO0o0Oo0o0o0OoO() throws JSONException {
        JSONObject jSONObjectO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO();
        jSONObjectO0o0o0oOoO0oOo0OoO.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17513, new byte[]{-82, 38, 87, 67, -85, -29, -43, -84, -22, -69, 117, 27, -70, -35}), 3);
        return O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19439), new byte[]{81, -90, 40, -78, -108, 80, -54, 30, 101, 121, -78, -5, 89, 35, -84, -48, 86, 62, -85, 69, 85, -15, -86, -27, -43, 23, -22, -41, -11, 58, 122, -61, -67, 59, -34, -58, -17, 48, 119, -60, 59, -79, 29, -59, 14, -106, -121, 27, 67, -49, 33, -70}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8905), new byte[]{85, 98, 85, 126, 85, 127, 85, 118, 85, 98}), jSONObjectO0o0o0oOoO0oOo0OoO);
    }

    public static String o0OoO0oO0oOoO0O0oO(long j) {
        return j < 10000 ? String.valueOf(j) : j < 100000000 ? String.format(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6898, new byte[]{-102, 115, -51, 5, -26, -92, 115, 44, -9, -94}), Double.valueOf(j / 10000.0d)).replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2843), new byte[]{-62, -15, -62, -18}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17215, new byte[0])) : String.format(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3377, new byte[]{118, -110, 118, -103, 118, -122, 118, -47, 56, 8}), Double.valueOf(j / 1.0E8d)).replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26868), new byte[]{93, 10, 46, -94}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7950), new byte[0]));
    }

    public static JSONArray o0OoOoOo0O0OoOoOo0(int i, String str) throws JSONException {
        JSONObject jSONObjectO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(i, 10);
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10435, new byte[]{-83, 34, -83, 33, -83, 55, -83, 39, -83, 34, -83, 43, -83, 53, -83, 63, -83, 22, -83, 33, -83, 47}), str.replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28670), new byte[]{104, -125, 104, -111, 104, -99, 104, -106, 104, -104, 104, -126, 104, -88}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26875, new byte[0])));
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20000, new byte[]{13, 28, 13, 1, 13, 31, 13, 24}), 3);
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26637, new byte[]{113, 125, 113, 103, 113, 99, 113, 127, 113, 126}), new JSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 315, new byte[]{110, -2, 110, -107, 110, -8})));
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12570, new byte[]{-25, -3, 115, -67, -71, -110, -36, -108}), new JSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14413), new byte[]{71, -5, 71, -112, 71, -3})));
        return O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31684, new byte[]{-100, -125, -50, 32, -25, 25, -13, -70, 121, -89, -68, -109, -34, 93, -17, 90, -9, -3, 123, -70, 61, -126, -98, -108, 79, 22, -89, -50, -45, -89, 105, -64, 52, -102, -102, 13}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4511), new byte[]{-48, 3, -48, 25, -48, 31}), jSONObjectO0O0o0OoOo0oO0oO0o);
    }

    public static String o0o0o0OoOo0o0oO0oO(JSONObject jSONObject) {
        int i;
        int i2;
        switch (1642682550 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1036205528:
                i = o0o0o0oOoO0oOo0OoO + 128;
                break;
            case 1358152323:
                i = o0o0o0oOoO0oOo0OoO + 182;
                break;
            case 1642682550:
                i = o0o0o0oOoO0oOo0OoO + 200;
                break;
            case 1761000352:
                i = o0o0o0oOoO0oOo0OoO + 240;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 36;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        String[] strArr = {com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31830), new byte[]{49, 80, 49, 93, 49, 83, 49, 68, 49, 92, 49, 110, 49, 88, 49, 92, 49, 86, 49, 110, 49, 93, 49, 80, 49, 67, 49, 86, 49, 84}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17339, new byte[]{127, -54, -65, -71, 95, -120, 47, -128, -105, -105, 75, -94, 37, -105, -110, -110, 73, 24, 36, -32, 18, 50, -119, 74, 68, -13, 34, 34, 17, 80, -120, -1}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-32001), new byte[]{-92, -87, -46, 8, 105, 80, -76, -20, 90, 33, 45, 121, 22, -6, -117, 36, 69, -61, 34, -115, 17, 26, -120, -39, 68, 59, -94, 65, 81, 122}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1837, new byte[]{94, -111, 94, -99, 94, -112, 94, -122, 94, -103, 94, -86, 94, -97, 94, -102, 94, -97})};
        int i3 = 0;
        while (i3 < 4) {
            String strOptString = jSONObject.optString(strArr[i3]);
            if (!strOptString.isEmpty()) {
                return strOptString;
            }
            i3++;
            if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                switch ((-1359820015) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -1561158286:
                        i2 = ((o0o0o0oOoO0oOo0OoO + 250) & (-2)) + 114;
                        break;
                    case -1359820015:
                        i2 = o0o0o0oOoO0oOo0OoO + 6;
                        break;
                    case 792640763:
                        i2 = o0o0o0oOoO0oOo0OoO + 118;
                        break;
                    case 1222020533:
                        i2 = ((o0o0o0oOoO0oOo0OoO + 36) & (-2)) + 186;
                        break;
                    default:
                        i2 = o0o0o0oOoO0oOo0OoO + 100;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i2 & (-2);
            }
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6372), new byte[0]);
    }

    public static JSONObject o0o0o0oOoO0oOo0OoO() {
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1078924635;
        o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo != -681378702 ? iO0O0oO0O0oO0O0o0Oo != 1078924635 ? o0o0o0oOoO0oOo0OoO + 126 : o0o0o0oOoO0oOo0OoO + 180 : o0o0o0oOoO0oOo0OoO + 110) & (-2);
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 568012022;
        o0o0o0oOoO0oOo0OoO = (iOOoO0O0O0o0oOoOoO0 != -1840643694 ? iOOoO0O0O0o0oOoOoO0 != 568012022 ? o0o0o0oOoO0oOo0OoO + 98 : o0o0o0oOoO0oOo0OoO + 128 : ((o0o0o0oOoO0oOo0OoO + 158) & (-2)) + 4) & (-2);
        return O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO();
    }

    public static JSONArray o0o0oO0o0O0O0OoOo0(int i, String str) throws JSONException {
        JSONObject jSONObjectO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(i, 50);
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29548, new byte[]{-88, 41, -88, 52, -88, 58, -88, 35, -88, 49, -88, 53, -88, 44, -88, 42, -88, 14, -88, 57, -88, 55}), str.replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23689, new byte[]{66, 93, 33, 122, -112, -22, 72, 60, 36, 78, -110, 120, -55, 123, -28, -16, -14, 29}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7915, new byte[0])));
        return O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7720), new byte[]{-73, -88, -73, -15, -73, -75, -73, -88, -73, -9, -73, -21, -73, -26, -73, -2, -73, -21, -73, -18, -73, -12, -73, -13, -73, -88, -73, -12, -73, -24, -73, -23, -73, -32}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24638), new byte[]{-3, 18, -3, 14, -3, 15, -3, 6, -3, 18}), jSONObjectO0O0o0OoOo0oO0oO0o);
    }

    public static HashMap oO0O0O0O0oOoO0O0Oo(JSONObject jSONObject) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        switch (766897216 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -156357946:
                i = o0o0o0oOoO0oOo0OoO + 16;
                i2 = (i & (-2)) + 4;
                break;
            case 766897216:
                i2 = o0o0o0oOoO0oOo0OoO + 236;
                break;
            case 1522442940:
                i2 = o0o0o0oOoO0oOo0OoO + 134;
                break;
            case 1768847996:
                i = o0o0o0oOoO0oOo0OoO + 176;
                i2 = (i & (-2)) + 4;
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 244;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i2 & (-2);
        switch ((-316667449) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1764483258:
                i3 = (o0o0o0oOoO0oOo0OoO + 32) & (-2);
                i5 = i3 + 46;
                break;
            case -1492070718:
                i4 = (o0o0o0oOoO0oOo0OoO + 138) & (-2);
                i5 = i4 + 146;
                break;
            case -1462434194:
                i4 = o0o0o0oOoO0oOo0OoO;
                i5 = i4 + 146;
                break;
            case -316667449:
                i5 = o0o0o0oOoO0oOo0OoO + 10;
                break;
            case 1031940333:
                i5 = o0o0o0oOoO0oOo0OoO + 28;
                break;
            default:
                i3 = o0o0o0oOoO0oOo0OoO;
                i5 = i3 + 46;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i5 & (-2);
        O0oOoOoO0O0O0O0o0O.getClass();
        return O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO(jSONObject);
    }

    public static JSONArray oO0o0o0O0O0oOoOo0o(int i, String str) throws JSONException {
        JSONObject jSONObjectO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(i, 50);
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15907), new byte[]{-121, -2, -121, -27, -121, -31, -121, -23, -121, -20, -121, -6, -121, -44, -121, -29, -121, -31}), str.replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17083), new byte[]{-127, 89, 64, -4, 32, 36, -112, 66, -56, 119, 100, 123, 50, 91}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15759), new byte[0])));
        return O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17199), new byte[]{-8, 27, -8, 66, -8, 6, -8, 27, -8, 71, -8, 93, -8, 90, -8, 83, -8, 81, -8, 70, -8, 27, -8, 71, -8, 91, -8, 90, -8, 83}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29712), new byte[]{-105, 71, -105, 90, -105, 88, -105, 80, -105, 67}), jSONObjectO0O0o0OoOo0oO0oO0o);
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(long j) {
        int i;
        if (j < 1) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31441, new byte[0]);
        }
        long j2 = j / 1000;
        long j3 = j2 / 60;
        long j4 = j2 % 60;
        switch (1878377761 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -624588427:
                i = o0o0o0oOoO0oOo0OoO + 250;
                break;
            case -450854471:
                i = o0o0o0oOoO0oOo0OoO + 86;
                break;
            case -139233793:
                i = ((o0o0o0oOoO0oOo0OoO + 248) & (-2)) + 198;
                break;
            case -88085002:
                i = ((o0o0o0oOoO0oOo0OoO + 150) & (-2)) + 202;
                break;
            case 1878377761:
                i = o0o0o0oOoO0oOo0OoO + 242;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 176;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        byte[] bArr = {-125, -8, -63, -34, -32, -59, -16, 31, -8, 7, 124, 59, 62, 63, -97, 53, 79, -25};
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18754;
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 110862267;
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != 110862267 ? iO0o0oOoOo0oOoO0o0O != 141867624 ? o0o0o0oOoO0oOo0OoO + 108 : ((o0o0o0oOoO0oOo0OoO + 140) & (-2)) + 180 : o0o0o0oOoO0oOo0OoO + 120) & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0O0oO0O0oO0O0o0Oo, bArr);
        Long lValueOf = Long.valueOf(j3);
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1643104462);
        o0o0o0oOoO0oOo0OoO = (iO0Oo0o0O0o0o0o0O0o != -1643104462 ? iO0Oo0o0O0o0o0o0O0o != -143479475 ? o0o0o0oOoO0oOo0OoO + 90 : o0o0o0oOoO0oOo0OoO + 186 : o0o0o0oOoO0oOo0OoO + 148) & (-2);
        return String.format(strOO0o0O0O0o0o0oOo0o, lValueOf, Long.valueOf(j4));
    }

    public static String oOoO0O0O0o0oOoOoO0(String str, String str2, String str3) {
        return str.isEmpty() ? com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3781, new byte[0]) : String.format(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27774, new byte[]{-119, 97, -119, 91, -119, 7, -119, 89, -119, 72, -119, 0, -119, 65, -119, 24, -119, 83, -119, 94, -119, 24, -119, 0, -119, 24, -119, 31, -119, 73, -119, 24, -119, 22, -119, 24, -119, 84, -119, 91, -119, 87, -119, 95, -119, 24, -119, 0, -119, 24, -119, 31, -119, 73, -119, 24, -119, 22, -119, 24, -119, 78, -119, 67, -119, 74, -119, 95, -119, 101, -119, 92, -119, 86, -119, 91, -119, 93, -119, 24, -119, 0, -119, 24, -119, 11, -119, 24, -119, 71, -119, 21, -119, 103, -119, 31, -119, 73, -119, 97, -119, 21, -119, 91, -119, 103}), str, str2, str3);
    }

    public static Object[] proxy(Map<String, String> map) throws JSONException {
        int iInflate;
        String str = map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17494), new byte[]{9, 40, 9, 37}));
        String str2 = map.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29512, new byte[]{20, -106, -118, 8, 69, 72, 34, -7}));
        if (str.isEmpty()) {
            return null;
        }
        JSONObject jSONObjectO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO();
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9555), new byte[]{102, -85, 102, -14, 102, -74, 102, -85, 102, -9, 102, -21, 102, -22, 102, -29, 102, -85, 102, -17, 102, -10, 102, -25});
        if (str2.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25500, new byte[]{-56, -7}))) {
            strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26263), new byte[]{-83, -24, -83, -79, -83, -11, -83, -24, -83, -90, -83, -92, -83, -92, -83, -88, -83, -86, -83, -73, -83, -90, -83, -87, -83, -66, -83, -24, -83, -85, -83, -66, -83, -75, -83, -82, -83, -92});
            jSONObjectO0o0o0oOoO0oOo0OoO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22556, new byte[]{121, 81, 121, 83, 121, 83, 121, 95, 121, 93, 121, 64, 121, 81, 121, 94, 121, 73, 121, 111, 121, 89, 121, 84}), str);
        } else {
            jSONObjectO0o0o0oOoO0oOo0OoO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6357, new byte[]{-85, 11, -85, 23, -85, 22, -85, 31, -85, 39, -85, 17, -85, 28}), str);
            jSONObjectO0o0o0oOoO0oOo0OoO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9953, new byte[]{-3, 65, -3, 69, -3, 81, -3, 92, -3, 89, -3, 68, -3, 73}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28188), new byte[]{-91, 103, -91, 97, -91, 119, -91, 121, -91, 116, -91, 112, -91, 96, -91, 119}));
        }
        byte[] bArrDecode = Base64.decode(new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5287, new byte[]{67, 122, 67, 102, 67, 102, 67, 98, 67, 97, 67, 40, 67, 61, 67, 61, 67, 102, 67, 122, 67, 123, 67, 96, 67, 118, 67, 97, 67, 97, 67, 125, 67, 60, 67, 121, 67, 103, 67, 117, 67, 125, 67, 103, 67, 60, 67, 113, 67, 125, 67, 127}).concat(strOO0o0o0O0O0oOoOo0o), jSONObjectO0o0o0oOoO0oOo0OoO.toString(), oO0O0O0O0oOoO0O0Oo(jSONObjectO0o0o0oOoO0oOo0OoO)).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27574, new byte[]{4, -42, 4, -46, 4, -60, 4, -48})).optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8939), new byte[]{-31, 14, -16, -56, 120, 42, -68, 69, -34, 117})), 2);
        if (bArrDecode.length <= 4) {
            return null;
        }
        int[] iArr = {64, 71, 97, 119, 94, 50, 116, 71, 81, 54, 49, 45, 206, 210, 110, 105};
        int length = bArrDecode.length - 4;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bArrDecode[i + 4] ^ iArr[i % 16]);
        }
        Inflater inflater = new Inflater();
        inflater.setInput(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[1024];
        while (!inflater.finished() && (iInflate = inflater.inflate(bArr2)) != 0) {
            byteArrayOutputStream.write(bArr2, 0, iInflate);
        }
        inflater.end();
        return new Object[]{200, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 387, new byte[]{4, 39, 4, 55, 4, 41, 4, 36, 4, 120, 4, 38, 4, 57, 4, 53, 4, 50, 4, 52}), new ByteArrayInputStream(byteArrayOutputStream.toByteArray())};
    }

    public String action(String str) {
        boolean zEquals = str.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17967, new byte[]{-23, 7, 116, -34, -70, 60, 93, 77, -82, -28}));
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = O0oOoOoO0O0O0O0o0O;
        if (zEquals) {
            o0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O();
        } else {
            o0OoO0OoOoOo0oO0oO.getClass();
            com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0oOoO0O0Oo0OoOo0o(new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o(o0OoO0OoOoOo0oO0oO), new com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O(12), false);
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7438, new byte[0]);
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException, NumberFormatException {
        int i;
        int i2;
        int i3;
        int i4 = Integer.parseInt(str2);
        boolean zEquals = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16258, new byte[]{56, 92, 56, 78, 56, 66, 56, 70, 56, 67, 56, 69, 56, 79, 56, 90}).equals(str);
        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.O0o0oOoOo0oOoO0o0O;
        int i5 = 0;
        if (zEquals) {
            if (i4 > 1) {
                return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7606), new byte[0]);
            }
            JSONObject jSONObjectO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO();
            JSONArray jSONArray = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1962, new byte[]{74, 81, 74, 77, 74, 77, 74, 73, 74, 74, 74, 3, 74, 22, 74, 22, 74, 77, 74, 81, 74, 80, 74, 75, 74, 93, 74, 74, 74, 74, 74, 86, 74, 23, 74, 82, 74, 76, 74, 94, 74, 86, 74, 76, 74, 23, 74, 90, 74, 86, 74, 84, 74, 22, 74, 79, 74, 11, 74, 22, 74, 77, 74, 86, 74, 73, 74, 22, 74, 85, 74, 80, 74, 74, 74, 77}), jSONObjectO0o0o0oOoO0oOo0OoO.toString(), oO0O0O0O0oOoO0O0Oo(jSONObjectO0o0o0oOoO0oOo0OoO)).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23795), new byte[]{69, -4, 69, -8, 69, -18, 69, -6})).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29109), new byte[]{-106, -7, 75, 61, -91, -56, -46, -90, -23, 25, -12, -57})).getJSONObject(0).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17635, new byte[]{-92, 116, 82, 111, 41, 112, 20, -13}));
            ArrayList arrayList = new ArrayList();
            while (i5 < jSONArray.length()) {
                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12283, new byte[]{-119, -109, -60, -100, 98, 9, -79, 99, -40, -16, 108, 46, -74, 74, -37, 118}));
                if (!strOptString.isEmpty()) {
                    oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11501, new byte[]{-98, 27, 79, 88, -89, -21, 83, -110}) + jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28340), new byte[]{-11, -55, -11, -45, -11, -49, -11, -31, -11, -48, -11, -36})), strOptString, jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24780), new byte[]{17, -2, 17, -13, 17, -9, 17, -14, 17, -13, 17, -28, 17, -55, 17, -29, 17, -28, 17, -6})));
                    oo0o0o0o0oooo0o0oo.O0oOo0OoOo0o0o0o0o();
                    oo0o0o0o0oooo0o0oo.oOoO0O0O0o0oOoOoO0(o0O0o0OoOo0oO0oO0o);
                    arrayList.add(oo0o0o0o0oooo0o0oo);
                } else if ((o0o0o0oOoO0oOo0OoO + 1) % 2 == 0) {
                    switch ((-772483064) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                        case -1445492229:
                            i3 = o0o0o0oOoO0oOo0OoO + 202;
                            break;
                        case -772483064:
                            i3 = o0o0o0oOoO0oOo0OoO + 12;
                            break;
                        case 91977357:
                            i3 = ((o0o0o0oOoO0oOo0OoO + 62) & (-2)) + 114;
                            break;
                        case 1854578814:
                            i3 = o0o0o0oOoO0oOo0OoO + 64;
                            break;
                        default:
                            i3 = o0o0o0oOoO0oOo0OoO + 56;
                            break;
                    }
                    o0o0o0oOoO0oOo0OoO = i3 & (-2);
                }
                i5++;
            }
            return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
        }
        if (str.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20128, new byte[]{23, -43, 23, -50, 23, -47, 23, -2}))) {
            return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oO0OoOoO0o0Oo0Oo0o(o0Oo0o0O0o0o0o0O0o(i4, str), str, i4));
        }
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17976), new byte[]{14, 27, 7, 93, 3, -12, -127, -86, -64, -125, 96, 1, 48, 74}).equals(str)) {
            JSONObject jSONObjectO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(i4, 30);
            jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11248, new byte[]{-46, 90, -46, 73, -46, 94, -46, 90}), 0);
            jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2602), new byte[]{-91, -121, -91, -127, -91, -123, -91, -103, -91, -125, -91, -118, -91, -124}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2792), new byte[0]));
            jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30787), new byte[]{27, 90, 27, 87, 27, 94, 27, 75}), 0);
            jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1483, new byte[]{-112, 127, -112, 115, -112, 127, -112, 119, -112, 72, -112, 127, -112, 113, -112, 103}), new JSONArray());
            JSONArray jSONArrayO0oOoOoO0O0O0O0o0O = O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24870, new byte[]{46, 24, 46, 64, 46, 7, 46, 27, 46, 64, 46, 91, 46, 95, 46, 87, 46, 90, 46, 76, 46, 18, 46, 80, 46, 82, 46, 73, 46, 77}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27002), new byte[]{87, -109, -85, -103, -43, -106, 106, -101, -75, 27, -38, -51, 109, 44}), jSONObjectO0O0o0OoOo0oO0oO0o);
            ArrayList arrayList2 = new ArrayList();
            while (i5 < jSONArrayO0oOoOoO0O0O0O0o0O.length()) {
                JSONObject jSONObject2 = jSONArrayO0oOoOoO0O0O0O0o0O.getJSONObject(i5);
                oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo2 = new oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25967), new byte[]{-58, -108, -29, 26, 113, -41, -72, -69, 92, 11, -82, 69, -41, 68}) + jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26938, new byte[]{30, 72, 30, 83, 30, 87, 30, 95, 30, 90, 30, 76, 30, 98, 30, 85, 30, 87})), jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32158), new byte[]{-71, -11, -36, -86, -18, 15, 119, 87, -69, -3, -35, -66, 110, -71, 55, 29, 27, -40, -115, -79, 70, -117})), jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20983), new byte[]{-60, -20, -30, 38, -15, 73, -8, -12, -4, 44, 126, 86, 63, 77, 31, -32, 15, -87, -121, -123})), jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24206), new byte[]{-93, -33, -93, -61, -93, -62, -93, -53, -93, -13, -93, -49, -93, -61, -93, -39, -93, -62, -93, -40})));
                oo0o0o0o0oooo0o0oo2.O0oOo0OoOo0o0o0o0o();
                oo0o0o0o0oooo0o0oo2.oOoO0O0O0o0oOoOoO0(new O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5632, new byte[]{110, 76, 55, 103, -101, -23, -51, -88}), Float.valueOf(1.0f)));
                arrayList2.add(oo0o0o0o0oooo0o0oo2);
                i5++;
            }
            return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList2);
        }
        if (!str.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8925), new byte[]{-41, 10, -21, -43, -11, -80, 122, -120, 61, 18, -98, -55, -49, 2}))) {
            if (str.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17957), new byte[]{-99, 17, 78, -36, -89, 57, -45, -43, -23, -70, -12, -126, -6, 6, -3, 78, 126, -62}))) {
                return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oO0OoOoO0o0Oo0Oo0o(o0o0oO0o0O0O0OoOo0(i4, str), str, i4));
            }
            if (str.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7620), new byte[]{102, 89, 102, 75, 102, 71, 102, 76, 102, 66, 102, 88, 102, 114}))) {
                return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(o0O0oO0O0oO0O0o0Oo(o0OoOoOo0O0OoOoOo0(i4, str), str, i4));
            }
            if (str.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16310, new byte[]{74, 52, 74, 57, 74, 55, 74, 32, 74, 56, 74, 10}))) {
                return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oO0OoOoO0o0Oo0Oo0o(O0OoO0OoOoOo0oO0oO(i4, str), str, i4));
            }
            if (!str.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2780), new byte[]{-60, 33, 98, 76, -79, 120, -40, -20}))) {
                return oO0o0O0O0o0o0oOo0o(i4, str, map);
            }
            JSONArray jSONArrayO0oOoOoO0O0O0O0o0O2 = O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9510), new byte[]{-83, -83, 86, -73, -85, 82, -43, -97, -22, -66, -11, 13, -6, -64, 125, 52, 62, -33, 31, 63, -113, -33, -57, -80, 99, -59, 49, -122, -104, -97, 76, 17, 38, 88, -109, 105, -55, -67, -28, -24, 114, 15, 57, 88, 28, -21, -114, 56}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20385), new byte[]{-24, -45, -24, -49, -24, -62, -24, -38, -24, -49, -24, -54, -24, -48, -24, -41, -24, -48}), O0O0o0OoOo0oO0oO0o(i4, 20));
            ArrayList arrayList3 = new ArrayList();
            while (i5 < jSONArrayO0oOoOoO0O0O0O0o0O2.length()) {
                JSONObject jSONObject3 = jSONArrayO0oOoOoO0O0O0O0o0O2.getJSONObject(i5);
                String strOptString2 = jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25958), new byte[]{72, 67, 72, 95, 72, 82, 72, 74, 72, 95, 72, 90, 72, 64, 72, 71, 72, 108, 72, 93, 72, 82, 72, 94, 72, 86}));
                if (!strOptString2.isEmpty()) {
                    String str3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25960), new byte[]{86, 14, 86, 19, 86, 29, 86, 4, 86, 22, 86, 18, 86, 11, 86, 13, 86, 41}) + jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26122), new byte[]{-119, 102, -119, 123, -119, 117, -119, 108, -119, 126, -119, 122, -119, 99, -119, 101, -119, 65, -119, 118, -119, 120}));
                    String strOptString3 = jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2827), new byte[]{-30, -65, -30, -89, -30, -82}));
                    long jOptLong = jSONObject3.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9243), new byte[]{-110, 104, 73, 97, 36, -13, 18, 34, -119, 77}));
                    if (jOptLong != 0) {
                        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo3 = new oO0O0O0O0oOoO0O0Oo(str3, strOptString2, strOptString3, o0OoO0oO0oOoO0O0oO(jOptLong));
                        oo0o0o0o0oooo0o0oo3.O0oOo0OoOo0o0o0o0o();
                        oo0o0o0o0oooo0o0oo3.oOoO0O0O0o0oOoOoO0(o0O0o0OoOo0oO0oO0o);
                        arrayList3.add(oo0o0o0o0oooo0o0oo3);
                    }
                }
                i5++;
            }
            return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList3);
        }
        if (!map.containsKey(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30755, new byte[]{39, 59, 39, 54, 39, 63, 39, 42}))) {
            return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oO0OoOoO0o0Oo0Oo0o(oO0o0o0O0O0oOoOo0o(i4, str), str, i4));
        }
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25152, new byte[]{-31, 26, -31, 0}).equals(map.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26413, new byte[]{62, 68, 62, 72, 62, 66, 62, 86})))) {
            return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(o0O0oO0O0oO0O0o0Oo(OoO0oOoO0O0Oo0oO0o(i4, str), str.replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4226, new byte[]{-17, 23, 119, -37, -69, -73, 93, -117, -82, -109, 87, 9}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28546, new byte[]{80, -24, 40, 36, -108, 72, 74, 116, -91, 108, 82, -10, -87, 47, 84, -41})), i4));
        }
        JSONObject jSONObjectO0O0o0OoOo0oO0oO0o2 = O0O0o0OoOo0oO0oO0o(i4, 20);
        jSONObjectO0O0o0OoOo0oO0oO0o2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25662), new byte[]{21, 60, -118, -56, -59, 33, -30, -35}), 1);
        jSONObjectO0O0o0OoOo0oO0oO0o2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10149, new byte[]{110, 74, 110, 81, 110, 85, 110, 93, 110, 88, 110, 78, 110, 96, 110, 87, 110, 85}), str.replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27024), new byte[]{-95, -24, 80, -92, -88, 8, 84, 84, 42, 124, 21, 126, 10, -39}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24749, new byte[0])));
        JSONArray jSONArrayO0oOoOoO0O0O0O0o0O3 = O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15313), new byte[]{102, 91, 102, 3, 102, 68, 102, 88, 102, 3, 102, 24, 102, 28, 102, 20, 102, 25, 102, 15, 102, 81, 102, 30, 102, 20, 102, 27, 102, 15, 102, 22}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5300), new byte[]{-107, 103, -107, 106, -107, 100, -107, 115, -107, 107, -107, 117}), jSONObjectO0O0o0OoOo0oO0oO0o2);
        ArrayList arrayList4 = new ArrayList();
        while (i5 < jSONArrayO0oOoOoO0O0O0O0o0O3.length()) {
            JSONObject jSONObject4 = jSONArrayO0oOoOoO0O0O0O0o0O3.getJSONObject(i5);
            String strOptString4 = jSONObject4.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4561, new byte[]{-86, 15, -86, 2, -86, 12, -86, 27, -86, 3, -86, 49, -86, 0, -86, 15, -86, 3, -86, 11}));
            if (!strOptString4.isEmpty()) {
                oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo4 = new oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6362, new byte[]{-75, 22, -75, 27, -75, 21, -75, 2, -75, 26, -75, 40}) + jSONObject4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20413), new byte[]{-54, -111, -54, -99, -54, -112, -54, -122, -54, -103, -54, -86, -54, -97, -54, -109})), strOptString4, o0o0o0OoOo0o0oO0oO(jSONObject4), jSONObject4.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12084), new byte[]{-66, -16, -33, 46, -17, -50, -9, -73, 123, -73, 61, -128, 30, -107, 15, 9, 7, -33, -125, -77})));
                oo0o0o0o0oooo0o0oo4.O0oOo0OoOo0o0o0o0o();
                oo0o0o0o0oooo0o0oo4.oOoO0O0O0o0oOoOoO0(o0O0o0OoOo0oO0oO0o);
                arrayList4.add(oo0o0o0o0oooo0o0oo4);
            } else if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                switch (24737041 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                    case -1183612108:
                        i2 = o0o0o0oOoO0oOo0OoO + 76;
                        break;
                    case -809349052:
                        i2 = o0o0o0oOoO0oOo0OoO + 152;
                        break;
                    case 24737041:
                        i2 = o0o0o0oOoO0oOo0OoO + 234;
                        break;
                    case 1637848116:
                        i2 = ((o0o0o0oOoO0oOo0OoO + 118) & (-2)) + 110;
                        break;
                    case 1804334869:
                        i2 = o0o0o0oOoO0oOo0OoO + 122;
                        break;
                    default:
                        i2 = o0o0o0oOoO0oOo0OoO + 22;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i2 & (-2);
            }
            i5++;
            int i6 = o0o0o0oOoO0oOo0OoO;
            if ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i6, 100, 7, 1, i6) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                switch ((-1538213772) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -2046773607:
                        i = o0o0o0oOoO0oOo0OoO + 202;
                        break;
                    case -2007161639:
                        i = ((o0o0o0oOoO0oOo0OoO + 106) & (-2)) + 172;
                        break;
                    case -1538213772:
                        i = o0o0o0oOoO0oOo0OoO + 184;
                        break;
                    case -83636023:
                        i = ((o0o0o0oOoO0oOo0OoO + 174) & (-2)) + 210;
                        break;
                    default:
                        i = o0o0o0oOoO0oOo0OoO + 114;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i & (-2);
            }
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList4);
    }

    public String detailContent(List<String> list) throws JSONException, NumberFormatException {
        String string;
        int i;
        int i2;
        String str = list.get(0);
        String[] strArrSplit = list.get(0).split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8508, new byte[]{90, -14}));
        String str2 = strArrSplit[strArrSplit.length - 1];
        if (str.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16854), new byte[]{111, -18, 55, -93, -101, -122, -51, -118, 102, -107, -77, 21, -39, -51, -20, -85, -10, 48}))) {
            int length = strArrSplit.length - 2;
            String[] strArr = (String[]) Arrays.copyOf(strArrSplit, length);
            String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20251, new byte[]{122, 9});
            StringBuilder sb = new StringBuilder();
            if (strArr.length > 0) {
                sb.append((CharSequence) strArr[0]);
                for (int i3 = 1; i3 < strArr.length; i3++) {
                    sb.append((CharSequence) strO0o0oO0o0O0O0OoOo0);
                    sb.append((CharSequence) strArr[i3]);
                }
            }
            string = sb.toString();
            i = Integer.parseInt(strArrSplit[length]);
        } else {
            string = strArrSplit[1];
            i = Integer.parseInt(strArrSplit[2]);
        }
        if (list.get(0).contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-762), new byte[]{13, 66, 13, 88, 13, 114}))) {
            int i4 = Integer.parseInt(strArrSplit[2]);
            String str3 = strArrSplit[1];
            JSONArray jSONArrayO0OoOoOo0O0OoOoOo0 = strArrSplit[0].equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9879), new byte[]{-19, 53, -19, 38, -19, 41, -19, 35, -19, 42, -19, 49})) ? o0OoOoOo0O0OoOoOo0(i4, str3) : OoO0oOoO0O0Oo0oO0o(i4, str3);
            JSONObject jSONObjectO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO();
            jSONObjectO0o0o0oOoO0oOo0OoO.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32672, new byte[]{60, -31, 60, -5, 60, -47, 60, -26, 60, -20}), strArrSplit[3]);
            JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26462, new byte[]{-62, 100, -62, 120, -62, 120, -62, 124, -62, 127, -62, 54, -62, 35, -62, 35, -62, 120, -62, 100, -62, 101, -62, 126, -62, 104, -62, 127, -62, 127, -62, 99, -62, 34, -62, 103, -62, 121, -62, 107, -62, 99, -62, 121, -62, 34, -62, 111, -62, 99, -62, 97, -62, 35, -62, 122, -62, 62, -62, 35, -62, 97, -62, 122, -62, 35, -62, 101, -62, 98, -62, 106, -62, 99}), jSONObjectO0o0o0oOoO0oOo0OoO.toString(), oO0O0O0O0oOoO0O0Oo(jSONObjectO0o0o0oOoO0oOo0OoO)).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11282, new byte[]{11, -3, 11, -7, 11, -17, 11, -5}));
            oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
            String str4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18031), new byte[]{125, 13, 125, 23, 125, 16, 125, 25, 125, 27, 125, 12, 125, 33}) + jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31051, new byte[]{-20, 25, -20, 2, -20, 6, -20, 14, -20, 11, -20, 29, -20, 51, -20, 4, -20, 6}));
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6592, new byte[]{-128, 28, -128, 6, -128, 1, -128, 8, -128, 10, -128, 29, -128, 48, -128, 1, -128, 14, -128, 2, -128, 10}));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6474), new byte[]{118, -40, 118, -64, 118, -55})));
            oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(oOoO0O0O0o0oOoOoO0(str4, strOptString, strOptString));
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20771), new byte[]{-24, 62, -24, 36, -24, 14, -24, 62, -24, 54, -24, 59, -24, 48})));
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(oOo0Oo0oO0Oo0O0Oo0(jSONObject.optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22769, new byte[]{-93, -72, -93, -87, -93, -82, -93, -67, -93, -88, -93, -75, -93, -77, -93, -78}))));
            oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24141), new byte[]{33, 5, 33, 2, 33, 24, 33, 30, 33, 3})));
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < jSONArrayO0OoOoOo0O0OoOoOo0.length(); i5++) {
                JSONObject jSONObject2 = jSONArrayO0OoOoOo0O0OoOoOo0.getJSONObject(i5);
                o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo0 = new o0o0oO0o0O0O0OoOo0();
                o0o0oo0o0o0o0oooo0.o0OoO0oO0oOoO0O0oO = jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1308), new byte[]{-50, -81, -50, -75, -50, -97, -50, -81, -50, -89, -50, -86, -50, -95})).replaceAll(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17626, new byte[]{-13, -37, -13, -94, -13, -90, -13, -34}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25206), new byte[0]));
                o0o0oo0o0o0o0oooo0.oOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7075), new byte[]{-72, 100, -72, 127, -72, 86}) + jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8452), new byte[]{9, -8, 4, -68, -126, 58, -63, 91, -32, -3})) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19378, new byte[]{114, -8}) + jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12144, new byte[]{-42, -63, -42, -35, -42, -36, -42, -43, -42, -19, -42, -37, -42, -42}));
                arrayList.add(o0o0oo0o0o0o0oooo0);
            }
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new oOoO0O0O0o0oOoOoO0(0);
            oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32025), new byte[]{-86, 53, -86, 11, -86, 57, -86, 17, -86, 11}), arrayList);
            oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0();
            oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0);
            oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO);
            return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
        }
        JSONObject jSONObjectO0o0o0oOoO0oOo0OoO2 = o0o0o0oOoO0oOo0OoO();
        jSONObjectO0o0o0oOoO0oOo0OoO2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30164), new byte[]{46, -104, 46, -123, 46, -121, 46, -113, 46, -100, 46, -79, 46, -124, 46, -120}), new JSONArray(str2.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24833, new byte[]{84, -8}))));
        JSONObject jSONObject3 = O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4221), new byte[]{-18, 52, 119, 123, -69, -76, -35, -20, -18, -110, 119, 31, -69, -42, 93, -69, 46, -63, -105, 30, -53, -43, -27, -69, -14, -127, -7, 4}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10895), new byte[]{-47, 52, -47, 40, -47, 41, -47, 32, -47, 52}), jSONObjectO0o0o0oOoO0oOo0OoO2).getJSONObject(0);
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1228), new byte[]{-45, 39, -23, -61, 116, -69, 58, 13, 29, 80, -114, -24, -57, 62}));
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15542, new byte[0]);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray.length(); i6++) {
                JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i6);
                String str5 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21206), new byte[]{102, 126, -77, 111, -39, -19, -20, -90, -10, 5, -5, 66, -3, -57}) + jSONObject4.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1739), new byte[]{117, 40, 117, 50, 117, 53, 117, 60, 117, 62, 117, 41, 117, 4, 117, 50, 117, 63}));
                String strOptString2 = jSONObject4.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23122, new byte[]{-25, 9, -25, 19, -25, 20, -25, 29, -25, 31, -25, 8, -25, 37, -25, 20, -25, 27, -25, 23, -25, 31}));
                arrayList2.add(oOoO0O0O0o0oOoOoO0(str5, strOptString2, strOptString2));
            }
        }
        if (!jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21170, new byte[]{47, -22, 47, -25, 47, -23, 47, -2, 47, -26, 47, -44, 47, -30, 47, -17})).isEmpty()) {
            String str6 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11583), new byte[]{-84, -42, -84, -38, -84, -41, -84, -63, -84, -34, -84, -19}) + jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5387), new byte[]{-4, -110, -4, -98, -4, -109, -4, -123, -4, -102, -4, -87, -4, -100, -4, -112}));
            String strOptString3 = jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7162, new byte[]{-20, 127, -20, 115, -20, 126, -20, 104, -20, 119, -20, 68, -20, 118, -20, 120, -20, 123, -20, 114}));
            strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11987, new byte[]{-95, 82, -98, -86, 103, -51, -117, 52}).concat(oOoO0O0O0o0oOoOoO0(str6, strOptString3, strOptString3));
        }
        String strOptString4 = jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7288, new byte[]{-17, -32, -17, -3, -17, -1, -17, -9, -17, -56, -17, -8, -17, -12, -17, -7, -17, -2}));
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo2 = new oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo2.OoO0oOoO0O0Oo0oO0o(jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29444, new byte[]{120, 66, 120, 95, 120, 93, 120, 85, 120, 106, 120, 93, 120, 83})));
        oo0o0o0o0oooo0o0oo2.oO0o0o0O0O0oOoOo0o(strOptString4);
        oo0o0o0o0oooo0o0oo2.o0Oo0o0O0o0o0o0O0o(o0o0o0OoOo0o0oO0oO(jSONObject3));
        oo0o0o0o0oooo0o0oo2.oO0oO0oOo0oO0oO0Oo(oOo0Oo0oO0Oo0O0Oo0(jSONObject3.optInt(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15378, new byte[]{27, -35, 27, -51, 27, -55, 27, -37, 27, -55, 27, -43, 27, -48, 27, -48}))));
        if (!arrayList2.isEmpty()) {
            String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13920, new byte[]{-98, 19, 79, 54, 39, -84});
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                while (true) {
                    sb2.append((CharSequence) it.next());
                    if (!it.hasNext()) {
                        break;
                    }
                    sb2.append((CharSequence) strOO0o0O0O0o0o0oOo0o);
                }
            }
            oo0o0o0o0oooo0o0oo2.o0OoO0o0Oo0o0o0OoO(sb2.toString().concat(strOO0o0o0O0O0oOoOo0o));
        }
        oo0o0o0o0oooo0o0oo2.o0O0oO0O0oO0O0o0Oo(jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10992, new byte[]{0, 6, -128, 95, 64, 123, 32, 121, 16, 107, -120, 92, -60, 111, -30, 97, 113, 109, 56, -27})));
        JSONArray jSONArray = new JSONArray();
        if (str.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10900), new byte[]{28, 62, -114, 68, -57, 120, 99, -17, -79, -102}))) {
            jSONArray = o0OoO0o0Oo0o0o0OoO();
        } else if (str.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18664), new byte[]{-39, 111, 108, -21, 54, 33, -101, 84, 77, -3, 38, -105}))) {
            jSONArray = O0OoO0OoOoOo0oO0oO(i, string);
        } else if (str.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10919), new byte[]{-87, 60, 84, -54, 42, 50, -107, 80, -54, -8, -27, 35, -14, -42, -7, 38, 124, -10}))) {
            jSONArray = o0o0oO0o0O0O0OoOo0(i, string);
        } else if (str.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10542), new byte[]{-93, -7, -47, -84, 104, -116, -76, 22, 90, 93, 45, 110, 22, -47}))) {
            jSONArray = oO0o0o0O0O0oOoOo0o(i, string);
        } else if (str.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12590), new byte[]{-106, -24, -106, -14, -106, -18, -106, -64}))) {
            jSONArray = o0Oo0o0O0o0o0o0O0o(i, string);
        } else if (str.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11158), new byte[]{-102, -89, -51, 15, 102, -44, -77, 40, -39, -50, 108, -66, -74, 52}))) {
            jSONArray = O0oOo0OoOo0o0o0o0o(i, strArrSplit[1]);
        }
        ArrayList arrayList3 = new ArrayList();
        int i7 = 0;
        for (int i8 = 0; i8 < jSONArray.length(); i8++) {
            o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo02 = new o0o0oO0o0O0O0OoOo0();
            JSONObject jSONObject5 = jSONArray.getJSONObject(i8);
            String strOptString5 = jSONObject5.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5320), new byte[]{125, 1, 125, 29, 125, 28, 125, 21, 125, 45, 125, 27, 125, 22}));
            o0o0oo0o0o0o0oooo02.o0OoO0oO0oOoO0O0oO = jSONObject5.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10743), new byte[]{56, 5, 56, 24, 56, 26, 56, 18, 56, 45, 56, 29, 56, 17, 56, 28, 56, 27})).replaceAll(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9917), new byte[]{-93, 121, -93, 0, -93, 4, -93, 124}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11598), new byte[0]));
            o0o0oo0o0o0o0oooo02.oOo0Oo0oO0Oo0O0Oo0 = strOptString5;
            arrayList3.add(o0o0oo0o0o0o0oooo02);
            if (str2.equals(strOptString5)) {
                i7 = i8 + 1;
            }
        }
        if (i7 == 0) {
            o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo03 = new o0o0oO0o0O0O0OoOo0();
            o0o0oo0o0o0o0oooo03.o0OoO0oO0oOoO0O0oO = strOptString4.replaceAll(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6150, new byte[]{-17, 117, -9, -76, 123, -17, 61, -72}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25501, new byte[0]));
            o0o0oo0o0o0o0oooo03.oOo0Oo0oO0Oo0O0Oo0 = str2;
            arrayList3.add(0, o0o0oo0o0o0o0oooo03);
            i2 = 1;
        } else {
            i2 = i7;
        }
        boolean zIsEmpty = jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31202, new byte[]{-92, -32, -92, -5, -92, -46, -92, -28, -92, -23})).isEmpty();
        if (!zIsEmpty) {
            o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo04 = new o0o0oO0o0O0O0OoOo0();
            o0o0oo0o0o0o0oooo04.o0OoO0oO0oOoO0O0oO = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{54, 110, -55, 43, -55, 48, 54, 111}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14476), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOptString4));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13599), new byte[]{-18, -123, -18, -98, -18, -73}));
            sb3.append(jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9415), new byte[]{85, 49, 85, 43, 85, 1, 85, 54, 85, 60})));
            o0o0oo0o0o0o0oooo04.oOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{43, -52}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26499), sb3, str2);
            arrayList3.add(i2, o0o0oo0o0o0o0oooo04);
        }
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo02 = new oOoO0O0O0o0oOoOoO0(0);
        oooo0o0o0o0oooooo02.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15673), new byte[]{-80, -38, -80, -27, -80, -44, -80, -3, -80, -32}), new ArrayList(arrayList3));
        if (!zIsEmpty) {
            arrayList3.remove(i2);
        }
        oooo0o0o0o0oooooo02.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13023, new byte[]{-107, 109, -2, 106}), arrayList3);
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo02 = oooo0o0o0o0oooooo02.oOo0Oo0oO0Oo0O0Oo0();
        oo0o0o0o0oooo0o0oo2.oO0OoOoO0o0Oo0Oo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo02.oOo0Oo0oO0Oo0O0Oo0);
        oo0o0o0o0oooo0o0oo2.O0oOoO0O0Oo0OoOo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo02.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo2);
    }

    public String homeContent(boolean z) throws JSONException {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 2;
        if (O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O()) {
            arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8020), new byte[]{68, -51, 68, -38, 68, -48, 68, -37}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2988), new byte[]{-40, 49, -52, -92, -47, 108, -23, 117}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12094, new byte[]{80, -126})));
        }
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32327, new byte[]{-13, 26, -13, 8, -13, 4, -13, 0, -13, 5, -13, 3, -13, 9, -13, 28}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26545, new byte[]{4, 24, 59, -119, 48, 126}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 70, new byte[]{-113, -92})));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3831), new byte[]{31, 75, 31, 80, 31, 84, 31, 92, 31, 89, 31, 79, 31, 77}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16213, new byte[]{68, -20, -11, -101}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26932, new byte[]{-27, -9})));
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17120, new byte[]{-127, -5, -127, -31}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21679), new byte[]{-17, -42, -17, -51})));
        arrayList3.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23159, new byte[]{-7, 3, 56, -128}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26946), new byte[]{33, -17, 56, 111})));
        arrayList2.add(new O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14683), new byte[]{112, -113, 112, -125, 112, -119, 112, -99}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31045, new byte[]{-22, 95, -22, 82, -22, 91, -22, 78}), arrayList3));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27507, new byte[]{-114, 5, -114, 30, -114, 26, -114, 18, -114, 23, -114, 1, -114, 3}), arrayList2);
        JSONArray jSONArrayO0oOoOoO0O0O0O0o0O = O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10505, new byte[]{34, -24, 34, -79, 34, -11, 34, -24, 34, -86, 34, -79, 34, -24, 34, -92, 34, -90, 34, -77, 34, -94, 34, -96, 34, -88, 34, -75, 34, -66, 34, -24, 34, -85, 34, -82, 34, -76, 34, -77}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32412), new byte[]{-66, 101, -33, 98, -17, -11, -9, -91, 123, -121, -67, -97, -34, -118, 111, 21, -73, -37, -37, -84}), o0o0o0oOoO0oOo0OoO());
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        String strOptString = jSONArrayO0oOoOoO0O0O0O0o0O.getJSONObject(0).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3358, new byte[]{50, -76, 50, -73, 50, -95, 50, -79, 50, -76, 50, -67, 50, -93, 50, -87, 50, -128, 50, -73, 50, -71}));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{-54, -65, -54, -84, -54, -93, -54, -87, -54, -96, -54, -69, -54, -110}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20430, new StringBuilder(), strOptString), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29210), new byte[]{-89, 44, -89, 55}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26130), new byte[]{-93, 112})));
        ArrayList arrayList5 = new ArrayList();
        int i3 = 1;
        for (int i4 = 1; i4 < jSONArrayO0oOoOoO0O0O0O0o0O.length(); i4++) {
            JSONObject jSONObject = jSONArrayO0oOoOoO0O0O0O0o0O.getJSONObject(i4);
            arrayList5.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22374), new byte[]{96, 123, 96, 120, 96, 110, 96, 126, 96, 123, 96, 114, 96, 108, 96, 102, 96, 79, 96, 127, 96, 115, 96, 126, 96, 113})), jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29139), new byte[]{-16, -50, 120, 55, -68, 95, -34, 112, 111, 109, -73, -22, 91, -80, 45, -104, 22, -81, -117, 17, 69, -40}))));
        }
        arrayList4.add(new O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21609), new byte[]{121, 103, 121, 107, 121, 97, 121, 117}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19108), new byte[]{-100, 90, -50, 110, 103, 123, 51, -32}), arrayList5));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-72, -103, 92, 12, 46, 98}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29540, new StringBuilder(), strOptString), arrayList4);
        JSONArray jSONArrayO0oOoOoO0O0O0O0o0O2 = O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27171), new byte[]{-55, 69, -55, 28, -55, 88, -55, 69, -55, 26, -55, 6, -55, 11, -55, 19, -55, 6, -55, 3, -55, 25, -55, 30, -55, 69, -55, 9, -55, 11, -55, 30, -55, 15, -55, 13, -55, 5, -55, 24, -55, 19}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9602), new byte[]{9, -73, 4, -102, 2, 27, 1, 79, 0, -19, -128, 61}), o0o0o0oOoO0oOo0OoO());
        int i5 = 0;
        while (i5 < jSONArrayO0oOoOoO0O0O0O0o0O2.length()) {
            JSONObject jSONObject2 = jSONArrayO0oOoOoO0O0O0O0o0O2.getJSONObject(i5);
            JSONArray jSONArray = jSONObject2.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32017, new byte[]{74, -93, 37, 1, -110, -60, -55, 61, -28, -53, -14, 57, -7, 89, -4, -4, 126, 47, -65, 86}));
            if (jSONArray.length() < i3) {
                int i6 = o0o0o0oOoO0oOo0OoO;
                if ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i6, 88, 7, i3, i6) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                    int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-92820818);
                    o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo != -1599803427 ? iO0O0oO0O0oO0O0o0Oo != -103246196 ? iO0O0oO0O0oO0O0o0Oo != -92820818 ? o0o0o0oOoO0oOo0OoO + 160 : o0o0o0oOoO0oOo0OoO + 90 : o0o0o0oOoO0oOo0OoO + 132 : ((o0o0o0oOoO0oOo0OoO + i) & (-2)) + 20) & (-2);
                }
            } else {
                String strOptString2 = jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28761, new byte[]{-37, 66, -37, 87, -37, 74, -37, 80, -37, 85, -37, 122, -37, 75, -37, 68, -37, 72, -37, 64}));
                String strOptString3 = jSONArray.getJSONObject(i2).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10102, new byte[]{-56, -120, -56, -117, -56, -99, -56, -115, -56, -120, -56, -127, -56, -97, -56, -107, -56, -68, -56, -117, -56, -123}));
                byte[] bArr = new byte[i];
                // fill-array-data instruction
                bArr[0] = 126;
                bArr[1] = 118;
                arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOptString3, strOptString2, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2505), bArr)));
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                int i7 = 1;
                while (i7 < jSONArray.length()) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i7);
                    String strOptString4 = jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12724), new byte[]{-80, 47, -80, 45, -80, 56, -80, 41, -80, 43, -80, 35, -80, 62, -80, 53, -80, 19, -80, 37, -80, 40}));
                    if (!strOptString4.isEmpty()) {
                        arrayList7.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27983), new byte[]{12, 36, 12, 39, 12, 49, 12, 33, 12, 36, 12, 45, 12, 51, 12, 57, 12, 16, 12, 32, 12, 44, 12, 33, 12, 46})), strOptString4));
                    }
                    i7++;
                    int i8 = o0o0o0oOoO0oOo0OoO;
                    if ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i8, 42, 7, 1, i8) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 151498520;
                        o0o0o0oOoO0oOo0OoO = (iO0Oo0o0O0o0o0o0O0o != -836557594 ? iO0Oo0o0O0o0o0o0O0o != 151498520 ? o0o0o0oOoO0oOo0OoO + 80 : o0o0o0oOoO0oOo0OoO + 96 : o0o0o0oOoO0oOo0OoO + 82) & (-2);
                    }
                }
                arrayList6.add(new O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30635, new byte[]{117, -29, 58, -78, 29, 21, -114, -41}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10007, new byte[]{16, -79, 16, -68, 16, -75, 16, -96}), arrayList7));
                linkedHashMap.put(strOptString3, arrayList6);
            }
            i5++;
            i = 2;
            i2 = 0;
            i3 = 1;
        }
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(arrayList, linkedHashMap);
    }

    public String homeVideoContent() throws JSONException {
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oO0OoOoO0o0Oo0Oo0o(o0OoO0o0Oo0o0o0OoO(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17678, new byte[]{73, -97, -92, -108, -46, 16, 105, 91, -76, -64, -38, 55, -19, 95}), 1));
    }

    public void init(Context context, String str) throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        super.init(context, str);
        JSONObject jSONObjectO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO();
        byte[] bArr = {49, -2, 49, -3, 49, -11, 49, -11, 49, -5};
        switch (1079712386 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1711747078:
                i = o0o0o0oOoO0oOo0OoO + 164;
                break;
            case -894163153:
                i = ((o0o0o0oOoO0oOo0OoO + 170) & (-2)) + 200;
                break;
            case 47840295:
                i = o0o0o0oOoO0oOo0OoO + 76;
                break;
            case 1079712386:
                i = o0o0o0oOoO0oOo0OoO + 134;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 144;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28833, bArr);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28410), new byte[0]);
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2023004080);
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != -2023004080 ? iO0o0oOoOo0oOoO0o0O != -1421126923 ? iO0o0oOoOo0oOoO0o0O != 1720073740 ? o0o0o0oOoO0oOo0OoO + 150 : ((o0o0o0oOoO0oOo0OoO + 50) & (-2)) + 110 : o0o0o0oOoO0oOo0OoO + 192 : o0o0o0oOoO0oOo0OoO + 176) & (-2);
        jSONObjectO0o0o0oOoO0oOo0OoO.put(strO0o0oO0o0O0O0OoOo0, strOO0o0O0O0o0o0oOo0o);
        byte[] bArr2 = {-72, -7, -72, -27, -72, -27, -72, -31, -72, -30, -72, -85, -72, -66, -72, -66, -72, -27, -72, -7, -72, -8, -72, -29, -72, -11, -72, -30, -72, -30, -72, -2, -72, -65, -72, -6, -72, -28, -72, -10, -72, -2, -72, -28, -72, -65, -72, -14, -72, -2, -72, -4, -72, -66, -72, -25, -72, -93, -72, -66, -72, -14, -72, -2, -72, -1, -72, -9, -72, -8, -72, -10, -72, -66, -72, -30, -72, -2, -72, -28, -72, -1, -72, -11, -72, -66, -72, -12, -72, -9, -72, -9, -72, -12, -72, -14, -72, -27};
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1071564381;
        o0o0o0oOoO0oOo0OoO = (iO0Oo0o0O0o0o0o0O0o != -651617599 ? iO0Oo0o0O0o0o0o0O0o != 1071564381 ? o0o0o0oOoO0oOo0OoO + 4 : o0o0o0oOoO0oOo0OoO + 200 : ((o0o0o0oOoO0oOo0OoO + 142) & (-2)) + 172) & (-2);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10051;
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1926984033;
        o0o0o0oOoO0oOo0OoO = (iO0o0o0oOoO0oOo0OoO != -1107820851 ? iO0o0o0oOoO0oOo0OoO != -901568987 ? iO0o0o0oOoO0oOo0OoO != 1926984033 ? o0o0o0oOoO0oOo0OoO + 66 : o0o0o0oOoO0oOo0OoO + 52 : ((o0o0o0oOoO0oOo0OoO + 206) & (-2)) + 28 : o0o0o0oOoO0oOo0OoO + 22) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0O0oO0O0oO0O0o0Oo, bArr2);
        switch ((-573687080) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1848574655:
                i2 = ((o0o0o0oOoO0oOo0OoO + 196) & (-2)) + 144;
                break;
            case -1436366489:
                i2 = o0o0o0oOoO0oOo0OoO + 56;
                break;
            case -573687080:
                i2 = o0o0o0oOoO0oOo0OoO + 126;
                break;
            case 521081349:
                i2 = ((o0o0o0oOoO0oOo0OoO + 72) & (-2)) + 240;
                break;
            case 904254786:
                i2 = o0o0o0oOoO0oOo0OoO + 218;
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 62;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i2 & (-2);
        String string = jSONObjectO0o0o0oOoO0oOo0OoO.toString();
        switch (3339401 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -564678096:
                i3 = ((o0o0o0oOoO0oOo0OoO + 62) & (-2)) + 26;
                break;
            case 3339401:
                i3 = o0o0o0oOoO0oOo0OoO + 204;
                break;
            case 207461437:
                i3 = ((o0o0o0oOoO0oOo0OoO + 10) & (-2)) + 62;
                break;
            case 1366081082:
                i3 = ((o0o0o0oOoO0oOo0OoO + 152) & (-2)) + 74;
                break;
            case 2141810725:
                i3 = o0o0o0oOoO0oOo0OoO + 42;
                break;
            default:
                i3 = o0o0o0oOoO0oOo0OoO + 206;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i3 & (-2);
        com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(strOO0o0o0O0O0oOoOo0o, string, oO0O0O0O0oOoO0O0Oo(jSONObjectO0o0o0oOoO0oOo0OoO));
        switch (110300069 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -631512151:
                i4 = ((o0o0o0oOoO0oOo0OoO + 176) & (-2)) + 4;
                break;
            case 110300069:
                i4 = o0o0o0oOoO0oOo0OoO + 112;
                break;
            case 1824186867:
                i4 = ((o0o0o0oOoO0oOo0OoO + 154) & (-2)) + 152;
                break;
            case 1982547894:
                i4 = ((o0o0o0oOoO0oOo0OoO + 92) & (-2)) + 66;
                break;
            default:
                i4 = o0o0o0oOoO0oOo0OoO + 222;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i4 & (-2);
        JSONObject jSONObject = new JSONObject(o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO.o0OoO0oO0oOoO0O0oO());
        byte[] bArr3 = {-106, -101, -106, -97, -106, -119, -106, -99};
        switch ((-149221316) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1976789299:
                i5 = ((o0o0o0oOoO0oOo0OoO + 108) & (-2)) + 78;
                break;
            case -1275125434:
                i5 = (o0o0o0oOoO0oOo0OoO & (-2)) + 92;
                break;
            case -149221316:
                i5 = o0o0o0oOoO0oOo0OoO + 214;
                break;
            case 1842489042:
                i5 = ((o0o0o0oOoO0oOo0OoO + 170) & (-2)) + 134;
                break;
            default:
                i5 = o0o0o0oOoO0oOo0OoO + 80;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i5 & (-2);
        JSONArray jSONArray = jSONObject.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3891), bArr3)).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18490), new byte[]{7, 16, 3, -59, -127, -71, -64, -128, -32, 31, 112, 79, -72, 116, -36, 107, 110, 116}));
        JSONObject jSONObject2 = new JSONObject();
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i6);
            jSONObject2.put(jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6077, new byte[]{-45, -115, -23, -117, -12, -98, 122, 19, 61, 86, 30, -21, -113, 54})), jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20096, new byte[]{87, -17, 87, -32, 87, -20, 87, -28})));
        }
        this.O0OoO0OoOoOo0oO0oO = jSONObject2;
    }

    public final ArrayList o0O0oO0O0oO0O0o0Oo(JSONArray jSONArray, String str, int i) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10893), new byte[]{-125, 52, 65, -38, -96, -119, -48, 5, -24, 84, -12, 119, -6, 104}));
            if (!strOptString.isEmpty()) {
                StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str);
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3175), new byte[]{39, -67}));
                sbOO0oO0oOo0oO0oO0Oo.append(i);
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31492), new byte[]{-102, 54}));
                sbOO0oO0oOo0oO0oO0Oo.append(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8527, new byte[]{-90, -4, -90, -25, -90, -50, -90, -8, -90, -11})));
                oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo(sbOO0oO0oOo0oO0oO0Oo.toString(), strOptString, jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23057, new byte[]{97, 84, 97, 79, 97, 102, 97, 80, 97, 84, 97, 94})), oOo0Oo0oO0Oo0O0Oo0(jSONObject.optLong(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14927, new byte[]{-89, -116, -89, -100, -89, -104, -89, -118, -89, -104, -89, -124, -89, -127, -89, -127}))));
                oo0o0o0o0oooo0o0oo.oOoO0O0O0o0oOoOoO0(this.O0o0oOoOo0oOoO0o0O);
                arrayList.add(oo0o0o0o0oooo0o0oo);
            }
            i2++;
            if ((o0o0o0oOoO0oOo0OoO + 1) % 2 == 0) {
                int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 316028247;
                o0o0o0oOoO0oOo0OoO = (iO0Oo0o0O0o0o0o0O0o != -206868149 ? iO0Oo0o0O0o0o0o0O0o != 316028247 ? o0o0o0oOoO0oOo0OoO + 184 : o0o0o0oOoO0oOo0OoO + 54 : ((o0o0o0oOoO0oOo0OoO + 124) & (-2)) + 34) & (-2);
            }
        }
        return arrayList;
    }

    public final ArrayList oO0OoOoO0o0Oo0Oo0o(JSONArray jSONArray, String str, int i) throws JSONException {
        String strOO0o0O0O0o0o0oOo0o;
        ArrayList arrayList = new ArrayList();
        String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7210, new byte[0]);
        if (!str.isEmpty()) {
            StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str);
            sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17240, new byte[]{-22, 29}));
            sbOO0oO0oOo0oO0oO0Oo.append(i);
            strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{-125, -72}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25329, sbOO0oO0oOo0oO0oO0Oo);
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            StringBuilder sbOO0oO0oOo0oO0oO0Oo2 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOO0o0O0O0o0o0oOo0o2);
            sbOO0oO0oOo0oO0oO0Oo2.append(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14090, new byte[]{-12, -12, 122, 44, -67, 79, 94, -9, 47, 23, -105, -51, 75, -74})));
            String string = sbOO0oO0oOo0oO0oO0Oo2.toString();
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29040, new byte[]{-83, -113, -42, -111, -21, 17, 117, -40, 58, -128, -99, 1, 78, -42, -89, 54, 83, -56}));
            String strO0o0o0OoOo0o0oO0oO = o0o0o0OoOo0o0oO0oO(jSONObject);
            if (jSONObject.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5336), new byte[]{71, 35, -93, -42, -47, -115, 104, -97, -76, 29, 90, 74, 45, 66, -106, -3, 75, 40, 37, -51, 18, -74})) == 1) {
                strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13212), new byte[]{24, -99, 12, 12, -122, 66});
                o0o0o0oOoO0oOo0OoO = 40;
            } else {
                strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24963), new byte[0]);
            }
            oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo(string, strOptString, strO0o0o0OoOo0o0oO0oO, oOo0Oo0oO0Oo0O0Oo0(jSONObject.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26557, new byte[]{107, -24, 53, -77, -102, -111, 77, 16, 38, -52, 19, 53, 9, -63, -124, -71}))));
            oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(strOO0o0O0O0o0o0oOo0o);
            oo0o0o0o0oooo0o0oo.oOoO0O0O0o0oOoOoO0(this.O0o0oOoOo0oOoO0o0O);
            arrayList.add(oo0o0o0o0oooo0o0oo);
        }
        return arrayList;
    }

    public final String oO0o0O0O0o0o0oOo0o(int i, String str, HashMap map) throws JSONException {
        JSONObject jSONObjectO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o(i, 20);
        jSONObjectO0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10413, new byte[]{113, 76, 113, 79, 113, 89, 113, 73, 113, 76, 113, 69, 113, 91, 113, 81, 113, 120, 113, 79, 113, 65}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26273), new byte[]{-37, -54, -37, -58, -37, -52, -37, -40}), str));
        JSONArray jSONArrayO0oOoOoO0O0O0O0o0O = O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6715, new byte[]{117, -68, 117, -27, 117, -95, 117, -68, 117, -29, 117, -1, 117, -14, 117, -22, 117, -1, 117, -6, 117, -32, 117, -25, 117, -68, 117, -16, 117, -1, 117, -14, 117, -32, 117, -32, 117, -6, 117, -11, 117, -22}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27085), new byte[]{98, -54, 49, 49, -104, -49, -52, 46, 102, 71, -77, 124, 89, -7, -84, -79, 86, 17}), jSONObjectO0O0o0OoOo0oO0oO0o);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayO0oOoOoO0O0O0O0o0O.length(); i2++) {
            JSONObject jSONObject = jSONArrayO0oOoOoO0O0O0O0o0O.getJSONObject(i2);
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2207), new byte[]{-45, 99, -45, 127, -45, 114, -45, 106, -45, 127, -45, 122, -45, 96, -45, 103, -45, 76, -45, 125, -45, 114, -45, 126, -45, 118}));
            if (!strOptString.isEmpty()) {
                oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12500), new byte[]{107, 17, 107, 12, 107, 2, 107, 27, 107, 9, 107, 13, 107, 20, 107, 18, 107, 54}) + jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7600), new byte[]{59, -113, 29, -109, 14, -98, 7, 6, 3, -45, 1, -74, -128, -100, 64, 3, -96, 100, -48, 116, -24, 106})), strOptString, jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19885, new byte[]{-18, -34, -9, 62, 123, -56})), o0OoO0oO0oOoO0O0oO(jSONObject.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30640), new byte[]{-114, -27, 71, 38, -93, -60, -47, -85, 104, -74, -76, 23, 90, 85, 45, 104, -106, -32, 75, 51}))));
                oo0o0o0o0oooo0o0oo.O0oOo0OoOo0o0o0o0o();
                oo0o0o0o0oooo0o0oo.oOoO0O0O0o0oOoOoO0(this.O0o0oOoOo0oOoO0o0O);
                arrayList.add(oo0o0o0o0oooo0o0oo);
            }
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        boolean zStartsWith = str2.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1038), new byte[]{-29, -69, -29, -95, -29, -117}));
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = O0oOoOoO0O0O0O0o0O;
        int i = 0;
        if (zStartsWith) {
            String[] strArrSplit = str2.replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8798), new byte[]{127, -24, 127, -13, 127, -38}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18975, new byte[0])).split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30423, new byte[]{-63, -7}), 2);
            JSONObject jSONObjectO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO();
            jSONObjectO0o0o0oOoO0oOo0OoO.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28025, new byte[]{-100, 29, -100, 7, -100, 45, -100, 26, -100, 16}), strArrSplit[0]);
            HashMap mapOO0O0O0O0oOoO0O0Oo = oO0O0O0O0oOoO0O0Oo(jSONObjectO0o0o0oOoO0oOo0OoO);
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17264), new byte[]{122, 90, 122, 3, 122, 71, 122, 90, 122, 24, 122, 3, 122, 90, 122, 0, 122, 7, 122, 25});
            if (!o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O()) {
                strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14344), new byte[]{1, 33, 0, -15, 0, 113, -128, 14, 64, 125, 32, 126, -112, 43, -56, 118, 100, 115, -78, 105, 89, 97, 44, -20, 22, 54, 11, 18});
                mapOO0O0O0O0oOoO0O0Oo.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26147, new byte[]{57, 0, 57, 26, 57, 20, 57, 29, 57, 7, 57, 1, 57, 26, 57, 18, 57, 31}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.hmacSha256(jSONObjectO0o0o0oOoO0oOo0OoO.toString().getBytes(), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12574, new byte[]{20, -42, 20, -125, 20, -46, 20, -126, 20, -45, 20, -46, 20, -48, 20, -48, 20, -45, 20, -43, 20, -123, 20, -125, 20, -44, 20, -42, 20, -39, 20, -42, 20, -39, 20, -42, 20, -44, 20, -122, 20, -47, 20, -122, 20, -42, 20, -41, 20, -39, 20, -48, 20, -39, 20, -46, 20, -39, 20, -123, 20, -46, 20, -127}).getBytes())));
            }
            JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10704, new byte[]{-118, 56, -118, 37, -118, 38, -118, 35, -118, 39, -118, 111, -118, 121, -118, 120, -118, 44, -118, 49, -118, 51, -118, 41, -118, 56, -118, 46, -118, 45, -118, 48, -118, 110, -118, 42, -118, 55, -118, 36, -118, 43, -118, 48, -118, 104, -118, 36, -118, 39, -118, 36}).concat(strOO0o0o0O0O0oOoOo0o), jSONObjectO0o0o0oOoO0oOo0OoO.toString(), mapOO0O0O0O0oOoO0O0Oo).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21596), new byte[]{31, 68, 31, 64, 31, 86, 31, 66}));
            JSONObject jSONObject2 = jSONObject.getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18712), new byte[]{-128, 127, -128, 118, -128, 107, -128, 116, -128, 120, -128, 109}));
            ArrayList arrayList = new ArrayList();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                arrayList.add(itKeys.next());
            }
            Collections.sort(arrayList, new com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oO0o0O0O0o0o0oOo0o(jSONObject));
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str3 = (String) obj;
                String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10170), new byte[]{-80, -93, 88, 17, -84, 108, 86, 108, 43, 126, 21, -22, -118, -100}) + str3);
                if (!strOptString.isEmpty()) {
                    arrayList2.add(str3.toUpperCase());
                    arrayList2.add(strOptString);
                }
            }
            O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
            o0oOoOoO0O0O0O0o0O.O0OoO0o0o0oOo0oO0O(arrayList2);
            o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(Collections.singletonMap(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31277), new byte[]{-33, 94, -33, 121, -33, 108, -33, 122, -33, 34, -33, 79, -33, 106, -33, 105, -33, 109, -33, 118}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11458, new byte[]{-79, 75, -79, 102, -79, 113, -79, 97, -79, 40, -79, 50, -79, 48, -79, 41, -79, 53, -79, 50, -79, 41, -79, 54, -79, 55, -79, 55})));
            return o0oOoOoO0O0O0O0o0O.toString();
        }
        if (str.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17578, new byte[]{9, -12, 98, -13}))) {
            String strO0o0oOoOo0oOoO0o0O = O0o0oOoOo0oOoO0o0O(str2);
            if (!strO0o0oOoOo0oOoO0o0O.isEmpty()) {
                return strO0o0oOoOo0oOoO0o0O;
            }
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21874), new byte[]{-83, 121, -121, -27, -110, 8, 42, 11, -68, 86, -75, 66, 32, 51, 110, -52, 100, -51, -77, 7, -104, 29, -105, -43, 28, -126, 43, 45, 16, 63}));
        }
        JSONObject jSONObjectO0o0o0oOoO0oOo0OoO2 = o0o0o0oOoO0oOo0OoO();
        jSONObjectO0o0o0oOoO0oOo0OoO2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15394), new byte[]{-103, -96, -103, -67, -103, -79, -103, -73, -103, -92, -103, -102, -103, -76, -103, -80, -103, -92, -103, -87, -103, -84, -103, -79, -103, -84, -103, -96, -103, -74}), new JSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18284, new byte[]{-100, 106, -100, 18, -100, 103, -100, 99, -100, 23, -100, 24, -100, 21, -100, 123, -100, 109, -100, 105, -100, 25, -100, 22, -100, 31, -100, 106, -100, 124, -100, 111, -100, 3, -100, 125})));
        jSONObjectO0o0o0oOoO0oOo0OoO2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26806), new byte[]{-1, -60, -1, -39, -1, -37, -1, -45, -1, -20, -1, -37, -1, -43}), str2);
        HashMap mapOO0O0O0O0oOoO0O0Oo2 = oO0O0O0O0oOoO0O0Oo(jSONObjectO0o0o0oOoO0oOo0OoO2);
        String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30202, new byte[]{-104, -94, -104, -5, -104, -65, -104, -94, -104, -2, -104, -30, -104, -29, -104, -22, -104, -94, -104, -8, -104, -1, -104, -31});
        if (!o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O()) {
            strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14520), new byte[]{49, 121, -104, -35, -52, 103, 102, 5, 51, 102, 25, -27, -116, -85, 70, 5, -93, 30, 81, -20, -88, -66, 84, 15, 42, 82, 21, 117, 10, -6, 5, 116});
            mapOO0O0O0O0oOoO0O0Oo2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16974), new byte[]{63, 38, 63, 60, 63, 50, 63, 59, 63, 33, 63, 39, 63, 60, 63, 52, 63, 57}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.hmacSha256(jSONObjectO0o0o0oOoO0oOo0OoO2.toString().getBytes(), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23629), new byte[]{35, 94, 35, 11, 35, 90, 35, 10, 35, 91, 35, 90, 35, 88, 35, 88, 35, 91, 35, 93, 35, 13, 35, 11, 35, 92, 35, 94, 35, 81, 35, 94, 35, 81, 35, 94, 35, 92, 35, 14, 35, 89, 35, 14, 35, 94, 35, 95, 35, 81, 35, 88, 35, 81, 35, 90, 35, 81, 35, 13, 35, 90, 35, 9}).getBytes())));
        }
        JSONObject jSONObject3 = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5612), new byte[]{62, 123, 62, 102, 62, 101, 62, 96, 62, 100, 62, 44, 62, 58, 62, 59, 62, 111, 62, 114, 62, 112, 62, 106, 62, 123, 62, 109, 62, 110, 62, 115, 62, 45, 62, 105, 62, 116, 62, 103, 62, 104, 62, 115, 62, 43, 62, 103, 62, 100, 62, 103}).concat(strOO0o0o0O0O0oOoOo0o2), jSONObjectO0o0o0oOoO0oOo0OoO2.toString(), mapOO0O0O0O0oOoO0O0Oo2).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22389, new byte[]{-66, 108, -66, 104, -66, 126, -66, 106}));
        ArrayList arrayList3 = new ArrayList();
        String[] strArrSplit2 = jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11242), new byte[]{4, 30, 4, 25, 4, 31, 4, 30, 4, 6, 4, 26, 4, 31, 4, 53, 4, 20, 4, 17, 4, 6, 4, 10, 4, 8, 4, 20, 4, 26})).split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4748), new byte[]{-7, 81}));
        int length = strArrSplit2.length;
        while (i < length) {
            String lowerCase = strArrSplit2[i].toLowerCase();
            String strOptString2 = jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30146), new byte[]{10, -118, 10, -105, 10, -107, 10, -99, 10, -94, 10, -119, 10, -115, 10, -110, 10, -82}) + lowerCase);
            if (strOptString2.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{91, 13, 91, 17, 91, 16, 91, 25, 91, 33, 91, 11, 91, 12, 91, 18, 91, 33}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32286, sb, lowerCase);
                sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32541), new byte[]{57, -101, -100, -128, -50, 26}));
                strOptString2 = jSONObject3.optString(sb.toString());
            }
            if (!strOptString2.isEmpty()) {
                arrayList3.add(this.O0OoO0OoOoOo0oO0oO.optString(lowerCase.toUpperCase(), lowerCase.toUpperCase()));
                arrayList3.add(strOptString2);
            }
            i++;
        }
        if (arrayList3.isEmpty()) {
            if (!jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8985, new byte[]{18, -1, 18, -30, 18, -32, 18, -24, 18, -41, 18, -4, 18, -8, 18, -25})).isEmpty()) {
                arrayList3.add(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32286, new byte[]{51, 121, 10, -72}));
                arrayList3.add(jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17189), new byte[]{-20, 77, -20, 81, -20, 80, -20, 89, -20, 97, -20, 75, -20, 76, -20, 82})));
            }
        }
        if (arrayList3.isEmpty()) {
            if (!jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1887, new byte[]{-70, -10, -70, -15, -70, -7, -70, -34, -70, -13, -70, -11, -70, -24})).isEmpty()) {
                arrayList3.add(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29665), new byte[]{72, 99, 53, -9}));
                arrayList3.add(jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12483, new byte[]{62, 16, 31, 64, -113, -32, 71, -109, 35, -109, 17, -127, 8, -107})));
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8079, new byte[]{58, -66, 96, -69, 87, 65, 7, 104, 18, 114}));
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Proxy.getProxyUrlDo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-12157), new byte[]{48, -11, 48, -53, 48, -7, 48, -47, 48, -53})));
        sb2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7180, new byte[]{-25, 9, 115, -2, 57, -81, 28, -40}));
        sb2.append(str2);
        String strOo0O0o0oO0o0oOoOo0 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{58, 12, 58, 94, 58, 83, 58, 90, 58, 79, 58, 23, 58, 73}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17200, sb2);
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O2 = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O2.O0OoO0o0o0oOo0oO0O(arrayList3);
        o0oOoOoO0O0O0O0o0O2.oO0o0O0O0o0o0oOo0o(Collections.singletonMap(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2962), new byte[]{14, -93, 7, 8, -125, -40, 65, -84, 32, -62, 16, 54, -120, 92, -60, 120, -30, 96, 113, 115}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8082, new byte[]{56, 83, 56, 45, 56, 29, 56, 19, 56, 29, 56, 30})));
        o0oOoOoO0O0O0O0o0O2.oO0O0O0O0oOoO0O0Oo(strOo0O0o0oO0o0oOoOo0);
        return o0oOoOoO0O0O0O0o0O2.toString();
    }

    public String searchContent(String str, boolean z, String str2) throws JSONException, NumberFormatException {
        int i = Integer.parseInt(str2);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oO0OoOoO0o0Oo0Oo0o(O0oOo0OoOo0o0o0o0o(i, str), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{-112, 109, -112, 123, -112, 127, -112, 108, -112, 125, -112, 118, -112, 65}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20253), new StringBuilder(), str), i));
    }

    public String searchContent(String str, boolean z) {
        return searchContent(str, z, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31055, new byte[]{-28, 95}));
    }
}
