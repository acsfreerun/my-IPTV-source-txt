package com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0Oo0o0O0o0o0o0O0o extends View {
    public int O0OoO0OoOoOo0oO0oO;
    public int O0o0oOoOo0oOoO0o0O;
    public o0OoOoOo0O0OoOoOo0 O0oOoOoO0O0O0O0o0O;
    public final Paint o0OoO0oO0oOoO0O0oO;
    public Bitmap oOo0Oo0oO0Oo0O0Oo0;

    public o0Oo0o0O0o0o0o0O0o(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.o0OoO0oO0oOoO0O0oO = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        paint.setColor(-1);
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i = this.O0OoO0OoOoOo0oO0oO;
        if (i <= 0) {
            return;
        }
        if (this.oOo0Oo0oO0Oo0O0Oo0 == null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f = i / 2.0f;
            Paint paint = new Paint(1);
            paint.setShader(new SweepGradient(f, f, new int[]{-65536, -256, -16711936, -16711681, -16776961, -65281, -65536}, (float[]) null));
            canvas2.drawCircle(f, f, f, paint);
            Paint paint2 = new Paint(1);
            paint2.setShader(new RadialGradient(f, f, f, -1, 16777215, Shader.TileMode.CLAMP));
            canvas2.drawCircle(f, f, f, paint2);
            this.oOo0Oo0oO0Oo0O0Oo0 = bitmapCreateBitmap;
        }
        float width = (getWidth() - this.O0OoO0OoOoOo0oO0oO) / 2.0f;
        float height = (getHeight() - this.O0OoO0OoOoOo0oO0oO) / 2.0f;
        canvas.drawBitmap(this.oOo0Oo0oO0Oo0O0Oo0, width, height, (Paint) null);
        float f2 = this.O0OoO0OoOoOo0oO0oO / 2.0f;
        Paint paint3 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setStrokeWidth(2.0f);
        paint3.setColor(570425344);
        canvas.drawCircle(f2 + width, f2 + height, f2 - 2.0f, paint3);
        float[] fArr = new float[3];
        Color.colorToHSV(this.O0o0oOoOo0oOoO0o0O, fArr);
        double radians = Math.toRadians(fArr[0]);
        float f3 = fArr[1];
        float f4 = this.O0OoO0OoOoOo0oO0oO;
        float f5 = (f3 * f4) / 2.0f;
        float fCos = (((float) Math.cos(radians)) * f5) + (f4 / 2.0f) + width;
        float fSin = (((float) Math.sin(radians)) * f5) + (this.O0OoO0OoOoOo0oO0oO / 2.0f) + height;
        canvas.drawCircle(fCos, fSin, 8.0f, this.o0OoO0oO0oOoO0O0oO);
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        paint4.setStrokeWidth(2.0f);
        paint4.setColor(-14540254);
        canvas.drawCircle(fCos, fSin, 10.0f, paint4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.O0OoO0OoOoOo0oO0oO = Math.min(i, i2);
        this.oOo0Oo0oO0Oo0O0Oo0 = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
            return true;
        }
        float x = motionEvent.getX() - (getWidth() / 2.0f);
        float y = motionEvent.getY() - (getHeight() / 2.0f);
        float fMin = Math.min(1.0f, ((float) Math.sqrt((y * y) + (x * x))) / (this.O0OoO0OoOoOo0oO0oO / 2.0f));
        float degrees = (float) Math.toDegrees(Math.atan2(y, x));
        if (degrees < 0.0f) {
            degrees += 360.0f;
        }
        int iHSVToColor = Color.HSVToColor(new float[]{degrees, fMin, 1.0f});
        this.O0o0oOoOo0oOoO0o0O = iHSVToColor;
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0 = this.O0oOoOoO0O0O0O0o0O;
        if (o0oooooo0o0oooooo0 != null) {
            oO0OoOoO0o0Oo0Oo0o oo0ooooo0o0oo0oo0o = (oO0OoOoO0o0Oo0Oo0o) o0oooooo0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0;
            oo0ooooo0o0oo0oo0o.oOoO0O0O0o0oOoOoO0 = 1.0f;
            SeekBar seekBar = oo0ooooo0o0oo0oo0o.o0o0o0oOoO0oOo0OoO;
            if (seekBar != null) {
                seekBar.setProgress(100);
            }
            oo0ooooo0o0oo0oo0o.oO0o0O0O0o0o0oOo0o = iHSVToColor;
            Color.colorToHSV(iHSVToColor, oo0ooooo0o0oo0oo0o.o0o0oO0o0O0O0OoOo0);
            oo0ooooo0o0oo0oo0o.oOo0Oo0oO0Oo0O0Oo0.set(oo0ooooo0o0oo0oo0o.O0O0o0OoOo0oO0oO0o, String.valueOf(iHSVToColor & 16777215));
            oo0ooooo0o0oo0oo0o.oOo0Oo0oO0Oo0O0Oo0();
        }
        invalidate();
        return true;
    }
}
