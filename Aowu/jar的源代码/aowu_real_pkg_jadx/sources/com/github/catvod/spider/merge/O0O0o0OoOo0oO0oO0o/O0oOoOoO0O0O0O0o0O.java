package com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0oOoOoO0O0O0O0o0O extends o0o0o0oOoO0oOo0OoO {
    public final View O0O0o0OoOo0oO0oO0o;
    public final /* synthetic */ int o0o0o0oOoO0oOo0OoO = 0;

    public O0oOoOoO0O0O0O0o0O(Activity activity, ImageView imageView) {
        super(activity, 0);
        this.O0O0o0OoOo0oO0oO0o = imageView;
        this.O0o0oOoOo0oOoO0o0O = imageView;
    }

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void o0OoO0oO0oOoO0O0oO() {
        int i = this.o0o0o0oOoO0oOo0OoO;
        View view = this.O0O0o0OoOo0oO0oO0o;
        switch (i) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.findViewWithTag(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31599, new byte[]{-90, 43, -90, 60, -90, 23, -90, 45, -90, 47, -90, 33, -90, 33, -90, 56, -90, 29, -90, 48, -90, 37, -90, 32, -90, 52, -90, 36, -90, 44, -90, 26, -90, 56, -90, 46, -90, 44, -90, 45, -90, 49, -90, 49})) == null) {
                    this.O0OoO0OoOoOo0oO0oO = new o0OoO0oO0oOoO0O0oO(this, 0);
                    viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(this.O0OoO0OoOoOo0oO0oO);
                    break;
                }
                break;
            default:
                ImageView imageView = (ImageView) view;
                ViewGroup viewGroup2 = (ViewGroup) imageView.getParent();
                if (viewGroup2 != null) {
                    if (viewGroup2.findViewWithTag(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21989, new byte[]{-100, -4, -100, -21, -100, -64, -100, -6, -100, -8, -100, -10, -100, -10, -100, -17, -100, -54, -100, -25, -100, -14, -100, -9, -100, -29, -100, -13, -100, -5, -100, -51, -100, -17, -100, -7, -100, -5, -100, -6, -100, -26, -100, -26})) != null) {
                    }
                }
                this.O0OoO0OoOoOo0oO0oO = new o0OoO0oO0oOoO0O0oO(this, 1);
                imageView.getViewTreeObserver().addOnGlobalLayoutListener(this.O0OoO0OoOoOo0oO0oO);
                break;
        }
    }

    public O0oOoOoO0O0O0O0o0O(Activity activity, ViewGroup viewGroup) {
        super(activity, 0);
        this.O0O0o0OoOo0oO0oO0o = viewGroup;
        this.O0o0oOoOo0oOoO0o0O = viewGroup;
    }
}
