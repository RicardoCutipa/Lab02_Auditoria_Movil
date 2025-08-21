package com.mobiuspace.youtube.ump.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes3.dex */
public final class MediaCapabilities extends Message<MediaCapabilities, Builder> {
    public static final ProtoAdapter<MediaCapabilities> ADAPTER = new a();
    public static final Integer DEFAULT_HDR_MODE_BITMASK = 0;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.MediaCapabilities$AudioFormatCapability#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<AudioFormatCapability> audio_format_capabilities;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer hdr_mode_bitmask;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.MediaCapabilities$VideoFormatCapability#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<VideoFormatCapability> video_format_capabilities;

    /* loaded from: classes3.dex */
    public static final class AudioFormatCapability extends Message<AudioFormatCapability, Builder> {
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
        public final Integer audio_codec;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
        public final Integer max_bitrate_bps;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
        public final Integer num_channels;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
        public final Integer spatial_capability_bitmask;
        public static final ProtoAdapter<AudioFormatCapability> ADAPTER = new a();
        public static final Integer DEFAULT_AUDIO_CODEC = 0;
        public static final Integer DEFAULT_NUM_CHANNELS = 0;
        public static final Integer DEFAULT_MAX_BITRATE_BPS = 0;
        public static final Integer DEFAULT_SPATIAL_CAPABILITY_BITMASK = 0;

        /* loaded from: classes3.dex */
        public static final class Builder extends Message.Builder<AudioFormatCapability, Builder> {
            public Integer audio_codec;
            public Integer max_bitrate_bps;
            public Integer num_channels;
            public Integer spatial_capability_bitmask;

            public Builder audio_codec(Integer num) {
                this.audio_codec = num;
                return this;
            }

            public Builder max_bitrate_bps(Integer num) {
                this.max_bitrate_bps = num;
                return this;
            }

            public Builder num_channels(Integer num) {
                this.num_channels = num;
                return this;
            }

            public Builder spatial_capability_bitmask(Integer num) {
                this.spatial_capability_bitmask = num;
                return this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.Message.Builder
            public AudioFormatCapability build() {
                return new AudioFormatCapability(this.audio_codec, this.num_channels, this.max_bitrate_bps, this.spatial_capability_bitmask, super.buildUnknownFields());
            }
        }

