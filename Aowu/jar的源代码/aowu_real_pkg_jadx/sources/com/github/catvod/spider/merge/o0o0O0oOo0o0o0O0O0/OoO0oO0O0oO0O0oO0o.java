package com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0;

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class OoO0oO0O0oO0O0oO0o extends ArrayList {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;

    public /* synthetic */ OoO0oO0O0oO0O0oO0o() {
        this.o0OoO0oO0oOoO0O0oO = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 O0OoO0OoOoOo0oO0oO() {
        if (isEmpty()) {
            return null;
        }
        return (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 O0o0oOoOo0oOoO0o0O() {
        if (isEmpty()) {
            return null;
        }
        return (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) get(size() - 1);
    }

    public String O0oOoOoO0O0O0O0o0O() {
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        int size = size();
        int i = 0;
        while (i < size) {
            Object obj = get(i);
            i++;
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) obj;
            if (sbOOo0Oo0oO0Oo0O0Oo0.length() != 0) {
                sbOOo0Oo0oO0Oo0O0Oo0.append(" ");
            }
            sbOOo0Oo0oO0Oo0O0Oo0.append(oooo0o0o0o0oooooo0.oO0Oo0o0oO0o0Oo0Oo());
        }
        return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0);
    }

    @Override // java.util.ArrayList
    public Object clone() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0o = new OoO0oO0O0oO0O0oO0o(size(), 1);
                int size = size();
                int i = 0;
                while (i < size) {
                    Object obj = get(i);
                    i++;
                    ooO0oO0O0oO0O0oO0o.add(((com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) obj).O0O0o0OoOo0oO0oO0o());
                }
                return ooO0oO0O0oO0O0oO0o;
            default:
                return super.clone();
        }
    }

    public String o0OoO0oO0oOoO0O0oO(String str) {
        int size = size();
        int i = 0;
        while (i < size) {
            Object obj = get(i);
            i++;
            com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) obj;
            if (oooo0o0o0o0oooooo0.oO0O0O0O0oOoO0O0Oo(str)) {
                return oooo0o0o0o0oooooo0.O0OoO0OoOoOo0oO0oO(str);
            }
        }
        return "";
    }

    public boolean oOo0Oo0oO0Oo0O0Oo0() {
        return size() < 0;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
                int size = size();
                int i = 0;
                while (i < size) {
                    Object obj = get(i);
                    i++;
                    com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0) obj;
                    if (sbOOo0Oo0oO0Oo0O0Oo0.length() != 0) {
                        sbOOo0Oo0oO0Oo0O0Oo0.append("\n");
                    }
                    sbOOo0Oo0oO0Oo0O0Oo0.append(oooo0o0o0o0oooooo0.O0oOo0OoOo0o0o0o0o());
                }
                return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0);
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OoO0oO0O0oO0O0oO0o(int i, int i2) {
        super(i);
        this.o0OoO0oO0oOoO0O0oO = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OoO0oO0O0oO0O0oO0o(Collection collection) {
        super(collection);
        this.o0OoO0oO0oOoO0O0oO = 1;
    }
}
