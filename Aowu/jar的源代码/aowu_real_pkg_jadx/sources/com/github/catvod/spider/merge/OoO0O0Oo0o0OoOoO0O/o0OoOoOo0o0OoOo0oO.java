package com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O;

import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.PSfish;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class o0OoOoOo0o0OoOo0oO implements Runnable {
    public final /* synthetic */ List O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ PSfish oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ o0OoOoOo0o0OoOo0oO(PSfish pSfish, List list, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = pSfish;
        this.O0OoO0OoOoOo0oO0oO = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        List list = this.O0OoO0OoOoOo0oO0oO;
        PSfish pSfish = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                AwInit.execute(new o0OoOoOo0o0OoOo0oO(pSfish, list, 1));
                break;
            default:
                pSfish.action((String) list.get(0));
                break;
        }
    }
}
