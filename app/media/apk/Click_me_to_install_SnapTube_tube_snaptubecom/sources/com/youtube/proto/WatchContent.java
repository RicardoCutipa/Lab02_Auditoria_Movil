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
public final class WatchContent extends Message<WatchContent, Builder> {
    public static final ProtoAdapter<WatchContent> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.WatchContent$Level1#ADAPTER", tag = 51779735)
    public final Level1 l1;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<WatchContent, Builder> {
        public Level1 l1;

        public Builder l1(Level1 level1) {
            this.l1 = level1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public WatchContent build() {
            return new WatchContent(this.l1, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class Level1 extends Message<Level1, Builder> {
        public static final ProtoAdapter<Level1> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.WatchContent$Level1$Level2#ADAPTER", tag = 1)
        public final Level2 l2;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<Level1, Builder> {
            public Level2 l2;

            public Builder l2(Level2 level2) {
                this.l2 = level2;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public Level1 build() {
                return new Level1(this.l2, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class Level2 extends Message<Level2, Builder> {
            public static final ProtoAdapter<Level2> ADAPTER = new a();
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.youtube.proto.SectionListRenderer#ADAPTER", tag = 49399797)
            public final SectionListRenderer list;

            /* loaded from: classes5.dex */
            public static final class Builder extends Message.Builder<Level2, Builder> {
                public SectionListRenderer list;

                public Builder list(SectionListRenderer sectionListRenderer) {
                    this.list = sectionListRenderer;
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public Level2 build() {
                    return new Level2(this.list, super.buildUnknownFields());
                }
            }

            /* loaded from: classes5.dex */
            public static final class a extends ProtoAdapter {
                public a() {
                    super(FieldEncoding.LENGTH_DELIMITED, Level2.class);
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: a */
                public Level2 decode(ProtoReader protoReader) {
                    Builder builder = new Builder();
                    long beginMessage = protoReader.beginMessage();
                    while (true) {
                        int nextTag = protoReader.nextTag();
                        if (nextTag != -1) {
                            if (nextTag != 49399797) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.list(SectionListRenderer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            protoReader.endMessage(beginMessage);
                            return builder.build();
                        }
                    }
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: b */
                public void encode(ProtoWriter protoWriter, Level2 level2) {
                    SectionListRenderer sectionListRenderer = level2.list;
                    if (sectionListRenderer != null) {
                        SectionListRenderer.ADAPTER.encodeWithTag(protoWriter, 49399797, sectionListRenderer);
                    }
                    protoWriter.writeBytes(level2.unknownFields());
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: c */
                public int encodedSize(Level2 level2) {
                    int i;
                    SectionListRenderer sectionListRenderer = level2.list;
                    if (sectionListRenderer != null) {
                        i = SectionListRenderer.ADAPTER.encodedSizeWithTag(49399797, sectionListRenderer);
                    } else {
                        i = 0;
                    }
                    return i + level2.unknownFields().size();
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: d */
                public Level2 redact(Level2 level2) {
                    Builder newBuilder = level2.newBuilder();
                    SectionListRenderer sectionListRenderer = newBuilder.list;
                    if (sectionListRenderer != null) {
                        newBuilder.list = SectionListRenderer.ADAPTER.redact(sectionListRenderer);
                    }
                    newBuilder.clearUnknownFields();
                    return newBuilder.build();
                }
            }

            public Level2(SectionListRenderer sectionListRenderer) {
                this(sectionListRenderer, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Level2)) {
                    return false;
                }
                Level2 level2 = (Level2) obj;
                if (unknownFields().equals(level2.unknownFields()) && Internal.equals(this.list, level2.list)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                int i;
                int i2 = this.hashCode;
                if (i2 == 0) {
                    int hashCode = unknownFields().hashCode() * 37;
                    SectionListRenderer sectionListRenderer = this.list;
                    if (sectionListRenderer != null) {
                        i = sectionListRenderer.hashCode();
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
                if (this.list != null) {
                    sb.append(", list=");
                    sb.append(this.list);
                }
                StringBuilder replace = sb.replace(0, 2, "Level2{");
                replace.append('}');
                return replace.toString();
            }

            public Level2(SectionListRenderer sectionListRenderer, ByteString byteString) {
                super(ADAPTER, byteString);
                this.list = sectionListRenderer;
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder builder = new Builder();
                builder.list = this.list;
                builder.addUnknownFields(unknownFields());
                return builder;
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, Level1.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public Level1 decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.l2(Level2.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, Level1 level1) {
                Level2 level2 = level1.l2;
                if (level2 != null) {
                    Level2.ADAPTER.encodeWithTag(protoWriter, 1, level2);
                }
                protoWriter.writeBytes(level1.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Level1 level1) {
                int i;
                Level2 level2 = level1.l2;
                if (level2 != null) {
                    i = Level2.ADAPTER.encodedSizeWithTag(1, level2);
                } else {
                    i = 0;
                }
                return i + level1.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Level1 redact(Level1 level1) {
                Builder newBuilder = level1.newBuilder();
                Level2 level2 = newBuilder.l2;
                if (level2 != null) {
                    newBuilder.l2 = Level2.ADAPTER.redact(level2);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Level1(Level2 level2) {
            this(level2, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Level1)) {
                return false;
            }
            Level1 level1 = (Level1) obj;
            if (unknownFields().equals(level1.unknownFields()) && Internal.equals(this.l2, level1.l2)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                Level2 level2 = this.l2;
                if (level2 != null) {
                    i = level2.hashCode();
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
            StringBuilder replace = sb.replace(0, 2, "Level1{");
            replace.append('}');
            return replace.toString();
        }

        public Level1(Level2 level2, ByteString byteString) {
            super(ADAPTER, byteString);
            this.l2 = level2;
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
            super(FieldEncoding.LENGTH_DELIMITED, WatchContent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public WatchContent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 51779735) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.l1(Level1.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, WatchContent watchContent) {
            Level1 level1 = watchContent.l1;
            if (level1 != null) {
                Level1.ADAPTER.encodeWithTag(protoWriter, 51779735, level1);
            }
            protoWriter.writeBytes(watchContent.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(WatchContent watchContent) {
            int i;
            Level1 level1 = watchContent.l1;
            if (level1 != null) {
                i = Level1.ADAPTER.encodedSizeWithTag(51779735, level1);
            } else {
                i = 0;
            }
            return i + watchContent.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public WatchContent redact(WatchContent watchContent) {
            Builder newBuilder = watchContent.newBuilder();
            Level1 level1 = newBuilder.l1;
            if (level1 != null) {
                newBuilder.l1 = Level1.ADAPTER.redact(level1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public WatchContent(Level1 level1) {
        this(level1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchContent)) {
            return false;
        }
        WatchContent watchContent = (WatchContent) obj;
        if (unknownFields().equals(watchContent.unknownFields()) && Internal.equals(this.l1, watchContent.l1)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Level1 level1 = this.l1;
            if (level1 != null) {
                i = level1.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "WatchContent{");
        replace.append('}');
        return replace.toString();
    }

    public WatchContent(Level1 level1, ByteString byteString) {
        super(ADAPTER, byteString);
        this.l1 = level1;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.l1 = this.l1;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
