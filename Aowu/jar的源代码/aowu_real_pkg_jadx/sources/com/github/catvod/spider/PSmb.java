package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class PSmb extends Cloud {
    public static int O0O0o0OoOo0oO0oO0o = 919287066;
    public static String o0o0o0oOoO0oOo0OoO;
    public final HashMap O0oOoOoO0O0O0O0o0O = new HashMap();

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
        int i;
        byte[] bArr = {62, 38};
        switch (442660316 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -941633326:
                i = ((O0O0o0OoOo0oO0oO0o + 4) & (-2)) + 182;
                break;
            case -89134324:
                i = ((O0O0o0OoOo0oO0oO0o + 64) & (-2)) + 198;
                break;
            case 442660316:
                i = O0O0o0OoOo0oO0oO0o + 252;
                break;
            case 1734477820:
                i = ((O0O0o0OoOo0oO0oO0o + 16) & (-2)) + 50;
                break;
            default:
                i = O0O0o0OoOo0oO0oO0o + 152;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i & (-2);
        if (!com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3988, bArr).equals(str2)) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6880), new byte[]{67, 13, 67, 11});
        }
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1814196210;
        O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO0 != 247511554 ? iOOoO0O0O0o0oOoOoO0 != 895159352 ? iOOoO0O0O0o0oOoOoO0 != 1814196210 ? O0O0o0OoOo0oO0oO0o + 26 : O0O0o0OoOo0oO0oO0o + 192 : ((O0O0o0OoOo0oO0oO0o + 56) & (-2)) + 34 : O0O0o0OoOo0oO0oO0o + 24) & (-2);
        List arrayList = (List) this.O0oOoOoO0O0O0O0o0O.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    @Override // com.github.catvod.spider.Cloud
    public void init(Context context, String str) {
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1892067783);
        O0O0o0OoOo0oO0oO0o = (iO0O0oO0O0oO0O0o0Oo != -1892067783 ? iO0O0oO0O0oO0O0o0Oo != 362884682 ? O0O0o0OoOo0oO0oO0o + 136 : ((O0O0o0OoOo0oO0oO0o + 244) & (-2)) + 96 : O0O0o0OoOo0oO0oO0o + 164) & (-2);
        super.init(context, str);
        o0o0o0oOoO0oOo0OoO = str;
    }

    public String searchContent(String str, boolean z) throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-446263542);
        O0O0o0OoOo0oO0oO0o = (iO0Oo0o0O0o0o0o0O0o != -1282308601 ? iO0Oo0o0O0o0o0o0O0o != -446263542 ? O0O0o0OoOo0oO0oO0o + 86 : O0O0o0OoOo0oO0oO0o + 156 : O0O0o0OoOo0oO0oO0o + 74) & (-2);
        switch ((-286633298) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1309613396:
                i = ((O0O0o0OoOo0oO0oO0o + 94) & (-2)) + 98;
                break;
            case -286633298:
                i = O0O0o0OoOo0oO0oO0o + 78;
                break;
            case -282681222:
                i = ((O0O0o0OoOo0oO0oO0o + 172) & (-2)) + 28;
                break;
            case 1369414116:
                i = ((O0O0o0OoOo0oO0oO0o + 186) & (-2)) + 42;
                break;
            default:
                i = O0O0o0OoOo0oO0oO0o + 232;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i & (-2);
        HashMap map = this.O0oOoOoO0O0O0O0o0O;
        map.clear();
        JSONObject jSONObject = new JSONObject();
        byte[] bArr = {120, -104, 60, 14};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1790778745;
        O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO0 != -1149576956 ? iOOoO0O0O0o0oOoOoO0 != 1790778745 ? iOOoO0O0O0o0oOoOoO0 != 1793640681 ? O0O0o0OoOo0oO0oO0o + 204 : O0O0o0OoOo0oO0oO0o + 62 : O0O0o0OoOo0oO0oO0o + 152 : O0O0o0OoOo0oO0oO0o + 182) & (-2);
        int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14847);
        int i7 = 24;
        switch ((-1122551794) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1267633224:
                i2 = ((O0O0o0OoOo0oO0oO0o + 150) & (-2)) + 96;
                break;
            case -1122551794:
                i2 = O0O0o0OoOo0oO0oO0o + 180;
                break;
            case 189153604:
                i2 = ((O0O0o0OoOo0oO0oO0o + 82) & (-2)) + 24;
                break;
            case 464638838:
                i2 = O0O0o0OoOo0oO0oO0o + 174;
                break;
            case 696345882:
                i2 = O0O0o0OoOo0oO0oO0o + 240;
                break;
            default:
                i2 = O0O0o0OoOo0oO0oO0o + 162;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i2 & (-2);
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iOOoO0O0O0o0oOoOoO02, bArr), str);
        int i8 = 6;
        byte[] bArr2 = {-54, 122, -54, 108, -54, 121};
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1325576796;
        O0O0o0OoOo0oO0oO0o = (iO0o0o0oOoO0oOo0OoO != -1800747914 ? iO0o0o0oOoO0oOo0OoO != -1662772254 ? iO0o0o0oOoO0oOo0OoO != 1325576796 ? O0O0o0OoOo0oO0oO0o + 106 : O0O0o0OoOo0oO0oO0o + 76 : ((O0O0o0OoOo0oO0oO0o + 172) & (-2)) + 228 : O0O0o0OoOo0oO0oO0o + 206) & (-2);
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6632, bArr2), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23931, new byte[]{-78, 48, -78, 56, -78, 47, -78, 58, -78, 56}));
        byte[] bArr3 = {-119, 107, -119, 107, -119, 121};
        switch (1394566480 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1002260095:
                i3 = ((O0O0o0OoOo0oO0oO0o + 114) & (-2)) + 232;
                break;
            case -758812304:
                i3 = ((O0O0o0OoOo0oO0oO0o + 246) & (-2)) + 206;
                break;
            case 1394566480:
                i3 = O0O0o0OoOo0oO0oO0o + 244;
                break;
            case 1752766117:
                i3 = ((O0O0o0OoOo0oO0oO0o + 30) & (-2)) + 126;
                break;
            default:
                i3 = O0O0o0OoOo0oO0oO0o + 30;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i3 & (-2);
        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1734;
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 490544724;
        O0O0o0OoOo0oO0oO0o = (iO0o0oOoOo0oOoO0o0O != -590761746 ? iO0o0oOoOo0oOoO0o0O != -445997439 ? iO0o0oOoOo0oOoO0o0O != 490544724 ? O0O0o0OoOo0oO0oO0o + 68 : O0O0o0OoOo0oO0oO0o + 242 : ((O0O0o0OoOo0oO0oO0o + 30) & (-2)) + 38 : O0O0o0OoOo0oO0oO0o + 196) & (-2);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0Oo0o0O0o0o0o0O0o2, bArr3);
        byte[] bArr4 = {50, 10, -103, 89, -52, -10};
        switch ((-1419043479) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -2127382282:
                i4 = O0O0o0OoOo0oO0oO0o + 160;
                break;
            case -1419043479:
                i4 = O0O0o0OoOo0oO0oO0o + 68;
                break;
            case 385026000:
                i4 = ((O0O0o0OoOo0oO0oO0o + 178) & (-2)) + 122;
                break;
            case 1007518159:
                i4 = O0O0o0OoOo0oO0oO0o + 6;
                break;
            case 1130902795:
                i4 = O0O0o0OoOo0oO0oO0o + 198;
                break;
            default:
                i4 = O0O0o0OoOo0oO0oO0o + 144;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i4 & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28256, bArr4);
        switch (1071385386 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1327837320:
                i5 = O0O0o0OoOo0oO0oO0o + 210;
                break;
            case -928965619:
                i5 = ((O0O0o0OoOo0oO0oO0o + 14) & (-2)) + 154;
                break;
            case -902303644:
                i5 = ((O0O0o0OoOo0oO0oO0o + 186) & (-2)) + 244;
                break;
            case 1071385386:
                i5 = O0O0o0OoOo0oO0oO0o + 28;
                break;
            case 1557114404:
                i5 = ((O0O0o0OoOo0oO0oO0o + 90) & (-2)) + 248;
                break;
            default:
                i5 = O0O0o0OoOo0oO0oO0o;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i5 & (-2);
        jSONObject.put(strO0o0oO0o0O0O0OoOo0, strOO0o0O0O0o0o0oOo0o);
        StringBuilder sb = new StringBuilder();
        sb.append(o0o0o0oOoO0oOo0OoO);
        JSONObject jSONObject2 = new JSONObject(O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-48, -48, 104, 30, 52, 79, 26, 118, -115, 32, -58, -12, 99, 38, -79, -64, 88, -94, 44, 11, 22, 92}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29556), sb), jSONObject.toString(), oO0O0O0O0oOoO0O0Oo.Oo0Oo0o0O0Oo0O0O0o()).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13469), new byte[]{28, 43, -114, 70, -57, 103, -29, -24})).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14796, new byte[]{-94, 1, -94, 8, -94, 28, -94, 8, -94, 13, -94, 13, -94, 53, -94, 9, -94, 29, -94, 58, -94, 18, -94, 30, -94, 16, -94, 4}));
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            JSONArray jSONArray = jSONObject2.getJSONArray(itKeys.next());
            byte[] bArr5 = new byte[i8];
            // fill-array-data instruction
            bArr5[0] = -61;
            bArr5[1] = 104;
            bArr5[2] = -61;
            bArr5[3] = 110;
            bArr5[4] = -61;
            bArr5[5] = 115;
            String strOO0Oo0o0oO0o0Oo0Oo = this.O0OoO0OoOoOo0oO0oO.oO0Oo0o0oO0o0Oo0Oo(jSONArray.getJSONObject(0).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8336), bArr5)));
            if (TextUtils.isEmpty(strOO0Oo0o0oO0o0Oo0Oo)) {
                int i9 = O0O0o0OoOo0oO0oO0o;
                if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i9, i7, 7, 1, i9) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                    switch ((-1124556289) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                        case -1858632138:
                            i6 = ((O0O0o0OoOo0oO0oO0o + 232) & (-2)) + 102;
                            break;
                        case -1135633005:
                            i6 = O0O0o0OoOo0oO0oO0o + 48;
                            break;
                        case -1124556289:
                            i6 = O0O0o0OoOo0oO0oO0o + 18;
                            break;
                        case 1547866657:
                            i6 = O0O0o0OoOo0oO0oO0o + 108;
                            break;
                        case 1860877075:
                            i6 = O0O0o0OoOo0oO0oO0o + 118;
                            break;
                        default:
                            i6 = O0O0o0OoOo0oO0oO0o + 20;
                            break;
                    }
                    O0O0o0OoOo0oO0oO0o = i6 & (-2);
                }
            } else {
                String strO0oOoO0O0Oo0OoOo0o = oO0O0O0O0oOoO0O0Oo.O0oOoO0O0Oo0OoOo0o(strOO0Oo0o0oO0o0Oo0Oo);
                ArrayList arrayList2 = new ArrayList();
                int i10 = 0;
                while (i10 < jSONArray.length()) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
                    byte[] bArr6 = new byte[i8];
                    // fill-array-data instruction
                    bArr6[0] = 89;
                    bArr6[1] = 51;
                    bArr6[2] = 89;
                    bArr6[3] = 52;
                    bArr6[4] = 89;
                    bArr6[5] = 42;
                    oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o(jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25618, bArr6)), jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17590, new byte[]{43, -100, 43, -116, 43, -99, 43, -100, 43, -97, 43, -122, 43, -104, 43, -113}))));
                    oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19348, new byte[]{122, -15, 122, -16, 122, -21, 122, -6})));
                    oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(strO0oOoO0O0Oo0OoOo0o);
                    oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObject3.getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19624, new byte[]{31, -122, 31, -126, 31, -108, 31, -124, 31, -110, 31, -114, 31, -119, 31, -128})).split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27757, new byte[]{-81, 125}))[0]);
                    oo0o0o0o0oooo0o0oo.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
                    arrayList2.add(oo0o0o0o0oooo0o0oo);
                    i10++;
                    if ((((O0O0o0OoOo0oO0oO0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                        int iO0Oo0o0O0o0o0o0O0o3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1066901559);
                        O0O0o0OoOo0oO0oO0o = (iO0Oo0o0O0o0o0o0O0o3 != -1066901559 ? iO0Oo0o0O0o0o0o0O0o3 != -649581756 ? iO0Oo0o0O0o0o0o0O0o3 != -562867144 ? O0O0o0OoOo0oO0oO0o + 66 : O0O0o0OoOo0oO0oO0o + 18 : ((O0O0o0OoOo0oO0oO0o + 146) & (-2)) + 126 : O0O0o0OoOo0oO0oO0o + 32) & (-2);
                    }
                    i8 = 6;
                }
                if (!arrayList2.isEmpty()) {
                    map.put(strOO0Oo0o0oO0o0Oo0Oo, arrayList2);
                    StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str);
                    sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26347), new byte[]{-86, -95}));
                    sbOO0oO0oOo0oO0oO0Oo.append(this.O0OoO0OoOoOo0oO0oO.Oo0O0O0o0oOoO0o0Oo(strOO0Oo0o0oO0o0Oo0Oo));
                    String string = sbOO0oO0oOo0oO0oO0Oo.toString();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(arrayList2.size());
                    com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo2 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(strOO0Oo0o0oO0o0Oo0Oo, string, strO0oOoO0O0Oo0OoOo0o, O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[0], com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13193), sb2));
                    oo0o0o0o0oooo0o0oo2.O0oOo0OoOo0o0o0o0o();
                    oo0o0o0o0oooo0o0oo2.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
                    arrayList.add(oo0o0o0o0oooo0o0oo2);
                }
                O0O0o0OoOo0oO0oO0o = 38;
                if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31) == 0) {
                    int iOOoO0O0O0o0oOoOoO03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 60388964;
                    O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO03 != 60388964 ? iOOoO0O0O0o0oOoOoO03 != 390464499 ? iOOoO0O0O0o0oOoOoO03 != 1654783852 ? O0O0o0OoOo0oO0oO0o + 66 : ((O0O0o0OoOo0oO0oO0o + 198) & (-2)) + 156 : ((O0O0o0OoOo0oO0oO0o + 206) & (-2)) + 6 : O0O0o0OoOo0oO0oO0o + 150) & (-2);
                }
                i8 = 6;
                i7 = 24;
            }
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }
}
