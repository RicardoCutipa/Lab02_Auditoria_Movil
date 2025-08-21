package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.s;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class d {

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    private d() {
    }

    public static int decodeBoolList(int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) {
        boolean z;
        boolean z2;
        e eVar = (e) iVar;
        int decodeVarint64 = decodeVarint64(bArr, i2, bVar);
        if (bVar.long1 != 0) {
            z = true;
        } else {
            z = false;
        }
        eVar.addBoolean(z);
        while (decodeVarint64 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, decodeVarint64, bVar);
            if (i != bVar.int1) {
                break;
            }
            decodeVarint64 = decodeVarint64(bArr, decodeVarint32, bVar);
            if (bVar.long1 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            eVar.addBoolean(z2);
        }
        return decodeVarint64;
    }

    public static int decodeBytes(byte[] bArr, int i, b bVar) throws InvalidProtocolBufferException {
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1;
        if (i2 >= 0) {
            if (i2 <= bArr.length - decodeVarint32) {
                if (i2 == 0) {
                    bVar.object1 = ByteString.EMPTY;
                    return decodeVarint32;
                }
                bVar.object1 = ByteString.copyFrom(bArr, decodeVarint32, i2);
                return decodeVarint32 + i2;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x001b -> B:10:0x001c). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int decodeBytesList(int r2, byte[] r3, int r4, int r5, com.google.protobuf.s.i r6, com.google.protobuf.d.b r7) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            int r4 = decodeVarint32(r3, r4, r7)
            int r0 = r7.int1
            if (r0 < 0) goto L53
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L4e
            if (r0 != 0) goto L14
            com.google.protobuf.ByteString r0 = com.google.protobuf.ByteString.EMPTY
            r6.add(r0)
            goto L1c
        L14:
            com.google.protobuf.ByteString r1 = com.google.protobuf.ByteString.copyFrom(r3, r4, r0)
            r6.add(r1)
        L1b:
            int r4 = r4 + r0
        L1c:
            if (r4 >= r5) goto L4d
            int r0 = decodeVarint32(r3, r4, r7)
            int r1 = r7.int1
            if (r2 == r1) goto L27
            goto L4d
        L27:
            int r4 = decodeVarint32(r3, r0, r7)
            int r0 = r7.int1
            if (r0 < 0) goto L48
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L43
            if (r0 != 0) goto L3b
            com.google.protobuf.ByteString r0 = com.google.protobuf.ByteString.EMPTY
            r6.add(r0)
            goto L1c
        L3b:
            com.google.protobuf.ByteString r1 = com.google.protobuf.ByteString.copyFrom(r3, r4, r0)
            r6.add(r1)
            goto L1b
        L43:
            com.google.protobuf.InvalidProtocolBufferException r2 = com.google.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r2
        L48:
            com.google.protobuf.InvalidProtocolBufferException r2 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r2
        L4d:
            return r4
        L4e:
            com.google.protobuf.InvalidProtocolBufferException r2 = com.google.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r2
        L53:
            com.google.protobuf.InvalidProtocolBufferException r2 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d.decodeBytesList(int, byte[], int, int, com.google.protobuf.s$i, com.google.protobuf.d$b):int");
    }

    public static double decodeDouble(byte[] bArr, int i) {
        return Double.longBitsToDouble(decodeFixed64(bArr, i));
    }

    public static int decodeDoubleList(int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) {
        i iVar2 = (i) iVar;
        iVar2.addDouble(decodeDouble(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, i4, bVar);
            if (i != bVar.int1) {
                break;
            }
            iVar2.addDouble(decodeDouble(bArr, decodeVarint32));
            i4 = decodeVarint32 + 8;
        }
        return i4;
    }

    public static int decodeExtension(int i, byte[] bArr, int i2, int i3, GeneratedMessageLite.d dVar, GeneratedMessageLite.g gVar, l0 l0Var, b bVar) throws IOException {
        boolean z;
        p pVar = dVar.extensions;
        int i4 = i >>> 3;
        if (gVar.descriptor.isRepeated() && gVar.descriptor.isPacked()) {
            switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[gVar.getLiteType().ordinal()]) {
                case 1:
                    i iVar = new i();
                    int decodePackedDoubleList = decodePackedDoubleList(bArr, i2, iVar, bVar);
                    pVar.setField(gVar.descriptor, iVar);
                    return decodePackedDoubleList;
                case 2:
                    q qVar = new q();
                    int decodePackedFloatList = decodePackedFloatList(bArr, i2, qVar, bVar);
                    pVar.setField(gVar.descriptor, qVar);
                    return decodePackedFloatList;
                case 3:
                case 4:
                    x xVar = new x();
                    int decodePackedVarint64List = decodePackedVarint64List(bArr, i2, xVar, bVar);
                    pVar.setField(gVar.descriptor, xVar);
                    return decodePackedVarint64List;
                case 5:
                case 6:
                    r rVar = new r();
                    int decodePackedVarint32List = decodePackedVarint32List(bArr, i2, rVar, bVar);
                    pVar.setField(gVar.descriptor, rVar);
                    return decodePackedVarint32List;
                case 7:
                case 8:
                    x xVar2 = new x();
                    int decodePackedFixed64List = decodePackedFixed64List(bArr, i2, xVar2, bVar);
                    pVar.setField(gVar.descriptor, xVar2);
                    return decodePackedFixed64List;
                case 9:
                case 10:
                    r rVar2 = new r();
                    int decodePackedFixed32List = decodePackedFixed32List(bArr, i2, rVar2, bVar);
                    pVar.setField(gVar.descriptor, rVar2);
                    return decodePackedFixed32List;
                case 11:
                    e eVar = new e();
                    int decodePackedBoolList = decodePackedBoolList(bArr, i2, eVar, bVar);
                    pVar.setField(gVar.descriptor, eVar);
                    return decodePackedBoolList;
                case 12:
                    r rVar3 = new r();
                    int decodePackedSInt32List = decodePackedSInt32List(bArr, i2, rVar3, bVar);
                    pVar.setField(gVar.descriptor, rVar3);
                    return decodePackedSInt32List;
                case 13:
                    x xVar3 = new x();
                    int decodePackedSInt64List = decodePackedSInt64List(bArr, i2, xVar3, bVar);
                    pVar.setField(gVar.descriptor, xVar3);
                    return decodePackedSInt64List;
                case 14:
                    r rVar4 = new r();
                    int decodePackedVarint32List2 = decodePackedVarint32List(bArr, i2, rVar4, bVar);
                    j0.filterUnknownEnumList(dVar, i4, rVar4, gVar.descriptor.getEnumType(), (Object) null, l0Var);
                    pVar.setField(gVar.descriptor, rVar4);
                    return decodePackedVarint32List2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + gVar.descriptor.getLiteType());
            }
        }
        Object obj = null;
        if (gVar.getLiteType() == WireFormat.FieldType.ENUM) {
            i2 = decodeVarint32(bArr, i2, bVar);
            if (gVar.descriptor.getEnumType().findValueByNumber(bVar.int1) == null) {
                j0.storeUnknownEnum(dVar, i4, bVar.int1, null, l0Var);
                return i2;
            }
            obj = Integer.valueOf(bVar.int1);
        } else {
            switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[gVar.getLiteType().ordinal()]) {
                case 1:
                    obj = Double.valueOf(decodeDouble(bArr, i2));
                    i2 += 8;
                    break;
                case 2:
                    obj = Float.valueOf(decodeFloat(bArr, i2));
                    i2 += 4;
                    break;
                case 3:
                case 4:
                    i2 = decodeVarint64(bArr, i2, bVar);
                    obj = Long.valueOf(bVar.long1);
                    break;
                case 5:
                case 6:
                    i2 = decodeVarint32(bArr, i2, bVar);
                    obj = Integer.valueOf(bVar.int1);
                    break;
                case 7:
                case 8:
                    obj = Long.valueOf(decodeFixed64(bArr, i2));
                    i2 += 8;
                    break;
                case 9:
                case 10:
                    obj = Integer.valueOf(decodeFixed32(bArr, i2));
                    i2 += 4;
                    break;
                case 11:
                    i2 = decodeVarint64(bArr, i2, bVar);
                    if (bVar.long1 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    obj = Boolean.valueOf(z);
                    break;
                case 12:
                    i2 = decodeVarint32(bArr, i2, bVar);
                    obj = Integer.valueOf(f.decodeZigZag32(bVar.int1));
                    break;
                case 13:
                    i2 = decodeVarint64(bArr, i2, bVar);
                    obj = Long.valueOf(f.decodeZigZag64(bVar.long1));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i2 = decodeBytes(bArr, i2, bVar);
                    obj = bVar.object1;
                    break;
                case 16:
                    i2 = decodeString(bArr, i2, bVar);
                    obj = bVar.object1;
                    break;
                case 17:
                    int i5 = (i4 << 3) | 4;
                    i0 schemaFor = f0.getInstance().schemaFor((Class) gVar.getMessageDefaultInstance().getClass());
                    if (gVar.isRepeated()) {
                        int decodeGroupField = decodeGroupField(schemaFor, bArr, i2, i3, i5, bVar);
                        pVar.addRepeatedField(gVar.descriptor, bVar.object1);
                        return decodeGroupField;
                    }
                    Object field = pVar.getField(gVar.descriptor);
                    if (field == null) {
                        field = schemaFor.newInstance();
                        pVar.setField(gVar.descriptor, field);
                    }
                    return mergeGroupField(field, schemaFor, bArr, i2, i3, i5, bVar);
                case 18:
                    i0 schemaFor2 = f0.getInstance().schemaFor((Class) gVar.getMessageDefaultInstance().getClass());
                    if (gVar.isRepeated()) {
                        int decodeMessageField = decodeMessageField(schemaFor2, bArr, i2, i3, bVar);
                        pVar.addRepeatedField(gVar.descriptor, bVar.object1);
                        return decodeMessageField;
                    }
                    Object field2 = pVar.getField(gVar.descriptor);
                    if (field2 == null) {
                        field2 = schemaFor2.newInstance();
                        pVar.setField(gVar.descriptor, field2);
                    }
                    return mergeMessageField(field2, schemaFor2, bArr, i2, i3, bVar);
            }
        }
        if (gVar.isRepeated()) {
            pVar.addRepeatedField(gVar.descriptor, obj);
        } else {
            pVar.setField(gVar.descriptor, obj);
        }
        return i2;
    }

    public static int decodeExtensionOrUnknownField(int i, byte[] bArr, int i2, int i3, Object obj, b0 b0Var, l0 l0Var, b bVar) throws IOException {
        GeneratedMessageLite.g findLiteExtensionByNumber = bVar.extensionRegistry.findLiteExtensionByNumber(b0Var, i >>> 3);
        if (findLiteExtensionByNumber == null) {
            return decodeUnknownField(i, bArr, i2, i3, d0.getMutableUnknownFields(obj), bVar);
        }
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) obj;
        dVar.ensureExtensionsAreMutable();
        return decodeExtension(i, bArr, i2, i3, dVar, findLiteExtensionByNumber, l0Var, bVar);
    }

    public static int decodeFixed32(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int decodeFixed32List(int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) {
        r rVar = (r) iVar;
        rVar.addInt(decodeFixed32(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, i4, bVar);
            if (i != bVar.int1) {
                break;
            }
            rVar.addInt(decodeFixed32(bArr, decodeVarint32));
            i4 = decodeVarint32 + 4;
        }
        return i4;
    }

    public static long decodeFixed64(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public static int decodeFixed64List(int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) {
        x xVar = (x) iVar;
        xVar.addLong(decodeFixed64(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, i4, bVar);
            if (i != bVar.int1) {
                break;
            }
            xVar.addLong(decodeFixed64(bArr, decodeVarint32));
            i4 = decodeVarint32 + 8;
        }
        return i4;
    }

    public static float decodeFloat(byte[] bArr, int i) {
        return Float.intBitsToFloat(decodeFixed32(bArr, i));
    }

    public static int decodeFloatList(int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) {
        q qVar = (q) iVar;
        qVar.addFloat(decodeFloat(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, i4, bVar);
            if (i != bVar.int1) {
                break;
            }
            qVar.addFloat(decodeFloat(bArr, decodeVarint32));
            i4 = decodeVarint32 + 4;
        }
        return i4;
    }

    public static int decodeGroupField(i0 i0Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        Object newInstance = i0Var.newInstance();
        int mergeGroupField = mergeGroupField(newInstance, i0Var, bArr, i, i2, i3, bVar);
        i0Var.makeImmutable(newInstance);
        bVar.object1 = newInstance;
        return mergeGroupField;
    }

    public static int decodeGroupList(i0 i0Var, int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) throws IOException {
        int i4 = (i & (-8)) | 4;
        int decodeGroupField = decodeGroupField(i0Var, bArr, i2, i3, i4, bVar);
        iVar.add(bVar.object1);
        while (decodeGroupField < i3) {
            int decodeVarint32 = decodeVarint32(bArr, decodeGroupField, bVar);
            if (i != bVar.int1) {
                break;
            }
            decodeGroupField = decodeGroupField(i0Var, bArr, decodeVarint32, i3, i4, bVar);
            iVar.add(bVar.object1);
        }
        return decodeGroupField;
    }

    public static int decodeMessageField(i0 i0Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        Object newInstance = i0Var.newInstance();
        int mergeMessageField = mergeMessageField(newInstance, i0Var, bArr, i, i2, bVar);
        i0Var.makeImmutable(newInstance);
        bVar.object1 = newInstance;
        return mergeMessageField;
    }

    public static int decodeMessageList(i0 i0Var, int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) throws IOException {
        int decodeMessageField = decodeMessageField(i0Var, bArr, i2, i3, bVar);
        iVar.add(bVar.object1);
        while (decodeMessageField < i3) {
            int decodeVarint32 = decodeVarint32(bArr, decodeMessageField, bVar);
            if (i != bVar.int1) {
                break;
            }
            decodeMessageField = decodeMessageField(i0Var, bArr, decodeVarint32, i3, bVar);
            iVar.add(bVar.object1);
        }
        return decodeMessageField;
    }

    public static int decodePackedBoolList(byte[] bArr, int i, s.i iVar, b bVar) throws IOException {
        boolean z;
        e eVar = (e) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            decodeVarint32 = decodeVarint64(bArr, decodeVarint32, bVar);
            if (bVar.long1 != 0) {
                z = true;
            } else {
                z = false;
            }
            eVar.addBoolean(z);
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedDoubleList(byte[] bArr, int i, s.i iVar, b bVar) throws IOException {
        i iVar2 = (i) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            iVar2.addDouble(decodeDouble(bArr, decodeVarint32));
            decodeVarint32 += 8;
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed32List(byte[] bArr, int i, s.i iVar, b bVar) throws IOException {
        r rVar = (r) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            rVar.addInt(decodeFixed32(bArr, decodeVarint32));
            decodeVarint32 += 4;
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed64List(byte[] bArr, int i, s.i iVar, b bVar) throws IOException {
        x xVar = (x) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            xVar.addLong(decodeFixed64(bArr, decodeVarint32));
            decodeVarint32 += 8;
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFloatList(byte[] bArr, int i, s.i iVar, b bVar) throws IOException {
        q qVar = (q) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            qVar.addFloat(decodeFloat(bArr, decodeVarint32));
            decodeVarint32 += 4;
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt32List(byte[] bArr, int i, s.i iVar, b bVar) throws IOException {
        r rVar = (r) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            decodeVarint32 = decodeVarint32(bArr, decodeVarint32, bVar);
            rVar.addInt(f.decodeZigZag32(bVar.int1));
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt64List(byte[] bArr, int i, s.i iVar, b bVar) throws IOException {
        x xVar = (x) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            decodeVarint32 = decodeVarint64(bArr, decodeVarint32, bVar);
            xVar.addLong(f.decodeZigZag64(bVar.long1));
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint32List(byte[] bArr, int i, s.i iVar, b bVar) throws IOException {
        r rVar = (r) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            decodeVarint32 = decodeVarint32(bArr, decodeVarint32, bVar);
            rVar.addInt(bVar.int1);
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint64List(byte[] bArr, int i, s.i iVar, b bVar) throws IOException {
        x xVar = (x) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            decodeVarint32 = decodeVarint64(bArr, decodeVarint32, bVar);
            xVar.addLong(bVar.long1);
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodeSInt32List(int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) {
        r rVar = (r) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i2, bVar);
        rVar.addInt(f.decodeZigZag32(bVar.int1));
        while (decodeVarint32 < i3) {
            int decodeVarint322 = decodeVarint32(bArr, decodeVarint32, bVar);
            if (i != bVar.int1) {
                break;
            }
            decodeVarint32 = decodeVarint32(bArr, decodeVarint322, bVar);
            rVar.addInt(f.decodeZigZag32(bVar.int1));
        }
        return decodeVarint32;
    }

    public static int decodeSInt64List(int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) {
        x xVar = (x) iVar;
        int decodeVarint64 = decodeVarint64(bArr, i2, bVar);
        xVar.addLong(f.decodeZigZag64(bVar.long1));
        while (decodeVarint64 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, decodeVarint64, bVar);
            if (i != bVar.int1) {
                break;
            }
            decodeVarint64 = decodeVarint64(bArr, decodeVarint32, bVar);
            xVar.addLong(f.decodeZigZag64(bVar.long1));
        }
        return decodeVarint64;
    }

    public static int decodeString(byte[] bArr, int i, b bVar) throws InvalidProtocolBufferException {
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1;
        if (i2 >= 0) {
            if (i2 == 0) {
                bVar.object1 = "";
                return decodeVarint32;
            }
            bVar.object1 = new String(bArr, decodeVarint32, i2, s.UTF_8);
            return decodeVarint32 + i2;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x001a -> B:9:0x001b). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int decodeStringList(int r4, byte[] r5, int r6, int r7, com.google.protobuf.s.i r8, com.google.protobuf.d.b r9) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            int r6 = decodeVarint32(r5, r6, r9)
            int r0 = r9.int1
            if (r0 < 0) goto L45
            java.lang.String r1 = ""
            if (r0 != 0) goto L10
            r8.add(r1)
            goto L1b
        L10:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.s.UTF_8
            r2.<init>(r5, r6, r0, r3)
            r8.add(r2)
        L1a:
            int r6 = r6 + r0
        L1b:
            if (r6 >= r7) goto L44
            int r0 = decodeVarint32(r5, r6, r9)
            int r2 = r9.int1
            if (r4 == r2) goto L26
            goto L44
        L26:
            int r6 = decodeVarint32(r5, r0, r9)
            int r0 = r9.int1
            if (r0 < 0) goto L3f
            if (r0 != 0) goto L34
            r8.add(r1)
            goto L1b
        L34:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.s.UTF_8
            r2.<init>(r5, r6, r0, r3)
            r8.add(r2)
            goto L1a
        L3f:
            com.google.protobuf.InvalidProtocolBufferException r4 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r4
        L44:
            return r6
        L45:
            com.google.protobuf.InvalidProtocolBufferException r4 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d.decodeStringList(int, byte[], int, int, com.google.protobuf.s$i, com.google.protobuf.d$b):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0023). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int decodeStringListRequireUtf8(int r5, byte[] r6, int r7, int r8, com.google.protobuf.s.i r9, com.google.protobuf.d.b r10) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            int r7 = decodeVarint32(r6, r7, r10)
            int r0 = r10.int1
            if (r0 < 0) goto L5f
            java.lang.String r1 = ""
            if (r0 != 0) goto L10
            r9.add(r1)
            goto L23
        L10:
            int r2 = r7 + r0
            boolean r3 = com.google.protobuf.Utf8.isValidUtf8(r6, r7, r2)
            if (r3 == 0) goto L5a
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = com.google.protobuf.s.UTF_8
            r3.<init>(r6, r7, r0, r4)
            r9.add(r3)
        L22:
            r7 = r2
        L23:
            if (r7 >= r8) goto L59
            int r0 = decodeVarint32(r6, r7, r10)
            int r2 = r10.int1
            if (r5 == r2) goto L2e
            goto L59
        L2e:
            int r7 = decodeVarint32(r6, r0, r10)
            int r0 = r10.int1
            if (r0 < 0) goto L54
            if (r0 != 0) goto L3c
            r9.add(r1)
            goto L23
        L3c:
            int r2 = r7 + r0
            boolean r3 = com.google.protobuf.Utf8.isValidUtf8(r6, r7, r2)
            if (r3 == 0) goto L4f
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = com.google.protobuf.s.UTF_8
            r3.<init>(r6, r7, r0, r4)
            r9.add(r3)
            goto L22
        L4f:
            com.google.protobuf.InvalidProtocolBufferException r5 = com.google.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r5
        L54:
            com.google.protobuf.InvalidProtocolBufferException r5 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r5
        L59:
            return r7
        L5a:
            com.google.protobuf.InvalidProtocolBufferException r5 = com.google.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r5
        L5f:
            com.google.protobuf.InvalidProtocolBufferException r5 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d.decodeStringListRequireUtf8(int, byte[], int, int, com.google.protobuf.s$i, com.google.protobuf.d$b):int");
    }

    public static int decodeStringRequireUtf8(byte[] bArr, int i, b bVar) throws InvalidProtocolBufferException {
        int decodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1;
        if (i2 >= 0) {
            if (i2 == 0) {
                bVar.object1 = "";
                return decodeVarint32;
            }
            bVar.object1 = Utf8.decodeUtf8(bArr, decodeVarint32, i2);
            return decodeVarint32 + i2;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeUnknownField(int i, byte[] bArr, int i2, int i3, m0 m0Var, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i) != 0) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType != 0) {
                if (tagWireType != 1) {
                    if (tagWireType != 2) {
                        if (tagWireType != 3) {
                            if (tagWireType == 5) {
                                m0Var.storeField(i, Integer.valueOf(decodeFixed32(bArr, i2)));
                                return i2 + 4;
                            }
                            throw InvalidProtocolBufferException.invalidTag();
                        }
                        m0 newInstance = m0.newInstance();
                        int i4 = (i & (-8)) | 4;
                        int i5 = 0;
                        while (true) {
                            if (i2 >= i3) {
                                break;
                            }
                            int decodeVarint32 = decodeVarint32(bArr, i2, bVar);
                            int i6 = bVar.int1;
                            if (i6 == i4) {
                                i5 = i6;
                                i2 = decodeVarint32;
                                break;
                            }
                            i5 = i6;
                            i2 = decodeUnknownField(i6, bArr, decodeVarint32, i3, newInstance, bVar);
                        }
                        if (i2 <= i3 && i5 == i4) {
                            m0Var.storeField(i, newInstance);
                            return i2;
                        }
                        throw InvalidProtocolBufferException.parseFailure();
                    }
                    int decodeVarint322 = decodeVarint32(bArr, i2, bVar);
                    int i7 = bVar.int1;
                    if (i7 >= 0) {
                        if (i7 <= bArr.length - decodeVarint322) {
                            if (i7 == 0) {
                                m0Var.storeField(i, ByteString.EMPTY);
                            } else {
                                m0Var.storeField(i, ByteString.copyFrom(bArr, decodeVarint322, i7));
                            }
                            return decodeVarint322 + i7;
                        }
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    throw InvalidProtocolBufferException.negativeSize();
                }
                m0Var.storeField(i, Long.valueOf(decodeFixed64(bArr, i2)));
                return i2 + 8;
            }
            int decodeVarint64 = decodeVarint64(bArr, i2, bVar);
            m0Var.storeField(i, Long.valueOf(bVar.long1));
            return decodeVarint64;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public static int decodeVarint32(byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 >= 0) {
            bVar.int1 = b2;
            return i2;
        }
        return decodeVarint32(b2, bArr, i2, bVar);
    }

    public static int decodeVarint32List(int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) {
        r rVar = (r) iVar;
        int decodeVarint32 = decodeVarint32(bArr, i2, bVar);
        rVar.addInt(bVar.int1);
        while (decodeVarint32 < i3) {
            int decodeVarint322 = decodeVarint32(bArr, decodeVarint32, bVar);
            if (i != bVar.int1) {
                break;
            }
            decodeVarint32 = decodeVarint32(bArr, decodeVarint322, bVar);
            rVar.addInt(bVar.int1);
        }
        return decodeVarint32;
    }

    public static int decodeVarint64(byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            bVar.long1 = j;
            return i2;
        }
        return decodeVarint64(j, bArr, i2, bVar);
    }

    public static int decodeVarint64List(int i, byte[] bArr, int i2, int i3, s.i iVar, b bVar) {
        x xVar = (x) iVar;
        int decodeVarint64 = decodeVarint64(bArr, i2, bVar);
        xVar.addLong(bVar.long1);
        while (decodeVarint64 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, decodeVarint64, bVar);
            if (i != bVar.int1) {
                break;
            }
            decodeVarint64 = decodeVarint64(bArr, decodeVarint32, bVar);
            xVar.addLong(bVar.long1);
        }
        return decodeVarint64;
    }

    public static int mergeGroupField(Object obj, i0 i0Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        int parseProto2Message = ((d0) i0Var).parseProto2Message(obj, bArr, i, i2, i3, bVar);
        bVar.object1 = obj;
        return parseProto2Message;
    }

    public static int mergeMessageField(Object obj, i0 i0Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = decodeVarint32(i4, bArr, i3, bVar);
            i4 = bVar.int1;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            int i6 = i4 + i5;
            i0Var.mergeFrom(obj, bArr, i5, i6, bVar);
            bVar.object1 = obj;
            return i6;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int skipField(int i, byte[] bArr, int i2, int i3, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i) != 0) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType != 0) {
                if (tagWireType != 1) {
                    if (tagWireType != 2) {
                        if (tagWireType != 3) {
                            if (tagWireType == 5) {
                                return i2 + 4;
                            }
                            throw InvalidProtocolBufferException.invalidTag();
                        }
                        int i4 = (i & (-8)) | 4;
                        int i5 = 0;
                        while (i2 < i3) {
                            i2 = decodeVarint32(bArr, i2, bVar);
                            i5 = bVar.int1;
                            if (i5 == i4) {
                                break;
                            }
                            i2 = skipField(i5, bArr, i2, i3, bVar);
                        }
                        if (i2 <= i3 && i5 == i4) {
                            return i2;
                        }
                        throw InvalidProtocolBufferException.parseFailure();
                    }
                    return decodeVarint32(bArr, i2, bVar) + bVar.int1;
                }
                return i2 + 8;
            }
            return decodeVarint64(bArr, i2, bVar);
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final l extensionRegistry;
        public int int1;
        public long long1;
        public Object object1;

        public b() {
            this.extensionRegistry = l.getEmptyRegistry();
        }

        public b(l lVar) {
            lVar.getClass();
            this.extensionRegistry = lVar;
        }
    }

    public static int decodeVarint32(int i, byte[] bArr, int i2, b bVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            bVar.int1 = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            bVar.int1 = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            bVar.int1 = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            bVar.int1 = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                bVar.int1 = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int decodeVarint64(long j, byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        long j2 = (j & 127) | ((b2 & Byte.MAX_VALUE) << 7);
        int i3 = 7;
        while (b2 < 0) {
            int i4 = i2 + 1;
            byte b3 = bArr[i2];
            i3 += 7;
            j2 |= (b3 & Byte.MAX_VALUE) << i3;
            i2 = i4;
            b2 = b3;
        }
        bVar.long1 = j2;
        return i2;
    }
}
