import java.util.*;
import javafx.scene.image.Image;

/**
 * 洞窟０２−壁
 * <pre>
 * 32ドットのいろいろな壁を扱います。
 * 当たり判定があります。
 * <pre>
 */
public class KSpriteK02 extends KSpriteJ00 implements KConstant {

	private static final int	INDEX_CC	= 0;
	private static final int	INDEX_UU	= 1;
	private static final int	INDEX_DD	= 2;
	private static final int	INDEX_LL	= 3;
	private static final int	INDEX_RR	= 4;
	private static final int	INDEX_UR	= 5;
	private static final int	INDEX_DR	= 6;
	private static final int	INDEX_DL	= 7;
	private static final int	INDEX_UL	= 8;

	private		int				kabeImage = -1;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageK02_CC = null;
		Image imageK02_UU = null;
		Image imageK02_DD = null;
		Image imageK02_LL = null;
		Image imageK02_RR = null;
		Image imageK02_UR = null;
		Image imageK02_DR = null;
		Image imageK02_DL = null;
		Image imageK02_UL = null;

		imageK02_CC = KImage.getImage("image/imageK02_CC.gif");
		imageK02_UU = KImage.getImage("image/imageK02_UU.gif");
		imageK02_DD = KImage.getImage("image/imageK02_DD.gif");
		imageK02_LL = KImage.getImage("image/imageK02_LL.gif");
		imageK02_RR = KImage.getImage("image/imageK02_RR.gif");
		imageK02_UR = KImage.getImage("image/imageK02_UR.gif");
		imageK02_DR = KImage.getImage("image/imageK02_DR.gif");
		imageK02_DL = KImage.getImage("image/imageK02_DL.gif");
		imageK02_UL = KImage.getImage("image/imageK02_UL.gif");

		KSpriteK02.setImage(KSpriteK02.class, new Image[]{
			imageK02_CC,
			imageK02_UU,
			imageK02_DD,
			imageK02_LL,
			imageK02_RR,
			imageK02_UR,
			imageK02_DR,
			imageK02_DL,
			imageK02_UL
		});

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteK02(KPanel panel, double x, int image){

		super(panel);

		kabeImage = (image == K02_CC)? INDEX_CC: kabeImage;
		kabeImage = (image == K02_UU)? INDEX_UU: kabeImage;
		kabeImage = (image == K02_DD)? INDEX_DD: kabeImage;
		kabeImage = (image == K02_LL)? INDEX_LL: kabeImage;
		kabeImage = (image == K02_RR)? INDEX_RR: kabeImage;
		kabeImage = (image == K02_UR)? INDEX_UR: kabeImage;
		kabeImage = (image == K02_DR)? INDEX_DR: kabeImage;
		kabeImage = (image == K02_DL)? INDEX_DL: kabeImage;
		kabeImage = (image == K02_UL)? INDEX_UL: kabeImage;

		setImage(kabeImage);

		super.setLayoutX(x);
		super.setLayoutY(-128);

	} // end KSpriteK02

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

			if(kabeImage == INDEX_UU){
				ySpriteShip = y - 24;
			}else if(kabeImage == INDEX_DD){
				ySpriteShip = y + 24;
			}else if(kabeImage == INDEX_LL){
				xSpriteShip = x - 24;
			}else if(kabeImage == INDEX_RR){
				xSpriteShip = x + 24;
			}else if(kabeImage == INDEX_UR){
				xSpriteShip = x + 24;
				ySpriteShip = y - 24;
			}else if(kabeImage == INDEX_DR){
				xSpriteShip = x + 24;
				ySpriteShip = y + 24;
			}else if(kabeImage == INDEX_DL){
				xSpriteShip = x - 24;
				ySpriteShip = y + 24;
			}else if(kabeImage == INDEX_UL){
				xSpriteShip = x - 24;
				ySpriteShip = y - 24;
			}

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
