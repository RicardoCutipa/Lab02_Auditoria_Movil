package com.mobiuspace.youtube.ump.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
/* loaded from: classes3.dex */
public final class PlaybackStartPolicy extends Message<PlaybackStartPolicy, Builder> {
    public static final ProtoAdapter<PlaybackStartPolicy> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.PlaybackStartPolicy$ReadaheadPolicy#ADAPTER", tag = 2)
    public final ReadaheadPolicy resume_min_readahead_policy;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.PlaybackStartPolicy$ReadaheadPolicy#ADAPTER", tag = 1)
    public final ReadaheadPolicy start_min_readahead_policy;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<PlaybackStartPolicy, Builder> {
        public ReadaheadPolicy resume_min_readahead_policy;
        public ReadaheadPolicy start_min_readahead_policy;

        public Builder resume_min_readahead_policy(ReadaheadPolicy readaheadPolicy) {
            this.resume_min_readahead_policy = readaheadPolicy;
            return this;
        }

        public Builder start_min_readahead_policy(ReadaheadPolicy readaheadPolicy) {
            this.start_min_readahead_policy = readaheadPolicy;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public PlaybackStartPolicy build() {
            return new PlaybackStartPolicy(this.start_min_readahead_policy, this.resume_min_readahead_policy, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class ReadaheadPolicy extends Message<ReadaheadPolicy, Builder> {
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
        public final Integer min_bandwidth_bytes_per_sec;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
        public final Integer min_readahead_ms;
        public static final ProtoAdapter<ReadaheadPolicy> ADAPTER = new a();
        public static final Integer DEFAULT_MIN_READAHEAD_MS = 0;
        public static final Integer DEFAULT_MIN_BANDWIDTH_BYTES_PER_SEC = 0;

        /* loaded from: classes3.dex */
        public static final class Builder extends Message.Builder<ReadaheadPolicy, Builder> {
            public Integer min_bandwidth_bytes_per_sec;
            public Integer min_readahead_ms;

            public Builder min_bandwidth_bytes_per_sec(Integer num) {
                this.min_bandwidth_bytes_per_sec = num;
                return this;
            }

            public Builder min_readahead_ms(Integer num) {
                this.min_readahead_ms = num;
                return this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.Message.Builder
            public ReadaheadPolicy build() {
                return new ReadaheadPolicy(this.min_readahead_ms, this.min_bandwidth_bytes_per_sec, super.buildUnknownFields());
            }
        }

        /* loaded from: classes3.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, ReadaheadPolicy.class, "type.googleapis.com/video_streaming.PlaybackStartPolicy.ReadaheadPolicy", Syntax.PROTO_2, (Object) null);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public ReadaheadPolicy decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 2) {
                                protoReader.readUnknownField(nextTag);
                            } else {
                                builder.min_readahead_ms(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.min_bandwidth_bytes_per_sec(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, ReadaheadPolicy readaheadPolicy) {
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
                protoAdapter.encodeWithTag(protoWriter, 2, readaheadPolicy.min_readahead_ms);
                protoAdapter.encodeWithTag(protoWriter, 1, readaheadPolicy.min_bandwidth_bytes_per_sec);
                protoWriter.writeBytes(readaheadPolicy.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(ReadaheadPolicy readaheadPolicy) {
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
                return protoAdapter.encodedSizeWithTag(2, readaheadPolicy.min_readahead_ms) + protoAdapter.encodedSizeWithTag(1, readaheadPolicy.min_bandwidth_bytes_per_sec) + readaheadPolicy.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public ReadaheadPolicy redact(ReadaheadPolicy readaheadPolicy) {
                Builder newBuilder = readaheadPolicy.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public ReadaheadPolicy(Integer num, Integer num2) {
            this(num, num2, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ReadaheadPolicy)) {
                return false;
            }
            ReadaheadPolicy readaheadPolicy = (ReadaheadPolicy) obj;
            if (unknownFields().equals(readaheadPolicy.unknownFields()) && Internal.equals(this.min_readahead_ms, readaheadPolicy.min_readahead_ms) && Internal.equals(this.min_bandwidth_bytes_per_sec, readaheadPolicy.min_bandwidth_bytes_per_sec)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                Integer num = this.min_readahead_ms;
                int i3 = 0;
                if (num != null) {
                    i = num.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                Integer num2 = this.min_bandwidth_bytes_per_sec;
                if (num2 != null) {
                    i3 = num2.hashCode();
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
            if (this.min_readahead_ms != null) {
                sb.append(", min_readahead_ms=");
                sb.append(this.min_readahead_ms);
            }
            if (this.min_bandwidth_bytes_per_sec != null) {
                sb.append(", min_bandwidth_bytes_per_sec=");
                sb.append(this.min_bandwidth_bytes_per_sec);
            }
            StringBuilder replace = sb.replace(0, 2, "ReadaheadPolicy{");
            replace.append('}');
            return replace.toString();
        }

        public ReadaheadPolicy(Integer num, Integer num2, ByteString byteString) {
            super(ADAPTER, byteString);
            this.min_readahead_ms = num;
            this.min_bandwidth_bytes_per_sec = num2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.min_readahead_ms = this.min_readahead_ms;
            builder.min_bandwidth_bytes_per_sec = this.min_bandwidth_bytes_per_sec;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaybackStartPolicy.class, "type.googleapis.com/video_streaming.PlaybackStartPolicy", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaybackStartPolicy decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            protoReader.readUnknownField(nextTag);
                        } else {
                            builder.resume_min_readahead_policy(ReadaheadPolicy.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.start_min_readahead_policy(ReadaheadPolicy.ADAPTER.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlaybackStartPolicy playbackStartPolicy) {
            ProtoAdapter<ReadaheadPolicy> protoAdapter = ReadaheadPolicy.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 1, playbackStartPolicy.start_min_readahead_policy);
            protoAdapter.encodeWithTag(protoWriter, 2, playbackStartPolicy.resume_min_readahead_policy);
            protoWriter.writeBytes(playbackStartPolicy.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaybackStartPolicy playbackStartPolicy) {
            ProtoAdapter<ReadaheadPolicy> protoAdapter = ReadaheadPolicy.ADAPTER;
            return protoAdapter.encodedSizeWithTag(1, playbackStartPolicy.start_min_readahead_policy) + protoAdapter.encodedSizeWithTag(2, playbackStartPolicy.resume_min_readahead_policy) + playbackStartPolicy.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaybackStartPolicy redact(PlaybackStartPolicy playbackStartPolicy) {
            Builder newBuilder = playbackStartPolicy.newBuilder();
            ReadaheadPolicy readaheadPolicy = newBuilder.start_min_readahead_policy;
            if (readaheadPolicy != null) {
                newBuilder.start_min_readahead_policy = ReadaheadPolicy.ADAPTER.redact(readaheadPolicy);
            }
            ReadaheadPolicy readaheadPolicy2 = newBuilder.resume_min_readahead_policy;
            if (readaheadPolicy2 != null) {
                newBuilder.resume_min_readahead_policy = ReadaheadPolicy.ADAPTER.redact(readaheadPolicy2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaybackStartPolicy(ReadaheadPolicy readaheadPolicy, ReadaheadPolicy readaheadPolicy2) {
        this(readaheadPolicy, readaheadPolicy2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaybackStartPolicy)) {
            return false;
        }
        PlaybackStartPolicy playbackStartPolicy = (PlaybackStartPolicy) obj;
        if (unknownFields().equals(playbackStartPolicy.unknownFields()) && Internal.equals(this.start_min_readahead_policy, playbackStartPolicy.start_min_readahead_policy) && Internal.equals(this.resume_min_readahead_policy, playbackStartPolicy.resume_min_readahead_policy)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ReadaheadPolicy readaheadPolicy = this.start_min_readahead_policy;
            int i3 = 0;
            if (readaheadPolicy != null) {
                i = readaheadPolicy.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            ReadaheadPolicy readaheadPolicy2 = this.resume_min_readahead_policy;
            if (readaheadPolicy2 != null) {
                i3 = readaheadPolicy2.hashCode();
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
        if (this.start_min_readahead_policy != null) {
            sb.append(", start_min_readahead_policy=");
            sb.append(this.start_min_readahead_policy);
        }
        if (this.resume_min_readahead_policy != null) {
            sb.append(", resume_min_readahead_policy=");
            sb.append(this.resume_min_readahead_policy);
        }
        StringBuilder replace = sb.replace(0, 2, "PlaybackStartPolicy{");
        replace.append('}');
        return replace.toString();
    }

    public PlaybackStartPolicy(ReadaheadPolicy readaheadPolicy, ReadaheadPolicy readaheadPolicy2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.start_min_readahead_policy = readaheadPolicy;
        this.resume_min_readahead_policy = readaheadPolicy2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.start_min_readahead_policy = this.start_min_readahead_policy;
        builder.resume_min_readahead_policy = this.resume_min_readahead_policy;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
