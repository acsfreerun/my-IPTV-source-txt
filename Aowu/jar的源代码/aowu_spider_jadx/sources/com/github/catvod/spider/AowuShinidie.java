package com.github.catvod.spider;

import android.content.Context;
import com.github.catvod.crawler.Spider;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2c328b4fba8f84a8f79c028d0fea75ad8042b0102ca9f007d9f36dec6ef88669 */
/* loaded from: classes.dex */
public class AowuShinidie extends Spider {
    public final Spider l1lIl1l1IlIlIl1l1I = Init.getSpider(getClass().getName());

    public String action(String str) {
        return this.l1lIl1l1IlIlIl1l1I.action(str);
    }

    public String categoryContent(String str, String str2, boolean z, HashMap map) {
        return this.l1lIl1l1IlIlIl1l1I.categoryContent(str, str2, z, map);
    }

    public void destroy() {
        this.l1lIl1l1IlIlIl1l1I.destroy();
    }

    public String detailContent(List list) {
        return this.l1lIl1l1IlIlIl1l1I.detailContent(list);
    }

    public String homeContent(boolean z) {
        return this.l1lIl1l1IlIlIl1l1I.homeContent(z);
    }

    public String homeVideoContent() {
        return this.l1lIl1l1IlIlIl1l1I.homeVideoContent();
    }

    public void init(Context context, String str) {
        this.l1lIl1l1IlIlIl1l1I.init(context, str);
    }

    public boolean isVideoFormat(String str) {
        return this.l1lIl1l1IlIlIl1l1I.isVideoFormat(str);
    }

    public String liveContent(String str) {
        return this.l1lIl1l1IlIlIl1l1I.liveContent(str);
    }

    public boolean manualVideoCheck() {
        return this.l1lIl1l1IlIlIl1l1I.manualVideoCheck();
    }

    public String playerContent(String str, String str2, List list) {
        return this.l1lIl1l1IlIlIl1l1I.playerContent(str, str2, list);
    }

    public Object[] proxyLocal(Map map) {
        return this.l1lIl1l1IlIlIl1l1I.proxyLocal(map);
    }

    public String searchContent(String str, boolean z) {
        return this.l1lIl1l1IlIlIl1l1I.searchContent(str, z);
    }

    public String searchContent(String str, boolean z, String str2) {
        return this.l1lIl1l1IlIlIl1l1I.searchContent(str, z, str2);
    }
}
