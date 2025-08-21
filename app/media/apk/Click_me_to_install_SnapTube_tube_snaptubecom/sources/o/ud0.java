package o;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;
/* loaded from: classes5.dex */
public interface ud0 extends bi7, ReadableByteChannel {
    qd0 A();

    qd0 buffer();

    int e(qj5 qj5Var);

    boolean exhausted();

    void h(qd0 qd0Var, long j);

    InputStream inputStream();

    long j(ByteString byteString);

    long n(ByteString byteString);

    boolean p(long j, ByteString byteString);

    ud0 peek();

    byte readByte();

    byte[] readByteArray();

    byte[] readByteArray(long j);

    ByteString readByteString();

    ByteString readByteString(long j);

    long readDecimalLong();

    void readFully(byte[] bArr);

    long readHexadecimalUnsignedLong();

    int readInt();

    int readIntLe();

    long readLong();

    long readLongLe();

    short readShort();

    String readString(Charset charset);

    String readUtf8(long j);

    String readUtf8Line();

    String readUtf8LineStrict();

    String readUtf8LineStrict(long j);

    boolean request(long j);

    void require(long j);

    long s0(zc7 zc7Var);

    void skip(long j);
}
