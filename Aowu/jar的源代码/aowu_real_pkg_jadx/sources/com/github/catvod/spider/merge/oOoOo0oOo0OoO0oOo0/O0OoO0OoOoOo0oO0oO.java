package com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0OoO0OoOoOo0oO0oO implements Iterable, Cloneable {
    public int o0OoO0oO0oOoO0O0oO = 0;
    public String[] oOo0Oo0oO0Oo0O0Oo0 = new String[3];
    public Object[] O0OoO0OoOoOo0oO0oO = new Object[3];

    public static String O0OoO0OoOoOo0oO0oO(Object obj) {
        return obj == null ? "" : (String) obj;
    }

    public static boolean oOoO0O0O0o0oOoOoO0(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }

    public final void O0O0o0OoOo0oO0oO0o(Appendable appendable, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        for (int i2 = 0; i2 < i; i2++) {
            if (!oOoO0O0O0o0oOoOoO0(this.oOo0Oo0oO0Oo0O0Oo0[i2])) {
                String strO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(o0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o, this.oOo0Oo0oO0Oo0O0Oo0[i2]);
                if (strO0OoO0oO0oOoO0O0oO != null) {
                    o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(strO0OoO0oO0oOoO0O0oO, (String) this.O0OoO0OoOoOo0oO0oO[i2], appendable.append(' '), o0O0o0OoOo0oO0oO0o);
                }
            }
        }
    }

    /* renamed from: O0o0oOoOo0oOoO0o0O, reason: merged with bridge method [inline-methods] */
    public final O0OoO0OoOoOo0oO0oO clone() {
        try {
            O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = (O0OoO0OoOoOo0oO0oO) super.clone();
            o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO = this.o0OoO0oO0oOoO0O0oO;
            o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0 = (String[]) Arrays.copyOf(this.oOo0Oo0oO0Oo0O0Oo0, this.o0OoO0oO0oOoO0O0oO);
            o0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO = Arrays.copyOf(this.O0OoO0OoOoOo0oO0oO, this.o0OoO0oO0oOoO0O0oO);
            return o0OoO0OoOoOo0oO0oO;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final String O0oOoOoO0O0O0O0o0O(String str) {
        int iOO0o0O0O0o0o0oOo0o = oO0o0O0O0o0o0oOo0o(str);
        return iOO0o0O0O0o0o0oOo0o == -1 ? "" : O0OoO0OoOoOo0oO0oO(this.O0OoO0OoOoOo0oO0oO[iOO0o0O0O0o0o0oOo0o]);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && O0OoO0OoOoOo0oO0oO.class == obj.getClass()) {
            O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = (O0OoO0OoOoOo0oO0oO) obj;
            if (this.o0OoO0oO0oOoO0O0oO == o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO) {
                for (int i = 0; i < this.o0OoO0oO0oOoO0O0oO; i++) {
                    int iOO0o0O0O0o0o0oOo0o = o0OoO0OoOoOo0oO0oO.oO0o0O0O0o0o0oOo0o(this.oOo0Oo0oO0Oo0O0Oo0[i]);
                    if (iOO0o0O0O0o0o0oOo0o != -1) {
                        Object obj2 = this.O0OoO0OoOoOo0oO0oO[i];
                        Object obj3 = o0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO[iOO0o0O0O0o0o0oOo0o];
                        if (obj2 == null) {
                            if (obj3 == null) {
                            }
                        } else if (obj2.equals(obj3)) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.O0OoO0OoOoOo0oO0oO) + (((this.o0OoO0oO0oOoO0O0oO * 31) + Arrays.hashCode(this.oOo0Oo0oO0Oo0O0Oo0)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new oOo0Oo0oO0Oo0O0Oo0(this);
    }

    public final void o0OoO0o0Oo0o0o0OoO(String str, String str2) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(str);
        int iOO0o0O0O0o0o0oOo0o = oO0o0O0O0o0o0oOo0o(str);
        if (iOO0o0O0O0o0o0oOo0o != -1) {
            this.O0OoO0OoOoOo0oO0oO[iOO0o0O0O0o0o0oOo0o] = str2;
        } else {
            o0OoO0oO0oOoO0O0oO(str, str2);
        }
    }

    public final void o0OoO0oO0oOoO0O0oO(String str, String str2) {
        oOo0Oo0oO0Oo0O0Oo0(this.o0OoO0oO0oOoO0O0oO + 1);
        String[] strArr = this.oOo0Oo0oO0Oo0O0Oo0;
        int i = this.o0OoO0oO0oOoO0O0oO;
        strArr[i] = str;
        this.O0OoO0OoOoOo0oO0oO[i] = str2;
        this.o0OoO0oO0oOoO0O0oO = i + 1;
    }

    public final void o0o0o0OoOo0o0oO0oO(int i) {
        int i2 = this.o0OoO0oO0oOoO0O0oO;
        if (i >= i2) {
            throw new com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.O0OoO0OoOoOo0oO0oO("Must be false");
        }
        int i3 = (i2 - i) - 1;
        if (i3 > 0) {
            String[] strArr = this.oOo0Oo0oO0Oo0O0Oo0;
            int i4 = i + 1;
            System.arraycopy(strArr, i4, strArr, i, i3);
            Object[] objArr = this.O0OoO0OoOoOo0oO0oO;
            System.arraycopy(objArr, i4, objArr, i, i3);
        }
        int i5 = this.o0OoO0oO0oOoO0O0oO - 1;
        this.o0OoO0oO0oOoO0O0oO = i5;
        this.oOo0Oo0oO0Oo0O0Oo0[i5] = null;
        this.O0OoO0OoOoOo0oO0oO[i5] = null;
    }

    public final String o0o0o0oOoO0oOo0OoO(String str) {
        int iO0o0oO0o0O0O0OoOo0 = o0o0oO0o0O0O0OoOo0(str);
        return iO0o0oO0o0O0O0OoOo0 == -1 ? "" : O0OoO0OoOoOo0oO0oO(this.O0OoO0OoOoOo0oO0oO[iO0o0oO0o0O0O0OoOo0]);
    }

    public final int o0o0oO0o0O0O0OoOo0(String str) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(str);
        for (int i = 0; i < this.o0OoO0oO0oOoO0O0oO; i++) {
            if (str.equalsIgnoreCase(this.oOo0Oo0oO0Oo0O0Oo0[i])) {
                return i;
            }
        }
        return -1;
    }

    public final void oO0O0O0O0oOoO0O0Oo(o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        o0OoO0o0Oo0o0o0OoO(o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO, O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0));
        o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO = this;
    }

    public final int oO0o0O0O0o0o0oOo0o(String str) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(str);
        for (int i = 0; i < this.o0OoO0oO0oOoO0O0oO; i++) {
            if (str.equals(this.oOo0Oo0oO0Oo0O0Oo0[i])) {
                return i;
            }
        }
        return -1;
    }

    public final void oOo0Oo0oO0Oo0O0Oo0(int i) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(i >= this.o0OoO0oO0oOoO0O0oO);
        String[] strArr = this.oOo0Oo0oO0Oo0O0Oo0;
        int length = strArr.length;
        if (length >= i) {
            return;
        }
        int i2 = length >= 3 ? this.o0OoO0oO0oOoO0O0oO * 2 : 3;
        if (i <= i2) {
            i = i2;
        }
        this.oOo0Oo0oO0Oo0O0Oo0 = (String[]) Arrays.copyOf(strArr, i);
        this.O0OoO0OoOoOo0oO0oO = Arrays.copyOf(this.O0OoO0OoOoOo0oO0oO, i);
    }

    public final String toString() {
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        try {
            O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0, new oO0o0O0O0o0o0oOo0o("").oOoO0O0O0o0oOoOoO0);
            return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0);
        } catch (IOException e) {
            throw new com.github.catvod.spider.merge.oOo0oOo0O0oO0o0oO0.o0OoO0oO0oOoO0O0oO(e);
        }
    }
}
