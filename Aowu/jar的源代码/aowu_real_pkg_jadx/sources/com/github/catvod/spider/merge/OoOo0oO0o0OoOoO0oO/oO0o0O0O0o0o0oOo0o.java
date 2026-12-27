package com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO;

import android.app.AlertDialog;
import android.text.TextUtils;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class oO0o0O0O0o0o0oOo0o implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ o0o0o0OoOo0o0oO0oO oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ oO0o0O0O0o0o0oOo0o(o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0o0o0oooo0o0oo0oo;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        Response responseExecute;
        int i;
        int i2;
        int i3 = 1;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                this.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO.setIndeterminate(true);
                return;
            case 1:
                this.oOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O();
                return;
            case 2:
                o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo = this.oOo0Oo0oO0Oo0O0Oo0;
                AlertDialog alertDialog = o0o0o0oooo0o0oo0oo.O0O0o0OoOo0oO0oO0o;
                if (alertDialog != null && alertDialog.isShowing()) {
                    o0o0o0oooo0o0oo0oo.O0O0o0OoOo0oO0oO0o.dismiss();
                }
                o0o0o0oooo0o0oo0oo.O0O0o0OoOo0oO0oO0o = null;
                return;
            case 3:
                this.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
                return;
            case 4:
                o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo2 = this.oOo0Oo0oO0Oo0O0Oo0;
                AwInit.run(new oO0o0O0O0o0o0oOo0o(o0o0o0oooo0o0oo0oo2, 2));
                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.OoO0oO0O0oO0O0oO0o(o0o0o0oooo0o0oo0oo2.O0oOoOoO0O0O0O0o0O);
                return;
            default:
                o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo3 = this.oOo0Oo0oO0Oo0O0Oo0;
                try {
                } catch (Throwable th) {
                    th = th;
                    responseExecute = null;
                }
                if (TextUtils.isEmpty(o0o0o0oooo0o0oo0oo3.O0OoO0OoOoOo0oO0oO)) {
                    throw new IllegalStateException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9294, new byte[]{-17, -111, 46, -25, 53, 100, -62, 63, 52, -125, 42, 117}));
                }
                HashMap map = new HashMap(o0o0o0oooo0o0oo0oo3.O0o0oOoOo0oOoO0o0O);
                map.remove(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3851, new byte[]{-23, -4, 116, -80, -70, 1, 93, 67, -82, -2, 87, 35, -85, -46, 85, -2, -86, -67, -43, 13, 106, -54, 53, 56}));
                map.remove(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16222), new byte[]{98, -2, 98, -36, 98, -36, 98, -38, 98, -49, 98, -53}));
                if (!map.containsKey(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3096, new byte[]{37, -55, 37, -17, 37, -7, 37, -18, 37, -79, 37, -35, 37, -5, 37, -7, 37, -14, 37, -24}))) {
                    String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24449, new byte[]{68, -9, 68, -47, 68, -57, 68, -48, 68, -113, 68, -29, 68, -59, 68, -57, 68, -52, 68, -42});
                    int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
                    StringBuilder sb = new StringBuilder(125);
                    sb.append("\uf79a箄붏\ude93漑㟒鮾췀曂덕\ud98d泾㙇᭠跲䚣ꌂ凜⢮ᐟ訖䕕⋙酦좒摡눆夤겱홥歵뗸\udaa6\ued52皆뭢嶌꺮흝\ueb81\uf5f3鬒紷㻋鼭쿂\ue7b2玼릐\udc98渶㝗鯫췠\ue6d2\uf340禎볲幝꼁ힻ毥떭媻ⴭ雱쬒斃㋷ᤇ賜옱\ue348熶뢌尀깑흲毣㗯髃䴲⛐ጮু蒺䈎ꄚ킫\ue879\uf41e稽봹庪꽲垏⯠ᗈધԛ˛ĿÝ>\u0004耠䀹ꀲ倬⠲鐶䨠╅ዤधҏ艡䄜€遤정\ue43c爹㤪鲲");
                    map.put(strOO0o0o0O0O0oOoOo0o, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(iOOoO0O0O0o0oOoOoO0 ^ 29075, sb.toString()));
                }
                o0o0o0oooo0o0oo0oo3.o0o0o0OoOo0o0oO0oO = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0o0o0O0O0OoO0oOo0().newCall(new Request.Builder().url(o0o0o0oooo0o0oo0oo3.O0OoO0OoOoOo0oO0oO).headers(Headers.of(map)).build());
                responseExecute = o0o0o0oooo0o0oo0oo3.o0o0o0OoOo0o0oO0oO.execute();
                try {
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (!o0o0o0oooo0o0oo0oo3.o0O0oO0O0oO0O0o0Oo) {
                            SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4718, new byte[]{-120, -17, -83, 65, -103, -35, 88, -85, -122, 44, 66, -49, -41, -20}) + th.getMessage());
                            o0o0o0oooo0o0oo0oo3.O0OoO0OoOoOo0oO0oO();
                            AwInit.run(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(o0o0o0oooo0o0oo0oo3, th, 10));
                        } else if (responseExecute != null) {
                        }
                        return;
                    } finally {
                        if (responseExecute != null) {
                            try {
                                responseExecute.close();
                            } catch (Exception unused) {
                            }
                        }
                        o0o0o0oooo0o0oo0oo3.o0o0o0OoOo0o0oO0oO = null;
                    }
                }
                if (!responseExecute.isSuccessful() || responseExecute.body() == null) {
                    throw new IllegalStateException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24732, new byte[]{-62, -20, 72, -49, -53, 119, 68, 6, 100, -85}) + responseExecute.code());
                }
                long jContentLength = responseExecute.body().contentLength();
                int i4 = 0;
                if (jContentLength <= 0) {
                    AwInit.run(new oO0o0O0O0o0o0oOo0o(o0o0o0oooo0o0oo0oo3, i4));
                }
                InputStream inputStreamByteStream = responseExecute.body().byteStream();
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0O0o0o0oOo0o(o0o0o0oooo0o0oo0oo3.o0o0o0oOoO0oOo0OoO)));
                    try {
                        byte[] bArr = new byte[8192];
                        long j = 0;
                        int i5 = -1;
                        while (!o0o0o0oooo0o0oo0oo3.o0O0oO0O0oO0O0o0Oo && (i = inputStreamByteStream.read(bArr)) != -1) {
                            bufferedOutputStream.write(bArr, 0, i);
                            long j2 = jContentLength;
                            j += i;
                            if (jContentLength > 0 && (i2 = (int) ((100 * j) / j2)) != i5) {
                                AwInit.run(new o0o0oO0o0O0O0OoOo0(o0o0o0oooo0o0oo0oo3, i2, i4));
                                i5 = i2;
                            }
                            jContentLength = j2;
                        }
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        if (inputStreamByteStream != null) {
                            inputStreamByteStream.close();
                        }
                        if (!o0o0o0oooo0o0oo0oo3.o0O0oO0O0oO0O0o0Oo) {
                            if (o0o0o0oooo0o0oo0oo3.O0oOoOoO0O0O0O0o0O.exists()) {
                                o0o0o0oooo0o0oo0oo3.O0oOoOoO0O0O0O0o0O.delete();
                            }
                            if (!o0o0o0oooo0o0oo0oo3.o0o0o0oOoO0oOo0OoO.renameTo(o0o0o0oooo0o0oo0oo3.O0oOoOoO0O0O0O0o0O)) {
                                File file = o0o0o0oooo0o0oo0oo3.o0o0o0oOoO0oOo0OoO;
                                try {
                                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(new FileInputStream(file), o0o0o0oooo0o0oo0oo3.O0oOoOoO0O0O0O0o0O);
                                } catch (Exception unused2) {
                                }
                                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(file);
                            }
                            File file2 = o0o0o0oooo0o0oo0oo3.O0oOoOoO0O0O0O0o0O;
                            if (file2.exists() && file2.length() > 0) {
                                i4 = 1;
                            }
                            if (i4 == 0) {
                                throw new IllegalStateException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21847), new byte[]{123, -25, 80, -106, 81, -67, 69, 56, 71, 81, -109, 69}));
                            }
                            AwInit.run(new oO0o0O0O0o0o0oOo0o(o0o0o0oooo0o0oo0oo3, i3));
                        }
                        return;
                    } catch (Throwable th3) {
                        try {
                            bufferedOutputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } finally {
                }
        }
    }
}
