package com.snaptube.dataadapter.model;

import java.util.List;
/* loaded from: classes3.dex */
public class Comment {
    private Author author;
    private boolean authorIsChannelOwner;
    private String commentId;
    private String contentText;
    private List<Thumbnail> currentUserReplyThumbnail;
    private Button dislikeButton;
    private boolean isLiked;
    private Button likeButton;
    private long likeCount;
    private String publishedTimeText;
    private Button replyButton;
    private VoteStatus voteStatus;

    /* loaded from: classes3.dex */
    public static class CommentBuilder {
        private Author author;
        private boolean authorIsChannelOwner;
        private String commentId;
        private String contentText;
        private List<Thumbnail> currentUserReplyThumbnail;
        private Button dislikeButton;
        private boolean isLiked;
        private Button likeButton;
        private long likeCount;
        private String publishedTimeText;
        private Button replyButton;
        private VoteStatus voteStatus;

        public CommentBuilder author(Author author) {
            this.author = author;
            return this;
        }

        public CommentBuilder authorIsChannelOwner(boolean z) {
            this.authorIsChannelOwner = z;
            return this;
        }

        public Comment build() {
            return new Comment(this.author, this.commentId, this.currentUserReplyThumbnail, this.authorIsChannelOwner, this.contentText, this.likeButton, this.dislikeButton, this.replyButton, this.isLiked, this.likeCount, this.publishedTimeText, this.voteStatus);
        }

        public CommentBuilder commentId(String str) {
            this.commentId = str;
            return this;
        }

        public CommentBuilder contentText(String str) {
            this.contentText = str;
            return this;
        }

        public CommentBuilder currentUserReplyThumbnail(List<Thumbnail> list) {
            this.currentUserReplyThumbnail = list;
            return this;
        }

        public CommentBuilder dislikeButton(Button button) {
            this.dislikeButton = button;
            return this;
        }

        public CommentBuilder isLiked(boolean z) {
            this.isLiked = z;
            return this;
        }

        public CommentBuilder likeButton(Button button) {
            this.likeButton = button;
            return this;
        }

        public CommentBuilder likeCount(long j) {
            this.likeCount = j;
            return this;
        }

        public CommentBuilder publishedTimeText(String str) {
            this.publishedTimeText = str;
            return this;
        }

        public CommentBuilder replyButton(Button button) {
            this.replyButton = button;
            return this;
        }

        public String toString() {
            Author author = this.author;
            String str = this.commentId;
            List<Thumbnail> list = this.currentUserReplyThumbnail;
            boolean z = this.authorIsChannelOwner;
            String str2 = this.contentText;
            Button button = this.likeButton;
            Button button2 = this.dislikeButton;
            Button button3 = this.replyButton;
            boolean z2 = this.isLiked;
            long j = this.likeCount;
            String str3 = this.publishedTimeText;
            VoteStatus voteStatus = this.voteStatus;
            return "Comment.CommentBuilder(author=" + author + ", commentId=" + str + ", currentUserReplyThumbnail=" + list + ", authorIsChannelOwner=" + z + ", contentText=" + str2 + ", likeButton=" + button + ", dislikeButton=" + button2 + ", replyButton=" + button3 + ", isLiked=" + z2 + ", likeCount=" + j + ", publishedTimeText=" + str3 + ", voteStatus=" + voteStatus + ")";
        }

