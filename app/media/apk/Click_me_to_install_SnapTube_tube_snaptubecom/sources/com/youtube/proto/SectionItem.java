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
public final class SectionItem extends Message<SectionItem, Builder> {
    public static final ProtoAdapter<SectionItem> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ContentList#ADAPTER", tag = 50195462)
    public final ContentList contentList;
    @WireField(adapter = "com.youtube.proto.ShelfRenderer#ADAPTER", tag = 51845067)
    public final ShelfRenderer shelfRenderer;
    @WireField(adapter = "com.youtube.proto.SuggestList#ADAPTER", tag = 1)
    public final SuggestList suggestList;
    @WireField(adapter = "com.youtube.proto.UniversalWatchCard#ADAPTER", tag = 119956144)
    public final UniversalWatchCard universalWatchCard;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SectionItem, Builder> {
        public ContentList contentList;
        public ShelfRenderer shelfRenderer;
        public SuggestList suggestList;
        public UniversalWatchCard universalWatchCard;

        public Builder contentList(ContentList contentList) {
            this.contentList = contentList;
            return this;
        }

        public Builder shelfRenderer(ShelfRenderer shelfRenderer) {
            this.shelfRenderer = shelfRenderer;
            return this;
        }

        public Builder suggestList(SuggestList suggestList) {
            this.suggestList = suggestList;
            return this;
        }

        public Builder universalWatchCard(UniversalWatchCard universalWatchCard) {
            this.universalWatchCard = universalWatchCard;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SectionItem build() {
            return new SectionItem(this.universalWatchCard, this.contentList, this.suggestList, this.shelfRenderer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SectionItem.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SectionItem decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 50195462) {
                            if (nextTag != 51845067) {
                                if (nextTag != 119956144) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.universalWatchCard(UniversalWatchCard.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.shelfRenderer(ShelfRenderer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.contentList(ContentList.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.suggestList(SuggestList.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SectionItem sectionItem) {
            UniversalWatchCard universalWatchCard = sectionItem.universalWatchCard;
            if (universalWatchCard != null) {
                UniversalWatchCard.ADAPTER.encodeWithTag(protoWriter, 119956144, universalWatchCard);
            }
            ContentList contentList = sectionItem.contentList;
            if (contentList != null) {
                ContentList.ADAPTER.encodeWithTag(protoWriter, 50195462, contentList);
            }
            SuggestList suggestList = sectionItem.suggestList;
            if (suggestList != null) {
                SuggestList.ADAPTER.encodeWithTag(protoWriter, 1, suggestList);
            }
            ShelfRenderer shelfRenderer = sectionItem.shelfRenderer;
            if (shelfRenderer != null) {
                ShelfRenderer.ADAPTER.encodeWithTag(protoWriter, 51845067, shelfRenderer);
            }
            protoWriter.writeBytes(sectionItem.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SectionItem sectionItem) {
            int i;
            int i2;
            int i3;
            UniversalWatchCard universalWatchCard = sectionItem.universalWatchCard;
            int i4 = 0;
            if (universalWatchCard != null) {
                i = UniversalWatchCard.ADAPTER.encodedSizeWithTag(119956144, universalWatchCard);
            } else {
                i = 0;
            }
            ContentList contentList = sectionItem.contentList;
            if (contentList != null) {
                i2 = ContentList.ADAPTER.encodedSizeWithTag(50195462, contentList);
            } else {
                i2 = 0;
            }
            int i5 = i + i2;
            SuggestList suggestList = sectionItem.suggestList;
            if (suggestList != null) {
                i3 = SuggestList.ADAPTER.encodedSizeWithTag(1, suggestList);
            } else {
                i3 = 0;
            }
            int i6 = i5 + i3;
            ShelfRenderer shelfRenderer = sectionItem.shelfRenderer;
            if (shelfRenderer != null) {
                i4 = ShelfRenderer.ADAPTER.encodedSizeWithTag(51845067, shelfRenderer);
            }
            return i6 + i4 + sectionItem.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SectionItem redact(SectionItem sectionItem) {
            Builder newBuilder = sectionItem.newBuilder();
            UniversalWatchCard universalWatchCard = newBuilder.universalWatchCard;
            if (universalWatchCard != null) {
                newBuilder.universalWatchCard = UniversalWatchCard.ADAPTER.redact(universalWatchCard);
            }
            ContentList contentList = newBuilder.contentList;
            if (contentList != null) {
                newBuilder.contentList = ContentList.ADAPTER.redact(contentList);
            }
            SuggestList suggestList = newBuilder.suggestList;
            if (suggestList != null) {
                newBuilder.suggestList = SuggestList.ADAPTER.redact(suggestList);
            }
            ShelfRenderer shelfRenderer = newBuilder.shelfRenderer;
            if (shelfRenderer != null) {
                newBuilder.shelfRenderer = ShelfRenderer.ADAPTER.redact(shelfRenderer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SectionItem(UniversalWatchCard universalWatchCard, ContentList contentList, SuggestList suggestList, ShelfRenderer shelfRenderer) {
        this(universalWatchCard, contentList, suggestList, shelfRenderer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SectionItem)) {
            return false;
        }
        SectionItem sectionItem = (SectionItem) obj;
        if (unknownFields().equals(sectionItem.unknownFields()) && Internal.equals(this.universalWatchCard, sectionItem.universalWatchCard) && Internal.equals(this.contentList, sectionItem.contentList) && Internal.equals(this.suggestList, sectionItem.suggestList) && Internal.equals(this.shelfRenderer, sectionItem.shelfRenderer)) {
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
            UniversalWatchCard universalWatchCard = this.universalWatchCard;
            int i5 = 0;
            if (universalWatchCard != null) {
                i = universalWatchCard.hashCode();
            } else {
                i = 0;
            }
            int i6 = (hashCode + i) * 37;
            ContentList contentList = this.contentList;
            if (contentList != null) {
                i2 = contentList.hashCode();
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 37;
            SuggestList suggestList = this.suggestList;
            if (suggestList != null) {
                i3 = suggestList.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 37;
            ShelfRenderer shelfRenderer = this.shelfRenderer;
            if (shelfRenderer != null) {
                i5 = shelfRenderer.hashCode();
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
        if (this.universalWatchCard != null) {
            sb.append(", universalWatchCard=");
            sb.append(this.universalWatchCard);
        }
        if (this.contentList != null) {
            sb.append(", contentList=");
            sb.append(this.contentList);
        }
        if (this.suggestList != null) {
            sb.append(", suggestList=");
            sb.append(this.suggestList);
        }
        if (this.shelfRenderer != null) {
            sb.append(", shelfRenderer=");
            sb.append(this.shelfRenderer);
        }
        StringBuilder replace = sb.replace(0, 2, "SectionItem{");
        replace.append('}');
        return replace.toString();
    }

    public SectionItem(UniversalWatchCard universalWatchCard, ContentList contentList, SuggestList suggestList, ShelfRenderer shelfRenderer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.universalWatchCard = universalWatchCard;
        this.contentList = contentList;
        this.suggestList = suggestList;
        this.shelfRenderer = shelfRenderer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.universalWatchCard = this.universalWatchCard;
        builder.contentList = this.contentList;
        builder.suggestList = this.suggestList;
        builder.shelfRenderer = this.shelfRenderer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
