package com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.MyCrypto;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0o0o0OoOo0o0oO0oO;
import com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0o0o0oOoO0oOo0OoO;
import com.github.catvod.spider.merge.o0OoOoOo0O0OoOoOo0.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.OoO0oO0O0oO0O0oO0o;
import com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo;
import com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.Call;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oOo0Oo0oO0Oo0O0Oo0 implements com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO, o0O0oO0O0oO0O0o0Oo {
    public static O0O0o0OoOo0oO0oO0o O0O0o0OoOo0oO0oO0o;
    public static volatile oOo0Oo0oO0Oo0O0Oo0 O0oOoOoO0O0O0O0o0O;
    public static EditText o0o0o0oOoO0oOo0OoO;
    public Object O0OoO0OoOoOo0oO0oO;
    public Object O0o0oOoOo0oOoO0o0O;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public Object oOo0Oo0oO0Oo0O0Oo0;

    public oOo0Oo0oO0Oo0O0Oo0(Activity activity) {
        this.o0OoO0oO0oOoO0O0oO = 6;
        this.oOo0Oo0oO0Oo0O0Oo0 = activity;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iO0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(activity, 16);
        layoutParams.setMargins(iO0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(activity, 20), iO0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(activity, 8));
        linearLayout.setLayoutParams(layoutParams);
        this.O0OoO0OoOoOo0oO0oO = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setBackground(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(activity, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22604), new byte[]{51, 11, 51, 25, 51, 26, 51, 27, 51, 28, 51, 29, 51, 30, 51, 31, 51, 16}), 28, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0(activity)));
        int iO0oOoOoO0O0O0O0o0O2 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(activity, 12);
        linearLayout2.setPadding(iO0oOoOoO0O0O0O0o0O2, iO0oOoOoO0O0O0O0o0O2, iO0oOoOoO0O0O0O0o0O2, iO0oOoOoO0O0O0O0o0O2);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        final EditText editText = new EditText(activity);
        editText.setBackground(null);
        editText.setHint(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19604), new byte[]{-36, -27, 24, -72, -42, -63, -115, -72, -115, -72, -115, -72}));
        editText.setTextSize(14.0f);
        editText.setGravity(17);
        editText.setTextColor(Color.parseColor(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0(activity)));
        editText.setHintTextColor(Color.parseColor(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21768), new byte[]{-73, -64, 91, -55, 45, -64, 22, -60, -117, 70, -59, -121, 98, -25})));
        editText.setPadding(0, 0, 0, 0);
        editText.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        editText.setInputType(524289);
        editText.setMaxLines(1);
        editText.setHorizontallyScrolling(true);
        editText.setImeOptions(268435459);
        editText.setOnEditorActionListener(new oO0o0O0O0o0o0oOo0o(0, this));
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.o0o0oO0o0O0O0OoOo0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                EditText editText2 = editText;
                if (z) {
                    editText2.setElevation(o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O((Context) this.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0, 2));
                } else {
                    editText2.setElevation(0.0f);
                }
            }
        });
        o0o0o0oOoO0oOo0OoO = editText;
        ImageView imageView = new ImageView(activity);
        int iO0oOoOoO0O0O0O0o0O3 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(activity, 26);
        imageView.setImageDrawable(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(activity, iO0oOoOoO0O0O0O0o0O3, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(activity)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setBackgroundResource(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(activity));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iO0oOoOoO0O0O0O0o0O3, iO0oOoOoO0O0O0O0o0O3);
        layoutParams2.setMargins(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(activity, 10), 0, 0, 0);
        imageView.setLayoutParams(layoutParams2);
        imageView.setFocusable(true);
        imageView.setFocusableInTouchMode(false);
        imageView.setOnFocusChangeListener(new oOoO0O0O0o0oOoOoO0(0, this));
        imageView.setOnClickListener(new o0o0o0OoOo0o0oO0oO(6, this));
        imageView.setOnLongClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O(4, this));
        this.O0o0oOoOo0oOoO0o0O = imageView;
        linearLayout2.addView(o0o0o0oOoO0oOo0OoO);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(imageView);
    }

    public static void O0O0o0Oo0oOoO0oOoO() {
        String strTrim = o0o0o0oOoO0oOo0OoO.getText().toString().trim();
        if (strTrim.isEmpty()) {
            O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3200, new byte[]{-98, -14, -102, -106, 68, 96, 68, 118, -128, 43, 78, 82}));
        } else {
            O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o;
            if (o0O0o0OoOo0oO0oO0o != null) {
                ((O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).O0OoOoO0OoO0o0O0Oo(new oO0O0O0O0oOoO0O0Oo(strTrim));
            }
        }
    }

    public static String O0OoO0o0o0oOo0oO0O(byte[] bArr) {
        return Oo0O0O0oOo0O0OoO0o(Base64.encodeToString(bArr, 11), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-152), new byte[]{-55, 75, -55, 72, -55, 73, -55, 78, -55, 79, -55, 76, -55, 77, -55, 66, -55, 67, -55, 64, -55, 65, -55, 70, -55, 71, -55, 68, -55, 69, -55, 90, -55, 91, -55, 88, -55, 89, -55, 94, -55, 95, -55, 92, -55, 93, -55, 82, -55, 83, -55, 80, -55, 107, -55, 104, -55, 105, -55, 110, -55, 111, -55, 108, -55, 109, -55, 98, -55, 99, -55, 96, -55, 97, -55, 102, -55, 103, -55, 100, -55, 101, -55, 122, -55, 123, -55, 120, -55, 121, -55, 126, -55, 127, -55, 124, -55, 125, -55, 114, -55, 115, -55, 112, -55, 58, -55, 59, -55, 56, -55, 57, -55, 62, -55, 63, -55, 60, -55, 61, -55, 50, -55, 51, -55, 39, -55, 85}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30966), new byte[]{117, -62, 117, -63, 117, -64, 117, -49, 117, -50, 117, -51, 117, -52, 117, -53, 117, -54, 117, -55, 117, -56, 117, -41, 117, -42, 117, -43, 117, -44, 117, -45, 117, -46, 117, -47, 117, -48, 117, -33, 117, -34, 117, -35, 117, -36, 117, -37, 117, -38, 117, -39, 117, -30, 117, -31, 117, -32, 117, -17, 117, -18, 117, -19, 117, -20, 117, -21, 117, -22, 117, -23, 117, -24, 117, -9, 117, -10, 117, -11, 117, -12, 117, -13, 117, -14, 117, -15, 117, -16, 117, -1, 117, -2, 117, -3, 117, -4, 117, -5, 117, -6, 117, -7, 117, -95, 117, -96, 117, -81, 117, -82, 117, -83, 117, -84, 117, -85, 117, -86, 117, -87, 117, -88, 117, -75, 117, -57}));
    }

    public static byte[] O0OoOoO0OoO0o0O0Oo(String str, byte[] bArr, String str2, String str3) {
        if (!str.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7100), new byte[]{-118, 74, -118, 84, -118, 70, -118, 33, -118, 62}))) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17888, new byte[]{-122, -3, -122, -63, -122, -54, -122, -34, -122, -33, -122, -55, -122, -37, -122, -37, -122, -112, -122, -21, -122, -10, -122, -27, -122, -123, -122, -107, -122, -45, -122, -39, -122, -34, -122, -52, -122, -58, -122, -60, -122, -36, -122, -56}));
            return null;
        }
        byte[] bArrDecode = Base64.decode(str.substring(5), 10);
        String strOOo0oO0oOo0Oo0o0oO = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-43, -124}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4536, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str2), str3);
        SecureRandom secureRandom = O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = strOOo0oO0oOo0Oo0o0oO.getBytes(charset);
        byte[] bArrHmacSha256 = MyCrypto.hmacSha256(bArr, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16229), new byte[]{10, -77, 10, -79, 10, -26, 10, -82, 10, -88, 10, -70, 10, -90, 10, -83, 10, -92, 10, -19, 10, -75, 10, -15}).getBytes(charset));
        byte[] bArrHmacSha2562 = MyCrypto.hmacSha256(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(bytes, new byte[]{1}), bArrHmacSha256);
        byte[] bArrCopyOf = Arrays.copyOf(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(bArrHmacSha2562, MyCrypto.hmacSha256(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(bArrHmacSha2562, bytes, new byte[]{2}), bArrHmacSha256)), 48);
        if (bArrDecode.length < 48 || (bArrDecode.length - 32) % 16 != 0) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5398), new byte[]{-40, -22, -40, -51, -40, -43, -40, -62, -40, -49, -40, -54, -40, -57, -40, -125, -40, -58, -40, -51, -40, -43, -40, -58, -40, -49, -40, -52, -40, -45, -40, -58, -40, -125, -40, -49, -40, -58, -40, -51, -40, -60, -40, -41, -40, -53}));
            return null;
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrDecode, bArrDecode.length - 16);
        o0Oo0O0O0O0oO0OoOo(Arrays.copyOf(MyCrypto.hmacSha256(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO((com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31772, new byte[]{-57, 61, 99, -38, 49, -4, -104, -116, 76, 17, 38, 76, 19, 116, -119, -19, 68, -94, 34, 78, 17, 90, 8, -3, -124, 53, 66, 11, 33, 100, -112, -5, 72, 37, -92, 82, -46, 60, -23, 126, -12, -75, -6, 62}) + str2 + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16781, new byte[]{66, -18}) + str3).getBytes(charset), bArrCopyOf2), Arrays.copyOfRange(bArrCopyOf, 16, 48)), 16), Arrays.copyOfRange(bArrDecode, bArrDecode.length - 16, bArrDecode.length));
        return MyCrypto.aesCbcDecrypt(Arrays.copyOfRange(bArrCopyOf2, 16, bArrCopyOf2.length), Arrays.copyOf(bArrCopyOf, 16), Arrays.copyOf(bArrCopyOf2, 16));
    }

    public static oOo0Oo0oO0Oo0O0Oo0 O0oOoOo0oOoO0o0o0O(String str) {
        return new oOo0Oo0oO0Oo0O0Oo0(O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO, str, (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o) null);
    }

    public static String Oo0O0O0oOo0O0OoO0o(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        for (char cCharAt : str.toCharArray()) {
            int iIndexOf = str2.indexOf(cCharAt);
            if (iIndexOf >= 0) {
                cCharAt = str3.charAt(iIndexOf);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static LinkedHashMap Oo0Oo0o0oOoO0O0o0o(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11295, new byte[]{17, -32, 17, -20, 17, -26, 17, -14}), str);
        return linkedHashMap;
    }

    public static byte[] Oo0OoOo0OoO0O0Oo0o(byte[] bArr, byte[] bArr2, boolean z) {
        int[] iArr = new int[16];
        for (int i = 0; i < 16; i++) {
            iArr[i] = i;
        }
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16812, new byte[]{26, -116, 26, -112});
        SecureRandom secureRandom = O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(OoO0OoOoOo0o0oO0O0(bArr2, strO0o0oO0o0O0O0OoOo0.getBytes(StandardCharsets.UTF_8), 64)).order(ByteOrder.LITTLE_ENDIAN);
        for (int i2 = 15; i2 > 0; i2--) {
            int i3 = (byteBufferOrder.getShort() & 65535) % (i2 + 1);
            int i4 = iArr[i2];
            iArr[i2] = iArr[i3];
            iArr[i3] = i4;
        }
        if (z) {
            int[] iArr2 = new int[16];
            for (int i5 = 0; i5 < 16; i5++) {
                iArr2[iArr[i5]] = i5;
            }
            iArr = iArr2;
        }
        byte[] bArr3 = (byte[]) bArr.clone();
        int i6 = 0;
        while (true) {
            int i7 = i6 + 16;
            if (i7 > bArr.length) {
                return bArr3;
            }
            for (int i8 = 0; i8 < 16; i8++) {
                bArr3[i6 + i8] = bArr[iArr[i8] + i6];
            }
            i6 = i7;
        }
    }

    public static String Oo0o0oOo0oOoOo0O0o(String str, LinkedHashMap linkedHashMap) {
        if (linkedHashMap.containsKey(str) && linkedHashMap.get(str) != null) {
            return String.valueOf(linkedHashMap.get(str));
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13826, new byte[0]);
    }

    public static byte[] OoO0OoOoOo0o0oO0O0(byte[] bArr, byte[] bArr2, int i) {
        byte[] bArr3 = new byte[i];
        for (int i2 = 0; i2 < i; i2 += 32) {
            System.arraycopy(MyCrypto.hmacSha256(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(bArr2, ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(i2 / 32).array()), bArr), 0, bArr3, i2, Math.min(32, i - i2));
        }
        return bArr3;
    }

    public static byte[] OoOo0Oo0Oo0o0o0Oo0(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9373, new byte[]{7, 9, 7, 13, 7, 27, 7, 103, 7, 11, 7, 28, 7, 26, 7, 103, 7, 6, 7, 39, 7, 24, 7, 41, 7, 44, 7, 44, 7, 33, 7, 38, 7, 47}));
        cipher.init(1, new SecretKeySpec(Arrays.copyOf(bArr2, 16), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5468, new byte[]{-77, -49, 89, -126, 44, -80})), new IvParameterSpec(Arrays.copyOf(bArr3, 16)));
        return cipher.doFinal(bArr);
    }

    public static byte[] o0O0OoO0oOo0O0o0O0(byte[] bArr, String str) {
        String strConcat = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31081), new byte[]{78, -126, 39, 5, -109, -109, -55, -78, -28, -105, 114, 70, -71, 71}).concat(str);
        SecureRandom secureRandom = O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
        return MyCrypto.hmacSha256(strConcat.getBytes(StandardCharsets.UTF_8), bArr);
    }

    public static void o0Oo0O0O0O0oO0OoOo(byte[] bArr, byte[] bArr2) {
        if (MessageDigest.isEqual(bArr, bArr2)) {
            return;
        }
        throw new SecurityException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10914, new byte[]{82, 15, 41, 82, -108, -25, -54, 33, 101, 65, 50, -4, 25, 61, 12, -51, 6, 49, 3, 72, -127, -32, -64, -93, -32, 10, -16, 92, -8, 57, 124, 106, 62, 103, -97, 106, -49, -19, -25, -91, 115, -124}));
    }

    public static String o0Oo0o0o0oO0OoOoOo(String str, Map map) {
        if (map != null && map.containsKey(str) && map.get(str) != null) {
            return String.valueOf(map.get(str));
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3602, new byte[0]);
    }

    public static void o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.o0OoOoOo0O0OoOoOo0.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O) {
        try {
            Activity activity = AwInit.getActivity();
            if (activity != null && !activity.isFinishing()) {
                AwInit.run(new o0o0oO0o0O0O0OoOo0(activity, o0oOoOoO0O0O0O0o0O, 1));
            }
        } catch (Exception e) {
            SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21700), new byte[]{77, -22, 112, -72, 118, -68, 97, 71, 79, -33, 118, -79, 112, -122, 85, 41, 112, -77, 113, -120}) + e);
            O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21144), new byte[]{70, 127, -51, 22, -112, 12, 42, 120, 82, 32, 64, 44, 83, -87, 124, -33, -36, 38, 31, -86}));
        }
    }

    public static oOo0Oo0oO0Oo0O0Oo0 o0OoOo0O0o0OoOoOoO(String str) {
        return new oOo0Oo0oO0Oo0O0Oo0(O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O, str, (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o) null);
    }

    public static LinkedHashMap o0oOoO0O0oOoO0O0Oo(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10207), new byte[]{87, -119, 43, -121, -107, -113, 74, -102}), str);
        return linkedHashMap;
    }

    public static oOo0Oo0oO0Oo0O0Oo0 oO0oO0oO0O0Oo0OoO0(String str, com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o) {
        return new oOo0Oo0oO0Oo0O0Oo0(O0oOoOoO0O0O0O0o0O.O0OoO0OoOoOo0oO0oO, str, oo0o0o0o0o0o0ooo0o);
    }

    public static byte[] oOo0OoO0O0O0Oo0oO0(String str) {
        return Base64.decode(Oo0O0O0oOo0O0OoO0o(str, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28655), new byte[]{-61, -9, 97, -113, -80, -77, -40, 34, -20, 108, 118, 72, -69, 90, 93, -44, 46, -111, -105, 48, 75, -32, -91, -105, -46, -94, -23, 59, 116, -9, -70, 22, -35, 100, -18, -34, 119, 3, 59, -30, -99, -108, 78, -84, -89, 48, 83, -7, 41, -97, -108, -81, -54, 13, -27, 66, -14, -27, -7, 57, 124, -47, -66, 38, -33, 93, -17, -25, -9, -72, -5, -108, -3, -126, -2, -106, -1, 18, -1, -45, -1, -77, -1, -124, 127, -99, -65, -110, -33, -107, 111, -103, -73, -103, 91, -102, 45, -101, 22, -100, 11, 29, 5, -34, 2, -26, -127, 87, 64, -128, -96, 109, 80, 24, 40, 34, -108, 56, 74, 55, 37, 51, 18, -79, -119, 109, 68, -1}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6426), new byte[]{-52, -10, -52, -11, -52, -12, -52, -13, -52, -14, -52, -15, -52, -16, -52, -1, -52, -2, -52, -3, -52, -4, -52, -5, -52, -6, -52, -7, -52, -8, -52, -25, -52, -26, -52, -27, -52, -28, -52, -29, -52, -30, -52, -31, -52, -32, -52, -17, -52, -18, -52, -19, -52, -42, -52, -43, -52, -44, -52, -45, -52, -46, -52, -47, -52, -48, -52, -33, -52, -34, -52, -35, -52, -36, -52, -37, -52, -38, -52, -39, -52, -40, -52, -57, -52, -58, -52, -59, -52, -60, -52, -61, -52, -62, -52, -63, -52, -64, -52, -49, -52, -50, -52, -51, -52, -121, -52, -122, -52, -123, -52, -124, -52, -125, -52, -126, -52, -127, -52, -128, -52, -113, -52, -114, -52, -102, -52, -24})), 10);
    }

    public static oOo0Oo0oO0Oo0O0Oo0 oOo0OoO0O0oO0o0oOo(String str) {
        return new oOo0Oo0oO0Oo0O0Oo0(O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O, str, (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o) null);
    }

    public static String oOo0oO0oOo0Oo0o0oO(byte[] bArr) {
        if (bArr.length < 4) {
            return null;
        }
        String strO0O0o0OoOo0oO0oO0o = O0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o(Arrays.copyOf(bArr, 4));
        if (strO0O0o0OoOo0oO0oO0o.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 528, new byte[]{33, -99, 33, -97, 33, -121, 33, -11}))) {
            return strO0O0o0OoOo0oO0oO0o;
        }
        if (strO0O0o0OoOo0oO0oO0o.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32710, new byte[]{-16, -80, -16, -96, -16, -39, -16, -57}))) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25385, new byte[]{-3, -104, 126, -86, 63, 65});
        }
        if (!strO0O0o0OoOo0oO0oO0o.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18830), new byte[]{-77, -32, 89, -102, -84, -33, -42, 89}))) {
            return null;
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15740, new byte[]{-58, -113, -58, -109, -58, -26});
    }

    public static oOo0Oo0oO0Oo0O0Oo0 oOo0oOoOo0Oo0Oo0O0(String str) {
        return new oOo0Oo0oO0Oo0O0Oo0(O0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0, str, (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o) null);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String O0O0o0OoOo0oO0oO0o(String str) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0O0O0o0o0oOo0o();
        switch (i) {
            case 1:
                throw null;
            default:
                throw null;
        }
    }

    public ImageView O0O0o0oOo0oOo0O0Oo() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        View view = (ImageView) this.O0OoO0OoOoOo0oO0oO;
        Activity activity = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        if (activity != null && view != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    View viewFindViewWithTag = viewGroup.findViewWithTag(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15394, new byte[]{123, -16, 123, -5, 123, -24, 123, -43, 123, -28, 123, -17, 123, -32, 123, -32, 123, -34, 123, -20, 123, -20, 123, -31, 123, -18, 123, -37, 123, -28, 123, -23, 123, -9, 123, -20, 123, -6, 123, -13, 123, -13, 123, -7, 123, -19}));
                    if (viewFindViewWithTag == null) {
                        int iIndexOfChild = viewGroup.indexOfChild(view);
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        viewGroup.removeView(view);
                        View view2 = (ImageView) com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(activity, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25575), new byte[]{-51, -52, -26, -79, 115, 6, -71, -38, 92, -98, -82, 12, 87, 88, 43, -10, 21, -72, -118, -75, 69, 4, 34, -48, -111, 40, 72, -51, -92, 63}), ImageView.class);
                        if (view2 != null) {
                            viewGroup.removeView(view2);
                        }
                        LinearLayout linearLayout = new LinearLayout(activity);
                        linearLayout.setOrientation(1);
                        linearLayout.setTag(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18873, new byte[]{-8, -39, -4, 35, 126, 75, 63, 75, -97, -29, -49, -90, 103, -115, -77, -97, 89, -89, 44, -112, -106, 17, -53, 92, 101, -12, -78, -112, -39, 4, -20, -36, 118, 55, 59, 88, -99, -9, -50, -94, 103, 11, -77, -41, -39, -85}));
                        if (layoutParams.getClass().getName().equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26843), new byte[]{33, -71, 33, -73, 33, -66, 33, -87, 33, -77, 33, -76, 33, -70, 33, -89, 33, -2, 33, -78, 33, -67, 33, -67, 33, -89, 33, -95, 33, -92, 33, -74, 33, -95, 33, -89, 33, -66, 33, -89, 33, -83, 33, -76, 33, -95, 33, -70, 33, -76, 33, -17, 33, -75, 33, -86, 33, -96, 33, -94, 33, -93, 33, -77, 33, -42, 33, -70, 33, -107, 33, -107, 33, -113, 33, -119, 33, -116, 33, -98, 33, -103, 33, -97, 33, -122, 33, -65, 33, -107, 33, -116, 33, -103, 33, -126, 33, -100, 33, -51, 33, -90, 33, -118, 33, -107, 33, -126, 33, -101, 33, -101, 33, -80, 33, -128, 33, -112, 33, -126, 33, -119, 33, -106}))) {
                            try {
                                Class<?> cls = Class.forName(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9388), new byte[]{-113, 80, -113, 94, -113, 87, -113, 64, -113, 90, -113, 93, -113, 83, -113, 78, -113, 23, -113, 91, -113, 84, -113, 84, -113, 78, -113, 72, -113, 77, -113, 95, -113, 72, -113, 78, -113, 87, -113, 78, -113, 68, -113, 93, -113, 72, -113, 83, -113, 93, -113, 6, -113, 92, -113, 67, -113, 73, -113, 75, -113, 74, -113, 90, -113, 63, -113, 83, -113, 124, -113, 124, -113, 102, -113, 96, -113, 101, -113, 119, -113, 112, -113, 118, -113, 111, -113, 86, -113, 124, -113, 101, -113, 112, -113, 107, -113, 117, -113, 36, -113, 79, -113, 99, -113, 124, -113, 107, -113, 114, -113, 114, -113, 89, -113, 105, -113, 121, -113, 107, -113, 96, -113, 127}));
                                Field declaredField = cls.getDeclaredField(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1443), new byte[]{-68, 14, -68, 20, -68, 8, -68, 45, -68, 17, -68, 43, -68, 19, -68, 13}));
                                declaredField.setAccessible(true);
                                declaredField.set(layoutParams, 0);
                                Field declaredField2 = cls.getDeclaredField(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23048), new byte[]{-77, 77, -77, 64, -77, 91, -77, 91, -77, 64, -77, 66, -77, 123, -77, 64, -77, 109, -77, 64, -77, 91, -77, 91, -77, 64, -77, 66}));
                                declaredField2.setAccessible(true);
                                declaredField2.set(layoutParams, 0);
                                Field declaredField3 = cls.getDeclaredField(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24274, new byte[]{-29, -121, -29, -100, -29, -125, -29, -89, -29, -100, -29, -79, -29, -100, -29, -121, -29, -121, -29, -100, -29, -98}));
                                declaredField3.setAccessible(true);
                                declaredField3.set(layoutParams, -1);
                                Field declaredField4 = cls.getDeclaredField(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22694, new byte[]{-17, 92, -9, -16, -5, -69, -3, -109, -2, -100, 127, 20, -65, -24, -33, -79, 111, -69, 55, -104, -101, -117}));
                                declaredField4.setAccessible(true);
                                declaredField4.set(layoutParams, -1);
                            } catch (Exception unused) {
                            }
                        }
                        layoutParams.height = -2;
                        linearLayout.setLayoutParams(layoutParams);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            layoutParams2.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                        }
                        view.setLayoutParams(layoutParams2);
                        linearLayout.addView(view);
                        if (view2 != null) {
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams3.topMargin = Oo0OoO0O0o0OoO0O0o(10);
                            view2.setLayoutParams(layoutParams3);
                            linearLayout.addView(view2);
                        }
                        ImageView imageViewO0Oo0oO0o0oO0OoO0o = o0Oo0oO0o0oO0OoO0o();
                        this.O0o0oOoOo0oOoO0o0O = imageViewO0Oo0oO0o0oO0OoO0o;
                        if (imageViewO0Oo0oO0o0oO0OoO0o != null) {
                            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(layoutParams2);
                            layoutParams4.topMargin = Oo0OoO0O0o0OoO0O0o(10);
                            ((ImageView) this.O0o0oOoOo0oOoO0o0O).setLayoutParams(layoutParams4);
                            linearLayout.addView((ImageView) this.O0o0oOoOo0oOoO0o0O);
                        }
                        viewGroup.addView(linearLayout, iIndexOfChild);
                    } else if (viewFindViewWithTag instanceof ViewGroup) {
                        View viewFindViewWithTag2 = viewFindViewWithTag.findViewWithTag(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4692), new byte[]{83, -110, 83, -104, 83, -120, 83, -76, 83, -113, 83, -118, 83, -123, 83, -122, 83, -98, 83, -76, 83, -104, 83, -114, 83, -118, 83, -103, 83, -120, 83, -125, 83, -76, 83, -119, 83, -98, 83, -97, 83, -97, 83, -124, 83, -123}));
                        if (viewFindViewWithTag2 instanceof ImageView) {
                            this.O0o0oOoOo0oOoO0o0O = (ImageView) viewFindViewWithTag2;
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return (ImageView) this.O0o0oOoOo0oOoO0o0O;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public boolean O0OoO0OoOoOo0oO0oO() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                return !TextUtils.isEmpty(((o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0OoO0OoOoOo0oO0oO);
            default:
                o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = (o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0;
                if (!TextUtils.isEmpty(o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO)) {
                    if (o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14428), new byte[]{115, -70, 115, -67, 115, -81, 115, -88, 115, -81, 115, -64}))) {
                        return true;
                    }
                }
                return false;
        }
    }

    public LinearLayout O0oOo0OoO0oOo0oOo0(String str, boolean z, Runnable runnable) {
        Activity activity = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O) this.O0OoO0OoOoOo0oO0oO;
        LinearLayout linearLayoutOO0o0o0O0O0oOoOo0o = o0o0oOoOo0oOoO0o0O.oO0o0o0O0O0oOoOo0o(z, false);
        ((LinearLayout.LayoutParams) linearLayoutOO0o0o0O0O0oOoOo0o.getLayoutParams()).bottomMargin = o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(z ? 0 : 10);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayoutOO0o0o0O0O0oOoOo0o.setOnClickListener(new com.github.catvod.spider.merge.o0OoOoOo0O0OoOoOo0.oOo0Oo0oO0Oo0O0Oo0(1, runnable));
        linearLayoutOO0o0o0O0O0oOoOo0o.setOnFocusChangeListener(new com.github.catvod.spider.merge.o0OoOoOo0O0OoOoOo0.o0OoO0oO0oOoO0O0oO());
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(-14540254);
        textView.setTextSize(2, 16.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        linearLayout.addView(textView);
        linearLayoutOO0o0o0O0O0oOoOo0o.addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        return linearLayoutOO0o0o0O0O0oOoOo0o;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void O0oOo0OoOo0o0o0o0o(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        int i = this.o0OoO0oO0oOoO0O0oO;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void O0oOoO0O0Oo0OoOo0o() {
        int i = this.o0OoO0oO0oOoO0O0oO;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public oOo0Oo0oO0Oo0O0Oo0 O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        String strOO0o0O0O0o0o0oOo0o;
        String strO0o0oO0o0O0O0OoOo0;
        String strOO0o0O0O0o0o0oOo0o2;
        String strOO0o0O0O0o0o0oOo0o3;
        String strO0o0oO0o0O0O0OoOo02;
        String strOO0o0O0O0o0o0oOo0o4;
        String strO0o0oO0o0O0O0OoOo03;
        String strOO0o0O0O0o0o0oOo0o5;
        int i = 0;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                boolean zO0o0oO0O0OoO0o0OoO = o0o0oO0O0OoO0o0OoO();
                if (zO0o0oO0O0OoO0o0OoO) {
                    strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14200), new byte[]{36, -67, 36, -82, 36, -85, 36, -95, 36, -81, 36, -69, 36, -109, 36, -82, 36, -86, 36, -90, 36, -93, 36, -86});
                } else {
                    strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20275), new byte[]{15, -112, 7, -110, 3, -103, 1, -110, -128, -95, -64, 28, 96, 87, 48, 122, -104, 108, -52, 108});
                }
                LinkedHashMap linkedHashMapOo0Oo0o0oOoO0O0o0o = Oo0Oo0o0oOoO0O0o0o(strOO0o0O0O0o0o0oOo0o);
                String strO0o0oO0o0O0O0OoOo04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25583), new byte[]{66, -114, 66, -108, 66, -109, 66, -100, 66, -112});
                if (o0o0o0oooo0ooo0ooo == null) {
                    strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21235, new byte[0]);
                } else {
                    strO0o0oO0o0O0O0OoOo0 = o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO;
                }
                linkedHashMapOo0Oo0o0oOoO0O0o0o.put(strO0o0oO0o0O0O0OoOo04, strO0o0oO0o0O0O0OoOo0);
                LinkedHashMap linkedHashMapOOo0oO0oOo0Oo0o0oO = ((com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.oOo0Oo0oO0Oo0O0Oo0) this.O0OoO0OoOoOo0oO0oO).oOo0oO0oOo0Oo0o0oO(linkedHashMapOo0Oo0o0oOoO0O0o0o);
                String strO0Oo0o0o0oO0OoOoOo = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-872), new byte[]{48, -63, 48, -57, 48, -47, 48, -59, 48, -61, 48, -60}), linkedHashMapOOo0oO0oOo0Oo0o0oO);
                String strO0Oo0o0o0oO0OoOoOo2 = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4522), new byte[]{-92, 123, -92, 115, -92, 101, -92, 101, -92, 119, -92, 113, -92, 115}), linkedHashMapOOo0oO0oOo0Oo0o0oO);
                if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20803), new byte[]{112, -122, 56, 45, -100, 127, 78, 94, -89, 69, 83, -44, -87, -114, -44, -92, 106, 52}).equalsIgnoreCase(strO0Oo0o0o0oO0OoOoOo)) {
                    com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0o0oOoOo0oOoO0o0O O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O((o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
                    AwInit.execute(new com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O, 1));
                    AwInit.execute(new com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O, i));
                    if (zO0o0oO0O0OoO0o0OoO) {
                        strOO0o0O0O0o0o0oOo0o3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18, new byte[]{39, -16, 39, -15, 39, -10, 39, -30, 120, 107, 104, 37, 81, -68, 120, -109, 69, -39, 117, 87});
                    } else {
                        strOO0o0O0O0o0o0oOo0o3 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22692), new byte[]{-107, 13, -54, -81, 101, 122, -78, -121, -69, 56, -108, -88, -128, 47, -92, 127, 31, -123, 108, 85});
                    }
                    if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo2)) {
                        strO0Oo0o0o0oO0OoOoOo2 = strOO0o0O0O0o0o0oOo0o3;
                    }
                    return oO0oO0oO0O0Oo0OoO0(strO0Oo0o0o0oO0OoOoOo2, o0o0o0O0O0OoO0oOo0(linkedHashMapOOo0oO0oOo0Oo0o0oO));
                }
                StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strO0Oo0o0o0oO0OoOoOo);
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23675), new byte[]{85, 49}));
                sbOO0oO0oOo0oO0oO0Oo.append(strO0Oo0o0o0oO0OoOoOo2);
                String lowerCase = sbOO0oO0oOo0oO0oO0Oo.toString().toLowerCase();
                if (!lowerCase.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14694, new byte[]{-20, -19, -20, -16, -20, -8, -20, -31, -20, -6, -20, -19, -20, -20}))) {
                    if (!lowerCase.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23693), new byte[]{44, 110, -60, -74}))) {
                        StringBuilder sbOO0oO0oOo0oO0oO0Oo2 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strO0Oo0o0o0oO0OoOoOo);
                        sbOO0oO0oOo0oO0oO0Oo2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22205, new byte[]{47, -29}));
                        sbOO0oO0oOo0oO0oO0Oo2.append(strO0Oo0o0o0oO0OoOoOo2);
                        String lowerCase2 = sbOO0oO0oOo0oO0oO0Oo2.toString().toLowerCase();
                        if (!lowerCase2.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23329), new byte[]{-4, 121, -4, 105, -4, 107, -4, 100, -4, 100, -4, 111, -4, 110}))) {
                            if (!lowerCase2.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13010, new byte[]{-56, -106, -9, 14, -19, 103}))) {
                                if (!lowerCase2.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8989, new byte[]{120, -87, -117, 99}))) {
                                    if (!TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo)) {
                                        if (!com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20263, new byte[]{24, 107, 24, 96, 24, 114}).equalsIgnoreCase(strO0Oo0o0o0oO0OoOoOo)) {
                                            if (!com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26296), new byte[]{-17, -79, -17, -89, -17, -81, -17, -78, -17, -81, -17, -88, -17, -95}).equalsIgnoreCase(strO0Oo0o0o0oO0OoOoOo)) {
                                                String strO0o0oO0o0O0O0OoOo05 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11015, new byte[]{38, -77, 38, -78, 38, -75, 38, -95, 68, -19, 94, -122, 80, -1, 121, -48, 127, -69, -85, -82});
                                                if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo2)) {
                                                    strO0Oo0o0o0oO0OoOoOo2 = strO0o0oO0o0O0O0OoOo05;
                                                }
                                                return oOo0OoO0O0oO0o0oOo(strO0Oo0o0o0oO0OoOoOo2);
                                            }
                                        }
                                    }
                                    String strO0o0oO0o0O0O0OoOo06 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22430, new byte[]{19, -85, 55, 102, 10, -117, 16, -32});
                                    if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo2)) {
                                        strO0Oo0o0o0oO0OoOoOo2 = strO0o0oO0o0O0O0OoOo06;
                                    }
                                    return O0oOoOo0oOoO0o0o0O(strO0Oo0o0o0oO0OoOoOo2);
                                }
                            }
                        }
                        if (zO0o0oO0O0OoO0o0OoO) {
                            strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29047, new byte[]{-37, -5, -28, 98, -2, 8, 121, 5, 13, -2, -47, 33, -39, -89, -55, -24, -56, 36, -2, 103, 13, -83});
                        } else {
                            strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23799, new byte[]{-31, -32, 60, 98, 87, 5, 104, -114, -64, 54, -14, -56, -46, -48, -23, 73, 116, -115, -70, 107, 93, 15, 46, -42, 23, 59, 11, -43, -123, -14, 12, -29, -39, 26, -37, 30});
                        }
                        if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo2)) {
                            strO0Oo0o0o0oO0OoOoOo2 = strOO0o0O0O0o0o0oOo0o2;
                        }
                        return oOo0oOoOo0Oo0Oo0O0(strO0Oo0o0o0oO0OoOoOo2);
                    }
                }
                String strO0o0oO0o0O0O0OoOo07 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31154, new byte[]{80, 30, 96, 103, 102, -111, 67, 99, -111, 81, 121, -120, -31, -104, -107, 98, 76, -83, 123, 43, -113, 85, -107, 76});
                if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo2)) {
                    strO0Oo0o0o0oO0OoOoOo2 = strO0o0oO0o0O0O0OoOo07;
                }
                return o0OoOo0O0o0OoOoOoO(strO0Oo0o0o0oO0OoOoOo2);
            default:
                boolean zOo0O0O0o0oOoO0o0Oo = Oo0O0O0o0oOoO0o0Oo();
                if (zOo0O0O0o0oOoO0o0Oo) {
                    strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29541), new byte[]{-57, -125, 99, -97, 49, -98, 24, -106, -116, 30, 70, 75, 35, 64, -111, -20, -56, -81, 100, 6, 50, 82, 25, 115});
                } else {
                    strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12623, new byte[]{-84, -115, -84, -100, -84, -99, -84, -109, -84, -91, -84, -104, -84, -112, -84, -100, -84, -107, -84, -100});
                }
                LinkedHashMap linkedHashMapO0oOoO0O0oOoO0O0Oo = o0oOoO0O0oOoO0O0Oo(strO0o0oO0o0O0O0OoOo02);
                String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13642, new byte[]{-72, -49, -72, -43, -72, -37, -72, -46});
                if (o0o0o0oooo0ooo0ooo == null) {
                    strOO0o0O0O0o0o0oOo0o4 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14172), new byte[0]);
                } else {
                    strOO0o0O0O0o0o0oOo0o4 = o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO;
                }
                linkedHashMapO0oOoO0O0oOoO0O0Oo.put(strOO0o0o0O0O0oOoOo0o, strOO0o0O0O0o0o0oOo0o4);
                LinkedHashMap linkedHashMapO0O0oOo0o0OoOo0o0o = ((com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.oOo0Oo0oO0Oo0O0Oo0) this.O0OoO0OoOoOo0oO0oO).o0O0oOo0o0OoOo0o0o(linkedHashMapO0oOoO0O0oOoO0O0Oo);
                String strOo0o0oOo0oOoOo0O0o = Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30556), new byte[]{38, 90, 38, 93, 38, 72, 38, 93, 38, 92, 38, 90}), linkedHashMapO0O0oOo0o0OoOo0o0o);
                String strOo0o0oOo0oOoOo0O0o2 = Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2923, new byte[]{-34, -61, -34, -54, -34, -33, -34, -34, -34, -53, -34, -52, -34, -51}), linkedHashMapO0O0oOo0o0OoOo0o0o);
                if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28853, new byte[]{25, -60, 25, -55, 25, -53, 25, -62, 25, -54, 25, -48, 25, -52, 25, -59, 25, -53}).equalsIgnoreCase(strOo0o0oOo0oOoOo0O0o)) {
                    com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.O0o0oOoOo0oOoO0o0O O0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.O0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O((o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
                    AwInit.execute(new com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O2, i));
                    AwInit.execute(new com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O2, 1));
                    if (zOo0O0O0o0oOoO0o0Oo) {
                        strOO0o0O0O0o0o0oOo0o5 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2431), new byte[]{100, -114, 76, 86, 77, 94, 93, 17, 100, -117, 77, -91, 112, -32, 64, 111});
                    } else {
                        strOO0o0O0O0o0o0oOo0o5 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23782, new byte[]{91, 100, -56, 43, -87, 45, -99, -94, 4, -86, -26, 61, 62, -92, 124, -59});
                    }
                    if (TextUtils.isEmpty(strOo0o0oOo0oOoOo0O0o2)) {
                        strOo0o0oOo0oOoOo0O0o2 = strOO0o0O0O0o0o0oOo0o5;
                    }
                    return oO0oO0oO0O0Oo0OoO0(strOo0o0oOo0oOoOo0O0o2, oO0o0O0oOoOoO0OoOo(linkedHashMapO0O0oOo0o0OoOo0o0o));
                }
                StringBuilder sbOO0oO0oOo0oO0oO0Oo3 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOo0o0oOo0oOoOo0O0o);
                sbOO0oO0oOo0oO0oO0Oo3.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15323), new byte[]{-35, -61}));
                sbOO0oO0oOo0oO0oO0Oo3.append(strOo0o0oOo0oOoOo0O0o2);
                String lowerCase3 = sbOO0oO0oOo0oO0oO0Oo3.toString().toLowerCase();
                if (!lowerCase3.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17907, new byte[]{-70, -127, -70, -100, -70, -108, -70, -115, -70, -106, -70, -127, -70, -128}))) {
                    if (!lowerCase3.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19936, new byte[]{27, 32, -13, -8}))) {
                        if (!com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15910, new byte[]{107, -9}).equals(strOo0o0oOo0oOoOo0O0o)) {
                            StringBuilder sbOO0oO0oOo0oO0oO0Oo4 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOo0o0oOo0oOoOo0O0o);
                            sbOO0oO0oOo0oO0oO0Oo4.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14319, new byte[]{-16, 60}));
                            sbOO0oO0oOo0oO0oO0Oo4.append(strOo0o0oOo0oOoOo0O0o2);
                            String lowerCase4 = sbOO0oO0oOo0oO0oO0Oo4.toString().toLowerCase();
                            if (!lowerCase4.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6480, new byte[]{57, -9, -100, -95, 78, 0, 39, 94, -109, -10, -55, -87, 100, -126}))) {
                                if (!lowerCase4.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15987, new byte[]{84, -64, -26, -14, 58, 77}))) {
                                    if (!lowerCase4.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28194), new byte[]{-87, 64, 90, -117}))) {
                                        String strO0o0oO0o0O0O0OoOo08 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15716), new byte[]{125, -125, 89, 78, 100, -93, 126, -56});
                                        if (TextUtils.isEmpty(strOo0o0oOo0oOoOo0O0o2)) {
                                            strOo0o0oOo0oOoOo0O0o2 = strO0o0oO0o0O0O0OoOo08;
                                        }
                                        return O0oOoOo0oOoO0o0o0O(strOo0o0oOo0oOoOo0O0o2);
                                    }
                                }
                            }
                            if (zOo0O0O0o0oOoO0o0Oo) {
                                strO0o0oO0o0O0O0OoOo03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8250, new byte[]{10, 91, 53, -61, 47, -86, -88, -90, -36, 90, 0, -124, 8, 1, 24, 79, 25, -116, 47, -50, -36, 7});
                            } else {
                                strO0o0oO0o0O0O0OoOo03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24718, new byte[]{34, 110, 29, -10, 7, -97, -128, -109, -12, 111, 40, -79, 27, -36, 17, -70, 0, -59, 9, 77, 127, -74, 127, -42, 127, -32, 127, -31, 127, -78, 49, -103, 7, -30, -12, 41});
                            }
                            if (TextUtils.isEmpty(strOo0o0oOo0oOoOo0O0o2)) {
                                strOo0o0oOo0oOoOo0O0o2 = strO0o0oO0o0O0O0OoOo03;
                            }
                            return oOo0oOoOo0Oo0Oo0O0(strOo0o0oOo0oOoOo0O0o2);
                        }
                    }
                }
                String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9990, new byte[]{124, 88, 76, 32, 74, -43, 111, 38, -67, 19, 85, -53, -51, -40, -71, 35, 96, -29, 87, 100, -93, 25, -71, 1});
                if (TextUtils.isEmpty(strOo0o0oOo0oOoOo0O0o2)) {
                    strOo0o0oOo0oOoOo0O0o2 = strOO0o0o0O0O0oOoOo0o2;
                }
                return o0OoOo0O0o0OoOoOoO(strOo0o0oOo0oOoOo0O0o2);
        }
    }

    public boolean Oo0O0O0o0oOoO0o0Oo() {
        if (((com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO) this.O0o0oOoOo0oOoO0o0O) != null) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20531), new byte[]{-106, -17, -122, -95, -85, 40, -79, 67}).equals(((com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO) this.O0o0oOoOo0oOoO0o0O).oOo0Oo0oO0Oo0O0Oo0);
        }
        return false;
    }

    public byte[] Oo0Oo0o0O0Oo0O0O0o(byte[] bArr, String str, boolean z, int i, String str2, String str3, String str4) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr2;
        byte[] bArrO0oOoOoO0O0O0O0o0O;
        String strO0oO0oO0O0oO0O0O0o;
        byte[] bArrO0OoO0oO0oOoO0O0oO = bArr;
        String str5 = (String) this.O0OoO0OoOoOo0oO0oO;
        if (!com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9264), new byte[]{-121, -58, -121, -48, -121, -57}).equals(str2) && !com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19180), new byte[]{97, -33, 97, -55, 97, -36, 97, -34}).equals(str2)) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11426, new byte[]{113, 34, 113, 31, 113, 23, 113, 2, 113, 4, 113, 19, 113, 2, 113, 3, 113, 71, 113, 21, 113, 2, 113, 22, 113, 72, 113, 21, 113, 2, 113, 20, 113, 23}));
            return null;
        }
        byte[] bArrOOo0Oo0oO0Oo0O0Oo0 = O0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0((byte[]) this.oOo0Oo0oO0Oo0O0Oo0, i, (String) this.O0o0oOoOo0oOoO0o0O, str2);
        if (str == null) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16709), new byte[]{126, -125, -65, 5, -33, -34, -17, -76, -9, -126, 123, -127, 61, -107, -98, -35, 79, 28, -89, -48, 83, -69, -87, -106, 84, -41, -86, 29, -43, 82, 106, -20, 53, 34, -102, -58, -51, 39}));
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 88740) {
            bArr2 = null;
            if (iHashCode != 88864) {
                if (iHashCode == 2768814 && str.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18386), new byte[]{24, -41, 24, -43, 24, -51, 24, -65}))) {
                    byte[] bArrO0O0OoO0oOo0O0o0O0 = o0O0OoO0oOo0O0o0O0(bArrOOo0Oo0oO0Oo0O0Oo0, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2833, new byte[]{48, -39, 48, -86}));
                    byte[] bArrO0O0OoO0oOo0O0o0O02 = o0O0OoO0oOo0O0o0O0(bArrOOo0Oo0oO0Oo0O0Oo0, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5361, new byte[]{-11, 73, -11, 56}));
                    byte[] bArrO0O0OoO0oOo0O0o0O03 = o0O0OoO0oOo0O0o0O0(bArrOOo0Oo0oO0Oo0O0Oo0, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15005), new byte[]{-27, 55, -27, 70}));
                    if (z) {
                        byte[] bArrO0oOoOoO0O0O0O0o0O2 = O0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O(8);
                        byte[] bArrOoO0OoOoOo0o0oO0O0 = OoO0OoOoOo0o0oO0O0(bArrO0O0OoO0oOo0O0o0O0, bArrO0oOoOoO0O0O0O0o0O2, bArrO0OoO0oO0oOoO0O0oO.length);
                        byte[] bArr3 = new byte[bArrO0OoO0oO0oOoO0O0oO.length];
                        for (int i2 = 0; i2 < bArrO0OoO0oO0oOoO0O0oO.length; i2++) {
                            bArr3[i2] = (byte) ((((bArrO0OoO0oO0oOoO0O0oO[i2] ^ bArrOoO0OoOoOo0o0oO0O0[i2]) & 255) - (i2 * 125)) + (bArrO0oOoOoO0O0O0O0o0O2[1] & 255));
                        }
                        byte[] bArrOoOo0Oo0Oo0o0o0Oo0 = OoOo0Oo0Oo0o0o0Oo0(bArr3, bArrO0O0OoO0oOo0O0o0O02, bArrO0oOoOoO0O0O0O0o0O2);
                        SecureRandom secureRandom = O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
                        Charset charset = StandardCharsets.UTF_8;
                        byte[] bytes = str5.getBytes(charset);
                        if (bytes.length <= 255) {
                            byte[] bArrO0OoO0oO0oOoO0O0oO2 = O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5097, new byte[]{-40, 8, -40, 11, -40, 16, -40, 99}).getBytes(charset), new byte[]{1, (byte) bytes.length}, bytes, bArrO0oOoOoO0O0O0O0o0O2, ByteBuffer.allocate(4).putInt(bArrOoOo0Oo0Oo0o0o0Oo0.length).array(), bArrOoOo0Oo0Oo0o0o0Oo0);
                            return O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(bArrO0OoO0oO0oOoO0O0oO2, Arrays.copyOf(MyCrypto.hmacSha256(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18195), new byte[]{-98, 53, -98, 55, -98, 96, -98, 46}).getBytes(charset), bArrO0OoO0oO0oOoO0O0oO2), bArrO0O0OoO0oOo0O0o0O03), 16));
                        }
                        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14332, new byte[]{2, -67, -127, 18, -64, -42, 96, 62, -80, 92, 88, 55, 44, 127, 22, 106, 11, 109, 5, -95, -126, -84, 65, 15, -96, -34, -48, 63}));
                        return null;
                    }
                    if (bArrO0OoO0oO0oOoO0O0oO.length < 34 || bArrO0OoO0oO0oOoO0O0oO[4] != 1) {
                        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16918, new byte[]{109, 8, 109, 46, 109, 53, 109, 35, 109, 41, 109, 45, 109, 35, 109, 102, 109, 19, 109, 17, 109, 9, 109, 123, 109, 109, 109, 42, 109, 61, 109, 47, 109, 60, 109, 53}));
                        return null;
                    }
                    int i3 = bArrO0OoO0oO0oOoO0O0oO[5] & 255;
                    int i4 = i3 + 6;
                    if (i4 > bArrO0OoO0oO0oOoO0O0oO.length - 28 || !O0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o(Arrays.copyOfRange(bArrO0OoO0oO0oOoO0O0oO, 6, i4)).equals(str5)) {
                        throw new SecurityException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8257), new byte[]{-54, 98, -27, 104, -14, -30, -7, 40, -4, -60, 126, 113, -65, 73, 95, -8, -81, -93, -41, -124, -21, -127, -11, -42, -6, -112, -3, 27, -2, -47, 127, 56, -65, -37, 95, -65}));
                    }
                    int i5 = i3 + 14;
                    int i6 = ByteBuffer.wrap(bArrO0OoO0oO0oOoO0O0oO, i5, 4).getInt();
                    if (i6 < 0 || i6 != (bArrO0OoO0oO0oOoO0O0oO.length - i4) - 28) {
                        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31269), new byte[]{-49, 74, -49, 108, -49, 119, -49, 97, -49, 107, -49, 111, -49, 97, -49, 36, -49, 81, -49, 83, -49, 75, -49, 57, -49, 47, -49, 98, -49, 104, -49, 98, -49, 116, -49, 102, -49, 121}));
                        return null;
                    }
                    o0Oo0O0O0O0oO0OoOo(Arrays.copyOf(MyCrypto.hmacSha256(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5904, new byte[]{126, -48, 63, 44, 31, -121, 15, -73}).getBytes(StandardCharsets.UTF_8), Arrays.copyOf(bArrO0OoO0oO0oOoO0O0oO, bArrO0OoO0oO0oOoO0O0oO.length - 16)), bArrO0O0OoO0oOo0O0o0O03), 16), Arrays.copyOfRange(bArrO0OoO0oO0oOoO0O0oO, bArrO0OoO0oO0oOoO0O0oO.length - 16, bArrO0OoO0oO0oOoO0O0oO.length));
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrO0OoO0oO0oOoO0O0oO, i4, i5);
                    byte[] bArrOoOo0Oo0Oo0o0o0Oo02 = OoOo0Oo0Oo0o0o0Oo0(Arrays.copyOfRange(bArrO0OoO0oO0oOoO0O0oO, i3 + 18, bArrO0OoO0oO0oOoO0O0oO.length - 16), bArrO0O0OoO0oOo0O0o0O02, bArrCopyOfRange);
                    byte[] bArrOoO0OoOoOo0o0oO0O02 = OoO0OoOoOo0o0oO0O0(bArrO0O0OoO0oOo0O0o0O0, bArrCopyOfRange, bArrOoOo0Oo0Oo0o0o0Oo02.length);
                    for (int i7 = 0; i7 < bArrOoOo0Oo0Oo0o0o0Oo02.length; i7++) {
                        bArrOoOo0Oo0Oo0o0o0Oo02[i7] = (byte) (bArrOoO0OoOoOo0o0oO0O02[i7] ^ (((i7 * 125) + (bArrOoOo0Oo0Oo0o0o0Oo02[i7] & 255)) - (bArrCopyOfRange[1] & 255)));
                    }
                    return bArrOoOo0Oo0Oo0o0o0Oo02;
                }
            } else if (str.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21817, new byte[]{118, -90, -69, 53, -35, -114}))) {
                byte[] bArrO0O0OoO0oOo0O0o0O04 = o0O0OoO0oOo0O0o0O0(bArrOOo0Oo0oO0Oo0O0Oo0, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3478, new byte[]{56, 93, 56, 32}));
                byte[] bArrO0O0OoO0oOo0O0o0O05 = o0O0OoO0oOo0O0o0O0(bArrOOo0Oo0oO0Oo0O0Oo0, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15363), new byte[]{-122, 68, -61, 54}));
                byte[] bArrO0O0OoO0oOo0O0o0O06 = o0O0OoO0oOo0O0o0O0(bArrOOo0Oo0oO0Oo0O0Oo0, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13576, new byte[]{119, -56, -69, -15}));
                byte[] bArrO0O0OoO0oOo0O0o0O07 = o0O0OoO0oOo0O0o0O0(bArrOOo0Oo0oO0Oo0O0Oo0, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26637), new byte[]{-105, 12, -105, 116}));
                if (z) {
                    byte[] bArrO0oOoOoO0O0O0O0o0O3 = O0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O(16);
                    byte[] bArrOoO0OoOoOo0o0oO0O03 = OoO0OoOoOo0o0oO0O0(bArrO0O0OoO0oOo0O0o0O04, Arrays.copyOf(bArrO0oOoOoO0O0O0O0o0O3, 8), bArrO0OoO0oO0oOoO0O0oO.length);
                    byte[] bArr4 = (byte[]) bArrO0OoO0oO0oOoO0O0oO.clone();
                    for (int i8 = 0; i8 < bArr4.length; i8++) {
                        bArr4[i8] = (byte) (bArr4[i8] ^ bArrOoO0OoOoOo0o0oO0O03[i8]);
                    }
                    byte[] bArrAesCbcEncrypt = MyCrypto.aesCbcEncrypt(Oo0OoOo0OoO0O0Oo0o(bArr4, bArrO0O0OoO0oOo0O0o0O05, false), Arrays.copyOf(bArrO0O0OoO0oOo0O0o0O06, 16), bArrO0oOoOoO0O0O0O0o0O3);
                    String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27530), new byte[]{-98, -104, -98, -119, -98, -13});
                    String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21292, new byte[]{18, 108, 18, 111, 18, 59, 18, 119});
                    Charset charset2 = StandardCharsets.UTF_8;
                    return oO0Oo0o0oO0o0Oo0Oo(bArrO0oOoOoO0O0O0O0o0O3, bArrAesCbcEncrypt, Arrays.copyOf(MyCrypto.hmacSha256(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(strOO0o0o0O0O0oOoOo0o2.getBytes(charset2), bArrO0oOoOoO0O0O0O0o0O3, bArrAesCbcEncrypt, str5.getBytes(charset2)), bArrO0O0OoO0oOo0O0o0O07), 16), strOO0o0o0O0O0oOoOo0o);
                }
                byte[][] bArrO0O0oOo0o0OoOo0o0o = o0O0oOo0o0OoOo0o0o(16, bArrO0OoO0oO0oOoO0O0oO);
                byte[] bArr5 = bArrO0O0oOo0o0OoOo0o0o[0];
                byte[] bArr6 = bArrO0O0oOo0o0OoOo0o0o[1];
                String strOO0o0o0O0O0oOoOo0o3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31802), new byte[]{-23, 39, -23, 36, -23, 112, -23, 60});
                Charset charset3 = StandardCharsets.UTF_8;
                o0Oo0O0O0O0oO0OoOo(Arrays.copyOf(MyCrypto.hmacSha256(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(strOO0o0o0O0O0oOoOo0o3.getBytes(charset3), bArr5, bArr6, str5.getBytes(charset3)), bArrO0O0OoO0oOo0O0o0O07), 16), bArrO0O0oOo0o0OoOo0o0o[2]);
                byte[] bArrOo0OoOo0OoO0O0Oo0o = Oo0OoOo0OoO0O0Oo0o(MyCrypto.aesCbcDecrypt(bArr6, Arrays.copyOf(bArrO0O0OoO0oOo0O0o0O06, 16), bArr5), bArrO0O0OoO0oOo0O0o0O05, true);
                byte[] bArrOoO0OoOoOo0o0oO0O04 = OoO0OoOoOo0o0oO0O0(bArrO0O0OoO0oOo0O0o0O04, Arrays.copyOf(bArr5, 8), bArrOo0OoOo0OoO0O0Oo0o.length);
                byte[] bArr7 = (byte[]) bArrOo0OoOo0OoO0O0Oo0o.clone();
                for (int i9 = 0; i9 < bArr7.length; i9++) {
                    bArr7[i9] = (byte) (bArr7[i9] ^ bArrOoO0OoOoOo0o0oO0O04[i9]);
                }
                return bArr7;
            }
        } else {
            bArr2 = null;
            if (str.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27841), new byte[]{17, -112, 17, -116, 17, -7}))) {
                if (str2.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10113), new byte[]{-38, 110, -38, 120, -38, 111})) && (str3.isEmpty() || str4.isEmpty())) {
                    com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25720, new byte[]{47, 55, 23, -15, 11, -22, 5, -51, 2, -124, 1, 30, -128, -52, 64, 43, 32, 70, 16, 101, 8, 110, 4, 118, 2, 34, 1, 108, -128, -27, 64, 52, 32, 72, -112, 127, 72, 108, -92, 43, -46, 118, 105, 96, -76, -14, 90, 39, 45, 69, -106, -28}));
                    return null;
                }
                if (z) {
                    bArrO0oOoOoO0O0O0O0o0O = O0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O(12);
                } else {
                    byte[][] bArrO0O0oOo0o0OoOo0o0o2 = o0O0oOo0o0OoOo0o0o(12, bArrO0OoO0oO0oOoO0O0oO);
                    bArrO0oOoOoO0O0O0O0o0O = bArrO0O0oOo0o0OoOo0o0o2[0];
                    bArrO0OoO0oO0oOoO0O0oO = O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(bArrO0O0oOo0o0OoOo0o0o2[1], bArrO0O0oOo0o0OoOo0o0o2[2]);
                }
                Cipher cipher = Cipher.getInstance(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21749, new byte[]{-70, 90, 93, 72, -82, -43, -41, 108, -21, -26, 117, -109, 58, -91, 29, 91, 14, -12, 7, 50, -125, -2, -63, -74, 96, -113, -80, 17, -40, 83, 108, 115, -74, 105}));
                cipher.init(z ? 1 : 2, new SecretKeySpec(bArrOOo0Oo0oO0Oo0O0Oo0, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30624, new byte[]{126, -45, 63, 12, 31, -9})), new GCMParameterSpec(128, bArrO0oOoOoO0O0O0O0o0O));
                if (str2.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20203), new byte[]{103, -42, 103, -64, 103, -43, 103, -41}))) {
                    strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5583), new byte[]{110, 3, 110, 0, 110, 84, 110, 30, 110, 26, 110, 20, 110, 84, 110, 11, 110, 28, 110, 10, 110, 9});
                } else {
                    StringBuilder sb = new StringBuilder();
                    com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-112, 33, -112, 35, -112, 116, -112, 63, -112, 60, -112, 51, -112, 33}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32630, sb, str3);
                    strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{124, -99}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1852, sb, str4);
                }
                cipher.updateAAD(strO0oO0oO0O0oO0O0O0o.getBytes(StandardCharsets.UTF_8));
                byte[] bArrDoFinal = cipher.doFinal(bArrO0OoO0oO0oOoO0O0oO);
                return z ? oO0Oo0o0oO0o0Oo0Oo(bArrO0oOoOoO0O0O0O0o0O, Arrays.copyOf(bArrDoFinal, bArrDoFinal.length - 16), Arrays.copyOfRange(bArrDoFinal, bArrDoFinal.length - 16, bArrDoFinal.length), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26824, new byte[]{-31, -33, -31, -62, -31, -76})) : bArrDoFinal;
            }
        }
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19707, new byte[]{-71, -28, -71, -34, -71, -40, -71, -36, -71, -38, -71, -61, -71, -39, -71, -106, -71, -37, -71, -41, -71, -33, -71, -61, -71, -99, -71, -38, -71, -48, -71, -52, -71, -52, -71, -63, -71, -41, -71, -104, -71, -123}).concat(str));
        return bArr2;
    }

    public int Oo0OoO0O0o0OoO0O0o(int i) {
        return Math.round(i * ((Activity) this.oOo0Oo0oO0Oo0O0Oo0).getResources().getDisplayMetrics().density);
    }

    public void OoO0O0Oo0o0OoOoO0O() {
        AlertDialog alertDialog = (AlertDialog) this.O0o0oOoOo0oOoO0o0O;
        if (alertDialog != null && alertDialog.isShowing()) {
            ((AlertDialog) this.O0o0oOoOo0oOoO0o0O).dismiss();
        }
        this.O0o0oOoOo0oOoO0o0O = null;
        if (O0oOoOoO0O0O0O0o0O == this) {
            O0oOoOoO0O0O0O0o0O = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 r8, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 r9) {
        /*
            r7 = this;
            r7.oOo0Oo0oO0Oo0O0Oo0 = r8
            r8 = 0
            r7.O0OoO0OoOoOo0oO0oO = r8
            r8 = 0
            r0 = r9
            r1 = 0
        L8:
            if (r0 == 0) goto L6e
            boolean r2 = r0 instanceof com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0
            r3 = 5
            r4 = 1
            if (r2 == 0) goto L25
            r2 = r0
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 r2 = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) r2
            java.lang.Object r5 = r7.O0o0oOoOo0oOoO0o0O
            com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO r5 = (com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO) r5
            java.lang.Object r6 = r7.oOo0Oo0oO0Oo0O0Oo0
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 r6 = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) r6
            boolean r5 = r5.o0OoO0oO0oOoO0O0oO(r6, r2)
            if (r5 == 0) goto L25
            r7.O0OoO0OoOoOo0oO0oO = r2
            r2 = 5
            goto L26
        L25:
            r2 = 1
        L26:
            if (r2 != r3) goto L29
            goto L6e
        L29:
            if (r2 != r4) goto L3e
            int r3 = r0.o0o0o0oOoO0oOo0OoO()
            if (r3 <= 0) goto L3e
            java.util.List r0 = r0.oOoO0O0O0o0oOoOoO0()
            java.lang.Object r0 = r0.get(r8)
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0 r0 = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0) r0
            int r1 = r1 + 1
            goto L8
        L3e:
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0 r3 = r0.o0O0oO0O0oO0O0o0Oo()
            r5 = 4
            r6 = 2
            if (r3 != 0) goto L5a
            if (r1 > 0) goto L49
            goto L5a
        L49:
            if (r2 == r4) goto L4d
            if (r2 != r6) goto L4e
        L4d:
            r2 = 1
        L4e:
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0 r3 = r0.o0OoO0oO0oOoO0O0oO
            int r1 = r1 + (-1)
            if (r2 != r5) goto L57
            r0.O0oOoO0O0Oo0OoOo0o()
        L57:
            r0 = r3
            r2 = 1
            goto L3e
        L5a:
            if (r2 == r4) goto L60
            if (r2 != r6) goto L5f
            goto L60
        L5f:
            r4 = r2
        L60:
            if (r0 != r9) goto L63
            goto L6e
        L63:
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0 r2 = r0.o0O0oO0O0oO0O0o0Oo()
            if (r4 != r5) goto L6c
            r0.O0oOoO0O0Oo0OoOo0o()
        L6c:
            r0 = r2
            goto L8
        L6e:
            java.lang.Object r8 = r7.O0OoO0OoOoOo0oO0oO
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 r8 = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0):com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0");
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public List OoO0oOoO0O0Oo0oO0o() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                return Arrays.asList(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19032), new byte[]{3, 30, 3, 15, 3, 15, 3, 127, 97, 52, 123, 94})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24741), new byte[]{-112, 87, -128, 24, -83, -110, -73, -8})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2419, new byte[]{-53, -120, 27, 116, 36, -127, 18, 19, 9, 71, 4, -5, -126, 33, -63, 76, -32, -9})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25659, new byte[]{115, 107, 67, -119, -98, -79, 64, 70, 17, 4, 17, 102, 17, 73, 17, 72, 17, 67, 17, 64, 17, 79})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14197, new byte[]{-123, 65, -113, -95, -90, -53, 85, 117, -95, -94})));
            default:
                return Arrays.asList(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3024), new byte[]{22, 2, 28, 101, 30, -84, 35, -56})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22596), new byte[]{-11, 13, 122, -42, 61, 35, -98, -119, -83, 63, -97, -85})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1272), new byte[]{72, -125, 88, -51, 117, 68, 111, 47})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9534, new byte[]{3, -86, 8, -112, 90, -123, 90, -25, 90, -52, 90, -51, 90, -54, 90, -55, 90, -54})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12990, new byte[]{47, 67, 31, -95, -62, -103, 28, 110, 77, 44, 77, 78, 77, 97, 77, 96, 77, 107, 77, 104, 77, 103})));
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void cancel() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                break;
            default:
                com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.oOo0Oo0oO0Oo0O0Oo0) this.O0OoO0OoOoOo0oO0oO;
                ooo0oo0oo0oo0o0oo0.o0OoO0o0Oo0o0o0OoO = true;
                Call call = ooo0oo0oo0oo0o0oo0.oO0O0O0O0oOoO0O0Oo;
                if (call != null && !call.isCanceled()) {
                    call.cancel();
                }
                ooo0oo0oo0oo0o0oo0.oO0O0O0O0oOoO0O0Oo = null;
                ooo0oo0oo0oo0o0oo0.O0O0o0OoOo0oO0oO0o = null;
                ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o = null;
                ooo0oo0oo0oo0o0oo0.o0o0oO0o0O0O0OoOo0 = null;
                ooo0oo0oo0oo0o0oo0.oOoO0O0O0o0oOoOoO0 = null;
                break;
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0O0oO0O0oO0O0o0Oo() {
        String strOO0o0O0O0o0o0oOo0o;
        String strOO0o0O0O0o0o0oOo0o2;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.oOo0Oo0oO0Oo0O0Oo0) this.O0OoO0OoOoOo0oO0oO;
                if (o0o0oO0O0OoO0o0OoO()) {
                    strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31741, new byte[]{-126, -82, -126, -67, -126, -72, -126, -78, -126, -68, -126, -88, -126, -128, -126, -83, -126, -91, -126, -79, -126, -95, -126, -90});
                } else {
                    strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12437, new byte[]{-24, 60, -12, 68, -6, 114, -3, 103, 126, -37, -65, 49, 95, -43, 47, -79, 23, -102, 11, -128});
                }
                LinkedHashMap linkedHashMapOOo0oO0oOo0Oo0o0oO = ooo0oo0oo0oo0o0oo0.oOo0oO0oOo0Oo0o0oO(Oo0Oo0o0oOoO0O0o0o(strOO0o0O0O0o0o0oOo0o));
                return new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO(o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5571), new byte[]{118, 1, 118, 26, 118, 30, 118, 16, 118, 27}), linkedHashMapOOo0oO0oOo0Oo0o0oO), o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4418), new byte[]{116, -118, 116, -115, 116, -109}), linkedHashMapOOo0oO0oOo0Oo0o0oO), o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7368), new byte[]{111, 64, 111, 73, 111, 92, 111, 93, 111, 72, 111, 79, 111, 78}), linkedHashMapOOo0oO0oOo0Oo0o0oO), true);
            default:
                com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo02 = (com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.oOo0Oo0oO0Oo0O0Oo0) this.O0OoO0OoOoOo0oO0oO;
                if (Oo0O0O0o0oOoO0o0Oo()) {
                    strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31472), new byte[]{67, -15, 67, -29, 67, -27, 67, -18, 67, -25, 67, -14, 67, -39, 67, -11, 67, -14, 67, -25, 67, -12, 67, -14});
                } else {
                    strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18938), new byte[]{-57, -13, 99, -93, 49, -127, -104, -98, -52, 39, 102, 79, -77, 106, 89, -18, -84, -75, 86, 23});
                }
                LinkedHashMap linkedHashMapO0O0oOo0o0OoOo0o0o = ooo0oo0oo0oo0o0oo02.o0O0oOo0o0OoOo0o0o(o0oOoO0O0oOoO0O0Oo(strOO0o0O0O0o0o0oOo0o2));
                String strOo0o0oOo0oOoOo0O0o = Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32386, new byte[]{-40, 127, -20, 119, 118, 110}), linkedHashMapO0O0oOo0o0OoOo0o0o);
                return new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO(Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11451, new byte[]{67, 13, 67, 23, 67, 25, 67, 16}), linkedHashMapO0O0oOo0o0OoOo0o0o), strOo0o0oOo0oOoOo0O0o, Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28970, new byte[]{119, -68, -69, -115, 93, -121, 46, -119, 23, 28, 11, -39, -123, -70}), linkedHashMapO0O0oOo0o0OoOo0o0o), Oo0O0O0o0oOoO0o0Oo());
        }
    }

    public byte[][] o0O0oOo0o0OoOo0o0o(int i, byte[] bArr) {
        String[] strArrSplit = O0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o(bArr).split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1525), new byte[]{-20, -106, -10, 75}), -1);
        if (strArrSplit.length != 5 || !strArrSplit[4].equals((String) this.O0OoO0OoOoOo0oO0oO)) {
            throw new SecurityException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26103, new byte[]{32, -2, -112, 59, 72, 79, 36, 109, 18, 122, -119, 96, 68, -31, 34, 53, -111, 69, -56, -12, 100, 104, -78, 79, 89, 119, 44, -16, 22, 100, -117, 67, -59, -3, -30, -95, -15, 5, 120, -63, -68, 118, 94, 74, -81, 100, -41, -22, 107, -88, 53, -121}));
        }
        byte[][] bArr2 = {oOo0OoO0O0O0Oo0oO0(strArrSplit[1]), oOo0OoO0O0O0Oo0oO0(strArrSplit[2]), oOo0OoO0O0O0Oo0oO0(strArrSplit[3])};
        if (bArr2[0].length == i && bArr2[2].length == 16) {
            return bArr2;
        }
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16292, new byte[]{-34, -111, -17, 2, -9, -64, 123, -70, 61, -127, 30, -97, 15, 31, -121, -99, 67, -80, 33, -128, 16, -103, -120, 24, -60, 88, 98, 49, 49, 123, -104, -26, 76, 36}));
        return null;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String o0Oo0o0O0o0o0o0O0o() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
        }
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO();
    }

    public ImageView o0Oo0oO0o0oO0OoO0o() {
        ImageView imageView = (ImageView) this.O0OoO0OoOoOo0oO0oO;
        Activity activity = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        if (activity == null) {
            return null;
        }
        ImageView imageView2 = new ImageView(activity);
        imageView2.setPadding(imageView.getPaddingLeft(), imageView.getPaddingTop(), imageView.getPaddingRight(), imageView.getPaddingBottom());
        imageView2.setFocusable(imageView.isFocusable());
        imageView2.setFocusableInTouchMode(imageView.isFocusableInTouchMode());
        imageView2.setClickable(imageView.isClickable());
        Drawable background = imageView.getBackground();
        if (background != null) {
            Drawable.ConstantState constantState = background.getConstantState();
            Objects.requireNonNull(constantState);
            imageView2.setBackground(constantState.newDrawable());
        }
        imageView2.setScaleType(imageView.getScaleType());
        imageView2.setAdjustViewBounds(imageView.getAdjustViewBounds());
        imageView2.setCropToPadding(imageView.getCropToPadding());
        imageView2.setAlpha(imageView.getAlpha());
        int height = imageView.getHeight() - (imageView.getPaddingBottom() + imageView.getPaddingTop());
        if (height <= 0) {
            height = Oo0OoO0O0o0OoO0O0o(24);
        }
        imageView2.setImageDrawable(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(activity, height, -1));
        imageView2.setOnClickListener(new o0o0o0OoOo0o0oO0oO(5, this));
        imageView2.setOnLongClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O(3, this));
        imageView2.setTag(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13575, new byte[]{34, -120, 34, -126, 34, -110, 34, -82, 34, -107, 34, -112, 34, -97, 34, -100, 34, -124, 34, -82, 34, -126, 34, -108, 34, -112, 34, -125, 34, -110, 34, -103, 34, -82, 34, -109, 34, -124, 34, -123, 34, -123, 34, -98, 34, -97}));
        return imageView2;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0OoO0o0Oo0o0o0OoO(String str, String str2) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O();
        switch (i) {
            case 1:
                throw null;
            default:
                throw null;
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO o0OoO0oO0oOoO0O0oO() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.oOo0Oo0oO0Oo0O0Oo0) this.O0OoO0OoOoOo0oO0oO;
                o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = ooo0oo0oo0oo0o0oo0.O0oOoOoO0O0O0O0o0O;
                if (o0o0o0oooo0ooo0ooo == null || TextUtils.isEmpty(o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO)) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
                }
                try {
                    ooo0oo0oo0oo0o0oo0.o0Oo0oO0o0oO0OoO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20252, new byte[0]));
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
                } catch (Throwable unused) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
                }
            default:
                com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo02 = (com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.oOo0Oo0oO0Oo0O0Oo0) this.O0OoO0OoOoOo0oO0oO;
                if (!ooo0oo0oo0oo0o0oo02.O0OoOo0OoOoO0oO0Oo()) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0;
                }
                try {
                    return ooo0oo0oo0oo0o0oo02.o0O0Oo0oO0o0o0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21178), new byte[]{-57, -81})).containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1828), new byte[]{-68, -110, -68, -106, -68, -113, -68, -119})) ? com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO : com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
                } catch (Throwable unused2) {
                    return com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
                }
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void o0OoOoOo0O0OoOoOo0(boolean z) {
        int i = this.o0OoO0oO0oOoO0O0oO;
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0o0o0O0O0OoO0oOo0(LinkedHashMap linkedHashMap) {
        o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = (o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0;
        String strO0Oo0o0o0oO0OoOoOo = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24441), new byte[]{72, 57, 72, 53, 72, 53, 72, 49, 72, 51, 72, 63}), linkedHashMap);
        if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo)) {
            strO0Oo0o0o0oO0OoOoOo = o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO;
        }
        String strO0Oo0o0o0oO0OoOoOo2 = o0Oo0o0o0oO0OoOoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30767, new byte[]{63, 34, 63, 54, 63, 55, 63, 43, 63, 44, 63, 49, 63, 42, 63, 57, 63, 34, 63, 55, 63, 42, 63, 44, 63, 45}), linkedHashMap);
        if (TextUtils.isEmpty(strO0Oo0o0o0oO0OoOoOo2)) {
            strO0Oo0o0o0oO0OoOoOo2 = o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O;
        }
        return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16595), new byte[]{3, -2, 3, -2, 3, -6, 3, -65, 3, -82, 3, -95}), strO0Oo0o0o0oO0OoOoOo, strO0Oo0o0o0oO0OoOoOo2, null);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ boolean o0o0o0OoOo0o0oO0oO() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
        }
        return false;
    }

    public void o0o0o0o0o0oOoOoOo0() {
        o0o0o0oOoO0oOo0OoO.clearFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) ((Context) this.oOo0Oo0oO0Oo0O0Oo0).getSystemService(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9505, new byte[]{100, -47, 100, -41, 100, -54, 100, -50, 100, -56, 100, -30, 100, -45, 100, -38, 100, -60, 100, -39, 100, -35, 100, -41}));
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(o0o0o0oOoO0oOo0OoO.getWindowToken(), 0);
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0o0o0oOoO0oOo0OoO(String str) {
        int i = 1;
        int i2 = 0;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = (o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0;
                if (((com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO) this.O0o0oOoOo0oOoO0o0O) != null) {
                    if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4667), new byte[]{-64, 68, -54, -92, -29, -50, 16, 112, -28, -89}).equals(((com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO) this.O0o0oOoOo0oOoO0o0O).oOo0Oo0oO0Oo0O0Oo0)) {
                        com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0o0oOoOo0oOoO0o0O.oO0o0O0O0o0o0oOo0o();
                        o0o0oOoOo0oOoO0o0OOO0o0O0O0o0o0oOo0o.oOoO0O0O0o0oOoOoO0(str);
                        AwInit.execute(new com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0OoO0OoOoOo0oO0oO(o0o0oOoOo0oOoO0o0OOO0o0O0O0o0o0oOo0o, i2));
                        if (o0o0o0oooo0ooo0ooo != null) {
                            o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O = o0o0oOoOo0oOoO0o0OOO0o0O0O0o0o0oOo0o.toString();
                        }
                        return o0o0o0O0O0OoO0oOo0(null);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32515, new byte[]{96, 2, 96, 14, 96, 14, 96, 10, 96, 8, 96, 4}), str);
                LinkedHashMap linkedHashMapOOo0oO0oOo0Oo0o0oO = ((com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.oOo0Oo0oO0Oo0O0Oo0) this.O0OoO0OoOoOo0oO0oO).oOo0oO0oOo0Oo0o0oO(linkedHashMap);
                com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0o0oOoOo0oOoO0o0O O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O(o0o0o0oooo0ooo0ooo);
                AwInit.execute(new com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O, i));
                AwInit.execute(new com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O, i2));
                return o0o0o0O0O0OoO0oOo0(linkedHashMapOOo0oO0oOo0Oo0o0oO);
            default:
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 775, new byte[]{99, -42, -79, -75, -40, -126, 108, 29, 54, 82, -101, 120}), str);
                LinkedHashMap linkedHashMapO0O0oOo0o0OoOo0o0o = ((com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.oOo0Oo0oO0Oo0O0Oo0) this.O0OoO0OoOoOo0oO0oO).o0O0oOo0o0OoOo0o0o(linkedHashMap2);
                com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.O0o0oOoOo0oOoO0o0O O0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.O0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O((o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0);
                AwInit.execute(new com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O2, i2));
                AwInit.execute(new com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O2, i));
                return oO0o0O0oOoOoO0OoOo(linkedHashMapO0O0oOo0o0OoOo0o0o);
        }
    }

    public boolean o0o0oO0O0OoO0o0OoO() {
        if (((com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO) this.O0o0oOoOo0oOoO0o0O) != null) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13729, new byte[]{43, -73, 59, -7, 22, 112, 12, 27}).equals(((com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO) this.O0o0oOoOo0oOoO0o0O).oOo0Oo0oO0Oo0O0Oo0);
        }
        return false;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String o0o0oO0o0O0O0OoOo0() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
        }
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O();
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                this.O0o0oOoOo0oOoO0o0O = o0ooo0oo0oooo0o0oo;
                break;
            default:
                this.O0o0oOoOo0oOoO0o0O = o0ooo0oo0oooo0o0oo;
                break;
        }
    }

    public byte[] oO0Oo0o0oO0o0Oo0Oo(byte[] bArr, byte[] bArr2, byte[] bArr3, String str) {
        StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str);
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18114, new byte[]{4, 60}));
        sbOO0oO0oOo0oO0oO0Oo.append(O0OoO0o0o0oOo0oO0O(bArr));
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12458, new byte[]{-41, 126}));
        sbOO0oO0oOo0oO0oO0Oo.append(O0OoO0o0o0oOo0oO0O(bArr2));
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9096, new byte[]{42, 125}));
        sbOO0oO0oOo0oO0oO0Oo.append(O0OoO0o0o0oOo0oO0O(bArr3));
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14116, new byte[]{102, -8}));
        sbOO0oO0oOo0oO0oO0Oo.append((String) this.O0OoO0OoOoOo0oO0oO);
        String string = sbOO0oO0oOo0oO0oO0Oo.toString();
        SecureRandom secureRandom = O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
        return string.getBytes(StandardCharsets.UTF_8);
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo
    public void oO0OoOoO0o0Oo0Oo0o(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0, int i) {
        if (o0oooooo0o0oooooo0 instanceof com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) {
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0;
            if (((com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO) this.O0o0oOoOo0oOoO0o0O).o0OoO0oO0oOoO0O0oO((com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) this.oOo0Oo0oO0Oo0O0Oo0, oooo0o0o0o0oooooo0)) {
                ((OoO0oO0O0oO0O0oO0o) this.O0OoO0OoOoOo0oO0oO).add(oooo0o0o0o0oooooo0);
            }
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public String oO0o0O0O0o0o0oOo0o() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0();
            default:
                return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31271), new byte[]{-127, 52, 64, -38, -96, 35, 80, 91, -88, 102, 84, 48, -86, 42, 85, 45, 42, -15, -107, 33, 74, -50, -91, 126, 82, -54, 41, 53, -108, -61, 74, 49, 37, 95, 18, -69, 9, 41, -124, -54, -62, 63, 97, 6, -80, -25, -40, 101, -20, 20, -10, 120, 123, 62, 61, -26, -98, -17, 79, 38, 39, -58, -109, -118, -55, -128, -28, -98, 114, 22, -71, 112, 92, -43, 46, 24, -105, 125, -53, -6, -27, -1, 114, -105, 57, 42, -100, -53, -50, 40, 103, 66, -77, -58, 89, -12, 44, -107, -106, 5, -53, 93, -27, -95, 114, -81, 57, 3, -100, -122, 78, 41});
        }
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o oO0o0O0oOoOoO0OoOo(LinkedHashMap linkedHashMap) {
        o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = (o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0;
        String strOo0o0oOo0oOoOo0O0o = Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23214), new byte[]{26, 90, -115, 115, 70, -31, 35, 44, 17, -54, 8, -76}), linkedHashMap);
        if (TextUtils.isEmpty(strOo0o0oOo0oOoOo0O0o)) {
            strOo0o0oOo0oOoOo0O0o = o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO;
        }
        String strOo0o0oOo0oOoOo0O0o2 = Oo0o0oOo0oOoOo0O0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30245), new byte[]{5, 48, -126, -35, 65, 32, -96, -62, 80, 58, 40, 88, 20, 124, 10, 112, -123, 100, 66, -10, 33, 40, -112, -49, -56, 62}), linkedHashMap);
        if (TextUtils.isEmpty(strOo0o0oOo0oOoOo0O0o2)) {
            strOo0o0oOo0oOoOo0O0o2 = o0o0o0oooo0ooo0ooo.O0o0oOoOo0oOoO0o0O;
        }
        return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9635, new byte[]{-44, -93, -22, 1, -11, 89, -6, -4, -3, 57}), strOo0o0oOo0oOoOo0O0o, strOo0o0oOo0oOoOo0O0o2, null);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ boolean oO0o0o0O0O0oOoOo0o() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
        }
        return false;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void oO0oO0oOo0oO0oO0Oo() {
        int i = this.o0OoO0oO0oOoO0O0oO;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public String oOo0Oo0oO0Oo0O0Oo0() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
        }
        return ((o0o0o0oOoO0oOo0OoO) this.oOo0Oo0oO0Oo0O0Oo0).O0OoO0OoOoOo0oO0oO;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo oOoO0O0O0o0oOoOoO0() {
        String strO0o0oO0o0O0O0OoOo0;
        String strOO0o0o0O0O0oOoOo0o;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5426, new byte[]{-42, 78, 33, 79, 6, 11, -16, 59, -80, -81, 28, 105, 53, 86, 26, -118, -115, 108, -58, -101, -29, 119, 113, -24, -72, -70, 92, 5, 46, 94, -105, 115, -53, -24});
                String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18597, new byte[]{-28, 108, 114, 120, 57, 100, 28, -18, 14, 43, 7, 68});
                if (((com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO) this.O0o0oOoOo0oOoO0o0O) != null) {
                    if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32666, new byte[]{9, 112, 3, -111, 42, -8, -39, 71, 45, -105}).equals(((com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO) this.O0o0oOoOo0oOoO0o0O).oOo0Oo0oO0Oo0O0Oo0)) {
                        strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28126, new byte[]{89, 33, 93, 68, -125, -79, -46, -11, -46, -29, -46, -30, -46, -27, -46, -15, -119, 87, -125, -73, -86, -35, -46, -3, -46, -14, -100, -42, 69, -40, 89, 103, -83, -88, -128, -34, -89, -99, -88, -65, -46, -21});
                        strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5615, new byte[]{-119, -47, -125, 48, -86, 89});
                    }
                }
                String str = strOO0o0O0O0o0o0oOo0o;
                String str2 = strOO0o0O0O0o0o0oOo0o2;
                String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5313), new byte[]{105, 11, 105, 10, 105, 13, 105, 73, 105, 95, 105, 81});
                String strOO0o0O0O0o0o0oOo0o3 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7440), new byte[]{27, -98, 13, -26, 6, -34, -4, 36, -73, 98});
                String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19040), new byte[]{-104, -96, -125, 94, 113, -66, 19, 119, 19, 102, 19, 102, 19, 98, 19, 119, 101, 44, 76, 2, 118, -18, 76, 88});
                if (o0o0oO0O0OoO0o0OoO()) {
                    strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5979), new byte[]{-49, 31, 11, -105, 49, -64, 27, 70, 11, 9, 38, -125, 60, -23});
                } else {
                    strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21997, new byte[]{7, 98, -61, -21, -7, -65, -116, -74, -116, -96, -116, -95, -116, -90, -116, -78, -116, -36, -116, -52, -116, -49, -116, -66, -18, -14, -12, -103});
                }
                return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(strO0o0oO0o0O0O0OoOo02, strOO0o0O0O0o0o0oOo0o3, -15628802, strOO0o0o0O0O0oOoOo0o2, strO0o0oO0o0O0O0OoOo0, str2, str, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1147, new byte[]{-100, 61, 78, 55, -89, 54, 94, -89, -70, 55}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17815), new byte[]{-114, -80, -114, -80, -114, -76, -43, 71, -10, -128}));
            default:
                String strOO0o0o0O0O0oOoOo0o3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26322), new byte[]{35, -30, 35, -31, 35, -23, 35, -28, 35, -11});
                String strOO0o0o0O0O0oOoOo0o4 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25249, new byte[]{93, -66, 87, -39, 70, -87, 79, 32});
                String strOO0o0o0O0O0oOoOo0o5 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6361), new byte[]{-60, -126, -33, 124, 45, -100, 43, 51, 33, 84, 57, 14, 16, 32, 42, -52, 16, 122});
                if (Oo0O0O0o0oOoO0o0Oo()) {
                    strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19961), new byte[]{79, 115, -83, 61, 4, 9, 103, 62, 83, -87, -20, 79, 63, 19});
                } else {
                    strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15363), new byte[]{84, 17, -112, -103, -86, -50, -69, -96, -79, -57, -96, -73, -87, 62, -33, -58, -33, -89, -33, -106, -33, -106, -33, -58, -67, -115, -89, -25});
                }
                return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(strOO0o0o0O0O0oOoOo0o3, strOO0o0o0O0O0oOoOo0o4, -13927169, strOO0o0o0O0O0oOoOo0o5, strOO0o0o0O0O0oOoOo0o, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30837), new byte[]{-39, -128, 38, -88, -123, -8, -79, -62, 16, 83, -70, -77, -35, 10, 110, -53, 55, 61, 27, -62, -115, -67, -58, -113, -100, 121, 38, -70, 11, -40, -8, 69, -42, 23, -21, 89, 117, -55, -70, -109, -35, 48, 110, -30}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28075), new byte[]{-96, -28, -86, -126, 73, -122, -105, 86}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4442, new byte[]{-45, -49, 53, -27, -10, 36, -82, -16}));
        }
    }

    private final /* synthetic */ void O0OoOo0OoOoO0oO0Oo() {
    }

    private final void Oo0O0o0oO0o0oOoOo0() {
    }

    private final /* synthetic */ void OoO0O0O0O0Oo0oO0O0() {
    }

    private final /* synthetic */ void OoO0oO0O0oO0O0oO0o() {
    }

    private final /* synthetic */ void o0oO0oO0O0oO0O0O0o() {
    }

    private final /* synthetic */ void O0OoO0oO0oO0o0o0o0(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
    }

    private final /* synthetic */ void o0O0Oo0oO0o0o0oOoO(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
    }

    private final /* synthetic */ void o0OoOoOo0o0OoOo0oO(boolean z) {
    }

    private final /* synthetic */ void oO0o0o0OoOo0oO0o0O(boolean z) {
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo
    public void O0o0oOoOo0oOoO0o0O(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0, int i) {
    }

    public oOo0Oo0oO0Oo0O0Oo0(O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O, String str, com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o) {
        this.o0OoO0oO0oOoO0O0oO = 9;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0oOoOoO0O0O0O0o0O == null ? O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO : o0oOoOoO0O0O0O0o0O;
        this.O0OoO0OoOoOo0oO0oO = str == null ? com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19171), new byte[0]) : str;
        this.O0o0oOoOo0oOoO0o0O = oo0o0o0o0o0o0ooo0o;
    }

    public oOo0Oo0oO0Oo0O0Oo0(byte[] bArr, String str, String str2) {
        this.o0OoO0oO0oOoO0O0oO = 0;
        if (bArr.length == 32) {
            this.oOo0Oo0oO0Oo0O0Oo0 = (byte[]) bArr.clone();
            this.O0OoO0OoOoOo0oO0oO = str;
            this.O0o0oOoOo0oOoO0o0O = str2;
        } else {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-572), new byte[]{-119, -87, -119, -107, -119, -98, -119, -118, -119, -117, -119, -99, -119, -113, -119, -113, -119, -60, -119, -42, -119, -44, -119, -54, -119, -126, -119, -104, -119, -106, -119, -122, -119, -36, -119, -114, -119, -101, -119, -116, -119, -117, -119, -112, -119, -107, -119, -107, -119, -44, -119, -98, -119, -109, -119, -114}));
            throw null;
        }
    }

    public oOo0Oo0oO0Oo0O0Oo0(int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        switch (i) {
            case 5:
                com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
                this.oOo0Oo0oO0Oo0O0Oo0 = ((O0O0o0OoOo0oO0oO0o) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO).Oo0OoO0O0o0OoO0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16118), new byte[]{51, 118, 51, 117, 51, 125, 51, 112, 51, 97}));
                this.O0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o.oOo0Oo0oO0Oo0O0Oo0) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O;
                break;
            default:
                com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO2 = com.github.catvod.spider.merge.o0Oo0oO0o0oO0OoO0o.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO();
                this.oOo0Oo0oO0Oo0O0Oo0 = ((O0O0o0OoOo0oO0oO0o) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO2.o0OoO0oO0oOoO0O0oO).Oo0OoO0O0o0OoO0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2576, new byte[]{51, -87, 51, -87, 51, -83, 51, -24, 51, -7, 51, -10}));
                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO) ooo0oo0oo0oo0o0oo0O0OoO0OoOoOo0oO0oO2.oOo0Oo0oO0Oo0O0Oo0;
                this.O0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o.oOo0Oo0oO0Oo0O0Oo0) ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.oOo0Oo0oO0Oo0O0Oo0) ((LinkedHashMap) o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO).get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25970), new byte[]{122, 89, 122, 88, 122, 95, 122, 27, 122, 13, 122, 3})));
                break;
        }
    }

    public oOo0Oo0oO0Oo0O0Oo0(Activity activity, ImageView imageView) {
        this.o0OoO0oO0oOoO0O0oO = 4;
        this.oOo0Oo0oO0Oo0O0Oo0 = activity;
        this.O0OoO0OoOoOo0oO0oO = imageView;
    }

    public oOo0Oo0oO0Oo0O0Oo0(String str, String str2, String str3) {
        this.o0OoO0oO0oOoO0O0oO = 2;
        this.O0OoO0OoOoOo0oO0oO = str;
        this.O0o0oOoOo0oOoO0o0O = str2;
        this.oOo0Oo0oO0Oo0O0Oo0 = str3;
    }

    public oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0, OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0o, com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo) {
        this.o0OoO0oO0oOoO0O0oO = 7;
        this.oOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo0;
        this.O0OoO0OoOoOo0oO0oO = ooO0oO0O0oO0O0oO0o;
        this.O0o0oOoOo0oOoO0o0O = o0o0o0oooo0o0oo0oo;
    }

    public oOo0Oo0oO0Oo0O0Oo0(Activity activity, com.github.catvod.spider.merge.o0OoOoOo0O0OoOoOo0.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O) {
        this.o0OoO0oO0oOoO0O0oO = 3;
        this.oOo0Oo0oO0Oo0O0Oo0 = activity;
        this.O0OoO0OoOoOo0oO0oO = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(activity, -12940289);
    }

    public oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo) {
        this.o0OoO0oO0oOoO0O0oO = 8;
        this.oOo0Oo0oO0Oo0O0Oo0 = null;
        this.O0OoO0OoOoOo0oO0oO = null;
        this.O0o0oOoOo0oOoO0o0O = o0o0o0oooo0o0oo0oo;
    }
}
