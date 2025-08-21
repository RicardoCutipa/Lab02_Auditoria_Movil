package com.google.protobuf;

import com.google.protobuf.WireFormat;
/* loaded from: classes2.dex */
public abstract class j {
    public abstract Object getDefaultValue();

    public abstract WireFormat.FieldType getLiteType();

    public abstract b0 getMessageDefaultInstance();

    public abstract int getNumber();

    public boolean isLite() {
        return true;
    }

    public abstract boolean isRepeated();
}
