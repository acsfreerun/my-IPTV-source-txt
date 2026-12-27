package com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o;

import android.text.TextUtils;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class O0o0oOoOo0oOoO0o0O {
    public static final List o0o0o0oOoO0oOo0OoO = Arrays.asList(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11973), new byte[]{-83, 63, -118, -99, -125, 127, -17, 127}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16029), new byte[]{-3, 3, 34, -125, -11, -50, -90, 67}));

    @SerializedName("thread")
    private Integer O0OoO0OoOoOo0oO0oO;

    @SerializedName("line_names")
    private List<String> O0o0oOoOo0oOoO0o0O;

    @SerializedName("cuid")
    private String O0oOoOoO0O0O0O0o0O;
    public transient String o0OoO0oO0oOoO0O0oO;

    @SerializedName("userid")
    private String oOo0Oo0oO0Oo0O0Oo0;

    public static O0o0oOoOo0oOoO0o0O O0OoO0OoOoOo0oO0oO(String str) {
        if (TextUtils.isEmpty(str)) {
            return new O0o0oOoOo0oOoO0o0O();
        }
        String strTrim = str.trim();
        return !strTrim.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16066), new byte[]{65, 20})) ? new O0o0oOoOo0oOoO0o0O() : o0OoO0o0Oo0o0o0OoO(strTrim);
    }

    public static O0o0oOoOo0oOoO0o0O O0o0oOoOo0oOoO0o0O(o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OOOoO0O0O0o0oOoOoO0 = oOoO0O0O0o0oOoOoO0();
        if (!TextUtils.isEmpty(o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO)) {
            o0o0oOoOo0oOoO0o0OOOoO0O0O0o0oOoOoO0.o0OoO0oO0oOoO0O0oO = o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO;
        }
        if (!TextUtils.isEmpty(o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O)) {
            o0o0oOoOo0oOoO0o0OOOoO0O0O0o0oOoOoO0.oO0O0O0O0oOoO0O0Oo(O0OoO0OoOoOo0oO0oO(o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O));
        }
        return o0o0oOoOo0oOoO0o0OOOoO0O0O0o0oOoOoO0;
    }

    public static O0o0oOoOo0oOoO0o0O o0OoO0o0Oo0o0o0OoO(String str) {
        if (TextUtils.isEmpty(str)) {
            return new O0o0oOoOo0oOoO0o0O();
        }
        try {
            O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O) new Gson().fromJson(str, O0o0oOoOo0oOoO0o0O.class);
            return o0o0oOoOo0oOoO0o0O == null ? new O0o0oOoOo0oOoO0o0O() : o0o0oOoOo0oOoO0o0O;
        } catch (Throwable unused) {
            return new O0o0oOoOo0oOoO0o0O();
        }
    }

    public static File o0OoO0oO0oOoO0O0oO() {
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29020, new byte[]{-48, 64, -48, 67, -48, 75, -48, 70, -48, 87, -48, 12, -48, 67, -48, 87, -48, 86, -48, 74}));
    }

    public static File oOo0Oo0oO0Oo0O0Oo0() {
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25944, new byte[]{-113, -98, -57, -97, -29, -106, 113, -101, 56, -118, 28, 81, 14, 92, 7, 112, -125, -32, -63, -84, 96, -118, 48, 20}));
    }

    public static O0o0oOoOo0oOoO0o0O oOoO0O0O0o0oOoOoO0() {
        String strTrim;
        String strTrim2;
        File fileO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO();
        if (fileO0OoO0oO0oOoO0O0oO.exists()) {
            strTrim = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0O0O0OoO0oOo0(fileO0OoO0oO0oOoO0O0oO).trim();
        } else {
            strTrim = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8462), new byte[0]);
        }
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OO0OoO0o0Oo0o0o0OoO = o0OoO0o0Oo0o0o0OoO(strTrim);
        File fileOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0();
        if (fileOOo0Oo0oO0Oo0O0Oo0.exists()) {
            strTrim2 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0O0O0OoO0oOo0(fileOOo0Oo0oO0Oo0O0Oo0).trim();
        } else {
            strTrim2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8462), new byte[0]);
        }
        o0o0oOoOo0oOoO0o0OO0OoO0o0Oo0o0o0OoO.o0OoO0oO0oOoO0O0oO = strTrim2;
        return o0o0oOoOo0oOoO0o0OO0OoO0o0Oo0o0o0OoO;
    }

    public final ArrayList O0O0o0OoOo0oO0oO0o() {
        List<String> list = this.O0o0oOoOo0oOoO0o0O;
        return (list == null || list.isEmpty()) ? new ArrayList(o0o0o0oOoO0oOo0OoO) : new ArrayList(this.O0o0oOoOo0oOoO0o0O);
    }

    public final String O0oOoOoO0O0O0O0o0O() {
        String str = this.o0OoO0oO0oOoO0O0oO;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19505, new byte[0]);
    }

    public final void o0O0oO0O0oO0O0o0Oo(int i) {
        this.O0OoO0OoOoOo0oO0oO = Integer.valueOf(i);
    }

    public final void o0OoOoOo0O0OoOoOo0(String str) {
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
    }

    public final void o0o0o0OoOo0o0oO0oO(String str) {
        this.O0oOoOoO0O0O0O0o0O = str;
    }

    public final String o0o0o0oOoO0oOo0OoO() {
        String str = this.O0oOoOoO0O0O0O0o0O;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27845, new byte[0]);
    }

    public final String o0o0oO0o0O0O0OoOo0() {
        String str = this.oOo0Oo0oO0Oo0O0Oo0;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4330, new byte[0]);
    }

    public final void oO0O0O0O0oOoO0O0Oo(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O) {
        if (!TextUtils.isEmpty(o0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0)) {
            this.oOo0Oo0oO0Oo0O0Oo0 = o0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0;
        }
        Integer num = o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO;
        if (num != null) {
            this.O0OoO0OoOoOo0oO0oO = num;
        }
        List<String> list = o0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O;
        if (list != null && !list.isEmpty()) {
            this.O0o0oOoOo0oOoO0o0O = new ArrayList(o0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O);
        }
        if (TextUtils.isEmpty(o0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O)) {
            return;
        }
        this.O0oOoOoO0O0O0O0o0O = o0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O;
    }

    public final int oO0o0O0O0o0o0oOo0o() {
        Integer num = this.O0OoO0OoOoOo0oO0oO;
        if (num == null || num.intValue() <= 0) {
            return 16;
        }
        return this.O0OoO0OoOoOo0oO0oO.intValue();
    }

    public final String toString() {
        return new Gson().toJson(this);
    }
}
