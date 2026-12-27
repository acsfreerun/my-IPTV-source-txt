package com.github.catvod.spider.merge.l1IlIlIlIl1l1l1I1I;

import com.github.debug.MainActivity;

/* compiled from: r8-map-id-2c328b4fba8f84a8f79c028d0fea75ad8042b0102ca9f007d9f36dec6ef88669 */
/* loaded from: classes.dex */
public final /* synthetic */ class l1lIl1l1IlIlIl1l1I implements Runnable {
    public final /* synthetic */ MainActivity l1l1I1l1l1l1Il1Il1;
    public final /* synthetic */ int l1lIl1l1IlIlIl1l1I;

    public /* synthetic */ l1lIl1l1IlIlIl1l1I(MainActivity mainActivity, int i) {
        this.l1lIl1l1IlIlIl1l1I = i;
        this.l1l1I1l1l1l1Il1Il1 = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.l1lIl1l1IlIlIl1l1I;
        MainActivity mainActivity = this.l1l1I1l1l1l1Il1Il1;
        switch (i) {
            case 0:
                mainActivity.homeVideoContent();
                break;
            case 1:
                MainActivity.l1l1I1l1l1l1Il1Il1(mainActivity);
                break;
            case 2:
                mainActivity.categoryContent();
                break;
            case 3:
                mainActivity.detailContent();
                break;
            case 4:
                mainActivity.searchContent();
                break;
            case 5:
                mainActivity.playerContent();
                break;
            default:
                mainActivity.homeContent();
                break;
        }
    }
}
