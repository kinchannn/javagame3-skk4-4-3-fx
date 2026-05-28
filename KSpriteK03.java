import java.util.*;
import javafx.scene.image.Image;

/**
 * 洞窟０３−ブロック
 * <pre>
 * 32ドットのいろいろなブロックを扱います。
 * 当たり判定があります。
 * <pre>
 */
public class KSpriteK03 extends KSpriteJ00 implements KConstant {

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageK03_B0 = null;
		Image imageK03_B1 = null;
		Image imageK03_B2 = null;
		Image imageK03_B3 = null;
		Image imageK03_B4 = null;
		Image imageK03_B5 = null;
		Image imageK03_B6 = null;
		Image imageK03_B7 = null;
		Image imageK03_B8 = null;
		Image imageK03_B9 = null;
		Image imageK03_BA = null;
		Image imageK03_BB = null;
		Image imageK03_BC = null;
		Image imageK03_BD = null;

		imageK03_B0 = KImage.getImage("image/imageK03_B0.gif");
		imageK03_B1 = KImage.getImage("image/imageK03_B1.gif");
		imageK03_B2 = KImage.getImage("image/imageK03_B2.gif");
		imageK03_B3 = KImage.getImage("image/imageK03_B3.gif");
		imageK03_B4 = KImage.getImage("image/imageK03_B4.gif");
		imageK03_B5 = KImage.getImage("image/imageK03_B5.gif");
		imageK03_B6 = KImage.getImage("image/imageK03_B6.gif");
		imageK03_B7 = KImage.getImage("image/imageK03_B7.gif");
		imageK03_B8 = KImage.getImage("image/imageK03_B8.gif");
		imageK03_B9 = KImage.getImage("image/imageK03_B9.gif");
		imageK03_BA = KImage.getImage("image/imageK03_BA.gif");
		imageK03_BB = KImage.getImage("image/imageK03_BB.gif");
		imageK03_BC = KImage.getImage("image/imageK03_BC.gif");
		imageK03_BD = KImage.getImage("image/imageK03_BD.gif");

		KSpriteK03.setImage(KSpriteK03.class, new Image[]{
			imageK03_B0,
			imageK03_B1,
			imageK03_B2,
			imageK03_B3,
			imageK03_B4,
			imageK03_B5,
			imageK03_B6,
			imageK03_B7,
			imageK03_B8,
			imageK03_B9,
			imageK03_BA,
			imageK03_BB,
			imageK03_BC,
			imageK03_BD
		});

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteK03(KPanel panel, double x, int image){

		super(panel);

		int tekiImage = -1;

		tekiImage = (image == K03_B0)?  0: tekiImage;
		tekiImage = (image == K03_B1)?  1: tekiImage;
		tekiImage = (image == K03_B2)?  2: tekiImage;
		tekiImage = (image == K03_B3)?  3: tekiImage;
		tekiImage = (image == K03_B4)?  4: tekiImage;
		tekiImage = (image == K03_B5)?  5: tekiImage;
		tekiImage = (image == K03_B6)?  6: tekiImage;
		tekiImage = (image == K03_B7)?  7: tekiImage;
		tekiImage = (image == K03_B8)?  8: tekiImage;
		tekiImage = (image == K03_B9)?  9: tekiImage;
		tekiImage = (image == K03_BA)? 10: tekiImage;
		tekiImage = (image == K03_BB)? 11: tekiImage;
		tekiImage = (image == K03_BC)? 12: tekiImage;
		tekiImage = (image == K03_BD)? 13: tekiImage;

		setImage(tekiImage);

		super.setLayoutX(x);
		super.setLayoutY(-128);

	} // end KSpriteK03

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

		// XY取得
		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// 当たった判定
		boolean flgAtari = false;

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

		// 当たり判定−左
		if((x + 8 < xSpriteShip + intWidthSpriteShip) && xSpriteShip < (x + this.getFitWidth() - 32) &&
						y + 16 < (ySpriteShip + intHeightSpriteShip) && ySpriteShip < (y + this.getFitHeight() - 16)){

			// 被弾中以外の場合、
			if(!spriteShip.isHidan()){

				// 被弾処理
				spriteShip.hidan();

			}

			// 当たった
			flgAtari = true;

			// ブロックで押し返す
			xSpriteShip = x - 32;

		}

		// 当たり判定−右
		if((xSpriteShip < x + this.getFitWidth() - 8) && (x + 32 < xSpriteShip) &&
						y + 16 < (ySpriteShip + intHeightSpriteShip) && ySpriteShip < (y + this.getFitHeight() - 16)){

			// 被弾中以外の場合、
			if(!spriteShip.isHidan()){

				// 被弾処理
				spriteShip.hidan();

			}

			// 当たった
			flgAtari = true;

			// ブロックで押し返す
			xSpriteShip = x + 64;

		}

		// 当たり判定−上
		if((y + 8 < ySpriteShip + intHeightSpriteShip) && ySpriteShip < (y + this.getFitHeight() - 32) &&
						x + 16 < (xSpriteShip + intWidthSpriteShip) && xSpriteShip < (x + this.getFitWidth() - 16)){

			// 被弾中以外の場合、
			if(!spriteShip.isHidan()){

				// 被弾処理
				spriteShip.hidan();

			}

			// 当たった
			flgAtari = true;

			// ブロックで押し返す
			ySpriteShip = y - 32;

		}

		// 当たり判定−下
		if((ySpriteShip < y + this.getFitHeight() - 8) && (y + 32 < ySpriteShip) &&
						x + 16 < (xSpriteShip + intWidthSpriteShip) && xSpriteShip < (x + this.getFitWidth() - 16)){

			// 被弾中以外の場合、
			if(!spriteShip.isHidan()){

				// 被弾処理
				spriteShip.hidan();

			}

			// 当たった
			flgAtari = true;

			// ブロックで押し返す
			ySpriteShip = y + 64;

		}

		// 当たった場合、
		if(flgAtari){

			//
			// 画面内に再配置
			//

			// 左
			if(xSpriteShip < 0){
				// 移動
				xSpriteShip = 0;
			}
			// 右
			if(xSpriteShip > WIDTH - this.getFitWidth()){
				// 移動
				xSpriteShip = WIDTH - this.getFitWidth();
			}
			// 上
			if(ySpriteShip < 0){
				// 移動
				ySpriteShip = 0;
			}
			// 下
			if(ySpriteShip > HEIGHT - this.getFitHeight()){
				// 移動
				ySpriteShip = HEIGHT - this.getFitHeight();
			}

			// 移動
			spriteShip.setLayoutX(xSpriteShip);
			spriteShip.setLayoutY(ySpriteShip);

		} // end if 当たった場合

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
				if(x - 24 < xSpriteBeam && xSpriteBeam < (x + this.getWidth() - 8) &&
					y - 24 < ySpriteBeam && ySpriteBeam < (y + this.getHeight() - 8)){

					// ビームを消去する
					sprite.removeSprite();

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
				if(x < xSpriteBeam && (xSpriteBeam + widthSpriteBeam) < (x + this.getFitWidth() ) &&
					y  < ySpriteBeam && (ySpriteBeam + heightSpriteBeam) < (y + this.getFitHeight())){

					// ビームを消去する
					sprite.removeSprite();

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

		// 爆発はしない
		// そのままリターン
		return;

	} // end bomb

}
