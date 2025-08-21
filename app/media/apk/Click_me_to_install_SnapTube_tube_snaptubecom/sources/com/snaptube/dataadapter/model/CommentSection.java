package com.snaptube.dataadapter.model;

import java.util.List;
/* loaded from: classes3.dex */
public class CommentSection {
    private String countText;
    private CreateCommentBox createCommentBox;
    private String sortMenuText;
    private List<SortMenu> sortMenus;
    private PagedList<CommentThread> threads;

    /* loaded from: classes3.dex */
    public static class CommentSectionBuilder {
        private String countText;
        private CreateCommentBox createCommentBox;
        private String sortMenuText;
        private List<SortMenu> sortMenus;
        private PagedList<CommentThread> threads;

        public CommentSection build() {
            return new CommentSection(this.countText, this.sortMenuText, this.sortMenus, this.threads, this.createCommentBox);
        }

        public CommentSectionBuilder countText(String str) {
            this.countText = str;
            return this;
        }

        public CommentSectionBuilder createCommentBox(CreateCommentBox createCommentBox) {
            this.createCommentBox = createCommentBox;
            return this;
        }

        public CommentSectionBuilder sortMenuText(String str) {
            this.sortMenuText = str;
            return this;
        }

        public CommentSectionBuilder sortMenus(List<SortMenu> list) {
            this.sortMenus = list;
            return this;
        }

        public CommentSectionBuilder threads(PagedList<CommentThread> pagedList) {
            this.threads = pagedList;
            return this;
        }

        public String toString() {
            String str = this.countText;
            String str2 = this.sortMenuText;
            List<SortMenu> list = this.sortMenus;
            PagedList<CommentThread> pagedList = this.threads;
            CreateCommentBox createCommentBox = this.createCommentBox;
            return "CommentSection.CommentSectionBuilder(countText=" + str + ", sortMenuText=" + str2 + ", sortMenus=" + list + ", threads=" + pagedList + ", createCommentBox=" + createCommentBox + ")";
        }
    }

    /* loaded from: classes3.dex */
    public static class CreateCommentBox {
        private List<Thumbnail> authorThumbnail;
        private String placeholderText;
        private Button submitButton;

        /* loaded from: classes3.dex */
        public static class CreateCommentBoxBuilder {
            private List<Thumbnail> authorThumbnail;
            private String placeholderText;
            private Button submitButton;

            public CreateCommentBoxBuilder authorThumbnail(List<Thumbnail> list) {
                this.authorThumbnail = list;
                return this;
            }

            public CreateCommentBox build() {
                return new CreateCommentBox(this.authorThumbnail, this.placeholderText, this.submitButton);
            }

            public CreateCommentBoxBuilder placeholderText(String str) {
                this.placeholderText = str;
                return this;
            }

            public CreateCommentBoxBuilder submitButton(Button button) {
                this.submitButton = button;
                return this;
            }

            public String toString() {
                List<Thumbnail> list = this.authorThumbnail;
                String str = this.placeholderText;
                Button button = this.submitButton;
                return "CommentSection.CreateCommentBox.CreateCommentBoxBuilder(authorThumbnail=" + list + ", placeholderText=" + str + ", submitButton=" + button + ")";
            }
        }

        public CreateCommentBox(List<Thumbnail> list, String str, Button button) {
            this.authorThumbnail = list;
            this.placeholderText = str;
            this.submitButton = button;
        }

        public static CreateCommentBoxBuilder builder() {
            return new CreateCommentBoxBuilder();
        }

