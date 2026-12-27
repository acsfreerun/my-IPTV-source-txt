package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class OoO0O0OoOo0oOoO0Oo extends oO0Oo0o0oO0o0Oo0Oo {
    public String O0OoO0OoOoOo0oO0oO;
    public String O0oOoOoO0O0O0O0o0O;
    public com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.O0OoO0OoOoOo0oO0oO o0OoO0o0Oo0o0o0OoO;
    public String oO0o0O0O0o0o0oOo0o;
    public String oOo0Oo0oO0Oo0O0Oo0;
    public final StringBuilder O0o0oOoOo0oOoO0o0O = new StringBuilder();
    public boolean o0o0o0oOoO0oOo0OoO = false;
    public final StringBuilder O0O0o0OoOo0oO0oO0o = new StringBuilder();
    public boolean o0o0oO0o0O0O0OoOo0 = false;
    public boolean oOoO0O0O0o0oOoOoO0 = false;
    public boolean oO0O0O0O0oOoO0O0Oo = false;

    @Override // com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.oO0Oo0o0oO0o0Oo0Oo
    /* renamed from: O0oOo0OoOo0o0o0o0o */
    public OoO0O0OoOo0oOoO0Oo o0o0o0oOoO0oOo0OoO() {
        this.oOo0Oo0oO0Oo0O0Oo0 = null;
        this.O0OoO0OoOoOo0oO0oO = null;
        oO0Oo0o0oO0o0Oo0Oo.O0O0o0OoOo0oO0oO0o(this.O0o0oOoOo0oOoO0o0O);
        this.O0oOoOoO0O0O0O0o0O = null;
        this.o0o0o0oOoO0oOo0OoO = false;
        oO0Oo0o0oO0o0Oo0Oo.O0O0o0OoOo0oO0oO0o(this.O0O0o0OoOo0oO0oO0o);
        this.oO0o0O0O0o0o0oOo0o = null;
        this.oOoO0O0O0o0oOoOoO0 = false;
        this.o0o0oO0o0O0O0OoOo0 = false;
        this.oO0O0O0O0oOoO0O0Oo = false;
        this.o0OoO0o0Oo0o0o0OoO = null;
        return this;
    }

    public final void o0O0oO0O0oO0O0o0Oo(String str) {
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o(str.trim());
    }

    public final boolean o0OoO0o0Oo0o0o0OoO() {
        return this.o0OoO0o0Oo0o0o0OoO != null;
    }

    public final void o0OoOoOo0O0OoOoOo0() {
        if (this.o0OoO0o0Oo0o0o0OoO == null) {
            this.o0OoO0o0Oo0o0o0OoO = new com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.O0OoO0OoOoOo0oO0oO();
        }
        boolean z = this.o0o0o0oOoO0oOo0OoO;
        StringBuilder sb = this.O0O0o0OoOo0oO0oO0o;
        StringBuilder sb2 = this.O0o0oOoOo0oOoO0o0O;
        if (z && this.o0OoO0o0Oo0o0o0OoO.o0OoO0oO0oOoO0O0oO < 512) {
            String strTrim = (sb2.length() > 0 ? sb2.toString() : this.O0oOoOoO0O0O0O0o0O).trim();
            if (strTrim.length() > 0) {
                this.o0OoO0o0Oo0o0o0OoO.o0OoO0oO0oOoO0O0oO(strTrim, this.o0o0oO0o0O0O0OoOo0 ? sb.length() > 0 ? sb.toString() : this.oO0o0O0O0o0o0oOo0o : this.oOoO0O0O0o0oOoOoO0 ? "" : null);
            }
        }
        oO0Oo0o0oO0o0Oo0Oo.O0O0o0OoOo0oO0oO0o(sb2);
        this.O0oOoOoO0O0O0O0o0O = null;
        this.o0o0o0oOoO0oOo0OoO = false;
        oO0Oo0o0oO0o0Oo0Oo.O0O0o0OoOo0oO0oO0o(sb);
        this.oO0o0O0O0o0o0oOo0o = null;
        this.o0o0oO0o0O0O0OoOo0 = false;
        this.oOoO0O0O0o0oOoOoO0 = false;
    }

    public final String o0o0o0OoOo0o0oO0oO() {
        String str = this.oOo0Oo0oO0Oo0O0Oo0;
        if (str == null || str.length() == 0) {
            throw new com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.O0OoO0OoOoOo0oO0oO("Must be false");
        }
        return this.oOo0Oo0oO0Oo0O0Oo0;
    }

    public final void o0o0oO0o0O0O0OoOo0(String str) {
        this.o0o0oO0o0O0O0OoOo0 = true;
        String str2 = this.oO0o0O0O0o0o0oOo0o;
        StringBuilder sb = this.O0O0o0OoOo0oO0oO0o;
        if (str2 != null) {
            sb.append(str2);
            this.oO0o0O0O0o0o0oOo0o = null;
        }
        if (sb.length() == 0) {
            this.oO0o0O0O0o0o0oOo0o = str;
        } else {
            sb.append(str);
        }
    }

    public final void oO0O0O0O0oOoO0O0Oo(String str) {
        String strReplace = str.replace((char) 0, (char) 65533);
        String str2 = this.oOo0Oo0oO0Oo0O0Oo0;
        if (str2 != null) {
            strReplace = str2.concat(strReplace);
        }
        this.oOo0Oo0oO0Oo0O0Oo0 = strReplace;
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o(strReplace.trim());
    }

    public final void oO0o0O0O0o0o0oOo0o(char c) {
        this.o0o0oO0o0O0O0OoOo0 = true;
        String str = this.oO0o0O0O0o0o0oOo0o;
        StringBuilder sb = this.O0O0o0OoOo0oO0oO0o;
        if (str != null) {
            sb.append(str);
            this.oO0o0O0O0o0o0oOo0o = null;
        }
        sb.append(c);
    }

    public final void oOoO0O0O0o0oOoOoO0(int[] iArr) {
        this.o0o0oO0o0O0O0OoOo0 = true;
        String str = this.oO0o0O0O0o0o0oOo0o;
        StringBuilder sb = this.O0O0o0OoOo0oO0oO0o;
        if (str != null) {
            sb.append(str);
            this.oO0o0O0O0o0o0oOo0o = null;
        }
        for (int i : iArr) {
            sb.appendCodePoint(i);
        }
    }
}
