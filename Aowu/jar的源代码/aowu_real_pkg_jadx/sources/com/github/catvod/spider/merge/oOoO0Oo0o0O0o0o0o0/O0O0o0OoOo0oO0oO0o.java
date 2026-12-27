package com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0;

import com.github.catvod.crawler.SpiderDebug;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class O0O0o0OoOo0oO0oO0o {
    public static final Gson o0OoO0oO0oOoO0O0oO = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create();

    public static ArrayList O0O0o0OoOo0oO0oO0o(String str, Class cls) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = o0o0o0oOoO0oOo0OoO(str).getAsJsonArray().iterator();
            while (it.hasNext()) {
                arrayList.add(o0OoO0oO0oOoO0O0oO.fromJson((JsonElement) it.next(), cls));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int O0OoO0OoOoOo0oO0oO(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        try {
            return Integer.parseInt(oO0O0O0O0oOoO0O0Oo(obj));
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static long O0o0oOoOo0oOoO0o0O(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        try {
            return Long.parseLong(oO0O0O0O0oOoO0O0Oo(obj));
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static Map O0oOoOoO0O0O0O0o0O(Object obj) {
        return obj instanceof Map ? (Map) obj : Collections.EMPTY_MAP;
    }

    public static Map o0OoO0o0Oo0o0o0OoO(String str) {
        Map map = (Map) oO0o0O0O0o0o0oOo0o(str, Map.class);
        return map == null ? Collections.EMPTY_MAP : map;
    }

    public static List o0OoO0oO0oOoO0O0oO(Object obj) {
        if (!(obj instanceof List)) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(O0oOoOoO0O0O0O0o0O(it.next()));
        }
        return arrayList;
    }

    public static JsonElement o0o0o0oOoO0oOo0OoO(String str) {
        try {
            return JsonParser.parseString(str);
        } catch (Throwable unused) {
            return new JsonParser().parse(str);
        }
    }

    public static JsonObject o0o0oO0o0O0O0OoOo0(String str) {
        try {
            JsonObject asJsonObject = o0o0o0oOoO0oOo0OoO(str).getAsJsonObject();
            return asJsonObject == null ? new JsonObject() : asJsonObject;
        } catch (Throwable unused) {
            return new JsonObject();
        }
    }

    public static String oO0O0O0O0oOoO0O0Oo(Object obj) {
        if (obj != null) {
            return String.valueOf(obj);
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10424), new byte[0]);
    }

    public static Object oO0o0O0O0o0o0oOo0o(String str, Type type) {
        try {
            return o0OoO0oO0oOoO0O0oO.fromJson(str, type);
        } catch (JsonSyntaxException e) {
            SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17131, new byte[]{-115, -104, -115, -127, -115, -99, -115, -100, -115, -46, -115, -126, -115, -109, -115, -128, -115, -127, -115, -105, -115, -46, -115, -105, -115, -128, -115, -128, -115, -99, -115, -128, -115, -56, -115, -46}) + e.getMessage() + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24730, new byte[]{87, -126, 87, -87}) + str);
            return null;
        }
    }

    public static boolean oOo0Oo0oO0Oo0O0Oo0(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue() != 0;
        }
        String strOO0O0O0O0oOoO0O0Oo = oO0O0O0O0oOoO0O0Oo(obj);
        if (!com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1971, new byte[]{98, 27, 98, 28, 98, 24, 98, 9}).equalsIgnoreCase(strOO0O0O0O0oOoO0O0Oo)) {
            if (!com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4341), new byte[]{5, 55}).equals(strOO0O0O0O0oOoO0O0Oo)) {
                return false;
            }
        }
        return true;
    }

    public static String oOoO0O0O0o0oOoOoO0(JsonObject jsonObject, String str) {
        if (jsonObject == null || !jsonObject.has(str)) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17609, new byte[0]);
        }
        JsonElement jsonElement = jsonObject.get(str);
        if (!jsonElement.isJsonNull()) {
            return jsonElement.getAsString();
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6728, new byte[0]);
    }
}
