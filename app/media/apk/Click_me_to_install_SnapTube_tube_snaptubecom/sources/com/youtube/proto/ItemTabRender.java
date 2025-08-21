package com.youtube.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class ItemTabRender extends Message<ItemTabRender, Builder> {
    public static final ProtoAdapter<ItemTabRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.TabRender#ADAPTER", tag = 58174010)
    public final TabRender tab;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ItemTabRender, Builder> {
        public TabRender tab;

        public Builder tab(TabRender tabRender) {
            this.tab = tabRender;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemTabRender build() {
            return new ItemTabRender(this.tab, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemTabRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ItemTabRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 58174010) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.tab(TabRender.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ItemTabRender itemTabRender) {
            TabRender tabRender = itemTabRender.tab;
            if (tabRender != null) {
                TabRender.ADAPTER.encodeWithTag(protoWriter, 58174010, tabRender);
            }
            protoWriter.writeBytes(itemTabRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ItemTabRender itemTabRender) {
            int i;
            TabRender tabRender = itemTabRender.tab;
            if (tabRender != null) {
                i = TabRender.ADAPTER.encodedSizeWithTag(58174010, tabRender);
            } else {
                i = 0;
            }
            return i + itemTabRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ItemTabRender redact(ItemTabRender itemTabRender) {
            Builder newBuilder = itemTabRender.newBuilder();
            TabRender tabRender = newBuilder.tab;
            if (tabRender != null) {
                newBuilder.tab = TabRender.ADAPTER.redact(tabRender);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ItemTabRender(TabRender tabRender) {
        this(tabRender, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemTabRender)) {
            return false;
        }
        ItemTabRender itemTabRender = (ItemTabRender) obj;
        if (unknownFields().equals(itemTabRender.unknownFields()) && Internal.equals(this.tab, itemTabRender.tab)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            TabRender tabRender = this.tab;
            if (tabRender != null) {
                i = tabRender.hashCode();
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
        if (this.tab != null) {
            sb.append(", tab=");
            sb.append(this.tab);
        }
        StringBuilder replace = sb.replace(0, 2, "ItemTabRender{");
        replace.append('}');
        return replace.toString();
    }

    public ItemTabRender(TabRender tabRender, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tab = tabRender;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tab = this.tab;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
