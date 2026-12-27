package com.github.catvod.spider.merge.o0o0o0oOoO0oOo0OoO;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0OoO0OoOoOo0oO0oO extends o0OoO0oO0oOoO0O0oO {
    public final ImageView o0o0oO0o0O0O0OoOo0;

    public O0OoO0OoOoOo0oO0oO(Activity activity, ImageView imageView) {
        super(activity, 0);
        this.o0o0oO0o0O0O0OoOo0 = imageView;
        this.O0o0oOoOo0oOoO0o0O = imageView;
    }

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void o0OoO0oO0oOoO0O0oO() {
        ImageView imageView = this.o0o0oO0o0O0O0OoOo0;
        if (imageView == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) imageView.getParent();
        if (viewGroup != null) {
            if (viewGroup.findViewWithTag(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26931, new byte[]{22, 28, 22, 10, 22, 34, 22, 25, 22, 28, 22, 19, 22, 16, 22, 8, 22, 34, 22, 14, 22, 24, 22, 28, 22, 15, 22, 30, 22, 21, 22, 34, 22, 31, 22, 8, 22, 9, 22, 9, 22, 18, 22, 19})) != null) {
                return;
            }
        }
        this.O0OoO0OoOoOo0oO0oO = new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(this, 2);
        imageView.getViewTreeObserver().addOnGlobalLayoutListener(this.O0OoO0OoOoOo0oO0oO);
    }
}
