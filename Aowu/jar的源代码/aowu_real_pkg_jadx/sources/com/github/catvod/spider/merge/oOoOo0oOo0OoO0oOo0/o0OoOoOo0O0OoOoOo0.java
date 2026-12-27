package com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class o0OoOoOo0O0OoOoOo0 implements Cloneable {
    public static final List O0OoO0OoOoOo0oO0oO = Collections.EMPTY_LIST;
    public o0OoOoOo0O0OoOoOo0 o0OoO0oO0oOoO0O0oO;
    public int oOo0Oo0oO0Oo0O0Oo0;

    public static void o0o0o0OoOo0o0oO0oO(Appendable appendable, int i, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        String strValueOf;
        Appendable appendableAppend = appendable.append('\n');
        int iMin = i * o0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO;
        int i2 = o0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o;
        String[] strArr = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO;
        if (!(iMin >= 0)) {
            throw new com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.O0OoO0OoOoOo0oO0oO("width must be >= 0");
        }
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(i2 >= -1);
        if (i2 != -1) {
            iMin = Math.min(iMin, i2);
        }
        String[] strArr2 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO;
        if (iMin < 21) {
            strValueOf = strArr2[iMin];
        } else {
            char[] cArr = new char[iMin];
            for (int i3 = 0; i3 < iMin; i3++) {
                cArr[i3] = ' ';
            }
            strValueOf = String.valueOf(cArr);
        }
        appendableAppend.append(strValueOf);
    }

    @Override // 
    /* renamed from: O0O0o0OoOo0oO0oO0o */
    public o0OoOoOo0O0OoOoOo0 clone() {
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0OO0o0O0O0o0o0oOo0o = oO0o0O0O0o0o0oOo0o(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(o0oooooo0o0oooooo0OO0o0O0O0o0o0oOo0o);
        while (!linkedList.isEmpty()) {
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = (o0OoOoOo0O0OoOoOo0) linkedList.remove();
            int iO0o0o0oOoO0oOo0OoO = o0oooooo0o0oooooo0.o0o0o0oOoO0oOo0OoO();
            for (int i = 0; i < iO0o0o0oOoO0oOo0OoO; i++) {
                List listOOoO0O0O0o0oOoOoO0 = o0oooooo0o0oooooo0.oOoO0O0O0o0oOoOoO0();
                o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0OO0o0O0O0o0o0oOo0o2 = ((o0OoOoOo0O0OoOoOo0) listOOoO0O0O0o0oOoOoO0.get(i)).oO0o0O0O0o0o0oOo0o(o0oooooo0o0oooooo0);
                listOOoO0O0O0o0oOoOoO0.set(i, o0oooooo0o0oooooo0OO0o0O0O0o0o0oOo0o2);
                linkedList.add(o0oooooo0o0oooooo0OO0o0O0O0o0o0oOo0o2);
            }
        }
        return o0oooooo0o0oooooo0OO0o0O0O0o0o0oOo0o;
    }

    public String O0OoO0OoOoOo0oO0oO(String str) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(str);
        if (!o0OoO0o0Oo0o0o0OoO()) {
            return "";
        }
        String strO0o0o0oOoO0oOo0OoO = O0o0oOoOo0oOoO0o0O().o0o0o0oOoO0oOo0OoO(str);
        return strO0o0o0oOoO0oOo0OoO.length() > 0 ? strO0o0o0oOoO0oOo0OoO : str.startsWith("abs:") ? o0OoO0oO0oOoO0O0oO(str.substring(4)) : "";
    }

    public abstract O0OoO0OoOoOo0oO0oO O0o0oOoOo0oOoO0o0O();

    public String O0oOo0OoOo0o0o0o0o() {
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo = oO0o0O0oOoOoO0OoOo();
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o = o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo instanceof oO0o0O0O0o0o0oOo0o ? (oO0o0O0O0o0o0oOo0o) o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo : null;
        if (oo0o0o0o0o0o0ooo0o == null) {
            oo0o0o0o0o0o0ooo0o = new oO0o0O0O0o0o0oOo0o("");
        }
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(new com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO(sbOOo0Oo0oO0Oo0O0Oo0, oo0o0o0o0o0o0ooo0o.oOoO0O0O0o0oOoOoO0), this);
        return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0);
    }

    public final void O0oOoO0O0Oo0OoOo0o() {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(this.o0OoO0oO0oOoO0O0oO);
        this.o0OoO0oO0oOoO0O0oO.oO0oO0oOo0oO0oO0Oo(this);
    }

    public abstract String O0oOoOoO0O0O0O0o0O();

    public abstract void OoO0oOoO0O0Oo0oO0o(Appendable appendable, int i, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o);

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final o0OoOoOo0O0OoOoOo0 o0O0oO0O0oO0O0o0Oo() {
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = this.o0OoO0oO0oOoO0O0oO;
        if (o0oooooo0o0oooooo0 == null) {
            return null;
        }
        List listOOoO0O0O0o0oOoOoO0 = o0oooooo0o0oooooo0.oOoO0O0O0o0oOoOoO0();
        int i = this.oOo0Oo0oO0Oo0O0Oo0 + 1;
        if (listOOoO0O0O0o0oOoOoO0.size() > i) {
            return (o0OoOoOo0O0OoOoOo0) listOOoO0O0O0o0oOoOoO0.get(i);
        }
        return null;
    }

    public o0OoOoOo0O0OoOoOo0 o0Oo0o0O0o0o0o0O0o() {
        return this.o0OoO0oO0oOoO0O0oO;
    }

    public abstract boolean o0OoO0o0Oo0o0o0OoO();

    public String o0OoO0oO0oOoO0O0oO(String str) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(str);
        if (!o0OoO0o0Oo0o0o0OoO() || O0o0oOoOo0oOoO0o0O().o0o0oO0o0O0O0OoOo0(str) == -1) {
            return "";
        }
        String strO0oOoOoO0O0O0O0o0O = O0oOoOoO0O0O0O0o0O();
        String strO0o0o0oOoO0oOo0OoO = O0o0oOoOo0oOoO0o0O().o0o0o0oOoO0oOo0OoO(str);
        Pattern pattern = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O;
        String strReplaceAll = pattern.matcher(strO0oOoOoO0O0O0O0o0O).replaceAll("");
        String strReplaceAll2 = pattern.matcher(strO0o0o0oOoO0oOo0OoO).replaceAll("");
        try {
            try {
                return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0O0o0o0oOo0o(new URL(strReplaceAll), strReplaceAll2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(strReplaceAll2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO.matcher(strReplaceAll2).find() ? strReplaceAll2 : "";
        }
    }

    public abstract String o0OoOoOo0O0OoOoOo0();

    public abstract int o0o0o0oOoO0oOo0OoO();

    public abstract o0OoOoOo0O0OoOoOo0 o0o0oO0o0O0O0OoOo0();

    public final boolean oO0O0O0O0oOoO0O0Oo(String str) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(str);
        if (!o0OoO0o0Oo0o0o0OoO()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (O0o0oOoOo0oOoO0o0O().o0o0oO0o0O0O0OoOo0(strSubstring) != -1 && !o0OoO0oO0oOoO0O0oO(strSubstring).isEmpty()) {
                return true;
            }
        }
        return O0o0oOoOo0oOoO0o0O().o0o0oO0o0O0O0OoOo0(str) != -1;
    }

    public final void oO0OoOoO0o0Oo0Oo0o(int i) {
        int iO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO();
        if (iO0o0o0oOoO0oOo0OoO == 0) {
            return;
        }
        List listOOoO0O0O0o0oOoOoO0 = oOoO0O0O0o0oOoOoO0();
        while (i < iO0o0o0oOoO0oOo0OoO) {
            ((o0OoOoOo0O0OoOoOo0) listOOoO0O0O0o0oOoOoO0.get(i)).oOo0Oo0oO0Oo0O0Oo0 = i;
            i++;
        }
    }

    public o0OoOoOo0O0OoOoOo0 oO0o0O0O0o0o0oOo0o(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0) {
        try {
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo02 = (o0OoOoOo0O0OoOoOo0) super.clone();
            o0oooooo0o0oooooo02.o0OoO0oO0oOoO0O0oO = o0oooooo0o0oooooo0;
            o0oooooo0o0oooooo02.oOo0Oo0oO0Oo0O0Oo0 = o0oooooo0o0oooooo0 == null ? 0 : this.oOo0Oo0oO0Oo0O0Oo0;
            if (o0oooooo0o0oooooo0 == null && !(this instanceof oO0o0O0O0o0o0oOo0o)) {
                o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo = oO0o0O0oOoOoO0OoOo();
                oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o = o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo instanceof oO0o0O0O0o0o0oOo0o ? (oO0o0O0O0o0o0oOo0o) o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo : null;
                if (oo0o0o0o0o0o0ooo0o != null) {
                    oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o2 = new oO0o0O0O0o0o0oOo0o(oo0o0o0o0o0o0ooo0o.O0oOoOoO0O0O0O0o0O());
                    O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = oo0o0o0o0o0o0ooo0o.O0O0o0OoOo0oO0oO0o;
                    if (o0OoO0OoOoOo0oO0oO != null) {
                        oo0o0o0o0o0o0ooo0o2.O0O0o0OoOo0oO0oO0o = o0OoO0OoOoOo0oO0oO.clone();
                    }
                    oo0o0o0o0o0o0ooo0o2.oOoO0O0O0o0oOoOoO0 = oo0o0o0o0o0o0ooo0o.oOoO0O0O0o0oOoOoO0.clone();
                    o0oooooo0o0oooooo02.o0OoO0oO0oOoO0O0oO = oo0o0o0o0o0o0ooo0o2;
                    oo0o0o0o0o0o0ooo0o2.oOoO0O0O0o0oOoOoO0().add(o0oooooo0o0oooooo02);
                }
            }
            return o0oooooo0o0oooooo02;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public o0OoOoOo0O0OoOoOo0 oO0o0O0oOoOoO0OoOo() {
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = this;
        while (true) {
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo02 = o0oooooo0o0oooooo0.o0OoO0oO0oOoO0O0oO;
            if (o0oooooo0o0oooooo02 == null) {
                return o0oooooo0o0oooooo0;
            }
            o0oooooo0o0oooooo0 = o0oooooo0o0oooooo02;
        }
    }

    public abstract void oO0o0o0O0O0oOoOo0o(Appendable appendable, int i, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o);

    public void oO0oO0oOo0oO0oO0Oo(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(o0oooooo0o0oooooo0.o0OoO0oO0oOoO0O0oO == this);
        int i = o0oooooo0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0;
        oOoO0O0O0o0oOoOoO0().remove(i);
        oO0OoOoO0o0Oo0Oo0o(i);
        o0oooooo0o0oooooo0.o0OoO0oO0oOoO0O0oO = null;
    }

    public final void oOo0Oo0oO0Oo0O0Oo0(int i, o0OoOoOo0O0OoOoOo0... o0oooooo0o0oooooo0Arr) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(o0oooooo0o0oooooo0Arr);
        if (o0oooooo0o0oooooo0Arr.length == 0) {
            return;
        }
        List listOOoO0O0O0o0oOoOoO0 = oOoO0O0O0o0oOoOoO0();
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0O0Oo0o0O0o0o0o0O0o = o0oooooo0o0oooooo0Arr[0].o0Oo0o0O0o0o0o0O0o();
        if (o0oooooo0o0oooooo0O0Oo0o0O0o0o0o0O0o != null && o0oooooo0o0oooooo0O0Oo0o0O0o0o0o0O0o.o0o0o0oOoO0oOo0OoO() == o0oooooo0o0oooooo0Arr.length) {
            List listOOoO0O0O0o0oOoOoO02 = o0oooooo0o0oooooo0O0Oo0o0O0o0o0o0O0o.oOoO0O0O0o0oOoOoO0();
            int length = o0oooooo0o0oooooo0Arr.length;
            while (true) {
                int i2 = length - 1;
                if (length <= 0) {
                    boolean z = o0o0o0oOoO0oOo0OoO() == 0;
                    o0oooooo0o0oooooo0O0Oo0o0O0o0o0o0O0o.o0o0oO0o0O0O0OoOo0();
                    listOOoO0O0O0o0oOoOoO0.addAll(i, Arrays.asList(o0oooooo0o0oooooo0Arr));
                    int length2 = o0oooooo0o0oooooo0Arr.length;
                    while (true) {
                        int i3 = length2 - 1;
                        if (length2 <= 0) {
                            break;
                        }
                        o0oooooo0o0oooooo0Arr[i3].o0OoO0oO0oOoO0O0oO = this;
                        length2 = i3;
                    }
                    if (z && o0oooooo0o0oooooo0Arr[0].oOo0Oo0oO0Oo0O0Oo0 == 0) {
                        return;
                    }
                    oO0OoOoO0o0Oo0Oo0o(i);
                    return;
                }
                if (o0oooooo0o0oooooo0Arr[i2] != listOOoO0O0O0o0oOoOoO02.get(i2)) {
                    break;
                } else {
                    length = i2;
                }
            }
        }
        for (o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 : o0oooooo0o0oooooo0Arr) {
            if (o0oooooo0o0oooooo0 == null) {
                throw new com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.O0OoO0OoOoOo0oO0oO("Array must not contain any null objects");
            }
        }
        for (o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo02 : o0oooooo0o0oooooo0Arr) {
            o0oooooo0o0oooooo02.getClass();
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo03 = o0oooooo0o0oooooo02.o0OoO0oO0oOoO0O0oO;
            if (o0oooooo0o0oooooo03 != null) {
                o0oooooo0o0oooooo03.oO0oO0oOo0oO0oO0Oo(o0oooooo0o0oooooo02);
            }
            o0oooooo0o0oooooo02.o0OoO0oO0oOoO0O0oO = this;
        }
        listOOoO0O0O0o0oOoOoO0.addAll(i, Arrays.asList(o0oooooo0o0oooooo0Arr));
        oO0OoOoO0o0Oo0Oo0o(i);
    }

    public abstract List oOoO0O0O0o0oOoOoO0();

    public String toString() {
        return O0oOo0OoOo0o0o0o0o();
    }
}
