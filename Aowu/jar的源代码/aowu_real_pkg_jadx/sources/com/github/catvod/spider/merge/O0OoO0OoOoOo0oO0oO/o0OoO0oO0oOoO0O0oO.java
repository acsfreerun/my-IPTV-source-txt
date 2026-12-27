package com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO;

import android.app.AlertDialog;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.spider.AiBot;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.MyCrypto;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0o0o0oOoO0oOo0OoO;
import com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.o0OoO0o0Oo0o0o0OoO;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract /* synthetic */ class o0OoO0oO0oOoO0O0oO {
    public static volatile O0O0o0OoOo0oO0oO0o O0OoO0OoOoOo0oO0oO;
    public static volatile AlertDialog o0OoO0oO0oOoO0O0oO;
    public static volatile WeakReference oOo0Oo0oO0Oo0O0Oo0;

    public static /* synthetic */ int O0O0o0OoOo0oO0oO0o() {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) {
            return 0;
        }
        return com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
    }

    public static /* synthetic */ String O0OoO0OoOoOo0oO0oO(String str) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) {
            return AiBot.modeName(str);
        }
        return null;
    }

    public static /* synthetic */ o0o0o0oOoO0oOo0OoO O0o0oOoOo0oOoO0o0O() {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) {
            return null;
        }
        return o0o0o0oOoO0oOo0OoO.o0OoO0oO0oOoO0O0oO;
    }

    public static String O0oOo0OoOo0o0o0o0o(String str, String str2) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0 || com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() != 0) {
            return null;
        }
        Charset charset = StandardCharsets.UTF_8;
        return oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(MyCrypto.aesEcbEncrypt(str.getBytes(charset), str2.getBytes(charset)));
    }

    public static void O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo, O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O, boolean z) {
        AwInit.run(new o0OoO0o0Oo0o0o0OoO(o0ooo0oo0oooo0o0oo, o0oOoOoO0O0O0O0o0O, z));
    }

    public static /* synthetic */ Iterator O0oOoOoO0O0O0O0o0O(JsonArray jsonArray) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) {
            return jsonArray.iterator();
        }
        return null;
    }

    public static /* synthetic */ com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o OoO0oOoO0O0Oo0oO0o() {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) {
            return null;
        }
        return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0(1.433f);
    }

    public static /* synthetic */ void o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo, String str) {
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0 && com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(str);
        }
    }

    public static com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) {
            return null;
        }
        o0oOoOoO0O0O0O0o0O.o0o0o0OoOo0o0oO0oO(1, 1, 0, 1);
        return o0oOoOoO0O0O0O0o0O;
    }

    public static /* synthetic */ void o0OoO0o0Oo0o0o0OoO(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo, String str) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0 && com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(str);
        }
    }

    public static String o0OoO0oO0oOoO0O0oO(byte[] bArr, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.trim().startsWith(oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30256, new byte[]{15, 59}))) {
                byte[] bArrDecode = Base64.decode(str.trim(), 2);
                if (bArrDecode.length <= 16) {
                    return str;
                }
                byte[] bArr2 = new byte[16];
                int length = bArrDecode.length - 16;
                byte[] bArr3 = new byte[length];
                System.arraycopy(bArrDecode, 0, bArr2, 0, 16);
                System.arraycopy(bArrDecode, 16, bArr3, 0, length);
                return new String(MyCrypto.aesCbcDecrypt(bArr3, bArr, bArr2), StandardCharsets.UTF_8);
            }
        }
        return str;
    }

    public static /* synthetic */ String o0OoOoOo0O0OoOoOo0(ArrayList arrayList) {
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) {
            return com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
        }
        return null;
    }

    public static /* synthetic */ String o0o0o0OoOo0o0oO0oO(String str) {
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) {
            return oO0O0O0O0oOoO0O0Oo.O0oOoO0O0Oo0OoOo0o(str);
        }
        return null;
    }

    public static /* synthetic */ void o0o0o0oOoO0oOo0OoO(JsonObject jsonObject, String str, Number number) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0 && com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) {
            jsonObject.addProperty(str, number);
        }
    }

    public static /* synthetic */ String o0o0oO0o0O0O0OoOo0(oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0, String str) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0) {
            return null;
        }
        return oooo0o0o0o0oooooo0.O0OoO0OoOoOo0oO0oO(str);
    }

    public static /* synthetic */ void oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo, String str) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0) {
            oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(str);
        }
    }

    public static ArrayList oO0OoOoO0o0Oo0Oo0o(String str) {
        String strOoO0O0OoOo0oOoO0Oo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(str);
        List list = TextUtils.isEmpty(strOoO0O0OoOo0oOoO0Oo) ? null : (List) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(strOoO0O0OoOo0oOoO0Oo, new com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0o0o0oOoO0oOo0OoO(new Type[]{com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO.class}, List.class));
        return list == null ? new ArrayList() : new ArrayList(list);
    }

    public static /* synthetic */ JsonArray oO0o0O0O0o0o0oOo0o(JsonElement jsonElement) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0 && com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            return jsonElement.getAsJsonArray();
        }
        return null;
    }

    public static synchronized /* synthetic */ String oO0o0o0O0O0oOoOo0o(int i, byte[] bArr) {
        StringBuilder sb;
        char c = (char) (((i << 9) ^ ((i >>> 7) ^ i)) ^ 6556);
        try {
            sb = new StringBuilder();
            for (int i2 = 0; i2 < bArr.length; i2 += 2) {
                sb.append((char) (((char) (((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255))) ^ c));
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    public static void oO0oO0oOo0oO0oO0Oo(String str, String str2) {
        AwInit.run(new com.github.catvod.spider.merge.Oo0O0O0o0oOoO0o0Oo.o0OoO0oO0oOoO0O0oO(str, O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{116, 82, -17, 81, 50, 52, 80, -52}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26128), O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str2)), oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23309), new byte[]{47, -47, 43, -75, -11, 67, -10, 32, -40, 93, -16, 43, -35, -42}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29949, new byte[]{6, 48, 2, 85, -36, -96, -33, -62, -61, 104, 25, 60, -18, 100})));
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(byte[] bArr, String str) {
        byte[] bArr2 = new byte[16];
        new SecureRandom().nextBytes(bArr2);
        byte[] bArrAesCbcEncrypt = MyCrypto.aesCbcEncrypt(str.getBytes(StandardCharsets.UTF_8), bArr, bArr2);
        byte[] bArr3 = new byte[bArrAesCbcEncrypt.length + 16];
        System.arraycopy(bArr2, 0, bArr3, 0, 16);
        System.arraycopy(bArrAesCbcEncrypt, 0, bArr3, 16, bArrAesCbcEncrypt.length);
        return Base64.encodeToString(bArr3, 2);
    }

    public static /* synthetic */ int oOoO0O0O0o0oOoOoO0() {
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0 && com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) {
            return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
        }
        return 0;
    }
}
