package com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0o0oOoO0oOo0OoO extends WebViewClient {
    public final Object O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO = 1;
    public final O0O0o0OoOo0oO0oO0o oOo0Oo0oO0Oo0O0Oo0;

    public o0o0o0oOoO0oOo0OoO(O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o, o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        this.oOo0Oo0oO0Oo0O0Oo0 = o0O0o0OoOo0oO0oO0o;
        this.O0OoO0OoOoOo0oO0oO = o0ooo0oo0oooo0o0oo;
    }

    public void o0OoO0oO0oOoO0O0oO(WebView webView, boolean z) {
        o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) this.O0OoO0OoOoOo0oO0oO;
        if (z) {
            O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
            if (o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O(o0ooo0oo0oooo0o0oo, webView)) {
                o0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, new IOException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19922, new byte[]{-16, -126, -16, -80, -16, -73, -16, -101, -16, -80, -16, -95, -16, -11, -83, 39, -110, 51, -110, -1, 97, 24, -85, 79, -92, -60, -110, -61, -92, -37, -114, 56, -85, 41, 114, -1})));
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(final WebView webView, String str) {
        int i = 1;
        boolean zEquals = false;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
                o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) this.O0OoO0OoOoOo0oO0oO;
                if (o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O(o0ooo0oo0oooo0o0oo, webView) && o0ooo0oo0oooo0o0oo.oO0O0O0O0oOoO0O0Oo && !o0ooo0oo0oooo0o0oo.o0OoO0o0Oo0o0o0OoO) {
                    try {
                        zEquals = o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(str));
                    } catch (IllegalArgumentException unused) {
                    }
                    if (zEquals) {
                        o0ooo0oo0oooo0o0oo.o0OoO0o0Oo0o0o0OoO = true;
                        try {
                            webView.getSettings().setJavaScriptEnabled(true);
                            StringBuilder sb = new StringBuilder(127);
                            sb.append("挕捚捊捐捚捌捒捕捛挜挞捍捃捕捇捇损捂挏捤捺捧捥挄捖捐捕捏捏捇捊捄捤挴捤捫捫捴挡捶捺捷捶换捸捿捽挼捥捾捪捨挥捠捿捧捩挾捣捩换捵据捧挓挈捑挚挖挛挎挗挐挚挃挳挝挕挞挗挃挘捐挊挆挋挞指挀挊挓捈挅挏挀挗挰挹挱挪挜挴挾挷挰挺挣捸挾挥挧挷挿挄挛挃挅捲捬捭挸捭捼挻捨捨捪");
                            webView.evaluateJavascript(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4125, sb.toString()), new ValueCallback() { // from class: com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0.O0oOoOoO0O0O0O0o0O
                                @Override // android.webkit.ValueCallback
                                public final void onReceiveValue(Object obj) throws JSONException, IOException {
                                    boolean zEquals2;
                                    String str2 = (String) obj;
                                    o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo = this.o0OoO0oO0oOoO0O0oO;
                                    O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o2 = o0o0o0oooo0ooo0ooo.oOo0Oo0oO0Oo0O0Oo0;
                                    o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo2 = (o0OoO0oO0oOoO0O0oO) o0o0o0oooo0ooo0ooo.O0OoO0OoOoOo0oO0oO;
                                    if (o0O0o0OoOo0oO0oO0o2.O0oOoOoO0O0O0O0o0O(o0ooo0oo0oooo0o0oo2, webView)) {
                                        try {
                                            Object objNextValue = new JSONTokener(str2).nextValue();
                                            if (!(objNextValue instanceof String)) {
                                                throw new IOException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16693), new byte[]{-50, 125, -50, 79, -50, 72, -50, 100, -50, 79, -50, 94, -50, 10, -87, 0, 78, -41, 69, -47, -99, -4, 86, 95, 89, 72, -50, 10, -50, 110, -50, 101, -50, 103}));
                                            }
                                            JSONObject jSONObject = new JSONObject((String) objNextValue);
                                            try {
                                                zEquals2 = o0ooo0oo0oooo0o0oo2.o0OoO0oO0oOoO0O0oO.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(jSONObject.getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26395, new byte[]{82, 115, 82, 117, 82, 104}))));
                                            } catch (IllegalArgumentException unused2) {
                                                zEquals2 = false;
                                            }
                                            if (!zEquals2) {
                                                throw new IOException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18321), new byte[]{-102, -101, -102, -88, -102, -84, -102, -127, -102, -83, -102, -67, -102, -22, 17, 48, -55, 18, -102, -27, -102, -126, -102, -120, -102, -115, -102, -31, -1, 52, 2, -74, 13, -66, -51, -19, -51, -98, -55, 14, -17, -57, -55, 1, -55, -52}));
                                            }
                                            String string = jSONObject.getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15360), new byte[]{56, 51, 56, 46, 56, 52, 56, 52}));
                                            if (string.isEmpty()) {
                                                throw new IOException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1915), new byte[]{-29, -40, -15, -94, 120, -127, 60, 63, 30, 93, 15, 104, 7, -82, -101, -78, -106, -127, 108, 80, 103, 113, 0, 28, -128, 122, 64, 96, -96, 100, 80, 118, -88, 108, -44, 101, 106, 110, 53, 116, 26, -59, 13, 44, 6, -59, -125, 61, 65, -51, 32, -70, -112, 30}));
                                            }
                                            o0O0o0OoOo0oO0oO0o2.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo2, string, null);
                                        } catch (Exception e) {
                                            o0O0o0OoOo0oO0oO0o2.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo2, null, new IOException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17666, new byte[]{69, -90, 34, -99, 17, 30, -120, -16, -60, 58, -30, 91, 113, 55, -77, 112, 79, -109, -106, 87, 16, 115, -61, -88, -31, -116, -16, -74, -8, 60, 124, 116, 62, 60, 70, 63, -126, -94}), e));
                                        }
                                    }
                                }
                            });
                            break;
                        } catch (RuntimeException e) {
                            o0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, new IOException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3998), new byte[]{-56, 6, -56, 53, -56, 49, -56, 28, -56, 48, -56, 32, -56, 119, -83, -74, -92, -116, -86, 63, 64, 23, -56, 122, -56, 25, -56, 19, -56, 18, -56, 126, 67, -70, -101, -106}), e));
                            return;
                        }
                    }
                }
                break;
            default:
                if (this.oOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O == ((WebView) this.O0OoO0OoOoOo0oO0oO) && this.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o) {
                    if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4878, new byte[]{12, -102, 12, -104, 12, -106, 12, -115, 12, -117, 12, -60, 12, -97, 12, -112, 12, -110, 12, -100, 12, -102}).equals(str)) {
                        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o2 = this.oOo0Oo0oO0Oo0O0Oo0;
                        o0O0o0OoOo0oO0oO0o2.o0OoO0oO0oOoO0O0oO.removeCallbacks(o0O0o0OoOo0oO0oO0o2.oO0o0O0O0o0o0oOo0o);
                        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o3 = this.oOo0Oo0oO0Oo0O0Oo0;
                        o0O0o0OoOo0oO0oO0o3.oO0o0O0O0o0o0oOo0o = null;
                        o0O0o0OoOo0oO0oO0o3.O0O0o0OoOo0oO0oO0o = false;
                        webView.clearHistory();
                        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o4 = this.oOo0Oo0oO0Oo0O0Oo0;
                        o0O0o0OoOo0oO0oO0o4.o0OoO0oO0oOoO0O0oO.post(new O0OoO0OoOoOo0oO0oO(o0O0o0OoOo0oO0oO0o4, i));
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        boolean zEquals;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) this.O0OoO0OoOoOo0oO0oO;
                O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
                if (o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O(o0ooo0oo0oooo0o0oo, webView)) {
                    try {
                        zEquals = o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(str));
                    } catch (IllegalArgumentException unused) {
                        zEquals = false;
                    }
                    if (!zEquals) {
                        o0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, new IOException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27949), new byte[]{-46, 61, -46, 15, -46, 8, -46, 36, -46, 15, -46, 30, -46, 74, -100, 81, 74, 31, 69, 8, -123, 90, -123, 42, -127, -69, -89, 117, -127, -78, -127, 124})));
                        break;
                    } else {
                        o0ooo0oo0oooo0o0oo.oO0O0O0O0oOoO0O0Oo = true;
                        break;
                    }
                }
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) this.O0OoO0OoOoOo0oO0oO;
                O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
                if (o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O(o0ooo0oo0oooo0o0oo, webView) && webResourceRequest.isForMainFrame()) {
                    o0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, new IOException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11577), new byte[]{-96, -26, -96, -43, -96, -47, -96, -4, -96, -48, -96, -64, -96, -105, -33, -25, -34, 101, 53, -95, 43, 84, -96, -102}) + webResourceError.getErrorCode()));
                    break;
                }
                break;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) this.O0OoO0OoOoOo0oO0oO;
                O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
                if (o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O(o0ooo0oo0oooo0o0oo, webView) && webResourceRequest.isForMainFrame()) {
                    o0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, new IOException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23533, new byte[]{-104, -111, -104, -93, -104, -92, -104, -120, -104, -93, -104, -78, -104, -26, -104, -114, -104, -110, -104, -110, -104, -106, -104, -26}) + webResourceResponse.getStatusCode()));
                    break;
                }
                break;
            default:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                sslErrorHandler.cancel();
                o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) this.O0OoO0OoOoOo0oO0oO;
                O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
                if (o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O(o0ooo0oo0oooo0o0oo, webView)) {
                    o0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, new IOException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18044, new byte[]{58, 26, -99, 67, 78, -15, -89, 7, 83, -63, 41, -90, 20, -55, -118, 32, 69, 118, 34, -50, -111, 110, -61, 102, -22, 53, -70, 8, 115, -104, -83, -69, 119, 96})));
                    break;
                }
                break;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = 1;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                if (this.oOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O == webView) {
                    this.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO();
                    o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = this.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O;
                    o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo2 = (o0OoO0oO0oOoO0O0oO) this.O0OoO0OoOoOo0oO0oO;
                    if (o0ooo0oo0oooo0o0oo == o0ooo0oo0oooo0o0oo2) {
                        this.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo2, null, new IOException(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1477), new byte[]{92, -123, 46, 12, -105, 86, 75, -44, -91, -88, -46, -110, 105, 83, 90, -117, -3, -113, -62, -11, -36, -100, -61, 75, 120, 95})));
                        break;
                    }
                }
                break;
            default:
                if (this.oOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O == webView) {
                    this.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO();
                    O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
                    o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.post(new O0OoO0OoOoOo0oO0oO(o0O0o0OoOo0oO0oO0o, i));
                    break;
                }
                break;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        boolean zEquals;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) this.O0OoO0OoOoOo0oO0oO;
                if (this.oOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O(o0ooo0oo0oooo0o0oo, webView) && webResourceRequest.isForMainFrame()) {
                    if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1818), new byte[]{-56, -125, -56, -128, -56, -110}).equals(webResourceRequest.getMethod())) {
                        try {
                            zEquals = o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(webResourceRequest.getUrl().toString()));
                        } catch (IllegalArgumentException unused) {
                            zEquals = false;
                        }
                        if (zEquals && o0ooo0oo0oooo0o0oo.O0O0o0OoOo0oO0oO0o.compareAndSet(false, true)) {
                        }
                    }
                }
                break;
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO();
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                o0OoO0oO0oOoO0O0oO(webView, webResourceRequest.isForMainFrame());
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    public o0o0o0oOoO0oOo0OoO(O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o, WebView webView) {
        this.oOo0Oo0oO0Oo0O0Oo0 = o0O0o0OoOo0oO0oO0o;
        this.O0OoO0OoOoOo0oO0oO = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                o0OoO0oO0oOoO0O0oO(webView, true);
                break;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        boolean zEquals;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) this.O0OoO0OoOoOo0oO0oO;
                O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
                if (o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O(o0ooo0oo0oooo0o0oo, webView)) {
                    try {
                        zEquals = o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(str2));
                    } catch (IllegalArgumentException unused) {
                        zEquals = false;
                    }
                    if (zEquals) {
                        o0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(o0ooo0oo0oooo0o0oo, null, new IOException(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0Oo0o0O0o0o0o0O0o(new byte[]{-15, 16, -15, 34, -15, 37, -15, 9, -15, 34, -15, 51, -15, 103, -114, 22, -113, -101, 100, 94, 122, -88, -15, 103}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18007, new StringBuilder(), i)));
                        break;
                    }
                }
                break;
            default:
                super.onReceivedError(webView, i, str, str2);
                break;
        }
    }
}
