package com.github.catvod.spider.merge.o0O0oO0O0oO0O0o0Oo;

import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0o0o0oOoO0oOo0OoO;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class o0OoO0oO0oOoO0O0oO {
    public static final Gson o0OoO0oO0oOoO0O0oO = new Gson();
    public static O0O0o0OoOo0oO0oO0o oOo0Oo0oO0Oo0O0Oo0;

    public static ArrayList o0OoO0oO0oOoO0O0oO(String str) {
        if (str == null || str.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            Gson gson = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO;
            for (Map map : (List) o0OoO0oO0oOoO0O0oO.fromJson(str, new o0o0o0oOoO0oOo0OoO(new Type[]{new o0o0o0oOoO0oOo0OoO(new Type[]{String.class, String.class}, Map.class)}, List.class))) {
                String str2 = (String) map.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31397, new byte[]{-3, 115, -2, -17, 127, 42, 63, -58}));
                String str3 = (String) map.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13155, new byte[]{-97, -62, -49, -87, 103, -127}));
                if (str2 != null && !str2.isEmpty() && str3 != null && !str3.isEmpty()) {
                    oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o = new oO0o0O0O0o0o0oOo0o(str3, str2);
                    if (!str3.isEmpty() || !str2.isEmpty()) {
                        arrayList.add(oo0o0o0o0o0o0ooo0o);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = oOo0Oo0oO0Oo0O0Oo0;
            if (o0O0o0OoOo0oO0oO0o != null) {
                ((O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).OoOo0Oo0Oo0o0o0Oo0(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30336, new byte[]{85, -27, -111, -57, -119, 83, 28, 92, -76, 3, -7, 96, -106, 73, -22, -103})));
            }
        }
        return arrayList;
    }

    public static LinkedHashMap oOo0Oo0oO0Oo0O0Oo0(String str) {
        if (str == null || str.isEmpty()) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Gson gson = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO;
            for (Map.Entry entry : ((Map) o0OoO0oO0oOoO0O0oO.fromJson(str, new o0o0o0oOoO0oOo0OoO(new Type[]{String.class, new o0o0o0oOoO0oOo0OoO(new Type[]{new o0o0o0oOoO0oOo0OoO(new Type[]{String.class, String.class}, Map.class)}, List.class)}, Map.class))).entrySet()) {
                String str2 = (String) entry.getKey();
                List<Map> list = (List) entry.getValue();
                ArrayList arrayList = new ArrayList();
                for (Map map : list) {
                    String str3 = (String) map.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31552), new byte[]{-104, -89, -52, 7, 102, 80, 51, 69, -103, -29, -52, -89, -26, 14, 115, 84}));
                    String str4 = (String) map.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15939, new byte[]{-69, -102, -69, -126, -69, -118, -69, -80, -69, -127, -69, -115}));
                    if (str3 != null && !str3.isEmpty() && str4 != null && !str4.isEmpty()) {
                        arrayList.add(new oO0o0O0O0o0o0oOo0o(str4, str3));
                    }
                }
                if (!arrayList.isEmpty()) {
                    linkedHashMap.put(str2, arrayList);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = oOo0Oo0oO0Oo0O0Oo0;
            if (o0O0o0OoOo0oO0oO0o != null) {
                ((O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).OoOo0Oo0Oo0o0o0Oo0(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9268, new byte[]{39, 23, 92, -89, 110, 17, 111, -3, -115, -45, -27, -120, -104, 61, -19, -93})));
            }
        }
        return linkedHashMap;
    }
}
