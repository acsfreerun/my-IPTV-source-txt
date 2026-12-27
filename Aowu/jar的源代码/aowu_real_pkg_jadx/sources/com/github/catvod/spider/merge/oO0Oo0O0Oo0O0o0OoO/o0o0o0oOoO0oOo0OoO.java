package com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0o0oOoO0oOo0OoO extends o0o0o0OoOo0o0oO0oO {
    public final /* synthetic */ int O0OoO0OoOoOo0oO0oO;
    public final String o0OoO0oO0oOoO0O0oO;
    public final String oOo0Oo0oO0Oo0O0Oo0;

    public o0o0o0oOoO0oOo0OoO(String str, String str2, boolean z, int i) {
        this.O0OoO0OoOoOo0oO0oO = i;
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(str);
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(str2);
        this.o0OoO0oO0oOoO0O0oO = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0OoOoO0o0Oo0Oo0o(str);
        boolean z2 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
        str2 = z2 ? str2.substring(1, str2.length() - 1) : str2;
        String strO0Oo0o0O0o0o0o0O0o = (!z && z2) ? com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o(str2) : com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0OoOoO0o0Oo0Oo0o(str2);
        this.oOo0Oo0oO0Oo0O0Oo0 = strO0Oo0o0O0o0o0o0O0o;
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO
    public final boolean o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo02) {
        int i = this.O0OoO0OoOoOo0oO0oO;
        String str = this.oOo0Oo0oO0Oo0O0Oo0;
        String str2 = this.o0OoO0oO0oOoO0O0oO;
        switch (i) {
            case 0:
                return oooo0o0o0o0oooooo02.oO0O0O0O0oOoO0O0Oo(str2) && str.equalsIgnoreCase(oooo0o0o0o0oooooo02.O0OoO0OoOoOo0oO0oO(str2).trim());
            case 1:
                return oooo0o0o0o0oooooo02.oO0O0O0O0oOoO0O0Oo(str2) && com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o(oooo0o0o0o0oooooo02.O0OoO0OoOoOo0oO0oO(str2)).contains(str);
            case 2:
                return oooo0o0o0o0oooooo02.oO0O0O0O0oOoO0O0Oo(str2) && com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o(oooo0o0o0o0oooooo02.O0OoO0OoOoOo0oO0oO(str2)).endsWith(str);
            case 3:
                return !str.equalsIgnoreCase(oooo0o0o0o0oooooo02.O0OoO0OoOoOo0oO0oO(str2));
            default:
                return oooo0o0o0o0oooooo02.oO0O0O0O0oOoO0O0Oo(str2) && com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o(oooo0o0o0o0oooooo02.O0OoO0OoOoOo0oO0oO(str2)).startsWith(str);
        }
    }

    public final String toString() {
        int i = this.O0OoO0OoOoOo0oO0oO;
        String str = this.oOo0Oo0oO0Oo0O0Oo0;
        String str2 = this.o0OoO0oO0oOoO0O0oO;
        switch (i) {
            case 0:
                return "[" + str2 + "=" + str + "]";
            case 1:
                return "[" + str2 + "*=" + str + "]";
            case 2:
                return "[" + str2 + "$=" + str + "]";
            case 3:
                return "[" + str2 + "!=" + str + "]";
            default:
                return "[" + str2 + "^=" + str + "]";
        }
    }
}
