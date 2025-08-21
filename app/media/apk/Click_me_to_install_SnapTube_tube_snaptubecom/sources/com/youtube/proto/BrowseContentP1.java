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
public final class BrowseContentP1 extends Message<BrowseContentP1, Builder> {
    public static final ProtoAdapter<BrowseContentP1> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.BrowseContent#ADAPTER", tag = 1)
    public final BrowseContent content;
    @WireField(adapter = "com.youtube.proto.PageControl#ADAPTER", tag = 2)
    public final PageControl page;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<BrowseContentP1, Builder> {
        public BrowseContent content;
        public PageControl page;

        public Builder content(BrowseContent browseContent) {
            this.content = browseContent;
            return this;
        }

        public Builder page(PageControl pageControl) {
            this.page = pageControl;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BrowseContentP1 build() {
            return new BrowseContentP1(this.content, this.page, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, BrowseContentP1.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public BrowseContentP1 decode(ProtoReader protoReader) {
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
                        builder.content(BrowseContent.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, BrowseContentP1 browseContentP1) {
            BrowseContent browseContent = browseContentP1.content;
            if (browseContent != null) {
                BrowseContent.ADAPTER.encodeWithTag(protoWriter, 1, browseContent);
            }
            PageControl pageControl = browseContentP1.page;
            if (pageControl != null) {
                PageControl.ADAPTER.encodeWithTag(protoWriter, 2, pageControl);
            }
            protoWriter.writeBytes(browseContentP1.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(BrowseContentP1 browseContentP1) {
            int i;
            BrowseContent browseContent = browseContentP1.content;
            int i2 = 0;
            if (browseContent != null) {
                i = BrowseContent.ADAPTER.encodedSizeWithTag(1, browseContent);
            } else {
                i = 0;
            }
            PageControl pageControl = browseContentP1.page;
            if (pageControl != null) {
                i2 = PageControl.ADAPTER.encodedSizeWithTag(2, pageControl);
            }
            return i + i2 + browseContentP1.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public BrowseContentP1 redact(BrowseContentP1 browseContentP1) {
            Builder newBuilder = browseContentP1.newBuilder();
            BrowseContent browseContent = newBuilder.content;
            if (browseContent != null) {
                newBuilder.content = BrowseContent.ADAPTER.redact(browseContent);
            }
            PageControl pageControl = newBuilder.page;
            if (pageControl != null) {
                newBuilder.page = PageControl.ADAPTER.redact(pageControl);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public BrowseContentP1(BrowseContent browseContent, PageControl pageControl) {
        this(browseContent, pageControl, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrowseContentP1)) {
            return false;
        }
        BrowseContentP1 browseContentP1 = (BrowseContentP1) obj;
        if (unknownFields().equals(browseContentP1.unknownFields()) && Internal.equals(this.content, browseContentP1.content) && Internal.equals(this.page, browseContentP1.page)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            BrowseContent browseContent = this.content;
            int i3 = 0;
            if (browseContent != null) {
                i = browseContent.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            PageControl pageControl = this.page;
            if (pageControl != null) {
                i3 = pageControl.hashCode();
            }
            int i5 = i4 + i3;
            this.hashCode = i5;
            return i5;
        }
        return i2;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.page != null) {
            sb.append(", page=");
            sb.append(this.page);
        }
        StringBuilder replace = sb.replace(0, 2, "BrowseContentP1{");
        replace.append('}');
        return replace.toString();
    }

    public BrowseContentP1(BrowseContent browseContent, PageControl pageControl, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = browseContent;
        this.page = pageControl;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.page = this.page;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
