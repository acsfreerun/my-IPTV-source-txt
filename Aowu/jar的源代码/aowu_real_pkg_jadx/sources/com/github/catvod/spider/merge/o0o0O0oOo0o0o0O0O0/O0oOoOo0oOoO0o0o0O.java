package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum O0oOoOo0oOoO0o0o0O extends Oo0OoO0oOo0oO0o0o0 {
    public O0oOoOo0oOoO0o0o0O() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.Oo0OoO0oOo0oO0o0o0
    public final void O0o0oOoOo0oOoO0o0O(o0o0o0o0o0oOoOoOo0 o0o0o0o0o0ooooooo0, o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) throws IOException {
        char cO0oOoOoO0O0O0O0o0O = o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O();
        Oo0o0oOo0oOoOo0O0o oo0o0oOo0oOoOo0O0o = Oo0OoO0oOo0oO0o0o0.OoO0oO0O0oO0O0oO0o;
        if (cO0oOoOoO0O0O0O0o0O == 0) {
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
            o0o0o0o0o0ooooooo0.O0oOoOoO0O0O0O0o0O((char) 65533);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(oo0o0oOo0oOoOo0O0o);
            return;
        }
        if (cO0oOoOoO0O0O0O0o0O == '-') {
            o0o0o0o0o0ooooooo0.O0oOoOoO0O0O0O0o0O(cO0oOoOoO0O0O0O0o0O);
            return;
        }
        if (cO0oOoOoO0O0O0O0o0O == '<') {
            o0o0o0o0o0ooooooo0.O0oOoOoO0O0O0O0o0O(cO0oOoOoO0O0O0O0o0O);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.OoOo0Oo0Oo0o0o0Oo0);
        } else if (cO0oOoOoO0O0O0O0o0O == '>') {
            o0o0o0o0o0ooooooo0.O0oOoOoO0O0O0O0o0O(cO0oOoOoO0O0O0O0o0O);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.o0o0o0oOoO0oOo0OoO);
        } else if (cO0oOoOoO0O0O0O0o0O != 65535) {
            o0o0o0o0o0ooooooo0.O0oOoOoO0O0O0O0o0O(cO0oOoOoO0O0O0O0o0O);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(oo0o0oOo0oOoOo0O0o);
        } else {
            o0o0o0o0o0ooooooo0.o0OoO0o0Oo0o0o0OoO(this);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.o0OoO0oO0oOoO0O0oO);
        }
    }
}
