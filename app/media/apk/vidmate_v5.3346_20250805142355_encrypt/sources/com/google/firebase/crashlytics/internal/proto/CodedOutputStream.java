package com.google.firebase.crashlytics.internal.proto;

import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
/* loaded from: classes.dex */
public final class CodedOutputStream implements Flushable {
    public static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final int LITTLE_ENDIAN_32_SIZE = 4;
    public static final int LITTLE_ENDIAN_64_SIZE = 8;

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f924a;

    /* renamed from: b  reason: collision with root package name */
    public final int f925b;

    /* renamed from: c  reason: collision with root package name */
    public int f926c;

    /* renamed from: d  reason: collision with root package name */
    public final OutputStream f927d;

    /* loaded from: classes.dex */
    public static class OutOfSpaceException extends IOException {
        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public CodedOutputStream(byte[] bArr, int i6, int i7) {
        this.f927d = null;
        this.f924a = bArr;
        this.f926c = i6;
        this.f925b = i6 + i7;
    }

    public static int computeBoolSize(int i6, boolean z5) {
        return computeBoolSizeNoTag(z5) + computeTagSize(i6);
    }

    public static int computeBoolSizeNoTag(boolean z5) {
        return 1;
    }

    public static int computeBytesSize(int i6, ByteString byteString) {
        return computeBytesSizeNoTag(byteString) + computeTagSize(i6);
    }

    public static int computeBytesSizeNoTag(ByteString byteString) {
        return computeRawVarint32Size(byteString.size()) + byteString.size();
    }

    public static int computeDoubleSize(int i6, double d2) {
        return computeDoubleSizeNoTag(d2) + computeTagSize(i6);
    }

    public static int computeDoubleSizeNoTag(double d2) {
        return 8;
    }

    public static int computeEnumSize(int i6, int i7) {
        return computeEnumSizeNoTag(i7) + computeTagSize(i6);
    }

    public static int computeEnumSizeNoTag(int i6) {
        return computeInt32SizeNoTag(i6);
    }

    public static int computeFixed32Size(int i6, int i7) {
        return computeFixed32SizeNoTag(i7) + computeTagSize(i6);
    }

    public static int computeFixed32SizeNoTag(int i6) {
        return 4;
    }

    public static int computeFixed64Size(int i6, long j6) {
        return computeFixed64SizeNoTag(j6) + computeTagSize(i6);
    }

    public static int computeFixed64SizeNoTag(long j6) {
        return 8;
    }

    public static int computeFloatSize(int i6, float f6) {
        return computeFloatSizeNoTag(f6) + computeTagSize(i6);
    }

    public static int computeFloatSizeNoTag(float f6) {
        return 4;
    }

    public static int computeInt32Size(int i6, int i7) {
        return computeInt32SizeNoTag(i7) + computeTagSize(i6);
    }

    public static int computeInt32SizeNoTag(int i6) {
        if (i6 >= 0) {
            return computeRawVarint32Size(i6);
        }
        return 10;
    }

    public static int computeInt64Size(int i6, long j6) {
        return computeInt64SizeNoTag(j6) + computeTagSize(i6);
    }

    public static int computeInt64SizeNoTag(long j6) {
        return computeRawVarint64Size(j6);
    }

    public static int computeRawMessageSetExtensionSize(int i6, ByteString byteString) {
        int computeUInt32Size = computeUInt32Size(2, i6);
        return computeBytesSize(3, byteString) + computeUInt32Size + (computeTagSize(1) * 2);
    }

    public static int computeRawVarint32Size(int i6) {
        if ((i6 & (-128)) == 0) {
            return 1;
        }
        if ((i6 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i6) == 0) {
            return 3;
        }
        return (i6 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int computeRawVarint64Size(long j6) {
        if (((-128) & j6) == 0) {
            return 1;
        }
        if (((-16384) & j6) == 0) {
            return 2;
        }
        if (((-2097152) & j6) == 0) {
            return 3;
        }
        if (((-268435456) & j6) == 0) {
            return 4;
        }
        if (((-34359738368L) & j6) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j6) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j6) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j6) == 0) {
            return 8;
        }
        return (j6 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int computeSFixed32Size(int i6, int i7) {
        return computeSFixed32SizeNoTag(i7) + computeTagSize(i6);
    }

    public static int computeSFixed32SizeNoTag(int i6) {
        return 4;
    }

    public static int computeSFixed64Size(int i6, long j6) {
        return computeSFixed64SizeNoTag(j6) + computeTagSize(i6);
    }

    public static int computeSFixed64SizeNoTag(long j6) {
        return 8;
    }

    public static int computeSInt32Size(int i6, int i7) {
        return computeSInt32SizeNoTag(i7) + computeTagSize(i6);
    }

    public static int computeSInt32SizeNoTag(int i6) {
        return computeRawVarint32Size(encodeZigZag32(i6));
    }

    public static int computeSInt64Size(int i6, long j6) {
        return computeSInt64SizeNoTag(j6) + computeTagSize(i6);
    }

    public static int computeSInt64SizeNoTag(long j6) {
        return computeRawVarint64Size(encodeZigZag64(j6));
    }

    public static int computeStringSize(int i6, String str) {
        return computeStringSizeNoTag(str) + computeTagSize(i6);
    }

    public static int computeStringSizeNoTag(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return computeRawVarint32Size(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported.", e);
        }
    }

    public static int computeTagSize(int i6) {
        return computeRawVarint32Size((i6 << 3) | 0);
    }

    public static int computeUInt32Size(int i6, int i7) {
        return computeUInt32SizeNoTag(i7) + computeTagSize(i6);
    }

    public static int computeUInt32SizeNoTag(int i6) {
        return computeRawVarint32Size(i6);
    }

    public static int computeUInt64Size(int i6, long j6) {
        return computeUInt64SizeNoTag(j6) + computeTagSize(i6);
    }

    public static int computeUInt64SizeNoTag(long j6) {
        return computeRawVarint64Size(j6);
    }

    public static int encodeZigZag32(int i6) {
        return (i6 >> 31) ^ (i6 << 1);
    }

    public static long encodeZigZag64(long j6) {
        return (j6 >> 63) ^ (j6 << 1);
    }

    public static CodedOutputStream newInstance(OutputStream outputStream) {
        return newInstance(outputStream, DEFAULT_BUFFER_SIZE);
    }

    public final void a() {
        OutputStream outputStream = this.f927d;
        if (outputStream != null) {
            outputStream.write(this.f924a, 0, this.f926c);
            this.f926c = 0;
            return;
        }
        throw new OutOfSpaceException();
    }

    public void checkNoSpaceLeft() {
        if (spaceLeft() == 0) {
            return;
        }
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f927d != null) {
            a();
        }
    }

