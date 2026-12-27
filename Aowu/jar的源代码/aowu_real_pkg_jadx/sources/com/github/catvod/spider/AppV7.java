package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class AppV7 extends Spider {
    public static int oOoO0O0O0o0oOoOoO0 = 355299700;
    public String O0OoO0OoOoOo0oO0oO;
    public String O0o0oOoOo0oOoO0o0O;
    public byte[] o0o0oO0o0O0O0OoOo0;
    public byte[] oO0o0O0O0o0o0oOo0o;
    public final HashMap O0oOoOoO0O0O0O0o0O = new HashMap();
    public JSONObject o0o0o0oOoO0oOo0OoO = new JSONObject();
    public JSONObject O0O0o0OoOo0oO0oO0o = new JSONObject();

    public static int O0o0oOoOo0oOoO0o0O(JSONObject jSONObject) {
        String lowerCase = jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3247, new byte[]{-52, 27, -26, 69, -13, 119}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20297, new byte[0])).toLowerCase();
        if (lowerCase.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14731, new byte[]{54, 74, 54, 9, 54, 87, 54, 17, 54, 92}))) {
            return 3;
        }
        if (lowerCase.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-15237), new byte[]{-50, 14, -50, 76, -50, 82, -50, 23}))) {
            return 3;
        }
        String lowerCase2 = jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-1608), new byte[]{111, -71, 111, -74, 111, -70, 111, -78}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22377, new byte[0])).toLowerCase();
        if (lowerCase2.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4908), new byte[]{56, -121, 28, 50}))) {
            return 0;
        }
        return lowerCase2.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19295, new byte[]{-10, 40, -10, 112})) ? 1 : 2;
    }

    public final String O0OoO0OoOoOo0oO0oO(String str) {
        try {
            if (!str.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24686, new byte[]{-65, 6}))) {
                byte[] bArrO0OoOoOo0O0OoOoOo0 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(str.trim(), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-4527), new byte[]{60, -110, 30, 9, -113, 76, -57, -24, 99, -8}), new JSONObject().put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1484, new byte[]{-98, 119, -98, 123, -98, 123, -98, 116, -98, 126, -98, 124}), this.O0o0oOoOo0oOoO0o0O));
                Charset charset = StandardCharsets.UTF_8;
                str = new String(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(new String(bArrO0OoOoOo0O0OoOoOo0, charset)), charset);
            }
            return new JSONObject(str).optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22815, new byte[]{-42, -106, 107, 3, 53, -44}));
        } catch (Throwable unused) {
            return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7018), new byte[0]);
        }
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException, NumberFormatException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21637), new byte[]{-76, 83, 90, 118}), Integer.parseInt(str2));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30596, new byte[]{90, -12, 45, 41, 22, -60}), Integer.parseInt(str));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 2046, new byte[]{-104, -82, -52, 10, 102, 82, 51, 106, 25, -1}), com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-30997), new byte[]{-84, 86, -84, 88, -84, 86, -84, 69, -84, 66}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 6725, new byte[0]), map));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1652, new byte[]{-19, -54, -19, -40, -19, -52, -19, -55}), com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4182, new byte[]{-69, 111, 93, -11, 46, -90, -105, 0}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23602, new byte[0]), map));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25814), new byte[]{51, -93, 51, -81, 51, -93, 51, -85}), com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5096), new byte[]{32, 127, 32, 115, 32, 127, 32, 119}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31244, new byte[0]), map));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-28793), new byte[]{103, 125, 103, 97, 103, 101, 103, 118}), com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-23350), new byte[]{-52, 41, -52, 52, -52, 51, -52, 33}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24346, new byte[0]), map));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22253), new byte[]{93, 122, 46, -8, -105, 33, 75, -57, -91, -93}), com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1828, new byte[]{-62, -49, -31, 34, 112, -52, 56, 49, -100, 88}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14766, new byte[]{48, -37, 78, 93}), map));
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-21070), new byte[]{53, 76, 53, 82, 53, 92, 53, 92, 53, 81, 53, 96, 53, 80, 53, 84, 53, 65, 53, 71}), jSONObject).optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24678, new byte[]{-75, 94, -75, 91, -75, 78, -75, 91}))));
    }

    public String detailContent(List<String> list) throws JSONException {
        int i;
        this.o0o0o0oOoO0oOo0OoO = new JSONObject();
        JSONObject jSONObject = new JSONObject(this.O0O0o0OoOo0oO0oO0o.toString());
        int i2 = 0;
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14582), new byte[]{115, 30, -71, -33}), Integer.parseInt(list.get(0)));
        JSONObject jSONObjectOptJSONObject = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15816, new byte[]{-77, -102, -39, -97, 108, -97, -74, 24, 91, 81, -83, -64, -42, -85, -21, 2, -11, -57, 122, -72, 61, 5, -98, -38}), jSONObject).optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 5094, new byte[]{-58, 57, -58, 60, -58, 41, -58, 60})).optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15327), new byte[]{89, -105, 44, -97, -106, 28, 75, 99, -91, -9, 82, -95, -87, 1, -44, -36}));
        if (jSONObjectOptJSONObject == null) {
            return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27383, new byte[0]);
        }
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25938, new byte[]{-62, 61, -62, 37, -62, 45, -62, 23, -62, 38, -62, 42})));
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8854), new byte[]{-17, 58, -17, 35, -17, 40, -17, 19, -17, 34, -17, 45, -17, 33, -17, 41})));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15723, new byte[]{-14, -5, -14, -30, -14, -23, -14, -46, -14, -3, -14, -28, -14, -18})));
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15477, new byte[]{-49, -25, -49, -2, -49, -11, -49, -50, -49, -11, -49, -8, -49, -29, -49, -12, -49, -14, -49, -27, -49, -2, -49, -29})));
        String strOptString = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-8682), new byte[]{20, 64, 20, 89, 20, 82, 20, 105, 20, 85, 20, 90, 20, 87, 20, 69, 20, 69}));
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) {
            oo0o0o0o0oooo0o0oo.oO0O0O0O0oOoO0O0Oo(strOptString);
        }
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1064, new byte[]{87, -123, 87, -99, 87, -107, 87, -81, 87, -114, 87, -109, 87, -108, 87, -122})));
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32427), new byte[]{-51, -67, -51, -92, -51, -81, -51, -108, -51, -86, -51, -71, -51, -82, -51, -86})));
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13841, new byte[]{23, -40, 23, -64, 23, -56, 23, -14, 23, -40, 23, -50, 23, -59, 23, -56, 23, -44, 23, -52, 23, -41})));
        String strOptString2 = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5140, new byte[]{63, -103, 63, -127, 63, -119, 63, -77, 63, -118, 63, -119, 63, -99, 63, -121, 63, -107}));
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(strOptString2);
        }
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-17306), new byte[]{-106, -12, -106, -19, -106, -26, -106, -35, -106, -31, -106, -19, -106, -20, -106, -10, -106, -25, -106, -20, -106, -10}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 15245, new byte[0])).replace(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-31555), new byte[]{2, 65, 2, 8, 2, 7, 2, 23, 2, 19, 2, 89}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 12942, new byte[0])));
        JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24677), new byte[]{-50, 17, -25, 92, 115, -3, 57, -109, 28, -109, 14, 1, 7, 85, -125, -61, 65, -71, 32, -114, -112, 7, 72, 81, -92, 67, 82, 126, 41, 107, 20, -30, -118, 56, -59, 69, -30, -30}));
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < jSONArray.length()) {
            arrayList.add(jSONArray.getJSONObject(i3));
            i3++;
            int i4 = oOoO0O0O0o0oOoOoO0;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i4, 72, 7, 1, i4) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                switch (1540920823 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) {
                    case -1849637202:
                        i = oOoO0O0O0o0oOoOoO0 + 186;
                        break;
                    case -145777978:
                        i = oOoO0O0O0o0oOoOoO0 + 250;
                        break;
                    case -68313674:
                        i = ((oOoO0O0O0o0oOoOoO0 + 242) & (-2)) + 26;
                        break;
                    case 590605942:
                        i = oOoO0O0O0o0oOoOoO0 + 212;
                        break;
                    case 1540920823:
                        i = oOoO0O0O0o0oOoOoO0 + 184;
                        break;
                    default:
                        i = oOoO0O0O0o0oOoOoO0 + 154;
                        break;
                }
                oOoO0O0O0o0oOoOoO0 = i & (-2);
            }
        }
        Collections.sort(arrayList, new oO0o0O0O0o0o0oOo0o(this));
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            JSONObject jSONObject2 = (JSONObject) obj;
            String strOptString3 = jSONObject2.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7685, new byte[]{111, 71, -73, -11, -37, -89, -19, -128}));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 22604, new byte[]{-39, 16, -39, 19}), jSONObject2.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 17024, new byte[]{91, -23, 91, -8, 91, -21, 91, -22, 91, -4, 91, -58, 91, -8, 91, -23, 91, -16})));
            jSONObject3.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26331, new byte[]{13, 92, -122, -17, -61, 60}), jSONObject2.optBoolean(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22129, new byte[]{-73, 107, -73, 119, -73, 120, -73, 127, -73, 107, -73, 84, -73, 120, -73, 104, -73, 116, -73, 116, -73, 97, -73, 90, -73, 99, -73, 115, -73, 105})));
            jSONObject3.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5142, new byte[]{121, 66, 60, -15}), jSONObject2.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 1899, new byte[]{13, -17, 6, -90, -125, 0, 65, -44, -96, -67, -48, 30, -24, 69})));
            jSONObject3.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26096, new byte[]{-100, -60, -100, -61}), jSONObject2.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-21843), new byte[]{-30, -86, 113, 11, 56, -42, -100, 60})));
            jSONObject3.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12479, new byte[]{-62, 41, -31, 78}), jSONObject2.optBoolean(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1127), new byte[]{53, -51, 53, -35, 53, -51, 53, -51, 53, -36, 53, -25, 53, -56, 53, -33, 53, -42, 53, -58, 53, -46, 53, -62})));
            this.o0o0o0oOoO0oOo0OoO.put(strOptString3, jSONObject3);
            arrayList2.add(strOptString3);
            arrayList3.add(jSONObject2.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14354, new byte[]{31, -60, 31, -62, 31, -33})));
            oOoO0O0O0o0oOoOoO0 = 30;
            if ((46 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                int iOo0Oo0o0O0Oo0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-451579622);
                oOoO0O0O0o0oOoOoO0 = (iOo0Oo0o0O0Oo0O0O0o != -1980221205 ? iOo0Oo0o0O0Oo0O0O0o != -637940399 ? iOo0Oo0o0O0Oo0O0O0o != -451579622 ? oOoO0O0O0o0oOoOoO0 + 144 : oOoO0O0O0o0oOoOoO0 + 236 : ((oOoO0O0O0o0oOoOoO0 + 84) & (-2)) + 230 : oOoO0O0O0o0oOoOoO0 + 112) & (-2);
            }
        }
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(oo0o0o0o0oooo0o0oo, TextUtils.join(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17138), new byte[]{71, -52, 71, -52, 71, -52}), arrayList2));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0O0oO0O0oO0O0o0Oo(oo0o0o0o0oooo0o0oo, TextUtils.join(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24617, new byte[]{49, 30, 49, 31, 49, 28}), arrayList3));
        return com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(oo0o0o0o0oooo0o0oo);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String homeContent(boolean r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.AppV7.homeContent(boolean):java.lang.String");
    }

    public String homeVideoContent() throws JSONException, NumberFormatException {
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23405), new byte[]{126, 123, 126, 105, 126, 101, 126, 97, 126, 82, 126, 122, 126, 102, 126, 106, 126, 100, 126, 111, 126, 92, 126, 110, 126, 108, 126, 119, 126, 115}), new JSONObject().put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15093, new byte[]{-45, 58, -45, 54}), 1)).optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 22645, new byte[]{-79, 114, -79, 118, -79, 96, -79, 116}))));
    }

    public void init(Context context, String str) throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int iOo0Oo0o0O0Oo0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 2005629776;
        oOoO0O0O0o0oOoOoO0 = (iOo0Oo0o0O0Oo0O0O0o != 569172946 ? iOo0Oo0o0O0Oo0O0O0o != 2005629776 ? oOoO0O0O0o0oOoOoO0 + 200 : oOoO0O0O0o0oOoOoO0 + 190 : oOoO0O0O0o0oOoOoO0 + 70) & (-2);
        super.init(context, str);
        switch ((-2068391494) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) {
            case -2134095990:
                i = ((oOoO0O0O0o0oOoOoO0 + 68) & (-2)) + 158;
                break;
            case -2068391494:
                i = oOoO0O0O0o0oOoOoO0 + 204;
                break;
            case 291442942:
                i = oOoO0O0O0o0oOoOoO0 + 214;
                break;
            case 1021585806:
                i = oOoO0O0O0o0oOoOoO0 + 114;
                break;
            default:
                i = oOoO0O0O0o0oOoOoO0 + 148;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i & (-2);
        JSONObject jSONObject = new JSONObject(new String(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(str))));
        switch ((-1509838196) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1629217714:
                i2 = ((oOoO0O0O0o0oOoOoO0 + 226) & (-2)) + 46;
                break;
            case -1509838196:
                i2 = oOoO0O0O0o0oOoOoO0 + 218;
                break;
            case 1002785704:
                i2 = ((oOoO0O0O0o0oOoOoO0 + 16) & (-2)) + 136;
                break;
            case 1307554175:
                i2 = oOoO0O0O0o0oOoOoO0 + 168;
                break;
            case 1937221872:
                i2 = ((oOoO0O0O0o0oOoOoO0 + 252) & (-2)) + 198;
                break;
            default:
                i2 = oOoO0O0O0o0oOoOoO0 + 118;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i2 & (-2);
        this.O0OoO0OoOoOo0oO0oO = jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22808, new byte[]{106, 17, 106, 23, 106, 8, 106, 14}));
        byte[] bArr = {127, 84, 127, 89, 127, 90};
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15571);
        switch ((-1041456179) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o()) {
            case -1429992694:
                i3 = oOoO0O0O0o0oOoOoO0 + 140;
                break;
            case -1041456179:
                i3 = oOoO0O0O0o0oOoOoO0 + 62;
                break;
            case 319786501:
                i3 = oOoO0O0O0o0oOoOoO0 + 232;
                break;
            case 1820797732:
                i3 = ((oOoO0O0O0o0oOoOoO0 + 164) & (-2)) + 48;
                break;
            case 2023148209:
                i3 = oOoO0O0O0o0oOoOoO0 + 182;
                break;
            default:
                i3 = oOoO0O0O0o0oOoOoO0 + 206;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i3 & (-2);
        this.O0o0oOoOo0oOoO0o0O = jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(iO0O0oO0O0oO0O0o0Oo, bArr));
        int iOo0Oo0o0O0Oo0O0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 1397362505;
        oOoO0O0O0o0oOoOoO0 = (iOo0Oo0o0O0Oo0O0O0o2 != -1824933085 ? iOo0Oo0o0O0Oo0O0O0o2 != 1397362505 ? oOoO0O0O0o0oOoOoO0 + 112 : oOoO0O0O0o0oOoOoO0 + 36 : oOoO0O0O0o0oOoOoO0 + 26) & (-2);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10189), new byte[]{66, 56, 66, 52, 66, 51, 66, 55, 66, 49, 66, 39, 66, 37}));
        byte[] bArr2 = {40, -46, 40, -41, 40, -62, 40, -41};
        switch (222786531 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) {
            case -1818464319:
                i4 = ((oOoO0O0O0o0oOoOoO0 + 12) & (-2)) + 142;
                break;
            case -240552367:
                i4 = ((oOoO0O0O0o0oOoOoO0 + 92) & (-2)) + 66;
                break;
            case 222786531:
                i4 = oOoO0O0O0o0oOoOoO0 + 248;
                break;
            case 733854292:
                i4 = ((oOoO0O0O0o0oOoOoO0 + 48) & (-2)) + 196;
                break;
            case 1248753753:
                i4 = oOoO0O0O0o0oOoOoO0 + 100;
                break;
            default:
                i4 = oOoO0O0O0o0oOoOoO0 + 144;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i4 & (-2);
        int iO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 19389;
        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1885492045;
        oOoO0O0O0o0oOoOoO0 = (iO0O0oO0O0oO0O0o0Oo2 != -1010544664 ? iO0O0oO0O0oO0O0o0Oo2 != -935626284 ? iO0O0oO0O0oO0O0o0Oo2 != 1885492045 ? oOoO0O0O0o0oOoOoO0 + 96 : oOoO0O0O0o0oOoOoO0 + 44 : oOoO0O0O0o0oOoOoO0 + 234 : oOoO0O0O0o0oOoOoO0 + 100) & (-2);
        this.O0O0o0OoOo0oO0oO0o = jSONObject.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(iO0O0o0OoOo0oO0oO0o, bArr2));
        byte[] bArr3 = {-79, 51, -79, 30, -79, 28, -79, 7, -79, 17, -79, 27, -79, 2, -79, 90, -79, 44, -79, 0, -79, 10, -79, 30};
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25707;
        switch ((-1622815083) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1622815083:
                i5 = oOoO0O0O0o0oOoOoO0 + 252;
                break;
            case -1452572651:
                i5 = ((oOoO0O0O0o0oOoOoO0 + 62) & (-2)) + 60;
                break;
            case -101589626:
                i5 = oOoO0O0O0o0oOoOoO0 + 238;
                break;
            case 1207911252:
                i5 = ((oOoO0O0O0o0oOoOoO0 + 42) & (-2)) + 4;
                break;
            case 1319639456:
                i5 = oOoO0O0O0o0oOoOoO0 + 164;
                break;
            default:
                i5 = oOoO0O0O0o0oOoOoO0 + 254;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i5 & (-2);
        String strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(iO0o0o0oOoO0oOo0OoO, bArr3);
        String strO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32658, new byte[]{66, -123, 66, -108, 66, -119, 66, -123, 66, -34, 66, -127, 66, -99, 66, -112, 66, -104, 66, -97});
        switch (1329563805 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1611347688:
                i6 = ((oOoO0O0O0o0oOoOoO0 + 120) & (-2)) + 170;
                break;
            case -708218189:
                i6 = oOoO0O0O0o0oOoOoO0 + 96;
                break;
            case -648942837:
                i6 = ((oOoO0O0O0o0oOoOoO0 + 250) & (-2)) + 136;
                break;
            case -394648387:
                i6 = ((oOoO0O0O0o0oOoOoO0 + 108) & (-2)) + 154;
                break;
            case 1329563805:
                i6 = oOoO0O0O0o0oOoOoO0 + 126;
                break;
            default:
                i6 = oOoO0O0O0o0oOoOoO0 + 46;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i6 & (-2);
        HashMap map = this.O0oOoOoO0O0O0O0o0O;
        map.put(strO0oO0oO0O0oO0O0O0o, strO0O0o0OoOo0oO0oO0o);
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObjectOptJSONObject.optString(next);
                if (next.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31060, new byte[]{-56, 88, -56, 79, -56, 83, -56, 86, -56, 94, -56, 23, -56, 78, -56, 83, -56, 87, -56, 95}))) {
                    this.oO0o0O0O0o0o0oOo0o = strOptString.getBytes();
                }
                if (next.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-19324), new byte[]{64, 78, 64, 84, 64, 17, 64, 84, 64, 94}))) {
                    this.o0o0oO0o0O0O0OoOo0 = strOptString.getBytes();
                    String strOO0OoOoO0o0Oo0Oo0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7663, new byte[]{-38, 41, -38, 56, -38, 35, -38, 23, -38, 56, -38, 41, -38, 60, -38, 32})));
                    if (strOO0OoOoO0o0Oo0Oo0o == null) {
                        strOO0OoOoO0o0Oo0Oo0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18066), new byte[]{-103, -32, -103, -86, -103, -84, -103, -72, -103, -86, -103, -27, -103, -88, -103, -72, -103, -73, -103, -23, -103, -69, -103, -70}) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(22) + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20057, new byte[]{-27, 100, -27, 100, -27, 118}) + strOptString + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13506), new byte[]{81, 25}) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(22) + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16398, new byte[]{-53, 79, -27, -124, -14, -13, 121, 12, -68, -42, -34, 40, 111, 72, 55, -72, -101, -86, 77, -107, -90, -103});
                        String strOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30527), new byte[]{-10, 98, -10, 114, -10, 106, -10, 95, -10, 119, -10, 103, -10, 113, -10, 108})));
                        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
                            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(strOOo0Oo0oO0Oo0O0Oo0, strOO0OoOoO0o0Oo0Oo0o);
                        }
                    }
                    this.O0O0o0OoOo0oO0oO0o.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17067, new byte[]{13, -45, 13, -62, 13, -39, 13, -19, 13, -62, 13, -45, 13, -58, 13, -38}), strOO0OoOoO0o0Oo0Oo0o);
                }
                map.put(next, strOptString);
            }
        }
        String strOptString2 = jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-23739), new byte[]{-43, -93, -43, -72, -43, -90, -43, -74}));
        try {
            switch (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1610068871) {
                case -1091870089:
                    oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 136) & (-2);
                    break;
                case -904387206:
                    oOoO0O0O0o0oOoOoO0 = (((oOoO0O0O0o0oOoOoO0 + 112) & (-2)) + 68) & (-2);
                    break;
                case 649226796:
                    oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 150) & (-2);
                    break;
                case 1593835755:
                    oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 114) & (-2);
                    break;
                case 1610068871:
                    oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 38) & (-2);
                    break;
                default:
                    oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 130) & (-2);
                    break;
            }
            String strO0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(strOptString2, oOo0Oo0oO0Oo0O0Oo0());
            switch (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1820001200) {
                case -949804059:
                case 689731903:
                    oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 200) & (-2);
                    break;
                case -313064805:
                    oOoO0O0O0o0oOoOoO0 = (((oOoO0O0O0o0oOoOoO0 + 160) & (-2)) + 226) & (-2);
                    break;
                case 359922333:
                    oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 158) & (-2);
                    break;
                case 1820001200:
                    oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 110) & (-2);
                    break;
                default:
                    oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 8) & (-2);
                    break;
            }
            String strTrim = strO0oOoOoO0O0O0O0o0O.trim();
            int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-268811275);
            if (iO0o0o0oOoO0oOo0OoO2 == -1077838590) {
                oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 186) & (-2);
            } else if (iO0o0o0oOoO0oOo0OoO2 == -399886148) {
                oOoO0O0O0o0oOoOoO0 = (((oOoO0O0O0o0oOoOoO0 + 46) & (-2)) + 46) & (-2);
            } else if (iO0o0o0oOoO0oOo0OoO2 != -268811275) {
                oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 202) & (-2);
            } else {
                oOoO0O0O0o0oOoOoO0 = (oOoO0O0O0o0oOoOoO0 + 240) & (-2);
            }
            byte[] bArrO0OoOoOo0O0OoOoOo0 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(strTrim, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26288), new byte[]{-59, -48, -59, -64, -59, -61, -59, -60, -59, -126}), new JSONObject().put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 2105, new byte[]{88, 66, 44, 126, 22, 101, -117, 103, -59, -20, 98, -84}), this.O0o0oOoOo0oOoO0o0O));
            Charset charset = StandardCharsets.UTF_8;
            JSONArray jSONArray = new JSONArray(new String(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(new String(bArrO0OoOoOo0O0OoOoOo0, charset)), charset));
            URI uri = new URI(this.O0OoO0OoOoOo0oO0oO);
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                String str2 = jSONArray.optString(i7) + uri.getPath();
                try {
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0 && com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) ? com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(str2 + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 19205, new byte[]{66, 111, 66, 55, 66, 117, 66, 108, 66, 37, 66, 38, 66, 50, 66, 50, 66, 41, 66, 61, 66, 37, 66, 57, 66, 19, 66, 36, 66, 32, 66, 41, 66, 63}), null, Collections.singletonMap(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14759), new byte[]{-96, -86, -48, 28, 104, 82, -76, 105, 90, 32, -83, 103, -42, -28, -21, 36, -11, -50, -6, -92}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27967), new byte[]{-10, 60, -10, 25, -10, 10, -10, 12, -10, 87, -10, 75, -10, 86, -10, 73, -10, 73, -10, 88, -10, 80, -10, 28, -10, 25, -10, 10, -10, 12, -10, 66, -10, 17, -10, 23, -10, 81}))).o0OoO0oO0oOoO0O0oO : 0) == 200) {
                    this.O0OoO0OoOoOo0oO0oO = str2;
                    return;
                }
                continue;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final JSONObject o0OoO0oO0oOoO0O0oO(String str, JSONObject jSONObject) throws JSONException, NumberFormatException {
        String strEncodeToString;
        JSONObject jSONObjectPut = new JSONObject().put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-216), new byte[]{73, 39, 73, 47, 73, 62, 73, 34, 73, 37, 73, 46}), str).put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 18933, new byte[]{-70, -98, -70, -101, -70, -114, -70, -101}), new JSONObject().put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-13383), new byte[]{95, -58, 95, -35, 95, -39, 95, -41, 95, -36}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 25283, new byte[0]))).put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6664, new byte[]{19, -61, 19, -45, 19, -46, 19, -58}), System.currentTimeMillis());
        JSONObject jSONObject2 = jSONObjectPut.getJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18743, new byte[]{36, 18, 36, 22, 36, 0, 36, 20}));
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject2.put(next, jSONObject.get(next));
        }
        byte[] bArrV7d = null;
        byte[] bArrV7e = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0 ? null : MyCrypto.v7e(this.oO0o0O0O0o0o0oOo0o, this.o0o0oO0o0O0O0OoOo0, jSONObjectPut.toString().getBytes(), (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) ? oO0Oo0o0oO0o0Oo0Oo.o0o0oO0o0O0O0OoOo0() : null);
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) {
            String[] strArr = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
            strEncodeToString = Base64.encodeToString(bArrV7e, 10);
        } else {
            strEncodeToString = null;
        }
        String strOO0O0O0O0oOoO0O0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(this.O0OoO0OoOoOo0oO0oO + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23886), new byte[]{58, 11, 58, 83, 58, 17, 58, 8, 58, 76, 58, 78, 58, 69, 58, 80}), strEncodeToString.replace(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11876, new byte[]{-27, -42}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-12999), new byte[0])), this.O0oOoOoO0O0O0O0o0O));
        if (strOO0O0O0O0oOoO0O0Oo.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2298, new byte[]{-27, 12}))) {
            return new JSONObject(strOO0O0O0O0oOoO0O0Oo);
        }
        String[] strArrSplit = strOO0O0O0O0oOoO0O0Oo.split(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 29568, new byte[]{112, -47, 112, -14, 112, -28, 112, -36, 112, -23, 112, -23, 112, -16, 112, -60, 112, -33, 112, -113, 112, -24, 112, -43, 112, -37, 112, -44, 112, -20, 112, -117, 112, -59, 112, -105, 112, -16, 112, -110}), 2);
        int i = Integer.parseInt(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(strArrSplit[1]));
        byte[] bArrO0OoOoOo0O0OoOoOo0 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(strArrSplit[0].substring(0, i), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28126), new byte[]{113, -41, 56, -85, 28, 29, 14, 64, 7, 44}), null);
        byte[] bArr = this.oO0o0O0O0o0o0oOo0o;
        byte[] bArr2 = this.o0o0oO0o0O0O0OoOo0;
        String str2 = new String(bArrO0OoOoOo0O0OoOoOo0, StandardCharsets.UTF_8);
        String strSubstring = strArrSplit[0].substring(i);
        String strO0o0oO0o0O0O0OoOo0 = (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) ? oO0Oo0o0oO0o0Oo0Oo.o0o0oO0o0O0O0OoOo0() : null;
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) {
            bArrV7d = MyCrypto.v7d(bArr, bArr2, str2, strSubstring, strO0o0oO0o0O0O0OoOo0);
        }
        return new JSONObject(new String(bArrV7d));
    }

    public final Map oOo0Oo0oO0Oo0O0Oo0() {
        int i;
        byte[] bArr = {62, 83, 62, 84, 62, 65, 62, 87, 62, 15, 62, 66, 62, 71, 62, 68, 62, 64, 62, 91};
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 598249373;
        oOoO0O0O0o0oOoOoO0 = (iO0O0oO0O0oO0O0o0Oo != 379621726 ? iO0O0oO0O0oO0O0o0Oo != 598249373 ? oOoO0O0O0o0oOoOoO0 + 12 : oOoO0O0O0o0oOoOoO0 + 184 : ((oOoO0O0O0o0oOoOoO0 + 66) & (-2)) + 162) & (-2);
        String strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23888), bArr);
        byte[] bArr2 = {-71, -43, -71, -45, -71, -59, -71, -46, -71, -115, -71, -63, -71, -57, -71, -59, -71, -50, -71, -44};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2072184836);
        oOoO0O0O0o0oOoOoO0 = (iOOoO0O0O0o0oOoOoO0 != -2072184836 ? iOOoO0O0O0o0oOoOoO0 != -9727335 ? iOOoO0O0O0o0oOoOoO0 != 613004300 ? oOoO0O0O0o0oOoOoO0 + 254 : ((oOoO0O0O0o0oOoOoO0 + 182) & (-2)) + 176 : ((oOoO0O0O0o0oOoOoO0 + 30) & (-2)) + 62 : oOoO0O0O0o0oOoOoO0 + 104) & (-2);
        int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14412;
        switch ((-795493830) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1483099223:
                i = ((oOoO0O0O0o0oOoOoO0 + 40) & (-2)) + 230;
                break;
            case -1281614910:
                i = oOoO0O0O0o0oOoOoO0 + 226;
                break;
            case -829015852:
                i = oOoO0O0O0o0oOoOoO0 + 246;
                break;
            case -795493830:
                i = oOoO0O0O0o0oOoOoO0 + 90;
                break;
            case 1916191035:
                i = oOoO0O0O0o0oOoOoO0 + 74;
                break;
            default:
                i = oOoO0O0O0o0oOoOoO0 + 180;
                break;
        }
        oOoO0O0O0o0oOoOoO0 = i & (-2);
        String strO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(iOOoO0O0O0o0oOoOoO02, bArr2);
        byte[] bArr3 = {3, -59, -127, -95, 64, -110, -96, 4, -48, 23, 104, 47, 52, 32, 26, 54, 13, 50, -122, -95, -61, 104, 97, -60, -80, -79, 88, 26, 44, 64, 22, 32, -117, 100, -59, -23, -30, -22};
        int iO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-1754810494);
        oOoO0O0O0o0oOoOoO0 = (iO0O0o0OoOo0oO0oO0o != -1754810494 ? iO0O0o0OoOo0oO0oO0o != -496784288 ? oOoO0O0O0o0oOoOoO0 + 120 : oOoO0O0O0o0oOoOoO0 + 142 : oOoO0O0O0o0oOoOoO0 + 228) & (-2);
        return Collections.singletonMap(strO0oO0oO0O0oO0O0O0o, (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(strO0O0o0OoOo0oO0oO0o, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13572), bArr3), this.O0oOoOoO0O0O0O0o0O));
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        String strO0oOoOoO0O0O0O0o0O;
        String strO0OoO0OoOoOo0oO0oO;
        HashMap map = new HashMap();
        try {
            if (this.o0o0o0oOoO0oOo0OoO.has(str)) {
                JSONObject jSONObject = this.o0o0o0oOoO0oOo0OoO.getJSONObject(str);
                String strOptString = jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-26659), new byte[]{-47, 73, -47, 68}));
                if (!strOptString.isEmpty()) {
                    for (String str3 : strOptString.trim().split(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 5779, new byte[]{41, 40}))) {
                        if (!str3.isEmpty()) {
                            String[] strArrSplit = str3.trim().split(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2163), new byte[]{108, 62, -74, 34}));
                            if (strArrSplit.length == 1) {
                                map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 3941, new byte[]{7, -35, -125, -73, -63, -121, -32, -125, 112, 85, 56, 125, -100, 121, 78, 106, -89, 105, 83, -9}), strArrSplit[0]);
                            } else if (strArrSplit.length == 2) {
                                map.put(strArrSplit[0], strArrSplit[1]);
                            }
                        }
                    }
                }
                if (!((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) ? com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0o0O0oOoOoO0OoOo(str2) : false)) {
                    String strOptString2 = jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30888), new byte[]{1, 110, 0, -4}));
                    String strOptString3 = jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-10312), new byte[]{65, -23, 65, -5, 65, -8}));
                    boolean zIsEmpty = strOptString3.isEmpty();
                    if (jSONObject.optBoolean(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11026, new byte[]{22, -85, 22, -69}))) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20359, new byte[]{88, -15, 88, -10, 88, -24}), str2);
                        jSONObject2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21455), new byte[]{40, -123, 40, -103, 40, -108, 40, -116, 40, -112, 40, -121, 40, -86, 40, -106, 40, -102, 40, -111, 40, -112}), jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11318), new byte[]{-71, 96, -36, -27})));
                        JSONObject jSONObjectO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 18884, new byte[]{-123, -19, 66, -86, -95, 4, -48, -63, 104, 60, 52, 88, -102, 73, -51, 123, 102, -28, 51, 48, 25, -46, 12, -75, 6, 55, 3, 85, 1, -22, -128, -92, -64, 57, 96, 70, 48, 107, 24, 96}), jSONObject2);
                        String strO0oOoOoO0O0O0O0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(strOptString2 + jSONObjectO0OoO0oO0oOoO0O0oO.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3652, new byte[]{38, 125, 19, 109, 9, -14, -124, -94})), oOo0Oo0oO0Oo0O0Oo0());
                        String strO0OoO0OoOoOo0oO0oO2 = O0OoO0OoOoOo0oO0oO(strO0oOoOoO0O0O0O0o0O2);
                        strO0oOoOoO0O0O0O0o0O = (!strO0OoO0OoOoOo0oO0oO2.isEmpty() || zIsEmpty) ? strO0oOoOoO0O0O0O0o0O2 : com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(strOptString3 + jSONObjectO0OoO0oO0oOoO0O0oO.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5668, new byte[]{71, -16, 71, -11, 71, -32, 71, -11})), oOo0Oo0oO0Oo0O0Oo0());
                        strO0OoO0OoOoOo0oO0oO = strO0OoO0OoOoOo0oO0oO2;
                    } else {
                        strO0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(strOptString2 + str2, oOo0Oo0oO0Oo0O0Oo0());
                        strO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO(strO0oOoOoO0O0O0O0o0O);
                        if (strO0OoO0OoOoOo0oO0oO.isEmpty() && !zIsEmpty) {
                            strO0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(strOptString3 + str2, oOo0Oo0oO0Oo0O0Oo0());
                        }
                    }
                    if (strO0OoO0OoOoOo0oO0oO.isEmpty()) {
                        strO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO(strO0oOoOoO0O0O0O0o0O);
                    }
                    if (!strO0OoO0OoOoOo0oO0oO.isEmpty()) {
                        str2 = strO0OoO0OoOoOo0oO0oO;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOo0OoOo0o0o0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(), 0), str2), map));
    }

    public String searchContent(String str, boolean z) throws JSONException, NumberFormatException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29570, new byte[]{110, -119, 110, -98}), 1);
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25155), new byte[]{105, 2, 52, -34, -102, 37, -51, 90}), str);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1608, new byte[]{-113, -85, -113, -67, -113, -71, -113, -86, -113, -69, -113, -80}), jSONObject).optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32336, new byte[]{-35, 27, -35, 31, -35, 9, -35, 29}))));
    }
}
