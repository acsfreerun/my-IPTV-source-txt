package com.github.catvod.spider.merge.l1lIl1l1IlIlIl1l1I;

import com.github.catvod.spider.Init;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* compiled from: r8-map-id-2c328b4fba8f84a8f79c028d0fea75ad8042b0102ca9f007d9f36dec6ef88669 */
/* loaded from: classes.dex */
public abstract class l1l1I1l1l1l1Il1Il1 {
    public static File l1IlIlIlIl1l1l1I1I;
    public static volatile boolean l1l1I1l1l1l1Il1Il1;
    public static final ExecutorService l1lIl1l1IlIlIl1l1I = Executors.newSingleThreadExecutor();

    public static JSONObject IlI1lIl1I1Il1l1I1l() {
        try {
            return new JSONObject(Il1I1Il1lIlIlIlIl1.l1l1I1l1l1l1Il1Il1("https://9763.kstore.vip/" + "woshinidie.jar".replace(".jar", ""), Collections.singletonMap("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/148.0.0.0 Safari/537.36 Edg/148.0.0.0")));
        } catch (Throwable unused) {
            return new JSONObject(Il1I1Il1lIlIlIlIl1.l1l1I1l1l1l1Il1Il1("http://xn--nsr30b.cc/files/" + "woshinidie.jar".replace(".jar", ""), Collections.singletonMap("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/148.0.0.0 Safari/537.36 Edg/148.0.0.0")));
        }
    }

