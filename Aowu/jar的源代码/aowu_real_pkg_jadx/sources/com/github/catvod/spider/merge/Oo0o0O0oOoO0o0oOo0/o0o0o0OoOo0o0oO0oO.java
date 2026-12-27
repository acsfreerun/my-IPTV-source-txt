package com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.logging.Level;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0o0OoOo0o0oO0oO implements Runnable {
    public final /* synthetic */ o0O0oO0O0oO0O0o0Oo O0OoO0OoOoOo0oO0oO;
    public IOException o0OoO0oO0oOoO0O0oO;
    public boolean oOo0Oo0oO0Oo0O0Oo0 = false;

    public o0o0o0OoOo0o0oO0oO(o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo) {
        this.O0OoO0OoOoOo0oO0oO = o0o0oo0o0oo0o0o0oo;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        try {
            this.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0.bind(new InetSocketAddress(this.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO, 2626));
            this.oOo0Oo0oO0Oo0O0Oo0 = true;
            do {
                try {
                    Socket socketAccept = this.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0.accept();
                    socketAccept.setSoTimeout(5000);
                    InputStream inputStream = socketAccept.getInputStream();
                    o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.O0OoO0OoOoOo0oO0oO;
                    o0o0oo0o0oo0o0o0oo.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(new o0OoO0oO0oOoO0O0oO(o0o0oo0o0oo0o0o0oo, inputStream, socketAccept));
                } catch (IOException e) {
                    o0O0oO0O0oO0O0o0Oo.oO0o0O0O0o0o0oOo0o.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                }
            } while (!this.O0OoO0OoOoOo0oO0oO.oOo0Oo0oO0Oo0O0Oo0.isClosed());
        } catch (IOException e2) {
            this.o0OoO0oO0oOoO0O0oO = e2;
        }
    }
}
