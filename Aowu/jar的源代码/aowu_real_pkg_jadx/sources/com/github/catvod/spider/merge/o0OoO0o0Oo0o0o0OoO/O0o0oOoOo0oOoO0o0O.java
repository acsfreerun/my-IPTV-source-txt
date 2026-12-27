package com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO;

import java.util.ArrayList;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0o0oOoOo0oOoO0o0O implements Runnable {
    public final /* synthetic */ int O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ ArrayList O0o0oOoOo0oOoO0o0O;
    public final /* synthetic */ ArrayList O0oOoOoO0O0O0O0o0O;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ o0O0oO0O0oO0O0o0Oo oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0o0oOoOo0oOoO0o0O(int i, int i2, o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo, ArrayList arrayList, ArrayList arrayList2) {
        this.o0OoO0oO0oOoO0O0oO = i2;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0o0oo0o0oo0o0o0oo;
        this.O0OoO0OoOoOo0oO0oO = i;
        this.O0o0oOoOo0oOoO0o0O = arrayList;
        this.O0oOoOoO0O0O0O0o0O = arrayList2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                ArrayList arrayList = this.O0o0oOoOo0oOoO0o0O;
                int size = arrayList.size();
                o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.oOo0Oo0oO0Oo0O0Oo0;
                int i = this.O0OoO0OoOoOo0oO0oO;
                if (i >= size || ((Integer) arrayList.get(i)).intValue() < 0) {
                    o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0.o0o0o0oOoO0oOo0OoO();
                    break;
                } else {
                    int iIntValue = ((Integer) arrayList.get(i)).intValue();
                    ((Boolean) this.O0oOoOoO0O0O0O0o0O.get(i)).getClass();
                    if (i >= 0) {
                        try {
                            if (i < o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0.O0o0oOoOo0oOoO0o0O.size()) {
                                ArrayList arrayList2 = o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0.O0o0oOoOo0oOoO0o0O;
                                oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (i < 0 || i >= arrayList2.size()) ? null : (oOo0Oo0oO0Oo0O0Oo0) arrayList2.get(i);
                                if (ooo0oo0oo0oo0o0oo0 == null || iIntValue < 0) {
                                    o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0.o0o0o0oOoO0oOo0OoO();
                                    break;
                                } else {
                                    try {
                                        ooo0oo0oo0oo0o0oo0.O0OoO0OoOoOo0oO0oO();
                                        break;
                                    } catch (Exception unused) {
                                        ooo0oo0oo0oo0o0oo0.O0OoO0OoOoOo0oO0oO();
                                        return;
                                    }
                                }
                            }
                        } catch (Exception unused2) {
                            o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0.o0o0o0oOoO0oOo0OoO();
                            return;
                        }
                    }
                }
                break;
            default:
                o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo2 = this.oOo0Oo0oO0Oo0O0Oo0;
                com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = o0o0oo0o0oo0o0o0oo2.o0o0oO0o0O0O0OoOo0;
                int i2 = this.O0OoO0OoOoOo0oO0oO;
                oo0o0o0o0oooo0o0oo.O0OoO0OoOoOo0oO0oO(i2, false);
                if (o0o0oo0o0oo0o0o0oo2.o0OoO0oO0oOoO0O0oO) {
                    o0o0oo0o0oo0o0o0oo2.OoO0oOoO0O0Oo0oO0o.postDelayed(new O0o0oOoOo0oOoO0o0O(i2, 0, o0o0oo0o0oo0o0o0oo2, this.O0o0oOoOo0oOoO0o0O, this.O0oOoOoO0O0O0O0o0O), 100L);
                    break;
                }
                break;
        }
    }
}
