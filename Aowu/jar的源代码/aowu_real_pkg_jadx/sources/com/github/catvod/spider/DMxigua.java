package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.OoO0oO0O0oO0O0oO0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class DMxigua extends Spider {
    public static int o0o0o0oOoO0oOo0OoO = 924253090;
    public String O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22650), new byte[]{77, 61, 77, 33, 77, 33, 77, 37, 77, 38, 77, 111, 77, 122, 77, 122, 77, 45, 77, 50, 77, 54, 77, 33, 77, 120, 77, 35, 77, 60, 77, 49, 77, 48, 77, 58, 77, 123, 77, 55, 77, 47, 77, 54, 77, 49, 77, 59, 77, 123, 77, 59, 77, 48, 77, 33});
    public String O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14147), new byte[]{67, -53, 33, -91, -112, -100, 72, 4, 36, 73, 18, 39, -119, 33, 68, -88, 34, 48, -111, 85, 72, -15, 36, 60, -110, 77, 73, 113, 36, -92, 18, 37, -119, 12, -60, -23, -30, 47, -15, 71, 120, -13, 60, 59, 30, 80, 15, 125, 7, -26, 3, -86, -127, -52, -64, -110, 96, 23, 48, 81, -104, 49, 76, 108, -90, 104, 83, 117, -87, -28, -44, -78, 106, 79});
    public String O0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6674), new byte[]{-33, -47, -33, -51, -33, -51, -33, -55, -33, -54, -33, -125, -33, -106, -33, -106, -33, -50, -33, -50, -33, -50, -33, -105, -33, -38, -33, -41, -33, -63, -33, -34, -33, -38, -33, -51, -33, -105, -33, -38, -33, -42, -33, -44});

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26668, new byte[]{125, 63, 62, -36, -97, 34, 79, -52}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4665), new byte[]{-123, -86}));
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4069, new byte[]{-121, -70, -61, -127, 97, -107, -80, -112, -40, 19, -20, 80}), str);
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27912, new byte[]{-37, -70, 109, -121, -74, -101, -37, 15, -19, -40, 118, -84}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6854, new byte[]{-82, 102}));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9920), new byte[]{-91, 81, -91, 65, -91, 68, -91, 71}), str2);
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12766, new byte[]{-108, 77, -108, 72, -108, 76, -108, 72, -108, 85}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8765), new byte[]{-89, -104, -89, -100}));
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 170, new byte[]{79, 12, -89, -47, -45, -74, -23, -117, -12, -125, 122, 26, -67, 90, 94, -5}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-785), new byte[]{-34, -90, -34, -86}));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0oOoOoO0O0O0O0o0O);
        String strOo0Oo0o0oOoO0O0o0o = O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-60, -69, -60, -11, -60, -28, -60, -3, -60, -69, -60, -11, -60, -7, -60, -28, -60, -53, -60, -27, -60, -31, -60, -15, -60, -26, -60, -19, -60, -53, -60, -9, -60, -11, -60, -26, -60, -32, -60, -5, -60, -5, -60, -6, -60, -53, -60, -8, -60, -3, -60, -25, -60, -32}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3863), sb), map2, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0oOoOoO0O0O0O0o0O));
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONObject(strOo0Oo0o0oOoO0O0o0o).getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13414), new byte[]{3, -73, 3, -85, 3, -71, 3, -80, 3, -87}));
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30175), new byte[]{46, -54, 46, -56, 46, -37, 46, -35, 46, -58, 46, -58, 46, -57, 46, -10, 46, -64, 46, -51}));
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(strOptString);
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16399), new byte[]{-69, 124, -69, 115, -69, 127, -69, 119})));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(o0OoO0oO0oOoO0O0oO(strOptString));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25681, new byte[]{-33, 113, -33, 124, -33, 117, -33, 96, -33, 90, -33, 107, -33, 100, -33, 104, -33, 96, -33, 118}));
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONArrayOptJSONArray.getString(0));
            }
            arrayList.add(oo0o0o0o0oooo0o0oo);
            i++;
            o0o0o0oOoO0oOo0OoO = 42;
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public String detailContent(List<String> list) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0oOoOoO0O0O0O0o0O);
        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12290), new byte[]{-125, 42, 65, -26, 32, -92, -112, 20, -56, 81, -28, 113, -14, 96, 121, 41}));
        int i = 0;
        sb.append(list.get(0));
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oO0o0o0oOoO0oOo0OoO = oO0o0O0oOoOoO0OoOo.o0o0o0oOoO0oOo0OoO(this.O0oOoOoO0O0O0O0o0O, sb.toString(), null);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(list.get(0));
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(oo0o0o0o0o0o0ooo0oO0o0o0oOoO0oOo0OoO.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24682, new byte[]{-73, 17, -73, 73, -73, 85, -73, 14, -73, 20, -73, 8, -73, 19, -73, 27})).O0oOoOoO0O0O0O0o0O());
        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(o0OoO0oO0oOoO0O0oO(list.get(0)));
        oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(oo0o0o0o0o0o0ooo0oO0o0o0oOoO0oOo0OoO.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11527), new byte[]{-58, -18, -58, -92, -58, -91, -58, -76, -58, -95, -58, -87, -58, -84, -58, -19, -58, -78, -58, -87, -58, -89, -58, -88, -58, -76, -58, -97, -58, -97, -58, -76, -58, -95, -58, -89, -58, -77})).O0oOoOoO0O0O0O0o0O());
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(oo0o0o0o0o0o0ooo0oO0o0o0oOoO0oOo0OoO.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15225), new byte[]{-1, -100, -1, -67, 127, -119, -65, -126, 95, -102, -81, -108, 87, -110, -85, -46, 85, -115, 42, -106, 21, 24, 10, -41, 5, 43, -126, -16, 65, 8, 32, -49, -112, 48, 72, 89, 36, 118, 18, 42, -119, 59, 68, -94, 34, 49})).O0oOoOoO0O0O0O0o0O());
        OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO = oo0o0o0o0o0o0ooo0oO0o0o0oOoO0oOo0OoO.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2045), new byte[]{2, 65, 2, 15, 2, 69, 2, 76, 2, 80, 2, 74, 2, 11, 2, 68, 2, 64, 2, 72, 2, 90, 2, 95, 2, 73, 2, 95, 2, 0, 2, 76, 2, 88, 2, 80, 2, 66, 2, 71, 2, 81, 2, 71, 2, 27, 2, 85, 2, 87, 2, 65, 2, 20, 2, 79, 2, 89, 2, 69, 2, 74, 2, 18, 2, 116, 2, 115, 2, 119, 2, 109, 2, 103, 2, 100, 2, 114, 2, 98}));
        ArrayList arrayList = new ArrayList();
        int size = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.size();
        while (i < size) {
            Object obj = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.get(i);
            i++;
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) obj;
            arrayList.add(oooo0o0o0o0oooooo0.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32444, new byte[]{5, -26, 5, -6, 5, -28, 5, -3, 5, -13})) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2023), new byte[]{127, -27}) + oooo0o0o0o0oooooo0.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4869), new byte[]{-4, -42, -4, -52, -4, -37, -4, -40})).split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21484), new byte[]{-40, -82}))[r4.length - 1]);
            if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1506374842);
                o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo != -1786692904 ? iO0O0oO0O0oO0O0o0Oo != -1506374842 ? iO0O0oO0O0oO0O0o0Oo != 1783794826 ? o0o0o0oOoO0oOo0OoO + 132 : o0o0o0oOoO0oOo0OoO + 138 : o0o0o0oOoO0oOo0OoO + 182 : ((o0o0o0oOoO0oOo0OoO + 180) & (-2)) + 114) & (-2);
            }
        }
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27312, new byte[]{88, -5, -124, -114, 91, -78, 71, 30}));
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18530), new byte[]{109, 78}), arrayList));
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) {
        int i;
        ArrayList arrayList = new ArrayList();
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15364, new byte[]{55, -52, 55, -64});
        byte[] bArr = {96, 82, 89, -124};
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-932481492);
        o0o0o0oOoO0oOo0OoO = (iO0Oo0o0O0o0o0o0O0o != -1952841636 ? (iO0Oo0o0O0o0o0o0O0o == -932481492 || iO0Oo0o0O0o0o0o0O0o != 242387733) ? o0o0o0oOoO0oOo0OoO + 114 : ((o0o0o0oOoO0oOo0OoO + 142) & (-2)) + 198 : ((o0o0o0oOoO0oOo0OoO + 190) & (-2)) + 72) & (-2);
        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29137);
        switch (563720237 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1900839918:
                i = ((o0o0o0oOoO0oOo0OoO + 22) & (-2)) + 114;
                break;
            case -363065493:
                i = ((o0o0o0oOoO0oOo0OoO + 106) & (-2)) + 86;
                break;
            case 563720237:
                i = o0o0o0oOoO0oOo0OoO + 10;
                break;
            case 585226220:
                i = ((o0o0o0oOoO0oOo0OoO + 74) & (-2)) + 22;
                break;
            case 1017872896:
                i = ((o0o0o0oOoO0oOo0OoO + 194) & (-2)) + 154;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 12;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strO0o0oO0o0O0O0OoOo0, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0Oo0o0O0o0o0o0O0o2, bArr), null));
        byte[] bArr2 = {-66, 9, 95, 65};
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14016;
        int iO0Oo0o0O0o0o0o0O0o3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1039764203;
        o0o0o0oOoO0oOo0OoO = (iO0Oo0o0O0o0o0o0O0o3 != 1039764203 ? iO0Oo0o0O0o0o0o0O0o3 != 1996093462 ? o0o0o0oOoO0oOo0OoO + 242 : o0o0o0oOoO0oOo0OoO + 254 : o0o0o0oOoO0oOo0OoO + 146) & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0O0oO0O0oO0O0o0Oo, bArr2);
        byte[] bArr3 = {-87, -82, -93, 97};
        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21811);
        int iO0Oo0o0O0o0o0o0O0o4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-331915082);
        o0o0o0oOoO0oOo0OoO = (iO0Oo0o0O0o0o0o0O0o4 != -1409995325 ? iO0Oo0o0O0o0o0o0O0o4 != -331915082 ? o0o0o0oOoO0oOo0OoO + 148 : o0o0o0oOoO0oOo0OoO + 124 : o0o0o0oOoO0oOo0OoO + 138) & (-2);
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOO0o0O0O0o0o0oOo0o, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0O0oO0O0oO0O0o0Oo2, bArr3), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14540, new byte[]{-93, 5, -93, 29}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8849), new byte[]{114, -96, -118, 98}), null));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public String homeVideoContent() {
        String str = this.O0oOoOoO0O0O0O0o0O;
        OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO = oO0o0O0oOoOoO0OoOo.o0o0o0oOoO0oOo0OoO(str, str, null).o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10551), new byte[]{-72, -92, 92, 43, -82, 78, 87, 100, 43, -91, -107, -89, -54, -125, -27, 3, 114, -41, 57, 41, 28, -35, -114, 50, 71, 71, -93, -75, 81, -12, -88, -59, -44, 19}));
        ArrayList arrayList = new ArrayList();
        int size = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.size();
        int i = 0;
        while (i < size) {
            Object obj = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.get(i);
            i++;
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) obj;
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            String[] strArrSplit = oooo0o0o0o0oooooo0.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28860), new byte[]{-5, -31, -5, -6, -5, -18, -5, -20})).split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7827), new byte[]{-57, 83}));
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(strArrSplit[strArrSplit.length - 1]);
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(oooo0o0o0o0oooooo0.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4283, new byte[]{101, 33, 101, 122, 101, 101, 101, 62, 101, 36, 101, 56, 101, 35, 101, 43})).O0oOoOoO0O0O0O0o0O());
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(o0OoO0oO0oOoO0O0oO(strArrSplit[strArrSplit.length - 1]));
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(oooo0o0o0o0oooooo0.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19823), new byte[]{-46, -31, -23, 19, -12, -46, 122, 62, 61, 2, -98, -30, -49, 42, 103, -62, -77, -1, 89, -117, -84, -99, 86, 29, 43, 19, 21, -22, 10, -82, -123, 0, -62, -98, 97, 41, 48, -34, -104, 63, -52, 70, -26, 116, 115, 120, -71, -4})).O0oOoOoO0O0O0O0o0O());
            arrayList.add(oo0o0o0o0oooo0o0oo);
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public void init(Context context, String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 138402324;
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != 138402324 ? iO0o0oOoOo0oOoO0o0O != 1612621077 ? o0o0o0oOoO0oOo0OoO : ((o0o0o0oOoO0oOo0OoO + 20) & (-2)) + 6 : o0o0o0oOoO0oOo0OoO + 36) & (-2);
        super.init(context, str);
        byte[] bArr = {69, 124, 34, -15, 17, 54, 8, -50, -124, 52, -62, 92, -31, 117};
        switch ((-519065774) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -2065002818:
                i = o0o0o0oOoO0oOo0OoO + 28;
                break;
            case -519065774:
                i = o0o0o0oOoO0oOo0OoO + 90;
                break;
            case 396039441:
                i = o0o0o0oOoO0oOo0OoO + 78;
                break;
            case 1278323750:
                i = ((o0o0o0oOoO0oOo0OoO + 166) & (-2)) + 244;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 6;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20103;
        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1005505522);
        o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo2 != -1005505522 ? iO0O0oO0O0oO0O0o0Oo2 != 1114903585 ? iO0O0oO0O0oO0O0o0Oo2 != 1732506849 ? o0o0o0oOoO0oOo0OoO + 196 : ((o0o0o0oOoO0oOo0OoO + 246) & (-2)) + 118 : ((o0o0o0oOoO0oOo0OoO + 88) & (-2)) + 14 : o0o0o0oOoO0oOo0OoO + 180) & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0O0oO0O0oO0O0o0Oo, bArr);
        switch ((-1519535065) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -2071876231:
                i2 = o0o0o0oOoO0oOo0OoO + 172;
                break;
            case -1519535065:
                i2 = o0o0o0oOoO0oOo0OoO + 100;
                break;
            case -1451239223:
                i2 = o0o0o0oOoO0oOo0OoO;
                break;
            case -412641914:
                i2 = o0o0o0oOoO0oOo0OoO + 250;
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 2;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i2 & (-2);
        if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(strOO0o0O0O0o0o0oOo0o).isEmpty()) {
            return;
        }
        byte[] bArr2 = {110, -92, 110, -116, 110, -102, 110, -118, 110, -125, 110, -112, 110, -121};
        switch (294959467 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -858919849:
                i3 = o0o0o0oOoO0oOo0OoO + 106;
                break;
            case -834802352:
                i3 = ((o0o0o0oOoO0oOo0OoO + 180) & (-2)) + 32;
                break;
            case 294959467:
                i3 = o0o0o0oOoO0oOo0OoO + 158;
                break;
            case 972292735:
                i3 = o0o0o0oOoO0oOo0OoO + 200;
                break;
            case 2105908255:
                i3 = o0o0o0oOoO0oOo0OoO + 254;
                break;
            default:
                i3 = o0o0o0oOoO0oOo0OoO + 142;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i3 & (-2);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12626), bArr2);
        switch ((-1747358811) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1747358811:
                i4 = o0o0o0oOoO0oOo0OoO + 216;
                break;
            case -1497402965:
                i4 = o0o0o0oOoO0oOo0OoO + 212;
                break;
            case -1153006395:
                i4 = o0o0o0oOoO0oOo0OoO + 228;
                break;
            case -1050394830:
                i4 = ((o0o0o0oOoO0oOo0OoO + 72) & (-2)) + 182;
                break;
            default:
                i4 = o0o0o0oOoO0oOo0OoO + 208;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i4 & (-2);
        JSONObject jSONObjectO0OoOoOo0O0OoOoOo0 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(strO0o0oO0o0O0O0OoOo0);
        byte[] bArr3 = {-5, -31, -5, -26, -5, -20};
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27847;
        int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 198733412;
        o0o0o0oOoO0oOo0OoO = (iO0o0o0oOoO0oOo0OoO2 != 198733412 ? iO0o0o0oOoO0oOo0OoO2 != 1159413421 ? iO0o0o0oOoO0oOo0OoO2 != 2100910770 ? o0o0o0oOoO0oOo0OoO + 248 : ((o0o0o0oOoO0oOo0OoO + 32) & (-2)) + 180 : o0o0o0oOoO0oOo0OoO + 28 : o0o0o0oOoO0oOo0OoO + 52) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0o0oOoO0oOo0OoO, bArr3);
        switch ((-900443542) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -900443542:
                i5 = o0o0o0oOoO0oOo0OoO + 210;
                i6 = i5 & (-2);
                break;
            case 219103917:
                i5 = o0o0o0oOoO0oOo0OoO + 52;
                i6 = i5 & (-2);
                break;
            case 1177895358:
                i5 = ((o0o0o0oOoO0oOo0OoO + 196) & (-2)) + 150;
                i6 = i5 & (-2);
                break;
            case 1560866645:
                i5 = ((o0o0o0oOoO0oOo0OoO + 216) & (-2)) + 56;
                i6 = i5 & (-2);
                break;
            default:
                i6 = (o0o0o0oOoO0oOo0OoO + 14) & (-2);
                break;
        }
        o0o0o0oOoO0oOo0OoO = i6;
        if (jSONObjectO0OoOoOo0O0OoOoOo0.has(strOO0o0o0O0O0oOoOo0o)) {
            switch ((-1731634313) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                case -1731634313:
                    i7 = o0o0o0oOoO0oOo0OoO + 78;
                    break;
                case -764996665:
                    i7 = ((o0o0o0oOoO0oOo0OoO + 160) & (-2)) + 10;
                    break;
                case -720382174:
                    i7 = ((o0o0o0oOoO0oOo0OoO + 140) & (-2)) + 16;
                    break;
                case 351016834:
                    i7 = ((o0o0o0oOoO0oOo0OoO + 66) & (-2)) + 242;
                    break;
                case 1441189881:
                    i7 = o0o0o0oOoO0oOo0OoO + 82;
                    break;
                default:
                    i7 = o0o0o0oOoO0oOo0OoO + 206;
                    break;
            }
            o0o0o0oOoO0oOo0OoO = i7 & (-2);
            this.O0OoO0OoOoOo0oO0oO = jSONObjectO0OoOoOo0O0OoOoOo0.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31373, new byte[]{99, -56, 99, -50, 99, -57}));
        }
        if (jSONObjectO0OoOoOo0O0OoOoOo0.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14755, new byte[]{124, 115, 124, 107, 124, 98}))) {
            this.O0o0oOoOo0oOoO0o0O = jSONObjectO0OoOoOo0O0OoOoOo0.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15819, new byte[]{-78, 92, -78, 69, -78, 79}));
        }
        if (jSONObjectO0OoOoOo0O0OoOoOo0.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18825), new byte[]{-66, -17, -66, -24, -66, -12, -66, -13}))) {
            this.O0oOoOoO0O0O0O0o0O = jSONObjectO0OoOoOo0O0OoOoOo0.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32063, new byte[]{0, 126, 0, 120, 0, 103, 0, 97}));
        }
    }

    public final String o0OoO0oO0oOoO0O0oO(String str) {
        int i;
        int i2;
        switch ((-745568115) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -2116829230:
                i = o0o0o0oOoO0oOo0OoO + 134;
                break;
            case -1974764423:
                i = ((o0o0o0oOoO0oOo0OoO + 234) & (-2)) + 212;
                break;
            case -1618386792:
                i = ((o0o0o0oOoO0oOo0OoO + 36) & (-2)) + 116;
                break;
            case -745568115:
                i = o0o0o0oOoO0oOo0OoO + 34;
                break;
            case -130890496:
                i = o0o0o0oOoO0oOo0OoO + 214;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 68;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        StringBuilder sb = new StringBuilder();
        String str2 = this.O0o0oOoOo0oOoO0o0O;
        switch ((-752291560) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -752291560:
                i2 = o0o0o0oOoO0oOo0OoO + 186;
                break;
            case -72451394:
                i2 = o0o0o0oOoO0oOo0OoO + 140;
                break;
            case 842474702:
                i2 = o0o0o0oOoO0oOo0OoO + 14;
                break;
            case 1866012213:
                i2 = ((o0o0o0oOoO0oOo0OoO + 236) & (-2)) + 216;
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 116;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i2 & (-2);
        sb.append(str2);
        sb.append(str);
        sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32127), new byte[]{124, 121, 124, 60, 124, 37, 124, 51}));
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 811497395;
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != 394042434 ? iO0o0oOoOo0oOoO0o0O != 811497395 ? iO0o0oOoOo0oOoO0o0O != 1644499992 ? o0o0o0oOoO0oOo0OoO + 226 : o0o0o0oOoO0oOo0OoO + 212 : o0o0o0oOoO0oOo0OoO + 62 : o0o0o0oOoO0oOo0OoO + 230) & (-2);
        return sb.toString();
    }

    public String playerContent(String str, String str2, List<String> list) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0oOoOoO0O0O0O0o0O);
        Matcher matcher = Pattern.compile(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5842), new byte[]{73, 116, 73, 17, 73, 11, 73, 113, 73, 93, 73, 67, 73, 77, 73, 21, 73, 15, 73, 125, 73, 123, 73, 2, 73, 126, 73, 9, 73, 8})).matcher(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-66, -84, -33, 52, -17, -45, -9, -75, 123, -102, 61, -37, 30, -101, 15, 16, 7, -50, -125, -16, -63, -116, 96, -104, -80, 21, -40, 73, 108, 123, 54, 97, -101, 115, 77, -36, -90, -79, -45, 6, -23, -62, -12, -71, -6, 1, -3, 83, 126, -60, 63, 56, -97, -44, 79, -65, -89, -42, -45, -104, 105, -97, 52, -117, 26, 27, -115, 83, 70, -94, -93, 35, -47, -56, -24, -92, -12, 79, -6, 81, 125, 98, -66, -3, -33, 47, -17, -47, 119, -76, -69, -101, 93, -55, 46, -55, 23, 75, 11, -114, -123, -17, -62, -55, 97, 20, -80, -45, -40, 60, -20, 94, -10, 99, 123, 110, 61, -9, 30, -99, 15, 8, 7, -44, -125, -27}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12084), sb, str2), null, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(this.O0oOoOoO0O0O0O0o0O)));
        if (!matcher.find()) {
            return O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25752, new byte[]{-50, 122, 30, 27, 26, -3, 26, -115, 20, -4, -64, -24}));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.O0OoO0OoOoOo0oO0oO);
        sb2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25026, new byte[]{23, -102}));
        sb2.append(matcher.group(1));
        String strO0OoOoO0OoO0o0O0Oo = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{19, -36, 19, -126, 19, -99, 19, -111, 19, -114, 19, -102, 19, -100, 19, -121, 19, -113, 19, -44, 19, -108, 19, -53, 19, -118, 19, -58}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4096, sb2);
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15609, new byte[]{-51, 6, -51, 33, -51, 52, -51, 34, -51, 122, -51, 23, -51, 50, -51, 49, -51, 53, -51, 46}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25409), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "哋哨哾哬哮哯員咮咻咡咼咭咢哜員哧哲哸哣哦咲哝哄咱咯咯咲咭咡咻哏哰哈咑咐咞咂哛咖咕咇咏哭哝哚哇响哾哓哕哿哜哆咜咅咂咉咑咏咋咚咓哳哱咒咊咈哩哢咯咩咪咫哯咋咨咩咠咧哠哶咔咼咧咽咾咵哾哯哫哤哳哪哵哨哷哖哇咷咄咄咂咒咈品哚哟哚哄哘哞哉咳咓咓哚哃哇哈哟哎哑哌哓哊")));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32201, new byte[]{-20, -77, -20, -123, -20, -123, -20, -121, -20, -105, -20, -127, -20, -107}), this.O0oOoOoO0O0O0O0o0O);
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(strO0OoOoO0OoO0o0O0Oo);
        o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(map);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        int i;
        OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO = oO0o0O0oOoOoO0OoOo.o0o0o0oOoO0oOo0OoO(this.O0oOoOoO0O0O0O0o0O, this.O0oOoOoO0O0O0O0o0O + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25364), new byte[]{-72, 41, -72, 116, -72, 97, -72, 100, -72, 112, -72, 96, -72, 104, -72, 62, -72, 127, -72, 50}) + oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str), null).o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1918, new byte[]{24, -23, -116, 47, -58, 85, 99, 63, -79, -6, -40, -85, -20, 21, -10, 31, 123, 108, -67, -29, 94, -74, -81, 10, 87, -46, 43, -11, -107, -128, -54, -97, 101, 8, -78, -55, 89, 126, 44, -50, 22, 121, 11, 95, -123, -6, 66, -70, -95, 12, -48, -47, -24, 116, 116, 64, -70, 127, -35, 120, 110, -15, 55, 111, 27, -56, 13, -92, 6, -115, 3, 25}));
        ArrayList arrayList = new ArrayList();
        int size = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.get(i2);
            i2++;
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) obj;
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            String[] strArrSplit = oooo0o0o0o0oooooo0.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6671), new byte[]{-5, -127, -5, -102, -5, -114, -5, -116})).split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3219), new byte[]{-43, 119}));
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(strArrSplit[strArrSplit.length - 1]);
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(oooo0o0o0o0oooooo0.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30881), new byte[]{6, 121, -125, 103, 65, -15, 32, -19, -112, 9, 72, 3})).O0oOoOoO0O0O0O0o0O());
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(o0OoO0oO0oOoO0O0oO(strArrSplit[strArrSplit.length - 1]));
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0O0OoO0OoOoOo0oO0oO = oooo0o0o0o0oooooo0.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18333), new byte[]{37, -110, -110, -86, 73, 14, 36, -48, -110, 117, 73, 89, 36, -9, -110, 44, 73, 8, -92, -31, 82, 44, 41, 71, 20, -3, 10, 39, 5, 64, 2, -13, 1, 59, 0, -35})).O0OoO0OoOoOo0oO0oO();
            if (oooo0o0o0o0oooooo0O0OoO0OoOoOo0oO0oO != null) {
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(oooo0o0o0o0oooooo0O0OoO0OoOoOo0oO0oO.oO0Oo0o0oO0o0Oo0Oo());
            }
            arrayList.add(oo0o0o0o0oooo0o0oo);
            if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                switch ((-8367241) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                    case -1810151528:
                        i = o0o0o0oOoO0oOo0OoO + 162;
                        break;
                    case -8367241:
                        i = o0o0o0oOoO0oOo0OoO + 20;
                        break;
                    case 161143847:
                        i = ((o0o0o0oOoO0oOo0OoO + 146) & (-2)) + 102;
                        break;
                    case 225859325:
                        i = o0o0o0oOoO0oOo0OoO + 110;
                        break;
                    case 1150764889:
                        i = ((o0o0o0oOoO0oOo0OoO + 168) & (-2)) + 192;
                        break;
                    default:
                        i = o0o0o0oOoO0oOo0OoO + 126;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i & (-2);
            }
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }
}
