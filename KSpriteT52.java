import javafx.scene.image.Image;
import java.util.*;

/**
 * 主砲−戦艦
 */
public class KSpriteT52 extends KSpriteT00 implements KConstant {

	/** 被弾数 */
	private		int					hidan		= 0;

	/** スプライトグループ */
	private		KSpriteGroupT51		spriteGroup	= null;

	/** 時間 */
	private		int					time		= 0;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT52_0 = null;
		Image imageT52_1 = null;

		imageT52_0 = KImage.getImage("image/imageT52_0.gif");
		imageT52_1 = KImage.getImage("image/imageT52_1.gif");

		KSpriteT52.setImage(KSpriteT52.class, new Image[]{
			imageT52_0,
			imageT52_1
		});

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteT52(KPanel panel, KSpriteGroupT51 spriteGroup){

		super(panel);

		// スプライトグループを保持
		this.spriteGroup = spriteGroup;

		// 時間を初期化
		time = -300;

	} // end KSpriteT52

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		// 親クラスを実行する
		super.run();

		// 時間＋１
		time++;

		// 撃墜している場合、
		if(isBomb()){
			// リターン
			return;
		}

		// ビーム充填タイミングの場合、
		if(time == 210){

			// レーザーT52
			((KCtrlSKK)panel.getKCtrl()).chargeT52();

		// ビーム充填タイミングの場合、
		}else if(210 < time && time < 300){

			// イメージを設定
			setImage((time % 4) / 2);

		// ビーム発射タイミングの場合、
		}else if(time == 300){

			// レーザーT52
			((KCtrlSKK)panel.getKCtrl()).laserT52();

		// ビーム発射タイミングの場合、
		}else if(time > 300 && time % 2 == 0){

			// イメージを設定
			setImage((time % 4) / 2);

			// ビーム発射タイミングの場合、
			if(time % 2 == 0){

				// ビームを生成
				KSpriteT9C spriteT9C = new KSpriteT9C(super.getKPanel(), this, time);
				// スプライト層に追加
				super.getKPanel().addSprite(LAYOUT_TEKI, spriteT9C);

			}

		}

		// 発射が終わったら、
		if(time > 480){

			// イメージを設定
			setImage(0);

			// 時間を元に戻す
			time = (int)(Math.random() * 180);

		}

	} // end run

	/**
	 * 爆発
	 */
	public void bomb(){

		// 被弾数＋１
		hidan++;

		// 被弾数が200未満の場合、
		if(hidan < 200){

			// 耐える音
			((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

			// リターン
			return;
		}

		// 5000点
		((KCtrlSKK)panel.getKCtrl()).addScore(5000);

		super.bomb();

		// スプライトグループに削除を通知
		spriteGroup.removeSprite();

	} // end bomb

}
