package com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoO0oO0oOoO0O0oO implements Map.Entry, Cloneable {
    public O0OoO0OoOoOo0oO0oO O0OoO0OoOoOo0oO0oO;
    public final String o0OoO0oO0oOoO0O0oO;
    public String oOo0Oo0oO0Oo0O0Oo0;
    public static final String[] O0o0oOoOo0oOoO0o0O = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    public static final Pattern O0oOoOoO0O0O0O0o0O = Pattern.compile("[a-zA-Z_:][-a-zA-Z0-9_:.]*");
    public static final Pattern o0o0o0oOoO0oOo0OoO = Pattern.compile("[^-a-zA-Z0-9_:.]");
    public static final Pattern O0O0o0OoOo0oO0oO0o = Pattern.compile("[^\\x00-\\x1f\\x7f-\\x9f \"'/=]+");
    public static final Pattern oO0o0O0O0o0o0oOo0o = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]");

    public o0OoO0oO0oOoO0O0oO(String str, String str2, O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(str);
        String strTrim = str.trim();
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(strTrim);
        this.o0OoO0oO0oOoO0O0oO = strTrim;
        this.oOo0Oo0oO0Oo0O0Oo0 = str2;
        this.O0OoO0OoOoOo0oO0oO = o0OoO0OoOoOo0oO0oO;
    }

    public static String o0OoO0oO0oOoO0O0oO(int i, String str) {
        if (i == 2) {
            Pattern pattern = O0oOoOoO0O0O0O0o0O;
            if (!pattern.matcher(str).matches()) {
                String strReplaceAll = o0o0o0oOoO0oOo0OoO.matcher(str).replaceAll("");
                if (pattern.matcher(strReplaceAll).matches()) {
                    return strReplaceAll;
                }
                return null;
            }
        }
        if (i == 1) {
            Pattern pattern2 = O0O0o0OoOo0oO0oO0o;
            if (!pattern2.matcher(str).matches()) {
                String strReplaceAll2 = oO0o0O0O0o0o0oOo0o.matcher(str).replaceAll("");
                if (pattern2.matcher(strReplaceAll2).matches()) {
                    return strReplaceAll2;
                }
                return null;
            }
        }
        return str;
    }

    public static void oOo0Oo0oO0Oo0O0Oo0(String str, String str2, Appendable appendable, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) throws IOException {
        appendable.append(str);
        if (o0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o == 1) {
            if (str2 == null) {
                return;
            }
            if ((str2.isEmpty() || str2.equalsIgnoreCase(str)) && Arrays.binarySearch(O0o0oOoOo0oOoO0o0O, com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o(str)) >= 0) {
                return;
            }
        }
        appendable.append("=\"");
        o0OoO0o0Oo0o0o0OoO.oOo0Oo0oO0Oo0O0Oo0(appendable, O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO(str2), o0O0o0OoOo0oO0oO0o, true, false, false, false);
        appendable.append('\"');
    }

    public final Object clone() {
        try {
            return (o0OoO0oO0oOoO0O0oO) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o0OoO0oO0oOoO0O0oO.class == obj.getClass()) {
            o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) obj;
            String str = o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO;
            String str2 = this.o0OoO0oO0oOoO0O0oO;
            if (str2 == null ? str != null : !str2.equals(str)) {
                return false;
            }
            String str3 = this.oOo0Oo0oO0Oo0O0Oo0;
            String str4 = o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.o0OoO0oO0oOoO0O0oO;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO(this.oOo0Oo0oO0Oo0O0Oo0);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        String str = this.o0OoO0oO0oOoO0O0oO;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.oOo0Oo0oO0Oo0O0Oo0;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        String str;
        int iOO0o0O0O0o0o0oOo0o;
        String str2 = (String) obj;
        String strO0oOoOoO0O0O0O0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = this.O0OoO0OoOoOo0oO0oO;
        if (o0OoO0OoOoOo0oO0oO != null && (iOO0o0O0O0o0o0oOo0o = o0OoO0OoOoOo0oO0oO.oO0o0O0O0o0o0oOo0o((str = this.o0OoO0oO0oOoO0O0oO))) != -1) {
            strO0oOoOoO0O0O0O0o0O = this.O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O(str);
            this.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO[iOO0o0O0O0o0o0oOo0o] = str2;
        }
        this.oOo0Oo0oO0Oo0O0Oo0 = str2;
        return O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO(strO0oOoOoO0O0O0O0o0O);
    }

    public final String toString() {
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        try {
            O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = new oO0o0O0O0o0o0oOo0o("").oOoO0O0O0o0oOoOoO0;
            String str = this.o0OoO0oO0oOoO0O0oO;
            String str2 = this.oOo0Oo0oO0Oo0O0Oo0;
            String strO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO(o0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o, str);
            if (strO0OoO0oO0oOoO0O0oO != null) {
                oOo0Oo0oO0Oo0O0Oo0(strO0OoO0oO0oOoO0O0oO, str2, sbOOo0Oo0oO0Oo0O0Oo0, o0O0o0OoOo0oO0oO0o);
            }
            return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0);
        } catch (IOException e) {
            throw new com.github.catvod.spider.merge.oOo0oOo0O0oO0o0oO0.o0OoO0oO0oOoO0O0oO(e);
        }
    }
}
