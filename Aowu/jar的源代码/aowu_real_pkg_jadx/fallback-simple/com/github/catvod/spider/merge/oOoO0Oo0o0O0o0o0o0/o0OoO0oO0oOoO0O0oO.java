package com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0;

import android.content.ContentValues;
import android.database.Cursor;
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
import java.util.Iterator;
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

    public o0OoO0oO0oOoO0O0oO(int r4) {
        this.o0OoO0oO0oOoO0O0oO = r4;
        switch(r4) {
            case 1: goto L28;
            case 4: goto L23;
            case 5: goto L21;
            case 9: goto L19;
            case 10: goto L17;
            default: goto L30;
        };
    L17:
        com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0 r42 = com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23835);
        String r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{-108, 66, -108, 65, -108, 72, -108, 0, -108, 22, -108, 24});
        this.oOo0Oo0oO0Oo0O0Oo0 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) r42.o0OoO0oO0oOoO0O0oO).Oo0OoO0O0o0OoO0O0o(r0);
        this.O0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) r42.oO0O0O0O0oOoO0O0Oo;
        return;
    L19:
        com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0 r43 = com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25165);
        String r02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{29, 115, 29, 97, 29, 117, 29, 122, 29, 115, 29, 109, 29, 117});
        this.oOo0Oo0oO0Oo0O0Oo0 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) r43.o0OoO0oO0oOoO0O0oO).Oo0OoO0O0o0OoO0O0o(r02);
        this.O0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) r43.O0O0o0OoOo0oO0oO0o;
        return;
    L21:
        com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0 r44 = com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
        int r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25345);
        String r03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r13, new byte[]{-98, 100, -98, 97, -98, 118, -98, 100, -98, 122});
        this.oOo0Oo0oO0Oo0O0Oo0 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) r44.o0OoO0oO0oOoO0O0oO).Oo0OoO0O0o0OoO0O0o(r03);
        this.O0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO) r44.O0OoO0OoOoOo0oO0oO;
        return;
    L23:
        File r45 = new File(System.getProperty("java.io.tmpdir"));
        this.oOo0Oo0oO0Oo0O0Oo0 = r45;
        if (r45.exists() == true) goto L26;
        r45.mkdirs();
    L26:
        this.O0OoO0OoOoOo0oO0oO = new ArrayList();
        return;
    L28:
        com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0 r46 = com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5523;
        String r04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{48, 10, 48, 6, 48, 0});
        this.oOo0Oo0oO0Oo0O0Oo0 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) r46.o0OoO0oO0oOoO0O0oO).Oo0OoO0O0o0OoO0O0o(r04);
        this.O0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) r46.o0OoO0o0Oo0o0o0OoO;
        return;
    L30:
        int r05 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27238);     // Catch: Exception -> L8
        this.O0OoO0OoOoOo0oO0oO = oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r05, new byte[]{-54, 9, 101, 87, 50, -17, 25, 44, -116, -60, 70, 50, -93, 90, -47, -15, -24, -107, -12, 4, -6, 93, -3, 110, 126, -7, 63, 104, -97, -57, 79, -77})).getAbsolutePath();     // Catch: Exception -> L8
        StringBuilder r06 = new StringBuilder();     // Catch: Exception -> L8
        r06.append((String) this.O0OoO0OoOoOo0oO0oO);     // Catch: Exception -> L8
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19419;     // Catch: Exception -> L8
        r06.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-101, -66, -51, -93, 102, -117, 51, 7, -103, -53, -52, -78, 102, 15, -77, 91}));     // Catch: Exception -> L8
        File r47 = new File(r06.toString());     // Catch: Exception -> L8
        if (r47.exists() == false) goto L10;
        r47.delete();     // Catch: Exception -> L8
    L10:
        SQLiteDatabase r48 = SQLiteDatabase.openDatabase((String) this.O0OoO0OoOoOo0oO0oO, null, 268435456);     // Catch: Exception -> L8
        this.oOo0Oo0oO0Oo0O0Oo0 = r48;     // Catch: Exception -> L8
        if (r48 == null) goto L32;
        int r07 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();     // Catch: Exception -> L8
        StringBuilder r15 = new StringBuilder(111);     // Catch: Exception -> L8
        r15.append("\ue268\uf147磏밄并꽔\ud7a8\ueb90\uf5a3荒紴㻹齾俦➑Ꮛ覻쒵戩ㄞ飚찗\ue66e\uf340利粗빂\udf52濹랯宎ⶖᛙ譔얜\ue2b4\uf10a磎뱹帍⽂韎䮝▶鋑䤨⓮鈗䥢ⓖሙॼ蒲䈂Ⅱ\u10cbࡥЄȰſå耮䁔⁵ဪ蠤쑖扄녘壔ⱬᘀ譳䗺ꊡ턃\ue8c5琽멈\udd49\ueeea眱㮂鶘캦朠㏿ᦚ貫옥\ue317\uf1bd\uf8ab簟빃彰\u2ffeឣ讐䖮⊙ᄈ袞쐖\ue261煃㣎ᰂ\u0e67蝃쎡");     // Catch: Exception -> L8
        int r08 = r07 ^ (-31357);     // Catch: Exception -> L8
        r48.execSQL(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(r08, r15.toString()));     // Catch: Exception -> L8
        SQLiteDatabase r49 = (SQLiteDatabase) this.oOo0Oo0oO0Oo0O0Oo0;     // Catch: Exception -> L8
        int r16 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7729);     // Catch: Exception -> L8
        r49.execSQL(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r16, new byte[]{-91, 112, 82, -53, 41, 9, 20, -25, 10, 7, -123, 108, -62, -76, -31, 3, -16, -21, -8, 22, 124, 108, -66, 76, -33, 42, -17, -52, 119, -124, 59, -63, 29, -66, -114, -73, 71, 40, -93, -98, -47, -102, -24, -73, 116, 62, -70, 104, -35, 73, -18, -35, 119, 103, 59, -54, 29, -75, -114, -112, 71, 43, 35, -33, 17, -91, -120, -98, -60, 30, -30, 73, -15, 120, -8, -3, 124, 24, 62, 66, 31, 101, -113, -88, -57, -117, -29, -84, -15, -47, 120, -101, 60, 29, -98, 93, -49, 119, -25, -22, -13, -17, 121, -122, 60, -119, 30, 8, 15, 85, -121, -20, 67, -86, -95, -108, -48, -84, 104, 24, -76, 72, -38, 55}));     // Catch: Exception -> L8
        return;
    L32:
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    private final com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0 O0O0o0oOo0oOo0O0Oo(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO r11) {
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O r0 = (com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) this.O0OoO0OoOoOo0oO0oO;
        if (r11 != null) goto L5;
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 15328;
        String r112 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[0]);
    L6:
        r0.getClass();
        if (TextUtils.isEmpty(r112) == true) goto L77;
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O r22 = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O(r0.o0OoO0oO0oOoO0O0oO);
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.OoOo0Oo0Oo0o0o0Oo0(r22);
        LinkedHashMap r3 = new LinkedHashMap();
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18271;
        String r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{-32, 42, -32, 63, -32, 44, -32, 35, -32, 57, -32, 18, -32, 57, -32, 52, -32, 61, -32, 40});
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11039;
        r3.put(r4, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{12, -96, 12, -89, 12, -69, 12, -17, 12, -68, 12, -80, 12, -95, 12, -77, 12, -17, 12, -91, 12, -76, 12, -89, 12, -76, 12, -72, 12, -90, 12, -17, 12, -70, 12, -76, 12, -96, 12, -95, 12, -67, 12, -17, 12, -78, 12, -89, 12, -76, 12, -69, 12, -95, 12, -8, 12, -95, 12, -84, 12, -91, 12, -80, 12, -17, 12, -79, 12, -80, 12, -93, 12, -68, 12, -74, 12, -80, 12, -118, 12, -74, 12, -70, 12, -79, 12, -80}));
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28285);
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r42, new byte[]{107, 23, 107, 23, 107, 7, 107, 25, 107, 20, 107, 19, 107, 42, 107, 23, 107, 20, 107, 30, 107, 28}), r112);
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-175);
        String r43 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{-76, 1, -38, 93, 109, 113, -74, -23, 91, 40, -83, -41, 86, -114, -85, 1, 85, -48});
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28707);
        r3.put(r43, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r62, new byte[]{-55, 112, -55, 93, -55, 118, -55, 77, -55, 70, -55, 66, -55, 68, -55, 122, -55, 114, -55, 106, -55, 121, -55, 75, -55, 69, -55, 108, -55, 74, -55, 74}));
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29849;
        String r44 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{69, -64, 69, -50, 69, -56, 69, -59, 69, -55, 69, -46, 69, -6, 69, -41, 69, -50, 69, -55, 69, -37, 69, -51, 69, -37});
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29542;
        r3.put(r44, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r63, new byte[]{-68, 21, -68, 28, -68, 16, -68, 54, -68, 39, -68, 99, -68, 28, -68, 18, -68, 30, -68, 60, -68, 26, -68, 54, -68, 106, -68, 19, -68, 4, -68, 47, -68, 10, -68, 23, -68, 21, -68, 37, -68, 48, -68, 33}));
        int r54 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8724;
        com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O r32 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r54, new byte[]{9, -21, 9, -10, 9, -11, 9, -16, 9, -12, 9, -68, 9, -86, 9, -85, 9, -22, 9, -23, 9, -22, 9, -25, 9, -6, 9, -32, 9, -7, 9, -94, 9, -12, 9, -25, 9, -16, 9, -2, 9, -16, 9, -17, 9, -12, 9, -28, 9, -6, 9, -12, 9, -73, 9, -5, 9, -16, 9, -13, 9, -78, 9, -22, 9, -110, 9, -115, 9, -64, 9, -43, 9, -45, 9, -50, 9, -118, 9, -48, 9, -60, 9, -63, 9, -52, 9, -58}), O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.toJson(r3), com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.O0oOo0OoO0oOo0oOo0(r22.O0O0o0OoOo0oO0oO0o(), null));
        int r45 = r32.o0OoO0oO0oOoO0O0oO;
        Map r33 = O0O0o0OoOo0oO0oO0o.o0OoO0o0Oo0o0o0OoO(r32.o0OoO0oO0oOoO0O0oO());
        if (r45 != 200) goto L11;
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.o0Oo0o0O0o0o0o0O0o(r22, r33);
        int r34 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 994;
        r22.oO0o0O0oOoOoO0OoOo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r34, new byte[]{6, -73, 3, 0, 1, -18, 0, -87, -128, 30}));
        r22.o0OoO0oO0oOoO0O0oO(r0.o0OoO0oO0oOoO0O0oO);
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.o0Oo0o0O0o0o0o0O0o(r0.o0OoO0oO0oOoO0O0oO);
        r0.OoO0OoOoOo0o0oO0O0(false);
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9521);
        LinkedHashMap r02 = r0.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r23, new byte[]{-23, -32, 38, -123, -50, -48, -25, -1, -38, -67, -22, 51}));
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24388;
        String r12 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-50, 21, -50, 18, -50, 7, -50, 18, -50, 19, -50, 21});
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27527);
        r02.put(r12, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r35, new byte[]{41, -34, -108, -127, 74, 41, -91, 117, 82, -48, 41, 30, 20, -21, 10, 22, -123, 109}));
    L44:
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17502);
        String r14 = o0Oo0O0O0O0oO0OoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{25, 58, 25, 61, 25, 40, 25, 61, 25, 60, 25, 58}), r02);
        int r36 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4793);
        String r24 = o0Oo0O0O0O0oO0OoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r36, new byte[]{-123, 108, -123, 100, -123, 114, -123, 114, -123, 96, -123, 102, -123, 100}), r02);
        int r46 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9509;
        if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r46, new byte[]{118, -80, 118, -68, 118, -67, 118, -75, 118, -70, 118, -95, 118, -66, 118, -74, 118, -73}).equalsIgnoreCase(r14) == false) goto L51;
        int r113 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14803;
        String r114 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r113, new byte[]{-41, 117, 24, 17, -28, 87, -2, 61, -16, 71, -39, 105, -28, 44, -44, -93});
        if (TextUtils.isEmpty(r24) == false) goto L50;
        r24 = r114;
    L50:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oO0O0Oo0OoO0(r24, o0o0o0O0O0OoO0oOo0(r02));
    L51:
        int r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22944);
        if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, new byte[]{-128, -11, -128, -24, -128, -32, -128, -7, -128, -30, -128, -11, -128, -12}).equalsIgnoreCase(r14) == false) goto L58;
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3005;
        String r115 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r04, new byte[]{-109, 108, -112, 4, -113, 121, 38, 78, 50, 25, 57, -16, -48, 123, 28, 76, -103, -22, -128, 94, 99, 58, 114, -82});
        if (TextUtils.isEmpty(r24) == false) goto L57;
        r24 = r115;
    L57:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(r24);
    L58:
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25554;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r37, new byte[]{-60, -107, -60, -124, -60, -123, -60, -117, -60, -116, -60, -122, -60, -124}).equalsIgnoreCase(r14) == false) goto L65;
        int r05 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31396);
        String r116 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r05, new byte[]{89, -20, 96, 100, -7, 6, -65, -113, 43, -74, -88, 78, 99, -76, 23, -128, -35, 71});
        if (TextUtils.isEmpty(r24) == false) goto L64;
        r24 = r116;
    L64:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oOo0oOoOo0Oo0Oo0O0(r24);
    L65:
        int r06 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13569;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r06, new byte[]{52, -17, 52, -8, 52, -13, 52, -17, 52, -11, 52, -13, 52, -7}).equalsIgnoreCase(r14) == false) goto L72;
        int r07 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18867);
        String r117 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r07, new byte[]{-9, -20, -103, -41, 0, -95, -42, -41});
        if (TextUtils.isEmpty(r24) == false) goto L71;
        r24 = r117;
    L71:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.O0oOoOo0oOoO0o0o0O(r24);
    L72:
        int r08 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21749);
        String r118 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r08, new byte[]{10, -120, -51, 4, 57, -86, 35, -64, 45, -70, 4, -108, 2, -16, -42, -28});
        if (TextUtils.isEmpty(r24) == false) goto L76;
        r24 = r118;
    L76:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oOo0OoO0O0oO0o0oOo(r24);
    L11:
        String r09 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.OoO0oO0O0oO0O0oO0o(new byte[]{54, -98, 54, -120, 54, -117, 54, -105, 54, -115}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19391, r33);
        int r55 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2702);
        Iterator r25 = O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(r33.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r55, new byte[]{-9, 96, -9, 97, -9, 112, -9, 101, -9, 109, -9, 104, -9, 119}))).iterator();
    L13:
        if (r25.hasNext() == false) goto L17;
        Map r56 = (Map) r25.next();
        String r57 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.OoO0O0Oo0o0OoOoO0O(new byte[]{-113, 110, -57, -28, -29, -77, 113, -109, -72, -111, -36, 31, 110, 89}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-12302), r56);
        if (TextUtils.isEmpty(r57) == true) goto L13;
    L18:
        LinkedHashMap r26 = new LinkedHashMap();
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21683;
        String r38 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r8, new byte[]{124, 91, 62, 115, 31, 97, 15, -20, 7, -86, -125, -124});
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12200);
        r26.put(r38, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r9, new byte[0]));
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8628;
        String r39 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r82, new byte[]{65, -81, 32, -110, -112, 7, 72, 81, -92, 115, 82, 124, 41, 110, 20, -7, -118, 32, -59, 84, -30, -7, 113, 39, -72, -54});
        int r83 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13361);
        r26.put(r39, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r83, new byte[0]));
        int r310 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1178);
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r310, new byte[]{-127, 28, 64, -53, -96, 43, -48, 71, 104, 120, 52, 121, 26, 108, 13, 120, 6, -32, -125, 52, 65, -55, -96, -65, 80, 6, 40, 107, 20, 106, -118, 104, -59, 104, -30, -25, -15, 40, -8, -50, -4, 55}).equals(r09) == false) goto L25;
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29154);
        String r010 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r15, new byte[]{84, -19, 84, -22, 84, -1, 84, -22, 84, -21, 84, -19});
        int r311 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19896);
        r26.put(r010, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r311, new byte[]{-34, -88, -34, -65, -34, -76, -34, -88, -34, -78, -34, -76, -34, -66}));
        int r16 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3331;
        String r011 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r16, new byte[]{-32, -44, -16, 57, 120, 93, -68, 100, 94, 106, 47, 98, 23, -25});
        if (TextUtils.isEmpty(r57) == false) goto L23;
        int r312 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2467;
        r57 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r312, new byte[]{53, -92, 49, 111, 24, 1});
    L23:
        r26.put(r011, r57);
    L24:
        r02 = r26;
        goto L44
    L25:
        int r313 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10297;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r313, new byte[]{89, -55, 89, -41, 89, -41, 89, -50, 89, -31, 89, -37, 89, -45, 89, -54, 89, -36}).equals(r09) == false) goto L31;
        int r17 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3342);
        String r012 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r17, new byte[]{-111, -51, -56, -85, -28, 14, 114, 67, -71, 110, 92, -2});
        int r314 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27031);
        r26.put(r012, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r314, new byte[]{-72, -64, 92, 10, 46, 108, -105, 70, 75, -64, 37, -118, -110, -91}));
        int r18 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10120);
        String r013 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r18, new byte[]{-44, 118, -44, 127, -44, 106, -44, 107, -44, 126, -44, 121, -44, 120});
        if (TextUtils.isEmpty(r57) == false) goto L30;
        int r315 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32740;
        r57 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r315, new byte[]{53, 79, 37, 81, 127, -73, 6, 26, -64, 62});
    L30:
        r26.put(r013, r57);
        goto L24
    L31:
        int r19 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8855);
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r19, new byte[]{-13, 101, -13, 121, -13, 114, -13, 106, -13, 118, -13, 96, -13, 98, -13, 88, -13, 124, -13, 102, -13, 97, -13, 110, -13, 98}).equals(r09) == true) goto L40;
        int r316 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-32577);
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r316, new byte[]{2, 12, 2, 15, 2, 12, 2, 11, 2, 26, 2, 27, 2, 52, 2, 14, 2, 0, 2, 10, 2, 14, 2, 3, 2, 5}).equals(r09) == true) goto L40;
        int r110 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27453);
        String r014 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r110, new byte[]{-12, 5, -12, 2, -12, 23, -12, 2, -12, 3, -12, 5});
        int r317 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23568);
        r26.put(r014, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r317, new byte[]{-65, 34, -65, 36, -65, 47, -65, 43, -65, 37, -65, 37}));
        int r015 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32756;
        String r016 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r015, new byte[]{-114, -6, -114, -14, -114, -28, -114, -28, -114, -10, -114, -16, -114, -14});
        if (TextUtils.isEmpty(r57) == false) goto L39;
        StringBuilder r111 = new StringBuilder();
        int r318 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14566);
        r111.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r318, new byte[]{50, 54, -81, -110, 110, -92, -45, 58, 31, 6, 46, 62, 81, -73, -88, -26}));
        r111.append(r45);
        r57 = r111.toString();
    L39:
        r26.put(r016, r57);
    L40:
        int r119 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19911);
        String r017 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r119, new byte[]{38, -78, 38, -75, 38, -96, 38, -75, 38, -76, 38, -78});
        int r319 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14367);
        r26.put(r017, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r319, new byte[]{-7, -8, -7, -28, -7, -17, -7, -9, -7, -21, -7, -3, -7, -1}));
        int r120 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7118;
        String r018 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r120, new byte[]{38, -92, 19, 1, 9, -63, -124, -86, 66, 13, -95, 81, 80, -2});
        if (TextUtils.isEmpty(r57) == false) goto L43;
        int r320 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19719;
        r57 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r320, new byte[]{14, -62, 62, -69, 56, 77, 29, -65, -49, -115, 39, 84});
    L43:
        r26.put(r018, r57);
        goto L24
    L17:
        r57 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0oOoO0O0Oo0OoOo0o(new byte[]{-81, -47, -81, -58, -81, -58, -81, -37, -81, -58, -81, -21, -81, -48, -81, -47, -81, -57, -81, -41, -81, -58, -81, -35, -81, -60, -81, -64, -81, -35, -81, -37, -81, -38}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21134), r33);
        goto L18
    L77:
        int r1110 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22;
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1110, new byte[]{34, 119, 39, -78, -110, 67, -112, -109, -113, 50, 52, -125, -74, 17, 80, -21, 84, 43, 80, -111}));
        return null;
    L5:
        r112 = r11.o0OoO0oO0oOoO0O0oO;
        goto L6
    }

    public static String O0oOoOo0oOoO0o0o0O(String r1, LinkedHashMap r2) {
        if (r2.containsKey(r1) == true) goto L5;
    L9:
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32594;
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[0]);
    L5:
        if (r2.get(r1) == null) goto L9;
        return String.valueOf(r2.get(r1));
    }

    public static String Oo0O0O0o0oOoO0o0Oo(String r0, String r1) {
        o0o0o0o0o0oOoOoOo0();
        String r02 = OoO0O0OoOo0oOoO0Oo(r0);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return r1;
    }

    public static synchronized void Oo0OoO0O0o0OoO0O0o(String r1) {
        monitor-enter(o0OoO0oO0oOoO0O0oO.class);
        o0Oo0oOo0o0o0oOo0O(r1);     // Catch: Throwable -> L7
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static LinkedHashMap Oo0o0oOo0oOoOo0O0o(String r3) {
        LinkedHashMap r0 = new LinkedHashMap();
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21162;
        r0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{5, -88, 5, -92, 5, -82, 5, -70}), r3);
        return r0;
    }

    public static synchronized void OoO0O0Oo0o0OoOoO0O() {
        monitor-enter(o0OoO0oO0oOoO0O0oO.class);
    L10:
        th = move-exception;
        throw th;
    L25:
        if (((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0) != null) goto L27;
    L19:
        O0o0oOoOo0oOoO0o0O = null;     // Catch: Throwable -> L10
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return;
    L27:
        ((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0).close();     // Catch: Throwable -> L12 Exception -> L14
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13961;     // Catch: Throwable -> L12 Exception -> L14
        SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{39, 115, 39, 87, 39, 65, 39, 85, 39, 81, 39, 83, 39, 66, 39, 85, 39, 124, 39, 95, 39, 94, 39, 84, 39, 94, 39, 26, 66, 73, 68, 86, 121, -76, 122, -44, 118, 86, -78, -55}));     // Catch: Throwable -> L12 Exception -> L14
    L8:
        o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0 = null;     // Catch: Throwable -> L10
    L14:
        e = move-exception;
        StringBuilder r32 = new StringBuilder();     // Catch: Throwable -> L12
        int r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29448;     // Catch: Throwable -> L12
        r32.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{49, 78, -11, -47, 5, 79, 3, 80, 62, -86, 5, -50, 49, -63, -11, 35, 96, 15, 96, 20}));     // Catch: Throwable -> L12
        r32.append(e.getMessage());     // Catch: Throwable -> L12
        SpiderDebug.log(r32.toString());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0 = null;     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    }

    public static synchronized String OoO0O0OoOo0oOoO0Oo(String r11) {
        monitor-enter(o0OoO0oO0oOoO0O0oO.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0) == null) goto L37;
        if (r11 == null) goto L37;
        o0Oo0oO0o0oO0OoO0o();     // Catch: Throwable -> L18
        SQLiteDatabase r3 = (SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0;     // Catch: Throwable -> L18 Exception -> L20
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25763);     // Catch: Throwable -> L18 Exception -> L20
        String r42 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{10, 99, 5, 97, 2, -29, 1, 40, 0, -59});     // Catch: Throwable -> L18 Exception -> L20
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8013;     // Catch: Throwable -> L18 Exception -> L20
        String r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-122, -126, -122, -41, -122, -61, -122, -49, -122, -47, -122, -64, -122, -124});     // Catch: Throwable -> L18 Exception -> L20
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 697;     // Catch: Throwable -> L18 Exception -> L20
        String[] r52 = {r0, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{115, 10, 115, 22, 115, 29, 115, 5, 115, 25, 115, 15, 115, 26, 115, 55, 115, 6, 115, 18})};     // Catch: Throwable -> L18 Exception -> L20
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26084;     // Catch: Throwable -> L18 Exception -> L20
        Cursor r32 = r3.query(r42, r52, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[]{-76, -111, -76, -40, -76, -42, -76, -54, -76, -111, -76, -109, -76, -114, -76, -109, -76, -116}), new String[]{r11}, null, null, null);     // Catch: Throwable -> L18 Exception -> L20
    L22:
        th = move-exception;
        if (r32 == null) goto L46;
        r32.close();     // Catch: Throwable -> L31
        throw th;     // Catch: Throwable -> L18 Exception -> L20
    L31:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L18 Exception -> L20
        throw th;     // Catch: Throwable -> L18 Exception -> L20
    L46:
        throw th;     // Catch: Throwable -> L18 Exception -> L20
    L11:
        if (r32.moveToFirst() == false) goto L25;
        long r43 = r32.getLong(1);     // Catch: Throwable -> L22
        if (System.currentTimeMillis() >= r43) goto L24;
        String r112 = r32.getString(0);     // Catch: Throwable -> L22
        r32.close();     // Catch: Throwable -> L18 Exception -> L20
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return r112;
    L24:
        Oo0OoO0O0o0OoO0O0o(r11);     // Catch: Throwable -> L22
    L25:
        r32.close();     // Catch: Throwable -> L18 Exception -> L20
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return null;
    L20:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L18
        return null;
    L37:
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return null;
    }

    public static synchronized void OoOo0Oo0Oo0o0o0Oo0() {
        monitor-enter(o0OoO0oO0oOoO0O0oO.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0) != null) goto L21;
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return;
    L21:
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L12 Exception -> L14
        SQLiteDatabase r3 = (SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0;     // Catch: Throwable -> L12 Exception -> L14
        int r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17573;     // Catch: Throwable -> L12 Exception -> L14
        String r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{23, -45, 23, -47, 23, -45, 23, -40, 23, -43});     // Catch: Throwable -> L12 Exception -> L14
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26352);     // Catch: Throwable -> L12 Exception -> L14
        int r12 = r3.delete(r4, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r52, new byte[]{69, -108, 69, -120, 69, -125, 69, -101, 69, -121, 69, -111, 69, -124, 69, -87, 69, -104, 69, -116, 69, -37, 69, -58, 69, -35, 69, -61}), new String[]{String.valueOf(r1)});     // Catch: Throwable -> L12 Exception -> L14
        if (r12 <= 0) goto L16;
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L12 Exception -> L14
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24013);     // Catch: Throwable -> L12 Exception -> L14
        r2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{76, -18, 86, -19, 108, 109, 34, -53}));     // Catch: Throwable -> L12 Exception -> L14
        r2.append(r12);     // Catch: Throwable -> L12 Exception -> L14
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30169);     // Catch: Throwable -> L12 Exception -> L14
        r2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{56, -64, 95, -128, -73, 37, 95, -4, 71, -9, 99, -67}));     // Catch: Throwable -> L12 Exception -> L14
        SpiderDebug.log(r2.toString());     // Catch: Throwable -> L12 Exception -> L14
    L16:
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return;
    L14:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L12
        goto L16
    }

    public static String o0Oo0O0O0O0oO0OoOo(String r1, Map r2) {
        if (r2.containsKey(r1) == true) goto L5;
    L9:
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32414);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[0]);
    L5:
        if (r2.get(r1) == null) goto L9;
        return String.valueOf(r2.get(r1));
    }

    public static String o0Oo0o0o0oO0OoOoOo(String r1, LinkedHashMap r2) {
        if (r2.containsKey(r1) == true) goto L5;
    L9:
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31242;
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[0]);
    L5:
        if (r2.get(r1) == null) goto L9;
        return String.valueOf(r2.get(r1));
    }

    public static void o0Oo0oO0o0oO0OoO0o() {
        long r0 = System.currentTimeMillis();
        long r2 = O0oOoOoO0O0O0O0o0O;
        if (r2 != 0) goto L7;
        O0oOoOoO0O0O0O0o0O = r0;
        return;
    L7:
        if ((r0 - r2) < 300000) goto L13;
        O0oOoOoO0O0O0O0o0O = r0;
        if (o0o0o0oOoO0oOo0OoO != null) goto L11;
        o0o0o0oOoO0oOo0OoO = Executors.newScheduledThreadPool(1);
    L11:
        o0o0o0oOoO0oOo0OoO.execute(new com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0OoO0OoOoOo0oO0oO(22));
        return;
    }

    public static synchronized void o0Oo0oOo0o0o0oOo0O(String r5) {
        monitor-enter(o0OoO0oO0oOoO0O0oO.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0) == null) goto L16;
        if (r5 == null) goto L16;
        SQLiteDatabase r1 = (SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0;     // Catch: Throwable -> L10 Exception -> L12
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9516;     // Catch: Throwable -> L10 Exception -> L12
        String r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{126, -42, 126, -43, 126, -44, 126, -34, 126, -44});     // Catch: Throwable -> L10 Exception -> L12
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9563);     // Catch: Throwable -> L10 Exception -> L12
        r1.delete(r2, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{-46, -97, 105, 53, 52, -54, 26, 46, 13, 9, -122, -75, 67, 119, -95, -123, -48, -19}), new String[]{r5});     // Catch: Throwable -> L10 Exception -> L12
    L14:
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return;
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L10
    L16:
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
    }

    public static synchronized void o0OoOoOo0o0OoOo0oO(String r3, Object r4) {
        monitor-enter(o0OoO0oO0oOoO0O0oO.class);
        if (r4 != null) goto L18;
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return;
    L18:
    L10:
        th = move-exception;
        throw th;
    L8:
        if ((r4 instanceof String) == false) goto L12;
        String r42 = (String) r4;     // Catch: Throwable -> L10
    L13:
        oO0o0o0OoOo0oO0o0O(r3, r42, 0);     // Catch: Throwable -> L10
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return;
    L12:
        r42 = O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.toJson(r4);     // Catch: Throwable -> L10
        goto L13
    }

    public static synchronized o0OoO0oO0oOoO0O0oO o0o0o0o0o0oOoOoOo0() {
        monitor-enter(o0OoO0oO0oOoO0O0oO.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (O0o0oOoOo0oOoO0o0O != null) goto L9;
        O0o0oOoOo0oOoO0o0O = new o0OoO0oO0oOoO0O0oO(0);     // Catch: Throwable -> L7
    L9:
        o0OoO0oO0oOoO0O0oO r1 = O0o0oOoOo0oOoO0o0O;     // Catch: Throwable -> L7
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return r1;
    }

    public static boolean oO0Oo0o0oO0o0Oo0Oo(String r0, boolean r1) {
        o0o0o0o0o0oOoOoOo0();
        String r02 = OoO0O0OoOo0oOoO0Oo(r0);
        if (r02 != null) goto L5;
        return r1;
    L5:
        return Boolean.parseBoolean(r02);
    }

    public static synchronized void oO0o0o0OoOo0oO0o0O(String r7, Object r8, long r9) {
        monitor-enter(o0OoO0oO0oOoO0O0oO.class);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (((SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0) == null) goto L40;
        if (r7 == null) goto L40;
        if (r8 == null) goto L40;
        o0Oo0oO0o0oO0OoO0o();     // Catch: Throwable -> L17
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L17 Exception -> L19
        if (r9 > 0) goto L13;
        long r92 = Long.MAX_VALUE;
    L15:
        if ((r8 instanceof String) == false) goto L22;
        String r82 = (String) r8;     // Catch: Throwable -> L17 Exception -> L19
    L33:
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L17 Exception -> L19
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19857);     // Catch: Throwable -> L17 Exception -> L19
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{-118, -75, -118, -4, -118, -14, -118, -18, -118, -75}), r7);     // Catch: Throwable -> L17 Exception -> L19
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2931;     // Catch: Throwable -> L17 Exception -> L19
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{19, -91, 9, -75, -124, -128, 66, 28, -95, 77, 80, -7, 40, 108}), r82);     // Catch: Throwable -> L17 Exception -> L19
        int r52 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26313);     // Catch: Throwable -> L17 Exception -> L19
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{-31, 84, -16, -23, 120, 40, -68, 71, 94, 103, -81, 108, 87, -32, -85, -99, 85, -128, 42, -124}), Long.valueOf(r1));     // Catch: Throwable -> L17 Exception -> L19
        int r83 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4863);     // Catch: Throwable -> L17 Exception -> L19
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r83, new byte[]{9, 34, 9, 63, 9, 55, 9, 46, 9, 53, 9, 34, 9, 52, 9, 24, 9, 38, 9, 51}), Long.valueOf(r92));     // Catch: Throwable -> L17 Exception -> L19
        SQLiteDatabase r72 = (SQLiteDatabase) o0o0o0o0o0oOoOoOo0().oOo0Oo0oO0Oo0O0Oo0;     // Catch: Throwable -> L17 Exception -> L19
        int r93 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21922;     // Catch: Throwable -> L17 Exception -> L19
        r72.replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r93, new byte[]{-19, -46, 118, -71, -69, 15, -35, -34, 110, -66}), null, r3);     // Catch: Throwable -> L17 Exception -> L19
    L38:
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return;
    L22:
        if ((r8 instanceof Boolean) == false) goto L25;
        r82 = String.valueOf(r8);     // Catch: Throwable -> L17 Exception -> L19
        goto L33
    L25:
        if ((r8 instanceof Float) == false) goto L28;
        r82 = String.valueOf(r8);     // Catch: Throwable -> L17 Exception -> L19
        goto L33
    L28:
        if ((r8 instanceof Integer) == false) goto L31;
        r82 = String.valueOf(r8);     // Catch: Throwable -> L17 Exception -> L19
        goto L33
    L31:
        if ((r8 instanceof Long) == false) goto L35;
        r82 = String.valueOf(r8);     // Catch: Throwable -> L17 Exception -> L19
        goto L33
    L35:
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return;
    L13:
        r92 = r9 + r1;     // Catch: Throwable -> L17 Exception -> L19
    L19:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L17
    L40:
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
    }

    public static LinkedHashMap oOo0OoO0O0O0Oo0oO0(String r3) {
        LinkedHashMap r0 = new LinkedHashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9849;
        r0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-51, -35, -51, -48, -51, -39, -51, -52}), r3);
        return r0;
    }

    public static synchronized Object oOo0OoO0O0oO0o0oOo(String r3, Class r4) {
        monitor-enter(o0OoO0oO0oOoO0O0oO.class);
        String r32 = OoO0O0OoOo0oOoO0Oo(r3);     // Catch: Throwable -> L16
        if (r32 != null) goto L10;
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return null;
    L10:
        if (r4 != String.class) goto L24;
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return r32;
    L24:
        Object r33 = O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(r32, r4);     // Catch: Throwable -> L16 Exception -> L18
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return r33;
    L18:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L16
        return null;
    L16:
        th = move-exception;
        throw th;
    }

    public static synchronized void oOo0oOoOo0Oo0Oo0O0(String r3, Object r4) {
        monitor-enter(o0OoO0oO0oOoO0O0oO.class);
        oO0o0o0OoOo0oO0o0O(r3, r4, 0);     // Catch: Throwable -> L8
        monitor-exit(o0OoO0oO0oOoO0O0oO.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public String O0O0o0OoOo0oO0oO0o(String r8) {
        int r0 = this.o0OoO0oO0oOoO0O0oO;
        Object r1 = this.O0OoO0OoOoOo0oO0oO;
        switch(r0) {
            case 1: goto L19;
            case 5: goto L17;
            case 9: goto L21;
            default: goto L4;
        };
    L4:
        ((com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) r1).getClass();
        if (TextUtils.isEmpty(r8) == true) goto L10;
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3140;
        com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(r8, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[0]));
        LinkedHashMap r02 = new LinkedHashMap();
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31548);
        r02.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{-22, 48, -22, 50, -22, 50, -22, 62, -22, 36, -22, 63, -22, 37}), r8);
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4773;
        String r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{65, 104, 65, 101, 65, 108, 65, 121});
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10457);
        r02.put(r4, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r52, new byte[]{101, 104}));
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26159;
        Map r03 = com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0.Oo0OoO0O0o0OoO0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{33, 23, 33, 11, 33, 11, 33, 15, 33, 12, 33, 69, 33, 80, 33, 80, 33, 10, 33, 12, 33, 26, 33, 13, 33, 82, 33, 17, 33, 21, 33, 12, 33, 81, 33, 6, 33, 10, 33, 17, 33, 81, 33, 78, 33, 76, 33, 70, 33, 81, 33, 28, 33, 16, 33, 18, 33, 80, 33, 10, 33, 12, 33, 26, 33, 13, 33, 80, 33, 9, 33, 26, 33, 13, 33, 25, 33, 6, 33, 28, 33, 16, 33, 27, 33, 26}), r02, com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0.oO0Oo0o0oO0o0Oo0Oo());
        Map r04 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.Oo0OoO0O0o0OoO0O0o(new byte[]{-17, -18, -17, -21, -17, -2, -17, -21}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24236), r03);
        String r05 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.OoO0oO0O0oO0O0oO0o(new byte[]{126, -82, 126, -86, 126, -90, 126, -89, 126, -74, 126, -66, 126, -108, 126, -68, 126, -80, 126, -93}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11608), r04);
        if (TextUtils.isEmpty(r05) == true) goto L9;
        byte[] r2 = com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o;
        Map r82 = com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(r8, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(r2, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(r2, r05)));
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.OoO0O0Oo0o0OoOoO0O(new byte[]{-39, -50, 108, -76, -74, 27, 91, 71, 45, -5, -106, -86, -53, 3}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14688), r82);
    L9:
        int r06 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1942);
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r06, new byte[]{-66, -104, -121, 31, 74, -57, 91, -117, -75, 61, -77, 34, 83, -8, -125, -104, -119, 112, 93, 101}));
        return null;
    L10:
        int r83 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2852);
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r83, new byte[]{-46, -83, -41, -35, -29, 19, -2, -24, 48, 31, -2, -39, -54, -102}));
        return null;
    L17:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0O0O0o0o0oOo0o();
        throw null;
    L19:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0O0O0o0o0oOo0o();
        throw null;
    L21:
        return ((com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) r1).O0OoO0oO0oO0o0o0o0(r8);
    L14:
        e = move-exception;
        throw new IllegalStateException(e.getMessage(), e);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public boolean O0OoO0OoOoOo0oO0oO() {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L18;
            case 5: goto L12;
            case 9: goto L6;
            default: goto L5;
        };
    L6:
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O r0 = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
        if (TextUtils.isEmpty(r0.O0oOoOoO0O0O0O0o0O()) == false) goto L9;
        return false;
    L9:
        if (TextUtils.isEmpty(r0.oO0O0O0O0oOoO0O0Oo()) == true) goto L25;
        return true;
    L25:
        return false;
    L12:
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO r02 = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0;
        if (TextUtils.isEmpty(r02.O0OoO0OoOoOo0oO0oO) == false) goto L15;
        return false;
    L15:
        if (r02.O0OoO0OoOoOo0oO0oO.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5821), new byte[]{45, 34, 22, -31, -117, 47, -59, -38, 98, -92})) == false) goto L27;
        return true;
    L27:
        return false;
    L18:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO r03 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO.oOo0Oo0oO0Oo0O0Oo0((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
        if (TextUtils.isEmpty(r03.O0OoO0OoOoOo0oO0oO()) == false) goto L21;
        return false;
    L21:
        if (TextUtils.isEmpty(r03.O0oOoOoO0O0O0O0o0O()) == true) goto L29;
        return true;
    L29:
        return false;
    L5:
        return !TextUtils.isEmpty(com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).oO0o0O0O0o0o0oOo0o());
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o O0OoO0o0o0oOo0oO0O(LinkedHashMap r5) {
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24817);
        String r52 = O0O0o0OoOo0oO0oO0o.oO0O0O0O0oOoO0O0Oo(r5.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-38, 76, 109, 99, -74, -1, 91, 45, 45, -51, -106, -93, -53, 1, 101, -50, 50, -69, -103, 25, 76, -33, 38, 52, 19, 67})));
        if (TextUtils.isEmpty(r52) == false) goto L5;
        r52 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0o0oOoOo0oOoO0o0O;
    L5:
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6566;
        String r13 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{-49, -50, 103, -52, 51, -58, 25, -113, 12, -98, 6, 17});
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1475);
        return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(r13, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[0]), r52, null);
    }

    public void O0OoOoO0OoO0o0O0Oo() {
        ArrayList r0 = (ArrayList) this.O0OoO0OoOoOo0oO0oO;
        int r1 = r0.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L12;
        Object r3 = r0.get(r2);
        r2 = r2 + 1;
        com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.o0o0o0oOoO0oOo0OoO r32 = (com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.o0o0o0oOoO0oOo0OoO) r3;
        com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(r32.oOo0Oo0oO0Oo0O0Oo0);     // Catch: Exception -> L10
        File r33 = r32.o0OoO0oO0oOoO0O0oO;     // Catch: Exception -> L10
        if (r33.delete() == true) goto L3;
        throw new Exception("could not delete temporary file: " + r33.getAbsolutePath());     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.o0O0oO0O0oO0O0o0Oo.oO0o0O0O0o0o0oOo0o.log(Level.WARNING, "could not delete file ", e);
        goto L3
    L12:
        r0.clear();
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo
    public void O0o0oOoOo0oOoO0o0O(o0OoOoOo0O0OoOoOo0 r3, int r4) {
        if (r3.o0OoOoOo0O0OoOoOo0().equals("#text") == false) goto L10;
        return;
    L10:
        r3.oO0o0o0O0O0oOoOo0o((Appendable) this.oOo0Oo0oO0Oo0O0Oo0, r4, (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.O0O0o0OoOo0oO0oO0o) this.O0OoO0OoOoOo0oO0oO);     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        throw new com.github.catvod.spider.merge.oOo0oOo0O0oO0o0oO0.o0OoO0oO0oOoO0O0oO(e);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void O0oOo0OoOo0o0o0o0o(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO r4) {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L14;
            case 5: goto L9;
            case 9: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        String r42 = r4.oOo0Oo0oO0Oo0O0Oo0;
        if (TextUtils.isEmpty(r42) == true) goto L13;
        StringBuilder r0 = new StringBuilder();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 360;
        r0.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-56, -111, -56, -113, -56, -122, -56, -52, -56, -39, -56, -39, -56, -105, -56, -125, -56, -126, -56, -98, -56, -55, -56, -125, -56, -124, -56, -102, -56, -53}));
        r0.append(Uri.encode(r42));
        String r43 = r0.toString();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1850);
        oO0O0O0O0oOoO0O0Oo.oO0oO0oO0O0Oo0OoO0(r43, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{32, -51, -112, 56, 72, 70, -92, 59, 82, 109, -87, 112, 84, -29, 42, 47, -107, 71, -54, -29, 101, 32, -78, -59, 89, 60, 44, -48, -106, 33, -53, 68, 101, -69, 50, -70, -103, 4, -52, -36}));
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18020;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{-54, -122, -62, 80, 26, 3, -58, 61, 9, 89, 104, 120, 28, -125, -64, 92, -58, 61, 9, 89, -105, 84, -105, 53, -105, 4, -105, 4, -105, 84, -39, 89, -17, 26, 28, -48, -12, -4, -16, 55}));
        return;
    L13:
        return;
    L9:
        String r44 = r4.oOo0Oo0oO0Oo0O0Oo0;
        if (TextUtils.isEmpty(r44) == true) goto L15;
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22788);
        oO0O0O0O0oOoO0O0Oo.oO0oO0oO0O0Oo0OoO0(r44, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, new byte[]{-72, 78, -72, 66, -72, 64, -72, 3, -72, 92, -72, 88, -72, 76, -72, 95, -72, 70, -72, 3, -72, 79, -72, 95, -72, 66, -72, 90, -72, 94, -72, 72, -72, 95}));
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9324;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[]{-72, 74, -80, -100, 104, -49, -68, -128, -76, -13, 26, -76, 110, 79, -78, -112, -68, -128, -76, -13, -85, -107, -99, -42, 110, 28, -109, -61, -70, -19}));
        return;
    L15:
        return;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void O0oOoO0O0Oo0OoOo0o() {
        int r0 = this.o0OoO0oO0oOoO0O0oO;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0 O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO r7) {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L58;
            case 5: goto L8;
            case 9: goto L7;
            default: goto L4;
        };
    L4:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0O0o0OoOo0oO0oO0o();
        throw null;
    L8:
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21701);
        LinkedHashMap r0 = Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{-12, 112, -6, 98, -3, 97, 126, -18, 63, 31, 31, -61, -113, -72, 71, -115, 35, -105, 17, -111}));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24834;
        String r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{102, 103, 102, 125, 102, 122, 102, 117, 102, 121});
        if (r7 != null) goto L11;
        int r33 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29325;
        String r72 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[0]);
    L12:
        r0.put(r2, r72);
        LinkedHashMap r73 = ((com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO) this.O0OoO0OoOoOo0oO0oO).oO0Oo0o0oO0o0Oo0Oo(r0);
        int r02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5178;
        String r03 = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{121, -3, 121, -6, 121, -17, 121, -6, 121, -5, 121, -3}), r73);
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16149);
        String r1 = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-22, -44, -22, -35, -22, -56, -22, -55, -22, -36, -22, -37, -22, -38}), r73);
        int r34 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29513;
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r34, new byte[]{-107, -95, -54, -66, 101, 54, 50, -6, -103, 23, 76, -3, 38, 26, 19, 110, -119, -47}).equalsIgnoreCase(r03) == false) goto L18;
        com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0oOoOoO0O0O0O0o0O.oOoO0O0O0o0oOoOoO0((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24798;
        String r04 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, new byte[]{-100, -69, -108, -56, -89, -24, -67, -126, -77, -8, -102, -42, -89, -109, -105, 28});
        if (TextUtils.isEmpty(r1) == false) goto L88;
        r1 = r04;
    L88:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oO0O0Oo0OoO0(r1, Oo0Oo0o0O0Oo0O0O0o(r73));
    L18:
        StringBuilder r74 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r03);
        int r35 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24564;
        r74.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r35, new byte[]{-82, -9}));
        r74.append(r1);
        String r75 = r74.toString().toLowerCase();
        int r36 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16367);
        if (r75.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r36, new byte[]{107, -104, 53, -122, -102, -113, 77, 22, 38, -51, 19, 58, -119, -53})) == true) goto L53;
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10818;
        if (r75.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{56, 77, -48, -107})) == true) goto L53;
        StringBuilder r76 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r03);
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21933;
        r76.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{22, -70}));
        r76.append(r1);
        String r77 = r76.toString().toLowerCase();
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22964;
        if (r77.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r37, new byte[]{50, -89, 50, -74, 50, -73, 50, -71, 50, -66, 50, -76, 50, -74})) == true) goto L49;
        int r53 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20785;
        if (r77.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{109, -78, 82, 42, 72, 67})) == true) goto L49;
        int r38 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21711);
        if (r77.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r38, new byte[]{6, 104, 52, -89})) == true) goto L49;
        if (TextUtils.isEmpty(r03) == true) goto L45;
        int r39 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22740);
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r39, new byte[]{3, -1, 3, -11, 3, -28}).equalsIgnoreCase(r03) == true) goto L45;
        int r78 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18988;
        if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r78, new byte[]{11, 115, 11, 101, 11, 109, 11, 112, 11, 109, 11, 106, 11, 99}).equalsIgnoreCase(r03) == true) goto L45;
        int r310 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26316;
        if (r03.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r310, new byte[]{-3, -32, -3, -29})) == true) goto L45;
        int r24 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16360;
        if (r03.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r24, new byte[]{-10, 62, -10, 59})) == true) goto L45;
        int r05 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25977;
        String r79 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r05, new byte[]{-41, 23, -33, 100, -20, 68, -10, 46, -8, 84, -47, 122, -41, 30, 3, 10});
        if (TextUtils.isEmpty(r1) == false) goto L89;
        r1 = r79;
    L89:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oOo0OoO0O0oO0o0oOo(r1);
    L45:
        int r710 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27942);
        String r711 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r710, new byte[]{-95, 101, -123, -88, -72, 69, -94, 46});
        if (TextUtils.isEmpty(r1) == false) goto L90;
        r1 = r711;
    L90:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.O0oOoOo0oOoO0o0o0O(r1);
    L49:
        int r06 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28659;
        String r712 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r06, new byte[]{-41, 13, -24, -107, -14, -4, 117, -16, 1, 12, -35, -46, -45, -63, -37, -77, -118, -41, -118, -73, -118, -123, -118, -124, -118, -45, -60, -8, -14, -97, 1, 84});
        if (TextUtils.isEmpty(r1) == false) goto L91;
        r1 = r712;
    L91:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oOo0oOoOo0Oo0Oo0O0(r1);
    L53:
        int r07 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23746;
        String r713 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r07, new byte[]{71, -124, -6, 112, -70, 67, 60, -45, -65, 87, 127, 87, 115, 40, -51, -27, 113, 62, 116, 52, 25, 15, -49, -76});
        if (TextUtils.isEmpty(r1) == false) goto L57;
        r1 = r713;
    L57:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(r1);
    L11:
        r72 = r7.o0OoO0oO0oOoO0O0oO;
        goto L12
    L58:
        int r311 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24164);
        LinkedHashMap r08 = oOo0OoO0O0O0Oo0oO0(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r311, new byte[]{86, 41, -85, 78, 85, -9, -86, -91, 85, 58, -86, -47, -43, 49, 106, -55, -75, 53, -38, -64}));
        int r312 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23652;
        String r25 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r312, new byte[]{-105, 123, -105, 97, -105, 102, -105, 105, -105, 101});
        if (r7 != null) goto L61;
        int r313 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29096);
        String r714 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r313, new byte[0]);
    L62:
        r08.put(r25, r714);
        LinkedHashMap r715 = ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) this.O0OoO0OoOoOo0oO0oO).oOo0oO0oOo0Oo0o0oO(r08);
        int r09 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2192;
        String r010 = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r09, new byte[]{43, 33, 43, 39, 43, 49, 43, 37, 43, 35, 43, 36}), r715);
        int r314 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8687);
        String r26 = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r314, new byte[]{26, 92, 26, 84, 26, 66, 26, 66, 26, 80, 26, 86, 26, 84}), r715);
        int r54 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21431;
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r54, new byte[]{-5, -2, 125, -111, 62, -95, 31, 49, -113, -14, -57, -113, -29, -93, -15, -78, -8, -65}).equalsIgnoreCase(r010) == false) goto L68;
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 276;
        String r011 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{-25, -127, -54, 39, -66, 4, 22, 54, -63, 96, 4, -40, -49, -42, -124, 124});
        if (TextUtils.isEmpty(r26) == false) goto L92;
        r26 = r011;
    L92:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oO0O0Oo0OoO0(r26, oO0o0O0oOoOoO0OoOo(r715));
    L68:
        int r716 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8677;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r716, new byte[]{-24, 38, -24, 55, -24, 54, -24, 56, -24, 52, -24, 52}).equalsIgnoreCase(r010) == true) goto L83;
        int r717 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13333);
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r717, new byte[]{20, 88, 10, 70, 5, 67, 2, -49, -127, 14, 64, -27, -96, 20}).equalsIgnoreCase(r010) == true) goto L83;
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27912);
        if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{-124, 4, -124, 25, -124, 17, -124, 8, -124, 19, -124, 4, -124, 5}).equalsIgnoreCase(r010) == false) goto L79;
        int r012 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3745);
        String r718 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r012, new byte[]{-25, -83, -41, -43, -47, 32, -12, -45, 38, -26, -50, 62, 86, 45, 34, -42, -5, 22, -52, -111, 56, -20, 34, -12});
        if (TextUtils.isEmpty(r26) == false) goto L93;
        r26 = r718;
    L93:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(r26);
    L79:
        int r719 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31210;
        String r720 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r719, new byte[]{-49, -52, -21, 0, -42, -18, -52, -124});
        if (TextUtils.isEmpty(r26) == false) goto L94;
        r26 = r720;
    L94:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.O0oOoOo0oOoO0o0o0O(r26);
    L83:
        int r721 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28649;
        String r722 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r721, new byte[]{-7, 88, -58, -63, -36, -85, 91, -90, 47, 93, -13, -126, 50, -107, -42, 82, -22, 59, -46, 114, -92, -118, -92, -21, -92, -38, -92, -38, -92, -118, -22, -96, -36, -60, 47, 14});
        if (TextUtils.isEmpty(r26) == false) goto L87;
        r26 = r722;
    L87:
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oOo0oOoOo0Oo0Oo0O0(r26);
    L61:
        r714 = r7.o0OoO0oO0oOoO0O0oO;
        goto L62
    L7:
        return O0O0o0oOo0oOo0O0Oo(r7);
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o Oo0Oo0o0O0Oo0O0O0o(LinkedHashMap r5) {
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO r0 = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0;
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16495);
        String r1 = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{123, 17, 123, 29, 123, 29, 123, 25, 123, 27, 123, 23}), r5);
        if (TextUtils.isEmpty(r1) == false) goto L5;
        r1 = r0.O0OoO0OoOoOo0oO0oO;
    L5:
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13431;
        String r52 = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-61, -30, -61, -10, -61, -9, -61, -21, -61, -20, -61, -15, -61, -22, -61, -7, -61, -30, -61, -9, -61, -22, -61, -20, -61, -19}), r5);
        if (TextUtils.isEmpty(r52) == false) goto L8;
        r52 = r0.O0o0oOoOo0oOoO0o0O;
    L8:
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6575);
        return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{-94, 112, -94, 116, -94, 96, -94, 115, -94, 106}), r1, r52, null);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public List OoO0oOoO0O0Oo0oO0o() {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L11;
            case 5: goto L9;
            case 9: goto L7;
            default: goto L5;
        };
    L5:
        return Arrays.asList(new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO[]{com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9484), new byte[]{-109, -83, 83, 98, -20, 13, -111, -2})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26405), new byte[]{82, -6, 67, -73, -80, 119, -66, 13, -105, 35}))});
    L7:
        return Arrays.asList(new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO[]{com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18603, new byte[]{101, -51, 127, -89, 113, -35, 88, -13})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14126, new byte[]{-24, 80, -7, 29, 10, -35, 4, -89, 45, -119}))});
    L9:
        return Arrays.asList(new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO[]{com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1398), new byte[]{81, -37, 81, -37, 100, 11, 89, 111})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3401, new byte[]{-28, -92, -2, -50, -16, -76, -39, -102})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18326, new byte[]{49, -57, 58, -3, 104, -24, 104, -118, 104, -95, 104, -96, 104, -89, 104, -92, 104, -89})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10002, new byte[]{120, -117, 72, 104, -107, 83, 75, -91, 26, -32, 26, -125, 26, -81, 26, -81, 26, -85, 26, -87, 26, -91}))});
    L11:
        return Arrays.asList(new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO[]{com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17952, new byte[]{103, 20, 125, 127, 115, 6, 90, 41})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24562), new byte[]{-90, -39, 48, -31, -66, -73, 73, -9, 12, 105, 6, 112, 3, 125, 1, -30, 0, -95, -128, 12})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22546), new byte[]{-60, 48, -49, 11, -99, 29, -99, 105, -99, 82, -99, 86, -99, 88, -99, 83}))});
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void cancel() {
        int r0 = this.o0OoO0oO0oOoO0O0oO;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0O0oO0O0oO0O0o0Oo() {
        com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO r1 = null;
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L30;
            case 5: goto L25;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0o0oO0o0O0O0OoOo0();
        throw null;
    L6:
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O r0 = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O(((com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) this.O0OoO0OoOoOo0oO0oO).o0OoO0oO0oOoO0O0oO);
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.OoOo0Oo0Oo0o0o0Oo0(r0);
        LinkedHashMap r4 = new LinkedHashMap();
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22016);
        String r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{86, -12, 86, -27, 86, -22, 86, -12, 86, -26});
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11948);
        r4.put(r5, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{-97, 31, -97, 25, -97, 15, -97, 24}));
        LinkedHashMap r52 = new LinkedHashMap();
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25746);
        String r3 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{57, 106, 28, -17, 14, 35, -121, 77, 67, -12});
        int r72 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30636;
        r52.put(r3, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r72, new byte[]{54, -81, 54, -68, 54, -128, 54, -77, 54, -80, 54, -72, 54, -74, 54, -79}));
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8216);
        r4.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r63, new byte[]{-99, 115, 78, -22, -89, 51, 83, -62}), r52);
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9633;
        String r32 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r53, new byte[]{-42, -93, 107, 12, -75, -39, -38, -67, -19, 2, -10, -62, 123, 4, 61, -60, 30, -78});
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5342);
        r4.put(r32, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r54, new byte[]{-51, 46, -26, -22, -13, 54, -7, -10, -4, -121, -2, 60, 127, 102, -65, -10, -33, -90, -17, -108, 119, -111, 59, -88, -99, -92, -50, -114, -25, 42, 115, -21}));
        int r55 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14083);
        com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O r02 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r55, new byte[]{-50, -41, -50, -54, -50, -55, -50, -52, -50, -56, -50, -128, -50, -106, -50, -105, -50, -42, -50, -43, -50, -42, -50, -37, -50, -58, -50, -36, -50, -59, -50, -98, -50, -56, -50, -37, -50, -52, -50, -62, -50, -52, -50, -45, -50, -56, -50, -40, -50, -58, -50, -56, -50, -117, -50, -57, -50, -52, -50, -49, -50, -114, -50, -42, -50, -82, -50, -79, -50, -4, -50, -23, -50, -17, -50, -14, -50, -74, -50, -4, -50, -14, -50, -32, -50, -4, -50, -9, -50, -10, -50, -67, -50, -14, -50, -1, -50, -21, -50, -21}), O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.toJson(r4), com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.O0oOo0OoO0oOo0oOo0(r0.O0O0o0OoOo0oO0oO0o(), null));
        int r33 = r02.o0OoO0oO0oOoO0O0oO;
        if (r33 != 200) goto L23;
        Map r03 = O0O0o0OoOo0oO0oO0o.o0OoO0o0Oo0o0o0OoO(r02.o0OoO0oO0oOoO0O0oO());
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29076);
        if (TextUtils.isEmpty(O0O0o0OoOo0oO0oO0o.oO0O0O0O0oOoO0O0Oo(r03.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r34, new byte[]{-86, -57, -86, -57, -86, -41, -86, -55, -86, -60, -86, -61, -86, -6, -86, -57, -86, -60, -86, -50, -86, -52})))) == true) goto L22;
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13087);
        String r35 = o0Oo0O0O0O0oO0OoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r42, new byte[]{-14, -49, -14, -49, -14, -33, -14, -63, -14, -52, -14, -53, -14, -14, -14, -49, -14, -52, -14, -58, -14, -60}), r03);
        int r56 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15564;
        String r43 = o0Oo0O0O0O0oO0OoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r56, new byte[]{-89, 16, -89, 2, -89, 22, -89, 12, -89, 4, -89, 10, -89, 3, -89, 0, -89, 26, -89, 6, -89, 3, -89, 3, -89, 53, -89, 30, -89, 26, -89, 0, -89, 41, -89, 20, -89, 27, -89, 24, -89, 2, -89, 31, -89, 21, -89, 5, -89, 27}), r03);
        int r64 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15575);
        String r04 = o0Oo0O0O0O0oO0OoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r64, new byte[]{119, 69, 119, 86, 119, 65, 119, 90, 119, 85, 119, 90, 119, 80, 119, 82, 119, 71, 119, 90, 119, 92, 119, 93, 119, 108, 119, 70, 119, 65, 119, 95}), r03);
        if (TextUtils.isEmpty(r43) == false) goto L14;
        r43 = r04;
    L14:
        if (TextUtils.isEmpty(r35) == false) goto L16;
    L21:
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21900;
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{31, -67, -40, 48, 0, 122, 48, 3, 54, -15, -51, 70, 29, 36, 23, -62, -61, -39}));
    L24:
        return r1;
    L16:
        if (TextUtils.isEmpty(r43) == true) goto L21;
        int r57 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-267);
        r1 = new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO(r35, r43, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r57, new byte[]{-101, 70, 71, 39, -15, 4, -109, 95, 119, -50, 112, -60, 56, 50, 28, 81, 85, -100, 101, 24, -32, 12, -90, -127}), false);
        int r36 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12078;
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r36, new byte[]{9, -87, 35, 49, -41, 3, 107, -48, -75, -72, -38, -108, 109, 82, -43, 49, -68, 31});
        List r05 = Collections.singletonList(new com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O(13));
        if (r05 != null) goto L20;
        r05 = Collections.EMPTY_LIST;
    L20:
        r1.O0oOoOoO0O0O0O0o0O = r05;
        goto L24
    L22:
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3270);
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{42, 70, -27, 35, 123, 45, 123, 104, 123, 110, 123, 124, 123, 96, 123, 107, 123, 98, 123, 89, 123, 102, 123, 107, 123, 103, 123, 103, 123, 33, -8, -73, 40, -55, 34, 47, -10, 56}));
        goto L24
    L23:
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15778;
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(r33, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[]{-120, -112, -14, -63, -8, -6, 37, -49, -43, -100, 85, 121, 56, -79, -20, -126, -41, -4, 45, 86, -106, -106}));
        goto L24
    L25:
        com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO r06 = (com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO) this.O0OoO0OoOoOo0oO0oO;
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19436;
        LinkedHashMap r07 = r06.oO0Oo0o0oO0o0Oo0Oo(Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{-112, -37, -112, -54, -112, -53, -112, -59, -112, -13, -112, -34, -112, -38, -112, -50, -112, -46, -112, -43})));
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20306);
        String r14 = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r13, new byte[]{16, 105, 16, 111, 16, 114}), r07);
        int r58 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5168);
        String r37 = O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r58, new byte[]{-73, -96, -73, -70, -73, -67, -73, -78, -73, -66}), r07);
        int r65 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30805);
        com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO r44 = new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO(r37, r14, O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r65, new byte[]{-14, 10, -7, 86, 124, -22, 62, 63, 31, 71, 15, -12, -121, -84}), r07), false);
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27915);
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r24, new byte[]{-53, 104, 19, 59, -98, 108, -98, 13, -98, 60, -98, 60, -98, 108, -3, -60, -7, 15});
        List r08 = Collections.singletonList(new com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O(13));
        if (r08 != null) goto L28;
        r08 = Collections.EMPTY_LIST;
    L28:
        r44.O0oOoOoO0O0O0O0o0O = r08;
        return r44;
    L30:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O r09 = (com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) this.O0OoO0OoOoOo0oO0oO;
        int r45 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16281);
        LinkedHashMap r010 = r09.oOo0oO0oOo0Oo0o0oO(oOo0OoO0O0O0Oo0oO0(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r45, new byte[]{29, -75, -114, -128, 71, 16, 35, -42, 17, -125, 8, -99, -124, 3, -62, 90, -31, 111, -16, -6})));
        int r46 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18422;
        String r38 = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r46, new byte[]{-88, -34, -88, -60, -88, -61, -88, -52, -88, -64}), r010);
        int r59 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12074;
        String r47 = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r59, new byte[]{98, -99, 98, -102, 98, -124}), r010);
        int r66 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14551);
        return new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO(r38, r47, o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r66, new byte[]{105, 25, 105, 16, 105, 5, 105, 4, 105, 17, 105, 22, 105, 23}), r010), false);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String o0Oo0o0O0o0o0o0O0o() {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L11;
            case 5: goto L9;
            case 9: goto L7;
            default: goto L5;
        };
    L5:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO();
    L7:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO();
    L9:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO();
    L11:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO();
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0OoO0o0Oo0o0o0OoO(String r5, String r6) {
        int r0 = this.o0OoO0oO0oOoO0O0oO;
        Object r2 = this.O0OoO0OoOoOo0oO0oO;
        switch(r0) {
            case 1: goto L13;
            case 5: goto L11;
            case 9: goto L15;
            default: goto L4;
        };
    L4:
        LinkedHashMap r02 = new LinkedHashMap();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18288);
        r02.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{126, 28, 126, 30, 126, 30, 126, 18, 126, 8, 126, 19, 126, 9}), r5);
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4372);
        r02.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{-54, -110, -54, -126, -54, -109, -54, -110, -54, -111, -54, -120, -54, -106, -54, -127}), r6);
        LinkedHashMap r52 = ((com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) r2).OoOo0Oo0Oo0o0o0Oo0(r02);
        int r13 = 21;
        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(r13, com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0)));
        return O0OoO0o0o0oOo0oO0O(r52);
    L11:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O();
        throw null;
    L13:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O();
        throw null;
    L15:
        return o0o0o0O0O0OoO0oOo0((LinkedHashMap) ((com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) r2).oO0Oo0o0oO0o0Oo0Oo(r5, r6));
    L8:
        e = move-exception;
        throw new IllegalStateException(e.getMessage(), e);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO o0OoO0oO0oOoO0O0oO() {
        int r0 = this.o0OoO0oO0oOoO0O0oO;
        Object r1 = this.O0OoO0OoOoOo0oO0oO;
        switch(r0) {
            case 1: goto L34;
            case 5: goto L27;
            case 9: goto L17;
            default: goto L4;
        };
    L4:
        com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0 r12 = (com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) r1;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO r02 = r12.o0OoO0oO0oOoO0O0oO;
        if (r02 != null) goto L8;
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
    L8:
        if (TextUtils.isEmpty(com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO(r02).oO0o0O0O0o0o0oOo0o()) == true) goto L59;
        int r03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13080);     // Catch: Throwable -> L15
        Map r04 = r12.oO0oO0oO0O0Oo0OoO0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, new byte[]{-6, -62}));     // Catch: Throwable -> L15
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25183);     // Catch: Throwable -> L15
        String r05 = O0O0o0OoOo0oO0oO0o.oO0O0O0O0oOoO0O0Oo(r04.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{117, 21, 58, -39, -99, 45, 78, -36, 39, 54, 19, -52, -119, -80})));     // Catch: Throwable -> L15
        int r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26879);     // Catch: Throwable -> L15
        if (r05.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{17, -93, 33, 44})) == false) goto L13;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO r06 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;     // Catch: Throwable -> L15
    L53:
        return r06;
    L13:
        r06 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;     // Catch: Throwable -> L15
    L57:
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
    L59:
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
    L17:
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O r14 = (com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) r1;
        if (TextUtils.isEmpty(com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O(r14.o0OoO0oO0oOoO0O0oO).O0oOoOoO0O0O0O0o0O()) == false) goto L48;
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
    L48:
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16379;     // Catch: Throwable -> L23
        r14.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[0]));     // Catch: Throwable -> L23
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
    L23:
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O r07 = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O(r14.o0OoO0oO0oOoO0O0oO);     // Catch: Throwable -> L25
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.o0Oo0o0O0o0o0o0O0o(r07, com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O.o0O0Oo0oO0o0o0oOoO(r07));     // Catch: Throwable -> L25
        r07.o0OoO0oO0oOoO0O0oO(r14.o0OoO0oO0oOoO0O0oO);     // Catch: Throwable -> L25
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.o0Oo0o0O0o0o0o0O0o(r14.o0OoO0oO0oOoO0O0oO);     // Catch: Throwable -> L25
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
    L26:
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
    L27:
        com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO r15 = (com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO) r1;
        if (r15.Oo0OoO0O0o0OoO0O0o() == false) goto L63;
        r15.oOo0OoO0O0oO0o0oOo();     // Catch: Throwable -> L32
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
    L33:
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
    L63:
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
    L34:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O r16 = (com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) r1;
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO r08 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO.oOo0Oo0oO0Oo0O0Oo0(r16.oOo0Oo0oO0Oo0O0Oo0);
        if (TextUtils.isEmpty(r08.O0oOoOoO0O0O0O0o0O()) == true) goto L66;
        if (TextUtils.isEmpty(r08.O0OoO0OoOoOo0oO0oO()) == false) goto L40;
    L42:
        r16.o0O0OoO0oOo0O0o0O0(r08.O0oOoOoO0O0O0O0o0O());     // Catch: Throwable -> L44
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO r09 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;     // Catch: Throwable -> L44
    L50:
        return r09;
    L40:
        if (r16.oO0oO0oOo0oO0oO0Oo(r08) == false) goto L42;
        r09 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;     // Catch: Throwable -> L44
    L65:
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
    L66:
        return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
    }

    public com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O o0OoOo0O0o0OoOoOoO(OkHttpClient r6) {
        Response r62 = r6.newCall((Request) this.oOo0Oo0oO0Oo0O0Oo0).execute();     // Catch: IOException -> L8
        if (r62.body() == null) goto L5;
        byte[] r0 = r62.body().bytes();     // Catch: IOException -> L8
    L6:
        int r3 = r62.code();     // Catch: IOException -> L8
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3383);     // Catch: IOException -> L8
        return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O(r3, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[0]), r0, r62.headers().toMultimap());
    L5:
        r0 = new byte[0];     // Catch: IOException -> L8
    L9:
        return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O();
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void o0OoOoOo0O0OoOoOo0(boolean r1) {
        int r12 = this.o0OoO0oO0oOoO0O0oO;
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0o0o0O0O0OoO0oOo0(LinkedHashMap r5) {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24475);
        String r52 = o0Oo0O0O0O0oO0OoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{-106, -105, -106, -126, -106, -128, -106, -99, -106, -99, -106, -127, -106, -103, -106, -117, -106, -97, -106, -117, -106, -107, -106, -110, -106, -108}), r5);
        if (TextUtils.isEmpty(r52) == false) goto L5;
        r52 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0o0oOoOo0oOoO0o0O;
    L5:
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17469;
        String r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{61, 1, 61, 18, 61, 5, 61, 11, 61, 5, 61, 26, 61, 1});
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14846;
        return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(r13, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[0]), r52, null);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ boolean o0o0o0OoOo0o0oO0oO() {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L10;
            case 5: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        return false;
    L8:
        return false;
    L10:
        return false;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0o0o0oOoO0oOo0OoO(String r5) {
        int r0 = this.o0OoO0oO0oOoO0O0oO;
        Object r1 = this.O0OoO0OoOoOo0oO0oO;
        switch(r0) {
            case 1: goto L10;
            case 5: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        LinkedHashMap r02 = new LinkedHashMap();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29530);
        r02.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{60, 24, 60, 2, 60, 5, 60, 10, 60, 6}), r5);
        LinkedHashMap r52 = ((com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) r1).OoOo0Oo0Oo0o0o0Oo0(r02);
        int r2 = 21;
        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(r2, com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0)));
        return O0OoO0o0o0oOo0oO0O(r52);
    L6:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0o0o0oOoO0oOo0OoO();
        throw null;
    L8:
        LinkedHashMap r03 = new LinkedHashMap();
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25241);
        r03.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{-81, -19, -81, -32, -81, -29, -81, -26, -81, -29, -81, -18}), r5);
        LinkedHashMap r53 = ((com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0OoO0OoOoOo0oO0oO) r1).oO0Oo0o0oO0o0Oo0Oo(r03);
        com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo.O0oOoOoO0O0O0O0o0O.oOoO0O0O0o0oOoOoO0((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
        return Oo0Oo0o0O0Oo0O0O0o(r53);
    L10:
        LinkedHashMap r04 = new LinkedHashMap();
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25975);
        r04.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r33, new byte[]{116, 27, 116, 1, 116, 6, 116, 9, 116, 5}), r5);
        LinkedHashMap r54 = ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) r1).oOo0oO0oOo0Oo0o0oO(r04);
        int r22 = 0;
        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(r22, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO.oOo0Oo0oO0Oo0O0Oo0((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0)));
        return oO0o0O0oOoOoO0OoOo(r54);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String o0o0oO0o0O0O0OoOo0() {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L11;
            case 5: goto L9;
            case 9: goto L7;
            default: goto L5;
        };
    L5:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O();
    L7:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O();
    L9:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O();
    L11:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O();
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO r1) {
        int r12 = this.o0OoO0oO0oOoO0O0oO;
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo
    public void oO0OoOoO0o0Oo0Oo0o(o0OoOoOo0O0OoOoOo0 r3, int r4) {
        r3.OoO0oOoO0O0Oo0oO0o((Appendable) this.oOo0Oo0oO0Oo0O0Oo0, r4, (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.O0O0o0OoOo0oO0oO0o) this.O0OoO0OoOoOo0oO0oO);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new com.github.catvod.spider.merge.oOo0oOo0O0oO0o0oO0.o0OoO0oO0oOoO0O0oO(e);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public String oO0o0O0O0o0o0oOo0o() {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L11;
            case 5: goto L8;
            case 9: goto L7;
            default: goto L4;
        };
    L4:
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22438);
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{20, -40, -118, 44, -59, 88, -30, -26, -15, 56, 120, -97, -68, 125, 94, 6, -81, 109, -41, -1, -21, -85, 117, -52, -70, -64, 93, 75, 46, -123, -105, 112, 75, -52, 37, -72, 18, -122, -119, 90, -60, -55, 98, 53, -79, 79, -40, -27, 108, 46, 54, 82, -101, 119, 77, -21, 38, -21, -109, 65, -55, -98, 100, -81, -78, 67, -39, 95, 108, -76, 54, 127, -101, 81, 77, -43, -90, -114, 83, 48, 41, -6, -108, -70, 74, 3, -91, 119, 82, -20, 41, 15, -108, -34, 74, 98});
    L8:
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17383);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{114, -38, 114, -57, 114, -60, 114, -63, 114, -59, 114, -115, 114, -101, 114, -102, 114, -54, 114, -38, 114, -42, 114, -105, 114, -49, 114, -54, 114, -35, 114, -49, 114, -55, 114, -115, 114, -61, 114, -49, 114, -119, 114, -44, 114, -117, 114, -58, 114, -55, 114, -55, 114, -104, 114, -54, 114, -100, 114, -52, 114, -102, 114, -99, 114, -91, 114, -11, 114, -90});
    L7:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0();
    L11:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0();
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o oO0o0O0oOoOoO0OoOo(LinkedHashMap r5) {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11942);
        String r52 = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-125, 5, -125, 17, -125, 16, -125, 12, -125, 11, -125, 22, -125, 13, -125, 30, -125, 5, -125, 16, -125, 13, -125, 11, -125, 10}), r5);
        if (TextUtils.isEmpty(r52) == false) goto L5;
        r52 = ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0o0oOoOo0oOoO0o0O;
    L5:
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6625;
        String r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-40, 96, -40, 108, -40, 106});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22025);
        return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(r12, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[0]), r52, null);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ boolean oO0o0o0O0O0oOoOo0o() {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L10;
            case 5: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        return false;
    L8:
        return false;
    L10:
        return false;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void oO0oO0oOo0oO0oO0Oo() {
        int r0 = this.o0OoO0oO0oOoO0O0oO;
        Object r2 = this.O0OoO0OoOoOo0oO0oO;
        switch(r0) {
            case 1: goto L24;
            case 5: goto L33;
            case 9: goto L12;
            default: goto L4;
        };
    L4:
        com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0 r22 = (com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.oOo0Oo0oO0Oo0O0Oo0) r2;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO r02 = r22.o0OoO0oO0oOoO0O0oO;
        if (r02 == null) goto L7;
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6192);
        r02.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[0]);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO r03 = r22.o0OoO0oO0oOoO0O0oO;
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3050);
        r03.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r23, new byte[0]);
    L7:
        File r04 = com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0();
        if (r04.exists() == false) goto L32;
        oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(r04);
        return;
    L32:
        return;
    L12:
        com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O r24 = (com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0o0oOoOo0oOoO0o0O) r2;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO r05 = r24.o0OoO0oO0oOoO0O0oO;
        if (r05 == null) goto L15;
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16381);
        r05.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[0]);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO r06 = r24.o0OoO0oO0oOoO0O0oO;
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18894;
        r06.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r25, new byte[0]);
    L15:
        File r07 = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.O0OoO0OoOoOo0oO0oO();
        if (r07.exists() == false) goto L19;
        oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(r07);
    L19:
        File r08 = com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0.O0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0();
        if (r08.exists() == false) goto L34;
        oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(r08);
        return;
    L34:
        return;
    L24:
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O r26 = (com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0o0oOoOo0oOoO0o0O) r2;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO r09 = r26.oOo0Oo0oO0Oo0O0Oo0;
        if (r09 == null) goto L27;
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32048);
        r09.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[0]);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO r010 = r26.oOo0Oo0oO0Oo0O0Oo0;
        int r27 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7665;
        r010.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r27, new byte[0]);
    L27:
        File r011 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO.o0OoO0oO0oOoO0O0oO();
        if (r011.exists() == false) goto L35;
        oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(r011);
        return;
    L35:
        return;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public String oOo0Oo0oO0Oo0O0Oo0() {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L11;
            case 5: goto L9;
            case 9: goto L6;
            default: goto L5;
        };
    L6:
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2043;
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[0]);
    L5:
        return com.github.catvod.spider.merge.oOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0o0oOoOo0oOoO0o0O();
    L9:
        return ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0OoO0OoOoOo0oO0oO;
    L11:
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0o0o0oOoO0oOo0OoO.oOo0Oo0oO0Oo0O0Oo0((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0oOoOoO0O0O0O0o0O();
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo oOoO0O0O0o0oOoOoO0() {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L10;
            case 5: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18303;
        String r72 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, new byte[]{-71, -4, -36, -43, 110, 74, 55, 73, -101, -3, 77, -96});
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26634);
        String r8 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{55, 97, 1, 4, -25, 71, -94, 51});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26937;
        String r10 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-119, -128, -110, 126, 96, -98, -110, 79, 80, -33, 116, 12, 93, 34, 103, -50, 93, 120});
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24896);
        String r11 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{105, -39, -83, 80, -105, 4, 114, 21, -80, -126, -84, -70, -108, -16, -30, 9, -30, 103, -30, 87, -30, 84, -30, 5, -128, 73, -102, 34});
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14807;
        String r12 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-82, -77, -41, 28, 107, -46, -75, -71, 90, -128});
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31422;
        String r13 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-108, 32, -112, 68, 78, -78, -113, -17, 77, 127, 31, -9, 31, -125, 31, -72, 31, -68, 31, -78, 31, -71});
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17322);
        String r142 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r14, new byte[]{112, -23, -18, 107, -105, 95});
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4438);
        return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(r72, r8, -14774017, r10, r11, r12, r13, r142, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-36, 40, -51, 100, 62, -89}));
    L6:
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8760;
        String r82 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r15, new byte[]{76, 108, 38, 112, 19, 99, 9, -17, -124, -89, 66, 25, -95, 81});
        int r16 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27707;
        String r9 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r16, new byte[]{82, 54, -107, -70, 124, 46, 117, -89});
        int r23 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14960;
        String r112 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r23, new byte[]{82, 32, 73, -33, -69, 60, -120, -99, 79, 22, -81, -87, -122, -124, -68, 105, -122, -48});
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12934;
        String r122 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r24, new byte[]{-74, -57, 114, 78, 72, 26, 108, 122, -85, -15, 61, 116, 61, 70, 61, 71, 102, -76, 95, 41, 94, -78, 90, 120});
        int r17 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5212);
        String r132 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r17, new byte[0]);
        int r18 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22256;
        String r143 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r18, new byte[]{-41, -59, -46, -75, -26, 123});
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23869);
        return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(r82, r9, -12940289, r112, r122, r132, r143, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r25, new byte[]{88, -106, 73, -37, -70, 27}));
    L8:
        int r26 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6208;
        String r92 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r26, new byte[]{-127, -99, -127, -103, -127, -115, -127, -98, -127, -121});
        int r19 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22979);
        String r102 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r19, new byte[]{99, -43, 99, -43, 69, -68, 76, 53});
        int r110 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2779);
        String r123 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r110, new byte[]{-50, -91, -78, -96, -13, -67, -111, -110, 61, 109, 68, 81, 70, 64, 105, 51, -39, 74});
        int r27 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7098;
        String r133 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r27, new byte[]{-39, 4, 102, 6, -31, -108, -109, 102, 60, 23, 50, -73, 25, 10, 12, -11, -122, 2, 67, 9, -61, -1, -88, -53});
        int r111 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8293;
        String r144 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r111, new byte[]{120, 78, 124, 42, -94, -36, -88, 53, -106, -51, -13, -103, -13, -6, -13, -42, -13, -42, -13, -46, -13, -48, -13, -36});
        int r28 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12676;
        String r152 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r28, new byte[]{32, -2, -27, -37, -45, 87, 124, -49});
        int r29 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14575;
        return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(r92, r102, -11890462, r123, r133, r144, r152, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r29, new byte[]{-49, 66, 18, 5, 126, 88, 106, -50}));
    L10:
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10962);
        String r103 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{94, 22, -81, 87, -41, -12});
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8963);
        String r113 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{86, -25, -78, 32, -114, 73, -74, 0});
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21093;
        String r134 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r43, new byte[]{16, -27, 11, 26, -7, -7, 13, 46, -23, -18, -19, 108, -60, 65, -2, -84, -60, 21});
        int r44 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25552;
        String r145 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r44, new byte[]{81, 124, -107, -12, -81, -93, 76, -76, -88, 115, -108, 26, -84, 83, -38, -85, -38, -54, -38, -5, -38, -5, -38, -85, -72, -32, -94, -118});
        int r210 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3795);
        String r153 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r210, new byte[]{79, 6, 39, -58, -109, -65, -55, -113, 100, -101});
        int r211 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29707;
        String r162 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r211, new byte[]{-16, -120, -12, -20, 42, 26, 123, 95, 123, 11, 123, 16, 123, 20, 123, 26, 123, 17});
        int r33 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14007;
        String r172 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r33, new byte[]{-42, 47, 8, -1});
        int r212 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10007);
        return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(r103, r113, -34304, r134, r145, r153, r162, r172, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r212, new byte[]{68, 95, 119, -51}));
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

    private final /* synthetic */ void O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO r1) {
    }

    private final /* synthetic */ void O0OoO0oO0oO0o0o0o0(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO r1) {
    }

    private final /* synthetic */ void O0OoOo0OoOoO0oO0Oo(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO r1) {
    }

    private final /* synthetic */ void Oo0O0O0oOo0O0OoO0o(boolean r1) {
    }

    private final /* synthetic */ void Oo0Oo0o0oOoO0O0o0o(boolean r1) {
    }

    private final /* synthetic */ void Oo0OoOo0OoO0O0Oo0o(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO r1) {
    }

    private final /* synthetic */ void OoO0OoOoOo0o0oO0O0(boolean r1) {
    }

    private final /* synthetic */ void o0O0Oo0oO0o0o0oOoO(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO r1) {
    }

    private final /* synthetic */ void o0O0oOo0o0OoOo0o0o(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO r1) {
    }

    private final /* synthetic */ void o0oOoO0O0oOoO0O0Oo(boolean r1) {
    }

    public o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o r2) {
        this.o0OoO0oO0oOoO0O0oO = 6;
        this.O0OoO0OoOoOo0oO0oO = new LinkedHashMap();
        this.oOo0Oo0oO0Oo0O0Oo0 = r2;
    }

    public /* synthetic */ o0OoO0oO0oOoO0O0oO(Object r1, Serializable r2, int r3) {
        this.o0OoO0oO0oOoO0O0oO = r3;
        this.oOo0Oo0oO0Oo0O0Oo0 = r1;
        this.O0OoO0OoOoOo0oO0oO = r2;
    }

    public o0OoO0oO0oOoO0O0oO(String r4, String r5, String r6, byte[] r7, Map r8) {
        this.o0OoO0oO0oOoO0O0oO = 8;
        this.O0OoO0OoOoOo0oO0oO = r5;
        Request.Builder r52 = new Request.Builder();
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21001);
        r4.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-65, 56, -65, 59, -65, 41}));
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1752);
        if (r4.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{78, 8, -89, 99, -45, -59, -23, -97})) == true) goto L5;
    L22:
        if (r8 == null) goto L27;
        Iterator r42 = r8.keySet().iterator();
    L25:
        if (r42.hasNext() == false) goto L27;
        String r62 = (String) r42.next();
        r52.addHeader(r62, (String) r8.get(r62));
    L27:
        this.oOo0Oo0oO0Oo0O0Oo0 = r52.url((String) this.O0OoO0OoOoOo0oO0oO).build();
        return;
    L5:
        if (r7 == null) goto L13;
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25523);
        String r64 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r63, new byte[]{25, -18, -116, -73, 70, 19, 35, 93, 17, -15, -120, -81, 68, 7, 34, 71, 17, 112, 8, -29, 4, 40, -126, 12, 65, 126, -96, -21, -48, 48, -24, 71, -12, 101, -6, 37, -3, 119, -2, -10, 127, 51, -65, -59, -33, -79, 111, -123});
        if (r8 == null) goto L11;
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15232);
        if (r8.containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{56, -103, 56, -76, 56, -74, 56, -83, 56, -69, 56, -79, 56, -88, 56, -16, 56, -122, 56, -86, 56, -96, 56, -76})) == false) goto L11;
        int r65 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9659;
        r64 = (String) r8.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r65, new byte[]{76, -114, -90, 9, 83, 93, 41, -19, 20, -87, 10, 8, 5, 71, 2, -76, 1, 24, 0, -33, 0, 35, -128, 76}));
    L11:
        RequestBody r43 = RequestBody.create(MediaType.get(r64), r7);
    L21:
        r52.post(r43);
        goto L22
    L13:
        if (TextUtils.isEmpty(r6) == true) goto L20;
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10780);
        String r72 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-5, -78, -5, -93, -5, -93, -5, -65, -5, -70, -5, -80, -5, -78, -5, -89, -5, -70, -5, -68, -5, -67, -5, -4, -5, -71, -5, -96, -5, -68, -5, -67, -5, -24, -5, -13, -5, -80, -5, -69, -5, -78, -5, -95, -5, -96, -5, -74, -5, -89, -5, -18, -5, -90, -5, -89, -5, -75, -5, -2, -5, -21});
        if (r8 == null) goto L19;
        int r02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17834;
        if (r8.containsKey(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{-19, -26, -10, -67, 123, 7, -67, -64, 94, -65, -81, 3, 87, -62, 43, -10, 21, -71, 10, -113, 5, 11, -126, -40})) == false) goto L19;
        int r73 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4350);
        r72 = (String) r8.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r73, new byte[]{13, 3, 13, 47, 13, 46, 13, 52, 13, 37, 13, 46, 13, 52, 13, 109, 13, 20, 13, 57, 13, 48, 13, 37}));
    L19:
        r43 = RequestBody.create(MediaType.get(r72), r6);
        goto L21
    L20:
        r43 = new FormBody.Builder().build();
        goto L21
    }

    public o0OoO0oO0oOoO0O0oO(String r2, LinkedHashMap r3) {
        this.o0OoO0oO0oOoO0O0oO = 7;
        this.O0OoO0OoOoOo0oO0oO = r2;
        this.oOo0Oo0oO0Oo0O0Oo0 = new LinkedHashMap(r3);
    }

    public o0OoO0oO0oOoO0O0oO(Appendable r2, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.O0O0o0OoOo0oO0oO0o r3) {
        this.o0OoO0oO0oOoO0O0oO = 11;
        this.oOo0Oo0oO0Oo0O0Oo0 = r2;
        this.O0OoO0OoOoOo0oO0oO = r3;
        r3.oOo0Oo0oO0Oo0O0Oo0();
    }
}
