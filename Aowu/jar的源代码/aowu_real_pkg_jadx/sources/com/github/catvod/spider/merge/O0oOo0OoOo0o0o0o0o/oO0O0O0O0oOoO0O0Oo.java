package com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class oO0O0O0O0oOoO0O0Oo {

    @SerializedName("vod_area")
    private String O0O0o0OoOo0oO0oO0o;

    @SerializedName("vod_name")
    private String O0OoO0OoOoOo0oO0oO;

    @SerializedName("vod_pic")
    private String O0o0oOoOo0oOoO0o0O;

    @SerializedName("vod_remarks")
    private String O0oOoOoO0O0O0O0o0O;

    @SerializedName("action")
    private String o0O0oO0O0oO0O0o0Oo;

    @SerializedName("vod_play_url")
    private String o0OoO0o0Oo0o0o0OoO;

    @SerializedName("type_name")
    private String o0OoO0oO0oOoO0O0oO;

    @SerializedName("style")
    private O0O0o0OoOo0oO0oO0o o0OoOoOo0O0OoOoOo0;

    @SerializedName("vod_tag")
    private String o0o0o0OoOo0o0oO0oO;

    @SerializedName("vod_year")
    private String o0o0o0oOoO0oOo0OoO;

    @SerializedName("vod_director")
    private String o0o0oO0o0O0O0OoOo0;

    @SerializedName("vod_play_from")
    private String oO0O0O0O0oOoO0O0Oo;

    @SerializedName("vod_actor")
    private String oO0o0O0O0o0o0oOo0o;

    @SerializedName("vod_id")
    private String oOo0Oo0oO0Oo0O0Oo0;

    @SerializedName("vod_content")
    private String oOoO0O0O0o0oOoOoO0;

    public oO0O0O0O0oOoO0O0Oo(String str, String str2, String str3, String str4, String str5) {
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
        this.O0OoO0OoOoOo0oO0oO = str2;
        this.O0o0oOoOo0oOoO0o0O = str3;
        this.O0oOoOoO0O0O0O0o0O = str4;
        this.o0O0oO0O0oO0O0o0Oo = str5;
    }

    public static ArrayList o0OoO0oO0oOoO0O0oO(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (!com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21685), new byte[]{4, 77, -126, 114, -63, 106, 96, -40, 48, 55, -104, 64, 76, 119})))) {
                        if (!com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3842), new byte[]{28, -52, 14, 50, -121, 74, -61, -56, 97, -88, 48, -119, -104, 19, -52, 74, -26, 111})))) {
                            arrayList.add(new oO0O0O0O0oOoO0O0Oo(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27449, new byte[]{-23, -76, 116, -114, 58, 20, -99, 103, 78, -11, 39, 42})), jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30911), new byte[]{-7, -22, -7, -14, -7, -6, -7, -64, -7, -10, -7, -8, -7, -9, -7, -2})), jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28590), new byte[]{-56, -41, -56, -49, -56, -57, -56, -3, -56, -43, -56, -51, -56, -60})), jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23170, new byte[]{71, -35, 71, -60, 71, -49, 71, -12, 71, -39, 71, -50, 71, -58, 71, -54, 71, -39, 71, -64, 71, -40}))));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static oO0O0O0O0oOoO0O0Oo oO0o0O0O0o0o0oOo0o(String str) {
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = (oO0O0O0O0oOoO0O0Oo) new Gson().fromJson(str, oO0O0O0O0oOoO0O0Oo.class);
        return oo0o0o0o0oooo0o0oo == null ? new oO0O0O0O0oOoO0O0Oo() : oo0o0o0o0oooo0o0oo;
    }

    public final String O0O0o0OoOo0oO0oO0o() {
        return this.o0o0o0OoOo0o0oO0oO;
    }

    public final String O0OoO0OoOoOo0oO0oO() {
        return this.oOo0Oo0oO0Oo0O0Oo0;
    }

    public final String O0o0oOoOo0oOoO0o0O() {
        return this.oO0O0O0O0oOoO0O0Oo;
    }

    public final void O0oOo0OoOo0o0o0o0o() {
        this.o0o0o0OoOo0o0oO0oO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18230), new byte[]{-48, 14, -48, 6, -48, 6, -48, 15, -48, 9, -48, 31});
    }

    public final void O0oOoO0O0Oo0OoOo0o(String str) {
        this.o0OoO0o0Oo0o0o0OoO = str;
    }

    public final String O0oOoOoO0O0O0O0o0O() {
        return this.o0OoO0o0Oo0o0o0OoO;
    }

    public final void OoO0oOoO0O0Oo0oO0o(String str) {
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
    }

    public final void o0O0oO0O0oO0O0o0Oo(String str) {
        this.oOoO0O0O0o0oOoOoO0 = str;
    }

    public final void o0Oo0o0O0o0o0o0O0o(String str) {
        this.O0o0oOoOo0oOoO0o0O = str;
    }

    public final void o0OoO0o0Oo0o0o0OoO(String str) {
        this.oO0o0O0O0o0o0oOo0o = str;
    }

    public final void o0OoOoOo0O0OoOoOo0(String str) {
        this.o0o0oO0o0O0O0OoOo0 = str;
    }

    public final void o0o0o0O0O0OoO0oOo0(String str) {
        this.o0o0o0oOoO0oOo0OoO = str;
    }

    public final void o0o0o0OoOo0o0oO0oO(String str) {
        this.O0O0o0OoOo0oO0oO0o = str;
    }

    public final String o0o0o0oOoO0oOo0OoO() {
        return this.O0oOoOoO0O0O0O0o0O;
    }

    public final void o0o0oO0o0O0O0OoOo0(String str) {
        this.o0O0oO0O0oO0O0o0Oo = str;
    }

    public final void oO0O0O0O0oOoO0O0Oo(String str) {
        this.o0OoO0oO0oOoO0O0oO = str;
    }

    public final void oO0OoOoO0o0Oo0Oo0o(String str) {
        this.oO0O0O0O0oOoO0O0Oo = str;
    }

    public final void oO0o0O0oOoOoO0OoOo(String str) {
        this.o0o0o0OoOo0o0oO0oO = str;
    }

    public final void oO0o0o0O0O0oOoOo0o(String str) {
        this.O0OoO0OoOoOo0oO0oO = str;
    }

    public final void oO0oO0oOo0oO0oO0Oo(String str) {
        this.O0oOoOoO0O0O0O0o0O = str;
    }

    public final String oOo0Oo0oO0Oo0O0Oo0() {
        return this.oOoO0O0O0o0oOoOoO0;
    }

    public final void oOoO0O0O0o0oOoOoO0(O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        this.o0OoOoOo0O0OoOoOo0 = o0O0o0OoOo0oO0oO0o;
    }

    public oO0O0O0O0oOoO0O0Oo(String str, String str2, String str3) {
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
        this.O0OoO0OoOoOo0oO0oO = str2;
        this.O0o0oOoOo0oOoO0o0O = str3;
    }

    public oO0O0O0O0oOoO0O0Oo(String str, String str2, String str3, String str4) {
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
        this.O0OoO0OoOoOo0oO0oO = str2;
        this.O0o0oOoOo0oOoO0o0O = str3;
        this.O0oOoOoO0O0O0O0o0O = str4;
    }

    public oO0O0O0O0oOoO0O0Oo() {
    }
}
