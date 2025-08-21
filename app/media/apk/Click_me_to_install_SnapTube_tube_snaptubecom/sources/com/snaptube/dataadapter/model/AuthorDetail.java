package com.snaptube.dataadapter.model;

import java.util.List;
/* loaded from: classes3.dex */
public class AuthorDetail {
    private Author author;
    private List<Tab> tabs;

    /* loaded from: classes3.dex */
    public static class AuthorDetailBuilder {
        private Author author;
        private List<Tab> tabs;

        public AuthorDetailBuilder author(Author author) {
            this.author = author;
            return this;
        }

        public AuthorDetail build() {
            return new AuthorDetail(this.author, this.tabs);
        }

        public AuthorDetailBuilder tabs(List<Tab> list) {
            this.tabs = list;
            return this;
        }

        public String toString() {
            Author author = this.author;
            List<Tab> list = this.tabs;
            return "AuthorDetail.AuthorDetailBuilder(author=" + author + ", tabs=" + list + ")";
        }
    }

    public AuthorDetail(Author author, List<Tab> list) {
        this.author = author;
        this.tabs = list;
    }

    public static AuthorDetailBuilder builder() {
        return new AuthorDetailBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof AuthorDetail;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AuthorDetail)) {
            return false;
        }
        AuthorDetail authorDetail = (AuthorDetail) obj;
        if (!authorDetail.canEqual(this)) {
            return false;
        }
        Author author = getAuthor();
        Author author2 = authorDetail.getAuthor();
        if (author != null ? !author.equals(author2) : author2 != null) {
            return false;
        }
        List<Tab> tabs = getTabs();
        List<Tab> tabs2 = authorDetail.getTabs();
        if (tabs != null ? tabs.equals(tabs2) : tabs2 == null) {
            return true;
        }
        return false;
    }

    public Author getAuthor() {
        return this.author;
    }

    public List<Tab> getTabs() {
        return this.tabs;
    }

    public int hashCode() {
        int hashCode;
        Author author = getAuthor();
        int i = 43;
        if (author == null) {
            hashCode = 43;
        } else {
            hashCode = author.hashCode();
        }
        List<Tab> tabs = getTabs();
        int i2 = (hashCode + 59) * 59;
        if (tabs != null) {
            i = tabs.hashCode();
        }
        return i2 + i;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void setTabs(List<Tab> list) {
        this.tabs = list;
    }

    public String toString() {
        Author author = getAuthor();
        List<Tab> tabs = getTabs();
        return "AuthorDetail(author=" + author + ", tabs=" + tabs + ")";
    }
}
