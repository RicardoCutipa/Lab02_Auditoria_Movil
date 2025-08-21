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
public final class PageControl extends Message<PageControl, Builder> {
    public static final ProtoAdapter<PageControl> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Text1#ADAPTER", tag = 52047593)
    public final Text1 nextText;
    @WireField(adapter = "com.youtube.proto.Text1#ADAPTER", tag = 60487319)
    public final Text1 preload;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PageControl, Builder> {
        public Text1 nextText;
        public Text1 preload;

        public Builder nextText(Text1 text1) {
            this.nextText = text1;
            return this;
        }

        public Builder preload(Text1 text1) {
            this.preload = text1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PageControl build() {
            return new PageControl(this.nextText, this.preload, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PageControl.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PageControl decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 52047593) {
                        if (nextTag != 60487319) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.preload(Text1.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.nextText(Text1.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PageControl pageControl) {
            Text1 text1 = pageControl.nextText;
            if (text1 != null) {
                Text1.ADAPTER.encodeWithTag(protoWriter, 52047593, text1);
            }
            Text1 text12 = pageControl.preload;
            if (text12 != null) {
                Text1.ADAPTER.encodeWithTag(protoWriter, 60487319, text12);
            }
            protoWriter.writeBytes(pageControl.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PageControl pageControl) {
            int i;
            Text1 text1 = pageControl.nextText;
            int i2 = 0;
            if (text1 != null) {
                i = Text1.ADAPTER.encodedSizeWithTag(52047593, text1);
            } else {
                i = 0;
            }
            Text1 text12 = pageControl.preload;
            if (text12 != null) {
                i2 = Text1.ADAPTER.encodedSizeWithTag(60487319, text12);
            }
            return i + i2 + pageControl.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PageControl redact(PageControl pageControl) {
            Builder newBuilder = pageControl.newBuilder();
            Text1 text1 = newBuilder.nextText;
            if (text1 != null) {
                newBuilder.nextText = Text1.ADAPTER.redact(text1);
            }
            Text1 text12 = newBuilder.preload;
            if (text12 != null) {
                newBuilder.preload = Text1.ADAPTER.redact(text12);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PageControl(Text1 text1, Text1 text12) {
        this(text1, text12, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PageControl)) {
            return false;
        }
        PageControl pageControl = (PageControl) obj;
        if (unknownFields().equals(pageControl.unknownFields()) && Internal.equals(this.nextText, pageControl.nextText) && Internal.equals(this.preload, pageControl.preload)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Text1 text1 = this.nextText;
            int i3 = 0;
            if (text1 != null) {
                i = text1.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            Text1 text12 = this.preload;
            if (text12 != null) {
                i3 = text12.hashCode();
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
        if (this.nextText != null) {
            sb.append(", nextText=");
            sb.append(this.nextText);
        }
        if (this.preload != null) {
            sb.append(", preload=");
            sb.append(this.preload);
        }
        StringBuilder replace = sb.replace(0, 2, "PageControl{");
        replace.append('}');
        return replace.toString();
    }

    public PageControl(Text1 text1, Text1 text12, ByteString byteString) {
        super(ADAPTER, byteString);
        this.nextText = text1;
        this.preload = text12;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.nextText = this.nextText;
        builder.preload = this.preload;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
