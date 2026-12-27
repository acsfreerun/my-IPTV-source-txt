package com.github.catvod.spider;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.o0o0o0O0O0OoO0oOo0;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class AwInit {
    public static final ThreadPoolExecutor O0o0oOoOo0oOoO0o0O = new ThreadPoolExecutor(3, 20, 30, TimeUnit.SECONDS, new SynchronousQueue(), Executors.defaultThreadFactory(), new ThreadPoolExecutor.CallerRunsPolicy());
    public Application O0OoO0OoOoOo0oO0oO;
    public final ClassLoader o0OoO0oO0oOoO0O0oO = getClass().getClassLoader();
    public final Handler oOo0Oo0oO0Oo0O0Oo0 = new Handler(Looper.getMainLooper());

    public static void checkPermission() {
        try {
            com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
            Activity activity = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0 ? null : getActivity();
            if (activity == null) {
                return;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o();
                int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4926;
                com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
                String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0O0oO0O0oO0O0o0Oo, new byte[]{82, -40, -87, 50, 84, -54, -86, 37, 85, 68, -86, -4, 85, 46, -86, -117, -43, 34, 106, -52, -75, 38, -38, -57, 109, 60, 54, -39, 27, 38, 13, -61, 6, -70, 3, 4, 1, -101, -128, -105, -64, 44, 96, 120, 48, 90, 24, 74, -116, 67, -58, 92, -29, 68, -15, -40, 120, -108, 60, 37, -98, 98, -49, 86, -25, -51, 115, -118, -71, -68, 92, -94, 46, 44, 23, 115, -117, -52, 69, -114, -94, -96, -47, 54});
                com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
                if ((com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) ? hasPermissionInManifest(activity, strOO0o0o0O0O0oOoOo0o) : false) {
                    if (Environment.isExternalStorageManager()) {
                        return;
                    }
                    try {
                        Intent intent = new Intent(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 32188, new byte[]{28, 186, 28, 181, 28, 191, 28, 169, 28, 180, 28, 178, 28, 191, 28, 245, 28, 168, 28, 190, 28, 175, 28, 175, 28, 178, 28, 181, 28, 188, 28, 168, 28, 245, 28, 150, 28, 154, 28, 149, 28, 154, 28, 156, 28, 158, 28, 132, 28, 154, 28, 139, 28, 139, 28, 132, 28, 154, 28, 151, 28, 151, 28, 132, 28, 157, 28, 146, 28, 151, 28, 158, 28, 136, 28, 132, 28, 154, 28, 152, 28, 152, 28, 158, 28, 136, 28, 136, 28, 132, 28, 139, 28, 158, 28, 137, 28, 150, 28, 146, 28, 136, 28, 136, 28, 146, 28, 148, 28, 149}));
                        intent.setData(Uri.parse(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7576, new byte[]{52, 79, 52, 94, 52, 92, 52, 84, 52, 94, 52, 88, 52, 90, 52, 5}) + activity.getPackageName()));
                        activity.startActivity(intent);
                        return;
                    } catch (Throwable unused) {
                        activity.startActivity(new Intent(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27017, new byte[]{98, -89, 98, -88, 98, -94, 98, -76, 98, -87, 98, -81, 98, -94, 98, -24, 98, -75, 98, -93, 98, -78, 98, -78, 98, -81, 98, -88, 98, -95, 98, -75, 98, -24, 98, -117, 98, -121, 98, -120, 98, -121, 98, -127, 98, -125, 98, -103, 98, -121, 98, -118, 98, -118, 98, -103, 98, -128, 98, -113, 98, -118, 98, -125, 98, -107, 98, -103, 98, -121, 98, -123, 98, -123, 98, -125, 98, -107, 98, -107, 98, -103, 98, -106, 98, -125, 98, -108, 98, -117, 98, -113, 98, -107, 98, -107, 98, -113, 98, -119, 98, -120})));
                        return;
                    }
                }
            }
            if (i >= 23 && activity.checkSelfPermission(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-28272), new byte[]{87, 78, 87, 65, 87, 75, 87, 93, 87, 64, 87, 70, 87, 75, 87, 1, 87, 95, 87, 74, 87, 93, 87, 66, 87, 70, 87, 92, 87, 92, 87, 70, 87, 64, 87, 65, 87, 1, 87, 120, 87, 125, 87, 102, 87, 123, 87, 106, 87, 112, 87, 106, 87, 119, 87, 123, 87, 106, 87, 125, 87, 97, 87, 110, 87, 99, 87, 112, 87, 124, 87, 123, 87, 96, 87, 125, 87, 110, 87, 104, 87, 106})) != 0) {
                activity.requestPermissions(new String[]{com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 10358, new byte[]{-35, -37, -35, -44, -35, -34, -35, -56, -35, -43, -35, -45, -35, -34, -35, -108, -35, -54, -35, -33, -35, -56, -35, -41, -35, -45, -35, -55, -35, -55, -35, -45, -35, -43, -35, -44, -35, -108, -35, -19, -35, -24, -35, -13, -35, -18, -35, -1, -35, -27, -35, -1, -35, -30, -35, -18, -35, -1, -35, -24, -35, -12, -35, -5, -35, -10, -35, -27, -35, -23, -35, -18, -35, -11, -35, -24, -35, -5, -35, -3, -35, -1})}, 9999);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ClassLoader classLoader() {
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o();
        return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0O0oOoOoO0OoOo().o0OoO0oO0oOoO0O0oO;
    }

    public static Application context() {
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
        return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0O0oOoOoO0OoOo().O0OoO0OoOoOo0oO0oO;
    }

    public static void execute(Runnable runnable) {
        O0o0oOoOo0oOoO0o0O.execute(runnable);
    }

    public static void finishActivity() {
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0O0oOoOoO0OoOo().oOo0Oo0oO0Oo0O0Oo0.post(new O0OoO0OoOoOo0oO0oO(10));
    }

    public static AwInit get() {
        return o0o0o0O0O0OoO0oOo0.o0OoO0oO0oOoO0O0oO;
    }

    public static Activity getActivity() {
        Class<?> cls = Class.forName(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-19993), new byte[]{-103, 121, -103, 118, -103, 124, -103, 106, -103, 119, -103, 113, -103, 124, -103, 54, -103, 121, -103, 104, -103, 104, -103, 54, -103, 89, -103, 123, -103, 108, -103, 113, -103, 110, -103, 113, -103, 108, -103, 97, -103, 76, -103, 112, -103, 106, -103, 125, -103, 121, -103, 124}));
        Object objInvoke = cls.getMethod(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 10240, new byte[]{49, -81, 49, -71, 49, -66, 49, -66, 49, -87, 49, -94, 49, -72, 49, -115, 49, -81, 49, -72, 49, -91, 49, -70, 49, -91, 49, -72, 49, -75, 49, -104, 49, -92, 49, -66, 49, -87, 49, -83, 49, -88}), null).invoke(null, null);
        Field declaredField = cls.getDeclaredField(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-171), new byte[]{-87, 21, -87, 56, -87, 25, -87, 15, -87, 21, -87, 11, -87, 23, -87, 11, -87, 25, -87, 20, -87, 1}));
        declaredField.setAccessible(true);
        Map map = (Map) declaredField.get(objInvoke);
        if (map != null) {
            for (Object obj : map.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22913, new byte[]{88, -111, 88, -127, 88, -106, 88, -111, 88, -128, 88, -128}));
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 21910, new byte[]{96, -64, 96, -62, 96, -43, 96, -56, 96, -41, 96, -56, 96, -43, 96, -40}));
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
                if ((7 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                    com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o();
                }
            }
        }
        return null;
    }

    public static int getTargetSdkVersion() {
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0OoO0o0o0oOo0oO0O() != null) {
            Application applicationO0OoO0o0o0oOo0oO0O = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0OoO0o0o0oOo0oO0O();
            com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o();
            return applicationO0OoO0o0o0oOo0oO0O.getApplicationInfo().targetSdkVersion;
        }
        Activity activity = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0 ? null : getActivity();
        if (activity != null) {
            return activity.getApplicationInfo().targetSdkVersion;
        }
        return Build.VERSION.SDK_INT;
    }

    public static boolean hasPermissionInManifest(Context context, String str) {
        String[] strArr;
        try {
            strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
        } catch (Exception unused) {
        }
        if (strArr == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    public static void init(Context context) {
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0O0oOoOoO0OoOo().O0OoO0OoOoOo0oO0oO = (Application) context;
        int i = MyCrypto.o0OoO0oO0oOoO0O0oO;
        switch (1232832873 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
        }
        int i2 = 12;
        String strO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 10295, new byte[]{-48, -122, 14, -98, 10, 12, 11, -89, 0, -62, 1, -82});
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) {
            SpiderDebug.log(strO0O0o0OoOo0oO0oO0o);
        }
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = new O0OoO0OoOoOo0oO0oO(11);
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o();
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) {
            execute(o0OoO0OoOoOo0oO0oO);
        }
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO2 = new O0OoO0OoOoOo0oO0oO(i2);
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) {
            execute(o0OoO0OoOoOo0oO0oO2);
        }
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) {
            if (context == null || context.getApplicationContext() == null) {
                com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13609, new byte[]{126, -120, 126, -70, 126, -67, 126, -111, 126, -70, 126, -85, 126, -15, 126, -74, 126, -79, 126, -74, 126, -85, 126, -1, -23, -33, -9, 94, 25, -42, 27, -105, 8, 91, 126, -1, 126, -98, 126, -81, 126, -81, 126, -77, 126, -74, 126, -68, 126, -66, 126, -85, 126, -74, 126, -80, 126, -79, 126, -1, 126, -100, 126, -80, 126, -79, 126, -85, 126, -70, 126, -89, 126, -85}));
            } else {
                O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO = context.getApplicationContext();
            }
        }
    }

    public static void run(Runnable runnable, int i) {
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0O0oOoOoO0OoOo().oOo0Oo0oO0Oo0O0Oo0.postDelayed(runnable, i);
    }

    public static void show(String str) {
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o();
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0O0o0o0oOo0o(str);
    }

    public static void run(Runnable runnable) {
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0O0oOoOoO0OoOo().oOo0Oo0oO0Oo0O0Oo0.post(runnable);
    }
}
