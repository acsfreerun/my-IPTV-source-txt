package com.github.catvod.spider.merge.l1lIl1l1IlIlIl1l1I;

import com.github.catvod.crawler.Spider;
import java.security.SecureRandom;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import okhttp3.Dns;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-2c328b4fba8f84a8f79c028d0fea75ad8042b0102ca9f007d9f36dec6ef88669 */
/* loaded from: classes.dex */
public final class Il1I1Il1lIlIlIlIl1 {
    public OkHttpClient l1lIl1l1IlIlIl1l1I;

    public static String l1l1I1l1l1l1Il1Il1(String str, Map map) {
        Response responseL1lIl1l1IlIlIl1l1I = l1lIl1l1IlIlIl1l1I(str, map);
        try {
            ResponseBody responseBodyBody = responseL1lIl1l1IlIlIl1l1I.body();
            String strString = responseBodyBody == null ? "" : responseBodyBody.string();
            responseL1lIl1l1IlIlIl1l1I.close();
            return strString;
        } catch (Throwable th) {
            if (responseL1lIl1l1IlIlIl1l1I != null) {
                try {
                    responseL1lIl1l1IlIlIl1l1I.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static Response l1lIl1l1IlIlIl1l1I(String str, Map map) {
        Dns dnsSafeDns;
        OkHttpClient okHttpClientClient;
        Request.Builder builderUrl = new Request.Builder().url(str);
        if (map != null) {
            builderUrl.headers(Headers.of(map));
        }
        try {
            okHttpClientClient = Spider.client();
            Objects.requireNonNull(okHttpClientClient);
        } catch (Throwable unused) {
            Il1I1Il1lIlIlIlIl1 il1I1Il1lIlIlIlIl1 = I1Il1lIlIlIl1Il1l1.l1lIl1l1IlIlIl1l1I;
            OkHttpClient okHttpClientBuild = il1I1Il1lIlIlIlIl1.l1lIl1l1IlIlIl1l1I;
            if (okHttpClientBuild == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                try {
                    dnsSafeDns = Spider.safeDns();
                    Objects.requireNonNull(dnsSafeDns);
                } catch (Throwable unused2) {
                    dnsSafeDns = Dns.SYSTEM;
                }
                OkHttpClient.Builder builderDns = builder.dns(dnsSafeDns);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                OkHttpClient.Builder builderHostnameVerifier = builderDns.connectTimeout(15000L, timeUnit).readTimeout(15000L, timeUnit).writeTimeout(15000L, timeUnit).hostnameVerifier(new l1IlIlIlIl1l1l1I1I());
                SSLContext sSLContext = null;
                try {
                    SSLContext sSLContext2 = SSLContext.getInstance("TLS");
                    sSLContext2.init(null, new TrustManager[]{new IlI1lIl1I1Il1l1I1l()}, new SecureRandom());
                    sSLContext = sSLContext2;
                } catch (Throwable unused3) {
                }
                okHttpClientBuild = builderHostnameVerifier.sslSocketFactory(sSLContext.getSocketFactory(), new IlI1lIl1I1Il1l1I1l()).build();
                il1I1Il1lIlIlIlIl1.l1lIl1l1IlIlIl1l1I = okHttpClientBuild;
            }
            okHttpClientClient = okHttpClientBuild;
        }
        return okHttpClientClient.newCall(builderUrl.build()).execute();
    }
}
