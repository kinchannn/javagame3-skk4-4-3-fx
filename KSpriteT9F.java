import java.util.*;
import javafx.scene.image.Image;
import javafx.scene.Node;

/**
 * 火炎放射
 */
public class KSpriteT9F extends KSprite implements KConstant {

	/** 時間 */
	private		int				time			= 0;

	/** 移動量 */
	private		double			mX 				= 0d;
	private		double			mY 				= 0d;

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

		Image imageT9F = null;

		imageT9F = KImage.getImage("image/imageT9F.gif");

		KSpriteT9F.setImage(KSpriteT9F.class, imageT9F);

	} // end initImage

	/**
	 * コンストラクタ
	 * <pre>
	 * 通常パターンのビームです。
	 * </pre>
	 */
	public KSpriteT9F(KPanel panel){

		super(panel);

		// 位置を設定
		double x = WIDTH / 2 - super.getWidth() / 2;
		double y = 100;

		super.setLayoutX(x);
		super.setLayoutY(y);

	} // end KSpriteT9F

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		// 時間＋１
		time++;

		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// 1.5秒
		if(time == 90){

			// 自機を取得
			KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

			double dx = spriteShip.getLayoutX() + 16 - (x + 64);
			double dy = spriteShip.getLayoutY() + 16 - (y + 64);

			// 距離を計算
			double dxdy = Math.sqrt(dx * dx + dy * dy);

			// 到達までの時間を取得
			double time = dxdy / 8;

			// XY方向の速さを取得
			mX = dx / time;
			mY = dy / time;

		// 1.5秒
		}else if(time > 90){

			// 移動
			x = x + mX;
			y = y + mY;

			// 画面の外に出た場合、
			if(x < -super.getWidth() || x > WIDTH || y < -super.getHeight() || y > HEIGHT){
				// スプライトを消す
				super.removeSprite();
			}

			super.setLayoutX(x);
			super.setLayoutY(y);

		}

		// 回転
		angle = angle + velocity;

		// 回転を設定
		super.setRotate(angle);

		// 自機を取得
		KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

		// 位置を取得
		double xSpriteShip = spriteShip.getLayoutX();
		double ySpriteShip = spriteShip.getLayoutY();

		// 当たり判定
		if(xSpriteShip + 48 < (x + super.getWidth()) && x < (xSpriteShip + spriteShip.getWidth() - 48) &&
				ySpriteShip + 48 < (y + super.getHeight()) && y < (ySpriteShip + spriteShip.getHeight() - 48)){

			// 被弾中の場合、
			if(spriteShip.isHidan()){

				// なにもしない

			// 被弾中ではない場合、
			}else{

				// 自スプライトを消去する
				super.removeSprite();

				// 被弾処理
				spriteShip.hidan();

			} // end if 被弾中ではない場合

		} // end if 当たり判定

	} // end run

}
