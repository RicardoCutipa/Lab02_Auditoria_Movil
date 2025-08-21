package com.youtube.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class ChannelList extends Message<ChannelList, Builder> {
    public static final ProtoAdapter<ChannelList> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelListItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ChannelListItem> items;
    @WireField(adapter = "com.youtube.proto.PageControl#ADAPTER", tag = 2)
    public final PageControl page;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelList, Builder> {
        public List<ChannelListItem> items = Internal.newMutableList();
        public PageControl page;

        public Builder items(List<ChannelListItem> list) {
            Internal.checkElementsNotNull(list);
            this.items = list;
            return this;
        }

        public Builder page(PageControl pageControl) {
            this.page = pageControl;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelList build() {
            return new ChannelList(this.items, this.page, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelList.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelList decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.page(PageControl.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.items.add(ChannelListItem.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelList channelList) {
            ChannelListItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, channelList.items);
            PageControl pageControl = channelList.page;
            if (pageControl != null) {
                PageControl.ADAPTER.encodeWithTag(protoWriter, 2, pageControl);
            }
            protoWriter.writeBytes(channelList.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelList channelList) {
            int i;
            int encodedSizeWithTag = ChannelListItem.ADAPTER.asRepeated().encodedSizeWithTag(1, channelList.items);
            PageControl pageControl = channelList.page;
            if (pageControl != null) {
                i = PageControl.ADAPTER.encodedSizeWithTag(2, pageControl);
            } else {
                i = 0;
            }
            return encodedSizeWithTag + i + channelList.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelList redact(ChannelList channelList) {
            Builder newBuilder = channelList.newBuilder();
            Internal.redactElements(newBuilder.items, ChannelListItem.ADAPTER);
            PageControl pageControl = newBuilder.page;
            if (pageControl != null) {
                newBuilder.page = PageControl.ADAPTER.redact(pageControl);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelList(List<ChannelListItem> list, PageControl pageControl) {
        this(list, pageControl, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelList)) {
            return false;
        }
        ChannelList channelList = (ChannelList) obj;
        if (unknownFields().equals(channelList.unknownFields()) && this.items.equals(channelList.items) && Internal.equals(this.page, channelList.page)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = ((unknownFields().hashCode() * 37) + this.items.hashCode()) * 37;
            PageControl pageControl = this.page;
            if (pageControl != null) {
                i = pageControl.hashCode();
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
        if (!this.items.isEmpty()) {
            sb.append(", items=");
            sb.append(this.items);
        }
        if (this.page != null) {
            sb.append(", page=");
            sb.append(this.page);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelList{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelList(List<ChannelListItem> list, PageControl pageControl, ByteString byteString) {
        super(ADAPTER, byteString);
        this.items = Internal.immutableCopyOf("items", list);
        this.page = pageControl;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.items = Internal.copyOf("items", this.items);
        builder.page = this.page;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
