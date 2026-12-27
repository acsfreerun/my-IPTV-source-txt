package com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0;

import android.util.Base64;
import com.github.catvod.spider.MyCrypto;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class O0o0oOoOo0oOoO0o0O {
    public static final SecureRandom o0OoO0oO0oOoO0O0oO = new SecureRandom();

    public static String O0O0o0OoOo0oO0oO0o(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    public static byte[] O0OoO0OoOoOo0oO0oO(byte[] bArr) {
        int length = (((bArr.length + 8) / 32) + 1) * 32;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr).put((byte) -128);
        byteBufferOrder.putLong(length - 8, bArr.length * 8);
        int[] iArr = new int[8];
        iArr[0] = 1779022910;
        iArr[1] = -1150815012;
        iArr[2] = 1013885227;
        iArr[3] = -1521504413;
        iArr[4] = 1359874086;
        iArr[5] = -1694158123;
        iArr[6] = 528712690;
        iArr[7] = 1541445440;
        for (int i = 0; i < length; i += 32) {
            int[] iArr2 = new int[8];
            for (int i2 = 0; i2 < 8; i2++) {
                iArr2[i2] = byteBufferOrder.getInt((i2 * 4) + i);
            }
            for (int i3 = 0; i3 < 10; i3++) {
                int i4 = 0;
                while (i4 < 8) {
                    int i5 = i4 + 1;
                    iArr[i4] = ((Integer.rotateLeft(iArr[i4] + iArr[i5 % 8], 5) ^ iArr2[i4]) * (-2048144789)) ^ Integer.rotateLeft(iArr[(i4 + 3) % 8], 13);
                    i4 = i5;
                }
            }
        }
        ByteBuffer byteBufferOrder2 = ByteBuffer.allocate(32).order(ByteOrder.LITTLE_ENDIAN);
        for (int i6 = 0; i6 < 8; i6++) {
            byteBufferOrder2.putInt(iArr[i6]);
        }
        return byteBufferOrder2.array();
    }

    public static String O0o0oOoOo0oOoO0o0O(byte[] bArr) {
        return oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(bArr);
    }

    public static byte[] O0oOoOoO0O0O0O0o0O(int i) {
        byte[] bArr = new byte[i];
        o0OoO0oO0oOoO0O0oO.nextBytes(bArr);
        return bArr;
    }

    public static byte[] o0OoO0oO0oOoO0O0oO(byte[]... bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    public static String o0o0o0oOoO0oOo0OoO(PrivateKey privateKey, Object... objArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(obj);
        }
        Signature signature = Signature.getInstance(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27844, new byte[]{-25, -99, -25, -121, -25, -115, -25, -1, -25, -1, -25, -3, -25, -65, -25, -96, -25, -78, -25, -81, -25, -127, -25, -122, -25, -122, -25, -112, -25, -127}));
        signature.initSign(privateKey);
        signature.update(sb.toString().getBytes(StandardCharsets.UTF_8));
        return Base64.encodeToString(signature.sign(), 2);
    }

    public static byte[] oO0o0O0O0o0o0oOo0o(String str) {
        return oO0O0O0O0oOoO0O0Oo.oO0oO0oOo0oO0oO0Oo(str);
    }

    public static byte[] oOo0Oo0oO0Oo0O0Oo0(byte[] bArr, int i, String str, String str2) {
        String strO0oO0oO0O0oO0O0O0o;
        if (bArr.length != 32 || i < 0 || i > 2) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31249), new byte[]{-89, 126, -89, 88, -89, 67, -89, 85, -89, 95, -89, 91, -89, 85, -89, 16, -89, 84, -89, 91, -89, 68, -89, 19, -89, 112, -89, 126, -89, 127}));
            return null;
        }
        if (i == 0) {
            return (byte[]) bArr.clone();
        }
        if (i == 1) {
            strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18739, new byte[]{54, 71, 54, 68, 54, 16, 54, 86, 54, 89, 54, 91, 54, 16, 54, 75, 54, 12, 54, 65}).concat(str2);
        } else {
            StringBuilder sb = new StringBuilder();
            com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{-57, -30, -57, -32, -57, -73, -57, -16, -57, -8, -57, -5, -57, -77, -57, -23, -57, -94, -57, -19}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30375), sb, str);
            strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{40, 116}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31017, sb, str2);
        }
        return MyCrypto.hmacSha256(strO0oO0oO0O0oO0O0O0o.getBytes(StandardCharsets.UTF_8), bArr);
    }
}
