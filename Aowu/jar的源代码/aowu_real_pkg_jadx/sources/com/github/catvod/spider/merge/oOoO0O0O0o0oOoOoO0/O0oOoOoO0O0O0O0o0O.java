package com.github.catvod.spider.merge.oOoO0O0O0o0oOoOoO0;

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0oOoOoO0O0O0O0o0O extends o0OoO0oO0oOoO0O0oO {
    public final LinearLayout o0o0oO0o0O0O0OoOo0;
    public final boolean oO0O0O0O0oOoO0O0Oo;
    public boolean oOoO0O0O0o0oOoOoO0;

    public O0oOoOoO0O0O0O0o0O(Activity activity, LinearLayout linearLayout) {
        super(activity);
        this.oOoO0O0O0o0oOoOoO0 = false;
        this.oO0O0O0O0oOoO0O0Oo = true;
        this.o0o0oO0o0O0O0OoOo0 = linearLayout;
        this.O0o0oOoOo0oOoO0o0O = linearLayout;
        String packageName = activity.getPackageName();
        String lowerCase = activity.getClass().getSimpleName().toLowerCase();
        if (packageName.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23754), new byte[]{125, 116, -66, -17, -33, 45, -17, -58, 119, -92, 59, -99}))) {
            if (lowerCase.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10484), new byte[]{51, 21, 51, 21, 51, 7, 51, 19, 51, 28, 51, 24, 51, 22, 51, 21, 51, 13, 51, 17, 51, 13, 51, 19, 51, 9, 51, 5, 51, 32, 51, 8}))) {
                this.oO0O0O0O0oOoO0O0Oo = false;
            }
        }
    }

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void o0OoO0oO0oOoO0O0oO() {
        LinearLayout linearLayout = this.o0o0oO0o0O0O0OoOo0;
        if (linearLayout == null) {
            return;
        }
        this.O0OoO0OoOoOo0oO0oO = new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(this, 8);
        linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(this.O0OoO0OoOoOo0oO0oO);
    }
}
