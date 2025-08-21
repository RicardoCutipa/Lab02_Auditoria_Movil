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
public final class PlayListV1 extends Message<PlayListV1, Builder> {
    public static final ProtoAdapter<PlayListV1> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.PlayListItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<PlayListItem> items;
    @WireField(adapter = "com.youtube.proto.PageControl#ADAPTER", tag = 4)
    public final PageControl page;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlayListV1, Builder> {
        public List<PlayListItem> items = Internal.newMutableList();
        public PageControl page;

        public Builder items(List<PlayListItem> list) {
            Internal.checkElementsNotNull(list);
            this.items = list;
            return this;
        }

        public Builder page(PageControl pageControl) {
            this.page = pageControl;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlayListV1 build() {
            return new PlayListV1(this.items, this.page, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlayListV1.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlayListV1 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 4) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.page(PageControl.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.items.add(PlayListItem.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlayListV1 playListV1) {
            PlayListItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, playListV1.items);
            PageControl pageControl = playListV1.page;
            if (pageControl != null) {
                PageControl.ADAPTER.encodeWithTag(protoWriter, 4, pageControl);
            }
            protoWriter.writeBytes(playListV1.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlayListV1 playListV1) {
            int i;
            int encodedSizeWithTag = PlayListItem.ADAPTER.asRepeated().encodedSizeWithTag(1, playListV1.items);
            PageControl pageControl = playListV1.page;
            if (pageControl != null) {
                i = PageControl.ADAPTER.encodedSizeWithTag(4, pageControl);
            } else {
                i = 0;
            }
            return encodedSizeWithTag + i + playListV1.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlayListV1 redact(PlayListV1 playListV1) {
            Builder newBuilder = playListV1.newBuilder();
            Internal.redactElements(newBuilder.items, PlayListItem.ADAPTER);
            PageControl pageControl = newBuilder.page;
            if (pageControl != null) {
                newBuilder.page = PageControl.ADAPTER.redact(pageControl);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlayListV1(List<PlayListItem> list, PageControl pageControl) {
        this(list, pageControl, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlayListV1)) {
            return false;
        }
        PlayListV1 playListV1 = (PlayListV1) obj;
        if (unknownFields().equals(playListV1.unknownFields()) && this.items.equals(playListV1.items) && Internal.equals(this.page, playListV1.page)) {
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
        StringBuilder replace = sb.replace(0, 2, "PlayListV1{");
        replace.append('}');
        return replace.toString();
    }

    public PlayListV1(List<PlayListItem> list, PageControl pageControl, ByteString byteString) {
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
