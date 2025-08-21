package com.dayuwuxian.em.api.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;
/* loaded from: classes2.dex */
public final class Banner extends Message<Banner, Builder> {
    public static final String DEFAULT_ACTION = "";
    public static final String DEFAULT_COVER = "";
    public static final String DEFAULT_FILEURL = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String action;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cover;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String fileUrl;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer maxDailyShowTimes;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer maxShowTimes;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> meta_data;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;
    public static final ProtoAdapter<Banner> ADAPTER = new a();
    public static final Long DEFAULT_ID = 0L;
    public static final Integer DEFAULT_MAXDAILYSHOWTIMES = 0;
    public static final Integer DEFAULT_MAXSHOWTIMES = 0;

    /* loaded from: classes2.dex */
    public static final class Builder extends Message.Builder<Banner, Builder> {
        public String action;
        public String cover;
        public String fileUrl;
        public Long id;
        public Integer maxDailyShowTimes;
        public Integer maxShowTimes;
        public Map<String, String> meta_data = Internal.newMutableMap();
        public String title;

        public Builder action(String str) {
            this.action = str;
            return this;
        }

        public Builder cover(String str) {
            this.cover = str;
            return this;
        }

        public Builder fileUrl(String str) {
            this.fileUrl = str;
            return this;
        }

        public Builder id(Long l) {
            this.id = l;
            return this;
        }

        public Builder maxDailyShowTimes(Integer num) {
            this.maxDailyShowTimes = num;
            return this;
        }

        public Builder maxShowTimes(Integer num) {
            this.maxShowTimes = num;
            return this;
        }

        public Builder meta_data(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.meta_data = map;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public Banner build() {
            return new Banner(this.id, this.title, this.cover, this.action, this.meta_data, this.maxDailyShowTimes, this.maxShowTimes, this.fileUrl, super.buildUnknownFields());
        }
    }

