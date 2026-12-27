package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum Oo0o0OoOoO0oO0O0O0 extends Oo0OoO0oOo0oO0o0o0 {
    public Oo0o0OoOoO0oO0O0O0() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.Oo0OoO0oOo0oO0o0o0
    public final void O0o0oOoOo0oOoO0o0O(o0o0o0o0o0oOoOoOo0 o0o0o0o0o0ooooooo0, o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) throws IOException {
        String strO0o0o0oOoO0oOo0OoO = o0ooo0oo0oooo0o0oo.o0o0o0oOoO0oOo0OoO(false);
        if (strO0o0o0oOoO0oOo0OoO.length() > 0) {
            o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo.o0o0oO0o0O0O0OoOo0(strO0o0o0oOoO0oOo0OoO);
        } else {
            o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0 = true;
        }
        char cO0oOoOoO0O0O0O0o0O = o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O();
        if (cO0oOoOoO0O0O0O0o0O == 0) {
            o0o0o0o0o0ooooooo0.o0o0o0OoOo0o0oO0oO(this);
            o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o((char) 65533);
            return;
        }
        if (cO0oOoOoO0O0O0O0o0O == '\"') {
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.o0o0o0o0o0oOoOoOo0);
            return;
        }
        if (cO0oOoOoO0O0O0O0o0O != '&') {
            if (cO0oOoOoO0O0O0O0o0O != 65535) {
                o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o(cO0oOoOoO0O0O0O0o0O);
                return;
            } else {
                o0o0o0o0o0ooooooo0.o0OoO0o0Oo0o0o0OoO(this);
                o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.o0OoO0oO0oOoO0O0oO);
                return;
            }
        }
        int[] iArrOOo0Oo0oO0Oo0O0Oo0 = o0o0o0o0o0ooooooo0.oOo0Oo0oO0Oo0O0Oo0('\"', true);
        OoO0O0OoOo0oOoO0Oo ooO0O0OoOo0oOoO0Oo = o0o0o0o0o0ooooooo0.oO0O0O0O0oOoO0O0Oo;
        if (iArrOOo0Oo0oO0Oo0O0Oo0 != null) {
            ooO0O0OoOo0oOoO0Oo.oOoO0O0O0o0oOoOoO0(iArrOOo0Oo0oO0Oo0O0Oo0);
        } else {
            ooO0O0OoOo0oOoO0Oo.oO0o0O0O0o0o0oOo0o('&');
        }
    }
}
