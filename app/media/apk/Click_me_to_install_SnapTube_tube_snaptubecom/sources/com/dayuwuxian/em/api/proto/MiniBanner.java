package com.dayuwuxian.em.api.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;
/* loaded from: classes2.dex */
public final class MiniBanner extends Message<MiniBanner, Builder> {
    public static final String DEFAULT_ACTION = "";
    public static final String DEFAULT_COVER = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String action;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cover;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> meta_data;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;
    public static final ProtoAdapter<MiniBanner> ADAPTER = new a();
    public static final Long DEFAULT_ID = 0L;

    /* loaded from: classes2.dex */
    public static final class Builder extends Message.Builder<MiniBanner, Builder> {
        public String action;
        public String cover;
        public Long id;
        public Map<String, String> meta_data = Internal.newMutableMap();
        public String title;

        public Builder action(String str) {
            this.action = str;
            return this;
        }

        public Builder cover(String str) {
            this.cover = str;
            return this;
        }

        public Builder id(Long l) {
            this.id = l;
            return this;
        }

        public Builder meta_data(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.meta_data = map;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public MiniBanner build() {
            return new MiniBanner(this.id, this.title, this.cover, this.action, this.meta_data, super.buildUnknownFields());
        }
    }

    /* loaded from: classes2.dex */
    public static final class a extends ProtoAdapter {
        public final ProtoAdapter a;

        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, MiniBanner.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.a = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public MiniBanner decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 4) {
                                    if (nextTag != 5) {
                                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.meta_data.putAll((Map) this.a.decode(protoReader));
                                    }
                                } else {
                                    builder.action(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.cover(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, MiniBanner miniBanner) {
            Long l = miniBanner.id;
            if (l != null) {
                ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, l);
            }
            String str = miniBanner.title;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            String str2 = miniBanner.cover;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str2);
            }
            String str3 = miniBanner.action;
            if (str3 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, str3);
            }
            this.a.encodeWithTag(protoWriter, 5, miniBanner.meta_data);
            protoWriter.writeBytes(miniBanner.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(MiniBanner miniBanner) {
            int i;
            int i2;
            int i3;
            Long l = miniBanner.id;
            int i4 = 0;
            if (l != null) {
                i = ProtoAdapter.INT64.encodedSizeWithTag(1, l);
            } else {
                i = 0;
            }
            String str = miniBanner.title;
            if (str != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i2 = 0;
            }
            int i5 = i + i2;
            String str2 = miniBanner.cover;
            if (str2 != null) {
                i3 = ProtoAdapter.STRING.encodedSizeWithTag(3, str2);
            } else {
                i3 = 0;
            }
            int i6 = i5 + i3;
            String str3 = miniBanner.action;
            if (str3 != null) {
                i4 = ProtoAdapter.STRING.encodedSizeWithTag(4, str3);
            }
            return i6 + i4 + this.a.encodedSizeWithTag(5, miniBanner.meta_data) + miniBanner.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public MiniBanner redact(MiniBanner miniBanner) {
            Builder newBuilder = miniBanner.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public MiniBanner(Long l, String str, String str2, String str3, Map<String, String> map) {
        this(l, str, str2, str3, map, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MiniBanner)) {
            return false;
        }
        MiniBanner miniBanner = (MiniBanner) obj;
        if (unknownFields().equals(miniBanner.unknownFields()) && Internal.equals(this.id, miniBanner.id) && Internal.equals(this.title, miniBanner.title) && Internal.equals(this.cover, miniBanner.cover) && Internal.equals(this.action, miniBanner.action) && this.meta_data.equals(miniBanner.meta_data)) {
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
            Long l = this.id;
            int i5 = 0;
            if (l != null) {
                i = l.hashCode();
            } else {
                i = 0;
            }
            int i6 = (hashCode + i) * 37;
            String str = this.title;
            if (str != null) {
                i2 = str.hashCode();
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 37;
            String str2 = this.cover;
            if (str2 != null) {
                i3 = str2.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 37;
            String str3 = this.action;
            if (str3 != null) {
                i5 = str3.hashCode();
            }
            int hashCode2 = ((i8 + i5) * 37) + this.meta_data.hashCode();
            this.hashCode = hashCode2;
            return hashCode2;
        }
        return i4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.cover != null) {
            sb.append(", cover=");
            sb.append(this.cover);
        }
        if (this.action != null) {
            sb.append(", action=");
            sb.append(this.action);
        }
        if (!this.meta_data.isEmpty()) {
            sb.append(", meta_data=");
            sb.append(this.meta_data);
        }
        StringBuilder replace = sb.replace(0, 2, "MiniBanner{");
        replace.append('}');
        return replace.toString();
    }

    public MiniBanner(Long l, String str, String str2, String str3, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = l;
        this.title = str;
        this.cover = str2;
        this.action = str3;
        this.meta_data = Internal.immutableCopyOf("meta_data", map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.title = this.title;
        builder.cover = this.cover;
        builder.action = this.action;
        builder.meta_data = Internal.copyOf("meta_data", this.meta_data);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
