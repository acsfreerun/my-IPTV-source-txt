package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum o0o0o0oOoOo0Oo0OoO extends Oo0OoO0oOo0oO0o0o0 {
    public o0o0o0oOoOo0Oo0OoO() {
        super("CdataSection", 66);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.Oo0OoO0oOo0oO0o0o0
    public final void O0o0oOoOo0oOoO0o0O(o0o0o0o0o0oOoOoOo0 o0o0o0o0o0ooooooo0, o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) throws IOException {
        String strO0OoO0OoOoOo0oO0oO;
        int iOO0oO0oOo0oO0oO0Oo = o0ooo0oo0oooo0o0oo.oO0oO0oOo0oO0oO0Oo("]]>");
        if (iOO0oO0oOo0oO0oO0Oo != -1) {
            strO0OoO0OoOoOo0oO0oO = o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO, o0ooo0oo0oooo0o0oo.oO0o0O0O0o0o0oOo0o, o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O, iOO0oO0oOo0oO0oO0Oo);
            o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O += iOO0oO0oOo0oO0oO0Oo;
        } else {
            int i = o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO;
            int i2 = o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O;
            if (i - i2 < 3) {
                o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0();
                char[] cArr = o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO;
                String[] strArr = o0ooo0oo0oooo0o0oo.oO0o0O0O0o0o0oOo0o;
                int i3 = o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O;
                strO0OoO0OoOoOo0oO0oO = o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(cArr, strArr, i3, o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO - i3);
                o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O = o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO;
            } else {
                int i4 = i - 2;
                strO0OoO0OoOoOo0oO0oO = o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO, o0ooo0oo0oooo0o0oo.oO0o0O0O0o0o0oOo0o, i2, i4 - i2);
                o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O = i4;
            }
        }
        o0o0o0o0o0ooooooo0.oO0o0O0O0o0o0oOo0o.append(strO0OoO0OoOoOo0oO0oO);
        if (o0ooo0oo0oooo0o0oo.O0oOo0OoOo0o0o0o0o("]]>") || o0ooo0oo0oooo0o0oo.o0O0oO0O0oO0O0o0Oo()) {
            String string = o0o0o0o0o0ooooooo0.oO0o0O0O0o0o0oOo0o.toString();
            OoOo0Oo0Oo0o0o0Oo0 ooOo0Oo0Oo0o0o0Oo0 = new OoOo0Oo0Oo0o0o0Oo0();
            ooOo0Oo0Oo0o0o0Oo0.oOo0Oo0oO0Oo0O0Oo0 = string;
            o0o0o0o0o0ooooooo0.o0o0o0oOoO0oOo0OoO(ooOo0Oo0Oo0o0o0Oo0);
            o0o0o0o0o0ooooooo0.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.o0OoO0oO0oOoO0O0oO);
        }
    }
}
