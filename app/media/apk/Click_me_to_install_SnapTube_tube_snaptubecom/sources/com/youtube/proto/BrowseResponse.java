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
public final class BrowseResponse extends Message<BrowseResponse, Builder> {
    public static final ProtoAdapter<BrowseResponse> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.CurrentContent#ADAPTER", tag = 9)
    public final CurrentContent content;
    @WireField(adapter = "com.youtube.proto.Info#ADAPTER", tag = 1)
    public final Info info;
    @WireField(adapter = "com.youtube.proto.NextContent#ADAPTER", tag = 10)
    public final NextContent nextContent;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<BrowseResponse, Builder> {
        public CurrentContent content;
        public Info info;
        public NextContent nextContent;

        public Builder content(CurrentContent currentContent) {
            this.content = currentContent;
            return this;
        }

        public Builder info(Info info) {
            this.info = info;
            return this;
        }

        public Builder nextContent(NextContent nextContent) {
            this.nextContent = nextContent;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BrowseResponse build() {
            return new BrowseResponse(this.info, this.content, this.nextContent, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, BrowseResponse.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public BrowseResponse decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 9) {
                            if (nextTag != 10) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.nextContent(NextContent.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.content(CurrentContent.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.info(Info.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, BrowseResponse browseResponse) {
            Info info = browseResponse.info;
            if (info != null) {
                Info.ADAPTER.encodeWithTag(protoWriter, 1, info);
            }
            CurrentContent currentContent = browseResponse.content;
            if (currentContent != null) {
                CurrentContent.ADAPTER.encodeWithTag(protoWriter, 9, currentContent);
            }
            NextContent nextContent = browseResponse.nextContent;
            if (nextContent != null) {
                NextContent.ADAPTER.encodeWithTag(protoWriter, 10, nextContent);
            }
            protoWriter.writeBytes(browseResponse.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(BrowseResponse browseResponse) {
            int i;
            int i2;
            Info info = browseResponse.info;
            int i3 = 0;
            if (info != null) {
                i = Info.ADAPTER.encodedSizeWithTag(1, info);
            } else {
                i = 0;
            }
            CurrentContent currentContent = browseResponse.content;
            if (currentContent != null) {
                i2 = CurrentContent.ADAPTER.encodedSizeWithTag(9, currentContent);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            NextContent nextContent = browseResponse.nextContent;
            if (nextContent != null) {
                i3 = NextContent.ADAPTER.encodedSizeWithTag(10, nextContent);
            }
            return i4 + i3 + browseResponse.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public BrowseResponse redact(BrowseResponse browseResponse) {
            Builder newBuilder = browseResponse.newBuilder();
            Info info = newBuilder.info;
            if (info != null) {
                newBuilder.info = Info.ADAPTER.redact(info);
            }
            CurrentContent currentContent = newBuilder.content;
            if (currentContent != null) {
                newBuilder.content = CurrentContent.ADAPTER.redact(currentContent);
            }
            NextContent nextContent = newBuilder.nextContent;
            if (nextContent != null) {
                newBuilder.nextContent = NextContent.ADAPTER.redact(nextContent);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public BrowseResponse(Info info, CurrentContent currentContent, NextContent nextContent) {
        this(info, currentContent, nextContent, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrowseResponse)) {
            return false;
        }
        BrowseResponse browseResponse = (BrowseResponse) obj;
        if (unknownFields().equals(browseResponse.unknownFields()) && Internal.equals(this.info, browseResponse.info) && Internal.equals(this.content, browseResponse.content) && Internal.equals(this.nextContent, browseResponse.nextContent)) {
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
            Info info = this.info;
            int i4 = 0;
            if (info != null) {
                i = info.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            CurrentContent currentContent = this.content;
            if (currentContent != null) {
                i2 = currentContent.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            NextContent nextContent = this.nextContent;
            if (nextContent != null) {
                i4 = nextContent.hashCode();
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
        if (this.info != null) {
            sb.append(", info=");
            sb.append(this.info);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.nextContent != null) {
            sb.append(", nextContent=");
            sb.append(this.nextContent);
        }
        StringBuilder replace = sb.replace(0, 2, "BrowseResponse{");
        replace.append('}');
        return replace.toString();
    }

    public BrowseResponse(Info info, CurrentContent currentContent, NextContent nextContent, ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = info;
        this.content = currentContent;
        this.nextContent = nextContent;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.info = this.info;
        builder.content = this.content;
        builder.nextContent = this.nextContent;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
