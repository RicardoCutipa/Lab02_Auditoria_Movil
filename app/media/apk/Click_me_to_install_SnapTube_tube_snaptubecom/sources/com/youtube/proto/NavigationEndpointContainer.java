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
public final class NavigationEndpointContainer extends Message<NavigationEndpointContainer, Builder> {
    public static final ProtoAdapter<NavigationEndpointContainer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.NavigationEndpoint#ADAPTER", tag = 169495254)
    public final NavigationEndpoint endPoint;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<NavigationEndpointContainer, Builder> {
        public NavigationEndpoint endPoint;

        public Builder endPoint(NavigationEndpoint navigationEndpoint) {
            this.endPoint = navigationEndpoint;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public NavigationEndpointContainer build() {
            return new NavigationEndpointContainer(this.endPoint, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, NavigationEndpointContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public NavigationEndpointContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 169495254) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.endPoint(NavigationEndpoint.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, NavigationEndpointContainer navigationEndpointContainer) {
            NavigationEndpoint navigationEndpoint = navigationEndpointContainer.endPoint;
            if (navigationEndpoint != null) {
                NavigationEndpoint.ADAPTER.encodeWithTag(protoWriter, 169495254, navigationEndpoint);
            }
            protoWriter.writeBytes(navigationEndpointContainer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(NavigationEndpointContainer navigationEndpointContainer) {
            int i;
            NavigationEndpoint navigationEndpoint = navigationEndpointContainer.endPoint;
            if (navigationEndpoint != null) {
                i = NavigationEndpoint.ADAPTER.encodedSizeWithTag(169495254, navigationEndpoint);
            } else {
                i = 0;
            }
            return i + navigationEndpointContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public NavigationEndpointContainer redact(NavigationEndpointContainer navigationEndpointContainer) {
            Builder newBuilder = navigationEndpointContainer.newBuilder();
            NavigationEndpoint navigationEndpoint = newBuilder.endPoint;
            if (navigationEndpoint != null) {
                newBuilder.endPoint = NavigationEndpoint.ADAPTER.redact(navigationEndpoint);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public NavigationEndpointContainer(NavigationEndpoint navigationEndpoint) {
        this(navigationEndpoint, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NavigationEndpointContainer)) {
            return false;
        }
        NavigationEndpointContainer navigationEndpointContainer = (NavigationEndpointContainer) obj;
        if (unknownFields().equals(navigationEndpointContainer.unknownFields()) && Internal.equals(this.endPoint, navigationEndpointContainer.endPoint)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            NavigationEndpoint navigationEndpoint = this.endPoint;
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
        if (this.endPoint != null) {
            sb.append(", endPoint=");
            sb.append(this.endPoint);
        }
        StringBuilder replace = sb.replace(0, 2, "NavigationEndpointContainer{");
        replace.append('}');
        return replace.toString();
    }

    public NavigationEndpointContainer(NavigationEndpoint navigationEndpoint, ByteString byteString) {
        super(ADAPTER, byteString);
        this.endPoint = navigationEndpoint;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.endPoint = this.endPoint;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
