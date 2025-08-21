package com.github.luben.zstd;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
/* loaded from: classes2.dex */
public abstract class BaseZstdBufferDecompressingStreamNoFinalizer implements Closeable {
    private int consumed;
    private int produced;
    protected ByteBuffer source;
    protected long stream;
    protected boolean closed = false;
    private boolean finishedFrame = false;
    private boolean streamEnd = false;

    public BaseZstdBufferDecompressingStreamNoFinalizer(ByteBuffer byteBuffer) {
        this.source = byteBuffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.closed) {
            try {
                freeDStream(this.stream);
            } finally {
                this.closed = true;
                this.source = null;
            }
        }
    }

    public abstract long createDStream();

    public abstract long decompressStream(long j, ByteBuffer byteBuffer, int i, int i2, ByteBuffer byteBuffer2, int i3, int i4);

    public abstract long freeDStream(long j);

    public boolean hasRemaining() {
        if (!this.streamEnd && (this.source.hasRemaining() || !this.finishedFrame)) {
            return true;
        }
        return false;
    }

    public abstract long initDStream(long j);

    public abstract int read(ByteBuffer byteBuffer) throws IOException;

    public int readInternal(ByteBuffer byteBuffer, boolean z) throws IOException {
        if (!this.closed) {
            boolean z2 = false;
            if (this.streamEnd) {
                return 0;
            }
            long j = this.stream;
            int position = byteBuffer.position();
            int remaining = byteBuffer.remaining();
            ByteBuffer byteBuffer2 = this.source;
            long decompressStream = decompressStream(j, byteBuffer, position, remaining, byteBuffer2, byteBuffer2.position(), this.source.remaining());
            if (!Zstd.isError(decompressStream)) {
                ByteBuffer byteBuffer3 = this.source;
                byteBuffer3.position(byteBuffer3.position() + this.consumed);
                byteBuffer.position(byteBuffer.position() + this.produced);
                if (!this.source.hasRemaining()) {
                    ByteBuffer refill = refill(this.source);
                    this.source = refill;
                    if (!z && refill.isDirect()) {
                        throw new IllegalArgumentException("Source buffer should be a non-direct buffer");
                    }
                    if (z && !this.source.isDirect()) {
                        throw new IllegalArgumentException("Source buffer should be a direct buffer");
                    }
                }
                if (decompressStream == 0) {
                    z2 = true;
                }
                this.finishedFrame = z2;
                if (z2) {
                    this.streamEnd = !this.source.hasRemaining();
                }
                return this.produced;
            }
            throw new ZstdIOException(decompressStream);
        }
        throw new IOException("Stream closed");
    }

    public ByteBuffer refill(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    public BaseZstdBufferDecompressingStreamNoFinalizer setDict(byte[] bArr) throws IOException {
        long loadDictDecompress = Zstd.loadDictDecompress(this.stream, bArr, bArr.length);
        if (Zstd.isError(loadDictDecompress)) {
            throw new ZstdIOException(loadDictDecompress);
        }
        return this;
    }

    public BaseZstdBufferDecompressingStreamNoFinalizer setLongMax(int i) throws IOException {
        long decompressionLongMax = Zstd.setDecompressionLongMax(this.stream, i);
        if (!Zstd.isError(decompressionLongMax)) {
            return this;
        }
        throw new ZstdIOException(decompressionLongMax);
    }

    public BaseZstdBufferDecompressingStreamNoFinalizer setDict(ZstdDictDecompress zstdDictDecompress) throws IOException {
        zstdDictDecompress.acquireSharedLock();
        try {
            long loadFastDictDecompress = Zstd.loadFastDictDecompress(this.stream, zstdDictDecompress);
            if (Zstd.isError(loadFastDictDecompress)) {
                throw new ZstdIOException(loadFastDictDecompress);
            }
            return this;
        } finally {
            zstdDictDecompress.releaseSharedLock();
        }
    }
}
