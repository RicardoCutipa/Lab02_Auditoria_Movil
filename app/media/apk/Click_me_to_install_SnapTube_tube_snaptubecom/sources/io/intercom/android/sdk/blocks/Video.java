package io.intercom.android.sdk.blocks;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.VisibleForTesting;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.blocks.lib.VideoProvider;
import io.intercom.android.sdk.blocks.lib.interfaces.VideoBlock;
import io.intercom.android.sdk.blocks.lib.models.BlockMetadata;
import io.intercom.android.sdk.blocks.views.VideoPreviewView;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.logger.LumberMill;
import io.intercom.android.sdk.utilities.BlockUtils;
import io.intercom.android.sdk.utilities.IntentUtils;
import java.io.IOException;
import o.gk6;
import o.ig0;
import o.kg0;
import org.json.JSONArray;
import org.json.JSONException;
/* loaded from: classes5.dex */
class Video implements VideoBlock {
    private final Api api;
    private final Provider<AppConfig> appConfigProvider;
    private final StyleType style;
    private final Twig twig = LumberMill.getLogger();

    /* renamed from: io.intercom.android.sdk.blocks.Video$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$io$intercom$android$sdk$blocks$lib$VideoProvider;

        static {
            int[] iArr = new int[VideoProvider.values().length];
            $SwitchMap$io$intercom$android$sdk$blocks$lib$VideoProvider = iArr;
            try {
                iArr[VideoProvider.WISTIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$VideoProvider[VideoProvider.YOUTUBE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$VideoProvider[VideoProvider.VIMEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$VideoProvider[VideoProvider.LOOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Video(StyleType styleType, Api api, Provider<AppConfig> provider) {
        this.style = styleType;
        this.api = api;
        this.appConfigProvider = provider;
    }

    private void addClickListenerOnThumbnailView(final ImageView imageView, final String str) {
        if (this.style != StyleType.CHAT_FULL) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.blocks.Video.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.setFlags(268435456);
                    IntentUtils.safelyOpenIntent(imageView.getContext(), intent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getThumbnailUrlFromOembedResponse(o.gk6 r7) {
        /*
            r6 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d org.json.JSONException -> L1f
            o.hk6 r2 = r7.a()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d org.json.JSONException -> L1f
            java.lang.String r2 = r2.string()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d org.json.JSONException -> L1f
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d org.json.JSONException -> L1f
            o.hk6 r7 = r7.a()
            r7.close()
            r0 = r1
            goto L49
        L1b:
            r0 = move-exception
            goto L5d
        L1d:
            r1 = move-exception
            goto L21
        L1f:
            r1 = move-exception
            goto L45
        L21:
            com.intercom.twig.Twig r2 = r6.twig     // Catch: java.lang.Throwable -> L1b
            java.lang.String r3 = "ErrorObject"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1b
            r4.<init>()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r5 = "Couldn't read response body: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L1b
            r4.append(r1)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L1b
            r2.internal(r3, r1)     // Catch: java.lang.Throwable -> L1b
        L3d:
            o.hk6 r7 = r7.a()
            r7.close()
            goto L49
        L45:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L1b
            goto L3d
        L49:
            java.lang.String r7 = "thumbnail_url"
            java.lang.String r7 = r0.optString(r7)
            java.lang.String r0 = "?image_crop_resized"
            int r0 = r7.indexOf(r0)
            if (r0 <= 0) goto L5c
            r1 = 0
            java.lang.String r7 = r7.substring(r1, r0)
        L5c:
            return r7
        L5d:
            o.hk6 r7 = r7.a()
            r7.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.intercom.android.sdk.blocks.Video.getThumbnailUrlFromOembedResponse(o.gk6):java.lang.String");
    }

    @Override // io.intercom.android.sdk.blocks.lib.interfaces.VideoBlock
    public View addVideo(String str, VideoProvider videoProvider, String str2, BlockMetadata blockMetadata, ViewGroup viewGroup) {
        VideoPreviewView videoPreviewView = new VideoPreviewView(viewGroup.getContext(), this.appConfigProvider, this.style);
        fetchThumbnail(videoProvider, str2, videoPreviewView);
        BlockUtils.setLayoutMarginsAndGravity(videoPreviewView, 8388611, blockMetadata.isLastObject());
        return videoPreviewView;
    }

    public void createThumbnail(VideoPreviewView videoPreviewView, String str, String str2) {
        videoPreviewView.displayThumbnail(str2);
        addClickListenerOnThumbnailView(videoPreviewView.getThumbnailImageView(), str);
    }

    @VisibleForTesting
    public void fetchThumbnail(VideoProvider videoProvider, final String str, final VideoPreviewView videoPreviewView) {
        final ImageView thumbnailImageView = videoPreviewView.getThumbnailImageView();
        int i = AnonymousClass5.$SwitchMap$io$intercom$android$sdk$blocks$lib$VideoProvider[videoProvider.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.api.getVideo("https://www.useloom.com/v1/oembed?url=https://www.useloom.com/embed/" + str, new kg0() { // from class: io.intercom.android.sdk.blocks.Video.3
                            @Override // o.kg0
                            public void onFailure(ig0 ig0Var, IOException iOException) {
                                videoPreviewView.showFailedImage();
                            }

                            @Override // o.kg0
                            public void onResponse(ig0 ig0Var, gk6 gk6Var) {
                                if (gk6Var.isSuccessful()) {
                                    final String str2 = "https://www.useloom.com/embed/" + str;
                                    final String thumbnailUrlFromOembedResponse = Video.this.getThumbnailUrlFromOembedResponse(gk6Var);
                                    thumbnailImageView.post(new Runnable() { // from class: io.intercom.android.sdk.blocks.Video.3.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                            Video.this.createThumbnail(videoPreviewView, str2, thumbnailUrlFromOembedResponse);
                                        }
                                    });
                                    return;
                                }
                                videoPreviewView.showFailedImage();
                            }
                        });
                        return;
                    }
                    return;
                }
                this.api.getVideo("https://vimeo.com/api/v2/video/" + str + ".json", new kg0() { // from class: io.intercom.android.sdk.blocks.Video.2
                    @Override // o.kg0
                    public void onFailure(ig0 ig0Var, IOException iOException) {
                        videoPreviewView.showFailedImage();
                    }

                    @Override // o.kg0
                    public void onResponse(ig0 ig0Var, gk6 gk6Var) {
                        if (gk6Var.isSuccessful()) {
                            try {
                                if (gk6Var.a() != null) {
                                    try {
                                        final String string = new JSONArray(gk6Var.a().string()).getJSONObject(0).getString("thumbnail_large");
                                        thumbnailImageView.post(new Runnable() { // from class: io.intercom.android.sdk.blocks.Video.2.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                                Video video = Video.this;
                                                VideoPreviewView videoPreviewView2 = videoPreviewView;
                                                video.createThumbnail(videoPreviewView2, "https://player.vimeo.com/video/" + str, string);
                                            }
                                        });
                                    } catch (IOException e) {
                                        Twig twig = Video.this.twig;
                                        twig.internal("ErrorObject", "Couldn't read response body: " + e.getMessage());
                                    } catch (JSONException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                            } finally {
                                gk6Var.a().close();
                            }
                        }
                    }
                });
                return;
            }
            createThumbnail(videoPreviewView, "https://www.youtube.com/watch?v=" + str, "https://img.youtube.com/vi/" + str + "/default.jpg");
            return;
        }
        this.api.getVideo("https://fast.wistia.com/oembed?url=https://home.wistia.com/medias/" + str, new kg0() { // from class: io.intercom.android.sdk.blocks.Video.1
            @Override // o.kg0
            public void onFailure(ig0 ig0Var, IOException iOException) {
                videoPreviewView.showFailedImage();
            }

            @Override // o.kg0
            public void onResponse(ig0 ig0Var, gk6 gk6Var) {
                if (gk6Var.isSuccessful()) {
                    final String str2 = "https://fast.wistia.net/embed/iframe/" + str;
                    final String thumbnailUrlFromOembedResponse = Video.this.getThumbnailUrlFromOembedResponse(gk6Var);
                    thumbnailImageView.post(new Runnable() { // from class: io.intercom.android.sdk.blocks.Video.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            Video.this.createThumbnail(videoPreviewView, str2, thumbnailUrlFromOembedResponse);
                        }
                    });
                    return;
                }
                videoPreviewView.showFailedImage();
            }
        });
    }
}
