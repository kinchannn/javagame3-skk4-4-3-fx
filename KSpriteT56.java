import javafx.scene.image.Image;
import java.util.*;

/**
 * 敵５６ KA-SK SKKエンタープライズ
 */
public class KSpriteT56 extends KSpriteT00 implements KConstant {

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT56 = null;

		imageT56 = KImage.getImage("image/imageT56.gif");

		KSpriteT56.setImage(KSpriteT56.class, imageT56);

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteT56(KPanel panel, KSpriteGroupT56 spriteGroup){

		super(panel);

	} // end KSpriteT56

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		super.run();

	} // end run

	/**
	 * 当たり判定
	 * @return true：する ／ false：しない
	 */
	public boolean isHanteiAtari(){

		// 当たり判定をしない
		return false;

	}

}
