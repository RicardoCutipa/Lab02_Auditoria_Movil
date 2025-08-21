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
public final class FilterOption extends Message<FilterOption, Builder> {
    public static final String DEFAULT_OPTION = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String option;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer tag;
    @WireField(adapter = "com.youtube.proto.TextBox#ADAPTER", tag = 1)
    public final TextBox textBox;
    public static final ProtoAdapter<FilterOption> ADAPTER = new a();
    public static final Integer DEFAULT_TAG = 0;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<FilterOption, Builder> {
        public String option;
        public Integer tag;
        public TextBox textBox;

        public Builder option(String str) {
            this.option = str;
            return this;
        }

        public Builder tag(Integer num) {
            this.tag = num;
            return this;
        }

        public Builder textBox(TextBox textBox) {
            this.textBox = textBox;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public FilterOption build() {
            return new FilterOption(this.textBox, this.tag, this.option, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, FilterOption.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public FilterOption decode(ProtoReader protoReader) {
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
                                builder.option(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.tag(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.textBox(TextBox.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, FilterOption filterOption) {
            TextBox textBox = filterOption.textBox;
            if (textBox != null) {
                TextBox.ADAPTER.encodeWithTag(protoWriter, 1, textBox);
            }
            Integer num = filterOption.tag;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, num);
            }
            String str = filterOption.option;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str);
            }
            protoWriter.writeBytes(filterOption.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(FilterOption filterOption) {
            int i;
            int i2;
            TextBox textBox = filterOption.textBox;
            int i3 = 0;
            if (textBox != null) {
                i = TextBox.ADAPTER.encodedSizeWithTag(1, textBox);
            } else {
                i = 0;
            }
            Integer num = filterOption.tag;
            if (num != null) {
                i2 = ProtoAdapter.INT32.encodedSizeWithTag(2, num);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            String str = filterOption.option;
            if (str != null) {
                i3 = ProtoAdapter.STRING.encodedSizeWithTag(3, str);
            }
            return i4 + i3 + filterOption.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public FilterOption redact(FilterOption filterOption) {
            Builder newBuilder = filterOption.newBuilder();
            TextBox textBox = newBuilder.textBox;
            if (textBox != null) {
                newBuilder.textBox = TextBox.ADAPTER.redact(textBox);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public FilterOption(TextBox textBox, Integer num, String str) {
        this(textBox, num, str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FilterOption)) {
            return false;
        }
        FilterOption filterOption = (FilterOption) obj;
        if (unknownFields().equals(filterOption.unknownFields()) && Internal.equals(this.textBox, filterOption.textBox) && Internal.equals(this.tag, filterOption.tag) && Internal.equals(this.option, filterOption.option)) {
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
            TextBox textBox = this.textBox;
            int i4 = 0;
            if (textBox != null) {
                i = textBox.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            Integer num = this.tag;
            if (num != null) {
                i2 = num.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            String str = this.option;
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
        if (this.textBox != null) {
            sb.append(", textBox=");
            sb.append(this.textBox);
        }
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        if (this.option != null) {
            sb.append(", option=");
            sb.append(this.option);
        }
        StringBuilder replace = sb.replace(0, 2, "FilterOption{");
        replace.append('}');
        return replace.toString();
    }

    public FilterOption(TextBox textBox, Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.textBox = textBox;
        this.tag = num;
        this.option = str;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.textBox = this.textBox;
        builder.tag = this.tag;
        builder.option = this.option;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
