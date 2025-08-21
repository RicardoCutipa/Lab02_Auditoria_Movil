package com.wandoujia.em.common.protomodel;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
/* loaded from: classes4.dex */
public final class ExtensionMeta extends Message<ExtensionMeta, Builder> {
    public static final ProtoAdapter<ExtensionMeta> ADAPTER = new a();
    public static final String DEFAULT_CLICKURL = "";
    public static final String DEFAULT_DOWNLOADURL = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String clickUrl;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String downloadUrl;

    /* loaded from: classes4.dex */
    public static final class Builder extends Message.Builder<ExtensionMeta, Builder> {
        public String clickUrl;
        public String downloadUrl;

        public Builder clickUrl(String str) {
            this.clickUrl = str;
            return this;
        }

        public Builder downloadUrl(String str) {
            this.downloadUrl = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ExtensionMeta build() {
            return new ExtensionMeta(this.clickUrl, this.downloadUrl, super.buildUnknownFields());
        }
    }

    /* loaded from: classes4.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ExtensionMeta.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ExtensionMeta decode(ProtoReader protoReader) {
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
                            builder.downloadUrl(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.clickUrl(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ExtensionMeta extensionMeta) {
            String str = extensionMeta.clickUrl;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            String str2 = extensionMeta.downloadUrl;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str2);
            }
            protoWriter.writeBytes(extensionMeta.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ExtensionMeta extensionMeta) {
            int i;
            String str = extensionMeta.clickUrl;
            int i2 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            String str2 = extensionMeta.downloadUrl;
            if (str2 != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str2);
            }
            return i + i2 + extensionMeta.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ExtensionMeta redact(ExtensionMeta extensionMeta) {
            Builder newBuilder = extensionMeta.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ExtensionMeta(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExtensionMeta)) {
            return false;
        }
        ExtensionMeta extensionMeta = (ExtensionMeta) obj;
        if (unknownFields().equals(extensionMeta.unknownFields()) && Internal.equals(this.clickUrl, extensionMeta.clickUrl) && Internal.equals(this.downloadUrl, extensionMeta.downloadUrl)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.clickUrl;
            int i3 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            String str2 = this.downloadUrl;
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
        if (this.clickUrl != null) {
            sb.append(", clickUrl=");
            sb.append(this.clickUrl);
        }
        if (this.downloadUrl != null) {
            sb.append(", downloadUrl=");
            sb.append(this.downloadUrl);
        }
        StringBuilder replace = sb.replace(0, 2, "ExtensionMeta{");
        replace.append('}');
        return replace.toString();
    }

    public ExtensionMeta(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.clickUrl = str;
        this.downloadUrl = str2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.clickUrl = this.clickUrl;
        builder.downloadUrl = this.downloadUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
