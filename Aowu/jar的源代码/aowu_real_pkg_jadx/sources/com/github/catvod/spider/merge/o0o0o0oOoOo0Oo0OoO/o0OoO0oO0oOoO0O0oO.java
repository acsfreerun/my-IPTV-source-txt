package com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO;

import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class o0OoO0oO0oOoO0O0oO {
    public static final Charset o0OoO0oO0oOoO0O0oO;

    static {
        Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");
        Charset charsetForName = Charset.forName("UTF-8");
        o0OoO0oO0oOoO0O0oO = charsetForName;
        charsetForName.name();
    }
}
