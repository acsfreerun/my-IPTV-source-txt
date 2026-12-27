package com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO;

import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class o0o0oO0o0O0O0OoOo0 implements Runnable {
    public final /* synthetic */ Object O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ int oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ o0o0oO0o0O0O0OoOo0(Object obj, int i, int i2) {
        this.o0OoO0oO0oOoO0O0oO = i2;
        this.O0OoO0OoOoOo0oO0oO = obj;
        this.oOo0Oo0oO0Oo0O0Oo0 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewO0OoO0oO0oOoO0O0oO;
        int i = this.o0OoO0oO0oOoO0O0oO;
        int i2 = this.oOo0Oo0oO0Oo0O0Oo0;
        Object obj = this.O0OoO0OoOoOo0oO0oO;
        switch (i) {
            case 0:
                ((o0o0o0OoOo0o0oO0oO) obj).oO0o0O0O0o0o0oOo0o(i2);
                break;
            default:
                LinearLayout linearLayout = ((com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oOo0Oo0oO0Oo0O0Oo0) ((com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o) obj).O0o0oOoOo0oOoO0o0O.get(i2)).O0oOoOoO0O0O0O0o0O;
                try {
                    if (linearLayout.getChildCount() > 0 && (viewO0OoO0oO0oOoO0O0oO = com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oOo0Oo0oO0Oo0O0Oo0.o0OoO0oO0oOoO0O0oO(linearLayout)) != null) {
                        viewO0OoO0oO0oOoO0O0oO.requestFocus();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
