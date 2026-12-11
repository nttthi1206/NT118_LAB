package uit.edu.vn.lab05_1.bai1;

import android.app.Activity;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

import uit.edu.vn.lab05_1.R;

/**
 * BAI TAP 1: Su dung Animation tu file XML (res/anim/anim_*.xml).
 * Gom 10 hieu ung: Fade In, Fade Out, Blink, Zoom In, Zoom Out,
 * Rotate, Move, Slide Up, Bounce, Combine.
 */
public class Bai1XmlAnimation {

    private final Activity activity;
    private final ImageView ivUitLogo;
    private final Animation.AnimationListener animationListener;

    private Button btnFadeInXml, btnFadeOutXml, btnBlinkXml, btnZoomInXml, btnZoomOutXml,
            btnRotateXml, btnMoveXml, btnSlideUpXml, btnBounceXml, btnCombineXml;

    public Bai1XmlAnimation(Activity activity,
                            ImageView ivUitLogo,
                            Animation.AnimationListener animationListener) {
        this.activity = activity;
        this.ivUitLogo = ivUitLogo;
        this.animationListener = animationListener;
    }

    public void setup() {
        findViewsByIds();

        // Gan su kien click cho 10 nut cot "From XML"
        handleClickAnimationXml(btnFadeInXml, R.anim.anim_fade_in);
        handleClickAnimationXml(btnFadeOutXml, R.anim.anim_fade_out);
        handleClickAnimationXml(btnBlinkXml, R.anim.anim_blink);
        handleClickAnimationXml(btnZoomInXml, R.anim.anim_zoom_in);
        handleClickAnimationXml(btnZoomOutXml, R.anim.anim_zoom_out);
        handleClickAnimationXml(btnRotateXml, R.anim.anim_rotate);
        handleClickAnimationXml(btnMoveXml, R.anim.anim_move);
        handleClickAnimationXml(btnSlideUpXml, R.anim.anim_slide_up);
        handleClickAnimationXml(btnBounceXml, R.anim.anim_bounce);
        handleClickAnimationXml(btnCombineXml, R.anim.anim_combine);
    }

    private void findViewsByIds() {
        btnFadeInXml = activity.findViewById(R.id.btn_fade_in_xml);
        btnFadeOutXml = activity.findViewById(R.id.btn_fade_out_xml);
        btnBlinkXml = activity.findViewById(R.id.btn_blink_xml);
        btnZoomInXml = activity.findViewById(R.id.btn_zoom_in_xml);
        btnZoomOutXml = activity.findViewById(R.id.btn_zoom_out_xml);
        btnRotateXml = activity.findViewById(R.id.btn_rotate_xml);
        btnMoveXml = activity.findViewById(R.id.btn_move_xml);
        btnSlideUpXml = activity.findViewById(R.id.btn_slide_up_xml);
        btnBounceXml = activity.findViewById(R.id.btn_bounce_xml);
        btnCombineXml = activity.findViewById(R.id.btn_combine_xml);
    }

    private void handleClickAnimationXml(Button btn, int animId) {
        final Animation animation = AnimationUtils.loadAnimation(activity, animId);
        animation.setAnimationListener(animationListener);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivUitLogo.startAnimation(animation);
            }
        });
    }
}
