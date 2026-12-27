package com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0;

import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0oO0o0O0O0OoOo0 extends o0O0oO0O0oO0O0o0Oo {
    public final boolean Oo0O0o0oO0o0oOoOo0(String str) {
        return !com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(O0OoO0OoOoOo0oO0oO(str));
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final void OoO0oOoO0O0Oo0oO0o(Appendable appendable, int i, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) throws IOException {
        if (this.oOo0Oo0oO0Oo0O0Oo0 > 0 && o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O) {
            appendable.append('\n');
        }
        if (o0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o != 1 || Oo0O0o0oO0o0oOoOo0("publicId") || Oo0O0o0oO0o0oOoOo0("systemId")) {
            appendable.append("<!DOCTYPE");
        } else {
            appendable.append("<!doctype");
        }
        if (Oo0O0o0oO0o0oOoOo0("name")) {
            appendable.append(" ").append(O0OoO0OoOoOo0oO0oO("name"));
        }
        if (Oo0O0o0oO0o0oOoOo0("pubSysKey")) {
            appendable.append(" ").append(O0OoO0OoOoOo0oO0oO("pubSysKey"));
        }
        if (Oo0O0o0oO0o0oOoOo0("publicId")) {
            appendable.append(" \"").append(O0OoO0OoOoOo0oO0oO("publicId")).append('\"');
        }
        if (Oo0O0o0oO0o0oOoOo0("systemId")) {
            appendable.append(" \"").append(O0OoO0OoOoOo0oO0oO("systemId")).append('\"');
        }
        appendable.append('>');
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final String o0OoOoOo0O0OoOoOo0() {
        return "#doctype";
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final void oO0o0o0O0O0oOoOo0o(Appendable appendable, int i, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
    }
}
