package com.snaptube.dataadapter.model;

import java.util.List;
import javax.annotation.Nullable;
/* loaded from: classes3.dex */
public class Tab {
    @Nullable
    private List<ContentCollection> contents;
    private NavigationEndpoint endpoint;
    private boolean selected;
    private String title;

    /* loaded from: classes3.dex */
    public static class TabBuilder {
        private List<ContentCollection> contents;
        private NavigationEndpoint endpoint;
        private boolean selected;
        private String title;

        public Tab build() {
            return new Tab(this.title, this.endpoint, this.selected, this.contents);
        }

        public TabBuilder contents(@Nullable List<ContentCollection> list) {
            this.contents = list;
            return this;
        }

        public TabBuilder endpoint(NavigationEndpoint navigationEndpoint) {
            this.endpoint = navigationEndpoint;
            return this;
        }

        public TabBuilder selected(boolean z) {
            this.selected = z;
            return this;
        }

        public TabBuilder title(String str) {
            this.title = str;
            return this;
        }

        public String toString() {
            String str = this.title;
            NavigationEndpoint navigationEndpoint = this.endpoint;
            boolean z = this.selected;
            List<ContentCollection> list = this.contents;
            return "Tab.TabBuilder(title=" + str + ", endpoint=" + navigationEndpoint + ", selected=" + z + ", contents=" + list + ")";
        }
    }

    public Tab(String str, NavigationEndpoint navigationEndpoint, boolean z, @Nullable List<ContentCollection> list) {
        this.title = str;
        this.endpoint = navigationEndpoint;
        this.selected = z;
        this.contents = list;
    }

    public static TabBuilder builder() {
        return new TabBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Tab;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Tab)) {
            return false;
        }
        Tab tab = (Tab) obj;
        if (!tab.canEqual(this) || isSelected() != tab.isSelected()) {
            return false;
        }
        String title = getTitle();
        String title2 = tab.getTitle();
        if (title != null ? !title.equals(title2) : title2 != null) {
            return false;
        }
        NavigationEndpoint endpoint = getEndpoint();
        NavigationEndpoint endpoint2 = tab.getEndpoint();
        if (endpoint != null ? !endpoint.equals(endpoint2) : endpoint2 != null) {
            return false;
        }
        List<ContentCollection> contents = getContents();
        List<ContentCollection> contents2 = tab.getContents();
        if (contents != null ? contents.equals(contents2) : contents2 == null) {
            return true;
        }
        return false;
    }

    @Nullable
    public List<ContentCollection> getContents() {
        return this.contents;
    }

    public NavigationEndpoint getEndpoint() {
        return this.endpoint;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i;
        int hashCode;
        int hashCode2;
        if (isSelected()) {
            i = 79;
        } else {
            i = 97;
        }
        String title = getTitle();
        int i2 = (i + 59) * 59;
        int i3 = 43;
        if (title == null) {
            hashCode = 43;
        } else {
            hashCode = title.hashCode();
        }
        int i4 = i2 + hashCode;
        NavigationEndpoint endpoint = getEndpoint();
        int i5 = i4 * 59;
        if (endpoint == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = endpoint.hashCode();
        }
        int i6 = i5 + hashCode2;
        List<ContentCollection> contents = getContents();
        int i7 = i6 * 59;
        if (contents != null) {
            i3 = contents.hashCode();
        }
        return i7 + i3;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setContents(@Nullable List<ContentCollection> list) {
        this.contents = list;
    }

    public void setEndpoint(NavigationEndpoint navigationEndpoint) {
        this.endpoint = navigationEndpoint;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String title = getTitle();
        NavigationEndpoint endpoint = getEndpoint();
        boolean isSelected = isSelected();
        List<ContentCollection> contents = getContents();
        return "Tab(title=" + title + ", endpoint=" + endpoint + ", selected=" + isSelected + ", contents=" + contents + ")";
    }
}
