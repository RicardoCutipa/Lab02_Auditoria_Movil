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
public final class ContinuationRender extends Message<ContinuationRender, Builder> {
    public static final ProtoAdapter<ContinuationRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ContinuationRender$Continuation#ADAPTER", tag = 52047593)
    public final Continuation next;
    @WireField(adapter = "com.youtube.proto.ContinuationRender$TabParams#ADAPTER", tag = 60487319)
    public final TabParams params;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ContinuationRender, Builder> {
        public Continuation next;
        public TabParams params;

        public Builder next(Continuation continuation) {
            this.next = continuation;
            return this;
        }

        public Builder params(TabParams tabParams) {
            this.params = tabParams;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ContinuationRender build() {
            return new ContinuationRender(this.next, this.params, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class Continuation extends Message<Continuation, Builder> {
        public static final ProtoAdapter<Continuation> ADAPTER = new a();
        public static final String DEFAULT_TOKEN = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String token;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<Continuation, Builder> {
            public String token;

            public Builder token(String str) {
                this.token = str;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public Continuation build() {
                return new Continuation(this.token, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, Continuation.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public Continuation decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.token(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, Continuation continuation) {
                String str = continuation.token;
                if (str != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
                }
                protoWriter.writeBytes(continuation.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Continuation continuation) {
                int i;
                String str = continuation.token;
                if (str != null) {
                    i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
                } else {
                    i = 0;
                }
                return i + continuation.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Continuation redact(Continuation continuation) {
                Builder newBuilder = continuation.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Continuation(String str) {
            this(str, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Continuation)) {
                return false;
            }
            Continuation continuation = (Continuation) obj;
            if (unknownFields().equals(continuation.unknownFields()) && Internal.equals(this.token, continuation.token)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                String str = this.token;
                if (str != null) {
                    i = str.hashCode();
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
            if (this.token != null) {
                sb.append(", token=");
                sb.append(this.token);
            }
            StringBuilder replace = sb.replace(0, 2, "Continuation{");
            replace.append('}');
            return replace.toString();
        }

        public Continuation(String str, ByteString byteString) {
            super(ADAPTER, byteString);
            this.token = str;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.token = this.token;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class TabParams extends Message<TabParams, Builder> {
        public static final ProtoAdapter<TabParams> ADAPTER = new a();
        public static final String DEFAULT_TEXT = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String text;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<TabParams, Builder> {
            public String text;

            public Builder text(String str) {
                this.text = str;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public TabParams build() {
                return new TabParams(this.text, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, TabParams.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public TabParams decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, TabParams tabParams) {
                String str = tabParams.text;
                if (str != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
                }
                protoWriter.writeBytes(tabParams.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(TabParams tabParams) {
                int i;
                String str = tabParams.text;
                if (str != null) {
                    i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
                } else {
                    i = 0;
                }
                return i + tabParams.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public TabParams redact(TabParams tabParams) {
                Builder newBuilder = tabParams.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public TabParams(String str) {
            this(str, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TabParams)) {
                return false;
            }
            TabParams tabParams = (TabParams) obj;
            if (unknownFields().equals(tabParams.unknownFields()) && Internal.equals(this.text, tabParams.text)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                String str = this.text;
                if (str != null) {
                    i = str.hashCode();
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
            if (this.text != null) {
                sb.append(", text=");
                sb.append(this.text);
            }
            StringBuilder replace = sb.replace(0, 2, "TabParams{");
            replace.append('}');
            return replace.toString();
        }

        public TabParams(String str, ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.text = this.text;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ContinuationRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ContinuationRender decode(ProtoReader protoReader) {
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
                            builder.params(TabParams.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.next(Continuation.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ContinuationRender continuationRender) {
            Continuation continuation = continuationRender.next;
            if (continuation != null) {
                Continuation.ADAPTER.encodeWithTag(protoWriter, 52047593, continuation);
            }
            TabParams tabParams = continuationRender.params;
            if (tabParams != null) {
                TabParams.ADAPTER.encodeWithTag(protoWriter, 60487319, tabParams);
            }
            protoWriter.writeBytes(continuationRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ContinuationRender continuationRender) {
            int i;
            Continuation continuation = continuationRender.next;
            int i2 = 0;
            if (continuation != null) {
                i = Continuation.ADAPTER.encodedSizeWithTag(52047593, continuation);
            } else {
                i = 0;
            }
            TabParams tabParams = continuationRender.params;
            if (tabParams != null) {
                i2 = TabParams.ADAPTER.encodedSizeWithTag(60487319, tabParams);
            }
            return i + i2 + continuationRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ContinuationRender redact(ContinuationRender continuationRender) {
            Builder newBuilder = continuationRender.newBuilder();
            Continuation continuation = newBuilder.next;
            if (continuation != null) {
                newBuilder.next = Continuation.ADAPTER.redact(continuation);
            }
            TabParams tabParams = newBuilder.params;
            if (tabParams != null) {
                newBuilder.params = TabParams.ADAPTER.redact(tabParams);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ContinuationRender(Continuation continuation, TabParams tabParams) {
        this(continuation, tabParams, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContinuationRender)) {
            return false;
        }
        ContinuationRender continuationRender = (ContinuationRender) obj;
        if (unknownFields().equals(continuationRender.unknownFields()) && Internal.equals(this.next, continuationRender.next) && Internal.equals(this.params, continuationRender.params)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Continuation continuation = this.next;
            int i3 = 0;
            if (continuation != null) {
                i = continuation.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            TabParams tabParams = this.params;
            if (tabParams != null) {
                i3 = tabParams.hashCode();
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
        if (this.next != null) {
            sb.append(", next=");
            sb.append(this.next);
        }
        if (this.params != null) {
            sb.append(", params=");
            sb.append(this.params);
        }
        StringBuilder replace = sb.replace(0, 2, "ContinuationRender{");
        replace.append('}');
        return replace.toString();
    }

    public ContinuationRender(Continuation continuation, TabParams tabParams, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next = continuation;
        this.params = tabParams;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next = this.next;
        builder.params = this.params;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
