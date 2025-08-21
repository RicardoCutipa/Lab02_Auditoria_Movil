package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.b0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class n extends m {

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
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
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

    @Override // com.google.protobuf.m
    public int extensionNumber(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.f) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.m
    public Object findExtensionByNumber(l lVar, b0 b0Var, int i) {
        return lVar.findLiteExtensionByNumber(b0Var, i);
    }

    @Override // com.google.protobuf.m
    public p getExtensions(Object obj) {
        return ((GeneratedMessageLite.d) obj).extensions;
    }

    @Override // com.google.protobuf.m
    public p getMutableExtensions(Object obj) {
        return ((GeneratedMessageLite.d) obj).ensureExtensionsAreMutable();
    }

    @Override // com.google.protobuf.m
    public boolean hasExtensions(b0 b0Var) {
        return b0Var instanceof GeneratedMessageLite.d;
    }

    @Override // com.google.protobuf.m
    public void makeImmutable(Object obj) {
        getExtensions(obj).makeImmutable();
    }

    @Override // com.google.protobuf.m
    public <UT, UB> UB parseExtension(Object obj, h0 h0Var, Object obj2, l lVar, p pVar, UB ub, l0 l0Var) throws IOException {
        Object valueOf;
        Object field;
        ArrayList arrayList;
        GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj2;
        int number = gVar.getNumber();
        if (gVar.descriptor.isRepeated() && gVar.descriptor.isPacked()) {
            switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[gVar.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    h0Var.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    h0Var.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    h0Var.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    h0Var.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    h0Var.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    h0Var.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    h0Var.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    h0Var.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    h0Var.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    h0Var.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    h0Var.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    h0Var.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    h0Var.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    h0Var.readEnumList(arrayList);
                    ub = (UB) j0.filterUnknownEnumList(obj, number, arrayList, gVar.descriptor.getEnumType(), ub, l0Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + gVar.descriptor.getLiteType());
            }
            pVar.setField(gVar.descriptor, arrayList);
        } else {
            if (gVar.getLiteType() == WireFormat.FieldType.ENUM) {
                int readInt32 = h0Var.readInt32();
                if (gVar.descriptor.getEnumType().findValueByNumber(readInt32) == null) {
                    return (UB) j0.storeUnknownEnum(obj, number, readInt32, ub, l0Var);
                }
                valueOf = Integer.valueOf(readInt32);
            } else {
                switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[gVar.getLiteType().ordinal()]) {
                    case 1:
                        valueOf = Double.valueOf(h0Var.readDouble());
                        break;
                    case 2:
                        valueOf = Float.valueOf(h0Var.readFloat());
                        break;
                    case 3:
                        valueOf = Long.valueOf(h0Var.readInt64());
                        break;
                    case 4:
                        valueOf = Long.valueOf(h0Var.readUInt64());
                        break;
                    case 5:
                        valueOf = Integer.valueOf(h0Var.readInt32());
                        break;
                    case 6:
                        valueOf = Long.valueOf(h0Var.readFixed64());
                        break;
                    case 7:
                        valueOf = Integer.valueOf(h0Var.readFixed32());
                        break;
                    case 8:
                        valueOf = Boolean.valueOf(h0Var.readBool());
                        break;
                    case 9:
                        valueOf = Integer.valueOf(h0Var.readUInt32());
                        break;
                    case 10:
                        valueOf = Integer.valueOf(h0Var.readSFixed32());
                        break;
                    case 11:
                        valueOf = Long.valueOf(h0Var.readSFixed64());
                        break;
                    case 12:
                        valueOf = Integer.valueOf(h0Var.readSInt32());
                        break;
                    case 13:
                        valueOf = Long.valueOf(h0Var.readSInt64());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        valueOf = h0Var.readBytes();
                        break;
                    case 16:
                        valueOf = h0Var.readString();
                        break;
                    case 17:
                        if (!gVar.isRepeated()) {
                            Object field2 = pVar.getField(gVar.descriptor);
                            if (field2 instanceof GeneratedMessageLite) {
                                i0 schemaFor = f0.getInstance().schemaFor((f0) field2);
                                if (!((GeneratedMessageLite) field2).isMutable()) {
                                    Object newInstance = schemaFor.newInstance();
                                    schemaFor.mergeFrom(newInstance, field2);
                                    pVar.setField(gVar.descriptor, newInstance);
                                    field2 = newInstance;
                                }
                                h0Var.mergeGroupField(field2, schemaFor, lVar);
                                return ub;
                            }
                        }
                        valueOf = h0Var.readGroup(gVar.getMessageDefaultInstance().getClass(), lVar);
                        break;
                    case 18:
                        if (!gVar.isRepeated()) {
                            Object field3 = pVar.getField(gVar.descriptor);
                            if (field3 instanceof GeneratedMessageLite) {
                                i0 schemaFor2 = f0.getInstance().schemaFor((f0) field3);
                                if (!((GeneratedMessageLite) field3).isMutable()) {
                                    Object newInstance2 = schemaFor2.newInstance();
                                    schemaFor2.mergeFrom(newInstance2, field3);
                                    pVar.setField(gVar.descriptor, newInstance2);
                                    field3 = newInstance2;
                                }
                                h0Var.mergeMessageField(field3, schemaFor2, lVar);
                                return ub;
                            }
                        }
                        valueOf = h0Var.readMessage(gVar.getMessageDefaultInstance().getClass(), lVar);
                        break;
                    default:
                        valueOf = null;
                        break;
                }
            }
            if (gVar.isRepeated()) {
                pVar.addRepeatedField(gVar.descriptor, valueOf);
            } else {
                int i = a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[gVar.getLiteType().ordinal()];
                if ((i == 17 || i == 18) && (field = pVar.getField(gVar.descriptor)) != null) {
                    valueOf = s.mergeMessage(field, valueOf);
                }
                pVar.setField(gVar.descriptor, valueOf);
            }
        }
        return ub;
    }

    @Override // com.google.protobuf.m
    public void parseLengthPrefixedMessageSetItem(h0 h0Var, Object obj, l lVar, p pVar) throws IOException {
        GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
        pVar.setField(gVar.descriptor, h0Var.readMessage(gVar.getMessageDefaultInstance().getClass(), lVar));
    }

    @Override // com.google.protobuf.m
    public void parseMessageSetItem(ByteString byteString, Object obj, l lVar, p pVar) throws IOException {
        GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
        b0.a newBuilderForType = gVar.getMessageDefaultInstance().newBuilderForType();
        f newCodedInput = byteString.newCodedInput();
        newBuilderForType.mergeFrom(newCodedInput, lVar);
        pVar.setField(gVar.descriptor, newBuilderForType.buildPartial());
        newCodedInput.checkLastTagWas(0);
    }

    @Override // com.google.protobuf.m
    public void serializeExtension(Writer writer, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.f fVar = (GeneratedMessageLite.f) entry.getKey();
        if (fVar.isRepeated()) {
            switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fVar.getLiteType().ordinal()]) {
                case 1:
                    j0.writeDoubleList(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 2:
                    j0.writeFloatList(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 3:
                    j0.writeInt64List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 4:
                    j0.writeUInt64List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 5:
                    j0.writeInt32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 6:
                    j0.writeFixed64List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 7:
                    j0.writeFixed32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 8:
                    j0.writeBoolList(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 9:
                    j0.writeUInt32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 10:
                    j0.writeSFixed32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 11:
                    j0.writeSFixed64List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 12:
                    j0.writeSInt32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 13:
                    j0.writeSInt64List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 14:
                    j0.writeInt32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                    return;
                case 15:
                    j0.writeBytesList(fVar.getNumber(), (List) entry.getValue(), writer);
                    return;
                case 16:
                    j0.writeStringList(fVar.getNumber(), (List) entry.getValue(), writer);
                    return;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        j0.writeGroupList(fVar.getNumber(), (List) entry.getValue(), writer, f0.getInstance().schemaFor((Class) list.get(0).getClass()));
                        return;
                    }
                    return;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        j0.writeMessageList(fVar.getNumber(), (List) entry.getValue(), writer, f0.getInstance().schemaFor((Class) list2.get(0).getClass()));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
        switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fVar.getLiteType().ordinal()]) {
            case 1:
                writer.writeDouble(fVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                return;
            case 2:
                writer.writeFloat(fVar.getNumber(), ((Float) entry.getValue()).floatValue());
                return;
            case 3:
                writer.writeInt64(fVar.getNumber(), ((Long) entry.getValue()).longValue());
                return;
            case 4:
                writer.writeUInt64(fVar.getNumber(), ((Long) entry.getValue()).longValue());
                return;
            case 5:
                writer.writeInt32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                return;
            case 6:
                writer.writeFixed64(fVar.getNumber(), ((Long) entry.getValue()).longValue());
                return;
            case 7:
                writer.writeFixed32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                return;
            case 8:
                writer.writeBool(fVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                return;
            case 9:
                writer.writeUInt32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                return;
            case 10:
                writer.writeSFixed32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                return;
            case 11:
                writer.writeSFixed64(fVar.getNumber(), ((Long) entry.getValue()).longValue());
                return;
            case 12:
                writer.writeSInt32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                return;
            case 13:
                writer.writeSInt64(fVar.getNumber(), ((Long) entry.getValue()).longValue());
                return;
            case 14:
                writer.writeInt32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                return;
            case 15:
                writer.writeBytes(fVar.getNumber(), (ByteString) entry.getValue());
                return;
            case 16:
                writer.writeString(fVar.getNumber(), (String) entry.getValue());
                return;
            case 17:
                writer.writeGroup(fVar.getNumber(), entry.getValue(), f0.getInstance().schemaFor((Class) entry.getValue().getClass()));
                return;
            case 18:
                writer.writeMessage(fVar.getNumber(), entry.getValue(), f0.getInstance().schemaFor((Class) entry.getValue().getClass()));
                return;
            default:
                return;
        }
    }

    @Override // com.google.protobuf.m
    public void setExtensions(Object obj, p pVar) {
        ((GeneratedMessageLite.d) obj).extensions = pVar;
    }
}
