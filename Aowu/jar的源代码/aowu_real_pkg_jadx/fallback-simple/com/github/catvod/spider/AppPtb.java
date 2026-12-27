package com.github.catvod.spider;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0oO0oOo0oO0oO0Oo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.regex.Pattern;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class AppPtb extends Spider {
    public static int o0OoO0o0Oo0o0o0OoO = 1262414466;
    public static volatile boolean oO0O0O0O0oOoO0O0Oo;
    public String O0O0o0OoOo0oO0oO0o;
    public String O0OoO0OoOoOo0oO0oO;
    public final String O0o0oOoOo0oOoO0o0O;
    public String O0oOoOoO0O0O0O0o0O;
    public String o0o0o0oOoO0oOo0OoO;
    public String[] o0o0oO0o0O0O0OoOo0;
    public JSONObject oO0o0O0O0o0o0oOo0o;
    public Pattern oOoO0O0O0o0oOoOoO0;

    public AppPtb() {
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 3065;
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{25, -86, 12, -107, 6, 4, -125, 72, 65, -90, 32, -31, 16, 72, -120, 89, 68, 108, 34, 118, 17, 111, -120, -30, -60, 49, -30, 80, -15, 62, 120, -32, -68, 62, -34, 74, -17, 114, -9, -22, -5, -81, -3, -120, -2, -33, 127, 27, 63, -46});
        int r12 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8987;
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{111, -2, 55, -87, -101, -45, 77, -107, 38, -99, -109, 15, -55, -39, -28, -86, -14, 12, 121, 79, -68, -18, 94, 32, -81, 67, 87, -12, -85, -72, 85, -123});
        this.O0o0oOoOo0oOoO0o0O = String.valueOf(new Random().nextInt(10000));
        String r0 = O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(216, "ﲊ縪㽶῾辁䞧⏃ᆾ袿쐭\ue24e煘룜\udc0e湁㜢鯌축\ue6a7\uf333秹㲍ḻ轶쟚揹놡墽ⰸ陸쭝旍늮夲⳺ᘚ譋엇\ue288焗뢊\udc0a湖띌\udbe3涯㚻鬈䶓⚮ጝ觎쒺扜ㅽ\u18ab\u0c74虒䌫ꇭ僶꠩퐄樨땼嫑괅훎欒㗃᪳贿䛄ꌗ퇝條됤\uda5c\ued4d\uf6a6ﭵ\ufdea纔뼾忿⾾韙䮓▯銙䤈ꓘ剦\ua97d哄⨄ᕏ諃䕱⊖ᄹ࣐萤쉦愣ヘ顼䱠ꙿ퍻\ue9e9\uf4b0稲㴁黎콴柕㏧馹첢显㍊᧴ಞ蘅썦懭ゕ\u180e౧ى͜ǅ胺쀩恊뀩\ud83a汷뙚\udb36\uedf2皰㬤鶆캵\ue75c\uf3d2秩㲛Ḅ་螤쏡憲낃堮걭혫歺뗈媺굘因ꬊ햜\uea87\uf53f難ﴩﻄ缹뿝\udfb0澰㟞鮾䶴⚛鍆䧕Ⓖ鉜䥴꒰刷ꥤ哐\uaa3c唋⫹ᔓ\u0af7ԋʆ脆삒怦ぞᡢీ虪䍫⇨邴䠋ꑙ툫\ue96b瓱먊\udd65滑㜙鯥䶐");
        this.O0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21495), r0);
        this.oO0o0O0O0o0o0oOo0o = new JSONObject();
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2890);
        String r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r13, new byte[]{100, -67, 100, -68, 100, -55, 100, -60, 100, -70, 100, -2, 100, -17, 100, -72, 100, -74, 100, -76, 100, -78, 100, -77, 100, -52, 100, -50, 100, -92, 100, -21, 100, -11, 100, -15, 100, -53, 100, -42, 100, -52, 100, -37, 100, -77, 100, -35, 100, -39, 100, -15, 100, -89, 100, -4, 100, -8, 100, -11, 100, -13, 100, -43});
        int r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-6724);
        this.o0o0oO0o0O0O0OoOo0 = new String[]{r02, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r2, new byte[]{97, -21, 97, -26, 97, -105, 97, -26, 97, -112, 97, -105, 97, -25, 97, -110, 97, -107, 97, -102, 97, -21, 97, -23, 97, -103, 97, -103, 97, -23, 97, -19, 97, -121, 97, -13, 97, -128, 97, -121, 97, -123, 97, -119, 97, -15, 97, -14, 97, -117, 97, -4, 97, -122, 97, -113, 97, -117, 97, -5, 97, -113, 97, -2})};
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31946);
        this.oOoO0O0O0o0oOoOoO0 = Pattern.compile(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r14, new byte[]{88, -64, 93, -26, 9, -48, 82, 52, 118, -3}));
    }

    public static void O0O0o0OoOo0oO0oO0o() {
        if (oO0O0O0O0oOoO0O0Oo == false) goto L6;
        return;
    L6:
        monitor-enter(AppPtb.class);
    L11:
        th = move-exception;
        throw th;
    L8:
        if (oO0O0O0O0oOoO0O0Oo == false) goto L13;
        monitor-exit(AppPtb.class);     // Catch: Throwable -> L11
        return;
    L13:
        File r2 = null;
    L17:
        th = th;
        File r3 = null;
    L174:
        if (r2 != null) goto L205;
    L178:
        StringBuilder r22 = new StringBuilder();     // Catch: Throwable -> L176
        r22.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9742), new byte[]{86, -75, -115, 119, -127, 118, 64, -19, 66, -28, 5, 57, 55, 10}));     // Catch: Throwable -> L176
        r22.append(th);     // Catch: Throwable -> L176
        String r0 = r22.toString();     // Catch: Throwable -> L176
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) goto L182;
        SpiderDebug.log(r0);     // Catch: Throwable -> L176
    L176:
        th = move-exception;
        if (r3 == null) goto L188;
        r3.delete();     // Catch: Throwable -> L11
    L188:
        throw th;     // Catch: Throwable -> L11
    L182:
        if (r3 == null) goto L184;
    L183:
        r3.delete();     // Catch: Throwable -> L11
    L184:
        monitor-exit(AppPtb.class);     // Catch: Throwable -> L11
        return;
    L205:
        r2.delete();     // Catch: Throwable -> L176
        goto L178
    L15:
        if (Build.CPU_ABI.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2851), new byte[]{-67, -103, 94, -29})) == false) goto L19;
        String r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10761), new byte[]{-57, -7, -57, -74});     // Catch: Throwable -> L17
    L20:
        String r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6427), new byte[]{-116, -37, 70, 58, 35, 91, 17, -5});     // Catch: Throwable -> L17
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) goto L23;
        JSONObject r42 = null;
    L24:
        String r43 = r42.optString(r32).trim();     // Catch: Throwable -> L17
        if (r43.isEmpty() == false) goto L29;
        monitor-exit(AppPtb.class);     // Catch: Throwable -> L11
        return;
    L29:
        int r5 = r43.lastIndexOf(59);     // Catch: Throwable -> L17
        if (r5 <= 0) goto L173;
        int r6 = 0;
        String r7 = r43.substring(0, r5).trim();     // Catch: Throwable -> L17
        String r44 = r43.substring(r5 + 1).trim();     // Catch: Throwable -> L17
        if (r7.isEmpty() == true) goto L171;
        if (r44.matches(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 16414, new byte[]{101, 89, 101, 50, 101, 47, 101, 59, 101, 99, 101, 47, 101, 100, 101, 67, 101, 47, 101, 68, 101, 95, 101, 121, 101, 49, 101, 48, 101, 127})) == false) goto L171;
        StringBuilder r52 = new StringBuilder();     // Catch: Throwable -> L17
        r52.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 17093, new byte[]{-127, 116, 64, -3, -96, 63, 80, 72, -88, 116, -44, 102, -22, 103, -11, 47}));     // Catch: Throwable -> L17
        r52.append(r32);     // Catch: Throwable -> L17
        r52.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 32722, new byte[]{-120, -115, 68, 34, -94, 71}));     // Catch: Throwable -> L17
        String r33 = r52.toString();     // Catch: Throwable -> L17
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) goto L38;
        File r53 = null;
    L40:
        if (r53.isFile() == true) goto L42;
    L46:
        StringBuilder r9 = new StringBuilder();     // Catch: Throwable -> L17
        r9.append(r33);     // Catch: Throwable -> L17
        r9.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19944, new byte[]{-124, -63, -124, -101, -124, -126, -124, -97}));     // Catch: Throwable -> L17
        String r34 = r9.toString();     // Catch: Throwable -> L17
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) goto L49;
        r3 = null;
    L193:
        String r92 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12801), new byte[]{-49, -30, -49, -59, -49, -48, -49, -58, -49, -98, -49, -13, -49, -42, -49, -43, -49, -47, -49, -54});     // Catch: Throwable -> L101
        StringBuilder r12 = new StringBuilder(125);     // Catch: Throwable -> L101
        r12.append("ᥢ\u1941ᥗ᥅᥇᥆᥈ᤇᤒᤈᤕᤄᤋ\u1975᥈᥎ᥛᥑ᥊᥏ᤛᥴᥭᤘᤆᤆᤛᤄᤈᤒᥦᥙᥡᤸ᤹ᤷᤫᥲ\u193f\u193c\u192eᤦ᥄ᥴᥳ\u196eᥤᥗ\u197a\u197cᥖ\u1975\u196fᤵ\u192cᤫᤠᤸᤦᤢᤳ᤺ᥚᥘ᤻ᤣᤡ᥀᥋ᤆᤀᤃᤂ᥆ᤢᤁᤀᤉᤎ᥉ᥟ\u193dᤕᤎᤔᤗᤜᥗ᥆\u1942᥍ᥚ\u1943ᥜ\u1941ᥞ\u197f\u196eᤞ\u192d\u192dᤫ᤻ᤡᥨᥳ\u1976ᥳᥭᥱ\u1977ᥠᤚ᤺᤺ᥳᥪ\u196eᥡ\u1976ᥧ\u1978ᥥ\u197aᥣ");     // Catch: Throwable -> L101
        Map r02 = Collections.singletonMap(r92, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12368), r12.toString()));     // Catch: Throwable -> L101
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) goto L55;
    L56:
        Response r03 = null;
    L191:
    L141:
        th = move-exception;
        if (r03 != null) goto L199;
    L169:
        throw th;     // Catch: Throwable -> L101
    L199:
        r03.close();     // Catch: Throwable -> L167
    L167:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L101
        goto L169
    L59:
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L62;
    L60:
        boolean r72 = false;
    L65:
        if (r72 == true) goto L67;
    L156:
        StringBuilder r54 = new StringBuilder();     // Catch: Throwable -> L141
        r54.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16883), new byte[]{-56, -61, -28, 39, -14, 87, 121, 120, -68, -2, -34, 33, -17, 2, -9, -3, -5, -95, -3, -122, 126, -128, -65, 24, -33, -50, -17, -89, 119, -49, 59, -109, -99, -108, -50, -118, 103, 16, -77, -45, 89, -80, -84, -114, 86, 19, -85, 27, -43, -5, -22, -81, 117, 14, -70, -33, 93, 60, 46, -56, -105, 108, -53, -117, -27, -99, 114, -66, 57, 33, -100, -22, 78, 125}));     // Catch: Throwable -> L141
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) goto L159;
    L162:
        r54.append(r6);     // Catch: Throwable -> L141
        throw new IOException(r54.toString());     // Catch: Throwable -> L141
    L159:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) goto L162;
        r6 = r03.code();     // Catch: Throwable -> L141
        goto L162
    L67:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) goto L70;
    L68:
        ResponseBody r73 = null;
    L73:
        if (r73 == null) goto L156;
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) goto L78;
    L76:
        ResponseBody r74 = null;
    L82:
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L85;
    L83:
        InputStream r75 = null;
    L196:
        FileOutputStream r93 = new FileOutputStream(r3);     // Catch: Throwable -> L143
        byte[] r122 = new byte[8192];     // Catch: Throwable -> L95
    L91:
        int r13 = r75.read(r122);     // Catch: Throwable -> L95
        if (r13 == (-1)) goto L97;
        r93.write(r122, 0, r13);     // Catch: Throwable -> L95
        goto L91
    L97:
        r93.close();     // Catch: Throwable -> L143
        r75.close();     // Catch: Throwable -> L141
        if (r03 == null) goto L104;
        r03.close();     // Catch: Throwable -> L101
    L104:
        if (r3.length() == 0) goto L140;
        if (r44.equalsIgnoreCase(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(r3)) == false) goto L140;
        if (r53.exists() == false) goto L115;
        if (r53.delete() == true) goto L115;
        throw new IOException(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5321, new byte[]{38, 16, 19, 76, -119, -16, -60, -86, -30, 8, 113, 87, -72, -71, 92, 56, 46, 73, 23, 51, -117, -5, 69, -95, -94, -110, -47, 29, 104, -39, 52, 63, 26, 75, -115, 55, 70, -27, 35, 36, 17, -42, -120, -72, -60, 30, 98, 81, 49, 58, -104, -31, -52, 47, -26, 65, 115, 99, -71, -23, -36, -74, -18, 27}));     // Catch: Throwable -> L101
    L115:
        if (r3.renameTo(r53) == false) goto L138;
    L116:
        String r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0OoO0o0o0oOo0oO0O().getCacheDir().getAbsolutePath() + File.separator;     // Catch: Throwable -> L101
        String r94 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10376, new byte[]{59, 36, 59, 106, 59, 127, 59, 99, 59, 116});     // Catch: Throwable -> L101
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L120;
    L123:
        File r95 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0OoO0o0o0oOo0oO0O().getCacheDir();     // Catch: Throwable -> L101
        StringBuilder r10 = new StringBuilder();     // Catch: Throwable -> L101
        r10.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5204, new byte[]{59, 37, 29, -28, 14, -75, 7, 11, 3, -54}));     // Catch: Throwable -> L101
        r10.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(10));     // Catch: Throwable -> L101
        File r05 = new File(r95, r10.toString());     // Catch: Throwable -> L101
    L133:
        th = move-exception;
        r2 = r05;
        th = th;
        goto L174
    L125:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) goto L129;
        oOoO0O0O0o0oOoOoO0.O0oOoOoO0O0O0O0o0O(r53, r05);     // Catch: Throwable -> L133
    L129:
        if (r44.equalsIgnoreCase(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(r05)) == false) goto L136;
        r05.setWritable(false, false);     // Catch: Throwable -> L133
        r05.setReadable(true, false);     // Catch: Throwable -> L133
        System.load(r05.getAbsolutePath());     // Catch: Throwable -> L133
        oO0O0O0O0oOoO0O0Oo = true;     // Catch: Throwable -> L133
        if (r3 == null) goto L184;
    L136:
        throw new IOException(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26731, new byte[]{-89, 105, -89, 70, -89, 83, -89, 78, -89, 81, -89, 66, -89, 7, -89, 75, -89, 78, -89, 69, -89, 85, -89, 70, -89, 85, -89, 94, -89, 7, -89, 68, -89, 72, -89, 87, -89, 94, -89, 7, -89, 106, -89, 99, -89, 18, -89, 7, -89, 74, -89, 78, -89, 84, -89, 74, -89, 70, -89, 83, -89, 68, -89, 79}));     // Catch: Throwable -> L133
    L120:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) goto L123;
        MyCrypto.o0OoO0oO0oOoO0O0oO(r04, r94);     // Catch: Throwable -> L101
        goto L123
    L138:
        throw new IOException(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15892), new byte[]{-1, -90, -1, -99, -1, -110, -1, -111, -1, -97, -1, -106, -1, -45, -1, -121, -1, -100, -1, -45, -1, -128, -1, -110, -1, -123, -1, -106, -1, -45, -1, -99, -1, -110, -1, -121, -1, -102, -1, -123, -1, -106, -1, -45, -1, -97, -1, -102, -1, -111, -1, -127, -1, -110, -1, -127, -1, -118}));     // Catch: Throwable -> L101
    L140:
        throw new IOException(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 900, new byte[]{18, 81, 18, 126, 18, 107, 18, 118, 18, 105, 18, 122, 18, 63, 18, 115, 18, 118, 18, 125, 18, 109, 18, 126, 18, 109, 18, 102, 18, 63, 18, 82, 18, 91, 18, 42, 18, 63, 18, 114, 18, 118, 18, 108, 18, 114, 18, 126, 18, 107, 18, 124, 18, 119}));     // Catch: Throwable -> L101
    L95:
        th = move-exception;
        r93.close();     // Catch: Throwable -> L147
    L149:
        throw th;     // Catch: Throwable -> L143
    L147:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L143
    L143:
        th = move-exception;
        if (r75 != null) goto L197;
    L155:
        throw th;     // Catch: Throwable -> L141
    L197:
        r75.close();     // Catch: Throwable -> L153
    L153:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L141
        goto L155
    L85:
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0) goto L83;
        r75 = r74.byteStream();     // Catch: Throwable -> L141
        goto L196
    L78:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) goto L76;
        r74 = r03.body();     // Catch: Throwable -> L141
        goto L82
    L70:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) goto L68;
        r73 = r03.body();     // Catch: Throwable -> L141
        goto L73
    L62:
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() != 0) goto L60;
        r72 = r03.isSuccessful();     // Catch: Throwable -> L141
        goto L65
    L55:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) goto L56;
        r03 = O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(r7, r02);     // Catch: Throwable -> L101
    L101:
        th = th;
        goto L174
    L49:
        r3 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(r34);     // Catch: Throwable -> L17
        goto L193
    L42:
        if (r53.length() <= 0) goto L46;
        if (r44.equalsIgnoreCase(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(r53)) == false) goto L46;
        r3 = null;
        goto L116
    L38:
        r53 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(r33);     // Catch: Throwable -> L17
    L171:
        throw new IOException(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-30789), new byte[]{-30, 38, 113, 89, -72, -19, 92, 44, -82, 74, 87, 122, -85, -19, 85, -28, -86, -116, -43, 16, 106, -52, 53, 53, 26, -40, -115, 50, 70, -117, -93, 57, 81, -61, 40, -73, 20, 24, 10, 84, -123, 104, -62, -12, -31, 102, -16, -10, 120, 3, -68, 100, 94, 59, -81, 71, -41, -63, 107, -9}));     // Catch: Throwable -> L17
    L173:
        throw new IOException(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 27152, new byte[]{73, 90, 73, 127, 73, 102, 73, 103, 73, 122, 73, 124, 73, 118, 73, 48, 73, 113, 73, 127, 73, 105, 73, 117, 73, 109, 73, 127, 73, 57, 73, 116, 73, 110, 73, 100, 73, 119, 73, 101, 73, 113, 73, 123, 73, 33, 73, 77, 73, 75, 73, 59}));     // Catch: Throwable -> L17
    L23:
        r42 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(r4);     // Catch: Throwable -> L17
        goto L24
    L19:
        r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26107), new byte[]{108, -108, 108, -44});     // Catch: Throwable -> L17
        goto L20
    }

    public static String O0o0oOoOo0oOoO0o0O(String r1, String r2, HashMap r3) {
        if (r3.containsKey(r1) == true) goto L5;
        return r2;
    L5:
        return (String) r3.get(r1);
    }

    public static String O0oOoOoO0O0O0O0o0O(int r2) {
        StringBuilder r0 = new StringBuilder();
        r0.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(r2 - 1));
        r0.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 14077, new byte[]{-43, 49}));
        return r0.toString();
    }

    public static native String decodeDramaDetail(byte[] r0, String r1, String r2);

    public static native String decodeDramaList(byte[] r0, int r1);

    public static native String decodePlayUrl(byte[] r0);

    public static native String decodeRsaPublic(byte[] r0, int r1);

    public static native byte[] encodeRsaRequest(long r0, String r2, String r3, String r4, String r5);

    public static native byte[] encodeSecureRequest(String r0, String r1, String r2, long r3, String r5);

    public static native boolean isNSFW(String r0);

    public static native boolean isVideo(String r0);

    public final HashMap O0OoO0OoOoOo0oO0oO() {
        byte[] r0 = oOo0Oo0oO0Oo0O0Oo0().toString().getBytes(StandardCharsets.UTF_8);
        byte[] r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-302), new byte[]{-90, -103, -90, -103, -90, -53, -90, -103, -90, -100, -90, -118, -90, -99, -90, -114, -90, -105, -90, -115, -90, -125, -90, -102, -90, -107, -90, -106, -90, -125, -90, -110}).getBytes();
        byte[] r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-22821), new byte[]{-10, 111, -10, 110, -10, 63, -10, 108, -10, 110, -10, 121, -10, 109, -10, 127, -10, 105, -10, 114, -10, 127, -10, 103, -10, 111, -10, 109, -10, 123, -10, 107}).getBytes();
        String r5 = null;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L6;
    L4:
        byte[] r02 = null;
    L10:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) goto L13;
        r5 = oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(r02);
    L13:
        JSONObject r03 = new JSONObject();
        r03.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24517), new byte[]{42, -40, 42, -56, 42, -40, 42, -54, 42, -63, 42, -34, 42, -22, 42, -50, 42, -44, 42, -64}), r5);
        HashMap r12 = new HashMap();
        r12.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-25182), new byte[]{63, 80, 63, 118, 63, 96, 63, 119, 63, 40, 63, 68, 63, 98, 63, 96, 63, 107, 63, 113}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30104), new byte[]{-68, -113, -68, -117, -68, -120, -68, -108, -68, -108, -68, -112, -68, -49, -68, -45, -68, -50, -68, -47, -68, -46, -68, -50, -68, -47}));
        r12.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8525, new byte[]{-72, -99, -72, -66, -72, -67, -72, -70, -72, -88, -72, -83}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 29387, new byte[]{-25, -100, -25, -116, -25, -113, -25, -110, -25, -112, -25, -101, -25, -102, -25, -114, -25, -100, -25, -101, -25, -103, -25, -39, -25, -101, -25, -125, -25, -100, -25, -100}));
        r12.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-9061), new byte[]{12, -3, 12, -47, 12, -48, 12, -54, 12, -37, 12, -48, 12, -54, 12, -109, 12, -22, 12, -57, 12, -50, 12, -37}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-30846), new byte[]{91, 18, 45, -55, -106, -84, 75, 2, -91, -34, -46, -72, 105, 12, 52, -62, 26, 50, 13, 66, 6, -8, -125, 100, 65, -49, -96, -95, 80, 6, -88, 90, 84, 33, -86, 45, -43, 101, -22, -21, -11, 32, -6, -46, -3, 35, 126, -51, 63, 32, -97, -105, 79, -96, 39, -98, 19, -109, -119, -41, 68, -59}));
        r12.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4198, new byte[]{-59, -86, -59, -81, -59, -72, -59, -74, -59, -77, -59, -71, -59, -118, -59, -69, -59, -88, -59, -69, -59, -73, -59, -87}), r03.toString());
        return r12;
    L6:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) goto L4;
        r02 = MyCrypto.aesCbcEncrypt(r0, r1, r3);
        goto L10
    }

    public String categoryContent(String r8, String r9, boolean r10, HashMap<String, String> r11) {
        HashMap r102 = new HashMap();
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26869);
        String r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{90, 87, -83, 114, -42, -18, 107, 33, -75, -47, -38, -72, -19, 18, 118, -47});
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3953;
        r102.put(r02, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-109, -80, 73, -16}));
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29879;
        r102.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{-24, 110, -12, 116, -6, 118, -3, 102, -2, -56, -1, 36, 127, -111}), r8);
        int r33 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-14930);
        r102.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r33, new byte[]{127, -55, 127, -40, 127, -34, 127, -36}), r9);
        int r34 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6001);
        String r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[]{-31, -20, -16, -94, -8, 2, 124, 124, 62, 107, 31, 104, 15, -29, -121, -79, -61, -93, 97, -119});
        int r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-23324);
        String r35 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r4, new byte[]{-118, 66, -118, 94, -118, 67, -118, 69});
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17951);
        r102.put(r2, O0o0oOoOo0oOoO0o0O(r35, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{-64, 124, -74, 14}), r11));
        int r36 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27656;
        String r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r36, new byte[]{101, 58, 101, 35, 101, 40, 101, 13, 101, 62, 101, 41, 101, 45});
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 21697;
        String r37 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r42, new byte[]{-49, -107, -49, -122, -49, -111, -49, -107});
        int r6 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16658);
        r102.put(r22, O0o0oOoOo0oOoO0o0O(r37, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r6, new byte[0]), r11));
        int r38 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21402);
        String r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r38, new byte[]{42, -36, 21, 58, 10, -50, 5, 25, 2, -53, 1, 59, 0, -51});
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14928);
        String r39 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{72, 68, 36, 117, -110, 100, -55, 98});
        int r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2034);
        r102.put(r23, O0o0oOoOo0oOoO0o0O(r39, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r53, new byte[0]), r11));
        int r24 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20034);
        String r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r24, new byte[]{124, 45, 62, 66, 31, 114, -113, -56, 71, -87, 35, -125, -111, -126, 72, -117});
        int r310 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 20908;
        String r25 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r310, new byte[]{16, -2, 16, -4, 16, -27, 16, -6, 16, -10, 16, -48, 16, -1, 16, -14, 16, -32, 16, -32});
        int r54 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4862;
        r102.put(r1, O0o0oOoOo0oOoO0o0O(r25, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[0]), r11));
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5645;
        String r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{-29, 83, -15, -3, 120, -83, 60, 61, 30, 87, -113, 120, 71, -2});
        int r13 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 955;
        String r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r13, new byte[]{118, 22, 118, 11, 118, 12, 118, 30});
        int r26 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-31192);
        r102.put(r03, O0o0oOoOo0oOoO0o0O(r82, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r26, new byte[0]), r11));
        byte[] r83 = o0o0o0oOoO0oOo0OoO(r102);
        StringBuilder r103 = new StringBuilder();
        r103.append(this.O0OoO0OoOoOo0oO0oO);
        int r112 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27066);
        r103.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r112, new byte[]{-26, -106, -26, -39, -26, -53, -26, -45, -26, -110, -26, -52, -26, -51, -26, -47, -26, -59, -26, -33, -26, -100, -26, -60, -26, -128, -26, -101, -26, -45, -26, -60, -26, -56, -26, -59, -26, -54, -26, -123, -26, -50, -26, -51, -26, -37, -26, -53, -26, -58, -26, -49, -26, -47, -26, -37}));
        byte[] r84 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oO0O0oO0O0oO0o(r103.toString(), r83, o0OoO0oO0oOoO0O0oO()));
        int r92 = Integer.parseInt(r9);
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) goto L7;
        return null;
    L7:
        return decodeDramaList(r84, r92);
    }

    public String detailContent(List<String> r6) {
        HashMap r0 = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28222);
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-112, 44, 72, 70}), r6.get(0));
        byte[] r02 = o0o0o0oOoO0oOo0OoO(r0);
        StringBuilder r1 = new StringBuilder();
        r1.append(this.O0OoO0OoOoOo0oO0oO);
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25721);
        r1.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r4, new byte[]{115, 3, 115, 77, 115, 92, 115, 69, 115, 3, 115, 92, 115, 94, 115, 67, 115, 88, 115, 67, 115, 3, 115, 90, 115, 25, 115, 3, 115, 72, 115, 94, 115, 77, 115, 65, 115, 77, 115, 3, 115, 75, 115, 73, 115, 88, 115, 104, 115, 73, 115, 88, 115, 77, 115, 69, 115, 64}));
        byte[] r03 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oO0O0oO0O0oO0o(r1.toString(), r02, o0OoO0oO0oOoO0O0oO()));
        String r62 = r6.get(0);
        JSONObject r12 = this.oO0o0O0O0o0o0oOo0o;
        int r22 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-7253);
        String r13 = r12.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r22, new byte[]{73, -52, 73, -47, 73, -49, 73, -56}));
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) goto L7;
        return null;
    L7:
        return decodeDramaDetail(r03, r62, r13);
    }

    public String homeContent(boolean r19) {
        ArrayList r1 = new ArrayList();
        LinkedHashMap r2 = new LinkedHashMap();
        StringBuilder r3 = new StringBuilder();
        r3.append(this.O0OoO0OoOoOo0oO0oO);
        r3.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-28548), new byte[]{-114, -17, -114, -95, -114, -80, -114, -87, -114, -17, -114, -91, -114, -72, -114, -17, -114, -74, -114, -13, -114, -17, -114, -77, -114, -91, -114, -93, -114, -75, -114, -78, -114, -87, -114, -76, -114, -71, -114, -17, -114, -76, -114, -95, -114, -89, -114, -17, -114, -84, -114, -87, -114, -77, -114, -76}));
        JSONObject r4 = new JSONObject(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(r3.toString(), O0OoO0OoOoOo0oO0oO()));
        int r32 = 8;
        String r42 = r4.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 21753, new byte[]{-65, -88, -65, -83, -65, -72, -65, -83}));
        if (r42.isEmpty() == true) goto L5;
        int r5 = 2;
        String r7 = null;
        if (r42.startsWith(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23939, new byte[]{88, -80})) == true) goto L22;
        String r6 = this.O0O0o0OoOo0oO0oO0o;
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) goto L12;
    L10:
        String r43 = null;
    L15:
        String r62 = this.o0o0oO0o0O0O0OoOo0[1];
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) goto L19;
    L17:
        r42 = null;
        goto L22
    L19:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) goto L17;
        r42 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(r43, r62);
        goto L22
    L12:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) goto L10;
        r43 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(r42, r6);
    L22:
        ArrayList r63 = new ArrayList();
        JSONArray r9 = new JSONArray(r42);
        int r44 = 0;
        int r10 = 0;
    L24:
        if (r10 >= r9.length()) goto L65;
        JSONObject r11 = r9.getJSONObject(r10);
        byte[] r13 = new byte[r5];
        r13 = {x030c: FILL_ARRAY_DATA  (LINE:781), data: [7, 21} // fill-array;
        String r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25139, r13);
        byte[] r132 = new byte[r32];
        r132 = {x0312: FILL_ARRAY_DATA  (LINE:787), data: [-20, -33, -20, -36, -20, -44, -20, -44} // fill-array;
        if (r12.equals(r11.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2419, r132))) == false) goto L34;
        String r122 = r11.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 12141, new byte[]{-10, -108, -10, -104, -10, -110, -10, -122, -10, -83, -10, -127}));
        String r133 = r11.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11972, new byte[]{-91, 62, -91, 50, -91, 56, -91, 44, -91, 0, -91, 46, -91, 33, -91, 40}));
        if (r122.isEmpty() == true) goto L34;
        if (r133.isEmpty() == true) goto L34;
        if (r133.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-12497), new byte[]{27, -106, 9, -50})) == true) goto L34;
        r1.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r122, r133, r7));
    L34:
        JSONArray r112 = r11.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25540), new byte[]{2, -21, 2, -3, 2, -5, 2, -20, 2, -15, 2, -9, 2, -10, 2, -21}));
        if (r112 == null) goto L64;
        int r123 = 0;
    L39:
        if (r123 >= r112.length()) goto L64;
        JSONArray r134 = r112.getJSONObject(r123).optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13403, new byte[]{-127, -106, -127, -114, -127, -122, -127, -81, -127, -115, -127, -106, -127, -110}));
        if (r134 == null) goto L63;
        int r14 = 0;
    L45:
        if (r14 >= r134.length()) goto L63;
        JSONObject r15 = r134.getJSONObject(r14);
        String r52 = r15.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6746, new byte[]{-83, -34, -83, -48, -83, -34, -83, -60, -83, -61}));
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) goto L49;
        boolean r53 = false;
    L50:
        if (r53 == false) goto L52;
    L51:
        JSONArray r17 = r9;
        int r16 = r10;
    L62:
        r14 = r14 + 1;
        r10 = r16;
        r9 = r17;
        r32 = 8;
        r44 = 0;
        goto L45
    L52:
        String r54 = r15.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17929), new byte[]{-79, 113, -79, 124}));
        byte[] r72 = new byte[r32];
        r72 = {x035e: FILL_ARRAY_DATA  (LINE:863), data: [44, -108, 44, -101, 44, -105, 44, -97} // fill-array;
        String r73 = r15.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26537, r72));
        if (TextUtils.isEmpty(r54) == true) goto L51;
        if (this.oOoO0O0O0o0oOoOoO0.matcher(r73).find() == true) goto L51;
        JSONObject r33 = r15.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3091), new byte[]{14, 83, -121, 119, -61, -6, 97, -93, -80, -111, 88, 56, 44, 85, 22, 125, 11, 105, 5, -30}));
        if (r33 != null) goto L60;
        String r34 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 36, new byte[r44]);
        r17 = r9;
        r16 = r10;
    L61:
        r63.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(r54, r73, r34, r15.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-10207), new byte[]{124, 127, 124, 104, 124, 96, 124, 108, 124, 127, 124, 102}))));
        goto L62
    L60:
        r17 = r9;
        r16 = r10;
        r34 = r33.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 11797, new byte[]{7, -22, 7, -6, 7, -20, 7, -15}));
        goto L61
    L49:
        r53 = isNSFW(r52);
    L63:
        r123 = r123 + 1;
        r10 = r10;
        r9 = r9;
        r32 = 8;
        r44 = 0;
    L64:
        r10 = r10 + 1;
        r9 = r9;
        r32 = 8;
        r44 = 0;
        r5 = 2;
        r7 = null;
        goto L24
    L65:
        ArrayList r35 = new ArrayList();
        int r45 = r1.size();
        int r55 = 0;
    L66:
        if (r55 >= r45) goto L72;
        Object r74 = r1.get(r55);
        r55 = r55 + 1;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO r75 = (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO) r74;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L70;
        String r76 = null;
    L71:
        Future r8 = AwInit.O0o0oOoOo0oOoO0o0O.submit(new oO0oO0oOo0oO0oO0Oo(this, r76, 1));
        Objects.requireNonNull(r76);
        Objects.requireNonNull(r8);
        r35.add(new AbstractMap.SimpleImmutableEntry(r76, r8));
        goto L66
    L70:
        r76 = r75.o0OoO0oO0oOoO0O0oO();
        goto L71
    L72:
        int r46 = r35.size();
        int r56 = 0;
    L73:
        if (r56 >= r46) goto L79;
        Object r77 = r35.get(r56);
        r56 = r56 + 1;
        Map.Entry r78 = (Map.Entry) r77;
        r2.put((String) r78.getKey(), (List) ((Future) r78.getValue()).get());     // Catch: Exception -> L77
        goto L73
    L79:
        return com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(r1, r63, r2);
    L5:
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(new ArrayList());
    }

    public void init(Context r10, String r11) {
        super.init(r10, r11);
        String r0 = null;
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) goto L5;
        JSONObject r102 = null;
    L6:
        this.oO0o0O0O0o0o0oOo0o = r102;
        int r103 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-791273135);
        if (r103 != (-791273135)) goto L9;
        int r104 = o0OoO0o0Oo0o0o0OoO + 82;
    L11:
        o0OoO0o0Oo0o0o0OoO = r104 & (-2);
        O0O0o0OoOo0oO0oO0o();
        if (oO0O0O0O0oOoO0O0Oo == true) goto L33;
        byte[] r112 = {12, -79, -122, 8, 67, 76, -95, -50, 80, -69, -88, 5, -44, 19, 106, 112, 53, 98, 26, -17, -115, 55};
        int r02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1911054600;
        if (r02 == 875653762) goto L22;
        if (r02 == 1911054600) goto L21;
        int r03 = o0OoO0o0Oo0o0o0OoO + 76;
    L20:
        o0OoO0o0Oo0o0o0OoO = r03 & (-2);
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 27484;
        switch(((-1288718636) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1288718636: goto L30;
            case -454033087: goto L29;
            case -283762399: goto L28;
            case 1469194487: goto L27;
            default: goto L25;
        };
    L25:
        int r1 = o0OoO0o0Oo0o0o0OoO + 206;
    L26:
        o0OoO0o0Oo0o0o0OoO = r1 & (-2);
        throw new Exception(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, r112));
    L27:
        r1 = o0OoO0o0Oo0o0o0OoO + 140;
        goto L26
    L28:
        r1 = ((o0OoO0o0Oo0o0o0OoO + 10) & (-2)) + 142;
        goto L26
    L29:
        r1 = ((o0OoO0o0Oo0o0o0OoO + 226) & (-2)) + 204;
        goto L26
    L30:
        r1 = o0OoO0o0Oo0o0o0OoO + 200;
        goto L26
    L21:
        r03 = o0OoO0o0Oo0o0o0OoO + 120;
        goto L20
    L22:
        r03 = o0OoO0o0Oo0o0o0OoO + 226;
        goto L20
    L33:
        JSONObject r105 = this.oO0o0O0O0o0o0oOo0o;
        byte[] r12 = {56, 40, 28, 79, -114, 99, 71, 124};
        int r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-31264);
        switch((2040104165 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o())) {
            case 439103040: goto L41;
            case 1274381360: goto L40;
            case 1446031826: goto L39;
            case 2017232489: goto L38;
            case 2040104165: goto L37;
            default: goto L35;
        };
    L35:
        int r3 = o0OoO0o0Oo0o0o0OoO + 192;
    L36:
        o0OoO0o0Oo0o0o0OoO = r3 & (-2);
        String r106 = r105.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, r12));
        switch(((-618144096) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o())) {
            case -618144096: goto L50;
            case -164154567: goto L49;
            case 161631198: goto L48;
            case 1054222271: goto L47;
            case 2011645201: goto L46;
            default: goto L44;
        };
    L44:
        int r13 = o0OoO0o0Oo0o0o0OoO + 8;
    L45:
        o0OoO0o0Oo0o0o0OoO = r13 & (-2);
        if (r106.isEmpty() == true) goto L54;
        this.O0OoO0OoOoOo0oO0oO = r106;
    L54:
        JSONObject r107 = this.oO0o0O0O0o0o0oOo0o;
        int r14 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 934505763;
        if (r14 != 934505763) goto L57;
        int r15 = o0OoO0o0Oo0o0o0OoO + 38;
    L61:
        o0OoO0o0Oo0o0o0OoO = r15 & (-2);
        String r108 = r107.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-18237), new byte[]{-40, 94, -40, 91, -40, 76}));
        int r16 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1119049283;
        if (r16 != 1119049283) goto L68;
        int r17 = o0OoO0o0Oo0o0o0OoO + 152;
    L72:
        o0OoO0o0Oo0o0o0OoO = r17 & (-2);
        if (r108.isEmpty() == true) goto L79;
        this.O0oOoOoO0O0O0O0o0O = r108;
    L79:
        JSONObject r109 = this.oO0o0O0O0o0o0oOo0o;
        byte[] r18 = {37, 34, 18, -63, 9, 43, 4, -38};
        switch((483403377 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -983213236: goto L88;
            case -784572424: goto L87;
            case 66849173: goto L86;
            case 483403377: goto L85;
            case 1516205619: goto L84;
            default: goto L81;
        };
    L81:
        int r32 = o0OoO0o0Oo0o0o0OoO;
    L82:
        int r33 = r32 + 180;
    L83:
        o0OoO0o0Oo0o0o0OoO = r33 & (-2);
        String r1010 = r109.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-31746), r18));
        if (r1010.isEmpty() == true) goto L92;
        this.o0o0oO0o0O0O0OoOo0 = r1010.split(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7624), new byte[]{110, 3}));
    L92:
        String r1011 = this.oO0o0O0O0o0o0oOo0o.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15154), new byte[]{-66, -87, -66, -66, -66, -68, -66, -66, -66, -93}));
        if (r1011.isEmpty() == true) goto L95;
        this.oOoO0O0O0o0oOoOoO0 = Pattern.compile(r1011);
    L95:
        JSONObject r1012 = this.oO0o0O0O0o0o0oOo0o;
        byte[] r19 = {118, 35, 59, 67, -99, -90};
        int r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 26663;
        switch(((-1885279355) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o())) {
            case -1885279355: goto L103;
            case -1610053285: goto L102;
            case 647629698: goto L101;
            case 1077025821: goto L100;
            case 1155524538: goto L99;
            default: goto L97;
        };
    L97:
        int r5 = o0OoO0o0Oo0o0o0OoO + 130;
    L98:
        o0OoO0o0Oo0o0o0OoO = r5 & (-2);
        String r1013 = r1012.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, r19));
        JSONObject r110 = this.oO0o0O0O0o0o0oOo0o;
        byte[] r42 = {-14, 93, -14, 71, -14, 77, -14, 28};
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22355;
        int r6 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-166592588);
        if (r6 == (-604465063)) goto L113;
        if (r6 != (-166592588)) goto L108;
        int r62 = o0OoO0o0Oo0o0o0OoO + 104;
    L110:
        o0OoO0o0Oo0o0o0OoO = r62 & (-2);
        String r43 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r52, r42);
        int r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1096813136;
        if (r53 == 377431470) goto L123;
        if (r53 != 1096813136) goto L118;
        int r54 = o0OoO0o0Oo0o0o0OoO + 118;
    L120:
        o0OoO0o0Oo0o0o0OoO = r54 & (-2);
        String r111 = r110.optString(r43);
        JSONObject r44 = this.oO0o0O0O0o0o0oOo0o;
        byte[] r63 = {90, -25, 90, -3, 90, -14};
        int r55 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28571;
        switch((1868171833 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o())) {
            case -1767020807: goto L132;
            case 95561959: goto L131;
            case 337801262: goto L130;
            case 670671207: goto L129;
            case 1868171833: goto L128;
            default: goto L126;
        };
    L126:
        int r7 = o0OoO0o0Oo0o0o0OoO + 170;
    L127:
        o0OoO0o0Oo0o0o0OoO = r7 & (-2);
        String r56 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r55, r63);
        switch((2000649644 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1687856101: goto L141;
            case -814841128: goto L140;
            case -171413993: goto L139;
            case 1676742434: goto L138;
            case 2000649644: goto L137;
            default: goto L135;
        };
    L135:
        int r64 = o0OoO0o0Oo0o0o0OoO + 52;
    L136:
        o0OoO0o0Oo0o0o0OoO = r64 & (-2);
        String r45 = r44.optString(r56);
        JSONObject r57 = this.oO0o0O0O0o0o0oOo0o;
        byte[] r65 = {117, -118, 117, -104, 117, -116};
        switch((117237690 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1059690606: goto L150;
            case -1055820971: goto L149;
            case -282270542: goto L148;
            case 117237690: goto L147;
            case 231287580: goto L146;
            default: goto L144;
        };
    L144:
        int r72 = o0OoO0o0Oo0o0o0OoO + 2;
    L145:
        o0OoO0o0Oo0o0o0OoO = r72 & (-2);
        String r34 = r57.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 2111, r65)).replace(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 9112, new byte[]{108, -12}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10738), new byte[0]));
        StringBuilder r1014 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r1013);
        r1014.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18232), new byte[]{-44, 73, -44, 72, -44, 75, -44, 74, -44, 77, -44, 76}));
        r1014.append(r111);
        r1014.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22058), new byte[]{-29, 103, -29, 103, -29, 103, -29, 103, -29, 103, -29, 103}));
        r1014.append(r45);
        r1014.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28250, new byte[]{8, 72, 4, 5, -126, 35, -63, 37, 96, -84, 48, 104}));
        r1014.append(r34);
        String r1015 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(r1014.toString(), this.o0o0oO0o0O0O0OoOo0[0]).getBytes(StandardCharsets.UTF_8));
        this.O0O0o0OoOo0oO0oO0o = r1015.substring(0, 16).concat(r1015.substring(r1015.length() - 16)).toUpperCase();
        String r1016 = this.oO0o0O0O0o0o0oOo0o.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11494, new byte[]{-107, 25, 74, -36, -91, 46, -46, -56}));     // Catch: Exception -> L163
        if (r1016.isEmpty() == true) goto L164;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L158;
        String r1017 = null;
    L159:
        String r1018 = new JSONObject(r1017).optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27829), new byte[]{-7, -38, -7, -48, -7, -47, -7, -36, -7, -45, -7, -43}));     // Catch: Exception -> L163
        if (r1018.isEmpty() == true) goto L164;
        this.O0OoO0OoOoOo0oO0oO = r1018;     // Catch: Exception -> L163
        goto L164
    L158:
        r1017 = O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r1016, null, null);     // Catch: Exception -> L163
    L164:
        long r35 = System.currentTimeMillis();
        String r73 = O0oOoOoO0O0O0O0o0O(16);
        String r58 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r35 + r73, this.O0oOoOoO0O0O0O0o0O);
        String r66 = O0oOoOoO0O0O0O0o0O(16);
        String r8 = O0oOoOoO0O0O0O0o0O(16);
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) goto L167;
        byte[] r1019 = null;
    L168:
        HashMap r113 = o0OoO0oO0oOoO0O0oO();
        r113.putAll(o0OoO0oO0oOoO0O0oO());
        StringBuilder r114 = new StringBuilder();
        r114.append(this.O0OoO0OoOoOo0oO0oO);
        r114.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-15490), new byte[]{-123, 102, 66, -59, 33, 34, 16, -64, -120, 123, -60, 92, 98, 32, 49, 37, -104, -29, 76, 43, 38, 79, 19, 116, 9, -89, -124, -91, -62, 18, -31, 65, 112, -73, -72, 54, 92, 73, 46, 125, -105, 108}));
        byte[] r1020 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oO0O0oO0O0oO0o(r114.toString(), r1019, r113));
        int r115 = this.oO0o0O0O0o0o0oOo0o.optInt(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29800), new byte[]{93, 99, 93, 124, 93, 96}), 1);
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() != 0) goto L172;
        r0 = decodeRsaPublic(r1020, r115);
    L172:
        this.o0o0o0oOoO0oOo0OoO = r0;
        return;
    L167:
        r1019 = encodeRsaRequest(r35, r58, r66, r73, r8);
        goto L168
    L146:
        r72 = ((o0OoO0o0Oo0o0o0OoO + 110) & (-2)) + 138;
        goto L145
    L147:
        r72 = o0OoO0o0Oo0o0o0OoO + 130;
        goto L145
    L148:
        r72 = ((o0OoO0o0Oo0o0o0OoO + 166) & (-2)) + 252;
        goto L145
    L149:
        r72 = o0OoO0o0Oo0o0o0OoO + 48;
        goto L145
    L150:
        r72 = ((o0OoO0o0Oo0o0o0OoO + 10) & (-2)) + 40;
        goto L145
    L137:
        r64 = o0OoO0o0Oo0o0o0OoO + 174;
        goto L136
    L138:
        r64 = ((o0OoO0o0Oo0o0o0OoO + 48) & (-2)) + 102;
        goto L136
    L139:
        r64 = ((o0OoO0o0Oo0o0o0OoO + 70) & (-2)) + 226;
        goto L136
    L140:
        r64 = ((o0OoO0o0Oo0o0o0OoO + 154) & (-2)) + 224;
        goto L136
    L141:
        r64 = ((o0OoO0o0Oo0o0o0OoO + 126) & (-2)) + 238;
        goto L136
    L128:
        r7 = o0OoO0o0Oo0o0o0OoO + 64;
        goto L127
    L129:
        r7 = ((o0OoO0o0Oo0o0o0OoO + 214) & (-2)) + 232;
        goto L127
    L130:
        r7 = o0OoO0o0Oo0o0o0OoO + 226;
        goto L127
    L131:
        r7 = o0OoO0o0Oo0o0o0OoO + 46;
        goto L127
    L132:
        r7 = o0OoO0o0Oo0o0o0OoO + 120;
        goto L127
    L118:
        if (r53 == 1926093045) goto L121;
        r54 = o0OoO0o0Oo0o0o0OoO + 124;
        goto L120
    L121:
        r54 = ((o0OoO0o0Oo0o0o0OoO + 4) & (-2)) + 52;
        goto L120
    L123:
        r54 = ((o0OoO0o0Oo0o0o0OoO + 110) & (-2)) + 208;
        goto L120
    L108:
        if (r6 == 427181019) goto L111;
        r62 = o0OoO0o0Oo0o0o0OoO + 182;
        goto L110
    L111:
        r62 = o0OoO0o0Oo0o0o0OoO + 228;
        goto L110
    L113:
        r62 = o0OoO0o0Oo0o0o0OoO + 206;
        goto L110
    L99:
        r5 = ((o0OoO0o0Oo0o0o0OoO + 244) & (-2)) + 110;
        goto L98
    L100:
        r5 = o0OoO0o0Oo0o0o0OoO + 84;
        goto L98
    L101:
        r5 = ((o0OoO0o0Oo0o0o0OoO + 168) & (-2)) + 100;
        goto L98
    L102:
        r5 = o0OoO0o0Oo0o0o0OoO + 246;
        goto L98
    L103:
        r5 = o0OoO0o0Oo0o0o0OoO + 146;
        goto L98
    L84:
        r33 = o0OoO0o0Oo0o0o0OoO + 90;
        goto L83
    L85:
        r33 = o0OoO0o0Oo0o0o0OoO + 228;
        goto L83
    L86:
        r32 = (o0OoO0o0Oo0o0o0OoO + 146) & (-2);
        goto L82
    L87:
        r33 = o0OoO0o0Oo0o0o0OoO + 200;
        goto L83
    L88:
        r33 = o0OoO0o0Oo0o0o0OoO + 246;
        goto L83
    L68:
        if (r16 != 1360753537) goto L70;
        r17 = ((o0OoO0o0Oo0o0o0OoO + 52) & (-2)) + 174;
        goto L72
    L70:
        if (r16 == 2062920248) goto L73;
        r17 = o0OoO0o0Oo0o0o0OoO + 246;
        goto L72
    L73:
        r17 = ((o0OoO0o0Oo0o0o0OoO + 8) & (-2)) + 250;
        goto L72
    L57:
        if (r14 != 947863770) goto L59;
        r15 = ((o0OoO0o0Oo0o0o0OoO + 80) & (-2)) + 182;
        goto L61
    L59:
        if (r14 == 1076588692) goto L62;
        r15 = o0OoO0o0Oo0o0o0OoO + 150;
        goto L61
    L62:
        r15 = ((o0OoO0o0Oo0o0o0OoO + 216) & (-2)) + 110;
        goto L61
    L46:
        r13 = o0OoO0o0Oo0o0o0OoO + 236;
        goto L45
    L47:
        r13 = ((o0OoO0o0Oo0o0o0OoO + 222) & (-2)) + 192;
        goto L45
    L48:
        r13 = o0OoO0o0Oo0o0o0OoO + 114;
        goto L45
    L49:
        r13 = o0OoO0o0Oo0o0o0OoO + 252;
        goto L45
    L50:
        r13 = o0OoO0o0Oo0o0o0OoO + 54;
        goto L45
    L37:
        r3 = o0OoO0o0Oo0o0o0OoO + 232;
        goto L36
    L38:
        r3 = o0OoO0o0Oo0o0o0OoO + 146;
        goto L36
    L39:
        r3 = o0OoO0o0Oo0o0o0OoO + 164;
        goto L36
    L40:
        r3 = (o0OoO0o0Oo0o0o0OoO & (-2)) + 108;
        goto L36
    L41:
        r3 = ((o0OoO0o0Oo0o0o0OoO + 44) & (-2)) + 150;
        goto L36
    L9:
        if (r103 == (-162072825)) goto L12;
        r104 = o0OoO0o0Oo0o0o0OoO + 160;
        goto L11
    L12:
        r104 = o0OoO0o0Oo0o0o0OoO + 120;
        goto L11
    L5:
        r102 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(r11);
        goto L6
    }

    public final HashMap o0OoO0oO0oOoO0O0oO() {
        switch((1476779090 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o())) {
            case -1035333018: goto L9;
            case 1104798896: goto L8;
            case 1476779090: goto L7;
            case 2099586919: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = o0OoO0o0Oo0o0o0OoO + 212;
    L5:
        o0OoO0o0Oo0o0o0OoO = r0 & (-2);
        if (TextUtils.isEmpty(this.o0o0o0oOoO0oOo0OoO) == false) goto L13;
        String r02 = this.O0oOoOoO0O0O0O0o0O;
        o0OoO0o0Oo0o0o0OoO = 36;
    L14:
        JSONObject r1 = oOo0Oo0oO0Oo0O0Oo0();
        long r2 = System.currentTimeMillis();
        String r4 = O0oOoOoO0O0O0O0o0O(16);
        String r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2 + r4 + r1.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-21194), new byte[]{122, 117, -67, 64, -34, -16, 111, 48})), r02);
        StringBuilder r6 = new StringBuilder();
        r6.append(r2);
        r6.append(r4);
        String r62 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(r6.toString(), this.o0o0oO0o0O0O0OoOo0[1]);
        r1.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3316, new byte[]{-105, 48, -53, -56, 101, -73}), r03);
        r1.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3056, new byte[]{-14, 9, -14, 26, -14, 21, -14, 31, -14, 20, -14, 22, -14, 36, -14, 8, -14, 15, -14, 9}), r4);
        r1.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20230, new byte[]{90, 112, 90, 109, 90, 105, 90, 97, 90, 119, 90, 112, 90, 101, 90, 105, 90, 116}), r2);
        r1.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 6729, new byte[]{-111, -110, -111, -120, -111, -122, -111, -45}), r62.substring(0, 8));
        r1.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18594), new byte[]{-9, -112, -9, -117, -9, -122, -9, -45}), r62.substring(8));
        byte[] r12 = r1.toString().getBytes(StandardCharsets.UTF_8);
        byte[] r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11015, new byte[]{60, -88, 60, -87, 60, -8, 60, -85, 60, -87, 60, -66, 60, -86, 60, -72, 60, -82, 60, -75, 60, -72, 60, -96, 60, -88, 60, -86, 60, -68, 60, -84}).getBytes();
        byte[] r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25209), new byte[]{83, 14, -87, -47, -44, -17, -22, 11, 117, 82, 58, -24, 29, 42, -114, -45, 71, 48, -93, -47, -47, -95, -24, -121, 116, 16, -70, 93, 93, 108, -82, -17}).getBytes();
        String r5 = null;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L18;
    L16:
        byte[] r13 = null;
    L22:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) goto L25;
        r5 = oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(r13);
    L25:
        JSONObject r14 = new JSONObject();
        r14.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 8938, new byte[]{-17, 67, -17, 82, -17, 65, -17, 82, -17, 94, -17, 64, -17, 119, -17, 82, -17, 71, -17, 82}), r5);
        switch((112252414 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o())) {
            case -1238387415: goto L32;
            case 64082720: goto L31;
            case 112252414: goto L30;
            case 1774988580: goto L29;
            default: goto L27;
        };
    L27:
        int r23 = o0OoO0o0Oo0o0o0OoO + 82;
    L28:
        o0OoO0o0Oo0o0o0OoO = r23 & (-2);
        HashMap r24 = new HashMap();
        r24.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5875, new byte[]{-23, 23, -23, 49, -23, 39, -23, 48, -23, 111, -23, 3, -23, 37, -23, 39, -23, 44, -23, 54}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11717), new byte[]{66, 108, 66, 104, 66, 107, 66, 119, 66, 119, 66, 115, 66, 44, 66, 48, 66, 45, 66, 50, 66, 49, 66, 45, 66, 50}));
        r24.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11298), new byte[]{-119, -90, -119, -118, -119, -117, -119, -111, -119, -128, -119, -117, -119, -111, -119, -56, -119, -79, -119, -100, -119, -107, -119, -128}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8280), new byte[]{-35, 95, -18, -17, -9, 63, -5, -53, -3, -70, -2, -118, -1, 21, 127, -50, 63, -76, -97, -127, -49, -103, -25, -44, -13, -123, 121, -45, -68, -113, 94, 13, 47, 80, 23, -21, -117, -96, -59, -123, -30, -122, 113, 31}));
        r24.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 8188, new byte[]{-2, 47, -2, 42, -2, 61, -2, 51, -2, 54, -2, 60, -2, 15, -2, 62, -2, 45, -2, 62, -2, 50, -2, 44}), r14.toString());
        return r24;
    L29:
        r23 = ((o0OoO0o0Oo0o0o0OoO + 2) & (-2)) + 4;
        goto L28
    L30:
        r23 = o0OoO0o0Oo0o0o0OoO + 220;
        goto L28
    L31:
        r23 = o0OoO0o0Oo0o0o0OoO + 202;
        goto L28
    L32:
        r23 = ((o0OoO0o0Oo0o0o0OoO + 14) & (-2)) + 212;
        goto L28
    L18:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) goto L16;
        r13 = MyCrypto.aesCbcEncrypt(r12, r22, r3);
        goto L22
    L13:
        r02 = this.o0o0o0oOoO0oOo0OoO;
        goto L14
    L6:
        r0 = ((o0OoO0o0Oo0o0o0OoO + 234) & (-2)) + 50;
        goto L5
    L7:
        r0 = o0OoO0o0Oo0o0o0OoO + 18;
        goto L5
    L8:
        r0 = o0OoO0o0Oo0o0o0OoO + 60;
        goto L5
    L9:
        r0 = ((o0OoO0o0Oo0o0o0OoO + 10) & (-2)) + 254;
        goto L5
    }

    public final byte[] o0o0o0oOoO0oOo0OoO(Map r15) {
        long r3 = System.currentTimeMillis();
        String r5 = O0oOoOoO0O0O0O0o0O(8);
        String r2 = O0oOoOoO0O0O0O0o0O(20);
        StringBuilder r1 = new StringBuilder();
        Iterator r6 = r15.keySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L36;
        String r7 = (String) r6.next();
        String r8 = (String) r15.get(r7);
        if (r8 == null) goto L4;
        if (r8.isEmpty() == true) goto L9;
        if (r1.length() <= 0) goto L24;
        r1.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 30103, new byte[]{66, -58}));
    L24:
        r1.append(r7);
        r1.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29, new byte[]{35, -68}));
        r1.append(r8);
        int r72 = o0OoO0o0Oo0o0o0OoO;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r72, 44, 7, 1, r72) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L4;
        int r73 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1344105849;
        if (r73 == 1291437687) goto L35;
        if (r73 != 1344105849) goto L30;
        int r74 = o0OoO0o0Oo0o0o0OoO + 190;
    L32:
        o0OoO0o0Oo0o0o0OoO = r74 & (-2);
        goto L4
    L30:
        if (r73 == 1978373431) goto L33;
        r74 = o0OoO0o0Oo0o0o0OoO + 116;
        goto L32
    L33:
        r74 = o0OoO0o0Oo0o0o0OoO + 128;
        goto L32
    L35:
        r74 = ((o0OoO0o0Oo0o0o0OoO + 4) & (-2)) + 106;
        goto L32
    L9:
        int r75 = o0OoO0o0Oo0o0o0OoO;
        if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r75, 110, 7, 1, r75) != 0) goto L4;
        int r76 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1690166983;
        if (r76 != (-2015998295)) goto L14;
        int r77 = ((o0OoO0o0Oo0o0o0OoO + 82) & (-2)) + 16;
    L17:
        o0OoO0o0Oo0o0o0OoO = r77 & (-2);
        goto L4
    L14:
        if (r76 == 1612437944) goto L19;
        if (r76 == 1690166983) goto L18;
        r77 = o0OoO0o0Oo0o0o0OoO + 116;
        goto L17
    L18:
        r77 = o0OoO0o0Oo0o0o0OoO + 206;
        goto L17
    L19:
        r77 = o0OoO0o0Oo0o0o0OoO + 56;
        goto L17
    L36:
        String r152 = r5 + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(r1.toString() + r3, this.O0O0o0OoOo0oO0oO0o);
        String r12 = r152.substring(0, 20);
        String r153 = r152.substring(20);
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) goto L40;
        return null;
    L40:
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) goto L44;
        return null;
    L44:
        return encodeSecureRequest(r12, r153, r2, r3, r5);
    }

    public final JSONObject oOo0Oo0oO0Oo0O0Oo0() {
        JSONObject r0 = new JSONObject();
        String r1 = UUID.randomUUID().toString();
        int r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 18808;
        String r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-71, -19});
        int r6 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 249;
        String r12 = r1.replace(r22, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[0])).toUpperCase();
        int r62 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13149;
        String r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[]{33, -53, 16, -69, -120, 31, 68, 91, -94, 110, -47, 127, -24, -1});
        int r7 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-9659);
        r0.put(r5, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r7, new byte[]{-84, 97, -84, 109}));
        int r72 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21870;
        String r63 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r72, new byte[]{-112, 46, -112, 22, -112, 57, -112, 53, -112, 61});
        JSONObject r73 = this.oO0o0O0O0o0o0oOo0o;
        int r10 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13839;
        r0.put(r63, r73.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r10, new byte[]{49, -119, 49, -102, 49, -115})));
        int r74 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8172;
        String r64 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r74, new byte[]{-60, 99, -60, 113, -60, 119, -60, 74, -60, 96});
        int r75 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18656;
        r0.put(r64, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r75, new byte[]{-95, 64, -48, -46, -24, 117, -12, 25, 122, 41, 61, 59, -98, -34, -49, 103, 103, -109, 51, -106, 25, -85, 12, -82, 6, 59}));
        int r76 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-7070);
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r76, new byte[]{-58, 79, -58, 89, -58, 67, -58, 88, -58, 81}), 0);
        int r9 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 10648;
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r9, new byte[]{26, 126, 26, 120, 26, 121, 26, 111, 26, 105, 26, 111, 26, 123, 26, 109}), Build.MANUFACTURER);
        int r77 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24529);
        String r78 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r77, new byte[]{-27, -14, 114, -86, -71, 7});
        JSONObject r92 = this.oO0o0O0O0o0o0oOo0o;
        int r11 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16811);
        r0.put(r78, r92.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r11, new byte[]{-14, -59, -14, -34, -14, -46})));
        int r102 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 27077;
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r102, new byte[]{-32, -80, -32, -79, -32, -82, -32, -94}), r12);
        int r103 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21958);
        String r93 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r103, new byte[]{34, -49, 34, -39, 34, -52, 34, -47, 34, -43, 34, -51, 34, -49, 34, -45, 34, -38, 34, -38});
        int r104 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 24044;
        r0.put(r93, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r104, new byte[]{-100, -6, -100, -5, -100, -13, -100, -5, -100, -77, -100, -7, -100, -7, -100, -4, -100, -7}));
        int r94 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23672;
        String r95 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r94, new byte[]{-81, 126, -81, 115, -81, 114});
        int r112 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32099);
        r0.put(r95, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r112, new byte[]{94, 52, 94, 54, 94, 33, 94, 55, 94, 69, 94, 52, 94, 52, 94, 33, 94, 55, 94, 69, 94, 52, 94, 52, 94, 33, 94, 55, 94, 69, 94, 52, 94, 52, 94, 33, 94, 55, 94, 69, 94, 52, 94, 52, 94, 33, 94, 55, 94, 69, 94, 52, 94, 52}));
        int r105 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 15691;
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r105, new byte[]{-78, -52, -78, -49, -78, -60, -78, -55}), this.O0o0oOoOo0oOoO0o0O);
        int r106 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30019;
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r106, new byte[]{28, -116, 14, 31, -121, 92, 67, -7, 33, -94}), Build.MODEL);
        int r107 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 6633;
        String r96 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r107, new byte[]{-56, 121, -56, 100, -56, 106, -56, 126});
        int r113 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-7557);
        r0.put(r96, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r113, new byte[]{-112, -117, 72, 27, -92, 94, 82, 111, -87, 97, 84, -18, 42, 39}));
        int r108 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23683;
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r108, new byte[]{89, -100, 89, -116, 89, -126, 89, -114}), r12);
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19040);
        String r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r13, new byte[]{9, 124, 9, 105, 9, 115});
        int r97 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20958;
        r0.put(r14, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r97, new byte[]{-18, -102, -18, -101, -18, -100}));
        int r98 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22862);
        String r15 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r98, new byte[]{36, 13, 36, 6, 36, 23});
        int r109 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17881);
        r0.put(r15, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r109, new byte[]{18, -2}));
        int r16 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19831;
        String r17 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r16, new byte[]{-70, 29, -70, 16, -70, 31, -70, 22});
        int r99 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9977;
        r0.put(r17, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r99, new byte[]{-41, 29, -41, 14}));
        int r18 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10452;
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r18, new byte[]{-103, 123, -103, 107, -103, 120, -103, 119, -103, 125}), Build.BRAND);
        int r910 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13512;
        String r19 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r910, new byte[]{-73, 1, -37, -41, -19, -73, 118, -97, -69, 31, 93, -49, -82, -92});
        int r1010 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 6596;
        r0.put(r19, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1010, new byte[]{45, -4, 22, -55, -117, 68, 69, -116}));
        int r911 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32224);
        String r110 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r911, new byte[]{62, -106, 62, -122, 62, -123, 62, -70, 62, -110, 62, -97, 62, -108});
        JSONObject r912 = this.oO0o0O0O0o0o0oOo0o;
        int r1011 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22158);
        r0.put(r110, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(r912.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1011, new byte[]{60, 75, -98, 115, 79, 100, 39, -31}))));
        int r111 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25459;
        String r114 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r111, new byte[]{39, -116, 19, -121, -119, -114});
        int r1012 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4683;
        r0.put(r114, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r1012, new byte[]{-99, -110, -99, -127, -99, -98, -99, -59, -99, -57, -99, -34, -99, -123, -99, -53, -99, -110}));
        int r115 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18858);
        String r116 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r115, new byte[]{-4, -59, -4, -50, -4, -49, -4, -62});
        int r913 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 27681;
        r0.put(r116, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r913, new byte[]{114, 120, 57, 20, 28, -94, 14, 121, 7, 20}));
        int r23 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7307);
        String r117 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r23, new byte[]{-11, 3, -11, 0, -11, 16, -11, 17, -11, 13, -11, 0, -11, 20});
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29790);
        r0.put(r117, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r52, new byte[]{41, 12, 41, 108, 41, 30, 41, 12, 41, 104, 41, 30, 41, 12, 41, 107, 41, 107, 41, 12, 41, 108, 41, 28, 41, 12, 41, 17, 41, 104, 41, 12, 41, 104, 41, 17}));
        int r24 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4765;
        String r118 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r24, new byte[]{43, 52, 43, 28, 43, 38, 43, 27, 43, 44, 43, 1, 43, 9, 43, 9});
        StringBuilder r25 = new StringBuilder();
        r25.append(Build.VERSION.SDK_INT);
        int r53 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7620;
        r25.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r53, new byte[0]));
        r0.put(r118, r25.toString());
        int r26 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-12133);
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r26, new byte[]{-23, -34, 116, -101, -70, 25}), Build.VERSION.RELEASE);
        int r27 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 18422;
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r27, new byte[]{-88, -36}), 1);
        int r28 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5415);
        String r119 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r28, new byte[]{-92, -85, -92, -69, -92, -77, -92, -67, -92, -75, -92, -82, -92, -112, -92, -68});
        int r54 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25065);
        r0.put(r119, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[0]));
        int r29 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 4341;
        String r120 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r29, new byte[]{-7, 113, -7, 71, -7, 117, -7, 116});
        JSONObject r210 = this.oO0o0O0O0o0o0oOo0o;
        int r65 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-28768);
        String r211 = r210.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r65, new byte[]{41, 85, 41, 70, 41, 81}));
        int r55 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-8010);
        String r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r55, new byte[]{112, -118});
        int r66 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-31362);
        r0.put(r120, r211.replace(r3, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r66, new byte[0])));
        int r121 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 23843;
        r0.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r121, new byte[]{2, 97, 2, 96, 2, 115, 2, 108, 2, 102, 2, 96}), 0);
        int r122 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13708);
        String r123 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r122, new byte[]{-60, 29, -60, 18, -60, 24, -60, 14, -60, 19, -60, 21, -60, 24, -60, 53, -60, 56});
        String r32 = null;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L6;
    L9:
        r0.put(r123, r32);
        return r0;
    L6:
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) goto L9;
        r32 = oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o();
        goto L9
    }

    public String playerContent(String r3, String r4, List<String> r5) {
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L5;
        boolean r32 = false;
    L6:
        if (r32 == true) goto L8;
        String r33 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(r4);
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) goto L12;
        Object r34 = null;
    L13:
        Map r35 = (Map) r34;
        if (r35 != null) goto L16;
        r35 = new HashMap();
    L16:
        byte[] r36 = o0o0o0oOoO0oOo0OoO(r35);
        StringBuilder r42 = new StringBuilder();
        r42.append(this.O0OoO0OoOoOo0oO0oO);
        r42.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 14302, new byte[]{-96, -62, 80, 23, 40, 75, -108, 116, -54, 33, 101, 119, 50, -15, -103, 46, -52, -44, -26, 63, 115, 7, 57, -30, -100, -1, -50, 74, -25, 68, -13, -16, 121, -88, 60, -125, 30, 28, 15, 108, -121, -17, 67, -81, 33, -123, -112, -97, 72, 28, -92, 105, -46, 108, 105, 99}));
        byte[] r37 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oO0O0oO0O0oO0o(r42.toString(), r36, o0OoO0oO0oOoO0O0oO()));
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) goto L20;
        return null;
    L20:
        return decodePlayUrl(r37);
    L12:
        r34 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(r33, Map.class);
        goto L13
    L8:
        return new JSONObject().put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12817), new byte[]{-109, 122, -55, -11, 100, -81}), r4).put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 16424, new byte[]{19, 11, 19, 27, 19, 11, 19, 11, 19, 26}), 0).put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22408), new byte[]{-74, -53, 91, 40}), 0).toString();
    L5:
        r32 = isVideo(r4);
        goto L6
    }

    public String searchContent(String r3, boolean r4) {
        if (oO0O0O0O0oOoO0O0Oo == false) goto L10;
        HashMap r42 = new HashMap();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20026;
        r42.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-8, 21, 124, 86, 62, 120, 31, 126, 15, -27, -121, -85, -61, -86, 97, -107, -80, -127, 88, 15}), r3);
        int r32 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16106);
        String r33 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r32, new byte[]{17, 55, 17, 39, 17, 34, 17, 33});
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25174;
        r42.put(r33, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-126, 77}));
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27531);
        String r34 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(r02, new byte[]{-126, -2, -126, -18, -126, -21, -126, -24, -126, -7, -126, -30, -126, -14, -126, -20});
        int r03 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26396;
        r42.put(r34, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, new byte[]{-54, -18, 101, 95}));
        byte[] r35 = o0o0o0oOoO0oOo0OoO(r42);
        StringBuilder r43 = new StringBuilder();
        r43.append(this.O0OoO0OoOoOo0oO0oO);
        int r12 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17877;
        r43.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r12, new byte[]{-10, -19, -10, -93, -10, -78, -10, -85, -10, -19, -10, -78, -10, -80, -10, -83, -10, -74, -10, -83, -10, -19, -10, -76, -10, -9, -10, -19, -10, -90, -10, -80, -10, -93, -10, -81, -10, -93, -10, -19, -10, -79, -10, -89, -10, -93, -10, -80, -10, -95, -10, -86}));
        byte[] r36 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oO0O0oO0O0oO0o(r43.toString(), r35, o0OoO0oO0oOoO0O0oO()));
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) goto L9;
        return null;
    L9:
        return decodeDramaList(r36, 1);
    L10:
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 26769;
        throw new Exception(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[]{-64, 84, 96, 122, -80, 117, 88, 82, 44, 117, -106, 98, 75, 32, 37, -23, 18, -82, 9, 9, -124, -60}));
    }
}
