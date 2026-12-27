package com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O;

import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.Bddj;
import com.github.catvod.spider.TSaowu;
import com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0OoO0o0o0oOo0oO0O implements Callable {
    public final /* synthetic */ Spider O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ Object O0o0oOoOo0oOoO0o0O;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ int oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0OoO0o0o0oOo0oO0O(Spider spider, Object obj, int i, int i2) {
        this.o0OoO0oO0oOoO0O0oO = i2;
        this.O0OoO0OoOoOo0oO0oO = spider;
        this.O0o0oOoOo0oOoO0o0O = obj;
        this.oOo0Oo0oO0Oo0O0Oo0 = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        int i2 = this.oOo0Oo0oO0Oo0O0Oo0;
        Object obj = this.O0o0oOoOo0oOoO0o0O;
        Spider spider = this.O0OoO0OoOoOo0oO0oO;
        switch (i) {
            case 0:
                return Bddj.oOo0Oo0oO0Oo0O0Oo0(((JsonElement) ((Map.Entry) O0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0(((Bddj) spider).o0OoO0oO0oOoO0O0oO(i2 * 10, (String) obj)).getAsJsonObject(o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26568, new byte[]{-18, -1, -18, -6, -18, -17, -18, -6})).entrySet().iterator().next()).getValue()).getAsJsonObject());
            default:
                TSaowu tSaowu = (TSaowu) spider;
                String str = (String) ((List) obj).get(0);
                try {
                    return TSaowu.O0OoO0OoOoOo0oO0oO(tSaowu.oOo0Oo0oO0Oo0O0Oo0(i2, str).optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13934), new byte[]{108, 65, -74, 104, -37, 108, -19, -27, -10, -88, -5, 18})), str);
                } catch (Exception unused) {
                    return new ArrayList();
                }
        }
    }
}
