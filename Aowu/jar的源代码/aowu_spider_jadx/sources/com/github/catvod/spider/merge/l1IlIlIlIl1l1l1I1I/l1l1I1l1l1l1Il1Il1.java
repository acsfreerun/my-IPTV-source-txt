package com.github.catvod.spider.merge.l1IlIlIlIl1l1l1I1I;

import android.view.View;
import com.github.debug.MainActivity;

/* compiled from: r8-map-id-2c328b4fba8f84a8f79c028d0fea75ad8042b0102ca9f007d9f36dec6ef88669 */
/* loaded from: classes.dex */
public final /* synthetic */ class l1l1I1l1l1l1Il1Il1 implements View.OnClickListener {
    public final /* synthetic */ MainActivity l1l1I1l1l1l1Il1Il1;
    public final /* synthetic */ int l1lIl1l1IlIlIl1l1I;

    public /* synthetic */ l1l1I1l1l1l1Il1Il1(MainActivity mainActivity, int i) {
        this.l1lIl1l1IlIlIl1l1I = i;
        this.l1l1I1l1l1l1Il1Il1 = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.l1lIl1l1IlIlIl1l1I;
        MainActivity mainActivity = this.l1l1I1l1l1l1Il1Il1;
        switch (i) {
            case 0:
                MainActivity.I1Il1lIlIlIl1Il1l1(mainActivity, view);
                break;
            case 1:
                MainActivity.l1lIl1l1IlIlIl1l1I(mainActivity, view);
                break;
            case 2:
                MainActivity.l1IlIlIlIl1l1l1I1I(mainActivity, view);
                break;
            case 3:
                MainActivity.IlI1lIl1I1Il1l1I1l(mainActivity, view);
                break;
            case 4:
                MainActivity.I1l1l1IlI1l1lIlIl1(mainActivity, view);
                break;
            default:
                MainActivity.Il1I1Il1lIlIlIlIl1(mainActivity, view);
                break;
        }
    }
}
