package com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoOoOo0O0OoOoOo0 {
    public final ArrayList O0OoO0OoOoOo0oO0oO = new ArrayList();
    public final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0OoO0oO0oOoO0O0oO;
    public final String oOo0Oo0oO0Oo0O0Oo0;
    public static final String[] O0o0oOoOo0oOoO0o0O = {",", ">", "+", "~", " "};
    public static final String[] O0oOoOoO0O0O0O0o0O = {"=", "!=", "^=", "$=", "*=", "~="};
    public static final Pattern o0o0o0oOoO0oOo0OoO = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
    public static final Pattern O0O0o0OoOo0oO0oO0o = Pattern.compile("([+-])?(\\d+)");

    public o0OoOoOo0O0OoOoOo0(String str) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(str);
        String strTrim = str.trim();
        this.oOo0Oo0oO0Oo0O0Oo0 = strTrim;
        this.o0OoO0oO0oOoO0O0oO = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(strTrim);
    }

    public static o0o0o0OoOo0o0oO0oO oOoO0O0O0o0oOoOoO0(String str) {
        try {
            return new o0OoOoOo0O0OoOoOo0(str).o0o0oO0o0O0O0OoOo0();
        } catch (IllegalArgumentException e) {
            throw new O0oOo0OoOo0o0o0o0o(e.getMessage());
        }
    }

    public final void O0O0o0OoOo0oO0oO0o(boolean z) {
        String str = z ? ":matchesOwn" : ":matches";
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.o0OoO0oO0oOoO0O0oO;
        o0o0oOoOo0oOoO0o0O.oOoO0O0O0o0oOoOoO0(str);
        String strO0O0o0OoOo0oO0oO0o = o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o('(', ')');
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(strO0O0o0OoOo0oO0oO0o, str.concat("(regex) query must not be empty"));
        this.O0OoO0OoOoOo0oO0oO.add(z ? new o0OoO0o0Oo0o0o0OoO(Pattern.compile(strO0O0o0OoOo0oO0oO0o), 1) : new o0OoO0o0Oo0o0o0OoO(Pattern.compile(strO0O0o0OoOo0oO0oO0o), 0));
    }

    public final void O0OoO0OoOoOo0oO0oO(boolean z) {
        String str = z ? ":containsOwn" : ":contains";
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.o0OoO0oO0oOoO0O0oO;
        o0o0oOoOo0oOoO0o0O.oOoO0O0O0o0oOoOoO0(str);
        String strOO0oO0oO0O0Oo0OoO0 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O.oO0oO0oO0O0Oo0OoO0(o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o('(', ')'));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(strOO0oO0oO0O0Oo0OoO0, str.concat("(text) query must not be empty"));
        this.O0OoO0OoOoOo0oO0oO.add(z ? new O0oOoOoO0O0O0O0o0O(strOO0oO0oO0O0Oo0OoO0, 4) : new O0oOoOoO0O0O0O0o0O(strOO0oO0oO0O0Oo0OoO0, 5));
    }

    public final void O0o0oOoOo0oOoO0o0O(boolean z) {
        String str = z ? ":containsWholeOwnText" : ":containsWholeText";
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.o0OoO0oO0oOoO0O0oO;
        o0o0oOoOo0oOoO0o0O.oOoO0O0O0o0oOoOoO0(str);
        String strOO0oO0oO0O0Oo0OoO0 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O.oO0oO0oO0O0Oo0OoO0(o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o('(', ')'));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(strOO0oO0oO0O0Oo0OoO0, str.concat("(text) query must not be empty"));
        boolean z2 = false;
        this.O0OoO0OoOoOo0oO0oO.add(z ? new O0oOoOoO0O0O0O0o0O(strOO0oO0oO0O0Oo0OoO0, 6, z2) : new O0oOoOoO0O0O0O0o0O(strOO0oO0oO0O0Oo0OoO0, 7, z2));
    }

    public final void O0oOoOoO0O0O0O0o0O(boolean z, boolean z2) throws NumberFormatException {
        int i;
        int i2;
        String strOO0OoOoO0o0Oo0Oo0o = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0OoOoO0o0Oo0Oo0o(this.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o());
        Matcher matcher = o0o0o0oOoO0oOo0OoO.matcher(strOO0OoOoO0o0Oo0Oo0o);
        Matcher matcher2 = O0O0o0OoOo0oO0oO0o.matcher(strOO0OoOoO0o0Oo0Oo0o);
        if ("odd".equals(strOO0OoOoO0o0Oo0Oo0o)) {
            i2 = 2;
            i = 1;
        } else {
            if ("even".equals(strOO0OoOoO0o0Oo0Oo0o)) {
                i2 = 2;
            } else if (matcher.matches()) {
                i2 = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                if (matcher.group(4) != null) {
                    i = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                }
            } else {
                if (!matcher2.matches()) {
                    throw new O0oOo0OoOo0o0o0o0o("Could not parse nth-index '%s': unexpected format", strOO0OoOoO0o0Oo0Oo0o);
                }
                i = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i2 = 0;
            }
            i = 0;
        }
        ArrayList arrayList = this.O0OoO0OoOoOo0oO0oO;
        if (z2) {
            if (z) {
                arrayList.add(new oO0O0O0O0oOoO0O0Oo(i2, i, 2));
                return;
            } else {
                arrayList.add(new oO0O0O0O0oOoO0O0Oo(i2, i, 3));
                return;
            }
        }
        if (z) {
            arrayList.add(new oO0O0O0O0oOoO0O0Oo(i2, i, 1));
        } else {
            arrayList.add(new oO0O0O0O0oOoO0O0Oo(i2, i, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o0OoO0oO0oOoO0O0oO(char r11) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0OoOoOo0O0OoOoOo0.o0OoO0oO0oOoO0O0oO(char):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0o0o0oOoO0oOo0OoO() throws NumberFormatException {
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.o0OoO0oO0oOoO0O0oO;
        boolean zO0o0o0O0O0OoO0oOo0 = o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0("#");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        ArrayList arrayList = this.O0OoO0OoOoOo0oO0oO;
        if (zO0o0o0O0O0OoO0oOo0) {
            String strOO0O0O0O0oOoO0O0Oo = o0o0oOoOo0oOoO0o0O.oO0O0O0O0oOoO0O0Oo();
            com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(strOO0O0O0O0oOoO0O0Oo);
            arrayList.add(new O0oOoOoO0O0O0O0o0O(strOO0O0O0O0oOoO0O0Oo, 8, z));
            return;
        }
        int i = 2;
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(".")) {
            String strOO0O0O0O0oOoO0O0Oo2 = o0o0oOoOo0oOoO0o0O.oO0O0O0O0oOoO0O0Oo();
            com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(strOO0O0O0O0oOoO0O0Oo2);
            arrayList.add(new O0oOoOoO0O0O0O0o0O(strOO0O0O0O0oOoO0O0Oo2.trim(), i, objArr7 == true ? 1 : 0));
            return;
        }
        int i2 = 1;
        if (o0o0oOoOo0oOoO0o0O.Oo0O0o0oO0o0oOoOo0() || o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O("*|")) {
            int i3 = o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO;
            while (!o0o0oOoOo0oOoO0o0O.oO0o0O0oOoOoO0OoOo() && (o0o0oOoOo0oOoO0o0O.Oo0O0o0oO0o0oOoOo0() || o0o0oOoOo0oOoO0o0O.Oo0Oo0o0O0Oo0O0O0o("*|", "|", "_", "-"))) {
                o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO++;
            }
            String strOO0OoOoO0o0Oo0Oo0o = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0OoOoO0o0Oo0Oo0o(((String) o0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0).substring(i3, o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO));
            com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(strOO0OoOoO0o0Oo0Oo0o);
            int i4 = 9;
            if (!strOO0OoOoO0o0Oo0Oo0o.startsWith("*|")) {
                if (strOO0OoOoO0o0Oo0Oo0o.contains("|")) {
                    strOO0OoOoO0o0Oo0Oo0o = strOO0OoOoO0o0Oo0Oo0o.replace("|", ":");
                }
                arrayList.add(new O0oOoOoO0O0O0O0o0O(strOO0OoOoO0o0Oo0Oo0o, i4, objArr == true ? 1 : 0));
                return;
            }
            List listAsList = Arrays.asList(new O0oOoOoO0O0O0O0o0O(strOO0OoOoO0o0Oo0Oo0o.substring(2), i4, objArr3 == true ? 1 : 0), new O0oOoOoO0O0O0O0o0O(strOO0OoOoO0o0Oo0Oo0o.replace("*|", ":"), 10, objArr2 == true ? 1 : 0));
            oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new oOo0Oo0oO0Oo0O0Oo0();
            int i5 = ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0;
            ArrayList arrayList2 = ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO;
            if (i5 > 1) {
                arrayList2.add(new o0OoO0oO0oOoO0O0oO(listAsList));
            } else {
                arrayList2.addAll(listAsList);
            }
            ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0 = arrayList2.size();
            arrayList.add(ooo0oo0oo0oo0o0oo0);
            return;
        }
        boolean zO0OoO0o0o0oOo0oO0O = o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O("[");
        int i6 = 4;
        int i7 = 3;
        String str = this.oOo0Oo0oO0Oo0O0Oo0;
        if (zO0OoO0o0o0oOo0oO0O) {
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O2 = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o('[', ']'));
            int i8 = o0o0oOoOo0oOoO0o0O2.O0OoO0OoOoOo0oO0oO;
            while (!o0o0oOoOo0oOoO0o0O2.oO0o0O0oOoOoO0OoOo() && !o0o0oOoOo0oOoO0o0O2.Oo0Oo0o0O0Oo0O0O0o(O0oOoOoO0O0O0O0o0O)) {
                o0o0oOoOo0oOoO0o0O2.O0OoO0OoOoOo0oO0oO++;
            }
            String strSubstring = ((String) o0o0oOoOo0oOoO0o0O2.oOo0Oo0oO0Oo0O0Oo0).substring(i8, o0o0oOoOo0oOoO0o0O2.O0OoO0OoOoOo0oO0oO);
            com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(strSubstring);
            o0o0oOoOo0oOoO0o0O2.o0OoO0o0Oo0o0o0OoO();
            if (o0o0oOoOo0oOoO0o0O2.oO0o0O0oOoOoO0OoOo()) {
                if (strSubstring.startsWith("^")) {
                    arrayList.add(new O0oOoOoO0O0O0O0o0O(strSubstring.substring(1), 1));
                    return;
                } else {
                    arrayList.add(new O0oOoOoO0O0O0O0o0O(strSubstring, objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0));
                    return;
                }
            }
            if (o0o0oOoOo0oOoO0o0O2.o0o0o0O0O0OoO0oOo0("=")) {
                arrayList.add(new o0o0o0oOoO0oOo0OoO(strSubstring, o0o0oOoOo0oOoO0o0O2.o0oO0oO0O0oO0O0O0o(), true, 0));
                return;
            }
            if (o0o0oOoOo0oOoO0o0O2.o0o0o0O0O0OoO0oOo0("!=")) {
                arrayList.add(new o0o0o0oOoO0oOo0OoO(strSubstring, o0o0oOoOo0oOoO0o0O2.o0oO0oO0O0oO0O0O0o(), true, 3));
                return;
            }
            if (o0o0oOoOo0oOoO0o0O2.o0o0o0O0O0OoO0oOo0("^=")) {
                arrayList.add(new o0o0o0oOoO0oOo0OoO(strSubstring, o0o0oOoOo0oOoO0o0O2.o0oO0oO0O0oO0O0O0o(), false, 4));
                return;
            }
            if (o0o0oOoOo0oOoO0o0O2.o0o0o0O0O0OoO0oOo0("$=")) {
                arrayList.add(new o0o0o0oOoO0oOo0OoO(strSubstring, o0o0oOoOo0oOoO0o0O2.o0oO0oO0O0oO0O0O0o(), false, 2));
                return;
            }
            if (o0o0oOoOo0oOoO0o0O2.o0o0o0O0O0OoO0oOo0("*=")) {
                arrayList.add(new o0o0o0oOoO0oOo0OoO(strSubstring, o0o0oOoOo0oOoO0o0O2.o0oO0oO0O0oO0O0O0o(), true, 1));
                return;
            }
            if (!o0o0oOoOo0oOoO0o0O2.o0o0o0O0O0OoO0oOo0("~=")) {
                throw new O0oOo0OoOo0o0o0o0o("Could not parse attribute query '%s': unexpected token at '%s'", str, o0o0oOoOo0oOoO0o0O2.o0oO0oO0O0oO0O0O0o());
            }
            Pattern patternCompile = Pattern.compile(o0o0oOoOo0oOoO0o0O2.o0oO0oO0O0oO0O0O0o());
            O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = new O0O0o0OoOo0oO0oO0o();
            o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0OoOoO0o0Oo0Oo0o(strSubstring);
            o0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0 = patternCompile;
            arrayList.add(o0O0o0OoOo0oO0oO0o);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0("*")) {
            arrayList.add(new O0o0oOoOo0oOoO0o0O(objArr4 == true ? 1 : 0));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":lt(")) {
            arrayList.add(new oO0o0O0O0o0o0oOo0o(oOo0Oo0oO0Oo0O0Oo0(), 2));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":gt(")) {
            arrayList.add(new oO0o0O0O0o0o0oOo0o(oOo0Oo0oO0Oo0O0Oo0(), 1));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":eq(")) {
            arrayList.add(new oO0o0O0O0o0o0oOo0o(oOo0Oo0oO0Oo0O0Oo0(), 0));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":has(")) {
            o0o0oOoOo0oOoO0o0O.oOoO0O0O0o0oOoOoO0(":has");
            String strO0O0o0OoOo0oO0oO0o = o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o('(', ')');
            com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(strO0O0o0OoOo0oO0oO0o, ":has(selector) sub-select must not be empty");
            arrayList.add(new OoO0oOoO0O0Oo0oO0o(oOoO0O0O0o0oOoOoO0(strO0O0o0OoOo0oO0oO0o)));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":contains(")) {
            O0OoO0OoOoOo0oO0oO(false);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":containsOwn(")) {
            O0OoO0OoOoOo0oO0oO(true);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":containsWholeText(")) {
            O0o0oOoOo0oOoO0o0O(false);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":containsWholeOwnText(")) {
            O0o0oOoOo0oOoO0o0O(true);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":containsData(")) {
            o0o0oOoOo0oOoO0o0O.oOoO0O0O0o0oOoOoO0(":containsData");
            String strOO0oO0oO0O0Oo0OoO0 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O.oO0oO0oO0O0Oo0OoO0(o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o('(', ')'));
            com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(strOO0oO0oO0O0Oo0OoO0, ":containsData(text) query must not be empty");
            arrayList.add(new O0oOoOoO0O0O0O0o0O(strOO0oO0oO0O0Oo0OoO0, 3));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":matches(")) {
            O0O0o0OoOo0oO0oO0o(false);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":matchesOwn(")) {
            O0O0o0OoOo0oO0oO0o(true);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":matchesWholeText(")) {
            oO0o0O0O0o0o0oOo0o(false);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":matchesWholeOwnText(")) {
            oO0o0O0O0o0o0oOo0o(true);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.O0OoO0o0o0oOo0oO0O(":not(")) {
            o0o0oOoOo0oOoO0o0O.oOoO0O0O0o0oOoOoO0(":not");
            String strO0O0o0OoOo0oO0oO0o2 = o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o('(', ')');
            com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(strO0O0o0OoOo0oO0oO0o2, ":not(selector) subselect must not be empty");
            o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0ooOOoO0O0O0o0oOoOoO0 = oOoO0O0O0o0oOoOoO0(strO0O0o0OoOo0oO0oO0o2);
            oO0o0o0O0O0oOoOo0o oo0o0o0o0o0ooooo0o = new oO0o0o0O0O0oOoOo0o(i);
            oo0o0o0o0o0ooooo0o.o0OoO0oO0oOoO0O0oO = o0o0o0oooo0o0oo0ooOOoO0O0O0o0oOoOoO0;
            arrayList.add(oo0o0o0o0o0ooooo0o);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":nth-child(")) {
            O0oOoOoO0O0O0O0o0O(false, false);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":nth-last-child(")) {
            O0oOoOoO0O0O0O0o0O(true, false);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":nth-of-type(")) {
            O0oOoOoO0O0O0O0o0O(false, true);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":nth-last-of-type(")) {
            O0oOoOoO0O0O0O0o0O(true, true);
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":first-child")) {
            arrayList.add(new O0o0oOoOo0oOoO0o0O(i));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":last-child")) {
            arrayList.add(new O0o0oOoOo0oOoO0o0O(i7));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":first-of-type")) {
            arrayList.add(new o0o0oO0o0O0O0OoOo0(0, 1, 3));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":last-of-type")) {
            arrayList.add(new oOoO0O0O0o0oOoOoO0(0, 1, 2));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":only-child")) {
            arrayList.add(new O0o0oOoOo0oOoO0o0O(i6));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":only-of-type")) {
            arrayList.add(new O0o0oOoOo0oOoO0o0O(5));
            return;
        }
        if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":empty")) {
            arrayList.add(new O0o0oOoOo0oOoO0o0O(i2));
        } else if (o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":root")) {
            arrayList.add(new O0o0oOoOo0oOoO0o0O(6));
        } else {
            if (!o0o0oOoOo0oOoO0o0O.o0o0o0O0O0OoO0oOo0(":matchText")) {
                throw new O0oOo0OoOo0o0o0o0o("Could not parse query '%s': unexpected token at '%s'", str, o0o0oOoOo0oOoO0o0O.o0oO0oO0O0oO0O0O0o());
            }
            arrayList.add(new O0o0oOoOo0oOoO0o0O(7));
        }
    }

    public final o0o0o0OoOo0o0oO0oO o0o0oO0o0O0O0OoOo0() throws NumberFormatException {
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.o0OoO0oO0oOoO0O0oO;
        o0o0oOoOo0oOoO0o0O.o0OoO0o0Oo0o0o0OoO();
        String[] strArr = O0o0oOoOo0oOoO0o0O;
        boolean zOo0Oo0o0O0Oo0O0O0o = o0o0oOoOo0oOoO0o0O.Oo0Oo0o0O0Oo0O0O0o(strArr);
        ArrayList arrayList = this.O0OoO0OoOoOo0oO0oO;
        if (zOo0Oo0o0O0Oo0O0O0o) {
            arrayList.add(new O0o0oOoOo0oOoO0o0O(8));
            o0OoO0oO0oOoO0O0oO(o0o0oOoOo0oOoO0o0O.o0o0oO0o0O0O0OoOo0());
        } else {
            o0o0o0oOoO0oOo0OoO();
        }
        while (!o0o0oOoOo0oOoO0o0O.oO0o0O0oOoOoO0OoOo()) {
            boolean zO0OoO0o0Oo0o0o0OoO = o0o0oOoOo0oOoO0o0O.o0OoO0o0Oo0o0o0OoO();
            if (o0o0oOoOo0oOoO0o0O.Oo0Oo0o0O0Oo0O0O0o(strArr)) {
                o0OoO0oO0oOoO0O0oO(o0o0oOoOo0oOoO0o0O.o0o0oO0o0O0O0OoOo0());
            } else if (zO0OoO0o0Oo0o0o0OoO) {
                o0OoO0oO0oOoO0O0oO(' ');
            } else {
                o0o0o0oOoO0oOo0OoO();
            }
        }
        return arrayList.size() == 1 ? (o0o0o0OoOo0o0oO0oO) arrayList.get(0) : new o0OoO0oO0oOoO0O0oO(arrayList);
    }

    public final void oO0o0O0O0o0o0oOo0o(boolean z) {
        String str = z ? ":matchesWholeOwnText" : ":matchesWholeText";
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.o0OoO0oO0oOoO0O0oO;
        o0o0oOoOo0oOoO0o0O.oOoO0O0O0o0oOoOoO0(str);
        String strO0O0o0OoOo0oO0oO0o = o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o('(', ')');
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oOo0oO0oO0Oo(strO0O0o0OoOo0oO0oO0o, str.concat("(regex) query must not be empty"));
        this.O0OoO0OoOoOo0oO0oO.add(z ? new o0OoO0o0Oo0o0o0OoO(Pattern.compile(strO0O0o0OoOo0oO0oO0o), 2) : new o0OoO0o0Oo0o0o0OoO(Pattern.compile(strO0O0o0OoOo0oO0oO0o), 3));
    }

    public final int oOo0Oo0oO0Oo0O0Oo0() {
        String strTrim = this.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o().trim();
        String[] strArr = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO;
        boolean z = false;
        if (strTrim != null && strTrim.length() != 0) {
            int length = strTrim.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                }
                if (!Character.isDigit(strTrim.codePointAt(i))) {
                    break;
                }
                i++;
            }
        }
        if (z) {
            return Integer.parseInt(strTrim);
        }
        throw new com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.O0OoO0OoOoOo0oO0oO("Index must be numeric");
    }

    public final String toString() {
        return this.oOo0Oo0oO0Oo0O0Oo0;
    }
}
