package com.mbridge.msdk.thrid.okhttp.internal.cache2;

import com.mbridge.msdk.thrid.okio.Buffer;
import java.io.IOException;
import java.nio.channels.FileChannel;
/* loaded from: classes3.dex */
final class FileOperator {
    private final FileChannel fileChannel;

    public FileOperator(FileChannel fileChannel) {
        this.fileChannel = fileChannel;
    }

    public void read(long j, Buffer buffer, long j2) throws IOException {
        if (j2 >= 0) {
            while (j2 > 0) {
                long transferTo = this.fileChannel.transferTo(j, j2, buffer);
                j += transferTo;
                j2 -= transferTo;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public void write(long j, Buffer buffer, long j2) throws IOException {
        if (j2 >= 0 && j2 <= buffer.size()) {
            long j3 = j;
            long j4 = j2;
            while (j4 > 0) {
                long transferFrom = this.fileChannel.transferFrom(buffer, j3, j4);
                j3 += transferFrom;
                j4 -= transferFrom;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
