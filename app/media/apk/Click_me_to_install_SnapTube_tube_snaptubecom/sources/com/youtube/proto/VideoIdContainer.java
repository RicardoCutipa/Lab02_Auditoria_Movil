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
public final class VideoIdContainer extends Message<VideoIdContainer, Builder> {
    public static final ProtoAdapter<VideoIdContainer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.VideoIdContainer$L1#ADAPTER", tag = 169495254)
    public final L1 l1;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<VideoIdContainer, Builder> {
        public L1 l1;

        public Builder l1(L1 l1) {
            this.l1 = l1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public VideoIdContainer build() {
            return new VideoIdContainer(this.l1, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class L1 extends Message<L1, Builder> {
        public static final ProtoAdapter<L1> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.VideoIdContainer$L1$L2#ADAPTER", tag = 48687757)
        public final L2 l2;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<L1, Builder> {
            public L2 l2;

            public Builder l2(L2 l2) {
                this.l2 = l2;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public L1 build() {
                return new L1(this.l2, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class L2 extends Message<L2, Builder> {
            public static final ProtoAdapter<L2> ADAPTER = new a();
            public static final String DEFAULT_VIDEOID = "";
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
            public final String videoId;

            /* loaded from: classes5.dex */
            public static final class Builder extends Message.Builder<L2, Builder> {
                public String videoId;

                public Builder videoId(String str) {
                    this.videoId = str;
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public L2 build() {
                    return new L2(this.videoId, super.buildUnknownFields());
                }
            }

            /* loaded from: classes5.dex */
            public static final class a extends ProtoAdapter {
                public a() {
                    super(FieldEncoding.LENGTH_DELIMITED, L2.class);
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: a */
                public L2 decode(ProtoReader protoReader) {
                    Builder builder = new Builder();
                    long beginMessage = protoReader.beginMessage();
                    while (true) {
                        int nextTag = protoReader.nextTag();
                        if (nextTag != -1) {
                            if (nextTag != 1) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.videoId(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            protoReader.endMessage(beginMessage);
                            return builder.build();
                        }
                    }
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: b */
                public void encode(ProtoWriter protoWriter, L2 l2) {
                    String str = l2.videoId;
                    if (str != null) {
                        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
                    }
                    protoWriter.writeBytes(l2.unknownFields());
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: c */
                public int encodedSize(L2 l2) {
                    int i;
                    String str = l2.videoId;
                    if (str != null) {
                        i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
                    } else {
                        i = 0;
                    }
                    return i + l2.unknownFields().size();
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: d */
                public L2 redact(L2 l2) {
                    Builder newBuilder = l2.newBuilder();
                    newBuilder.clearUnknownFields();
                    return newBuilder.build();
                }
            }

            public L2(String str) {
                this(str, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof L2)) {
                    return false;
                }
                L2 l2 = (L2) obj;
                if (unknownFields().equals(l2.unknownFields()) && Internal.equals(this.videoId, l2.videoId)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                int i;
                int i2 = this.hashCode;
                if (i2 == 0) {
                    int hashCode = unknownFields().hashCode() * 37;
                    String str = this.videoId;
                    if (str != null) {
                        i = str.hashCode();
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
                if (this.videoId != null) {
                    sb.append(", videoId=");
                    sb.append(this.videoId);
                }
                StringBuilder replace = sb.replace(0, 2, "L2{");
                replace.append('}');
                return replace.toString();
            }

            public L2(String str, ByteString byteString) {
                super(ADAPTER, byteString);
                this.videoId = str;
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder builder = new Builder();
                builder.videoId = this.videoId;
                builder.addUnknownFields(unknownFields());
                return builder;
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, L1.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public L1 decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 48687757) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.l2(L2.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, L1 l1) {
                L2 l2 = l1.l2;
                if (l2 != null) {
                    L2.ADAPTER.encodeWithTag(protoWriter, 48687757, l2);
                }
                protoWriter.writeBytes(l1.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(L1 l1) {
                int i;
                L2 l2 = l1.l2;
                if (l2 != null) {
                    i = L2.ADAPTER.encodedSizeWithTag(48687757, l2);
                } else {
                    i = 0;
                }
                return i + l1.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public L1 redact(L1 l1) {
                Builder newBuilder = l1.newBuilder();
                L2 l2 = newBuilder.l2;
                if (l2 != null) {
                    newBuilder.l2 = L2.ADAPTER.redact(l2);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public L1(L2 l2) {
            this(l2, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof L1)) {
                return false;
            }
            L1 l1 = (L1) obj;
            if (unknownFields().equals(l1.unknownFields()) && Internal.equals(this.l2, l1.l2)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                L2 l2 = this.l2;
                if (l2 != null) {
                    i = l2.hashCode();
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
            if (this.l2 != null) {
                sb.append(", l2=");
                sb.append(this.l2);
            }
            StringBuilder replace = sb.replace(0, 2, "L1{");
            replace.append('}');
            return replace.toString();
        }

        public L1(L2 l2, ByteString byteString) {
            super(ADAPTER, byteString);
            this.l2 = l2;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.l2 = this.l2;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoIdContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public VideoIdContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 169495254) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.l1(L1.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, VideoIdContainer videoIdContainer) {
            L1 l1 = videoIdContainer.l1;
            if (l1 != null) {
                L1.ADAPTER.encodeWithTag(protoWriter, 169495254, l1);
            }
            protoWriter.writeBytes(videoIdContainer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(VideoIdContainer videoIdContainer) {
            int i;
            L1 l1 = videoIdContainer.l1;
            if (l1 != null) {
                i = L1.ADAPTER.encodedSizeWithTag(169495254, l1);
            } else {
                i = 0;
            }
            return i + videoIdContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public VideoIdContainer redact(VideoIdContainer videoIdContainer) {
            Builder newBuilder = videoIdContainer.newBuilder();
            L1 l1 = newBuilder.l1;
            if (l1 != null) {
                newBuilder.l1 = L1.ADAPTER.redact(l1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public VideoIdContainer(L1 l1) {
        this(l1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoIdContainer)) {
            return false;
        }
        VideoIdContainer videoIdContainer = (VideoIdContainer) obj;
        if (unknownFields().equals(videoIdContainer.unknownFields()) && Internal.equals(this.l1, videoIdContainer.l1)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            L1 l1 = this.l1;
            if (l1 != null) {
                i = l1.hashCode();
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
        if (this.l1 != null) {
            sb.append(", l1=");
            sb.append(this.l1);
        }
        StringBuilder replace = sb.replace(0, 2, "VideoIdContainer{");
        replace.append('}');
        return replace.toString();
    }

    public VideoIdContainer(L1 l1, ByteString byteString) {
        super(ADAPTER, byteString);
        this.l1 = l1;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.l1 = this.l1;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
