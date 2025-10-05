package com.google.android.ExoTrace.activities;

import com.google.android.ExoTrace.ApplicationComponent;
import com.google.android.ExoTrace.activities.dialogs.EulaDialogFragment;
import com.google.android.ExoTrace.activities.dialogs.WhatsNewDialogFragment;
import com.google.android.ExoTrace.inject.PerActivity;

import dagger.Component;

/**
 * Created by johntaylor on 4/2/16.
 */
@PerActivity
@Component(modules = SplashScreenModule.class, dependencies = ApplicationComponent.class)
public interface SplashScreenComponent extends EulaDialogFragment.ActivityComponent,
    WhatsNewDialogFragment.ActivityComponent {
  void inject(SplashScreenActivity activity);
}
