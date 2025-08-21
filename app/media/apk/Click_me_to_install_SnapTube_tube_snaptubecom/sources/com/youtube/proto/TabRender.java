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
public final class TabRender extends Message<TabRender, Builder> {
    public static final ProtoAdapter<TabRender> ADAPTER = new a();
    public static final Integer DEFAULT_SELECTED = 0;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.TabRender$Content#ADAPTER", tag = 4)
    public final Content content;
    @WireField(adapter = "com.youtube.proto.EndpointRender#ADAPTER", tag = 1)
    public final EndpointRender endpoint;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer selected;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<TabRender, Builder> {
        public Content content;
        public EndpointRender endpoint;
        public Integer selected;
        public String title;

        public Builder content(Content content) {
            this.content = content;
            return this;
        }

        public Builder endpoint(EndpointRender endpointRender) {
            this.endpoint = endpointRender;
            return this;
        }

        public Builder selected(Integer num) {
            this.selected = num;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public TabRender build() {
            return new TabRender(this.endpoint, this.title, this.selected, this.content, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class Content extends Message<Content, Builder> {
        public static final ProtoAdapter<Content> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.SectionListRenderer#ADAPTER", tag = 49399797)
        public final SectionListRenderer list;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<Content, Builder> {
            public SectionListRenderer list;

            public Builder list(SectionListRenderer sectionListRenderer) {
                this.list = sectionListRenderer;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public Content build() {
                return new Content(this.list, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, Content.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public Content decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 49399797) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.list(SectionListRenderer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, Content content) {
                SectionListRenderer sectionListRenderer = content.list;
                if (sectionListRenderer != null) {
                    SectionListRenderer.ADAPTER.encodeWithTag(protoWriter, 49399797, sectionListRenderer);
                }
                protoWriter.writeBytes(content.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Content content) {
                int i;
                SectionListRenderer sectionListRenderer = content.list;
                if (sectionListRenderer != null) {
                    i = SectionListRenderer.ADAPTER.encodedSizeWithTag(49399797, sectionListRenderer);
                } else {
                    i = 0;
                }
                return i + content.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Content redact(Content content) {
                Builder newBuilder = content.newBuilder();
                SectionListRenderer sectionListRenderer = newBuilder.list;
                if (sectionListRenderer != null) {
                    newBuilder.list = SectionListRenderer.ADAPTER.redact(sectionListRenderer);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Content(SectionListRenderer sectionListRenderer) {
            this(sectionListRenderer, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Content)) {
                return false;
            }
            Content content = (Content) obj;
            if (unknownFields().equals(content.unknownFields()) && Internal.equals(this.list, content.list)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                SectionListRenderer sectionListRenderer = this.list;
                if (sectionListRenderer != null) {
                    i = sectionListRenderer.hashCode();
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
            if (this.list != null) {
                sb.append(", list=");
                sb.append(this.list);
            }
            StringBuilder replace = sb.replace(0, 2, "Content{");
            replace.append('}');
            return replace.toString();
        }

        public Content(SectionListRenderer sectionListRenderer, ByteString byteString) {
            super(ADAPTER, byteString);
            this.list = sectionListRenderer;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.list = this.list;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, TabRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public TabRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 4) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.content(Content.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.selected(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                        }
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
        public void encode(ProtoWriter protoWriter, TabRender tabRender) {
            EndpointRender endpointRender = tabRender.endpoint;
            if (endpointRender != null) {
                EndpointRender.ADAPTER.encodeWithTag(protoWriter, 1, endpointRender);
            }
            String str = tabRender.title;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            Integer num = tabRender.selected;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, num);
            }
            Content content = tabRender.content;
            if (content != null) {
                Content.ADAPTER.encodeWithTag(protoWriter, 4, content);
            }
            protoWriter.writeBytes(tabRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(TabRender tabRender) {
            int i;
            int i2;
            int i3;
            EndpointRender endpointRender = tabRender.endpoint;
            int i4 = 0;
            if (endpointRender != null) {
                i = EndpointRender.ADAPTER.encodedSizeWithTag(1, endpointRender);
            } else {
                i = 0;
            }
            String str = tabRender.title;
            if (str != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i2 = 0;
            }
            int i5 = i + i2;
            Integer num = tabRender.selected;
            if (num != null) {
                i3 = ProtoAdapter.INT32.encodedSizeWithTag(3, num);
            } else {
                i3 = 0;
            }
            int i6 = i5 + i3;
            Content content = tabRender.content;
            if (content != null) {
                i4 = Content.ADAPTER.encodedSizeWithTag(4, content);
            }
            return i6 + i4 + tabRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public TabRender redact(TabRender tabRender) {
            Builder newBuilder = tabRender.newBuilder();
            EndpointRender endpointRender = newBuilder.endpoint;
            if (endpointRender != null) {
                newBuilder.endpoint = EndpointRender.ADAPTER.redact(endpointRender);
            }
            Content content = newBuilder.content;
            if (content != null) {
                newBuilder.content = Content.ADAPTER.redact(content);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public TabRender(EndpointRender endpointRender, String str, Integer num, Content content) {
        this(endpointRender, str, num, content, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TabRender)) {
            return false;
        }
        TabRender tabRender = (TabRender) obj;
        if (unknownFields().equals(tabRender.unknownFields()) && Internal.equals(this.endpoint, tabRender.endpoint) && Internal.equals(this.title, tabRender.title) && Internal.equals(this.selected, tabRender.selected) && Internal.equals(this.content, tabRender.content)) {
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
            EndpointRender endpointRender = this.endpoint;
            int i5 = 0;
            if (endpointRender != null) {
                i = endpointRender.hashCode();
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
            Integer num = this.selected;
            if (num != null) {
                i3 = num.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 37;
            Content content = this.content;
            if (content != null) {
                i5 = content.hashCode();
            }
            int i9 = i8 + i5;
            this.hashCode = i9;
            return i9;
        }
        return i4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.endpoint != null) {
            sb.append(", endpoint=");
            sb.append(this.endpoint);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.selected != null) {
            sb.append(", selected=");
            sb.append(this.selected);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        StringBuilder replace = sb.replace(0, 2, "TabRender{");
        replace.append('}');
        return replace.toString();
    }

    public TabRender(EndpointRender endpointRender, String str, Integer num, Content content, ByteString byteString) {
        super(ADAPTER, byteString);
        this.endpoint = endpointRender;
        this.title = str;
        this.selected = num;
        this.content = content;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.endpoint = this.endpoint;
        builder.title = this.title;
        builder.selected = this.selected;
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
