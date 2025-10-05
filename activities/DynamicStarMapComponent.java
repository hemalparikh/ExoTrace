package com.google.android.ExoTrace.activities;

import com.google.android.ExoTrace.ApplicationComponent;
import com.google.android.ExoTrace.activities.dialogs.EulaDialogFragment;
import com.google.android.ExoTrace.activities.dialogs.HelpDialogFragment;
import com.google.android.ExoTrace.activities.dialogs.MultipleSearchResultsDialogFragment;
import com.google.android.ExoTrace.activities.dialogs.NoSearchResultsDialogFragment;
import com.google.android.ExoTrace.activities.dialogs.NoSensorsDialogFragment;
import com.google.android.ExoTrace.activities.dialogs.TimeTravelDialogFragment;
import com.google.android.ExoTrace.inject.PerActivity;

import dagger.Component;

/**
 * Created by johntaylor on 3/29/16.
 */
@PerActivity
@Component(modules = DynamicStarMapModule.class, dependencies = ApplicationComponent.class)
public interface DynamicStarMapComponent extends EulaDialogFragment.ActivityComponent,
    TimeTravelDialogFragment.ActivityComponent, HelpDialogFragment.ActivityComponent,
    NoSearchResultsDialogFragment.ActivityComponent,
    MultipleSearchResultsDialogFragment.ActivityComponent,
    NoSensorsDialogFragment.ActivityComponent {
  void inject(DynamicStarMapActivity activity);
}

