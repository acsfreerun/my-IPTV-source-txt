package com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0;

import java.util.Objects;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0OoO0OoOoOo0oO0oO extends com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO {
    public final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.oOo0Oo0oO0Oo0O0Oo0 O0OoO0OoOoOo0oO0oO;
    public final int o0OoO0oO0oOoO0O0oO;
    public final String oOo0Oo0oO0Oo0O0Oo0;

    public O0OoO0OoOoOo0oO0oO(int i, String str, com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
        this.O0OoO0OoOoOo0oO0oO = ooo0oo0oo0oo0o0oo0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O0OoO0OoOoOo0oO0oO)) {
            return false;
        }
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = (O0OoO0OoOoOo0oO0oO) obj;
        return this.o0OoO0oO0oOoO0O0oO == o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO && Objects.equals(this.oOo0Oo0oO0Oo0O0Oo0, o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0) && this.O0OoO0OoOoOo0oO0oO.equals(o0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO);
    }

    public final int hashCode() {
        return this.O0OoO0OoOoOo0oO0oO.hashCode() + ((Objects.hashCode(this.oOo0Oo0oO0Oo0O0Oo0) + (this.o0OoO0oO0oOoO0O0oO * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.o0OoO0oO0oOoO0O0oO), this.oOo0Oo0oO0Oo0O0Oo0, this.O0OoO0OoOoOo0oO0oO};
        String[] strArrSplit = "o0OoO0oO0oOoO0O0oO;oOo0Oo0oO0Oo0O0Oo0;O0OoO0OoOoOo0oO0oO".length() == 0 ? new String[0] : "o0OoO0oO0oOoO0O0oO;oOo0Oo0oO0Oo0O0Oo0;O0OoO0OoOoOo0oO0oO".split(";");
        StringBuilder sb = new StringBuilder();
        sb.append(O0OoO0OoOoOo0oO0oO.class.getSimpleName());
        sb.append("[");
        for (int i = 0; i < strArrSplit.length; i++) {
            sb.append(strArrSplit[i]);
            sb.append("=");
            sb.append(objArr[i]);
            if (i != strArrSplit.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
