import java.util.List;
import javafx.scene.image.Image;

/**
 * 敵１６ KA-DC01 DCファイター
 */
public class KSpriteT16 extends KSpriteT00 implements KConstant {

	/** 方向 */
	private static final int UP			= 0;
	private static final int DOWN		= 1;
	private static final int LEFT		= 2;
	private static final int RIGHT		= 3;

	/** 方向 */
	private		int			dir			= DOWN;

	/** 壁に当たり中 */
	private		boolean		atari		= false;

	/** 壁の移動量 */
	private		double		myKabe		= 0;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT16 = null;

		imageT16 = KImage.getImage("image/imageT16.gif");

		KSpriteT16.setImage(KSpriteT16.class, imageT16);

	} // end initImage

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 */
	public KSpriteT16(KPanel panel){

		super(panel);

		// X位置を設定
		super.setLayoutX(Math.random() * (WIDTH - this.getWidth()));

		// Y位置を設定
		super.setLayoutY(-getHeight());

		// 方向を設定
		dir = DOWN;

	} // end KSpriteT16

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param x X座標
	 */
	public KSpriteT16(KPanel panel, double x){

		super(panel);

		// X位置を設定
		super.setLayoutX(x);

		// Y位置を設定
		super.setLayoutY(-getHeight());

		// 方向を設定
		dir = DOWN;

	} // end KSpriteT16

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 親クラスを実行する
		super.run();

		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// 前進
		if(dir == UP){
			y = y - 6;
		}else if(dir == DOWN){
			y = y + 6;
		}else if(dir == LEFT){
			x = x - 6;
		}else if(dir == RIGHT){
			x = x + 6;
		}else{
			throw new IllegalStateException("値がおかしいです。");
		}

		//
		// 壁当たり判定
		//

		// スプライト一覧取得
		List spriteLst = panel.getSpriteLst(LAYOUT_JIMEN_2);

		// スプライト一覧の件数を取得
		int countSpriteLst = spriteLst.size();

		// スプライト一覧の件数分、ループ
		for(int i = 0; i < countSpriteLst; i++){

			// スプライトを取得
			KSprite sprite = (KSprite)spriteLst.get(i);

			// 壁、ブロック または バリケードの場合、
			if(sprite instanceof KSpriteK02 || sprite instanceof KSpriteK03 || sprite instanceof KSpriteG39){

				// スプライトXY取得
				double xSprite = sprite.getLayoutX();
				double ySprite = sprite.getLayoutY();

				// 大きさ取得
				double widthSprite = sprite.getFitWidth();
				double heightSprite = sprite.getFitHeight();

				// 当たり判定（壁・バリケード）
				if(((sprite instanceof KSpriteK02 || sprite instanceof KSpriteG39) &&
					x - 32 < xSprite && xSprite < (x + this.getWidth()) &&
					y - 32 < ySprite && ySprite < (y + this.getHeight())

				// 当たり判定（ブロック）
				) || (
					sprite instanceof KSpriteK03 &&
					x - 64 < xSprite && xSprite < (x + this.getWidth()) &&
					y - 64 < ySprite && ySprite < (y + this.getHeight())
				)
				){

					// 壁に当たり中
					atari = true;

					// 壁の移動量取得
					myKabe = ((KSpriteJ00)sprite).getMY();

					// 方向をランダムで決める
					// 足すのを３までにすることで、同じ方向にならないようにする。
					dir = (dir + 1 + ((int)(Math.random() * 3))) % 4;

					// 方向により、イメージを変更
					if(dir == UP){
						super.setRotate(180);
					}else if(dir == DOWN){
						super.setRotate(0);
					}else if(dir == LEFT){
						super.setRotate(90);
					}else if(dir == RIGHT){
						super.setRotate(270);
					}

					// ループを抜ける
					break;

				} // end if

			} // end if

		} // end for スプライト一覧の件数分、ループ

		// 画面の外に出た場合、
		if(y < - 64 || y > HEIGHT || x < -64 || x > WIDTH){
			// スプライトを消す
			super.removeSprite();
		}

		// 壁に当たり中でない場合、
		if(!atari){

			// 移動
			super.setLayoutX(x);
			super.setLayoutY(y);

		// 壁に当たり中の場合、
		}else{

			// 壁に当たり中を初期化
			atari = false;

			// 移動
			super.setLayoutY(super.getLayoutY() + myKabe);

		} // end if 壁に当たり中の場合

	} // end run

	/**
	 * 爆発
	 */
	public void bomb(){

		// 100点
		((KCtrlSKK)panel.getKCtrl()).addScore(100);

		super.bomb();

	} // end bomb

}
