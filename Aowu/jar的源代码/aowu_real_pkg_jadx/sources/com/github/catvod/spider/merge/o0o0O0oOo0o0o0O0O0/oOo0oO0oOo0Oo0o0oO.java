package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oOo0oO0oOo0Oo0o0oO extends oO0Oo0o0oO0o0Oo0Oo {
    public String O0OoO0OoOoOo0oO0oO;
    public final StringBuilder oOo0Oo0oO0Oo0O0Oo0 = new StringBuilder();

    public oOo0oO0oOo0Oo0o0oO() {
        this.o0OoO0oO0oOoO0O0oO = 4;
    }

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.oO0Oo0o0oO0o0Oo0Oo
    public final void o0o0o0oOoO0oOo0OoO() {
        oO0Oo0o0oO0o0Oo0Oo.O0O0o0OoOo0oO0oO0o(this.oOo0Oo0oO0Oo0O0Oo0);
        this.O0OoO0OoOoOo0oO0oO = null;
    }

    public final void o0o0oO0o0O0O0OoOo0(String str) {
        String str2 = this.O0OoO0OoOoOo0oO0oO;
        StringBuilder sb = this.oOo0Oo0oO0Oo0O0Oo0;
        if (str2 != null) {
            sb.append(str2);
            this.O0OoO0OoOoOo0oO0oO = null;
        }
        if (sb.length() == 0) {
            this.O0OoO0OoOoOo0oO0oO = str;
        } else {
            sb.append(str);
        }
    }

    public final void oO0o0O0O0o0o0oOo0o(char c) {
        String str = this.O0OoO0OoOoOo0oO0oO;
        StringBuilder sb = this.oOo0Oo0oO0Oo0O0Oo0;
        if (str != null) {
            sb.append(str);
            this.O0OoO0OoOoOo0oO0oO = null;
        }
        sb.append(c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<!--");
        String string = this.O0OoO0OoOoOo0oO0oO;
        if (string == null) {
            string = this.oOo0Oo0oO0Oo0O0Oo0.toString();
        }
        return com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo.o0o0oO0o0O0O0OoOo0(sb, string, "-->");
    }
}
