package com.dayuwuxian.em.api.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
/* loaded from: classes2.dex */
public final class TabNode extends Message<TabNode, Builder> {
    public static final String DEFAULT_ACTION = "";
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String action;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean selected;
    public static final ProtoAdapter<TabNode> ADAPTER = new a();
    public static final Long DEFAULT_ID = 0L;
    public static final Boolean DEFAULT_SELECTED = Boolean.FALSE;

    /* loaded from: classes2.dex */
    public static final class Builder extends Message.Builder<TabNode, Builder> {
        public String action;
        public Long id;
        public String name;
        public Boolean selected;

        public Builder action(String str) {
            this.action = str;
            return this;
        }

        public Builder id(Long l) {
            this.id = l;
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

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public TabNode build() {
            return new TabNode(this.id, this.name, this.action, this.selected, super.buildUnknownFields());
        }
    }

    /* loaded from: classes2.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, TabNode.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public TabNode decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 4) {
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
                        builder.id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, TabNode tabNode) {
            Long l = tabNode.id;
            if (l != null) {
                ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, l);
            }
            String str = tabNode.name;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            String str2 = tabNode.action;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str2);
            }
            Boolean bool = tabNode.selected;
            if (bool != null) {
                ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, bool);
            }
            protoWriter.writeBytes(tabNode.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(TabNode tabNode) {
            int i;
            int i2;
            int i3;
            Long l = tabNode.id;
            int i4 = 0;
            if (l != null) {
                i = ProtoAdapter.INT64.encodedSizeWithTag(1, l);
            } else {
                i = 0;
            }
            String str = tabNode.name;
            if (str != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i2 = 0;
            }
            int i5 = i + i2;
            String str2 = tabNode.action;
            if (str2 != null) {
                i3 = ProtoAdapter.STRING.encodedSizeWithTag(3, str2);
            } else {
                i3 = 0;
            }
            int i6 = i5 + i3;
            Boolean bool = tabNode.selected;
            if (bool != null) {
                i4 = ProtoAdapter.BOOL.encodedSizeWithTag(4, bool);
            }
            return i6 + i4 + tabNode.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public TabNode redact(TabNode tabNode) {
            Builder newBuilder = tabNode.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public TabNode(Long l, String str, String str2, Boolean bool) {
        this(l, str, str2, bool, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TabNode)) {
            return false;
        }
        TabNode tabNode = (TabNode) obj;
        if (unknownFields().equals(tabNode.unknownFields()) && Internal.equals(this.id, tabNode.id) && Internal.equals(this.name, tabNode.name) && Internal.equals(this.action, tabNode.action) && Internal.equals(this.selected, tabNode.selected)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = this.hashCode;
        if (i4 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Long l = this.id;
            int i5 = 0;
            if (l != null) {
                i = l.hashCode();
            } else {
                i = 0;
            }
            int i6 = (hashCode + i) * 37;
            String str = this.name;
            if (str != null) {
                i2 = str.hashCode();
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 37;
            String str2 = this.action;
            if (str2 != null) {
                i3 = str2.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 37;
            Boolean bool = this.selected;
            if (bool != null) {
                i5 = bool.hashCode();
            }
            int i9 = i8 + i5;
            this.hashCode = i9;
            return i9;
        }
        return i4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.action != null) {
            sb.append(", action=");
            sb.append(this.action);
        }
        if (this.selected != null) {
            sb.append(", selected=");
            sb.append(this.selected);
        }
        StringBuilder replace = sb.replace(0, 2, "TabNode{");
        replace.append('}');
        return replace.toString();
    }

    public TabNode(Long l, String str, String str2, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = l;
        this.name = str;
        this.action = str2;
        this.selected = bool;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.name = this.name;
        builder.action = this.action;
        builder.selected = this.selected;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
