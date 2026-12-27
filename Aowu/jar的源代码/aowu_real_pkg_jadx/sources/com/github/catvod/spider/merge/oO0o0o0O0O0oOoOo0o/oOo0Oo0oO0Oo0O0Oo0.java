package com.github.catvod.spider.merge.oO0o0o0O0O0oOoOo0o;

import android.text.TextUtils;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class oOo0Oo0oO0Oo0O0Oo0 {
    public static final List O0O0o0OoOo0oO0oO0o = Arrays.asList(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13894), new byte[]{68, 64, 34, 124, 17, 100}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29383, new byte[]{-27, -54, -27, -39}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-12912), new byte[]{17, -88, 17, -75, 17, -81, 17, -68, 17, -75, 17, -77}));

    @SerializedName("host")
    private String O0OoO0OoOoOo0oO0oO;

    @SerializedName("src")
    private String O0o0oOoOo0oOoO0o0O;

    @SerializedName("conc")
    private Integer O0oOoOoO0O0O0O0o0O;

    @SerializedName("channels")
    private List<String> o0OoO0oO0oOoO0O0oO;

    @SerializedName("filter")
    private o0OoO0oO0oOoO0O0oO o0o0o0oOoO0oOo0OoO;

    @SerializedName("plugins")
    private List<String> oOo0Oo0oO0Oo0O0Oo0;

    public static ArrayList o0Oo0o0O0o0o0o0O0o(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : str.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-59), new byte[]{-109, -3, -109, -118, 108, -86, -109, -6, -109, -56, -109, -5}))) {
            if (str2 != null) {
                String strTrim = str2.trim();
                if (!strTrim.isEmpty()) {
                    arrayList.add(strTrim);
                }
            }
        }
        return o0OoO0o0Oo0o0o0OoO(arrayList);
    }

    public static ArrayList o0OoO0o0Oo0o0o0OoO(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null) {
                    String strTrim = str.trim();
                    if (!strTrim.isEmpty()) {
                        linkedHashSet.add(strTrim);
                    }
                }
            }
        }
        return new ArrayList(linkedHashSet);
    }

    public static oOo0Oo0oO0Oo0O0Oo0 o0o0oO0o0O0O0OoOo0() {
        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (oOo0Oo0oO0Oo0O0Oo0) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9456), new byte[]{7, 5, 7, 7, 7, 17, 7, 31, 7, 2, 7, 24, 7, 44, 7, 17, 7, 18, 7, 18, 7, 25, 7, 23, 7, 30}), oOo0Oo0oO0Oo0O0Oo0.class);
        if (ooo0oo0oo0oo0o0oo0 != null) {
            ooo0oo0oo0oo0o0oo0.oOoO0O0O0o0oOoOoO0();
            return ooo0oo0oo0oo0o0oo0;
        }
        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo02 = new oOo0Oo0oO0Oo0O0Oo0();
        ooo0oo0oo0oo0o0oo02.o0o0o0oOoO0oOo0OoO = new o0OoO0oO0oOoO0O0oO();
        return ooo0oo0oo0oo0o0oo02;
    }

    public static String oO0O0O0O0oOoO0O0Oo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strTrim = str.trim();
        while (strTrim.endsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27832, new byte[]{5, -46})) && strTrim.length() > 1) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        return strTrim;
    }

    public static String oO0o0O0O0o0o0oOo0o(ArrayList arrayList) {
        return TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16504), new byte[]{83, 8}), o0OoO0o0Oo0o0o0OoO(arrayList));
    }

    public final String O0O0o0OoOo0oO0oO0o() {
        if (!TextUtils.isEmpty(this.O0o0oOoOo0oOoO0o0O)) {
            return this.O0o0oOoOo0oOoO0o0O;
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22447), new byte[]{-10, -77, -10, -65, -10, -68});
    }

    public final o0OoO0oO0oOoO0O0oO O0OoO0OoOoOo0oO0oO() {
        if (this.o0o0o0oOoO0oOo0OoO == null) {
            this.o0o0o0oOoO0oOo0OoO = new o0OoO0oO0oOoO0O0oO();
        }
        return this.o0o0o0oOoO0oOo0OoO;
    }

    public final String O0o0oOoOo0oOoO0o0O() {
        if (!TextUtils.isEmpty(this.O0OoO0OoOoOo0oO0oO)) {
            return this.O0OoO0OoOoOo0oO0oO;
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27393, new byte[0]);
    }

    public final void O0oOo0OoOo0o0o0o0o(String str) {
        this.O0OoO0OoOoOo0oO0oO = oO0O0O0O0oOoO0O0Oo(str);
    }

    public final String O0oOoOoO0O0O0O0o0O(String str) {
        return TextUtils.isEmpty(this.O0OoO0OoOoOo0oO0oO) ? oO0O0O0O0oOoO0O0Oo(str) : this.O0OoO0OoOoOo0oO0oO;
    }

    public final void OoO0oOoO0O0Oo0oO0o(ArrayList arrayList) {
        this.oOo0Oo0oO0Oo0O0Oo0 = o0OoO0o0Oo0o0o0OoO(arrayList);
    }

    public final void o0O0oO0O0oO0O0o0Oo(int i) {
        this.O0oOoOoO0O0O0O0o0O = Integer.valueOf(i);
    }

    public final ArrayList o0OoO0oO0oOoO0O0oO() {
        return this.o0OoO0oO0oOoO0O0oO == null ? new ArrayList() : new ArrayList(this.o0OoO0oO0oOoO0O0oO);
    }

    public final void o0OoOoOo0O0OoOoOo0(o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO();
        this.o0o0o0oOoO0oOo0OoO = o0ooo0oo0oooo0o0oo;
    }

    public final void o0o0o0OoOo0o0oO0oO(ArrayList arrayList) {
        this.o0OoO0oO0oOoO0O0oO = o0OoO0o0Oo0o0o0OoO(arrayList);
    }

    public final ArrayList o0o0o0oOoO0oOo0OoO() {
        return this.oOo0Oo0oO0Oo0O0Oo0 == null ? new ArrayList() : new ArrayList(this.oOo0Oo0oO0Oo0O0Oo0);
    }

    public final JSONObject oO0OoOoO0o0Oo0Oo0o(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17199, new byte[]{107, -118, 53, -121}), str);
        if (!TextUtils.isEmpty(this.O0o0oOoOo0oOoO0o0O) && O0O0o0OoOo0oO0oO0o.contains(this.O0o0oOoOo0oOoO0o0O)) {
            jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10370), new byte[]{-41, 112, -41, 112, -41, 98}), this.O0o0oOoOo0oOoO0o0O);
        }
        Integer num = this.O0oOoOoO0O0O0O0o0O;
        if (num != null && num.intValue() > 0) {
            jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31782, new byte[]{51, 110, 51, 99, 51, 97, 51, 109}), this.O0oOoOoO0O0O0O0o0O);
        }
        if (!o0OoO0oO0oOoO0O0oO().isEmpty()) {
            jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18628), new byte[]{41, -83, 41, -90, 41, -81, 41, -96, 41, -96, 41, -85, 41, -94, 41, -67}), oO0o0O0O0o0o0oOo0o(o0OoO0oO0oOoO0O0oO()));
        }
        if (!o0o0o0oOoO0oOo0OoO().isEmpty()) {
            jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6589), new byte[]{42, -126, -107, 21, -54, -55, -27, 57, 114, -58, 57, 57, 28, -40}), oO0o0O0O0o0o0oOo0o(o0o0o0oOoO0oOo0OoO()));
        }
        o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0ooO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO();
        if (o0ooo0oo0oooo0o0ooO0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0().isEmpty() && o0ooo0oo0oooo0o0ooO0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO().isEmpty()) {
            return jSONObject;
        }
        jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24364, new byte[]{30, 104, 30, 103, 30, 98, 30, 122, 30, 107, 30, 124}), new JSONObject(O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.toJson(O0OoO0OoOoOo0oO0oO())));
        return jSONObject;
    }

    public final void oO0o0o0O0O0oOoOo0o(String str) {
        this.O0o0oOoOo0oOoO0o0O = str;
    }

    public final String oOo0Oo0oO0Oo0O0Oo0() {
        Integer num = this.O0oOoOoO0O0O0O0o0O;
        if (num != null && num.intValue() > 0) {
            return String.valueOf(this.O0oOoOoO0O0O0O0o0O);
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22374), new byte[0]);
    }

    public final void oOoO0O0O0o0oOoOoO0() {
        this.o0OoO0oO0oOoO0O0oO = o0OoO0o0Oo0o0o0OoO(this.o0OoO0oO0oOoO0O0oO);
        this.oOo0Oo0oO0Oo0O0Oo0 = o0OoO0o0Oo0o0o0OoO(this.oOo0Oo0oO0Oo0O0Oo0);
        this.O0OoO0OoOoOo0oO0oO = oO0O0O0O0oOoO0O0Oo(this.O0OoO0OoOoOo0oO0oO);
        if (!TextUtils.isEmpty(this.O0o0oOoOo0oOoO0o0O) && !O0O0o0OoOo0oO0oO0o.contains(this.O0o0oOoOo0oOoO0o0O)) {
            this.O0o0oOoOo0oOoO0o0O = null;
        }
        Integer num = this.O0oOoOoO0O0O0O0o0O;
        if (num != null && num.intValue() <= 0) {
            this.O0oOoOoO0O0O0O0o0O = null;
        }
        if (this.o0o0o0oOoO0oOo0OoO == null) {
            this.o0o0o0oOoO0oOo0OoO = new o0OoO0oO0oOoO0O0oO();
        }
        this.o0o0o0oOoO0oOo0OoO.O0OoO0OoOoOo0oO0oO();
    }
}
