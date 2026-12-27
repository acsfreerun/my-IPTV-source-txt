package com.github.catvod.spider;

import android.content.Context;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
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
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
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

    public static ArrayList O0OoO0OoOoOo0oO0oO(JsonArray jsonArray) {
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1761564157);
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != -1761564157 ? iO0o0oOoOo0oOoO0o0O != 1430061705 ? iO0o0oOoOo0oOoO0o0O != 1914900316 ? o0o0o0oOoO0oOo0OoO + 2 : o0o0o0oOoO0oOo0OoO + 236 : o0o0o0oOoO0oOo0OoO + 76 : o0o0o0oOoO0oOo0OoO + 24) & (-2);
        ArrayList arrayList = new ArrayList();
        Iterator it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = ((JsonElement) it.next()).getAsJsonObject();
            if (!oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(asJsonObject, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2225, new byte[]{115, 74, 115, 83, 115, 88, 115, 126, 115, 93, 115, 82, 115, 82, 115, 89, 115, 78, 115, 110, 115, 89, 115, 81, 115, 93, 115, 78, 115, 87})))) {
                com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
                oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(asJsonObject, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23427), new byte[]{53, -58, 26, -77})));
                oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(asJsonObject, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30305, new byte[]{-83, 127, -83, 112, -83, 124, -83, 116})));
                oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(asJsonObject, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1339, new byte[]{112, -108, 112, -116, 112, -124, 112, -79, 112, -113, 112, -124})));
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(asJsonObject, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21348), new byte[]{104, 96, 104, 120, 104, 112, 104, 71, 104, 119, 104, 126, 104, 113, 104, 99, 104, 117, 104, 108})));
                arrayList.add(oo0o0o0o0oooo0o0oo);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.LinkedHashMap o0OoO0oO0oOoO0O0oO() {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.YIys.o0OoO0oO0oOoO0O0oO():java.util.LinkedHashMap");
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
        int i;
        int i2;
        int i3;
        int i4;
        switch (829808268 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1336400508:
                i = ((o0o0o0oOoO0oOo0OoO + 26) & (-2)) + 98;
                break;
            case -1133827980:
                i2 = o0o0o0oOoO0oOo0OoO + 84;
                i = (i2 & (-2)) + 86;
                break;
            case -265864955:
                i2 = o0o0o0oOoO0oOo0OoO + 76;
                i = (i2 & (-2)) + 86;
                break;
            case 829808268:
                i = o0o0o0oOoO0oOo0OoO + 180;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 80;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19928), new byte[]{4, -78, 4, -87}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7824), new byte[]{26, 14, -115, 79}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27032, new byte[]{-55, -28, 100, -95, -78, 9, 89, 87})));
        String[] strArr = {com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24953), new byte[]{-46, -119, 105, 6, 52, -33, 26, 60}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26476, new byte[]{-90, 71, -90, 91, -90, 95, -90, 76}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11680), new byte[]{-12, 52, -12, 57, -12, 54, -12, 63}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-278), new byte[]{-42, -89, -42, -87, -42, -89, -42, -76, -42, -77})};
        int i5 = 0;
        while (i5 < 4) {
            String str3 = strArr[i5];
            String str4 = map.get(str3);
            if (str4 != null) {
                map2.put(str3, str4);
            }
            i5++;
            if ((com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ ((o0o0o0oOoO0oOo0OoO + 1) % 2)) == 0) {
                switch (602316985 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                    case -1854321245:
                        i3 = (o0o0o0oOoO0oOo0OoO + 26) & (-2);
                        i4 = i3 + 96;
                        break;
                    case 243477268:
                        i4 = o0o0o0oOoO0oOo0OoO + 224;
                        break;
                    case 479148021:
                        i4 = o0o0o0oOoO0oOo0OoO + 106;
                        break;
                    case 602316985:
                        i3 = o0o0o0oOoO0oOo0OoO;
                        i4 = i3 + 96;
                        break;
                    case 1342342515:
                        i4 = ((o0o0o0oOoO0oOo0OoO + 190) & (-2)) + 42;
                        break;
                    default:
                        i4 = o0o0o0oOoO0oOo0OoO + 76;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i4 & (-2);
            }
        }
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5769), new byte[]{-31, 77, -31, 80, -31, 93}), str);
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12278, new byte[]{4, -107, 2, 25, -127, 85, 64, -7, 32, 61, 16, 83, -120, 114, -60, 100, 98, 116}), String.valueOf(System.currentTimeMillis() / 1000));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28407), new byte[]{127, -120, 127, -104, 127, -99, 127, -98}), str2);
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1075, new byte[]{123, -53, 123, -50, 123, -54, 123, -50, 123, -45}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30702), new byte[]{74, -89, 74, -82}));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(str2, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-1, 42, 127, -12, 63, -82, -97, -124, -49, -35, -25, -103, 115, -116, -71, -114, -36, -48, 110, 9, 55, 80, 27, -5, -115, -32, -58, -117, -29, 26, 113, -54, -72, -88}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25768, sb), oOo0Oo0oO0Oo0O0Oo0(map2, true), map2).o0OoO0oO0oOoO0O0oO()).getAsJsonObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18244), new byte[]{38, 53, 38, 48, 38, 37, 38, 48})).getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7387), new byte[]{-50, 32, -25, 67, -13, -27, -7, -87})))), 9999, 90, 999999);
    }

    public String detailContent(List<String> list) {
        String strO0o0oO0o0O0O0OoOo0;
        String strOO0o0o0O0O0oOoOo0o;
        String strOO0o0o0O0O0oOoOo0o2;
        String strOO0o0O0O0o0o0oOo0o;
        int i;
        int i2;
        HashMap map = new HashMap();
        int i3 = 0;
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15718), new byte[]{16, -9, 16, -22, 16, -25}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4401, new byte[0]));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27818), new byte[]{-61, -41, -61, -53, -61, -52, -61, -59, -61, -44, -61, -46, -61, -60, -61, -55, -61, -37}), String.valueOf(System.currentTimeMillis() / 1000));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27884, new byte[]{-83, -33, -83, -58, -83, -51, -83, -32, -83, -51}), list.get(0));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JsonObject asJsonObject = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{80, 46, 80, 118, 80, 108, 80, 102, 80, 40, 80, 101, 80, 119, 80, 118, 80, 38, 80, 126, 80, 100, 80, 110, 80, 34, 80, 101, 80, 97, 80, 104, 80, 126}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12721, sb), oOo0Oo0oO0Oo0O0Oo0(map, true), map).o0OoO0oO0oOoO0O0oO()).getAsJsonObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13822, new byte[]{-54, 34, -54, 38, -54, 48, -54, 36}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(list.get(0));
        if (asJsonObject.has(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32116, new byte[]{-81, -100, -41, -104, -21, -111, -11, -101}))) {
            strO0o0oO0o0O0O0OoOo0 = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{-30, 75, -30, 68, -30, 72, -30, 64}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32067, asJsonObject);
            o0o0o0oOoO0oOo0OoO = 62;
            if ((25 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                switch ((-978523377) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                    case -1733132645:
                        i2 = o0o0o0oOoO0oOo0OoO + 234;
                        break;
                    case -978523377:
                        i2 = o0o0o0oOoO0oOo0OoO + 252;
                        break;
                    case -911550648:
                        i2 = o0o0o0oOoO0oOo0OoO + 82;
                        break;
                    case -743995188:
                        i2 = ((o0o0o0oOoO0oOo0OoO + 238) & (-2)) + 118;
                        break;
                    case 927865057:
                        i2 = ((o0o0o0oOoO0oOo0OoO + 252) & (-2)) + 158;
                        break;
                    default:
                        i2 = o0o0o0oOoO0oOo0OoO + 114;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i2 & (-2);
            }
        } else {
            strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21415), new byte[0]);
        }
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(strO0o0oO0o0O0O0OoOo0);
        if (asJsonObject.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10631), new byte[]{-62, 63, -62, 38, -62, 45, -62, 10, -62, 37, -62, 40, -62, 58, -62, 58}))) {
            strOO0o0o0O0O0oOoOo0o = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{78, 119, -89, 111, 83, -28, 41, -125, 20, -116, -118, 17, -59, 75, 98, -17}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32404, asJsonObject);
            o0o0o0oOoO0oOo0OoO = 44;
            if ((43 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                switch ((-1175844117) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                    case -1663966950:
                        i = o0o0o0oOoO0oOo0OoO + 154;
                        break;
                    case -1433628006:
                        i = o0o0o0oOoO0oOo0OoO + 42;
                        break;
                    case -1175844117:
                        i = o0o0o0oOoO0oOo0OoO + 130;
                        break;
                    case 1428817490:
                        i = ((o0o0o0oOoO0oOo0OoO + 254) & (-2)) + 60;
                        break;
                    default:
                        i = o0o0o0oOoO0oOo0OoO + 202;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i & (-2);
            }
        } else {
            strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21398), new byte[0]);
        }
        oo0o0o0o0oooo0o0oo.oO0O0O0O0oOoO0O0Oo(strOO0o0o0O0O0oOoOo0o);
        if (asJsonObject.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6320, new byte[]{97, 107, 97, 114, 97, 121, 97, 68, 97, 120, 97, 124, 97, 111}))) {
            strOO0o0o0O0O0oOoOo0o2 = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{100, 92, 50, 122, 25, 110, -116, -36, 70, 39, 35, 64, 17, -30}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19623, asJsonObject);
            o0o0o0oOoO0oOo0OoO = 74;
            if ((49 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1941770822;
                o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != 757213867 ? iO0o0oOoOo0oOoO0o0O != 1941770822 ? o0o0o0oOoO0oOo0OoO + 52 : o0o0o0oOoO0oOo0OoO + 36 : o0o0o0oOoO0oOo0OoO + 40) & (-2);
            }
        } else {
            strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28160, new byte[0]);
        }
        oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(strOO0o0o0O0O0oOoOo0o2);
        oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(asJsonObject.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16198), new byte[]{72, -98, 72, -122, 72, -114, 72, -86, 72, -98, 72, -120, 72, -113})) ? O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{26, -37, 26, -62, 26, -55, 26, -20, 26, -33, 26, -56, 26, -52}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31171), asJsonObject) : com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25094), new byte[0]));
        if (asJsonObject.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4089), new byte[]{24, 13, 24, 20, 24, 31, 24, 58, 24, 24, 24, 15, 24, 20, 24, 9}))) {
            strOO0o0O0O0o0o0oOo0o = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-7, -96, -7, -72, -7, -80, -7, -108, -7, -79, -7, -89, -7, -65, -7, -93}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12389, asJsonObject);
            o0o0o0oOoO0oOo0OoO = 124;
            if ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 36) == 0) {
                int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-377174429);
                o0o0o0oOoO0oOo0OoO = (iOOoO0O0O0o0oOoOoO0 != -1182681325 ? iOOoO0O0O0o0oOoOoO0 != -377174429 ? iOOoO0O0O0o0oOoOoO0 != -225269306 ? o0o0o0oOoO0oOo0OoO + 152 : o0o0o0oOoO0oOo0OoO + 214 : o0o0o0oOoO0oOo0OoO + 112 : ((o0o0o0oOoO0oOo0OoO + 218) & (-2)) + 138) & (-2);
            }
        } else {
            strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24940, new byte[0]);
        }
        oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(strOO0o0O0O0o0o0oOo0o);
        int i4 = 20;
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(asJsonObject.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14273), new byte[]{80, 69, 80, 92, 80, 87, 80, 112, 80, 92, 80, 93, 80, 71, 80, 86, 80, 93, 80, 71})) ? O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{108, -3, 108, -28, 108, -17, 108, -56, 108, -28, 108, -27, 108, -1, 108, -18, 108, -27, 108, -1}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8534), asJsonObject) : com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32062, new byte[0]));
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new oOoO0O0O0o0oOoOoO0(0);
        if (asJsonObject.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16706), new byte[]{62, 102, 62, 126, 62, 118, 62, 64, 62, 123, 62, 96, 62, 100, 62, 116, 62, 125, 62, 106}))) {
            if (!asJsonObject.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28043, new byte[]{120, -11, 120, -19, 120, -27, 120, -45, 120, -24, 120, -13, 120, -9, 120, -25, 120, -18, 120, -7})).isJsonNull()) {
                JsonArray asJsonArray = asJsonObject.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29555), new byte[]{81, -119, 40, -112, 20, 27, 10, 108, 5, 112, -126, -6, -63, 53, 96, -64, 48, 52, -104, 91}));
                ArrayList arrayList = new ArrayList();
                Iterator it = asJsonArray.iterator();
                while (it.hasNext()) {
                    arrayList.add(((JsonElement) it.next()).getAsJsonObject());
                }
                Collections.sort(arrayList, new oO0o0O0O0o0o0oOo0o(9));
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    JsonObject jsonObject = (JsonObject) obj;
                    byte[] bArr = new byte[i4];
                    // fill-array-data instruction
                    bArr[0] = 62;
                    bArr[1] = -28;
                    bArr[2] = 31;
                    bArr[3] = 36;
                    bArr[4] = 15;
                    bArr[5] = -48;
                    bArr[6] = -121;
                    bArr[7] = -96;
                    bArr[8] = 67;
                    bArr[9] = -118;
                    bArr[10] = -95;
                    bArr[11] = -111;
                    bArr[12] = 80;
                    bArr[13] = -71;
                    bArr[14] = 40;
                    bArr[15] = 18;
                    bArr[16] = 20;
                    bArr[17] = 90;
                    bArr[18] = -118;
                    bArr[19] = 122;
                    String strOoOo0Oo0Oo0o0o0Oo0 = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(bArr, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23031, jsonObject);
                    byte[] bArr2 = new byte[i4];
                    // fill-array-data instruction
                    bArr2[0] = 71;
                    bArr2[1] = 46;
                    bArr2[2] = 71;
                    bArr2[3] = 51;
                    bArr2[4] = 71;
                    bArr2[5] = 42;
                    bArr2[6] = 71;
                    bArr2[7] = 44;
                    bArr2[8] = 71;
                    bArr2[9] = 58;
                    bArr2[10] = 71;
                    bArr2[11] = 61;
                    bArr2[12] = 71;
                    bArr2[13] = 21;
                    bArr2[14] = 71;
                    bArr2[15] = 59;
                    bArr2[16] = 71;
                    bArr2[17] = 56;
                    bArr2[18] = 71;
                    bArr2[19] = 49;
                    String strOoO0oOoO0O0Oo0oO0o = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(bArr2, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4779, jsonObject);
                    ArrayList arrayList2 = new ArrayList();
                    JsonObject asJsonObject2 = jsonObject.getAsJsonObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31734), new byte[]{118, -24, 118, -15, 118, -6, 118, -50, 118, -14, 118, -1, 118, -25, 118, -46, 118, -9, 118, -19, 118, -22}));
                    if (asJsonObject2.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10479), new byte[]{19, 86, 19, 81, 19, 79, 19, 80}))) {
                        if (!asJsonObject2.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8742), new byte[]{-107, -57, -107, -63, -107, -36, -107, -62})).isJsonNull()) {
                            Iterator it2 = asJsonObject2.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5312), new byte[]{47, 11, -105, -51, 75, -77, -91, -100})).iterator();
                            while (it2.hasNext()) {
                                JsonObject asJsonObject3 = ((JsonElement) it2.next()).getAsJsonObject();
                                o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo0 = new o0o0oO0o0O0O0OoOo0();
                                o0o0oo0o0o0o0oooo0.o0OoO0oO0oOoO0O0oO = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-66, -74, -66, -72, -66, -73, -66, -66}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4394), asJsonObject3);
                                StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOoOo0Oo0Oo0o0o0Oo0);
                                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15531, new byte[]{-48, 28, 104, 110}));
                                sbOO0oO0oOo0oO0oO0Oo.append(asJsonObject3.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19435, new byte[]{-98, -38, -98, -36, -98, -63})).getAsString());
                                o0o0oo0o0o0o0oooo0.oOo0Oo0oO0Oo0O0Oo0 = oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(sbOO0oO0oOo0oO0oO0Oo.toString().getBytes(StandardCharsets.UTF_8));
                                arrayList2.add(o0o0oo0o0o0o0oooo0);
                            }
                        }
                    }
                    oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO(strOoO0oOoO0O0Oo0oO0o, arrayList2);
                    i4 = 20;
                }
            }
        }
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0();
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0);
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String homeContent(boolean r19) {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.YIys.homeContent(boolean):java.lang.String");
    }

    public String homeVideoContent() {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13579, new byte[]{32, -58, 32, -38, 32, -35, 32, -44, 32, -59, 32, -61, 32, -43, 32, -40, 32, -54}), String.valueOf(System.currentTimeMillis() / 1000));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{100, 123, 100, 34, 100, 59, 100, 48, 100, 121, 100, 53, 100, 36, 100, 36, 100, 123, 100, 38, 100, 53, 100, 58, 100, 63, 100, 123, 100, 60, 100, 59, 100, 32, 100, 28, 100, 61, 100, 32, 100, 39}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1476), sb), map, oOo0Oo0oO0Oo0O0Oo0(map, false))).getAsJsonArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23647), new byte[]{7, 30, 7, 27, 7, 14, 7, 27})).get(0).getAsJsonObject().getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3363, new byte[]{72, -100, 72, -124, 72, -116, 72, -85, 72, -117, 72, -114, 72, -126, 72, -98}))));
    }

    public void init(Context context, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        int i;
        super.init(context, str);
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24725, new byte[]{16, 104, -62, 30, -98, -28, 16, 2, 75, 13, -72, 17, 49, 49, 80, -81, 84, 32, 127, -103});
        LinkedHashMap linkedHashMapO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO();
        linkedHashMapO0OoO0oO0oOoO0O0oO.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14410, new byte[]{-77, 112, 89, -71, -84, -117, -42, 16, -21, 70, -11, -15, 122, -31, 61, 32, 30, -33, 15, 54, 7, -37}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9728), new byte[]{-9, -34}));
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21290, new byte[]{30, 113, 30, 96, 30, 96, 30, 89, 30, 84}), oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        String strOoO0oOoO0O0Oo0oO0o = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-50, 102, -50, 98, -50, 116, -50, 96}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12175), O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.oO0o0o0OoOo0oO0o0O(this.O0OoO0OoOoOo0oO0oO + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11514, new byte[]{-37, 95, -37, 7, -37, 29, -37, 23, -37, 89, -37, 20, -37, 6, -37, 7, -37, 87, -37, 16, -37, 20, -37, 31, -37, 25, -37, 5, -37, 81, -37, 24, -37, 5, -37, 21, -37, 9, -37, 6, -37, 29, -37, 90, -37, 16, -37, 2, -37, 26, -37, 84, -37, 90, -37, 77, -37, 24, -37, 4, -37, 3, -37, 10, -37, 35, -37, 37, -37, 51, -37, 62, -37, 36, -37, 104}) + (System.currentTimeMillis() / 1000), map, linkedHashMapO0OoO0oO0oOoO0O0oO).o0OoO0oO0oOoO0O0oO()));
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21028), new byte[]{-64, 1, 42, 42, -22, -2, -86, 15, -106, 11, 86, -110, -58, 112, -85, 15, -87, -16, 1, 113});
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15396), new byte[]{-41, -1, -27, -104, -55, 105, -1, -118, 120, -128, -27, -100, -37, -65, -31, -96, -56, -32, -11, -72});
        byte[] bArrDecode = Base64.decode(strOoO0oOoO0O0Oo0oO0o, 0);
        if (bArrDecode.length <= 29) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-200), new byte[]{93, 38, -82, -54, -41, 44, 107, -58, 53, -70, 26, -117, 13, 17, -122, -102, 67, 41, -95, -63, -48, -72, 104, 75, -76, 70, -38, 114, -19, 98, -10, -12, -5, 55}));
            return;
        }
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[12];
        System.arraycopy(bArrDecode, 0, bArr, 0, 16);
        System.arraycopy(bArrDecode, 16, bArr2, 0, 12);
        int length = bArrDecode[28] & 255;
        String[][] strArr = this.O0oOoOoO0O0O0O0o0O;
        String[] strArr2 = strArr[0];
        if (length < 0 || length >= strArr2.length) {
            String strO0oOo0OoOo0o0o0o0o = oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o();
            int iCharAt = 0;
            for (int i2 = 0; i2 < strO0oOo0OoOo0o0o0o0o.length(); i2++) {
                iCharAt += strO0oOo0OoOo0o0o0o0o.charAt(i2);
            }
            length = iCharAt % strArr[0].length;
        }
        if (length < 0 || length >= strArr2.length) {
            throw new IllegalArgumentException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24148), new byte[]{5, 119, 5, 88, 5, 71, 5, 31, 5, 81, 5, 87, 5, 94, 5, 94, 5, 76, 5, 21, 5, 89, 5, 66, 5, 68, 5, 17, 5, 93, 5, 85, 5, 12, 5, 95, 5, 79, 5, 65, 5, 79, 5, 76, 5, 16, 5, 11}) + length + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15311), new byte[]{73, -55, -92, -110, 82, 21, 41, 79, 20, -66, 10, 57, -123, 66, -62, -31, -31, 58, 112, -51, 56, 61, 28, 71, -114, 52}) + 0);
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17038), new byte[]{-91, -117, -91, -104, -91, -110, -91, -100, -91, -103, -91, -20, -91, -118, -91, -75, -91, -89, -91, -70, -91, -103, -91, -67, -91, -74, -91, -75, -91, -122, -91, -100, -91, -118, -91, -8, -91, -4, -91, -2})).generateSecret(new PBEKeySpec(strArr2[length].toCharArray(), bArr, 10000, 256)).getEncoded(), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25289), new byte[]{15, -97, 15, -102, 15, -113}));
        int length2 = bArrDecode.length - 29;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArrDecode, 29, bArr3, 0, length2);
        Cipher cipher = Cipher.getInstance(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14626), new byte[]{-100, -114, -100, -118, -100, -100, -100, -32, -100, -120, -100, -116, -100, -126, -100, -32, -100, -127, -100, -96, -100, -97, -100, -82, -100, -85, -100, -85, -100, -90, -100, -95, -100, -88}));
        cipher.init(2, secretKeySpec, new GCMParameterSpec(128, bArr2));
        char[] charArray = new JSONObject(new String(cipher.doFinal(bArr3), StandardCharsets.UTF_8)).getString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 255, new byte[]{-25, 9})).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            sb.append((char) ((c >> 1) + 30));
        }
        this.O0o0oOoOo0oOoO0o0O = sb.reverse().toString();
        StringBuilder sb2 = new StringBuilder();
        byte[] bArr4 = {4, -66, -126, 10, -63, 89, -32, -4, 112, 34, 56, 28};
        switch ((-1790103411) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -2100798488:
                i = o0o0o0oOoO0oOo0OoO + 216;
                break;
            case -1790103411:
                i = o0o0o0oOoO0oOo0OoO + 234;
                break;
            case -934240117:
                i = o0o0o0oOoO0oOo0OoO + 104;
                break;
            case 414493946:
                i = o0o0o0oOoO0oOo0OoO + 56;
                break;
            case 702888957:
                i = o0o0o0oOoO0oOo0OoO + 146;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 142;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        sb2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16258), bArr4));
        sb2.append(this.O0o0oOoOo0oOoO0o0O);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1737196462);
        o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo != -1908466457 ? iO0O0oO0O0oO0O0o0Oo != -1737196462 ? iO0O0oO0O0oO0O0o0Oo != 514027070 ? o0o0o0oOoO0oOo0OoO + 30 : o0o0o0oOoO0oOo0OoO + 130 : o0o0o0oOoO0oOo0OoO + 46 : o0o0o0oOoO0oOo0OoO + 182) & (-2);
        SpiderDebug.log(sb2.toString());
        if (str != null) {
            int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 783473758;
            o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != -1255710849 ? iO0o0oOoOo0oOoO0o0O != 783473758 ? iO0o0oOoOo0oOoO0o0O != 1299891471 ? o0o0o0oOoO0oOo0OoO + 24 : o0o0o0oOoO0oOo0OoO + 144 : o0o0o0oOoO0oOo0OoO + 108 : o0o0o0oOoO0oOo0OoO + 238) & (-2);
            if (str.isEmpty()) {
                return;
            }
            this.O0OoO0OoOoOo0oO0oO = str;
        }
    }

    public final LinkedHashMap oOo0Oo0oO0Oo0O0Oo0(HashMap map, boolean z) {
        LinkedHashMap linkedHashMapO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO();
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3448, new byte[]{-2, -23, -2, -99, -2, -5, -2, -13, -2, -26, -2, -4, -2, -102, -2, -14, -2, -40, -2, -52, -2, -38});
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            String str2 = (String) map.get(str);
            if (str2 != null) {
                StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str);
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17811, new byte[]{84, -124}));
                sbOO0oO0oOo0oO0oO0Oo.append(str2);
                arrayList2.add(sbOO0oO0oOo0oO0oO0Oo.toString());
            }
        }
        StringBuilder sb = new StringBuilder();
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4152, new byte[]{85, 31});
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb2.append((CharSequence) strOO0o0O0O0o0o0oOo0o);
            }
        }
        sb.append(sb2.toString());
        sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21376), new byte[]{74, 99, 74, 49, 74, 42, 74, 46, 74, 32, 74, 43, 74, 120}));
        sb.append(this.O0o0oOoOo0oOoO0o0O);
        linkedHashMapO0OoO0oO0oOoO0O0oO.put(strO0o0oO0o0O0O0OoOo0, com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0oO0oOo0Oo0o0oO(sb.toString()));
        if (z) {
            linkedHashMapO0OoO0oO0oOoO0O0oO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23682), new byte[]{-71, -25, -71, -53, -71, -54, -71, -48, -71, -63, -71, -54, -71, -48, -71, -119, -71, -16, -71, -35, -71, -44, -71, -63}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30437), new byte[]{67, -69, 67, -85, 67, -88, 67, -75, 67, -73, 67, -68, 67, -67, 67, -87, 67, -69, 67, -68, 67, -66, 67, -2, 67, -82, 67, -6, 67, -93, 67, -94, 67, -67, 67, -26, 67, -82, 67, -90, 67, -68, 67, -94, 67, -31, 67, -72, 67, -80, 67, -81, 67, -91, 67, -81, 67, -91, 67, -88, 67, -96, 67, -96, 67, -98}));
        }
        return linkedHashMapO0OoO0oO0oOoO0O0oO;
    }

    public String playerContent(String str, String str2, List<String> list) {
        String[] strArrSplit = oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(str2).split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24877, new byte[]{34, 51, 34, 51}));
        String str3 = strArrSplit[0];
        String asString = strArrSplit[1];
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28390, new byte[]{52, 91, 26, 123, -115, 127, -58, -9, 99, 33, 49, -60, 24, -109, 12, 7, 6, 80, 3, 127}), str3);
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21434), new byte[]{-58, -10, -58, -21, -58, -17, -58, -25, -58, -15, -58, -10, -58, -29, -58, -17, -58, -14}), String.valueOf(System.currentTimeMillis() / 1000));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21563, new byte[]{59, 122, 59, 125, 59, 99, 59, 74, 59, 97, 59, 108, 59, 96, 59, 107, 59, 106}), asString);
        try {
            asString = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(this.O0OoO0OoOoOo0oO0oO + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31695, new byte[]{-26, -60, -26, -100, -26, -122, -26, -116, -26, -62, -26, -113, -26, -99, -26, -100, -26, -52, -26, -108, -26, -114, -26, -124, -26, -56, -26, -106, -26, -119, -26, -123, -26, -126, -26, -81, -26, -117, -26, -108}), oOo0Oo0oO0Oo0O0Oo0(map, true), map).o0OoO0oO0oOoO0O0oO()).getAsJsonObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9034, new byte[]{-76, -69, -76, -65, -76, -87, -76, -67})).get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5211), new byte[]{93, -44, 93, -46, 93, -49})).getAsString();
        } catch (Exception e) {
            SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6694), new byte[]{36, 33, -54, 83, -12, -15, 32, -28, -83, -4, -83, -25}) + e.getMessage());
        }
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0OoOoOo0O0OoOoOo0(0);
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(asString);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z, String str2) {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9393, new byte[]{69, 64, 69, 79, 69, 80}), str);
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27748, new byte[]{-67, 76, -67, 73, -67, 77, -67, 73, -67, 84}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12933, new byte[]{121, 119, 60, -110}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12256, new byte[]{-20, 28, -20, 12, -20, 9, -20, 10}), str2);
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18879, new byte[]{52, -117, 52, -105, 52, -112, 52, -103, 52, -120, 52, -114, 52, -104, 52, -107, 52, -121}), String.valueOf(System.currentTimeMillis() / 1000));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-3, -43, 126, -117, 63, 17, -97, -37, 79, -14, -89, -114, 83, -121, -87, -117, -44, -46, 106, 8, -75, 80, 90, -5, -83, 96, -42, -44, -21, 54, -11, -50, -6, -121, -3, 15, 126, -44, -65, 40, -33, -50, 111, -66}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 921, sb), oOo0Oo0oO0Oo0O0Oo0(map, true), map).o0OoO0oO0oOoO0O0oO()).getAsJsonObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6038), new byte[]{-38, 66, -38, 71, -38, 82, -38, 71})).getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14860, new byte[]{-12, 109, 122, 101, -67, 118, 94, -32}))));
    }

    public String searchContent(String str, boolean z) {
        return searchContent(str, z, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32667), new byte[]{-84, -56}));
    }
}
