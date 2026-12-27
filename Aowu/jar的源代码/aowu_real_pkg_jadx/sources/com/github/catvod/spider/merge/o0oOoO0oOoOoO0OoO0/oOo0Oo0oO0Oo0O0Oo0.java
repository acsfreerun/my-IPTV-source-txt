package com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0;

import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class oOo0Oo0oO0Oo0O0Oo0 {
    public static volatile OkHttpClient o0OoO0oO0oOoO0O0oO;
    public static volatile com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o oOo0Oo0oO0Oo0O0Oo0 = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o();

    public static String O0O0o0OoOo0oO0oO0o(String[] strArr) {
        try {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29583, new byte[]{-45, -23, -23, -81, 116, -109, -70, 4, -35, 116, 110, -3, 55, 58, 27, -62, -115, -23}) + com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(strArr[0] + strArr[strArr.length - 1]);
        } catch (Exception unused) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13010), new byte[0]);
        }
    }

    public static String O0OoO0OoOoOo0oO0oO() throws SocketException {
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address) && !inetAddressNextElement.isLinkLocalAddress()) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11189, new byte[0]);
    }

    public static String O0o0oOoOo0oOoO0o0O() {
        try {
            int ipAddress = ((WifiManager) AwInit.context().getApplicationContext().getSystemService(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 15259, new byte[]{99, -76, -79, -120, 88, -106, -84, 17}))).getConnectionInfo().getIpAddress();
            return ipAddress != 0 ? Formatter.formatIpAddress(ipAddress) : O0OoO0OoOoOo0oO0oO();
        } catch (Exception unused) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18931), new byte[0]);
        }
    }

    public static String O0oOoOoO0O0O0O0o0O() {
        ThreadPoolExecutor threadPoolExecutor = AwInit.O0o0oOoOo0oOoO0o0O;
        if (threadPoolExecutor == null) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21534), new byte[]{-21, 78, 1, 101, -33, 65, -57, 36, -17, 6, -9, -106, -13, 34, -27, 73, -11, 82, -34, -94});
        }
        int poolSize = threadPoolExecutor.getPoolSize();
        int activeCount = threadPoolExecutor.getActiveCount();
        return String.format(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9471, new byte[]{-100, 121, -111, 103, -79, -100, -93, 43, 60, 48, -67, -107, -71, 33, -90, 90, -61, 23, -61, 15, -61, 78, -61, 6, -61, 10, -82, 17, -111, -126, -115, 7, -61, 23, -61, 15, -61, 78, -61, 6, -61, 10, -71, 80, 86, -40, -61, 23, -61, 15, -61, 78, -61, 6, -61, 10, 85, 53, -111, 61, -61, 23, -61, 15, -61, 78}), Integer.valueOf(poolSize), Integer.valueOf(activeCount), Integer.valueOf(poolSize - activeCount), Integer.valueOf(threadPoolExecutor.getQueue().size()));
    }

    public static String[] o0OoO0oO0oOoO0O0oO(JSONArray jSONArray) {
        try {
            String[] strArr = new String[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                strArr[i] = jSONArray.getString(i);
            }
            return strArr;
        } catch (JSONException unused) {
            return new String[0];
        }
    }

    public static String o0o0o0oOoO0oOo0OoO(String[] strArr) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        String str;
        String strO0o0oO0o0O0O0OoOo0;
        SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3882), new byte[]{-14, -7, -7, 46, -13, -16, -46, 81, -64, -31, -96, -63, -96, -49, -96, -61}).concat(O0oOoOoO0O0O0O0o0O()));
        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2172, new byte[0]);
        try {
            strO0o0oO0o0O0O0OoOo02 = O0O0o0OoOo0oO0oO0o(strArr);
            String strOoO0O0OoOo0oOoO0Oo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(strO0o0oO0o0O0O0OoOo02);
            if (!TextUtils.isEmpty(strOoO0O0OoOo0oOoO0Oo)) {
                return strOoO0O0OoOo0oOoO0Oo;
            }
        } catch (Exception unused) {
        }
        if (o0OoO0oO0oOoO0O0oO == null) {
            synchronized (oOo0Oo0oO0Oo0O0Oo0.class) {
                try {
                    if (o0OoO0oO0oOoO0O0oO == null) {
                        o0OoO0oO0oOoO0O0oO = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0o0o0O0O0OoO0oOo0();
                    }
                } finally {
                }
            }
        }
        if (strArr.length == 0) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12279), new byte[0]);
        }
        int i = 1;
        if (strArr.length == 1) {
            return strArr[0];
        }
        final HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11357), new byte[]{105, -126, 105, -91, 105, -80, 105, -90, 105, -2, 105, -109, 105, -74, 105, -75, 105, -79, 105, -86}), com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9822), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(111, "\ued2a\uf6dc笣㷅麺켇\ue7d4\uf3f5律糘㹋鼝侶➘鎎증撝눓\ud949\uecec\uf66fﭩﷇﻩ罕㾂鿷俜\ua7cd叛ꦪ咗ꨑ唉⪫镴쪇\ue52b\uf29f怒ﲃ繵㽫ῥྺ螉쎗\ue1ae\uf099\uf81cﱴ繶뽻\udfa8濶럒寇귖囏ꭈ햟櫷딤嫿괏因⬚閇쫵攆㋜餱쳈晶덬\ud9f0沩똎\udb5d\uedb0盬㬥ᷛຫ܃菛䆾\u20c2၇ࠉ萫술愷キ顱찎\ue620猨맗\udca3渇㝑鯪춥曉㍆ᦊ賫䙀ꌄ톭")));
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        final CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        for (final String str2 : strArr) {
            AwInit.O0o0oOoOo0oOoO0o0O.submit(new Runnable() { // from class: com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.o0OoO0oO0oOoO0O0oO
                @Override // java.lang.Runnable
                public final void run() {
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    String str3 = str2;
                    HashMap map2 = map;
                    CopyOnWriteArrayList copyOnWriteArrayList3 = copyOnWriteArrayList;
                    AtomicReference atomicReference2 = atomicReference;
                    CountDownLatch countDownLatch2 = countDownLatch;
                    CopyOnWriteArrayList copyOnWriteArrayList4 = copyOnWriteArrayList2;
                    if (atomicBoolean2.get()) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Response response = null;
                    try {
                        Call callNewCall = oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO.newCall(new Request.Builder().url(str3).head().headers(Headers.of(map2)).build());
                        copyOnWriteArrayList3.add(callNewCall);
                        if (atomicBoolean2.get()) {
                            callNewCall.cancel();
                            return;
                        }
                        Response responseExecute = callNewCall.execute();
                        int iCode = responseExecute.code();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (iCode < 200 || iCode >= 300) {
                            copyOnWriteArrayList4.add(new AbstractMap.SimpleEntry(str3, Long.valueOf(jCurrentTimeMillis2)));
                        } else if (atomicBoolean2.compareAndSet(false, true)) {
                            atomicReference2.set(str3);
                            countDownLatch2.countDown();
                            Iterator it = copyOnWriteArrayList3.iterator();
                            while (it.hasNext()) {
                                Call call = (Call) it.next();
                                if (call != callNewCall) {
                                    call.cancel();
                                }
                            }
                        }
                        responseExecute.close();
                    } catch (Exception unused2) {
                        if (0 != 0) {
                            response.close();
                        }
                    } catch (Throwable th) {
                        if (0 != 0) {
                            response.close();
                        }
                        throw th;
                    }
                }
            });
        }
        try {
            try {
                SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26984, new byte[]{-27, 105, -29, -93, -63, 34, -27, -17, -60, -66, -35, -16, -70, 79, -70, 67, -70, 65}) + O0oOoOoO0O0O0O0o0O());
                boolean zAwait = countDownLatch.await(3L, TimeUnit.SECONDS);
                String str3 = (String) atomicReference.get();
                if (zAwait && str3 != null) {
                    oO0o0O0O0o0o0oOo0o(strO0o0oO0o0O0O0OoOo02, str3);
                    SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16197, new byte[]{-55, 30, -64, 114, -50, -64, 36, -21, -9, 43, -57, 114, 83, -85, -3, 97, -11, -96, -62, -94, -40, -95, -84, -121, -84, -118, -84, -121}).concat(O0oOoOoO0O0O0O0o0O()));
                    atomicBoolean.set(true);
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        Call call = (Call) it.next();
                        if (!call.isCanceled()) {
                            call.cancel();
                        }
                    }
                    copyOnWriteArrayList.clear();
                    SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31099), new byte[]{4, 17, 30, 18, 49, -104, 1, -63, 106, 52, 106, 57, 106, 52}).concat(O0oOoOoO0O0O0O0o0O()));
                    return str3;
                }
                if (copyOnWriteArrayList2.isEmpty()) {
                    str = strArr[new Random().nextInt(strArr.length)];
                    oO0o0O0O0o0o0oOo0o(strO0o0oO0o0O0O0OoOo02, str);
                    SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8201, new byte[]{78, 108, 71, 0, 73, -78, -93, -103, 112, 89, 64, 0, -44, -39, 122, 19, 114, -46, 69, -48, 95, -45, 43, -11, 43, -8, 43, -11}).concat(O0oOoOoO0O0O0O0o0O()));
                    atomicBoolean.set(true);
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        Call call2 = (Call) it2.next();
                        if (!call2.isCanceled()) {
                            call2.cancel();
                        }
                    }
                    copyOnWriteArrayList.clear();
                    strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21652, new byte[]{17, -21, 11, -23, 36, 96, 20, 56, 127, -54, 127, -58, 127, -56});
                } else {
                    ArrayList arrayList = new ArrayList(copyOnWriteArrayList2);
                    Collections.sort(arrayList, new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.oO0o0O0O0o0o0oOo0o(i));
                    Map.Entry entry = (Map.Entry) arrayList.get(0);
                    oO0o0O0O0o0o0oOo0o(strO0o0oO0o0O0O0OoOo02, (String) entry.getKey());
                    str = (String) entry.getKey();
                    SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19045, new byte[]{-26, -101, -17, -10, -31, 71, 11, 109, -40, -86, -24, -14, 124, 40, -46, -29, -38, 45, -19, 46, -9, 46, -125, 9, -125, 3, -125, 15}).concat(O0oOoOoO0O0O0O0o0O()));
                    atomicBoolean.set(true);
                    Iterator it3 = copyOnWriteArrayList.iterator();
                    while (it3.hasNext()) {
                        Call call3 = (Call) it3.next();
                        if (!call3.isCanceled()) {
                            call3.cancel();
                        }
                    }
                    copyOnWriteArrayList.clear();
                    strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20808), new byte[]{76, 51, 86, 49, 121, -72, 73, -32, 34, 18, 34, 30, 34, 16});
                }
                SpiderDebug.log(strO0o0oO0o0O0O0OoOo0.concat(O0oOoOoO0O0O0O0o0O()));
                return str;
            } catch (Exception unused2) {
                String str4 = strArr[new Random().nextInt(strArr.length)];
                oO0o0O0O0o0o0oOo0o(strO0o0oO0o0O0O0OoOo02, str4);
                SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22995, new byte[]{-125, 69, -118, 41, -124, -101, 110, -80, -67, 112, -115, 41, 25, -16, -73, 58, -65, -5, -120, -7, -110, -6, -26, -36, -26, -47, -26, -36}).concat(O0oOoOoO0O0O0O0o0O()));
                atomicBoolean.set(true);
                Iterator it4 = copyOnWriteArrayList.iterator();
                while (it4.hasNext()) {
                    Call call4 = (Call) it4.next();
                    if (!call4.isCanceled()) {
                        call4.cancel();
                    }
                }
                copyOnWriteArrayList.clear();
                SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7680, new byte[]{105, -91, 115, -90, 92, 44, 108, 117, 7, -128, 7, -115, 7, -128}).concat(O0oOoOoO0O0O0O0o0O()));
                return str4;
            }
        } catch (Throwable th) {
            SpiderDebug.log(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10563, new byte[]{87, 4, 117, -117, 110, -56, -114, 27, 88, -89, -22, 64, -65, -58, -15, -93, -119, 53, -122, 28, 0, 10, 58, 38, -99, 46, -50, -95}).concat(O0oOoOoO0O0O0O0o0O()));
            atomicBoolean.set(true);
            Iterator it5 = copyOnWriteArrayList.iterator();
            while (it5.hasNext()) {
                Call call5 = (Call) it5.next();
                if (!call5.isCanceled()) {
                    call5.cancel();
                }
            }
            copyOnWriteArrayList.clear();
            SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18687, new byte[]{-37, -72, -63, -70, -18, 51, -34, 107, -75, -103, -75, -107, -75, -101}).concat(O0oOoOoO0O0O0O0o0O()));
            throw th;
        }
    }

    public static void oO0o0O0O0o0o0oOo0o(String str, String str2) {
        if (str.isEmpty() || str2 == null || str2.isEmpty()) {
            return;
        }
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0o0o0OoOo0oO0o0O(str, str2, 1800000L);
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String str) {
        try {
            byte[] bArrBytes = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0O0Oo0oO0o0o0oOoO(str).body().bytes();
            if (bArrBytes.length == 0) {
                return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10914), new byte[0]);
            }
            return bArrBytes[0] == 123 ? new String(bArrBytes, StandardCharsets.UTF_8) : oO0O0O0O0oOoO0O0Oo.o0OoO0o0Oo0o0o0OoO(bArrBytes);
        } catch (IOException unused) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26685), new byte[0]);
        }
    }
}
