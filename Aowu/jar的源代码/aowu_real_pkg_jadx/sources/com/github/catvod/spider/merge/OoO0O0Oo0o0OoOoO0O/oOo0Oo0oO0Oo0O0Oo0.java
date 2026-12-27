package com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O;

import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oOo0Oo0oO0Oo0O0Oo0 extends LinearLayout {
    public int o0OoO0oO0oOoO0O0oO;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.o0OoO0oO0oOoO0O0oO > 0) {
            int size = View.MeasureSpec.getSize(i2);
            if (View.MeasureSpec.getMode(i2) == 0 || size > this.o0OoO0oO0oOoO0O0oO) {
                i2 = View.MeasureSpec.makeMeasureSpec(this.o0OoO0oO0oOoO0O0oO, Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i, i2);
    }
}
