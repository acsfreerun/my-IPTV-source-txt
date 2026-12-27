package com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0o0oOoO0oOo0OoO extends SSLSocketFactory {
    public static final O0oOoOoO0O0O0O0o0O O0o0oOoOo0oOoO0o0O = new O0oOoOoO0O0O0O0o0O();
    public String[] O0OoO0OoOoOo0oO0oO;
    public SSLSocketFactory o0OoO0oO0oOoO0O0oO;
    public String[] oOo0Oo0oO0Oo0O0Oo0;

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        Socket socketCreateSocket = this.o0OoO0oO0oOoO0O0oO.createSocket(socket, str, i, z);
        if (socketCreateSocket instanceof SSLSocket) {
            o0OoO0oO0oOoO0O0oO((SSLSocket) socketCreateSocket);
        }
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.oOo0Oo0oO0Oo0O0Oo0;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.oOo0Oo0oO0Oo0O0Oo0;
    }

    public final void o0OoO0oO0oOoO0O0oO(SSLSocket sSLSocket) {
        String[] strArr = this.O0OoO0OoOoOo0oO0oO;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = this.oOo0Oo0oO0Oo0O0Oo0;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i) throws IOException {
        Socket socketCreateSocket = this.o0OoO0oO0oOoO0O0oO.createSocket(str, i);
        if (socketCreateSocket instanceof SSLSocket) {
            o0OoO0oO0oOoO0O0oO((SSLSocket) socketCreateSocket);
        }
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
        Socket socketCreateSocket = this.o0OoO0oO0oOoO0O0oO.createSocket(str, i, inetAddress, i2);
        if (socketCreateSocket instanceof SSLSocket) {
            o0OoO0oO0oOoO0O0oO((SSLSocket) socketCreateSocket);
        }
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        Socket socketCreateSocket = this.o0OoO0oO0oOoO0O0oO.createSocket(inetAddress, i);
        if (socketCreateSocket instanceof SSLSocket) {
            o0OoO0oO0oOoO0O0oO((SSLSocket) socketCreateSocket);
        }
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        Socket socketCreateSocket = this.o0OoO0oO0oOoO0O0oO.createSocket(inetAddress, i, inetAddress2, i2);
        if (socketCreateSocket instanceof SSLSocket) {
            o0OoO0oO0oOoO0O0oO((SSLSocket) socketCreateSocket);
        }
        return socketCreateSocket;
    }
}
