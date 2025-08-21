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
public final class Image extends Message<Image, Builder> {
    public static final String DEFAULT_ICON = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer height;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer height5;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String icon;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer width;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer width4;
    public static final ProtoAdapter<Image> ADAPTER = new a();
    public static final Integer DEFAULT_WIDTH = 0;
    public static final Integer DEFAULT_HEIGHT = 0;
    public static final Integer DEFAULT_WIDTH4 = 0;
    public static final Integer DEFAULT_HEIGHT5 = 0;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<Image, Builder> {
        public Integer height;
        public Integer height5;
        public String icon;
        public Integer width;
        public Integer width4;

        public Builder height(Integer num) {
            this.height = num;
            return this;
        }

        public Builder height5(Integer num) {
            this.height5 = num;
            return this;
        }

        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        public Builder width(Integer num) {
            this.width = num;
            return this;
        }

        public Builder width4(Integer num) {
            this.width4 = num;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Image build() {
            return new Image(this.icon, this.width, this.height, this.width4, this.height5, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Image.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Image decode(ProtoReader protoReader) {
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
                                        builder.height5(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.width4(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.height(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.width(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.icon(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Image image) {
            String str = image.icon;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            Integer num = image.width;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, num);
            }
            Integer num2 = image.height;
            if (num2 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, num2);
            }
            Integer num3 = image.width4;
            if (num3 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, num3);
            }
            Integer num4 = image.height5;
            if (num4 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, num4);
            }
            protoWriter.writeBytes(image.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Image image) {
            int i;
            int i2;
            int i3;
            int i4;
            String str = image.icon;
            int i5 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            Integer num = image.width;
            if (num != null) {
                i2 = ProtoAdapter.INT32.encodedSizeWithTag(2, num);
            } else {
                i2 = 0;
            }
            int i6 = i + i2;
            Integer num2 = image.height;
            if (num2 != null) {
                i3 = ProtoAdapter.INT32.encodedSizeWithTag(3, num2);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            Integer num3 = image.width4;
            if (num3 != null) {
                i4 = ProtoAdapter.INT32.encodedSizeWithTag(4, num3);
            } else {
                i4 = 0;
            }
            int i8 = i7 + i4;
            Integer num4 = image.height5;
            if (num4 != null) {
                i5 = ProtoAdapter.INT32.encodedSizeWithTag(5, num4);
            }
            return i8 + i5 + image.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Image redact(Image image) {
            Builder newBuilder = image.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Image(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this(str, num, num2, num3, num4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Image)) {
            return false;
        }
        Image image = (Image) obj;
        if (unknownFields().equals(image.unknownFields()) && Internal.equals(this.icon, image.icon) && Internal.equals(this.width, image.width) && Internal.equals(this.height, image.height) && Internal.equals(this.width4, image.width4) && Internal.equals(this.height5, image.height5)) {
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
            String str = this.icon;
            int i6 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i7 = (hashCode + i) * 37;
            Integer num = this.width;
            if (num != null) {
                i2 = num.hashCode();
            } else {
                i2 = 0;
            }
            int i8 = (i7 + i2) * 37;
            Integer num2 = this.height;
            if (num2 != null) {
                i3 = num2.hashCode();
            } else {
                i3 = 0;
            }
            int i9 = (i8 + i3) * 37;
            Integer num3 = this.width4;
            if (num3 != null) {
                i4 = num3.hashCode();
            } else {
                i4 = 0;
            }
            int i10 = (i9 + i4) * 37;
            Integer num4 = this.height5;
            if (num4 != null) {
                i6 = num4.hashCode();
            }
            int i11 = i10 + i6;
            this.hashCode = i11;
            return i11;
        }
        return i5;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.width != null) {
            sb.append(", width=");
            sb.append(this.width);
        }
        if (this.height != null) {
            sb.append(", height=");
            sb.append(this.height);
        }
        if (this.width4 != null) {
            sb.append(", width4=");
            sb.append(this.width4);
        }
        if (this.height5 != null) {
            sb.append(", height5=");
            sb.append(this.height5);
        }
        StringBuilder replace = sb.replace(0, 2, "Image{");
        replace.append('}');
        return replace.toString();
    }

    public Image(String str, Integer num, Integer num2, Integer num3, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = str;
        this.width = num;
        this.height = num2;
        this.width4 = num3;
        this.height5 = num4;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon = this.icon;
        builder.width = this.width;
        builder.height = this.height;
        builder.width4 = this.width4;
        builder.height5 = this.height5;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
