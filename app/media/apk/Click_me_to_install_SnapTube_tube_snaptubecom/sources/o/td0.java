package o;

import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;
/* loaded from: classes5.dex */
public interface td0 extends zc7, WritableByteChannel {
    qd0 A();

    long O(bi7 bi7Var);

    qd0 buffer();

    td0 emit();

    td0 emitCompleteSegments();

    @Override // o.zc7, java.io.Flushable
    void flush();

    td0 p0(ByteString byteString);

    td0 write(byte[] bArr);

    td0 write(byte[] bArr, int i, int i2);

    td0 writeByte(int i);

    td0 writeDecimalLong(long j);

    td0 writeHexadecimalUnsignedLong(long j);

    td0 writeInt(int i);

    td0 writeIntLe(int i);

    td0 writeLongLe(long j);

    td0 writeShort(int i);

    td0 writeString(String str, Charset charset);

    td0 writeUtf8(String str);

    td0 writeUtf8(String str, int i, int i2);
}
