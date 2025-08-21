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
public final class PlaylistPath extends Message<PlaylistPath, Builder> {
    public static final ProtoAdapter<PlaylistPath> ADAPTER = new a();
    public static final String DEFAULT_PLAYLISTID = "";
    public static final String DEFAULT_PLAYLISTPATH = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String playlistId;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String playlistPath;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlaylistPath, Builder> {
        public String playlistId;
        public String playlistPath;
        public String title;

        public Builder playlistId(String str) {
            this.playlistId = str;
            return this;
        }

        public Builder playlistPath(String str) {
            this.playlistPath = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlaylistPath build() {
            return new PlaylistPath(this.playlistId, this.playlistPath, this.title, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaylistPath.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaylistPath decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.title(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.playlistPath(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.playlistId(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlaylistPath playlistPath) {
            String str = playlistPath.playlistId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            String str2 = playlistPath.playlistPath;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str2);
            }
            String str3 = playlistPath.title;
            if (str3 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str3);
            }
            protoWriter.writeBytes(playlistPath.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaylistPath playlistPath) {
            int i;
            int i2;
            String str = playlistPath.playlistId;
            int i3 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            String str2 = playlistPath.playlistPath;
            if (str2 != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str2);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            String str3 = playlistPath.title;
            if (str3 != null) {
                i3 = ProtoAdapter.STRING.encodedSizeWithTag(3, str3);
            }
            return i4 + i3 + playlistPath.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaylistPath redact(PlaylistPath playlistPath) {
            Builder newBuilder = playlistPath.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaylistPath(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaylistPath)) {
            return false;
        }
        PlaylistPath playlistPath = (PlaylistPath) obj;
        if (unknownFields().equals(playlistPath.unknownFields()) && Internal.equals(this.playlistId, playlistPath.playlistId) && Internal.equals(this.playlistPath, playlistPath.playlistPath) && Internal.equals(this.title, playlistPath.title)) {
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
            String str = this.playlistId;
            int i4 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            String str2 = this.playlistPath;
            if (str2 != null) {
                i2 = str2.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            String str3 = this.title;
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
        if (this.playlistId != null) {
            sb.append(", playlistId=");
            sb.append(this.playlistId);
        }
        if (this.playlistPath != null) {
            sb.append(", playlistPath=");
            sb.append(this.playlistPath);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        StringBuilder replace = sb.replace(0, 2, "PlaylistPath{");
        replace.append('}');
        return replace.toString();
    }

    public PlaylistPath(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playlistId = str;
        this.playlistPath = str2;
        this.title = str3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.playlistId = this.playlistId;
        builder.playlistPath = this.playlistPath;
        builder.title = this.title;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
