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
public final class BrowseEndpoint extends Message<BrowseEndpoint, Builder> {
    public static final ProtoAdapter<BrowseEndpoint> ADAPTER = new a();
    public static final String DEFAULT_BROWSEID = "";
    public static final String DEFAULT_CANONICALBASEURL = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String browseId;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String canonicalBaseUrl;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<BrowseEndpoint, Builder> {
        public String browseId;
        public String canonicalBaseUrl;

        public Builder browseId(String str) {
            this.browseId = str;
            return this;
        }

        public Builder canonicalBaseUrl(String str) {
            this.canonicalBaseUrl = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BrowseEndpoint build() {
            return new BrowseEndpoint(this.browseId, this.canonicalBaseUrl, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, BrowseEndpoint.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public BrowseEndpoint decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 2) {
                        if (nextTag != 4) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.canonicalBaseUrl(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.browseId(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, BrowseEndpoint browseEndpoint) {
            String str = browseEndpoint.browseId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            String str2 = browseEndpoint.canonicalBaseUrl;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, str2);
            }
            protoWriter.writeBytes(browseEndpoint.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(BrowseEndpoint browseEndpoint) {
            int i;
            String str = browseEndpoint.browseId;
            int i2 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i = 0;
            }
            String str2 = browseEndpoint.canonicalBaseUrl;
            if (str2 != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(4, str2);
            }
            return i + i2 + browseEndpoint.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public BrowseEndpoint redact(BrowseEndpoint browseEndpoint) {
            Builder newBuilder = browseEndpoint.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public BrowseEndpoint(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrowseEndpoint)) {
            return false;
        }
        BrowseEndpoint browseEndpoint = (BrowseEndpoint) obj;
        if (unknownFields().equals(browseEndpoint.unknownFields()) && Internal.equals(this.browseId, browseEndpoint.browseId) && Internal.equals(this.canonicalBaseUrl, browseEndpoint.canonicalBaseUrl)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.browseId;
            int i3 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            String str2 = this.canonicalBaseUrl;
            if (str2 != null) {
                i3 = str2.hashCode();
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
        if (this.browseId != null) {
            sb.append(", browseId=");
            sb.append(this.browseId);
        }
        if (this.canonicalBaseUrl != null) {
            sb.append(", canonicalBaseUrl=");
            sb.append(this.canonicalBaseUrl);
        }
        StringBuilder replace = sb.replace(0, 2, "BrowseEndpoint{");
        replace.append('}');
        return replace.toString();
    }

    public BrowseEndpoint(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.browseId = str;
        this.canonicalBaseUrl = str2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.browseId = this.browseId;
        builder.canonicalBaseUrl = this.canonicalBaseUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
