package com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0;

import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.OoO0oO0O0oO0O0oO0o;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0Oo0oO0o0oO0OoO0o;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.o0OoOo0O0o0OoOoOoO;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.oOo0OoO0O0oO0o0oOo;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class oOoO0O0O0o0oOoOoO0 extends o0OoOoOo0O0OoOoOo0 {
    public static final String o0o0oO0o0O0O0OoOo0;
    public static final List oO0o0O0O0o0o0oOo0o = Collections.EMPTY_LIST;
    public O0OoO0OoOoOo0oO0oO O0O0o0OoOo0oO0oO0o;
    public final o0Oo0oO0o0oO0OoO0o O0o0oOoOo0oOoO0o0O;
    public WeakReference O0oOoOoO0O0O0O0o0O;
    public List o0o0o0oOoO0oOo0OoO;

    static {
        Pattern.compile("\\s+");
        o0o0oO0o0O0O0OoOo0 = "/".concat("baseUri");
    }

    public oOoO0O0O0o0oOoOoO0(o0Oo0oO0o0oO0OoO0o o0oo0oo0o0oo0ooo0o, String str, O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(o0oo0oo0o0oo0ooo0o);
        this.o0o0o0oOoO0oOo0OoO = o0OoOoOo0O0OoOoOo0.O0OoO0OoOoOo0oO0oO;
        this.O0O0o0OoOo0oO0oO0o = o0OoO0OoOoOo0oO0oO;
        this.O0o0oOoOo0oOoO0o0O = o0oo0oo0o0oo0ooo0o;
        if (str != null) {
            oO0oO0oO0O0Oo0OoO0(str);
        }
    }

    public static void Oo0Oo0o0O0Oo0O0O0o(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0, StringBuilder sb) {
        if (o0oooooo0o0oooooo0 instanceof OoO0oOoO0O0Oo0oO0o) {
            sb.append(((OoO0oOoO0O0Oo0oO0o) o0oooooo0o0oooooo0).O0OoO0o0o0oOo0oO0O());
        } else if ((o0oooooo0o0oooooo0 instanceof oOoO0O0O0o0oOoOoO0) && ((oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0).O0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0.equals("br")) {
            sb.append("\n");
        }
    }

    public static boolean OoO0O0Oo0o0OoOoO0O(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0) {
        if (o0oooooo0o0oooooo0 instanceof oOoO0O0O0o0oOoOoO0) {
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0;
            int i = 0;
            while (!oooo0o0o0o0oooooo0.O0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o) {
                oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO;
                i++;
                if (i >= 6 || oooo0o0o0o0oooooo0 == null) {
                }
            }
            return true;
        }
        return false;
    }

    public final oOoO0O0O0o0oOoOoO0 O0OoO0o0o0oOo0oO0O(String str) {
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo = oO0o0O0oOoOoO0OoOo();
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o = o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo instanceof oO0o0O0O0o0o0oOo0o ? (oO0o0O0O0o0o0oOo0o) o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo : null;
        int i = 0;
        if (oo0o0o0o0o0o0ooo0o == null || oo0o0o0o0o0o0ooo0o.oO0O0O0O0oOoO0O0Oo == null) {
            new oOo0OoO0O0oO0o0oOo();
            new o0OoOo0O0o0OoOoOoO();
            new OoO0oO0O0oO0O0oO0o(i, i);
        }
        HashMap map = o0Oo0oO0o0oO0OoO0o.oOoO0O0O0o0oOoOoO0;
        o0Oo0oO0o0oO0OoO0o o0oo0oo0o0oo0ooo0o = (o0Oo0oO0o0oO0OoO0o) map.get(str);
        if (o0oo0oo0o0oo0ooo0o == null) {
            String strO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o(str.trim());
            com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(strO0Oo0o0O0o0o0o0O0o);
            o0oo0oo0o0oo0ooo0o = (o0Oo0oO0o0oO0OoO0o) map.get(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0Oo0o0O0o0o0o0O0o(strO0Oo0o0O0o0o0o0O0o));
            if (o0oo0oo0o0oo0ooo0o == null) {
                o0oo0oo0o0oo0ooo0o = new o0Oo0oO0o0oO0OoO0o(strO0Oo0o0O0o0o0o0O0o);
                o0oo0oo0o0oo0ooo0o.O0OoO0OoOoOo0oO0oO = false;
            }
        }
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new oOoO0O0O0o0oOoOoO0(o0oo0oo0o0oo0ooo0o, O0oOoOoO0O0O0O0o0O(), null);
        o0o0o0O0O0OoO0oOo0(oooo0o0o0o0oooooo0);
        return oooo0o0o0o0oooooo0;
    }

    public final String O0OoOoO0OoO0o0O0Oo() {
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o;
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        int size = this.o0o0o0oOoO0oOo0OoO.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = (o0OoOoOo0O0OoOoOo0) this.o0o0o0oOoO0oOo0OoO.get(i);
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo = o0oooooo0o0oooooo0.oO0o0O0oOoOoO0OoOo();
            oo0o0o0o0o0o0ooo0o = o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo instanceof oO0o0O0O0o0o0oOo0o ? (oO0o0O0O0o0o0oOo0o) o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo : null;
            if (oo0o0o0o0o0o0ooo0o == null) {
                oo0o0o0o0o0o0ooo0o = new oO0o0O0O0o0o0oOo0o("");
            }
            com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(new com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO(sbOOo0Oo0oO0Oo0O0Oo0, oo0o0o0o0o0o0ooo0o.oOoO0O0O0o0oOoOoO0), o0oooooo0o0oooooo0);
            i++;
        }
        String strO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0);
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo2 = oO0o0O0oOoOoO0OoOo();
        oo0o0o0o0o0o0ooo0o = o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo2 instanceof oO0o0O0O0o0o0oOo0o ? (oO0o0O0O0o0o0oOo0o) o0oooooo0o0oooooo0OO0o0O0oOoOoO0OoOo2 : null;
        return (oo0o0o0o0o0o0ooo0o != null ? oo0o0o0o0o0o0ooo0o.oOoO0O0O0o0oOoOoO0 : new oO0o0O0O0o0o0oOo0o("").oOoO0O0O0o0oOoOoO0).O0oOoOoO0O0O0O0o0O ? strO0O0o0OoOo0oO0oO0o.trim() : strO0O0o0OoOo0oO0oO0o;
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final O0OoO0OoOoOo0oO0oO O0o0oOoOo0oOoO0o0O() {
        if (this.O0O0o0OoOo0oO0oO0o == null) {
            this.O0O0o0OoOo0oO0oO0o = new O0OoO0OoOoOo0oO0oO();
        }
        return this.O0O0o0OoOo0oO0oO0o;
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final String O0oOoOoO0O0O0O0o0O() {
        for (oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = this; oooo0o0o0o0oooooo0 != null; oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO) {
            O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = oooo0o0o0o0oooooo0.O0O0o0OoOo0oO0oO0o;
            if (o0OoO0OoOoOo0oO0oO != null) {
                String str = o0o0oO0o0O0O0OoOo0;
                if (o0OoO0OoOoOo0oO0oO.oO0o0O0O0o0o0oOo0o(str) != -1) {
                    return oooo0o0o0o0oooooo0.O0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O(str);
                }
            }
        }
        return "";
    }

    public final List Oo0O0o0oO0o0oOoOo0() {
        List list;
        if (this.o0o0o0oOoO0oOo0OoO.size() == 0) {
            return oO0o0O0O0o0o0oOo0o;
        }
        WeakReference weakReference = this.O0oOoOoO0O0O0O0o0O;
        if (weakReference != null && (list = (List) weakReference.get()) != null) {
            return list;
        }
        int size = this.o0o0o0oOoO0oOo0OoO.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = (o0OoOoOo0O0OoOoOo0) this.o0o0o0oOoO0oOo0OoO.get(i);
            if (o0oooooo0o0oooooo0 instanceof oOoO0O0O0o0oOoOoO0) {
                arrayList.add((oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0);
            }
        }
        this.O0oOoOoO0O0O0O0o0O = new WeakReference(arrayList);
        return arrayList;
    }

    public final oOoO0O0O0o0oOoOoO0 Oo0OoO0O0o0OoO0O0o() {
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = this.o0OoO0oO0oOoO0O0oO;
        if (o0oooooo0o0oooooo0 == null) {
            return null;
        }
        List listOo0O0o0oO0o0oOoOo0 = ((oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0).Oo0O0o0oO0o0oOoOo0();
        int size = listOo0O0o0oO0o0oOoOo0.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            if (listOo0O0o0oO0o0oOoOo0.get(i2) == this) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i > 0) {
            return (oOoO0O0O0o0oOoOoO0) listOo0O0o0oO0o0oOoOo0.get(i - 1);
        }
        return null;
    }

    public final boolean OoO0O0OoOo0oOoO0Oo(O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0;
        if (!o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O) {
            return false;
        }
        o0Oo0oO0o0oO0OoO0o o0oo0oo0o0oo0ooo0o = this.O0o0oOoOo0oOoO0o0O;
        if (!o0oo0oo0o0oo0ooo0o.O0o0oOoOo0oOoO0o0O && ((oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) this.o0OoO0oO0oOoO0O0oO) == null || !oooo0o0o0o0oooooo0.O0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O)) {
            return false;
        }
        if (!o0oo0oo0o0oo0ooo0o.O0OoO0OoOoOo0oO0oO) {
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = this.o0OoO0oO0oOoO0O0oO;
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo02 = (oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0;
            if (oooo0o0o0o0oooooo02 == null || oooo0o0o0o0oooooo02.O0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO) {
                o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo02 = null;
                if (o0oooooo0o0oooooo0 != null && this.oOo0Oo0oO0Oo0O0Oo0 > 0) {
                    o0oooooo0o0oooooo02 = (o0OoOoOo0O0OoOoOo0) o0oooooo0o0oooooo0.oOoO0O0O0o0oOoOoO0().get(this.oOo0Oo0oO0Oo0O0Oo0 - 1);
                }
                if (o0oooooo0o0oooooo02 != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final String OoO0oO0O0oO0O0oO0o() {
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        for (o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 : this.o0o0o0oOoO0oOo0OoO) {
            if (o0oooooo0o0oooooo0 instanceof o0o0o0oOoO0oOo0OoO) {
                sbOOo0Oo0oO0Oo0O0Oo0.append(((o0o0o0oOoO0oOo0OoO) o0oooooo0o0oooooo0).O0OoO0o0o0oOo0oO0O());
            } else if (o0oooooo0o0oooooo0 instanceof O0oOoOoO0O0O0O0o0O) {
                sbOOo0Oo0oO0Oo0O0Oo0.append(((O0oOoOoO0O0O0O0o0O) o0oooooo0o0oooooo0).O0OoO0o0o0oOo0oO0O());
            } else if (o0oooooo0o0oooooo0 instanceof oOoO0O0O0o0oOoOoO0) {
                sbOOo0Oo0oO0Oo0O0Oo0.append(((oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0).OoO0oO0O0oO0O0oO0o());
            } else if (o0oooooo0o0oooooo0 instanceof O0o0oOoOo0oOoO0o0O) {
                sbOOo0Oo0oO0Oo0O0Oo0.append(((O0o0oOoOo0oOoO0o0O) o0oooooo0o0oooooo0).O0OoO0o0o0oOo0oO0O());
            }
        }
        return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0);
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public void OoO0oOoO0O0Oo0oO0o(Appendable appendable, int i, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) throws IOException {
        boolean z;
        if (OoO0O0OoOo0oOoO0Oo(o0O0o0OoOo0oO0oO0o) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0)) {
            o0OoOoOo0O0OoOoOo0.o0o0o0OoOo0o0oO0oO(appendable, i, o0O0o0OoOo0oO0oO0o);
        }
        Appendable appendableAppend = appendable.append('<');
        o0Oo0oO0o0oO0OoO0o o0oo0oo0o0oo0ooo0o = this.O0o0oOoOo0oOoO0o0O;
        appendableAppend.append(o0oo0oo0o0oo0ooo0o.o0OoO0oO0oOoO0O0oO);
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = this.O0O0o0OoOo0oO0oO0o;
        if (o0OoO0OoOoOo0oO0oO != null) {
            o0OoO0OoOoOo0oO0oO.O0O0o0OoOo0oO0oO0o(appendable, o0O0o0OoOo0oO0oO0o);
        }
        if (!this.o0o0o0oOoO0oOo0OoO.isEmpty() || (!(z = o0oo0oo0o0oo0ooo0o.O0oOoOoO0O0O0O0o0O) && !o0oo0oo0o0oo0ooo0o.o0o0o0oOoO0oOo0OoO)) {
            appendable.append('>');
        } else if (o0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o == 1 && z) {
            appendable.append('>');
        } else {
            appendable.append(" />");
        }
    }

    public final boolean OoOo0Oo0Oo0o0o0Oo0(String str) {
        String str2;
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = this.O0O0o0OoOo0oO0oO0o;
        if (o0OoO0OoOoOo0oO0oO == null) {
            return false;
        }
        String strO0o0o0oOoO0oOo0OoO = o0OoO0OoOoOo0oO0oO.o0o0o0oOoO0oOo0OoO("class");
        int length = strO0o0o0oOoO0oOo0OoO.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(strO0o0o0oOoO0oOo0OoO);
            }
            int i = 0;
            boolean z = false;
            int i2 = 0;
            while (i < length) {
                if (!Character.isWhitespace(strO0o0o0oOoO0oOo0OoO.charAt(i))) {
                    str2 = str;
                    if (!z) {
                        i2 = i;
                        z = true;
                    }
                } else if (z) {
                    if (i - i2 == length2) {
                        str2 = str;
                        if (strO0o0o0oOoO0oOo0OoO.regionMatches(true, i2, str2, 0, length2)) {
                            return true;
                        }
                    } else {
                        str2 = str;
                    }
                    z = false;
                } else {
                    str2 = str;
                }
                i++;
                str = str2;
            }
            String str3 = str;
            if (z && length - i2 == length2) {
                return strO0o0o0oOoO0oOo0OoO.regionMatches(true, i2, str3, 0, length2);
            }
        }
        return false;
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final o0OoOoOo0O0OoOoOo0 o0Oo0o0O0o0o0o0O0o() {
        return (oOoO0O0O0o0oOoOoO0) this.o0OoO0oO0oOoO0O0oO;
    }

    public final int o0Oo0oO0o0oO0OoO0o() {
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) this.o0OoO0oO0oOoO0O0oO;
        if (oooo0o0o0o0oooooo0 == null) {
            return 0;
        }
        List listOo0O0o0oO0o0oOoOo0 = oooo0o0o0o0oooooo0.Oo0O0o0oO0o0oOoOo0();
        int size = listOo0O0o0oO0o0oOoOo0.size();
        for (int i = 0; i < size; i++) {
            if (listOo0O0o0oO0o0oOoOo0.get(i) == this) {
                return i;
            }
        }
        return 0;
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final boolean o0OoO0o0Oo0o0o0OoO() {
        return this.O0O0o0OoOo0oO0oO0o != null;
    }

    public final OoO0oO0O0oO0O0oO0o o0OoOo0O0o0OoOoOoO(String str) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(str);
        com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0ooOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0OoOoOo0O0OoOoOo0.oOoO0O0O0o0oOoOoO0(str);
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(o0o0o0oooo0o0oo0ooOOoO0O0O0o0oOoOoO0);
        OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0o = new OoO0oO0O0oO0O0oO0o();
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(new com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0(this, ooO0oO0O0oO0O0oO0o, o0o0o0oooo0o0oo0ooOOoO0O0O0o0oOoOoO0), this);
        return ooO0oO0O0oO0O0oO0o;
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public String o0OoOoOo0O0OoOoOo0() {
        return this.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
    }

    public final void o0o0o0O0O0OoO0oOo0(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0) {
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo02 = o0oooooo0o0oooooo0.o0OoO0oO0oOoO0O0oO;
        if (o0oooooo0o0oooooo02 != null) {
            o0oooooo0o0oooooo02.oO0oO0oOo0oO0oO0Oo(o0oooooo0o0oooooo0);
        }
        o0oooooo0o0oooooo0.o0OoO0oO0oOoO0O0oO = this;
        oOoO0O0O0o0oOoOoO0();
        this.o0o0o0oOoO0oOo0OoO.add(o0oooooo0o0oooooo0);
        o0oooooo0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0 = this.o0o0o0oOoO0oOo0OoO.size() - 1;
    }

    public final String o0o0o0o0o0oOoOoOo0() {
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        int size = this.o0o0o0oOoO0oOo0OoO.size();
        for (int i = 0; i < size; i++) {
            Oo0Oo0o0O0Oo0O0O0o((o0OoOoOo0O0OoOoOo0) this.o0o0o0oOoO0oOo0OoO.get(i), sbOOo0Oo0oO0Oo0O0Oo0);
        }
        return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0);
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final int o0o0o0oOoO0oOo0OoO() {
        return this.o0o0o0oOoO0oOo0OoO.size();
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final o0OoOoOo0O0OoOoOo0 o0o0oO0o0O0O0OoOo0() {
        this.o0o0o0oOoO0oOo0OoO.clear();
        return this;
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    /* renamed from: o0oO0oO0O0oO0O0O0o, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public oOoO0O0O0o0oOoOoO0 clone() {
        return (oOoO0O0O0o0oOoOoO0) super.clone();
    }

    public final String oO0Oo0o0oO0o0Oo0Oo() {
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0), this);
        return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0).trim();
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final o0OoOoOo0O0OoOoOo0 oO0o0O0O0o0o0oOo0o(o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0) {
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) super.oO0o0O0O0o0o0oOo0o(o0oooooo0o0oooooo0);
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = this.O0O0o0OoOo0oO0oO0o;
        oooo0o0o0o0oooooo0.O0O0o0OoOo0oO0oO0o = o0OoO0OoOoOo0oO0oO != null ? o0OoO0OoOoOo0oO0oO.clone() : null;
        com.github.catvod.spider.merge.oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new com.github.catvod.spider.merge.oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0(oooo0o0o0o0oooooo0, this.o0o0o0oOoO0oOo0OoO.size());
        oooo0o0o0o0oooooo0.o0o0o0oOoO0oOo0OoO = ooo0oo0oo0oo0o0oo0;
        ooo0oo0oo0oo0o0oo0.addAll(this.o0o0o0oOoO0oOo0OoO);
        return oooo0o0o0o0oooooo0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0] */
    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final o0OoOoOo0O0OoOoOo0 oO0o0O0oOoOoO0OoOo() {
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = this;
        while (true) {
            ?? r1 = oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO;
            if (r1 == 0) {
                return oooo0o0o0o0oooooo0;
            }
            oooo0o0o0o0oooooo0 = r1;
        }
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public void oO0o0o0O0O0oOoOo0o(Appendable appendable, int i, O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) throws IOException {
        boolean zIsEmpty = this.o0o0o0oOoO0oOo0OoO.isEmpty();
        o0Oo0oO0o0oO0OoO0o o0oo0oo0o0oo0ooo0o = this.O0o0oOoOo0oOoO0o0O;
        if (zIsEmpty && (o0oo0oo0o0oo0ooo0o.O0oOoOoO0O0O0O0o0O || o0oo0oo0o0oo0ooo0o.o0o0o0oOoO0oOo0OoO)) {
            return;
        }
        if (o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O && !this.o0o0o0oOoO0oOo0OoO.isEmpty() && o0oo0oo0o0oo0ooo0o.O0o0oOoOo0oOoO0o0O) {
            o0OoOoOo0O0OoOoOo0.o0o0o0OoOo0o0oO0oO(appendable, i, o0O0o0OoOo0oO0oO0o);
        }
        appendable.append("</").append(o0oo0oo0o0oo0ooo0o.o0OoO0oO0oOoO0O0oO).append('>');
    }

    public final void oO0oO0oO0O0Oo0OoO0(String str) {
        O0o0oOoOo0oOoO0o0O().o0OoO0o0Oo0o0o0OoO(o0o0oO0o0O0O0OoOo0, str);
    }

    public final oOoO0O0O0o0oOoOoO0 oOo0OoO0O0oO0o0oOo(String str) {
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0oOoO0O0Oo0OoOo0o(str);
        return new com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0OoOoOo0O0OoOoOo0.oOoO0O0O0o0oOoOoO0(str)).OoO0O0OoOo0oOoO0Oo(this, this);
    }

    public final String oOo0oO0oOo0Oo0o0oO() {
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        for (int i = 0; i < this.o0o0o0oOoO0oOo0OoO.size(); i++) {
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = (o0OoOoOo0O0OoOoOo0) this.o0o0o0oOoO0oOo0OoO.get(i);
            if (o0oooooo0o0oooooo0 instanceof OoO0oOoO0O0Oo0oO0o) {
                OoO0oOoO0O0Oo0oO0o ooO0oOoO0O0Oo0oO0o = (OoO0oOoO0O0Oo0oO0o) o0oooooo0o0oooooo0;
                String strO0OoO0o0o0oOo0oO0O = ooO0oOoO0O0Oo0oO0o.O0OoO0o0o0oOo0oO0O();
                if (OoO0O0Oo0o0OoOoO0O(ooO0oOoO0O0Oo0oO0o.o0OoO0oO0oOoO0O0oO) || (ooO0oOoO0O0Oo0oO0o instanceof O0o0oOoOo0oOoO0o0O)) {
                    sbOOo0Oo0oO0Oo0O0Oo0.append(strO0OoO0o0o0oOo0oO0O);
                } else {
                    com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(sbOOo0Oo0oO0Oo0O0Oo0, strO0OoO0o0o0oOo0oO0O, OoO0oOoO0O0Oo0oO0o.o0oO0oO0O0oO0O0O0o(sbOOo0Oo0oO0Oo0O0Oo0));
                }
            } else if ((o0oooooo0o0oooooo0 instanceof oOoO0O0O0o0oOoOoO0) && ((oOoO0O0O0o0oOoOoO0) o0oooooo0o0oooooo0).O0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0.equals("br") && !OoO0oOoO0O0Oo0oO0o.o0oO0oO0O0oO0O0O0o(sbOOo0Oo0oO0Oo0O0Oo0)) {
                sbOOo0Oo0oO0Oo0O0Oo0.append(" ");
            }
        }
        return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0).trim();
    }

    @Override // com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0
    public final List oOoO0O0O0o0oOoOoO0() {
        if (this.o0o0o0oOoO0oOo0OoO == o0OoOoOo0O0OoOoOo0.O0OoO0OoOoOo0oO0oO) {
            this.o0o0o0oOoO0oOo0OoO = new com.github.catvod.spider.merge.oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0(this, 4);
        }
        return this.o0o0o0oOoO0oOo0OoO;
    }
}
