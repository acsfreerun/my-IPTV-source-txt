package com.github.catvod.spider.merge.o0oO0oO0O0oO0O0O0o;

import com.github.catvod.crawler.SpiderDebug;
import java.util.Collections;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class o0OoO0oO0oOoO0O0oO implements Runnable {
    public final /* synthetic */ String O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ oOo0Oo0oO0Oo0O0Oo0 oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ o0OoO0oO0oOoO0O0oO(oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0, String str, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = ooo0oo0oo0oo0o0oo0;
        this.O0OoO0OoOoOo0oO0oO = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        String str = this.O0OoO0OoOoOo0oO0oO;
        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                try {
                    ooo0oo0oo0oo0o0oo0.o0Oo0oO0o0oO0OoO0o();
                    ooo0oo0oo0oo0o0oo0.OoOo0Oo0Oo0o0o0Oo0();
                    ooo0oo0oo0oo0o0oo0.Oo0Oo0o0O0Oo0O0O0o();
                    break;
                } catch (Exception e) {
                    StringBuilder sb = new StringBuilder();
                    com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{56, -90, 16, 127, 49, -117, 56, 3}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8522), sb, str);
                    sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-32730), new byte[]{100, -5, -88, 112, 64, 26, 105, -57, -67, -44, 48, -54, 48, -45}));
                    sb.append(e.getMessage());
                    SpiderDebug.log(sb.toString());
                }
            default:
                try {
                    ooo0oo0oo0oo0o0oo0.o0oO0oO0O0oO0O0O0o(Collections.singletonList(str));
                    break;
                } catch (Exception e2) {
                    SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17366, new byte[]{-102, -4, -78, 37, -109, -47, -102, 89, -77, -124, -121, -30, -66, -92, 122, -31, 99, -26, -73, -45, -119, 15, -94, 127, -75, -65, 97, -86, -20, -74, -20, -83}) + e2.getMessage());
                    return;
                }
        }
    }
}
