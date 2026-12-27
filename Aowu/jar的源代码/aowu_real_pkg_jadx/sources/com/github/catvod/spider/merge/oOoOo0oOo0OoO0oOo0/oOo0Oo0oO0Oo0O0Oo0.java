package com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0;

import java.util.Iterator;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oOo0Oo0oO0Oo0O0Oo0 implements Iterator {
    public int o0OoO0oO0oOoO0O0oO = 0;
    public final /* synthetic */ O0OoO0OoOoOo0oO0oO oOo0Oo0oO0Oo0O0Oo0;

    public oOo0Oo0oO0Oo0O0Oo0(O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO) {
        this.oOo0Oo0oO0Oo0O0Oo0 = o0OoO0OoOoOo0oO0oO;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO;
        while (true) {
            int i = this.o0OoO0oO0oOoO0O0oO;
            o0OoO0OoOoOo0oO0oO = this.oOo0Oo0oO0Oo0O0Oo0;
            if (i >= o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO || !O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0[i])) {
                break;
            }
            this.o0OoO0oO0oOoO0O0oO++;
        }
        return this.o0OoO0oO0oOoO0O0oO < o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO;
    }

    @Override // java.util.Iterator
    public final Object next() {
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = this.oOo0Oo0oO0Oo0O0Oo0;
        String[] strArr = o0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0;
        int i = this.o0OoO0oO0oOoO0O0oO;
        o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = new o0OoO0oO0oOoO0O0oO(strArr[i], (String) o0OoO0OoOoOo0oO0oO.O0OoO0OoOoOo0oO0oO[i], o0OoO0OoOoOo0oO0oO);
        this.o0OoO0oO0oOoO0O0oO++;
        return o0ooo0oo0oooo0o0oo;
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.o0OoO0oO0oOoO0O0oO - 1;
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0.o0o0o0OoOo0o0oO0oO(i);
    }
}
