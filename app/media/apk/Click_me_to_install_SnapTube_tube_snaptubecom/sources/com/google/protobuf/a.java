package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.google.protobuf.b0;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import o.im5;
import o.q14;
import o.s36;
/* loaded from: classes2.dex */
public abstract class a implements b0 {
    protected int memoizedHashCode = 0;

    /* renamed from: com.google.protobuf.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC0276a implements b0.a {
        @Deprecated
        public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
            addAll((Iterable) iterable, (List) collection);
        }

        private static <T> void addAllCheckingNulls(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t : iterable) {
                if (t == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t);
            }
        }

        private String getReadingExceptionMessage(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        public static UninitializedMessageException newUninitializedMessageException(b0 b0Var) {
            return new UninitializedMessageException(b0Var);
        }

        @Override // com.google.protobuf.b0.a
        public abstract /* synthetic */ b0 build();

        @Override // com.google.protobuf.b0.a
        public abstract /* synthetic */ b0 buildPartial();

        @Override // com.google.protobuf.b0.a
        public abstract /* synthetic */ b0.a clear();

        @Override // 
        /* renamed from: clone */
        public abstract AbstractC0276a mo46clone();

        @Override // com.google.protobuf.b0.a, o.kr4
        public abstract /* synthetic */ b0 getDefaultInstanceForType();

        public abstract AbstractC0276a internalMergeFrom(a aVar);

        @Override // com.google.protobuf.b0.a, o.kr4
        public abstract /* synthetic */ boolean isInitialized();

        @Override // com.google.protobuf.b0.a
        public boolean mergeDelimitedFrom(InputStream inputStream, l lVar) throws IOException {
            int read = inputStream.read();
            if (read == -1) {
                return false;
            }
            mergeFrom((InputStream) new C0277a(inputStream, f.readRawVarint32(read, inputStream)), lVar);
            return true;
        }

        @Override // com.google.protobuf.b0.a
        public abstract AbstractC0276a mergeFrom(f fVar, l lVar) throws IOException;

