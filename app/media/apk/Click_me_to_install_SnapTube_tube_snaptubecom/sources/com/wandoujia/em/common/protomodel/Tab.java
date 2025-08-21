package com.wandoujia.em.common.protomodel;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
/* loaded from: classes4.dex */
public final class Tab extends Message<Tab, Builder> {
    public static final String DEFAULT_ACTION = "";
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String action;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String name;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean selected;
    public static final ProtoAdapter<Tab> ADAPTER = new a();
    public static final Boolean DEFAULT_SELECTED = Boolean.FALSE;

    /* loaded from: classes4.dex */
    public static final class Builder extends Message.Builder<Tab, Builder> {
        public String action;
        public String name;
        public Boolean selected;

        public Builder action(String str) {
            this.action = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder selected(Boolean bool) {
            this.selected = bool;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Tab build() {
            String str = this.name;
            if (str == null || this.action == null) {
                throw Internal.missingRequiredFields(str, "name", this.action, "action");
            }
            return new Tab(this.name, this.action, this.selected, super.buildUnknownFields());
        }
    }

    /* loaded from: classes4.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Tab.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Tab decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.selected(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.action(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.name(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Tab tab) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, tab.name);
            protoAdapter.encodeWithTag(protoWriter, 2, tab.action);
            Boolean bool = tab.selected;
            if (bool != null) {
                ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, bool);
            }
            protoWriter.writeBytes(tab.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Tab tab) {
            int i;
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, tab.name) + protoAdapter.encodedSizeWithTag(2, tab.action);
            Boolean bool = tab.selected;
            if (bool != null) {
                i = ProtoAdapter.BOOL.encodedSizeWithTag(3, bool);
            } else {
                i = 0;
            }
            return encodedSizeWithTag + i + tab.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Tab redact(Tab tab) {
            Builder newBuilder = tab.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Tab(String str, String str2, Boolean bool) {
        this(str, str2, bool, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Tab)) {
            return false;
        }
        Tab tab = (Tab) obj;
        if (unknownFields().equals(tab.unknownFields()) && this.name.equals(tab.name) && this.action.equals(tab.action) && Internal.equals(this.selected, tab.selected)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = ((((unknownFields().hashCode() * 37) + this.name.hashCode()) * 37) + this.action.hashCode()) * 37;
            Boolean bool = this.selected;
            if (bool != null) {
                i = bool.hashCode();
            } else {
                i = 0;
            }
            int i3 = hashCode + i;
            this.hashCode = i3;
            return i3;
        }
        return i2;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", action=");
        sb.append(this.action);
        if (this.selected != null) {
            sb.append(", selected=");
            sb.append(this.selected);
        }
        StringBuilder replace = sb.replace(0, 2, "Tab{");
        replace.append('}');
        return replace.toString();
    }

    public Tab(String str, String str2, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.action = str2;
        this.selected = bool;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.action = this.action;
        builder.selected = this.selected;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
