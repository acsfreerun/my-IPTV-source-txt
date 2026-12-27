package com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O;

import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.AppMq;
import com.github.catvod.spider.AppPtb;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class oO0oO0oOo0oO0oO0Oo implements Callable {
    public final /* synthetic */ Spider O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ String oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ oO0oO0oOo0oO0oO0Oo(Spider spider, String str, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.O0OoO0OoOoOo0oO0oO = spider;
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                AppMq appMq = (AppMq) this.O0OoO0OoOoOo0oO0oO;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4844, new byte[]{-55, 119}), o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 14384, new byte[]{91, -44, 91, -41, 91, -59}));
                jSONObject.put(o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-13404), new byte[]{-37, 92}), o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-5400), new byte[]{-58, -63, -58, -114, -58, -100, -58, -124, -58, -59, -58, -99, -58, -39, -58, -58, -58, -112, -58, -120, -58, -128, -58, -54, -58, -124, -58, -118, -58, -116, -58, -107, -58, -101, -58, -115, -58, -113}));
                jSONObject.put(o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-24297), new byte[]{-35, 110}), o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25494), new byte[]{-66, -24, 95, 55, 47, -41, -105, -74, -53, -74, -27, -99, 114, -98, 57, 64}) + this.oOo0Oo0oO0Oo0O0Oo0);
                JSONObject jSONObject2 = AppMq.o0OoO0oO0oOoO0O0oO(o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(appMq.O0OoO0OoOoOo0oO0oO, o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23290, new byte[]{-83, -77, -83, -4, -83, -18, -83, -10, -83, -73, -83, -17, -83, -85, -83, -76, -83, -18, -83, -20}), jSONObject)).getJSONObject(o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 26740, new byte[]{-103, 92, -103, 89, -103, 76, -103, 89}));
                ArrayList arrayList = new ArrayList();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int i = 0;
                        while (i < jSONArrayOptJSONArray.length()) {
                            String string = jSONArrayOptJSONArray.getString(i);
                            if (!TextUtils.isEmpty(string)) {
                                arrayList2.add(new O0OoO0OoOoOo0oO0oO(string));
                            } else if ((((AppMq.O0oOoOoO0O0O0O0o0O + 1) % 2) ^ o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) == 0) {
                                int iOo0Oo0o0O0Oo0O0O0o = o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-197928765);
                                AppMq.O0oOoOoO0O0O0O0o0O = (iOo0Oo0o0O0Oo0O0O0o != -197928765 ? iOo0Oo0o0O0Oo0O0O0o != 429249578 ? AppMq.O0oOoOoO0O0O0O0o0O + 104 : ((AppMq.O0oOoOoO0O0O0O0o0O + 228) & (-2)) + 62 : AppMq.O0oOoOoO0O0O0O0o0O + 110) & (-2);
                            }
                            i++;
                            int i2 = AppMq.O0oOoOoO0O0O0O0o0O;
                            if ((com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i2, 104, 7, 1, i2) ^ o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                                int iO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-2113866073);
                                AppMq.O0oOoOoO0O0O0O0o0O = (iO0O0o0OoOo0oO0oO0o != -2113866073 ? iO0O0o0OoOo0oO0oO0o != 1697742813 ? iO0O0o0OoOo0oO0oO0o != 1954794210 ? AppMq.O0oOoOoO0O0O0O0o0O + 108 : AppMq.O0oOoOoO0O0O0O0o0O + 238 : AppMq.O0oOoOoO0O0O0O0o0O + 98 : AppMq.O0oOoOoO0O0O0O0o0O + 208) & (-2);
                            }
                        }
                        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(next, next, arrayList2, arrayList);
                    }
                }
                return arrayList;
            default:
                AppPtb appPtb = (AppPtb) this.O0OoO0OoOoOo0oO0oO;
                String str = this.oOo0Oo0oO0Oo0O0Oo0;
                ArrayList arrayList3 = new ArrayList();
                try {
                    JSONObject jSONObject3 = new JSONObject(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(appPtb.O0OoO0OoOoOo0oO0oO + o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11809, new byte[]{117, -50, 117, -128, 117, -111, 117, -120, 117, -50, 117, -124, 117, -103, 117, -50, 117, -105, 117, -46, 117, -50, 117, -123, 117, -109, 117, -128, 117, -116, 117, -128, 117, -50, 117, -107, 117, -104, 117, -111, 117, -124, 117, -92, 117, -103, 117, -107, 117, -124, 117, -113, 117, -123, 117, -34, 117, -126, 117, -128, 117, -107, 117, -124, 117, -36}) + str, appPtb.O0OoO0OoOoOo0oO0oO())).getJSONObject(o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 21207, new byte[]{-1, -59, -1, -63, -1, -41, -1, -61}));
                    jSONObject3.put(o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11906, new byte[]{112, 41, -72, 66, 92, 100, -82, 127}), o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-10449), new byte[]{8, 29, 10, -83, 111, 49, 8, 29, 31, -16, 111, 49, 54, 96, -28, -39}));
                    for (String str2 : Arrays.asList(o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-1640), new byte[]{47, -102, 47, -104, 47, -127, 47, -98, 47, -110, 47, -76, 47, -101, 47, -106, 47, -124, 47, -124}), o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31645, new byte[]{88, -102, 88, -105, 88, -104, 88, -111}), o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11500), new byte[]{29, 79, 29, 92, 29, 75, 29, 79}), o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15966), new byte[]{121, -117, 121, -106, 121, -111, 121, -125}), o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 26038, new byte[]{16, -110, 16, -114, 16, -109, 16, -107}))) {
                        if (jSONObject3.has(str2)) {
                            String strOptString = jSONObject3.optString(str2);
                            if (!strOptString.isEmpty()) {
                                String[] strArrSplit = strOptString.split(o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 418, new byte[]{70, 94}));
                                ArrayList arrayList4 = new ArrayList();
                                for (String str3 : strArrSplit) {
                                    arrayList4.add(new O0OoO0OoOoOo0oO0oO(str3, str3));
                                }
                                if (!arrayList4.isEmpty()) {
                                    arrayList3.add(new O0o0oOoOo0oOoO0o0O(str2, str2, arrayList4));
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
                return arrayList3;
        }
    }
}
