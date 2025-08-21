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
public final class RichHeader implements Externalizable, dr4, vu6 {
    static final RichHeader DEFAULT_INSTANCE = new RichHeader();
    private static final HashMap<String, Integer> __fieldMap;
    private Picture avatar;
    private SubscribeButton subscribeButton;
    private String subtitle;
    private String title;
    private String url;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("title", 1);
        hashMap.put("url", 2);
        hashMap.put("subtitle", 3);
        hashMap.put("avatar", 4);
        hashMap.put("subscribeButton", 5);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static RichHeader getDefaultInstance() {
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
        if (obj == null || RichHeader.class != obj.getClass()) {
            return false;
        }
        RichHeader richHeader = (RichHeader) obj;
        if (a(this.title, richHeader.title) && a(this.url, richHeader.url) && a(this.subtitle, richHeader.subtitle) && a(this.avatar, richHeader.avatar) && a(this.subscribeButton, richHeader.subscribeButton)) {
            return true;
        }
        return false;
    }

    public Picture getAvatar() {
        return this.avatar;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        return "subscribeButton";
                    }
                    return "avatar";
                }
                return "subtitle";
            }
            return "url";
        }
        return "title";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public SubscribeButton getSubscribeButton() {
        return this.subscribeButton;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.url, this.subtitle, this.avatar, this.subscribeButton});
    }

    @Override // o.vu6
    public boolean isInitialized(RichHeader richHeader) {
        return true;
    }

    public String messageFullName() {
        return RichHeader.class.getName();
    }

    public String messageName() {
        return RichHeader.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAvatar(Picture picture) {
        this.avatar = picture;
    }

    public void setSubscribeButton(SubscribeButton subscribeButton) {
        this.subscribeButton = subscribeButton;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "RichHeader{title=" + this.title + ", url=" + this.url + ", subtitle=" + this.subtitle + ", avatar=" + this.avatar + ", subscribeButton=" + this.subscribeButton + '}';
    }

    public Class<RichHeader> typeClass() {
        return RichHeader.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, RichHeader richHeader) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                richHeader.title = pm3Var.readString();
            } else if (b == 2) {
                richHeader.url = pm3Var.readString();
            } else if (b == 3) {
                richHeader.subtitle = pm3Var.readString();
            } else if (b == 4) {
                richHeader.avatar = (Picture) pm3Var.c(richHeader.avatar, Picture.getSchema());
            } else if (b != 5) {
                pm3Var.a(b, this);
            } else {
                richHeader.subscribeButton = (SubscribeButton) pm3Var.c(richHeader.subscribeButton, SubscribeButton.getSchema());
            }
        }
    }

    @Override // o.vu6
    public RichHeader newMessage() {
        return new RichHeader();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, RichHeader richHeader) throws IOException {
        String str = richHeader.title;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = richHeader.url;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        String str3 = richHeader.subtitle;
        if (str3 != null) {
            xj5Var.h(3, str3, false);
        }
        Picture picture = richHeader.avatar;
        if (picture != null) {
            xj5Var.d(4, picture, Picture.getSchema(), false);
        }
        SubscribeButton subscribeButton = richHeader.subscribeButton;
        if (subscribeButton != null) {
            xj5Var.d(5, subscribeButton, SubscribeButton.getSchema(), false);
        }
    }
}
