package com.snaptube.dataadapter.model;

import com.snaptube.dataadapter.youtube.GsonFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import o.b03;
/* loaded from: classes3.dex */
public class ContentCollection {
    private List<Object> contents;
    private Continuation continuation;
    private final LayoutStyle layoutStyle;
    private final NavigationEndpoint navigationEndpoint;
    private final List<Thumbnail> thumbnail;
    private final String title;
    private final ContentType type;

    /* loaded from: classes3.dex */
    public static class ContentCollectionBuilder {
        private ArrayList<Object> contents;
        private Continuation continuation;
        private LayoutStyle layoutStyle;
        private NavigationEndpoint navigationEndpoint;
        private List<Thumbnail> thumbnail;
        private String title;
        private ContentType type;

        public ContentCollection build() {
            int size;
            ArrayList arrayList;
            ArrayList<Object> arrayList2 = this.contents;
            if (arrayList2 == null) {
                size = 0;
            } else {
                size = arrayList2.size();
            }
            if (size != 0) {
                arrayList = new ArrayList(this.contents);
            } else {
                arrayList = new ArrayList();
            }
            return new ContentCollection(this.title, this.thumbnail, this.type, this.navigationEndpoint, this.layoutStyle, arrayList, this.continuation);
        }

        public ContentCollectionBuilder clearContents() {
            ArrayList<Object> arrayList = this.contents;
            if (arrayList != null) {
                arrayList.clear();
            }
            return this;
        }

        public ContentCollectionBuilder content(Object obj) {
            if (this.contents == null) {
                this.contents = new ArrayList<>();
            }
            this.contents.add(obj);
            return this;
        }

        public ContentCollectionBuilder contents(Collection<? extends Object> collection) {
            if (this.contents == null) {
                this.contents = new ArrayList<>();
            }
            this.contents.addAll(collection);
            return this;
        }

        public ContentCollectionBuilder continuation(Continuation continuation) {
            this.continuation = continuation;
            return this;
        }

        public ContentCollectionBuilder layoutStyle(LayoutStyle layoutStyle) {
            this.layoutStyle = layoutStyle;
            return this;
        }

        public ContentCollectionBuilder navigationEndpoint(NavigationEndpoint navigationEndpoint) {
            this.navigationEndpoint = navigationEndpoint;
            return this;
        }

        public ContentCollectionBuilder thumbnail(List<Thumbnail> list) {
            this.thumbnail = list;
            return this;
        }

        public ContentCollectionBuilder title(String str) {
            this.title = str;
            return this;
        }

        public String toString() {
            String str = this.title;
            List<Thumbnail> list = this.thumbnail;
            ContentType contentType = this.type;
            NavigationEndpoint navigationEndpoint = this.navigationEndpoint;
            LayoutStyle layoutStyle = this.layoutStyle;
            ArrayList<Object> arrayList = this.contents;
            Continuation continuation = this.continuation;
            return "ContentCollection.ContentCollectionBuilder(title=" + str + ", thumbnail=" + list + ", type=" + contentType + ", navigationEndpoint=" + navigationEndpoint + ", layoutStyle=" + layoutStyle + ", contents=" + arrayList + ", continuation=" + continuation + ")";
        }

        public ContentCollectionBuilder type(ContentType contentType) {
            this.type = contentType;
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public enum ContentType {
        CHANNEL,
        VIDEO,
        PLAYLIST,
        ABOUT_METADATA,
        PLAYER,
        PLAYLIST_RADIO,
        PLAYLIST_MIX,
        SHORTS,
        SHELF
    }

    public ContentCollection(String str, List<Thumbnail> list, ContentType contentType, NavigationEndpoint navigationEndpoint, LayoutStyle layoutStyle, List<Object> list2, Continuation continuation) {
        this.title = str;
        this.thumbnail = list;
        this.type = contentType;
        this.navigationEndpoint = navigationEndpoint;
        this.layoutStyle = layoutStyle;
        this.contents = list2;
        this.continuation = continuation;
    }

    public static ContentCollectionBuilder builder() {
        return new ContentCollectionBuilder();
    }

    public <T> List<T> getContents(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Object obj : this.contents) {
            if (cls.isInstance(obj)) {
                arrayList.add(obj);
            } else {
                b03 gson = GsonFactory.getGson();
                arrayList.add(gson.k(gson.x(obj), cls));
                z = true;
            }
        }
        if (z) {
            this.contents.clear();
            this.contents.addAll(arrayList);
        }
        return arrayList;
    }

    public Continuation getContinuation() {
        return this.continuation;
    }

    public LayoutStyle getLayoutStyle() {
        return this.layoutStyle;
    }

    public NavigationEndpoint getNavigationEndpoint() {
        return this.navigationEndpoint;
    }

    public List<Thumbnail> getThumbnail() {
        return this.thumbnail;
    }

    public String getTitle() {
        return this.title;
    }

    public ContentType getType() {
        return this.type;
    }

    public List<Object> getContents() {
        return this.contents;
    }
}
