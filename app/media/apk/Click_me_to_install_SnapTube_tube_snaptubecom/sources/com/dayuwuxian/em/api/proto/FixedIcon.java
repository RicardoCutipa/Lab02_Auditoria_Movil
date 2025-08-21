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
public final class FixedIcon extends Message<FixedIcon, Builder> {
    public static final String DEFAULT_BACKGROUND = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_INTENT = "";
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String background;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String intent;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> meta_data;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;
    public static final ProtoAdapter<FixedIcon> ADAPTER = new a();
    public static final Long DEFAULT_ID = 0L;

    /* loaded from: classes2.dex */
    public static final class Builder extends Message.Builder<FixedIcon, Builder> {
        public String background;
        public String icon;
        public Long id;
        public String intent;
        public Map<String, String> meta_data = Internal.newMutableMap();
        public String name;

        public Builder background(String str) {
            this.background = str;
            return this;
        }

        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        public Builder id(Long l) {
            this.id = l;
            return this;
        }

        public Builder intent(String str) {
            this.intent = str;
            return this;
        }

        public Builder meta_data(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.meta_data = map;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public FixedIcon build() {
            return new FixedIcon(this.id, this.name, this.icon, this.intent, this.meta_data, this.background, super.buildUnknownFields());
        }
    }

    /* loaded from: classes2.dex */
    public static final class a extends ProtoAdapter {
        public final ProtoAdapter a;

        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, FixedIcon.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.a = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public FixedIcon decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.icon(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.intent(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.meta_data.putAll((Map) this.a.decode(protoReader));
                            break;
                        case 6:
                            builder.background(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, FixedIcon fixedIcon) {
            Long l = fixedIcon.id;
            if (l != null) {
                ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, l);
            }
            String str = fixedIcon.name;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            String str2 = fixedIcon.icon;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str2);
            }
            String str3 = fixedIcon.intent;
            if (str3 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, str3);
            }
            this.a.encodeWithTag(protoWriter, 5, fixedIcon.meta_data);
            String str4 = fixedIcon.background;
            if (str4 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, str4);
            }
            protoWriter.writeBytes(fixedIcon.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(FixedIcon fixedIcon) {
            int i;
            int i2;
            int i3;
            int i4;
            Long l = fixedIcon.id;
            int i5 = 0;
            if (l != null) {
                i = ProtoAdapter.INT64.encodedSizeWithTag(1, l);
            } else {
                i = 0;
            }
            String str = fixedIcon.name;
            if (str != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i2 = 0;
            }
            int i6 = i + i2;
            String str2 = fixedIcon.icon;
            if (str2 != null) {
                i3 = ProtoAdapter.STRING.encodedSizeWithTag(3, str2);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            String str3 = fixedIcon.intent;
            if (str3 != null) {
                i4 = ProtoAdapter.STRING.encodedSizeWithTag(4, str3);
            } else {
                i4 = 0;
            }
            int encodedSizeWithTag = i7 + i4 + this.a.encodedSizeWithTag(5, fixedIcon.meta_data);
            String str4 = fixedIcon.background;
            if (str4 != null) {
                i5 = ProtoAdapter.STRING.encodedSizeWithTag(6, str4);
            }
            return encodedSizeWithTag + i5 + fixedIcon.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public FixedIcon redact(FixedIcon fixedIcon) {
            Builder newBuilder = fixedIcon.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public FixedIcon(Long l, String str, String str2, String str3, Map<String, String> map, String str4) {
        this(l, str, str2, str3, map, str4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FixedIcon)) {
            return false;
        }
        FixedIcon fixedIcon = (FixedIcon) obj;
        if (unknownFields().equals(fixedIcon.unknownFields()) && Internal.equals(this.id, fixedIcon.id) && Internal.equals(this.name, fixedIcon.name) && Internal.equals(this.icon, fixedIcon.icon) && Internal.equals(this.intent, fixedIcon.intent) && this.meta_data.equals(fixedIcon.meta_data) && Internal.equals(this.background, fixedIcon.background)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.hashCode;
        if (i5 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Long l = this.id;
            int i6 = 0;
            if (l != null) {
                i = l.hashCode();
            } else {
                i = 0;
            }
            int i7 = (hashCode + i) * 37;
            String str = this.name;
            if (str != null) {
                i2 = str.hashCode();
            } else {
                i2 = 0;
            }
            int i8 = (i7 + i2) * 37;
            String str2 = this.icon;
            if (str2 != null) {
                i3 = str2.hashCode();
            } else {
                i3 = 0;
            }
            int i9 = (i8 + i3) * 37;
            String str3 = this.intent;
            if (str3 != null) {
                i4 = str3.hashCode();
            } else {
                i4 = 0;
            }
            int hashCode2 = (((i9 + i4) * 37) + this.meta_data.hashCode()) * 37;
            String str4 = this.background;
            if (str4 != null) {
                i6 = str4.hashCode();
            }
            int i10 = hashCode2 + i6;
            this.hashCode = i10;
            return i10;
        }
        return i5;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.intent != null) {
            sb.append(", intent=");
            sb.append(this.intent);
        }
        if (!this.meta_data.isEmpty()) {
            sb.append(", meta_data=");
            sb.append(this.meta_data);
        }
        if (this.background != null) {
            sb.append(", background=");
            sb.append(this.background);
        }
        StringBuilder replace = sb.replace(0, 2, "FixedIcon{");
        replace.append('}');
        return replace.toString();
    }

    public FixedIcon(Long l, String str, String str2, String str3, Map<String, String> map, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = l;
        this.name = str;
        this.icon = str2;
        this.intent = str3;
        this.meta_data = Internal.immutableCopyOf("meta_data", map);
        this.background = str4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.name = this.name;
        builder.icon = this.icon;
        builder.intent = this.intent;
        builder.meta_data = Internal.copyOf("meta_data", this.meta_data);
        builder.background = this.background;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
