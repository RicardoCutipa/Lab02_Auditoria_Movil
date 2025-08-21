package o;

import com.google.protobuf.ByteString;
import java.util.Collection;
import java.util.List;
/* loaded from: classes2.dex */
public interface q14 extends x66 {
    void add(ByteString byteString);

    void add(byte[] bArr);

    boolean addAllByteArray(Collection<byte[]> collection);

    boolean addAllByteString(Collection<? extends ByteString> collection);

    List<byte[]> asByteArrayList();

    @Override // o.x66
    /* synthetic */ List asByteStringList();

    byte[] getByteArray(int i);

    ByteString getByteString(int i);

    Object getRaw(int i);

    List<?> getUnderlyingElements();

    q14 getUnmodifiableView();

    void mergeFrom(q14 q14Var);

    void set(int i, ByteString byteString);

    void set(int i, byte[] bArr);
}
