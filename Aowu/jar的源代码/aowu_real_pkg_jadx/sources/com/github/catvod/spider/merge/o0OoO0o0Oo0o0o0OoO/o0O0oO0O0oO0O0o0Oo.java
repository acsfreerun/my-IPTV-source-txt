package com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0oOo0OoOo0o0o0o0o;
import java.util.ArrayList;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0O0oO0O0oO0O0o0Oo {
    public static o0O0oO0O0oO0O0o0Oo oO0o0O0oOoOoO0OoOo;
    public ProgressBar O0O0o0OoOo0oO0oO0o;
    public Activity O0OoO0OoOoOo0oO0oO;
    public Dialog O0o0oOoOo0oOoO0o0O;
    public boolean O0oOoO0O0Oo0OoOo0o;
    public LinearLayout O0oOoOoO0O0O0O0o0O;
    public final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0Oo0o0O0o0o0o0O0o;
    public final boolean o0OoO0oO0oOoO0O0oO;
    public int o0OoOoOo0O0OoOoOo0;
    public LinearLayout o0o0o0oOoO0oOo0OoO;
    public com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo o0o0oO0o0O0O0OoOo0;
    public com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o oO0O0O0O0oOoO0O0Oo;
    public final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o oO0OoOoO0o0Oo0Oo0o;
    public com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0 oO0o0O0O0o0o0oOo0o;
    public o0o0o0OoOo0o0oO0oO oO0oO0oOo0oO0oO0Oo;
    public final String oOo0Oo0oO0Oo0O0Oo0;
    public com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o oOoO0O0O0o0oOoOoO0;
    public float o0OoO0o0Oo0o0o0OoO = 0.0f;
    public float o0o0o0OoOo0o0oO0oO = 0.0f;
    public boolean o0O0oO0O0oO0O0o0Oo = false;
    public boolean O0oOo0OoOo0o0o0o0o = false;
    public final Handler OoO0oOoO0O0Oo0oO0o = new Handler(Looper.getMainLooper());
    public com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoO0o0Oo0o0o0OoO oO0o0o0O0O0oOoOo0o = new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoO0o0Oo0o0o0OoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29658, new byte[0]), false);

    public o0O0oO0O0oO0O0o0Oo(String str, boolean z) {
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o(5);
        this.o0Oo0o0O0o0o0o0O0o = o0O0o0OoOo0oO0oO0o;
        this.oO0OoOoO0o0Oo0Oo0o = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o(o0O0o0OoOo0oO0oO0o);
        this.O0oOoO0O0Oo0OoOo0o = false;
        this.o0OoO0oO0oOoO0O0oO = z;
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
    }

    public static View O0oOoOoO0O0O0O0o0O(ViewGroup viewGroup) {
        View viewO0oOoOoO0O0O0O0o0O;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.isFocusable()) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (viewO0oOoOoO0O0O0O0o0O = O0oOoOoO0O0O0O0o0O((ViewGroup) childAt)) != null) {
                return viewO0oOoOoO0O0O0O0o0O;
            }
        }
        return null;
    }

    public static boolean o0OoO0o0Oo0o0o0OoO(View view) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        if (viewGroup2 != null && (viewGroup = (ViewGroup) viewGroup2.getParent()) != null) {
            int iIndexOfChild = viewGroup.indexOfChild(viewGroup2);
            int iIndexOfChild2 = viewGroup2.indexOfChild(view);
            if (iIndexOfChild < viewGroup.getChildCount() - 1) {
                ViewGroup viewGroup3 = (ViewGroup) viewGroup.getChildAt(iIndexOfChild + 1);
                if (viewGroup3 != null && iIndexOfChild2 < viewGroup3.getChildCount()) {
                    return viewGroup3.getChildAt(iIndexOfChild2).requestFocus();
                }
                if (viewGroup3 != null && viewGroup3.getChildCount() > 0) {
                    return viewGroup3.getChildAt(0).requestFocus();
                }
            } else {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    try {
                        ViewGroup viewGroup4 = (ViewGroup) viewGroup.getChildAt(i);
                        if (viewGroup4 != null && iIndexOfChild2 < viewGroup4.getChildCount()) {
                            View childAt = viewGroup4.getChildAt(iIndexOfChild2);
                            if (childAt.isFocusable()) {
                                return childAt.requestFocus();
                            }
                        }
                    } catch (Exception e) {
                        Log.e(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5643), new byte[]{-27, -2, -27, -37, -27, -44, -27, -41, -27, -49, -27, -23, -27, -33, -27, -37, -27, -56, -27, -39, -27, -46, -27, -2, -27, -45, -27, -37, -27, -42, -27, -43, -27, -35}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31564), new byte[]{-107, 16, -92, -35, -87, 10, 34, -50, -20, -125, 13, 112, -44, -97, 25, -39, -77, -107, -52, -57, -57, -34}), e);
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public static double o0OoO0oO0oOoO0O0oO(String str, String str2) {
        String lowerCase = str.trim().toLowerCase();
        String lowerCase2 = str2.trim().toLowerCase();
        if (lowerCase.equals(lowerCase2)) {
            return 1.0d;
        }
        if (lowerCase.length() < 2 || lowerCase2.length() < 2) {
            return (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase)) ? 0.5d : 0.0d;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < lowerCase.length() - 1; i++) {
            arrayList.add(lowerCase.substring(i, i + 2));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < lowerCase2.length() - 1; i2++) {
            arrayList2.add(lowerCase2.substring(i2, i2 + 2));
        }
        int size = arrayList2.size() + arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            String str3 = (String) arrayList.get(i4);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                if (str3.equals(arrayList2.get(i5))) {
                    i3++;
                    arrayList2.remove(i5);
                    break;
                }
                i5++;
            }
        }
        double d = (i3 * 2.0d) / size;
        return (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase)) ? Math.max(d, 0.5d) : d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void o0o0o0OoOo0o0oO0oO(java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 1919
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo.o0o0o0OoOo0o0oO0oO(java.lang.String, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c7, code lost:
    
        if (r4 < (r1.getChildCount() - 1)) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean O0O0o0OoOo0oO0oO0o(boolean r7) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo.O0O0o0OoOo0oO0oO0o(boolean):boolean");
    }

    public final void O0OoO0OoOoOo0oO0oO() {
        try {
            Dialog dialog = this.O0o0oOoOo0oOoO0o0O;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            this.O0o0oOoOo0oOoO0o0O.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void O0o0oOoOo0oOoO0o0O() {
        if (this.O0oOo0OoOo0o0o0o0o) {
            return;
        }
        this.O0oOo0OoOo0o0o0o0o = true;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32323, new byte[]{-103, 30, 76, -57, -90, 59, -45, 67, 105, -27, -76, -89, 90, 4, -83, 70, -42, -16, 107, 35, 53, -56, 26, -118}), 0.0f, this.O0oOoOoO0O0O0O0o0O.getHeight());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13638, new byte[]{57, -62, 28, -67, -114, 24, 71, 92, 35, -5}), 1.0f, 0.0f);
        com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoO0oO0oOoO0O0oO[] o0ooo0oo0oooo0o0ooArr = com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.addListener(new oO0O0O0O0oOoO0O0Oo(this, 0));
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
    }

    public final void o0O0oO0O0oO0O0o0Oo() {
        ((LinearLayout) this.O0oOoOoO0O0O0O0o0O.getChildAt(1)).setLayoutParams(new LinearLayout.LayoutParams(-1, this.oO0O0O0O0oOoO0O0Oo.o0oO0oO0O0oO0O0O0o(this.oOoO0O0O0o0oOoOoO0.O0o0oOoOo0oOoO0o0O.size() > 0 && ((ArrayList) this.o0o0oO0o0O0O0OoOo0.o0o0o0oOoO0oOo0OoO).size() > 0)));
        this.o0o0o0oOoO0oOo0OoO.setVisibility(0);
    }

    public final com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0oOoOoO0O0O0O0o0O o0o0o0oOoO0oOo0OoO(int i, String str) {
        com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = this.o0o0oO0o0O0O0OoOo0;
        oo0o0o0o0oooo0o0oo.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) oo0o0o0o0oooo0o0oo.o0o0o0oOoO0oOo0OoO;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((O0oOo0OoOo0o0o0o0o) obj).oOo0Oo0oO0Oo0O0Oo0);
        }
        com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOoO0O0O0o0oOoOoO0;
        o0O0o0OoOo0oO0oO0o.getClass();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O;
        int size2 = arrayList4.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList4.get(i4);
            i4++;
            oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (oOo0Oo0oO0Oo0O0Oo0) obj2;
            ooo0oo0oo0oo0o0oo0.getClass();
            arrayList3.add(new ArrayList(ooo0oo0oo0oo0o0oo0.oOoO0O0O0o0oOoOoO0));
        }
        com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o2 = this.oOoO0O0O0o0oOoOoO0;
        o0O0o0OoOo0oO0oO0o2.getClass();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = o0O0o0OoOo0oO0oO0o2.O0o0oOoOo0oOoO0o0O;
        int size3 = arrayList6.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList6.get(i5);
            i5++;
            arrayList5.add(Boolean.valueOf(((oOo0Oo0oO0Oo0O0Oo0) obj3).oOo0Oo0oO0Oo0O0Oo0));
        }
        com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o3 = this.oOoO0O0O0o0oOoOoO0;
        o0O0o0OoOo0oO0oO0o3.getClass();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = o0O0o0OoOo0oO0oO0o3.O0o0oOoOo0oOoO0o0O;
        int size4 = arrayList8.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList8.get(i6);
            i6++;
            arrayList7.add(Integer.valueOf(((oOo0Oo0oO0Oo0O0Oo0) obj4).O0o0oOoOo0oOoO0o0O.getScrollY()));
        }
        com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o4 = this.oOoO0O0O0o0oOoOoO0;
        o0O0o0OoOo0oO0oO0o4.getClass();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = o0O0o0OoOo0oO0oO0o4.O0o0oOoOo0oOoO0o0O;
        int size5 = arrayList10.size();
        while (i2 < size5) {
            Object obj5 = arrayList10.get(i2);
            i2++;
            arrayList9.add(Integer.valueOf(((oOo0Oo0oO0Oo0O0Oo0) obj5).oO0O0O0O0oOoO0O0Oo));
        }
        return new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0oOoOoO0O0O0O0o0O(str, i, arrayList, arrayList3, arrayList5, arrayList7, arrayList9);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:121:0x01ed
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Path cross not found for [B:106:0x01ae, B:111:0x01c2], limit reached: 174 */
    /* JADX WARN: Path cross not found for [B:106:0x01ae, B:148:0x01b0], limit reached: 174 */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0229 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean o0o0oO0o0O0O0OoOo0(boolean r7) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo.o0o0oO0o0O0O0OoOo0(boolean):boolean");
    }

    public final boolean oO0O0O0O0oOoO0O0Oo() {
        Dialog dialog = this.O0o0oOoOo0oOoO0o0O;
        if (dialog != null && dialog.getWindow() != null) {
            View decorView = this.O0o0oOoOo0oOoO0o0O.getWindow().getDecorView();
            decorView.getWindowVisibleDisplayFrame(new Rect());
            if (r0 - r2.bottom > decorView.getHeight() * 0.15d) {
                return true;
            }
        }
        return false;
    }

    public final boolean oO0o0O0O0o0o0oOo0o(boolean z, boolean z2) {
        int i;
        int size = ((ArrayList) this.o0o0oO0o0O0O0OoOo0.o0o0o0oOoO0oOo0OoO).size();
        if (size <= 1) {
            return false;
        }
        com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = this.o0o0oO0o0O0O0OoOo0;
        int i2 = oo0o0o0o0oooo0o0oo.o0OoO0oO0oOoO0O0oO;
        if (z) {
            i = i2 == 0 ? size - 1 : i2 - 1;
        } else {
            i = i2 != size - 1 ? i2 + 1 : 0;
        }
        oo0o0o0o0oooo0o0oo.O0OoO0OoOoOo0oO0oO(i, z2);
        return true;
    }

    public final void oOo0Oo0oO0Oo0O0Oo0() {
        this.oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0();
        if (this.O0oOoO0O0Oo0OoOo0o) {
            return;
        }
        com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = this.o0o0oO0o0O0O0OoOo0;
        ((LinearLayout) oo0o0o0o0oooo0o0oo.O0o0oOoOo0oOoO0o0O).removeAllViews();
        ((ArrayList) oo0o0o0o0oooo0o0oo.O0O0o0OoOo0oO0oO0o).clear();
        ((ArrayList) oo0o0o0o0oooo0o0oo.o0o0o0oOoO0oOo0OoO).clear();
        ((View) oo0o0o0o0oooo0o0oo.O0oOoOoO0O0O0O0o0O).setVisibility(4);
        ((HorizontalScrollView) oo0o0o0o0oooo0o0oo.O0OoO0OoOoOo0oO0oO).scrollTo(0, 0);
    }

    public final boolean oOoO0O0O0o0oOoOoO0(View view) {
        if (view != null) {
            com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOoO0O0O0o0oOoOoO0;
            if (view != o0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0 && view != o0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO) {
                ArrayList arrayList = o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (oOo0Oo0oO0Oo0O0Oo0) obj;
                    LinearLayout linearLayout = ooo0oo0oo0oo0o0oo0.O0OoO0OoOoOo0oO0oO;
                    if ((view == linearLayout || view == ooo0oo0oo0oo0o0oo0.O0o0oOoOo0oOoO0o0O || view == ooo0oo0oo0oo0o0oo0.O0oOoOoO0O0O0O0o0O) ? true : oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(view, linearLayout)) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
