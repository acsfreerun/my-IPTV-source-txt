package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum O0oOoOoO0O0O0O0o0O extends o0oO0oO0O0oO0O0O0o {
    public O0oOoOoO0O0O0O0o0O() {
        super("InColumnGroup", 11);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0oO0oO0O0oO0O0O0o
    public final boolean O0OoO0OoOoOo0oO0oO(oO0Oo0o0oO0o0Oo0Oo r11, oOo0Oo0oO0Oo0O0Oo0 r12) {
        if (o0oO0oO0O0oO0O0O0o.o0OoO0oO0oOoO0O0oO(r11) == false) goto L6;
        r12.o0Oo0o0O0o0o0o0O0o((O0OoOoO0OoO0o0O0Oo) r11);
        return true;
    L6:
        int r0 = com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.oO0o0O0O0o0o0oOo0o.O0oOoOoO0O0O0O0o0O(r11.o0OoO0oO0oOoO0O0oO);
        if (r0 == 0) goto L61;
        char r2 = 0;
        O0oOoO0O0Oo0OoOo0o r6 = o0oO0oO0O0oO0O0O0o.O0o0oOoOo0oOoO0o0O;
        if (r0 == 1) goto L38;
        if (r0 != 2) goto L12;
        String r02 = ((o0OoOo0O0o0OoOoOoO) r11).O0OoO0OoOoOo0oO0oO;
        r02.getClass();
        if (r02.equals("template") == false) goto L27;
        r12.o0Oo0oO0o0oO0OoO0o(r11, r6);
        return true;
    L27:
        if (r02.equals("colgroup") == true) goto L31;
        return O0o0oOoOo0oOoO0o0O(r11, r12);
    L31:
        if (r12.O0O0o0OoOo0oO0oO0o(r02) == true) goto L34;
        r12.oO0o0O0O0o0o0oOo0o(this);
        return false;
    L34:
        r12.Oo0O0o0oO0o0oOoOo0();
        r12.o0OoO0o0Oo0o0o0OoO = o0oO0oO0O0oO0O0O0o.o0o0oO0o0O0O0OoOo0;
        return true;
    L12:
        if (r0 != 3) goto L14;
        r12.oO0OoOoO0o0Oo0Oo0o((oOo0oO0oOo0Oo0o0oO) r11);
        return true;
    L14:
        if (r0 == 5) goto L18;
        return O0o0oOoOo0oOoO0o0O(r11, r12);
    L18:
        if (r12.O0O0o0OoOo0oO0oO0o("html") == false) goto L21;
        return true;
    L21:
        return O0o0oOoOo0oOoO0o0O(r11, r12);
    L38:
        oOo0OoO0O0oO0o0oOo r03 = (oOo0OoO0O0oO0o0oOo) r11;
        String r7 = r03.O0OoO0OoOoOo0oO0oO;
        r7.getClass();
        switch(r7.hashCode()) {
            case -1321546630: goto L50;
            case 98688: goto L46;
            case 3213227: goto L42;
            default: goto L40;
        };
    L40:
        r2 = 65535;
    L52:
        switch(r2) {
            case 0: goto L59;
            case 1: goto L57;
            case 2: goto L55;
            default: goto L54;
        };
    L55:
        r12.O0O0o0OoOo0oO0oO0o = r11;
        return o0oO0oO0O0oO0O0O0o.O0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(r11, r12);
    L57:
        r12.O0oOoO0O0Oo0OoOo0o(r03);
        return true;
    L59:
        r12.o0Oo0oO0o0oO0OoO0o(r11, r6);
        return true;
    L54:
        return O0o0oOoOo0oOoO0o0O(r11, r12);
    L42:
        if (r7.equals("html") == false) goto L40;
        r2 = 2;
        goto L52
    L46:
        if (r7.equals("col") == false) goto L40;
        r2 = 1;
        goto L52
    L50:
        if (r7.equals("template") == true) goto L52;
    L61:
        r12.oO0o0O0O0o0o0oOo0o(this);
        return true;
    }

    public final boolean O0o0oOoOo0oOoO0o0O(oO0Oo0o0oO0o0Oo0Oo r2, oOo0Oo0oO0Oo0O0Oo0 r3) {
        if (r3.O0O0o0OoOo0oO0oO0o("colgroup") == true) goto L6;
        r3.oO0o0O0O0o0o0oOo0o(this);
        return false;
    L6:
        r3.Oo0O0o0oO0o0oOoOo0();
        r3.o0OoO0o0Oo0o0o0OoO = o0oO0oO0O0oO0O0O0o.o0o0oO0o0O0O0OoOo0;
        r3.oO0oO0oO0O0Oo0OoO0(r2);
        return true;
    }
}
