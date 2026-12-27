package com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class o0O0oO0O0oO0O0o0Oo {
    public Thread O0OoO0OoOoOo0oO0oO;
    public final O0o0oOoOo0oOoO0o0O O0o0oOoOo0oOoO0o0O = new O0o0oOoOo0oOoO0o0O();
    public final String o0OoO0oO0oOoO0O0oO;
    public volatile ServerSocket oOo0Oo0oO0Oo0O0Oo0;
    public static final Pattern O0oOoOoO0O0O0O0o0O = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
    public static final Pattern o0o0o0oOoO0oOo0OoO = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
    public static final Pattern O0O0o0OoOo0oO0oO0o = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
    public static final Logger oO0o0O0O0o0o0oOo0o = Logger.getLogger(o0O0oO0O0oO0O0o0Oo.class.getName());

    public o0O0oO0O0oO0O0o0Oo(String str) {
        this.o0OoO0oO0oOoO0O0oO = str;
    }

    public static oO0O0O0O0oOoO0O0Oo O0OoO0OoOoOo0oO0oO(int i, String str, String str2) throws UnsupportedEncodingException {
        byte[] bytes;
        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new oOo0Oo0oO0Oo0O0Oo0(str);
        if (str2 == null) {
            return new oO0O0O0O0oOoO0O0Oo(i, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            if (!Charset.forName(ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO()).newEncoder().canEncode(str2) && ooo0oo0oo0oo0o0oo0.O0OoO0OoOoOo0oO0oO == null) {
                ooo0oo0oo0oo0o0oo0 = new oOo0Oo0oO0Oo0O0Oo0(str.concat("; charset=UTF-8"));
            }
            bytes = str2.getBytes(ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO());
        } catch (UnsupportedEncodingException e) {
            oO0o0O0O0o0o0oOo0o.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e);
            bytes = new byte[0];
        }
        return new oO0O0O0O0oOoO0O0Oo(i, ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO, new ByteArrayInputStream(bytes), bytes.length);
    }

    public static final void O0o0oOoOo0oOoO0o0O(Object obj) throws IOException {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else {
                    if (!(obj instanceof ServerSocket)) {
                        throw new IllegalArgumentException("Unknown object to close");
                    }
                    ((ServerSocket) obj).close();
                }
            } catch (IOException e) {
                oO0o0O0O0o0o0oOo0o.log(Level.SEVERE, "Could not close", (Throwable) e);
            }
        }
    }

    public static boolean oO0o0O0O0o0o0oOo0o(oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo) {
        String str = oo0o0o0o0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0;
        if (str != null) {
            return str.toLowerCase().contains("text/") || str.toLowerCase().contains("/json");
        }
        return false;
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            oO0o0O0O0o0o0oOo0o.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e);
            return null;
        }
    }

    public final void O0O0o0OoOo0oO0oO0o() throws InterruptedException {
        try {
            O0o0oOoOo0oOoO0o0O(this.oOo0Oo0oO0Oo0O0Oo0);
            O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.O0o0oOoOo0oOoO0o0O;
            o0o0oOoOo0oOoO0o0O.getClass();
            ArrayList arrayList = new ArrayList(o0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) obj;
                O0o0oOoOo0oOoO0o0O(o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO);
                O0o0oOoOo0oOoO0o0O(o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0);
            }
            Thread thread = this.O0OoO0OoOoOo0oO0oO;
            if (thread != null) {
                thread.join();
            }
        } catch (Exception e) {
            oO0o0O0O0o0o0oOo0o.log(Level.SEVERE, "Could not stop all connections", (Throwable) e);
        }
    }

    public abstract oO0O0O0O0oOoO0O0Oo O0oOoOoO0O0O0O0o0O(O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o);

    public final void o0o0o0oOoO0oOo0OoO() throws IOException {
        this.oOo0Oo0oO0Oo0O0Oo0 = new ServerSocket();
        this.oOo0Oo0oO0Oo0O0Oo0.setReuseAddress(true);
        o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo = new o0o0o0OoOo0o0oO0oO(this);
        Thread thread = new Thread(o0o0o0oooo0o0oo0oo);
        this.O0OoO0OoOoOo0oO0oO = thread;
        thread.setDaemon(false);
        this.O0OoO0OoOoOo0oO0oO.setName("NanoHttpd Main Listener");
        this.O0OoO0OoOoOo0oO0oO.start();
        while (!o0o0o0oooo0o0oo0oo.oOo0Oo0oO0Oo0O0Oo0 && o0o0o0oooo0o0oo0oo.o0OoO0oO0oOoO0O0oO == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        IOException iOException = o0o0o0oooo0o0oo0oo.o0OoO0oO0oOoO0O0oO;
        if (iOException != null) {
            throw iOException;
        }
    }
}
