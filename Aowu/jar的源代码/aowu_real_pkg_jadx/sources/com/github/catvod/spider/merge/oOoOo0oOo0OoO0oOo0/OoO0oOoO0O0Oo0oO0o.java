package com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0;

import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class OoO0oOoO0O0Oo0oO0o extends o0O0oO0O0oO0O0o0Oo {
    public OoO0oOoO0O0Oo0oO0o(String str) {
        this.O0o0oOoOo0oOoO0o0O = str;
    }

    public static boolean o0oO0oO0O0oO0O0O0o(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    /* renamed from: Oo0O0o0oO0o0oOoOo0, reason: merged with bridge method [inline-methods] */
    public OoO0oOoO0O0Oo0oO0o clone() {
        return (OoO0oOoO0O0Oo0oO0o) super.clone();
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public void OoO0oOoO0O0Oo0oO0o(Appendable appendable, int i, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) throws IOException {
        boolean z;
        boolean z2;
        boolean z3 = o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O;
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = this.o0OoO0oO0oOoO0O0oO;
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = o0oooooo0o0oooooo0 instanceof oOoO0O0O0o0oOoOoO0 ? (oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0 : null;
        boolean z4 = z3 && !oOoO0O0O0o0oOoOoO0.OoO0O0Oo0o0OoOoO0O(o0oooooo0o0oooooo0);
        if (z4) {
            boolean z5 = (this.oOo0Oo0oO0Oo0O0Oo0 == 0 && oooo0o0o0o0oooooo0 != null && oooo0o0o0o0oooooo0.O0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO) || (this.o0OoO0oO0oOoO0O0oO instanceof oO0o0O0O0o0o0oOo0o);
            boolean z6 = o0O0oO0O0oO0O0o0Oo() == null && oooo0o0o0o0oooooo0 != null && oooo0o0o0o0oooooo0.O0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO;
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo = o0O0oO0O0oO0O0o0Oo();
            if ((((o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo instanceof oOoO0O0O0o0oOoOoO0) && ((oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo).OoO0O0OoOo0oOoO0Oo(o0O0o0OoOo0oO0oO0o)) || ((o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo instanceof OoO0oOoO0O0Oo0oO0o) && com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(((OoO0oOoO0O0Oo0oO0o) o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo).O0OoO0o0o0oOo0oO0O()))) && com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(O0OoO0o0o0oOo0oO0O())) {
                return;
            }
            if (this.oOo0Oo0oO0Oo0O0Oo0 == 0 && oooo0o0o0o0oooooo0 != null && oooo0o0o0o0oooooo0.O0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O && !com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(O0OoO0o0o0oOo0oO0O())) {
                o0OoOoOo0O0OoOoOo0.o0o0o0OoOo0o0oO0oO(appendable, i, o0O0o0OoOo0oO0oO0o);
            }
            z = z5;
            z2 = z6;
        } else {
            z = false;
            z2 = false;
        }
        o0OoO0o0Oo0o0o0OoO.oOo0Oo0oO0Oo0O0Oo0(appendable, O0OoO0o0o0oOo0oO0O(), o0O0o0OoOo0oO0oO0o, false, z4, z, z2);
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public String o0OoOoOo0O0OoOoOo0() {
        return "#text";
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final String toString() {
        return O0oOo0OoOo0o0o0o0o();
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public void oO0o0o0O0O0oOoOo0o(Appendable appendable, int i, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
    }
}
