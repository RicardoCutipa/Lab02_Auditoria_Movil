package com.google.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes2.dex */
public final class s {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final ByteBuffer EMPTY_BYTE_BUFFER;
    public static final com.google.protobuf.f EMPTY_CODED_INPUT_STREAM;
    static final Charset US_ASCII = Charset.forName(C.ASCII_NAME);
    static final Charset UTF_8 = Charset.forName("UTF-8");
    static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");

    /* loaded from: classes2.dex */
    public interface a extends i {
        void addBoolean(boolean z);

        boolean getBoolean(int i);

        @Override // com.google.protobuf.s.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.s.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.s.i
        a mutableCopyWithCapacity(int i);

        @Override // com.google.protobuf.s.i
        /* synthetic */ i mutableCopyWithCapacity(int i);

        boolean setBoolean(int i, boolean z);
    }

    /* loaded from: classes2.dex */
    public interface b extends i {
        void addDouble(double d);

        double getDouble(int i);

        @Override // com.google.protobuf.s.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.s.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.s.i
        b mutableCopyWithCapacity(int i);

        @Override // com.google.protobuf.s.i
        /* synthetic */ i mutableCopyWithCapacity(int i);

        double setDouble(int i, double d);
    }

    /* loaded from: classes2.dex */
    public interface c {
        int getNumber();
    }

    /* loaded from: classes2.dex */
    public interface d {
        c findValueByNumber(int i);
    }

    /* loaded from: classes2.dex */
    public interface e {
        boolean isInRange(int i);
    }

    /* loaded from: classes2.dex */
    public interface f extends i {
        void addFloat(float f);

        float getFloat(int i);

        @Override // com.google.protobuf.s.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.s.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.s.i
        f mutableCopyWithCapacity(int i);

        @Override // com.google.protobuf.s.i
        /* synthetic */ i mutableCopyWithCapacity(int i);

        float setFloat(int i, float f);
    }

    /* loaded from: classes2.dex */
    public interface g extends i {
        void addInt(int i);

        int getInt(int i);

        @Override // com.google.protobuf.s.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.s.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.s.i
        g mutableCopyWithCapacity(int i);

        @Override // com.google.protobuf.s.i
        /* synthetic */ i mutableCopyWithCapacity(int i);

        int setInt(int i, int i2);
    }

    /* loaded from: classes2.dex */
    public interface h extends i {
        void addLong(long j);

        long getLong(int i);

        @Override // com.google.protobuf.s.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.s.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.s.i
        h mutableCopyWithCapacity(int i);

        @Override // com.google.protobuf.s.i
        /* synthetic */ i mutableCopyWithCapacity(int i);

        long setLong(int i, long j);
    }

    /* loaded from: classes2.dex */
    public interface i extends List, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        i mutableCopyWithCapacity(int i);
    }

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_BYTE_BUFFER = ByteBuffer.wrap(bArr);
        EMPTY_CODED_INPUT_STREAM = com.google.protobuf.f.newInstance(bArr);
    }

    private s() {
    }

    public static byte[] byteArrayDefaultValue(String str) {
        return str.getBytes(ISO_8859_1);
    }

    public static ByteBuffer byteBufferDefaultValue(String str) {
        return ByteBuffer.wrap(byteArrayDefaultValue(str));
    }

    public static ByteString bytesDefaultValue(String str) {
        return ByteString.copyFrom(str.getBytes(ISO_8859_1));
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.clear();
        ByteBuffer allocate = ByteBuffer.allocate(duplicate.capacity());
        allocate.put(duplicate);
        allocate.clear();
        return allocate;
    }

    public static boolean equals(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!Arrays.equals(list.get(i2), list2.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public static boolean equalsByteBuffer(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer.capacity() != byteBuffer2.capacity()) {
            return false;
        }
        return ((ByteBuffer) byteBuffer.duplicate().clear()).equals((ByteBuffer) byteBuffer2.duplicate().clear());
    }

    public static <T extends b0> T getDefaultInstance(Class<T> cls) {
        try {
            Method method = cls.getMethod("getDefaultInstance", null);
            return (T) method.invoke(method, null);
        } catch (Exception e2) {
            throw new RuntimeException("Failed to get default instance for " + cls, e2);
        }
    }

    public static int hashBoolean(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int hashCode(List<byte[]> list) {
        int i2 = 1;
        for (byte[] bArr : list) {
            i2 = (i2 * 31) + hashCode(bArr);
        }
        return i2;
    }

    public static int hashCodeByteBuffer(List<ByteBuffer> list) {
        int i2 = 1;
        for (ByteBuffer byteBuffer : list) {
            i2 = (i2 * 31) + hashCodeByteBuffer(byteBuffer);
        }
        return i2;
    }

    public static int hashEnum(c cVar) {
        return cVar.getNumber();
    }

    public static int hashEnumList(List<? extends c> list) {
        int i2 = 1;
        for (c cVar : list) {
            i2 = (i2 * 31) + hashEnum(cVar);
        }
        return i2;
    }

    public static int hashLong(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static boolean isValidUtf8(ByteString byteString) {
        return byteString.isValidUtf8();
    }

    public static Object mergeMessage(Object obj, Object obj2) {
        return ((b0) obj).toBuilder().mergeFrom((b0) obj2).buildPartial();
    }

    public static int partialHash(int i2, byte[] bArr, int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            i2 = (i2 * 31) + bArr[i5];
        }
        return i2;
    }

    public static String stringDefaultValue(String str) {
        return new String(str.getBytes(ISO_8859_1), UTF_8);
    }

    public static byte[] toByteArray(String str) {
        return str.getBytes(UTF_8);
    }

    public static String toStringUtf8(byte[] bArr) {
        return new String(bArr, UTF_8);
    }

    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return Utf8.isValidUtf8(bArr);
    }

    public static boolean equalsByteBuffer(List<ByteBuffer> list, List<ByteBuffer> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!equalsByteBuffer(list.get(i2), list2.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public static int hashCode(byte[] bArr) {
        return hashCode(bArr, 0, bArr.length);
    }

    public static int hashCodeByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int partialHash = partialHash(byteBuffer.capacity(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            if (partialHash == 0) {
                return 1;
            }
            return partialHash;
        }
        int capacity = byteBuffer.capacity() <= 4096 ? byteBuffer.capacity() : 4096;
        byte[] bArr = new byte[capacity];
        ByteBuffer duplicate = byteBuffer.duplicate();
        ByteBuffer byteBuffer2 = (ByteBuffer) duplicate.clear();
        int capacity2 = byteBuffer.capacity();
        while (duplicate.remaining() > 0) {
            int remaining = duplicate.remaining() <= capacity ? duplicate.remaining() : capacity;
            duplicate.get(bArr, 0, remaining);
            capacity2 = partialHash(capacity2, bArr, 0, remaining);
        }
        if (capacity2 == 0) {
            return 1;
        }
        return capacity2;
    }

    public static int hashCode(byte[] bArr, int i2, int i3) {
        int partialHash = partialHash(i3, bArr, i2, i3);
        if (partialHash == 0) {
            return 1;
        }
        return partialHash;
    }
}
