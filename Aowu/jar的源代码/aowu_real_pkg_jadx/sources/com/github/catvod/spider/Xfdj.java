package com.github.catvod.spider;

import android.content.Context;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Xfdj extends Spider {
    public String O0o0oOoOo0oOoO0o0O;
    public Map O0OoO0OoOoOo0oO0oO = new LinkedHashMap();
    public final LinkedHashMap O0oOoOoO0O0O0O0o0O = new LinkedHashMap();

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws IllegalAccessException, JSONException, ClassNotFoundException, IllegalArgumentException {
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2026;
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0O0oO0O0oO0O0o0Oo, new byte[]{-54, 1, -54, 21, -54, 19, -54, 38});
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
        if (str.startsWith(strOO0o0o0O0O0oOoOo0o)) {
            com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();
            int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23389);
            com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
            if (str2.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iOOoO0O0O0o0oOoOoO0, new byte[]{4, 71}))) {
                return this.O0o0oOoOo0oOoO0o0O;
            }
            com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14966), new byte[]{45, -87, 45, -82});
        }
        boolean zEquals = str2.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24210), new byte[]{36, 18}));
        LinkedHashMap linkedHashMap = this.O0oOoOoO0O0O0O0o0O;
        if (zEquals) {
            linkedHashMap.put(str, new ArrayList());
        }
        List list = (List) linkedHashMap.get(str);
        if (list.size() > 1000) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24398), new byte[]{56, 91, 56, 92});
        }
        if (!str2.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27685, new byte[]{37, 31})) && list.isEmpty()) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9527, new byte[]{82, -102, 82, -100});
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2058, new byte[]{31, -67, 31, -95, 31, -81}), str);
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22515), new byte[]{67, -21, 33, -86}), str2);
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25949, new byte[]{-36, 34, -36, 49, -36, 53}), new JSONObject(map));
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30882, new byte[]{63, -24, 63, -24, 63, -15, 63, -9, 63, -21, 63, -9, 63, -1}), new JSONArray((Collection) list));
        JSONObject jSONObject2 = new JSONObject(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9100), new byte[]{-56, 124, -56, 127, -56, 105, -56, 121, -56, 124, -56, 117, -56, 107, -56, 97}), jSONObject));
        ArrayList arrayListO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o(jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29943), new byte[]{127, -21, 127, -22, 127, -16, 127, -9, 127, -20, 127, -15, 127, -6})), Long.class);
        if (arrayListO0O0o0OoOo0oO0oO0o != null) {
            list.addAll(arrayListO0O0o0OoOo0oO0oO0o);
        }
        linkedHashMap.put(str, list);
        if (!jSONObject2.optBoolean(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11464), new byte[]{69, 106, 69, 99, 69, 113, 69, 79, 69, 109, 69, 112, 69, 103}))) {
            linkedHashMap.put(str, new ArrayList());
        }
        jSONObject2.remove(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 760, new byte[]{-21, 9, -21, 8, -21, 18, -21, 21, -21, 14, -21, 19, -21, 24}));
        jSONObject2.remove(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20067), new byte[]{119, 69, 119, 77, 119, 92, 119, 99, 119, 70, 119, 90, 119, 78}));
        return jSONObject2.toString();
    }

    public String detailContent(List<String> list) throws IllegalAccessException, JSONException, ClassNotFoundException, IllegalArgumentException {
        this.O0OoO0OoOoOo0oO0oO.clear();
        String strO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29952), new byte[]{95, 90, -81, -6, -41, -69, -21, -122, -11, -102, 122, -107}), new JSONObject().put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14868, new byte[]{11, -118, 11, -107, 11, -104}), list.get(0)));
        JSONObject jSONObject = new JSONObject(strO0OoO0oO0oOoO0O0oO);
        this.O0o0oOoOo0oOoO0o0O = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4406), new byte[]{-100, -8, -100, -18, -100, -7, -100, -30, -100, -18, -100, -8, -100, -62, -100, -27, -100, -19, -100, -28}));
        this.O0OoO0OoOoOo0oO0oO = (Map) O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16789, new byte[]{114, -17, 114, -6, 114, -29, 114, -7, 114, -27, 114, -18, 114, -17, 114, -7})), Map.class);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o((oO0O0O0O0oOoO0O0Oo) O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(strO0OoO0oO0oOoO0O0oO, oO0O0O0O0oOoO0O0Oo.class));
    }

    public String homeContent(boolean z) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18144;
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iOOoO0O0O0o0oOoOoO0, new byte[]{-123, -42, -123, -48, -123, -47, -123, -40});
        JSONObject jSONObject = new JSONObject();
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
        return o0OoO0oO0oOoO0O0oO(strO0o0oO0o0O0O0OoOo0, jSONObject);
    }

    public void init(Context context, String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();
        super.init(context, str);
    }

    public final String o0OoO0oO0oOoO0O0oO(String str, JSONObject jSONObject) throws IllegalAccessException, JSONException, ClassNotFoundException, IllegalArgumentException {
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14885);
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0O0oO0O0oO0O0o0Oo, new byte[]{-113, -9, -113, -5, -113, -15, -113, -27});
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
        jSONObject.put(strO0o0oO0o0O0O0OoOo0, str);
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
        String string = jSONObject.toString();
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();
        String strO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(string.getBytes());
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3092);
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0Oo0o0O0o0o0o0O0o, new byte[]{-41, -96, -41, -65, -41, -66, -41, -79});
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0OoO0o0Oo0o0o0OoO(oO0Oo0o0oO0o0Oo0Oo.O0OoO0OoOoOo0oO0oO(strO0o0o0oOoO0oOo0OoO, strO0o0oO0o0O0O0OoOo02, null));
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        String[] strArrSplit = str2.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31851), new byte[]{-50, 60, -25, 126}));
        String str3 = (String) this.O0OoO0OoOoOo0oO0oO.get(strArrSplit[0]);
        if (str3 == null) {
            int i = ((Integer.parseInt(strArrSplit[0]) - 1) / 30) + 1;
            Map map = (Map) O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29383), new byte[]{25, -38, 25, -49, 25, -42, 25, -52, 25, -48, 25, -37, 25, -38, 25, -52}), new JSONObject().put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11371, new byte[]{-29, -39, -29, -58, -29, -53}), strArrSplit[1]).put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1888, new byte[]{-60, -51}), i)), Map.class);
            if (map != null) {
                this.O0OoO0OoOoOo0oO0oO.putAll(map);
            }
            str3 = (String) this.O0OoO0OoOoOo0oO0oO.get(strArrSplit[0]);
        }
        return o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30774), new byte[]{-11, 41, -11, 53, -11, 56, -11, 32}), new JSONObject().put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17509, new byte[]{-94, 42, -47, 69}), str3));
    }
}
