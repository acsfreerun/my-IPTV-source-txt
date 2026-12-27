package com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class o0OoO0oO0oOoO0O0oO {
    public static final byte[] o0OoO0oO0oOoO0O0oO = {-16, -27, 105, -82, -65, -36, -65, -118, 26, 69, -24, -66, 125, -90, 115, -72, -34, -113, -25, -60, 69, -38, -122, -60, -101, 100, -117, 20, 106, -76, -15, -86, 56, 1, 53, -98, 38, 105, 44, -122, 0, 107, 79, -91, 54, 52, 98, -90, 42, -106, 104, 24, -14, 74, -3, -67, 107, -105, -113, 77, -113, -119, 19, -73, 108, -114, -109, -19, 14, 13, 72, 62, -41, 47, -120, -40, -2, -2, 126, -122, 80, -107, 79, -47, -21, -125, 38, 52, -37, 102, 123, -100, 126, -99, 122, -127, 50, -22, -74, 51, -34, 58, -87, 89, 52, 102, 59, -86, -70, -127, 96, 72, -71, -43, -127, -100, -8, 108, -124, 119, -1, 84, 120, 38, 95, -66, -24, 30, 54, -97, 52, -128, 92, 69, 44, -101, 118, -43, 27, -113, -52, -61, -72, -11};
    public static final byte[] oOo0Oo0oO0Oo0O0Oo0 = {120, 6, -83, 76, 51, -122, 93, 24, 76, 1, 63, 70};
    public static final BigInteger O0OoO0OoOoOo0oO0oO = new BigInteger(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2536, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(256, "郃郌郁郎郆郆郍邟郃邔郄邑郅郂邖郀邉郓邍郜郜郞郟郜邀邆郓邃郕郔郒郔部邼邿郫邹郪部郬郤郧郧郥郥郯郥郡郳邨郸邫邩郶郵邪郳郻那郸郱郶郷郵邈邌邍邏邈邏還還郒還郔邂邁邎邆邅邟邓邟邝邖郌郉邝邑邐郂邓邔邓邜邖都郾郻邭郾郺邩邫邪邦邥郱郳邧郰郵邿郮邺邾郬邸郯邽邴邰郠郡郣邰邶邷遃這遊通逝遈逜速遅遀遃遇遂遆遇逐遛遛遙遑遖遝逌透遚達遖逄遖逇退适遫遪逿遨逼遦逸遬遠遪逵逵遥逳遡逰選逨逪遺逪逭遾遺遻連逧遲逢避連遵逋遛透遞逎遛遙遝逇達逆适送逄道逅逘逜逝通速遍逝逛遀逑递逑遅逞递逕遹遼逨逫逦選逪逨遵逡逡逡逧遳逦遷逿遬遬逽逸遪遫逿遢遤遣逷逶逰逽逷")), 16);
    public static final BigInteger O0o0oOoOo0oOoO0o0O = new BigInteger(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20189), new byte[]{17, -20, 17, -19, 17, -19, 17, -19, 17, -20}), 16);
    public static final SecureRandom O0oOoOoO0O0O0O0o0O = new SecureRandom();

    public static String O0OoO0OoOoOo0oO0oO(byte[] bArr, String str) {
        int iNextInt;
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length + 16;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        System.arraycopy(bytes, 0, bArr2, 16, bytes.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, 16, length);
        O0o0oOoOo0oOoO0o0O(bArrCopyOfRange, oOo0Oo0oO0Oo0O0Oo0(4, bArr));
        int i = 0;
        for (int length2 = bArrCopyOfRange.length - 1; i < length2; length2--) {
            byte b = bArrCopyOfRange[i];
            bArrCopyOfRange[i] = bArrCopyOfRange[length2];
            bArrCopyOfRange[length2] = b;
            i++;
        }
        O0o0oOoOo0oOoO0o0O(bArrCopyOfRange, oOo0Oo0oO0Oo0O0Oo0);
        System.arraycopy(bArrCopyOfRange, 0, bArr2, 16, bArrCopyOfRange.length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 117;
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, i2, Math.min(i3, length));
            byte[] bArr3 = new byte[128];
            bArr3[0] = 0;
            bArr3[1] = 2;
            int length3 = 125 - bArrCopyOfRange2.length;
            for (int i4 = 0; i4 < length3; i4++) {
                do {
                    iNextInt = O0oOoOoO0O0O0O0o0O.nextInt(256);
                } while (iNextInt == 0);
                bArr3[i4 + 2] = (byte) iNextInt;
            }
            bArr3[127 - bArrCopyOfRange2.length] = 0;
            System.arraycopy(bArrCopyOfRange2, 0, bArr3, 128 - bArrCopyOfRange2.length, bArrCopyOfRange2.length);
            byte[] byteArray = new BigInteger(1, bArr3).modPow(O0o0oOoOo0oOoO0o0O, O0OoO0OoOoOo0oO0oO).toByteArray();
            byte[] bArr4 = new byte[128];
            int iMin = Math.min(byteArray.length, 128);
            System.arraycopy(byteArray, byteArray.length - iMin, bArr4, 128 - iMin, iMin);
            byteArrayOutputStream.write(bArr4, 0, 128);
            i2 = i3;
        }
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
    }

    public static void O0o0oOoOo0oOoO0o0O(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 0 || bArr2.length == 0) {
            return;
        }
        int length = bArr.length % 4;
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i % bArr2.length]);
        }
        for (int i2 = length; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) (bArr[i2] ^ bArr2[(i2 - length) % bArr2.length]);
        }
    }

    public static String o0OoO0oO0oOoO0O0oO(byte[] bArr, String str) {
        int i = 0;
        byte[] bArrDecode = Base64.decode(str, 0);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        while (true) {
            int i3 = 1;
            if (i2 >= bArrDecode.length) {
                break;
            }
            int i4 = i2 + 128;
            byte[] byteArray = new BigInteger(1, Arrays.copyOfRange(bArrDecode, i2, i4)).modPow(O0o0oOoOo0oOoO0o0O, O0OoO0OoOoOo0oO0oO).toByteArray();
            while (true) {
                if (i3 >= byteArray.length) {
                    i3 = -1;
                    break;
                }
                byte b = byteArray[i3];
                i3++;
                if (b == 0) {
                    break;
                }
            }
            if (i3 != -1) {
                byteArrayOutputStream.write(byteArray, i3, byteArray.length - i3);
            }
            i2 = i4;
        }
        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(byteArray2, 0, 16);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(byteArray2, 16, byteArray2.length);
        O0o0oOoOo0oOoO0o0O(bArrCopyOfRange2, oOo0Oo0oO0Oo0O0Oo0(12, bArrCopyOfRange));
        for (int length = bArrCopyOfRange2.length - 1; i < length; length--) {
            byte b2 = bArrCopyOfRange2[i];
            bArrCopyOfRange2[i] = bArrCopyOfRange2[length];
            bArrCopyOfRange2[length] = b2;
            i++;
        }
        O0o0oOoOo0oOoO0o0O(bArrCopyOfRange2, oOo0Oo0oO0Oo0O0Oo0(4, bArr));
        return new String(bArrCopyOfRange2, StandardCharsets.UTF_8);
    }

    public static byte[] oOo0Oo0oO0Oo0O0Oo0(int i, byte[] bArr) {
        byte[] bArr2 = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            byte[] bArr3 = o0OoO0oO0oOoO0O0oO;
            bArr2[i2] = (byte) (((i3 + (bArr3[i * i2] & 255)) & 255) ^ (bArr3[((i - i2) - 1) * i] & 255));
        }
        return bArr2;
    }
}
