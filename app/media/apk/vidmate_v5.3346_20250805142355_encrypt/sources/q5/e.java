package q5;

import java.nio.channels.WritableByteChannel;
/* compiled from: BufferedSink.java */
/* loaded from: classes.dex */
public interface e extends v, WritableByteChannel {
    e A(long j6);

    d b();

    @Override // q5.v, java.io.Flushable
    void flush();

    long g(w wVar);

    e j(long j6);

    e q();

    e r(g gVar);

    e write(byte[] bArr);

    e write(byte[] bArr, int i6, int i7);

    e writeByte(int i6);

    e writeInt(int i6);

    e writeShort(int i6);

    e z(String str);
}
