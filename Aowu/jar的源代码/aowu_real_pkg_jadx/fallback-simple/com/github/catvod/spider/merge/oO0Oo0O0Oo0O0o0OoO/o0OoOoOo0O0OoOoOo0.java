package com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoOoOo0O0OoOoOo0 {
    public static final Pattern O0O0o0OoOo0oO0oO0o = null;
    public static final String[] O0o0oOoOo0oOoO0o0O = null;
    public static final String[] O0oOoOoO0O0O0O0o0O = null;
    public static final Pattern o0o0o0oOoO0oOo0OoO = null;
    public final ArrayList O0OoO0OoOoOo0oO0oO;
    public final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0OoO0oO0oOoO0O0oO;
    public final String oOo0Oo0oO0Oo0O0Oo0;

    static {
        O0o0oOoOo0oOoO0o0O = new String[]{",", ">", "+", "~", " "};
        O0oOoOoO0O0O0O0o0O = new String[]{"=", "!=", "^=", "$=", "*=", "~="};
        o0o0o0oOoO0oOo0OoO = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
        O0O0o0OoOo0oO0oO0o = Pattern.compile("([+-])?(\\d+)");
    }

    public o0OoOoOo0O0OoOoOo0(String r2) {
        this.O0OoO0OoOoOo0oO0oO = new ArrayList();
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(r2);
        String r22 = r2.trim();
        this.oOo0Oo0oO0Oo0O0Oo0 = r22;
        this.o0OoO0oO0oOoO0O0oO = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(r22);
    }

    public static o0o0o0OoOo0o0oO0oO oOoO0O0O0o0oOoOoO0(String r1) {
        return new o0OoOoOo0O0OoOoOo0(r1).o0o0oO0o0O0O0OoOo0();
    L4:
        e = move-exception;
        throw new O0oOo0OoOo0o0o0o0o(e.getMessage());
    }

    public final void O0O0o0OoOo0oO0oO0o(boolean r5) {
        if (r5 == false) goto L4;
        String r0 = ":matchesOwn";
    L5:
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O r1 = this.o0OoO0oO0oOoO0O0oO;
        r1.oOoO0O0O0o0oOoOoO0(r0);
        String r12 = r1.O0O0o0OoOo0oO0oO0o('(', ')');
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(r12, r0.concat("(regex) query must not be empty"));
        if (r5 == false) goto L8;
        o0OoO0o0Oo0o0o0OoO r52 = new o0OoO0o0Oo0o0o0OoO(Pattern.compile(r12), 1);
    L9:
        this.O0OoO0OoOoOo0oO0oO.add(r52);
        return;
    L8:
        r52 = new o0OoO0o0Oo0o0o0OoO(Pattern.compile(r12), 0);
        goto L9
    L4:
        r0 = ":matches";
        goto L5
    }

    public final void O0OoO0OoOoOo0oO0oO(boolean r5) {
        if (r5 == false) goto L4;
        String r0 = ":containsOwn";
    L5:
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O r1 = this.o0OoO0oO0oOoO0O0oO;
        r1.oOoO0O0O0o0oOoOoO0(r0);
        String r12 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O.oO0oO0oO0O0Oo0OoO0(r1.O0O0o0OoOo0oO0oO0o('(', ')'));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(r12, r0.concat("(text) query must not be empty"));
        if (r5 == false) goto L8;
        O0oOoOoO0O0O0O0o0O r52 = new O0oOoOoO0O0O0O0o0O(r12, 4);
    L9:
        this.O0OoO0OoOoOo0oO0oO.add(r52);
        return;
    L8:
        r52 = new O0oOoOoO0O0O0O0o0O(r12, 5);
        goto L9
    L4:
        r0 = ":contains";
        goto L5
    }

    public final void O0o0oOoOo0oOoO0o0O(boolean r5) {
        if (r5 == false) goto L4;
        String r0 = ":containsWholeOwnText";
    L5:
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O r1 = this.o0OoO0oO0oOoO0O0oO;
        r1.oOoO0O0O0o0oOoOoO0(r0);
        String r12 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O.oO0oO0oO0O0Oo0OoO0(r1.O0O0o0OoOo0oO0oO0o('(', ')'));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(r12, r0.concat("(text) query must not be empty"));
        boolean r02 = false;
        if (r5 == false) goto L8;
        O0oOoOoO0O0O0O0o0O r52 = new O0oOoOoO0O0O0O0o0O(r12, 6, r02);
    L9:
        this.O0OoO0OoOoOo0oO0oO.add(r52);
        return;
    L8:
        r52 = new O0oOoOoO0O0O0O0o0O(r12, 7, r02);
        goto L9
    L4:
        r0 = ":containsWholeText";
        goto L5
    }

    public final void O0oOoOoO0O0O0O0o0O(boolean r11, boolean r12) {
        String r0 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0OoOoO0o0Oo0Oo0o(this.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o());
        Matcher r1 = o0o0o0oOoO0oOo0OoO.matcher(r0);
        Matcher r2 = O0O0o0OoOo0oO0oO0o.matcher(r0);
        if ("odd".equals(r0) == false) goto L6;
        int r02 = 2;
        int r13 = 1;
    L21:
        ArrayList r22 = this.O0OoO0OoOoOo0oO0oO;
        if (r12 == false) goto L28;
        if (r11 == false) goto L26;
        r22.add(new oO0O0O0O0oOoO0O0Oo(r02, r13, 2));
        return;
    L26:
        r22.add(new oO0O0O0O0oOoO0O0Oo(r02, r13, 3));
        return;
    L28:
        if (r11 == false) goto L31;
        r22.add(new oO0O0O0O0oOoO0O0Oo(r02, r13, 1));
        return;
    L31:
        r22.add(new oO0O0O0O0oOoO0O0Oo(r02, r13, 0));
        return;
    L6:
        if ("even".equals(r0) == false) goto L10;
        r02 = 2;
    L8:
        r13 = 0;
        goto L21
    L10:
        if (r1.matches() == false) goto L19;
        if (r1.group(3) == null) goto L14;
        r02 = Integer.parseInt(r1.group(1).replaceFirst("^\\+", ""));
    L16:
        if (r1.group(4) == null) goto L8;
        r13 = Integer.parseInt(r1.group(4).replaceFirst("^\\+", ""));
        goto L21
    L14:
        r02 = 1;
        goto L16
    L19:
        if (r2.matches() == false) goto L34;
        r13 = Integer.parseInt(r2.group().replaceFirst("^\\+", ""));
        r02 = 0;
        goto L21
    L34:
        throw new O0oOo0OoOo0o0o0o0o("Could not parse nth-index '%s': unexpected format", new Object[]{r0});
    }

    public final void o0OoO0oO0oOoO0O0oO(char r11) {
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O r0 = this.o0OoO0oO0oOoO0O0oO;
        r0.o0OoO0o0Oo0o0o0OoO();
        StringBuilder r1 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
    L4:
        if (r0.oO0o0O0oOoOoO0OoOo() == true) goto L18;
        if (r0.O0OoO0o0o0oOo0oO0O("(") == true) goto L7;
        if (r0.O0OoO0o0o0oOo0oO0O("[") == true) goto L10;
        if (r0.Oo0Oo0o0O0Oo0O0O0o(O0o0oOoOo0oOoO0o0O) == true) goto L14;
        r1.append(r0.o0o0oO0o0O0O0OoOo0());
        goto L4
    L14:
        if (r1.length() > 0) goto L18;
        r0.o0o0oO0o0O0O0OoOo0();
        goto L4
    L10:
        r1.append("[");
        r1.append(r0.O0O0o0OoOo0oO0oO0o('[', ']'));
        r1.append("]");
        goto L4
    L7:
        r1.append("(");
        r1.append(r0.O0O0o0OoOo0oO0oO0o('(', ')'));
        r1.append(")");
    L18:
        o0o0o0OoOo0o0oO0oO r02 = oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(r1));
        ArrayList r12 = this.O0OoO0OoOoOo0oO0oO;
        int r4 = 0;
        int r5 = 1;
        if (r12.size() != 1) goto L29;
        o0o0o0OoOo0o0oO0oO r2 = (o0o0o0OoOo0o0oO0oO) r12.get(0);
        if ((r2 instanceof oOo0Oo0oO0Oo0O0Oo0) == false) goto L28;
        if (r11 == ',') goto L28;
        oOo0Oo0oO0Oo0O0Oo0 r6 = (oOo0Oo0oO0Oo0O0Oo0) r2;
        int r7 = r6.oOo0Oo0oO0Oo0O0Oo0;
        if (r7 <= 0) goto L26;
        o0o0o0OoOo0o0oO0oO r62 = (o0o0o0OoOo0o0oO0oO) r6.o0OoO0oO0oOoO0O0oO.get(r7 - 1);
    L27:
        o0o0o0OoOo0o0oO0oO r72 = r62;
        o0o0o0OoOo0o0oO0oO r63 = r2;
        r2 = r72;
        boolean r73 = true;
    L30:
        r12.clear();
        if (r11 != ' ') goto L33;
        oO0o0o0O0O0oOoOo0o r3 = new oO0o0o0O0O0oOoOo0o(3);
        r3.o0OoO0oO0oOoO0O0oO = r2;
        o0OoO0oO0oOoO0O0oO r112 = new o0OoO0oO0oOoO0O0oO(new o0o0o0OoOo0o0oO0oO[]{r3, r02});
    L47:
        O0OoO0OoOoOo0oO0oO r22 = r112;
    L51:
        if (r73 == false) goto L53;
        oOo0Oo0oO0Oo0O0Oo0 r113 = (oOo0Oo0oO0Oo0O0Oo0) r63;
        r113.o0OoO0oO0oOoO0O0oO.set(r113.oOo0Oo0oO0Oo0O0Oo0 - 1, r22);
    L54:
        r12.add(r63);
        return;
    L53:
        r63 = r22;
        goto L54
    L33:
        if (r11 != '>') goto L35;
        oO0o0o0O0O0oOoOo0o r32 = new oO0o0o0O0O0oOoOo0o(r4);
        r32.o0OoO0oO0oOoO0O0oO = r2;
        r112 = new o0OoO0oO0oOoO0O0oO(new o0o0o0OoOo0o0oO0oO[]{r32, r02});
        goto L47
    L35:
        if (r11 != '~') goto L37;
        oO0o0o0O0O0oOoOo0o r33 = new oO0o0o0O0O0oOoOo0o(4);
        r33.o0OoO0oO0oOoO0O0oO = r2;
        r112 = new o0OoO0oO0oOoO0O0oO(new o0o0o0OoOo0o0oO0oO[]{r33, r02});
        goto L47
    L37:
        if (r11 == '+') goto L46;
        if (r11 != ',') goto L45;
        if ((r2 instanceof oOo0Oo0oO0Oo0O0Oo0) == false) goto L42;
        r22 = (oOo0Oo0oO0Oo0O0Oo0) r2;
    L43:
        ArrayList r114 = r22.o0OoO0oO0oOoO0O0oO;
        r114.add(r02);
        r22.oOo0Oo0oO0Oo0O0Oo0 = r114.size();
        goto L51
    L42:
        oOo0Oo0oO0Oo0O0Oo0 r115 = new oOo0Oo0oO0Oo0O0Oo0();
        ArrayList r34 = r115.o0OoO0oO0oOoO0O0oO;
        r34.add(r2);
        r115.oOo0Oo0oO0Oo0O0Oo0 = r34.size();
        r22 = r115;
        goto L43
    L45:
        throw new O0oOo0OoOo0o0o0o0o("Unknown combinator '%s'", new Object[]{Character.valueOf(r11)});
    L46:
        oO0o0o0O0O0oOoOo0o r35 = new oO0o0o0O0O0oOoOo0o(r5);
        r35.o0OoO0oO0oOoO0O0oO = r2;
        r112 = new o0OoO0oO0oOoO0O0oO(new o0o0o0OoOo0o0oO0oO[]{r35, r02});
        goto L47
    L26:
        r62 = null;
    L28:
        r63 = r2;
        r73 = false;
        goto L30
    L29:
        r2 = new o0OoO0oO0oOoO0O0oO(r12);
        goto L28
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0o0o0oOoO0oOo0OoO() {
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O r1 = this.o0OoO0oO0oOoO0O0oO;
        boolean r0 = r1.o0o0o0O0O0OoO0oOo0("#");
        boolean r2 = false;
        Object[] r22 = 0;
        Object[] r23 = 0;
        Object[] r24 = 0;
        Object[] r25 = 0;
        Object[] r26 = 0;
        Object[] r27 = 0;
        Object[] r28 = 0;
        ArrayList r3 = this.O0OoO0OoOoOo0oO0oO;
        if (r0 == false) goto L6;
        String r02 = r1.oO0O0O0O0oOoO0O0Oo();
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(r02);
        r3.add(new O0oOoOoO0O0O0O0o0O(r02, 8, r2));
        return;
    L6:
        int r4 = 2;
        if (r1.o0o0o0O0O0OoO0oOo0(".") == false) goto L10;
        String r03 = r1.oO0O0O0O0oOoO0O0Oo();
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(r03);
        r3.add(new O0oOoOoO0O0O0O0o0O(r03.trim(), r4, r28 == true ? 1 : 0));
        return;
    L10:
        int r6 = 1;
        if (r1.Oo0O0o0oO0o0oOoOo0() == false) goto L13;
    L171:
        int r04 = r1.O0OoO0OoOoOo0oO0oO;
    L173:
        if (r1.oO0o0O0oOoOoO0OoOo() == true) goto L179;
        if (r1.Oo0O0o0oO0o0oOoOo0() == true) goto L178;
        if (r1.Oo0Oo0o0O0Oo0O0O0o(new String[]{"*|", "|", "_", "-"}) == false) goto L179;
    L178:
        r1.O0OoO0OoOoOo0oO0oO++;
    L179:
        String r05 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0OoOoO0o0Oo0Oo0o(((String) r1.oOo0Oo0oO0Oo0O0Oo0).substring(r04, r1.O0OoO0OoOoOo0oO0oO));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(r05);
        int r7 = 9;
        if (r05.startsWith("*|") == false) goto L188;
        List r06 = Arrays.asList(new o0o0o0OoOo0o0oO0oO[]{new O0oOoOoO0O0O0O0o0O(r05.substring(2), r7, r24 == true ? 1 : 0), new O0oOoOoO0O0O0O0o0O(r05.replace("*|", ":"), 10, r23 == true ? 1 : 0)});
        oOo0Oo0oO0Oo0O0Oo0 r8 = new oOo0Oo0oO0Oo0O0Oo0();
        int r12 = r8.oOo0Oo0oO0Oo0O0Oo0;
        ArrayList r29 = r8.o0OoO0oO0oOoO0O0oO;
        if (r12 <= 1) goto L184;
        r29.add(new o0OoO0oO0oOoO0O0oO(r06));
    L185:
        r8.oOo0Oo0oO0Oo0O0Oo0 = r29.size();
        r3.add(r8);
        return;
    L184:
        r29.addAll(r06);
        goto L185
    L188:
        if (r05.contains("|") == false) goto L190;
        r05 = r05.replace("|", ":");
    L190:
        r3.add(new O0oOoOoO0O0O0O0o0O(r05, r7, r22 == true ? 1 : 0));
        return;
    L13:
        if (r1.O0OoO0o0o0oOo0oO0O("*|") == true) goto L171;
        boolean r07 = r1.O0OoO0o0o0oOo0oO0O("[");
        int r5 = 4;
        int r72 = 3;
        String r82 = this.oOo0Oo0oO0Oo0O0Oo0;
        if (r07 == false) goto L58;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O r08 = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(r1.O0O0o0OoOo0oO0oO0o('[', ']'));
        int r13 = r08.O0OoO0OoOoOo0oO0oO;
    L19:
        if (r08.oO0o0O0oOoOoO0OoOo() == true) goto L23;
        if (r08.Oo0Oo0o0O0Oo0O0O0o(O0oOoOoO0O0O0O0o0O) == true) goto L23;
        r08.O0OoO0OoOoOo0oO0oO++;
    L23:
        String r14 = ((String) r08.oOo0Oo0oO0Oo0O0Oo0).substring(r13, r08.O0OoO0OoOoOo0oO0oO);
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(r14);
        r08.o0OoO0o0Oo0o0o0OoO();
        if (r08.oO0o0O0oOoOoO0OoOo() == false) goto L32;
        if (r14.startsWith("^") == false) goto L29;
        r3.add(new O0oOoOoO0O0O0O0o0O(r14.substring(1), 1));
        return;
    L29:
        r3.add(new O0oOoOoO0O0O0O0o0O(r14, r27 == true ? 1 : 0, r26 == true ? 1 : 0));
        return;
    L32:
        if (r08.o0o0o0O0O0OoO0oOo0("=") == false) goto L36;
        r3.add(new o0o0o0oOoO0oOo0OoO(r14, r08.o0oO0oO0O0oO0O0O0o(), true, 0));
        return;
    L36:
        if (r08.o0o0o0O0O0OoO0oOo0("!=") == false) goto L40;
        r3.add(new o0o0o0oOoO0oOo0OoO(r14, r08.o0oO0oO0O0oO0O0O0o(), true, 3));
        return;
    L40:
        if (r08.o0o0o0O0O0OoO0oOo0("^=") == false) goto L44;
        r3.add(new o0o0o0oOoO0oOo0OoO(r14, r08.o0oO0oO0O0oO0O0O0o(), false, 4));
        return;
    L44:
        if (r08.o0o0o0O0O0OoO0oOo0("$=") == false) goto L48;
        r3.add(new o0o0o0oOoO0oOo0OoO(r14, r08.o0oO0oO0O0oO0O0O0o(), false, 2));
        return;
    L48:
        if (r08.o0o0o0O0O0OoO0oOo0("*=") == false) goto L52;
        r3.add(new o0o0o0oOoO0oOo0OoO(r14, r08.o0oO0oO0O0oO0O0O0o(), true, 1));
        return;
    L52:
        if (r08.o0o0o0O0O0OoO0oOo0("~=") == false) goto L56;
        Pattern r09 = Pattern.compile(r08.o0oO0oO0O0oO0O0O0o());
        O0O0o0OoOo0oO0oO0o r210 = new O0O0o0OoOo0oO0oO0o();
        r210.o0OoO0oO0oOoO0O0oO = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0OoOoO0o0Oo0Oo0o(r14);
        r210.oOo0Oo0oO0Oo0O0Oo0 = r09;
        r3.add(r210);
        return;
    L56:
        throw new O0oOo0OoOo0o0o0o0o("Could not parse attribute query '%s': unexpected token at '%s'", new Object[]{r82, r08.o0oO0oO0O0oO0O0O0o()});
    L58:
        if (r1.o0o0o0O0O0OoO0oOo0("*") == false) goto L62;
        r3.add(new O0o0oOoOo0oOoO0o0O(r25 == true ? 1 : 0));
        return;
    L62:
        if (r1.o0o0o0O0O0OoO0oOo0(":lt(") == false) goto L66;
        r3.add(new oO0o0O0O0o0o0oOo0o(oOo0Oo0oO0Oo0O0Oo0(), 2));
        return;
    L66:
        if (r1.o0o0o0O0O0OoO0oOo0(":gt(") == false) goto L70;
        r3.add(new oO0o0O0O0o0o0oOo0o(oOo0Oo0oO0Oo0O0Oo0(), 1));
        return;
    L70:
        if (r1.o0o0o0O0O0OoO0oOo0(":eq(") == false) goto L74;
        r3.add(new oO0o0O0O0o0o0oOo0o(oOo0Oo0oO0Oo0O0Oo0(), 0));
        return;
    L74:
        if (r1.O0OoO0o0o0oOo0oO0O(":has(") == false) goto L78;
        r1.oOoO0O0O0o0oOoOoO0(":has");
        String r010 = r1.O0O0o0OoOo0oO0oO0o('(', ')');
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(r010, ":has(selector) sub-select must not be empty");
        r3.add(new OoO0oOoO0O0Oo0oO0o(oOoO0O0O0o0oOoOoO0(r010)));
        return;
    L78:
        if (r1.O0OoO0o0o0oOo0oO0O(":contains(") == false) goto L82;
        O0OoO0OoOoOo0oO0oO(false);
        return;
    L82:
        if (r1.O0OoO0o0o0oOo0oO0O(":containsOwn(") == false) goto L86;
        O0OoO0OoOoOo0oO0oO(true);
        return;
    L86:
        if (r1.O0OoO0o0o0oOo0oO0O(":containsWholeText(") == false) goto L90;
        O0o0oOoOo0oOoO0o0O(false);
        return;
    L90:
        if (r1.O0OoO0o0o0oOo0oO0O(":containsWholeOwnText(") == false) goto L94;
        O0o0oOoOo0oOoO0o0O(true);
        return;
    L94:
        if (r1.O0OoO0o0o0oOo0oO0O(":containsData(") == false) goto L98;
        r1.oOoO0O0O0o0oOoOoO0(":containsData");
        String r011 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O.oO0oO0oO0O0Oo0OoO0(r1.O0O0o0OoOo0oO0oO0o('(', ')'));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(r011, ":containsData(text) query must not be empty");
        r3.add(new O0oOoOoO0O0O0O0o0O(r011, 3));
        return;
    L98:
        if (r1.O0OoO0o0o0oOo0oO0O(":matches(") == false) goto L102;
        O0O0o0OoOo0oO0oO0o(false);
        return;
    L102:
        if (r1.O0OoO0o0o0oOo0oO0O(":matchesOwn(") == false) goto L106;
        O0O0o0OoOo0oO0oO0o(true);
        return;
    L106:
        if (r1.O0OoO0o0o0oOo0oO0O(":matchesWholeText(") == false) goto L110;
        oO0o0O0O0o0o0oOo0o(false);
        return;
    L110:
        if (r1.O0OoO0o0o0oOo0oO0O(":matchesWholeOwnText(") == false) goto L114;
        oO0o0O0O0o0o0oOo0o(true);
        return;
    L114:
        if (r1.O0OoO0o0o0oOo0oO0O(":not(") == false) goto L118;
        r1.oOoO0O0O0o0oOoOoO0(":not");
        String r012 = r1.O0O0o0OoOo0oO0oO0o('(', ')');
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(r012, ":not(selector) subselect must not be empty");
        o0o0o0OoOo0o0oO0oO r013 = oOoO0O0O0o0oOoOoO0(r012);
        oO0o0o0O0O0oOoOo0o r15 = new oO0o0o0O0O0oOoOo0o(r4);
        r15.o0OoO0oO0oOoO0O0oO = r013;
        r3.add(r15);
        return;
    L118:
        if (r1.o0o0o0O0O0OoO0oOo0(":nth-child(") == false) goto L122;
        O0oOoOoO0O0O0O0o0O(false, false);
        return;
    L122:
        if (r1.o0o0o0O0O0OoO0oOo0(":nth-last-child(") == false) goto L126;
        O0oOoOoO0O0O0O0o0O(true, false);
        return;
    L126:
        if (r1.o0o0o0O0O0OoO0oOo0(":nth-of-type(") == false) goto L130;
        O0oOoOoO0O0O0O0o0O(false, true);
        return;
    L130:
        if (r1.o0o0o0O0O0OoO0oOo0(":nth-last-of-type(") == false) goto L134;
        O0oOoOoO0O0O0O0o0O(true, true);
        return;
    L134:
        if (r1.o0o0o0O0O0OoO0oOo0(":first-child") == false) goto L138;
        r3.add(new O0o0oOoOo0oOoO0o0O(r4));
        return;
    L138:
        if (r1.o0o0o0O0O0OoO0oOo0(":last-child") == false) goto L142;
        r3.add(new O0o0oOoOo0oOoO0o0O(r72));
        return;
    L142:
        if (r1.o0o0o0O0O0OoO0oOo0(":first-of-type") == false) goto L146;
        r3.add(new o0o0oO0o0O0O0OoOo0(0, 1, 3));
        return;
    L146:
        if (r1.o0o0o0O0O0OoO0oOo0(":last-of-type") == false) goto L150;
        r3.add(new oOoO0O0O0o0oOoOoO0(0, 1, 2));
        return;
    L150:
        if (r1.o0o0o0O0O0OoO0oOo0(":only-child") == false) goto L154;
        r3.add(new O0o0oOoOo0oOoO0o0O(r5));
        return;
    L154:
        if (r1.o0o0o0O0O0OoO0oOo0(":only-of-type") == false) goto L158;
        r3.add(new O0o0oOoOo0oOoO0o0O(5));
        return;
    L158:
        if (r1.o0o0o0O0O0OoO0oOo0(":empty") == false) goto L162;
        r3.add(new O0o0oOoOo0oOoO0o0O(r6));
        return;
    L162:
        if (r1.o0o0o0O0O0OoO0oOo0(":root") == false) goto L166;
        r3.add(new O0o0oOoOo0oOoO0o0O(6));
        return;
    L166:
        if (r1.o0o0o0O0O0OoO0oOo0(":matchText") == false) goto L170;
        r3.add(new O0o0oOoOo0oOoO0o0O(7));
        return;
    L170:
        throw new O0oOo0OoOo0o0o0o0o("Could not parse query '%s': unexpected token at '%s'", new Object[]{r82, r1.o0oO0oO0O0oO0O0O0o()});
    }

    public final o0o0o0OoOo0o0oO0oO o0o0oO0o0O0O0OoOo0() {
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O r0 = this.o0OoO0oO0oOoO0O0oO;
        r0.o0OoO0o0Oo0o0o0OoO();
        String[] r1 = O0o0oOoOo0oOoO0o0O;
        boolean r2 = r0.Oo0Oo0o0O0Oo0O0O0o(r1);
        ArrayList r3 = this.O0OoO0OoOoOo0oO0oO;
        if (r2 == false) goto L5;
        r3.add(new O0o0oOoOo0oOoO0o0O(8));
        o0OoO0oO0oOoO0O0oO(r0.o0o0oO0o0O0O0OoOo0());
    L7:
        if (r0.oO0o0O0oOoOoO0OoOo() == true) goto L15;
        boolean r22 = r0.o0OoO0o0Oo0o0o0OoO();
        if (r0.Oo0Oo0o0O0Oo0O0O0o(r1) == true) goto L10;
        if (r22 == true) goto L12;
        o0o0o0oOoO0oOo0OoO();
        goto L7
    L12:
        o0OoO0oO0oOoO0O0oO(' ');
        goto L7
    L10:
        o0OoO0oO0oOoO0O0oO(r0.o0o0oO0o0O0O0OoOo0());
        goto L7
    L15:
        if (r3.size() != 1) goto L19;
        return (o0o0o0OoOo0o0oO0oO) r3.get(0);
    L19:
        return new o0OoO0oO0oOoO0O0oO(r3);
    L5:
        o0o0o0oOoO0oOo0OoO();
        goto L7
    }

    public final void oO0o0O0O0o0o0oOo0o(boolean r5) {
        if (r5 == false) goto L4;
        String r0 = ":matchesWholeOwnText";
    L5:
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O r1 = this.o0OoO0oO0oOoO0O0oO;
        r1.oOoO0O0O0o0oOoOoO0(r0);
        String r12 = r1.O0O0o0OoOo0oO0oO0o('(', ')');
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(r12, r0.concat("(regex) query must not be empty"));
        if (r5 == false) goto L8;
        o0OoO0o0Oo0o0o0OoO r52 = new o0OoO0o0Oo0o0o0OoO(Pattern.compile(r12), 2);
    L9:
        this.O0OoO0OoOoOo0oO0oO.add(r52);
        return;
    L8:
        r52 = new o0OoO0o0Oo0o0o0OoO(Pattern.compile(r12), 3);
        goto L9
    L4:
        r0 = ":matchesWholeText";
        goto L5
    }

    public final int oOo0Oo0oO0Oo0O0Oo0() {
        String r0 = this.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o().trim();
        String[] r1 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO;
        boolean r12 = false;
        if (r0 != null) goto L5;
    L14:
        if (r12 == false) goto L18;
        return Integer.parseInt(r0);
    L18:
        throw new com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.O0OoO0OoOoOo0oO0oO("Index must be numeric");
    L5:
        if (r0.length() == 0) goto L14;
        int r2 = r0.length();
        int r3 = 0;
    L8:
        if (r3 >= r2) goto L13;
        if (Character.isDigit(r0.codePointAt(r3)) == false) goto L14;
        r3 = r3 + 1;
        goto L8
    L13:
        r12 = true;
        goto L14
    }

    public final String toString() {
        return this.oOo0Oo0oO0Oo0O0Oo0;
    }
}
