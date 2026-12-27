package com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0;

import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.spider.Proxy;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class oOoO0O0O0o0oOoOoO0 {
    public static final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O[] oOo0Oo0oO0Oo0O0Oo0;
    public static final double[] o0OoO0oO0oOoO0O0oO = {23.976d, 24.0d, 25.0d, 29.97d, 30.0d, 50.0d, 60.0d};
    public static final Pattern O0OoO0OoOoOo0oO0oO = Pattern.compile(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21972), new byte[]{20, -79, 20, -74, 20, -83, 20, -39, 20, -58, 20, -52, 20, -65, 20, -70, 20, -58, 20, -71, 20, -49, 20, -51, 20, -58}));

    static {
        int i = 2;
        oOo0Oo0oO0Oo0O0Oo0 = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O[]{new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(6, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19218, new byte[]{82, -58, -87, 78, -44, -115, 106, 112, 53, 26, 26, -95, 13, 123, 6, -107, -125, 98}), i), new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(5, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21463, new byte[]{-28, -35, -28, -36, -28, -37, -28, -62, -28, -44, -28, -44, -28, -36, -28, -36, -28, -36}), i)};
    }

    public static void O0O0o0OoOo0oO0oO0o(ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        if (arrayList2.isEmpty() || z) {
            return;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String string = (String) obj;
            if (string.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19976, new byte[]{71, 43})) || oO0o0O0O0o0o0oOo0o(string)) {
                if (string.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13184, new byte[]{48, 23}))) {
                    arrayList.add(o0o0o0OoOo0o0oO0oO(string, str));
                } else {
                    arrayList.add(string);
                }
            } else {
                try {
                    string = URI.create(str).resolve(string).toString();
                } catch (Exception unused) {
                }
                arrayList.add(string);
            }
        }
    }

    public static int O0OoO0OoOoOo0oO0oO(String str, String str2) {
        int iMin = Math.min(str.length(), str2.length());
        int i = 0;
        while (i < iMin && str.charAt(i) == str2.charAt(i)) {
            i++;
        }
        return i;
    }

    public static int O0o0oOoOo0oOoO0o0O(String str) {
        int i = 0;
        for (String str2 : str.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1066), new byte[]{-79, -31, -79, -49, -79, -126, -79, -31, -79, -45}))) {
            if (str2.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25777), new byte[]{-7, -119, -7, -18, -7, -16, -7, -3, -7, -25, -7, -31, -7, -22}))) {
                i++;
            }
        }
        return i;
    }

    public static double O0oOoOoO0O0O0O0o0O(ArrayList arrayList, int i, int i2) {
        double dO0o0oO0o0O0O0OoOo0 = 0.0d;
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = (i - i3) - 1;
            if (i4 >= 0 && i4 < arrayList.size()) {
                dO0o0oO0o0O0O0OoOo0 = o0o0oO0o0O0O0OoOo0((String) arrayList.get(i4)) + dO0o0oO0o0O0O0OoOo0;
            }
        }
        return dO0o0oO0o0O0O0OoOo0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList o0O0oO0O0oO0O0o0Oo(java.lang.String[] r8, java.lang.String r9, boolean r10) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r8.length
            r2 = 0
        L7:
            if (r2 >= r1) goto L75
            r3 = r8[r2]
            java.lang.String r4 = r3.trim()
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L16
            goto L72
        L16:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            r6 = 2
            if (r5 != 0) goto L52
            byte[] r5 = new byte[r6]
            r5 = {x0076: FILL_ARRAY_DATA , data: [16, -57} // fill-array
            int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()
            r7 = r7 ^ (-17705(0xffffffffffffbad7, float:NaN))
            java.lang.String r5 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, r5)
            boolean r5 = r4.startsWith(r5)
            if (r5 != 0) goto L52
            if (r10 != 0) goto L3a
            boolean r5 = oO0o0O0O0o0o0oOo0o(r4)
            if (r5 != 0) goto L52
        L3a:
            java.net.URI r3 = java.net.URI.create(r9)     // Catch: java.lang.Exception -> L47
            java.net.URI r3 = r3.resolve(r4)     // Catch: java.lang.Exception -> L47
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Exception -> L47
            goto L48
        L47:
        L48:
            if (r10 == 0) goto L4e
            java.lang.String r4 = oOoO0O0O0o0oOoOoO0(r4)
        L4e:
            r0.add(r4)
            goto L72
        L52:
            byte[] r5 = new byte[r6]
            r5 = {x007c: FILL_ARRAY_DATA , data: [77, 20} // fill-array
            int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()
            r6 = r6 ^ 32280(0x7e18, float:4.5234E-41)
            java.lang.String r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, r5)
            boolean r4 = r4.startsWith(r5)
            if (r4 == 0) goto L6f
            java.lang.String r3 = o0o0o0OoOo0o0oO0oO(r3, r9)
            r0.add(r3)
            goto L72
        L6f:
            r0.add(r3)
        L72:
            int r2 = r2 + 1
            goto L7
        L75:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOoO0O0O0o0oOoOoO0.o0O0oO0O0oO0O0o0Oo(java.lang.String[], java.lang.String, boolean):java.util.ArrayList");
    }

    public static void o0OoO0o0Oo0o0o0OoO(ArrayList arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((oO0o0O0O0o0o0oOo0o) arrayList.get(size)).O0o0oOoOo0oOoO0o0O == i) {
                arrayList.remove(size);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String o0OoO0oO0oOoO0O0oO(java.lang.String r17, java.lang.String[] r18) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOoO0O0O0o0oOoOoO0.o0OoO0oO0oOoO0O0oO(java.lang.String, java.lang.String[]):java.lang.String");
    }

    public static String o0o0o0OoOo0o0oO0oO(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        if (!str.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 318, new byte[]{100, -11, 100, -14, 100, -23, 100, -99, 100, -126}))) {
            return str;
        }
        Matcher matcher = O0OoO0OoOoOo0oO0oO.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (!oO0o0O0O0o0o0oOo0o(strGroup)) {
                try {
                    strGroup = URI.create(str2).resolve(strGroup).toString();
                } catch (Exception unused) {
                }
            }
            matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29261, new byte[]{-15, 96, -15, 103, -15, 124, -15, 8, -15, 23}) + strGroup + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26762), new byte[]{-121, -87})));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static boolean o0o0o0oOoO0oOo0OoO(double d, int i) {
        String str = String.format(Locale.ROOT, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2230), new byte[]{-123, 29, -123, 22, -123, 13, -123, 94}), Double.valueOf(d));
        for (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O : oOo0Oo0oO0Oo0O0Oo0) {
            if (o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO == i && str.startsWith((String) o0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0)) {
                return true;
            }
        }
        return false;
    }

    public static double o0o0oO0o0O0O0OoOo0(String str) {
        try {
            int iIndexOf = str.indexOf(58) + 1;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            return Double.parseDouble((iIndexOf2 >= 0 ? str.substring(iIndexOf, iIndexOf2) : str.substring(iIndexOf)).trim());
        } catch (Exception unused) {
            return Double.NaN;
        }
    }

    public static void oO0O0O0O0oOoO0O0Oo(ArrayList arrayList, int i, int i2) {
        int iMax = Math.max(i, 0);
        int iMin = Math.min(i2 + iMax, arrayList.size());
        if (iMin > iMax) {
            arrayList.subList(iMax, iMin).clear();
        }
    }

    public static boolean oO0o0O0O0o0o0oOo0o(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (lowerCase.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11572, new byte[]{92, -102, 92, -122, 92, -122, 92, -126, 92, -56, 92, -35, 92, -35}))) {
            return true;
        }
        return lowerCase.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14585, new byte[]{-55, 51, -55, 46, -55, 45, -55, 40, -55, 44, -55, 100, -55, 114, -55, 115}));
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0465 A[LOOP:7: B:188:0x0463->B:189:0x0465, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String oOo0Oo0oO0Oo0O0Oo0(java.lang.String r33, java.lang.String[] r34) {
        /*
            Method dump skipped, instructions count: 1395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0(java.lang.String, java.lang.String[]):java.lang.String");
    }

    public static String oOoO0O0O0o0oOoOoO0(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(Proxy.getProxyUrlDo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15927, new byte[]{83, -39, 83, -3, 83, -9, 83, -88, 83, -23, 83, -91})));
        sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-364), new byte[]{42, -100, 42, -50, 42, -54, 42, -43, 42, -125}));
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        String[] strArr = oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
        sb.append(Base64.encodeToString(bytes, 10));
        return sb.toString();
    }
}
