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
public final class PlaybackCookie extends Message<PlaybackCookie, Builder> {
    public static final ProtoAdapter<PlaybackCookie> ADAPTER = new a();
    public static final Integer DEFAULT_FIELD1 = 0;
    public static final Integer DEFAULT_FIELD2 = 0;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.FormatId#ADAPTER", tag = 8)
    public final FormatId audio_fmt;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer field1;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer field2;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.FormatId#ADAPTER", tag = 7)
    public final FormatId video_fmt;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<PlaybackCookie, Builder> {
        public FormatId audio_fmt;
        public Integer field1;
        public Integer field2;
        public FormatId video_fmt;

        public Builder audio_fmt(FormatId formatId) {
            this.audio_fmt = formatId;
            return this;
        }

        public Builder field1(Integer num) {
            this.field1 = num;
            return this;
        }

        public Builder field2(Integer num) {
            this.field2 = num;
            return this;
        }

        public Builder video_fmt(FormatId formatId) {
            this.video_fmt = formatId;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public PlaybackCookie build() {
            return new PlaybackCookie(this.field1, this.field2, this.video_fmt, this.audio_fmt, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaybackCookie.class, "type.googleapis.com/video_streaming.PlaybackCookie", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaybackCookie decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 7) {
                                if (nextTag != 8) {
                                    protoReader.readUnknownField(nextTag);
                                } else {
                                    builder.audio_fmt(FormatId.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.video_fmt(FormatId.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.field2(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.field1(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlaybackCookie playbackCookie) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, playbackCookie.field1);
            protoAdapter.encodeWithTag(protoWriter, 2, playbackCookie.field2);
            ProtoAdapter<FormatId> protoAdapter2 = FormatId.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 7, playbackCookie.video_fmt);
            protoAdapter2.encodeWithTag(protoWriter, 8, playbackCookie.audio_fmt);
            protoWriter.writeBytes(playbackCookie.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaybackCookie playbackCookie) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, playbackCookie.field1) + protoAdapter.encodedSizeWithTag(2, playbackCookie.field2);
            ProtoAdapter<FormatId> protoAdapter2 = FormatId.ADAPTER;
            return encodedSizeWithTag + protoAdapter2.encodedSizeWithTag(7, playbackCookie.video_fmt) + protoAdapter2.encodedSizeWithTag(8, playbackCookie.audio_fmt) + playbackCookie.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaybackCookie redact(PlaybackCookie playbackCookie) {
            Builder newBuilder = playbackCookie.newBuilder();
            FormatId formatId = newBuilder.video_fmt;
            if (formatId != null) {
                newBuilder.video_fmt = FormatId.ADAPTER.redact(formatId);
            }
            FormatId formatId2 = newBuilder.audio_fmt;
            if (formatId2 != null) {
                newBuilder.audio_fmt = FormatId.ADAPTER.redact(formatId2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaybackCookie(Integer num, Integer num2, FormatId formatId, FormatId formatId2) {
        this(num, num2, formatId, formatId2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaybackCookie)) {
            return false;
        }
        PlaybackCookie playbackCookie = (PlaybackCookie) obj;
        if (unknownFields().equals(playbackCookie.unknownFields()) && Internal.equals(this.field1, playbackCookie.field1) && Internal.equals(this.field2, playbackCookie.field2) && Internal.equals(this.video_fmt, playbackCookie.video_fmt) && Internal.equals(this.audio_fmt, playbackCookie.audio_fmt)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = this.hashCode;
        if (i4 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Integer num = this.field1;
            int i5 = 0;
            if (num != null) {
                i = num.hashCode();
            } else {
                i = 0;
            }
            int i6 = (hashCode + i) * 37;
            Integer num2 = this.field2;
            if (num2 != null) {
                i2 = num2.hashCode();
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 37;
            FormatId formatId = this.video_fmt;
            if (formatId != null) {
                i3 = formatId.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 37;
            FormatId formatId2 = this.audio_fmt;
            if (formatId2 != null) {
                i5 = formatId2.hashCode();
            }
            int i9 = i8 + i5;
            this.hashCode = i9;
            return i9;
        }
        return i4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.field1 != null) {
            sb.append(", field1=");
            sb.append(this.field1);
        }
        if (this.field2 != null) {
            sb.append(", field2=");
            sb.append(this.field2);
        }
        if (this.video_fmt != null) {
            sb.append(", video_fmt=");
            sb.append(this.video_fmt);
        }
        if (this.audio_fmt != null) {
            sb.append(", audio_fmt=");
            sb.append(this.audio_fmt);
        }
        StringBuilder replace = sb.replace(0, 2, "PlaybackCookie{");
        replace.append('}');
        return replace.toString();
    }

    public PlaybackCookie(Integer num, Integer num2, FormatId formatId, FormatId formatId2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.field1 = num;
        this.field2 = num2;
        this.video_fmt = formatId;
        this.audio_fmt = formatId2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.field1 = this.field1;
        builder.field2 = this.field2;
        builder.video_fmt = this.video_fmt;
        builder.audio_fmt = this.audio_fmt;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
