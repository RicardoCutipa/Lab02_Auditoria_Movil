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
public final class VideoPlaybackAbrRequest extends Message<VideoPlaybackAbrRequest, Builder> {
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.BufferedRange#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<BufferedRange> buffered_ranges;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.ClientAbrState#ADAPTER", tag = 1)
    public final ClientAbrState client_abr_state;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.Pqa#ADAPTER", label = WireField.Label.REPEATED, tag = 1000)
    public final List<Pqa> field1000;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.OQa#ADAPTER", tag = 21)
    public final OQa field21;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 22)
    public final Integer field22;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 23)
    public final Integer field23;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.Lo#ADAPTER", tag = 6)
    public final Lo lo;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.FormatId#ADAPTER", label = WireField.Label.REPEATED, tag = 16)
    public final List<FormatId> selected_audio_format_ids;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.FormatId#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<FormatId> selected_format_ids;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.FormatId#ADAPTER", label = WireField.Label.REPEATED, tag = 17)
    public final List<FormatId> selected_video_format_ids;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.StreamerContext#ADAPTER", tag = 19)
    public final StreamerContext streamer_context;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 5)
    public final ByteString video_playback_ustreamer_config;
    public static final ProtoAdapter<VideoPlaybackAbrRequest> ADAPTER = new a();
    public static final ByteString DEFAULT_VIDEO_PLAYBACK_USTREAMER_CONFIG = ByteString.EMPTY;
    public static final Integer DEFAULT_FIELD22 = 0;
    public static final Integer DEFAULT_FIELD23 = 0;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<VideoPlaybackAbrRequest, Builder> {
        public ClientAbrState client_abr_state;
        public OQa field21;
        public Integer field22;
        public Integer field23;
        public Lo lo;
        public StreamerContext streamer_context;
        public ByteString video_playback_ustreamer_config;
        public List<FormatId> selected_format_ids = Internal.newMutableList();
        public List<BufferedRange> buffered_ranges = Internal.newMutableList();
        public List<FormatId> selected_audio_format_ids = Internal.newMutableList();
        public List<FormatId> selected_video_format_ids = Internal.newMutableList();
        public List<Pqa> field1000 = Internal.newMutableList();

        public Builder buffered_ranges(List<BufferedRange> list) {
            Internal.checkElementsNotNull(list);
            this.buffered_ranges = list;
            return this;
        }

        public Builder client_abr_state(ClientAbrState clientAbrState) {
            this.client_abr_state = clientAbrState;
            return this;
        }

        public Builder field1000(List<Pqa> list) {
            Internal.checkElementsNotNull(list);
            this.field1000 = list;
            return this;
        }

        public Builder field21(OQa oQa) {
            this.field21 = oQa;
            return this;
        }

        public Builder field22(Integer num) {
            this.field22 = num;
            return this;
        }

        public Builder field23(Integer num) {
            this.field23 = num;
            return this;
        }

        public Builder lo(Lo lo) {
            this.lo = lo;
            return this;
        }

        public Builder selected_audio_format_ids(List<FormatId> list) {
            Internal.checkElementsNotNull(list);
            this.selected_audio_format_ids = list;
            return this;
        }

        public Builder selected_format_ids(List<FormatId> list) {
            Internal.checkElementsNotNull(list);
            this.selected_format_ids = list;
            return this;
        }

        public Builder selected_video_format_ids(List<FormatId> list) {
            Internal.checkElementsNotNull(list);
            this.selected_video_format_ids = list;
            return this;
        }

        public Builder streamer_context(StreamerContext streamerContext) {
            this.streamer_context = streamerContext;
            return this;
        }

        public Builder video_playback_ustreamer_config(ByteString byteString) {
            this.video_playback_ustreamer_config = byteString;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public VideoPlaybackAbrRequest build() {
            return new VideoPlaybackAbrRequest(this.client_abr_state, this.selected_format_ids, this.buffered_ranges, this.video_playback_ustreamer_config, this.lo, this.selected_audio_format_ids, this.selected_video_format_ids, this.streamer_context, this.field21, this.field22, this.field23, this.field1000, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoPlaybackAbrRequest.class, "type.googleapis.com/video_streaming.VideoPlaybackAbrRequest", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public VideoPlaybackAbrRequest decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 5) {
                                    if (nextTag != 6) {
                                        if (nextTag != 16) {
                                            if (nextTag != 17) {
                                                if (nextTag != 19) {
                                                    if (nextTag != 1000) {
                                                        switch (nextTag) {
                                                            case 21:
                                                                builder.field21(OQa.ADAPTER.decode(protoReader));
                                                                continue;
                                                            case 22:
                                                                builder.field22(ProtoAdapter.INT32.decode(protoReader));
                                                                continue;
                                                            case 23:
                                                                builder.field23(ProtoAdapter.INT32.decode(protoReader));
                                                                continue;
                                                            default:
                                                                protoReader.readUnknownField(nextTag);
                                                                continue;
                                                        }
                                                    } else {
                                                        builder.field1000.add(Pqa.ADAPTER.decode(protoReader));
                                                    }
                                                } else {
                                                    builder.streamer_context(StreamerContext.ADAPTER.decode(protoReader));
                                                }
                                            } else {
                                                builder.selected_video_format_ids.add(FormatId.ADAPTER.decode(protoReader));
                                            }
                                        } else {
                                            builder.selected_audio_format_ids.add(FormatId.ADAPTER.decode(protoReader));
                                        }
                                    } else {
                                        builder.lo(Lo.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.video_playback_ustreamer_config(ProtoAdapter.BYTES.decode(protoReader));
                                }
                            } else {
                                builder.buffered_ranges.add(BufferedRange.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.selected_format_ids.add(FormatId.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.client_abr_state(ClientAbrState.ADAPTER.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, VideoPlaybackAbrRequest videoPlaybackAbrRequest) {
            ClientAbrState.ADAPTER.encodeWithTag(protoWriter, 1, videoPlaybackAbrRequest.client_abr_state);
            ProtoAdapter<FormatId> protoAdapter = FormatId.ADAPTER;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, videoPlaybackAbrRequest.selected_format_ids);
            BufferedRange.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, videoPlaybackAbrRequest.buffered_ranges);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 5, videoPlaybackAbrRequest.video_playback_ustreamer_config);
            Lo.ADAPTER.encodeWithTag(protoWriter, 6, videoPlaybackAbrRequest.lo);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 16, videoPlaybackAbrRequest.selected_audio_format_ids);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 17, videoPlaybackAbrRequest.selected_video_format_ids);
            StreamerContext.ADAPTER.encodeWithTag(protoWriter, 19, videoPlaybackAbrRequest.streamer_context);
            OQa.ADAPTER.encodeWithTag(protoWriter, 21, videoPlaybackAbrRequest.field21);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 22, videoPlaybackAbrRequest.field22);
            protoAdapter2.encodeWithTag(protoWriter, 23, videoPlaybackAbrRequest.field23);
            Pqa.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1000, videoPlaybackAbrRequest.field1000);
            protoWriter.writeBytes(videoPlaybackAbrRequest.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(VideoPlaybackAbrRequest videoPlaybackAbrRequest) {
            int encodedSizeWithTag = ClientAbrState.ADAPTER.encodedSizeWithTag(1, videoPlaybackAbrRequest.client_abr_state);
            ProtoAdapter<FormatId> protoAdapter = FormatId.ADAPTER;
            int encodedSizeWithTag2 = encodedSizeWithTag + protoAdapter.asRepeated().encodedSizeWithTag(2, videoPlaybackAbrRequest.selected_format_ids) + BufferedRange.ADAPTER.asRepeated().encodedSizeWithTag(3, videoPlaybackAbrRequest.buffered_ranges) + ProtoAdapter.BYTES.encodedSizeWithTag(5, videoPlaybackAbrRequest.video_playback_ustreamer_config) + Lo.ADAPTER.encodedSizeWithTag(6, videoPlaybackAbrRequest.lo) + protoAdapter.asRepeated().encodedSizeWithTag(16, videoPlaybackAbrRequest.selected_audio_format_ids) + protoAdapter.asRepeated().encodedSizeWithTag(17, videoPlaybackAbrRequest.selected_video_format_ids) + StreamerContext.ADAPTER.encodedSizeWithTag(19, videoPlaybackAbrRequest.streamer_context) + OQa.ADAPTER.encodedSizeWithTag(21, videoPlaybackAbrRequest.field21);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return encodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(22, videoPlaybackAbrRequest.field22) + protoAdapter2.encodedSizeWithTag(23, videoPlaybackAbrRequest.field23) + Pqa.ADAPTER.asRepeated().encodedSizeWithTag(1000, videoPlaybackAbrRequest.field1000) + videoPlaybackAbrRequest.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public VideoPlaybackAbrRequest redact(VideoPlaybackAbrRequest videoPlaybackAbrRequest) {
            Builder newBuilder = videoPlaybackAbrRequest.newBuilder();
            ClientAbrState clientAbrState = newBuilder.client_abr_state;
            if (clientAbrState != null) {
                newBuilder.client_abr_state = ClientAbrState.ADAPTER.redact(clientAbrState);
            }
            List<FormatId> list = newBuilder.selected_format_ids;
            ProtoAdapter<FormatId> protoAdapter = FormatId.ADAPTER;
            Internal.redactElements(list, protoAdapter);
            Internal.redactElements(newBuilder.buffered_ranges, BufferedRange.ADAPTER);
            Lo lo = newBuilder.lo;
            if (lo != null) {
                newBuilder.lo = Lo.ADAPTER.redact(lo);
            }
            Internal.redactElements(newBuilder.selected_audio_format_ids, protoAdapter);
            Internal.redactElements(newBuilder.selected_video_format_ids, protoAdapter);
            StreamerContext streamerContext = newBuilder.streamer_context;
            if (streamerContext != null) {
                newBuilder.streamer_context = StreamerContext.ADAPTER.redact(streamerContext);
            }
            OQa oQa = newBuilder.field21;
            if (oQa != null) {
                newBuilder.field21 = OQa.ADAPTER.redact(oQa);
            }
            Internal.redactElements(newBuilder.field1000, Pqa.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public VideoPlaybackAbrRequest(ClientAbrState clientAbrState, List<FormatId> list, List<BufferedRange> list2, ByteString byteString, Lo lo, List<FormatId> list3, List<FormatId> list4, StreamerContext streamerContext, OQa oQa, Integer num, Integer num2, List<Pqa> list5) {
        this(clientAbrState, list, list2, byteString, lo, list3, list4, streamerContext, oQa, num, num2, list5, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoPlaybackAbrRequest)) {
            return false;
        }
        VideoPlaybackAbrRequest videoPlaybackAbrRequest = (VideoPlaybackAbrRequest) obj;
        if (unknownFields().equals(videoPlaybackAbrRequest.unknownFields()) && Internal.equals(this.client_abr_state, videoPlaybackAbrRequest.client_abr_state) && this.selected_format_ids.equals(videoPlaybackAbrRequest.selected_format_ids) && this.buffered_ranges.equals(videoPlaybackAbrRequest.buffered_ranges) && Internal.equals(this.video_playback_ustreamer_config, videoPlaybackAbrRequest.video_playback_ustreamer_config) && Internal.equals(this.lo, videoPlaybackAbrRequest.lo) && this.selected_audio_format_ids.equals(videoPlaybackAbrRequest.selected_audio_format_ids) && this.selected_video_format_ids.equals(videoPlaybackAbrRequest.selected_video_format_ids) && Internal.equals(this.streamer_context, videoPlaybackAbrRequest.streamer_context) && Internal.equals(this.field21, videoPlaybackAbrRequest.field21) && Internal.equals(this.field22, videoPlaybackAbrRequest.field22) && Internal.equals(this.field23, videoPlaybackAbrRequest.field23) && this.field1000.equals(videoPlaybackAbrRequest.field1000)) {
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
        int i6;
        int i7 = this.hashCode;
        if (i7 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ClientAbrState clientAbrState = this.client_abr_state;
            int i8 = 0;
            if (clientAbrState != null) {
                i = clientAbrState.hashCode();
            } else {
                i = 0;
            }
            int hashCode2 = (((((hashCode + i) * 37) + this.selected_format_ids.hashCode()) * 37) + this.buffered_ranges.hashCode()) * 37;
            ByteString byteString = this.video_playback_ustreamer_config;
            if (byteString != null) {
                i2 = byteString.hashCode();
            } else {
                i2 = 0;
            }
            int i9 = (hashCode2 + i2) * 37;
            Lo lo = this.lo;
            if (lo != null) {
                i3 = lo.hashCode();
            } else {
                i3 = 0;
            }
            int hashCode3 = (((((i9 + i3) * 37) + this.selected_audio_format_ids.hashCode()) * 37) + this.selected_video_format_ids.hashCode()) * 37;
            StreamerContext streamerContext = this.streamer_context;
            if (streamerContext != null) {
                i4 = streamerContext.hashCode();
            } else {
                i4 = 0;
            }
            int i10 = (hashCode3 + i4) * 37;
            OQa oQa = this.field21;
            if (oQa != null) {
                i5 = oQa.hashCode();
            } else {
                i5 = 0;
            }
            int i11 = (i10 + i5) * 37;
            Integer num = this.field22;
            if (num != null) {
                i6 = num.hashCode();
            } else {
                i6 = 0;
            }
            int i12 = (i11 + i6) * 37;
            Integer num2 = this.field23;
            if (num2 != null) {
                i8 = num2.hashCode();
            }
            int hashCode4 = ((i12 + i8) * 37) + this.field1000.hashCode();
            this.hashCode = hashCode4;
            return hashCode4;
        }
        return i7;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.client_abr_state != null) {
            sb.append(", client_abr_state=");
            sb.append(this.client_abr_state);
        }
        if (!this.selected_format_ids.isEmpty()) {
            sb.append(", selected_format_ids=");
            sb.append(this.selected_format_ids);
        }
        if (!this.buffered_ranges.isEmpty()) {
            sb.append(", buffered_ranges=");
            sb.append(this.buffered_ranges);
        }
        if (this.video_playback_ustreamer_config != null) {
            sb.append(", video_playback_ustreamer_config=");
            sb.append(this.video_playback_ustreamer_config);
        }
        if (this.lo != null) {
            sb.append(", lo=");
            sb.append(this.lo);
        }
        if (!this.selected_audio_format_ids.isEmpty()) {
            sb.append(", selected_audio_format_ids=");
            sb.append(this.selected_audio_format_ids);
        }
        if (!this.selected_video_format_ids.isEmpty()) {
            sb.append(", selected_video_format_ids=");
            sb.append(this.selected_video_format_ids);
        }
        if (this.streamer_context != null) {
            sb.append(", streamer_context=");
            sb.append(this.streamer_context);
        }
        if (this.field21 != null) {
            sb.append(", field21=");
            sb.append(this.field21);
        }
        if (this.field22 != null) {
            sb.append(", field22=");
            sb.append(this.field22);
        }
        if (this.field23 != null) {
            sb.append(", field23=");
            sb.append(this.field23);
        }
        if (!this.field1000.isEmpty()) {
            sb.append(", field1000=");
            sb.append(this.field1000);
        }
        StringBuilder replace = sb.replace(0, 2, "VideoPlaybackAbrRequest{");
        replace.append('}');
        return replace.toString();
    }

    public VideoPlaybackAbrRequest(ClientAbrState clientAbrState, List<FormatId> list, List<BufferedRange> list2, ByteString byteString, Lo lo, List<FormatId> list3, List<FormatId> list4, StreamerContext streamerContext, OQa oQa, Integer num, Integer num2, List<Pqa> list5, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.client_abr_state = clientAbrState;
        this.selected_format_ids = Internal.immutableCopyOf("selected_format_ids", list);
        this.buffered_ranges = Internal.immutableCopyOf("buffered_ranges", list2);
        this.video_playback_ustreamer_config = byteString;
        this.lo = lo;
        this.selected_audio_format_ids = Internal.immutableCopyOf("selected_audio_format_ids", list3);
        this.selected_video_format_ids = Internal.immutableCopyOf("selected_video_format_ids", list4);
        this.streamer_context = streamerContext;
        this.field21 = oQa;
        this.field22 = num;
        this.field23 = num2;
        this.field1000 = Internal.immutableCopyOf("field1000", list5);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.client_abr_state = this.client_abr_state;
        builder.selected_format_ids = Internal.copyOf(this.selected_format_ids);
        builder.buffered_ranges = Internal.copyOf(this.buffered_ranges);
        builder.video_playback_ustreamer_config = this.video_playback_ustreamer_config;
        builder.lo = this.lo;
        builder.selected_audio_format_ids = Internal.copyOf(this.selected_audio_format_ids);
        builder.selected_video_format_ids = Internal.copyOf(this.selected_video_format_ids);
        builder.streamer_context = this.streamer_context;
        builder.field21 = this.field21;
        builder.field22 = this.field22;
        builder.field23 = this.field23;
        builder.field1000 = Internal.copyOf(this.field1000);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