        /* loaded from: classes3.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, AudioFormatCapability.class, "type.googleapis.com/video_streaming.MediaCapabilities.AudioFormatCapability", Syntax.PROTO_2, (Object) null);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public AudioFormatCapability decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 2) {
                                if (nextTag != 3) {
                                    if (nextTag != 6) {
                                        protoReader.readUnknownField(nextTag);
                                    } else {
                                        builder.spatial_capability_bitmask(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.max_bitrate_bps(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.num_channels(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.audio_codec(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, AudioFormatCapability audioFormatCapability) {
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
                protoAdapter.encodeWithTag(protoWriter, 1, audioFormatCapability.audio_codec);
                protoAdapter.encodeWithTag(protoWriter, 2, audioFormatCapability.num_channels);
                protoAdapter.encodeWithTag(protoWriter, 3, audioFormatCapability.max_bitrate_bps);
                protoAdapter.encodeWithTag(protoWriter, 6, audioFormatCapability.spatial_capability_bitmask);
                protoWriter.writeBytes(audioFormatCapability.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(AudioFormatCapability audioFormatCapability) {
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
                return protoAdapter.encodedSizeWithTag(1, audioFormatCapability.audio_codec) + protoAdapter.encodedSizeWithTag(2, audioFormatCapability.num_channels) + protoAdapter.encodedSizeWithTag(3, audioFormatCapability.max_bitrate_bps) + protoAdapter.encodedSizeWithTag(6, audioFormatCapability.spatial_capability_bitmask) + audioFormatCapability.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public AudioFormatCapability redact(AudioFormatCapability audioFormatCapability) {
                Builder newBuilder = audioFormatCapability.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public AudioFormatCapability(Integer num, Integer num2, Integer num3, Integer num4) {
            this(num, num2, num3, num4, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AudioFormatCapability)) {
                return false;
            }
            AudioFormatCapability audioFormatCapability = (AudioFormatCapability) obj;
            if (unknownFields().equals(audioFormatCapability.unknownFields()) && Internal.equals(this.audio_codec, audioFormatCapability.audio_codec) && Internal.equals(this.num_channels, audioFormatCapability.num_channels) && Internal.equals(this.max_bitrate_bps, audioFormatCapability.max_bitrate_bps) && Internal.equals(this.spatial_capability_bitmask, audioFormatCapability.spatial_capability_bitmask)) {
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
                Integer num = this.audio_codec;
                int i5 = 0;
                if (num != null) {
                    i = num.hashCode();
                } else {
                    i = 0;
                }
                int i6 = (hashCode + i) * 37;
                Integer num2 = this.num_channels;
                if (num2 != null) {
                    i2 = num2.hashCode();
                } else {
                    i2 = 0;
                }
                int i7 = (i6 + i2) * 37;
                Integer num3 = this.max_bitrate_bps;
                if (num3 != null) {
                    i3 = num3.hashCode();
                } else {
                    i3 = 0;
                }
                int i8 = (i7 + i3) * 37;
                Integer num4 = this.spatial_capability_bitmask;
                if (num4 != null) {
                    i5 = num4.hashCode();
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
            if (this.audio_codec != null) {
                sb.append(", audio_codec=");
                sb.append(this.audio_codec);
            }
            if (this.num_channels != null) {
                sb.append(", num_channels=");
                sb.append(this.num_channels);
            }
            if (this.max_bitrate_bps != null) {
                sb.append(", max_bitrate_bps=");
                sb.append(this.max_bitrate_bps);
            }
            if (this.spatial_capability_bitmask != null) {
                sb.append(", spatial_capability_bitmask=");
                sb.append(this.spatial_capability_bitmask);
            }
            StringBuilder replace = sb.replace(0, 2, "AudioFormatCapability{");
            replace.append('}');
            return replace.toString();
        }

        public AudioFormatCapability(Integer num, Integer num2, Integer num3, Integer num4, ByteString byteString) {
            super(ADAPTER, byteString);
            this.audio_codec = num;
            this.num_channels = num2;
            this.max_bitrate_bps = num3;
            this.spatial_capability_bitmask = num4;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.audio_codec = this.audio_codec;
            builder.num_channels = this.num_channels;
            builder.max_bitrate_bps = this.max_bitrate_bps;
            builder.spatial_capability_bitmask = this.spatial_capability_bitmask;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<MediaCapabilities, Builder> {
        public Integer hdr_mode_bitmask;
        public List<VideoFormatCapability> video_format_capabilities = Internal.newMutableList();
        public List<AudioFormatCapability> audio_format_capabilities = Internal.newMutableList();

        public Builder audio_format_capabilities(List<AudioFormatCapability> list) {
            Internal.checkElementsNotNull(list);
            this.audio_format_capabilities = list;
            return this;
        }

        public Builder hdr_mode_bitmask(Integer num) {
            this.hdr_mode_bitmask = num;
            return this;
        }

        public Builder video_format_capabilities(List<VideoFormatCapability> list) {
            Internal.checkElementsNotNull(list);
            this.video_format_capabilities = list;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public MediaCapabilities build() {
            return new MediaCapabilities(this.video_format_capabilities, this.audio_format_capabilities, this.hdr_mode_bitmask, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class VideoFormatCapability extends Message<VideoFormatCapability, Builder> {
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
        public final Boolean is_10_bit_supported;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
        public final Integer max_bitrate_bps;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
        public final Integer max_framerate;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
        public final Integer max_height;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
        public final Integer max_width;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
        public final Integer video_codec;
        public static final ProtoAdapter<VideoFormatCapability> ADAPTER = new a();
        public static final Integer DEFAULT_VIDEO_CODEC = 0;
        public static final Integer DEFAULT_MAX_HEIGHT = 0;
        public static final Integer DEFAULT_MAX_WIDTH = 0;
        public static final Integer DEFAULT_MAX_FRAMERATE = 0;
        public static final Integer DEFAULT_MAX_BITRATE_BPS = 0;
        public static final Boolean DEFAULT_IS_10_BIT_SUPPORTED = Boolean.FALSE;

        /* loaded from: classes3.dex */
        public static final class Builder extends Message.Builder<VideoFormatCapability, Builder> {
            public Boolean is_10_bit_supported;
            public Integer max_bitrate_bps;
            public Integer max_framerate;
            public Integer max_height;
            public Integer max_width;
            public Integer video_codec;

            public Builder is_10_bit_supported(Boolean bool) {
                this.is_10_bit_supported = bool;
                return this;
            }

            public Builder max_bitrate_bps(Integer num) {
                this.max_bitrate_bps = num;
                return this;
            }

            public Builder max_framerate(Integer num) {
                this.max_framerate = num;
                return this;
            }

            public Builder max_height(Integer num) {
                this.max_height = num;
                return this;
            }

            public Builder max_width(Integer num) {
                this.max_width = num;
                return this;
            }

            public Builder video_codec(Integer num) {
                this.video_codec = num;
                return this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.Message.Builder
            public VideoFormatCapability build() {
                return new VideoFormatCapability(this.video_codec, this.max_height, this.max_width, this.max_framerate, this.max_bitrate_bps, this.is_10_bit_supported, super.buildUnknownFields());
            }
        }

