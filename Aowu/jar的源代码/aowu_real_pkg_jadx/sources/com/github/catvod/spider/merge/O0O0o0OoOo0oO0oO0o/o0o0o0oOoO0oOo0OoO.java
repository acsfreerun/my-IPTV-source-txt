package com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.github.catvod.crawler.SpiderDebug;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class o0o0o0oOoO0oOo0OoO extends com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO {
    public final /* synthetic */ int O0oOoOoO0O0O0O0o0O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0o0o0oOoO0oOo0OoO(Activity activity, int i) {
        super(activity);
        this.O0oOoOoO0O0O0O0o0O = i;
    }

    public String O0O0o0OoOo0oO0oO0o(View view, String str) {
        if (view == null || O0oOoOoO0O0O0O0o0O()) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24718, new byte[0]);
        }
        try {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof TextView) {
                        TextView textView = (TextView) childAt;
                        boolean z = textView.getCurrentTextColor() != -1;
                        if (textView.isSelected() || z) {
                            SpiderDebug.log(str + ((Object) textView.getText()));
                            return textView.getText().toString();
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2379), new byte[0]);
    }

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final String O0o0oOoOo0oOoO0o0O() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String strOO0o0o0O0O0oOoOo0o;
        String strO0o0oO0o0O0O0OoOo0;
        int i = this.O0oOoOoO0O0O0O0o0O;
        Activity activity = this.o0OoO0oO0oOoO0O0oO;
        switch (i) {
            case 0:
                try {
                    Method declaredMethod = activity.getClass().getDeclaredMethod(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20162), new byte[]{49, -24, 49, -21, 49, -7, 49, -62, 49, -22, 49, -25, 49, -20}), null);
                    declaredMethod.setAccessible(true);
                    Object objInvoke = declaredMethod.invoke(activity, null);
                    if (objInvoke != null) {
                        strO0o0oO0o0O0O0OoOo0 = objInvoke.toString();
                    } else {
                        strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17708), new byte[0]);
                    }
                    return strO0o0oO0o0O0O0OoOo0;
                } catch (Exception unused) {
                    return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24065), new byte[0]);
                }
            default:
                try {
                    if (O0oOoOoO0O0O0O0o0O()) {
                        strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5444), new byte[0]);
                    } else {
                        TextView textView = (TextView) com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(activity, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28100), new byte[]{22, -91, 22, -85, 22, -92, 22, -83}), TextView.class);
                        if (textView != null) {
                            strOO0o0o0O0O0oOoOo0o = textView.getText().toString();
                        } else {
                            strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25282, new byte[0]);
                        }
                    }
                    return strOO0o0o0O0O0oOoOo0o;
                } catch (Exception unused2) {
                    return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5514, new byte[0]);
                }
        }
    }

    public String oO0o0O0O0o0o0oOo0o() {
        try {
            ViewGroup viewGroup = (ViewGroup) com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(this.o0OoO0oO0oOoO0O0oO, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29694), new byte[]{94, -34, 47, 48, 23, -49, -117, -80}), ViewGroup.class);
            if (viewGroup != null) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof TextView) {
                        TextView textView = (TextView) childAt;
                        boolean z = textView.getCurrentTextColor() != -1;
                        String string = textView.getText().toString();
                        if (!string.trim().isEmpty() && z) {
                            return string.trim();
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31314), new byte[0]);
    }
}
