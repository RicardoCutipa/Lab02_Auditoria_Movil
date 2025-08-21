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
public final class MetaInfo extends Message<MetaInfo, Builder> {
    public static final String DEFAULT_AUTHOR = "";
    public static final String DEFAULT_TITLE = "";
    public static final String DEFAULT_VIDEOID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 33)
    public final String author;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 18)
    public final List<String> detail;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer length;
    @WireField(adapter = "com.youtube.proto.ImageList#ADAPTER", tag = 25)
    public final ImageList thumbnails;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String title;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String videoId;
    public static final ProtoAdapter<MetaInfo> ADAPTER = new a();
    public static final Integer DEFAULT_LENGTH = 0;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<MetaInfo, Builder> {
        public String author;
        public List<String> detail = Internal.newMutableList();
        public Integer length;
        public ImageList thumbnails;
        public String title;
        public String videoId;

        public Builder author(String str) {
            this.author = str;
            return this;
        }

        public Builder detail(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.detail = list;
            return this;
        }

        public Builder length(Integer num) {
            this.length = num;
            return this;
        }

        public Builder thumbnails(ImageList imageList) {
            this.thumbnails = imageList;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder videoId(String str) {
            this.videoId = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public MetaInfo build() {
            return new MetaInfo(this.videoId, this.title, this.length, this.detail, this.thumbnails, this.author, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, MetaInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public MetaInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 18) {
                            if (nextTag != 25) {
                                if (nextTag != 33) {
                                    if (nextTag != 15) {
                                        if (nextTag != 16) {
                                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.length(ProtoAdapter.INT32.decode(protoReader));
                                        }
                                    } else {
                                        builder.title(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.author(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.thumbnails(ImageList.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.detail.add(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.videoId(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, MetaInfo metaInfo) {
            String str = metaInfo.videoId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            String str2 = metaInfo.title;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, str2);
            }
            Integer num = metaInfo.length;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 16, num);
            }
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 18, metaInfo.detail);
            ImageList imageList = metaInfo.thumbnails;
            if (imageList != null) {
                ImageList.ADAPTER.encodeWithTag(protoWriter, 25, imageList);
            }
            String str3 = metaInfo.author;
            if (str3 != null) {
                protoAdapter.encodeWithTag(protoWriter, 33, str3);
            }
            protoWriter.writeBytes(metaInfo.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(MetaInfo metaInfo) {
            int i;
            int i2;
            int i3;
            int i4;
            String str = metaInfo.videoId;
            int i5 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            String str2 = metaInfo.title;
            if (str2 != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(15, str2);
            } else {
                i2 = 0;
            }
            int i6 = i + i2;
            Integer num = metaInfo.length;
            if (num != null) {
                i3 = ProtoAdapter.INT32.encodedSizeWithTag(16, num);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int encodedSizeWithTag = i7 + protoAdapter.asRepeated().encodedSizeWithTag(18, metaInfo.detail);
            ImageList imageList = metaInfo.thumbnails;
            if (imageList != null) {
                i4 = ImageList.ADAPTER.encodedSizeWithTag(25, imageList);
            } else {
                i4 = 0;
            }
            int i8 = encodedSizeWithTag + i4;
            String str3 = metaInfo.author;
            if (str3 != null) {
                i5 = protoAdapter.encodedSizeWithTag(33, str3);
            }
            return i8 + i5 + metaInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public MetaInfo redact(MetaInfo metaInfo) {
            Builder newBuilder = metaInfo.newBuilder();
            ImageList imageList = newBuilder.thumbnails;
            if (imageList != null) {
                newBuilder.thumbnails = ImageList.ADAPTER.redact(imageList);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public MetaInfo(String str, String str2, Integer num, List<String> list, ImageList imageList, String str3) {
        this(str, str2, num, list, imageList, str3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MetaInfo)) {
            return false;
        }
        MetaInfo metaInfo = (MetaInfo) obj;
        if (unknownFields().equals(metaInfo.unknownFields()) && Internal.equals(this.videoId, metaInfo.videoId) && Internal.equals(this.title, metaInfo.title) && Internal.equals(this.length, metaInfo.length) && this.detail.equals(metaInfo.detail) && Internal.equals(this.thumbnails, metaInfo.thumbnails) && Internal.equals(this.author, metaInfo.author)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.hashCode;
        if (i5 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.videoId;
            int i6 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i7 = (hashCode + i) * 37;
            String str2 = this.title;
            if (str2 != null) {
                i2 = str2.hashCode();
            } else {
                i2 = 0;
            }
            int i8 = (i7 + i2) * 37;
            Integer num = this.length;
            if (num != null) {
                i3 = num.hashCode();
            } else {
                i3 = 0;
            }
            int hashCode2 = (((i8 + i3) * 37) + this.detail.hashCode()) * 37;
            ImageList imageList = this.thumbnails;
            if (imageList != null) {
                i4 = imageList.hashCode();
            } else {
                i4 = 0;
            }
            int i9 = (hashCode2 + i4) * 37;
            String str3 = this.author;
            if (str3 != null) {
                i6 = str3.hashCode();
            }
            int i10 = i9 + i6;
            this.hashCode = i10;
            return i10;
        }
        return i5;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.videoId != null) {
            sb.append(", videoId=");
            sb.append(this.videoId);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.length != null) {
            sb.append(", length=");
            sb.append(this.length);
        }
        if (!this.detail.isEmpty()) {
            sb.append(", detail=");
            sb.append(this.detail);
        }
        if (this.thumbnails != null) {
            sb.append(", thumbnails=");
            sb.append(this.thumbnails);
        }
        if (this.author != null) {
            sb.append(", author=");
            sb.append(this.author);
        }
        StringBuilder replace = sb.replace(0, 2, "MetaInfo{");
        replace.append('}');
        return replace.toString();
    }

    public MetaInfo(String str, String str2, Integer num, List<String> list, ImageList imageList, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoId = str;
        this.title = str2;
        this.length = num;
        this.detail = Internal.immutableCopyOf("detail", list);
        this.thumbnails = imageList;
        this.author = str3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.videoId = this.videoId;
        builder.title = this.title;
        builder.length = this.length;
        builder.detail = Internal.copyOf("detail", this.detail);
        builder.thumbnails = this.thumbnails;
        builder.author = this.author;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
