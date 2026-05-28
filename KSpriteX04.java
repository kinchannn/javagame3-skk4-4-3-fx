import javafx.scene.image.Image;

/**
 * レッドロック
 */
public class KSpriteX04 extends KSpriteT00 implements KConstant {

	/** X移動量 */
	private		int				mx				= -1;

	/** 小惑星角度 */
	private		int				angle			= 0;
	private		int				velocity		= 0;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageX04 = null;

		imageX04 = KImage.getImage("image/imageX04.gif");

		KSpriteX04.setImage(KSpriteX04.class, imageX04);

	} // end initImage

	/**
	 * コンストラクタ.
	 * @param panel KPanel
	 */
	public KSpriteX04(KPanel panel){

		super(panel);

		// X位置を設定
		super.setLayoutX(Math.random() * (WIDTH - getWidth()));

		super.setLayoutY(-getHeight());

		// X移動量を保存
		mx = (int)(Math.random() * 8) - 4;

		// 角度初期化
		angle = (int)(Math.random() * 360);
		velocity = (int)(Math.random() * 30) - 15;

		// 縮小拡大
		super.setScaleX(0.5);
		super.setScaleY(0.5);

	} // end KSpriteX04

	/**
	 * 実行.
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 親クラスを実行する
		super.run();

		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// 前進（斜め移動）
		y = y + 12;
		x = x + mx;
 
		// 回転
		angle = angle + velocity;

		// 回転を設定
		super.setRotate(angle);

		// 画面の外に出た場合、
		if(y > HEIGHT){
			// スプライトを消す
			super.removeSprite();
		}

		super.setLayoutX(x);
		super.setLayoutY(y);

	} // end run

}
