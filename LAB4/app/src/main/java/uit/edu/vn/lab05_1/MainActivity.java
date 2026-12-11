package uit.edu.vn.lab05_1;

import android.os.Bundle;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import uit.edu.vn.lab05_1.bai1.Bai1XmlAnimation;
import uit.edu.vn.lab05_1.bai2.Bai2CodeAnimation;
import uit.edu.vn.lab05_1.bai3.Bai3ActivityTransition;

/**
 * Man hinh chinh cua Lab04_24521654_NGUYENTHITRANGTHI
 * - Bai 1: uit.edu.vn.lab05_1.bai1.Bai1XmlAnimation
 * - Bai 2: uit.edu.vn.lab05_1.bai2.Bai2CodeAnimation
 * - Bai 3: uit.edu.vn.lab05_1.bai3.Bai3ActivityTransition & Main2Activity
 */
public class MainActivity extends AppCompatActivity {

    private ImageView ivUitLogo;
    private Animation.AnimationListener animationListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ivUitLogo = findViewById(R.id.iv_uit_logo);
        initVariables();

        // Bai tap 1: Animation tu file XML (cot From XML)
        new Bai1XmlAnimation(this, ivUitLogo, animationListener).setup();

        // Bai tap 2: Animation tu code Java (cot From CODE)
        new Bai2CodeAnimation(this, ivUitLogo, animationListener).setup();

        // Bai tap 3: Chuyen Activity voi hieu ung truot tu phai qua trai khi click logo
        new Bai3ActivityTransition(this, ivUitLogo).setup();
    }

    private void initVariables() {
        animationListener = new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                Toast.makeText(getApplicationContext(), "Animation Stopped",
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        };
    }
}
