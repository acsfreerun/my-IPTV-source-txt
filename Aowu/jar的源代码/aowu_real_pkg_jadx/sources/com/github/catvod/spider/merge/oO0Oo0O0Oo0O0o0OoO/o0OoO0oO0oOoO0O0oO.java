package com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoO0oO0oOoO0O0oO extends O0OoO0OoOoOo0oO0oO {
    public o0OoO0oO0oOoO0O0oO(List list) {
        this.o0OoO0oO0oOoO0O0oO.addAll(list);
        this.oOo0Oo0oO0Oo0O0Oo0 = this.o0OoO0oO0oOoO0O0oO.size();
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO
    public final boolean o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo02) {
        for (int i = this.oOo0Oo0oO0Oo0O0Oo0 - 1; i >= 0; i--) {
            if (!((o0o0o0OoOo0o0oO0oO) this.o0OoO0oO0oOoO0O0oO.get(i)).o0OoO0oO0oOoO0O0oO(oooo0o0o0o0oooooo0, oooo0o0o0o0oooooo02)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO("", this.o0OoO0oO0oOoO0O0oO);
    }

    public o0OoO0oO0oOoO0O0oO(o0o0o0OoOo0o0oO0oO... o0o0o0oooo0o0oo0ooArr) {
        this(Arrays.asList(o0o0o0oooo0o0oo0ooArr));
    }
}
