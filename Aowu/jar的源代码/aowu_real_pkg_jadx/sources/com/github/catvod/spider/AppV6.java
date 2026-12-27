package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class AppV6 extends Spider {
    public static int O0O0o0OoOo0oO0oO0o = 920932048;
    public String O0o0oOoOo0oOoO0o0O;
    public JSONObject O0OoO0OoOoOo0oO0oO = new JSONObject();
    public final HashMap O0oOoOoO0O0O0O0o0O = new HashMap();
    public final HashMap o0o0o0oOoO0oOo0OoO = new HashMap();

    public static Key O0OoO0OoOoOo0oO0oO(String str, boolean z) throws NoSuchAlgorithmException {
        int i;
        int i2;
        byte[] bArrDecode = Base64.decode(str, 0);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 813324376;
        O0O0o0OoOo0oO0oO0o = (iO0O0oO0O0oO0O0o0Oo != 813324376 ? iO0O0oO0O0oO0O0o0Oo != 897215242 ? iO0O0oO0O0oO0O0o0Oo != 2127229607 ? O0O0o0OoOo0oO0oO0o + 166 : ((O0O0o0OoOo0oO0oO0o + 140) & (-2)) + 140 : ((O0O0o0OoOo0oO0oO0o + 168) & (-2)) + 242 : O0O0o0OoOo0oO0oO0o + 102) & (-2);
        byte[] bArr = {-85, -119, 85, -66, 42, -73};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3019;
        int iO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 188410621;
        O0O0o0OoOo0oO0oO0o = (iO0O0o0OoOo0oO0oO0o != -1437263243 ? iO0O0o0OoOo0oO0oO0o != -149353047 ? iO0O0o0OoOo0oO0oO0o != 188410621 ? O0O0o0OoOo0oO0oO0o + 118 : O0O0o0OoOo0oO0oO0o + 54 : O0O0o0OoOo0oO0oO0o + 242 : O0O0o0OoOo0oO0oO0o + 136) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iOOoO0O0O0o0oOoOoO0, bArr);
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1881568974);
        O0O0o0OoOo0oO0oO0o = (iO0o0o0oOoO0oOo0OoO != -1881568974 ? iO0o0o0oOoO0oOo0OoO != -703621416 ? O0O0o0OoOo0oO0oO0o + 198 : ((O0O0o0OoOo0oO0oO0o + 152) & (-2)) + 250 : O0O0o0OoOo0oO0oO0o + 244) & (-2);
        KeyFactory keyFactory = KeyFactory.getInstance(strOO0o0o0O0O0oOoOo0o);
        if (!z) {
            return keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecode));
        }
        X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(bArrDecode);
        switch ((-429533137) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1182741989:
                i = ((O0O0o0OoOo0oO0oO0o + 130) & (-2)) + 72;
                break;
            case -429533137:
                i = O0O0o0OoOo0oO0oO0o + 170;
                break;
            case 189756865:
                i = O0O0o0OoOo0oO0oO0o + 198;
                break;
            case 422010232:
                i2 = (O0O0o0OoOo0oO0oO0o + 148) & (-2);
                i = i2 + 34;
                break;
            default:
                i2 = O0O0o0OoOo0oO0oO0o;
                i = i2 + 34;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i & (-2);
        return keyFactory.generatePublic(x509EncodedKeySpec);
    }

    public static byte[] O0o0oOoOo0oOoO0o0O(byte[] bArr, Key key, int i, int i2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        int i3;
        int iOo0Oo0o0O0Oo0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 637700319;
        O0O0o0OoOo0oO0oO0o = (iOo0Oo0o0O0Oo0O0O0o != -1229886672 ? iOo0Oo0o0O0Oo0O0O0o != 637700319 ? iOo0Oo0o0O0Oo0O0O0o != 1992489037 ? O0O0o0OoOo0oO0oO0o + 220 : O0O0o0OoOo0oO0oO0o + 84 : O0O0o0OoOo0oO0oO0o + 94 : O0O0o0OoOo0oO0oO0o + 182) & (-2);
        String strO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-22612), new byte[]{25, 45, 25, 44, 25, 62, 25, 80, 25, 58, 25, 60, 25, 61, 25, 80, 25, 47, 25, 52, 25, 60, 25, 44, 25, 78, 25, 47, 25, 30, 25, 27, 25, 27, 25, 22, 25, 17, 25, 24});
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 62515874;
        O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO0 != -1641331382 ? iOOoO0O0O0o0oOoOoO0 != -243869592 ? iOOoO0O0O0o0oOoOoO0 != 62515874 ? O0O0o0OoOo0oO0oO0o + 236 : O0O0o0OoOo0oO0oO0o + 18 : ((O0O0o0OoOo0oO0oO0o + 48) & (-2)) + 54 : ((O0O0o0OoOo0oO0oO0o + 230) & (-2)) + 62) & (-2);
        Cipher cipher = Cipher.getInstance(strO0O0o0OoOo0oO0oO0o);
        int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-934332857);
        O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO02 != -934332857 ? iOOoO0O0O0o0oOoOoO02 != 1445743102 ? O0O0o0OoOo0oO0oO0o + 186 : O0O0o0OoOo0oO0oO0o + 134 : O0O0o0OoOo0oO0oO0o + 130) & (-2);
        cipher.init(i2, key);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int length = bArr.length;
        int i4 = 0;
        while (true) {
            int i5 = length - i4;
            if (i5 <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2014475451;
            O0O0o0OoOo0oO0oO0o = (iO0o0o0oOoO0oOo0OoO != -2056815313 ? iO0o0o0oOoO0oOo0OoO != 2014475451 ? iO0o0o0oOoO0oOo0OoO != 2085119830 ? O0O0o0OoOo0oO0oO0o + 98 : O0O0o0OoOo0oO0oO0o + 136 : O0O0o0OoOo0oO0oO0o + 42 : O0O0o0OoOo0oO0oO0o + 222) & (-2);
            int iMin = Math.min(i5, i);
            byte[] bArrDoFinal = cipher.doFinal(bArr, i4, iMin);
            byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
            i4 += iMin;
            int i6 = O0O0o0OoOo0oO0oO0o;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i6, 6, 7, 1, i6) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) == 0) {
                switch ((-427569441) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -1082799320:
                        i3 = ((O0O0o0OoOo0oO0oO0o + 150) & (-2)) + 60;
                        break;
                    case -427569441:
                        i3 = O0O0o0OoOo0oO0oO0o + 116;
                        break;
                    case 292720084:
                        i3 = ((O0O0o0OoOo0oO0oO0o + 86) & (-2)) + 236;
                        break;
                    case 650537805:
                        i3 = ((O0O0o0OoOo0oO0oO0o + 110) & (-2)) + 90;
                        break;
                    default:
                        i3 = O0O0o0OoOo0oO0oO0o + 102;
                        break;
                }
                O0O0o0OoOo0oO0oO0o = i3 & (-2);
            }
        }
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, NumberFormatException, InvalidKeyException {
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7388, new byte[]{55, 55, 27, -60}), str2);
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-15218), new byte[]{-10, -62, 123, 50, 61, -55}), str);
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-6613), new byte[]{86, 24, 86, 23, 86, 26, 86, 8, 86, 8}), (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27878, new byte[]{-75, 73, 90, -7, 45, 43, -106, -42, -53, 33}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 17818, new byte[0]), map));
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10013), new byte[]{-8, -81, -8, -68, -8, -85, -8, -81}), (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 1572, new byte[]{87, -43, 87, -58, 87, -47, 87, -43}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 21833, new byte[0]), map));
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25898, new byte[]{40, 16, 40, 29, 40, 18, 40, 27}), (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27234), new byte[]{85, 10, 85, 6, 85, 10, 85, 2}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-18295), new byte[0]), map));
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15682), new byte[]{66, -111, 66, -116, 66, -117, 66, -103}), (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14045, new byte[]{-113, 26, -113, 7, -113, 0, -113, 18}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 28537, new byte[0]), map));
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15645, new byte[]{30, -108, 30, -119, 30, -97, 30, -98, 30, -119}), (String) com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7789, new byte[]{-35, -94, -35, -65, -35, -87, -35, -88, -35, -65}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-4358), new byte[]{-4, -49, -4, -46, -4, -42, -4, -34}), map));
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 27298, new byte[]{55, -97, 55, -124, 55, -128, 55, -114, 55, -123}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-26230), new byte[0]));
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-11603), new byte[]{94, -46, 47, 43, -105, -34, -53, -80}), oOo0Oo0oO0Oo0O0Oo0());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!key.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-11717), new byte[]{66, 96, 66, 111, 66, 98, 66, 112, 66, 112}))) {
                if (!key.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25515), new byte[]{-127, -30, -64, -77, -32, 5, -16, 81}))) {
                    if (key.equals(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6620), new byte[]{82, 87, 82, 91, 82, 87, 82, 95}))) {
                    }
                }
            }
            map2.put(key, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(entry.getValue()));
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(this.O0o0oOoOo0oOoO0o0O + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17671, new byte[]{64, -36, 32, 15, -112, 10, -56, 49, 100, 121, -78, 110, 89, 103, -84, -28, -42, 47}), map2, this.O0oOoOoO0O0O0O0o0O))).optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-12265), new byte[]{101, -118, -78, -106, -39, 15, -20, -36}))));
    }

    public String detailContent(List<String> list) throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, NumberFormatException, InvalidKeyException, UnsupportedEncodingException {
        HashMap map = this.o0o0o0oOoO0oOo0OoO;
        map.clear();
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31119, new byte[]{86, -30, 43, 33}), list.get(0));
        String strO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27114), new byte[]{92, -59, 92, -51});
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9966, new byte[]{-29, 75, -29, 86, -29, 82, -29, 90}), String.valueOf(System.currentTimeMillis()));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2617), new byte[]{-99, -62, -99, -61, -99, -47, -99, -3, -99, -123}), this.O0OoO0OoOoOo0oO0oO.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-21516), new byte[]{-69, 22, 93, -63, -82, -72, 87, 33, -85, -125})));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-20447), new byte[]{14, -13, 14, -29, 14, -5, 14, -35, 14, -13, 14, -7, 14, -13, 14, -31, 14, -14}), this.O0OoO0OoOoOo0oO0oO.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26684, new byte[]{9, 17, 9, 0, 9, 27, 9, 60, 9, 21, 9, 30, 9, 23, 9, 4, 9, 24})));
        String strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21389), new byte[]{-74, -102, -74, -116, -74, -109, -74, -105, -74, -104, -74, -87, -74, -105, -74, -110, -74, -107});
        String strO0O0o0OoOo0oO0oO0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25041, new byte[]{-38, -20, -38, -5, -38, -25, -38, -30, -38, -22, -38, -93, -38, -6, -38, -25, -38, -29, -38, -21});
        String strO0O0o0OoOo0oO0oO0o3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11199), new byte[0]);
        HashMap map3 = this.O0oOoOoO0O0O0O0o0O;
        jSONObject.put(strO0oO0oO0O0oO0O0O0o, com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0O0O0O0oOoO0O0Oo(strO0O0o0OoOo0oO0oO0o2, strO0O0o0OoOo0oO0oO0o3, map3));
        map2.put(strO0O0o0OoOo0oO0oO0o, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(O0o0oOoOo0oOoO0o0O(jSONObject.toString().getBytes(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23461), new byte[]{-18, -107, -18, -107, -18, -124, -18, -18, -18, -4})), O0OoO0OoOoOo0oO0oO(this.O0OoO0OoOoOo0oO0oO.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 30653, new byte[]{14, -28, 14, -21})), true), 117, 1))));
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25118), new byte[]{-91, 126, -91, 100, -91, 99, -91, 108, -91, 96}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24309), new byte[0]));
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31760), new byte[]{-97, 84, -97, 78, -97, 79, -97, 67}), this.O0OoO0OoOoOo0oO0oO.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23534, new byte[]{-98, -75, -98, -82, -98, -84, -98, -95}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3791, new byte[0])));
        map2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 10670, new byte[]{118, 77, 118, 92, 118, 94, 118, 75}), oOo0Oo0oO0Oo0O0Oo0());
        JSONObject jSONObjectOptJSONObject = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(this.O0o0oOoOo0oOoO0o0O + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9651, new byte[]{90, 75, 90, 18, 90, 82, 90, 75, 90, 18, 90, 13, 90, 0, 90, 1, 90, 11, 90, 59, 90, 0, 90, 1, 90, 16, 90, 5, 90, 13, 90, 8}), map2, map3))).optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29814), new byte[]{85, 31, -86, -36, 85, 42, 42, -50})).optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30595), new byte[]{-108, -121, -108, -98, -108, -107, -108, -82, -108, -104, -108, -97, -108, -105, -108, -98}));
        if (jSONObjectOptJSONObject == null) {
            return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9144, new byte[0]);
        }
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12837), new byte[]{-99, -86, -99, -77, -99, -72, -99, -125, -99, -75, -99, -72})));
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6773, new byte[]{-23, -85, -23, -78, -23, -71, -23, -126, -23, -77, -23, -68, -23, -80, -23, -72})));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4429, new byte[]{-96, -12, 80, 46, -88, 68, -44, 79, 106, 120, -75, 109, -38, -31})));
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 19949, new byte[]{-82, -8, 87, 40, 43, -57, 21, -114, -118, -116, 69, 29, 34, -56, 17, 56, -120, -51, -60, 35, 98, 68, -79, 103})));
        String strOptString = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25227), new byte[]{33, 100, 16, -26, 8, 32, -124, 125, -62, 114, -31, 100, -16, -27, -8, 49, 124, 82}));
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) {
            oo0o0o0o0oooo0o0oo.oO0O0O0O0oOoO0O0Oo(strOptString);
        }
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24681), new byte[]{-62, 23, 97, 95, -80, -4, -40, 19, 108, 95, 54, 118, -101, 104, 77, -10})));
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11664, new byte[]{14, 110, 14, 118, 14, 126, 14, 68, 14, 125, 14, 111, 14, 123, 14, 126})));
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23583), new byte[]{-121, 76, -121, 85, -121, 94, -121, 101, -121, 72, -121, 95, -121, 87, -121, 91, -121, 72, -121, 81, -121, 73})));
        String strOptString2 = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 14086, new byte[]{34, -126, 34, -101, 34, -112, 34, -85, 34, -107, 34, -105, 34, -128, 34, -101, 34, -122}));
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(strOptString2);
        }
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(oo0o0o0o0oooo0o0oo, jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-3240), new byte[]{-91, 84, -91, 77, -91, 70, -91, 125, -91, 65, -91, 77, -91, 76, -91, 86, -91, 71, -91, 76, -91, 86}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2655, new byte[0])).replace(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24235, new byte[]{97, 24, -80, -15, -40, 45, -20, 84, -10, 99, -5, 50}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32487), new byte[0])));
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20769, new byte[]{108, -126, 54, 21, 27, 89, 13, -63, 6, -70, -125, 21, -63, -33, 96, -122, 48, 27, -104, 95, 76, 111, 38, 101, -109, 89, -55, -13, -28, -83, -14, 1, -7, 73, -4, -3, -2, 62}));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                String strOptString3 = jSONObject2.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 23586, new byte[]{1, 104, 1, 103, 1, 107, 1, 99}));
                String strOptString4 = jSONObject2.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-16519), new byte[]{-79, -92, -79, -76, -79, -92, -79, -92, -79, -75, -79, -114, -79, -77, -79, -93, -79, -75}));
                if (!TextUtils.isEmpty(strOptString4)) {
                    map.put(strOptString3, strOptString4);
                }
                arrayList.add(strOptString3);
                arrayList2.add(jSONObject2.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 27896, new byte[]{-123, -56, -123, -49, -123, -47})));
            }
        }
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(oo0o0o0o0oooo0o0oo, TextUtils.join(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6974, new byte[]{86, -107, 43, 124, -107, -120}), arrayList));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0O0oO0O0oO0O0o0Oo(oo0o0o0o0oooo0o0oo, TextUtils.join(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 8629, new byte[]{82, 78, 82, 78, 82, 78}), arrayList2));
        return com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(oo0o0o0o0oooo0o0oo);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0238  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String homeContent(boolean r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1033
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.AppV6.homeContent(boolean):java.lang.String");
    }

    public String homeVideoContent() throws BadPaddingException, JSONException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, NumberFormatException, InvalidKeyException {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-9711), new byte[]{102, -109, -77, 28, 89, -46, -84, -71, 86, 0}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30956), new byte[0]));
        map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 2019, new byte[]{5, -96, -126, -110, 65, 2, -96, -34}), oOo0Oo0oO0Oo0O0Oo0());
        JSONArray jSONArrayOptJSONArray = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(this.O0o0oOoOo0oOoO0o0O + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11507), new byte[]{47, 24, 47, 65, 47, 1, 47, 24, 47, 94, 47, 89, 47, 83, 47, 82, 47, 79, 47, 104, 47, 65, 47, 94, 47, 83, 47, 82, 47, 88}), map, this.O0oOoOoO0O0O0O0o0O))).optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28143, new byte[]{-68, -53, 94, 54, 47, 95, -105, -12}));
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1076, new byte[0]);
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(jSONArrayOptJSONArray.getJSONObject(0).optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 11361, new byte[]{-9, -45, -9, -55, -9, -52, -9, -42, -9, -47}))));
    }

    public void init(Context context, String str) {
        int i;
        int i2;
        int i3;
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2098728073;
        O0O0o0OoOo0oO0oO0o = (iO0O0oO0O0oO0O0o0Oo != -1330141004 ? iO0O0oO0O0oO0O0o0Oo != -1328362981 ? iO0O0oO0O0oO0O0o0Oo != 2098728073 ? O0O0o0OoOo0oO0oO0o + 84 : O0O0o0OoOo0oO0oO0o + 228 : ((O0O0o0OoOo0oO0oO0o + 178) & (-2)) + 230 : O0O0o0OoOo0oO0oO0o + 208) & (-2);
        super.init(context, str);
        JSONObject jSONObject = new JSONObject(new String(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(str))));
        this.O0OoO0OoOoOo0oO0oO = jSONObject;
        byte[] bArr = {99, 82, 99, 84, 99, 75, 99, 77};
        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1102007127);
        O0O0o0OoOo0oO0oO0o = (iO0O0oO0O0oO0O0o0Oo2 != -1428140286 ? iO0O0oO0O0oO0O0o0Oo2 != -1102007127 ? iO0O0oO0O0oO0O0o0Oo2 != 2029416551 ? O0O0o0OoOo0oO0oO0o + 186 : O0O0o0OoOo0oO0oO0o + 172 : O0O0o0OoOo0oO0oO0o + 10 : O0O0o0OoOo0oO0oO0o + 20) & (-2);
        String strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-5829), bArr);
        int iO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-787826910);
        O0O0o0OoOo0oO0oO0o = (iO0O0o0OoOo0oO0oO0o != -1772483857 ? iO0O0o0OoOo0oO0oO0o != -787826910 ? O0O0o0OoOo0oO0oO0o + 112 : O0O0o0OoOo0oO0oO0o + 170 : ((O0O0o0OoOo0oO0oO0o + 162) & (-2)) + 160) & (-2);
        this.O0o0oOoOo0oOoO0o0O = jSONObject.optString(strO0oO0oO0O0oO0O0O0o);
        JSONObject jSONObject2 = this.O0OoO0OoOoOo0oO0oO;
        int iO0O0o0OoOo0oO0oO0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-1627137935);
        O0O0o0OoOo0oO0oO0o = (iO0O0o0OoOo0oO0oO0o2 != -1627137935 ? iO0O0o0OoOo0oO0oO0o2 != -1589746037 ? iO0O0o0OoOo0oO0oO0o2 != 906489959 ? O0O0o0OoOo0oO0oO0o + 166 : ((O0O0o0OoOo0oO0oO0o + 84) & (-2)) + 222 : ((O0O0o0OoOo0oO0oO0o + 196) & (-2)) + 216 : O0O0o0OoOo0oO0oO0o + 130) & (-2);
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3332), new byte[]{-10, -94, -10, -82, -10, -87, -10, -83, -10, -85, -10, -67, -10, -65}));
        if (jSONObjectOptJSONObject != null) {
            switch (115635284 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o()) {
                case -1618307331:
                    i = ((O0O0o0OoOo0oO0oO0o + 220) & (-2)) + 162;
                    break;
                case -170465855:
                    i = O0O0o0OoOo0oO0oO0o + 182;
                    break;
                case 115635284:
                    i = O0O0o0OoOo0oO0oO0o + 110;
                    break;
                case 410461766:
                    i = O0O0o0OoOo0oO0oO0o + 130;
                    break;
                case 1042674425:
                    i = ((O0O0o0OoOo0oO0oO0o + 48) & (-2)) + 164;
                    break;
                default:
                    i = O0O0o0OoOo0oO0oO0o + 234;
                    break;
            }
            O0O0o0OoOo0oO0oO0o = i & (-2);
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                switch ((-1183569984) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                    case -1183569984:
                        i2 = O0O0o0OoOo0oO0oO0o + 242;
                        break;
                    case -24933991:
                        i2 = ((O0O0o0OoOo0oO0oO0o + 10) & (-2)) + 102;
                        break;
                    case 1208519574:
                        i2 = ((O0O0o0OoOo0oO0oO0o + 172) & (-2)) + 112;
                        break;
                    case 1541845562:
                        i2 = O0O0o0OoOo0oO0oO0o + 52;
                        break;
                    default:
                        i2 = O0O0o0OoOo0oO0oO0o + 68;
                        break;
                }
                O0O0o0OoOo0oO0oO0o = i2 & (-2);
                this.O0oOoOoO0O0O0O0o0O.put(next, jSONObjectOptJSONObject.optString(next));
                O0O0o0OoOo0oO0oO0o = 34;
                if ((63 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o()) == 0) {
                    switch (578367653 ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o()) {
                        case -1135272004:
                            i3 = ((O0O0o0OoOo0oO0oO0o + 212) & (-2)) + 32;
                            break;
                        case 362695135:
                            i3 = O0O0o0OoOo0oO0oO0o + 16;
                            break;
                        case 376274133:
                            i3 = O0O0o0OoOo0oO0oO0o + 30;
                            break;
                        case 578367653:
                            i3 = O0O0o0OoOo0oO0oO0o + 144;
                            break;
                        case 1290519388:
                            i3 = O0O0o0OoOo0oO0oO0o + 212;
                            break;
                        default:
                            i3 = O0O0o0OoOo0oO0oO0o + 174;
                            break;
                    }
                    O0O0o0OoOo0oO0oO0o = i3 & (-2);
                }
            }
        }
    }

    public final JSONObject o0OoO0oO0oOoO0O0oO(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, NumberFormatException, InvalidKeyException {
        if (str.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29398), new byte[]{118, 86}))) {
            return new JSONObject(str);
        }
        Key keyO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO(this.O0OoO0OoOoOo0oO0oO.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-16711), new byte[]{124, -77, 62, 0})), false);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 5424, new byte[]{95, -35, 47, -101, 23, -118, -117, -115, -59, -95, -30, -86, 113, 48, -72, -58, 92, 5, -82, 119, 87, 69, 43, -31, 21, -95, 10, -70, -123, 63, 66, -120, 33, 62, 16, -100, -120, 102, 68, 92, -94, 76, 81, 82, -88, -53, 84, 56, 42, 69, 21, 34, 10, -79, -123, 61, -62, -8, -31, 25, -16, -26, 120, 97, -68, 72, 94, 66, 47, 64, -105, -13, 75, -96, 37, -96, 18, -51, -119, 69});
        if (str.contains(strOO0o0o0O0O0oOoOo0o)) {
            String[] strArrSplit = str.split(strOO0o0o0O0O0oOoOo0o, 2);
            int i = Integer.parseInt(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(strArrSplit[1]));
            str = new String(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(strArrSplit[0].substring(0, i), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22806), new byte[]{-108, 90, -108, 75, -108, 75, -108, 77, -108, 13}), null)).concat(strArrSplit[0].substring(i));
        }
        return new JSONObject(new String(O0o0oOoOo0oOoO0o0O(Base64.decode(str, 0), keyO0OoO0OoOoOo0oO0oO, 128, 2), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8752), new byte[]{-127, -19, -127, -19, -127, -4, -127, -106, -127, -124})));
    }

    public final String oOo0Oo0oO0Oo0O0Oo0() {
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1988409740);
        O0O0o0OoOo0oO0oO0o = (iO0o0o0oOoO0oOo0OoO != -1988409740 ? iO0o0o0oOoO0oOo0OoO != 110975255 ? O0O0o0OoOo0oO0oO0o + 218 : ((O0O0o0OoOo0oO0oO0o + 142) & (-2)) + 66 : O0O0o0OoOo0oO0oO0o + 146) & (-2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1674488158);
        O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO0 != -1674488158 ? iOOoO0O0O0o0oOoOoO0 != -1509403530 ? O0O0o0OoOo0oO0oO0o + 224 : ((O0O0o0OoOo0oO0oO0o + 132) & (-2)) + 24 : O0O0o0OoOo0oO0oO0o + 164) & (-2);
        return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(String.valueOf(jCurrentTimeMillis), this.O0OoO0OoOoOo0oO0oO.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27044, new byte[]{117, -21, 58, -84}))));
    }

    public String playerContent(String str, String str2, List<String> list) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, NumberFormatException, InvalidKeyException {
        HashMap map = this.o0o0o0oOoO0oOo0OoO;
        if (map.containsKey(str)) {
            String strOptString = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(oO0o0O0oOoOoO0OoOo.o0o0oO0o0O0O0OoOo0(new StringBuilder(), (String) map.get(str), str2), this.O0oOoOoO0O0O0O0o0O)).optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-9563), new byte[]{108, -74, 108, -80, 108, -83}));
            if (!strOptString.isEmpty()) {
                str2 = strOptString;
            }
        }
        return com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOo0OoOo0o0o0o0o(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(), 0), str2));
    }

    public String searchContent(String str, boolean z, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, NumberFormatException, InvalidKeyException {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 4736, new byte[]{11, 73, 11, 94}), str2);
        map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-24024), new byte[]{99, -9, -79, -88, -40, -124}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17104), new byte[]{116, 32}));
        map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11503, new byte[]{-15, 17, -15, 1, -15, 31, -15, 18}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(str));
        map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19939), new byte[]{94, -3, 47, 43, -105, -55, -53, -76, -27, -122}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28619), new byte[0]));
        map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 4953, new byte[]{-75, -23, -38, -74, 109, 16, -74, -41}), oOo0Oo0oO0Oo0O0Oo0());
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(this.O0o0oOoOo0oOoO0o0O + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-7679), new byte[]{6, 118, 6, 47, 6, 111, 6, 118, 6, 42, 6, 60, 6, 56, 6, 43, 6, 58, 6, 49}), map, this.O0oOoOoO0O0O0O0o0O))).optJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28139, new byte[]{-72, -121, -72, -125, -72, -107, -72, -127}))));
    }

    public String searchContent(String str, boolean z) {
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6907), new byte[]{109, 99});
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) {
            return searchContent(str, z, strOO0o0o0O0O0oOoOo0o);
        }
        return null;
    }
}
