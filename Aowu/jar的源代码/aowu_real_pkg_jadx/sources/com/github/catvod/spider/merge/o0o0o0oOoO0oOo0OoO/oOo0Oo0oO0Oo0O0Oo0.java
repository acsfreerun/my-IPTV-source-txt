package com.github.catvod.spider.merge.o0o0o0oOoO0oOo0OoO;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo;
import java.util.Objects;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class oOo0Oo0oO0Oo0O0Oo0 implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0OoO0OoOoOo0oO0oO oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ oOo0Oo0oO0Oo0O0Oo0(O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0OoO0OoOoOo0oO0oO;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayout;
        int i = this.o0OoO0oO0oOoO0O0oO;
        O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                ImageView imageView = o0OoO0OoOoOo0oO0oO.o0o0oO0o0O0O0OoOo0;
                if (imageView != null && !o0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O() && (linearLayout = (LinearLayout) imageView.getParent()) != null) {
                    if (linearLayout.findViewWithTag(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25361), new byte[]{59, -65, 29, -104, 14, -88, -121, 31, -61, -36, 97, -80, 48, -126, 24, 2, -116, 100, -58, 110, -29, 107, 113, -26, 56, -79, -100, 2, 78, 88, -89, 71, -45, -18, 105, -77, -76, -105, 90, 5, 45, 87, 22, -14})) == null) {
                        Activity activity = o0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO;
                        int i2 = 5;
                        ImageView imageView2 = null;
                        if (!o0OoO0OoOoOo0oO0oO.O0oOoOoO0O0O0O0o0O()) {
                            int height = imageView.getHeight() - (imageView.getPaddingBottom() + imageView.getPaddingTop());
                            if (height > 0) {
                                imageView2 = new ImageView(activity);
                                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                                if (layoutParams != null) {
                                    imageView2.setLayoutParams(layoutParams instanceof LinearLayout.LayoutParams ? new LinearLayout.LayoutParams((LinearLayout.LayoutParams) layoutParams) : new ViewGroup.LayoutParams(layoutParams));
                                }
                                imageView2.setPadding(imageView.getPaddingLeft(), imageView.getPaddingTop(), imageView.getPaddingRight(), imageView.getPaddingBottom());
                                imageView2.setFocusable(imageView.isFocusable());
                                imageView2.setFocusableInTouchMode(imageView.isFocusableInTouchMode());
                                imageView2.setClickable(imageView.isClickable());
                                Drawable background = imageView.getBackground();
                                if (background != null) {
                                    Drawable.ConstantState constantState = background.getConstantState();
                                    Objects.requireNonNull(constantState);
                                    imageView2.setBackground(constantState.newDrawable());
                                }
                                imageView2.setScaleType(imageView.getScaleType());
                                imageView2.setAdjustViewBounds(imageView.getAdjustViewBounds());
                                imageView2.setCropToPadding(imageView.getCropToPadding());
                                imageView2.setAlpha(imageView.getAlpha());
                                imageView2.setImageDrawable(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(activity, height, -1));
                                imageView2.setOnClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(i2, o0OoO0OoOoOo0oO0oO));
                                imageView2.setOnLongClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O(2, o0OoO0OoOoOo0oO0oO));
                                imageView2.setTag(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2284), new byte[]{57, 7, 57, 17, 57, 57, 57, 2, 57, 7, 57, 8, 57, 11, 57, 19, 57, 57, 57, 21, 57, 3, 57, 7, 57, 20, 57, 5, 57, 14, 57, 57, 57, 4, 57, 19, 57, 18, 57, 18, 57, 9, 57, 8}));
                            }
                        }
                        if (imageView2 != null) {
                            linearLayout.addView(imageView2, 5);
                            o0OoO0OoOoOo0oO0oO.o0o0o0oOoO0oOo0OoO();
                            break;
                        }
                    } else {
                        o0OoO0OoOoOo0oO0oO.o0o0o0oOoO0oOo0OoO();
                        break;
                    }
                }
                break;
            default:
                try {
                    o0O0oO0O0oO0O0o0Oo.o0o0o0OoOo0o0oO0oO(o0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O(), false);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
        }
    }
}
