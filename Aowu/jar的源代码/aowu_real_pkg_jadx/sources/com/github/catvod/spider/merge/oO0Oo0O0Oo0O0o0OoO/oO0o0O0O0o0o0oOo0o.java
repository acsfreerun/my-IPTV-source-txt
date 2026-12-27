package com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oO0o0O0O0o0o0oOo0o extends o0o0o0OoOo0o0oO0oO {
    public final int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ int oOo0Oo0oO0Oo0O0Oo0;

    public oO0o0O0O0o0o0oOo0o(int i, int i2) {
        this.oOo0Oo0oO0Oo0O0Oo0 = i2;
        this.o0OoO0oO0oOoO0O0oO = i;
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO
    public final boolean o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo02) {
        int i = this.oOo0Oo0oO0Oo0O0Oo0;
        int i2 = this.o0OoO0oO0oOoO0O0oO;
        switch (i) {
            case 0:
                if (oooo0o0o0o0oooooo02.o0Oo0oO0o0oO0OoO0o() == i2) {
                }
                break;
            case 1:
                if (oooo0o0o0o0oooooo02.o0Oo0oO0o0oO0OoO0o() > i2) {
                }
                break;
            default:
                if (oooo0o0o0o0oooooo0 == oooo0o0o0o0oooooo02 || oooo0o0o0o0oooooo02.o0Oo0oO0o0oO0OoO0o() >= i2) {
                }
                break;
        }
        return false;
    }

    public final String toString() {
        int i = this.oOo0Oo0oO0Oo0O0Oo0;
        int i2 = this.o0OoO0oO0oOoO0O0oO;
        switch (i) {
            case 0:
                return String.format(":eq(%d)", Integer.valueOf(i2));
            case 1:
                return String.format(":gt(%d)", Integer.valueOf(i2));
            default:
                return String.format(":lt(%d)", Integer.valueOf(i2));
        }
    }
}
