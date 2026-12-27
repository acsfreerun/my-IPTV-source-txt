package com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo;

import com.github.catvod.spider.AwInit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0o0oOoO0oOo0OoO implements Runnable {
    public final /* synthetic */ O0O0o0OoOo0oO0oO0o O0OoO0OoOoOo0oO0oO;
    public final AtomicBoolean o0OoO0oO0oOoO0O0oO = new AtomicBoolean(false);
    public int oOo0Oo0oO0Oo0O0Oo0 = Math.max(60, 0);

    public o0o0o0oOoO0oOo0OoO(O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        this.O0OoO0OoOoOo0oO0oO = o0O0o0OoOo0oO0oO0o;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        AtomicBoolean atomicBoolean;
        final int i;
        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o;
        while (true) {
            atomicBoolean = this.o0OoO0oO0oOoO0O0oO;
            boolean z = atomicBoolean.get();
            i = 1;
            o0O0o0OoOo0oO0oO0o = this.O0OoO0OoOoOo0oO0oO;
            if (z || o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O.get() || this.oOo0Oo0oO0Oo0O0Oo0 <= 0) {
                break;
            }
            final int i2 = 0;
            AwInit.run(new Runnable(this) { // from class: com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo.O0oOoOoO0O0O0O0o0O
                public final /* synthetic */ o0o0o0oOoO0oOo0OoO oOo0Oo0oO0Oo0O0Oo0;

                {
                    this.oOo0Oo0oO0Oo0O0Oo0 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = i2;
                    o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = this.oOo0Oo0oO0Oo0O0Oo0;
                    switch (i3) {
                        case 0:
                            O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o2 = o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO;
                            AtomicBoolean atomicBoolean2 = o0O0o0OoOo0oO0oO0o2.O0o0oOoOo0oOoO0o0O;
                            com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = o0O0o0OoOo0oO0oO0o2.O0OoO0OoOoOo0oO0oO;
                            if (!atomicBoolean2.get()) {
                                int i4 = o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0;
                                o0o0oOoOo0oOoO0o0O.getClass();
                                o0o0oOoOo0oOoO0o0O.oO0o0o0O0O0oOoOo0o = Math.max(i4, 0);
                                StringBuilder sb = new StringBuilder();
                                sb.append(o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0);
                                o0o0oOoOo0oOoO0o0O.o0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-83, -5, -126, -54, 122, -81, -90, 96}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19437, sb);
                                o0o0oOoOo0oOoO0o0O.o0OoOoOo0O0OoOoOo0 = false;
                                o0O0o0OoOo0oO0oO0o2.o0O0oO0O0oO0O0o0Oo();
                                break;
                            }
                            break;
                        default:
                            O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o3 = o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO;
                            AtomicBoolean atomicBoolean3 = o0O0o0OoOo0oO0oO0o3.O0o0oOoOo0oOoO0o0O;
                            com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O2 = o0O0o0OoOo0oO0oO0o3.O0OoO0OoOoOo0oO0oO;
                            if (!atomicBoolean3.get()) {
                                o0o0oOoOo0oOoO0o0O2.getClass();
                                o0o0oOoOo0oOoO0o0O2.oO0o0o0O0O0oOoOo0o = Math.max(0, 0);
                                o0o0oOoOo0oOoO0o0O2.o0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10165), new byte[]{-5, -74, 56, 102, 50, -21, 35, -90, -48, 102});
                                o0o0oOoOo0oOoO0o0O2.o0OoOoOo0O0OoOoOo0 = true;
                                o0O0o0OoOo0oO0oO0o3.o0O0oO0O0oO0O0o0Oo();
                                break;
                            }
                            break;
                    }
                }
            });
            try {
                Thread.sleep(1000L);
                this.oOo0Oo0oO0Oo0O0Oo0--;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        if (atomicBoolean.get() || o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O.get()) {
            return;
        }
        AwInit.run(new Runnable(this) { // from class: com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo.O0oOoOoO0O0O0O0o0O
            public final /* synthetic */ o0o0o0oOoO0oOo0OoO oOo0Oo0oO0Oo0O0Oo0;

            {
                this.oOo0Oo0oO0Oo0O0Oo0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i;
                o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = this.oOo0Oo0oO0Oo0O0Oo0;
                switch (i3) {
                    case 0:
                        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o2 = o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO;
                        AtomicBoolean atomicBoolean2 = o0O0o0OoOo0oO0oO0o2.O0o0oOoOo0oOoO0o0O;
                        com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = o0O0o0OoOo0oO0oO0o2.O0OoO0OoOoOo0oO0oO;
                        if (!atomicBoolean2.get()) {
                            int i4 = o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0;
                            o0o0oOoOo0oOoO0o0O.getClass();
                            o0o0oOoOo0oOoO0o0O.oO0o0o0O0O0oOoOo0o = Math.max(i4, 0);
                            StringBuilder sb = new StringBuilder();
                            sb.append(o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0);
                            o0o0oOoOo0oOoO0o0O.o0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-83, -5, -126, -54, 122, -81, -90, 96}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19437, sb);
                            o0o0oOoOo0oOoO0o0O.o0OoOoOo0O0OoOoOo0 = false;
                            o0O0o0OoOo0oO0oO0o2.o0O0oO0O0oO0O0o0Oo();
                            break;
                        }
                        break;
                    default:
                        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o3 = o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO;
                        AtomicBoolean atomicBoolean3 = o0O0o0OoOo0oO0oO0o3.O0o0oOoOo0oOoO0o0O;
                        com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O2 = o0O0o0OoOo0oO0oO0o3.O0OoO0OoOoOo0oO0oO;
                        if (!atomicBoolean3.get()) {
                            o0o0oOoOo0oOoO0o0O2.getClass();
                            o0o0oOoOo0oOoO0o0O2.oO0o0o0O0O0oOoOo0o = Math.max(0, 0);
                            o0o0oOoOo0oOoO0o0O2.o0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10165), new byte[]{-5, -74, 56, 102, 50, -21, 35, -90, -48, 102});
                            o0o0oOoOo0oOoO0o0O2.o0OoOoOo0O0OoOoOo0 = true;
                            o0O0o0OoOo0oO0oO0o3.o0O0oO0O0oO0O0o0Oo();
                            break;
                        }
                        break;
                }
            }
        });
    }
}
