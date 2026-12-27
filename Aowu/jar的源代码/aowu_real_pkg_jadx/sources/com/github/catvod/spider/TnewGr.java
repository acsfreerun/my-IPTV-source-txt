package com.github.catvod.spider;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import java.nio.charset.Charset;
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
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class TnewGr extends Spider {
    public static int O0oOoOoO0O0O0O0o0O = 1791299330;
    public String O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17164, new byte[]{72, -104, -92, 12, 82, 72, -87, 110, 84, -4, -86, 125, 85, 12, 42, -66, -107, 44, -54, -35, 101, 124, 50, -58, -103, 59, -52, -51, 102, 38, 51, 83, 25, -69, 12, -87, -122, 10, -61, 95});
    public JSONObject O0o0oOoOo0oOoO0o0O = new JSONObject();

    public static ArrayList O0OoO0OoOoOo0oO0oO(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            arrayList.add(new oO0O0O0O0oOoO0O0Oo(jSONObject.getString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8802), new byte[]{7, -49, 7, -42, 7, -35, 7, -26, 7, -48, 7, -35})), jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25273, new byte[]{109, 127, 54, -20, 27, 54, 13, -51, 6, -75})), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15476), new byte[]{39, -88, 39, -80, 39, -71})), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 855, new byte[]{-82, -15, -82, -26, -82, -14, -82, -24, -82, -25, -82, -21}))));
        }
        return arrayList;
    }

    public static JSONObject o0OoO0oO0oOoO0O0oO(String str) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        int i;
        JSONObject jSONObject = new JSONObject(str);
        byte[] bArr = {40, -20, 40, -23, 40, -4, 40, -23};
        switch ((-1691545766) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1691545766:
                i = O0oOoOoO0O0O0O0o0O + 100;
                break;
            case -1250699867:
                i = ((O0oOoOoO0O0O0O0o0O + 66) & (-2)) + 54;
                break;
            case -957274673:
                i = ((O0oOoOoO0O0O0O0o0O + 138) & (-2)) + 56;
                break;
            case 340036809:
                i = ((O0oOoOoO0O0O0O0o0O + 160) & (-2)) + 196;
                break;
            case 2050598305:
            default:
                i = O0oOoOoO0O0O0O0o0O + 142;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25048), bArr);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1107443353;
        O0oOoOoO0O0O0O0o0O = (iO0O0oO0O0oO0O0o0Oo != -757716472 ? iO0O0oO0O0oO0O0o0Oo != -213427063 ? iO0O0oO0O0oO0O0o0Oo != 1107443353 ? O0oOoOoO0O0O0O0o0O + 104 : O0oOoOoO0O0O0O0o0O + 118 : O0oOoOoO0O0O0O0o0O + 200 : O0oOoOoO0O0O0O0o0O + 6) & (-2);
        String string = jSONObject.getString(strOO0o0o0O0O0oOoOo0o);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6298), new byte[]{-113, 59, 71, -28, -93, -32, -47, -117, -24, -64, 116, 42, -70, 117, 93, 44, 46, -28, -105, 20, 75, -112, 37, -119, -110, -126, 73, 67, 36, -3, 18, 104, -119, 89, -60, -48, 98, 127, 49, 111, -104, -26, 76, 28, 38, 21, 19, 84});
        String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28800), new byte[]{105, 54, 105, 50, 105, 54, 105, 50, 105, 59, 105, 59, 105, 59, 105, 59});
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 468681242;
        O0oOoOoO0O0O0O0o0O = (iO0Oo0o0O0o0o0o0O0o != 468681242 ? iO0Oo0o0O0o0o0o0O0o != 866517250 ? O0oOoOoO0O0O0O0o0O + 190 : O0oOoOoO0O0O0O0o0O + 120 : O0oOoOoO0O0O0O0o0O + 202) & (-2);
        byte[] bArrDecode = Base64.decode(string, 2);
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = strOO0o0O0O0o0o0oOo0o.getBytes(charset);
        byte[] bytes2 = strOO0o0o0O0O0oOoOo0o2.getBytes(charset);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9214), new byte[]{36, 42, 36, 42, 36, 40});
        String strOO0o0o0O0O0oOoOo0o3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12411), new byte[]{35, -62, 35, -61, 35, -43, 35, -29, 35, -30, 35, -29});
        StringBuilder sb = new StringBuilder();
        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9222, new byte[]{-15, 86, 120, -52, 60, 23, -98, 71, -49, 117, -25, -19, -13, -21}));
        sb.append(strO0o0oO0o0O0O0OoOo0);
        String strOO0o0o0O0O0oOoOo0o4 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-113, 72, -57, -29, 99, -110, 49, -81, -104, -91, 76, 78, -90, 109, 83, 127, 41, -21, -108, -93, 74, 10, 37, 95, 18, -1}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18993), sb);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, strOO0o0o0O0O0oOoOo0o3);
        Cipher cipher = Cipher.getInstance(strOO0o0o0O0O0oOoOo0o4);
        if (strOO0o0o0O0O0oOoOo0o4.toUpperCase().contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28985, new byte[]{-28, -9, -14, 41, -7, 117, 124, -39, 62, 98}))) {
            cipher.init(2, secretKeySpec);
        } else {
            cipher.init(2, secretKeySpec, new IvParameterSpec(bytes2));
        }
        return new JSONObject(new String(cipher.doFinal(bArrDecode), charset));
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25620), new byte[]{-69, 44, -35, -43, -18, -90, -9, 14, -5, -22, -3, -86, -2, -124, 127, 18}), str);
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30840), new byte[]{-47, 6, 104, -38, -76, 58, -38, 75}), str2);
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3734), new byte[]{-39, 55, -39, 63, -39, 55, -39, 63, -39, 43, -39, 54}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1175), new byte[]{-43, 126, -43, 125}));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3647, new byte[]{115, -111, 115, -125, 115, -105, 115, -110}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23, new byte[]{45, -91, 45, -73, 45, -93, 45, -90}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18993), new byte[]{-122, 31, 71, -98})));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30004, new byte[]{30, 110, 30, 109, 30, 123, 30, 107}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8294), new byte[]{13, -38, 13, -40, 13, -51, 13, -36}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26118, new byte[]{56, 113, -7, -16})));
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17127, new byte[]{-107, -111, -107, -116, -107, -102, -107, -101, -107, -116}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11670, new byte[]{101, -68, -78, -101, -39, 16, 108, -33, 54, 47}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8532, new byte[]{70, -66, -32, 50})));
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30471), new byte[]{-89, -72, -45, -123, -23, -111, -12, -118}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15900), new byte[]{-11, -51, -11, -48, -11, -41, -11, -59}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20590, new byte[]{-34, 117, 31, -12})));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JSONObject jSONObjectO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{-118, 108, -118, 35, -118, 49, -118, 41, -118, 104, -118, 36, -118, 41, -118, 43, -118, 40, -118, 33, -118, 102, -118, 43, -118, 46, -118, 58, -118, 40, -118, 43, -118, 60, -118, 32, -118, 40}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4532), sb), oOo0Oo0oO0Oo0O0Oo0(), map2).o0OoO0oO0oOoO0O0oO());
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.Oo0O0o0oO0o0oOoOo0(O0OoO0OoOoOo0oO0oO(jSONObjectO0OoO0oO0oOoO0O0oO.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13384, new byte[]{55, 87, -101, -9, 77, -70, 38, -111, 19, 30, -119, -51}))));
        o0oOoOoO0O0O0O0o0O.o0o0o0OoOo0o0oO0oO(Integer.parseInt(str2), 0, 0, 0);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String detailContent(List<String> list) throws JSONException {
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JSONObject jSONObject = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{118, 36, 59, 100, 29, -14, 14, -88, -121, 79, -61, -58, -31, -73, -16, -120, -8, 89, 124, 82, -66, 115, -33, 104, 111, -24}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27813, sb), oOo0Oo0oO0Oo0O0Oo0(), Collections.singletonMap(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14635), new byte[]{-118, -78, -118, -85, -118, -96, -118, -101, -118, -83, -118, -96}), list.get(0))).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8252), new byte[]{-79, -107, -79, -126, -79, -108, -79, -110, -79, -117, -79, -109}));
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.oO0O0O0O0oOoO0O0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20654, new byte[]{21, -25, 21, -14, 21, -12, 21, -32})));
        oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20271), new byte[]{-12, 77, -12, 79, -12, 88, -12, 67, -12, 94})));
        oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26928, new byte[]{97, -96, -80, -117, -40, 3, 108, 93, 54, 127, 27, 122, 13, -24, 6, -79})));
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23305), new byte[]{-74, 4, -74, 2, -74, 27, -74, 28, -74, 6})).trim());
        oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4350, new byte[]{-11, 58, -11, 38, -11, 34, -11, 49})));
        oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30162), new byte[]{48, -57, 48, -44, 48, -61, 48, -57})));
        oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6346, new byte[]{-107, 20, -107, 4, -107, 8, -107, 21, -107, 2})));
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2434), new byte[]{-97, -111, -49, -97, -25, -113, 115, -96, 57, -109, 28, -106, 14, 12, 7, 75}));
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3368), new byte[]{-69, -35, -35, -70, 110, -114, 55, 42, -101, -45, 77, -71}), list.get(0));
            jSONObject3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27977, new byte[]{26, -107, -115, 26}), jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22043), new byte[]{-97, 12, -97, 0})));
            jSONObject3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24173, new byte[]{39, 62, -109, -63, -55, -69, 100, -121, -78, 16, -39, 89, 108, -23, -74, 39, 91, 72, -83, -3}), jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25496), new byte[]{-86, -81, -86, -93, -86, -96, -86, -96, -86, -87, -86, -81, -86, -72, -86, -91, -86, -93, -86, -94})));
            String strO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(jSONObject3.toString().getBytes());
            o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo0 = new o0o0oO0o0O0O0OoOo0();
            o0o0oo0o0o0o0oooo0.o0OoO0oO0oOoO0O0oO = jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23379, new byte[]{-2, 66, -2, 94, -2, 64, -2, 89, -2, 87}));
            o0o0oo0o0o0o0oooo0.oOo0Oo0oO0Oo0O0Oo0 = strO0o0o0oOoO0oOo0OoO;
            arrayList.add(o0o0oo0o0o0o0oooo0);
            i++;
            int i2 = O0oOoOoO0O0O0O0o0O;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i2, 48, 7, 1, i2) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1620175526;
                O0oOoOoO0O0O0O0o0O = (iO0Oo0o0O0o0o0o0O0o != -1930254810 ? iO0Oo0o0O0o0o0o0O0o != 1620175526 ? O0oOoOoO0O0O0O0o0O + 20 : O0oOoOoO0O0O0O0o0O + 98 : O0oOoOoO0O0O0O0o0O + 198) & (-2);
            }
        }
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new oOoO0O0O0o0oOoOoO0(0);
        oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14496), new byte[]{-76, -123, -75, 46, -81, 97, -97, -51}), arrayList);
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0();
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0);
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) throws JSONException {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JSONArray jSONArray = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{15, 76, 15, 3, 15, 17, 15, 9, 15, 72, 15, 4, 15, 9, 15, 11, 15, 8, 15, 1, 15, 70, 15, 11, 15, 14, 15, 26, 15, 8, 15, 11, 15, 28, 15, 0, 15, 8, 15, 47, 15, 3, 15, 15, 15, 5, 15, 17}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31301), sb), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15429), new byte[0]), oOo0Oo0oO0Oo0O0Oo0()).o0OoO0oO0oOoO0O0oO()).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17429, new byte[]{82, 9, -87, 88, 84, -19, 42, 58, -107, 75, -54, -25}));
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = 0;
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            int i3 = 16;
            String string = jSONObject.getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26465), new byte[]{90, 9, 90, 5, 90, 15, 90, 27, 90, 38, 90, 8, 90, 18, 90, 30}));
            int i4 = 18;
            arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(string, jSONObject.getString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15483, new byte[]{-45, -21, -45, -26, -45, -17, -45, -6, -45, -64, -45, -15, -45, -2, -45, -14, -45, -6})), null));
            ArrayList arrayList2 = new ArrayList();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                byte[] bArr = new byte[i3];
                // fill-array-data instruction
                bArr[0] = -20;
                bArr[1] = 35;
                bArr[2] = 118;
                bArr[3] = 82;
                bArr[4] = -69;
                bArr[5] = 101;
                bArr[6] = 93;
                bArr[7] = -17;
                bArr[8] = -82;
                bArr[9] = -102;
                bArr[10] = 87;
                bArr[11] = 18;
                bArr[12] = -85;
                bArr[13] = -40;
                bArr[14] = 85;
                bArr[15] = -68;
                if (!com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30773, bArr).equals(next)) {
                    byte[] bArr2 = new byte[i4];
                    // fill-array-data instruction
                    bArr2[0] = -81;
                    bArr2[1] = 35;
                    bArr2[2] = 87;
                    bArr2[3] = -46;
                    bArr2[4] = -85;
                    bArr2[5] = -91;
                    bArr2[6] = 85;
                    bArr2[7] = -113;
                    bArr2[8] = 42;
                    bArr2[9] = -86;
                    bArr2[10] = -107;
                    bArr2[11] = 20;
                    bArr2[12] = 74;
                    bArr2[13] = -36;
                    bArr2[14] = 37;
                    bArr2[15] = 51;
                    bArr2[16] = 18;
                    bArr2[17] = -54;
                    if (!com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24582), bArr2).equals(next)) {
                        if (strOptString.isEmpty()) {
                            int i5 = O0oOoOoO0O0O0O0o0O;
                            if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i5, 118, 7, 1, i5) == 0) {
                                int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 508450990;
                                if (iO0O0oO0O0oO0O0o0Oo != 508450990) {
                                    i = (iO0O0oO0O0oO0O0o0Oo != 2108545127 ? O0oOoOoO0O0O0O0o0O : (O0oOoOoO0O0O0O0o0O + 44) & (-2)) + 116;
                                } else {
                                    i = O0oOoOoO0O0O0O0o0O + 160;
                                }
                                O0oOoOoO0O0O0O0o0O = i & (-2);
                            }
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            String[] strArrSplit = strOptString.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7894), new byte[]{83, 88}));
                            int length = strArrSplit.length;
                            int i6 = 0;
                            while (i6 < length) {
                                String str = strArrSplit[i6];
                                JSONArray jSONArray2 = jSONArray;
                                if (!str.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20549), new byte[]{110, 16, -81, -112}))) {
                                    arrayList3.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(str));
                                }
                                i6++;
                                jSONArray = jSONArray2;
                            }
                            JSONArray jSONArray3 = jSONArray;
                            O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(next, next, arrayList3, arrayList2);
                            int i7 = O0oOoOoO0O0O0O0o0O;
                            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i7, 62, 7, 1, i7) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                                int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2006073927;
                                O0oOoOoO0O0O0O0o0O = (iO0Oo0o0O0o0o0o0O0o != -1058668088 ? iO0Oo0o0O0o0o0o0O0o != 2006073927 ? O0oOoOoO0O0O0O0o0O + 178 : O0oOoOoO0O0O0O0o0O + 24 : ((O0oOoOoO0O0O0O0o0O + 82) & (-2)) + 58) & (-2);
                            }
                            jSONArray = jSONArray3;
                            i3 = 16;
                            i4 = 18;
                        }
                    }
                }
            }
            JSONArray jSONArray4 = jSONArray;
            linkedHashMap.put(string, arrayList2);
            i2++;
            if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 653642329;
                O0oOoOoO0O0O0O0o0O = (iO0o0o0oOoO0oOo0OoO != -1276160316 ? iO0o0o0oOoO0oOo0OoO != 653642329 ? iO0o0o0oOoO0oOo0OoO != 1288078327 ? O0oOoOoO0O0O0O0o0O + 144 : O0oOoOoO0O0O0O0o0O + 8 : O0oOoOoO0O0O0O0o0O + 142 : O0oOoOoO0O0O0O0o0O + 174) & (-2);
            }
            jSONArray = jSONArray4;
        }
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(arrayList, linkedHashMap);
    }

    public String homeVideoContent() throws JSONException {
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        String strOptString = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{-92, -109, -92, -36, -92, -50, -92, -42, -92, -105, -92, -41, -92, -37, -92, -51, -92, -101, -92, -39, -92, -33, -92, -60, -92, -60}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11066), sb), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16828), new byte[0]), oOo0Oo0oO0Oo0O0Oo0()).o0OoO0oO0oOoO0O0oO()).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25333), new byte[]{-33, 95, 111, -13, -73, -72, 91, -112, -83, -98, -42, -115})).getJSONObject(0).optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6236, new byte[]{-71, -98, -71, -111, -71, -122, -71, -81, -71, -103, -71, -108}));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.O0OoO0OoOoOo0oO0oO);
        JSONArray jSONArray = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{92, 125, 92, 51, 92, 34, 92, 59, 92, 125, 92, 60, 92, 51, 92, 36, 92, 125, 92, 59, 92, 60, 92, 54, 92, 55, 92, 42}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27924, sb2), oOo0Oo0oO0Oo0O0Oo0(), Collections.singletonMap(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31365), new byte[]{-107, -125, -107, -116, -107, -101, -107, -78, -107, -124, -107, -119}), strOptString)).o0OoO0oO0oOoO0O0oO()).getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26213), new byte[]{83, 9, 83, 31, 83, 10, 83, 13, 83, 19, 83, 10}));
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6534), new byte[]{-109, -102, -55, -121, -28, -105, -14, 34, 121, 80, -68, -2, -34, 34, -17, 66})).contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13764, new byte[]{-50, -111, -38, -48}))) {
                return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(jSONObject.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30531), new byte[]{14, 29, 14, 18, 14, 18, 14, 31, 14, 16, 14, 37, 14, 21, 14, 17, 14, 4, 14, 2})).getJSONObject(0).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10146), new byte[]{-126, 4, -126, 29, -126, 22, -126, 45, -126, 30, -126, 27, -126, 1, -126, 6}))));
            }
            i++;
            int i2 = O0oOoOoO0O0O0O0o0O;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i2, 68, 7, 1, i2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1689329423);
                O0oOoOoO0O0O0O0o0O = (iO0o0o0oOoO0oOo0OoO != -1689329423 ? iO0o0o0oOoO0oOo0OoO != -1352900562 ? iO0o0o0oOoO0oOo0OoO != -270353875 ? O0oOoOoO0O0O0O0o0O + 38 : O0oOoOoO0O0O0O0o0O + 80 : O0oOoOoO0O0O0O0o0O + 106 : O0oOoOoO0O0O0O0o0O + 44) & (-2);
            }
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24069, new byte[0]);
    }

    public void init(Context context, String str) throws JSONException {
        int i;
        int i2;
        int i3;
        super.init(context, str);
        JSONObject jSONObject = new JSONObject(new String(MyCrypto.extDe(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str))));
        this.O0o0oOoOo0oOoO0o0O = jSONObject;
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4756), new byte[]{-45, 66, -45, 69, -45, 89, -45, 94})).split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-233), new byte[]{45, 22})));
        switch ((-1760594841) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1760594841:
                i = O0oOoOoO0O0O0O0o0O + 174;
                break;
            case -1342164537:
                i = O0oOoOoO0O0O0O0o0O + 34;
                break;
            case -1052692425:
                i = O0oOoOoO0O0O0O0o0O + 50;
                break;
            case -594761551:
                i = O0oOoOoO0O0O0O0o0O + 114;
                break;
            case 1205992539:
                i = O0oOoOoO0O0O0O0o0O + 238;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 164;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18955), new byte[]{-71, 45, -71, 99, -71, 114, -71, 107, -71, 45, -71, 119, -71, 113, -71, 103, -71, 112, -71, 45, -71, 107, -71, 108, -71, 107, -71, 118});
        switch (1293740938 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1209202930:
                i2 = ((O0oOoOoO0O0O0O0o0O + 166) & (-2)) + 200;
                break;
            case 424409479:
                i2 = ((O0oOoOoO0O0O0O0o0O + 72) & (-2)) + 14;
                break;
            case 492353853:
                i2 = ((O0oOoOoO0O0O0O0o0O + 30) & (-2)) + 50;
                break;
            case 873383059:
                i2 = ((O0oOoOoO0O0O0O0o0O + 248) & (-2)) + 130;
                break;
            case 1293740938:
                i2 = O0oOoOoO0O0O0O0o0O + 128;
                break;
            default:
                i2 = O0oOoOoO0O0O0O0o0O + 218;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i2 & (-2);
        sb.append(strOO0o0o0O0O0oOoOo0o);
        String string = sb.toString();
        HashMap map = new HashMap();
        switch ((-52260725) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -247820264:
                i3 = ((O0oOoOoO0O0O0O0o0O + 196) & (-2)) + 96;
                break;
            case -189627001:
                i3 = ((O0oOoOoO0O0O0O0o0O + 4) & (-2)) + 102;
                break;
            case -52260725:
                i3 = O0oOoOoO0O0O0O0o0O + 104;
                break;
            case 1406949739:
                i3 = O0oOoOoO0O0O0O0o0O + 116;
                break;
            case 1498136373:
                i3 = ((O0oOoOoO0O0O0O0o0O + 68) & (-2)) + 196;
                break;
            default:
                i3 = O0oOoOoO0O0O0O0o0O + 236;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i3 & (-2);
        HashMap mapOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0();
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1533127029);
        O0oOoOoO0O0O0O0o0O = (iOOoO0O0O0o0oOoOoO0 != -1533127029 ? iOOoO0O0O0o0oOoOoO0 != -949563640 ? O0oOoOoO0O0O0O0o0O + 46 : O0oOoOoO0O0O0O0o0O + 128 : O0oOoOoO0O0O0O0o0O + 230) & (-2);
        JSONObject jSONObject2 = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(string, mapOOo0Oo0oO0Oo0O0Oo0, map).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15435), new byte[]{78, 94, -89, 115, -45, -8, 105, -80, 52, -114, -102, 5})).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12904, new byte[]{-5, -27, -5, -29, -5, -11, -5, -30, -5, -49, -5, -7, -5, -2, -5, -10, -5, -1}));
        this.O0o0oOoOo0oOoO0o0O.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2838, new byte[]{62, -1, 62, -12, 62, -3, 62, -14, 62, -14, 62, -7, 62, -16}), jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17106), new byte[]{7, -85, 7, -96, 7, -87, 7, -90, 7, -90, 7, -83, 7, -92})));
        this.O0o0oOoOo0oOoO0o0O.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-726), new byte[]{85, 98, 85, 114, 85, 113, 85, 95, 85, 110, 85, 98}), jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20681), new byte[]{61, -37, 61, -53, 61, -56, 61, -26, 61, -41, 61, -37})));
        this.O0o0oOoOo0oOoO0o0O.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27357, new byte[]{-45, -81, -45, -75, -45, -78, -45, -67, -45, -79}), jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20605, new byte[]{48, 47, 24, 66, 12, 125, -122, 110, 67, 107})));
    }

    public final HashMap oOo0Oo0oO0Oo0O0Oo0() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        switch ((-1166529681) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1697267604:
                i = O0oOoOoO0O0O0O0o0O + 184;
                break;
            case -1558140263:
                i = ((O0oOoOoO0O0O0O0o0O + 156) & (-2)) + 250;
                break;
            case -1166529681:
                i = O0oOoOoO0O0O0O0o0O + 52;
                break;
            case 550329073:
                i = O0oOoOoO0O0O0O0o0O + 92;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 42;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14927), new byte[]{91, -68, 91, -101, 91, -114, 91, -104, 91, -64, 91, -83, 91, -120, 91, -117, 91, -113, 91, -108}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10643, new byte[]{22, 29, 22, 50, 22, 56, 22, 46, 22, 51, 22, 53, 22, 56}));
        byte[] bArr = {-1, 85, -1, 121, -1, 120, -1, 98, -1, 115, -1, 120, -1, 98, -1, 59, -1, 66, -1, 111, -1, 102, -1, 115};
        switch (1606755101 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1382317320:
                i2 = O0oOoOoO0O0O0O0o0O + 48;
                i3 = (i2 & (-2)) + 16;
                break;
            case -1323068255:
                i3 = ((O0oOoOoO0O0O0O0o0O + 252) & (-2)) + 180;
                break;
            case -197022787:
                i2 = O0oOoOoO0O0O0O0o0O + 186;
                i3 = (i2 & (-2)) + 16;
                break;
            case 204704095:
                i3 = O0oOoOoO0O0O0O0o0O + 196;
                break;
            case 1606755101:
                i3 = O0oOoOoO0O0O0O0o0O + 192;
                break;
            default:
                i3 = O0oOoOoO0O0O0O0o0O + 206;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i3 & (-2);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12523;
        switch ((-1661358562) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1661358562:
                i4 = O0oOoOoO0O0O0O0o0O + 90;
                break;
            case -1053029818:
                i4 = ((O0oOoOoO0O0O0O0o0O + 98) & (-2)) + 134;
                break;
            case 76611807:
                i4 = O0oOoOoO0O0O0O0o0O + 136;
                break;
            case 1165321448:
                i4 = ((O0oOoOoO0O0O0O0o0O + 66) & (-2)) + 182;
                break;
            case 1725729366:
                i4 = ((O0oOoOoO0O0O0O0o0O + 90) & (-2)) + 62;
                break;
            default:
                i4 = O0oOoOoO0O0O0O0o0O + 92;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i4 & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0O0oO0O0oO0O0o0Oo, bArr);
        byte[] bArr2 = {68, 17, -94, 72, 81, 108, 40, -30, 20, 46, 10, 64, 5, 112, -126, -4, -63, 45, -32, -51, -16, 63, -8, 7, 124, 108, -66, 39, -33, 114, 111, -11, 55, -74, -101, -51, -51, -106, -26, -105, 115, 14, -71, -45, -36, -14, -18, 26, 119, 69, -69, -9, 93, -88, -82, -120, 87, 16, 43, -42, -107, -72, 74, -117, -91, 19};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8912);
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1148793665);
        O0oOoOoO0O0O0O0o0O = (iO0Oo0o0O0o0o0o0O0o != -1148793665 ? iO0Oo0o0O0o0o0o0O0o != 759571981 ? O0oOoOoO0O0O0O0o0O + 208 : ((O0oOoOoO0O0O0O0o0O + 94) & (-2)) + 102 : O0oOoOoO0O0O0O0o0O + 14) & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iOOoO0O0O0o0oOoOoO0, bArr2);
        switch (1950531153 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1725546793:
                i5 = O0oOoOoO0O0O0O0o0O + 64;
                break;
            case 784897195:
                i5 = ((O0oOoOoO0O0O0O0o0O + 124) & (-2)) + 184;
                break;
            case 1274429200:
                i5 = ((O0oOoOoO0O0O0O0o0O + 160) & (-2)) + 178;
                break;
            case 1950531153:
                i5 = O0oOoOoO0O0O0O0o0O + 82;
                break;
            default:
                i5 = O0oOoOoO0O0O0O0o0O + 200;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i5 & (-2);
        map.put(strOO0o0o0O0O0oOoOo0o, strOO0o0O0O0o0o0oOo0o);
        String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24983, new byte[]{86, -101, 86, -85, 86, -70, 86, -83, 86, -83, 86, -90, 86, -27, 86, -97, 86, -95, 86, -84, 86, -68, 86, -96});
        byte[] bArr3 = {31, 103, 31, 102, 31, 110, 31, 102};
        int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31294;
        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1063366749;
        O0oOoOoO0O0O0O0o0O = (iO0Oo0o0O0o0o0o0O0o2 != 1063366749 ? iO0Oo0o0O0o0o0o0O0o2 != 1487724428 ? iO0Oo0o0O0o0o0o0O0o2 != 1625492013 ? O0oOoOoO0O0O0O0o0O + 216 : ((O0oOoOoO0O0O0O0o0O + 212) & (-2)) + 68 : ((O0oOoOoO0O0O0O0o0O + 178) & (-2)) + 226 : O0oOoOoO0O0O0O0o0O + 170) & (-2);
        String strOO0o0o0O0O0oOoOo0o3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iOOoO0O0O0o0oOoOoO02, bArr3);
        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1576813901;
        O0oOoOoO0O0O0O0o0O = (iO0O0oO0O0oO0O0o0Oo2 != -850504222 ? iO0O0oO0O0oO0O0o0Oo2 != 1576813901 ? O0oOoOoO0O0O0O0o0O + 28 : O0oOoOoO0O0O0O0o0O + 136 : ((O0oOoOoO0O0O0O0o0O + 182) & (-2)) + 56) & (-2);
        map.put(strOO0o0o0O0O0oOoOo0o2, strOO0o0o0O0O0oOoOo0o3);
        byte[] bArr4 = {99, 67, 99, 96, 99, 110, 99, 32, 99, 71, 99, 109, 99, 122};
        switch (597639249 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1959708570:
                i6 = O0oOoOoO0O0O0O0o0O + 62;
                break;
            case -390997875:
                i6 = ((O0oOoOoO0O0O0O0o0O + 192) & (-2)) + 46;
                break;
            case 29990048:
                i6 = ((O0oOoOoO0O0O0O0o0O + 58) & (-2)) + 146;
                break;
            case 465735749:
                i6 = O0oOoOoO0O0O0O0o0O + 228;
                break;
            case 597639249:
                i6 = O0oOoOoO0O0O0O0o0O + 222;
                break;
            default:
                i6 = O0oOoOoO0O0O0O0o0O + 26;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i6 & (-2);
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14508, bArr4), Build.MANUFACTURER);
        switch ((-567628377) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -2104641505:
                i7 = ((O0oOoOoO0O0O0O0o0O + 68) & (-2)) + 128;
                break;
            case -567628377:
                i7 = O0oOoOoO0O0O0O0o0O + 166;
                break;
            case -249764411:
                i7 = O0oOoOoO0O0O0O0o0O + 160;
                break;
            case -112277703:
                i7 = ((O0oOoOoO0O0O0O0o0O + 100) & (-2)) + 98;
                break;
            default:
                i7 = O0oOoOoO0O0O0O0o0O + 82;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i7 & (-2);
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7546, new byte[]{-111, -27, 72, -72, -92, 0, -46, 84, -23, 124, 116, -2, 58, 53, -99, 70, 78, -23}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6540), new byte[]{-99, -40}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13360), new byte[]{-105, -39, -105, -6, -105, -12, -105, -70, -105, -35, -105, -2, -105, -10, -105, -10, -105, -16}), Build.MODEL);
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32612, new byte[]{-76, 26, -76, 49, -76, 56, -76, 103, -76, 31, -76, 41, -76, 35, -76, 43, -76, 32, -76, 51, -76, 38}), Build.VERSION.RELEASE);
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24933, new byte[]{-78, 109, -78, 94, -78, 73, -78, 72, -78, 82, -78, 84, -78, 85, -78, 22, -78, 120, -78, 84, -78, 95, -78, 94}), this.O0o0oOoOo0oOoO0o0O.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20546, new byte[]{-51, 8, -51, 27, -51, 12, -51, 13, -51, 23, -51, 17, -51, 16})));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14314), new byte[]{2, 73, 2, 99, 2, 105, 2, 55, 2, 74, 2, 118, 2, 123, 2, 110, 2, 124, 2, 117, 2, 104, 2, 119}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15620), new byte[]{-58, -21, -58, -59, -58, -52, -58, -37, -58, -63, -58, -58, -58, -56}));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13860), new byte[]{-105, -128, -105, -80, -105, -95, -105, -74, -105, -74, -105, -67, -105, -2, -105, -101, -105, -74, -105, -70, -105, -76, -105, -69, -105, -89}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16983), new byte[]{19, 51, 19, 52, 19, 51, 19, 50}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12238, new byte[]{-80, 6, -80, 38, -80, 54, -80, 40, -80, 37, -80, 34, -80, 105, -80, 12, -80, 46}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17823, new byte[]{98, -53, 98, -3, 98, -6, 98, -91, 98, -36, 98, -31, 98, -27, 98, -19}), String.valueOf(System.currentTimeMillis()));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32091), new byte[]{46, 127, 46, 84, 46, 93, 46, 82, 46, 82, 46, 89, 46, 80}), this.O0o0oOoOo0oOoO0o0O.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10089), new byte[]{10, -106, 10, -100, 10, -106, 10, -104, 10, -97, 10, -107, 10, -97}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20995), new byte[]{-85, 23, -85, 21, -85, 30, -85, 15, -85, 4, -85, 30})));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24141, new byte[]{-57, 86, -57, 76, -57, 75, -57, 68, -57, 72}), this.O0o0oOoOo0oOoO0o0O.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1074), new byte[]{-127, -47, -127, -54, -127, -50, -127, -64, -127, -53})));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13036), new byte[]{3, 115, 3, 98, 3, 98, 3, 123, 3, 118}), this.O0o0oOoOo0oOoO0o0O.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22968, new byte[]{48, -10, 48, -25, 48, -25, 48, -56, 48, -2, 48, -13}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25538), new byte[]{6, -29, 6, -11, 6, -12, 6, -3, 6, -14, 6, -1, 6, -12, 6, -3})));
        return map;
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(str2));
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13366, new byte[]{65, -70, 65, -72}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17404), new byte[]{64, -69}));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1519, new byte[]{-120, -79, 68, 12, 34, 85, 17, 71, -120, -31, 68, 39, -94, 83, 81, 78, -88, -31, -44, 32}), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26099), new byte[]{124, -125, 124, -113})));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23538), new byte[]{94, -84, 94, -75, 94, -66, 94, -123, 94, -77, 94, -66}), jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9293), new byte[]{91, -18, 91, -9, 91, -4, 91, -57, 91, -15, 91, -4})));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5202, new byte[]{-67, 107, -34, -21, -17, 46, 119, -51, 59, -75, 29, -117, 14, -128, 7, 19, 3, -46, 1, -80}), jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20471), new byte[]{68, -106, 68, -102, 68, -103, 68, -103, 68, -112, 68, -106, 68, -127, 68, -100, 68, -102, 68, -101})));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JSONObject jSONObject2 = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{74, 27, 37, 123, -110, -3, -55, 47, -28, -116, 114, 39, -71, 71, 92, -16, -82, 101, -41, 85, -21, -2, 117, -88, 58, -99, 29, 45, -114, -52, -57, 46, 99, -62}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29931), sb), oOo0Oo0oO0Oo0O0Oo0(), map).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23855), new byte[]{-4, 53, -4, 35, -4, 54, -4, 49, -4, 47, -4, 54}));
        String strOptString = jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14100, new byte[]{28, -33, 28, -57, 28, -49, 28, -11, 28, -40, 28, -34, 28, -61}));
        if (strOptString.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7268), new byte[]{61, -23, 61, -86, 61, -73, 61, -13}))) {
            O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
            o0oOoOoO0O0O0O0o0O.o0OoOoOo0O0OoOoOo0(0);
            o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(strOptString);
            o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(Collections.singletonMap(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4497), new byte[]{-42, 122, -42, 92, -42, 74, -42, 93, -42, 2, -42, 110, -42, 72, -42, 74, -42, 65, -42, 91}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2067, new byte[]{55, -46, 55, -16, 55, -27, 55, -10})));
            return o0oOoOoO0O0O0O0o0O.toString();
        }
        String strOptString2 = jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-286), new byte[]{-58, -81, -58, -90}));
        Uri uri = Uri.parse(strOptString);
        String str3 = uri.getScheme() + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30854, new byte[]{95, 52, 47, -88, 23, -20}) + uri.getHost();
        String path = uri.getPath();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4257), new byte[]{-83, 54, -83, 60, -83, 61, -83, 48, -83, 63, -83, 57}), str3);
        jSONObject3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14832), new byte[]{-23, -117, -12, -100, 122, 10, -67, 87}), path);
        jSONObject3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10879), new byte[]{43, -102, 43, -109}), strOptString2);
        jSONObject3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 479, new byte[]{-68, 98, -68, 106, -68, 56}), this.O0o0oOoOo0oOoO0o0O.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-640), new byte[]{27, -118, 27, -125, 27, -46})));
        jSONObject3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12930), new byte[]{-126, 51, 65, 90, 32, -31, -112, 45}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1964, new byte[]{70, 17, 70, 82, 70, 12, 70, 74, 70, 7}));
        String str4 = Proxy.getProxyUrlDo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17436, new byte[]{101, 79, 101, 122, 101, 88, 101, 112, 101, 112})) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19075, new byte[]{67, 24, -95, -17, -48, -85, -24, 6, -12, 71, 122, 120, 61, 49}) + Base64.encodeToString(jSONObject3.toString().getBytes(), 10);
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O2 = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O2.o0OoOoOo0O0OoOoOo0(0);
        o0oOoOoO0O0O0O0o0O2.o0o0o0O0O0OoO0oOo0(str4);
        o0oOoOoO0O0O0O0o0O2.oO0o0O0O0o0o0oOo0o(Collections.singletonMap(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3389, new byte[]{110, -18, 110, -56, 110, -34, 110, -55, 110, -106, 110, -6, 110, -36, 110, -34, 110, -43, 110, -49}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15606, new byte[]{-45, 17, -45, 50, -45, 36, -45, 54})));
        return o0oOoOoO0O0O0O0o0O2.toString();
    }

    public String searchContent(String str, boolean z, String str2) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8159), new byte[]{68, 22, 68, 10}), str);
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1968), new byte[]{54, -107, -101, 28}), str2);
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14546, new byte[]{-85, 16, 85, -53, -86, -87, 85, 9, -86, -23, 85, 43, 42, -60, 21, 50}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15212, new byte[]{-6, -74}));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JSONObject jSONObjectO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{120, -21, 120, -91, 120, -76, 120, -83, 120, -21, 120, -73, 120, -95, 120, -91, 120, -74, 120, -89, 120, -84, 120, -21, 120, -74, 120, -95, 120, -73, 120, -79, 120, -88, 120, -80}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28551, sb), oOo0Oo0oO0Oo0O0Oo0(), map).o0OoO0oO0oOoO0O0oO());
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.Oo0O0o0oO0o0oOoOo0(O0OoO0OoOoOo0oO0oO(jSONObjectO0OoO0oO0oOoO0O0oO.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17281), new byte[]{-69, -60, 93, -66, 46, -98, 23, 3, 11, -41, -123, -87}))));
        o0oOoOoO0O0O0O0o0O.o0o0o0OoOo0o0oO0oO(Integer.parseInt(str2), 0, 0, 0);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        return searchContent(str, z, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29126), new byte[]{-25, -105}));
    }
}
