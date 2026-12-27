package com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Process;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AiBot;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.MyCrypto;
import com.github.catvod.spider.SheQu123;
import com.github.catvod.spider.SheQugy;
import com.github.catvod.spider.SheQuwon;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoOo0OoO0O0Oo0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.OoOo0Oo0Oo0o0o0Oo0;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import com.google.gson.Gson;
import java.io.File;
import java.util.Calendar;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0OoO0OoOoOo0oO0oO implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;

    public /* synthetic */ O0OoO0OoOoOo0oO0oO(SheQuwon r1) {
        this.o0OoO0oO0oOoO0O0oO = 20;
    }

    private final void o0OoO0oO0oOoO0O0oO() {
        oOoO0O0O0o0oOoOoO0 r0 = oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0;
        monitor-enter(r0);
        r0.o0Oo0o0O0o0o0o0O0o();     // Catch: Throwable -> L8
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0Oo0o0OoOoO0O();     // Catch: Throwable -> L8
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(oOoO0O0O0o0oOoOoO0.o0o0o0OoOo0o0oO0oO());     // Catch: Throwable -> L8
        new File(oOoO0O0O0o0oOoOoO0.O0o0oOoOo0oOoO0o0O).delete();     // Catch: Throwable -> L8
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10283;     // Catch: Throwable -> L8
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{7, -6, -61, 1, -84, -8, 20, 82, -18, -8, 37, -36, 49, 110, 97, -100, 27, 105, -12, 127, 18, -40, 51, 107, -128, 79}));     // Catch: Throwable -> L8
        Thread.sleep(3000);     // Catch: Throwable -> L8 InterruptedException -> L10
    L11:
        Process.killProcess(Process.myPid());     // Catch: Throwable -> L8
        System.exit(0);     // Catch: Throwable -> L8
        monitor-exit(r0);
        return;
    L10:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    private final void oOo0Oo0oO0Oo0O0Oo0() {
        Object r0 = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0;
        monitor-enter(r0);
        File r1 = O0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO();     // Catch: Throwable -> L11
        if (r1.exists() == true) goto L7;
    L15:
        O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0 = O0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0();     // Catch: Throwable -> L11
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(r1, new Gson().toJson(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0));     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    L28:
        String r02 = Oo0OoOo0OoO0O0Oo0o.o0OoOoOo0O0OoOoOo0();     // Catch: Exception -> L19
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25014;     // Catch: Exception -> L19
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r02.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{20, -102, 20, -99, 20, -122, 20, -103})), null, null);     // Catch: Exception -> L19
        Thread.sleep(100);     // Catch: Exception -> L19
    L21:
        oO0Oo0o0oO0o0Oo0Oo.oOoO0O0O0o0oOoOoO0();
        OoOo0Oo0Oo0o0o0Oo0.o0o0o0oOoO0oOo0OoO().O0O0o0OoOo0oO0oO0o();
        int r12 = 1;
        if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO != null) goto L24;
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO = Executors.newScheduledThreadPool(1);
    L24:
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO.execute(new O0OoO0OoOoOo0oO0oO(23));
        AwInit.execute(new O0OoO0OoOoOo0oO0oO(r12));
        return;
    L19:
        e = move-exception;
        StringBuilder r13 = new StringBuilder();
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21931);
        r13.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-84, -114, -105, -79, -98, 117, 105, -56, -4, -20}));
        r13.append(e);
        SpiderDebug.log(r13.toString());
        goto L21
    L7:
        if (r1.isFile() == false) goto L15;
        if (O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0 != null) goto L13;
        O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0 = O0O0o0OoOo0oO0oO0o.oO0O0O0O0oOoO0O0Oo();     // Catch: Throwable -> L11
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r1 = 1;
        AlertDialog r3 = null;
        Activity r32 = null;
        r3 = null;
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 0: goto L193;
            case 1: goto L140;
            case 2: goto L138;
            case 3: goto L136;
            case 4: goto L132;
            case 5: goto L130;
            case 6: goto L202;
            case 7: goto L123;
            case 8: goto L121;
            case 9: goto L201;
            case 10: goto L56;
            case 11: goto L54;
            case 12: goto L46;
            case 13: goto L44;
            case 14: goto L42;
            case 15: goto L197;
            case 16: goto L35;
            case 17: goto L33;
            case 18: goto L31;
            case 19: goto L29;
            case 20: goto L15;
            case 21: goto L10;
            case 22: goto L7;
            default: goto L4;
        };
    L4:
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoOo0Oo0Oo0o0o0Oo0();
        return;
    L10:
        StringBuilder r0 = new StringBuilder();
        r0.append(SheQuwon.o0o0o0oOoO0oOo0OoO);
        String r02 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-54, -118, -54, -48, -54, -42, -54, -64, -54, -41, -54, -118, -54, -52, -54, -53, -54, -45, -54, -52, -54, -47, -54, -64, -54, -117, -54, -51, -54, -47, -54, -56, -54, -55}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4896), r0), null, SheQuwon.O0OoO0OoOoOo0oO0oO())).o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8201), new byte[]{2, 50, -127, 97, -64, -22, -32, 52, 112, 72, 56, 100, 28, 109, -114, 91, -57, 110, 99, -24, -79, -82, 88, -117})).o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5617), new byte[]{8, 126, 8, 104, 8, 102, 8, 126, 8, 105}));
        if (TextUtils.isEmpty(r02) == false) goto L13;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8770, new byte[]{60, 45, -20, 76, 47, 26, 52, 109, 43, 100, -36, 63, -26, -85, 50, -65}));
        return;
    L13:
        String r03 = r02.trim();
        ((ClipboardManager) AwInit.context().getSystemService(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4610, new byte[]{21, -106, 21, -104, 21, -98, 21, -122, 21, -109, 21, -97, 21, -110, 21, -128, 21, -103}))).setPrimaryClip(ClipData.newPlainText(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11112), new byte[]{24, -125, 24, -116, 24, -105, 24, -108}), r03));
        StringBuilder r12 = new StringBuilder();
        r12.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32108, new byte[]{-5, -73, -1, 73, -12, 113, 89, 92}));
        r12.append(r03);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(r12.toString());
        return;
    L15:
        String r04 = SheQuwon.o0o0o0oOoO0oOo0OoO;
        boolean r05 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0Oo0o0oO0o0Oo0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2613), new byte[]{-97, -124, -97, -99, -97, -97, -97, -103, -97, -126, -97, -87, -97, -124, -97, -112}), false);
        if (TextUtils.isEmpty(SheQuwon.getCookie()) == true) goto L213;
        if (r05 == true) goto L215;
        StringBuilder r2 = new StringBuilder();     // Catch: Exception -> L195
        r2.append(SheQuwon.o0o0o0oOoO0oOo0OoO);     // Catch: Exception -> L195
        r2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 15510, new byte[]{19, 19, 19, 72, 19, 77, 19, 90, 19, 74, 19, 22, 19, 89, 19, 83, 19, 81, 19, 86, 19, 93, 19, 94, 19, 94, 19, 31, 19, 90, 19, 71, 19, 65, 19, 65}));     // Catch: Exception -> L195
        String r22 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(r2.toString(), SheQuwon.O0OoO0OoOoOo0oO0oO(), new HashMap()).o0OoO0oO0oOoO0O0oO();     // Catch: Exception -> L195
        if (r22.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22103, new byte[]{-90, -38, -128, 87, -87, 26})) == false) goto L24;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14324), new byte[]{-79, 23, 68, 91, 107, -14, 77, 126, 100, 48}));     // Catch: Exception -> L195
    L22:
        r05 = true;
    L26:
        if (r05 == false) goto L214;
        String r06 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3298), new byte[]{-3, 62, 126, -53, 63, 60, 31, -64, -113, -95, -57, -75, 99, -124, -79, -98});     // Catch: Exception -> L195
        Boolean r23 = Boolean.TRUE;     // Catch: Exception -> L195
        long r6 = System.currentTimeMillis();     // Catch: Exception -> L195
        Calendar r33 = Calendar.getInstance();     // Catch: Exception -> L195
        r33.setTimeInMillis(r6);     // Catch: Exception -> L195
        r33.add(5, 1);     // Catch: Exception -> L195
        r33.set(11, 0);     // Catch: Exception -> L195
        r33.set(12, 0);     // Catch: Exception -> L195
        r33.set(13, 0);     // Catch: Exception -> L195
        r33.set(14, 0);     // Catch: Exception -> L195
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0o0o0OoOo0oO0o0O(r06, r23, r33.getTimeInMillis() - r6);     // Catch: Exception -> L195
        return;
    L214:
        return;
    L24:
        if (r22.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28352), new byte[]{-106, -49, -65, -128, -113, -93, -65, 45})) == false) goto L26;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10569), new byte[]{-39, -111, 44, -35, 37, -8, 12, -74, 60, -106, 12, 25}));     // Catch: Exception -> L195
    L216:
        return;
    L215:
        return;
    L213:
        return;
    L29:
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(SheQugy.O0o0oOoOo0oOoO0o0O(), SheQugy.O0O0o0OoOo0oO0oO0o);
        return;
    L31:
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(SheQugy.O0o0oOoOo0oOoO0o0O());
        return;
    L33:
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(SheQu123.O0OoO0OoOoOo0oO0oO());
        return;
    L35:
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(SheQu123.O0OoO0OoOoOo0oO0oO(), SheQu123.O0O0o0OoOo0oO0oO0o);
        return;
    L42:
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO();
        return;
    L44:
        com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
        return;
    L46:
        ThreadPoolExecutor r07 = AwInit.O0o0oOoOo0oOoO0o0O;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
        Application r08 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0OoO0o0o0oOo0oO0O();
        switch((581843239 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o())) {
            case -1406108249: goto L48;
            case -618941327: goto L48;
            case 133615357: goto L48;
            case 581843239: goto L48;
            case 781326074: goto L48;
            default: goto L48;
        };
    L48:
        File r09 = r08.getCacheDir();
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
        byte[] r24 = {-25, 16, -25, 6, -25, 21, -25, 16, -25, 5, -25, 16, -25, 19, -25, 16, -25, 2, -25, 20, -25, 95, -25, 21, -25, 19};
        int r34 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14493);
        switch((1257089285 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -866790963: goto L50;
            case 707293630: goto L50;
            case 1257089285: goto L50;
            case 1633937540: goto L50;
            case 1727116098: goto L50;
            default: goto L50;
        };
    L50:
        File r13 = new File(r09, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r34, r24));
        if (r13.exists() == false) goto L217;
        r13.delete();
        return;
    L217:
        return;
    L54:
        oOo0Oo0oO0Oo0O0Oo0();
        return;
    L56:
        ThreadPoolExecutor r010 = AwInit.O0o0oOoOo0oOoO0o0O;
    L64:
        e = move-exception;
        e.printStackTrace();
        return;
    L58:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) goto L61;
        r32 = AwInit.getActivity();     // Catch: Exception -> L64
    L61:
        if (r32 == null) goto L218;
        r32.finish();     // Catch: Exception -> L64
        return;
    L218:
        return;
    L121:
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.oO0oO0oOo0oO0oO0Oo.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O());
        return;
    L123:
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.oO0o0O0oOoOoO0OoOo.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O());
        return;
    L130:
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.o0Oo0o0O0o0o0o0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O());
        return;
    L132:
        AlertDialog r011 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
        if (r011 == null) goto L223;
        r011.dismiss();
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO = null;
        return;
    L223:
        return;
    L136:
        o0OoO0oO0oOoO0O0oO();
        return;
    L138:
        final boolean r012 = oOoO0O0O0o0oOoOoO0.OoO0oOoO0O0Oo0oO0o(Integer.parseInt(oOoO0O0O0o0oOoOoO0.oOoO0O0O0o0oOoOoO0()));
        final boolean r14 = oOoO0O0O0o0oOoOoO0.O0OoO0OoOoOo0oO0oO;
        AwInit.run(new oO0O0O0O0oOoO0O0Oo(r012, r14));
        return;
    L140:
        oOoO0O0O0o0oOoOoO0 r35 = oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0;
        monitor-enter(r35);
        int r013 = Integer.parseInt(oOoO0O0O0o0oOoOoO0.oOoO0O0O0o0oOoOoO0());     // Catch: Throwable -> L155 Exception -> L157
        if (oOoO0O0O0o0oOoOoO0.OoO0oOoO0O0Oo0oO0o(r013) == false) goto L146;
        monitor-exit(r35);
    L187:
        Oo0OoOo0OoO0O0Oo0o.o0o0oO0o0O0O0OoOo0.Oo0OoO0O0o0OoO0O0o();
        Thread.sleep(200);     // Catch: Throwable -> L196
    L189:
        Oo0OoOo0OoO0O0Oo0o.o0o0oO0o0O0O0OoOo0.OoO0O0Oo0o0OoOoO0O();
        return;
    L146:
        String r8 = r35.O0O0o0OoOo0oO0oO0o();     // Catch: Throwable -> L155 Exception -> L157
        if (r8.isEmpty() == false) goto L150;
        monitor-exit(r35);
        goto L187
    L150:
        String r10 = oO0Oo0o0oO0o0Oo0Oo.o0o0o0oOoO0oOo0OoO();     // Catch: Throwable -> L155 Exception -> L157
        if (r10.isEmpty() == false) goto L159;
        SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2118), new byte[]{101, -114, 101, -90, 101, -124, 101, -88, 101, -89, 101, -88, 101, -82, 101, -84, 101, -69, 101, -23, 101, -70, 101, -67, 101, -88, 101, -69, 101, -67, 101, -23, 101, -81, 101, -88, 101, -96, 101, -91, 101, -84, 101, -83, 101, -13, 101, -23, 101, -82, 101, -90, 101, -23, 101, -94, 101, -84, 101, -80, 101, -23, 101, -96, 101, -70, 101, -23, 101, -84, 101, -92, 101, -71, 101, -67, 101, -80}));     // Catch: Throwable -> L155 Exception -> L157
        monitor-exit(r35);
        goto L187
    L159:
        String r122 = O0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO().getAbsolutePath();     // Catch: Throwable -> L155 Exception -> L157
        if (oOoO0O0O0o0oOoOoO0.O0oOo0OoOo0o0o0o0o() == true) goto L162;
        r35.o0Oo0o0O0o0o0o0O0o();     // Catch: Throwable -> L155 Exception -> L157
        Thread.sleep(300);     // Catch: Throwable -> L155 Exception -> L157
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28171), new byte[]{-121, 102, -121, 108, -121, 106, -121, 105, -121, 101, -121, 32, -121, 52, -121, 55, -121, 56, -121, 44}).concat(r8));     // Catch: Throwable -> L155 Exception -> L157
        r35.o0OoO0oO0oOoO0O0oO = Runtime.getRuntime().exec(new String[]{r8, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9877, new byte[]{21, 105, 21, 39, 21, 42, 21, 41}), r10, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26670, new byte[]{45, 79, 45, 1, 45, 13, 45, 12, 45, 4, 45, 11, 45, 5}), r122, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21956, new byte[]{-117, -81, 69, -83, -94, -113, -47, 23, -24, -34, 116, 53, 58, 66, -99, 114}), oOoO0O0O0o0oOoOoO0.O0o0oOoOo0oOoO0o0O});     // Catch: Throwable -> L155 Exception -> L157
        new Thread(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(r35, r35.o0OoO0oO0oOoO0O0oO, 4)).start();     // Catch: Throwable -> L155 Exception -> L157
        r35.O0o0oOoOo0oOoO0o0O(r35.o0OoO0oO0oOoO0O0oO, oOoO0O0O0o0oOoOoO0.o0o0oO0o0O0O0OoOo0());     // Catch: Throwable -> L155 Exception -> L157
    L176:
        if (oOoO0O0O0o0oOoOoO0.OoO0oOoO0O0Oo0oO0o(r013) == true) goto L179;
        Thread.sleep(1000);     // Catch: Throwable -> L155 Exception -> L157
    L179:
        if (r35.o0OoO0oO0oOoO0O0oO == null) goto L181;
    L182:
        oOoO0O0O0o0oOoOoO0.OoO0oOoO0O0Oo0oO0o(r013);     // Catch: Throwable -> L155 Exception -> L157
    L183:
        monitor-exit(r35);
        goto L187
    L181:
        if (oOoO0O0O0o0oOoOoO0.O0OoO0OoOoOo0oO0oO == false) goto L183;
    L162:
        if (oOoO0O0O0o0oOoOoO0.O0OoO0OoOoOo0oO0oO == true) goto L173;
        File r4 = oOoO0O0O0o0oOoOoO0.oO0o0o0O0O0oOoOo0o(r8);     // Catch: Throwable -> L155 Exception -> L157
        if (r4 != null) goto L206;
        monitor-exit(r35);
        goto L187
    L206:
        System.load(r4.getAbsolutePath());     // Catch: Throwable -> L169
        oOoO0O0O0o0oOoOoO0.O0OoO0OoOoOo0oO0oO = true;     // Catch: Throwable -> L169
    L169:
        th = move-exception;
        StringBuilder r15 = new StringBuilder();     // Catch: Throwable -> L155 Exception -> L157
        r15.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12864, new byte[]{-68, 75, -34, 124, -17, 104, 119, -32, -69, -111, 93, -114, 46, -48, -105, 30, 75, -35, -91, -73, 82, -125, 41, 18, -108, -33}));     // Catch: Throwable -> L155 Exception -> L157
        r15.append(th);     // Catch: Throwable -> L155 Exception -> L157
        SpiderDebug.log(r15.toString());     // Catch: Throwable -> L155 Exception -> L157
    L173:
        MyCrypto.rungo(r122, r10, oOoO0O0O0o0oOoOoO0.O0o0oOoOo0oOoO0o0O);     // Catch: Throwable -> L155 Exception -> L157
    L155:
        th = move-exception;
        throw th;
    L157:
        e = move-exception;
        StringBuilder r16 = new StringBuilder();     // Catch: Throwable -> L155
        r16.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22732, new byte[]{-105, 109, 86, 58, -117, -41, -115, -50, -117, 73, -69, 68, 76, -8, 38, -5}));     // Catch: Throwable -> L155
        r16.append(e);     // Catch: Throwable -> L155
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(r16.toString());     // Catch: Throwable -> L155
        goto L187
    L193:
        Process.killProcess(Process.myPid());
        System.exit(0);
        return;
    L197:
        com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(AwInit.getActivity());     // Catch: Exception -> L39
        return;
    L39:
        e = move-exception;
        throw new RuntimeException(e);
    L201:
    L111:
        th = move-exception;
        if (th.getMessage() != null) goto L118;
        String r014 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1032), new byte[]{64, 11, -11, 14, 37, -97, 124, -26, 72, -62, -123, -36});
    L119:
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0O0o0o0oOo0o(r014);
        return;
    L118:
        r014 = th.getMessage();
        goto L119
    L68:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) goto L70;
        Activity r015 = null;
    L71:
        if (r015 != null) goto L73;
    L113:
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-1171), new byte[]{76, -16, -106, 79, -91, 84, -104, 7, -119, 60, -78, 75, 80, 101}));     // Catch: Throwable -> L111
        return;
    L73:
        if (r015.isFinishing() == true) goto L113;
        AiBot.O0o0oOoOo0oOoO0o0O();     // Catch: Throwable -> L111
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O r25 = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(r015, -11890462);     // Catch: Throwable -> L111
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L79;
    L80:
        TextView r62 = null;
    L82:
        r62.setVisibility(8);     // Catch: Throwable -> L111
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L86;
    L87:
        TextView r7 = null;
    L89:
        r7.setText(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9428, new byte[]{-19, 111, -50, -101}));     // Catch: Throwable -> L111
        r7.setOnClickListener(new o0o0o0OoOo0o0oO0oO(7));     // Catch: Throwable -> L111
        r7.setOnFocusChangeListener(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0oO0oOoO0O0oO(0));     // Catch: Throwable -> L111
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) goto L93;
    L91:
        LinearLayout r63 = null;
    L96:
        LinearLayout r72 = AiBot.O0OoO0OoOoOo0oO0oO(r015, r25);     // Catch: Throwable -> L111
        LinearLayout r016 = AiBot.oOo0Oo0oO0Oo0O0Oo0(r015, r25);     // Catch: Throwable -> L111
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) goto L100;
    L98:
        com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oOo0Oo0oO0Oo0O0Oo0 r017 = null;
    L103:
        com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.o0o0o0oOoO0oOo0OoO r64 = new com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.o0o0o0oOoO0oOo0OoO(r1);     // Catch: Throwable -> L111
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) goto L107;
    L110:
        AiBot.O0o0oOoOo0oOoO0o0O = r3;     // Catch: Throwable -> L111
        return;
    L107:
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0) goto L110;
        r3 = r25.o0o0o0OoOo0o0oO0oO(r017, r64, false);     // Catch: Throwable -> L111
        goto L110
    L100:
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0) goto L98;
        r017 = r25.oO0OoOoO0o0Oo0Oo0o(r72, r016, r63);     // Catch: Throwable -> L111
        goto L103
    L93:
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0) goto L91;
        r63 = r25.O0oOo0OoOo0o0o0o0o(r62, r7);     // Catch: Throwable -> L111
        goto L96
    L86:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) goto L87;
        r7 = r25.O0OoO0OoOoOo0oO0oO();     // Catch: Throwable -> L111
        goto L89
    L79:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) goto L80;
        r62 = r25.O0OoO0OoOoOo0oO0oO();     // Catch: Throwable -> L111
        goto L82
    L70:
        r015 = AwInit.getActivity();     // Catch: Throwable -> L111
        goto L71
    L202:
        com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo.o0o0o0OoOo0o0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14806, new byte[0]), false);     // Catch: Exception -> L127
        return;
    L127:
        e = move-exception;
        e.printStackTrace();
        return;
    L7:
        if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O == null) goto L211;
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoOo0Oo0Oo0o0o0Oo0();
        return;
    }

    public /* synthetic */ O0OoO0OoOoOo0oO0oO(int r1) {
        this.o0OoO0oO0oOoO0O0oO = r1;
    }
}
