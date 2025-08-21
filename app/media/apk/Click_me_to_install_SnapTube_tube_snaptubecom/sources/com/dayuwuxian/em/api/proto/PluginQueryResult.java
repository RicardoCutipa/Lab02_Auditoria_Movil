package com.dayuwuxian.em.api.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes2.dex */
public final class PluginQueryResult extends Message<PluginQueryResult, Builder> {
    public static final ProtoAdapter<PluginQueryResult> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.dayuwuxian.em.api.proto.PluginInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<PluginInfo> plugins;
    @WireField(adapter = "com.dayuwuxian.em.api.proto.ResultStatus#ADAPTER", tag = 1)
    public final ResultStatus resultStatus;

    /* loaded from: classes2.dex */
    public static final class Builder extends Message.Builder<PluginQueryResult, Builder> {
        public List<PluginInfo> plugins = Internal.newMutableList();
        public ResultStatus resultStatus;

        public Builder plugins(List<PluginInfo> list) {
            Internal.checkElementsNotNull(list);
            this.plugins = list;
            return this;
        }

        public Builder resultStatus(ResultStatus resultStatus) {
            this.resultStatus = resultStatus;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public PluginQueryResult build() {
            return new PluginQueryResult(this.resultStatus, this.plugins, super.buildUnknownFields());
        }
    }

    /* loaded from: classes2.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PluginQueryResult.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PluginQueryResult decode(ProtoReader protoReader) {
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
                            builder.plugins.add(PluginInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.resultStatus(ResultStatus.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PluginQueryResult pluginQueryResult) {
            ResultStatus resultStatus = pluginQueryResult.resultStatus;
            if (resultStatus != null) {
                ResultStatus.ADAPTER.encodeWithTag(protoWriter, 1, resultStatus);
            }
            PluginInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, pluginQueryResult.plugins);
            protoWriter.writeBytes(pluginQueryResult.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PluginQueryResult pluginQueryResult) {
            int i;
            ResultStatus resultStatus = pluginQueryResult.resultStatus;
            if (resultStatus != null) {
                i = ResultStatus.ADAPTER.encodedSizeWithTag(1, resultStatus);
            } else {
                i = 0;
            }
            return i + PluginInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, pluginQueryResult.plugins) + pluginQueryResult.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PluginQueryResult redact(PluginQueryResult pluginQueryResult) {
            Builder newBuilder = pluginQueryResult.newBuilder();
            ResultStatus resultStatus = newBuilder.resultStatus;
            if (resultStatus != null) {
                newBuilder.resultStatus = ResultStatus.ADAPTER.redact(resultStatus);
            }
            Internal.redactElements(newBuilder.plugins, PluginInfo.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PluginQueryResult(ResultStatus resultStatus, List<PluginInfo> list) {
        this(resultStatus, list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PluginQueryResult)) {
            return false;
        }
        PluginQueryResult pluginQueryResult = (PluginQueryResult) obj;
        if (unknownFields().equals(pluginQueryResult.unknownFields()) && Internal.equals(this.resultStatus, pluginQueryResult.resultStatus) && this.plugins.equals(pluginQueryResult.plugins)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ResultStatus resultStatus = this.resultStatus;
            if (resultStatus != null) {
                i = resultStatus.hashCode();
            } else {
                i = 0;
            }
            int hashCode2 = ((hashCode + i) * 37) + this.plugins.hashCode();
            this.hashCode = hashCode2;
            return hashCode2;
        }
        return i2;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.resultStatus != null) {
            sb.append(", resultStatus=");
            sb.append(this.resultStatus);
        }
        if (!this.plugins.isEmpty()) {
            sb.append(", plugins=");
            sb.append(this.plugins);
        }
        StringBuilder replace = sb.replace(0, 2, "PluginQueryResult{");
        replace.append('}');
        return replace.toString();
    }

    public PluginQueryResult(ResultStatus resultStatus, List<PluginInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.resultStatus = resultStatus;
        this.plugins = Internal.immutableCopyOf("plugins", list);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.resultStatus = this.resultStatus;
        builder.plugins = Internal.copyOf("plugins", this.plugins);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
