package com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.spider.MyCrypto;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.NoSuchPaddingException;
import okhttp3.HttpUrl;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoO0oO0oOoO0O0oO {
    public String O0O0o0OoOo0oO0oO0o;
    public O0OoO0OoOoOo0oO0oO O0OoO0OoOoOo0oO0oO;
    public oOo0Oo0oO0Oo0O0Oo0 O0o0oOoOo0oOoO0o0O;
    public byte[] O0oOoOoO0O0O0O0o0O;
    public HttpUrl o0OoO0oO0oOoO0O0oO;
    public String o0o0o0oOoO0oOo0OoO;
    public String o0o0oO0o0O0O0OoOo0;
    public long oO0O0O0O0oOoO0O0Oo;
    public String oO0o0O0O0o0o0oOo0o;
    public final LinkedHashMap oOo0Oo0oO0Oo0O0Oo0 = new LinkedHashMap();
    public int oOoO0O0O0o0oOoOoO0;

    public static String O0OoO0OoOoOo0oO0oO(String str, LinkedHashMap linkedHashMap) {
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((String) entry.getKey()).equalsIgnoreCase(str)) {
                return (String) entry.getValue();
            }
        }
        return null;
    }

    public static JsonElement o0OoO0oO0oOoO0O0oO(String str) {
        JsonElement jsonElementO0o0o0oOoO0oOo0OoO = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(str);
        if (jsonElementO0o0o0oOoO0oOo0OoO.isJsonObject()) {
            JsonObject asJsonObject = jsonElementO0o0o0oOoO0oOo0OoO.getAsJsonObject();
            if (asJsonObject.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2495, new byte[]{116, 28, 116, 17, 116, 25, 116, 25}))) {
                if (asJsonObject.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19588), new byte[]{-83, -27, -83, -23, -83, -30, -83, -29})).getAsInt() != 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21131), new byte[]{-71, 99, -36, -63, -18, 1, -9, 4}));
                    sb.append(asJsonObject.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5065), new byte[]{-37, -95, 109, -114, 54, -108, -101, 29})));
                    String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11678, new byte[]{18, 44, 18, 55});
                    String strOO0o0O0O0o0o0oOo0o = oO0o0O0O0o0o0oOo0o(asJsonObject, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7712), new byte[]{-118, 73, 69, 97, 34, -18}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5794, new byte[0]));
                    sb.append(strO0o0oO0o0O0O0OoOo0);
                    sb.append(strOO0o0O0O0o0o0oOo0o);
                    throw new IllegalStateException(sb.toString());
                }
            }
        }
        return jsonElementO0o0o0oOoO0oOo0OoO;
    }

    public static byte[] o0o0o0oOoO0oOo0OoO(byte[] bArr) throws IOException {
        if (bArr.length < 2 || bArr[0] != 31 || bArr[1] != -117) {
            return bArr;
        }
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int i = gZIPInputStream.read(bArr2);
                    if (i == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        gZIPInputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                gZIPInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String oO0o0O0O0o0o0oOo0o(JsonObject jsonObject, String str, String str2) {
        return (!jsonObject.has(str) || jsonObject.get(str).isJsonNull() || jsonObject.get(str).getAsString().isEmpty()) ? str2 : jsonObject.get(str).getAsString();
    }

    public static com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO oOo0Oo0oO0Oo0O0Oo0(String str, HttpUrl httpUrl, byte[] bArr, LinkedHashMap linkedHashMap) throws IOException {
        int i = 2;
        if (str.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24600), new byte[]{-67, 14, 94, -32, 47, 4, 23, -1}))) {
            com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OOOo0oOoOo0Oo0Oo0O0 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.oOo0oOoOo0Oo0Oo0O0(httpUrl.toString(), bArr, linkedHashMap);
            int i2 = o0o0oOoOo0oOoO0o0OOOo0oOoOo0Oo0Oo0O0.o0OoO0oO0oOoO0O0oO;
            if (i2 < 200 || i2 >= 300) {
                throw new IOException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15269), new byte[]{35, -108, 17, -70, -120, -93, -60, 43, -30, 29}) + i2);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : o0o0oOoOo0oOoO0o0OOOo0oOoOo0Oo0Oo0O0.O0o0oOoOo0oOoO0o0O.entrySet()) {
                if (!((List) entry.getValue()).isEmpty()) {
                    linkedHashMap2.put((String) entry.getKey(), (String) ((List) entry.getValue()).get(0));
                }
            }
            byte[] bArr2 = o0o0oOoOo0oOoO0o0OOOo0oOoOo0Oo0Oo0O0.O0OoO0OoOoOo0oO0oO;
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            return new com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO(bArr2, linkedHashMap2, i);
        }
        Response responseO0OoO0oO0oO0o0o0o0 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(httpUrl.toString(), linkedHashMap);
        try {
            if (!responseO0OoO0oO0oO0o0o0o0.isSuccessful()) {
                throw new IOException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25668, new byte[]{-11, 88, -11, 68, -11, 68, -11, 64, -11, 48}) + responseO0OoO0oO0oO0o0o0o0.code());
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (String str2 : responseO0OoO0oO0oO0o0o0o0.headers().names()) {
                linkedHashMap3.put(str2, responseO0OoO0oO0oO0o0o0o0.header(str2));
            }
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = new com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO(responseO0OoO0oO0oO0o0o0o0.body().bytes(), linkedHashMap3, i);
            responseO0OoO0oO0oO0o0o0o0.close();
            return o0ooo0oo0oooo0o0oo;
        } catch (Throwable th) {
            if (responseO0OoO0oO0oO0o0o0o0 != null) {
                try {
                    responseO0OoO0oO0oO0o0o0o0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final HttpUrl O0O0o0OoOo0oO0oO0o(String str) {
        return this.o0OoO0oO0oOoO0O0oO.resolve(str).newBuilder().fragment((String) null).build();
    }

    public final void O0o0oOoOo0oOoO0o0O(JSONObject jSONObject) throws IllegalStateException, JSONException, NoSuchAlgorithmException, InvalidKeyException {
        String string = jSONObject.getString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25107, new byte[]{93, 35, 93, 36, 93, 56, 93, 63}));
        String string2 = jSONObject.getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28889), new byte[]{61, -117, 61, -101, 61, -104, 61, -70, 61, -121, 61, -120, 61, -126}));
        String string3 = jSONObject.getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1095), new byte[]{117, -4, 117, -20, 117, -17, 117, -43, 117, -4, 117, -31}));
        String string4 = jSONObject.getString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29608, new byte[]{116, -13, 58, 57, 29, 84, 14, -60, 7, 44, 3, -42, 1, -95, 0, -128, -128, 27, 64, 84}));
        String string5 = jSONObject.getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27783), new byte[]{-99, -2, -99, -8, -99, -32, -99, -5, -99, -31, -99, -28, -99, -17, -99, -40, -99, -19, -99, -30, -99, -42, -99, -11, -99, -17, -99, -18, -99, -28}));
        this.o0OoO0oO0oOoO0O0oO = HttpUrl.get(string);
        this.O0OoO0OoOoOo0oO0oO = new O0OoO0OoOoOo0oO0oO(string3);
        LinkedHashMap linkedHashMap = this.oOo0Oo0oO0Oo0O0Oo0;
        linkedHashMap.clear();
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26625), new byte[]{-107, 86, -107, 113, -107, 100, -107, 114, -107, 42, -107, 71, -107, 98, -107, 97, -107, 101, -107, 126}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4679, new byte[]{-123, -69, -123, -98, -123, -115, -123, -117, -123, -48, -123, -52, -123, -47, -123, -50, -123, -52, -123, -33, -123, -41, -123, -101, -123, -98, -123, -115, -123, -117, -123, -59, -123, -106, -123, -112, -123, -42}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13684, new byte[]{-34, -75, -34, -31, -34, -82, -34, -66, -34, -71, -34, -27, -34, -72, -34, -93, -34, -94, -34, -86}), string2);
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4017), new byte[]{-110, 4, -110, 80, -110, 26, -110, 26, -110, 14, -110, 16, -110, 25, -110, 30, -110, 89, -110, 19, -110, 6}), (String) this.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0);
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22489), new byte[]{0, -109, 0, -58, 0, -118, 0, -101, 0, -101, 0, -58, 0, -128, 0, -114, 0, -110}), string3);
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24489, new byte[]{99, -58, -79, -14, -40, -114, 108, 7, -74, 75, -37, 48, -19, -8, 118, -94, 59, 17, 29, -62, 14, -79, -121, 3, -61, -40}), string4);
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10343), new byte[]{3, -46, 3, -121, 3, -50, 3, -49, 3, -36, 3, -61, 3, -55, 3, -49, 3, -121, 3, -61, 3, -50}), (String) this.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO);
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9679), new byte[]{68, 46, 68, 122, 68, 36, 68, 57, 68, 51, 68, 39, 68, 54, 68, 62, 68, 44, 68, 50}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18865, new byte[]{112, -59, 56, 60, 28, 77, -114, 102, -57, 101, -29, -20, 113, -90}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20374), new byte[]{-126, -18, -126, -69, -126, -14, -126, -13, -126, -32, -126, -1, -126, -11, -126, -13, -126, -69, -126, -16, -126, -26, -126, -69, -126, -32, -126, -13, -126, -28}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16802, new byte[]{-25, -105}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22651, new byte[]{-78, 40, 89, 5, 44, -18, -106, 51, -53, 8, -27, -11, 114, -68, 57, 5, 28, -64, -114, 61, 71, 1, -93, -32}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16751, new byte[]{-86, -14}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17823, new byte[]{120, -65, 120, -21, 120, -95, 120, -95, 120, -75, 120, -85, 120, -94, 120, -91, 120, -30, 120, -85, 120, -93, 120, -70}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24041), new byte[]{106, -95}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 432, new byte[]{-43, -108, -22, -37, 117, 31, -70, -40, 93, 40, 46, -58, 23, 52, 11, -50, -123, -8, 66, -121, 33, 26, -112, -34, 72, 56, -92, 66}), Build.MANUFACTURER + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17523), new byte[]{71, 70}) + Build.MODEL);
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7058, new byte[]{60, 14, 60, 90, 60, 14, 60, 12, 60, 95, 60, 1, 60, 5, 60, 31, 60, 10, 60, 22, 60, 17, 60, 24, 60, 87, 60, 8, 60, 17, 60, 30}), string2);
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17155, new byte[]{70, 46, 70, 122, 70, 46, 70, 44, 70, 127, 70, 33, 70, 37, 70, 63, 70, 42, 70, 54, 70, 49, 70, 56, 70, 119, 70, 43, 70, 42, 70, 54, 70, 41, 70, 33}), string5);
        o0OoO0oO0oOoO0O0oO(O0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o((byte[]) oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16045, new byte[]{125, 11, 125, 9, 125, 24}), O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6980, new byte[]{-112, -114, -112, -63, -112, -45, -112, -53, -112, -118, -112, -46, -112, -106, -112, -119, -112, -33, -112, -51, -112, -39, -112, -39, -112, -60, -112, -61, -112, -63})), new byte[0], linkedHashMap).oOo0Oo0oO0Oo0O0Oo0));
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strO0o0oOoOo0oOoO0o0O = O0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O(O0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O(8));
        JsonObject jsonObject = new JsonObject();
        String strOoO0O0OoOo0oOoO0Oo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(string3.concat(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28863, new byte[]{-30, 69, -15, 96, -8, -9, -4, 28, -2, 85, 127, 127, 63, -29, -97, -95, -49, -116})));
        if (!TextUtils.isEmpty(strOoO0O0OoOo0oOoO0Oo)) {
            jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12275), new byte[]{-1, -111, 127, -108, 63, -106, 31, -103, -113, -119, -57, -96, 99, -117, 49, -112, 24, -108, 12, 26, 6, 81}), strOoO0O0OoOo0oOoO0Oo);
        }
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1199, new byte[]{89, 17, 89, 17, 89, 1, 89, 31, 89, 18, 89, 21, 89, 44, 89, 27, 89, 25}), (String) this.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23204, new byte[]{11, -3, 11, -31, 11, -20, 11, -7, 11, -21, 11, -30, 11, -1, 11, -32}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18985, new byte[]{1, 64, 1, 79, 1, 69, 1, 83, 1, 78, 1, 72, 1, 69}));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25813), new byte[]{49, -81, 49, -65, 49, -68, 49, -110, 49, -68, 49, -82, 49, -70, 49, -70, 49, -81, 49, -88, 49, -86}), string4);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25395, new byte[]{103, -65, -77, -110, -39, -111, 108, -107, -74, 21, -37, 93, -19, -64, -10, -92, -5, 2, -3, -54}), (String) this.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10086, new byte[]{-24, -113, -24, -119}), Long.valueOf(jCurrentTimeMillis));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3585), new byte[]{-13, -95, -13, -95, -13, -93, -13, -81, -13, -82}), strO0o0oOoOo0oOoO0o0O);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21275), new byte[]{41, -128, -108, -121, -54, 21, 101, 73}), 2);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32089), new byte[]{42, 76, 42, 75, 42, 80, 42, 74, 42, 87, 42, 83, 42, 91, 42, 97, 42, 77, 42, 87, 42, 89}), string2);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10721, new byte[]{16, -98, -120, 3, 68, 85, -94, 105, -47, 103, 104, -22, 52, 38, -102, 126, 77, 99, 38, -31, -109, 35, -55, -3, -28, -95, -14, 26, 121, 91, 60, -11, -98, 43}), string5);
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21094), new byte[]{86, 37, 43, 88, 21, -6, 10, -91, -123, 3}), O0o0oOoOo0oOoO0o0O.o0o0o0oOoO0oOo0OoO((PrivateKey) this.O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21204), new byte[]{19, -112, 19, -109, 19, -57, 19, -114, 19, -113, 19, -100, 19, -125, 19, -119, 19, -113, 19, -57, 19, -104, 19, -113, 19, -115, 19, -57, 19, -100, 19, -37}), (String) this.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3861), new byte[]{9, -47, -124, -74, -62, 8, -31, 68, 112, -12, 56, 36, -100, 66}), string4, (String) this.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O, Long.valueOf(jCurrentTimeMillis), strO0o0oOoOo0oOoO0o0O));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8967, new byte[]{52, -98, 52, -78, 52, -77, 52, -87, 52, -72, 52, -77, 52, -87, 52, -16, 52, -119, 52, -92, 52, -83, 52, -72}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10181, new byte[]{-82, 56, -82, 40, -82, 43, -82, 54, -82, 52, -82, 63, -82, 62, -82, 42, -82, 56, -82, 63, -82, 61, -82, 125, -82, 63, -82, 39, -82, 56, -82, 56, -82, 114, -82, 104, -82, 40, -82, 34, -82, 44, -82, 62, -82, 60, -82, 43, -82, 53, -82, 125, -82, 54, -82, 54, -82, 35, -82, 105, -82, 127}));
        JsonObject asJsonObject = o0OoO0oO0oOoO0O0oO(O0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o((byte[]) oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3642), new byte[]{36, 119, -110, 92, -55, 90, 100, -48}), O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22702, new byte[]{29, -84, 29, -30, 29, -13, 29, -22, 29, -84, 29, -11, 29, -78, 29, -84, 29, -16, 29, -26, 29, -32, 29, -10, 29, -15, 29, -22, 29, -9, 29, -6, 29, -84, 29, -25, 29, -26, 29, -11, 29, -22, 29, -32, 29, -26})), jsonObject.toString().getBytes(StandardCharsets.UTF_8), linkedHashMap2).oOo0Oo0oO0Oo0O0Oo0)).getAsJsonObject().getAsJsonObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12672), new byte[]{125, -33, -66, -68, -33, 26, -17, -42}));
        byte[] bArrDecode = Base64.decode(asJsonObject.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19561, new byte[]{-99, 81, -99, 70, -99, 82, -99, 87, -99, 67, -99, 85, -99, 123, -99, 85, -99, 95, -99, 73})).getAsString(), 2);
        KeyAgreement keyAgreement = KeyAgreement.getInstance(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16207, new byte[]{-75, -24, 90, -107, -83, 47, -42, -3}));
        keyAgreement.init((PrivateKey) this.O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O);
        keyAgreement.doPhase(KeyFactory.getInstance(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 154, new byte[]{55, 13, 55, 10})).generatePublic(new X509EncodedKeySpec(bArrDecode)), true);
        String strOoOo0Oo0Oo0o0o0Oo0 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{12, 3, 6, 93, 3, 111}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18996), asJsonObject);
        byte[] bArrGenerateSecret = keyAgreement.generateSecret();
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = this.O0OoO0OoOoOo0oO0oO;
        JsonObject asJsonObject2 = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(O0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o(oOo0Oo0oO0Oo0O0Oo0.O0OoOoO0OoO0o0O0Oo(strOoOo0Oo0Oo0o0o0Oo0, bArrGenerateSecret, (String) o0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO, O0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O(MyCrypto.sha256((byte[]) o0OoO0OoOoOo0oO0oO.o0o0o0oOoO0oOo0OoO))))).getAsJsonObject();
        String strOoO0oOoO0O0Oo0oO0o = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-108, -21, -108, -25, -108, -31, -108, -24, -108, -3}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28035), asJsonObject2);
        if (!strOoO0oOoO0O0Oo0oO0o.equals(asJsonObject.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2507, new byte[]{-100, 106, -100, 102, -100, 96, -100, 105, -100, 124})).getAsString())) {
            throw new SecurityException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20654), new byte[]{-9, -115, -9, -69, -9, -70, -9, -75, -9, -88, -9, -82, -9, -85, -9, -71, -9, -93, -9, -65, -9, -70, -9, -70, -9, -13, -9, -77, -9, -67, -9, -71, -9, -82, -9, -67, -9, -19, -9, -95, -9, -94, -9, -71, -9, -92, -9, -87, -9, -77, -9, -91, -9, -83}));
        }
        this.O0oOoOoO0O0O0O0o0O = O0o0oOoOo0oOoO0o0O.oO0o0O0O0o0o0oOo0o(asJsonObject2.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24969, new byte[]{92, -5, 46, 45, -105, 93})).getAsString());
        this.O0O0o0OoOo0oO0oO0o = strOoO0oOoO0O0Oo0oO0o;
        this.oO0o0O0O0o0o0oOo0o = oO0o0O0O0o0o0oOo0o(asJsonObject2, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3758), new byte[]{-87, 8, -87, 11, -87, 5}), this.O0O0o0OoOo0oO0oO0o);
        this.o0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{-118, -25, -59, 38, 98, -49, 49, 55, 24, -57}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16847, asJsonObject);
        long asLong = asJsonObject.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11957), new byte[]{-69, 95, -69, 67, -69, 72})).getAsLong() - (System.currentTimeMillis() / 1000);
        if (asLong > 0 && !TextUtils.isEmpty(this.o0o0o0oOoO0oOo0OoO)) {
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0o0o0OoOo0oO0o0O(string3.concat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27201), new byte[]{23, 24, 23, 43, 23, 52, 23, 27, 23, 55, 23, 45, 23, 42, 23, 37, 23, 33})), this.o0o0o0oOoO0oOo0OoO, asLong * 1000);
        }
        this.o0o0oO0o0O0O0OoOo0 = oO0o0O0O0o0o0oOo0o(asJsonObject2, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-458), new byte[]{83, -67, 41, -121, 20, -112, 10, 31}), oO0o0O0O0o0o0oOo0o(asJsonObject, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1217), new byte[]{-40, 60, -20, 71, 118, 112, -69, 111}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-656), new byte[]{20, 17, -118, 93, 69, 111})));
        this.oOoO0O0O0o0oOoOoO0 = Integer.parseInt(oO0o0O0O0o0o0oOo0o(asJsonObject2, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31158), new byte[]{-12, -79, -12, -66, -12, -68}), oO0o0O0O0o0o0oOo0o(asJsonObject, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4257), new byte[]{50, 30, -103, 94, 76, -5}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31382, new byte[]{-50, 52}))));
        this.oO0O0O0O0oOoO0O0Oo = Long.parseLong(oO0o0O0O0o0o0oOo0o(asJsonObject2, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13733, new byte[]{102, 57, 102, 55, 102, 43, 102, 13, 102, 55, 102, 42, 102, 34}), oO0o0O0O0o0o0oOo0o(asJsonObject, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12367, new byte[]{-83, -105, -83, -104, -83, -121, -83, -96, -83, -99, -83, -127, -83, -118}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-32453), new byte[]{11, -38}))));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30166, new byte[]{-64, -54, -64, -60, -64, -40}), O0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O(this.O0oOoOoO0O0O0O0o0O));
        jsonObject2.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-32751), new byte[]{94, -93, 94, -81, 94, -87, 94, -96, 94, -75}), this.O0O0o0OoOo0oO0oO0o);
        jsonObject2.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17872, new byte[]{-105, -13, -53, -91, 101, -126}), this.oO0o0O0O0o0o0oOo0o);
        jsonObject2.addProperty(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1277), new byte[]{27, 29, 27, 6, 27, 2, 27, 12, 27, 7}), this.o0o0o0oOoO0oOo0OoO);
        jsonObject2.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27150), new byte[]{-94, 52, 81, 67, -88, -14, -44, 46}), this.o0o0oO0o0O0O0OoOo0);
        jsonObject2.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18872), new byte[]{-38, -100, -38, -110, -38, -109}), Integer.valueOf(this.oOoO0O0O0o0oOoOoO0));
        jsonObject2.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22599, new byte[]{14, 37, 7, 66, -125, -22, -63, -106, 96, -127, 48, 10, -104, 73}), Long.valueOf(this.oO0O0O0O0oOoO0O0Oo));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO);
        String strO0OoOoO0OoO0o0O0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{111, -40, 111, -112, 111, -123, 111, -110, 111, -107, 111, -114, 111, -117, 111, -117}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12370), sb);
        String string6 = jsonObject2.toString();
        long j = this.oO0O0O0O0oOoO0O0Oo;
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oO0o0o0OoOo0oO0o0O(strO0OoOoO0OoO0o0O0Oo, string6, j > 0 ? Math.max(1L, (j * 1000) - System.currentTimeMillis()) : 0L);
        this.O0o0oOoOo0oOoO0o0O = new oOo0Oo0oO0Oo0O0Oo0(this.O0oOoOoO0O0O0O0o0O, this.O0O0o0OoOo0oO0oO0o, this.oO0o0O0O0o0o0oOo0o);
    }

    public final JsonElement O0oOoOoO0O0O0O0o0O(String str, HttpUrl httpUrl, byte[] bArr, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException, NumberFormatException, InvalidAlgorithmParameterException {
        String str3;
        byte[] bArrOo0Oo0o0O0Oo0O0O0o;
        byte[] bArrO0o0o0oOoO0oOo0OoO;
        String strO0o0oO0o0O0O0OoOo0;
        String str4;
        String strO0o0oO0o0O0O0OoOo02 = str2;
        int i = this.oOoO0O0O0o0oOoOoO0;
        StringBuilder sb = new StringBuilder();
        sb.append(httpUrl.encodedPath());
        sb.append(httpUrl.encodedQuery() == null ? com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13057), new byte[0]) : com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32214, new byte[]{-46, -63}) + httpUrl.encodedQuery());
        String string = sb.toString();
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.oOo0Oo0oO0Oo0O0Oo0);
        if (strO0o0oO0o0O0O0OoOo02 != null) {
            oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = this.O0o0oOoOo0oOoO0o0O;
            String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12982), new byte[]{-74, 47, -37, 75, -19, -26});
            ooo0oo0oo0oo0o0oo0.getClass();
            int iHashCode = strO0o0oO0o0O0O0OoOo02.hashCode();
            if (iHashCode == 96463) {
                if (strO0o0oO0o0O0O0OoOo02.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30011, new byte[]{0, 99, 0, 102, 0, 115}))) {
                    strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3365), new byte[]{-72, -73, -72, -89, -72, -34});
                    str4 = strO0o0oO0o0O0O0OoOo0;
                }
                str4 = strO0o0oO0o0O0O0OoOo02;
            } else if (iHashCode != 97543) {
                if (iHashCode == 102161 && strO0o0oO0o0O0O0OoOo02.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22832, new byte[]{-7, -109, 124, -103, 62, 16}))) {
                    strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10995), new byte[]{41, 97, 41, 124, 41, 10});
                    str4 = strO0o0oO0o0O0O0OoOo0;
                }
                str4 = strO0o0oO0o0O0O0OoOo02;
            } else {
                if (strO0o0oO0o0O0O0OoOo02.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5273, new byte[]{37, 1, 37, 11, 37, 15}))) {
                    strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10761), new byte[]{-35, -102, -35, -103, -35, -126, -35, -15});
                    str4 = strO0o0oO0o0O0O0OoOo0;
                }
                str4 = strO0o0oO0o0O0O0OoOo02;
            }
            str3 = str;
            bArrOo0Oo0o0O0Oo0O0O0o = ooo0oo0oo0oo0o0oo0.Oo0Oo0o0O0Oo0O0O0o(bArr, str4, true, i, strOO0o0O0O0o0o0oOo0o, str3, string);
            linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-725), new byte[]{79, 30, -89, -63, -45, -71, 105, -97, -76, -112, -38, 20, 109, 73, 54, -77, 27, 27, -115, -34, -58, -93, -29, 12}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7526, new byte[]{-115, -6, 70, -67, -93, 22, 81, -33, 40, -80, 20, 15, -118, 87, 69, 111, 34, -28, -111, 41, -56, -51, 100, 126, -78, 71, 89, 119, -84, -2, -42, 32, 107, 86, -75, -68, -38, -69, -19, 16, 118, -64, -69, 60, 93, -51, -82, -69}));
            String strO0o0oO0o0O0O0OoOo03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7500), new byte[]{118, -38, 118, -114, 118, -38, 118, -40, 118, -117, 118, -62, 118, -54, 118, -58});
            int iHashCode2 = strO0o0oO0o0O0O0OoOo02.hashCode();
            if (iHashCode2 != 88740) {
                if (iHashCode2 != 88864) {
                    if (iHashCode2 == 2768814 && strO0o0oO0o0O0O0OoOo02.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2729), new byte[]{-67, 123, -67, 120, -67, 99, -67, 16}))) {
                        strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22523), new byte[]{68, -85, 68, -96, 68, -89});
                    }
                } else if (strO0o0oO0o0O0O0OoOo02.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25765, new byte[]{114, 89, -71, 74, -36, -79}))) {
                    strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10725, new byte[]{-108, -113, -54, 18, -27, 72});
                }
            } else if (strO0o0oO0o0O0O0OoOo02.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23302), new byte[]{-78, -74, -39, 49, 108, -118}))) {
                strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7829, new byte[]{55, 28, 55, 25, 55, 20});
            }
            linkedHashMap.put(strO0o0oO0o0O0O0OoOo03, strO0o0oO0o0O0O0OoOo02);
        } else {
            str3 = str;
            bArrOo0Oo0o0O0Oo0O0O0o = bArr;
        }
        if (i != 0) {
            linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 714, new byte[]{46, 42, 23, 4, -117, -18, -59, -77, -30, -56, -15, 25, -8, -35, -4, 58}), Integer.toString(i));
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strO0O0o0OoOo0oO0oO0o = oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(O0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O(8));
        String strO0O0o0OoOo0oO0oO0o2 = oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(O0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O(8));
        String strO0O0o0OoOo0oO0oO0o3 = oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.sha256(bArrOo0Oo0o0O0Oo0O0O0o));
        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19516, new byte[]{55, 15, 55, 91, 55, 6, 55, 29, 55, 20, 55, 28, 55, 92, 55, 6}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8745), new byte[]{-107, -61}));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32512, new byte[]{102, 26, 102, 79, 102, 6, 102, 7, 102, 20, 102, 11, 102, 1, 102, 7, 102, 79, 102, 22, 102, 13, 102, 9, 102, 7, 102, 12}), this.o0o0o0oOoO0oOo0OoO);
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7813, new byte[]{13, 92, 13, 9, 13, 64, 13, 65, 13, 82, 13, 77, 13, 71, 13, 65, 13, 9, 13, 80, 13, 87}), Long.toString(jCurrentTimeMillis));
        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4079), new byte[]{52, 21, 52, 64, 52, 9, 52, 8, 52, 27, 52, 4, 52, 14, 52, 8, 52, 64, 52, 3, 52, 2, 52, 3, 52, 14, 52, 8}), strO0O0o0OoOo0oO0oO0o);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8260), new byte[]{65, -25, 65, -78, 65, -5, 65, -6, 65, -23, 65, -10, 65, -4, 65, -6, 65, -78, 65, -20, 65, -10, 65, -8});
        PrivateKey privateKey = (PrivateKey) this.O0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O;
        String strOO0o0o0O0O0oOoOo0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4050, new byte[]{-78, 39, -78, 98});
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        Object obj = linkedHashMap.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27496), new byte[]{66, 85, 66, 0, 66, 76, 66, 93, 66, 93, 66, 0, 66, 70, 66, 72, 66, 84}));
        String str5 = (String) this.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO;
        Object obj2 = linkedHashMap.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32122, new byte[]{-112, 100, -112, 49, -112, 108, -112, 112, -112, 125, -112, 104, -112, 122, -112, 115, -112, 110, -112, 113}));
        Object obj3 = linkedHashMap.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24571), new byte[]{86, -18, 86, -70, 86, -11, 86, -27, 86, -30, 86, -66, 86, -26, 86, -12, 86, -20, 86, -20, 86, -11, 86, -14, 86, -12}));
        Object obj4 = linkedHashMap.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18596, new byte[]{25, -47, 25, -124, 25, -51, 25, -52, 25, -33, 25, -64, 25, -54, 25, -52, 25, -124, 25, -52, 25, -57, 25, -33}));
        Object obj5 = linkedHashMap.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31619), new byte[]{-104, -111, -104, -60, -104, -115, -104, -116, -104, -97, -104, -128, -104, -118, -104, -116, -104, -60, -104, -113, -104, -103}));
        String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12211), new byte[0]);
        String str6 = this.o0o0o0oOoO0oOo0OoO;
        Charset charset = StandardCharsets.UTF_8;
        linkedHashMap.put(strOO0o0o0O0O0oOoOo0o, O0o0oOoOo0oOoO0o0O.o0o0o0oOoO0oOo0OoO(privateKey, strOO0o0o0O0O0oOoOo0o2, str3, string, lValueOf, strO0O0o0OoOo0oO0oO0o, strO0O0o0OoOo0oO0oO0o3, obj, str5, obj2, obj3, obj4, obj5, strOO0o0O0O0o0o0oOo0o2, oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.sha256(str6.getBytes(charset)))));
        String strO0o0oO0o0O0O0OoOo04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26923), new byte[]{-64, 83, -64, 7, -64, 83, -64, 81, -64, 2, -64, 79, -64, 93, -64, 92});
        byte[] bArr2 = this.O0oOoOoO0O0O0O0o0O;
        String str7 = this.O0O0o0OoOo0oO0oO0o;
        byte[] bArr3 = bArrOo0Oo0o0O0Oo0O0O0o;
        byte[] bArrO0OoO0OoOoOo0oO0oO = O0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(O0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0(bArr2, i, this.oO0o0O0O0o0o0oOo0o, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4316), new byte[]{-55, 32, -28, -64, 114, 32})), O0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO((com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3817, new byte[]{-117, 53, -59, -34, -30, -2, -15, 4, -8, -52, 124, 104, -66, 81}) + ((String) this.O0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO)).getBytes(charset))));
        StringBuilder sbOO0oO0oOo0oO0oO0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str3);
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{-98, 14}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23254, sbOO0oO0oOo0oO0oO0Oo, string);
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26800, new byte[]{-31, 15}));
        sbOO0oO0oOo0oO0oO0Oo.append(jCurrentTimeMillis);
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-72, -2}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20471, sbOO0oO0oOo0oO0oO0Oo, strO0O0o0OoOo0oO0oO0o2);
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18202, new byte[]{112, 77}));
        sbOO0oO0oOo0oO0oO0Oo.append(strO0O0o0OoOo0oO0oO0o3);
        byte[] bytes = sbOO0oO0oOo0oO0oO0Oo.toString().getBytes(charset);
        StringBuilder sb2 = new StringBuilder();
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{76, -84, 76, -21, 76, -12}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2897), sb2, str7);
        sb2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-12654), new byte[]{111, -100}));
        sb2.append(jCurrentTimeMillis);
        sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6700, new byte[]{91, -86}));
        sb2.append(strO0O0o0OoOo0oO0oO0o2);
        sb2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22278, new byte[]{88, 85}));
        sb2.append(oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(O0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(bArrO0OoO0OoOoOo0oO0oO, bytes))));
        linkedHashMap.put(strO0o0oO0o0O0O0OoOo04, sb2.toString());
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0 = oOo0Oo0oO0Oo0O0Oo0(str3, httpUrl, bArr3, linkedHashMap);
        byte[] bArr4 = (byte[]) o0ooo0oo0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) o0ooo0oo0oooo0o0ooOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO;
        String strO0o0oO0o0O0O0OoOo05 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5852), new byte[]{93, 87, 93, 65, 93, 84, 93, 86});
        String strOO0o0O0O0o0o0oOo0o3 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30922, new byte[0]);
        String strOO0o0O0O0o0o0oOo0o4 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25631, new byte[0]);
        if (oOo0Oo0oO0Oo0O0Oo0.oOo0oO0oOo0Oo0o0oO(bArr4) != null) {
            String strO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27817, new byte[]{39, -108, 39, -63, 39, -106, 39, -107, 39, -63, 39, -121, 39, -119, 39, -107}), linkedHashMap2);
            String strO0OoO0OoOoOo0oO0oO2 = O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2069), new byte[]{-35, -81, -35, -5, -35, -81, -35, -83, -35, -2, -35, -71, -35, -75, -35, -74}), linkedHashMap2);
            if (strO0OoO0OoOoOo0oO0oO != null && !strO0OoO0OoOoOo0oO0oO.equals(this.O0O0o0OoOo0oO0oO0o)) {
                throw new SecurityException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15870, new byte[]{-123, -91, -62, -98, -31, 14, 112, -50, -72, 48, -36, 65, 110, 100, 55, 110, 27, -91, 13, -96, 6, -124, 3, 28, -127, -41, 64, -78, 32, 9, -112, 68, -56, 59, 100, 121, -78, 105, -39, 35, -20, -32, -10, 46, 123, 79, -67, -28, 94, -96, -81, 1, 87, -64, -85, -7, 85, -97, -86, -109, 85, 8, -86, -50, 85, 55, 42, -64, 21, 57}));
            }
            if (strO0OoO0OoOoOo0oO0oO2 == null) {
                int[] iArr = {this.oOoO0O0O0o0oOoOoO0, 0, 1, 2};
                Throwable e = null;
                for (int i2 = 0; i2 < 4; i2++) {
                    boolean z = false;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (iArr[i3] == iArr[i2]) {
                            z = true;
                        }
                    }
                    if (!z) {
                        try {
                            oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo02 = this.O0o0oOoOo0oOoO0o0O;
                            int i4 = iArr[i2];
                            ooo0oo0oo0oo0o0oo02.getClass();
                            bArrO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO(ooo0oo0oo0oo0o0oo02.Oo0Oo0o0O0Oo0O0O0o(bArr4, oOo0Oo0oO0Oo0O0Oo0.oOo0oO0oOo0Oo0o0oO(bArr4), false, i4, strO0o0oO0o0O0O0OoOo05, strOO0o0O0O0o0o0oOo0o3, strOO0o0O0O0o0o0oOo0o4));
                        } catch (SecurityException e2) {
                            e = e2;
                        } catch (AEADBadTagException e3) {
                            e = e3;
                        }
                    }
                }
                throw new SecurityException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25213), new byte[]{103, 41, 103, 5, 103, 13, 103, 17, 103, 79, 103, 15, 103, 24, 103, 24, 103, 11, 103, 7, 103, 15, 103, 20, 103, 14, 103, 5, 103, 4, 103, 16, 103, 18, 103, 21, 103, 23, 103, 88, 103, 25, 103, 31, 103, 20, 103, 16, 103, 22, 103, 22}), e);
            }
            oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo03 = this.O0o0oOoOo0oOoO0o0O;
            int i5 = Integer.parseInt(strO0OoO0OoOoOo0oO0oO2);
            ooo0oo0oo0oo0o0oo03.getClass();
            bArrO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO(ooo0oo0oo0oo0o0oo03.Oo0Oo0o0O0Oo0O0O0o(bArr4, oOo0Oo0oO0Oo0O0Oo0.oOo0oO0oOo0Oo0o0oO(bArr4), false, i5, strO0o0oO0o0O0O0OoOo05, strOO0o0O0O0o0o0oOo0o3, strOO0o0O0O0o0o0oOo0o4));
        } else {
            bArrO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO(bArr4);
        }
        return o0OoO0oO0oOoO0O0oO(O0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o(bArrO0o0o0oOoO0oOo0OoO));
    }
}
