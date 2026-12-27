package com.github.catvod.spider;

import android.content.Context;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class YIys extends Spider {
    public static int o0o0o0oOoO0oOo0OoO = 1399281856;
    public String O0OoO0OoOoOo0oO0oO;
    public String O0o0oOoOo0oOoO0o0O;
    public final String[][] O0oOoOoO0O0O0O0o0O;

    public YIys() {
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28204, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(1132, "JNNCSCDDFmT`FpNEF`NNaB?BHU}RjT7pCV^MLh]NoqdIFVBAEVFpUCBKJFl@F6RBEoJDQQJ\u007fACFTE`IQEFhJD7Aj]jk~eQU~c_I7JU?pOV^CQVVCCE]E]j]wdj6RdiQ}cDEH]_U4e4MufP2iJE3_CSBpJCB~HSB7JC`~IAh_CSJpJSN}JSB7JC`~IAhpUCBKJFl@F6RBEoJDQQJ\u007fACFTE`IQEFhJD7Aj]jk~eQU~c_I7JU?pOV^CQVVCCE]E]j]wdj6RdiQ}cDEH]_U4e4MufP2iJNNENmFIE`lvoln@>p7EFVBAFFHDFV?FJNNED`LDFVBFsNSJJ\u007fdrf2Utf5AThHrm}4jRSHPR`MiKQPUB]^>i]HN@36p4Ta^qj3TBOn4~^M7pSt~BobNt}\u007f1b(mfuJ4d6UI`6koh>Iro1CsmQU1Avf^q](Kt1uikf6aSPderflDIujubNcNdJOk,2in41v6Ju4Ks5WwIJDFnJOvNmOIUvuTL1jVBreP_KqnUjQTUKVBT\u007f@>aoph_F4oF(Wb53(WO\u007fN6Wdq5P_e>i2VO@Iae5Q6J1,hA3iN>0>wsFjC`Fw1}\u007f@?C6`q}>V7spjVQ@bACcDELIpQ1`eo,7s,iqrmFumvPfM@dsE,c6BIjOW3ic@~O45>MLEIq4eIWA~aqJJAu57AVNCFVFEh7NpVCFcE`IQOV3BA`VRE\u007f(T22}fpj1nVKTpbkFVROSB~K7pCp^CQU7SFVO(EFRpFpBE(}FHE`IQOV?EFa?BEFJDFV^pCV^MLh]NoqdIFVBAEVFC``BEFNk_to]1vJK>6sjej}SDiKV~AB5iwI(tqvb,,BWelSaHsCNrRARfIR25V4B`02I4SoQpKhaCpU6s4Jr6M>VtQsATR}wB7iWN\u007fEtA]Qwnlw}rV^7\u007f5,d71klo6VA165T3]CiI~b5q0RtCTLb`jV@F4@PmIv2kPRoW`lqN]aA_ObQ]K`h(eImU>bRMs@\u007fRFFu`AR5OcP54PM]f4P4TFLC7j7n,p}blrme`aNbAk\u007fhQhs3rhkr>u\u007fm2lACIdAi3M5cO~?b`E}w>7T\u007fceEl1]uQ>(]Aq`u@,DMWeABa\u007fhmaOU]3?\u007f4bq]LnS4(]w`3M`?lkDIH6fFATAOE^5l`\u007fd,vfsq>t:"));
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9851, new byte[]{-45, -116, -45, -111, -45, -110, -45, -105, -45, -109, -45, -37, -45, -51, -45, -52, -45, -115, -45, -127, -45, -117, -45, -122, -45, -113, -45, -35, -45, -117, -45, -125, -45, -38, -45, -116, -45, -97, -45, -114, -45, -125, -45, -63, -45, -57, -45, -35, -45, -97, -45, -110, -45, -109});
        this.O0oOoOoO0O0O0O0o0O = new String[][]{new String[]{com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30842), new byte[]{-33, 34, 111, -48, 55, -77, 27, -122, -115, -112, -58, -109, -29, 78, 113, -60}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14247, new byte[]{96, 27, 96, 59, 96, 34, 96, 59, 96, 5, 96, 33, 96, 109, 96, 33}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31497, new byte[]{106, 77, 106, 72, 106, 106, 106, 74, 106, 65, 106, 26, 106, 107, 106, 78}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8220), new byte[]{-21, -51, -21, -26, -21, -32, -21, -18, -21, -10, -21, -8, -21, -70, -21, -28}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22746, new byte[]{-11, -74, -11, -98, -11, -127, -11, -110, -11, -81, -11, -58, -11, -114, -11, -98}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9864), new byte[]{-43, 80, -43, 121, -43, 35, -43, 108, -43, 116, -43, 121, -43, 104, -43, 123}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13171), new byte[]{48, -19, 48, -25, 48, -17, 48, -69, 48, -57, 48, -32, 48, -27, 48, -31}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 107, new byte[]{-43, -15, -43, -49, -43, -114, -43, -44, -43, -45, -43, -54, -43, -114, -43, -42}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10407, new byte[]{-42, 39, 107, 66, -75, -21, -38, -84, 109, 20, 54, -38, -101, 106, 77, -23}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28709, new byte[]{35, 52, 35, 60, 35, 60, 35, 26, 35, 54, 35, 60, 35, 46, 35, 107})}, new String[]{com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18657), new byte[]{111, -124, 111, -116, 111, -73, 111, -116, 111, -124, 111, -114, 111, -39, 111, -118}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32743), new byte[]{-61, -53, -31, -67, 112, -122, -72, 64, -36, 106, -18, 104, -9, 123, 123, -66}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28195), new byte[]{15, 5, -121, -51, -61, -86, 97, -120, -80, -99, 88, 67, 44, 94, 22, 118}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23750, new byte[]{-55, -126, -55, -118, -55, -75, -55, -45, -55, -112, -55, -117, -55, -126, -55, -47}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-951), new byte[]{-83, -99, 86, -125, 43, 51, -107, -44, 74, -26, 37, 12, 18, -33, -119, 52}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29772), new byte[]{31, 55, 31, 24, 31, 17, 31, 18, 31, 24, 31, 70, 31, 6, 31, 18}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25579), new byte[]{-63, -49, 96, -80, -80, 7, 88, 114, 44, 111, -106, 102, -53, 62, -27, -62}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8782, new byte[]{-67, -67, -67, -79, -67, -23, -67, -128, -67, -68, -67, -75, -67, -81, -67, -85}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17223), new byte[]{50, 100, 50, 115, 50, 99, 50, 121, 50, 65, 50, 32, 50, 122, 50, 123}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10089), new byte[]{10, -77, 10, -99, 10, -121, 10, -98, 10, -98, 10, -107, 10, -103, 10, -63})}};
    }

    public static ArrayList O0OoO0OoOoOo0oO0oO(JsonArray r5) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1761564157);
        if (r0 != (-1761564157)) goto L5;
        int r02 = o0o0o0oOoO0oOo0OoO + 24;
    L9:
        o0o0o0oOoO0oOo0OoO = r02 & (-2);
        ArrayList r03 = new ArrayList();
        Iterator r52 = r5.iterator();
    L15:
        if (r52.hasNext() == false) goto L20;
        JsonObject r1 = ((JsonElement) r52.next()).getAsJsonObject();
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2225;
        if (oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{115, 74, 115, 83, 115, 88, 115, 126, 115, 93, 115, 82, 115, 82, 115, 89, 115, 78, 115, 110, 115, 89, 115, 81, 115, 93, 115, 78, 115, 87}))) == true) goto L15;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r2 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23427);
        r2.OoO0oOoO0O0Oo0oO0o(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{53, -58, 26, -77})));
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30305;
        r2.oO0o0o0O0O0oOoOo0o(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{-83, 127, -83, 112, -83, 124, -83, 116})));
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1339;
        r2.o0Oo0o0O0o0o0o0O0o(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r43, new byte[]{112, -108, 112, -116, 112, -124, 112, -79, 112, -113, 112, -124})));
        int r44 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21348);
        r2.oO0oO0oOo0oO0oO0Oo(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(r1, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r44, new byte[]{104, 96, 104, 120, 104, 112, 104, 71, 104, 119, 104, 126, 104, 113, 104, 99, 104, 117, 104, 108})));
        r03.add(r2);
        goto L15
    L20:
        return r03;
    L5:
        if (r0 != 1430061705) goto L7;
        r02 = o0o0o0oOoO0oOo0OoO + 76;
        goto L9
    L7:
        if (r0 == 1914900316) goto L10;
        r02 = o0o0o0oOoO0oOo0OoO + 2;
        goto L9
    L10:
        r02 = o0o0o0oOoO0oOo0OoO + 236;
        goto L9
    }

    public static LinkedHashMap o0OoO0oO0oOoO0O0oO() {
        LinkedHashMap r0 = new LinkedHashMap();
        switch(((-1491210573) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1491210573: goto L10;
            case -1151617660: goto L9;
            case -313639597: goto L8;
            case -247393887: goto L7;
            case 848635160: goto L6;
            default: goto L4;
        };
    L4:
        int r1 = o0o0o0oOoO0oOo0OoO + 116;
    L5:
        o0o0o0oOoO0oOo0OoO = r1 & (-2);
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-402);
        String r13 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{-117, -87, -59, -115, -30, -102, 113, 13, 56, -110, 28, 30, -114, 72, 71, 114, 35, -27, 17, -79});
        byte[] r2 = {25, 126, 25, 80, 25, 89, 25, 78, 25, 84, 25, 83, 25, 93, 25, 23, 25, 120, 25, 93, 25, 125, 25, 64, 25, 71, 25, 66, 25, 2, 25, 16, 25, 7, 25, 98, 25, 97, 25, 103, 25, 4, 25, 115, 25, 122, 25, 105, 25, 102, 25, 103, 25, 30, 25, 4, 25, 22, 25, 12, 25, 22, 25, 14, 25, 46, 25, 49, 25, 40, 25, 43, 25, 42, 25, 33, 25, 57, 25, 41, 25, 36, 25, 57, 25, 36, 25, 61};
        switch(((-617518497) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1339248509: goto L19;
            case -617518497: goto L18;
            case 154090719: goto L17;
            case 620783083: goto L16;
            case 1878327232: goto L15;
            default: goto L13;
        };
    L13:
        int r3 = o0o0o0oOoO0oOo0OoO + 198;
    L14:
        o0o0o0oOoO0oOo0OoO = r3 & (-2);
        r0.put(r13, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27192, r2));
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28294;
        String r14 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r22, new byte[]{123, -122, 123, -105, 123, -105, 123, -22, 123, -114, 123, -125});
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1783843283);
        if (r23 == (-1891055873)) goto L29;
        if (r23 != (-1783843283)) goto L24;
        int r24 = o0o0o0oOoO0oOo0OoO + 160;
    L26:
        o0o0o0oOoO0oOo0OoO = r24 & (-2);
        String r25 = oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o();
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-257315956);
        if (r32 == (-1357567699)) goto L39;
        if (r32 != (-257315956)) goto L34;
        int r33 = o0o0o0oOoO0oOo0OoO + 44;
    L36:
        o0o0o0oOoO0oOo0OoO = r33 & (-2);
        r0.put(r14, r25);
        byte[] r15 = {-33, 37, -33, 16, -33, 18, -33, 15, -33, 15, -33, 19, -33, 11, -33, 25, -33, 13, -33, 25, -33, 7, -33, 0, -33, 6};
        int r26 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-508249446);
        if (r26 == (-1136253464)) goto L45;
        if (r26 != (-508249446)) goto L44;
        int r27 = o0o0o0oOoO0oOo0OoO + 44;
    L46:
        o0o0o0oOoO0oOo0OoO = r27 & (-2);
        String r16 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5787), r15);
        int r34 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3195;
        String r28 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[0]);
        switch((515796754 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -286443571: goto L57;
            case 515796754: goto L56;
            case 1183546673: goto L55;
            case 1945993154: goto L54;
            case 1958361322: goto L53;
            default: goto L51;
        };
    L51:
        int r35 = o0o0o0oOoO0oOo0OoO + 46;
    L52:
        o0o0o0oOoO0oOo0OoO = r35 & (-2);
        r0.put(r16, r28);
        return r0;
    L53:
        r35 = o0o0o0oOoO0oOo0OoO + 164;
        goto L52
    L54:
        r35 = ((o0o0o0oOoO0oOo0OoO + 30) & (-2)) + 32;
        goto L52
    L55:
        r35 = ((o0o0o0oOoO0oOo0OoO + 98) & (-2)) + 70;
        goto L52
    L56:
        r35 = o0o0o0oOoO0oOo0OoO;
        goto L52
    L57:
        r35 = o0o0o0oOoO0oOo0OoO + 166;
        goto L52
    L44:
        if (r26 != (-344017242)) goto L45;
        r27 = o0o0o0oOoO0oOo0OoO + 226;
    L45:
        r27 = o0o0o0oOoO0oOo0OoO + 232;
        goto L46
    L34:
        if (r32 == 1946872517) goto L37;
        r33 = o0o0o0oOoO0oOo0OoO + 146;
        goto L36
    L37:
        r33 = o0o0o0oOoO0oOo0OoO + 164;
        goto L36
    L39:
        r33 = ((o0o0o0oOoO0oOo0OoO + 234) & (-2)) + 14;
        goto L36
    L24:
        if (r23 == 508623468) goto L27;
        r24 = o0o0o0oOoO0oOo0OoO + 148;
        goto L26
    L27:
        r24 = o0o0o0oOoO0oOo0OoO + 110;
        goto L26
    L29:
        r24 = ((o0o0o0oOoO0oOo0OoO + 152) & (-2)) + 180;
        goto L26
    L15:
        r3 = ((o0o0o0oOoO0oOo0OoO + 184) & (-2)) + 112;
        goto L14
    L16:
        r3 = o0o0o0oOoO0oOo0OoO + 64;
        goto L14
    L17:
        r3 = o0o0o0oOoO0oOo0OoO + 22;
        goto L14
    L18:
        r3 = o0o0o0oOoO0oOo0OoO + 252;
        goto L14
    L19:
        r3 = o0o0o0oOoO0oOo0OoO + 250;
        goto L14
    L6:
        r1 = ((o0o0o0oOoO0oOo0OoO + 152) & (-2)) + 106;
        goto L5
    L7:
        r1 = o0o0o0oOoO0oOo0OoO + 52;
        goto L5
    L8:
        r1 = o0o0o0oOoO0oOo0OoO + 194;
        goto L5
    L9:
        r1 = o0o0o0oOoO0oOo0OoO + 80;
        goto L5
    L10:
        r1 = o0o0o0oOoO0oOo0OoO + 126;
        goto L5
    }

    public String categoryContent(String r8, String r9, boolean r10, HashMap<String, String> r11) {
        switch((829808268 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1336400508: goto L10;
            case -1133827980: goto L9;
            case -265864955: goto L7;
            case 829808268: goto L6;
            default: goto L4;
        };
    L4:
        int r102 = o0o0o0oOoO0oOo0OoO + 80;
    L5:
        o0o0o0oOoO0oOo0OoO = r102 & (-2);
        HashMap r103 = new HashMap();
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19928);
        String r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{4, -78, 4, -87});
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7824);
        String r23 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{26, 14, -115, 79});
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27032;
        r103.put(r1, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r11, r23, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{-55, -28, 100, -95, -78, 9, 89, 87})));
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24953);
        String r12 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r24, new byte[]{-46, -119, 105, 6, 52, -33, 26, 60});
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26476;
        String r25 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{-90, 71, -90, 91, -90, 95, -90, 76});
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11680);
        String r43 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{-12, 52, -12, 57, -12, 54, -12, 63});
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-278);
        String[] r13 = {r12, r25, r43, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-42, -89, -42, -87, -42, -89, -42, -76, -42, -77})};
        int r26 = 0;
    L13:
        if (r26 >= 4) goto L29;
        String r52 = r13[r26];
        String r62 = r11.get(r52);
        if (r62 == null) goto L17;
        r103.put(r52, r62);
    L17:
        r26 = r26 + 1;
        int r53 = (o0o0o0oOoO0oOo0OoO + 1) % 2;
        if ((com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ r53) != 0) goto L13;
        switch((602316985 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1854321245: goto L28;
            case 243477268: goto L27;
            case 479148021: goto L26;
            case 602316985: goto L24;
            case 1342342515: goto L23;
            default: goto L21;
        };
    L21:
        int r44 = o0o0o0oOoO0oOo0OoO + 76;
    L22:
        o0o0o0oOoO0oOo0OoO = r44 & (-2);
        goto L13
    L23:
        r44 = ((o0o0o0oOoO0oOo0OoO + 190) & (-2)) + 42;
        goto L22
    L24:
        int r45 = o0o0o0oOoO0oOo0OoO;
    L25:
        r44 = r45 + 96;
        goto L22
    L26:
        r44 = o0o0o0oOoO0oOo0OoO + 106;
        goto L22
    L27:
        r44 = o0o0o0oOoO0oOo0OoO + 224;
        goto L22
    L28:
        r45 = (o0o0o0oOoO0oOo0OoO + 26) & (-2);
        goto L25
    L29:
        int r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5769);
        r103.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r14, new byte[]{-31, 77, -31, 80, -31, 93}), r8);
        int r112 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12278;
        r103.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r112, new byte[]{4, -107, 2, 25, -127, 85, 64, -7, 32, 61, 16, 83, -120, 114, -60, 100, 98, 116}), String.valueOf(System.currentTimeMillis() / 1000));
        int r113 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28407);
        r103.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r113, new byte[]{127, -120, 127, -104, 127, -99, 127, -98}), r9);
        int r114 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1075;
        String r82 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r114, new byte[]{123, -53, 123, -50, 123, -54, 123, -50, 123, -45});
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30702);
        r103.put(r82, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{74, -89, 74, -82}));
        StringBuilder r83 = new StringBuilder();
        r83.append(this.O0OoO0OoOoOo0oO0oO);
        JsonObject r84 = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-1, 42, 127, -12, 63, -82, -97, -124, -49, -35, -25, -103, 115, -116, -71, -114, -36, -48, 110, 9, 55, 80, 27, -5, -115, -32, -58, -117, -29, 26, 113, -54, -72, -88}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25768, r83), oOo0Oo0oO0Oo0O0Oo0(r103, true), r103).o0OoO0oO0oOoO0O0oO());
        int r104 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18244);
        JsonObject r85 = r84.getAsJsonObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r104, new byte[]{38, 53, 38, 48, 38, 37, 38, 48}));
        int r105 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7387);
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(r9, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(O0OoO0OoOoOo0oO0oO(r85.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r105, new byte[]{-50, 32, -25, 67, -13, -27, -7, -87})))), 9999, 90, 999999);
    L6:
        r102 = o0o0o0oOoO0oOo0OoO + 180;
        goto L5
    L7:
        int r106 = o0o0o0oOoO0oOo0OoO + 76;
    L8:
        r102 = (r106 & (-2)) + 86;
        goto L5
    L9:
        r106 = o0o0o0oOoO0oOo0OoO + 84;
        goto L8
    L10:
        r102 = ((o0o0o0oOoO0oOo0OoO + 26) & (-2)) + 98;
        goto L5
    }

    public String detailContent(List<String> r17) {
        HashMap r2 = new HashMap();
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15718);
        String r3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{16, -9, 16, -22, 16, -25});
        int r42 = 0;
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4401;
        r2.put(r3, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[0]));
        int r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27818);
        r2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-61, -41, -61, -53, -61, -52, -61, -59, -61, -44, -61, -46, -61, -60, -61, -55, -61, -37}), String.valueOf(System.currentTimeMillis() / 1000));
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27884;
        r2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{-83, -33, -83, -58, -83, -51, -83, -32, -83, -51}), r17.get(0));
        StringBuilder r32 = new StringBuilder();
        r32.append(this.O0OoO0OoOoOo0oO0oO);
        JsonObject r22 = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{80, 46, 80, 118, 80, 108, 80, 102, 80, 40, 80, 101, 80, 119, 80, 118, 80, 38, 80, 126, 80, 100, 80, 110, 80, 34, 80, 101, 80, 97, 80, 104, 80, 126}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12721, r32), oOo0Oo0oO0Oo0O0Oo0(r2, true), r2).o0OoO0oO0oOoO0O0oO());
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13822;
        JsonObject r23 = r22.getAsJsonObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r62, new byte[]{-54, 34, -54, 38, -54, 48, -54, 36}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r53 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        r53.OoO0oOoO0O0Oo0oO0o(r17.get(0));
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32116;
        if (r23.has(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-81, -100, -41, -104, -21, -111, -11, -101})) == false) goto L15;
        String r12 = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{-30, 75, -30, 68, -30, 72, -30, 64}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32067, r23);
        o0o0o0oOoO0oOo0OoO = 62;
        if ((25 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) goto L7;
    L16:
        r53.oO0o0o0O0O0oOoOo0o(r12);
        int r7 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10631);
        if (r23.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{-62, 63, -62, 38, -62, 45, -62, 10, -62, 37, -62, 40, -62, 58, -62, 58})) == false) goto L28;
        String r63 = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{78, 119, -89, 111, 83, -28, 41, -125, 20, -116, -118, 17, -59, 75, 98, -17}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32404, r23);
        o0o0o0oOoO0oOo0OoO = 44;
        if ((43 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) goto L21;
    L29:
        r53.oO0O0O0O0oOoO0O0Oo(r63);
        int r72 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6320;
        if (r23.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r72, new byte[]{97, 107, 97, 114, 97, 121, 97, 68, 97, 120, 97, 124, 97, 111})) == false) goto L40;
        String r64 = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{100, 92, 50, 122, 25, 110, -116, -36, 70, 39, 35, 64, 17, -30}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19623, r23);
        o0o0o0oOoO0oOo0OoO = 74;
        if ((49 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L41;
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1941770822;
        if (r8 == 757213867) goto L39;
        if (r8 == 1941770822) goto L38;
        int r82 = o0o0o0oOoO0oOo0OoO + 52;
    L37:
        o0o0o0oOoO0oOo0OoO = r82 & (-2);
        goto L41
    L38:
        r82 = o0o0o0oOoO0oOo0OoO + 36;
        goto L37
    L39:
        r82 = o0o0o0oOoO0oOo0OoO + 40;
    L41:
        r53.o0o0o0O0O0OoO0oOo0(r64);
        int r65 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16198);
        if (r23.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r65, new byte[]{72, -98, 72, -122, 72, -114, 72, -86, 72, -98, 72, -120, 72, -113})) == false) goto L44;
        String r66 = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{26, -37, 26, -62, 26, -55, 26, -20, 26, -33, 26, -56, 26, -52}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31171), r23);
    L45:
        r53.o0o0o0OoOo0o0oO0oO(r66);
        int r83 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4089);
        if (r23.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r83, new byte[]{24, 13, 24, 20, 24, 31, 24, 58, 24, 24, 24, 15, 24, 20, 24, 9})) == false) goto L59;
        String r13 = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-7, -96, -7, -72, -7, -80, -7, -108, -7, -79, -7, -89, -7, -65, -7, -93}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12389, r23);
        o0o0o0oOoO0oOo0OoO = 124;
        if ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 36) != 0) goto L60;
        int r67 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-377174429);
        if (r67 == (-1182681325)) goto L58;
        if (r67 != (-377174429)) goto L53;
        int r68 = o0o0o0oOoO0oOo0OoO + 112;
    L55:
        o0o0o0oOoO0oOo0OoO = r68 & (-2);
        goto L60
    L53:
        if (r67 == (-225269306)) goto L56;
        r68 = o0o0o0oOoO0oOo0OoO + 152;
        goto L55
    L56:
        r68 = o0o0o0oOoO0oOo0OoO + 214;
        goto L55
    L58:
        r68 = ((o0o0o0oOoO0oOo0OoO + 218) & (-2)) + 138;
    L60:
        r53.o0OoO0o0Oo0o0o0OoO(r13);
        int r14 = 20;
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14273);
        if (r23.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r73, new byte[]{80, 69, 80, 92, 80, 87, 80, 112, 80, 92, 80, 93, 80, 71, 80, 86, 80, 93, 80, 71})) == false) goto L63;
        String r69 = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{108, -3, 108, -28, 108, -17, 108, -56, 108, -28, 108, -27, 108, -1, 108, -18, 108, -27, 108, -1}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8534), r23);
    L64:
        r53.o0O0oO0O0oO0O0o0Oo(r69);
        oOoO0O0O0o0oOoOoO0 r610 = new oOoO0O0O0o0oOoOoO0(0);
        int r84 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16706);
        if (r23.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r84, new byte[]{62, 102, 62, 126, 62, 118, 62, 64, 62, 123, 62, 96, 62, 100, 62, 116, 62, 125, 62, 106})) == false) goto L83;
        int r85 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28043;
        if (r23.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r85, new byte[]{120, -11, 120, -19, 120, -27, 120, -45, 120, -24, 120, -13, 120, -9, 120, -25, 120, -18, 120, -7})).isJsonNull() == true) goto L83;
        int r86 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29555);
        JsonArray r24 = r23.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r86, new byte[]{81, -119, 40, -112, 20, 27, 10, 108, 5, 112, -126, -6, -63, 53, 96, -64, 48, 52, -104, 91}));
        ArrayList r74 = new ArrayList();
        Iterator r25 = r24.iterator();
    L70:
        if (r25.hasNext() == false) goto L72;
        r74.add(((JsonElement) r25.next()).getAsJsonObject());
        goto L70
    L72:
        Collections.sort(r74, new oO0o0O0O0o0o0oOo0o(9));
        int r26 = r74.size();
    L73:
        if (r42 >= r26) goto L83;
        Object r87 = r74.get(r42);
        r42 = r42 + 1;
        JsonObject r88 = (JsonObject) r87;
        byte[] r9 = new byte[r14];
        r9 = {x0574: FILL_ARRAY_DATA  (LINE:1397), data: [62, -28, 31, 36, 15, -48, -121, -96, 67, -118, -95, -111, 80, -71, 40, 18, 20, 90, -118, 122} // fill-array;
        String r92 = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(r9, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23031, r88);
        byte[] r10 = new byte[r14];
        r10 = {x0582: FILL_ARRAY_DATA  (LINE:1411), data: [71, 46, 71, 51, 71, 42, 71, 44, 71, 58, 71, 61, 71, 21, 71, 59, 71, 56, 71, 49} // fill-array;
        String r102 = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(r10, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4779, r88);
        ArrayList r11 = new ArrayList();
        int r132 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31734);
        JsonObject r89 = r88.getAsJsonObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r132, new byte[]{118, -24, 118, -15, 118, -6, 118, -50, 118, -14, 118, -1, 118, -25, 118, -46, 118, -9, 118, -19, 118, -22}));
        int r133 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10479);
        if (r89.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r133, new byte[]{19, 86, 19, 81, 19, 79, 19, 80})) == false) goto L82;
        int r134 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8742);
        if (r89.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r134, new byte[]{-107, -57, -107, -63, -107, -36, -107, -62})).isJsonNull() == true) goto L82;
        int r135 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5312);
        Iterator r810 = r89.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r135, new byte[]{47, 11, -105, -51, 75, -77, -91, -100})).iterator();
    L80:
        if (r810.hasNext() == false) goto L82;
        JsonObject r122 = ((JsonElement) r810.next()).getAsJsonObject();
        o0o0oO0o0O0O0OoOo0 r136 = new o0o0oO0o0O0O0OoOo0();
        r136.o0OoO0oO0oOoO0O0oO = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-66, -74, -66, -72, -66, -73, -66, -66}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4394), r122);
        StringBuilder r142 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r92);
        int r15 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15531;
        r142.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r15, new byte[]{-48, 28, 104, 110}));
        int r16 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19435;
        r142.append(r122.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r16, new byte[]{-98, -38, -98, -36, -98, -63})).getAsString());
        r136.oOo0Oo0oO0Oo0O0Oo0 = oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r142.toString().getBytes(StandardCharsets.UTF_8));
        r11.add(r136);
    L82:
        r610.o0OoO0oO0oOoO0O0oO(r102, r11);
        r14 = 20;
    L83:
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o r18 = r610.oOo0Oo0oO0Oo0O0Oo0();
        r53.oO0OoOoO0o0Oo0Oo0o(r18.oOo0Oo0oO0Oo0O0Oo0);
        r53.O0oOoO0O0Oo0OoOo0o(r18.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r53);
    L63:
        int r75 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32062;
        r69 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r75, new byte[0]);
        goto L64
    L59:
        int r19 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24940;
        r13 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r19, new byte[0]);
        goto L60
    L44:
        int r811 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25094);
        r66 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r811, new byte[0]);
        goto L45
    L40:
        int r812 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28160;
        r64 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r812, new byte[0]);
        goto L41
    L21:
        switch(((-1175844117) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1663966950: goto L27;
            case -1433628006: goto L26;
            case -1175844117: goto L25;
            case 1428817490: goto L24;
            default: goto L22;
        };
    L22:
        int r76 = o0o0o0oOoO0oOo0OoO + 202;
    L23:
        o0o0o0oOoO0oOo0OoO = r76 & (-2);
        goto L29
    L24:
        r76 = ((o0o0o0oOoO0oOo0OoO + 254) & (-2)) + 60;
        goto L23
    L25:
        r76 = o0o0o0oOoO0oOo0OoO + 130;
        goto L23
    L26:
        r76 = o0o0o0oOoO0oOo0OoO + 42;
        goto L23
    L27:
        r76 = o0o0o0oOoO0oOo0OoO + 154;
        goto L23
    L28:
        int r611 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21398);
        r63 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r611, new byte[0]);
        goto L29
    L7:
        switch(((-978523377) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1733132645: goto L14;
            case -978523377: goto L13;
            case -911550648: goto L12;
            case -743995188: goto L11;
            case 927865057: goto L10;
            default: goto L8;
        };
    L8:
        int r612 = o0o0o0oOoO0oOo0OoO + 114;
    L9:
        o0o0o0oOoO0oOo0OoO = r612 & (-2);
        goto L16
    L10:
        r612 = ((o0o0o0oOoO0oOo0OoO + 252) & (-2)) + 158;
        goto L9
    L11:
        r612 = ((o0o0o0oOoO0oOo0OoO + 238) & (-2)) + 118;
        goto L9
    L12:
        r612 = o0o0o0oOoO0oOo0OoO + 82;
        goto L9
    L13:
        r612 = o0o0o0oOoO0oOo0OoO + 252;
        goto L9
    L14:
        r612 = o0o0o0oOoO0oOo0OoO + 234;
        goto L9
    L15:
        int r110 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21415);
        r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r110, new byte[0]);
        goto L16
    }

    public String homeContent(boolean r19) {
        HashMap r1 = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1340400548);
        if (r2 != (-1340400548)) goto L5;
        int r22 = o0o0o0oOoO0oOo0OoO + 70;
    L9:
        o0o0o0oOoO0oOo0OoO = r22 & (-2);
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11275;
        String r24 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, new byte[]{35, -69, 35, -90, 35, -94, 35, -86, 35, -68, 35, -69, 35, -82, 35, -94, 35, -65});
        long r3 = System.currentTimeMillis() / 1000;
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2132768925);
        if (r5 != (-2132768925)) goto L16;
        int r52 = o0o0o0oOoO0oOo0OoO + 238;
    L20:
        o0o0o0oOoO0oOo0OoO = r52 & (-2);
        r1.put(r24, String.valueOf(r3));
        StringBuilder r25 = new StringBuilder();
        r25.append(this.O0OoO0OoOoOo0oO0oO);
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8333;
        String r33 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{35, 127, 35, 38, 35, 63, 35, 52, 35, 125, 35, 49, 35, 32, 35, 32, 35, 127, 35, 36, 35, 41, 35, 32, 35, 53, 35, 127, 35, 60, 35, 57, 35, 35, 35, 36});
        switch((1682298862 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case 533829075: goto L33;
            case 1069167582: goto L31;
            case 1462970909: goto L30;
            case 1682298862: goto L29;
            case 1874564125: goto L28;
            default: goto L26;
        };
    L26:
        int r4 = o0o0o0oOoO0oOo0OoO + 166;
    L27:
        o0o0o0oOoO0oOo0OoO = r4 & (-2);
        r25.append(r33);
        String r26 = r25.toString();
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1535297782;
        if (r34 != (-1489095507)) goto L37;
        int r35 = (o0o0o0oOoO0oOo0OoO + 96) & (-2);
    L40:
        int r36 = r35 + 244;
    L41:
        o0o0o0oOoO0oOo0OoO = r36 & (-2);
        LinkedHashMap r42 = oOo0Oo0oO0Oo0O0Oo0(r1, false);
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-614748388);
        if (r53 != (-614748388)) goto L48;
        int r54 = o0o0o0oOoO0oOo0OoO + 232;
    L50:
        o0o0o0oOoO0oOo0OoO = r54 & (-2);
        JsonObject r12 = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r26, r1, r42));
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1469);
        JsonArray r13 = r12.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r43, new byte[]{36, -118, -110, 22, -55, 79, -28, -4}));
        ArrayList r27 = new ArrayList();
        LinkedHashMap r44 = new LinkedHashMap();
        ArrayList r55 = new ArrayList();
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31768);
        String r8 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r9, new byte[]{-54, -116, -31, 55, -47, -127});
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22450);
        r55.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r8, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r10, new byte[]{-46, -10, -46, -21, -46, -17, -46, -25})));
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16987);
        String r83 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r82, new byte[]{123, -32, 111, -95, 98, -109});
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25689;
        r55.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r83, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r92, new byte[]{-43, 42, -43, 42, -43, 52, -43, 50, -43, 25, -43, 35, -43, 37, -43, 60})));
        int r84 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14417);
        String r7 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r84, new byte[]{15, 88, 32, -42, 60, 21});
        int r93 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22018;
        r55.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r7, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r93, new byte[]{75, 65, 75, 81, 75, 93, 75, 64, 75, 87})));
        int r85 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8853;
        String r72 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r85, new byte[]{-31, 63, -16, -41});
        int r94 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18691;
        O0o0oOoOo0oOoO0o0O r6 = new O0o0oOoOo0oOoO0o0O(r72, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r94, new byte[]{86, 111, 86, 116}), r55);
        Iterator r14 = r13.iterator();
    L55:
        if (r14.hasNext() == false) goto L107;
        JsonObject r56 = ((JsonElement) r14.next()).getAsJsonObject();
        String r73 = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{-127, -40, -64, -81, -32, 27, -16, 80, -8, 83, -4, 105}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9077, r56);
        r27.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r73, O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{82, -23, 82, -28, 82, -19, 82, -8, 82, -45, 82, -4, 82, -16, 82, -8}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29155), r56), null));
        ArrayList r86 = new ArrayList();
        r86.add(r6);
        int r102 = 30;
        int r95 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-618);
        if (r56.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r95, new byte[]{45, -54, 45, -58, 45, -52, 45, -40, 45, -27, 45, -34, 45, -64, 45, -51, 45, -45, 45, -39, 45, -48, 45, -22, 45, -35, 45, -47, 45, -38})) == false) goto L105;
        int r11 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8326);
        if (r56.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r11, new byte[]{-51, 44, -51, 33, -51, 40, -51, 61, -51, 7, -51, 61, -51, 32, -51, 44, -51, 61, -51, 54, -51, 60, -51, 7, -51, 55, -51, 58, -51, 50})).isJsonNull() == true) goto L105;
        int r112 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20850);
        JsonObject r57 = r56.getAsJsonObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r112, new byte[]{78, 116, 78, 120, 78, 114, 78, 102, 78, 91, 78, 96, 78, 126, 78, 115, 78, 109, 78, 103, 78, 110, 78, 84, 78, 99, 78, 111, 78, 100}));
        Iterator r96 = r57.keySet().iterator();
    L62:
        if (r96.hasNext() == false) goto L105;
        String r113 = (String) r96.next();
        String r122 = r57.get(r113).getAsString();
        if (r122 == null) goto L62;
        if (r122.isEmpty() == true) goto L67;
        ArrayList r132 = new ArrayList();
        int r103 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15619);
        String[] r37 = r122.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r103, new byte[]{-34, -56}));
        int r104 = r37.length;
        int r123 = 0;
    L78:
        if (r123 >= r104) goto L92;
        r132.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r37[r123]));
        r123 = r123 + 1;
        int r142 = o0o0o0oOoO0oOo0OoO;
        Iterator r16 = r14;
        if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r142, 60, 7, 1, r142) != 0) goto L91;
        int r15 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 311791755;
        if (r15 == 210401742) goto L90;
        if (r15 != 311791755) goto L85;
        int r0 = o0o0o0oOoO0oOo0OoO + 108;
    L87:
        o0o0o0oOoO0oOo0OoO = r0 & (-2);
        goto L91
    L85:
        if (r15 == 928940263) goto L88;
        r0 = o0o0o0oOoO0oOo0OoO + 246;
        goto L87
    L88:
        r0 = ((o0o0o0oOoO0oOo0OoO + 60) & (-2)) + 208;
        goto L87
    L90:
        r0 = o0o0o0oOoO0oOo0OoO + 22;
    L91:
        r14 = r16;
        goto L78
    L92:
        Iterator r162 = r14;
        O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(r113, r113, r132, r86);
        if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) goto L95;
    L98:
        r14 = r162;
        r102 = 30;
        goto L62
    L95:
        switch((1891374719 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1868837686: goto L103;
            case -207255432: goto L102;
            case 562525245: goto L101;
            case 1826453867: goto L100;
            case 1891374719: goto L99;
            default: goto L96;
        };
    L96:
        int r02 = o0o0o0oOoO0oOo0OoO + 138;
    L97:
        o0o0o0oOoO0oOo0OoO = r02 & (-2);
        goto L98
    L99:
        r02 = o0o0o0oOoO0oOo0OoO + 252;
        goto L97
    L100:
        r02 = o0o0o0oOoO0oOo0OoO + 206;
        goto L97
    L101:
        r02 = o0o0o0oOoO0oOo0OoO + 148;
        goto L97
    L102:
        r02 = ((o0o0o0oOoO0oOo0OoO + 148) & (-2)) + 38;
        goto L97
    L103:
        r02 = o0o0o0oOoO0oOo0OoO + 240;
        goto L97
    L67:
        int r114 = o0o0o0oOoO0oOo0OoO;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r114, 86, 7, 1, r114) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L62;
        switch((2049290382 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1621699938: goto L76;
            case -366735443: goto L75;
            case 149499755: goto L74;
            case 2049290382: goto L73;
            default: goto L71;
        };
    L71:
        int r115 = o0o0o0oOoO0oOo0OoO + 180;
    L72:
        o0o0o0oOoO0oOo0OoO = r115 & (-2);
        goto L62
    L73:
        r115 = o0o0o0oOoO0oOo0OoO + r102;
        goto L72
    L74:
        r115 = o0o0o0oOoO0oOo0OoO + 66;
        goto L72
    L75:
        r115 = ((o0o0o0oOoO0oOo0OoO + 14) & (-2)) + 24;
        goto L72
    L76:
        r115 = ((o0o0o0oOoO0oOo0OoO + 20) & (-2)) + 102;
    L105:
        Collections.sort(r86, new oO0o0O0O0o0o0oOo0o(10));
        r44.put(r73, r86);
        r14 = r14;
        goto L55
    L107:
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r27, r44);
    L48:
        if (r53 == 1623563048) goto L51;
        r54 = o0o0o0oOoO0oOo0OoO + 130;
        goto L50
    L51:
        r54 = ((o0o0o0oOoO0oOo0OoO + 110) & (-2)) + 32;
        goto L50
    L37:
        if (r34 == 1417483665) goto L43;
        if (r34 == 1535297782) goto L42;
        r35 = o0o0o0oOoO0oOo0OoO;
        goto L40
    L42:
        r36 = o0o0o0oOoO0oOo0OoO + 206;
        goto L41
    L43:
        r36 = ((o0o0o0oOoO0oOo0OoO + 124) & (-2)) + 130;
        goto L41
    L28:
        r4 = o0o0o0oOoO0oOo0OoO + 88;
        goto L27
    L29:
        r4 = o0o0o0oOoO0oOo0OoO + 208;
        goto L27
    L30:
        r4 = ((o0o0o0oOoO0oOo0OoO + 76) & (-2)) + 26;
        goto L27
    L31:
        int r45 = (o0o0o0oOoO0oOo0OoO + 78) & (-2);
    L32:
        r4 = r45 + 90;
        goto L27
    L33:
        r45 = o0o0o0oOoO0oOo0OoO;
        goto L32
    L16:
        if (r5 != (-1836681102)) goto L18;
        r52 = o0o0o0oOoO0oOo0OoO + 156;
        goto L20
    L18:
        if (r5 == (-1392032330)) goto L21;
        r52 = o0o0o0oOoO0oOo0OoO + 180;
        goto L20
    L21:
        r52 = ((o0o0o0oOoO0oOo0OoO + 238) & (-2)) + 82;
        goto L20
    L5:
        if (r2 != (-349623465)) goto L7;
        r22 = ((o0o0o0oOoO0oOo0OoO + 230) & (-2)) + 64;
        goto L9
    L7:
        if (r2 == 1669844730) goto L10;
        r22 = o0o0o0oOoO0oOo0OoO + 182;
        goto L9
    L10:
        r22 = ((o0o0o0oOoO0oOo0OoO + 156) & (-2)) + 230;
        goto L9
    }

    public String homeVideoContent() {
        HashMap r0 = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13579;
        r0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{32, -58, 32, -38, 32, -35, 32, -44, 32, -59, 32, -61, 32, -43, 32, -40, 32, -54}), String.valueOf(System.currentTimeMillis() / 1000));
        StringBuilder r1 = new StringBuilder();
        r1.append(this.O0OoO0OoOoOo0oO0oO);
        JsonObject r02 = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{100, 123, 100, 34, 100, 59, 100, 48, 100, 121, 100, 53, 100, 36, 100, 36, 100, 123, 100, 38, 100, 53, 100, 58, 100, 63, 100, 123, 100, 60, 100, 59, 100, 32, 100, 28, 100, 61, 100, 32, 100, 39}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1476), r1), r0, oOo0Oo0oO0Oo0O0Oo0(r0, false)));
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23647);
        JsonObject r03 = r02.getAsJsonArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{7, 30, 7, 27, 7, 14, 7, 27})).get(0).getAsJsonObject();
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3363;
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(r03.getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{72, -100, 72, -124, 72, -116, 72, -85, 72, -117, 72, -114, 72, -126, 72, -98}))));
    }

    public void init(Context r12, String r13) {
        super.init(r12, r13);
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24725, new byte[]{16, 104, -62, 30, -98, -28, 16, 2, 75, 13, -72, 17, 49, 49, 80, -81, 84, 32, 127, -103});
        LinkedHashMap r0 = o0OoO0oO0oOoO0O0oO();
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14410, new byte[]{-77, 112, 89, -71, -84, -117, -42, 16, -21, 70, -11, -15, 122, -31, 61, 32, 30, -33, 15, 54, 7, -37}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9728), new byte[]{-9, -34}));
        HashMap r1 = new HashMap();
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21290, new byte[]{30, 113, 30, 96, 30, 96, 30, 89, 30, 84}), oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        StringBuilder r3 = new StringBuilder();
        r3.append(this.O0OoO0OoOoOo0oO0oO);
        r3.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11514, new byte[]{-37, 95, -37, 7, -37, 29, -37, 23, -37, 89, -37, 20, -37, 6, -37, 7, -37, 87, -37, 16, -37, 20, -37, 31, -37, 25, -37, 5, -37, 81, -37, 24, -37, 5, -37, 21, -37, 9, -37, 6, -37, 29, -37, 90, -37, 16, -37, 2, -37, 26, -37, 84, -37, 90, -37, 77, -37, 24, -37, 4, -37, 3, -37, 10, -37, 35, -37, 37, -37, 51, -37, 62, -37, 36, -37, 104}));
        r3.append(System.currentTimeMillis() / 1000);
        String r02 = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-50, 102, -50, 98, -50, 116, -50, 96}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12175), O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.oO0o0o0OoOo0oO0o0O(r3.toString(), r1, r0).o0OoO0oO0oOoO0O0oO()));
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21028), new byte[]{-64, 1, 42, 42, -22, -2, -86, 15, -106, 11, 86, -110, -58, 112, -85, 15, -87, -16, 1, 113});
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15396), new byte[]{-41, -1, -27, -104, -55, 105, -1, -118, 120, -128, -27, -100, -37, -65, -31, -96, -56, -32, -11, -72});
        int r122 = 0;
        byte[] r03 = Base64.decode(r02, 0);
        if (r03.length <= 29) goto L56;
        byte[] r4 = new byte[16];
        byte[] r6 = new byte[12];
        System.arraycopy(r03, 0, r4, 0, 16);
        System.arraycopy(r03, 16, r6, 0, 12);
        int r14 = r03[28] & 255;
        String[][] r5 = this.O0oOoOoO0O0O0O0o0O;
        String[] r7 = r5[0];
        if (r14 >= 0) goto L7;
    L8:
        String r15 = oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o();
        int r8 = 0;
        int r9 = 0;
    L10:
        if (r8 >= r15.length()) goto L12;
        r9 = r9 + r15.charAt(r8);
        r8 = r8 + 1;
        goto L10
    L12:
        r14 = r9 % r5[0].length;
    L13:
        if (r14 < 0) goto L55;
        if (r14 >= r7.length) goto L55;
        SecretKeySpec r16 = new SecretKeySpec(SecretKeyFactory.getInstance(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17038), new byte[]{-91, -117, -91, -104, -91, -110, -91, -100, -91, -103, -91, -20, -91, -118, -91, -75, -91, -89, -91, -70, -91, -103, -91, -67, -91, -74, -91, -75, -91, -122, -91, -100, -91, -118, -91, -8, -91, -4, -91, -2})).generateSecret(new PBEKeySpec(r7[r14].toCharArray(), r4, 10000, 256)).getEncoded(), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25289), new byte[]{15, -97, 15, -102, 15, -113}));
        int r42 = r03.length - 29;
        byte[] r52 = new byte[r42];
        System.arraycopy(r03, 29, r52, 0, r42);
        Cipher r04 = Cipher.getInstance(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14626), new byte[]{-100, -114, -100, -118, -100, -100, -100, -32, -100, -120, -100, -116, -100, -126, -100, -32, -100, -127, -100, -96, -100, -97, -100, -82, -100, -85, -100, -85, -100, -90, -100, -95, -100, -88}));
        r04.init(2, r16, new GCMParameterSpec(128, r6));
        char[] r05 = new JSONObject(new String(r04.doFinal(r52), StandardCharsets.UTF_8)).getString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 255, new byte[]{-25, 9})).toCharArray();
        StringBuilder r17 = new StringBuilder();
        int r2 = r05.length;
    L17:
        if (r122 >= r2) goto L19;
        r17.append((char) ((r05[r122] >> 1) + 30));
        r122 = r122 + 1;
        goto L17
    L19:
        this.O0o0oOoOo0oOoO0o0O = r17.reverse().toString();
        StringBuilder r123 = new StringBuilder();
        byte[] r06 = {4, -66, -126, 10, -63, 89, -32, -4, 112, 34, 56, 28};
        switch(((-1790103411) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -2100798488: goto L27;
            case -1790103411: goto L26;
            case -934240117: goto L25;
            case 414493946: goto L24;
            case 702888957: goto L23;
            default: goto L21;
        };
    L21:
        int r18 = o0o0o0oOoO0oOo0OoO + 142;
    L22:
        o0o0o0oOoO0oOo0OoO = r18 & (-2);
        r123.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16258), r06));
        r123.append(this.O0o0oOoOo0oOoO0o0O);
        int r07 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1737196462);
        if (r07 == (-1908466457)) goto L37;
        if (r07 != (-1737196462)) goto L32;
        int r08 = o0o0o0oOoO0oOo0OoO + 46;
    L34:
        o0o0o0oOoO0oOo0OoO = r08 & (-2);
        SpiderDebug.log(r123.toString());
        if (r13 == null) goto L60;
        int r124 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 783473758;
        if (r124 == (-1255710849)) goto L49;
        if (r124 != 783473758) goto L44;
        int r125 = o0o0o0oOoO0oOo0OoO + 108;
    L46:
        o0o0o0oOoO0oOo0OoO = r125 & (-2);
        if (r13.isEmpty() == true) goto L61;
        this.O0OoO0OoOoOo0oO0oO = r13;
        return;
    L61:
        return;
    L44:
        if (r124 == 1299891471) goto L47;
        r125 = o0o0o0oOoO0oOo0OoO + 24;
        goto L46
    L47:
        r125 = o0o0o0oOoO0oOo0OoO + 144;
        goto L46
    L49:
        r125 = o0o0o0oOoO0oOo0OoO + 238;
        goto L46
    L60:
        return;
    L32:
        if (r07 == 514027070) goto L35;
        r08 = o0o0o0oOoO0oOo0OoO + 30;
        goto L34
    L35:
        r08 = o0o0o0oOoO0oOo0OoO + 130;
        goto L34
    L37:
        r08 = o0o0o0oOoO0oOo0OoO + 182;
        goto L34
    L23:
        r18 = o0o0o0oOoO0oOo0OoO + 146;
        goto L22
    L24:
        r18 = o0o0o0oOoO0oOo0OoO + 56;
        goto L22
    L25:
        r18 = o0o0o0oOoO0oOo0OoO + 104;
        goto L22
    L26:
        r18 = o0o0o0oOoO0oOo0OoO + 234;
        goto L22
    L27:
        r18 = o0o0o0oOoO0oOo0OoO + 216;
    L55:
        throw new IllegalArgumentException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24148), new byte[]{5, 119, 5, 88, 5, 71, 5, 31, 5, 81, 5, 87, 5, 94, 5, 94, 5, 76, 5, 21, 5, 89, 5, 66, 5, 68, 5, 17, 5, 93, 5, 85, 5, 12, 5, 95, 5, 79, 5, 65, 5, 79, 5, 76, 5, 16, 5, 11}) + r14 + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15311), new byte[]{73, -55, -92, -110, 82, 21, 41, 79, 20, -66, 10, 57, -123, 66, -62, -31, -31, 58, 112, -51, 56, 61, 28, 71, -114, 52}) + 0);
    L7:
        if (r14 < r7.length) goto L13;
    L56:
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-200), new byte[]{93, 38, -82, -54, -41, 44, 107, -58, 53, -70, 26, -117, 13, 17, -122, -102, 67, 41, -95, -63, -48, -72, 104, 75, -76, 70, -38, 114, -19, 98, -10, -12, -5, 55}));
    }

    public final LinkedHashMap oOo0Oo0oO0Oo0O0Oo0(HashMap r11, boolean r12) {
        LinkedHashMap r0 = o0OoO0oO0oOoO0O0oO();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3448;
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-2, -23, -2, -99, -2, -5, -2, -13, -2, -26, -2, -4, -2, -102, -2, -14, -2, -40, -2, -52, -2, -38});
        ArrayList r22 = new ArrayList(r11.keySet());
        Collections.sort(r22);
        ArrayList r3 = new ArrayList();
        int r4 = r22.size();
        int r5 = 0;
    L4:
        if (r5 >= r4) goto L8;
        Object r7 = r22.get(r5);
        r5 = r5 + 1;
        String r72 = (String) r7;
        String r8 = (String) r11.get(r72);
        if (r8 == null) goto L4;
        StringBuilder r73 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r72);
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17811;
        r73.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r9, new byte[]{84, -124}));
        r73.append(r8);
        r3.add(r73.toString());
        goto L4
    L8:
        StringBuilder r112 = new StringBuilder();
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4152;
        String r24 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[]{85, 31});
        StringBuilder r42 = new StringBuilder();
        Iterator r32 = r3.iterator();
        if (r32.hasNext() == false) goto L13;
    L10:
        r42.append((CharSequence) r32.next());
        if (r32.hasNext() == false) goto L13;
        r42.append(r24);
    L13:
        r112.append(r42.toString());
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21376);
        r112.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[]{74, 99, 74, 49, 74, 42, 74, 46, 74, 32, 74, 43, 74, 120}));
        r112.append(this.O0o0oOoOo0oOoO0o0O);
        r0.put(r1, com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0oO0oOo0Oo0o0oO(r112.toString()));
        if (r12 == false) goto L16;
        int r122 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23682);
        String r113 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r122, new byte[]{-71, -25, -71, -53, -71, -54, -71, -48, -71, -63, -71, -54, -71, -48, -71, -119, -71, -16, -71, -35, -71, -44, -71, -63});
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30437);
        r0.put(r113, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r13, new byte[]{67, -69, 67, -85, 67, -88, 67, -75, 67, -73, 67, -68, 67, -67, 67, -87, 67, -69, 67, -68, 67, -66, 67, -2, 67, -82, 67, -6, 67, -93, 67, -94, 67, -67, 67, -26, 67, -82, 67, -90, 67, -68, 67, -94, 67, -31, 67, -72, 67, -80, 67, -81, 67, -91, 67, -81, 67, -91, 67, -88, 67, -96, 67, -96, 67, -98}));
    L16:
        return r0;
    }

    public String playerContent(String r8, String r9, List<String> r10) {
        String r82 = oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(r9);
        int r102 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24877;
        String[] r83 = r82.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r102, new byte[]{34, 51, 34, 51}));
        String r103 = r83[0];
        String r84 = r83[1];
        HashMap r1 = new HashMap();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28390;
        r1.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{52, 91, 26, 123, -115, 127, -58, -9, 99, 33, 49, -60, 24, -109, 12, 7, 6, 80, 3, 127}), r103);
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21434);
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{-58, -10, -58, -21, -58, -17, -58, -25, -58, -15, -58, -10, -58, -29, -58, -17, -58, -14}), String.valueOf(System.currentTimeMillis() / 1000));
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21563;
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{59, 122, 59, 125, 59, 99, 59, 74, 59, 97, 59, 108, 59, 96, 59, 107, 59, 106}), r84);
        StringBuilder r104 = new StringBuilder();     // Catch: Exception -> L5
        r104.append(this.O0OoO0OoOoOo0oO0oO);     // Catch: Exception -> L5
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31695;     // Catch: Exception -> L5
        r104.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-26, -60, -26, -100, -26, -122, -26, -116, -26, -62, -26, -113, -26, -99, -26, -100, -26, -52, -26, -108, -26, -114, -26, -124, -26, -56, -26, -106, -26, -119, -26, -123, -26, -126, -26, -81, -26, -117, -26, -108}));     // Catch: Exception -> L5
        JsonObject r105 = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(r104.toString(), oOo0Oo0oO0Oo0O0Oo0(r1, true), r1).o0OoO0oO0oOoO0O0oO());     // Catch: Exception -> L5
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9034;     // Catch: Exception -> L5
        JsonObject r106 = r105.getAsJsonObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{-76, -69, -76, -65, -76, -87, -76, -67}));     // Catch: Exception -> L5
        int r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5211);     // Catch: Exception -> L5
        r84 = r106.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r13, new byte[]{93, -44, 93, -46, 93, -49})).getAsString();     // Catch: Exception -> L5
    L7:
        O0oOoOoO0O0O0O0o0O r107 = new O0oOoOoO0O0O0O0o0O();
        r107.o0OoOoOo0O0OoOoOo0(0);
        r107.o0o0o0O0O0OoO0oOo0(r84);
        return r107.toString();
    L5:
        e = move-exception;
        StringBuilder r0 = new StringBuilder();
        int r23 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6694);
        r0.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r23, new byte[]{36, 33, -54, 83, -12, -15, 32, -28, -83, -4, -83, -25}));
        r0.append(e.getMessage());
        SpiderDebug.log(r0.toString());
        goto L7
    }

    public String searchContent(String r6, boolean r7, String r8) {
        HashMap r72 = new HashMap();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9393;
        r72.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{69, 64, 69, 79, 69, 80}), r6);
        int r62 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27748;
        String r63 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[]{-67, 76, -67, 73, -67, 77, -67, 73, -67, 84});
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12933;
        r72.put(r63, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{121, 119, 60, -110}));
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12256;
        r72.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r64, new byte[]{-20, 28, -20, 12, -20, 9, -20, 10}), r8);
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18879;
        r72.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r82, new byte[]{52, -117, 52, -105, 52, -112, 52, -103, 52, -120, 52, -114, 52, -104, 52, -107, 52, -121}), String.valueOf(System.currentTimeMillis() / 1000));
        StringBuilder r65 = new StringBuilder();
        r65.append(this.O0OoO0OoOoOo0oO0oO);
        JsonObject r66 = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-3, -43, 126, -117, 63, 17, -97, -37, 79, -14, -89, -114, 83, -121, -87, -117, -44, -46, 106, 8, -75, 80, 90, -5, -83, 96, -42, -44, -21, 54, -11, -50, -6, -121, -3, 15, 126, -44, -65, 40, -33, -50, 111, -66}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 921, r65), oOo0Oo0oO0Oo0O0Oo0(r72, true), r72).o0OoO0oO0oOoO0O0oO());
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6038);
        JsonObject r67 = r66.getAsJsonObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r73, new byte[]{-38, 66, -38, 71, -38, 82, -38, 71}));
        int r74 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14860;
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(r67.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r74, new byte[]{-12, 109, 122, 101, -67, 118, 94, -32}))));
    }

    public String searchContent(String r3, boolean r4) {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32667);
        return searchContent(r3, r4, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-84, -56}));
    }
}
