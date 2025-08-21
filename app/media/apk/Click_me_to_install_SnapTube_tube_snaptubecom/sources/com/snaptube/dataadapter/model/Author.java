package com.snaptube.dataadapter.model;

import java.util.List;
import javax.annotation.Nullable;
/* loaded from: classes3.dex */
public class Author {
    @Nullable
    private List<Thumbnail> avatar;
    @Nullable
    private List<Thumbnail> banner;
    private String name;
    @Nullable
    private NavigationEndpoint navigationEndpoint;
    @Nullable
    private SubscribeButton subscribeButton;
    boolean subscribed;
    private long totalSubscribers;
    @Nullable
    private String totalSubscribersText;

    /* loaded from: classes3.dex */
    public static class AuthorBuilder {
        private List<Thumbnail> avatar;
        private List<Thumbnail> banner;
        private String name;
        private NavigationEndpoint navigationEndpoint;
        private SubscribeButton subscribeButton;
        private boolean subscribed;
        private long totalSubscribers;
        private String totalSubscribersText;

        public AuthorBuilder avatar(@Nullable List<Thumbnail> list) {
            this.avatar = list;
            return this;
        }

        public AuthorBuilder banner(@Nullable List<Thumbnail> list) {
            this.banner = list;
            return this;
        }

        public Author build() {
            return new Author(this.name, this.avatar, this.banner, this.totalSubscribers, this.totalSubscribersText, this.subscribed, this.subscribeButton, this.navigationEndpoint);
        }

        public AuthorBuilder name(String str) {
            this.name = str;
            return this;
        }

        public AuthorBuilder navigationEndpoint(@Nullable NavigationEndpoint navigationEndpoint) {
            this.navigationEndpoint = navigationEndpoint;
            return this;
        }

        public AuthorBuilder subscribeButton(@Nullable SubscribeButton subscribeButton) {
            this.subscribeButton = subscribeButton;
            return this;
        }

        public AuthorBuilder subscribed(boolean z) {
            this.subscribed = z;
            return this;
        }

        public String toString() {
            String str = this.name;
            List<Thumbnail> list = this.avatar;
            List<Thumbnail> list2 = this.banner;
            long j = this.totalSubscribers;
            String str2 = this.totalSubscribersText;
            boolean z = this.subscribed;
            SubscribeButton subscribeButton = this.subscribeButton;
            NavigationEndpoint navigationEndpoint = this.navigationEndpoint;
            return "Author.AuthorBuilder(name=" + str + ", avatar=" + list + ", banner=" + list2 + ", totalSubscribers=" + j + ", totalSubscribersText=" + str2 + ", subscribed=" + z + ", subscribeButton=" + subscribeButton + ", navigationEndpoint=" + navigationEndpoint + ")";
        }

        public AuthorBuilder totalSubscribers(long j) {
            this.totalSubscribers = j;
            return this;
        }

        public AuthorBuilder totalSubscribersText(@Nullable String str) {
            this.totalSubscribersText = str;
            return this;
        }
    }

    public Author(String str, @Nullable List<Thumbnail> list, @Nullable List<Thumbnail> list2, long j, @Nullable String str2, boolean z, @Nullable SubscribeButton subscribeButton, @Nullable NavigationEndpoint navigationEndpoint) {
        this.name = str;
        this.avatar = list;
        this.banner = list2;
        this.totalSubscribers = j;
        this.totalSubscribersText = str2;
        this.subscribed = z;
        this.subscribeButton = subscribeButton;
        this.navigationEndpoint = navigationEndpoint;
    }