        /* loaded from: classes3.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, VideoFormatCapability.class, "type.googleapis.com/video_streaming.MediaCapabilities.VideoFormatCapability", Syntax.PROTO_2, (Object) null);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public VideoFormatCapability decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 15) {
                                if (nextTag != 3) {
                                    if (nextTag != 4) {
                                        if (nextTag != 11) {
                                            if (nextTag != 12) {
                                                protoReader.readUnknownField(nextTag);
                                            } else {
                                                builder.max_bitrate_bps(ProtoAdapter.INT32.decode(protoReader));
                                            }
                                        } else {
                                            builder.max_framerate(ProtoAdapter.INT32.decode(protoReader));
                                        }
                                    } else {
                                        builder.max_width(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.max_height(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.is_10_bit_supported(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.video_codec(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, VideoFormatCapability videoFormatCapability) {
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
                protoAdapter.encodeWithTag(protoWriter, 1, videoFormatCapability.video_codec);
                protoAdapter.encodeWithTag(protoWriter, 3, videoFormatCapability.max_height);
                protoAdapter.encodeWithTag(protoWriter, 4, videoFormatCapability.max_width);
                protoAdapter.encodeWithTag(protoWriter, 11, videoFormatCapability.max_framerate);
                protoAdapter.encodeWithTag(protoWriter, 12, videoFormatCapability.max_bitrate_bps);
                ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, videoFormatCapability.is_10_bit_supported);
                protoWriter.writeBytes(videoFormatCapability.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(VideoFormatCapability videoFormatCapability) {
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
                return protoAdapter.encodedSizeWithTag(1, videoFormatCapability.video_codec) + protoAdapter.encodedSizeWithTag(3, videoFormatCapability.max_height) + protoAdapter.encodedSizeWithTag(4, videoFormatCapability.max_width) + protoAdapter.encodedSizeWithTag(11, videoFormatCapability.max_framerate) + protoAdapter.encodedSizeWithTag(12, videoFormatCapability.max_bitrate_bps) + ProtoAdapter.BOOL.encodedSizeWithTag(15, videoFormatCapability.is_10_bit_supported) + videoFormatCapability.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public VideoFormatCapability redact(VideoFormatCapability videoFormatCapability) {
                Builder newBuilder = videoFormatCapability.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public VideoFormatCapability(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Boolean bool) {
            this(num, num2, num3, num4, num5, bool, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof VideoFormatCapability)) {
                return false;
            }
            VideoFormatCapability videoFormatCapability = (VideoFormatCapability) obj;
            if (unknownFields().equals(videoFormatCapability.unknownFields()) && Internal.equals(this.video_codec, videoFormatCapability.video_codec) && Internal.equals(this.max_height, videoFormatCapability.max_height) && Internal.equals(this.max_width, videoFormatCapability.max_width) && Internal.equals(this.max_framerate, videoFormatCapability.max_framerate) && Internal.equals(this.max_bitrate_bps, videoFormatCapability.max_bitrate_bps) && Internal.equals(this.is_10_bit_supported, videoFormatCapability.is_10_bit_supported)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6 = this.hashCode;
            if (i6 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                Integer num = this.video_codec;
                int i7 = 0;
                if (num != null) {
                    i = num.hashCode();
                } else {
                    i = 0;
                }
                int i8 = (hashCode + i) * 37;
                Integer num2 = this.max_height;
                if (num2 != null) {
                    i2 = num2.hashCode();
                } else {
                    i2 = 0;
                }
                int i9 = (i8 + i2) * 37;
                Integer num3 = this.max_width;
                if (num3 != null) {
                    i3 = num3.hashCode();
                } else {
                    i3 = 0;
                }
                int i10 = (i9 + i3) * 37;
                Integer num4 = this.max_framerate;
                if (num4 != null) {
                    i4 = num4.hashCode();
                } else {
                    i4 = 0;
                }
                int i11 = (i10 + i4) * 37;
                Integer num5 = this.max_bitrate_bps;
                if (num5 != null) {
                    i5 = num5.hashCode();
                } else {
                    i5 = 0;
                }
                int i12 = (i11 + i5) * 37;
                Boolean bool = this.is_10_bit_supported;
                if (bool != null) {
                    i7 = bool.hashCode();
                }
                int i13 = i12 + i7;
                this.hashCode = i13;
                return i13;
            }
            return i6;
        }

        @Override // com.squareup.wire.Message
        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.video_codec != null) {
                sb.append(", video_codec=");
                sb.append(this.video_codec);
            }
            if (this.max_height != null) {
                sb.append(", max_height=");
                sb.append(this.max_height);
            }
            if (this.max_width != null) {
                sb.append(", max_width=");
                sb.append(this.max_width);
            }
            if (this.max_framerate != null) {
                sb.append(", max_framerate=");
                sb.append(this.max_framerate);
            }
            if (this.max_bitrate_bps != null) {
                sb.append(", max_bitrate_bps=");
                sb.append(this.max_bitrate_bps);
            }
            if (this.is_10_bit_supported != null) {
                sb.append(", is_10_bit_supported=");
                sb.append(this.is_10_bit_supported);
            }
            StringBuilder replace = sb.replace(0, 2, "VideoFormatCapability{");
            replace.append('}');
            return replace.toString();
        }

        public VideoFormatCapability(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Boolean bool, ByteString byteString) {
            super(ADAPTER, byteString);
            this.video_codec = num;
            this.max_height = num2;
            this.max_width = num3;
            this.max_framerate = num4;
            this.max_bitrate_bps = num5;
            this.is_10_bit_supported = bool;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.video_codec = this.video_codec;
            builder.max_height = this.max_height;
            builder.max_width = this.max_width;
            builder.max_framerate = this.max_framerate;
            builder.max_bitrate_bps = this.max_bitrate_bps;
            builder.is_10_bit_supported = this.is_10_bit_supported;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, MediaCapabilities.class, "type.googleapis.com/video_streaming.MediaCapabilities", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public MediaCapabilities decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 5) {
                                protoReader.readUnknownField(nextTag);
                            } else {
                                builder.hdr_mode_bitmask(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.audio_format_capabilities.add(AudioFormatCapability.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.video_format_capabilities.add(VideoFormatCapability.ADAPTER.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, MediaCapabilities mediaCapabilities) {
            VideoFormatCapability.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, mediaCapabilities.video_format_capabilities);
            AudioFormatCapability.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, mediaCapabilities.audio_format_capabilities);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, mediaCapabilities.hdr_mode_bitmask);
            protoWriter.writeBytes(mediaCapabilities.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(MediaCapabilities mediaCapabilities) {
            return VideoFormatCapability.ADAPTER.asRepeated().encodedSizeWithTag(1, mediaCapabilities.video_format_capabilities) + AudioFormatCapability.ADAPTER.asRepeated().encodedSizeWithTag(2, mediaCapabilities.audio_format_capabilities) + ProtoAdapter.INT32.encodedSizeWithTag(5, mediaCapabilities.hdr_mode_bitmask) + mediaCapabilities.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public MediaCapabilities redact(MediaCapabilities mediaCapabilities) {
            Builder newBuilder = mediaCapabilities.newBuilder();
            Internal.redactElements(newBuilder.video_format_capabilities, VideoFormatCapability.ADAPTER);
            Internal.redactElements(newBuilder.audio_format_capabilities, AudioFormatCapability.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public MediaCapabilities(List<VideoFormatCapability> list, List<AudioFormatCapability> list2, Integer num) {
        this(list, list2, num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaCapabilities)) {
            return false;
        }
        MediaCapabilities mediaCapabilities = (MediaCapabilities) obj;
        if (unknownFields().equals(mediaCapabilities.unknownFields()) && this.video_format_capabilities.equals(mediaCapabilities.video_format_capabilities) && this.audio_format_capabilities.equals(mediaCapabilities.audio_format_capabilities) && Internal.equals(this.hdr_mode_bitmask, mediaCapabilities.hdr_mode_bitmask)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = ((((unknownFields().hashCode() * 37) + this.video_format_capabilities.hashCode()) * 37) + this.audio_format_capabilities.hashCode()) * 37;
            Integer num = this.hdr_mode_bitmask;
            if (num != null) {
                i = num.hashCode();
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
        if (!this.video_format_capabilities.isEmpty()) {
            sb.append(", video_format_capabilities=");
            sb.append(this.video_format_capabilities);
        }
        if (!this.audio_format_capabilities.isEmpty()) {
            sb.append(", audio_format_capabilities=");
            sb.append(this.audio_format_capabilities);
        }
        if (this.hdr_mode_bitmask != null) {
            sb.append(", hdr_mode_bitmask=");
            sb.append(this.hdr_mode_bitmask);
        }
        StringBuilder replace = sb.replace(0, 2, "MediaCapabilities{");
        replace.append('}');
        return replace.toString();
    }

    public MediaCapabilities(List<VideoFormatCapability> list, List<AudioFormatCapability> list2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.video_format_capabilities = Internal.immutableCopyOf("video_format_capabilities", list);
        this.audio_format_capabilities = Internal.immutableCopyOf("audio_format_capabilities", list2);
        this.hdr_mode_bitmask = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.video_format_capabilities = Internal.copyOf(this.video_format_capabilities);
        builder.audio_format_capabilities = Internal.copyOf(this.audio_format_capabilities);
        builder.hdr_mode_bitmask = this.hdr_mode_bitmask;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
