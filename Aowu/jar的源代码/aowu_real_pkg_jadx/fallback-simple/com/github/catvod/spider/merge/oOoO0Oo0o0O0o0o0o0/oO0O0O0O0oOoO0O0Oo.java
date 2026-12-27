package com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.net.IDN;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class oO0O0O0O0oOoO0O0Oo {
    public static final Pattern O0O0o0OoOo0oO0oO0o = null;
    public static final Pattern O0OoO0OoOoOo0oO0oO = null;
    public static final Pattern O0o0oOoOo0oOoO0o0O = null;
    public static final List O0oOoOoO0O0O0O0o0O = null;
    public static final String[] o0OoO0oO0oOoO0O0oO = null;
    public static final List o0o0o0oOoO0oOo0OoO = null;
    public static final Pattern o0o0oO0o0O0O0OoOo0 = null;
    public static final String[] oO0o0O0O0o0o0oOo0o = null;
    public static final Random oOo0Oo0oO0Oo0O0Oo0 = null;
    public static final Pattern oOoO0O0O0o0oOoOoO0 = null;

    static {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25910;
        String r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{68, -88, 68, -88, -17, 108, 94, 109, -123, 121, 68, -122, -17, 97});
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29929);
        String r3 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{6, 56, 49, 3, -92, -119, -73, 16, -81, -45, 5, 64});
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 796;
        String r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-75, -40, 124, -66, 74, 84, -35, -121, -35, -121, -35, -121});
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24268;
        String r5 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{-25, 18, 79, 36, -77, -123, -66, 106, -8, 76, -91, 26, -106, -54, -79, -118, -128, -121});
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8209;
        String r6 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r03, new byte[]{-114, 91, 79, -114, 106, -29, 103, -82, 99, -105, -125, 97, -125, 98, 90, 126, 99, -12, 119, 15, -116, -52, 111, 25, 85, -103, -2, -114});
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11499);
        String r7 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{70, 82, 81, -107, 81, 47, -97, -31, 106, 48, 76, 110, 81, 5, -32, 46});
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11538);
        String r8 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r14, new byte[]{-97, -36, -77, 91, -127, -85, -90, -20, -98, 83, 103, 14, -90, -3, -74, -63, -77, -121, -90, 50, -68, -39, 23, -37, -118, -58, -98, 83, -73, 20, -90, -110, -90, -110, -90, -38, 104, 42, -74, -92, 127, -114, 23, -37, 127, -48, -116, 107, -67, -99, 23, -42});
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6952);
        String r9 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r15, new byte[]{126, -121, 86, -98, 66, 103, 73, 13, 100, 2, 88, 7, 107, -90, 89, 28, 118, -76, -34, 14, -101, 92, -97, 7});
        int r10 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31411;
        String r102 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r10, new byte[]{-19, 88, 59, 36, 20, -59, -70, 101, 105, -67, 5, 81, -9, -86, 95, -90, -89, -47, -60, -73});
        int r16 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11799);
        String r11 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r16, new byte[]{-107, -102, 26, -38, -125, -7, -85, -42, -100, 27, -102, 88, -70, 97, -43, -44});
        int r122 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26816;
        String r123 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r122, new byte[]{-116, -18, -116, -90, -68, -24, -124, -99, -121, -14, 20, -53, -100, -49, -71, -11, -21, -122, -21, -111, 100, 17, -112, 14, -100, 49, -100, 60, -78, -117, -114, 74, 20, -34, -80, 77, -68, -8, -76, 28, -91, -37, -92, -104, -70, 46, -116, -80, -70, 72, -91, -15, -121, 57, -121, 56, 20, -60, -100, -64, -21, -120, -21, -112, -78, -53, -91, -123, -66, -86, 20, -32});
        int r132 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24310;
        String r133 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r132, new byte[]{-36, -39, -35, -118, -17, -20, -1, -106, -30, 115, -47, -120, 78, -110, -30, 112, -47, -123, -57, 21, -41, -67, -36, -46, -35, -121, -42, -100, -44, 17, -30, -127, -127, -118});
        int r142 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20558;
        o0OoO0oO0oOoO0O0oO = new String[]{r2, r3, r4, r5, r6, r7, r8, r9, r102, r11, r123, r133, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r142, new byte[]{-116, 15, -101, -56, -101, 114, 85, -68, -96, 109, -43, 67, -43, 66, -43, 66, -43, 74, -43, 68, -101, 88})};
        oOo0Oo0oO0Oo0O0Oo0 = new Random();
        int r17 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
        int r18 = r17 ^ 28129;
        O0OoO0OoOoOo0oO0oO = Pattern.compile(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r18, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(138, "\ue652\ue64f\ue64c\ue649\ue616\ue617\ue603\ue61c\ue65a\ue647\ue644\ue641\ue61f\ue619\ue61d\ue64e\ue61b\ue619\ue604\ue654\ue611\ue673\ue602\ue605\ue64f\ue610\ue655\ue619\ue65a\ue64a\ue654\ue611\ue666\ue676\ue673\ue66f\ue662\ue679\ue670\ue66b\ue66e\ue67e\ue660\ue622\ue66a\ue67a\ue620\ue674\ue676\ue66a\ue669\ue66a\ue627\ue653\ue633\ue623\ue628\ue67f\ue668\ue675\ue672\ue677\ue62c\ue62d\ue645\ue65a\ue610\ue60d\ue60a\ue60f\ue655\ue653\ue65b\ue608\ue641\ue643\ue65a\ue60a\ue628\ue65b\ue642\ue606\ue65b\ue61c\ue656\ue613\ue601\ue61d\ue656\ue61f\ue60d\ue60a\ue610\ue61b\ue602\ue609\ue62c\ue627\ue635\ue629\ue66d\ue623\ue631\ue669\ue633\ue62f\ue631\ue630\ue635\ue67e\ue628\ue63d\ue63e\ue63f\ue638\ue661\ue666\ue670\ue66d\ue625\ue636\ue637\ue630\ue668\ue668\ue66e\ue66e\ue67a\ue6cc\ue6d2\ue6dc\ue6dc\ue6d1\ue690\ue6c8\ue6d2\ue6c1\ue699")));
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6358);
        O0o0oOoOo0oOoO0o0O = Pattern.compile(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{85, 80, 85, 21, 85, 25, 85, 31, 85, 22, 85, 29, 85, 12, 85, 4, 85, 12, 85, 16, 85, 13, 85, 22, 85, 28, 85, 29, 85, 10, 85, 4, 85, 29, 85, 28, 85, 74, 85, 19, 85, 81, 85, 66, 85, 86, 85, 82}));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17071;
        String r42 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{31, -114, 31, -99, 31, -103, 31, -105});
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29160);
        String r53 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{88, -11, 88, -24, 88, -84});
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14029);
        String r62 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r33, new byte[]{-51, 8, -26, -39, -13, 47});
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32377;
        String r72 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r34, new byte[]{-93, 0, -47, -42, -24, -85});
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27;
        String r83 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r82, new byte[]{-2, 94, 127, 112, 63, -8});
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24824;
        String r92 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r35, new byte[]{-119, -60, -119, -45, -119, -52});
        int r103 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7507);
        String r104 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r103, new byte[]{-58, -24, -29, 51, 113, -49});
        int r112 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5276);
        String r113 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r112, new byte[]{-59, 67, -59, 94, -59, 73});
        int r134 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23105;
        String r124 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r134, new byte[]{9, 59, -124, -44});
        int r135 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31733;
        String r136 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r135, new byte[]{-110, -68, -110, -65, -110, -91});
        int r143 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24336);
        String r144 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r143, new byte[]{-90, 64, -90, 25, -90, 91});
        int r04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12458);
        String r152 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{-97, 40, -97, 125, -97, 105});
        int r19 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27751);
        String r05 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r19, new byte[]{74, 89, 37, 82, -110, -88});
        int r36 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5727;
        String r172 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r36, new byte[]{-79, 109, 88, -11, -84, 37});
        int r110 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23735;
        String r182 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r110, new byte[]{43, -28, 43, -3, 43, -16});
        int r111 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23645);
        String r192 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r111, new byte[]{-24, 53, 116, 78});
        int r114 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14104);
        String r20 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r114, new byte[]{-28, -40, -28, -58, -28, -34, -28, -53});
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31663);
        String r21 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[]{-119, -12, 68, -68, 34, 3, 17, 84});
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9509;
        String r222 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r37, new byte[]{118, -98, 118, -125, 118, -106});
        int r115 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25874);
        String r232 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r115, new byte[]{-71, -75, -36, -34, -18, 0});
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16919);
        String r242 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r24, new byte[]{-109, 44, -109, 48, -109, 119, -109, 52});
        int r25 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15865;
        String r252 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r25, new byte[]{-126, -123, 65, 14});
        int r26 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2577);
        String r262 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r26, new byte[]{-51, -4, -51, -15, -51, -18, -51, -32});
        int r38 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4217);
        String r27 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r38, new byte[]{106, 106, 53, 123, 26, -32});
        int r28 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29230;
        String r282 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r28, new byte[]{45, 116, 45, 104, 45, 40});
        int r116 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32333;
        String r29 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r116, new byte[]{-3, 76, -3, 76, -3, 78});
        int r117 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2105;
        String r30 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r117, new byte[]{88, 71, 44, 124, 22, 105, -117, 103});
        int r39 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15424);
        String r31 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r39, new byte[]{-69, 123, -35, -65, 110, -92});
        int r210 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3269);
        String r322 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r210, new byte[]{99, 32, 99, 49, 99, 36});
        int r118 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15925;
        String r332 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r118, new byte[]{77, -70, 77, -78, 77, -78});
        int r211 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21285;
        String r342 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r211, new byte[]{26, 61, 26, 98, 26, 39, 26, 107});
        int r310 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1748);
        String r352 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r310, new byte[]{93, 122, 93, 109, 93, 121});
        int r119 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8398;
        String r362 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r119, new byte[]{-65, 43, -65, 48, -65, 63});
        int r311 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28371);
        String r372 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r311, new byte[]{127, 93, -65, -23, 95, -71, 47, -107});
        int r120 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28392);
        String r382 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r120, new byte[]{71, -57, 71, -49, 71, -64, 71, -64});
        int r212 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23584);
        String r392 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r212, new byte[]{-97, 21, -97, 0});
        int r312 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22621;
        String r40 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r312, new byte[]{-5, 16, -5, 28, -5, 3});
        int r213 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22442);
        String r41 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r213, new byte[]{-30, -5, -30, -7, -30, -87});
        int r214 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24241;
        String r422 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r214, new byte[]{37, -30, 37, -15});
        int r313 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-359);
        String r43 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r313, new byte[]{48, -38, 48, -58, 48, -121});
        int r121 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 15559;
        String r44 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r121, new byte[]{60, 7, 30, 92, -113, 126});
        int r215 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 256;
        O0oOoOoO0O0O0O0o0O = Arrays.asList(new String[]{r42, r53, r62, r72, r83, r92, r104, r113, r124, r136, r144, r152, r05, r172, r182, r192, r20, r21, r222, r232, r242, r252, r262, r27, r282, r29, r30, r31, r322, r332, r342, r352, r362, r372, r382, r392, r40, r41, r422, r43, r44, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r215, new byte[]{24, -13, 24, -9, 24, -6, 24, -9})});
        int r216 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18551;
        String r06 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r216, new byte[]{54, 53, -101, 81, 77, -27});
        int r314 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1250;
        String r217 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r314, new byte[]{-39, 22, -39, 4, -39, 4});
        int r315 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3902;
        String r316 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r315, new byte[]{92, -42, -82, 33, 87, 72});
        int r45 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31839);
        o0o0o0oOoO0oOo0OoO = Arrays.asList(new String[]{r06, r217, r316, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r45, new byte[]{39, 76, 39, 78, 39, 78})});
        String r07 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(105, "᪨穄飰\u1aff飶穀\u1afa碗吲\u1af5喬溍\u1af0䪦溈\u1af3準鄫\u1aee溕遂\u1ae9咟搰\u1ae4咐枀\u1ae7罼抜\u1ae2殾戜\u1add綫抢\u1ad8綬戚\u1adb燍䯜\u1ad6耺䯙\u1ad1肠䯚ᫌ挾䢛\u1acf魞硸᫊礕頉᫅䫍硶ᫀ趏樇᫃跲萟᪾甃稁᪹驏澭᪴謅澠᪷鈃澧᪲䙔䰭᪭䘤䷘᪨䘣䰫᪫᪹\u1aaf᪦᪨᪱᪡稛燭\u1a9c稤箜\u1a9f眏᪙仪竀᫁");
        O0O0o0OoOo0oO0oO0o = Pattern.compile(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9160), r07), 2);
        int r08 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23149;
        String r09 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r08, new byte[]{-21, 2, -64, 113});
        int r317 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21356);
        oO0o0O0O0o0o0oOo0o = new String[]{r09, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r317, new byte[]{10, 89, 36, 33})};
        int r218 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2764;
        o0o0oO0o0O0O0OoOo0 = Pattern.compile(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r218, new byte[]{-117, 30, -117, 4, -117, 104, -117, 31, -117, 36, -117, 104, -117, 63, -117, 117, -117, 104, -117, 124, -117, 24, -117, 62, -117, 113, -117, 105, -117, 56}));
        int r010 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18884);
        oOoO0O0O0o0oOoOoO0 = Pattern.compile(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r010, new byte[]{40, -28, 119, -91, 40, -80, 84, 114, 40, -80, -78, 20, 40, -80, 40, -8, 40, -89, 40, -27}), 2);
    }

    public static String O0O0o0OoOo0oO0oO0o(byte[] r6) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        String r3 = Integer.toHexString(r6[r2] & 255);
        if (r3.length() != 1) goto L7;
        r0.append('0');
    L7:
        r0.append(r3);
        r2 = r2 + 1;
        goto L3
    L9:
        return r0.toString();
    }

    public static String O0OoO0OoOoOo0oO0oO(String r2) {
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1739;     // Catch: Exception -> L5
        return URLEncoder.encode(r2, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-119, 15, -119, 14, -119, 28, -119, 119, -119, 98}));
    L5:
        e = move-exception;
        e.printStackTrace();
        return r2;
    }

    public static boolean O0OoO0o0o0oOo0oO0O(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L12;
        String[] r0 = oO0o0O0O0o0o0oOo0o;
        int r2 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L12;
        if (r5.contains(r0[r3]) == true) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    public static String O0OoOoO0OoO0o0O0Oo(String r12) {
        URL r0 = new URL(r12);     // Catch: Exception -> L14
        String r2 = r0.getHost();     // Catch: Exception -> L14
        if (r2 != null) goto L6;
    L19:
        StringBuilder r02 = new StringBuilder();     // Catch: Exception -> L14
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30264;     // Catch: Exception -> L14
        r02.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{122, -88, 115, -99, -106, -85, 120, -40, 31, 29, 31, 26, 31, 4, -32, 82}));     // Catch: Exception -> L14
        r02.append(r12);     // Catch: Exception -> L14
        SpiderDebug.log(r02.toString());     // Catch: Exception -> L14
        return r12;
    L6:
        if (r2.isEmpty() == true) goto L19;
        String r7 = IDN.toASCII(r2);     // Catch: Exception -> L14
        String r5 = r0.getProtocol();     // Catch: Exception -> L14
        if (r0.getAuthority() == null) goto L16;
        String r22 = r0.getAuthority();     // Catch: Exception -> L14
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11647;     // Catch: Exception -> L14
        if (r22.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{12, -25})) == false) goto L16;
        String r23 = r0.getUserInfo();     // Catch: Exception -> L14
    L13:
        String r6 = r23;
        return new URI(r5, r6, r7, r0.getPort(), r0.getPath(), null, null).toString();
    L16:
        r23 = null;
    L14:
        e = move-exception;
        StringBuilder r33 = new StringBuilder();
        throw new IllegalArgumentException(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{81, -70, -86, 48, -58, -58, -58, -78, -58, -78, -58, -83, -58, -40, -58, -61}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4374), r33, r12), e);
    }

    public static String O0o0oOoOo0oOoO0o0O(String r2) {
        return new String(Base64.decode(r2, 2), Charset.defaultCharset());
    }

    public static String O0oOo0OoOo0o0o0o0o() {
        ContentResolver r0 = AwInit.context().getContentResolver();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21600);
        return Settings.Secure.getString(r0, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{13, 10, 13, 5, 13, 15, 13, 25, 13, 4, 13, 2, 13, 15, 13, 52, 13, 2, 13, 15}));
    }

    public static String O0oOoO0O0Oo0OoOo0o(String r3) {
        LinkedHashMap r0 = O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO;
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6610;
        return (String) oO0OoOoO0o0Oo0Oo0o(r0, r3, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[0]));
    }

    public static String O0oOoOoO0O0O0O0o0O(String r2) {
        return new String(Base64.decode(r2, 10));
    }

    public static String Oo0O0o0oO0o0oOoOo0(HashMap r6, boolean r7) {
        if (r6 != null) goto L5;
    L22:
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7787;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[0]);
    L5:
        if (r6.isEmpty() == true) goto L22;
        ArrayList r1 = new ArrayList(r6.keySet());
        if (r7 == false) goto L10;
        Collections.sort(r1);
    L10:
        StringBuilder r72 = new StringBuilder();
        int r2 = 0;
    L12:
        if (r2 >= r1.size()) goto L21;
        String r3 = (String) r1.get(r2);
        String r4 = (String) r6.get(r3);
        if (r2 <= 0) goto L16;
        r72.append('&');
    L16:
        r72.append(r3);
        r72.append('=');
        if (r4 != null) goto L19;
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32335);
        r4 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[0]);
    L19:
        r72.append(r4);
        r2 = r2 + 1;
        goto L12
    L21:
        return r72.toString();
    }

    public static HashMap Oo0Oo0o0O0Oo0O0O0o() {
        HashMap r0 = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29900;
        String r1 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{19, 114, -119, -32, -60, -84, 98, 22, 49, 31, -104, -40, 76, 43, 38, 67, 19, 125, -119, -3});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28205);
        r0.put(r1, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-53, 76, -53, 73, -53, 73, -53, 84, -53, 83, -53, 86, -53, 10, -53, 23, -53, 5, -53, 27, -53, 24, -53, 6, -53, 31}));
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24081);
        String r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{-125, 28, -125, 17, -125, 19, -125, 8, -125, 30, -125, 20, -125, 13, -125, 85, -125, 3, -125, 15, -125, 5, -125, 17});
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15948;
        r0.put(r13, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{-91, -126, -91, -110, -91, -111, -91, -116, -91, -114, -91, -123, -91, -124, -91, -112, -91, -126, -91, -123, -91, -121, -91, -57, -91, -123, -91, -99, -91, -126, -91, -126, -91, -33, -91, -46, -91, -123, -91, -107, -91, -113, -91, -126, -91, -38, -91, -124, -91, -105, -91, -101, -91, -112, -91, -106, -91, -45, -91, -34, -91, -41, -91, -45, -91, -23}));
        return r0;
    }

    public static void OoO0oO0O0oO0O0oO0o(File r3) {
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25203;     // Catch: Exception -> L4
        Intent r0 = new Intent(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-121, 5, -121, 11, -121, 2, -121, 21, -121, 15, -121, 8, -121, 6, -121, 77, -121, 5, -121, 3, -121, 26, -121, 10, -121, 6, -121, 29, -121, 68, -121, 10, -121, 23, -121, 1, -121, 31, -121, 24, -121, 30, -121, 95, -121, 36, -121, 58, -121, 57, -121, 42}));     // Catch: Exception -> L4
        r0.setDataAndType(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(AwInit.context(), OoO0oOoO0O0Oo0oO0o(), r3), o0Oo0o0O0o0o0o0O0o(r3));     // Catch: Exception -> L4
        r0.addFlags(1);     // Catch: Exception -> L4
        r0.addFlags(268435456);     // Catch: Exception -> L4
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15974;     // Catch: Exception -> L4
        Intent r02 = Intent.createChooser(r0, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{123, -113, -119, 111, -119, -43, -76, -122, -114, 63, -76, -119}));     // Catch: Exception -> L4
        r02.addFlags(268435456);     // Catch: Exception -> L4
        AwInit.context().startActivity(r02);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        StringBuilder r03 = new StringBuilder();
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8841);
        r03.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{-80, -79, -71, -124, -73, 2, -118, 81, -80, -42, -101, -89, -43, 107}));
        r03.append(e);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(r03.toString());
    }

    public static String OoO0oOoO0O0Oo0oO0o() {
        ProviderInfo[] r0 = AwInit.context().getPackageManager().getPackageInfo(AwInit.context().getPackageName(), 8).providers;     // Catch: Exception -> L15
        if (r0 == null) goto L13;
        int r1 = r0.length;     // Catch: Exception -> L15
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L23;
        ProviderInfo r3 = r0[r2];     // Catch: Exception -> L15
        String r4 = r3.name;     // Catch: Exception -> L15
        if (r4 == null) goto L12;
        String r42 = r4.toLowerCase();     // Catch: Exception -> L15
        int r6 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24117);     // Catch: Exception -> L15
        if (r42.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{-47, 100, -47, 102, -47, 123, -47, 98, -47, 125, -47, 112, -47, 113, -47, 102})) == false) goto L12;
        return r3.authority;
    L12:
        r2 = r2 + 1;
        goto L5
    L23:
        return null;
    L13:
        return null;
    L22:
        return null;
    }

    public static String OoOo0Oo0Oo0o0o0Oo0(String r2) {
        if (r2 != null) goto L4;
        return r2;
    L4:
        if (r2.length() > 1) goto L6;
        return r2;
    L6:
        return r2.substring(0, r2.length() - 1);
    }

    public static String o0O0oO0O0oO0O0o0Oo(long r3) {
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19607;
        return new SimpleDateFormat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{97, -92, 97, -91, 97, -90, 97, -89, 97, -10, 97, -107, 97, -106, 97, -11, 97, -79, 97, -80, 97, -9, 97, -98, 97, -103, 97, -22, 97, -66, 97, -65, 97, -9, 97, -65, 97, -68})).format(new Date(r3));
    }

    public static String o0Oo0o0O0o0o0o0O0o(File r4) {
        String r42 = r4.getName();
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32690;
        String r43 = r42.substring(r42.lastIndexOf(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{24, -80})) + 1).toLowerCase();
        switch(r43.hashCode()) {
            case 96796: goto L68;
            case 96980: goto L64;
            case 99640: goto L60;
            case 101488: goto L56;
            case 102340: goto L52;
            case 105441: goto L48;
            case 108184: goto L44;
            case 108273: goto L40;
            case 108308: goto L36;
            case 110834: goto L32;
            case 111145: goto L28;
            case 112675: goto L24;
            case 115312: goto L20;
            case 117856: goto L16;
            case 120609: goto L12;
            case 3088960: goto L8;
            case 3268712: goto L5;
            default: goto L72;
        };
    L5:
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16931);
        if (r43.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{-103, 12, 76, -61, 38, 60, 19, 75})) == false) goto L72;
    L50:
        int r03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9126;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, new byte[]{118, 20, 118, 16, 118, 28, 118, 26, 118, 24, 118, 82, 118, 23, 118, 13, 118, 24, 118, 26});
    L8:
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29565;
        if (r43.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-95, -100, 80, -109, -88, 29, -44, 71})) == false) goto L72;
        String r44 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(71, "ቝቌቌቐቕ\u125fቝቈቕቓቒሓቊቒቘሒቓቌ\u1259ቒቄቑቐቚቓ\u124eቑቝቈ\u124fሑቓቚቚቕ\u125f\u1259ቘቓ\u125f\u1249ቑ\u1259ቒቈሒቋቓ\u124eቘቌ\u124eቓ\u125f\u1259\u124f\u124fቕቒቛቑቐሒቘቓ\u125f\u1249ቑ\u1259ቒቈ");
        return com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5863), r44);
    L12:
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 295;
        if (r43.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{76, -116, 76, -98, 76, -124})) == false) goto L72;
        int r45 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7745);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r45, new byte[]{99, -50, 99, -34, 99, -35, 99, -64, 99, -62, 99, -55, 99, -56, 99, -36, 99, -50, 99, -55, 99, -53, 99, -117, 99, -39, 99, -53, 99, -47});
    L16:
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27656;
        if (r43.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{-37, 42, -19, -61, -10, -95})) == false) goto L72;
        int r05 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13678;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r05, new byte[]{-16, -18, -16, -15, -16, -4, -16, -3, -16, -9, -16, -73, -16, -32, -16, -75, -16, -11, -16, -21, -16, -75, -16, -17, -16, -11, -16, -18});
    L20:
        int r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14596;
        if (r43.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{-3, -6, 126, -65, 63, 23})) == false) goto L72;
        int r06 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 922;
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r06, new byte[]{126, -113, -65, 24, 95, -58, -81, -85, -41, -64, 107, -121, -75, -105, -38, -100, 109, 23, -74, -47});
    L24:
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12839;
        if (r43.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{127, -30, 127, -16, 127, -32})) == false) goto L72;
        int r07 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20570);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r07, new byte[]{31, 75, 31, 91, 31, 88, 31, 69, 31, 71, 31, 76, 31, 77, 31, 89, 31, 75, 31, 76, 31, 78, 31, 14, 31, 94, 31, 10, 31, 86, 31, 68, 31, 72, 31, 22, 31, 91, 31, 86, 31, 83, 31, 79, 31, 78, 31, 88, 31, 65, 31, 64, 31, 85, 31, 85});
    L28:
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4964);
        if (r43.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r15, new byte[]{40, -26, 40, -7, 40, -13})) == false) goto L72;
        int r46 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4703);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r46, new byte[]{83, -64, 83, -59, 83, -54, 83, -51, 83, -56, 83, -125, 83, -33, 83, -64, 83, -58});
    L32:
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3707;
        if (r43.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-31, -117, -31, -97, -31, -99})) == false) goto L72;
        int r08 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5490);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r08, new byte[]{16, -90, 16, -73, 16, -73, 16, -85, 16, -82, 16, -92, 16, -90, 16, -77, 16, -82, 16, -88, 16, -87, 16, -24, 16, -73, 16, -93, 16, -95});
    L36:
        int r09 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31659;
        if (r43.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r09, new byte[]{52, -83, 52, -81, 52, -74})) == false) goto L72;
        int r010 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24825;
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r010, new byte[]{-111, -99, -111, -125, -111, -115, -111, -115, -111, -128, -111, -63, -111, -100, -111, -103, -111, -118, -111, -127, -111, -118, -111, -108, -111, -114, -111, -117, -111, -128});
    L40:
        int r16 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24136;
        if (r43.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r16, new byte[]{-51, 74, -51, 86, -51, 17})) == false) goto L72;
        int r011 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25610);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r011, new byte[]{-117, 100, -117, 122, -117, 116, -117, 116, -117, 121, -117, 56, -117, 121, -117, 101, -117, 46});
    L44:
        int r17 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21780);
        if (r43.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r17, new byte[]{-114, 7, -114, 0, -114, 30})) == false) goto L72;
        int r47 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21125;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r47, new byte[]{65, -54, 65, -43, 65, -40, 65, -39, 65, -45, 65, -109, 65, -60, 65, -111, 65, -47, 65, -35, 65, -56, 65, -50, 65, -45, 65, -49, 65, -41, 65, -35});
    L48:
        int r18 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10258;
        if (r43.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r18, new byte[]{15, -5, 15, -32, 15, -12})) == false) goto L72;
    L52:
        int r19 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31200);
        if (r43.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r19, new byte[]{32, -41, 32, -39, 32, -42})) == false) goto L72;
        int r48 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1343);
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r48, new byte[]{-90, -58, 83, 58, 41, -54, -108, -78, 74, 15, 37, 26, -110, -3, -55, 36, -28, -64});
    L56:
        int r110 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13080;
        if (r43.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r110, new byte[]{100, -20, -78, 41, 89, 84})) == false) goto L72;
        int r012 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21230);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r012, new byte[]{111, -94, 111, -67, 111, -80, 111, -79, 111, -69, 111, -5, 111, -84, 111, -7, 111, -78, 111, -72, 111, -94});
    L60:
        int r111 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5683);
        if (r43.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r111, new byte[]{-113, -87, -113, -93, -113, -84})) == false) goto L72;
        int r013 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4857;
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r013, new byte[]{-107, 58, 74, -35, 37, 38, -110, -57, -55, 60, 100, -55, 50, 52, 25, 94, 12, -4, 6, 37, -125, 75, -63, -67, 96, -92, 48, 23, 24, 69, -116, 118, 70, 126, 35, 98});
    L64:
        int r014 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4229);
        if (r43.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r014, new byte[]{-1, 88, -1, 79, -1, 80})) == false) goto L72;
        int r015 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8095;
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r015, new byte[]{117, -109, -70, -101, -35, 29, -18, -39, -9, 49, 123, -128, 61, -81, 30, -58, -113, 24, -57, -55, 99, -85, -79, -121, -40, -109, -20, 30, -10, 82});
    L68:
        int r112 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4053;
        if (r43.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r112, new byte[]{55, -79, 27, -104, 13, -97})) == false) goto L72;
        int r016 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30126;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r016, new byte[]{48, -72, 48, -87, 48, -87, 48, -75, 48, -80, 48, -70, 48, -72, 48, -83, 48, -80, 48, -74, 48, -73, 48, -10, 48, -81, 48, -73, 48, -67, 48, -9, 48, -72, 48, -73, 48, -67, 48, -85, 48, -74, 48, -80, 48, -67, 48, -9, 48, -87, 48, -72, 48, -70, 48, -78, 48, -72, 48, -66, 48, -68, 48, -12, 48, -72, 48, -85, 48, -70, 48, -79, 48, -80, 48, -81, 48, -68});
    L72:
        int r49 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27840);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r49, new byte[]{-11, -48, -11, -43, -11, -48});
    }

    public static String o0Oo0oO0o0oO0OoO0o(String r3) {
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2995);
        if (r3.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-120, 23})) == false) goto L6;
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9651;
        return r3.substring(0, r3.lastIndexOf(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-60, -25})));
    L6:
        return r3;
    }

    public static String o0OoO0o0Oo0o0o0OoO(byte[] r2) {
        return new String(oO0O0O0O0oOoO0O0Oo(r2), StandardCharsets.UTF_8);
    L4:
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11310);
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[0]);
    }

    public static List o0OoO0oO0oOoO0O0oO(String r8) {
        return Arrays.asList(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo[]{new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17166, new byte[]{92, 63, 92, 53, 92, 52, 92, 57, 92, 54, 92, 48, 92, 46}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9688), new byte[]{-4, 9, 14, -23, 59, -33, 56, 13}), O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11405, new byte[]{126, 59, -65, 64, 95, -6, 47, -86, 23, -116, -117, -100, -59, -118})), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{108, -14, 97, -20, 100, 126, 103, -84, -52, -69}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4125, new StringBuilder(), r8), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17135), new byte[]{43, -16, 26, -107, 46, 40, 45, -6}))});
    }

    public static String o0OoOoOo0O0OoOoOo0(int r4) {
        if (r4 < 10000) goto L7;
        return String.format(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24852), new byte[]{57, -8, -100, -64, -50, 70, -25, 93, -67, -102}), new Object[]{Double.valueOf(r4 / 10000.0d)});
    L7:
        return String.valueOf(r4);
    }

    public static boolean o0o0o0O0O0OoO0oOo0(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return false;
    L7:
        return O0O0o0OoOo0oO0oO0o.matcher(r1).find();
    }

    public static String o0o0o0OoOo0o0oO0oO(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L12;
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5463);
        if (r3.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{68, -127, 68, -54, 68, -62, 68, -39, 68, -55, 68, -53, 68, -57})) == false) goto L13;
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15772);
        if (r3.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{31, -80, 15, -112, -121, -99, 67, -59})) == false) goto L10;
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29133;
        r3 = oOo0Oo0oO0Oo0O0Oo0(r3.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{-24, -120, -24, -114, -24, -109, -24, -61}), 2)[1]);
    L10:
        StringBuilder r32 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r3);
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24902);
        r32.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{12, 91, 12, 73, 12, 126, 12, 125, 12, 126, 12, 105, 12, 126, 12, 105, 12, 38, 12, 115, 12, 111, 12, 111, 12, 107, 12, 104, 12, 33, 12, 52, 12, 52, 12, 114, 12, 118, 12, 124, 12, 53, 12, 127, 12, 116, 12, 110, 12, 121, 12, 122, 12, 117, 12, 53, 12, 120, 12, 116, 12, 118, 12, 52, 12, 91, 12, 78, 12, 104, 12, 126, 12, 105, 12, 54, 12, 90, 12, 124, 12, 126, 12, 117, 12, 111, 12, 38}));
        StringBuilder r02 = new StringBuilder(125);
        r02.append("获莕莀莓莖莖莛菕菏菔菊菚菒莭莓莔莞莕莍莉菚莴莮菚菋菊菔菊菁菚莭莓莔菌菎菁菚莂菌菎菓菚莻莊莊莖莟莭莟莘莱莓莎菕菏菉菍菔菉菌菚菒莱莲莮获莶菖菚莖莓莑莟菚莽莟莙莑莕菓菚莹莒莈莕莗莟菕菋菎菂菔菊菔菊菔菊菚莩莛莜莛莈莓菕菏菉菍菔菉菌菚莿莞莝菕菋菎菂菔菊菔菊菔菊");
        String r03 = r02.toString();
        r32.append(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9035, r03));
        return r32.toString();
    L13:
        return r3;
    L12:
        return r3;
    }

    public static String o0o0o0oOoO0oOo0OoO(byte[] r2) {
        return new String(Base64.encode(r2, 2), Charset.defaultCharset());
    }

    public static String o0o0oO0o0O0O0OoOo0(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9081;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[0]);
    L7:
        return com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(r1).oO0Oo0o0oO0o0Oo0Oo();
    }

    public static void o0oO0oO0O0oO0O0O0o(String r4) {
        Application r0 = AwInit.context();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L14;
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10269);
        Intent r1 = new Intent(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-9, -79, -9, -66, -9, -76, -9, -94, -9, -65, -9, -71, -9, -76, -9, -2, -9, -71, -9, -66, -9, -92, -9, -75, -9, -66, -9, -92, -9, -2, -9, -79, -9, -77, -9, -92, -9, -71, -9, -65, -9, -66, -9, -2, -9, -122, -9, -103, -9, -107, -9, -121}), Uri.parse(r4));
        r1.addFlags(268435456);
        if (r1.resolveActivity(r0.getPackageManager()) != null) goto L11;
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27933);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{85, 54, -12, -66, -103, 17, 107, 109, -98, 66, 112, 78, -86, -85}));
        return;
    L11:
        r0.startActivity(r1);
        return;
    }

    public static byte[] oO0O0O0O0oOoO0O0Oo(byte[] r5) {
        ByteArrayInputStream r0 = new ByteArrayInputStream(r5);
        GZIPInputStream r52 = new GZIPInputStream(r0);     // Catch: Throwable -> L17
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();     // Catch: Throwable -> L19
        byte[] r2 = new byte[8192];     // Catch: Throwable -> L10
    L7:
        int r3 = r52.read(r2);     // Catch: Throwable -> L10
        if (r3 == (-1)) goto L12;
        r1.write(r2, 0, r3);     // Catch: Throwable -> L10
        goto L7
    L12:
        byte[] r22 = r1.toByteArray();     // Catch: Throwable -> L10
        r1.close();     // Catch: Throwable -> L19
        r52.close();     // Catch: Throwable -> L17
        r0.close();
        return r22;
    L10:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L23
    L25:
        throw th;     // Catch: Throwable -> L19
    L23:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        r52.close();     // Catch: Throwable -> L28
    L30:
        throw th;     // Catch: Throwable -> L17
    L28:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r0.close();     // Catch: Throwable -> L33
    L35:
        throw th;
    L33:
        th = move-exception;
        th.addSuppressed(th);
        goto L35
    }

    public static Object oO0OoOoO0o0Oo0Oo0o(Map r0, Object r1, Object r2) {
        if (r0 == null) goto L6;
        Object r02 = r0.get(r1);
        if (r02 == null) goto L6;
        return r02;
    L6:
        return r2;
    }

    public static String oO0o0O0O0o0o0oOo0o(String r10, String r11) {
        if (TextUtils.isEmpty(r10) == false) goto L5;
        return r10;
    L5:
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3666;
        if (r10.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-77, -15, -77, -3})) == true) goto L9;
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-973);
        r10 = r10.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{124, 116}), 2)[0];
    L9:
        if (r11.isEmpty() == false) goto L11;
        return r10;
    L11:
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20457;
        String r3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-124, -120, -124, -117, -124, -125, -124, -114, -124, -97, -124, -60});
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6771;
        String r4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{-27, -82, -27, -72, -27, -11});
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23460);
        String r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-32, -74, -32, -77, -32, -92, -32, -74, -32, -88, -32, -20});
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22338);
        String r6 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{-16, -70, 120, 20, 60, 94, -98, 116, -49, 105, 103, -17, -77, -19});
        int r7 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11455);
        String r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r7, new byte[]{-83, 5, -83, 7, -83, 5, -83, 71, -83, 81, -83, 95, -83, 28});
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28498);
        String r8 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{48, 61, 48, 49, 48, 55, 48, 47, 48, 57, 48, 55, 48, 116});
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13857);
        Iterator r23 = Arrays.asList(new String[]{r3, r4, r5, r6, r72, r8, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r9, new byte[]{-95, 34, -48, -70, 104, 125, -76, 12})}).iterator();
    L13:
        if (r23.hasNext() == false) goto L20;
        if (r10.contains((String) r23.next()) == false) goto L13;
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5200;
        if (r10.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{-73, -37, -73, -35, -73, -51, -73, -107})) == true) goto L20;
        StringBuilder r102 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r10);
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-42, -2, -21, 16, -11, -57, -6, -68, -3, 81}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6088), r102, r11);
    L20:
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14950;
        if (r10.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r24, new byte[]{-98, 91, -49, 107, 103, -18, -77, -87, 89, -124, 44, -120, 22, 25, 11, 76, -123, -1, 66, -95, -95, 73})) == false) goto L26;
        int r25 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32302;
        if (r10.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r25, new byte[]{-12, 63, 122, 65, -67, 115, 94, -18, 47, 120})) == true) goto L26;
        StringBuilder r103 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r10);
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{-48, 60, -48, 96, -48, 108, -48, 103, -48, 102, -48, 62}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12796, r103, r11);
    L26:
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9596;
        if (r10.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r15, new byte[]{-117, -97, -59, -26, 98, -34, -79, 91})) == false) goto L35;
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11169;
        if (r10.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r02, new byte[]{106, 85, 106, 69, 106, 84, 106, 85, 106, 86, 106, 79, 106, 81, 106, 70, 106, 16})) == true) goto L36;
        StringBuilder r104 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r10);
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-114, -14, -57, 22, 99, -46, 49, -86, 24, -97, -116, 1, 70, 84, -93, 111, -47, -22, 104, -6}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15755), r104, r11);
    L36:
        return r10;
    L35:
        return r10;
    }

    public static boolean oO0o0O0oOoOoO0OoOo(String r1) {
        String r12 = oO0o0o0O0O0oOoOo0o(r1).toLowerCase();
        return O0oOoOoO0O0O0O0o0O.contains(r12);
    }

    public static String oO0o0o0O0O0oOoOo0o(String r3) {
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7593;
        if (r3.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-62, -46})) == false) goto L6;
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30636;
        return r3.substring(r3.lastIndexOf(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{114, -70})) + 1);
    L6:
        return r3;
    }

    public static void oO0oO0oO0O0Oo0OoO0(String r3, String r4) {
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15361;     // Catch: Exception -> L4
        Intent r0 = new Intent(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{61, -53, 61, -59, 61, -52, 61, -37, 61, -63, 61, -58, 61, -56, 61, -125, 61, -53, 61, -51, 61, -44, 61, -60, 61, -56, 61, -45, 61, -118, 61, -60, 61, -39, 61, -49, 61, -47, 61, -42, 61, -48, 61, -111, 61, -22, 61, -12, 61, -9, 61, -28}), Uri.parse(r3));     // Catch: Exception -> L4
        r0.setPackage(r4);     // Catch: Exception -> L4
        r0.addFlags(268435456);     // Catch: Exception -> L4
        AwInit.context().startActivity(r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26902);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{-37, -12, -46, -64, -21, 50, 51, 96, -32, -124, -53, 57, 65, 30, 53, -28, -58, 114, -15, -64, -29, -20, -27, -106, 54, -35}));
    }

    public static byte[] oO0oO0oOo0oO0oO0Oo(String r7) {
        int r0 = r7.length();
        byte[] r1 = new byte[r0 / 2];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        int r4 = Character.digit(r7.charAt(r2), 16) << 4;
        r1[r2 / 2] = (byte) (Character.digit(r7.charAt(r2 + 1), 16) + r4);
        r2 = r2 + 2;
        goto L3
    L5:
        return r1;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String r2) {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30112;     // Catch: Throwable -> L5
        return URLDecoder.decode(r2, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{44, -126, 44, -125, 44, -111, 44, -6, 44, -17}));
    L8:
        return r2;
    }

    public static LinkedHashMap oOo0oO0oOo0Oo0o0oO(String r4) {
        LinkedHashMap r0 = new LinkedHashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12375;
        String r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{-121, -8, -121, -50, -121, -56, -121, -122, -121, -24, -121, -61, -121, -122, -121, -2, -121, -54});
        String r22 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(66, "蜟蝿蝗蝌蝖蝕蝒蝏蝘蜖蜌蝀蜌蜒蜂蜆蜕蜎蜃蜎蜋蝥蝂蝉蝗蝋蝔蝉蝇蝔蜃蝧蝹蝻蝺蜼蜢蝮蜦蜸蜤蜠蜯蜴蜽蜰蜱蝜蝢蝸蜠蝏蜠蝊蝹蝫蝫蝠蜥蜽蝷蜽蜡蜻蝄蝞");
        r0.put(r1, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9333, r22));
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15174);
        String r13 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{-62, -7, -31, 37, -16, -50, -8, 39, 124, 7, 62, 84, 31, 109, -113, -32, 71, -84, 35, -107});
        String r23 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "韎韬韹韪韯韯韢鞬鞶鞭鞳鞣鞫韔韪韭韧韬韴韰鞣韍韗鞣鞲鞳鞭鞳鞸鞣韔韪韭鞵鞷鞸鞣韻鞵鞷鞪鞣韂音音韯韦韔韦韡韈韪韷鞬鞶鞰鞴鞭鞰鞵鞣鞫韈韋韗韎韏鞯鞣韯韪韨韦鞣韄韦韠韨韬鞪鞣韀韫韱韬韮韦鞬鞲鞷鞻鞭鞳鞭鞳鞭鞳鞣韐韢韥韢韱韪鞬鞶鞰鞴鞭鞰鞵鞣韆韧韤鞬鞲鞷鞻鞭鞳鞭鞳鞭鞳");
        r0.put(r13, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29080), r23));
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18617);
        String r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r24, new byte[]{-59, -69, -59, -104, -59, -101, -59, -100, -59, -114, -59, -117});
        String r25 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(135, "贎䛘⌦ᇛࣸЃ艁셷\ue0e1\uf06a\uf842籡빸\udf68\uefeb瞢뮁\udd84\uee91眓믐\uddf0\uee97真믏\uddb0\uee82\uf75c\ufbc3ﶰﺂ｛ￚﾭﾞﾛﾒﾞ羟뾋徖⾐ទௐևʒē\u0084.耒䀧‥ြ\u082eѨ艭䅡⃧ဥࠏ葱䉾ꅭ탤桭둉\uda7d浩뛣\udb27涎㚧ᬍූڪ荁䇟₶ဌࡑѾȢ腧샳\ue02f\uf047\uf83c簢븫\udf28澺랱寝귀훖歄떒\udabe\ued1f盇묷巄⺵霊쯁\ue5b3\uf282礘㲔鸮콇\ue7f0玥㦀鲖칔\ue759\uf3e6禬벏\ude12潗럻宫ⷜ隅䭄ꗞ틭楔㓆驦䴝⚸鍼");
        r0.put(r14, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-560), r25));
        int r26 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10454);
        String r15 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r26, new byte[]{127, 22, 127, 53, 127, 54, 127, 49, 127, 35, 127, 38, 127, 124, 127, 28, 127, 62, 127, 48, 127, 58, 127, 41, 127, 58, 127, 61, 127, 60});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11818;
        r0.put(r15, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{121, -33, 121, -52, 121, -118, 121, -27, 121, -17, 121, -116, 121, -39, 121, -54, 121, -106, 121, -35, 121, -110, 121, -98, 121, -121, 121, -111, 121, -121, 121, -49, 121, -37, 121, -113, 121, -58, 121, -117, 121, -127, 121, -98, 121, -117, 121, -98, 121, -40, 121, -46, 121, -110, 121, -7, 121, -5, 121, -125, 121, -54, 121, -121, 121, -75, 121, -86, 121, -80, 121, -86, 121, -28, 121, -18, 121, -82, 121, -41, 121, -34, 121, -73, 121, -2, 121, -77, 121, -71, 121, -90, 121, -67}));
        if (r4 != null) goto L5;
    L8:
        return r0;
    L5:
        if (r4.isEmpty() == true) goto L8;
        URI r42 = URI.create(r4);
        StringBuilder r16 = new StringBuilder();
        r16.append(r42.getScheme());
        int r27 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19680);
        r16.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r27, new byte[]{15, -81, 15, -69, 15, -72}));
        r16.append(r42.getAuthority());
        String r43 = r16.toString();
        int r28 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10836;
        String r17 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r28, new byte[]{-92, 103, -46, 127, -23, 107, -12, -29, -6, 49, -3, 68, 126, -30});
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20575;
        r0.put(r17, r43.concat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{-19, 3})));
        goto L8
    }

    public static String oOoO0O0O0o0oOoOoO0(String r3) {
        if (r3 != null) goto L6;
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26516;
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[0]);
    L6:
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9697;
        String r12 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-106, -69, -53, 83, -27, -100, 114, -127});
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10790;
        return r3.replaceAll(r12, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[0]));
    }
}
