package com.pasich.mynotes.ui.view.activity;

import static com.google.common.truth.Truth.assertThat;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import com.pasich.mynotes.R;
import com.pasich.mynotes.databinding.ActivitySupportBinding;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 35)
public class SupportActivityLayoutTest {

    @Test
    public void supportScreenOffersPlayBillingRatingAndContactWithoutExternalDonationRow() {
        Activity activity = Robolectric.buildActivity(Activity.class).setup().get();
        activity.setTheme(R.style.DefaultTheme);
        ActivitySupportBinding binding =
                ActivitySupportBinding.inflate(activity.getLayoutInflater());
        View root = binding.getRoot();

        LinearLayout otherSupport = root.findViewById(R.id.donation_content);
        assertThat(otherSupport.getChildCount()).isEqualTo(1);
        assertThat(otherSupport.getChildAt(0).getId()).isEqualTo(R.id.rate_app);
        assertThat(root.<View>findViewById(R.id.show_purchases_button)).isNotNull();
        assertThat(root.<View>findViewById(R.id.telegramSend)).isNotNull();
        assertThat(root.<View>findViewById(R.id.emailSend)).isNotNull();
    }
}
