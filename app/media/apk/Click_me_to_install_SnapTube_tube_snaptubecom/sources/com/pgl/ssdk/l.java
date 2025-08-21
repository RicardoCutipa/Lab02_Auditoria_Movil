package com.pgl.ssdk;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
/* loaded from: classes3.dex */
public class l implements o {
    private final FileChannel a;
    private final long b;
    private final long c;

    public l(FileChannel fileChannel, long j, long j2) {
        if (j >= 0) {
            if (j2 >= 0) {
                this.a = fileChannel;
                this.b = j;
                this.c = j2;
                return;
            }
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j2)));
        }
        throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j2)));
    }

    @Override // com.pgl.ssdk.o
    /* renamed from: b */
    public l a(long j, long j2) {
        long a = a();
        a(j, j2, a);
        if (j == 0 && j2 == a) {
            return this;
        }
        return new l(this.a, this.b + j, j2);
    }

    @Override // com.pgl.ssdk.o
    public long a() {
        long j = this.c;
        if (j == -1) {
            try {
                return this.a.size();
            } catch (IOException unused) {
                return 0L;
            }
        }
        return j;
    }

    public void a(long j, int i, ByteBuffer byteBuffer) throws IOException {
        int read;
        a(j, i, a());
        if (i == 0) {
            return;
        }
        if (i <= byteBuffer.remaining()) {
            long j2 = this.b + j;
            int limit = byteBuffer.limit();
            try {
                byteBuffer.limit(byteBuffer.position() + i);
                while (i > 0) {
                    synchronized (this.a) {
                        this.a.position(j2);
                        read = this.a.read(byteBuffer);
                    }
                    j2 += read;
                    i -= read;
                }
                return;
            } finally {
                byteBuffer.limit(limit);
            }
        }
        throw new BufferOverflowException();
    }

    @Override // com.pgl.ssdk.o
    public ByteBuffer a(long j, int i) throws IOException {
        if (i >= 0) {
            ByteBuffer allocate = ByteBuffer.allocate(i);
            a(j, i, allocate);
            allocate.flip();
            return allocate;
        }
        throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(i)));
    }

    private static void a(long j, long j2, long j3) {
        if (j < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j)));
        }
        if (j2 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j2)));
        }
        if (j > j3) {
            throw new IndexOutOfBoundsException("offset (" + j + ") > source size (" + j3 + ")");
        }
        long j4 = j + j2;
        if (j4 < j) {
            throw new IndexOutOfBoundsException("offset (" + j + ") + size (" + j2 + ") overflow");
        } else if (j4 <= j3) {
        } else {
            throw new IndexOutOfBoundsException("offset (" + j + ") + size (" + j2 + ") > source size (" + j3 + ")");
        }
    }
}
