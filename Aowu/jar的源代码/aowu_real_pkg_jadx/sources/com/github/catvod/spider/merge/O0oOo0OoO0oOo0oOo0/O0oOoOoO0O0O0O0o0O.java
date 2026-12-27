package com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0oOoOoO0O0O0O0o0O extends InputStream {
    public final /* synthetic */ FileInputStream o0OoO0oO0oOoO0O0oO;

    public O0oOoOoO0O0O0O0o0O(FileInputStream fileInputStream) {
        this.o0OoO0oO0oOoO0O0oO = fileInputStream;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.o0OoO0oO0oOoO0O0oO.close();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.o0OoO0oO0oOoO0O0oO.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        for (int i4 = i; i4 < i + i3; i4++) {
            bArr[i4] = (byte) (bArr[i4] ^ 167);
        }
        return i3;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.o0OoO0oO0oOoO0O0oO.read();
        if (i == -1) {
            return -1;
        }
        return (i ^ 167) & 255;
    }
}
