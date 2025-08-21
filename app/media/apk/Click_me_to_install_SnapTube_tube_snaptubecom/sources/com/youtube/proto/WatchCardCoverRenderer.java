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
public final class WatchCardCoverRenderer extends Message<WatchCardCoverRenderer, Builder> {
    public static final ProtoAdapter<WatchCardCoverRenderer> ADAPTER = new a();
    public static final String DEFAULT_LENGTHLONGTEXT = "";
    public static final String DEFAULT_LENGTHSHORTTEXT = "";
    public static final String DEFAULT_VIDEOCOUNTTEXT = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String lengthLongText;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String lengthShortText;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
    public final Thumbnail thumbnail;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String videoCountText;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<WatchCardCoverRenderer, Builder> {
        public String lengthLongText;
        public String lengthShortText;
        public Thumbnail thumbnail;
        public String videoCountText;

        public Builder lengthLongText(String str) {
            this.lengthLongText = str;
            return this;
        }

        public Builder lengthShortText(String str) {
            this.lengthShortText = str;
            return this;
        }

        public Builder thumbnail(Thumbnail thumbnail) {
            this.thumbnail = thumbnail;
            return this;
        }

        public Builder videoCountText(String str) {
            this.videoCountText = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public WatchCardCoverRenderer build() {
            return new WatchCardCoverRenderer(this.thumbnail, this.videoCountText, this.lengthShortText, this.lengthLongText, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, WatchCardCoverRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public WatchCardCoverRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 6) {
                                if (nextTag != 11) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.lengthLongText(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.videoCountText(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.lengthShortText(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.thumbnail(Thumbnail.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, WatchCardCoverRenderer watchCardCoverRenderer) {
            Thumbnail thumbnail = watchCardCoverRenderer.thumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
            }
            String str = watchCardCoverRenderer.videoCountText;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, str);
            }
            String str2 = watchCardCoverRenderer.lengthShortText;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str2);
            }
            String str3 = watchCardCoverRenderer.lengthLongText;
            if (str3 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, str3);
            }
            protoWriter.writeBytes(watchCardCoverRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(WatchCardCoverRenderer watchCardCoverRenderer) {
            int i;
            int i2;
            int i3;
            Thumbnail thumbnail = watchCardCoverRenderer.thumbnail;
            int i4 = 0;
            if (thumbnail != null) {
                i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
            } else {
                i = 0;
            }
            String str = watchCardCoverRenderer.videoCountText;
            if (str != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(6, str);
            } else {
                i2 = 0;
            }
            int i5 = i + i2;
            String str2 = watchCardCoverRenderer.lengthShortText;
            if (str2 != null) {
                i3 = ProtoAdapter.STRING.encodedSizeWithTag(2, str2);
            } else {
                i3 = 0;
            }
            int i6 = i5 + i3;
            String str3 = watchCardCoverRenderer.lengthLongText;
            if (str3 != null) {
                i4 = ProtoAdapter.STRING.encodedSizeWithTag(11, str3);
            }
            return i6 + i4 + watchCardCoverRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public WatchCardCoverRenderer redact(WatchCardCoverRenderer watchCardCoverRenderer) {
            Builder newBuilder = watchCardCoverRenderer.newBuilder();
            Thumbnail thumbnail = newBuilder.thumbnail;
            if (thumbnail != null) {
                newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public WatchCardCoverRenderer(Thumbnail thumbnail, String str, String str2, String str3) {
        this(thumbnail, str, str2, str3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchCardCoverRenderer)) {
            return false;
        }
        WatchCardCoverRenderer watchCardCoverRenderer = (WatchCardCoverRenderer) obj;
        if (unknownFields().equals(watchCardCoverRenderer.unknownFields()) && Internal.equals(this.thumbnail, watchCardCoverRenderer.thumbnail) && Internal.equals(this.videoCountText, watchCardCoverRenderer.videoCountText) && Internal.equals(this.lengthShortText, watchCardCoverRenderer.lengthShortText) && Internal.equals(this.lengthLongText, watchCardCoverRenderer.lengthLongText)) {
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
            Thumbnail thumbnail = this.thumbnail;
            int i5 = 0;
            if (thumbnail != null) {
                i = thumbnail.hashCode();
            } else {
                i = 0;
            }
            int i6 = (hashCode + i) * 37;
            String str = this.videoCountText;
            if (str != null) {
                i2 = str.hashCode();
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 37;
            String str2 = this.lengthShortText;
            if (str2 != null) {
                i3 = str2.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 37;
            String str3 = this.lengthLongText;
            if (str3 != null) {
                i5 = str3.hashCode();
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
        if (this.thumbnail != null) {
            sb.append(", thumbnail=");
            sb.append(this.thumbnail);
        }
        if (this.videoCountText != null) {
            sb.append(", videoCountText=");
            sb.append(this.videoCountText);
        }
        if (this.lengthShortText != null) {
            sb.append(", lengthShortText=");
            sb.append(this.lengthShortText);
        }
        if (this.lengthLongText != null) {
            sb.append(", lengthLongText=");
            sb.append(this.lengthLongText);
        }
        StringBuilder replace = sb.replace(0, 2, "WatchCardCoverRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public WatchCardCoverRenderer(Thumbnail thumbnail, String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.thumbnail = thumbnail;
        this.videoCountText = str;
        this.lengthShortText = str2;
        this.lengthLongText = str3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.thumbnail = this.thumbnail;
        builder.videoCountText = this.videoCountText;
        builder.lengthShortText = this.lengthShortText;
        builder.lengthLongText = this.lengthLongText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
