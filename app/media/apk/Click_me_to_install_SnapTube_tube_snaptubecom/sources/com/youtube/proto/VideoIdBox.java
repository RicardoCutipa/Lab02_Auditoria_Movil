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
public final class VideoIdBox extends Message<VideoIdBox, Builder> {
    public static final ProtoAdapter<VideoIdBox> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.VideoIdBox$L1#ADAPTER", tag = 169495254)
    public final L1 l1;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<VideoIdBox, Builder> {
        public L1 l1;

        public Builder l1(L1 l1) {
            this.l1 = l1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public VideoIdBox build() {
            return new VideoIdBox(this.l1, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class L1 extends Message<L1, Builder> {
        public static final ProtoAdapter<L1> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.VideoIdBox$L1$L2#ADAPTER", tag = 200453700)
        public final L2 l2;
        @WireField(adapter = "com.youtube.proto.VideoIdBox$L1$L2#ADAPTER", tag = 267704595)
        public final L2 l22;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<L1, Builder> {
            public L2 l2;
            public L2 l22;

            public Builder l2(L2 l2) {
                this.l2 = l2;
                return this;
            }

            public Builder l22(L2 l2) {
                this.l22 = l2;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public L1 build() {
                return new L1(this.l2, this.l22, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class L2 extends Message<L2, Builder> {
            public static final ProtoAdapter<L2> ADAPTER = new a();
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.youtube.proto.VideoIdBox$L1$L2$L3#ADAPTER", tag = 1)
            public final L3 l3;

            /* loaded from: classes5.dex */
            public static final class Builder extends Message.Builder<L2, Builder> {
                public L3 l3;

                public Builder l3(L3 l3) {
                    this.l3 = l3;
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public L2 build() {
                    return new L2(this.l3, super.buildUnknownFields());
                }
            }

            /* loaded from: classes5.dex */
            public static final class L3 extends Message<L3, Builder> {
                public static final ProtoAdapter<L3> ADAPTER = new a();
                private static final long serialVersionUID = 0;
                @WireField(adapter = "com.youtube.proto.VideoIdBox$L1$L2$L3$L4#ADAPTER", tag = 48687757)
                public final L4 l4;

                /* loaded from: classes5.dex */
                public static final class Builder extends Message.Builder<L3, Builder> {
                    public L4 l4;

                    public Builder l4(L4 l4) {
                        this.l4 = l4;
                        return this;
                    }

                    @Override // com.squareup.wire.Message.Builder
                    public L3 build() {
                        return new L3(this.l4, super.buildUnknownFields());
                    }
                }

                /* loaded from: classes5.dex */
                public static final class L4 extends Message<L4, Builder> {
                    public static final ProtoAdapter<L4> ADAPTER = new a();
                    public static final String DEFAULT_VIDEOID = "";
                    private static final long serialVersionUID = 0;
                    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
                    public final String videoId;

                    /* loaded from: classes5.dex */
                    public static final class Builder extends Message.Builder<L4, Builder> {
                        public String videoId;

                        public Builder videoId(String str) {
                            this.videoId = str;
                            return this;
                        }

                        @Override // com.squareup.wire.Message.Builder
                        public L4 build() {
                            return new L4(this.videoId, super.buildUnknownFields());
                        }
                    }

                    /* loaded from: classes5.dex */
                    public static final class a extends ProtoAdapter {
                        public a() {
                            super(FieldEncoding.LENGTH_DELIMITED, L4.class);
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: a */
                        public L4 decode(ProtoReader protoReader) {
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
                        public void encode(ProtoWriter protoWriter, L4 l4) {
                            String str = l4.videoId;
                            if (str != null) {
                                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
                            }
                            protoWriter.writeBytes(l4.unknownFields());
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: c */
                        public int encodedSize(L4 l4) {
                            int i;
                            String str = l4.videoId;
                            if (str != null) {
                                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
                            } else {
                                i = 0;
                            }
                            return i + l4.unknownFields().size();
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: d */
                        public L4 redact(L4 l4) {
                            Builder newBuilder = l4.newBuilder();
                            newBuilder.clearUnknownFields();
                            return newBuilder.build();
                        }
                    }

                    public L4(String str) {
                        this(str, ByteString.EMPTY);
                    }

                    public boolean equals(Object obj) {
                        if (obj == this) {
                            return true;
                        }
                        if (!(obj instanceof L4)) {
                            return false;
                        }
                        L4 l4 = (L4) obj;
                        if (unknownFields().equals(l4.unknownFields()) && Internal.equals(this.videoId, l4.videoId)) {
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
                        StringBuilder replace = sb.replace(0, 2, "L4{");
                        replace.append('}');
                        return replace.toString();
                    }

                    public L4(String str, ByteString byteString) {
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
                        super(FieldEncoding.LENGTH_DELIMITED, L3.class);
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: a */
                    public L3 decode(ProtoReader protoReader) {
                        Builder builder = new Builder();
                        long beginMessage = protoReader.beginMessage();
                        while (true) {
                            int nextTag = protoReader.nextTag();
                            if (nextTag != -1) {
                                if (nextTag != 48687757) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.l4(L4.ADAPTER.decode(protoReader));
                                }
                            } else {
                                protoReader.endMessage(beginMessage);
                                return builder.build();
                            }
                        }
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: b */
                    public void encode(ProtoWriter protoWriter, L3 l3) {
                        L4 l4 = l3.l4;
                        if (l4 != null) {
                            L4.ADAPTER.encodeWithTag(protoWriter, 48687757, l4);
                        }
                        protoWriter.writeBytes(l3.unknownFields());
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: c */
                    public int encodedSize(L3 l3) {
                        int i;
                        L4 l4 = l3.l4;
                        if (l4 != null) {
                            i = L4.ADAPTER.encodedSizeWithTag(48687757, l4);
                        } else {
                            i = 0;
                        }
                        return i + l3.unknownFields().size();
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: d */
                    public L3 redact(L3 l3) {
                        Builder newBuilder = l3.newBuilder();
                        L4 l4 = newBuilder.l4;
                        if (l4 != null) {
                            newBuilder.l4 = L4.ADAPTER.redact(l4);
                        }
                        newBuilder.clearUnknownFields();
                        return newBuilder.build();
                    }
                }

                public L3(L4 l4) {
                    this(l4, ByteString.EMPTY);
                }

                public boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof L3)) {
                        return false;
                    }
                    L3 l3 = (L3) obj;
                    if (unknownFields().equals(l3.unknownFields()) && Internal.equals(this.l4, l3.l4)) {
                        return true;
                    }
                    return false;
                }

                public int hashCode() {
                    int i;
                    int i2 = this.hashCode;
                    if (i2 == 0) {
                        int hashCode = unknownFields().hashCode() * 37;
                        L4 l4 = this.l4;
                        if (l4 != null) {
                            i = l4.hashCode();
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
                    if (this.l4 != null) {
                        sb.append(", l4=");
                        sb.append(this.l4);
                    }
                    StringBuilder replace = sb.replace(0, 2, "L3{");
                    replace.append('}');
                    return replace.toString();
                }

                public L3(L4 l4, ByteString byteString) {
                    super(ADAPTER, byteString);
                    this.l4 = l4;
                }

                @Override // com.squareup.wire.Message
                public Builder newBuilder() {
                    Builder builder = new Builder();
                    builder.l4 = this.l4;
                    builder.addUnknownFields(unknownFields());
                    return builder;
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
                                builder.l3(L3.ADAPTER.decode(protoReader));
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
                    L3 l3 = l2.l3;
                    if (l3 != null) {
                        L3.ADAPTER.encodeWithTag(protoWriter, 1, l3);
                    }
                    protoWriter.writeBytes(l2.unknownFields());
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: c */
                public int encodedSize(L2 l2) {
                    int i;
                    L3 l3 = l2.l3;
                    if (l3 != null) {
                        i = L3.ADAPTER.encodedSizeWithTag(1, l3);
                    } else {
                        i = 0;
                    }
                    return i + l2.unknownFields().size();
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: d */
                public L2 redact(L2 l2) {
                    Builder newBuilder = l2.newBuilder();
                    L3 l3 = newBuilder.l3;
                    if (l3 != null) {
                        newBuilder.l3 = L3.ADAPTER.redact(l3);
                    }
                    newBuilder.clearUnknownFields();
                    return newBuilder.build();
                }
            }

            public L2(L3 l3) {
                this(l3, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof L2)) {
                    return false;
                }
                L2 l2 = (L2) obj;
                if (unknownFields().equals(l2.unknownFields()) && Internal.equals(this.l3, l2.l3)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                int i;
                int i2 = this.hashCode;
                if (i2 == 0) {
                    int hashCode = unknownFields().hashCode() * 37;
                    L3 l3 = this.l3;
                    if (l3 != null) {
                        i = l3.hashCode();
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
                if (this.l3 != null) {
                    sb.append(", l3=");
                    sb.append(this.l3);
                }
                StringBuilder replace = sb.replace(0, 2, "L2{");
                replace.append('}');
                return replace.toString();
            }

            public L2(L3 l3, ByteString byteString) {
                super(ADAPTER, byteString);
                this.l3 = l3;
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder builder = new Builder();
                builder.l3 = this.l3;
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
                        if (nextTag != 200453700) {
                            if (nextTag != 267704595) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.l22(L2.ADAPTER.decode(protoReader));
                            }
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
                    L2.ADAPTER.encodeWithTag(protoWriter, 200453700, l2);
                }
                L2 l22 = l1.l22;
                if (l22 != null) {
                    L2.ADAPTER.encodeWithTag(protoWriter, 267704595, l22);
                }
                protoWriter.writeBytes(l1.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(L1 l1) {
                int i;
                L2 l2 = l1.l2;
                int i2 = 0;
                if (l2 != null) {
                    i = L2.ADAPTER.encodedSizeWithTag(200453700, l2);
                } else {
                    i = 0;
                }
                L2 l22 = l1.l22;
                if (l22 != null) {
                    i2 = L2.ADAPTER.encodedSizeWithTag(267704595, l22);
                }
                return i + i2 + l1.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public L1 redact(L1 l1) {
                Builder newBuilder = l1.newBuilder();
                L2 l2 = newBuilder.l2;
                if (l2 != null) {
                    newBuilder.l2 = L2.ADAPTER.redact(l2);
                }
                L2 l22 = newBuilder.l22;
                if (l22 != null) {
                    newBuilder.l22 = L2.ADAPTER.redact(l22);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public L1(L2 l2, L2 l22) {
            this(l2, l22, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof L1)) {
                return false;
            }
            L1 l1 = (L1) obj;
            if (unknownFields().equals(l1.unknownFields()) && Internal.equals(this.l2, l1.l2) && Internal.equals(this.l22, l1.l22)) {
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
                int i3 = 0;
                if (l2 != null) {
                    i = l2.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                L2 l22 = this.l22;
                if (l22 != null) {
                    i3 = l22.hashCode();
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
            if (this.l2 != null) {
                sb.append(", l2=");
                sb.append(this.l2);
            }
            if (this.l22 != null) {
                sb.append(", l22=");
                sb.append(this.l22);
            }
            StringBuilder replace = sb.replace(0, 2, "L1{");
            replace.append('}');
            return replace.toString();
        }

        public L1(L2 l2, L2 l22, ByteString byteString) {
            super(ADAPTER, byteString);
            this.l2 = l2;
            this.l22 = l22;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.l2 = this.l2;
            builder.l22 = this.l22;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoIdBox.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public VideoIdBox decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, VideoIdBox videoIdBox) {
            L1 l1 = videoIdBox.l1;
            if (l1 != null) {
                L1.ADAPTER.encodeWithTag(protoWriter, 169495254, l1);
            }
            protoWriter.writeBytes(videoIdBox.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(VideoIdBox videoIdBox) {
            int i;
            L1 l1 = videoIdBox.l1;
            if (l1 != null) {
                i = L1.ADAPTER.encodedSizeWithTag(169495254, l1);
            } else {
                i = 0;
            }
            return i + videoIdBox.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public VideoIdBox redact(VideoIdBox videoIdBox) {
            Builder newBuilder = videoIdBox.newBuilder();
            L1 l1 = newBuilder.l1;
            if (l1 != null) {
                newBuilder.l1 = L1.ADAPTER.redact(l1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public VideoIdBox(L1 l1) {
        this(l1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoIdBox)) {
            return false;
        }
        VideoIdBox videoIdBox = (VideoIdBox) obj;
        if (unknownFields().equals(videoIdBox.unknownFields()) && Internal.equals(this.l1, videoIdBox.l1)) {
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
        StringBuilder replace = sb.replace(0, 2, "VideoIdBox{");
        replace.append('}');
        return replace.toString();
    }

    public VideoIdBox(L1 l1, ByteString byteString) {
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
