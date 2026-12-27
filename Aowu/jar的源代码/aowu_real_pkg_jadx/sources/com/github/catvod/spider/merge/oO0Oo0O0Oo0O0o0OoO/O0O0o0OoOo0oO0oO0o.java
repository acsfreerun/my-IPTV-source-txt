package com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0O0o0OoOo0oO0oO0o extends o0o0o0OoOo0o0oO0oO {
    public String o0OoO0oO0oOoO0O0oO;
    public Pattern oOo0Oo0oO0Oo0O0Oo0;

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO
    public final boolean o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo02) {
        String str = this.o0OoO0oO0oOoO0O0oO;
        return oooo0o0o0o0oooooo02.oO0O0O0O0oOoO0O0Oo(str) && this.oOo0Oo0oO0Oo0O0Oo0.matcher(oooo0o0o0o0oooooo02.O0OoO0OoOoOo0oO0oO(str)).find();
    }

    public final String toString() {
        return "[" + this.o0OoO0oO0oOoO0O0oO + "~=" + this.oOo0Oo0oO0Oo0O0Oo0.toString() + "]";
    }
}
