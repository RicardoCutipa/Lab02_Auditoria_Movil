package com.intercom.input.gallery;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.intercom.composer.WindowUtil;
/* loaded from: classes2.dex */
public class GalleryLightBoxActivity extends AppCompatActivity {
    private static final String KEY_FRAGMENT_CLASS = "fragment_class";
    private Class<? extends GalleryLightBoxFragment> fragmentClass;
    @VisibleForTesting
    FragmentManager fragmentManager;
    @VisibleForTesting
    GalleryImage galleryImage;

    public static Intent createIntent(Context context, GalleryImage galleryImage, Class<? extends GalleryLightBoxFragment> cls) {
        return new Intent(context, GalleryLightBoxActivity.class).putExtra(GalleryInputFullScreenActivity.GALLERY_IMAGE, galleryImage).putExtra(KEY_FRAGMENT_CLASS, cls);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.intercom_composer_stay, R.anim.intercom_composer_slide_down);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Window window = getWindow();
        super.onCreate(bundle);
        setContentView(R.layout.intercom_composer_activity_gallery_lightbox);
        WindowUtil.setFullscreenWindow(window, R.color.intercom_composer_status_bar);
        Intent intent = getIntent();
        this.galleryImage = (GalleryImage) intent.getParcelableExtra(GalleryInputFullScreenActivity.GALLERY_IMAGE);
        this.fragmentClass = ClassUtils.cast(intent.getSerializableExtra(KEY_FRAGMENT_CLASS));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        this.fragmentManager = supportFragmentManager;
        int i = R.id.fragment_container;
        if (supportFragmentManager.findFragmentById(i) == null) {
            GalleryLightBoxFragment galleryLightBoxFragment = (GalleryLightBoxFragment) ClassUtils.instantiate(this.fragmentClass);
            galleryLightBoxFragment.setArguments(GalleryLightBoxFragment.createArgs(this.galleryImage));
            this.fragmentManager.beginTransaction().replace(i, galleryLightBoxFragment).commit();
        }
    }
}
