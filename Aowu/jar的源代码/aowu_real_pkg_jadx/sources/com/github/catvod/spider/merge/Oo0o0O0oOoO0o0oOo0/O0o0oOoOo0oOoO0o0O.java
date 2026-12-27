package com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0o0oOoOo0oOoO0o0O {
    public long o0OoO0oO0oOoO0O0oO;
    public final List oOo0Oo0oO0Oo0O0Oo0 = Collections.synchronizedList(new ArrayList());

    public final void o0OoO0oO0oOoO0O0oO(o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        this.o0OoO0oO0oOoO0O0oO++;
        Thread thread = new Thread(o0ooo0oo0oooo0o0oo);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.o0OoO0oO0oOoO0O0oO + ")");
        this.oOo0Oo0oO0Oo0O0Oo0.add(o0ooo0oo0oooo0o0oo);
        thread.start();
    }
}
