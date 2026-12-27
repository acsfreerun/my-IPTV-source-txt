package com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class o0o0o0oOoO0oOo0OoO {
    public static final List o0o0o0oOoO0oOo0OoO = Arrays.asList(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12045, new byte[]{-23, -93, 77, 54, 76, 120, -6, -104}));

    @SerializedName("resource_drive_id")
    private String O0OoO0OoOoOo0oO0oO;

    @SerializedName("thread")
    private Integer O0o0oOoOo0oOoO0o0O;

    @SerializedName("line_names")
    private List<String> O0oOoOoO0O0O0O0o0O;

    @SerializedName("access_token")
    private String o0OoO0oO0oOoO0O0oO;

    @SerializedName("refresh_token")
    private String oOo0Oo0oO0Oo0O0Oo0;

    public static File o0OoO0oO0oOoO0O0oO() {
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23564, new byte[]{93, 73, 93, 68, 93, 65, 93, 6, 93, 73, 93, 93, 93, 92, 93, 64}));
    }

    public static o0o0o0oOoO0oOo0OoO oO0o0O0O0o0o0oOo0o() {
        String strTrim;
        File fileO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO();
        if (fileO0OoO0oO0oOoO0O0oO.exists()) {
            strTrim = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0O0O0OoO0oOo0(fileO0OoO0oO0oOoO0O0oO).trim();
        } else {
            strTrim = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20734), new byte[0]);
        }
        return oOoO0O0O0o0oOoOoO0(strTrim);
    }

    public static o0o0o0oOoO0oOo0OoO oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0oooOO0o0O0O0o0o0oOo0o = oO0o0O0O0o0o0oOo0o();
        if (!TextUtils.isEmpty(o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O)) {
            o0o0o0oooo0ooo0oooOO0o0O0O0o0o0oOo0o.o0o0oO0o0O0O0OoOo0(oOoO0O0O0o0oOoOoO0(o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O));
        }
        return o0o0o0oooo0ooo0oooOO0o0O0O0o0o0oOo0o;
    }

    public static o0o0o0oOoO0oOo0OoO oOoO0O0O0o0oOoOoO0(String str) {
        if (TextUtils.isEmpty(str)) {
            return new o0o0o0oOoO0oOo0OoO();
        }
        o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = (o0o0o0oOoO0oOo0OoO) new Gson().fromJson(str, o0o0o0oOoO0oOo0OoO.class);
        return o0o0o0oooo0ooo0ooo == null ? new o0o0o0oOoO0oOo0OoO() : o0o0o0oooo0ooo0ooo;
    }

    public final int O0O0o0OoOo0oO0oO0o() {
        Integer num = this.O0o0oOoOo0oOoO0o0O;
        if (num == null || num.intValue() <= 0) {
            return 16;
        }
        return this.O0o0oOoOo0oOoO0o0O.intValue();
    }

    public final String O0OoO0OoOoOo0oO0oO() {
        String str = this.o0OoO0oO0oOoO0O0oO;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25617), new byte[0]);
    }

    public final ArrayList O0o0oOoOo0oOoO0o0O() {
        List<String> list = this.O0oOoOoO0O0O0O0o0O;
        return (list == null || list.isEmpty()) ? new ArrayList(o0o0o0oOoO0oOo0OoO) : new ArrayList(this.O0oOoOoO0O0O0O0o0O);
    }

    public final String O0oOoOoO0O0O0O0o0O() {
        String str = this.oOo0Oo0oO0Oo0O0Oo0;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10962), new byte[0]);
    }

    public final void o0O0oO0O0oO0O0o0Oo(int i) {
        this.O0o0oOoOo0oOoO0o0O = Integer.valueOf(i);
    }

    public final void o0OoO0o0Oo0o0o0OoO(String str) {
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
    }

    public final void o0o0o0OoOo0o0oO0oO(String str) {
        this.O0OoO0OoOoOo0oO0oO = str;
    }

    public final String o0o0o0oOoO0oOo0OoO() {
        String str = this.O0OoO0OoOoOo0oO0oO;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2589, new byte[0]);
    }

    public final void o0o0oO0o0O0O0OoOo0(o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        if (!TextUtils.isEmpty(o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO)) {
            this.o0OoO0oO0oOoO0O0oO = o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO;
        }
        if (!TextUtils.isEmpty(o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0)) {
            this.oOo0Oo0oO0Oo0O0Oo0 = o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0;
        }
        if (!TextUtils.isEmpty(o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO)) {
            this.O0OoO0OoOoOo0oO0oO = o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO;
        }
        Integer num = o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O;
        if (num != null) {
            this.O0o0oOoOo0oOoO0o0O = num;
        }
        List<String> list = o0o0o0oooo0ooo0ooo.O0oOoOoO0O0O0O0o0O;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.O0oOoOoO0O0O0O0o0O = new ArrayList(o0o0o0oooo0ooo0ooo.O0oOoOoO0O0O0O0o0O);
    }

    public final void oO0O0O0O0oOoO0O0Oo(String str) {
        this.o0OoO0oO0oOoO0O0oO = str;
    }

    public final String toString() {
        return new Gson().toJson(this);
    }
}
