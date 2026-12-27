package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum o0O0oO0O0oO0O0o0Oo extends o0oO0oO0O0oO0O0O0o {
    public o0O0oO0O0oO0O0o0Oo() {
        super("InFrameset", 19);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0oO0oO0O0oO0O0O0o
    public final boolean O0OoO0OoOoOo0oO0oO(oO0Oo0o0oO0o0Oo0Oo oo0oo0o0oo0o0oo0oo, oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0) {
        oOo0OoO0O0oO0o0oOo ooo0ooo0o0oo0o0ooo;
        if (o0oO0oO0O0oO0O0O0o.o0OoO0oO0oOoO0O0oO(oo0oo0o0oo0o0oo0oo)) {
            ooo0oo0oo0oo0o0oo0.o0Oo0o0O0o0o0o0O0o((O0OoOoO0OoO0o0O0Oo) oo0oo0o0oo0o0oo0oo);
            return true;
        }
        if (oo0oo0o0oo0o0oo0oo.o0OoO0oO0oOoO0O0oO()) {
            ooo0oo0oo0oo0o0oo0.oO0OoOoO0o0Oo0Oo0o((oOo0oO0oOo0Oo0o0oO) oo0oo0o0oo0o0oo0oo);
            return true;
        }
        if (oo0oo0o0oo0o0oo0oo.oOo0Oo0oO0Oo0O0Oo0()) {
            ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o(this);
            return false;
        }
        if (!oo0oo0o0oo0o0oo0oo.O0oOoOoO0O0O0O0o0O()) {
            if (oo0oo0o0oo0o0oo0oo.O0o0oOoOo0oOoO0o0O() && ((o0OoOo0O0o0OoOoOoO) oo0oo0o0oo0o0oo0oo).O0OoO0OoOoOo0oO0oO.equals("frameset")) {
                if (ooo0oo0oo0oo0o0oo0.O0O0o0OoOo0oO0oO0o("html")) {
                    ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o(this);
                    return false;
                }
                ooo0oo0oo0oo0o0oo0.Oo0O0o0oO0o0oOoOo0();
                if (!ooo0oo0oo0oo0o0oo0.O0O0o0OoOo0oO0oO0o("frameset")) {
                    ooo0oo0oo0oo0o0oo0.o0OoO0o0Oo0o0o0OoO = o0oO0oO0O0oO0O0O0o.O0oOoO0O0Oo0OoOo0o;
                    return true;
                }
            } else {
                if (!oo0oo0o0oo0o0oo0oo.O0OoO0OoOoOo0oO0oO()) {
                    ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o(this);
                    return false;
                }
                if (!ooo0oo0oo0oo0o0oo0.O0O0o0OoOo0oO0oO0o("html")) {
                    ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o(this);
                }
            }
            return true;
        }
        ooo0ooo0o0oo0o0ooo = (oOo0OoO0O0oO0o0oOo) oo0oo0o0oo0o0oo0oo;
        String str = ooo0ooo0o0oo0o0ooo.O0OoO0OoOoOo0oO0oO;
        str.getClass();
        switch (str) {
            case "frameset":
                ooo0oo0oo0oo0o0oo0.oO0o0o0O0O0oOoOo0o(ooo0ooo0o0oo0o0ooo);
                break;
            case "html":
                ooo0oo0oo0oo0o0oo0.O0O0o0OoOo0oO0oO0o = ooo0ooo0o0oo0o0ooo;
                break;
            case "frame":
                ooo0oo0oo0oo0o0oo0.O0oOoO0O0Oo0OoOo0o(ooo0ooo0o0oo0o0ooo);
                break;
            case "noframes":
                ooo0oo0oo0oo0o0oo0.O0O0o0OoOo0oO0oO0o = ooo0ooo0o0oo0o0ooo;
                break;
            default:
                ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o(this);
                break;
        }
        return true;
    }
}
