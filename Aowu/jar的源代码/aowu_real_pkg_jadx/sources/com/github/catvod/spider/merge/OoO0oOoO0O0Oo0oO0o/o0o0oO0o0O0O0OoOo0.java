package com.github.catvod.spider.merge.OoO0oOoO0O0Oo0oO0o;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class o0o0oO0o0O0O0OoOo0 {

    @SerializedName(alternate = {"result"}, value = "data")
    private O0OoO0OoOoOo0oO0oO O0OoO0OoOoOo0oO0oO;

    @SerializedName("code")
    private Integer o0OoO0oO0oOoO0O0oO;

    @SerializedName("message")
    private String oOo0Oo0oO0Oo0O0Oo0;

    public static o0o0oO0o0O0O0OoOo0 oOo0Oo0oO0Oo0O0Oo0(String str) {
        return (o0o0oO0o0O0O0OoOo0) new Gson().fromJson(str, o0o0oO0o0O0O0OoOo0.class);
    }

    public final O0OoO0OoOoOo0oO0oO o0OoO0oO0oOoO0O0oO() {
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = this.O0OoO0OoOoOo0oO0oO;
        return o0OoO0OoOoOo0oO0oO == null ? new O0OoO0OoOoOo0oO0oO() : o0OoO0OoOoOo0oO0oO;
    }
}
