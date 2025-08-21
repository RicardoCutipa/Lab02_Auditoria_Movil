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
public final class PlaylistVideoListRender extends Message<PlaylistVideoListRender, Builder> {
    public static final ProtoAdapter<PlaylistVideoListRender> ADAPTER = new a();
    public static final Integer DEFAULT_INDEX = 0;
    public static final String DEFAULT_PLAYLISTID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ContinuationRender#ADAPTER", tag = 4)
    public final ContinuationRender continuation;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer index;
    @WireField(adapter = "com.youtube.proto.ItemRender#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ItemRender> item;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String playlistId;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlaylistVideoListRender, Builder> {
        public ContinuationRender continuation;
        public Integer index;
        public List<ItemRender> item = Internal.newMutableList();
        public String playlistId;

        public Builder continuation(ContinuationRender continuationRender) {
            this.continuation = continuationRender;
            return this;
        }

        public Builder index(Integer num) {
            this.index = num;
            return this;
        }

        public Builder item(List<ItemRender> list) {
            Internal.checkElementsNotNull(list);
            this.item = list;
            return this;
        }

        public Builder playlistId(String str) {
            this.playlistId = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlaylistVideoListRender build() {
            return new PlaylistVideoListRender(this.item, this.playlistId, this.index, this.continuation, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaylistVideoListRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaylistVideoListRender decode(ProtoReader protoReader) {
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
                                    builder.continuation(ContinuationRender.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.index(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.playlistId(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PlaylistVideoListRender playlistVideoListRender) {
            ItemRender.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, playlistVideoListRender.item);
            String str = playlistVideoListRender.playlistId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            Integer num = playlistVideoListRender.index;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, num);
            }
            ContinuationRender continuationRender = playlistVideoListRender.continuation;
            if (continuationRender != null) {
                ContinuationRender.ADAPTER.encodeWithTag(protoWriter, 4, continuationRender);
            }
            protoWriter.writeBytes(playlistVideoListRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaylistVideoListRender playlistVideoListRender) {
            int i;
            int i2;
            int encodedSizeWithTag = ItemRender.ADAPTER.asRepeated().encodedSizeWithTag(1, playlistVideoListRender.item);
            String str = playlistVideoListRender.playlistId;
            int i3 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i = 0;
            }
            int i4 = encodedSizeWithTag + i;
            Integer num = playlistVideoListRender.index;
            if (num != null) {
                i2 = ProtoAdapter.INT32.encodedSizeWithTag(3, num);
            } else {
                i2 = 0;
            }
            int i5 = i4 + i2;
            ContinuationRender continuationRender = playlistVideoListRender.continuation;
            if (continuationRender != null) {
                i3 = ContinuationRender.ADAPTER.encodedSizeWithTag(4, continuationRender);
            }
            return i5 + i3 + playlistVideoListRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaylistVideoListRender redact(PlaylistVideoListRender playlistVideoListRender) {
            Builder newBuilder = playlistVideoListRender.newBuilder();
            Internal.redactElements(newBuilder.item, ItemRender.ADAPTER);
            ContinuationRender continuationRender = newBuilder.continuation;
            if (continuationRender != null) {
                newBuilder.continuation = ContinuationRender.ADAPTER.redact(continuationRender);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaylistVideoListRender(List<ItemRender> list, String str, Integer num, ContinuationRender continuationRender) {
        this(list, str, num, continuationRender, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaylistVideoListRender)) {
            return false;
        }
        PlaylistVideoListRender playlistVideoListRender = (PlaylistVideoListRender) obj;
        if (unknownFields().equals(playlistVideoListRender.unknownFields()) && this.item.equals(playlistVideoListRender.item) && Internal.equals(this.playlistId, playlistVideoListRender.playlistId) && Internal.equals(this.index, playlistVideoListRender.index) && Internal.equals(this.continuation, playlistVideoListRender.continuation)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = this.hashCode;
        if (i3 == 0) {
            int hashCode = ((unknownFields().hashCode() * 37) + this.item.hashCode()) * 37;
            String str = this.playlistId;
            int i4 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            Integer num = this.index;
            if (num != null) {
                i2 = num.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            ContinuationRender continuationRender = this.continuation;
            if (continuationRender != null) {
                i4 = continuationRender.hashCode();
            }
            int i7 = i6 + i4;
            this.hashCode = i7;
            return i7;
        }
        return i3;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.item.isEmpty()) {
            sb.append(", item=");
            sb.append(this.item);
        }
        if (this.playlistId != null) {
            sb.append(", playlistId=");
            sb.append(this.playlistId);
        }
        if (this.index != null) {
            sb.append(", index=");
            sb.append(this.index);
        }
        if (this.continuation != null) {
            sb.append(", continuation=");
            sb.append(this.continuation);
        }
        StringBuilder replace = sb.replace(0, 2, "PlaylistVideoListRender{");
        replace.append('}');
        return replace.toString();
    }

    public PlaylistVideoListRender(List<ItemRender> list, String str, Integer num, ContinuationRender continuationRender, ByteString byteString) {
        super(ADAPTER, byteString);
        this.item = Internal.immutableCopyOf("item", list);
        this.playlistId = str;
        this.index = num;
        this.continuation = continuationRender;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.item = Internal.copyOf("item", this.item);
        builder.playlistId = this.playlistId;
        builder.index = this.index;
        builder.continuation = this.continuation;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
