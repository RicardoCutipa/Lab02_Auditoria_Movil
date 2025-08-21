package com.google.protobuf;

import com.google.protobuf.d;
import java.io.IOException;
/* loaded from: classes2.dex */
public interface i0 {
    boolean equals(Object obj, Object obj2);

    int getSerializedSize(Object obj);

    int hashCode(Object obj);

    boolean isInitialized(Object obj);

    void makeImmutable(Object obj);

    void mergeFrom(Object obj, h0 h0Var, l lVar) throws IOException;

    void mergeFrom(Object obj, Object obj2);

    void mergeFrom(Object obj, byte[] bArr, int i, int i2, d.b bVar) throws IOException;

    Object newInstance();

    void writeTo(Object obj, Writer writer) throws IOException;
}