        public CommentBuilder voteStatus(VoteStatus voteStatus) {
            this.voteStatus = voteStatus;
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public enum VoteStatus {
        INDIFFERENT,
        LIKE,
        DISLIKE
    }

    public Comment(Author author, String str, List<Thumbnail> list, boolean z, String str2, Button button, Button button2, Button button3, boolean z2, long j, String str3, VoteStatus voteStatus) {
        this.author = author;
        this.commentId = str;
        this.currentUserReplyThumbnail = list;
        this.authorIsChannelOwner = z;
        this.contentText = str2;
        this.likeButton = button;
        this.dislikeButton = button2;
        this.replyButton = button3;
        this.isLiked = z2;
        this.likeCount = j;
        this.publishedTimeText = str3;
        this.voteStatus = voteStatus;
    }

    public static CommentBuilder builder() {
        return new CommentBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Comment;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Comment)) {
            return false;
        }
        Comment comment = (Comment) obj;
        if (!comment.canEqual(this) || isAuthorIsChannelOwner() != comment.isAuthorIsChannelOwner() || isLiked() != comment.isLiked() || getLikeCount() != comment.getLikeCount()) {
            return false;
        }
        Author author = getAuthor();
        Author author2 = comment.getAuthor();
        if (author != null ? !author.equals(author2) : author2 != null) {
            return false;
        }
        String commentId = getCommentId();
        String commentId2 = comment.getCommentId();
        if (commentId != null ? !commentId.equals(commentId2) : commentId2 != null) {
            return false;
        }
        List<Thumbnail> currentUserReplyThumbnail = getCurrentUserReplyThumbnail();
        List<Thumbnail> currentUserReplyThumbnail2 = comment.getCurrentUserReplyThumbnail();
        if (currentUserReplyThumbnail != null ? !currentUserReplyThumbnail.equals(currentUserReplyThumbnail2) : currentUserReplyThumbnail2 != null) {
            return false;
        }
        String contentText = getContentText();
        String contentText2 = comment.getContentText();
        if (contentText != null ? !contentText.equals(contentText2) : contentText2 != null) {
            return false;
        }
        Button likeButton = getLikeButton();
        Button likeButton2 = comment.getLikeButton();
        if (likeButton != null ? !likeButton.equals(likeButton2) : likeButton2 != null) {
            return false;
        }
        Button dislikeButton = getDislikeButton();
        Button dislikeButton2 = comment.getDislikeButton();
        if (dislikeButton != null ? !dislikeButton.equals(dislikeButton2) : dislikeButton2 != null) {
            return false;
        }
        Button replyButton = getReplyButton();
        Button replyButton2 = comment.getReplyButton();
        if (replyButton != null ? !replyButton.equals(replyButton2) : replyButton2 != null) {
            return false;
        }
        String publishedTimeText = getPublishedTimeText();
        String publishedTimeText2 = comment.getPublishedTimeText();
        if (publishedTimeText != null ? !publishedTimeText.equals(publishedTimeText2) : publishedTimeText2 != null) {
            return false;
        }
        VoteStatus voteStatus = getVoteStatus();
        VoteStatus voteStatus2 = comment.getVoteStatus();
        if (voteStatus != null ? voteStatus.equals(voteStatus2) : voteStatus2 == null) {
            return true;
        }
        return false;
    }

    public Author getAuthor() {
        return this.author;
    }

    public String getCommentId() {
        return this.commentId;
    }

    public String getContentText() {
        return this.contentText;
    }

    public List<Thumbnail> getCurrentUserReplyThumbnail() {
        return this.currentUserReplyThumbnail;
    }

    public Button getDislikeButton() {
        return this.dislikeButton;
    }

    public Button getLikeButton() {
        return this.likeButton;
    }

    public long getLikeCount() {
        return this.likeCount;
    }

    public String getPublishedTimeText() {
        return this.publishedTimeText;
    }

    public Button getReplyButton() {
        return this.replyButton;
    }

    public VoteStatus getVoteStatus() {
        return this.voteStatus;
    }

