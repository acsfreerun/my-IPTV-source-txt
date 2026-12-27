package com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0;

import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoO0oO0oOoO0O0oO {
    public boolean o0OoO0o0Oo0o0o0OoO;
    public final String o0OoO0oO0oOoO0O0oO;
    public oOo0Oo0oO0Oo0O0Oo0 o0o0o0OoOo0o0oO0oO;
    public volatile String o0o0oO0o0O0O0OoOo0;
    public boolean oO0O0O0O0oOoO0O0Oo;
    public volatile boolean oO0o0O0O0o0o0oOo0o;
    public volatile IOException oOoO0O0O0o0oOoOoO0;
    public final long O0o0oOoOo0oOoO0o0O = SystemClock.elapsedRealtime();
    public final CountDownLatch o0o0o0oOoO0oOo0OoO = new CountDownLatch(1);
    public final AtomicBoolean O0O0o0OoOo0oO0oO0o = new AtomicBoolean();
    public final long O0oOoOoO0O0O0O0o0O = 30000;
    public final Map oOo0Oo0oO0Oo0O0Oo0 = Collections.unmodifiableMap(new LinkedHashMap());
    public final String O0OoO0OoOoOo0oO0oO = null;

    public o0OoO0oO0oOoO0O0oO(String str) {
        this.o0OoO0oO0oOoO0O0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(str);
    }

    public final synchronized boolean o0OoO0oO0oOoO0O0oO(String str, IOException iOException) {
        if (this.oO0o0O0O0o0o0oOo0o) {
            return false;
        }
        this.o0o0oO0o0O0O0OoOo0 = str;
        this.oOoO0O0O0o0oOoOoO0 = iOException;
        this.oO0o0O0O0o0o0oOo0o = true;
        this.o0o0o0oOoO0oOo0OoO.countDown();
        return true;
    }

    public final long oOo0Oo0oO0Oo0O0Oo0() {
        return Math.max(0L, this.O0oOoOoO0O0O0O0o0O - (SystemClock.elapsedRealtime() - this.O0o0oOoOo0oOoO0o0O));
    }
}
