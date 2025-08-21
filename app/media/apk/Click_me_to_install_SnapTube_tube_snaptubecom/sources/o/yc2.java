package o;

import com.snaptube.search.api.facebook.pojo.response.AllSubAttachments;
import com.snaptube.search.api.facebook.pojo.response.AttachmentMetaData;
import com.snaptube.search.api.facebook.pojo.response.CometFeedStoryDefaultContentStrategy;
import com.snaptube.search.api.facebook.pojo.response.CometFeedStoryDefaultContextLayoutStrategy;
import com.snaptube.search.api.facebook.pojo.response.CometFeedStoryDirectedTitleStrategy;
import com.snaptube.search.api.facebook.pojo.response.CometSections;
import com.snaptube.search.api.facebook.pojo.response.DefaultCometUFISummaryAndActionsRenderer;
import com.snaptube.search.api.facebook.pojo.response.FBShortsShareAttachmentStyleInfo;
import com.snaptube.search.api.facebook.pojo.response.FbShortsStory;
import com.snaptube.search.api.facebook.pojo.response.Feedback;
import com.snaptube.search.api.facebook.pojo.response.FeedbackContext;
import com.snaptube.search.api.facebook.pojo.response.FeedbackTargetContext;
import com.snaptube.search.api.facebook.pojo.response.Group;
import com.snaptube.search.api.facebook.pojo.response.ListNode;
import com.snaptube.search.api.facebook.pojo.response.MetaData;
import com.snaptube.search.api.facebook.pojo.response.PrimaryTextEntities;
import com.snaptube.search.api.facebook.pojo.response.Profile;
import com.snaptube.search.api.facebook.pojo.response.ProfilePicture;
import com.snaptube.search.api.facebook.pojo.response.RelayRenderingStrategy;
import com.snaptube.search.api.facebook.pojo.response.SearchSnippetConfig;
import com.snaptube.search.api.facebook.pojo.response.ShortFormVideoContext;
import com.snaptube.search.api.facebook.pojo.response.SimplifiedUFIRenderer;
import com.snaptube.search.api.facebook.pojo.response.Story;
import com.snaptube.search.api.facebook.pojo.response.StoryAttachment;
import com.snaptube.search.api.facebook.pojo.response.StoryAttachmentPhotoStyleRenderer;
import com.snaptube.search.api.facebook.pojo.response.TextWithEntities;
import com.snaptube.search.api.facebook.pojo.response.ThumbnailImage;
import com.snaptube.search.api.facebook.pojo.response.Video;
import com.snaptube.search.api.facebook.pojo.response.VideoAttachmentGridRenderer;
import com.snaptube.search.api.facebook.pojo.response.ViewModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes4.dex */
public abstract class yc2 {
    public static final HashSet a = h57.f("Photo", "Video", "GenericAttachmentMedia");

    public static final String a(Story story) {
        CometFeedStoryDefaultContextLayoutStrategy contextLayout;
        Story story2;
        CometFeedStoryDefaultContentStrategy content;
        Story story3;
        cr3.f(story, "<this>");
        String wwwURL = story.getWwwURL();
        String str = null;
        if (wwwURL == null) {
            CometSections cometSections = story.getCometSections();
            if (cometSections != null && (content = cometSections.getContent()) != null && (story3 = content.getStory()) != null) {
                wwwURL = a(story3);
            } else {
                wwwURL = null;
            }
        }
        if (wwwURL == null) {
            CometSections cometSections2 = story.getCometSections();
            if (cometSections2 != null && (contextLayout = cometSections2.getContextLayout()) != null && (story2 = contextLayout.getStory()) != null) {
                str = a(story2);
            }
            return str;
        }
        return wwwURL;
    }

