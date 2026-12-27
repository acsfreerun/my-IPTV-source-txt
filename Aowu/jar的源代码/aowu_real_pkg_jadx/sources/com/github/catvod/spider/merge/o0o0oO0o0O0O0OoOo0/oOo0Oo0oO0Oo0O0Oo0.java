package com.github.catvod.spider.merge.o0o0oO0o0O0O0OoOo0;

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oOo0Oo0oO0Oo0O0Oo0 extends com.github.catvod.spider.merge.o0o0o0oOoO0oOo0OoO.o0OoO0oO0oOoO0O0oO {
    public int o0OoO0o0Oo0o0o0OoO;
    public final ImageView o0o0oO0o0O0O0OoOo0;
    public ImageView oO0O0O0O0oOoO0O0Oo;
    public com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO oOoO0O0O0o0oOoOoO0;

    public oOo0Oo0oO0Oo0O0Oo0(Activity activity, ImageView imageView) {
        super(activity, 1);
        this.o0OoO0o0Oo0o0o0OoO = -1;
        this.o0o0oO0o0O0O0OoOo0 = imageView;
        this.O0o0oOoOo0oOoO0o0O = imageView;
    }

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void o0OoO0oO0oOoO0O0oO() {
        ImageView imageView = this.o0o0oO0o0O0O0OoOo0;
        if (imageView == null || O0oOoOoO0O0O0O0o0O()) {
            return;
        }
        try {
            ImageView imageViewO0O0o0oOo0oOo0O0Oo = new com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0(this.o0OoO0oO0oOoO0O0oO, imageView).O0O0o0oOo0oOo0O0Oo();
            this.oO0O0O0O0oOoO0O0Oo = imageViewO0O0o0oOo0oOo0O0Oo;
            if (imageViewO0O0o0oOo0oOo0O0Oo != null) {
                this.oOoO0O0O0o0oOoOoO0 = new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO(this, 3);
                imageView.getViewTreeObserver().addOnGlobalLayoutListener(this.oOoO0O0O0o0oOoOoO0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void oOo0Oo0oO0Oo0O0Oo0() {
        ImageView imageView;
        if (this.oOoO0O0O0o0oOoOoO0 != null && (imageView = this.o0o0oO0o0O0O0OoOo0) != null) {
            try {
                imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this.oOoO0O0O0o0oOoOoO0);
            } catch (Exception unused) {
            }
            this.oOoO0O0O0o0oOoOoO0 = null;
        }
        this.oO0O0O0O0oOoO0O0Oo = null;
        this.o0OoO0o0Oo0o0o0OoO = -1;
        super.oOo0Oo0oO0Oo0O0Oo0();
    }
}
