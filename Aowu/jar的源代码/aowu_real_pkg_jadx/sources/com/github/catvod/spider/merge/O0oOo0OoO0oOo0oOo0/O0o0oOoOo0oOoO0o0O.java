package com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0o0oOoOo0oOoO0o0O extends OutputStream {
    public final /* synthetic */ FileOutputStream o0OoO0oO0oOoO0O0oO;

    public O0o0oOoOo0oOoO0o0O(FileOutputStream fileOutputStream) {
        this.o0OoO0oO0oOoO0O0oO = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.o0OoO0oO0oOoO0O0oO.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.o0OoO0oO0oOoO0O0oO.flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        byte[] bArr2 = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr2[i3] = (byte) (bArr[i + i3] ^ 167);
        }
        this.o0OoO0oO0oOoO0O0oO.write(bArr2, 0, i2);
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        this.o0OoO0oO0oOoO0O0oO.write(i ^ 167);
    }
}
