package com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo;

import android.text.TextUtils;
import com.github.catvod.spider.AwInit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0o0oOoOo0oOoO0o0O implements Runnable {
    public final AtomicBoolean o0OoO0oO0oOoO0O0oO = new AtomicBoolean(false);
    public final /* synthetic */ O0O0o0OoOo0oO0oO0o oOo0Oo0oO0Oo0O0Oo0;

    public O0o0oOoOo0oOoO0o0O(O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        this.oOo0Oo0oO0Oo0O0Oo0 = o0O0o0OoOo0oO0oO0o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
        AtomicBoolean atomicBoolean = o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O;
        while (true) {
            AtomicBoolean atomicBoolean2 = this.o0OoO0oO0oOoO0O0oO;
            if (atomicBoolean2.get() || atomicBoolean.get()) {
                return;
            }
            try {
                com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0O0oOoOoO0O0O0O0o0O = o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(o0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o);
                if (ooo0oo0oo0oo0o0oo0O0oOoOoO0O0O0O0o0O == null) {
                    return;
                }
                AwInit.run(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(this, ooo0oo0oo0oo0o0oo0O0oOoOoO0O0O0O0o0O, 3));
                com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = (com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0oOoOoO0O0O0O0o0O) ooo0oo0oo0oo0o0oo0O0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0;
                if (o0oOoOoO0O0O0O0o0O != com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0oOoOoO0O0O0O0o0O.O0OoO0OoOoOo0oO0oO && o0oOoOoO0O0O0O0o0O != com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O && o0oOoOoO0O0O0O0o0O != com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O) {
                    Thread.sleep(1500L);
                }
                return;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            } catch (Throwable th) {
                if (atomicBoolean2.get() || atomicBoolean.get()) {
                    return;
                }
                String strO0o0o0oOoO0oOo0OoO = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2777, new byte[0]), th);
                if (!TextUtils.isEmpty(strO0o0o0oOoO0oOo0OoO)) {
                    if (strO0o0o0oOoO0oOo0OoO.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28216), new byte[]{-70, -123, -76, -95, -118, -1}))) {
                        return;
                    }
                    if (strO0o0o0oOoO0oOo0OoO.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2352, new byte[]{57, 39, 7, 120}))) {
                        return;
                    }
                    if (strO0o0o0oOoO0oOo0OoO.toLowerCase().contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28568, new byte[]{70, -72, 70, -70, 70, -75, 70, -72, 70, -66, 70, -73, 70, -66, 70, -65}))) {
                        return;
                    }
                    if (strO0o0o0oOoO0oOo0OoO.toLowerCase().contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6129), new byte[]{10, 111, 10, 108, 10, 96, 10, 108, 10, 109, 10, 101, 10, 102, 10, 110, 10, 96}))) {
                        return;
                    }
                }
                AwInit.run(new o0OoO0oO0oOoO0O0oO(o0O0o0OoOo0oO0oO0o, O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5139, new byte[]{83, -125, 73, -24, 67, 92, 81, -22, 89, 44, 86, 8, 104, -33, -68, -54}), th), 2));
                return;
            }
        }
    }
}
