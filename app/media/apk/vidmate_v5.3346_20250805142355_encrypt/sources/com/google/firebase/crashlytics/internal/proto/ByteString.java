package com.google.firebase.crashlytics.internal.proto;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.List;
/* loaded from: classes.dex */
final class ByteString {
    public static final ByteString EMPTY = new ByteString(new byte[0]);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f917a;

    /* renamed from: b  reason: collision with root package name */
    public volatile int f918b;

    /* loaded from: classes.dex */
    public static final class CodedBuilder {
        public ByteString build() {
            throw null;
        }

        public CodedOutputStream getCodedOutput() {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static final class Output extends FilterOutputStream {

        /* renamed from: a  reason: collision with root package name */
        public final ByteArrayOutputStream f919a;

        public Output(ByteArrayOutputStream byteArrayOutputStream) {
            super(byteArrayOutputStream);
            this.f919a = byteArrayOutputStream;
        }

        public ByteString toByteString() {
            return new ByteString(this.f919a.toByteArray());
        }
    }

    public /* synthetic */ ByteString() {
        throw null;
    }

    public ByteString(byte[] bArr) {
        this.f918b = 0;
        this.f917a = bArr;
    }

    public static ByteString copyFrom(byte[] bArr, int i6, int i7) {
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        return new ByteString(bArr2);
    }

    public static ByteString copyFromUtf8(String str) {
        try {
            return new ByteString(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported.", e);
        }
    }

    public static Output newOutput(int i6) {
        return new Output(new ByteArrayOutputStream(i6));
    }

    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(this.f917a).asReadOnlyBuffer();
    }

    public byte byteAt(int i6) {
        return this.f917a[i6];
    }

    public void copyTo(byte[] bArr, int i6) {
        byte[] bArr2 = this.f917a;
        System.arraycopy(bArr2, 0, bArr, i6, bArr2.length);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        byte[] bArr = this.f917a;
        int length = bArr.length;
        byte[] bArr2 = ((ByteString) obj).f917a;
        if (length != bArr2.length) {
            return false;
        }
        for (int i6 = 0; i6 < length; i6++) {
            if (bArr[i6] != bArr2[i6]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i6 = this.f918b;
        if (i6 == 0) {
            byte[] bArr = this.f917a;
            int length = bArr.length;
            for (byte b6 : bArr) {
                length = (length * 31) + b6;
            }
            if (length == 0) {
                i6 = 1;
            } else {
                i6 = length;
            }
            this.f918b = i6;
        }
        return i6;
    }

    public boolean isEmpty() {
        if (this.f917a.length == 0) {
            return true;
        }
        return false;
    }

    public InputStream newInput() {
        return new ByteArrayInputStream(this.f917a);
    }

    public int size() {
        return this.f917a.length;
    }

    public byte[] toByteArray() {
        byte[] bArr = this.f917a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public String toString(String str) {
        return new String(this.f917a, str);
    }

    public String toStringUtf8() {
        try {
            return new String(this.f917a, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    public static Output newOutput() {
        return newOutput(32);
    }

    public void copyTo(byte[] bArr, int i6, int i7, int i8) {
        System.arraycopy(this.f917a, i6, bArr, i7, i8);
    }

    public void copyTo(ByteBuffer byteBuffer) {
        byte[] bArr = this.f917a;
        byteBuffer.put(bArr, 0, bArr.length);
    }

    public static ByteString copyFrom(byte[] bArr) {
        return copyFrom(bArr, 0, bArr.length);
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer, int i6) {
        byte[] bArr = new byte[i6];
        byteBuffer.get(bArr);
        return new ByteString(bArr);
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer) {
        return copyFrom(byteBuffer, byteBuffer.remaining());
    }

    public static ByteString copyFrom(String str, String str2) {
        return new ByteString(str.getBytes(str2));
    }

    public static ByteString copyFrom(List<ByteString> list) {
        if (list.size() == 0) {
            return EMPTY;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        int i6 = 0;
        for (ByteString byteString : list) {
            i6 += byteString.size();
        }
        byte[] bArr = new byte[i6];
        int i7 = 0;
        for (ByteString byteString2 : list) {
            System.arraycopy(byteString2.f917a, 0, bArr, i7, byteString2.size());
            i7 += byteString2.size();
        }
        return new ByteString(bArr);
    }
}
