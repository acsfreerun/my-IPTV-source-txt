package com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class oO0o0O0O0o0o0oOo0o {
    public static final MediaType o0OoO0oO0oOoO0O0oO = MediaType.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19742), new byte[]{-95, -105, 80, -117, -88, 13, 84, 82, -86, 118, -43, 108, -22, -26, 117, 55, -70, -56, 93, 63, 46, -58, 23, 123, -117, -59, 69, -74, 34, -98, 17, 16, -120, -50, 68, 112, -94, 93, -47, 99, 104, -7, 52, 32, 26, 67, -115, 124}));

    public static O0o0oOoOo0oOoO0o0O O0OoO0OoOoOo0oO0oO(Request request) {
        String strString;
        try {
            Response responseExecute = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.OoO0oO0O0oO0O0oO0o().newCall(request).execute();
            try {
                if (responseExecute.body() == null) {
                    strString = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4445, new byte[0]);
                } else {
                    strString = responseExecute.body().string();
                }
                O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = new O0o0oOoOo0oOoO0o0O(responseExecute.code(), strString, responseExecute.headers().toMultimap());
                responseExecute.close();
                return o0o0oOoOo0oOoO0o0O;
            } finally {
            }
        } catch (IOException unused) {
            return new O0o0oOoOo0oOoO0o0O();
        }
    }

    public static Request.Builder o0OoO0oO0oOoO0O0oO(String str, HashMap map) {
        Request.Builder builderUrl = new Request.Builder().url(str);
        builderUrl.headers(Headers.of(map));
        return builderUrl;
    }

    public static O0o0oOoOo0oOoO0o0O oOo0Oo0oO0Oo0O0Oo0(String str, File file, HashMap map) {
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O;
        try {
            Response responseExecute = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.OoO0oO0O0oO0O0oO0o().newCall(o0OoO0oO0oOoO0O0oO(str, map).get().build()).execute();
            try {
                if (!responseExecute.isSuccessful() || responseExecute.body() == null) {
                    o0o0oOoOo0oOoO0o0O = new O0o0oOoOo0oOoO0o0O(responseExecute.code(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12405, new byte[0]), responseExecute.headers().toMultimap());
                } else {
                    File parentFile = file.getParentFile();
                    if (parentFile != null && !parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(responseExecute.body().byteStream(), file);
                    o0o0oOoOo0oOoO0o0O = new O0o0oOoOo0oOoO0o0O(responseExecute.code(), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11740, new byte[0]), responseExecute.headers().toMultimap());
                }
                responseExecute.close();
                return o0o0oOoOo0oOoO0o0O;
            } finally {
            }
        } catch (IOException unused) {
            return new O0o0oOoOo0oOoO0o0O();
        }
    }
}
