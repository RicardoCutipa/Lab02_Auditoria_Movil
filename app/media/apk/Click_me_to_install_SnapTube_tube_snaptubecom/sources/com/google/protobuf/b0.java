package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import o.im5;
import o.kr4;
/* loaded from: classes2.dex */
public interface b0 extends kr4 {

    /* loaded from: classes2.dex */
    public interface a extends kr4, Cloneable {
        b0 build();

        b0 buildPartial();

        a clear();

        a clone();

        @Override // o.kr4
        /* synthetic */ b0 getDefaultInstanceForType();

        @Override // o.kr4
        /* synthetic */ boolean isInitialized();

        boolean mergeDelimitedFrom(InputStream inputStream) throws IOException;

        boolean mergeDelimitedFrom(InputStream inputStream, l lVar) throws IOException;

        a mergeFrom(ByteString byteString) throws InvalidProtocolBufferException;

        a mergeFrom(ByteString byteString, l lVar) throws InvalidProtocolBufferException;

        a mergeFrom(b0 b0Var);

        a mergeFrom(f fVar) throws IOException;

        a mergeFrom(f fVar, l lVar) throws IOException;

        a mergeFrom(InputStream inputStream) throws IOException;

        a mergeFrom(InputStream inputStream, l lVar) throws IOException;

        a mergeFrom(byte[] bArr) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] bArr, int i, int i2, l lVar) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] bArr, l lVar) throws InvalidProtocolBufferException;
    }

    @Override // o.kr4
    /* synthetic */ b0 getDefaultInstanceForType();

    im5 getParserForType();

    int getSerializedSize();

    @Override // o.kr4
    /* synthetic */ boolean isInitialized();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    ByteString toByteString();

    void writeDelimitedTo(OutputStream outputStream) throws IOException;

    void writeTo(CodedOutputStream codedOutputStream) throws IOException;

    void writeTo(OutputStream outputStream) throws IOException;
}
