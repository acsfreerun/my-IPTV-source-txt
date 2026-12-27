package com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.github.catvod.spider.AwInit;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0O0o0OoOo0oO0oO0o {
    public boolean O0O0o0OoOo0oO0oO0o;
    public volatile Context O0OoO0OoOoOo0oO0oO;
    public volatile o0OoO0oO0oOoO0O0oO O0o0oOoOo0oOoO0o0O;
    public volatile WebView O0oOoOoO0O0O0O0o0O;
    public String o0o0o0oOoO0oOo0OoO;
    public com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0 oO0o0O0O0o0o0oOo0o;
    public final Handler o0OoO0oO0oOoO0O0oO = new Handler(Looper.getMainLooper());
    public final ArrayDeque oOo0Oo0oO0Oo0O0Oo0 = new ArrayDeque();

    public final void O0OoO0OoOoOo0oO0oO(o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo, String str, IOException iOException) {
        o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO(str, iOException);
        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = o0ooo0oo0oooo0o0oo.o0o0o0OoOo0o0oO0oO;
        if (ooo0oo0oo0oo0o0oo0 != null) {
            this.o0OoO0oO0oOoO0O0oO.removeCallbacks(ooo0oo0oo0oo0o0oo0);
        }
        if (this.O0o0oOoOo0oOoO0o0O != o0ooo0oo0oooo0o0oo) {
            this.oOo0Oo0oO0Oo0O0Oo0.remove(o0ooo0oo0oooo0o0oo);
            return;
        }
        this.O0o0oOoOo0oOoO0o0O = null;
        int i = 1;
        if (this.O0oOoOoO0O0O0O0o0O == null) {
            this.o0OoO0oO0oOoO0O0oO.post(new O0OoO0OoOoOo0oO0oO(this, i));
            return;
        }
        this.O0O0o0OoOo0oO0oO0o = true;
        WebView webView = this.O0oOoOoO0O0O0O0o0O;
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo02 = new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(this, webView, 16);
        this.oO0o0O0O0o0o0oOo0o = ooo0oo0oo0oo0o0oo02;
        this.o0OoO0oO0oOoO0O0oO.postDelayed(ooo0oo0oo0oo0o0oo02, 2000L);
        try {
            this.O0oOoOoO0O0O0O0o0O.stopLoading();
            this.O0oOoOoO0O0O0O0o0O.getSettings().setJavaScriptEnabled(false);
            this.O0oOoOoO0O0O0O0o0O.setWebViewClient(new o0o0o0oOoO0oOo0OoO(this, webView));
            this.O0oOoOoO0O0O0O0o0O.loadUrl(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2490, new byte[]{100, 84, 100, 87, 100, 90, 100, 64, 100, 65, 100, 15, 100, 87, 100, 89, 100, 84, 100, 91, 100, 94}));
        } catch (LinkageError | RuntimeException unused) {
            o0OoO0oO0oOoO0O0oO();
            this.o0OoO0oO0oOoO0O0oO.post(new O0OoO0OoOoOo0oO0oO(this, i));
        }
    }

    public final void O0o0oOoOo0oOoO0o0O() {
        o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo;
        if (this.O0o0oOoOo0oOoO0o0O != null || this.O0O0o0OoOo0oO0oO0o) {
            return;
        }
        do {
            o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) this.oOo0Oo0oO0Oo0O0Oo0.pollFirst();
            if (o0ooo0oo0oooo0o0oo == null) {
                return;
            }
            if (!o0ooo0oo0oooo0o0oo.oO0o0O0O0o0o0oOo0o && o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0() == 0) {
                o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO(null, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo());
            }
        } while (o0ooo0oo0oooo0o0oo.oO0o0O0O0o0o0oOo0o);
        this.O0o0oOoOo0oOoO0o0O = o0ooo0oo0oooo0o0oo;
        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new oOo0Oo0oO0Oo0O0Oo0(this, o0ooo0oo0oooo0o0oo, 2);
        o0ooo0oo0oooo0o0oo.o0o0o0OoOo0o0oO0oO = ooo0oo0oo0oo0o0oo0;
        this.o0OoO0oO0oOoO0O0oO.postDelayed(ooo0oo0oo0oo0o0oo0, o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0());
        try {
            oOo0Oo0oO0Oo0O0Oo0();
            this.O0oOoOoO0O0O0O0o0O.setWebViewClient(new o0o0o0oOoO0oOo0OoO(this, o0ooo0oo0oooo0o0oo));
            this.O0oOoOoO0O0O0O0o0O.getSettings().setJavaScriptEnabled(false);
            WebSettings settings = this.O0oOoOoO0O0O0O0o0O.getSettings();
            String str = o0ooo0oo0oooo0o0oo.O0OoO0OoOoOo0oO0oO;
            if (str == null) {
                str = this.o0o0o0oOoO0oOo0OoO;
            }
            settings.setUserAgentString(str);
            if (!o0ooo0oo0oooo0o0oo.oO0o0O0O0o0o0oOo0o && o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0() != 0) {
                this.O0oOoOoO0O0O0O0o0O.loadUrl(o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO, o0ooo0oo0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0);
                return;
            }
            O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo());
        } catch (IOException e) {
            e = e;
            o0OoO0oO0oOoO0O0oO();
            O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, new IOException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6382), new byte[]{-5, 12, 125, -56, 62, -76, -97, 37, -49, -48, -25, -82, -13, -51, 28, 22, 80, 46, -52, 102, 17, -60, -59, -119, -127, 111, 102, -102, -12, -45, 122, 46, -67, 89, -34, -4, 111, 25, -73, -50, -37, -74, -19, -98}), e));
        } catch (LinkageError e2) {
            e = e2;
            o0OoO0oO0oOoO0O0oO();
            O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, new IOException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6382), new byte[]{-5, 12, 125, -56, 62, -76, -97, 37, -49, -48, -25, -82, -13, -51, 28, 22, 80, 46, -52, 102, 17, -60, -59, -119, -127, 111, 102, -102, -12, -45, 122, 46, -67, 89, -34, -4, 111, 25, -73, -50, -37, -74, -19, -98}), e));
        } catch (RuntimeException e3) {
            e = e3;
            o0OoO0oO0oOoO0O0oO();
            O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, new IOException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6382), new byte[]{-5, 12, 125, -56, 62, -76, -97, 37, -49, -48, -25, -82, -13, -51, 28, 22, 80, 46, -52, 102, 17, -60, -59, -119, -127, 111, 102, -102, -12, -45, 122, 46, -67, 89, -34, -4, 111, 25, -73, -50, -37, -74, -19, -98}), e));
        }
    }

    public final boolean O0oOoOoO0O0O0O0o0O(o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo, WebView webView) {
        return this.O0o0oOoOo0oOoO0o0O == o0ooo0oo0oooo0o0oo && this.O0oOoOoO0O0O0O0o0O == webView && !o0ooo0oo0oooo0o0oo.oO0o0O0O0o0o0oOo0o;
    }

    public final void o0OoO0oO0oOoO0O0oO() {
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = this.oO0o0O0O0o0o0oOo0o;
        if (ooo0oo0oo0oo0o0oo0 != null) {
            this.o0OoO0oO0oOoO0O0oO.removeCallbacks(ooo0oo0oo0oo0o0oo0);
        }
        this.oO0o0O0O0o0o0oOo0o = null;
        this.O0O0o0OoOo0oO0oO0o = false;
        WebView webView = this.O0oOoOoO0O0O0O0o0O;
        this.O0oOoOoO0O0O0O0o0O = null;
        if (webView != null) {
            try {
                webView.stopLoading();
                webView.destroy();
            } catch (RuntimeException unused) {
            }
        }
    }

    public final void oOo0Oo0oO0Oo0O0Oo0() throws IOException {
        if (this.O0oOoOoO0O0O0O0o0O != null) {
            return;
        }
        Context context = this.O0OoO0OoOoOo0oO0oO;
        if (context == null) {
            context = AwInit.context();
        }
        if (context == null) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19133), new byte[]{94, 66, -124, -3, -121, -88, -116, 126, -122, -93, -43, -107, -43, -12, -43, -62, -43, -4, -43, -37, -43, -36, -43, -63, -43, -107, -73, -93, 89, -74, -96, -99, -43, -107, -43, -30, -43, -48, -43, -41, -43, -5, -43, -48, -43, -63, -43, -101, -43, -36, -43, -37, -43, -36, -43, -63, -43, -99, -43, -42, -43, -38, -43, -37, -43, -63, -43, -48, -43, -51, -43, -63, -43, -100}));
            return;
        }
        this.O0oOoOoO0O0O0O0o0O = new WebView(context.getApplicationContext());
        WebSettings settings = this.O0oOoOoO0O0O0O0o0O.getSettings();
        this.o0o0o0oOoO0oOo0OoO = settings.getUserAgentString();
        settings.setJavaScriptEnabled(false);
        settings.setDomStorageEnabled(false);
        settings.setBlockNetworkImage(true);
        settings.setLoadsImagesAutomatically(false);
        settings.setCacheMode(2);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMixedContentMode(1);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(true);
    }
}
