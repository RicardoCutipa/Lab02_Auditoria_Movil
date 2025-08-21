package com.snaptube.dataadapter.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
/* loaded from: classes3.dex */
public class UserPlaylist {
    private List<NavigationEndpoint> libraryEndpoints;
    private PagedList<Playlist> playlists;

    /* loaded from: classes3.dex */
    public static class UserPlaylistBuilder {
        private ArrayList<NavigationEndpoint> libraryEndpoints;
        private PagedList<Playlist> playlists;

        public UserPlaylist build() {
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
            return new UserPlaylist(this.playlists, emptyList);
        }

        public UserPlaylistBuilder clearLibraryEndpoints() {
            ArrayList<NavigationEndpoint> arrayList = this.libraryEndpoints;
            if (arrayList != null) {
                arrayList.clear();
            }
            return this;
        }

        public UserPlaylistBuilder libraryEndpoint(NavigationEndpoint navigationEndpoint) {
            if (this.libraryEndpoints == null) {
                this.libraryEndpoints = new ArrayList<>();
            }
            this.libraryEndpoints.add(navigationEndpoint);
            return this;
        }

        public UserPlaylistBuilder libraryEndpoints(Collection<? extends NavigationEndpoint> collection) {
            if (collection != null) {
                if (this.libraryEndpoints == null) {
                    this.libraryEndpoints = new ArrayList<>();
                }
                this.libraryEndpoints.addAll(collection);
                return this;
            }
            throw new NullPointerException("libraryEndpoints cannot be null");
        }

        public UserPlaylistBuilder playlists(PagedList<Playlist> pagedList) {
            this.playlists = pagedList;
            return this;
        }

        public String toString() {
            PagedList<Playlist> pagedList = this.playlists;
            ArrayList<NavigationEndpoint> arrayList = this.libraryEndpoints;
            return "UserPlaylist.UserPlaylistBuilder(playlists=" + pagedList + ", libraryEndpoints=" + arrayList + ")";
        }
    }

    public UserPlaylist(PagedList<Playlist> pagedList, List<NavigationEndpoint> list) {
        this.playlists = pagedList;
        this.libraryEndpoints = list;
    }

    public static UserPlaylistBuilder builder() {
        return new UserPlaylistBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof UserPlaylist;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserPlaylist)) {
            return false;
        }
        UserPlaylist userPlaylist = (UserPlaylist) obj;
        if (!userPlaylist.canEqual(this)) {
            return false;
        }
        PagedList<Playlist> playlists = getPlaylists();
        PagedList<Playlist> playlists2 = userPlaylist.getPlaylists();
        if (playlists != null ? !playlists.equals(playlists2) : playlists2 != null) {
            return false;
        }
        List<NavigationEndpoint> libraryEndpoints = getLibraryEndpoints();
        List<NavigationEndpoint> libraryEndpoints2 = userPlaylist.getLibraryEndpoints();
        if (libraryEndpoints != null ? libraryEndpoints.equals(libraryEndpoints2) : libraryEndpoints2 == null) {
            return true;
        }
        return false;
    }

    public List<NavigationEndpoint> getLibraryEndpoints() {
        return this.libraryEndpoints;
    }

    public PagedList<Playlist> getPlaylists() {
        return this.playlists;
    }

    public int hashCode() {
        int hashCode;
        PagedList<Playlist> playlists = getPlaylists();
        int i = 43;
        if (playlists == null) {
            hashCode = 43;
        } else {
            hashCode = playlists.hashCode();
        }
        List<NavigationEndpoint> libraryEndpoints = getLibraryEndpoints();
        int i2 = (hashCode + 59) * 59;
        if (libraryEndpoints != null) {
            i = libraryEndpoints.hashCode();
        }
        return i2 + i;
    }

    public void setLibraryEndpoints(List<NavigationEndpoint> list) {
        this.libraryEndpoints = list;
    }

    public void setPlaylists(PagedList<Playlist> pagedList) {
        this.playlists = pagedList;
    }

    public String toString() {
        PagedList<Playlist> playlists = getPlaylists();
        List<NavigationEndpoint> libraryEndpoints = getLibraryEndpoints();
        return "UserPlaylist(playlists=" + playlists + ", libraryEndpoints=" + libraryEndpoints + ")";
    }
}
