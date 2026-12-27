package com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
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
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0o0oOoO0oOo0OoO {
    public static final o0o0o0oOoO0oOo0OoO o0OoO0oO0oOoO0O0oO = null;

    static {
        o0OoO0oO0oOoO0O0oO = new o0o0o0oOoO0oOo0OoO();
    }

    public static boolean O0O0o0OoOo0oO0oO0o() {
        Activity r1 = AwInit.getActivity();     // Catch: Throwable -> L13
        int r2 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L13
        if (r2 < 30) goto L16;
        if (r1 == null) goto L16;
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17966);     // Catch: Throwable -> L13
        if (AwInit.hasPermissionInManifest(r1, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-5, 92, -5, 83, -5, 89, -5, 79, -5, 82, -5, 84, -5, 89, -5, 19, -5, 77, -5, 88, -5, 79, -5, 80, -5, 84, -5, 78, -5, 78, -5, 84, -5, 82, -5, 83, -5, 19, -5, 112, -5, 124, -5, 115, -5, 124, -5, 122, -5, 120, -5, 98, -5, 120, -5, 101, -5, 105, -5, 120, -5, 111, -5, 115, -5, 124, -5, 113, -5, 98, -5, 110, -5, 105, -5, 114, -5, 111, -5, 124, -5, 122, -5, 120})) == false) goto L16;
        if (o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO() == true) goto L22;
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-758);     // Catch: Throwable -> L13
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{-98, -44, 118, -86, 114, 98, 99, -50, 74, 114, -98, -103, -128, -53, 114, 103, -125, 123}));     // Catch: Throwable -> L13
        return false;
    L22:
        return true;
    L16:
        if (r2 < 23) goto L22;
        if (r1 == null) goto L22;
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32214);     // Catch: Throwable -> L13
        if (oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(r1, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{113, -61, -72, -65, -36, 12, 110, 70, 55, 117, -101, -28, -51, -94, -26, -51, 115, 1, 57, -35, 28, -82, 14, 3, -121, 94, -61, -24, 97, -66, -80, -113, 88, 28, 44, 87, -106, 50, 75, 89, 37, -43, 18, -118, -119, 53, 68, -11, -94, 7, -47, 105, -24, -50, -12, 31, 122, 96, -67, 64, 94, -57, 47, 5, -105, -18, -53, -114, -27, -69, 114, -96, 57, 53, 28, -17, 14, 31, 7, 104, 3, -46})) == 0) goto L22;
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25271;     // Catch: Throwable -> L13
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{-98, 25, 118, 102, 114, -83, 99, 0, 74, -69, -98, 81, -128, 0, 114, -83, -125, -66}));     // Catch: Throwable -> L13
        return false;
    L13:
        th = move-exception;
        SpiderDebug.log(th);
        return true;
    }

    public static void O0OoO0OoOoOo0oO0oO(File r5) {
        oOoO0O0O0o0oOoOoO0 r0 = oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0;
        File r02 = oOoO0O0O0o0oOoOoO0.o0o0o0OoOo0o0oO0oO();
        File r1 = r5.getParentFile();
        if (r1 == null) goto L8;
        if (r1.exists() == true) goto L8;
        r1.mkdirs();
    L8:
        if (r5.exists() == true) goto L10;
    L14:
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19924);
        if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0Oo0o0oO0o0Oo0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{111, -29, -73, -83, -37, -105, 109, -122, -74, -106, -37, 14, -19, -37, -10, -128, -5, 7, 125, -34, -66, -88, 95, 25, 47, -39, 23, -87, 11, -108, 5, -87, 2, -98, -127, 19, 64, -33, -96, 61, -48, 67, 104, 114, 52, 111}), true) == false) goto L24;
        oO0o0o0O0O0oOoOo0o r12 = oO0o0o0O0O0oOoOo0o.o0OoO0oO0oOoO0O0oO;
        monitor-enter(r12);
        Application r22 = AwInit.context();     // Catch: Throwable -> L21
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13374);     // Catch: Throwable -> L21
        r12.o0OoO0oO0oOoO0O0oO(r22.getDatabasePath(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-77, -14, -77, -15})));     // Catch: Throwable -> L21
        monitor-exit(r12);
    L21:
        th = move-exception;
        throw th;
    L24:
        ZipOutputStream r13 = new ZipOutputStream(new O0o0oOoOo0oOoO0o0O(new FileOutputStream(r5)));
    L28:
        th = move-exception;
        r13.close();     // Catch: Throwable -> L35
    L37:
        throw th;
    L35:
        th = move-exception;
        th.addSuppressed(th);
        goto L37
    L26:
        if (r02.exists() == true) goto L30;
        r02.mkdirs();     // Catch: Throwable -> L28
    L30:
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19937;     // Catch: Throwable -> L28
        o0OoOoOo0O0OoOoOo0(r02, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r23, new byte[]{-116, -56, -116, -57, -116, -36, -116, -33, -116, -126}), r13);     // Catch: Throwable -> L28
        r13.close();
        return;
    L10:
        if (r5.delete() == true) goto L14;
        int r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11433);
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r03, new byte[]{-10, 109, 68, 66, 12, -12, -19, -114, 20, -71, -12, 19, 91, -76}));
    }

    public static void O0o0oOoOo0oOoO0o0O(String r5, HashMap r6) {
        HashMap r0 = new HashMap(r6);
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7194;
        String r2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{113, 96, 56, -9, 28, 57, 14, 80, 7, 122});
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-782);
        r0.put(r2, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{-106, -128}));
        MediaType r22 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.o0OoO0oO0oOoO0O0oO;
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21773;
        MediaType r23 = MediaType.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{66, -110, 33, 22, 16, -63, -120, 40, 68, 1, -94, 111, 81, 102, 40, -23, 20, 121, 10, 1, 5, 115, 2, -32, -127, 37, -64, -48, -32, 34, -16, 77, 120, 96, -68, 55, -34, 112, 111, 118, 55, -25, -101, -19, 77, -40}));
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7019);
        RequestBody r24 = RequestBody.create(r23, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r33, new byte[0]));
        Request.Builder r02 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.o0OoO0oO0oOoO0O0oO(r5, r0);
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22931;
        int r03 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.O0OoO0OoOoOo0oO0oO(r02.method(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{102, -20, 102, -18, 102, -13, 102, -20, 102, -6, 102, -11, 102, -14, 102, -8}), r24).build()).o0OoO0oO0oOoO0O0oO;
        if (oO0o0O0O0o0o0oOo0o(r03) == false) goto L5;
        return;
    L5:
        if (r03 == 207) goto L13;
        Request.Builder r52 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.o0OoO0oO0oOoO0O0oO(r5, r6);
        int r04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10881);
        int r53 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.O0OoO0OoOoOo0oO0oO(r52.method(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{-41, 75, -41, 76, -41, 71, -41, 74, -41, 78}), null).build()).o0OoO0oO0oOoO0O0oO;
        if (oO0o0O0O0o0o0oOo0o(r53) == true) goto L14;
        StringBuilder r62 = new StringBuilder();
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0Oo0o0O0o0o0o0O0o(new byte[]{-74, 79, -70, -82, -28, 3, -28, 49, -28, 54, -28, 16, -28, 49, -28, 34, -110, -70, -69, 1, -67, 101, 105, 113, -28, 110, -28, 116}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18778, r62, r53));
        return;
    L14:
        return;
    }

    public static File O0oOoOoO0O0O0O0o0O() {
        StringBuilder r2 = new StringBuilder();
        r2.append(Environment.getExternalStorageDirectory());
        r2.append(File.separator);
        File r1 = new File(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{9, 22, 9, 20}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4352), r2));
        if (r1.exists() == true) goto L5;
        r1.mkdirs();
    L5:
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28342);
        return new File(r1, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{-104, 96, -52, 111, 102, 119, 51, 117, 25, -33, 12, -93, 6, 15, -125, 94, -63, -2, -32, -91, 112, 1, 56, 29, 28, 123, 14, 109, 7, 101, -125, -24}));
    }

    public static String o0O0oO0O0oO0O0o0Oo(String r4, String r5) {
        if (r4 != null) goto L5;
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20145);
        String r42 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[0]);
    L6:
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15491);
        if (r42.endsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{6, 103})) == false) goto L9;
        r42 = r42.substring(0, r42.length() - 1);
    L9:
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17723);
        if (r5.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{-52, 76})) == false) goto L12;
        r5 = r5.substring(1);
        goto L9
    L12:
        StringBuilder r43 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r42);
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{40, -29}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18884), r43, r5);
    L5:
        r42 = r4.trim();
        goto L6
    }

    public static void o0OoO0o0Oo0o0o0OoO(O0oOoOoO0O0O0O0o0O r6, File r7) {
        if (r7.exists() == true) goto L5;
        r7.mkdirs();
    L5:
        String r0 = r7.getCanonicalPath() + File.separator;
        ZipInputStream r1 = new ZipInputStream(r6);
        byte[] r62 = new byte[8192];     // Catch: Throwable -> L22
    L7:
        ZipEntry r2 = r1.getNextEntry();     // Catch: Throwable -> L22
        if (r2 == null) goto L44;
        String r3 = r2.getName();     // Catch: Throwable -> L22
        if (r3 == null) goto L7;
        if (r3.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29055, new byte[]{-116, 47, -116, 32, -116, 59, -116, 56, -116, 101})) == false) goto L7;
        String r32 = r3.substring(5);     // Catch: Throwable -> L22
        if (r32.isEmpty() == true) goto L7;
        File r4 = new File(r7, r32);     // Catch: Throwable -> L22
        if (r4.getCanonicalPath().startsWith(r0) == false) goto L42;
        if (r2.isDirectory() == false) goto L24;
        r4.mkdirs();     // Catch: Throwable -> L22
    L35:
        r1.closeEntry();     // Catch: Throwable -> L22
        goto L7
    L24:
        File r22 = r4.getParentFile();     // Catch: Throwable -> L22
        if (r22 == null) goto L27;
        r22.mkdirs();     // Catch: Throwable -> L22
    L27:
        FileOutputStream r23 = new FileOutputStream(r4);     // Catch: Throwable -> L22
    L56:
        int r33 = r1.read(r62);     // Catch: Throwable -> L32
        if (r33 == (-1)) goto L34;
        r23.write(r62, 0, r33);     // Catch: Throwable -> L32
        goto L56
    L34:
        r23.close();     // Catch: Throwable -> L22
        goto L35
    L32:
        th = move-exception;
        r23.close();     // Catch: Throwable -> L39
    L41:
        throw th;     // Catch: Throwable -> L22
    L39:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L22
        goto L41
    L42:
        StringBuilder r72 = new StringBuilder();     // Catch: Throwable -> L22
        r72.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23684), new byte[]{48, -73, -53, 61, -2, -20, -23, 23, 42, 2, -8, 104, -89, -43, -89, -50}));     // Catch: Throwable -> L22
        r72.append(r32);     // Catch: Throwable -> L22
        throw new IOException(r72.toString());     // Catch: Throwable -> L22
    L44:
        r1.close();
        return;
    L22:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L48
    L50:
        throw th;
    L48:
        th = move-exception;
        th.addSuppressed(th);
        goto L50
    }

    public static void o0OoO0oO0oOoO0O0oO(File r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.isDirectory() == false) goto L15;
        File[] r0 = r2.listFiles();
        if (r0 != null) goto L9;
        List r02 = Collections.EMPTY_LIST;
    L10:
        Iterator r03 = r02.iterator();
    L12:
        if (r03.hasNext() == false) goto L15;
        o0OoO0oO0oOoO0O0oO((File) r03.next());
        goto L12
    L9:
        r02 = Arrays.asList(r0);
    L15:
        if (r2.isDirectory() == false) goto L25;
        File[] r04 = r2.listFiles();
        if (r04 != null) goto L19;
        List r05 = Collections.EMPTY_LIST;
    L21:
        if (r05.isEmpty() == false) goto L25;
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(r2);
        return;
    L19:
        r05 = Arrays.asList(r04);
    L25:
        if (r2.isFile() == false) goto L29;
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(r2);
        return;
    }

    public static void o0OoOoOo0O0OoOoOo0(File r10, String r11, ZipOutputStream r12) {
        r12.putNextEntry(new ZipEntry(r11));
        r12.closeEntry();
        File[] r102 = r10.listFiles();
        if (r102 == null) goto L60;
        int r0 = r102.length;
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L79;
        File r3 = r102[r2];
        if (r3 != null) goto L11;
    L42:
        StringBuilder r4 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r11);
        r4.append(r3.getName());
        String r42 = r4.toString();
        if (r3.isDirectory() == false) goto L45;
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12311);
        o0OoOoOo0O0OoOoOo0(r3, r42.concat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-31, -118})), r12);
    L54:
        r2 = r2 + 1;
        goto L6
    L45:
        r12.putNextEntry(new ZipEntry(r42));
        FileInputStream r43 = new FileInputStream(r3);
        byte[] r32 = new byte[8192];     // Catch: Throwable -> L51
    L47:
        int r5 = r43.read(r32);     // Catch: Throwable -> L51
        if (r5 == (-1)) goto L53;
        r12.write(r32, 0, r5);     // Catch: Throwable -> L51
        goto L47
    L53:
        r43.close();
        r12.closeEntry();
    L51:
        th = move-exception;
        r43.close();     // Catch: Throwable -> L57
    L59:
        throw th;
    L57:
        th = move-exception;
        th.addSuppressed(th);
        goto L59
    L11:
        if (r3.isFile() == false) goto L15;
        String r44 = r3.getName();
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4090;
        if (r44.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r7, new byte[]{-8, 70, -8, 65, -8, 93, -8, 81, -8, 87, -8, 92})) == true) goto L54;
    L15:
        String r45 = r3.getName().toLowerCase();
        if (r3.isFile() == false) goto L21;
        int r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8058;
        if (r45.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r72, new byte[]{-24, -71, -24, -26, -24, -29, -24, -3, -24, -9, -24, -9, -24, -2, -24, -67, -24, -13, -24, -15, -24, -4, -24, -8, -24, -74})) == true) goto L54;
    L21:
        if (r3.isFile() == false) goto L26;
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4569);
        if (r45.endsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r8, new byte[]{92, 6, 92, 67, 92, 75, 92, 89})) == true) goto L54;
    L26:
        if (r3.isDirectory() == false) goto L42;
        int r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13123);
        if (r45.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r9, new byte[]{80, -41, 80, -39, 80, -52})) == true) goto L54;
        int r82 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26717;
        if (r45.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{-53, 126, -53, 117, -53, 116, -53, 105})) == true) goto L54;
        int r73 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15165;
        if (r45.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r73, new byte[]{88, -72, 88, -89, 88, -93})) == true) goto L54;
        int r74 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30050);
        if (r45.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r74, new byte[]{-63, -97, -32, -120, 112, 8, -72, 87, -36, 114, -18, 102, -9, 125, 123, -26, -67, -91})) == true) goto L54;
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25201;
        if (r45.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{37, 11, 18, -46, -119, 35, 68, -62, 34, 38, -111, 95})) == true) goto L54;
        int r63 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3685;
        if (r45.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r63, new byte[]{-35, -122, -35, -118, -35, -127, -35, -128, -35, -70, -35, -122, -35, -124, -35, -122, -35, -115, -35, -128})) == true) goto L54;
        int r64 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18501;
        if (r45.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r64, new byte[]{-124, 44, -62, 74, 97, 116, 48, -28, 24, 43, 12, 70, -122, 112, -61, 122, -31, -3, -16, -17, 120, 5, 60, 85, -98, 96, -49, 105, 103, -11})) == false) goto L42;
    L79:
        return;
    }

    public static HashMap o0o0o0OoOo0o0oO0oO(String r5, String r6) {
        HashMap r0 = new HashMap();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3702;
        String r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{-31, -8, -31, -51, -31, -49, -31, -46, -31, -46, -31, -50, -31, -42, -31, -60, -31, -48, -31, -60, -31, -38, -31, -35, -31, -37});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26583;
        String r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-54, -119, -54, -85, -54, -70, -54, -95, -54, -84, -54, -18});
        StringBuilder r52 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r5);
        r0.put(r12, r2.concat(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{-22, 88}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7047), r52, r6).getBytes(StandardCharsets.UTF_8))));
        return r0;
    }

    public static File o0o0o0oOoO0oOo0OoO() {
        File r1 = AwInit.context().getFilesDir();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13005;
        return new File(r1, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{-79, 0, 88, -33, -84, 47, -42, 89, -21, 73, -11, -24, 122, -86, 61, 12, -98, -41, 79, 49, -89, -53, -45, -8, -23, -119, -12, -108, -6, 25, 125, 86}));
    }

    public static void o0o0oO0o0O0O0OoOo0(File r7, boolean r8) {
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22846);
        String r0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-60, 112, -60, 123, -60, 118, -60, 112, -60, 120, -60, 51, -60, 113, -60, 114, -60, 112, -60, 120, -60, 102, -60, 99, -60, 51, -60, 117, -60, 122, -60, 127, -60, 118});
        StringBuilder r12 = new StringBuilder();
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{2, -70, 1, 50, -128, -39, 64, 63, 32, 69, -112, 98, 72, 123, 36, 87, 18, 103, 9, 114, -124, -12, 66, 47, 33, 82, -112, -11, 72, 21, -92, 4}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31067, r12, r0);
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7131);
        r12.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{-51, -8, -26, -63, 115, 18, -71, -63, 92, -88, 46, 11, -105, 68, -53, -90}));
        r12.append(r7.length());
        SpiderDebug.log(r12.toString());
        if (r7.isFile() == true) goto L5;
    L43:
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9999;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r82, new byte[]{30, -65, 94, -76, -52, 85, -106, 53, -87, 100, 22, 75, 119, 16}));
        return;
    L5:
        if (r7.length() <= 0) goto L43;
        oOoO0O0O0o0oOoOoO0 r13 = oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0;
        File r14 = oOoO0O0O0o0oOoOoO0.o0o0o0OoOo0o0oO0oO();
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30294);     // Catch: Throwable -> L21
        String r02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r42, new byte[]{33, 9, 33, 7, 33, 7, 33, 26, 33, 11, 33, 79, 33, 31, 33, 8, 33, 16, 33, 21, 33, 9, 33, 2, 33, 3, 33, 20});     // Catch: Throwable -> L21
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L21
        int r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8464;     // Catch: Throwable -> L21
        r3.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{-27, -57, 114, -116, 57, 6, -100, -48, 78, 50, 39, 89, -109, -26, -55, -103, 100, -128, -78, 1, -39, 77, -20, -13, 118, 60, 59, 66, -99, -50, -50, -23}));     // Catch: Throwable -> L21
        r3.append(r02);     // Catch: Throwable -> L21
        int r43 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22822;     // Catch: Throwable -> L21
        r3.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r43, new byte[]{111, -33, 55, -116, 27, -117, 13, -98, 6, -115, 3, 11}));     // Catch: Throwable -> L21
        SpiderDebug.log(r3.toString());     // Catch: Throwable -> L21
        oOo0Oo0oO0Oo0O0Oo0();     // Catch: Throwable -> L21
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18467;     // Catch: Throwable -> L21
        r0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{23, 64, 23, 95, 23, 74, 23, 65, 23, 15, 23, 77, 23, 78, 23, 76, 23, 68, 23, 90, 23, 95});     // Catch: Throwable -> L21
        O0oOoOoO0O0O0O0o0O r44 = new O0oOoOoO0O0O0O0o0O(new FileInputStream(r7));     // Catch: Throwable -> L21
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23822;     // Catch: Throwable -> L31
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{-59, -116, 98, -101, -79, 30, -40, -36, 108, 44, 54, 15, 27, 120, 13, -25, 6, -95, 3, 66, -127, -43, 64, -71, -96, 24, -48, 87});     // Catch: Throwable -> L31
        o0OoO0oO0oOoO0O0oO(r14);     // Catch: Throwable -> L31
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2421;     // Catch: Throwable -> L31
        r0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r53, new byte[]{-6, -98, -6, -125, -6, -113, -6, -119, -6, -102, -6, -104, -6, -113, -6, -37, -6, -103, -6, -102, -6, -104, -6, -112, -6, -114, -6, -117});     // Catch: Throwable -> L31
        StringBuilder r33 = new StringBuilder();     // Catch: Throwable -> L31
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15613);     // Catch: Throwable -> L31
        r33.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{35, 66, 35, 91, 35, 120, 35, 122, 35, 114, 35, 108, 35, 105, 35, 75, 35, 124, 35, 106, 35, 109, 35, 118, 35, 107, 35, 124, 35, 68, 35, 57}));     // Catch: Throwable -> L31
        r33.append(r0);     // Catch: Throwable -> L31
        int r6 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32355;     // Catch: Throwable -> L31
        r33.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-69, 108, -69, 62, -69, 58, -69, 46, -69, 58, -69, 61}));     // Catch: Throwable -> L31
        SpiderDebug.log(r33.toString());     // Catch: Throwable -> L31
        o0OoO0o0Oo0o0o0OoO(r44, r14);     // Catch: Throwable -> L31
        r44.close();     // Catch: Throwable -> L21
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24799;     // Catch: Throwable -> L21
        r0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r15, new byte[]{-57, -16, -57, -25, -57, -15, -57, -10, -57, -19, -57, -16, -57, -25, -57, -94, -57, -22, -57, -21, -57, -15, -57, -10, -57, -19, -57, -16, -57, -5});     // Catch: Throwable -> L21
        int r34 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23820;     // Catch: Throwable -> L21
        if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0Oo0o0oO0o0Oo0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[]{92, 88, 92, 79, 92, 89, 92, 94, 92, 69, 92, 88, 92, 79, 92, 117, 92, 66, 92, 67, 92, 89, 92, 94, 92, 69, 92, 88, 92, 83, 92, 117, 92, 79, 92, 68, 92, 75, 92, 72, 92, 70, 92, 79, 92, 78}), true) == false) goto L23;
        oO0o0o0O0O0oOoOo0o r16 = oO0o0o0O0O0oOoOo0o.o0OoO0oO0oOoO0O0oO;     // Catch: Throwable -> L21
        monitor-enter(r16);     // Catch: Throwable -> L21
        Application r35 = AwInit.context();     // Catch: Throwable -> L18
        int r45 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13374);     // Catch: Throwable -> L18
        r16.o0OoOoOo0O0OoOoOo0(r35.getDatabasePath(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r45, new byte[]{-77, -14, -77, -15})));     // Catch: Throwable -> L18
        monitor-exit(r16);     // Catch: Throwable -> L21
        goto L23
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L23:
        if (r8 == true) goto L25;
    L29:
        int r83 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18532);     // Catch: Throwable -> L21
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r83, new byte[]{19, 66, 42, 44, 17, 50, 33, -68, -116, 40, -8, -46, 36, 14, -29, 39, 34, -46, 39, 39, -30, -25, 22, -101, -4, -9, 34, 72, -116, 34, 61, 38, 10, -30, 39, 63, -29, 50, 34, -55}));     // Catch: Throwable -> L21
        AwInit.run(new O0OoO0OoOoOo0oO0oO(0), 3000);     // Catch: Throwable -> L21
        return;
    L25:
        if (r7.exists() == false) goto L29;
        if (r7.delete() == true) goto L29;
        StringBuilder r84 = new StringBuilder();     // Catch: Throwable -> L21
        int r36 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14246;     // Catch: Throwable -> L21
        r84.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r36, new byte[]{42, 58, -18, 127, 54, 18, 55, 57, 33, 25, 54, -30, 33, 45, -11, 56, 120, 40, 120, 51}));     // Catch: Throwable -> L21
        r84.append(r7.getAbsolutePath());     // Catch: Throwable -> L21
        SpiderDebug.log(r84.toString());     // Catch: Throwable -> L21
        goto L29
    L31:
        th = move-exception;
        r44.close();     // Catch: Throwable -> L34
    L36:
        throw th;     // Catch: Throwable -> L21
    L34:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        StringBuilder r85 = new StringBuilder();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22822);
        r85.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-18, 31, -18, 7, -18, 39, -18, 36, -18, 43, -18, 52, -18, 50, -18, 17, -18, 41, -18, 62, -18, 58, -18, 32, -18, 58, -18, 44, -18, 23, -18, 107}));
        r85.append(r0);
        int r03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25735);
        r85.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r03, new byte[]{46, 50, 23, 111, 11, -27, -123, -85, 66, -115, 33, 21, -112, -36, 72, 102, 36, 14}));
        r85.append(th.getClass().getName());
        SpiderDebug.log(r85.toString());
        StringBuilder r86 = new StringBuilder();
        int r17 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2557;
        r86.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r17, new byte[]{-112, 95, -87, 49, -87, 14, 125, 27, -16, 3, -16, 24}));
        if (th.getMessage() != null) goto L40;
        String r04 = th.getClass().getSimpleName();
    L41:
        r86.append(r04);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(r86.toString());
        SpiderDebug.log(th);
        return;
    L40:
        r04 = th.getMessage();
        goto L41
    }

    public static boolean oO0o0O0O0o0o0oOo0o(int r1) {
        if (r1 >= 200) goto L5;
        return false;
    L5:
        if (r1 >= 300) goto L10;
        return true;
    L10:
        return false;
    }

    public static void oOo0Oo0oO0Oo0O0Oo0() {
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L4
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-12180);     // Catch: Throwable -> L4
        r0.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-12, 119, -12, 106, -12, 105, -12, 108, -12, 33, -12, 53, -12, 54, -12, 41, -12, 37, -12, 33, -12, 59, -12, 36, -12, 61, -12, 34, -12, 63, -12, 33, -12, 53}));     // Catch: Throwable -> L4
        r0.append(oOoO0O0O0o0oOoOoO0.oOoO0O0O0o0oOoOoO0());     // Catch: Throwable -> L4
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26438);     // Catch: Throwable -> L4
        r0.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{-20, -33, -10, 11, 123, 72, -67, -15, 94, -65}));     // Catch: Throwable -> L4
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r0.toString(), null, null);     // Catch: Throwable -> L4
    L22:
        oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o();     // Catch: Throwable -> L8
    L20:
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17560;     // Catch: Throwable -> L13
        SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{109, -42, 109, -49, 109, -20, 109, -18, 109, -26, 109, -8, 109, -3, 109, -33, 109, -24, 109, -2, 109, -7, 109, -30, 109, -1, 109, -24, 109, -48, 109, -83, 109, -2, 109, -7, 109, -30, 109, -3, 109, -3, 109, -28, 109, -29, 109, -22, 109, -83, 109, -64, 109, -12, 109, -35, 109, -1, 109, -30, 109, -11, 109, -12}));     // Catch: Throwable -> L13
        Oo0OoOo0OoO0O0Oo0o.o0o0oO0o0O0O0OoOo0.Oo0OoO0O0o0OoO0O0o();     // Catch: Throwable -> L13
    L24:
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0Oo0o0OoOoO0O();     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        SpiderDebug.log(th);
        return;
    L13:
        th = move-exception;
        SpiderDebug.log(th);
    L8:
        th = move-exception;
        SpiderDebug.log(th);
    L4:
        th = move-exception;
        SpiderDebug.log(th);
        goto L22
    }

    public final synchronized void oO0O0O0O0oOoO0O0Oo() {
        monitor-enter(this);
        o0o0oO0o0O0O0OoOo0(o0o0o0oOoO0oOo0OoO(), true);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void oOoO0O0O0o0oOoOoO0(String r3, String r4, String r5) {
        monitor-enter(this);
        File r0 = o0o0o0oOoO0oOo0OoO();     // Catch: Throwable -> L29
        HashMap r42 = o0o0o0OoOo0o0oO0oO(r4, r5);     // Catch: Throwable -> L11
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2717;     // Catch: Throwable -> L11
        String r32 = o0O0oO0O0oO0O0o0Oo(r3, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{51, 58, 51, 53, 51, 46, 51, 45, 51, 112, 51, 63, 51, 50, 51, 43, 51, 38, 51, 13, 51, 50, 51, 63, 51, 57, 51, 48, 51, 60, 51, 51, 51, 101, 51, 40, 51, 40, 51, 43, 51, 36}));     // Catch: Throwable -> L11
        if (r0.exists() == true) goto L7;
    L13:
        com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O r33 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oO0o0O0O0o0o0oOo0o.oOo0Oo0oO0Oo0O0Oo0(r32, r0, r42);     // Catch: Throwable -> L11
        int r43 = r33.o0OoO0oO0oOoO0O0oO;     // Catch: Throwable -> L11
        if (r43 != 404) goto L16;
    L23:
        int r34 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9066;     // Catch: Throwable -> L11
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r34, new byte[]{-109, -43, -106, -128, -90, -51, -12, -85, -12, -98, -12, -104, -12, -67, -12, -99, -12, -127, -83, -15, -70, 8, -111, 115, -70, 5}));     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L16:
        if (r43 == 409) goto L23;
        if (oO0o0O0O0o0o0oOo0o(r43) == false) goto L21;
        oO0O0O0O0oOoO0O0Oo();     // Catch: Throwable -> L11
    L33:
        monitor-exit(this);
        return;
    L21:
        StringBuilder r52 = new StringBuilder();     // Catch: Throwable -> L11
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27654);     // Catch: Throwable -> L11
        r52.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{103, 80, -101, -48, 83, 103, 8, 14, -62, -81, 97, 106}));     // Catch: Throwable -> L11
        r52.append(r33.o0OoO0oO0oOoO0O0oO);     // Catch: Throwable -> L11
        throw new IOException(r52.toString());     // Catch: Throwable -> L11
    L7:
        if (r0.delete() == true) goto L13;
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14033;     // Catch: Throwable -> L11
        throw new IOException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r53, new byte[]{-33, 0, 27, 68, -24, -57, -19, 66, -44, 45, -24, -89, -61, -42, -44, 17, 0, 5}));     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        StringBuilder r44 = new StringBuilder();     // Catch: Throwable -> L29
        int r03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24773);     // Catch: Throwable -> L29
        r44.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r03, new byte[]{21, -127, 21, -78, 21, -74, 21, -111, 21, -73, 21, -91, 117, -78, 76, -36, 76, -17, -104, -6, 21, -26, 21, -3}));     // Catch: Throwable -> L29
        if (th.getMessage() != null) goto L31;
        String r54 = th.getClass().getSimpleName();     // Catch: Throwable -> L29
    L32:
        r44.append(r54);     // Catch: Throwable -> L29
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(r44.toString());     // Catch: Throwable -> L29
        SpiderDebug.log(th);     // Catch: Throwable -> L29
        goto L33
    L31:
        r54 = th.getMessage();     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    }
}
