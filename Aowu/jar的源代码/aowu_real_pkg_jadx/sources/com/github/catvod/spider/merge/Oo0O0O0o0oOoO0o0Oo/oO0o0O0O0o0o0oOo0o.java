package com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo;

import android.view.KeyEvent;
import android.widget.TextView;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0OoO0oO0oOoO0O0oO;
import com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0;
import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class oO0o0O0O0o0o0oOo0o implements TextView.OnEditorActionListener {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ Object oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ oO0o0O0O0o0o0oOo0o(int i, Object obj) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) throws IllegalAccessException, IOException, ClassNotFoundException, IllegalArgumentException {
        int i2 = this.o0OoO0oO0oOoO0O0oO;
        Object obj = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i2) {
            case 0:
                oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (oOo0Oo0oO0Oo0O0Oo0) obj;
                if (i == 3 || i == 6 || (keyEvent != null && keyEvent.getKeyCode() == 66 && keyEvent.getAction() == 0)) {
                    ooo0oo0oo0oo0o0oo0.o0o0o0o0o0oOoOoOo0();
                    oOo0Oo0oO0Oo0O0Oo0.O0O0o0Oo0oOoO0oOoO();
                    break;
                }
                break;
            default:
                o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = (o0OoO0oO0oOoO0O0oO) obj;
                if (i == 3) {
                    o0ooo0oo0oooo0o0oo.run();
                    break;
                }
                break;
        }
        return true;
    }
}
