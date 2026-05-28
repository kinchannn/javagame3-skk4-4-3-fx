import java.util.*;
import javafx.scene.image.Image;
import javafx.scene.Node;

/**
 * サンドマスター砲弾
 */
public class KSpriteT98 extends KSprite implements KConstant {

	/** 移動量 */
	private		double		mX 		= 0d;
	private		double		mY 		= 0d;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT98 = null;

		imageT98 = KImage.getImage("image/imageT98.gif");

		KSpriteT98.setImage(KSpriteT98.class, imageT98);

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteT98(KPanel panel, KSprite sprite, int speed){

		super(panel);

		// 自機を取得
		KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

		// 位置を設定
		double x = sprite.getLayoutX() + sprite.getWidth() / 2;
		double y = sprite.getLayoutY() + sprite.getHeight() / 2;

		double dx = spriteShip.getLayoutX() - x + spriteShip.getWidth() / 2;
		double dy = spriteShip.getLayoutY() - y + spriteShip.getHeight() / 2;

		// 距離を計算
		double dxdy = Math.sqrt(dx * dx + dy * dy);

		// 到達までの時間を取得
		double time = dxdy / speed;

		// XY方向の速さを取得
		mX = dx / time;
		mY = dy / time;

		super.setLayoutX(x);
		super.setLayoutY(y);

	} // end KSpriteT98

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// 移動
		x = x + mX;
		y = y + mY;

		// 画面の外に出た場合、
		if(x < 0 || x > WIDTH || y < 0 || y > HEIGHT){
			// スプライトを消す
			super.removeSprite();
		}

		super.setLayoutX(x);
		super.setLayoutY(y);

		//
		// 自機当たり判定
		//

		// 自機を取得
		KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

		// 自機XY取得
		double xSpriteShip = spriteShip.getLayoutX();
		double ySpriteShip = spriteShip.getLayoutY();

		// 大きさ取得
		double intWidthSpriteShip = spriteShip.getFitWidth();
		double intHeightSpriteShip = spriteShip.getFitHeight();

		// 自機当たり判定
		if((xSpriteShip < x && x + this.getFitWidth() < xSpriteShip + intWidthSpriteShip) &&
						(ySpriteShip < y && y + this.getFitHeight() < ySpriteShip + intHeightSpriteShip)){

			// 被弾中の場合、
			if(spriteShip.isHidan()){

				// リターン
				return;

			}

			// 被弾処理
			spriteShip.hidan();

			// スプライトを消す
			super.removeSprite();

		} // end if 自機当たり判定

	} // end run

}
