package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.util.zip.Inflater;
/* loaded from: classes3.dex */
public final class InflaterSource implements Source {
    private int bufferBytesHeldByInflater;
    private boolean closed;
    private final Inflater inflater;
    private final BufferedSource source;

    public InflaterSource(Source source, Inflater inflater) {
        this(Okio.buffer(source), inflater);
    }

    private void releaseInflatedBytes() throws IOException {
        int i = this.bufferBytesHeldByInflater;
        if (i == 0) {
            return;
        }
        int remaining = i - this.inflater.getRemaining();
        this.bufferBytesHeldByInflater -= remaining;
        this.source.skip(remaining);
    }

    @Override // com.mbridge.msdk.thrid.okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.inflater.end();
        this.closed = true;
        this.source.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
        releaseInflatedBytes();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
        if (r1.pos != r1.limit) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
        r7.head = r1.pop();
        com.mbridge.msdk.thrid.okio.SegmentPool.recycle(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
        return -1;
     */
    @Override // com.mbridge.msdk.thrid.okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long read(com.mbridge.msdk.thrid.okio.Buffer r7, long r8) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 < 0) goto L79
            boolean r3 = r6.closed
            if (r3 != 0) goto L71
            if (r2 != 0) goto Ld
            return r0
        Ld:
            boolean r0 = r6.refill()
            r1 = 1
            com.mbridge.msdk.thrid.okio.Segment r1 = r7.writableSegment(r1)     // Catch: java.util.zip.DataFormatException -> L38
            int r2 = r1.limit     // Catch: java.util.zip.DataFormatException -> L38
            int r2 = 8192 - r2
            long r2 = (long) r2     // Catch: java.util.zip.DataFormatException -> L38
            long r2 = java.lang.Math.min(r8, r2)     // Catch: java.util.zip.DataFormatException -> L38
            int r3 = (int) r2     // Catch: java.util.zip.DataFormatException -> L38
            java.util.zip.Inflater r2 = r6.inflater     // Catch: java.util.zip.DataFormatException -> L38
            byte[] r4 = r1.data     // Catch: java.util.zip.DataFormatException -> L38
            int r5 = r1.limit     // Catch: java.util.zip.DataFormatException -> L38
            int r2 = r2.inflate(r4, r5, r3)     // Catch: java.util.zip.DataFormatException -> L38
            if (r2 <= 0) goto L3a
            int r8 = r1.limit     // Catch: java.util.zip.DataFormatException -> L38
            int r8 = r8 + r2
            r1.limit = r8     // Catch: java.util.zip.DataFormatException -> L38
            long r8 = r7.size     // Catch: java.util.zip.DataFormatException -> L38
            long r0 = (long) r2     // Catch: java.util.zip.DataFormatException -> L38
            long r8 = r8 + r0
            r7.size = r8     // Catch: java.util.zip.DataFormatException -> L38
            return r0
        L38:
            r7 = move-exception
            goto L6b
        L3a:
            java.util.zip.Inflater r2 = r6.inflater     // Catch: java.util.zip.DataFormatException -> L38
            boolean r2 = r2.finished()     // Catch: java.util.zip.DataFormatException -> L38
            if (r2 != 0) goto L56
            java.util.zip.Inflater r2 = r6.inflater     // Catch: java.util.zip.DataFormatException -> L38
            boolean r2 = r2.needsDictionary()     // Catch: java.util.zip.DataFormatException -> L38
            if (r2 == 0) goto L4b
            goto L56
        L4b:
            if (r0 != 0) goto L4e
            goto Ld
        L4e:
            java.io.EOFException r7 = new java.io.EOFException     // Catch: java.util.zip.DataFormatException -> L38
            java.lang.String r8 = "source exhausted prematurely"
            r7.<init>(r8)     // Catch: java.util.zip.DataFormatException -> L38
            throw r7     // Catch: java.util.zip.DataFormatException -> L38
        L56:
            r6.releaseInflatedBytes()     // Catch: java.util.zip.DataFormatException -> L38
            int r8 = r1.pos     // Catch: java.util.zip.DataFormatException -> L38
            int r9 = r1.limit     // Catch: java.util.zip.DataFormatException -> L38
            if (r8 != r9) goto L68
            com.mbridge.msdk.thrid.okio.Segment r8 = r1.pop()     // Catch: java.util.zip.DataFormatException -> L38
            r7.head = r8     // Catch: java.util.zip.DataFormatException -> L38
            com.mbridge.msdk.thrid.okio.SegmentPool.recycle(r1)     // Catch: java.util.zip.DataFormatException -> L38
        L68:
            r7 = -1
            return r7
        L6b:
            java.io.IOException r8 = new java.io.IOException
            r8.<init>(r7)
            throw r8
        L71:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "closed"
            r7.<init>(r8)
            throw r7
        L79:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "byteCount < 0: "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okio.InflaterSource.read(com.mbridge.msdk.thrid.okio.Buffer, long):long");
    }

    public final boolean refill() throws IOException {
        if (!this.inflater.needsInput()) {
            return false;
        }
        releaseInflatedBytes();
        if (this.inflater.getRemaining() == 0) {
            if (this.source.exhausted()) {
                return true;
            }
            Segment segment = this.source.buffer().head;
            int i = segment.limit;
            int i2 = segment.pos;
            int i3 = i - i2;
            this.bufferBytesHeldByInflater = i3;
            this.inflater.setInput(segment.data, i2, i3);
            return false;
        }
        throw new IllegalStateException("?");
    }

    @Override // com.mbridge.msdk.thrid.okio.Source
    public Timeout timeout() {
        return this.source.timeout();
    }

    public InflaterSource(BufferedSource bufferedSource, Inflater inflater) {
        if (bufferedSource == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater != null) {
            this.source = bufferedSource;
            this.inflater = inflater;
            return;
        }
        throw new IllegalArgumentException("inflater == null");
    }
}
