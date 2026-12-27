package com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O;

import android.graphics.Color;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class OoO0oOoO0O0Oo0oO0o implements View.OnClickListener {
    public final /* synthetic */ Object O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ int oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ OoO0oOoO0O0Oo0oO0o(Object obj, int i, int i2) {
        this.o0OoO0oO0oOoO0O0oO = i2;
        this.O0OoO0OoOoOo0oO0oO = obj;
        this.oOo0Oo0oO0Oo0O0Oo0 = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        int i2 = this.oOo0Oo0oO0Oo0O0Oo0;
        Object obj = this.O0OoO0OoOoOo0oO0oO;
        switch (i) {
            case 0:
                oO0OoOoO0o0Oo0Oo0o oo0ooooo0o0oo0oo0o = (oO0OoOoO0o0Oo0Oo0o) obj;
                oo0ooooo0o0oo0oo0o.O0O0o0OoOo0oO0oO0o = i2;
                int i3 = Integer.parseInt((String) oo0ooooo0o0oo0oo0o.oOo0Oo0oO0Oo0O0Oo0.get(i2)) | (-16777216);
                oo0ooooo0o0oo0oo0o.oO0o0O0O0o0o0oOo0o = i3;
                Color.colorToHSV(i3, oo0ooooo0o0oo0oo0o.o0o0oO0o0O0O0OoOo0);
                float[] fArr = new float[3];
                Color.colorToHSV(oo0ooooo0o0oo0oo0o.oO0o0O0O0o0o0oOo0o, fArr);
                oo0ooooo0o0oo0oo0o.oOoO0O0O0o0oOoOoO0 = fArr[2];
                o0Oo0o0O0o0o0o0O0o o0oo0o0o0o0o0o0o0o = oo0ooooo0o0oo0oo0o.O0oOoOoO0O0O0O0o0O;
                if (o0oo0o0o0o0o0o0o0o != null) {
                    o0oo0o0o0o0o0o0o0o.O0o0oOoOo0oOoO0o0O = oo0ooooo0o0oo0oo0o.oO0o0O0O0o0o0oOo0o;
                    o0oo0o0o0o0o0o0o0o.invalidate();
                }
                SeekBar seekBar = oo0ooooo0o0oo0oo0o.o0o0o0oOoO0oOo0OoO;
                if (seekBar != null) {
                    seekBar.setProgress((int) (oo0ooooo0o0oo0oo0o.oOoO0O0O0o0oOoOoO0 * 100.0f));
                }
                oo0ooooo0o0oo0oo0o.oOo0Oo0oO0Oo0O0Oo0();
                break;
            default:
                com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = (com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo) obj;
                ArrayList arrayList = (ArrayList) oo0o0o0o0oooo0o0oo.O0O0o0OoOo0oO0oO0o;
                ArrayList arrayList2 = (ArrayList) oo0o0o0o0oooo0o0oo.o0o0o0oOoO0oOo0OoO;
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    oo0o0o0o0oooo0o0oo.o0OoO0oO0oOoO0O0oO = i2;
                    int i4 = 0;
                    while (i4 < arrayList2.size()) {
                        com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0oOo0OoOo0o0o0o0o o0oOo0OoOo0o0o0o0o = (com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0oOo0OoOo0o0o0o0o) arrayList2.get(i4);
                        arrayList2.set(i4, new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0oOo0OoOo0o0o0o0o(o0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0, o0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO, i4 == i2));
                        i4++;
                    }
                    oo0o0o0o0oooo0o0oo.O0oOoOoO0O0O0O0o0O();
                    oo0o0o0o0oooo0o0oo.oOo0Oo0oO0Oo0O0Oo0();
                    if (i2 < arrayList.size()) {
                        ((TextView) arrayList.get(i2)).requestFocus();
                    }
                    com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0oOo0OoOo0o0o0o0o o0oOo0OoOo0o0o0o0o2 = (com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0oOo0OoOo0o0o0o0o) arrayList2.get(i2);
                    com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) oo0o0o0o0oooo0o0oo.oO0o0O0O0o0o0oOo0o;
                    if (o0O0o0OoOo0oO0oO0o != null) {
                        String str = o0oOo0OoOo0o0o0o0o2.oOo0Oo0oO0Oo0O0Oo0;
                        ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).oOo0oO0oOo0Oo0o0oO(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoOoOo0O0OoOoOo0(i2, null));
                        break;
                    }
                }
                break;
        }
    }
}
