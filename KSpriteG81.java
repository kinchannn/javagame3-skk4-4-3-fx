import java.util.*;
import javafx.scene.image.Image;

/**
 * ゴールドビル
 * G81 Gold Building
 */
public class KSpriteG81 extends KSpriteG00 implements KConstant {

	/** 被弾数 */
	private		int					hidan		= 0;

	/** フェーズ */
	private		int					phase		= 0;

	/** 時間 */
	private		int					time		= 0;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageG81_0 = null;
		Image imageG81_1 = null;
		Image imageG81_2 = null;
		Image imageG81_3 = null;
		Image imageG81_4 = null;
		Image imageG81_5 = null;
		Image imageG81_6 = null;

		imageG81_0 = KImage.getImage("image/imageG81_0.gif");
		imageG81_1 = KImage.getImage("image/imageG81_1.gif");
		imageG81_2 = KImage.getImage("image/imageG81_2.gif");
		imageG81_3 = KImage.getImage("image/imageG81_3.gif");
		imageG81_4 = KImage.getImage("image/imageG81_4.gif");
		imageG81_5 = KImage.getImage("image/imageG81_5.gif");
		imageG81_6 = KImage.getImage("image/imageG81_6.gif");

		KSpriteG81.setImage(KSpriteG81.class, new Image[]{
			imageG81_0,
			imageG81_1,
			imageG81_2,
			imageG81_3,
			imageG81_4,
			imageG81_5,
			imageG81_6
		});

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteG81(KPanel panel, double x, int jimen){

		super(panel);

		// G82の場合、
		if(jimen == G82){
			// イメージ反転
			super.setScaleX(-1);
		}

		setImage(1);

		super.setLayoutX(x);
		super.setLayoutY(-128);

	} // end KSpriteG81

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		// スーパークラスを呼び出す
		// 移動はスーパークラスで制御
		super.run();

		// 時間＋１
		time++;

		// フェーズ毎に処理
		switch(phase){

			// 攻撃中
			case 0:

				// 時間がきた場合、
				if(time % 100 == 0){

					// ビーム発射
					KSpriteT99 spriteT99 = new KSpriteT99(super.getKPanel(), this, 4);

					// 発射位置を補正
					spriteT99.setLayoutY(spriteT99.getLayoutY() - 24);

					super.getKPanel().addSprite(LAYOUT_TEKI, spriteT99);

				} // end if 時間がきた場合

				// ブレイク
				break;

			// 砲台破壊中
			case 1:

				// 0.25秒
				if(time < 15){

					// イメージを入れ替え
					setImage(2);

				// 0.50秒
				}else if(time < 30){

					// イメージを入れ替え
					setImage(3);

				// 0.75秒
				}else if(time < 45){

					// イメージを入れ替え
					setImage(2);

				// 0.5秒
				}else{

					// イメージを入れ替え
					setImage(4);
					// フェーズを砲台なしへ
					phase = 2;

				} // end if

				// ブレイク
				break;

			// 破壊
			case 3:

				// イメージを入れ替え
				setImage(time / 20 % 2 + 5);

				// ブレイク
				break;

			// デフォルト
			default:

				// ブレイク
				break;

		} // end switch

	} // end run

	/**
	 * 爆発
	 */
	public void bomb(){

		// 攻撃中 でも 砲台破壊中 でも 砲台なし でもない場合、
		if(phase != 0 && phase != 1 && phase != 2){

			// リターン
			return;
		}

		// 被弾数＋１
		hidan++;

		// 被弾数が24未満の場合、
		if(hidan < 24){

			// 耐える音
			((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

			// 被弾数が4の場合、
			if(hidan == 4){

				// フェーズを砲台破壊中へ
				phase = 1;
				time = 0;

			} // end if

			// リターン
			return;
		}

		// フェーズを破壊へ
		phase = 3;
		time = 0;

		// 300点
		((KCtrlSKK)panel.getKCtrl()).addScore(300);

		// 地上物爆発音スタート
		((KCtrlSKK)panel.getKCtrl()).startWaveJimenBomb();

	} // end bomb

	/**
	 * 当たり判定
	 * @return true：する ／ false：しない
	 */
	public boolean isHanteiAtari(){

		// フェーズが破壊の場合、
		if(phase == 3){
			// 当たり判定はしない
			return false;
		}

		// 当たり判定はする
		return true;

	} // end isHanteiAtari

}
