package com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class o0OoO0oO0oOoO0O0oO {

    @SerializedName("type_flag")
    private String O0OoO0OoOoOo0oO0oO;

    @SerializedName("type_id")
    private String o0OoO0oO0oOoO0O0oO;

    @SerializedName("type_name")
    private String oOo0Oo0oO0Oo0O0Oo0;

    public o0OoO0oO0oOoO0O0oO(String str, String str2, String str3) {
        this.o0OoO0oO0oOoO0O0oO = str;
        this.oOo0Oo0oO0Oo0O0Oo0 = str2;
        this.O0OoO0OoOoOo0oO0oO = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o0OoO0oO0oOoO0O0oO) {
            return this.o0OoO0oO0oOoO0O0oO.equals(((o0OoO0oO0oOoO0O0oO) obj).o0OoO0oO0oOoO0O0oO);
        }
        return false;
    }

    public final String o0OoO0oO0oOoO0O0oO() {
        return this.o0OoO0oO0oOoO0O0oO;
    }

    public final String oOo0Oo0oO0Oo0O0Oo0() {
        return this.oOo0Oo0oO0Oo0O0Oo0;
    }

    public o0OoO0oO0oOoO0O0oO(String str, String str2) {
        this(str, str2, null);
    }
}
