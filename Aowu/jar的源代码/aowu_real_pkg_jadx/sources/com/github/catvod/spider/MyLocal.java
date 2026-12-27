package com.github.catvod.spider;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.MyLocal;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0o0oOoO0oOo0OoO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class MyLocal extends Spider {
    public static int O0O0o0OoOo0oO0oO0o = 2106347584;
    public static final String O0o0oOoOo0oOoO0o0O = oO0O0O0O0oOoO0O0Oo.O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16102, new byte[]{-15, 36, -15, 38, -15, 41, -15, 42, -15, 32, -15, 43, -15, 33, -15, 35, -15, 36, -15, 36, -15, 48}));
    public static final String O0oOoOoO0O0O0O0o0O = oO0O0O0O0oOoO0O0Oo.O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13431, new byte[]{8, 86, 4, 114, -126, 109, 65, 102, 32, -17, -112, 39, -56, 73, -28, 124, 114, 109}));
    public static final List o0o0o0oOoO0oOo0OoO = Arrays.asList(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18821), new byte[]{-70, -44, -35, 47, -18, -56}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17323), new byte[]{-16, -37, -16, -63, -16, -44, -16, -42}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14714), new byte[]{-1, -64, -1, -74, -1, -117}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18264), new byte[]{14, 34, 14, 44, 14, 35}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21506), new byte[]{-85, 24, -85, 22, -85, 8}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12831), new byte[]{-13, -34, -13, -51, -13, -55, -13, -38}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5405, new byte[]{114, -35, -71, 33, 92, -52}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28135), new byte[]{92, -121, 92, -116, 92, -125}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7198), new byte[]{-37, -98, -37, -110, -37, -99, -37, -106}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-69), new byte[]{111, -80, 111, -67, 111, -79, 111, -66}));
    public SimpleDateFormat O0OoO0OoOoOo0oO0oO;

    public static long extractTimestamp(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo) {
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-905424222);
        O0O0o0OoOo0oO0oO0o = (iO0o0oOoOo0oOoO0o0O != -1225983158 ? iO0o0oOoOo0oOoO0o0O != -905424222 ? iO0o0oOoOo0oOoO0o0O != 1160896156 ? O0O0o0OoOo0oO0oO0o + 240 : O0O0o0OoOo0oO0oO0o + 196 : O0O0o0OoOo0oO0oO0o + 102 : O0O0o0OoOo0oO0oO0o + 234) & (-2);
        String strO0o0o0oOoO0oOo0OoO = oo0o0o0o0oooo0o0oo.o0o0o0oOoO0oOo0OoO();
        if (strO0o0o0oOoO0oOo0OoO == null) {
            return 0L;
        }
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-800034718);
        O0O0o0OoOo0oO0oO0o = (iO0O0oO0O0oO0O0o0Oo != -800034718 ? iO0O0oO0O0oO0O0o0Oo != 1100988062 ? O0O0o0OoOo0oO0oO0o + 28 : ((O0O0o0OoOo0oO0oO0o + 184) & (-2)) + 240 : O0O0o0OoOo0oO0oO0o + 116) & (-2);
        if (strO0o0o0oOoO0oOo0OoO.isEmpty()) {
            return 0L;
        }
        String strTrim = strO0o0o0oOoO0oOo0OoO.substring(0, 19).trim();
        try {
            byte[] bArr = {-123, 122, -62, -8, -31, 57, 112, -39, -72, 127, 92, 101, 46, 89, -105, 37, -53, -31, 101, -90, 50, -63, 25, 56, -116, -16, 70, 102, 35, 67, -111, -6, 72, -15, 36, 22, -110, 65};
            switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-318190177)) {
                case -1709960887:
                    O0O0o0OoOo0oO0oO0o = (O0O0o0OoOo0oO0oO0o + 142) & (-2);
                    break;
                case -744579457:
                    O0O0o0OoOo0oO0oO0o &= -2;
                    break;
                case -318190177:
                    O0O0o0OoOo0oO0oO0o = (O0O0o0OoOo0oO0oO0o + 228) & (-2);
                    break;
                case 845151644:
                    O0O0o0OoOo0oO0oO0o = (O0O0o0OoOo0oO0oO0o + 46) & (-2);
                    break;
                case 1164182262:
                    O0O0o0OoOo0oO0oO0o = (((O0O0o0OoOo0oO0oO0o + 152) & (-2)) + 52) & (-2);
                    break;
                default:
                    O0O0o0OoOo0oO0oO0o = (O0O0o0OoOo0oO0oO0o + 132) & (-2);
                    break;
            }
            int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13318);
            int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1593457227);
            if (iO0Oo0o0O0o0o0o0O0o == -1593457227) {
                O0O0o0OoOo0oO0oO0o = (O0O0o0OoOo0oO0oO0o + 196) & (-2);
            } else if (iO0Oo0o0O0o0o0o0O0o != -933208825) {
                O0O0o0OoOo0oO0oO0o = (O0O0o0OoOo0oO0oO0o + 76) & (-2);
            } else {
                O0O0o0OoOo0oO0oO0o = (((O0O0o0OoOo0oO0oO0o + 102) & (-2)) + 152) & (-2);
            }
            return new SimpleDateFormat(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0oOoOo0oOoO0o0O2, bArr)).parse(strTrim).getTime();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static List<O0o0oOoOo0oOoO0o0O> getSortFilters() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1456520574);
        O0O0o0OoOo0oO0oO0o = (iO0o0oOoOo0oOoO0o0O != -1456520574 ? iO0o0oOoOo0oOoO0o0O != 1953566057 ? iO0o0oOoOo0oOoO0o0O != 1958029964 ? O0O0o0OoOo0oO0oO0o + 24 : O0O0o0OoOo0oO0oO0o + 202 : O0O0o0OoOo0oO0oO0o + 68 : O0O0o0OoOo0oO0oO0o + 236) & (-2);
        byte[] bArr = {124, -75, -66, 12, 95, 67, 47, -20};
        int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13184;
        switch (1296994046 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case 439806608:
                i = O0O0o0OoOo0oO0oO0o + 90;
                i2 = (i & (-2)) + 128;
                break;
            case 648415969:
                i2 = O0O0o0OoOo0oO0oO0o + 142;
                break;
            case 926087595:
                i2 = O0O0o0OoOo0oO0oO0o + 144;
                break;
            case 1296994046:
                i2 = O0O0o0OoOo0oO0oO0o + 250;
                break;
            case 1605517388:
                i = O0O0o0OoOo0oO0oO0o + 172;
                i2 = (i & (-2)) + 128;
                break;
            default:
                i2 = O0O0o0OoOo0oO0oO0o + 122;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i2 & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0oOoOo0oOoO0o0O2, bArr);
        switch (786588094 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -195833029:
                i3 = ((O0O0o0OoOo0oO0oO0o + 164) & (-2)) + 64;
                break;
            case 786588094:
                i3 = O0O0o0OoOo0oO0oO0o + 202;
                break;
            case 929577511:
                i3 = ((O0O0o0OoOo0oO0oO0o + 158) & (-2)) + 126;
                break;
            case 1589785970:
                i3 = ((O0O0o0OoOo0oO0oO0o + 196) & (-2)) + 78;
                break;
            case 1963110114:
                i3 = ((O0O0o0OoOo0oO0oO0o + 30) & (-2)) + 186;
                break;
            default:
                i3 = O0O0o0OoOo0oO0oO0o + 18;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i3 & (-2);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25374, new byte[]{63, -103, 2, -123});
        byte[] bArr2 = {75, 89, -69, 90, 125, -22, 112, 35};
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-193423199);
        O0O0o0OoOo0oO0oO0o = (iO0O0oO0O0oO0O0o0Oo != -2094583969 ? iO0O0oO0O0oO0O0o0Oo != -193423199 ? iO0O0oO0O0oO0O0o0Oo != -10722527 ? O0O0o0OoOo0oO0oO0o + 198 : O0O0o0OoOo0oO0oO0o + 98 : O0O0o0OoOo0oO0oO0o + 224 : O0O0o0OoOo0oO0oO0o + 2) & (-2);
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = new O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24008), bArr2), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18861), new byte[]{-110, -21, 73, 6, 36, -23}));
        byte[] bArr3 = {-101, 106, 107, 104, 104, -47, -96, 19};
        switch (132657741 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -2136863452:
                i4 = O0O0o0OoOo0oO0oO0o + 88;
                break;
            case -1554421307:
                i4 = O0O0o0OoOo0oO0oO0o + 102;
                break;
            case 132657741:
                i4 = O0O0o0OoOo0oO0oO0o + 76;
                break;
            case 1680197842:
                i4 = ((O0O0o0OoOo0oO0oO0o + 90) & (-2)) + 64;
                break;
            case 1798576056:
                i4 = O0O0o0OoOo0oO0oO0o + 8;
                break;
            default:
                i4 = O0O0o0OoOo0oO0oO0o + 154;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i4 & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25027, bArr3);
        switch ((-2081311416) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -2081311416:
                i5 = O0O0o0OoOo0oO0oO0o + 14;
                break;
            case -859866311:
                i5 = O0O0o0OoOo0oO0oO0o + 234;
                break;
            case 198771095:
                i5 = ((O0O0o0OoOo0oO0oO0o + 160) & (-2)) + 152;
                break;
            case 1060343860:
                i5 = O0O0o0OoOo0oO0oO0o + 166;
                break;
            case 1540552980:
                i5 = ((O0O0o0OoOo0oO0oO0o + 186) & (-2)) + 8;
                break;
            default:
                i5 = O0O0o0OoOo0oO0oO0o + 196;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i5 & (-2);
        byte[] bArr4 = {-96, 82, -96, 83, -96, 69, -96, 85};
        int iO0o0oOoOo0oOoO0o0O3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9165;
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1093686147);
        O0O0o0OoOo0oO0oO0o = (iO0Oo0o0O0o0o0o0O0o != -1093686147 ? iO0Oo0o0O0o0o0o0O0o != 426348383 ? O0O0o0OoOo0oO0oO0o + 178 : O0O0o0OoOo0oO0oO0o + 174 : O0O0o0OoOo0oO0oO0o + 230) & (-2);
        return Collections.singletonList(new O0o0oOoOo0oOoO0o0O(strOO0o0O0O0o0o0oOo0o, strO0o0oO0o0O0O0OoOo0, Arrays.asList(o0OoO0OoOoOo0oO0oO, new O0OoO0OoOoOo0oO0oO(strOO0o0o0O0O0oOoOo0o, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0oOoOo0oOoO0o0O3, bArr4)))));
    }

    public static Object[] proxy(Map<String, String> map) {
        byte[] byteArray;
        Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(oO0O0O0O0oOoO0O0Oo.O0oOoOoO0O0O0O0o0O(map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9996, new byte[]{38, -82, 38, -65, 38, -86, 38, -74}))), 1);
        if (bitmapCreateVideoThumbnail == null) {
            byteArray = null;
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateVideoThumbnail.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        }
        return byteArray == null ? new Object[]{302, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20572, new byte[]{-21, 70, -21, 67, -21, 76, -21, 75, -21, 78, -21, 5, -21, 89, -21, 70, -21, 64}), new ByteArrayInputStream(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23466), new byte[]{-18, -21, -18, -17, -18, -27}).getBytes(StandardCharsets.UTF_8)), Collections.singletonMap(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23440), new byte[]{-94, -24, -94, -53, -94, -57, -94, -59, -94, -48, -94, -51, -94, -53, -94, -54}), O0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0)} : new Object[]{200, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29475), new byte[]{-48, 57, -48, 40, -48, 40, -48, 52, -48, 49, -48, 59, -48, 57, -48, 44, -48, 49, -48, 55, -48, 54, -48, 119, -48, 55, -48, 59, -48, 44, -48, 61, -48, 44, -48, 117, -48, 43, -48, 44, -48, 42, -48, 61, -48, 57, -48, 53}), new ByteArrayInputStream(byteArray)};
    }

    public static void sortVideos(List<com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo> list, String str) {
        int i;
        int i2;
        int i3;
        byte[] bArr = {-83, -15, -83, -16, -83, -26, -83, -10};
        switch ((-899513985) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -899513985:
                i = O0O0o0OoOo0oO0oO0o + 64;
                break;
            case 904137567:
                i = ((O0O0o0OoOo0oO0oO0o + 66) & (-2)) + 40;
                break;
            case 1993332331:
                i = ((O0O0o0OoOo0oO0oO0o + 208) & (-2)) + 110;
                break;
            case 2088040233:
                i = ((O0O0o0OoOo0oO0oO0o + 194) & (-2)) + 136;
                break;
            default:
                i = O0O0o0OoOo0oO0oO0o + 26;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i & (-2);
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21133);
        switch ((-1787320297) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -2137073100:
                i2 = O0O0o0OoOo0oO0oO0o + 236;
                break;
            case -1787320297:
                i2 = O0O0o0OoOo0oO0oO0o + 42;
                break;
            case 289399076:
                i2 = ((O0O0o0OoOo0oO0oO0o + 70) & (-2)) + 132;
                break;
            case 733280394:
                i2 = O0O0o0OoOo0oO0oO0o + 190;
                break;
            default:
                i2 = O0O0o0OoOo0oO0oO0o + 154;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i2 & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0oOoOo0oOoO0o0O, bArr);
        switch ((-2013325908) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -2013325908:
                i3 = O0O0o0OoOo0oO0oO0o + 68;
                break;
            case -1536748073:
                i3 = (O0O0o0OoOo0oO0oO0o & (-2)) + 24;
                break;
            case -647435448:
                i3 = O0O0o0OoOo0oO0oO0o + 216;
                break;
            case 1012564027:
                i3 = ((O0O0o0OoOo0oO0oO0o + 40) & (-2)) + 248;
                break;
            default:
                i3 = O0O0o0OoOo0oO0oO0o + 232;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i3 & (-2);
        final boolean zEquals = strOO0o0o0O0O0oOoOo0o.equals(str);
        Collections.sort(list, new Comparator() { // from class: com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0OoO0oO0oO0o0o0o0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo) obj;
                com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo2 = (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo) obj2;
                String str2 = MyLocal.O0o0oOoOo0oOoO0o0O;
                boolean z = true;
                boolean z2 = !o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7479), new byte[]{-94, -43, 81, 54, 40, -64, -108, 50, -54, 78, -27, 103}).equals(oo0o0o0o0oooo0o0oo.O0O0o0OoOo0oO0oO0o());
                if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12795, new byte[]{-34, 98, -34, 107, -34, 104, -34, 96, -34, 97, -34, 118}).equals(oo0o0o0o0oooo0o0oo2.O0O0o0OoOo0oO0oO0o())) {
                    z = false;
                } else {
                    int i4 = MyLocal.O0O0o0OoOo0oO0oO0o;
                    if (com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i4, 38, 7, 1, i4) == 0) {
                        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1517628788);
                        MyLocal.O0O0o0OoOo0oO0oO0o = (iO0O0oO0O0oO0O0o0Oo != -1517628788 ? iO0O0oO0O0oO0O0o0Oo != 1091317784 ? MyLocal.O0O0o0OoOo0oO0oO0o + 130 : ((MyLocal.O0O0o0OoOo0oO0oO0o + 246) & (-2)) + 126 : MyLocal.O0O0o0OoOo0oO0oO0o + 64) & (-2);
                    }
                }
                int iCompare = Boolean.compare(z2, z);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Long.compare(MyLocal.extractTimestamp(oo0o0o0o0oooo0o0oo), MyLocal.extractTimestamp(oo0o0o0o0oooo0o0oo2));
                return zEquals ? -iCompare2 : iCompare2;
            }
        });
    }

    public String action(String str) {
        oO0O0O0O0oOoO0O0Oo.OoO0oO0O0oO0O0oO0o(new File(str));
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21514), new byte[0]);
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
        int length;
        int i;
        int i2;
        int i3;
        if (Integer.parseInt(str2) > 1) {
            return new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O().toString();
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null) {
            return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
        }
        int i4 = 4;
        Arrays.sort(fileArrListFiles, new oO0o0O0O0o0o0oOo0o(4));
        int length2 = fileArrListFiles.length;
        int i5 = 0;
        while (i5 < length2) {
            File file = fileArrListFiles[i5];
            if (file.getName().startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10472), new byte[]{1, 4}))) {
                O0O0o0OoOo0oO0oO0o = i4;
                if ((27 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                    int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-272694885);
                    O0O0o0OoOo0oO0oO0o = (iOOoO0O0O0o0oOoOoO0 != -272694885 ? iOOoO0O0O0o0oOoOoO0 != 4391212 ? O0O0o0OoOo0oO0oO0o + 170 : ((O0O0o0OoOo0oO0oO0o + 44) & (-2)) + 248 : O0O0o0OoOo0oO0oO0o + 162) & (-2);
                }
            } else {
                com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
                oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20533), new byte[]{-59, 42, -59, 63, -59, 9, -59, 43, -59, 32, -59, 35, -59, 45, -59, 100, -59, 107, -59, 106}) + file.getAbsolutePath());
                oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(file.getName());
                String strO0Oo0o0O0o0o0o0O0o = this.O0OoO0OoOoOo0oO0oO.format(Long.valueOf(file.lastModified()));
                if (file.isDirectory()) {
                    oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(O0o0oOoOo0oOoO0o0O);
                    oo0o0o0o0oooo0o0oo.O0oOo0OoOo0o0o0o0o();
                    File[] fileArrListFiles2 = file.listFiles();
                    if (fileArrListFiles2 != null) {
                        length = fileArrListFiles2.length;
                        int i6 = O0O0o0OoOo0oO0oO0o;
                        if ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i6, 6, 7, 1, i6) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                            switch ((-1462703717) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                                case -1462703717:
                                    i2 = O0O0o0OoOo0oO0oO0o + 42;
                                    i3 = i2 & (-2);
                                    break;
                                case -1390073990:
                                    i3 = (((O0O0o0OoOo0oO0oO0o + 72) & (-2)) + 14) & (-2);
                                    break;
                                case -957913641:
                                    i2 = ((O0O0o0OoOo0oO0oO0o + 98) & (-2)) + 210;
                                    i3 = i2 & (-2);
                                    break;
                                case -817915003:
                                    i2 = O0O0o0OoOo0oO0oO0o + 230;
                                    i3 = i2 & (-2);
                                    break;
                                case 978018667:
                                    i2 = ((O0O0o0OoOo0oO0oO0o + 28) & (-2)) + 218;
                                    i3 = i2 & (-2);
                                    break;
                                default:
                                    i2 = O0O0o0OoOo0oO0oO0o + 176;
                                    i3 = i2 & (-2);
                                    break;
                            }
                            O0O0o0OoOo0oO0oO0o = i3;
                        }
                    } else {
                        length = 0;
                    }
                    strO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0Oo0o0O0o0o0o0O0o(new byte[]{50, -99}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7451, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strO0Oo0o0O0o0o0o0O0o), length);
                    int i7 = O0O0o0OoOo0oO0oO0o;
                    if ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i7, 38, 7, 1, i7) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                        switch (1830117829 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                            case -1461415441:
                                i = ((O0O0o0OoOo0oO0oO0o + 166) & (-2)) + 152;
                                break;
                            case -1018220719:
                                i = O0O0o0OoOo0oO0oO0o + 84;
                                break;
                            case -664599815:
                                i = O0O0o0OoOo0oO0oO0o + 146;
                                break;
                            case 1600669759:
                                i = O0O0o0OoOo0oO0oO0o + 16;
                                break;
                            case 1830117829:
                                i = O0O0o0OoOo0oO0oO0o + 226;
                                break;
                            default:
                                i = O0O0o0OoOo0oO0oO0o + 74;
                                break;
                        }
                        O0O0o0OoOo0oO0oO0o = i & (-2);
                    }
                } else if (oO0O0O0O0oOoO0O0Oo.oO0o0O0oOoOoO0OoOo(file.getName())) {
                    oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4295, new byte[]{-86, 54, -43, 81, 106, -2, -75, 48, -38, -35, 109, 104, 54, -122, -101, 123, -51, -50, 102, -70, 51, 87, 25, -39, -116, -75, -58, 14, 99, 87, 49, -9, 24, -21, -116, 22, 70, 82, 35, 109, 17, -28, 8, -5}) + Base64.encodeToString(file.getAbsolutePath().getBytes(), 10));
                    oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3261, new byte[]{111, 94, 111, 81, 111, 84, 111, 93}));
                } else {
                    oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(O0oOoOoO0O0O0O0o0O);
                    if (o0o0o0oOoO0oOo0OoO.contains(oO0O0O0O0oOoO0O0Oo.oO0o0o0O0O0oOoOo0o(file.getName()).toLowerCase())) {
                        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2801), new byte[]{23, 80, 23, 94, 23, 88, 23, 80, 23, 8, 23, 28, 23, 31}) + file.getAbsolutePath());
                    }
                    oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8614), new byte[]{-81, -96, -41, -118, 107, -99, 53, -99}));
                    oo0o0o0o0oooo0o0oo.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21675, new byte[]{1, -68, 1, -87, 1, -97, 1, -67, 1, -74, 1, -75, 1, -69, 1, -14, 1, -3, 1, -4}) + file.getAbsolutePath());
                }
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(strO0Oo0o0O0o0o0o0O0o);
                oo0o0o0o0oooo0o0oo.oOoO0O0O0o0oOoOoO0(O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO());
                arrayList.add(oo0o0o0o0oooo0o0oo);
            }
            i5++;
            if ((((O0O0o0OoOo0oO0oO0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2070892467);
                O0O0o0OoOo0oO0oO0o = (iO0Oo0o0O0o0o0o0O0o != -2104519099 ? iO0Oo0o0O0o0o0o0O0o != -2070892467 ? iO0Oo0o0O0o0o0o0O0o != -98242646 ? O0O0o0OoOo0oO0oO0o + 80 : O0O0o0OoOo0oO0oO0o + 228 : O0O0o0OoOo0oO0oO0o + 240 : O0O0o0OoOo0oO0oO0o + 56) & (-2);
            }
            i4 = 4;
        }
        if (map.containsKey(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2910), new byte[]{86, -92, 86, -72, 86, -91, 86, -93}))) {
            sortVideos(arrayList, map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26064), new byte[]{28, -21, 28, -9, 28, -22, 28, -20})));
        }
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.Oo0O0o0oO0o0oOoOo0(arrayList);
        o0oOoOoO0O0O0O0o0O.o0o0o0OoOo0o0oO0oO(1, 1, 0, 1);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String detailContent(List<String> list) {
        int i;
        File[] fileArrListFiles;
        switch (945794350 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -2086035128:
                i = ((O0O0o0OoOo0oO0oO0o + 42) & (-2)) + 20;
                break;
            case -1884430547:
                i = ((O0O0o0OoOo0oO0oO0o + 92) & (-2)) + 94;
                break;
            case 945794350:
                i = O0O0o0OoOo0oO0oO0o + 10;
                break;
            case 1314272609:
                i = ((O0O0o0OoOo0oO0oO0o + 70) & (-2)) + 8;
                break;
            default:
                i = O0O0o0OoOo0oO0oO0o + 74;
                break;
        }
        O0O0o0OoOo0oO0oO0o = i & (-2);
        String str = list.get(0);
        if (str.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10703), new byte[]{82, 105, 82, 117, 82, 117, 82, 113}))) {
            String lastPathSegment = Uri.parse(str).getLastPathSegment();
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19209, new byte[]{90, 10, 90, 34, 90, 32, 90, 40, 90, 5, 90, 32}));
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32453), new byte[]{97, 68, -80, -19, -40, 6, -20, 74, -10, 113, 123, 104, 61, -24, -98, -26, 79, 69, 39, -108}).concat(str));
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(lastPathSegment);
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(O0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0);
            oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19861, new byte[]{3, -15, 51, -20, 0, 114, 1, -32}));
            oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7244, new byte[]{-89, 62, -45, -93}).concat(str));
            return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
        }
        File file = new File(list.get(0));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo2 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo2.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19985), new byte[]{-119, 125, -119, 105, -119, 92, -119, 127, -119, 115, -119, 113, -119, 124, -119, 52, -119, 52, -119, 52}) + file.getAbsolutePath());
        oo0o0o0o0oooo0o0oo2.oO0o0o0O0O0oOoOo0o(file.getName());
        File parentFile = file.getParentFile();
        if (parentFile != null && (fileArrListFiles = parentFile.listFiles()) != null) {
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (!file2.getName().startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3801, new byte[]{-91, 118})) && file2.isFile() && oO0O0O0O0oOoO0O0Oo.oO0o0O0oOoOoO0OoOo(file2.getName())) {
                    o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo0 = new o0o0oO0o0O0O0OoOo0();
                    o0o0oo0o0o0o0oooo0.o0OoO0oO0oOoO0O0oO = file2.getName();
                    o0o0oo0o0o0o0oooo0.oOo0Oo0oO0Oo0O0Oo0 = file2.getAbsolutePath();
                    arrayList.add(o0o0oo0o0o0o0oooo0);
                }
            }
            if (!arrayList.isEmpty()) {
                oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new oOoO0O0O0o0oOoOoO0(0);
                oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25201), new byte[]{24, 75, 40, 86, 27, -56, 26, 90}), arrayList);
                com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0();
                oo0o0o0o0oooo0o0oo2.oO0OoOoO0o0Oo0Oo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0);
                oo0o0o0o0oooo0o0oo2.O0oOoO0O0Oo0OoOo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO);
            }
        }
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo2);
    }

    public String homeContent(boolean z) {
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1499398290;
        O0O0o0OoOo0oO0oO0o = (iO0o0oOoOo0oOoO0o0O != 725279995 ? iO0o0oOoOo0oOoO0o0O != 1499398290 ? O0O0o0OoOo0oO0oO0o + 144 : O0O0o0OoOo0oO0oO0o + 168 : ((O0O0o0OoOo0oO0oO0o + 90) & (-2)) + 204) & (-2);
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(absolutePath, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11503), new byte[]{112, 7, 64, 27, 114, -84, 89, -35}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2690, new byte[]{23, 58})));
        linkedHashMap.put(absolutePath, getSortFilters());
        File[] fileArrListFiles = new File(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17771), new byte[]{82, -22, 41, 17, -108, -59, 74, 55, -91, 94, -46, -9, -23, 44, 116, -64})).listFiles();
        if (fileArrListFiles == null) {
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O();
            o0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO(arrayList);
            return o0oOoOoO0O0O0O0o0O.toString();
        }
        List listAsList = Arrays.asList(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15514), new byte[]{-23, 25, -23, 17, -23, 9, -23, 16, -23, 29, -23, 8, -23, 25, -23, 24}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13688, new byte[]{-121, -49, -61, -70, 97, -116, 48, -106, -104, 9, -52, 89}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4190), new byte[]{-49, 120, 103, -32, 51, -82, 25, -121}));
        int length = fileArrListFiles.length;
        int i = 0;
        while (i < length) {
            File file = fileArrListFiles[i];
            if (!listAsList.contains(file.getName())) {
                String absolutePath2 = file.getAbsolutePath();
                arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(absolutePath2, file.getName(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15886, new byte[]{116, 61})));
                linkedHashMap.put(absolutePath2, getSortFilters());
            }
            i++;
            O0O0o0OoOo0oO0oO0o = 92;
            if ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 58) == 0) {
                int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1038170453);
                O0O0o0OoOo0oO0oO0o = (iO0Oo0o0O0o0o0o0O0o != -1038170453 ? iO0Oo0o0O0o0o0o0O0o != 618117497 ? O0O0o0OoOo0oO0oO0o + 220 : O0O0o0OoOo0oO0oO0o + 224 : O0O0o0OoOo0oO0oO0o + 244) & (-2);
            }
        }
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(arrayList, linkedHashMap);
    }

    public void init(Context context, String str) {
        AwInit.checkPermission();
        this.O0OoO0OoOoOo0oO0oO = new SimpleDateFormat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5354, new byte[]{-39, 38, -39, 38, -39, 38, -39, 38, -39, 112, -39, 18, -39, 18, -39, 112, -39, 59, -39, 59, -39, 127, -39, 23, -39, 23, -39, 101, -39, 50, -39, 50, -39, 101, -39, 44, -39, 44}), Locale.getDefault());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O, java.lang.Object] */
    public String playerContent(String str, String str2, List<String> list) {
        File[] fileArrListFiles;
        ?? arrayList;
        if (str2.startsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2191), new byte[]{-23, 36, -23, 57, -23, 58, -23, 63}))) {
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O();
            o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(str2);
            return o0oOoOoO0O0O0O0o0O.toString();
        }
        ?? o0oOoOoO0O0O0O0o0O2 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O2.o0o0o0O0O0OoO0oOo0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2812, new byte[]{-21, 19, -21, 28, -21, 25, -21, 16, -21, 79, -21, 90, -21, 90}).concat(str2));
        File file = new File(str2);
        if (file.getParentFile() == null) {
            O0O0o0OoOo0oO0oO0o = 42;
            if ((31 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1214006696);
                O0O0o0OoOo0oO0oO0o = (iO0o0o0oOoO0oOo0OoO != -1482385188 ? iO0o0o0oOoO0oOo0OoO != -1214006696 ? iO0o0o0oOoO0oOo0OoO != 703586798 ? O0O0o0OoOo0oO0oO0o + 156 : O0O0o0OoOo0oO0oO0o + 2 : O0O0o0OoOo0oO0oO0o + 216 : O0O0o0OoOo0oO0oO0o + 44) & (-2);
            }
            fileArrListFiles = null;
        } else {
            fileArrListFiles = file.getParentFile().listFiles();
        }
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            int length = fileArrListFiles.length;
            int i = 0;
            while (i < length) {
                File file2 = fileArrListFiles[i];
                String strOO0o0o0O0O0oOoOo0o = oO0O0O0O0oOoO0O0Oo.oO0o0o0O0O0oOoOo0o(file2.getName());
                if (oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO.contains(oO0O0O0O0oOoO0O0Oo.oO0o0o0O0O0oOoOo0o(strOO0o0o0O0O0oOoOo0o).toLowerCase())) {
                    o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = new o0o0o0oOoO0oOo0OoO();
                    o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0(oO0O0O0O0oOoO0O0Oo.o0Oo0oO0o0oO0OoO0o(file2.getName()));
                    o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO(strOO0o0o0O0O0oOoOo0o);
                    o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4661, new byte[]{89, 91, 44, -9, 22, 35, -117, 66, -59, -87, -30, -26, 113, 75}) + file2.getAbsolutePath());
                    arrayList.add(o0o0o0oooo0ooo0ooo);
                }
                i++;
                int i2 = O0O0o0OoOo0oO0oO0o;
                if ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i2, 44, 7, 1, i2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                    int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2100984404;
                    O0O0o0OoOo0oO0oO0o = (iO0o0o0oOoO0oOo0OoO2 != -1393426637 ? iO0o0o0oOoO0oOo0OoO2 != 172909153 ? iO0o0o0oOoO0oOo0OoO2 != 2100984404 ? O0O0o0OoOo0oO0oO0o + 68 : O0O0o0OoOo0oO0oO0o + 242 : ((O0O0o0OoOo0oO0oO0o + 194) & (-2)) + 120 : ((O0O0o0OoOo0oO0oO0o + 148) & (-2)) + 116) & (-2);
                }
            }
        }
        o0oOoOoO0O0O0O0o0O2.oO0o0O0oOoOoO0OoOo(arrayList);
        return o0oOoOoO0O0O0O0o0O2.toString();
    }
}
