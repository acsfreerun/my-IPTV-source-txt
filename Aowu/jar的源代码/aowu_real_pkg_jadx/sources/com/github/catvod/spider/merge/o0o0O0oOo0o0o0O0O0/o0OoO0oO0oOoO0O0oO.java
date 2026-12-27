package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoO0oO0oOoO0O0oO {
    public int O0OoO0OoOoOo0oO0oO;
    public int O0o0oOoOo0oOoO0o0O;
    public int O0oOoOoO0O0O0O0o0O;
    public String o0OoO0o0Oo0o0o0OoO;
    public char[] o0OoO0oO0oOoO0O0oO;
    public int o0o0o0OoOo0o0oO0oO;
    public int o0o0o0oOoO0oOo0OoO;
    public boolean oO0O0O0O0oOoO0O0Oo;
    public StringReader oOo0Oo0oO0Oo0O0Oo0;
    public int O0O0o0OoOo0oO0oO0o = -1;
    public String[] oO0o0O0O0o0o0oOo0o = new String[512];
    public ArrayList o0o0oO0o0O0O0OoOo0 = null;
    public int oOoO0O0O0o0oOoOoO0 = 1;

    public o0OoO0oO0oOoO0O0oO(StringReader stringReader, int i) throws IOException {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(stringReader.markSupported());
        this.oOo0Oo0oO0Oo0O0Oo0 = stringReader;
        this.o0OoO0oO0oOoO0O0oO = new char[Math.min(i, 32768)];
        oOo0Oo0oO0Oo0O0Oo0();
    }

    public static String O0OoO0OoOoOo0oO0oO(char[] cArr, String[] strArr, int i, int i2) {
        if (i2 > 12) {
            return new String(cArr, i, i2);
        }
        if (i2 < 1) {
            return "";
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 * 31) + cArr[i + i5];
        }
        int i6 = i4 & 511;
        String str = strArr[i6];
        if (str != null && i2 == str.length()) {
            int i7 = i;
            int i8 = i2;
            while (true) {
                int i9 = i8 - 1;
                if (i8 == 0) {
                    return str;
                }
                int i10 = i7 + 1;
                int i11 = i3 + 1;
                if (cArr[i7] != str.charAt(i3)) {
                    break;
                }
                i7 = i10;
                i8 = i9;
                i3 = i11;
            }
        }
        String str2 = new String(cArr, i, i2);
        strArr[i6] = str2;
        return str2;
    }

    public final String O0O0o0OoOo0oO0oO0o() {
        int i = this.O0oOoOoO0O0O0O0o0O;
        int i2 = this.O0OoO0OoOoOo0oO0oO;
        char[] cArr = this.o0OoO0oO0oOoO0O0oO;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0 || c == '&' || c == '<') {
                break;
            }
            i3++;
        }
        this.O0oOoOoO0O0O0O0o0O = i3;
        return i3 > i ? O0OoO0OoOoOo0oO0oO(this.o0OoO0oO0oOoO0O0oO, this.oO0o0O0O0o0o0oOo0o, i, i3 - i) : "";
    }

    public final void O0OoO0o0o0oOo0oO0O() {
        int i = this.O0oOoOoO0O0O0O0o0O;
        if (i < 1) {
            throw new com.github.catvod.spider.merge.oOo0oOo0O0oO0o0oO0.o0OoO0oO0oOoO0O0oO(new IOException("WTF: No buffer left to unconsume."));
        }
        this.O0oOoOoO0O0O0O0o0O = i - 1;
    }

    public final void O0o0oOoOo0oOoO0o0O() {
        StringReader stringReader = this.oOo0Oo0oO0Oo0O0Oo0;
        if (stringReader == null) {
            return;
        }
        try {
            stringReader.close();
        } catch (IOException unused) {
        } catch (Throwable th) {
            this.oOo0Oo0oO0Oo0O0Oo0 = null;
            this.o0OoO0oO0oOoO0O0oO = null;
            this.oO0o0O0O0o0o0oOo0o = null;
            throw th;
        }
        this.oOo0Oo0oO0Oo0O0Oo0 = null;
        this.o0OoO0oO0oOoO0O0oO = null;
        this.oO0o0O0O0o0o0oOo0o = null;
    }

    public final boolean O0oOo0OoOo0o0o0o0o(String str) throws IOException {
        oOo0Oo0oO0Oo0O0Oo0();
        oOo0Oo0oO0Oo0O0Oo0();
        int length = str.length();
        if (length <= this.O0OoO0OoOoOo0oO0oO - this.O0oOoOoO0O0O0O0o0O) {
            for (int i = 0; i < length; i++) {
                if (str.charAt(i) == this.o0OoO0oO0oOoO0O0oO[this.O0oOoOoO0O0O0O0o0O + i]) {
                }
            }
            this.O0oOoOoO0O0O0O0o0O = str.length() + this.O0oOoOoO0O0O0O0o0O;
            return true;
        }
        return false;
    }

    public final boolean O0oOoO0O0Oo0OoOo0o() {
        if (o0O0oO0O0oO0O0o0Oo()) {
            return false;
        }
        char c = this.o0OoO0oO0oOoO0O0oO[this.O0oOoOoO0O0O0O0o0O];
        if (c < 'A' || c > 'Z') {
            return (c >= 'a' && c <= 'z') || Character.isLetter(c);
        }
        return true;
    }

    public final char O0oOoOoO0O0O0O0o0O() throws IOException {
        oOo0Oo0oO0Oo0O0Oo0();
        int i = this.O0oOoOoO0O0O0O0o0O;
        char c = i >= this.O0OoO0OoOoOo0oO0oO ? (char) 65535 : this.o0OoO0oO0oOoO0O0oO[i];
        this.O0oOoOoO0O0O0O0o0O = i + 1;
        return c;
    }

    public final boolean OoO0oOoO0O0Oo0oO0o(String str) throws IOException {
        oOo0Oo0oO0Oo0O0Oo0();
        int length = str.length();
        if (length <= this.O0OoO0OoOoOo0oO0oO - this.O0oOoOoO0O0O0O0o0O) {
            for (int i = 0; i < length; i++) {
                if (Character.toUpperCase(str.charAt(i)) == Character.toUpperCase(this.o0OoO0oO0oOoO0O0oO[this.O0oOoOoO0O0O0O0o0O + i])) {
                }
            }
            this.O0oOoOoO0O0O0O0o0O = str.length() + this.O0oOoOoO0O0O0O0o0O;
            return true;
        }
        return false;
    }

    public final boolean o0O0oO0O0oO0O0o0Oo() throws IOException {
        oOo0Oo0oO0Oo0O0Oo0();
        return this.O0oOoOoO0O0O0O0o0O >= this.O0OoO0OoOoOo0oO0oO;
    }

    public final boolean o0Oo0o0O0o0o0o0O0o(char... cArr) throws IOException {
        if (!o0O0oO0O0oO0O0o0Oo()) {
            oOo0Oo0oO0Oo0O0Oo0();
            char c = this.o0OoO0oO0oOoO0O0oO[this.O0oOoOoO0O0O0O0o0O];
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    public final char o0OoO0o0Oo0o0o0OoO() throws IOException {
        oOo0Oo0oO0Oo0O0Oo0();
        int i = this.O0oOoOoO0O0O0O0o0O;
        if (i >= this.O0OoO0OoOoOo0oO0oO) {
            return (char) 65535;
        }
        return this.o0OoO0oO0oOoO0O0oO[i];
    }

    public final void o0OoO0oO0oOoO0O0oO() {
        this.O0oOoOoO0O0O0O0o0O++;
    }

    public final int o0OoOoOo0O0OoOoOo0(int i) {
        ArrayList arrayList = this.o0o0oO0o0O0O0OoOo0;
        if (arrayList == null) {
            return 0;
        }
        int iBinarySearch = Collections.binarySearch(arrayList, Integer.valueOf(i));
        return iBinarySearch < -1 ? Math.abs(iBinarySearch) - 2 : iBinarySearch;
    }

    public final void o0o0o0O0O0OoO0oOo0() {
        int i = this.O0O0o0OoOo0oO0oO0o;
        if (i == -1) {
            throw new com.github.catvod.spider.merge.oOo0oOo0O0oO0o0oO0.o0OoO0oO0oOoO0O0oO(new IOException("Mark invalid"));
        }
        this.O0oOoOoO0O0O0O0o0O = i;
        this.O0O0o0OoOo0oO0oO0o = -1;
    }

    public final String o0o0o0OoOo0o0oO0oO() {
        int i;
        int iO0OoOoOo0O0OoOoOo0;
        StringBuilder sb = new StringBuilder();
        int iOO0o0O0oOoOoO0OoOo = oO0o0O0oOoOoO0OoOo();
        if (this.o0o0oO0o0O0O0OoOo0 != null) {
            int iO0OoOoOo0O0OoOoOo02 = o0OoOoOo0O0OoOoOo0(iOO0o0O0oOoOoO0OoOo);
            i = this.oOoO0O0O0o0oOoOoO0;
            if (iO0OoOoOo0O0OoOoOo02 != -1) {
                i = iO0OoOoOo0O0OoOoOo02 + i + 1;
            }
        } else {
            i = 1;
        }
        sb.append(i);
        sb.append(":");
        int iOO0o0O0oOoOoO0OoOo2 = oO0o0O0oOoOoO0OoOo();
        if (this.o0o0oO0o0O0O0OoOo0 != null && (iO0OoOoOo0O0OoOoOo0 = o0OoOoOo0O0OoOoOo0(iOO0o0O0oOoOoO0OoOo2)) != -1) {
            iOO0o0O0oOoOoO0OoOo2 -= ((Integer) this.o0o0oO0o0O0O0OoOo0.get(iO0OoOoOo0O0OoOoOo0)).intValue();
        }
        sb.append(iOO0o0O0oOoOoO0OoOo2 + 1);
        return sb.toString();
    }

    public final String o0o0o0oOoO0oOo0OoO(boolean z) {
        int i = this.O0oOoOoO0O0O0O0o0O;
        int i2 = this.O0OoO0OoOoOo0oO0oO;
        char[] cArr = this.o0OoO0oO0oOoO0O0oO;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0) {
                break;
            }
            if (c != '\"') {
                if (c == '&') {
                    break;
                }
                if (c == '\'') {
                    if (!z) {
                        break;
                        break;
                    }
                    break;
                }
                continue;
                i3++;
            }
            if (!z) {
                break;
            }
            i3++;
        }
        this.O0oOoOoO0O0O0O0o0O = i3;
        return i3 > i ? O0OoO0OoOoOo0oO0oO(this.o0OoO0oO0oOoO0O0oO, this.oO0o0O0O0o0o0oOo0o, i, i3 - i) : "";
    }

    public final String o0o0oO0o0O0O0OoOo0(char c) throws IOException {
        int i;
        oOo0Oo0oO0Oo0O0Oo0();
        int i2 = this.O0oOoOoO0O0O0O0o0O;
        while (true) {
            if (i2 >= this.O0OoO0OoOoOo0oO0oO) {
                i = -1;
                break;
            }
            if (c == this.o0OoO0oO0oOoO0O0oO[i2]) {
                i = i2 - this.O0oOoOoO0O0O0O0o0O;
                break;
            }
            i2++;
        }
        if (i != -1) {
            String strO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO(this.o0OoO0oO0oOoO0O0oO, this.oO0o0O0O0o0o0oOo0o, this.O0oOoOoO0O0O0O0o0O, i);
            this.O0oOoOoO0O0O0O0o0O += i;
            return strO0OoO0OoOoOo0oO0oO;
        }
        oOo0Oo0oO0Oo0O0Oo0();
        char[] cArr = this.o0OoO0oO0oOoO0O0oO;
        String[] strArr = this.oO0o0O0O0o0o0oOo0o;
        int i3 = this.O0oOoOoO0O0O0O0o0O;
        String strO0OoO0OoOoOo0oO0oO2 = O0OoO0OoOoOo0oO0oO(cArr, strArr, i3, this.O0OoO0OoOoOo0oO0oO - i3);
        this.O0oOoOoO0O0O0O0o0O = this.O0OoO0OoOoOo0oO0oO;
        return strO0OoO0OoOoOo0oO0oO2;
    }

    public final String oO0O0O0O0oOoO0O0Oo(char... cArr) throws IOException {
        oOo0Oo0oO0Oo0O0Oo0();
        int i = this.O0oOoOoO0O0O0O0o0O;
        int i2 = this.O0OoO0OoOoOo0oO0oO;
        char[] cArr2 = this.o0OoO0oO0oOoO0O0oO;
        int i3 = i;
        while (i3 < i2 && Arrays.binarySearch(cArr, cArr2[i3]) < 0) {
            i3++;
        }
        this.O0oOoOoO0O0O0O0o0O = i3;
        return i3 > i ? O0OoO0OoOoOo0oO0oO(this.o0OoO0oO0oOoO0O0oO, this.oO0o0O0O0o0o0oOo0o, i, i3 - i) : "";
    }

    public final boolean oO0OoOoO0o0Oo0Oo0o() {
        if (o0O0oO0O0oO0O0o0Oo()) {
            return false;
        }
        char c = this.o0OoO0oO0oOoO0O0oO[this.O0oOoOoO0O0O0O0o0O];
        if (c < 'A' || c > 'Z') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    public final String oO0o0O0O0o0o0oOo0o() throws IOException {
        char c;
        oOo0Oo0oO0Oo0O0Oo0();
        int i = this.O0oOoOoO0O0O0O0o0O;
        while (true) {
            int i2 = this.O0oOoOoO0O0O0O0o0O;
            if (i2 >= this.O0OoO0OoOoOo0oO0oO || (((c = this.o0OoO0oO0oOoO0O0oO[i2]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.O0oOoOoO0O0O0O0o0O++;
        }
        return O0OoO0OoOoOo0oO0oO(this.o0OoO0oO0oOoO0O0oO, this.oO0o0O0O0o0o0oOo0o, i, this.O0oOoOoO0O0O0O0o0O - i);
    }

    public final int oO0o0O0oOoOoO0OoOo() {
        return this.o0o0o0oOoO0oOo0OoO + this.O0oOoOoO0O0O0O0o0O;
    }

    public final boolean oO0o0o0O0O0oOoOo0o(char c) {
        return !o0O0oO0O0oO0O0o0Oo() && this.o0OoO0oO0oOoO0O0oO[this.O0oOoOoO0O0O0O0o0O] == c;
    }

    public final int oO0oO0oOo0oO0oO0Oo(String str) throws IOException {
        oOo0Oo0oO0Oo0O0Oo0();
        char cCharAt = str.charAt(0);
        int i = this.O0oOoOoO0O0O0O0o0O;
        while (i < this.O0OoO0OoOoOo0oO0oO) {
            if (cCharAt != this.o0OoO0oO0oOoO0O0oO[i]) {
                do {
                    i++;
                    if (i >= this.O0OoO0OoOoOo0oO0oO) {
                        break;
                    }
                } while (cCharAt != this.o0OoO0oO0oOoO0O0oO[i]);
            }
            int i2 = i + 1;
            int length = (str.length() + i2) - 1;
            int i3 = this.O0OoO0OoOoOo0oO0oO;
            if (i < i3 && length <= i3) {
                int i4 = i2;
                for (int i5 = 1; i4 < length && str.charAt(i5) == this.o0OoO0oO0oOoO0O0oO[i4]; i5++) {
                    i4++;
                }
                if (i4 == length) {
                    return i - this.O0oOoOoO0O0O0O0o0O;
                }
            }
            i = i2;
        }
        return -1;
    }

    public final void oOo0Oo0oO0Oo0O0Oo0() throws IOException {
        int i;
        int i2;
        if (this.oO0O0O0O0oOoO0O0Oo || (i = this.O0oOoOoO0O0O0O0o0O) < this.O0o0oOoOo0oOoO0o0O) {
            return;
        }
        int i3 = this.O0O0o0OoOo0oO0oO0o;
        if (i3 != -1) {
            i2 = i - i3;
            i = i3;
        } else {
            i2 = 0;
        }
        try {
            long j = i;
            long jSkip = this.oOo0Oo0oO0Oo0O0Oo0.skip(j);
            this.oOo0Oo0oO0Oo0O0Oo0.mark(32768);
            int i4 = 0;
            while (i4 <= 1024) {
                StringReader stringReader = this.oOo0Oo0oO0Oo0O0Oo0;
                char[] cArr = this.o0OoO0oO0oOoO0O0oO;
                int i5 = stringReader.read(cArr, i4, cArr.length - i4);
                if (i5 == -1) {
                    this.oO0O0O0O0oOoO0O0Oo = true;
                }
                if (i5 <= 0) {
                    break;
                } else {
                    i4 += i5;
                }
            }
            this.oOo0Oo0oO0Oo0O0Oo0.reset();
            if (i4 > 0) {
                com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(jSkip == j);
                this.O0OoO0OoOoOo0oO0oO = i4;
                this.o0o0o0oOoO0oOo0OoO += i;
                this.O0oOoOoO0O0O0O0o0O = i2;
                if (this.O0O0o0OoOo0oO0oO0o != -1) {
                    this.O0O0o0OoOo0oO0oO0o = 0;
                }
                this.O0o0oOoOo0oOoO0o0O = Math.min(i4, 24576);
            }
            ArrayList arrayList = this.o0o0oO0o0O0O0OoOo0;
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    int iO0OoOoOo0O0OoOoOo0 = o0OoOoOo0O0OoOoOo0(this.o0o0o0oOoO0oOo0OoO);
                    int i6 = iO0OoOoOo0O0OoOoOo0 != -1 ? iO0OoOoOo0O0OoOoOo0 : 0;
                    Integer num = (Integer) this.o0o0oO0o0O0O0OoOo0.get(i6);
                    num.getClass();
                    this.oOoO0O0O0o0oOoOoO0 += i6;
                    this.o0o0oO0o0O0O0OoOo0.clear();
                    this.o0o0oO0o0O0O0OoOo0.add(num);
                }
                for (int i7 = this.O0oOoOoO0O0O0O0o0O; i7 < this.O0OoO0OoOoOo0oO0oO; i7++) {
                    if (this.o0OoO0oO0oOoO0O0oO[i7] == '\n') {
                        this.o0o0oO0o0O0O0OoOo0.add(Integer.valueOf(this.o0o0o0oOoO0oOo0OoO + 1 + i7));
                    }
                }
            }
            this.o0OoO0o0Oo0o0o0OoO = null;
        } catch (IOException e) {
            throw new com.github.catvod.spider.merge.oOo0oOo0O0oO0o0oO0.o0OoO0oO0oOoO0O0oO(e);
        }
    }

    public final String oOoO0O0O0o0oOoOoO0(char... cArr) throws IOException {
        oOo0Oo0oO0Oo0O0Oo0();
        int i = this.O0oOoOoO0O0O0O0o0O;
        int i2 = this.O0OoO0OoOoOo0oO0oO;
        char[] cArr2 = this.o0OoO0oO0oOoO0O0oO;
        int i3 = i;
        loop0: while (i3 < i2) {
            for (char c : cArr) {
                if (cArr2[i3] == c) {
                    break loop0;
                }
            }
            i3++;
        }
        this.O0oOoOoO0O0O0O0o0O = i3;
        return i3 > i ? O0OoO0OoOoOo0oO0oO(this.o0OoO0oO0oOoO0O0oO, this.oO0o0O0O0o0o0oOo0o, i, i3 - i) : "";
    }

    public final String toString() {
        int i = this.O0OoO0OoOoOo0oO0oO;
        int i2 = this.O0oOoOoO0O0O0O0o0O;
        return i - i2 < 0 ? "" : new String(this.o0OoO0oO0oOoO0O0oO, i2, i - i2);
    }
}
