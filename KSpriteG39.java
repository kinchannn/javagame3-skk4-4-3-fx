import javafx.scene.image.Image;
import java.util.*;

/**
 * 32ドット バリケード
 * G39 CA-JCN1 JCN Brain chip
 */
public class KSpriteG39 extends KSpriteG00 implements KConstant {

	/** 被弾数 */
	private		int					hidan		= 0;

	/** 敵 */
	private		int					teki		= 0;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageG39 = null;

		imageG39 = KImage.getImage("image/imageG39.gif");

		KSpriteG39.setImage(KSpriteG39.class, new Image[]{
			imageG39
		});

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteG39(KPanel panel, double x){

		super(panel);

		super.setLayoutX(x);
		super.setLayoutY(-128);

	} // end KSpriteG39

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

		// XY座標取得
		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// 爆発している場合、
		if(super.isBomb()){
			// リターン
			return;
		}

		//
		// 自機当たり判定
		//

		// 自機を取得
		KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

		// 自機XY取得
		double xSpriteShip = spriteShip.getLayoutX();
		double ySpriteShip = spriteShip.getLayoutY();

		// 大きさ取得
		double intWidthSpriteShip = spriteShip.getWidth();
		double intHeightSpriteShip = spriteShip.getHeight();

		// 当たり判定
		if(x + 16 < (xSpriteShip + intWidthSpriteShip) && xSpriteShip < (x + this.getWidth() - 16) &&
						y + 16 < (ySpriteShip + intHeightSpriteShip) && ySpriteShip < (y + this.getHeight() - 16)){

			// 被弾中以外の場合、
			if(!spriteShip.isHidan()){

				// 被弾処理
				spriteShip.hidan();

			}

			//
			// 壁で押し返す
			//

			ySpriteShip = y + 24;

			// 画面内に再配置
			if(ySpriteShip > HEIGHT - spriteShip.getHeight()){
				ySpriteShip = HEIGHT - spriteShip.getHeight();
			}

			// 移動
			spriteShip.setLayoutX(xSpriteShip);
			spriteShip.setLayoutY(ySpriteShip);

		} // end if 当たり判定

		//
		// ビーム当たり判定
		//

		// スプライト一覧取得
		List spriteLst = panel.getSpriteLst(LAYOUT_TEKI);

		// スプライト一覧の件数を取得
		int countSpriteLst = spriteLst.size();

		// スプライト一覧の件数分、ループ
		for(int i = 0; i < countSpriteLst; i++){

			// スプライトを取得
			KSprite sprite = (KSprite)spriteLst.get(i);

			// ビームの場合、
			if(sprite instanceof KSpriteBeam1){

				// スプライトXY取得
				double xSpriteBeam = sprite.getLayoutX();
				double ySpriteBeam = sprite.getLayoutY();

				// 大きさ取得
				double widthSpriteBeam = sprite.getFitWidth();
				double heightSpriteBeam = sprite.getFitHeight();

				// 当たり判定
				if(x - 32 < xSpriteBeam && xSpriteBeam < (x + this.getWidth()) &&
					y - 32 < ySpriteBeam && ySpriteBeam < (y + this.getHeight())){

					// スプライトを削除
					sprite.removeSprite();

					// 被弾
					this.bomb();

				} // end if

			// ビーム２の場合、
			}else if(sprite instanceof KSpriteBeam2){

				// スプライトXY取得
				double xSpriteBeam = sprite.getLayoutX();
				double ySpriteBeam = sprite.getLayoutY();

				// 大きさ取得
				double widthSpriteBeam = sprite.getFitWidth();
				double heightSpriteBeam = sprite.getFitHeight();

				// 当たり判定
				if(x < xSpriteBeam && (xSpriteBeam + widthSpriteBeam) < (x + this.getFitWidth()) &&
					y  < ySpriteBeam && (ySpriteBeam + heightSpriteBeam) < (y + this.getFitHeight())){

					// スプライトを削除
					sprite.removeSprite();

					// 被弾
					this.bomb();

				} // end if

			// 敵ビームの場合、
			}else if(sprite instanceof KSpriteT99){

				// スプライトXY取得
				double xSpriteBeam = sprite.getLayoutX();
				double ySpriteBeam = sprite.getLayoutY();

				// 大きさ取得
				double widthSpriteBeam = sprite.getFitWidth();
				double heightSpriteBeam = sprite.getFitHeight();

				// 当たり判定
				if(x < xSpriteBeam && (xSpriteBeam + widthSpriteBeam) < (x + this.getFitWidth() ) &&
					y  < ySpriteBeam && (ySpriteBeam + heightSpriteBeam) < (y + this.getFitHeight())){

					// ビームを消去する
					sprite.removeSprite();

				} // end if

			} // end if

		} // end for スプライト一覧の件数分、ループ

	} // end run

	/**
	 * 爆発
	 */
	public void bomb(){

		// 被弾数＋１
		hidan++;

		// 被弾数が5未満の場合、
		if(hidan < 5){

			// 耐える音
			((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

			// リターン
			return;
		}

		// 100点
		((KCtrlSKK)panel.getKCtrl()).addScore(100);

		super.bomb();

	} // end bomb

}
