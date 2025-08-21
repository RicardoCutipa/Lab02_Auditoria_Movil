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
public final class SubscribeButton extends Message<SubscribeButton, Builder> {
    public static final ProtoAdapter<SubscribeButton> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ButtonRenderer#ADAPTER", tag = 55419609)
    public final ButtonRenderer buttonRenderer;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SubscribeButton, Builder> {
        public ButtonRenderer buttonRenderer;

        public Builder buttonRenderer(ButtonRenderer buttonRenderer) {
            this.buttonRenderer = buttonRenderer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SubscribeButton build() {
            return new SubscribeButton(this.buttonRenderer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SubscribeButton.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SubscribeButton decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 55419609) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.buttonRenderer(ButtonRenderer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SubscribeButton subscribeButton) {
            ButtonRenderer buttonRenderer = subscribeButton.buttonRenderer;
            if (buttonRenderer != null) {
                ButtonRenderer.ADAPTER.encodeWithTag(protoWriter, 55419609, buttonRenderer);
            }
            protoWriter.writeBytes(subscribeButton.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SubscribeButton subscribeButton) {
            int i;
            ButtonRenderer buttonRenderer = subscribeButton.buttonRenderer;
            if (buttonRenderer != null) {
                i = ButtonRenderer.ADAPTER.encodedSizeWithTag(55419609, buttonRenderer);
            } else {
                i = 0;
            }
            return i + subscribeButton.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SubscribeButton redact(SubscribeButton subscribeButton) {
            Builder newBuilder = subscribeButton.newBuilder();
            ButtonRenderer buttonRenderer = newBuilder.buttonRenderer;
            if (buttonRenderer != null) {
                newBuilder.buttonRenderer = ButtonRenderer.ADAPTER.redact(buttonRenderer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SubscribeButton(ButtonRenderer buttonRenderer) {
        this(buttonRenderer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SubscribeButton)) {
            return false;
        }
        SubscribeButton subscribeButton = (SubscribeButton) obj;
        if (unknownFields().equals(subscribeButton.unknownFields()) && Internal.equals(this.buttonRenderer, subscribeButton.buttonRenderer)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ButtonRenderer buttonRenderer = this.buttonRenderer;
            if (buttonRenderer != null) {
                i = buttonRenderer.hashCode();
            } else {
                i = 0;
            }
            int i3 = hashCode + i;
            this.hashCode = i3;
            return i3;
        }
        return i2;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.buttonRenderer != null) {
            sb.append(", buttonRenderer=");
            sb.append(this.buttonRenderer);
        }
        StringBuilder replace = sb.replace(0, 2, "SubscribeButton{");
        replace.append('}');
        return replace.toString();
    }

    public SubscribeButton(ButtonRenderer buttonRenderer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.buttonRenderer = buttonRenderer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.buttonRenderer = this.buttonRenderer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
