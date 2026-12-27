package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class NewNox extends Spider {
    public static int oO0OoOoO0o0Oo0Oo0o = 1212153976;
    public String O0O0o0OoOo0oO0oO0o;
    public String O0OoO0OoOoOo0oO0oO;
    public String O0o0oOoOo0oOoO0o0O;
    public String O0oOoOoO0O0O0O0o0O;
    public JSONObject o0Oo0o0O0o0o0o0O0o;
    public String o0o0o0oOoO0oOo0OoO;
    public JSONObject oO0o0o0O0O0oOoOo0o;
    public final HashMap oO0o0O0O0o0o0oOo0o = new HashMap();
    public String o0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9116), new byte[0]);
    public String oOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26783, new byte[0]);
    public String oO0O0O0O0oOoO0O0Oo = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4057, new byte[0]);
    public String o0OoO0o0Oo0o0o0OoO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6537, new byte[0]);
    public String o0o0o0OoOo0o0oO0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20308), new byte[0]);
    public long o0O0oO0O0oO0O0o0Oo = 0;
    public long o0OoOoOo0O0OoOoOo0 = 0;
    public long O0oOo0OoOo0o0o0o0o = 0;
    public boolean OoO0oOoO0O0Oo0oO0o = false;

    public static JSONArray O0OoO0OoOoOo0oO0oO(int i) throws JSONException {
        double d;
        Random random = new Random();
        int iNextInt = random.nextInt(21) + 40;
        int i2 = (int) (iNextInt * 0.9d);
        int i3 = iNextInt - i2;
        JSONArray jSONArray = new JSONArray();
        long jCurrentTimeMillis = System.currentTimeMillis();
        double d2 = i;
        double dNextDouble = (random.nextDouble() * 2.5d) + 2.5d + d2;
        int i4 = 0;
        while (i4 < i2) {
            double dPow = (1.0d - Math.pow(1.0d - (i4 / (i2 - 1)), 2.0d)) * dNextDouble;
            double dNextDouble2 = (random.nextDouble() * 0.2d) - 0.1d;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13812), new byte[]{115, -127}), Math.max(0.0d, dPow + dNextDouble2));
            jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25799), new byte[]{21, -88}), jCurrentTimeMillis);
            jSONArray.put(jSONObject);
            jCurrentTimeMillis += random.nextInt(16) + 10;
            i4++;
            i2 = i2;
            i3 = i3;
        }
        int i5 = i3;
        long jNextInt = jCurrentTimeMillis + random.nextInt(51) + 30;
        int i6 = 1;
        int i7 = 1;
        while (i7 <= i5) {
            double d3 = dNextDouble - ((dNextDouble - d2) * (i7 / i5));
            double dNextDouble3 = (random.nextDouble() * 0.1d) - 0.05d;
            if (i7 == i5) {
                if ((((oO0OoOoO0o0Oo0Oo0o + i6) % 2) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                    int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1390831288;
                    oO0OoOoO0o0Oo0Oo0o = (iO0O0oO0O0oO0O0o0Oo != -1886269547 ? iO0O0oO0O0oO0O0o0Oo != 1196781802 ? iO0O0oO0O0oO0O0o0Oo != 1390831288 ? oO0OoOoO0o0Oo0Oo0o + 112 : oO0OoOoO0o0Oo0Oo0o + 116 : oO0OoOoO0o0Oo0Oo0o + 78 : oO0OoOoO0o0Oo0Oo0o + 64) & (-2);
                }
                d = d2;
            } else {
                d = d3 + dNextDouble3;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5372, new byte[]{-11, 49}), d);
            jSONObject2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4208), new byte[]{125, 102}), jNextInt);
            jSONArray.put(jSONObject2);
            jNextInt += random.nextInt(21) + 20;
            i7++;
            oO0OoOoO0o0Oo0Oo0o = 22;
            i6 = 1;
        }
        return jSONArray;
    }

    public static int o0o0o0oOoO0oOo0OoO(String str) {
        String upperCase = str.toUpperCase();
        if (upperCase.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28264, new byte[]{-70, 91, 93, 124}))) {
            return 1;
        }
        return upperCase.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3039, new byte[]{63, -29, -97, -93})) ? 2 : 3;
    }

    public static long oOoO0O0O0o0oOoOoO0(String str) {
        if (str == null || str.isEmpty()) {
            return 0L;
        }
        try {
            String strReplace = str.replace(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16386, new byte[]{93, 74}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21618), new byte[]{75, 42})).replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15473, new byte[]{-35, -128}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8970, new byte[0]));
            if (strReplace.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13922, new byte[]{-21, -68}))) {
                strReplace = strReplace.substring(0, strReplace.indexOf(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30329), new byte[]{123, 105})));
            }
            return new SimpleDateFormat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8547, new byte[]{-28, -117, -28, -118, -28, -119, -28, -120, -28, -37, -28, -70, -28, -71, -28, -40, -28, -98, -28, -97, -28, -40, -28, -79, -28, -74, -28, -59, -28, -111, -28, -112, -28, -40, -28, -112, -28, -109}), Locale.US).parse(strReplace).getTime() / 1000;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final JSONObject O0O0o0OoOo0oO0oO0o() throws JSONException {
        JSONObject jSONObject = this.o0Oo0o0O0o0o0o0O0o;
        if (jSONObject != null) {
            return jSONObject;
        }
        String strOoO0oOoO0O0Oo0oO0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(this.O0OoO0OoOoOo0oO0oO + this.O0O0o0OoOo0oO0oO0o);
        String strOoO0O0OoOo0oOoO0Oo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(strOoO0oOoO0O0Oo0oO0o);
        if (strOoO0O0OoOo0oOoO0Oo != null && !strOoO0O0OoOo0oOoO0Oo.isEmpty()) {
            return new JSONObject(strOoO0O0OoOo0oOoO0Oo);
        }
        JSONObject jSONObject2 = new JSONObject();
        SecureRandom secureRandom = new SecureRandom();
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19449, new byte[]{-70, -36, -70, -34, -70, -36, -70, -38, -70, -36, -70, -34, -70, -36, -70, -46, -70, -36, -70, -34, -70, -36, -70, -38, -70, -36, -70, -34, -70, -36, -70, -62, -70, -36, -70, -34, -70, -36, -70, -38, -70, -36, -70, -34, -70, -36, -70, -46, -70, -36, -70, -34, -70, -105, -70, -105, -70, -109, -70, -109, -70, -105, -70, -105, -70, -85, -70, -85, -70, -89, -70, -89});
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16128, new byte[]{122, -21, -67, 39, 94, -63, -81, 53, -41, -51, 107, -78, -75, -115, 90, -99, -83, 19, 86, -41, 43, 53, 21, -61, 10, -70, 5, 5, -126, -38, -63, 42, -32, -36, 112, 36, -72, 88, -36, 97, 110, 127, -73, 115, 91, -11, 45, -71, -106, -103, -53, 10, -27, -7, 114, -98, 57, 45, -100, -13, -50, 30, 103, 107, 51, -47, -103, -125, 76, -84, -90, 56, -45, 114, -23, -48, 116, -125, 58, 41, -99, 124, 78, -55, 39, 29, 19, -12, 9, -128, -124, -67, -62, 33, 97, 108, 48, -54, -104, 22, 76, 126, -90, 73, -45, 57, 105, -75, -76, -16, 90, 82, 45, 4, -106, -83, -53, 122, 101, -111, 50, -21, -103, 80});
        int iNextInt = secureRandom.nextInt(5) + 6;
        StringBuilder sb = new StringBuilder();
        sb.append((char) (secureRandom.nextInt(26) + 97));
        for (int i = 1; i < iNextInt; i++) {
            sb.append(strO0o0oO0o0O0O0OoOo0.charAt(secureRandom.nextInt(36)));
        }
        int iNextInt2 = secureRandom.nextInt(5) + 6;
        StringBuilder sb2 = new StringBuilder();
        int i2 = 0;
        while (i2 < iNextInt2) {
            sb2.append(strOO0o0O0O0o0o0oOo0o.charAt(secureRandom.nextInt(62)));
            i2++;
            int i3 = oO0OoOoO0o0Oo0Oo0o;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i3, 82, 7, 1, i3) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1332818241);
                oO0OoOoO0o0Oo0Oo0o = (iO0o0o0oOoO0oOo0OoO != -1884286492 ? iO0o0o0oOoO0oOo0OoO != -1332818241 ? oO0OoOoO0o0Oo0Oo0o + 76 : oO0OoOoO0o0Oo0Oo0o + 248 : ((oO0OoOoO0o0Oo0Oo0o + 140) & (-2)) + 70) & (-2);
            }
        }
        String[] strArr = {sb.toString(), sb2.toString()};
        jSONObject2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3059, new byte[]{-109, -78}), strArr[0]);
        jSONObject2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16383, new byte[]{-40, 108}), strArr[1]);
        this.OoO0oOoO0O0Oo0oO0o = true;
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(strOoO0oOoO0O0Oo0oO0o, jSONObject2.toString());
        return jSONObject2;
    }

    public final JSONObject O0o0oOoOo0oOoO0o0O(String str, String str2, String str3) {
        try {
            if (this.o0O0oO0O0oO0O0o0Oo != 0 && this.o0OoOoOo0O0OoOoOo0 != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                if (this.o0O0oO0O0oO0O0o0Oo - jCurrentTimeMillis < 10) {
                    O0oOoOoO0O0O0O0o0O();
                }
                if (this.o0OoOoOo0O0OoOoOo0 - jCurrentTimeMillis < 10) {
                    oO0O0O0O0oOoO0O0Oo();
                }
                if (jCurrentTimeMillis > this.O0oOo0OoOo0o0o0o0o) {
                    oO0o0O0O0o0o0oOo0o();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return oOo0Oo0oO0Oo0O0Oo0(str, str2, str3);
    }

    public final void O0oOoOoO0O0O0O0o0O() throws JSONException {
        byte[] bArr = {61, 67};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1786263177;
        oO0OoOoO0o0Oo0Oo0o = (iOOoO0O0O0o0oOoOoO0 != -1605012050 ? iOOoO0O0O0o0oOoOoO0 != 932486798 ? iOOoO0O0O0o0oOoOoO0 != 1786263177 ? oO0OoOoO0o0Oo0Oo0o + 158 : oO0OoOoO0o0Oo0Oo0o + 6 : ((oO0OoOoO0o0Oo0Oo0o + 80) & (-2)) + 102 : ((oO0OoOoO0o0Oo0Oo0o + 20) & (-2)) + 226) & (-2);
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27684;
        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1702092937);
        oO0OoOoO0o0Oo0Oo0o = (iO0Oo0o0O0o0o0o0O0o2 != -1702092937 ? iO0Oo0o0O0o0o0o0O0o2 != 360500003 ? iO0Oo0o0O0o0o0o0O0o2 != 671397894 ? oO0OoOoO0o0Oo0Oo0o : oO0OoOoO0o0Oo0Oo0o + 138 : ((oO0OoOoO0o0Oo0Oo0o + 166) & (-2)) + 34 : oO0OoOoO0o0Oo0Oo0o + 132) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0Oo0o0O0o0o0o0O0o, bArr);
        byte[] bArr2 = {4, 61};
        int iO0Oo0o0O0o0o0o0O0o3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2064862524;
        oO0OoOoO0o0Oo0Oo0o = (iO0Oo0o0O0o0o0o0O0o3 != -2068718401 ? iO0Oo0o0O0o0o0o0O0o3 != -61249404 ? iO0Oo0o0O0o0o0o0O0o3 != 2064862524 ? oO0OoOoO0o0Oo0Oo0o + 184 : oO0OoOoO0o0Oo0Oo0o + 126 : ((oO0OoOoO0o0Oo0Oo0o + 186) & (-2)) + 208 : oO0OoOoO0o0Oo0Oo0o + 8) & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31396), bArr2);
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1773465137;
        oO0OoOoO0o0Oo0Oo0o = (iO0o0oOoOo0oOoO0o0O != -511150380 ? iO0o0oOoOo0oOoO0o0O != 1773465137 ? oO0OoOoO0o0Oo0Oo0o + 142 : oO0OoOoO0o0Oo0Oo0o + 148 : ((oO0OoOoO0o0Oo0Oo0o + 214) & (-2)) + 218) & (-2);
        String[] strArrSplit = strOO0o0o0O0O0oOoOo0o.split(strOO0o0O0O0o0o0oOo0o);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22907, new byte[]{-74, 49, -74, 52, -74, 33, -74, 52}), strArrSplit[0]);
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        new JSONObject(O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{-114, -105, -114, -40, -114, -54, -114, -46, -114, -109, -114, -50, -114, -57, -114, -47, -114, -45, -114, -98, -114, -62, -114, -63, -114, -47, -114, -45, -114, -45, -114, -59, -114, -51, -114, -57, -114, -55, -114, -50, -114, -33}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8490), sb), jSONObject.toString(), this.oO0o0O0O0o0o0oOo0o).o0OoO0oO0oOoO0O0oO());
        JSONObject jSONObject2 = new JSONObject();
        this.o0O0oO0O0oO0O0o0Oo = jSONObject2.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4543, new byte[]{-46, -98, -23, 5, 116, -50, -70, 54, -35, 93, 110, -14, 55, 56, 27, -6, -115, -77, 70, -99}));
        this.oOoO0O0O0o0oOoOoO0 = jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10040, new byte[]{84, -60, 84, -63, 84, -44, 84, -7, 84, -54, 84, -59, 84, -38}));
        this.oO0O0O0O0oOoO0O0Oo = jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20320, new byte[]{-106, 10, -106, 15, -106, 3, -106, 1, -106, 61, -106, 9, -106, 7, -106, 27}));
    }

    public String action(String str) {
        try {
            o0OoO0oO0oOoO0O0oO();
            O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16287, new byte[]{7, -43, 96, 125, 102, 112, -57, 79, -73, -111, 71, 1, -119, -42, 68, -69, 34, 21}));
        } catch (Exception unused) {
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14348), new byte[0]);
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
        int i;
        StringBuilder sb = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-114, -114, -114, -63, -114, -45, -114, -53, -114, -118, -114, -57, -114, -58, -114, -46, -114, -52, -114, -49, -114, -60, -114, -40, -114, -44, -114, -109, -114, -37, -114, -41, -114, -63, -114, -43, -114, -114}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7496, sb, str);
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{14, -102, 14, -52, 14, -35, 14, -37, 14, -39, 14, -127}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30672), sb, str2);
        StringBuilder sb2 = new StringBuilder(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-113, 7, 71, -4, 35, -95, -111, -119, 72, -101, -92, 13, -46, 1, -23, 44, 116, -65}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32469, sb));
        for (String str3 : map.keySet()) {
            O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{35, -53}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14337, sb2, str3);
            sb2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27573), new byte[]{-2, -115}));
            sb2.append(map.get(str3));
            if ((oO0OoOoO0o0Oo0Oo0o + 1) % 2 == 0) {
                switch (63728304 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                    case -1109168157:
                        i = ((oO0OoOoO0o0Oo0Oo0o + 64) & (-2)) + 60;
                        break;
                    case -247108313:
                        i = oO0OoOoO0o0Oo0Oo0o + 228;
                        break;
                    case 26192003:
                        i = ((oO0OoOoO0o0Oo0Oo0o + 134) & (-2)) + 132;
                        break;
                    case 63728304:
                        i = oO0OoOoO0o0Oo0Oo0o + 192;
                        break;
                    case 2022369660:
                        i = oO0OoOoO0o0Oo0Oo0o + 64;
                        break;
                    default:
                        i = oO0OoOoO0o0Oo0Oo0o + 152;
                        break;
                }
                oO0OoOoO0o0Oo0Oo0o = i & (-2);
            }
        }
        JSONArray jSONArrayOptJSONArray = O0o0oOoOo0oOoO0o0O(sb2.toString(), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11005, new byte[]{-55, 115, -55, 113, -55, 96}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17954), new byte[0])).optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22166, new byte[]{121, -116, 121, -120, 121, -98, 121, -118})).optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17007), new byte[]{-43, 44, 106, -55, -75, 35, 90, -36}));
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i2);
            arrayList.add(new oO0O0O0O0oOoO0O0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20219, new byte[]{-69, -61, -69, -37, -69, -45, -69, -23, -69, -40, -69, -44})), jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8037), new byte[]{113, -18, -72, -93, 92, 2, 46, 108, 23, 119, 11, -19, 5, -85, -126, -122})), jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-136), new byte[]{-23, 115, -23, 119, -23, 123, -23, 125, -23, 127, -23, 69, -23, 111, -23, 104, -23, 118})), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24527), new byte[]{62, -44, 62, -52, 62, -60, 62, -2, 62, -44, 62, -62, 62, -55, 62, -60, 62, -40, 62, -64, 62, -37}))));
        }
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(str2, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(arrayList), 9999, 20, 999999);
    }

    public String detailContent(List<String> list) throws JSONException {
        int i = 8;
        JSONObject jSONObjectOptJSONObject = O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21995, new byte[]{-102, -13, -102, -67, -102, -84, -102, -75, -102, -13, -102, -86, -102, -75, -102, -72, -102, -71, -102, -77, -102, -81, -102, -13}) + list.get(0), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21701, new byte[]{-35, -8, -35, -5, -35, -23}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8368), new byte[0])).optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29027), new byte[]{82, 120, 82, 125, 82, 104, 82, 125}));
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.oO0O0O0O0oOoO0O0Oo(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16558), new byte[]{-25, -119, -25, -111, -25, -103, -25, -93, -25, -104, -25, -106, -25, -104, -25, -117, -25, -124})));
        int i2 = 16;
        oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6585, new byte[]{114, 96, 114, 121, 114, 114, 114, 73, 114, 111, 114, 115, 114, 119, 114, 100})));
        oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4996), new byte[]{-24, 1, -24, 25, -24, 17, -24, 43, -24, 18, -24, 0, -24, 20, -24, 17})));
        int i3 = 22;
        oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3581), new byte[]{8, 66, 8, 90, 8, 82, 8, 104, 8, 66, 8, 84, 8, 95, 8, 82, 8, 78, 8, 86, 8, 77})));
        oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21708), new byte[]{63, -57, 63, -33, 63, -41, 63, -19, 63, -44, 63, -41, 63, -61, 63, -39, 63, -53})));
        oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10125), new byte[]{-115, -88, -116, 3}));
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14695, new byte[]{-98, -55, 79, 48, -89, -53, 83, -120, 41, -119, -108, -103, -54, 15, 101, 79, 50, -4})));
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18673, new byte[]{48, 117, 24, 110, 12, 96, -122, 121, 67, 95, 33, -13, 16, -81, 8, 21, -124, 66, -62, 123, -31, 105, 112, -11}));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i4 = 0;
        while (i4 < jSONArrayOptJSONArray.length()) {
            arrayList3.add(Integer.valueOf(i4));
            i4++;
            if ((((oO0OoOoO0o0Oo0Oo0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 422662593;
                oO0OoOoO0o0Oo0Oo0o = (iO0o0oOoOo0oOoO0o0O != 422662593 ? iO0o0oOoOo0oOoO0o0O != 1909810438 ? iO0o0oOoOo0oOoO0o0O != 1921596776 ? oO0OoOoO0o0Oo0Oo0o + 178 : oO0OoOoO0o0Oo0Oo0o + 60 : ((oO0OoOoO0o0Oo0Oo0o + 122) & (-2)) + 146 : oO0OoOoO0o0Oo0Oo0o + 22) & (-2);
            }
        }
        Collections.sort(arrayList3, new oO0o0O0O0o0o0oOo0o(this, jSONArrayOptJSONArray, 3));
        int size = arrayList3.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(((Integer) obj).intValue());
            byte[] bArr = new byte[i3];
            // fill-array-data instruction
            bArr[0] = -121;
            bArr[1] = 72;
            bArr[2] = -121;
            bArr[3] = 85;
            bArr[4] = -121;
            bArr[5] = 76;
            bArr[6] = -121;
            bArr[7] = 74;
            bArr[8] = -121;
            bArr[9] = 92;
            bArr[10] = -121;
            bArr[11] = 91;
            bArr[12] = -121;
            bArr[13] = 98;
            bArr[14] = -121;
            bArr[15] = 82;
            bArr[16] = -121;
            bArr[17] = 82;
            bArr[18] = -121;
            bArr[19] = 95;
            bArr[20] = -121;
            bArr[21] = 84;
            arrayList.add(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17504, bArr)));
            byte[] bArr2 = new byte[i3];
            // fill-array-data instruction
            bArr2[0] = 32;
            bArr2[1] = -16;
            bArr2[2] = -112;
            bArr2[3] = 46;
            bArr2[4] = -56;
            bArr2[5] = 85;
            bArr2[6] = -28;
            bArr2[7] = 98;
            bArr2[8] = 114;
            bArr2[9] = 107;
            bArr2[10] = -71;
            bArr2[11] = 97;
            bArr2[12] = -36;
            bArr2[13] = -35;
            bArr2[14] = 110;
            bArr2[15] = 34;
            bArr2[16] = -73;
            bArr2[17] = 79;
            bArr2[18] = -37;
            bArr2[19] = -12;
            bArr2[20] = 109;
            bArr2[21] = -83;
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17895, bArr2));
            byte[] bArr3 = new byte[i2];
            // fill-array-data instruction
            bArr3[0] = 75;
            bArr3[1] = -56;
            bArr3[2] = 75;
            bArr3[3] = -35;
            bArr3[4] = 75;
            bArr3[5] = -60;
            bArr3[6] = 75;
            bArr3[7] = -34;
            bArr3[8] = 75;
            bArr3[9] = -62;
            bArr3[10] = 75;
            bArr3[11] = -55;
            bArr3[12] = 75;
            bArr3[13] = -56;
            bArr3[14] = 75;
            bArr3[15] = -34;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23172, bArr3));
            ArrayList arrayList4 = new ArrayList();
            int i6 = 0;
            while (i6 < jSONArrayOptJSONArray2.length()) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i6);
                StringBuilder sb = new StringBuilder();
                byte[] bArr4 = new byte[i];
                // fill-array-data instruction
                bArr4[0] = -110;
                bArr4[1] = 16;
                bArr4[2] = -110;
                bArr4[3] = 30;
                bArr4[4] = -110;
                bArr4[5] = 17;
                bArr4[6] = -110;
                bArr4[7] = 24;
                sb.append(jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15830, bArr4)));
                sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14859, new byte[]{-13, 46}));
                sb.append(jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19807), new byte[]{22, 45, 22, 42, 22, 52})));
                sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13563, new byte[]{-124, 60, -62, 126, -31, 95}));
                sb.append(strOptString);
                arrayList4.add(sb.toString());
                i6++;
                i = 8;
            }
            arrayList2.add(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10881), new byte[]{-51, 106}), arrayList4));
            i = 8;
            i2 = 16;
            i3 = 22;
        }
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7690), new byte[]{-21, -115, -21, -115, -21, -115}), arrayList));
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-595), new byte[]{65, -18, 65, -18, 65, -18}), arrayList2));
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String homeContent(boolean r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.NewNox.homeContent(boolean):java.lang.String");
    }

    public String homeVideoContent() throws JSONException {
        JSONArray jSONArrayOptJSONArray = O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4494, new byte[]{14, 81, 14, 30, 14, 12, 14, 20, 14, 85, 14, 21, 14, 25, 14, 15, 14, 31, 14, 16, 14, 21, 14, 1, 14, 27, 14, 28, 14, 30, 14, 2, 14, 65, 14, 94}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-523), new byte[]{-15, -43, -15, -41, -15, -58}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 754, new byte[0])).optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21280), new byte[]{-118, 65, -118, 68, -118, 81, -118, 68})).optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7004), new byte[]{80, -36, 80, -34, 80, -46, 80, -45, 80, -33, 80, -55, 80, -53}));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
            arrayList.add(new oO0O0O0O0oOoO0O0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12202, new byte[]{120, 79, 120, 67})), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17518), new byte[]{99, 88, 99, 86, 99, 89, 99, 80})), jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27060, new byte[]{24, -103, 24, -102, 24, -107, 24, -107, 24, -98, 24, -119, 24, -92, 24, -114, 24, -119, 24, -105})), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-984), new byte[]{80, 119, 80, 99, 80, 102, 80, 115}))));
        }
        arrayList.add(0, new oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24347), new byte[]{-116, 8}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25499), new byte[]{-60, -117, 60, -21, -43, -97, -15, -43, -33, -94, -56, -68}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27126), new byte[0]), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22057), new byte[]{108, 95, -18, -116, 57, 71}) + this.oO0o0o0O0O0oOoOo0o.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24922), new byte[]{46, 61})), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32027), new byte[]{-82, 29, -82, 31})));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public void init(Context context, String str) throws JSONException {
        int i;
        int i2;
        JSONObject jSONObjectOOo0Oo0oO0Oo0O0Oo0;
        int i3;
        int i4;
        int i5;
        super.init(context, str);
        JSONObject jSONObject = new JSONObject();
        byte[] bArr = {111, 7, 111, 8, 111, 4, 111, 12};
        switch (2065036678 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1394685084:
                i = ((oO0OoOoO0o0Oo0Oo0o + 20) & (-2)) + 78;
                break;
            case -302015839:
                i = ((oO0OoOoO0o0Oo0Oo0o + 228) & (-2)) + 28;
                break;
            case 1020877232:
            default:
                i = oO0OoOoO0o0Oo0Oo0o + 152;
                break;
            case 1652362517:
                i = oO0OoOoO0o0Oo0Oo0o + 190;
                break;
            case 2065036678:
                i = oO0OoOoO0o0Oo0Oo0o + 158;
                break;
        }
        oO0OoOoO0o0Oo0Oo0o = i & (-2);
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19042);
        int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1371104522;
        oO0OoOoO0o0Oo0Oo0o = (iO0o0o0oOoO0oOo0OoO2 != 1371104522 ? iO0o0o0oOoO0oOo0OoO2 != 2051667684 ? oO0OoOoO0o0Oo0Oo0o + 222 : ((oO0OoOoO0o0Oo0Oo0o + 148) & (-2)) + 100 : oO0OoOoO0o0Oo0Oo0o + 186) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0o0oOoO0oOo0OoO, bArr);
        switch (2030655491 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1429148986:
                i2 = ((oO0OoOoO0o0Oo0Oo0o + 42) & (-2)) + 128;
                break;
            case -1349198835:
                i2 = ((oO0OoOoO0o0Oo0Oo0o + 56) & (-2)) + 230;
                break;
            case 2030655491:
                i2 = oO0OoOoO0o0Oo0Oo0o + 74;
                break;
            case 2063483732:
                i2 = oO0OoOoO0o0Oo0Oo0o + 68;
                break;
            default:
                i2 = oO0OoOoO0o0Oo0Oo0o + 38;
                break;
        }
        oO0OoOoO0o0Oo0Oo0o = i2 & (-2);
        String strOptString = jSONObject.optString(strOO0o0o0O0O0oOoOo0o);
        byte[] bArr2 = {-77, 27, -77, 11, -77, 26, -77, 27, -77, 24, -77, 1, -77, 31, -77, 8};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1472066412;
        oO0OoOoO0o0Oo0Oo0o = (iOOoO0O0O0o0oOoOoO0 != -2053394473 ? iOOoO0O0O0o0oOoOoO0 != 1472066412 ? oO0OoOoO0o0Oo0Oo0o + 106 : oO0OoOoO0o0Oo0Oo0o + 240 : oO0OoOoO0o0Oo0Oo0o + 198) & (-2);
        String strOptString2 = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3234), bArr2));
        if (!strOptString.isEmpty()) {
            switch ((-1754431512) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                case -1754431512:
                    i3 = oO0OoOoO0o0Oo0Oo0o + 160;
                    break;
                case -1653689362:
                    i3 = ((oO0OoOoO0o0Oo0Oo0o + 184) & (-2)) + 132;
                    break;
                case 1793492098:
                    i3 = oO0OoOoO0o0Oo0Oo0o + 18;
                    break;
                case 2093878132:
                    i3 = ((oO0OoOoO0o0Oo0Oo0o + 236) & (-2)) + 214;
                    break;
                default:
                    i3 = oO0OoOoO0o0Oo0Oo0o + 4;
                    break;
            }
            oO0OoOoO0o0Oo0Oo0o = i3 & (-2);
            if (!strOptString2.isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                this.o0Oo0o0O0o0o0o0O0o = jSONObject2;
                byte[] bArr3 = {-125, 28};
                int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9973;
                switch ((-2014128051) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                    case -2014128051:
                        i4 = oO0OoOoO0o0Oo0Oo0o + 10;
                        break;
                    case -799861153:
                        i4 = ((oO0OoOoO0o0Oo0Oo0o + 108) & (-2)) + 72;
                        break;
                    case -547629673:
                        i4 = oO0OoOoO0o0Oo0Oo0o + 116;
                        break;
                    case 108200709:
                        i4 = ((oO0OoOoO0o0Oo0Oo0o + 250) & (-2)) + 202;
                        break;
                    case 182306822:
                        i4 = ((oO0OoOoO0o0Oo0Oo0o + 188) & (-2)) + 154;
                        break;
                    default:
                        i4 = oO0OoOoO0o0Oo0Oo0o + 88;
                        break;
                }
                oO0OoOoO0o0Oo0Oo0o = i4 & (-2);
                String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iOOoO0O0O0o0oOoOoO02, bArr3);
                switch ((-1578812878) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                    case -2008034466:
                        i5 = oO0OoOoO0o0Oo0Oo0o + 110;
                        break;
                    case -1578812878:
                        i5 = oO0OoOoO0o0Oo0Oo0o + 136;
                        break;
                    case -358283174:
                        i5 = ((oO0OoOoO0o0Oo0Oo0o + 92) & (-2)) + 154;
                        break;
                    case 32408055:
                        i5 = oO0OoOoO0o0Oo0Oo0o + 164;
                        break;
                    case 1521272086:
                        i5 = ((oO0OoOoO0o0Oo0Oo0o + 246) & (-2)) + 56;
                        break;
                    default:
                        i5 = oO0OoOoO0o0Oo0Oo0o + 66;
                        break;
                }
                oO0OoOoO0o0Oo0Oo0o = i5 & (-2);
                jSONObject2.put(strOO0o0O0O0o0o0oOo0o, strOptString);
                JSONObject jSONObject3 = this.o0Oo0o0O0o0o0o0O0o;
                byte[] bArr4 = {-94, -124};
                int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1326);
                int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1140685800;
                oO0OoOoO0o0Oo0Oo0o = (iO0O0oO0O0oO0O0o0Oo2 != -499401115 ? iO0O0oO0O0oO0O0o0Oo2 != 1140685800 ? oO0OoOoO0o0Oo0Oo0o + 34 : oO0OoOoO0o0Oo0Oo0o + 166 : ((oO0OoOoO0o0Oo0Oo0o + 170) & (-2)) + 4) & (-2);
                jSONObject3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0O0oO0O0oO0O0o0Oo, bArr4), strOptString2);
            }
        }
        JSONObject jSONObject4 = new JSONObject(new String(MyCrypto.extDe(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23377), new byte[]{28, 30, 28, 27, 28, 14, 28, 27})))));
        this.O0OoO0OoOoOo0oO0oO = jSONObject4.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24011), new byte[]{46, -123, 46, -126, 46, -98, 46, -103}));
        jSONObject4.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17763), new byte[]{-38, -84, -19, 25, -10, -37, -5, 61, -3, -43}));
        this.O0O0o0OoOo0oO0oO0o = jSONObject4.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 216, new byte[]{-67, 41, 94, -51, -81, 53, -41, -64, -21, -76, 117, -115, 58, -112}));
        this.o0o0o0oOoO0oOo0OoO = jSONObject4.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10770), new byte[]{-17, -86, -17, -80, -17, -66, -17, -73, -17, -72, -17, -83, -17, -84, -17, -85, -17, -68}));
        this.O0o0oOoOo0oOoO0o0O = jSONObject4.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27353), new byte[]{61, -14, 61, -2, 61, -11, 61, -12}));
        this.O0oOoOoO0O0O0O0o0O = jSONObject4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28932), new byte[]{-118, 68, -118, 86, -118, 66, -118, 66, -118, 95, -118, 88, -118, 90}));
        String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23715), new byte[]{-1, -14, -1, -12, -1, -30, -1, -11, -1, -86, -1, -26, -1, -32, -1, -30, -1, -23, -1, -13});
        String strO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15163, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(130, "彩紋㻈鼰俀Ꞻ펊\ue9da\uf4cf穓㴎麿콧\ue7ce\uf383女ﲛ縔㽘ᾥ\u0fef螤쎣憬냜\ud817\uec6f癷뭠\udde9溦띁寿궋훌\ueb47疌몂\udd5a\uee97\uf737範㶽麎콕\ue7f7玼릍\udcd7\uee34\uf76e箾㶗黎콓柸뎬妞겛혞\ueb6a痻㪭鴬컚札㎃駠쳛\ue640\uf314禬볠幖꼆垹⯤ᖭ\u0abbԭ英섒悃ぷᡇ豼䙡ꍠ冢⢆鐅쩓\ue573\uf2e3祯벃帟꽧埌ꯥ헔\ueadc\uf549煮ﴓ绀㼵ῂ边䞏⏚釋䣈\u243b鈎䤫꒷퉧楰㓰騮쵅曠㌠ᦋ\u0ce4ٙ茀䆴ꃼ"));
        HashMap map = this.oO0o0O0O0o0o0oOo0o;
        map.put(strOO0o0o0O0O0oOoOo0o2, strO0O0oO0O0oO0O0o0Oo);
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23498), new byte[]{46, -102, 46, -49, 46, -125, 46, -110, 46, -110, 46, -49, 46, -110, 46, -125, 46, -127, 46, -119, 46, -125, 46, -123, 46, -121}), this.O0O0o0OoOo0oO0oO0o);
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24141), new byte[]{59, 91, 59, 15, 59, 64, 59, 80, 59, 87, 59, 11, 59, 86, 59, 77, 59, 76, 59, 68, 59, 72, 59, 92, 59, 90, 59, 92, 59, 72}), this.o0o0o0oOoO0oOo0OoO);
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18604, new byte[]{19, -106, 19, -62, 19, -115, 19, -99, 19, -102, 19, -58, 19, -98, 19, -116, 19, -108, 19, -108, 19, -115, 19, -118, 19, -116, 19, -50, 19, -125, 19, -114, 19, -102, 19, -102}), this.O0o0oOoOo0oOoO0o0O);
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19457), new byte[]{60, 1, -98, 17, -49, 127, 103, -1, -77, -73, 89, -50, 44, -121, 22, 29, 11, 78, -123, -19, 66, -90, -95, 8, -48, -35, 104, 116, 52, 66, -102, 119, -51, 102, 102, -32}), this.O0oOoOoO0O0O0O0o0O);
        this.oO0o0o0O0O0oOoOo0o = O0O0o0OoOo0oO0oO0o();
        O0oOoOoO0O0O0O0o0O();
        try {
            if (this.OoO0oOoO0O0Oo0oO0o) {
                jSONObjectOOo0Oo0oO0Oo0O0Oo0 = o0o0oO0o0O0O0OoOo0(1);
            } else {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8080), new byte[]{-26, 66, -26, 77, -26, 65, -26, 73}), this.oO0o0o0O0O0oOoOo0o.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6967), new byte[]{-112, -23})));
                jSONObject5.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3865), new byte[]{-62, -91, -62, -75, -62, -92, -62, -91, -62, -90, -62, -65, -62, -95, -62, -74}), this.oO0o0o0O0O0oOoOo0o.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20366, new byte[]{74, -3})));
                jSONObjectOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2754, new byte[]{-115, 43, -115, 100, -115, 118, -115, 110, -115, 47, -115, 96, -115, 119, -115, 119, -115, 100, -115, 34, -115, 98, -115, 96, -115, 111, -115, 96, -115, 100}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20427, new byte[]{9, -49, -124, -128, -62, 52, -31, 103}), jSONObject5.toString());
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectOOo0Oo0oO0Oo0O0Oo0.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1384), new byte[]{-1, -25, -1, -96, -1, -108, -1, -111}));
            this.o0o0oO0o0O0O0OoOo0 = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27706, new byte[]{105, 37, -76, -63, -38, 50, -19, 77, 118, -25, -69, 57, -35, -6, -18, -90, 119, 6, -69, -33, 93, -65, -82, -125}));
            this.o0o0o0OoOo0o0oO0oO = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31808), new byte[]{-27, 41, -27, 62, -27, 61, -27, 41, -27, 62, -27, 40, -27, 51, -27, 4, -27, 47, -27, 52, -27, 48, -27, 62, -27, 53}));
            this.o0OoOoOo0O0OoOoOo0 = new JSONObject(new String(Base64.decode(this.o0o0oO0o0O0O0OoOo0.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21853, new byte[]{-10, 55, -10, 69}))[1], 0), StandardCharsets.UTF_8)).optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13807), new byte[]{-18, -110, -9, 3, -5, -51}));
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18398), new byte[]{26, -69, 26, -67, 26, -85, 26, -68}));
            this.o0OoO0o0Oo0o0o0OoO = String.valueOf(jSONObjectOptJSONObject2.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7431), new byte[]{18, -62, -119, 49})));
            String strOptString3 = jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7514, new byte[]{49, -13, 24, -85, 12, 17, 6, 111, -125, 125, -63, -12, 96, -74, -80, 10, 88, 67, 44, 125, -106, 127, 75, 89, -91, -30, -46, -75}));
            if (strOptString3.isEmpty()) {
                oO0o0O0O0o0o0oOo0o();
            } else {
                this.O0oOo0OoOo0o0o0o0o = oOoO0O0O0o0oOoOoO0(strOptString3);
            }
        } catch (Exception unused) {
            o0OoO0oO0oOoO0O0oO();
        }
    }

    public final void o0OoO0oO0oOoO0O0oO() {
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.Oo0OoO0O0o0OoO0O0o(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(this.O0OoO0OoOoOo0oO0oO + this.O0O0o0OoOo0oO0oO0o));
    }

    public final JSONObject o0o0oO0o0O0O0OoOo0(int i) throws Exception {
        try {
            JSONObject jSONObjectOptJSONObject = O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3124, new byte[]{103, -48, 103, -97, 103, -115, 103, -107, 103, -44, 103, -103, 103, -104, 103, -120, 103, -125, 103, -107, 103, -99, 103, -107, 103, -36, 103, -128, 103, -98, 103, -124, 103, -114, 103, -102, 103, -120}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24579), new byte[]{-88, 19, -44, 111, 106, 65}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18487), new byte[0])).optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13970), new byte[]{-13, 4, -13, 1, -13, 20, -13, 1}));
            HashMap map = new HashMap();
            new Random().nextBytes(new byte[16]);
            String str = System.currentTimeMillis() + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13851, new byte[0]);
            map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18492, new byte[]{41, 67, 41, 89, 41, 87, 41, 94}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.ngrSign(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12210), new byte[]{60, -13, 30, 86, 15, 82, -121, -88, -61, -7, 97, -124, 48, -107, 24, 31, -116, 15, -58, 120, 99, 56, -79, -28, 88, -94, -84, 85, 86, 2, -85, 42, -43, -24, 106, -9, -75, 90, 90, -45, 45, 107, -106, -100, -53, 101, -27, -102, -14, -29, 121, 9, 60, -115, -98, 110}), str.getBytes(), oO0Oo0o0oO0o0Oo0Oo.o0o0oO0o0O0O0OoOo0())));
            map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13449), new byte[]{-61, 9, -61, 20, -61, 16, -61, 24, -61, 14, -61, 9, -61, 28, -61, 16, -61, 13}), str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19906, new byte[]{-54, -2, -54, -14, -54, -8, -54, -20}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10295, new byte[]{70, 116, -93, 108, -47, -11, -24, -95}));
            jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4812, new byte[]{-109, 23, -109, 18}), jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10247), new byte[]{8, 115, 4, 110, -126, 116, 65, 119, -96, -28, -48, 50, 104, 127, -76, 121, 90, 101, -83, 101, -42, -27, 107, 36})));
            jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31757, new byte[]{101, 78, 101, 69}), jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14034, new byte[]{-111, 24, -111, 5, -111, 27, -111, 2, -111, 10, -111, 54, -111, 3, -111, 6, -111, 5, -111, 2, -111, 3})));
            int iOptInt = new JSONObject(O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28650, new byte[]{-72, -114, -72, -109, -72, -112, -72, -107, -72, -40, -72, -52, -72, -49, -72, -116, -72, -105, -72, -101, -72, -102, -72, -37, -72, -36, -72, -45, -72, -48, -72, -57, -72, -114, -72, -114, -72, -114, -72, -38, -72, -111, -72, -110, -72, -128, -72, -123, -72, -99, -72, -105, -72, -99}), jSONObject.toString(), map).o0OoO0oO0oOoO0O0oO()).optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24146), new byte[]{27, 3, 27, 20, 27, 2, 27, 4, 27, 29, 27, 5}));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25884, new byte[]{75, -80, 37, -114, 18, -102, -119, 30}), this.oO0o0o0O0O0oOoOo0o.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4134, new byte[]{69, -17})));
            jSONObject2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4004), new byte[]{-82, 80, -82, 65, -82, 83, -82, 83, -82, 87, -82, 79, -82, 82, -82, 68}), this.oO0o0o0O0O0oOoOo0o.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13539), new byte[]{13, 40})));
            jSONObject2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31750), new byte[]{-95, 59, 80, -60, -88, 33, 84, 90, -86, 99, -43, 101, -22, -9, 117, 38, 58, -2, 29, 51, 14, -57, 7, 58, -125, -52, 65, -68, 32, -104, 16, 24, -120, 91, 68, 105, -94, 103, 81, 104, 40, -19}), this.oO0o0o0O0O0oOoOo0o.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31051), new byte[]{10, 84})));
            jSONObject2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21883, new byte[]{52, -66, -102, 15, -51, 71, -26, -17, 115, 46, -71, -50, 92, -78, -82, 54, -41, 93, 107, -2}), jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17585), new byte[]{-39, -125, -39, -113})));
            jSONObject2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1688, new byte[]{-2, 28, 127, 94, 63, -17, -97, -69, -49, -124, -25, -101, 115, -104, -71, -93, -36, -97, -18, 17, 119, 88, 59, -13, -99, -86}), iOptInt);
            jSONObject2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5774, new byte[]{9, 19, 9, 16, 9, 2, 9, 7, 9, 23, 9, 29, 9, 23, 9, 40, 9, 12, 9, 11, 9, 27, 9, 24, 9, 23}), O0OoO0OoOoOo0oO0oO(iOptInt));
            JSONObject jSONObjectOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16435, new byte[]{63, 0, 63, 78, 63, 95, 63, 70, 63, 0, 63, 78, 63, 90, 63, 91, 63, 71, 63, 0, 63, 93, 63, 74, 63, 72, 63, 70, 63, 92, 63, 91, 63, 74, 63, 93}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17046, new byte[]{119, -33, 119, -64, 119, -36, 119, -37}), jSONObject2.toString());
            if (jSONObjectOOo0Oo0oO0Oo0O0Oo0.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6367), new byte[]{-56, 33, 100, 78, 50, 116, 25, 109})) == 0) {
                return jSONObjectOOo0Oo0oO0Oo0O0Oo0;
            }
            boolean z = jSONObjectOOo0Oo0oO0Oo0O0Oo0.optInt(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3846, new byte[]{0, -88, 0, -91, 0, -83, 0, -83})) == 429;
            if (z) {
                O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3102), new byte[]{-67, 113, -128, 21, -120, -88, 92, -68, 46, -107, 90, 110, -125, -98, -78, -5, -47, -48, -47, -23}));
            }
            if (i > 3 || z) {
                throw new Exception(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15459, new byte[]{-113, 111, -78, 11, -70, -74, 110, -94}));
            }
            return o0o0oO0o0O0O0OoOo0(i + 1);
        } catch (Exception e) {
            o0OoO0oO0oOoO0O0oO();
            throw e;
        }
    }

    public final void oO0O0O0O0oOoO0O0Oo() throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1043), new byte[]{10, 74, 5, 121, 2, -24, 1, 53, 0, -58, 0, 34, -128, 64, 64, 75, -96, 126, -48, 106, 104, 105, 52, 100, -102, 110}), this.o0o0o0OoOo0o0oO0oO);
        JSONObject jSONObjectOptJSONObject = oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8208), new byte[]{-61, -77, -61, -4, -61, -18, -61, -10, -61, -73, -61, -8, -61, -17, -61, -17, -61, -4, -61, -70, -61, -28, -61, -14, -61, -10, -61, -29, -61, -9, -61, -32, -61, -28}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31048, new byte[]{-22, 57, -22, 39, -22, 56, -22, 62}), jSONObject.toString()).optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31224, new byte[]{-95, -44, -48, -71, -24, 24, -12, 87}));
        if (jSONObjectOptJSONObject != null) {
            this.o0o0oO0o0O0O0OoOo0 = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15867), new byte[]{46, 124, 46, 126, 46, 126, 46, 120, 46, 110, 46, 110, 46, 66, 46, 105, 46, 114, 46, 118, 46, 120, 46, 115}));
            this.o0o0o0OoOo0o0oO0oO = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28138, new byte[]{-71, -33, 92, -77, -82, 13, -41, 71, -21, -1, -11, -66, -6, -114, 125, 44, 62, -51, -97, 51, 79, -59, -89, -78, 83, -123}));
        }
    }

    public final void oO0o0O0O0o0o0oOo0o() throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1369), new byte[]{-64, -23, 96, 61, 48, 66, -104, 97, -52, 86, 102, 109, -77, 102}), this.o0OoO0o0Oo0o0o0OoO);
        oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29027, new byte[]{-76, 125, -76, 50, -76, 32, -76, 56, -76, 121, -76, 33, -76, 34, -76, 122, -76, 57, -76, 58, -76, 52, -76, 53, -76, 60, -76, 62, -76, 63, -76, 54}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14964), new byte[]{59, -53, 59, -44, 59, -56, 59, -49}), jSONObject.toString());
        JSONObject jSONObjectOptJSONObject = oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10075, new byte[]{-110, -23, -110, -90, -110, -76, -110, -84, -110, -19, -110, -75, -110, -87, -110, -79, -110, -31, -110, -68, -110, -72, -110, -84, -110, -66, -110, -66, -110, -69}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14842), new byte[]{44, 81, 44, 83, 44, 66}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12982, new byte[0])).optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29769, new byte[]{-27, 22, -27, 18, -27, 4, -27, 16}));
        if (jSONObjectOptJSONObject != null) {
            this.O0oOo0OoOo0o0o0o0o = oOoO0O0O0o0oOoOoO0(jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23191), new byte[]{-111, -38, -111, -57, -111, -49, -111, -42, -111, -51, -111, -38, -111, -52, -111, -32, -111, -34, -111, -53})));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x03bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject oOo0Oo0oO0Oo0O0Oo0(java.lang.String r17, java.lang.String r18, java.lang.String r19) throws org.json.JSONException, javax.crypto.BadPaddingException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        /*
            Method dump skipped, instructions count: 1639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.NewNox.oOo0Oo0oO0Oo0O0Oo0(java.lang.String, java.lang.String, java.lang.String):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String playerContent(java.lang.String r11, java.lang.String r12, java.util.List<java.lang.String> r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.NewNox.playerContent(java.lang.String, java.lang.String, java.util.List):java.lang.String");
    }

    public String searchContent(String str, boolean z, String str2) throws JSONException {
        StringBuilder sb = new StringBuilder();
        sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17575), new byte[]{-17, -100, -17, -46, -17, -61, -17, -38, -17, -100, -17, -64, -17, -42, -17, -46, -17, -63, -17, -48, -17, -37, -17, -116, -17, -40, -17, -42, -17, -54, -17, -60, -17, -36, -17, -63, -17, -41, -17, -114}));
        sb.append(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str));
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-45, -19, -45, -69, -45, -86, -45, -84, -45, -82, -45, -10}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30887), sb, str2);
        JSONArray jSONArrayOptJSONArray = O0o0oOoOo0oOoO0o0O(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-114, 66, -114, 8, -114, 13, -114, 9, -114, 13, -114, 16, -114, 89, -114, 86, -114, 84}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19310, sb), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22335), new byte[]{-52, 75, -52, 73, -52, 88}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23584, new byte[0])).optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31611, new byte[]{-108, 117, -108, 112, -108, 101, -108, 112})).optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25967, new byte[]{-72, 26, -72, 30, -72, 7, -72, 1}));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
            arrayList.add(new oO0O0O0O0oOoO0O0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27162, new byte[]{71, 36, 71, 61, 71, 54, 71, 13, 71, 59, 71, 54})), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21510, new byte[]{91, 11, 91, 19, 91, 27, 91, 33, 91, 23, 91, 25, 91, 22, 91, 31})), jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17158), new byte[]{62, -99, 31, 23, 15, -36, 7, -71, 3, -118, 1, -88, -128, -114, -64, 15, 96, 82})), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6113), new byte[]{42, 106, 42, 114, 42, 122, 42, 64, 42, 106, 42, 124, 42, 119, 42, 122, 42, 102, 42, 126, 42, 101}))));
        }
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(str2, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(arrayList), 0, 0, 0);
    }

    public String searchContent(String str, boolean z) {
        return searchContent(str, z, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1904), new byte[]{62, -52}));
    }
}
