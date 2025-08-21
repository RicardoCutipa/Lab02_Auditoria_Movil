package com.google.protobuf;

import java.io.IOException;
/* loaded from: classes2.dex */
public class u {
    private static final l EMPTY_REGISTRY = l.getEmptyRegistry();
    private ByteString delayedBytes;
    private l extensionRegistry;
    private volatile ByteString memoizedBytes;
    protected volatile b0 value;

    public u() {
    }

    private static void checkArguments(l lVar, ByteString byteString) {
        if (lVar != null) {
            if (byteString != null) {
                return;
            }
            throw new NullPointerException("found null ByteString");
        }
        throw new NullPointerException("found null ExtensionRegistry");
    }

    public static u fromValue(b0 b0Var) {
        u uVar = new u();
        uVar.setValue(b0Var);
        return uVar;
    }

    private static b0 mergeValueAndBytes(b0 b0Var, ByteString byteString, l lVar) {
        try {
            return b0Var.toBuilder().mergeFrom(byteString, lVar).build();
        } catch (InvalidProtocolBufferException unused) {
            return b0Var;
        }
    }

    public void clear() {
        this.delayedBytes = null;
        this.value = null;
        this.memoizedBytes = null;
    }

    public boolean containsDefaultInstance() {
        ByteString byteString;
        ByteString byteString2 = this.memoizedBytes;
        ByteString byteString3 = ByteString.EMPTY;
        if (byteString2 != byteString3 && (this.value != null || ((byteString = this.delayedBytes) != null && byteString != byteString3))) {
            return false;
        }
        return true;
    }

    public void ensureInitialized(b0 b0Var) {
        if (this.value != null) {
            return;
        }
        synchronized (this) {
            if (this.value != null) {
                return;
            }
            try {
                if (this.delayedBytes != null) {
                    this.value = (b0) b0Var.getParserForType().parseFrom(this.delayedBytes, this.extensionRegistry);
                    this.memoizedBytes = this.delayedBytes;
                } else {
                    this.value = b0Var;
                    this.memoizedBytes = ByteString.EMPTY;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.value = b0Var;
                this.memoizedBytes = ByteString.EMPTY;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        b0 b0Var = this.value;
        b0 b0Var2 = uVar.value;
        if (b0Var == null && b0Var2 == null) {
            return toByteString().equals(uVar.toByteString());
        }
        if (b0Var != null && b0Var2 != null) {
            return b0Var.equals(b0Var2);
        }
        if (b0Var != null) {
            return b0Var.equals(uVar.getValue(b0Var.getDefaultInstanceForType()));
        }
        return getValue(b0Var2.getDefaultInstanceForType()).equals(b0Var2);
    }

    public int getSerializedSize() {
        if (this.memoizedBytes != null) {
            return this.memoizedBytes.size();
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            return byteString.size();
        }
        if (this.value != null) {
            return this.value.getSerializedSize();
        }
        return 0;
    }

    public b0 getValue(b0 b0Var) {
        ensureInitialized(b0Var);
        return this.value;
    }

    public int hashCode() {
        return 1;
    }

    public void merge(u uVar) {
        ByteString byteString;
        if (uVar.containsDefaultInstance()) {
            return;
        }
        if (containsDefaultInstance()) {
            set(uVar);
            return;
        }
        if (this.extensionRegistry == null) {
            this.extensionRegistry = uVar.extensionRegistry;
        }
        ByteString byteString2 = this.delayedBytes;
        if (byteString2 != null && (byteString = uVar.delayedBytes) != null) {
            this.delayedBytes = byteString2.concat(byteString);
        } else if (this.value == null && uVar.value != null) {
            setValue(mergeValueAndBytes(uVar.value, this.delayedBytes, this.extensionRegistry));
        } else if (this.value != null && uVar.value == null) {
            setValue(mergeValueAndBytes(this.value, uVar.delayedBytes, uVar.extensionRegistry));
        } else {
            setValue(this.value.toBuilder().mergeFrom(uVar.value).build());
        }
    }

    public void mergeFrom(f fVar, l lVar) throws IOException {
        if (containsDefaultInstance()) {
            setByteString(fVar.readBytes(), lVar);
            return;
        }
        if (this.extensionRegistry == null) {
            this.extensionRegistry = lVar;
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            setByteString(byteString.concat(fVar.readBytes()), this.extensionRegistry);
            return;
        }
        try {
            setValue(this.value.toBuilder().mergeFrom(fVar, lVar).build());
        } catch (InvalidProtocolBufferException unused) {
        }
    }

    public void set(u uVar) {
        this.delayedBytes = uVar.delayedBytes;
        this.value = uVar.value;
        this.memoizedBytes = uVar.memoizedBytes;
        l lVar = uVar.extensionRegistry;
        if (lVar != null) {
            this.extensionRegistry = lVar;
        }
    }

    public void setByteString(ByteString byteString, l lVar) {
        checkArguments(lVar, byteString);
        this.delayedBytes = byteString;
        this.extensionRegistry = lVar;
        this.value = null;
        this.memoizedBytes = null;
    }

    public b0 setValue(b0 b0Var) {
        b0 b0Var2 = this.value;
        this.delayedBytes = null;
        this.memoizedBytes = null;
        this.value = b0Var;
        return b0Var2;
    }

    public ByteString toByteString() {
        if (this.memoizedBytes != null) {
            return this.memoizedBytes;
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            try {
                if (this.memoizedBytes != null) {
                    return this.memoizedBytes;
                }
                if (this.value == null) {
                    this.memoizedBytes = ByteString.EMPTY;
                } else {
                    this.memoizedBytes = this.value.toByteString();
                }
                return this.memoizedBytes;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void writeTo(Writer writer, int i) throws IOException {
        if (this.memoizedBytes != null) {
            writer.writeBytes(i, this.memoizedBytes);
            return;
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            writer.writeBytes(i, byteString);
        } else if (this.value != null) {
            writer.writeMessage(i, this.value);
        } else {
            writer.writeBytes(i, ByteString.EMPTY);
        }
    }

    public u(l lVar, ByteString byteString) {
        checkArguments(lVar, byteString);
        this.extensionRegistry = lVar;
        this.delayedBytes = byteString;
    }
}
