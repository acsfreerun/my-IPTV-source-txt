package com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O;

import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO;
import java.util.Objects;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oOo0OoO0O0oO0o0oOo extends O0OoO0OoOoOo0oO0oO {
    public final String o0OoO0oO0oOoO0O0oO;
    public final String oOo0Oo0oO0Oo0O0Oo0;

    public oOo0OoO0O0oO0o0oOo(String str, String str2) {
        this.o0OoO0oO0oOoO0O0oO = str;
        this.oOo0Oo0oO0Oo0O0Oo0 = str2;
    }

    public final boolean equals(Object obj) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
        if (!(obj instanceof oOo0OoO0O0oO0o0oOo)) {
            return false;
        }
        oOo0OoO0O0oO0o0oOo ooo0ooo0o0oo0o0ooo = (oOo0OoO0O0oO0o0oOo) obj;
        return Objects.equals(this.o0OoO0oO0oOoO0O0oO, ooo0ooo0o0oo0o0ooo.o0OoO0oO0oOoO0O0oO) && Objects.equals(this.oOo0Oo0oO0Oo0O0Oo0, ooo0ooo0o0oo0o0ooo.oOo0Oo0oO0Oo0O0Oo0);
    }

    public final int hashCode() {
        return Objects.hashCode(this.oOo0Oo0oO0Oo0O0Oo0) + (Objects.hashCode(this.o0OoO0oO0oOoO0O0oO) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.o0OoO0oO0oOoO0O0oO, this.oOo0Oo0oO0Oo0O0Oo0};
        String[] strArrSplit = "o0OoO0oO0oOoO0O0oO;oOo0Oo0oO0Oo0O0Oo0".length() == 0 ? new String[0] : "o0OoO0oO0oOoO0O0oO;oOo0Oo0oO0Oo0O0Oo0".split(";");
        StringBuilder sb = new StringBuilder();
        sb.append(oOo0OoO0O0oO0o0oOo.class.getSimpleName());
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
