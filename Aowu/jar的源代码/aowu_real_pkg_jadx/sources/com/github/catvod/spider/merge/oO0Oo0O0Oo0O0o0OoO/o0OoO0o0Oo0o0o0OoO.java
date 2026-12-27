package com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoO0o0Oo0o0o0OoO extends o0o0o0OoOo0o0oO0oO {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final Pattern oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ o0OoO0o0Oo0o0o0OoO(Pattern pattern, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = pattern;
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO
    public final boolean o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo02) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        Pattern pattern = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                return pattern.matcher(oooo0o0o0o0oooooo02.oO0Oo0o0oO0o0Oo0Oo()).find();
            case 1:
                return pattern.matcher(oooo0o0o0o0oooooo02.oOo0oO0oOo0Oo0o0oO()).find();
            case 2:
                return pattern.matcher(oooo0o0o0o0oooooo02.o0o0o0o0o0oOoOoOo0()).find();
            default:
                oooo0o0o0o0oooooo02.getClass();
                StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
                com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoOoOo0O0OoOoOo0(5, sbOOo0Oo0oO0Oo0O0Oo0), oooo0o0o0o0oooooo02);
                return pattern.matcher(com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0)).find();
        }
    }

    public final String toString() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        Pattern pattern = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                return ":matches(" + pattern + ")";
            case 1:
                return ":matchesOwn(" + pattern + ")";
            case 2:
                return ":matchesWholeOwnText(" + pattern + ")";
            default:
                return ":matchesWholeText(" + pattern + ")";
        }
    }
}
