package com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oO0O0O0O0oOoO0O0Oo implements Closeable {
    public int O0O0o0OoOo0oO0oO0o;
    public final InputStream O0OoO0OoOoOo0oO0oO;
    public final long O0o0oOoOo0oOoO0o0O;
    public final int o0OoO0oO0oOoO0O0oO;
    public boolean o0o0oO0o0O0O0OoOo0;
    public boolean oO0o0O0O0o0o0oOo0o;
    public final String oOo0Oo0oO0Oo0O0Oo0;
    public boolean oOoO0O0O0o0oOoOoO0;
    public final o0o0oO0o0O0O0OoOo0 O0oOoOoO0O0O0O0o0O = new o0o0oO0o0O0O0OoOo0(this);
    public final HashMap o0o0o0oOoO0oOo0OoO = new HashMap();

    public oO0O0O0O0oOoO0O0Oo(int i, String str, InputStream inputStream, long j) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
        this.O0OoO0OoOoOo0oO0oO = inputStream;
        this.O0o0oOoOo0oOoO0o0O = j;
        this.oO0o0O0O0o0o0oOo0o = j < 0;
        this.oOoO0O0O0o0oOoOoO0 = true;
    }

    public static void O0OoO0OoOoOo0oO0oO(PrintWriter printWriter, String str, String str2) {
        printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
    }

    public final void O0O0o0OoOo0oO0oO0o(boolean z) {
        this.o0o0oO0o0O0O0OoOo0 = z;
    }

    public final void O0o0oOoOo0oOoO0o0O(OutputStream outputStream) throws IOException, NumberFormatException {
        String str = this.oOo0Oo0oO0Oo0O0Oo0;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        int i = this.o0OoO0oO0oOoO0O0oO;
        try {
            if (i == 0) {
                throw new Error("sendResponse(): Status can't be null.");
            }
            PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, new oOo0Oo0oO0Oo0O0Oo0(str).o0OoO0oO0oOoO0O0oO())), false);
            printWriter.append("HTTP/1.1 ").append("" + oO0o0O0O0o0o0oOo0o.O0o0oOoOo0oOoO0o0O(i) + " " + oO0o0O0O0o0o0oOo0o.O0OoO0OoOoOo0oO0oO(i)).append(" \r\n");
            if (str != null) {
                O0OoO0OoOoOo0oO0oO(printWriter, "Content-Type", str);
            }
            if (o0OoO0oO0oOoO0O0oO("date") == null) {
                O0OoO0OoOoOo0oO0oO(printWriter, "Date", simpleDateFormat.format(new Date()));
            }
            for (Map.Entry entry : this.O0oOoOoO0O0O0O0o0O.entrySet()) {
                O0OoO0OoOoOo0oO0oO(printWriter, (String) entry.getKey(), (String) entry.getValue());
            }
            if (o0OoO0oO0oOoO0O0oO("connection") == null) {
                O0OoO0OoOoOo0oO0oO(printWriter, "Connection", this.oOoO0O0O0o0oOoOoO0 ? "keep-alive" : "close");
            }
            if (o0OoO0oO0oOoO0O0oO("content-length") != null) {
                this.o0o0oO0o0O0O0OoOo0 = false;
            }
            if (this.o0o0oO0o0O0O0OoOo0) {
                O0OoO0OoOoOo0oO0oO(printWriter, "Content-Encoding", "gzip");
                this.oO0o0O0O0o0o0oOo0o = true;
            }
            InputStream inputStream = this.O0OoO0OoOoOo0oO0oO;
            long jO0o0o0oOoO0oOo0OoO = inputStream != null ? this.O0o0oOoOo0oOoO0o0O : 0L;
            if (this.O0O0o0OoOo0oO0oO0o != 5 && this.oO0o0O0O0o0o0oOo0o) {
                O0OoO0OoOoOo0oO0oO(printWriter, "Transfer-Encoding", "chunked");
            } else if (!this.o0o0oO0o0O0O0OoOo0) {
                jO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO(printWriter, jO0o0o0oOoO0oOo0OoO);
            }
            printWriter.append("\r\n");
            printWriter.flush();
            if (this.O0O0o0OoOo0oO0oO0o != 5 && this.oO0o0O0O0o0o0oOo0o) {
                oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new oOoO0O0O0o0oOoOoO0(outputStream);
                if (this.o0o0oO0o0O0O0OoOo0) {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(oooo0o0o0o0oooooo0);
                    O0oOoOoO0O0O0O0o0O(gZIPOutputStream, -1L);
                    gZIPOutputStream.finish();
                } else {
                    O0oOoOoO0O0O0O0o0O(oooo0o0o0o0oooooo0, -1L);
                }
                oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO();
            } else if (this.o0o0oO0o0O0O0OoOo0) {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(outputStream);
                O0oOoOoO0O0O0O0o0O(gZIPOutputStream2, -1L);
                gZIPOutputStream2.finish();
            } else {
                O0oOoOoO0O0O0O0o0O(outputStream, jO0o0o0oOoO0oOo0OoO);
            }
            outputStream.flush();
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(inputStream);
        } catch (IOException e) {
            o0O0oO0O0oO0O0o0Oo.oO0o0O0O0o0o0oOo0o.log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
        }
    }

    public final void O0oOoOoO0O0O0O0o0O(OutputStream outputStream, long j) throws IOException {
        byte[] bArr = new byte[16384];
        boolean z = j == -1;
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            int i = this.O0OoO0OoOoOo0oO0oO.read(bArr, 0, (int) (z ? 16384L : Math.min(j, 16384L)));
            if (i <= 0) {
                return;
            }
            outputStream.write(bArr, 0, i);
            if (!z) {
                j -= i;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.O0OoO0OoOoOo0oO0oO;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final String o0OoO0oO0oOoO0O0oO(String str) {
        return (String) this.o0o0o0oOoO0oOo0OoO.get(str.toLowerCase());
    }

    public final long o0o0o0oOoO0oOo0OoO(PrintWriter printWriter, long j) throws NumberFormatException {
        String strO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO("content-length");
        if (strO0OoO0oO0oOoO0O0oO != null) {
            try {
                j = Long.parseLong(strO0OoO0oO0oOoO0O0oO);
            } catch (NumberFormatException unused) {
                o0O0oO0O0oO0O0o0Oo.oO0o0O0O0o0o0oOo0o.severe("content-length was no number ".concat(strO0OoO0oO0oOoO0O0oO));
            }
        }
        printWriter.print("Content-Length: " + j + "\r\n");
        return j;
    }

    public final void o0o0oO0o0O0O0OoOo0(int i) {
        this.O0O0o0OoOo0oO0oO0o = i;
    }

    public final void oO0o0O0O0o0o0oOo0o(boolean z) {
        this.oOoO0O0O0o0oOoOoO0 = z;
    }

    public final boolean oOo0Oo0oO0Oo0O0Oo0() {
        return "close".equals(o0OoO0oO0oOoO0O0oO("connection"));
    }
}
