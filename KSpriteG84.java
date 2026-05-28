import java.util.*;
import javafx.scene.image.Image;
import javafx.scene.transform.Rotate;

/**
 * サンドマスター砲台
 * G84 CA-SM01
 */
public class KSpriteG84 extends KSpriteG00 implements KConstant {

	/** 時間 */
	private		int					time		= 0;

	/** サンドマスター */
	private		KSpriteG83			spriteG83	= null;

	/** 角度 */
	protected	int					angle		= 0;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageG84 = null;

		imageG84 = KImage.getImage("image/imageG84.gif");

		KSpriteG84.setImage(KSpriteG84.class, imageG84);

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteG84(KPanel panel, KSpriteG83 spriteG83){

		super(panel);

		// サンドマスター保持
		this.spriteG83 = spriteG83;

		this.angle = 90;
		super.setRotate(90);

	} // end KSpriteG84

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		// スーパークラスを呼び出す
		super.run();

		// 破壊されている場合、
		if(isBomb()){
			// リターン
			return;
		}

		// 時間＋１
		time++;

		//
		// 砲台位置設定
		//

		// 座標取得
		double xG83 = spriteG83.getLayoutX();
		double yG83 = spriteG83.getLayoutY();

		// ラジアンを計算
		double radG83 = spriteG83.angle * Math.PI / 180;

		// 砲台の中心点を求める
		double xG84Center = xG83 + 32 - 16 * Math.cos(radG83);
		double yG84Center = yG83 + 32 - 16 * Math.sin(radG83);

		// 砲台の座標を求める
		double xG84 = xG84Center - 80;
		double yG84 = yG84Center - 80;

		// 座標設定
		super.setLayoutX(xG84);
		super.setLayoutY(yG84);

		//
		// 砲台角度設定
		//

		// 自機を取得
		KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

		// 座標取得
		double xShip = spriteShip.getLayoutX();
		double yShip = spriteShip.getLayoutY();

		// 自機中心点
		double xShipCenter = xShip + 16;
		double yShipCenter = yShip + 16;

		// ラジアン取得
		double rad = Math.atan2(yShipCenter - yG84Center, xShipCenter - xG84Center);

		// 角度取得
		int angleM = (int)(rad * 180 / Math.PI);
		angleM = (angleM >= 0)?angleM: angleM + 360;

		// 3度以内
		if(Math.abs(angleM - angle) < 3.0){

			// なにもしない

		// 3度以上
		}else{

			// 角度差を求める
			int angleSa = angleM - angle;
			angleSa = (angleSa >= 0)?angleSa: angleSa + 360;

			// 180度以内の場合、
			if(angleSa < 180){
				// 2度
				angle = angle + 2;
			// 上記以外の場合、
			}else{
				// -2度
				angle = angle - 2;
			}

			angle = (angle >= 0)?angle: angle + 360;
			angle = (angle <= 360)?angle: angle - 360;

			super.setRotate(angle);

		} // end if

		//
		// 発射
		//

		// 時間がきたか？
		if(time > 180){

			// 3度以内
			if(Math.abs(angleM - angle) < 3.0){

				// 発射
				KSpriteT98 spriteT98 = new KSpriteT98(super.getKPanel(), this, 6);

				// ラジアンを計算
				double radG84 = angle * Math.PI / 180;

				// 座標補正
				spriteT98.setLayoutX(xG84Center + Math.cos(radG84) * 80 - 4);
				spriteT98.setLayoutY(yG84Center + Math.sin(radG84) * 80);

				super.getKPanel().addSprite(LAYOUT_TEKI, spriteT98);

				// 時間を戻す
				time = 0;

			} // end if 3度以内

		} // end if 時間がきたか？

	} // end run

	/**
	 * 爆発
	 */
	public void bomb(){

		// 100点
		((KCtrlSKK)panel.getKCtrl()).addScore(100);

		// 地上物爆発音スタート
		((KCtrlSKK)panel.getKCtrl()).startWaveJimenBomb();

		// 爆発が大きいので、補正
		super.setFitWidth(32);
		super.setFitHeight(32);
		super.setLayoutX(super.getLayoutX() + 64);
		super.setLayoutY(super.getLayoutY() + 64);

		super.bomb();

	} // end bomb

	/**
	 * 当たり判定
	 * @return true：する ／ false：しない
	 */
	public boolean isHanteiAtari(){
		return false;
	}

}