    public static final Profile b(Story story) {
        List<Profile> actors;
        Profile profile;
        CometFeedStoryDefaultContentStrategy content;
        Story story2;
        CometFeedStoryDefaultContextLayoutStrategy contextLayout;
        Story story3;
        cr3.f(story, "<this>");
        Profile profile2 = null;
        if (story.getActors() != null && (!actors.isEmpty())) {
            List<Profile> actors2 = story.getActors();
            cr3.c(actors2);
            profile = actors2.get(0);
        } else {
            profile = null;
        }
        if (profile == null) {
            CometSections cometSections = story.getCometSections();
            if (cometSections != null && (contextLayout = cometSections.getContextLayout()) != null && (story3 = contextLayout.getStory()) != null) {
                profile = b(story3);
            } else {
                profile = null;
            }
        }
        if (profile == null) {
            CometSections cometSections2 = story.getCometSections();
            if (cometSections2 != null && (content = cometSections2.getContent()) != null && (story2 = content.getStory()) != null) {
                profile2 = b(story2);
            }
            return profile2;
        }
        return profile;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Long c(com.snaptube.search.api.facebook.pojo.response.Story r4) {
        /*
            java.lang.String r0 = "<this>"
            o.cr3.f(r4, r0)
            com.snaptube.search.api.facebook.pojo.response.CometSections r0 = r4.getCometSections()
            r1 = 0
            if (r0 == 0) goto L11
            java.util.List r0 = r0.getMetaData()
            goto L12
        L11:
            r0 = r1
        L12:
            if (r0 == 0) goto L3a
            boolean r2 = r0.isEmpty()
            r3 = 1
            r2 = r2 ^ r3
            if (r2 != r3) goto L3a
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            com.snaptube.search.api.facebook.pojo.response.MetaData r0 = (com.snaptube.search.api.facebook.pojo.response.MetaData) r0
            java.lang.String r2 = r0.getTypeName()
            java.lang.String r3 = "CometFeedStoryMinimizedTimestampStrategy"
            boolean r2 = o.cr3.a(r3, r2)
            if (r2 == 0) goto L3a
            com.snaptube.search.api.facebook.pojo.response.MetaDataStory r0 = r0.getStory()
            if (r0 == 0) goto L3a
            java.lang.Long r0 = r0.getCreationTime()
            goto L3b
        L3a:
            r0 = r1
        L3b:
            if (r0 != 0) goto L55
            com.snaptube.search.api.facebook.pojo.response.CometSections r0 = r4.getCometSections()
            if (r0 == 0) goto L54
            com.snaptube.search.api.facebook.pojo.response.CometFeedStoryDefaultContextLayoutStrategy r0 = r0.getContextLayout()
            if (r0 == 0) goto L54
            com.snaptube.search.api.facebook.pojo.response.Story r0 = r0.getStory()
            if (r0 == 0) goto L54
            java.lang.Long r0 = c(r0)
            goto L55
        L54:
            r0 = r1
        L55:
            if (r0 != 0) goto L6e
            com.snaptube.search.api.facebook.pojo.response.CometSections r4 = r4.getCometSections()
            if (r4 == 0) goto L6d
            com.snaptube.search.api.facebook.pojo.response.CometFeedStoryDefaultContentStrategy r4 = r4.getContent()
            if (r4 == 0) goto L6d
            com.snaptube.search.api.facebook.pojo.response.Story r4 = r4.getStory()
            if (r4 == 0) goto L6d
            java.lang.Long r1 = c(r4)
        L6d:
            r0 = r1
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.yc2.c(com.snaptube.search.api.facebook.pojo.response.Story):java.lang.Long");
    }

    public static final String d(Story story) {
        String str;
        CometFeedStoryDefaultContextLayoutStrategy contextLayout;
        Story story2;
        CometFeedStoryDefaultContentStrategy content;
        Story story3;
        CometFeedStoryDirectedTitleStrategy title;
        Story story4;
        cr3.f(story, "<this>");
        Group group = story.getGroup();
        String str2 = null;
        if (group != null) {
            str = group.getName();
        } else {
            str = null;
        }
        if (str == null) {
            CometSections cometSections = story.getCometSections();
            if (cometSections != null && (title = cometSections.getTitle()) != null && (story4 = title.getStory()) != null) {
                str = d(story4);
            } else {
                str = null;
            }
        }
        if (str == null) {
            CometSections cometSections2 = story.getCometSections();
            if (cometSections2 != null && (content = cometSections2.getContent()) != null && (story3 = content.getStory()) != null) {
                str = d(story3);
            } else {
                str = null;
            }
        }
        if (str == null) {
            CometSections cometSections3 = story.getCometSections();
            if (cometSections3 != null && (contextLayout = cometSections3.getContextLayout()) != null && (story2 = contextLayout.getStory()) != null) {
                str2 = d(story2);
            }
            return str2;
        }
        return str;
    }

    public static final List e(Story story) {
        cr3.f(story, "<this>");
        List<MetaData> m = m(story);
        ArrayList arrayList = null;
        if (m != null) {
            for (MetaData metaData : m) {
                String r = r(metaData);
                if (r != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(r);
                }
            }
        }
        return arrayList;
    }

    public static final String f(Feedback feedback) {
        String str;
        Feedback feedback2;
        String reactionCount = feedback.getReactionCount();
        if (reactionCount == null) {
            DefaultCometUFISummaryAndActionsRenderer cometUFISummaryAndActionsRenderer = feedback.getCometUFISummaryAndActionsRenderer();
            if (cometUFISummaryAndActionsRenderer != null && (feedback2 = cometUFISummaryAndActionsRenderer.getFeedback()) != null) {
                str = f(feedback2);
            } else {
                str = null;
            }
            return str;
        }
        return reactionCount;
    }

    public static final String g(Story story) {
        String str;
        Feedback feedback;
        Story story2;
        FeedbackTargetContext feedbackTargetContext;
        SimplifiedUFIRenderer ufiRenderer;
        Feedback feedback2;
        cr3.f(story, "<this>");
        FeedbackContext feedbackContext = story.getFeedbackContext();
        String str2 = null;
        if (feedbackContext != null && (feedbackTargetContext = feedbackContext.getFeedbackTargetContext()) != null && (ufiRenderer = feedbackTargetContext.getUfiRenderer()) != null && (feedback2 = ufiRenderer.getFeedback()) != null) {
            str = f(feedback2);
        } else {
            str = null;
        }
        if (str == null) {
            CometSections cometSections = story.getCometSections();
            if (cometSections != null && (feedback = cometSections.getFeedback()) != null && (story2 = feedback.getStory()) != null) {
                str2 = g(story2);
            }
            return str2;
        }
        return str;
    }

    public static final List h(Story story) {
        List<StoryAttachment> attachments;
        AttachmentMetaData attachmentMetaData;
        List<ListNode> list;
        AllSubAttachments allSubAttachMents;
        AllSubAttachments footerPhotosSubattachments;
        if (story.getAttachments() == null || !(!attachments.isEmpty())) {
            return null;
        }
        List<StoryAttachment> attachments2 = story.getAttachments();
        cr3.c(attachments2);
        StoryAttachmentPhotoStyleRenderer styles = attachments2.get(0).getStyles();
        if (styles != null) {
            attachmentMetaData = styles.getAttachment();
        } else {
            attachmentMetaData = null;
        }
        if (attachmentMetaData != null && (footerPhotosSubattachments = attachmentMetaData.getFooterPhotosSubattachments()) != null) {
            list = footerPhotosSubattachments.getNodes();
        } else {
            list = null;
        }
        if (list == null) {
            if (attachmentMetaData == null || (allSubAttachMents = attachmentMetaData.getAllSubAttachMents()) == null) {
                return null;
            }
            return allSubAttachMents.getNodes();
        }
        return list;
    }

    public static final String i(Story story) {
        String str;
        CometFeedStoryDefaultContentStrategy content;
        Story story2;
        CometFeedStoryDefaultContextLayoutStrategy contextLayout;
        Story story3;
        cr3.f(story, "<this>");
        TextWithEntities message = story.getMessage();
        String str2 = null;
        if (message != null) {
            str = message.getText();
        } else {
            str = null;
        }
        if (str == null) {
            CometSections cometSections = story.getCometSections();
            if (cometSections != null && (contextLayout = cometSections.getContextLayout()) != null && (story3 = contextLayout.getStory()) != null) {
                str = i(story3);
            } else {
                str = null;
            }
        }
        if (str == null) {
            CometSections cometSections2 = story.getCometSections();
            if (cometSections2 != null && (content = cometSections2.getContent()) != null && (story2 = content.getStory()) != null) {
                str2 = i(story2);
            }
            return str2;
        }
        return str;
    }

    public static final MetaData j(CometSections cometSections) {
        MetaData metaData;
        Story story;
        Story story2;
        String str;
        List<StoryAttachment> list;
        Story story3;
        cr3.f(cometSections, "<this>");
        List<MetaData> metaData2 = cometSections.getMetaData();
        if (metaData2 != null) {
            metaData = metaData2.get(0);
        } else {
            metaData = null;
        }
        if (metaData == null) {
            CometFeedStoryDefaultContentStrategy content = cometSections.getContent();
            if (content != null) {
                story2 = content.getStory();
            } else {
                story2 = null;
            }
            CometFeedStoryDefaultContentStrategy content2 = cometSections.getContent();
            if (content2 != null) {
                str = content2.getTypeName();
            } else {
                str = null;
            }
            if (cr3.a("CometFeedStoryDefaultContentStrategy", str)) {
                CometFeedStoryDefaultContentStrategy content3 = cometSections.getContent();
                if (content3 != null && (story3 = content3.getStory()) != null) {
                    list = story3.getAttachments();
                } else {
                    list = null;
                }
                if (list != null && (!list.isEmpty())) {
                    metaData = l(list.get(0));
                }
            }
            if (metaData == null) {
                if (story2 != null) {
                    metaData = k(story2);
                } else {
                    metaData = null;
                }
            }
        }
        if (metaData == null) {
            CometFeedStoryDefaultContextLayoutStrategy contextLayout = cometSections.getContextLayout();
            if (contextLayout != null && (story = contextLayout.getStory()) != null) {
                metaData = k(story);
            } else {
                metaData = null;
            }
        }
        if (metaData == null || !CollectionsKt___CollectionsKt.P(a, metaData.getTypeName())) {
            return null;
        }
        return metaData;
    }

    public static final MetaData k(Story story) {
        List<StoryAttachment> attachments;
        MetaData metaData;
        cr3.f(story, "<this>");
        MetaData metaData2 = null;
        if (story.getAttachments() != null && (!attachments.isEmpty())) {
            List<StoryAttachment> attachments2 = story.getAttachments();
            cr3.c(attachments2);
            metaData = l(attachments2.get(0));
        } else {
            metaData = null;
        }
        if (metaData == null) {
            Story attachedStory = story.getAttachedStory();
            if (attachedStory != null) {
                metaData = k(attachedStory);
            } else {
                metaData = null;
            }
        }
        if (metaData == null) {
            CometSections cometSections = story.getCometSections();
            if (cometSections != null) {
                metaData2 = j(cometSections);
            }
            return metaData2;
        }
        return metaData;
    }

    public static final MetaData l(StoryAttachment storyAttachment) {
        MetaData metaData;
        StoryAttachmentPhotoStyleRenderer styles;
        AttachmentMetaData attachment;
        AllSubAttachments allSubAttachMents;
        List<ListNode> nodes;
        AttachmentMetaData attachment2;
        cr3.f(storyAttachment, "<this>");
        StoryAttachmentPhotoStyleRenderer styles2 = storyAttachment.getStyles();
        if (styles2 != null && (attachment2 = styles2.getAttachment()) != null) {
            metaData = attachment2.getMedia();
        } else {
            metaData = null;
        }
        if (metaData == null && (styles = storyAttachment.getStyles()) != null && (attachment = styles.getAttachment()) != null && (allSubAttachMents = attachment.getAllSubAttachMents()) != null && (nodes = allSubAttachMents.getNodes()) != null) {
            for (ListNode listNode : nodes) {
                if (listNode.getMedia() != null) {
                    return listNode.getMedia();
                }
            }
        }
        return metaData;
    }

    public static final List m(Story story) {
        List<ListNode> list;
        CometFeedStoryDefaultContextLayoutStrategy contextLayout;
        Story story2;
        CometFeedStoryDefaultContentStrategy content;
        Story story3;
        CometSections cometSections = story.getCometSections();
        ArrayList arrayList = null;
        if (cometSections != null && (content = cometSections.getContent()) != null && (story3 = content.getStory()) != null) {
            list = h(story3);
        } else {
            list = null;
        }
        if (list == null) {
            CometSections cometSections2 = story.getCometSections();
            if (cometSections2 != null && (contextLayout = cometSections2.getContextLayout()) != null && (story2 = contextLayout.getStory()) != null) {
                list = h(story2);
            } else {
                list = null;
            }
        }
        if (list != null) {
            for (ListNode listNode : list) {
                MetaData media = listNode.getMedia();
                if (media != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(media);
                }
            }
        }
        return arrayList;
    }

    public static final Profile n(RelayRenderingStrategy relayRenderingStrategy) {
        Profile profile;
        List<RelayRenderingStrategy> resultRenderingStrategies;
        Profile profile2;
        cr3.f(relayRenderingStrategy, "<this>");
        ViewModel viewMode = relayRenderingStrategy.getViewMode();
        if (viewMode != null) {
            profile = viewMode.getProfile();
        } else {
            profile = null;
        }
        if (profile == null && (resultRenderingStrategies = relayRenderingStrategy.getResultRenderingStrategies()) != null) {
            for (RelayRenderingStrategy relayRenderingStrategy2 : resultRenderingStrategies) {
                ViewModel viewMode2 = relayRenderingStrategy2.getViewMode();
                if (viewMode2 != null) {
                    profile2 = viewMode2.getProfile();
                } else {
                    profile2 = null;
                }
                if (profile2 != null) {
                    ViewModel viewMode3 = relayRenderingStrategy2.getViewMode();
                    if (viewMode3 != null) {
                        profile = viewMode3.getProfile();
                    } else {
                        profile = null;
                    }
                }
            }
        }
        return profile;
    }

    public static final String o(RelayRenderingStrategy relayRenderingStrategy) {
        String str;
        List<RelayRenderingStrategy> resultRenderingStrategies;
        List<SearchSnippetConfig> metaSnippetConfigs;
        String str2;
        PrimaryTextEntities primaryTextEntities;
        PrimaryTextEntities primaryTextEntities2;
        cr3.f(relayRenderingStrategy, "<this>");
        Profile n = n(relayRenderingStrategy);
        if (n != null && (primaryTextEntities2 = n.getPrimaryTextEntities()) != null) {
            str = primaryTextEntities2.getText();
        } else {
            str = null;
        }
        if (str == null) {
            ViewModel viewMode = relayRenderingStrategy.getViewMode();
            if (viewMode != null && (primaryTextEntities = viewMode.getPrimaryTextEntities()) != null) {
                str = primaryTextEntities.getText();
            } else {
                str = null;
            }
        }
        if (str == null && (resultRenderingStrategies = relayRenderingStrategy.getResultRenderingStrategies()) != null) {
            for (RelayRenderingStrategy relayRenderingStrategy2 : resultRenderingStrategies) {
                ViewModel viewMode2 = relayRenderingStrategy2.getViewMode();
                if (viewMode2 != null && (metaSnippetConfigs = viewMode2.getMetaSnippetConfigs()) != null) {
                    for (SearchSnippetConfig searchSnippetConfig : metaSnippetConfigs) {
                        TextWithEntities textWithEntities = searchSnippetConfig.getTextWithEntities();
                        if (textWithEntities != null) {
                            str2 = textWithEntities.getText();
                            continue;
                        } else {
                            str2 = null;
                            continue;
                        }
                        if (str2 != null) {
                            TextWithEntities textWithEntities2 = searchSnippetConfig.getTextWithEntities();
                            if (textWithEntities2 == null) {
                                return null;
                            }
                            return textWithEntities2.getText();
                        }
                    }
                    continue;
                }
            }
        }
        return str;
    }

    public static final String p(Story story) {
        List<StoryAttachment> attachments;
        String str;
        CometFeedStoryDefaultContextLayoutStrategy contextLayout;
        Story story2;
        CometFeedStoryDefaultContentStrategy content;
        Story story3;
        cr3.f(story, "<this>");
        String str2 = null;
        if (story.getAttachments() != null && (!attachments.isEmpty())) {
            List<StoryAttachment> attachments2 = story.getAttachments();
            cr3.c(attachments2);
            str = q(attachments2.get(0));
        } else {
            str = null;
        }
        if (str == null) {
            CometSections cometSections = story.getCometSections();
            if (cometSections != null && (content = cometSections.getContent()) != null && (story3 = content.getStory()) != null) {
                str = p(story3);
            } else {
                str = null;
            }
        }
        if (str == null) {
            CometSections cometSections2 = story.getCometSections();
            if (cometSections2 != null && (contextLayout = cometSections2.getContextLayout()) != null && (story2 = contextLayout.getStory()) != null) {
                str2 = p(story2);
            }
            return str2;
        }
        return str;
    }

    public static final String q(StoryAttachment storyAttachment) {
        FBShortsShareAttachmentStyleInfo fBShortsShareAttachmentStyleInfo;
        FbShortsStory fbShortsStory;
        ShortFormVideoContext shortFormVideoContext;
        AttachmentMetaData attachment;
        List<FBShortsShareAttachmentStyleInfo> styleInfos;
        cr3.f(storyAttachment, "<this>");
        StoryAttachmentPhotoStyleRenderer styles = storyAttachment.getStyles();
        if (styles != null && (attachment = styles.getAttachment()) != null && (styleInfos = attachment.getStyleInfos()) != null) {
            fBShortsShareAttachmentStyleInfo = styleInfos.get(0);
        } else {
            fBShortsShareAttachmentStyleInfo = null;
        }
        if (fBShortsShareAttachmentStyleInfo == null || (fbShortsStory = fBShortsShareAttachmentStyleInfo.getFbShortsStory()) == null || (shortFormVideoContext = fbShortsStory.getShortFormVideoContext()) == null) {
            return null;
        }
        return shortFormVideoContext.getFirstFrameThumbnail();
    }

    public static final String r(MetaData metaData) {
        String uri;
        Video video;
        ThumbnailImage thumbnailImage;
        cr3.f(metaData, "<this>");
        if (cr3.a("Photo", metaData.getTypeName())) {
            ProfilePicture photoImage = metaData.getPhotoImage();
            if (photoImage == null || (uri = photoImage.getUri()) == null) {
                ThumbnailImage image = metaData.getImage();
                if (image == null) {
                    return null;
                }
                return image.getUri();
            }
        } else if (cr3.a("Video", metaData.getTypeName())) {
            ThumbnailImage thumbnailImage2 = metaData.getThumbnailImage();
            if (thumbnailImage2 == null || (uri = thumbnailImage2.getUri()) == null) {
                VideoAttachmentGridRenderer videoGridRenderer = metaData.getVideoGridRenderer();
                if (videoGridRenderer != null && (video = videoGridRenderer.getVideo()) != null && (thumbnailImage = video.getThumbnailImage()) != null) {
                    uri = thumbnailImage.getUri();
                } else {
                    uri = null;
                }
                if (uri == null) {
                    ThumbnailImage image2 = metaData.getImage();
                    if (image2 == null) {
                        return null;
                    }
                    return image2.getUri();
                }
            }
        } else if (cr3.a("GenericAttachmentMedia", metaData.getTypeName())) {
            ThumbnailImage largeShareImage = metaData.getLargeShareImage();
            if (largeShareImage == null || (uri = largeShareImage.getUri()) == null) {
                ThumbnailImage croppedImage = metaData.getCroppedImage();
                if (croppedImage == null) {
                    return null;
                }
                return croppedImage.getUri();
            }
        } else {
            return metaData.getUrl();
        }
        return uri;
    }

    public static final String s(Story story) {
        String str;
        CometFeedStoryDefaultContentStrategy content;
        Story story2;
        CometFeedStoryDefaultContextLayoutStrategy contextLayout;
        Story story3;
        CometFeedStoryDirectedTitleStrategy title;
        Story story4;
        cr3.f(story, "<this>");
        TextWithEntities title2 = story.getTitle();
        String str2 = null;
        if (title2 != null) {
            str = title2.getText();
        } else {
            str = null;
        }
        if (str == null) {
            CometSections cometSections = story.getCometSections();
            if (cometSections != null && (title = cometSections.getTitle()) != null && (story4 = title.getStory()) != null) {
                str = s(story4);
            } else {
                str = null;
            }
        }
        if (str == null) {
            CometSections cometSections2 = story.getCometSections();
            if (cometSections2 != null && (contextLayout = cometSections2.getContextLayout()) != null && (story3 = contextLayout.getStory()) != null) {
                str = s(story3);
            } else {
                str = null;
            }
        }
        if (str == null) {
            CometSections cometSections3 = story.getCometSections();
            if (cometSections3 != null && (content = cometSections3.getContent()) != null && (story2 = content.getStory()) != null) {
                str2 = s(story2);
            }
            return str2;
        }
        return str;
    }
}
