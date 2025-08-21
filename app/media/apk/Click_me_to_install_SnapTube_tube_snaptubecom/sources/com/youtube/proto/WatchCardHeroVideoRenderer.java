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
public final class WatchCardHeroVideoRenderer extends Message<WatchCardHeroVideoRenderer, Builder> {
    public static final ProtoAdapter<WatchCardHeroVideoRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.NavigationEndpoint#ADAPTER", tag = 2)
    public final NavigationEndpoint navigationEndpoint;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<WatchCardHeroVideoRenderer, Builder> {
        public NavigationEndpoint navigationEndpoint;

        public Builder navigationEndpoint(NavigationEndpoint navigationEndpoint) {
            this.navigationEndpoint = navigationEndpoint;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public WatchCardHeroVideoRenderer build() {
            return new WatchCardHeroVideoRenderer(this.navigationEndpoint, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, WatchCardHeroVideoRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public WatchCardHeroVideoRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 2) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.navigationEndpoint(NavigationEndpoint.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, WatchCardHeroVideoRenderer watchCardHeroVideoRenderer) {
            NavigationEndpoint navigationEndpoint = watchCardHeroVideoRenderer.navigationEndpoint;
            if (navigationEndpoint != null) {
                NavigationEndpoint.ADAPTER.encodeWithTag(protoWriter, 2, navigationEndpoint);
            }
            protoWriter.writeBytes(watchCardHeroVideoRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(WatchCardHeroVideoRenderer watchCardHeroVideoRenderer) {
            int i;
            NavigationEndpoint navigationEndpoint = watchCardHeroVideoRenderer.navigationEndpoint;
            if (navigationEndpoint != null) {
                i = NavigationEndpoint.ADAPTER.encodedSizeWithTag(2, navigationEndpoint);
            } else {
                i = 0;
            }
            return i + watchCardHeroVideoRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public WatchCardHeroVideoRenderer redact(WatchCardHeroVideoRenderer watchCardHeroVideoRenderer) {
            Builder newBuilder = watchCardHeroVideoRenderer.newBuilder();
            NavigationEndpoint navigationEndpoint = newBuilder.navigationEndpoint;
            if (navigationEndpoint != null) {
                newBuilder.navigationEndpoint = NavigationEndpoint.ADAPTER.redact(navigationEndpoint);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public WatchCardHeroVideoRenderer(NavigationEndpoint navigationEndpoint) {
        this(navigationEndpoint, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchCardHeroVideoRenderer)) {
            return false;
        }
        WatchCardHeroVideoRenderer watchCardHeroVideoRenderer = (WatchCardHeroVideoRenderer) obj;
        if (unknownFields().equals(watchCardHeroVideoRenderer.unknownFields()) && Internal.equals(this.navigationEndpoint, watchCardHeroVideoRenderer.navigationEndpoint)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            NavigationEndpoint navigationEndpoint = this.navigationEndpoint;
            if (navigationEndpoint != null) {
                i = navigationEndpoint.hashCode();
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
        if (this.navigationEndpoint != null) {
            sb.append(", navigationEndpoint=");
            sb.append(this.navigationEndpoint);
        }
        StringBuilder replace = sb.replace(0, 2, "WatchCardHeroVideoRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public WatchCardHeroVideoRenderer(NavigationEndpoint navigationEndpoint, ByteString byteString) {
        super(ADAPTER, byteString);
        this.navigationEndpoint = navigationEndpoint;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.navigationEndpoint = this.navigationEndpoint;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
