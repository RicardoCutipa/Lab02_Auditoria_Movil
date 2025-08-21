package com.wandoujia.em.common.proto;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;
import java.util.HashMap;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class Channel implements Externalizable, dr4, vu6 {
    static final Channel DEFAULT_INSTANCE = new Channel();
    private static final HashMap<String, Integer> __fieldMap;
    private String author;
    private String channelId;
    private Picture picture;
    private SubscribeButton subscribeButton;
    private Integer subscribeCount;
    private String subscriberCountText;
    private String title;
    private String url;
    private Integer videoCount;
    private String videoCountText;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("title", 1);
        hashMap.put("subscribeCount", 2);
        hashMap.put("author", 3);
        hashMap.put("picture", 4);
        hashMap.put("channelId", 5);
        hashMap.put("videoCount", 6);
        hashMap.put("videoCountText", 7);
        hashMap.put("subscriberCountText", 8);
        hashMap.put("subscribeButton", 9);
        hashMap.put("url", 10);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Channel getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static vu6 getSchema() {
        return DEFAULT_INSTANCE;
    }

    @Override // o.dr4
    public vu6 cachedSchema() {
        return DEFAULT_INSTANCE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Channel.class != obj.getClass()) {
            return false;
        }
        Channel channel = (Channel) obj;
        if (a(this.title, channel.title) && a(this.subscribeCount, channel.subscribeCount) && a(this.author, channel.author) && a(this.picture, channel.picture) && a(this.channelId, channel.channelId) && a(this.videoCount, channel.videoCount) && a(this.videoCountText, channel.videoCountText) && a(this.subscriberCountText, channel.subscriberCountText) && a(this.subscribeButton, channel.subscribeButton) && a(this.url, channel.url)) {
            return true;
        }
        return false;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "title";
            case 2:
                return "subscribeCount";
            case 3:
                return "author";
            case 4:
                return "picture";
            case 5:
                return "channelId";
            case 6:
                return "videoCount";
            case 7:
                return "videoCountText";
            case 8:
                return "subscriberCountText";
            case 9:
                return "subscribeButton";
            case 10:
                return "url";
            default:
                return null;
        }
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public Picture getPicture() {
        return this.picture;
    }

    public SubscribeButton getSubscribeButton() {
        return this.subscribeButton;
    }

    public Integer getSubscribeCount() {
        return this.subscribeCount;
    }

    public String getSubscriberCountText() {
        return this.subscriberCountText;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public Integer getVideoCount() {
        return this.videoCount;
    }

    public String getVideoCountText() {
        return this.videoCountText;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.subscribeCount, this.author, this.picture, this.channelId, this.videoCount, this.videoCountText, this.subscriberCountText, this.subscribeButton, this.url});
    }

    @Override // o.vu6
    public boolean isInitialized(Channel channel) {
        return true;
    }

    public String messageFullName() {
        return Channel.class.getName();
    }

    public String messageName() {
        return Channel.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setChannelId(String str) {
        this.channelId = str;
    }

    public void setPicture(Picture picture) {
        this.picture = picture;
    }

    public void setSubscribeButton(SubscribeButton subscribeButton) {
        this.subscribeButton = subscribeButton;
    }

    public void setSubscribeCount(Integer num) {
        this.subscribeCount = num;
    }

    public void setSubscriberCountText(String str) {
        this.subscriberCountText = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVideoCount(Integer num) {
        this.videoCount = num;
    }

    public void setVideoCountText(String str) {
        this.videoCountText = str;
    }

    public String toString() {
        return "Channel{title=" + this.title + ", subscribeCount=" + this.subscribeCount + ", author=" + this.author + ", picture=" + this.picture + ", channelId=" + this.channelId + ", videoCount=" + this.videoCount + ", videoCountText=" + this.videoCountText + ", subscriberCountText=" + this.subscriberCountText + ", subscribeButton=" + this.subscribeButton + ", url=" + this.url + '}';
    }

    public Class<Channel> typeClass() {
        return Channel.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Channel channel) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    channel.title = pm3Var.readString();
                    break;
                case 2:
                    channel.subscribeCount = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 3:
                    channel.author = pm3Var.readString();
                    break;
                case 4:
                    channel.picture = (Picture) pm3Var.c(channel.picture, Picture.getSchema());
                    break;
                case 5:
                    channel.channelId = pm3Var.readString();
                    break;
                case 6:
                    channel.videoCount = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 7:
                    channel.videoCountText = pm3Var.readString();
                    break;
                case 8:
                    channel.subscriberCountText = pm3Var.readString();
                    break;
                case 9:
                    channel.subscribeButton = (SubscribeButton) pm3Var.c(channel.subscribeButton, SubscribeButton.getSchema());
                    break;
                case 10:
                    channel.url = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public Channel newMessage() {
        return new Channel();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Channel channel) throws IOException {
        String str = channel.title;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        Integer num = channel.subscribeCount;
        if (num != null) {
            xj5Var.f(2, num.intValue(), false);
        }
        String str2 = channel.author;
        if (str2 != null) {
            xj5Var.h(3, str2, false);
        }
        Picture picture = channel.picture;
        if (picture != null) {
            xj5Var.d(4, picture, Picture.getSchema(), false);
        }
        String str3 = channel.channelId;
        if (str3 != null) {
            xj5Var.h(5, str3, false);
        }
        Integer num2 = channel.videoCount;
        if (num2 != null) {
            xj5Var.f(6, num2.intValue(), false);
        }
        String str4 = channel.videoCountText;
        if (str4 != null) {
            xj5Var.h(7, str4, false);
        }
        String str5 = channel.subscriberCountText;
        if (str5 != null) {
            xj5Var.h(8, str5, false);
        }
        SubscribeButton subscribeButton = channel.subscribeButton;
        if (subscribeButton != null) {
            xj5Var.d(9, subscribeButton, SubscribeButton.getSchema(), false);
        }
        String str6 = channel.url;
        if (str6 != null) {
            xj5Var.h(10, str6, false);
        }
    }
}
