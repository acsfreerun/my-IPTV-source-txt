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
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class GuaziLive extends Spider {
    public static String O0OoO0OoOoOo0oO0oO = null;
    public static String[] O0o0oOoOo0oOoO0o0O = null;
    public static int O0oOoOoO0O0O0O0o0O = 180962174;

    public GuaziLive() {
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19513, new byte[]{-6, 46, -3, 115, -2, -41, 127, 11, 63, -29, 31, -126, -113, -96, -57, -95, 99, -70, 49, -59, 24, -58, -116, 73, 70, 7, 35, 62, -111, -15, -56, -23});
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10915, new byte[]{117, 90, 117, 88, 117, 90, 117, 90, 117, 90, 117, 91, 117, 90, 117, 83, 117, 90, 117, 90, 117, 90, 117, 89, 117, 90, 117, 88, 117, 90, 117, 93});
    }

    public static void O0O0o0OoOo0oO0oO0o(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public static void O0OoO0OoOoOo0oO0oO(Canvas canvas, Bitmap bitmap, Path path, RectF rectF, Paint paint) {
        Rect rect;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        float width = (bitmap.getWidth() * 1.0f) / bitmap.getHeight();
        float fWidth = rectF.width() / rectF.height();
        if (width > fWidth) {
            int iRound = Math.round(bitmap.getHeight() * fWidth);
            int width2 = (bitmap.getWidth() - iRound) / 2;
            rect = new Rect(width2, 0, iRound + width2, bitmap.getHeight());
        } else {
            int iRound2 = Math.round(bitmap.getWidth() / fWidth);
            int height = (bitmap.getHeight() - iRound2) / 2;
            rect = new Rect(0, height, bitmap.getWidth(), iRound2 + height);
        }
        canvas.save();
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, rect, rectF, paint);
        canvas.restore();
    }

    public static String O0o0oOoOo0oOoO0o0O(JSONObject jSONObject) {
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(jSONObject.toString(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1622), new byte[]{-52, 82, 102, 77, 51, 72, -103, -60, -52, -124, -26, 49, -13, 121, -7, -51, -4, -116, 126, 94, 63, 11, 31, -81, 15, -12, 7, -57, 3, -115, 1, -41}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18945), new byte[]{-73, 119, -73, 116, -73, 117, -73, 116, -73, 115, -73, 115, -73, 113, -73, 121, -73, 127, -73, 126, -73, 125, -73, 127, -73, 123, -73, 120, -73, 121, -73, 127}));
    }

    public static HashMap O0oOoOoO0O0O0O0o0O() {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4117, new byte[]{35, -4, 35, -38, 35, -52, 35, -37, 35, -124, 35, -24, 35, -50, 35, -52, 35, -57, 35, -35}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18032), new byte[]{-42, 43, -21, 73, -11, -7, -6, -68, -3, 16, 126, -62, -65, 118, 95, -97, -81, -8, -41, -38, -21, -57, -11, -44, 122, -51}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7821), new byte[]{-5, 33, -5, 12, -5, 14, -5, 21, -5, 3, -5, 9, -5, 16, -5, 72, -5, 62, -5, 18, -5, 24, -5, 12}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21869), new byte[]{92, -73, -82, 27, -41, 69, -21, -10, -11, -92, -6, -123, 125, 18, 62, -51, -97, 53, 79, -63, -89, -71, 83, -60, -87, -115, -44, -41, 106, 10, 53, 73, -102, -24, -51, 98, -26, -63, -13, 60, -7, -37, -4, -71, -2, 71, 127, 64, -65, -24, -33, -95, -17, -125, 119, -99, 59, -102, -99, -109, -50, -102, -25, 26, 115, -37}));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21991, new byte[]{-126, -92, -126, -65, -126, -69, -126, -75, -126, -66}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-471), new byte[0]));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3658), new byte[]{-44, 124, -22, 99, -11, 110, 122, -26, -67, 47, -34, -44, -17, 125, 119, -34, 59, -79, -99, -104, 78, -122, -89, 19, 83, -46, 41, -80}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1537, new byte[]{7, -19, 7, -15, 7, -20, 7, -13, 7, -18, 7, -11, 7, -17}));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9434), new byte[]{-47, 8, 104, -51, -76, 58, -38, 93, 109, 58, 54, -5, 27, 41, 13, -61, -122, -91, -61, 14, 97, -37, 48, -88, -104, 0}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8933), new byte[]{-17, 11, -9, -57, -5, -75, 125, -128}));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27058, new byte[]{-29, -26, 113, -82, 56, -120, 28, 21, -114, 86, 71, 104, 35, -93, 17, -92, 8, -117, 4, 16, 2, 86, 1, 114, 0, -21, 0, 43}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25904), new byte[0]));
        return map;
    }

    public static String getVSlogo(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 18212, new byte[]{12, 17, 12, 23, 12, 22, 12, 31}), str);
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12221, new byte[]{79, -91, -89, -107, -45, -112, 105, -127}), str2);
        StringBuilder sb = new StringBuilder();
        sb.append(Proxy.getProxyUrlDo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31660), new byte[]{-48, -39, -48, -3, -48, -31, -48, -29, -48, -20, -48, -27})));
        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17088, new byte[]{-124, 49, 66, 111, 33, 100, 16, -10, 8, 32, -124, 29}));
        byte[] bytes = jSONObject.toString().getBytes();
        String[] strArr = oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
        sb.append(Base64.encodeToString(bytes, 10));
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0355  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String o0OoO0oO0oOoO0O0oO(org.json.JSONObject r15) {
        /*
            Method dump skipped, instructions count: 1395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.GuaziLive.o0OoO0oO0oOoO0O0oO(org.json.JSONObject):java.lang.String");
    }

    public static Bitmap o0o0o0oOoO0oOo0OoO(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(500, 500, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(7);
        int iRgb = Color.rgb(18, 18, 22);
        int iRgb2 = Color.rgb(38, 42, 52);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 500.0f, 500.0f, iRgb, iRgb2, tileMode));
        canvas.drawRect(0.0f, 0.0f, 500.0f, 500.0f, paint);
        paint.setShader(null);
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(320.0f, 0.0f);
        path.lineTo(180.0f, 500.0f);
        path.lineTo(0.0f, 500.0f);
        path.close();
        Path path2 = new Path();
        path2.moveTo(320.0f, 0.0f);
        path2.lineTo(500.0f, 0.0f);
        path2.lineTo(500.0f, 500.0f);
        path2.lineTo(180.0f, 500.0f);
        path2.close();
        O0OoO0OoOoOo0oO0oO(canvas, bitmap, path, new RectF(-30.0f, 0.0f, 345.0f, 500.0f), paint);
        O0OoO0OoOoOo0oO0oO(canvas, bitmap2, path2, new RectF(155.0f, 0.0f, 530.0f, 500.0f), paint);
        paint.setColor(Color.argb(42, 0, 0, 0));
        canvas.drawPath(path, paint);
        canvas.drawPath(path2, paint);
        paint.reset();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setShader(new RadialGradient(214.0f, 250.0f, 135.0f, Color.argb(120, 255, 22, 60), 0, tileMode));
        canvas.drawCircle(214.0f, 250.0f, 135.0f, paint);
        paint.setShader(new RadialGradient(292.0f, 250.0f, 145.0f, Color.argb(125, 0, 145, 255), 0, tileMode));
        canvas.drawCircle(292.0f, 250.0f, 145.0f, paint);
        paint.setShader(null);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(Color.argb(95, 255, 22, 70));
        paint.setStrokeWidth(34.0f);
        canvas.drawLine(312.0f, -25.0f, 172.0f, 525.0f, paint);
        paint.setColor(Color.argb(105, 0, 160, 255));
        paint.setStrokeWidth(34.0f);
        canvas.drawLine(328.0f, -25.0f, 188.0f, 525.0f, paint);
        paint.setColor(Color.argb(180, 255, 255, 255));
        paint.setStrokeWidth(13.0f);
        canvas.drawLine(320.0f, -20.0f, 180.0f, 520.0f, paint);
        paint.setColor(-1);
        paint.setStrokeWidth(4.0f);
        canvas.drawLine(320.0f, -16.0f, 180.0f, 516.0f, paint);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setTypeface(Typeface.create(Typeface.DEFAULT, 3));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(86.0f);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f = 250.0f - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f);
        Paint.Style style2 = Paint.Style.STROKE;
        paint.setStyle(style2);
        paint.setStrokeWidth(12.0f);
        paint.setColor(Color.argb(180, 0, 0, 0));
        canvas.drawText(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25699, new byte[]{-69, 97, -69, 100}), 253.0f, 5.0f + f, paint);
        paint.setStrokeWidth(7.0f);
        paint.setColor(Color.argb(235, 255, 255, 255));
        canvas.drawText(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9231), new byte[]{-59, -61, -59, -57}), 250.0f, f, paint);
        paint.setStyle(style);
        paint.setShader(new LinearGradient(172.0f, 205.0f, 328.0f, 295.0f, Color.rgb(35, 245, 255), Color.rgb(255, 35, 180), tileMode));
        canvas.drawText(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7993), new byte[]{45, -32, 22, -120}), 250.0f, f, paint);
        paint.setShader(null);
        paint.setStyle(style2);
        paint.setStrokeWidth(2.0f);
        paint.setColor(Color.argb(180, 255, 255, 255));
        canvas.drawText(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26812, new byte[]{9, -89, 9, -94}), 250.0f, f, paint);
        paint.setStyle(style);
        return bitmapCreateBitmap;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String str) {
        if (str.isEmpty()) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17778), new byte[0]);
        }
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(str, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10567, new byte[]{-92, -115, -92, -122, -92, -118, -92, -126, -92, -121, -92, -110, -92, -119, -92, -108, -92, -114, -92, -9, -92, -12, -92, -5, -92, -14, -92, -22, -92, -74, -92, -25}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4717), new byte[]{127, 33, -65, -70, -33, -12, -17, -46, -9, -63, 123, -55, 61, -52, -98, -57, -49, 79, 103, -113, 51, -17, -103, -36, 76, -57, -90, 73, -45, 13, 105, -87}));
    }

    public static Object[] proxy(Map<String, String> map) throws Throwable {
        Bitmap bitmapO0o0o0oOoO0oOo0OoO;
        JSONObject jSONObject = new JSONObject(oO0O0O0O0oOoO0O0Oo.O0oOoOoO0O0O0O0o0O(map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-651), new byte[]{-15, 119, -15, 114, -15, 103, -15, 114}))));
        byte[] bArrBytes = O0O0o0OoOo0oO0oO0o.o0O0Oo0oO0o0o0oOoO(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9881, new byte[]{111, 55, -73, -64, 91, -70, 45, -114}))).body().bytes();
        byte[] bArrBytes2 = O0O0o0OoOo0oO0oO0o.o0O0Oo0oO0o0o0oOoO(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18731), new byte[]{-108, -120, -54, 3, 101, 91, 50, -28}))).body().bytes();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrBytes, 0, bArrBytes.length);
        Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bArrBytes2, 0, bArrBytes2.length);
        try {
            bitmapO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO(bitmapDecodeByteArray, bitmapDecodeByteArray2);
        } catch (Throwable th) {
            th = th;
            bitmapO0o0o0oOoO0oOo0OoO = null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapO0o0o0oOoO0oOo0OoO.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            Object[] objArr = {200, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17631), new byte[]{5, -19, 5, -24, 5, -25, 5, -32, 5, -27, 5, -82, 5, -14, 5, -19, 5, -21}), new ByteArrayInputStream(byteArrayOutputStream.toByteArray())};
            O0O0o0OoOo0oO0oO0o(bitmapDecodeByteArray);
            O0O0o0OoOo0oO0oO0o(bitmapDecodeByteArray2);
            O0O0o0OoOo0oO0oO0o(bitmapO0o0o0oOoO0oOo0OoO);
            return objArr;
        } catch (Throwable th2) {
            th = th2;
            O0O0o0OoOo0oO0oO0o(bitmapDecodeByteArray);
            O0O0o0OoOo0oO0oO0o(bitmapDecodeByteArray2);
            O0O0o0OoOo0oO0oO0o(bitmapO0o0o0oOoO0oOo0OoO);
            throw th;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x014e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b9 A[Catch: Exception -> 0x0172, TryCatch #2 {Exception -> 0x0172, blocks: (B:40:0x01a3, B:41:0x01b6, B:42:0x01b9, B:48:0x01f6, B:43:0x01c2, B:44:0x01cf, B:45:0x01d8, B:46:0x01e5, B:47:0x01ee, B:33:0x016f, B:36:0x0174, B:37:0x017f, B:38:0x018e, B:39:0x0199), top: B:175:0x016f }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01c2 A[Catch: Exception -> 0x0172, TryCatch #2 {Exception -> 0x0172, blocks: (B:40:0x01a3, B:41:0x01b6, B:42:0x01b9, B:48:0x01f6, B:43:0x01c2, B:44:0x01cf, B:45:0x01d8, B:46:0x01e5, B:47:0x01ee, B:33:0x016f, B:36:0x0174, B:37:0x017f, B:38:0x018e, B:39:0x0199), top: B:175:0x016f }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01cf A[Catch: Exception -> 0x0172, TryCatch #2 {Exception -> 0x0172, blocks: (B:40:0x01a3, B:41:0x01b6, B:42:0x01b9, B:48:0x01f6, B:43:0x01c2, B:44:0x01cf, B:45:0x01d8, B:46:0x01e5, B:47:0x01ee, B:33:0x016f, B:36:0x0174, B:37:0x017f, B:38:0x018e, B:39:0x0199), top: B:175:0x016f }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01d8 A[Catch: Exception -> 0x0172, TryCatch #2 {Exception -> 0x0172, blocks: (B:40:0x01a3, B:41:0x01b6, B:42:0x01b9, B:48:0x01f6, B:43:0x01c2, B:44:0x01cf, B:45:0x01d8, B:46:0x01e5, B:47:0x01ee, B:33:0x016f, B:36:0x0174, B:37:0x017f, B:38:0x018e, B:39:0x0199), top: B:175:0x016f }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e5 A[Catch: Exception -> 0x0172, TryCatch #2 {Exception -> 0x0172, blocks: (B:40:0x01a3, B:41:0x01b6, B:42:0x01b9, B:48:0x01f6, B:43:0x01c2, B:44:0x01cf, B:45:0x01d8, B:46:0x01e5, B:47:0x01ee, B:33:0x016f, B:36:0x0174, B:37:0x017f, B:38:0x018e, B:39:0x0199), top: B:175:0x016f }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ee A[Catch: Exception -> 0x0172, TryCatch #2 {Exception -> 0x0172, blocks: (B:40:0x01a3, B:41:0x01b6, B:42:0x01b9, B:48:0x01f6, B:43:0x01c2, B:44:0x01cf, B:45:0x01d8, B:46:0x01e5, B:47:0x01ee, B:33:0x016f, B:36:0x0174, B:37:0x017f, B:38:0x018e, B:39:0x0199), top: B:175:0x016f }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0238 A[Catch: Exception -> 0x021c, TryCatch #0 {Exception -> 0x021c, blocks: (B:55:0x0213, B:61:0x0240, B:58:0x021e, B:59:0x022b, B:60:0x0238), top: B:171:0x0213 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0296 A[PHI: r20
  0x0296: PHI (r20v7 int) = (r20v5 int), (r20v14 int) binds: [B:64:0x0293, B:62:0x0290] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String categoryContent(java.lang.String r19, java.lang.String r20, boolean r21, java.util.HashMap<java.lang.String, java.lang.String> r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.GuaziLive.categoryContent(java.lang.String, java.lang.String, boolean, java.util.HashMap):java.lang.String");
    }

    public String detailContent(List<String> list) throws JSONException {
        int i = 0;
        if (list.get(0).equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-85), new byte[]{79, -8}))) {
            AwInit.finishActivity();
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19956), new byte[0]);
        }
        String str = list.get(0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20359, new byte[]{88, -23, 88, -19, 88, -32}), str);
        StringBuilder sb = new StringBuilder();
        sb.append(O0OoO0OoOoOo0oO0oO);
        JSONObject jSONObject2 = new JSONObject(oOo0Oo0oO0Oo0O0Oo0(new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{122, 55, 122, 126, 122, 96, 122, 52, 122, 112, 122, 116, 122, 104, 122, 122, 122, 63, 122, 117, 122, 119, 122, 103, 122, 117, 122, 124, 122, 122, 122, 40, 122, 120, 122, 104, 122, 120, 122, 106, 122, 97, 122, 104, 122, 122, 122, 106, 122, 114, 122, 60, 122, 105, 122, 102, 122, 125}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25357, sb), O0oOoOoO0O0O0O0o0O(), Collections.singletonMap(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6764), new byte[]{43, -77, 43, -94, 43, -79, 43, -94, 43, -82, 43, -90, 43, -73, 43, -90, 43, -79}), O0o0oOoOo0oOoO0o0O(jSONObject))).o0OoO0oO0oOoO0O0oO()).optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19810), new byte[]{104, 3, 104, 6, 104, 19, 104, 6}))));
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19584), new byte[]{67, 42, -95, -54, 80, -89, -88, 13, 84, 107, 42, 118, -107, 100, -54, -24, -27, 38}));
        ArrayList arrayList = new ArrayList();
        while (i < jSONArrayOptJSONArray.length()) {
            JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
            String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30927, new byte[]{-27, -125, -27, -115, -27, -126, -27, -117});
            StringBuilder sb2 = new StringBuilder();
            sb2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29833), new byte[]{-52, -88, 49, 60}));
            i++;
            sb2.append(i);
            String strOptString = jSONObject3.optString(strO0o0oO0o0O0O0OoOo0, sb2.toString());
            String strOptString2 = jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2696), new byte[]{-29, 99, -29, 61, -29, 123, -29, 54}));
            if (strOptString2.isEmpty()) {
                strOptString2 = jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5089), new byte[]{-13, -93, -7, -103, -4, -103}));
            }
            StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOptString);
            sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26154, new byte[]{-4, 98}));
            sbOO0oO0oOo0oO0oO0Oo.append(strOptString2);
            arrayList.add(sbOO0oO0oOo0oO0oO0Oo.toString());
        }
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(o0OoO0oO0oOoO0O0oO(jSONObject2));
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2356), new byte[]{-64, -11, -64, 12, -28, 8, -35, 16, 27, 48, 10, 102, -36, -39, -52, -118, -58, -80, 109, -6, 109, -7, 109, -8, 109, -1, 109, -2, 109, -3, 109, -4, 109, -29, 109, -30, 109, -31, 109, -32, 109, -25, 109, -26, 109, -27, 109, -28}));
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4551), new byte[]{14, -91, 33, 41, 53, 42, -6, -53}));
        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24730, new byte[]{87, -85});
        StringBuilder sb3 = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb3.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb3.append((CharSequence) strO0o0oO0o0O0O0OoOo02);
            }
        }
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(sb3.toString());
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        byte[] bArr = {81, 90};
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1158519316);
        O0oOoOoO0O0O0O0o0O = (iO0O0oO0O0oO0O0o0Oo != -1158519316 ? iO0O0oO0O0oO0O0o0Oo != -288826046 ? O0oOoOoO0O0O0O0o0O + 14 : O0oOoOoO0O0O0O0o0O + 160 : O0oOoOoO0O0O0O0o0O + 250) & (-2);
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18041);
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 960283416;
        O0oOoOoO0O0O0O0o0O = (iO0o0o0oOoO0oOo0OoO != -991231687 ? iO0o0o0oOoO0oOo0OoO != 960283416 ? iO0o0o0oOoO0oOo0OoO != 990906658 ? O0oOoOoO0O0O0O0o0O + 126 : O0oOoOoO0O0O0O0o0O + 124 : O0oOoOoO0O0O0O0o0O + 156 : O0oOoOoO0O0O0O0o0O + 136) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iOOoO0O0O0o0oOoOoO0, bArr);
        byte[] bArr2 = {83, -43, 92, 56};
        int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1611626766);
        O0oOoOoO0O0O0O0o0O = (iO0o0o0oOoO0oOo0OoO2 != -1611626766 ? iO0o0o0oOoO0oOo0OoO2 != 427078894 ? O0oOoOoO0O0O0O0o0O + 186 : ((O0oOoOoO0O0O0O0o0O + 244) & (-2)) + 60 : O0oOoOoO0O0O0O0o0O + 88) & (-2);
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6548;
        int iO0o0o0oOoO0oOo0OoO3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-809710051);
        O0oOoOoO0O0O0O0o0O = (iO0o0o0oOoO0oOo0OoO3 != -809710051 ? iO0o0o0oOoO0oOo0OoO3 != 1791568280 ? O0oOoOoO0O0O0O0o0O + 102 : ((O0oOoOoO0O0O0O0o0O + 90) & (-2)) + 124 : O0oOoOoO0O0O0O0o0O + 106) & (-2);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOO0o0o0O0O0oOoOo0o, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0Oo0o0O0o0o0o0O0o, bArr2), null);
        switch ((-556105973) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -792484582:
                i = O0oOoOoO0O0O0O0o0O + 202;
                break;
            case -556105973:
                i = O0oOoOoO0O0O0O0o0O + 2;
                break;
            case -407327667:
                i = ((O0oOoOoO0O0O0O0o0O + 6) & (-2)) + 56;
                break;
            case 615581545:
                i = O0oOoOoO0O0O0O0o0O + 238;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 212;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        arrayList.add(o0ooo0oo0oooo0o0oo);
        byte[] bArr3 = {108, -97, 108, -19, 108, -102, 108, -108};
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1434829885;
        O0oOoOoO0O0O0O0o0O = (iO0o0oOoOo0oOoO0o0O != -499533044 ? iO0o0oOoOo0oOoO0o0O != 943272037 ? iO0o0oOoOo0oOoO0o0O != 1434829885 ? O0oOoOoO0O0O0O0o0O + 14 : O0oOoOoO0O0O0O0o0O + 132 : ((O0oOoOoO0O0O0O0o0O + 224) & (-2)) + 122 : O0oOoOoO0O0O0O0o0O + 68) & (-2);
        String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20882, bArr3);
        byte[] bArr4 = {61, 34, 61, 47, 61, 47};
        int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14740497;
        O0oOoOoO0O0O0O0o0O = (iO0o0oOoOo0oOoO0o0O2 != -1188738932 ? iO0o0oOoOo0oOoO0o0O2 != 14740497 ? O0oOoOoO0O0O0O0o0O + 10 : O0oOoOoO0O0O0O0o0O + 214 : ((O0oOoOoO0O0O0O0o0O + 74) & (-2)) + 230) & (-2);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo2 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOO0o0o0O0O0oOoOo0o2, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16447, bArr4), null);
        switch ((-1941846961) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1941846961:
                i2 = O0oOoOoO0O0O0O0o0O + 134;
                break;
            case -864397508:
                i2 = O0oOoOoO0O0O0O0o0O + 152;
                break;
            case 1010320087:
                i2 = ((O0oOoOoO0O0O0O0o0O + 52) & (-2)) + 16;
                break;
            case 1252163252:
                i2 = ((O0oOoOoO0O0O0O0o0O + 12) & (-2)) + 140;
                break;
            case 2132574033:
                i2 = ((O0oOoOoO0O0O0O0o0O + 12) & (-2)) + 62;
                break;
            default:
                i2 = O0oOoOoO0O0O0O0o0O + 104;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i2 & (-2);
        arrayList.add(o0ooo0oo0oooo0o0oo2);
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6159), new byte[]{-29, -109}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11737, new byte[]{17, -30, -24, 83}), null));
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28846, new byte[]{53, -30, 53, -109, 53, -30, 53, -26, 53, -31}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22540, new byte[]{13, 121, 54, 34, 36, 2}), null));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public void init(Context context, String str) {
        int i;
        super.init(context, str);
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-845098376);
        O0oOoOoO0O0O0O0o0O = (iO0o0o0oOoO0oOo0OoO != -845098376 ? iO0o0o0oOoO0oOo0OoO != -259456851 ? iO0o0o0oOoO0oOo0OoO != 1813149941 ? O0oOoOoO0O0O0O0o0O + 128 : ((O0oOoOoO0O0O0O0o0O + 80) & (-2)) + 54 : ((O0oOoOoO0O0O0O0o0O + 110) & (-2)) + 216 : O0oOoOoO0O0O0O0o0O + 44) & (-2);
        String strO0OoO0o0Oo0o0o0OoO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str);
        byte[] bArr = {51, 87};
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1783393152);
        O0oOoOoO0O0O0O0o0O = (iOOoO0O0O0o0oOoOoO0 != -1783393152 ? iOOoO0O0O0o0oOoOoO0 != -1532460557 ? iOOoO0O0O0o0oOoOoO0 != -329065360 ? O0oOoOoO0O0O0O0o0O + 196 : O0oOoOoO0O0O0O0o0O + 34 : O0oOoOoO0O0O0O0o0O + 24 : O0oOoOoO0O0O0O0o0O + 56) & (-2);
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18446);
        switch ((-1477036516) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1477036516:
                i = O0oOoOoO0O0O0O0o0O + 184;
                break;
            case 364354997:
                i = ((O0oOoOoO0O0O0O0o0O + 26) & (-2)) + 28;
                break;
            case 613450918:
                i = ((O0oOoOoO0O0O0O0o0O + 200) & (-2)) + 208;
                break;
            case 1582397916:
                i = O0oOoOoO0O0O0O0o0O + 136;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 240;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        O0o0oOoOo0oOoO0o0O = strO0OoO0o0Oo0o0o0OoO.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0Oo0o0O0o0o0o0O0o, bArr));
    }

    public String playerContent(String str, String str2, List<String> list) {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8149), new byte[]{80, 34, 80, 4, 80, 18, 80, 5, 80, 90, 80, 54, 80, 16, 80, 18, 80, 25, 80, 3}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2532), new byte[]{50, 111, 50, 67, 50, 87, 50, 70, 50, 8, 50, 19, 50, 18, 50, 10, 50, 19, 50, 25, 50, 7, 50, 25, 50, 31, 50, 30}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29394, new byte[]{-43, -74, -43, -128, -43, -128, -43, -126, -43, -110, -43, -124, -43, -112}), Guazi.o0O0oO0O0oO0O0o0Oo);
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(str2);
        o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(map);
        return o0oOoOoO0O0O0O0o0O.toString();
    }
}
