package com.snaptube.dataadapter.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
/* loaded from: classes3.dex */
public class Account {
    private Thumbnail avatar;
    @Deprecated
    private List<NavigationEndpoint> libraryEndpoints;
    private String nickname;
    @Deprecated
    private PagedList<Playlist> playlists;
    private String username;

    /* loaded from: classes3.dex */
    public static class AccountBuilder {
        private Thumbnail avatar;
        private ArrayList<NavigationEndpoint> libraryEndpoints;
        private String nickname;
        private PagedList<Playlist> playlists;
        private String username;

        public AccountBuilder avatar(Thumbnail thumbnail) {
            this.avatar = thumbnail;
            return this;
        }

        public Account build() {
            int size;
            List emptyList;
            ArrayList<NavigationEndpoint> arrayList = this.libraryEndpoints;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            if (size != 0) {
                if (size != 1) {
                    emptyList = Collections.unmodifiableList(new ArrayList(this.libraryEndpoints));
                } else {
                    emptyList = Collections.singletonList(this.libraryEndpoints.get(0));
                }
            } else {
                emptyList = Collections.emptyList();
            }
            return new Account(this.username, this.nickname, this.avatar, this.playlists, emptyList);
        }

        @Deprecated
        public AccountBuilder clearLibraryEndpoints() {
            ArrayList<NavigationEndpoint> arrayList = this.libraryEndpoints;
            if (arrayList != null) {
                arrayList.clear();
            }
            return this;
        }

        @Deprecated
        public AccountBuilder libraryEndpoint(NavigationEndpoint navigationEndpoint) {
            if (this.libraryEndpoints == null) {
                this.libraryEndpoints = new ArrayList<>();
            }
            this.libraryEndpoints.add(navigationEndpoint);
            return this;
        }

        @Deprecated
        public AccountBuilder libraryEndpoints(Collection<? extends NavigationEndpoint> collection) {
            if (collection != null) {
                if (this.libraryEndpoints == null) {
                    this.libraryEndpoints = new ArrayList<>();
                }
                this.libraryEndpoints.addAll(collection);
                return this;
            }
            throw new NullPointerException("libraryEndpoints cannot be null");
        }

        public AccountBuilder nickname(String str) {
            this.nickname = str;
            return this;
        }

        @Deprecated
        public AccountBuilder playlists(PagedList<Playlist> pagedList) {
            this.playlists = pagedList;
            return this;
        }

        public String toString() {
            String str = this.username;
            String str2 = this.nickname;
            Thumbnail thumbnail = this.avatar;
            PagedList<Playlist> pagedList = this.playlists;
            ArrayList<NavigationEndpoint> arrayList = this.libraryEndpoints;
            return "Account.AccountBuilder(username=" + str + ", nickname=" + str2 + ", avatar=" + thumbnail + ", playlists=" + pagedList + ", libraryEndpoints=" + arrayList + ")";
        }

        public AccountBuilder username(String str) {
            this.username = str;
            return this;
        }
    }

    public Account(String str, String str2, Thumbnail thumbnail, PagedList<Playlist> pagedList, List<NavigationEndpoint> list) {
        this.username = str;
        this.nickname = str2;
        this.avatar = thumbnail;
        this.playlists = pagedList;
        this.libraryEndpoints = list;
    }

    public static AccountBuilder builder() {
        return new AccountBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Account;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Account)) {
            return false;
        }
        Account account = (Account) obj;
        if (!account.canEqual(this)) {
            return false;
        }
        String username = getUsername();
        String username2 = account.getUsername();
        if (username != null ? !username.equals(username2) : username2 != null) {
            return false;
        }
        String nickname = getNickname();
        String nickname2 = account.getNickname();
        if (nickname != null ? !nickname.equals(nickname2) : nickname2 != null) {
            return false;
        }
        Thumbnail avatar = getAvatar();
        Thumbnail avatar2 = account.getAvatar();
        if (avatar != null ? !avatar.equals(avatar2) : avatar2 != null) {
            return false;
        }
        PagedList<Playlist> playlists = getPlaylists();
        PagedList<Playlist> playlists2 = account.getPlaylists();
        if (playlists != null ? !playlists.equals(playlists2) : playlists2 != null) {
            return false;
        }
        List<NavigationEndpoint> libraryEndpoints = getLibraryEndpoints();
        List<NavigationEndpoint> libraryEndpoints2 = account.getLibraryEndpoints();
        if (libraryEndpoints != null ? libraryEndpoints.equals(libraryEndpoints2) : libraryEndpoints2 == null) {
            return true;
        }
        return false;
    }

    public Thumbnail getAvatar() {
        return this.avatar;
    }

    @Deprecated
    public List<NavigationEndpoint> getLibraryEndpoints() {
        return this.libraryEndpoints;
    }

    public String getNickname() {
        return this.nickname;
    }

    @Deprecated
    public PagedList<Playlist> getPlaylists() {
        return this.playlists;
    }

    public String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String username = getUsername();
        int i = 43;
        if (username == null) {
            hashCode = 43;
        } else {
            hashCode = username.hashCode();
        }
        String nickname = getNickname();
        int i2 = (hashCode + 59) * 59;
        if (nickname == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = nickname.hashCode();
        }
        int i3 = i2 + hashCode2;
        Thumbnail avatar = getAvatar();
        int i4 = i3 * 59;
        if (avatar == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = avatar.hashCode();
        }
        int i5 = i4 + hashCode3;
        PagedList<Playlist> playlists = getPlaylists();
        int i6 = i5 * 59;
        if (playlists == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = playlists.hashCode();
        }
        int i7 = i6 + hashCode4;
        List<NavigationEndpoint> libraryEndpoints = getLibraryEndpoints();
        int i8 = i7 * 59;
        if (libraryEndpoints != null) {
            i = libraryEndpoints.hashCode();
        }
        return i8 + i;
    }

    public boolean isValid() {
        String str = this.username;
        if (str != null && !str.trim().isEmpty()) {
            return true;
        }
        return false;
    }

    public void setAvatar(Thumbnail thumbnail) {
        this.avatar = thumbnail;
    }

    @Deprecated
    public void setLibraryEndpoints(List<NavigationEndpoint> list) {
        this.libraryEndpoints = list;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    @Deprecated
    public void setPlaylists(PagedList<Playlist> pagedList) {
        this.playlists = pagedList;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public String toString() {
        String username = getUsername();
        String nickname = getNickname();
        Thumbnail avatar = getAvatar();
        PagedList<Playlist> playlists = getPlaylists();
        List<NavigationEndpoint> libraryEndpoints = getLibraryEndpoints();
        return "Account(username=" + username + ", nickname=" + nickname + ", avatar=" + avatar + ", playlists=" + playlists + ", libraryEndpoints=" + libraryEndpoints + ")";
    }
}
