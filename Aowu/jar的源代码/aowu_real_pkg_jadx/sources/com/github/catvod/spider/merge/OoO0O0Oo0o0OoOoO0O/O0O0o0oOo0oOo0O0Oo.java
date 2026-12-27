package com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O;

import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.MyUpCloud;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0O0o0oOo0oOo0O0Oo implements Runnable {
    public final /* synthetic */ List O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ MyUpCloud oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0O0o0oOo0oOo0O0Oo(MyUpCloud myUpCloud, List list, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = myUpCloud;
        this.O0OoO0OoOoOo0oO0oO = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        List list = this.O0OoO0OoOoOo0oO0oO;
        MyUpCloud myUpCloud = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                AwInit.execute(new O0O0o0oOo0oOo0O0Oo(myUpCloud, list, 1));
                break;
            default:
                myUpCloud.action((String) list.get(0));
                break;
        }
    }
}
