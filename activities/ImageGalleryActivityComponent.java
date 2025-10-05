package com.google.android.ExoTrace.activities;

import com.google.android.ExoTrace.ApplicationComponent;
import com.google.android.ExoTrace.inject.PerActivity;

import dagger.Component;

@PerActivity
@Component(modules = ImageGalleryActivityModule.class, dependencies = ApplicationComponent.class)
public interface ImageGalleryActivityComponent {
  void inject(ImageGalleryActivity activity);
}
