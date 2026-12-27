package com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.regex.Matcher;
import javax.net.ssl.SSLException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0O0o0OoOo0oO0oO0o {
    public int O0O0o0OoOo0oO0oO0o;
    public final BufferedInputStream O0OoO0OoOoOo0oO0oO;
    public int O0o0oOoOo0oOoO0o0O;
    public int O0oOoOoO0O0O0O0o0O;
    public String o0OoO0o0Oo0o0o0OoO;
    public final com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ o0O0oO0O0oO0O0o0Oo o0o0o0OoOo0o0oO0oO;
    public String o0o0o0oOoO0oOo0OoO;
    public HashMap o0o0oO0o0O0O0OoOo0;
    public final String oO0O0O0O0oOoO0O0Oo;
    public HashMap oO0o0O0O0o0o0oOo0o;
    public final OutputStream oOo0Oo0oO0Oo0O0Oo0;
    public O0OoO0OoOoOo0oO0oO oOoO0O0O0o0oOoOoO0;

    public O0O0o0OoOo0oO0oO0o(o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo, com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
        this.o0o0o0OoOo0o0oO0oO = o0o0oo0o0oo0o0o0oo;
        this.o0OoO0oO0oOoO0O0oO = o0ooo0oo0oooo0o0oo;
        this.O0OoO0OoOoOo0oO0oO = new BufferedInputStream(inputStream, 8192);
        this.oOo0Oo0oO0Oo0O0Oo0 = outputStream;
        this.oO0O0O0O0oOoO0O0Oo = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
            inetAddress.getHostName().getClass();
        }
        this.o0o0oO0o0O0O0OoOo0 = new HashMap();
    }

    public static void O0OoO0OoOoOo0oO0oO(String str, Map map) {
        String strTrim;
        String strOOo0Oo0oO0Oo0O0Oo0;
        if (str == null) {
            return;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(61);
            if (iIndexOf >= 0) {
                strTrim = o0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0(strNextToken.substring(0, iIndexOf)).trim();
                strOOo0Oo0oO0Oo0O0Oo0 = o0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0(strNextToken.substring(iIndexOf + 1));
            } else {
                strTrim = o0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0(strNextToken).trim();
                strOOo0Oo0oO0Oo0O0Oo0 = "";
            }
            List arrayList = (List) map.get(strTrim);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(strTrim, arrayList);
            }
            arrayList.add(strOOo0Oo0oO0Oo0O0Oo0);
        }
    }

    public static int O0oOoOoO0O0O0O0o0O(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i) {
                return 0;
            }
            byte b = bArr[i3];
            if (b == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                return i3 + 4;
            }
            if (b == 10 && bArr[i4] == 10) {
                return i3 + 2;
            }
            i3 = i4;
        }
    }

    public static int[] o0o0o0oOoO0oOo0OoO(ByteBuffer byteBuffer, byte[] bArr) {
        int[] iArr = new int[0];
        if (byteBuffer.remaining() < bArr.length) {
            return iArr;
        }
        int length = bArr.length + 4096;
        byte[] bArr2 = new byte[length];
        int iRemaining = byteBuffer.remaining() < length ? byteBuffer.remaining() : length;
        byteBuffer.get(bArr2, 0, iRemaining);
        int length2 = iRemaining - bArr.length;
        int i = 0;
        do {
            for (int i2 = 0; i2 < length2; i2++) {
                for (int i3 = 0; i3 < bArr.length && bArr2[i2 + i3] == bArr[i3]; i3++) {
                    if (i3 == bArr.length - 1) {
                        int[] iArr2 = new int[iArr.length + 1];
                        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                        iArr2[iArr.length] = i + i2;
                        iArr = iArr2;
                    }
                }
            }
            i += length2;
            System.arraycopy(bArr2, length - bArr.length, bArr2, 0, bArr.length);
            length2 = length - bArr.length;
            if (byteBuffer.remaining() < length2) {
                length2 = byteBuffer.remaining();
            }
            byteBuffer.get(bArr2, bArr.length, length2);
        } while (length2 > 0);
        return iArr;
    }

    public final HashMap O0O0o0OoOo0oO0oO0o() {
        HashMap map = new HashMap();
        for (String str : this.oO0o0O0O0o0o0oOo0o.keySet()) {
            map.put(str, ((List) this.oO0o0O0O0o0o0oOo0o.get(str)).get(0));
        }
        return map;
    }

    public final void O0o0oOoOo0oOoO0o0O() throws IOException {
        o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.o0o0o0OoOo0o0oO0oO;
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = this.o0OoO0oO0oOoO0O0oO;
        BufferedInputStream bufferedInputStream = this.O0OoO0OoOoOo0oO0oO;
        OutputStream outputStream = this.oOo0Oo0oO0Oo0O0Oo0;
        try {
            try {
                try {
                    try {
                        byte[] bArr = new byte[8192];
                        boolean z = false;
                        this.O0o0oOoOo0oOoO0o0O = 0;
                        this.O0oOoOoO0O0O0O0o0O = 0;
                        bufferedInputStream.mark(8192);
                        try {
                            int i = bufferedInputStream.read(bArr, 0, 8192);
                            if (i == -1) {
                                o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(bufferedInputStream);
                                o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(outputStream);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                            while (i > 0) {
                                int i2 = this.O0oOoOoO0O0O0O0o0O + i;
                                this.O0oOoOoO0O0O0O0o0O = i2;
                                int iO0oOoOoO0O0O0O0o0O = O0oOoOoO0O0O0O0o0O(i2, bArr);
                                this.O0o0oOoOo0oOoO0o0O = iO0oOoOoO0O0O0O0o0O;
                                if (iO0oOoOoO0O0O0O0o0O > 0) {
                                    break;
                                }
                                int i3 = this.O0oOoOoO0O0O0O0o0O;
                                i = bufferedInputStream.read(bArr, i3, 8192 - i3);
                            }
                            if (this.O0o0oOoOo0oOoO0o0O < this.O0oOoOoO0O0O0O0o0O) {
                                bufferedInputStream.reset();
                                bufferedInputStream.skip(this.O0o0oOoOo0oOoO0o0O);
                            }
                            this.oO0o0O0O0o0o0oOo0o = new HashMap();
                            HashMap map = this.o0o0oO0o0O0O0OoOo0;
                            if (map == null) {
                                this.o0o0oO0o0O0O0OoOo0 = new HashMap();
                            } else {
                                map.clear();
                            }
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.O0oOoOoO0O0O0O0o0O)));
                            HashMap map2 = new HashMap();
                            o0OoO0oO0oOoO0O0oO(bufferedReader, map2, this.oO0o0O0O0o0o0oOo0o, this.o0o0oO0o0O0O0OoOo0);
                            String str = this.oO0O0O0O0oOoO0O0Oo;
                            if (str != null) {
                                this.o0o0oO0o0O0O0OoOo0.put("remote-addr", str);
                                this.o0o0oO0o0O0O0OoOo0.put("http-client-ip", str);
                            }
                            int iO0OoO0oO0oOoO0O0oO = oO0o0O0O0o0o0oOo0o.o0OoO0oO0oOoO0O0oO((String) map2.get("method"));
                            this.O0O0o0OoOo0oO0oO0o = iO0OoO0oO0oOoO0O0oO;
                            if (iO0OoO0oO0oOoO0O0oO == 0) {
                                throw new o0OoO0o0Oo0o0o0OoO(13, "BAD REQUEST: Syntax error. HTTP verb " + ((String) map2.get("method")) + " unhandled.");
                            }
                            this.o0o0o0oOoO0oOo0OoO = (String) map2.get("uri");
                            this.oOoO0O0O0o0oOoOoO0 = new O0OoO0OoOoOo0oO0oO(this.o0o0oO0o0O0O0OoOo0);
                            String str2 = (String) this.o0o0oO0o0O0O0OoOo0.get("connection");
                            boolean z2 = "HTTP/1.1".equals(this.o0OoO0o0Oo0o0o0OoO) && (str2 == null || !str2.matches("(?i).*close.*"));
                            oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0ooO0oOoOoO0O0O0O0o0O = o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O(this);
                            String str3 = (String) this.o0o0oO0o0O0O0OoOo0.get("accept-encoding");
                            this.oOoO0O0O0o0oOoOoO0.o0OoO0oO0oOoO0O0oO();
                            oo0o0o0o0oooo0o0ooO0oOoOoO0O0O0O0o0O.o0o0oO0o0O0O0OoOo0(this.O0O0o0OoOo0oO0oO0o);
                            if (o0O0oO0O0oO0O0o0Oo.oO0o0O0O0o0o0oOo0o(oo0o0o0o0oooo0o0ooO0oOoOoO0O0O0O0o0O) && str3 != null && str3.contains("gzip")) {
                                z = true;
                            }
                            oo0o0o0o0oooo0o0ooO0oOoOoO0O0O0O0o0O.O0O0o0OoOo0oO0oO0o(z);
                            oo0o0o0o0oooo0o0ooO0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(z2);
                            oo0o0o0o0oooo0o0ooO0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O(outputStream);
                            if (!z2 || oo0o0o0o0oooo0o0ooO0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0()) {
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(oo0o0o0o0oooo0o0ooO0oOoOoO0O0O0O0o0O);
                            o0ooo0oo0oooo0o0oo.O0OoOoO0OoO0o0O0Oo();
                        } catch (SSLException e) {
                            throw e;
                        } catch (IOException unused) {
                            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(bufferedInputStream);
                            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(outputStream);
                            throw new SocketException("NanoHttpd Shutdown");
                        }
                    } catch (o0OoO0o0Oo0o0o0OoO e2) {
                        o0O0oO0O0oO0O0o0Oo.O0OoO0OoOoOo0oO0oO(e2.o0OoO0oO0oOoO0O0oO(), "text/plain", e2.getMessage()).O0o0oOoOo0oOoO0o0O(outputStream);
                        o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(outputStream);
                        o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(null);
                        o0ooo0oo0oooo0o0oo.O0OoOoO0OoO0o0O0Oo();
                    }
                } catch (SSLException e3) {
                    o0O0oO0O0oO0O0o0Oo.O0OoO0OoOoOo0oO0oO(29, "text/plain", "SSL PROTOCOL FAILURE: " + e3.getMessage()).O0o0oOoOo0oOoO0o0O(outputStream);
                    o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(outputStream);
                    o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(null);
                    o0ooo0oo0oooo0o0oo.O0OoOoO0OoO0o0O0Oo();
                } catch (IOException e4) {
                    o0O0oO0O0oO0O0o0Oo.O0OoO0OoOoOo0oO0oO(29, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e4.getMessage()).O0o0oOoOo0oOoO0o0O(outputStream);
                    o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(outputStream);
                    o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(null);
                    o0ooo0oo0oooo0o0oo.O0OoOoO0OoO0o0O0Oo();
                }
            } catch (SocketException e5) {
                throw e5;
            } catch (SocketTimeoutException e6) {
                throw e6;
            }
        } catch (Throwable th) {
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(null);
            o0ooo0oo0oooo0o0oo.O0OoOoO0OoO0o0O0Oo();
            throw th;
        }
    }

    public final void o0OoO0oO0oOoO0O0oO(BufferedReader bufferedReader, HashMap map, HashMap map2, HashMap map3) throws IOException, o0OoO0o0Oo0o0o0OoO {
        String strOOo0Oo0oO0Oo0O0Oo0;
        try {
            String line = bufferedReader.readLine();
            if (line == null) {
                return;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(line);
            if (!stringTokenizer.hasMoreTokens()) {
                throw new o0OoO0o0Oo0o0o0OoO(13, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
            }
            map.put("method", stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreTokens()) {
                throw new o0OoO0o0Oo0o0o0OoO(13, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
            }
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(63);
            if (iIndexOf >= 0) {
                O0OoO0OoOoOo0oO0oO(strNextToken.substring(iIndexOf + 1), map2);
                strOOo0Oo0oO0Oo0O0Oo0 = o0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0(strNextToken.substring(0, iIndexOf));
            } else {
                strOOo0Oo0oO0Oo0O0Oo0 = o0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0(strNextToken);
            }
            if (stringTokenizer.hasMoreTokens()) {
                this.o0OoO0o0Oo0o0o0OoO = stringTokenizer.nextToken();
            } else {
                this.o0OoO0o0Oo0o0o0OoO = "HTTP/1.1";
                o0O0oO0O0oO0O0o0Oo.oO0o0O0O0o0o0oOo0o.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
            }
            String line2 = bufferedReader.readLine();
            while (line2 != null && !line2.trim().isEmpty()) {
                int iIndexOf2 = line2.indexOf(58);
                if (iIndexOf2 >= 0) {
                    map3.put(line2.substring(0, iIndexOf2).trim().toLowerCase(Locale.US), line2.substring(iIndexOf2 + 1).trim());
                }
                line2 = bufferedReader.readLine();
            }
            map.put("uri", strOOo0Oo0oO0Oo0O0Oo0);
        } catch (IOException e) {
            throw new o0OoO0o0Oo0o0o0OoO("SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
        }
    }

    public final String o0o0oO0o0O0O0OoOo0(ByteBuffer byteBuffer, int i, int i2) throws Throwable {
        File file;
        ByteBuffer byteBufferDuplicate;
        FileOutputStream fileOutputStream;
        if (i2 <= 0) {
            return "";
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = this.o0OoO0oO0oOoO0O0oO;
                o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = new o0o0o0oOoO0oOo0OoO((File) o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0);
                ((ArrayList) o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO).add(o0o0o0oooo0ooo0ooo);
                file = o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO;
                byteBufferDuplicate = byteBuffer.duplicate();
                fileOutputStream = new FileOutputStream(file.getAbsolutePath());
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            FileChannel channel = fileOutputStream.getChannel();
            byteBufferDuplicate.position(i).limit(i + i2);
            channel.write(byteBufferDuplicate.slice());
            String absolutePath = file.getAbsolutePath();
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(fileOutputStream);
            return absolutePath;
        } catch (Exception e2) {
            e = e2;
            throw new Error(e);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(fileOutputStream2);
            throw th;
        }
    }

    public final void oO0o0O0O0o0o0oOo0o(HashMap map) throws IOException {
        long j;
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutput dataOutputStream;
        ByteBuffer map2;
        RandomAccessFile randomAccessFile = null;
        try {
            if (this.o0o0oO0o0O0O0OoOo0.containsKey("content-length")) {
                j = Long.parseLong((String) this.o0o0oO0o0O0O0OoOo0.get("content-length"));
            } else {
                j = this.O0o0oOoOo0oOoO0o0O < this.O0oOoOoO0O0O0O0o0O ? r4 - r3 : 0L;
            }
            if (j < 1024) {
                byteArrayOutputStream = new ByteArrayOutputStream();
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            } else {
                try {
                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = this.o0OoO0oO0oOoO0O0oO;
                    o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = new o0o0o0oOoO0oOo0OoO((File) o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0);
                    ((ArrayList) o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO).add(o0o0o0oooo0ooo0ooo);
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(o0o0o0oooo0ooo0ooo.o0OoO0oO0oOoO0O0oO.getAbsolutePath(), "rw");
                    byteArrayOutputStream = null;
                    randomAccessFile = randomAccessFile2;
                    dataOutputStream = randomAccessFile2;
                } catch (Exception e) {
                    throw new Error(e);
                }
            }
            byte[] bArr = new byte[512];
            while (this.O0oOoOoO0O0O0O0o0O >= 0 && j > 0) {
                int i = this.O0OoO0OoOoOo0oO0oO.read(bArr, 0, (int) Math.min(j, 512L));
                this.O0oOoOoO0O0O0O0o0O = i;
                j -= i;
                if (i > 0) {
                    dataOutputStream.write(bArr, 0, i);
                }
            }
            if (byteArrayOutputStream != null) {
                map2 = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
            } else {
                map2 = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                randomAccessFile.seek(0L);
            }
            if (oO0o0O0O0o0o0oOo0o.oOo0Oo0oO0Oo0O0Oo0(3, this.O0O0o0OoOo0oO0oO0o)) {
                oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new oOo0Oo0oO0Oo0O0Oo0((String) this.o0o0oO0o0O0O0OoOo0.get("content-type"));
                String str = ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0;
                if (!"multipart/form-data".equalsIgnoreCase(str)) {
                    byte[] bArr2 = new byte[map2.remaining()];
                    map2.get(bArr2);
                    String strTrim = new String(bArr2, ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO()).trim();
                    if ("application/x-www-form-urlencoded".equalsIgnoreCase(str)) {
                        O0OoO0OoOoOo0oO0oO(strTrim, this.oO0o0O0O0o0o0oOo0o);
                    } else if (strTrim.length() != 0) {
                        map.put("postData", strTrim);
                    }
                } else {
                    if (ooo0oo0oo0oo0o0oo0.O0o0oOoOo0oOoO0o0O == null) {
                        throw new o0OoO0o0Oo0o0o0OoO(13, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                    }
                    oOo0Oo0oO0Oo0O0Oo0(ooo0oo0oo0oo0o0oo0, map2, this.oO0o0O0O0o0o0oOo0o, map);
                }
            } else if (oO0o0O0O0o0o0oOo0o.oOo0Oo0oO0Oo0O0Oo0(2, this.O0O0o0OoOo0oO0oO0o)) {
                map.put("content", o0o0oO0o0O0O0OoOo0(map2, 0, map2.limit()));
            }
        } finally {
            o0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O(null);
        }
    }

    public final void oOo0Oo0oO0Oo0O0Oo0(oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0, ByteBuffer byteBuffer, HashMap map, HashMap map2) throws Throwable {
        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo02 = ooo0oo0oo0oo0o0oo0;
        String str = ooo0oo0oo0oo0o0oo02.O0o0oOoOo0oOoO0o0O;
        try {
            int[] iArrO0o0o0oOoO0oOo0OoO = o0o0o0oOoO0oOo0OoO(byteBuffer, str.getBytes());
            int i = 2;
            try {
                if (iArrO0o0o0oOoO0oOo0OoO.length < 2) {
                    throw new o0OoO0o0Oo0o0o0OoO(13, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
                }
                int i2 = 1024;
                byte[] bArr = new byte[1024];
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                while (i4 < iArrO0o0o0oOoO0oOo0OoO.length - 1) {
                    byteBuffer.position(iArrO0o0o0oOoO0oOo0OoO[i4]);
                    int iRemaining = byteBuffer.remaining() < i2 ? byteBuffer.remaining() : 1024;
                    byteBuffer.get(bArr, i3, iRemaining);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i3, iRemaining), Charset.forName(ooo0oo0oo0oo0o0oo02.o0OoO0oO0oOoO0O0oO())), iRemaining);
                    String line = bufferedReader.readLine();
                    if (line == null || !line.contains(str)) {
                        throw new o0OoO0o0Oo0o0o0OoO(13, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
                    }
                    String line2 = bufferedReader.readLine();
                    String strGroup = null;
                    String str2 = null;
                    int i6 = i5;
                    int i7 = 2;
                    String strTrim = null;
                    while (line2 != null && line2.trim().length() > 0) {
                        Matcher matcher = o0O0oO0O0oO0O0o0Oo.O0oOoOoO0O0O0O0o0O.matcher(line2);
                        if (matcher.matches()) {
                            Matcher matcher2 = o0O0oO0O0oO0O0o0Oo.O0O0o0OoOo0oO0oO0o.matcher(matcher.group(i));
                            while (matcher2.find()) {
                                String strGroup2 = matcher2.group(1);
                                if ("name".equalsIgnoreCase(strGroup2)) {
                                    strGroup = matcher2.group(2);
                                } else if ("filename".equalsIgnoreCase(strGroup2)) {
                                    String strGroup3 = matcher2.group(2);
                                    if (!strGroup3.isEmpty()) {
                                        if (i6 > 0) {
                                            i6++;
                                            strGroup = strGroup + String.valueOf(i6);
                                        } else {
                                            i6++;
                                        }
                                    }
                                    str2 = strGroup3;
                                }
                            }
                        }
                        Matcher matcher3 = o0O0oO0O0oO0O0o0Oo.o0o0o0oOoO0oOo0OoO.matcher(line2);
                        if (matcher3.matches()) {
                            strTrim = matcher3.group(2).trim();
                        }
                        line2 = bufferedReader.readLine();
                        i7++;
                        i = 2;
                    }
                    int i8 = 0;
                    while (true) {
                        int i9 = i7 - 1;
                        if (i7 <= 0) {
                            break;
                        }
                        while (bArr[i8] != 10) {
                            i8++;
                        }
                        i8++;
                        i7 = i9;
                    }
                    if (i8 >= iRemaining - 4) {
                        throw new o0OoO0o0Oo0o0o0OoO(29, "Multipart header size exceeds MAX_HEADER_SIZE.");
                    }
                    int i10 = iArrO0o0o0oOoO0oOo0OoO[i4] + i8;
                    i4++;
                    int i11 = iArrO0o0o0oOoO0oOo0OoO[i4] - 4;
                    byteBuffer.position(i10);
                    List arrayList = (List) map.get(strGroup);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(strGroup, arrayList);
                    }
                    if (strTrim == null) {
                        byte[] bArr2 = new byte[i11 - i10];
                        byteBuffer.get(bArr2);
                        arrayList.add(new String(bArr2, ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO()));
                    } else {
                        String strO0o0oO0o0O0O0OoOo0 = o0o0oO0o0O0O0OoOo0(byteBuffer, i10, i11 - i10);
                        if (map2.containsKey(strGroup)) {
                            int i12 = 2;
                            while (true) {
                                if (!map2.containsKey(strGroup + i12)) {
                                    break;
                                } else {
                                    i12++;
                                }
                            }
                            map2.put(strGroup + i12, strO0o0oO0o0O0O0OoOo0);
                        } else {
                            map2.put(strGroup, strO0o0oO0o0O0O0OoOo0);
                        }
                        arrayList.add(str2);
                    }
                    ooo0oo0oo0oo0o0oo02 = ooo0oo0oo0oo0o0oo0;
                    i5 = i6;
                    i2 = 1024;
                    i = 2;
                    i3 = 0;
                }
            } catch (o0OoO0o0Oo0o0o0OoO e) {
                throw e;
            } catch (Exception e2) {
                e = e2;
                throw new o0OoO0o0Oo0o0o0OoO(29, e.toString());
            }
        } catch (o0OoO0o0Oo0o0o0OoO e3) {
            throw e3;
        } catch (Exception e4) {
            e = e4;
        }
    }
}
