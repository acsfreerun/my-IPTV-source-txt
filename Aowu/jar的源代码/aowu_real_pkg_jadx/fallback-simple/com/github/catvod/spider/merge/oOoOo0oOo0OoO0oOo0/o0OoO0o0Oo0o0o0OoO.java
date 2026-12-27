package com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class o0OoO0o0Oo0o0o0OoO {
    public static final char[] o0OoO0oO0oOoO0O0oO = null;
    public static final HashMap oOo0Oo0oO0Oo0O0Oo0 = null;

    static {
        o0OoO0oO0oOoO0O0oO = new char[]{',', ';'};
        oOo0Oo0oO0Oo0O0Oo0 = new HashMap();
        oO0O0O0O0oOoO0O0Oo r0 = oO0O0O0O0oOoO0O0Oo.O0oOoOoO0O0O0O0o0O;
        Charset r02 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
        new ThreadLocal();
    }

    public static void o0OoO0oO0oOoO0O0oO(Appendable r4, oO0O0O0O0oOoO0O0Oo r5, int r6) {
        int r0 = Arrays.binarySearch(r5.O0OoO0OoOoOo0oO0oO, r6);
        if (r0 < 0) goto L10;
        String[] r2 = r5.O0o0oOoOo0oOoO0o0O;
        if (r0 >= (r2.length - 1)) goto L9;
        int r3 = r0 + 1;
        if (r5.O0OoO0OoOoOo0oO0oO[r3] != r6) goto L9;
        String r52 = r2[r3];
    L12:
        if ("".equals(r52) == true) goto L15;
        r4.append('&').append(r52).append(';');
        return;
    L15:
        r4.append("&#x").append(Integer.toHexString(r6)).append(';');
        return;
    L9:
        r52 = r2[r0];
        goto L12
    L10:
        r52 = "";
        goto L12
    }

    public static void oOo0Oo0oO0Oo0O0Oo0(Appendable r16, String r17, O0O0o0OoOo0oO0oO0o r18, boolean r19, boolean r20, boolean r21, boolean r22) {
        oO0O0O0O0oOoO0O0Oo r2 = r18.o0OoO0oO0oOoO0O0oO;
        CharsetEncoder r3 = (CharsetEncoder) r18.O0OoO0OoOoOo0oO0oO.get();
        if (r3 != null) goto L6;
        r3 = r18.oOo0Oo0oO0Oo0O0Oo0();
    L6:
        int r4 = r18.O0o0oOoOo0oOoO0o0O;
        int r5 = r17.length();
        int r7 = 0;
        boolean r8 = false;
        boolean r9 = false;
        boolean r10 = false;
    L7:
        if (r7 >= r5) goto L79;
        int r12 = r17.codePointAt(r7);
        boolean r14 = true;
        if (r20 == false) goto L24;
        if (com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O(r12) == false) goto L20;
        if (r21 == false) goto L15;
        if (r9 == true) goto L15;
    L78:
        r7 = r7 + Character.charCount(r12);
    L15:
        if (r10 == true) goto L78;
        if (r22 == false) goto L19;
        r8 = true;
        goto L78
    L19:
        r16.append(' ');
        r10 = true;
        goto L78
    L20:
        if (r8 == false) goto L22;
        r16.append(' ');
        r8 = false;
    L22:
        r9 = true;
        r10 = false;
    L24:
        if (r12 >= 65536) goto L74;
        char r15 = (char) r12;
        if (r15 != '\t') goto L28;
    L73:
        r16.append(r15);
        goto L78
    L28:
        if (r15 == '\n') goto L73;
        if (r15 == '\r') goto L73;
        if (r15 != '\"') goto L34;
        if (r19 == false) goto L72;
        r16.append("&quot;");
        goto L78
    L72:
        r16.append(r15);
        goto L78
    L34:
        if (r15 != '&') goto L36;
        r16.append("&amp;");
        goto L78
    L36:
        if (r15 != '<') goto L38;
        if (r19 == true) goto L63;
    L68:
        r16.append("&lt;");
        goto L78
    L63:
        if (r2 == oO0O0O0O0oOoO0O0Oo.O0oOoOoO0O0O0O0o0O) goto L68;
        if (r18.oO0o0O0O0o0o0oOo0o == 2) goto L68;
        r16.append(r15);
        goto L78
    L38:
        if (r15 != '>') goto L40;
        if (r19 == true) goto L60;
        r16.append("&gt;");
        goto L78
    L60:
        r16.append(r15);
        goto L78
    L40:
        if (r15 == 160) goto L55;
        if (r15 < ' ') goto L53;
        int r6 = com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.oO0o0O0O0o0o0oOo0o.O0oOoOoO0O0O0O0o0O(r4);
        if (r6 == 0) goto L47;
        if (r6 == 1) goto L50;
        r14 = r3.canEncode(r15);
    L50:
        if (r14 == false) goto L53;
        r16.append(r15);
        goto L78
    L47:
        if (r15 < 128) goto L50;
        r14 = false;
    L53:
        o0OoO0oO0oOoO0O0oO(r16, r2, r12);
        goto L78
    L55:
        if (r2 == oO0O0O0O0oOoO0O0Oo.O0oOoOoO0O0O0O0o0O) goto L57;
        r16.append("&nbsp;");
        goto L78
    L57:
        r16.append("&#xa0;");
        goto L78
    L74:
        String r62 = new String(Character.toChars(r12));
        if (r3.canEncode(r62) == false) goto L77;
        r16.append(r62);
        goto L78
    L77:
        o0OoO0oO0oOoO0O0oO(r16, r2, r12);
        goto L78
    }
}
