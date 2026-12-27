package com.github.catvod.spider.merge.Oo0O0O0o0oOoO0o0Oo;

import android.text.TextUtils;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class O0oOoOoO0O0O0O0o0O {
    public static final List oO0O0O0O0oOoO0O0Oo = Arrays.asList(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22635), new byte[]{-41, -9, 43, 82, -124, -119, -98, -32}));

    @SerializedName("thread")
    private Integer O0O0o0OoOo0oO0oO0o;

    @SerializedName("token_type")
    private String O0OoO0OoOoOo0oO0oO;

    @SerializedName("user_id")
    private String O0o0oOoOo0oOoO0o0O;

    @SerializedName("device_id")
    private String O0oOoOoO0O0O0O0o0O;

    @SerializedName("access_token")
    private String o0OoO0oO0oOoO0O0oO;

    @SerializedName("expires_at")
    private Long o0o0o0oOoO0oOo0OoO;

    @SerializedName("saved_account")
    private String o0o0oO0o0O0O0OoOo0;

    @SerializedName("line_names")
    private List<String> oO0o0O0O0o0o0oOo0o;

    @SerializedName("refresh_token")
    private String oOo0Oo0oO0Oo0O0Oo0;

    @SerializedName("saved_password")
    private String oOoO0O0O0o0oOoOoO0;

    public static File O0o0oOoOo0oOoO0o0O() {
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19468, new byte[]{77, 112, 77, 125, 77, 102, 77, 100, 77, 109, 77, 97, 77, 38, 77, 107, 77, 103, 77, 103, 77, 99, 77, 97, 77, 109}));
    }

    public static O0oOoOoO0O0O0O0o0O O0oOo0OoOo0o0o0o0o() {
        String strTrim;
        File fileOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0();
        if (fileOOo0Oo0oO0Oo0O0Oo0.exists()) {
            strTrim = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0O0O0OoO0oOo0(fileOOo0Oo0oO0Oo0O0Oo0).trim();
        } else {
            strTrim = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25998, new byte[0]);
        }
        return o0Oo0o0O0o0o0o0O0o(strTrim);
    }

    public static O0oOoOoO0O0O0O0o0O O0oOoOoO0O0O0O0o0O(o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0OO0oOo0OoOo0o0o0o0o = O0oOo0OoOo0o0o0o0o();
        if (!TextUtils.isEmpty(o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O)) {
            o0oOoOoO0O0O0O0o0OO0oOo0OoOo0o0o0o0o.OoO0oOoO0O0Oo0oO0o(o0Oo0o0O0o0o0o0O0o(o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O));
        }
        return o0oOoOoO0O0O0O0o0OO0oOo0OoOo0o0o0o0o;
    }

    public static O0oOoOoO0O0O0O0o0O o0Oo0o0O0o0o0o0O0o(String str) {
        if (TextUtils.isEmpty(str)) {
            return new O0oOoOoO0O0O0O0o0O();
        }
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O) new Gson().fromJson(str, O0oOoOoO0O0O0O0o0O.class);
        return o0oOoOoO0O0O0O0o0O == null ? new O0oOoOoO0O0O0O0o0O() : o0oOoOoO0O0O0O0o0O;
    }

    public static void oO0OoOoO0o0Oo0Oo0o(o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        O0oOoOoO0O0O0O0o0O O0oOoOoO0O0O0O0o0O = O0oOoOoO0O0O0O0o0O(o0o0o0oooo0ooo0ooo);
        File fileO0o0oOoOo0oOoO0o0O = O0o0oOoOo0oOoO0o0O();
        if (fileO0o0oOoOo0oOoO0o0O.exists()) {
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(fileO0o0oOoOo0oOoO0o0O);
        }
        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(2, O0oOoOoO0O0O0O0o0O));
    }

    public static ArrayList oO0o0o0O0O0oOoOo0o(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str) && !arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.isEmpty() && list2 != null) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    public static File oOo0Oo0oO0Oo0O0Oo0() {
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19256, new byte[]{120, -102, -68, 4, 94, 86, 47, 112, 23, -21, 11, -82, 5, -51, 2, -112, 1, 13, 0, -56, -128, 54}));
    }

    public final String O0O0o0OoOo0oO0oO0o() {
        String strO0o0oO0o0O0O0OoOo0;
        if (TextUtils.isEmpty(this.o0OoO0oO0oOoO0O0oO)) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24, new byte[0]);
        }
        if (TextUtils.isEmpty(this.O0OoO0OoOoOo0oO0oO)) {
            strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14154, new byte[]{-96, -75, -96, -109, -96, -108, -96, -122, -96, -106, -96, -128});
        } else {
            strO0o0oO0o0O0O0OoOo0 = this.O0OoO0OoOoOo0oO0oO;
        }
        return strO0o0oO0o0O0O0OoOo0 + ' ' + this.o0OoO0oO0oOoO0O0oO;
    }

    public final void O0OoO0OoOoOo0oO0oO() {
        this.o0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24235), new byte[0]);
        this.oOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14298), new byte[0]);
    }

    public final void O0OoO0o0o0oOo0oO0O(String str) {
        this.o0o0oO0o0O0O0OoOo0 = str;
    }

    public final void O0oOoO0O0Oo0OoOo0o(String str) {
        this.o0OoO0oO0oOoO0O0oO = str;
    }

    public final void Oo0O0o0oO0o0oOoOo0(int i) {
        this.O0O0o0OoOo0oO0oO0o = Integer.valueOf(i);
    }

    public final void Oo0Oo0o0O0Oo0O0O0o(String str) {
        this.oOoO0O0O0o0oOoOoO0 = str;
    }

    public final void OoO0oO0O0oO0O0oO0o(String str) {
        this.O0o0oOoOo0oOoO0o0O = str;
    }

    public final void OoO0oOoO0O0Oo0oO0o(O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O) {
        if (!TextUtils.isEmpty(o0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO)) {
            this.o0OoO0oO0oOoO0O0oO = o0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO;
        }
        if (!TextUtils.isEmpty(o0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0)) {
            this.oOo0Oo0oO0Oo0O0Oo0 = o0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0;
        }
        if (!TextUtils.isEmpty(o0oOoOoO0O0O0O0o0O.O0OoO0OoOoOo0oO0oO)) {
            this.O0OoO0OoOoOo0oO0oO = o0oOoOoO0O0O0O0o0O.O0OoO0OoOoOo0oO0oO;
        }
        if (!TextUtils.isEmpty(o0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O)) {
            this.O0o0oOoOo0oOoO0o0O = o0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O;
        }
        if (!TextUtils.isEmpty(o0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O)) {
            this.O0oOoOoO0O0O0O0o0O = o0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O;
        }
        Long l = o0oOoOoO0O0O0O0o0O.o0o0o0oOoO0oOo0OoO;
        if (l != null) {
            this.o0o0o0oOoO0oOo0OoO = l;
        }
        Integer num = o0oOoOoO0O0O0O0o0O.O0O0o0OoOo0oO0oO0o;
        if (num != null) {
            this.O0O0o0OoOo0oO0oO0o = num;
        }
        List<String> list = o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o;
        if (list != null) {
            this.oO0o0O0O0o0o0oOo0o = oO0o0o0O0O0oOoOo0o(list, oO0O0O0O0oOoO0O0Oo);
        }
        String str = o0oOoOoO0O0O0O0o0O.o0o0oO0o0O0O0OoOo0;
        if (str != null) {
            this.o0o0oO0o0O0O0OoOo0 = str;
        }
        String str2 = o0oOoOoO0O0O0O0o0O.oOoO0O0O0o0oOoOoO0;
        if (str2 != null) {
            this.oOoO0O0O0o0oOoOoO0 = str2;
        }
    }

    public final int o0O0oO0O0oO0O0o0Oo() {
        Integer num = this.O0O0o0OoOo0oO0oO0o;
        if (num == null || num.intValue() <= 0) {
            return 16;
        }
        return this.O0O0o0OoOo0oO0oO0o.intValue();
    }

    public final String o0OoO0o0Oo0o0o0OoO() {
        String str = this.o0o0oO0o0O0O0OoOo0;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9380, new byte[0]);
    }

    public final void o0OoO0oO0oOoO0O0oO(o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-473), new byte[0]);
        o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O = toString();
    }

    public final String o0OoOoOo0O0OoOoOo0() {
        String str = this.O0o0oOoOo0oOoO0o0O;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28535), new byte[0]);
    }

    public final void o0o0o0O0O0OoO0oOo0(String str) {
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
    }

    public final String o0o0o0OoOo0o0oO0oO() {
        String str = this.oOoO0O0O0o0oOoOoO0;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16996), new byte[0]);
    }

    public final String o0o0o0oOoO0oOo0OoO() {
        String str = this.o0OoO0oO0oOoO0O0oO;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27864), new byte[0]);
    }

    public final long o0o0oO0o0O0O0OoOo0() {
        Long l = this.o0o0o0oOoO0oOo0OoO;
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public final void o0oO0oO0O0oO0O0O0o(String str) {
        this.O0OoO0OoOoOo0oO0oO = str;
    }

    public final String oO0O0O0O0oOoO0O0Oo() {
        String str = this.oOo0Oo0oO0Oo0O0Oo0;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13906, new byte[0]);
    }

    public final String oO0o0O0O0o0o0oOo0o() {
        String str = this.O0oOoOoO0O0O0O0o0O;
        if (str != null) {
            return str;
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24870, new byte[0]);
    }

    public final void oO0o0O0oOoOoO0OoOo(long j) {
        this.o0o0o0oOoO0oOo0OoO = Long.valueOf(j);
    }

    public final void oO0oO0oOo0oO0oO0Oo(String str) {
        this.O0oOoOoO0O0O0O0o0O = str;
    }

    public final ArrayList oOoO0O0O0o0oOoOoO0() {
        return oO0o0o0O0O0oOoOo0o(this.oO0o0O0O0o0o0oOo0o, oO0O0O0O0oOoO0O0Oo);
    }

    public final String toString() {
        return new Gson().toJson(this);
    }
}
