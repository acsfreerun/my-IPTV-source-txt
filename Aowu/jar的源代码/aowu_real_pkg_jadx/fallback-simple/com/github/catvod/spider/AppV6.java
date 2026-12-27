package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import java.io.ByteArrayOutputStream;
import java.security.Key;
import java.security.KeyFactory;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class AppV6 extends Spider {
    public static int O0O0o0OoOo0oO0oO0o = 920932048;
    public JSONObject O0OoO0OoOoOo0oO0oO;
    public String O0o0oOoOo0oOoO0o0O;
    public final HashMap O0oOoOoO0O0O0O0o0O;
    public final HashMap o0o0o0oOoO0oOo0OoO;

    public AppV6() {
        this.O0OoO0OoOoOo0oO0oO = new JSONObject();
        this.O0oOoOoO0O0O0O0o0O = new HashMap();
        this.o0o0o0oOoO0oOo0OoO = new HashMap();
    }

    public static Key O0OoO0OoOoOo0oO0oO(String r5, boolean r6) {
        byte[] r52 = Base64.decode(r5, 0);
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 813324376;
        if (r0 != 813324376) goto L5;
        int r02 = O0O0o0OoOo0oO0oO0o + 102;
    L9:
        O0O0o0OoOo0oO0oO0o = r02 & (-2);
        byte[] r1 = {-85, -119, 85, -66, 42, -73};
        int r03 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3019;
        int r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 188410621;
        if (r2 != (-1437263243)) goto L16;
        int r22 = O0O0o0OoOo0oO0oO0o + 136;
    L19:
        O0O0o0OoOo0oO0oO0o = r22 & (-2);
        String r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, r1);
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1881568974);
        if (r12 != (-1881568974)) goto L26;
        int r13 = O0O0o0OoOo0oO0oO0o + 244;
    L28:
        O0O0o0OoOo0oO0oO0o = r13 & (-2);
        KeyFactory r05 = KeyFactory.getInstance(r04);
        if (r6 == false) goto L45;
        X509EncodedKeySpec r62 = new X509EncodedKeySpec(r52);
        switch(((-429533137) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1182741989: goto L41;
            case -429533137: goto L40;
            case 189756865: goto L39;
            case 422010232: goto L38;
            default: goto L35;
        };
    L35:
        int r53 = O0O0o0OoOo0oO0oO0o;
    L36:
        int r54 = r53 + 34;
    L37:
        O0O0o0OoOo0oO0oO0o = r54 & (-2);
        return r05.generatePublic(r62);
    L38:
        r53 = (O0O0o0OoOo0oO0oO0o + 148) & (-2);
        goto L36
    L39:
        r54 = O0O0o0OoOo0oO0oO0o + 198;
        goto L37
    L40:
        r54 = O0O0o0OoOo0oO0oO0o + 170;
        goto L37
    L41:
        r54 = ((O0O0o0OoOo0oO0oO0o + 130) & (-2)) + 72;
        goto L37
    L45:
        return r05.generatePrivate(new PKCS8EncodedKeySpec(r52));
    L26:
        if (r12 == (-703621416)) goto L29;
        r13 = O0O0o0OoOo0oO0oO0o + 198;
        goto L28
    L29:
        r13 = ((O0O0o0OoOo0oO0oO0o + 152) & (-2)) + 250;
        goto L28
    L16:
        if (r2 == (-149353047)) goto L21;
        if (r2 == 188410621) goto L20;
        r22 = O0O0o0OoOo0oO0oO0o + 118;
        goto L19
    L20:
        r22 = O0O0o0OoOo0oO0oO0o + 54;
        goto L19
    L21:
        r22 = O0O0o0OoOo0oO0oO0o + 242;
        goto L19
    L5:
        if (r0 != 897215242) goto L7;
        r02 = ((O0O0o0OoOo0oO0oO0o + 168) & (-2)) + 242;
        goto L9
    L7:
        if (r0 == 2127229607) goto L10;
        r02 = O0O0o0OoOo0oO0oO0o + 166;
        goto L9
    L10:
        r02 = ((O0O0o0OoOo0oO0oO0o + 140) & (-2)) + 140;
        goto L9
    }

    public static byte[] O0o0oOoOo0oOoO0o0O(byte[] r7, Key r8, int r9, int r10) {
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 637700319;
        if (r0 == (-1229886672)) goto L11;
        if (r0 != 637700319) goto L6;
        int r02 = O0O0o0OoOo0oO0oO0o + 94;
    L8:
        O0O0o0OoOo0oO0oO0o = r02 & (-2);
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-22612);
        String r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r1, new byte[]{25, 45, 25, 44, 25, 62, 25, 80, 25, 58, 25, 60, 25, 61, 25, 80, 25, 47, 25, 52, 25, 60, 25, 44, 25, 78, 25, 47, 25, 30, 25, 27, 25, 27, 25, 22, 25, 17, 25, 24});
        int r12 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 62515874;
        if (r12 != (-1641331382)) goto L15;
        int r13 = ((O0O0o0OoOo0oO0oO0o + 230) & (-2)) + 62;
    L18:
        O0O0o0OoOo0oO0oO0o = r13 & (-2);
        Cipher r04 = Cipher.getInstance(r03);
        int r14 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-934332857);
        if (r14 != (-934332857)) goto L25;
        int r15 = O0O0o0OoOo0oO0oO0o + 130;
    L27:
        O0O0o0OoOo0oO0oO0o = r15 & (-2);
        r04.init(r10, r8);
        ByteArrayOutputStream r82 = new ByteArrayOutputStream();
        int r102 = r7.length;
        int r2 = 0;
    L31:
        int r3 = r102 - r2;
        if (r3 <= 0) goto L54;
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2014475451;
        if (r4 == (-2056815313)) goto L42;
        if (r4 != 2014475451) goto L37;
        int r42 = O0O0o0OoOo0oO0oO0o + 42;
    L39:
        O0O0o0OoOo0oO0oO0o = r42 & (-2);
        int r32 = Math.min(r3, r9);
        byte[] r43 = r04.doFinal(r7, r2, r32);
        r82.write(r43, 0, r43.length);
        r2 = r2 + r32;
        int r33 = O0O0o0OoOo0oO0oO0o;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r33, 6, 7, 1, r33) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) != 0) goto L31;
        switch(((-427569441) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1082799320: goto L52;
            case -427569441: goto L51;
            case 292720084: goto L50;
            case 650537805: goto L49;
            default: goto L47;
        };
    L47:
        int r34 = O0O0o0OoOo0oO0oO0o + 102;
    L48:
        O0O0o0OoOo0oO0oO0o = r34 & (-2);
        goto L31
    L49:
        r34 = ((O0O0o0OoOo0oO0oO0o + 110) & (-2)) + 90;
        goto L48
    L50:
        r34 = ((O0O0o0OoOo0oO0oO0o + 86) & (-2)) + 236;
        goto L48
    L51:
        r34 = O0O0o0OoOo0oO0oO0o + 116;
        goto L48
    L52:
        r34 = ((O0O0o0OoOo0oO0oO0o + 150) & (-2)) + 60;
        goto L48
    L37:
        if (r4 == 2085119830) goto L40;
        r42 = O0O0o0OoOo0oO0oO0o + 98;
        goto L39
    L40:
        r42 = O0O0o0OoOo0oO0oO0o + 136;
        goto L39
    L42:
        r42 = O0O0o0OoOo0oO0oO0o + 222;
        goto L39
    L54:
        return r82.toByteArray();
    L25:
        if (r14 == 1445743102) goto L28;
        r15 = O0O0o0OoOo0oO0oO0o + 186;
        goto L27
    L28:
        r15 = O0O0o0OoOo0oO0oO0o + 134;
        goto L27
    L15:
        if (r12 == (-243869592)) goto L20;
        if (r12 == 62515874) goto L19;
        r13 = O0O0o0OoOo0oO0oO0o + 236;
        goto L18
    L19:
        r13 = O0O0o0OoOo0oO0oO0o + 18;
        goto L18
    L20:
        r13 = ((O0O0o0OoOo0oO0oO0o + 48) & (-2)) + 54;
        goto L18
    L6:
        if (r0 == 1992489037) goto L9;
        r02 = O0O0o0OoOo0oO0oO0o + 220;
        goto L8
    L9:
        r02 = O0O0o0OoOo0oO0oO0o + 84;
        goto L8
    L11:
        r02 = O0O0o0OoOo0oO0oO0o + 182;
        goto L8
    }

    public String categoryContent(String r6, String r7, boolean r8, HashMap<String, String> r9) {
        HashMap r82 = new HashMap();
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7388;
        r82.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{55, 55, 27, -60}), r7);
        int r02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-15218);
        r82.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{-10, -62, 123, 50, 61, -55}), r6);
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-6613);
        String r72 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r03, new byte[]{86, 24, 86, 23, 86, 26, 86, 8, 86, 8});
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27878;
        String r05 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[]{-75, 73, 90, -7, 45, 43, -106, -42, -53, 33});
        int r3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 17818;
        r82.put(r72, (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r05, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[0]), r9));
        int r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10013);
        String r06 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r2, new byte[]{-8, -81, -8, -68, -8, -85, -8, -81});
        int r32 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 1572;
        String r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r32, new byte[]{87, -43, 87, -58, 87, -47, 87, -43});
        int r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 21833;
        r82.put(r06, (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r22, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[0]), r9));
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25898;
        String r07 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r23, new byte[]{40, 16, 40, 29, 40, 18, 40, 27});
        int r33 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27234);
        String r24 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r33, new byte[]{85, 10, 85, 6, 85, 10, 85, 2});
        int r34 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-18295);
        r82.put(r07, (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r24, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r34, new byte[0]), r9));
        int r25 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15682);
        String r08 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r25, new byte[]{66, -111, 66, -116, 66, -117, 66, -103});
        int r35 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14045;
        String r26 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r35, new byte[]{-113, 26, -113, 7, -113, 0, -113, 18});
        int r36 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 28537;
        r82.put(r08, (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r26, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r36, new byte[0]), r9));
        int r27 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15645;
        String r09 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r27, new byte[]{30, -108, 30, -119, 30, -97, 30, -98, 30, -119});
        int r37 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7789;
        String r28 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r37, new byte[]{-35, -94, -35, -65, -35, -87, -35, -88, -35, -65});
        int r42 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-4358);
        r82.put(r09, (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r28, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r42, new byte[]{-4, -49, -4, -46, -4, -42, -4, -34}), r9));
        int r29 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 27298;
        String r010 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r29, new byte[]{55, -97, 55, -124, 55, -128, 55, -114, 55, -123});
        int r210 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-26230);
        r82.put(r010, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r210, new byte[0]));
        int r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-11603);
        r82.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{94, -46, 47, 43, -105, -34, -53, -80}), oOo0Oo0oO0Oo0O0Oo0());
        Iterator<Map.Entry<String, String>> r92 = r9.entrySet().iterator();
    L4:
        if (r92.hasNext() == false) goto L12;
        Map.Entry<String, String> r011 = r92.next();
        String r12 = r011.getKey();
        int r211 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-11717);
        if (r12.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r211, new byte[]{66, 96, 66, 111, 66, 98, 66, 112, 66, 112})) == true) goto L11;
        int r212 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25515);
        if (r12.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r212, new byte[]{-127, -30, -64, -77, -32, 5, -16, 81})) == true) goto L11;
        int r213 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6620);
        if (r12.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r213, new byte[]{82, 87, 82, 91, 82, 87, 82, 95})) == false) goto L4;
    L11:
        r82.put(r12, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(r011.getValue()));
        goto L4
    L12:
        StringBuilder r62 = new StringBuilder();
        r62.append(this.O0o0oOoOo0oOoO0o0O);
        int r012 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17671;
        r62.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r012, new byte[]{64, -36, 32, 15, -112, 10, -56, 49, 100, 121, -78, 110, 89, 103, -84, -28, -42, 47}));
        JSONObject r63 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(r62.toString(), r82, this.O0oOoOoO0O0O0O0o0O)));
        int r83 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-12265);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(r63.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r83, new byte[]{101, -118, -78, -106, -39, 15, -20, -36}))));
    }

    public String detailContent(List<String> r12) {
        HashMap r0 = this.o0o0o0oOoO0oOo0OoO;
        r0.clear();
        HashMap r1 = new HashMap();
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31119;
        String r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{86, -30, 43, 33});
        int r32 = 0;
        r1.put(r2, r12.get(0));
        int r22 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27114);
        String r122 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r22, new byte[]{92, -59, 92, -51});
        JSONObject r23 = new JSONObject();
        int r6 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9966;
        r23.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r6, new byte[]{-29, 75, -29, 86, -29, 82, -29, 90}), String.valueOf(System.currentTimeMillis()));
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2617);
        String r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r62, new byte[]{-99, -62, -99, -61, -99, -47, -99, -3, -99, -123});
        JSONObject r63 = this.O0OoO0OoOoOo0oO0oO;
        int r8 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-21516);
        r23.put(r5, r63.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{-69, 22, 93, -63, -82, -72, 87, 33, -85, -125})));
        int r7 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-20447);
        String r64 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r7, new byte[]{14, -13, 14, -29, 14, -5, 14, -35, 14, -13, 14, -7, 14, -13, 14, -31, 14, -14});
        JSONObject r72 = this.O0OoO0OoOoOo0oO0oO;
        int r9 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26684;
        r23.put(r64, r72.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r9, new byte[]{9, 17, 9, 0, 9, 27, 9, 60, 9, 21, 9, 30, 9, 23, 9, 4, 9, 24})));
        int r73 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21389);
        String r65 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r73, new byte[]{-74, -102, -74, -116, -74, -109, -74, -105, -74, -104, -74, -87, -74, -105, -74, -110, -74, -107});
        int r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25041;
        String r74 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r82, new byte[]{-38, -20, -38, -5, -38, -25, -38, -30, -38, -22, -38, -93, -38, -6, -38, -25, -38, -29, -38, -21});
        int r83 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11199);
        String r84 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r83, new byte[0]);
        HashMap r92 = this.O0oOoOoO0O0O0O0o0O;
        r23.put(r65, com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(r74, r84, r92));
        String r24 = r23.toString();
        int r75 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23461);
        byte[] r25 = r24.getBytes(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r75, new byte[]{-18, -107, -18, -107, -18, -124, -18, -18, -18, -4}));
        JSONObject r66 = this.O0OoO0OoOoOo0oO0oO;
        int r85 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 30653;
        r1.put(r122, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(O0o0oOoOo0oOoO0o0O(r25, O0OoO0OoOoOo0oO0oO(r66.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r85, new byte[]{14, -28, 14, -21})), true), 117, 1))));
        int r26 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25118);
        String r123 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r26, new byte[]{-91, 126, -91, 100, -91, 99, -91, 108, -91, 96});
        int r67 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24309);
        r1.put(r123, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r67, new byte[0]));
        int r124 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31760);
        String r125 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r124, new byte[]{-97, 84, -97, 78, -97, 79, -97, 67});
        JSONObject r27 = this.O0OoO0OoOoOo0oO0oO;
        int r76 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23534;
        String r68 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r76, new byte[]{-98, -75, -98, -82, -98, -84, -98, -95});
        int r77 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3791;
        r1.put(r125, r27.optString(r68, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r77, new byte[0])));
        int r28 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 10670;
        r1.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r28, new byte[]{118, 77, 118, 92, 118, 94, 118, 75}), oOo0Oo0oO0Oo0O0Oo0());
        StringBuilder r126 = new StringBuilder();
        r126.append(this.O0o0oOoOo0oOoO0o0O);
        int r69 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9651;
        r126.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r69, new byte[]{90, 75, 90, 18, 90, 82, 90, 75, 90, 18, 90, 13, 90, 0, 90, 1, 90, 11, 90, 59, 90, 0, 90, 1, 90, 16, 90, 5, 90, 13, 90, 8}));
        JSONObject r127 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(r126.toString(), r1, r92)));
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29814);
        JSONObject r128 = r127.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{85, 31, -86, -36, 85, 42, 42, -50}));
        int r610 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30595);
        JSONObject r129 = r128.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r610, new byte[]{-108, -121, -108, -98, -108, -107, -108, -82, -108, -104, -108, -97, -108, -105, -108, -98}));
        if (r129 != null) goto L6;
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9144;
        return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r02, new byte[0]);
    L6:
        oO0O0O0O0oOoO0O0Oo r29 = new oO0O0O0O0oOoO0O0Oo();
        int r78 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12837);
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(r29, r129.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r78, new byte[]{-99, -86, -99, -77, -99, -72, -99, -125, -99, -75, -99, -72})));
        int r79 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6773;
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(r29, r129.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r79, new byte[]{-23, -85, -23, -78, -23, -71, -23, -126, -23, -77, -23, -68, -23, -80, -23, -72})));
        int r611 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4429;
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(r29, r129.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r611, new byte[]{-96, -12, 80, 46, -88, 68, -44, 79, 106, 120, -75, 109, -38, -31})));
        int r710 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 19949;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(r29, r129.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r710, new byte[]{-82, -8, 87, 40, 43, -57, 21, -114, -118, -116, 69, 29, 34, -56, 17, 56, -120, -51, -60, 35, 98, 68, -79, 103})));
        int r711 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25227);
        String r612 = r129.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r711, new byte[]{33, 100, 16, -26, 8, 32, -124, 125, -62, 114, -31, 100, -16, -27, -8, 49, 124, 82}));
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) goto L10;
        r29.oO0O0O0O0oOoO0O0Oo(r612);
    L10:
        int r613 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24681);
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(r29, r129.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r613, new byte[]{-62, 23, 97, 95, -80, -4, -40, 19, 108, 95, 54, 118, -101, 104, 77, -10})));
        int r614 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11664;
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0(r29, r129.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r614, new byte[]{14, 110, 14, 118, 14, 126, 14, 68, 14, 125, 14, 111, 14, 123, 14, 126})));
        int r615 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23583);
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(r29, r129.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r615, new byte[]{-121, 76, -121, 85, -121, 94, -121, 101, -121, 72, -121, 95, -121, 87, -121, 91, -121, 72, -121, 81, -121, 73})));
        int r616 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 14086;
        String r14 = r129.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r616, new byte[]{34, -126, 34, -101, 34, -112, 34, -85, 34, -107, 34, -105, 34, -128, 34, -101, 34, -122}));
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() != 0) goto L14;
        r29.o0OoO0o0Oo0o0o0OoO(r14);
    L14:
        int r617 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-3240);
        String r15 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r617, new byte[]{-91, 84, -91, 77, -91, 70, -91, 125, -91, 65, -91, 77, -91, 76, -91, 86, -91, 71, -91, 76, -91, 86});
        int r712 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2655;
        String r16 = r129.optString(r15, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r712, new byte[0]));
        int r713 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24235;
        String r618 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r713, new byte[]{97, 24, -80, -15, -40, 45, -20, 84, -10, 99, -5, 50});
        int r86 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32487);
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(r29, r16.replace(r618, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r86, new byte[0])));
        int r619 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20769;
        JSONArray r1210 = r129.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r619, new byte[]{108, -126, 54, 21, 27, 89, 13, -63, 6, -70, -125, 21, -63, -33, 96, -122, 48, 27, -104, 95, 76, 111, 38, 101, -109, 89, -55, -13, -28, -83, -14, 1, -7, 73, -4, -3, -2, 62}));
        ArrayList r17 = new ArrayList();
        ArrayList r620 = new ArrayList();
        if (r1210 != null) goto L17;
    L22:
        int r1211 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6974;
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r29, TextUtils.join(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1211, new byte[]{86, -107, 43, 124, -107, -120}), r17));
        int r03 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 8629;
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0O0oO0O0oO0O0o0Oo(r29, TextUtils.join(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r03, new byte[]{82, 78, 82, 78, 82, 78}), r620));
        return com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(r29);
    L17:
        if (r32 >= r1210.length()) goto L22;
        JSONObject r714 = r1210.getJSONObject(r32);
        int r93 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 23586;
        String r87 = r714.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r93, new byte[]{1, 104, 1, 103, 1, 107, 1, 99}));
        int r10 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-16519);
        String r94 = r714.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r10, new byte[]{-79, -92, -79, -76, -79, -92, -79, -92, -79, -75, -79, -114, -79, -77, -79, -93, -79, -75}));
        if (TextUtils.isEmpty(r94) == true) goto L21;
        r0.put(r87, r94);
    L21:
        r17.add(r87);
        int r88 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 27896;
        r620.add(r714.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r88, new byte[]{-123, -56, -123, -49, -123, -47})));
        r32 = r32 + 1;
        goto L17
    }

    public String homeContent(boolean r21) {
        HashMap r1 = new HashMap();
        int r2 = 10;
        int r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8929);
        String r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{107, 19, -75, -36, 90, -78, 45, 9, -106, -40});
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-4368);
        r1.put(r3, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[0]));
        int r43 = 8;
        int r32 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26042;
        r1.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{-19, -18, -10, -75, -5, 17, 125, -41}), oOo0Oo0oO0Oo0O0Oo0());
        StringBuilder r33 = new StringBuilder();
        r33.append(this.O0o0oOoOo0oOoO0o0O);
        int r6 = 14;
        int r8 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11466);
        r33.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{-59, 82, 98, -56, -79, 105, -40, -128, 108, 57, 54, 74, -101, 99}));
        JSONObject r12 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(r33.toString(), r1, this.O0oOoOoO0O0O0O0o0O)));
        int r7 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26167;
        JSONArray r13 = r12.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r7, new byte[]{17, 3, 17, 6, 17, 19, 17, 6}));
        ArrayList r34 = new ArrayList();
        LinkedHashMap r72 = new LinkedHashMap();
        ArrayList r82 = new ArrayList();
        int r10 = 4;
        int r122 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15483);
        String r11 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r122, new byte[]{72, -98, 74, 46});
        int r123 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 180;
        r82.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r11, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r123, new byte[]{113, 93, 113, 64, 113, 68, 113, 76})));
        int r124 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25311;
        String r112 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r124, new byte[]{108, 56, 117, 113});
        int r132 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-24586);
        r82.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r112, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r132, new byte[]{-107, 61, -107, 60, -107, 33, -107, 38})));
        int r125 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-30115);
        String r113 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r125, new byte[]{-107, -25, 71, 95});
        int r133 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-9971);
        r82.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r113, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r133, new byte[]{37, 80, 37, 64, 37, 76, 37, 81, 37, 70})));
        int r126 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6842);
        String r114 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r126, new byte[]{-107, 48, -107, 44, -107, 57, -107, 57, -107, 41});
        int r134 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-10218);
        O0o0oOoOo0oOoO0o0O r9 = new O0o0oOoOo0oOoO0o0O(r114, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r134, new byte[]{-32, -119, 112, 1, 56, 93, -100, 121, 78, 124}), r82);
        String r83 = null;
        if (r13 == null) goto L68;
        int r115 = 0;
    L6:
        if (r115 >= r13.length()) goto L68;
        JSONObject r127 = r13.getJSONObject(r115);
        byte[] r14 = new byte[r6];
        r14 = {x03b2: FILL_ARRAY_DATA  (LINE:947), data: [108, 2, 54, 66, -101, 109, -51, -21, 102, -104, 51, 10, 25, -43} // fill-array;
        String r135 = r127.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-24647), r14));
        int r142 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14948);
        String r143 = r127.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r142, new byte[]{1, -80, 1, -68, 1, -74, 1, -94, 1, -97, 1, -81, 1, -93, 1, -82, 1, -87}));
        byte[] r15 = new byte[r10];
        r15 = {x03cc: FILL_ARRAY_DATA  (LINE:973), data: [13, -92, 31, -3} // fill-array;
        if (r143.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21605), r15)) == false) goto L20;
        int r5 = O0O0o0OoOo0oO0oO0o;
        if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r5, 104, 7, 1, r5) != 0) goto L17;
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 640849119;
        if (r52 != 640849119) goto L14;
        int r53 = O0O0o0OoOo0oO0oO0o + 216;
    L16:
        O0O0o0OoOo0oO0oO0o = r53 & (-2);
        goto L17
    L14:
        if (r52 == 934393018) goto L18;
        r53 = O0O0o0OoOo0oO0oO0o + 228;
        goto L16
    L18:
        r53 = O0O0o0OoOo0oO0oO0o + 172;
    L17:
        JSONArray r18 = r13;
        String r17 = r83;
    L67:
        r115 = r115 + 1;
        r83 = r17;
        r13 = r18;
        r2 = 10;
        r43 = 8;
        r6 = 14;
        r10 = 4;
        goto L6
    L20:
        r34.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r135, r143, r83));
        ArrayList r54 = new ArrayList();
        r54.add(r9);
        r17 = r83;
        int r84 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 97;
        JSONObject r85 = r127.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r84, new byte[]{-37, -119, -37, -124, -37, -115, -37, -104, -37, -94, -37, -104, -37, -123, -37, -119, -37, -104, -37, -109, -37, -103}));
        if (r85 == null) goto L66;
        Iterator<String> r128 = r85.keys();
    L24:
        if (r128.hasNext() == false) goto L66;
        String r144 = r128.next();
        byte[] r102 = new byte[r2];
        r102 = {x03e2: FILL_ARRAY_DATA  (LINE:995), data: [-31, -87, -16, -119, -8, 19, -4, 74, -2, 111} // fill-array;
        if (r144.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12700, r102)) == true) goto L35;
        byte[] r22 = new byte[r43];
        r22 = {x03ec: FILL_ARRAY_DATA  (LINE:1005), data: [-11, 108, 122, -31, 61, 46, 30, -57} // fill-array;
        if (r144.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-623), r22)) == true) goto L35;
        byte[] r23 = new byte[r43];
        r23 = {x03f4: FILL_ARRAY_DATA  (LINE:1013), data: [-11, -54, -6, -89, 125, 15, 62, -44} // fill-array;
        if (r144.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8576), r23)) == true) goto L35;
        byte[] r24 = new byte[r43];
        r24 = {x03fc: FILL_ARRAY_DATA  (LINE:1021), data: [58, 6, 58, 27, 58, 28, 58, 14} // fill-array;
        if (r144.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8083, r24)) == true) goto L35;
        JSONArray r182 = r13;
    L54:
        int r0 = O0O0o0OoOo0oO0oO0o;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r0, 28, 7, 1, r0) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) == 0) goto L57;
    L60:
        r13 = r182;
        r2 = 10;
        r43 = 8;
        goto L24
    L57:
        switch(((-883388936) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1771948685: goto L65;
            case -883388936: goto L64;
            case -394171046: goto L63;
            case 1428601016: goto L62;
            case 1718533796: goto L61;
            default: goto L58;
        };
    L58:
        int r02 = O0O0o0OoOo0oO0oO0o + 60;
    L59:
        O0O0o0OoOo0oO0oO0o = r02 & (-2);
        goto L60
    L61:
        r02 = O0O0o0OoOo0oO0oO0o + 76;
        goto L59
    L62:
        r02 = (O0O0o0OoOo0oO0oO0o & (-2)) + 32;
        goto L59
    L63:
        r02 = ((O0O0o0OoOo0oO0oO0o + 48) & (-2)) + 218;
        goto L59
    L64:
        r02 = O0O0o0OoOo0oO0oO0o + 140;
        goto L59
    L65:
        r02 = ((O0O0o0OoOo0oO0oO0o + 160) & (-2)) + 170;
    L35:
        String r25 = r85.optString(r144);
        if (TextUtils.isEmpty(r25) == false) goto L38;
        r2 = 10;
        goto L24
    L38:
        ArrayList r103 = new ArrayList();
        int r44 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8442);
        String[] r26 = r25.split(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r44, new byte[]{53, 8}));
        int r45 = r26.length;
        int r62 = 0;
    L39:
        if (r62 >= r45) goto L53;
        String r152 = r26[r62];
        r103.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r152, r152));
        r62 = r62 + 1;
        int r03 = O0O0o0OoOo0oO0oO0o;
        JSONArray r183 = r13;
        String[] r19 = r26;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r03, 2, 7, 1, r03) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) != 0) goto L52;
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 1772990850;
        if (r04 != (-1043280331)) goto L45;
        int r05 = O0O0o0OoOo0oO0oO0o + 216;
    L48:
        O0O0o0OoOo0oO0oO0o = r05 & (-2);
        goto L52
    L45:
        if (r04 == 307527439) goto L50;
        if (r04 == 1772990850) goto L49;
        r05 = O0O0o0OoOo0oO0oO0o + 98;
        goto L48
    L49:
        r05 = O0O0o0OoOo0oO0oO0o + 16;
        goto L48
    L50:
        r05 = O0O0o0OoOo0oO0oO0o + 118;
    L52:
        r13 = r183;
        r26 = r19;
        goto L39
    L53:
        r182 = r13;
        O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(r144, r144, r103, r54);
    L66:
        r18 = r13;
        r72.put(r135, r54);
    L68:
        String r172 = r83;
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) goto L72;
        return r172;
    L72:
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r34, r72);
    }

    public String homeVideoContent() {
        HashMap r0 = new HashMap();
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-9711);
        String r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{102, -109, -77, 28, 89, -46, -84, -71, 86, 0});
        int r5 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30956);
        r0.put(r2, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r5, new byte[0]));
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 2019;
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{5, -96, -126, -110, 65, 2, -96, -34}), oOo0Oo0oO0Oo0O0Oo0());
        StringBuilder r23 = new StringBuilder();
        r23.append(this.O0o0oOoOo0oOoO0o0O);
        int r6 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11507);
        r23.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r6, new byte[]{47, 24, 47, 65, 47, 1, 47, 24, 47, 94, 47, 89, 47, 83, 47, 82, 47, 79, 47, 104, 47, 65, 47, 94, 47, 83, 47, 82, 47, 88}));
        JSONObject r02 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(r23.toString(), r0, this.O0oOoOoO0O0O0O0o0O)));
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28143;
        JSONArray r03 = r02.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{-68, -53, 94, 54, 47, 95, -105, -12}));
        if (r03 != null) goto L5;
    L8:
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1076;
        return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[0]);
    L5:
        if (r03.length() <= 0) goto L8;
        JSONObject r04 = r03.getJSONObject(0);
        int r24 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 11361;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(r04.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r24, new byte[]{-9, -45, -9, -55, -9, -52, -9, -42, -9, -47}))));
    }

    public void init(Context r4, String r5) {
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2098728073;
        if (r0 != (-1330141004)) goto L5;
        int r02 = O0O0o0OoOo0oO0oO0o + 208;
    L8:
        O0O0o0OoOo0oO0oO0o = r02 & (-2);
        super.init(r4, r5);
        JSONObject r42 = new JSONObject(new String(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(r5))));
        this.O0OoO0OoOoOo0oO0oO = r42;
        byte[] r52 = {99, 82, 99, 84, 99, 75, 99, 77};
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1102007127);
        if (r03 == (-1428140286)) goto L21;
        if (r03 != (-1102007127)) goto L16;
        int r04 = O0O0o0OoOo0oO0oO0o + 10;
    L18:
        O0O0o0OoOo0oO0oO0o = r04 & (-2);
        String r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-5829), r52);
        int r05 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-787826910);
        if (r05 == (-1772483857)) goto L28;
        if (r05 == (-787826910)) goto L27;
        int r06 = O0O0o0OoOo0oO0oO0o + 112;
    L26:
        O0O0o0OoOo0oO0oO0o = r06 & (-2);
        this.O0o0oOoOo0oOoO0o0O = r42.optString(r53);
        JSONObject r43 = this.O0OoO0OoOoOo0oO0oO;
        int r54 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-1627137935);
        if (r54 != (-1627137935)) goto L32;
        int r55 = O0O0o0OoOo0oO0oO0o + 130;
    L36:
        O0O0o0OoOo0oO0oO0o = r55 & (-2);
        int r56 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3332);
        JSONObject r44 = r43.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r56, new byte[]{-10, -94, -10, -82, -10, -87, -10, -83, -10, -85, -10, -67, -10, -65}));
        if (r44 != null) goto L43;
        return;
    L43:
        switch((115635284 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o())) {
            case -1618307331: goto L50;
            case -170465855: goto L49;
            case 115635284: goto L48;
            case 410461766: goto L47;
            case 1042674425: goto L46;
            default: goto L44;
        };
    L44:
        int r57 = O0O0o0OoOo0oO0oO0o + 234;
    L45:
        O0O0o0OoOo0oO0oO0o = r57 & (-2);
        Iterator<String> r58 = r44.keys();
    L53:
        if (r58.hasNext() == false) goto L79;
        String r07 = r58.next();
        switch(((-1183569984) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1183569984: goto L61;
            case -24933991: goto L60;
            case 1208519574: goto L59;
            case 1541845562: goto L58;
            default: goto L56;
        };
    L56:
        int r1 = O0O0o0OoOo0oO0oO0o + 68;
    L57:
        O0O0o0OoOo0oO0oO0o = r1 & (-2);
        String r12 = r44.optString(r07);
        this.O0oOoOoO0O0O0O0o0O.put(r07, r12);
        O0O0o0OoOo0oO0oO0o = 34;
        if ((63 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o()) != 0) goto L53;
        switch((578367653 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o())) {
            case -1135272004: goto L72;
            case 362695135: goto L71;
            case 376274133: goto L70;
            case 578367653: goto L69;
            case 1290519388: goto L68;
            default: goto L66;
        };
    L66:
        int r08 = O0O0o0OoOo0oO0oO0o + 174;
    L67:
        O0O0o0OoOo0oO0oO0o = r08 & (-2);
        goto L53
    L68:
        r08 = O0O0o0OoOo0oO0oO0o + 212;
        goto L67
    L69:
        r08 = O0O0o0OoOo0oO0oO0o + 144;
        goto L67
    L70:
        r08 = O0O0o0OoOo0oO0oO0o + 30;
        goto L67
    L71:
        r08 = O0O0o0OoOo0oO0oO0o + 16;
        goto L67
    L72:
        r08 = ((O0O0o0OoOo0oO0oO0o + 212) & (-2)) + 32;
        goto L67
    L58:
        r1 = O0O0o0OoOo0oO0oO0o + 52;
        goto L57
    L59:
        r1 = ((O0O0o0OoOo0oO0oO0o + 172) & (-2)) + 112;
        goto L57
    L60:
        r1 = ((O0O0o0OoOo0oO0oO0o + 10) & (-2)) + 102;
        goto L57
    L61:
        r1 = O0O0o0OoOo0oO0oO0o + 242;
        goto L57
    L79:
        return;
    L46:
        r57 = ((O0O0o0OoOo0oO0oO0o + 48) & (-2)) + 164;
        goto L45
    L47:
        r57 = O0O0o0OoOo0oO0oO0o + 130;
        goto L45
    L48:
        r57 = O0O0o0OoOo0oO0oO0o + 110;
        goto L45
    L49:
        r57 = O0O0o0OoOo0oO0oO0o + 182;
        goto L45
    L50:
        r57 = ((O0O0o0OoOo0oO0oO0o + 220) & (-2)) + 162;
        goto L45
    L32:
        if (r54 != (-1589746037)) goto L34;
        r55 = ((O0O0o0OoOo0oO0oO0o + 196) & (-2)) + 216;
        goto L36
    L34:
        if (r54 == 906489959) goto L37;
        r55 = O0O0o0OoOo0oO0oO0o + 166;
        goto L36
    L37:
        r55 = ((O0O0o0OoOo0oO0oO0o + 84) & (-2)) + 222;
        goto L36
    L27:
        r06 = O0O0o0OoOo0oO0oO0o + 170;
        goto L26
    L28:
        r06 = ((O0O0o0OoOo0oO0oO0o + 162) & (-2)) + 160;
        goto L26
    L16:
        if (r03 == 2029416551) goto L19;
        r04 = O0O0o0OoOo0oO0oO0o + 186;
        goto L18
    L19:
        r04 = O0O0o0OoOo0oO0oO0o + 172;
        goto L18
    L21:
        r04 = O0O0o0OoOo0oO0oO0o + 20;
        goto L18
    L5:
        if (r0 == (-1328362981)) goto L10;
        if (r0 == 2098728073) goto L9;
        r02 = O0O0o0OoOo0oO0oO0o + 84;
        goto L8
    L9:
        r02 = O0O0o0OoOo0oO0oO0o + 228;
        goto L8
    L10:
        r02 = ((O0O0o0OoOo0oO0oO0o + 178) & (-2)) + 230;
        goto L8
    }

    public final JSONObject o0OoO0oO0oOoO0O0oO(String r10) {
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29398);
        if (r10.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{118, 86})) == true) goto L5;
        JSONObject r1 = this.O0OoO0OoOoOo0oO0oO;
        int r22 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-16711);
        Key r12 = O0OoO0OoOoOo0oO0oO(r1.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{124, -77, 62, 0})), false);
        int r3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 5424;
        String r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{95, -35, 47, -101, 23, -118, -117, -115, -59, -95, -30, -86, 113, 48, -72, -58, 92, 5, -82, 119, 87, 69, 43, -31, 21, -95, 10, -70, -123, 63, 66, -120, 33, 62, 16, -100, -120, 102, 68, 92, -94, 76, 81, 82, -88, -53, 84, 56, 42, 69, 21, 34, 10, -79, -123, 61, -62, -8, -31, 25, -16, -26, 120, 97, -68, 72, 94, 66, 47, 64, -105, -13, 75, -96, 37, -96, 18, -51, -119, 69});
        if (r10.contains(r32) == false) goto L10;
        String[] r102 = r10.split(r32, 2);
        int r33 = Integer.parseInt(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(r102[1]));
        String r6 = r102[0].substring(0, r33);
        int r8 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22806);
        r10 = new String(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(r6, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r8, new byte[]{-108, 90, -108, 75, -108, 75, -108, 77, -108, 13}), null)).concat(r102[0].substring(r33));
    L10:
        byte[] r103 = O0o0oOoOo0oOoO0o0O(Base64.decode(r10, 0), r12, 128, 2);
        int r23 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8752);
        return new JSONObject(new String(r103, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r23, new byte[]{-127, -19, -127, -19, -127, -4, -127, -106, -127, -124})));
    L5:
        return new JSONObject(r10);
    }

    public final String oOo0Oo0oO0Oo0O0Oo0() {
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1988409740);
        if (r0 != (-1988409740)) goto L5;
        int r02 = O0O0o0OoOo0oO0oO0o + 146;
    L7:
        O0O0o0OoOo0oO0oO0o = r02 & (-2);
        long r03 = System.currentTimeMillis();
        int r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1674488158);
        if (r2 != (-1674488158)) goto L13;
        int r22 = O0O0o0OoOo0oO0oO0o + 164;
    L15:
        O0O0o0OoOo0oO0oO0o = r22 & (-2);
        String r04 = String.valueOf(r03);
        JSONObject r1 = this.O0OoO0OoOoOo0oO0oO;
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27044;
        return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, r1.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{117, -21, 58, -84}))));
    L13:
        if (r2 == (-1509403530)) goto L16;
        r22 = O0O0o0OoOo0oO0oO0o + 224;
        goto L15
    L16:
        r22 = ((O0O0o0OoOo0oO0oO0o + 132) & (-2)) + 24;
        goto L15
    L5:
        if (r0 == 110975255) goto L8;
        r02 = O0O0o0OoOo0oO0oO0o + 218;
        goto L7
    L8:
        r02 = ((O0O0o0OoOo0oO0oO0o + 142) & (-2)) + 66;
        goto L7
    }

    public String playerContent(String r2, String r3, List<String> r4) {
        HashMap r42 = this.o0o0o0oOoO0oOo0OoO;
        if (r42.containsKey(r2) == false) goto L8;
        JSONObject r22 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(oO0o0O0oOoOoO0OoOo.o0o0oO0o0O0O0OoOo0(new StringBuilder(), (String) r42.get(r2), r3), this.O0oOoOoO0O0O0O0o0O));
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-9563);
        String r23 = r22.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r0, new byte[]{108, -74, 108, -80, 108, -83}));
        if (r23.isEmpty() == true) goto L8;
        r3 = r23;
    L8:
        return com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOo0OoOo0o0o0o0o(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(), 0), r3));
    }

    public String searchContent(String r3, boolean r4, String r5) {
        HashMap r42 = new HashMap();
        int r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 4736;
        r42.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r1, new byte[]{11, 73, 11, 94}), r5);
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-24024);
        String r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{99, -9, -79, -88, -40, -124});
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17104);
        r42.put(r53, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{116, 32}));
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11503;
        r42.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r13, new byte[]{-15, 17, -15, 1, -15, 31, -15, 18}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(r3));
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19939);
        String r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{94, -3, 47, 43, -105, -55, -53, -76, -27, -122});
        int r02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28619);
        r42.put(r32, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r02, new byte[0]));
        int r33 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 4953;
        r42.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[]{-75, -23, -38, -74, 109, 16, -74, -41}), oOo0Oo0oO0Oo0O0Oo0());
        StringBuilder r34 = new StringBuilder();
        r34.append(this.O0o0oOoOo0oOoO0o0O);
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-7679);
        r34.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r14, new byte[]{6, 118, 6, 47, 6, 111, 6, 118, 6, 42, 6, 60, 6, 56, 6, 43, 6, 58, 6, 49}));
        JSONObject r35 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(r34.toString(), r42, this.O0oOoOoO0O0O0O0o0O)));
        int r43 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28139;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(r35.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r43, new byte[]{-72, -121, -72, -125, -72, -107, -72, -127}))));
    }

    public String searchContent(String r3, boolean r4) {
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6907);
        String r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{109, 99});
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) goto L6;
        return null;
    L6:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) goto L10;
        return null;
    L10:
        return searchContent(r3, r4, r02);
    }
}
