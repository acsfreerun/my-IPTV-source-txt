package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.util.Locale;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public enum O0oOo0OoO0oOo0oOo0 extends Oo0OoO0oOo0oO0o0o0 {
    public O0oOo0OoO0oOo0oOo0() {
        super("RcdataLessthanSign", 10);
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.Oo0OoO0oOo0oO0o0o0
    public final void O0o0oOoOo0oOoO0o0O(o0o0o0o0o0oOoOoOo0 r7, o0OoO0oO0oOoO0O0oO r8) {
        if (r8.oO0o0o0O0O0oOoOo0o('/') == false) goto L7;
        r7.O0o0oOoOo0oOoO0o0O();
        r7.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.o0OoO0o0Oo0o0o0OoO);
        r7.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO();
        return;
    L7:
        if (r8.oO0OoOoO0o0Oo0Oo0o() == true) goto L9;
    L34:
        r7.O0O0o0OoOo0oO0oO0o("<");
        r7.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.O0OoO0OoOoOo0oO0oO);
        return;
    L9:
        if (r7.o0OoOoOo0O0OoOoOo0 == null) goto L34;
        if (r7.O0oOo0OoOo0o0o0o0o != null) goto L13;
        r7.O0oOo0OoOo0o0o0o0o = "</" + r7.o0OoOoOo0O0OoOoOo0;
    L13:
        String r0 = r7.O0oOo0OoOo0o0o0o0o;
        boolean r3 = true;
        int r4 = -1;
        if (r0.equals(r8.o0OoO0o0Oo0o0o0OoO) == false) goto L21;
        int r1 = r8.o0o0o0OoOo0o0oO0oO;
        if (r1 != (-1)) goto L19;
        r3 = false;
    L31:
        if (r3 == true) goto L34;
        OoO0O0OoOo0oOoO0Oo r82 = r7.O0OoO0OoOoOo0oO0oO(false);
        r82.o0O0oO0O0oO0O0o0Oo(r7.o0OoOoOo0O0OoOoOo0);
        r7.oO0O0O0O0oOoO0O0Oo = r82;
        r7.oO0O0O0O0oOoO0O0Oo();
        r7.o0OoOoOo0O0OoOoOo0(Oo0OoO0oOo0oO0o0o0.oO0o0O0O0o0o0oOo0o);
        return;
    L19:
        if (r1 >= r8.O0oOoOoO0O0O0O0o0O) goto L31;
    L21:
        r8.o0OoO0o0Oo0o0o0OoO = r0;
        Locale r12 = Locale.ENGLISH;
        int r5 = r8.oO0oO0oOo0oO0oO0Oo(r0.toLowerCase(r12));
        if (r5 <= (-1)) goto L24;
        r8.o0o0o0OoOo0o0oO0oO = r8.O0oOoOoO0O0O0O0o0O + r5;
        goto L31
    L24:
        int r02 = r8.oO0oO0oOo0oO0oO0Oo(r0.toUpperCase(r12));
        if (r02 > (-1)) goto L28;
        r3 = false;
    L28:
        if (r3 == false) goto L30;
        r4 = r8.O0oOoOoO0O0O0O0o0O + r02;
    L30:
        r8.o0o0o0OoOo0o0oO0oO = r4;
        goto L31
    }
}
