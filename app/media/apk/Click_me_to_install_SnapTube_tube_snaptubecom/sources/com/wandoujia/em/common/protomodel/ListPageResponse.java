package com.wandoujia.em.common.protomodel;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import okio.ByteString;
/* loaded from: classes4.dex */
public final class ListPageResponse extends Message<ListPageResponse, Builder> {
    public static final ProtoAdapter<ListPageResponse> ADAPTER = new a();
    public static final Boolean DEFAULT_CLEAR;
    public static final String DEFAULT_NEXTOFFSET = "";
    public static final ListPageResponse EMPTY;
    public static final String EXTRAS_KEY_FROM = "extras.key.from";
    public static final String EXTRAS_KEY_PRODUCER = "extras.key.producer";
    public static final String EXTRAS_KEY_TOTAL_FILTER_COUNT = "extras.key.total_filter_count";
    public static final String EXTRAS_VALUE_FROM_CACHE = "extras.value.from.cache";
    public static final String EXTRAS_VALUE_FROM_NETWORK = "extras.value.from.network";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.wandoujia.em.common.proto.Card#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Card> card;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean clear;
    public final Map<String, String> extras;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nextOffset;
    public final Map<String, Object> recommendExtras;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Long totalCount;

    /* loaded from: classes4.dex */
    public static final class Builder extends Message.Builder<ListPageResponse, Builder> {
        public Boolean clear;
        public String nextOffset;
        public Map<String, Object> recommendExtras;
        public Long totalCount;
        public List<Card> card = Internal.newMutableList();
        public Map<String, String> extras = Internal.newMutableMap();

        public Builder card(List<Card> list) {
            Internal.checkElementsNotNull(list);
            this.card = list;
            return this;
        }

        public Builder clear(Boolean bool) {
            this.clear = bool;
            return this;
        }

        public Builder nextOffset(String str) {
            this.nextOffset = str;
            return this;
        }

        public Builder putExtra(String str, String str2) {
            this.extras.put(str, str2);
            return this;
        }

        public Builder recommendExtra(Map<String, Object> map) {
            this.recommendExtras = map;
            return this;
        }

        public Builder totalCount(Long l) {
            this.totalCount = l;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ListPageResponse build() {
            return new ListPageResponse(this.card, this.nextOffset, this.clear, this.totalCount, this.extras, super.buildUnknownFields(), this.recommendExtras);
        }
    }

    /* loaded from: classes4.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ListPageResponse.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ListPageResponse decode(ProtoReader protoReader) {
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
                                    builder.totalCount(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.clear(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.nextOffset(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.card.add(Card.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ListPageResponse listPageResponse) {
            Card.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, listPageResponse.card);
            String str = listPageResponse.nextOffset;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            Boolean bool = listPageResponse.clear;
            if (bool != null) {
                ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, bool);
            }
            Long l = listPageResponse.totalCount;
            if (l != null) {
                ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, l);
            }
            protoWriter.writeBytes(listPageResponse.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ListPageResponse listPageResponse) {
            int i;
            int i2;
            int encodedSizeWithTag = Card.ADAPTER.asRepeated().encodedSizeWithTag(1, listPageResponse.card);
            String str = listPageResponse.nextOffset;
            int i3 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i = 0;
            }
            int i4 = encodedSizeWithTag + i;
            Boolean bool = listPageResponse.clear;
            if (bool != null) {
                i2 = ProtoAdapter.BOOL.encodedSizeWithTag(3, bool);
            } else {
                i2 = 0;
            }
            int i5 = i4 + i2;
            Long l = listPageResponse.totalCount;
            if (l != null) {
                i3 = ProtoAdapter.INT64.encodedSizeWithTag(4, l);
            }
            return i5 + i3 + listPageResponse.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ListPageResponse redact(ListPageResponse listPageResponse) {
            Builder newBuilder = listPageResponse.newBuilder();
            Internal.redactElements(newBuilder.card, Card.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_CLEAR = bool;
        EMPTY = new Builder().clear(bool).totalCount(0L).build();
    }

    public ListPageResponse(List<Card> list, String str, Boolean bool) {
        this(list, str, bool, 0L, Collections.emptyMap(), ByteString.EMPTY, Collections.emptyMap());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ListPageResponse)) {
            return false;
        }
        ListPageResponse listPageResponse = (ListPageResponse) obj;
        if (unknownFields().equals(listPageResponse.unknownFields()) && this.card.equals(listPageResponse.card) && Internal.equals(this.nextOffset, listPageResponse.nextOffset) && Internal.equals(this.clear, listPageResponse.clear) && Internal.equals(this.totalCount, listPageResponse.totalCount)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = this.hashCode;
        if (i3 == 0) {
            int hashCode = ((unknownFields().hashCode() * 37) + this.card.hashCode()) * 37;
            String str = this.nextOffset;
            int i4 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            Boolean bool = this.clear;
            if (bool != null) {
                i2 = bool.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            Long l = this.totalCount;
            if (l != null) {
                i4 = l.hashCode();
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
        if (!this.card.isEmpty()) {
            sb.append(", card=");
            sb.append(this.card);
        }
        if (this.nextOffset != null) {
            sb.append(", nextOffset=");
            sb.append(this.nextOffset);
        }
        if (this.clear != null) {
            sb.append(", clear=");
            sb.append(this.clear);
        }
        if (this.totalCount != null) {
            sb.append(", totalCount=");
            sb.append(this.totalCount);
        }
        StringBuilder replace = sb.replace(0, 2, "ListPageResponse{");
        replace.append('}');
        return replace.toString();
    }

    public ListPageResponse(List<Card> list, String str, Boolean bool, Long l) {
        this(list, str, bool, l, Collections.emptyMap(), ByteString.EMPTY, Collections.emptyMap());
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.card = Internal.copyOf("card", this.card);
        builder.nextOffset = this.nextOffset;
        builder.clear = this.clear;
        builder.totalCount = this.totalCount;
        builder.extras = Internal.copyOf("extras", this.extras);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public ListPageResponse(List<Card> list, String str, Boolean bool, Long l, Map<String, String> map, ByteString byteString, Map<String, Object> map2) {
        super(ADAPTER, byteString);
        this.card = Internal.immutableCopyOf("card", list);
        this.nextOffset = str;
        this.clear = bool;
        this.totalCount = l;
        this.extras = Internal.immutableCopyOf("extras", map);
        this.recommendExtras = map2;
    }
}
