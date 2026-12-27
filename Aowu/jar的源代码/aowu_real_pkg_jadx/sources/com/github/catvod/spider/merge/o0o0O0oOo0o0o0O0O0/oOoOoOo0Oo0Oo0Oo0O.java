package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum oOoOoOo0Oo0Oo0Oo0O extends Oo0OoO0oOo0oO0o0o0 {
    public oOoOoOo0Oo0Oo0Oo0O() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.Oo0OoO0oOo0oO0o0o0
    public final void O0o0oOoOo0oOoO0o0O(o0o0o0o0o0oOoOoOo0 o0o0o0o0o0ooooooo0, o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) throws IOException {
        char cO0oOoOoO0O0O0O0o0O = o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O();
        if (cO0oOoOoO0O0O0O0o0O == '\t' || cO0oOoOoO0O0O0O0o0O == '\n' || cO0oOoOoO0O0O0O0o0O == '\f' || cO0oOoOoO0O0O0O0o0O == '\r' || cO0oOoOoO0O0O0O0o0O == ' ') {
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.oOo0OoO0O0O0Oo0oO0);
            return;
        }
        if (cO0oOoOoO0O0O0O0o0O == '\"') {
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.Oo0o0oOo0oOoOo0O0o);
            return;
        }
        if (cO0oOoOoO0O0O0O0o0O == '\'') {
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.o0Oo0o0o0oO0OoOoOo);
            return;
        }
        O0O0o0oOo0oOo0O0Oo o0O0o0oOo0oOo0O0Oo = Oo0OoO0oOo0oO0o0o0.o0OoO0oO0oOoO0O0oO;
        if (cO0oOoOoO0O0O0O0o0O == '>') {
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO.o0o0o0oOoO0oOo0OoO = true;
            o0o0o0o0o0ooooooo0.oOoO0O0O0o0oOoOoO0();
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(o0O0o0oOo0oOo0O0Oo);
            return;
        }
        if (cO0oOoOoO0O0O0O0o0O != 65535) {
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO.o0o0o0oOoO0oOo0OoO = true;
            o0o0o0o0o0ooooooo0.oOoO0O0O0o0oOoOoO0();
        } else {
            o0o0o0o0o0ooooooo0.o0OoO0o0Oo0o0o0OoO(this);
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO.o0o0o0oOoO0oOo0OoO = true;
            o0o0o0o0o0ooooooo0.oOoO0O0O0o0oOoOoO0();
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(o0O0o0oOo0oOo0O0Oo);
        }
    }
}
