import java.util.List;
import javafx.scene.image.Image;

/**
 * 主砲−戦艦
 */
public class KSpriteT9C extends KSprite implements KConstant {

	/** 閃光時間 */
	private		int		timeSenkou	= 0;

	/** 時間 */
	private		int		time 		= 0;

	/** 移動量 */
	private		int		mY			= 32;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT9C = null;

		imageT9C = KImage.getImage("image/imageT9C.gif");

		KSpriteT9C.setImage(KSpriteT9C.class, imageT9C);

	} // end initImage

	/**
	 * コンストラクタ
	 * <pre>
	 * ビームです。
	 * </pre>
	 */
	public KSpriteT9C(KPanel panel, KSprite sprite, int timeSenkou){

		super(panel);

		// 閃光時間を保持
		this.timeSenkou = timeSenkou;

		// 位置を保持
		double x = sprite.getLayoutX() + sprite.getWidth() / 2 - 28;
		double y = sprite.getLayoutY() + sprite.getHeight();

		super.setLayoutX(x);
		super.setLayoutY(y);

	} // end KSpriteT9C

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		time++;
		timeSenkou++;

		double x = super.getLayoutX();
		double y = super.getLayoutY();

		if(time < 60){

			// 移動
			y = y + 1;

		}else{

			// 移動
			y = y + mY;

			// 表示制御
			super.setVisible((timeSenkou % 3 < 2));

		}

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
		if(xSpriteShip + 4 < (x + super.getWidth()) && x < (xSpriteShip + spriteShip.getWidth() - 4) &&
				ySpriteShip + 4 < (y + super.getHeight()) && y < (ySpriteShip + spriteShip.getHeight() - 4)){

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
