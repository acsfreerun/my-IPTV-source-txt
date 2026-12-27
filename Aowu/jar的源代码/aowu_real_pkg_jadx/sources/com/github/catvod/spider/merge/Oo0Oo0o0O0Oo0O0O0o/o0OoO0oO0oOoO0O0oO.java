package com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o;

import android.app.Activity;
import android.view.View;
import com.github.catvod.spider.MyCrypto;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oO0o0O0O0o0o0oOo0o;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract /* synthetic */ class o0OoO0oO0oOoO0O0oO {
    public static synchronized /* synthetic */ String O0O0o0OoOo0oO0oO0o(int i, String str) {
        StringBuilder sb;
        char c = (char) (((i << 9) ^ ((i >>> 7) ^ i)) ^ 14071);
        try {
            sb = new StringBuilder();
            for (int i2 = 0; i2 < str.length(); i2++) {
                sb.append((char) (str.charAt(i2) ^ c));
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    public static /* synthetic */ oO0o0O0O0o0o0oOo0o O0OoO0OoOoOo0oO0oO(String str) {
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0) {
            return null;
        }
        return com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(str);
    }

    public static /* synthetic */ int O0o0oOoOo0oOoO0o0O() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        Class<?> cls = Class.forName("android.os.Build");
        Class<?> cls2 = Class.forName("android.os.Build$VERSION");
        Object obj = cls.getField("MANUFACTURER").get(null);
        Object obj2 = cls.getField("MODEL").get(null);
        return (obj == null || obj2 == null || obj.toString().length() <= 0 || obj2.toString().length() <= 0 || cls2.getField(new String(new char[]{'S', 'D', 'K', '_', 'I', 'N', 'T'})).getInt(null) <= 0) ? 31763 : 0;
    }

    public static String O0oOoOoO0O0O0O0o0O(String str, Map map) {
        if (o0o0o0oOoO0oOo0OoO() == 0 && o0o0o0oOoO0oOo0OoO() == 0) {
            return O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(str, null, map);
        }
        return null;
    }

    public static /* synthetic */ int o0O0oO0O0oO0O0o0Oo() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        Class<?> cls = Class.forName("android.os.Build");
        Class<?> cls2 = Class.forName("android.os.Build$VERSION");
        return (String.valueOf(cls.getField(new String(new char[]{'M', 'O', 'D', 'E', 'L'})).get(null)).length() * String.valueOf(cls.getField("MANUFACTURER").get(null)).length()) * cls2.getField(new String(new char[]{'S', 'D', 'K', '_', 'I', 'N', 'T'})).getInt(null) == 0 ? 8695 : 0;
    }

    public static /* synthetic */ JsonElement o0OoO0o0Oo0o0o0OoO(JsonObject jsonObject, String str) {
        if (o0o0o0oOoO0oOo0OoO() != 0) {
            return null;
        }
        return jsonObject.get(str);
    }

    public static View o0OoO0oO0oOoO0O0oO(Activity activity, String str, Class cls) {
        int identifier;
        try {
            identifier = activity.getResources().getIdentifier(str, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(o0o0o0oOoO0oOo0OoO() ^ (-14648), new byte[]{-79, -2, 88, -81}), activity.getPackageName());
        } catch (Exception unused) {
            identifier = 0;
        }
        if (identifier == 0) {
            return null;
        }
        View viewFindViewById = activity.findViewById(identifier);
        if (cls.isInstance(viewFindViewById)) {
            return (View) cls.cast(viewFindViewById);
        }
        return null;
    }

    public static /* synthetic */ String o0o0o0OoOo0o0oO0oO(ArrayList arrayList, ArrayList arrayList2, LinkedHashMap linkedHashMap) {
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0 && O0o0oOoOo0oOoO0o0O() == 0) {
            return O0oOoOoO0O0O0O0o0O.o0Oo0o0O0o0o0o0O0o(arrayList, arrayList2, linkedHashMap);
        }
        return null;
    }

    public static /* synthetic */ int o0o0o0oOoO0oOo0OoO() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        Class<?> cls = Class.forName("android.os.Build");
        Class<?> cls2 = Class.forName("android.os.Build$VERSION");
        Object obj = cls.getField("MANUFACTURER").get(null);
        Object obj2 = cls.getField("MODEL").get(null);
        int i = cls2.getField("SDK_INT").getInt(null);
        if ((obj == null ? 0 : obj.hashCode()) != 0) {
            return ((obj2 == null ? 0 : obj2.hashCode()) == 0 || i == 0) ? 6585 : 0;
        }
        return 6585;
    }

    public static String o0o0oO0o0O0O0OoOo0(String str, String str2) {
        if (o0O0oO0O0oO0O0o0Oo() == 0 && o0O0oO0O0oO0O0o0Oo() == 0) {
            return oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(oOo0Oo0oO0Oo0O0Oo0.o0Oo0oO0o0oO0OoO0o(str.getBytes(StandardCharsets.UTF_8), str2));
        }
        return null;
    }

    public static /* synthetic */ String oO0O0O0O0oOoO0O0Oo(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O) {
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0) {
            return null;
        }
        return o0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO();
    }

    public static /* synthetic */ byte[] oO0o0O0O0o0o0oOo0o(String str) {
        if (O0o0oOoOo0oOoO0o0O() == 0 && o0o0o0oOoO0oOo0OoO() == 0) {
            return MyCrypto.extDe(str);
        }
        return null;
    }

    public static boolean oOo0Oo0oO0Oo0O0Oo0(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static /* synthetic */ JsonObject oOoO0O0O0o0oOoOoO0(JsonObject jsonObject, String str) {
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0) {
            return null;
        }
        return jsonObject.getAsJsonObject(str);
    }
}
