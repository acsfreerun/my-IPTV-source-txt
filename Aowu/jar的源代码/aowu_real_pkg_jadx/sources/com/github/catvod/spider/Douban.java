package com.github.catvod.spider;

import android.content.Context;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Douban extends Spider {
    public static int O0o0oOoOo0oOoO0o0O = 370620466;
    public String O0OoO0OoOoOo0oO0oO;

    public Douban() {
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-215), new byte[]{-52, 54, 102, 91, 51, 99, 25, -5, 12, -74, 6, 88, -125, 30, 65, -73, -96, -86, 80, 20, 40, 92, 20, 125, 10, 99, 5, 40, -126, -25, -63, 46, -32, -43, -16, 50, 120, 73, 60, 122, -98, 36, -49, 102, 103, -19, 51, -84, -103, -49, -52, -111, -26, 8, 115, 85, -71, -79, 92, -71, -82, 85});
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2796, new byte[]{-53, 90, -53, 4, -53, 21, -53, 12, -53, 14, -53, 0, -53, 28, -53, 88, -53, 85, -53, 4, -53, 6, -53, 81, -53, 81, -53, 4, -53, 0, -53, 85, -53, 84, -53, 83, -53, 81, -53, 92, -53, 85, -53, 1, -53, 7, -53, 87, -53, 87, -53, 85, -53, 81, -53, 6, -53, 0, -53, 85, -53, 4, -53, 85, -53, 81, -53, 87, -53, 1, -53, 7, -53, 87, -53, 92, -53, 84, -53, 83});
    }

    public static ArrayList O0OoO0OoOoOo0oO0oO(JSONArray jSONArray) throws JSONException {
        String strOO0o0o0O0O0oOoOo0o;
        String strOO0o0O0O0o0o0oOo0o;
        int i;
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1180090652);
        O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o != -1185552174 ? iO0Oo0o0O0o0o0o0O0o != -1180090652 ? O0o0oOoOo0oOoO0o0O + 150 : O0o0oOoOo0oOoO0o0O + 224 : ((O0o0oOoOo0oOoO0o0O + 106) & (-2)) + 172) & (-2);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            String str = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9917, new byte[]{75, 32, -91, -43, 82, -74, -87, 8, -44, -58, 106, 57, -75, 69, 90, -84}) + jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9980), new byte[]{-14, 7, -7, 83}));
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8980), new byte[]{-8, -14, -8, -18, -8, -16, -8, -23, -8, -25}));
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(jSONObject.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28710, new byte[]{63, 101, 63, 125, 63, 116})).optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26159, new byte[]{33, 17, 33, 16, 33, 13, 33, 18, 33, 30, 33, 19})));
                sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29681), new byte[]{116, -53, 116, -39, 116, -18, 116, -19, 116, -18, 116, -7, 116, -18, 116, -7, 116, -74, 116, -29, 116, -1, 116, -1, 116, -5, 116, -8, 116, -79, 116, -92, 116, -92, 116, -22, 116, -5, 116, -30, 116, -91, 116, -17, 116, -28, 116, -2, 116, -23, 116, -22, 116, -27, 116, -91, 116, -24, 116, -28, 116, -26, 116, -92, 116, -53, 116, -34, 116, -8, 116, -18, 116, -7, 116, -90, 116, -54, 116, -20, 116, -18, 116, -27, 116, -1, 116, -74}));
                int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
                StringBuilder sb2 = new StringBuilder(125);
                sb2.append("ᴘ\u0ec5ܯσƹ\u0086\u0014耕䀨ꀠ倷⠣鐩쩗敩㋮ᤤ\u0ccf蘧䍛↴還젱\ue412\uf228礼㲨鹳켚枰㎟馍䲜ꙏ팈\ue9a5瓯먟\udd05溭㝥ᮆඒ蚙쌄懖ジ頹챒\ue679獆맯\udcb7\uee4e眅뮫\uddfb滈㝀ᮏ跼䛆ꌼ퇳\ue889\uf423嗢ﴷ纭뼪\udfca澺랍寔ⶽᚘଝ藔䊰ꅆ傗ꠘ呅⩤镤䫨┧\u128eॡҜɬ脄䂥\u2064逕젼搹㈤饑䳠꘦十ꧢ咡ꩋ唇ꪪ啻⪈ᕠ誟앴\ue2ef焱㣍ᱺปܡβ臫䃒ꁟ倈⠲ᐾ");
                sb.append(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(iO0Oo0o0O0o0o0o0O0o2 ^ 18661, sb2.toString()));
                strOO0o0o0O0O0oOoOo0o = sb.toString();
            } catch (Exception unused) {
                strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24490), new byte[0]);
            }
            try {
                strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3671), new byte[]{-44, 93, 13, -98, -96, -127}) + jSONObject.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2366, new byte[]{118, -115, 118, -97, 118, -119, 118, -107, 118, -107, 118, -99})).optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29299), new byte[]{113, 124, 113, 107, 113, 102, 113, 127, 113, 111}));
            } catch (Exception unused2) {
                strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23279, new byte[0]);
            }
            arrayList.add(new oO0O0O0O0oOoO0O0Oo(str, strOptString, strOO0o0o0O0O0oOoOo0o, strOO0o0O0O0o0o0oOo0o));
            i2++;
            O0o0oOoOo0oOoO0o0O = 76;
            if ((27 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                switch (805898338 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -1473457399:
                        i = ((O0o0oOoOo0oOoO0o0O + 108) & (-2)) + 8;
                        break;
                    case 113465694:
                        i = O0o0oOoOo0oOoO0o0O + 40;
                        break;
                    case 805898338:
                        i = O0o0oOoOo0oOoO0o0O + 74;
                        break;
                    case 2041008773:
                        i = O0o0oOoOo0oOoO0o0O + 70;
                        break;
                    default:
                        i = O0o0oOoOo0oOoO0o0O + 48;
                        break;
                }
                O0o0oOoOo0oOoO0o0O = i & (-2);
            }
        }
        return arrayList;
    }

    public static HashMap o0OoO0oO0oOoO0O0oO() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        HashMap map = new HashMap();
        byte[] bArr = {116, 77, 116, 97, 116, 96, 116, 96, 116, 107, 116, 109, 116, 122, 116, 103, 116, 97, 116, 96};
        switch ((-1403143218) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1403143218:
                i = O0o0oOoOo0oOoO0o0O + 42;
                break;
            case -1096155121:
                i = O0o0oOoOo0oOoO0o0O + 170;
                break;
            case -374758237:
                i = O0o0oOoOo0oOoO0o0O + 210;
                break;
            case 922957722:
                i = ((O0o0oOoOo0oOoO0o0O + 60) & (-2)) + 36;
                break;
            case 1434400651:
                i = O0o0oOoOo0oOoO0o0O + 244;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 126;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6077;
        switch (2012105714 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1445952327:
                i2 = ((O0o0oOoOo0oOoO0o0O + 180) & (-2)) + 184;
                break;
            case -278080482:
                i2 = ((O0o0oOoOo0oOoO0o0O + 250) & (-2)) + 48;
                break;
            case 1823499507:
                i2 = ((O0o0oOoOo0oOoO0o0O + 46) & (-2)) + 88;
                break;
            case 2012105714:
                i2 = O0o0oOoOo0oOoO0o0O + 64;
                break;
            default:
                i2 = O0o0oOoOo0oOoO0o0O + 216;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i2 & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iOOoO0O0O0o0oOoOoO0, bArr);
        byte[] bArr2 = {71, 122, 71, 85, 71, 86, 71, 66, 71, 24, 71, 117, 71, 91, 71, 95, 71, 79, 71, 93};
        switch ((-1132195667) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1132195667:
                i3 = O0o0oOoOo0oOoO0o0O + 58;
                break;
            case -844140656:
                i3 = ((O0o0oOoOo0oOoO0o0O + 86) & (-2)) + 202;
                break;
            case 262821785:
                i3 = ((O0o0oOoOo0oOoO0o0O + 222) & (-2)) + 104;
                break;
            case 437613082:
                i3 = O0o0oOoOo0oOoO0o0O + 52;
                break;
            default:
                i3 = O0o0oOoOo0oOoO0o0O + 214;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i3 & (-2);
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10935;
        int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1285807719);
        O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O2 != -1285807719 ? iO0o0oOoOo0oOoO0o0O2 != 42932350 ? iO0o0oOoOo0oOoO0o0O2 != 1063206019 ? O0o0oOoOo0oOoO0o0O + 170 : O0o0oOoOo0oOoO0o0O + 44 : O0o0oOoOo0oOoO0o0O + 216 : O0o0oOoOo0oOoO0o0O + 244) & (-2);
        map.put(strOO0o0o0O0O0oOoOo0o, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0o0oOoOo0oOoO0o0O, bArr2));
        byte[] bArr3 = {46, -1, 46, -55, 46, -55, 46, -53, 46, -37, 46, -51, 46, -39};
        int iO0o0oOoOo0oOoO0o0O3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1913823353;
        O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O3 != -2076317401 ? iO0o0oOoOo0oOoO0o0O3 != 1135610687 ? iO0o0oOoOo0oOoO0o0O3 != 1913823353 ? O0o0oOoOo0oOoO0o0O + 8 : O0o0oOoOo0oOoO0o0O + 10 : O0o0oOoOo0oOoO0o0O + 30 : O0o0oOoOo0oOoO0o0O + 182) & (-2);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28577, bArr3);
        byte[] bArr4 = {25, -73, 25, -86, 25, -87, 25, -84, 25, -88, 25, -32, 25, -10, 25, -9, 25, -92, 25, -77, 25, -89, 25, -94, 25, -70, 25, -79, 25, -76, 25, -89, 25, -86, 25, -83, 25, -91, 25, -83, 25, -65, 25, -28, 25, -86, 25, -89, 25, -86, 25, -23, 25, -78, 25, -68, 25, -15, 25, -92, 25, -8, 25, -94, 25, -49, 25, -56, 25, -98, 25, -51, 25, -97, 25, -97, 25, -56, 25, -101, 25, -108, 25, -112, 25, -106, 25, -107, 25, -36, 25, -54, 25, -59, 25, -33, 25, -97, 25, -113, 25, -118, 25, -119, 25, -58, 25, -116, 25, -101, 25, -119, 25, -118, 25, -125, 25, -53, 25, -116, 25, -105, 25, -113, 25, -115};
        switch ((-517171449) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -517171449:
                i4 = O0o0oOoOo0oOoO0o0O + 18;
                break;
            case 901073059:
                i4 = ((O0o0oOoOo0oOoO0o0O + 16) & (-2)) + 158;
                break;
            case 1032728154:
                i4 = ((O0o0oOoOo0oOoO0o0O + 254) & (-2)) + 66;
                break;
            case 1213299164:
                i4 = O0o0oOoOo0oOoO0o0O + 54;
                break;
            default:
                i4 = O0o0oOoOo0oOoO0o0O + 244;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i4 & (-2);
        int iO0o0oOoOo0oOoO0o0O4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26306);
        switch (1094618944 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1821399071:
                i5 = ((O0o0oOoOo0oOoO0o0O + 106) & (-2)) + 28;
                break;
            case 390852004:
                i5 = ((O0o0oOoOo0oOoO0o0O + 14) & (-2)) + 150;
                break;
            case 1094618944:
                i5 = O0o0oOoOo0oOoO0o0O + 180;
                break;
            case 1523702232:
                i5 = O0o0oOoOo0oOoO0o0O + 170;
                break;
            default:
                i5 = O0o0oOoOo0oOoO0o0O + 24;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i5 & (-2);
        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0o0oOoOo0oOoO0o0O4, bArr4);
        switch ((-96069194) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1995109832:
                i6 = O0o0oOoOo0oOoO0o0O + 176;
                break;
            case -221446044:
                i6 = O0o0oOoOo0oOoO0o0O + 138;
                break;
            case -96069194:
                i6 = O0o0oOoOo0oOoO0o0O + 248;
                break;
            case 1576036684:
                i6 = ((O0o0oOoOo0oOoO0o0O + 18) & (-2)) + 190;
                break;
            default:
                i6 = O0o0oOoOo0oOoO0o0O + 48;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i6 & (-2);
        map.put(strO0o0oO0o0O0O0OoOo0, strO0o0oO0o0O0O0OoOo02);
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8751), new byte[]{-91, 85, 82, -13, 41, 37, 20, -46, -118, 125, 69, 105, 34, -13, -111, 47, -56, -53, -28, 38}), com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14645), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(184, "駼駞駋駘駝駝駐馞馄馟馁馑香駦駘駟駕駞駆駂馑駿駥馑馇馟馀馊馑駦駾駦馇馅馘馑駰駁駁駝駔駦駔駓駺駘駅馞馄馂馆馟馂馇馑香駺駹駥駼駽馝馑駝駘駚駔馑駶駔駒駚駞馘馑駲駙駃駞駜駔馞馄馂馟馁馟馃馆馉馄馟馀馅馂馑駢駐駗駐駃駘馞馄馂馆馟馂馇馑駼駘駒駃駞駼駔駂駂駔駟駖駔駃馞馆馟馁馟馈馟馄馁馀馑駿駔駅駥駈駁駔馞駦駸駷駸馑駼駘駟駘駡駃駞駖駃駐駜駴駟駇馞駦駘駟駕駞駆駂馑駦駘駟駕駞駆駂駦駔駒駙駐駅")));
        return map;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(HashMap map) {
        try {
            StringBuilder sb = new StringBuilder();
            for (String str : map.keySet()) {
                if (!str.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10815, new byte[]{87, -53, 87, -42, 87, -56, 87, -49}))) {
                    sb.append((String) map.get(str));
                    sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8224), new byte[]{-29, -96}));
                }
            }
            return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.OoOo0Oo0Oo0o0o0Oo0(sb.toString());
        } catch (Exception unused) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8245, new byte[0]);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x05e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String categoryContent(java.lang.String r11, java.lang.String r12, boolean r13, java.util.HashMap<java.lang.String, java.lang.String> r14) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2755
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.Douban.categoryContent(java.lang.String, java.lang.String, boolean, java.util.HashMap):java.lang.String");
    }

    public String detailContent(List<String> list) {
        AwInit.finishActivity();
        O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11820, new byte[]{53, 105, -31, 60, -77, -97, -106, -29, -82, 28, 120, -38, -109, -24}));
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26834, new byte[0]);
    }

    public String homeContent(boolean z) {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4808), new byte[]{97, 74, 97, 77});
        String str = this.O0OoO0OoOoOo0oO0oO;
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2026047127);
        O0o0oOoOo0oOoO0o0O = (iOOoO0O0O0o0oOoOoO0 != -2026047127 ? iOOoO0O0O0o0oOoOoO0 != 1072421451 ? iOOoO0O0O0o0oOoOoO0 != 1724352483 ? O0o0oOoOo0oOoO0o0O + 70 : ((O0o0oOoOo0oOoO0o0O + 136) & (-2)) + 170 : ((O0o0oOoOo0oOoO0o0O + 166) & (-2)) + 252 : O0o0oOoOo0oOoO0o0O + 178) & (-2);
        if (!str.isEmpty()) {
            String str2 = this.O0OoO0OoOoOo0oO0oO;
            switch ((-2026746835) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                case -2026746835:
                    i2 = O0o0oOoOo0oOoO0o0O + 128;
                    break;
                case -1552872529:
                    i2 = O0o0oOoOo0oOoO0o0O + 16;
                    break;
                case -625070460:
                    i2 = O0o0oOoOo0oOoO0o0O + 66;
                    break;
                case 402148036:
                    i2 = O0o0oOoOo0oOoO0o0O + 86;
                    break;
                default:
                    i2 = O0o0oOoOo0oOoO0o0O + 10;
                    break;
            }
            O0o0oOoOo0oOoO0o0O = i2 & (-2);
            strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(str2);
        }
        byte[] bArr = {-16, -11, -8, 33, 124, 83, -66, 76, -33, 110, 111, -27, -73, -85, 91, -128};
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32171;
        switch (203961919 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -1666407632:
                i = ((O0o0oOoOo0oOoO0o0O + 2) & (-2)) + 94;
                break;
            case -388179949:
                i = O0o0oOoOo0oOoO0o0O + 242;
                break;
            case -275114200:
                i = ((O0o0oOoOo0oOoO0o0O + 226) & (-2)) + 232;
                break;
            case 203961919:
                i = O0o0oOoOo0oOoO0o0O + 252;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 108;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0O0oO0O0oO0O0o0Oo, bArr);
        byte[] bArr2 = {107, 68, 107, 70, 107, 111, 107, 88, 107, 95, 107, 68};
        int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1883807815);
        O0o0oOoOo0oOoO0o0O = (iOOoO0O0O0o0oOoOoO02 != -1883807815 ? iOOoO0O0O0o0oOoOoO02 != -953703133 ? O0o0oOoOo0oOoO0o0O + 214 : ((O0o0oOoOo0oOoO0o0O + 66) & (-2)) + 52 : O0o0oOoOo0oOoO0o0O + 68) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2237, bArr2);
        byte[] bArr3 = {53, 61, 26, -49, -115, 60, -58, -34, -29, 11, -15, -62, 120, -70, 60, 30};
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28696);
        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1566352466;
        O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o2 != 632651924 ? iO0Oo0o0O0o0o0o0O0o2 != 1386863492 ? iO0Oo0o0O0o0o0o0O0o2 != 1566352466 ? O0o0oOoOo0oOoO0o0O + 128 : O0o0oOoOo0oOoO0o0O + 46 : O0o0oOoOo0oOoO0o0O + 94 : O0o0oOoOo0oOoO0o0O + 252) & (-2);
        List listAsList = Arrays.asList(strOO0o0O0O0o0o0oOo0o, strOO0o0o0O0O0oOoOo0o, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0Oo0o0O0o0o0o0O0o, bArr3), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8211, new byte[]{102, 113, 51, 97, 25, -15, 12, -86, -122, 4}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25483, new byte[]{-33, -25, -17, -65}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30495, new byte[]{-63, -65, -32, -121, 112, 29, 56, 82, -100, 67, 78, 98, 39, 110, 19, -16, -119, -75, -60, -65, -30, 29, -15, 87, 120, -22, 60, 39, 30, 66}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9379), new byte[]{-121, 5, -121, 22, -121, 25, -121, 28, -121, 40, -121, 27, -121, 30, -121, 4, -121, 3, -121, 40, -121, 3, -121, 1}));
        List listAsList2 = Arrays.asList(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11816, new byte[]{13, 74, -24, 78, 8, -112, 34, -43}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31308, new byte[]{-117, -55, -97, -119, -87, 67, 109, -30}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19972, new byte[]{54, -108, -57, -111, -81, 98, -22, -75}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21941, new byte[]{83, -73, 121, -13, 93, -39, -74, -117}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2136, new byte[]{-44, -31, 40, 18, -38, -113, 49, -35}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26839), new byte[]{86, -82, 124, -22, 74, 7, 112, -50}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3222, new byte[]{86, 105, -86, -101, 113, 57, 74, -61, 112, 13}));
        int i3 = 0;
        while (i3 < listAsList.size()) {
            arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO((String) listAsList.get(i3), (String) listAsList2.get(i3), null));
            i3++;
            int i4 = O0o0oOoOo0oOoO0o0O;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i4, 16, 7, 1, i4) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1557835747;
                O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O != -473573113 ? iO0o0oOoOo0oOoO0o0O != 1557835747 ? iO0o0oOoOo0oOoO0o0O != 1828129221 ? O0o0oOoOo0oOoO0o0O + 242 : O0o0oOoOo0oOoO0o0O + 92 : O0o0oOoOo0oOoO0o0O + 148 : ((O0o0oOoOo0oOoO0o0O + 156) & (-2)) + 46) & (-2);
            }
        }
        return O0oOoOoO0O0O0O0o0O.oO0o0o0O0O0oOoOo0o(arrayList, O0OoO0OoOoOo0oO0oO(new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28928), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(121, "搈뉄\ud96c\uecfc瘵묙嶾껧휂毀떶媈괙嚕ꬹ헁\ueaa2甉뫔\udd34\uee83眵믄\uddb8滅㜔鯊䶴ꛁ팁\ue989\uf4f2精﵂ﻹ缧뿃徰꾝\ud7ab殙㖒᪒贓䛚⌼釛䢾␄鉛줵\ue4fe\uf233論系븭\udf47濦㞖ᮖ\u0d97蚘쌐\ue1e1\uf0ab\uf806籚빾归꿮\ud7ac\ueb95疕몋崈꺑휶\uebdb疲㪆鴆캅朼돞\ud9be沀또\udb43涠뛾嬆귐园⭘闗䪾╝ኇ७ҙɯ脛샱怨뀗\ud820氹㘰魡䷤꛰匁ꦀ퓬\uea5e\uf552竹㵿麟佢ꞟ")), null, o0OoO0oO0oOoO0O0oO())).optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1720), new byte[]{-113, 85, -113, 83, -113, 68, -113, 76, -113, 67, -113, 69, -113, 82, -113, 121, -113, 69, -113, 73, -113, 74, -113, 74, -113, 67, -113, 69, -113, 82, -113, 79, -113, 73, -113, 72, -113, 121, -113, 79, -113, 82, -113, 67, -113, 75, -113, 85}))), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(strO0o0oO0o0O0O0OoOo0));
    }

    public void init(Context context, String str) {
        super.init(context, str);
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1178823291);
        O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o != -1178823291 ? iO0Oo0o0O0o0o0o0O0o != -362358919 ? O0o0oOoOo0oOoO0o0O + 196 : ((O0o0oOoOo0oOoO0o0O + 202) & (-2)) + 204 : O0o0oOoOo0oOoO0o0O + 184) & (-2);
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str);
    }
}
