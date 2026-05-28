import javafx.scene.image.Image;

/**
 * タイトル
 */
public class KSpriteTitle extends KSprite {

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageTitle = null;

		imageTitle = KImage.getImage("image/imageTitle.gif");

		KSpriteTitle.setImage(KSpriteTitle.class, imageTitle);

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteTitle(KPanel panel){

		super(panel);

	}

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

	}

}
