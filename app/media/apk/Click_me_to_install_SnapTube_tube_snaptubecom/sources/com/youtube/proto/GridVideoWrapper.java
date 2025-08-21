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
public final class GridVideoWrapper extends Message<GridVideoWrapper, Builder> {
    public static final ProtoAdapter<GridVideoWrapper> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.GridVideoWrapper$Cnt#ADAPTER", tag = 1)
    public final Cnt cnt;
    @WireField(adapter = "com.youtube.proto.GridVideoWrapper$EndpointContainer#ADAPTER", tag = 7)
    public final EndpointContainer container;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<GridVideoWrapper, Builder> {
        public Cnt cnt;
        public EndpointContainer container;

        public Builder cnt(Cnt cnt) {
            this.cnt = cnt;
            return this;
        }

        public Builder container(EndpointContainer endpointContainer) {
            this.container = endpointContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public GridVideoWrapper build() {
            return new GridVideoWrapper(this.cnt, this.container, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class Cnt extends Message<Cnt, Builder> {
        public static final ProtoAdapter<Cnt> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.GridVideoWrapper$Cnt$Node1#ADAPTER", tag = 1)
        public final Node1 node1;
        @WireField(adapter = "com.youtube.proto.GridVideoWrapper$Cnt$Node2#ADAPTER", tag = 2)
        public final Node2 node2;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<Cnt, Builder> {
            public Node1 node1;
            public Node2 node2;

            public Builder node1(Node1 node1) {
                this.node1 = node1;
                return this;
            }

            public Builder node2(Node2 node2) {
                this.node2 = node2;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public Cnt build() {
                return new Cnt(this.node1, this.node2, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class Node1 extends Message<Node1, Builder> {
            public static final ProtoAdapter<Node1> ADAPTER = new a();
            public static final String DEFAULT_LENGTHTEXT = "";
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
            public final String lengthText;
            @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
            public final Thumbnail thumbnail;

            /* loaded from: classes5.dex */
            public static final class Builder extends Message.Builder<Node1, Builder> {
                public String lengthText;
                public Thumbnail thumbnail;

                public Builder lengthText(String str) {
                    this.lengthText = str;
                    return this;
                }

                public Builder thumbnail(Thumbnail thumbnail) {
                    this.thumbnail = thumbnail;
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public Node1 build() {
                    return new Node1(this.thumbnail, this.lengthText, super.buildUnknownFields());
                }
            }

            /* loaded from: classes5.dex */
            public static final class a extends ProtoAdapter {
                public a() {
                    super(FieldEncoding.LENGTH_DELIMITED, Node1.class);
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: a */
                public Node1 decode(ProtoReader protoReader) {
                    Builder builder = new Builder();
                    long beginMessage = protoReader.beginMessage();
                    while (true) {
                        int nextTag = protoReader.nextTag();
                        if (nextTag != -1) {
                            if (nextTag != 1) {
                                if (nextTag != 2) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.lengthText(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.thumbnail(Thumbnail.ADAPTER.decode(protoReader));
                            }
                        } else {
                            protoReader.endMessage(beginMessage);
                            return builder.build();
                        }
                    }
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: b */
                public void encode(ProtoWriter protoWriter, Node1 node1) {
                    Thumbnail thumbnail = node1.thumbnail;
                    if (thumbnail != null) {
                        Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
                    }
                    String str = node1.lengthText;
                    if (str != null) {
                        ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
                    }
                    protoWriter.writeBytes(node1.unknownFields());
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: c */
                public int encodedSize(Node1 node1) {
                    int i;
                    Thumbnail thumbnail = node1.thumbnail;
                    int i2 = 0;
                    if (thumbnail != null) {
                        i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
                    } else {
                        i = 0;
                    }
                    String str = node1.lengthText;
                    if (str != null) {
                        i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
                    }
                    return i + i2 + node1.unknownFields().size();
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: d */
                public Node1 redact(Node1 node1) {
                    Builder newBuilder = node1.newBuilder();
                    Thumbnail thumbnail = newBuilder.thumbnail;
                    if (thumbnail != null) {
                        newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
                    }
                    newBuilder.clearUnknownFields();
                    return newBuilder.build();
                }
            }

            public Node1(Thumbnail thumbnail, String str) {
                this(thumbnail, str, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Node1)) {
                    return false;
                }
                Node1 node1 = (Node1) obj;
                if (unknownFields().equals(node1.unknownFields()) && Internal.equals(this.thumbnail, node1.thumbnail) && Internal.equals(this.lengthText, node1.lengthText)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                int i;
                int i2 = this.hashCode;
                if (i2 == 0) {
                    int hashCode = unknownFields().hashCode() * 37;
                    Thumbnail thumbnail = this.thumbnail;
                    int i3 = 0;
                    if (thumbnail != null) {
                        i = thumbnail.hashCode();
                    } else {
                        i = 0;
                    }
                    int i4 = (hashCode + i) * 37;
                    String str = this.lengthText;
                    if (str != null) {
                        i3 = str.hashCode();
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
                if (this.thumbnail != null) {
                    sb.append(", thumbnail=");
                    sb.append(this.thumbnail);
                }
                if (this.lengthText != null) {
                    sb.append(", lengthText=");
                    sb.append(this.lengthText);
                }
                StringBuilder replace = sb.replace(0, 2, "Node1{");
                replace.append('}');
                return replace.toString();
            }

            public Node1(Thumbnail thumbnail, String str, ByteString byteString) {
                super(ADAPTER, byteString);
                this.thumbnail = thumbnail;
                this.lengthText = str;
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder builder = new Builder();
                builder.thumbnail = this.thumbnail;
                builder.lengthText = this.lengthText;
                builder.addUnknownFields(unknownFields());
                return builder;
            }
        }

        /* loaded from: classes5.dex */
        public static final class Node2 extends Message<Node2, Builder> {
            public static final ProtoAdapter<Node2> ADAPTER = new a();
            public static final String DEFAULT_SUBTITLE = "";
            public static final String DEFAULT_TITLE = "";
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
            public final String subtitle;
            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
            public final String title;

            /* loaded from: classes5.dex */
            public static final class Builder extends Message.Builder<Node2, Builder> {
                public String subtitle;
                public String title;

                public Builder subtitle(String str) {
                    this.subtitle = str;
                    return this;
                }

                public Builder title(String str) {
                    this.title = str;
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public Node2 build() {
                    return new Node2(this.title, this.subtitle, super.buildUnknownFields());
                }
            }

            /* loaded from: classes5.dex */
            public static final class a extends ProtoAdapter {
                public a() {
                    super(FieldEncoding.LENGTH_DELIMITED, Node2.class);
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: a */
                public Node2 decode(ProtoReader protoReader) {
                    Builder builder = new Builder();
                    long beginMessage = protoReader.beginMessage();
                    while (true) {
                        int nextTag = protoReader.nextTag();
                        if (nextTag != -1) {
                            if (nextTag != 1) {
                                if (nextTag != 3) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.subtitle(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.title(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            protoReader.endMessage(beginMessage);
                            return builder.build();
                        }
                    }
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: b */
                public void encode(ProtoWriter protoWriter, Node2 node2) {
                    String str = node2.title;
                    if (str != null) {
                        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
                    }
                    String str2 = node2.subtitle;
                    if (str2 != null) {
                        ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str2);
                    }
                    protoWriter.writeBytes(node2.unknownFields());
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: c */
                public int encodedSize(Node2 node2) {
                    int i;
                    String str = node2.title;
                    int i2 = 0;
                    if (str != null) {
                        i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
                    } else {
                        i = 0;
                    }
                    String str2 = node2.subtitle;
                    if (str2 != null) {
                        i2 = ProtoAdapter.STRING.encodedSizeWithTag(3, str2);
                    }
                    return i + i2 + node2.unknownFields().size();
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: d */
                public Node2 redact(Node2 node2) {
                    Builder newBuilder = node2.newBuilder();
                    newBuilder.clearUnknownFields();
                    return newBuilder.build();
                }
            }

            public Node2(String str, String str2) {
                this(str, str2, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Node2)) {
                    return false;
                }
                Node2 node2 = (Node2) obj;
                if (unknownFields().equals(node2.unknownFields()) && Internal.equals(this.title, node2.title) && Internal.equals(this.subtitle, node2.subtitle)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                int i;
                int i2 = this.hashCode;
                if (i2 == 0) {
                    int hashCode = unknownFields().hashCode() * 37;
                    String str = this.title;
                    int i3 = 0;
                    if (str != null) {
                        i = str.hashCode();
                    } else {
                        i = 0;
                    }
                    int i4 = (hashCode + i) * 37;
                    String str2 = this.subtitle;
                    if (str2 != null) {
                        i3 = str2.hashCode();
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
                if (this.title != null) {
                    sb.append(", title=");
                    sb.append(this.title);
                }
                if (this.subtitle != null) {
                    sb.append(", subtitle=");
                    sb.append(this.subtitle);
                }
                StringBuilder replace = sb.replace(0, 2, "Node2{");
                replace.append('}');
                return replace.toString();
            }

            public Node2(String str, String str2, ByteString byteString) {
                super(ADAPTER, byteString);
                this.title = str;
                this.subtitle = str2;
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder builder = new Builder();
                builder.title = this.title;
                builder.subtitle = this.subtitle;
                builder.addUnknownFields(unknownFields());
                return builder;
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, Cnt.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public Cnt decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 2) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.node2(Node2.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.node1(Node1.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, Cnt cnt) {
                Node1 node1 = cnt.node1;
                if (node1 != null) {
                    Node1.ADAPTER.encodeWithTag(protoWriter, 1, node1);
                }
                Node2 node2 = cnt.node2;
                if (node2 != null) {
                    Node2.ADAPTER.encodeWithTag(protoWriter, 2, node2);
                }
                protoWriter.writeBytes(cnt.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Cnt cnt) {
                int i;
                Node1 node1 = cnt.node1;
                int i2 = 0;
                if (node1 != null) {
                    i = Node1.ADAPTER.encodedSizeWithTag(1, node1);
                } else {
                    i = 0;
                }
                Node2 node2 = cnt.node2;
                if (node2 != null) {
                    i2 = Node2.ADAPTER.encodedSizeWithTag(2, node2);
                }
                return i + i2 + cnt.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Cnt redact(Cnt cnt) {
                Builder newBuilder = cnt.newBuilder();
                Node1 node1 = newBuilder.node1;
                if (node1 != null) {
                    newBuilder.node1 = Node1.ADAPTER.redact(node1);
                }
                Node2 node2 = newBuilder.node2;
                if (node2 != null) {
                    newBuilder.node2 = Node2.ADAPTER.redact(node2);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Cnt(Node1 node1, Node2 node2) {
            this(node1, node2, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Cnt)) {
                return false;
            }
            Cnt cnt = (Cnt) obj;
            if (unknownFields().equals(cnt.unknownFields()) && Internal.equals(this.node1, cnt.node1) && Internal.equals(this.node2, cnt.node2)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                Node1 node1 = this.node1;
                int i3 = 0;
                if (node1 != null) {
                    i = node1.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                Node2 node2 = this.node2;
                if (node2 != null) {
                    i3 = node2.hashCode();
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
            if (this.node1 != null) {
                sb.append(", node1=");
                sb.append(this.node1);
            }
            if (this.node2 != null) {
                sb.append(", node2=");
                sb.append(this.node2);
            }
            StringBuilder replace = sb.replace(0, 2, "Cnt{");
            replace.append('}');
            return replace.toString();
        }

        public Cnt(Node1 node1, Node2 node2, ByteString byteString) {
            super(ADAPTER, byteString);
            this.node1 = node1;
            this.node2 = node2;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.node1 = this.node1;
            builder.node2 = this.node2;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class EndpointContainer extends Message<EndpointContainer, Builder> {
        public static final ProtoAdapter<EndpointContainer> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.EndpointRender#ADAPTER", tag = 169495254)
        public final EndpointRender endpoint;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<EndpointContainer, Builder> {
            public EndpointRender endpoint;

            public Builder endpoint(EndpointRender endpointRender) {
                this.endpoint = endpointRender;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public EndpointContainer build() {
                return new EndpointContainer(this.endpoint, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, EndpointContainer.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public EndpointContainer decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 169495254) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.endpoint(EndpointRender.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, EndpointContainer endpointContainer) {
                EndpointRender endpointRender = endpointContainer.endpoint;
                if (endpointRender != null) {
                    EndpointRender.ADAPTER.encodeWithTag(protoWriter, 169495254, endpointRender);
                }
                protoWriter.writeBytes(endpointContainer.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(EndpointContainer endpointContainer) {
                int i;
                EndpointRender endpointRender = endpointContainer.endpoint;
                if (endpointRender != null) {
                    i = EndpointRender.ADAPTER.encodedSizeWithTag(169495254, endpointRender);
                } else {
                    i = 0;
                }
                return i + endpointContainer.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public EndpointContainer redact(EndpointContainer endpointContainer) {
                Builder newBuilder = endpointContainer.newBuilder();
                EndpointRender endpointRender = newBuilder.endpoint;
                if (endpointRender != null) {
                    newBuilder.endpoint = EndpointRender.ADAPTER.redact(endpointRender);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public EndpointContainer(EndpointRender endpointRender) {
            this(endpointRender, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EndpointContainer)) {
                return false;
            }
            EndpointContainer endpointContainer = (EndpointContainer) obj;
            if (unknownFields().equals(endpointContainer.unknownFields()) && Internal.equals(this.endpoint, endpointContainer.endpoint)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                EndpointRender endpointRender = this.endpoint;
                if (endpointRender != null) {
                    i = endpointRender.hashCode();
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
            StringBuilder replace = sb.replace(0, 2, "EndpointContainer{");
            replace.append('}');
            return replace.toString();
        }

        public EndpointContainer(EndpointRender endpointRender, ByteString byteString) {
            super(ADAPTER, byteString);
            this.endpoint = endpointRender;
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
            super(FieldEncoding.LENGTH_DELIMITED, GridVideoWrapper.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public GridVideoWrapper decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 7) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.container(EndpointContainer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.cnt(Cnt.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, GridVideoWrapper gridVideoWrapper) {
            Cnt cnt = gridVideoWrapper.cnt;
            if (cnt != null) {
                Cnt.ADAPTER.encodeWithTag(protoWriter, 1, cnt);
            }
            EndpointContainer endpointContainer = gridVideoWrapper.container;
            if (endpointContainer != null) {
                EndpointContainer.ADAPTER.encodeWithTag(protoWriter, 7, endpointContainer);
            }
            protoWriter.writeBytes(gridVideoWrapper.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(GridVideoWrapper gridVideoWrapper) {
            int i;
            Cnt cnt = gridVideoWrapper.cnt;
            int i2 = 0;
            if (cnt != null) {
                i = Cnt.ADAPTER.encodedSizeWithTag(1, cnt);
            } else {
                i = 0;
            }
            EndpointContainer endpointContainer = gridVideoWrapper.container;
            if (endpointContainer != null) {
                i2 = EndpointContainer.ADAPTER.encodedSizeWithTag(7, endpointContainer);
            }
            return i + i2 + gridVideoWrapper.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public GridVideoWrapper redact(GridVideoWrapper gridVideoWrapper) {
            Builder newBuilder = gridVideoWrapper.newBuilder();
            Cnt cnt = newBuilder.cnt;
            if (cnt != null) {
                newBuilder.cnt = Cnt.ADAPTER.redact(cnt);
            }
            EndpointContainer endpointContainer = newBuilder.container;
            if (endpointContainer != null) {
                newBuilder.container = EndpointContainer.ADAPTER.redact(endpointContainer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public GridVideoWrapper(Cnt cnt, EndpointContainer endpointContainer) {
        this(cnt, endpointContainer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GridVideoWrapper)) {
            return false;
        }
        GridVideoWrapper gridVideoWrapper = (GridVideoWrapper) obj;
        if (unknownFields().equals(gridVideoWrapper.unknownFields()) && Internal.equals(this.cnt, gridVideoWrapper.cnt) && Internal.equals(this.container, gridVideoWrapper.container)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Cnt cnt = this.cnt;
            int i3 = 0;
            if (cnt != null) {
                i = cnt.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            EndpointContainer endpointContainer = this.container;
            if (endpointContainer != null) {
                i3 = endpointContainer.hashCode();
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
        if (this.cnt != null) {
            sb.append(", cnt=");
            sb.append(this.cnt);
        }
        if (this.container != null) {
            sb.append(", container=");
            sb.append(this.container);
        }
        StringBuilder replace = sb.replace(0, 2, "GridVideoWrapper{");
        replace.append('}');
        return replace.toString();
    }

    public GridVideoWrapper(Cnt cnt, EndpointContainer endpointContainer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cnt = cnt;
        this.container = endpointContainer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cnt = this.cnt;
        builder.container = this.container;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