    public static InputStream l1IlIlIlIl1l1l1I1I(final String str) {
        try {
            return (InputStream) l1lIl1l1IlIlIl1l1I.submit(new Callable() { // from class: com.github.catvod.spider.merge.l1lIl1l1IlIlIl1l1I.l1lIl1l1IlIlIl1l1I
                @Override // java.util.concurrent.Callable
                public final Object call() throws IOException {
                    String strSubstring = str;
                    if (!l1l1I1l1l1l1Il1Il1.l1l1I1l1l1l1Il1Il1) {
                        synchronized (l1l1I1l1l1l1Il1Il1.class) {
                            try {
                                if (!l1l1I1l1l1l1Il1Il1.l1l1I1l1l1l1Il1Il1) {
                                    File file = new File(Init.context().getFilesDir(), "aowu");
                                    if (!file.exists() && !file.mkdirs()) {
                                        throw new IOException("mkdir failed: " + file.getAbsolutePath());
                                    }
                                    l1l1I1l1l1l1Il1Il1.l1IlIlIlIl1l1l1I1I = new File(file, "woshinidie.jar");
                                    JSONObject jSONObjectIlI1lIl1I1Il1l1I1l = l1l1I1l1l1l1Il1Il1.IlI1lIl1I1Il1l1I1l();
                                    String lowerCase = jSONObjectIlI1lIl1I1Il1l1I1l.optString("md5").trim().toLowerCase(Locale.ROOT);
                                    String strTrim = jSONObjectIlI1lIl1I1Il1l1I1l.optString("url").trim();
                                    if (lowerCase.isEmpty()) {
                                        throw new IOException("md5 is empty");
                                    }
                                    if (strTrim.isEmpty()) {
                                        throw new IOException("url is empty");
                                    }
                                    if (!l1l1I1l1l1l1Il1Il1.l1IlIlIlIl1l1l1I1I.isFile() || !lowerCase.equals(l1l1I1l1l1l1Il1Il1.l1l1I1l1l1l1Il1Il1(l1l1I1l1l1l1Il1Il1.l1IlIlIlIl1l1l1I1I))) {
                                        l1l1I1l1l1l1Il1Il1.l1lIl1l1IlIlIl1l1I(strTrim, l1l1I1l1l1l1Il1Il1.l1IlIlIlIl1l1l1I1I, lowerCase);
                                    }
                                    l1l1I1l1l1l1Il1Il1.l1l1I1l1l1l1Il1Il1 = true;
                                }
                            } finally {
                            }
                        }
                    }
                    File file2 = l1l1I1l1l1l1Il1Il1.l1IlIlIlIl1l1l1I1I;
                    if (file2 == null || !file2.isFile()) {
                        com.github.catvod.spider.merge.I1Il1lIlIlIl1Il1l1.l1lIl1l1IlIlIl1l1I.I1IlI1I1lIl1l1Il1I("jar not initialized");
                        return null;
                    }
                    File file3 = l1l1I1l1l1l1Il1Il1.l1IlIlIlIl1l1l1I1I;
                    if (strSubstring.startsWith("/")) {
                        strSubstring = strSubstring.substring(1);
                    }
                    ZipFile zipFile = new ZipFile(file3);
                    try {
                        ZipEntry entry = zipFile.getEntry(strSubstring);
                        if (entry == null || entry.isDirectory()) {
                            throw new IOException("entry not found: ".concat(strSubstring));
                        }
                        InputStream inputStream = zipFile.getInputStream(entry);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int i = inputStream.read(bArr);
                                    if (i == -1) {
                                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                        byteArrayOutputStream.close();
                                        inputStream.close();
                                        zipFile.close();
                                        return byteArrayInputStream;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i);
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            zipFile.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            }).get(30L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static String l1l1I1l1l1l1Il1Il1(File file) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b & 255)));
            }
            return sb.toString();
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void l1lIl1l1IlIlIl1l1I(String str, File file, String str2) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            com.github.catvod.spider.merge.I1Il1lIlIlIl1Il1l1.l1lIl1l1IlIlIl1l1I.lI1lI1l1IlIlI1IlIl("mkdir failed: ", parentFile.getAbsolutePath());
            return;
        }
        File file2 = new File(parentFile, file.getName() + ".tmp");
        if (file2.exists() && !file2.delete()) {
            com.github.catvod.spider.merge.I1Il1lIlIlIl1Il1l1.l1lIl1l1IlIlIl1l1I.lI1lI1l1IlIlI1IlIl("delete temp failed: ", file2.getAbsolutePath());
            return;
        }
        Response responseL1lIl1l1IlIlIl1l1I = Il1I1Il1lIlIlIlIl1.l1lIl1l1IlIlIl1l1I(str, Collections.singletonMap("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/148.0.0.0 Safari/537.36 Edg/148.0.0.0"));
        try {
            if (!responseL1lIl1l1IlIlIl1l1I.isSuccessful()) {
                throw new IOException("download failed: " + responseL1lIl1l1IlIlIl1l1I.code());
            }
            ResponseBody responseBodyBody = responseL1lIl1l1IlIlIl1l1I.body();
            if (responseBodyBody == null) {
                throw new IOException("download body is empty");
            }
            InputStream inputStreamByteStream = responseBodyBody.byteStream();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = inputStreamByteStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                    fileOutputStream.close();
                    inputStreamByteStream.close();
                    responseL1lIl1l1IlIlIl1l1I.close();
                    if (!str2.equals(l1l1I1l1l1l1Il1Il1(file2))) {
                        if (!file2.delete()) {
                            file2.deleteOnExit();
                        }
                        com.github.catvod.spider.merge.I1Il1lIlIlIl1Il1l1.l1lIl1l1IlIlIl1l1I.I1IlI1I1lIl1l1Il1I("md5 mismatch");
                    } else if (file.exists() && !file.delete()) {
                        com.github.catvod.spider.merge.I1Il1lIlIlIl1Il1l1.l1lIl1l1IlIlIl1l1I.lI1lI1l1IlIlI1IlIl("delete old jar failed: ", file.getAbsolutePath());
                    } else {
                        if (file2.renameTo(file)) {
                            return;
                        }
                        com.github.catvod.spider.merge.I1Il1lIlIlIl1Il1l1.l1lIl1l1IlIlIl1l1I.lI1lI1l1IlIlI1IlIl("replace jar failed: ", file.getAbsolutePath());
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            if (responseL1lIl1l1IlIlIl1l1I != null) {
                try {
                    responseL1lIl1l1IlIlIl1l1I.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
