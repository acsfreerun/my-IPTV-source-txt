package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum o0o0oO0O0OoO0o0OoO extends Oo0OoO0oOo0oO0o0o0 {
    public o0o0oO0O0OoO0o0OoO() {
        super("TagName", 9);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.Oo0OoO0oOo0oO0o0o0
    public final void O0o0oOoOo0oOoO0o0O(o0o0o0o0o0oOoOoOo0 o0o0o0o0o0ooooooo0, o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) throws IOException {
        char c;
        o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0();
        int i = o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O;
        int i2 = o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO;
        char[] cArr = o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO;
        int i3 = i;
        while (i3 < i2 && (c = cArr[i3]) != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ' && c != '/' && c != '<' && c != '>') {
            i3++;
        }
        o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O = i3;
        o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(i3 > i ? o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO, o0ooo0oo0oooo0o0oo.oO0o0O0O0o0o0oOo0o, i, i3 - i) : "");
        char cO0oOoOoO0O0O0O0o0O = o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O();
        if (cO0oOoOoO0O0O0O0o0O == 0) {
            o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(Oo0OoO0oOo0oO0o0o0.O0oO0oOoOoOoO0oO0O);
            return;
        }
        if (cO0oOoOoO0O0O0O0o0O != ' ') {
            if (cO0oOoOoO0O0O0O0o0O == '/') {
                o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.Oo0O0O0o0oOoO0o0Oo);
                return;
            }
            O0O0o0oOo0oOo0O0Oo o0O0o0oOo0oOo0O0Oo = Oo0OoO0oOo0oO0o0o0.o0OoO0oO0oOoO0O0oO;
            if (cO0oOoOoO0O0O0O0o0O == '<') {
                o0ooo0oo0oooo0o0oo.O0OoO0o0o0oOo0oO0O();
                o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
            } else if (cO0oOoOoO0O0O0O0o0O != '>') {
                if (cO0oOoOoO0O0O0O0o0O == 65535) {
                    o0o0o0o0o0ooooooo0.o0OoO0o0Oo0o0o0OoO(this);
                    o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(o0O0o0oOo0oOo0O0Oo);
                    return;
                } else if (cO0oOoOoO0O0O0O0o0O != '\t' && cO0oOoOoO0O0O0O0o0O != '\n' && cO0oOoOoO0O0O0O0o0O != '\f' && cO0oOoOoO0O0O0O0o0O != '\r') {
                    OoO0O0OoOo0oOoO0Oo ooO0O0OoOo0oOoO0Oo = o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo;
                    ooO0O0OoOo0oOoO0Oo.getClass();
                    ooO0O0OoOo0oOoO0Oo.oO0O0O0O0oOoO0O0Oo(String.valueOf(cO0oOoOoO0O0O0O0o0O));
                    return;
                }
            }
            o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo();
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(o0O0o0oOo0oOo0O0Oo);
            return;
        }
        o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.oOo0oO0oOo0Oo0o0oO);
    }
}
