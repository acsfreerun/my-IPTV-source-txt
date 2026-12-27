package com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.spider.MyCrypto;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0O0oO0O0oO0O0o0Oo;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0OoO0o0Oo0o0o0OoO;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.google.gson.JsonObject;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0OoO0OoOoOo0oO0oO {
    public final Serializable O0OoO0OoOoOo0oO0oO;
    public final Object O0o0oOoOo0oOoO0o0O;
    public final Object O0oOoOoO0O0O0O0o0O;
    public final String o0OoO0oO0oOoO0O0oO;
    public Object o0o0o0oOoO0oOo0OoO;
    public final Object oOo0Oo0oO0Oo0O0Oo0;

    public O0OoO0OoOoOo0oO0oO(String str) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32729), new byte[]{40, -42, 40, -50, 40, -54, 40, -46, 40, -28});
        SecureRandom secureRandom = O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
        String strConcat = strOO0o0o0O0O0oOoOo0o.concat(oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.sha256(str.getBytes(StandardCharsets.UTF_8))).substring(0, 24));
        this.o0OoO0oO0oOoO0O0oO = strConcat;
        StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strConcat);
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27418, new byte[]{70, 106, 70, 57, 70, 52, 70, 53, 70, 62, 70, 36, 70, 57, 70, 36, 70, 41}));
        String strOoO0O0OoOo0oOoO0Oo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(sbOO0oO0oOo0oO0oO0Oo.toString());
        if (strOoO0O0OoOo0oOoO0Oo != null) {
            JsonObject asJsonObject = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(strOoO0O0OoOo0oOoO0Oo).getAsJsonObject();
            this.O0oOoOoO0O0O0O0o0O = KeyFactory.getInstance(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10811, new byte[]{-53, 71, 101, -62})).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(asJsonObject.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1718, new byte[]{105, 24, 105, 27, 105, 3, 105, 29, 105, 13, 105, 25, 105, 11, 105, 48, 105, 11, 105, 4, 105, 27})).getAsString(), 2)));
            String strOoOo0Oo0Oo0o0o0Oo0 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{37, 27, -110, -64, -55, 56, -28, -63, 114, 63, -71, 72, -36, -54, 110, 33, -73, 64, -37, -21}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13017, asJsonObject);
            this.O0o0oOoOo0oOoO0o0O = strOoOo0Oo0Oo0o0o0Oo0;
            this.o0o0o0oOoO0oOo0OoO = Base64.decode(strOoOo0Oo0Oo0o0o0Oo0, 2);
            this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{105, 70, 105, 71, 105, 84, 105, 75, 105, 65, 105, 71, 105, 125, 105, 75, 105, 70}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12512), asJsonObject);
            this.oOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.Oo0Oo0o0O0Oo0O0O0o(new byte[]{10, 48, 10, 49, 10, 34, 10, 61, 10, 55, 10, 49, 10, 11, 10, 50, 10, 36}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32566, asJsonObject);
            return;
        }
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31241, new byte[]{-47, 14, 104, -26}));
        keyPairGenerator.initialize(new ECGenParameterSpec(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31321), new byte[]{55, 12, 55, 27, 55, 30, 55, 12, 55, 73, 55, 79, 55, 79, 55, 10, 55, 70})));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        String strOoO0oOoO0O0Oo0oO0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        this.oOo0Oo0oO0Oo0O0Oo0 = strOoO0oOoO0O0Oo0oO0o;
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        this.O0oOoOoO0O0O0O0o0O = privateKey;
        byte[] encoded = keyPairGenerateKeyPair.getPublic().getEncoded();
        this.o0o0o0oOoO0oOo0OoO = encoded;
        String strConcat2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12849), new byte[]{-81, -3, -81, -1, -81, -88, -81, -27, -81, -19, -81, -26, -81, -84}).concat(strOoO0oOoO0O0Oo0oO0o.substring(0, 16));
        this.O0OoO0OoOoOo0oO0oO = strConcat2;
        String strEncodeToString = Base64.encodeToString(encoded, 2);
        this.O0o0oOoOo0oOoO0o0O = strEncodeToString;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1463), new byte[]{-108, 30, -108, 29, -108, 5, -108, 27, -108, 11, -108, 31, -108, 13, -108, 54, -108, 13, -108, 2, -108, 29}), Base64.encodeToString(privateKey.getEncoded(), 2));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12220), new byte[]{-74, -73, 91, 22, 45, -45, 22, -76, -117, 5, -59, -43, 98, -124, 49, 6, 24, -45, 12, 34}), strEncodeToString);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16968, new byte[]{-116, 55, -58, 76, -29, 98, -15, -29, -8, -90, 124, 7, -66, 110, 95, 126, -81, -4}), strOoO0oOoO0O0Oo0oO0o);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6720, new byte[]{-103, -61, -103, -61, -103, -45, -103, -51, -103, -64, -103, -57, -103, -2, -103, -55, -103, -53}), strConcat2);
        StringBuilder sb = new StringBuilder();
        sb.append(strConcat);
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-19, 3, -10, -11, 123, 42, 61, -62, -98, -67, -49, 29, -25, -35, 115, -82, -71, -108}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2573, sb), jsonObject.toString());
    }

    public static void o0OoO0oO0oOoO0O0oO(O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO) {
        Activity activity;
        String[] strArr;
        String strOO0o0O0O0o0o0oOo0o;
        String str;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O) o0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O;
        Activity activity2 = (Activity) o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0;
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setVisibility(8);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O2 = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O) o0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O;
        TextView textView = new TextView(activity2);
        textView.setText(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17898, new byte[]{2, -69, -16, 90, -59, 111, -58, -68}));
        TextView textView2 = new TextView(activity2);
        String str2 = o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO;
        textView2.setText(TextUtils.isEmpty(str2) ? com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2799), new byte[]{46, 27, -22, -23, 11, -115, 122, 36, 104, 14, -79, -16}) : com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{26, 46, 23, 48, 18, -94, 17, 112, -70, 103}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11448, new StringBuilder(), str2));
        LinearLayout linearLayoutOoO0oOoO0O0Oo0oO0o = o0o0oOoOo0oOoO0o0O2.OoO0oOoO0O0Oo0oO0o(textView, textView2, null);
        String[] strArr2 = (String[]) o0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO;
        LinearLayout linearLayoutO0Oo0o0O0o0o0o0O0o = o0o0oOoOo0oOoO0o0O2.o0Oo0o0O0o0o0o0O0o();
        boolean z = false;
        int i = 0;
        while (i < strArr2.length) {
            String str3 = strArr2[i];
            if (TextUtils.isEmpty(str3)) {
                activity = activity2;
                strArr = strArr2;
                str = str2;
            } else {
                LinearLayout linearLayoutOO0o0o0O0O0oOoOo0o = o0o0oOoOo0oOoO0o0O2.oO0o0o0O0O0oOoOo0o(i == strArr2.length - 1, z);
                LinearLayout linearLayout2 = new LinearLayout(activity2);
                linearLayout2.setOrientation(1);
                TextView textView3 = new TextView(activity2);
                textView3.setText(str3);
                textView3.setTextColor(-14540254);
                textView3.setTextSize(2, 14.0f);
                textView3.setTypeface(Typeface.DEFAULT_BOLD);
                boolean zEquals = str3.equals(str2);
                TextView textView4 = new TextView(activity2);
                if (zEquals) {
                    activity = activity2;
                    strArr = strArr2;
                    strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15876), new byte[]{-102, -1, -105, -32, -118, -47, -80, -121, -117, -123});
                } else {
                    activity = activity2;
                    strArr = strArr2;
                    strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24851, new byte[]{54, 100, -14, -107, -125, -80, -117, -71, 38, 93, -79, -45, 74, -60, 90, -128});
                }
                textView4.setText(strOO0o0O0O0o0o0oOo0o);
                textView4.setTextColor(-7631989);
                textView4.setTextSize(2, 11.0f);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int i2 = 6;
                str = str2;
                layoutParams.topMargin = o0o0oOoOo0oOoO0o0O2.oO0oO0oOo0oO0oO0Oo(6);
                linearLayout2.addView(textView3);
                linearLayout2.addView(textView4, layoutParams);
                linearLayoutOO0o0o0O0O0oOoOo0o.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayoutOO0o0o0O0O0oOoOo0o.addView(o0o0oOoOo0oOoO0o0O2.O0oOoOoO0O0O0O0o0O(zEquals ? com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11716, new byte[]{-7, 31, -12, 0}) : com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15595, new byte[]{121, 72, -117, -87}), zEquals));
                linearLayoutOO0o0o0O0O0oOoOo0o.setOnClickListener(new o0O0oO0O0oO0O0o0Oo(o0OoO0OoOoOo0oO0oO, str3, i2));
                linearLayoutO0Oo0o0O0o0o0o0O0o.addView(linearLayoutOO0o0o0O0O0oOoOo0o);
            }
            i++;
            strArr2 = strArr;
            activity2 = activity;
            str2 = str;
            z = false;
        }
        AlertDialog alertDialogO0o0o0OoOo0o0oO0oO = o0o0oOoOo0oOoO0o0O.o0o0o0OoOo0o0oO0oO(o0o0oOoOo0oOoO0o0O2.oO0OoOoO0o0Oo0Oo0o(linearLayoutOoO0oOoO0O0Oo0oO0o, linearLayoutO0Oo0o0O0o0o0o0O0o, linearLayout), new o0OoO0o0Oo0o0o0OoO(4, o0OoO0OoOoOo0oO0oO), false);
        o0OoO0OoOoOo0oO0oO.o0o0o0oOoO0oOo0OoO = alertDialogO0o0o0OoOo0o0oO0oO;
        com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO = alertDialogO0o0o0OoOo0o0oO0oO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public O0OoO0OoOoOo0oO0oO(Activity activity, String[] strArr, String str, com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        this.oOo0Oo0oO0Oo0O0Oo0 = activity;
        this.O0OoO0OoOoOo0oO0oO = strArr;
        this.o0OoO0oO0oOoO0O0oO = str;
        this.O0o0oOoOo0oOoO0o0O = o0O0o0OoOo0oO0oO0o;
        this.O0oOoOoO0O0O0O0o0O = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(activity, -11890462);
    }
}
