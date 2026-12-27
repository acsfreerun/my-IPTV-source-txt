package com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0O0o0OoOo0oO0oO0o implements Cloneable {
    public int O0o0oOoOo0oOoO0o0O;
    public oO0O0O0O0oOoO0O0Oo o0OoO0oO0oOoO0O0oO = oO0O0O0O0oOoO0O0Oo.base;
    public Charset oOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
    public final ThreadLocal O0OoO0OoOoOo0oO0oO = new ThreadLocal();
    public final boolean O0oOoOoO0O0O0O0o0O = true;
    public final int o0o0o0oOoO0oOo0OoO = 1;
    public final int O0O0o0OoOo0oO0oO0o = 30;
    public final int oO0o0O0O0o0o0oOo0o = 1;

    /* renamed from: o0OoO0oO0oOoO0O0oO, reason: merged with bridge method [inline-methods] */
    public final O0O0o0OoOo0oO0oO0o clone() {
        try {
            O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = (O0O0o0OoOo0oO0oO0o) super.clone();
            String strName = this.oOo0Oo0oO0Oo0O0Oo0.name();
            o0O0o0OoOo0oO0oO0o.getClass();
            o0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0 = Charset.forName(strName);
            o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO = oO0O0O0O0oOoO0O0Oo.valueOf(this.o0OoO0oO0oOoO0O0oO.name());
            return o0O0o0OoOo0oO0oO0o;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final CharsetEncoder oOo0Oo0oO0Oo0O0Oo0() {
        CharsetEncoder charsetEncoderNewEncoder = this.oOo0Oo0oO0Oo0O0Oo0.newEncoder();
        this.O0OoO0OoOoOo0oO0oO.set(charsetEncoderNewEncoder);
        String strName = charsetEncoderNewEncoder.charset().name();
        this.O0o0oOoOo0oOoO0o0O = strName.equals("US-ASCII") ? 1 : strName.startsWith("UTF-") ? 2 : 3;
        return charsetEncoderNewEncoder;
    }
}