    public int hashCode() {
        int i;
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int i2 = 97;
        if (isAuthorIsChannelOwner()) {
            i = 79;
        } else {
            i = 97;
        }
        int i3 = (i + 59) * 59;
        if (isLiked()) {
            i2 = 79;
        }
        int i4 = i3 + i2;
        long likeCount = getLikeCount();
        Author author = getAuthor();
        int i5 = ((i4 * 59) + ((int) (likeCount ^ (likeCount >>> 32)))) * 59;
        int i6 = 43;
        if (author == null) {
            hashCode = 43;
        } else {
            hashCode = author.hashCode();
        }
        int i7 = i5 + hashCode;
        String commentId = getCommentId();
        int i8 = i7 * 59;
        if (commentId == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = commentId.hashCode();
        }
        int i9 = i8 + hashCode2;
        List<Thumbnail> currentUserReplyThumbnail = getCurrentUserReplyThumbnail();
        int i10 = i9 * 59;
        if (currentUserReplyThumbnail == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = currentUserReplyThumbnail.hashCode();
        }
        int i11 = i10 + hashCode3;
        String contentText = getContentText();
        int i12 = i11 * 59;
        if (contentText == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = contentText.hashCode();
        }
        int i13 = i12 + hashCode4;
        Button likeButton = getLikeButton();
        int i14 = i13 * 59;
        if (likeButton == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = likeButton.hashCode();
        }
        int i15 = i14 + hashCode5;
        Button dislikeButton = getDislikeButton();
        int i16 = i15 * 59;
        if (dislikeButton == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = dislikeButton.hashCode();
        }
        int i17 = i16 + hashCode6;
        Button replyButton = getReplyButton();
        int i18 = i17 * 59;
        if (replyButton == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = replyButton.hashCode();
        }
        int i19 = i18 + hashCode7;
        String publishedTimeText = getPublishedTimeText();
        int i20 = i19 * 59;
        if (publishedTimeText == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = publishedTimeText.hashCode();
        }
        int i21 = i20 + hashCode8;
        VoteStatus voteStatus = getVoteStatus();
        int i22 = i21 * 59;
        if (voteStatus != null) {
            i6 = voteStatus.hashCode();
        }
        return i22 + i6;
    }

    public boolean isAuthorIsChannelOwner() {
        return this.authorIsChannelOwner;
    }

    public boolean isLiked() {
        return this.isLiked;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void setAuthorIsChannelOwner(boolean z) {
        this.authorIsChannelOwner = z;
    }

    public void setCommentId(String str) {
        this.commentId = str;
    }

    public void setContentText(String str) {
        this.contentText = str;
    }

    public void setCurrentUserReplyThumbnail(List<Thumbnail> list) {
        this.currentUserReplyThumbnail = list;
    }

    public void setDislikeButton(Button button) {
        this.dislikeButton = button;
    }

    public void setLikeButton(Button button) {
        this.likeButton = button;
    }

    public void setLikeCount(long j) {
        this.likeCount = j;
    }

    public void setLiked(boolean z) {
        this.isLiked = z;
    }

    public void setPublishedTimeText(String str) {
        this.publishedTimeText = str;
    }

    public void setReplyButton(Button button) {
        this.replyButton = button;
    }

    public void setVoteStatus(VoteStatus voteStatus) {
        this.voteStatus = voteStatus;
    }

    public String toString() {
        Author author = getAuthor();
        String commentId = getCommentId();
        List<Thumbnail> currentUserReplyThumbnail = getCurrentUserReplyThumbnail();
        boolean isAuthorIsChannelOwner = isAuthorIsChannelOwner();
        String contentText = getContentText();
        Button likeButton = getLikeButton();
        Button dislikeButton = getDislikeButton();
        Button replyButton = getReplyButton();
        boolean isLiked = isLiked();
        long likeCount = getLikeCount();
        String publishedTimeText = getPublishedTimeText();
        VoteStatus voteStatus = getVoteStatus();
        return "Comment(author=" + author + ", commentId=" + commentId + ", currentUserReplyThumbnail=" + currentUserReplyThumbnail + ", authorIsChannelOwner=" + isAuthorIsChannelOwner + ", contentText=" + contentText + ", likeButton=" + likeButton + ", dislikeButton=" + dislikeButton + ", replyButton=" + replyButton + ", isLiked=" + isLiked + ", likeCount=" + likeCount + ", publishedTimeText=" + publishedTimeText + ", voteStatus=" + voteStatus + ")";
    }
}
