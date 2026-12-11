package uit.edu.vn.lab05_1.bai3;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;

import uit.edu.vn.lab05_1.R;

/**
 * BAI TAP 3: Tao animation khi start Activity moi.
 * Khi click vao ivUitLogo, mo Main2Activity voi hieu ung truot day
 * tu phai qua trai (slide_in_right & slide_out_left).
 */
public class Bai3ActivityTransition {

    private final Activity activity;
    private final ImageView ivUitLogo;

    public Bai3ActivityTransition(Activity activity, ImageView ivUitLogo) {
        this.activity = activity;
        this.ivUitLogo = ivUitLogo;
    }

    public void setup() {
        ivUitLogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iNewActivity = new Intent(activity, Main2Activity.class);
                activity.startActivity(iNewActivity);
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                    activity.overridePendingTransition(
                            R.anim.slide_in_right,
                            R.anim.slide_out_left
                    );
                }
            }
        });
    }
}
