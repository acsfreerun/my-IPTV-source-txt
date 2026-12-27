package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum Oo0o0oOo0oOoOo0O0o extends Oo0OoO0oOo0oO0o0o0 {
    public Oo0o0oOo0oOoOo0O0o() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.Oo0OoO0oOo0oO0o0o0
    public final void O0o0oOoOo0oOoO0o0O(o0o0o0o0o0oOoOoOo0 o0o0o0o0o0ooooooo0, o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) throws IOException {
        char cO0OoO0o0Oo0o0o0OoO = o0ooo0oo0oooo0o0oo.o0OoO0o0Oo0o0o0OoO();
        if (cO0OoO0o0Oo0o0o0OoO == 0) {
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
            o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO();
            o0o0o0o0o0ooooooo0.O0oOoOoO0O0O0O0o0O((char) 65533);
            return;
        }
        if (cO0OoO0o0Oo0o0o0OoO == '-') {
            o0o0o0o0o0ooooooo0.O0oOoOoO0O0O0O0o0O(cO0OoO0o0Oo0o0o0OoO);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.oO0oO0oO0O0Oo0OoO0);
            o0o0o0o0o0ooooooo0.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO();
        } else if (cO0OoO0o0Oo0o0o0OoO == '<') {
            o0o0o0o0o0ooooooo0.O0oOoOoO0O0O0O0o0O(cO0OoO0o0Oo0o0o0OoO);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.OoOo0Oo0Oo0o0o0Oo0);
            o0o0o0o0o0ooooooo0.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO();
        } else if (cO0OoO0o0Oo0o0o0OoO != 65535) {
            o0o0o0o0o0ooooooo0.O0O0o0OoOo0oO0oO0o(o0ooo0oo0oooo0o0oo.oOoO0O0O0o0oOoOoO0('-', '<', 0));
        } else {
            o0o0o0o0o0ooooooo0.o0OoO0o0Oo0o0o0OoO(this);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.o0OoO0oO0oOoO0O0oO);
        }
    }
}
