package com.github.catvod.spider;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.OoO0oO0O0oO0O0oO0o;
import com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Bidys extends Spider {
    public static String O0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24537, new byte[]{-109, -18, -55, -73, -28, -107, 114, 0, -71, 75, 92, -90, 46, 97, 23, 8, -117, -27, -59, -25, 98, -100, 49, 30, -104, -119, -52, 109, 102, 0, -77, 114, 89, -2, 44, -21, 22, 1, -117, 82});
    public static int o0o0o0oOoO0oOo0OoO = 1950652540;
    public boolean O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0Oo0o0oO0o0Oo0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22967, new byte[]{52, -75, 52, -65, 52, -79, 52, -83, 52, -96, 52, -115, 52, -91, 52, -77}), false);
    public String O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14049, new byte[0]);

    public static LinkedHashMap O0OoO0OoOoOo0oO0oO() {
        int i;
        switch (1397330889 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case 543914105:
                i = o0o0o0oOoO0oOo0OoO + 90;
                break;
            case 802132860:
                i = o0o0o0oOoO0oOo0OoO + 42;
                break;
            case 1397330889:
                i = o0o0o0oOoO0oOo0OoO + 210;
                break;
            case 1671086508:
                i = ((o0o0o0oOoO0oOo0OoO + 172) & (-2)) + 250;
                break;
            case 1766587942:
                i = ((o0o0o0oOoO0oOo0OoO + 54) & (-2)) + 62;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 58;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        return oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(O0oOoOoO0O0O0O0o0O);
    }

    public static HashMap O0o0oOoOo0oOoO0o0O(String str) {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        String strOO0o0o0O0O0oOoOo0o = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[0], com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13421, sb);
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32755, new byte[]{-87, -57}), strOO0o0o0O0O0oOoOo0o);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        String strO0oO0oO0O0oO0O0O0o = O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{-59, 55}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17473, sb2, strOO0o0o0O0O0oOoOo0o);
        byte[] bArrAesEcbEncrypt = MyCrypto.aesEcbEncrypt(strO0oO0oO0O0oO0O0O0o.getBytes(), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(strO0oO0oO0O0oO0O0O0o).substring(0, 16).getBytes());
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11008, new byte[]{50, -71, 50, -83}), oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(bArrAesEcbEncrypt).toUpperCase());
        return map;
    }

    public static byte[] o0OoO0oO0oOoO0O0oO(String str) {
        try {
            if (str.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5761, new byte[]{13, 88, 13, 92, 13, 67, 13, 111, 13, 2, 13, 0, 13, 1, 13, 4}))) {
                O0oOoOoO0O0O0O0o0O += com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17669), new byte[]{-80, 114, -80, 52, -80, 51, -80, 45});
            }
            byte[] bArrBytes = O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(str, O0OoO0OoOoOo0oO0oO()).body().bytes();
            String strTrim = new String(oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(Arrays.copyOfRange(bArrBytes, 3354, bArrBytes.length)), StandardCharsets.UTF_8).trim();
            ArrayList arrayList = new ArrayList();
            for (String str2 : strTrim.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9446), new byte[]{9, 58}))) {
                String strTrim2 = str2.trim();
                if (!strTrim2.isEmpty()) {
                    if (strTrim2.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21707, new byte[]{-63, -110, -63, -11, -63, -21, -63, -26}))) {
                        arrayList.add(strTrim2);
                    } else {
                        if (strTrim2.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25199), new byte[]{-59, 8, -30, -60, -15, 44, -8, -36}))) {
                            arrayList.add(strTrim2);
                        } else {
                            if (!strTrim2.startsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30486, new byte[]{-56, -26}))) {
                                strTrim2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1650, new byte[]{-5, -51}) + strTrim2;
                            }
                            arrayList.add(O0oOoOoO0O0O0O0o0O + strTrim2);
                        }
                    }
                }
            }
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18462, new byte[]{109, 24});
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                while (true) {
                    sb.append((CharSequence) next);
                    if (!it.hasNext()) {
                        break;
                    }
                    sb.append((CharSequence) strOO0o0o0O0O0oOoOo0o);
                    next = it.next();
                }
            }
            return sb.toString().getBytes();
        } catch (Exception e) {
            e.printStackTrace();
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27918, new byte[]{93, -67, -82, -114, 87, 24, -85, -40, -43, -88, -22, -127, -11, 27}).getBytes();
        }
    }

    public static ArrayList oOo0Oo0oO0Oo0O0Oo0(OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0o) {
        ArrayList arrayList = new ArrayList();
        int size = ooO0oO0O0oO0O0oO0o.size();
        int i = 0;
        while (i < size) {
            Object obj = ooO0oO0O0oO0O0oO0o.get(i);
            i++;
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) obj;
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(oooo0o0o0o0oooooo0.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20307), new byte[]{-17, -78})).O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23187), new byte[]{37, 78, 18, -31, -119, 44, 68, -62})).split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25365, new byte[]{65, -25}))[0]);
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(oooo0o0o0o0oooooo0.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10668, new byte[]{114, 68, 114, 25})).oO0Oo0o0oO0o0Oo0Oo());
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(oooo0o0o0o0oooooo0.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24195), new byte[]{-67, -54, -67, -50, -67, -60})).O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30245, new byte[]{37, 49, 37, 52, 37, 33, 37, 52, 37, 120, 37, 38, 37, 39, 37, 54})));
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo = oooo0o0o0o0oooooo0.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7084, new byte[]{90, 41, 90, 98, 90, 119, 90, 110, 90, 116, 90, 104, 90, 99, 90, 98, 90, 42, 90, 101, 90, 102, 90, 99, 90, 96, 90, 98}));
            if (oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo != null) {
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo.oO0Oo0o0oO0o0Oo0Oo());
            }
            arrayList.add(oo0o0o0o0oooo0o0oo);
        }
        return arrayList;
    }

    public static Object[] proxy(Map<String, String> map) throws JSONException {
        try {
            if (!map.containsKey(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21149), new byte[]{-115, -43, -115, -52, -115, -63}))) {
                return new Object[]{200, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2364, new byte[]{93, -61, -82, -95, -41, 24, 107, -40, 53, -77, -102, -114, 77, 23, 38, -49, -109, 52, -55, -63, -28, -71, 114, 68, -71, 67, -36, -12, -18, 41, -9, 8, 123, -14, -67, -71, 94, -108, 47, 30, -105, -36, -53, -14, 101, -125, -78, -121, -39, 30, -20, -38, 118, 43, 59, 93, 29, -5}), new ByteArrayInputStream(o0OoO0oO0oOoO0O0oO(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14292, new byte[]{-122, 82, -122, 85, -122, 75}))).replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11470, new byte[]{-67, 22, -34, -53, 111, 43, -73, -33, 91, -92, 45, -47, -106, -38, -53, 85, 101, -54, 50, -87, 25, 24, 12, -103, -122, 57, 67, 73, 33, -13, -112, -1, 72, 75, -92, 81, -46, 122}), O0oOoOoO0O0O0O0o0O)))};
            }
            String str = map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10703, new byte[]{-82, 112, -82, 105, -82, 100}));
            LinkedHashMap linkedHashMapO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO();
            linkedHashMapO0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2604), new byte[]{-76, 105, 90, 122, 45, 100, -106, -15, 75, 39, 37, -49, 18, -92, 9, 69, 4, -32, 2, 35, -127, 93, 64, -13}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16890), new byte[]{78, -56, 78, -40, 78, -37, 78, -58, 78, -60, 78, -49, 78, -50, 78, -38, 78, -56, 78, -49, 78, -51, 78, -115, 78, -35, 78, -119, 78, -48, 78, -47, 78, -50, 78, -107, 78, -35, 78, -43, 78, -49, 78, -47, 78, -110, 78, -53, 78, -61, 78, -36, 78, -42, 78, -36, 78, -42, 78, -37, 78, -45, 78, -45, 78, -19, 78, -77, 78, -85, 78, -23, 78, -27, 78, -19, 78, -3, 78, -3, 78, -28, 78, -12, 78, -66, 78, -41, 78, -47, 78, -62, 78, -86, 78, -66}));
            HashMap mapO0o0oOoOo0oOoO0o0O = O0o0oOoOo0oOoO0o0O(str);
            mapO0o0oOoOo0oOoO0o0O.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19473), new byte[]{-111, 45, -111, 63, -111, 43, -111, 49, -111, 57, -111, 39, -111, 30, -111, 51, -111, 55, -111, 55}), map.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10828), new byte[]{68, 74, 34, 105, -111, 97, 72, -20, 36, 38, -110, 79})));
            String string = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0oOoOoO0O0O0O0o0O + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24255, new byte[]{-11, 27, 122, -3, -67, 34, -34, -62, 111, 124}) + str + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1065), new byte[]{-77, -125, -77, -56, -77, -59, -77, -52, -77, -39, -77, -127, -77, -115}), linkedHashMapO0OoO0OoOoOo0oO0oO, mapO0o0oOoOo0oOoO0o0O).o0OoO0oO0oOoO0O0oO()).getString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13028, new byte[]{24, 0, -116, 72, 70, 113}));
            String authority = URI.create(string).getAuthority();
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1652, new byte[0]);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7704), new byte[]{-41, -124, -41, -121, -41, -123}).getBytes());
            HashMap map2 = new HashMap();
            map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27866, new byte[]{-37, -100, -37, -66, -37, -79, -37, -78, -37, -96, -37, -68, -37, -71, -37, -71}), string.replace(authority, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10950), new byte[]{-54, 13, 101, 15, -78, -87, -39, 98, -20, -49, -10, 54, -5, 91, -3, -11, -2, -25, -1, 22, -1, -37, -1, -66, 127, -126, -65, -37, 95, -115, -81, -100, 87, -48, -85, -106, 85, -99, 42, -122, 21, 11, 10, -38, 5, 54, -126, -62, 65, 48, 32, -123, -112, 54, 72, 69, 36, 120})));
            return new Object[]{302, strOO0o0o0O0O0oOoOo0o, byteArrayInputStream, map2};
        } catch (Exception e) {
            e.printStackTrace();
            return new Object[]{404, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6153), new byte[]{-98, 93, -49, 113, -25, -14, -13, -79, 121, -51, -68, -103, 94, 12, 47, 81, -105, -14}), new ByteArrayInputStream(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11333, new byte[]{-91, -6, -91, -1, -91, -8, -91, -19, -91, -124, -91, -92, -91, -68, -91, -23, -91, -128, -91, -88, -91, -79, -91, -85, -91, -90}).getBytes())};
        }
    }

    public String action(String str) {
        boolean z;
        int i;
        String strO0o0oO0o0O0O0OoOo0;
        int i2;
        int i3;
        int i4;
        if (this.O0OoO0OoOoOo0oO0oO) {
            z = false;
        } else {
            z = true;
            if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                switch ((-1439035556) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                    case -1439035556:
                        i4 = o0o0o0oOoO0oOo0OoO + 190;
                        break;
                    case -378999447:
                        i4 = ((o0o0o0oOoO0oOo0OoO + 164) & (-2)) + 214;
                        break;
                    case -144096818:
                        i4 = ((o0o0o0oOoO0oOo0OoO + 170) & (-2)) + 202;
                        break;
                    case 1059701281:
                        i4 = ((o0o0o0oOoO0oOo0OoO + 20) & (-2)) + 76;
                        break;
                    default:
                        i4 = o0o0o0oOoO0oOo0OoO + 46;
                        break;
                }
                o0o0o0oOoO0oOo0OoO = i4 & (-2);
            }
        }
        this.O0OoO0OoOoOo0oO0oO = z;
        byte[] bArr = {-43, -28, -22, -86, -11, 5, 122, -55, -67, 43, -34, -13, -17, 34, -9, -56};
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-500831720);
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != -500831720 ? iO0o0oOoOo0oOoO0o0O != 823317399 ? iO0o0oOoOo0oOoO0o0O != 1354323618 ? o0o0o0oOoO0oOo0OoO + 88 : ((o0o0o0oOoO0oOo0OoO + 30) & (-2)) + 46 : o0o0o0oOoO0oOo0OoO + 150 : o0o0o0oOoO0oOo0OoO + 246) & (-2);
        int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17902);
        int iO0o0oOoOo0oOoO0o0O3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1684803733;
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O3 != -679929873 ? iO0o0oOoOo0oOoO0o0O3 != -494953653 ? iO0o0oOoOo0oOoO0o0O3 != 1684803733 ? o0o0o0oOoO0oOo0OoO + 118 : o0o0o0oOoO0oOo0OoO + 96 : ((o0o0o0oOoO0oOo0OoO + 128) & (-2)) + 166 : o0o0o0oOoO0oOo0OoO + 192) & (-2);
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0oOoOo0oOoO0o0O2, bArr), Boolean.valueOf(this.O0OoO0OoOoOo0oO0oO));
        if (this.O0OoO0OoOoOo0oO0oO) {
            int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1412695326;
            o0o0o0oOoO0oOo0OoO = (iO0Oo0o0O0o0o0o0O0o != 884553978 ? iO0Oo0o0O0o0o0o0O0o != 1412695326 ? o0o0o0oOoO0oOo0OoO + 56 : o0o0o0oOoO0oOo0OoO + 10 : o0o0o0oOoO0oOo0OoO + 60) & (-2);
            strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15502), new byte[]{-44, -67, -101, -89, -74, 124});
        } else {
            switch (583998446 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                case -179764254:
                    i = o0o0o0oOoO0oOo0OoO + 116;
                    break;
                case 583998446:
                    i = o0o0o0oOoO0oOo0OoO + 136;
                    break;
                case 1368905472:
                    i = ((o0o0o0oOoO0oOo0OoO + 220) & (-2)) + 44;
                    break;
                case 1752853474:
                    i = ((o0o0o0oOoO0oOo0OoO + 120) & (-2)) + 206;
                    break;
                default:
                    i = o0o0o0oOoO0oOo0OoO + 172;
                    break;
            }
            o0o0o0oOoO0oOo0OoO = i & (-2);
            strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1304, new byte[]{107, 51, 103, -77, -93, 46});
        }
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32148, new byte[]{85, 14, -20, 0, -53, -31, -122, -55, -106, 111});
        switch ((-719137766) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -2093752247:
                i2 = ((o0o0o0oOoO0oOo0OoO + 102) & (-2)) + 228;
                i3 = i2 & (-2);
                break;
            case -2062626983:
                i2 = ((o0o0o0oOoO0oOo0OoO + 122) & (-2)) + 134;
                i3 = i2 & (-2);
                break;
            case -1185724527:
                i2 = ((o0o0o0oOoO0oOo0OoO + 102) & (-2)) + 126;
                i3 = i2 & (-2);
                break;
            case -719137766:
                i3 = (o0o0o0oOoO0oOo0OoO + 10) & (-2);
                break;
            case 1112591382:
                i2 = ((o0o0o0oOoO0oOo0OoO + 94) & (-2)) + 218;
                i3 = i2 & (-2);
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 190;
                i3 = i2 & (-2);
                break;
        }
        o0o0o0oOoO0oOo0OoO = i3;
        O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(strOO0o0O0O0o0o0oOo0o.concat(strO0o0oO0o0O0O0OoOo0));
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20274), new byte[0]);
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
        String strOO0o0O0O0o0o0oOo0o;
        StringBuilder sb = new StringBuilder();
        sb.append(O0oOoOoO0O0O0O0o0O);
        sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-789), new byte[]{-42, -18, -42, -77, -42, -20}));
        sb.append(str);
        ArrayList arrayListOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{63, -51}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24260), sb, str2), map, O0OoO0OoOoOo0oO0oO())).o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7579, new byte[]{112, -53, -72, 10, -36, 85, -18, 49, 119, 99, 59, -24, 29, -75, -114, -120, 71, 21, -93, -53, 81, -15, 40, -119, -108, 5, -54, 82, -27, 121, -14, -93, 121, 127, 60, -125, 30, 127, -113, 69, 71, -5, -93, -68, -47, -116, -24, -105, -12, 84, -6, 95, -3, 127, 126, -3, -65, 35})));
        if (str2.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6624), new byte[]{64, 65}))) {
            String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18305, new byte[]{70, -19});
            String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8295, new byte[]{-120, -86, -126, -46, -4, -120, 29, 125, -37, -75});
            String strO0oOoO0O0Oo0OoOo0o = oO0O0O0O0oOoO0O0Oo.O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-359), new byte[]{48, -44, 48, -41, 48, -59, 48, -64, 48, -48, 48, -38, 48, -48}));
            if (this.O0OoO0OoOoOo0oO0oO) {
                strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24667, new byte[]{-45, -118, 24, 60, -9, -79});
                int i = o0o0o0oOoO0oOo0OoO;
                if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i, 124, 7, 1, i) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                    int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 487666050;
                    o0o0o0oOoO0oOo0OoO = (iO0O0oO0O0oO0O0o0Oo != -1227467565 ? iO0O0oO0O0oO0O0o0Oo != 487666050 ? o0o0o0oOoO0oOo0OoO + 182 : o0o0o0oOoO0oOo0OoO + 136 : o0o0o0oOoO0oOo0OoO + 114) & (-2);
                }
            } else {
                strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19788, new byte[]{82, 44, 86, -100, -106, 26});
            }
            arrayListOOo0Oo0oO0Oo0O0Oo0.add(0, new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo(strO0o0oO0o0O0O0OoOo0, strOO0o0O0O0o0o0oOo0o2, strO0oOoO0O0Oo0OoOo0o, strOO0o0O0O0o0o0oOo0o, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16527), new byte[]{-95, -67, -95, -66})));
        }
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(str2, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(arrayListOOo0Oo0oO0Oo0O0Oo0), 0, 0, 0);
    }

    public String detailContent(List<String> list) {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(O0oOoOoO0O0O0O0o0O);
        int i2 = 0;
        sb.append(list.get(0));
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(sb.toString(), null, O0OoO0OoOoOo0oO0oO()));
        OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO = oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9254), new byte[]{-83, 45, -42, -24, -21, 46, 117, -58, -70, -65, 93, 69, 46, -40, 23, 51, -117, -34, 69, -94, -94, -53, -47, 75, -24, -102, 116, 115, -70, 71, -35, 121, 110, -19, 55, 42, 27, -113, -115, -72, -58, -100, 99, 17, 49, -41}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int size = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.get(i3);
            i3++;
            String strOO0Oo0o0oO0o0Oo0Oo = ((oOoO0O0O0o0oOoOoO0) obj).oO0Oo0o0oO0o0Oo0Oo();
            String str = strOO0Oo0o0oO0o0Oo0Oo.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6744), new byte[]{63, 30}), 2)[1];
            if (strOO0Oo0o0oO0o0Oo0Oo.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15822, new byte[]{-7, -102, -51, 115}))) {
                oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(str);
                if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                    switch ((-263922715) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                        case -1509483340:
                            i = ((o0o0o0oOoO0oOo0OoO + 196) & (-2)) + 78;
                            break;
                        case -755753722:
                            i = ((o0o0o0oOoO0oOo0OoO + 34) & (-2)) + 84;
                            break;
                        case -263922715:
                            i = o0o0o0oOoO0oOo0OoO + 178;
                            break;
                        case 2065596364:
                            i = ((o0o0o0oOoO0oOo0OoO + 144) & (-2)) + 180;
                            break;
                        default:
                            i = o0o0o0oOoO0oOo0OoO + 214;
                            break;
                    }
                    o0o0o0oOoO0oOo0OoO = i & (-2);
                }
            } else {
                if (strOO0Oo0o0oO0o0Oo0Oo.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4017), new byte[]{-58, 8, -25, 39}))) {
                    oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(str);
                } else {
                    if (strOO0Oo0o0oO0o0Oo0Oo.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1277, new byte[]{-79, -107, -68, -34}))) {
                        oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(str);
                    } else {
                        if (strOO0Oo0o0oO0o0Oo0Oo.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30802, new byte[]{69, 110, 99, -110}))) {
                            oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(str);
                        } else {
                            if (strOO0Oo0o0oO0o0Oo0Oo.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12070), new byte[]{-2, -100, -43, 108}))) {
                                oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(str);
                            }
                        }
                    }
                }
            }
        }
        OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO2 = oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20854, new byte[]{59, -15, -99, -97, 78, -101, -89, 26, -45, -60, 105, -13, 52, -125, 26, 30, -115, 72, -58, -23, -29, 110, 113, -103, -72, -13, -36, 8}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0(0);
        ArrayList arrayList = new ArrayList();
        int size2 = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO2.size();
        while (i2 < size2) {
            Object obj2 = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO2.get(i2);
            i2++;
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo02 = (oOoO0O0O0o0oOoOoO0) obj2;
            o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo0 = new o0o0oO0o0O0O0OoOo0();
            o0o0oo0o0o0o0oooo0.oOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo02.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8149), new byte[]{65, -88, 32, -110, -112, 21, -56, 94}));
            o0o0oo0o0o0o0oooo0.o0OoO0oO0oOoO0O0oO = oooo0o0o0o0oooooo02.oO0Oo0o0oO0o0Oo0Oo();
            arrayList.add(o0o0oo0o0o0o0oooo0);
        }
        oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24769), new byte[]{1, 81, -42, -65, -119, 110, -68, 11, 123, -102}), arrayList);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0();
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0);
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:134:0x0445. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:105:0x030c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String homeContent(boolean r25) {
        /*
            Method dump skipped, instructions count: 1377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.Bidys.homeContent(boolean):java.lang.String");
    }

    public String homeVideoContent() {
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0oOoOoO0O0O0O0o0O, null, O0OoO0OoOoOo0oO0oO())).o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23785), new byte[]{113, -84, 113, -18, 113, -17, 113, -9, 113, -17, 113, -30, 113, -9, 113, -88, 113, -19, 113, -7, 113, -31, 113, -19, 113, -96, 113, -5, 113, -19, 113, -17, 113, -65, 113, -29, 113, -15, 113, -1, 113, -13, 113, -73, 113, -70, 113, -8, 113, -11, 113, -19, 113, -15, 113, -4, 113, -77, 113, -4, 113, -3, 113, -17, 113, -58}))));
    }

    public void init(Context context, String str) {
        int i;
        int i2;
        switch (549716540 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case 549716540:
                i = o0o0o0oOoO0oOo0OoO + 234;
                break;
            case 772170391:
                i = o0o0o0oOoO0oOo0OoO + 172;
                break;
            case 900264812:
                i = ((o0o0o0oOoO0oOo0OoO + 96) & (-2)) + 94;
                break;
            case 1378759186:
                i = o0o0o0oOoO0oOo0OoO + 166;
                break;
            default:
                i = o0o0o0oOoO0oOo0OoO + 50;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i & (-2);
        super.init(context, str);
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-154234114);
        o0o0o0oOoO0oOo0OoO = (iO0o0oOoOo0oOoO0o0O != -1181549925 ? iO0o0oOoOo0oOoO0o0O != -154234114 ? o0o0o0oOoO0oOo0OoO + 194 : o0o0o0oOoO0oOo0OoO + 70 : ((o0o0o0oOoO0oOo0OoO + 234) & (-2)) + 182) & (-2);
        String strO0OoO0o0Oo0o0o0OoO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10990), new byte[]{-30, 69});
        switch (1999346228 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -930139759:
                i2 = o0o0o0oOoO0oOo0OoO + 158;
                break;
            case -476776934:
                i2 = ((o0o0o0oOoO0oOo0OoO + 162) & (-2)) + 234;
                break;
            case 242583732:
                i2 = o0o0o0oOoO0oOo0OoO + 130;
                break;
            case 619751454:
                i2 = o0o0o0oOoO0oOo0OoO + 8;
                break;
            case 1999346228:
                i2 = o0o0o0oOoO0oOo0OoO + 210;
                break;
            default:
                i2 = o0o0o0oOoO0oOo0OoO + 104;
                break;
        }
        o0o0o0oOoO0oOo0OoO = i2 & (-2);
        O0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(strO0OoO0o0Oo0o0o0OoO.split(strOO0o0O0O0o0o0oOo0o));
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        int i = 6;
        if (!str.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26480, new byte[]{-11, 70, -3, -121, -51, -63}))) {
            O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
            o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(str2);
            o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(O0OoO0OoOoOo0oO0oO());
            return o0oOoOoO0O0O0O0o0O.toString();
        }
        Matcher matcher = Pattern.compile(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16645), new byte[]{-76, 35, -76, 53, -76, 37, -76, 118, -76, 33, -76, 57, -76, 55, -76, 114, -76, 96, -76, 124, -76, 119, -76, 2, -76, 61, -76, 115, -76, 114, -76, 97})).matcher(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(oO0o0O0oOoOoO0OoOo.o0o0oO0o0O0O0OoOo0(new StringBuilder(), O0oOoOoO0O0O0O0o0O, str2), null, O0OoO0OoOoOo0oO0oO()));
        String strTrim = matcher.find() ? matcher.group(1).trim() : null;
        if (strTrim == null) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26223), new byte[0]);
        }
        HashMap mapO0o0oOoOo0oOoO0o0O = O0o0oOoOo0oOoO0o0O(strTrim);
        mapO0o0oOoOo0oOoO0o0O.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28550), new byte[]{40, -24, -108, 37, 74, 66}), strTrim);
        StringBuilder sb = new StringBuilder();
        sb.append(O0oOoOoO0O0O0O0o0O);
        JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{19, 50, -119, -30, 68, -82, 34, 13, 17, 84, 8, -21}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5757, sb), mapO0o0oOoOo0oOoO0o0O, O0OoO0OoOoOo0oO0oO())).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21095, new byte[]{43, 48, -107, -53, 74, -95, 37, 11}));
        Iterator<String> itKeys = jSONObject.keys();
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            byte[] bArr = new byte[i];
            // fill-array-data instruction
            bArr[0] = 30;
            bArr[1] = -7;
            bArr[2] = 15;
            bArr[3] = 52;
            bArr[4] = -121;
            bArr[5] = -49;
            if (!next.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25526), bArr))) {
                if (!next.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9056), new byte[]{-44, -44, -22, 111, 117, 91, -70, -81}))) {
                }
            }
            String[] strArrSplit = jSONObject.getString(next).split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9616, new byte[]{6, 36}));
            int length = strArrSplit.length;
            int i3 = 0;
            while (i3 < length) {
                String str3 = strArrSplit[i3];
                String strO0OoOoO0OoO0o0O0Oo = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-32520), new byte[]{-14, -107, 1, -60}) + i2;
                if (next.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13357, new byte[]{109, -5, 109, -92, 109, -31, 109, -83}))) {
                    String[] strArrSplit2 = str3.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13380, new byte[]{-65, -36}));
                    if (strArrSplit2.length > 1 && !strArrSplit2[1].isEmpty()) {
                        StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strO0OoOoO0OoO0o0O0Oo);
                        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30297, new byte[]{-35, 1}));
                        sbOO0oO0oOo0oO0oO0Oo.append(strArrSplit2[1]);
                        strO0OoOoO0OoO0o0O0Oo = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{-26, -15}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26048, sbOO0oO0oOo0oO0oO0Oo);
                    }
                    arrayList.add(strO0OoOoO0OoO0o0O0Oo);
                    arrayList.add(Proxy.getProxyUrlDo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32300), new byte[]{-49, 9, -49, 34, -49, 47, -49, 50, -49, 56})) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10947), new byte[]{83, 98, 83, 48, 83, 52, 83, 43, 83, 125}) + Base64.encodeToString(strArrSplit2[0].getBytes(), 10));
                } else {
                    arrayList.add(strO0OoOoO0OoO0o0O0Oo);
                    arrayList.add(str3);
                }
                i2++;
                i3++;
                i = 6;
            }
        }
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O2 = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O2.O0OoO0o0o0oOo0oO0O(arrayList);
        o0oOoOoO0O0O0O0o0O2.oO0o0O0O0o0o0oOo0o(O0OoO0OoOoOo0oO0oO());
        return o0oOoOoO0O0O0O0o0O2.toString();
    }

    public String searchContent(String str, boolean z, String str2) throws InterruptedException {
        String str3 = O0oOoOoO0O0O0O0o0O + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1869, new byte[]{43, -69, -107, -71, -54, -128, -27, 19, -14, -53, -7, 63, 124, -58, -66, 120}) + oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str);
        LinkedHashMap linkedHashMapO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO();
        if (!this.O0o0oOoOo0oOoO0o0O.isEmpty()) {
            linkedHashMapO0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25965, new byte[]{-90, 88, -90, 84, -90, 84, -90, 80, -90, 82, -90, 94}), this.O0o0oOoOo0oOoO0o0O);
        }
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OOoO0O0OoOo0oOoO0Oo = O0O0o0OoOo0oO0oO0o.OoO0O0OoOo0oOoO0Oo(str3, new HashMap(), linkedHashMapO0OoO0OoOoOo0oO0oO);
        String strO0OoO0oO0oOoO0O0oO = o0o0oOoOo0oOoO0o0OOoO0O0OoOo0oOoO0Oo.o0OoO0oO0oOoO0O0oO();
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(strO0OoO0oO0oOoO0O0oO);
        if (strO0OoO0oO0oOoO0O0oO.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7294, new byte[]{118, 73, -88, -65, 99, 86, 114, 27, -127, -37}))) {
            if (!this.O0OoO0OoOoOo0oO0oO) {
                return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-32051), new byte[0]);
            }
            List list = (List) o0o0oOoOo0oOoO0o0OOoO0O0OoOo0oOoO0Oo.O0o0oOoOo0oOoO0o0O.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26344), new byte[]{-50, 115, -25, 117, 115, -4, -71, -23, -36, -95, -18, 30, 119, 87, 59, -9, 29, -89, 14, -126}));
            if (list != null && !list.isEmpty()) {
                this.O0o0oOoOo0oOoO0o0O = (String) list.get(0);
                linkedHashMapO0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24759, new byte[]{-30, 109, 113, 104, 56, -20, -100, 42, -50, 73, -25, 117}), this.O0o0oOoOo0oOoO0o0O);
            }
            byte[] bArrBytes = O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(O0oOoOoO0O0O0O0o0O + oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24119), new byte[]{3, 83, -127, -50, 64, -71, 32, 28, -112, 94, -56, 125, 100, 116, -78, 69, -39, 108, -20, -27, -10, 37})).O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12220, new byte[]{-50, -73, -25, 16, -13, -46})), linkedHashMapO0OoO0OoOoOo0oO0oO).body().bytes();
            String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-700), new byte[]{-58, -125, -10, 59, -19, 115, -12, 76, 19, -27, 2, -87, -15, 106, 118, 112});
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11284), new byte[]{102, 32, 98, 68, -68, -78, 119, 91, 102, 22, -107, -42, 18, -51});
            AlertDialog alertDialog = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            CountDownLatch countDownLatch = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            String[] strArr = {com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21038, new byte[0])};
            com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0 = new CountDownLatch(1);
            AwInit.run(new com.github.catvod.spider.merge.Oo0O0O0o0oOoO0o0Oo.o0OoO0oO0oOoO0O0oO(strO0o0oO0o0O0O0OoOo0, BitmapFactory.decodeByteArray(bArrBytes, 0, bArrBytes.length), strOO0o0o0O0O0oOoOo0o, strArr));
            com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0.await();
            String str4 = strArr[0];
            if (str4 == null || str4.isEmpty()) {
                return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5711, new byte[0]);
            }
            oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{37, 88, 37, 5, 37, 10, 37, 0, 37, 6, 37, 95}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28757), O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str3), str4), null, linkedHashMapO0OoO0OoOoOo0oO0oO));
        }
        OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO = oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6151), new byte[]{-112, 0, -56, 111, 100, 103, 50, 40, 25, 112, 12, -28, -122, 51, 67, 85, -95, -4, 80, -68, -88, 73, 84, 94, -86, 112, 85, 127, 42, -14, -107, 99, -54, -97, 101, 112, 50, -122, 25, 44, -116, -58, 70, 120, 35, 88, 17, -16, 8, -71, -124, 16, -62, 94, -31, 109, 112, -95, 56, 47, -100, 87, 78, 116, -89, 101}));
        ArrayList arrayList = new ArrayList();
        int size = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.size();
        int i = 0;
        while (i < size) {
            Object obj = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.get(i);
            i++;
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) obj;
            try {
                oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo = oooo0o0o0o0oooooo0.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11265, new byte[]{45, -21}));
                String strOO0Oo0o0oO0o0Oo0Oo = oooo0o0o0o0oooooo0.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30351), new byte[]{-115, -47, -115, -121, -115, -109, -115, -46, -115, -115, -115, -102, -115, -116, -115, -118, -115, -109, -115, -117, -115, -46, -115, -111, -115, -98, -115, -110, -115, -102})).oO0Oo0o0oO0o0Oo0Oo();
                com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
                oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4082), new byte[]{10, 26, 10, 0, 10, 23, 10, 20})));
                oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(strOO0Oo0o0oO0o0Oo0Oo);
                oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12690), new byte[]{19, -91, 9, -117, 4, -108})).O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21996), new byte[]{100, -81, 100, -82, 100, -65})));
                arrayList.add(oo0o0o0o0oooo0o0oo);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.Oo0O0o0oO0o0oOoOo0(arrayList);
        o0oOoOoO0O0O0O0o0O.o0o0o0OoOo0o0oO0oO(1, 1, 0, 1);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        return searchContent(str, z, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23953), new byte[]{-128, -55}));
    }
}
