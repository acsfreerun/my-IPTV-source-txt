package com.github.catvod.spider.merge.oO0o0O0O0o0o0oOo0o;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0o0oOoOo0oOoO0o0O extends com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO {
    public final View O0O0o0OoOo0oO0oO0o;
    public final /* synthetic */ int o0o0o0oOoO0oOo0OoO = 0;

    public O0o0oOoOo0oOoO0o0O(Activity activity, ImageView imageView) {
        super(activity, 1);
        this.O0O0o0OoOo0oO0oO0o = imageView;
        this.O0o0oOoOo0oOoO0o0O = imageView;
    }

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void o0OoO0oO0oOoO0O0oO() {
        int i = this.o0o0o0oOoO0oOo0OoO;
        View view = this.O0O0o0OoOo0oO0oO0o;
        switch (i) {
            case 0:
                ImageView imageView = (ImageView) view;
                ViewGroup viewGroup = (ViewGroup) imageView.getParent();
                if (viewGroup != null) {
                    if (viewGroup.findViewWithTag(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29849, new byte[]{95, -115, 95, -101, 95, -77, 95, -120, 95, -115, 95, -126, 95, -127, 95, -103, 95, -77, 95, -97, 95, -119, 95, -115, 95, -98, 95, -113, 95, -124, 95, -77, 95, -114, 95, -103, 95, -104, 95, -104, 95, -125, 95, -126})) != null) {
                    }
                }
                this.O0OoO0OoOoOo0oO0oO = new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(this, 5);
                imageView.getViewTreeObserver().addOnGlobalLayoutListener(this.O0OoO0OoOoOo0oO0oO);
                break;
            default:
                this.O0OoO0OoOoOo0oO0oO = new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(this, 7);
                ((LinearLayout) view).getViewTreeObserver().addOnGlobalLayoutListener(this.O0OoO0OoOoOo0oO0oO);
                break;
        }
    }

    public O0o0oOoOo0oOoO0o0O(Activity activity, LinearLayout linearLayout) {
        super(activity, 1);
        this.O0O0o0OoOo0oO0oO0o = linearLayout;
        this.O0o0oOoOo0oOoO0o0O = linearLayout;
    }
}
