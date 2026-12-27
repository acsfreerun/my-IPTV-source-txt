package com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoO0oO0oOoO0O0oO implements Runnable {
    public final /* synthetic */ o0O0oO0O0oO0O0o0Oo O0OoO0OoOoOo0oO0oO;
    public final InputStream o0OoO0oO0oOoO0O0oO;
    public final Socket oOo0Oo0oO0Oo0O0Oo0;

    public o0OoO0oO0oOoO0O0oO(o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo, InputStream inputStream, Socket socket) {
        this.O0OoO0OoOoOo0oO0oO = o0o0oo0o0oo0o0o0oo;
        this.o0OoO0oO0oOoO0O0oO = inputStream;
        this.oOo0Oo0oO0Oo0O0Oo0 = socket;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        OutputStream outputStream;
        InputStream inputStream = this.o0OoO0oO0oOoO0O0oO;
        o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.O0OoO0OoOoOo0oO0oO;
        Socket socket = this.oOo0Oo0oO0Oo0O0Oo0;
        OutputStream outputStream2 = null;
        try {
            try {
                outputStream = socket.getOutputStream();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = new O0O0o0OoOo0oO0oO0o(o0o0oo0o0oo0o0o0oo, new com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO(4), this.o0OoO0oO0oOoO0O0oO, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O();
            }
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                o0O0oO0O0oO0O0o0Oo.oO0o0O0O0o0o0oOo0o.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(outputStream2);
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(inputStream);
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(socket);
            o0o0oo0o0oo0o0o0oo.O0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0.remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(outputStream2);
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(inputStream);
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(socket);
            o0o0oo0o0oo0o0o0oo.O0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0.remove(this);
            throw th;
        }
        o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(inputStream);
        o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(socket);
        o0o0oo0o0oo0o0o0oo.O0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0.remove(this);
    }
}
