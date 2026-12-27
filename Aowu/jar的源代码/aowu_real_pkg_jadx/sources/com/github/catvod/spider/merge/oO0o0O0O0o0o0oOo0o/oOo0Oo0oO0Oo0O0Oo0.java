package com.github.catvod.spider.merge.oO0o0O0O0o0o0oOo0o;

import android.app.Activity;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oOo0Oo0oO0Oo0O0Oo0 extends com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO {
    public final ViewGroup O0O0o0OoOo0oO0oO0o;
    public final /* synthetic */ int o0o0o0oOoO0oOo0OoO;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oOo0Oo0oO0Oo0O0Oo0(Activity activity, ViewGroup viewGroup, int i) {
        super(activity, 1);
        this.o0o0o0oOoO0oOo0OoO = i;
        switch (i) {
            case 1:
                super(activity, 1);
                this.O0O0o0OoOo0oO0oO0o = viewGroup;
                this.O0o0oOoOo0oOoO0o0O = viewGroup;
                break;
            default:
                this.O0O0o0OoOo0oO0oO0o = viewGroup;
                this.O0o0oOoOo0oOoO0o0O = viewGroup;
                break;
        }
    }

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void o0OoO0oO0oOoO0O0oO() {
        int i = this.o0o0o0oOoO0oOo0OoO;
        ViewGroup viewGroup = this.O0O0o0OoOo0oO0oO0o;
        switch (i) {
            case 0:
                if (viewGroup != null) {
                    if (viewGroup.findViewWithTag(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30297), new byte[]{33, 73, 33, 95, 33, 119, 33, 76, 33, 73, 33, 70, 33, 69, 33, 93, 33, 119, 33, 91, 33, 77, 33, 73, 33, 90, 33, 75, 33, 64, 33, 119, 33, 74, 33, 93, 33, 92, 33, 92, 33, 71, 33, 70})) == null) {
                        this.O0OoO0OoOoOo0oO0oO = new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(this, 4);
                        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(this.O0OoO0OoOoOo0oO0oO);
                        break;
                    }
                }
                break;
            default:
                this.O0OoO0OoOoOo0oO0oO = new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(this, 6);
                viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(this.O0OoO0OoOoOo0oO0oO);
                break;
        }
    }
}