    public static AuthorBuilder builder() {
        return new AuthorBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Author;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Author)) {
            return false;
        }
        Author author = (Author) obj;
        if (!author.canEqual(this) || getTotalSubscribers() != author.getTotalSubscribers() || isSubscribed() != author.isSubscribed()) {
            return false;
        }
        String name = getName();
        String name2 = author.getName();
        if (name != null ? !name.equals(name2) : name2 != null) {
            return false;
        }
        List<Thumbnail> avatar = getAvatar();
        List<Thumbnail> avatar2 = author.getAvatar();
        if (avatar != null ? !avatar.equals(avatar2) : avatar2 != null) {
            return false;
        }
        List<Thumbnail> banner = getBanner();
        List<Thumbnail> banner2 = author.getBanner();
        if (banner != null ? !banner.equals(banner2) : banner2 != null) {
            return false;
        }
        String totalSubscribersText = getTotalSubscribersText();
        String totalSubscribersText2 = author.getTotalSubscribersText();
        if (totalSubscribersText != null ? !totalSubscribersText.equals(totalSubscribersText2) : totalSubscribersText2 != null) {
            return false;
        }
        SubscribeButton subscribeButton = getSubscribeButton();
        SubscribeButton subscribeButton2 = author.getSubscribeButton();
        if (subscribeButton != null ? !subscribeButton.equals(subscribeButton2) : subscribeButton2 != null) {
            return false;
        }
        NavigationEndpoint navigationEndpoint = getNavigationEndpoint();
        NavigationEndpoint navigationEndpoint2 = author.getNavigationEndpoint();
        if (navigationEndpoint != null ? navigationEndpoint.equals(navigationEndpoint2) : navigationEndpoint2 == null) {
            return true;
        }
        return false;
    }

    @Nullable
    public List<Thumbnail> getAvatar() {
        return this.avatar;
    }

    @Nullable
    public List<Thumbnail> getBanner() {
        return this.banner;
    }

    public String getName() {
        return this.name;
    }

    @Nullable
    public NavigationEndpoint getNavigationEndpoint() {
        return this.navigationEndpoint;
    }

    @Nullable
    public SubscribeButton getSubscribeButton() {
        return this.subscribeButton;
    }

    public long getTotalSubscribers() {
        return this.totalSubscribers;
    }

    @Nullable
    public String getTotalSubscribersText() {
        return this.totalSubscribersText;
    }

    public int hashCode() {
        int i;
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        long totalSubscribers = getTotalSubscribers();
        int i2 = (((int) (totalSubscribers ^ (totalSubscribers >>> 32))) + 59) * 59;
        if (isSubscribed()) {
            i = 79;
        } else {
            i = 97;
        }
        int i3 = i2 + i;
        String name = getName();
        int i4 = i3 * 59;
        int i5 = 43;
        if (name == null) {
            hashCode = 43;
        } else {
            hashCode = name.hashCode();
        }
        int i6 = i4 + hashCode;
        List<Thumbnail> avatar = getAvatar();
        int i7 = i6 * 59;
        if (avatar == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = avatar.hashCode();
        }
        int i8 = i7 + hashCode2;
        List<Thumbnail> banner = getBanner();
        int i9 = i8 * 59;
        if (banner == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = banner.hashCode();
        }
        int i10 = i9 + hashCode3;
        String totalSubscribersText = getTotalSubscribersText();
        int i11 = i10 * 59;
        if (totalSubscribersText == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = totalSubscribersText.hashCode();
        }
        int i12 = i11 + hashCode4;
        SubscribeButton subscribeButton = getSubscribeButton();
        int i13 = i12 * 59;
        if (subscribeButton == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = subscribeButton.hashCode();
        }
        int i14 = i13 + hashCode5;
        NavigationEndpoint navigationEndpoint = getNavigationEndpoint();
        int i15 = i14 * 59;
        if (navigationEndpoint != null) {
            i5 = navigationEndpoint.hashCode();
        }
        return i15 + i5;
    }

    public boolean isSubscribed() {
        return this.subscribed;
    }

    public void setAvatar(@Nullable List<Thumbnail> list) {
        this.avatar = list;
    }

    public void setBanner(@Nullable List<Thumbnail> list) {
        this.banner = list;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNavigationEndpoint(@Nullable NavigationEndpoint navigationEndpoint) {
        this.navigationEndpoint = navigationEndpoint;
    }

    public void setSubscribeButton(@Nullable SubscribeButton subscribeButton) {
        this.subscribeButton = subscribeButton;
    }

    public void setSubscribed(boolean z) {
        this.subscribed = z;
    }

    public void setTotalSubscribers(long j) {
        this.totalSubscribers = j;
    }

    public void setTotalSubscribersText(@Nullable String str) {
        this.totalSubscribersText = str;
    }

    public String toString() {
        String name = getName();
        List<Thumbnail> avatar = getAvatar();
        List<Thumbnail> banner = getBanner();
        long totalSubscribers = getTotalSubscribers();
        String totalSubscribersText = getTotalSubscribersText();
        boolean isSubscribed = isSubscribed();
        SubscribeButton subscribeButton = getSubscribeButton();
        NavigationEndpoint navigationEndpoint = getNavigationEndpoint();
        return "Author(name=" + name + ", avatar=" + avatar + ", banner=" + banner + ", totalSubscribers=" + totalSubscribers + ", totalSubscribersText=" + totalSubscribersText + ", subscribed=" + isSubscribed + ", subscribeButton=" + subscribeButton + ", navigationEndpoint=" + navigationEndpoint + ")";
    }
}
