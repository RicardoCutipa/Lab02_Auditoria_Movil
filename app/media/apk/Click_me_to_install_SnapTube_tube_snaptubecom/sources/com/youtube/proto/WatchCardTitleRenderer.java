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
public final class WatchCardTitleRenderer extends Message<WatchCardTitleRenderer, Builder> {
    public static final ProtoAdapter<WatchCardTitleRenderer> ADAPTER = new a();
    public static final String DEFAULT_BYLINE = "";
    public static final String DEFAULT_SUBTITLE = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String byline;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String subTitle;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<WatchCardTitleRenderer, Builder> {
        public String byline;
        public String subTitle;
        public String title;

        public Builder byline(String str) {
            this.byline = str;
            return this;
        }

        public Builder subTitle(String str) {
            this.subTitle = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public WatchCardTitleRenderer build() {
            return new WatchCardTitleRenderer(this.title, this.byline, this.subTitle, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, WatchCardTitleRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public WatchCardTitleRenderer decode(ProtoReader protoReader) {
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
                                builder.subTitle(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.byline(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, WatchCardTitleRenderer watchCardTitleRenderer) {
            String str = watchCardTitleRenderer.title;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            String str2 = watchCardTitleRenderer.byline;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str2);
            }
            String str3 = watchCardTitleRenderer.subTitle;
            if (str3 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str3);
            }
            protoWriter.writeBytes(watchCardTitleRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(WatchCardTitleRenderer watchCardTitleRenderer) {
            int i;
            int i2;
            String str = watchCardTitleRenderer.title;
            int i3 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            String str2 = watchCardTitleRenderer.byline;
            if (str2 != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str2);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            String str3 = watchCardTitleRenderer.subTitle;
            if (str3 != null) {
                i3 = ProtoAdapter.STRING.encodedSizeWithTag(3, str3);
            }
            return i4 + i3 + watchCardTitleRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public WatchCardTitleRenderer redact(WatchCardTitleRenderer watchCardTitleRenderer) {
            Builder newBuilder = watchCardTitleRenderer.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public WatchCardTitleRenderer(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchCardTitleRenderer)) {
            return false;
        }
        WatchCardTitleRenderer watchCardTitleRenderer = (WatchCardTitleRenderer) obj;
        if (unknownFields().equals(watchCardTitleRenderer.unknownFields()) && Internal.equals(this.title, watchCardTitleRenderer.title) && Internal.equals(this.byline, watchCardTitleRenderer.byline) && Internal.equals(this.subTitle, watchCardTitleRenderer.subTitle)) {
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
            String str = this.title;
            int i4 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            String str2 = this.byline;
            if (str2 != null) {
                i2 = str2.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            String str3 = this.subTitle;
            if (str3 != null) {
                i4 = str3.hashCode();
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
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.byline != null) {
            sb.append(", byline=");
            sb.append(this.byline);
        }
        if (this.subTitle != null) {
            sb.append(", subTitle=");
            sb.append(this.subTitle);
        }
        StringBuilder replace = sb.replace(0, 2, "WatchCardTitleRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public WatchCardTitleRenderer(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.byline = str2;
        this.subTitle = str3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.byline = this.byline;
        builder.subTitle = this.subTitle;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
