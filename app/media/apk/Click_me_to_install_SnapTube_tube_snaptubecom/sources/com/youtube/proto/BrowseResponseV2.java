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
public final class BrowseResponseV2 extends Message<BrowseResponseV2, Builder> {
    public static final ProtoAdapter<BrowseResponseV2> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.BrowseContentV2#ADAPTER", tag = 9)
    public final BrowseContentV2 content;
    @WireField(adapter = "com.youtube.proto.ContinuationContent#ADAPTER", tag = 10)
    public final ContinuationContent continuation;
    @WireField(adapter = "com.youtube.proto.VideoRecommendMore#ADAPTER", tag = 8)
    public final VideoRecommendMore more;
    @WireField(adapter = "com.youtube.proto.SecondaryContent#ADAPTER", tag = 13)
    public final SecondaryContent second;
    @WireField(adapter = "com.youtube.proto.WatchContent#ADAPTER", tag = 7)
    public final WatchContent watch;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<BrowseResponseV2, Builder> {
        public BrowseContentV2 content;
        public ContinuationContent continuation;
        public VideoRecommendMore more;
        public SecondaryContent second;
        public WatchContent watch;

        public Builder content(BrowseContentV2 browseContentV2) {
            this.content = browseContentV2;
            return this;
        }

        public Builder continuation(ContinuationContent continuationContent) {
            this.continuation = continuationContent;
            return this;
        }

        public Builder more(VideoRecommendMore videoRecommendMore) {
            this.more = videoRecommendMore;
            return this;
        }

        public Builder second(SecondaryContent secondaryContent) {
            this.second = secondaryContent;
            return this;
        }

        public Builder watch(WatchContent watchContent) {
            this.watch = watchContent;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BrowseResponseV2 build() {
            return new BrowseResponseV2(this.more, this.content, this.continuation, this.watch, this.second, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, BrowseResponseV2.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public BrowseResponseV2 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 13) {
                        switch (nextTag) {
                            case 7:
                                builder.watch(WatchContent.ADAPTER.decode(protoReader));
                                continue;
                            case 8:
                                builder.more(VideoRecommendMore.ADAPTER.decode(protoReader));
                                continue;
                            case 9:
                                builder.content(BrowseContentV2.ADAPTER.decode(protoReader));
                                continue;
                            case 10:
                                builder.continuation(ContinuationContent.ADAPTER.decode(protoReader));
                                continue;
                            default:
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                continue;
                        }
                    } else {
                        builder.second(SecondaryContent.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, BrowseResponseV2 browseResponseV2) {
            VideoRecommendMore videoRecommendMore = browseResponseV2.more;
            if (videoRecommendMore != null) {
                VideoRecommendMore.ADAPTER.encodeWithTag(protoWriter, 8, videoRecommendMore);
            }
            BrowseContentV2 browseContentV2 = browseResponseV2.content;
            if (browseContentV2 != null) {
                BrowseContentV2.ADAPTER.encodeWithTag(protoWriter, 9, browseContentV2);
            }
            ContinuationContent continuationContent = browseResponseV2.continuation;
            if (continuationContent != null) {
                ContinuationContent.ADAPTER.encodeWithTag(protoWriter, 10, continuationContent);
            }
            WatchContent watchContent = browseResponseV2.watch;
            if (watchContent != null) {
                WatchContent.ADAPTER.encodeWithTag(protoWriter, 7, watchContent);
            }
            SecondaryContent secondaryContent = browseResponseV2.second;
            if (secondaryContent != null) {
                SecondaryContent.ADAPTER.encodeWithTag(protoWriter, 13, secondaryContent);
            }
            protoWriter.writeBytes(browseResponseV2.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(BrowseResponseV2 browseResponseV2) {
            int i;
            int i2;
            int i3;
            int i4;
            VideoRecommendMore videoRecommendMore = browseResponseV2.more;
            int i5 = 0;
            if (videoRecommendMore != null) {
                i = VideoRecommendMore.ADAPTER.encodedSizeWithTag(8, videoRecommendMore);
            } else {
                i = 0;
            }
            BrowseContentV2 browseContentV2 = browseResponseV2.content;
            if (browseContentV2 != null) {
                i2 = BrowseContentV2.ADAPTER.encodedSizeWithTag(9, browseContentV2);
            } else {
                i2 = 0;
            }
            int i6 = i + i2;
            ContinuationContent continuationContent = browseResponseV2.continuation;
            if (continuationContent != null) {
                i3 = ContinuationContent.ADAPTER.encodedSizeWithTag(10, continuationContent);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            WatchContent watchContent = browseResponseV2.watch;
            if (watchContent != null) {
                i4 = WatchContent.ADAPTER.encodedSizeWithTag(7, watchContent);
            } else {
                i4 = 0;
            }
            int i8 = i7 + i4;
            SecondaryContent secondaryContent = browseResponseV2.second;
            if (secondaryContent != null) {
                i5 = SecondaryContent.ADAPTER.encodedSizeWithTag(13, secondaryContent);
            }
            return i8 + i5 + browseResponseV2.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public BrowseResponseV2 redact(BrowseResponseV2 browseResponseV2) {
            Builder newBuilder = browseResponseV2.newBuilder();
            VideoRecommendMore videoRecommendMore = newBuilder.more;
            if (videoRecommendMore != null) {
                newBuilder.more = VideoRecommendMore.ADAPTER.redact(videoRecommendMore);
            }
            BrowseContentV2 browseContentV2 = newBuilder.content;
            if (browseContentV2 != null) {
                newBuilder.content = BrowseContentV2.ADAPTER.redact(browseContentV2);
            }
            ContinuationContent continuationContent = newBuilder.continuation;
            if (continuationContent != null) {
                newBuilder.continuation = ContinuationContent.ADAPTER.redact(continuationContent);
            }
            WatchContent watchContent = newBuilder.watch;
            if (watchContent != null) {
                newBuilder.watch = WatchContent.ADAPTER.redact(watchContent);
            }
            SecondaryContent secondaryContent = newBuilder.second;
            if (secondaryContent != null) {
                newBuilder.second = SecondaryContent.ADAPTER.redact(secondaryContent);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public BrowseResponseV2(VideoRecommendMore videoRecommendMore, BrowseContentV2 browseContentV2, ContinuationContent continuationContent, WatchContent watchContent, SecondaryContent secondaryContent) {
        this(videoRecommendMore, browseContentV2, continuationContent, watchContent, secondaryContent, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrowseResponseV2)) {
            return false;
        }
        BrowseResponseV2 browseResponseV2 = (BrowseResponseV2) obj;
        if (unknownFields().equals(browseResponseV2.unknownFields()) && Internal.equals(this.more, browseResponseV2.more) && Internal.equals(this.content, browseResponseV2.content) && Internal.equals(this.continuation, browseResponseV2.continuation) && Internal.equals(this.watch, browseResponseV2.watch) && Internal.equals(this.second, browseResponseV2.second)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.hashCode;
        if (i5 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            VideoRecommendMore videoRecommendMore = this.more;
            int i6 = 0;
            if (videoRecommendMore != null) {
                i = videoRecommendMore.hashCode();
            } else {
                i = 0;
            }
            int i7 = (hashCode + i) * 37;
            BrowseContentV2 browseContentV2 = this.content;
            if (browseContentV2 != null) {
                i2 = browseContentV2.hashCode();
            } else {
                i2 = 0;
            }
            int i8 = (i7 + i2) * 37;
            ContinuationContent continuationContent = this.continuation;
            if (continuationContent != null) {
                i3 = continuationContent.hashCode();
            } else {
                i3 = 0;
            }
            int i9 = (i8 + i3) * 37;
            WatchContent watchContent = this.watch;
            if (watchContent != null) {
                i4 = watchContent.hashCode();
            } else {
                i4 = 0;
            }
            int i10 = (i9 + i4) * 37;
            SecondaryContent secondaryContent = this.second;
            if (secondaryContent != null) {
                i6 = secondaryContent.hashCode();
            }
            int i11 = i10 + i6;
            this.hashCode = i11;
            return i11;
        }
        return i5;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.more != null) {
            sb.append(", more=");
            sb.append(this.more);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.continuation != null) {
            sb.append(", continuation=");
            sb.append(this.continuation);
        }
        if (this.watch != null) {
            sb.append(", watch=");
            sb.append(this.watch);
        }
        if (this.second != null) {
            sb.append(", second=");
            sb.append(this.second);
        }
        StringBuilder replace = sb.replace(0, 2, "BrowseResponseV2{");
        replace.append('}');
        return replace.toString();
    }

    public BrowseResponseV2(VideoRecommendMore videoRecommendMore, BrowseContentV2 browseContentV2, ContinuationContent continuationContent, WatchContent watchContent, SecondaryContent secondaryContent, ByteString byteString) {
        super(ADAPTER, byteString);
        this.more = videoRecommendMore;
        this.content = browseContentV2;
        this.continuation = continuationContent;
        this.watch = watchContent;
        this.second = secondaryContent;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.more = this.more;
        builder.content = this.content;
        builder.continuation = this.continuation;
        builder.watch = this.watch;
        builder.second = this.second;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
