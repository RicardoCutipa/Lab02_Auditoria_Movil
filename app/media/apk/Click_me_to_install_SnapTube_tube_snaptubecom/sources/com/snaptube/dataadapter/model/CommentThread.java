package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class CommentThread {
    private Comment comment;
    private CommentReplies replies;

    /* loaded from: classes3.dex */
    public static class CommentReplies {
        private Continuation continuation;
        private String lessText;
        private String moreText;

        /* loaded from: classes3.dex */
        public static class CommentRepliesBuilder {
            private Continuation continuation;
            private String lessText;
            private String moreText;

            public CommentReplies build() {
                return new CommentReplies(this.moreText, this.lessText, this.continuation);
            }

            public CommentRepliesBuilder continuation(Continuation continuation) {
                this.continuation = continuation;
                return this;
            }

            public CommentRepliesBuilder lessText(String str) {
                this.lessText = str;
                return this;
            }

            public CommentRepliesBuilder moreText(String str) {
                this.moreText = str;
                return this;
            }

            public String toString() {
                String str = this.moreText;
                String str2 = this.lessText;
                Continuation continuation = this.continuation;
                return "CommentThread.CommentReplies.CommentRepliesBuilder(moreText=" + str + ", lessText=" + str2 + ", continuation=" + continuation + ")";
            }
        }

        public CommentReplies(String str, String str2, Continuation continuation) {
            this.moreText = str;
            this.lessText = str2;
            this.continuation = continuation;
        }

        public static CommentRepliesBuilder builder() {
            return new CommentRepliesBuilder();
        }

        public boolean canEqual(Object obj) {
            return obj instanceof CommentReplies;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CommentReplies)) {
                return false;
            }
            CommentReplies commentReplies = (CommentReplies) obj;
            if (!commentReplies.canEqual(this)) {
                return false;
            }
            String moreText = getMoreText();
            String moreText2 = commentReplies.getMoreText();
            if (moreText != null ? !moreText.equals(moreText2) : moreText2 != null) {
                return false;
            }
            String lessText = getLessText();
            String lessText2 = commentReplies.getLessText();
            if (lessText != null ? !lessText.equals(lessText2) : lessText2 != null) {
                return false;
            }
            Continuation continuation = getContinuation();
            Continuation continuation2 = commentReplies.getContinuation();
            if (continuation != null ? continuation.equals(continuation2) : continuation2 == null) {
                return true;
            }
            return false;
        }

        public Continuation getContinuation() {
            return this.continuation;
        }

        public String getLessText() {
            return this.lessText;
        }

        public String getMoreText() {
            return this.moreText;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            String moreText = getMoreText();
            int i = 43;
            if (moreText == null) {
                hashCode = 43;
            } else {
                hashCode = moreText.hashCode();
            }
            String lessText = getLessText();
            int i2 = (hashCode + 59) * 59;
            if (lessText == null) {
                hashCode2 = 43;
            } else {
                hashCode2 = lessText.hashCode();
            }
            int i3 = i2 + hashCode2;
            Continuation continuation = getContinuation();
            int i4 = i3 * 59;
            if (continuation != null) {
                i = continuation.hashCode();
            }
            return i4 + i;
        }

        public void setContinuation(Continuation continuation) {
            this.continuation = continuation;
        }

        public void setLessText(String str) {
            this.lessText = str;
        }

        public void setMoreText(String str) {
            this.moreText = str;
        }

        public String toString() {
            String moreText = getMoreText();
            String lessText = getLessText();
            Continuation continuation = getContinuation();
            return "CommentThread.CommentReplies(moreText=" + moreText + ", lessText=" + lessText + ", continuation=" + continuation + ")";
        }
    }

    /* loaded from: classes3.dex */
    public static class CommentThreadBuilder {
        private Comment comment;
        private CommentReplies replies;

        public CommentThread build() {
            return new CommentThread(this.comment, this.replies);
        }

        public CommentThreadBuilder comment(Comment comment) {
            this.comment = comment;
            return this;
        }

        public CommentThreadBuilder replies(CommentReplies commentReplies) {
            this.replies = commentReplies;
            return this;
        }

        public String toString() {
            Comment comment = this.comment;
            CommentReplies commentReplies = this.replies;
            return "CommentThread.CommentThreadBuilder(comment=" + comment + ", replies=" + commentReplies + ")";
        }
    }

    public CommentThread(Comment comment, CommentReplies commentReplies) {
        this.comment = comment;
        this.replies = commentReplies;
    }

    public static CommentThreadBuilder builder() {
        return new CommentThreadBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof CommentThread;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommentThread)) {
            return false;
        }
        CommentThread commentThread = (CommentThread) obj;
        if (!commentThread.canEqual(this)) {
            return false;
        }
        Comment comment = getComment();
        Comment comment2 = commentThread.getComment();
        if (comment != null ? !comment.equals(comment2) : comment2 != null) {
            return false;
        }
        CommentReplies replies = getReplies();
        CommentReplies replies2 = commentThread.getReplies();
        if (replies != null ? replies.equals(replies2) : replies2 == null) {
            return true;
        }
        return false;
    }

    public Comment getComment() {
        return this.comment;
    }

    public CommentReplies getReplies() {
        return this.replies;
    }

    public int hashCode() {
        int hashCode;
        Comment comment = getComment();
        int i = 43;
        if (comment == null) {
            hashCode = 43;
        } else {
            hashCode = comment.hashCode();
        }
        CommentReplies replies = getReplies();
        int i2 = (hashCode + 59) * 59;
        if (replies != null) {
            i = replies.hashCode();
        }
        return i2 + i;
    }

    public void setComment(Comment comment) {
        this.comment = comment;
    }

    public void setReplies(CommentReplies commentReplies) {
        this.replies = commentReplies;
    }

    public String toString() {
        Comment comment = getComment();
        CommentReplies replies = getReplies();
        return "CommentThread(comment=" + comment + ", replies=" + replies + ")";
    }
}
