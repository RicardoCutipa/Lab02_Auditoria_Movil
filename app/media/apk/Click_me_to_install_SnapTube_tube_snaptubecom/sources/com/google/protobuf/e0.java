package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.p;
import com.google.protobuf.t;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes2.dex */
public final class e0 implements i0 {
    private final b0 defaultInstance;
    private final m extensionSchema;
    private final boolean hasExtensions;
    private final l0 unknownFieldSchema;

    private e0(l0 l0Var, m mVar, b0 b0Var) {
        this.unknownFieldSchema = l0Var;
        this.hasExtensions = mVar.hasExtensions(b0Var);
        this.extensionSchema = mVar;
        this.defaultInstance = b0Var;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(l0 l0Var, Object obj) {
        return l0Var.getSerializedSizeAsMessageSet(l0Var.getFromMessage(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends p.c> void mergeFromHelper(l0 l0Var, m mVar, Object obj, h0 h0Var, l lVar) throws IOException {
        Object builderFromMessage = l0Var.getBuilderFromMessage(obj);
        p mutableExtensions = mVar.getMutableExtensions(obj);
        do {
            try {
                if (h0Var.getFieldNumber() == Integer.MAX_VALUE) {
                    return;
                }
            } finally {
                l0Var.setBuilderToMessage(obj, builderFromMessage);
            }
        } while (parseMessageSetItemOrUnknownField(h0Var, lVar, mVar, mutableExtensions, l0Var, builderFromMessage));
    }

    public static <T> e0 newSchema(l0 l0Var, m mVar, b0 b0Var) {
        return new e0(l0Var, mVar, b0Var);
    }

    private <UT, UB, ET extends p.c> boolean parseMessageSetItemOrUnknownField(h0 h0Var, l lVar, m mVar, p pVar, l0 l0Var, UB ub) throws IOException {
        int tag = h0Var.getTag();
        if (tag != WireFormat.MESSAGE_SET_ITEM_TAG) {
            if (WireFormat.getTagWireType(tag) == 2) {
                Object findExtensionByNumber = mVar.findExtensionByNumber(lVar, this.defaultInstance, WireFormat.getTagFieldNumber(tag));
                if (findExtensionByNumber != null) {
                    mVar.parseLengthPrefixedMessageSetItem(h0Var, findExtensionByNumber, lVar, pVar);
                    return true;
                }
                return l0Var.mergeOneFieldFrom(ub, h0Var);
            }
            return h0Var.skipField();
        }
        Object obj = null;
        ByteString byteString = null;
        int i = 0;
        while (h0Var.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = h0Var.getTag();
            if (tag2 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                i = h0Var.readUInt32();
                obj = mVar.findExtensionByNumber(lVar, this.defaultInstance, i);
            } else if (tag2 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                if (obj != null) {
                    mVar.parseLengthPrefixedMessageSetItem(h0Var, obj, lVar, pVar);
                } else {
                    byteString = h0Var.readBytes();
                }
            } else if (!h0Var.skipField()) {
                break;
            }
        }
        if (h0Var.getTag() == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
            if (byteString != null) {
                if (obj != null) {
                    mVar.parseMessageSetItem(byteString, obj, lVar, pVar);
                } else {
                    l0Var.addLengthDelimited(ub, i, byteString);
                }
            }
            return true;
        }
        throw InvalidProtocolBufferException.invalidEndTag();
    }

    private <UT, UB> void writeUnknownFieldsHelper(l0 l0Var, Object obj, Writer writer) throws IOException {
        l0Var.writeAsMessageSetTo(l0Var.getFromMessage(obj), writer);
    }

    @Override // com.google.protobuf.i0
    public boolean equals(Object obj, Object obj2) {
        if (!this.unknownFieldSchema.getFromMessage(obj).equals(this.unknownFieldSchema.getFromMessage(obj2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(obj).equals(this.extensionSchema.getExtensions(obj2));
        }
        return true;
    }

    @Override // com.google.protobuf.i0
    public int getSerializedSize(Object obj) {
        int unknownFieldsSerializedSize = getUnknownFieldsSerializedSize(this.unknownFieldSchema, obj);
        if (this.hasExtensions) {
            return unknownFieldsSerializedSize + this.extensionSchema.getExtensions(obj).getMessageSetSerializedSize();
        }
        return unknownFieldsSerializedSize;
    }

    @Override // com.google.protobuf.i0
    public int hashCode(Object obj) {
        int hashCode = this.unknownFieldSchema.getFromMessage(obj).hashCode();
        if (this.hasExtensions) {
            return (hashCode * 53) + this.extensionSchema.getExtensions(obj).hashCode();
        }
        return hashCode;
    }

    @Override // com.google.protobuf.i0
    public final boolean isInitialized(Object obj) {
        return this.extensionSchema.getExtensions(obj).isInitialized();
    }

    @Override // com.google.protobuf.i0
    public void makeImmutable(Object obj) {
        this.unknownFieldSchema.makeImmutable(obj);
        this.extensionSchema.makeImmutable(obj);
    }

    @Override // com.google.protobuf.i0
    public void mergeFrom(Object obj, Object obj2) {
        j0.mergeUnknownFields(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            j0.mergeExtensions(this.extensionSchema, obj, obj2);
        }
    }

    @Override // com.google.protobuf.i0
    public Object newInstance() {
        b0 b0Var = this.defaultInstance;
        if (b0Var instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) b0Var).newMutableInstance();
        }
        return b0Var.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.i0
    public void writeTo(Object obj, Writer writer) throws IOException {
        Iterator<Map.Entry<p.c, Object>> it2 = this.extensionSchema.getExtensions(obj).iterator();
        while (it2.hasNext()) {
            Map.Entry<p.c, Object> next = it2.next();
            p.c key = next.getKey();
            if (key.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !key.isRepeated() && !key.isPacked()) {
                if (next instanceof t.b) {
                    writer.writeMessageSetItem(key.getNumber(), ((t.b) next).getField().toByteString());
                } else {
                    writer.writeMessageSetItem(key.getNumber(), next.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        writeUnknownFieldsHelper(this.unknownFieldSchema, obj, writer);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb A[EDGE_INSN: B:57:0x00cb->B:34:0x00cb ?: BREAK  , SYNTHETIC] */
    @Override // com.google.protobuf.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mergeFrom(java.lang.Object r11, byte[] r12, int r13, int r14, com.google.protobuf.d.b r15) throws java.io.IOException {
        /*
            r10 = this;
            r0 = r11
            com.google.protobuf.GeneratedMessageLite r0 = (com.google.protobuf.GeneratedMessageLite) r0
            com.google.protobuf.m0 r1 = r0.unknownFields
            com.google.protobuf.m0 r2 = com.google.protobuf.m0.getDefaultInstance()
            if (r1 != r2) goto L11
            com.google.protobuf.m0 r1 = com.google.protobuf.m0.newInstance()
            r0.unknownFields = r1
        L11:
            com.google.protobuf.GeneratedMessageLite$d r11 = (com.google.protobuf.GeneratedMessageLite.d) r11
            com.google.protobuf.p r11 = r11.ensureExtensionsAreMutable()
            r0 = 0
            r2 = r0
        L19:
            if (r13 >= r14) goto Ld7
            int r4 = com.google.protobuf.d.decodeVarint32(r12, r13, r15)
            int r13 = r15.int1
            int r3 = com.google.protobuf.WireFormat.MESSAGE_SET_ITEM_TAG
            r5 = 2
            if (r13 == r3) goto L6b
            int r3 = com.google.protobuf.WireFormat.getTagWireType(r13)
            if (r3 != r5) goto L66
            com.google.protobuf.m r2 = r10.extensionSchema
            com.google.protobuf.l r3 = r15.extensionRegistry
            com.google.protobuf.b0 r5 = r10.defaultInstance
            int r6 = com.google.protobuf.WireFormat.getTagFieldNumber(r13)
            java.lang.Object r2 = r2.findExtensionByNumber(r3, r5, r6)
            r8 = r2
            com.google.protobuf.GeneratedMessageLite$g r8 = (com.google.protobuf.GeneratedMessageLite.g) r8
            if (r8 == 0) goto L5c
            com.google.protobuf.f0 r13 = com.google.protobuf.f0.getInstance()
            com.google.protobuf.b0 r2 = r8.getMessageDefaultInstance()
            java.lang.Class r2 = r2.getClass()
            com.google.protobuf.i0 r13 = r13.schemaFor(r2)
            int r13 = com.google.protobuf.d.decodeMessageField(r13, r12, r4, r14, r15)
            com.google.protobuf.GeneratedMessageLite$f r2 = r8.descriptor
            java.lang.Object r3 = r15.object1
            r11.setField(r2, r3)
        L5a:
            r2 = r8
            goto L19
        L5c:
            r2 = r13
            r3 = r12
            r5 = r14
            r6 = r1
            r7 = r15
            int r13 = com.google.protobuf.d.decodeUnknownField(r2, r3, r4, r5, r6, r7)
            goto L5a
        L66:
            int r13 = com.google.protobuf.d.skipField(r13, r12, r4, r14, r15)
            goto L19
        L6b:
            r13 = 0
            r3 = r0
        L6d:
            if (r4 >= r14) goto Lcb
            int r4 = com.google.protobuf.d.decodeVarint32(r12, r4, r15)
            int r6 = r15.int1
            int r7 = com.google.protobuf.WireFormat.getTagFieldNumber(r6)
            int r8 = com.google.protobuf.WireFormat.getTagWireType(r6)
            if (r7 == r5) goto Lac
            r9 = 3
            if (r7 == r9) goto L83
            goto Lc1
        L83:
            if (r2 == 0) goto La1
            com.google.protobuf.f0 r6 = com.google.protobuf.f0.getInstance()
            com.google.protobuf.b0 r7 = r2.getMessageDefaultInstance()
            java.lang.Class r7 = r7.getClass()
            com.google.protobuf.i0 r6 = r6.schemaFor(r7)
            int r4 = com.google.protobuf.d.decodeMessageField(r6, r12, r4, r14, r15)
            com.google.protobuf.GeneratedMessageLite$f r6 = r2.descriptor
            java.lang.Object r7 = r15.object1
            r11.setField(r6, r7)
            goto L6d
        La1:
            if (r8 != r5) goto Lc1
            int r4 = com.google.protobuf.d.decodeBytes(r12, r4, r15)
            java.lang.Object r3 = r15.object1
            com.google.protobuf.ByteString r3 = (com.google.protobuf.ByteString) r3
            goto L6d
        Lac:
            if (r8 != 0) goto Lc1
            int r4 = com.google.protobuf.d.decodeVarint32(r12, r4, r15)
            int r13 = r15.int1
            com.google.protobuf.m r2 = r10.extensionSchema
            com.google.protobuf.l r6 = r15.extensionRegistry
            com.google.protobuf.b0 r7 = r10.defaultInstance
            java.lang.Object r2 = r2.findExtensionByNumber(r6, r7, r13)
            com.google.protobuf.GeneratedMessageLite$g r2 = (com.google.protobuf.GeneratedMessageLite.g) r2
            goto L6d
        Lc1:
            int r7 = com.google.protobuf.WireFormat.MESSAGE_SET_ITEM_END_TAG
            if (r6 != r7) goto Lc6
            goto Lcb
        Lc6:
            int r4 = com.google.protobuf.d.skipField(r6, r12, r4, r14, r15)
            goto L6d
        Lcb:
            if (r3 == 0) goto Ld4
            int r13 = com.google.protobuf.WireFormat.makeTag(r13, r5)
            r1.storeField(r13, r3)
        Ld4:
            r13 = r4
            goto L19
        Ld7:
            if (r13 != r14) goto Lda
            return
        Lda:
            com.google.protobuf.InvalidProtocolBufferException r11 = com.google.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.e0.mergeFrom(java.lang.Object, byte[], int, int, com.google.protobuf.d$b):void");
    }

    @Override // com.google.protobuf.i0
    public void mergeFrom(Object obj, h0 h0Var, l lVar) throws IOException {
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, obj, h0Var, lVar);
    }
}
