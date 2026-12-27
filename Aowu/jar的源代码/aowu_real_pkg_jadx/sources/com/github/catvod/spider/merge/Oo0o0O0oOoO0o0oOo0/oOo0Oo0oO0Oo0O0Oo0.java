package com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oOo0Oo0oO0Oo0O0Oo0 {
    public final String O0OoO0OoOoOo0oO0oO;
    public final String O0o0oOoOo0oOoO0o0O;
    public final String o0OoO0oO0oOoO0O0oO;
    public final String oOo0Oo0oO0Oo0O0Oo0;
    public static final Pattern O0oOoOoO0O0O0O0o0O = Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);
    public static final Pattern o0o0o0oOoO0oOo0OoO = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
    public static final Pattern O0O0o0OoOo0oO0oO0o = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);

    public oOo0Oo0oO0Oo0O0Oo0(String str) {
        this.o0OoO0oO0oOoO0O0oO = str;
        if (str != null) {
            Matcher matcher = O0oOoOoO0O0O0O0o0O.matcher(str);
            this.oOo0Oo0oO0Oo0O0Oo0 = matcher.find() ? matcher.group(1) : "";
            Matcher matcher2 = o0o0o0oOoO0oOo0OoO.matcher(str);
            this.O0OoO0OoOoOo0oO0oO = matcher2.find() ? matcher2.group(2) : null;
        } else {
            this.oOo0Oo0oO0Oo0O0Oo0 = "";
            this.O0OoO0OoOoOo0oO0oO = "UTF-8";
        }
        if (!"multipart/form-data".equalsIgnoreCase(this.oOo0Oo0oO0Oo0O0Oo0)) {
            this.O0o0oOoOo0oOoO0o0O = null;
        } else {
            Matcher matcher3 = O0O0o0OoOo0oO0oO0o.matcher(str);
            this.O0o0oOoOo0oOoO0o0O = matcher3.find() ? matcher3.group(2) : null;
        }
    }

    public final String o0OoO0oO0oOoO0O0oO() {
        String str = this.O0OoO0OoOoOo0oO0oO;
        return str == null ? "US-ASCII" : str;
    }
}
