package com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O;

import android.graphics.Color;
import android.widget.SeekBar;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oO0o0o0O0O0oOoOo0o implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ oO0OoOoO0o0Oo0Oo0o o0OoO0oO0oOoO0O0oO;

    public oO0o0o0O0O0oOoOo0o(oO0OoOoO0o0Oo0Oo0o oo0ooooo0o0oo0oo0o) {
        this.o0OoO0oO0oOoO0O0oO = oo0ooooo0o0oo0oo0o;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            float f = i / 100.0f;
            oO0OoOoO0o0Oo0Oo0o oo0ooooo0o0oo0oo0o = this.o0OoO0oO0oOoO0O0oO;
            oo0ooooo0o0oo0oo0o.oOoO0O0O0o0oOoOoO0 = f;
            float[] fArr = oo0ooooo0o0oo0oo0o.o0o0oO0o0O0O0OoOo0;
            fArr[2] = f;
            int iHSVToColor = Color.HSVToColor(fArr);
            oo0ooooo0o0oo0oo0o.oO0o0O0O0o0o0oOo0o = iHSVToColor;
            oo0ooooo0o0oo0oo0o.oOo0Oo0oO0Oo0O0Oo0.set(oo0ooooo0o0oo0oo0o.O0O0o0OoOo0oO0oO0o, String.valueOf(iHSVToColor & 16777215));
            oo0ooooo0o0oo0oo0o.oOo0Oo0oO0Oo0O0Oo0();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
    }
}
