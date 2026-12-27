package com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Stack;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class oOo0Oo0oO0Oo0O0Oo0 {
    public static final String[] o0OoO0oO0oOoO0O0oO = {"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};
    public static final Pattern oOo0Oo0oO0Oo0O0Oo0 = Pattern.compile("^/((\\.{1,2}/)+)");
    public static final Pattern O0OoO0OoOoOo0oO0oO = Pattern.compile("^[a-zA-Z][a-zA-Z0-9+-.]*:");
    public static final Pattern O0o0oOoOo0oOoO0o0O = Pattern.compile("[\\x00-\\x1f]*");
    public static final o0OoO0oO0oOoO0O0oO O0oOoOoO0O0O0O0o0O = new o0OoO0oO0oOoO0O0oO();

    public static String O0O0o0OoOo0oO0oO0o(StringBuilder sb) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(sb);
        String string = sb.toString();
        if (sb.length() > 8192) {
            sb = new StringBuilder(8192);
        } else {
            sb.delete(0, sb.length());
        }
        Stack stack = (Stack) O0oOoOoO0O0O0O0o0O.get();
        stack.push(sb);
        while (stack.size() > 8) {
            stack.pop();
        }
        return string;
    }

    public static boolean O0OoO0OoOoOo0oO0oO(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    public static boolean O0o0oOoOo0oOoO0o0O(String str) {
        if (str != null && str.length() != 0) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (!O0oOoOoO0O0O0O0o0O(str.codePointAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean O0oOoOoO0O0O0O0o0O(int i) {
        return i == 32 || i == 9 || i == 10 || i == 12 || i == 13;
    }

    public static void o0OoO0oO0oOoO0O0oO(StringBuilder sb, String str, boolean z) {
        int length = str.length();
        int iCharCount = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt == 32 || iCodePointAt == 9 || iCodePointAt == 10 || iCodePointAt == 12 || iCodePointAt == 13 || iCodePointAt == 160) {
                if ((!z || z2) && !z3) {
                    sb.append(' ');
                    z3 = true;
                }
            } else if (iCodePointAt != 8203 && iCodePointAt != 173) {
                sb.appendCodePoint(iCodePointAt);
                z2 = true;
                z3 = false;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    public static String o0o0o0oOoO0oOo0OoO(String str, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return "";
        }
        String string = it.next().toString();
        if (!it.hasNext()) {
            return string;
        }
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0();
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(sbOOo0Oo0oO0Oo0O0Oo0);
        sbOOo0Oo0oO0Oo0O0Oo0.append((Object) string);
        while (it.hasNext()) {
            Object next = it.next();
            sbOOo0Oo0oO0Oo0O0Oo0.append(str);
            sbOOo0Oo0oO0Oo0O0Oo0.append(next);
        }
        return O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0);
    }

    public static URL oO0o0O0O0o0o0oOo0o(URL url, String str) {
        String strReplaceAll = O0o0oOoOo0oOoO0o0O.matcher(str).replaceAll("");
        if (strReplaceAll.startsWith("?")) {
            strReplaceAll = url.getPath() + strReplaceAll;
        }
        URL url2 = new URL(url, strReplaceAll);
        String strReplaceFirst = oOo0Oo0oO0Oo0O0Oo0.matcher(url2.getFile()).replaceFirst("/");
        if (url2.getRef() != null) {
            strReplaceFirst = strReplaceFirst + "#" + url2.getRef();
        }
        return new URL(url2.getProtocol(), url2.getHost(), url2.getPort(), strReplaceFirst);
    }

    public static StringBuilder oOo0Oo0oO0Oo0O0Oo0() {
        Stack stack = (Stack) O0oOoOoO0O0O0O0o0O.get();
        return stack.empty() ? new StringBuilder(8192) : (StringBuilder) stack.pop();
    }
}
