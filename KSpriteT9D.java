import java.util.*;
import javafx.scene.image.Image;
import javafx.scene.Node;

/**
 * 炎
 */
public class KSpriteT9D extends KSprite implements KConstant {

	/** 移動量 */
	private		double		mX 		= 0d;
	private		double		mY 		= 0d;

	/** 炎角度 */
	private		int				angle			= 0;
	private		int				velocity		= -10;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT9D = null;

		imageT9D = KImage.getImage("image/imageT9D.gif");

		KSpriteT9D.setImage(KSpriteT9D.class, imageT9D);

	} // end initImage

	/**
	 * コンストラクタ
	 * <pre>
	 * 通常パターンのビームです。
	 * </pre>
	 */
	public KSpriteT9D(KPanel panel, KSprite sprite, int pos){

		super(panel);

		// 自機を取得
		KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

		// 位置を設定
		double x = sprite.getLayoutX() + 16;
		double y = sprite.getLayoutY();

		double dx = spriteShip.getLayoutX() - x + Math.random() * 192 - 96;
		double dy = spriteShip.getLayoutY() - y;

		// 距離を計算
		double dxdy = Math.sqrt(dx * dx + dy * dy);

		// 到達までの時間を取得
		double time = dxdy / 8;

		// XY方向の速さを取得
		mX = dx / time;
		mY = dy / time;

		super.setLayoutX(x);
		super.setLayoutY(y);

	} // end KSpriteT9D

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

		// 回転
		angle = angle + velocity;

		// 回転を設定
		super.setRotate(angle);

		// 画面の外に出た場合、
		if(x < 0 || x > WIDTH || y < 0 || y > HEIGHT){
			// スプライトを消す
			super.removeSprite();
		}

		super.setLayoutX(x);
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
