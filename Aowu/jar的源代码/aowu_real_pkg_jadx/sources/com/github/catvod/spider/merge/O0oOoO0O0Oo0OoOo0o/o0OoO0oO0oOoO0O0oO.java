package com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.TextView;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0o0o0oOoO0oOo0OoO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0.oOo0Oo0oO0Oo0O0Oo0;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.O0OoOoO0OoO0o0O0Oo;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.OoO0oO0O0oO0O0oO0o;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0OoOo0O0o0OoOoOoO;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0o0o0o0o0oOoOoOo0;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0oO0oO0O0oO0O0O0o;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.oO0Oo0o0oO0o0Oo0Oo;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.oO0oO0oO0O0Oo0OoO0;
import com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oO0o0O0O0o0o0oOo0o;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract /* synthetic */ class o0OoO0oO0oOoO0O0oO {
    public static volatile AlertDialog o0OoO0oO0oOoO0O0oO;

    public static int O0O0o0OoOo0oO0oO0o(Context context) {
        if (oO0O0O0O0oOoO0O0Oo(context)) {
            return Color.parseColor(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26080, new byte[]{-90, -37, -90, -70, -90, -69, -90, -72, -90, -55, -90, -66, -90, -72}));
        }
        return Color.parseColor(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30757), new byte[]{-41, 107, -41, 124, -41, 9, -41, 124, -41, 125, -41, 125, -41, 120}));
    }

    public static LayerDrawable O0OoO0OoOoOo0oO0oO(Context context) {
        GradientDrawable gradientDrawableO0o0oOoOo0oOoO0o0O = O0o0oOoOo0oOoO0o0O(context, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26522), new byte[]{48, -67, 24, 127, -116, 23, -58, 35, -29, 57, 113, -76, -72, -14, 92, 81, 46, 0}), 8, oO0o0O0O0o0o0oOo0o(context));
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
        return new LayerDrawable(new Drawable[]{gradientDrawableO0o0oOoOo0oOoO0o0O, context.getDrawable(typedValue.resourceId)});
    }

    public static GradientDrawable O0o0oOoOo0oOoO0o0O(Context context, String str, int i, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(O0oOoOoO0O0O0O0o0O(context, i));
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(O0oOoOoO0O0O0O0o0O(context, 1), Color.parseColor(str2));
        return gradientDrawable;
    }

    public static /* synthetic */ String O0oOo0OoOo0o0o0o0o(byte[] bArr) {
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) {
            return oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(bArr);
        }
        return null;
    }

    public static String O0oOoO0O0Oo0OoOo0o(String str) throws IOException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9068, new byte[]{-30, -31, -30, -45, -30, -44, -30, -8, -30, -45, -30, -62, -30, -104, -30, -59, -30, -62, -30, -60, -30, -33, -30, -40, -30, -47, -30, -106, -84, -69, 98, 75, -75, -98, -84, -115, -100, 9, -104, -67, 110, -75, -105, -98}));
            return null;
        }
        com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = new com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0.o0OoO0oO0oOoO0O0oO(str);
        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
        o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.post(new oOo0Oo0oO0Oo0O0Oo0(o0O0o0OoOo0oO0oO0o, o0ooo0oo0oooo0o0oo, 0));
        try {
            if (!o0ooo0oo0oooo0o0oo.o0o0o0oOoO0oOo0OoO.await(o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0(), TimeUnit.MILLISECONDS) && o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO(null, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
                o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.post(new oOo0Oo0oO0Oo0O0Oo0(o0O0o0OoOo0oO0oO0o, o0ooo0oo0oooo0o0oo, 1));
            }
            if (o0ooo0oo0oooo0o0oo.oOoO0O0O0o0oOoOoO0 == null) {
                return o0ooo0oo0oooo0o0oo.o0o0oO0o0O0O0OoOo0;
            }
            throw o0ooo0oo0oooo0o0oo.oOoO0O0O0o0oOoOoO0;
        } catch (InterruptedException e) {
            InterruptedIOException interruptedIOException = new InterruptedIOException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5247), new byte[]{110, 73, 55, 106, -101, -27, 77, -115, -90, -124, 83, 4, -87, -104, -33, 43, 70, 44, -56, -59, -124, -74, 0, -32}));
            interruptedIOException.initCause(e);
            o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO(null, interruptedIOException);
            o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.post(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0OoO0oO0oOoO0O0oO(o0O0o0OoOo0oO0oO0o, o0ooo0oo0oooo0o0oo, interruptedIOException, 10));
            Thread.currentThread().interrupt();
            throw interruptedIOException;
        }
    }

    public static int O0oOoOoO0O0O0O0o0O(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static /* synthetic */ String OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo) {
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0) {
            return null;
        }
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public static synchronized /* synthetic */ String o0O0oO0O0oO0O0o0Oo(int i, String str) {
        StringBuilder sb;
        char c = (char) (((i << 9) ^ ((i >>> 7) ^ i)) ^ 47326);
        try {
            sb = new StringBuilder();
            for (int i2 = 0; i2 < str.length(); i2++) {
                c = (char) ((c >> 1) | (((char) (((((c >> 2) ^ c) ^ (c >> 3)) ^ (c >> 5)) & 1)) << 15));
                sb.append((char) (str.charAt(i2) ^ c));
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    public static oO0o0O0O0o0o0oOo0o o0Oo0o0O0o0o0o0O0o(String str) {
        oO0Oo0o0oO0o0Oo0Oo oo0oo0o0oo0o0oo0oo;
        com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.oOo0Oo0oO0Oo0O0Oo0();
        StringReader stringReader = new StringReader(str);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o(ooo0oo0oo0oo0o0oo0);
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o = new oO0o0O0O0o0o0oOo0o("");
        ooo0oo0oo0oo0o0oo0.O0o0oOoOo0oOoO0o0O = oo0o0o0o0o0o0ooo0o;
        oo0o0o0o0o0o0ooo0o.oO0O0O0O0oOoO0O0Oo = o0O0o0OoOo0oO0oO0o;
        ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO = o0O0o0OoOo0oO0oO0o;
        ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o = oO0oO0oO0O0Oo0OoO0.O0OoO0OoOoOo0oO0oO;
        com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = new com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0OoO0oO0oOoO0O0oO(stringReader, 32768);
        ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0 = o0ooo0oo0oooo0o0oo;
        OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0o = (OoO0oO0O0oO0O0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO;
        ooO0oO0O0oO0O0oO0o.getClass();
        o0ooo0oo0oooo0o0oo.o0o0oO0o0O0O0OoOo0 = null;
        ooo0oo0oo0oo0o0oo0.O0O0o0OoOo0oO0oO0o = null;
        ooo0oo0oo0oo0o0oo0.O0OoO0OoOoOo0oO0oO = new o0o0o0o0o0oOoOoOo0(ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0, ooO0oO0O0oO0O0oO0o);
        ooo0oo0oo0oo0o0oo0.O0oOoOoO0O0O0O0o0O = new ArrayList(32);
        ooo0oo0oo0oo0o0oo0.o0o0oO0o0O0O0OoOo0 = new HashMap();
        ooo0oo0oo0oo0o0oo0.o0o0o0oOoO0oOo0OoO = "";
        ooo0oo0oo0oo0o0oo0.o0OoO0o0Oo0o0o0OoO = o0oO0oO0O0oO0O0O0o.o0OoO0oO0oOoO0O0oO;
        ooo0oo0oo0oo0o0oo0.o0o0o0OoOo0o0oO0oO = null;
        ooo0oo0oo0oo0o0oo0.o0O0oO0O0oO0O0o0Oo = false;
        ooo0oo0oo0oo0o0oo0.o0OoOoOo0O0OoOoOo0 = null;
        ooo0oo0oo0oo0o0oo0.O0oOo0OoOo0o0o0o0o = null;
        ooo0oo0oo0oo0o0oo0.OoO0oOoO0O0Oo0oO0o = new ArrayList();
        ooo0oo0oo0oo0o0oo0.oO0o0o0O0O0oOoOo0o = new ArrayList();
        ooo0oo0oo0oo0o0oo0.o0Oo0o0O0o0o0o0O0o = new ArrayList();
        ooo0oo0oo0oo0o0oo0.oO0OoOoO0o0Oo0Oo0o = new o0OoOo0O0o0OoOoOoO();
        ooo0oo0oo0oo0o0oo0.O0oOoO0O0Oo0OoOo0o = true;
        ooo0oo0oo0oo0o0oo0.oO0oO0oOo0oO0oO0Oo = false;
        o0o0o0o0o0oOoOoOo0 o0o0o0o0o0ooooooo0 = ooo0oo0oo0oo0o0oo0.O0OoO0OoOoOo0oO0oO;
        do {
            O0OoOoO0OoO0o0O0Oo o0OoOoO0OoO0o0O0Oo = o0o0o0o0o0ooooooo0.o0OoO0o0Oo0o0o0OoO;
            while (!o0o0o0o0o0ooooooo0.O0oOoOoO0O0O0O0o0O) {
                o0o0o0o0o0ooooooo0.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O(o0o0o0o0o0ooooooo0, o0o0o0o0o0ooooooo0.o0OoO0oO0oOoO0O0oO);
            }
            StringBuilder sb = o0o0o0o0o0ooooooo0.O0O0o0OoOo0oO0oO0o;
            if (sb.length() != 0) {
                String string = sb.toString();
                sb.delete(0, sb.length());
                o0OoOoO0OoO0o0O0Oo.oOo0Oo0oO0Oo0O0Oo0 = string;
                o0o0o0o0o0ooooooo0.o0o0o0oOoO0oOo0OoO = null;
                oo0oo0o0oo0o0oo0oo = o0OoOoO0OoO0o0O0Oo;
            } else {
                String str2 = o0o0o0o0o0ooooooo0.o0o0o0oOoO0oOo0OoO;
                if (str2 != null) {
                    o0OoOoO0OoO0o0O0Oo.oOo0Oo0oO0Oo0O0Oo0 = str2;
                    o0o0o0o0o0ooooooo0.o0o0o0oOoO0oOo0OoO = null;
                    oo0oo0o0oo0o0oo0oo = o0OoOoO0OoO0o0O0Oo;
                } else {
                    o0o0o0o0o0ooooooo0.O0oOoOoO0O0O0O0o0O = false;
                    oo0oo0o0oo0o0oo0oo = o0o0o0o0o0ooooooo0.O0o0oOoOo0oOoO0o0O;
                }
            }
            ooo0oo0oo0oo0o0oo0.oO0oO0oO0O0Oo0OoO0(oo0oo0o0oo0o0oo0oo);
            oo0oo0o0oo0o0oo0oo.o0o0o0oOoO0oOo0OoO();
        } while (oo0oo0o0oo0o0oo0oo.o0OoO0oO0oOoO0O0oO != 6);
        ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O();
        ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0 = null;
        ooo0oo0oo0oo0o0oo0.O0OoO0OoOoOo0oO0oO = null;
        ooo0oo0oo0oo0o0oo0.O0oOoOoO0O0O0O0o0O = null;
        ooo0oo0oo0oo0o0oo0.o0o0oO0o0O0O0OoOo0 = null;
        return ooo0oo0oo0oo0o0oo0.O0o0oOoOo0oOoO0o0O;
    }

    public static /* synthetic */ O0oOoOoO0O0O0O0o0O o0OoO0o0Oo0o0o0OoO(O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O, ArrayList arrayList) {
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() != 0 || com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) {
            return null;
        }
        o0oOoOoO0O0O0O0o0O.Oo0O0o0oO0o0oOoOo0(arrayList);
        return o0oOoOoO0O0O0O0o0O;
    }

    public static void o0OoO0oO0oOoO0O0oO(TextView textView, Context context) {
        textView.setTextSize(14.0f);
        textView.setTextColor(Color.parseColor(oOoO0O0O0o0oOoOoO0(context)));
        textView.setGravity(17);
        int iO0oOoOoO0O0O0O0o0O = O0oOoOoO0O0O0O0o0O(context, 8);
        textView.setPadding(0, iO0oOoOoO0O0O0O0o0O, 0, iO0oOoOoO0O0O0O0o0O);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setMarqueeRepeatLimit(-1);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(false);
        textView.setOnFocusChangeListener(new oOoO0O0O0o0oOoOoO0(1, context));
    }

    public static String o0OoOoOo0O0OoOoOo0(o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) {
            return null;
        }
        o0o0o0oooo0ooo0ooo.getClass();
        File fileO0oOoOoO0O0O0O0o0O = o0o0o0oOoO0oOo0OoO.O0oOoOoO0O0O0O0o0O();
        boolean z = fileO0oOoOoO0O0O0O0o0O.isFile() && fileO0oOoOoO0O0O0O0o0O.length() > 0;
        boolean zOO0Oo0o0oO0o0Oo0Oo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0Oo0o0oO0o0Oo0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28450), new byte[]{-48, 78, -48, 76, -48, 77, -48, 68, -48, 93, -48, 89, -48, 117, -48, 92, -48, 65, -48, 71, -48, 66, -48, 66, -48, 86, -48, 126, -48, 70, -48, 76, -48, 82, -48, 88}), false);
        if (z && zOO0Oo0o0oO0o0Oo0Oo) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7947), new byte[]{-62, 93, 22, -48, 105, 22, 108, -17, -82, -42, 51, -51, 50, 2, -103, 104, 76, -6, -90, 45, -45, 99, -23, -10, -12, -65});
        }
        if (z) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3409, new byte[]{-21, 37, -17, -48, -8, 42, 73, -51, -47, -5, -31, -25});
        }
        if (zOO0Oo0o0oO0o0Oo0Oo) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20185), new byte[]{94, 100, 90, -112, 77, 105, -4, -113, 3, -59, 3, -10, 3, -14, 3, -11, 3, -5, 3, -23});
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3294), new byte[]{38, 125, 121, -84, -34, -88});
    }

    public static /* synthetic */ OoO0oO0O0oO0O0oO0o o0o0o0OoOo0o0oO0oO(oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o, String str) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) {
            return null;
        }
        return oo0o0o0o0o0o0ooo0o.o0OoOo0O0o0OoOoOoO(str);
    }

    public static String o0o0o0oOoO0oOo0OoO(Context context) {
        if (oO0O0O0O0oOoO0O0Oo(context)) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9317, new byte[]{-19, -35, -19, -53, -19, -56, -19, -66, -19, -50, -19, -67, -19, -53});
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3458, new byte[]{16, 38, 16, 51, 16, 61, 16, 64, 16, 64, 16, 64, 16, 50});
    }

    public static int o0o0oO0o0O0O0OoOo0(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.selectableItemBackgroundBorderless, typedValue, true);
        return typedValue.resourceId;
    }

    public static boolean oO0O0O0O0oOoO0O0Oo(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static void oO0OoOoO0o0Oo0Oo0o(JSONArray jSONArray, String str, com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
        }
        AwInit.run(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0OoO0oO0oOoO0O0oO(6, (String[]) arrayList.toArray(new String[0]), o0O0o0OoOo0oO0oO0o, str));
    }

    public static String oO0o0O0O0o0o0oOo0o(Context context) {
        if (oO0O0O0O0oOoO0O0Oo(context)) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11164, new byte[]{16, 59, 16, 90, 16, 89, 16, 88, 16, 95, 16, 94, 16, 93});
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6072), new byte[]{-124, 104, -124, 122, -124, 121, -124, 120, -124, 127, -124, 126, -124, 125});
    }

    public static /* synthetic */ String oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0) {
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0 && com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            return oooo0o0o0o0oooooo0.oO0Oo0o0oO0o0Oo0Oo();
        }
        return null;
    }

    public static void oO0oO0oOo0oO0oO0Oo(TextView textView, boolean z) {
        String strOO0o0o0O0O0oOoOo0o;
        if (z) {
            strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13797, new byte[]{-4, 126, -4, 110, -4, 110, -4, 103, -4, 111, -4, 30, -4, 104});
        } else {
            strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10092, new byte[]{-26, -99, -26, -121, -26, -121, -26, -121, -26, -121, -26, -121, -26, -121});
        }
        textView.setTextColor(Color.parseColor(strOO0o0o0O0O0oOoOo0o));
        textView.setSelected(z);
    }

    public static BitmapDrawable oOo0Oo0oO0Oo0O0Oo0(Context context, int i, int i2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(i2);
        paint.setStyle(Paint.Style.FILL);
        float f = i / 24.0f;
        Path path = new Path();
        float f2 = f * 14.0f;
        path.moveTo(15.5f * f, f2);
        path.rLineTo((-0.79f) * f, 0.0f);
        path.rLineTo((-0.28f) * f, (-0.27f) * f);
        float f3 = 15.41f * f;
        float f4 = 12.59f * f;
        float f5 = 16.0f * f;
        float f6 = 11.11f * f;
        float f7 = 9.5f * f;
        path.cubicTo(f3, f4, f5, f6, f5, f7);
        float f8 = 5.91f * f;
        float f9 = 13.09f * f;
        float f10 = 3.0f * f;
        path.cubicTo(f5, f8, f9, f10, f7, f10);
        path.cubicTo(f8, f10, f10, f8, f10, f7);
        path.cubicTo(f10, f9, f8, f5, f7, f5);
        path.cubicTo(f6, f5, f4, f3, f * 13.73f, 14.43f * f);
        path.rLineTo(0.27f * f, 0.28f * f);
        path.rLineTo(0.0f, 0.79f * f);
        float f11 = 5.0f * f;
        path.rLineTo(f11, 4.99f * f);
        path.lineTo(20.49f * f, 19.0f * f);
        path.rLineTo((-4.99f) * f, (-5.0f) * f);
        path.close();
        path.moveTo(f7, f2);
        float f12 = 7.01f * f;
        float f13 = f * 11.99f;
        path.cubicTo(f12, f2, f11, f13, f11, f7);
        path.cubicTo(f11, f12, f12, f11, f7, f11);
        path.cubicTo(f13, f11, f2, f12, f2, f7);
        path.cubicTo(f2, f13, f13, f2, f7, f2);
        path.close();
        path.setFillType(Path.FillType.EVEN_ODD);
        canvas.drawPath(path, paint);
        return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
    }

    public static String oOoO0O0O0o0oOoOoO0(Context context) {
        if (oO0O0O0O0oOoO0O0Oo(context)) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28897), new byte[]{66, 22, -95, 92, -48, -53, -24, 0, -12, 101, 122, 87, -67, 78});
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23460), new byte[]{20, -100, 10, 111, -123, 31, 66, -89, 33, 123, 16, -107, -120, 98});
    }
}