    public int spaceLeft() {
        if (this.f927d == null) {
            return this.f925b - this.f926c;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    public void writeBool(int i6, boolean z5) {
        writeTag(i6, 0);
        writeBoolNoTag(z5);
    }

    public void writeBoolNoTag(boolean z5) {
        writeRawByte(z5 ? 1 : 0);
    }

    public void writeBytes(int i6, ByteString byteString) {
        writeTag(i6, 2);
        writeBytesNoTag(byteString);
    }

    public void writeBytesNoTag(ByteString byteString) {
        writeRawVarint32(byteString.size());
        writeRawBytes(byteString);
    }

    public void writeDouble(int i6, double d2) {
        writeTag(i6, 1);
        writeDoubleNoTag(d2);
    }

    public void writeDoubleNoTag(double d2) {
        writeRawLittleEndian64(Double.doubleToRawLongBits(d2));
    }

    public void writeEnum(int i6, int i7) {
        writeTag(i6, 0);
        writeEnumNoTag(i7);
    }

    public void writeEnumNoTag(int i6) {
        writeInt32NoTag(i6);
    }

    public void writeFixed32(int i6, int i7) {
        writeTag(i6, 5);
        writeFixed32NoTag(i7);
    }

    public void writeFixed32NoTag(int i6) {
        writeRawLittleEndian32(i6);
    }

    public void writeFixed64(int i6, long j6) {
        writeTag(i6, 1);
        writeFixed64NoTag(j6);
    }

    public void writeFixed64NoTag(long j6) {
        writeRawLittleEndian64(j6);
    }

    public void writeFloat(int i6, float f6) {
        writeTag(i6, 5);
        writeFloatNoTag(f6);
    }

    public void writeFloatNoTag(float f6) {
        writeRawLittleEndian32(Float.floatToRawIntBits(f6));
    }

    public void writeInt32(int i6, int i7) {
        writeTag(i6, 0);
        writeInt32NoTag(i7);
    }

    public void writeInt32NoTag(int i6) {
        if (i6 >= 0) {
            writeRawVarint32(i6);
        } else {
            writeRawVarint64(i6);
        }
    }

    public void writeInt64(int i6, long j6) {
        writeTag(i6, 0);
        writeInt64NoTag(j6);
    }

    public void writeInt64NoTag(long j6) {
        writeRawVarint64(j6);
    }

    public void writeRawByte(byte b6) {
        if (this.f926c == this.f925b) {
            a();
        }
        byte[] bArr = this.f924a;
        int i6 = this.f926c;
        this.f926c = i6 + 1;
        bArr[i6] = b6;
    }

    public void writeRawBytes(ByteString byteString) {
        writeRawBytes(byteString, 0, byteString.size());
    }

    public void writeRawLittleEndian32(int i6) {
        writeRawByte(i6 & 255);
        writeRawByte((i6 >> 8) & 255);
        writeRawByte((i6 >> 16) & 255);
        writeRawByte((i6 >> 24) & 255);
    }

    public void writeRawLittleEndian64(long j6) {
        writeRawByte(((int) j6) & 255);
        writeRawByte(((int) (j6 >> 8)) & 255);
        writeRawByte(((int) (j6 >> 16)) & 255);
        writeRawByte(((int) (j6 >> 24)) & 255);
        writeRawByte(((int) (j6 >> 32)) & 255);
        writeRawByte(((int) (j6 >> 40)) & 255);
        writeRawByte(((int) (j6 >> 48)) & 255);
        writeRawByte(((int) (j6 >> 56)) & 255);
    }

    public void writeRawMessageSetExtension(int i6, ByteString byteString) {
        writeTag(1, 3);
        writeUInt32(2, i6);
        writeBytes(3, byteString);
        writeTag(1, 4);
    }

    public void writeRawVarint32(int i6) {
        while ((i6 & (-128)) != 0) {
            writeRawByte((i6 & 127) | 128);
            i6 >>>= 7;
        }
        writeRawByte(i6);
    }

    public void writeRawVarint64(long j6) {
        while (((-128) & j6) != 0) {
            writeRawByte((((int) j6) & 127) | 128);
            j6 >>>= 7;
        }
        writeRawByte((int) j6);
    }

    public void writeSFixed32(int i6, int i7) {
        writeTag(i6, 5);
        writeSFixed32NoTag(i7);
    }

    public void writeSFixed32NoTag(int i6) {
        writeRawLittleEndian32(i6);
    }

    public void writeSFixed64(int i6, long j6) {
        writeTag(i6, 1);
        writeSFixed64NoTag(j6);
    }

    public void writeSFixed64NoTag(long j6) {
        writeRawLittleEndian64(j6);
    }

    public void writeSInt32(int i6, int i7) {
        writeTag(i6, 0);
        writeSInt32NoTag(i7);
    }

    public void writeSInt32NoTag(int i6) {
        writeRawVarint32(encodeZigZag32(i6));
    }

    public void writeSInt64(int i6, long j6) {
        writeTag(i6, 0);
        writeSInt64NoTag(j6);
    }

    public void writeSInt64NoTag(long j6) {
        writeRawVarint64(encodeZigZag64(j6));
    }

    public void writeString(int i6, String str) {
        writeTag(i6, 2);
        writeStringNoTag(str);
    }

    public void writeStringNoTag(String str) {
        byte[] bytes = str.getBytes("UTF-8");
        writeRawVarint32(bytes.length);
        writeRawBytes(bytes);
    }

    public void writeTag(int i6, int i7) {
        writeRawVarint32((i6 << 3) | i7);
    }

    public void writeUInt32(int i6, int i7) {
        writeTag(i6, 0);
        writeUInt32NoTag(i7);
    }

    public void writeUInt32NoTag(int i6) {
        writeRawVarint32(i6);
    }

    public void writeUInt64(int i6, long j6) {
        writeTag(i6, 0);
        writeUInt64NoTag(j6);
    }

    public void writeUInt64NoTag(long j6) {
        writeRawVarint64(j6);
    }

    public static CodedOutputStream newInstance(OutputStream outputStream, int i6) {
        return new CodedOutputStream(outputStream, new byte[i6]);
    }

    public void writeRawBytes(byte[] bArr) {
        writeRawBytes(bArr, 0, bArr.length);
    }

    public static CodedOutputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public void writeRawBytes(byte[] bArr, int i6, int i7) {
        int i8 = this.f925b;
        int i9 = this.f926c;
        if (i8 - i9 >= i7) {
            System.arraycopy(bArr, i6, this.f924a, i9, i7);
            this.f926c += i7;
            return;
        }
        int i10 = i8 - i9;
        System.arraycopy(bArr, i6, this.f924a, i9, i10);
        int i11 = i6 + i10;
        int i12 = i7 - i10;
        this.f926c = this.f925b;
        a();
        if (i12 <= this.f925b) {
            System.arraycopy(bArr, i11, this.f924a, 0, i12);
            this.f926c = i12;
            return;
        }
        this.f927d.write(bArr, i11, i12);
    }

    public static CodedOutputStream newInstance(byte[] bArr, int i6, int i7) {
        return new CodedOutputStream(bArr, i6, i7);
    }

    public void writeRawByte(int i6) {
        writeRawByte((byte) i6);
    }

    public CodedOutputStream(OutputStream outputStream, byte[] bArr) {
        this.f927d = outputStream;
        this.f924a = bArr;
        this.f926c = 0;
        this.f925b = bArr.length;
    }

    public void writeRawBytes(ByteString byteString, int i6, int i7) {
        int i8 = this.f925b;
        int i9 = this.f926c;
        if (i8 - i9 >= i7) {
            byteString.copyTo(this.f924a, i6, i9, i7);
            this.f926c += i7;
            return;
        }
        int i10 = i8 - i9;
        byteString.copyTo(this.f924a, i6, i9, i10);
        int i11 = i6 + i10;
        int i12 = i7 - i10;
        this.f926c = this.f925b;
        a();
        if (i12 <= this.f925b) {
            byteString.copyTo(this.f924a, i11, 0, i12);
            this.f926c = i12;
            return;
        }
        InputStream newInput = byteString.newInput();
        long j6 = i11;
        if (j6 != newInput.skip(j6)) {
            throw new IllegalStateException("Skip failed.");
        }
        while (i12 > 0) {
            int min = Math.min(i12, this.f925b);
            int read = newInput.read(this.f924a, 0, min);
            if (read == min) {
                this.f927d.write(this.f924a, 0, read);
                i12 -= read;
            } else {
                throw new IllegalStateException("Read failed.");
            }
        }
    }
}
