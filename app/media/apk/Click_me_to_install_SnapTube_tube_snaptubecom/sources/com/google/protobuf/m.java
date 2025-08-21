package com.google.protobuf;

import java.io.IOException;
import java.util.Map;
/* loaded from: classes2.dex */
public abstract class m {
    public abstract int extensionNumber(Map.Entry<?, ?> entry);

    public abstract Object findExtensionByNumber(l lVar, b0 b0Var, int i);

    public abstract p getExtensions(Object obj);

    public abstract p getMutableExtensions(Object obj);

    public abstract boolean hasExtensions(b0 b0Var);

    public abstract void makeImmutable(Object obj);

    public abstract <UT, UB> UB parseExtension(Object obj, h0 h0Var, Object obj2, l lVar, p pVar, UB ub, l0 l0Var) throws IOException;

    public abstract void parseLengthPrefixedMessageSetItem(h0 h0Var, Object obj, l lVar, p pVar) throws IOException;

    public abstract void parseMessageSetItem(ByteString byteString, Object obj, l lVar, p pVar) throws IOException;

    public abstract void serializeExtension(Writer writer, Map.Entry<?, ?> entry) throws IOException;

    public abstract void setExtensions(Object obj, p pVar);
}