    /* loaded from: classes2.dex */
    public static final class a extends ProtoAdapter {
        public final ProtoAdapter a;

        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Banner.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.a = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Banner decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.cover(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.action(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.meta_data.putAll((Map) this.a.decode(protoReader));
                            break;
                        case 6:
                            builder.maxDailyShowTimes(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.maxShowTimes(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.fileUrl(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Banner banner) {
            Long l = banner.id;
            if (l != null) {
                ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, l);
            }
            String str = banner.title;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            String str2 = banner.cover;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str2);
            }
            String str3 = banner.action;
            if (str3 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, str3);
            }
            this.a.encodeWithTag(protoWriter, 5, banner.meta_data);
            Integer num = banner.maxDailyShowTimes;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, num);
            }
            Integer num2 = banner.maxShowTimes;
            if (num2 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, num2);
            }
            String str4 = banner.fileUrl;
            if (str4 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, str4);
            }
            protoWriter.writeBytes(banner.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Banner banner) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            Long l = banner.id;
            int i7 = 0;
            if (l != null) {
                i = ProtoAdapter.INT64.encodedSizeWithTag(1, l);
            } else {
                i = 0;
            }
            String str = banner.title;
            if (str != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i2 = 0;
            }
            int i8 = i + i2;
            String str2 = banner.cover;
            if (str2 != null) {
                i3 = ProtoAdapter.STRING.encodedSizeWithTag(3, str2);
            } else {
                i3 = 0;
            }
            int i9 = i8 + i3;
            String str3 = banner.action;
            if (str3 != null) {
                i4 = ProtoAdapter.STRING.encodedSizeWithTag(4, str3);
            } else {
                i4 = 0;
            }
            int encodedSizeWithTag = i9 + i4 + this.a.encodedSizeWithTag(5, banner.meta_data);
            Integer num = banner.maxDailyShowTimes;
            if (num != null) {
                i5 = ProtoAdapter.INT32.encodedSizeWithTag(6, num);
            } else {
                i5 = 0;
            }
            int i10 = encodedSizeWithTag + i5;
            Integer num2 = banner.maxShowTimes;
            if (num2 != null) {
                i6 = ProtoAdapter.INT32.encodedSizeWithTag(7, num2);
            } else {
                i6 = 0;
            }
            int i11 = i10 + i6;
            String str4 = banner.fileUrl;
            if (str4 != null) {
                i7 = ProtoAdapter.STRING.encodedSizeWithTag(8, str4);
            }
            return i11 + i7 + banner.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Banner redact(Banner banner) {
            Builder newBuilder = banner.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Banner(Long l, String str, String str2, String str3, Map<String, String> map, Integer num, Integer num2, String str4) {
        this(l, str, str2, str3, map, num, num2, str4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Banner)) {
            return false;
        }
        Banner banner = (Banner) obj;
        if (unknownFields().equals(banner.unknownFields()) && Internal.equals(this.id, banner.id) && Internal.equals(this.title, banner.title) && Internal.equals(this.cover, banner.cover) && Internal.equals(this.action, banner.action) && this.meta_data.equals(banner.meta_data) && Internal.equals(this.maxDailyShowTimes, banner.maxDailyShowTimes) && Internal.equals(this.maxShowTimes, banner.maxShowTimes) && Internal.equals(this.fileUrl, banner.fileUrl)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = this.hashCode;
        if (i7 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Long l = this.id;
            int i8 = 0;
            if (l != null) {
                i = l.hashCode();
            } else {
                i = 0;
            }
            int i9 = (hashCode + i) * 37;
            String str = this.title;
            if (str != null) {
                i2 = str.hashCode();
            } else {
                i2 = 0;
            }
            int i10 = (i9 + i2) * 37;
            String str2 = this.cover;
            if (str2 != null) {
                i3 = str2.hashCode();
            } else {
                i3 = 0;
            }
            int i11 = (i10 + i3) * 37;
            String str3 = this.action;
            if (str3 != null) {
                i4 = str3.hashCode();
            } else {
                i4 = 0;
            }
            int hashCode2 = (((i11 + i4) * 37) + this.meta_data.hashCode()) * 37;
            Integer num = this.maxDailyShowTimes;
            if (num != null) {
                i5 = num.hashCode();
            } else {
                i5 = 0;
            }
            int i12 = (hashCode2 + i5) * 37;
            Integer num2 = this.maxShowTimes;
            if (num2 != null) {
                i6 = num2.hashCode();
            } else {
                i6 = 0;
            }
            int i13 = (i12 + i6) * 37;
            String str4 = this.fileUrl;
            if (str4 != null) {
                i8 = str4.hashCode();
            }
            int i14 = i13 + i8;
            this.hashCode = i14;
            return i14;
        }
        return i7;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.cover != null) {
            sb.append(", cover=");
            sb.append(this.cover);
        }
        if (this.action != null) {
            sb.append(", action=");
            sb.append(this.action);
        }
        if (!this.meta_data.isEmpty()) {
            sb.append(", meta_data=");
            sb.append(this.meta_data);
        }
        if (this.maxDailyShowTimes != null) {
            sb.append(", maxDailyShowTimes=");
            sb.append(this.maxDailyShowTimes);
        }
        if (this.maxShowTimes != null) {
            sb.append(", maxShowTimes=");
            sb.append(this.maxShowTimes);
        }
        if (this.fileUrl != null) {
            sb.append(", fileUrl=");
            sb.append(this.fileUrl);
        }
        StringBuilder replace = sb.replace(0, 2, "Banner{");
        replace.append('}');
        return replace.toString();
    }

    public Banner(Long l, String str, String str2, String str3, Map<String, String> map, Integer num, Integer num2, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = l;
        this.title = str;
        this.cover = str2;
        this.action = str3;
        this.meta_data = Internal.immutableCopyOf("meta_data", map);
        this.maxDailyShowTimes = num;
        this.maxShowTimes = num2;
        this.fileUrl = str4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.title = this.title;
        builder.cover = this.cover;
        builder.action = this.action;
        builder.meta_data = Internal.copyOf("meta_data", this.meta_data);
        builder.maxDailyShowTimes = this.maxDailyShowTimes;
        builder.maxShowTimes = this.maxShowTimes;
        builder.fileUrl = this.fileUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
