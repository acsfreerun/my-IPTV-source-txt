package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum o0o0oO0o0O0O0OoOo0 extends o0oO0oO0O0oO0O0O0o {
    public o0o0oO0o0O0O0OoOo0() {
        super("InSelect", 15);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0oO0oO0O0oO0O0O0o
    public final boolean O0OoO0OoOoOo0oO0oO(oO0Oo0o0oO0o0Oo0Oo r13, oOo0Oo0oO0Oo0O0Oo0 r14) {
        int r0 = com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.oO0o0O0O0o0o0oOo0o.O0oOoOoO0O0O0O0o0O(r13.o0OoO0oO0oOoO0O0oO);
        if (r0 == 0) goto L116;
        O0oOoO0O0Oo0OoOo0o r3 = o0oO0oO0O0oO0O0O0o.O0o0oOoOo0oOoO0o0O;
        if (r0 == 1) goto L75;
        char r9 = 3;
        if (r0 == 2) goto L27;
        if (r0 != 3) goto L10;
        r14.oO0OoOoO0o0Oo0Oo0o((oOo0oO0oOo0Oo0o0oO) r13);
        return true;
    L10:
        if (r0 != 4) goto L12;
        O0OoOoO0OoO0o0O0Oo r132 = (O0OoOoO0OoO0o0O0Oo) r13;
        if (r132.oOo0Oo0oO0Oo0O0Oo0.equals(o0oO0oO0O0oO0O0O0o.o0o0o0O0O0OoO0oOo0) == false) goto L23;
        r14.oO0o0O0O0o0o0oOo0o(this);
        return false;
    L23:
        r14.o0Oo0o0O0o0o0o0O0o(r132);
        return true;
    L12:
        if (r0 == 5) goto L16;
        r14.oO0o0O0O0o0o0oOo0o(this);
        return false;
    L16:
        if (r14.O0O0o0OoOo0oO0oO0o("html") == true) goto L18;
        r14.oO0o0O0O0o0o0oOo0o(this);
    L18:
        return true;
    L27:
        String r02 = ((o0OoOo0O0o0OoOoOoO) r13).O0OoO0OoOoOo0oO0oO;
        r02.getClass();
        switch(r02.hashCode()) {
            case -1321546630: goto L42;
            case -1010136971: goto L38;
            case -906021636: goto L34;
            case -80773204: goto L31;
            default: goto L29;
        };
    L29:
        r9 = 65535;
    L45:
        switch(r9) {
            case 0: goto L73;
            case 1: goto L68;
            case 2: goto L62;
            case 3: goto L49;
            default: goto L46;
        };
    L46:
        r14.oO0o0O0O0o0o0oOo0o(this);
        return false;
    L73:
        r14.O0O0o0OoOo0oO0oO0o = r13;
        return r3.O0OoO0OoOoOo0oO0oO(r13, r14);
    L49:
        if (r14.O0O0o0OoOo0oO0oO0o("option") == false) goto L56;
        if (r14.o0OoO0oO0oOoO0O0oO(r14.o0o0o0oOoO0oOo0OoO()) == null) goto L56;
        if (r14.o0OoO0oO0oOoO0O0oO(r14.o0o0o0oOoO0oOo0OoO()).O0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0.equals("optgroup") == false) goto L56;
        r14.OoOo0Oo0Oo0o0o0Oo0("option");
    L56:
        if (r14.O0O0o0OoOo0oO0oO0o("optgroup") == false) goto L59;
        r14.Oo0O0o0oO0o0oOoOo0();
        return true;
    L59:
        r14.oO0o0O0O0o0o0oOo0o(this);
        return true;
    L62:
        if (r14.o0OoOoOo0O0OoOoOo0(r02) == true) goto L65;
        r14.oO0o0O0O0o0o0oOo0o(this);
        return false;
    L65:
        r14.o0oO0oO0O0oO0O0O0o(r02);
        r14.OoO0O0OoOo0oOoO0Oo();
        return true;
    L68:
        if (r14.O0O0o0OoOo0oO0oO0o("option") == false) goto L71;
        r14.Oo0O0o0oO0o0oOoOo0();
        return true;
    L71:
        r14.oO0o0O0O0o0o0oOo0o(this);
        return true;
    L31:
        if (r02.equals("optgroup") == true) goto L45;
    L34:
        if (r02.equals("select") == false) goto L29;
        r9 = 2;
        goto L45
    L38:
        if (r02.equals("option") == false) goto L29;
        r9 = 1;
        goto L45
    L42:
        if (r02.equals("template") == false) goto L29;
        r9 = 0;
        goto L45
    L75:
        oOo0OoO0O0oO0o0oOo r03 = (oOo0OoO0O0oO0o0oOo) r13;
        String r92 = r03.O0OoO0OoOoOo0oO0oO;
        if (r92.equals("html") == false) goto L80;
        r14.O0O0o0OoOo0oO0oO0o = r03;
        return o0oO0oO0O0oO0O0O0o.O0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(r03, r14);
    L80:
        if (r92.equals("option") == false) goto L87;
        if (r14.O0O0o0OoOo0oO0oO0o("option") == false) goto L84;
        r14.OoOo0Oo0Oo0o0o0Oo0("option");
    L84:
        r14.oO0o0o0O0O0oOoOo0o(r03);
        return true;
    L87:
        if (r92.equals("optgroup") == false) goto L97;
        if (r14.O0O0o0OoOo0oO0oO0o("option") == false) goto L92;
        r14.OoOo0Oo0Oo0o0o0Oo0("option");
    L92:
        if (r14.O0O0o0OoOo0oO0oO0o("optgroup") == false) goto L94;
        r14.OoOo0Oo0Oo0o0o0Oo0("optgroup");
    L94:
        r14.oO0o0o0O0O0oOoOo0o(r03);
        return true;
    L97:
        if (r92.equals("select") == false) goto L101;
        r14.oO0o0O0O0o0o0oOo0o(this);
        return r14.OoOo0Oo0Oo0o0o0Oo0("select");
    L101:
        if (com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(r92, Oo0O0o0oO0o0oOoOo0.OoOo0Oo0Oo0o0o0Oo0) == false) goto L108;
        r14.oO0o0O0O0o0o0oOo0o(this);
        if (r14.o0OoOoOo0O0OoOoOo0("select") == true) goto L105;
        return false;
    L105:
        r14.OoOo0Oo0Oo0o0o0Oo0("select");
        return r14.oO0oO0oO0O0Oo0OoO0(r03);
    L108:
        if (r92.equals("script") == false) goto L110;
    L114:
        r14.O0O0o0OoOo0oO0oO0o = r13;
        return r3.O0OoO0OoOoOo0oO0oO(r13, r14);
    L110:
        if (r92.equals("template") == true) goto L114;
        r14.oO0o0O0O0o0o0oOo0o(this);
        return false;
    L116:
        r14.oO0o0O0O0o0o0oOo0o(this);
        return false;
    }
}
