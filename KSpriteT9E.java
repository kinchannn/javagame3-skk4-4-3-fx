import java.util.List;
import javafx.scene.image.Image;

/**
 * ビーム−フェニックス
 */
public class KSpriteT9E extends KSprite implements KConstant {

	/** 時間 */
	private		int		time 		= 0;

	/** 移動量 */
	private		int		mY			= 16;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT9E_01 = null;
		Image imageT9E_02 = null;

		imageT9E_01 = KImage.getImage("image/imageT9E_01.gif");
		imageT9E_02 = KImage.getImage("image/imageT9E_02.gif");

		KSpriteT9E.setImage(KSpriteT9E.class, new Image[]{
			imageT9E_01,
			imageT9E_02
		});

	} // end initImage

	/**
	 * コンストラクタ
	 * <pre>
	 * ビームです。
	 * </pre>
	 */
	public KSpriteT9E(KPanel panel){

		super(panel);

		// 位置を保持
		double x = KSpriteT35.X + 32 - super.getImage().getWidth() / 2;
		double y = KSpriteT35.Y;

		super.setLayoutX(x);
		super.setLayoutY(y);

	} // end KSpriteT9E

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		time++;

		double x = super.getLayoutX();
		double y = super.getLayoutY();

		if(time < 60){

			// 移動
			y = y + 1;

		}else{

			// 移動
			y = y + mY;

		}

		// イメージを設定
		super.setImage((time % 6) / 3);

		if(y > HEIGHT){
			super.removeSprite();
		}

		super.setLayoutY(y);

		// 自機を取得
		KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

		// 位置を取得
		double xSpriteShip = spriteShip.getLayoutX();
		double ySpriteShip = spriteShip.getLayoutY();

		// 当たり判定
		if(xSpriteShip + 16 < (x + super.getWidth()) && x < (xSpriteShip + spriteShip.getWidth() - 16) &&
				ySpriteShip + 16 < (y + super.getHeight()) && y < (ySpriteShip + spriteShip.getHeight() - 16)){

			// 被弾中の場合、
			if(spriteShip.isHidan()){

				// なにもしない

			// 被弾中ではない場合、
			}else{

				// 被弾処理
				spriteShip.hidan();

			} // end if 被弾中ではない場合

		} // end if 当たり判定

	} // end run

}
