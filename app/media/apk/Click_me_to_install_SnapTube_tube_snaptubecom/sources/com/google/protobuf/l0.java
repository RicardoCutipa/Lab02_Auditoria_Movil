package com.google.protobuf;

import java.io.IOException;
/* loaded from: classes2.dex */
public abstract class l0 {
    public abstract void addFixed32(Object obj, int i, int i2);

    public abstract void addFixed64(Object obj, int i, long j);

    public abstract void addGroup(Object obj, int i, Object obj2);

    public abstract void addLengthDelimited(Object obj, int i, ByteString byteString);

    public abstract void addVarint(Object obj, int i, long j);

    public abstract Object getBuilderFromMessage(Object obj);

    public abstract Object getFromMessage(Object obj);

    public abstract int getSerializedSize(Object obj);

    public abstract int getSerializedSizeAsMessageSet(Object obj);

    public abstract void makeImmutable(Object obj);

    public abstract Object merge(Object obj, Object obj2);

    public final void mergeFrom(Object obj, h0 h0Var) throws IOException {
        while (h0Var.getFieldNumber() != Integer.MAX_VALUE && mergeOneFieldFrom(obj, h0Var)) {
        }
    }

    public final boolean mergeOneFieldFrom(Object obj, h0 h0Var) throws IOException {
        int tag = h0Var.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType != 0) {
            if (tagWireType != 1) {
                if (tagWireType != 2) {
                    if (tagWireType != 3) {
                        if (tagWireType != 4) {
                            if (tagWireType == 5) {
                                addFixed32(obj, tagFieldNumber, h0Var.readFixed32());
                                return true;
                            }
                            throw InvalidProtocolBufferException.invalidWireType();
                        }
                        return false;
                    }
                    Object newBuilder = newBuilder();
                    int makeTag = WireFormat.makeTag(tagFieldNumber, 4);
                    mergeFrom(newBuilder, h0Var);
                    if (makeTag == h0Var.getTag()) {
                        addGroup(obj, tagFieldNumber, toImmutable(newBuilder));
                        return true;
                    }
                    throw InvalidProtocolBufferException.invalidEndTag();
                }
                addLengthDelimited(obj, tagFieldNumber, h0Var.readBytes());
                return true;
            }
            addFixed64(obj, tagFieldNumber, h0Var.readFixed64());
            return true;
        }
        addVarint(obj, tagFieldNumber, h0Var.readInt64());
        return true;
    }

    public abstract Object newBuilder();

    public abstract void setBuilderToMessage(Object obj, Object obj2);

    public abstract void setToMessage(Object obj, Object obj2);

    public abstract boolean shouldDiscardUnknownFields(h0 h0Var);

    public abstract Object toImmutable(Object obj);

    public abstract void writeAsMessageSetTo(Object obj, Writer writer) throws IOException;

    public abstract void writeTo(Object obj, Writer writer) throws IOException;
}
