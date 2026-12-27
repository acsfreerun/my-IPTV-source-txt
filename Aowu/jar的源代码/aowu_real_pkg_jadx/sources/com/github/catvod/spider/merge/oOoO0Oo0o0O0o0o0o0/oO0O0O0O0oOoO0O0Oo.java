package com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0;

import android.app.Application;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.spider.AwInit;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.URI;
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
    public static final String[] o0OoO0oO0oOoO0O0oO = {com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25910, new byte[]{68, -88, 68, -88, -17, 108, 94, 109, -123, 121, 68, -122, -17, 97}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29929), new byte[]{6, 56, 49, 3, -92, -119, -73, 16, -81, -45, 5, 64}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 796, new byte[]{-75, -40, 124, -66, 74, 84, -35, -121, -35, -121, -35, -121}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24268, new byte[]{-25, 18, 79, 36, -77, -123, -66, 106, -8, 76, -91, 26, -106, -54, -79, -118, -128, -121}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8209, new byte[]{-114, 91, 79, -114, 106, -29, 103, -82, 99, -105, -125, 97, -125, 98, 90, 126, 99, -12, 119, 15, -116, -52, 111, 25, 85, -103, -2, -114}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11499), new byte[]{70, 82, 81, -107, 81, 47, -97, -31, 106, 48, 76, 110, 81, 5, -32, 46}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11538), new byte[]{-97, -36, -77, 91, -127, -85, -90, -20, -98, 83, 103, 14, -90, -3, -74, -63, -77, -121, -90, 50, -68, -39, 23, -37, -118, -58, -98, 83, -73, 20, -90, -110, -90, -110, -90, -38, 104, 42, -74, -92, 127, -114, 23, -37, 127, -48, -116, 107, -67, -99, 23, -42}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6952), new byte[]{126, -121, 86, -98, 66, 103, 73, 13, 100, 2, 88, 7, 107, -90, 89, 28, 118, -76, -34, 14, -101, 92, -97, 7}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31411, new byte[]{-19, 88, 59, 36, 20, -59, -70, 101, 105, -67, 5, 81, -9, -86, 95, -90, -89, -47, -60, -73}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11799), new byte[]{-107, -102, 26, -38, -125, -7, -85, -42, -100, 27, -102, 88, -70, 97, -43, -44}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26816, new byte[]{-116, -18, -116, -90, -68, -24, -124, -99, -121, -14, 20, -53, -100, -49, -71, -11, -21, -122, -21, -111, 100, 17, -112, 14, -100, 49, -100, 60, -78, -117, -114, 74, 20, -34, -80, 77, -68, -8, -76, 28, -91, -37, -92, -104, -70, 46, -116, -80, -70, 72, -91, -15, -121, 57, -121, 56, 20, -60, -100, -64, -21, -120, -21, -112, -78, -53, -91, -123, -66, -86, 20, -32}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24310, new byte[]{-36, -39, -35, -118, -17, -20, -1, -106, -30, 115, -47, -120, 78, -110, -30, 112, -47, -123, -57, 21, -41, -67, -36, -46, -35, -121, -42, -100, -44, 17, -30, -127, -127, -118}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20558, new byte[]{-116, 15, -101, -56, -101, 114, 85, -68, -96, 109, -43, 67, -43, 66, -43, 66, -43, 74, -43, 68, -101, 88})};
    public static final Random oOo0Oo0oO0Oo0O0Oo0 = new Random();
    public static final Pattern O0OoO0OoOoOo0oO0oO = Pattern.compile(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28129, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(138, "\ue652\ue64f\ue64c\ue649\ue616\ue617\ue603\ue61c\ue65a\ue647\ue644\ue641\ue61f\ue619\ue61d\ue64e\ue61b\ue619\ue604\ue654\ue611\ue673\ue602\ue605\ue64f\ue610\ue655\ue619\ue65a\ue64a\ue654\ue611\ue666\ue676\ue673\ue66f\ue662\ue679\ue670\ue66b\ue66e\ue67e\ue660\ue622\ue66a\ue67a\ue620\ue674\ue676\ue66a\ue669\ue66a\ue627\ue653\ue633\ue623\ue628\ue67f\ue668\ue675\ue672\ue677\ue62c\ue62d\ue645\ue65a\ue610\ue60d\ue60a\ue60f\ue655\ue653\ue65b\ue608\ue641\ue643\ue65a\ue60a\ue628\ue65b\ue642\ue606\ue65b\ue61c\ue656\ue613\ue601\ue61d\ue656\ue61f\ue60d\ue60a\ue610\ue61b\ue602\ue609\ue62c\ue627\ue635\ue629\ue66d\ue623\ue631\ue669\ue633\ue62f\ue631\ue630\ue635\ue67e\ue628\ue63d\ue63e\ue63f\ue638\ue661\ue666\ue670\ue66d\ue625\ue636\ue637\ue630\ue668\ue668\ue66e\ue66e\ue67a\ue6cc\ue6d2\ue6dc\ue6dc\ue6d1\ue690\ue6c8\ue6d2\ue6c1\ue699")));
    public static final Pattern O0o0oOoOo0oOoO0o0O = Pattern.compile(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6358), new byte[]{85, 80, 85, 21, 85, 25, 85, 31, 85, 22, 85, 29, 85, 12, 85, 4, 85, 12, 85, 16, 85, 13, 85, 22, 85, 28, 85, 29, 85, 10, 85, 4, 85, 29, 85, 28, 85, 74, 85, 19, 85, 81, 85, 66, 85, 86, 85, 82}));
    public static final List O0oOoOoO0O0O0O0o0O = Arrays.asList(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17071, new byte[]{31, -114, 31, -99, 31, -103, 31, -105}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29160), new byte[]{88, -11, 88, -24, 88, -84}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14029), new byte[]{-51, 8, -26, -39, -13, 47}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32377, new byte[]{-93, 0, -47, -42, -24, -85}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27, new byte[]{-2, 94, 127, 112, 63, -8}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24824, new byte[]{-119, -60, -119, -45, -119, -52}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7507), new byte[]{-58, -24, -29, 51, 113, -49}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5276), new byte[]{-59, 67, -59, 94, -59, 73}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23105, new byte[]{9, 59, -124, -44}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31733, new byte[]{-110, -68, -110, -65, -110, -91}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24336), new byte[]{-90, 64, -90, 25, -90, 91}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12458), new byte[]{-97, 40, -97, 125, -97, 105}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27751), new byte[]{74, 89, 37, 82, -110, -88}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5727, new byte[]{-79, 109, 88, -11, -84, 37}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23735, new byte[]{43, -28, 43, -3, 43, -16}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23645), new byte[]{-24, 53, 116, 78}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14104), new byte[]{-28, -40, -28, -58, -28, -34, -28, -53}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31663), new byte[]{-119, -12, 68, -68, 34, 3, 17, 84}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9509, new byte[]{118, -98, 118, -125, 118, -106}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25874), new byte[]{-71, -75, -36, -34, -18, 0}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16919), new byte[]{-109, 44, -109, 48, -109, 119, -109, 52}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15865, new byte[]{-126, -123, 65, 14}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2577), new byte[]{-51, -4, -51, -15, -51, -18, -51, -32}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4217), new byte[]{106, 106, 53, 123, 26, -32}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29230, new byte[]{45, 116, 45, 104, 45, 40}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32333, new byte[]{-3, 76, -3, 76, -3, 78}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2105, new byte[]{88, 71, 44, 124, 22, 105, -117, 103}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15424), new byte[]{-69, 123, -35, -65, 110, -92}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3269), new byte[]{99, 32, 99, 49, 99, 36}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15925, new byte[]{77, -70, 77, -78, 77, -78}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21285, new byte[]{26, 61, 26, 98, 26, 39, 26, 107}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1748), new byte[]{93, 122, 93, 109, 93, 121}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8398, new byte[]{-65, 43, -65, 48, -65, 63}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28371), new byte[]{127, 93, -65, -23, 95, -71, 47, -107}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28392), new byte[]{71, -57, 71, -49, 71, -64, 71, -64}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23584), new byte[]{-97, 21, -97, 0}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22621, new byte[]{-5, 16, -5, 28, -5, 3}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22442), new byte[]{-30, -5, -30, -7, -30, -87}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24241, new byte[]{37, -30, 37, -15}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-359), new byte[]{48, -38, 48, -58, 48, -121}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 15559, new byte[]{60, 7, 30, 92, -113, 126}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 256, new byte[]{24, -13, 24, -9, 24, -6, 24, -9}));
    public static final List o0o0o0oOoO0oOo0OoO = Arrays.asList(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18551, new byte[]{54, 53, -101, 81, 77, -27}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1250, new byte[]{-39, 22, -39, 4, -39, 4}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3902, new byte[]{92, -42, -82, 33, 87, 72}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31839), new byte[]{39, 76, 39, 78, 39, 78}));
    public static final Pattern O0O0o0OoOo0oO0oO0o = Pattern.compile(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9160), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(105, "᪨穄飰\u1aff飶穀\u1afa碗吲\u1af5喬溍\u1af0䪦溈\u1af3準鄫\u1aee溕遂\u1ae9咟搰\u1ae4咐枀\u1ae7罼抜\u1ae2殾戜\u1add綫抢\u1ad8綬戚\u1adb燍䯜\u1ad6耺䯙\u1ad1肠䯚ᫌ挾䢛\u1acf魞硸᫊礕頉᫅䫍硶ᫀ趏樇᫃跲萟᪾甃稁᪹驏澭᪴謅澠᪷鈃澧᪲䙔䰭᪭䘤䷘᪨䘣䰫᪫᪹\u1aaf᪦᪨᪱᪡稛燭\u1a9c稤箜\u1a9f眏᪙仪竀᫁")), 2);
    public static final String[] oO0o0O0O0o0o0oOo0o = {com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23149, new byte[]{-21, 2, -64, 113}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21356), new byte[]{10, 89, 36, 33})};
    public static final Pattern o0o0oO0o0O0O0OoOo0 = Pattern.compile(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2764, new byte[]{-117, 30, -117, 4, -117, 104, -117, 31, -117, 36, -117, 104, -117, 63, -117, 117, -117, 104, -117, 124, -117, 24, -117, 62, -117, 113, -117, 105, -117, 56}));
    public static final Pattern oOoO0O0O0o0oOoOoO0 = Pattern.compile(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18884), new byte[]{40, -28, 119, -91, 40, -80, 84, 114, 40, -80, -78, 20, 40, -80, 40, -8, 40, -89, 40, -27}), 2);

    public static String O0O0o0OoOo0oO0oO0o(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String O0OoO0OoOoOo0oO0oO(String str) {
        try {
            return URLEncoder.encode(str, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1739, new byte[]{-119, 15, -119, 14, -119, 28, -119, 119, -119, 98}));
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static boolean O0OoO0o0o0oOo0oO0O(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : oO0o0O0O0o0o0oOo0o) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String O0OoOoO0OoO0o0O0Oo(java.lang.String r12) {
        /*
            r1 = 16
            java.net.URL r0 = new java.net.URL     // Catch: java.lang.Exception -> L44
            r0.<init>(r12)     // Catch: java.lang.Exception -> L44
            java.lang.String r2 = r0.getHost()     // Catch: java.lang.Exception -> L44
            if (r2 == 0) goto L5a
            boolean r3 = r2.isEmpty()     // Catch: java.lang.Exception -> L44
            if (r3 == 0) goto L14
            goto L5a
        L14:
            java.lang.String r7 = java.net.IDN.toASCII(r2)     // Catch: java.lang.Exception -> L44
            java.net.URI r4 = new java.net.URI     // Catch: java.lang.Exception -> L44
            java.lang.String r5 = r0.getProtocol()     // Catch: java.lang.Exception -> L44
            java.lang.String r2 = r0.getAuthority()     // Catch: java.lang.Exception -> L44
            if (r2 == 0) goto L46
            java.lang.String r2 = r0.getAuthority()     // Catch: java.lang.Exception -> L44
            int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()     // Catch: java.lang.Exception -> L44
            r6 = 2
            byte[] r6 = new byte[r6]     // Catch: java.lang.Exception -> L44
            r6 = {x0096: FILL_ARRAY_DATA , data: [12, -25} // fill-array     // Catch: java.lang.Exception -> L44
            r3 = r3 ^ 11647(0x2d7f, float:1.6321E-41)
            java.lang.String r3 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, r6)     // Catch: java.lang.Exception -> L44
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Exception -> L44
            if (r2 == 0) goto L46
            java.lang.String r2 = r0.getUserInfo()     // Catch: java.lang.Exception -> L44
        L42:
            r6 = r2
            goto L48
        L44:
            r0 = move-exception
            goto L7c
        L46:
            r2 = 0
            goto L42
        L48:
            int r8 = r0.getPort()     // Catch: java.lang.Exception -> L44
            java.lang.String r9 = r0.getPath()     // Catch: java.lang.Exception -> L44
            r10 = 0
            r11 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L44
            java.lang.String r12 = r4.toString()     // Catch: java.lang.Exception -> L44
            return r12
        L5a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L44
            r0.<init>()     // Catch: java.lang.Exception -> L44
            byte[] r2 = new byte[r1]     // Catch: java.lang.Exception -> L44
            r2 = {x009c: FILL_ARRAY_DATA , data: [122, -88, 115, -99, -106, -85, 120, -40, 31, 29, 31, 26, 31, 4, -32, 82} // fill-array     // Catch: java.lang.Exception -> L44
            int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()     // Catch: java.lang.Exception -> L44
            r3 = r3 ^ 30264(0x7638, float:4.2409E-41)
            java.lang.String r2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, r2)     // Catch: java.lang.Exception -> L44
            r0.append(r2)     // Catch: java.lang.Exception -> L44
            r0.append(r12)     // Catch: java.lang.Exception -> L44
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L44
            com.github.catvod.crawler.SpiderDebug.log(r0)     // Catch: java.lang.Exception -> L44
            return r12
        L7c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            byte[] r1 = new byte[r1]
            r1 = {x00a8: FILL_ARRAY_DATA , data: [81, -70, -86, 48, -58, -58, -58, -78, -58, -78, -58, -83, -58, -40, -58, -61} // fill-array
            int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()
            r4 = r4 ^ (-4374(0xffffffffffffeeea, float:NaN))
            java.lang.String r12 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(r1, r4, r3, r12)
            r2.<init>(r12, r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoOoO0OoO0o0O0Oo(java.lang.String):java.lang.String");
    }

    public static String O0o0oOoOo0oOoO0o0O(String str) {
        return new String(Base64.decode(str, 2), Charset.defaultCharset());
    }

    public static String O0oOo0OoOo0o0o0o0o() {
        return Settings.Secure.getString(AwInit.context().getContentResolver(), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21600), new byte[]{13, 10, 13, 5, 13, 15, 13, 25, 13, 4, 13, 2, 13, 15, 13, 52, 13, 2, 13, 15}));
    }

    public static String O0oOoO0O0Oo0OoOo0o(String str) {
        return (String) oO0OoOoO0o0Oo0Oo0o(O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO, str, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6610, new byte[0]));
    }

    public static String O0oOoOoO0O0O0O0o0O(String str) {
        return new String(Base64.decode(str, 10));
    }

    public static String Oo0O0o0oO0o0oOoOo0(HashMap map, boolean z) {
        if (map == null || map.isEmpty()) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7787, new byte[0]);
        }
        ArrayList arrayList = new ArrayList(map.keySet());
        if (z) {
            Collections.sort(arrayList);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            String str = (String) arrayList.get(i);
            String strOO0o0O0O0o0o0oOo0o = (String) map.get(str);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            sb.append('=');
            if (strOO0o0O0O0o0o0oOo0o == null) {
                strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32335), new byte[0]);
            }
            sb.append(strOO0o0O0O0o0o0oOo0o);
        }
        return sb.toString();
    }

    public static HashMap Oo0Oo0o0O0Oo0O0O0o() {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29900, new byte[]{19, 114, -119, -32, -60, -84, 98, 22, 49, 31, -104, -40, 76, 43, 38, 67, 19, 125, -119, -3}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28205), new byte[]{-53, 76, -53, 73, -53, 73, -53, 84, -53, 83, -53, 86, -53, 10, -53, 23, -53, 5, -53, 27, -53, 24, -53, 6, -53, 31}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24081), new byte[]{-125, 28, -125, 17, -125, 19, -125, 8, -125, 30, -125, 20, -125, 13, -125, 85, -125, 3, -125, 15, -125, 5, -125, 17}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15948, new byte[]{-91, -126, -91, -110, -91, -111, -91, -116, -91, -114, -91, -123, -91, -124, -91, -112, -91, -126, -91, -123, -91, -121, -91, -57, -91, -123, -91, -99, -91, -126, -91, -126, -91, -33, -91, -46, -91, -123, -91, -107, -91, -113, -91, -126, -91, -38, -91, -124, -91, -105, -91, -101, -91, -112, -91, -106, -91, -45, -91, -34, -91, -41, -91, -45, -91, -23}));
        return map;
    }

    public static void OoO0oO0O0oO0O0oO0o(File file) {
        try {
            Intent intent = new Intent(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25203, new byte[]{-121, 5, -121, 11, -121, 2, -121, 21, -121, 15, -121, 8, -121, 6, -121, 77, -121, 5, -121, 3, -121, 26, -121, 10, -121, 6, -121, 29, -121, 68, -121, 10, -121, 23, -121, 1, -121, 31, -121, 24, -121, 30, -121, 95, -121, 36, -121, 58, -121, 57, -121, 42}));
            intent.setDataAndType(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(AwInit.context(), OoO0oOoO0O0Oo0oO0o(), file), o0Oo0o0O0o0o0o0O0o(file));
            intent.addFlags(1);
            intent.addFlags(268435456);
            Intent intentCreateChooser = Intent.createChooser(intent, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15974, new byte[]{123, -113, -119, 111, -119, -43, -76, -122, -114, 63, -76, -119}));
            intentCreateChooser.addFlags(268435456);
            AwInit.context().startActivity(intentCreateChooser);
        } catch (Exception e) {
            e.printStackTrace();
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8841), new byte[]{-80, -79, -71, -124, -73, 2, -118, 81, -80, -42, -101, -89, -43, 107}) + e);
        }
    }

    public static String OoO0oOoO0O0Oo0oO0o() {
        try {
            ProviderInfo[] providerInfoArr = AwInit.context().getPackageManager().getPackageInfo(AwInit.context().getPackageName(), 8).providers;
            if (providerInfoArr == null) {
                return null;
            }
            for (ProviderInfo providerInfo : providerInfoArr) {
                String str = providerInfo.name;
                if (str != null) {
                    if (str.toLowerCase().contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24117), new byte[]{-47, 100, -47, 102, -47, 123, -47, 98, -47, 125, -47, 112, -47, 113, -47, 102}))) {
                        return providerInfo.authority;
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String OoOo0Oo0Oo0o0o0Oo0(String str) {
        return (str == null || str.length() <= 1) ? str : str.substring(0, str.length() - 1);
    }

    public static String o0O0oO0O0oO0O0o0Oo(long j) {
        return new SimpleDateFormat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19607, new byte[]{97, -92, 97, -91, 97, -90, 97, -89, 97, -10, 97, -107, 97, -106, 97, -11, 97, -79, 97, -80, 97, -9, 97, -98, 97, -103, 97, -22, 97, -66, 97, -65, 97, -9, 97, -65, 97, -68})).format(new Date(j));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01dd, code lost:
    
        if (r4.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10258, new byte[]{15, -5, 15, -32, 15, -12})) != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01f0, code lost:
    
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9126, new byte[]{118, 20, 118, 16, 118, 28, 118, 26, 118, 24, 118, 82, 118, 23, 118, 13, 118, 24, 118, 26});
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0043, code lost:
    
        if (r4.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16931), new byte[]{-103, 12, 76, -61, 38, 60, 19, 75})) != false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String o0Oo0o0O0o0o0o0O0o(java.io.File r4) {
        /*
            Method dump skipped, instructions count: 1227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0Oo0o0O0o0o0o0O0o(java.io.File):java.lang.String");
    }

    public static String o0Oo0oO0o0oO0OoO0o(String str) {
        if (!str.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2995), new byte[]{-120, 23}))) {
            return str;
        }
        return str.substring(0, str.lastIndexOf(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9651, new byte[]{-60, -25})));
    }

    public static String o0OoO0o0Oo0o0o0OoO(byte[] bArr) {
        try {
            return new String(oO0O0O0O0oOoO0O0Oo(bArr), StandardCharsets.UTF_8);
        } catch (IOException unused) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11310), new byte[0]);
        }
    }

    public static List o0OoO0oO0oOoO0O0oO(String str) {
        return Arrays.asList(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17166, new byte[]{92, 63, 92, 53, 92, 52, 92, 57, 92, 54, 92, 48, 92, 46}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9688), new byte[]{-4, 9, 14, -23, 59, -33, 56, 13}), O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11405, new byte[]{126, 59, -65, 64, 95, -6, 47, -86, 23, -116, -117, -100, -59, -118})), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{108, -14, 97, -20, 100, 126, 103, -84, -52, -69}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4125, new StringBuilder(), str), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17135), new byte[]{43, -16, 26, -107, 46, 40, 45, -6})));
    }

    public static String o0OoOoOo0O0OoOoOo0(int i) {
        if (i < 10000) {
            return String.valueOf(i);
        }
        return String.format(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24852), new byte[]{57, -8, -100, -64, -50, 70, -25, 93, -67, -102}), Double.valueOf(i / 10000.0d));
    }

    public static boolean o0o0o0O0O0OoO0oOo0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return O0O0o0OoOo0oO0oO0o.matcher(str).find();
    }

    public static String o0o0o0OoOo0o0oO0oO(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5463), new byte[]{68, -127, 68, -54, 68, -62, 68, -39, 68, -55, 68, -53, 68, -57}))) {
            return str;
        }
        if (str.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15772), new byte[]{31, -80, 15, -112, -121, -99, 67, -59}))) {
            str = oOo0Oo0oO0Oo0O0Oo0(str.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29133, new byte[]{-24, -120, -24, -114, -24, -109, -24, -61}), 2)[1]);
        }
        StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str);
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24902), new byte[]{12, 91, 12, 73, 12, 126, 12, 125, 12, 126, 12, 105, 12, 126, 12, 105, 12, 38, 12, 115, 12, 111, 12, 111, 12, 107, 12, 104, 12, 33, 12, 52, 12, 52, 12, 114, 12, 118, 12, 124, 12, 53, 12, 127, 12, 116, 12, 110, 12, 121, 12, 122, 12, 117, 12, 53, 12, 120, 12, 116, 12, 118, 12, 52, 12, 91, 12, 78, 12, 104, 12, 126, 12, 105, 12, 54, 12, 90, 12, 124, 12, 126, 12, 117, 12, 111, 12, 38}));
        StringBuilder sb = new StringBuilder(125);
        sb.append("获莕莀莓莖莖莛菕菏菔菊菚菒莭莓莔莞莕莍莉菚莴莮菚菋菊菔菊菁菚莭莓莔菌菎菁菚莂菌菎菓菚莻莊莊莖莟莭莟莘莱莓莎菕菏菉菍菔菉菌菚菒莱莲莮获莶菖菚莖莓莑莟菚莽莟莙莑莕菓菚莹莒莈莕莗莟菕菋菎菂菔菊菔菊菔菊菚莩莛莜莛莈莓菕菏菉菍菔菉菌菚莿莞莝菕菋菎菂菔菊菔菊菔菊");
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9035, sb.toString()));
        return sbOO0oO0oOo0oO0oO0Oo.toString();
    }

    public static String o0o0o0oOoO0oOo0OoO(byte[] bArr) {
        return new String(Base64.encode(bArr, 2), Charset.defaultCharset());
    }

    public static String o0o0oO0o0O0O0OoOo0(String str) {
        if (!TextUtils.isEmpty(str)) {
            return com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(str).oO0Oo0o0oO0o0Oo0Oo();
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9081, new byte[0]);
    }

    public static void o0oO0oO0O0oO0O0O0o(String str) {
        Application applicationContext = AwInit.context();
        if (applicationContext == null || TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10269), new byte[]{-9, -79, -9, -66, -9, -76, -9, -94, -9, -65, -9, -71, -9, -76, -9, -2, -9, -71, -9, -66, -9, -92, -9, -75, -9, -66, -9, -92, -9, -2, -9, -79, -9, -77, -9, -92, -9, -71, -9, -65, -9, -66, -9, -2, -9, -122, -9, -103, -9, -107, -9, -121}), Uri.parse(str));
        intent.addFlags(268435456);
        if (intent.resolveActivity(applicationContext.getPackageManager()) != null) {
            applicationContext.startActivity(intent);
        } else {
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27933), new byte[]{85, 54, -12, -66, -103, 17, 107, 109, -98, 66, 112, 78, -86, -85}));
        }
    }

    public static byte[] oO0O0O0O0oOoO0O0Oo(byte[] bArr) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr2 = new byte[8192];
                    while (true) {
                        int i = gZIPInputStream.read(bArr2);
                        if (i == -1) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            gZIPInputStream.close();
                            byteArrayInputStream.close();
                            return byteArray;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i);
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static Object oO0OoOoO0o0Oo0Oo0o(Map map, Object obj, Object obj2) {
        Object obj3;
        return (map == null || (obj3 = map.get(obj)) == null) ? obj2 : obj3;
    }

    public static String oO0o0O0O0o0o0oOo0o(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3666, new byte[]{-77, -15, -77, -3}))) {
            str = str.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-973), new byte[]{124, 116}), 2)[0];
        }
        if (str2.isEmpty()) {
            return str;
        }
        Iterator it = Arrays.asList(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20457, new byte[]{-124, -120, -124, -117, -124, -125, -124, -114, -124, -97, -124, -60}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6771, new byte[]{-27, -82, -27, -72, -27, -11}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23460), new byte[]{-32, -74, -32, -77, -32, -92, -32, -74, -32, -88, -32, -20}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22338), new byte[]{-16, -70, 120, 20, 60, 94, -98, 116, -49, 105, 103, -17, -77, -19}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11455), new byte[]{-83, 5, -83, 7, -83, 5, -83, 71, -83, 81, -83, 95, -83, 28}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28498), new byte[]{48, 61, 48, 49, 48, 55, 48, 47, 48, 57, 48, 55, 48, 116}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13857), new byte[]{-95, 34, -48, -70, 104, 125, -76, 12})).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (str.contains((String) it.next())) {
                if (!str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5200, new byte[]{-73, -37, -73, -35, -73, -51, -73, -107}))) {
                    return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-42, -2, -21, 16, -11, -57, -6, -68, -3, 81}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6088), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str), str2);
                }
            }
        }
        if (str.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14950, new byte[]{-98, 91, -49, 107, 103, -18, -77, -87, 89, -124, 44, -120, 22, 25, 11, 76, -123, -1, 66, -95, -95, 73}))) {
            if (!str.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32302, new byte[]{-12, 63, 122, 65, -67, 115, 94, -18, 47, 120}))) {
                return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{-48, 60, -48, 96, -48, 108, -48, 103, -48, 102, -48, 62}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12796, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str), str2);
            }
        }
        if (!str.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9596, new byte[]{-117, -97, -59, -26, 98, -34, -79, 91}))) {
            return str;
        }
        if (str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11169, new byte[]{106, 85, 106, 69, 106, 84, 106, 85, 106, 86, 106, 79, 106, 81, 106, 70, 106, 16}))) {
            return str;
        }
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-114, -14, -57, 22, 99, -46, 49, -86, 24, -97, -116, 1, 70, 84, -93, 111, -47, -22, 104, -6}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15755), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str), str2);
    }

    public static boolean oO0o0O0oOoOoO0OoOo(String str) {
        return O0oOoOoO0O0O0O0o0O.contains(oO0o0o0O0O0oOoOo0o(str).toLowerCase());
    }

    public static String oO0o0o0O0O0oOoOo0o(String str) {
        if (!str.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7593, new byte[]{-62, -46}))) {
            return str;
        }
        return str.substring(str.lastIndexOf(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30636, new byte[]{114, -70})) + 1);
    }

    public static void oO0oO0oO0O0Oo0OoO0(String str, String str2) {
        try {
            Intent intent = new Intent(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15361, new byte[]{61, -53, 61, -59, 61, -52, 61, -37, 61, -63, 61, -58, 61, -56, 61, -125, 61, -53, 61, -51, 61, -44, 61, -60, 61, -56, 61, -45, 61, -118, 61, -60, 61, -39, 61, -49, 61, -47, 61, -42, 61, -48, 61, -111, 61, -22, 61, -12, 61, -9, 61, -28}), Uri.parse(str));
            intent.setPackage(str2);
            intent.addFlags(268435456);
            AwInit.context().startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26902), new byte[]{-37, -12, -46, -64, -21, 50, 51, 96, -32, -124, -53, 57, 65, 30, 53, -28, -58, 114, -15, -64, -29, -20, -27, -106, 54, -35}));
        }
    }

    public static byte[] oO0oO0oOo0oO0oO0Oo(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) (Character.digit(str.charAt(i + 1), 16) + (Character.digit(str.charAt(i), 16) << 4));
        }
        return bArr;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String str) {
        try {
            return URLDecoder.decode(str, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30112, new byte[]{44, -126, 44, -125, 44, -111, 44, -6, 44, -17}));
        } catch (Throwable unused) {
            return str;
        }
    }

    public static LinkedHashMap oOo0oO0oOo0Oo0o0oO(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12375, new byte[]{-121, -8, -121, -50, -121, -56, -121, -122, -121, -24, -121, -61, -121, -122, -121, -2, -121, -54}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9333, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(66, "蜟蝿蝗蝌蝖蝕蝒蝏蝘蜖蜌蝀蜌蜒蜂蜆蜕蜎蜃蜎蜋蝥蝂蝉蝗蝋蝔蝉蝇蝔蜃蝧蝹蝻蝺蜼蜢蝮蜦蜸蜤蜠蜯蜴蜽蜰蜱蝜蝢蝸蜠蝏蜠蝊蝹蝫蝫蝠蜥蜽蝷蜽蜡蜻蝄蝞")));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15174), new byte[]{-62, -7, -31, 37, -16, -50, -8, 39, 124, 7, 62, 84, 31, 109, -113, -32, 71, -84, 35, -107}), com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29080), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "韎韬韹韪韯韯韢鞬鞶鞭鞳鞣鞫韔韪韭韧韬韴韰鞣韍韗鞣鞲鞳鞭鞳鞸鞣韔韪韭鞵鞷鞸鞣韻鞵鞷鞪鞣韂音音韯韦韔韦韡韈韪韷鞬鞶鞰鞴鞭鞰鞵鞣鞫韈韋韗韎韏鞯鞣韯韪韨韦鞣韄韦韠韨韬鞪鞣韀韫韱韬韮韦鞬鞲鞷鞻鞭鞳鞭鞳鞭鞳鞣韐韢韥韢韱韪鞬鞶鞰鞴鞭鞰鞵鞣韆韧韤鞬鞲鞷鞻鞭鞳鞭鞳鞭鞳")));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18617), new byte[]{-59, -69, -59, -104, -59, -101, -59, -100, -59, -114, -59, -117}), com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-560), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(135, "贎䛘⌦ᇛࣸЃ艁셷\ue0e1\uf06a\uf842籡빸\udf68\uefeb瞢뮁\udd84\uee91眓믐\uddf0\uee97真믏\uddb0\uee82\uf75c\ufbc3ﶰﺂ｛ￚﾭﾞﾛﾒﾞ羟뾋徖⾐ទௐևʒē\u0084.耒䀧‥ြ\u082eѨ艭䅡⃧ဥࠏ葱䉾ꅭ탤桭둉\uda7d浩뛣\udb27涎㚧ᬍූڪ荁䇟₶ဌࡑѾȢ腧샳\ue02f\uf047\uf83c簢븫\udf28澺랱寝귀훖歄떒\udabe\ued1f盇묷巄⺵霊쯁\ue5b3\uf282礘㲔鸮콇\ue7f0玥㦀鲖칔\ue759\uf3e6禬벏\ude12潗럻宫ⷜ隅䭄ꗞ틭楔㓆驦䴝⚸鍼")));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10454), new byte[]{127, 22, 127, 53, 127, 54, 127, 49, 127, 35, 127, 38, 127, 124, 127, 28, 127, 62, 127, 48, 127, 58, 127, 41, 127, 58, 127, 61, 127, 60}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11818, new byte[]{121, -33, 121, -52, 121, -118, 121, -27, 121, -17, 121, -116, 121, -39, 121, -54, 121, -106, 121, -35, 121, -110, 121, -98, 121, -121, 121, -111, 121, -121, 121, -49, 121, -37, 121, -113, 121, -58, 121, -117, 121, -127, 121, -98, 121, -117, 121, -98, 121, -40, 121, -46, 121, -110, 121, -7, 121, -5, 121, -125, 121, -54, 121, -121, 121, -75, 121, -86, 121, -80, 121, -86, 121, -28, 121, -18, 121, -82, 121, -41, 121, -34, 121, -73, 121, -2, 121, -77, 121, -71, 121, -90, 121, -67}));
        if (str != null && !str.isEmpty()) {
            URI uriCreate = URI.create(str);
            linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10836, new byte[]{-92, 103, -46, 127, -23, 107, -12, -29, -6, 49, -3, 68, 126, -30}), (uriCreate.getScheme() + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19680), new byte[]{15, -81, 15, -69, 15, -72}) + uriCreate.getAuthority()).concat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20575, new byte[]{-19, 3})));
        }
        return linkedHashMap;
    }

    public static String oOoO0O0O0o0oOoOoO0(String str) {
        if (str == null) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26516, new byte[0]);
        }
        return str.replaceAll(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9697, new byte[]{-106, -69, -53, 83, -27, -100, 114, -127}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10790, new byte[0]));
    }
}
