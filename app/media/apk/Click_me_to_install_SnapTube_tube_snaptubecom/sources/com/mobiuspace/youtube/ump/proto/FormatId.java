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
public final class FormatId extends Message<FormatId, Builder> {
    public static final ProtoAdapter<FormatId> ADAPTER = new a();
    public static final Integer DEFAULT_ITAG = 0;
    public static final Long DEFAULT_LAST_MODIFIED = 0L;
    public static final String DEFAULT_XTAGS = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer itag;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 2)
    public final Long last_modified;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String xtags;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<FormatId, Builder> {
        public Integer itag;
        public Long last_modified;
        public String xtags;

        public Builder itag(Integer num) {
            this.itag = num;
            return this;
        }

        public Builder last_modified(Long l) {
            this.last_modified = l;
            return this;
        }

        public Builder xtags(String str) {
            this.xtags = str;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public FormatId build() {
            return new FormatId(this.itag, this.last_modified, this.xtags, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, FormatId.class, "type.googleapis.com/misc.FormatId", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public FormatId decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                protoReader.readUnknownField(nextTag);
                            } else {
                                builder.xtags(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.last_modified(ProtoAdapter.UINT64.decode(protoReader));
                        }
                    } else {
                        builder.itag(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, FormatId formatId) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, formatId.itag);
            ProtoAdapter.UINT64.encodeWithTag(protoWriter, 2, formatId.last_modified);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, formatId.xtags);
            protoWriter.writeBytes(formatId.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(FormatId formatId) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, formatId.itag) + ProtoAdapter.UINT64.encodedSizeWithTag(2, formatId.last_modified) + ProtoAdapter.STRING.encodedSizeWithTag(3, formatId.xtags) + formatId.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public FormatId redact(FormatId formatId) {
            Builder newBuilder = formatId.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public FormatId(Integer num, Long l, String str) {
        this(num, l, str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FormatId)) {
            return false;
        }
        FormatId formatId = (FormatId) obj;
        if (unknownFields().equals(formatId.unknownFields()) && Internal.equals(this.itag, formatId.itag) && Internal.equals(this.last_modified, formatId.last_modified) && Internal.equals(this.xtags, formatId.xtags)) {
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
            Integer num = this.itag;
            int i4 = 0;
            if (num != null) {
                i = num.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            Long l = this.last_modified;
            if (l != null) {
                i2 = l.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            String str = this.xtags;
            if (str != null) {
                i4 = str.hashCode();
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
        if (this.itag != null) {
            sb.append(", itag=");
            sb.append(this.itag);
        }
        if (this.last_modified != null) {
            sb.append(", last_modified=");
            sb.append(this.last_modified);
        }
        if (this.xtags != null) {
            sb.append(", xtags=");
            sb.append(Internal.sanitize(this.xtags));
        }
        StringBuilder replace = sb.replace(0, 2, "FormatId{");
        replace.append('}');
        return replace.toString();
    }

    public FormatId(Integer num, Long l, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.itag = num;
        this.last_modified = l;
        this.xtags = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.itag = this.itag;
        builder.last_modified = this.last_modified;
        builder.xtags = this.xtags;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
