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
public final class ActionButtonRenderer extends Message<ActionButtonRenderer, Builder> {
    public static final ProtoAdapter<ActionButtonRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ActionButtonRenderer$ActionTextRenderer#ADAPTER", tag = 154950953)
    public final ActionTextRenderer actionText;

    /* loaded from: classes5.dex */
    public static final class ActionTextRenderer extends Message<ActionTextRenderer, Builder> {
        public static final ProtoAdapter<ActionTextRenderer> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 1)
        public final TextContainer title;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<ActionTextRenderer, Builder> {
            public TextContainer title;

            public Builder title(TextContainer textContainer) {
                this.title = textContainer;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public ActionTextRenderer build() {
                return new ActionTextRenderer(this.title, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, ActionTextRenderer.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public ActionTextRenderer decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.title(TextContainer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, ActionTextRenderer actionTextRenderer) {
                TextContainer textContainer = actionTextRenderer.title;
                if (textContainer != null) {
                    TextContainer.ADAPTER.encodeWithTag(protoWriter, 1, textContainer);
                }
                protoWriter.writeBytes(actionTextRenderer.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(ActionTextRenderer actionTextRenderer) {
                int i;
                TextContainer textContainer = actionTextRenderer.title;
                if (textContainer != null) {
                    i = TextContainer.ADAPTER.encodedSizeWithTag(1, textContainer);
                } else {
                    i = 0;
                }
                return i + actionTextRenderer.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public ActionTextRenderer redact(ActionTextRenderer actionTextRenderer) {
                Builder newBuilder = actionTextRenderer.newBuilder();
                TextContainer textContainer = newBuilder.title;
                if (textContainer != null) {
                    newBuilder.title = TextContainer.ADAPTER.redact(textContainer);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public ActionTextRenderer(TextContainer textContainer) {
            this(textContainer, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ActionTextRenderer)) {
                return false;
            }
            ActionTextRenderer actionTextRenderer = (ActionTextRenderer) obj;
            if (unknownFields().equals(actionTextRenderer.unknownFields()) && Internal.equals(this.title, actionTextRenderer.title)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                TextContainer textContainer = this.title;
                if (textContainer != null) {
                    i = textContainer.hashCode();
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
            if (this.title != null) {
                sb.append(", title=");
                sb.append(this.title);
            }
            StringBuilder replace = sb.replace(0, 2, "ActionTextRenderer{");
            replace.append('}');
            return replace.toString();
        }

        public ActionTextRenderer(TextContainer textContainer, ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = textContainer;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.title = this.title;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ActionButtonRenderer, Builder> {
        public ActionTextRenderer actionText;

        public Builder actionText(ActionTextRenderer actionTextRenderer) {
            this.actionText = actionTextRenderer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ActionButtonRenderer build() {
            return new ActionButtonRenderer(this.actionText, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ActionButtonRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ActionButtonRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 154950953) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.actionText(ActionTextRenderer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ActionButtonRenderer actionButtonRenderer) {
            ActionTextRenderer actionTextRenderer = actionButtonRenderer.actionText;
            if (actionTextRenderer != null) {
                ActionTextRenderer.ADAPTER.encodeWithTag(protoWriter, 154950953, actionTextRenderer);
            }
            protoWriter.writeBytes(actionButtonRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ActionButtonRenderer actionButtonRenderer) {
            int i;
            ActionTextRenderer actionTextRenderer = actionButtonRenderer.actionText;
            if (actionTextRenderer != null) {
                i = ActionTextRenderer.ADAPTER.encodedSizeWithTag(154950953, actionTextRenderer);
            } else {
                i = 0;
            }
            return i + actionButtonRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ActionButtonRenderer redact(ActionButtonRenderer actionButtonRenderer) {
            Builder newBuilder = actionButtonRenderer.newBuilder();
            ActionTextRenderer actionTextRenderer = newBuilder.actionText;
            if (actionTextRenderer != null) {
                newBuilder.actionText = ActionTextRenderer.ADAPTER.redact(actionTextRenderer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ActionButtonRenderer(ActionTextRenderer actionTextRenderer) {
        this(actionTextRenderer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActionButtonRenderer)) {
            return false;
        }
        ActionButtonRenderer actionButtonRenderer = (ActionButtonRenderer) obj;
        if (unknownFields().equals(actionButtonRenderer.unknownFields()) && Internal.equals(this.actionText, actionButtonRenderer.actionText)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ActionTextRenderer actionTextRenderer = this.actionText;
            if (actionTextRenderer != null) {
                i = actionTextRenderer.hashCode();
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
        if (this.actionText != null) {
            sb.append(", actionText=");
            sb.append(this.actionText);
        }
        StringBuilder replace = sb.replace(0, 2, "ActionButtonRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public ActionButtonRenderer(ActionTextRenderer actionTextRenderer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.actionText = actionTextRenderer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.actionText = this.actionText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
