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
public final class WatchEndpoint extends Message<WatchEndpoint, Builder> {
    public static final ProtoAdapter<WatchEndpoint> ADAPTER = new a();
    public static final String DEFAULT_PARAMS = "";
    public static final String DEFAULT_PLAYLISTID = "";
    public static final String DEFAULT_VIDEOID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String params;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String playlistId;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String videoId;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<WatchEndpoint, Builder> {
        public String params;
        public String playlistId;
        public String videoId;

        public Builder params(String str) {
            this.params = str;
            return this;
        }

        public Builder playlistId(String str) {
            this.playlistId = str;
            return this;
        }

        public Builder videoId(String str) {
            this.videoId = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public WatchEndpoint build() {
            return new WatchEndpoint(this.videoId, this.playlistId, this.params, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, WatchEndpoint.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public WatchEndpoint decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 5) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.params(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.playlistId(ProtoAdapter.STRING.decode(protoReader));
                        }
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
        public void encode(ProtoWriter protoWriter, WatchEndpoint watchEndpoint) {
            String str = watchEndpoint.videoId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            String str2 = watchEndpoint.playlistId;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str2);
            }
            String str3 = watchEndpoint.params;
            if (str3 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, str3);
            }
            protoWriter.writeBytes(watchEndpoint.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(WatchEndpoint watchEndpoint) {
            int i;
            int i2;
            String str = watchEndpoint.videoId;
            int i3 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            String str2 = watchEndpoint.playlistId;
            if (str2 != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str2);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            String str3 = watchEndpoint.params;
            if (str3 != null) {
                i3 = ProtoAdapter.STRING.encodedSizeWithTag(5, str3);
            }
            return i4 + i3 + watchEndpoint.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public WatchEndpoint redact(WatchEndpoint watchEndpoint) {
            Builder newBuilder = watchEndpoint.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public WatchEndpoint(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchEndpoint)) {
            return false;
        }
        WatchEndpoint watchEndpoint = (WatchEndpoint) obj;
        if (unknownFields().equals(watchEndpoint.unknownFields()) && Internal.equals(this.videoId, watchEndpoint.videoId) && Internal.equals(this.playlistId, watchEndpoint.playlistId) && Internal.equals(this.params, watchEndpoint.params)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = this.hashCode;
        if (i3 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.videoId;
            int i4 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            String str2 = this.playlistId;
            if (str2 != null) {
                i2 = str2.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            String str3 = this.params;
            if (str3 != null) {
                i4 = str3.hashCode();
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
        if (this.videoId != null) {
            sb.append(", videoId=");
            sb.append(this.videoId);
        }
        if (this.playlistId != null) {
            sb.append(", playlistId=");
            sb.append(this.playlistId);
        }
        if (this.params != null) {
            sb.append(", params=");
            sb.append(this.params);
        }
        StringBuilder replace = sb.replace(0, 2, "WatchEndpoint{");
        replace.append('}');
        return replace.toString();
    }

    public WatchEndpoint(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoId = str;
        this.playlistId = str2;
        this.params = str3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.videoId = this.videoId;
        builder.playlistId = this.playlistId;
        builder.params = this.params;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
