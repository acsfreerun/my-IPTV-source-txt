package com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0;

import android.os.Environment;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoOo0OoO0O0Oo0o;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0o0oOoO0oOo0OoO {
    public static final o0o0o0oOoO0oOo0OoO o0OoO0oO0oOoO0O0oO = new o0o0o0oOoO0oOo0OoO();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean O0O0o0OoOo0oO0oO0o() {
        /*
            r0 = 1
            android.app.Activity r1 = com.github.catvod.spider.AwInit.getActivity()     // Catch: java.lang.Throwable -> L41
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L41
            r3 = 30
            r4 = 18
            r5 = 0
            if (r2 < r3) goto L43
            if (r1 == 0) goto L43
            int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()     // Catch: java.lang.Throwable -> L41
            r6 = 84
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L41
            r6 = {x007a: FILL_ARRAY_DATA , data: [-5, 92, -5, 83, -5, 89, -5, 79, -5, 82, -5, 84, -5, 89, -5, 19, -5, 77, -5, 88, -5, 79, -5, 80, -5, 84, -5, 78, -5, 78, -5, 84, -5, 82, -5, 83, -5, 19, -5, 112, -5, 124, -5, 115, -5, 124, -5, 122, -5, 120, -5, 98, -5, 120, -5, 101, -5, 105, -5, 120, -5, 111, -5, 115, -5, 124, -5, 113, -5, 98, -5, 110, -5, 105, -5, 114, -5, 111, -5, 124, -5, 122, -5, 120} // fill-array     // Catch: java.lang.Throwable -> L41
            r3 = r3 ^ (-17966(0xffffffffffffb9d2, float:NaN))
            java.lang.String r3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, r6)     // Catch: java.lang.Throwable -> L41
            boolean r3 = com.github.catvod.spider.AwInit.hasPermissionInManifest(r1, r3)     // Catch: java.lang.Throwable -> L41
            if (r3 == 0) goto L43
            boolean r1 = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO()     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L2e
            goto L62
        L2e:
            int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()     // Catch: java.lang.Throwable -> L41
            byte[] r2 = new byte[r4]     // Catch: java.lang.Throwable -> L41
            r2 = {x00a8: FILL_ARRAY_DATA , data: [-98, -44, 118, -86, 114, 98, 99, -50, 74, 114, -98, -103, -128, -53, 114, 103, -125, 123} // fill-array     // Catch: java.lang.Throwable -> L41
            r1 = r1 ^ (-758(0xfffffffffffffd0a, float:NaN))
            java.lang.String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, r2)     // Catch: java.lang.Throwable -> L41
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(r1)     // Catch: java.lang.Throwable -> L41
            return r5
        L41:
            r1 = move-exception
            goto L76
        L43:
            r3 = 23
            if (r2 >= r3) goto L48
            goto L62
        L48:
            if (r1 != 0) goto L4b
            goto L62
        L4b:
            r2 = 82
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L41
            r2 = {x00b6: FILL_ARRAY_DATA , data: [113, -61, -72, -65, -36, 12, 110, 70, 55, 117, -101, -28, -51, -94, -26, -51, 115, 1, 57, -35, 28, -82, 14, 3, -121, 94, -61, -24, 97, -66, -80, -113, 88, 28, 44, 87, -106, 50, 75, 89, 37, -43, 18, -118, -119, 53, 68, -11, -94, 7, -47, 105, -24, -50, -12, 31, 122, 96, -67, 64, 94, -57, 47, 5, -105, -18, -53, -114, -27, -69, 114, -96, 57, 53, 28, -17, 14, 31, 7, 104, 3, -46} // fill-array     // Catch: java.lang.Throwable -> L41
            int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()     // Catch: java.lang.Throwable -> L41
            r3 = r3 ^ (-32214(0xffffffffffff822a, float:NaN))
            java.lang.String r2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, r2)     // Catch: java.lang.Throwable -> L41
            int r1 = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(r1, r2)     // Catch: java.lang.Throwable -> L41
            if (r1 != 0) goto L63
        L62:
            return r0
        L63:
            byte[] r1 = new byte[r4]     // Catch: java.lang.Throwable -> L41
            r1 = {x00e4: FILL_ARRAY_DATA , data: [-98, 25, 118, 102, 114, -83, 99, 0, 74, -69, -98, 81, -128, 0, 114, -83, -125, -66} // fill-array     // Catch: java.lang.Throwable -> L41
            int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()     // Catch: java.lang.Throwable -> L41
            r2 = r2 ^ 25271(0x62b7, float:3.5412E-41)
            java.lang.String r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, r1)     // Catch: java.lang.Throwable -> L41
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(r1)     // Catch: java.lang.Throwable -> L41
            return r5
        L76:
            com.github.catvod.crawler.SpiderDebug.log(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0o0o0oOoO0oOo0OoO.O0O0o0OoOo0oO0oO0o():boolean");
    }

    public static void O0OoO0OoOoOo0oO0oO(File file) throws IOException {
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0;
        File fileO0o0o0OoOo0o0oO0oO = oOoO0O0O0o0oOoOoO0.o0o0o0OoOo0o0oO0oO();
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (file.exists() && !file.delete()) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11433), new byte[]{-10, 109, 68, 66, 12, -12, -19, -114, 20, -71, -12, 19, 91, -76}));
            return;
        }
        if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0Oo0o0oO0o0Oo0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19924), new byte[]{111, -29, -73, -83, -37, -105, 109, -122, -74, -106, -37, 14, -19, -37, -10, -128, -5, 7, 125, -34, -66, -88, 95, 25, 47, -39, 23, -87, 11, -108, 5, -87, 2, -98, -127, 19, 64, -33, -96, 61, -48, 67, 104, 114, 52, 111}), true)) {
            oO0o0o0O0O0oOoOo0o oo0o0o0o0o0ooooo0o = oO0o0o0O0O0oOoOo0o.o0OoO0oO0oOoO0O0oO;
            synchronized (oo0o0o0o0o0ooooo0o) {
                oo0o0o0o0o0ooooo0o.o0OoO0oO0oOoO0O0oO(AwInit.context().getDatabasePath(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13374), new byte[]{-77, -14, -77, -15})));
            }
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(new O0o0oOoOo0oOoO0o0O(new FileOutputStream(file)));
        try {
            if (!fileO0o0o0OoOo0o0oO0oO.exists()) {
                fileO0o0o0OoOo0o0oO0oO.mkdirs();
            }
            o0OoOoOo0O0OoOoOo0(fileO0o0o0OoOo0o0oO0oO, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19937, new byte[]{-116, -56, -116, -57, -116, -36, -116, -33, -116, -126}), zipOutputStream);
            zipOutputStream.close();
        } catch (Throwable th) {
            try {
                zipOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void O0o0oOoOo0oOoO0o0O(String str, HashMap map) throws IOException {
        HashMap map2 = new HashMap(map);
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7194, new byte[]{113, 96, 56, -9, 28, 57, 14, 80, 7, 122}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-782), new byte[]{-106, -128}));
        MediaType mediaType = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.o0OoO0oO0oOoO0O0oO;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21773, new byte[]{66, -110, 33, 22, 16, -63, -120, 40, 68, 1, -94, 111, 81, 102, 40, -23, 20, 121, 10, 1, 5, 115, 2, -32, -127, 37, -64, -48, -32, 34, -16, 77, 120, 96, -68, 55, -34, 112, 111, 118, 55, -25, -101, -19, 77, -40})), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7019), new byte[0]));
        int i = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.o0OoO0oO0oOoO0O0oO(str, map2).method(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22931, new byte[]{102, -20, 102, -18, 102, -13, 102, -20, 102, -6, 102, -11, 102, -14, 102, -8}), requestBodyCreate).build()).o0OoO0oO0oOoO0O0oO;
        if (oO0o0O0O0o0o0oOo0o(i) || i == 207) {
            return;
        }
        int i2 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.o0OoO0oO0oOoO0O0oO(str, map).method(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10881), new byte[]{-41, 75, -41, 76, -41, 71, -41, 74, -41, 78}), (RequestBody) null).build()).o0OoO0oO0oOoO0O0oO;
        if (oO0o0O0O0o0o0oOo0o(i2)) {
            return;
        }
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0Oo0o0O0o0o0o0O0o(new byte[]{-74, 79, -70, -82, -28, 3, -28, 49, -28, 54, -28, 16, -28, 49, -28, 34, -110, -70, -69, 1, -67, 101, 105, 113, -28, 110, -28, 116}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18778, new StringBuilder(), i2));
    }

    public static File O0oOoOoO0O0O0O0o0O() {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory());
        sb.append(File.separator);
        File file = new File(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{9, 22, 9, 20}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4352), sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28342), new byte[]{-104, 96, -52, 111, 102, 119, 51, 117, 25, -33, 12, -93, 6, 15, -125, 94, -63, -2, -32, -91, 112, 1, 56, 29, 28, 123, 14, 109, 7, 101, -125, -24}));
    }

    public static String o0O0oO0O0oO0O0o0Oo(String str, String str2) {
        String strTrim;
        if (str == null) {
            strTrim = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20145), new byte[0]);
        } else {
            strTrim = str.trim();
        }
        while (strTrim.endsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15491), new byte[]{6, 103}))) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        while (str2.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17723), new byte[]{-52, 76}))) {
            str2 = str2.substring(1);
        }
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{40, -29}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18884), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strTrim), str2);
    }

    public static void o0OoO0o0Oo0o0o0OoO(O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O, File file) throws IOException {
        if (!file.exists()) {
            file.mkdirs();
        }
        String str = file.getCanonicalPath() + File.separator;
        ZipInputStream zipInputStream = new ZipInputStream(o0oOoOoO0O0O0O0o0O);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return;
                }
                String name = nextEntry.getName();
                if (name != null) {
                    if (name.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29055, new byte[]{-116, 47, -116, 32, -116, 59, -116, 56, -116, 101}))) {
                        String strSubstring = name.substring(5);
                        if (!strSubstring.isEmpty()) {
                            File file2 = new File(file, strSubstring);
                            if (!file2.getCanonicalPath().startsWith(str)) {
                                throw new IOException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23684), new byte[]{48, -73, -53, 61, -2, -20, -23, 23, 42, 2, -8, 104, -89, -43, -89, -50}) + strSubstring);
                            }
                            if (nextEntry.isDirectory()) {
                                file2.mkdirs();
                            } else {
                                File parentFile = file2.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                while (true) {
                                    try {
                                        int i = zipInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        } else {
                                            fileOutputStream.write(bArr, 0, i);
                                        }
                                    } finally {
                                    }
                                }
                                fileOutputStream.close();
                            }
                            zipInputStream.closeEntry();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            try {
                zipInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void o0OoO0oO0oOoO0O0oO(File file) {
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            Iterator it = (fileArrListFiles == null ? Collections.EMPTY_LIST : Arrays.asList(fileArrListFiles)).iterator();
            while (it.hasNext()) {
                o0OoO0oO0oOoO0O0oO((File) it.next());
            }
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles2 = file.listFiles();
            if ((fileArrListFiles2 == null ? Collections.EMPTY_LIST : Arrays.asList(fileArrListFiles2)).isEmpty()) {
                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(file);
                return;
            }
        }
        if (file.isFile()) {
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(file);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void o0OoOoOo0O0OoOoOo0(java.io.File r10, java.lang.String r11, java.util.zip.ZipOutputStream r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0o0o0oOoO0oOo0OoO.o0OoOoOo0O0OoOoOo0(java.io.File, java.lang.String, java.util.zip.ZipOutputStream):void");
    }

    public static HashMap o0o0o0OoOo0o0oO0oO(String str, String str2) {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3702, new byte[]{-31, -8, -31, -51, -31, -49, -31, -46, -31, -46, -31, -50, -31, -42, -31, -60, -31, -48, -31, -60, -31, -38, -31, -35, -31, -37}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26583, new byte[]{-54, -119, -54, -85, -54, -70, -54, -95, -54, -84, -54, -18}).concat(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{-22, 88}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7047), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str), str2).getBytes(StandardCharsets.UTF_8))));
        return map;
    }

    public static File o0o0o0oOoO0oOo0OoO() {
        return new File(AwInit.context().getFilesDir(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13005, new byte[]{-79, 0, 88, -33, -84, 47, -42, 89, -21, 73, -11, -24, 122, -86, 61, 12, -98, -41, 79, 49, -89, -53, -45, -8, -23, -119, -12, -108, -6, 25, 125, 86}));
    }

    public static void o0o0oO0o0O0O0OoOo0(File file, boolean z) {
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22846), new byte[]{-60, 112, -60, 123, -60, 118, -60, 112, -60, 120, -60, 51, -60, 113, -60, 114, -60, 112, -60, 120, -60, 102, -60, 99, -60, 51, -60, 117, -60, 122, -60, 127, -60, 118});
        StringBuilder sb = new StringBuilder();
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{2, -70, 1, 50, -128, -39, 64, 63, 32, 69, -112, 98, 72, 123, 36, 87, 18, 103, 9, 114, -124, -12, 66, 47, 33, 82, -112, -11, 72, 21, -92, 4}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31067, sb, strOO0o0o0O0O0oOoOo0o);
        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7131), new byte[]{-51, -8, -26, -63, 115, 18, -71, -63, 92, -88, 46, 11, -105, 68, -53, -90}));
        sb.append(file.length());
        SpiderDebug.log(sb.toString());
        if (!file.isFile() || file.length() <= 0) {
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9999, new byte[]{30, -65, 94, -76, -52, 85, -106, 53, -87, 100, 22, 75, 119, 16}));
            return;
        }
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0;
        File fileO0o0o0OoOo0o0oO0oO = oOoO0O0O0o0oOoOoO0.o0o0o0OoOo0o0oO0oO();
        try {
            SpiderDebug.log(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8464, new byte[]{-27, -57, 114, -116, 57, 6, -100, -48, 78, 50, 39, 89, -109, -26, -55, -103, 100, -128, -78, 1, -39, 77, -20, -13, 118, 60, 59, 66, -99, -50, -50, -23}) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30294), new byte[]{33, 9, 33, 7, 33, 7, 33, 26, 33, 11, 33, 79, 33, 31, 33, 8, 33, 16, 33, 21, 33, 9, 33, 2, 33, 3, 33, 20}) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22822, new byte[]{111, -33, 55, -116, 27, -117, 13, -98, 6, -115, 3, 11}));
            oOo0Oo0oO0Oo0O0Oo0();
            strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18467, new byte[]{23, 64, 23, 95, 23, 74, 23, 65, 23, 15, 23, 77, 23, 78, 23, 76, 23, 68, 23, 90, 23, 95});
            O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O(new FileInputStream(file));
            try {
                com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23822, new byte[]{-59, -116, 98, -101, -79, 30, -40, -36, 108, 44, 54, 15, 27, 120, 13, -25, 6, -95, 3, 66, -127, -43, 64, -71, -96, 24, -48, 87});
                o0OoO0oO0oOoO0O0oO(fileO0o0o0OoOo0o0oO0oO);
                strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2421, new byte[]{-6, -98, -6, -125, -6, -113, -6, -119, -6, -102, -6, -104, -6, -113, -6, -37, -6, -103, -6, -102, -6, -104, -6, -112, -6, -114, -6, -117});
                SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15613), new byte[]{35, 66, 35, 91, 35, 120, 35, 122, 35, 114, 35, 108, 35, 105, 35, 75, 35, 124, 35, 106, 35, 109, 35, 118, 35, 107, 35, 124, 35, 68, 35, 57}) + strOO0o0o0O0O0oOoOo0o + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32355, new byte[]{-69, 108, -69, 62, -69, 58, -69, 46, -69, 58, -69, 61}));
                o0OoO0o0Oo0o0o0OoO(o0oOoOoO0O0O0O0o0O, fileO0o0o0OoOo0o0oO0oO);
                o0oOoOoO0O0O0O0o0O.close();
                strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24799, new byte[]{-57, -16, -57, -25, -57, -15, -57, -10, -57, -19, -57, -16, -57, -25, -57, -94, -57, -22, -57, -21, -57, -15, -57, -10, -57, -19, -57, -16, -57, -5});
                if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0Oo0o0oO0o0Oo0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23820, new byte[]{92, 88, 92, 79, 92, 89, 92, 94, 92, 69, 92, 88, 92, 79, 92, 117, 92, 66, 92, 67, 92, 89, 92, 94, 92, 69, 92, 88, 92, 83, 92, 117, 92, 79, 92, 68, 92, 75, 92, 72, 92, 70, 92, 79, 92, 78}), true)) {
                    oO0o0o0O0O0oOoOo0o oo0o0o0o0o0ooooo0o = oO0o0o0O0O0oOoOo0o.o0OoO0oO0oOoO0O0oO;
                    synchronized (oo0o0o0o0o0ooooo0o) {
                        oo0o0o0o0o0ooooo0o.o0OoOoOo0O0OoOoOo0(AwInit.context().getDatabasePath(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13374), new byte[]{-77, -14, -77, -15})));
                    }
                }
                if (z && file.exists() && !file.delete()) {
                    SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14246, new byte[]{42, 58, -18, 127, 54, 18, 55, 57, 33, 25, 54, -30, 33, 45, -11, 56, 120, 40, 120, 51}) + file.getAbsolutePath());
                }
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18532), new byte[]{19, 66, 42, 44, 17, 50, 33, -68, -116, 40, -8, -46, 36, 14, -29, 39, 34, -46, 39, 39, -30, -25, 22, -101, -4, -9, 34, 72, -116, 34, 61, 38, 10, -30, 39, 63, -29, 50, 34, -55}));
                AwInit.run(new O0OoO0OoOoOo0oO0oO(0), 3000);
            } finally {
            }
        } catch (Throwable th) {
            SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22822), new byte[]{-18, 31, -18, 7, -18, 39, -18, 36, -18, 43, -18, 52, -18, 50, -18, 17, -18, 41, -18, 62, -18, 58, -18, 32, -18, 58, -18, 44, -18, 23, -18, 107}) + strOO0o0o0O0O0oOoOo0o + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25735), new byte[]{46, 50, 23, 111, 11, -27, -123, -85, 66, -115, 33, 21, -112, -36, 72, 102, 36, 14}) + th.getClass().getName());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2557, new byte[]{-112, 95, -87, 49, -87, 14, 125, 27, -16, 3, -16, 24}));
            sb2.append(th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage());
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(sb2.toString());
            SpiderDebug.log(th);
        }
    }

    public static boolean oO0o0O0O0o0o0oOo0o(int i) {
        return i >= 200 && i < 300;
    }

    public static void oOo0Oo0oO0Oo0O0Oo0() {
        try {
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-12180), new byte[]{-12, 119, -12, 106, -12, 105, -12, 108, -12, 33, -12, 53, -12, 54, -12, 41, -12, 37, -12, 33, -12, 59, -12, 36, -12, 61, -12, 34, -12, 63, -12, 33, -12, 53}) + oOoO0O0O0o0oOoOoO0.oOoO0O0O0o0oOoOoO0() + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26438), new byte[]{-20, -33, -10, 11, 123, 72, -67, -15, 94, -65}), null, null);
        } catch (Throwable th) {
            SpiderDebug.log(th);
        }
        try {
            oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o();
        } catch (Throwable th2) {
            SpiderDebug.log(th2);
        }
        try {
            SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17560, new byte[]{109, -42, 109, -49, 109, -20, 109, -18, 109, -26, 109, -8, 109, -3, 109, -33, 109, -24, 109, -2, 109, -7, 109, -30, 109, -1, 109, -24, 109, -48, 109, -83, 109, -2, 109, -7, 109, -30, 109, -3, 109, -3, 109, -28, 109, -29, 109, -22, 109, -83, 109, -64, 109, -12, 109, -35, 109, -1, 109, -30, 109, -11, 109, -12}));
            Oo0OoOo0OoO0O0Oo0o.o0o0oO0o0O0O0OoOo0.Oo0OoO0O0o0OoO0O0o();
        } catch (Throwable th3) {
            SpiderDebug.log(th3);
        }
        try {
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0Oo0o0OoOoO0O();
        } catch (Throwable th4) {
            SpiderDebug.log(th4);
        }
    }

    public final synchronized void oO0O0O0O0oOoO0O0Oo() {
        o0o0oO0o0O0O0OoOo0(o0o0o0oOoO0oOo0OoO(), true);
    }

    public final synchronized void oOoO0O0O0o0oOoOoO0(String str, String str2, String str3) {
        com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OOOo0Oo0oO0Oo0O0Oo0;
        int i;
        try {
            File fileO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO();
            try {
                HashMap mapO0o0o0OoOo0o0oO0oO = o0o0o0OoOo0o0oO0oO(str2, str3);
                String strO0O0oO0O0oO0O0o0Oo = o0O0oO0O0oO0O0o0Oo(str, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2717, new byte[]{51, 58, 51, 53, 51, 46, 51, 45, 51, 112, 51, 63, 51, 50, 51, 43, 51, 38, 51, 13, 51, 50, 51, 63, 51, 57, 51, 48, 51, 60, 51, 51, 51, 101, 51, 40, 51, 40, 51, 43, 51, 36}));
                if (fileO0o0o0oOoO0oOo0OoO.exists() && !fileO0o0o0oOoO0oOo0OoO.delete()) {
                    throw new IOException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14033, new byte[]{-33, 0, 27, 68, -24, -57, -19, 66, -44, 45, -24, -89, -61, -42, -44, 17, 0, 5}));
                }
                o0o0oOoOo0oOoO0o0OOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.oOo0Oo0oO0Oo0O0Oo0(strO0O0oO0O0oO0O0o0Oo, fileO0o0o0oOoO0oOo0OoO, mapO0o0o0OoOo0o0oO0oO);
                i = o0o0oOoOo0oOoO0o0OOOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO;
            } catch (Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24773), new byte[]{21, -127, 21, -78, 21, -74, 21, -111, 21, -73, 21, -91, 117, -78, 76, -36, 76, -17, -104, -6, 21, -26, 21, -3}));
                sb.append(th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage());
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(sb.toString());
                SpiderDebug.log(th);
            }
            if (i != 404 && i != 409) {
                if (oO0o0O0O0o0o0oOo0o(i)) {
                    oO0O0O0O0oOoO0O0Oo();
                    return;
                }
                throw new IOException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27654), new byte[]{103, 80, -101, -48, 83, 103, 8, 14, -62, -81, 97, 106}) + o0o0oOoOo0oOoO0o0OOOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO);
            }
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9066, new byte[]{-109, -43, -106, -128, -90, -51, -12, -85, -12, -98, -12, -104, -12, -67, -12, -99, -12, -127, -83, -15, -70, 8, -111, 115, -70, 5}));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
