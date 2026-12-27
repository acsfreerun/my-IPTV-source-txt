package com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.crawler.Spider;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.OoO0oO0O0oO0O0oO0o;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0Oo0oO0o0oO0OoO0o;
import com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.OoO0oOoO0O0Oo0oO0o;
import com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0o0o0OoOo0o0oO0oO;
import com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0o0O0O0oOoOo0o;
import com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Dns;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0O0o0OoOo0oO0oO0o implements com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO, o0O0oO0O0oO0O0o0Oo {
    public Object o0OoO0oO0oOoO0O0oO;

    public O0O0o0OoOo0oO0oO0o(int i) {
        switch (i) {
            case 5:
                this.o0OoO0oO0oOoO0O0oO = new ArrayList();
                break;
            default:
                this.o0OoO0oO0oOoO0O0oO = new LinkedHashMap();
                break;
        }
    }

    public static com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O O0O0o0Oo0oOoO0oOoO(String str, String str2, Map map) {
        RequestBody requestBodyBuild;
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3530), new byte[]{120, 30, 120, 1, 120, 29, 120, 26});
        Request.Builder builder = new Request.Builder();
        strOO0o0o0O0O0oOoOo0o.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21001), new byte[]{-65, 56, -65, 59, -65, 41}));
        if (strOO0o0o0O0O0oOoOo0o.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1752), new byte[]{78, 8, -89, 99, -45, -59, -23, -97}))) {
            if (TextUtils.isEmpty(str2)) {
                requestBodyBuild = new FormBody.Builder().build();
            } else {
                String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10780), new byte[]{-5, -78, -5, -93, -5, -93, -5, -65, -5, -70, -5, -80, -5, -78, -5, -89, -5, -70, -5, -68, -5, -67, -5, -4, -5, -71, -5, -96, -5, -68, -5, -67, -5, -24, -5, -13, -5, -80, -5, -69, -5, -78, -5, -95, -5, -96, -5, -74, -5, -89, -5, -18, -5, -90, -5, -89, -5, -75, -5, -2, -5, -21});
                if (map != null) {
                    if (map.containsKey(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17834, new byte[]{-19, -26, -10, -67, 123, 7, -67, -64, 94, -65, -81, 3, 87, -62, 43, -10, 21, -71, 10, -113, 5, 11, -126, -40}))) {
                        strOO0o0o0O0O0oOoOo0o2 = (String) map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4350), new byte[]{13, 3, 13, 47, 13, 46, 13, 52, 13, 37, 13, 46, 13, 52, 13, 109, 13, 20, 13, 57, 13, 48, 13, 37}));
                    }
                }
                requestBodyBuild = RequestBody.create(MediaType.get(strOO0o0o0O0O0oOoOo0o2), str2);
            }
            builder.post(requestBodyBuild);
        }
        if (map != null) {
            for (String str3 : map.keySet()) {
                builder.addHeader(str3, (String) map.get(str3));
            }
        }
        try {
            Response responseExecute = OoO0oO0O0oO0O0oO0o().newCall(builder.url(str).build()).execute();
            return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O(responseExecute.code(), responseExecute.body().string(), responseExecute.headers().toMultimap());
        } catch (IOException unused) {
            return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O();
        }
    }

    public static com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O O0O0o0oOo0oOo0O0Oo(String str, String str2, Map map) {
        return new com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-885), new byte[]{12, -66, 12, -95, 12, -67, 12, -70}), str, str2, null, map).o0OoOo0O0o0OoOoOoO(OoO0oO0O0oO0O0oO0o());
    }

    public static Response O0OoO0oO0oO0o0o0o0(String str, Map map) {
        return OoO0oO0O0oO0O0oO0o().newCall(new Request.Builder().url(str).headers(Headers.of(map)).build()).execute();
    }

    public static String O0oOo0OoO0oOo0oOo0(Map map) {
        if (map == null) {
            return null;
        }
        if (map.containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16398), new byte[]{-89, 50, -89, 48, -89, 63, -89, 60, -89, 46, -89, 50, -89, 55, -89, 55}))) {
            List list = (List) map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30936, new byte[]{-47, -39, -47, -38, -47, -42, -47, -44, -47, -63, -47, -36, -47, -38, -47, -37}));
            Objects.requireNonNull(list);
            return (String) list.get(0);
        }
        if (!map.containsKey(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2723, new byte[]{85, 102, 85, 69, 85, 73, 85, 75, 85, 94, 85, 67, 85, 69, 85, 68}))) {
            return null;
        }
        List list2 = (List) map.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13660, new byte[]{-93, -30, -47, -72, 104, -120, -76, 20, -38, 78, 109, 116, -74, -31, 91, 41}));
        Objects.requireNonNull(list2);
        return (String) list2.get(0);
    }

    public static String[] Oo0O0O0oOo0O0OoO0o(String str) {
        if (str == null) {
            return new String[]{com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28850, new byte[0]), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16472), new byte[0])};
        }
        int iIndexOf = str.indexOf(64);
        if (iIndexOf != -1) {
            return new String[]{str.substring(0, iIndexOf), str.substring(iIndexOf + 1)};
        }
        return new String[]{com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22723, new byte[0]), str};
    }

    public static com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo Oo0O0o0oO0o0oOoOo0(ArrayList arrayList) {
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int i = 0;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0(0);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.oOo0Oo0oO0Oo0O0Oo0) obj;
            oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO(ooo0oo0oo0oo0o0oo0.o0o0o0oOoO0oOo0OoO, ooo0oo0oo0oo0o0oo0.O0o0oOoOo0oOoO0o0O);
        }
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0();
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0);
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO);
        return oo0o0o0o0oooo0o0oo;
    }

    public static String Oo0Oo0o0O0Oo0O0O0o(HashMap map) {
        if (map.isEmpty()) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22647), new byte[0]);
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14624, new byte[]{-39, -70}));
            }
            sb.append((String) entry.getKey());
            sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24193, new byte[]{95, -46}));
            sb.append((String) entry.getValue());
        }
        return sb.toString();
    }

    public static String Oo0Oo0o0oOoO0O0o0o(String str, Map map, Map map2) {
        com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O;
        RequestBody requestBodyBuild;
        if (!str.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23261), new byte[]{5, -99, 5, -127, 5, -127, 5, -123}))) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 208, new byte[0]);
        }
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16994, new byte[]{-90, 1, -45, 102, 105, -59});
        Request.Builder builder = new Request.Builder();
        if (strOO0o0O0O0o0o0oOo0o.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21001), new byte[]{-65, 56, -65, 59, -65, 41})) && map != null) {
            if (!str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19122), new byte[]{-43, -56}))) {
                str = str.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9756), new byte[]{-9, -12}));
            }
            if (str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8604, new byte[]{26, 42}))) {
                if (!str.endsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31533, new byte[]{56, 97}))) {
                    str = str.concat(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23315, new byte[]{91, -63}));
                }
            }
            for (String str2 : map.keySet()) {
                StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str2);
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23022), new byte[]{126, -80}));
                sbOO0oO0oOo0oO0oO0Oo.append((String) map.get(str2));
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30602), new byte[]{-104, -109}));
                str = str.concat(sbOO0oO0oOo0oO0oO0Oo.toString());
            }
            str = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.OoOo0Oo0Oo0o0o0Oo0(str);
        }
        if (strOO0o0O0O0o0o0oOo0o.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1752), new byte[]{78, 8, -89, 99, -45, -59, -23, -97}))) {
            if (TextUtils.isEmpty(null)) {
                FormBody.Builder builder2 = new FormBody.Builder();
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        builder2.add(str3, (String) map.get(str3));
                    }
                }
                requestBodyBuild = builder2.build();
            } else {
                String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10780), new byte[]{-5, -78, -5, -93, -5, -93, -5, -65, -5, -70, -5, -80, -5, -78, -5, -89, -5, -70, -5, -68, -5, -67, -5, -4, -5, -71, -5, -96, -5, -68, -5, -67, -5, -24, -5, -13, -5, -80, -5, -69, -5, -78, -5, -95, -5, -96, -5, -74, -5, -89, -5, -18, -5, -90, -5, -89, -5, -75, -5, -2, -5, -21});
                if (map2 != null) {
                    if (map2.containsKey(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17834, new byte[]{-19, -26, -10, -67, 123, 7, -67, -64, 94, -65, -81, 3, 87, -62, 43, -10, 21, -71, 10, -113, 5, 11, -126, -40}))) {
                        strOO0o0o0O0O0oOoOo0o = (String) map2.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4350), new byte[]{13, 3, 13, 47, 13, 46, 13, 52, 13, 37, 13, 46, 13, 52, 13, 109, 13, 20, 13, 57, 13, 48, 13, 37}));
                    }
                }
                requestBodyBuild = RequestBody.create(MediaType.get(strOO0o0o0O0O0oOoOo0o), (String) null);
            }
            builder.post(requestBodyBuild);
        }
        if (map2 != null) {
            for (String str4 : map2.keySet()) {
                builder.addHeader(str4, (String) map2.get(str4));
            }
        }
        try {
            Response responseExecute = OoO0oO0O0oO0O0oO0o().newCall(builder.url(str).build()).execute();
            o0o0oOoOo0oOoO0o0O = new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O(responseExecute.code(), responseExecute.body().string(), responseExecute.headers().toMultimap());
        } catch (IOException unused) {
            o0o0oOoOo0oOoO0o0O = new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O();
        }
        return o0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO();
    }

    public static com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O Oo0OoOo0OoO0O0Oo0o(String str, HashMap map, Map map2) {
        RequestBody requestBodyBuild;
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20805, new byte[]{-62, 43, -62, 52, -62, 40, -62, 47});
        Request.Builder builder = new Request.Builder();
        if (strOO0o0o0O0O0oOoOo0o.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21001), new byte[]{-65, 56, -65, 59, -65, 41})) && map2 != null) {
            if (!str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19122), new byte[]{-43, -56}))) {
                str = str.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9756), new byte[]{-9, -12}));
            }
            if (str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8604, new byte[]{26, 42}))) {
                if (!str.endsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31533, new byte[]{56, 97}))) {
                    str = str.concat(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23315, new byte[]{91, -63}));
                }
            }
            for (String str2 : map2.keySet()) {
                StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str2);
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23022), new byte[]{126, -80}));
                sbOO0oO0oOo0oO0oO0Oo.append((String) map2.get(str2));
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30602), new byte[]{-104, -109}));
                str = str.concat(sbOO0oO0oOo0oO0oO0Oo.toString());
            }
            str = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.OoOo0Oo0Oo0o0o0Oo0(str);
        }
        if (strOO0o0o0O0O0oOoOo0o.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1752), new byte[]{78, 8, -89, 99, -45, -59, -23, -97}))) {
            if (TextUtils.isEmpty(null)) {
                FormBody.Builder builder2 = new FormBody.Builder();
                if (map2 != null) {
                    for (String str3 : map2.keySet()) {
                        builder2.add(str3, (String) map2.get(str3));
                    }
                }
                requestBodyBuild = builder2.build();
            } else {
                String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10780), new byte[]{-5, -78, -5, -93, -5, -93, -5, -65, -5, -70, -5, -80, -5, -78, -5, -89, -5, -70, -5, -68, -5, -67, -5, -4, -5, -71, -5, -96, -5, -68, -5, -67, -5, -24, -5, -13, -5, -80, -5, -69, -5, -78, -5, -95, -5, -96, -5, -74, -5, -89, -5, -18, -5, -90, -5, -89, -5, -75, -5, -2, -5, -21});
                if (map != null) {
                    if (map.containsKey(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17834, new byte[]{-19, -26, -10, -67, 123, 7, -67, -64, 94, -65, -81, 3, 87, -62, 43, -10, 21, -71, 10, -113, 5, 11, -126, -40}))) {
                        strOO0o0o0O0O0oOoOo0o2 = (String) map.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4350), new byte[]{13, 3, 13, 47, 13, 46, 13, 52, 13, 37, 13, 46, 13, 52, 13, 109, 13, 20, 13, 57, 13, 48, 13, 37}));
                    }
                }
                requestBodyBuild = RequestBody.create(MediaType.get(strOO0o0o0O0O0oOoOo0o2), (String) null);
            }
            builder.post(requestBodyBuild);
        }
        if (map != null) {
            for (String str4 : map.keySet()) {
                builder.addHeader(str4, (String) map.get(str4));
            }
        }
        try {
            Response responseExecute = OoO0oO0O0oO0O0oO0o().newCall(builder.url(str).build()).execute();
            return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O(responseExecute.code(), responseExecute.body().string(), responseExecute.headers().toMultimap());
        } catch (IOException unused) {
            return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O();
        }
    }

    public static com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O OoO0O0OoOo0oOoO0Oo(String str, Map map, Map map2) {
        RequestBody requestBodyBuild;
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7636, new byte[]{-65, -123, 95, -92, 47, -92});
        Request.Builder builder = new Request.Builder();
        if (strOO0o0O0O0o0o0oOo0o.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21001), new byte[]{-65, 56, -65, 59, -65, 41})) && map != null) {
            if (!str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19122), new byte[]{-43, -56}))) {
                str = str.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9756), new byte[]{-9, -12}));
            }
            if (str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8604, new byte[]{26, 42}))) {
                if (!str.endsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31533, new byte[]{56, 97}))) {
                    str = str.concat(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23315, new byte[]{91, -63}));
                }
            }
            for (String str2 : map.keySet()) {
                StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str2);
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23022), new byte[]{126, -80}));
                sbOO0oO0oOo0oO0oO0Oo.append((String) map.get(str2));
                sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30602), new byte[]{-104, -109}));
                str = str.concat(sbOO0oO0oOo0oO0oO0Oo.toString());
            }
            str = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.OoOo0Oo0Oo0o0o0Oo0(str);
        }
        if (strOO0o0O0O0o0o0oOo0o.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1752), new byte[]{78, 8, -89, 99, -45, -59, -23, -97}))) {
            if (TextUtils.isEmpty(null)) {
                FormBody.Builder builder2 = new FormBody.Builder();
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        builder2.add(str3, (String) map.get(str3));
                    }
                }
                requestBodyBuild = builder2.build();
            } else {
                String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10780), new byte[]{-5, -78, -5, -93, -5, -93, -5, -65, -5, -70, -5, -80, -5, -78, -5, -89, -5, -70, -5, -68, -5, -67, -5, -4, -5, -71, -5, -96, -5, -68, -5, -67, -5, -24, -5, -13, -5, -80, -5, -69, -5, -78, -5, -95, -5, -96, -5, -74, -5, -89, -5, -18, -5, -90, -5, -89, -5, -75, -5, -2, -5, -21});
                if (map2 != null) {
                    if (map2.containsKey(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17834, new byte[]{-19, -26, -10, -67, 123, 7, -67, -64, 94, -65, -81, 3, 87, -62, 43, -10, 21, -71, 10, -113, 5, 11, -126, -40}))) {
                        strOO0o0o0O0O0oOoOo0o = (String) map2.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4350), new byte[]{13, 3, 13, 47, 13, 46, 13, 52, 13, 37, 13, 46, 13, 52, 13, 109, 13, 20, 13, 57, 13, 48, 13, 37}));
                    }
                }
                requestBodyBuild = RequestBody.create(MediaType.get(strOO0o0o0O0O0oOoOo0o), (String) null);
            }
            builder.post(requestBodyBuild);
        }
        if (map2 != null) {
            for (String str4 : map2.keySet()) {
                builder.addHeader(str4, (String) map2.get(str4));
            }
        }
        try {
            Response responseExecute = OoO0oO0O0oO0O0oO0o().newCall(builder.url(str).build()).execute();
            return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O(responseExecute.code(), responseExecute.body().string(), responseExecute.headers().toMultimap());
        } catch (IOException unused) {
            return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O();
        }
    }

    public static OkHttpClient OoO0oO0O0oO0O0oO0o() {
        try {
            OkHttpClient okHttpClientClient = Spider.client();
            Objects.requireNonNull(okHttpClientClient);
            return okHttpClientClient;
        } catch (Throwable unused) {
            return o0o0o0O0O0OoO0oOo0();
        }
    }

    public static Response o0O0Oo0oO0o0o0oOoO(String str) {
        return OoO0oO0O0oO0O0oO0o().newCall(new Request.Builder().url(str).build()).execute();
    }

    public static Map o0O0OoO0oOo0O0o0O0(String str, Map map) {
        return OoO0oO0O0oO0O0oO0o().newBuilder().followRedirects(false).followSslRedirects(false).build().newCall(new Request.Builder().url(str).headers(Headers.of(map)).build()).execute().headers().toMultimap();
    }

    public static void o0Oo0oOo0o0o0oOo0O(String str) {
        AwInit.run(new com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.O0o0oOoOo0oOoO0o0O(str, 6));
    }

    public static com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo o0OoOo0O0o0OoOoOoO(String str) {
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        if (str == null) {
            str = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30690), new byte[]{45, -61, 36, 74, -37, 113, 53, 2, 11, -93, -33, -73});
        }
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5203), new byte[]{40, -73, 33, 62, -34, 5, 48, 118, 14, -41, -38, -61}));
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(str.concat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25005, new byte[]{34, -42, 34, -102, 34, -122, 34, -122, 34, -126, 34, -127, 34, -56, 34, -35, 34, -35, 34, -61, 34, -64, 34, -59, 34, -36, 34, -62, 34, -36, 34, -62, 34, -36, 34, -61, 34, -35})));
        return oo0o0o0o0oooo0o0oo;
    }

    public static OkHttpClient o0o0o0O0O0OoO0oOo0() throws NoSuchAlgorithmException, KeyManagementException {
        Dns dnsSafeDns;
        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0;
        OkHttpClient okHttpClient = (OkHttpClient) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        try {
            dnsSafeDns = Spider.safeDns();
            Objects.requireNonNull(dnsSafeDns);
        } catch (Throwable unused) {
            dnsSafeDns = Dns.SYSTEM;
        }
        OkHttpClient.Builder builderDns = builder.dns(dnsSafeDns);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderHostnameVerifier = builderDns.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).hostnameVerifier(new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0OoO0OoOoOo0oO0oO());
        com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.o0o0o0oOoO0oOo0OoO();
        try {
            LinkedList linkedList = new LinkedList();
            SSLSocket sSLSocket = (SSLSocket) SSLSocketFactory.getDefault().createSocket();
            for (String str : sSLSocket.getSupportedProtocols()) {
                if (!str.toUpperCase().contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4658, new byte[]{111, -39, 111, -39, 111, -58}))) {
                    linkedList.add(str);
                }
            }
            o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO = (String[]) linkedList.toArray(new String[0]);
            List listAsList = Arrays.asList(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14382, new byte[]{-41, 78, -21, -63, -11, -107, -6, -68, 125, 35, 62, -21, 31, 29, 15, -15, -121, -128, 67, -94, -95, -95, -48, -78, 104, 34, 52, 127, -102, 90, -51, 92, -26, -40, 115, 113, -71, -108, 92, -26, 46, 55, 23, 115, 11, -39, -123, -128, -62, -71, 97, 32, 48, -15, -104, 29, 76, 29, -90, 47, 83, 63}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3216, new byte[]{53, 65, 53, 89, 53, 70, 53, 74, 53, 71, 53, 70, 53, 84, 53, 74, 53, 66, 53, 92, 53, 65, 53, 93, 53, 74, 53, 84, 53, 80, 53, 70, 53, 74, 53, 36, 53, 39, 53, 45, 53, 74, 53, 82, 53, 86, 53, 88, 53, 74, 53, 70, 53, 93, 53, 84, 53, 39, 53, 32, 53, 35}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13679), new byte[]{110, -29, -73, 23, 91, -2, 45, -119, -106, -82, -53, 54, -27, -2, 114, -107, -71, 43, -36, -24, -18, 30, 119, 110, 59, -46, -99, -104, 78, -92, -89, 45, -45, -18, -23, -107, 116, -70, -70, 63, -35, 100, -18, -36, -9, 11, 123, -12, -67, -116, -34, -40, -17, 70, 119, -126, 59, -126, -99, -83, -50, -75, -25, 56, -13, -30, 121, -115, 60, -89, 30, 54, -113, 9, -57, -88, -29, -8}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2063), new byte[]{-13, -42, -13, -50, -13, -47, -13, -35, -13, -57, -13, -63, -13, -58, -13, -54, -13, -57, -13, -35, -13, -57, -13, -63, -13, -58, -13, -47, -13, -61, -13, -35, -13, -43, -13, -53, -13, -42, -13, -54, -13, -35, -13, -61, -13, -57, -13, -47, -13, -35, -13, -77, -13, -80, -13, -70, -13, -35, -13, -59, -13, -63, -13, -49, -13, -35, -13, -47, -13, -54, -13, -61, -13, -80, -13, -73, -13, -76}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2372, new byte[]{37, -54, 18, -125, -119, 52, -60, -20, 98, 28, 49, 111, -104, -46, -52, 3, 102, 96, -77, 77, 89, -52, 44, -121, -106, 38, -53, 98, 101, -39, -78, -109, 89, 49, 44, -6, 22, 13, 11, 100, -123, -55, -62, -118, 97, 32, -80, -31, -40, 6, 108, 30, -74, 35, -37, 61, 109, -38, 54, -123, 27, 34, 13, -3, -122, -121, -61, 63, -31, -2, 112, -102, 56, 94, 28, 14, 14, 47}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19409), new byte[]{12, -113, 12, -105, 12, -120, 12, -124, 12, -98, 12, -104, 12, -97, 12, -109, 12, -98, 12, -124, 12, -119, 12, -120, 12, -102, 12, -124, 12, -116, 12, -110, 12, -113, 12, -109, 12, -124, 12, -102, 12, -98, 12, -120, 12, -124, 12, -22, 12, -23, 12, -29, 12, -124, 12, -104, 12, -103, 12, -104, 12, -124, 12, -120, 12, -109, 12, -102, 12, -23, 12, -18, 12, -19}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31805), new byte[]{-29, 12, -29, 20, -29, 11, -29, 7, -29, 29, -29, 27, -29, 16, -29, 28, -29, 29, -29, 7, -29, 10, -29, 11, -29, 25, -29, 7, -29, 15, -29, 17, -29, 12, -29, 16, -29, 7, -29, 25, -29, 29, -29, 11, -29, 7, -29, 105, -29, 106, -29, 96, -29, 7, -29, 31, -29, 27, -29, 21, -29, 7, -29, 11, -29, 16, -29, 25, -29, 106, -29, 109, -29, 110}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8280, new byte[]{-109, -97, -109, -122, -109, -102, -109, -105, -109, -99, -109, -99, -109, -116, -109, -109, -109, -108, -109, -117, -109, -107, -109, -120, -109, -104, -109, -11, -109, -127, -109, -127, -109, -120, -109, -123, -109, -100, -109, -100, -109, -102, -109, -127, -109, -98, -109, -98, -109, -112, -109, -115, -109, -126, -109, -104, -109, -106}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31077), new byte[]{66, -86, -95, 51, 80, -20, 40, 0, -108, 125, 74, 68, 37, 74, 18, -38, 9, 21, 4, -24, 2, 4, 1, 96, 0, -53, -128, 11, -64, 96, -32, 65, 112, 86, 56, 53, -100, 48, 78, 57, -89, 95, 83, -61, 41, -126, 20, -93, -118, 47, -59, 107, 98, -44, 49, 15}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26180), new byte[]{29, 8, 29, 17, 29, 13, 29, 0, 29, 10, 29, 10, 29, 27, 29, 4, 29, 3, 29, 28, 29, 2, 29, 31, 29, 15, 29, 16, 29, 23, 29, 0, 29, 19, 29, 127, 29, 123, 29, 121, 29, 23, 29, 10, 29, 8, 29, 8, 29, 27, 29, 22, 29, 14, 29, 6}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8109), new byte[]{57, -88, -100, -78, -50, 44, 103, 96, 51, -38, -103, -116, -52, -93, -26, 59, 115, 124, -71, -61, 92, -117, 46, 36, -105, 119, 75, -54, 37, -115, 18, -71, 9, 36, 4, -16, -126, 8, 65, 102, -96, -56, 80, 120, 40, 97, -108, 87, 74, 90, 37, 91, -110, -57, 73, 5, -92, -27, -46, 15, 105, 107, 52, -42, -102, 9, -51, 122, -26, -63, 115, 1, 57, -27}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13238, new byte[]{74, -119, -91, 34, -46, -28, -23, 4, 116, -24, 58, 21, -99, 111, -50, -35, 103, 15, -77, -6, -39, -105, 108, -86, -74, 48, 91, 105, 45, -36, -106, -111, 75, 48, -91, -6, 82, -115, 41, 36, -108, -23, 74, 26, 37, 104, 18, -59, -119, 20, 68, -108, -94, 96, 81, 17, -88, -53, -44, 9, -22, 103, -11, 81, 122, -42, 61, 23, -98, -22, -49, 16}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5231), new byte[]{53, -63, 53, -40, 53, -60, 53, -55, 53, -44, 53, -45, 53, -41, 53, -38, 53, -40, 53, -61, 53, -51, 53, -51, 53, -40, 53, -57, 53, -52, 53, -45, 53, -47, 53, -52, 53, -40, 53, -75, 53, -59, 53, -59, 53, -48, 53, -35, 53, -56, 53, -56, 53, -54, 53, -47, 53, -54, 53, -54, 53, -56, 53, -43, 53, -26, 53, -4, 53, -10}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7025), new byte[]{6, -63, 6, -40, 6, -60, 6, -55, 6, -44, 6, -45, 6, -41, 6, -38, 6, -40, 6, -61, 6, -51, 6, -51, 6, -40, 6, -57, 6, -52, 6, -45, 6, -47, 6, -52, 6, -40, 6, -57, 6, -60, 6, -45, 6, -36, 6, -77, 6, -65, 6, -76, 6, -48, 6, -51, 6, -53, 6, -53, 6, -44, 6, -39, 6, -3, 6, -11}));
            List listAsList2 = Arrays.asList(sSLSocket.getSupportedCipherSuites());
            HashSet hashSet = new HashSet(listAsList);
            hashSet.retainAll(listAsList2);
            hashSet.addAll(new HashSet(Arrays.asList(sSLSocket.getEnabledCipherSuites())));
            o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0 = (String[]) hashSet.toArray(new String[0]);
            SSLContext sSLContext = SSLContext.getInstance(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18044, new byte[]{-89, 56, -89, 32, -89, 63}));
            sSLContext.init(null, new X509TrustManager[]{com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.o0o0o0oOoO0oOo0OoO.O0o0oOoOo0oOoO0o0O}, null);
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO = socketFactory;
            HttpsURLConnection.setDefaultSSLSocketFactory(socketFactory);
        } catch (Exception e) {
            e.printStackTrace();
        }
        OkHttpClient okHttpClientBuild = builderHostnameVerifier.sslSocketFactory(o0o0o0oooo0ooo0ooo, com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.o0o0o0oOoO0oOo0OoO.O0o0oOoOo0oOoO0o0O).build();
        o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO = okHttpClientBuild;
        return okHttpClientBuild;
    }

    public static int o0o0o0o0o0oOoOoOo0(int i, String str, HashMap map) {
        Integer num = (Integer) map.get(str);
        return num == null ? i : num.intValue();
    }

    public static String o0o0oO0O0OoO0o0OoO(String str, HashMap map) {
        return O0oOo0OoO0oOo0oOo0(OoO0oO0O0oO0O0oO0o().newBuilder().followRedirects(false).followSslRedirects(false).build().newCall(new Request.Builder().url(str).headers(Headers.of(map)).build()).execute().headers().toMultimap());
    }

    public static String o0oOoO0O0oOoO0O0Oo(String str, Map map) {
        return Oo0Oo0o0oOoO0O0o0o(str, null, map);
    }

    public static void oO0o0O0oOoOoO0OoOo(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = ((com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.oOo0Oo0oO0Oo0O0Oo0) obj).oOo0Oo0oO0Oo0O0Oo0;
            linkedHashMap.put(str, Integer.valueOf(o0o0o0o0o0oOoOoOo0(0, str, linkedHashMap) + 1));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.oOo0Oo0oO0Oo0O0Oo0) obj2;
            String str2 = ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0;
            if (o0o0o0o0o0oOoOoOo0(0, str2, linkedHashMap) <= 1) {
                ooo0oo0oo0oo0o0oo0.O0oOoOoO0O0O0O0o0O = str2;
            } else {
                int iO0o0o0o0o0oOoOoOo0 = o0o0o0o0o0oOoOoOo0(0, str2, linkedHashMap2) + 1;
                linkedHashMap2.put(str2, Integer.valueOf(iO0o0o0o0o0oOoOoOo0));
                ooo0oo0oo0oo0o0oo0.O0oOoOoO0O0O0O0o0O = str2 + '#' + String.format(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9658, new byte[]{82, 7, 82, 19, 82, 18, 82, 69}), Integer.valueOf(iO0o0o0o0o0oOoOoOo0));
            }
            ooo0oo0oo0oo0o0oo0.o0o0o0oOoO0oOo0OoO = ooo0oo0oo0oo0o0oo0.O0oOoOoO0O0O0O0o0O;
        }
    }

    public static com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O oO0o0o0OoOo0oO0o0O(String str, HashMap map, HashMap map2) {
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        for (Map.Entry entry : map.entrySet()) {
            type.addFormDataPart((String) entry.getKey(), (String) entry.getValue());
        }
        RequestBody requestBodyBuild = type.build();
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6441, new byte[]{-64, -24, 96, 19, 48, 125, -104, 67});
        Request.Builder builder = new Request.Builder();
        strOO0o0O0O0o0o0oOo0o.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21001), new byte[]{-65, 56, -65, 59, -65, 41}));
        if (strOO0o0O0O0o0o0oOo0o.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1752), new byte[]{78, 8, -89, 99, -45, -59, -23, -97}))) {
            if (requestBodyBuild == null) {
                if (TextUtils.isEmpty(null)) {
                    requestBodyBuild = new FormBody.Builder().build();
                } else {
                    String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10780), new byte[]{-5, -78, -5, -93, -5, -93, -5, -65, -5, -70, -5, -80, -5, -78, -5, -89, -5, -70, -5, -68, -5, -67, -5, -4, -5, -71, -5, -96, -5, -68, -5, -67, -5, -24, -5, -13, -5, -80, -5, -69, -5, -78, -5, -95, -5, -96, -5, -74, -5, -89, -5, -18, -5, -90, -5, -89, -5, -75, -5, -2, -5, -21});
                    if (map2.containsKey(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17834, new byte[]{-19, -26, -10, -67, 123, 7, -67, -64, 94, -65, -81, 3, 87, -62, 43, -10, 21, -71, 10, -113, 5, 11, -126, -40}))) {
                        strOO0o0o0O0O0oOoOo0o = (String) map2.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4350), new byte[]{13, 3, 13, 47, 13, 46, 13, 52, 13, 37, 13, 46, 13, 52, 13, 109, 13, 20, 13, 57, 13, 48, 13, 37}));
                    }
                    requestBodyBuild = RequestBody.create(MediaType.get(strOO0o0o0O0O0oOoOo0o), (String) null);
                }
            }
            builder.post(requestBodyBuild);
        }
        for (String str2 : map2.keySet()) {
            builder.addHeader(str2, (String) map2.get(str2));
        }
        try {
            Response responseExecute = OoO0oO0O0oO0O0oO0o().newCall(builder.url(str).build()).execute();
            return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O(responseExecute.code(), responseExecute.body().string(), responseExecute.headers().toMultimap());
        } catch (IOException unused) {
            return new com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O();
        }
    }

    public static com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O oOo0oOoOo0Oo0Oo0O0(String str, byte[] bArr, Map map) {
        return new com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4010, new byte[]{88, 54, 88, 40, 88, 55, 88, 49}), str, null, bArr, map).o0OoOo0O0o0OoOoOoO(OoO0oO0O0oO0O0oO0o());
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String O0O0o0OoOo0oO0oO0o(String str) {
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0O0O0o0o0oOo0o();
        throw null;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public boolean O0OoO0OoOoOo0oO0oO() {
        return ((com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO) this.o0OoO0oO0oOoO0O0oO).o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O();
    }

    public ArrayList O0OoO0o0o0oOo0oO0O(List list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0OOo0OoO0O0oO0o0oOo = oOo0OoO0O0oO0o0oOo(str, z);
            if (ooo0oo0oo0oo0o0oo0OOo0OoO0O0oO0o0oOo != null) {
                arrayList.add(new com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.O0OoO0OoOoOo0oO0oO(i, str, ooo0oo0oo0oo0o0oo0OOo0OoO0O0oO0o0oOo));
            }
        }
        return arrayList;
    }

    public boolean O0OoOo0OoOoO0oO0Oo(String str) {
        String[] strArrOo0O0O0oOo0O0OoO0o = Oo0O0O0oOo0O0OoO0o(str);
        if (!strArrOo0O0O0oOo0O0OoO0o[0].isEmpty()) {
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO) this.o0OoO0oO0oOoO0O0oO;
            if (((oOo0Oo0oO0Oo0O0Oo0) ((LinkedHashMap) o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO).get(strArrOo0O0O0oOo0O0OoO0o[0])) != null) {
                return true;
            }
        }
        return false;
    }

    public void O0OoOoO0OoO0o0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        ArrayList arrayList = (ArrayList) this.o0OoO0oO0oOoO0O0oO;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = (com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo) obj;
            if (o0ooo0oo0oooo0o0oo instanceof com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0O0O0O0oOoO0O0Oo) {
                String str = ((com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0O0O0O0oOoO0O0Oo) o0ooo0oo0oooo0o0oo).O0OoO0OoOoOo0oO0oO;
                O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = o0o0oo0o0oo0o0o0oo.oO0OoOoO0o0Oo0Oo0o;
                com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoO0o0Oo0o0o0OoO o0ooo0o0oo0o0o0ooo = o0o0oo0o0oo0o0o0oo.oO0o0o0O0O0oOoOo0o;
                if (!o0ooo0o0oo0o0o0ooo.o0OoO0oO0oOoO0O0oO || o0ooo0o0oo0o0o0ooo.oOo0Oo0oO0Oo0O0Oo0.isEmpty()) {
                    o0o0oo0o0oo0o0o0oo.oO0o0o0O0O0oOoOo0o = new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoO0o0Oo0o0o0OoO(str, true);
                    com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19755, new byte[]{124, 126, 101, 65, 86, 77, 24, 79, 24, 72, 24, 73});
                    ((O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).OoO0O0Oo0o0OoOoO0O(new OoO0oOoO0O0Oo0oO0o());
                    AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(o0o0oo0o0oo0o0o0oo, str, 13));
                } else {
                    ((O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).OoO0O0Oo0o0OoOoO0O(new oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23395), new byte[]{62, -68, -3, -57, 49, 107, -41, -103, 42, 81, 97, 89, -113, 90, 42, -78, -67, 123, 94, -124, 47, 123})));
                }
            } else if (o0ooo0oo0oooo0o0oo instanceof com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0o0oO0o0O0O0OoOo0) {
                o0o0oo0o0oo0o0o0oo.O0O0o0OoOo0oO0oO0o.setVisibility(8);
            } else if (o0ooo0oo0oooo0o0oo instanceof com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oOoO0O0O0o0oOoOoO0) {
                o0o0oo0o0oo0o0o0oo.O0O0o0OoOo0oO0oO0o.setVisibility(8);
                o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12493), new byte[]{-86, 127, 26, 19, 106, -87, 20, -23, 76, -36, 38, 83}).concat(((com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oOoO0O0O0o0oOoOoO0) o0ooo0oo0oooo0o0oo).O0OoO0OoOoOo0oO0oO));
            } else {
                o0o0oo0o0oo0o0o0oo.getClass();
            }
        }
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo
    public void O0o0oOoOo0oOoO0o0O(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0, int i) {
        StringBuilder sb = (StringBuilder) this.o0OoO0oO0oOoO0O0oO;
        if ((o0oooooo0o0oooooo0 instanceof com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) && ((com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0).O0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO && (o0oooooo0o0oooooo0.o0O0oO0O0oO0O0o0Oo() instanceof com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.OoO0oOoO0O0Oo0oO0o) && !com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.OoO0oOoO0O0Oo0oO0o.o0oO0oO0O0oO0O0O0o(sb)) {
            sb.append(' ');
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0 O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) throws JSONException {
        String message;
        if (o0o0o0oooo0ooo0ooo != null) {
            String str = o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO;
            if (!TextUtils.isEmpty(str)) {
                com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO) this.o0OoO0oO0oOoO0O0oO;
                com.github.catvod.spider.merge.oO0OoOoO0o0Oo0Oo0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO;
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    long j = o0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO;
                    if (j > 0 && jCurrentTimeMillis >= j) {
                        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28576), new byte[]{-4, 25, 39, -66, -44, -92, -117, -96, -28, -18, -46, -117}));
                    }
                    String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16033), new byte[]{-125, 33, -125, 121, -125, 62, -125, 34, -125, 127, -125, 120, -125, 109, -125, 123, -125, 41, -125, 96, -125, 126, -125, 109, -125, 45, -125, 114, -125, 114, -125, 98, -125, 113, -125, 123, -125, 121, -125, 50, -125, 123, -125, 110, -125, 108, -125, 113});
                    if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29935), new byte[]{-50, 126, 103, 95}).equals(o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0)) {
                        strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7330), new byte[]{-71, 43, -71, 114, -71, 54, -71, 43, -71, 113, -71, 119, -71, 97, -71, 118, -71, 43, -71, 117, -71, 118, -71, 103, -71, 107, -71, 96, -71, 97, -71, 43, -71, 101, -71, 113, -71, 112, -71, 108});
                    }
                    JSONObject jSONObjectO0OoO0oO0oOoO0O0oO = o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO();
                    jSONObjectO0OoO0oO0oOoO0O0oO.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31468), new byte[]{75, -10, 75, -21, 75, -31, 75, -23, 75, -25, 75, -10}), str);
                    JSONObject jSONObject = new JSONObject(O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31288, new byte[]{19, 56, 19, 36, 19, 36, 19, 32, 19, 35, 19, 106, 19, 127, 19, 127, 19, 36, 19, 56, 19, 57, 19, 34, 19, 52, 19, 35, 19, 35, 19, 63, 19, 126, 19, 59, 19, 37, 19, 55, 19, 63, 19, 37, 19, 126, 19, 51, 19, 63, 19, 61}).concat(strO0o0oO0o0O0O0OoOo0), jSONObjectO0OoO0oO0oOoO0O0oO.toString(), com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO(jSONObjectO0OoO0oO0oOoO0O0oO)).o0OoO0oO0oOoO0O0oO());
                    if (!jSONObject.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21237), new byte[]{71, -26, 71, -30, 71, -12, 71, -32}))) {
                        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4857, new byte[]{-104, 70, -68, -117, -127, 102, -101, 13}));
                    }
                    JSONObject jSONObject2 = jSONObject.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31614), new byte[]{124, 60, 124, 56, 124, 46, 124, 58}));
                    String strOptString = jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29008, new byte[]{-46, 21, -46, 15, -46, 8, -46, 7, -46, 11}));
                    String strOptString2 = jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18809, new byte[]{-94, 2, -94, 4, -94, 18, -94, 5, -94, 30, -94, 19}));
                    long jOptLong = jSONObject2.optLong(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29051, new byte[]{-124, 47, -124, 51, -124, 56, -124, 32, -124, 60, -124, 42}));
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        o0ooo0oo0oooo0o0oo.o0o0oO0o0O0O0OoOo0(strOptString);
                        o0ooo0oo0oooo0o0oo.oOoO0O0O0o0oOoOoO0(strOptString2);
                        o0ooo0oo0oooo0o0oo.O0O0o0OoOo0oO0oO0o(jOptLong);
                        o0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O();
                        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-44), new byte[]{71, 91, -57, -59, 46, 88, -12, -69});
                        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23500), new byte[]{48, -60, 48, -37, 48, -54, 48, -61, 48, -34});
                        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1102), new byte[0]);
                        String strO0o0oO0o0O0O0OoOo03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3400, new byte[0]);
                        HashMap map = new HashMap();
                        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1457, new byte[]{126, 83, 126, 85, 126, 67, 126, 84, 126, 79, 126, 66}), o0ooo0oo0oooo0o0oo.O0o0oOoOo0oOoO0o0O());
                        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29763), new byte[]{23, 66, 23, 89, 23, 93, 23, 83, 23, 88}), o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO());
                        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oO0oO0oO0O0Oo0OoO0(strOO0o0O0O0o0o0oOo0o, new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o(strO0o0oO0o0O0O0OoOo02, strOO0o0o0O0O0oOoOo0o, strO0o0oO0o0O0O0OoOo03, map));
                    }
                    return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.O0oOoOo0oOoO0o0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16595), new byte[]{98, -55, 70, 4, 97, -20, -110, 39}));
                } catch (Exception e) {
                    e.printStackTrace();
                    if (TextUtils.isEmpty(e.getMessage())) {
                        message = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6308, new byte[]{43, 98, 49, 8, 63, 114, 22, 92, 16, 56, -60, 44});
                    } else {
                        message = e.getMessage();
                    }
                    return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oOo0OoO0O0oO0o0oOo(message);
                }
            }
        }
        return com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24779), new byte[]{71, 84, 119, 45, 113, -37, 70, -63, -126, 1, 71, -48, 82, -122, 94, -9}));
    }

    public String Oo0O0O0o0oOoO0o0Oo(String str) {
        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (oOo0Oo0oO0Oo0O0Oo0) ((LinkedHashMap) ((com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO) this.o0OoO0oO0oOoO0O0oO).O0OoO0OoOoOo0oO0oO).get(str);
        if (ooo0oo0oo0oo0o0oo0 != null) {
            return ooo0oo0oo0oo0o0oo0.oO0O0O0O0oOoO0O0Oo();
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1635, new byte[0]);
    }

    public o0o0o0oOoO0oOo0OoO Oo0OoO0O0o0OoO0O0o(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.o0OoO0oO0oOoO0O0oO;
        o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = (o0o0o0oOoO0oOo0OoO) linkedHashMap.get(str);
        if (o0o0o0oooo0ooo0ooo != null) {
            return o0o0o0oooo0ooo0ooo;
        }
        o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo2 = new o0o0o0oOoO0oOo0OoO(str);
        linkedHashMap.put(str, o0o0o0oooo0ooo0ooo2);
        return o0o0o0oooo0ooo0ooo2;
    }

    public com.github.catvod.spider.merge.o0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0 OoO0O0O0O0Oo0oO0O0() {
        Context context = (Context) this.o0OoO0oO0oOoO0O0oO;
        int i = context.getResources().getDisplayMetrics().widthPixels;
        int i2 = context.getResources().getDisplayMetrics().heightPixels;
        return new com.github.catvod.spider.merge.o0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0(i, i2, Math.min(i, i2), i > i2);
    }

    public void OoO0O0Oo0o0OoOoO0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        ArrayList arrayList = (ArrayList) this.o0OoO0oO0oOoO0O0oO;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = (com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo) obj;
            if (o0ooo0oo0oooo0o0oo instanceof OoO0oOoO0O0Oo0oO0o) {
                ((LinearLayout) o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O.getChildAt(1)).setLayoutParams(new LinearLayout.LayoutParams(-1, o0o0oo0o0oo0o0o0oo.oO0O0O0O0oOoO0O0Oo.o0oO0oO0O0oO0O0O0o(false)));
                o0o0oo0o0oo0o0o0oo.O0O0o0OoOo0oO0oO0o.setVisibility(0);
                o0o0oo0o0oo0o0o0oo.o0o0o0oOoO0oOo0OoO.setVisibility(8);
            } else {
                o0o0oo0o0oo0o0o0oo.getClass();
                if (o0ooo0oo0oooo0o0oo instanceof oO0o0o0O0O0oOoOo0o) {
                    o0Oo0oOo0o0o0oOo0O(((oO0o0o0O0O0oOoOo0o) o0ooo0oo0oooo0o0oo).O0OoO0OoOoOo0oO0oO);
                }
            }
        }
    }

    public void OoO0OoOoOo0o0oO0O0(ArrayList arrayList) {
        ArrayList arrayListOO0o0O0O0o0o0oOo0o = oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o();
        HashMap map = new HashMap();
        for (int i = 0; i < arrayListOO0o0O0O0o0o0oOo0o.size(); i++) {
            map.put((String) arrayListOO0o0O0O0o0o0oOo0o.get(i), Integer.valueOf(i));
        }
        Collections.sort(arrayList, new com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oO0o0O0O0o0o0oOo0o(this, map, 1));
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public List OoO0oOoO0O0Oo0oO0o() {
        return Arrays.asList(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21042), new byte[]{-126, 62, 65, 79, 32, -17, -112, 111, -86, 76, -100, 18})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1224, new byte[]{-56, -68, -40, -14, -31, 107, -56, 68})), com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19848, new byte[]{48, -59, -56, -91, 40, -71, 1, -106, 17, 37, 62, -86})));
    }

    public void OoOo0Oo0Oo0o0o0Oo0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        ArrayList arrayList = (ArrayList) this.o0OoO0oO0oOoO0O0oO;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo) obj).getClass();
            if (o0ooo0oo0oooo0o0oo instanceof com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0o0o0oOoO0oOo0OoO) {
                StringBuilder sb = new StringBuilder();
                sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28695, new byte[]{34, 117, 35, -7, -56, 63, -42, -56, 93, 26, 93, 1}));
                String str = ((com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0o0o0oOoO0oOo0OoO) o0ooo0oo0oooo0o0oo).O0o0oOoOo0oOoO0o0O;
                sb.append(str);
                SpiderDebug.log(sb.toString());
                o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1613), new byte[]{28, -62, 29, 78, -10, -120, -24, 127, 99, -83, 99, -74}) + str);
            } else if (o0ooo0oo0oooo0o0oo instanceof com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0O0o0OoOo0oO0oO0o) {
                o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16242), new byte[]{69, -84, 67, -77, -87, 61, 71, 79, -75, -63, -85, 54, 32, -32, 32, -5}).concat(((com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0O0o0OoOo0oO0oO0o) o0ooo0oo0oooo0o0oo).O0o0oOoOo0oOoO0o0O));
            }
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0O0oO0O0oO0O0o0Oo() throws JSONException {
        String strO0o0oO0o0O0O0OoOo0;
        com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO) this.o0OoO0oO0oOoO0O0oO;
        try {
            String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5184, new byte[]{-105, -108, -105, -52, -105, -117, -105, -105, -105, -54, -105, -51, -105, -40, -105, -50, -105, -100, -105, -43, -105, -53, -105, -40, -105, -104, -105, -57, -105, -57, -105, -41, -105, -60, -105, -50, -105, -52, -105, -121, -105, -56, -105, -53, -105, -39});
            if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6864), new byte[]{121, 97, 121, 108}).equals(o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0)) {
                strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24474), new byte[]{-112, -38, -112, -126, -112, -59, -112, -39, -112, -124, -112, -125, -112, -106, -112, -128, -112, -46, -112, -115, -112, -115, -112, -99, -112, -106, -112, -100, -112, -98, -112, -43, -112, -126, -112, -127, -112, -109});
            }
            JSONObject jSONObjectO0OoO0oO0oOoO0O0oO = o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO();
            JSONObject jSONObject = new JSONObject(O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30084, new byte[]{100, -101, 100, -121, 100, -121, 100, -125, 100, -128, 100, -55, 100, -36, 100, -36, 100, -121, 100, -101, 100, -102, 100, -127, 100, -105, 100, -128, 100, -128, 100, -100, 100, -35, 100, -104, 100, -122, 100, -108, 100, -100, 100, -122, 100, -35, 100, -112, 100, -100, 100, -98}).concat(strO0o0oO0o0O0O0OoOo02), jSONObjectO0OoO0oO0oOoO0O0oO.toString(), com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO(jSONObjectO0OoO0oO0oOoO0O0oO)).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26073), new byte[]{40, -92, 40, -96, 40, -74, 40, -94}));
            o0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO = jSONObject.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11512), new byte[]{123, 7, -67, -55, 94, -88, -81, 5, -41, -60, 107, -66}), (System.currentTimeMillis() / 1000) + 120);
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10718), new byte[]{110, 44, 110, 46, 110, 60, 110, 49, 110, 61, 110, 61}));
            String strOptString2 = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27598), new byte[]{22, -14, 22, -17, 22, -27, 22, -19, 22, -29, 22, -14}));
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                throw new IllegalStateException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25118, new byte[]{-55, -17, -10, -6, -100, 26, -105, -65, 12, -92, -29, 99, -48, 12}));
            }
            if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-717), new byte[]{-41, 25, -21, -20}).equals(o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0)) {
                strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20677, new byte[]{3, -16, 11, 124, -41, 41, 64, 119, 26, 87, 52, 96, 26, 97, -115, 96, 70, -8, -93, 100, -77, -55, -117, 30, -70, -28, 4, -64, 69, 27});
            } else {
                strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28247, new byte[]{72, -81, -116, 38, -74, 114, -100, -11, -116, -67, -95, 54, -96, -111, -115, -45, -67, -92, -69, 80});
            }
            return new com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO(strOptString2, strOptString, strO0o0oO0o0O0O0OoOo0, false);
        } catch (Exception e) {
            e.printStackTrace();
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3822), new byte[]{-80, -37, 96, -70, 125, -32, 77, -104, 75, 109, 106, 93, -66, 73}));
            return null;
        }
    }

    public String o0O0oOo0o0OoOo0o0o(String str, String str2) {
        String message;
        try {
            String[] strArrOo0O0O0oOo0O0OoO0o = Oo0O0O0oOo0O0OoO0o(str2);
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO) this.o0OoO0oO0oOoO0O0oO;
            oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (oOo0Oo0oO0Oo0O0Oo0) ((LinkedHashMap) o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO).get(strArrOo0O0O0oOo0O0OoO0o[0]);
            String str3 = strArrOo0O0O0oOo0O0OoO0o[1];
            if (ooo0oo0oo0oo0o0oo0 != null) {
                return ooo0oo0oo0oo0o0oo0.o0o0o0OoOo0o0oO0oO(str, str3);
            }
            return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19162, new byte[]{-104, 124, -104, -43, -125, 33, 112, 112}));
        } catch (Throwable th) {
            SpiderDebug.log(th);
            if (th.getMessage() == null) {
                message = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21778), new byte[]{-12, -118, -11, 25, -55, 22, 29, 2});
            } else {
                message = th.getMessage();
            }
            return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(message);
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String o0Oo0o0O0o0o0o0O0o() {
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO();
    }

    public void o0Oo0oO0o0oO0OoO0o(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0) {
        ArrayList arrayList = (ArrayList) this.o0OoO0oO0oOoO0O0oO;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = (com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo) obj;
            if (ooo0oo0oo0oo0o0oo0 instanceof com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oOo0Oo0oO0Oo0O0Oo0) {
                com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo02 = (com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oOo0Oo0oO0Oo0O0Oo0) ooo0oo0oo0oo0o0oo0;
                int i2 = ooo0oo0oo0oo0o0oo02.oOo0Oo0oO0Oo0O0Oo0;
                boolean zO0oOoOoO0O0O0O0o0O = o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0.O0oOoOoO0O0O0O0o0O(i2);
                com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o = ooo0oo0oo0oo0o0oo02.o0OoO0oO0oOoO0O0oO;
                if (zO0oOoOoO0O0O0O0o0O) {
                    AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(o0o0oo0o0oo0o0o0oo, oo0o0o0o0o0o0ooo0o, 14));
                } else {
                    ((O0O0o0OoOo0oO0oO0o) o0o0oo0o0oo0o0o0oo.oO0OoOoO0o0Oo0Oo0o.o0OoO0oO0oOoO0O0oO).o0Oo0oO0o0oO0OoO0o(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0OoO0OoOoOo0oO0oO(i2, true));
                    AwInit.execute(new com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0o0o0oOoO0oOo0OoO(o0o0oo0o0oo0o0o0oo, oo0o0o0o0o0o0ooo0o, i2));
                }
            } else if (ooo0oo0oo0oo0o0oo0 instanceof com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0o0oOoOo0oOoO0o0O) {
                com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = o0o0oo0o0oo0o0o0oo.o0o0oO0o0O0O0OoOo0;
                float f = ((com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0o0oOoOo0oOoO0o0O) ooo0oo0oo0oo0o0oo0).o0OoO0oO0oOoO0O0oO;
                ArrayList arrayList2 = (ArrayList) oo0o0o0o0oooo0o0oo.O0O0o0OoOo0oO0oO0o;
                if (!arrayList2.isEmpty()) {
                    int iMax = Math.max(0, Math.min((int) f, arrayList2.size() - 1));
                    oo0o0o0o0oooo0o0oo.O0o0oOoOo0oOoO0o0O(iMax, f - iMax);
                    int i3 = 0;
                    while (i3 < arrayList2.size()) {
                        com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.oO0oO0oOo0oO0oO0Oo((TextView) arrayList2.get(i3), i3 == iMax);
                        i3++;
                    }
                    if (iMax != oo0o0o0o0oooo0o0oo.o0OoO0oO0oOoO0O0oO) {
                        oo0o0o0o0oooo0o0oo.o0OoO0oO0oOoO0O0oO = iMax;
                        oo0o0o0o0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0();
                    }
                }
            } else if (ooo0oo0oo0oo0o0oo0 instanceof com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0OoO0OoOoOo0oO0oO) {
                com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0OoO0OoOoOo0oO0oO) ooo0oo0oo0oo0o0oo0;
                int i4 = o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO;
                boolean z = o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0;
                com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0;
                if (z) {
                    ArrayList arrayList3 = o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O;
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo03 = (com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oOo0Oo0oO0Oo0O0Oo0) arrayList3.get(i4);
                        ooo0oo0oo0oo0o0oo03.o0o0o0oOoO0oOo0OoO.setVisibility(0);
                        ooo0oo0oo0oo0o0oo03.O0o0oOoOo0oOoO0o0O.setVisibility(8);
                    }
                } else {
                    ArrayList arrayList4 = o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo04 = (com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oOo0Oo0oO0Oo0O0Oo0) arrayList4.get(i4);
                        ooo0oo0oo0oo0o0oo04.o0o0o0oOoO0oOo0OoO.setVisibility(8);
                        ooo0oo0oo0oo0o0oo04.O0o0oOoOo0oOoO0o0O.setVisibility(0);
                    }
                }
            } else {
                o0o0oo0o0oo0o0o0oo.getClass();
            }
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0OoO0o0Oo0o0o0OoO(String str, String str2) {
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O();
        throw null;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ o0OoO0oO0oOoO0O0oO o0OoO0oO0oOoO0O0oO() {
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO(this);
    }

    public ArrayList o0OoOoOo0o0OoOo0oO(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(AwInit.O0o0oOoOo0oOoO0o0O.submit(new com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.o0OoO0oO0oOoO0O0oO(this, (com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.O0OoO0OoOoOo0oO0oO) obj)));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            try {
                List list = (List) ((Future) obj2).get();
                if (list != null) {
                    arrayList3.addAll(list);
                }
            } catch (ExecutionException e) {
                e = e;
                if (e.getCause() != null) {
                    e = e.getCause();
                }
                SpiderDebug.log(e);
            }
        }
        return arrayList3;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ boolean o0o0o0OoOo0o0oO0oO() {
        return false;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o o0o0o0oOoO0oOo0OoO(String str) {
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0o0o0oOoO0oOo0OoO();
        throw null;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String o0o0oO0o0O0O0OoOo0() {
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O();
    }

    public int o0oO0oO0O0oO0O0O0o(boolean z) {
        com.github.catvod.spider.merge.o0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0OoO0O0O0O0Oo0oO0O0 = OoO0O0O0O0Oo0oO0O0();
        int i = ooo0oo0oo0oo0o0oo0OoO0O0O0O0Oo0oO0O0.oOo0Oo0oO0Oo0O0Oo0;
        boolean z2 = ooo0oo0oo0oo0o0oo0OoO0O0O0O0Oo0oO0O0.O0o0oOoOo0oOoO0o0O;
        int i2 = (int) (i * (z ? z2 ? 0.6f : 0.4f : z2 ? 0.375f : 0.125f));
        return z2 ? Math.min(i2, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O((Context) this.o0OoO0oO0oOoO0O0oO, 800)) : i2;
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = (com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO) this.o0OoO0oO0oOoO0O0oO;
        if (o0ooo0oo0oooo0o0oo == null) {
            return;
        }
        String str = o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0;
        if (str != null) {
            if (str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19907), new byte[]{107, 36, 123, 106}))) {
                o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9964), new byte[]{13, 34, 13, 44});
                return;
            }
        }
        if (str != null) {
            if (str.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2099, new byte[]{-46, 101, 105, 98, 52, -7}))) {
                o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22564), new byte[]{-7, 71, -7, 75});
            }
        }
    }

    public String oO0Oo0o0oO0o0Oo0Oo(String str) {
        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0OOo0OoO0O0oO0o0oOo = oOo0OoO0O0oO0o0oOo(str, true);
        if (ooo0oo0oo0oo0o0oo0OOo0OoO0O0oO0o0oOo != null) {
            return ooo0oo0oo0oo0o0oo0OOo0OoO0O0oO0o0oOo.oO0o0O0O0o0o0oOo0o();
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7098, new byte[0]);
    }

    @Override // com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo
    public void oO0OoOoO0o0Oo0Oo0o(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0, int i) {
        StringBuilder sb = (StringBuilder) this.o0OoO0oO0oOoO0O0oO;
        if (o0oooooo0o0oooooo0 instanceof com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.OoO0oOoO0O0Oo0oO0o) {
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.OoO0oOoO0O0Oo0oO0o ooO0oOoO0O0Oo0oO0o = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.OoO0oOoO0O0Oo0oO0o) o0oooooo0o0oooooo0;
            String strO0OoO0o0o0oOo0oO0O = ooO0oOoO0O0Oo0oO0o.O0OoO0o0o0oOo0oO0O();
            if (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0.OoO0O0Oo0o0OoOoO0O(ooO0oOoO0O0Oo0oO0o.o0OoO0oO0oOoO0O0oO) || (ooO0oOoO0O0Oo0oO0o instanceof com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.O0o0oOoOo0oOoO0o0O)) {
                sb.append(strO0OoO0o0o0oOo0oO0O);
                return;
            } else {
                com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(sb, strO0OoO0o0o0oOo0oO0O, com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.OoO0oOoO0O0Oo0oO0o.o0oO0oO0O0oO0O0O0o(sb));
                return;
            }
        }
        if (o0oooooo0o0oooooo0 instanceof com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) {
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0;
            if (sb.length() > 0) {
                o0Oo0oO0o0oO0OoO0o o0oo0oo0o0oo0ooo0o = oooo0o0o0o0oooooo0.O0o0oOoOo0oOoO0o0O;
                if ((o0oo0oo0o0oo0ooo0o.O0OoO0OoOoOo0oO0oO || o0oo0oo0o0oo0ooo0o.oOo0Oo0oO0Oo0O0Oo0.equals("br")) && !com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.OoO0oOoO0O0Oo0oO0o.o0oO0oO0O0oO0O0O0o(sb)) {
                    sb.append(' ');
                }
            }
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ String oO0o0O0O0o0o0oOo0o() {
        return com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0();
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ boolean oO0o0o0O0O0oOoOo0o() {
        return false;
    }

    public com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oO0oO0oO0O0Oo0OoO0(List list) {
        String message;
        if (list == null || list.isEmpty()) {
            return o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5610, new byte[]{87, -45, 76, 65, -107, -117, -29, 31, 14, 103, -38, 84}));
        }
        try {
            ArrayList arrayListO0OoO0o0o0oOo0oO0O = O0OoO0o0o0oOo0oO0O(list, true);
            if (arrayListO0OoO0o0o0oOo0oO0O.isEmpty()) {
                return o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1097), new byte[]{-73, 63, 59, 51, 37, 72, 8, 50, 72, 46, -11, -127, 61, -60, 90, -15, -28, 8}));
            }
            ArrayList arrayListO0OoOoOo0o0OoOo0oO = o0OoOoOo0o0OoOo0oO(arrayListO0OoO0o0o0oOo0oO0O);
            if (arrayListO0OoOoOo0o0OoOo0oO.isEmpty()) {
                return o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24264, new byte[]{-86, -116, 68, 68, -86, 52, -97, -107, -98, 77, -87, 14, -88, -98, -105, 51, -126, -3, -88, 40, -125, 90, 50, -95, -98, 69, 77, 86, -108, -103, -88, -31}));
            }
            OoO0OoOoOo0o0oO0O0(arrayListO0OoOoOo0o0OoOo0oO);
            oO0o0O0oOoOoO0OoOo(arrayListO0OoOoOo0o0OoOo0oO);
            return Oo0O0o0oO0o0oOoOo0(arrayListO0OoOoOo0o0OoOo0oO);
        } catch (Throwable th) {
            SpiderDebug.log(th);
            if (th.getMessage() == null) {
                message = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17167), new byte[]{43, -72, -59, -54, -5, 104, 47, 125});
            } else {
                message = th.getMessage();
            }
            return o0OoOo0O0o0OoOoOoO(message);
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void oO0oO0oOo0oO0oO0Oo() {
        ((com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO) this.o0OoO0oO0oOoO0O0oO).O0oOoOoO0O0O0O0o0O();
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public String oOo0Oo0oO0Oo0O0Oo0() {
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2043, new byte[0]);
    }

    public oOo0Oo0oO0Oo0O0Oo0 oOo0OoO0O0oO0o0oOo(String str, boolean z) {
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO) this.o0OoO0oO0oOoO0O0oO;
        for (oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 : ((LinkedHashMap) o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO).values()) {
            o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0oooOo0OoO0O0o0OoO0O0o = ((O0O0o0OoOo0oO0oO0o) o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0).Oo0OoO0O0o0OoO0O0o(ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o());
            if (!z || o0o0o0oooo0ooo0oooOo0OoO0O0o0OoO0O0o.oOo0Oo0oO0Oo0O0Oo0) {
                if (ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO(str)) {
                    return ooo0oo0oo0oo0o0oo0;
                }
            }
        }
        return null;
    }

    public void oOo0oO0oOo0Oo0o0oO(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        ArrayList arrayList = (ArrayList) this.o0OoO0oO0oOoO0O0oO;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = (com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo) obj;
            int i2 = 1;
            o0o0oo0o0oo0o0o0oo.O0oOoO0O0Oo0OoOo0o = true;
            try {
                if (o0ooo0oo0oooo0o0oo instanceof com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoOoOo0O0OoOoOo0) {
                    com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = (com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoOoOo0O0OoOoOo0) o0ooo0oo0oooo0o0oo;
                    Boolean bool = o0oooooo0o0oooooo0.O0OoO0OoOoOo0oO0oO;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0;
                    int i3 = o0oooooo0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0;
                    if (i3 < 0) {
                        o0O0o0OoOo0oO0oO0o.getClass();
                    } else if (i3 < o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O.size()) {
                        o0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0.smoothScrollTo(o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O() * i3, 0);
                        if (zBooleanValue) {
                            o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O.postDelayed(new com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.o0o0oO0o0O0O0OoOo0(o0O0o0OoOo0oO0oO0o, i3, i2), 200L);
                        }
                    }
                } else if (!(o0ooo0oo0oooo0o0oo instanceof com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0O0oO0O0oO0O0o0Oo) && (o0ooo0oo0oooo0o0oo instanceof o0o0o0OoOo0o0oO0oO)) {
                    o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0();
                }
                o0o0oo0o0oo0o0o0oo.O0oOoO0O0Oo0OoOo0o = false;
            } catch (Throwable th) {
                o0o0oo0o0oo0o0o0oo.O0oOoO0O0Oo0OoOo0o = false;
                throw th;
            }
        }
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo oOoO0O0O0o0oOoOoO0() {
        return new com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9637), new byte[]{-112, 87, -112, 72, -112, 89, -112, 80, -112, 77}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2796, new byte[]{-99, 62, 116, -13, 117, 105, 94, -36}), -11890462, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5486, new byte[]{91, 47, 64, -47, -78, 49, -90, -93, -113, -115, -75, 97, -113, -41}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19775), new byte[]{71, 79, -92, -17, -76, 83, -82, 57, -96, 67, -119, 109}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23864), new byte[0]), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2373, new byte[]{-128, -15, -128, -10, -128, -29, -128, -11, -128, -23, -128, -27}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22626, new byte[]{-123, 58, -123, 33, -123, 37, -123, 43, -123, 32}));
    }

    public /* synthetic */ O0O0o0OoOo0oO0oO0o(Object obj) {
        this.o0OoO0oO0oOoO0O0oO = obj;
    }

    public O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0) {
        this.o0OoO0oO0oOoO0O0oO = new OoO0oO0O0oO0O0oO0o(0, 0);
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void O0oOoO0O0Oo0OoOo0o() {
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public void cancel() {
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void O0oOo0OoOo0o0o0o0o(com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo) {
    }

    @Override // com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO
    public /* synthetic */ void o0OoOoOo0O0OoOoOo0(boolean z) {
    }
}
