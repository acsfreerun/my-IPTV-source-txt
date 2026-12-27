package com.github.catvod.spider;

import android.os.Build;
import com.github.catvod.spider.merge.l1lIl1l1IlIlIl1l1I.l1l1I1l1l1l1Il1Il1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* compiled from: r8-map-id-2c328b4fba8f84a8f79c028d0fea75ad8042b0102ca9f007d9f36dec6ef88669 */
/* loaded from: classes.dex */
public class NativeAmns {
    static {
        try {
            Init.deleteFilesWithFeature(Init.context().getCacheDir().getAbsolutePath() + File.separator, ".aowuc");
            StringBuilder sb = new StringBuilder("awdm-");
            sb.append(Build.CPU_ABI.contains("64") ? "v8" : "v7");
            sb.append(".so");
            String string = sb.toString();
            File file = new File(Init.context().getCacheDir(), ".aowuc" + Init.generateRandomString(10));
            InputStream inputStreamL1IlIlIlIl1l1l1I1I = l1l1I1l1l1l1Il1Il1.l1IlIlIlIl1l1l1I1I(string);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[8192];
            while (true) {
                int i = inputStreamL1IlIlIlIl1l1l1I1I.read(bArr);
                if (i == -1) {
                    inputStreamL1IlIlIlIl1l1l1I1I.close();
                    fileOutputStream.close();
                    file.setWritable(false, false);
                    file.setReadable(true, false);
                    System.load(file.getAbsolutePath());
                    return;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public static native void getDanmu(Object obj, String str, String str2, String str3);

    public static native Object getLoader(Object obj, InputStream inputStream);

    public static native Object getSpider(Object obj, String str);

    public static native Object[] proxyInvoke(Object obj, Object obj2);
}
