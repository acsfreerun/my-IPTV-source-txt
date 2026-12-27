package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum OoO0O0O0O0Oo0oO0O0 extends Oo0OoO0oOo0oO0o0o0 {
    public OoO0O0O0O0Oo0oO0O0() {
        super("RCDATAEndTagName", 12);
    }

    public static void O0oOoOoO0O0O0O0o0O(o0o0o0o0o0oOoOoOo0 o0o0o0o0o0ooooooo0, o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        o0o0o0o0o0ooooooo0.O0O0o0OoOo0oO0oO0o("</");
        o0o0o0o0o0ooooooo0.oO0o0O0O0o0o0oOo0o(o0o0o0o0o0ooooooo0.oO0o0O0O0o0o0oOo0o);
        o0ooo0oo0oooo0o0oo.O0OoO0o0o0oOo0oO0O();
        o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.O0OoO0OoOoOo0oO0oO);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.Oo0OoO0oOo0oO0o0o0
    public final void O0o0oOoOo0oOoO0o0O(o0o0o0o0o0oOoOoOo0 o0o0o0o0o0ooooooo0, o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) throws IOException {
        if (o0ooo0oo0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o()) {
            String strOO0o0O0O0o0o0oOo0o = o0ooo0oo0oooo0o0oo.oO0o0O0O0o0o0oOo0o();
            o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(strOO0o0O0O0o0o0oOo0o);
            o0o0o0o0o0ooooooo0.oO0o0O0O0o0o0oOo0o.append(strOO0o0O0O0o0o0oOo0o);
            return;
        }
        char cO0oOoOoO0O0O0O0o0O = o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O();
        if (cO0oOoOoO0O0O0O0o0O == '\t' || cO0oOoOoO0O0O0O0o0O == '\n' || cO0oOoOoO0O0O0O0o0O == '\f' || cO0oOoOoO0O0O0O0o0O == '\r' || cO0oOoOoO0O0O0O0o0O == ' ') {
            if (o0o0o0o0o0ooooooo0.o0O0oO0O0oO0O0o0Oo()) {
                o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.oOo0oO0oOo0Oo0o0oO);
                return;
            } else {
                O0oOoOoO0O0O0O0o0O(o0o0o0o0o0ooooooo0, o0ooo0oo0oooo0o0oo);
                return;
            }
        }
        if (cO0oOoOoO0O0O0O0o0O == '/') {
            if (o0o0o0o0o0ooooooo0.o0O0oO0O0oO0O0o0Oo()) {
                o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.Oo0O0O0o0oOoO0o0Oo);
                return;
            } else {
                O0oOoOoO0O0O0O0o0O(o0o0o0o0o0ooooooo0, o0ooo0oo0oooo0o0oo);
                return;
            }
        }
        if (cO0oOoOoO0O0O0O0o0O != '>') {
            O0oOoOoO0O0O0O0o0O(o0o0o0o0o0ooooooo0, o0ooo0oo0oooo0o0oo);
        } else if (!o0o0o0o0o0ooooooo0.o0O0oO0O0oO0O0o0Oo()) {
            O0oOoOoO0O0O0O0o0O(o0o0o0o0o0ooooooo0, o0ooo0oo0oooo0o0oo);
        } else {
            o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo();
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.o0OoO0oO0oOoO0O0oO);
        }
    }
}
