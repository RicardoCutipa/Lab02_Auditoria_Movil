package io.intercom.android.sdk.blocks.lib.models;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import io.intercom.android.sdk.blocks.lib.BlockAlignment;
import io.intercom.android.sdk.blocks.lib.BlockType;
import io.intercom.android.sdk.blocks.lib.models.ConversationRatingOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes5.dex */
public class Block implements Parcelable {
    public static final Parcelable.Creator<Block> CREATOR = new Parcelable.Creator<Block>() { // from class: io.intercom.android.sdk.blocks.lib.models.Block.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Block createFromParcel(Parcel parcel) {
            return new Block(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Block[] newArray(int i) {
            return new Block[i];
        }
    };
    private final BlockAlignment align;
    private final String articleId;
    private final List<BlockAttachment> attachments;
    private final String attribution;
    private final Author author;
    private final Map<String, String> data;
    private final String description;
    private final String fallbackUrl;
    private final Link footerLink;
    private final int height;
    private final String id;
    private final Image image;
    private final int imageHeight;
    private final String imageUrl;
    private final int imageWidth;
    private final List<String> items;
    private final String language;
    private final String linkType;
    private final String linkUrl;
    private final List<Link> links;
    private final List<ConversationRatingOption> options;
    private final String previewUrl;
    private final String provider;
    private final int ratingIndex;
    private final String remark;
    private final String siteName;
    private final String text;
    private final String thumbnailUrl;
    private final String title;
    private final String trackingUrl;
    private final BlockType type;
    private final Uri uri;
    private final String url;
    private final String username;
    private final int width;

    /* renamed from: io.intercom.android.sdk.blocks.lib.models.Block$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType;

        static {
            int[] iArr = new int[BlockType.values().length];
            $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType = iArr;
            try {
                iArr[BlockType.PARAGRAPH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[BlockType.LOCALIMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[BlockType.IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[BlockType.LOCAL_ATTACHMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class Builder {
        String align;
        String articleId;
        List<BlockAttachment> attachments;
        String attribution;
        Author author;
        Map<String, String> data;
        String description;
        String fallbackUrl;
        Builder footerLink;
        Integer height;
        String id;
        Image image;
        Integer imageHeight;
        String imageUrl;
        Integer imageWidth;
        List<String> items;
        String language;
        String linkType;
        String linkUrl;
        List<Builder> links;
        List<ConversationRatingOption.Builder> options;
        String previewUrl;
        String provider;
        Integer ratingIndex;
        Integer rating_index;
        String remark;
        String siteName;
        String text;
        String thumbnailUrl;
        String title;
        String trackingUrl;
        String type;
        Uri uri;
        String url;
        String username;
        Integer width;

        public Block build() {
            return new Block(this);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Builder.class != obj.getClass()) {
                return false;
            }
            Builder builder = (Builder) obj;
            String str = this.type;
            if (str == null ? builder.type != null : !str.equals(builder.type)) {
                return false;
            }
            String str2 = this.text;
            if (str2 == null ? builder.text != null : !str2.equals(builder.text)) {
                return false;
            }
            String str3 = this.title;
            if (str3 == null ? builder.title != null : !str3.equals(builder.title)) {
                return false;
            }
            String str4 = this.description;
            if (str4 == null ? builder.description != null : !str4.equals(builder.description)) {
                return false;
            }
            String str5 = this.linkType;
            if (str5 == null ? builder.linkType != null : !str5.equals(builder.linkType)) {
                return false;
            }
            String str6 = this.siteName;
            if (str6 == null ? builder.siteName != null : !str6.equals(builder.siteName)) {
                return false;
            }
            String str7 = this.articleId;
            if (str7 == null ? builder.articleId != null : !str7.equals(builder.articleId)) {
                return false;
            }
            Author author = this.author;
            if (author == null ? builder.author != null : !author.equals(builder.author)) {
                return false;
            }
            Image image = this.image;
            if (image == null ? builder.image != null : !image.equals(builder.image)) {
                return false;
            }
            Map<String, String> map = this.data;
            if (map == null ? builder.data != null : !map.equals(builder.data)) {
                return false;
            }
            String str8 = this.language;
            if (str8 == null ? builder.language != null : !str8.equals(builder.language)) {
                return false;
            }
            String str9 = this.url;
            if (str9 == null ? builder.url != null : !str9.equals(builder.url)) {
                return false;
            }
            String str10 = this.thumbnailUrl;
            if (str10 == null ? builder.thumbnailUrl != null : !str10.equals(builder.thumbnailUrl)) {
                return false;
            }
            String str11 = this.linkUrl;
            if (str11 == null ? builder.linkUrl != null : !str11.equals(builder.linkUrl)) {
                return false;
            }
            String str12 = this.trackingUrl;
            if (str12 == null ? builder.trackingUrl != null : !str12.equals(builder.trackingUrl)) {
                return false;
            }
            String str13 = this.fallbackUrl;
            if (str13 == null ? builder.fallbackUrl != null : !str13.equals(builder.fallbackUrl)) {
                return false;
            }
            String str14 = this.username;
            if (str14 == null ? builder.username != null : !str14.equals(builder.username)) {
                return false;
            }
            String str15 = this.provider;
            if (str15 == null ? builder.provider != null : !str15.equals(builder.provider)) {
                return false;
            }
            String str16 = this.id;
            if (str16 == null ? builder.id != null : !str16.equals(builder.id)) {
                return false;
            }
            String str17 = this.align;
            if (str17 == null ? builder.align != null : !str17.equals(builder.align)) {
                return false;
            }
            Integer num = this.width;
            if (num == null ? builder.width != null : !num.equals(builder.width)) {
                return false;
            }
            Integer num2 = this.height;
            if (num2 == null ? builder.height != null : !num2.equals(builder.height)) {
                return false;
            }
            String str18 = this.previewUrl;
            if (str18 == null ? builder.previewUrl != null : !str18.equals(builder.previewUrl)) {
                return false;
            }
            String str19 = this.attribution;
            if (str19 == null ? builder.attribution != null : !str19.equals(builder.attribution)) {
                return false;
            }
            List<BlockAttachment> list = this.attachments;
            if (list == null ? builder.attachments != null : !list.equals(builder.attachments)) {
                return false;
            }
            List<String> list2 = this.items;
            if (list2 == null ? builder.items != null : !list2.equals(builder.items)) {
                return false;
            }
            Integer num3 = this.rating_index;
            if (num3 == null ? builder.rating_index != null : !num3.equals(builder.rating_index)) {
                return false;
            }
            Integer num4 = this.ratingIndex;
            if (num4 == null ? builder.ratingIndex != null : !num4.equals(builder.ratingIndex)) {
                return false;
            }
            String str20 = this.remark;
            if (str20 == null ? builder.remark != null : !str20.equals(builder.remark)) {
                return false;
            }
            List<ConversationRatingOption.Builder> list3 = this.options;
            if (list3 == null ? builder.options != null : !list3.equals(builder.options)) {
                return false;
            }
            List<Builder> list4 = this.links;
            if (list4 == null ? builder.links != null : !list4.equals(builder.links)) {
                return false;
            }
            String str21 = this.imageUrl;
            if (str21 == null ? builder.imageUrl != null : !str21.equals(builder.imageUrl)) {
                return false;
            }
            Integer num5 = this.imageWidth;
            if (num5 == null ? builder.imageWidth != null : !num5.equals(builder.imageWidth)) {
                return false;
            }
            Integer num6 = this.imageHeight;
            if (num6 == null ? builder.imageHeight != null : !num6.equals(builder.imageHeight)) {
                return false;
            }
            Builder builder2 = this.footerLink;
            Builder builder3 = builder.footerLink;
            if (builder2 != null) {
                return builder2.equals(builder3);
            }
            if (builder3 == null) {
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
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            int i18;
            int i19;
            int i20;
            int i21;
            int i22;
            int i23;
            int i24;
            int i25;
            int i26;
            int i27;
            int i28;
            int i29;
            int i30;
            int i31;
            int i32;
            int i33;
            int i34;
            String str = this.type;
            int i35 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i36 = i * 31;
            String str2 = this.text;
            if (str2 != null) {
                i2 = str2.hashCode();
            } else {
                i2 = 0;
            }
            int i37 = (i36 + i2) * 31;
            String str3 = this.title;
            if (str3 != null) {
                i3 = str3.hashCode();
            } else {
                i3 = 0;
            }
            int i38 = (i37 + i3) * 31;
            String str4 = this.description;
            if (str4 != null) {
                i4 = str4.hashCode();
            } else {
                i4 = 0;
            }
            int i39 = (i38 + i4) * 31;
            String str5 = this.linkType;
            if (str5 != null) {
                i5 = str5.hashCode();
            } else {
                i5 = 0;
            }
            int i40 = (i39 + i5) * 31;
            String str6 = this.siteName;
            if (str6 != null) {
                i6 = str6.hashCode();
            } else {
                i6 = 0;
            }
            int i41 = (i40 + i6) * 31;
            String str7 = this.articleId;
            if (str7 != null) {
                i7 = str7.hashCode();
            } else {
                i7 = 0;
            }
            int i42 = (i41 + i7) * 31;
            Author author = this.author;
            if (author != null) {
                i8 = author.hashCode();
            } else {
                i8 = 0;
            }
            int i43 = (i42 + i8) * 31;
            Image image = this.image;
            if (image != null) {
                i9 = image.hashCode();
            } else {
                i9 = 0;
            }
            int i44 = (i43 + i9) * 31;
            Map<String, String> map = this.data;
            if (map != null) {
                i10 = map.hashCode();
            } else {
                i10 = 0;
            }
            int i45 = (i44 + i10) * 31;
            String str8 = this.language;
            if (str8 != null) {
                i11 = str8.hashCode();
            } else {
                i11 = 0;
            }
            int i46 = (i45 + i11) * 31;
            String str9 = this.url;
            if (str9 != null) {
                i12 = str9.hashCode();
            } else {
                i12 = 0;
            }
            int i47 = (i46 + i12) * 31;
            String str10 = this.thumbnailUrl;
            if (str10 != null) {
                i13 = str10.hashCode();
            } else {
                i13 = 0;
            }
            int i48 = (i47 + i13) * 31;
            String str11 = this.linkUrl;
            if (str11 != null) {
                i14 = str11.hashCode();
            } else {
                i14 = 0;
            }
            int i49 = (i48 + i14) * 31;
            String str12 = this.trackingUrl;
            if (str12 != null) {
                i15 = str12.hashCode();
            } else {
                i15 = 0;
            }
            int i50 = (i49 + i15) * 31;
            String str13 = this.fallbackUrl;
            if (str13 != null) {
                i16 = str13.hashCode();
            } else {
                i16 = 0;
            }
            int i51 = (i50 + i16) * 31;
            String str14 = this.username;
            if (str14 != null) {
                i17 = str14.hashCode();
            } else {
                i17 = 0;
            }
            int i52 = (i51 + i17) * 31;
            String str15 = this.provider;
            if (str15 != null) {
                i18 = str15.hashCode();
            } else {
                i18 = 0;
            }
            int i53 = (i52 + i18) * 31;
            String str16 = this.id;
            if (str16 != null) {
                i19 = str16.hashCode();
            } else {
                i19 = 0;
            }
            int i54 = (i53 + i19) * 31;
            String str17 = this.align;
            if (str17 != null) {
                i20 = str17.hashCode();
            } else {
                i20 = 0;
            }
            int i55 = (i54 + i20) * 31;
            Integer num = this.width;
            if (num != null) {
                i21 = num.hashCode();
            } else {
                i21 = 0;
            }
            int i56 = (i55 + i21) * 31;
            Integer num2 = this.height;
            if (num2 != null) {
                i22 = num2.hashCode();
            } else {
                i22 = 0;
            }
            int i57 = (i56 + i22) * 31;
            String str18 = this.previewUrl;
            if (str18 != null) {
                i23 = str18.hashCode();
            } else {
                i23 = 0;
            }
            int i58 = (i57 + i23) * 31;
            String str19 = this.attribution;
            if (str19 != null) {
                i24 = str19.hashCode();
            } else {
                i24 = 0;
            }
            int i59 = (i58 + i24) * 31;
            List<BlockAttachment> list = this.attachments;
            if (list != null) {
                i25 = list.hashCode();
            } else {
                i25 = 0;
            }
            int i60 = (i59 + i25) * 31;
            List<String> list2 = this.items;
            if (list2 != null) {
                i26 = list2.hashCode();
            } else {
                i26 = 0;
            }
            int i61 = (i60 + i26) * 31;
            Integer num3 = this.rating_index;
            if (num3 != null) {
                i27 = num3.hashCode();
            } else {
                i27 = 0;
            }
            int i62 = (i61 + i27) * 31;
            Integer num4 = this.ratingIndex;
            if (num4 != null) {
                i28 = num4.hashCode();
            } else {
                i28 = 0;
            }
            int i63 = (i62 + i28) * 31;
            String str20 = this.remark;
            if (str20 != null) {
                i29 = str20.hashCode();
            } else {
                i29 = 0;
            }
            int i64 = (i63 + i29) * 31;
            List<ConversationRatingOption.Builder> list3 = this.options;
            if (list3 != null) {
                i30 = list3.hashCode();
            } else {
                i30 = 0;
            }
            int i65 = (i64 + i30) * 31;
            List<Builder> list4 = this.links;
            if (list4 != null) {
                i31 = list4.hashCode();
            } else {
                i31 = 0;
            }
            int i66 = (i65 + i31) * 31;
            Builder builder = this.footerLink;
            if (builder != null) {
                i32 = builder.hashCode();
            } else {
                i32 = 0;
            }
            int i67 = (i66 + i32) * 31;
            String str21 = this.imageUrl;
            if (str21 != null) {
                i33 = str21.hashCode();
            } else {
                i33 = 0;
            }
            int i68 = (i67 + i33) * 31;
            Integer num5 = this.imageWidth;
            if (num5 != null) {
                i34 = num5.hashCode();
            } else {
                i34 = 0;
            }
            int i69 = (i68 + i34) * 31;
            Integer num6 = this.imageHeight;
            if (num6 != null) {
                i35 = num6.hashCode();
            }
            return i69 + i35;
        }

        public Builder withAlign(String str) {
            this.align = str;
            return this;
        }

        public Builder withArticleId(String str) {
            this.articleId = str;
            return this;
        }

        public Builder withAttachments(List<BlockAttachment> list) {
            this.attachments = list;
            return this;
        }

        public Builder withAttribution(String str) {
            this.attribution = str;
            return this;
        }

        public Builder withAuthor(Author author) {
            this.author = author;
            return this;
        }

        public Builder withData(Map<String, String> map) {
            this.data = map;
            return this;
        }

        public Builder withDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder withHeight(int i) {
            this.height = Integer.valueOf(i);
            return this;
        }

        public Builder withImage(Image image) {
            this.image = image;
            return this;
        }

        public Builder withImageHeight(int i) {
            this.imageHeight = Integer.valueOf(i);
            return this;
        }

        public Builder withImageUrl(String str) {
            this.imageUrl = str;
            return this;
        }

        public Builder withImageWidth(int i) {
            this.imageWidth = Integer.valueOf(i);
            return this;
        }

        public Builder withItems(List<String> list) {
            this.items = list;
            return this;
        }

        public Builder withLinkType(String str) {
            this.linkType = str;
            return this;
        }

        public Builder withOptions(List<ConversationRatingOption.Builder> list) {
            this.options = list;
            return this;
        }

        public Builder withPreviewUrl(String str) {
            this.previewUrl = str;
            return this;
        }

        public Builder withRatingIndex(Integer num) {
            this.ratingIndex = num;
            return this;
        }

        public Builder withRemark(String str) {
            this.remark = str;
            return this;
        }

        public Builder withSiteName(String str) {
            this.siteName = str;
            return this;
        }

        public Builder withText(String str) {
            this.text = str;
            return this;
        }

        public Builder withThumbnailUrl(String str) {
            this.thumbnailUrl = str;
            return this;
        }

        public Builder withTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder withType(String str) {
            this.type = str;
            return this;
        }

        public Builder withUri(Uri uri) {
            this.uri = uri;
            return this;
        }

        public Builder withUrl(String str) {
            this.url = str;
            return this;
        }

        public Builder withWidth(int i) {
            this.width = Integer.valueOf(i);
            return this;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Block block = (Block) obj;
        if (this.width != block.width || this.height != block.height || this.ratingIndex != block.ratingIndex) {
            return false;
        }
        List<BlockAttachment> list = this.attachments;
        if (list == null ? block.attachments != null : !list.equals(block.attachments)) {
            return false;
        }
        List<String> list2 = this.items;
        if (list2 == null ? block.items != null : !list2.equals(block.items)) {
            return false;
        }
        Map<String, String> map = this.data;
        if (map == null ? block.data != null : !map.equals(block.data)) {
            return false;
        }
        if (this.type != block.type || this.align != block.align) {
            return false;
        }
        Author author = this.author;
        if (author == null ? block.author != null : !author.equals(block.author)) {
            return false;
        }
        Image image = this.image;
        if (image == null ? block.image != null : !image.equals(block.image)) {
            return false;
        }
        String str = this.text;
        if (str == null ? block.text != null : !str.equals(block.text)) {
            return false;
        }
        String str2 = this.title;
        if (str2 == null ? block.title != null : !str2.equals(block.title)) {
            return false;
        }
        String str3 = this.description;
        if (str3 == null ? block.description != null : !str3.equals(block.description)) {
            return false;
        }
        String str4 = this.linkType;
        if (str4 == null ? block.linkType != null : !str4.equals(block.linkType)) {
            return false;
        }
        String str5 = this.siteName;
        if (str5 == null ? block.siteName != null : !str5.equals(block.siteName)) {
            return false;
        }
        String str6 = this.articleId;
        if (str6 == null ? block.articleId != null : !str6.equals(block.articleId)) {
            return false;
        }
        String str7 = this.language;
        if (str7 == null ? block.language != null : !str7.equals(block.language)) {
            return false;
        }
        String str8 = this.url;
        if (str8 == null ? block.url != null : !str8.equals(block.url)) {
            return false;
        }
        String str9 = this.thumbnailUrl;
        if (str9 == null ? block.thumbnailUrl != null : !str9.equals(block.thumbnailUrl)) {
            return false;
        }
        String str10 = this.previewUrl;
        if (str10 == null ? block.previewUrl != null : !str10.equals(block.previewUrl)) {
            return false;
        }
        String str11 = this.attribution;
        if (str11 == null ? block.attribution != null : !str11.equals(block.attribution)) {
            return false;
        }
        String str12 = this.linkUrl;
        if (str12 == null ? block.linkUrl != null : !str12.equals(block.linkUrl)) {
            return false;
        }
        String str13 = this.trackingUrl;
        if (str13 == null ? block.trackingUrl != null : !str13.equals(block.trackingUrl)) {
            return false;
        }
        String str14 = this.fallbackUrl;
        if (str14 == null ? block.fallbackUrl != null : !str14.equals(block.fallbackUrl)) {
            return false;
        }
        String str15 = this.username;
        if (str15 == null ? block.username != null : !str15.equals(block.username)) {
            return false;
        }
        String str16 = this.provider;
        if (str16 == null ? block.provider != null : !str16.equals(block.provider)) {
            return false;
        }
        String str17 = this.id;
        if (str17 == null ? block.id != null : !str17.equals(block.id)) {
            return false;
        }
        String str18 = this.remark;
        if (str18 == null ? block.remark != null : !str18.equals(block.remark)) {
            return false;
        }
        List<ConversationRatingOption> list3 = this.options;
        if (list3 == null ? block.options != null : !list3.equals(block.options)) {
            return false;
        }
        List<Link> list4 = this.links;
        if (list4 == null ? block.links != null : !list4.equals(block.links)) {
            return false;
        }
        Uri uri = this.uri;
        if (uri == null ? block.uri != null : !uri.equals(block.uri)) {
            return false;
        }
        String str19 = this.imageUrl;
        if (str19 == null ? block.imageUrl != null : !str19.equals(block.imageUrl)) {
            return false;
        }
        if (this.imageWidth != block.imageWidth || this.imageHeight != block.imageHeight) {
            return false;
        }
        Link link = this.footerLink;
        Link link2 = block.footerLink;
        if (link != null) {
            return link.equals(link2);
        }
        if (link2 == null) {
            return true;
        }
        return false;
    }

    public BlockAlignment getAlign() {
        return this.align;
    }

    public String getArticleId() {
        return this.articleId;
    }

    public List<BlockAttachment> getAttachments() {
        return this.attachments;
    }

    public String getAttribution() {
        return this.attribution;
    }

    public Author getAuthor() {
        return this.author;
    }

    public Map<String, String> getData() {
        return this.data;
    }

    public String getDescription() {
        return this.description;
    }

    public String getFallbackUrl() {
        return this.fallbackUrl;
    }

    public Link getFooterLink() {
        return this.footerLink;
    }

    public int getHeight() {
        return this.height;
    }

    public String getId() {
        return this.id;
    }

    public Image getImage() {
        return this.image;
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public int getImageWidth() {
        return this.imageWidth;
    }

    public List<String> getItems() {
        return this.items;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getLinkType() {
        return this.linkType;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public List<Link> getLinks() {
        return this.links;
    }

    public List<ConversationRatingOption> getOptions() {
        return this.options;
    }

    public String getPreviewUrl() {
        return this.previewUrl;
    }

    public String getProvider() {
        return this.provider;
    }

    public int getRatingIndex() {
        return this.ratingIndex;
    }

    public String getRemark() {
        return this.remark;
    }

    public String getSiteName() {
        return this.siteName;
    }

    public String getText() {
        return this.text;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTrackingUrl() {
        return this.trackingUrl;
    }

    public BlockType getType() {
        return this.type;
    }

    public Uri getUri() {
        return this.uri;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUsername() {
        return this.username;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        List<BlockAttachment> list = this.attachments;
        int i30 = 0;
        if (list != null) {
            i = list.hashCode();
        } else {
            i = 0;
        }
        int i31 = i * 31;
        List<String> list2 = this.items;
        if (list2 != null) {
            i2 = list2.hashCode();
        } else {
            i2 = 0;
        }
        int i32 = (i31 + i2) * 31;
        Map<String, String> map = this.data;
        if (map != null) {
            i3 = map.hashCode();
        } else {
            i3 = 0;
        }
        int i33 = (i32 + i3) * 31;
        BlockType blockType = this.type;
        if (blockType != null) {
            i4 = blockType.hashCode();
        } else {
            i4 = 0;
        }
        int i34 = (i33 + i4) * 31;
        BlockAlignment blockAlignment = this.align;
        if (blockAlignment != null) {
            i5 = blockAlignment.hashCode();
        } else {
            i5 = 0;
        }
        int i35 = (i34 + i5) * 31;
        Author author = this.author;
        if (author != null) {
            i6 = author.hashCode();
        } else {
            i6 = 0;
        }
        int i36 = (i35 + i6) * 31;
        Image image = this.image;
        if (image != null) {
            i7 = image.hashCode();
        } else {
            i7 = 0;
        }
        int i37 = (i36 + i7) * 31;
        String str = this.text;
        if (str != null) {
            i8 = str.hashCode();
        } else {
            i8 = 0;
        }
        int i38 = (i37 + i8) * 31;
        String str2 = this.title;
        if (str2 != null) {
            i9 = str2.hashCode();
        } else {
            i9 = 0;
        }
        int i39 = (i38 + i9) * 31;
        String str3 = this.description;
        if (str3 != null) {
            i10 = str3.hashCode();
        } else {
            i10 = 0;
        }
        int i40 = (i39 + i10) * 31;
        String str4 = this.linkType;
        if (str4 != null) {
            i11 = str4.hashCode();
        } else {
            i11 = 0;
        }
        int i41 = (i40 + i11) * 31;
        String str5 = this.siteName;
        if (str5 != null) {
            i12 = str5.hashCode();
        } else {
            i12 = 0;
        }
        int i42 = (i41 + i12) * 31;
        String str6 = this.articleId;
        if (str6 != null) {
            i13 = str6.hashCode();
        } else {
            i13 = 0;
        }
        int i43 = (i42 + i13) * 31;
        String str7 = this.language;
        if (str7 != null) {
            i14 = str7.hashCode();
        } else {
            i14 = 0;
        }
        int i44 = (i43 + i14) * 31;
        String str8 = this.url;
        if (str8 != null) {
            i15 = str8.hashCode();
        } else {
            i15 = 0;
        }
        int i45 = (i44 + i15) * 31;
        String str9 = this.thumbnailUrl;
        if (str9 != null) {
            i16 = str9.hashCode();
        } else {
            i16 = 0;
        }
        int i46 = (i45 + i16) * 31;
        String str10 = this.previewUrl;
        if (str10 != null) {
            i17 = str10.hashCode();
        } else {
            i17 = 0;
        }
        int i47 = (i46 + i17) * 31;
        String str11 = this.attribution;
        if (str11 != null) {
            i18 = str11.hashCode();
        } else {
            i18 = 0;
        }
        int i48 = (i47 + i18) * 31;
        String str12 = this.linkUrl;
        if (str12 != null) {
            i19 = str12.hashCode();
        } else {
            i19 = 0;
        }
        int i49 = (i48 + i19) * 31;
        String str13 = this.trackingUrl;
        if (str13 != null) {
            i20 = str13.hashCode();
        } else {
            i20 = 0;
        }
        int i50 = (i49 + i20) * 31;
        String str14 = this.fallbackUrl;
        if (str14 != null) {
            i21 = str14.hashCode();
        } else {
            i21 = 0;
        }
        int i51 = (i50 + i21) * 31;
        String str15 = this.username;
        if (str15 != null) {
            i22 = str15.hashCode();
        } else {
            i22 = 0;
        }
        int i52 = (i51 + i22) * 31;
        String str16 = this.provider;
        if (str16 != null) {
            i23 = str16.hashCode();
        } else {
            i23 = 0;
        }
        int i53 = (i52 + i23) * 31;
        String str17 = this.id;
        if (str17 != null) {
            i24 = str17.hashCode();
        } else {
            i24 = 0;
        }
        int i54 = (((((((i53 + i24) * 31) + this.width) * 31) + this.height) * 31) + this.ratingIndex) * 31;
        String str18 = this.remark;
        if (str18 != null) {
            i25 = str18.hashCode();
        } else {
            i25 = 0;
        }
        int i55 = (i54 + i25) * 31;
        List<ConversationRatingOption> list3 = this.options;
        if (list3 != null) {
            i26 = list3.hashCode();
        } else {
            i26 = 0;
        }
        int i56 = (i55 + i26) * 31;
        List<Link> list4 = this.links;
        if (list4 != null) {
            i27 = list4.hashCode();
        } else {
            i27 = 0;
        }
        int i57 = (i56 + i27) * 31;
        Link link = this.footerLink;
        if (link != null) {
            i28 = link.hashCode();
        } else {
            i28 = 0;
        }
        int i58 = (i57 + i28) * 31;
        Uri uri = this.uri;
        if (uri != null) {
            i29 = uri.hashCode();
        } else {
            i29 = 0;
        }
        int i59 = (i58 + i29) * 31;
        String str19 = this.imageUrl;
        if (str19 != null) {
            i30 = str19.hashCode();
        }
        return ((((i59 + i30) * 31) + this.imageWidth) * 31) + this.imageHeight;
    }

    public Builder toBuilder() {
        String str;
        Builder builder = new Builder();
        int i = AnonymousClass2.$SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[this.type.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    builder.withType(this.type.getSerializedName()).withAttachments(this.attachments);
                }
            } else {
                Builder withUri = builder.withType(this.type.getSerializedName()).withUrl(this.url).withUri(this.uri);
                String str2 = null;
                if (this.attribution.isEmpty()) {
                    str = null;
                } else {
                    str = this.attribution;
                }
                Builder withAttribution = withUri.withAttribution(str);
                if (!this.previewUrl.isEmpty()) {
                    str2 = this.previewUrl;
                }
                withAttribution.withPreviewUrl(str2).withHeight(this.height).withWidth(this.width);
            }
        } else {
            builder.withText(this.text).withType(this.type.getSerializedName());
        }
        return builder;
    }

    public String toString() {
        return "Block{attachments=" + this.attachments + ", items=" + this.items + ", data=" + this.data + ", type=" + this.type + ", align=" + this.align + ", author=" + this.author + ", image=" + this.image + ", text='" + this.text + "', title='" + this.title + "', description='" + this.description + "', linkType='" + this.linkType + "', siteName='" + this.siteName + "', articleId='" + this.articleId + "', language='" + this.language + "', url='" + this.url + "', thumbnailUrl='" + this.thumbnailUrl + "', previewUrl='" + this.previewUrl + "', attribution='" + this.attribution + "', linkUrl='" + this.linkUrl + "', trackingUrl='" + this.trackingUrl + "', fallbackUrl='" + this.fallbackUrl + "', username='" + this.username + "', provider='" + this.provider + "', id='" + this.id + "', width=" + this.width + ", height=" + this.height + ", ratingIndex=" + this.ratingIndex + ", remark='" + this.remark + "', options=" + this.options + ", links=" + this.links + ", footerLink=" + this.footerLink + ", imageUrl=" + this.imageUrl + ", imageWidth=" + this.imageWidth + ", imageHeight=" + this.imageHeight + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int ordinal;
        parcel.writeTypedList(this.attachments);
        parcel.writeStringList(this.items);
        parcel.writeInt(this.data.size());
        for (Map.Entry<String, String> entry : this.data.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
        BlockType blockType = this.type;
        int i2 = -1;
        if (blockType == null) {
            ordinal = -1;
        } else {
            ordinal = blockType.ordinal();
        }
        parcel.writeInt(ordinal);
        BlockAlignment blockAlignment = this.align;
        if (blockAlignment != null) {
            i2 = blockAlignment.ordinal();
        }
        parcel.writeInt(i2);
        parcel.writeParcelable(this.author, i);
        parcel.writeParcelable(this.image, i);
        parcel.writeString(this.text);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeString(this.linkType);
        parcel.writeString(this.siteName);
        parcel.writeString(this.articleId);
        parcel.writeString(this.language);
        parcel.writeString(this.url);
        parcel.writeString(this.thumbnailUrl);
        parcel.writeString(this.linkUrl);
        parcel.writeString(this.trackingUrl);
        parcel.writeString(this.fallbackUrl);
        parcel.writeString(this.username);
        parcel.writeString(this.provider);
        parcel.writeString(this.previewUrl);
        parcel.writeString(this.attribution);
        parcel.writeString(this.id);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.ratingIndex);
        parcel.writeString(this.remark);
        parcel.writeTypedList(this.options);
        parcel.writeTypedList(this.links);
        parcel.writeParcelable(this.footerLink, i);
        parcel.writeParcelable(this.uri, i);
        parcel.writeString(this.imageUrl);
        parcel.writeInt(this.imageWidth);
        parcel.writeInt(this.imageHeight);
    }

    public Block() {
        this(new Builder());
    }

    private Block(Builder builder) {
        this.type = BlockType.typeValueOf(builder.type);
        String str = builder.text;
        this.text = str == null ? "" : str;
        String str2 = builder.title;
        this.title = str2 == null ? "" : str2;
        String str3 = builder.description;
        this.description = str3 == null ? "" : str3;
        String str4 = builder.linkType;
        this.linkType = str4 == null ? "" : str4;
        String str5 = builder.siteName;
        this.siteName = str5 == null ? "" : str5;
        String str6 = builder.articleId;
        this.articleId = str6 == null ? "" : str6;
        Author author = builder.author;
        this.author = author == null ? new Author() : author;
        Image image = builder.image;
        this.image = image == null ? new Image() : image;
        Map<String, String> map = builder.data;
        this.data = map == null ? Collections.emptyMap() : map;
        String str7 = builder.language;
        this.language = str7 == null ? "" : str7;
        String str8 = builder.url;
        this.url = str8 == null ? "" : str8;
        String str9 = builder.thumbnailUrl;
        this.thumbnailUrl = str9 == null ? "" : str9;
        String str10 = builder.linkUrl;
        this.linkUrl = str10 == null ? "" : str10;
        String str11 = builder.trackingUrl;
        this.trackingUrl = str11 == null ? "" : str11;
        String str12 = builder.fallbackUrl;
        this.fallbackUrl = str12 == null ? "" : str12;
        String str13 = builder.username;
        this.username = str13 == null ? "" : str13;
        String str14 = builder.provider;
        this.provider = str14 == null ? "" : str14;
        String str15 = builder.id;
        this.id = str15 == null ? "" : str15;
        this.align = BlockAlignment.alignValueOf(builder.align);
        Integer num = builder.width;
        this.width = num == null ? 0 : num.intValue();
        Integer num2 = builder.height;
        this.height = num2 == null ? 0 : num2.intValue();
        String str16 = builder.previewUrl;
        this.previewUrl = str16 == null ? "" : str16;
        String str17 = builder.attribution;
        this.attribution = str17 == null ? "" : str17;
        Uri uri = builder.uri;
        this.uri = uri == null ? Uri.EMPTY : uri;
        String str18 = builder.imageUrl;
        this.imageUrl = str18 == null ? "" : str18;
        Integer num3 = builder.imageWidth;
        this.imageWidth = num3 == null ? 0 : num3.intValue();
        Integer num4 = builder.imageHeight;
        this.imageHeight = num4 != null ? num4.intValue() : 0;
        this.attachments = new ArrayList();
        List<BlockAttachment> list = builder.attachments;
        if (list != null) {
            for (BlockAttachment blockAttachment : list) {
                if (blockAttachment != null) {
                    this.attachments.add(blockAttachment);
                }
            }
        }
        this.items = new ArrayList();
        List<String> list2 = builder.items;
        if (list2 != null) {
            for (String str19 : list2) {
                if (str19 != null) {
                    this.items.add(str19);
                }
            }
        }
        Integer num5 = builder.ratingIndex;
        if (num5 != null) {
            this.ratingIndex = num5.intValue();
        } else {
            Integer num6 = builder.rating_index;
            if (num6 != null) {
                this.ratingIndex = num6.intValue();
            } else {
                this.ratingIndex = -1;
            }
        }
        String str20 = builder.remark;
        this.remark = str20 != null ? str20 : "";
        this.options = new ArrayList();
        List<ConversationRatingOption.Builder> list3 = builder.options;
        if (list3 != null) {
            for (ConversationRatingOption.Builder builder2 : list3) {
                if (builder2 != null) {
                    this.options.add(builder2.build());
                }
            }
        }
        this.links = new ArrayList();
        List<Builder> list4 = builder.links;
        if (list4 != null) {
            for (Builder builder3 : list4) {
                if (builder3 != null) {
                    this.links.add(Link.fromBlock(builder3.build()));
                }
            }
        }
        Builder builder4 = builder.footerLink;
        this.footerLink = builder4 == null ? new Link() : Link.fromBlock(builder4.build());
    }

    public Block(Parcel parcel) {
        this.attachments = parcel.createTypedArrayList(BlockAttachment.CREATOR);
        this.items = parcel.createStringArrayList();
        int readInt = parcel.readInt();
        this.data = new HashMap(readInt);
        for (int i = 0; i < readInt; i++) {
            this.data.put(parcel.readString(), parcel.readString());
        }
        int readInt2 = parcel.readInt();
        this.type = readInt2 == -1 ? null : BlockType.values()[readInt2];
        int readInt3 = parcel.readInt();
        this.align = readInt3 != -1 ? BlockAlignment.values()[readInt3] : null;
        this.author = (Author) parcel.readParcelable(Author.class.getClassLoader());
        this.image = (Image) parcel.readParcelable(Image.class.getClassLoader());
        this.text = parcel.readString();
        this.title = parcel.readString();
        this.description = parcel.readString();
        this.linkType = parcel.readString();
        this.siteName = parcel.readString();
        this.articleId = parcel.readString();
        this.language = parcel.readString();
        this.url = parcel.readString();
        this.thumbnailUrl = parcel.readString();
        this.linkUrl = parcel.readString();
        this.trackingUrl = parcel.readString();
        this.fallbackUrl = parcel.readString();
        this.username = parcel.readString();
        this.provider = parcel.readString();
        this.previewUrl = parcel.readString();
        this.attribution = parcel.readString();
        this.id = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.ratingIndex = parcel.readInt();
        this.remark = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.options = arrayList;
        parcel.readList(arrayList, ConversationRatingOption.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.links = arrayList2;
        parcel.readList(arrayList2, Link.class.getClassLoader());
        this.footerLink = (Link) parcel.readParcelable(Link.class.getClassLoader());
        this.uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.imageUrl = parcel.readString();
        this.imageWidth = parcel.readInt();
        this.imageHeight = parcel.readInt();
    }
}
