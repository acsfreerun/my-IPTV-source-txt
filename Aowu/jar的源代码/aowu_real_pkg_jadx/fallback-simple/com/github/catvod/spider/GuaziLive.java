package com.github.catvod.spider;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class GuaziLive extends Spider {
    public static String O0OoO0OoOoOo0oO0oO = null;
    public static String[] O0o0oOoOo0oOoO0o0O = null;
    public static int O0oOoOoO0O0O0O0o0O = 180962174;

    public GuaziLive() {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19513;
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{-6, 46, -3, 115, -2, -41, 127, 11, 63, -29, 31, -126, -113, -96, -57, -95, 99, -70, 49, -59, 24, -58, -116, 73, 70, 7, 35, 62, -111, -15, -56, -23});
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10915;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{117, 90, 117, 88, 117, 90, 117, 90, 117, 90, 117, 91, 117, 90, 117, 83, 117, 90, 117, 90, 117, 90, 117, 89, 117, 90, 117, 88, 117, 90, 117, 93});
    }

    public static void O0O0o0OoOo0oO0oO0o(Bitmap r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.isRecycled() == true) goto L8;
        r1.recycle();
        return;
    }

    public static void O0OoO0OoOoOo0oO0oO(Canvas r5, Bitmap r6, Path r7, RectF r8, Paint r9) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.isRecycled() == true) goto L13;
        float r0 = (r6.getWidth() * 1.0f) / r6.getHeight();
        float r1 = r8.width() / r8.height();
        if (r0 <= r1) goto L9;
        int r02 = Math.round(r6.getHeight() * r1);
        int r12 = (r6.getWidth() - r02) / 2;
        Rect r3 = new Rect(r12, 0, r02 + r12, r6.getHeight());
    L10:
        r5.save();
        r5.clipPath(r7);
        r5.drawBitmap(r6, r3, r8, r9);
        r5.restore();
        return;
    L9:
        int r03 = Math.round(r6.getWidth() / r1);
        int r13 = (r6.getHeight() - r03) / 2;
        r3 = new Rect(0, r13, r6.getWidth(), r03 + r13);
        goto L10
    }

    public static String O0o0oOoOo0oOoO0o0O(JSONObject r3) {
        String r32 = r3.toString();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1622);
        String r1 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-52, 82, 102, 77, 51, 72, -103, -60, -52, -124, -26, 49, -13, 121, -7, -51, -4, -116, 126, 94, 63, 11, 31, -81, 15, -12, 7, -57, 3, -115, 1, -41});
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18945);
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(r32, r1, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-73, 119, -73, 116, -73, 117, -73, 116, -73, 115, -73, 115, -73, 113, -73, 121, -73, 127, -73, 126, -73, 125, -73, 127, -73, 123, -73, 120, -73, 121, -73, 127}));
    }

    public static HashMap O0oOoOoO0O0O0O0o0O() {
        HashMap r0 = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4117;
        String r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{35, -4, 35, -38, 35, -52, 35, -37, 35, -124, 35, -24, 35, -50, 35, -52, 35, -57, 35, -35});
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18032);
        r0.put(r1, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{-42, 43, -21, 73, -11, -7, -6, -68, -3, 16, 126, -62, -65, 118, 95, -97, -81, -8, -41, -38, -21, -57, -11, -44, 122, -51}));
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7821);
        String r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-5, 33, -5, 12, -5, 14, -5, 21, -5, 3, -5, 9, -5, 16, -5, 72, -5, 62, -5, 18, -5, 24, -5, 12});
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21869);
        r0.put(r12, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{92, -73, -82, 27, -41, 69, -21, -10, -11, -92, -6, -123, 125, 18, 62, -51, -97, 53, 79, -63, -89, -71, 83, -60, -87, -115, -44, -41, 106, 10, 53, 73, -102, -24, -51, 98, -26, -63, -13, 60, -7, -37, -4, -71, -2, 71, 127, 64, -65, -24, -33, -95, -17, -125, 119, -99, 59, -102, -99, -109, -50, -102, -25, 26, 115, -37}));
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21991;
        String r13 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[]{-126, -92, -126, -65, -126, -69, -126, -75, -126, -66});
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-471);
        r0.put(r13, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[0]));
        int r42 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3658);
        String r14 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[]{-44, 124, -22, 99, -11, 110, 122, -26, -67, 47, -34, -44, -17, 125, 119, -34, 59, -79, -99, -104, 78, -122, -89, 19, 83, -46, 41, -80});
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1537;
        r0.put(r14, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r52, new byte[]{7, -19, 7, -15, 7, -20, 7, -13, 7, -18, 7, -11, 7, -17}));
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9434);
        String r15 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{-47, 8, 104, -51, -76, 58, -38, 93, 109, 58, 54, -5, 27, 41, 13, -61, -122, -91, -61, 14, 97, -37, 48, -88, -104, 0});
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8933);
        r0.put(r15, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r43, new byte[]{-17, 11, -9, -57, -5, -75, 125, -128}));
        int r16 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27058;
        String r17 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r16, new byte[]{-29, -26, 113, -82, 56, -120, 28, 21, -114, 86, 71, 104, 35, -93, 17, -92, 8, -117, 4, 16, 2, 86, 1, 114, 0, -21, 0, 43});
        int r23 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25904);
        r0.put(r17, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r23, new byte[0]));
        return r0;
    }

    public static String getVSlogo(String r4, String r5) {
        JSONObject r0 = new JSONObject();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18212;
        r0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{12, 17, 12, 23, 12, 22, 12, 31}), r4);
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12221;
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{79, -91, -89, -107, -45, -112, 105, -127}), r5);
        StringBuilder r42 = new StringBuilder();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31660);
        r42.append(Proxy.getProxyUrlDo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-48, -39, -48, -3, -48, -31, -48, -29, -48, -20, -48, -27})));
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17088;
        r42.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{-124, 49, 66, 111, 33, 100, 16, -10, 8, 32, -124, 29}));
        byte[] r52 = r0.toString().getBytes();
        String[] r02 = oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
        r42.append(Base64.encodeToString(r52, 10));
        return r42.toString();
    }

    public static String o0OoO0oO0oOoO0O0oO(JSONObject r15) {
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23681;
        int r02 = r15.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{-54, 68, -27, 75, -14, -7, -7, 49, 124, -61, -66, 37, -33, 93, 111, -25}));
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28994;
        String r2 = r15.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{31, -120, -113, -109, -57, -115, -29, -97, -15, -106, -8, -96, 124, 12, 62, 75, 31, 126, -113, -5, -57, -78, 99, -112, 49, -82, 24, -111, 12, 18, -122, 88, -61, 112}));
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29399;
        JSONObject r4 = r15.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-33, -119, -33, -113, -33, -114, -33, -121}));
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31202);
        JSONObject r1 = r15.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{-57, -54, -29, -73, 113, -100, 56, -98, -100, 15, -50, 84, 103, 112, 51, -24}));
        if (r4 != null) goto L15;
        int r9 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24620;
        String r8 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r9, new byte[]{121, 115});
        if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) goto L7;
    L16:
        if (r1 != null) goto L27;
        int r10 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3021);
        String r92 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r10, new byte[]{110, 56});
        int r102 = O0oOoOoO0O0O0O0o0O;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r102, 8, 7, 1, r102) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L29;
        switch((1629244408 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -257056708: goto L26;
            case 486158528: goto L25;
            case 1629244408: goto L24;
            case 1661181407: goto L23;
            default: goto L21;
        };
    L21:
        int r103 = O0oOoOoO0O0O0O0o0O + 30;
    L22:
        O0oOoOoO0O0O0O0o0O = r103 & (-2);
        goto L29
    L23:
        r103 = ((O0oOoOoO0O0O0O0o0O + 146) & (-2)) + 96;
        goto L22
    L24:
        r103 = O0oOoOoO0O0O0O0o0O + 224;
        goto L22
    L25:
        r103 = ((O0oOoOoO0O0O0O0o0O + 130) & (-2)) + 236;
        goto L22
    L26:
        r103 = O0oOoOoO0O0O0O0o0O + 214;
    L29:
        if (r4 != null) goto L31;
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19493;
        String r42 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r11, new byte[]{-26, 91});
    L32:
        if (r1 != null) goto L44;
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24625);
        String r13 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{-25, 92});
        if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) goto L36;
    L45:
        int r122 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3528;
        String r112 = r15.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r122, new byte[]{-124, 42, -124, 57, -124, 42, -124, 33, -124, 59, -124, 16, -124, 33, -124, 46, -124, 34, -124, 42}));
        int r123 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23);
        String r53 = r15.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r123, new byte[]{-47, -74, -47, -80, -47, -90, -47, -95, -47, -92}));
        int r132 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25138;
        String r124 = r15.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r132, new byte[]{31, 30, 31, 3, 31, 7, 31, 15}));
        if (r02 == 1) goto L60;
        int r133 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18002;
        String r7 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r133, new byte[]{-112, 33, -84, 106, 116, -103, 115, 14});
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16188);
        if (r7.equals(r15.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{-76, -27, -76, -29, -76, -11, -76, -31, -76, -25, -76, -32, -76, -39, -76, -1, -76, -8, -76, -16}))) == true) goto L60;
        if (r02 == 2) goto L59;
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10344);
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r72, new byte[]{50, -94, -29, -83}).equals(r2) == true) goto L59;
        StringBuilder r03 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r112);
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-95, 75}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8883), r03, r53);
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3394;
        r03.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{33, -71}));
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5075);
        long r16 = r15.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[]{65, -94, -96, -122, -48, 7, 104, 90, -76, 116, 90, 81, 45, 115, 22, -22, -117, 44, -59, -59}));
        if (r16 > 0) goto L57;
        int r17 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28189);
        String r152 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r17, new byte[0]);
    L58:
        r03.append(r152);
        String r153 = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{56, -43, 95, -34, 103, -9, -75, -83}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6928, r03);
    L61:
        String r154 = r153.trim();
        int r18 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7077;
        String r04 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r18, new byte[]{72, 82, 72, 125, 72, 37});
        int r19 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23028;
        return r154.replaceAll(r04, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r19, new byte[]{-67, -74}));
    L57:
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20567);
        r152 = new SimpleDateFormat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{27, 39, 27, 39, 27, 71, 27, 14, 27, 14, 27, 74, 27, 34, 27, 34, 27, 80, 27, 7, 27, 7}), Locale.getDefault()).format(new Date(r16 * 1000));
    L59:
        StringBuilder r155 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r112);
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-103, 119}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1218, r155, r2);
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13306);
        r155.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r24, new byte[]{60, 109}));
        r155.append(r8);
        int r05 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29948;
        r155.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r05, new byte[]{-107, -92}));
        r155.append(r92);
        int r06 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28834;
        r155.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r06, new byte[]{55, -80, 100, -37, 55, -88}));
        r155.append(r42);
        r153 = O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{65, -110}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31208), r155, r13);
    L60:
        StringBuilder r156 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r112);
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{-89, 77}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13528, r156, r2);
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-54, -10}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16841, r156, r124);
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13469;
        r156.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r25, new byte[]{13, 7}));
        r156.append(r8);
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-94, -40}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25569, r156, r92);
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{117, 10, 105, -33, 29, 112}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18099, r156, r42);
        r153 = O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{127, -2}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21735), r156, r13);
        goto L61
    L36:
        switch(((-1105300876) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1105300876: goto L43;
            case 464698504: goto L42;
            case 1762042778: goto L41;
            case 1820248517: goto L40;
            case 2047657934: goto L39;
            default: goto L37;
        };
    L37:
        int r113 = O0oOoOoO0O0O0O0o0O + 186;
    L38:
        O0oOoOoO0O0O0O0o0O = r113 & (-2);
        goto L45
    L39:
        r113 = ((O0oOoOoO0O0O0O0o0O + 92) & (-2)) + 192;
        goto L38
    L40:
        r113 = ((O0oOoOoO0O0O0O0o0O + 66) & (-2)) + 122;
        goto L38
    L41:
        r113 = ((O0oOoOoO0O0O0O0o0O + 36) & (-2)) + 214;
        goto L38
    L42:
        r113 = ((O0oOoOoO0O0O0O0o0O + 198) & (-2)) + 10;
        goto L38
    L43:
        r113 = O0oOoOoO0O0O0O0o0O + 60;
        goto L38
    L44:
        int r114 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 32158;
        String r115 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r114, new byte[]{66, -34, 66, -42, 66, -40, 66, -45, 66, -19, 66, -64, 66, -45, 66, -34, 66, -52, 66, -38});
        int r134 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29709);
        r13 = r1.optString(r115, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r134, new byte[]{-84, 119}));
        goto L45
    L31:
        int r116 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29797);
        String r117 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r116, new byte[]{-60, 27, 98, 88, -79, 112, 88, -24, 44, 24, 22, 80, 11, 114, -123, -25, -62, -74, -31, 7});
        int r125 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24860);
        r42 = r4.optString(r117, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r125, new byte[]{-79, -23}));
        goto L32
    L27:
        int r104 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6439;
        String r93 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r104, new byte[]{78, -6, 78, -22, 78, -26, 78, -5, 78, -20});
        int r118 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14939);
        r92 = r1.optString(r93, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r118, new byte[]{105, -126}));
        goto L29
    L7:
        switch(((-765796855) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1882149940: goto L14;
            case -1744048153: goto L13;
            case -765796855: goto L12;
            case -531624037: goto L11;
            case 1686261359: goto L10;
            default: goto L8;
        };
    L8:
        int r94 = O0oOoOoO0O0O0O0o0O + 90;
    L9:
        O0oOoOoO0O0O0O0o0O = r94 & (-2);
        goto L16
    L10:
        r94 = ((O0oOoOoO0O0O0O0o0O + 64) & (-2)) + 138;
        goto L9
    L11:
        r94 = O0oOoOoO0O0O0O0o0O + 176;
        goto L9
    L12:
        r94 = O0oOoOoO0O0O0O0o0O + 130;
        goto L9
    L13:
        r94 = ((O0oOoOoO0O0O0O0o0O + 92) & (-2)) + 136;
        goto L9
    L14:
        r94 = ((O0oOoOoO0O0O0O0o0O + 4) & (-2)) + 206;
        goto L9
    L15:
        int r95 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28580;
        String r82 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r95, new byte[]{118, -5, -69, 39, -35, -51, -18, -93, -9, 13});
        int r105 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5055;
        r8 = r4.optString(r82, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r105, new byte[]{110, 123}));
        goto L16
    }

    public static Bitmap o0o0o0oOoO0oOo0OoO(Bitmap r24, Bitmap r25) {
        Bitmap r0 = Bitmap.createBitmap(500, 500, Bitmap.Config.ARGB_8888);
        Canvas r1 = new Canvas(r0);
        Paint r6 = new Paint(7);
        int r12 = Color.rgb(18, 18, 22);
        int r13 = Color.rgb(38, 42, 52);
        Shader.TileMode r22 = Shader.TileMode.CLAMP;
        r6.setShader(new LinearGradient(0.0f, 0.0f, 500.0f, 500.0f, r12, r13, r22));
        r1.drawRect(0.0f, 0.0f, 500.0f, 500.0f, r6);
        r6.setShader(null);
        Path r2 = new Path();
        r2.moveTo(0.0f, 0.0f);
        r2.lineTo(320.0f, 0.0f);
        r2.lineTo(180.0f, 500.0f);
        r2.lineTo(0.0f, 500.0f);
        r2.close();
        Path r9 = new Path();
        r9.moveTo(320.0f, 0.0f);
        r9.lineTo(500.0f, 0.0f);
        r9.lineTo(500.0f, 500.0f);
        r9.lineTo(180.0f, 500.0f);
        r9.close();
        O0OoO0OoOoOo0oO0oO(r1, r24, r2, new RectF(-30.0f, 0.0f, 345.0f, 500.0f), r6);
        O0OoO0OoOoOo0oO0oO(r1, r25, r9, new RectF(155.0f, 0.0f, 530.0f, 500.0f), r6);
        r6.setColor(Color.argb(42, 0, 0, 0));
        r1.drawPath(r2, r6);
        r1.drawPath(r9, r6);
        r6.reset();
        r6.setAntiAlias(true);
        r6.setFilterBitmap(true);
        r6.setDither(true);
        Paint.Style r7 = Paint.Style.FILL;
        r6.setStyle(r7);
        r6.setShader(new RadialGradient(214.0f, 250.0f, 135.0f, Color.argb(120, 255, 22, 60), 0, r22));
        r1.drawCircle(214.0f, 250.0f, 135.0f, r6);
        r6.setShader(new RadialGradient(292.0f, 250.0f, 145.0f, Color.argb(125, 0, 145, 255), 0, r22));
        r1.drawCircle(292.0f, 250.0f, 145.0f, r6);
        r6.setShader(null);
        r6.setStrokeCap(Paint.Cap.ROUND);
        r6.setColor(Color.argb(95, 255, 22, 70));
        r6.setStrokeWidth(34.0f);
        r1.drawLine(312.0f, -25.0f, 172.0f, 525.0f, r6);
        r6.setColor(Color.argb(105, 0, 160, 255));
        r6.setStrokeWidth(34.0f);
        r1.drawLine(328.0f, -25.0f, 188.0f, 525.0f, r6);
        r6.setColor(Color.argb(180, 255, 255, 255));
        r6.setStrokeWidth(13.0f);
        r1.drawLine(320.0f, -20.0f, 180.0f, 520.0f, r6);
        r6.setColor(-1);
        r6.setStrokeWidth(4.0f);
        r1.drawLine(320.0f, -16.0f, 180.0f, 516.0f, r6);
        r6.setStrokeCap(Paint.Cap.BUTT);
        r6.setTypeface(Typeface.create(Typeface.DEFAULT, 3));
        r6.setTextAlign(Paint.Align.CENTER);
        r6.setTextSize(86.0f);
        Paint.FontMetrics r23 = r6.getFontMetrics();
        float r3 = 250.0f - ((r23.ascent + r23.descent) / 2.0f);
        Paint.Style r4 = Paint.Style.STROKE;
        r6.setStyle(r4);
        r6.setStrokeWidth(12.0f);
        r6.setColor(Color.argb(180, 0, 0, 0));
        int r132 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25699;
        r1.drawText(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r132, new byte[]{-69, 97, -69, 100}), 253.0f, 5.0f + r3, r6);
        r6.setStrokeWidth(7.0f);
        r6.setColor(Color.argb(235, 255, 255, 255));
        int r133 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9231);
        r1.drawText(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r133, new byte[]{-59, -61, -59, -57}), 250.0f, r3, r6);
        r6.setStyle(r7);
        r6.setShader(new LinearGradient(172.0f, 205.0f, 328.0f, 295.0f, Color.rgb(35, 245, 255), Color.rgb(255, 35, 180), r22));
        int r10 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7993);
        r1.drawText(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r10, new byte[]{45, -32, 22, -120}), 250.0f, r3, r6);
        r6.setShader(null);
        r6.setStyle(r4);
        r6.setStrokeWidth(2.0f);
        r6.setColor(Color.argb(180, 255, 255, 255));
        int r26 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26812;
        r1.drawText(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r26, new byte[]{9, -89, 9, -94}), 250.0f, r3, r6);
        r6.setStyle(r7);
        return r0;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String r3) {
        if (r3.isEmpty() == false) goto L6;
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17778);
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[0]);
    L6:
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10567;
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-92, -115, -92, -122, -92, -118, -92, -126, -92, -121, -92, -110, -92, -119, -92, -108, -92, -114, -92, -9, -92, -12, -92, -5, -92, -14, -92, -22, -92, -74, -92, -25});
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4717);
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(r3, r1, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{127, 33, -65, -70, -33, -12, -17, -46, -9, -63, 123, -55, 61, -52, -98, -57, -49, 79, 103, -113, 51, -17, -103, -36, 76, -57, -90, 73, -45, 13, 105, -87}));
    }

    public static Object[] proxy(Map<String, String> r7) {
        JSONObject r0 = new JSONObject(oO0O0O0O0oOoO0O0Oo.O0oOoOoO0O0O0O0o0O(r7.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-651), new byte[]{-15, 119, -15, 114, -15, 103, -15, 114}))));
        byte[] r72 = O0O0o0OoOo0oO0oO0o.o0O0Oo0oO0o0o0oOoO(r0.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9881, new byte[]{111, 55, -73, -64, 91, -70, 45, -114}))).body().bytes();
        byte[] r02 = O0O0o0OoOo0oO0oO0o.o0O0Oo0oO0o0o0oOoO(r0.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18731), new byte[]{-108, -120, -54, 3, 101, 91, 50, -28}))).body().bytes();
        Bitmap r73 = BitmapFactory.decodeByteArray(r72, 0, r72.length);
        Bitmap r03 = BitmapFactory.decodeByteArray(r02, 0, r02.length);
        Bitmap r1 = o0o0o0oOoO0oOo0OoO(r73, r03);     // Catch: Throwable -> L9
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: Throwable -> L7
        r1.compress(Bitmap.CompressFormat.PNG, 100, r3);     // Catch: Throwable -> L7
        Object[] r32 = {200, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17631), new byte[]{5, -19, 5, -24, 5, -25, 5, -32, 5, -27, 5, -82, 5, -14, 5, -19, 5, -21}), new ByteArrayInputStream(r3.toByteArray())};     // Catch: Throwable -> L7
        O0O0o0OoOo0oO0oO0o(r73);
        O0O0o0OoOo0oO0oO0o(r03);
        O0O0o0OoOo0oO0oO0o(r1);
        return r32;
    L7:
        th = th;
    L11:
        O0O0o0OoOo0oO0oO0o(r73);
        O0O0o0OoOo0oO0oO0o(r03);
        O0O0o0OoOo0oO0oO0o(r1);
        throw th;
    L9:
        th = th;
        r1 = null;
        goto L11
    }

    public String categoryContent(String r19, String r20, boolean r21, HashMap<String, String> r22) {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1554740060);
        if (r1 == (-1808696024)) goto L8;
        if (r1 == (-1554740060)) goto L7;
        int r12 = O0oOoOoO0O0O0O0o0O + 56;
    L6:
        O0oOoOoO0O0O0O0o0O = r12 & (-2);
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15863;
        int r3 = 4;
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{-116, -62}).equals(r20) == true) goto L13;
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12139;
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r14, new byte[]{25, -44, 12, -86});
    L13:
        JSONObject r15 = new JSONObject();
        int r6 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19047;
        String r5 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{-99, 9, -99, 29, -99, 14, -99, 2, -99, 10});
        int r62 = 0;
        int r8 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12580;
        r15.put(r5, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r8, new byte[0]));
        int r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22800);
        String r7 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{-96, 73, -96, 78, -96, 85});
        int r83 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3648);
        r15.put(r7, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r83, new byte[]{-115, -64}));
        int r84 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20948;
        String r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r84, new byte[]{-6, -48, -6, -60, -6, -63});
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17035);
        r15.put(r72, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r9, new byte[]{49, 2}));
        int r92 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20776;
        r15.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r92, new byte[]{24, 98, 24, 111, 24, 102, 24, 115}), r19);
        int r93 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23094);
        if (r19.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r93, new byte[]{-41, 93})) == false) goto L16;
        int r94 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13591;
        String[] r0 = r19.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r94, new byte[]{24, -18}));
    L17:
        int r85 = 1;
        if (r0 == null) goto L20;
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3396;
        r15.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r10, new byte[]{-100, -74, -100, -93, -100, -91}), r0[1]);
        int r102 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21214);
        r15.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r102, new byte[]{15, -112, 15, -99, 15, -108, 15, -127}), r0[0]);
    L20:
        int r95 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3718;
        String r02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r95, new byte[0]);
        if (O0OoO0OoOoOo0oO0oO != null) goto L97;
        String[] r96 = O0o0oOoOo0oOoO0o0O;
        int r132 = r96.length;
        int r142 = 0;
    L23:
        if (r142 >= r132) goto L92;
        String r152 = r96[r142];
        String r03 = r152.trim();
        int r192 = 86;
        StringBuilder r11 = new StringBuilder();     // Catch: Exception -> L28
        switch(((-1069098071) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1069098071: goto L39;
            case -951376258: goto L38;
            case -863973711: goto L37;
            case -361725086: goto L36;
            case 511898613: goto L32;
            default: goto L27;
        };     // Catch: Exception -> L28
    L27:
        O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 86) & (-2);     // Catch: Exception -> L28
        int r202 = 72;
    L40:
        r11.append(r03);     // Catch: Exception -> L34
        byte[] r04 = {-93, 30, 81, -1, -88, -74, 84, 73, 42, 95, 21, 112, 10, -6, 5, 35, -126, -116, 65, 34, -96, -40, 80, 59, -88, 88, 84, 97, 42, 121, -107, 58, 74, -14, 37, 32, -110, -46, -55, 49, 100, -59, 50, 49, -103, 94, 76, -16, 38, 56, -109, 24, -55, -7, 100, -84, 50, 29};     // Catch: Exception -> L34
        switch(((-1460597737) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1460597737: goto L47;
            case -1373566547: goto L46;
            case 913872145: goto L45;
            case 1258108342: goto L44;
            case 1427650282: goto L43;
            default: goto L42;
        };     // Catch: Exception -> L34
    L42:
        O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 206) & (-2);     // Catch: Exception -> L34
    L48:
        int r122 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19101);     // Catch: Exception -> L34
        int r2 = 461658206 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();
        if (r2 != 461658206) goto L52;
        O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 240) & (-2);     // Catch: Exception -> L56
    L61:
        r11.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r122, r04));     // Catch: Exception -> L56
        String r05 = r11.toString();     // Catch: Exception -> L56
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31116);     // Catch: Exception -> L56
        Map r23 = Collections.singletonMap(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{-120, -108, -120, -123, -120, -106, -120, -123, -120, -119, -120, -127, -120, -112, -120, -127, -120, -106}), O0o0oOoOo0oOoO0o0O(r15));     // Catch: Exception -> L56
        r02 = O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(r05, O0oOoOoO0O0O0O0o0O(), r23).o0OoO0oO0oOoO0O0oO();     // Catch: Exception -> L56
        JSONObject r24 = new JSONObject(r02);     // Catch: Exception -> L56
        int r53 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6319);     // Catch: Exception -> L56
        if (oOo0Oo0oO0Oo0O0Oo0(r24.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r53, new byte[]{56, 30, 28, 92, 14, 106, 7, 110}))).isEmpty() == false) goto L67;
    L65:
        int r25 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 593;
        r02 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r25, new byte[0]);
    L67:
        if (r02.isEmpty() == false) goto L68;
        r142 = r142 + 1;
        int r26 = O0oOoOoO0O0O0O0o0O;
        if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r26, 10, 7, 1, r26) != 0) goto L23;
        switch(((-251102372) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -300430584: goto L90;
            case -251102372: goto L89;
            case 157293882: goto L88;
            case 596655476: goto L87;
            case 1728582072: goto L86;
            default: goto L84;
        };
    L84:
        int r27 = O0oOoOoO0O0O0O0o0O + 20;
    L85:
        O0oOoOoO0O0O0O0o0O = r27 & (-2);
        goto L23
    L86:
        r27 = O0oOoOoO0O0O0O0o0O + 122;
        goto L85
    L87:
        r27 = ((O0oOoOoO0O0O0O0o0O + 4) & (-2)) + 32;
        goto L85
    L88:
        r27 = O0oOoOoO0O0O0O0o0O + 148;
        goto L85
    L89:
        r27 = O0oOoOoO0O0O0O0o0O + 90;
        goto L85
    L90:
        r27 = O0oOoOoO0O0O0O0o0O + 208;
        goto L85
    L68:
        O0OoO0OoOoOo0oO0oO = r152;
        O0oOoOoO0O0O0O0o0O = r202;
        if ((79 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L94;
        int r16 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 697127837;
        if (r16 != 153608157) goto L73;
        int r17 = O0oOoOoO0O0O0O0o0O + 222;
    L76:
        O0oOoOoO0O0O0O0o0O = r17 & (-2);
        goto L94
    L73:
        if (r16 == 214386884) goto L78;
        if (r16 == 697127837) goto L77;
        r17 = O0oOoOoO0O0O0O0o0O + 158;
        goto L76
    L77:
        r17 = O0oOoOoO0O0O0O0o0O + 30;
        goto L76
    L78:
        r17 = ((O0oOoOoO0O0O0O0o0O + 100) & (-2)) + 200;
    L94:
        if (r02.isEmpty() == false) goto L98;
        int r18 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21479);
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r18, new byte[]{85, -18, 42, -73});
    L98:
        JSONObject r110 = new JSONObject(r02);
        int r06 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25299;
        JSONArray r111 = new JSONArray(oOo0Oo0oO0Oo0O0Oo0(r110.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r06, new byte[]{-35, -18, -35, -21, -35, -2, -35, -21}))));
        ArrayList r07 = new ArrayList();
        ArrayList r28 = new ArrayList();
        int r4 = 0;
    L100:
        if (r4 >= r111.length()) goto L169;
        JSONObject r54 = r111.getJSONObject(r4);
        int r112 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2357;
        long r113 = r54.optLong(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r112, new byte[]{122, -42, 122, -38, 122, -49, 122, -40, 122, -45, 122, -28, 122, -49, 122, -46, 122, -42, 122, -34}));
        switch((808780221 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case 206747699: goto L108;
            case 808780221: goto L107;
            case 1043763755: goto L106;
            case 1577272544: goto L105;
            default: goto L103;
        };
    L103:
        int r97 = O0oOoOoO0O0O0O0o0O + 246;
    L104:
        O0oOoOoO0O0O0O0o0O = r97 & (-2);
        if (r113 <= 0) goto L123;
        Calendar r133 = Calendar.getInstance();
        r133.set(11, r62);
        r133.set(12, r62);
        r133.set(13, r62);
        r133.set(14, r62);
        if ((r113 * 1000) < r133.getTimeInMillis()) goto L168;
        int r114 = O0oOoOoO0O0O0O0o0O;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r114, r3, 7, r85, r114) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L123;
        int r115 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1945439545;
        if (r115 == (-1502320313)) goto L122;
        if (r115 == 1945439545) goto L121;
        int r116 = O0oOoOoO0O0O0O0o0O + 246;
    L120:
        O0oOoOoO0O0O0O0o0O = r116 & (-2);
        goto L123
    L121:
        r116 = O0oOoOoO0O0O0O0o0O + 180;
        goto L120
    L122:
        r116 = ((O0oOoOoO0O0O0O0o0O + 196) & (-2)) + 22;
    L168:
        r4 = r4 + 1;
        r3 = 4;
        r62 = 0;
        r85 = 1;
    L123:
        int r123 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25344;
        if (r54.optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r123, new byte[]{122, 55, 122, 5, 122, 41, 122, 46, 122, 59, 122, 46, 122, 47, 122, 41})) == r85) goto L129;
        int r124 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10424);
        String r117 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r124, new byte[]{-54, 25, -10, 82, 46, -95, 41, 54});
        int r134 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5714);
        if (r117.equals(r54.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r134, new byte[]{83, -110, 83, -107, 83, -128, 83, -107, 83, -108, 83, -110, 83, -88, 83, -113, 83, -121, 83, -114}))) == true) goto L129;
        boolean r98 = false;
    L140:
        int r125 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8561;
        JSONObject r118 = r54.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r125, new byte[]{-38, -57, -38, -64, -38, -62, -38, -54}));
        int r135 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31834;
        JSONObject r126 = r54.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r135, new byte[]{-47, 72, -47, 87, -47, 77, -47, 87, -47, 74, -47, 87, -47, 80, -47, 89}));
        if (r118 != null) goto L152;
        int r143 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31352);
        String r136 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r143, new byte[r62]);
        if ((((O0oOoOoO0O0O0O0o0O + r85) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) goto L145;
    L153:
        if (r126 != null) goto L155;
        int r153 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2066);
        String r144 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r153, new byte[r62]);
    L156:
        StringBuilder r137 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r136);
        String r63 = O0OoO0OoOoOo0oO0oO.oO0OoOoO0o0Oo0Oo0o(new byte[]{-51, 126, -51, 40, -51, 45, -51, 126}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30255), r137, r144);
        int r138 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28312);
        String r139 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r138, new byte[]{58, 32});
        if (r98 == false) goto L159;
        int r145 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24969;
        byte[] r154 = new byte[r3];
        r154 = {x080e: FILL_ARRAY_DATA  (LINE:2063), data: [-13, 8, -13, 4} // fill-array;
        r139 = r54.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r145, new byte[]{112, -12, 112, -15, 112, -1}), r54.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12015, r154)));
    L159:
        String r55 = o0OoO0oO0oOoO0O0oO(r54);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r146 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        r146.OoO0oOoO0O0Oo0oO0o(r139);
        r146.oO0o0o0O0O0oOoOo0o(r63);
        String r56 = r55.trim();
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27144;
        String r65 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r64, new byte[]{121, 83, 121, 125, 121, 38});
        int r155 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17415);
        r146.oO0oO0oOo0oO0oO0Oo(r56.replaceAll(r65, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r155, new byte[]{-81, 50})));
        if (r118 == null) goto L163;
        if (r126 == null) goto L163;
        int r66 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5553;
        String r57 = r118.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r66, new byte[]{116, 37, 116, 39, 116, 44, 116, 37}));
        int r86 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23099;
        r146.o0Oo0o0O0o0o0o0O0o(getVSlogo(r57, r126.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r86, new byte[]{47, 48, 47, 50, 47, 57, 47, 48}))));
    L163:
        r146.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
        if (r98 == false) goto L166;
        r07.add(r146);
        goto L168
    L166:
        r28.add(r146);
        goto L168
    L155:
        int r156 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24989;
        r144 = r126.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r156, new byte[]{-56, -12, -28, 44, -14, 75, 121, 118}));
        goto L156
    L145:
        switch((1138520607 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1096592819: goto L151;
            case -782124817: goto L150;
            case 1138520607: goto L149;
            case 1614892952: goto L148;
            default: goto L146;
        };
    L146:
        int r147 = O0oOoOoO0O0O0O0o0O + 234;
    L147:
        O0oOoOoO0O0O0O0o0O = r147 & (-2);
        goto L153
    L148:
        r147 = O0oOoOoO0O0O0O0o0O + 106;
        goto L147
    L149:
        r147 = O0oOoOoO0O0O0O0o0O + 72;
        goto L147
    L150:
        r147 = O0oOoOoO0O0O0O0o0O + 2;
        goto L147
    L151:
        r147 = ((O0oOoOoO0O0O0O0o0O + 88) & (-2)) + 82;
        goto L147
    L152:
        int r1310 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20054;
        r136 = r118.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1310, new byte[]{-31, 119, -31, 121, -31, 118, -31, 127}));
    L129:
        O0oOoOoO0O0O0O0o0O = r192;
        if ((37 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) goto L132;
    L139:
        r98 = true;
        goto L140
    L132:
        switch((1770366588 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1624931663: goto L138;
            case -214091292: goto L137;
            case 304067834: goto L136;
            case 1770366588: goto L135;
            default: goto L133;
        };
    L133:
        int r99 = O0oOoOoO0O0O0O0o0O + 200;
    L134:
        O0oOoOoO0O0O0O0o0O = r99 & (-2);
        goto L139
    L135:
        r99 = O0oOoOoO0O0O0O0o0O + 158;
        goto L134
    L136:
        r99 = ((O0oOoOoO0O0O0O0o0O + 134) & (-2)) + 72;
        goto L134
    L137:
        r99 = O0oOoOoO0O0O0O0o0O + 160;
        goto L134
    L138:
        r99 = ((O0oOoOoO0O0O0O0o0O + 14) & (-2)) + 216;
        goto L134
    L105:
        r97 = O0oOoOoO0O0O0O0o0O + 160;
        goto L104
    L106:
        r97 = ((O0oOoOoO0O0O0O0o0O + 232) & (-2)) + 118;
        goto L104
    L107:
        r97 = O0oOoOoO0O0O0O0o0O + 218;
        goto L104
    L108:
        r97 = O0oOoOoO0O0O0O0o0O + 198;
        goto L104
    L169:
        ArrayList r119 = new ArrayList();
        r119.addAll(r07);
        r119.addAll(r28);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r119);
    L56:
        e = e;
    L64:
        e.printStackTrace();
        goto L65
    L52:
        if (r2 != 675040904) goto L54;
        O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 16) & (-2)) + 18) & (-2);     // Catch: Exception -> L56
        goto L61
    L54:
        if (r2 != 864001958) goto L171;
        O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 174) & (-2)) + 88) & (-2);     // Catch: Exception -> L56
        goto L61
    L171:
        O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 236) & (-2);     // Catch: Exception -> L56
    L34:
        e = e;
        goto L64
    L43:
        O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 214) & (-2)) + 62) & (-2);     // Catch: Exception -> L34
        goto L48
    L44:
        O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 148) & (-2);     // Catch: Exception -> L34
        goto L48
    L45:
        O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 236) & (-2)) + 154) & (-2);     // Catch: Exception -> L34
        goto L48
    L46:
        O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 250) & (-2);     // Catch: Exception -> L34
        goto L48
    L47:
        O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 66) & (-2);     // Catch: Exception -> L34
        goto L48
    L36:
        r202 = 72;
        O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 178) & (-2);     // Catch: Exception -> L34
        goto L40
    L37:
        r202 = 72;
        O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 228) & (-2)) + 84) & (-2);     // Catch: Exception -> L34
        goto L40
    L38:
        r202 = 72;
        O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 94) & (-2);     // Catch: Exception -> L34
        goto L40
    L39:
        r202 = 72;
        O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 90) & (-2);     // Catch: Exception -> L34
        goto L40
    L32:
        r202 = 72;
        O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 80) & (-2)) + 248) & (-2);     // Catch: Exception -> L34
    L28:
        e = e;
        r202 = 72;
        goto L64
    L92:
        r192 = 86;
        goto L94
    L97:
        r192 = 86;
        StringBuilder r08 = new StringBuilder();
        r08.append(O0OoO0OoOoOo0oO0oO);
        String r09 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-121, 47, -121, 103, -121, 122, -121, 47, -121, 108, -121, 105, -121, 118, -121, 101, -121, 47, -121, 115, -121, 112, -121, 111, -121, 114, -121, 116, -121, 115, -121, 63, -121, 112, -121, 97, -121, 114, -121, 97, -121, 109, -121, 101, -121, 116, -121, 101, -121, 114, -121, 61, -121, 107, -121, 101, -121, 121}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4794), r08);
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31268);
        Map r120 = Collections.singletonMap(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[]{-124, 46, 66, 78, 33, 101, 16, -22, 8, 40, 4, 71, -126, 101, -63, 109, -32, -10}), O0o0oOoOo0oOoO0o0O(r15));
        r02 = O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(r09, O0oOoOoO0O0O0O0o0O(), r120).o0OoO0oO0oOoO0O0oO();
        goto L98
    L16:
        r0 = null;
        goto L17
    L7:
        r12 = O0oOoOoO0O0O0O0o0O + 88;
        goto L6
    L8:
        r12 = (O0oOoOoO0O0O0O0o0O & (-2)) + 160;
        goto L6
    }

    public String detailContent(List<String> r12) {
        int r0 = 0;
        String r1 = r12.get(0);
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-85);
        if (r1.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{79, -8})) == false) goto L6;
        AwInit.finishActivity();
        int r122 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19956);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r122, new byte[0]);
    L6:
        String r123 = r12.get(0);
        JSONObject r13 = new JSONObject();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20359;
        r13.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{88, -23, 88, -19, 88, -32}), r123);
        StringBuilder r124 = new StringBuilder();
        r124.append(O0OoO0OoOoOo0oO0oO);
        String r125 = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{122, 55, 122, 126, 122, 96, 122, 52, 122, 112, 122, 116, 122, 104, 122, 122, 122, 63, 122, 117, 122, 119, 122, 103, 122, 117, 122, 124, 122, 122, 122, 40, 122, 120, 122, 104, 122, 120, 122, 106, 122, 97, 122, 104, 122, 122, 122, 106, 122, 114, 122, 60, 122, 105, 122, 102, 122, 125}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25357, r124);
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6764);
        Map r14 = Collections.singletonMap(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{43, -77, 43, -94, 43, -79, 43, -94, 43, -82, 43, -90, 43, -73, 43, -90, 43, -79}), O0o0oOoOo0oOoO0o0O(r13));
        JSONObject r15 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(r125, O0oOoOoO0O0O0O0o0O(), r14).o0OoO0oO0oOoO0O0oO());
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19810);
        JSONObject r33 = new JSONObject(oOo0Oo0oO0Oo0O0Oo0(r15.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{104, 3, 104, 6, 104, 19, 104, 6}))));
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19584);
        JSONArray r16 = r33.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{67, 42, -95, -54, 80, -89, -88, 13, 84, 107, 42, 118, -107, 100, -54, -24, -27, 38}));
        ArrayList r53 = new ArrayList();
    L8:
        if (r0 >= r16.length()) goto L13;
        JSONObject r6 = r16.getJSONObject(r0);
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30927;
        String r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r7, new byte[]{-27, -125, -27, -115, -27, -126, -27, -117});
        StringBuilder r8 = new StringBuilder();
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29833);
        r8.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r10, new byte[]{-52, -88, 49, 60}));
        r0 = r0 + 1;
        r8.append(r0);
        String r73 = r6.optString(r72, r8.toString());
        int r82 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2696);
        String r83 = r6.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{-29, 99, -29, 61, -29, 123, -29, 54}));
        if (r83.isEmpty() == false) goto L12;
        int r84 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5089);
        r83 = r6.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r84, new byte[]{-13, -93, -7, -103, -4, -103}));
    L12:
        StringBuilder r62 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r73);
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26154;
        r62.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r9, new byte[]{-4, 98}));
        r62.append(r83);
        r53.add(r62.toString());
        goto L8
    L13:
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r02 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        r02.oO0oO0oOo0oO0oO0Oo(o0OoO0oO0oOoO0O0oO(r33));
        int r17 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2356);
        r02.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r17, new byte[]{-64, -11, -64, 12, -28, 8, -35, 16, 27, 48, 10, 102, -36, -39, -52, -118, -58, -80, 109, -6, 109, -7, 109, -8, 109, -1, 109, -2, 109, -3, 109, -4, 109, -29, 109, -30, 109, -31, 109, -32, 109, -25, 109, -26, 109, -27, 109, -28}));
        int r18 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4551);
        r02.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r18, new byte[]{14, -91, 33, 41, 53, 42, -6, -53}));
        int r19 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24730;
        String r126 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r19, new byte[]{87, -85});
        StringBuilder r110 = new StringBuilder();
        Iterator r2 = r53.iterator();
        if (r2.hasNext() == false) goto L18;
    L15:
        r110.append((CharSequence) r2.next());
        if (r2.hasNext() == false) goto L18;
        r110.append(r126);
    L18:
        r02.O0oOoO0O0Oo0OoOo0o(r110.toString());
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r02);
    }

    public String homeContent(boolean r12) {
        ArrayList r122 = new ArrayList();
        byte[] r2 = {81, 90};
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1158519316);
        if (r3 != (-1158519316)) goto L5;
        int r32 = O0oOoOoO0O0O0O0o0O + 250;
    L7:
        O0oOoOoO0O0O0O0o0O = r32 & (-2);
        int r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18041);
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 960283416;
        if (r4 == (-991231687)) goto L19;
        if (r4 != 960283416) goto L14;
        int r42 = O0oOoOoO0O0O0O0o0O + 156;
    L16:
        O0oOoOoO0O0O0O0o0O = r42 & (-2);
        String r22 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, r2);
        byte[] r43 = {83, -43, 92, 56};
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1611626766);
        if (r5 != (-1611626766)) goto L23;
        int r52 = O0oOoOoO0O0O0O0o0O + 88;
    L25:
        O0oOoOoO0O0O0O0o0O = r52 & (-2);
        int r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6548;
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-809710051);
        if (r6 != (-809710051)) goto L31;
        int r62 = O0oOoOoO0O0O0O0o0O + 106;
    L33:
        O0oOoOoO0O0O0O0o0O = r62 & (-2);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO r0 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r22, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r53, r43), null);
        switch(((-556105973) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -792484582: goto L43;
            case -556105973: goto L42;
            case -407327667: goto L41;
            case 615581545: goto L40;
            default: goto L38;
        };
    L38:
        int r23 = O0oOoOoO0O0O0O0o0O + 212;
    L39:
        O0oOoOoO0O0O0O0o0O = r23 & (-2);
        r122.add(r0);
        byte[] r24 = {108, -97, 108, -19, 108, -102, 108, -108};
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1434829885;
        if (r63 != (-499533044)) goto L47;
        int r64 = O0oOoOoO0O0O0O0o0O + 68;
    L50:
        O0oOoOoO0O0O0O0o0O = r64 & (-2);
        String r25 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20882, r24);
        byte[] r65 = {61, 34, 61, 47, 61, 47};
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14740497;
        if (r7 == (-1188738932)) goto L60;
        if (r7 == 14740497) goto L59;
        int r72 = O0oOoOoO0O0O0O0o0O + 10;
    L58:
        O0oOoOoO0O0O0O0o0O = r72 & (-2);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO r02 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r25, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16447, r65), null);
        switch(((-1941846961) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1941846961: goto L69;
            case -864397508: goto L68;
            case 1010320087: goto L67;
            case 1252163252: goto L66;
            case 2132574033: goto L65;
            default: goto L63;
        };
    L63:
        int r26 = O0oOoOoO0O0O0O0o0O + 104;
    L64:
        O0oOoOoO0O0O0O0o0O = r26 & (-2);
        r122.add(r02);
        int r27 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6159);
        String r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r27, new byte[]{-29, -109});
        int r28 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11737;
        r122.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r1, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r28, new byte[]{17, -30, -24, 83}), null));
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28846;
        String r14 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{53, -30, 53, -109, 53, -30, 53, -26, 53, -31});
        int r29 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22540;
        r122.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r14, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r29, new byte[]{13, 121, 54, 34, 36, 2}), null));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r122);
    L65:
        r26 = ((O0oOoOoO0O0O0O0o0O + 12) & (-2)) + 62;
        goto L64
    L66:
        r26 = ((O0oOoOoO0O0O0O0o0O + 12) & (-2)) + 140;
        goto L64
    L67:
        r26 = ((O0oOoOoO0O0O0O0o0O + 52) & (-2)) + 16;
        goto L64
    L68:
        r26 = O0oOoOoO0O0O0O0o0O + 152;
        goto L64
    L69:
        r26 = O0oOoOoO0O0O0O0o0O + 134;
        goto L64
    L59:
        r72 = O0oOoOoO0O0O0O0o0O + 214;
        goto L58
    L60:
        r72 = ((O0oOoOoO0O0O0O0o0O + 74) & (-2)) + 230;
        goto L58
    L47:
        if (r63 == 943272037) goto L52;
        if (r63 == 1434829885) goto L51;
        r64 = O0oOoOoO0O0O0O0o0O + 14;
        goto L50
    L51:
        r64 = O0oOoOoO0O0O0O0o0O + 132;
        goto L50
    L52:
        r64 = ((O0oOoOoO0O0O0O0o0O + 224) & (-2)) + 122;
        goto L50
    L40:
        r23 = O0oOoOoO0O0O0O0o0O + 238;
        goto L39
    L41:
        r23 = ((O0oOoOoO0O0O0O0o0O + 6) & (-2)) + 56;
        goto L39
    L42:
        r23 = O0oOoOoO0O0O0O0o0O + 2;
        goto L39
    L43:
        r23 = O0oOoOoO0O0O0O0o0O + 202;
        goto L39
    L31:
        if (r6 == 1791568280) goto L34;
        r62 = O0oOoOoO0O0O0O0o0O + 102;
        goto L33
    L34:
        r62 = ((O0oOoOoO0O0O0O0o0O + 90) & (-2)) + 124;
        goto L33
    L23:
        if (r5 == 427078894) goto L26;
        r52 = O0oOoOoO0O0O0O0o0O + 186;
        goto L25
    L26:
        r52 = ((O0oOoOoO0O0O0O0o0O + 244) & (-2)) + 60;
        goto L25
    L14:
        if (r4 == 990906658) goto L17;
        r42 = O0oOoOoO0O0O0O0o0O + 126;
        goto L16
    L17:
        r42 = O0oOoOoO0O0O0O0o0O + 124;
        goto L16
    L19:
        r42 = O0oOoOoO0O0O0O0o0O + 136;
        goto L16
    L5:
        if (r3 == (-288826046)) goto L8;
        r32 = O0oOoOoO0O0O0O0o0O + 14;
        goto L7
    L8:
        r32 = O0oOoOoO0O0O0O0o0O + 160;
        goto L7
    }

    public void init(Context r4, String r5) {
        super.init(r4, r5);
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-845098376);
        if (r42 != (-845098376)) goto L5;
        int r43 = O0oOoOoO0O0O0O0o0O + 44;
    L9:
        O0oOoOoO0O0O0O0o0O = r43 & (-2);
        String r44 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r5);
        byte[] r52 = {51, 87};
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1783393152);
        if (r0 != (-1783393152)) goto L16;
        int r02 = O0oOoOoO0O0O0O0o0O + 56;
    L20:
        O0oOoOoO0O0O0O0o0O = r02 & (-2);
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18446);
        switch(((-1477036516) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1477036516: goto L31;
            case 364354997: goto L30;
            case 613450918: goto L29;
            case 1582397916: goto L28;
            default: goto L26;
        };
    L26:
        int r1 = O0oOoOoO0O0O0O0o0O + 240;
    L27:
        O0oOoOoO0O0O0O0o0O = r1 & (-2);
        O0o0oOoOo0oOoO0o0O = r44.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r03, r52));
        return;
    L28:
        r1 = O0oOoOoO0O0O0O0o0O + 136;
        goto L27
    L29:
        r1 = ((O0oOoOoO0O0O0O0o0O + 200) & (-2)) + 208;
        goto L27
    L30:
        r1 = ((O0oOoOoO0O0O0O0o0O + 26) & (-2)) + 28;
        goto L27
    L31:
        r1 = O0oOoOoO0O0O0O0o0O + 184;
        goto L27
    L16:
        if (r0 != (-1532460557)) goto L18;
        r02 = O0oOoOoO0O0O0O0o0O + 24;
        goto L20
    L18:
        if (r0 == (-329065360)) goto L21;
        r02 = O0oOoOoO0O0O0O0o0O + 196;
        goto L20
    L21:
        r02 = O0oOoOoO0O0O0O0o0O + 34;
        goto L20
    L5:
        if (r42 != (-259456851)) goto L7;
        r43 = ((O0oOoOoO0O0O0O0o0O + 110) & (-2)) + 216;
        goto L9
    L7:
        if (r42 == 1813149941) goto L10;
        r43 = O0oOoOoO0O0O0O0o0O + 128;
        goto L9
    L10:
        r43 = ((O0oOoOoO0O0O0O0o0O + 80) & (-2)) + 54;
        goto L9
    }

    public String playerContent(String r3, String r4, List<String> r5) {
        HashMap r32 = new HashMap();
        int r52 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8149);
        String r53 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{80, 34, 80, 4, 80, 18, 80, 5, 80, 90, 80, 54, 80, 16, 80, 18, 80, 25, 80, 3});
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2532);
        r32.put(r53, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{50, 111, 50, 67, 50, 87, 50, 70, 50, 8, 50, 19, 50, 18, 50, 10, 50, 19, 50, 25, 50, 7, 50, 25, 50, 31, 50, 30}));
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29394;
        r32.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{-43, -74, -43, -128, -43, -128, -43, -126, -43, -110, -43, -124, -43, -112}), Guazi.o0O0oO0O0oO0O0o0Oo);
        O0oOoOoO0O0O0O0o0O r54 = new O0oOoOoO0O0O0O0o0O();
        r54.o0o0o0O0O0OoO0oOo0(r4);
        r54.oO0o0O0O0o0o0oOo0o(r32);
        return r54.toString();
    }
}
