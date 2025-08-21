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
public final class Kob extends Message<Kob, Builder> {
    public static final ProtoAdapter<Kob> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.Kob$Pa#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Pa> EW;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<Kob, Builder> {
        public List<Pa> EW = Internal.newMutableList();

        public Builder EW(List<Pa> list) {
            Internal.checkElementsNotNull(list);
            this.EW = list;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public Kob build() {
            return new Kob(this.EW, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class Pa extends Message<Pa, Builder> {
        public static final ProtoAdapter<Pa> ADAPTER = new a();
        public static final Long DEFAULT_LMT = 0L;
        public static final String DEFAULT_VIDEO_ID = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 2)
        public final Long lmt;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String video_id;

        /* loaded from: classes3.dex */
        public static final class Builder extends Message.Builder<Pa, Builder> {
            public Long lmt;
            public String video_id;

            public Builder lmt(Long l) {
                this.lmt = l;
                return this;
            }

            public Builder video_id(String str) {
                this.video_id = str;
                return this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.Message.Builder
            public Pa build() {
                return new Pa(this.video_id, this.lmt, super.buildUnknownFields());
            }
        }

        /* loaded from: classes3.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, Pa.class, "type.googleapis.com/video_streaming.Kob.Pa", Syntax.PROTO_2, (Object) null);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public Pa decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 2) {
                                protoReader.readUnknownField(nextTag);
                            } else {
                                builder.lmt(ProtoAdapter.UINT64.decode(protoReader));
                            }
                        } else {
                            builder.video_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, Pa pa) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pa.video_id);
                ProtoAdapter.UINT64.encodeWithTag(protoWriter, 2, pa.lmt);
                protoWriter.writeBytes(pa.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Pa pa) {
                return ProtoAdapter.STRING.encodedSizeWithTag(1, pa.video_id) + ProtoAdapter.UINT64.encodedSizeWithTag(2, pa.lmt) + pa.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Pa redact(Pa pa) {
                Builder newBuilder = pa.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Pa(String str, Long l) {
            this(str, l, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Pa)) {
                return false;
            }
            Pa pa = (Pa) obj;
            if (unknownFields().equals(pa.unknownFields()) && Internal.equals(this.video_id, pa.video_id) && Internal.equals(this.lmt, pa.lmt)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                String str = this.video_id;
                int i3 = 0;
                if (str != null) {
                    i = str.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                Long l = this.lmt;
                if (l != null) {
                    i3 = l.hashCode();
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
            if (this.video_id != null) {
                sb.append(", video_id=");
                sb.append(Internal.sanitize(this.video_id));
            }
            if (this.lmt != null) {
                sb.append(", lmt=");
                sb.append(this.lmt);
            }
            StringBuilder replace = sb.replace(0, 2, "Pa{");
            replace.append('}');
            return replace.toString();
        }

        public Pa(String str, Long l, ByteString byteString) {
            super(ADAPTER, byteString);
            this.video_id = str;
            this.lmt = l;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.video_id = this.video_id;
            builder.lmt = this.lmt;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Kob.class, "type.googleapis.com/video_streaming.Kob", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Kob decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        protoReader.readUnknownField(nextTag);
                    } else {
                        builder.EW.add(Pa.ADAPTER.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Kob kob) {
            Pa.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, kob.EW);
            protoWriter.writeBytes(kob.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Kob kob) {
            return Pa.ADAPTER.asRepeated().encodedSizeWithTag(1, kob.EW) + kob.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Kob redact(Kob kob) {
            Builder newBuilder = kob.newBuilder();
            Internal.redactElements(newBuilder.EW, Pa.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Kob(List<Pa> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Kob)) {
            return false;
        }
        Kob kob = (Kob) obj;
        if (unknownFields().equals(kob.unknownFields()) && this.EW.equals(kob.EW)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (unknownFields().hashCode() * 37) + this.EW.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.EW.isEmpty()) {
            sb.append(", EW=");
            sb.append(this.EW);
        }
        StringBuilder replace = sb.replace(0, 2, "Kob{");
        replace.append('}');
        return replace.toString();
    }

    public Kob(List<Pa> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.EW = Internal.immutableCopyOf("EW", list);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.EW = Internal.copyOf(this.EW);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
