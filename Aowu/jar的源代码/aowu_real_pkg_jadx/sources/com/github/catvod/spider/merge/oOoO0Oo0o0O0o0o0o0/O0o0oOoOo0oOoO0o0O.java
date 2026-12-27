package com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0;

import android.app.Application;
import android.content.ContentProvider;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class O0o0oOoOo0oOoO0o0O extends ContentProvider {
    public static final HashMap o0OoO0oO0oOoO0O0oO;

    static {
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15808), new byte[]{-66, 72, -66, 114, -66, 124, -66, 103, -66, 99, -66, 126, -66, 112, -66, 105, -66, 64, -66, 112, -66, 124, -66, 113, -66, 126});
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-493), new byte[]{62, 44, 62, 0, 62, 26, 62, 9, 62, 22});
        o0OoO0oO0oOoO0O0oO = new HashMap();
    }

    public static Uri o0OoO0oO0oOoO0O0oO(Application application, String str, File file) throws IOException {
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oOOOo0Oo0oO0Oo0O0Oo0;
        HashMap map = o0OoO0oO0oOoO0O0oO;
        synchronized (map) {
            try {
                o0OoO0OoOoOo0oO0oOOOo0Oo0oO0Oo0O0Oo0 = (O0OoO0OoOoOo0oO0oO) map.get(str);
                if (o0OoO0OoOoOo0oO0oOOOo0Oo0oO0Oo0O0Oo0 == null) {
                    try {
                        try {
                            o0OoO0OoOoOo0oO0oOOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(application, str);
                            map.put(str, o0OoO0OoOoOo0oO0oOOOo0Oo0oO0Oo0O0Oo0);
                        } catch (IOException e) {
                            throw new IllegalArgumentException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15788, new byte[]{124, 13, 124, 42, 124, 34, 124, 39, 124, 46, 124, 47, 124, 107, 124, 63, 124, 36, 124, 107, 124, 59, 124, 42, 124, 57, 124, 56, 124, 46, 124, 107, 124, 42, 124, 37, 124, 47, 124, 57, 124, 36, 124, 34, 124, 47, 124, 101, 124, 56, 124, 62, 124, 59, 124, 59, 124, 36, 124, 57, 124, 63, 124, 101, 124, 13, 124, 2, 124, 7, 124, 14, 124, 20, 124, 27, 124, 25, 124, 4, 124, 29, 124, 2, 124, 15, 124, 14, 124, 25, 124, 20, 124, 27, 124, 10, 124, 31, 124, 3, 124, 24, 124, 107, 124, 38, 124, 46, 124, 63, 124, 42, 124, 102, 124, 47, 124, 42, 124, 63, 124, 42}), e);
                        }
                    } catch (XmlPullParserException e2) {
                        throw new IllegalArgumentException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15555), new byte[]{70, 46, 35, 85, 17, -13, -120, -95, -60, 3, 98, 87, 49, 57, 24, -8, 12, 41, -122, 3, 67, 97, -95, -23, -48, -74, -24, 17, -12, 84, 122, 56, -67, 109, 94, -24, -81, 39, -41, -45, 107, -65, 53, -127, 26, -112, 13, 84, 6, -50, 3, 43, 1, -33, 0, -89, 0, 4, -128, 71, -64, 110, -32, 35, -16, 64, -8, 74, -4, 77, -2, 69, 127, 95, 63, -48, 31, -110, 15, -81, -121, -90, -61, -79, 97, -72, -80, -69, -40, 45, 108, 96, 54, 79, -101, 78, -51, -45, 102, -117, -77, 50, 89, -112, -84, -75, -42, 9, -21, 66, 117, -6, 58, -32, -99, 2, 78, -46, 39, 45, 19, -51}), e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry entry2 : o0OoO0OoOoOo0oO0oOOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0.entrySet()) {
                String path = ((File) entry2.getValue()).getPath();
                if (canonicalPath.startsWith(path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry == null) {
                com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{8, 49, 8, 23, 8, 28, 8, 24, 8, 22, 8, 22, 8, 81, 8, 4, 8, 16, 8, 94, 8, 27, 8, 21, 8, 21, 8, 30, 8, 89, 8, 27, 8, 8, 8, 8, 8, 3, 8, 13, 8, 4, 8, 23, 8, 19, 8, 5, 8, 11, 8, 78, 8, 31, 8, 3, 8, 4, 8, 30, 8, 73, 8, 28, 8, 63, 8, 55, 8, 33, 8, 116, 8, 48, 8, 61, 8, 63, 8, 36, 8, 62, 8, 55, 8, 51, 8, 47, 8, 123}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5519, new StringBuilder(), canonicalPath));
                return null;
            }
            String path2 = ((File) entry.getValue()).getPath();
            return new Uri.Builder().scheme(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23262), new byte[]{7, -105, 7, -101, 7, -102, 7, -128, 7, -111, 7, -102, 7, -128})).authority(o0OoO0OoOoOo0oO0oOOOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2873, new byte[]{-39, -115})) ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17875, new byte[]{-6, -21}))).build();
        } catch (IOException unused) {
            throw new IllegalArgumentException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5744, new byte[]{-17, -122, -17, -95, -17, -87, -17, -84, -17, -91, -17, -92, -17, -32, -17, -76, -17, -81, -17, -32, -17, -78, -17, -91, -17, -77, -17, -81, -17, -84, -17, -74, -17, -91, -17, -32, -17, -93, -17, -95, -17, -82, -17, -81, -17, -82, -17, -87, -17, -93, -17, -95, -17, -84, -17, -32, -17, -80, -17, -95, -17, -76, -17, -88, -17, -32, -17, -90, -17, -81, -17, -78, -17, -32}) + file);
        }
    }

    public static O0OoO0OoOoOo0oO0oO oOo0Oo0oO0Oo0O0Oo0(Context context, String str) throws XmlPullParserException, IOException {
        File externalStorageDirectory;
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = new O0OoO0OoOoOo0oO0oO(str);
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
        if (providerInfoResolveContentProvider == null) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{-43, 56, -22, -46, 117, 43, 58, -61, 29, 51, 14, -59, -121, 114, 67, -34, 33, -11, 16, -116, 8, 28, -124, 84, 66, 121, -95, 46, 80, -22, 40, 38, -108, 85, 74, 113, 37, 37, -110, -32, -55, 35, 100, -43, 50, 49, 25, 8, 12, -14, -122, 37, -61, 87, -31, -78, 112, -71, 56, 22, 28, 93, -114, 111, 71, 101, 35, -30, -111, -90, -56, -109, 100, 80, -78, 79, 89, 117, 44, -6, 22, 47, 11, 3, 5, -16, -126, -67, -63, 16, 96, -38, -80, 54, 88, 94, -84, 127, -42, 127, 107, 124, 53, -94}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4793, new StringBuilder(), str));
            return null;
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfoResolveContentProvider.loadXmlMetaData(context.getPackageManager(), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2575), new byte[]{-15, -25, -15, -24, -15, -30, -15, -12, -15, -23, -15, -17, -15, -30, -15, -88, -15, -11, -15, -13, -15, -10, -15, -10, -15, -23, -15, -12, -15, -14, -15, -88, -15, -64, -15, -49, -15, -54, -15, -61, -15, -39, -15, -42, -15, -44, -15, -55, -15, -48, -15, -49, -15, -62, -15, -61, -15, -44, -15, -39, -15, -42, -15, -57, -15, -46, -15, -50, -15, -43}));
        if (xmlResourceParserLoadXmlMetaData == null) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-463), new byte[]{84, -98, -86, 0, -43, 71, 106, -23, -75, 36, -38, -56, 109, 52, -74, -119, -37, 53, -19, -60, 118, -79, 59, 24, 29, -38, -114, -77, -57, 9, 99, -104, 49, -88, 24, -104, 12, 6, 6, 75, -125, 114, -63, -4, 96, -77, 48, 77, 24, 119, 12, 81, -122, 64, 67, 67, -95, -36, -48, -111, -24, 50, -12, 127, -6, 78, -3, 69, 126, -62, -65, 6, -33, -13, 111, -113, 55, -72, 27, -75, 13, -82, 6, -75, 3, 45, -127, -97, 64, -78, -96, 10, 80, 67, -88, 122, 84, 32, -86, 98, -43, 98, -22, -11, -11, 33}));
            return null;
        }
        while (true) {
            int next = xmlResourceParserLoadXmlMetaData.next();
            if (next == 1) {
                return o0OoO0OoOoOo0oO0oO;
            }
            if (next == 2) {
                String name = xmlResourceParserLoadXmlMetaData.getName();
                String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20071), new byte[]{101, 8, 101, 7, 101, 11, 101, 3}));
                String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24872), new byte[]{-46, 70, -46, 86, -46, 64, -46, 93}));
                if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32615, new byte[]{-78, 41, -78, 42, -78, 43, -78, 33, -78, 43, -78, 98, -78, 60, -78, 44, -78, 54, -78, 43}).equals(name)) {
                    externalStorageDirectory = context.getCacheDir();
                } else {
                    externalStorageDirectory = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12319), new byte[]{28, 111, -114, 125, 71, 118, 35, -28, -111, -78, 72, -114, -92, 17, -46, 84, 105, 49, 52, -2, 26, 38, 13, 87, 6, -7}).equals(name) ? Environment.getExternalStorageDirectory() : null;
                }
                if (externalStorageDirectory == null) {
                    continue;
                } else {
                    String str2 = new String[]{attributeValue2}[0];
                    if (str2 != null) {
                        externalStorageDirectory = new File(externalStorageDirectory, str2);
                    }
                    if (TextUtils.isEmpty(attributeValue)) {
                        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4151), new byte[]{36, 112, -110, 126, -55, 98, -28, -30, 114, 99, -71, 76, 92, -27, 46, 59, -105, 80, 75, -78, 37, -89, 18, -117, 9, 6, -124, -103, -62, 62, 97, 75, -80, -73, 88, 46, 44, 72, -106, 98, 75, 125, 37, -3}));
                        return null;
                    }
                    try {
                        o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0.put(attributeValue, externalStorageDirectory.getCanonicalFile());
                    } catch (IOException e) {
                        throw new IllegalArgumentException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24434), new byte[]{90, 21, 90, 50, 90, 58, 90, 63, 90, 54, 90, 55, 90, 115, 90, 39, 90, 60, 90, 115, 90, 33, 90, 54, 90, 32, 90, 60, 90, 63, 90, 37, 90, 54, 90, 115, 90, 48, 90, 50, 90, 61, 90, 60, 90, 61, 90, 58, 90, 48, 90, 50, 90, 63, 90, 115, 90, 35, 90, 50, 90, 39, 90, 59, 90, 115, 90, 53, 90, 60, 90, 33, 90, 115}) + externalStorageDirectory, e);
                    }
                }
            }
        }
    }
}
