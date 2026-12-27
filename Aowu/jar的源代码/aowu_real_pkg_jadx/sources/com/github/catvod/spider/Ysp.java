package com.github.catvod.spider;

import android.content.Context;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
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
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Ysp extends Spider {
    public static int O0o0oOoOo0oOoO0o0O = 919460602;
    public String O0OoO0OoOoOo0oO0oO;

    public Ysp() {
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10276), new byte[]{-119, -114, -119, -115, -119, -116, -119, -117, -119, -118, -119, -119, -119, -120, -119, -121, -119, -122, -119, -123, -119, -124, -119, -125, -119, -126, -119, -127, -119, -128, -119, -97});
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8070), new byte[]{-14, 78, -14, 82, -14, 82, -14, 86, -14, 85, -14, 28, -14, 9, -14, 9, -14, 71, -14, 86, -14, 79, -14, 11, -14, 78, -14, 19, -14, 8, -14, 83, -14, 80, -14, 73, -14, 66, -14, 8, -14, 82, -14, 80});
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23527), new byte[0]);
    }

    public static String O0OoO0OoOoOo0oO0oO(JsonObject jsonObject) {
        try {
            int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1198678371);
            if (iO0o0oOoOo0oOoO0o0O == -1198678371) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 108) & (-2);
            } else if (iO0o0oOoOo0oOoO0o0O != -514429357) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 220) & (-2);
            } else {
                O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 144) & (-2)) + 134) & (-2);
            }
            String strOO0o0O0oOoOoO0OoOo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(32);
            String json = O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.toJson(jsonObject);
            String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22974, new byte[]{119, -46, 59, -69, 29, -113, -114, -110, 71, 30, -93, -37, 81, -71, 40, -121, 20, 30, -118, 81, -59, 118, -30, -30, 113, 42, 56, -51, 28, 62, -114, 88});
            switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-511268187)) {
                case -511268187:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 164) & (-2);
                    break;
                case 58792983:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 28) & (-2);
                    break;
                case 600689492:
                    O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 32) & (-2)) + 174) & (-2);
                    break;
                case 2006459958:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 210) & (-2);
                    break;
                default:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 208) & (-2);
                    break;
            }
            String strOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(json, strOO0o0O0oOoOoO0OoOo, strOO0o0O0O0o0o0oOo0o);
            int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
            StringBuilder sb = new StringBuilder(268);
            sb.append("순愵낡填갎噓ꭍ헃\uea8b甯㪐鴈컹\ue714\uf3e7列粩㹕齱俘ꞗ及꧞哔꩑픓\uea95\uf502\ufaeeﴔﻏ９￫翥㾭ᾶ辩䞌⎹醬䢶␝ሌज़蓞숂慡バ頙챱晓㍈ᦰ貅䘯⍱釜좏搤㉚᥈ೇ\u0604荄䇀ꂋ퀁桰둈婛\u2d69雷쬖\ue5ef\uf2a0礛㳁Ḋ轃䞥ꎛ冤ꢳ푒\uea5e\uf57d竢봊庛⼈韬䮲ꖯ劺꤀哭⨤ᔘ૿ԩʊ脤䃠ꀠ큼校㐹驳䵀⛋錖䦒꒖刋⥹ᒭ詿앮拷넪壒ⱡ᙭護엩\ue28c焤룄尝깺휯\uebc7疔㫚鴇仛✱Ꮫ覲䒟ꈙ텞梤둶婂굸훺欮뗃\udae8\ued1e盥㭫鷢人ꝓ폇\ue98e\uf483稜㵋黉켾柪뎱\ud98d\uecc0瘲㭘᷺ສ蜑쏠憬ゥ頞䱬ꙴ퍪槍㒧騬䵱ꛗ팆槭㒗騬촇曛댪\ud9e1沕똊\udb65淬뚜\udb03淣㚪᭔趆䚮⌵ᇯࣩЧɞŏÁ耭쁱恿뀺\ud84d\uec41癬뭄巒⻯ᜆ诒엫\ue2de\uf139磌밊\ude77\uef24矚㮂ᶭ躇䜴⏟醫䢾\u243e鉿쥜\ue4df爆㥡Მ蹥윉掿\u31e4ᣉష虷썘憮\u3097ᠶ\u0c73ٔ荅䇅ꃣ퀪桵둁\uda21洫뚮\udb6c\ued8d");
            switch (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 902056641) {
                case -1247181121:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 70) & (-2);
                    break;
                case 20156394:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 208) & (-2);
                    break;
                case 182186634:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 178) & (-2);
                    break;
                case 902056641:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 134) & (-2);
                    break;
                case 1760415271:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 164) & (-2);
                    break;
                default:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 140) & (-2);
                    break;
            }
            switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1555521701)) {
                case -2077023512:
                    O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 128) & (-2)) + 70) & (-2);
                    break;
                case -1864884976:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 72) & (-2);
                    break;
                case -1555521701:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 66) & (-2);
                    break;
                case 952978375:
                    O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 230) & (-2)) + 2) & (-2);
                    break;
                default:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 42) & (-2);
                    break;
            }
            String string = sb.toString();
            int i = iO0o0o0oOoO0oOo0OoO ^ (-29273);
            int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1699146329;
            if (iO0O0oO0O0oO0O0o0Oo == -338857806) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 48) & (-2);
            } else if (iO0O0oO0O0oO0O0o0Oo != 1699146329) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 102) & (-2);
            } else {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 166) & (-2);
            }
            String strO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(i, string);
            int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-898107184);
            if (iO0O0oO0O0oO0O0o0Oo2 == -2094016663) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 124) & (-2);
            } else if (iO0O0oO0O0oO0O0o0Oo2 == -898107184) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 44) & (-2);
            } else if (iO0O0oO0O0oO0O0o0Oo2 != -834440711) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 100) & (-2);
            } else {
                O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 72) & (-2)) + 134) & (-2);
            }
            return (strOOo0Oo0oO0Oo0O0Oo0.trim() + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7128, new byte[]{-88, 18}) + oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0Oo0oO0o0oO0OoO0o(strOO0o0O0oOoOoO0OoOo.getBytes(StandardCharsets.UTF_8), strO0O0oO0O0oO0O0o0Oo)).trim()).replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24715, new byte[]{94, 26}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32757), new byte[0]));
        } catch (Exception unused) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14723), new byte[0]);
        }
    }

    public static ArrayList O0o0oOoOo0oOoO0o0O(JsonObject jsonObject) {
        JsonArray asJsonArray = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23818, new byte[]{65, -123, 32, -126, 16, 15, -120, 77, 68, 109, 34, 53, -111, 40, 72, -84, -92, 32, -46, 80, -23, 121, 116, -91, -70, 44, -35, 23, -18, -65, -9, 61, -5, -46, 125, -67, 62, -115, -97, 90, 79, -50, 39, -85, -109, -63, -55, -127, -28, -110, -14, 25, 121, 91, -68, -16, -34, 96, -17, 75, -9, -6, -5, -70, 125, -112}), O0OoO0OoOoOo0oO0oO(jsonObject), o0OoO0oO0oOoO0O0oO(jsonObject)).o0OoO0oO0oOoO0O0oO())).getAsJsonObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31620, new byte[]{112, -60, 112, -64, 112, -42, 112, -62})).getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24809, new byte[]{-68, 87, 94, 121, 47, 108, -105, -31, -53, -83, 101, -66, 50, -100, -103, 17, 76, -49, -90, 42}));
        ArrayList arrayList = new ArrayList();
        Iterator it = asJsonArray.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = ((JsonElement) it.next()).getAsJsonObject();
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(asJsonObject.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18365, new byte[]{36, -57, 36, -54})).getAsString());
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(asJsonObject.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28609, new byte[]{-109, -50, 73, -76, -92, -102, -46, 27, -23, 94})).getAsString());
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(asJsonObject.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14931), new byte[]{-43, 86, 106, -6, -75, 42})).getAsString());
            String strOoO0oOoO0O0Oo0oO0o = O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-115, -50, -115, -33, -115, -48, -115, -52, -115, -36}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30340), asJsonObject);
            if (asJsonObject.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13201), new byte[]{-18, 73, -18, 80, -18, 74, -18, 83, -18, 73, -18, 81, -18, 78, -18, 70, -18, 115, -18, 75, -18, 92, -18, 78, -18, 79, -18, 68, -18, 79, -18, 69, -18, 64}))) {
                if (!Objects.equals(O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{-10, 36, 123, 81, 61, -2, 30, -67, 15, 13, 7, -62, -125, -75, 65, -119, -96, -87, 80, 29, -88, 79, 84, 127, 42, 104, -107, 106, 74, -26, -91, 47, -46, -44}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28196, asJsonObject), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6722, new byte[]{-86, 62}))) {
                    strOoO0oOoO0O0Oo0oO0o = asJsonObject.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6025, new byte[]{28, 73, 28, 78, 28, 91, 28, 78, 28, 95})).getAsString() + asJsonObject.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14992, new byte[]{104, 43, 52, 66, 26, 98, -115, 124, -58, -37, -29, 36, 113, -45, 56, -79, 28, 15, 14, 89, 7, 127, -125, -29, -63, -78, -32, -68, 112, 2, 56, 65, 28, 113, 14, 108, 7, 104, 3, -17})).getAsString();
                }
            }
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(strOoO0oOoO0O0Oo0oO0o);
            arrayList.add(oo0o0o0o0oooo0o0oo);
            O0o0oOoOo0oOoO0o0O = 20;
            if ((22 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1412770936);
                O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O != -1412770936 ? iO0o0oOoOo0oOoO0o0O != -850857535 ? O0o0oOoOo0oOoO0o0O + 130 : O0o0oOoOo0oOoO0o0O + 98 : O0o0oOoOo0oOoO0o0O + 112) & (-2);
            }
        }
        return arrayList;
    }

    public static HashMap o0OoO0oO0oOoO0O0oO(JsonObject jsonObject) {
        try {
            int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 64591694;
            if (iO0o0oOoOo0oOoO0o0O == 64591694) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 248) & (-2);
            } else if (iO0o0oOoOo0oOoO0o0O != 1445087673) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 2) & (-2);
            } else {
                O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 224) & (-2)) + 182) & (-2);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1632017476);
            if (iOOoO0O0O0o0oOoOoO0 == -1632017476) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 88) & (-2);
            } else if (iOOoO0O0O0o0oOoOoO0 == -536912998) {
                O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 64) & (-2)) + 18) & (-2);
            } else if (iOOoO0O0O0o0oOoOoO0 != 1588527979) {
                O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 108) & (-2);
            } else {
                O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 2) & (-2)) + 172) & (-2);
            }
            ArrayList arrayList = new ArrayList(jsonObject.keySet());
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            switch (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1695089948)) {
                case -2085181622:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 198) & (-2);
                    break;
                case -1695089948:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 150) & (-2);
                    break;
                case -1571434663:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 96) & (-2);
                    break;
                case 1627260602:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 16) & (-2);
                    break;
                default:
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 58) & (-2);
                    break;
            }
            Iterator it = arrayList.iterator();
            while (true) {
                int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-138740141);
                if (iO0o0oOoOo0oOoO0o0O2 == -1487950537) {
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 86) & (-2);
                } else if (iO0o0oOoOo0oOoO0o0O2 == -138740141) {
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 178) & (-2);
                } else if (iO0o0oOoOo0oOoO0o0O2 != 1119467483) {
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 24) & (-2);
                } else {
                    O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 220) & (-2)) + 196) & (-2);
                }
                if (!it.hasNext()) {
                    String strOoO0oOoO0O0Oo0oO0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19286, new byte[]{-106, -8}) + ((Object) sb) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18875), new byte[]{-38, -104}) + jCurrentTimeMillis);
                    HashMap map = new HashMap();
                    map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1996, new byte[]{-122, 10, -122, 44, -122, 58, -122, 45, -122, 114, -122, 30, -122, 56, -122, 58, -122, 49, -122, 43}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17169, new byte[]{98, 43, 98, 46, 98, 46, 98, 51, 98, 52, 98, 49, 98, 109, 98, 112, 98, 98, 98, 124, 98, 124, 98, 97, 98, 121, 98, 123}));
                    map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16941), new byte[]{-25, 56, -25, 21, -25, 23, -25, 12, -25, 26, -25, 16, -25, 9, -25, 81, -25, 39, -25, 11, -25, 1, -25, 21}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31389, new byte[]{89, -107, 89, -124, 89, -124, 89, -104, 89, -99, 89, -105, 89, -107, 89, -128, 89, -99, 89, -101, 89, -102, 89, -37, 89, -98, 89, -121, 89, -101, 89, -102, 89, -49, 89, -105, 89, -100, 89, -107, 89, -122, 89, -121, 89, -111, 89, -128, 89, -55, 89, -95, 89, -96, 89, -78, 89, -39, 89, -52}));
                    map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24809, new byte[]{-79, -125, -79, -41, -79, -115, -79, -111, -79, -110, -79, -101, -79, -114, -79, -120, -79, -110, -79, -97, -79, -127}), String.valueOf(jCurrentTimeMillis));
                    map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8593, new byte[]{26, 54, 26, 99, 26, 61, 26, 39, 26, 41, 26, 32, 26, 47, 26, 58, 26, 59, 26, 60, 26, 43}), strOoO0oOoO0O0Oo0oO0o);
                    return map;
                }
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 85526565;
                if (iO0o0o0oOoO0oOo0OoO == -677186873) {
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 62) & (-2);
                } else if (iO0o0o0oOoO0oOo0OoO != 85526565) {
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 140) & (-2);
                } else {
                    O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 96) & (-2);
                }
                String str = (String) it.next();
                if (sb.length() > 0) {
                    byte[] bArr = {20, 103};
                    int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26945);
                    int iO0o0oOoOo0oOoO0o0O3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-805039508);
                    if (iO0o0oOoOo0oOoO0o0O3 == -942094021) {
                        O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 220) & (-2);
                    } else if (iO0o0oOoOo0oOoO0o0O3 == -805039508) {
                        O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 158) & (-2);
                    } else if (iO0o0oOoOo0oOoO0o0O3 != 959301977) {
                        O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 48) & (-2);
                    } else {
                        O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 104) & (-2);
                    }
                    String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iOOoO0O0O0o0oOoOoO02, bArr);
                    int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1936092124);
                    if (iO0Oo0o0O0o0o0o0O0o == -1936092124) {
                        O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 20) & (-2);
                    } else if (iO0Oo0o0O0o0o0o0O0o != -847399017) {
                        O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 6) & (-2);
                    } else {
                        O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 224) & (-2)) + 216) & (-2);
                    }
                    sb.append(strO0o0oO0o0O0O0OoOo0);
                }
                switch (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1381734591)) {
                    case -1381734591:
                        O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 142) & (-2);
                        break;
                    case -1075722661:
                        O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 70) & (-2)) + 92) & (-2);
                        break;
                    case -85529436:
                        O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 114) & (-2)) + 68) & (-2);
                        break;
                    case 693275193:
                        O0o0oOoOo0oOoO0o0O = (((O0o0oOoOo0oOoO0o0O + 120) & (-2)) + 242) & (-2);
                        break;
                    case 2084788122:
                        O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 10) & (-2);
                        break;
                    default:
                        O0o0oOoOo0oOoO0o0O = (O0o0oOoOo0oOoO0o0O + 22) & (-2);
                        break;
                }
                String lowerCase = oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(jsonObject.get(str).getAsString()).toLowerCase();
                sb.append(str);
                sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24326, new byte[]{-52, -44}));
                sb.append(lowerCase);
            }
        } catch (Exception unused) {
            return new HashMap();
        }
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String str) {
        try {
            String[] strArrSplit = str.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26375, new byte[]{-47, -115, -24, -58}));
            if (strArrSplit.length != 2) {
                return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3353), new byte[0]);
            }
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[1];
            int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
            StringBuilder sb = new StringBuilder(910);
            sb.append("凡⣋ᑞਔ蔱䋌ℂფ࠘葦䈴ꅘ탖栃㐁ᩀ൚蛍쌔懠やᠭఔّ荈쇟\ue0ee\uf04c砝밵\ude21漌럎\udb88\ueda9\uf6b3\ufb1c緋뺗弭⿶鞟䮬▸ኹ褚䓕ꈮ텇棼㐢ᩢ贫䛾⍴釠좐\ue439牱㥜鳌츇\ue770珒릉\udc89渷띎\udbfb涩㚭鬗䷸ꚻ匫꧶풚樂㕱\u1ad9ഌ蛬䍧ꇯ킖\ue80b瑜먫\udd54\ueeb0\uf72eﯘ緤㻃ἒ࿙ߥ莯솳\ue0ce\uf009硇뱆\ude75\uef7f矤뮏\uddd8\ueea1\uf74f篱뷱庿⼂韽쮫\ue5c5\uf2cf裸ﲌ縆㽅ῲ\u0ff3ޠ莞송\ue0a5\uf028\uf848籥빹\udf5e濧런\udb99\ueddf\uf69b笲뷆\udea8\uef08矠믯嶿⺮ᝋ诉䖚⊖ᅎ裂쐼\ue21b\uf121碹㰓ḑ輢쟰\ue3f2\uf1b1\uf888簶㹎鼬侶ꞃ厶⧇ᒠਅ蕊싐\ue12a\uf0e8\uf83fﱦﹿｲ\ufff1翱㾆ᾔ迍䟍ꏈ퇆梴㑋ᩖ൙蛮쌍憓ソ願䱃♛錹짭\ue4ac\uf22c祤볻\ude0f潧㟊鮟䶜⚱鍀짾\ue4ea牄㥍鳡丞꜓号ꦣ咽⨟长쫑攻㋵餔쳏\ue60d\uf34d秞㲓鸫콺\ue7a0珵㦐Ვภ蜋쏜憕낍\ud817汸뙅嬸\u2dbfᚷ謘䖅ꊙ턋\ue8fb琙㩬ᵗ軎䜆⏅醈좪摅㉈\u197f賸䘏⍩ᇻ製쐓扤녟墻Ⱄ际䬥ꗀ튯\ue950\uf4f3稕뵨\uded5\uef22瞜믹嶓꺤坎⯻ᗦ઼Ԡ芃셥\ue0f7\uf061硠뱧幎꽧埡⮑閔쫁\ue529狊뤑峀⸹ᝢ诰䖫ꋐ텄\ue8d3\uf43e稗뵍廈⼽ោ该얀抟ㄎᢎఉؙͱǤ\u0097 聆䁿ꀴ倰ꡬ푛\uea6f甲㫆ᴴ\u0ecf蜊䏋↤邩䠿ꐑ副ꥈ哶⨖镬䪢╧鋓䤫⓿鉠쥩擠㈰饉쳞晹㌏᧠ಇت͡臨䃻\u2004ၔࡸлɢ脴샔\ue016灌롴尼깬흓毘떏媣괖훞欏㗣骾䴍ꛌ팜\ue998璤먨\udd73\ueed4\uf705ﮗ綣뺐\udf5b澎㞙鮘춄\ue68c\uf310秎벶\ude5a潆럷宧궀囘⬝闬쪒攼㋛餣䳵☺錙진撀눧\ud973\uecd4瘶㭶ᷙ軦䜵⏢醘䢛ꐕ剝ꤨ퓅橲㕍\u1aff贯웵挦㇋颎착晱댩\ud9e3\uecb7\uf627筷㷨麞伏⟋ᎁত蓂䈚ꅨ僟⠆鑽쩰\ue54d狾뤑岐⸂ᝦ௧薂슗\ue126\uf08f\uf86d籃빒彼\u2fdf\u17edக֘芩䄿ꂌ퀝\ue87a瑝㩟ᵔ໌ܱ菧솟悎〓ᡒన虋䍤⇧郰젭\ue45e\uf24d丹糱븰\udf62濁㞙鮠䶴ꚑ팽\ue9f8\uf4b9拓絁뻐彺꿕垥ꮂ햍檝㔒\u1af5贇웛换㆞颔䰸♻鍀짴\ue4ff\uf20d祜㳵鸩伖⟀鎽䦩Ⓗ鈟쥘\ue4fc牻륶\udca1\uee1c着㯘ᶣຂ܅莁쇷悔뀦\ud875\uec69\uf645筁㷌麌콗\ue7e6\uf3b0瑩ﳁ縒뽗忖⾬鞁쮵斌늻\ud90d\uecfa癨뭺已⺓ᜧ诗엫拜넘壜걲홶\ueb5b痊㪮ᴧ軰䜮ꎕ톅\ue884\uf421行絵뻩弍⿂ក讐䖌⊯ᄖࢊ萒쉬慑コᠵ\u0c45虵썬\ue1f7\uf0b6砫㱜鹩켴柜돰\ud994沤똹嬋귔嚂ꬆ햇檡㕇髝䴁⛋ጎ觿쒸扅\u3103风찂\ue649猥맀峼깐흧毺떔媼ⴿᛊ謅䗷ꊲ兓\ua8da퐪\uea1d畺뫽崶⻍霙쯥斒늜夷곩嘟ꭂ헽檝㕕髣촓曮댗\ud9e0\uecbd瘒㭌鷵캔\ue734珒㧠᳔踒䝡ꏟ퇻梖됩婫굯囥⬤ᗊર蔰䋠ℶ郊䠳ꐛ퉂楀듮娩ⵠᚤା藒䊺⅚邛䠵ꐚ刣ꤼ哬⨸ᕳૼԙ苩䄵⃛速졾摳㉤饢䲳☆鍶짶撁눾奴골嘇⭒ᗽ誋䔍⋻鄝䣻ꐂ퉳\ue944瓽멷嵬꺨휫\uebca疣㪱鴀仲❥鏭즆撪눍\ud911泞똊嬒귧횥歕㗛骍䵜ꛕ化⧉ᒼ訝앙\ue2d7\uf12a\uf894簧빞\udf7b\uefb9\uf796箌북康⼖韎쮰\ue5d8犐뤺\udcf1渹㝚\u1bfaංڡ茺쇸\ue0b1瀝롢\udc4c湥띩\udbe0\ued8d\uf694ﬓ\ufdca纲㼤鿾쿫柞㏄\u19ad責䘭ꍪ凴ꢁ퐉\uea7f畨㪵ᴼ軦䜘ꏎ冹ꢢ吱ꩀ唭\uaada唗⫵ᔟ諠䔖ꋻ全⢠ᑸਇԸʧ腨䃧ꀟ크栴둘\uda56浃㚡鬐䷲ꚙ匾⧵ᒎ訨䔖⋐ᄈ裿䑾ꈄ턹\ue8a7\uf468");
            return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(str2, com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oO0O0Oo0OoO0(str3, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(iO0O0oO0O0oO0O0o0Oo ^ 31664, sb.toString())), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7374), new byte[]{97, 9, 97, 10, 97, 11, 97, 12, 97, 13, 97, 14, 97, 15, 97, 0, 97, 1, 97, 2, 97, 3, 97, 4, 97, 5, 97, 6, 97, 7, 97, 24}));
        } catch (Exception unused) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27894), new byte[0]);
        }
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31953, new byte[]{-118, 81, 69, 113, 34, -6, -111, 33, -56, -52, -28, 37, -14, 119, 121, 119, -68, -21, -34, 49, 111, 71, -73, -10, -37, -89, -19, -106, 118, -117, -69, 38, -35, -43, -18, -70}), str);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28720), new byte[]{13, 34, 6, -56, -125, 51, -63, -49, 96, -90, 48, 3, 24, 79, -116, 127}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21211), new byte[]{1, -47, 1, -46}));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11912), new byte[]{10, 40, -123, 77, -62, -15, -31, 46}), str2);
        if (!map.isEmpty()) {
            jsonObject.addProperty(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6318), new byte[]{-91, 115, -91, 111, -91, 114, -91, 116, -91, 95, -91, 116, -91, 121, -91, 112, -91, 101}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-798), new byte[]{-60, -84, -60, -84, -60, -71, -60, -88}));
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            if (value != null && !value.isEmpty()) {
                jsonObject.addProperty(entry.getKey(), value);
            }
            if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 319899295;
                O0o0oOoOo0oOoO0o0O = (iO0o0o0oOoO0oOo0OoO != -1151242692 ? iO0o0o0oOoO0oOo0OoO != 319899295 ? O0o0oOoOo0oOoO0o0O + 140 : O0o0oOoOo0oOoO0o0O + 118 : O0o0oOoOo0oOoO0o0O + 6) & (-2);
            }
        }
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.Oo0O0o0oO0o0oOoOo0(O0o0oOoOo0oOoO0o0O(jsonObject));
        o0oOoOoO0O0O0O0o0O.o0o0o0OoOo0o0oO0oO(Integer.parseInt(str2), 0, 0, 0);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String detailContent(java.util.List<java.lang.String> r19) {
        /*
            Method dump skipped, instructions count: 1065
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.Ysp.detailContent(java.util.List):java.lang.String");
    }

    public String homeContent(boolean z) {
        int i;
        JsonObject jsonObject = new JsonObject();
        JsonArray asJsonArray = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24596), new byte[]{-95, 39, -95, 59, -95, 59, -95, 63, -95, 60, -95, 117, -95, 96, -95, 96, -95, 46, -95, 63, -95, 38, -95, 98, -95, 39, -95, 122, -95, 97, -95, 58, -95, 57, -95, 32, -95, 43, -95, 97, -95, 59, -95, 57, -95, 96, -95, 57, -95, 38, -95, 43, -95, 42, -95, 32, -95, 96, -95, 44, -95, 46, -95, 59, -95, 42, -95, 40, -95, 32, -95, 61, -95, 54}), O0OoO0OoOoOo0oO0oO(jsonObject), o0OoO0oO0oOoO0O0oO(jsonObject)).o0OoO0oO0oOoO0O0oO())).getAsJsonObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3453), new byte[]{8, -47, 8, -43, 8, -61, 8, -41})).getAsJsonArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15344), new byte[]{2, 103, 2, 101, 2, 112, 2, 97, 2, 99, 2, 107, 2, 118, 2, 125, 2, 91, 2, 104, 2, 109, 2, 119, 2, 112}));
        JsonObject asJsonObject = O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31790), new byte[]{-63, 33, -63, 61, -63, 61, -63, 57, -63, 58, -63, 115, -63, 102, -63, 102, -63, 40, -63, 57, -63, 32, -63, 100, -63, 33, -63, 124, -63, 103, -63, 60, -63, 63, -63, 38, -63, 45, -63, 103, -63, 61, -63, 63, -63, 102, -63, 63, -63, 32, -63, 45, -63, 44, -63, 38, -63, 102, -63, 47, -63, 32, -63, 37, -63, 61, -63, 44, -63, 59}), O0OoO0OoOoOo0oO0oO(jsonObject), o0OoO0oO0oOoO0O0oO(jsonObject)).o0OoO0oO0oOoO0O0oO())).getAsJsonObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31847, new byte[]{60, 30, 30, 92, 15, 106, 7, -18}));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17064, new byte[]{64, -77, -100, -58}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20232), new byte[]{-90, 53})));
        arrayList2.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29435, new byte[]{-23, -30, -34, -92}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28928), new byte[]{115, -4})));
        arrayList.add(new O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25024, new byte[]{21, -60, 10, -69, -123, 4, 66, -46}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20649), new byte[]{-3, -86, -3, -70, -3, -79, -3, -67}), arrayList2));
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24777), new byte[]{-110, -36, 21, -75}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8396, new byte[]{-69, 54, -69, 54, -69, 40, -69, 46})));
        arrayList3.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26121), new byte[]{-18, -89, -59, 28, -11, -86}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14175, new byte[]{-95, -50, 80, -92, -88, 14, -44, 84, -22, 110, -11, 104, -6, -39, -3, 55, -2, -56, 127, 61, 63, -51})));
        arrayList.add(new O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28482, new byte[]{-112, -120, -56, 18, 100, 76, -78, 107, -39, 80, -20, -31, 118, 42, -69, 68, 93, -4, 46, -84}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32133), new byte[]{-120, -33, -120, -62, -120, -36, -120, -37, -120, -9, -120, -49, -120, -61, -120, -50, -120, -56, -120, -63}), arrayList3));
        for (String str : asJsonObject.keySet()) {
            JsonArray asJsonArray2 = asJsonObject.getAsJsonArray(str);
            ArrayList arrayList4 = new ArrayList();
            Iterator it = asJsonArray2.iterator();
            while (it.hasNext()) {
                arrayList4.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(((JsonElement) it.next()).getAsString()));
            }
            O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(str, str, arrayList4, arrayList);
            if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                switch (440788316 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                    case -1664537679:
                        i = ((O0o0oOoOo0oOoO0o0O + 250) & (-2)) + 66;
                        break;
                    case 440788316:
                        i = O0o0oOoOo0oOoO0o0O + 96;
                        break;
                    case 1103259976:
                        i = ((O0o0oOoOo0oOoO0o0O + 108) & (-2)) + 204;
                        break;
                    case 1722935909:
                        i = ((O0o0oOoOo0oOoO0o0O + 110) & (-2)) + 196;
                        break;
                    default:
                        i = O0o0oOoOo0oOoO0o0O + 108;
                        break;
                }
                O0o0oOoOo0oOoO0o0O = i & (-2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = asJsonArray.iterator();
        while (it2.hasNext()) {
            JsonObject asJsonObject2 = ((JsonElement) it2.next()).getAsJsonObject();
            int asInt = asJsonObject2.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6730, new byte[]{-115, -35, -115, -59, -115, -53})).getAsInt();
            String strOoOo0Oo0Oo0o0o0Oo0 = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{46, 94, -105, 127}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19090), asJsonObject2);
            String strOoOo0Oo0Oo0o0o0Oo02 = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{30, 10, 15, 83, -121, -12, 67, -87}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5776), asJsonObject2);
            if (asInt == 0) {
                if (!Objects.equals(this.O0OoO0OoOoOo0oO0oO, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24873), new byte[]{-126, -15}))) {
                    if (strOoOo0Oo0Oo0o0o0Oo02.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17845, new byte[]{127, -91, 117, -16}))) {
                        O0o0oOoOo0oOoO0o0O = 52;
                    }
                }
                arrayList5.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOoOo0Oo0Oo0o0o0Oo0, strOoOo0Oo0Oo0o0o0Oo02, null));
                O0o0oOoOo0oOoO0o0O = 80;
                if ((7 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                    int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-874138540);
                    O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o != -874138540 ? iO0Oo0o0O0o0o0o0O0o != 372391651 ? iO0Oo0o0O0o0o0o0O0o != 1499764495 ? O0o0oOoOo0oOoO0o0O + 28 : O0o0oOoOo0oOoO0o0O + 24 : ((O0o0oOoOo0oOoO0o0O + 136) & (-2)) + 20 : O0o0oOoOo0oOoO0o0O + 88) & (-2);
                }
            } else if (asInt > 0) {
                String strValueOf = String.valueOf(asInt);
                if (!linkedHashMap.containsKey(strValueOf)) {
                    linkedHashMap.put(strValueOf, new ArrayList());
                }
                ((List) linkedHashMap.get(strValueOf)).add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(strOoOo0Oo0Oo0o0o0Oo02, strOoOo0Oo0Oo0o0o0Oo0));
            }
            if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-986216427);
                O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o2 != -986216427 ? iO0Oo0o0O0o0o0o0O0o2 != 92104844 ? iO0Oo0o0O0o0o0o0O0o2 != 1138825238 ? O0o0oOoOo0oOoO0o0O + 218 : ((O0o0oOoOo0oOoO0o0O + 118) & (-2)) + 208 : O0o0oOoOo0oOoO0o0O + 40 : O0o0oOoOo0oOoO0o0O + 158) & (-2);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size = arrayList5.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList5.get(i2);
            i2++;
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO) obj;
            ArrayList arrayList6 = new ArrayList(arrayList);
            if (linkedHashMap.containsKey(o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO())) {
                arrayList6.add(2, new O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31532), new byte[]{-48, 109, -48, 110, -48, 120, -48, 104, -48, 109, -48, 100, -48, 122, -48, 112, -48, 89, -48, 110, -48, 96}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26057, new byte[]{-98, -41, 79, 59, -89, -39, 83, -77, -87, -116, -44, -102, -22, 8, 117, 68, 58, -63, 29, 38, -114, -61}), (List) linkedHashMap.get(o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO())));
            }
            linkedHashMap2.put(o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO(), arrayList6);
        }
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(arrayList5, linkedHashMap2);
    }

    public String homeVideoContent() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21402, new byte[]{100, -98, 100, -114, 100, -98, 100, -120, 100, -124, 100, -97, 100, -73, 100, -118, 100, -121, 100, -109, 100, -127, 100, -126, 100, -115, 100, -111, 100, -103, 100, -66, 100, -105, 100, -101}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7416, new byte[]{-17, 35, -17, 35, -17, 32}));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16214, new byte[]{-118, -60, -118, -43, -118, -45, -118, -47, -118, -57, -118, -35, -118, -50, -118, -47}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 204, new byte[]{41, 101}));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15511), new byte[]{-110, 50, 73, 64, 36, -9, 18, 45}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29247), new byte[]{29, 105}));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0o0oOoOo0oOoO0o0O(jsonObject));
    }

    public void init(Context context, String str) {
        super.init(context, str);
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str);
    }

    public String playerContent(String str, String str2, List<String> list) {
        String[] strArrSplit = str2.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28084), new byte[]{-20, -76, -20, -76}));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30160), new byte[]{-17, -47, -9, -70, -5, -115, -3, -111, 126, -107, 63, 34, 31, -41, -113, -69}), strArrSplit[0]);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7570, new byte[]{58, 12, 58, 18, 58, 28, 58, 28, 58, 17, 58, 32, 58, 26, 58, 15, 58, 19, 58, 20, 58, 29, 58, 20, 58, 24, 58, 3, 58, 43, 58, 28, 58, 14}), strArrSplit[1]);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9501, new byte[]{-22, -17, 117, 58, -70, -58, -35, 63, -18, -64, -9, 32, -5, -45}), strArrSplit[2]);
        HashMap mapO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO(jsonObject);
        String strOo0Oo0o0O0Oo0O0O0o = O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{-28, -111, -28, -106, -28, -120}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26036), O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1006, new byte[]{-36, 82, -36, 79, -36, 76, -36, 73, -36, 77, -36, 5, -36, 19, -36, 18, -36, 83, -36, 67, -36, 89, -36, 28, -36, 94, -36, 2, -36, 26, -36, 64, -36, 92, -36, 68, -36, 76, -36, 7, -36, 90, -36, 89, -36, 3, -36, 91, -36, 75, -36, 71, -36, 69, -36, 78, -36, 9, -36, 84, -36, 75, -36, 80, -36, 104, -36, 120, -36, 125}), O0OoO0OoOoOo0oO0oO(jsonObject), mapO0OoO0oO0oOoO0O0oO).o0OoO0oO0oOoO0O0oO())).getAsJsonObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21148, new byte[]{115, -63, 115, -60, 115, -47, 115, -60})).getAsJsonObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13455), new byte[]{14, 48, -121, 74, 67, -11, -95, -83, -48, -117, 104, 45, -76, 74, -38, 115, 109, 124, 54, -14, 27, 32, -115, -60})));
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(strOo0Oo0o0O0Oo0O0O0o);
        o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(Collections.singletonMap(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13184, new byte[]{42, 14, 42, 8, 42, 30, 42, 9, 42, 86, 42, 26, 42, 28, 42, 30, 42, 21, 42, 15}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25697, new byte[]{-91, 54, -91, 26, -91, 14, -91, 31, -91, 81, -91, 74, -91, 68, -91, 83, -91, 67, -91, 65, -91, 94, -91, 64, -91, 70, -91, 71})));
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z, String str2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29523), new byte[]{42, 23, 42, 7, 42, 2, 42, 1, 42, 16, 42, 11, 42, 27, 42, 5}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28006, new byte[]{53, -39, -102, -60}));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 340, new byte[]{49, -18, 24, -82, -116, 0, -58, 86}), str2);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19309, new byte[]{-120, 12, -120, 2, -120, 30, -120, 16, -120, 8, -120, 21, -120, 3}), str);
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.Oo0O0o0oO0o0oOoOo0(O0o0oOoOo0oOoO0o0O(jsonObject));
        o0oOoOoO0O0O0O0o0O.o0o0o0OoOo0o0oO0oO(Integer.parseInt(str2), 0, 0, 0);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        return searchContent(str, z, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31819), new byte[]{15, 31}));
    }
}
