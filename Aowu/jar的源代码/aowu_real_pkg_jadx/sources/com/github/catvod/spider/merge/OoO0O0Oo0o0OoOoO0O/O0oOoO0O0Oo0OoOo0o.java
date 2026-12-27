package com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O;

import com.github.catvod.spider.AAConfig;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0oOoO0O0Oo0OoOo0o implements Runnable {
    public final /* synthetic */ List O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ AAConfig oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0oOoO0O0Oo0OoOo0o(AAConfig aAConfig, List list, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = aAConfig;
        this.O0OoO0OoOoOo0oO0oO = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        List list = this.O0OoO0OoOoOo0oO0oO;
        AAConfig aAConfig = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                O0oOoO0O0Oo0OoOo0o o0oOoO0O0Oo0OoOo0o = new O0oOoO0O0Oo0OoOo0o(aAConfig, list, 1);
                if (o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) {
                    AwInit.execute(o0oOoO0O0Oo0OoOo0o);
                    break;
                }
                break;
            default:
                String str = (String) list.get(0);
                if (o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) {
                    aAConfig.action(str);
                    break;
                }
                break;
        }
    }
}
