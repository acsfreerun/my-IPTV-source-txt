package com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class OoO0oOoO0O0Oo0oO0o extends o0Oo0o0O0o0o0o0O0o {
    public final com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0 oOo0Oo0oO0Oo0O0Oo0;

    public OoO0oOoO0O0Oo0oO0o(o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo) {
        this.o0OoO0oO0oOoO0O0oO = o0o0o0oooo0o0oo0oo;
        this.oOo0Oo0oO0Oo0O0Oo0 = new com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0(o0o0o0oooo0o0oo0oo);
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO
    public final boolean o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo02) {
        for (int i = 0; i < oooo0o0o0o0oooooo02.o0o0o0oOoO0oOo0OoO.size(); i++) {
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0) oooo0o0o0o0oooooo02.oOoO0O0O0o0oOoOoO0().get(i);
            if ((o0oooooo0o0oooooo0 instanceof com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) && this.oOo0Oo0oO0Oo0O0Oo0.OoO0O0OoOo0oOoO0Oo(oooo0o0o0o0oooooo02, (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0) != null) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return String.format(":has(%s)", this.o0OoO0oO0oOoO0O0oO);
    }
}
