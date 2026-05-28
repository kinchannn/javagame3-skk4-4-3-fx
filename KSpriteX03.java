import javafx.scene.image.Image;

/**
 * 敵Ｘ０３ 遠くの敵 キラー と シンプルブラック
 */
public class KSpriteX03 extends KSpriteT00 implements KConstant {

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageX03_00 = null;
		Image imageX03_01 = null;

		imageX03_00 = KImage.getImage("image/imageX03_00.gif");
		imageX03_01 = KImage.getImage("image/imageX03_01.gif");

		KSpriteX03.setImage(KSpriteX03.class, new Image[]{
			imageX03_00,
			imageX03_01
		});

	} // end initImage

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param pos 編隊ポジション
	 * @param storyParam ビーム発射位置
	 */
	public KSpriteX03(KPanel panel){

		super(panel);

		// X位置：編隊ポジションを設定
		super.setLayoutX(Math.random() * WIDTH);

		super.setLayoutY(HEIGHT);

	} // end KSpriteX03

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
		y = y - 2;

		// 画面の外に出た場合、
		if(y < -this.getHeight()){
			// スプライトを消す
			super.removeSprite();
		}

		super.setLayoutX(x);
		super.setLayoutY(y);

	} // end run

}
