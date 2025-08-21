package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.nio.ByteBuffer;
/* loaded from: classes2.dex */
public class ZstdDirectBufferCompressingStreamNoFinalizer implements Closeable, Flushable {
    private int level;
    private final long stream;
    private ByteBuffer target;
    private int consumed = 0;
    private int produced = 0;
    private boolean closed = false;
    private boolean initialized = false;
    private byte[] dict = null;
    private ZstdDictCompress fastDict = null;

    static {
        Native.load();
    }

    public ZstdDirectBufferCompressingStreamNoFinalizer(ByteBuffer byteBuffer, int i) throws IOException {
        this.level = Zstd.defaultCompressionLevel();
        if (byteBuffer.isDirect()) {
            this.target = byteBuffer;
            this.level = i;
            this.stream = createCStream();
            return;
        }
        throw new IllegalArgumentException("Target buffer should be a direct buffer");
    }

    private native long compressDirectByteBuffer(long j, ByteBuffer byteBuffer, int i, int i2, ByteBuffer byteBuffer2, int i3, int i4);

    private static native long createCStream();

    private native long endStream(long j, ByteBuffer byteBuffer, int i, int i2);

    private native long flushStream(long j, ByteBuffer byteBuffer, int i, int i2);

    private static native long freeCStream(long j);

    private native long initCStream(long j, int i);

    private native long initCStreamWithDict(long j, byte[] bArr, int i, int i2);

    private native long initCStreamWithFastDict(long j, ZstdDictCompress zstdDictCompress);

    private static native long recommendedCOutSize();

    public static int recommendedOutputBufferSize() {
        return (int) recommendedCOutSize();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i;
        if (!this.closed) {
            try {
                if (this.initialized) {
                    do {
                        long j = this.stream;
                        ByteBuffer byteBuffer = this.target;
                        long endStream = endStream(j, byteBuffer, byteBuffer.position(), this.target.remaining());
                        if (!Zstd.isError(endStream)) {
                            ByteBuffer byteBuffer2 = this.target;
                            byteBuffer2.position(byteBuffer2.position() + this.produced);
                            ByteBuffer flushBuffer = flushBuffer(this.target);
                            this.target = flushBuffer;
                            if (flushBuffer.isDirect()) {
                                i = (endStream > 0L ? 1 : (endStream == 0L ? 0 : -1));
                                if (i > 0 && !this.target.hasRemaining()) {
                                    throw new IOException("The target buffer has no more space, even after flushing, and there are still bytes to compress");
                                }
                            } else {
                                throw new IllegalArgumentException("Target buffer should be a direct buffer");
                            }
                        } else {
                            throw new ZstdIOException(endStream);
                        }
                    } while (i > 0);
                }
            } finally {
                freeCStream(this.stream);
                this.closed = true;
                this.initialized = false;
                this.target = null;
            }
        }
    }

    public void compress(ByteBuffer byteBuffer) throws IOException {
        long initCStream;
        if (byteBuffer.isDirect()) {
            if (!this.closed) {
                if (!this.initialized) {
                    ZstdDictCompress zstdDictCompress = this.fastDict;
                    if (zstdDictCompress != null) {
                        zstdDictCompress.acquireSharedLock();
                        try {
                            initCStream = initCStreamWithFastDict(this.stream, zstdDictCompress);
                        } finally {
                            zstdDictCompress.releaseSharedLock();
                        }
                    } else {
                        byte[] bArr = this.dict;
                        if (bArr != null) {
                            initCStream = initCStreamWithDict(this.stream, bArr, bArr.length, this.level);
                        } else {
                            initCStream = initCStream(this.stream, this.level);
                        }
                    }
                    if (!Zstd.isError(initCStream)) {
                        this.initialized = true;
                    } else {
                        throw new ZstdIOException(initCStream);
                    }
                }
                while (byteBuffer.hasRemaining()) {
                    if (!this.target.hasRemaining()) {
                        ByteBuffer flushBuffer = flushBuffer(this.target);
                        this.target = flushBuffer;
                        if (flushBuffer.isDirect()) {
                            if (!this.target.hasRemaining()) {
                                throw new IOException("The target buffer has no more space, even after flushing, and there are still bytes to compress");
                            }
                        } else {
                            throw new IllegalArgumentException("Target buffer should be a direct buffer");
                        }
                    }
                    long j = this.stream;
                    ByteBuffer byteBuffer2 = this.target;
                    long compressDirectByteBuffer = compressDirectByteBuffer(j, byteBuffer2, byteBuffer2.position(), this.target.remaining(), byteBuffer, byteBuffer.position(), byteBuffer.remaining());
                    if (!Zstd.isError(compressDirectByteBuffer)) {
                        ByteBuffer byteBuffer3 = this.target;
                        byteBuffer3.position(byteBuffer3.position() + this.produced);
                        byteBuffer.position(byteBuffer.position() + this.consumed);
                    } else {
                        throw new ZstdIOException(compressDirectByteBuffer);
                    }
                }
                return;
            }
            throw new IOException("Stream closed");
        }
        throw new IllegalArgumentException("Source buffer should be a direct buffer");
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        int i;
        if (!this.closed) {
            if (this.initialized) {
                do {
                    long j = this.stream;
                    ByteBuffer byteBuffer = this.target;
                    long flushStream = flushStream(j, byteBuffer, byteBuffer.position(), this.target.remaining());
                    if (!Zstd.isError(flushStream)) {
                        ByteBuffer byteBuffer2 = this.target;
                        byteBuffer2.position(byteBuffer2.position() + this.produced);
                        ByteBuffer flushBuffer = flushBuffer(this.target);
                        this.target = flushBuffer;
                        if (flushBuffer.isDirect()) {
                            i = (flushStream > 0L ? 1 : (flushStream == 0L ? 0 : -1));
                            if (i > 0 && !this.target.hasRemaining()) {
                                throw new IOException("The target buffer has no more space, even after flushing, and there are still bytes to compress");
                            }
                        } else {
                            throw new IllegalArgumentException("Target buffer should be a direct buffer");
                        }
                    } else {
                        throw new ZstdIOException(flushStream);
                    }
                } while (i > 0);
                return;
            }
            return;
        }
        throw new IOException("Already closed");
    }

    public ByteBuffer flushBuffer(ByteBuffer byteBuffer) throws IOException {
        return byteBuffer;
    }

    public ZstdDirectBufferCompressingStreamNoFinalizer setDict(byte[] bArr) {
        if (!this.initialized) {
            this.dict = bArr;
            this.fastDict = null;
            return this;
        }
        throw new IllegalStateException("Change of parameter on initialized stream");
    }

    public ZstdDirectBufferCompressingStreamNoFinalizer setDict(ZstdDictCompress zstdDictCompress) {
        if (!this.initialized) {
            this.dict = null;
            this.fastDict = zstdDictCompress;
            return this;
        }
        throw new IllegalStateException("Change of parameter on initialized stream");
    }
}
