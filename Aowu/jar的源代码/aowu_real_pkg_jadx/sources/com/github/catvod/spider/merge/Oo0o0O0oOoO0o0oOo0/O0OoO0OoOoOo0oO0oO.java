package com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0OoO0OoOoOo0oO0oO implements Iterable {
    public final HashMap o0OoO0oO0oOoO0O0oO = new HashMap();
    public final ArrayList oOo0Oo0oO0Oo0O0Oo0 = new ArrayList();

    public O0OoO0OoOoOo0oO0oO(HashMap map) {
        String str = (String) map.get("cookie");
        if (str != null) {
            for (String str2 : str.split(";")) {
                String[] strArrSplit = str2.trim().split("=");
                if (strArrSplit.length == 2) {
                    this.o0OoO0oO0oOoO0O0oO.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.o0OoO0oO0oOoO0O0oO.keySet().iterator();
    }

    public final void o0OoO0oO0oOoO0O0oO() {
        Iterator it = this.oOo0Oo0oO0Oo0O0Oo0.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }
}
