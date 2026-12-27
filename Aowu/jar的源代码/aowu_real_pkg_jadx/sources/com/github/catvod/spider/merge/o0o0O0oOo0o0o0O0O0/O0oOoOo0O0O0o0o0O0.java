package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum O0oOoOo0O0O0o0o0O0 extends Oo0OoO0oOo0oO0o0o0 {
    public O0oOoOo0O0O0o0o0O0() {
        super("BeforeAttributeValue", 36);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.Oo0OoO0oOo0oO0o0o0
    public final void O0o0oOoOo0oOoO0o0O(o0o0o0o0o0oOoOoOo0 o0o0o0o0o0ooooooo0, o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) throws IOException {
        char cO0oOoOoO0O0O0O0o0O = o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O();
        oOo0oO0o0O0O0O0oO0 ooo0oo0o0o0o0o0oo0 = Oo0OoO0oOo0oO0o0o0.oO0Oo0o0oO0o0Oo0Oo;
        if (cO0oOoOoO0O0O0O0o0O == 0) {
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
            o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o((char) 65533);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(ooo0oo0o0o0o0o0oo0);
            return;
        }
        if (cO0oOoOoO0O0O0O0o0O != ' ') {
            if (cO0oOoOoO0O0O0O0o0O == '\"') {
                o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.oOo0OoO0O0oO0o0oOo);
                return;
            }
            if (cO0oOoOoO0O0O0O0o0O != '`') {
                O0O0o0oOo0oOo0O0Oo o0O0o0oOo0oOo0O0Oo = Oo0OoO0oOo0oO0o0o0.o0OoO0oO0oOoO0O0oO;
                if (cO0oOoOoO0O0O0O0o0O == 65535) {
                    o0o0o0o0o0ooooooo0.o0OoO0o0Oo0o0o0OoO(this);
                    o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo();
                    o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(o0O0o0oOo0oOo0O0Oo);
                    return;
                }
                if (cO0oOoOoO0O0O0O0o0O == '\t' || cO0oOoOoO0O0O0O0o0O == '\n' || cO0oOoOoO0O0O0O0o0O == '\f' || cO0oOoOoO0O0O0O0o0O == '\r') {
                    return;
                }
                if (cO0oOoOoO0O0O0O0o0O == '&') {
                    o0ooo0oo0oooo0o0oo.O0OoO0o0o0oOo0oO0O();
                    o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(ooo0oo0o0o0o0o0oo0);
                    return;
                }
                if (cO0oOoOoO0O0O0O0o0O == '\'') {
                    o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.OoO0O0OoOo0oOoO0Oo);
                    return;
                }
                switch (cO0oOoOoO0O0O0O0o0O) {
                    case '<':
                    case '=':
                        break;
                    case '>':
                        o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
                        o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo();
                        o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(o0O0o0oOo0oOo0O0Oo);
                        break;
                    default:
                        o0ooo0oo0oooo0o0oo.O0OoO0o0o0oOo0oO0O();
                        o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(ooo0oo0o0o0o0o0oo0);
                        break;
                }
                return;
            }
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
            o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o(cO0oOoOoO0O0O0O0o0O);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(ooo0oo0o0o0o0o0oo0);
        }
    }
}
