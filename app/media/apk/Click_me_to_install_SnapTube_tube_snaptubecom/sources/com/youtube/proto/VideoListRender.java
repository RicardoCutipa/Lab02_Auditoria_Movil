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
public final class VideoListRender extends Message<VideoListRender, Builder> {
    public static final ProtoAdapter<VideoListRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ContinuationRender#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ContinuationRender> continuation;
    @WireField(adapter = "com.youtube.proto.ItemRender#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ItemRender> item;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<VideoListRender, Builder> {
        public List<ItemRender> item = Internal.newMutableList();
        public List<ContinuationRender> continuation = Internal.newMutableList();

        public Builder continuation(List<ContinuationRender> list) {
            Internal.checkElementsNotNull(list);
            this.continuation = list;
            return this;
        }

        public Builder item(List<ItemRender> list) {
            Internal.checkElementsNotNull(list);
            this.item = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public VideoListRender build() {
            return new VideoListRender(this.item, this.continuation, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoListRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public VideoListRender decode(ProtoReader protoReader) {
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
                            builder.continuation.add(ContinuationRender.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.item.add(ItemRender.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, VideoListRender videoListRender) {
            ItemRender.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, videoListRender.item);
            ContinuationRender.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, videoListRender.continuation);
            protoWriter.writeBytes(videoListRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(VideoListRender videoListRender) {
            return ItemRender.ADAPTER.asRepeated().encodedSizeWithTag(1, videoListRender.item) + ContinuationRender.ADAPTER.asRepeated().encodedSizeWithTag(2, videoListRender.continuation) + videoListRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public VideoListRender redact(VideoListRender videoListRender) {
            Builder newBuilder = videoListRender.newBuilder();
            Internal.redactElements(newBuilder.item, ItemRender.ADAPTER);
            Internal.redactElements(newBuilder.continuation, ContinuationRender.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public VideoListRender(List<ItemRender> list, List<ContinuationRender> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoListRender)) {
            return false;
        }
        VideoListRender videoListRender = (VideoListRender) obj;
        if (unknownFields().equals(videoListRender.unknownFields()) && this.item.equals(videoListRender.item) && this.continuation.equals(videoListRender.continuation)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (((unknownFields().hashCode() * 37) + this.item.hashCode()) * 37) + this.continuation.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.item.isEmpty()) {
            sb.append(", item=");
            sb.append(this.item);
        }
        if (!this.continuation.isEmpty()) {
            sb.append(", continuation=");
            sb.append(this.continuation);
        }
        StringBuilder replace = sb.replace(0, 2, "VideoListRender{");
        replace.append('}');
        return replace.toString();
    }

    public VideoListRender(List<ItemRender> list, List<ContinuationRender> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.item = Internal.immutableCopyOf("item", list);
        this.continuation = Internal.immutableCopyOf("continuation", list2);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.item = Internal.copyOf("item", this.item);
        builder.continuation = Internal.copyOf("continuation", this.continuation);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
