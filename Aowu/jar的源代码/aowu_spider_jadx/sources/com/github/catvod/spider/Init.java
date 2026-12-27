package com.github.catvod.spider;

import android.app.Application;
import android.content.Context;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.l1lIl1l1IlIlIl1l1I.l1l1I1l1l1l1Il1Il1;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Map;
import java.util.Random;

/* compiled from: r8-map-id-2c328b4fba8f84a8f79c028d0fea75ad8042b0102ca9f007d9f36dec6ef88669 */
/* loaded from: classes.dex */
public class Init {
    public DexClassLoader l1IlIlIlIl1l1l1I1I;
    public final ClassLoader l1l1I1l1l1l1Il1Il1 = getClass().getClassLoader();
    public Application l1lIl1l1IlIlIl1l1I;

    /* compiled from: r8-map-id-2c328b4fba8f84a8f79c028d0fea75ad8042b0102ca9f007d9f36dec6ef88669 */
    class Loader {
        public static volatile Init l1lIl1l1IlIlIl1l1I = new Init();
    }

    public static ClassLoader classLoader() {
        return get().l1l1I1l1l1l1Il1Il1;
    }

    public static Application context() {
        return get().l1lIl1l1IlIlIl1l1I;
    }

    public static void deleteFilesWithFeature(String str, final String str2) {
        File[] fileArrListFiles;
        File file = new File(str);
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.github.catvod.spider.merge.l1l1I1l1l1l1Il1Il1.l1lIl1l1IlIlIl1l1I
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str3) {
                return str3.contains(str2);
            }
        })) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                file2.delete();
            }
        }
    }

    public static String generateRandomString(int i) {
        StringBuilder sb = new StringBuilder(i);
        Random random = new Random();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("abcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(36)));
        }
        return sb.toString();
    }

    public static Init get() {
        return Loader.l1lIl1l1IlIlIl1l1I;
    }

    public static void getDanmu(String str, String str2, String str3) {
        NativeAmns.getDanmu(loader(), str, str2, str3);
    }

    public static synchronized Spider getSpider(String str) {
        Spider spider;
        synchronized (Init.class) {
            spider = (Spider) NativeAmns.getSpider(loader(), str);
        }
        return spider;
        return spider;
    }

    public static void init(Context context) {
        get().l1lIl1l1IlIlIl1l1I = (Application) context;
        get().l1IlIlIlIl1l1l1I1I = (DexClassLoader) NativeAmns.getLoader(context, l1l1I1l1l1l1Il1Il1.l1IlIlIlIl1l1l1I1I("aowunnn.amns"));
    }

    public static ClassLoader loader() {
        return get().l1IlIlIlIl1l1l1I1I;
    }

    public static Object[] proxyInvoke(Map map) {
        return NativeAmns.proxyInvoke(loader(), map);
    }
}
