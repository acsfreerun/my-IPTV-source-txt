package com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O;

import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.MyBaidu;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class OoO0O0O0O0Oo0oO0O0 implements Runnable {
    public final /* synthetic */ List O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ MyBaidu oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ OoO0O0O0O0Oo0oO0O0(MyBaidu myBaidu, List list, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = myBaidu;
        this.O0OoO0OoOoOo0oO0oO = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        List list = this.O0OoO0OoOoOo0oO0oO;
        MyBaidu myBaidu = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                AwInit.execute(new OoO0O0O0O0Oo0oO0O0(myBaidu, list, 1));
                break;
            default:
                myBaidu.action((String) list.get(0));
                break;
        }
    }
}