        public boolean canEqual(Object obj) {
            return obj instanceof CreateCommentBox;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CreateCommentBox)) {
                return false;
            }
            CreateCommentBox createCommentBox = (CreateCommentBox) obj;
            if (!createCommentBox.canEqual(this)) {
                return false;
            }
            List<Thumbnail> authorThumbnail = getAuthorThumbnail();
            List<Thumbnail> authorThumbnail2 = createCommentBox.getAuthorThumbnail();
            if (authorThumbnail != null ? !authorThumbnail.equals(authorThumbnail2) : authorThumbnail2 != null) {
                return false;
            }
            String placeholderText = getPlaceholderText();
            String placeholderText2 = createCommentBox.getPlaceholderText();
            if (placeholderText != null ? !placeholderText.equals(placeholderText2) : placeholderText2 != null) {
                return false;
            }
            Button submitButton = getSubmitButton();
            Button submitButton2 = createCommentBox.getSubmitButton();
            if (submitButton != null ? submitButton.equals(submitButton2) : submitButton2 == null) {
                return true;
            }
            return false;
        }

        public List<Thumbnail> getAuthorThumbnail() {
            return this.authorThumbnail;
        }

        public String getPlaceholderText() {
            return this.placeholderText;
        }

        public Button getSubmitButton() {
            return this.submitButton;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            List<Thumbnail> authorThumbnail = getAuthorThumbnail();
            int i = 43;
            if (authorThumbnail == null) {
                hashCode = 43;
            } else {
                hashCode = authorThumbnail.hashCode();
            }
            String placeholderText = getPlaceholderText();
            int i2 = (hashCode + 59) * 59;
            if (placeholderText == null) {
                hashCode2 = 43;
            } else {
                hashCode2 = placeholderText.hashCode();
            }
            int i3 = i2 + hashCode2;
            Button submitButton = getSubmitButton();
            int i4 = i3 * 59;
            if (submitButton != null) {
                i = submitButton.hashCode();
            }
            return i4 + i;
        }

        public void setAuthorThumbnail(List<Thumbnail> list) {
            this.authorThumbnail = list;
        }

        public void setPlaceholderText(String str) {
            this.placeholderText = str;
        }

        public void setSubmitButton(Button button) {
            this.submitButton = button;
        }

        public String toString() {
            List<Thumbnail> authorThumbnail = getAuthorThumbnail();
            String placeholderText = getPlaceholderText();
            Button submitButton = getSubmitButton();
            return "CommentSection.CreateCommentBox(authorThumbnail=" + authorThumbnail + ", placeholderText=" + placeholderText + ", submitButton=" + submitButton + ")";
        }
    }

    /* loaded from: classes3.dex */
    public static class SortMenu {
        private Continuation continuation;
        private boolean selected;
        private ServiceEndpointSort serviceEndpoint;
        private String text;

        /* loaded from: classes3.dex */
        public static class SortMenuBuilder {
            private Continuation continuation;
            private boolean selected;
            private ServiceEndpointSort serviceEndpoint;
            private String text;

            public SortMenu build() {
                return new SortMenu(this.text, this.selected, this.continuation, this.serviceEndpoint);
            }

            public SortMenuBuilder continuation(Continuation continuation) {
                this.continuation = continuation;
                return this;
            }

            public SortMenuBuilder selected(boolean z) {
                this.selected = z;
                return this;
            }

            public SortMenuBuilder serviceEndpoint(ServiceEndpointSort serviceEndpointSort) {
                this.serviceEndpoint = serviceEndpointSort;
                return this;
            }

            public SortMenuBuilder text(String str) {
                this.text = str;
                return this;
            }

            public String toString() {
                String str = this.text;
                boolean z = this.selected;
                Continuation continuation = this.continuation;
                ServiceEndpointSort serviceEndpointSort = this.serviceEndpoint;
                return "CommentSection.SortMenu.SortMenuBuilder(text=" + str + ", selected=" + z + ", continuation=" + continuation + ", serviceEndpoint=" + serviceEndpointSort + ")";
            }
        }

        public SortMenu(String str, boolean z, Continuation continuation, ServiceEndpointSort serviceEndpointSort) {
            this.text = str;
            this.selected = z;
            this.continuation = continuation;
            this.serviceEndpoint = serviceEndpointSort;
        }

        public static SortMenuBuilder builder() {
            return new SortMenuBuilder();
        }

        public boolean canEqual(Object obj) {
            return obj instanceof SortMenu;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SortMenu)) {
                return false;
            }
            SortMenu sortMenu = (SortMenu) obj;
            if (!sortMenu.canEqual(this) || isSelected() != sortMenu.isSelected()) {
                return false;
            }
            String text = getText();
            String text2 = sortMenu.getText();
            if (text != null ? !text.equals(text2) : text2 != null) {
                return false;
            }
            Continuation continuation = getContinuation();
            Continuation continuation2 = sortMenu.getContinuation();
            if (continuation != null ? !continuation.equals(continuation2) : continuation2 != null) {
                return false;
            }
            ServiceEndpointSort serviceEndpoint = getServiceEndpoint();
            ServiceEndpointSort serviceEndpoint2 = sortMenu.getServiceEndpoint();
            if (serviceEndpoint != null ? serviceEndpoint.equals(serviceEndpoint2) : serviceEndpoint2 == null) {
                return true;
            }
            return false;
        }

        public Continuation getContinuation() {
            return this.continuation;
        }

        public ServiceEndpointSort getServiceEndpoint() {
            return this.serviceEndpoint;
        }

        public String getText() {
            return this.text;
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
            String text = getText();
            int i2 = (i + 59) * 59;
            int i3 = 43;
            if (text == null) {
                hashCode = 43;
            } else {
                hashCode = text.hashCode();
            }
            int i4 = i2 + hashCode;
            Continuation continuation = getContinuation();
            int i5 = i4 * 59;
            if (continuation == null) {
                hashCode2 = 43;
            } else {
                hashCode2 = continuation.hashCode();
            }
            int i6 = i5 + hashCode2;
            ServiceEndpointSort serviceEndpoint = getServiceEndpoint();
            int i7 = i6 * 59;
            if (serviceEndpoint != null) {
                i3 = serviceEndpoint.hashCode();
            }
            return i7 + i3;
        }

        public boolean isSelected() {
            return this.selected;
        }

        public void setContinuation(Continuation continuation) {
            this.continuation = continuation;
        }

        public void setSelected(boolean z) {
            this.selected = z;
        }

        public void setServiceEndpoint(ServiceEndpointSort serviceEndpointSort) {
            this.serviceEndpoint = serviceEndpointSort;
        }

        public void setText(String str) {
            this.text = str;
        }

        public String toString() {
            String text = getText();
            boolean isSelected = isSelected();
            Continuation continuation = getContinuation();
            ServiceEndpointSort serviceEndpoint = getServiceEndpoint();
            return "CommentSection.SortMenu(text=" + text + ", selected=" + isSelected + ", continuation=" + continuation + ", serviceEndpoint=" + serviceEndpoint + ")";
        }
    }

    public CommentSection(String str, String str2, List<SortMenu> list, PagedList<CommentThread> pagedList, CreateCommentBox createCommentBox) {
        this.countText = str;
        this.sortMenuText = str2;
        this.sortMenus = list;
        this.threads = pagedList;
        this.createCommentBox = createCommentBox;
    }

    public static CommentSectionBuilder builder() {
        return new CommentSectionBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof CommentSection;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommentSection)) {
            return false;
        }
        CommentSection commentSection = (CommentSection) obj;
        if (!commentSection.canEqual(this)) {
            return false;
        }
        String countText = getCountText();
        String countText2 = commentSection.getCountText();
        if (countText != null ? !countText.equals(countText2) : countText2 != null) {
            return false;
        }
        String sortMenuText = getSortMenuText();
        String sortMenuText2 = commentSection.getSortMenuText();
        if (sortMenuText != null ? !sortMenuText.equals(sortMenuText2) : sortMenuText2 != null) {
            return false;
        }
        List<SortMenu> sortMenus = getSortMenus();
        List<SortMenu> sortMenus2 = commentSection.getSortMenus();
        if (sortMenus != null ? !sortMenus.equals(sortMenus2) : sortMenus2 != null) {
            return false;
        }
        PagedList<CommentThread> threads = getThreads();
        PagedList<CommentThread> threads2 = commentSection.getThreads();
        if (threads != null ? !threads.equals(threads2) : threads2 != null) {
            return false;
        }
        CreateCommentBox createCommentBox = getCreateCommentBox();
        CreateCommentBox createCommentBox2 = commentSection.getCreateCommentBox();
        if (createCommentBox != null ? createCommentBox.equals(createCommentBox2) : createCommentBox2 == null) {
            return true;
        }
        return false;
    }

    public String getCountText() {
        return this.countText;
    }

    public CreateCommentBox getCreateCommentBox() {
        return this.createCommentBox;
    }

    public String getSortMenuText() {
        return this.sortMenuText;
    }

    public List<SortMenu> getSortMenus() {
        return this.sortMenus;
    }

    public PagedList<CommentThread> getThreads() {
        return this.threads;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String countText = getCountText();
        int i = 43;
        if (countText == null) {
            hashCode = 43;
        } else {
            hashCode = countText.hashCode();
        }
        String sortMenuText = getSortMenuText();
        int i2 = (hashCode + 59) * 59;
        if (sortMenuText == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = sortMenuText.hashCode();
        }
        int i3 = i2 + hashCode2;
        List<SortMenu> sortMenus = getSortMenus();
        int i4 = i3 * 59;
        if (sortMenus == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = sortMenus.hashCode();
        }
        int i5 = i4 + hashCode3;
        PagedList<CommentThread> threads = getThreads();
        int i6 = i5 * 59;
        if (threads == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = threads.hashCode();
        }
        int i7 = i6 + hashCode4;
        CreateCommentBox createCommentBox = getCreateCommentBox();
        int i8 = i7 * 59;
        if (createCommentBox != null) {
            i = createCommentBox.hashCode();
        }
        return i8 + i;
    }

    public void setCountText(String str) {
        this.countText = str;
    }

    public void setCreateCommentBox(CreateCommentBox createCommentBox) {
        this.createCommentBox = createCommentBox;
    }

    public void setSortMenuText(String str) {
        this.sortMenuText = str;
    }

    public void setSortMenus(List<SortMenu> list) {
        this.sortMenus = list;
    }

    public void setThreads(PagedList<CommentThread> pagedList) {
        this.threads = pagedList;
    }

    public String toString() {
        String countText = getCountText();
        String sortMenuText = getSortMenuText();
        List<SortMenu> sortMenus = getSortMenus();
        PagedList<CommentThread> threads = getThreads();
        CreateCommentBox createCommentBox = getCreateCommentBox();
        return "CommentSection(countText=" + countText + ", sortMenuText=" + sortMenuText + ", sortMenus=" + sortMenus + ", threads=" + threads + ", createCommentBox=" + createCommentBox + ")";
    }
}
