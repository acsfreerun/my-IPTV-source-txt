package com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0;

import android.os.Build;
import android.text.TextUtils;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import okhttp3.Response;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oOoO0O0O0o0oOoOoO0 {
    public static volatile boolean O0OoO0OoOoOo0oO0oO;
    public volatile Process o0OoO0oO0oOoO0O0oO;
    public static final oOoO0O0O0o0oOoOoO0 oOo0Oo0oO0Oo0O0Oo0 = new oOoO0O0O0o0oOoOoO0();
    public static final String O0o0oOoOo0oOoO0o0O = new File(AwInit.context().getFilesDir(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-60), new byte[]{33, 88, 16, -30, -120, 35, -60, 65, -30, 119, 113, 102, 56, -86, -100, 46, 78, 78, 39, 119})).getAbsolutePath();

    public static void O0OoO0OoOoOo0oO0oO(String str) throws IOException {
        try {
            FileWriter fileWriter = new FileWriter(O0o0oOoOo0oOoO0o0O, true);
            try {
                fileWriter.write(str.concat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16235), new byte[]{22, -51})));
                fileWriter.close();
            } finally {
            }
        } catch (Exception unused) {
        }
    }

    public static boolean O0oOo0OoOo0o0o0o0o() {
        return AwInit.getTargetSdkVersion() >= 29;
    }

    public static void O0oOoOoO0O0O0O0o0O(File file, File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean OoO0oOoO0O0Oo0oO0o(int i) {
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27764, new byte[]{-121, 78, -121, 76, -121, 74, -121, 82, -121, 75, -121, 84, -121, 73, -121, 86, -121, 70}), i), 1000);
                socket.close();
                return true;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static StringBuilder o0O0oO0O0oO0O0o0Oo(Process process, String str, StringBuilder sb) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb2;
                }
                sb2.append(line);
                sb2.append('\n');
                if (!line.contains(str)) {
                    if (!line.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7806), new byte[]{25, -63, 25, -38, 25, -41, 25, -62, 25, -49, 25, -60}))) {
                        if (!line.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3616), new byte[]{-41, -52, -41, -58, -41, -52, -41, -64, -41, -52, -41, -38, -41, -36, -41, -36, -41, -48, -41, -46, -41, -49}))) {
                            if (!line.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31987), new byte[]{-42, 118, -21, 121, -11, -8, 122, -89, -67, 15, 94, -111, 47, 43, -105, -59, -53, -79, -27, -123, -14, -108, -7, 22}))) {
                                if (!line.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29851, new byte[]{65, -46, 65, -59, 65, -64, 65, -63, 65, -54, 65, -55, 65, -41}))) {
                                    if (!line.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23678, new byte[]{-93, 119, -93, 117, -93, 116, -93, 125, -93, 101, -93, 98, -93, 114, -93, 113, -93, 120, -93, 38}))) {
                                        if (line.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12763), new byte[]{120, 74, 120, 75, 120, 72, 120, 73, 120, 77, 120, 95}))) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                sb.append(line);
                sb.append('\n');
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static String o0OoO0o0Oo0o0o0OoO(int i, String str, String str2) {
        if (i > 1) {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13876), new byte[]{-73, -74, -73, -79, -73, -81}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str));
                if (!str2.isEmpty()) {
                    linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6584, new byte[]{-47, -125, -24, -111, 116, 6, -70, 91}), str2);
                }
                linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19120), new byte[]{-13, -46, -13, -50, -13, -44, -13, -61, -13, -57, -13, -62}), i + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3943, new byte[0]));
                linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27414), new byte[]{-68, 98, -68, 116, -68, 127, -68, 124, -68, 98, -68, 112}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 882, new byte[]{-2, -100, -2, -102, -2, -99, -2, -115}));
                return o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15908, new byte[]{117, -5, 117, -8, 117, -26, 117, -16, 117, -10}), linkedHashMap);
            } catch (Exception unused) {
            }
        }
        return str;
    }

    public static void o0OoO0oO0oOoO0O0oO(LinkedHashMap linkedHashMap) {
        String strOo0Oo0o0oOoO0O0o0o = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25136, new byte[]{27, 0, 27, 28, 27, 28, 27, 24, 27, 82, 27, 71, 27, 71, 27, 89, 27, 90, 27, 95, 27, 70, 27, 88, 27, 70, 27, 88, 27, 70, 27, 89, 27, 82}) + oOoO0O0O0o0oOoOoO0() + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4562), new byte[]{84, 65, 84, 10, 84, 15, 84, 0, 84, 3, 84, 27}), linkedHashMap, null);
        StringBuilder sb = new StringBuilder();
        sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12052, new byte[]{-113, 39, 123, -10, 80, 86, 90, 14, -5, -121}));
        sb.append(strOo0Oo0o0oOoO0O0o0o);
        SpiderDebug.log(sb.toString());
    }

    public static String o0OoOoOo0O0OoOoOo0(String str, Map map) {
        StringBuilder sb = new StringBuilder();
        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3593, new byte[]{-21, 87, 117, -21, -70, -69, -35, 23, -18, -119, 119, 118, 59, -125, -99, -25, -50, -39, -25, 66, -13, -108, 121, -19, -68, -64, -34, 71, -17, 21, -9, -84, -5, -12}));
        sb.append(oOoO0O0O0o0oOoOoO0());
        sb.append('/');
        sb.append(str);
        if (map == null || map.isEmpty()) {
            return sb.toString();
        }
        sb.append('?');
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            if (str2 != null && !str2.trim().isEmpty()) {
                StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str2);
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6924, new byte[]{26, -101}));
                sbOO0oO0oOo0oO0oO0Oo.append((String) entry.getValue());
                arrayList.add(sbOO0oO0oOo0oO0oO0Oo.toString());
            }
        }
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13951, new byte[]{1, 26});
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb2.append((CharSequence) strOO0o0O0O0o0o0oOo0o);
            }
        }
        sb.append(sb2.toString());
        return sb.toString();
    }

    public static File o0o0o0OoOo0o0oO0oO() {
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23054, new byte[0]));
    }

    public static String o0o0o0oOoO0oOo0OoO(File file, String str) {
        SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3761), new byte[]{-109, 57, -109, 16, -109, 49, -109, 28, -109, 20, -109, 26, -109, 31, -109, 28, -109, 4, -109, 87, -109, 16, -109, 26, -109, 5, -109, 29, -109, 28, -109, 30, -109, 15, -109, 11, -109, 46, -109, 4, -109, 4, -109, 10, -109, 26, -109, 16, -109, 92, -109, 71}).concat(str));
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        String parent = file.getParent();
        StringBuilder sb = new StringBuilder();
        sb.append(file.getName());
        File file2 = new File(parent, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-126, -98, -63, 44, -32, -63, -16, 38}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2846), sb));
        try {
            String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 500, new byte[]{17, -101, 8, -108, -124, 22, 66, 75, -95, 49, 80, -49, 40, 32, 20, 70, 10, 127, -123, 124});
            StringBuilder sb2 = new StringBuilder(125);
            sb2.append("㸛㸸㸮㸼㸾㸿㸱㹾㹫㹱㹬㹽㹲㸌㸱㸷㸢㸨㸳㸶㹢㸍㸔㹡㹿㹿㹢㹽㹱㹫㸟㸠㸘㹁㹀㹎㹒㸋㹆㹅㹗㹟㸽㸍㸊㸗㸝㸮㸃㸅㸯㸌㸖㹌㹕㹒㹙㹁㹟㹛㹊㹃㸣㸡㹂㹚㹘㸹㸲㹿㹹㹺㹻㸿㹛㹸㹹㹰㹷㸰㸦㹄㹬㹷㹭㹮㹥㸮㸿㸻㸴㸣㸺㸥㸸㸧㸆㸗㹧㹔㹔㹒㹂㹘㸑㸊㸏㸊㸔㸈㸎㸙㹣㹃㹃㸊㸓㸗㸘㸏㸞㸁㸜㸃㸚");
            Response responseO0OoO0oO0oO0o0o0o0 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(str, Collections.singletonMap(strOO0o0O0O0o0o0oOo0o, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28045, sb2.toString())));
            if (!responseO0OoO0oO0oO0o0o0o0.isSuccessful()) {
                file2.delete();
                return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31079), new byte[0]);
            }
            if (responseO0OoO0oO0oO0o0o0o0.body() != null && oO0OoOoO0o0Oo0Oo0o(responseO0OoO0oO0oO0o0o0o0.body().byteStream(), file2)) {
                if (file.exists()) {
                    file.delete();
                }
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5172, new byte[]{101, -25, 101, -17, 3, 116, 0, 48, 7, -112, 55, 31}));
                if (file2.renameTo(file)) {
                    return file.getAbsolutePath();
                }
                return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26364, new byte[0]);
            }
            file2.delete();
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10565), new byte[0]);
        } catch (Exception e) {
            SpiderDebug.log(e);
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9237, new byte[]{98, 124, 49, 98, -2, 114, -87, -13, -65, 16, -2, 53}));
            file2.delete();
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17272), new byte[0]);
        }
    }

    public static String o0o0oO0o0O0O0OoOo0() {
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15804, new byte[]{70, 100, 70, 99, 70, 127, 70, 115, 70, 117, 70, 126, 70, 63}).concat(oOo0Oo0oO0Oo0O0Oo0());
    }

    public static String oO0O0O0O0oOoO0O0Oo(int i, String str) {
        return o0OoO0o0Oo0o0o0OoO(i, str, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13039), new byte[0]));
    }

    public static boolean oO0OoOoO0o0Oo0Oo0o(InputStream inputStream, File file) throws IOException {
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = gZIPInputStream.read(bArr);
                        if (i == -1) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            gZIPInputStream.close();
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            SpiderDebug.log(e);
            return false;
        }
    }

    public static String oO0o0O0O0o0o0oOo0o(File file) throws IOException {
        if (!file.isFile()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10431, new byte[]{78, 15, 39, 101, 19, -91}));
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i);
                }
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(String.format(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3619, new byte[]{-63, 15, 96, -91, 48, 120, -104, 93}), Byte.valueOf(b)));
                }
                SpiderDebug.log(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12274, new byte[]{-128, -92, 64, 30, 32, 117, 16, 125, 8, 96, 4, 102, 2, 100, -127, 100, -64, -14, 96, 96, 48, 109, -104, 116, 76, 61, -90, 62, -45, 34}) + ((Object) sb));
                String lowerCase = sb.toString().toLowerCase();
                fileInputStream.close();
                return lowerCase;
            } finally {
            }
        } catch (Exception e) {
            SpiderDebug.log(e);
            return null;
        }
    }

    public static File oO0o0o0O0O0oOoOo0o(String str) {
        try {
            File file = new File(str);
            if (file.isFile() && file.length() > 0) {
                File[] fileArrListFiles = o0o0o0OoOo0o0oO0oO().listFiles(new oO0o0O0O0o0o0oOo0o());
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            file2.delete();
                        }
                    }
                }
                File file3 = new File(o0o0o0OoOo0o0oO0oO(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25158, new byte[]{-110, 90, 73, 74, 36, -21, -110, 39, 73, 67, -92, -10, -46, 38, 105, 9, 52, -2, 26, 38, 13, 69, 6, -10, 3, 100}) + com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(6));
                O0oOoOoO0O0O0O0o0O(file, file3);
                file3.setWritable(false, false);
                file3.setReadable(true, false);
                return file3;
            }
            return null;
        } catch (Exception e) {
            SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26009), new byte[]{-78, -65, -78, -67, -78, -86, -78, -65, -78, -82, -78, -67, -78, -86, -78, -125, -78, -96, -78, -82, -78, -85, -78, -119, -78, -90, -78, -93, -78, -86, -78, -17, -78, -87, -78, -82, -78, -90, -78, -93, -78, -86, -78, -85}) + e);
            return null;
        }
    }

    public static String oOo0Oo0oO0Oo0O0Oo0() throws IOException {
        String strO0o0oO0o0O0O0OoOo0;
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12972), new byte[]{-88, 32, 84, 70, -86, 58, -43, 122, -22, -9, 117, 45, 58, -59, 29, 37, 14, -53, 7, 32, -125, -124, 65, -74, 32, -102, 16, 0, -120, 20, 68, 124, -94, 108, 81, 110});
        try {
            Process processExec = Runtime.getRuntime().exec(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7387), new byte[]{79, 24, 79, 26, 79, 11, 79, 15, 79, 13, 79, 16, 79, 15, 79, 95}).concat(strOO0o0O0O0o0o0oOo0o));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            String line = bufferedReader.readLine();
            bufferedReader.close();
            processExec.destroy();
            if (line == null) {
                strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13814), new byte[0]);
            } else {
                strO0o0oO0o0O0O0OoOo0 = line.trim();
            }
        } catch (Exception unused) {
            strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2013, new byte[0]);
        }
        if (TextUtils.isEmpty(strO0o0oO0o0O0O0OoOo0)) {
            strO0o0oO0o0O0O0OoOo0 = Build.CPU_ABI;
        }
        String str = Build.CPU_ABI;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7547), new byte[]{20, -21, 20, -86, 20, -89, 20, -49, 20, -95, 20, -94}).equals(strO0o0oO0o0O0O0OoOo0)) {
            if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3153, new byte[]{-78, 112, -39, 122, -20, -23, -10, 116, 123, 21, 61, -67, 30, -66, -113, 92, 71, -45}).equals(str)) {
                return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20437), new byte[]{26, -32, 26, -95, 26, -84, 26, -60, 26, -86, 26, -87});
            }
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29073), new byte[]{-78, -12, 89, 126, -84, -107});
        }
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12653), new byte[]{20, -91, 20, -28, 20, -23}).equals(strO0o0oO0o0O0O0OoOo0)) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7635), new byte[]{94, 13, 94, 77, 94, 67});
        }
        if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26535), new byte[]{-52, -108, -52, -121, -52, -104, -52, -61, -52, -63, -52, -40, -52, -125, -52, -51, -52, -108}).equals(str)) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25445), new byte[]{76, 72, 76, 6});
        }
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32168, new byte[]{52, -71, 52, -8});
    }

    public static String oOoO0O0O0o0oOoOoO0() {
        return O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O().O0O0o0OoOo0oO0oO0o();
    }

    public final synchronized String O0O0o0OoOo0oO0oO0o() {
        try {
            File fileO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(o0o0oO0o0O0O0OoOo0());
            String strOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0();
            SpiderDebug.log(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9926, new byte[]{-80, 17, -40, 90, 108, 117, 54, 64, 27, 102, 13, -18, -122, -92, -61, 90}).concat(oOo0Oo0oO0Oo0O0Oo0()));
            String str = oO0Oo0o0oO0o0Oo0Oo.o0OoO0oO0oOoO0O0oO;
            String strO0O0o0OoOo0oO0oO0o = oO0Oo0o0oO0o0Oo0Oo.O0O0o0OoOo0oO0oO0o(str, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30827), new byte[]{81, 36, 81, 44, 81, 126}), strOOo0Oo0oO0Oo0O0Oo0);
            if (fileO0o0oOoOo0oOoO0o0O.exists() && fileO0o0oOoOo0oOoO0o0O.isFile() && fileO0o0oOoOo0oOoO0o0O.length() > 0 && !strO0O0o0OoOo0oO0oO0o.isEmpty() && Objects.equals(oO0o0O0O0o0o0oOo0o(fileO0o0oOoOo0oOoO0o0O), strO0O0o0OoOo0oO0oO0o.toLowerCase())) {
                return fileO0o0oOoOo0oOoO0o0O.getAbsolutePath();
            }
            String strO0O0o0OoOo0oO0oO0o2 = oO0Oo0o0oO0o0Oo0Oo.O0O0o0OoOo0oO0oO0o(str, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13982), new byte[]{-21, 8, -21, 3, -21, 27, -21, 2}), strOOo0Oo0oO0Oo0O0Oo0);
            if (!strO0O0o0OoOo0oO0oO0o2.trim().isEmpty()) {
                return o0o0o0oOoO0oOo0OoO(fileO0o0oOoOo0oOoO0o0O, strO0O0o0OoOo0oO0oO0o2);
            }
            SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4369, new byte[]{48, -89, 48, -114, 48, -81, 48, -126, 48, -118, 48, -124, 48, -127, 48, -126, 48, -102, 48, -55, 48, -113, 48, -123, 48, -97, 48, -104, 48, -100, 48, -118, 48, -78, 48, -104, 48, -100, 48, -110, 48, -122, 48, -116, 48, -42, 48, -111, 48, -103, 48, -112, 48, -106, 48, -98, 48, -104, 48, -57, 48, -34, 48, -101, 48, -81, 48, -74, 48, -84, 48, -81, 48, -85, 48, -92, 48, -94, 48, -25, 48, -67, 48, -69, 48, -90, 48, -21, 48, -91, 48, -66, 48, -18, 48, -86, 48, -67, 48, -95, 48, -90, 48, -86}));
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10085, new byte[0]);
        } catch (Exception e) {
            SpiderDebug.log(e);
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10620, new byte[0]);
        }
    }

    public final void O0o0oOoOo0oOoO0o0O(Process process, String str) {
        new Thread(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0OoO0oO0oOoO0O0oO(this, process.getInputStream(), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3460, new byte[]{28, 112, 28, 119, 28, 103, 28, 108, 28, 118, 28, 119}), str)).start();
        new Thread(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0OoO0oO0oOoO0O0oO(this, process.getErrorStream(), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5176), new byte[]{-121, -65, -121, -71, -121, -86, -121, -86, -121, -70, -121, -69}), str)).start();
    }

    public final synchronized void o0Oo0o0O0o0o0o0O0o() {
        Process process;
        try {
            try {
                try {
                    if (!O0oOo0OoOo0o0o0o0o()) {
                        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOoO0O0O0o0oOoOoO0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28986, new byte[]{28, 47, 28, 45, 28, 40, 28, 40, 28, 37, 28, 40, 28, 40, 28, 100, 28, 105, 28, 125, 28, 100}).concat(o0o0oO0o0O0O0OoOo0()));
                    }
                } catch (Exception e) {
                    SpiderDebug.log(e);
                    if (this.o0OoO0oO0oOoO0O0oO != null) {
                        process = this.o0OoO0oO0oOoO0O0oO;
                    }
                }
            } catch (Exception unused) {
            }
            if (this.o0OoO0oO0oOoO0O0oO != null) {
                process = this.o0OoO0oO0oOoO0O0oO;
                process.destroy();
                this.o0OoO0oO0oOoO0O0oO = null;
            }
        } catch (Throwable th) {
            if (this.o0OoO0oO0oOoO0O0oO != null) {
                try {
                    this.o0OoO0oO0oOoO0O0oO.destroy();
                } catch (Exception unused2) {
                }
                this.o0OoO0oO0oOoO0O0oO = null;
            }
            throw th;
        }
    }
}
