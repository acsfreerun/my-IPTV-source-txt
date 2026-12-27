package com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoO0oO0oOoO0O0oO implements com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO, o0O0oO0O0oO0O0o0Oo {
    public static o0OoO0oO0oOoO0O0oO O0o0oOoOo0oOoO0o0O;
    public static long O0oOoOoO0O0O0O0o0O;
    public static ScheduledExecutorService o0o0o0oOoO0oOo0OoO;
    public final Object O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public Object oOo0Oo0oO0Oo0O0Oo0;

    public o0OoO0oO0oOoO0O0oO(int i) throws SQLException {
        this.o0OoO0oO0oOoO0O0oO = i;
        switch (i) {
            case 1:
                com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
                this.oOo0Oo0oO0Oo0O0Oo0 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO).Oo0OoO0O0o0OoO0O0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5523, new byte[]{48, 10, 48, 6, 48, 0}));
                this.O0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO;
                break;
            case 4:
                File file = new File(System.getProperty("java.io.tmpdir"));
                this.oOo0Oo0oO0Oo0O0Oo0 = file;
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.O0OoO0OoOoOo0oO0oO = new ArrayList();
                break;
            case 5:
                com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO2 = com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
                this.oOo0Oo0oO0Oo0O0Oo0 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO2.o0OoO0oO0oOoO0O0oO).Oo0OoO0O0o0OoO0O0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25345), new byte[]{-98, 100, -98, 97, -98, 118, -98, 100, -98, 122}));
                this.O0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO2.O0OoO0OoOoOo0oO0oO;
                break;
            case 9:
                com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO3 = com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
                this.oOo0Oo0oO0Oo0O0Oo0 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO3.o0OoO0oO0oOoO0O0oO).Oo0OoO0O0o0OoO0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25165), new byte[]{29, 115, 29, 97, 29, 117, 29, 122, 29, 115, 29, 109, 29, 117}));
                this.O0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO3.O0O0o0OoOo0oO0oO0o;
                break;
            case 10:
                com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO4 = com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
                this.oOo0Oo0oO0Oo0O0Oo0 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO4.o0OoO0oO0oOoO0O0oO).Oo0OoO0O0o0OoO0O0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23835), new byte[]{-108, 66, -108, 65, -108, 72, -108, 0, -108, 22, -108, 24}));
                this.O0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO4.oO0O0O0O0oOoO0O0Oo;
                break;
            default:
                try {
                    this.O0OoO0OoOoOo0oO0oO = oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27238), new byte[]{-54, 9, 101, 87, 50, -17, 25, 44, -116, -60, 70, 50, -93, 90, -47, -15, -24, -107, -12, 4, -6, 93, -3, 110, 126, -7, 63, 104, -97, -57, 79, -77})).getAbsolutePath();
                    File file2 = new File(((String) this.O0OoO0OoOoOo0oO0oO) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19419, new byte[]{-101, -66, -51, -93, 102, -117, 51, 7, -103, -53, -52, -78, 102, 15, -77, 91}));
                    if (file2.exists()) {
                        file2.delete();
                    }
                    SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase((String) this.O0OoO0OoOoOo0oO0oO, null, 268435456);
                    this.oOo0Oo0oO0Oo0O0Oo0 = sQLiteDatabaseOpenDatabase;
                    if (sQLiteDatabaseOpenDatabase != null) {
                        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
                        StringBuilder sb = new StringBuilder(111);
                        sb.append("\ue268\uf147磏밄并꽔\ud7a8\ueb90\uf5a3荒紴㻹齾俦➑Ꮛ覻쒵戩ㄞ飚찗\ue66e\uf340利粗빂\udf52濹랯宎ⶖᛙ譔얜\ue2b4\uf10a磎뱹帍⽂韎䮝▶鋑䤨⓮鈗䥢ⓖሙॼ蒲䈂Ⅱ\u10cbࡥЄȰſå耮䁔⁵ဪ蠤쑖扄녘壔ⱬᘀ譳䗺ꊡ턃\ue8c5琽멈\udd49\ueeea眱㮂鶘캦朠㏿ᦚ貫옥\ue317\uf1bd\uf8ab簟빃彰\u2ffeឣ讐䖮⊙ᄈ袞쐖\ue261煃㣎ᰂ\u0e67蝃쎡");
                        sQLiteDatabaseOpenDatabase.execSQL(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(iOOoO0O0O0o0oOoOoO0 ^ (-31357), sb.toString()));
                        ((SQLiteDatabase) this.oOo0Oo0oO0Oo0O0Oo0).execSQL(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7729), new byte[]{-91, 112, 82, -53, 41, 9, 20, -25, 10, 7, -123, 108, -62, -76, -31, 3, -16, -21, -8, 22, 124, 108, -66, 76, -33, 42, -17, -52, 119, -124, 59, -63, 29, -66, -114, -73, 71, 40, -93, -98, -47, -102, -24, -73, 116, 62, -70, 104, -35, 73, -18, -35, 119, 103, 59, -54, 29, -75, -114, -112, 71, 43, 35, -33, 17, -91, -120, -98, -60, 30, -30, 73, -15, 120, -8, -3, 124, 24, 62, 66, 31, 101, -113, -88, -57, -117, -29, -84, -15, -47, 120, -101, 60, 29, -98, 93, -49, 119, -25, -22, -13, -17, 121, -122, 60, -119, 30, 8, 15, 85, -121, -20, 67, -86, -95, -108, -48, -84, 104, 24, -76, 72, -38, 55}));
                        break;
                    } else {
                        break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x032f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0 O0O0o0oOo0oOo0O0Oo(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO r11) {
        /*
            Method dump skipped, instructions count: 1910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.O0O0o0oOo0oOo0O0Oo(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO):com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0");
    }

    public static String O0oOoOo0oOoO0o0o0O(String str, LinkedHashMap linkedHashMap) {
        if (linkedHashMap.containsKey(str) && linkedHashMap.get(str) != null) {
            return String.valueOf(linkedHashMap.get(str));
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32594, new byte[0]);
    }

    public static String Oo0O0O0o0oOoO0o0Oo(String str, String str2) {
        o0o0o0o0o0oOoOoOo0();
        String strOoO0O0OoOo0oOoO0Oo = OoO0O0OoOo0oOoO0Oo(str);
        return strOoO0O0OoOo0oOoO0Oo != null ? strOoO0O0OoOo0oOoO0Oo : str2;
    }

    public static synchronized void Oo0OoO0O0o0OoO0O0o(String str) {
        o0Oo0oOo0o0o0oOo0O(str);
    }

    public static LinkedHashMap Oo0o0oOo0oOoOo0O0o(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21162, new byte[]{5, -88, 5, -92, 5, -82, 5, -70}), str);
        return linkedHashMap;
    }

    public static synchronized void OoO0O0Oo0o0OoOoO0O() {
        try {
            if (((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0) != null) {
                try {
                    ((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0).close();
                    SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13961, new byte[]{39, 115, 39, 87, 39, 65, 39, 85, 39, 81, 39, 83, 39, 66, 39, 85, 39, 124, 39, 95, 39, 94, 39, 84, 39, 94, 39, 26, 66, 73, 68, 86, 121, -76, 122, -44, 118, 86, -78, -55}));
                } catch (Exception e) {
                    SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29448, new byte[]{49, 78, -11, -47, 5, 79, 3, 80, 62, -86, 5, -50, 49, -63, -11, 35, 96, 15, 96, 20}) + e.getMessage());
                }
            }
            O0o0oOoOo0oOoO0o0O = null;
        } finally {
            o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0 = null;
        }
    }

    public static synchronized String OoO0O0OoOo0oOoO0Oo(String str) {
        if (((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0) != null && str != null) {
            o0Oo0oO0o0oO0OoO0o();
            try {
                Cursor cursorQuery = ((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0).query(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25763), new byte[]{10, 99, 5, 97, 2, -29, 1, 40, 0, -59}), new String[]{com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8013, new byte[]{-122, -126, -122, -41, -122, -61, -122, -49, -122, -47, -122, -64, -122, -124}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 697, new byte[]{115, 10, 115, 22, 115, 29, 115, 5, 115, 25, 115, 15, 115, 26, 115, 55, 115, 6, 115, 18})}, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26084, new byte[]{-76, -111, -76, -40, -76, -42, -76, -54, -76, -111, -76, -109, -76, -114, -76, -109, -76, -116}), new String[]{str}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        if (System.currentTimeMillis() < cursorQuery.getLong(1)) {
                            String string = cursorQuery.getString(0);
                            cursorQuery.close();
                            return string;
                        }
                        Oo0OoO0O0o0OoO0O0o(str);
                    }
                    cursorQuery.close();
                    return null;
                } finally {
                }
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public static synchronized void OoOo0Oo0Oo0o0o0Oo0() {
        if (((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0) == null) {
            return;
        }
        try {
            int iDelete = ((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0).delete(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17573, new byte[]{23, -45, 23, -47, 23, -45, 23, -40, 23, -43}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26352), new byte[]{69, -108, 69, -120, 69, -125, 69, -101, 69, -121, 69, -111, 69, -124, 69, -87, 69, -104, 69, -116, 69, -37, 69, -58, 69, -35, 69, -61}), new String[]{String.valueOf(System.currentTimeMillis())});
            if (iDelete > 0) {
                SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24013), new byte[]{76, -18, 86, -19, 108, 109, 34, -53}) + iDelete + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30169), new byte[]{56, -64, 95, -128, -73, 37, 95, -4, 71, -9, 99, -67}));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String o0Oo0O0O0O0oO0OoOo(String str, Map map) {
        if (map.containsKey(str) && map.get(str) != null) {
            return String.valueOf(map.get(str));
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32414), new byte[0]);
    }

    public static String o0Oo0o0o0oO0OoOoOo(String str, LinkedHashMap linkedHashMap) {
        if (linkedHashMap.containsKey(str) && linkedHashMap.get(str) != null) {
            return String.valueOf(linkedHashMap.get(str));
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31242, new byte[0]);
    }

    public static void o0Oo0oO0o0oO0OoO0o() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = O0oOoOoO0O0O0O0o0O;
        if (j == 0) {
            O0oOoOoO0O0O0O0o0O = jCurrentTimeMillis;
        } else if (jCurrentTimeMillis - j >= 300000) {
            O0oOoOoO0O0O0O0o0O = jCurrentTimeMillis;
            if (o0o0o0oOoO0oOo0OoO == null) {
                o0o0o0oOoO0oOo0OoO = Executors.newScheduledThreadPool(1);
            }
            o0o0o0oOoO0oOo0OoO.execute(new com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0OoO0OoOoOo0oO0oO(22));
        }
    }

    public static synchronized void o0Oo0oOo0o0o0oOo0O(String str) {
        if (((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0) == null || str == null) {
            return;
        }
        try {
            ((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0).delete(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9516, new byte[]{126, -42, 126, -43, 126, -44, 126, -34, 126, -44}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9563), new byte[]{-46, -97, 105, 53, 52, -54, 26, 46, 13, 9, -122, -75, 67, 119, -95, -123, -48, -19}), new String[]{str});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized void o0OoOoOo0o0OoOo0oO(String str, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            oO0o0o0OoOo0oO0o0O(str, obj instanceof String ? (String) obj : O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.toJson(obj), 0L);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized o0OoO0oO0oOoO0O0oO o0o0o0o0o0oOoOoOo0() {
        try {
            if (O0o0oOoOo0oOoO0o0O == null) {
                O0o0oOoOo0oOoO0o0O = new o0OoO0oO0oOoO0O0oO(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return O0o0oOoOo0oOoO0o0O;
    }

    public static boolean oO0Oo0o0oO0o0Oo0Oo(String str, boolean z) {
        o0o0o0o0o0oOoOoOo0();
        String strOoO0O0OoOo0oOoO0Oo = OoO0O0OoOo0oOoO0Oo(str);
        return strOoO0O0OoOo0oOoO0Oo != null ? Boolean.parseBoolean(strOoO0O0OoOo0oOoO0Oo) : z;
    }

    public static synchronized void oO0o0o0OoOo0oO0o0O(String str, Object obj, long j) {
        String strValueOf;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        }
        if (((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0) != null && str != null && obj != null) {
            o0Oo0oO0o0oO0OoO0o();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = j <= 0 ? Long.MAX_VALUE : j + jCurrentTimeMillis;
            if (obj instanceof String) {
                strValueOf = (String) obj;
            } else if (!(obj instanceof Boolean) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long)) {
                return;
            } else {
                strValueOf = String.valueOf(obj);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19857), new byte[]{-118, -75, -118, -4, -118, -14, -118, -18, -118, -75}), str);
            contentValues.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2931, new byte[]{19, -91, 9, -75, -124, -128, 66, 28, -95, 77, 80, -7, 40, 108}), strValueOf);
            contentValues.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26313), new byte[]{-31, 84, -16, -23, 120, 40, -68, 71, 94, 103, -81, 108, 87, -32, -85, -99, 85, -128, 42, -124}), Long.valueOf(jCurrentTimeMillis));
            contentValues.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4863), new byte[]{9, 34, 9, 63, 9, 55, 9, 46, 9, 53, 9, 34, 9, 52, 9, 24, 9, 38, 9, 51}), Long.valueOf(j2));
            ((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0).replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21922, new byte[]{-19, -46, 118, -71, -69, 15, -35, -34, 110, -66}), null, contentValues);
        }
    }

    public static LinkedHashMap oOo0OoO0O0O0Oo0oO0(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9849, new byte[]{-51, -35, -51, -48, -51, -39, -51, -52}), str);
        return linkedHashMap;
    }

    public static synchronized Object oOo0OoO0O0oO0o0oOo(String str, Class cls) {
        String strOoO0O0OoOo0oOoO0Oo = OoO0O0OoOo0oOoO0Oo(str);
        if (strOoO0O0OoOo0oOoO0Oo == null) {
            return null;
        }
        if (cls == String.class) {
            return strOoO0O0OoOo0oOoO0Oo;
        }
        try {
            return O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(strOoO0O0OoOo0oOoO0Oo, cls);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static synchronized void oOo0oOoOo0Oo0Oo0O0(String str, Object obj) {
        oO0o0o0OoOo0oO0o0O(str, obj, 0L);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public String O0O0o0OoOo0oO0oO0o(String str) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        Object obj = this.O0OoO0OoOoOo0oO0oO;
        switch (i) {
            case 1:
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0O0O0o0o0oOo0o();
                throw null;
            case 5:
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0O0O0o0o0oOo0o();
                throw null;
            case 9:
                try {
                    return ((com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) obj).O0OoO0oO0oO0o0o0o0(str);
                } catch (Exception e) {
                    throw new IllegalStateException(e.getMessage(), e);
                }
            default:
                ((com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) obj).getClass();
                if (TextUtils.isEmpty(str)) {
                    com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2852), new byte[]{-46, -83, -41, -35, -29, 19, -2, -24, 48, 31, -2, -39, -54, -102}));
                    return null;
                }
                com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(str, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3140, new byte[0]));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31548), new byte[]{-22, 48, -22, 50, -22, 50, -22, 62, -22, 36, -22, 63, -22, 37}), str);
                linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4773, new byte[]{65, 104, 65, 101, 65, 108, 65, 121}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10457), new byte[]{101, 104}));
                String strOoO0oO0O0oO0O0oO0o = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.OoO0oO0O0oO0O0oO0o(new byte[]{126, -82, 126, -86, 126, -90, 126, -89, 126, -74, 126, -66, 126, -108, 126, -68, 126, -80, 126, -93}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11608), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.Oo0OoO0O0o0OoO0O0o(new byte[]{-17, -18, -17, -21, -17, -2, -17, -21}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24236), com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0.Oo0OoO0O0o0OoO0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26159, new byte[]{33, 23, 33, 11, 33, 11, 33, 15, 33, 12, 33, 69, 33, 80, 33, 80, 33, 10, 33, 12, 33, 26, 33, 13, 33, 82, 33, 17, 33, 21, 33, 12, 33, 81, 33, 6, 33, 10, 33, 17, 33, 81, 33, 78, 33, 76, 33, 70, 33, 81, 33, 28, 33, 16, 33, 18, 33, 80, 33, 10, 33, 12, 33, 26, 33, 13, 33, 80, 33, 9, 33, 26, 33, 13, 33, 25, 33, 6, 33, 28, 33, 16, 33, 27, 33, 26}), linkedHashMap, com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0.oO0Oo0o0oO0o0Oo0Oo())));
                if (TextUtils.isEmpty(strOoO0oO0O0oO0O0oO0o)) {
                    com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1942), new byte[]{-66, -104, -121, 31, 74, -57, 91, -117, -75, 61, -77, 34, 83, -8, -125, -104, -119, 112, 93, 101}));
                    return null;
                }
                byte[] bArr = com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o;
                return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.OoO0O0Oo0o0OoOoO0O(new byte[]{-39, -50, 108, -76, -74, 27, 91, 71, 45, -5, -106, -86, -53, 3}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14688), com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(str, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(bArr, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(bArr, strOoO0oO0O0oO0O0oO0o))));
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public boolean O0OoO0OoOoOo0oO0oO() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0oooOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO.oOo0Oo0oO0Oo0O0Oo0((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
                return (TextUtils.isEmpty(o0o0o0oooo0ooo0oooOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO()) || TextUtils.isEmpty(o0o0o0oooo0ooo0oooOOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O())) ? false : true;
            case 5:
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0;
                if (TextUtils.isEmpty(o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO)) {
                    return false;
                }
                return o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5821), new byte[]{45, 34, 22, -31, -117, 47, -59, -38, 98, -92}));
            case 9:
                com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0OO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
                return (TextUtils.isEmpty(o0oOoOoO0O0O0O0o0OO0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O()) || TextUtils.isEmpty(o0oOoOoO0O0O0O0o0OO0o0oOoOo0oOoO0o0O.oO0O0O0O0oOoO0O0Oo())) ? false : true;
            default:
                return !TextUtils.isEmpty(com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).oO0o0O0O0o0o0oOo0o());
        }
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o O0OoO0o0o0oOo0oO0O(LinkedHashMap linkedHashMap) {
        String strOO0O0O0O0oOoO0O0Oo = O0O0o0OoOo0oO0oO0o.oO0O0O0O0oOoO0O0Oo(linkedHashMap.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24817), new byte[]{-38, 76, 109, 99, -74, -1, 91, 45, 45, -51, -106, -93, -53, 1, 101, -50, 50, -69, -103, 25, 76, -33, 38, 52, 19, 67})));
        if (TextUtils.isEmpty(strOO0O0O0O0oOoO0O0Oo)) {
            strOO0O0O0O0oOoO0O0Oo = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0o0oOoOo0oOoO0o0O;
        }
        return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6566, new byte[]{-49, -50, 103, -52, 51, -58, 25, -113, 12, -98, 6, 17}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1475), new byte[0]), strOO0O0O0O0oOoO0O0Oo, null);
    }

    public void O0OoOoO0OoO0o0O0Oo() {
        File file;
        ArrayList arrayList = (ArrayList) this.O0OoO0OoOoOo0oO0oO;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = (com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.o0o0o0oOoO0oOo0OoO) obj;
            try {
                com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0);
                file = o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO;
            } catch (Exception e) {
                com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.o0O0oO0O0oO0O0o0Oo.oO0o0O0O0o0o0oOo0o.log(Level.WARNING, "could not delete file ", (Throwable) e);
            }
            if (!file.delete()) {
                throw new Exception("could not delete temporary file: " + file.getAbsolutePath());
            }
        }
        arrayList.clear();
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo
    public void O0o0oOoOo0oOoO0o0O(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0, int i) {
        if (o0oooooo0o0oooooo0.o0OoOoOo0O0OoOoOo0().equals("#text")) {
            return;
        }
        try {
            o0oooooo0o0oooooo0.oO0o0o0O0O0oOoOo0o((Appendable) this.oOo0Oo0oO0Oo0O0Oo0, i, (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.O0O0o0OoOo0oO0oO0o) this.O0OoO0OoOoOo0oO0oO);
        } catch (IOException e) {
            throw new com.github.catvod.spider.merge.oOo0oOo0O0oO0o0oO0.o0OoO0oO0oOoO0O0oO(e);
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void O0oOo0OoOo0o0o0o0o(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                break;
            case 5:
                String str = o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0;
                if (!TextUtils.isEmpty(str)) {
                    oO0O0O0O0oOoO0O0Oo.oO0oO0oO0O0Oo0OoO0(str, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22788), new byte[]{-72, 78, -72, 66, -72, 64, -72, 3, -72, 92, -72, 88, -72, 76, -72, 95, -72, 70, -72, 3, -72, 79, -72, 95, -72, 66, -72, 90, -72, 94, -72, 72, -72, 95}));
                    com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9324, new byte[]{-72, 74, -80, -100, 104, -49, -68, -128, -76, -13, 26, -76, 110, 79, -78, -112, -68, -128, -76, -13, -85, -107, -99, -42, 110, 28, -109, -61, -70, -19}));
                    break;
                }
                break;
            case 9:
                String str2 = o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0;
                if (!TextUtils.isEmpty(str2)) {
                    oO0O0O0O0oOoO0O0Oo.oO0oO0oO0O0Oo0OoO0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 360, new byte[]{-56, -111, -56, -113, -56, -122, -56, -52, -56, -39, -56, -39, -56, -105, -56, -125, -56, -126, -56, -98, -56, -55, -56, -125, -56, -124, -56, -102, -56, -53}) + Uri.encode(str2), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1850), new byte[]{32, -51, -112, 56, 72, 70, -92, 59, 82, 109, -87, 112, 84, -29, 42, 47, -107, 71, -54, -29, 101, 32, -78, -59, 89, 60, 44, -48, -106, 33, -53, 68, 101, -69, 50, -70, -103, 4, -52, -36}));
                    com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18020, new byte[]{-54, -122, -62, 80, 26, 3, -58, 61, 9, 89, 104, 120, 28, -125, -64, 92, -58, 61, 9, 89, -105, 84, -105, 53, -105, 4, -105, 4, -105, 84, -39, 89, -17, 26, 28, -48, -12, -4, -16, 55}));
                    break;
                }
                break;
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void O0oOoO0O0Oo0OoOo0o() {
        int i = this.o0OoO0oO0oOoO0O0oO;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0 O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        String strO0o0oO0o0O0O0OoOo0;
        String strOO0o0o0O0O0oOoOo0o;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                LinkedHashMap linkedHashMapOOo0OoO0O0O0Oo0oO0 = oOo0OoO0O0O0Oo0oO0(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24164), new byte[]{86, 41, -85, 78, 85, -9, -86, -91, 85, 58, -86, -47, -43, 49, 106, -55, -75, 53, -38, -64}));
                String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23652, new byte[]{-105, 123, -105, 97, -105, 102, -105, 105, -105, 101});
                if (o0o0o0oooo0ooo0ooo == null) {
                    strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29096), new byte[0]);
                } else {
                    strO0o0oO0o0O0O0OoOo0 = o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO;
                }
                linkedHashMapOOo0OoO0O0O0Oo0oO0.put(strO0o0oO0o0O0O0OoOo02, strO0o0oO0o0O0O0OoOo0);
                LinkedHashMap linkedHashMapOOo0oO0oOo0Oo0o0oO = ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) this.O0OoO0OoOoOo0oO0oO).oOo0oO0oOo0Oo0o0oO(linkedHashMapOOo0OoO0O0O0Oo0oO0);
                String strO0Oo0o0o0oO0OoOoOo = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2192, new byte[]{43, 33, 43, 39, 43, 49, 43, 37, 43, 35, 43, 36}), linkedHashMapOOo0oO0oOo0Oo0o0oO);
                String strO0Oo0o0o0oO0OoOoOo2 = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8687), new byte[]{26, 92, 26, 84, 26, 66, 26, 66, 26, 80, 26, 86, 26, 84}), linkedHashMapOOo0oO0oOo0Oo0o0oO);
                if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21431, new byte[]{-5, -2, 125, -111, 62, -95, 31, 49, -113, -14, -57, -113, -29, -93, -15, -78, -8, -65}).equalsIgnoreCase(strO0Oo0o0o0oO0OoOoOo)) {
                    String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 276, new byte[]{-25, -127, -54, 39, -66, 4, 22, 54, -63, 96, 4, -40, -49, -42, -124, 124});
                    if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo2)) {
                        strO0Oo0o0o0oO0OoOoOo2 = strOO0o0O0O0o0o0oOo0o;
                    }
                    return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oO0O0Oo0OoO0(strO0Oo0o0o0oO0OoOoOo2, oO0o0O0oOoOoO0OoOo(linkedHashMapOOo0oO0oOo0Oo0o0oO));
                }
                if (!com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8677, new byte[]{-24, 38, -24, 55, -24, 54, -24, 56, -24, 52, -24, 52}).equalsIgnoreCase(strO0Oo0o0o0oO0OoOoOo)) {
                    if (!com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13333), new byte[]{20, 88, 10, 70, 5, 67, 2, -49, -127, 14, 64, -27, -96, 20}).equalsIgnoreCase(strO0Oo0o0o0oO0OoOoOo)) {
                        if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27912), new byte[]{-124, 4, -124, 25, -124, 17, -124, 8, -124, 19, -124, 4, -124, 5}).equalsIgnoreCase(strO0Oo0o0o0oO0OoOoOo)) {
                            String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3745), new byte[]{-25, -83, -41, -43, -47, 32, -12, -45, 38, -26, -50, 62, 86, 45, 34, -42, -5, 22, -52, -111, 56, -20, 34, -12});
                            if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo2)) {
                                strO0Oo0o0o0oO0OoOoOo2 = strOO0o0o0O0O0oOoOo0o2;
                            }
                            return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(strO0Oo0o0o0oO0OoOoOo2);
                        }
                        String strOO0o0o0O0O0oOoOo0o3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31210, new byte[]{-49, -52, -21, 0, -42, -18, -52, -124});
                        if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo2)) {
                            strO0Oo0o0o0oO0OoOoOo2 = strOO0o0o0O0O0oOoOo0o3;
                        }
                        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.O0oOoOo0oOoO0o0o0O(strO0Oo0o0o0oO0OoOoOo2);
                    }
                }
                String strOO0o0o0O0O0oOoOo0o4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28649, new byte[]{-7, 88, -58, -63, -36, -85, 91, -90, 47, 93, -13, -126, 50, -107, -42, 82, -22, 59, -46, 114, -92, -118, -92, -21, -92, -38, -92, -38, -92, -118, -22, -96, -36, -60, 47, 14});
                if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo2)) {
                    strO0Oo0o0o0oO0OoOoOo2 = strOO0o0o0O0O0oOoOo0o4;
                }
                return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oOo0oOoOo0Oo0Oo0O0(strO0Oo0o0o0oO0OoOoOo2);
            case 5:
                LinkedHashMap linkedHashMapOo0o0oOo0oOoOo0O0o = Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21701), new byte[]{-12, 112, -6, 98, -3, 97, 126, -18, 63, 31, 31, -61, -113, -72, 71, -115, 35, -105, 17, -111}));
                String strO0o0oO0o0O0O0OoOo03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24834, new byte[]{102, 103, 102, 125, 102, 122, 102, 117, 102, 121});
                if (o0o0o0oooo0ooo0ooo == null) {
                    strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29325, new byte[0]);
                } else {
                    strOO0o0o0O0O0oOoOo0o = o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO;
                }
                linkedHashMapOo0o0oOo0oOoOo0O0o.put(strO0o0oO0o0O0O0OoOo03, strOO0o0o0O0O0oOoOo0o);
                LinkedHashMap linkedHashMapOO0Oo0o0oO0o0Oo0Oo = ((com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO) this.O0OoO0OoOoOo0oO0oO).oO0Oo0o0oO0o0Oo0Oo(linkedHashMapOo0o0oOo0oOoOo0O0o);
                String strO0oOoOo0oOoO0o0o0O = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5178, new byte[]{121, -3, 121, -6, 121, -17, 121, -6, 121, -5, 121, -3}), linkedHashMapOO0Oo0o0oO0o0Oo0Oo);
                String strO0oOoOo0oOoO0o0o0O2 = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16149), new byte[]{-22, -44, -22, -35, -22, -56, -22, -55, -22, -36, -22, -37, -22, -38}), linkedHashMapOO0Oo0o0oO0o0Oo0Oo);
                if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29513, new byte[]{-107, -95, -54, -66, 101, 54, 50, -6, -103, 23, 76, -3, 38, 26, 19, 110, -119, -47}).equalsIgnoreCase(strO0oOoOo0oOoO0o0o0O)) {
                    com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0oOoOoO0O0O0O0o0O.oOoO0O0O0o0oOoOoO0((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
                    String strOO0o0o0O0O0oOoOo0o5 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24798, new byte[]{-100, -69, -108, -56, -89, -24, -67, -126, -77, -8, -102, -42, -89, -109, -105, 28});
                    if (TextUtils.isEmpty(strO0oOoOo0oOoO0o0o0O2)) {
                        strO0oOoOo0oOoO0o0o0O2 = strOO0o0o0O0O0oOoOo0o5;
                    }
                    return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oO0O0Oo0OoO0(strO0oOoOo0oOoO0o0o0O2, Oo0Oo0o0O0Oo0O0O0o(linkedHashMapOO0Oo0o0oO0o0Oo0Oo));
                }
                StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strO0oOoOo0oOoO0o0o0O);
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24564, new byte[]{-82, -9}));
                sbOO0oO0oOo0oO0oO0Oo.append(strO0oOoOo0oOoO0o0o0O2);
                String lowerCase = sbOO0oO0oOo0oO0oO0Oo.toString().toLowerCase();
                if (!lowerCase.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16367), new byte[]{107, -104, 53, -122, -102, -113, 77, 22, 38, -51, 19, 58, -119, -53}))) {
                    if (!lowerCase.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10818, new byte[]{56, 77, -48, -107}))) {
                        StringBuilder sbOO0oO0oOo0oO0oO0Oo2 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strO0oOoOo0oOoO0o0o0O);
                        sbOO0oO0oOo0oO0oO0Oo2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21933, new byte[]{22, -70}));
                        sbOO0oO0oOo0oO0oO0Oo2.append(strO0oOoOo0oOoO0o0o0O2);
                        String lowerCase2 = sbOO0oO0oOo0oO0oO0Oo2.toString().toLowerCase();
                        if (!lowerCase2.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22964, new byte[]{50, -89, 50, -74, 50, -73, 50, -71, 50, -66, 50, -76, 50, -74}))) {
                            if (!lowerCase2.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20785, new byte[]{109, -78, 82, 42, 72, 67}))) {
                                if (!lowerCase2.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21711), new byte[]{6, 104, 52, -89}))) {
                                    if (!TextUtils.isEmpty(strO0oOoOo0oOoO0o0o0O)) {
                                        if (!com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22740), new byte[]{3, -1, 3, -11, 3, -28}).equalsIgnoreCase(strO0oOoOo0oOoO0o0o0O)) {
                                            if (!com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18988, new byte[]{11, 115, 11, 101, 11, 109, 11, 112, 11, 109, 11, 106, 11, 99}).equalsIgnoreCase(strO0oOoOo0oOoO0o0o0O)) {
                                                if (!strO0oOoOo0oOoO0o0o0O.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26316, new byte[]{-3, -32, -3, -29}))) {
                                                    if (!strO0oOoOo0oOoO0o0o0O.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16360, new byte[]{-10, 62, -10, 59}))) {
                                                        String strOO0o0o0O0O0oOoOo0o6 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25977, new byte[]{-41, 23, -33, 100, -20, 68, -10, 46, -8, 84, -47, 122, -41, 30, 3, 10});
                                                        if (TextUtils.isEmpty(strO0oOoOo0oOoO0o0o0O2)) {
                                                            strO0oOoOo0oOoO0o0o0O2 = strOO0o0o0O0O0oOoOo0o6;
                                                        }
                                                        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oOo0OoO0O0oO0o0oOo(strO0oOoOo0oOoO0o0o0O2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    String strO0o0oO0o0O0O0OoOo04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27942), new byte[]{-95, 101, -123, -88, -72, 69, -94, 46});
                                    if (TextUtils.isEmpty(strO0oOoOo0oOoO0o0o0O2)) {
                                        strO0oOoOo0oOoO0o0o0O2 = strO0o0oO0o0O0O0OoOo04;
                                    }
                                    return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.O0oOoOo0oOoO0o0o0O(strO0oOoOo0oOoO0o0o0O2);
                                }
                            }
                        }
                        String strO0o0oO0o0O0O0OoOo05 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28659, new byte[]{-41, 13, -24, -107, -14, -4, 117, -16, 1, 12, -35, -46, -45, -63, -37, -77, -118, -41, -118, -73, -118, -123, -118, -124, -118, -45, -60, -8, -14, -97, 1, 84});
                        if (TextUtils.isEmpty(strO0oOoOo0oOoO0o0o0O2)) {
                            strO0oOoOo0oOoO0o0o0O2 = strO0o0oO0o0O0O0OoOo05;
                        }
                        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oOo0oOoOo0Oo0Oo0O0(strO0oOoOo0oOoO0o0o0O2);
                    }
                }
                String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23746, new byte[]{71, -124, -6, 112, -70, 67, 60, -45, -65, 87, 127, 87, 115, 40, -51, -27, 113, 62, 116, 52, 25, 15, -49, -76});
                if (TextUtils.isEmpty(strO0oOoOo0oOoO0o0o0O2)) {
                    strO0oOoOo0oOoO0o0o0O2 = strOO0o0O0O0o0o0oOo0o2;
                }
                return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(strO0oOoOo0oOoO0o0o0O2);
            case 9:
                return O0O0o0oOo0oOo0O0Oo(o0o0o0oooo0ooo0ooo);
            default:
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0O0o0OoOo0oO0oO0o();
                throw null;
        }
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o Oo0Oo0o0O0Oo0O0O0o(LinkedHashMap linkedHashMap) {
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0;
        String strO0oOoOo0oOoO0o0o0O = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16495), new byte[]{123, 17, 123, 29, 123, 29, 123, 25, 123, 27, 123, 23}), linkedHashMap);
        if (TextUtils.isEmpty(strO0oOoOo0oOoO0o0o0O)) {
            strO0oOoOo0oOoO0o0o0O = o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO;
        }
        String strO0oOoOo0oOoO0o0o0O2 = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13431, new byte[]{-61, -30, -61, -10, -61, -9, -61, -21, -61, -20, -61, -15, -61, -22, -61, -7, -61, -30, -61, -9, -61, -22, -61, -20, -61, -19}), linkedHashMap);
        if (TextUtils.isEmpty(strO0oOoOo0oOoO0o0o0O2)) {
            strO0oOoOo0oOoO0o0o0O2 = o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O;
        }
        return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6575), new byte[]{-94, 112, -94, 116, -94, 96, -94, 115, -94, 106}), strO0oOoOo0oOoO0o0o0O, strO0oOoOo0oOoO0o0o0O2, null);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public List OoO0oOoO0O0Oo0oO0o() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                return Arrays.asList(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17952, new byte[]{103, 20, 125, 127, 115, 6, 90, 41})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24562), new byte[]{-90, -39, 48, -31, -66, -73, 73, -9, 12, 105, 6, 112, 3, 125, 1, -30, 0, -95, -128, 12})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22546), new byte[]{-60, 48, -49, 11, -99, 29, -99, 105, -99, 82, -99, 86, -99, 88, -99, 83})));
            case 5:
                return Arrays.asList(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1398), new byte[]{81, -37, 81, -37, 100, 11, 89, 111})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3401, new byte[]{-28, -92, -2, -50, -16, -76, -39, -102})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18326, new byte[]{49, -57, 58, -3, 104, -24, 104, -118, 104, -95, 104, -96, 104, -89, 104, -92, 104, -89})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10002, new byte[]{120, -117, 72, 104, -107, 83, 75, -91, 26, -32, 26, -125, 26, -81, 26, -81, 26, -85, 26, -87, 26, -91})));
            case 9:
                return Arrays.asList(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18603, new byte[]{101, -51, 127, -89, 113, -35, 88, -13})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14126, new byte[]{-24, 80, -7, 29, 10, -35, 4, -89, 45, -119})));
            default:
                return Arrays.asList(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9484), new byte[]{-109, -83, 83, 98, -20, 13, -111, -2})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26405), new byte[]{82, -6, 67, -73, -80, 119, -66, 13, -105, 35})));
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void cancel() {
        int i = this.o0OoO0oO0oOoO0O0oO;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0O0oO0O0oO0O0o0Oo() {
        com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = null;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                LinkedHashMap linkedHashMapOOo0oO0oOo0Oo0o0oO = ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) this.O0OoO0OoOoOo0oO0oO).oOo0oO0oOo0Oo0o0oO(oOo0OoO0O0O0Oo0oO0(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16281), new byte[]{29, -75, -114, -128, 71, 16, 35, -42, 17, -125, 8, -99, -124, 3, -62, 90, -31, 111, -16, -6})));
                return new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO(o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18422, new byte[]{-88, -34, -88, -60, -88, -61, -88, -52, -88, -64}), linkedHashMapOOo0oO0oOo0Oo0o0oO), o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12074, new byte[]{98, -99, 98, -102, 98, -124}), linkedHashMapOOo0oO0oOo0Oo0o0oO), o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14551), new byte[]{105, 25, 105, 16, 105, 5, 105, 4, 105, 17, 105, 22, 105, 23}), linkedHashMapOOo0oO0oOo0Oo0o0oO), false);
            case 5:
                LinkedHashMap linkedHashMapOO0Oo0o0oO0o0Oo0Oo = ((com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO) this.O0OoO0OoOoOo0oO0oO).oO0Oo0o0oO0o0Oo0Oo(Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19436, new byte[]{-112, -37, -112, -54, -112, -53, -112, -59, -112, -13, -112, -34, -112, -38, -112, -50, -112, -46, -112, -43})));
                String strO0oOoOo0oOoO0o0o0O = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20306), new byte[]{16, 105, 16, 111, 16, 114}), linkedHashMapOO0Oo0o0oO0o0Oo0Oo);
                com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo2 = new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO(O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5168), new byte[]{-73, -96, -73, -70, -73, -67, -73, -78, -73, -66}), linkedHashMapOO0Oo0o0oO0o0Oo0Oo), strO0oOoOo0oOoO0o0o0O, O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30805), new byte[]{-14, 10, -7, 86, 124, -22, 62, 63, 31, 71, 15, -12, -121, -84}), linkedHashMapOO0Oo0o0oO0o0Oo0Oo), false);
                com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27915), new byte[]{-53, 104, 19, 59, -98, 108, -98, 13, -98, 60, -98, 60, -98, 108, -3, -60, -7, 15});
                List listSingletonList = Collections.singletonList(new com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O(13));
                if (listSingletonList == null) {
                    listSingletonList = Collections.EMPTY_LIST;
                }
                o0o0o0oooo0ooo0ooo2.O0oOoOoO0O0O0O0o0O = listSingletonList;
                return o0o0o0oooo0ooo0ooo2;
            case 9:
                com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0OO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O(((com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) this.O0OoO0OoOoOo0oO0oO).o0OoO0oO0oOoO0O0oO);
                com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.OoOo0Oo0Oo0o0o0Oo0(o0oOoOoO0O0O0O0o0OO0o0oOoOo0oOoO0o0O);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22016), new byte[]{86, -12, 86, -27, 86, -22, 86, -12, 86, -26}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11948), new byte[]{-97, 31, -97, 25, -97, 15, -97, 24}));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25746), new byte[]{57, 106, 28, -17, 14, 35, -121, 77, 67, -12}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30636, new byte[]{54, -81, 54, -68, 54, -128, 54, -77, 54, -80, 54, -72, 54, -74, 54, -79}));
                linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8216), new byte[]{-99, 115, 78, -22, -89, 51, 83, -62}), linkedHashMap2);
                linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9633, new byte[]{-42, -93, 107, 12, -75, -39, -38, -67, -19, 2, -10, -62, 123, 4, 61, -60, 30, -78}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5342), new byte[]{-51, 46, -26, -22, -13, 54, -7, -10, -4, -121, -2, 60, 127, 102, -65, -10, -33, -90, -17, -108, 119, -111, 59, -88, -99, -92, -50, -114, -25, 42, 115, -21}));
                com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14083), new byte[]{-50, -41, -50, -54, -50, -55, -50, -52, -50, -56, -50, -128, -50, -106, -50, -105, -50, -42, -50, -43, -50, -42, -50, -37, -50, -58, -50, -36, -50, -59, -50, -98, -50, -56, -50, -37, -50, -52, -50, -62, -50, -52, -50, -45, -50, -56, -50, -40, -50, -58, -50, -56, -50, -117, -50, -57, -50, -52, -50, -49, -50, -114, -50, -42, -50, -82, -50, -79, -50, -4, -50, -23, -50, -17, -50, -14, -50, -74, -50, -4, -50, -14, -50, -32, -50, -4, -50, -9, -50, -10, -50, -67, -50, -14, -50, -1, -50, -21, -50, -21}), O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.toJson(linkedHashMap), com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.O0oOo0OoO0oOo0oOo0(o0oOoOoO0O0O0O0o0OO0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o(), null));
                int i = o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO.o0OoO0oO0oOoO0O0oO;
                if (i == 200) {
                    Map mapO0OoO0o0Oo0o0o0OoO = O0O0o0OoOo0oO0oO0o.o0OoO0o0Oo0o0o0OoO(o0o0oOoOo0oOoO0o0OO0O0o0Oo0oOoO0oOoO.o0OoO0oO0oOoO0O0oO());
                    if (TextUtils.isEmpty(O0O0o0OoOo0oO0oO0o.oO0O0O0O0oOoO0O0Oo(mapO0OoO0o0Oo0o0o0OoO.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29076), new byte[]{-86, -57, -86, -57, -86, -41, -86, -55, -86, -60, -86, -61, -86, -6, -86, -57, -86, -60, -86, -50, -86, -52}))))) {
                        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3270), new byte[]{42, 70, -27, 35, 123, 45, 123, 104, 123, 110, 123, 124, 123, 96, 123, 107, 123, 98, 123, 89, 123, 102, 123, 107, 123, 103, 123, 103, 123, 33, -8, -73, 40, -55, 34, 47, -10, 56}));
                    } else {
                        String strO0Oo0O0O0O0oO0OoOo = o0Oo0O0O0O0oO0OoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13087), new byte[]{-14, -49, -14, -49, -14, -33, -14, -63, -14, -52, -14, -53, -14, -14, -14, -49, -14, -52, -14, -58, -14, -60}), mapO0OoO0o0Oo0o0o0OoO);
                        String strO0Oo0O0O0O0oO0OoOo2 = o0Oo0O0O0O0oO0OoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15564, new byte[]{-89, 16, -89, 2, -89, 22, -89, 12, -89, 4, -89, 10, -89, 3, -89, 0, -89, 26, -89, 6, -89, 3, -89, 3, -89, 53, -89, 30, -89, 26, -89, 0, -89, 41, -89, 20, -89, 27, -89, 24, -89, 2, -89, 31, -89, 21, -89, 5, -89, 27}), mapO0OoO0o0Oo0o0o0OoO);
                        String strO0Oo0O0O0O0oO0OoOo3 = o0Oo0O0O0O0oO0OoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15575), new byte[]{119, 69, 119, 86, 119, 65, 119, 90, 119, 85, 119, 90, 119, 80, 119, 82, 119, 71, 119, 90, 119, 92, 119, 93, 119, 108, 119, 70, 119, 65, 119, 95}), mapO0OoO0o0Oo0o0o0OoO);
                        if (TextUtils.isEmpty(strO0Oo0O0O0O0oO0OoOo2)) {
                            strO0Oo0O0O0O0oO0OoOo2 = strO0Oo0O0O0O0oO0OoOo3;
                        }
                        if (TextUtils.isEmpty(strO0Oo0O0O0O0oO0OoOo) || TextUtils.isEmpty(strO0Oo0O0O0O0oO0OoOo2)) {
                            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21900, new byte[]{31, -67, -40, 48, 0, 122, 48, 3, 54, -15, -51, 70, 29, 36, 23, -62, -61, -39}));
                        } else {
                            o0o0o0oooo0ooo0ooo = new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO(strO0Oo0O0O0O0oO0OoOo, strO0Oo0O0O0O0oO0OoOo2, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-267), new byte[]{-101, 70, 71, 39, -15, 4, -109, 95, 119, -50, 112, -60, 56, 50, 28, 81, 85, -100, 101, 24, -32, 12, -90, -127}), false);
                            com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12078, new byte[]{9, -87, 35, 49, -41, 3, 107, -48, -75, -72, -38, -108, 109, 82, -43, 49, -68, 31});
                            List listSingletonList2 = Collections.singletonList(new com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O(13));
                            if (listSingletonList2 == null) {
                                listSingletonList2 = Collections.EMPTY_LIST;
                            }
                            o0o0o0oooo0ooo0ooo.O0oOoOoO0O0O0O0o0O = listSingletonList2;
                        }
                    }
                } else {
                    com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(i, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15778, new byte[]{-120, -112, -14, -63, -8, -6, 37, -49, -43, -100, 85, 121, 56, -79, -20, -126, -41, -4, 45, 86, -106, -106}));
                }
                return o0o0o0oooo0ooo0ooo;
            default:
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0o0oO0o0O0O0OoOo0();
                throw null;
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String o0Oo0o0O0o0o0o0O0o() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                break;
            case 5:
                break;
            case 9:
                break;
        }
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO();
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0OoO0o0Oo0o0o0OoO(String str, String str2) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        Object obj = this.O0OoO0OoOoOo0oO0oO;
        switch (i) {
            case 1:
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O();
                throw null;
            case 5:
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O();
                throw null;
            case 9:
                try {
                    return o0o0o0O0O0OoO0oOo0((LinkedHashMap) ((com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) obj).oO0Oo0o0oO0o0Oo0Oo(str, str2));
                } catch (Exception e) {
                    throw new IllegalStateException(e.getMessage(), e);
                }
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18288), new byte[]{126, 28, 126, 30, 126, 30, 126, 18, 126, 8, 126, 19, 126, 9}), str);
                linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4372), new byte[]{-54, -110, -54, -126, -54, -109, -54, -110, -54, -111, -54, -120, -54, -106, -54, -127}), str2);
                LinkedHashMap linkedHashMapOoOo0Oo0Oo0o0o0Oo0 = ((com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) obj).OoOo0Oo0Oo0o0o0Oo0(linkedHashMap);
                AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(21, com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0)));
                return O0OoO0o0o0oOo0oO0O(linkedHashMapOoOo0Oo0Oo0o0o0Oo0);
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO o0OoO0oO0oOoO0O0oO() {
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo;
        int i = this.o0OoO0oO0oOoO0O0oO;
        Object obj = this.O0OoO0OoOoOo0oO0oO;
        switch (i) {
            case 1:
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = (com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) obj;
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0oooOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO.oOo0Oo0oO0Oo0O0Oo0(o0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0);
                if (TextUtils.isEmpty(o0o0o0oooo0ooo0oooOOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O())) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
                }
                try {
                    if (TextUtils.isEmpty(o0o0o0oooo0ooo0oooOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO()) || !o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(o0o0o0oooo0ooo0oooOOo0Oo0oO0Oo0O0Oo0)) {
                        o0o0oOoOo0oOoO0o0O.o0O0OoO0oOo0O0o0O0(o0o0o0oooo0ooo0oooOOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O());
                        o0ooo0oo0oooo0o0oo = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
                    } else {
                        o0ooo0oo0oooo0o0oo = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
                    }
                    return o0ooo0oo0oooo0o0oo;
                } catch (Throwable unused) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
                }
            case 5:
                com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO) obj;
                if (!o0OoO0OoOoOo0oO0oO.Oo0OoO0O0o0OoO0O0o()) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
                }
                try {
                    o0OoO0OoOoOo0oO0oO.oOo0OoO0O0oO0o0oOo();
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
                } catch (Throwable unused2) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
                }
            case 9:
                com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O2 = (com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) obj;
                if (TextUtils.isEmpty(com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O(o0o0oOoOo0oOoO0o0O2.o0OoO0oO0oOoO0O0oO).O0oOoOoO0O0O0O0o0O())) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
                }
                try {
                    try {
                        o0o0oOoOo0oOoO0o0O2.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16379, new byte[0]));
                        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
                    } catch (Throwable unused3) {
                        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0OO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O(o0o0oOoOo0oOoO0o0O2.o0OoO0oO0oOoO0O0oO);
                        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.o0Oo0o0O0o0o0o0O0o(o0oOoOoO0O0O0O0o0OO0o0oOoOo0oOoO0o0O, com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.o0O0Oo0oO0o0o0oOoO(o0oOoOoO0O0O0O0o0OO0o0oOoOo0oOoO0o0O));
                        o0oOoOoO0O0O0O0o0OO0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(o0o0oOoOo0oOoO0o0O2.o0OoO0oO0oOoO0O0oO);
                        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.o0Oo0o0O0o0o0o0O0o(o0o0oOoOo0oOoO0o0O2.o0OoO0oO0oOoO0O0oO);
                        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
                    }
                } catch (Throwable unused4) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
                }
            default:
                com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) obj;
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO;
                if (o0o0o0oooo0ooo0ooo == null) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
                }
                if (TextUtils.isEmpty(com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO(o0o0o0oooo0ooo0ooo).oO0o0O0O0o0o0oOo0o())) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
                }
                try {
                    return O0O0o0OoOo0oO0oO0o.oO0O0O0O0oOoO0O0Oo(ooo0oo0oo0oo0o0oo0.oO0oO0oO0O0Oo0OoO0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13080), new byte[]{-6, -62})).get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25183), new byte[]{117, 21, 58, -39, -99, 45, 78, -36, 39, 54, 19, -52, -119, -80}))).contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26879), new byte[]{17, -93, 33, 44})) ? com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO : com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
                } catch (Throwable unused5) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
                }
        }
    }

    public com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O o0OoOo0O0o0OoOoOoO(OkHttpClient okHttpClient) {
        try {
            Response responseExecute = okHttpClient.newCall((Request) this.oOo0Oo0oO0Oo0O0Oo0).execute();
            return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O(responseExecute.code(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3383), new byte[0]), responseExecute.body() != null ? responseExecute.body().bytes() : new byte[0], responseExecute.headers().toMultimap());
        } catch (IOException unused) {
            return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O();
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void o0OoOoOo0O0OoOoOo0(boolean z) {
        int i = this.o0OoO0oO0oOoO0O0oO;
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0o0o0O0O0OoO0oOo0(LinkedHashMap linkedHashMap) {
        String strO0Oo0O0O0O0oO0OoOo = o0Oo0O0O0O0oO0OoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24475), new byte[]{-106, -105, -106, -126, -106, -128, -106, -99, -106, -99, -106, -127, -106, -103, -106, -117, -106, -97, -106, -117, -106, -107, -106, -110, -106, -108}), linkedHashMap);
        if (TextUtils.isEmpty(strO0Oo0O0O0O0oO0OoOo)) {
            strO0Oo0O0O0O0oO0OoOo = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0o0oOoOo0oOoO0o0O;
        }
        return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17469, new byte[]{61, 1, 61, 18, 61, 5, 61, 11, 61, 5, 61, 26, 61, 1}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14846, new byte[0]), strO0Oo0O0O0O0oO0OoOo, null);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ boolean o0o0o0OoOo0o0oO0oO() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                break;
            case 5:
                break;
            case 9:
                break;
        }
        return false;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0o0o0oOoO0oOo0OoO(String str) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        Object obj = this.O0OoO0OoOoOo0oO0oO;
        switch (i) {
            case 1:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25975), new byte[]{116, 27, 116, 1, 116, 6, 116, 9, 116, 5}), str);
                LinkedHashMap linkedHashMapOOo0oO0oOo0Oo0o0oO = ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) obj).oOo0oO0oOo0Oo0o0oO(linkedHashMap);
                AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(0, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO.oOo0Oo0oO0Oo0O0Oo0((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0)));
                return oO0o0O0oOoOoO0OoOo(linkedHashMapOOo0oO0oOo0Oo0o0oO);
            case 5:
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25241), new byte[]{-81, -19, -81, -32, -81, -29, -81, -26, -81, -29, -81, -18}), str);
                LinkedHashMap linkedHashMapOO0Oo0o0oO0o0Oo0Oo = ((com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO) obj).oO0Oo0o0oO0o0Oo0Oo(linkedHashMap2);
                com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0oOoOoO0O0O0O0o0O.oOoO0O0O0o0oOoOoO0((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
                return Oo0Oo0o0O0Oo0O0O0o(linkedHashMapOO0Oo0o0oO0o0Oo0Oo);
            case 9:
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0o0o0oOoO0oOo0OoO();
                throw null;
            default:
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29530), new byte[]{60, 24, 60, 2, 60, 5, 60, 10, 60, 6}), str);
                LinkedHashMap linkedHashMapOoOo0Oo0Oo0o0o0Oo0 = ((com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) obj).OoOo0Oo0Oo0o0o0Oo0(linkedHashMap3);
                AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(21, com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0)));
                return O0OoO0o0o0oOo0oO0O(linkedHashMapOoOo0Oo0Oo0o0o0Oo0);
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String o0o0oO0o0O0O0OoOo0() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                break;
            case 5:
                break;
            case 9:
                break;
        }
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O();
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        int i = this.o0OoO0oO0oOoO0O0oO;
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo
    public void oO0OoOoO0o0Oo0Oo0o(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0, int i) {
        try {
            o0oooooo0o0oooooo0.OoO0oOoO0O0Oo0oO0o((Appendable) this.oOo0Oo0oO0Oo0O0Oo0, i, (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.O0O0o0OoOo0oO0oO0o) this.O0OoO0OoOoOo0oO0oO);
        } catch (IOException e) {
            throw new com.github.catvod.spider.merge.oOo0oOo0O0oO0o0oO0.o0OoO0oO0oOoO0O0oO(e);
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public String oO0o0O0O0o0o0oOo0o() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0();
            case 5:
                return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17383), new byte[]{114, -38, 114, -57, 114, -60, 114, -63, 114, -59, 114, -115, 114, -101, 114, -102, 114, -54, 114, -38, 114, -42, 114, -105, 114, -49, 114, -54, 114, -35, 114, -49, 114, -55, 114, -115, 114, -61, 114, -49, 114, -119, 114, -44, 114, -117, 114, -58, 114, -55, 114, -55, 114, -104, 114, -54, 114, -100, 114, -52, 114, -102, 114, -99, 114, -91, 114, -11, 114, -90});
            case 9:
                return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0();
            default:
                return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22438), new byte[]{20, -40, -118, 44, -59, 88, -30, -26, -15, 56, 120, -97, -68, 125, 94, 6, -81, 109, -41, -1, -21, -85, 117, -52, -70, -64, 93, 75, 46, -123, -105, 112, 75, -52, 37, -72, 18, -122, -119, 90, -60, -55, 98, 53, -79, 79, -40, -27, 108, 46, 54, 82, -101, 119, 77, -21, 38, -21, -109, 65, -55, -98, 100, -81, -78, 67, -39, 95, 108, -76, 54, 127, -101, 81, 77, -43, -90, -114, 83, 48, 41, -6, -108, -70, 74, 3, -91, 119, 82, -20, 41, 15, -108, -34, 74, 98});
        }
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o oO0o0O0oOoOoO0OoOo(LinkedHashMap linkedHashMap) {
        String strO0Oo0o0o0oO0OoOoOo = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11942), new byte[]{-125, 5, -125, 17, -125, 16, -125, 12, -125, 11, -125, 22, -125, 13, -125, 30, -125, 5, -125, 16, -125, 13, -125, 11, -125, 10}), linkedHashMap);
        if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo)) {
            strO0Oo0o0o0oO0OoOoOo = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0o0oOoOo0oOoO0o0O;
        }
        return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6625, new byte[]{-40, 96, -40, 108, -40, 106}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22025), new byte[0]), strO0Oo0o0o0oO0OoOoOo, null);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ boolean oO0o0o0O0O0oOoOo0o() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                break;
            case 5:
                break;
            case 9:
                break;
        }
        return false;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void oO0oO0oOo0oO0oO0Oo() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        Object obj = this.O0OoO0OoOoOo0oO0oO;
        switch (i) {
            case 1:
                com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = (com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) obj;
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = o0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0;
                if (o0o0o0oooo0ooo0ooo != null) {
                    o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32048), new byte[0]);
                    o0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7665, new byte[0]);
                }
                File fileO0OoO0oO0oOoO0O0oO = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO.o0OoO0oO0oOoO0O0oO();
                if (fileO0OoO0oO0oOoO0O0oO.exists()) {
                    oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(fileO0OoO0oO0oOoO0O0oO);
                    break;
                }
                break;
            case 5:
                break;
            case 9:
                com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O2 = (com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) obj;
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo2 = o0o0oOoOo0oOoO0o0O2.o0OoO0oO0oOoO0O0oO;
                if (o0o0o0oooo0ooo0ooo2 != null) {
                    o0o0o0oooo0ooo0ooo2.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16381), new byte[0]);
                    o0o0oOoOo0oOoO0o0O2.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18894, new byte[0]);
                }
                File fileO0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0OoO0OoOoOo0oO0oO();
                if (fileO0OoO0OoOoOo0oO0oO.exists()) {
                    oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(fileO0OoO0OoOoOo0oO0oO);
                }
                File fileOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0();
                if (fileOOo0Oo0oO0Oo0O0Oo0.exists()) {
                    oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(fileOOo0Oo0oO0Oo0O0Oo0);
                    break;
                }
                break;
            default:
                com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) obj;
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo3 = ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO;
                if (o0o0o0oooo0ooo0ooo3 != null) {
                    o0o0o0oooo0ooo0ooo3.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6192), new byte[0]);
                    ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3050), new byte[0]);
                }
                File fileOOo0Oo0oO0Oo0O0Oo02 = com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0();
                if (fileOOo0Oo0oO0Oo0O0Oo02.exists()) {
                    oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(fileOOo0Oo0oO0Oo0O0Oo02);
                    break;
                }
                break;
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public String oOo0Oo0oO0Oo0O0Oo0() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO.oOo0Oo0oO0Oo0O0Oo0((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0oOoOoO0O0O0O0o0O();
            case 5:
                return ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0OoO0OoOoOo0oO0oO;
            case 9:
                return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2043, new byte[0]);
            default:
                return com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0o0oOoOo0oOoO0o0O();
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo oOoO0O0O0o0oOoOoO0() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10962), new byte[]{94, 22, -81, 87, -41, -12}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8963), new byte[]{86, -25, -78, 32, -114, 73, -74, 0}), -34304, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21093, new byte[]{16, -27, 11, 26, -7, -7, 13, 46, -23, -18, -19, 108, -60, 65, -2, -84, -60, 21}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25552, new byte[]{81, 124, -107, -12, -81, -93, 76, -76, -88, 115, -108, 26, -84, 83, -38, -85, -38, -54, -38, -5, -38, -5, -38, -85, -72, -32, -94, -118}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3795), new byte[]{79, 6, 39, -58, -109, -65, -55, -113, 100, -101}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29707, new byte[]{-16, -120, -12, -20, 42, 26, 123, 95, 123, 11, 123, 16, 123, 20, 123, 26, 123, 17}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14007, new byte[]{-42, 47, 8, -1}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10007), new byte[]{68, 95, 119, -51}));
            case 5:
                return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6208, new byte[]{-127, -99, -127, -103, -127, -115, -127, -98, -127, -121}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22979), new byte[]{99, -43, 99, -43, 69, -68, 76, 53}), -11890462, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2779), new byte[]{-50, -91, -78, -96, -13, -67, -111, -110, 61, 109, 68, 81, 70, 64, 105, 51, -39, 74}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7098, new byte[]{-39, 4, 102, 6, -31, -108, -109, 102, 60, 23, 50, -73, 25, 10, 12, -11, -122, 2, 67, 9, -61, -1, -88, -53}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8293, new byte[]{120, 78, 124, 42, -94, -36, -88, 53, -106, -51, -13, -103, -13, -6, -13, -42, -13, -42, -13, -46, -13, -48, -13, -36}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12676, new byte[]{32, -2, -27, -37, -45, 87, 124, -49}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14575, new byte[]{-49, 66, 18, 5, 126, 88, 106, -50}));
            case 9:
                return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8760, new byte[]{76, 108, 38, 112, 19, 99, 9, -17, -124, -89, 66, 25, -95, 81}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27707, new byte[]{82, 54, -107, -70, 124, 46, 117, -89}), -12940289, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14960, new byte[]{82, 32, 73, -33, -69, 60, -120, -99, 79, 22, -81, -87, -122, -124, -68, 105, -122, -48}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12934, new byte[]{-74, -57, 114, 78, 72, 26, 108, 122, -85, -15, 61, 116, 61, 70, 61, 71, 102, -76, 95, 41, 94, -78, 90, 120}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5212), new byte[0]), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22256, new byte[]{-41, -59, -46, -75, -26, 123}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23869), new byte[]{88, -106, 73, -37, -70, 27}));
            default:
                return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18303, new byte[]{-71, -4, -36, -43, 110, 74, 55, 73, -101, -3, 77, -96}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26634), new byte[]{55, 97, 1, 4, -25, 71, -94, 51}), -14774017, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26937, new byte[]{-119, -128, -110, 126, 96, -98, -110, 79, 80, -33, 116, 12, 93, 34, 103, -50, 93, 120}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24896), new byte[]{105, -39, -83, 80, -105, 4, 114, 21, -80, -126, -84, -70, -108, -16, -30, 9, -30, 103, -30, 87, -30, 84, -30, 5, -128, 73, -102, 34}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14807, new byte[]{-82, -77, -41, 28, 107, -46, -75, -71, 90, -128}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31422, new byte[]{-108, 32, -112, 68, 78, -78, -113, -17, 77, 127, 31, -9, 31, -125, 31, -72, 31, -68, 31, -78, 31, -71}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17322), new byte[]{112, -23, -18, 107, -105, 95}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4438), new byte[]{-36, 40, -51, 100, 62, -89}));
        }
    }

    private final /* synthetic */ void O0oOo0OoO0oOo0oOo0() {
    }

    private final /* synthetic */ void Oo0O0o0oO0o0oOoOo0() {
    }

    private final /* synthetic */ void OoO0O0O0O0Oo0oO0O0() {
    }

    private final void OoO0oO0O0oO0O0oO0o() {
    }

    private final /* synthetic */ void o0O0OoO0oOo0O0o0O0() {
    }

    private final /* synthetic */ void o0o0oO0O0OoO0o0OoO() {
    }

    private final void o0oO0oO0O0oO0O0O0o() {
    }

    private final /* synthetic */ void oO0oO0oO0O0Oo0OoO0() {
    }

    private final /* synthetic */ void oOo0oO0oOo0Oo0o0oO() {
    }

    private final /* synthetic */ void O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
    }

    private final /* synthetic */ void O0OoO0oO0oO0o0o0o0(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
    }

    private final /* synthetic */ void O0OoOo0OoOoO0oO0Oo(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
    }

    private final /* synthetic */ void Oo0O0O0oOo0O0OoO0o(boolean z) {
    }

    private final /* synthetic */ void Oo0Oo0o0oOoO0O0o0o(boolean z) {
    }

    private final /* synthetic */ void Oo0OoOo0OoO0O0Oo0o(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
    }

    private final /* synthetic */ void OoO0OoOoOo0o0oO0O0(boolean z) {
    }

    private final /* synthetic */ void o0O0Oo0oO0o0o0oOoO(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
    }

    private final /* synthetic */ void o0O0oOo0o0OoOo0o0o(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
    }

    private final /* synthetic */ void o0oOoO0O0oOoO0O0Oo(boolean z) {
    }

    public o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        this.o0OoO0oO0oOoO0O0oO = 6;
        this.O0OoO0OoOoOo0oO0oO = new LinkedHashMap();
        this.oOo0Oo0oO0Oo0O0Oo0 = o0O0o0OoOo0oO0oO0o;
    }

    public /* synthetic */ o0OoO0oO0oOoO0O0oO(Object obj, Serializable serializable, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = obj;
        this.O0OoO0OoOoOo0oO0oO = serializable;
    }

    public o0OoO0oO0oOoO0O0oO(String str, String str2, String str3, byte[] bArr, Map map) {
        RequestBody requestBodyBuild;
        this.o0OoO0oO0oOoO0O0oO = 8;
        this.O0OoO0OoOoOo0oO0oO = str2;
        Request.Builder builder = new Request.Builder();
        str.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21001), new byte[]{-65, 56, -65, 59, -65, 41}));
        if (str.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1752), new byte[]{78, 8, -89, 99, -45, -59, -23, -97}))) {
            if (bArr != null) {
                String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25523), new byte[]{25, -18, -116, -73, 70, 19, 35, 93, 17, -15, -120, -81, 68, 7, 34, 71, 17, 112, 8, -29, 4, 40, -126, 12, 65, 126, -96, -21, -48, 48, -24, 71, -12, 101, -6, 37, -3, 119, -2, -10, 127, 51, -65, -59, -33, -79, 111, -123});
                if (map != null) {
                    if (map.containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15232), new byte[]{56, -103, 56, -76, 56, -74, 56, -83, 56, -69, 56, -79, 56, -88, 56, -16, 56, -122, 56, -86, 56, -96, 56, -76}))) {
                        strOO0o0O0O0o0o0oOo0o = (String) map.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9659, new byte[]{76, -114, -90, 9, 83, 93, 41, -19, 20, -87, 10, 8, 5, 71, 2, -76, 1, 24, 0, -33, 0, 35, -128, 76}));
                    }
                }
                requestBodyBuild = RequestBody.create(MediaType.get(strOO0o0O0O0o0o0oOo0o), bArr);
            } else if (!TextUtils.isEmpty(str3)) {
                String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10780), new byte[]{-5, -78, -5, -93, -5, -93, -5, -65, -5, -70, -5, -80, -5, -78, -5, -89, -5, -70, -5, -68, -5, -67, -5, -4, -5, -71, -5, -96, -5, -68, -5, -67, -5, -24, -5, -13, -5, -80, -5, -69, -5, -78, -5, -95, -5, -96, -5, -74, -5, -89, -5, -18, -5, -90, -5, -89, -5, -75, -5, -2, -5, -21});
                if (map != null) {
                    if (map.containsKey(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17834, new byte[]{-19, -26, -10, -67, 123, 7, -67, -64, 94, -65, -81, 3, 87, -62, 43, -10, 21, -71, 10, -113, 5, 11, -126, -40}))) {
                        strOO0o0o0O0O0oOoOo0o = (String) map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4350), new byte[]{13, 3, 13, 47, 13, 46, 13, 52, 13, 37, 13, 46, 13, 52, 13, 109, 13, 20, 13, 57, 13, 48, 13, 37}));
                    }
                }
                requestBodyBuild = RequestBody.create(MediaType.get(strOO0o0o0O0O0oOoOo0o), str3);
            } else {
                requestBodyBuild = new FormBody.Builder().build();
            }
            builder.post(requestBodyBuild);
        }
        if (map != null) {
            for (String str4 : map.keySet()) {
                builder.addHeader(str4, (String) map.get(str4));
            }
        }
        this.oOo0Oo0oO0Oo0O0Oo0 = builder.url((String) this.O0OoO0OoOoOo0oO0oO).build();
    }

    public o0OoO0oO0oOoO0O0oO(String str, LinkedHashMap linkedHashMap) {
        this.o0OoO0oO0oOoO0O0oO = 7;
        this.O0OoO0OoOoOo0oO0oO = str;
        this.oOo0Oo0oO0Oo0O0Oo0 = new LinkedHashMap(linkedHashMap);
    }

    public o0OoO0oO0oOoO0O0oO(Appendable appendable, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        this.o0OoO0oO0oOoO0O0oO = 11;
        this.oOo0Oo0oO0Oo0O0Oo0 = appendable;
        this.O0OoO0OoOoOo0oO0oO = o0O0o0OoOo0oO0oO0o;
        o0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0();
    }
}
