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
public final class ChannelPreloadP1 extends Message<ChannelPreloadP1, Builder> {
    public static final ProtoAdapter<ChannelPreloadP1> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.PageControl#ADAPTER", tag = 2)
    public final PageControl page;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelPreloadP1, Builder> {
        public PageControl page;

        public Builder page(PageControl pageControl) {
            this.page = pageControl;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelPreloadP1 build() {
            return new ChannelPreloadP1(this.page, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelPreloadP1.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelPreloadP1 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 2) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.page(PageControl.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelPreloadP1 channelPreloadP1) {
            PageControl pageControl = channelPreloadP1.page;
            if (pageControl != null) {
                PageControl.ADAPTER.encodeWithTag(protoWriter, 2, pageControl);
            }
            protoWriter.writeBytes(channelPreloadP1.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelPreloadP1 channelPreloadP1) {
            int i;
            PageControl pageControl = channelPreloadP1.page;
            if (pageControl != null) {
                i = PageControl.ADAPTER.encodedSizeWithTag(2, pageControl);
            } else {
                i = 0;
            }
            return i + channelPreloadP1.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelPreloadP1 redact(ChannelPreloadP1 channelPreloadP1) {
            Builder newBuilder = channelPreloadP1.newBuilder();
            PageControl pageControl = newBuilder.page;
            if (pageControl != null) {
                newBuilder.page = PageControl.ADAPTER.redact(pageControl);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelPreloadP1(PageControl pageControl) {
        this(pageControl, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelPreloadP1)) {
            return false;
        }
        ChannelPreloadP1 channelPreloadP1 = (ChannelPreloadP1) obj;
        if (unknownFields().equals(channelPreloadP1.unknownFields()) && Internal.equals(this.page, channelPreloadP1.page)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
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
        if (this.page != null) {
            sb.append(", page=");
            sb.append(this.page);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelPreloadP1{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelPreloadP1(PageControl pageControl, ByteString byteString) {
        super(ADAPTER, byteString);
        this.page = pageControl;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.page = this.page;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
