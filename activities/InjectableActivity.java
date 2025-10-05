package com.google.android.ExoTrace.activities;

import android.app.Activity;

import com.google.android.ExoTrace.ApplicationComponent;
import com.google.android.ExoTrace.StardroidApplication;

/**
 * Base class for all activities injected by Dagger.
 *
 * Created by johntaylor on 4/9/16.
 */
public abstract class InjectableActivity extends Activity {
  protected ApplicationComponent getApplicationComponent() {
    return ((StardroidApplication) getApplication()).getApplicationComponent();
  }
}