        public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
            s.checkNotNull(iterable);
            if (iterable instanceof q14) {
                List<?> underlyingElements = ((q14) iterable).getUnderlyingElements();
                q14 q14Var = (q14) list;
                int size = list.size();
                for (Object obj : underlyingElements) {
                    if (obj == null) {
                        String str = "Element at index " + (q14Var.size() - size) + " is null.";
                        for (int size2 = q14Var.size() - 1; size2 >= size; size2--) {
                            q14Var.remove(size2);
                        }
                        throw new NullPointerException(str);
                    } else if (obj instanceof ByteString) {
                        q14Var.add((ByteString) obj);
                    } else {
                        q14Var.add((q14) ((String) obj));
                    }
                }
            } else if (iterable instanceof s36) {
                list.addAll((Collection) iterable);
            } else {
                addAllCheckingNulls(iterable, list);
            }
        }

        /* renamed from: com.google.protobuf.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0277a extends FilterInputStream {
            private int limit;

            public C0277a(InputStream inputStream, int i) {
                super(inputStream);
                this.limit = i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.limit);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.limit <= 0) {
                    return -1;
                }
                int read = super.read();
                if (read >= 0) {
                    this.limit--;
                }
                return read;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j) throws IOException {
                int skip = (int) super.skip(Math.min(j, this.limit));
                if (skip >= 0) {
                    this.limit -= skip;
                }
                return skip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                int i3 = this.limit;
                if (i3 <= 0) {
                    return -1;
                }
                int read = super.read(bArr, i, Math.min(i2, i3));
                if (read >= 0) {
                    this.limit -= read;
                }
                return read;
            }
        }

        @Override // com.google.protobuf.b0.a
        public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
            return mergeDelimitedFrom(inputStream, l.getEmptyRegistry());
        }

        @Override // com.google.protobuf.b0.a
        public AbstractC0276a mergeFrom(f fVar) throws IOException {
            return mergeFrom(fVar, l.getEmptyRegistry());
        }

        @Override // com.google.protobuf.b0.a
        public AbstractC0276a mergeFrom(ByteString byteString) throws InvalidProtocolBufferException {
            try {
                f newCodedInput = byteString.newCodedInput();
                mergeFrom(newCodedInput);
                newCodedInput.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        @Override // com.google.protobuf.b0.a
        public AbstractC0276a mergeFrom(ByteString byteString, l lVar) throws InvalidProtocolBufferException {
            try {
                f newCodedInput = byteString.newCodedInput();
                mergeFrom(newCodedInput, lVar);
                newCodedInput.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        @Override // com.google.protobuf.b0.a
        public AbstractC0276a mergeFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return mergeFrom(bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.b0.a
        public AbstractC0276a mergeFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            try {
                f newInstance = f.newInstance(bArr, i, i2);
                mergeFrom(newInstance);
                newInstance.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        @Override // com.google.protobuf.b0.a
        public AbstractC0276a mergeFrom(byte[] bArr, l lVar) throws InvalidProtocolBufferException {
            return mergeFrom(bArr, 0, bArr.length, lVar);
        }

        @Override // com.google.protobuf.b0.a
        public AbstractC0276a mergeFrom(byte[] bArr, int i, int i2, l lVar) throws InvalidProtocolBufferException {
            try {
                f newInstance = f.newInstance(bArr, i, i2);
                mergeFrom(newInstance, lVar);
                newInstance.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        @Override // com.google.protobuf.b0.a
        public AbstractC0276a mergeFrom(InputStream inputStream) throws IOException {
            f newInstance = f.newInstance(inputStream);
            mergeFrom(newInstance);
            newInstance.checkLastTagWas(0);
            return this;
        }

        @Override // com.google.protobuf.b0.a
        public AbstractC0276a mergeFrom(InputStream inputStream, l lVar) throws IOException {
            f newInstance = f.newInstance(inputStream);
            mergeFrom(newInstance, lVar);
            newInstance.checkLastTagWas(0);
            return this;
        }

        @Override // com.google.protobuf.b0.a
        public AbstractC0276a mergeFrom(b0 b0Var) {
            if (getDefaultInstanceForType().getClass().isInstance(b0Var)) {
                return internalMergeFrom((a) b0Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        AbstractC0276a.addAll((Iterable) iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(ByteString byteString) throws IllegalArgumentException {
        if (byteString.isValidUtf8()) {
            return;
        }
        throw new IllegalArgumentException("Byte string is not UTF-8.");
    }

    private String getSerializingExceptionMessage(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    @Override // com.google.protobuf.b0, o.kr4
    public abstract /* synthetic */ b0 getDefaultInstanceForType();

    public int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.b0
    public abstract /* synthetic */ im5 getParserForType();

    @Override // com.google.protobuf.b0
    public abstract /* synthetic */ int getSerializedSize();

    public int getSerializedSize(i0 i0Var) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize == -1) {
            int serializedSize = i0Var.getSerializedSize(this);
            setMemoizedSerializedSize(serializedSize);
            return serializedSize;
        }
        return memoizedSerializedSize;
    }

    @Override // com.google.protobuf.b0, o.kr4
    public abstract /* synthetic */ boolean isInitialized();

    @Override // com.google.protobuf.b0
    public abstract /* synthetic */ b0.a newBuilderForType();

    public UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    public void setMemoizedSerializedSize(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.b0
    public abstract /* synthetic */ b0.a toBuilder();

    @Override // com.google.protobuf.b0
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream newInstance = CodedOutputStream.newInstance(bArr);
            writeTo(newInstance);
            newInstance.checkNoSpaceLeft();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e);
        }
    }

    @Override // com.google.protobuf.b0
    public ByteString toByteString() {
        try {
            ByteString.g newCodedBuilder = ByteString.newCodedBuilder(getSerializedSize());
            writeTo(newCodedBuilder.getCodedOutput());
            return newCodedBuilder.build();
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e);
        }
    }

    @Override // com.google.protobuf.b0
    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        CodedOutputStream newInstance = CodedOutputStream.newInstance(outputStream, CodedOutputStream.computePreferredBufferSize(CodedOutputStream.computeUInt32SizeNoTag(serializedSize) + serializedSize));
        newInstance.writeUInt32NoTag(serializedSize);
        writeTo(newInstance);
        newInstance.flush();
    }

    @Override // com.google.protobuf.b0
    public abstract /* synthetic */ void writeTo(CodedOutputStream codedOutputStream) throws IOException;

    @Override // com.google.protobuf.b0
    public void writeTo(OutputStream outputStream) throws IOException {
        CodedOutputStream newInstance = CodedOutputStream.newInstance(outputStream, CodedOutputStream.computePreferredBufferSize(getSerializedSize()));
        writeTo(newInstance);
        newInstance.flush();
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        AbstractC0276a.addAll((Iterable) iterable, (List) list);
    }
}
