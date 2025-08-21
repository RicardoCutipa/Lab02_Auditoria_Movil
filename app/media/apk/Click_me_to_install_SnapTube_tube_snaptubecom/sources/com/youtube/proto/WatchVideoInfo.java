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
public final class WatchVideoInfo extends Message<WatchVideoInfo, Builder> {
    public static final ProtoAdapter<WatchVideoInfo> ADAPTER = new a();
    public static final String DEFAULT_VIDEOID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.WatchData#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<WatchData> data;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String videoId;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<WatchVideoInfo, Builder> {
        public List<WatchData> data = Internal.newMutableList();
        public String videoId;

        public Builder data(List<WatchData> list) {
            Internal.checkElementsNotNull(list);
            this.data = list;
            return this;
        }

        public Builder videoId(String str) {
            this.videoId = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public WatchVideoInfo build() {
            return new WatchVideoInfo(this.videoId, this.data, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, WatchVideoInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public WatchVideoInfo decode(ProtoReader protoReader) {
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
                            builder.videoId(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.data.add(WatchData.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, WatchVideoInfo watchVideoInfo) {
            String str = watchVideoInfo.videoId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            WatchData.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, watchVideoInfo.data);
            protoWriter.writeBytes(watchVideoInfo.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(WatchVideoInfo watchVideoInfo) {
            int i;
            String str = watchVideoInfo.videoId;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i = 0;
            }
            return i + WatchData.ADAPTER.asRepeated().encodedSizeWithTag(1, watchVideoInfo.data) + watchVideoInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public WatchVideoInfo redact(WatchVideoInfo watchVideoInfo) {
            Builder newBuilder = watchVideoInfo.newBuilder();
            Internal.redactElements(newBuilder.data, WatchData.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public WatchVideoInfo(String str, List<WatchData> list) {
        this(str, list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchVideoInfo)) {
            return false;
        }
        WatchVideoInfo watchVideoInfo = (WatchVideoInfo) obj;
        if (unknownFields().equals(watchVideoInfo.unknownFields()) && Internal.equals(this.videoId, watchVideoInfo.videoId) && this.data.equals(watchVideoInfo.data)) {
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
            int hashCode2 = ((hashCode + i) * 37) + this.data.hashCode();
            this.hashCode = hashCode2;
            return hashCode2;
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
        if (!this.data.isEmpty()) {
            sb.append(", data=");
            sb.append(this.data);
        }
        StringBuilder replace = sb.replace(0, 2, "WatchVideoInfo{");
        replace.append('}');
        return replace.toString();
    }

    public WatchVideoInfo(String str, List<WatchData> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoId = str;
        this.data = Internal.immutableCopyOf("data", list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.videoId = this.videoId;
        builder.data = Internal.copyOf("data", this.data);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
