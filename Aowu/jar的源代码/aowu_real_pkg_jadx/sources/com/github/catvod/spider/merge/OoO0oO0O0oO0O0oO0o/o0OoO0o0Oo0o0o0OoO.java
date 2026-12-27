package com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o;

import android.app.Activity;
import android.text.TextUtils;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class o0OoO0o0Oo0o0o0OoO implements Runnable {
    public final /* synthetic */ Object O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ Object O0o0oOoOo0oOoO0o0O;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO = 1;
    public final /* synthetic */ boolean oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ o0OoO0o0Oo0o0o0OoO(com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo, com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O, boolean z) {
        this.O0OoO0OoOoOo0oO0oO = o0ooo0oo0oooo0o0oo;
        this.O0o0oOoOo0oOoO0o0O = o0oOoOoO0O0O0O0o0O;
        this.oOo0Oo0oO0Oo0O0Oo0 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0o0Oo0o0o0OoO o0ooo0o0oo0o0o0ooo;
        int i = 1;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                String str = (String) this.O0OoO0OoOoOo0oO0oO;
                boolean z = this.oOo0Oo0oO0Oo0O0Oo0;
                oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (oOo0Oo0oO0Oo0O0Oo0) this.O0o0oOoOo0oOoO0o0O;
                try {
                    oO0Oo0o0oO0o0Oo0Oo.oOoO0O0O0o0oOoOoO0();
                    String strOO0o0O0O0o0o0oOo0o = oO0Oo0o0oO0o0Oo0Oo.oO0o0O0O0o0o0oOo0o(str);
                    if (TextUtils.isEmpty(strOO0o0O0O0o0o0oOo0o)) {
                        break;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : strOO0o0O0O0o0o0oOo0o.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27424, new byte[]{-16, -19}))) {
                            if (!TextUtils.isEmpty(str2.trim())) {
                                arrayList.add(str2.trim());
                            }
                        }
                        if (arrayList.isEmpty()) {
                            break;
                        } else {
                            String[] strArrSplit = ((String) arrayList.get(new Random().nextInt(arrayList.size()))).split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-478), new byte[]{70, 81, 70, 112}));
                            String str3 = strArrSplit[0];
                            String strO0o0oO0o0O0O0OoOo0 = strArrSplit.length > 1 ? strArrSplit[1] : com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-21047), new byte[0]);
                            String str4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8443, new byte[]{-43, 29, -43, 9, -43, 24, -43, 1, -43, 50, -43, 24, -43, 6, -43, 3, -43, 4, -43, 63}) + str;
                            String strOoO0O0OoOo0oOoO0Oo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(str4);
                            long j = TextUtils.isEmpty(strOoO0O0OoOo0oOoO0Oo) ? 0L : Long.parseLong(strOoO0O0OoOo0oOoO0Oo);
                            if (!z) {
                                if (j != 0) {
                                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2607, new byte[]{77, -34, 77, -34, 77, -34, 77, -34, 77, -118, 77, -22, 77, -22, 77, -118, 77, -61, 77, -61}), Locale.getDefault());
                                    i = 1 ^ (simpleDateFormat.format(new Date()).equals(simpleDateFormat.format(new Date(j))) ? 1 : 0);
                                }
                                if (i == 0) {
                                }
                            }
                            if (!TextUtils.isEmpty(ooo0oo0oo0oo0o0oo0.O0oOoOoO0O0O0O0o0O(str3, strO0o0oO0o0O0O0OoOo0))) {
                                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(str4, String.valueOf(System.currentTimeMillis()));
                                break;
                            }
                        }
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (com.github.catvod.spider.merge.OoOo0Oo0Oo0o0o0Oo0.o0OoO0oO0oOoO0O0oO) this.O0OoO0OoOoOo0oO0oO;
                com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = (com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0.O0oOoOoO0O0O0O0o0O) this.O0o0oOoOo0oOoO0o0O;
                boolean z2 = this.oOo0Oo0oO0Oo0O0Oo0;
                try {
                    Activity activity = AwInit.getActivity();
                    if (activity != null && !activity.isFinishing()) {
                        com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO;
                        if (o0O0o0OoOo0oO0oO0o != null) {
                            if (!o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O.get() && (o0ooo0o0oo0o0o0ooo = o0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o) != null && o0ooo0o0oo0o0o0ooo.o0o0o0oOoO0oOo0OoO()) {
                                AwInit.run(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oO0o0O0O0o0o0oOo0o(o0ooo0o0oo0o0o0ooo, i));
                            }
                            o0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0();
                            com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO = null;
                        }
                        com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o2 = new com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo.O0O0o0OoOo0oO0oO0o(o0ooo0oo0oooo0o0oo, o0oOoOoO0O0O0O0o0O, z2);
                        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO = o0O0o0OoOo0oO0oO0o2;
                        new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0o0Oo0o0o0OoO(activity, o0ooo0oo0oooo0o0oo.oOoO0O0O0o0oOoOoO0().o0OoO0oO0oOoO0O0oO, o0O0o0OoOo0oO0oO0o2).O0O0o0OoOo0oO0oO0o();
                        break;
                    }
                    O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20225), new byte[]{35, -11, -7, 74, -54, 81, -9, 2, -26, 57, -35, 78, 63, 96}));
                    break;
                } catch (Throwable th) {
                    O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(th.getMessage() == null ? com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29704, new byte[]{34, 69, 7, -21, 31, 47, 34, 124, 36, 77, -16, 89}) : th.getMessage());
                }
                break;
        }
    }

    public /* synthetic */ o0OoO0o0Oo0o0o0OoO(String str, boolean z, oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0) {
        this.O0OoO0OoOoOo0oO0oO = str;
        this.oOo0Oo0oO0Oo0O0Oo0 = z;
        this.O0o0oOoOo0oOoO0o0O = ooo0oo0oo0oo0o0oo0;
    }
}
