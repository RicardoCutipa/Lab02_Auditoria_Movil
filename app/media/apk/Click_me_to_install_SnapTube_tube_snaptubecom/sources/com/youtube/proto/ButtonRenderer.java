package com.youtube.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class ButtonRenderer extends Message<ButtonRenderer, Builder> {
    public static final ProtoAdapter<ButtonRenderer> ADAPTER = new a();
    public static final String DEFAULT_CHANNELID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String channelId;
    @WireField(adapter = "com.youtube.proto.ButtonRenderer$NextEndpointContainer1#ADAPTER", tag = 27)
    public final NextEndpointContainer1 container;
    @WireField(adapter = "com.youtube.proto.RunsRichText#ADAPTER", tag = 1)
    public final RunsRichText text;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ButtonRenderer, Builder> {
        public String channelId;
        public NextEndpointContainer1 container;
        public RunsRichText text;

        public Builder channelId(String str) {
            this.channelId = str;
            return this;
        }

        public Builder container(NextEndpointContainer1 nextEndpointContainer1) {
            this.container = nextEndpointContainer1;
            return this;
        }

        public Builder text(RunsRichText runsRichText) {
            this.text = runsRichText;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ButtonRenderer build() {
            return new ButtonRenderer(this.text, this.channelId, this.container, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class NextEndpointContainer1 extends Message<NextEndpointContainer1, Builder> {
        public static final ProtoAdapter<NextEndpointContainer1> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.ButtonRenderer$NextEndpointContainer1$NextEndpointContainer2#ADAPTER", tag = 136076983)
        public final NextEndpointContainer2 navigationEndPoint;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<NextEndpointContainer1, Builder> {
            public NextEndpointContainer2 navigationEndPoint;

            public Builder navigationEndPoint(NextEndpointContainer2 nextEndpointContainer2) {
                this.navigationEndPoint = nextEndpointContainer2;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public NextEndpointContainer1 build() {
                return new NextEndpointContainer1(this.navigationEndPoint, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class NextEndpointContainer2 extends Message<NextEndpointContainer2, Builder> {
            public static final ProtoAdapter<NextEndpointContainer2> ADAPTER = new a();
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.youtube.proto.ButtonRenderer$NextEndpointContainer1$NextEndpointContainer2$NextEndpointContainer3#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
            public final List<NextEndpointContainer3> container;

            /* loaded from: classes5.dex */
            public static final class Builder extends Message.Builder<NextEndpointContainer2, Builder> {
                public List<NextEndpointContainer3> container = Internal.newMutableList();

                public Builder container(List<NextEndpointContainer3> list) {
                    Internal.checkElementsNotNull(list);
                    this.container = list;
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public NextEndpointContainer2 build() {
                    return new NextEndpointContainer2(this.container, super.buildUnknownFields());
                }
            }

            /* loaded from: classes5.dex */
            public static final class NextEndpointContainer3 extends Message<NextEndpointContainer3, Builder> {
                public static final ProtoAdapter<NextEndpointContainer3> ADAPTER = new a();
                private static final long serialVersionUID = 0;
                @WireField(adapter = "com.youtube.proto.ButtonRenderer$NextEndpointContainer1$NextEndpointContainer2$NextEndpointContainer3$NextEndpointContainer4#ADAPTER", tag = 3)
                public final NextEndpointContainer4 container;

                /* loaded from: classes5.dex */
                public static final class Builder extends Message.Builder<NextEndpointContainer3, Builder> {
                    public NextEndpointContainer4 container;

                    public Builder container(NextEndpointContainer4 nextEndpointContainer4) {
                        this.container = nextEndpointContainer4;
                        return this;
                    }

                    @Override // com.squareup.wire.Message.Builder
                    public NextEndpointContainer3 build() {
                        return new NextEndpointContainer3(this.container, super.buildUnknownFields());
                    }
                }

                /* loaded from: classes5.dex */
                public static final class NextEndpointContainer4 extends Message<NextEndpointContainer4, Builder> {
                    public static final ProtoAdapter<NextEndpointContainer4> ADAPTER = new a();
                    private static final long serialVersionUID = 0;
                    @WireField(adapter = "com.youtube.proto.ButtonRenderer$NextEndpointContainer1$NextEndpointContainer2$NextEndpointContainer3$NextEndpointContainer4$SignInEndpoint#ADAPTER", tag = 65153809)
                    public final SignInEndpoint endpoint;

                    /* loaded from: classes5.dex */
                    public static final class Builder extends Message.Builder<NextEndpointContainer4, Builder> {
                        public SignInEndpoint endpoint;

                        public Builder endpoint(SignInEndpoint signInEndpoint) {
                            this.endpoint = signInEndpoint;
                            return this;
                        }

                        @Override // com.squareup.wire.Message.Builder
                        public NextEndpointContainer4 build() {
                            return new NextEndpointContainer4(this.endpoint, super.buildUnknownFields());
                        }
                    }

                    /* loaded from: classes5.dex */
                    public static final class SignInEndpoint extends Message<SignInEndpoint, Builder> {
                        public static final ProtoAdapter<SignInEndpoint> ADAPTER = new a();
                        private static final long serialVersionUID = 0;
                        @WireField(adapter = "com.youtube.proto.ButtonRenderer$NextEndpointContainer1$NextEndpointContainer2$NextEndpointContainer3$NextEndpointContainer4$SignInEndpoint$NextEndpointContainer5#ADAPTER", tag = 7)
                        public final NextEndpointContainer5 container;

                        /* loaded from: classes5.dex */
                        public static final class Builder extends Message.Builder<SignInEndpoint, Builder> {
                            public NextEndpointContainer5 container;

                            public Builder container(NextEndpointContainer5 nextEndpointContainer5) {
                                this.container = nextEndpointContainer5;
                                return this;
                            }

                            @Override // com.squareup.wire.Message.Builder
                            public SignInEndpoint build() {
                                return new SignInEndpoint(this.container, super.buildUnknownFields());
                            }
                        }

                        /* loaded from: classes5.dex */
                        public static final class NextEndpointContainer5 extends Message<NextEndpointContainer5, Builder> {
                            public static final ProtoAdapter<NextEndpointContainer5> ADAPTER = new a();
                            private static final long serialVersionUID = 0;
                            @WireField(adapter = "com.youtube.proto.NextEndpoint#ADAPTER", tag = 90195593)
                            public final NextEndpoint nextEndpoint;

                            /* loaded from: classes5.dex */
                            public static final class Builder extends Message.Builder<NextEndpointContainer5, Builder> {
                                public NextEndpoint nextEndpoint;

                                public Builder nextEndpoint(NextEndpoint nextEndpoint) {
                                    this.nextEndpoint = nextEndpoint;
                                    return this;
                                }

                                @Override // com.squareup.wire.Message.Builder
                                public NextEndpointContainer5 build() {
                                    return new NextEndpointContainer5(this.nextEndpoint, super.buildUnknownFields());
                                }
                            }

                            /* loaded from: classes5.dex */
                            public static final class a extends ProtoAdapter {
                                public a() {
                                    super(FieldEncoding.LENGTH_DELIMITED, NextEndpointContainer5.class);
                                }

                                @Override // com.squareup.wire.ProtoAdapter
                                /* renamed from: a */
                                public NextEndpointContainer5 decode(ProtoReader protoReader) {
                                    Builder builder = new Builder();
                                    long beginMessage = protoReader.beginMessage();
                                    while (true) {
                                        int nextTag = protoReader.nextTag();
                                        if (nextTag != -1) {
                                            if (nextTag != 90195593) {
                                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                            } else {
                                                builder.nextEndpoint(NextEndpoint.ADAPTER.decode(protoReader));
                                            }
                                        } else {
                                            protoReader.endMessage(beginMessage);
                                            return builder.build();
                                        }
                                    }
                                }

                                @Override // com.squareup.wire.ProtoAdapter
                                /* renamed from: b */
                                public void encode(ProtoWriter protoWriter, NextEndpointContainer5 nextEndpointContainer5) {
                                    NextEndpoint nextEndpoint = nextEndpointContainer5.nextEndpoint;
                                    if (nextEndpoint != null) {
                                        NextEndpoint.ADAPTER.encodeWithTag(protoWriter, 90195593, nextEndpoint);
                                    }
                                    protoWriter.writeBytes(nextEndpointContainer5.unknownFields());
                                }

                                @Override // com.squareup.wire.ProtoAdapter
                                /* renamed from: c */
                                public int encodedSize(NextEndpointContainer5 nextEndpointContainer5) {
                                    int i;
                                    NextEndpoint nextEndpoint = nextEndpointContainer5.nextEndpoint;
                                    if (nextEndpoint != null) {
                                        i = NextEndpoint.ADAPTER.encodedSizeWithTag(90195593, nextEndpoint);
                                    } else {
                                        i = 0;
                                    }
                                    return i + nextEndpointContainer5.unknownFields().size();
                                }

                                @Override // com.squareup.wire.ProtoAdapter
                                /* renamed from: d */
                                public NextEndpointContainer5 redact(NextEndpointContainer5 nextEndpointContainer5) {
                                    Builder newBuilder = nextEndpointContainer5.newBuilder();
                                    NextEndpoint nextEndpoint = newBuilder.nextEndpoint;
                                    if (nextEndpoint != null) {
                                        newBuilder.nextEndpoint = NextEndpoint.ADAPTER.redact(nextEndpoint);
                                    }
                                    newBuilder.clearUnknownFields();
                                    return newBuilder.build();
                                }
                            }

                            public NextEndpointContainer5(NextEndpoint nextEndpoint) {
                                this(nextEndpoint, ByteString.EMPTY);
                            }

                            public boolean equals(Object obj) {
                                if (obj == this) {
                                    return true;
                                }
                                if (!(obj instanceof NextEndpointContainer5)) {
                                    return false;
                                }
                                NextEndpointContainer5 nextEndpointContainer5 = (NextEndpointContainer5) obj;
                                if (unknownFields().equals(nextEndpointContainer5.unknownFields()) && Internal.equals(this.nextEndpoint, nextEndpointContainer5.nextEndpoint)) {
                                    return true;
                                }
                                return false;
                            }

                            public int hashCode() {
                                int i;
                                int i2 = this.hashCode;
                                if (i2 == 0) {
                                    int hashCode = unknownFields().hashCode() * 37;
                                    NextEndpoint nextEndpoint = this.nextEndpoint;
                                    if (nextEndpoint != null) {
                                        i = nextEndpoint.hashCode();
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
                                if (this.nextEndpoint != null) {
                                    sb.append(", nextEndpoint=");
                                    sb.append(this.nextEndpoint);
                                }
                                StringBuilder replace = sb.replace(0, 2, "NextEndpointContainer5{");
                                replace.append('}');
                                return replace.toString();
                            }

                            public NextEndpointContainer5(NextEndpoint nextEndpoint, ByteString byteString) {
                                super(ADAPTER, byteString);
                                this.nextEndpoint = nextEndpoint;
                            }

                            @Override // com.squareup.wire.Message
                            public Builder newBuilder() {
                                Builder builder = new Builder();
                                builder.nextEndpoint = this.nextEndpoint;
                                builder.addUnknownFields(unknownFields());
                                return builder;
                            }
                        }

                        /* loaded from: classes5.dex */
                        public static final class a extends ProtoAdapter {
                            public a() {
                                super(FieldEncoding.LENGTH_DELIMITED, SignInEndpoint.class);
                            }

                            @Override // com.squareup.wire.ProtoAdapter
                            /* renamed from: a */
                            public SignInEndpoint decode(ProtoReader protoReader) {
                                Builder builder = new Builder();
                                long beginMessage = protoReader.beginMessage();
                                while (true) {
                                    int nextTag = protoReader.nextTag();
                                    if (nextTag != -1) {
                                        if (nextTag != 7) {
                                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.container(NextEndpointContainer5.ADAPTER.decode(protoReader));
                                        }
                                    } else {
                                        protoReader.endMessage(beginMessage);
                                        return builder.build();
                                    }
                                }
                            }

                            @Override // com.squareup.wire.ProtoAdapter
                            /* renamed from: b */
                            public void encode(ProtoWriter protoWriter, SignInEndpoint signInEndpoint) {
                                NextEndpointContainer5 nextEndpointContainer5 = signInEndpoint.container;
                                if (nextEndpointContainer5 != null) {
                                    NextEndpointContainer5.ADAPTER.encodeWithTag(protoWriter, 7, nextEndpointContainer5);
                                }
                                protoWriter.writeBytes(signInEndpoint.unknownFields());
                            }

                            @Override // com.squareup.wire.ProtoAdapter
                            /* renamed from: c */
                            public int encodedSize(SignInEndpoint signInEndpoint) {
                                int i;
                                NextEndpointContainer5 nextEndpointContainer5 = signInEndpoint.container;
                                if (nextEndpointContainer5 != null) {
                                    i = NextEndpointContainer5.ADAPTER.encodedSizeWithTag(7, nextEndpointContainer5);
                                } else {
                                    i = 0;
                                }
                                return i + signInEndpoint.unknownFields().size();
                            }

                            @Override // com.squareup.wire.ProtoAdapter
                            /* renamed from: d */
                            public SignInEndpoint redact(SignInEndpoint signInEndpoint) {
                                Builder newBuilder = signInEndpoint.newBuilder();
                                NextEndpointContainer5 nextEndpointContainer5 = newBuilder.container;
                                if (nextEndpointContainer5 != null) {
                                    newBuilder.container = NextEndpointContainer5.ADAPTER.redact(nextEndpointContainer5);
                                }
                                newBuilder.clearUnknownFields();
                                return newBuilder.build();
                            }
                        }

                        public SignInEndpoint(NextEndpointContainer5 nextEndpointContainer5) {
                            this(nextEndpointContainer5, ByteString.EMPTY);
                        }

                        public boolean equals(Object obj) {
                            if (obj == this) {
                                return true;
                            }
                            if (!(obj instanceof SignInEndpoint)) {
                                return false;
                            }
                            SignInEndpoint signInEndpoint = (SignInEndpoint) obj;
                            if (unknownFields().equals(signInEndpoint.unknownFields()) && Internal.equals(this.container, signInEndpoint.container)) {
                                return true;
                            }
                            return false;
                        }

                        public int hashCode() {
                            int i;
                            int i2 = this.hashCode;
                            if (i2 == 0) {
                                int hashCode = unknownFields().hashCode() * 37;
                                NextEndpointContainer5 nextEndpointContainer5 = this.container;
                                if (nextEndpointContainer5 != null) {
                                    i = nextEndpointContainer5.hashCode();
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
                            if (this.container != null) {
                                sb.append(", container=");
                                sb.append(this.container);
                            }
                            StringBuilder replace = sb.replace(0, 2, "SignInEndpoint{");
                            replace.append('}');
                            return replace.toString();
                        }

                        public SignInEndpoint(NextEndpointContainer5 nextEndpointContainer5, ByteString byteString) {
                            super(ADAPTER, byteString);
                            this.container = nextEndpointContainer5;
                        }

                        @Override // com.squareup.wire.Message
                        public Builder newBuilder() {
                            Builder builder = new Builder();
                            builder.container = this.container;
                            builder.addUnknownFields(unknownFields());
                            return builder;
                        }
                    }

                    /* loaded from: classes5.dex */
                    public static final class a extends ProtoAdapter {
                        public a() {
                            super(FieldEncoding.LENGTH_DELIMITED, NextEndpointContainer4.class);
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: a */
                        public NextEndpointContainer4 decode(ProtoReader protoReader) {
                            Builder builder = new Builder();
                            long beginMessage = protoReader.beginMessage();
                            while (true) {
                                int nextTag = protoReader.nextTag();
                                if (nextTag != -1) {
                                    if (nextTag != 65153809) {
                                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.endpoint(SignInEndpoint.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    protoReader.endMessage(beginMessage);
                                    return builder.build();
                                }
                            }
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: b */
                        public void encode(ProtoWriter protoWriter, NextEndpointContainer4 nextEndpointContainer4) {
                            SignInEndpoint signInEndpoint = nextEndpointContainer4.endpoint;
                            if (signInEndpoint != null) {
                                SignInEndpoint.ADAPTER.encodeWithTag(protoWriter, 65153809, signInEndpoint);
                            }
                            protoWriter.writeBytes(nextEndpointContainer4.unknownFields());
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: c */
                        public int encodedSize(NextEndpointContainer4 nextEndpointContainer4) {
                            int i;
                            SignInEndpoint signInEndpoint = nextEndpointContainer4.endpoint;
                            if (signInEndpoint != null) {
                                i = SignInEndpoint.ADAPTER.encodedSizeWithTag(65153809, signInEndpoint);
                            } else {
                                i = 0;
                            }
                            return i + nextEndpointContainer4.unknownFields().size();
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: d */
                        public NextEndpointContainer4 redact(NextEndpointContainer4 nextEndpointContainer4) {
                            Builder newBuilder = nextEndpointContainer4.newBuilder();
                            SignInEndpoint signInEndpoint = newBuilder.endpoint;
                            if (signInEndpoint != null) {
                                newBuilder.endpoint = SignInEndpoint.ADAPTER.redact(signInEndpoint);
                            }
                            newBuilder.clearUnknownFields();
                            return newBuilder.build();
                        }
                    }

                    public NextEndpointContainer4(SignInEndpoint signInEndpoint) {
                        this(signInEndpoint, ByteString.EMPTY);
                    }

                    public boolean equals(Object obj) {
                        if (obj == this) {
                            return true;
                        }
                        if (!(obj instanceof NextEndpointContainer4)) {
                            return false;
                        }
                        NextEndpointContainer4 nextEndpointContainer4 = (NextEndpointContainer4) obj;
                        if (unknownFields().equals(nextEndpointContainer4.unknownFields()) && Internal.equals(this.endpoint, nextEndpointContainer4.endpoint)) {
                            return true;
                        }
                        return false;
                    }

                    public int hashCode() {
                        int i;
                        int i2 = this.hashCode;
                        if (i2 == 0) {
                            int hashCode = unknownFields().hashCode() * 37;
                            SignInEndpoint signInEndpoint = this.endpoint;
                            if (signInEndpoint != null) {
                                i = signInEndpoint.hashCode();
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
                        if (this.endpoint != null) {
                            sb.append(", endpoint=");
                            sb.append(this.endpoint);
                        }
                        StringBuilder replace = sb.replace(0, 2, "NextEndpointContainer4{");
                        replace.append('}');
                        return replace.toString();
                    }

                    public NextEndpointContainer4(SignInEndpoint signInEndpoint, ByteString byteString) {
                        super(ADAPTER, byteString);
                        this.endpoint = signInEndpoint;
                    }

                    @Override // com.squareup.wire.Message
                    public Builder newBuilder() {
                        Builder builder = new Builder();
                        builder.endpoint = this.endpoint;
                        builder.addUnknownFields(unknownFields());
                        return builder;
                    }
                }

                /* loaded from: classes5.dex */
                public static final class a extends ProtoAdapter {
                    public a() {
                        super(FieldEncoding.LENGTH_DELIMITED, NextEndpointContainer3.class);
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: a */
                    public NextEndpointContainer3 decode(ProtoReader protoReader) {
                        Builder builder = new Builder();
                        long beginMessage = protoReader.beginMessage();
                        while (true) {
                            int nextTag = protoReader.nextTag();
                            if (nextTag != -1) {
                                if (nextTag != 3) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.container(NextEndpointContainer4.ADAPTER.decode(protoReader));
                                }
                            } else {
                                protoReader.endMessage(beginMessage);
                                return builder.build();
                            }
                        }
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: b */
                    public void encode(ProtoWriter protoWriter, NextEndpointContainer3 nextEndpointContainer3) {
                        NextEndpointContainer4 nextEndpointContainer4 = nextEndpointContainer3.container;
                        if (nextEndpointContainer4 != null) {
                            NextEndpointContainer4.ADAPTER.encodeWithTag(protoWriter, 3, nextEndpointContainer4);
                        }
                        protoWriter.writeBytes(nextEndpointContainer3.unknownFields());
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: c */
                    public int encodedSize(NextEndpointContainer3 nextEndpointContainer3) {
                        int i;
                        NextEndpointContainer4 nextEndpointContainer4 = nextEndpointContainer3.container;
                        if (nextEndpointContainer4 != null) {
                            i = NextEndpointContainer4.ADAPTER.encodedSizeWithTag(3, nextEndpointContainer4);
                        } else {
                            i = 0;
                        }
                        return i + nextEndpointContainer3.unknownFields().size();
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: d */
                    public NextEndpointContainer3 redact(NextEndpointContainer3 nextEndpointContainer3) {
                        Builder newBuilder = nextEndpointContainer3.newBuilder();
                        NextEndpointContainer4 nextEndpointContainer4 = newBuilder.container;
                        if (nextEndpointContainer4 != null) {
                            newBuilder.container = NextEndpointContainer4.ADAPTER.redact(nextEndpointContainer4);
                        }
                        newBuilder.clearUnknownFields();
                        return newBuilder.build();
                    }
                }

                public NextEndpointContainer3(NextEndpointContainer4 nextEndpointContainer4) {
                    this(nextEndpointContainer4, ByteString.EMPTY);
                }

                public boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof NextEndpointContainer3)) {
                        return false;
                    }
                    NextEndpointContainer3 nextEndpointContainer3 = (NextEndpointContainer3) obj;
                    if (unknownFields().equals(nextEndpointContainer3.unknownFields()) && Internal.equals(this.container, nextEndpointContainer3.container)) {
                        return true;
                    }
                    return false;
                }

                public int hashCode() {
                    int i;
                    int i2 = this.hashCode;
                    if (i2 == 0) {
                        int hashCode = unknownFields().hashCode() * 37;
                        NextEndpointContainer4 nextEndpointContainer4 = this.container;
                        if (nextEndpointContainer4 != null) {
                            i = nextEndpointContainer4.hashCode();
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
                    if (this.container != null) {
                        sb.append(", container=");
                        sb.append(this.container);
                    }
                    StringBuilder replace = sb.replace(0, 2, "NextEndpointContainer3{");
                    replace.append('}');
                    return replace.toString();
                }

                public NextEndpointContainer3(NextEndpointContainer4 nextEndpointContainer4, ByteString byteString) {
                    super(ADAPTER, byteString);
                    this.container = nextEndpointContainer4;
                }

                @Override // com.squareup.wire.Message
                public Builder newBuilder() {
                    Builder builder = new Builder();
                    builder.container = this.container;
                    builder.addUnknownFields(unknownFields());
                    return builder;
                }
            }

            /* loaded from: classes5.dex */
            public static final class a extends ProtoAdapter {
                public a() {
                    super(FieldEncoding.LENGTH_DELIMITED, NextEndpointContainer2.class);
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: a */
                public NextEndpointContainer2 decode(ProtoReader protoReader) {
                    Builder builder = new Builder();
                    long beginMessage = protoReader.beginMessage();
                    while (true) {
                        int nextTag = protoReader.nextTag();
                        if (nextTag != -1) {
                            if (nextTag != 1) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.container.add(NextEndpointContainer3.ADAPTER.decode(protoReader));
                            }
                        } else {
                            protoReader.endMessage(beginMessage);
                            return builder.build();
                        }
                    }
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: b */
                public void encode(ProtoWriter protoWriter, NextEndpointContainer2 nextEndpointContainer2) {
                    NextEndpointContainer3.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, nextEndpointContainer2.container);
                    protoWriter.writeBytes(nextEndpointContainer2.unknownFields());
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: c */
                public int encodedSize(NextEndpointContainer2 nextEndpointContainer2) {
                    return NextEndpointContainer3.ADAPTER.asRepeated().encodedSizeWithTag(1, nextEndpointContainer2.container) + nextEndpointContainer2.unknownFields().size();
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: d */
                public NextEndpointContainer2 redact(NextEndpointContainer2 nextEndpointContainer2) {
                    Builder newBuilder = nextEndpointContainer2.newBuilder();
                    Internal.redactElements(newBuilder.container, NextEndpointContainer3.ADAPTER);
                    newBuilder.clearUnknownFields();
                    return newBuilder.build();
                }
            }

            public NextEndpointContainer2(List<NextEndpointContainer3> list) {
                this(list, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof NextEndpointContainer2)) {
                    return false;
                }
                NextEndpointContainer2 nextEndpointContainer2 = (NextEndpointContainer2) obj;
                if (unknownFields().equals(nextEndpointContainer2.unknownFields()) && this.container.equals(nextEndpointContainer2.container)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                int i = this.hashCode;
                if (i == 0) {
                    int hashCode = (unknownFields().hashCode() * 37) + this.container.hashCode();
                    this.hashCode = hashCode;
                    return hashCode;
                }
                return i;
            }

            @Override // com.squareup.wire.Message
            public String toString() {
                StringBuilder sb = new StringBuilder();
                if (!this.container.isEmpty()) {
                    sb.append(", container=");
                    sb.append(this.container);
                }
                StringBuilder replace = sb.replace(0, 2, "NextEndpointContainer2{");
                replace.append('}');
                return replace.toString();
            }

            public NextEndpointContainer2(List<NextEndpointContainer3> list, ByteString byteString) {
                super(ADAPTER, byteString);
                this.container = Internal.immutableCopyOf("container", list);
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder builder = new Builder();
                builder.container = Internal.copyOf("container", this.container);
                builder.addUnknownFields(unknownFields());
                return builder;
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, NextEndpointContainer1.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public NextEndpointContainer1 decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 136076983) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.navigationEndPoint(NextEndpointContainer2.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, NextEndpointContainer1 nextEndpointContainer1) {
                NextEndpointContainer2 nextEndpointContainer2 = nextEndpointContainer1.navigationEndPoint;
                if (nextEndpointContainer2 != null) {
                    NextEndpointContainer2.ADAPTER.encodeWithTag(protoWriter, 136076983, nextEndpointContainer2);
                }
                protoWriter.writeBytes(nextEndpointContainer1.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(NextEndpointContainer1 nextEndpointContainer1) {
                int i;
                NextEndpointContainer2 nextEndpointContainer2 = nextEndpointContainer1.navigationEndPoint;
                if (nextEndpointContainer2 != null) {
                    i = NextEndpointContainer2.ADAPTER.encodedSizeWithTag(136076983, nextEndpointContainer2);
                } else {
                    i = 0;
                }
                return i + nextEndpointContainer1.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public NextEndpointContainer1 redact(NextEndpointContainer1 nextEndpointContainer1) {
                Builder newBuilder = nextEndpointContainer1.newBuilder();
                NextEndpointContainer2 nextEndpointContainer2 = newBuilder.navigationEndPoint;
                if (nextEndpointContainer2 != null) {
                    newBuilder.navigationEndPoint = NextEndpointContainer2.ADAPTER.redact(nextEndpointContainer2);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public NextEndpointContainer1(NextEndpointContainer2 nextEndpointContainer2) {
            this(nextEndpointContainer2, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NextEndpointContainer1)) {
                return false;
            }
            NextEndpointContainer1 nextEndpointContainer1 = (NextEndpointContainer1) obj;
            if (unknownFields().equals(nextEndpointContainer1.unknownFields()) && Internal.equals(this.navigationEndPoint, nextEndpointContainer1.navigationEndPoint)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                NextEndpointContainer2 nextEndpointContainer2 = this.navigationEndPoint;
                if (nextEndpointContainer2 != null) {
                    i = nextEndpointContainer2.hashCode();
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
            if (this.navigationEndPoint != null) {
                sb.append(", navigationEndPoint=");
                sb.append(this.navigationEndPoint);
            }
            StringBuilder replace = sb.replace(0, 2, "NextEndpointContainer1{");
            replace.append('}');
            return replace.toString();
        }

        public NextEndpointContainer1(NextEndpointContainer2 nextEndpointContainer2, ByteString byteString) {
            super(ADAPTER, byteString);
            this.navigationEndPoint = nextEndpointContainer2;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.navigationEndPoint = this.navigationEndPoint;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ButtonRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ButtonRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 7) {
                            if (nextTag != 27) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.container(NextEndpointContainer1.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.channelId(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.text(RunsRichText.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ButtonRenderer buttonRenderer) {
            RunsRichText runsRichText = buttonRenderer.text;
            if (runsRichText != null) {
                RunsRichText.ADAPTER.encodeWithTag(protoWriter, 1, runsRichText);
            }
            String str = buttonRenderer.channelId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, str);
            }
            NextEndpointContainer1 nextEndpointContainer1 = buttonRenderer.container;
            if (nextEndpointContainer1 != null) {
                NextEndpointContainer1.ADAPTER.encodeWithTag(protoWriter, 27, nextEndpointContainer1);
            }
            protoWriter.writeBytes(buttonRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ButtonRenderer buttonRenderer) {
            int i;
            int i2;
            RunsRichText runsRichText = buttonRenderer.text;
            int i3 = 0;
            if (runsRichText != null) {
                i = RunsRichText.ADAPTER.encodedSizeWithTag(1, runsRichText);
            } else {
                i = 0;
            }
            String str = buttonRenderer.channelId;
            if (str != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(7, str);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            NextEndpointContainer1 nextEndpointContainer1 = buttonRenderer.container;
            if (nextEndpointContainer1 != null) {
                i3 = NextEndpointContainer1.ADAPTER.encodedSizeWithTag(27, nextEndpointContainer1);
            }
            return i4 + i3 + buttonRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ButtonRenderer redact(ButtonRenderer buttonRenderer) {
            Builder newBuilder = buttonRenderer.newBuilder();
            RunsRichText runsRichText = newBuilder.text;
            if (runsRichText != null) {
                newBuilder.text = RunsRichText.ADAPTER.redact(runsRichText);
            }
            NextEndpointContainer1 nextEndpointContainer1 = newBuilder.container;
            if (nextEndpointContainer1 != null) {
                newBuilder.container = NextEndpointContainer1.ADAPTER.redact(nextEndpointContainer1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ButtonRenderer(RunsRichText runsRichText, String str, NextEndpointContainer1 nextEndpointContainer1) {
        this(runsRichText, str, nextEndpointContainer1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ButtonRenderer)) {
            return false;
        }
        ButtonRenderer buttonRenderer = (ButtonRenderer) obj;
        if (unknownFields().equals(buttonRenderer.unknownFields()) && Internal.equals(this.text, buttonRenderer.text) && Internal.equals(this.channelId, buttonRenderer.channelId) && Internal.equals(this.container, buttonRenderer.container)) {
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
            RunsRichText runsRichText = this.text;
            int i4 = 0;
            if (runsRichText != null) {
                i = runsRichText.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            String str = this.channelId;
            if (str != null) {
                i2 = str.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            NextEndpointContainer1 nextEndpointContainer1 = this.container;
            if (nextEndpointContainer1 != null) {
                i4 = nextEndpointContainer1.hashCode();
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
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.channelId != null) {
            sb.append(", channelId=");
            sb.append(this.channelId);
        }
        if (this.container != null) {
            sb.append(", container=");
            sb.append(this.container);
        }
        StringBuilder replace = sb.replace(0, 2, "ButtonRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public ButtonRenderer(RunsRichText runsRichText, String str, NextEndpointContainer1 nextEndpointContainer1, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = runsRichText;
        this.channelId = str;
        this.container = nextEndpointContainer1;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.channelId = this.channelId;
        builder.container = this.container;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
